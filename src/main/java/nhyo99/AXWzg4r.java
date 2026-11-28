package nhyo99;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Triple;
import nuw20tz.BcXKTU;
import nuw20tz.HTDmd;
import nuw20tz.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AXWzg4r implements QLaNltKD, SurfaceTexture.OnFrameAvailableListener {
    public int dNE3s;
    public final float[] fdmP9GD;
    public final Executor gmzPK;
    public boolean i2VlO;
    public final H8UuVVi njNibPNp;
    public final Map pz7TsV;
    public final HandlerThread vo5p9AUA;
    public final float[] vskcqLTQ;
    public final AtomicBoolean xINpNt2d;
    public final Handler zYD7SXW6;
    public final List zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public static nhyo99.MY3jR zDWsfFRp(int i10, int i11, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            return new nhyo99.MY3jR(i10, i11, mY3jR);
        }

        public abstract int aXYSYCVY();

        public abstract int eLbhX59K();

        public abstract androidx.concurrent.futures.RFQ3AA8.MY3jR eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static cep38wc.MY3jR eszJ2B0a = new cep38wc.MY3jR() { // from class: nhyo99.O5Z56VT6
            @Override // cep38wc.MY3jR
            public final Object apply(Object obj) {
                return new AXWzg4r((nuw20tz.AfGFIA) obj);
            }
        };

        public static QLaNltKD eszJ2B0a(nuw20tz.AfGFIA afGFIA) {
            return (QLaNltKD) eszJ2B0a.apply(afGFIA);
        }
    }

    public AXWzg4r(nuw20tz.AfGFIA afGFIA) {
        this(afGFIA, Collections.EMPTY_MAP);
    }

    public static /* synthetic */ void dUI84(AXWzg4r aXWzg4r, nuw20tz.AfGFIA afGFIA, Map map, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) throws Throwable {
        aXWzg4r.getClass();
        try {
            aXWzg4r.njNibPNp.oZ7qYn(afGFIA, map);
            mY3jR.eLbhX59K(null);
        } catch (RuntimeException e10) {
            mY3jR.osx7Pl0E(e10);
        }
    }

    public static /* synthetic */ void ivfTYNl(AXWzg4r aXWzg4r, Wl27nX2 wl27nX2, SurfaceTexture surfaceTexture, Surface surface, Wl27nX2.W7Cnq5 w7Cnq5) {
        aXWzg4r.getClass();
        wl27nX2.q1ORKN();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        aXWzg4r.dNE3s--;
        aXWzg4r.rJCQt16();
    }

    public static /* synthetic */ void mTWLV(AXWzg4r aXWzg4r, Runnable runnable, Runnable runnable2) {
        if (aXWzg4r.i2VlO) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    public static /* synthetic */ Object oZ7qYn(final AXWzg4r aXWzg4r, int i10, int i11, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        aXWzg4r.getClass();
        final nhyo99.MY3jR mY3jRZDWsfFRp = AAnYcst.zDWsfFRp(i10, i11, mY3jR);
        aXWzg4r.rtsRj(new Runnable() { // from class: nhyo99.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.zigsCJW.add(mY3jRZDWsfFRp);
            }
        }, new Runnable() { // from class: nhyo99.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                mY3jR.osx7Pl0E(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
            }
        });
        return "DefaultSurfaceProcessor#snapshot";
    }

    public static /* synthetic */ void osx7Pl0E(AXWzg4r aXWzg4r) {
        aXWzg4r.i2VlO = true;
        aXWzg4r.rJCQt16();
    }

    public static /* synthetic */ Object q1ORKN(final AXWzg4r aXWzg4r, final nuw20tz.AfGFIA afGFIA, final Map map, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        aXWzg4r.getClass();
        aXWzg4r.jAM6dcNA(new Runnable() { // from class: nhyo99.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                AXWzg4r.dUI84(this.njNibPNp, afGFIA, map, mY3jR);
            }
        });
        return "Init GlRenderer";
    }

    public static /* synthetic */ void qLLw0g(AXWzg4r aXWzg4r, HTDmd hTDmd, HTDmd.AAnYcst aAnYcst) {
        aXWzg4r.getClass();
        hTDmd.close();
        Surface surface = (Surface) aXWzg4r.pz7TsV.remove(hTDmd);
        if (surface != null) {
            aXWzg4r.njNibPNp.jAM6dcNA(surface);
        }
    }

    public static /* synthetic */ void rjljd6i(AXWzg4r aXWzg4r, Wl27nX2 wl27nX2, Wl27nX2.GU39Hcg gU39Hcg) {
        aXWzg4r.getClass();
        seuo101j.LNd998w.N1vNRFSd n1vNRFSd = seuo101j.LNd998w.N1vNRFSd.DEFAULT;
        if (wl27nX2.yxejkub().zDWsfFRp() && gU39Hcg.ivfTYNl()) {
            n1vNRFSd = seuo101j.LNd998w.N1vNRFSd.YUV;
        }
        aXWzg4r.njNibPNp.yxejkub(n1vNRFSd);
    }

    public static /* synthetic */ void yxejkub(final AXWzg4r aXWzg4r, final Wl27nX2 wl27nX2) {
        aXWzg4r.dNE3s++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(aXWzg4r.njNibPNp.dUI84());
        surfaceTexture.setDefaultBufferSize(wl27nX2.rJCQt16().getWidth(), wl27nX2.rJCQt16().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        wl27nX2.c1pvtY(aXWzg4r.gmzPK, new Wl27nX2.HicDZW() { // from class: nhyo99.N1vNRFSd
            @Override // nuw20tz.Wl27nX2.HicDZW
            public final void eszJ2B0a(Wl27nX2.GU39Hcg gU39Hcg) {
                AXWzg4r.rjljd6i(this.eszJ2B0a, wl27nX2, gU39Hcg);
            }
        });
        wl27nX2.sMxPLer(surface, aXWzg4r.gmzPK, new wodoxfe.MY3jR() { // from class: nhyo99.XbU7b
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                AXWzg4r.ivfTYNl(this.eszJ2B0a, wl27nX2, surfaceTexture, surface, (Wl27nX2.W7Cnq5) obj);
            }
        });
        surfaceTexture.setOnFrameAvailableListener(aXWzg4r, aXWzg4r.zYD7SXW6);
    }

    public static /* synthetic */ void zPJpxWz(final AXWzg4r aXWzg4r, final HTDmd hTDmd) {
        Surface surfaceWzitIAJ8 = hTDmd.wzitIAJ8(aXWzg4r.gmzPK, new wodoxfe.MY3jR() { // from class: nhyo99.NUIvmoc
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                AXWzg4r.qLLw0g(this.eszJ2B0a, hTDmd, (HTDmd.AAnYcst) obj);
            }
        });
        aXWzg4r.njNibPNp.zPJpxWz(surfaceWzitIAJ8);
        aXWzg4r.pz7TsV.put(hTDmd, surfaceWzitIAJ8);
    }

    @Override // nuw20tz.GJpNs6
    public void aXYSYCVY(final HTDmd hTDmd) {
        if (this.xINpNt2d.get()) {
            hTDmd.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: nhyo99.VVpVRy
            @Override // java.lang.Runnable
            public final void run() {
                AXWzg4r.zPJpxWz(this.njNibPNp, hTDmd);
            }
        };
        Objects.requireNonNull(hTDmd);
        rtsRj(runnable, new SFMiYa(hTDmd));
    }

    public final void bsO5Vo(final nuw20tz.AfGFIA afGFIA, final Map map) {
        try {
            androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: nhyo99.Bv3FS
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return AXWzg4r.q1ORKN(this.eszJ2B0a, afGFIA, map, mY3jR);
                }
            }).get();
        } catch (InterruptedException | ExecutionException e10) {
            e = e10;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (!(e instanceof RuntimeException)) {
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
            throw ((RuntimeException) e);
        }
    }

    @Override // nuw20tz.GJpNs6
    public void eLbhX59K(final Wl27nX2 wl27nX2) {
        if (this.xINpNt2d.get()) {
            wl27nX2.mK94T();
            return;
        }
        Runnable runnable = new Runnable() { // from class: nhyo99.U080F
            @Override // java.lang.Runnable
            public final void run() {
                AXWzg4r.yxejkub(this.njNibPNp, wl27nX2);
            }
        };
        Objects.requireNonNull(wl27nX2);
        rtsRj(runnable, new VI3TfJlk(wl27nX2));
    }

    @Override // nhyo99.QLaNltKD
    public kh5243.N1vNRFSd eszJ2B0a(final int i10, final int i11) {
        return z4yzqcs.SFMiYa.rtsRj(androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: nhyo99.LNd998w
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return AXWzg4r.oZ7qYn(this.eszJ2B0a, i10, i11, mY3jR);
            }
        }));
    }

    public final void jAM6dcNA(Runnable runnable) {
        rtsRj(runnable, new Runnable() { // from class: nhyo99.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                AXWzg4r.uTIfLNK0();
            }
        });
    }

    public final Bitmap n84TFkA9(Size size, float[] fArr, int i10) {
        float[] fArr2 = (float[]) fArr.clone();
        irvr1b.O5Z56VT6.eLbhX59K(fArr2, i10, 0.5f, 0.5f);
        irvr1b.O5Z56VT6.zDWsfFRp(fArr2, 0.5f);
        return this.njNibPNp.mTWLV(irvr1b.RkdvoZ.mTWLV(size, i10), fArr2);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.xINpNt2d.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.fdmP9GD);
        Triple triple = null;
        for (Map.Entry entry : this.pz7TsV.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            HTDmd hTDmd = (HTDmd) entry.getKey();
            hTDmd.gGesuy64(this.vskcqLTQ, this.fdmP9GD);
            if (hTDmd.getFormat() == 34) {
                try {
                    this.njNibPNp.uYRSwDm(surfaceTexture.getTimestamp(), this.vskcqLTQ, surface);
                } catch (RuntimeException e10) {
                    BcXKTU.zDWsfFRp("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            } else {
                wodoxfe.HicDZW.zPJpxWz(hTDmd.getFormat() == 256, "Unsupported format: " + hTDmd.getFormat());
                wodoxfe.HicDZW.zPJpxWz(triple == null, "Only one JPEG output is supported.");
                triple = new Triple(surface, hTDmd.aXYSYCVY(), (float[]) this.vskcqLTQ.clone());
            }
        }
        try {
            sMxPLer(triple);
        } catch (RuntimeException e11) {
            oyaOvpOs(e11);
        }
    }

    public final void oyaOvpOs(Throwable th2) {
        Iterator it2 = this.zigsCJW.iterator();
        while (it2.hasNext()) {
            ((AAnYcst) it2.next()).eszJ2B0a().osx7Pl0E(th2);
        }
        this.zigsCJW.clear();
    }

    public final void rJCQt16() {
        if (this.i2VlO && this.dNE3s == 0) {
            Iterator it2 = this.pz7TsV.keySet().iterator();
            while (it2.hasNext()) {
                ((HTDmd) it2.next()).close();
            }
            Iterator it3 = this.zigsCJW.iterator();
            while (it3.hasNext()) {
                ((AAnYcst) it3.next()).eszJ2B0a().osx7Pl0E(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            this.pz7TsV.clear();
            this.njNibPNp.qLLw0g();
            this.vo5p9AUA.quit();
        }
    }

    @Override // nhyo99.QLaNltKD
    public void release() {
        if (this.xINpNt2d.getAndSet(true)) {
            return;
        }
        jAM6dcNA(new Runnable() { // from class: nhyo99.Gyx10a
            @Override // java.lang.Runnable
            public final void run() {
                AXWzg4r.osx7Pl0E(this.njNibPNp);
            }
        });
    }

    public final void rtsRj(final Runnable runnable, final Runnable runnable2) {
        try {
            this.gmzPK.execute(new Runnable() { // from class: nhyo99.HicDZW
                @Override // java.lang.Runnable
                public final void run() {
                    AXWzg4r.mTWLV(this.njNibPNp, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            BcXKTU.uTIfLNK0("DefaultSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    public final void sMxPLer(Triple triple) {
        if (this.zigsCJW.isEmpty()) {
            return;
        }
        if (triple == null) {
            oyaOvpOs(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it2 = this.zigsCJW.iterator();
                int iELbhX59K = -1;
                int iAXYSYCVY = -1;
                Bitmap bitmapN84TFkA9 = null;
                byte[] byteArray = null;
                while (it2.hasNext()) {
                    AAnYcst aAnYcst = (AAnYcst) it2.next();
                    if (iELbhX59K != aAnYcst.eLbhX59K() || bitmapN84TFkA9 == null) {
                        iELbhX59K = aAnYcst.eLbhX59K();
                        if (bitmapN84TFkA9 != null) {
                            bitmapN84TFkA9.recycle();
                        }
                        bitmapN84TFkA9 = n84TFkA9((Size) triple.getSecond(), (float[]) triple.getThird(), iELbhX59K);
                        iAXYSYCVY = -1;
                    }
                    if (iAXYSYCVY != aAnYcst.aXYSYCVY()) {
                        byteArrayOutputStream.reset();
                        iAXYSYCVY = aAnYcst.aXYSYCVY();
                        bitmapN84TFkA9.compress(Bitmap.CompressFormat.JPEG, iAXYSYCVY, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    Surface surface = (Surface) triple.getFirst();
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.rJCQt16(surface, byteArray);
                    aAnYcst.eszJ2B0a().eLbhX59K(null);
                    it2.remove();
                }
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            oyaOvpOs(e10);
        }
    }

    public AXWzg4r(nuw20tz.AfGFIA afGFIA, Map map) {
        this.xINpNt2d = new AtomicBoolean(false);
        this.fdmP9GD = new float[16];
        this.vskcqLTQ = new float[16];
        this.pz7TsV = new LinkedHashMap();
        this.dNE3s = 0;
        this.i2VlO = false;
        this.zigsCJW = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.vo5p9AUA = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.zYD7SXW6 = handler;
        this.gmzPK = dqrdahh.MY3jR.ivfTYNl(handler);
        this.njNibPNp = new H8UuVVi();
        try {
            bsO5Vo(afGFIA, map);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }

    public static /* synthetic */ void uTIfLNK0() {
    }
}
