package p021ai.protectt.app.security.api.shouldnotobfuscated.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\u0013\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R \u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR \u0010!\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\"\u0010$\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\u001e\u0010'\u001a\u00020(8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R \u0010-\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\bR \u00100\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0006\"\u0004\b2\u0010\bR\u001c\u00103\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0006\"\u0004\b5\u0010\bR\u001e\u00106\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/DoAffirmationResponse;", "", "()V", "cloudProjectNum", "", "getCloudProjectNum", "()Ljava/lang/String;", "setCloudProjectNum", "(Ljava/lang/String;)V", "deviceRecognitionVerdict", "Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceRecognitionVerdict;", "getDeviceRecognitionVerdict", "()Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceRecognitionVerdict;", "setDeviceRecognitionVerdict", "(Lai/protectt/app/security/api/shouldnotobfuscated/dto/DeviceRecognitionVerdict;)V", "harmfulListLastRuleModify", "", "getHarmfulListLastRuleModify", "()Ljava/lang/Boolean;", "setHarmfulListLastRuleModify", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "isUpdateRequired", "setUpdateRequired", "isblacklisting", "getIsblacklisting", "setIsblacklisting", "langCode", "getLangCode", "setLangCode", "networkAddress", "getNetworkAddress", "setNetworkAddress", "rootStatus", "getRootStatus", "setRootStatus", "ruleUpdateFlag", "getRuleUpdateFlag", "setRuleUpdateFlag", "serverCurrentTimestamp", "", "getServerCurrentTimestamp", "()J", "setServerCurrentTimestamp", "(J)V", "sessionId", "getSessionId", "setSessionId", "status", "getStatus", "setStatus", "statusDesc", "getStatusDesc", "setStatusDesc", "validateDeviceRetryRequired", "getValidateDeviceRetryRequired", "()Z", "setValidateDeviceRetryRequired", "(Z)V", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DoAffirmationResponse {

    @SerializedName("cloudProjectNum")
    private String cloudProjectNum;

    @SerializedName("deviceRecognitionVerdict")
    private DeviceRecognitionVerdict deviceRecognitionVerdict;

    @SerializedName("harmfulListLastRuleModify")
    private Boolean harmfulListLastRuleModify;

    @SerializedName("isUpdateRequired")
    private Boolean isUpdateRequired;

    @SerializedName("isblacklisting")
    private String isblacklisting;

    @SerializedName("langCode")
    private String langCode;
    private String networkAddress = "";

    @SerializedName("rootStatus")
    private String rootStatus;

    @SerializedName("ruleUpdateFlag")
    private Boolean ruleUpdateFlag;

    @SerializedName("serverCurrentTimestamp")
    private long serverCurrentTimestamp;

    @SerializedName("sessionId")
    private String sessionId;

    @SerializedName("status")
    private String status;
    private String statusDesc;

    @SerializedName("validateDeviceRetryRequired")
    private boolean validateDeviceRetryRequired;

    public DoAffirmationResponse() {
        Boolean bool = Boolean.FALSE;
        this.isUpdateRequired = bool;
        this.cloudProjectNum = "";
        this.ruleUpdateFlag = bool;
        this.harmfulListLastRuleModify = bool;
        this.langCode = "";
    }

    public final String getCloudProjectNum() {
        return this.cloudProjectNum;
    }

    public final DeviceRecognitionVerdict getDeviceRecognitionVerdict() {
        return this.deviceRecognitionVerdict;
    }

    public final Boolean getHarmfulListLastRuleModify() {
        return this.harmfulListLastRuleModify;
    }

    public final String getIsblacklisting() {
        return this.isblacklisting;
    }

    public final String getLangCode() {
        return this.langCode;
    }

    public final String getNetworkAddress() {
        return this.networkAddress;
    }

    public final String getRootStatus() {
        return this.rootStatus;
    }

    public final Boolean getRuleUpdateFlag() {
        return this.ruleUpdateFlag;
    }

    public final long getServerCurrentTimestamp() {
        return this.serverCurrentTimestamp;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusDesc() {
        return this.statusDesc;
    }

    public final boolean getValidateDeviceRetryRequired() {
        return this.validateDeviceRetryRequired;
    }

    /* JADX INFO: renamed from: isUpdateRequired, reason: from getter */
    public final Boolean getIsUpdateRequired() {
        return this.isUpdateRequired;
    }

    public final void setCloudProjectNum(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cloudProjectNum = str;
    }

    public final void setDeviceRecognitionVerdict(DeviceRecognitionVerdict deviceRecognitionVerdict) {
        this.deviceRecognitionVerdict = deviceRecognitionVerdict;
    }

    public final void setHarmfulListLastRuleModify(Boolean bool) {
        this.harmfulListLastRuleModify = bool;
    }

    public final void setIsblacklisting(String str) {
        this.isblacklisting = str;
    }

    public final void setLangCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.langCode = str;
    }

    public final void setNetworkAddress(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.networkAddress = str;
    }

    public final void setRootStatus(String str) {
        this.rootStatus = str;
    }

    public final void setRuleUpdateFlag(Boolean bool) {
        this.ruleUpdateFlag = bool;
    }

    public final void setServerCurrentTimestamp(long j10) {
        this.serverCurrentTimestamp = j10;
    }

    public final void setSessionId(String str) {
        this.sessionId = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setStatusDesc(String str) {
        this.statusDesc = str;
    }

    public final void setUpdateRequired(Boolean bool) {
        this.isUpdateRequired = bool;
    }

    public final void setValidateDeviceRetryRequired(boolean z10) {
        this.validateDeviceRetryRequired = z10;
    }
}
