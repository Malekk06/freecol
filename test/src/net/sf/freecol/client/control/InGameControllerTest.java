/**
 *  Copyright (C) 2002-2024  The FreeCol Team
 *
 *  This file is part of FreeCol.
 *
 *  FreeCol is free software: you can redistribute it and/or modify
 *  it under the terms of the GNU General Public License as published by
 *  the Free Software Foundation, either version 2 of the License, or
 *  (at your option) any later version.
 *
 *  FreeCol is distributed in the hope that it will be useful,
 *  but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *  GNU General Public License for more details.
 *
 *  You should have received a copy of the GNU General Public License
 *  along with FreeCol.  If not, see <http://www.gnu.org/licenses/>.
 */

package net.sf.freecol.client.control;

import net.sf.freecol.client.ClientTestHelper;
import net.sf.freecol.client.FreeColClient;
import net.sf.freecol.common.model.Game;
import net.sf.freecol.common.model.GoodsType;
import net.sf.freecol.common.model.Map;
import net.sf.freecol.common.model.Player;
import net.sf.freecol.common.model.Tile;
import net.sf.freecol.common.model.TileType;
import net.sf.freecol.common.model.Unit;
import net.sf.freecol.common.model.Unit.UnitState;
import net.sf.freecol.common.model.UnitType;
import net.sf.freecol.server.ServerTestHelper;
import net.sf.freecol.server.model.ServerUnit;
import net.sf.freecol.util.test.FreeColTestCase;


/**
 * Headless tests for the client {@code InGameController}.
 *
 * Each test starts a real test server game and a headless test
 * client, so the controller talks to a live server without opening
 * any window.  The guard checks at the top of each controller method
 * are tested first, then a few normal unit actions.
 */
public class InGameControllerTest extends FreeColTestCase {

    private static final TileType plains
        = spec().getTileType("model.tile.plains");

    private static final UnitType colonistType
        = spec().getUnitType("model.unit.freeColonist");
    private static final UnitType pioneerType
        = spec().getUnitType("model.unit.hardyPioneer");
    private static final UnitType artilleryType
        = spec().getUnitType("model.unit.artillery");

    private static final GoodsType fursType
        = spec().getGoodsType("model.goods.furs");

    private Game game;
    private FreeColClient client;
    private InGameController igc;
    private Player dutch;


    @Override
    public void setUp() throws Exception {
        super.setUp();
        game = ServerTestHelper.startServerGame(getTestMap(plains));
        client = ClientTestHelper.startClient(ServerTestHelper.getServer(),
                                              spec());
        igc = client.getInGameController();
        dutch = game.getPlayerByNationId("model.nation.dutch");
    }

    @Override
    public void tearDown() throws Exception {
        if (client != null) {
            ClientTestHelper.stopClient(client);
            client = null;
        }
        ServerTestHelper.stopServerGame();
        super.tearDown();
    }

    /**
     * Put the test client in game as the Dutch player, and make it
     * the Dutch player's turn.  The test client shares the server's
     * game objects, which is enough for the client side checks.
     */
    private void startGame() {
        client.setGame(game);
        client.setMyPlayer(dutch);
        game.setCurrentPlayer(dutch);
        client.changeClientState(true);
    }

    /** Make it another player's turn. */
    private void otherPlayersTurn() {
        Player french = game.getPlayerByNationId("model.nation.french");
        assertNotNull(french);
        game.setCurrentPlayer(french);
    }

    /** Make an explored tile and put a new unit on it. */
    private Unit makeUnit(int x, int y, UnitType type) {
        Tile tile = game.getMap().getTile(x, y);
        tile.setExplored(dutch, true);
        return new ServerUnit(game, tile, dutch, type);
    }


    // Guard checks: nothing happens when it is not our turn.

