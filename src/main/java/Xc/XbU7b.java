package Xc;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.HUx1xD;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SFMiYa;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class XbU7b {
    public static final HUx1xD eszJ2B0a = LksRT6.zDWsfFRp(null, new Function0() { // from class: Xc.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.oZ7qYn();
        }
    }, 1, null);
    public static final HUx1xD aXYSYCVY = LksRT6.zDWsfFRp(null, new Function0() { // from class: Xc.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.osx7Pl0E();
        }
    }, 1, null);
    public static final HUx1xD eLbhX59K = LksRT6.zDWsfFRp(null, new Function0() { // from class: Xc.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return XbU7b.dUI84();
        }
    }, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Uc.MY3jR.values().length];
            try {
                iArr[Uc.MY3jR.PAYTM_LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_ULTRA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_PRO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_PRO_LIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_LIGHT_TRANSLUCENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_ULTRA_TRANSLUCENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_LIGHT_ACTION_BAR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_ULTRA_ACTION_BAR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_LIGHT_V3.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_DARK_V3.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_LIGHT_TRANSLUCENT_V3.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Uc.MY3jR.PAYTM_DARK_TRANSLUCENT_V3.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final Wc.MY3jR dUI84() {
        throw new IllegalStateException("Colors has not been provided in current theme");
    }

    public static final W7Cnq5 oZ7qYn() {
        throw new IllegalStateException("Typography has not been provided in current theme");
    }

    public static final Vc.MY3jR osx7Pl0E() {
        throw new IllegalStateException("Colors has not been provided in current theme");
    }

    public static final Unit q1ORKN(boolean z10, Function2 function2, int i10, SFMiYa sFMiYa, int i11) {
        zPJpxWz(z10, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(Uc.MY3jR mY3jR, Function2 function2, int i10, SFMiYa sFMiYa, int i11) {
        rjljd6i(mY3jR, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void rjljd6i(final Uc.MY3jR theme, final Function2 content, SFMiYa sFMiYa, final int i10) {
        int i11;
        W7Cnq5 w7Cnq5EszJ2B0a;
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(content, "content");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-333738519);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(theme) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(content) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-333738519, i11, -1, "net.one97.paytm.design.theme.typography.PaytmTheme (PaytmTheme.compose.kt:28)");
            }
            int[] iArr = MY3jR.eszJ2B0a;
            switch (iArr[theme.ordinal()]) {
                case 1:
                    w7Cnq5EszJ2B0a = HicDZW.eszJ2B0a();
                    break;
                case 2:
                    w7Cnq5EszJ2B0a = HicDZW.eszJ2B0a();
                    break;
                case 3:
                    w7Cnq5EszJ2B0a = HicDZW.eLbhX59K();
                    break;
                case 4:
                    w7Cnq5EszJ2B0a = HicDZW.eLbhX59K();
                    break;
                case 5:
                    w7Cnq5EszJ2B0a = HicDZW.eszJ2B0a();
                    break;
                case 6:
                    w7Cnq5EszJ2B0a = HicDZW.eLbhX59K();
                    break;
                case 7:
                    w7Cnq5EszJ2B0a = HicDZW.eszJ2B0a();
                    break;
                case 8:
                    w7Cnq5EszJ2B0a = HicDZW.eszJ2B0a();
                    break;
                case 9:
                    w7Cnq5EszJ2B0a = HicDZW.aXYSYCVY();
                    break;
                case 10:
                    w7Cnq5EszJ2B0a = HicDZW.aXYSYCVY();
                    break;
                case 11:
                    w7Cnq5EszJ2B0a = HicDZW.aXYSYCVY();
                    break;
                case 12:
                    w7Cnq5EszJ2B0a = HicDZW.aXYSYCVY();
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            switch (iArr[theme.ordinal()]) {
                case 1:
                case 4:
                case 5:
                case 7:
                    sFMiYaMK94T.rJCQt16(-489048049);
                    LksRT6.aXYSYCVY(new HTDmd[]{eszJ2B0a.zDWsfFRp(w7Cnq5EszJ2B0a), aXYSYCVY.zDWsfFRp(Vc.RFQ3AA8.eszJ2B0a())}, content, sFMiYaMK94T, (i11 & 112) | HTDmd.rjljd6i);
                    sFMiYaMK94T.uYRSwDm();
                    break;
                case 2:
                case 3:
                case 6:
                case 8:
                    sFMiYaMK94T.rJCQt16(-488744528);
                    LksRT6.aXYSYCVY(new HTDmd[]{eszJ2B0a.zDWsfFRp(w7Cnq5EszJ2B0a), aXYSYCVY.zDWsfFRp(Vc.AAnYcst.eszJ2B0a())}, content, sFMiYaMK94T, (i11 & 112) | HTDmd.rjljd6i);
                    sFMiYaMK94T.uYRSwDm();
                    break;
                case 9:
                case 11:
                    sFMiYaMK94T.rJCQt16(-488508277);
                    LksRT6.aXYSYCVY(new HTDmd[]{eszJ2B0a.zDWsfFRp(w7Cnq5EszJ2B0a), eLbhX59K.zDWsfFRp(Wc.RFQ3AA8.eszJ2B0a())}, content, sFMiYaMK94T, (i11 & 112) | HTDmd.rjljd6i);
                    sFMiYaMK94T.uYRSwDm();
                    break;
                case 10:
                case 12:
                    sFMiYaMK94T.rJCQt16(-488269236);
                    LksRT6.aXYSYCVY(new HTDmd[]{eszJ2B0a.zDWsfFRp(w7Cnq5EszJ2B0a), eLbhX59K.zDWsfFRp(Wc.AAnYcst.eszJ2B0a())}, content, sFMiYaMK94T, (i11 & 112) | HTDmd.rjljd6i);
                    sFMiYaMK94T.uYRSwDm();
                    break;
                default:
                    sFMiYaMK94T.rJCQt16(-1539800935);
                    sFMiYaMK94T.uYRSwDm();
                    throw new NoWhenBranchMatchedException();
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Xc.LNd998w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return XbU7b.qLLw0g(theme, content, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final HUx1xD uTIfLNK0() {
        return eLbhX59K;
    }

    public static final HUx1xD uYRSwDm() {
        return eszJ2B0a;
    }

    public static final void zPJpxWz(final boolean z10, final Function2 content, SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(content, "content");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(633806277);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(content) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(633806277, i11, -1, "net.one97.paytm.design.theme.typography.PaytmTheme (PaytmTheme.compose.kt:102)");
            }
            rjljd6i(z10 ? Uc.MY3jR.PAYTM_ULTRA : Uc.MY3jR.PAYTM_LIGHT, content, sFMiYaMK94T, i11 & 112);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: Xc.N1vNRFSd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return XbU7b.q1ORKN(z10, content, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
