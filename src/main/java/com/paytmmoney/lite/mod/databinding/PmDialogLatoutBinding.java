package com.paytmmoney.lite.mod.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmmoney.lite.mod.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PmDialogLatoutBinding implements MY3jR {
    public final AppCompatTextView buttonNo;
    public final AppCompatTextView buttonYes;
    private final ConstraintLayout rootView;
    public final TextView textView;
    public final TextView textView2;

    private PmDialogLatoutBinding(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, TextView textView, TextView textView2) {
        this.rootView = constraintLayout;
        this.buttonNo = appCompatTextView;
        this.buttonYes = appCompatTextView2;
        this.textView = textView;
        this.textView2 = textView2;
    }

    public static PmDialogLatoutBinding bind(View view) {
        int i10 = R.id.button_no;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatTextView != null) {
            i10 = R.id.button_yes;
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatTextView2 != null) {
                i10 = R.id.textView;
                TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    i10 = R.id.textView2;
                    TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                    if (textView2 != null) {
                        return new PmDialogLatoutBinding((ConstraintLayout) view, appCompatTextView, appCompatTextView2, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static PmDialogLatoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PmDialogLatoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.pm_dialog_latout, viewGroup, false);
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
