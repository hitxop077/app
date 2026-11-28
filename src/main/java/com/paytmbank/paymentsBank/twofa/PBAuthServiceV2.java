package com.paytmbank.paymentsBank.twofa;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\r\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001PB\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001e\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\u001e\u0010\u0011\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u001e\u0010\u0014\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR \u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020$8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010*\"\u0004\b+\u0010,R \u0010-\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R>\u00103\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u000104j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u0001`58\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R \u0010:\u001a\u0004\u0018\u00010;8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R \u0010@\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\b\"\u0004\bB\u0010\nR>\u0010C\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020D\u0018\u000104j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020D\u0018\u0001`58\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u00107\"\u0004\bF\u00109R\u001e\u0010G\u001a\u00020)8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010*\"\u0004\bI\u0010,R\u001e\u0010J\u001a\u00020)8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010*\"\u0004\bK\u0010,R\u001e\u0010L\u001a\u00020)8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010*\"\u0004\bM\u0010,R\u001e\u0010N\u001a\u00020)8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010*\"\u0004\bO\u0010,¨\u0006Q"}, d2 = {"Lcom/paytmbank/paymentsBank/twofa/PBAuthServiceV2;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/paymentsBank/pblibalias/BankIJRPaytmBankDataModel;", "<init>", "()V", "scope", "", "getScope", "()Ljava/lang/String;", "setScope", "(Ljava/lang/String;)V", "clientId", "getClientId", "setClientId", "userToken", "getUserToken", "setUserToken", "jwToken", "getJwToken", "setJwToken", "flowType", "getFlowType", "setFlowType", "uiService", "Lcom/paytmbank/paymentsBank/twofa/PBAuthServiceV2$PBUIService;", "getUiService", "()Lcom/paytmbank/paymentsBank/twofa/PBAuthServiceV2$PBUIService;", "setUiService", "(Lcom/paytmbank/paymentsBank/twofa/PBAuthServiceV2$PBUIService;)V", "requestId", "", "getRequestId", "()I", "setRequestId", "(I)V", SDKConstants.AUTH_PASS_CODE_EXIST, "Lcom/paytmbank/paymentsBank/twofa/PasscodeSetStatus;", "()Lcom/paytmbank/paymentsBank/twofa/PasscodeSetStatus;", "setPasscodeExist", "(Lcom/paytmbank/paymentsBank/twofa/PasscodeSetStatus;)V", PaymentBankConstants.ARG_BANK_IS_SINGLE_USE_TOKEN, "", "()Z", "setSingleUseToken", "(Z)V", "widgetModel", "Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel;", "getWidgetModel", "()Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel;", "setWidgetModel", "(Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel;)V", "pulseMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getPulseMap", "()Ljava/util/HashMap;", "setPulseMap", "(Ljava/util/HashMap;)V", "deviceBindingConfig", "Lcom/paytmbank/paymentsBank/twofa/DeviceBindingConfig;", "getDeviceBindingConfig", "()Lcom/paytmbank/paymentsBank/twofa/DeviceBindingConfig;", "setDeviceBindingConfig", "(Lcom/paytmbank/paymentsBank/twofa/DeviceBindingConfig;)V", "contextId", "getContextId", "setContextId", "contextMetaData", "", "getContextMetaData", "setContextMetaData", "skipPasscodeValidationForSetPasscode", "getSkipPasscodeValidationForSetPasscode", "setSkipPasscodeValidationForSetPasscode", "isLogIdToken", "setLogIdToken", "isBankAuthDeb", "setBankAuthDeb", "isSessionTimedOut", "setSessionTimedOut", "PBUIService", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBAuthServiceV2 extends PBNetworkDataModel {

    @SerializedName("contextId")
    private String contextId;

    @SerializedName("contextMetaData")
    private HashMap<String, Object> contextMetaData;

    @SerializedName("deviceBindingConfig")
    private DeviceBindingConfig deviceBindingConfig;

    @SerializedName("isBankAuthDeb")
    private boolean isBankAuthDeb;

    @SerializedName("isLogIdToken")
    private boolean isLogIdToken;

    @SerializedName("isSessionTimedOut")
    private boolean isSessionTimedOut;

    @SerializedName("pulseMap")
    private HashMap<String, String> pulseMap;

    @SerializedName("requestId")
    private int requestId;

    @SerializedName("skipPasscodeValidationForSetPasscode")
    private boolean skipPasscodeValidationForSetPasscode;

    @SerializedName("uiService")
    private PBUIService uiService;

    @SerializedName("widgetModel")
    private PB2FAWidgetModel widgetModel;

    @SerializedName("scope")
    private String scope = "";

    @SerializedName("clientId")
    private String clientId = "";

    @SerializedName("userToken")
    private String userToken = "";

    @SerializedName("jwToken")
    private String jwToken = "";

    @SerializedName("flowType")
    private String flowType = "";

    @SerializedName(SDKConstants.AUTH_PASS_CODE_EXIST)
    private PasscodeSetStatus isPasscodeExist = PasscodeSetStatus.PASSCODE_SET_UNKNOWN;

    @SerializedName(PaymentBankConstants.ARG_BANK_IS_SINGLE_USE_TOKEN)
    private boolean isSingleUseToken = true;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001e\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/paytmbank/paymentsBank/twofa/PBAuthServiceV2$PBUIService;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/paymentsBank/pblibalias/BankIJRPaytmBankDataModel;", "<init>", "()V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "descp", "getDescp", "setDescp", "isBiometricRequired", "", "()Z", "setBiometricRequired", "(Z)V", "isForgetPasscodeFlowRequired", "setForgetPasscodeFlowRequired", "skipFinishParentActivity", "getSkipFinishParentActivity", "setSkipFinishParentActivity", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PBUIService extends PBNetworkDataModel {

        @SerializedName("skipFinishParentActivity")
        private boolean skipFinishParentActivity;

        @SerializedName("title")
        private String title = "";

        @SerializedName("descp")
        private String descp = "";

        @SerializedName("isBiometricRequired")
        private boolean isBiometricRequired = true;

        @SerializedName("isForgetPasscodeFlowRequired")
        private boolean isForgetPasscodeFlowRequired = true;

        public final String getDescp() {
            return this.descp;
        }

        public final boolean getSkipFinishParentActivity() {
            return this.skipFinishParentActivity;
        }

        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: isBiometricRequired, reason: from getter */
        public final boolean getIsBiometricRequired() {
            return this.isBiometricRequired;
        }

        /* JADX INFO: renamed from: isForgetPasscodeFlowRequired, reason: from getter */
        public final boolean getIsForgetPasscodeFlowRequired() {
            return this.isForgetPasscodeFlowRequired;
        }

        public final void setBiometricRequired(boolean z10) {
            this.isBiometricRequired = z10;
        }

        public final void setDescp(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.descp = str;
        }

        public final void setForgetPasscodeFlowRequired(boolean z10) {
            this.isForgetPasscodeFlowRequired = z10;
        }

        public final void setSkipFinishParentActivity(boolean z10) {
            this.skipFinishParentActivity = z10;
        }

        public final void setTitle(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.title = str;
        }
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getContextId() {
        return this.contextId;
    }

    public final HashMap<String, Object> getContextMetaData() {
        return this.contextMetaData;
    }

    public final DeviceBindingConfig getDeviceBindingConfig() {
        return this.deviceBindingConfig;
    }

    public final String getFlowType() {
        return this.flowType;
    }

    public final String getJwToken() {
        return this.jwToken;
    }

    public final HashMap<String, String> getPulseMap() {
        return this.pulseMap;
    }

    public final int getRequestId() {
        return this.requestId;
    }

    public final String getScope() {
        return this.scope;
    }

    public final boolean getSkipPasscodeValidationForSetPasscode() {
        return this.skipPasscodeValidationForSetPasscode;
    }

    public final PBUIService getUiService() {
        return this.uiService;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public final PB2FAWidgetModel getWidgetModel() {
        return this.widgetModel;
    }

    /* JADX INFO: renamed from: isBankAuthDeb, reason: from getter */
    public final boolean getIsBankAuthDeb() {
        return this.isBankAuthDeb;
    }

    /* JADX INFO: renamed from: isLogIdToken, reason: from getter */
    public final boolean getIsLogIdToken() {
        return this.isLogIdToken;
    }

    /* JADX INFO: renamed from: isPasscodeExist, reason: from getter */
    public final PasscodeSetStatus getIsPasscodeExist() {
        return this.isPasscodeExist;
    }

    /* JADX INFO: renamed from: isSessionTimedOut, reason: from getter */
    public final boolean getIsSessionTimedOut() {
        return this.isSessionTimedOut;
    }

    /* JADX INFO: renamed from: isSingleUseToken, reason: from getter */
    public final boolean getIsSingleUseToken() {
        return this.isSingleUseToken;
    }

    public final void setBankAuthDeb(boolean z10) {
        this.isBankAuthDeb = z10;
    }

    public final void setClientId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clientId = str;
    }

    public final void setContextId(String str) {
        this.contextId = str;
    }

    public final void setContextMetaData(HashMap<String, Object> map) {
        this.contextMetaData = map;
    }

    public final void setDeviceBindingConfig(DeviceBindingConfig deviceBindingConfig) {
        this.deviceBindingConfig = deviceBindingConfig;
    }

    public final void setFlowType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.flowType = str;
    }

    public final void setJwToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jwToken = str;
    }

    public final void setLogIdToken(boolean z10) {
        this.isLogIdToken = z10;
    }

    public final void setPasscodeExist(PasscodeSetStatus passcodeSetStatus) {
        Intrinsics.checkNotNullParameter(passcodeSetStatus, "<set-?>");
        this.isPasscodeExist = passcodeSetStatus;
    }

    public final void setPulseMap(HashMap<String, String> map) {
        this.pulseMap = map;
    }

    public final void setRequestId(int i10) {
        this.requestId = i10;
    }

    public final void setScope(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scope = str;
    }

    public final void setSessionTimedOut(boolean z10) {
        this.isSessionTimedOut = z10;
    }

    public final void setSingleUseToken(boolean z10) {
        this.isSingleUseToken = z10;
    }

    public final void setSkipPasscodeValidationForSetPasscode(boolean z10) {
        this.skipPasscodeValidationForSetPasscode = z10;
    }

    public final void setUiService(PBUIService pBUIService) {
        this.uiService = pBUIService;
    }

    public final void setUserToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userToken = str;
    }

    public final void setWidgetModel(PB2FAWidgetModel pB2FAWidgetModel) {
        this.widgetModel = pB2FAWidgetModel;
    }
}
