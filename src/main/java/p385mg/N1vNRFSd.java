package p385mg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import net.one97.paytm.oauth.view.OTPPasteEditText;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class N1vNRFSd implements MY3jR {
    public final OTPPasteEditText fdmP9GD;
    public final OTPPasteEditText gmzPK;
    public final LinearLayout njNibPNp;
    public final LinearLayout pz7TsV;
    public final OTPPasteEditText vo5p9AUA;
    public final OTPPasteEditText vskcqLTQ;
    public final OTPPasteEditText xINpNt2d;
    public final OTPPasteEditText zYD7SXW6;

    public N1vNRFSd(LinearLayout linearLayout, OTPPasteEditText oTPPasteEditText, OTPPasteEditText oTPPasteEditText2, OTPPasteEditText oTPPasteEditText3, OTPPasteEditText oTPPasteEditText4, OTPPasteEditText oTPPasteEditText5, OTPPasteEditText oTPPasteEditText6, LinearLayout linearLayout2) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = oTPPasteEditText;
        this.gmzPK = oTPPasteEditText2;
        this.zYD7SXW6 = oTPPasteEditText3;
        this.xINpNt2d = oTPPasteEditText4;
        this.fdmP9GD = oTPPasteEditText5;
        this.vskcqLTQ = oTPPasteEditText6;
        this.pz7TsV = linearLayout2;
    }

    public static N1vNRFSd eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Gyx10a.e_otp_view, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static N1vNRFSd eszJ2B0a(View view) {
        int i10 = VI3TfJlk.editext1;
        OTPPasteEditText oTPPasteEditText = (OTPPasteEditText) AAnYcst.eszJ2B0a(view, i10);
        if (oTPPasteEditText != null) {
            i10 = VI3TfJlk.editext2;
            OTPPasteEditText oTPPasteEditText2 = (OTPPasteEditText) AAnYcst.eszJ2B0a(view, i10);
            if (oTPPasteEditText2 != null) {
                i10 = VI3TfJlk.editext3;
                OTPPasteEditText oTPPasteEditText3 = (OTPPasteEditText) AAnYcst.eszJ2B0a(view, i10);
                if (oTPPasteEditText3 != null) {
                    i10 = VI3TfJlk.editext4;
                    OTPPasteEditText oTPPasteEditText4 = (OTPPasteEditText) AAnYcst.eszJ2B0a(view, i10);
                    if (oTPPasteEditText4 != null) {
                        i10 = VI3TfJlk.editext5;
                        OTPPasteEditText oTPPasteEditText5 = (OTPPasteEditText) AAnYcst.eszJ2B0a(view, i10);
                        if (oTPPasteEditText5 != null) {
                            i10 = VI3TfJlk.editext6;
                            OTPPasteEditText oTPPasteEditText6 = (OTPPasteEditText) AAnYcst.eszJ2B0a(view, i10);
                            if (oTPPasteEditText6 != null) {
                                LinearLayout linearLayout = (LinearLayout) view;
                                return new N1vNRFSd(linearLayout, oTPPasteEditText, oTPPasteEditText2, oTPPasteEditText3, oTPPasteEditText4, oTPPasteEditText5, oTPPasteEditText6, linearLayout);
                            }
                        }
                    }
                }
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
