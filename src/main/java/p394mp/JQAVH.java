package p394mp;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class JQAVH implements MY3jR {
    public final ImageView fdmP9GD;
    public final NUIvmoc gmzPK;
    public final ConstraintLayout njNibPNp;
    public final ConstraintLayout vo5p9AUA;
    public final View vskcqLTQ;
    public final PGzD6265 xINpNt2d;
    public final RecyclerView zYD7SXW6;

    public JQAVH(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, NUIvmoc nUIvmoc, RecyclerView recyclerView, PGzD6265 pGzD6265, ImageView imageView, View view) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = constraintLayout2;
        this.gmzPK = nUIvmoc;
        this.zYD7SXW6 = recyclerView;
        this.xINpNt2d = pGzD6265;
        this.fdmP9GD = imageView;
        this.vskcqLTQ = view;
    }

    public static JQAVH eszJ2B0a(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        View viewEszJ2B0a3;
        int i10 = N1vNRFSd.accountOpenContainer;
        ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
        if (constraintLayout != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.accountSwitch))) != null) {
            NUIvmoc nUIvmocEszJ2B0a = NUIvmoc.eszJ2B0a(viewEszJ2B0a);
            i10 = N1vNRFSd.favBanksRecycler;
            RecyclerView recyclerView = (RecyclerView) AAnYcst.eszJ2B0a(view, i10);
            if (recyclerView != null && (viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.helpButton))) != null) {
                PGzD6265 pGzD6265EszJ2B0a = PGzD6265.eszJ2B0a(viewEszJ2B0a2);
                i10 = N1vNRFSd.ppbl_banner;
                ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
                if (imageView != null && (viewEszJ2B0a3 = AAnYcst.eszJ2B0a(view, (i10 = N1vNRFSd.separator1))) != null) {
                    return new JQAVH((ConstraintLayout) view, constraintLayout, nUIvmocEszJ2B0a, recyclerView, pGzD6265EszJ2B0a, imageView, viewEszJ2B0a3);
                }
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
