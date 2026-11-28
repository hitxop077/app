package com.paytmmoney.lite.mod.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytmmoney.lite.mod.R;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PmEmptyScreenBinding implements MY3jR {
    public final ProgressBar progressBarView;
    private final ConstraintLayout rootView;

    private PmEmptyScreenBinding(ConstraintLayout constraintLayout, ProgressBar progressBar) {
        this.rootView = constraintLayout;
        this.progressBarView = progressBar;
    }

    public static PmEmptyScreenBinding bind(View view) {
        int i10 = R.id.progress_bar_view;
        ProgressBar progressBar = (ProgressBar) AAnYcst.eszJ2B0a(view, i10);
        if (progressBar != null) {
            return new PmEmptyScreenBinding((ConstraintLayout) view, progressBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static PmEmptyScreenBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PmEmptyScreenBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(R.layout.pm_empty_screen, viewGroup, false);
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
