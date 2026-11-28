package androidx.compose.foundation.text;

import java.text.BreakIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Qq2TyU2J {
    public static final int aXYSYCVY(String str, int i10) {
        androidx.emoji2.text.RFQ3AA8 rfq3aa8ELbhX59K = eLbhX59K();
        Integer num = null;
        if (rfq3aa8ELbhX59K != null) {
            Integer numValueOf = Integer.valueOf(rfq3aa8ELbhX59K.osx7Pl0E(str, Math.max(0, i10 - 1)));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i10);
    }

    public static final androidx.emoji2.text.RFQ3AA8 eLbhX59K() {
        if (androidx.emoji2.text.RFQ3AA8.qLLw0g()) {
            androidx.emoji2.text.RFQ3AA8 rfq3aa8ELbhX59K = androidx.emoji2.text.RFQ3AA8.eLbhX59K();
            if (rfq3aa8ELbhX59K.dUI84() == 1) {
                return rfq3aa8ELbhX59K;
            }
        }
        return null;
    }

    public static final int eszJ2B0a(String str, int i10) {
        androidx.emoji2.text.RFQ3AA8 rfq3aa8ELbhX59K = eLbhX59K();
        Integer num = null;
        if (rfq3aa8ELbhX59K != null) {
            Integer numValueOf = Integer.valueOf(rfq3aa8ELbhX59K.zDWsfFRp(str, i10));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i10);
    }
}
