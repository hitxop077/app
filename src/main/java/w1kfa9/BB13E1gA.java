package w1kfa9;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class BB13E1gA extends NkLCk.RFQ3AA8 {
    public final List eszJ2B0a;

    public BB13E1gA(List list) {
        ArrayList arrayList = new ArrayList();
        this.eszJ2B0a = arrayList;
        arrayList.addAll(list);
    }

    public static NkLCk.RFQ3AA8 eImdmIyv(NkLCk.RFQ3AA8... rfq3aa8Arr) {
        return new BB13E1gA(Arrays.asList(rfq3aa8Arr));
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void bsO5Vo(NkLCk nkLCk) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((NkLCk.RFQ3AA8) it2.next()).bsO5Vo(nkLCk);
        }
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void c1pvtY(NkLCk nkLCk, Surface surface) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((NkLCk.RFQ3AA8) it2.next()).c1pvtY(nkLCk, surface);
        }
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void jAM6dcNA(NkLCk nkLCk) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((NkLCk.RFQ3AA8) it2.next()).jAM6dcNA(nkLCk);
        }
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void n84TFkA9(NkLCk nkLCk) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((NkLCk.RFQ3AA8) it2.next()).n84TFkA9(nkLCk);
        }
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void oyaOvpOs(NkLCk nkLCk) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((NkLCk.RFQ3AA8) it2.next()).oyaOvpOs(nkLCk);
        }
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void rJCQt16(NkLCk nkLCk) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((NkLCk.RFQ3AA8) it2.next()).rJCQt16(nkLCk);
        }
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void rtsRj(NkLCk nkLCk) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((NkLCk.RFQ3AA8) it2.next()).rtsRj(nkLCk);
        }
    }

    @Override // w1kfa9.NkLCk.RFQ3AA8
    public void sMxPLer(NkLCk nkLCk) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((NkLCk.RFQ3AA8) it2.next()).sMxPLer(nkLCk);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends NkLCk.RFQ3AA8 {
        public final CameraCaptureSession.StateCallback eszJ2B0a;

        public MY3jR(CameraCaptureSession.StateCallback stateCallback) {
            this.eszJ2B0a = stateCallback;
        }

        @Override // w1kfa9.NkLCk.RFQ3AA8
        public void bsO5Vo(NkLCk nkLCk) {
            this.eszJ2B0a.onReady(nkLCk.rjljd6i().zDWsfFRp());
        }

        @Override // w1kfa9.NkLCk.RFQ3AA8
        public void c1pvtY(NkLCk nkLCk, Surface surface) {
            androidx.camera.camera2.internal.compat.AAnYcst.eszJ2B0a(this.eszJ2B0a, nkLCk.rjljd6i().zDWsfFRp(), surface);
        }

        @Override // w1kfa9.NkLCk.RFQ3AA8
        public void jAM6dcNA(NkLCk nkLCk) {
            androidx.camera.camera2.internal.compat.N1vNRFSd.eszJ2B0a(this.eszJ2B0a, nkLCk.rjljd6i().zDWsfFRp());
        }

        @Override // w1kfa9.NkLCk.RFQ3AA8
        public void n84TFkA9(NkLCk nkLCk) {
            this.eszJ2B0a.onConfigured(nkLCk.rjljd6i().zDWsfFRp());
        }

        @Override // w1kfa9.NkLCk.RFQ3AA8
        public void oyaOvpOs(NkLCk nkLCk) {
            this.eszJ2B0a.onConfigureFailed(nkLCk.rjljd6i().zDWsfFRp());
        }

        @Override // w1kfa9.NkLCk.RFQ3AA8
        public void rJCQt16(NkLCk nkLCk) {
            this.eszJ2B0a.onActive(nkLCk.rjljd6i().zDWsfFRp());
        }

        @Override // w1kfa9.NkLCk.RFQ3AA8
        public void rtsRj(NkLCk nkLCk) {
            this.eszJ2B0a.onClosed(nkLCk.rjljd6i().zDWsfFRp());
        }

        public MY3jR(List list) {
            this(Wl27nX2.eszJ2B0a(list));
        }

        @Override // w1kfa9.NkLCk.RFQ3AA8
        public void sMxPLer(NkLCk nkLCk) {
        }
    }
}
