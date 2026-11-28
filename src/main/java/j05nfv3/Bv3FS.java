package j05nfv3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import f3xyot.JmXmcSi;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Bv3FS {
    public static final ThreadLocal eszJ2B0a = new MY3jR();
    public static final ThreadLocal aXYSYCVY = new AAnYcst();
    public static final ThreadLocal eLbhX59K = new RFQ3AA8();
    public static final ThreadLocal zDWsfFRp = new LNd998w();
    public static final float ivfTYNl = (float) (Math.sqrt(2.0d) / 2.0d);

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    public static void aXYSYCVY(Path path, JmXmcSi jmXmcSi) {
        if (jmXmcSi == null || jmXmcSi.qLLw0g()) {
            return;
        }
        eszJ2B0a(path, ((bdf11f7.LNd998w) jmXmcSi.rjljd6i()).rJCQt16() / 100.0f, ((bdf11f7.LNd998w) jmXmcSi.eLbhX59K()).rJCQt16() / 100.0f, ((bdf11f7.LNd998w) jmXmcSi.zDWsfFRp()).rJCQt16() / 360.0f);
    }

    public static float dUI84(Matrix matrix) {
        float[] fArr = (float[]) zDWsfFRp.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f10 = ivfTYNl;
        fArr[2] = f10;
        fArr[3] = f10;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    public static void eLbhX59K(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static void eszJ2B0a(Path path, float f10, float f11, float f12) {
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("applyTrimPathIfNeeded");
        }
        PathMeasure pathMeasure = (PathMeasure) eszJ2B0a.get();
        Path path2 = (Path) aXYSYCVY.get();
        Path path3 = (Path) eLbhX59K.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f10 == 1.0f && f11 == 0.0f) {
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (length < 1.0f || Math.abs((f11 - f10) - 1.0f) < 0.01d) {
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        float f13 = f10 * length;
        float f14 = f11 * length;
        float f15 = f12 * length;
        float fMin = Math.min(f13, f14) + f15;
        float fMax = Math.max(f13, f14) + f15;
        if (fMin >= length && fMax >= length) {
            fMin = Lx1jI.osx7Pl0E(fMin, length);
            fMax = Lx1jI.osx7Pl0E(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = Lx1jI.osx7Pl0E(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = Lx1jI.osx7Pl0E(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
                com.airbnb.lottie.N1vNRFSd.eLbhX59K("applyTrimPathIfNeeded");
                return;
            }
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("applyTrimPathIfNeeded");
        }
    }

    public static float ivfTYNl() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static boolean oZ7qYn(Matrix matrix) {
        float[] fArr = (float[]) zDWsfFRp.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    public static float osx7Pl0E(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static int q1ORKN(int i10, int i11) {
        return (int) ((((i10 / 255.0f) * i11) / 255.0f) * 255.0f);
    }

    public static boolean qLLw0g(Throwable th2) {
        return (th2 instanceof SocketException) || (th2 instanceof ClosedChannelException) || (th2 instanceof InterruptedIOException) || (th2 instanceof ProtocolException) || (th2 instanceof SSLException) || (th2 instanceof UnknownHostException) || (th2 instanceof UnknownServiceException);
    }

    public static int rjljd6i(float f10, float f11, float f12, float f13) {
        int i10 = f10 != 0.0f ? (int) (527 * f10) : 17;
        if (f11 != 0.0f) {
            i10 = (int) (i10 * 31 * f11);
        }
        if (f12 != 0.0f) {
            i10 = (int) (i10 * 31 * f12);
        }
        return f13 != 0.0f ? (int) (i10 * 31 * f13) : i10;
    }

    public static Bitmap uTIfLNK0(Bitmap bitmap, int i10, int i11) {
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    public static void uYRSwDm(Canvas canvas, RectF rectF, Paint paint) {
        yxejkub(canvas, rectF, paint, 31);
    }

    public static void yxejkub(Canvas canvas, RectF rectF, Paint paint, int i10) {
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.aXYSYCVY("Utils#saveLayer");
        }
        canvas.saveLayer(rectF, paint);
        if (com.airbnb.lottie.N1vNRFSd.oZ7qYn()) {
            com.airbnb.lottie.N1vNRFSd.eLbhX59K("Utils#saveLayer");
        }
    }

    public static Path zDWsfFRp(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
            return path;
        }
        float f10 = pointF.x + pointF3.x;
        float f11 = pointF.y + pointF3.y;
        float f12 = pointF2.x;
        float f13 = f12 + pointF4.x;
        float f14 = pointF2.y;
        path.cubicTo(f10, f11, f13, f14 + pointF4.y, f12, f14);
        return path;
    }

    public static boolean zPJpxWz(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i10 < i13) {
            return false;
        }
        if (i10 > i13) {
            return true;
        }
        if (i11 < i14) {
            return false;
        }
        return i11 > i14 || i12 >= i15;
    }
}
