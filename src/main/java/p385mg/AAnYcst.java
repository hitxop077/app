package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst implements MY3jR {
    public final ConstraintLayout njNibPNp;
    public final ImageView vo5p9AUA;

    public AAnYcst(ConstraintLayout constraintLayout, ImageView imageView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
    }

    public static AAnYcst eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static AAnYcst eszJ2B0a(View view) {
        int i10 = VI3TfJlk.ivBackground;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            return new AAnYcst((ConstraintLayout) view, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static AAnYcst zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Gyx10a.activity_app_lock_intermediate, viewGroup, false);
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
