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

import java.util.ArrayList;
import java.util.List;

import net.sf.freecol.server.model.ServerGame;
import net.sf.freecol.server.model.ServerPlayer;
import net.sf.freecol.util.test.FreeColTestCase;


public class HighScoreTest extends FreeColTestCase {

    public void testAddHighScore() {
        Game game = getStandardGame();
        Player dutch = game.getPlayerByNationId("model.nation.dutch");
        dutch.setScore(100);
        HighScore firstScore = new HighScore(dutch);
        List<HighScore> scores = new ArrayList<>();

        assertEquals(0, HighScore.checkHighScore(firstScore, scores));
        scores.add(firstScore);
        assertEquals(-1, HighScore.checkHighScore(new HighScore(dutch), scores));
        assertEquals(1, HighScore.checkHighScore(scoreFromNewGame(100), scores));

        dutch.setScore(99);
        assertEquals(-1, HighScore.checkHighScore(new HighScore(dutch), scores));

        dutch.setScore(101);
        assertEquals(0, HighScore.checkHighScore(new HighScore(dutch), scores));
    }

    public void testFullHighScoreList() {
        int limit = HighScore.NUMBER_OF_HIGH_SCORES;
        List<HighScore> scores = new ArrayList<>();
        for (int score = limit; score > 0; score--) {
            scores.add(scoreFromNewGame(score));
        }

        assertEquals(-1, HighScore.checkHighScore(scoreFromNewGame(0), scores));
        assertEquals(-1, HighScore.checkHighScore(scoreFromNewGame(1), scores));
        assertEquals(limit - 1, HighScore.checkHighScore(scoreFromNewGame(2), scores));
    }

    private HighScore scoreFromNewGame(int score) {
        Game game = new ServerGame(spec());
        Nation dutch = game.getSpecification().getNation("model.nation.dutch");
        Player player = new ServerPlayer(game, false, dutch);
        player.setScore(score);
        return new HighScore(player);
    }
}
