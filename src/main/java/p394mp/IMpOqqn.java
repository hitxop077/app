package p394mp;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class IMpOqqn implements MY3jR {
    public final TextView gmzPK;
    public final RelativeLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final TextView zYD7SXW6;

    public IMpOqqn(RelativeLayout relativeLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = textView;
        this.zYD7SXW6 = textView2;
    }

    public static IMpOqqn eszJ2B0a(View view) {
        int i10 = N1vNRFSd.ivErrorImage;
        ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = N1vNRFSd.tvErrorMsg;
            TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                i10 = N1vNRFSd.tvRetry;
                TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                if (textView2 != null) {
                    return new IMpOqqn((RelativeLayout) view, imageView, textView, textView2);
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
