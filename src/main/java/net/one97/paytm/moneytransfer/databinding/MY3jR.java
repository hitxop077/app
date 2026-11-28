package net.one97.paytm.moneytransfer.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR implements qxqs40.MY3jR {
    public final Group gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView vo5p9AUA;
    public final LottieAnimationView xINpNt2d;
    public final ImageView zYD7SXW6;

    public MY3jR(ConstraintLayout constraintLayout, TextView textView, Group group, ImageView imageView, LottieAnimationView lottieAnimationView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = group;
        this.zYD7SXW6 = imageView;
        this.xINpNt2d = lottieAnimationView;
    }

    public static MY3jR eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.add_account, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static MY3jR eszJ2B0a(View view) {
        int i10 = net.one97.paytm.moneytransfer.O5Z56VT6.addMoreBank;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = net.one97.paytm.moneytransfer.O5Z56VT6.addMoreBankGroup;
            Group group = (Group) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (group != null) {
                i10 = net.one97.paytm.moneytransfer.O5Z56VT6.bankImageBg;
                ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (imageView != null) {
                    i10 = net.one97.paytm.moneytransfer.O5Z56VT6.lottieAnimation;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (lottieAnimationView != null) {
                        return new MY3jR((ConstraintLayout) view, textView, group, imageView, lottieAnimationView);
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
