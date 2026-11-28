package androidx.compose.animation.core;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JQAVH {
    public static final Gyx10a aXYSYCVY(Wg91SLQ wg91SLQ, Object obj) {
        if (obj == null) {
            return null;
        }
        return (Gyx10a) wg91SLQ.eszJ2B0a().invoke(obj);
    }

    public static final ZnYtB8l dUI84(int i10, AliKj1I aliKj1I, VX4rr vX4rr, long j10) {
        return new ZnYtB8l(i10, aliKj1I, vX4rr, j10, null);
    }

    public static final HicDZW eLbhX59K(HicDZW hicDZW, long j10) {
        return new IJQvNt(hicDZW, j10);
    }

    public static /* synthetic */ QChIE25g ivfTYNl(AliKj1I aliKj1I, VX4rr vX4rr, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            vX4rr = VX4rr.Restart;
        }
        if ((i10 & 4) != 0) {
            j10 = KpPYc30.eLbhX59K(0, 0, 2, null);
        }
        return zDWsfFRp(aliKj1I, vX4rr, j10);
    }

    public static /* synthetic */ ZnYtB8l oZ7qYn(int i10, AliKj1I aliKj1I, VX4rr vX4rr, long j10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            vX4rr = VX4rr.Restart;
        }
        if ((i11 & 8) != 0) {
            j10 = KpPYc30.eLbhX59K(0, 0, 2, null);
        }
        return dUI84(i10, aliKj1I, vX4rr, j10);
    }

    public static final CWlPQz9u osx7Pl0E(Function1 function1) {
        CWlPQz9u.AAnYcst aAnYcst = new CWlPQz9u.AAnYcst();
        function1.invoke(aAnYcst);
        return new CWlPQz9u(aAnYcst);
    }

    public static /* synthetic */ CuakH3s9 q1ORKN(float f10, float f11, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            f10 = 1.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 1500.0f;
        }
        if ((i10 & 4) != 0) {
            obj = null;
        }
        return qLLw0g(f10, f11, obj);
    }

    public static final CuakH3s9 qLLw0g(float f10, float f11, Object obj) {
        return new CuakH3s9(f10, f11, obj);
    }

    public static final B7egvu rjljd6i(int i10) {
        return new B7egvu(i10);
    }

    public static final AjKBk uTIfLNK0(int i10, int i11, ItX6BnZf itX6BnZf) {
        return new AjKBk(i10, i11, itX6BnZf);
    }

    public static /* synthetic */ AjKBk uYRSwDm(int i10, int i11, ItX6BnZf itX6BnZf, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 300;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            itX6BnZf = ZKBAd.zDWsfFRp();
        }
        return uTIfLNK0(i10, i11, itX6BnZf);
    }

    public static final QChIE25g zDWsfFRp(AliKj1I aliKj1I, VX4rr vX4rr, long j10) {
        return new QChIE25g(aliKj1I, vX4rr, j10, null);
    }

    public static /* synthetic */ B7egvu zPJpxWz(int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return rjljd6i(i10);
    }
}
