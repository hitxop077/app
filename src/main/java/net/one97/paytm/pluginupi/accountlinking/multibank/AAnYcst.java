package net.one97.paytm.pluginupi.accountlinking.multibank;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.UvR31Td;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.VI3TfJlk;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.multibank.AAnYcst;
import net.one97.paytm.pluginupi.accountlinking.multibank.viewmodel.UPIBenefitsViewModel;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.repository.N1vNRFSd;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.SFMiYa;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.selectbank.data.models.UpiPluginLogoDisplayInfo;
import net.one97.paytm.pluginupi.selectbank.view.fragment.EY5bX;
import org.json.JSONArray;
import org.json.JSONException;
import p363lp.LNd998w;
import p394mp.XbU7b;
import p497q7.Lx1jI;
import p562sd.HicDZW;
import p600tk.MY3jR;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001KB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u001d\u0010\u0017\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ)\u0010\"\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\u0004J\u0017\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0005H\u0002¢\u0006\u0004\b'\u0010\u001bJ\u000f\u0010(\u001a\u00020 H\u0002¢\u0006\u0004\b(\u0010)J-\u00101\u001a\u0004\u0018\u0001002\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\t¢\u0006\u0004\b3\u0010\u0004J\r\u00104\u001a\u00020\t¢\u0006\u0004\b4\u0010\u0004J\u000f\u00105\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\u0004J\u0017\u00107\u001a\u00020\t2\u0006\u00106\u001a\u00020 H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\tH\u0016¢\u0006\u0004\b9\u0010\u0004R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010D\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010CR\u0014\u0010I\u001a\u00020:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006L"}, d2 = {"Lnet/one97/paytm/pluginupi/accountlinking/multibank/AAnYcst;", "Lsd/HicDZW;", "Lnet/one97/paytm/pluginupi/selectbank/view/fragment/EY5bX$AAnYcst;", "<init>", "()V", "", "zECWbFJ", "()Ljava/lang/String;", "oBgel", "", "initViewModel", "eKMa02P", "Ltk/MY3jR;", "state", "y2LsG", "(Ltk/MY3jR;)V", "", "status", "dxmdhl6", "(I)V", "awwDYus", "", "pspList", "tGEOvI2", "(Ljava/util/List;)V", "psp", "wPmIc", "(Ljava/lang/String;)V", "lF33E", "sxFvHXY", "Lorg/json/JSONArray;", "ifscList", "", "isUserRestrictedForOB", "eYV4OT", "(Ljava/lang/String;Lorg/json/JSONArray;Z)V", "showLoader", "hideLoader", "clickAction", "cHqesYC", "nZA6mbkU", "()Z", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "initView", "onBackPressed", "onDestroy", "isBackPressed", "lLajV96G", "(Z)V", "supclA", "Lmp/XbU7b;", "njNibPNp", "Lmp/XbU7b;", "_binding", "Lnet/one97/paytm/pluginupi/accountlinking/multibank/viewmodel/UPIBenefitsViewModel;", "vo5p9AUA", "Lnet/one97/paytm/pluginupi/accountlinking/multibank/viewmodel/UPIBenefitsViewModel;", "viewModel", "gmzPK", "Ljava/lang/String;", "screenName", "zYD7SXW6", "flowName", "oXxpXY", "()Lmp/XbU7b;", "binding", "xINpNt2d", "MY3jR", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends HicDZW implements EY5bX.AAnYcst {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public XbU7b _binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public UPIBenefitsViewModel viewModel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int fdmP9GD = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String screenName = "";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String flowName = "";

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.multibank.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1861AAnYcst implements Zj.RFQ3AA8 {
        public final /* synthetic */ String aXYSYCVY;

        public C1861AAnYcst(String str) {
            this.aXYSYCVY = str;
        }

        @Override // Zj.RFQ3AA8
        public void onError(String debError) {
            Intrinsics.checkNotNullParameter(debError, "debError");
            if (!AAnYcst.this.isAdded() || AAnYcst.this.getContext() == null) {
                return;
            }
            Lx1jI.jeZdGEk(AAnYcst.this.requireContext(), "Device binding failed");
        }

        @Override // Zj.RFQ3AA8
        public void onSuccess(boolean z10) throws JSONException {
            if (!AAnYcst.this.isAdded() || AAnYcst.this.getContext() == null) {
                return;
            }
            if (z10) {
                AAnYcst.this.lF33E(this.aXYSYCVY);
            } else {
                Lx1jI.jeZdGEk(AAnYcst.this.requireContext(), "Device binding failed");
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.pluginupi.accountlinking.multibank.AAnYcst$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AAnYcst eszJ2B0a() {
            return new AAnYcst();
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

    private final void cHqesYC(String clickAction) {
        Qq2TyU2J.aXYSYCVY(getContext(), "mt_onb_new_v1_onb", clickAction, "", "", "", "/upi_benefits_page_onboarding_new", "TPAP_UPI");
    }

    private final void dxmdhl6(int status) {
        if (isAdded() && getActivity() != null && (getActivity() instanceof SignUpAddBankActivity)) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.accountlinking.multibank.SignUpAddBankActivity");
            ((SignUpAddBankActivity) activity).unpHX(status);
        }
    }

    private final void eKMa02P() {
        UpiPluginLogoDisplayInfo upiPluginLogoDisplayInfo;
        Object objSupclA;
        try {
            List listMHsPVeZ1 = UpiGTMLoader.pv6OM().mHsPVeZ1();
            if (listMHsPVeZ1 == null) {
                listMHsPVeZ1 = null;
            }
            String displayName = Rj.RFQ3AA8.BENEFITS.getDisplayName();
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
            XbU7b xbU7bOXxpXY = oXxpXY();
            if (upiPluginLogoDisplayInfo != null) {
                if (upiPluginLogoDisplayInfo.getEnabled()) {
                    AppCompatImageView logoUpiPowered = xbU7bOXxpXY.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(logoUpiPowered, "logoUpiPowered");
                    ZKBAd.osx7Pl0E(logoUpiPowered);
                    VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                    Context context = oXxpXY().pz7TsV.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.MY3jR.C1237MY3jR.oZuW0(mY3jR.eszJ2B0a(context), "TPAP_UPI", null, 2, null), upiPluginLogoDisplayInfo.getImageLogoUrl(), null, 2, null);
                    int i10 = LNd998w.plugin_logo_powered_by_upi;
                    objSupclA = VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), xbU7bOXxpXY.pz7TsV, null, 2, null);
                } else {
                    AppCompatImageView logoUpiPowered2 = xbU7bOXxpXY.pz7TsV;
                    Intrinsics.checkNotNullExpressionValue(logoUpiPowered2, "logoUpiPowered");
                    ZKBAd.eszJ2B0a(logoUpiPowered2);
                    objSupclA = Unit.INSTANCE;
                }
                if (objSupclA != null) {
                    return;
                }
            }
            AppCompatImageView logoUpiPowered3 = xbU7bOXxpXY.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(logoUpiPowered3, "logoUpiPowered");
            ZKBAd.osx7Pl0E(logoUpiPowered3);
            xbU7bOXxpXY.pz7TsV.setImageResource(LNd998w.plugin_logo_powered_by_upi);
            Unit unit = Unit.INSTANCE;
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("Exception >>>>", e10.getMessage());
        }
    }

    private final void hideLoader() {
        oXxpXY().vskcqLTQ.setVisibility(8);
        SFMiYa.eLbhX59K(oXxpXY().dNE3s);
        TextView linkAccount = oXxpXY().fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(linkAccount, "linkAccount");
        ZKBAd.osx7Pl0E(linkAccount);
    }

    private final void initViewModel() {
        N1vNRFSd.MY3jR mY3jR = N1vNRFSd.q1ORKN;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        UPIBenefitsViewModel uPIBenefitsViewModel = null;
        N1vNRFSd n1vNRFSdELbhX59K = N1vNRFSd.MY3jR.eLbhX59K(mY3jR, contextRequireContext, null, 2, null);
        Ak.MY3jR.C0004MY3jR c0004MY3jR = Ak.MY3jR.eLbhX59K;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        UPIBenefitsViewModel uPIBenefitsViewModel2 = (UPIBenefitsViewModel) new KpPYc30(this, new net.one97.paytm.pluginupi.accountlinking.multibank.viewmodel.AAnYcst(n1vNRFSdELbhX59K, c0004MY3jR.eszJ2B0a(contextRequireContext2))).eszJ2B0a(UPIBenefitsViewModel.class);
        this.viewModel = uPIBenefitsViewModel2;
        if (uPIBenefitsViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            uPIBenefitsViewModel = uPIBenefitsViewModel2;
        }
        uPIBenefitsViewModel.getState().observe(getViewLifecycleOwner(), new RFQ3AA8(new Function1() { // from class: mj.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AAnYcst.kizXFy(this.njNibPNp, (MY3jR) obj);
            }
        }));
    }

    public static final Unit kizXFy(AAnYcst aAnYcst, p600tk.MY3jR mY3jR) throws JSONException {
        Intrinsics.checkNotNull(mY3jR);
        aAnYcst.y2LsG(mY3jR);
        return Unit.INSTANCE;
    }

    public static final void ncaY0ovd(AAnYcst aAnYcst, View view) {
        aAnYcst.awwDYus();
    }

    private final String oBgel() {
        return UpiUtilsKT.eszJ2B0a.htsFy(requireActivity().getIntent(), SDKConstants.UPI_SCREEN_NAME_PG_KEY, "multi_bank_linking");
    }

    private final void showLoader() {
        oXxpXY().vskcqLTQ.setVisibility(0);
        SFMiYa.aXYSYCVY(oXxpXY().dNE3s);
        TextView linkAccount = oXxpXY().fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(linkAccount, "linkAccount");
        ExtensionsKt.osx7Pl0E(linkAccount);
    }

    public static /* synthetic */ void xdu68(AAnYcst aAnYcst, String str, JSONArray jSONArray, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        aAnYcst.eYV4OT(str, jSONArray, z10);
    }

    public static final void yhZm6(AAnYcst aAnYcst, View view) {
        UPIBenefitsViewModel uPIBenefitsViewModel = aAnYcst.viewModel;
        if (uPIBenefitsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            uPIBenefitsViewModel = null;
        }
        uPIBenefitsViewModel.wsnPLH(true);
    }

    private final String zECWbFJ() {
        return UpiUtilsKT.eszJ2B0a.oqgjooY(getArguments(), "extra_screenName", "mbl_screen");
    }

    public static final void zQo6G(AAnYcst aAnYcst, View view) {
        UPIBenefitsViewModel uPIBenefitsViewModel = aAnYcst.viewModel;
        if (uPIBenefitsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            uPIBenefitsViewModel = null;
        }
        uPIBenefitsViewModel.wsnPLH(false);
    }

    public final void awwDYus() {
        if (nZA6mbkU()) {
            Bundle arguments = getArguments();
            if (arguments == null || !arguments.getBoolean("show_benefits_and_close")) {
                FragmentActivity activity = getActivity();
                if (activity != null && activity.getSupportFragmentManager() != null) {
                    UPIBenefitsViewModel uPIBenefitsViewModel = this.viewModel;
                    if (uPIBenefitsViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        uPIBenefitsViewModel = null;
                    }
                    uPIBenefitsViewModel.q621agW();
                }
                cHqesYC("proceed_on_linked_bank_clicked");
                return;
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                Intent intent = new Intent();
                intent.putExtra("result", "action_link_account");
                Unit unit = Unit.INSTANCE;
                activity2.setResult(-1, intent);
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                activity3.finish();
            }
        }
    }

    public final void eYV4OT(String psp, JSONArray ifscList, boolean isUserRestrictedForOB) {
        Fragment fragmentIQPti = requireActivity().getSupportFragmentManager().iQPti("UPI_OB");
        if (fragmentIQPti != null && (fragmentIQPti instanceof MY3jR)) {
            ((MY3jR) fragmentIQPti).dismissAllowingStateLoss();
            fragmentIQPti = null;
        }
        if (fragmentIQPti == null) {
            MY3jR mY3jREszJ2B0a = MY3jR.INSTANCE.eszJ2B0a();
            Bundle bundle = new Bundle();
            bundle.putString("upi_plugin_extra_preferred_psp", psp);
            bundle.putBoolean("upi_plugin_extra_is_User_Restricted_For_OB", isUserRestrictedForOB);
            bundle.putString("upi_plugin_ifsc_list", ifscList.toString());
            bundle.putString("screen_name", zECWbFJ());
            mY3jREszJ2B0a.setArguments(bundle);
            if (!requireActivity().getSupportFragmentManager().ixFdeR()) {
                mY3jREszJ2B0a.show(requireActivity().getSupportFragmentManager(), "UPI_OB");
                Unit unit = Unit.INSTANCE;
            } else {
                UvR31Td uvR31TdRtsRj = requireActivity().getSupportFragmentManager().rtsRj();
                uvR31TdRtsRj.ivfTYNl(mY3jREszJ2B0a, "UPI_OB");
                uvR31TdRtsRj.qLLw0g();
                Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "apply(...)");
            }
        }
    }

    public final void initView() {
        oXxpXY().cOkM2.setOnClickListener(new View.OnClickListener() { // from class: mj.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AAnYcst.zQo6G(this.njNibPNp, view);
            }
        });
        oXxpXY().vo5p9AUA.setOnClickListener(new View.OnClickListener() { // from class: mj.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AAnYcst.yhZm6(this.njNibPNp, view);
            }
        });
        oXxpXY().fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: mj.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AAnYcst.ncaY0ovd(this.njNibPNp, view);
            }
        });
        eKMa02P();
        Qq2TyU2J.aXYSYCVY(getContext(), "mt_onb_new_v1_onb", "screen_open", "", "", "", "/upi_benefits_page_onboarding_new", "TPAP_UPI");
    }

    public final void lF33E(String psp) throws JSONException {
        if (!isAdded() || getActivity() == null) {
            if (getActivity() == null || !(getActivity() instanceof SignUpAddBankActivity)) {
                return;
            }
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.pluginupi.accountlinking.multibank.SignUpAddBankActivity");
            ((SignUpAddBankActivity) activity).unpHX(1);
            return;
        }
        UPIBenefitsViewModel uPIBenefitsViewModel = this.viewModel;
        if (uPIBenefitsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            uPIBenefitsViewModel = null;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        JSONArray jSONArrayMdZSo = uPIBenefitsViewModel.mdZSo(contextRequireContext);
        boolean zZgyCN88q = UpiGTMLoader.pv6OM().zgyCN88q();
        Objects.toString(jSONArrayMdZSo);
        if (!zZgyCN88q) {
            xdu68(this, psp, jSONArrayMdZSo, false, 4, null);
        } else if (jSONArrayMdZSo.length() == 0) {
            sxFvHXY(psp);
        } else {
            xdu68(this, psp, jSONArrayMdZSo, false, 4, null);
        }
    }

    @Override // net.one97.paytm.pluginupi.selectbank.view.fragment.EY5bX.AAnYcst
    public void lLajV96G(boolean isBackPressed) {
        if (isBackPressed) {
            dxmdhl6(3);
            cHqesYC("app_back_button_clicked");
        } else {
            dxmdhl6(2);
            cHqesYC("skip_clicked");
        }
    }

    public final boolean nZA6mbkU() {
        return getActivity() != null && getLifecycle().aXYSYCVY().isAtLeast(VI3TfJlk.AAnYcst.RESUMED);
    }

    public final XbU7b oXxpXY() {
        XbU7b xbU7b = this._binding;
        Intrinsics.checkNotNull(xbU7b);
        return xbU7b;
    }

    public final void onBackPressed() {
        UPIBenefitsViewModel uPIBenefitsViewModel = this.viewModel;
        if (uPIBenefitsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            uPIBenefitsViewModel = null;
        }
        uPIBenefitsViewModel.wsnPLH(true);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(p363lp.XbU7b.fragment_upi_plugin_benefits, container, false);
        this._binding = XbU7b.eszJ2B0a(viewInflate);
        initView();
        initViewModel();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this._binding = null;
        super.onDestroy();
    }

    @Override // net.one97.paytm.pluginupi.selectbank.view.fragment.EY5bX.AAnYcst
    public void supclA() {
        awwDYus();
    }

    public final void sxFvHXY(String psp) {
        if (isAdded()) {
            FragmentActivity activity = getActivity();
            if (activity == null || !activity.isFinishing()) {
                requireActivity().getSupportFragmentManager().rtsRj().rtsRj(this).zPJpxWz();
                FragmentActivity activity2 = getActivity();
                SignUpAddBankActivity signUpAddBankActivity = activity2 instanceof SignUpAddBankActivity ? (SignUpAddBankActivity) activity2 : null;
                if (signUpAddBankActivity != null) {
                    signUpAddBankActivity.jac3rpKK(psp);
                }
            }
        }
    }

    public final void tGEOvI2(List pspList) throws JSONException {
        if (nZA6mbkU()) {
            if (pspList.isEmpty()) {
                eYV4OT("", new JSONArray(), true);
                return;
            }
            Map mapOZ7qYn = Zj.LNd998w.eszJ2B0a.oZ7qYn(pspList, "Onboarding", INSTANCE.getClass().getName());
            if (mapOZ7qYn == null) {
                if (pspList.isEmpty()) {
                    return;
                }
                wPmIc((String) pspList.get(0));
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapOZ7qYn.entrySet()) {
                if (((Boolean) entry.getValue()).booleanValue()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (!linkedHashMap.isEmpty()) {
                lF33E((String) CollectionsKt.first(linkedHashMap.keySet()));
            } else {
                if (pspList.isEmpty()) {
                    return;
                }
                wPmIc((String) pspList.get(0));
            }
        }
    }

    public final void wPmIc(String psp) {
        if (getActivity() instanceof PaytmActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
            Zj.LNd998w.zDWsfFRp((PaytmActivity) activity, new C1861AAnYcst(psp), false, false, oBgel(), zECWbFJ(), "", "", psp, null, null, 1536, null);
        }
    }

    public final void y2LsG(p600tk.MY3jR state) throws JSONException {
        if (state instanceof tk.MY3jR.LNd998w) {
            showLoader();
            return;
        }
        if (state instanceof tk.MY3jR.AAnYcst) {
            hideLoader();
            return;
        }
        if (state instanceof tk.MY3jR.N1vNRFSd) {
            if (this._binding == null) {
                return;
            }
            tGEOvI2(((tk.MY3jR.N1vNRFSd) state).eszJ2B0a());
            return;
        }
        if (state instanceof tk.MY3jR.XbU7b) {
            Lx1jI.jeZdGEk(requireContext(), "Banks already linked");
            return;
        }
        if (!(state instanceof tk.MY3jR.RFQ3AA8)) {
            if (!(state instanceof p600tk.MY3jR.C2266MY3jR)) {
                throw new NoWhenBranchMatchedException();
            }
            lLajV96G(((p600tk.MY3jR.C2266MY3jR) state).eszJ2B0a());
            return;
        }
        if (getActivity() == null || requireActivity().isFinishing() || !isAdded() || !isVisible()) {
            return;
        }
        Fragment fragmentIQPti = requireActivity().getSupportFragmentManager().iQPti(EY5bX.class.getCanonicalName());
        if (fragmentIQPti != null && (fragmentIQPti instanceof EY5bX)) {
            ((EY5bX) fragmentIQPti).dismissAllowingStateLoss();
            fragmentIQPti = null;
        }
        if (fragmentIQPti == null) {
            EY5bX eY5bX = new EY5bX();
            eY5bX.bPMWP(this);
            eY5bX.cHqesYC("Benefit page");
            eY5bX.y2LsG(((tk.MY3jR.RFQ3AA8) state).eszJ2B0a());
            eY5bX.show(requireActivity().getSupportFragmentManager(), EY5bX.class.getCanonicalName());
        }
    }
}
