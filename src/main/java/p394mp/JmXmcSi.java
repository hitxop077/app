package p394mp;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class JmXmcSi implements MY3jR {
    public final ConstraintLayout njNibPNp;
    public final AppCompatImageView vo5p9AUA;

    public JmXmcSi(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appCompatImageView;
    }

    public static JmXmcSi eszJ2B0a(View view) {
        int i10 = N1vNRFSd.logoUpiPowered;
        AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatImageView != null) {
            return new JmXmcSi((ConstraintLayout) view, appCompatImageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
