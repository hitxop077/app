package net.one97.paytm.upi.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class H8UuVVi implements qxqs40.MY3jR {
    public final TextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ImageView vo5p9AUA;

    public H8UuVVi(ConstraintLayout constraintLayout, ImageView imageView, TextView textView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = imageView;
        this.gmzPK = textView;
    }

    public static H8UuVVi eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(net.one97.paytm.upi.SFMiYa.collect_unsupported_bank_item_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static H8UuVVi eszJ2B0a(View view) {
        int i10 = net.one97.paytm.upi.Bv3FS.bankImage;
        ImageView imageView = (ImageView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (imageView != null) {
            i10 = net.one97.paytm.upi.Bv3FS.bankName;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                return new H8UuVVi((ConstraintLayout) view, imageView, textView);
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
