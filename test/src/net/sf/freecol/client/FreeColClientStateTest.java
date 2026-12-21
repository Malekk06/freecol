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

package net.sf.freecol.client;

import java.util.ArrayList;
import java.util.List;

import net.sf.freecol.FreeCol;
import net.sf.freecol.common.model.Game;
import net.sf.freecol.common.model.Player;
import net.sf.freecol.server.model.ServerPlayer;
import net.sf.freecol.server.FreeColServer.ServerState;
import net.sf.freecol.util.test.FreeColTestCase;


/**
 * Headless tests of the plain state flags of {@link FreeColClient}.
 * A headless test client is created (no windows, no sound, no server).
 */
public class FreeColClientStateTest extends FreeColTestCase {

    private FreeColClient client;


    @Override
    protected void setUp() throws Exception {
        super.setUp();
        System.setProperty("java.awt.headless", "true");
        client = FreeCol.startTestClient(spec());
        assertNotNull(client);
    }

    public void testInitialState() {
        assertFalse(client.isInGame());
        assertFalse(client.isLoggedIn());
        assertFalse(client.isMapEditor());
        assertFalse(client.isAdmin());
        assertFalse(client.canSaveCurrentGame());
        assertFalse(client.currentPlayerIsMyPlayer());
        assertNull(client.getFreeColServer());
        assertNull(client.getMyPlayer());
    }

    public void testChangeClientStateToggles() {
        client.changeClientState(true);
        assertTrue(client.isInGame());
        client.changeClientState(true);
        assertTrue("idempotent", client.isInGame());
        client.changeClientState(false);
        assertFalse(client.isInGame());
    }

    public void testMapEditorFlag() {
        client.setMapEditor(true);
        assertTrue(client.isMapEditor());
        client.setMapEditor(false);
        assertFalse(client.isMapEditor());
    }

    public void testSinglePlayerFlag() {
        client.setSinglePlayer(true);
        assertTrue(client.getSinglePlayer());
        client.setSinglePlayer(false);
        assertFalse(client.getSinglePlayer());
    }

    public void testServerStateCache() {
        client.setServerState(ServerState.PRE_GAME);
        assertEquals(ServerState.PRE_GAME, client.getServerState());
        client.setServerState(ServerState.IN_GAME);
        assertEquals(ServerState.IN_GAME, client.getServerState());
        client.setServerState(null);
        assertNull(client.getServerState());
    }

    public void testVacantPlayerNames() {
        List<String> names = new ArrayList<>();
        names.add("english");
        names.add("french");
        client.setVacantPlayerNames(names);
        assertEquals(names, client.getVacantPlayerNames());
    }

    public void testReadyToStartRequiresGameWithMap() {
        // No game yet
        client.setGame(null);
        assertFalse(client.isReadyToStart());

        // Game without a map
        Game game = getGame();
        game.setMap(null);
        client.setGame(game);
        assertFalse("no map", client.isReadyToStart());

        // Game with a map, pre-game
        game = getStandardGame();
        game.setMap(getTestMap());
        client.setGame(game);
        assertTrue("pre-game with map", client.isReadyToStart());

        // Once in game it is no longer "ready to start"
        client.changeClientState(true);
        assertFalse("already in game", client.isReadyToStart());
    }

    public void testCurrentPlayerIsMyPlayer() {
        Game game = getStandardGame();
        Player dutch = game.getPlayerByNationId("model.nation.dutch");
        Player french = game.getPlayerByNationId("model.nation.french");
        client.setGame(game);
        client.setMyPlayer(dutch);

        // Not in game yet
        game.setCurrentPlayer(dutch);
        assertFalse("not in game", client.currentPlayerIsMyPlayer());

        client.changeClientState(true);
        assertTrue(client.currentPlayerIsMyPlayer());

        game.setCurrentPlayer(french);
        assertFalse(client.currentPlayerIsMyPlayer());

        // Null player edge case
        client.setMyPlayer(null);
        assertFalse(client.currentPlayerIsMyPlayer());
    }

    public void testSetGameAndPlayerAccessors() {
        Game game = getStandardGame();
        Player dutch = game.getPlayerByNationId("model.nation.dutch");
        client.setGame(game);
        client.setMyPlayer(dutch);
        assertSame(game, client.getGame());
        assertSame(dutch, client.getMyPlayer());
    }

    public void testClientOptionsAvailable() {
        assertNotNull(client.getClientOptions());
        assertNotNull(client.getGUI());
        assertNotNull(client.getActionManager());
        assertNotNull(client.getConnectController());
        assertNotNull(client.getPreGameController());
        assertNotNull(client.getInGameController());
        assertNotNull(client.getMapEditorController());
    }
}
