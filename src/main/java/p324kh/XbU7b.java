package p324kh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import net.one97.paytm.passbook.U080F;
import net.one97.paytm.passbook.VI3TfJlk;
import net.one97.paytm.passbook.utility.PbCancellableChip;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XbU7b implements MY3jR {
    public final ConstraintLayout njNibPNp;
    public final PbCancellableChip vo5p9AUA;

    public XbU7b(ConstraintLayout constraintLayout, PbCancellableChip pbCancellableChip) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = pbCancellableChip;
    }

    public static XbU7b eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(VI3TfJlk.pb_item_transaction_filter_chip, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static XbU7b eszJ2B0a(View view) {
        int i10 = U080F.chip;
        PbCancellableChip pbCancellableChip = (PbCancellableChip) AAnYcst.eszJ2B0a(view, i10);
        if (pbCancellableChip != null) {
            return new XbU7b((ConstraintLayout) view, pbCancellableChip);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
