package M8;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FL9zl3 implements qxqs40.MY3jR {
    public final LinearLayout fdmP9GD;
    public final ImageView gmzPK;
    public final LinearLayout njNibPNp;
    public final LinearLayout vo5p9AUA;
    public final ImageView xINpNt2d;
    public final ImageView zYD7SXW6;

    public FL9zl3(LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, LinearLayout linearLayout3) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = linearLayout2;
        this.gmzPK = imageView;
        this.zYD7SXW6 = imageView2;
        this.xINpNt2d = imageView3;
        this.fdmP9GD = linearLayout3;
    }

    public static FL9zl3 eszJ2B0a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i10 = KeEzd6Yp.ivIsoLogoPostTxn;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = KeEzd6Yp.ivPciDssLogoPostTxn;
            ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView2 != null) {
                i10 = KeEzd6Yp.ivUpiLogoPostTxnImg;
                ImageView imageView3 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView3 != null) {
                    i10 = KeEzd6Yp.ivUpiLogoPostTxnTxtview;
                    if (((TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10)) != null) {
                        i10 = KeEzd6Yp.llIvUpiLogoPostTxn;
                        LinearLayout linearLayout2 = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (linearLayout2 != null) {
                            return new FL9zl3(linearLayout, linearLayout, imageView, imageView2, imageView3, linearLayout2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    public final View getRoot() {
        return this.njNibPNp;
    }
}
