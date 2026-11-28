package p362lo;

import Mj.UpiMultiPspBankAccount;
import android.app.Application;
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
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.volley.NetworkResponse;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.upi.Bv3FS;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.databinding.AXWzg4r;
import net.one97.paytm.upi.onboarding.setdefaultbank.viewmodel.UpiSetPrimaryBankViewModel;
import p300jo.AAnYcst;
import p393mo.MY3jR;
import p497q7.LNd998w;
import p562sd.W7Cnq5;
import p688wj.GU39Hcg;
import p688wj.HicDZW;
import p688wj.JQAVH;
import p688wj.N1vNRFSd;
import p688wj.O5Z56VT6;
import p688wj.RFQ3AA8;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010\u0003R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u0016\u0010N\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006O"}, d2 = {"Llo/Lx1jI;", "Lsd/W7Cnq5;", "<init>", "()V", "", "initViewModel", "initView", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lmo/AAnYcst;", "state", "wfoNLtWI", "(Lmo/AAnYcst;)V", "", "toShow", "zHXKq7", "(Z)V", "Lmo/MY3jR;", "awwDYus", "(Lmo/MY3jR;)V", "initRecyclerView", "ncaY0ovd", "verQq", "Ljo/AAnYcst;", "njNibPNp", "Ljo/AAnYcst;", "kizXFy", "()Ljo/AAnYcst;", "l67YuttP", "(Ljo/AAnYcst;)V", "adapter", "Lnet/one97/paytm/upi/databinding/AXWzg4r;", "vo5p9AUA", "Lnet/one97/paytm/upi/databinding/AXWzg4r;", "eKMa02P", "()Lnet/one97/paytm/upi/databinding/AXWzg4r;", "dtqdTx", "(Lnet/one97/paytm/upi/databinding/AXWzg4r;)V", "binding", "Lnet/one97/paytm/upi/onboarding/setdefaultbank/viewmodel/UpiSetPrimaryBankViewModel;", "gmzPK", "Lnet/one97/paytm/upi/onboarding/setdefaultbank/viewmodel/UpiSetPrimaryBankViewModel;", "nZA6mbkU", "()Lnet/one97/paytm/upi/onboarding/setdefaultbank/viewmodel/UpiSetPrimaryBankViewModel;", "aDAs2Wj", "(Lnet/one97/paytm/upi/onboarding/setdefaultbank/viewmodel/UpiSetPrimaryBankViewModel;)V", "viewModel", "", "zYD7SXW6", "Ljava/lang/String;", "getSource", "()Ljava/lang/String;", "setSource", "(Ljava/lang/String;)V", "source", "xINpNt2d", "I", "instrumentType", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Lx1jI extends W7Cnq5 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public UpiSetPrimaryBankViewModel viewModel;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public AAnYcst adapter;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public AXWzg4r binding;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String source = "NA";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int instrumentType = 1;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public MY3jR(Function1 function) {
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

    public static final Unit bPMWP(Lx1jI lx1jI, p393mo.AAnYcst aAnYcst) {
        Intrinsics.checkNotNull(aAnYcst);
        lx1jI.wfoNLtWI(aAnYcst);
        return Unit.INSTANCE;
    }

    public static final void cHqesYC(Lx1jI lx1jI, View view) {
        lx1jI.verQq();
    }

    public static final void eYV4OT(Lx1jI lx1jI, View view) {
        FragmentActivity activity = lx1jI.getActivity();
        if (activity != null) {
            O5Z56VT6.zDWsfFRp(O5Z56VT6.eszJ2B0a, activity, HicDZW.LOCAL, GU39Hcg.ClickEvent, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, new RFQ3AA8("btTryAgain", "action: getProfileData"), null, 64, null);
        }
        lx1jI.nZA6mbkU().pYrsb();
    }

    private final void initView() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (LNd998w.akPTh9t().booleanValue()) {
                eKMa02P().dNE3s.setImageDrawable(activity.getDrawable(net.one97.paytm.upi.Lx1jI.ic_upi_error_bottom_sheet));
                eKMa02P().i2VlO.setImageDrawable(activity.getDrawable(net.one97.paytm.upi.Lx1jI.ic_upi_no_internet_bottom_sheet));
            } else {
                eKMa02P().dNE3s.setImageDrawable(activity.getDrawable(net.one97.paytm.upi.Lx1jI.ic_brand_warning_light));
                eKMa02P().i2VlO.setImageDrawable(activity.getDrawable(net.one97.paytm.upi.Lx1jI.ic_no_internet_light));
            }
        }
        eKMa02P().pz7TsV.setOnClickListener(new View.OnClickListener() { // from class: lo.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Lx1jI.y2LsG(this.njNibPNp, view);
            }
        });
        eKMa02P().vskcqLTQ.setOnClickListener(new View.OnClickListener() { // from class: lo.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Lx1jI.sxFvHXY(this.njNibPNp, view);
            }
        });
        eKMa02P().xINpNt2d.setOnClickListener(new View.OnClickListener() { // from class: lo.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Lx1jI.eYV4OT(this.njNibPNp, view);
            }
        });
        eKMa02P().zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: lo.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Lx1jI.xdu68(this.njNibPNp, view);
            }
        });
        eKMa02P().fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: lo.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Lx1jI.cHqesYC(this.njNibPNp, view);
            }
        });
    }

    private final void initViewModel() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            ncaY0ovd();
            return;
        }
        if (activity.getApplication() == null) {
            ncaY0ovd();
            return;
        }
        Application application = activity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        String str = this.source;
        if (str == null) {
            str = "NA";
        }
        Lk.MY3jR mY3jREszJ2B0a = Lk.MY3jR.zDWsfFRp.eszJ2B0a(activity);
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR mY3jR = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN;
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        aDAs2Wj((UpiSetPrimaryBankViewModel) new KpPYc30(activity, new p424no.RFQ3AA8(application, str, mY3jREszJ2B0a, mY3jR.aXYSYCVY(applicationContext, p539rk.W7Cnq5.rJCQt16(activity, null)))).eszJ2B0a(UpiSetPrimaryBankViewModel.class));
        nZA6mbkU().getDataState().observe(getViewLifecycleOwner(), new MY3jR(new Function1() { // from class: lo.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.bPMWP(this.njNibPNp, (p393mo.AAnYcst) obj);
            }
        }));
        nZA6mbkU().getModifyDefaultBank().observe(getViewLifecycleOwner(), new MY3jR(new Function1() { // from class: lo.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.rVUZ0kT(this.njNibPNp, (MY3jR) obj);
            }
        }));
        nZA6mbkU().t6NhO2().observe(getViewLifecycleOwner(), new MY3jR(new Function1() { // from class: lo.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.k5jtefQd(this.njNibPNp, (Boolean) obj);
            }
        }));
        nZA6mbkU().bbHLTg0(this);
    }

    public static final Unit k5jtefQd(Lx1jI lx1jI, Boolean bool) {
        if (bool.booleanValue()) {
            lx1jI.verQq();
        }
        return Unit.INSTANCE;
    }

    public static final void oTNo2(Lx1jI lx1jI, DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = dialogInterface instanceof BottomSheetDialog ? (BottomSheetDialog) dialogInterface : null;
        View viewFindViewById = bottomSheetDialog != null ? bottomSheetDialog.findViewById(Bv3FS.design_bottom_sheet) : null;
        FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            Context context = lx1jI.getContext();
            if (context != null) {
                frameLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.upi.HicDZW.transparent));
            }
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
    }

    public static final Unit rVUZ0kT(Lx1jI lx1jI, p393mo.MY3jR mY3jR) {
        Intrinsics.checkNotNull(mY3jR);
        lx1jI.awwDYus(mY3jR);
        return Unit.INSTANCE;
    }

    public static final void sxFvHXY(Lx1jI lx1jI, View view) {
        FragmentActivity activity = lx1jI.getActivity();
        if (activity != null) {
            O5Z56VT6.zDWsfFRp(O5Z56VT6.eszJ2B0a, activity, HicDZW.LOCAL, GU39Hcg.ClickEvent, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, new RFQ3AA8("btOkay", "action: finishTheActivity"), null, 64, null);
        }
        lx1jI.ncaY0ovd();
    }

    public static final void xdu68(Lx1jI lx1jI, View view) {
        if (lx1jI.adapter != null) {
            UpiMultiPspBankAccount upiMultiPspBankAccountZPJpxWz = lx1jI.kizXFy().zPJpxWz();
            Context context = lx1jI.getContext();
            if (context != null) {
                String str = lx1jI.source;
                String strValueOf = String.valueOf(lx1jI.kizXFy().getItemCount());
                String strValueOf2 = String.valueOf(lx1jI.kizXFy().getSelectedPosition() + 1);
                String name = upiMultiPspBankAccountZPJpxWz.getName();
                if (name == null) {
                    name = "";
                }
                Qq2TyU2J.ivfTYNl(context, "change_primary_bank_bottom_sheet", "proceed_clicked", CollectionsKt.arrayListOf(str, strValueOf, strValueOf2, name), "", "/change_primary_bank_bottom_sheet", "");
            }
            lx1jI.nZA6mbkU().i8UtiT(upiMultiPspBankAccountZPJpxWz);
        }
    }

    public static final void y2LsG(Lx1jI lx1jI, View view) {
        FragmentActivity activity = lx1jI.getActivity();
        if (activity != null) {
            O5Z56VT6.zDWsfFRp(O5Z56VT6.eszJ2B0a, activity, HicDZW.LOCAL, GU39Hcg.ClickEvent, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, new RFQ3AA8("closeIcon", "action: finishTheActivity"), null, 64, null);
        }
        lx1jI.ncaY0ovd();
    }

    public final void aDAs2Wj(UpiSetPrimaryBankViewModel upiSetPrimaryBankViewModel) {
        Intrinsics.checkNotNullParameter(upiSetPrimaryBankViewModel, "<set-?>");
        this.viewModel = upiSetPrimaryBankViewModel;
    }

    public final void awwDYus(p393mo.MY3jR state) {
        int i10;
        FragmentActivity activity;
        FragmentActivity activity2;
        NetworkResponse networkResponse;
        FragmentActivity activity3;
        int i11 = 0;
        if (state.eLbhX59K()) {
            p331ko.MY3jR mY3jR = p331ko.MY3jR.eszJ2B0a;
            Group noInternetErrorGroup = eKMa02P().ca3iT;
            Intrinsics.checkNotNullExpressionValue(noInternetErrorGroup, "noInternetErrorGroup");
            mY3jR.eLbhX59K(noInternetErrorGroup);
            zHXKq7(false);
            Context context = getContext();
            if (context != null) {
                Qq2TyU2J.ivfTYNl(context, "change_primary_bank_bottom_sheet", "error_loaded", CollectionsKt.arrayListOf(this.source, "", "no_internet_connection"), "", "/change_primary_bank_bottom_sheet", "");
            }
            FragmentActivity activity4 = getActivity();
            if (activity4 != null) {
                O5Z56VT6.eszJ2B0a.eLbhX59K(activity4, HicDZW.ERROR, GU39Hcg.Error, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, new p688wj.LNd998w("updatePrimaryBank", "no_internet_connection"), new JQAVH("updatePrimaryBank: false; error: no_internet_connection; action: no_internet_view_visible"));
            }
        } else {
            p331ko.MY3jR mY3jR2 = p331ko.MY3jR.eszJ2B0a;
            Group noInternetErrorGroup2 = eKMa02P().ca3iT;
            Intrinsics.checkNotNullExpressionValue(noInternetErrorGroup2, "noInternetErrorGroup");
            mY3jR2.eszJ2B0a(noInternetErrorGroup2);
        }
        if (state.eszJ2B0a()) {
            O0DWnU.eszJ2B0a("ChangePinTag", "AuthenticationError");
            FragmentActivity activity5 = getActivity();
            if (activity5 != null) {
                O5Z56VT6.eszJ2B0a.eLbhX59K(activity5, HicDZW.ERROR, GU39Hcg.Error, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, new p688wj.LNd998w("updatePrimaryBank", "action: Session Handling Bottomsheet launched"), new JQAVH("error: Authentication Error"));
            }
            ExtensionsKt.rjljd6i(getActivity(), this, false, true, 12);
        }
        Group group = eKMa02P().kEFka3;
        if (state.oZ7qYn()) {
            FragmentActivity activity6 = getActivity();
            if (activity6 != null) {
                O5Z56VT6.zDWsfFRp(O5Z56VT6.eszJ2B0a, activity6, HicDZW.LOCAL, GU39Hcg.ImplicitEvent, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, new p688wj.Lx1jI("updatePrimaryBank", "action: show loader ui"), null, 64, null);
            }
            i10 = 0;
        } else {
            i10 = 8;
        }
        group.setVisibility(i10);
        TextView textView = eKMa02P().zYD7SXW6;
        if (state.oZ7qYn()) {
            i11 = 4;
        } else if (kizXFy().getItemCount() <= 1) {
            i11 = 8;
        }
        textView.setVisibility(i11);
        if (state.osx7Pl0E() && (activity3 = getActivity()) != null) {
            O5Z56VT6.zDWsfFRp(O5Z56VT6.eszJ2B0a, activity3, HicDZW.LOCAL, GU39Hcg.ImplicitEvent, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, new p688wj.Lx1jI("updatePrimaryBank: successful", "action: finishActivity"), null, 64, null);
            Toast.makeText(activity3, getString(Gyx10a.upi_select_default_bank_bottom_sheet_success_message, state.dUI84()), 1).show();
            ncaY0ovd();
        }
        if (state.ivfTYNl() != null && (activity2 = getActivity()) != null) {
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            HicDZW hicDZW = HicDZW.LOCAL;
            GU39Hcg gU39Hcg = GU39Hcg.ImplicitEvent;
            N1vNRFSd n1vNRFSd = N1vNRFSd.FAIL;
            p688wj.Lx1jI lx1jI = new p688wj.Lx1jI("updatePrimaryBank: failure", "action: showToast");
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) state.ivfTYNl().getCause();
            Object objValueOf = (n1vNRFSd2 == null || (networkResponse = n1vNRFSd2.networkResponse) == null) ? "NA" : Integer.valueOf(networkResponse.statusCode);
            String alertMessage = state.ivfTYNl().getAlertMessage();
            o5z56vt6.eLbhX59K(activity2, hicDZW, gU39Hcg, "/change_primary_bank_bottom_sheet", n1vNRFSd, lx1jI, new JQAVH("errorStatusCode: " + objValueOf + "; errorMessage: " + (alertMessage != null ? alertMessage : "NA")));
            Toast.makeText(activity2, getString(Gyx10a.upi_select_default_bank_bottom_sheet_failure_message), 1).show();
        }
        if (!state.zDWsfFRp() || (activity = getActivity()) == null) {
            return;
        }
        O5Z56VT6.zDWsfFRp(O5Z56VT6.eszJ2B0a, activity, HicDZW.LOCAL, GU39Hcg.ImplicitEvent, "/change_primary_bank_bottom_sheet", N1vNRFSd.FAIL, new p688wj.Lx1jI("updatePrimaryBank: failure", "action: showToast"), null, 64, null);
        if (state.aXYSYCVY() && UpiGTMLoader.pv6OM().oZ7qYn()) {
            Toast.makeText(activity, getString(Gyx10a.upi_select_default_bank_bottom_sheet_for_paytm_bank), 1).show();
        } else {
            Toast.makeText(activity, getString(Gyx10a.upi_select_default_bank_bottom_sheet_primary_account_selected_message, state.dUI84()), 1).show();
        }
    }

    public final void dtqdTx(AXWzg4r aXWzg4r) {
        Intrinsics.checkNotNullParameter(aXWzg4r, "<set-?>");
        this.binding = aXWzg4r;
    }

    public final AXWzg4r eKMa02P() {
        AXWzg4r aXWzg4r = this.binding;
        if (aXWzg4r != null) {
            return aXWzg4r;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void initRecyclerView() {
        l67YuttP(new AAnYcst(this.source));
        eKMa02P().xnFvJEz.setAdapter(kizXFy());
    }

    public final AAnYcst kizXFy() {
        AAnYcst aAnYcst = this.adapter;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    public final void l67YuttP(AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.adapter = aAnYcst;
    }

    public final UpiSetPrimaryBankViewModel nZA6mbkU() {
        UpiSetPrimaryBankViewModel upiSetPrimaryBankViewModel = this.viewModel;
        if (upiSetPrimaryBankViewModel != null) {
            return upiSetPrimaryBankViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void ncaY0ovd() {
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 12) {
            verQq();
        } else {
            ncaY0ovd();
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: lo.N1vNRFSd
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Lx1jI.oTNo2(this.eszJ2B0a, dialogInterface);
            }
        });
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        dtqdTx(AXWzg4r.eLbhX59K(inflater, container, false));
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("source", "NA")) == null) {
            string = "NA";
        }
        this.source = string;
        if (string.length() == 0) {
            this.source = "NA";
        }
        initRecyclerView();
        initView();
        initViewModel();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            O5Z56VT6.zDWsfFRp(O5Z56VT6.eszJ2B0a, activity, HicDZW.LOCAL, GU39Hcg.ScreenRendered, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, null, null, 96, null);
        }
        ConstraintLayout root = eKMa02P().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public final void verQq() {
        O0DWnU.eszJ2B0a("UPI_OB", "retryOperation");
        nZA6mbkU().kHUok5hr();
        if (!nZA6mbkU().getIsProfileDataReceived()) {
            nZA6mbkU().pYrsb();
        } else if (this.adapter != null) {
            nZA6mbkU().i8UtiT(kizXFy().zPJpxWz());
        }
    }

    public final void wfoNLtWI(p393mo.AAnYcst state) {
        int i10;
        NetworkResponse networkResponse;
        LottieAnimationView lottieAnimationView = eKMa02P().zigsCJW;
        if (state.dUI84()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                O5Z56VT6.zDWsfFRp(O5Z56VT6.eszJ2B0a, activity, HicDZW.LOCAL, GU39Hcg.ImplicitEvent, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, new p688wj.Lx1jI("getProfileData", "action: show loader"), null, 64, null);
            }
            i10 = 0;
        } else {
            i10 = 8;
        }
        lottieAnimationView.setVisibility(i10);
        if (state.osx7Pl0E()) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                O5Z56VT6.eszJ2B0a.eLbhX59K(activity2, HicDZW.ERROR, GU39Hcg.Error, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, new p688wj.LNd998w("getProfileData", "no_internet_connection"), new JQAVH("getProfileData: false; error: no_internet_connection; action: no_internet_view_visible"));
            }
            p331ko.MY3jR mY3jR = p331ko.MY3jR.eszJ2B0a;
            Group noInternetErrorGroup = eKMa02P().ca3iT;
            Intrinsics.checkNotNullExpressionValue(noInternetErrorGroup, "noInternetErrorGroup");
            mY3jR.eLbhX59K(noInternetErrorGroup);
            Qq2TyU2J.ivfTYNl(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext(), "change_primary_bank_bottom_sheet", "error_loaded", CollectionsKt.arrayListOf(this.source, "", "no_internet_connection"), "", "/change_primary_bank_bottom_sheet", "");
        } else {
            p331ko.MY3jR mY3jR2 = p331ko.MY3jR.eszJ2B0a;
            Group noInternetErrorGroup2 = eKMa02P().ca3iT;
            Intrinsics.checkNotNullExpressionValue(noInternetErrorGroup2, "noInternetErrorGroup");
            mY3jR2.eszJ2B0a(noInternetErrorGroup2);
        }
        if (state.eszJ2B0a()) {
            O0DWnU.eszJ2B0a("ChangePinTag", "AuthenticationError");
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                O5Z56VT6.eszJ2B0a.eLbhX59K(activity3, HicDZW.ERROR, GU39Hcg.Error, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, new p688wj.LNd998w("getProfileData", "action: Session Handling Bottomsheet launched"), new JQAVH("error: Authentication Error"));
            }
            ExtensionsKt.rjljd6i(getActivity(), this, false, true, 12);
        }
        if (state.eLbhX59K() != null) {
            FragmentActivity activity4 = getActivity();
            if (activity4 != null) {
                O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                HicDZW hicDZW = HicDZW.ERROR;
                GU39Hcg gU39Hcg = GU39Hcg.Error;
                N1vNRFSd n1vNRFSd = N1vNRFSd.SUCCESS;
                p688wj.LNd998w lNd998w = new p688wj.LNd998w("getProfileData", "action: Error UI with Try Again show");
                net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd2 = (net.one97.paytm.pluginupi.common.network.N1vNRFSd) state.eLbhX59K().getCause();
                Object objValueOf = (n1vNRFSd2 == null || (networkResponse = n1vNRFSd2.networkResponse) == null) ? "NA" : Integer.valueOf(networkResponse.statusCode);
                String alertMessage = state.eLbhX59K().getAlertMessage();
                o5z56vt6.eLbhX59K(activity4, hicDZW, gU39Hcg, "/change_primary_bank_bottom_sheet", n1vNRFSd, lNd998w, new JQAVH("errorStatusCode: " + objValueOf + "; errorMessage: " + (alertMessage != null ? alertMessage : "NA")));
            }
            Context context = getContext();
            if (context != null) {
                String str = this.source;
                String str2 = state.eLbhX59K().getmErrorCode();
                if (str2 == null) {
                    str2 = "";
                }
                Qq2TyU2J.ivfTYNl(context, "change_primary_bank_bottom_sheet", "error_loaded", CollectionsKt.arrayListOf(str, "", str2), "", "/change_primary_bank_bottom_sheet", "");
            }
            eKMa02P().sRtu3PUY.setText(getString(Gyx10a.upi_select_default_bank_bottom_sheet_oops_try_again_error_message));
            eKMa02P().bBHqyf.setVisibility(0);
            p331ko.MY3jR mY3jR3 = p331ko.MY3jR.eszJ2B0a;
            TextView btError = eKMa02P().xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(btError, "btError");
            mY3jR3.eLbhX59K(btError);
            TextView btOkay = eKMa02P().vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(btOkay, "btOkay");
            mY3jR3.eszJ2B0a(btOkay);
        } else if (state.zDWsfFRp() != null) {
            FragmentActivity activity5 = getActivity();
            if (activity5 != null) {
                O5Z56VT6.eszJ2B0a.eLbhX59K(activity5, HicDZW.ERROR, GU39Hcg.Error, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, new p688wj.LNd998w("getProfileData", "action: Error UI with Try Later show"), new JQAVH("error: " + state.zDWsfFRp()));
            }
            Context context2 = getContext();
            if (context2 != null) {
                Qq2TyU2J.aXYSYCVY(context2, "change_primary_bank_bottom_sheet", "error_loaded", this.source, state.zDWsfFRp(), "", "/change_primary_bank_bottom_sheet", "");
            }
            eKMa02P().sRtu3PUY.setText(getString(Gyx10a.upi_select_default_bank_bottom_sheet_oops_try_later_error_message));
            eKMa02P().bBHqyf.setVisibility(0);
            p331ko.MY3jR mY3jR4 = p331ko.MY3jR.eszJ2B0a;
            TextView btError2 = eKMa02P().xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(btError2, "btError");
            mY3jR4.eszJ2B0a(btError2);
            TextView btOkay2 = eKMa02P().vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(btOkay2, "btOkay");
            mY3jR4.eLbhX59K(btOkay2);
        } else {
            p331ko.MY3jR mY3jR5 = p331ko.MY3jR.eszJ2B0a;
            Group profileErrorGroup = eKMa02P().bBHqyf;
            Intrinsics.checkNotNullExpressionValue(profileErrorGroup, "profileErrorGroup");
            mY3jR5.eszJ2B0a(profileErrorGroup);
        }
        List listAXYSYCVY = state.aXYSYCVY();
        if (listAXYSYCVY == null || listAXYSYCVY.isEmpty()) {
            zHXKq7(false);
            return;
        }
        Context context3 = getContext();
        if (context3 != null) {
            Qq2TyU2J.aXYSYCVY(context3, "change_primary_bank_bottom_sheet", "banks_loaded", this.source, String.valueOf(state.aXYSYCVY().size()), "", "/change_primary_bank_bottom_sheet", "");
        }
        FragmentActivity activity6 = getActivity();
        if (activity6 != null) {
            O5Z56VT6.zDWsfFRp(O5Z56VT6.eszJ2B0a, activity6, HicDZW.LOCAL, GU39Hcg.ImplicitEvent, "/change_primary_bank_bottom_sheet", N1vNRFSd.SUCCESS, new p688wj.Lx1jI("getProfileData", "action: show bank ui"), null, 64, null);
        }
        this.instrumentType = state.ivfTYNl();
        kizXFy().rJCQt16(state.aXYSYCVY(), this.instrumentType);
        zHXKq7(true);
    }

    public final void zHXKq7(boolean toShow) {
        if (!toShow) {
            p331ko.MY3jR mY3jR = p331ko.MY3jR.eszJ2B0a;
            RecyclerView rvBankAccount = eKMa02P().xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(rvBankAccount, "rvBankAccount");
            mY3jR.eszJ2B0a(rvBankAccount);
            TextView tvDescriptionMessage = eKMa02P().cOkM2;
            Intrinsics.checkNotNullExpressionValue(tvDescriptionMessage, "tvDescriptionMessage");
            mY3jR.eszJ2B0a(tvDescriptionMessage);
            TextView btConfirm = eKMa02P().zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(btConfirm, "btConfirm");
            mY3jR.eszJ2B0a(btConfirm);
            return;
        }
        if (UpiGTMLoader.pv6OM().jac3rpKK()) {
            p331ko.MY3jR mY3jR2 = p331ko.MY3jR.eszJ2B0a;
            TextView tvDescriptionMessage2 = eKMa02P().cOkM2;
            Intrinsics.checkNotNullExpressionValue(tvDescriptionMessage2, "tvDescriptionMessage");
            mY3jR2.eLbhX59K(tvDescriptionMessage2);
            eKMa02P().cOkM2.setText(getString(Gyx10a.upi_select_default_bank_bottom_sheet_description_message));
        } else {
            p331ko.MY3jR mY3jR3 = p331ko.MY3jR.eszJ2B0a;
            TextView tvDescriptionMessage3 = eKMa02P().cOkM2;
            Intrinsics.checkNotNullExpressionValue(tvDescriptionMessage3, "tvDescriptionMessage");
            mY3jR3.eszJ2B0a(tvDescriptionMessage3);
        }
        p331ko.MY3jR mY3jR4 = p331ko.MY3jR.eszJ2B0a;
        RecyclerView rvBankAccount2 = eKMa02P().xnFvJEz;
        Intrinsics.checkNotNullExpressionValue(rvBankAccount2, "rvBankAccount");
        mY3jR4.eLbhX59K(rvBankAccount2);
        if (this.adapter == null || kizXFy().getItemCount() <= 1) {
            eKMa02P().ytgMq.setText(getString(Gyx10a.upi_select_default_bank_bottom_sheet_single_bank_header));
            eKMa02P().qLTwSRg.setText(getString(Gyx10a.upi_select_default_bank_bottom_sheet_single_bank_subheader));
            TextView btConfirm2 = eKMa02P().zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(btConfirm2, "btConfirm");
            mY3jR4.eszJ2B0a(btConfirm2);
            return;
        }
        eKMa02P().ytgMq.setText(getString(Gyx10a.default_bank_bottom_sheet_header));
        eKMa02P().qLTwSRg.setText(getString(Gyx10a.default_bank_bottom_sheet_subheader));
        TextView btConfirm3 = eKMa02P().zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(btConfirm3, "btConfirm");
        mY3jR4.eLbhX59K(btConfirm3);
    }
}
