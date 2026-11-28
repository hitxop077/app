package p021ai.protectt.app.security.api.shouldnotobfuscated.dto;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0006\"\u0004\b\r\u0010\bR \u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u000f\u0010\bR \u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0006\"\u0004\b\u001e\u0010\bR \u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0006\"\u0004\b!\u0010\bR \u0010\"\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0006\"\u0004\b$\u0010\b¨\u0006%"}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/CommonResponse;", "", "()V", "errCode", "", "getErrCode", "()Ljava/lang/String;", "setErrCode", "(Ljava/lang/String;)V", "errDesc", "getErrDesc", "setErrDesc", "isSafetyNetDone", "setSafetyNetDone", "isUpdateRequired", "setUpdateRequired", "requestInfo", "Lai/protectt/app/security/api/shouldnotobfuscated/dto/RequestInfo;", "getRequestInfo", "()Lai/protectt/app/security/api/shouldnotobfuscated/dto/RequestInfo;", "setRequestInfo", "(Lai/protectt/app/security/api/shouldnotobfuscated/dto/RequestInfo;)V", "ruleConfigure", "Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;", "getRuleConfigure", "()Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;", "setRuleConfigure", "(Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;)V", "serverToken", "getServerToken", "setServerToken", "status", "getStatus", "setStatus", "statusDesc", "getStatusDesc", "setStatusDesc", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CommonResponse {

    @SerializedName("errCode")
    private String errCode;

    @SerializedName("errDesc")
    private String errDesc;

    @SerializedName("isSafetyNetDone")
    @Expose
    private String isSafetyNetDone;

    @SerializedName("isUpdateRequired")
    @Expose
    private String isUpdateRequired;

    @SerializedName("requestInfo")
    @Expose
    private RequestInfo requestInfo;

    @SerializedName("ruleChainObj")
    private Rule ruleConfigure;

    @SerializedName("server_token")
    private String serverToken;

    @SerializedName("status")
    @Expose
    private String status;

    @SerializedName("statusDesc")
    @Expose
    private String statusDesc;

    public final String getErrCode() {
        return this.errCode;
    }

    public final String getErrDesc() {
        return this.errDesc;
    }

    public final RequestInfo getRequestInfo() {
        return this.requestInfo;
    }

    public final Rule getRuleConfigure() {
        return this.ruleConfigure;
    }

    public final String getServerToken() {
        return this.serverToken;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusDesc() {
        return this.statusDesc;
    }

    /* JADX INFO: renamed from: isSafetyNetDone, reason: from getter */
    public final String getIsSafetyNetDone() {
        return this.isSafetyNetDone;
    }

    /* JADX INFO: renamed from: isUpdateRequired, reason: from getter */
    public final String getIsUpdateRequired() {
        return this.isUpdateRequired;
    }

    public final void setErrCode(String str) {
        this.errCode = str;
    }

    public final void setErrDesc(String str) {
        this.errDesc = str;
    }

    public final void setRequestInfo(RequestInfo requestInfo) {
        this.requestInfo = requestInfo;
    }

    public final void setRuleConfigure(Rule rule) {
        this.ruleConfigure = rule;
    }

    public final void setSafetyNetDone(String str) {
        this.isSafetyNetDone = str;
    }

    public final void setServerToken(String str) {
        this.serverToken = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setStatusDesc(String str) {
        this.statusDesc = str;
    }

    public final void setUpdateRequired(String str) {
        this.isUpdateRequired = str;
    }
}
