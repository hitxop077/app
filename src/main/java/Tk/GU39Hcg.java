package Tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GU39Hcg implements qxqs40.MY3jR {
    public final ImageView gmzPK;
    public final LinearLayout njNibPNp;
    public final LinearLayout vo5p9AUA;

    public GU39Hcg(LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = linearLayout2;
        this.gmzPK = imageView;
    }

    public static GU39Hcg eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Sk.XbU7b.layout_bottom_logos, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static GU39Hcg eszJ2B0a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i10 = Sk.N1vNRFSd.ivUpiLogoPostTxnImg;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            return new GU39Hcg(linearLayout, linearLayout, imageView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
