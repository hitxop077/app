package Qa;

import java.util.Objects;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class N1vNRFSd<T> implements ju.MY3jR {
    public static final int njNibPNp = Math.max(1, Integer.getInteger("rx3.buffer-size", 128).intValue());

    public static int aXYSYCVY() {
        return njNibPNp;
    }

    public static N1vNRFSd eLbhX59K(W7Cnq5 w7Cnq5, MY3jR mY3jR) {
        Objects.requireNonNull(w7Cnq5, "source is null");
        Objects.requireNonNull(mY3jR, "mode is null");
        return Za.MY3jR.qLLw0g(new p269io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8(w7Cnq5, mY3jR));
    }

    public final N1vNRFSd dUI84(Gyx10a gyx10a, boolean z10, int i10) {
        Objects.requireNonNull(gyx10a, "scheduler is null");
        Va.AAnYcst.aXYSYCVY(i10, "bufferSize");
        return Za.MY3jR.qLLw0g(new p269io.reactivex.rxjava3.internal.operators.flowable.W7Cnq5(this, gyx10a, z10, i10));
    }

    @Override // ju.MY3jR
    public final void eszJ2B0a(ju.AAnYcst aAnYcst) {
        if (aAnYcst instanceof GU39Hcg) {
            uYRSwDm((GU39Hcg) aAnYcst);
        } else {
            Objects.requireNonNull(aAnYcst, "subscriber is null");
            uYRSwDm(new p269io.reactivex.rxjava3.internal.subscribers.AAnYcst(aAnYcst));
        }
    }

    public final N1vNRFSd ivfTYNl(Ta.N1vNRFSd n1vNRFSd, boolean z10, int i10) {
        Objects.requireNonNull(n1vNRFSd, "mapper is null");
        Va.AAnYcst.aXYSYCVY(i10, "maxConcurrency");
        return Za.MY3jR.qLLw0g(new p269io.reactivex.rxjava3.internal.operators.flowable.LNd998w(this, n1vNRFSd, z10, i10));
    }

    public final N1vNRFSd jAM6dcNA(Gyx10a gyx10a) {
        Objects.requireNonNull(gyx10a, "scheduler is null");
        return Za.MY3jR.qLLw0g(new p269io.reactivex.rxjava3.internal.operators.flowable.VVpVRy(this, gyx10a));
    }

    public final N1vNRFSd mTWLV(Gyx10a gyx10a) {
        Objects.requireNonNull(gyx10a, "scheduler is null");
        return rJCQt16(gyx10a, !(this instanceof p269io.reactivex.rxjava3.internal.operators.flowable.RFQ3AA8));
    }

    public final N1vNRFSd oZ7qYn() {
        return rjljd6i(aXYSYCVY(), false, true);
    }

    public final N1vNRFSd osx7Pl0E(Gyx10a gyx10a) {
        return dUI84(gyx10a, false, aXYSYCVY());
    }

    public final Ra.RFQ3AA8 q1ORKN(Ta.LNd998w lNd998w, Ta.LNd998w lNd998w2) {
        return uTIfLNK0(lNd998w, lNd998w2, Va.MY3jR.eLbhX59K);
    }

    public final N1vNRFSd qLLw0g() {
        return Za.MY3jR.qLLw0g(new p269io.reactivex.rxjava3.internal.operators.flowable.Lx1jI(this, null));
    }

    public final N1vNRFSd rJCQt16(Gyx10a gyx10a, boolean z10) {
        Objects.requireNonNull(gyx10a, "scheduler is null");
        return Za.MY3jR.qLLw0g(new p269io.reactivex.rxjava3.internal.operators.flowable.Bv3FS(this, gyx10a, z10));
    }

    public final N1vNRFSd rjljd6i(int i10, boolean z10, boolean z11) {
        Va.AAnYcst.aXYSYCVY(i10, "capacity");
        return Za.MY3jR.qLLw0g(new p269io.reactivex.rxjava3.internal.operators.flowable.GU39Hcg(this, i10, z11, z10, Va.MY3jR.eLbhX59K, Va.MY3jR.eszJ2B0a()));
    }

    public final Ra.RFQ3AA8 uTIfLNK0(Ta.LNd998w lNd998w, Ta.LNd998w lNd998w2, Ta.MY3jR mY3jR) {
        Objects.requireNonNull(lNd998w, "onNext is null");
        Objects.requireNonNull(lNd998w2, "onError is null");
        Objects.requireNonNull(mY3jR, "onComplete is null");
        p269io.reactivex.rxjava3.internal.subscribers.MY3jR mY3jR2 = new p269io.reactivex.rxjava3.internal.subscribers.MY3jR(lNd998w, lNd998w2, mY3jR, p269io.reactivex.rxjava3.internal.operators.flowable.XbU7b.INSTANCE);
        uYRSwDm(mY3jR2);
        return mY3jR2;
    }

    public final void uYRSwDm(GU39Hcg gU39Hcg) {
        Objects.requireNonNull(gU39Hcg, "subscriber is null");
        try {
            ju.AAnYcst aAnYcstSMxPLer = Za.MY3jR.sMxPLer(this, gU39Hcg);
            Objects.requireNonNull(aAnYcstSMxPLer, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            yxejkub(aAnYcstSMxPLer);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th2) {
            Sa.AAnYcst.aXYSYCVY(th2);
            Za.MY3jR.mTWLV(th2);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th2);
            throw nullPointerException;
        }
    }

    public abstract void yxejkub(ju.AAnYcst aAnYcst);

    public final N1vNRFSd zDWsfFRp(Ta.N1vNRFSd n1vNRFSd) {
        return ivfTYNl(n1vNRFSd, false, IntCompanionObject.MAX_VALUE);
    }

    public final N1vNRFSd zPJpxWz() {
        return Za.MY3jR.qLLw0g(new p269io.reactivex.rxjava3.internal.operators.flowable.HicDZW(this));
    }
}
