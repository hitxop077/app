package L1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class W7Cnq5 implements M1.AAnYcst, Runnable {
    public final float fdmP9GD;
    public Canvas gmzPK;
    public final int i2VlO;
    public final WeakReference njNibPNp;
    public Bitmap vo5p9AUA;
    public final Paint zYD7SXW6;
    public final RFQ3AA8 zigsCJW;
    public double xINpNt2d = -1.0d;
    public boolean vskcqLTQ = false;
    public final M1.MY3jR pz7TsV = new M1.MY3jR();
    public final LinkedBlockingQueue dNE3s = new LinkedBlockingQueue();
    public final N1.MY3jR ca3iT = new N1.MY3jR(-1);
    public List bBHqyf = new ArrayList();
    public final ScheduledExecutorService xnFvJEz = Executors.newScheduledThreadPool(1);
    public final long cOkM2 = 50;
    public final AtomicLong sRtu3PUY = new AtomicLong(0);

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst extends N1vNRFSd {
        void aXYSYCVY();

        void eLbhX59K(float f10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements N1vNRFSd {
        @Override // L1.W7Cnq5.N1vNRFSd
        public List eszJ2B0a(Bitmap bitmap) {
            return N1.MY3jR.ivfTYNl(bitmap);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[RFQ3AA8.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[RFQ3AA8.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        List eszJ2B0a(Bitmap bitmap);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        LOW,
        MEDIUM,
        HIGH
    }

    public W7Cnq5(int i10, float f10, RFQ3AA8 rfq3aa8, AAnYcst aAnYcst) {
        this.i2VlO = i10;
        this.fdmP9GD = f10;
        this.zigsCJW = rfq3aa8;
        this.njNibPNp = new WeakReference(aAnYcst);
        Paint paintELbhX59K = M1.MY3jR.eLbhX59K(i10);
        this.zYD7SXW6 = paintELbhX59K;
        paintELbhX59K.setColor(SFMiYa.QR_KEY_BLACK);
        paintELbhX59K.setAntiAlias(false);
    }

    public static float aXYSYCVY(int i10, RFQ3AA8 rfq3aa8, int[] iArr) {
        int i11 = MY3jR.eszJ2B0a[rfq3aa8.ordinal()];
        if (i11 == 1) {
            return eszJ2B0a(i10, 0.01f, iArr);
        }
        if (i11 != 2) {
            return 1.0f;
        }
        return eszJ2B0a(i10, 0.5f, iArr);
    }

    public static float eszJ2B0a(int i10, float f10, int[] iArr) {
        return Math.min(1.0f, Math.max(1.0f / Math.min(i10, Math.min(iArr[0], iArr[1])), f10));
    }

    public void dUI84(int[] iArr) {
        synchronized (this.pz7TsV) {
            try {
                AAnYcst aAnYcst = (AAnYcst) this.njNibPNp.get();
                if (aAnYcst != null && iArr[0] >= 1 && iArr[1] >= 1) {
                    float fAXYSYCVY = aXYSYCVY(this.i2VlO, this.zigsCJW, iArr);
                    int i10 = iArr[0];
                    float f10 = i10 * fAXYSYCVY;
                    float f11 = (iArr[1] / i10) * f10;
                    float f12 = this.i2VlO * fAXYSYCVY;
                    this.vo5p9AUA = Bitmap.createBitmap((int) f10, (int) f11, Bitmap.Config.RGB_565);
                    this.zYD7SXW6.setStrokeWidth(f12 * 2.0f);
                    this.pz7TsV.rjljd6i(fAXYSYCVY);
                    this.bBHqyf = aAnYcst.eszJ2B0a(this.vo5p9AUA);
                    Canvas canvas = new Canvas(this.vo5p9AUA);
                    this.gmzPK = canvas;
                    canvas.drawColor(-1);
                    this.pz7TsV.osx7Pl0E(this.gmzPK, this.zYD7SXW6);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void eLbhX59K() {
        long andSet = this.sRtu3PUY.getAndSet(System.currentTimeMillis() + 50);
        if (System.currentTimeMillis() < andSet) {
            this.sRtu3PUY.set(andSet);
        } else {
            rjljd6i();
        }
    }

    @Override // M1.AAnYcst
    public void ivfTYNl(Collection collection) {
        synchronized (this.pz7TsV) {
            if (this.vo5p9AUA != null && !this.vskcqLTQ) {
                this.dNE3s.addAll(collection);
                eLbhX59K();
            }
        }
    }

    public void oZ7qYn() {
        AAnYcst aAnYcst = (AAnYcst) this.njNibPNp.get();
        Bitmap bitmap = this.vo5p9AUA;
        if (aAnYcst == null || bitmap == null || this.vskcqLTQ) {
            return;
        }
        float fAXYSYCVY = this.ca3iT.aXYSYCVY(bitmap, this.bBHqyf);
        double d10 = fAXYSYCVY;
        if (this.xINpNt2d < d10) {
            aAnYcst.eLbhX59K(fAXYSYCVY);
        }
        if (this.fdmP9GD <= fAXYSYCVY) {
            this.vskcqLTQ = true;
            aAnYcst.aXYSYCVY();
        }
        this.xINpNt2d = d10;
    }

    public boolean osx7Pl0E() {
        ArrayList arrayList = new ArrayList();
        this.dNE3s.drainTo(arrayList);
        if (arrayList.size() < 1) {
            return false;
        }
        this.pz7TsV.ivfTYNl(arrayList);
        this.pz7TsV.osx7Pl0E(this.gmzPK, this.zYD7SXW6);
        return true;
    }

    public void rjljd6i() {
        this.xnFvJEz.schedule(this, 50L, TimeUnit.MILLISECONDS);
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.pz7TsV) {
            try {
                if (this.vo5p9AUA != null && !this.vskcqLTQ) {
                    if (osx7Pl0E() || this.xINpNt2d == -1.0d) {
                        oZ7qYn();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void zDWsfFRp() {
        try {
            synchronized (this.pz7TsV) {
                try {
                    Bitmap bitmap = this.vo5p9AUA;
                    if (bitmap == null) {
                        return;
                    }
                    bitmap.recycle();
                    this.vo5p9AUA = null;
                    this.gmzPK = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
