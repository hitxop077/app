package p394mp;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class ItX6BnZf implements MY3jR {
    public final XR9Xco gmzPK;
    public final RelativeLayout njNibPNp;
    public final H8UuVVi vo5p9AUA;
    public final RecyclerView xINpNt2d;
    public final LksRT6 zYD7SXW6;

    public ItX6BnZf(RelativeLayout relativeLayout, H8UuVVi h8UuVVi, XR9Xco xR9Xco, LksRT6 lksRT6, RecyclerView recyclerView) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = h8UuVVi;
        this.gmzPK = xR9Xco;
        this.zYD7SXW6 = lksRT6;
        this.xINpNt2d = recyclerView;
    }

    public static ItX6BnZf eszJ2B0a(View view) {
        int i10 = N1vNRFSd.ifscContainer;
        View viewEszJ2B0a = AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a != null) {
            H8UuVVi h8UuVViEszJ2B0a = H8UuVVi.eszJ2B0a(viewEszJ2B0a);
            i10 = N1vNRFSd.lapEmptyContainer;
            View viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, i10);
            if (viewEszJ2B0a2 != null) {
                XR9Xco xR9XcoEszJ2B0a = XR9Xco.eszJ2B0a(viewEszJ2B0a2);
                i10 = N1vNRFSd.lapLottieLoader;
                View viewEszJ2B0a3 = AAnYcst.eszJ2B0a(view, i10);
                if (viewEszJ2B0a3 != null) {
                    LksRT6 lksRT6EszJ2B0a = LksRT6.eszJ2B0a(viewEszJ2B0a3);
                    i10 = N1vNRFSd.rvLap;
                    RecyclerView recyclerView = (RecyclerView) AAnYcst.eszJ2B0a(view, i10);
                    if (recyclerView != null) {
                        return new ItX6BnZf((RelativeLayout) view, h8UuVViEszJ2B0a, xR9XcoEszJ2B0a, lksRT6EszJ2B0a, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
