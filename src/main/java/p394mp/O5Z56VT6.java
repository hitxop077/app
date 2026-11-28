package p394mp;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class O5Z56VT6 implements MY3jR {
    public final FrameLayout gmzPK;
    public final FrameLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final ProgressBar xINpNt2d;
    public final TextView zYD7SXW6;

    public O5Z56VT6(FrameLayout frameLayout, ImageView imageView, FrameLayout frameLayout2, TextView textView, ProgressBar progressBar) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = frameLayout2;
        this.zYD7SXW6 = textView;
        this.xINpNt2d = progressBar;
    }

    public static O5Z56VT6 eszJ2B0a(View view) {
        int i10 = N1vNRFSd.iv_bank_icon;
        ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i10 = N1vNRFSd.polling_timer;
            TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                i10 = N1vNRFSd.progress;
                ProgressBar progressBar = (ProgressBar) AAnYcst.eszJ2B0a(view, i10);
                if (progressBar != null) {
                    return new O5Z56VT6(frameLayout, imageView, frameLayout, textView, progressBar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.njNibPNp;
    }
}
