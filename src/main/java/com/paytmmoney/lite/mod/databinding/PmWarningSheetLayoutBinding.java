package com.paytmmoney.lite.mod.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmmoney.lite.mod.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PmWarningSheetLayoutBinding implements MY3jR {
    public final CardView cardView;
    public final ImageView logoBgImv;
    public final TextView msg1Tv;
    public final Button noBtn;
    private final ConstraintLayout rootView;
    public final View separator;
    public final TextView titleTv;
    public final Button yesBtn;

    private PmWarningSheetLayoutBinding(ConstraintLayout constraintLayout, CardView cardView, ImageView imageView, TextView textView, Button button, View view, TextView textView2, Button button2) {
        this.rootView = constraintLayout;
        this.cardView = cardView;
        this.logoBgImv = imageView;
        this.msg1Tv = textView;
        this.noBtn = button;
        this.separator = view;
        this.titleTv = textView2;
        this.yesBtn = button2;
    }

    public static PmWarningSheetLayoutBinding bind(View view) {
        View viewEszJ2B0a;
        int i10 = R.id.card_view;
        CardView cardView = (CardView) AAnYcst.eszJ2B0a(view, i10);
        if (cardView != null) {
            i10 = R.id.logo_bg_imv;
            ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = R.id.msg1_tv;
                TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    i10 = R.id.no_btn;
                    Button button = (Button) AAnYcst.eszJ2B0a(view, i10);
                    if (button != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = R.id.separator))) != null) {
                        i10 = R.id.title_tv;
                        TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            i10 = R.id.yes_btn;
                            Button button2 = (Button) AAnYcst.eszJ2B0a(view, i10);
                            if (button2 != null) {
                                return new PmWarningSheetLayoutBinding((ConstraintLayout) view, cardView, imageView, textView, button, viewEszJ2B0a, textView2, button2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static PmWarningSheetLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PmWarningSheetLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.pm_warning_sheet_layout, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // qxqs40.MY3jR
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
