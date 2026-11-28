package p394mp;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 implements MY3jR {
    public final O5Z56VT6 gmzPK;
    public final ConstraintLayout njNibPNp;
    public final AppCompatTextView vo5p9AUA;

    public RFQ3AA8(ConstraintLayout constraintLayout, AppCompatTextView appCompatTextView, O5Z56VT6 o5z56vt6) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = appCompatTextView;
        this.gmzPK = o5z56vt6;
    }

    public static RFQ3AA8 eszJ2B0a(View view) {
        View viewEszJ2B0a;
        int i10 = N1vNRFSd.progress_message_tv;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatTextView == null || (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.progress_view))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
        }
        return new RFQ3AA8((ConstraintLayout) view, appCompatTextView, O5Z56VT6.eszJ2B0a(viewEszJ2B0a));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
