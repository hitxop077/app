package p269io.reactivex.rxjava3.internal.operators.observable;

import Qa.Bv3FS;
import Qa.VI3TfJlk;
import Sa.AAnYcst;
import Ta.GU39Hcg;
import Za.MY3jR;
import java.util.concurrent.Callable;
import p269io.reactivex.rxjava3.internal.observers.LNd998w;
import p269io.reactivex.rxjava3.internal.util.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b extends Bv3FS implements GU39Hcg {
    public final Callable njNibPNp;

    public XbU7b(Callable callable) {
        this.njNibPNp = callable;
    }

    @Override // Ta.GU39Hcg
    public Object get() {
        return N1vNRFSd.eLbhX59K(this.njNibPNp.call(), "The Callable returned a null value.");
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        LNd998w lNd998w = new LNd998w(vI3TfJlk);
        vI3TfJlk.onSubscribe(lNd998w);
        if (lNd998w.isDisposed()) {
            return;
        }
        try {
            lNd998w.complete(N1vNRFSd.eLbhX59K(this.njNibPNp.call(), "Callable returned a null value."));
        } catch (Throwable th2) {
            AAnYcst.aXYSYCVY(th2);
            if (lNd998w.isDisposed()) {
                MY3jR.mTWLV(th2);
            } else {
                vI3TfJlk.onError(th2);
            }
        }
    }
}
