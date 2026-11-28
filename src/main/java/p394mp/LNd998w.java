package p394mp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.paytm.utility.RoboTextView;
import p363lp.N1vNRFSd;
import p363lp.XbU7b;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LNd998w implements MY3jR {
    public final RoboTextView fdmP9GD;
    public final RoboTextView gmzPK;
    public final LinearLayout njNibPNp;
    public final RoboTextView vo5p9AUA;
    public final LinearLayout xINpNt2d;
    public final RoboTextView zYD7SXW6;

    public LNd998w(LinearLayout linearLayout, RoboTextView roboTextView, RoboTextView roboTextView2, RoboTextView roboTextView3, LinearLayout linearLayout2, RoboTextView roboTextView4) {
        this.njNibPNp = linearLayout;
        this.vo5p9AUA = roboTextView;
        this.gmzPK = roboTextView2;
        this.zYD7SXW6 = roboTextView3;
        this.xINpNt2d = linearLayout2;
        this.fdmP9GD = roboTextView4;
    }

    public static LNd998w eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(XbU7b.bottom_sheet_upi_plugin_zero_account_caution, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    public static LNd998w eszJ2B0a(View view) {
        int i10 = N1vNRFSd.heading;
        RoboTextView roboTextView = (RoboTextView) AAnYcst.eszJ2B0a(view, i10);
        if (roboTextView != null) {
            i10 = N1vNRFSd.illDoItLater;
            RoboTextView roboTextView2 = (RoboTextView) AAnYcst.eszJ2B0a(view, i10);
            if (roboTextView2 != null) {
                i10 = N1vNRFSd.linkBankNow;
                RoboTextView roboTextView3 = (RoboTextView) AAnYcst.eszJ2B0a(view, i10);
                if (roboTextView3 != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    i10 = N1vNRFSd.subHeading;
                    RoboTextView roboTextView4 = (RoboTextView) AAnYcst.eszJ2B0a(view, i10);
                    if (roboTextView4 != null) {
                        return new LNd998w(linearLayout, roboTextView, roboTextView2, roboTextView3, linearLayout, roboTextView4);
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
