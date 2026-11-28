package androidx.compose.ui.platform;

import java.text.BreakIterator;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends androidx.compose.ui.platform.MY3jR {
    public static W7Cnq5 osx7Pl0E;
    public BreakIterator eLbhX59K;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 eszJ2B0a(Locale locale) {
            if (W7Cnq5.osx7Pl0E == null) {
                W7Cnq5.osx7Pl0E = new W7Cnq5(locale, null);
            }
            W7Cnq5 w7Cnq5 = W7Cnq5.osx7Pl0E;
            Intrinsics.checkNotNull(w7Cnq5, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
            return w7Cnq5;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ W7Cnq5(Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(locale);
    }

    private final void q1ORKN(Locale locale) {
        this.eLbhX59K = BreakIterator.getWordInstance(locale);
    }

    private final boolean qLLw0g(int i10) {
        if (zPJpxWz(i10)) {
            return i10 == 0 || !zPJpxWz(i10 - 1);
        }
        return false;
    }

    private final boolean rjljd6i(int i10) {
        if (i10 <= 0 || !zPJpxWz(i10 - 1)) {
            return false;
        }
        return i10 == zDWsfFRp().length() || !zPJpxWz(i10);
    }

    @Override // androidx.compose.ui.platform.XbU7b
    public int[] aXYSYCVY(int i10) {
        int length = zDWsfFRp().length();
        if (length <= 0 || i10 <= 0) {
            return null;
        }
        if (i10 > length) {
            i10 = length;
        }
        while (i10 > 0 && !zPJpxWz(i10 - 1) && !rjljd6i(i10)) {
            BreakIterator breakIterator = this.eLbhX59K;
            if (breakIterator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impl");
                breakIterator = null;
            }
            i10 = breakIterator.preceding(i10);
            if (i10 == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.eLbhX59K;
        if (breakIterator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("impl");
            breakIterator2 = null;
        }
        int iPreceding = breakIterator2.preceding(i10);
        if (iPreceding == -1 || !qLLw0g(iPreceding)) {
            return null;
        }
        return eLbhX59K(iPreceding, i10);
    }

    @Override // androidx.compose.ui.platform.XbU7b
    public int[] eszJ2B0a(int i10) {
        if (zDWsfFRp().length() <= 0 || i10 >= zDWsfFRp().length()) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        while (!zPJpxWz(i10) && !qLLw0g(i10)) {
            BreakIterator breakIterator = this.eLbhX59K;
            if (breakIterator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impl");
                breakIterator = null;
            }
            i10 = breakIterator.following(i10);
            if (i10 == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.eLbhX59K;
        if (breakIterator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("impl");
            breakIterator2 = null;
        }
        int iFollowing = breakIterator2.following(i10);
        if (iFollowing == -1 || !rjljd6i(iFollowing)) {
            return null;
        }
        return eLbhX59K(i10, iFollowing);
    }

    @Override // androidx.compose.ui.platform.MY3jR
    public void ivfTYNl(String str) {
        super.ivfTYNl(str);
        BreakIterator breakIterator = this.eLbhX59K;
        if (breakIterator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("impl");
            breakIterator = null;
        }
        breakIterator.setText(str);
    }

    public final boolean zPJpxWz(int i10) {
        if (i10 < 0 || i10 >= zDWsfFRp().length()) {
            return false;
        }
        return Character.isLetterOrDigit(zDWsfFRp().codePointAt(i10));
    }

    public W7Cnq5(Locale locale) {
        q1ORKN(locale);
    }
}
