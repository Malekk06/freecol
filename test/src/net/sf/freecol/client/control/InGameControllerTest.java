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
import java.util.ArrayList;

import net.sf.freecol.common.model.BuildableType;
import net.sf.freecol.common.model.Colony;
import net.sf.freecol.common.model.Game;
import net.sf.freecol.common.model.Goods;
import net.sf.freecol.common.model.GoodsType;
import net.sf.freecol.common.model.Map;
import net.sf.freecol.common.model.ModelMessage;
import net.sf.freecol.common.model.ModelMessage.MessageType;
import net.sf.freecol.common.model.Player;
import net.sf.freecol.common.model.Tile;
import net.sf.freecol.common.model.TileImprovementType;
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
    private static final TileImprovementType riverType
        = spec().getTileImprovementType("model.improvement.river");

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
        try {
            client = ClientTestHelper.startClient(ServerTestHelper.getServer(),
                                                  spec());
        } catch (AssertionError | RuntimeException e) {
            // JUnit skips tearDown when setUp fails, so stop the
            // server here or the next test starts on a dirty game.
            ServerTestHelper.stopServerGame();
            throw e;
        }
        igc = client.getInGameController();
        dutch = game.getPlayerByNationId("model.nation.dutch");
    }

    @Override
    public void tearDown() throws Exception {
        if (client != null) {
            ClientTestHelper.stopClient(client);
            releaseClientMemory(client);
            client = null;
        }
        ServerTestHelper.stopServerGame();
        super.tearDown();
    }

    /**
     * Each FreeColClient registers a shutdown hook that keeps it
     * alive until the JVM exits, and holds a 10MB reserve array.
     * With one client per test that fills the 256M heap the build
     * gives the test JVM, so drop the reserve once a test is done.
     *
     * @param fcc The {@code FreeColClient} to release.
     */
    private static void releaseClientMemory(FreeColClient fcc) {
        try {
            java.lang.reflect.Field f = FreeColClient.class
                .getDeclaredField("memoryToBeFreedOnOutOfMemory");
            f.setAccessible(true);
            f.set(fcc, null);
        } catch (ReflectiveOperationException e) {
            // Nothing to release.
        }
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


    // Second batch: guards on cargo, colony and movement actions.

    public void testCargoActionsRejectBadArguments() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);

        assertFalse(igc.buyGoods(null, 10, colonist));
        assertFalse(igc.buyGoods(fursType, 0, colonist));
        assertFalse(igc.buyGoods(fursType, 10, null));
        assertFalse(igc.buyGoods(fursType, 10, colonist));
        assertFalse(igc.loadCargo(null, colonist));
        assertFalse(igc.unloadCargo(null, false));
        assertFalse(igc.sellGoods(null));
        assertFalse(igc.unload(null));
        assertFalse(igc.unload(colonist));
    }

    public void testGoodsWithNoCarrierAreRejected() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);
        Goods goods = new Goods(game, null, fursType, 50);

        assertFalse(igc.sellGoods(goods));
        assertFalse(igc.unloadCargo(goods, false));
        assertFalse(igc.loadCargo(goods, colonist));
    }

    public void testColonyAndMoveActionsRejectNullArguments() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);
        Colony colony = createStandardColony();

        assertFalse(igc.setBuildQueue(null, new ArrayList<BuildableType>()));
        assertFalse(igc.setBuildQueue(colony, null));
        assertFalse(igc.payForBuilding(null));
        assertFalse(igc.work(null, null));
        assertFalse(igc.work(colonist, null));
        assertFalse(igc.claimTile(null, colonist));
        assertFalse(igc.claimTile(colonist.getTile(), null));
        assertFalse(igc.assignTradeRoute(null, null));
        assertFalse(igc.goToTile(null, null));
        assertFalse(igc.goToTile(colonist, null));
        assertFalse(igc.moveTo(null, colonist.getTile()));
        assertFalse(igc.moveTo(colonist, null));
        assertFalse(igc.selectDestination(null));
        assertFalse(igc.changeWorkImprovementType(null, riverType));
        assertFalse(igc.checkCashInTreasureTrain(null));
        assertNull(igc.nationSummary(null));
    }

    public void testMoreActionsRejectedWhenNotOurTurn() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);
        Colony colony = createStandardColony();
        otherPlayersTurn();

        assertFalse(igc.claimTile(colonist.getTile(), colonist));
        assertFalse(igc.payForBuilding(colony));
        assertFalse(igc.selectDestination(colonist));
        assertFalse(igc.changeWorkType(colonist, fursType));
        assertFalse(igc.clearOrders(colonist));
        assertFalse(igc.clearSpeciality(colonist));
        assertFalse(igc.disbandUnit(colonist));
        assertFalse(igc.setBuildQueue(colony,
                new ArrayList<BuildableType>()));
        assertFalse(igc.declareIndependence());
        assertFalse(igc.moveTo(colonist, game.getMap()));
    }

    public void testAbandonColonyRejectsColonyWithUnits() {
        startGame();
        Colony colony = createStandardColony(2);
        assertTrue(colony.getUnitCount() > 0);

        assertFalse(igc.abandonColony(colony));
        assertTrue(colony.getTile().hasSettlement());
    }

    public void testSelectDestinationWithNoChoiceDoesNothing() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);

        assertFalse(igc.selectDestination(colonist));
        assertNull(colonist.getDestination());
    }

    public void testClearSpecialityRejectsUnitWithNoSkill() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);

        assertFalse(igc.clearSpeciality(colonist));
        assertEquals(colonistType, colonist.getType());
    }

    public void testCashInRejectsUnitThatIsNotTreasure() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);

        assertFalse(igc.checkCashInTreasureTrain(colonist));
    }

    public void testChangeWorkImprovementRejectsNaturalImprovement() {
        startGame();
        Unit pioneer = makeUnit(5, 8, pioneerType);

        assertFalse(igc.changeWorkImprovementType(pioneer, riverType));
        assertFalse(igc.changeWorkImprovementType(pioneer, null));
        assertNull(pioneer.getWorkImprovement());
    }

    public void testDeclareIndependenceNeedsNewLandName() {
        startGame();
        assertNull(dutch.getNewLandName());

        assertFalse(igc.declareIndependence());
    }

    public void testMoveToSameMapIsRejected() {
        startGame();
        Unit colonist = makeUnit(5, 8, colonistType);
        Tile before = colonist.getTile();

        assertFalse(igc.moveTo(colonist, game.getMap()));
        assertEquals(before, colonist.getTile());
    }

    public void testIgnoreMessageWithoutKeyIsRejected() {
        startGame();
        ModelMessage message
            = new ModelMessage(MessageType.DEFAULT, "model.test", dutch);

        assertNull(message.getIgnoredMessageKey());
        assertFalse(igc.ignoreMessage(message, true));
    }

    public void testIgnoreAndStopIgnoringWarehouseMessage() {
        startGame();
        Colony colony = createStandardColony();
        ModelMessage message
            = new ModelMessage(MessageType.WAREHOUSE_CAPACITY,
                               "model.test", colony);
        assertNotNull(message.getIgnoredMessageKey());

        assertTrue(igc.ignoreMessage(message, true));
        assertTrue(igc.ignoreMessage(message, true));
        assertTrue(igc.ignoreMessage(message, false));
    }
}
