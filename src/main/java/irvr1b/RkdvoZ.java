package irvr1b;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RkdvoZ {
    public static final RectF eszJ2B0a = new RectF(-1.0f, -1.0f, 1.0f, 1.0f);

    public static Matrix aXYSYCVY(Rect rect) {
        return eLbhX59K(new RectF(rect));
    }

    public static int bsO5Vo(int i10) {
        return ((i10 % 360) + 360) % 360;
    }

    public static int dUI84(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        return bsO5Vo((int) Math.round(Math.atan2(fArr[3], fArr[0]) * 57.29577951308232d));
    }

    public static Matrix eLbhX59K(RectF rectF) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(eszJ2B0a, rectF, Matrix.ScaleToFit.FILL);
        return matrix;
    }

    public static float eszJ2B0a(float f10, float f11, float f12, float f13) {
        float f14 = (f10 * f12) + (f11 * f13);
        float f15 = (f10 * f13) - (f11 * f12);
        double dSqrt = Math.sqrt((f10 * f10) + (f11 * f11)) * Math.sqrt((f12 * f12) + (f13 * f13));
        return (float) Math.toDegrees(Math.atan2(((double) f15) / dSqrt, ((double) f14) / dSqrt));
    }

    public static Matrix ivfTYNl(RectF rectF, RectF rectF2, int i10, boolean z10) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(rectF, eszJ2B0a, Matrix.ScaleToFit.FILL);
        matrix.postRotate(i10);
        if (z10) {
            matrix.postScale(-1.0f, 1.0f);
        }
        matrix.postConcat(eLbhX59K(rectF2));
        return matrix;
    }

    public static Rect jAM6dcNA(Size size, int i10, int i11) {
        return new Rect(i10, i11, size.getWidth() + i10, size.getHeight() + i11);
    }

    public static Size mTWLV(Size size, int i10) {
        wodoxfe.HicDZW.aXYSYCVY(i10 % 90 == 0, "Invalid rotation degrees: " + i10);
        return rjljd6i(bsO5Vo(i10)) ? yxejkub(size) : size;
    }

    public static Matrix n84TFkA9(Matrix matrix, Rect rect) {
        Matrix matrix2 = new Matrix(matrix);
        matrix2.postTranslate(-rect.left, -rect.top);
        return matrix2;
    }

    public static boolean oZ7qYn(Rect rect, Size size) {
        return (rect.left == 0 && rect.top == 0 && rect.width() == size.getWidth() && rect.height() == size.getHeight()) ? false : true;
    }

    public static Size osx7Pl0E(Rect rect, int i10) {
        return mTWLV(uTIfLNK0(rect), i10);
    }

    public static RectF oyaOvpOs(Size size, int i10, int i11) {
        return new RectF(i10, i11, i10 + size.getWidth(), i11 + size.getHeight());
    }

    public static boolean q1ORKN(Matrix matrix) {
        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
        matrix.mapVectors(fArr);
        return eszJ2B0a(fArr[0], fArr[1], fArr[2], fArr[3]) > 0.0f;
    }

    public static boolean qLLw0g(Size size, boolean z10, Size size2, boolean z11) {
        float width;
        float width2;
        float width3;
        float f10;
        if (z10) {
            width = size.getWidth() / size.getHeight();
            width2 = width;
        } else {
            width = (size.getWidth() + 1.0f) / (size.getHeight() - 1.0f);
            width2 = (size.getWidth() - 1.0f) / (size.getHeight() + 1.0f);
        }
        if (z11) {
            width3 = size2.getWidth() / size2.getHeight();
            f10 = width3;
        } else {
            float width4 = (size2.getWidth() + 1.0f) / (size2.getHeight() - 1.0f);
            width3 = (size2.getWidth() - 1.0f) / (size2.getHeight() + 1.0f);
            f10 = width4;
        }
        return width >= width3 && f10 >= width2;
    }

    public static Rect rJCQt16(Size size) {
        return jAM6dcNA(size, 0, 0);
    }

    public static boolean rjljd6i(int i10) {
        if (i10 == 90 || i10 == 270) {
            return true;
        }
        if (i10 == 0 || i10 == 180) {
            return false;
        }
        throw new IllegalArgumentException("Invalid rotation degrees: " + i10);
    }

    public static RectF rtsRj(Size size) {
        return oyaOvpOs(size, 0, 0);
    }

    public static Size uTIfLNK0(Rect rect) {
        return new Size(rect.width(), rect.height());
    }

    public static String uYRSwDm(Rect rect) {
        return String.format(Locale.US, "%s(%dx%d)", rect, Integer.valueOf(rect.width()), Integer.valueOf(rect.height()));
    }

    public static Size yxejkub(Size size) {
        return new Size(size.getHeight(), size.getWidth());
    }

    public static Matrix zDWsfFRp(RectF rectF, RectF rectF2, int i10) {
        return ivfTYNl(rectF, rectF2, i10, false);
    }

    public static boolean zPJpxWz(Size size, Size size2) {
        return qLLw0g(size, false, size2, false);
    }
}
