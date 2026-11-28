package androidx.work.impl;

import androidx.work.WorkerParameters;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ECK8f implements FsJiNjAN {
    public final k5en3m.AAnYcst aXYSYCVY;
    public final AXWzg4r eszJ2B0a;

    public ECK8f(AXWzg4r processor, k5en3m.AAnYcst workTaskExecutor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(workTaskExecutor, "workTaskExecutor");
        this.eszJ2B0a = processor;
        this.aXYSYCVY = workTaskExecutor;
    }

    public static final void dUI84(ECK8f eCK8f, RkdvoZ rkdvoZ, WorkerParameters.MY3jR mY3jR) throws Throwable {
        eCK8f.eszJ2B0a.mTWLV(rkdvoZ, mY3jR);
    }

    @Override // androidx.work.impl.FsJiNjAN
    public void eLbhX59K(final RkdvoZ workSpecId, final WorkerParameters.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.aXYSYCVY.aXYSYCVY(new Runnable() { // from class: androidx.work.impl.Kuh1mAB7
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                ECK8f.dUI84(this.njNibPNp, workSpecId, mY3jR);
            }
        });
    }

    @Override // androidx.work.impl.FsJiNjAN
    public void zDWsfFRp(RkdvoZ workSpecId, int i10) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        this.aXYSYCVY.aXYSYCVY(new androidx.work.impl.utils.Qq2TyU2J(this.eszJ2B0a, workSpecId, false, i10));
    }
}
