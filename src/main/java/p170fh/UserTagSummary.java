package p170fh;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: renamed from: fh.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000eJ\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJ^\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0010J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b#\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b%\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010\u000eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b'\u0010\u000e¨\u0006("}, d2 = {"Lfh/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", Item.KEY_TAG, "", "spentTxnCount", "receivedTxnCount", "spentAmt", "receivedAmt", "spentPercentage", "receivedPercentage", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lfh/RFQ3AA8;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTag", "I", "getSpentTxnCount", "getReceivedTxnCount", "getSpentAmt", "getReceivedAmt", "getSpentPercentage", "getReceivedPercentage", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserTagSummary extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("receivedAmt")
    private final String receivedAmt;

    @SerializedName("receivedPercentage")
    private final String receivedPercentage;

    @SerializedName("receivedTxnCount")
    private final int receivedTxnCount;

    @SerializedName("spentAmt")
    private final String spentAmt;

    @SerializedName("spentPercentage")
    private final String spentPercentage;

    @SerializedName("spentTxnCount")
    private final int spentTxnCount;

    @SerializedName(Item.KEY_TAG)
    private final String tag;

    public /* synthetic */ UserTagSummary(String str, int i10, int i11, String str2, String str3, String str4, String str5, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i12 & 2) != 0 ? 0 : i10, (i12 & 4) != 0 ? 0 : i11, str2, str3, (i12 & 32) != 0 ? null : str4, (i12 & 64) != 0 ? null : str5);
    }

    public static /* synthetic */ UserTagSummary copy$default(UserTagSummary userTagSummary, String str, int i10, int i11, String str2, String str3, String str4, String str5, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = userTagSummary.tag;
        }
        if ((i12 & 2) != 0) {
            i10 = userTagSummary.spentTxnCount;
        }
        if ((i12 & 4) != 0) {
            i11 = userTagSummary.receivedTxnCount;
        }
        if ((i12 & 8) != 0) {
            str2 = userTagSummary.spentAmt;
        }
        if ((i12 & 16) != 0) {
            str3 = userTagSummary.receivedAmt;
        }
        if ((i12 & 32) != 0) {
            str4 = userTagSummary.spentPercentage;
        }
        if ((i12 & 64) != 0) {
            str5 = userTagSummary.receivedPercentage;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str3;
        int i13 = i11;
        return userTagSummary.copy(str, i10, i13, str2, str8, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSpentTxnCount() {
        return this.spentTxnCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getReceivedTxnCount() {
        return this.receivedTxnCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSpentAmt() {
        return this.spentAmt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReceivedAmt() {
        return this.receivedAmt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSpentPercentage() {
        return this.spentPercentage;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getReceivedPercentage() {
        return this.receivedPercentage;
    }

    public final UserTagSummary copy(String tag, int spentTxnCount, int receivedTxnCount, String spentAmt, String receivedAmt, String spentPercentage, String receivedPercentage) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new UserTagSummary(tag, spentTxnCount, receivedTxnCount, spentAmt, receivedAmt, spentPercentage, receivedPercentage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserTagSummary)) {
            return false;
        }
        UserTagSummary userTagSummary = (UserTagSummary) other;
        return Intrinsics.areEqual(this.tag, userTagSummary.tag) && this.spentTxnCount == userTagSummary.spentTxnCount && this.receivedTxnCount == userTagSummary.receivedTxnCount && Intrinsics.areEqual(this.spentAmt, userTagSummary.spentAmt) && Intrinsics.areEqual(this.receivedAmt, userTagSummary.receivedAmt) && Intrinsics.areEqual(this.spentPercentage, userTagSummary.spentPercentage) && Intrinsics.areEqual(this.receivedPercentage, userTagSummary.receivedPercentage);
    }

    public final String getReceivedAmt() {
        return this.receivedAmt;
    }

    public final String getReceivedPercentage() {
        return this.receivedPercentage;
    }

    public final int getReceivedTxnCount() {
        return this.receivedTxnCount;
    }

    public final String getSpentAmt() {
        return this.spentAmt;
    }

    public final String getSpentPercentage() {
        return this.spentPercentage;
    }

    public final int getSpentTxnCount() {
        return this.spentTxnCount;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        int iHashCode = ((((this.tag.hashCode() * 31) + Integer.hashCode(this.spentTxnCount)) * 31) + Integer.hashCode(this.receivedTxnCount)) * 31;
        String str = this.spentAmt;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.receivedAmt;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.spentPercentage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.receivedPercentage;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "UserTagSummary(tag=" + this.tag + ", spentTxnCount=" + this.spentTxnCount + ", receivedTxnCount=" + this.receivedTxnCount + ", spentAmt=" + this.spentAmt + ", receivedAmt=" + this.receivedAmt + ", spentPercentage=" + this.spentPercentage + ", receivedPercentage=" + this.receivedPercentage + ")";
    }

    public UserTagSummary(String tag, int i10, int i11, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tag = tag;
        this.spentTxnCount = i10;
        this.receivedTxnCount = i11;
        this.spentAmt = str;
        this.receivedAmt = str2;
        this.spentPercentage = str3;
        this.receivedPercentage = str4;
    }
}
