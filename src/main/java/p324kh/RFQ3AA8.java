package p324kh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import net.one97.paytm.passbook.VI3TfJlk;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 implements MY3jR {
    public final ComposeView njNibPNp;
    public final ComposeView vo5p9AUA;

    public RFQ3AA8(ComposeView composeView, ComposeView composeView2) {
        this.njNibPNp = composeView;
        this.vo5p9AUA = composeView2;
    }

    public static RFQ3AA8 eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(VI3TfJlk.pass_payment_history_item_compose, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static RFQ3AA8 eszJ2B0a(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        ComposeView composeView = (ComposeView) view;
        return new RFQ3AA8(composeView, composeView);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ComposeView getRoot() {
        return this.njNibPNp;
    }
}
