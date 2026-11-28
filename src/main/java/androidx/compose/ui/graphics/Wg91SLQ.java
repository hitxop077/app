package androidx.compose.ui.graphics;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface Wg91SLQ {
    static /* synthetic */ void n84TFkA9(Wg91SLQ wg91SLQ, float f10, float f11, float f12, float f13, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i11 & 16) != 0) {
            i10 = LzHtV.eszJ2B0a.aXYSYCVY();
        }
        wg91SLQ.aXYSYCVY(f10, f11, f12, f13, i10);
    }

    static /* synthetic */ void rtsRj(Wg91SLQ wg91SLQ, FjpcyPCD fjpcyPCD, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            i10 = LzHtV.eszJ2B0a.aXYSYCVY();
        }
        wg91SLQ.ivfTYNl(fjpcyPCD, i10);
    }

    static /* synthetic */ void yxejkub(Wg91SLQ wg91SLQ, fu36n3.HicDZW hicDZW, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            i10 = LzHtV.eszJ2B0a.aXYSYCVY();
        }
        wg91SLQ.mTWLV(hicDZW, i10);
    }

    void aXYSYCVY(float f10, float f11, float f12, float f13, int i10);

    void bsO5Vo(long j10, long j11, PEHS84h pEHS84h);

    void c1pvtY();

    void dUI84(ZwLPSrZ zwLPSrZ, long j10, long j11, long j12, long j13, PEHS84h pEHS84h);

    void eImdmIyv(float[] fArr);

    void eLbhX59K(float f10, float f11);

    void eTQUrp(long j10, float f10, PEHS84h pEHS84h);

    void ivfTYNl(FjpcyPCD fjpcyPCD, int i10);

    default void jAM6dcNA(fu36n3.HicDZW hicDZW, PEHS84h pEHS84h) {
        q1ORKN(hicDZW.rjljd6i(), hicDZW.q1ORKN(), hicDZW.zPJpxWz(), hicDZW.ivfTYNl(), pEHS84h);
    }

    void mK94T(FjpcyPCD fjpcyPCD, PEHS84h pEHS84h);

    default void mTWLV(fu36n3.HicDZW hicDZW, int i10) {
        aXYSYCVY(hicDZW.rjljd6i(), hicDZW.q1ORKN(), hicDZW.zPJpxWz(), hicDZW.ivfTYNl(), i10);
    }

    void nyeBEo(float f10, float f11, float f12, float f13, float f14, float f15, PEHS84h pEHS84h);

    void oZ7qYn(fu36n3.HicDZW hicDZW, PEHS84h pEHS84h);

    void osx7Pl0E(int i10, List list, PEHS84h pEHS84h);

    void oyaOvpOs();

    void q1ORKN(float f10, float f11, float f12, float f13, PEHS84h pEHS84h);

    void qLLw0g(float f10, float f11);

    void rJCQt16();

    void rjljd6i(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, PEHS84h pEHS84h);

    void sMxPLer(float f10);

    void uTIfLNK0(float f10, float f11, float f12, float f13, PEHS84h pEHS84h);

    void uYRSwDm(ZwLPSrZ zwLPSrZ, long j10, PEHS84h pEHS84h);

    void zPJpxWz();
}
