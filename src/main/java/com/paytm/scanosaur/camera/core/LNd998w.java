package com.paytm.scanosaur.camera.core;

import android.os.Looper;
import androidx.lifecycle.N1vNRFSd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VI3TfJlk;
import com.paytm.scanosaur.camera.view.CameraPreviewView;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public RkdvoZ aXYSYCVY;
    public CameraPreviewView eLbhX59K;
    public final RFQ3AA8 eszJ2B0a;
    public final MY3jR ivfTYNl;
    public IDClkQ0 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements N1vNRFSd {
        public MY3jR() {
        }

        @Override // androidx.lifecycle.N1vNRFSd
        public void onDestroy(RkdvoZ owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            LNd998w.this.rjljd6i();
        }

        @Override // androidx.lifecycle.N1vNRFSd
        public void onStart(RkdvoZ owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            CameraPreviewView cameraPreviewViewDUI84 = LNd998w.this.dUI84();
            if (cameraPreviewViewDUI84 != null) {
                cameraPreviewViewDUI84.setCameraController(LNd998w.this);
            }
        }

        @Override // androidx.lifecycle.N1vNRFSd
        public void onStop(RkdvoZ owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            LNd998w.this.osx7Pl0E().c1pvtY();
            CameraPreviewView cameraPreviewViewDUI84 = LNd998w.this.dUI84();
            if (cameraPreviewViewDUI84 != null) {
                cameraPreviewViewDUI84.setCameraController(null);
            }
        }
    }

    public LNd998w(RFQ3AA8 cameraManager) {
        Intrinsics.checkNotNullParameter(cameraManager, "cameraManager");
        this.eszJ2B0a = cameraManager;
        this.ivfTYNl = new MY3jR();
    }

    public final void aXYSYCVY(RkdvoZ rkdvoZ) {
        this.aXYSYCVY = rkdvoZ;
        rkdvoZ.getLifecycle().eszJ2B0a(this.ivfTYNl);
        this.zDWsfFRp = this.eszJ2B0a.myMyVU();
    }

    public final CameraPreviewView dUI84() {
        return this.eLbhX59K;
    }

    public final void eLbhX59K(RkdvoZ lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        eszJ2B0a();
        if (this.aXYSYCVY != null) {
            rjljd6i();
        }
        if (lifecycleOwner.getLifecycle().aXYSYCVY() == VI3TfJlk.AAnYcst.DESTROYED) {
            throw new IllegalStateException("Can't bind camera when Lifecycle is destroyed already");
        }
        aXYSYCVY(lifecycleOwner);
    }

    public final void eszJ2B0a() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("LifecycleCamera1Controller#bindToLifecycle needs to be called from Main thread");
        }
    }

    public final void ivfTYNl() {
        CameraPreviewView cameraPreviewView = this.eLbhX59K;
        if (cameraPreviewView != null) {
            cameraPreviewView.setCameraController(null);
        }
        this.eLbhX59K = null;
    }

    public final void oZ7qYn(CameraPreviewView cameraPreviewView) {
        this.eLbhX59K = cameraPreviewView;
    }

    public final RFQ3AA8 osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final void rjljd6i() {
        zDWsfFRp();
        IDClkQ0 iDClkQ0 = this.zDWsfFRp;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.eszJ2B0a.c1pvtY();
        ivfTYNl();
    }

    public final void zDWsfFRp() {
        VI3TfJlk lifecycle;
        RkdvoZ rkdvoZ = this.aXYSYCVY;
        if (rkdvoZ != null && (lifecycle = rkdvoZ.getLifecycle()) != null) {
            lifecycle.zDWsfFRp(this.ivfTYNl);
        }
        this.aXYSYCVY = null;
    }
}
