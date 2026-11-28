package p269io.reactivex.rxjava3.internal.operators.single;

import Qa.AXWzg4r;
import Qa.JmXmcSi;
import Qa.NUIvmoc;
import Qa.O5Z56VT6;
import Ra.RFQ3AA8;
import Ua.AAnYcst;
import java.util.concurrent.atomic.AtomicReference;
import p269io.reactivex.rxjava3.internal.util.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends NUIvmoc {
    public final JmXmcSi eszJ2B0a;

    /* JADX INFO: renamed from: io.reactivex.rxjava3.internal.operators.single.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1450MY3jR extends AtomicReference implements O5Z56VT6, RFQ3AA8 {
        private static final long serialVersionUID = -2467358622224974244L;
        final AXWzg4r downstream;

        public C1450MY3jR(AXWzg4r aXWzg4r) {
            this.downstream = aXWzg4r;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            AAnYcst.dispose(this);
        }

        @Override // Qa.O5Z56VT6, Ra.RFQ3AA8
        public boolean isDisposed() {
            return AAnYcst.isDisposed((RFQ3AA8) get());
        }

        public void onError(Throwable th2) {
            if (tryOnError(th2)) {
                return;
            }
            Za.MY3jR.mTWLV(th2);
        }

        @Override // Qa.O5Z56VT6
        public void onSuccess(Object obj) {
            RFQ3AA8 rfq3aa8;
            Object obj2 = get();
            AAnYcst aAnYcst = AAnYcst.DISPOSED;
            if (obj2 == aAnYcst || (rfq3aa8 = (RFQ3AA8) getAndSet(aAnYcst)) == aAnYcst) {
                return;
            }
            try {
                if (obj == null) {
                    this.downstream.onError(N1vNRFSd.aXYSYCVY("onSuccess called with a null value."));
                } else {
                    this.downstream.onSuccess(obj);
                }
                if (rfq3aa8 != null) {
                    rfq3aa8.dispose();
                }
            } catch (Throwable th2) {
                if (rfq3aa8 != null) {
                    rfq3aa8.dispose();
                }
                throw th2;
            }
        }

        public void setCancellable(Ta.RFQ3AA8 rfq3aa8) {
            setDisposable(new Ua.MY3jR(rfq3aa8));
        }

        public void setDisposable(RFQ3AA8 rfq3aa8) {
            AAnYcst.set(this, rfq3aa8);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", C1450MY3jR.class.getSimpleName(), super.toString());
        }

        @Override // Qa.O5Z56VT6
        public boolean tryOnError(Throwable th2) {
            RFQ3AA8 rfq3aa8;
            if (th2 == null) {
                th2 = N1vNRFSd.aXYSYCVY("onError called with a null Throwable.");
            }
            Object obj = get();
            AAnYcst aAnYcst = AAnYcst.DISPOSED;
            if (obj == aAnYcst || (rfq3aa8 = (RFQ3AA8) getAndSet(aAnYcst)) == aAnYcst) {
                return false;
            }
            try {
                this.downstream.onError(th2);
            } finally {
                if (rfq3aa8 != null) {
                    rfq3aa8.dispose();
                }
            }
        }
    }

    public MY3jR(JmXmcSi jmXmcSi) {
        this.eszJ2B0a = jmXmcSi;
    }

    @Override // Qa.NUIvmoc
    public void dUI84(AXWzg4r aXWzg4r) {
        C1450MY3jR c1450MY3jR = new C1450MY3jR(aXWzg4r);
        aXWzg4r.onSubscribe(c1450MY3jR);
        try {
            this.eszJ2B0a.eszJ2B0a(c1450MY3jR);
        } catch (Throwable th2) {
            Sa.AAnYcst.aXYSYCVY(th2);
            c1450MY3jR.onError(th2);
        }
    }
}
