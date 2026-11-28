package U0;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Handler;
import android.view.SurfaceHolder;
import com.google.zxing.VVpVRy;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public final RFQ3AA8 aXYSYCVY;
    public boolean dUI84;
    public Camera eLbhX59K;
    public final Context eszJ2B0a;
    public Rect ivfTYNl;
    public boolean oZ7qYn;
    public Rect osx7Pl0E;
    public final W7Cnq5 q1ORKN;
    public int qLLw0g;
    public int rjljd6i = -1;
    public MY3jR zDWsfFRp;
    public int zPJpxWz;

    public N1vNRFSd(Context context) {
        this.eszJ2B0a = context;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(context);
        this.aXYSYCVY = rfq3aa8;
        this.q1ORKN = new W7Cnq5(rfq3aa8);
    }

    public static int eLbhX59K(int i10, int i11, int i12) {
        int i13 = (i10 * 5) / 8;
        if (i13 < i11) {
            return i11;
        }
        return i13 > i12 ? i12 : i13;
    }

    public static int zDWsfFRp(int i10, int i11, int i12) {
        int i13 = (int) ((((double) i10) * 5.8d) / 8.0d);
        if (i13 < i11) {
            return i11;
        }
        return i13 > i12 ? i12 : i13;
    }

    public synchronized void aXYSYCVY() {
        Camera camera = this.eLbhX59K;
        if (camera != null) {
            camera.release();
            this.eLbhX59K = null;
            this.ivfTYNl = null;
            this.osx7Pl0E = null;
        }
    }

    public Rect dUI84() {
        Point pointELbhX59K = this.aXYSYCVY.eLbhX59K();
        if (pointELbhX59K == null) {
            return null;
        }
        int iZDWsfFRp = zDWsfFRp(pointELbhX59K.x, 240, 1200);
        int iZDWsfFRp2 = zDWsfFRp(pointELbhX59K.y, 240, 675);
        int i10 = (pointELbhX59K.x - iZDWsfFRp) / 2;
        int i11 = (pointELbhX59K.y - iZDWsfFRp2) / 2;
        Rect rect = new Rect(i10, i11, i10 + iZDWsfFRp, iZDWsfFRp + i11);
        rect.toString();
        return rect;
    }

    public VVpVRy eszJ2B0a(byte[] bArr, int i10, int i11) {
        Rect rectOsx7Pl0E = osx7Pl0E();
        if (rectOsx7Pl0E == null) {
            return null;
        }
        return new VVpVRy(bArr, i10, i11, rectOsx7Pl0E.left, rectOsx7Pl0E.top, rectOsx7Pl0E.width(), rectOsx7Pl0E.height(), false);
    }

    public synchronized Rect ivfTYNl() {
        try {
            if (this.ivfTYNl == null) {
                if (this.eLbhX59K == null) {
                    return null;
                }
                Point pointELbhX59K = this.aXYSYCVY.eLbhX59K();
                if (pointELbhX59K == null) {
                    return null;
                }
                int iELbhX59K = eLbhX59K(pointELbhX59K.x, 240, 1200);
                eLbhX59K(pointELbhX59K.y, 240, 675);
                int i10 = (pointELbhX59K.x - iELbhX59K) / 2;
                int i11 = (pointELbhX59K.y - iELbhX59K) / 4;
                this.ivfTYNl = new Rect(i10, i11, i10 + iELbhX59K, iELbhX59K + i11);
                Objects.toString(this.ivfTYNl);
            }
            return this.ivfTYNl;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized boolean oZ7qYn() {
        return this.eLbhX59K != null;
    }

    public synchronized Rect osx7Pl0E() {
        if (this.osx7Pl0E == null) {
            Rect rectIvfTYNl = ivfTYNl();
            if (rectIvfTYNl == null) {
                return null;
            }
            Rect rect = new Rect(rectIvfTYNl);
            Point pointAXYSYCVY = this.aXYSYCVY.aXYSYCVY();
            Point pointELbhX59K = this.aXYSYCVY.eLbhX59K();
            if (pointAXYSYCVY != null && pointELbhX59K != null) {
                int i10 = rect.left;
                int i11 = pointAXYSYCVY.y;
                int i12 = pointELbhX59K.x;
                rect.left = (i10 * i11) / i12;
                rect.right = (rect.right * i11) / i12;
                int i13 = rect.top;
                int i14 = pointAXYSYCVY.x;
                int i15 = pointELbhX59K.y;
                int i16 = (i13 * (i14 + i13)) / i15;
                rect.top = i16;
                rect.bottom = (rect.bottom * (i14 + i16)) / i15;
                this.osx7Pl0E = rect;
            }
            return null;
        }
        return this.osx7Pl0E;
    }

    public synchronized void q1ORKN(int i10, int i11) {
        try {
            if (this.dUI84) {
                Point pointELbhX59K = this.aXYSYCVY.eLbhX59K();
                int i12 = pointELbhX59K.x;
                if (i10 > i12) {
                    i10 = i12;
                }
                int i13 = pointELbhX59K.y;
                if (i11 > i13) {
                    i11 = i13;
                }
                int i14 = (i12 - i10) / 2;
                int i15 = (i13 - i11) / 2;
                this.ivfTYNl = new Rect(i14, i15, i10 + i14, i11 + i15);
                Objects.toString(this.ivfTYNl);
                this.osx7Pl0E = null;
            } else {
                this.zPJpxWz = i10;
                this.qLLw0g = i11;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void qLLw0g(int i10) {
        this.rjljd6i = i10;
    }

    public synchronized void rjljd6i(SurfaceHolder surfaceHolder) {
        int i10;
        try {
            Camera cameraEszJ2B0a = this.eLbhX59K;
            if (cameraEszJ2B0a == null) {
                cameraEszJ2B0a = V0.MY3jR.eszJ2B0a(this.rjljd6i);
                if (cameraEszJ2B0a == null) {
                    throw new IOException();
                }
                this.eLbhX59K = cameraEszJ2B0a;
            }
            cameraEszJ2B0a.setPreviewDisplay(surfaceHolder);
            if (!this.dUI84) {
                this.dUI84 = true;
                this.aXYSYCVY.ivfTYNl(cameraEszJ2B0a);
                int i11 = this.zPJpxWz;
                if (i11 > 0 && (i10 = this.qLLw0g) > 0) {
                    q1ORKN(i11, i10);
                    this.zPJpxWz = 0;
                    this.qLLw0g = 0;
                }
            }
            Camera.Parameters parameters = cameraEszJ2B0a.getParameters();
            String strFlatten = parameters == null ? null : parameters.flatten();
            try {
                this.aXYSYCVY.dUI84(cameraEszJ2B0a, false);
            } catch (RuntimeException unused) {
                if (strFlatten != null) {
                    Camera.Parameters parameters2 = cameraEszJ2B0a.getParameters();
                    parameters2.unflatten(strFlatten);
                    try {
                        cameraEszJ2B0a.setParameters(parameters2);
                        this.aXYSYCVY.dUI84(cameraEszJ2B0a, true);
                    } catch (RuntimeException unused2) {
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void uTIfLNK0(boolean z10) {
        try {
            if (z10 != this.aXYSYCVY.zDWsfFRp(this.eLbhX59K) && this.eLbhX59K != null) {
                MY3jR mY3jR = this.zDWsfFRp;
                if (mY3jR != null) {
                    mY3jR.zDWsfFRp();
                }
                this.aXYSYCVY.oZ7qYn(this.eLbhX59K, z10);
                MY3jR mY3jR2 = this.zDWsfFRp;
                if (mY3jR2 != null) {
                    mY3jR2.eLbhX59K();
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void uYRSwDm() {
        Camera camera = this.eLbhX59K;
        if (camera != null && !this.oZ7qYn) {
            camera.startPreview();
            this.oZ7qYn = true;
            this.zDWsfFRp = new MY3jR(this.eszJ2B0a, this.eLbhX59K);
        }
    }

    public synchronized void yxejkub() {
        try {
            MY3jR mY3jR = this.zDWsfFRp;
            if (mY3jR != null) {
                mY3jR.zDWsfFRp();
                this.zDWsfFRp = null;
            }
            Camera camera = this.eLbhX59K;
            if (camera != null && this.oZ7qYn) {
                camera.stopPreview();
                this.q1ORKN.eszJ2B0a(null, 0);
                this.oZ7qYn = false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void zPJpxWz(Handler handler, int i10) {
        Camera camera = this.eLbhX59K;
        if (camera != null && this.oZ7qYn) {
            this.q1ORKN.eszJ2B0a(handler, i10);
            camera.setOneShotPreviewCallback(this.q1ORKN);
        }
    }
}
