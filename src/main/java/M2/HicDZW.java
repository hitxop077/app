package M2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HicDZW implements qxqs40.MY3jR {
    public final ImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ConstraintLayout vo5p9AUA;
    public final ImageView xINpNt2d;
    public final TextView zYD7SXW6;

    public HicDZW(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView, ImageView imageView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
        this.gmzPK = imageView;
        this.zYD7SXW6 = textView;
        this.xINpNt2d = imageView2;
    }

    public static HicDZW eszJ2B0a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = com.paytm.android.chat.JmXmcSi.selectionMenuBack;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = com.paytm.android.chat.JmXmcSi.selectionMenuCount;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                i10 = com.paytm.android.chat.JmXmcSi.selectionMenuPin;
                ImageView imageView2 = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView2 != null) {
                    return new HicDZW(constraintLayout, constraintLayout, imageView, textView, imageView2);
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
