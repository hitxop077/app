package p692wn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p482pn.JQAVH;

/* JADX INFO: renamed from: wn.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0016J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0016J\u0094\u0001\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010\u0016J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010,R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010)\u001a\u0004\b-\u0010\u0013\"\u0004\b.\u0010,R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u0016\"\u0004\b1\u00102R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010/\u001a\u0004\b3\u0010\u0016\"\u0004\b4\u00102R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010/\u001a\u0004\b5\u0010\u0016\"\u0004\b6\u00102R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010/\u001a\u0004\b7\u0010\u0016\"\u0004\b8\u00102R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010/\u001a\u0004\b9\u0010\u0016\"\u0004\b:\u00102R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010/\u001a\u0004\b;\u0010\u0016\"\u0004\b<\u00102R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010/\u001a\u0004\b=\u0010\u0016\"\u0004\b>\u00102R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010?\u001a\u0004\b@\u0010\u001e\"\u0004\bA\u0010BR$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010/\u001a\u0004\bC\u0010\u0016\"\u0004\bD\u00102¨\u0006E"}, d2 = {"Lwn/RFQ3AA8;", "Lpn/JQAVH;", "", "subId", "slot", "", "smsBody", "smsDateTime", "smsSenderID", "smsReceiverNumber", "smsReceiverOperator", "smsTemplateId", "smsId", "", "notificationShown", "notificationError", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "()Ljava/lang/Boolean;", "component11", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lwn/RFQ3AA8;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getSubId", "setSubId", "(Ljava/lang/Integer;)V", "getSlot", "setSlot", "Ljava/lang/String;", "getSmsBody", "setSmsBody", "(Ljava/lang/String;)V", "getSmsDateTime", "setSmsDateTime", "getSmsSenderID", "setSmsSenderID", "getSmsReceiverNumber", "setSmsReceiverNumber", "getSmsReceiverOperator", "setSmsReceiverOperator", "getSmsTemplateId", "setSmsTemplateId", "getSmsId", "setSmsId", "Ljava/lang/Boolean;", "getNotificationShown", "setNotificationShown", "(Ljava/lang/Boolean;)V", "getNotificationError", "setNotificationError", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RechargeSmsData extends JQAVH {

    @SerializedName("notificationError")
    private String notificationError;

    @SerializedName("notificationShown")
    private Boolean notificationShown;

    @SerializedName("slot")
    private Integer slot;

    @SerializedName("smsBody")
    private String smsBody;

    @SerializedName("smsDateTime")
    private String smsDateTime;

    @SerializedName("smsId")
    private String smsId;

    @SerializedName("smsReceiver")
    private String smsReceiverNumber;

    @SerializedName("smsOperator")
    private String smsReceiverOperator;

    @SerializedName("smsSenderID")
    private String smsSenderID;

    @SerializedName("smsTemplateId")
    private String smsTemplateId;

    @SerializedName("subId")
    private Integer subId;

    public RechargeSmsData() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ RechargeSmsData copy$default(RechargeSmsData rechargeSmsData, Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = rechargeSmsData.subId;
        }
        if ((i10 & 2) != 0) {
            num2 = rechargeSmsData.slot;
        }
        if ((i10 & 4) != 0) {
            str = rechargeSmsData.smsBody;
        }
        if ((i10 & 8) != 0) {
            str2 = rechargeSmsData.smsDateTime;
        }
        if ((i10 & 16) != 0) {
            str3 = rechargeSmsData.smsSenderID;
        }
        if ((i10 & 32) != 0) {
            str4 = rechargeSmsData.smsReceiverNumber;
        }
        if ((i10 & 64) != 0) {
            str5 = rechargeSmsData.smsReceiverOperator;
        }
        if ((i10 & 128) != 0) {
            str6 = rechargeSmsData.smsTemplateId;
        }
        if ((i10 & 256) != 0) {
            str7 = rechargeSmsData.smsId;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            bool = rechargeSmsData.notificationShown;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str8 = rechargeSmsData.notificationError;
        }
        Boolean bool2 = bool;
        String str9 = str8;
        String str10 = str6;
        String str11 = str7;
        String str12 = str4;
        String str13 = str5;
        String str14 = str3;
        String str15 = str;
        return rechargeSmsData.copy(num, num2, str15, str2, str14, str12, str13, str10, str11, bool2, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSubId() {
        return this.subId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getNotificationShown() {
        return this.notificationShown;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getNotificationError() {
        return this.notificationError;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getSlot() {
        return this.slot;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSmsBody() {
        return this.smsBody;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSmsDateTime() {
        return this.smsDateTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSmsSenderID() {
        return this.smsSenderID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSmsReceiverNumber() {
        return this.smsReceiverNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSmsReceiverOperator() {
        return this.smsReceiverOperator;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSmsTemplateId() {
        return this.smsTemplateId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSmsId() {
        return this.smsId;
    }

    public final RechargeSmsData copy(Integer subId, Integer slot, String smsBody, String smsDateTime, String smsSenderID, String smsReceiverNumber, String smsReceiverOperator, String smsTemplateId, String smsId, Boolean notificationShown, String notificationError) {
        return new RechargeSmsData(subId, slot, smsBody, smsDateTime, smsSenderID, smsReceiverNumber, smsReceiverOperator, smsTemplateId, smsId, notificationShown, notificationError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RechargeSmsData)) {
            return false;
        }
        RechargeSmsData rechargeSmsData = (RechargeSmsData) other;
        return Intrinsics.areEqual(this.subId, rechargeSmsData.subId) && Intrinsics.areEqual(this.slot, rechargeSmsData.slot) && Intrinsics.areEqual(this.smsBody, rechargeSmsData.smsBody) && Intrinsics.areEqual(this.smsDateTime, rechargeSmsData.smsDateTime) && Intrinsics.areEqual(this.smsSenderID, rechargeSmsData.smsSenderID) && Intrinsics.areEqual(this.smsReceiverNumber, rechargeSmsData.smsReceiverNumber) && Intrinsics.areEqual(this.smsReceiverOperator, rechargeSmsData.smsReceiverOperator) && Intrinsics.areEqual(this.smsTemplateId, rechargeSmsData.smsTemplateId) && Intrinsics.areEqual(this.smsId, rechargeSmsData.smsId) && Intrinsics.areEqual(this.notificationShown, rechargeSmsData.notificationShown) && Intrinsics.areEqual(this.notificationError, rechargeSmsData.notificationError);
    }

    public final String getNotificationError() {
        return this.notificationError;
    }

    public final Boolean getNotificationShown() {
        return this.notificationShown;
    }

    public final Integer getSlot() {
        return this.slot;
    }

    public final String getSmsBody() {
        return this.smsBody;
    }

    public final String getSmsDateTime() {
        return this.smsDateTime;
    }

    public final String getSmsId() {
        return this.smsId;
    }

    public final String getSmsReceiverNumber() {
        return this.smsReceiverNumber;
    }

    public final String getSmsReceiverOperator() {
        return this.smsReceiverOperator;
    }

    public final String getSmsSenderID() {
        return this.smsSenderID;
    }

    public final String getSmsTemplateId() {
        return this.smsTemplateId;
    }

    public final Integer getSubId() {
        return this.subId;
    }

    public int hashCode() {
        Integer num = this.subId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.slot;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.smsBody;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.smsDateTime;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.smsSenderID;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.smsReceiverNumber;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.smsReceiverOperator;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.smsTemplateId;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.smsId;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.notificationShown;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str8 = this.notificationError;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    public final void setNotificationError(String str) {
        this.notificationError = str;
    }

    public final void setNotificationShown(Boolean bool) {
        this.notificationShown = bool;
    }

    public final void setSlot(Integer num) {
        this.slot = num;
    }

    public final void setSmsBody(String str) {
        this.smsBody = str;
    }

    public final void setSmsDateTime(String str) {
        this.smsDateTime = str;
    }

    public final void setSmsId(String str) {
        this.smsId = str;
    }

    public final void setSmsReceiverNumber(String str) {
        this.smsReceiverNumber = str;
    }

    public final void setSmsReceiverOperator(String str) {
        this.smsReceiverOperator = str;
    }

    public final void setSmsSenderID(String str) {
        this.smsSenderID = str;
    }

    public final void setSmsTemplateId(String str) {
        this.smsTemplateId = str;
    }

    public final void setSubId(Integer num) {
        this.subId = num;
    }

    public String toString() {
        return "RechargeSmsData(subId=" + this.subId + ", slot=" + this.slot + ", smsBody=" + this.smsBody + ", smsDateTime=" + this.smsDateTime + ", smsSenderID=" + this.smsSenderID + ", smsReceiverNumber=" + this.smsReceiverNumber + ", smsReceiverOperator=" + this.smsReceiverOperator + ", smsTemplateId=" + this.smsTemplateId + ", smsId=" + this.smsId + ", notificationShown=" + this.notificationShown + ", notificationError=" + this.notificationError + ")";
    }

    public /* synthetic */ RechargeSmsData(Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : str7, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : bool, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str8);
    }

    public RechargeSmsData(Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, String str8) {
        this.subId = num;
        this.slot = num2;
        this.smsBody = str;
        this.smsDateTime = str2;
        this.smsSenderID = str3;
        this.smsReceiverNumber = str4;
        this.smsReceiverOperator = str5;
        this.smsTemplateId = str6;
        this.smsId = str7;
        this.notificationShown = bool;
        this.notificationError = str8;
    }
}
