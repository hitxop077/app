package nhyo99;

import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import nuw20tz.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class H8UuVVi {
    public EGLConfig dUI84;
    public Thread eLbhX59K;
    public Surface rjljd6i;
    public final AtomicBoolean eszJ2B0a = new AtomicBoolean(false);
    public final Map aXYSYCVY = new HashMap();
    public EGLDisplay zDWsfFRp = EGL14.EGL_NO_DISPLAY;
    public EGLContext ivfTYNl = EGL14.EGL_NO_CONTEXT;
    public int[] osx7Pl0E = seuo101j.LNd998w.eszJ2B0a;
    public EGLSurface oZ7qYn = EGL14.EGL_NO_SURFACE;
    public Map zPJpxWz = Collections.EMPTY_MAP;
    public seuo101j.LNd998w.XbU7b qLLw0g = null;
    public seuo101j.LNd998w.N1vNRFSd q1ORKN = seuo101j.LNd998w.N1vNRFSd.UNKNOWN;
    public int uTIfLNK0 = -1;

    public final void aXYSYCVY(nuw20tz.AfGFIA afGFIA, seuo101j.N1vNRFSd.MY3jR mY3jR) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.zDWsfFRp = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.zDWsfFRp, iArr, 0, iArr, 1)) {
            this.zDWsfFRp = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        if (mY3jR != null) {
            mY3jR.eLbhX59K(iArr[0] + "." + iArr[1]);
        }
        int i10 = afGFIA.zDWsfFRp() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.zDWsfFRp, new int[]{12324, i10, 12323, i10, 12322, i10, 12321, afGFIA.zDWsfFRp() ? 2 : 8, 12325, 0, 12326, 0, 12352, afGFIA.zDWsfFRp() ? 64 : 4, 12610, afGFIA.zDWsfFRp() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.zDWsfFRp, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, afGFIA.zDWsfFRp() ? 3 : 2, 12344}, 0);
        seuo101j.LNd998w.osx7Pl0E("eglCreateContext");
        this.dUI84 = eGLConfig;
        this.ivfTYNl = eGLContextEglCreateContext;
        EGL14.eglQueryContext(this.zDWsfFRp, eGLContextEglCreateContext, 12440, new int[1], 0);
    }

    public int dUI84() {
        seuo101j.LNd998w.rjljd6i(this.eszJ2B0a, true);
        seuo101j.LNd998w.oZ7qYn(this.eLbhX59K);
        return this.uTIfLNK0;
    }

    public seuo101j.W7Cnq5 eLbhX59K(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.zDWsfFRp;
            EGLConfig eGLConfig = this.dUI84;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceRJCQt16 = seuo101j.LNd998w.rJCQt16(eGLDisplay, eGLConfig, surface, this.osx7Pl0E);
            Size sizeC1pvtY = seuo101j.LNd998w.c1pvtY(this.zDWsfFRp, eGLSurfaceRJCQt16);
            return seuo101j.W7Cnq5.zDWsfFRp(eGLSurfaceRJCQt16, sizeC1pvtY.getWidth(), sizeC1pvtY.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e10) {
            BcXKTU.uTIfLNK0("OpenGlRenderer", "Failed to create EGL surface: " + e10.getMessage(), e10);
            return null;
        }
    }

    public final void eszJ2B0a(int i10) {
        GLES20.glActiveTexture(33984);
        seuo101j.LNd998w.dUI84("glActiveTexture");
        GLES20.glBindTexture(36197, i10);
        seuo101j.LNd998w.dUI84("glBindTexture");
    }

    public final wodoxfe.N1vNRFSd ivfTYNl(nuw20tz.AfGFIA afGFIA) {
        seuo101j.LNd998w.rjljd6i(this.eszJ2B0a, false);
        try {
            aXYSYCVY(afGFIA, null);
            zDWsfFRp();
            rjljd6i(this.oZ7qYn);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.zDWsfFRp, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new wodoxfe.N1vNRFSd(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e10) {
            BcXKTU.uTIfLNK0("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e10.getMessage(), e10);
            return new wodoxfe.N1vNRFSd("", "");
        } finally {
            q1ORKN();
        }
    }

    public void jAM6dcNA(Surface surface) {
        seuo101j.LNd998w.rjljd6i(this.eszJ2B0a, true);
        seuo101j.LNd998w.oZ7qYn(this.eLbhX59K);
        uTIfLNK0(surface, true);
    }

    public Bitmap mTWLV(Size size, float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(size.getWidth() * size.getHeight() * 4);
        rJCQt16(byteBufferAllocateDirect, size, fArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.zPJpxWz(bitmapCreateBitmap, byteBufferAllocateDirect, size.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public seuo101j.N1vNRFSd oZ7qYn(nuw20tz.AfGFIA afGFIA, Map map) throws Throwable {
        seuo101j.LNd998w.rjljd6i(this.eszJ2B0a, false);
        seuo101j.N1vNRFSd.MY3jR mY3jREszJ2B0a = seuo101j.N1vNRFSd.eszJ2B0a();
        try {
            if (afGFIA.zDWsfFRp()) {
                wodoxfe.N1vNRFSd n1vNRFSdIvfTYNl = ivfTYNl(afGFIA);
                String str = (String) wodoxfe.HicDZW.dUI84((String) n1vNRFSdIvfTYNl.eszJ2B0a);
                String str2 = (String) wodoxfe.HicDZW.dUI84((String) n1vNRFSdIvfTYNl.aXYSYCVY);
                if (!str.contains("GL_EXT_YUV_target")) {
                    BcXKTU.q1ORKN("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    afGFIA = nuw20tz.AfGFIA.zDWsfFRp;
                }
                this.osx7Pl0E = seuo101j.LNd998w.qLLw0g(str2, afGFIA);
                mY3jREszJ2B0a.zDWsfFRp(str);
                mY3jREszJ2B0a.aXYSYCVY(str2);
            }
            aXYSYCVY(afGFIA, mY3jREszJ2B0a);
            zDWsfFRp();
            rjljd6i(this.oZ7qYn);
            mY3jREszJ2B0a.ivfTYNl(seuo101j.LNd998w.sMxPLer());
            this.zPJpxWz = seuo101j.LNd998w.yxejkub(afGFIA, map);
            int iMTWLV = seuo101j.LNd998w.mTWLV();
            this.uTIfLNK0 = iMTWLV;
            rtsRj(iMTWLV);
            this.eLbhX59K = Thread.currentThread();
            this.eszJ2B0a.set(true);
            return mY3jREszJ2B0a.eszJ2B0a();
        } catch (IllegalArgumentException e10) {
            e = e10;
            q1ORKN();
            throw e;
        } catch (IllegalStateException e11) {
            e = e11;
            q1ORKN();
            throw e;
        }
    }

    public seuo101j.W7Cnq5 osx7Pl0E(Surface surface) {
        wodoxfe.HicDZW.zPJpxWz(this.aXYSYCVY.containsKey(surface), "The surface is not registered.");
        seuo101j.W7Cnq5 w7Cnq5 = (seuo101j.W7Cnq5) this.aXYSYCVY.get(surface);
        Objects.requireNonNull(w7Cnq5);
        return w7Cnq5;
    }

    public final void q1ORKN() {
        Iterator it2 = this.zPJpxWz.values().iterator();
        while (it2.hasNext()) {
            ((seuo101j.LNd998w.XbU7b) it2.next()).aXYSYCVY();
        }
        this.zPJpxWz = Collections.EMPTY_MAP;
        this.qLLw0g = null;
        if (!Objects.equals(this.zDWsfFRp, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.zDWsfFRp;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (seuo101j.W7Cnq5 w7Cnq5 : this.aXYSYCVY.values()) {
                if (!Objects.equals(w7Cnq5.eszJ2B0a(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.zDWsfFRp, w7Cnq5.eszJ2B0a())) {
                    seuo101j.LNd998w.ivfTYNl("eglDestroySurface");
                }
            }
            this.aXYSYCVY.clear();
            if (!Objects.equals(this.oZ7qYn, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.zDWsfFRp, this.oZ7qYn);
                this.oZ7qYn = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.ivfTYNl, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.zDWsfFRp, this.ivfTYNl);
                this.ivfTYNl = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.zDWsfFRp);
            this.zDWsfFRp = EGL14.EGL_NO_DISPLAY;
        }
        this.dUI84 = null;
        this.uTIfLNK0 = -1;
        this.q1ORKN = seuo101j.LNd998w.N1vNRFSd.UNKNOWN;
        this.rjljd6i = null;
        this.eLbhX59K = null;
    }

    public void qLLw0g() {
        if (this.eszJ2B0a.getAndSet(false)) {
            seuo101j.LNd998w.oZ7qYn(this.eLbhX59K);
            q1ORKN();
        }
    }

    public final void rJCQt16(ByteBuffer byteBuffer, Size size, float[] fArr) {
        wodoxfe.HicDZW.aXYSYCVY(byteBuffer.capacity() == (size.getWidth() * size.getHeight()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        wodoxfe.HicDZW.aXYSYCVY(byteBuffer.isDirect(), "ByteBuffer is not direct.");
        int iN84TFkA9 = seuo101j.LNd998w.n84TFkA9();
        GLES20.glActiveTexture(33985);
        seuo101j.LNd998w.dUI84("glActiveTexture");
        GLES20.glBindTexture(3553, iN84TFkA9);
        seuo101j.LNd998w.dUI84("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, size.getWidth(), size.getHeight(), 0, 6407, 5121, null);
        seuo101j.LNd998w.dUI84("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int iOyaOvpOs = seuo101j.LNd998w.oyaOvpOs();
        GLES20.glBindFramebuffer(36160, iOyaOvpOs);
        seuo101j.LNd998w.dUI84("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iN84TFkA9, 0);
        seuo101j.LNd998w.dUI84("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        seuo101j.LNd998w.dUI84("glActiveTexture");
        GLES20.glBindTexture(36197, this.uTIfLNK0);
        seuo101j.LNd998w.dUI84("glBindTexture");
        this.rjljd6i = null;
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
        GLES20.glScissor(0, 0, size.getWidth(), size.getHeight());
        seuo101j.LNd998w.XbU7b xbU7b = (seuo101j.LNd998w.XbU7b) wodoxfe.HicDZW.dUI84(this.qLLw0g);
        if (xbU7b instanceof seuo101j.LNd998w.W7Cnq5) {
            ((seuo101j.LNd998w.W7Cnq5) xbU7b).oZ7qYn(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        seuo101j.LNd998w.dUI84("glDrawArrays");
        GLES20.glReadPixels(0, 0, size.getWidth(), size.getHeight(), 6408, 5121, byteBuffer);
        seuo101j.LNd998w.dUI84("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        seuo101j.LNd998w.rtsRj(iN84TFkA9);
        seuo101j.LNd998w.jAM6dcNA(iOyaOvpOs);
        eszJ2B0a(this.uTIfLNK0);
    }

    public void rjljd6i(EGLSurface eGLSurface) {
        wodoxfe.HicDZW.dUI84(this.zDWsfFRp);
        wodoxfe.HicDZW.dUI84(this.ivfTYNl);
        if (!EGL14.eglMakeCurrent(this.zDWsfFRp, eGLSurface, eGLSurface, this.ivfTYNl)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public void rtsRj(int i10) {
        seuo101j.LNd998w.XbU7b xbU7b = (seuo101j.LNd998w.XbU7b) this.zPJpxWz.get(this.q1ORKN);
        if (xbU7b == null) {
            throw new IllegalStateException("Unable to configure program for input format: " + this.q1ORKN);
        }
        if (this.qLLw0g != xbU7b) {
            this.qLLw0g = xbU7b;
            xbU7b.osx7Pl0E();
            Objects.toString(this.q1ORKN);
            Objects.toString(this.qLLw0g);
        }
        eszJ2B0a(i10);
    }

    public void uTIfLNK0(Surface surface, boolean z10) {
        if (this.rjljd6i == surface) {
            this.rjljd6i = null;
            rjljd6i(this.oZ7qYn);
        }
        seuo101j.W7Cnq5 w7Cnq5 = z10 ? (seuo101j.W7Cnq5) this.aXYSYCVY.remove(surface) : (seuo101j.W7Cnq5) this.aXYSYCVY.put(surface, seuo101j.LNd998w.q1ORKN);
        if (w7Cnq5 == null || w7Cnq5 == seuo101j.LNd998w.q1ORKN) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.zDWsfFRp, w7Cnq5.eszJ2B0a());
        } catch (RuntimeException e10) {
            BcXKTU.uTIfLNK0("OpenGlRenderer", "Failed to destroy EGL surface: " + e10.getMessage(), e10);
        }
    }

    public void uYRSwDm(long j10, float[] fArr, Surface surface) {
        seuo101j.LNd998w.rjljd6i(this.eszJ2B0a, true);
        seuo101j.LNd998w.oZ7qYn(this.eLbhX59K);
        seuo101j.W7Cnq5 w7Cnq5Osx7Pl0E = osx7Pl0E(surface);
        if (w7Cnq5Osx7Pl0E == seuo101j.LNd998w.q1ORKN) {
            w7Cnq5Osx7Pl0E = eLbhX59K(surface);
            if (w7Cnq5Osx7Pl0E == null) {
                return;
            } else {
                this.aXYSYCVY.put(surface, w7Cnq5Osx7Pl0E);
            }
        }
        if (surface != this.rjljd6i) {
            rjljd6i(w7Cnq5Osx7Pl0E.eszJ2B0a());
            this.rjljd6i = surface;
            GLES20.glViewport(0, 0, w7Cnq5Osx7Pl0E.eLbhX59K(), w7Cnq5Osx7Pl0E.aXYSYCVY());
            GLES20.glScissor(0, 0, w7Cnq5Osx7Pl0E.eLbhX59K(), w7Cnq5Osx7Pl0E.aXYSYCVY());
        }
        seuo101j.LNd998w.XbU7b xbU7b = (seuo101j.LNd998w.XbU7b) wodoxfe.HicDZW.dUI84(this.qLLw0g);
        if (xbU7b instanceof seuo101j.LNd998w.W7Cnq5) {
            ((seuo101j.LNd998w.W7Cnq5) xbU7b).oZ7qYn(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        seuo101j.LNd998w.dUI84("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.zDWsfFRp, w7Cnq5Osx7Pl0E.eszJ2B0a(), j10);
        if (EGL14.eglSwapBuffers(this.zDWsfFRp, w7Cnq5Osx7Pl0E.eszJ2B0a())) {
            return;
        }
        BcXKTU.q1ORKN("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        uTIfLNK0(surface, false);
    }

    public void yxejkub(seuo101j.LNd998w.N1vNRFSd n1vNRFSd) {
        seuo101j.LNd998w.rjljd6i(this.eszJ2B0a, true);
        seuo101j.LNd998w.oZ7qYn(this.eLbhX59K);
        if (this.q1ORKN != n1vNRFSd) {
            this.q1ORKN = n1vNRFSd;
            rtsRj(this.uTIfLNK0);
        }
    }

    public final void zDWsfFRp() {
        EGLDisplay eGLDisplay = this.zDWsfFRp;
        EGLConfig eGLConfig = this.dUI84;
        Objects.requireNonNull(eGLConfig);
        this.oZ7qYn = seuo101j.LNd998w.uYRSwDm(eGLDisplay, eGLConfig, 1, 1);
    }

    public void zPJpxWz(Surface surface) {
        seuo101j.LNd998w.rjljd6i(this.eszJ2B0a, true);
        seuo101j.LNd998w.oZ7qYn(this.eLbhX59K);
        if (this.aXYSYCVY.containsKey(surface)) {
            return;
        }
        this.aXYSYCVY.put(surface, seuo101j.LNd998w.q1ORKN);
    }
}
