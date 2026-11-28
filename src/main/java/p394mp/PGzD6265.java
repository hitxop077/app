package p394mp;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class PGzD6265 implements MY3jR {
    public final TextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final View zYD7SXW6;

    public PGzD6265(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, View view) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = textView;
        this.zYD7SXW6 = view;
    }

    public static PGzD6265 eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = N1vNRFSd.arrow;
        ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = N1vNRFSd.needHelp;
            TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
            if (textView != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.separator))) != null) {
                return new PGzD6265((ConstraintLayout) view, imageView, textView, viewEszJ2B0a);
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
