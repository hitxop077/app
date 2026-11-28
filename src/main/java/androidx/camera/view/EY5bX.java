package androidx.camera.view;

import android.content.Context;
import android.view.OrientationEventListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class EY5bX {
    public final OrientationEventListener aXYSYCVY;
    public final Object eszJ2B0a = new Object();
    public final Map eLbhX59K = new HashMap();
    public boolean zDWsfFRp = false;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
        void eszJ2B0a(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends OrientationEventListener {
        public int eszJ2B0a;

        public MY3jR(Context context) {
            super(context);
            this.eszJ2B0a = -1;
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i10) {
            int iAXYSYCVY;
            ArrayList arrayList;
            if (i10 == -1 || this.eszJ2B0a == (iAXYSYCVY = EY5bX.aXYSYCVY(i10))) {
                return;
            }
            this.eszJ2B0a = iAXYSYCVY;
            synchronized (EY5bX.this.eszJ2B0a) {
                arrayList = new ArrayList(EY5bX.this.eLbhX59K.values());
            }
            if (arrayList.isEmpty()) {
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((RFQ3AA8) it2.next()).eLbhX59K(iAXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 {
        public final Executor aXYSYCVY;
        public final AtomicBoolean eLbhX59K = new AtomicBoolean(true);
        public final AAnYcst eszJ2B0a;

        public RFQ3AA8(AAnYcst aAnYcst, Executor executor) {
            this.eszJ2B0a = aAnYcst;
            this.aXYSYCVY = executor;
        }

        public static /* synthetic */ void eszJ2B0a(RFQ3AA8 rfq3aa8, int i10) {
            if (rfq3aa8.eLbhX59K.get()) {
                rfq3aa8.eszJ2B0a.eszJ2B0a(i10);
            }
        }

        public void aXYSYCVY() {
            this.eLbhX59K.set(false);
        }

        public void eLbhX59K(final int i10) {
            this.aXYSYCVY.execute(new Runnable() { // from class: androidx.camera.view.Qq2TyU2J
                @Override // java.lang.Runnable
                public final void run() {
                    EY5bX.RFQ3AA8.eszJ2B0a(this.njNibPNp, i10);
                }
            });
        }
    }

    public EY5bX(Context context) {
        this.aXYSYCVY = new MY3jR(context);
    }

    public static int aXYSYCVY(int i10) {
        if (i10 >= 315 || i10 < 45) {
            return 0;
        }
        if (i10 >= 225) {
            return 1;
        }
        return i10 >= 135 ? 2 : 3;
    }

    public void eLbhX59K(AAnYcst aAnYcst) {
        synchronized (this.eszJ2B0a) {
            try {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.eLbhX59K.get(aAnYcst);
                if (rfq3aa8 != null) {
                    rfq3aa8.aXYSYCVY();
                    this.eLbhX59K.remove(aAnYcst);
                }
                if (this.eLbhX59K.isEmpty()) {
                    this.aXYSYCVY.disable();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean eszJ2B0a(Executor executor, AAnYcst aAnYcst) {
        synchronized (this.eszJ2B0a) {
            try {
                if (!this.aXYSYCVY.canDetectOrientation() && !this.zDWsfFRp) {
                    return false;
                }
                this.eLbhX59K.put(aAnYcst, new RFQ3AA8(aAnYcst, executor));
                this.aXYSYCVY.enable();
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
