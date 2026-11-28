package p678w8;

import E8.MY3jR;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.ZKBAd;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.oauth.viewmodel.BankOauthDeBVM;
import g13xi.W7Cnq5;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import p765z8.InitiateDebAPIModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000 =2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH&¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003J\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0003J'\u0010+\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b+\u0010\u001bJ\u001f\u0010.\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b.\u0010/R$\u00104\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010!R$\u0010<\u001a\u0004\u0018\u0001058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lw8/AAnYcst;", "Lcom/google/android/material/bottomsheet/RFQ3AA8;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", SFMiYa.CLOSE_ACTION, "", "onScreen", "skipSimCheck", "wPmIc", "(ZLjava/lang/String;Z)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "ssId", "iccId", "carrier", "tGEOvI2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM$AAnYcst;", "nextSheet", "eKMa02P", "(Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM$AAnYcst;Z)V", "oXxpXY", "()Ljava/lang/String;", "isLoading", "awwDYus", "(Z)V", "Lz8/W7Cnq5;", "initSmsData", "kizXFy", "(Lz8/W7Cnq5;)V", "initViewModel", "registerObserver", "zQo6G", "errorCode", "errorMsg", "ncaY0ovd", "(Ljava/lang/String;Ljava/lang/String;)V", "value", "njNibPNp", "Ljava/lang/String;", "zECWbFJ", "mobile", "Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM;", "vo5p9AUA", "Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM;", "oBgel", "()Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM;", "setDebApiViewModel", "(Lcom/paytmbank/oauth/viewmodel/BankOauthDeBVM;)V", "debApiViewModel", "gmzPK", "MY3jR", "oauth_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AAnYcst extends com.google.android.material.bottomsheet.RFQ3AA8 {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String mobile = "";

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public BankOauthDeBVM debApiViewModel;

    /* JADX INFO: renamed from: w8.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2311AAnYcst extends SuspendLambda implements Function2 {
        public int label;

        public C2311AAnYcst(Continuation continuation) {
            super(2, continuation);
        }

        public static final Unit invokeSuspend$lambda$0(AAnYcst aAnYcst, BankOauthDeBVM.LNd998w lNd998w) {
            Companion companion = AAnYcst.INSTANCE;
            companion.aXYSYCVY("debInitData: " + lNd998w);
            if (lNd998w instanceof BankOauthDeBVM.LNd998w.AAnYcst) {
                aAnYcst.awwDYus(((BankOauthDeBVM.LNd998w.AAnYcst) lNd998w).eszJ2B0a());
            } else if (lNd998w instanceof BankOauthDeBVM.LNd998w.RFQ3AA8) {
                companion.aXYSYCVY("debInitData Success");
                BankOauthDeBVM.LNd998w.RFQ3AA8 rfq3aa8 = (BankOauthDeBVM.LNd998w.RFQ3AA8) lNd998w;
                C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "workflowStatus [" + rfq3aa8.eszJ2B0a().getWorkflowStatus() + "]", "status [" + rfq3aa8.eszJ2B0a().getStatus() + "] | responseCode [" + rfq3aa8.eszJ2B0a().getResponseCode() + "] | message [" + rfq3aa8.eszJ2B0a().getMessage() + "]", null, aAnYcst.oXxpXY() + " | bank-oauth/ext/v1/workflow/initiate | onSMSInitDataReceive", 4, null);
                aAnYcst.kizXFy(rfq3aa8.eszJ2B0a());
            } else if (lNd998w instanceof BankOauthDeBVM.LNd998w.MY3jR) {
                companion.aXYSYCVY("debInitData Error");
                BankOauthDeBVM.LNd998w.MY3jR mY3jR = (BankOauthDeBVM.LNd998w.MY3jR) lNd998w;
                aAnYcst.ncaY0ovd(mY3jR.eszJ2B0a(), mY3jR.aXYSYCVY());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AAnYcst.this.new C2311AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ZKBAd zKBAdUeK9oLv;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AAnYcst.INSTANCE.aXYSYCVY("VM register in base");
            BankOauthDeBVM debApiViewModel = AAnYcst.this.getDebApiViewModel();
            if (debApiViewModel != null && (zKBAdUeK9oLv = debApiViewModel.ueK9oLv()) != null) {
                RkdvoZ viewLifecycleOwner = AAnYcst.this.getViewLifecycleOwner();
                final AAnYcst aAnYcst = AAnYcst.this;
                zKBAdUeK9oLv.observe(viewLifecycleOwner, new RFQ3AA8(new Function1() { // from class: w8.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AAnYcst.C2311AAnYcst.invokeSuspend$lambda$0(aAnYcst, (BankOauthDeBVM.LNd998w) obj2);
                    }
                }));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((C2311AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: w8.AAnYcst$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void aXYSYCVY(String str) {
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

    public static /* synthetic */ void dxmdhl6(AAnYcst aAnYcst, boolean z10, String str, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismissDialog");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        aAnYcst.wPmIc(z10, str, z11);
    }

    public static /* synthetic */ void nZA6mbkU(AAnYcst aAnYcst, BankOauthDeBVM.AAnYcst aAnYcst2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: proceedForNextSheet");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        aAnYcst.eKMa02P(aAnYcst2, z10);
    }

    public static final void yhZm6(AAnYcst aAnYcst, DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = dialogInterface instanceof BottomSheetDialog ? (BottomSheetDialog) dialogInterface : null;
        View viewFindViewById = bottomSheetDialog != null ? bottomSheetDialog.findViewById(W7Cnq5.design_bottom_sheet) : null;
        FrameLayout frameLayout = viewFindViewById instanceof FrameLayout ? (FrameLayout) viewFindViewById : null;
        if (frameLayout != null) {
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout);
            Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
            Context context = aAnYcst.getContext();
            if (context != null) {
                frameLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent));
            }
            bottomSheetBehaviorFrom.setState(3);
            aAnYcst.setCancelable(false);
        }
    }

    public final void eKMa02P(BankOauthDeBVM.AAnYcst nextSheet, boolean skipSimCheck) {
        Intrinsics.checkNotNullParameter(nextSheet, "nextSheet");
        Companion companion = INSTANCE;
        companion.aXYSYCVY("next sheet : " + nextSheet);
        BankOauthDeBVM bankOauthDeBVM = this.debApiViewModel;
        if (bankOauthDeBVM != null) {
            bankOauthDeBVM.hk3cm(nextSheet, skipSimCheck);
        } else {
            companion.aXYSYCVY("ViewModel not initialised");
        }
    }

    public final void initViewModel() {
        Unit unit;
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            Companion companion = INSTANCE;
            companion.aXYSYCVY("Parent fragment instance: " + parentFragment);
            BankOauthDeBVM bankOauthDeBVM = (BankOauthDeBVM) new KpPYc30(parentFragment, new MY3jR()).eszJ2B0a(BankOauthDeBVM.class);
            this.debApiViewModel = bankOauthDeBVM;
            companion.aXYSYCVY("VM init in base with instance " + bankOauthDeBVM);
            BankOauthDeBVM bankOauthDeBVM2 = this.debApiViewModel;
            if (bankOauthDeBVM2 != null) {
                bankOauthDeBVM2.pYrsb();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        INSTANCE.aXYSYCVY("parentFragment instance not available");
    }

    public void kizXFy(InitiateDebAPIModel initSmsData) {
        Intrinsics.checkNotNullParameter(initSmsData, "initSmsData");
    }

    public final void ncaY0ovd(String errorCode, String errorMsg) {
        INSTANCE.aXYSYCVY("errorCode: " + errorCode + ", errorMsg: " + errorMsg);
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "errorCode [" + errorCode + "] | errorMsg [" + errorMsg + "]", null, null, oXxpXY() + " | bank-oauth/ext/v1/workflow/initiate | onInitDeBError", 6, null);
        if (Intrinsics.areEqual(errorCode, "ERROR_NETWORK_FAIL")) {
            nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.C1272N1vNRFSd.aXYSYCVY), false, 2, null);
            return;
        }
        if (Intrinsics.areEqual(errorCode, "ERROR_NETWORK_TIMEOUT")) {
            nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.XbU7b.aXYSYCVY), false, 2, null);
            return;
        }
        if (StringsKt.equals("6002", errorCode, true)) {
            nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.RFQ3AA8.aXYSYCVY), false, 2, null);
        } else if (StringsKt.equals("6007", errorCode, true)) {
            nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.GU39Hcg(errorMsg), false, 2, null);
        } else {
            nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(new BankOauthDeBVM.N1vNRFSd.Lx1jI(errorCode, errorMsg)), false, 2, null);
        }
    }

    /* JADX INFO: renamed from: oBgel, reason: from getter */
    public final BankOauthDeBVM getDebApiViewModel() {
        return this.debApiViewModel;
    }

    public abstract String oXxpXY();

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("login_mobile")) == null) {
            string = "";
        }
        this.mobile = string;
        initViewModel();
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: w8.MY3jR
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AAnYcst.yhZm6(this.eszJ2B0a, dialogInterface);
            }
        });
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        registerObserver();
    }

    public final void registerObserver() {
        Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new C2311AAnYcst(null), 3, null);
    }

    public final void tGEOvI2(String ssId, String iccId, String carrier) {
        Intrinsics.checkNotNullParameter(ssId, "ssId");
        Intrinsics.checkNotNullParameter(iccId, "iccId");
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        C8.W7Cnq5 w7Cnq5 = C8.W7Cnq5.eszJ2B0a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (w7Cnq5.osx7Pl0E(fragmentActivityRequireActivity)) {
            zQo6G(ssId, iccId, carrier);
            return;
        }
        C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "permission READ_PHONE_STATE|SEND_SMS|READ_SMS [false]", null, null, oXxpXY() + " | initApiCal", 6, null);
        BankOauthDeBVM bankOauthDeBVM = this.debApiViewModel;
        if (bankOauthDeBVM != null) {
            bankOauthDeBVM.wsnPLH(BankOauthDeBVM.XbU7b.RFQ3AA8.eszJ2B0a);
        }
    }

    public final void wPmIc(boolean close, String onScreen, boolean skipSimCheck) {
        if (!isAdded() || requireActivity().isFinishing()) {
            return;
        }
        dismissAllowingStateLoss();
        if (onScreen == null) {
            onScreen = "";
        }
        eKMa02P(new BankOauthDeBVM.AAnYcst.MY3jR(close, onScreen), skipSimCheck);
    }

    /* JADX INFO: renamed from: zECWbFJ, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    public final void zQo6G(String ssId, String iccId, String carrier) {
        if (isAdded()) {
            Companion companion = INSTANCE;
            companion.aXYSYCVY("initApiCal {mobile: " + this.mobile + ", ssId: " + ssId + ", iccId: " + iccId + ", carrier: " + carrier + "}");
            if (this.mobile.length() == 0 || ((ssId.length() == 0 && iccId.length() == 0) || carrier.length() == 0)) {
                C8.RFQ3AA8.aXYSYCVY(C8.RFQ3AA8.eszJ2B0a, "Input validation failed", null, null, oXxpXY() + " | bank-oauth/ext/v1/workflow/initiate | callDeBInitApi", 6, null);
                nZA6mbkU(this, new BankOauthDeBVM.AAnYcst.C1271AAnYcst(BankOauthDeBVM.N1vNRFSd.JQAVH.aXYSYCVY), false, 2, null);
                return;
            }
            Bundle arguments = getArguments();
            if (arguments != null) {
                companion.aXYSYCVY("Update ssid: " + ssId + ", iccId: " + iccId + ", carrier: " + carrier);
                arguments.putString("key_extra_ssid", ssId);
                arguments.putString("key_extra_icc_id", iccId);
                arguments.putString("key_extra_carrier", carrier);
            }
            C8.RFQ3AA8 rfq3aa8 = C8.RFQ3AA8.eszJ2B0a;
            C8.RFQ3AA8.aXYSYCVY(rfq3aa8, "Workflow DEVICE_BINDING | simIdentifier [" + ((Object) (iccId.length() == 0 ? ssId : iccId)) + "]", null, null, oXxpXY() + " | bank-oauth/ext/v1/workflow/initiate | callDeBInitApi", 6, null);
            BankOauthDeBVM bankOauthDeBVM = this.debApiViewModel;
            if (bankOauthDeBVM != null) {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                String str = this.mobile;
                if (iccId.length() != 0) {
                    ssId = iccId;
                }
                bankOauthDeBVM.pRC4y(fragmentActivityRequireActivity, str, ssId, carrier);
            }
        }
    }

    public void awwDYus(boolean isLoading) {
    }
}
