package net.sf.freecol.common.model;

import java.io.StringReader;
import net.sf.freecol.common.io.FreeColXMLReader;
import net.sf.freecol.util.test.FreeColTestCase;

public class TradeItemTest extends FreeColTestCase {

    public void testGoldTradeItemCopy() {
        Game game = getStandardGame();
        Player source = game.getPlayerByNationId("model.nation.dutch");
        Player destination = game.getPlayerByNationId("model.nation.french");

        GoldTradeItem original = new GoldTradeItem(game, source, destination, 200);
        GoldTradeItem target = new GoldTradeItem(game, source, destination, 0);

        assertTrue(target.copyIn(original));
        assertEquals(200, target.getGold());
        assertEquals(source, target.getSource());
        assertEquals(destination, target.getDestination());
    }

    public void testGoodsTradeItemCopy() {
        Game game = getStandardGame();
        Player source = game.getPlayerByNationId("model.nation.dutch");
        Player destination = game.getPlayerByNationId("model.nation.french");

        GoodsType type = spec().getGoodsType("model.goods.food");
        Goods goods = new Goods(game, null, type, 100);

        GoodsTradeItem original = new GoodsTradeItem(game, source, destination, goods);
        GoodsTradeItem target = new GoodsTradeItem(game, source, destination, null);

        assertTrue(target.copyIn(original));
        assertNotNull(target.getGoods());
        assertEquals(100, target.getGoods().getAmount());
        assertEquals(type, target.getGoods().getType());
    }

    public void testDifferentTradeItemTypes() {
        Game game = getStandardGame();
        Player source = game.getPlayerByNationId("model.nation.dutch");
        Player destination = game.getPlayerByNationId("model.nation.french");

        GoldTradeItem gold = new GoldTradeItem(game, source, destination, 100);
        GoodsTradeItem goods = new GoodsTradeItem(game, source, destination, null);

        assertFalse(gold.copyIn(goods));
        assertFalse(goods.copyIn(gold));
        assertEquals(100, gold.getGold());
    }

    public void testGoldTradeItemEquality() {
        Game game = getStandardGame();
        Player source = game.getPlayerByNationId("model.nation.dutch");
        Player destination = game.getPlayerByNationId("model.nation.french");

        GoldTradeItem first = new GoldTradeItem(game, source, destination, 100);
        GoldTradeItem second = new GoldTradeItem(game, source, destination, 100);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());

        second.setGold(200);

        assertFalse(first.equals(second));
    }

    public void testGoldTradeItemXML() throws Exception {
        Game game = getStandardGame();
        Player source = game.getPlayerByNationId("model.nation.dutch");
        Player destination = game.getPlayerByNationId("model.nation.french");

        GoldTradeItem original = new GoldTradeItem(game, source, destination, 150);

        try (FreeColXMLReader reader =
                new FreeColXMLReader(new StringReader(original.serialize()))) {
            reader.nextTag();

            GoldTradeItem restored = new GoldTradeItem(game, reader);

            assertEquals(150, restored.getGold());
            assertEquals(source, restored.getSource());
            assertEquals(destination, restored.getDestination());
            assertEquals(original, restored);
        }
    }
}