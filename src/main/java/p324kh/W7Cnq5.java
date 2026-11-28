package p324kh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class W7Cnq5 implements MY3jR {
    public final HicDZW gmzPK;
    public final ConstraintLayout njNibPNp;
    public final HicDZW vo5p9AUA;
    public final View zYD7SXW6;

    public W7Cnq5(ConstraintLayout constraintLayout, HicDZW hicDZW, HicDZW hicDZW2, View view) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = hicDZW;
        this.gmzPK = hicDZW2;
        this.zYD7SXW6 = view;
    }

    public static W7Cnq5 eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(VI3TfJlk.pb_layout_subfilter_amount_item, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static W7Cnq5 eszJ2B0a(View view) {
        int i10 = U080F.et_max_amount;
        View viewEszJ2B0a = AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a != null) {
            HicDZW hicDZWEszJ2B0a = HicDZW.eszJ2B0a(viewEszJ2B0a);
            int i11 = U080F.et_min_amount;
            View viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, i11);
            if (viewEszJ2B0a2 != null) {
                HicDZW hicDZWEszJ2B0a2 = HicDZW.eszJ2B0a(viewEszJ2B0a2);
                int i12 = U080F.view_global_error;
                View viewEszJ2B0a3 = AAnYcst.eszJ2B0a(view, i12);
                if (viewEszJ2B0a3 != null) {
                    return new W7Cnq5((ConstraintLayout) view, hicDZWEszJ2B0a, hicDZWEszJ2B0a2, viewEszJ2B0a3);
                }
                i10 = i12;
            } else {
                i10 = i11;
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
