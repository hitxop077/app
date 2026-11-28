package tgsjv;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.util.Map;
import nhyo99.H8UuVVi;
import nuw20tz.AfGFIA;
import nuw20tz.BcXKTU;
import nuw20tz.HTDmd;
import nuw20tz.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends H8UuVVi {
    public final Qq2TyU2J mTWLV;
    public final Qq2TyU2J rJCQt16;
    public int uYRSwDm = -1;
    public int yxejkub = -1;

    public RFQ3AA8(Qq2TyU2J qq2TyU2J, Qq2TyU2J qq2TyU2J2) {
        this.mTWLV = qq2TyU2J;
        this.rJCQt16 = qq2TyU2J2;
    }

    public static float[] n84TFkA9(Size size, Size size2, Qq2TyU2J qq2TyU2J) {
        float[] fArrQ1ORKN = seuo101j.LNd998w.q1ORKN();
        float[] fArrQ1ORKN2 = seuo101j.LNd998w.q1ORKN();
        float[] fArrQ1ORKN3 = seuo101j.LNd998w.q1ORKN();
        Matrix.scaleM(fArrQ1ORKN, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        if (((Float) qq2TyU2J.eLbhX59K().eszJ2B0a).floatValue() != 0.0f || ((Float) qq2TyU2J.eLbhX59K().aXYSYCVY).floatValue() != 0.0f) {
            Matrix.translateM(fArrQ1ORKN2, 0, ((Float) qq2TyU2J.aXYSYCVY().eszJ2B0a).floatValue() / ((Float) qq2TyU2J.eLbhX59K().eszJ2B0a).floatValue(), ((Float) qq2TyU2J.aXYSYCVY().aXYSYCVY).floatValue() / ((Float) qq2TyU2J.eLbhX59K().aXYSYCVY).floatValue(), 0.0f);
        }
        Matrix.multiplyMM(fArrQ1ORKN3, 0, fArrQ1ORKN, 0, fArrQ1ORKN2, 0);
        return fArrQ1ORKN3;
    }

    public void bsO5Vo(long j10, Surface surface, HTDmd hTDmd, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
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
        seuo101j.W7Cnq5 w7Cnq5 = w7Cnq5Osx7Pl0E;
        if (surface != this.rjljd6i) {
            rjljd6i(w7Cnq5.eszJ2B0a());
            this.rjljd6i = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE);
        sMxPLer(w7Cnq5, hTDmd, surfaceTexture, this.mTWLV, this.uYRSwDm, true);
        sMxPLer(w7Cnq5, hTDmd, surfaceTexture2, this.rJCQt16, this.yxejkub, false);
        EGLExt.eglPresentationTimeANDROID(this.zDWsfFRp, w7Cnq5.eszJ2B0a(), j10);
        if (EGL14.eglSwapBuffers(this.zDWsfFRp, w7Cnq5.eszJ2B0a())) {
            return;
        }
        BcXKTU.q1ORKN("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        uTIfLNK0(surface, false);
    }

    @Override // nhyo99.H8UuVVi
    public seuo101j.N1vNRFSd oZ7qYn(AfGFIA afGFIA, Map map) throws Throwable {
        seuo101j.N1vNRFSd n1vNRFSdOZ7qYn = super.oZ7qYn(afGFIA, map);
        this.uYRSwDm = seuo101j.LNd998w.mTWLV();
        this.yxejkub = seuo101j.LNd998w.mTWLV();
        return n1vNRFSdOZ7qYn;
    }

    public int oyaOvpOs(boolean z10) {
        seuo101j.LNd998w.rjljd6i(this.eszJ2B0a, true);
        seuo101j.LNd998w.oZ7qYn(this.eLbhX59K);
        return z10 ? this.uYRSwDm : this.yxejkub;
    }

    @Override // nhyo99.H8UuVVi
    public void qLLw0g() {
        super.qLLw0g();
        this.uYRSwDm = -1;
        this.yxejkub = -1;
    }

    public final void sMxPLer(seuo101j.W7Cnq5 w7Cnq5, HTDmd hTDmd, SurfaceTexture surfaceTexture, Qq2TyU2J qq2TyU2J, int i10, boolean z10) {
        rtsRj(i10);
        GLES20.glViewport(0, 0, w7Cnq5.eLbhX59K(), w7Cnq5.aXYSYCVY());
        GLES20.glScissor(0, 0, w7Cnq5.eLbhX59K(), w7Cnq5.aXYSYCVY());
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        hTDmd.eS7gMnr(fArr2, fArr, z10);
        seuo101j.LNd998w.XbU7b xbU7b = (seuo101j.LNd998w.XbU7b) wodoxfe.HicDZW.dUI84(this.qLLw0g);
        if (xbU7b instanceof seuo101j.LNd998w.W7Cnq5) {
            ((seuo101j.LNd998w.W7Cnq5) xbU7b).oZ7qYn(fArr2);
        }
        xbU7b.ivfTYNl(n84TFkA9(new Size((int) (w7Cnq5.eLbhX59K() * ((Float) qq2TyU2J.eLbhX59K().eszJ2B0a).floatValue()), (int) (w7Cnq5.aXYSYCVY() * ((Float) qq2TyU2J.eLbhX59K().aXYSYCVY).floatValue())), new Size(w7Cnq5.eLbhX59K(), w7Cnq5.aXYSYCVY()), qq2TyU2J));
        xbU7b.zDWsfFRp(qq2TyU2J.eszJ2B0a());
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        seuo101j.LNd998w.dUI84("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
