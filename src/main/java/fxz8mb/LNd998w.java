package fxz8mb;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface LNd998w extends Bv3FS {
    default int e0iijGfH(float f10) {
        float fWsnPLH = wsnPLH(f10);
        return Float.isInfinite(fWsnPLH) ? IntCompanionObject.MAX_VALUE : Math.round(fWsnPLH);
    }

    float getDensity();

    default float n84TFkA9(int i10) {
        return GU39Hcg.qLLw0g(i10 / getDensity());
    }

    default float r1Qlf(long j10) {
        if (H8UuVVi.dUI84(Jg4Z0Io9.dUI84(j10), H8UuVVi.aXYSYCVY.aXYSYCVY())) {
            return wsnPLH(aNB31q(j10));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    default long r5PETn(long j10) {
        return j10 != 9205357640488583168L ? fu36n3.SFMiYa.eszJ2B0a(wsnPLH(Lx1jI.oZ7qYn(j10)), wsnPLH(Lx1jI.dUI84(j10))) : fu36n3.VVpVRy.aXYSYCVY.eszJ2B0a();
    }

    default long rrOpSI(float f10) {
        return elpzZmY(u4hrVG5i(f10));
    }

    default long sgXstV(long j10) {
        return j10 != 9205357640488583168L ? HicDZW.aXYSYCVY(u4hrVG5i(fu36n3.VVpVRy.rjljd6i(j10)), u4hrVG5i(fu36n3.VVpVRy.dUI84(j10))) : Lx1jI.aXYSYCVY.eszJ2B0a();
    }

    default float u4hrVG5i(float f10) {
        return GU39Hcg.qLLw0g(f10 / getDensity());
    }

    default int vY04b(long j10) {
        return Math.round(r1Qlf(j10));
    }

    default float wsnPLH(float f10) {
        return f10 * getDensity();
    }
}
