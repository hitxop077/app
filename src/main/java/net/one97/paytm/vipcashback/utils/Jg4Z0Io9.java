package net.one97.paytm.vipcashback.utils;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.vipcashback.view.CustomScratchableRelativeLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class Jg4Z0Io9 {
    public static final Jg4Z0Io9 eszJ2B0a = new Jg4Z0Io9();
    public static boolean aXYSYCVY = true;
    public static final int eLbhX59K = 8;

    public final float aXYSYCVY(float f10) {
        return TypedValue.applyDimension(1, f10, eLbhX59K());
    }

    public final void bsO5Vo(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (aXYSYCVY) {
            eszJ2B0a.rJCQt16(view);
        }
    }

    public final void c1pvtY(ConstraintLayout constraintLayout) {
        View viewFindViewById = constraintLayout.findViewById(Mp.W7Cnq5.cashback_won_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = constraintLayout.findViewById(Mp.W7Cnq5.cashback_points_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById2;
        View viewFindViewById3 = constraintLayout.findViewById(Mp.W7Cnq5.cashback_voucher_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ImageView imageView3 = (ImageView) viewFindViewById3;
        View viewFindViewById4 = constraintLayout.findViewById(Mp.W7Cnq5.cashback_won);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = constraintLayout.findViewById(Mp.W7Cnq5.cashback_points);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        View viewFindViewById6 = constraintLayout.findViewById(Mp.W7Cnq5.cashback_vouchers);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        View viewFindViewById7 = constraintLayout.findViewById(Mp.W7Cnq5.cashback_won_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById7;
        View viewFindViewById8 = constraintLayout.findViewById(Mp.W7Cnq5.cashback_points_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById8;
        View viewFindViewById9 = constraintLayout.findViewById(Mp.W7Cnq5.cashback_voucher_count);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById9;
        View viewFindViewById10 = constraintLayout.findViewById(Mp.W7Cnq5.cashback_won_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById10;
        View viewFindViewById11 = constraintLayout.findViewById(Mp.W7Cnq5.cashback_points_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById11;
        View viewFindViewById12 = constraintLayout.findViewById(Mp.W7Cnq5.cashback_voucher_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById12;
        View viewFindViewById13 = constraintLayout.findViewById(Mp.W7Cnq5.cashback_points_redeem_now);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        TextView textView7 = (TextView) viewFindViewById13;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams != null) {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = eszJ2B0a.zDWsfFRp(20.0f);
        }
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        if (layoutParams2 != null) {
        }
        ViewGroup.LayoutParams layoutParams3 = imageView2.getLayoutParams();
        if (layoutParams3 != null) {
        }
        ViewGroup.LayoutParams layoutParams4 = imageView3.getLayoutParams();
        if (layoutParams4 != null) {
        }
        ViewGroup.LayoutParams layoutParams5 = viewFindViewById4.getLayoutParams();
        if (layoutParams5 != null) {
            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
            Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
            layoutParams6.setMarginStart(jg4Z0Io9.zPJpxWz(16.0f));
            ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = jg4Z0Io9.zDWsfFRp(40.0f);
        }
        ViewGroup.LayoutParams layoutParams7 = viewFindViewById5.getLayoutParams();
        if (layoutParams7 != null) {
            ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7;
            Jg4Z0Io9 jg4Z0Io10 = eszJ2B0a;
            layoutParams8.setMarginStart(jg4Z0Io10.zPJpxWz(10.0f));
            ((ViewGroup.MarginLayoutParams) layoutParams8).topMargin = jg4Z0Io10.zDWsfFRp(40.0f);
        }
        ViewGroup.LayoutParams layoutParams9 = viewFindViewById6.getLayoutParams();
        if (layoutParams9 != null) {
            ConstraintLayout.LayoutParams layoutParams10 = (ConstraintLayout.LayoutParams) layoutParams9;
            Jg4Z0Io9 jg4Z0Io11 = eszJ2B0a;
            layoutParams10.setMarginStart(jg4Z0Io11.zPJpxWz(10.0f));
            ((ViewGroup.MarginLayoutParams) layoutParams10).topMargin = jg4Z0Io11.zDWsfFRp(40.0f);
            layoutParams10.setMarginEnd(jg4Z0Io11.zPJpxWz(16.0f));
        }
        ViewGroup.LayoutParams layoutParams11 = textView.getLayoutParams();
        if (layoutParams11 != null) {
            Jg4Z0Io9 jg4Z0Io12 = eszJ2B0a;
            int iZPJpxWz = jg4Z0Io12.zPJpxWz(5.0f);
            ((ConstraintLayout.LayoutParams) layoutParams11).setMargins(iZPJpxWz, jg4Z0Io12.zDWsfFRp(10.0f), iZPJpxWz, 0);
        }
        ViewGroup.LayoutParams layoutParams12 = textView2.getLayoutParams();
        if (layoutParams12 != null) {
            Jg4Z0Io9 jg4Z0Io13 = eszJ2B0a;
            int iZPJpxWz2 = jg4Z0Io13.zPJpxWz(5.0f);
            ((ConstraintLayout.LayoutParams) layoutParams12).setMargins(iZPJpxWz2, jg4Z0Io13.zDWsfFRp(10.0f), iZPJpxWz2, 0);
        }
        ViewGroup.LayoutParams layoutParams13 = textView3.getLayoutParams();
        if (layoutParams13 != null) {
            Jg4Z0Io9 jg4Z0Io14 = eszJ2B0a;
            int iZPJpxWz3 = jg4Z0Io14.zPJpxWz(5.0f);
            ((ConstraintLayout.LayoutParams) layoutParams13).setMargins(iZPJpxWz3, jg4Z0Io14.zDWsfFRp(10.0f), iZPJpxWz3, 0);
        }
        ViewGroup.LayoutParams layoutParams14 = textView4.getLayoutParams();
        if (layoutParams14 != null) {
            Jg4Z0Io9 jg4Z0Io15 = eszJ2B0a;
            int iZPJpxWz4 = jg4Z0Io15.zPJpxWz(5.0f);
            int iZDWsfFRp = jg4Z0Io15.zDWsfFRp(5.0f);
            ((ConstraintLayout.LayoutParams) layoutParams14).setMargins(iZPJpxWz4, iZDWsfFRp, iZPJpxWz4, iZDWsfFRp);
            float fEImdmIyv = jg4Z0Io15.eImdmIyv(jg4Z0Io15.zDWsfFRp(15.0f));
            float f10 = 0;
            if (fxz8mb.GU39Hcg.zPJpxWz(fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv), fxz8mb.GU39Hcg.qLLw0g(f10)) >= 0) {
                androidx.compose.foundation.layout.Db8eU7XV.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv));
            }
        }
        ViewGroup.LayoutParams layoutParams15 = textView5.getLayoutParams();
        if (layoutParams15 != null) {
            Jg4Z0Io9 jg4Z0Io16 = eszJ2B0a;
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams15)).topMargin = jg4Z0Io16.zDWsfFRp(5.0f);
            float fEImdmIyv2 = jg4Z0Io16.eImdmIyv(jg4Z0Io16.zDWsfFRp(15.0f));
            float f11 = 0;
            if (fxz8mb.GU39Hcg.zPJpxWz(fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv2), fxz8mb.GU39Hcg.qLLw0g(f11)) >= 0) {
                androidx.compose.foundation.layout.Db8eU7XV.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv2));
            }
        }
        ViewGroup.LayoutParams layoutParams16 = textView6.getLayoutParams();
        if (layoutParams16 != null) {
            ConstraintLayout.LayoutParams layoutParams17 = (ConstraintLayout.LayoutParams) layoutParams16;
            Jg4Z0Io9 jg4Z0Io17 = eszJ2B0a;
            ((ViewGroup.MarginLayoutParams) layoutParams17).topMargin = jg4Z0Io17.zDWsfFRp(5.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams17).bottomMargin = jg4Z0Io17.zDWsfFRp(15.0f);
            float fEImdmIyv3 = jg4Z0Io17.eImdmIyv(jg4Z0Io17.zDWsfFRp(15.0f));
            float f12 = 0;
            if (fxz8mb.GU39Hcg.zPJpxWz(fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv3), fxz8mb.GU39Hcg.qLLw0g(f12)) >= 0) {
                androidx.compose.foundation.layout.Db8eU7XV.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv3));
            }
        }
        ViewGroup.LayoutParams layoutParams18 = textView7.getLayoutParams();
        if (layoutParams18 != null) {
            Jg4Z0Io9 jg4Z0Io18 = eszJ2B0a;
            float fEImdmIyv4 = jg4Z0Io18.eImdmIyv(jg4Z0Io18.zDWsfFRp(5.0f));
            float fEImdmIyv5 = jg4Z0Io18.eImdmIyv(jg4Z0Io18.zPJpxWz(5.0f));
            androidx.compose.foundation.layout.Db8eU7XV.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv5), fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv4), fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv5), fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv4));
        }
        mK94T(textView7, 10.0f);
        mK94T(textView, 14.0f);
        mK94T(textView2, 14.0f);
        mK94T(textView3, 14.0f);
        mK94T(textView4, 10.0f);
        mK94T(textView5, 10.0f);
        mK94T(textView6, 10.0f);
    }

    public final float dUI84() {
        return ((Number) oZ7qYn().getFirst()).floatValue();
    }

    public final float eImdmIyv(int i10) {
        float f10 = i10;
        DisplayMetrics displayMetricsELbhX59K = eLbhX59K();
        Integer numValueOf = displayMetricsELbhX59K != null ? Integer.valueOf(displayMetricsELbhX59K.densityDpi) : null;
        Intrinsics.checkNotNull(numValueOf);
        return f10 / (numValueOf.intValue() / 160.0f);
    }

    public final DisplayMetrics eLbhX59K() {
        return Resources.getSystem().getDisplayMetrics();
    }

    public final void eTQUrp(ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
        layoutParams2.height = jg4Z0Io9.zDWsfFRp(16.0f);
        layoutParams2.bottomMargin = jg4Z0Io9.zDWsfFRp(12.0f);
        layoutParams2.topMargin = jg4Z0Io9.zDWsfFRp(3.0f);
    }

    public final void eszJ2B0a(ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).topMargin = eszJ2B0a.zDWsfFRp(10.0f);
    }

    public final float ivfTYNl() {
        return aXYSYCVY ? zPJpxWz(315.0f) : aXYSYCVY(315.0f);
    }

    public final void jAM6dcNA(ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
        float fEImdmIyv = jg4Z0Io9.eImdmIyv(jg4Z0Io9.zPJpxWz(5.0f));
        float fEImdmIyv2 = jg4Z0Io9.eImdmIyv(jg4Z0Io9.zDWsfFRp(5.0f));
        androidx.compose.foundation.layout.Db8eU7XV.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv), fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv2), fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv), fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv2));
    }

    public final void mK94T(TextView textView, float f10) {
        if (textView != null) {
            textView.setTextSize(2, rjljd6i(f10));
        }
    }

    public final void mTWLV(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(Mp.W7Cnq5.dealFrameContainer);
        ConstraintLayout constraintLayout2 = constraintLayout != null ? (ConstraintLayout) constraintLayout.findViewById(Mp.W7Cnq5.dealDetailView) : null;
        Intrinsics.checkNotNull(constraintLayout2);
        View viewFindViewById = constraintLayout2.findViewById(Mp.W7Cnq5.dealDetailCardView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = constraintLayout2.findViewById(Mp.W7Cnq5.dashedLineView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = constraintLayout2.findViewById(Mp.W7Cnq5.dealIcon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById3;
        View viewFindViewById4 = constraintLayout2.findViewById(Mp.W7Cnq5.dealValue);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        View viewFindViewById5 = constraintLayout2.findViewById(Mp.W7Cnq5.dealBrand);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById5;
        View viewFindViewById6 = constraintLayout2.findViewById(Mp.W7Cnq5.dealValidity);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById6;
        View viewFindViewById7 = constraintLayout2.findViewById(Mp.W7Cnq5.voucherTypeText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById7;
        View viewFindViewById8 = constraintLayout2.findViewById(Mp.W7Cnq5.minimumOrderText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById8;
        View viewFindViewById9 = constraintLayout2.findViewById(Mp.W7Cnq5.redeemableText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById9;
        View viewFindViewById10 = constraintLayout2.findViewById(Mp.W7Cnq5.saveDealButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        Button button = (Button) viewFindViewById10;
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        if (layoutParams != null) {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = eszJ2B0a.zDWsfFRp(-50.0f);
        }
        ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
        if (layoutParams2 != null) {
            Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
            int iZPJpxWz = jg4Z0Io9.zPJpxWz(10.0f);
            int iZDWsfFRp = jg4Z0Io9.zDWsfFRp(10.0f);
            ((ConstraintLayout.LayoutParams) layoutParams2).setMargins(iZPJpxWz, iZDWsfFRp, iZPJpxWz, iZDWsfFRp);
        }
        ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
        if (layoutParams3 != null) {
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            Jg4Z0Io9 jg4Z0Io10 = eszJ2B0a;
            ((ViewGroup.MarginLayoutParams) layoutParams4).width = jg4Z0Io10.zPJpxWz(78.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams4).height = jg4Z0Io10.zDWsfFRp(78.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = jg4Z0Io10.zDWsfFRp(10.0f);
        }
        ViewGroup.LayoutParams layoutParams5 = button.getLayoutParams();
        if (layoutParams5 != null) {
            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
            Jg4Z0Io9 jg4Z0Io11 = eszJ2B0a;
            ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = jg4Z0Io11.zDWsfFRp(20.0f);
            layoutParams6.setMarginStart(jg4Z0Io11.zPJpxWz(20.0f));
            layoutParams6.setMarginEnd(jg4Z0Io11.zPJpxWz(20.0f));
        }
        mK94T(textView, 20.0f);
        mK94T(textView2, 10.0f);
        mK94T(textView3, 12.0f);
        mK94T(textView4, 12.0f);
        mK94T(textView5, 12.0f);
        mK94T(textView6, 12.0f);
        mK94T(button, 14.0f);
    }

    public final void n84TFkA9(ConstraintLayout constraintLayout) {
        View viewFindViewById = constraintLayout.findViewById(Mp.W7Cnq5.postTxnImage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = constraintLayout.findViewById(Mp.W7Cnq5.postTxnText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        View viewFindViewById3 = constraintLayout.findViewById(Mp.W7Cnq5.postTxnSubText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        ViewGroup.LayoutParams layoutParams = ((ImageView) viewFindViewById).getLayoutParams();
        if (layoutParams != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = jg4Z0Io9.zDWsfFRp(70.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = jg4Z0Io9.zDWsfFRp(20.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = jg4Z0Io9.zPJpxWz(133.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = jg4Z0Io9.zDWsfFRp(133.0f);
        }
        ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
        if (layoutParams3 != null) {
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            Jg4Z0Io9 jg4Z0Io10 = eszJ2B0a;
            layoutParams4.setMarginStart(jg4Z0Io10.zPJpxWz(30.0f));
            layoutParams4.setMarginEnd(jg4Z0Io10.zPJpxWz(30.0f));
        }
        ViewGroup.LayoutParams layoutParams5 = textView2.getLayoutParams();
        if (layoutParams5 != null) {
            ConstraintLayout.LayoutParams layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
            Jg4Z0Io9 jg4Z0Io11 = eszJ2B0a;
            layoutParams6.setMarginStart(jg4Z0Io11.zPJpxWz(30.0f));
            layoutParams6.setMarginEnd(jg4Z0Io11.zPJpxWz(30.0f));
            ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = jg4Z0Io11.zDWsfFRp(20.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = jg4Z0Io11.zDWsfFRp(10.0f);
        }
        mK94T(textView, 26.0f);
        mK94T(textView2, 40.0f);
    }

    public final void nyeBEo(ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
        layoutParams2.height = jg4Z0Io9.zDWsfFRp(29.0f);
        layoutParams2.width = jg4Z0Io9.zPJpxWz(32.0f);
        layoutParams2.topMargin = jg4Z0Io9.zDWsfFRp(7.0f);
    }

    public final Pair oZ7qYn() {
        try {
            Integer numQ1ORKN = q1ORKN();
            Intrinsics.checkNotNull(numQ1ORKN);
            float fEImdmIyv = (float) (((double) eImdmIyv(numQ1ORKN.intValue())) * 0.78d);
            Integer numQLLw0g = qLLw0g();
            Integer numValueOf = numQLLw0g != null ? Integer.valueOf((int) (numQLLw0g.intValue() - aXYSYCVY(240.0f))) : null;
            Intrinsics.checkNotNull(numValueOf);
            float fEImdmIyv2 = eImdmIyv(numValueOf.intValue());
            float f10 = (float) (((double) fEImdmIyv) / 0.57d);
            if (f10 > fEImdmIyv2) {
                fEImdmIyv = (float) (((double) fEImdmIyv2) * 0.57d);
            } else {
                fEImdmIyv2 = f10;
            }
            return new Pair(Float.valueOf(fEImdmIyv), Float.valueOf(fEImdmIyv2));
        } catch (Exception unused) {
            return new Pair(Float.valueOf(310.0f), Float.valueOf(545.0f));
        }
    }

    public final float osx7Pl0E() {
        return ((Number) oZ7qYn().getSecond()).floatValue();
    }

    public final void oyaOvpOs(ConstraintLayout constraintLayout) {
        View viewFindViewById = constraintLayout.findViewById(Mp.W7Cnq5.tv_voucher_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = constraintLayout.findViewById(Mp.W7Cnq5.counterView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = eszJ2B0a.zDWsfFRp(40.0f);
        }
        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).topMargin = eszJ2B0a.zDWsfFRp(10.0f);
        }
        mK94T(textView, 14.0f);
        mK94T(textView2, 28.0f);
        mTWLV(constraintLayout);
    }

    public final Integer q1ORKN() {
        DisplayMetrics displayMetricsELbhX59K = eLbhX59K();
        if (displayMetricsELbhX59K != null) {
            return Integer.valueOf(displayMetricsELbhX59K.widthPixels);
        }
        return null;
    }

    public final Integer qLLw0g() {
        DisplayMetrics displayMetricsELbhX59K = eLbhX59K();
        if (displayMetricsELbhX59K != null) {
            return Integer.valueOf(displayMetricsELbhX59K.heightPixels);
        }
        return null;
    }

    public final void rJCQt16(View view) {
        View viewFindViewById = view.findViewById(Mp.W7Cnq5.card_view_scratch_card_carousel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        MaterialCardView materialCardView = (MaterialCardView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(Mp.W7Cnq5.scratch_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = ((CustomScratchableRelativeLayout) viewFindViewById2).findViewById(Mp.W7Cnq5.scratch_card_before_rootview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = materialCardView.findViewById(Mp.W7Cnq5.scratch_card_after_rootview);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        ConstraintLayout constraintLayout2 = (ConstraintLayout) viewFindViewById4;
        ViewGroup.LayoutParams layoutParams = materialCardView.getLayoutParams();
        if (layoutParams != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = jg4Z0Io9.zPJpxWz(310.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = jg4Z0Io9.zDWsfFRp(545.0f);
            jg4Z0Io9.eImdmIyv(((ViewGroup.MarginLayoutParams) layoutParams2).width);
            jg4Z0Io9.eImdmIyv(((ViewGroup.MarginLayoutParams) layoutParams2).height);
            int iZPJpxWz = jg4Z0Io9.zPJpxWz(8.0f);
            int iZDWsfFRp = jg4Z0Io9.zDWsfFRp(8.0f);
            layoutParams2.setMargins(iZPJpxWz, iZDWsfFRp, iZPJpxWz, iZDWsfFRp);
        }
        uYRSwDm(constraintLayout);
        uTIfLNK0(constraintLayout2);
    }

    public final float rjljd6i(float f10) {
        return osx7Pl0E() * (f10 / 545.0f);
    }

    public final void rtsRj(ConstraintLayout constraintLayout) {
        View viewFindViewById = constraintLayout.findViewById(Mp.W7Cnq5.tv_you_won_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = constraintLayout.findViewById(Mp.W7Cnq5.tv_cashback_rewards);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        View viewFindViewById3 = constraintLayout.findViewById(Mp.W7Cnq5.tv_cashback_type_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById3;
        View viewFindViewById4 = constraintLayout.findViewById(Mp.W7Cnq5.tv_cashback_rewards_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById4;
        View viewFindViewById5 = constraintLayout.findViewById(Mp.W7Cnq5.counterView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById5;
        View viewFindViewById6 = constraintLayout.findViewById(Mp.W7Cnq5.youWonText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById6;
        View viewFindViewById7 = constraintLayout.findViewById(Mp.W7Cnq5.cashbackText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        TextView textView7 = (TextView) viewFindViewById7;
        View viewFindViewById8 = constraintLayout.findViewById(Mp.W7Cnq5.plusText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        TextView textView8 = (TextView) viewFindViewById8;
        View viewFindViewById9 = constraintLayout.findViewById(Mp.W7Cnq5.betterLuckCardContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
        jg4Z0Io9.yxejkub((ConstraintLayout) viewFindViewById9);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = jg4Z0Io9.zDWsfFRp(84.0f);
        }
        ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).topMargin = jg4Z0Io9.zDWsfFRp(8.0f);
        }
        ViewGroup.LayoutParams layoutParams3 = textView3.getLayoutParams();
        if (layoutParams3 != null) {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams3)).topMargin = jg4Z0Io9.zDWsfFRp(8.0f);
        }
        ViewGroup.LayoutParams layoutParams4 = textView4.getLayoutParams();
        if (layoutParams4 != null) {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams4)).topMargin = jg4Z0Io9.zDWsfFRp(160.0f);
        }
        ViewGroup.LayoutParams layoutParams5 = textView5.getLayoutParams();
        if (layoutParams5 != null) {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams5)).topMargin = jg4Z0Io9.zDWsfFRp(10.0f);
        }
        ViewGroup.LayoutParams layoutParams6 = textView6.getLayoutParams();
        if (layoutParams6 != null) {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams6)).topMargin = jg4Z0Io9.zDWsfFRp(10.0f);
        }
        ViewGroup.LayoutParams layoutParams7 = textView7.getLayoutParams();
        if (layoutParams7 != null) {
            ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7;
            ((ViewGroup.MarginLayoutParams) layoutParams8).topMargin = jg4Z0Io9.zDWsfFRp(10.0f);
            layoutParams8.setMarginStart(jg4Z0Io9.zPJpxWz(50.0f));
            ((ViewGroup.MarginLayoutParams) layoutParams8).bottomMargin = jg4Z0Io9.zDWsfFRp(10.0f);
        }
        ViewGroup.LayoutParams layoutParams9 = textView8.getLayoutParams();
        if (layoutParams9 != null) {
            ConstraintLayout.LayoutParams layoutParams10 = (ConstraintLayout.LayoutParams) layoutParams9;
            ((ViewGroup.MarginLayoutParams) layoutParams10).rightMargin = jg4Z0Io9.zPJpxWz(30.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams10).topMargin = jg4Z0Io9.zDWsfFRp(10.0f);
            layoutParams10.setMarginEnd(jg4Z0Io9.zPJpxWz(40.0f));
        }
        mK94T(textView, 20.0f);
        mK94T(textView2, 53.0f);
        mK94T(textView3, 14.0f);
        mK94T(textView4, 14.0f);
        mK94T(textView5, 28.0f);
        mK94T(textView6, 14.0f);
        mK94T(textView7, 14.0f);
        mK94T(textView8, 14.0f);
        mTWLV(constraintLayout);
    }

    public final void sMxPLer(ConstraintLayout topHeaderSection) {
        Intrinsics.checkNotNullParameter(topHeaderSection, "topHeaderSection");
        if (aXYSYCVY) {
            eszJ2B0a.c1pvtY(topHeaderSection);
        }
    }

    public final void uTIfLNK0(ConstraintLayout constraintLayout) {
        View viewFindViewById = constraintLayout.findViewById(Mp.W7Cnq5.scratch_card_layout1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = constraintLayout.findViewById(Mp.W7Cnq5.scratch_card_layout2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = constraintLayout.findViewById(Mp.W7Cnq5.scratch_card_layout3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = constraintLayout.findViewById(Mp.W7Cnq5.scratch_card_layout4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
        jg4Z0Io9.rtsRj((ConstraintLayout) viewFindViewById);
        jg4Z0Io9.oyaOvpOs((ConstraintLayout) viewFindViewById2);
        jg4Z0Io9.n84TFkA9((ConstraintLayout) viewFindViewById4);
    }

    public final void uYRSwDm(ConstraintLayout constraintLayout) {
        View viewFindViewById = constraintLayout.findViewById(Mp.W7Cnq5.lock_card_background_image);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewFindViewById;
        View viewFindViewById2 = constraintLayout.findViewById(Mp.W7Cnq5.lock_card_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) viewFindViewById2;
        View viewFindViewById3 = constraintLayout.findViewById(Mp.W7Cnq5.lockCardTopText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        View viewFindViewById4 = constraintLayout.findViewById(Mp.W7Cnq5.lockCardTopSubText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById4;
        View viewFindViewById5 = constraintLayout.findViewById(Mp.W7Cnq5.unlockText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById5;
        View viewFindViewById6 = constraintLayout.findViewById(Mp.W7Cnq5.locked_timer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById6;
        View viewFindViewById7 = constraintLayout.findViewById(Mp.W7Cnq5.tv_colon1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById7;
        View viewFindViewById8 = constraintLayout.findViewById(Mp.W7Cnq5.tv_colon2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        TextView textView5 = (TextView) viewFindViewById8;
        View viewFindViewById9 = constraintLayout.findViewById(Mp.W7Cnq5.tv_colon3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        TextView textView6 = (TextView) viewFindViewById9;
        View viewFindViewById10 = linearLayout.findViewById(Mp.W7Cnq5.lc_days);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        LinearLayout linearLayout2 = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = linearLayout.findViewById(Mp.W7Cnq5.lc_hours);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        LinearLayout linearLayout3 = (LinearLayout) viewFindViewById11;
        View viewFindViewById12 = linearLayout.findViewById(Mp.W7Cnq5.lc_minutes);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        LinearLayout linearLayout4 = (LinearLayout) viewFindViewById12;
        View viewFindViewById13 = linearLayout.findViewById(Mp.W7Cnq5.lc_seconds);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        LinearLayout linearLayout5 = (LinearLayout) viewFindViewById13;
        int i10 = Mp.W7Cnq5.tv_header;
        View viewFindViewById14 = linearLayout2.findViewById(i10);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        TextView textView7 = (TextView) viewFindViewById14;
        int i11 = Mp.W7Cnq5.tv_footer;
        View viewFindViewById15 = linearLayout2.findViewById(i11);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        TextView textView8 = (TextView) viewFindViewById15;
        View viewFindViewById16 = linearLayout3.findViewById(i10);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        TextView textView9 = (TextView) viewFindViewById16;
        View viewFindViewById17 = linearLayout3.findViewById(i11);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        TextView textView10 = (TextView) viewFindViewById17;
        View viewFindViewById18 = linearLayout4.findViewById(i10);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        TextView textView11 = (TextView) viewFindViewById18;
        View viewFindViewById19 = linearLayout4.findViewById(i11);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById19, "findViewById(...)");
        TextView textView12 = (TextView) viewFindViewById19;
        View viewFindViewById20 = linearLayout5.findViewById(i10);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById20, "findViewById(...)");
        TextView textView13 = (TextView) viewFindViewById20;
        View viewFindViewById21 = linearLayout5.findViewById(i11);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById21, "findViewById(...)");
        TextView textView14 = (TextView) viewFindViewById21;
        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
        if (layoutParams != null) {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = eszJ2B0a.zDWsfFRp(55.0f);
        }
        ViewGroup.LayoutParams layoutParams2 = textView4.getLayoutParams();
        if (layoutParams2 != null) {
            eszJ2B0a.eszJ2B0a(layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = textView5.getLayoutParams();
        if (layoutParams3 != null) {
            eszJ2B0a.eszJ2B0a(layoutParams3);
        }
        ViewGroup.LayoutParams layoutParams4 = textView6.getLayoutParams();
        if (layoutParams4 != null) {
            eszJ2B0a.eszJ2B0a(layoutParams4);
        }
        ViewGroup.LayoutParams layoutParams5 = linearLayout2.getLayoutParams();
        if (layoutParams5 != null) {
            eszJ2B0a.jAM6dcNA(layoutParams5);
        }
        ViewGroup.LayoutParams layoutParams6 = linearLayout3.getLayoutParams();
        if (layoutParams6 != null) {
            eszJ2B0a.jAM6dcNA(layoutParams6);
        }
        ViewGroup.LayoutParams layoutParams7 = linearLayout4.getLayoutParams();
        if (layoutParams7 != null) {
            eszJ2B0a.jAM6dcNA(layoutParams7);
        }
        ViewGroup.LayoutParams layoutParams8 = linearLayout5.getLayoutParams();
        if (layoutParams8 != null) {
            eszJ2B0a.jAM6dcNA(layoutParams8);
        }
        ViewGroup.LayoutParams layoutParams9 = textView7.getLayoutParams();
        if (layoutParams9 != null) {
            eszJ2B0a.nyeBEo(layoutParams9);
        }
        ViewGroup.LayoutParams layoutParams10 = textView8.getLayoutParams();
        if (layoutParams10 != null) {
            eszJ2B0a.eTQUrp(layoutParams10);
        }
        ViewGroup.LayoutParams layoutParams11 = textView9.getLayoutParams();
        if (layoutParams11 != null) {
            eszJ2B0a.nyeBEo(layoutParams11);
        }
        ViewGroup.LayoutParams layoutParams12 = textView10.getLayoutParams();
        if (layoutParams12 != null) {
            eszJ2B0a.eTQUrp(layoutParams12);
        }
        ViewGroup.LayoutParams layoutParams13 = textView11.getLayoutParams();
        if (layoutParams13 != null) {
            eszJ2B0a.nyeBEo(layoutParams13);
        }
        ViewGroup.LayoutParams layoutParams14 = textView12.getLayoutParams();
        if (layoutParams14 != null) {
            eszJ2B0a.eTQUrp(layoutParams14);
        }
        ViewGroup.LayoutParams layoutParams15 = textView13.getLayoutParams();
        if (layoutParams15 != null) {
            eszJ2B0a.nyeBEo(layoutParams15);
        }
        ViewGroup.LayoutParams layoutParams16 = textView14.getLayoutParams();
        if (layoutParams16 != null) {
            eszJ2B0a.eTQUrp(layoutParams16);
        }
        ViewGroup.LayoutParams layoutParams17 = linearLayout.getLayoutParams();
        if (layoutParams17 != null) {
            ConstraintLayout.LayoutParams layoutParams18 = (ConstraintLayout.LayoutParams) layoutParams17;
            Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
            ((ViewGroup.MarginLayoutParams) layoutParams18).height = jg4Z0Io9.zDWsfFRp(66.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams18).width = jg4Z0Io9.zPJpxWz(262.0f);
            float fEImdmIyv = jg4Z0Io9.eImdmIyv(jg4Z0Io9.zPJpxWz(10.0f));
            float f10 = 0;
            androidx.compose.foundation.layout.Db8eU7XV.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv), fxz8mb.GU39Hcg.qLLw0g(f10));
        }
        ViewGroup.LayoutParams layoutParams19 = appCompatImageView2.getLayoutParams();
        if (layoutParams19 != null) {
            ConstraintLayout.LayoutParams layoutParams20 = (ConstraintLayout.LayoutParams) layoutParams19;
            Jg4Z0Io9 jg4Z0Io10 = eszJ2B0a;
            ((ViewGroup.MarginLayoutParams) layoutParams20).width = jg4Z0Io10.zPJpxWz(157.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams20).height = jg4Z0Io10.zDWsfFRp(87.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams20).bottomMargin = jg4Z0Io10.zDWsfFRp(15.0f);
        }
        float fEImdmIyv2 = eImdmIyv(zDWsfFRp(20.0f));
        ViewGroup.LayoutParams layoutParams21 = textView.getLayoutParams();
        if (layoutParams21 != null) {
            float f11 = 0;
            androidx.compose.foundation.layout.Db8eU7XV.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv2), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv2), fxz8mb.GU39Hcg.qLLw0g(f11));
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams21)).bottomMargin = eszJ2B0a.zDWsfFRp(6.0f);
        }
        ViewGroup.LayoutParams layoutParams22 = textView2.getLayoutParams();
        if (layoutParams22 != null) {
            ConstraintLayout.LayoutParams layoutParams23 = (ConstraintLayout.LayoutParams) layoutParams22;
            Jg4Z0Io9 jg4Z0Io11 = eszJ2B0a;
            layoutParams23.setMarginStart(jg4Z0Io11.zPJpxWz(20.0f));
            layoutParams23.setMarginEnd(jg4Z0Io11.zPJpxWz(20.0f));
            ((ViewGroup.MarginLayoutParams) layoutParams23).bottomMargin = jg4Z0Io11.zDWsfFRp(20.0f);
        }
        float fEImdmIyv3 = eImdmIyv(zDWsfFRp(5.0f));
        ViewGroup.LayoutParams layoutParams24 = textView3.getLayoutParams();
        if (layoutParams24 != null) {
            androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(fEImdmIyv3));
        }
    }

    public final void yxejkub(ConstraintLayout constraintLayout) {
        View viewFindViewById = constraintLayout.findViewById(Mp.W7Cnq5.betterLuckImage);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = constraintLayout.findViewById(Mp.W7Cnq5.noLuckText);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        View viewFindViewById3 = constraintLayout.findViewById(Mp.W7Cnq5.noLuckSubtext);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        ViewGroup.LayoutParams layoutParams = ((ImageView) viewFindViewById).getLayoutParams();
        if (layoutParams != null) {
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).bottomMargin = eszJ2B0a.zDWsfFRp(20.0f);
        }
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        if (layoutParams2 != null) {
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
            Jg4Z0Io9 jg4Z0Io9 = eszJ2B0a;
            layoutParams3.setMarginStart(jg4Z0Io9.zDWsfFRp(20.0f));
            layoutParams3.setMarginEnd(jg4Z0Io9.zDWsfFRp(20.0f));
        }
        ViewGroup.LayoutParams layoutParams4 = textView2.getLayoutParams();
        if (layoutParams4 != null) {
            ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4;
            Jg4Z0Io9 jg4Z0Io10 = eszJ2B0a;
            layoutParams5.setMarginStart(jg4Z0Io10.zDWsfFRp(20.0f));
            layoutParams5.setMarginEnd(jg4Z0Io10.zDWsfFRp(20.0f));
            ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin = jg4Z0Io10.zDWsfFRp(10.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = jg4Z0Io10.zDWsfFRp(10.0f);
        }
        mK94T(textView, 20.0f);
        mK94T(textView2, 48.0f);
    }

    public final int zDWsfFRp(float f10) {
        return (int) aXYSYCVY((f10 / 545.0f) * osx7Pl0E());
    }

    public final int zPJpxWz(float f10) {
        return (int) aXYSYCVY((f10 / 310.0f) * dUI84());
    }
}
