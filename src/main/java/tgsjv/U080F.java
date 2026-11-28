package tgsjv;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function3;
import nhyo99.QLaNltKD;
import nuw20tz.AfGFIA;
import nuw20tz.BcXKTU;
import nuw20tz.HTDmd;
import nuw20tz.Qq2TyU2J;
import nuw20tz.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class U080F implements QLaNltKD, SurfaceTexture.OnFrameAvailableListener {
    public SurfaceTexture dNE3s;
    public boolean fdmP9GD;
    public final Executor gmzPK;
    public SurfaceTexture i2VlO;
    public final RFQ3AA8 njNibPNp;
    public final Map pz7TsV;
    public final HandlerThread vo5p9AUA;
    public final AtomicBoolean vskcqLTQ;
    public int xINpNt2d;
    public final Handler zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static Function3 eszJ2B0a = new Function3() { // from class: tgsjv.SFMiYa
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return new U080F((AfGFIA) obj, (Qq2TyU2J) obj2, (Qq2TyU2J) obj3);
            }
        };

        public static QLaNltKD eszJ2B0a(AfGFIA afGFIA, Qq2TyU2J qq2TyU2J, Qq2TyU2J qq2TyU2J2) {
            return (QLaNltKD) eszJ2B0a.invoke(afGFIA, qq2TyU2J, qq2TyU2J2);
        }
    }

    public U080F(AfGFIA afGFIA, Qq2TyU2J qq2TyU2J, Qq2TyU2J qq2TyU2J2) {
        this(afGFIA, Collections.EMPTY_MAP, qq2TyU2J, qq2TyU2J2);
    }

    public static /* synthetic */ void dUI84(U080F u080f) {
        u080f.fdmP9GD = true;
        u080f.uTIfLNK0();
    }

    private void mTWLV(final AfGFIA afGFIA, final Map map) {
        try {
            androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: tgsjv.W7Cnq5
                @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
                public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                    return U080F.q1ORKN(this.eszJ2B0a, afGFIA, map, mY3jR);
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

    public static /* synthetic */ void oZ7qYn(U080F u080f, HTDmd hTDmd, HTDmd.AAnYcst aAnYcst) {
        u080f.getClass();
        hTDmd.close();
        Surface surface = (Surface) u080f.pz7TsV.remove(hTDmd);
        if (surface != null) {
            u080f.njNibPNp.jAM6dcNA(surface);
        }
    }

    public static /* synthetic */ void osx7Pl0E(U080F u080f, SurfaceTexture surfaceTexture, Surface surface, Wl27nX2.W7Cnq5 w7Cnq5) {
        u080f.getClass();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        u080f.xINpNt2d--;
        u080f.uTIfLNK0();
    }

    public static /* synthetic */ Object q1ORKN(final U080F u080f, final AfGFIA afGFIA, final Map map, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        u080f.getClass();
        u080f.uYRSwDm(new Runnable() { // from class: tgsjv.HicDZW
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                U080F.qLLw0g(this.njNibPNp, afGFIA, map, mY3jR);
            }
        });
        return "Init GlRenderer";
    }

    public static /* synthetic */ void qLLw0g(U080F u080f, AfGFIA afGFIA, Map map, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) throws Throwable {
        u080f.getClass();
        try {
            u080f.njNibPNp.oZ7qYn(afGFIA, map);
            mY3jR.eLbhX59K(null);
        } catch (RuntimeException e10) {
            mY3jR.osx7Pl0E(e10);
        }
    }

    public static /* synthetic */ void rjljd6i(final U080F u080f, final HTDmd hTDmd) {
        Surface surfaceWzitIAJ8 = hTDmd.wzitIAJ8(u080f.gmzPK, new wodoxfe.MY3jR() { // from class: tgsjv.JQAVH
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                U080F.oZ7qYn(this.eszJ2B0a, hTDmd, (HTDmd.AAnYcst) obj);
            }
        });
        u080f.njNibPNp.zPJpxWz(surfaceWzitIAJ8);
        u080f.pz7TsV.put(hTDmd, surfaceWzitIAJ8);
    }

    private void uTIfLNK0() {
        if (this.fdmP9GD && this.xINpNt2d == 0) {
            Iterator it2 = this.pz7TsV.keySet().iterator();
            while (it2.hasNext()) {
                ((HTDmd) it2.next()).close();
            }
            this.pz7TsV.clear();
            this.njNibPNp.qLLw0g();
            this.vo5p9AUA.quit();
        }
    }

    private void uYRSwDm(Runnable runnable) {
        yxejkub(runnable, new Runnable() { // from class: tgsjv.Bv3FS
            @Override // java.lang.Runnable
            public final void run() {
                U080F.ivfTYNl();
            }
        });
    }

    private void yxejkub(final Runnable runnable, final Runnable runnable2) {
        try {
            this.gmzPK.execute(new Runnable() { // from class: tgsjv.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    U080F.zDWsfFRp(this.njNibPNp, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            BcXKTU.uTIfLNK0("DualSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    public static /* synthetic */ void zDWsfFRp(U080F u080f, Runnable runnable, Runnable runnable2) {
        if (u080f.fdmP9GD) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    public static /* synthetic */ void zPJpxWz(final U080F u080f, Wl27nX2 wl27nX2) {
        u080f.xINpNt2d++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(u080f.njNibPNp.oyaOvpOs(wl27nX2.n84TFkA9()));
        surfaceTexture.setDefaultBufferSize(wl27nX2.rJCQt16().getWidth(), wl27nX2.rJCQt16().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        wl27nX2.sMxPLer(surface, u080f.gmzPK, new wodoxfe.MY3jR() { // from class: tgsjv.VVpVRy
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                U080F.osx7Pl0E(this.eszJ2B0a, surfaceTexture, surface, (Wl27nX2.W7Cnq5) obj);
            }
        });
        if (wl27nX2.n84TFkA9()) {
            u080f.dNE3s = surfaceTexture;
        } else {
            u080f.i2VlO = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(u080f, u080f.zYD7SXW6);
        }
    }

    @Override // nuw20tz.GJpNs6
    public void aXYSYCVY(final HTDmd hTDmd) {
        if (this.vskcqLTQ.get()) {
            hTDmd.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: tgsjv.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                U080F.rjljd6i(this.njNibPNp, hTDmd);
            }
        };
        Objects.requireNonNull(hTDmd);
        yxejkub(runnable, new nhyo99.SFMiYa(hTDmd));
    }

    @Override // nuw20tz.GJpNs6
    public void eLbhX59K(final Wl27nX2 wl27nX2) {
        if (this.vskcqLTQ.get()) {
            wl27nX2.mK94T();
            return;
        }
        Runnable runnable = new Runnable() { // from class: tgsjv.XbU7b
            @Override // java.lang.Runnable
            public final void run() {
                U080F.zPJpxWz(this.njNibPNp, wl27nX2);
            }
        };
        Objects.requireNonNull(wl27nX2);
        yxejkub(runnable, new nhyo99.VI3TfJlk(wl27nX2));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.vskcqLTQ.get() || (surfaceTexture2 = this.dNE3s) == null || this.i2VlO == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.i2VlO.updateTexImage();
        for (Map.Entry entry : this.pz7TsV.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            HTDmd hTDmd = (HTDmd) entry.getKey();
            if (hTDmd.getFormat() == 34) {
                try {
                    this.njNibPNp.bsO5Vo(surfaceTexture.getTimestamp(), surface, hTDmd, this.dNE3s, this.i2VlO);
                } catch (RuntimeException e10) {
                    BcXKTU.zDWsfFRp("DualSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            }
        }
    }

    @Override // nhyo99.QLaNltKD
    public void release() {
        if (this.vskcqLTQ.getAndSet(true)) {
            return;
        }
        uYRSwDm(new Runnable() { // from class: tgsjv.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                U080F.dUI84(this.njNibPNp);
            }
        });
    }

    public U080F(AfGFIA afGFIA, Map map, Qq2TyU2J qq2TyU2J, Qq2TyU2J qq2TyU2J2) {
        this.xINpNt2d = 0;
        this.fdmP9GD = false;
        this.vskcqLTQ = new AtomicBoolean(false);
        this.pz7TsV = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.vo5p9AUA = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.zYD7SXW6 = handler;
        this.gmzPK = dqrdahh.MY3jR.ivfTYNl(handler);
        this.njNibPNp = new RFQ3AA8(qq2TyU2J, qq2TyU2J2);
        try {
            mTWLV(afGFIA, map);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }

    public static /* synthetic */ void ivfTYNl() {
    }
}