    public void testNotOurTurnIsRejected() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);
        otherPlayersTurn();

        assertFalse(client.currentPlayerIsMyPlayer());
        assertFalse(igc.waitUnit());
        assertFalse(igc.nextActiveUnit());
        assertFalse(igc.changeState(colonist, UnitState.FORTIFYING));
        assertFalse(igc.clearGotoOrders(colonist));
        assertFalse(igc.payArrears(fursType));
    }

    public void testOurTurnIsAccepted() {
        startGame();

        assertTrue(client.currentPlayerIsMyPlayer());
    }


    // Guard checks: every action rejects a missing argument.

    public void testUnitActionsRejectNullUnit() {
        startGame();

        assertFalse(igc.buildColony(null));
        assertFalse(igc.changeState(null, UnitState.FORTIFYING));
        assertFalse(igc.changeWorkType(null, fursType));
        assertFalse(igc.clearGotoOrders(null));
        assertFalse(igc.clearOrders(null));
        assertFalse(igc.clearSpeciality(null));
        assertFalse(igc.disbandUnit(null));
        assertFalse(igc.leaveShip(null));
        assertFalse(igc.putOutsideColony(null));
        assertFalse(igc.boardShip(null, null));
        assertFalse(igc.assignTeacher(null, null));
    }

    public void testOtherActionsRejectNullArguments() {
        startGame();

        assertFalse(igc.abandonColony(null));
        assertFalse(igc.payArrears(null));
        assertFalse(igc.trainUnitInEurope(null));
        assertFalse(igc.setGoodsLevels(null, fursType));
        assertFalse(igc.ignoreMessage(null, true));
        assertFalse(igc.chat(null));
    }

    public void testRecruitRejectsInvalidMigrantIndex() {
        startGame();

        assertFalse(igc.recruitUnitInEurope(-1));
        assertFalse(igc.recruitUnitInEurope(99));
    }


    // Guard checks: the unit is in the wrong place for the action.

    public void testLeaveShipRejectsUnitNotOnShip() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);

        assertNull(colonist.getCarrier());
        assertFalse(igc.leaveShip(colonist));
    }

    public void testBoardShipRejectsNonCarrier() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);
        Unit artillery = makeUnit(5, 8, artilleryType);

        assertFalse(artillery.canCarryUnits());
        assertFalse(igc.boardShip(colonist, artillery));
    }

    public void testPutOutsideColonyRejectsUnitNotInColony() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);

        assertNull(colonist.getColony());
        assertFalse(igc.putOutsideColony(colonist));
    }

    public void testPayArrearsRejectsGoodsWithNoArrears() {
        startGame();

        assertEquals(0, client.getMyPlayer().getArrears(fursType));
        assertFalse(igc.payArrears(fursType));
    }

    public void testTrainUnitRejectsWhenNotEnoughGold() {
        startGame();
        Player player = client.getMyPlayer();
        player.setGold(0);

        assertFalse(igc.trainUnitInEurope(artilleryType));
    }


    // Normal actions.

    public void testChangeStateToSameStateSucceeds() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);

        UnitState state = colonist.getState();
        assertTrue(igc.changeState(colonist, state));
        assertEquals(state, colonist.getState());
    }

    public void testChangeStateRejectsFortifiedBeforeFortifying() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);
        UnitState before = colonist.getState();

        assertFalse(igc.changeState(colonist, UnitState.FORTIFIED));
        assertEquals(before, colonist.getState());
    }

    public void testChangeStateRejectsFortifyingWithNoMovesLeft() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);
        colonist.setMovesLeft(0);
        UnitState before = colonist.getState();

        assertFalse(igc.changeState(colonist, UnitState.FORTIFYING));
        assertEquals(before, colonist.getState());
    }

    public void testWaitAndNextActiveUnitOnOurTurn() {
        startGame();
        makeUnit(5, 8, pioneerType);

        assertTrue(igc.waitUnit());
        assertTrue(igc.nextActiveUnit());
    }

    public void testChatIsSent() {
        startGame();

        assertTrue(igc.chat("hello"));
    }
}
