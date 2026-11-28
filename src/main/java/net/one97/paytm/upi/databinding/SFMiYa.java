package net.one97.paytm.upi.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class SFMiYa implements qxqs40.MY3jR {
    public final RecyclerView gmzPK;
    public final LinearLayout njNibPNp;
    public final ImageView vo5p9AUA;

    public SFMiYa(LinearLayout linearLayout, ImageView imageView, RecyclerView recyclerView) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = recyclerView;
    }

    public static SFMiYa eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.closeButton;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.paymentDayRecyclerView;
            RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (recyclerView != null) {
                return new SFMiYa((LinearLayout) view, imageView, recyclerView);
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
