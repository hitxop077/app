package nhyo99;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import nuw20tz.BcXKTU;
import nuw20tz.HTDmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O0DWnU implements HTDmd {
    public Executor bBHqyf;
    public wodoxfe.MY3jR ca3iT;
    public final float[] dNE3s;
    public final HTDmd.MY3jR fdmP9GD;
    public final int gmzPK;
    public final float[] i2VlO;
    public Matrix lw3QOa;
    public final float[] pz7TsV;
    public final kh5243.N1vNRFSd sRtu3PUY;
    public final Surface vo5p9AUA;
    public final HTDmd.MY3jR vskcqLTQ;
    public final Size xINpNt2d;
    public androidx.concurrent.futures.RFQ3AA8.MY3jR ytgMq;
    public final int zYD7SXW6;
    public final float[] zigsCJW;
    public final Object njNibPNp = new Object();
    public boolean xnFvJEz = false;
    public boolean cOkM2 = false;

    public O0DWnU(Surface surface, int i10, int i11, Size size, HTDmd.MY3jR mY3jR, HTDmd.MY3jR mY3jR2, Matrix matrix) {
        float[] fArr = new float[16];
        this.pz7TsV = fArr;
        float[] fArr2 = new float[16];
        this.dNE3s = fArr2;
        float[] fArr3 = new float[16];
        this.i2VlO = fArr3;
        float[] fArr4 = new float[16];
        this.zigsCJW = fArr4;
        this.vo5p9AUA = surface;
        this.gmzPK = i10;
        this.zYD7SXW6 = i11;
        this.xINpNt2d = size;
        this.fdmP9GD = mY3jR;
        this.vskcqLTQ = mY3jR2;
        this.lw3QOa = matrix;
        osx7Pl0E(fArr, fArr3, mY3jR);
        osx7Pl0E(fArr2, fArr4, mY3jR2);
        this.sRtu3PUY = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: nhyo99.QChIE25g
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR3) {
                return O0DWnU.eszJ2B0a(this.eszJ2B0a, mY3jR3);
            }
        });
    }

    public static void dUI84(float[] fArr, androidx.camera.core.impl.QChIE25g qChIE25g) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        irvr1b.O5Z56VT6.zDWsfFRp(fArr, 0.5f);
        if (qChIE25g != null) {
            wodoxfe.HicDZW.zPJpxWz(qChIE25g.jAM6dcNA(), "Camera has no transform.");
            irvr1b.O5Z56VT6.eLbhX59K(fArr, qChIE25g.aXYSYCVY().yxejkub(), 0.5f, 0.5f);
            if (qChIE25g.dUI84()) {
                android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
                android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        android.opengl.Matrix.invertM(fArr, 0, fArr, 0);
    }

    public static /* synthetic */ Object eszJ2B0a(O0DWnU o0DWnU, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        o0DWnU.ytgMq = mY3jR;
        return "SurfaceOutputImpl close future complete";
    }

    public static /* synthetic */ void ivfTYNl(O0DWnU o0DWnU, AtomicReference atomicReference) {
        o0DWnU.getClass();
        ((wodoxfe.MY3jR) atomicReference.get()).accept(HTDmd.AAnYcst.eLbhX59K(0, o0DWnU));
    }

    public static void osx7Pl0E(float[] fArr, float[] fArr2, HTDmd.MY3jR mY3jR) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (mY3jR == null) {
            return;
        }
        irvr1b.O5Z56VT6.zDWsfFRp(fArr, 0.5f);
        irvr1b.O5Z56VT6.eLbhX59K(fArr, mY3jR.ivfTYNl(), 0.5f, 0.5f);
        if (mY3jR.zDWsfFRp()) {
            android.opengl.Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeMTWLV = irvr1b.RkdvoZ.mTWLV(mY3jR.eLbhX59K(), mY3jR.ivfTYNl());
        Matrix matrixIvfTYNl = irvr1b.RkdvoZ.ivfTYNl(irvr1b.RkdvoZ.rtsRj(mY3jR.eLbhX59K()), irvr1b.RkdvoZ.rtsRj(sizeMTWLV), mY3jR.ivfTYNl(), mY3jR.zDWsfFRp());
        RectF rectF = new RectF(mY3jR.aXYSYCVY());
        matrixIvfTYNl.mapRect(rectF);
        float width = rectF.left / sizeMTWLV.getWidth();
        float height = ((sizeMTWLV.getHeight() - rectF.height()) - rectF.top) / sizeMTWLV.getHeight();
        float fWidth = rectF.width() / sizeMTWLV.getWidth();
        float fHeight = rectF.height() / sizeMTWLV.getHeight();
        android.opengl.Matrix.translateM(fArr, 0, width, height, 0.0f);
        android.opengl.Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        dUI84(fArr2, mY3jR.eszJ2B0a());
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    @Override // nuw20tz.HTDmd
    public Size aXYSYCVY() {
        return this.xINpNt2d;
    }

    @Override // nuw20tz.HTDmd, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.njNibPNp) {
            try {
                if (!this.cOkM2) {
                    this.cOkM2 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.ytgMq.eLbhX59K(null);
    }

    @Override // nuw20tz.HTDmd
    public void eS7gMnr(float[] fArr, float[] fArr2, boolean z10) {
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, z10 ? this.pz7TsV : this.dNE3s, 0);
    }

    @Override // nuw20tz.HTDmd
    public void gGesuy64(float[] fArr, float[] fArr2) {
        eS7gMnr(fArr, fArr2, true);
    }

    @Override // nuw20tz.HTDmd
    public int getFormat() {
        return this.zYD7SXW6;
    }

    public kh5243.N1vNRFSd oZ7qYn() {
        return this.sRtu3PUY;
    }

    public void rjljd6i() {
        Executor executor;
        wodoxfe.MY3jR mY3jR;
        final AtomicReference atomicReference = new AtomicReference();
        synchronized (this.njNibPNp) {
            try {
                if (this.bBHqyf == null || (mY3jR = this.ca3iT) == null) {
                    this.xnFvJEz = true;
                } else if (!this.cOkM2) {
                    atomicReference.set(mY3jR);
                    executor = this.bBHqyf;
                    this.xnFvJEz = false;
                }
                executor = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new Runnable() { // from class: nhyo99.UvR31Td
                    @Override // java.lang.Runnable
                    public final void run() {
                        O0DWnU.ivfTYNl(this.njNibPNp, atomicReference);
                    }
                });
            } catch (RejectedExecutionException e10) {
                BcXKTU.aXYSYCVY("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e10);
            }
        }
    }

    @Override // nuw20tz.HTDmd
    public Surface wzitIAJ8(Executor executor, wodoxfe.MY3jR mY3jR) {
        boolean z10;
        synchronized (this.njNibPNp) {
            this.bBHqyf = executor;
            this.ca3iT = mY3jR;
            z10 = this.xnFvJEz;
        }
        if (z10) {
            rjljd6i();
        }
        return this.vo5p9AUA;
    }
}
