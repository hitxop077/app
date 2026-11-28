package p394mp;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AliKj1I implements MY3jR {
    public final View dNE3s;
    public final FrameLayout fdmP9GD;
    public final AppCompatImageView gmzPK;
    public final RelativeLayout njNibPNp;
    public final RkdvoZ pz7TsV;
    public final IMpOqqn vo5p9AUA;
    public final TextView vskcqLTQ;
    public final ImageView xINpNt2d;
    public final RelativeLayout zYD7SXW6;

    public AliKj1I(RelativeLayout relativeLayout, IMpOqqn iMpOqqn, AppCompatImageView appCompatImageView, RelativeLayout relativeLayout2, ImageView imageView, FrameLayout frameLayout, TextView textView, RkdvoZ rkdvoZ, View view) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = iMpOqqn;
        this.gmzPK = appCompatImageView;
        this.zYD7SXW6 = relativeLayout2;
        this.xINpNt2d = imageView;
        this.fdmP9GD = frameLayout;
        this.vskcqLTQ = textView;
        this.pz7TsV = rkdvoZ;
        this.dNE3s = view;
    }

    public static AliKj1I eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = N1vNRFSd.lapErrorContainer;
        View viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a2 != null) {
            IMpOqqn iMpOqqnEszJ2B0a = IMpOqqn.eszJ2B0a(viewEszJ2B0a2);
            i10 = N1vNRFSd.logoUpiPowered;
            AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
            if (appCompatImageView != null) {
                i10 = N1vNRFSd.rlSliderTitleBar;
                RelativeLayout relativeLayout = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
                if (relativeLayout != null) {
                    i10 = N1vNRFSd.sliderCloseSheet;
                    ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                    if (imageView != null) {
                        i10 = N1vNRFSd.sliderLapContainer;
                        FrameLayout frameLayout = (FrameLayout) AAnYcst.eszJ2B0a(view, i10);
                        if (frameLayout != null) {
                            i10 = N1vNRFSd.sliderLapTitleTop;
                            TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                            if (textView != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.sliderSearchBoxContainer))) != null) {
                                RkdvoZ rkdvoZEszJ2B0a = RkdvoZ.eszJ2B0a(viewEszJ2B0a);
                                i10 = N1vNRFSd.topHandle;
                                View viewEszJ2B0a3 = AAnYcst.eszJ2B0a(view, i10);
                                if (viewEszJ2B0a3 != null) {
                                    return new AliKj1I((RelativeLayout) view, iMpOqqnEszJ2B0a, appCompatImageView, relativeLayout, imageView, frameLayout, textView, rkdvoZEszJ2B0a, viewEszJ2B0a3);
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
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
