package Tk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import net.one97.paytm.postpaymentsdk.view.custom.MinimalisticPrimaryCard;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Bv3FS implements qxqs40.MY3jR {
    public final MinimalisticPrimaryCard gmzPK;
    public final FrameLayout njNibPNp;
    public final FrameLayout vo5p9AUA;

    public Bv3FS(FrameLayout frameLayout, FrameLayout frameLayout2, MinimalisticPrimaryCard minimalisticPrimaryCard) {
        this.njNibPNp = frameLayout;
        this.vo5p9AUA = frameLayout2;
        this.gmzPK = minimalisticPrimaryCard;
    }

    public static Bv3FS eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(Sk.XbU7b.layout_minimalistic_pc, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static Bv3FS eszJ2B0a(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i10 = Sk.N1vNRFSd.minimilisticCv;
        MinimalisticPrimaryCard minimalisticPrimaryCard = (MinimalisticPrimaryCard) qxqs40.AAnYcst.eszJ2B0a(view, i10);
        if (minimalisticPrimaryCard != null) {
            return new Bv3FS(frameLayout, frameLayout, minimalisticPrimaryCard);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.njNibPNp;
    }
}
