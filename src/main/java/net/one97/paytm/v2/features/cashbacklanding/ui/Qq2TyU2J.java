package net.one97.paytm.v2.features.cashbacklanding.ui;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Qq2TyU2J {
    public static final Qq2TyU2J eszJ2B0a = new Qq2TyU2J();

    public static /* synthetic */ void dUI84(Qq2TyU2J qq2TyU2J, View view, TextView textView, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = qq2TyU2J.oZ7qYn();
        }
        qq2TyU2J.osx7Pl0E(view, textView, z10);
    }

    public static /* synthetic */ void ivfTYNl(Qq2TyU2J qq2TyU2J, View view, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = qq2TyU2J.oZ7qYn();
        }
        qq2TyU2J.zDWsfFRp(view, z10);
    }

    public final void eLbhX59K(TextView footer, int i10) {
        Intrinsics.checkNotNullParameter(footer, "footer");
        CharSequence text = footer.getText();
        if (text == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        Object[] spans = spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ForegroundColorSpan.class);
        Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
        for (Object obj : spans) {
            ForegroundColorSpan foregroundColorSpan = (ForegroundColorSpan) obj;
            if (!eszJ2B0a.qLLw0g(foregroundColorSpan.getForegroundColor())) {
                int spanStart = spannableStringBuilder.getSpanStart(foregroundColorSpan);
                int spanEnd = spannableStringBuilder.getSpanEnd(foregroundColorSpan);
                int spanFlags = spannableStringBuilder.getSpanFlags(foregroundColorSpan);
                spannableStringBuilder.removeSpan(foregroundColorSpan);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(i10), spanStart, spanEnd, spanFlags);
                }
            }
        }
        footer.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        footer.setTextColor(i10);
    }

    public final void eszJ2B0a(View root, View innerCard, TextView title, TextView description, TextView footer, LottieAnimationView lottieAnimationView, boolean z10) {
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(innerCard, "innerCard");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(footer, "footer");
        if (z10) {
            int iRjljd6i = rjljd6i(root, Mp.RFQ3AA8.surface2, Mp.LNd998w.color_1d252d);
            int i10 = Mp.RFQ3AA8.textNeutralStrong;
            int i11 = Mp.LNd998w.white;
            int iRjljd6i2 = rjljd6i(root, i10, i11);
            int iRjljd6i3 = rjljd6i(root, Mp.RFQ3AA8.borderNeutralWeak, i11);
            int iRjljd6i4 = rjljd6i(root, Mp.RFQ3AA8.iconNeutralStrong, i11);
            float f10 = root.getResources().getDisplayMetrics().density;
            float f11 = 12.0f * f10;
            int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (1.0f * f10), 1);
            root.setBackground(zPJpxWz(iRjljd6i, iRjljd6i3, f11, iCoerceAtLeast));
            innerCard.setBackground(zPJpxWz(iRjljd6i, iRjljd6i3, f11, iCoerceAtLeast));
            description.setTextColor(iRjljd6i2);
            eLbhX59K(footer, iRjljd6i2);
            Drawable[] compoundDrawablesRelative = footer.getCompoundDrawablesRelative();
            Intrinsics.checkNotNullExpressionValue(compoundDrawablesRelative, "getCompoundDrawablesRelative(...)");
            for (Drawable drawable : compoundDrawablesRelative) {
                if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
                    kvnq9ju.MY3jR.uYRSwDm(drawableMutate, iRjljd6i4);
                }
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.setBackground(zPJpxWz(iRjljd6i, fc6oya3h.RFQ3AA8.eLbhX59K(root.getContext(), Mp.LNd998w.color_00B8F5), f10 * 24.0f, iCoerceAtLeast));
            }
            title.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(root.getContext(), Mp.LNd998w.color_21C179));
        }
    }

    public final boolean oZ7qYn() {
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                return hicDZWELbhX59K.isDarkModeEnabled();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void osx7Pl0E(View layout, TextView textView, boolean z10) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (z10) {
            int iRjljd6i = rjljd6i(layout, Mp.RFQ3AA8.surface4, Mp.LNd998w.color_101010);
            int iRjljd6i2 = rjljd6i(layout, Mp.RFQ3AA8.textNeutralStrong, Mp.LNd998w.white);
            layout.setBackgroundColor(iRjljd6i);
            if (textView != null) {
                textView.setTextColor(iRjljd6i2);
            }
        }
    }

    public final boolean qLLw0g(int i10) {
        int iRed = Color.red(i10);
        int iGreen = Color.green(i10);
        int iBlue = Color.blue(i10);
        int iMax = Math.max(iRed, Math.max(iGreen, iBlue));
        return (iMax == 0 ? 0.0f : ((float) (iMax - Math.min(iRed, Math.min(iGreen, iBlue)))) / ((float) iMax)) > 0.4f && ((((float) iRed) * 0.299f) + (((float) iGreen) * 0.587f)) + (((float) iBlue) * 0.114f) > 80.0f;
    }

    public final int rjljd6i(View view, int i10, int i11) {
        try {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(view.getContext(), Kc.Lx1jI.Theme_Paytm_Dark_Translucent_v3);
            TypedValue typedValue = new TypedValue();
            if (!contextThemeWrapper.getTheme().resolveAttribute(i10, typedValue, true)) {
                return fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), i11);
            }
            int i12 = typedValue.resourceId;
            return i12 != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(contextThemeWrapper, i12) : typedValue.data;
        } catch (Exception unused) {
            return fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), i11);
        }
    }

    public final void zDWsfFRp(View headerLayout, boolean z10) {
        Intrinsics.checkNotNullParameter(headerLayout, "headerLayout");
        if (z10) {
            int iRjljd6i = rjljd6i(headerLayout, Mp.RFQ3AA8.surface4, Mp.LNd998w.color_101010);
            int iRjljd6i2 = rjljd6i(headerLayout, Mp.RFQ3AA8.textNeutralStrong, Mp.LNd998w.white);
            View viewFindViewById = headerLayout.findViewById(Mp.W7Cnq5.background);
            if (viewFindViewById != null) {
                float f10 = headerLayout.getResources().getDisplayMetrics().density * 8.0f;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(f10);
                gradientDrawable.setColor(iRjljd6i);
                viewFindViewById.setBackground(gradientDrawable);
            }
            TextView textView = (TextView) headerLayout.findViewById(Mp.W7Cnq5.title);
            if (textView != null) {
                textView.setTextColor(iRjljd6i2);
            }
            TextView textView2 = (TextView) headerLayout.findViewById(Mp.W7Cnq5.viewAll);
            if (textView2 != null) {
                textView2.setTextColor(iRjljd6i2);
            }
        }
    }

    public final GradientDrawable zPJpxWz(int i10, int i11, float f10, int i12) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(f10);
        gradientDrawable.setColor(i10);
        gradientDrawable.setStroke(i12, i11);
        return gradientDrawable;
    }
}
