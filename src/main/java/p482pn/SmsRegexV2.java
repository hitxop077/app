package p482pn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: pn.AXWzg4r, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJp\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000e\"\u0004\b#\u0010$R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010!\u001a\u0004\b%\u0010\u000e\"\u0004\b&\u0010$R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010!\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010$R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010!\u001a\u0004\b)\u0010\u000e\"\u0004\b*\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b+\u0010\u000e\"\u0004\b,\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b-\u0010\u000e\"\u0004\b.\u0010$R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b/\u0010\u000e\"\u0004\b0\u0010$R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010!\u001a\u0004\b1\u0010\u000e\"\u0004\b2\u0010$¨\u00063"}, d2 = {"Lpn/AXWzg4r;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "senderRegex", "bodyRegex", "senderPosRegex", "senderNegRegex", "bodyPosRegex", "bodyNegRegex", "version", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lpn/AXWzg4r;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSenderRegex", "setSenderRegex", "(Ljava/lang/String;)V", "getBodyRegex", "setBodyRegex", "getSenderPosRegex", "setSenderPosRegex", "getSenderNegRegex", "setSenderNegRegex", "getBodyPosRegex", "setBodyPosRegex", "getBodyNegRegex", "setBodyNegRegex", "getVersion", "setVersion", "getSource", "setSource", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SmsRegexV2 extends IJRPaytmDataModel {

    @SerializedName("bodyNegRegex")
    private String bodyNegRegex;

    @SerializedName("bodyPosRegex")
    private String bodyPosRegex;

    @SerializedName("bodyRegex")
    private String bodyRegex;

    @SerializedName("senderNegRegex")
    private String senderNegRegex;

    @SerializedName("senderPosRegex")
    private String senderPosRegex;

    @SerializedName("senderRegex")
    private String senderRegex;

    @SerializedName("source")
    private String source;

    @SerializedName("version")
    private String version;

    public SmsRegexV2() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ SmsRegexV2 copy$default(SmsRegexV2 smsRegexV2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = smsRegexV2.senderRegex;
        }
        if ((i10 & 2) != 0) {
            str2 = smsRegexV2.bodyRegex;
        }
        if ((i10 & 4) != 0) {
            str3 = smsRegexV2.senderPosRegex;
        }
        if ((i10 & 8) != 0) {
            str4 = smsRegexV2.senderNegRegex;
        }
        if ((i10 & 16) != 0) {
            str5 = smsRegexV2.bodyPosRegex;
        }
        if ((i10 & 32) != 0) {
            str6 = smsRegexV2.bodyNegRegex;
        }
        if ((i10 & 64) != 0) {
            str7 = smsRegexV2.version;
        }
        if ((i10 & 128) != 0) {
            str8 = smsRegexV2.source;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        return smsRegexV2.copy(str, str2, str3, str4, str11, str12, str9, str10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSenderRegex() {
        return this.senderRegex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBodyRegex() {
        return this.bodyRegex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSenderPosRegex() {
        return this.senderPosRegex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSenderNegRegex() {
        return this.senderNegRegex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBodyPosRegex() {
        return this.bodyPosRegex;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getBodyNegRegex() {
        return this.bodyNegRegex;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final SmsRegexV2 copy(String senderRegex, String bodyRegex, String senderPosRegex, String senderNegRegex, String bodyPosRegex, String bodyNegRegex, String version, String source) {
        return new SmsRegexV2(senderRegex, bodyRegex, senderPosRegex, senderNegRegex, bodyPosRegex, bodyNegRegex, version, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmsRegexV2)) {
            return false;
        }
        SmsRegexV2 smsRegexV2 = (SmsRegexV2) other;
        return Intrinsics.areEqual(this.senderRegex, smsRegexV2.senderRegex) && Intrinsics.areEqual(this.bodyRegex, smsRegexV2.bodyRegex) && Intrinsics.areEqual(this.senderPosRegex, smsRegexV2.senderPosRegex) && Intrinsics.areEqual(this.senderNegRegex, smsRegexV2.senderNegRegex) && Intrinsics.areEqual(this.bodyPosRegex, smsRegexV2.bodyPosRegex) && Intrinsics.areEqual(this.bodyNegRegex, smsRegexV2.bodyNegRegex) && Intrinsics.areEqual(this.version, smsRegexV2.version) && Intrinsics.areEqual(this.source, smsRegexV2.source);
    }

    public final String getBodyNegRegex() {
        return this.bodyNegRegex;
    }

    public final String getBodyPosRegex() {
        return this.bodyPosRegex;
    }

    public final String getBodyRegex() {
        return this.bodyRegex;
    }

    public final String getSenderNegRegex() {
        return this.senderNegRegex;
    }

    public final String getSenderPosRegex() {
        return this.senderPosRegex;
    }

    public final String getSenderRegex() {
        return this.senderRegex;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.senderRegex;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bodyRegex;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.senderPosRegex;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.senderNegRegex;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bodyPosRegex;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.bodyNegRegex;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.version;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.source;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final void setBodyNegRegex(String str) {
        this.bodyNegRegex = str;
    }

    public final void setBodyPosRegex(String str) {
        this.bodyPosRegex = str;
    }

    public final void setBodyRegex(String str) {
        this.bodyRegex = str;
    }

    public final void setSenderNegRegex(String str) {
        this.senderNegRegex = str;
    }

    public final void setSenderPosRegex(String str) {
        this.senderPosRegex = str;
    }

    public final void setSenderRegex(String str) {
        this.senderRegex = str;
    }

    public final void setSource(String str) {
        this.source = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return "SmsRegexV2(senderRegex=" + this.senderRegex + ", bodyRegex=" + this.bodyRegex + ", senderPosRegex=" + this.senderPosRegex + ", senderNegRegex=" + this.senderNegRegex + ", bodyPosRegex=" + this.bodyPosRegex + ", bodyNegRegex=" + this.bodyNegRegex + ", version=" + this.version + ", source=" + this.source + ")";
    }

    public /* synthetic */ SmsRegexV2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8);
    }

    public SmsRegexV2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.senderRegex = str;
        this.bodyRegex = str2;
        this.senderPosRegex = str3;
        this.senderNegRegex = str4;
        this.bodyPosRegex = str5;
        this.bodyNegRegex = str6;
        this.version = str7;
        this.source = str8;
    }
}
