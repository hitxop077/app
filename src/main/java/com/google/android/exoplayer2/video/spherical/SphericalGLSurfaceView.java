package com.google.android.exoplayer2.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import qukrtz9r.GU39Hcg;
import t3jmd7k.YcaGN;
import tbabm.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class SphericalGLSurfaceView extends GLSurfaceView {
    public static final /* synthetic */ int bBHqyf = 0;
    public boolean ca3iT;
    public Surface dNE3s;
    public final com.google.android.exoplayer2.video.spherical.AAnYcst fdmP9GD;
    public final Sensor gmzPK;
    public boolean i2VlO;
    public final CopyOnWriteArrayList njNibPNp;
    public SurfaceTexture pz7TsV;
    public final SensorManager vo5p9AUA;
    public final GU39Hcg vskcqLTQ;
    public final Handler xINpNt2d;
    public final com.google.android.exoplayer2.video.spherical.MY3jR zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void bsO5Vo(Surface surface);

        void sMxPLer(Surface surface);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements GLSurfaceView.Renderer, com.google.android.exoplayer2.video.spherical.AAnYcst.MY3jR, com.google.android.exoplayer2.video.spherical.MY3jR.InterfaceC0844MY3jR {
        public final float[] fdmP9GD;
        public final GU39Hcg njNibPNp;
        public float pz7TsV;
        public float vskcqLTQ;
        public final float[] xINpNt2d;
        public final float[] zYD7SXW6;
        public final float[] vo5p9AUA = new float[16];
        public final float[] gmzPK = new float[16];
        public final float[] dNE3s = new float[16];
        public final float[] i2VlO = new float[16];

        public MY3jR(GU39Hcg gU39Hcg) {
            float[] fArr = new float[16];
            this.zYD7SXW6 = fArr;
            float[] fArr2 = new float[16];
            this.xINpNt2d = fArr2;
            float[] fArr3 = new float[16];
            this.fdmP9GD = fArr3;
            this.njNibPNp = gU39Hcg;
            Matrix.setIdentityM(fArr, 0);
            Matrix.setIdentityM(fArr2, 0);
            Matrix.setIdentityM(fArr3, 0);
            this.pz7TsV = 3.1415927f;
        }

        @Override // com.google.android.exoplayer2.video.spherical.AAnYcst.MY3jR
        public synchronized void aXYSYCVY(PointF pointF) {
            this.vskcqLTQ = pointF.y;
            zDWsfFRp();
            Matrix.setRotateM(this.fdmP9GD, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        public final float eLbhX59K(float f10) {
            if (f10 > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f10))) * 2.0d);
            }
            return 90.0f;
        }

        @Override // com.google.android.exoplayer2.video.spherical.MY3jR.InterfaceC0844MY3jR
        public synchronized void eszJ2B0a(float[] fArr, float f10) {
            float[] fArr2 = this.zYD7SXW6;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.pz7TsV = -f10;
            zDWsfFRp();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.i2VlO, 0, this.zYD7SXW6, 0, this.fdmP9GD, 0);
                Matrix.multiplyMM(this.dNE3s, 0, this.xINpNt2d, 0, this.i2VlO, 0);
            }
            Matrix.multiplyMM(this.gmzPK, 0, this.vo5p9AUA, 0, this.dNE3s, 0);
            this.njNibPNp.eLbhX59K(this.gmzPK, false);
        }

        @Override // com.google.android.exoplayer2.video.spherical.AAnYcst.MY3jR
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return SphericalGLSurfaceView.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
            float f10 = i10 / i11;
            Matrix.perspectiveM(this.vo5p9AUA, 0, eLbhX59K(f10), f10, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView.this.ivfTYNl(this.njNibPNp.zDWsfFRp());
        }

        public final void zDWsfFRp() {
            Matrix.setRotateM(this.xINpNt2d, 0, -this.vskcqLTQ, (float) Math.cos(this.pz7TsV), (float) Math.sin(this.pz7TsV), 0.0f);
        }
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void aXYSYCVY(SphericalGLSurfaceView sphericalGLSurfaceView, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = sphericalGLSurfaceView.pz7TsV;
        Surface surface = sphericalGLSurfaceView.dNE3s;
        Surface surface2 = new Surface(surfaceTexture);
        sphericalGLSurfaceView.pz7TsV = surfaceTexture;
        sphericalGLSurfaceView.dNE3s = surface2;
        Iterator it2 = sphericalGLSurfaceView.njNibPNp.iterator();
        while (it2.hasNext()) {
            ((AAnYcst) it2.next()).sMxPLer(surface2);
        }
        osx7Pl0E(surfaceTexture2, surface);
    }

    public static /* synthetic */ void eszJ2B0a(SphericalGLSurfaceView sphericalGLSurfaceView) {
        Surface surface = sphericalGLSurfaceView.dNE3s;
        if (surface != null) {
            Iterator it2 = sphericalGLSurfaceView.njNibPNp.iterator();
            while (it2.hasNext()) {
                ((AAnYcst) it2.next()).bsO5Vo(surface);
            }
        }
        osx7Pl0E(sphericalGLSurfaceView.pz7TsV, surface);
        sphericalGLSurfaceView.pz7TsV = null;
        sphericalGLSurfaceView.dNE3s = null;
    }

    public static void osx7Pl0E(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    public void dUI84(AAnYcst aAnYcst) {
        this.njNibPNp.remove(aAnYcst);
    }

    public qukrtz9r.MY3jR getCameraMotionListener() {
        return this.vskcqLTQ;
    }

    public JQAVH getVideoFrameMetadataListener() {
        return this.vskcqLTQ;
    }

    public Surface getVideoSurface() {
        return this.dNE3s;
    }

    public final void ivfTYNl(final SurfaceTexture surfaceTexture) {
        this.xINpNt2d.post(new Runnable() { // from class: qukrtz9r.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.aXYSYCVY(this.njNibPNp, surfaceTexture);
            }
        });
    }

    public final void oZ7qYn() {
        boolean z10 = this.i2VlO && this.zigsCJW;
        Sensor sensor = this.gmzPK;
        if (sensor == null || z10 == this.ca3iT) {
            return;
        }
        if (z10) {
            this.vo5p9AUA.registerListener(this.zYD7SXW6, sensor, 0);
        } else {
            this.vo5p9AUA.unregisterListener(this.zYD7SXW6);
        }
        this.ca3iT = z10;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.xINpNt2d.post(new Runnable() { // from class: qukrtz9r.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                SphericalGLSurfaceView.eszJ2B0a(this.njNibPNp);
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.zigsCJW = false;
        oZ7qYn();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.zigsCJW = true;
        oZ7qYn();
    }

    public void setDefaultStereoMode(int i10) {
        this.vskcqLTQ.dUI84(i10);
    }

    public void setUseSensorRotation(boolean z10) {
        this.i2VlO = z10;
        oZ7qYn();
    }

    public void zDWsfFRp(AAnYcst aAnYcst) {
        this.njNibPNp.add(aAnYcst);
    }

    public SphericalGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new CopyOnWriteArrayList();
        this.xINpNt2d = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) t3jmd7k.MY3jR.ivfTYNl(context.getSystemService("sensor"));
        this.vo5p9AUA = sensorManager;
        Sensor defaultSensor = YcaGN.eszJ2B0a >= 18 ? sensorManager.getDefaultSensor(15) : null;
        this.gmzPK = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        GU39Hcg gU39Hcg = new GU39Hcg();
        this.vskcqLTQ = gU39Hcg;
        MY3jR mY3jR = new MY3jR(gU39Hcg);
        com.google.android.exoplayer2.video.spherical.AAnYcst aAnYcst = new com.google.android.exoplayer2.video.spherical.AAnYcst(context, mY3jR, 25.0f);
        this.fdmP9GD = aAnYcst;
        this.zYD7SXW6 = new com.google.android.exoplayer2.video.spherical.MY3jR(((WindowManager) t3jmd7k.MY3jR.ivfTYNl((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), aAnYcst, mY3jR);
        this.i2VlO = true;
        setEGLContextClientVersion(2);
        setRenderer(mY3jR);
        setOnTouchListener(aAnYcst);
    }
}
