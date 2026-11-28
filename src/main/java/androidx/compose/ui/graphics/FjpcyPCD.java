package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface FjpcyPCD {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        CounterClockwise,
        Clockwise
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();
    }

    static /* synthetic */ void qLLw0g(FjpcyPCD fjpcyPCD, fu36n3.Lx1jI lx1jI, AAnYcst aAnYcst, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRoundRect");
        }
        if ((i10 & 2) != 0) {
            aAnYcst = AAnYcst.CounterClockwise;
        }
        fjpcyPCD.osx7Pl0E(lx1jI, aAnYcst);
    }

    static /* synthetic */ void rtsRj(FjpcyPCD fjpcyPCD, fu36n3.HicDZW hicDZW, AAnYcst aAnYcst, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addRect");
        }
        if ((i10 & 2) != 0) {
            aAnYcst = AAnYcst.CounterClockwise;
        }
        fjpcyPCD.dUI84(hicDZW, aAnYcst);
    }

    static /* synthetic */ void uTIfLNK0(FjpcyPCD fjpcyPCD, FjpcyPCD fjpcyPCD2, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA");
        }
        if ((i10 & 2) != 0) {
            j10 = fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        }
        fjpcyPCD.yxejkub(fjpcyPCD2, j10);
    }

    void aXYSYCVY(float f10, float f11);

    void close();

    void dUI84(fu36n3.HicDZW hicDZW, AAnYcst aAnYcst);

    void eLbhX59K(float f10, float f11, float f12, float f13, float f14, float f15);

    void eszJ2B0a(float f10, float f11);

    fu36n3.HicDZW getBounds();

    boolean isEmpty();

    void ivfTYNl(float f10, float f11, float f12, float f13, float f14, float f15);

    void jAM6dcNA(float f10, float f11, float f12, float f13);

    boolean mTWLV();

    void n84TFkA9(float f10, float f11);

    void oZ7qYn();

    void osx7Pl0E(fu36n3.Lx1jI lx1jI, AAnYcst aAnYcst);

    boolean oyaOvpOs(FjpcyPCD fjpcyPCD, FjpcyPCD fjpcyPCD2, int i10);

    int q1ORKN();

    void rJCQt16(int i10);

    void reset();

    void rjljd6i(long j10);

    void uYRSwDm(fu36n3.HicDZW hicDZW, float f10, float f11, boolean z10);

    void yxejkub(FjpcyPCD fjpcyPCD, long j10);

    void zDWsfFRp(float f10, float f11);

    void zPJpxWz(float f10, float f11, float f12, float f13);
}
