package androidx.compose.material3;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class C7hy1o {
    public static final androidx.compose.runtime.HUx1xD eszJ2B0a = androidx.compose.runtime.LksRT6.osx7Pl0E(MY3jR.INSTANCE);

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[hxbkw.LksRT6.values().length];
            try {
                iArr[hxbkw.LksRT6.DisplayLarge.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[hxbkw.LksRT6.DisplayMedium.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[hxbkw.LksRT6.DisplaySmall.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[hxbkw.LksRT6.HeadlineLarge.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[hxbkw.LksRT6.HeadlineMedium.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[hxbkw.LksRT6.HeadlineSmall.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[hxbkw.LksRT6.TitleLarge.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[hxbkw.LksRT6.TitleMedium.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[hxbkw.LksRT6.TitleSmall.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[hxbkw.LksRT6.BodyLarge.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[hxbkw.LksRT6.BodyMedium.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[hxbkw.LksRT6.BodySmall.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[hxbkw.LksRT6.LabelLarge.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[hxbkw.LksRT6.LabelMedium.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[hxbkw.LksRT6.LabelSmall.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final FOuNY invoke() {
            return new FOuNY(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        }
    }

    public static final androidx.compose.runtime.HUx1xD aXYSYCVY() {
        return eszJ2B0a;
    }

    public static final androidx.compose.ui.text.ZTkvew3 eLbhX59K(hxbkw.LksRT6 lksRT6, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1049072145, i10, -1, "androidx.compose.material3.<get-value> (Typography.kt:209)");
        }
        androidx.compose.ui.text.ZTkvew3 zTkvew3EszJ2B0a = eszJ2B0a(RNKsLmd.eszJ2B0a.eLbhX59K(sFMiYa, 6), lksRT6);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return zTkvew3EszJ2B0a;
    }

    public static final androidx.compose.ui.text.ZTkvew3 eszJ2B0a(FOuNY fOuNY, hxbkw.LksRT6 lksRT6) {
        switch (AAnYcst.eszJ2B0a[lksRT6.ordinal()]) {
            case 1:
                return fOuNY.zDWsfFRp();
            case 2:
                return fOuNY.ivfTYNl();
            case 3:
                return fOuNY.osx7Pl0E();
            case 4:
                return fOuNY.dUI84();
            case 5:
                return fOuNY.oZ7qYn();
            case 6:
                return fOuNY.rjljd6i();
            case 7:
                return fOuNY.uTIfLNK0();
            case 8:
                return fOuNY.uYRSwDm();
            case 9:
                return fOuNY.yxejkub();
            case 10:
                return fOuNY.eszJ2B0a();
            case 11:
                return fOuNY.aXYSYCVY();
            case 12:
                return fOuNY.eLbhX59K();
            case 13:
                return fOuNY.zPJpxWz();
            case 14:
                return fOuNY.qLLw0g();
            case 15:
                return fOuNY.q1ORKN();
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
