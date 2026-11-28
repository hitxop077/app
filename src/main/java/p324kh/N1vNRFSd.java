package p324kh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import net.one97.paytm.passbook.VI3TfJlk;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class N1vNRFSd implements MY3jR {
    public final LinearLayout njNibPNp;

    public N1vNRFSd(LinearLayout linearLayout) {
        this.njNibPNp = linearLayout;
    }

    public static N1vNRFSd eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(VI3TfJlk.pb_item_clear_all_filter_chip, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static N1vNRFSd eszJ2B0a(View view) {
        if (view != null) {
            return new N1vNRFSd((LinearLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.njNibPNp;
    }
}
