package com.paytmbank.bankmt.mtwallet.models;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b9\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0097\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012(\b\u0002\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010?\u001a\u00020\u0004HÆ\u0003J\t\u0010@\u001a\u00020\u0004HÆ\u0003J\t\u0010A\u001a\u00020\u0004HÆ\u0003J\t\u0010B\u001a\u00020\u0004HÆ\u0003J\t\u0010C\u001a\u00020\u0004HÆ\u0003J\t\u0010D\u001a\u00020\nHÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010F\u001a\u00020\u000eHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010H\u001a\u00020\u0012HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0004HÆ\u0003J)\u0010J\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u0017HÆ\u0003J§\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042(\b\u0002\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u0017HÆ\u0001J\u0013\u0010L\u001a\u00020\u000e2\b\u0010M\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010N\u001a\u00020\nHÖ\u0001J\t\u0010O\u001a\u00020\u0004HÖ\u0001R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010.\"\u0004\b/\u00100R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001b\"\u0004\b:\u0010\u001dR:\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006P"}, d2 = {"Lcom/paytmbank/bankmt/mtwallet/models/TwoFaWalletAuthModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lcom/paytmbank/bankmt/libalias/MTIJRDataModel;", "scope", "", "clientId", "userToken", "jwToken", "flowType", "requestId", "", "passcodeStatus", "Lcom/paytmbank/bankmt/mtwallet/models/TwoFaPassCodeStatus;", PaymentBankConstants.ARG_BANK_IS_SINGLE_USE_TOKEN, "", "twoFaWalletAuthUIModel", "Lcom/paytmbank/bankmt/mtwallet/models/TwoFaWalletAuthUI;", "deviceBindingConfig", "Lcom/paytmbank/bankmt/mtwallet/models/DeviceBindingConfig;", "contextId", "contextMetaData", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/paytmbank/bankmt/mtwallet/models/TwoFaPassCodeStatus;ZLcom/paytmbank/bankmt/mtwallet/models/TwoFaWalletAuthUI;Lcom/paytmbank/bankmt/mtwallet/models/DeviceBindingConfig;Ljava/lang/String;Ljava/util/HashMap;)V", "getScope", "()Ljava/lang/String;", "setScope", "(Ljava/lang/String;)V", "getClientId", "setClientId", "getUserToken", "setUserToken", "getJwToken", "setJwToken", "getFlowType", "setFlowType", "getRequestId", "()I", "setRequestId", "(I)V", "getPasscodeStatus", "()Lcom/paytmbank/bankmt/mtwallet/models/TwoFaPassCodeStatus;", "setPasscodeStatus", "(Lcom/paytmbank/bankmt/mtwallet/models/TwoFaPassCodeStatus;)V", "()Z", "setSingleUseToken", "(Z)V", "getTwoFaWalletAuthUIModel", "()Lcom/paytmbank/bankmt/mtwallet/models/TwoFaWalletAuthUI;", "setTwoFaWalletAuthUIModel", "(Lcom/paytmbank/bankmt/mtwallet/models/TwoFaWalletAuthUI;)V", "getDeviceBindingConfig", "()Lcom/paytmbank/bankmt/mtwallet/models/DeviceBindingConfig;", "setDeviceBindingConfig", "(Lcom/paytmbank/bankmt/mtwallet/models/DeviceBindingConfig;)V", "getContextId", "setContextId", "getContextMetaData", "()Ljava/util/HashMap;", "setContextMetaData", "(Ljava/util/HashMap;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TwoFaWalletAuthModel implements IJRDataModel {
    private String clientId;
    private String contextId;
    private HashMap<String, Object> contextMetaData;
    private DeviceBindingConfig deviceBindingConfig;
    private String flowType;
    private boolean isSingleUseToken;
    private String jwToken;
    private TwoFaPassCodeStatus passcodeStatus;
    private int requestId;
    private String scope;
    private TwoFaWalletAuthUI twoFaWalletAuthUIModel;
    private String userToken;

    public TwoFaWalletAuthModel(String scope, String clientId, String userToken, String jwToken, String flowType, int i10, TwoFaPassCodeStatus twoFaPassCodeStatus, boolean z10, TwoFaWalletAuthUI twoFaWalletAuthUI, DeviceBindingConfig deviceBindingConfig, String str, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(userToken, "userToken");
        Intrinsics.checkNotNullParameter(jwToken, "jwToken");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(deviceBindingConfig, "deviceBindingConfig");
        this.scope = scope;
        this.clientId = clientId;
        this.userToken = userToken;
        this.jwToken = jwToken;
        this.flowType = flowType;
        this.requestId = i10;
        this.passcodeStatus = twoFaPassCodeStatus;
        this.isSingleUseToken = z10;
        this.twoFaWalletAuthUIModel = twoFaWalletAuthUI;
        this.deviceBindingConfig = deviceBindingConfig;
        this.contextId = str;
        this.contextMetaData = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TwoFaWalletAuthModel copy$default(TwoFaWalletAuthModel twoFaWalletAuthModel, String str, String str2, String str3, String str4, String str5, int i10, TwoFaPassCodeStatus twoFaPassCodeStatus, boolean z10, TwoFaWalletAuthUI twoFaWalletAuthUI, DeviceBindingConfig deviceBindingConfig, String str6, HashMap map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = twoFaWalletAuthModel.scope;
        }
        if ((i11 & 2) != 0) {
            str2 = twoFaWalletAuthModel.clientId;
        }
        if ((i11 & 4) != 0) {
            str3 = twoFaWalletAuthModel.userToken;
        }
        if ((i11 & 8) != 0) {
            str4 = twoFaWalletAuthModel.jwToken;
        }
        if ((i11 & 16) != 0) {
            str5 = twoFaWalletAuthModel.flowType;
        }
        if ((i11 & 32) != 0) {
            i10 = twoFaWalletAuthModel.requestId;
        }
        if ((i11 & 64) != 0) {
            twoFaPassCodeStatus = twoFaWalletAuthModel.passcodeStatus;
        }
        if ((i11 & 128) != 0) {
            z10 = twoFaWalletAuthModel.isSingleUseToken;
        }
        if ((i11 & 256) != 0) {
            twoFaWalletAuthUI = twoFaWalletAuthModel.twoFaWalletAuthUIModel;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            deviceBindingConfig = twoFaWalletAuthModel.deviceBindingConfig;
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str6 = twoFaWalletAuthModel.contextId;
        }
        if ((i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            map = twoFaWalletAuthModel.contextMetaData;
        }
        String str7 = str6;
        HashMap map2 = map;
        TwoFaWalletAuthUI twoFaWalletAuthUI2 = twoFaWalletAuthUI;
        DeviceBindingConfig deviceBindingConfig2 = deviceBindingConfig;
        TwoFaPassCodeStatus twoFaPassCodeStatus2 = twoFaPassCodeStatus;
        boolean z11 = z10;
        String str8 = str5;
        int i12 = i10;
        return twoFaWalletAuthModel.copy(str, str2, str3, str4, str8, i12, twoFaPassCodeStatus2, z11, twoFaWalletAuthUI2, deviceBindingConfig2, str7, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final DeviceBindingConfig getDeviceBindingConfig() {
        return this.deviceBindingConfig;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getContextId() {
        return this.contextId;
    }

    public final HashMap<String, Object> component12() {
        return this.contextMetaData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserToken() {
        return this.userToken;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getJwToken() {
        return this.jwToken;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFlowType() {
        return this.flowType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TwoFaPassCodeStatus getPasscodeStatus() {
        return this.passcodeStatus;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsSingleUseToken() {
        return this.isSingleUseToken;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TwoFaWalletAuthUI getTwoFaWalletAuthUIModel() {
        return this.twoFaWalletAuthUIModel;
    }

    public final TwoFaWalletAuthModel copy(String scope, String clientId, String userToken, String jwToken, String flowType, int requestId, TwoFaPassCodeStatus passcodeStatus, boolean isSingleUseToken, TwoFaWalletAuthUI twoFaWalletAuthUIModel, DeviceBindingConfig deviceBindingConfig, String contextId, HashMap<String, Object> contextMetaData) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(userToken, "userToken");
        Intrinsics.checkNotNullParameter(jwToken, "jwToken");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(deviceBindingConfig, "deviceBindingConfig");
        return new TwoFaWalletAuthModel(scope, clientId, userToken, jwToken, flowType, requestId, passcodeStatus, isSingleUseToken, twoFaWalletAuthUIModel, deviceBindingConfig, contextId, contextMetaData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TwoFaWalletAuthModel)) {
            return false;
        }
        TwoFaWalletAuthModel twoFaWalletAuthModel = (TwoFaWalletAuthModel) other;
        return Intrinsics.areEqual(this.scope, twoFaWalletAuthModel.scope) && Intrinsics.areEqual(this.clientId, twoFaWalletAuthModel.clientId) && Intrinsics.areEqual(this.userToken, twoFaWalletAuthModel.userToken) && Intrinsics.areEqual(this.jwToken, twoFaWalletAuthModel.jwToken) && Intrinsics.areEqual(this.flowType, twoFaWalletAuthModel.flowType) && this.requestId == twoFaWalletAuthModel.requestId && this.passcodeStatus == twoFaWalletAuthModel.passcodeStatus && this.isSingleUseToken == twoFaWalletAuthModel.isSingleUseToken && Intrinsics.areEqual(this.twoFaWalletAuthUIModel, twoFaWalletAuthModel.twoFaWalletAuthUIModel) && Intrinsics.areEqual(this.deviceBindingConfig, twoFaWalletAuthModel.deviceBindingConfig) && Intrinsics.areEqual(this.contextId, twoFaWalletAuthModel.contextId) && Intrinsics.areEqual(this.contextMetaData, twoFaWalletAuthModel.contextMetaData);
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

    public final TwoFaPassCodeStatus getPasscodeStatus() {
        return this.passcodeStatus;
    }

    public final int getRequestId() {
        return this.requestId;
    }

    public final String getScope() {
        return this.scope;
    }

    public final TwoFaWalletAuthUI getTwoFaWalletAuthUIModel() {
        return this.twoFaWalletAuthUIModel;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.scope.hashCode() * 31) + this.clientId.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.jwToken.hashCode()) * 31) + this.flowType.hashCode()) * 31) + Integer.hashCode(this.requestId)) * 31;
        TwoFaPassCodeStatus twoFaPassCodeStatus = this.passcodeStatus;
        int iHashCode2 = (((iHashCode + (twoFaPassCodeStatus == null ? 0 : twoFaPassCodeStatus.hashCode())) * 31) + Boolean.hashCode(this.isSingleUseToken)) * 31;
        TwoFaWalletAuthUI twoFaWalletAuthUI = this.twoFaWalletAuthUIModel;
        int iHashCode3 = (((iHashCode2 + (twoFaWalletAuthUI == null ? 0 : twoFaWalletAuthUI.hashCode())) * 31) + this.deviceBindingConfig.hashCode()) * 31;
        String str = this.contextId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        HashMap<String, Object> map = this.contextMetaData;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final boolean isSingleUseToken() {
        return this.isSingleUseToken;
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
        Intrinsics.checkNotNullParameter(deviceBindingConfig, "<set-?>");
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

    public final void setPasscodeStatus(TwoFaPassCodeStatus twoFaPassCodeStatus) {
        this.passcodeStatus = twoFaPassCodeStatus;
    }

    public final void setRequestId(int i10) {
        this.requestId = i10;
    }

    public final void setScope(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.scope = str;
    }

    public final void setSingleUseToken(boolean z10) {
        this.isSingleUseToken = z10;
    }

    public final void setTwoFaWalletAuthUIModel(TwoFaWalletAuthUI twoFaWalletAuthUI) {
        this.twoFaWalletAuthUIModel = twoFaWalletAuthUI;
    }

    public final void setUserToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userToken = str;
    }

    public String toString() {
        return "TwoFaWalletAuthModel(scope=" + this.scope + ", clientId=" + this.clientId + ", userToken=" + this.userToken + ", jwToken=" + this.jwToken + ", flowType=" + this.flowType + ", requestId=" + this.requestId + ", passcodeStatus=" + this.passcodeStatus + ", isSingleUseToken=" + this.isSingleUseToken + ", twoFaWalletAuthUIModel=" + this.twoFaWalletAuthUIModel + ", deviceBindingConfig=" + this.deviceBindingConfig + ", contextId=" + this.contextId + ", contextMetaData=" + this.contextMetaData + ")";
    }

    public /* synthetic */ TwoFaWalletAuthModel(String str, String str2, String str3, String str4, String str5, int i10, TwoFaPassCodeStatus twoFaPassCodeStatus, boolean z10, TwoFaWalletAuthUI twoFaWalletAuthUI, DeviceBindingConfig deviceBindingConfig, String str6, HashMap map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, i10, (i11 & 64) != 0 ? null : twoFaPassCodeStatus, (i11 & 128) != 0 ? true : z10, (i11 & 256) != 0 ? null : twoFaWalletAuthUI, deviceBindingConfig, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str6, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : map);
    }
}
