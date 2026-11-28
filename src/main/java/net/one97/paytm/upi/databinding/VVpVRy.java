package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class VVpVRy implements qxqs40.MY3jR {
    public final RecyclerView gmzPK;
    public final LinearLayout njNibPNp;
    public final ImageView vo5p9AUA;
    public final RecyclerView zYD7SXW6;

    public VVpVRy(LinearLayout linearLayout, ImageView imageView, RecyclerView recyclerView, RecyclerView recyclerView2) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = recyclerView;
        this.zYD7SXW6 = recyclerView2;
    }

    public static VVpVRy eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.closeButton;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.firstFortnightRecyclerView;
            RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (recyclerView != null) {
                i10 = net.one97.paytm.upi.Bv3FS.secondFortnightRecyclerView;
                RecyclerView recyclerView2 = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
                if (recyclerView2 != null) {
                    return new VVpVRy((LinearLayout) view, imageView, recyclerView, recyclerView2);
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
