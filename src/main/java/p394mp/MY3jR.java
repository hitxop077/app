package p394mp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import p363lp.N1vNRFSd;
import p363lp.XbU7b;
import qxqs40.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR implements qxqs40.MY3jR {
    public final TextView dNE3s;
    public final AppCompatImageView fdmP9GD;
    public final RecyclerView gmzPK;
    public final ConstraintLayout njNibPNp;
    public final TextView pz7TsV;
    public final TextView vo5p9AUA;
    public final LottieAnimationView vskcqLTQ;
    public final ConstraintLayout xINpNt2d;
    public final TextView zYD7SXW6;

    public MY3jR(ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView, TextView textView2, ConstraintLayout constraintLayout2, AppCompatImageView appCompatImageView, LottieAnimationView lottieAnimationView, TextView textView3, TextView textView4) {
        this.njNibPNp = constraintLayout;
        this.vo5p9AUA = textView;
        this.gmzPK = recyclerView;
        this.zYD7SXW6 = textView2;
        this.xINpNt2d = constraintLayout2;
        this.fdmP9GD = appCompatImageView;
        this.vskcqLTQ = lottieAnimationView;
        this.pz7TsV = textView3;
        this.dNE3s = textView4;
    }

    public static MY3jR eLbhX59K(LayoutInflater layoutInflater) {
        return zDWsfFRp(layoutInflater, null, false);
    }

    public static MY3jR eszJ2B0a(View view) {
        int i10 = N1vNRFSd.defaultBankHeaderTV;
        TextView textView = (TextView) AAnYcst.eszJ2B0a(view, i10);
        if (textView != null) {
            i10 = N1vNRFSd.defaultBankRecyclerView;
            RecyclerView recyclerView = (RecyclerView) AAnYcst.eszJ2B0a(view, i10);
            if (recyclerView != null) {
                i10 = N1vNRFSd.defaultBankSubHeaderTV;
                TextView textView2 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                if (textView2 != null) {
                    i10 = N1vNRFSd.layoutUpiLogo;
                    ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(view, i10);
                    if (constraintLayout != null) {
                        i10 = N1vNRFSd.logoUpiPowered;
                        AppCompatImageView appCompatImageView = (AppCompatImageView) AAnYcst.eszJ2B0a(view, i10);
                        if (appCompatImageView != null) {
                            i10 = N1vNRFSd.progress;
                            LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(view, i10);
                            if (lottieAnimationView != null) {
                                i10 = N1vNRFSd.setPinLaterTV;
                                TextView textView3 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                if (textView3 != null) {
                                    i10 = N1vNRFSd.setUPIpinTV;
                                    TextView textView4 = (TextView) AAnYcst.eszJ2B0a(view, i10);
                                    if (textView4 != null) {
                                        return new MY3jR((ConstraintLayout) view, textView, recyclerView, textView2, constraintLayout, appCompatImageView, lottieAnimationView, textView3, textView4);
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

    public static MY3jR zDWsfFRp(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        View viewInflate = layoutInflater.inflate(XbU7b.activity_upi_plugin_default_bank_account, viewGroup, false);
        if (z10) {
            viewGroup.addView(viewInflate);
        }
        return eszJ2B0a(viewInflate);
    }

    @Override // qxqs40.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.njNibPNp;
    }
}
