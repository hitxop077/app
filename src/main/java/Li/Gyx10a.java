package Li;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Gyx10a implements qxqs40.MY3jR {
    public final ConstraintLayout gmzPK;
    public final ConstraintLayout njNibPNp;
    public final RecyclerView vo5p9AUA;
    public final ImageView zYD7SXW6;

    public Gyx10a(ConstraintLayout constraintLayout, RecyclerView recyclerView, ConstraintLayout constraintLayout2, ImageView imageView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = recyclerView;
        this.gmzPK = constraintLayout2;
        this.zYD7SXW6 = imageView;
    }

    public static Gyx10a eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.phoenix.JmXmcSi.ph5_phoenix_menu_dialog_layout, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Gyx10a eszJ2B0a(View view) {
        int i10 = net.one97.paytm.phoenix.AXWzg4r.recyclerView;
        RecyclerView recyclerView = (RecyclerView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (recyclerView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i11 = net.one97.paytm.phoenix.AXWzg4r.triangle;
            ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i11);
            if (imageView != null) {
                return new Gyx10a(constraintLayout, recyclerView, constraintLayout, imageView);
            }
            i10 = i11;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
