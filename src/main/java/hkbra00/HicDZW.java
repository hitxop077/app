package hkbra00;

import f5kfo1.Qq2TyU2J;
import java.text.BreakIterator;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public static final int osx7Pl0E = 8;
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final CharSequence eszJ2B0a;
    public final BreakIterator zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean eszJ2B0a(int i10) {
            int type = Character.getType(i10);
            return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
        }

        public MY3jR() {
        }
    }

    public HicDZW(CharSequence charSequence, int i10, int i11, Locale locale) {
        this.eszJ2B0a = charSequence;
        if (i10 < 0 || i10 > charSequence.length()) {
            throw new IllegalArgumentException("input start index is outside the CharSequence");
        }
        if (i11 < 0 || i11 > charSequence.length()) {
            throw new IllegalArgumentException("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.zDWsfFRp = wordInstance;
        this.aXYSYCVY = Math.max(0, i10 - 50);
        this.eLbhX59K = Math.min(charSequence.length(), i11 + 50);
        wordInstance.setText(new Qq2TyU2J(charSequence, i10, i11));
    }

    public final int aXYSYCVY(int i10, boolean z10) {
        eszJ2B0a(i10);
        if (zPJpxWz(i10)) {
            return (!this.zDWsfFRp.isBoundary(i10) || (oZ7qYn(i10) && z10)) ? this.zDWsfFRp.preceding(i10) : i10;
        }
        if (oZ7qYn(i10)) {
            return this.zDWsfFRp.preceding(i10);
        }
        return -1;
    }

    public final int dUI84(int i10) {
        eszJ2B0a(i10);
        while (i10 != -1 && !q1ORKN(i10)) {
            i10 = uYRSwDm(i10);
        }
        return i10;
    }

    public final int eLbhX59K(int i10, boolean z10) {
        eszJ2B0a(i10);
        if (oZ7qYn(i10)) {
            return (!this.zDWsfFRp.isBoundary(i10) || (zPJpxWz(i10) && z10)) ? this.zDWsfFRp.following(i10) : i10;
        }
        if (zPJpxWz(i10)) {
            return this.zDWsfFRp.following(i10);
        }
        return -1;
    }

    public final void eszJ2B0a(int i10) {
        int i11 = this.aXYSYCVY;
        if (i10 > this.eLbhX59K || i11 > i10) {
            throw new IllegalArgumentException(("Invalid offset: " + i10 + ". Valid range is [" + this.aXYSYCVY + " , " + this.eLbhX59K + ']').toString());
        }
    }

    public final int ivfTYNl(int i10) {
        return aXYSYCVY(i10, true);
    }

    public final boolean oZ7qYn(int i10) {
        return i10 <= this.eLbhX59K && this.aXYSYCVY + 1 <= i10 && Character.isLetterOrDigit(Character.codePointBefore(this.eszJ2B0a, i10));
    }

    public final int osx7Pl0E(int i10) {
        eszJ2B0a(i10);
        while (i10 != -1 && !uTIfLNK0(i10)) {
            i10 = yxejkub(i10);
        }
        return i10;
    }

    public final boolean q1ORKN(int i10) {
        return !qLLw0g(i10) && rjljd6i(i10);
    }

    public final boolean qLLw0g(int i10) {
        int i11 = this.aXYSYCVY;
        if (i10 >= this.eLbhX59K || i11 > i10) {
            return false;
        }
        return ivfTYNl.eszJ2B0a(Character.codePointAt(this.eszJ2B0a, i10));
    }

    public final boolean rjljd6i(int i10) {
        int i11 = this.aXYSYCVY + 1;
        if (i10 > this.eLbhX59K || i11 > i10) {
            return false;
        }
        return ivfTYNl.eszJ2B0a(Character.codePointBefore(this.eszJ2B0a, i10));
    }

    public final boolean uTIfLNK0(int i10) {
        return qLLw0g(i10) && !rjljd6i(i10);
    }

    public final int uYRSwDm(int i10) {
        eszJ2B0a(i10);
        return this.zDWsfFRp.following(i10);
    }

    public final int yxejkub(int i10) {
        eszJ2B0a(i10);
        return this.zDWsfFRp.preceding(i10);
    }

    public final int zDWsfFRp(int i10) {
        return eLbhX59K(i10, true);
    }

    public final boolean zPJpxWz(int i10) {
        return i10 < this.eLbhX59K && this.aXYSYCVY <= i10 && Character.isLetterOrDigit(Character.codePointAt(this.eszJ2B0a, i10));
    }
}
