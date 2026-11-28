package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import btej7.Lx1jI;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import t3jmd7k.SFMiYa;
import tbabm.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements HicDZW {
    public static final /* synthetic */ int vo5p9AUA = 0;
    public final MY3jR njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements GLSurfaceView.Renderer {
        public int dNE3s;
        public final GLSurfaceView njNibPNp;
        public SFMiYa.RFQ3AA8 pz7TsV;
        public static final float[] i2VlO = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};
        public static final float[] zigsCJW = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};
        public static final float[] ca3iT = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};
        public static final String[] bBHqyf = {"y_tex", "u_tex", "v_tex"};
        public static final FloatBuffer xnFvJEz = SFMiYa.rjljd6i(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});
        public final int[] vo5p9AUA = new int[3];
        public final int[] gmzPK = new int[3];
        public final int[] zYD7SXW6 = new int[3];
        public final int[] xINpNt2d = new int[3];
        public final AtomicReference fdmP9GD = new AtomicReference();
        public final FloatBuffer[] vskcqLTQ = new FloatBuffer[3];

        public MY3jR(GLSurfaceView gLSurfaceView) {
            this.njNibPNp = gLSurfaceView;
            for (int i10 = 0; i10 < 3; i10++) {
                int[] iArr = this.zYD7SXW6;
                this.xINpNt2d[i10] = -1;
                iArr[i10] = -1;
            }
        }

        public final void aXYSYCVY() {
            GLES20.glGenTextures(3, this.vo5p9AUA, 0);
            for (int i10 = 0; i10 < 3; i10++) {
                GLES20.glUniform1i(this.pz7TsV.eLbhX59K(bBHqyf[i10]), i10);
                GLES20.glActiveTexture(33984 + i10);
                GLES20.glBindTexture(3553, this.vo5p9AUA[i10]);
                GLES20.glTexParameterf(3553, 10241, 9729.0f);
                GLES20.glTexParameterf(3553, 10240, 9729.0f);
                GLES20.glTexParameterf(3553, 10242, 33071.0f);
                GLES20.glTexParameterf(3553, 10243, 33071.0f);
            }
            SFMiYa.dUI84();
        }

        public void eszJ2B0a(Lx1jI lx1jI) {
            android.support.v4.media.MY3jR.eszJ2B0a(this.fdmP9GD.getAndSet(lx1jI));
            this.njNibPNp.requestRender();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            android.support.v4.media.MY3jR.eszJ2B0a(this.fdmP9GD.getAndSet(null));
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
            GLES20.glViewport(0, 0, i10, i11);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SFMiYa.RFQ3AA8 rfq3aa8 = new SFMiYa.RFQ3AA8("varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n", "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n");
            this.pz7TsV = rfq3aa8;
            GLES20.glVertexAttribPointer(rfq3aa8.eszJ2B0a("in_pos"), 2, 5126, false, 0, (Buffer) xnFvJEz);
            this.gmzPK[0] = this.pz7TsV.eszJ2B0a("in_tc_y");
            this.gmzPK[1] = this.pz7TsV.eszJ2B0a("in_tc_u");
            this.gmzPK[2] = this.pz7TsV.eszJ2B0a("in_tc_v");
            this.dNE3s = this.pz7TsV.eLbhX59K("mColorConversion");
            SFMiYa.dUI84();
            aXYSYCVY();
            SFMiYa.dUI84();
        }
    }

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    public void setOutputBuffer(Lx1jI lx1jI) {
        this.njNibPNp.eszJ2B0a(lx1jI);
    }

    public VideoDecoderGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        MY3jR mY3jR = new MY3jR(this);
        this.njNibPNp = mY3jR;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(mY3jR);
        setRenderMode(0);
    }

    @Deprecated
    public HicDZW getVideoDecoderOutputBufferRenderer() {
        return this;
    }
}
