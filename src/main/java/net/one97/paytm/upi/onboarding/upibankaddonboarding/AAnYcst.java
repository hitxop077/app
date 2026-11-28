package net.one97.paytm.upi.onboarding.upibankaddonboarding;

import android.R;
import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.FtRxP0tp;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import fc6oya3h.RFQ3AA8;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.SFMiYa;
import net.one97.paytm.upi.Bv3FS;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.onboarding.upibankaddonboarding.AAnYcst;
import net.one97.storefront.utils.SFConstants;
import p453oo.Lx1jI;
import p562sd.W7Cnq5;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 )2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lnet/one97/paytm/upi/onboarding/upibankaddonboarding/AAnYcst;", "Lsd/W7Cnq5;", "<init>", "()V", "", "kizXFy", "Landroid/app/Dialog;", "dialog", "", "style", "setupDialog", "(Landroid/app/Dialog;I)V", "Landroid/view/View;", SFConstants.VIEW, "awwDYus", "(Landroid/view/View;)V", "", "Lnet/one97/paytm/upi/onboarding/upibankaddonboarding/UpiBankAccountAddedViewModel$MY3jR;", "list", "eKMa02P", "(Landroid/view/View;Ljava/util/List;)V", "", "label", "ncaY0ovd", "(Ljava/lang/String;)V", "Lnet/one97/paytm/upi/onboarding/upibankaddonboarding/UpiBankAccountAddedViewModel;", "njNibPNp", "Lnet/one97/paytm/upi/onboarding/upibankaddonboarding/UpiBankAccountAddedViewModel;", "viewModel", "Loo/Lx1jI;", "vo5p9AUA", "Loo/Lx1jI;", "viewModelFactory", "Lcom/airbnb/lottie/LottieAnimationView;", "gmzPK", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieProgress", "Landroid/widget/TextView;", "zYD7SXW6", "Landroid/widget/TextView;", "exploreMoreServiceTextView", "xINpNt2d", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends W7Cnq5 {

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public LottieAnimationView lottieProgress;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public UpiBankAccountAddedViewModel viewModel;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Lx1jI viewModelFactory;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public TextView exploreMoreServiceTextView;

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.upibankaddonboarding.AAnYcst$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(FragmentManager fragmentManager) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Fragment fragmentIQPti = fragmentManager.iQPti(AAnYcst.class.getSimpleName());
            if (fragmentIQPti == null) {
                new AAnYcst().show(fragmentManager, AAnYcst.class.getSimpleName());
            } else if (fragmentIQPti instanceof AAnYcst) {
                AAnYcst aAnYcst = (AAnYcst) fragmentIQPti;
                if (aAnYcst.isVisible()) {
                    aAnYcst.dismiss();
                }
            }
        }

        public Companion() {
        }
    }

    public static final void bPMWP(AAnYcst aAnYcst, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        TextView textView = null;
        LottieAnimationView lottieAnimationView = null;
        if (bool.booleanValue()) {
            TextView textView2 = aAnYcst.exploreMoreServiceTextView;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("exploreMoreServiceTextView");
                textView2 = null;
            }
            textView2.setVisibility(8);
            LottieAnimationView lottieAnimationView2 = aAnYcst.lottieProgress;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieProgress");
            } else {
                lottieAnimationView = lottieAnimationView2;
            }
            SFMiYa.aXYSYCVY(lottieAnimationView);
            return;
        }
        LottieAnimationView lottieAnimationView3 = aAnYcst.lottieProgress;
        if (lottieAnimationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieProgress");
            lottieAnimationView3 = null;
        }
        SFMiYa.eLbhX59K(lottieAnimationView3);
        TextView textView3 = aAnYcst.exploreMoreServiceTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreMoreServiceTextView");
        } else {
            textView = textView3;
        }
        textView.setVisibility(0);
    }

    public static final void cHqesYC(final AAnYcst aAnYcst, String str) {
        final TextView textView = aAnYcst.exploreMoreServiceTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("exploreMoreServiceTextView");
            textView = null;
        }
        textView.setText(str);
        textView.setOnClickListener(new View.OnClickListener() { // from class: oo.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AAnYcst.y2LsG(textView, aAnYcst, view);
            }
        });
    }

    public static final void eYV4OT(View view, String str) {
        ((TextView) view.findViewById(Bv3FS.heading)).setText(str);
    }

    public static final void k5jtefQd(AAnYcst aAnYcst, Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            aAnYcst.dismiss();
        }
    }

    private final void kizXFy() {
        Qq2TyU2J.eszJ2B0a(getActivity(), "bhim_upi", "upi_success_screen_load", "", "", "", "TPAP_UPI");
    }

    public static final Unit nZA6mbkU(AAnYcst aAnYcst, String deeplink, String label) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(label, "label");
        QChIE25g.zDWsfFRp().ivfTYNl().egsKh(aAnYcst.getActivity(), deeplink);
        aAnYcst.ncaY0ovd(label);
        aAnYcst.dismiss();
        return Unit.INSTANCE;
    }

    public static final void oTNo2(FragmentManager fragmentManager) {
        INSTANCE.eszJ2B0a(fragmentManager);
    }

    public static final void rVUZ0kT(AAnYcst aAnYcst, View view, List list) {
        aAnYcst.eKMa02P(view, list);
    }

    public static final void sxFvHXY(View view, String str) {
        ((TextView) view.findViewById(Bv3FS.offerText)).setText(str);
    }

    public static final void xdu68(View view, String str) {
        ((TextView) view.findViewById(Bv3FS.subHeading)).setText(str);
    }

    public static final void y2LsG(TextView textView, AAnYcst aAnYcst, View view) {
        QChIE25g.zDWsfFRp().ivfTYNl().kOOHmYh(textView.getContext());
        aAnYcst.dismiss();
    }

    public final void awwDYus(final View view) {
        UpiBankAccountAddedViewModel upiBankAccountAddedViewModel = null;
        p630uk.AAnYcst aAnYcstRjljd6i = Vj.MY3jR.rjljd6i(requireContext(), null);
        Intrinsics.checkNotNullExpressionValue(aAnYcstRjljd6i, "provideUpiRegistrationRepository(...)");
        Lx1jI lx1jI = new Lx1jI(aAnYcstRjljd6i);
        this.viewModelFactory = lx1jI;
        UpiBankAccountAddedViewModel upiBankAccountAddedViewModel2 = (UpiBankAccountAddedViewModel) FtRxP0tp.aXYSYCVY(this, lx1jI).eszJ2B0a(UpiBankAccountAddedViewModel.class);
        this.viewModel = upiBankAccountAddedViewModel2;
        if (upiBankAccountAddedViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            upiBankAccountAddedViewModel2 = null;
        }
        upiBankAccountAddedViewModel2.vY04b();
        UpiBankAccountAddedViewModel upiBankAccountAddedViewModel3 = this.viewModel;
        if (upiBankAccountAddedViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            upiBankAccountAddedViewModel3 = null;
        }
        upiBankAccountAddedViewModel3.getOfferText().observe(this, new RNKsLmd() { // from class: oo.AAnYcst
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                net.one97.paytm.upi.onboarding.upibankaddonboarding.AAnYcst.sxFvHXY(view, (String) obj);
            }
        });
        UpiBankAccountAddedViewModel upiBankAccountAddedViewModel4 = this.viewModel;
        if (upiBankAccountAddedViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            upiBankAccountAddedViewModel4 = null;
        }
        upiBankAccountAddedViewModel4.getHeadingText().observe(this, new RNKsLmd() { // from class: oo.RFQ3AA8
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AAnYcst.eYV4OT(view, (String) obj);
            }
        });
        UpiBankAccountAddedViewModel upiBankAccountAddedViewModel5 = this.viewModel;
        if (upiBankAccountAddedViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            upiBankAccountAddedViewModel5 = null;
        }
        upiBankAccountAddedViewModel5.getSubHeadingText().observe(this, new RNKsLmd() { // from class: oo.LNd998w
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AAnYcst.xdu68(view, (String) obj);
            }
        });
        UpiBankAccountAddedViewModel upiBankAccountAddedViewModel6 = this.viewModel;
        if (upiBankAccountAddedViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            upiBankAccountAddedViewModel6 = null;
        }
        upiBankAccountAddedViewModel6.getExploreMoreText().observe(this, new RNKsLmd() { // from class: oo.N1vNRFSd
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AAnYcst.cHqesYC(this.njNibPNp, (String) obj);
            }
        });
        UpiBankAccountAddedViewModel upiBankAccountAddedViewModel7 = this.viewModel;
        if (upiBankAccountAddedViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            upiBankAccountAddedViewModel7 = null;
        }
        upiBankAccountAddedViewModel7.getShowProgress().observe(this, new RNKsLmd() { // from class: oo.XbU7b
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AAnYcst.bPMWP(this.njNibPNp, (Boolean) obj);
            }
        });
        UpiBankAccountAddedViewModel upiBankAccountAddedViewModel8 = this.viewModel;
        if (upiBankAccountAddedViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            upiBankAccountAddedViewModel8 = null;
        }
        upiBankAccountAddedViewModel8.getOptionsList().observe(this, new RNKsLmd() { // from class: oo.W7Cnq5
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AAnYcst.rVUZ0kT(this.njNibPNp, view, (List) obj);
            }
        });
        UpiBankAccountAddedViewModel upiBankAccountAddedViewModel9 = this.viewModel;
        if (upiBankAccountAddedViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            upiBankAccountAddedViewModel = upiBankAccountAddedViewModel9;
        }
        upiBankAccountAddedViewModel.getDismissLiveData().observe(this, new RNKsLmd() { // from class: oo.GU39Hcg
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AAnYcst.k5jtefQd(this.njNibPNp, (Boolean) obj);
            }
        });
    }

    public final void eKMa02P(View view, List list) {
        kizXFy();
        if (list != null) {
            ((RecyclerView) view.findViewById(Bv3FS.optionsRecyclerView)).setAdapter(new MY3jR(list, new Function2() { // from class: oo.HicDZW
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AAnYcst.nZA6mbkU(this.njNibPNp, (String) obj, (String) obj2);
                }
            }));
        }
    }

    public final void ncaY0ovd(String label) {
        Qq2TyU2J.eszJ2B0a(getActivity(), "bhim_upi", "success_action_clicked", label, "", "", "TPAP_UPI");
    }

    @Override // androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public void setupDialog(Dialog dialog, int style) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        View viewInflate = LayoutInflater.from(getContext()).inflate(net.one97.paytm.upi.SFMiYa.fragment_bank_account_added, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        Object parent = viewInflate.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setBackgroundColor(RFQ3AA8.eLbhX59K(requireContext(), R.color.transparent));
        this.lottieProgress = (LottieAnimationView) viewInflate.findViewById(Bv3FS.loading_threedots_lav);
        this.exploreMoreServiceTextView = (TextView) viewInflate.findViewById(Bv3FS.exploreMoreServiceTextView);
        Intrinsics.checkNotNull(viewInflate);
        awwDYus(viewInflate);
        Qq2TyU2J.aXYSYCVY(getContext(), "upi_onb_v1", "screen_open", "", "", "", "/upi_onb_congrats", "paytm");
    }
}
