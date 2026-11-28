package p554s4;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: renamed from: s4.W7Cnq5, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJT\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\"\u0010\rR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\r¨\u0006&"}, d2 = {"Ls4/W7Cnq5;", "Ls4/NUIvmoc;", "", "payeeMid", "payeeName", "amount", Item.KEY_TAG, "", "recurranceDay", "payeeMobileNo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ls4/W7Cnq5;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPayeeMid", "getPayeeName", "getAmount", "getTag", "Ljava/lang/Integer;", "getRecurranceDay", "getPayeeMobileNo", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MidDetails implements NUIvmoc {
    public static final int $stable = 0;

    @SerializedName("amount")
    private final String amount;

    @SerializedName("payeeMid")
    private final String payeeMid;

    @SerializedName("payeeMobileNo")
    private final String payeeMobileNo;

    @SerializedName("payeeName")
    private final String payeeName;

    @SerializedName("recurranceDay")
    private final Integer recurranceDay;

    @SerializedName("tags")
    private final String tag;

    public MidDetails(String payeeMid, String payeeName, String str, String str2, Integer num, String str3) {
        Intrinsics.checkNotNullParameter(payeeMid, "payeeMid");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        this.payeeMid = payeeMid;
        this.payeeName = payeeName;
        this.amount = str;
        this.tag = str2;
        this.recurranceDay = num;
        this.payeeMobileNo = str3;
    }

    public static /* synthetic */ MidDetails copy$default(MidDetails midDetails, String str, String str2, String str3, String str4, Integer num, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = midDetails.payeeMid;
        }
        if ((i10 & 2) != 0) {
            str2 = midDetails.payeeName;
        }
        if ((i10 & 4) != 0) {
            str3 = midDetails.amount;
        }
        if ((i10 & 8) != 0) {
            str4 = midDetails.tag;
        }
        if ((i10 & 16) != 0) {
            num = midDetails.recurranceDay;
        }
        if ((i10 & 32) != 0) {
            str5 = midDetails.payeeMobileNo;
        }
        Integer num2 = num;
        String str6 = str5;
        return midDetails.copy(str, str2, str3, str4, num2, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPayeeMid() {
        return this.payeeMid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPayeeName() {
        return this.payeeName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getRecurranceDay() {
        return this.recurranceDay;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    public final MidDetails copy(String payeeMid, String payeeName, String amount, String tag, Integer recurranceDay, String payeeMobileNo) {
        Intrinsics.checkNotNullParameter(payeeMid, "payeeMid");
        Intrinsics.checkNotNullParameter(payeeName, "payeeName");
        return new MidDetails(payeeMid, payeeName, amount, tag, recurranceDay, payeeMobileNo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MidDetails)) {
            return false;
        }
        MidDetails midDetails = (MidDetails) other;
        return Intrinsics.areEqual(this.payeeMid, midDetails.payeeMid) && Intrinsics.areEqual(this.payeeName, midDetails.payeeName) && Intrinsics.areEqual(this.amount, midDetails.amount) && Intrinsics.areEqual(this.tag, midDetails.tag) && Intrinsics.areEqual(this.recurranceDay, midDetails.recurranceDay) && Intrinsics.areEqual(this.payeeMobileNo, midDetails.payeeMobileNo);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getPayeeMid() {
        return this.payeeMid;
    }

    public final String getPayeeMobileNo() {
        return this.payeeMobileNo;
    }

    public final String getPayeeName() {
        return this.payeeName;
    }

    public final Integer getRecurranceDay() {
        return this.recurranceDay;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        int iHashCode = ((this.payeeMid.hashCode() * 31) + this.payeeName.hashCode()) * 31;
        String str = this.amount;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tag;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.recurranceDay;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.payeeMobileNo;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "MidDetails(payeeMid=" + this.payeeMid + ", payeeName=" + this.payeeName + ", amount=" + this.amount + ", tag=" + this.tag + ", recurranceDay=" + this.recurranceDay + ", payeeMobileNo=" + this.payeeMobileNo + ")";
    }

    public /* synthetic */ MidDetails(String str, String str2, String str3, String str4, Integer num, String str5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? null : str5);
    }
}
