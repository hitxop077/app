package Tk;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 implements qxqs40.MY3jR {
    public final LottieAnimationView fdmP9GD;
    public final Group gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView vo5p9AUA;
    public final Group vskcqLTQ;
    public final ConstraintLayout xINpNt2d;
    public final TextView zYD7SXW6;

    public W7Cnq5(ConstraintLayout constraintLayout, TextView textView, Group group, TextView textView2, ConstraintLayout constraintLayout2, LottieAnimationView lottieAnimationView, Group group2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = group;
        this.zYD7SXW6 = textView2;
        this.xINpNt2d = constraintLayout2;
        this.fdmP9GD = lottieAnimationView;
        this.vskcqLTQ = group2;
    }

    public static W7Cnq5 eszJ2B0a(View view) {
        int i10 = Sk.N1vNRFSd.amountTv;
        TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = Sk.N1vNRFSd.balGroup;
            Group group = (Group) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (group != null) {
                i10 = Sk.N1vNRFSd.fetchingBalanceTv;
                TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (textView2 != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = Sk.N1vNRFSd.progress;
                    LottieAnimationView lottieAnimationView = (LottieAnimationView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (lottieAnimationView != null) {
                        i10 = Sk.N1vNRFSd.progressGroup;
                        Group group2 = (Group) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (group2 != null) {
                            return new W7Cnq5(constraintLayout, textView, group, textView2, constraintLayout, lottieAnimationView, group2);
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
