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

package net.sf.freecol.client.gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Insets;

import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

import net.sf.freecol.client.gui.panel.Utility;
import net.sf.freecol.common.i18n.Messages;
import net.sf.freecol.common.model.StringTemplate;
import net.sf.freecol.util.test.FreeColTestCase;


/**
 * Headless tests for the non-rendering helpers in {@link Utility}.
 * Only lightweight Swing components are created (never shown).
 */
public class UtilityTest extends FreeColTestCase {

    /** A key that exists in the message bundle. */
    private static final String KEY = "cancel";
    /** A key that does not exist; Messages falls back to the key itself. */
    private static final String MISSING_KEY = "no.such.key.for.utility.test";


    public void testColorsNeverNull() {
        assertNotNull(Utility.getBorderColor());
        assertNotNull(Utility.getLinkColor());
        assertNotNull(Utility.getWarningColor());
    }

    public void testEmptyMargin() {
        assertEquals(new Insets(0, 0, 0, 0), Utility.EMPTY_MARGIN);
    }

    public void testStaticBordersNotNull() {
        assertNotNull(Utility.BEVEL_BORDER);
        assertNotNull(Utility.ETCHED_BORDER);
        assertNotNull(Utility.PROGRESS_BORDER);
    }

    public void testBlankBorder() {
        Border b = Utility.blankBorder(1, 2, 3, 4);
        assertTrue(b instanceof EmptyBorder);
        assertEquals(new Insets(1, 2, 3, 4),
                     ((EmptyBorder)b).getBorderInsets());
        // Zero and negative-free edge case
        assertEquals(new Insets(0, 0, 0, 0),
                     ((EmptyBorder)Utility.blankBorder(0, 0, 0, 0))
                         .getBorderInsets());
    }

    public void testPadBorderWrapsExistingBorder() {
        JPanel panel = new JPanel();
        Border before = panel.getBorder();
        Utility.padBorder(panel, 5, 6, 7, 8);
        Border after = panel.getBorder();
        assertNotNull(after);
        assertNotSame(before, after);
        Insets in = after.getBorderInsets(panel);
        // Outer padding is added on top of whatever border existed.
        assertTrue(in.top >= 5);
        assertTrue(in.left >= 6);
        assertTrue(in.bottom >= 7);
        assertTrue(in.right >= 8);
    }

    public void testDialogBorderIsCached() {
        Border b = Utility.getDialogBorder();
        assertNotNull(b);
        assertSame(b, Utility.getDialogBorder());
    }

    public void testLocalizedLabelUsesMessage() {
        JLabel label = Utility.localizedLabel(KEY);
        assertEquals(Messages.message(KEY), label.getText());
        assertFalse(label.isOpaque());
    }

    public void testLocalizedLabelMissingKeyFallsBackToKey() {
        JLabel label = Utility.localizedLabel(MISSING_KEY);
        assertEquals(MISSING_KEY, label.getText());
    }

    public void testLocalizedLabelTemplate() {
        JLabel label = Utility.localizedLabel(StringTemplate.key(KEY));
        assertEquals(Messages.message(KEY), label.getText());
        assertEquals(Messages.message(StringTemplate.key(KEY)),
                     label.getText());
    }

    public void testLocalizedLabelWithAlignment() {
        JLabel label = Utility.localizedLabel(StringTemplate.key(KEY), null,
                                              SwingConstants.RIGHT);
        assertEquals(SwingConstants.RIGHT, label.getHorizontalAlignment());
        assertNull(label.getIcon());
        assertFalse(label.isOpaque());
    }

    public void testLocalizedMenuAndMenuItem() {
        JMenu menu = Utility.localizedMenu(KEY);
        assertEquals(Messages.message(KEY), menu.getText());
        JMenuItem item = Utility.localizedMenuItem(KEY);
        assertEquals(Messages.message(KEY), item.getText());
        assertNull(item.getIcon());
        assertEquals(Messages.message(KEY),
                     Utility.localizedMenuItem(StringTemplate.key(KEY))
                         .getText());
    }

    public void testLocalizedCheckBoxMenuItemState() {
        assertTrue(Utility.localizedCheckBoxMenuItem(KEY, true).getState());
        assertFalse(Utility.localizedCheckBoxMenuItem(KEY, false).getState());
        assertEquals(Messages.message(KEY),
                     Utility.localizedCheckBoxMenuItem(KEY, true).getText());
    }

    public void testLocalizedRadioButtonMenuItemState() {
        StringTemplate t = StringTemplate.key(KEY);
        assertTrue(Utility.localizedRadioButtonMenuItem(t, true).isSelected());
        assertFalse(Utility.localizedRadioButtonMenuItem(t, false).isSelected());
    }

    public void testLocalizedBorderTitle() {
        TitledBorder tb = Utility.localizedBorder(KEY);
        assertEquals(Messages.message(KEY), tb.getTitle());

        TitledBorder colored = Utility.localizedBorder(KEY, Color.RED);
        assertEquals(Messages.message(KEY), colored.getTitle());
        assertNotNull(colored.getBorder());
    }

    public void testLocalizeBorderRetitles() {
        JPanel panel = new JPanel();
        panel.setBorder(Utility.localizedBorder(MISSING_KEY));
        Utility.localizeBorder(panel, StringTemplate.key(KEY));
        assertEquals(Messages.message(KEY),
                     ((TitledBorder)panel.getBorder()).getTitle());
    }

    public void testLocalizeToolTip() {
        JComponent comp = new JPanel();
        assertNull(comp.getToolTipText());
        Utility.localizeToolTip(comp, StringTemplate.key(KEY));
        assertEquals(Messages.message(KEY), comp.getToolTipText());
    }

    public void testLocalizedTextAreaSettings() {
        JTextArea area = Utility.localizedTextArea(KEY, 12);
        assertEquals(Messages.message(KEY), area.getText());
        assertEquals(12, area.getColumns());
        assertTrue(area.getLineWrap());
        assertTrue(area.getWrapStyleWord());
        assertFalse(area.isOpaque());
        assertFalse(area.isFocusable());
    }

    public void testDefaultTextAreaDefaultsAndEmptyText() {
        JTextArea area = Utility.getDefaultTextArea("hello");
        assertEquals("hello", area.getText());
        assertEquals(20, area.getColumns());

        JTextArea empty = Utility.getDefaultTextArea("");
        assertEquals("", empty.getText());
    }

    public void testDefaultTextAreaExplicitSize() {
        Dimension size = new Dimension(123, 45);
        JTextArea area = Utility.getDefaultTextArea("abc", size);
        assertEquals(size, area.getPreferredSize());
    }

    public void testLinkButton() {
        javax.swing.JButton button = Utility.getLinkButton("link", null, "cmd");
        assertEquals("link", button.getText());
        assertEquals("cmd", button.getActionCommand());
        assertFalse(button.isOpaque());
        assertEquals(Utility.EMPTY_MARGIN, button.getMargin());
        assertEquals(Utility.getLinkColor(), button.getForeground());
    }

    public void testServerAddressBoxHasEntries() {
        // Loopback fallback guarantees a non-null (possibly empty) model.
        assertNotNull(Utility.createServerInetAddressBox());
    }
}
