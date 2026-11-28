package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class I1KGSb0S implements qxqs40.MY3jR {
    public final TextView fdmP9GD;
    public final ImageView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final FrameLayout vo5p9AUA;
    public final TextView xINpNt2d;
    public final AppCompatRadioButton zYD7SXW6;

    public I1KGSb0S(ConstraintLayout constraintLayout, FrameLayout frameLayout, ImageView imageView, AppCompatRadioButton appCompatRadioButton, TextView textView, TextView textView2) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = frameLayout;
        this.gmzPK = imageView;
        this.zYD7SXW6 = appCompatRadioButton;
        this.xINpNt2d = textView;
        this.fdmP9GD = textView2;
    }

    public static I1KGSb0S eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.frame_image_holder;
        FrameLayout frameLayout = (FrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (frameLayout != null) {
            i10 = net.one97.paytm.upi.Bv3FS.option_logo;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = net.one97.paytm.upi.Bv3FS.option_radio;
                AppCompatRadioButton appCompatRadioButton = (AppCompatRadioButton) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (appCompatRadioButton != null) {
                    i10 = net.one97.paytm.upi.Bv3FS.tv_option_details;
                    TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        i10 = net.one97.paytm.upi.Bv3FS.tv_option_header;
                        TextView textView2 = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                        if (textView2 != null) {
                            return new I1KGSb0S((ConstraintLayout) view, frameLayout, imageView, appCompatRadioButton, textView, textView2);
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
