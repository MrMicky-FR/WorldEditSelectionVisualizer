package fr.mrmicky.worldeditselectionvisualizer.selection;

import org.junit.jupiter.api.Test;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SelectionTypeTest {

    @Test
    void testFromIgnoresDefaultLocale() {
        Locale defaultLocale = Locale.getDefault();

        try {
            // In Turkish, the uppercase of 'i' is not 'I'
            Locale.setDefault(Locale.forLanguageTag("tr-TR"));

            assertEquals(SelectionType.SELECTION, SelectionType.from("selection"));
            assertEquals(SelectionType.CLIPBOARD, SelectionType.from("clipboard"));
        } finally {
            Locale.setDefault(defaultLocale);
        }
    }
}
