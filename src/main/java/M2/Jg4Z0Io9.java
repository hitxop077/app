package M2;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.paytm.utility.RoboTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Jg4Z0Io9 implements qxqs40.MY3jR {
    public final LinearLayout gmzPK;
    public final LinearLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final RoboTextView xINpNt2d;
    public final RoboTextView zYD7SXW6;

    public Jg4Z0Io9(LinearLayout linearLayout, ImageView imageView, LinearLayout linearLayout2, RoboTextView roboTextView, RoboTextView roboTextView2) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = linearLayout2;
        this.zYD7SXW6 = roboTextView;
        this.xINpNt2d = roboTextView2;
    }

    public static Jg4Z0Io9 eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.ivNoSearch;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i10 = com.paytm.android.chat.JmXmcSi.tvNoResultsDesc;
            RoboTextView roboTextView = (RoboTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (roboTextView != null) {
                i10 = com.paytm.android.chat.JmXmcSi.tvNoResultsFound;
                RoboTextView roboTextView2 = (RoboTextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (roboTextView2 != null) {
                    return new Jg4Z0Io9(linearLayout, imageView, linearLayout, roboTextView, roboTextView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
