package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0000\u0018\u00002\u00020\u0001B]\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eR \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0002\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR&\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR \u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001a¨\u0006'"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/RulesConfigResponse;", "", "isSafetyNetDone", "", "skipMessage", "ruleList", "", "Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;", "status", "", "statusDesc", "lastRuleModify", "channelDtls", "Lai/protectt/app/security/shouldnotobfuscated/dto/ChannelDetails;", "(Ljava/lang/Boolean;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lai/protectt/app/security/shouldnotobfuscated/dto/ChannelDetails;)V", "getChannelDtls", "()Lai/protectt/app/security/shouldnotobfuscated/dto/ChannelDetails;", "setChannelDtls", "(Lai/protectt/app/security/shouldnotobfuscated/dto/ChannelDetails;)V", "()Ljava/lang/Boolean;", "setSafetyNetDone", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getLastRuleModify", "()Ljava/lang/String;", "setLastRuleModify", "(Ljava/lang/String;)V", "getRuleList", "()Ljava/util/List;", "setRuleList", "(Ljava/util/List;)V", "getSkipMessage", "()Z", "setSkipMessage", "(Z)V", "getStatus", "setStatus", "getStatusDesc", "setStatusDesc", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RulesConfigResponse {

    @SerializedName("channelDtls")
    private ChannelDetails channelDtls;

    @SerializedName("isSafetyNetDone")
    private Boolean isSafetyNetDone;

    @SerializedName("lastRuleModify")
    private String lastRuleModify;

    @SerializedName("ruleList")
    private List<Rule> ruleList;

    @SerializedName("skipMessage")
    private boolean skipMessage;

    @SerializedName("status")
    private String status;

    @SerializedName("statusDesc")
    private String statusDesc;

    public RulesConfigResponse() {
        this(null, false, null, null, null, null, null, 127, null);
    }

    public final ChannelDetails getChannelDtls() {
        return this.channelDtls;
    }

    public final String getLastRuleModify() {
        return this.lastRuleModify;
    }

    public final List<Rule> getRuleList() {
        return this.ruleList;
    }

    public final boolean getSkipMessage() {
        return this.skipMessage;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusDesc() {
        return this.statusDesc;
    }

    /* JADX INFO: renamed from: isSafetyNetDone, reason: from getter */
    public final Boolean getIsSafetyNetDone() {
        return this.isSafetyNetDone;
    }

    public final void setChannelDtls(ChannelDetails channelDetails) {
        this.channelDtls = channelDetails;
    }

    public final void setLastRuleModify(String str) {
        this.lastRuleModify = str;
    }

    public final void setRuleList(List<Rule> list) {
        this.ruleList = list;
    }

    public final void setSafetyNetDone(Boolean bool) {
        this.isSafetyNetDone = bool;
    }

    public final void setSkipMessage(boolean z10) {
        this.skipMessage = z10;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setStatusDesc(String str) {
        this.statusDesc = str;
    }

    public RulesConfigResponse(Boolean bool, boolean z10, List<Rule> list, String str, String str2, String str3, ChannelDetails channelDetails) {
        this.isSafetyNetDone = bool;
        this.skipMessage = z10;
        this.ruleList = list;
        this.status = str;
        this.statusDesc = str2;
        this.lastRuleModify = str3;
        this.channelDtls = channelDetails;
    }

    public /* synthetic */ RulesConfigResponse(Boolean bool, boolean z10, List list, String str, String str2, String str3, ChannelDetails channelDetails, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : channelDetails);
    }
}
