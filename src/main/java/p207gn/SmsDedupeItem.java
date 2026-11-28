package p207gn;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p692wn.RechargeSmsData;

/* JADX INFO: renamed from: gn.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ4\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010#R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u001f¨\u0006&"}, d2 = {"Lgn/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "smsBody", "", "smsDateTime", "smsSenderID", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "Lwn/RFQ3AA8;", "smsData", "(Lwn/RFQ3AA8;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Long;", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lgn/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSmsBody", "setSmsBody", "(Ljava/lang/String;)V", "Ljava/lang/Long;", "getSmsDateTime", "setSmsDateTime", "(Ljava/lang/Long;)V", "getSmsSenderID", "setSmsSenderID", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SmsDedupeItem implements IJRDataModel {

    @SerializedName("smsBody")
    private String smsBody;

    @SerializedName("smsDateTime")
    private Long smsDateTime;

    @SerializedName("smsSenderID")
    private String smsSenderID;

    public SmsDedupeItem() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ SmsDedupeItem copy$default(SmsDedupeItem smsDedupeItem, String str, Long l10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = smsDedupeItem.smsBody;
        }
        if ((i10 & 2) != 0) {
            l10 = smsDedupeItem.smsDateTime;
        }
        if ((i10 & 4) != 0) {
            str2 = smsDedupeItem.smsSenderID;
        }
        return smsDedupeItem.copy(str, l10, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSmsBody() {
        return this.smsBody;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getSmsDateTime() {
        return this.smsDateTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSmsSenderID() {
        return this.smsSenderID;
    }

    public final SmsDedupeItem copy(String smsBody, Long smsDateTime, String smsSenderID) {
        return new SmsDedupeItem(smsBody, smsDateTime, smsSenderID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmsDedupeItem)) {
            return false;
        }
        SmsDedupeItem smsDedupeItem = (SmsDedupeItem) other;
        return Intrinsics.areEqual(this.smsBody, smsDedupeItem.smsBody) && Intrinsics.areEqual(this.smsDateTime, smsDedupeItem.smsDateTime) && Intrinsics.areEqual(this.smsSenderID, smsDedupeItem.smsSenderID);
    }

    public final String getSmsBody() {
        return this.smsBody;
    }

    public final Long getSmsDateTime() {
        return this.smsDateTime;
    }

    public final String getSmsSenderID() {
        return this.smsSenderID;
    }

    public int hashCode() {
        String str = this.smsBody;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.smsDateTime;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str2 = this.smsSenderID;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setSmsBody(String str) {
        this.smsBody = str;
    }

    public final void setSmsDateTime(Long l10) {
        this.smsDateTime = l10;
    }

    public final void setSmsSenderID(String str) {
        this.smsSenderID = str;
    }

    public String toString() {
        return "SmsDedupeItem(smsBody=" + this.smsBody + ", smsDateTime=" + this.smsDateTime + ", smsSenderID=" + this.smsSenderID + ")";
    }

    public SmsDedupeItem(String str, Long l10, String str2) {
        this.smsBody = str;
        this.smsDateTime = l10;
        this.smsSenderID = str2;
    }

    public /* synthetic */ SmsDedupeItem(String str, Long l10, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : str2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SmsDedupeItem(RechargeSmsData smsData) {
        Intrinsics.checkNotNullParameter(smsData, "smsData");
        String smsBody = smsData.getSmsBody();
        String smsDateTime = smsData.getSmsDateTime();
        this(smsBody, smsDateTime != null ? StringsKt.toLongOrNull(smsDateTime) : null, smsData.getSmsSenderID());
    }
}
