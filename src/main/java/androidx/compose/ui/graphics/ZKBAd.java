package androidx.compose.ui.graphics;

import android.graphics.BlendMode;
import android.graphics.PorterDuff;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZKBAd {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[BlendMode.values().length];
            try {
                iArr[BlendMode.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlendMode.SRC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BlendMode.DST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BlendMode.SRC_OVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BlendMode.DST_OVER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BlendMode.SRC_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BlendMode.DST_IN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[BlendMode.SRC_OUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[BlendMode.DST_OUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[BlendMode.SRC_ATOP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[BlendMode.DST_ATOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[BlendMode.XOR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[BlendMode.PLUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[BlendMode.MODULATE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[BlendMode.SCREEN.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[BlendMode.OVERLAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[BlendMode.DARKEN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[BlendMode.LIGHTEN.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[BlendMode.COLOR_DODGE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[BlendMode.COLOR_BURN.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[BlendMode.HARD_LIGHT.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[BlendMode.SOFT_LIGHT.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[BlendMode.DIFFERENCE.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[BlendMode.EXCLUSION.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[BlendMode.MULTIPLY.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[BlendMode.HUE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[BlendMode.SATURATION.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[BlendMode.COLOR.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[BlendMode.LUMINOSITY.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final int aXYSYCVY(BlendMode blendMode) {
        switch (MY3jR.eszJ2B0a[blendMode.ordinal()]) {
            case 1:
                return CuakH3s9.eszJ2B0a.eszJ2B0a();
            case 2:
                return CuakH3s9.eszJ2B0a.c1pvtY();
            case 3:
                return CuakH3s9.eszJ2B0a.dUI84();
            case 4:
                return CuakH3s9.eszJ2B0a.nyeBEo();
            case 5:
                return CuakH3s9.eszJ2B0a.qLLw0g();
            case 6:
                return CuakH3s9.eszJ2B0a.mK94T();
            case 7:
                return CuakH3s9.eszJ2B0a.rjljd6i();
            case 8:
                return CuakH3s9.eszJ2B0a.eTQUrp();
            case 9:
                return CuakH3s9.eszJ2B0a.zPJpxWz();
            case 10:
                return CuakH3s9.eszJ2B0a.eImdmIyv();
            case 11:
                return CuakH3s9.eszJ2B0a.oZ7qYn();
            case 12:
                return CuakH3s9.eszJ2B0a.wtGiK9b();
            case 13:
                return CuakH3s9.eszJ2B0a.oyaOvpOs();
            case 14:
                return CuakH3s9.eszJ2B0a.rJCQt16();
            case 15:
                return CuakH3s9.eszJ2B0a.bsO5Vo();
            case 16:
                return CuakH3s9.eszJ2B0a.rtsRj();
            case 17:
                return CuakH3s9.eszJ2B0a.ivfTYNl();
            case 18:
                return CuakH3s9.eszJ2B0a.yxejkub();
            case 19:
                return CuakH3s9.eszJ2B0a.zDWsfFRp();
            case 20:
                return CuakH3s9.eszJ2B0a.eLbhX59K();
            case 21:
                return CuakH3s9.eszJ2B0a.uTIfLNK0();
            case 22:
                return CuakH3s9.eszJ2B0a.sMxPLer();
            case 23:
                return CuakH3s9.eszJ2B0a.osx7Pl0E();
            case 24:
                return CuakH3s9.eszJ2B0a.q1ORKN();
            case 25:
                return CuakH3s9.eszJ2B0a.jAM6dcNA();
            case 26:
                return CuakH3s9.eszJ2B0a.uYRSwDm();
            case 27:
                return CuakH3s9.eszJ2B0a.n84TFkA9();
            case 28:
                return CuakH3s9.eszJ2B0a.aXYSYCVY();
            case 29:
                return CuakH3s9.eszJ2B0a.mTWLV();
            default:
                return CuakH3s9.eszJ2B0a.nyeBEo();
        }
    }

    public static final PorterDuff.Mode eLbhX59K(int i10) {
        CuakH3s9.MY3jR mY3jR = CuakH3s9.eszJ2B0a;
        if (CuakH3s9.gA0EO(i10, mY3jR.eszJ2B0a())) {
            return PorterDuff.Mode.CLEAR;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.c1pvtY())) {
            return PorterDuff.Mode.SRC;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.dUI84())) {
            return PorterDuff.Mode.DST;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.nyeBEo())) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.qLLw0g())) {
            return PorterDuff.Mode.DST_OVER;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.mK94T())) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.rjljd6i())) {
            return PorterDuff.Mode.DST_IN;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.eTQUrp())) {
            return PorterDuff.Mode.SRC_OUT;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.zPJpxWz())) {
            return PorterDuff.Mode.DST_OUT;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.eImdmIyv())) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.oZ7qYn())) {
            return PorterDuff.Mode.DST_ATOP;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.wtGiK9b())) {
            return PorterDuff.Mode.XOR;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.oyaOvpOs())) {
            return PorterDuff.Mode.ADD;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.bsO5Vo())) {
            return PorterDuff.Mode.SCREEN;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.rtsRj())) {
            return PorterDuff.Mode.OVERLAY;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.ivfTYNl())) {
            return PorterDuff.Mode.DARKEN;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.yxejkub())) {
            return PorterDuff.Mode.LIGHTEN;
        }
        return CuakH3s9.gA0EO(i10, mY3jR.rJCQt16()) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }

    public static final BlendMode eszJ2B0a(int i10) {
        CuakH3s9.MY3jR mY3jR = CuakH3s9.eszJ2B0a;
        if (CuakH3s9.gA0EO(i10, mY3jR.eszJ2B0a())) {
            return BlendMode.CLEAR;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.c1pvtY())) {
            return BlendMode.SRC;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.dUI84())) {
            return BlendMode.DST;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.nyeBEo())) {
            return BlendMode.SRC_OVER;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.qLLw0g())) {
            return BlendMode.DST_OVER;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.mK94T())) {
            return BlendMode.SRC_IN;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.rjljd6i())) {
            return BlendMode.DST_IN;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.eTQUrp())) {
            return BlendMode.SRC_OUT;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.zPJpxWz())) {
            return BlendMode.DST_OUT;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.eImdmIyv())) {
            return BlendMode.SRC_ATOP;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.oZ7qYn())) {
            return BlendMode.DST_ATOP;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.wtGiK9b())) {
            return BlendMode.XOR;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.oyaOvpOs())) {
            return BlendMode.PLUS;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.rJCQt16())) {
            return BlendMode.MODULATE;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.bsO5Vo())) {
            return BlendMode.SCREEN;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.rtsRj())) {
            return BlendMode.OVERLAY;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.ivfTYNl())) {
            return BlendMode.DARKEN;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.yxejkub())) {
            return BlendMode.LIGHTEN;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.zDWsfFRp())) {
            return BlendMode.COLOR_DODGE;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.eLbhX59K())) {
            return BlendMode.COLOR_BURN;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.uTIfLNK0())) {
            return BlendMode.HARD_LIGHT;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.sMxPLer())) {
            return BlendMode.SOFT_LIGHT;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.osx7Pl0E())) {
            return BlendMode.DIFFERENCE;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.q1ORKN())) {
            return BlendMode.EXCLUSION;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.jAM6dcNA())) {
            return BlendMode.MULTIPLY;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.uYRSwDm())) {
            return BlendMode.HUE;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.n84TFkA9())) {
            return BlendMode.SATURATION;
        }
        if (CuakH3s9.gA0EO(i10, mY3jR.aXYSYCVY())) {
            return BlendMode.COLOR;
        }
        return CuakH3s9.gA0EO(i10, mY3jR.mTWLV()) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }
}
