package com.paytmbank.paymentsBank.twofa;

import G8.EzDLb;
import G8.FOuNY;
import G8.FtzTzIH2;
import G8.IGWlX;
import G8.IJQvNt;
import G8.RkdvoZ;
import G8.YcaGN;
import G8.ZIAa4n;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.HicDZW;
import com.paytmbank.paymentsBank.K0;
import com.paytmbank.paymentsBank.passcode.BankPasscodeActivity;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR implements PBServiceDelegate {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C1278MY3jR f2093f = new C1278MY3jR(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f2094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PBAuthServiceV2 f2095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PBServiceDelegate f2096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f2097d = "twofa";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2098e;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PasscodeSetStatus.values().length];
            try {
                iArr[PasscodeSetStatus.PASSCODE_SET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PasscodeSetStatus.PASSCODE_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PasscodeSetStatus.PASSCODE_SET_UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements EzDLb {
        public LNd998w() {
        }

        @Override // G8.EzDLb
        public void onErrorResponse(int i10, PBNetworkDataModel pBNetworkDataModel, PBNetworkCustomError pBNetworkCustomError) {
            if (pBNetworkCustomError != null) {
                pBNetworkCustomError.getMessage();
            }
            MY3jR.this.a(pBNetworkCustomError);
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.paymentsBank.twofa.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1278MY3jR {
        public /* synthetic */ C1278MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C1278MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements G8.AAnYcst {
        public RFQ3AA8() {
        }

        @Override // G8.AAnYcst
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onResponse(PBNetworkDataModel response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (!(response instanceof K0)) {
                PBNetworkCustomError pBNetworkCustomError = new PBNetworkCustomError();
                Activity activityE = MY3jR.this.e();
                pBNetworkCustomError.setAlertMessage(activityE != null ? activityE.getString(YcaGN.some_went_wrong) : null);
                pBNetworkCustomError.getMessage();
                MY3jR.this.a(pBNetworkCustomError);
                return;
            }
            K0 k10 = response != null ? (K0) response : null;
            if (k10 != null && k10.getResponseCode() == 1100) {
                MY3jR.this.j();
                return;
            }
            if (k10 != null && k10.getResponseCode() == 1101) {
                MY3jR.this.h();
                return;
            }
            PBNetworkCustomError pBNetworkCustomError2 = new PBNetworkCustomError();
            if (TextUtils.isEmpty(k10 != null ? k10.getMessage() : null)) {
                Activity activityE2 = MY3jR.this.e();
                pBNetworkCustomError2.setAlertMessage(activityE2 != null ? activityE2.getString(YcaGN.some_went_wrong) : null);
            } else {
                pBNetworkCustomError2.setAlertMessage(k10 != null ? k10.getMessage() : null);
            }
            pBNetworkCustomError2.getMessage();
            MY3jR.this.a(pBNetworkCustomError2);
        }
    }

    public MY3jR(Activity activity, String str) {
        DeviceBindingConfig deviceBindingConfig;
        DeviceBindingConfig deviceBindingConfig2;
        Intent intent;
        Bundle extras;
        Intent intent2;
        Intent intent3;
        this.f2094a = activity;
        if (((activity == null || (intent3 = activity.getIntent()) == null) ? null : intent3.getExtras()) != null) {
            Activity activity2 = this.f2094a;
            Boolean boolValueOf = (activity2 == null || (intent2 = activity2.getIntent()) == null) ? null : Boolean.valueOf(intent2.hasExtra(str));
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                Activity activity3 = this.f2094a;
                Serializable serializable = (activity3 == null || (intent = activity3.getIntent()) == null || (extras = intent.getExtras()) == null) ? null : extras.getSerializable(str);
                PBAuthServiceV2 pBAuthServiceV2 = serializable instanceof PBAuthServiceV2 ? (PBAuthServiceV2) serializable : null;
                this.f2095b = pBAuthServiceV2;
                if (pBAuthServiceV2 != null) {
                    pBAuthServiceV2.getIsBankAuthDeb();
                }
            }
        }
        PBAuthServiceV2 pBAuthServiceV3 = this.f2095b;
        if (pBAuthServiceV3 != null && (deviceBindingConfig2 = pBAuthServiceV3.getDeviceBindingConfig()) != null) {
            deviceBindingConfig2.getIsForceDeviceBinding();
        }
        PBAuthServiceV2 pBAuthServiceV4 = this.f2095b;
        if (pBAuthServiceV4 != null && (deviceBindingConfig = pBAuthServiceV4.getDeviceBindingConfig()) != null) {
            deviceBindingConfig.getFlowName();
        }
        try {
            PBAuthStore pBAuthStore = PBAuthStore.INSTANCE;
            if ((pBAuthStore != null ? pBAuthStore.getPbServiceDelegate() : null) != null) {
                this.f2096c = pBAuthStore.getPbServiceDelegate();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        l();
    }

    public final void a(Bundle bundle, Uri.Builder builder) {
        bundle.putString("featuretype", PaymentBankConstants.FEATURE_WITHOUT_PASS);
        bundle.putString("open_screen", "oauth_sdk");
        bundle.putString("oauth_flow", PaymentBankConstants.ACTION_SET_PASSCODE);
        bundle.putString("callback_required", "true");
        builder.appendQueryParameter("featuretype", PaymentBankConstants.FEATURE_WITHOUT_PASS);
        builder.appendQueryParameter("open_screen", "oauth_sdk");
        builder.appendQueryParameter("oauth_flow", PaymentBankConstants.ACTION_SET_PASSCODE);
        builder.appendQueryParameter("callback_required", "true");
    }

    public final void b() {
        PBAuthStore pBAuthStore = PBAuthStore.INSTANCE;
        if (pBAuthStore.getPbAuthService() != null) {
            this.f2098e = true;
            this.f2095b = pBAuthStore.getPbAuthService();
            l();
        }
    }

    public final void c() {
        AppCompatActivity appCompatActivity;
        PBAuthServiceV2 pBAuthServiceV2 = this.f2095b;
        DeviceBindingManager deviceBindingManager = new DeviceBindingManager(pBAuthServiceV2 != null ? pBAuthServiceV2.getDeviceBindingConfig() : null);
        PBAuthServiceV2 pBAuthServiceV3 = this.f2095b;
        if (pBAuthServiceV3 == null || !pBAuthServiceV3.getIsBankAuthDeb()) {
            if (deviceBindingManager.isDeviceBindingExist()) {
                d();
                return;
            }
            Activity activity = this.f2094a;
            appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
            Intrinsics.checkNotNull(appCompatActivity);
            deviceBindingManager.initiateDeviceBinding(appCompatActivity, this);
            return;
        }
        if (deviceBindingManager.isBankDeviceBindingExist()) {
            d();
            return;
        }
        Activity activity2 = this.f2094a;
        appCompatActivity = activity2 instanceof AppCompatActivity ? (AppCompatActivity) activity2 : null;
        Intrinsics.checkNotNull(appCompatActivity);
        deviceBindingManager.initiateBankDeviceBinding(appCompatActivity, this);
    }

    public final void d() {
        Boolean boolValueOf;
        PBAuthServiceV2 pBAuthServiceV2 = this.f2095b;
        PasscodeSetStatus isPasscodeExist = pBAuthServiceV2 != null ? pBAuthServiceV2.getIsPasscodeExist() : null;
        Objects.toString(isPasscodeExist);
        int i10 = isPasscodeExist == null ? -1 : AAnYcst.eszJ2B0a[isPasscodeExist.ordinal()];
        if (i10 == 1) {
            j();
            return;
        }
        if (i10 == 2) {
            String strF = f();
            if (!TextUtils.isEmpty(strF)) {
                boolValueOf = strF != null ? Boolean.valueOf(strF.equals(PasscodeSetStatus.PASSCODE_SET.getPasscodeStatus())) : null;
                Intrinsics.checkNotNull(boolValueOf);
                if (boolValueOf.booleanValue()) {
                    j();
                    return;
                }
            }
            h();
            return;
        }
        if (i10 != 3) {
            return;
        }
        String strF2 = f();
        Boolean boolValueOf2 = strF2 != null ? Boolean.valueOf(strF2.equals(PasscodeSetStatus.PASSCODE_SET_UNKNOWN.getPasscodeStatus())) : null;
        Intrinsics.checkNotNull(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            a();
            return;
        }
        boolValueOf = strF2 != null ? Boolean.valueOf(strF2.equals(PasscodeSetStatus.PASSCODE_SET.getPasscodeStatus())) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (boolValueOf.booleanValue()) {
            j();
        } else {
            h();
        }
    }

    public final Activity e() {
        return this.f2094a;
    }

    public final String f() {
        BankSharedPrefs bankSharedPrefs = BankSharedPrefs.INSTANCE;
        Activity activity = this.f2094a;
        Intrinsics.checkNotNull(activity);
        return bankSharedPrefs.get2FAPasscodeStatus(activity, PasscodeSetStatus.PASSCODE_SET_UNKNOWN.getPasscodeStatus());
    }

    public final void g() {
        PBAuthStore pBAuthStore = PBAuthStore.INSTANCE;
        pBAuthStore.setPbAuthService(this.f2095b);
        pBAuthStore.setPbServiceDelegate(this.f2096c);
        Bundle bundle = new Bundle();
        Uri.Builder builderBuildUpon = Uri.parse(FOuNY.uYRSwDm()).buildUpon();
        try {
            String strRtsRj = ZIAa4n.uTIfLNK0().rtsRj();
            if (TextUtils.isEmpty(strRtsRj)) {
                Intrinsics.checkNotNull(builderBuildUpon);
                a(bundle, builderBuildUpon);
            } else {
                Intrinsics.checkNotNull(strRtsRj);
                List listSplit$default = StringsKt.split$default((CharSequence) strRtsRj, new String[]{"&"}, false, 0, 6, (Object) null);
                Intrinsics.checkNotNull(listSplit$default, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
                List listAsMutableList = TypeIntrinsics.asMutableList(listSplit$default);
                if (!listAsMutableList.isEmpty()) {
                    Iterator it2 = listAsMutableList.iterator();
                    while (it2.hasNext()) {
                        List listSplit$default2 = StringsKt.split$default((CharSequence) it2.next(), new String[]{SFMiYa.EQUAL_TO}, false, 0, 6, (Object) null);
                        Intrinsics.checkNotNull(listSplit$default2, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.String>");
                        List listAsMutableList2 = TypeIntrinsics.asMutableList(listSplit$default2);
                        if (!listAsMutableList2.isEmpty()) {
                            bundle.putString((String) listAsMutableList2.get(0), (String) listAsMutableList2.get(1));
                            builderBuildUpon.appendQueryParameter((String) listAsMutableList2.get(0), (String) listAsMutableList2.get(1));
                        }
                    }
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
            Intrinsics.checkNotNull(builderBuildUpon);
            a(bundle, builderBuildUpon);
        }
        k();
        HicDZW hicDZW = HicDZW.eszJ2B0a;
        Activity activity = this.f2094a;
        Intrinsics.checkNotNull(activity);
        Intrinsics.checkNotNull(builderBuildUpon);
        hicDZW.mTWLV(activity, bundle, hicDZW.aXYSYCVY(builderBuildUpon, null, ""));
        Activity activity2 = this.f2094a;
        if (activity2 != null) {
            activity2.finish();
        }
    }

    public final void h() {
        g();
    }

    public final void i() {
        if (ZIAa4n.uTIfLNK0().rJCQt16().booleanValue()) {
            c();
        } else {
            d();
        }
    }

    public final void j() {
        Activity activity;
        Activity activity2;
        PBAuthServiceV2.PBUIService uiService;
        Intent intent;
        Bundle extras;
        PBAuthServiceV2.PBUIService uiService2;
        PBAuthServiceV2.PBUIService uiService3;
        PBAuthServiceV2.PBUIService uiService4;
        PBAuthServiceV2.PBUIService uiService5;
        if (this.f2095b == null || (activity = this.f2094a) == null) {
            return;
        }
        BankPasscodeActivity.Companion companion = BankPasscodeActivity.INSTANCE;
        Intrinsics.checkNotNull(activity);
        PBAuthServiceV2 pBAuthServiceV2 = this.f2095b;
        String title = (pBAuthServiceV2 == null || (uiService5 = pBAuthServiceV2.getUiService()) == null) ? null : uiService5.getTitle();
        PBAuthServiceV2 pBAuthServiceV3 = this.f2095b;
        String descp = (pBAuthServiceV3 == null || (uiService4 = pBAuthServiceV3.getUiService()) == null) ? null : uiService4.getDescp();
        PBAuthServiceV2 pBAuthServiceV4 = this.f2095b;
        Boolean boolValueOf = (pBAuthServiceV4 == null || (uiService3 = pBAuthServiceV4.getUiService()) == null) ? null : Boolean.valueOf(uiService3.getIsBiometricRequired());
        PBAuthServiceV2 pBAuthServiceV5 = this.f2095b;
        Boolean boolValueOf2 = (pBAuthServiceV5 == null || (uiService2 = pBAuthServiceV5.getUiService()) == null) ? null : Boolean.valueOf(uiService2.getIsForgetPasscodeFlowRequired());
        PBAuthServiceV2 pBAuthServiceV6 = this.f2095b;
        String scope = pBAuthServiceV6 != null ? pBAuthServiceV6.getScope() : null;
        PBAuthServiceV2 pBAuthServiceV7 = this.f2095b;
        String clientId = pBAuthServiceV7 != null ? pBAuthServiceV7.getClientId() : null;
        PBAuthServiceV2 pBAuthServiceV8 = this.f2095b;
        String userToken = pBAuthServiceV8 != null ? pBAuthServiceV8.getUserToken() : null;
        PBAuthServiceV2 pBAuthServiceV9 = this.f2095b;
        String jwToken = pBAuthServiceV9 != null ? pBAuthServiceV9.getJwToken() : null;
        PBAuthServiceV2 pBAuthServiceV10 = this.f2095b;
        String flowType = pBAuthServiceV10 != null ? pBAuthServiceV10.getFlowType() : null;
        PBAuthServiceV2 pBAuthServiceV11 = this.f2095b;
        Boolean boolValueOf3 = pBAuthServiceV11 != null ? Boolean.valueOf(pBAuthServiceV11.getIsSingleUseToken()) : null;
        PBAuthServiceV2 pBAuthServiceV12 = this.f2095b;
        Integer numValueOf = pBAuthServiceV12 != null ? Integer.valueOf(pBAuthServiceV12.getRequestId()) : null;
        Intrinsics.checkNotNull(numValueOf);
        int iIntValue = numValueOf.intValue();
        String strC1pvtY = companion.c1pvtY();
        PBAuthServiceV2 pBAuthServiceV13 = this.f2095b;
        HashMap<String, String> pulseMap = pBAuthServiceV13 != null ? pBAuthServiceV13.getPulseMap() : null;
        PBAuthServiceV2 pBAuthServiceV14 = this.f2095b;
        PB2FAWidgetModel widgetModel = pBAuthServiceV14 != null ? pBAuthServiceV14.getWidgetModel() : null;
        PBAuthServiceV2 pBAuthServiceV15 = this.f2095b;
        String contextId = pBAuthServiceV15 != null ? pBAuthServiceV15.getContextId() : null;
        PBAuthServiceV2 pBAuthServiceV16 = this.f2095b;
        HashMap<String, Object> contextMetaData = pBAuthServiceV16 != null ? pBAuthServiceV16.getContextMetaData() : null;
        PBAuthServiceV2 pBAuthServiceV17 = this.f2095b;
        Boolean boolValueOf4 = pBAuthServiceV17 != null ? Boolean.valueOf(pBAuthServiceV17.getIsLogIdToken()) : null;
        PBAuthServiceV2 pBAuthServiceV18 = this.f2095b;
        boolean isBankAuthDeb = pBAuthServiceV18 != null ? pBAuthServiceV18.getIsBankAuthDeb() : FOuNY.rJCQt16();
        PBAuthServiceV2 pBAuthServiceV19 = this.f2095b;
        boolean isSessionTimedOut = pBAuthServiceV19 != null ? pBAuthServiceV19.getIsSessionTimedOut() : false;
        Activity activity3 = this.f2094a;
        companion.ivfTYNl(activity, title, descp, boolValueOf, boolValueOf2, scope, clientId, userToken, jwToken, flowType, boolValueOf3, iIntValue, strC1pvtY, false, pulseMap, widgetModel, contextId, contextMetaData, boolValueOf4, isBankAuthDeb, isSessionTimedOut, (2097152 & 2097152) != 0 ? false : false, (2097152 & 4194304) != 0 ? null : (activity3 == null || (intent = activity3.getIntent()) == null || (extras = intent.getExtras()) == null) ? null : extras.getString(PaymentBankConstants.ARG_PASSCODE_REQUESTING_VERTICAL_ID));
        PBAuthServiceV2 pBAuthServiceV20 = this.f2095b;
        if ((pBAuthServiceV20 == null || (uiService = pBAuthServiceV20.getUiService()) == null || !uiService.getSkipFinishParentActivity()) && (activity2 = this.f2094a) != null) {
            activity2.finish();
        }
    }

    public final void k() {
        Activity activity = this.f2094a;
        PBAuthServiceV2 pBAuthServiceV2 = this.f2095b;
        HashMap<String, String> pulseMap = pBAuthServiceV2 != null ? pBAuthServiceV2.getPulseMap() : null;
        PBAuthServiceV2 pBAuthServiceV3 = this.f2095b;
        String flowType = pBAuthServiceV3 != null ? pBAuthServiceV3.getFlowType() : null;
        PBAuthServiceV2 pBAuthServiceV4 = this.f2095b;
        FtzTzIH2.aXYSYCVY(activity, "passcode_native_call_h5", "passcode ppbl", pulseMap, flowType, pBAuthServiceV4 != null ? pBAuthServiceV4.getScope() : null);
    }

    public final void l() {
        DeviceBindingConfig deviceBindingConfig;
        DeviceBindingConfig deviceBindingConfig2;
        PBAuthServiceV2 pBAuthServiceV2;
        DeviceBindingConfig deviceBindingConfig3;
        try {
            PBAuthServiceV2 pBAuthServiceV3 = this.f2095b;
            if (pBAuthServiceV3 != null && pBAuthServiceV3.getDeviceBindingConfig() != null && (pBAuthServiceV2 = this.f2095b) != null && (deviceBindingConfig3 = pBAuthServiceV2.getDeviceBindingConfig()) != null) {
                PBAuthServiceV2 pBAuthServiceV4 = this.f2095b;
                deviceBindingConfig3.setFlowName(pBAuthServiceV4 != null ? pBAuthServiceV4.getFlowType() : null);
            }
            PBAuthServiceV2 pBAuthServiceV5 = this.f2095b;
            if (pBAuthServiceV5 != null && (deviceBindingConfig2 = pBAuthServiceV5.getDeviceBindingConfig()) != null) {
                deviceBindingConfig2.getIsForceDeviceBinding();
            }
            PBAuthServiceV2 pBAuthServiceV6 = this.f2095b;
            if (pBAuthServiceV6 == null || (deviceBindingConfig = pBAuthServiceV6.getDeviceBindingConfig()) == null) {
                return;
            }
            deviceBindingConfig.getFlowName();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void m() {
        PBAuthStore.INSTANCE.setPbServiceDelegate(null);
    }

    @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
    public void onBankPasscodeBackPressed() {
        PBServiceDelegate.MY3jR.eszJ2B0a(this);
    }

    @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
    public void onError(boolean z10, PBFailure pBFailure) {
        Activity activity = this.f2094a;
        if (activity != null) {
            activity.finish();
        }
        if (this.f2096c != null) {
            if (pBFailure != null) {
                pBFailure.name();
            }
            PBServiceDelegate pBServiceDelegate = this.f2096c;
            if (pBServiceDelegate != null) {
                pBServiceDelegate.onError(z10, pBFailure);
            }
            m();
        }
    }

    @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
    public void onSuccess(PBSucess pBSucess) {
        if (pBSucess == PBSucess.DEVICE_BINDING_SUCCESS) {
            pBSucess.name();
            d();
        }
    }

    public final void a() {
        com.paytmbank.bankCommon.utils.MY3jR mY3jR = com.paytmbank.bankCommon.utils.MY3jR.eszJ2B0a;
        Activity activity = this.f2094a;
        Intrinsics.checkNotNull(activity);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        LNd998w lNd998w = new LNd998w();
        PBCommonNetworkCall.VerticalId verticalId = PBCommonNetworkCall.VerticalId.PB_CASA;
        PBCommonNetworkCall.UserFacing userFacing = PBCommonNetworkCall.UserFacing.USER_FACING;
        String simpleName = MY3jR.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        IGWlX iGWlXEszJ2B0a = mY3jR.eszJ2B0a(activity, rfq3aa8, lNd998w, verticalId, userFacing, simpleName, (64 & 64) != 0 ? SDKConstants.WALLET_FLOW_TYPE_BANK_AUTH : null);
        if (iGWlXEszJ2B0a != null) {
            if (Lx1jI.eGN7m5(this.f2094a)) {
                Activity activity2 = this.f2094a;
                RkdvoZ.eszJ2B0a(activity2 != null ? activity2.getApplicationContext() : null).aXYSYCVY(iGWlXEszJ2B0a);
            } else {
                IJQvNt iJQvNt = IJQvNt.eszJ2B0a;
                Activity activity3 = this.f2094a;
                Intrinsics.checkNotNull(activity3);
                iJQvNt.eszJ2B0a(iGWlXEszJ2B0a, activity3);
            }
        }
    }

    public final void a(PBNetworkCustomError pBNetworkCustomError) {
        if (this.f2096c != null) {
            if (pBNetworkCustomError != null) {
                pBNetworkCustomError.getMessage();
            }
            PBFailure pBFailure = PBFailure.SET_PASSCODE_FAILURE;
            pBFailure.setNetworkCustomError(pBNetworkCustomError);
            PBServiceDelegate pBServiceDelegate = this.f2096c;
            if (pBServiceDelegate != null) {
                pBServiceDelegate.onError(false, pBFailure);
            }
            m();
        }
        Activity activity = this.f2094a;
        if (activity != null) {
            activity.finish();
        }
    }
}
