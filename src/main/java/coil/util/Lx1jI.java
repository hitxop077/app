package coil.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import com.paytm.network.utils.RedirectTrail;
import java.io.Closeable;
import java.io.File;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final Bitmap.Config aXYSYCVY;
    public static final Headers eLbhX59K;
    public static final Bitmap.Config[] eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[coil.decode.XbU7b.values().length];
            try {
                iArr[coil.decode.XbU7b.MEMORY_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[coil.decode.XbU7b.MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[coil.decode.XbU7b.DISK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[coil.decode.XbU7b.NETWORK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            try {
                iArr2[ImageView.ScaleType.FIT_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ImageView.ScaleType.FIT_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ImageView.ScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[l2hxr7s.W7Cnq5.values().length];
            try {
                iArr3[l2hxr7s.W7Cnq5.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[l2hxr7s.W7Cnq5.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            eLbhX59K = iArr3;
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        eszJ2B0a = i10 >= 26 ? new Bitmap.Config[]{Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16} : new Bitmap.Config[]{Bitmap.Config.ARGB_8888};
        aXYSYCVY = i10 >= 26 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
        eLbhX59K = new Headers.Builder().build();
    }

    public static final Headers.Builder aXYSYCVY(Headers.Builder builder, String str) {
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, ':', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IllegalArgumentException(("Unexpected header: " + str).toString());
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        String string = StringsKt.trim((CharSequence) strSubstring).toString();
        String strSubstring2 = str.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
        builder.addUnsafeNonAscii(string, strSubstring2);
        return builder;
    }

    public static final azd8af.Gyx10a bsO5Vo(azd8af.Gyx10a gyx10a) {
        return gyx10a == null ? azd8af.Gyx10a.eLbhX59K : gyx10a;
    }

    public static final ResponseBody c1pvtY(Response response) {
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            return responseBodyBody;
        }
        throw new IllegalStateException("response body == null");
    }

    public static final coil.RFQ3AA8 dUI84(coil.intercept.AAnYcst.MY3jR mY3jR) {
        return mY3jR instanceof coil.intercept.RFQ3AA8 ? ((coil.intercept.RFQ3AA8) mY3jR).ivfTYNl() : coil.RFQ3AA8.aXYSYCVY;
    }

    public static final int eImdmIyv(String str, int i10) {
        Long longOrNull = StringsKt.toLongOrNull(str);
        if (longOrNull == null) {
            return i10;
        }
        long jLongValue = longOrNull.longValue();
        if (jLongValue > 2147483647L) {
            return IntCompanionObject.MAX_VALUE;
        }
        if (jLongValue < 0) {
            return 0;
        }
        return (int) jLongValue;
    }

    public static final int eLbhX59K(Context context, double d10) {
        int largeMemoryClass;
        try {
            Object objQ1ORKN = fc6oya3h.RFQ3AA8.q1ORKN(context, ActivityManager.class);
            Intrinsics.checkNotNull(objQ1ORKN);
            ActivityManager activityManager = (ActivityManager) objQ1ORKN;
            largeMemoryClass = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
        } catch (Exception unused) {
            largeMemoryClass = 256;
        }
        double d11 = d10 * ((double) largeMemoryClass);
        double d12 = RedirectTrail.MAX_SERIALIZED_LEN;
        return (int) (d11 * d12 * d12);
    }

    public static final void eszJ2B0a(coil.disk.MY3jR.AAnYcst aAnYcst) {
        try {
            aAnYcst.abort();
        } catch (Exception unused) {
        }
    }

    public static final double ivfTYNl(Context context) {
        try {
            Object objQ1ORKN = fc6oya3h.RFQ3AA8.q1ORKN(context, ActivityManager.class);
            Intrinsics.checkNotNull(objQ1ORKN);
            return ((ActivityManager) objQ1ORKN).isLowRamDevice() ? 0.15d : 0.2d;
        } catch (Exception unused) {
            return 0.2d;
        }
    }

    public static final boolean jAM6dcNA(int i10) {
        return i10 == Integer.MIN_VALUE || i10 == Integer.MAX_VALUE;
    }

    public static final int mK94T(l2hxr7s.RFQ3AA8 rfq3aa8, l2hxr7s.W7Cnq5 w7Cnq5) {
        if (rfq3aa8 instanceof l2hxr7s.RFQ3AA8.MY3jR) {
            return ((l2hxr7s.RFQ3AA8.MY3jR) rfq3aa8).eszJ2B0a;
        }
        int i10 = MY3jR.eLbhX59K[w7Cnq5.ordinal()];
        if (i10 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i10 == 2) {
            return IntCompanionObject.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean mTWLV(Uri uri) {
        return Intrinsics.areEqual(uri.getScheme(), "file") && Intrinsics.areEqual(oZ7qYn(uri), "android_asset");
    }

    public static final azd8af.Bv3FS n84TFkA9(azd8af.Bv3FS bv3FS) {
        return bv3FS == null ? azd8af.Bv3FS.gmzPK : bv3FS;
    }

    public static final String oZ7qYn(Uri uri) {
        return (String) CollectionsKt.firstOrNull((List) uri.getPathSegments());
    }

    public static final Bitmap.Config osx7Pl0E() {
        return aXYSYCVY;
    }

    public static final boolean oyaOvpOs(Drawable drawable) {
        return (drawable instanceof VectorDrawable) || (drawable instanceof j7p73.W7Cnq5);
    }

    public static final File q1ORKN(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            throw new IllegalStateException("cacheDir == null");
        }
        cacheDir.mkdirs();
        return cacheDir;
    }

    public static final int qLLw0g(Configuration configuration) {
        return configuration.uiMode & 48;
    }

    public static final boolean rJCQt16() {
        return Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper());
    }

    public static final int rjljd6i(Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicHeight() : bitmap.getHeight();
    }

    public static final boolean rtsRj(coil.intercept.AAnYcst.MY3jR mY3jR) {
        return (mY3jR instanceof coil.intercept.RFQ3AA8) && ((coil.intercept.RFQ3AA8) mY3jR).osx7Pl0E();
    }

    public static final Headers sMxPLer(Headers headers) {
        return headers == null ? eLbhX59K : headers;
    }

    public static final l2hxr7s.W7Cnq5 uTIfLNK0(ImageView imageView) {
        ImageView.ScaleType scaleType = imageView.getScaleType();
        int i10 = scaleType == null ? -1 : MY3jR.aXYSYCVY[scaleType.ordinal()];
        return (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? l2hxr7s.W7Cnq5.FIT : l2hxr7s.W7Cnq5.FILL;
    }

    public static final Bitmap.Config[] uYRSwDm() {
        return eszJ2B0a;
    }

    public static final int yxejkub(Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicWidth() : bitmap.getWidth();
    }

    public static final void zDWsfFRp(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final String zPJpxWz(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return mimeTypeMap.getMimeTypeFromExtension(StringsKt.substringAfterLast(StringsKt.substringAfterLast$default(StringsKt.substringBeforeLast$default(StringsKt.substringBeforeLast$default(str, '#', (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null), '/', (String) null, 2, (Object) null), '.', ""));
    }
}
