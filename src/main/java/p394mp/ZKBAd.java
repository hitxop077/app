package p394mp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import p363lp.N1vNRFSd;
import p363lp.XbU7b;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class ZKBAd implements MY3jR {
    public final TextView fdmP9GD;
    public final RelativeLayout gmzPK;
    public final LinearLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final View xINpNt2d;
    public final LinearLayout zYD7SXW6;

    public ZKBAd(LinearLayout linearLayout, ImageView imageView, RelativeLayout relativeLayout, LinearLayout linearLayout2, View view, TextView textView) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = relativeLayout;
        this.zYD7SXW6 = linearLayout2;
        this.xINpNt2d = view;
        this.fdmP9GD = textView;
    }

    public static ZKBAd eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(XbU7b.upi_plugin_lap_other, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static ZKBAd eszJ2B0a(View view) {
        int i10 = N1vNRFSd.iv_bank_icon;
        ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = N1vNRFSd.iv_layout;
            RelativeLayout relativeLayout = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
            if (relativeLayout != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                i10 = N1vNRFSd.rvItemDivider;
                View viewEszJ2B0a = AAnYcst.eszJ2B0a(view, i10);
                if (viewEszJ2B0a != null) {
                    i10 = N1vNRFSd.tv_bank_name;
                    TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                    if (textView != null) {
                        return new ZKBAd(linearLayout, imageView, relativeLayout, linearLayout, viewEszJ2B0a, textView);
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
