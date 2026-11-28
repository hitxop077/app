package p619u8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p498q8.GU39Hcg;
import p498q8.W7Cnq5;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 implements MY3jR {
    public final TextView fdmP9GD;
    public final Bv3FS gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final TextView vskcqLTQ;
    public final TextView xINpNt2d;
    public final TextView zYD7SXW6;

    public RFQ3AA8(ConstraintLayout constraintLayout, ImageView imageView, Bv3FS bv3FS, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = bv3FS;
        this.zYD7SXW6 = textView;
        this.xINpNt2d = textView2;
        this.fdmP9GD = textView3;
        this.vskcqLTQ = textView4;
    }

    public static RFQ3AA8 eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static RFQ3AA8 eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = W7Cnq5.ivLogoutIcon;
        ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = W7Cnq5.toolbar))) != null) {
            Bv3FS bv3FSEszJ2B0a = Bv3FS.eszJ2B0a(viewEszJ2B0a);
            i10 = W7Cnq5.tvButtonLogoutClose;
            TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                i10 = W7Cnq5.tvButtonLogoutLogin;
                TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                if (textView2 != null) {
                    i10 = W7Cnq5.tvLoginSubTitle;
                    TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                    if (textView3 != null) {
                        i10 = W7Cnq5.tvLoginTitle;
                        TextView textView4 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                        if (textView4 != null) {
                            return new RFQ3AA8((ConstraintLayout) view, imageView, bv3FSEszJ2B0a, textView, textView2, textView3, textView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    public static RFQ3AA8 zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(GU39Hcg.activity_logout, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
