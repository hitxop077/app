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
public final class NUIvmoc implements MY3jR {
    public final ImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView vo5p9AUA;
    public final View zYD7SXW6;

    public NUIvmoc(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, View view) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = imageView;
        this.zYD7SXW6 = view;
    }

    public static NUIvmoc eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = N1vNRFSd.accountChange;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = N1vNRFSd.arrow;
            ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.separator))) != null) {
                return new NUIvmoc((ConstraintLayout) view, textView, imageView, viewEszJ2B0a);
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
