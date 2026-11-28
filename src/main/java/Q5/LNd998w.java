package Q5;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public final S5.MY3jR eszJ2B0a;

    public LNd998w(S5.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public final void aXYSYCVY(P5.AAnYcst warmupReason, long j10, int i10) {
        Intrinsics.checkNotNullParameter(warmupReason, "warmupReason");
        S5.MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.aXYSYCVY("IntegrityWarmup", "Success", warmupReason.name(), "", i10, j10);
        }
    }

    public final void eLbhX59K(P5.AAnYcst warmupReason, String errorMsg, int i10, int i11) {
        Intrinsics.checkNotNullParameter(warmupReason, "warmupReason");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        S5.MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.aXYSYCVY("IntegrityWarmup", "Failure", warmupReason.name(), errorMsg, i10, i11);
        }
    }

    public final void eszJ2B0a(long j10) {
        S5.MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.aXYSYCVY("IntegrityTokenGeneration", "Success", "", "", 0, j10);
        }
    }

    public final void zDWsfFRp(String errorMsg, int i10) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        S5.MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.aXYSYCVY("IntegrityTokenGeneration", "Failure", String.valueOf(i10), errorMsg, 0, 0L);
        }
    }
}
