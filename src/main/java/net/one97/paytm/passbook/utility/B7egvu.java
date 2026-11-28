package net.one97.paytm.passbook.utility;

import android.R;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.snackbar.Snackbar;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class B7egvu {
    public static final B7egvu eszJ2B0a = new B7egvu();

    public static final void dUI84(Context context, PaytmActivity paytmActivity, Snackbar snackbar, View view, Integer num) {
        eszJ2B0a.eLbhX59K(context, paytmActivity, snackbar, view, num);
    }

    public static final void ivfTYNl(PaytmActivity paytmActivity, int i10) {
        paytmActivity.getWindow().setStatusBarColor(i10);
    }

    public final void eLbhX59K(Context context, PaytmActivity paytmActivity, Snackbar snackbar, View view, Integer num) {
        view.startAnimation(AnimationUtils.loadAnimation(context, net.one97.paytm.passbook.Lx1jI.pass_slide_out_snackbar));
        if (num != null) {
            zDWsfFRp(num.intValue(), paytmActivity, 150L);
        }
        snackbar.eImdmIyv();
    }

    public final void osx7Pl0E(final PaytmActivity activity, String message, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        Handler handler = new Handler();
        final Context applicationContext = net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) (message + " ")).append((CharSequence) " ");
        if (i10 != 0) {
            spannableStringBuilder.setSpan(new ImageSpan(applicationContext, i10), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
        }
        final Snackbar snackbarE13FQ6 = Snackbar.e13FQ6(activity.findViewById(R.id.content), spannableStringBuilder, -2);
        Intrinsics.checkNotNullExpressionValue(snackbarE13FQ6, "make(...)");
        final View viewEgsKh = snackbarE13FQ6.egsKh();
        Intrinsics.checkNotNullExpressionValue(viewEgsKh, "getView(...)");
        View viewFindViewById = viewEgsKh.findViewById(g13xi.W7Cnq5.snackbar_text);
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        if (textView == null) {
            return;
        }
        textView.setTextAlignment(4);
        textView.setTextColor(UvR31Td.dUI84(activity, net.one97.paytm.passbook.Bv3FS.textUniversalStrong));
        ViewGroup.LayoutParams layoutParams = viewEgsKh.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        TypedValue typedValue = new TypedValue();
        int iEszJ2B0a = z10 ? Ac.XbU7b.eszJ2B0a.eszJ2B0a(activity, false) : 0;
        if (activity.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true)) {
            iEszJ2B0a += TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics());
        }
        ViewGroup.LayoutParams layoutParams3 = viewEgsKh.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams3.height = iEszJ2B0a;
        viewEgsKh.setLayoutParams(layoutParams3);
        layoutParams2.gravity = 48;
        layoutParams2.setMargins(0, 0, 0, 0);
        viewEgsKh.setLayoutParams(layoutParams2);
        viewEgsKh.setBackgroundColor(i11);
        final Integer numValueOf = z10 ? null : Integer.valueOf(activity.getWindow().getStatusBarColor());
        viewEgsKh.startAnimation(AnimationUtils.loadAnimation(applicationContext, net.one97.paytm.passbook.Lx1jI.pass_slide_in_snackbar));
        snackbarE13FQ6.kOOHmYh();
        if (!z10) {
            zDWsfFRp(i11, activity, 400L);
        }
        handler.postDelayed(new Runnable() { // from class: net.one97.paytm.passbook.utility.ZnYtB8l
            @Override // java.lang.Runnable
            public final void run() {
                B7egvu.dUI84(applicationContext, activity, snackbarE13FQ6, viewEgsKh, numValueOf);
            }
        }, p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY);
    }

    public final void zDWsfFRp(final int i10, final PaytmActivity paytmActivity, long j10) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.passbook.utility.DrXCNOo9
            @Override // java.lang.Runnable
            public final void run() {
                B7egvu.ivfTYNl(paytmActivity, i10);
            }
        }, j10);
    }
}
