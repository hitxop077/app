package p497q7;

import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;
import kotlin.Unit;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();

    public final String aXYSYCVY() throws Throwable {
        EGLDisplay eGLDisplayEglGetDisplay;
        EGLContext eGLContextEglCreateContext;
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        EGLConfig eGLConfig;
        EGL10 egl10 = null;
        str = null;
        str = null;
        String str = null;
        try {
            EGL egl = EGLContext.getEGL();
            EGL10 egl11 = egl instanceof EGL10 ? (EGL10) egl : null;
            if (egl11 == null) {
                eszJ2B0a(null, null, null, null);
                return null;
            }
            try {
                eGLDisplayEglGetDisplay = egl11.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
                try {
                    try {
                        if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                            eszJ2B0a(egl11, eGLDisplayEglGetDisplay, null, null);
                            return null;
                        }
                        if (!egl11.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                            eszJ2B0a(egl11, eGLDisplayEglGetDisplay, null, null);
                            return null;
                        }
                        EGLConfig[] eGLConfigArr = {null};
                        try {
                            if (!egl11.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344}, eGLConfigArr, 1, new int[1]) || (eGLConfig = eGLConfigArr[0]) == null) {
                                eszJ2B0a(egl11, eGLDisplayEglGetDisplay, null, null);
                                return null;
                            }
                            try {
                                eGLSurfaceEglCreatePbufferSurface = egl11.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344});
                                if (eGLSurfaceEglCreatePbufferSurface != null) {
                                    try {
                                        try {
                                            if (eGLSurfaceEglCreatePbufferSurface != EGL10.EGL_NO_SURFACE) {
                                                try {
                                                    EGLConfig eGLConfig2 = eGLConfigArr[0];
                                                    EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                                                    eGLContextEglCreateContext = egl11.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig2, eGLContext, new int[]{12440, 2, 12344});
                                                    if (eGLContextEglCreateContext == null || eGLContextEglCreateContext == eGLContext) {
                                                        eszJ2B0a(egl11, eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
                                                        return null;
                                                    }
                                                    try {
                                                        try {
                                                            if (!egl11.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
                                                                eszJ2B0a(egl11, eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
                                                                return null;
                                                            }
                                                            try {
                                                                GL gl2 = eGLContextEglCreateContext.getGL();
                                                                GL10 gl10 = gl2 instanceof GL10 ? (GL10) gl2 : null;
                                                                if (gl10 == null) {
                                                                    eszJ2B0a(egl11, eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
                                                                    return null;
                                                                }
                                                                String strGlGetString = gl10.glGetString(7937);
                                                                if (strGlGetString != null && !StringsKt.isBlank(strGlGetString)) {
                                                                    str = strGlGetString;
                                                                }
                                                            } catch (Exception unused) {
                                                            }
                                                            eszJ2B0a(egl11, eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
                                                            return str;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                        }
                                                    } catch (Exception unused2) {
                                                        eszJ2B0a(egl11, eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
                                                        return null;
                                                    }
                                                } catch (Exception unused3) {
                                                    eszJ2B0a(egl11, eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, null);
                                                    return null;
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            eGLContextEglCreateContext = null;
                                        }
                                    } catch (Exception unused4) {
                                    }
                                }
                                eszJ2B0a(egl11, eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, null);
                                return null;
                            } catch (Exception unused5) {
                                eszJ2B0a(egl11, eGLDisplayEglGetDisplay, null, null);
                                return null;
                            }
                        } catch (Exception unused6) {
                            eszJ2B0a(egl11, eGLDisplayEglGetDisplay, null, null);
                            return null;
                        }
                        egl10 = egl11;
                        eszJ2B0a(egl10, eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext);
                        throw th;
                    } catch (Throwable th4) {
                        th = th4;
                        eGLContextEglCreateContext = null;
                        eGLSurfaceEglCreatePbufferSurface = eGLContextEglCreateContext;
                    }
                } catch (Exception unused7) {
                    eGLSurfaceEglCreatePbufferSurface = null;
                }
                eszJ2B0a(egl11, eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, null);
                return null;
            } catch (Exception unused8) {
                eszJ2B0a(egl11, null, null, null);
                return null;
            } catch (Throwable th5) {
                th = th5;
                eGLDisplayEglGetDisplay = null;
                eGLContextEglCreateContext = null;
            }
        } catch (Exception unused9) {
            eszJ2B0a(null, null, null, null);
            return null;
        } catch (Throwable th6) {
            th = th6;
            eGLDisplayEglGetDisplay = null;
            eGLContextEglCreateContext = null;
            eGLSurfaceEglCreatePbufferSurface = null;
        }
    }

    public final void eszJ2B0a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface, EGLContext eGLContext) {
        if (egl10 != null) {
            try {
                if (eGLDisplay != EGL10.EGL_NO_DISPLAY) {
                    try {
                        EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
                        egl10.eglMakeCurrent(eGLDisplay, eGLSurface2, eGLSurface2, EGL10.EGL_NO_CONTEXT);
                    } catch (Exception unused) {
                    }
                    if (eGLSurface != null) {
                        try {
                            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
                        } catch (Exception unused2) {
                        }
                    }
                    if (eGLContext != null) {
                        try {
                            egl10.eglDestroyContext(eGLDisplay, eGLContext);
                        } catch (Exception unused3) {
                        }
                    }
                    try {
                        egl10.eglTerminate(eGLDisplay);
                    } catch (Exception unused4) {
                        Unit unit = Unit.INSTANCE;
                    }
                }
            } catch (Exception unused5) {
            }
        }
    }
}
