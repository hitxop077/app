package p619u8;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p498q8.W7Cnq5;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Lx1jI implements MY3jR {
    public final AppCompatImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final AppCompatImageView vo5p9AUA;

    public Lx1jI(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appCompatImageView;
        this.gmzPK = appCompatImageView2;
    }

    public static Lx1jI eszJ2B0a(View view) {
        int i10 = W7Cnq5.iv_back;
        AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatImageView != null) {
            i10 = W7Cnq5.iv_logo;
            AppCompatImageView appCompatImageView2 = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView2 != null) {
                return new Lx1jI((ConstraintLayout) view, appCompatImageView, appCompatImageView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
