package Xe;

import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 implements IJRDataModel {
    public static final int $stable = 8;
    private String clientId;
    private String contextId;
    private HashMap<String, Object> contextMetaData;
    private MY3jR deviceBindingConfig;
    private String flowType;
    private boolean isSingleUseToken;
    private String jwToken;
    private AAnYcst passcodeStatus;
    private int requestId;
    private String scope;
    private LNd998w twoFaWalletAuthUIModel;
    private String userToken;

    public RFQ3AA8(String scope, String clientId, String userToken, String jwToken, String flowType, int i10, AAnYcst passcodeStatus, boolean z10, LNd998w lNd998w, MY3jR deviceBindingConfig, String str, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(userToken, "userToken");
        Intrinsics.checkNotNullParameter(jwToken, "jwToken");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(passcodeStatus, "passcodeStatus");
        Intrinsics.checkNotNullParameter(deviceBindingConfig, "deviceBindingConfig");
        this.scope = scope;
        this.clientId = clientId;
        this.userToken = userToken;
        this.jwToken = jwToken;
        this.flowType = flowType;
        this.requestId = i10;
        this.passcodeStatus = passcodeStatus;
        this.isSingleUseToken = z10;
        this.twoFaWalletAuthUIModel = lNd998w;
        this.deviceBindingConfig = deviceBindingConfig;
        this.contextId = str;
        this.contextMetaData = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RFQ3AA8 copy$default(RFQ3AA8 rfq3aa8, String str, String str2, String str3, String str4, String str5, int i10, AAnYcst aAnYcst, boolean z10, LNd998w lNd998w, MY3jR mY3jR, String str6, HashMap map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = rfq3aa8.scope;
        }
        if ((i11 & 2) != 0) {
            str2 = rfq3aa8.clientId;
        }
        if ((i11 & 4) != 0) {
            str3 = rfq3aa8.userToken;
        }
        if ((i11 & 8) != 0) {
            str4 = rfq3aa8.jwToken;
        }
        if ((i11 & 16) != 0) {
            str5 = rfq3aa8.flowType;
        }
        if ((i11 & 32) != 0) {
            i10 = rfq3aa8.requestId;
        }
        if ((i11 & 64) != 0) {
            aAnYcst = rfq3aa8.passcodeStatus;
        }
        if ((i11 & 128) != 0) {
            z10 = rfq3aa8.isSingleUseToken;
        }
        if ((i11 & 256) != 0) {
            lNd998w = rfq3aa8.twoFaWalletAuthUIModel;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            mY3jR = rfq3aa8.deviceBindingConfig;
        }
        if ((i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str6 = rfq3aa8.contextId;
        }
        if ((i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            map = rfq3aa8.contextMetaData;
        }
        String str7 = str6;
        HashMap map2 = map;
        LNd998w lNd998w2 = lNd998w;
        MY3jR mY3jR2 = mY3jR;
        AAnYcst aAnYcst2 = aAnYcst;
        boolean z11 = z10;
        String str8 = str5;
        int i12 = i10;
        return rfq3aa8.copy(str, str2, str3, str4, str8, i12, aAnYcst2, z11, lNd998w2, mY3jR2, str7, map2);
    }

    public final String component1() {
        return this.scope;
    }

    public final MY3jR component10() {
        return this.deviceBindingConfig;
    }

    public final String component11() {
        return this.contextId;
    }

    public final HashMap<String, Object> component12() {
        return this.contextMetaData;
    }

    public final String component2() {
        return this.clientId;
    }

    public final String component3() {
        return this.userToken;
    }

    public final String component4() {
        return this.jwToken;
    }

    public final String component5() {
        return this.flowType;
    }

    public final int component6() {
        return this.requestId;
    }

    public final AAnYcst component7() {
        return this.passcodeStatus;
    }

    public final boolean component8() {
        return this.isSingleUseToken;
    }

    public final LNd998w component9() {
        return this.twoFaWalletAuthUIModel;
    }

    public final RFQ3AA8 copy(String scope, String clientId, String userToken, String jwToken, String flowType, int i10, AAnYcst passcodeStatus, boolean z10, LNd998w lNd998w, MY3jR deviceBindingConfig, String str, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(userToken, "userToken");
        Intrinsics.checkNotNullParameter(jwToken, "jwToken");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(passcodeStatus, "passcodeStatus");
        Intrinsics.checkNotNullParameter(deviceBindingConfig, "deviceBindingConfig");
        return new RFQ3AA8(scope, clientId, userToken, jwToken, flowType, i10, passcodeStatus, z10, lNd998w, deviceBindingConfig, str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return Intrinsics.areEqual(this.scope, rfq3aa8.scope) && Intrinsics.areEqual(this.clientId, rfq3aa8.clientId) && Intrinsics.areEqual(this.userToken, rfq3aa8.userToken) && Intrinsics.areEqual(this.jwToken, rfq3aa8.jwToken) && Intrinsics.areEqual(this.flowType, rfq3aa8.flowType) && this.requestId == rfq3aa8.requestId && this.passcodeStatus == rfq3aa8.passcodeStatus && this.isSingleUseToken == rfq3aa8.isSingleUseToken && Intrinsics.areEqual(this.twoFaWalletAuthUIModel, rfq3aa8.twoFaWalletAuthUIModel) && Intrinsics.areEqual(this.deviceBindingConfig, rfq3aa8.deviceBindingConfig) && Intrinsics.areEqual(this.contextId, rfq3aa8.contextId) && Intrinsics.areEqual(this.contextMetaData, rfq3aa8.contextMetaData);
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

    public final MY3jR getDeviceBindingConfig() {
        return this.deviceBindingConfig;
    }

    public final String getFlowType() {
        return this.flowType;
    }

    public final String getJwToken() {
        return this.jwToken;
    }

    public final AAnYcst getPasscodeStatus() {
        return this.passcodeStatus;
    }

    public final int getRequestId() {
        return this.requestId;
    }

    public final String getScope() {
        return this.scope;
    }

    public final LNd998w getTwoFaWalletAuthUIModel() {
        return this.twoFaWalletAuthUIModel;
    }

    public final String getUserToken() {
        return this.userToken;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.scope.hashCode() * 31) + this.clientId.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.jwToken.hashCode()) * 31) + this.flowType.hashCode()) * 31) + Integer.hashCode(this.requestId)) * 31) + this.passcodeStatus.hashCode()) * 31) + Boolean.hashCode(this.isSingleUseToken)) * 31;
        LNd998w lNd998w = this.twoFaWalletAuthUIModel;
        int iHashCode2 = (((iHashCode + (lNd998w == null ? 0 : lNd998w.hashCode())) * 31) + this.deviceBindingConfig.hashCode()) * 31;
        String str = this.contextId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        HashMap<String, Object> map = this.contextMetaData;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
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

    public final void setDeviceBindingConfig(MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.deviceBindingConfig = mY3jR;
    }

    public final void setFlowType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.flowType = str;
    }

    public final void setJwToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.jwToken = str;
    }

    public final void setPasscodeStatus(AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        this.passcodeStatus = aAnYcst;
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

    public final void setTwoFaWalletAuthUIModel(LNd998w lNd998w) {
        this.twoFaWalletAuthUIModel = lNd998w;
    }

    public final void setUserToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userToken = str;
    }

    public String toString() {
        return "TwoFaWalletAuthModel(scope=" + this.scope + ", clientId=" + this.clientId + ", userToken=" + this.userToken + ", jwToken=" + this.jwToken + ", flowType=" + this.flowType + ", requestId=" + this.requestId + ", passcodeStatus=" + this.passcodeStatus + ", isSingleUseToken=" + this.isSingleUseToken + ", twoFaWalletAuthUIModel=" + this.twoFaWalletAuthUIModel + ", deviceBindingConfig=" + this.deviceBindingConfig + ", contextId=" + this.contextId + ", contextMetaData=" + this.contextMetaData + ")";
    }

    public /* synthetic */ RFQ3AA8(String str, String str2, String str3, String str4, String str5, int i10, AAnYcst aAnYcst, boolean z10, LNd998w lNd998w, MY3jR mY3jR, String str6, HashMap map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, i10, aAnYcst, (i11 & 128) != 0 ? true : z10, (i11 & 256) != 0 ? null : lNd998w, mY3jR, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str6, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : map);
    }
}
