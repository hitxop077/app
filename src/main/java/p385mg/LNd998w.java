package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w implements MY3jR {
    public final ConstraintLayout njNibPNp;
    public final ProgressBar vo5p9AUA;

    public LNd998w(ConstraintLayout constraintLayout, ProgressBar progressBar) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = progressBar;
    }

    public static LNd998w eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static LNd998w eszJ2B0a(View view) {
        int i10 = VI3TfJlk.progressBarCircular;
        ProgressBar progressBar = (ProgressBar) AAnYcst.eszJ2B0a(view, i10);
        if (progressBar != null) {
            return new LNd998w((ConstraintLayout) view, progressBar);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static LNd998w zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Gyx10a.activity_transparent_refresh_token, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
