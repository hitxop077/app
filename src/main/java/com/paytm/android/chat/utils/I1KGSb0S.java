package com.paytm.android.chat.utils;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.snackbar.Snackbar;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class I1KGSb0S {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[UjGBKKw.values().length];
            try {
                iArr[UjGBKKw.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UjGBKKw.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UjGBKKw.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static /* synthetic */ Snackbar aXYSYCVY(View view, Context context, String str, UjGBKKw ujGBKKw, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            ujGBKKw = UjGBKKw.INFO;
        }
        UjGBKKw ujGBKKw2 = ujGBKKw;
        if ((i11 & 16) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i11 & 32) != 0) {
            i10 = -1;
        }
        return eszJ2B0a(view, context, str, ujGBKKw2, z11, i10);
    }

    public static final Snackbar eLbhX59K(Activity activity, View view, String message, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(message, "message");
        return eszJ2B0a(view, activity, message, UjGBKKw.ERROR, z10, i10);
    }

    public static final Snackbar eszJ2B0a(View view, Context context, String message, UjGBKKw variant, boolean z10, int i10) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(variant, "variant");
        Snackbar snackbarE13FQ6 = Snackbar.e13FQ6(view, message, i10);
        int i11 = MY3jR.eszJ2B0a[variant.ordinal()];
        if (i11 == 1) {
            numValueOf = Integer.valueOf(com.paytm.android.chat.NUIvmoc.color_FD5154);
        } else if (i11 != 2) {
            numValueOf = i11 != 3 ? null : Integer.valueOf(com.paytm.android.chat.NUIvmoc.color_FF9D00);
        } else {
            numValueOf = Integer.valueOf(com.paytm.android.chat.NUIvmoc.chat_color_21c179);
        }
        View viewFindViewById = snackbarE13FQ6.egsKh().findViewById(g13xi.W7Cnq5.snackbar_text);
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        if (textView != null) {
            textView.setMaxLines(20);
        }
        if (numValueOf != null) {
            snackbarE13FQ6.iQPti(fc6oya3h.RFQ3AA8.eLbhX59K(context, numValueOf.intValue()));
        }
        if (z10) {
            ViewGroup.LayoutParams layoutParams = snackbarE13FQ6.egsKh().getLayoutParams();
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.gravity = 48;
            }
            snackbarE13FQ6.hOK23P5(1);
        }
        Intrinsics.checkNotNullExpressionValue(snackbarE13FQ6, "apply(...)");
        return snackbarE13FQ6;
    }

    public static /* synthetic */ Snackbar zDWsfFRp(Activity activity, View view, String str, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        return eLbhX59K(activity, view, str, z10, i10);
    }
}
