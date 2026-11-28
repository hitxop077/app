package p072c8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst implements MY3jR {
    public final LinearLayout fdmP9GD;
    public final ImageView gmzPK;
    public final LinearLayout njNibPNp;
    public final EditText vo5p9AUA;
    public final ImageView xINpNt2d;
    public final ImageView zYD7SXW6;

    public AAnYcst(LinearLayout linearLayout, EditText editText, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout2) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = editText;
        this.gmzPK = imageView;
        this.zYD7SXW6 = imageView2;
        this.xINpNt2d = imageView3;
        this.fdmP9GD = linearLayout2;
    }

    public static AAnYcst aXYSYCVY(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(YcaGN.layout_alpha_numeric_search, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eLbhX59K(viewInflate);
    }

    public static AAnYcst eLbhX59K(View view) {
        int i10 = QLaNltKD.etSearchView;
        EditText editText = (EditText) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (editText != null) {
            i10 = QLaNltKD.ivCross;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = QLaNltKD.ivDrawableLeft;
                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView2 != null) {
                    i10 = QLaNltKD.ivKeyPad;
                    ImageView imageView3 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (imageView3 != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        return new AAnYcst(linearLayout, editText, imageView, imageView2, imageView3, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
