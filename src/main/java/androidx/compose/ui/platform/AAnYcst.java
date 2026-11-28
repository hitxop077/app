package androidx.compose.ui.platform;

import java.text.BreakIterator;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst extends androidx.compose.ui.platform.MY3jR {
    public static AAnYcst osx7Pl0E;
    public BreakIterator eLbhX59K;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a(Locale locale) {
            if (AAnYcst.osx7Pl0E == null) {
                AAnYcst.osx7Pl0E = new AAnYcst(locale, null);
            }
            AAnYcst aAnYcst = AAnYcst.osx7Pl0E;
            Intrinsics.checkNotNull(aAnYcst, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
            return aAnYcst;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ AAnYcst(Locale locale, DefaultConstructorMarker defaultConstructorMarker) {
        this(locale);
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
        do {
            BreakIterator breakIterator = this.eLbhX59K;
            if (breakIterator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impl");
                breakIterator = null;
            }
            if (breakIterator.isBoundary(i10)) {
                BreakIterator breakIterator2 = this.eLbhX59K;
                if (breakIterator2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("impl");
                    breakIterator2 = null;
                }
                int iPreceding = breakIterator2.preceding(i10);
                if (iPreceding == -1) {
                    return null;
                }
                return eLbhX59K(iPreceding, i10);
            }
            BreakIterator breakIterator3 = this.eLbhX59K;
            if (breakIterator3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impl");
                breakIterator3 = null;
            }
            i10 = breakIterator3.preceding(i10);
        } while (i10 != -1);
        return null;
    }

    @Override // androidx.compose.ui.platform.XbU7b
    public int[] eszJ2B0a(int i10) {
        int length = zDWsfFRp().length();
        if (length <= 0 || i10 >= length) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        do {
            BreakIterator breakIterator = this.eLbhX59K;
            if (breakIterator == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impl");
                breakIterator = null;
            }
            if (breakIterator.isBoundary(i10)) {
                BreakIterator breakIterator2 = this.eLbhX59K;
                if (breakIterator2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("impl");
                    breakIterator2 = null;
                }
                int iFollowing = breakIterator2.following(i10);
                if (iFollowing == -1) {
                    return null;
                }
                return eLbhX59K(i10, iFollowing);
            }
            BreakIterator breakIterator3 = this.eLbhX59K;
            if (breakIterator3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("impl");
                breakIterator3 = null;
            }
            i10 = breakIterator3.following(i10);
        } while (i10 != -1);
        return null;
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

    public final void rjljd6i(Locale locale) {
        this.eLbhX59K = BreakIterator.getCharacterInstance(locale);
    }

    public AAnYcst(Locale locale) {
        rjljd6i(locale);
    }
}
