package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.upi.common.util.UpiCircularImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class VI3TfJlk implements qxqs40.MY3jR {
    public final TextView dNE3s;
    public final TextView fdmP9GD;
    public final LottieAnimationView gmzPK;
    public final LinearLayout njNibPNp;
    public final TextView pz7TsV;
    public final ImageView vo5p9AUA;
    public final RecyclerView vskcqLTQ;
    public final TextView xINpNt2d;
    public final UpiCircularImageView zYD7SXW6;

    public VI3TfJlk(LinearLayout linearLayout, ImageView imageView, LottieAnimationView lottieAnimationView, UpiCircularImageView upiCircularImageView, TextView textView, TextView textView2, RecyclerView recyclerView, TextView textView3, TextView textView4) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = lottieAnimationView;
        this.zYD7SXW6 = upiCircularImageView;
        this.xINpNt2d = textView;
        this.fdmP9GD = textView2;
        this.vskcqLTQ = recyclerView;
        this.pz7TsV = textView3;
        this.dNE3s = textView4;
    }

    public static VI3TfJlk eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.crossImage;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.loader;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (lottieAnimationView != null) {
                i10 = net.one97.paytm.upi.Bv3FS.payeeLogo;
                UpiCircularImageView upiCircularImageView = (UpiCircularImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (upiCircularImageView != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.payeeName;
                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        i10 = net.one97.paytm.upi.Bv3FS.payeeVpa;
                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            i10 = net.one97.paytm.upi.Bv3FS.timelineAdapter;
                            RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                            if (recyclerView != null) {
                                i10 = net.one97.paytm.upi.Bv3FS.tv_initials;
                                TextView textView3 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                if (textView3 != null) {
                                    i10 = net.one97.paytm.upi.Bv3FS.tvScheduleMandate;
                                    TextView textView4 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                                    if (textView4 != null) {
                                        return new VI3TfJlk((LinearLayout) view, imageView, lottieAnimationView, upiCircularImageView, textView, textView2, recyclerView, textView3, textView4);
                                    }
                                }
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
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
