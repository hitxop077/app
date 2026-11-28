package com.paytmbank.bankCommon.data.bankscope;

import G8.ANdw3bYe;
import android.app.Activity;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.payments.h5.bridge.BankTokenRefreshListener;
import com.paytmbank.paymentsBank.VI3TfJlk;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u0004\u0018\u00010\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\u0004\u0018\u00010\u00072\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ,\u0010\u000f\u001a\u00020\u000e2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\u000f\u0010\u0010JU\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010\u0003¨\u0006 "}, d2 = {"Lcom/paytmbank/bankCommon/data/bankscope/BankTokenManager;", "LG8/ANdw3bYe;", "<init>", "()V", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "Lcom/paytmbank/paymentsBank/pblibalias/BankCJRCommonNetworkCallVerticalId;", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "", "getToken", "(Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;)Ljava/lang/String;", "getENCToken", "Landroid/app/Activity;", "activity", "token", "", SFMiYa.OAUTH_LOGOUT, "(Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;Landroid/app/Activity;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flowName", "screenName", "passcodeState", "Lcom/paytmbank/payments/h5/bridge/BankTokenRefreshListener;", "bankTokenRefreshListener", "", "isSessionTimedOut", "skipFinishParentActivity", "initiateBankPasscode", "(Landroid/app/Activity;Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytmbank/payments/h5/bridge/BankTokenRefreshListener;ZZ)V", "getPassCodeVerticaLID", "()Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "setToken", "(Ljava/lang/String;)V", "clearToken", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankTokenManager implements ANdw3bYe {
    public static final BankTokenManager INSTANCE = new BankTokenManager();

    private BankTokenManager() {
    }

    public final void clearToken() {
        VI3TfJlk.eszJ2B0a.ivfTYNl();
    }

    public String getENCToken(PBCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        return VI3TfJlk.eszJ2B0a.zDWsfFRp(verticalId);
    }

    public PBCommonNetworkCall.VerticalId getPassCodeVerticaLID() {
        return VI3TfJlk.eszJ2B0a.dUI84();
    }

    public String getToken(PBCommonNetworkCall.VerticalId verticalId) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        return VI3TfJlk.eszJ2B0a.oZ7qYn(verticalId);
    }

    @Override // G8.ANdw3bYe
    public void initiateBankPasscode(Activity activity, PBCommonNetworkCall.VerticalId verticalId, String flowName, String screenName, String passcodeState, BankTokenRefreshListener bankTokenRefreshListener, boolean isSessionTimedOut, boolean skipFinishParentActivity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(passcodeState, "passcodeState");
        VI3TfJlk.eszJ2B0a.initiateBankPasscode(activity, verticalId, flowName, screenName, passcodeState, bankTokenRefreshListener, isSessionTimedOut, skipFinishParentActivity);
    }

    public Object logout(PBCommonNetworkCall.VerticalId verticalId, Activity activity, String str, Continuation<? super Unit> continuation) {
        Object objELbhX59K = VI3TfJlk.eszJ2B0a.eLbhX59K(verticalId, activity, str, continuation);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }

    public final void setToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        VI3TfJlk.eszJ2B0a.osx7Pl0E(token);
    }
}
