package p482pn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p692wn.RechargeSmsRegex;

/* JADX INFO: renamed from: pn.RFQ3AA8, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lpn/RFQ3AA8;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lpn/O5Z56VT6;", "fraudSmsRegex", "Lwn/LNd998w;", "rechargeSmsRegex", "<init>", "(Lpn/O5Z56VT6;Lwn/LNd998w;)V", "component1", "()Lpn/O5Z56VT6;", "component2", "()Lwn/LNd998w;", "copy", "(Lpn/O5Z56VT6;Lwn/LNd998w;)Lpn/RFQ3AA8;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lpn/O5Z56VT6;", "getFraudSmsRegex", "Lwn/LNd998w;", "getRechargeSmsRegex", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CommonSmsRegex extends IJRPaytmDataModel {

    @SerializedName("fraud")
    private final SmsRegex fraudSmsRegex;

    @SerializedName("recharge")
    private final RechargeSmsRegex rechargeSmsRegex;

    public CommonSmsRegex() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CommonSmsRegex copy$default(CommonSmsRegex commonSmsRegex, SmsRegex smsRegex, RechargeSmsRegex rechargeSmsRegex, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            smsRegex = commonSmsRegex.fraudSmsRegex;
        }
        if ((i10 & 2) != 0) {
            rechargeSmsRegex = commonSmsRegex.rechargeSmsRegex;
        }
        return commonSmsRegex.copy(smsRegex, rechargeSmsRegex);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SmsRegex getFraudSmsRegex() {
        return this.fraudSmsRegex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final RechargeSmsRegex getRechargeSmsRegex() {
        return this.rechargeSmsRegex;
    }

    public final CommonSmsRegex copy(SmsRegex fraudSmsRegex, RechargeSmsRegex rechargeSmsRegex) {
        return new CommonSmsRegex(fraudSmsRegex, rechargeSmsRegex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonSmsRegex)) {
            return false;
        }
        CommonSmsRegex commonSmsRegex = (CommonSmsRegex) other;
        return Intrinsics.areEqual(this.fraudSmsRegex, commonSmsRegex.fraudSmsRegex) && Intrinsics.areEqual(this.rechargeSmsRegex, commonSmsRegex.rechargeSmsRegex);
    }

    public final SmsRegex getFraudSmsRegex() {
        return this.fraudSmsRegex;
    }

    public final RechargeSmsRegex getRechargeSmsRegex() {
        return this.rechargeSmsRegex;
    }

    public int hashCode() {
        SmsRegex smsRegex = this.fraudSmsRegex;
        int iHashCode = (smsRegex == null ? 0 : smsRegex.hashCode()) * 31;
        RechargeSmsRegex rechargeSmsRegex = this.rechargeSmsRegex;
        return iHashCode + (rechargeSmsRegex != null ? rechargeSmsRegex.hashCode() : 0);
    }

    public String toString() {
        return "CommonSmsRegex(fraudSmsRegex=" + this.fraudSmsRegex + ", rechargeSmsRegex=" + this.rechargeSmsRegex + ")";
    }

    public /* synthetic */ CommonSmsRegex(SmsRegex smsRegex, RechargeSmsRegex rechargeSmsRegex, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : smsRegex, (i10 & 2) != 0 ? null : rechargeSmsRegex);
    }

    public CommonSmsRegex(SmsRegex smsRegex, RechargeSmsRegex rechargeSmsRegex) {
        this.fraudSmsRegex = smsRegex;
        this.rechargeSmsRegex = rechargeSmsRegex;
    }
}
