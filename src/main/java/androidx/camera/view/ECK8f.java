package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import nuw20tz.BcXKTU;
import nuw20tz.Wl27nX2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ECK8f extends PGzD6265 {
    public kh5243.N1vNRFSd dUI84;
    public TextureView ivfTYNl;
    public Wl27nX2 oZ7qYn;
    public SurfaceTexture osx7Pl0E;
    public PGzD6265.MY3jR q1ORKN;
    public AtomicReference qLLw0g;
    public boolean rjljd6i;
    public Executor uTIfLNK0;
    public SurfaceTexture zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TextureView.SurfaceTextureListener {

        /* JADX INFO: renamed from: androidx.camera.view.ECK8f$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C0298MY3jR implements z4yzqcs.RFQ3AA8 {
            public final /* synthetic */ SurfaceTexture eszJ2B0a;

            public C0298MY3jR(SurfaceTexture surfaceTexture) {
                this.eszJ2B0a = surfaceTexture;
            }

            @Override // z4yzqcs.RFQ3AA8
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public void onSuccess(Wl27nX2.W7Cnq5 w7Cnq5) {
                wodoxfe.HicDZW.zPJpxWz(w7Cnq5.eszJ2B0a() != 3, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                BcXKTU.eszJ2B0a("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                this.eszJ2B0a.release();
                ECK8f eCK8f = ECK8f.this;
                if (eCK8f.zPJpxWz != null) {
                    eCK8f.zPJpxWz = null;
                }
            }

            @Override // z4yzqcs.RFQ3AA8
            public void onFailure(Throwable th2) {
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th2);
            }
        }

        public MY3jR() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            BcXKTU.eszJ2B0a("TextureViewImpl", "SurfaceTexture available. Size: " + i10 + "x" + i11);
            ECK8f eCK8f = ECK8f.this;
            eCK8f.osx7Pl0E = surfaceTexture;
            if (eCK8f.dUI84 == null) {
                eCK8f.jAM6dcNA();
                return;
            }
            wodoxfe.HicDZW.dUI84(eCK8f.oZ7qYn);
            BcXKTU.eszJ2B0a("TextureViewImpl", "Surface invalidated " + ECK8f.this.oZ7qYn);
            ECK8f.this.oZ7qYn.uYRSwDm().zDWsfFRp();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            ECK8f eCK8f = ECK8f.this;
            eCK8f.osx7Pl0E = null;
            kh5243.N1vNRFSd n1vNRFSd = eCK8f.dUI84;
            if (n1vNRFSd == null) {
                BcXKTU.eszJ2B0a("TextureViewImpl", "SurfaceTexture about to be destroyed");
                return true;
            }
            z4yzqcs.SFMiYa.zPJpxWz(n1vNRFSd, new C0298MY3jR(surfaceTexture), fc6oya3h.RFQ3AA8.rjljd6i(ECK8f.this.ivfTYNl.getContext()));
            ECK8f.this.zPJpxWz = surfaceTexture;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            BcXKTU.eszJ2B0a("TextureViewImpl", "SurfaceTexture size changed: " + i10 + "x" + i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = (androidx.concurrent.futures.RFQ3AA8.MY3jR) ECK8f.this.qLLw0g.getAndSet(null);
            if (mY3jR != null) {
                mY3jR.eLbhX59K(null);
            }
            ECK8f.this.getClass();
            Executor executor = ECK8f.this.uTIfLNK0;
        }
    }

    public ECK8f(FrameLayout frameLayout, JmXmcSi jmXmcSi) {
        super(frameLayout, jmXmcSi);
        this.rjljd6i = false;
        this.qLLw0g = new AtomicReference();
    }

    public static /* synthetic */ void q1ORKN(ECK8f eCK8f, Surface surface, kh5243.N1vNRFSd n1vNRFSd, Wl27nX2 wl27nX2) {
        eCK8f.getClass();
        BcXKTU.eszJ2B0a("TextureViewImpl", "Safe to release surface.");
        eCK8f.mTWLV();
        surface.release();
        if (eCK8f.dUI84 == n1vNRFSd) {
            eCK8f.dUI84 = null;
        }
        if (eCK8f.oZ7qYn == wl27nX2) {
            eCK8f.oZ7qYn = null;
        }
    }

    public static /* synthetic */ Object qLLw0g(ECK8f eCK8f, Surface surface, final androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        eCK8f.getClass();
        BcXKTU.eszJ2B0a("TextureViewImpl", "Surface set on Preview.");
        Wl27nX2 wl27nX2 = eCK8f.oZ7qYn;
        Executor executorEszJ2B0a = dqrdahh.MY3jR.eszJ2B0a();
        Objects.requireNonNull(mY3jR);
        wl27nX2.sMxPLer(surface, executorEszJ2B0a, new wodoxfe.MY3jR() { // from class: androidx.camera.view.Kuh1mAB7
            @Override // wodoxfe.MY3jR
            public final void accept(Object obj) {
                mY3jR.eLbhX59K((Wl27nX2.W7Cnq5) obj);
            }
        });
        return "provideSurface[request=" + eCK8f.oZ7qYn + " surface=" + surface + "]";
    }

    public static /* synthetic */ void uTIfLNK0(ECK8f eCK8f, Wl27nX2 wl27nX2) {
        Wl27nX2 wl27nX3 = eCK8f.oZ7qYn;
        if (wl27nX3 != null && wl27nX3 == wl27nX2) {
            eCK8f.oZ7qYn = null;
            eCK8f.dUI84 = null;
        }
        eCK8f.mTWLV();
    }

    public static /* synthetic */ Object uYRSwDm(ECK8f eCK8f, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        eCK8f.qLLw0g.set(mY3jR);
        return "textureViewImpl_waitForNextFrame";
    }

    @Override // androidx.camera.view.PGzD6265
    public View aXYSYCVY() {
        return this.ivfTYNl;
    }

    @Override // androidx.camera.view.PGzD6265
    public void dUI84(final Wl27nX2 wl27nX2, PGzD6265.MY3jR mY3jR) {
        this.eszJ2B0a = wl27nX2.rJCQt16();
        yxejkub();
        Wl27nX2 wl27nX3 = this.oZ7qYn;
        if (wl27nX3 != null && wl27nX3.mK94T()) {
            mTWLV();
        }
        this.oZ7qYn = wl27nX2;
        this.q1ORKN = mY3jR;
        wl27nX2.qLLw0g(fc6oya3h.RFQ3AA8.rjljd6i(this.ivfTYNl.getContext()), new Runnable() { // from class: androidx.camera.view.YcaGN
            @Override // java.lang.Runnable
            public final void run() {
                ECK8f.uTIfLNK0(this.njNibPNp, wl27nX2);
            }
        });
        jAM6dcNA();
    }

    @Override // androidx.camera.view.PGzD6265
    public Bitmap eLbhX59K() {
        TextureView textureView = this.ivfTYNl;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.ivfTYNl.getBitmap();
    }

    @Override // androidx.camera.view.PGzD6265
    public void ivfTYNl() {
        this.rjljd6i = true;
    }

    public void jAM6dcNA() {
        SurfaceTexture surfaceTexture;
        Size size = this.eszJ2B0a;
        if (size == null || (surfaceTexture = this.osx7Pl0E) == null || this.oZ7qYn == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.eszJ2B0a.getHeight());
        final Surface surface = new Surface(this.osx7Pl0E);
        final Wl27nX2 wl27nX2 = this.oZ7qYn;
        final kh5243.N1vNRFSd n1vNRFSdEszJ2B0a = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.camera.view.BgOcqi
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return ECK8f.qLLw0g(this.eszJ2B0a, surface, mY3jR);
            }
        });
        this.dUI84 = n1vNRFSdEszJ2B0a;
        n1vNRFSdEszJ2B0a.yxejkub(new Runnable() { // from class: androidx.camera.view.FsJiNjAN
            @Override // java.lang.Runnable
            public final void run() {
                ECK8f.q1ORKN(this.njNibPNp, surface, n1vNRFSdEszJ2B0a, wl27nX2);
            }
        }, fc6oya3h.RFQ3AA8.rjljd6i(this.ivfTYNl.getContext()));
        osx7Pl0E();
    }

    public final void mTWLV() {
        PGzD6265.MY3jR mY3jR = this.q1ORKN;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
            this.q1ORKN = null;
        }
    }

    public final void rJCQt16() {
        if (!this.rjljd6i || this.zPJpxWz == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.ivfTYNl.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.zPJpxWz;
        if (surfaceTexture != surfaceTexture2) {
            this.ivfTYNl.setSurfaceTexture(surfaceTexture2);
            this.zPJpxWz = null;
            this.rjljd6i = false;
        }
    }

    @Override // androidx.camera.view.PGzD6265
    public void rjljd6i(Executor executor, PreviewView.LNd998w lNd998w) {
        this.uTIfLNK0 = executor;
    }

    public void yxejkub() {
        wodoxfe.HicDZW.dUI84(this.aXYSYCVY);
        wodoxfe.HicDZW.dUI84(this.eszJ2B0a);
        TextureView textureView = new TextureView(this.aXYSYCVY.getContext());
        this.ivfTYNl = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.eszJ2B0a.getWidth(), this.eszJ2B0a.getHeight()));
        this.ivfTYNl.setSurfaceTextureListener(new MY3jR());
        this.aXYSYCVY.removeAllViews();
        this.aXYSYCVY.addView(this.ivfTYNl);
    }

    @Override // androidx.camera.view.PGzD6265
    public void zDWsfFRp() {
        rJCQt16();
    }

    @Override // androidx.camera.view.PGzD6265
    public kh5243.N1vNRFSd zPJpxWz() {
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.camera.view.CWlPQz9u
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return ECK8f.uYRSwDm(this.eszJ2B0a, mY3jR);
            }
        });
    }
}
