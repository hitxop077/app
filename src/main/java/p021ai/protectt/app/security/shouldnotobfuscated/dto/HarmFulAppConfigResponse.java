package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rR&\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010\u0015¨\u0006$"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/HarmFulAppConfigResponse;", "", "harmfulListLastRuleModify", "", "lastFetchedParamId", "", "addparmsList", "", "Lai/protectt/app/security/shouldnotobfuscated/dto/Params;", "status", "statusDesc", "harmfulListUpdateFlag", "", "(Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getAddparmsList", "()Ljava/util/List;", "setAddparmsList", "(Ljava/util/List;)V", "getHarmfulListLastRuleModify", "()Ljava/lang/String;", "setHarmfulListLastRuleModify", "(Ljava/lang/String;)V", "getHarmfulListUpdateFlag", "()Ljava/lang/Boolean;", "setHarmfulListUpdateFlag", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getLastFetchedParamId", "()Ljava/lang/Long;", "setLastFetchedParamId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getStatus", "setStatus", "getStatusDesc", "setStatusDesc", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HarmFulAppConfigResponse {

    @SerializedName("addparmsList")
    private List<Params> addparmsList;

    @SerializedName("harmfulListLastRuleModify")
    private String harmfulListLastRuleModify;

    @SerializedName("harmfulListUpdateFlag")
    private Boolean harmfulListUpdateFlag;

    @SerializedName("lastFetchedParamId")
    private Long lastFetchedParamId;

    @SerializedName("status")
    private String status;

    @SerializedName("statusDesc")
    private String statusDesc;

    public HarmFulAppConfigResponse() {
        this(null, null, null, null, null, null, 63, null);
    }

    public final List<Params> getAddparmsList() {
        return this.addparmsList;
    }

    public final String getHarmfulListLastRuleModify() {
        return this.harmfulListLastRuleModify;
    }

    public final Boolean getHarmfulListUpdateFlag() {
        return this.harmfulListUpdateFlag;
    }

    public final Long getLastFetchedParamId() {
        return this.lastFetchedParamId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusDesc() {
        return this.statusDesc;
    }

    public final void setAddparmsList(List<Params> list) {
        this.addparmsList = list;
    }

    public final void setHarmfulListLastRuleModify(String str) {
        this.harmfulListLastRuleModify = str;
    }

    public final void setHarmfulListUpdateFlag(Boolean bool) {
        this.harmfulListUpdateFlag = bool;
    }

    public final void setLastFetchedParamId(Long l10) {
        this.lastFetchedParamId = l10;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setStatusDesc(String str) {
        this.statusDesc = str;
    }

    public HarmFulAppConfigResponse(String str, Long l10, List<Params> list, String str2, String str3, Boolean bool) {
        this.harmfulListLastRuleModify = str;
        this.lastFetchedParamId = l10;
        this.addparmsList = list;
        this.status = str2;
        this.statusDesc = str3;
        this.harmfulListUpdateFlag = bool;
    }

    public /* synthetic */ HarmFulAppConfigResponse(String str, Long l10, List list, String str2, String str3, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : bool);
    }
}
