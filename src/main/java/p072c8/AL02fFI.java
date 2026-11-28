package p072c8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.contactDiscovery.common.PBFastScrollerLinearLayout;
import qxqs40.AAnYcst;
import qxqs40.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AL02fFI implements MY3jR {
    public final LNd998w bBHqyf;
    public final RecyclerView ca3iT;
    public final LinearLayout dNE3s;
    public final AppCompatTextView fdmP9GD;
    public final LinearLayout gmzPK;
    public final LottieAnimationView i2VlO;
    public final CoordinatorLayout njNibPNp;
    public final TextView pz7TsV;
    public final AppCompatTextView vo5p9AUA;
    public final N1vNRFSd vskcqLTQ;
    public final PBFastScrollerLinearLayout xINpNt2d;
    public final VI3TfJlk zYD7SXW6;
    public final ConstraintLayout zigsCJW;

    public AL02fFI(CoordinatorLayout coordinatorLayout, AppCompatTextView appCompatTextView, LinearLayout linearLayout, VI3TfJlk vI3TfJlk, PBFastScrollerLinearLayout pBFastScrollerLinearLayout, AppCompatTextView appCompatTextView2, N1vNRFSd n1vNRFSd, TextView textView, LinearLayout linearLayout2, LottieAnimationView lottieAnimationView, ConstraintLayout constraintLayout, RecyclerView recyclerView, LNd998w lNd998w) {
        this.njNibPNp = coordinatorLayout;
        this.vo5p9AUA = appCompatTextView;
        this.gmzPK = linearLayout;
        this.zYD7SXW6 = vI3TfJlk;
        this.xINpNt2d = pBFastScrollerLinearLayout;
        this.fdmP9GD = appCompatTextView2;
        this.vskcqLTQ = n1vNRFSd;
        this.pz7TsV = textView;
        this.dNE3s = linearLayout2;
        this.i2VlO = lottieAnimationView;
        this.zigsCJW = constraintLayout;
        this.ca3iT = recyclerView;
        this.bBHqyf = lNd998w;
    }

    public static AL02fFI aXYSYCVY(LayoutInflater layoutInflater) {
        return eLbhX59K(layoutInflater, null, false);
    }

    public static AL02fFI eLbhX59K(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(YcaGN.activity_contact_search, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return zDWsfFRp(viewInflate);
    }

    public static AL02fFI zDWsfFRp(View view) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        View viewEszJ2B0a3;
        int i10 = QLaNltKD.button_allow;
        AppCompatTextView appCompatTextView = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
        if (appCompatTextView != null) {
            i10 = QLaNltKD.content;
            LinearLayout linearLayout = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
            if (linearLayout != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(view, (i10 = QLaNltKD.header))) != null) {
                VI3TfJlk vI3TfJlkAXYSYCVY = VI3TfJlk.aXYSYCVY(viewEszJ2B0a);
                i10 = QLaNltKD.index_bar;
                PBFastScrollerLinearLayout pBFastScrollerLinearLayout = (PBFastScrollerLinearLayout) AAnYcst.eszJ2B0a(view, i10);
                if (pBFastScrollerLinearLayout != null) {
                    i10 = QLaNltKD.index_preview;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) AAnYcst.eszJ2B0a(view, i10);
                    if (appCompatTextView2 != null && (viewEszJ2B0a2 = AAnYcst.eszJ2B0a(view, (i10 = QLaNltKD.lyt_permission))) != null) {
                        N1vNRFSd n1vNRFSdAXYSYCVY = N1vNRFSd.aXYSYCVY(viewEszJ2B0a2);
                        i10 = QLaNltKD.payTv;
                        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
                        if (textView != null) {
                            i10 = QLaNltKD.proceedBtn;
                            LinearLayout linearLayout2 = (LinearLayout) AAnYcst.eszJ2B0a(view, i10);
                            if (linearLayout2 != null) {
                                i10 = QLaNltKD.proceedLoader;
                                LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
                                if (lottieAnimationView != null) {
                                    i10 = QLaNltKD.rootView;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
                                    if (constraintLayout != null) {
                                        i10 = QLaNltKD.rv_search_list;
                                        RecyclerView recyclerView = (RecyclerView) AAnYcst.eszJ2B0a(view, i10);
                                        if (recyclerView != null && (viewEszJ2B0a3 = AAnYcst.eszJ2B0a(view, (i10 = QLaNltKD.shimmer))) != null) {
                                            return new AL02fFI((CoordinatorLayout) view, appCompatTextView, linearLayout, vI3TfJlkAXYSYCVY, pBFastScrollerLinearLayout, appCompatTextView2, n1vNRFSdAXYSYCVY, textView, linearLayout2, lottieAnimationView, constraintLayout, recyclerView, LNd998w.eszJ2B0a(viewEszJ2B0a3));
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
