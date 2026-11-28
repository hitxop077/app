package net.one97.paytm.pluginupi.accountlinking.multibank;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.multibank.MY3jR;
import net.one97.paytm.pluginupi.accountlinking.multibank.viewmodel.FetchBankAccountsViewModel;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.selectbank.data.models.UpiPluginLogoDisplayInfo;
import net.one97.storefront.utils.SFConstants;
import p363lp.GU39Hcg;
import p363lp.HicDZW;
import p363lp.LNd998w;
import p394mp.N1vNRFSd;
import p562sd.W7Cnq5;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010!\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u0003J\u001f\u0010'\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0002¢\u0006\u0004\b-\u0010\u0003J\u0017\u0010.\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u0010\u0003J\u000f\u00101\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u0010\u0003J\u000f\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\b2\u0010\u0003J\u000f\u00103\u001a\u00020\u0004H\u0002¢\u0006\u0004\b3\u0010\u0003R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u0016\u0010C\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010=¨\u0006H"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/multibank/MY3jR;", "Lsd/W7Cnq5;", "<init>", "()V", "", "initView", "zQo6G", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "xdu68", "", "errorCode", "message", "yhZm6", "(Ljava/lang/String;Ljava/lang/String;)V", "", "isLoading", "bPMWP", "(Z)V", "awwDYus", "rVUZ0kT", "(Ljava/lang/String;)V", "eYV4OT", "nZA6mbkU", "eKMa02P", "y2LsG", "Lmp/N1vNRFSd;", "njNibPNp", "Lmp/N1vNRFSd;", "viewBinding", "Lnet/one97/paytm/pluginupi/accountlinking/multibank/viewmodel/FetchBankAccountsViewModel;", "vo5p9AUA", "Lnet/one97/paytm/pluginupi/accountlinking/multibank/viewmodel/FetchBankAccountsViewModel;", "fetchBankAccountsViewModel", "gmzPK", "Ljava/lang/String;", "preferredPSP", "zYD7SXW6", "ifscList", "xINpNt2d", "Z", "isUserRestrictedForOB", "fdmP9GD", "screenName", "vskcqLTQ", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MY3jR extends W7Cnq5 {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public N1vNRFSd viewBinding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public FetchBankAccountsViewModel fetchBankAccountsViewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean isUserRestrictedForOB;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int pz7TsV = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String preferredPSP = "";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String ifscList = "";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String screenName = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends BottomSheetBehavior.W7Cnq5 {
        public final /* synthetic */ BottomSheetBehavior eszJ2B0a;

        public AAnYcst(BottomSheetBehavior bottomSheetBehavior) {
            this.eszJ2B0a = bottomSheetBehavior;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (i10 == 1) {
                this.eszJ2B0a.setState(3);
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.multibank.MY3jR$MY3jR, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MY3jR eszJ2B0a() {
            return new MY3jR();
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public RFQ3AA8(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    public static final Unit cHqesYC(MY3jR mY3jR, FetchBankAccountsViewModel.AAnYcst aAnYcst) {
        if (aAnYcst instanceof FetchBankAccountsViewModel.AAnYcst.C1863AAnYcst) {
            mY3jR.bPMWP(((FetchBankAccountsViewModel.AAnYcst.C1863AAnYcst) aAnYcst).eszJ2B0a());
        } else if (aAnYcst instanceof FetchBankAccountsViewModel.AAnYcst.RFQ3AA8) {
            mY3jR.awwDYus();
        } else if (aAnYcst instanceof FetchBankAccountsViewModel.AAnYcst.LNd998w) {
            mY3jR.bPMWP(false);
            Context context = mY3jR.getContext();
            if (context != null) {
                Gyx10a.eszJ2B0a.oFBLnx7(context);
            }
            mY3jR.eKMa02P();
        } else if (aAnYcst instanceof FetchBankAccountsViewModel.AAnYcst.MY3jR) {
            mY3jR.bPMWP(false);
            FetchBankAccountsViewModel.AAnYcst.MY3jR mY3jR2 = (FetchBankAccountsViewModel.AAnYcst.MY3jR) aAnYcst;
            mY3jR.yhZm6(mY3jR2.eszJ2B0a(), mY3jR2.aXYSYCVY());
        } else {
            mY3jR.awwDYus();
        }
        return Unit.INSTANCE;
    }

    private final void initView() {
        xdu68();
        N1vNRFSd n1vNRFSd = this.viewBinding;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            n1vNRFSd = null;
        }
        nZA6mbkU();
        TextView btnFetchAccountTryNow = n1vNRFSd.gmzPK;
        Intrinsics.checkNotNullExpressionValue(btnFetchAccountTryNow, "btnFetchAccountTryNow");
        ZKBAd.eszJ2B0a(btnFetchAccountTryNow);
        AppCompatImageView imgCross = n1vNRFSd.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(imgCross, "imgCross");
        ZKBAd.eszJ2B0a(imgCross);
        n1vNRFSd.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: mj.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MY3jR.ncaY0ovd(this.njNibPNp, view);
            }
        });
        n1vNRFSd.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: mj.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MY3jR.kizXFy(this.njNibPNp, view);
            }
        });
    }

    public static final void k5jtefQd(MY3jR mY3jR, View view) {
        mY3jR.y2LsG();
    }

    public static final void kizXFy(MY3jR mY3jR, View view) {
        mY3jR.y2LsG();
    }

    public static final void ncaY0ovd(MY3jR mY3jR, View view) {
        mY3jR.eYV4OT();
    }

    public static final void oTNo2(MY3jR mY3jR, View view) {
        mY3jR.eYV4OT();
    }

    public static final void sxFvHXY(MY3jR mY3jR, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        FrameLayout frameLayout = (FrameLayout) ((BottomSheetDialog) dialogInterface).findViewById(p363lp.N1vNRFSd.design_bottom_sheet);
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            Context context = mY3jR.getContext();
            if (context != null) {
                frameLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, p363lp.AAnYcst.transparent));
            }
            bottomSheetBehaviorFrom.setBottomSheetCallback(new AAnYcst(bottomSheetBehaviorFrom));
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setPeekHeight(200);
            bottomSheetBehaviorFrom.setHideable(true);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
    }

    public static final void verQq(MY3jR mY3jR, View view) {
        mY3jR.y2LsG();
    }

    private final void zQo6G() {
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            Boolean boolValueOf = activity != null ? Boolean.valueOf(activity.isFinishing()) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (!boolValueOf.booleanValue() && isAdded() && isVisible()) {
                dismissAllowingStateLoss();
            }
        }
    }

    public final void awwDYus() {
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            if (activity == null || !activity.isFinishing()) {
                FragmentActivity activity2 = getActivity();
                SignUpAddBankActivity signUpAddBankActivity = activity2 instanceof SignUpAddBankActivity ? (SignUpAddBankActivity) activity2 : null;
                if (signUpAddBankActivity != null) {
                    signUpAddBankActivity.jac3rpKK(this.preferredPSP);
                }
                zQo6G();
            }
        }
    }

    public final void bPMWP(boolean isLoading) {
        N1vNRFSd n1vNRFSd = null;
        if (isLoading) {
            N1vNRFSd n1vNRFSd2 = this.viewBinding;
            if (n1vNRFSd2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                n1vNRFSd = n1vNRFSd2;
            }
            SFMiYa.aXYSYCVY(n1vNRFSd.dNE3s);
            return;
        }
        N1vNRFSd n1vNRFSd3 = this.viewBinding;
        if (n1vNRFSd3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            n1vNRFSd = n1vNRFSd3;
        }
        SFMiYa.eLbhX59K(n1vNRFSd.dNE3s);
    }

    public final void eKMa02P() {
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            if (activity == null || !activity.isFinishing()) {
                FragmentActivity activity2 = getActivity();
                SignUpAddBankActivity signUpAddBankActivity = activity2 instanceof SignUpAddBankActivity ? (SignUpAddBankActivity) activity2 : null;
                if (signUpAddBankActivity != null) {
                    signUpAddBankActivity.xnFvJEz();
                }
                zQo6G();
            }
        }
    }

    public final void eYV4OT() {
        N1vNRFSd n1vNRFSd = this.viewBinding;
        FetchBankAccountsViewModel fetchBankAccountsViewModel = null;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            n1vNRFSd = null;
        }
        nZA6mbkU();
        AppCompatImageView ivMblCreateProfile = n1vNRFSd.vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(ivMblCreateProfile, "ivMblCreateProfile");
        ZKBAd.osx7Pl0E(ivMblCreateProfile);
        n1vNRFSd.vskcqLTQ.setImageResource(LNd998w.upi_fetching_bank);
        n1vNRFSd.xINpNt2d.setText(getString(GU39Hcg.upi_fetch_bank_accounts));
        n1vNRFSd.ca3iT.setText(getString(GU39Hcg.fetching_account_progress));
        TextView btnFetchAccountTryNow = n1vNRFSd.gmzPK;
        Intrinsics.checkNotNullExpressionValue(btnFetchAccountTryNow, "btnFetchAccountTryNow");
        ZKBAd.eszJ2B0a(btnFetchAccountTryNow);
        AppCompatImageView imgCross = n1vNRFSd.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(imgCross, "imgCross");
        ZKBAd.eszJ2B0a(imgCross);
        FetchBankAccountsViewModel fetchBankAccountsViewModel2 = this.fetchBankAccountsViewModel;
        if (fetchBankAccountsViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fetchBankAccountsViewModel");
        } else {
            fetchBankAccountsViewModel = fetchBankAccountsViewModel2;
        }
        fetchBankAccountsViewModel.mdZSo(this.preferredPSP, this.ifscList, this.screenName);
    }

    public final void nZA6mbkU() {
        UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo;
        Object objSupclA;
        try {
            List listMHsPVeZ1 = UpiGTMLoader.pv6OM().mHsPVeZ1();
            if (listMHsPVeZ1 == null) {
                listMHsPVeZ1 = null;
            }
            String displayName = Rj.RFQ3AA8.MBL_BOTTOM.getDisplayName();
            if (listMHsPVeZ1 == null) {
                upiPluginLogoDisplayInfo = null;
                break;
            }
            Iterator it2 = listMHsPVeZ1.iterator();
            do {
                if (!it2.hasNext()) {
                    upiPluginLogoDisplayInfo = null;
                    break;
                }
                upiPluginLogoDisplayInfo = (UpiPluginLogoDisplayInfo) it2.next();
            } while (!Intrinsics.areEqual(upiPluginLogoDisplayInfo.getScreen(), displayName));
            N1vNRFSd n1vNRFSd = this.viewBinding;
            if (n1vNRFSd == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                n1vNRFSd = null;
            }
            if (upiPluginLogoDisplayInfo != null) {
                if (upiPluginLogoDisplayInfo.getEnabled()) {
                    AppCompatImageView mblLogoUpiPowered = n1vNRFSd.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(mblLogoUpiPowered, "mblLogoUpiPowered");
                    ZKBAd.osx7Pl0E(mblLogoUpiPowered);
                    VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                    Context context = n1vNRFSd.pz7TsV.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.MY3jR.C1237MY3jR.oZuW0(mY3jR.eszJ2B0a(context), "TPAP_UPI", null, 2, null), upiPluginLogoDisplayInfo.getImageLogoUrl(), null, 2, null);
                    int i10 = LNd998w.plugin_logo_powered_by_upi;
                    objSupclA = VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), n1vNRFSd.pz7TsV, null, 2, null);
                } else {
                    AppCompatImageView mblLogoUpiPowered2 = n1vNRFSd.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(mblLogoUpiPowered2, "mblLogoUpiPowered");
                    ZKBAd.eszJ2B0a(mblLogoUpiPowered2);
                    objSupclA = Unit.INSTANCE;
                }
                if (objSupclA != null) {
                    return;
                }
            }
            AppCompatImageView mblLogoUpiPowered3 = n1vNRFSd.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(mblLogoUpiPowered3, "mblLogoUpiPowered");
            ZKBAd.osx7Pl0E(mblLogoUpiPowered3);
            n1vNRFSd.pz7TsV.setImageResource(LNd998w.plugin_logo_powered_by_upi);
            Unit unit = Unit.INSTANCE;
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("Exception >>>>", e10.getMessage());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 2001 || resultCode == -1) {
            return;
        }
        y2LsG();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        Qq2TyU2J.aXYSYCVY(getContext(), "mt_onb_new_v1_onb", "back_button_clicked", "", "", "", "/fetching_bank_account_half_screen_timer", "TPAP_UPI");
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCancelable(false);
        if (getActivity() != null) {
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdELbhX59K = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(mY3jR, contextRequireContext, null, 2, null);
            oj.LNd998w.MY3jR mY3jR2 = p448oj.LNd998w.zDWsfFRp;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            p448oj.RFQ3AA8 rfq3aa8AXYSYCVY = oj.LNd998w.MY3jR.aXYSYCVY(mY3jR2, contextRequireContext2, null, 2, null);
            p420nk.MY3jR.C2134MY3jR c2134MY3jR = p420nk.MY3jR.eLbhX59K;
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            this.fetchBankAccountsViewModel = (FetchBankAccountsViewModel) new KpPYc30(this, new net.one97.paytm.pluginupi.accountlinking.multibank.viewmodel.MY3jR(n1vNRFSdELbhX59K, rfq3aa8AXYSYCVY, c2134MY3jR.eszJ2B0a(contextRequireContext3))).eszJ2B0a(FetchBankAccountsViewModel.class);
        }
        setStyle(0, HicDZW.MoneyTransferBottomSheetDialogStyle);
        Qq2TyU2J.aXYSYCVY(getContext(), "mt_onb_new_v1_onb", "screen_open", "", "", "", "/fetching_bank_account_half_screen_timer", "TPAP_UPI");
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: mj.XbU7b
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                MY3jR.sxFvHXY(this.eszJ2B0a, dialogInterface);
            }
        });
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        N1vNRFSd n1vNRFSdELbhX59K = N1vNRFSd.eLbhX59K(inflater, container, false);
        this.viewBinding = n1vNRFSdELbhX59K;
        if (n1vNRFSdELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            n1vNRFSdELbhX59K = null;
        }
        ConstraintLayout root = n1vNRFSdELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public final void rVUZ0kT(String errorCode) {
        N1vNRFSd n1vNRFSd = this.viewBinding;
        N1vNRFSd n1vNRFSd2 = null;
        if (n1vNRFSd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            n1vNRFSd = null;
        }
        AppCompatImageView mblLogoUpiPowered = n1vNRFSd.pz7TsV;
        Intrinsics.checkNotNullExpressionValue(mblLogoUpiPowered, "mblLogoUpiPowered");
        ZKBAd.eszJ2B0a(mblLogoUpiPowered);
        n1vNRFSd.vskcqLTQ.setImageResource(LNd998w.upi_ic_mbl_error);
        N1vNRFSd n1vNRFSd3 = this.viewBinding;
        if (n1vNRFSd3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            n1vNRFSd2 = n1vNRFSd3;
        }
        LottieAnimationView mblProgressLoader = n1vNRFSd2.dNE3s;
        Intrinsics.checkNotNullExpressionValue(mblProgressLoader, "mblProgressLoader");
        ZKBAd.eszJ2B0a(mblProgressLoader);
        if (Intrinsics.areEqual(errorCode, p497q7.SFMiYa.NETWORK_ERROR_CODE)) {
            n1vNRFSd.xINpNt2d.setText(getString(GU39Hcg.plugin_upi_no_connection));
            n1vNRFSd.ca3iT.setText(getString(GU39Hcg.plugin_upi_no_internet_new_message));
            n1vNRFSd.gmzPK.setText(getString(GU39Hcg.upi_try_again));
            AppCompatImageView imgCross = n1vNRFSd.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(imgCross, "imgCross");
            ZKBAd.osx7Pl0E(imgCross);
            n1vNRFSd.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: mj.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    net.one97.paytm.pluginupi.accountlinking.multibank.MY3jR.oTNo2(this.njNibPNp, view);
                }
            });
            n1vNRFSd.fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: mj.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MY3jR.verQq(this.njNibPNp, view);
                }
            });
        } else if (Intrinsics.areEqual(errorCode, "upi_plugin_extra_is_User_Restricted_For_OB")) {
            n1vNRFSd.xINpNt2d.setText(getString(GU39Hcg.upi_plugin_restricted_user_error_msg_primary));
            n1vNRFSd.ca3iT.setText(getString(GU39Hcg.upi_plugin_restricted_user_error_msg_secondary));
            n1vNRFSd.gmzPK.setText(getString(GU39Hcg.upi_plugin_ok_got_it_cta));
            AppCompatImageView imgCross2 = n1vNRFSd.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(imgCross2, "imgCross");
            ZKBAd.eszJ2B0a(imgCross2);
            n1vNRFSd.gmzPK.setOnClickListener(new View.OnClickListener() { // from class: mj.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MY3jR.k5jtefQd(this.njNibPNp, view);
                }
            });
        }
        TextView btnFetchAccountTryNow = n1vNRFSd.gmzPK;
        Intrinsics.checkNotNullExpressionValue(btnFetchAccountTryNow, "btnFetchAccountTryNow");
        ZKBAd.osx7Pl0E(btnFetchAccountTryNow);
    }

    public final void xdu68() {
        FetchBankAccountsViewModel fetchBankAccountsViewModel = this.fetchBankAccountsViewModel;
        if (fetchBankAccountsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fetchBankAccountsViewModel");
            fetchBankAccountsViewModel = null;
        }
        fetchBankAccountsViewModel.getMblAccountModel().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: mj.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MY3jR.cHqesYC(this.njNibPNp, (FetchBankAccountsViewModel.AAnYcst) obj);
            }
        }));
    }

    public final void y2LsG() {
        zQo6G();
        if (getActivity() instanceof SignUpAddBankActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.accountlinking.multibank.SignUpAddBankActivity");
            ((SignUpAddBankActivity) activity).unpHX(1);
        }
    }

    public final void yhZm6(String errorCode, String message) {
        if (Intrinsics.areEqual(errorCode, p497q7.SFMiYa.NETWORK_ERROR_CODE) || Intrinsics.areEqual(errorCode, "upi_plugin_extra_is_User_Restricted_For_OB")) {
            rVUZ0kT(errorCode);
        } else {
            awwDYus();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("upi_plugin_extra_preferred_psp")) == null) {
            string = "";
        }
        this.preferredPSP = string;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString(DxFIWmn.gRGQXMaXztwHqZ)) == null) {
            string2 = "";
        }
        this.ifscList = string2;
        Bundle arguments3 = getArguments();
        this.isUserRestrictedForOB = arguments3 != null ? arguments3.getBoolean("upi_plugin_extra_is_User_Restricted_For_OB") : false;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string3 = arguments4.getString("screen_name")) == null) {
            string3 = "";
        }
        this.screenName = string3;
        initView();
        if (this.preferredPSP.length() <= 0) {
            yhZm6("upi_plugin_extra_is_User_Restricted_For_OB", "");
            return;
        }
        FetchBankAccountsViewModel fetchBankAccountsViewModel = this.fetchBankAccountsViewModel;
        if (fetchBankAccountsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fetchBankAccountsViewModel");
            fetchBankAccountsViewModel = null;
        }
        fetchBankAccountsViewModel.mdZSo(this.preferredPSP, this.ifscList, this.screenName);
    }
}
