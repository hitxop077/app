package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.impl.IGmZk;
import java.util.concurrent.Executor;
import nuw20tz.HUx1xD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class XbU7b implements IGmZk {
    public final Surface ivfTYNl;
    public AAnYcst.MY3jR osx7Pl0E;
    public final IGmZk zDWsfFRp;
    public final Object eszJ2B0a = new Object();
    public int aXYSYCVY = 0;
    public boolean eLbhX59K = false;
    public final AAnYcst.MY3jR dUI84 = new AAnYcst.MY3jR() { // from class: nuw20tz.IDClkQ0
        @Override // androidx.camera.core.AAnYcst.MY3jR
        public final void osx7Pl0E(androidx.camera.core.LNd998w lNd998w) {
            androidx.camera.core.XbU7b.oZ7qYn(this.eszJ2B0a, lNd998w);
        }
    };

    public XbU7b(IGmZk iGmZk) {
        this.zDWsfFRp = iGmZk;
        this.ivfTYNl = iGmZk.getSurface();
    }

    public static /* synthetic */ void oZ7qYn(XbU7b xbU7b, LNd998w lNd998w) {
        AAnYcst.MY3jR mY3jR;
        synchronized (xbU7b.eszJ2B0a) {
            try {
                int i10 = xbU7b.aXYSYCVY - 1;
                xbU7b.aXYSYCVY = i10;
                if (xbU7b.eLbhX59K && i10 == 0) {
                    xbU7b.close();
                }
                mY3jR = xbU7b.osx7Pl0E;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (mY3jR != null) {
            mY3jR.osx7Pl0E(lNd998w);
        }
    }

    public static /* synthetic */ void osx7Pl0E(XbU7b xbU7b, IGmZk.MY3jR mY3jR, IGmZk iGmZk) {
        xbU7b.getClass();
        mY3jR.eszJ2B0a(xbU7b);
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int aXYSYCVY() {
        int iAXYSYCVY;
        synchronized (this.eszJ2B0a) {
            iAXYSYCVY = this.zDWsfFRp.aXYSYCVY();
        }
        return iAXYSYCVY;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public void close() {
        synchronized (this.eszJ2B0a) {
            try {
                Surface surface = this.ivfTYNl;
                if (surface != null) {
                    surface.release();
                }
                this.zDWsfFRp.close();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // androidx.camera.core.impl.IGmZk
    public void dUI84(final IGmZk.MY3jR mY3jR, Executor executor) {
        synchronized (this.eszJ2B0a) {
            this.zDWsfFRp.dUI84(new IGmZk.MY3jR() { // from class: nuw20tz.IvVqPzQ
                @Override // androidx.camera.core.impl.IGmZk.MY3jR
                public final void eszJ2B0a(androidx.camera.core.impl.IGmZk iGmZk) {
                    androidx.camera.core.XbU7b.osx7Pl0E(this.eszJ2B0a, mY3jR, iGmZk);
                }
            }, executor);
        }
    }

    @Override // androidx.camera.core.impl.IGmZk
    public LNd998w eLbhX59K() {
        LNd998w lNd998wQ1ORKN;
        synchronized (this.eszJ2B0a) {
            lNd998wQ1ORKN = q1ORKN(this.zDWsfFRp.eLbhX59K());
        }
        return lNd998wQ1ORKN;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int eszJ2B0a() {
        int iEszJ2B0a;
        synchronized (this.eszJ2B0a) {
            iEszJ2B0a = this.zDWsfFRp.eszJ2B0a();
        }
        return iEszJ2B0a;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int getHeight() {
        int height;
        synchronized (this.eszJ2B0a) {
            height = this.zDWsfFRp.getHeight();
        }
        return height;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public Surface getSurface() {
        Surface surface;
        synchronized (this.eszJ2B0a) {
            surface = this.zDWsfFRp.getSurface();
        }
        return surface;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public int getWidth() {
        int width;
        synchronized (this.eszJ2B0a) {
            width = this.zDWsfFRp.getWidth();
        }
        return width;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public void ivfTYNl() {
        synchronized (this.eszJ2B0a) {
            this.zDWsfFRp.ivfTYNl();
        }
    }

    public final LNd998w q1ORKN(LNd998w lNd998w) {
        if (lNd998w == null) {
            return null;
        }
        this.aXYSYCVY++;
        HUx1xD hUx1xD = new HUx1xD(lNd998w);
        hUx1xD.eszJ2B0a(this.dUI84);
        return hUx1xD;
    }

    public void qLLw0g(AAnYcst.MY3jR mY3jR) {
        synchronized (this.eszJ2B0a) {
            this.osx7Pl0E = mY3jR;
        }
    }

    public int rjljd6i() {
        int iAXYSYCVY;
        synchronized (this.eszJ2B0a) {
            iAXYSYCVY = this.zDWsfFRp.aXYSYCVY() - this.aXYSYCVY;
        }
        return iAXYSYCVY;
    }

    @Override // androidx.camera.core.impl.IGmZk
    public LNd998w zDWsfFRp() {
        LNd998w lNd998wQ1ORKN;
        synchronized (this.eszJ2B0a) {
            lNd998wQ1ORKN = q1ORKN(this.zDWsfFRp.zDWsfFRp());
        }
        return lNd998wQ1ORKN;
    }

    public void zPJpxWz() {
        synchronized (this.eszJ2B0a) {
            try {
                this.eLbhX59K = true;
                this.zDWsfFRp.ivfTYNl();
                if (this.aXYSYCVY == 0) {
                    close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
