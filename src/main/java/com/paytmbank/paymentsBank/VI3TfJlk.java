package com.paytmbank.paymentsBank;

import G8.ANdw3bYe;
import G8.C7hy1o;
import G8.YcaGN;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import com.paytmbank.bankCommon.utils.PasscodeEncryption;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.payments.h5.bridge.BankTokenRefreshListener;
import com.paytmbank.paymentsBank.twofa.DeviceBindingConfig;
import com.paytmbank.paymentsBank.twofa.PBAuthServiceV2;
import com.paytmbank.paymentsBank.twofa.PBAuthStore;
import com.paytmbank.paymentsBank.twofa.PBFailure;
import com.paytmbank.paymentsBank.twofa.PBServiceDelegate;
import com.paytmbank.paymentsBank.twofa.PBSucess;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VI3TfJlk implements ANdw3bYe {
    public static String aXYSYCVY;
    public static String eLbhX59K;
    public static final VI3TfJlk eszJ2B0a = new VI3TfJlk();
    public static PBCommonNetworkCall.VerticalId zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PBServiceDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Activity f1956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BankTokenRefreshListener f1957b;

        public AAnYcst(Activity activity, BankTokenRefreshListener bankTokenRefreshListener) {
            this.f1956a = activity;
            this.f1957b = bankTokenRefreshListener;
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onBankPasscodeBackPressed() {
            PBServiceDelegate.MY3jR.eszJ2B0a(this);
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onError(boolean z10, PBFailure pBFailure) {
            String strName;
            PBUtils.INSTANCE.sendCustomHawkeyeEvent(this.f1956a, "BankTokenStore", "initiateBankPasscode", "", "Inside onError error: " + pBFailure + ", isUserCancelled: " + z10 + " ");
            BankTokenRefreshListener bankTokenRefreshListener = this.f1957b;
            if (bankTokenRefreshListener != null) {
                if (pBFailure == null || (strName = pBFailure.name()) == null) {
                    strName = "";
                }
                bankTokenRefreshListener.onError(strName, z10);
            }
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onSuccess(PBSucess pBSucess) {
            String token;
            if (pBSucess != null) {
                pBSucess.getToken();
            }
            PBUtils.INSTANCE.sendCustomHawkeyeEvent(this.f1956a, "BankTokenStore", "initiateBankPasscode", "", "Inside onSuccess pbSuccess: " + pBSucess);
            if (pBSucess != null && (token = pBSucess.getToken()) != null) {
                VI3TfJlk.eszJ2B0a.osx7Pl0E(token);
            }
            BankTokenRefreshListener bankTokenRefreshListener = this.f1957b;
            if (bankTokenRefreshListener != null) {
                bankTokenRefreshListener.onSuccess();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PBCommonNetworkCall.VerticalId.values().length];
            try {
                iArr[PBCommonNetworkCall.VerticalId.PB_CASA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PBCommonNetworkCall.VerticalId.PB_WALLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PBCommonNetworkCall.VerticalId.PB_CONTACT_DISCOVERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PBCommonNetworkCall.VerticalId.PB_H5.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Bv3FS f1959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f1960c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Activity f1961d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Bv3FS bv3FS, String str, Activity activity, Continuation continuation) {
            super(2, continuation);
            this.f1959b = bv3FS;
            this.f1960c = str;
            this.f1961d = activity;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new RFQ3AA8(this.f1959b, this.f1960c, this.f1961d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1958a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Bv3FS bv3FS = this.f1959b;
                String str = this.f1960c;
                this.f1958a = 1;
                if (bv3FS.ivfTYNl("", str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            aedbszp.MY3jR.aXYSYCVY(this.f1961d).zDWsfFRp(new Intent(PaymentBankConstants.TEMP_LOGOUT));
            C7hy1o.eszJ2B0a = false;
            VI3TfJlk.eszJ2B0a.ivfTYNl();
            return Unit.INSTANCE;
        }
    }

    public final PBAuthServiceV2 aXYSYCVY(Activity activity, String str, String str2, PBCommonNetworkCall.VerticalId verticalId, boolean z10, boolean z11) {
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("bank_2fa_client_id");
        if (stringFromGTM == null) {
            stringFromGTM = "";
        }
        if (stringFromGTM.length() == 0) {
            stringFromGTM = "bank-oauth-androidapp-default-prod";
        }
        String stringFromGTM2 = PaymentsBankHelper.getImplListener().getStringFromGTM("bank_2fa_client_secret");
        if (stringFromGTM2 == null) {
            stringFromGTM2 = "";
        }
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(activity);
        String jWTAuthToken$paymentsbank_consumerAppRelease = PBUtils.INSTANCE.getJWTAuthToken$paymentsbank_consumerAppRelease(stringFromGTM, stringFromGTM2);
        PBAuthServiceV2 pBAuthServiceV2 = new PBAuthServiceV2();
        String stringFromGTM3 = PaymentsBankHelper.getImplListener().getStringFromGTM("bank_2fa_scope");
        String str3 = stringFromGTM3 != null ? stringFromGTM3 : "";
        if (str3.length() == 0) {
            str3 = "login";
        }
        pBAuthServiceV2.setScope(str3);
        pBAuthServiceV2.setRequestId(1234);
        pBAuthServiceV2.setClientId(stringFromGTM);
        pBAuthServiceV2.setJwToken(jWTAuthToken$paymentsbank_consumerAppRelease);
        pBAuthServiceV2.setUserToken(strZDWsfFRp);
        PBAuthServiceV2.PBUIService pBUIService = new PBAuthServiceV2.PBUIService();
        pBUIService.setTitle(activity.getString(YcaGN.fd_passcode_title));
        pBUIService.setDescp(activity.getString(YcaGN.p2b_passocde_subtitle));
        pBUIService.setSkipFinishParentActivity(z11);
        pBAuthServiceV2.setUiService(pBUIService);
        String stringFromGTM4 = PaymentsBankHelper.getImplListener().getStringFromGTM("bank_2fa_flow_type");
        if (stringFromGTM4 == null || stringFromGTM4.length() == 0) {
            stringFromGTM4 = SDKConstants.WALLET_FLOW_TYPE_BANK_AUTH;
        }
        pBAuthServiceV2.setFlowType(stringFromGTM4);
        pBAuthServiceV2.setBankAuthDeb(true);
        Bundle bundle = new Bundle();
        bundle.putString("AUTH_FLOW_NAME", str);
        bundle.putString("EVENT_KEY_SCREEN_NAME", str2);
        bundle.putString("AUTH_FLOW_VERTICAL_NAME", verticalId.value);
        pBAuthServiceV2.setDeviceBindingConfig(eszJ2B0a(bundle));
        pBAuthServiceV2.setSessionTimedOut(z10);
        return pBAuthServiceV2;
    }

    public PBCommonNetworkCall.VerticalId dUI84() {
        return zDWsfFRp;
    }

    public Object eLbhX59K(PBCommonNetworkCall.VerticalId verticalId, Activity activity, String str, Continuation continuation) {
        Bv3FS.MY3jR mY3jR = Bv3FS.eLbhX59K;
        JQAVH.MY3jR mY3jR2 = JQAVH.aXYSYCVY;
        Application application = activity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        JQAVH jqavhEszJ2B0a = mY3jR2.eszJ2B0a(application);
        Lx1jI.MY3jR mY3jR3 = Lx1jI.aXYSYCVY;
        Application application2 = activity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
        Bv3FS bv3FSAXYSYCVY = mY3jR.aXYSYCVY(jqavhEszJ2B0a, mY3jR3.eszJ2B0a(application2));
        PBUtils.INSTANCE.sendCustomHawkeyeEvent(activity, "BankTokenStore", p497q7.SFMiYa.OAUTH_LOGOUT, "", "Inside logout, verticalId : " + verticalId + " , token : " + str);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new RFQ3AA8(bv3FSAXYSYCVY, str, activity, null), 3, null);
        return Unit.INSTANCE;
    }

    public final DeviceBindingConfig eszJ2B0a(Bundle bundle) {
        return new DeviceBindingConfig(bundle.getString("AUTH_FLOW_NAME", ""), bundle.getString("EVENT_KEY_SCREEN_NAME", ""), bundle.getString("AUTH_FLOW_VERTICAL_NAME", ""));
    }

    @Override // G8.ANdw3bYe
    public void initiateBankPasscode(Activity activity, PBCommonNetworkCall.VerticalId verticalId, String flowName, String screenName, String passcodeState, BankTokenRefreshListener bankTokenRefreshListener, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(passcodeState, "passcodeState");
        if (rjljd6i(verticalId)) {
            zDWsfFRp = verticalId;
            PBUtils.INSTANCE.sendCustomHawkeyeEvent(activity, "BankTokenStore", "initiateBankPasscode", "", "Inside initiateBankPasscode, verticalId : " + verticalId + " , flowName : " + flowName + ", screenName : " + screenName + " , passcodeState : " + passcodeState + ", isSessionTimedOut : " + z10 + " ");
            PBAuthServiceV2 pBAuthServiceV2AXYSYCVY = aXYSYCVY(activity, flowName, screenName, verticalId, z10, z11);
            AAnYcst aAnYcst = new AAnYcst(activity, bankTokenRefreshListener);
            PBAuthStore pBAuthStore = PBAuthStore.INSTANCE;
            pBAuthStore.setPbAuthService(pBAuthServiceV2AXYSYCVY);
            pBAuthStore.setPbServiceDelegate(aAnYcst);
            com.paytmbank.paymentsBank.twofa.MY3jR mY3jR = new com.paytmbank.paymentsBank.twofa.MY3jR(activity, "bank_auth_cred_v2");
            mY3jR.b();
            mY3jR.i();
        }
    }

    public final void ivfTYNl() {
        aXYSYCVY = null;
        eLbhX59K = null;
        zDWsfFRp = null;
    }

    public String oZ7qYn(PBCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        if (rjljd6i(verticalId)) {
            return aXYSYCVY;
        }
        return null;
    }

    public final void osx7Pl0E(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        eLbhX59K = null;
        aXYSYCVY = token;
    }

    public final boolean rjljd6i(PBCommonNetworkCall.VerticalId verticalId) {
        int i10 = MY3jR.eszJ2B0a[verticalId.ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5;
    }

    public String zDWsfFRp(PBCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        if (!rjljd6i(verticalId)) {
            return null;
        }
        String str = aXYSYCVY;
        if (str != null && eLbhX59K == null) {
            eLbhX59K = PasscodeEncryption.INSTANCE.encryptToken(str);
        }
        return eLbhX59K;
    }

    public final void zPJpxWz(PBCommonNetworkCall.VerticalId vertical) {
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        zDWsfFRp = vertical;
    }
}
