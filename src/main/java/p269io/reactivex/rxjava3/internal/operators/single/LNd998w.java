package p269io.reactivex.rxjava3.internal.operators.single;

import Qa.AXWzg4r;
import Qa.Gyx10a;
import Qa.Jg4Z0Io9;
import Qa.NUIvmoc;
import Ra.RFQ3AA8;
import Ua.AAnYcst;
import Ua.N1vNRFSd;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w extends NUIvmoc {
    public final Gyx10a aXYSYCVY;
    public final Jg4Z0Io9 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AtomicReference implements AXWzg4r, RFQ3AA8, Runnable {
        private static final long serialVersionUID = 7000911171163930287L;
        final AXWzg4r downstream;
        final Jg4Z0Io9 source;
        final N1vNRFSd task = new N1vNRFSd();

        public MY3jR(AXWzg4r aXWzg4r, Jg4Z0Io9 jg4Z0Io9) {
            this.downstream = aXWzg4r;
            this.source = jg4Z0Io9;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            AAnYcst.dispose(this);
            this.task.dispose();
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return AAnYcst.isDisposed((RFQ3AA8) get());
        }

        @Override // Qa.AXWzg4r
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // Qa.AXWzg4r
        public void onSubscribe(RFQ3AA8 rfq3aa8) {
            AAnYcst.setOnce(this, rfq3aa8);
        }

        @Override // Qa.AXWzg4r
        public void onSuccess(Object obj) {
            this.downstream.onSuccess(obj);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.source.eszJ2B0a(this);
        }
    }

    public LNd998w(Jg4Z0Io9 jg4Z0Io9, Gyx10a gyx10a) {
        this.eszJ2B0a = jg4Z0Io9;
        this.aXYSYCVY = gyx10a;
    }

    @Override // Qa.NUIvmoc
    public void dUI84(AXWzg4r aXWzg4r) {
        MY3jR mY3jR = new MY3jR(aXWzg4r, this.eszJ2B0a);
        aXWzg4r.onSubscribe(mY3jR);
        mY3jR.task.replace(this.aXYSYCVY.zDWsfFRp(mY3jR));
    }
}
