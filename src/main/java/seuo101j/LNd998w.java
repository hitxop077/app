package seuo101j;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import com.paytm.network.utils.CJRNetworkConstants;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nhyo99.IMpOqqn;
import nuw20tz.AfGFIA;
import nuw20tz.BcXKTU;
import p497q7.SFMiYa;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static final IMpOqqn dUI84;
    public static final String eLbhX59K;
    public static final IMpOqqn ivfTYNl;
    public static final float[] oZ7qYn;
    public static final IMpOqqn osx7Pl0E;
    public static final seuo101j.W7Cnq5 q1ORKN;
    public static final FloatBuffer qLLw0g;
    public static final FloatBuffer rjljd6i;
    public static final String zDWsfFRp;
    public static final float[] zPJpxWz;
    public static final int[] eszJ2B0a = {12344};
    public static final int[] aXYSYCVY = {12445, 13632, 12344};

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements IMpOqqn {
        @Override // nhyo99.IMpOqqn
        public String eszJ2B0a(String str, String str2) {
            return String.format(Locale.US, "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : require\nprecision mediump float;\nuniform samplerExternalOES %s;\nuniform float uAlphaScale;\nin vec2 %s;\nout vec4 outColor;\n\nvoid main() {\n  vec4 src = texture(%s, %s);\n  outColor = vec4(src.rgb, src.a * uAlphaScale);\n}", str, str2, str, str2);
        }
    }

    /* JADX INFO: renamed from: seuo101j.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2244LNd998w extends XbU7b {
        public C2244LNd998w() {
            super("uniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n}\n", "precision mediump float;\nuniform float uAlphaScale;\nvoid main() {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, uAlphaScale);\n}\n");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements IMpOqqn {
        @Override // nhyo99.IMpOqqn
        public String eszJ2B0a(String str, String str2) {
            return String.format(Locale.US, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 %s;\nuniform samplerExternalOES %s;\nuniform float uAlphaScale;\nvoid main() {\n    vec4 src = texture2D(%s, %s);\n    gl_FragColor = vec4(src.rgb, src.a * uAlphaScale);\n}\n", str2, str, str, str2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        UNKNOWN,
        DEFAULT,
        YUV
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements IMpOqqn {
        @Override // nhyo99.IMpOqqn
        public String eszJ2B0a(String str, String str2) {
            return String.format(Locale.US, "#version 300 es\n#extension GL_EXT_YUV_target : require\nprecision mediump float;\nuniform __samplerExternal2DY2YEXT %s;\nuniform float uAlphaScale;\nin vec2 %s;\nout vec4 outColor;\n\nvec3 yuvToRgb(vec3 yuv) {\n  const vec3 yuvOffset = vec3(0.0625, 0.5, 0.5);\n  const mat3 yuvToRgbColorMat = mat3(\n    1.1689f, 1.1689f, 1.1689f,\n    0.0000f, -0.1881f, 2.1502f,\n    1.6853f, -0.6530f, 0.0000f\n  );\n  return clamp(yuvToRgbColorMat * (yuv - yuvOffset), 0.0, 1.0);\n}\n\nvoid main() {\n  vec3 srcYuv = texture(%s, %s).xyz;\n  vec3 srcRgb = yuvToRgb(srcYuv);\n  outColor = vec4(srcRgb, uAlphaScale);\n}", str, str2, str, str2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 extends XbU7b {
        public int dUI84;
        public int ivfTYNl;
        public int osx7Pl0E;

        public W7Cnq5(AfGFIA afGFIA, N1vNRFSd n1vNRFSd) {
            this(afGFIA, dUI84(afGFIA, n1vNRFSd));
        }

        public static IMpOqqn dUI84(AfGFIA afGFIA, N1vNRFSd n1vNRFSd) {
            if (!afGFIA.zDWsfFRp()) {
                return LNd998w.ivfTYNl;
            }
            HicDZW.aXYSYCVY(n1vNRFSd != N1vNRFSd.UNKNOWN, "No default sampler shader available for" + n1vNRFSd);
            return n1vNRFSd == N1vNRFSd.YUV ? LNd998w.dUI84 : LNd998w.osx7Pl0E;
        }

        public final void eLbhX59K() {
            eLbhX59K();
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.eszJ2B0a, "sTexture");
            this.ivfTYNl = iGlGetUniformLocation;
            LNd998w.zPJpxWz(iGlGetUniformLocation, "sTexture");
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.eszJ2B0a, "aTextureCoord");
            this.dUI84 = iGlGetAttribLocation;
            LNd998w.zPJpxWz(iGlGetAttribLocation, "aTextureCoord");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.eszJ2B0a, "uTexMatrix");
            this.osx7Pl0E = iGlGetUniformLocation2;
            LNd998w.zPJpxWz(iGlGetUniformLocation2, "uTexMatrix");
        }

        public void oZ7qYn(float[] fArr) {
            GLES20.glUniformMatrix4fv(this.osx7Pl0E, 1, false, fArr, 0);
            LNd998w.dUI84("glUniformMatrix4fv");
        }

        @Override // seuo101j.LNd998w.XbU7b
        public void osx7Pl0E() {
            super.osx7Pl0E();
            GLES20.glUniform1i(this.ivfTYNl, 0);
            GLES20.glEnableVertexAttribArray(this.dUI84);
            LNd998w.dUI84("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.dUI84, 2, 5126, false, 0, (Buffer) LNd998w.qLLw0g);
            LNd998w.dUI84("glVertexAttribPointer");
        }

        public W7Cnq5(AfGFIA afGFIA, IMpOqqn iMpOqqn) {
            super(afGFIA.zDWsfFRp() ? LNd998w.zDWsfFRp : LNd998w.eLbhX59K, LNd998w.bsO5Vo(iMpOqqn));
            this.ivfTYNl = -1;
            this.osx7Pl0E = -1;
            this.dUI84 = -1;
            eLbhX59K();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b {
        public int eszJ2B0a;
        public int aXYSYCVY = -1;
        public int eLbhX59K = -1;
        public int zDWsfFRp = -1;

        /* JADX WARN: Code duplicated, block: B:32:0x0078  */
        /* JADX WARN: Code duplicated, block: B:34:0x007d  */
        /* JADX WARN: Code duplicated, block: B:36:0x0082  */
        public XbU7b(String str, String str2) throws Throwable {
            int iEImdmIyv;
            int iEImdmIyv2;
            int iGlCreateProgram;
            try {
                iEImdmIyv = LNd998w.eImdmIyv(35633, str);
                try {
                    iEImdmIyv2 = LNd998w.eImdmIyv(35632, str2);
                    try {
                        iGlCreateProgram = GLES20.glCreateProgram();
                        try {
                            LNd998w.dUI84("glCreateProgram");
                            GLES20.glAttachShader(iGlCreateProgram, iEImdmIyv);
                            LNd998w.dUI84("glAttachShader");
                            GLES20.glAttachShader(iGlCreateProgram, iEImdmIyv2);
                            LNd998w.dUI84("glAttachShader");
                            GLES20.glLinkProgram(iGlCreateProgram);
                            int[] iArr = new int[1];
                            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                            if (iArr[0] == 1) {
                                this.eszJ2B0a = iGlCreateProgram;
                                eLbhX59K();
                            } else {
                                throw new IllegalStateException("Could not link program: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
                            }
                        } catch (IllegalArgumentException e10) {
                            e = e10;
                            if (iEImdmIyv != -1) {
                                GLES20.glDeleteShader(iEImdmIyv);
                            }
                            if (iEImdmIyv2 != -1) {
                                GLES20.glDeleteShader(iEImdmIyv2);
                            }
                            if (iGlCreateProgram != -1) {
                                GLES20.glDeleteProgram(iGlCreateProgram);
                            }
                            throw e;
                        } catch (IllegalStateException e11) {
                            e = e11;
                            if (iEImdmIyv != -1) {
                                GLES20.glDeleteShader(iEImdmIyv);
                            }
                            if (iEImdmIyv2 != -1) {
                                GLES20.glDeleteShader(iEImdmIyv2);
                            }
                            if (iGlCreateProgram != -1) {
                                GLES20.glDeleteProgram(iGlCreateProgram);
                            }
                            throw e;
                        }
                    } catch (IllegalArgumentException | IllegalStateException e12) {
                        e = e12;
                        iGlCreateProgram = -1;
                    }
                } catch (IllegalArgumentException | IllegalStateException e13) {
                    e = e13;
                    iEImdmIyv2 = -1;
                    iGlCreateProgram = iEImdmIyv2;
                    if (iEImdmIyv != -1) {
                        GLES20.glDeleteShader(iEImdmIyv);
                    }
                    if (iEImdmIyv2 != -1) {
                        GLES20.glDeleteShader(iEImdmIyv2);
                    }
                    if (iGlCreateProgram != -1) {
                        GLES20.glDeleteProgram(iGlCreateProgram);
                    }
                    throw e;
                }
            } catch (IllegalArgumentException | IllegalStateException e14) {
                e = e14;
                iEImdmIyv = -1;
                iEImdmIyv2 = -1;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void eLbhX59K() {
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.eszJ2B0a, "aPosition");
            this.zDWsfFRp = iGlGetAttribLocation;
            LNd998w.zPJpxWz(iGlGetAttribLocation, "aPosition");
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.eszJ2B0a, "uTransMatrix");
            this.aXYSYCVY = iGlGetUniformLocation;
            LNd998w.zPJpxWz(iGlGetUniformLocation, "uTransMatrix");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.eszJ2B0a, "uAlphaScale");
            this.eLbhX59K = iGlGetUniformLocation2;
            LNd998w.zPJpxWz(iGlGetUniformLocation2, "uAlphaScale");
        }

        public void aXYSYCVY() {
            GLES20.glDeleteProgram(this.eszJ2B0a);
        }

        public void ivfTYNl(float[] fArr) {
            GLES20.glUniformMatrix4fv(this.aXYSYCVY, 1, false, fArr, 0);
            LNd998w.dUI84("glUniformMatrix4fv");
        }

        public void osx7Pl0E() {
            GLES20.glUseProgram(this.eszJ2B0a);
            LNd998w.dUI84("glUseProgram");
            GLES20.glEnableVertexAttribArray(this.zDWsfFRp);
            LNd998w.dUI84("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.zDWsfFRp, 2, 5126, false, 0, (Buffer) LNd998w.rjljd6i);
            LNd998w.dUI84("glVertexAttribPointer");
            ivfTYNl(LNd998w.q1ORKN());
            zDWsfFRp(1.0f);
        }

        public void zDWsfFRp(float f10) {
            GLES20.glUniform1f(this.eLbhX59K, f10);
            LNd998w.dUI84("glUniform1f");
        }
    }

    static {
        Locale locale = Locale.US;
        eLbhX59K = String.format(locale, "uniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 %s;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n    %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        zDWsfFRp = String.format(locale, "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nuniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nout vec2 %s;\nvoid main() {\n  gl_Position = uTransMatrix * aPosition;\n  %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        ivfTYNl = new MY3jR();
        osx7Pl0E = new AAnYcst();
        dUI84 = new RFQ3AA8();
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        oZ7qYn = fArr;
        rjljd6i = uTIfLNK0(fArr);
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        zPJpxWz = fArr2;
        qLLw0g = uTIfLNK0(fArr2);
        q1ORKN = seuo101j.W7Cnq5.zDWsfFRp(EGL14.EGL_NO_SURFACE, 0, 0);
    }

    public static String bsO5Vo(IMpOqqn iMpOqqn) {
        try {
            String strEszJ2B0a = iMpOqqn.eszJ2B0a("sTexture", "vTextureCoord");
            if (strEszJ2B0a != null && strEszJ2B0a.contains("vTextureCoord") && strEszJ2B0a.contains("sTexture")) {
                return strEszJ2B0a;
            }
            throw new IllegalArgumentException("Invalid fragment shader");
        } catch (Throwable th2) {
            if (th2 instanceof IllegalArgumentException) {
                throw th2;
            }
            throw new IllegalArgumentException("Unable retrieve fragment shader source", th2);
        }
    }

    public static Size c1pvtY(EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        return new Size(mK94T(eGLDisplay, eGLSurface, 12375), mK94T(eGLDisplay, eGLSurface, 12374));
    }

    public static void dUI84(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        throw new IllegalStateException(str + ": GL error 0x" + Integer.toHexString(iGlGetError));
    }

    public static int eImdmIyv(int i10, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i10);
        dUI84("glCreateShader type=" + i10);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        BcXKTU.q1ORKN("GLUtils", "Could not compile shader: " + str);
        String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
        GLES20.glDeleteShader(iGlCreateShader);
        throw new IllegalStateException("Could not compile shader type " + i10 + SFMiYa.COLON + strGlGetShaderInfoLog);
    }

    public static void ivfTYNl(String str) {
        try {
            osx7Pl0E(str);
        } catch (IllegalStateException e10) {
            BcXKTU.zDWsfFRp("GLUtils", e10.toString(), e10);
        }
    }

    public static void jAM6dcNA(int i10) {
        GLES20.glDeleteFramebuffers(1, new int[]{i10}, 0);
        dUI84("glDeleteFramebuffers");
    }

    public static int mK94T(EGLDisplay eGLDisplay, EGLSurface eGLSurface, int i10) {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i10, iArr, 0);
        return iArr[0];
    }

    public static int mTWLV() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        dUI84("glGenTextures");
        int i10 = iArr[0];
        GLES20.glBindTexture(36197, i10);
        dUI84("glBindTexture " + i10);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        dUI84("glTexParameter");
        return i10;
    }

    public static int n84TFkA9() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        dUI84("glGenTextures");
        return iArr[0];
    }

    public static void oZ7qYn(Thread thread) {
        HicDZW.zPJpxWz(thread == Thread.currentThread(), "Method call must be called on the GL thread.");
    }

    public static void osx7Pl0E(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new IllegalStateException(str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
    }

    public static int oyaOvpOs() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        dUI84("glGenFramebuffers");
        return iArr[0];
    }

    public static float[] q1ORKN() {
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        return fArr;
    }

    public static int[] qLLw0g(String str, AfGFIA afGFIA) {
        int[] iArr = eszJ2B0a;
        if (afGFIA.aXYSYCVY() == 3) {
            if (str.contains("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                return aXYSYCVY;
            }
            BcXKTU.q1ORKN("GLUtils", "Dynamic range uses HLG encoding, but device does not support EGL_EXT_gl_colorspace_bt2020_hlg.Fallback to default colorspace.");
        }
        return iArr;
    }

    public static EGLSurface rJCQt16(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Surface surface, int[] iArr) {
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, iArr, 0);
        osx7Pl0E("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            return eGLSurfaceEglCreateWindowSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    public static void rjljd6i(AtomicBoolean atomicBoolean, boolean z10) {
        HicDZW.zPJpxWz(z10 == atomicBoolean.get(), z10 ? "OpenGlRenderer is not initialized" : "OpenGlRenderer is already initialized");
    }

    public static void rtsRj(int i10) {
        GLES20.glDeleteTextures(1, new int[]{i10}, 0);
        dUI84("glDeleteTextures");
    }

    public static String sMxPLer() {
        Matcher matcher = Pattern.compile("OpenGL ES ([0-9]+)\\.([0-9]+).*").matcher(GLES20.glGetString(7938));
        if (!matcher.find()) {
            return CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        return ((String) HicDZW.dUI84(matcher.group(1))) + "." + ((String) HicDZW.dUI84(matcher.group(2)));
    }

    public static FloatBuffer uTIfLNK0(float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    public static EGLSurface uYRSwDm(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, i10, 12374, i11, 12344}, 0);
        osx7Pl0E("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    public static Map yxejkub(AfGFIA afGFIA, Map map) {
        Object w7Cnq5;
        N1vNRFSd n1vNRFSd;
        HashMap map2 = new HashMap();
        N1vNRFSd[] n1vNRFSdArrValues = N1vNRFSd.values();
        int length = n1vNRFSdArrValues.length;
        for (int i10 = 0; i10 < length; i10++) {
            N1vNRFSd n1vNRFSd2 = n1vNRFSdArrValues[i10];
            IMpOqqn iMpOqqn = (IMpOqqn) map.get(n1vNRFSd2);
            if (iMpOqqn != null) {
                w7Cnq5 = new W7Cnq5(afGFIA, iMpOqqn);
            } else if (n1vNRFSd2 == N1vNRFSd.YUV || n1vNRFSd2 == (n1vNRFSd = N1vNRFSd.DEFAULT)) {
                w7Cnq5 = new W7Cnq5(afGFIA, n1vNRFSd2);
            } else {
                HicDZW.zPJpxWz(n1vNRFSd2 == N1vNRFSd.UNKNOWN, "Unhandled input format: " + n1vNRFSd2);
                if (afGFIA.zDWsfFRp()) {
                    w7Cnq5 = new C2244LNd998w();
                } else {
                    IMpOqqn iMpOqqn2 = (IMpOqqn) map.get(n1vNRFSd);
                    w7Cnq5 = iMpOqqn2 != null ? new W7Cnq5(afGFIA, iMpOqqn2) : new W7Cnq5(afGFIA, n1vNRFSd);
                }
            }
            Objects.toString(n1vNRFSd2);
            w7Cnq5.toString();
            map2.put(n1vNRFSd2, w7Cnq5);
        }
        return map2;
    }

    public static void zPJpxWz(int i10, String str) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalStateException("Unable to locate '" + str + "' in program");
    }
}
