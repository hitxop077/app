package Tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import net.one97.paytm.postpaymentsdk.view.custom.PrimaryCardView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class VVpVRy implements qxqs40.MY3jR {
    public final PrimaryCardView gmzPK;
    public final FrameLayout njNibPNp;
    public final FrameLayout vo5p9AUA;

    public VVpVRy(FrameLayout frameLayout, FrameLayout frameLayout2, PrimaryCardView primaryCardView) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = frameLayout2;
        this.gmzPK = primaryCardView;
    }

    public static VVpVRy eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Sk.XbU7b.layout_primary_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static VVpVRy eszJ2B0a(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i10 = Sk.N1vNRFSd.primaryCv;
        PrimaryCardView primaryCardView = (PrimaryCardView) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (primaryCardView != null) {
            return new VVpVRy(frameLayout, frameLayout, primaryCardView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.njNibPNp;
    }
}
