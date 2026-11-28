package androidx.camera.view;

import androidx.camera.core.impl.Sk4GIh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AXWzg4r implements Sk4GIh.MY3jR {
    public final androidx.lifecycle.AfGFIA aXYSYCVY;
    public PreviewView.XbU7b eLbhX59K;
    public final androidx.camera.core.impl.UjGBKKw eszJ2B0a;
    public kh5243.N1vNRFSd ivfTYNl;
    public boolean osx7Pl0E = false;
    public final PGzD6265 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends androidx.camera.core.impl.NUIvmoc {
        public final /* synthetic */ nuw20tz.AXWzg4r aXYSYCVY;
        public final /* synthetic */ androidx.concurrent.futures.RFQ3AA8.MY3jR eszJ2B0a;

        public AAnYcst(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR, nuw20tz.AXWzg4r aXWzg4r) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = aXWzg4r;
        }

        @Override // androidx.camera.core.impl.NUIvmoc
        public void aXYSYCVY(int i10, androidx.camera.core.impl.PGzD6265 pGzD6265) {
            this.eszJ2B0a.eLbhX59K(null);
            ((androidx.camera.core.impl.UjGBKKw) this.aXYSYCVY).oZ7qYn(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ nuw20tz.AXWzg4r aXYSYCVY;
        public final /* synthetic */ List eszJ2B0a;

        public MY3jR(List list, nuw20tz.AXWzg4r aXWzg4r) {
            this.eszJ2B0a = list;
            this.aXYSYCVY = aXWzg4r;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            AXWzg4r.this.ivfTYNl = null;
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            AXWzg4r.this.ivfTYNl = null;
            if (this.eszJ2B0a.isEmpty()) {
                return;
            }
            Iterator it2 = this.eszJ2B0a.iterator();
            while (it2.hasNext()) {
                ((androidx.camera.core.impl.UjGBKKw) this.aXYSYCVY).oZ7qYn((androidx.camera.core.impl.NUIvmoc) it2.next());
            }
            this.eszJ2B0a.clear();
        }
    }

    public AXWzg4r(androidx.camera.core.impl.UjGBKKw ujGBKKw, androidx.lifecycle.AfGFIA afGFIA, PGzD6265 pGzD6265) {
        this.eszJ2B0a = ujGBKKw;
        this.aXYSYCVY = afGFIA;
        this.zDWsfFRp = pGzD6265;
        synchronized (this) {
            this.eLbhX59K = (PreviewView.XbU7b) afGFIA.getValue();
        }
    }

    public static /* synthetic */ Object aXYSYCVY(AXWzg4r aXWzg4r, nuw20tz.AXWzg4r aXWzg4r2, List list, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        aXWzg4r.getClass();
        AAnYcst aAnYcst = aXWzg4r.new AAnYcst(mY3jR, aXWzg4r2);
        list.add(aAnYcst);
        ((androidx.camera.core.impl.UjGBKKw) aXWzg4r2).osx7Pl0E(dqrdahh.MY3jR.eszJ2B0a(), aAnYcst);
        return "waitForCaptureResult";
    }

    public static /* synthetic */ Void zDWsfFRp(AXWzg4r aXWzg4r, Void r10) {
        aXWzg4r.getClass();
        aXWzg4r.rjljd6i(PreviewView.XbU7b.STREAMING);
        return null;
    }

    @Override // androidx.camera.core.impl.Sk4GIh.MY3jR
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public void eszJ2B0a(androidx.camera.core.impl.QChIE25g.MY3jR mY3jR) {
        if (mY3jR == androidx.camera.core.impl.QChIE25g.MY3jR.CLOSING || mY3jR == androidx.camera.core.impl.QChIE25g.MY3jR.CLOSED || mY3jR == androidx.camera.core.impl.QChIE25g.MY3jR.RELEASING || mY3jR == androidx.camera.core.impl.QChIE25g.MY3jR.RELEASED) {
            rjljd6i(PreviewView.XbU7b.IDLE);
            if (this.osx7Pl0E) {
                this.osx7Pl0E = false;
                ivfTYNl();
                return;
            }
            return;
        }
        if ((mY3jR == androidx.camera.core.impl.QChIE25g.MY3jR.OPENING || mY3jR == androidx.camera.core.impl.QChIE25g.MY3jR.OPEN || mY3jR == androidx.camera.core.impl.QChIE25g.MY3jR.PENDING_OPEN) && !this.osx7Pl0E) {
            oZ7qYn(this.eszJ2B0a);
            this.osx7Pl0E = true;
        }
    }

    public final void ivfTYNl() {
        kh5243.N1vNRFSd n1vNRFSd = this.ivfTYNl;
        if (n1vNRFSd != null) {
            n1vNRFSd.cancel(false);
            this.ivfTYNl = null;
        }
    }

    public final void oZ7qYn(nuw20tz.AXWzg4r aXWzg4r) {
        rjljd6i(PreviewView.XbU7b.IDLE);
        ArrayList arrayList = new ArrayList();
        z4yzqcs.LNd998w lNd998wIvfTYNl = z4yzqcs.LNd998w.aXYSYCVY(zPJpxWz(aXWzg4r, arrayList)).mTWLV(new z4yzqcs.MY3jR() { // from class: androidx.camera.view.Gyx10a
            @Override // z4yzqcs.MY3jR
            public final kh5243.N1vNRFSd apply(Object obj) {
                return this.eszJ2B0a.zDWsfFRp.zPJpxWz();
            }
        }, dqrdahh.MY3jR.eszJ2B0a()).ivfTYNl(new cep38wc.MY3jR() { // from class: androidx.camera.view.NUIvmoc
            @Override // cep38wc.MY3jR
            public final Object apply(Object obj) {
                return AXWzg4r.zDWsfFRp(this.eszJ2B0a, (Void) obj);
            }
        }, dqrdahh.MY3jR.eszJ2B0a());
        this.ivfTYNl = lNd998wIvfTYNl;
        z4yzqcs.SFMiYa.zPJpxWz(lNd998wIvfTYNl, new MY3jR(arrayList, aXWzg4r), dqrdahh.MY3jR.eszJ2B0a());
    }

    @Override // androidx.camera.core.impl.Sk4GIh.MY3jR
    public void onError(Throwable th2) {
        osx7Pl0E();
        rjljd6i(PreviewView.XbU7b.IDLE);
    }

    public void osx7Pl0E() {
        ivfTYNl();
    }

    public void rjljd6i(PreviewView.XbU7b xbU7b) {
        synchronized (this) {
            try {
                if (this.eLbhX59K.equals(xbU7b)) {
                    return;
                }
                this.eLbhX59K = xbU7b;
                BcXKTU.eszJ2B0a("StreamStateObserver", "Update Preview stream state to " + xbU7b);
                this.aXYSYCVY.postValue(xbU7b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final kh5243.N1vNRFSd zPJpxWz(final nuw20tz.AXWzg4r aXWzg4r, final List list) {
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.camera.view.O5Z56VT6
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return AXWzg4r.aXYSYCVY(this.eszJ2B0a, aXWzg4r, list, mY3jR);
            }
        });
    }
}
