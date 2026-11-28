package p269io.reactivex.rxjava3.internal.operators.flowable;

import Qa.N1vNRFSd;
import Ta.LNd998w;
import ju.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI extends AAnYcst {
    public final LNd998w gmzPK;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends p269io.reactivex.rxjava3.internal.operators.flowable.MY3jR {
        private static final long serialVersionUID = 163080509307634843L;
        final LNd998w onDropped;

        public MY3jR(AAnYcst aAnYcst, LNd998w lNd998w) {
            super(aAnYcst);
            this.onDropped = lNd998w;
        }

        @Override // p269io.reactivex.rxjava3.internal.operators.flowable.MY3jR, ju.AAnYcst
        public void onNext(Object obj) {
            Object andSet = this.current.getAndSet(obj);
            LNd998w lNd998w = this.onDropped;
            if (lNd998w != null && andSet != null) {
                try {
                    lNd998w.accept(andSet);
                } catch (Throwable th2) {
                    Sa.AAnYcst.aXYSYCVY(th2);
                    this.upstream.cancel();
                    this.downstream.onError(th2);
                }
            }
            drain();
        }
    }

    public Lx1jI(N1vNRFSd n1vNRFSd, LNd998w lNd998w) {
        super(n1vNRFSd);
        this.gmzPK = lNd998w;
    }

    @Override // Qa.N1vNRFSd
    public void yxejkub(AAnYcst aAnYcst) {
        this.vo5p9AUA.uYRSwDm(new MY3jR(aAnYcst, this.gmzPK));
    }
}
