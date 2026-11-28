package com.paytmbank.bankmt;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class PI2oT3rO implements qxqs40.MY3jR {
    public final TextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView vo5p9AUA;

    public PI2oT3rO(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = textView2;
    }

    public static PI2oT3rO aXYSYCVY(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(BgOcqi.bank_layout_proceed_button, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eLbhX59K(viewInflate);
    }

    public static PI2oT3rO eLbhX59K(View view) {
        int i10 = CWlPQz9u.proceed;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = CWlPQz9u.subText;
            TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView2 != null) {
                return new PI2oT3rO((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
