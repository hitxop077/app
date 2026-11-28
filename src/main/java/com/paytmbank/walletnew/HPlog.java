package com.paytmbank.walletnew;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.mapping.IPassbookListener;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HPlog {
    public static final Lazy aXYSYCVY;
    public static final Lazy eLbhX59K;
    public static final IPassbookListener eszJ2B0a;

    static {
        IPassbookListener implListener = PassbookHelper.getImplListener();
        Intrinsics.checkNotNullExpressionValue(implListener, "getImplListener(...)");
        eszJ2B0a = implListener;
        aXYSYCVY = LazyKt.lazy(new Function0() { // from class: com.paytmbank.walletnew.LuK8f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HPlog.eLbhX59K();
            }
        });
        eLbhX59K = LazyKt.lazy(new Function0() { // from class: com.paytmbank.walletnew.IWlpR2H
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HPlog.uTIfLNK0();
            }
        });
    }

    public static final String aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return p497q7.VVpVRy.zDWsfFRp(context.getApplicationContext());
    }

    public static /* synthetic */ void dUI84(View view, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        osx7Pl0E(view, z10);
    }

    public static final SimpleDateFormat eLbhX59K() {
        return new SimpleDateFormat(p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, new Locale(p497q7.BgOcqi.eszJ2B0a()));
    }

    public static final String eszJ2B0a(double d10) {
        try {
            DecimalFormat decimalFormat = new DecimalFormat();
            decimalFormat.applyPattern("##,##,##,##,##,###.##");
            return decimalFormat.format(d10);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void ivfTYNl(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final String mTWLV(double d10) {
        try {
            DecimalFormat decimalFormat = new DecimalFormat();
            if (Double.compare(d10 % ((double) 1), 0) == 0) {
                decimalFormat.applyPattern("##,##,##,##,##,##0.##");
            } else {
                decimalFormat.applyPattern("##,##,##,##,##,##0.00");
            }
            return decimalFormat.format(d10);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void oZ7qYn(ImageView imageView, Object obj, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        dUI84(imageView, false, 1, null);
        if (z10) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), obj, null, 2, null).oZ7qYn(), imageView, null, 2, null);
            return;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context2 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context2), obj, null, 2, null).gGesuy64(i10, 0, z7.RFQ3AA8.MY3jR.ALL), imageView, null, 2, null);
    }

    public static final void osx7Pl0E(View view, boolean z10) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(z10 ? 0 : 8);
    }

    public static final String q1ORKN(double d10) {
        try {
            DecimalFormat decimalFormat = new DecimalFormat();
            decimalFormat.applyPattern("##,##,##,##,##,###.00");
            String str = decimalFormat.format(d10);
            Intrinsics.checkNotNull(str);
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) ".00", false, 2, (Object) null)) {
                return str;
            }
            Intrinsics.checkNotNull(str);
            String strReplace$default = StringsKt.replace$default(str, ".00", "", false, 4, (Object) null);
            return TextUtils.isEmpty(strReplace$default) ? "0" : strReplace$default;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final boolean qLLw0g(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (TextUtils.isDigitsOnly(str)) {
            return true;
        }
        try {
            Double.parseDouble(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static /* synthetic */ void rjljd6i(ImageView imageView, Object obj, boolean z10, int i10, int i11, Object obj2) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        if ((i11 & 4) != 0) {
            i10 = p497q7.Lx1jI.mTWLV(22.0f, imageView.getContext());
        }
        oZ7qYn(imageView, obj, z10, i10);
    }

    public static final SimpleDateFormat uTIfLNK0() {
        return new SimpleDateFormat(p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, new Locale("en"));
    }

    public static final void uYRSwDm(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final boolean yxejkub(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return p497q7.Lx1jI.eGN7m5(context.getApplicationContext());
    }

    public static final void zDWsfFRp(Context context, String msg) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Toast.makeText(context, msg, 0).show();
    }

    public static final boolean zPJpxWz(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        return ((float) bitmap.getWidth()) / ((float) bitmap.getHeight()) <= 1.0f;
    }
}
