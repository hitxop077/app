package p394mp;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class XR9Xco implements MY3jR {
    public final TextView fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final TextView xINpNt2d;
    public final LinearLayout zYD7SXW6;

    public XR9Xco(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = linearLayout;
        this.xINpNt2d = textView;
        this.fdmP9GD = textView2;
    }

    public static XR9Xco eszJ2B0a(View view) {
        int i10 = N1vNRFSd.ivEmptyResult;
        ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = N1vNRFSd.ll_empty_container_upi;
            LinearLayout linearLayout = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
            if (linearLayout != null) {
                i10 = N1vNRFSd.tvEmptyResult;
                TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                if (textView != null) {
                    i10 = N1vNRFSd.tvEmptyResultHeader;
                    TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                    if (textView2 != null) {
                        return new XR9Xco(constraintLayout, imageView, constraintLayout, linearLayout, textView, textView2);
                    }
                }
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
