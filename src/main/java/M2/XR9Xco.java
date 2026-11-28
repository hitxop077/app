package M2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class XR9Xco implements qxqs40.MY3jR {
    public final TextView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ShimmerFrameLayout vo5p9AUA;

    public XR9Xco(ConstraintLayout constraintLayout, ShimmerFrameLayout shimmerFrameLayout, TextView textView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = shimmerFrameLayout;
        this.gmzPK = textView;
    }

    public static XR9Xco eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(com.paytm.android.chat.Jg4Z0Io9.chat_layout_shimmer_textview, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static XR9Xco eszJ2B0a(View view) {
        int i10 = com.paytm.android.chat.JmXmcSi.shimmertxtDynamic1;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (shimmerFrameLayout != null) {
            i10 = com.paytm.android.chat.JmXmcSi.txtDynamic1;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                return new XR9Xco((ConstraintLayout) view, shimmerFrameLayout, textView);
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
