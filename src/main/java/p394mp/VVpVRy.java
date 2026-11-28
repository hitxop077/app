package p394mp;

import android.view.View;
import android.widget.RelativeLayout;
import p363lp.N1vNRFSd;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class VVpVRy implements MY3jR {
    public final RelativeLayout gmzPK;
    public final RelativeLayout njNibPNp;
    public final RelativeLayout vo5p9AUA;

    public VVpVRy(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3) {
        this.njNibPNp = relativeLayout;
        this.vo5p9AUA = relativeLayout2;
        this.gmzPK = relativeLayout3;
    }

    public static VVpVRy eszJ2B0a(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i10 = N1vNRFSd.rel_light_blue;
        RelativeLayout relativeLayout2 = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
        if (relativeLayout2 != null) {
            return new VVpVRy(relativeLayout, relativeLayout, relativeLayout2);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.njNibPNp;
    }
}
