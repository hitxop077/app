package p072c8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.paytmbank.contactDiscovery.p2pwrapper.CircularImageViewWrapper;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class DrXCNOo9 implements MY3jR {
    public final TextView ca3iT;
    public final LNd998w dNE3s;
    public final RelativeLayout fdmP9GD;
    public final ImageView gmzPK;
    public final TextView i2VlO;
    public final CoordinatorLayout njNibPNp;
    public final RecyclerView pz7TsV;
    public final Q5YIo vo5p9AUA;
    public final RelativeLayout vskcqLTQ;
    public final ConstraintLayout xINpNt2d;
    public final CircularImageViewWrapper zYD7SXW6;
    public final TextView zigsCJW;

    public DrXCNOo9(CoordinatorLayout coordinatorLayout, Q5YIo q5YIo, ImageView imageView, CircularImageViewWrapper circularImageViewWrapper, ConstraintLayout constraintLayout, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, RecyclerView recyclerView, LNd998w lNd998w, TextView textView, TextView textView2, TextView textView3) {
        this.njNibPNp = coordinatorLayout;
        this.vo5p9AUA = q5YIo;
        this.gmzPK = imageView;
        this.zYD7SXW6 = circularImageViewWrapper;
        this.xINpNt2d = constraintLayout;
        this.fdmP9GD = relativeLayout;
        this.vskcqLTQ = relativeLayout2;
        this.pz7TsV = recyclerView;
        this.dNE3s = lNd998w;
        this.i2VlO = textView;
        this.zigsCJW = textView2;
        this.ca3iT = textView3;
    }

    public static DrXCNOo9 aXYSYCVY(LayoutInflater layoutInflater) {
        return eLbhX59K(layoutInflater, null, false);
    }

    public static DrXCNOo9 eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(YcaGN.activity_scan_search, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return zDWsfFRp(viewInflate);
    }

    public static DrXCNOo9 zDWsfFRp(View view) {
        View viewEszJ2B0a;
        int i10 = QLaNltKD.header;
        View viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, i10);
        if (viewEszJ2B0a2 != null) {
            Q5YIo q5YIoAXYSYCVY = Q5YIo.aXYSYCVY(viewEszJ2B0a2);
            i10 = QLaNltKD.ivLogo;
            ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(view, i10);
            if (imageView != null) {
                i10 = QLaNltKD.ivSearchMobileNumber;
                CircularImageViewWrapper circularImageViewWrapper = (CircularImageViewWrapper) AAnYcst.eszJ2B0a(view, i10);
                if (circularImageViewWrapper != null) {
                    i10 = QLaNltKD.layoutNewMobileNumber;
                    ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
                    if (constraintLayout != null) {
                        i10 = QLaNltKD.proceedBtn;
                        RelativeLayout relativeLayout = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
                        if (relativeLayout != null) {
                            i10 = QLaNltKD.rootView;
                            RelativeLayout relativeLayout2 = (RelativeLayout) AAnYcst.eszJ2B0a(view, i10);
                            if (relativeLayout2 != null) {
                                i10 = QLaNltKD.rv_search_list;
                                RecyclerView recyclerView = (RecyclerView) AAnYcst.eszJ2B0a(view, i10);
                                if (recyclerView != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = QLaNltKD.shimmer))) != null) {
                                    LNd998w lNd998wEszJ2B0a = LNd998w.eszJ2B0a(viewEszJ2B0a);
                                    i10 = QLaNltKD.tvSearchFullMobileNumber;
                                    TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                    if (textView != null) {
                                        i10 = QLaNltKD.tvSearchNo;
                                        TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                        if (textView2 != null) {
                                            i10 = QLaNltKD.tvSetMobileNumber;
                                            TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                            if (textView3 != null) {
                                                return new DrXCNOo9((CoordinatorLayout) view, q5YIoAXYSYCVY, imageView, circularImageViewWrapper, constraintLayout, relativeLayout, relativeLayout2, recyclerView, lNd998wEszJ2B0a, textView, textView2, textView3);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.njNibPNp;
    }
}
