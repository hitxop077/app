package t3jmd7k;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH implements SurfaceTexture.OnFrameAvailableListener, Runnable {
    public static final int[] vskcqLTQ = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};
    public SurfaceTexture fdmP9GD;
    public EGLDisplay gmzPK;
    public final Handler njNibPNp;
    public final int[] vo5p9AUA;
    public EGLSurface xINpNt2d;
    public EGLContext zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RuntimeException {
        private AAnYcst(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
    }

    public JQAVH(Handler handler) {
        this(handler, null);
    }

    public static EGLContext aXYSYCVY(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10) {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i10 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        if (eGLContextEglCreateContext != null) {
            return eGLContextEglCreateContext;
        }
        throw new AAnYcst("eglCreateContext failed");
    }

    public static EGLSurface eLbhX59K(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i10) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (i10 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i10 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eGLSurfaceEglCreatePbufferSurface == null) {
                throw new AAnYcst("eglCreatePbufferSurface failed");
            }
        }
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext)) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        throw new AAnYcst("eglMakeCurrent failed");
    }

    public static EGLConfig eszJ2B0a(EGLDisplay eGLDisplay) {
        EGLConfig eGLConfig;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, vskcqLTQ, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (!zEglChooseConfig || iArr[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
            throw new AAnYcst(YcaGN.mK94T("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        }
        return eGLConfig;
    }

    public static void ivfTYNl(int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        SFMiYa.dUI84();
    }

    public static EGLDisplay osx7Pl0E() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == null) {
            throw new AAnYcst("eglGetDisplay failed");
        }
        int[] iArr = new int[2];
        if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            return eGLDisplayEglGetDisplay;
        }
        throw new AAnYcst("eglInitialize failed");
    }

    public SurfaceTexture dUI84() {
        return (SurfaceTexture) t3jmd7k.MY3jR.ivfTYNl(this.fdmP9GD);
    }

    public void oZ7qYn(int i10) {
        EGLDisplay eGLDisplayOsx7Pl0E = osx7Pl0E();
        this.gmzPK = eGLDisplayOsx7Pl0E;
        EGLConfig eGLConfigEszJ2B0a = eszJ2B0a(eGLDisplayOsx7Pl0E);
        EGLContext eGLContextAXYSYCVY = aXYSYCVY(this.gmzPK, eGLConfigEszJ2B0a, i10);
        this.zYD7SXW6 = eGLContextAXYSYCVY;
        this.xINpNt2d = eLbhX59K(this.gmzPK, eGLConfigEszJ2B0a, eGLContextAXYSYCVY, i10);
        ivfTYNl(this.vo5p9AUA);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.vo5p9AUA[0]);
        this.fdmP9GD = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.njNibPNp.post(this);
    }

    public void rjljd6i() {
        this.njNibPNp.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.fdmP9GD;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.vo5p9AUA, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.gmzPK;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.gmzPK;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.xINpNt2d;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.gmzPK, this.xINpNt2d);
            }
            EGLContext eGLContext = this.zYD7SXW6;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.gmzPK, eGLContext);
            }
            if (YcaGN.eszJ2B0a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.gmzPK;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.gmzPK);
            }
            this.gmzPK = null;
            this.zYD7SXW6 = null;
            this.xINpNt2d = null;
            this.fdmP9GD = null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        zDWsfFRp();
        SurfaceTexture surfaceTexture = this.fdmP9GD;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    public JQAVH(Handler handler, RFQ3AA8 rfq3aa8) {
        this.njNibPNp = handler;
        this.vo5p9AUA = new int[1];
    }

    public final void zDWsfFRp() {
    }
}
