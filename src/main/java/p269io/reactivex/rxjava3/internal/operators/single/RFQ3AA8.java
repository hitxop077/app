package p269io.reactivex.rxjava3.internal.operators.single;

import Qa.AXWzg4r;
import Qa.Gyx10a;
import Qa.Jg4Z0Io9;
import Qa.NUIvmoc;
import Ua.AAnYcst;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 extends NUIvmoc {
    public final Gyx10a aXYSYCVY;
    public final Jg4Z0Io9 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AtomicReference implements AXWzg4r, Ra.RFQ3AA8, Runnable {
        private static final long serialVersionUID = 3528003840217436037L;
        final AXWzg4r downstream;
        Throwable error;
        final Gyx10a scheduler;
        Object value;

        public MY3jR(AXWzg4r aXWzg4r, Gyx10a gyx10a) {
            this.downstream = aXWzg4r;
            this.scheduler = gyx10a;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            AAnYcst.dispose(this);
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return AAnYcst.isDisposed((Ra.RFQ3AA8) get());
        }

        @Override // Qa.AXWzg4r
        public void onError(Throwable th2) {
            this.error = th2;
            AAnYcst.replace(this, this.scheduler.zDWsfFRp(this));
        }

        @Override // Qa.AXWzg4r
        public void onSubscribe(Ra.RFQ3AA8 rfq3aa8) {
            if (AAnYcst.setOnce(this, rfq3aa8)) {
                this.downstream.onSubscribe(this);
            }
        }

        @Override // Qa.AXWzg4r
        public void onSuccess(Object obj) {
            this.value = obj;
            AAnYcst.replace(this, this.scheduler.zDWsfFRp(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th2 = this.error;
            if (th2 != null) {
                this.downstream.onError(th2);
            } else {
                this.downstream.onSuccess(this.value);
            }
        }
    }

    public RFQ3AA8(Jg4Z0Io9 jg4Z0Io9, Gyx10a gyx10a) {
        this.eszJ2B0a = jg4Z0Io9;
        this.aXYSYCVY = gyx10a;
    }

    @Override // Qa.NUIvmoc
    public void dUI84(AXWzg4r aXWzg4r) {
        this.eszJ2B0a.eszJ2B0a(new MY3jR(aXWzg4r, this.aXYSYCVY));
    }
}
