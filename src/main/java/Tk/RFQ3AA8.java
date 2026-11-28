package Tk;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 implements qxqs40.MY3jR {
    public final LinearLayout gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ConstraintLayout vo5p9AUA;
    public final TextView zYD7SXW6;

    public RFQ3AA8(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, LinearLayout linearLayout, TextView textView) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
        this.gmzPK = linearLayout;
        this.zYD7SXW6 = textView;
    }

    public static RFQ3AA8 eszJ2B0a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = Sk.N1vNRFSd.ctasMi;
        LinearLayout linearLayout = (LinearLayout) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (linearLayout != null) {
            i10 = Sk.N1vNRFSd.metaLabelTv;
            TextView textView = (TextView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
            if (textView != null) {
                return new RFQ3AA8(constraintLayout, constraintLayout, linearLayout, textView);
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
