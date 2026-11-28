package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FsJiNjAN {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Paint.Style.values().length];
            try {
                iArr[Paint.Style.STROKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[Paint.Cap.values().length];
            try {
                iArr2[Paint.Cap.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Paint.Cap.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Paint.Cap.SQUARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[Paint.Join.values().length];
            try {
                iArr3[Paint.Join.MITER.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[Paint.Join.BEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Paint.Join.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            eLbhX59K = iArr3;
        }
    }

    public static final PEHS84h aXYSYCVY(Paint paint) {
        return new BgOcqi(paint);
    }

    public static final void bsO5Vo(Paint paint, int i10) {
        paint.setStyle(Jgaqro.zDWsfFRp(i10, Jgaqro.eszJ2B0a.aXYSYCVY()) ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public static final int dUI84(Paint paint) {
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i10 = strokeJoin == null ? -1 : MY3jR.eLbhX59K[strokeJoin.ordinal()];
        if (i10 == 1) {
            return ZCSXESq.eszJ2B0a.aXYSYCVY();
        }
        if (i10 != 2) {
            return i10 != 3 ? ZCSXESq.eszJ2B0a.aXYSYCVY() : ZCSXESq.eszJ2B0a.eLbhX59K();
        }
        return ZCSXESq.eszJ2B0a.eszJ2B0a();
    }

    public static final float eLbhX59K(Paint paint) {
        return paint.getAlpha() / 255.0f;
    }

    public static final PEHS84h eszJ2B0a() {
        return new BgOcqi();
    }

    public static final int ivfTYNl(Paint paint) {
        return !paint.isFilterBitmap() ? JyjRhy.eszJ2B0a.aXYSYCVY() : JyjRhy.eszJ2B0a.eszJ2B0a();
    }

    public static final void jAM6dcNA(Paint paint, int i10) {
        Paint.Cap cap;
        DVb0tc.MY3jR mY3jR = DVb0tc.eszJ2B0a;
        if (DVb0tc.ivfTYNl(i10, mY3jR.eLbhX59K())) {
            cap = Paint.Cap.SQUARE;
        } else if (DVb0tc.ivfTYNl(i10, mY3jR.aXYSYCVY())) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = DVb0tc.ivfTYNl(i10, mY3jR.eszJ2B0a()) ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    public static final void mTWLV(Paint paint, C0PPI c0ppi) {
        ECK8f eCK8f = (ECK8f) c0ppi;
        paint.setPathEffect(eCK8f != null ? eCK8f.eszJ2B0a() : null);
    }

    public static final void n84TFkA9(Paint paint, float f10) {
        paint.setStrokeWidth(f10);
    }

    public static final float oZ7qYn(Paint paint) {
        return paint.getStrokeMiter();
    }

    public static final int osx7Pl0E(Paint paint) {
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i10 = strokeCap == null ? -1 : MY3jR.aXYSYCVY[strokeCap.ordinal()];
        if (i10 == 1) {
            return DVb0tc.eszJ2B0a.eszJ2B0a();
        }
        if (i10 != 2) {
            return i10 != 3 ? DVb0tc.eszJ2B0a.eszJ2B0a() : DVb0tc.eszJ2B0a.eLbhX59K();
        }
        return DVb0tc.eszJ2B0a.aXYSYCVY();
    }

    public static final void oyaOvpOs(Paint paint, float f10) {
        paint.setStrokeMiter(f10);
    }

    public static final void q1ORKN(Paint paint, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            Ln4GY.eszJ2B0a.eszJ2B0a(paint, i10);
        } else {
            paint.setXfermode(new PorterDuffXfermode(ZKBAd.eLbhX59K(i10)));
        }
    }

    public static final void qLLw0g(Paint paint, float f10) {
        paint.setAlpha((int) Math.rint(f10 * 255.0f));
    }

    public static final void rJCQt16(Paint paint, Shader shader) {
        paint.setShader(shader);
    }

    public static final float rjljd6i(Paint paint) {
        return paint.getStrokeWidth();
    }

    public static final void rtsRj(Paint paint, int i10) {
        Paint.Join join;
        ZCSXESq.MY3jR mY3jR = ZCSXESq.eszJ2B0a;
        if (ZCSXESq.ivfTYNl(i10, mY3jR.aXYSYCVY())) {
            join = Paint.Join.MITER;
        } else if (ZCSXESq.ivfTYNl(i10, mY3jR.eszJ2B0a())) {
            join = Paint.Join.BEVEL;
        } else {
            join = ZCSXESq.ivfTYNl(i10, mY3jR.eLbhX59K()) ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    public static final void uTIfLNK0(Paint paint, long j10) {
        paint.setColor(IvVqPzQ.qLLw0g(j10));
    }

    public static final void uYRSwDm(Paint paint, CpUzy cpUzy) {
        paint.setColorFilter(cpUzy != null ? AfGFIA.aXYSYCVY(cpUzy) : null);
    }

    public static final void yxejkub(Paint paint, int i10) {
        paint.setFilterBitmap(!JyjRhy.zDWsfFRp(i10, JyjRhy.eszJ2B0a.aXYSYCVY()));
    }

    public static final long zDWsfFRp(Paint paint) {
        return IvVqPzQ.aXYSYCVY(paint.getColor());
    }

    public static final Paint zPJpxWz() {
        return new Paint(7);
    }
}
