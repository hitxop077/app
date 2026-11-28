package qukrtz9r;

import android.opengl.GLES20;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import t3jmd7k.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b {
    public MY3jR aXYSYCVY;
    public int dUI84;
    public MY3jR eLbhX59K;
    public int eszJ2B0a;
    public int ivfTYNl;
    public int oZ7qYn;
    public int osx7Pl0E;
    public int rjljd6i;
    public SFMiYa.RFQ3AA8 zDWsfFRp;
    public static final float[] zPJpxWz = {1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] qLLw0g = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 0.5f, 1.0f};
    public static final float[] q1ORKN = {1.0f, 0.0f, 0.0f, 0.0f, -0.5f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] uTIfLNK0 = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f};
    public static final float[] uYRSwDm = {0.5f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.5f, 1.0f, 1.0f};

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final FloatBuffer aXYSYCVY;
        public final FloatBuffer eLbhX59K;
        public final int eszJ2B0a;
        public final int zDWsfFRp;

        public MY3jR(LNd998w.AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst.eszJ2B0a();
            this.aXYSYCVY = SFMiYa.rjljd6i(aAnYcst.eLbhX59K);
            this.eLbhX59K = SFMiYa.rjljd6i(aAnYcst.zDWsfFRp);
            int i10 = aAnYcst.aXYSYCVY;
            if (i10 == 1) {
                this.zDWsfFRp = 5;
            } else if (i10 != 2) {
                this.zDWsfFRp = 4;
            } else {
                this.zDWsfFRp = 6;
            }
        }
    }

    public static boolean eLbhX59K(LNd998w lNd998w) {
        LNd998w.MY3jR mY3jR = lNd998w.eszJ2B0a;
        LNd998w.MY3jR mY3jR2 = lNd998w.aXYSYCVY;
        return mY3jR.aXYSYCVY() == 1 && mY3jR.eszJ2B0a(0).eszJ2B0a == 0 && mY3jR2.aXYSYCVY() == 1 && mY3jR2.eszJ2B0a(0).eszJ2B0a == 0;
    }

    public void aXYSYCVY() {
        SFMiYa.RFQ3AA8 rfq3aa8 = new SFMiYa.RFQ3AA8("uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n", "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
        this.zDWsfFRp = rfq3aa8;
        this.ivfTYNl = rfq3aa8.eLbhX59K("uMvpMatrix");
        this.osx7Pl0E = this.zDWsfFRp.eLbhX59K("uTexMatrix");
        this.dUI84 = this.zDWsfFRp.eszJ2B0a("aPosition");
        this.oZ7qYn = this.zDWsfFRp.eszJ2B0a("aTexCoords");
        this.rjljd6i = this.zDWsfFRp.eLbhX59K("uTexture");
    }

    public void eszJ2B0a(int i10, float[] fArr, boolean z10) {
        float[] fArr2;
        MY3jR mY3jR = z10 ? this.eLbhX59K : this.aXYSYCVY;
        if (mY3jR == null) {
            return;
        }
        int i11 = this.eszJ2B0a;
        if (i11 == 1) {
            fArr2 = z10 ? q1ORKN : qLLw0g;
        } else if (i11 == 2) {
            fArr2 = z10 ? uYRSwDm : uTIfLNK0;
        } else {
            fArr2 = zPJpxWz;
        }
        GLES20.glUniformMatrix3fv(this.osx7Pl0E, 1, false, fArr2, 0);
        GLES20.glUniformMatrix4fv(this.ivfTYNl, 1, false, fArr, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i10);
        GLES20.glUniform1i(this.rjljd6i, 0);
        SFMiYa.dUI84();
        GLES20.glVertexAttribPointer(this.dUI84, 3, 5126, false, 12, (Buffer) mY3jR.aXYSYCVY);
        SFMiYa.dUI84();
        GLES20.glVertexAttribPointer(this.oZ7qYn, 2, 5126, false, 8, (Buffer) mY3jR.eLbhX59K);
        SFMiYa.dUI84();
        GLES20.glDrawArrays(mY3jR.zDWsfFRp, 0, mY3jR.eszJ2B0a);
        SFMiYa.dUI84();
    }

    public void zDWsfFRp(LNd998w lNd998w) {
        if (eLbhX59K(lNd998w)) {
            this.eszJ2B0a = lNd998w.eLbhX59K;
            MY3jR mY3jR = new MY3jR(lNd998w.eszJ2B0a.eszJ2B0a(0));
            this.aXYSYCVY = mY3jR;
            if (!lNd998w.zDWsfFRp) {
                mY3jR = new MY3jR(lNd998w.aXYSYCVY.eszJ2B0a(0));
            }
            this.eLbhX59K = mY3jR;
        }
    }
}
