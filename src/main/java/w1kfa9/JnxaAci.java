package w1kfa9;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JnxaAci {
    public final Executor eszJ2B0a;
    public final Object aXYSYCVY = new Object();
    public final Set eLbhX59K = new LinkedHashSet();
    public final Set zDWsfFRp = new LinkedHashSet();
    public final Set ivfTYNl = new LinkedHashSet();
    public final CameraDevice.StateCallback osx7Pl0E = new MY3jR();

    public JnxaAci(Executor executor) {
        this.eszJ2B0a = executor;
    }

    public static void aXYSYCVY(Set set) {
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            NkLCk nkLCk = (NkLCk) it2.next();
            nkLCk.eLbhX59K().rtsRj(nkLCk);
        }
    }

    public void dUI84(NkLCk nkLCk) {
        synchronized (this.aXYSYCVY) {
            this.eLbhX59K.remove(nkLCk);
            this.zDWsfFRp.remove(nkLCk);
        }
    }

    public CameraDevice.StateCallback eLbhX59K() {
        return this.osx7Pl0E;
    }

    public final void eszJ2B0a(NkLCk nkLCk) {
        NkLCk nkLCk2;
        Iterator it2 = osx7Pl0E().iterator();
        while (it2.hasNext() && (nkLCk2 = (NkLCk) it2.next()) != nkLCk) {
            nkLCk2.q1ORKN();
        }
    }

    public List ivfTYNl() {
        ArrayList arrayList;
        synchronized (this.aXYSYCVY) {
            arrayList = new ArrayList(this.ivfTYNl);
        }
        return arrayList;
    }

    public void oZ7qYn(NkLCk nkLCk) {
        synchronized (this.aXYSYCVY) {
            this.zDWsfFRp.add(nkLCk);
        }
    }

    public List osx7Pl0E() {
        ArrayList arrayList;
        synchronized (this.aXYSYCVY) {
            arrayList = new ArrayList();
            arrayList.addAll(zDWsfFRp());
            arrayList.addAll(ivfTYNl());
        }
        return arrayList;
    }

    public void qLLw0g(NkLCk nkLCk) {
        synchronized (this.aXYSYCVY) {
            this.ivfTYNl.add(nkLCk);
        }
    }

    public void rjljd6i(NkLCk nkLCk) {
        eszJ2B0a(nkLCk);
        synchronized (this.aXYSYCVY) {
            this.ivfTYNl.remove(nkLCk);
        }
    }

    public List zDWsfFRp() {
        ArrayList arrayList;
        synchronized (this.aXYSYCVY) {
            arrayList = new ArrayList(this.eLbhX59K);
        }
        return arrayList;
    }

    public void zPJpxWz(NkLCk nkLCk) {
        synchronized (this.aXYSYCVY) {
            this.eLbhX59K.add(nkLCk);
            this.ivfTYNl.remove(nkLCk);
        }
        eszJ2B0a(nkLCk);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends CameraDevice.StateCallback {
        public MY3jR() {
        }

        public static /* synthetic */ void eszJ2B0a(LinkedHashSet linkedHashSet, int i10) {
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                ((NkLCk) it2.next()).zDWsfFRp(i10);
            }
        }

        public final void eLbhX59K() {
            List listOsx7Pl0E;
            synchronized (JnxaAci.this.aXYSYCVY) {
                listOsx7Pl0E = JnxaAci.this.osx7Pl0E();
                JnxaAci.this.ivfTYNl.clear();
                JnxaAci.this.eLbhX59K.clear();
                JnxaAci.this.zDWsfFRp.clear();
            }
            Iterator it2 = listOsx7Pl0E.iterator();
            while (it2.hasNext()) {
                ((NkLCk) it2.next()).q1ORKN();
            }
        }

        public final void ivfTYNl() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (JnxaAci.this.aXYSYCVY) {
                linkedHashSet.addAll(JnxaAci.this.ivfTYNl);
                linkedHashSet.addAll(JnxaAci.this.eLbhX59K);
            }
            JnxaAci.this.eszJ2B0a.execute(new Runnable() { // from class: w1kfa9.KeEzd6Yp
                @Override // java.lang.Runnable
                public final void run() {
                    JnxaAci.aXYSYCVY(linkedHashSet);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            ivfTYNl();
            eLbhX59K();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            ivfTYNl();
            eLbhX59K();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i10) {
            ivfTYNl();
            zDWsfFRp(i10);
            eLbhX59K();
        }

        public final void zDWsfFRp(final int i10) {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (JnxaAci.this.aXYSYCVY) {
                linkedHashSet.addAll(JnxaAci.this.ivfTYNl);
                linkedHashSet.addAll(JnxaAci.this.eLbhX59K);
            }
            JnxaAci.this.eszJ2B0a.execute(new Runnable() { // from class: w1kfa9.SvaBAkIt
                @Override // java.lang.Runnable
                public final void run() {
                    JnxaAci.MY3jR.eszJ2B0a(linkedHashSet, i10);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }
    }
}
