package Tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import net.one97.paytm.postpaymentsdk.view.custom.MandatePrimaryCard;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Lx1jI implements qxqs40.MY3jR {
    public final MandatePrimaryCard gmzPK;
    public final FrameLayout njNibPNp;
    public final FrameLayout vo5p9AUA;

    public Lx1jI(FrameLayout frameLayout, FrameLayout frameLayout2, MandatePrimaryCard mandatePrimaryCard) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = frameLayout2;
        this.gmzPK = mandatePrimaryCard;
    }

    public static Lx1jI eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Sk.XbU7b.layout_mandate_pc, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Lx1jI eszJ2B0a(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i10 = Sk.N1vNRFSd.mandatePrimaryCv;
        MandatePrimaryCard mandatePrimaryCard = (MandatePrimaryCard) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (mandatePrimaryCard != null) {
            return new Lx1jI(frameLayout, frameLayout, mandatePrimaryCard);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.njNibPNp;
    }
}
