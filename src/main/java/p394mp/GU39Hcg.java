package p394mp;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class GU39Hcg implements MY3jR {
    public final TextView fdmP9GD;
    public final ImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final LottieAnimationView xINpNt2d;
    public final LinearLayout zYD7SXW6;

    public GU39Hcg(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, LottieAnimationView lottieAnimationView, TextView textView, TextView textView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = imageView2;
        this.zYD7SXW6 = linearLayout;
        this.xINpNt2d = lottieAnimationView;
        this.fdmP9GD = textView;
        this.vskcqLTQ = textView2;
    }

    public static GU39Hcg eszJ2B0a(View view) {
        int i10 = N1vNRFSd.back_arrow;
        ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = N1vNRFSd.image_error;
            ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(view, i10);
            if (imageView2 != null) {
                i10 = N1vNRFSd.layout_error;
                LinearLayout linearLayout = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
                if (linearLayout != null) {
                    i10 = N1vNRFSd.lottieLoader;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
                    if (lottieAnimationView != null) {
                        i10 = N1vNRFSd.text_error_action;
                        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                        if (textView != null) {
                            i10 = N1vNRFSd.text_error_message;
                            TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                            if (textView2 != null) {
                                return new GU39Hcg((ConstraintLayout) view, imageView, imageView2, linearLayout, lottieAnimationView, textView, textView2);
                            }
                        }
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
