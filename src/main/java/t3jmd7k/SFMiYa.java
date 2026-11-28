package t3jmd7k;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLES20;
import android.opengl.GLU;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SFMiYa {
    public static boolean eszJ2B0a = false;
    public static final int[] aXYSYCVY = {12344};
    public static final int[] eLbhX59K = {12445, 13120, 12344};
    public static final int[] zDWsfFRp = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};
    public static final int[] ivfTYNl = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends RuntimeException {
        public AAnYcst(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final String eszJ2B0a;
        public final float[] zDWsfFRp = new float[16];

        public LNd998w(String str, int i10, int i11) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
        }

        public static LNd998w eszJ2B0a(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35719, iArr, 0);
            int[] iArr2 = new int[1];
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveUniform(i10, i11, i12, new int[1], 0, new int[1], 0, iArr2, 0, bArr, 0);
            String str = new String(bArr, 0, SFMiYa.yxejkub(bArr));
            return new LNd998w(str, SFMiYa.q1ORKN(i10, str), iArr2[0]);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final String eszJ2B0a;

        public MY3jR(String str, int i10, int i11) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = i10;
            this.eLbhX59K = i11;
        }

        public static MY3jR eszJ2B0a(int i10, int i11) {
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(i10, 35722, iArr, 0);
            int i12 = iArr[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveAttrib(i10, i11, i12, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            String str = new String(bArr, 0, SFMiYa.yxejkub(bArr));
            return new MY3jR(str, i11, SFMiYa.qLLw0g(i10, str));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final MY3jR[] aXYSYCVY;
        public final LNd998w[] eLbhX59K;
        public final int eszJ2B0a;
        public final Map ivfTYNl;
        public final Map zDWsfFRp;

        public RFQ3AA8(String str, String str2) {
            int iGlCreateProgram = GLES20.glCreateProgram();
            this.eszJ2B0a = iGlCreateProgram;
            SFMiYa.dUI84();
            SFMiYa.osx7Pl0E(iGlCreateProgram, 35633, str);
            SFMiYa.osx7Pl0E(iGlCreateProgram, 35632, str2);
            GLES20.glLinkProgram(iGlCreateProgram);
            int[] iArr = {0};
            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
            if (iArr[0] != 1) {
                String strValueOf = String.valueOf(GLES20.glGetProgramInfoLog(iGlCreateProgram));
                SFMiYa.mTWLV(strValueOf.length() != 0 ? "Unable to link shader program: \n".concat(strValueOf) : new String("Unable to link shader program: \n"));
            }
            GLES20.glUseProgram(iGlCreateProgram);
            this.zDWsfFRp = new HashMap();
            int[] iArr2 = new int[1];
            GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
            this.aXYSYCVY = new MY3jR[iArr2[0]];
            for (int i10 = 0; i10 < iArr2[0]; i10++) {
                MY3jR mY3jREszJ2B0a = MY3jR.eszJ2B0a(this.eszJ2B0a, i10);
                this.aXYSYCVY[i10] = mY3jREszJ2B0a;
                this.zDWsfFRp.put(mY3jREszJ2B0a.eszJ2B0a, mY3jREszJ2B0a);
            }
            this.ivfTYNl = new HashMap();
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(this.eszJ2B0a, 35718, iArr3, 0);
            this.eLbhX59K = new LNd998w[iArr3[0]];
            for (int i11 = 0; i11 < iArr3[0]; i11++) {
                LNd998w lNd998wEszJ2B0a = LNd998w.eszJ2B0a(this.eszJ2B0a, i11);
                this.eLbhX59K[i11] = lNd998wEszJ2B0a;
                this.ivfTYNl.put(lNd998wEszJ2B0a.eszJ2B0a, lNd998wEszJ2B0a);
            }
            SFMiYa.dUI84();
        }

        public final int aXYSYCVY(String str) {
            return SFMiYa.qLLw0g(this.eszJ2B0a, str);
        }

        public int eLbhX59K(String str) {
            return SFMiYa.q1ORKN(this.eszJ2B0a, str);
        }

        public int eszJ2B0a(String str) {
            int iAXYSYCVY = aXYSYCVY(str);
            GLES20.glEnableVertexAttribArray(iAXYSYCVY);
            SFMiYa.dUI84();
            return iAXYSYCVY;
        }
    }

    public static void dUI84() {
        int i10 = 0;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            String strValueOf = String.valueOf(GLU.gluErrorString(iGlGetError));
            O5Z56VT6.eLbhX59K("GlUtil", strValueOf.length() != 0 ? "glError: ".concat(strValueOf) : new String("glError: "));
            i10 = iGlGetError;
        }
        if (i10 != 0) {
            String strValueOf2 = String.valueOf(GLU.gluErrorString(i10));
            mTWLV(strValueOf2.length() != 0 ? "glError: ".concat(strValueOf2) : new String("glError: "));
        }
    }

    public static void mTWLV(String str) {
        O5Z56VT6.eLbhX59K("GlUtil", str);
        if (eszJ2B0a) {
            throw new AAnYcst(str);
        }
    }

    public static FloatBuffer oZ7qYn(int i10) {
        return ByteBuffer.allocateDirect(i10 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    public static void osx7Pl0E(int i10, int i11, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 1) {
            String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
            StringBuilder sb2 = new StringBuilder(String.valueOf(strGlGetShaderInfoLog).length() + 10 + String.valueOf(str).length());
            sb2.append(strGlGetShaderInfoLog);
            sb2.append(", source: ");
            sb2.append(str);
            mTWLV(sb2.toString());
        }
        GLES20.glAttachShader(i10, iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        dUI84();
    }

    public static int q1ORKN(int i10, String str) {
        return GLES20.glGetUniformLocation(i10, str);
    }

    public static int qLLw0g(int i10, String str) {
        return GLES20.glGetAttribLocation(i10, str);
    }

    public static FloatBuffer rjljd6i(float[] fArr) {
        return (FloatBuffer) oZ7qYn(fArr.length).put(fArr).flip();
    }

    public static boolean uTIfLNK0(Context context) {
        String strEglQueryString;
        int i10 = YcaGN.eszJ2B0a;
        if (i10 < 24) {
            return false;
        }
        if (i10 >= 26 || !("samsung".equals(YcaGN.eLbhX59K) || "XT1650".equals(YcaGN.zDWsfFRp))) {
            return (i10 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content");
        }
        return false;
    }

    public static boolean uYRSwDm() {
        String strEglQueryString;
        return YcaGN.eszJ2B0a >= 17 && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_KHR_surfaceless_context");
    }

    public static int yxejkub(byte[] bArr) {
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if (bArr[i10] == 0) {
                return i10;
            }
        }
        return bArr.length;
    }

    public static int zPJpxWz() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, IntBuffer.wrap(iArr));
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        dUI84();
        return iArr[0];
    }
}
