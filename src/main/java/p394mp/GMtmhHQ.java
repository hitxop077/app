package p394mp;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class GMtmhHQ implements MY3jR {
    public final TextView ca3iT;
    public final TextView dNE3s;
    public final ConstraintLayout fdmP9GD;
    public final ConstraintLayout gmzPK;
    public final AppCompatImageView i2VlO;
    public final MotionLayout njNibPNp;
    public final MotionLayout pz7TsV;
    public final FrameLayout vo5p9AUA;
    public final IMpOqqn vskcqLTQ;
    public final ImageView xINpNt2d;
    public final RelativeLayout zYD7SXW6;
    public final RkdvoZ zigsCJW;

    public GMtmhHQ(MotionLayout motionLayout, FrameLayout frameLayout, ConstraintLayout constraintLayout, RelativeLayout relativeLayout, ImageView imageView, ConstraintLayout constraintLayout2, IMpOqqn iMpOqqn, MotionLayout motionLayout2, TextView textView, AppCompatImageView appCompatImageView, RkdvoZ rkdvoZ, TextView textView2) {
        this.njNibPNp = motionLayout;
        this.vo5p9AUA = frameLayout;
        this.gmzPK = constraintLayout;
        this.zYD7SXW6 = relativeLayout;
        this.xINpNt2d = imageView;
        this.fdmP9GD = constraintLayout2;
        this.vskcqLTQ = iMpOqqn;
        this.pz7TsV = motionLayout2;
        this.dNE3s = textView;
        this.i2VlO = appCompatImageView;
        this.zigsCJW = rkdvoZ;
        this.ca3iT = textView2;
    }

    public static GMtmhHQ eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        int i10 = N1vNRFSd.fullLapContainer;
        FrameLayout frameLayout = (FrameLayout) AAnYcst.eszJ2B0a(view, i10);
        if (frameLayout != null) {
            i10 = N1vNRFSd.fullLapFooterLayout;
            ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
            if (constraintLayout != null) {
                i10 = N1vNRFSd.fullLapTitleBarContainer;
                RelativeLayout relativeLayout = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
                if (relativeLayout != null) {
                    i10 = N1vNRFSd.lapBackButton;
                    ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (imageView != null) {
                        i10 = N1vNRFSd.lapBackContainer;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
                        if (constraintLayout2 != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.lapErrorContainer))) != null) {
                            IMpOqqn iMpOqqnEszJ2B0a = IMpOqqn.eszJ2B0a(viewEszJ2B0a);
                            MotionLayout motionLayout = (MotionLayout) view;
                            i10 = N1vNRFSd.lapTitleTop;
                            TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                            if (textView != null) {
                                i10 = N1vNRFSd.logoUpiPowered;
                                AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                                if (appCompatImageView != null && (viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.searchBoxContainer))) != null) {
                                    RkdvoZ rkdvoZEszJ2B0a = RkdvoZ.eszJ2B0a(viewEszJ2B0a2);
                                    i10 = N1vNRFSd.tvLapSkip;
                                    TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                    if (textView2 != null) {
                                        return new GMtmhHQ(motionLayout, frameLayout, constraintLayout, relativeLayout, imageView, constraintLayout2, iMpOqqnEszJ2B0a, motionLayout, textView, appCompatImageView, rkdvoZEszJ2B0a, textView2);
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
    public MotionLayout getRoot() {
        return this.njNibPNp;
    }
}
