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

package net.sf.freecol.common.model;

import java.util.List;

import net.sf.freecol.server.model.ServerUnit;
import net.sf.freecol.util.test.FreeColTestCase;


public class HighSeasTest extends FreeColTestCase {

    public void testHighSeasRoundTrip() {
        Game game = getStandardGame();
        Map map = getTestMap();
        game.changeMap(map);
        Player dutch = game.getPlayerByNationId("model.nation.dutch");
        HighSeas highSeas = dutch.getHighSeas();
        UnitType caravelType = spec().getUnitType("model.unit.caravel");
        Unit caravel = new ServerUnit(game, highSeas, dutch, caravelType);
        List<Location> destinations = List.of(dutch.getEurope(), map);

        assertTrue(highSeas.contains(caravel));
        assertSame(highSeas, caravel.getLocation());
        assertEquals(destinations, highSeas.getDestinations());

        HighSeas restored = highSeas.copy(game, HighSeas.class);
        assertNotNull(restored);
        assertNotSame(highSeas, restored);
        assertEquals(highSeas.getId(), restored.getId());
        assertEquals(destinations, restored.getDestinations());
        assertEquals(1, restored.getUnitCount());

        Unit restoredCaravel = restored.getUnitList().get(0);
        assertNotSame(caravel, restoredCaravel);
        assertEquals(caravel.getId(), restoredCaravel.getId());
        assertSame(caravelType, restoredCaravel.getType());
        assertSame(dutch, restoredCaravel.getOwner());
        assertSame(restored, restoredCaravel.getLocation());
    }
}
