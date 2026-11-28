package Qa;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Bv3FS<T> implements U080F {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Qa.MY3jR.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Qa.MY3jR.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Qa.MY3jR.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Qa.MY3jR.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[Qa.MY3jR.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static int aXYSYCVY() {
        return N1vNRFSd.aXYSYCVY();
    }

    public static Bv3FS eLbhX59K(SFMiYa sFMiYa) {
        Objects.requireNonNull(sFMiYa, "source is null");
        return Za.MY3jR.uTIfLNK0(new p269io.reactivex.rxjava3.internal.operators.observable.AAnYcst(sFMiYa));
    }

    public static Bv3FS rjljd6i(Callable callable) {
        Objects.requireNonNull(callable, "callable is null");
        return Za.MY3jR.uTIfLNK0(new p269io.reactivex.rxjava3.internal.operators.observable.XbU7b(callable));
    }

    public final Bv3FS dUI84(Ta.N1vNRFSd n1vNRFSd) {
        Objects.requireNonNull(n1vNRFSd, "keySelector is null");
        return Za.MY3jR.uTIfLNK0(new p269io.reactivex.rxjava3.internal.operators.observable.LNd998w(this, n1vNRFSd, Va.AAnYcst.eszJ2B0a()));
    }

    @Override // Qa.U080F
    public final void eszJ2B0a(VI3TfJlk vI3TfJlk) {
        Objects.requireNonNull(vI3TfJlk, "observer is null");
        try {
            VI3TfJlk vI3TfJlkN84TFkA9 = Za.MY3jR.n84TFkA9(this, vI3TfJlk);
            Objects.requireNonNull(vI3TfJlkN84TFkA9, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            rtsRj(vI3TfJlkN84TFkA9);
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

    public final Bv3FS ivfTYNl(long j10, TimeUnit timeUnit, Gyx10a gyx10a) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(gyx10a, "scheduler is null");
        return Za.MY3jR.uTIfLNK0(new p269io.reactivex.rxjava3.internal.operators.observable.RFQ3AA8(this, j10, timeUnit, gyx10a, null));
    }

    public final Ra.RFQ3AA8 jAM6dcNA(Ta.LNd998w lNd998w, Ta.LNd998w lNd998w2, Ta.MY3jR mY3jR) {
        Objects.requireNonNull(lNd998w, "onNext is null");
        Objects.requireNonNull(lNd998w2, "onError is null");
        Objects.requireNonNull(mY3jR, "onComplete is null");
        p269io.reactivex.rxjava3.internal.observers.N1vNRFSd n1vNRFSd = new p269io.reactivex.rxjava3.internal.observers.N1vNRFSd(lNd998w, lNd998w2, mY3jR, Va.MY3jR.eszJ2B0a());
        eszJ2B0a(n1vNRFSd);
        return n1vNRFSd;
    }

    public final Ra.RFQ3AA8 mTWLV(Ta.LNd998w lNd998w) {
        return jAM6dcNA(lNd998w, Va.MY3jR.osx7Pl0E, Va.MY3jR.eLbhX59K);
    }

    public final N1vNRFSd n84TFkA9(Qa.MY3jR mY3jR) {
        Objects.requireNonNull(mY3jR, "strategy is null");
        p269io.reactivex.rxjava3.internal.operators.flowable.N1vNRFSd n1vNRFSd = new p269io.reactivex.rxjava3.internal.operators.flowable.N1vNRFSd(this);
        int i10 = MY3jR.eszJ2B0a[mY3jR.ordinal()];
        if (i10 == 1) {
            return n1vNRFSd.zPJpxWz();
        }
        if (i10 == 2) {
            return n1vNRFSd.qLLw0g();
        }
        if (i10 != 3) {
            return i10 != 4 ? n1vNRFSd.oZ7qYn() : Za.MY3jR.qLLw0g(new p269io.reactivex.rxjava3.internal.operators.flowable.JQAVH(n1vNRFSd));
        }
        return n1vNRFSd;
    }

    public final Bv3FS oZ7qYn(Ta.W7Cnq5 w7Cnq5) {
        Objects.requireNonNull(w7Cnq5, "predicate is null");
        return Za.MY3jR.uTIfLNK0(new p269io.reactivex.rxjava3.internal.operators.observable.N1vNRFSd(this, w7Cnq5));
    }

    public final Bv3FS osx7Pl0E() {
        return dUI84(Va.MY3jR.aXYSYCVY());
    }

    public final Bv3FS oyaOvpOs(Gyx10a gyx10a) {
        Objects.requireNonNull(gyx10a, "scheduler is null");
        return Za.MY3jR.uTIfLNK0(new p269io.reactivex.rxjava3.internal.operators.observable.Bv3FS(this, gyx10a));
    }

    public final Bv3FS q1ORKN(Gyx10a gyx10a) {
        return uTIfLNK0(gyx10a, false, aXYSYCVY());
    }

    public final Bv3FS qLLw0g(Ta.N1vNRFSd n1vNRFSd) {
        Objects.requireNonNull(n1vNRFSd, "mapper is null");
        return Za.MY3jR.uTIfLNK0(new p269io.reactivex.rxjava3.internal.operators.observable.GU39Hcg(this, n1vNRFSd));
    }

    public final Ra.RFQ3AA8 rJCQt16(Ta.LNd998w lNd998w, Ta.LNd998w lNd998w2) {
        return jAM6dcNA(lNd998w, lNd998w2, Va.MY3jR.eLbhX59K);
    }

    public abstract void rtsRj(VI3TfJlk vI3TfJlk);

    public final Bv3FS uTIfLNK0(Gyx10a gyx10a, boolean z10, int i10) {
        Objects.requireNonNull(gyx10a, "scheduler is null");
        Va.AAnYcst.aXYSYCVY(i10, "bufferSize");
        return Za.MY3jR.uTIfLNK0(new p269io.reactivex.rxjava3.internal.operators.observable.HicDZW(this, gyx10a, z10, i10));
    }

    public final HicDZW uYRSwDm() {
        return Za.MY3jR.q1ORKN(new p269io.reactivex.rxjava3.internal.operators.observable.JQAVH(this));
    }

    public final NUIvmoc yxejkub() {
        return Za.MY3jR.uYRSwDm(new p269io.reactivex.rxjava3.internal.operators.observable.Lx1jI(this, null));
    }

    public final Bv3FS zDWsfFRp(long j10, TimeUnit timeUnit) {
        return ivfTYNl(j10, timeUnit, p014ab.MY3jR.eszJ2B0a());
    }

    public final AAnYcst zPJpxWz() {
        return Za.MY3jR.zPJpxWz(new p269io.reactivex.rxjava3.internal.operators.observable.W7Cnq5(this));
    }
}
