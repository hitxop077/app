package p254i8;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: i8.JmXmcSi, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0003\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006\"\u0004\b\u0015\u0010\bR$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006\"\u0004\b\u0018\u0010\bR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006\"\u0004\b\u001a\u0010\bR$\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u000f\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b\u001d\u0010\u0012¨\u0006\u001f"}, d2 = {"Li8/JmXmcSi;", "Ljava/io/Serializable;", "", SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setEventType", "(Ljava/lang/String;)V", "eventType", "f", "setVerticalName", "verticalName", "", "c", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setBlock", "(Ljava/lang/Boolean;)V", "block", "d", "setFlowName", "flowName", "e", "setLoggingKey", "loggingKey", "setLoggingValue", "loggingValue", "g", "setFromBankInternalModules", "isFromBankInternalModules", "PaytmBankErrorAnalytics_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PBHawkEyeRule implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("eventType")
    private String eventType = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("verticalName")
    private String verticalName = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("block")
    private Boolean block = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("flowName")
    private String flowName = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("loggingKey")
    private String loggingKey = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("loggingValue")
    private String loggingValue = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @SerializedName("isFromBankInternalModules")
    private Boolean isFromBankInternalModules = null;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getBlock() {
        return this.block;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFlowName() {
        return this.flowName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLoggingKey() {
        return this.loggingKey;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLoggingValue() {
        return this.loggingValue;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PBHawkEyeRule)) {
            return false;
        }
        PBHawkEyeRule pBHawkEyeRule = (PBHawkEyeRule) obj;
        return Intrinsics.areEqual(this.eventType, pBHawkEyeRule.eventType) && Intrinsics.areEqual(this.verticalName, pBHawkEyeRule.verticalName) && Intrinsics.areEqual(this.block, pBHawkEyeRule.block) && Intrinsics.areEqual(this.flowName, pBHawkEyeRule.flowName) && Intrinsics.areEqual(this.loggingKey, pBHawkEyeRule.loggingKey) && Intrinsics.areEqual(this.loggingValue, pBHawkEyeRule.loggingValue) && Intrinsics.areEqual(this.isFromBankInternalModules, pBHawkEyeRule.isFromBankInternalModules);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getVerticalName() {
        return this.verticalName;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getIsFromBankInternalModules() {
        return this.isFromBankInternalModules;
    }

    public final int hashCode() {
        String str = this.eventType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.verticalName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.block;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.flowName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.loggingKey;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.loggingValue;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool2 = this.isFromBankInternalModules;
        return iHashCode6 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "PBHawkEyeRule(eventType=" + this.eventType + ", verticalName=" + this.verticalName + ", block=" + this.block + ", flowName=" + this.flowName + ", loggingKey=" + this.loggingKey + ", loggingValue=" + this.loggingValue + ", isFromBankInternalModules=" + this.isFromBankInternalModules + ")";
    }
}
