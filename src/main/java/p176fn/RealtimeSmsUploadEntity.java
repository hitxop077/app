package p176fn;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.smssdk.common.dedupe.RFQ3AA8;
import p207gn.SmsDedupeItem;

/* JADX INFO: renamed from: fn.JQAVH, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e¨\u0006\u001e"}, d2 = {"Lfn/JQAVH;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "smsTimestamp", "", "smsHash", "<init>", "(JLjava/lang/String;)V", "Lgn/MY3jR;", "smsData", "(Lgn/MY3jR;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "copy", "(JLjava/lang/String;)Lfn/JQAVH;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "J", "getSmsTimestamp", "Ljava/lang/String;", "getSmsHash", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RealtimeSmsUploadEntity implements IJRDataModel {

    @SerializedName("smsHash")
    private final String smsHash;

    @SerializedName("smsTimestamp")
    private final long smsTimestamp;

    public RealtimeSmsUploadEntity(long j10, String smsHash) {
        Intrinsics.checkNotNullParameter(smsHash, "smsHash");
        this.smsTimestamp = j10;
        this.smsHash = smsHash;
    }

    public static /* synthetic */ RealtimeSmsUploadEntity copy$default(RealtimeSmsUploadEntity realtimeSmsUploadEntity, long j10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = realtimeSmsUploadEntity.smsTimestamp;
        }
        if ((i10 & 2) != 0) {
            str = realtimeSmsUploadEntity.smsHash;
        }
        return realtimeSmsUploadEntity.copy(j10, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSmsTimestamp() {
        return this.smsTimestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSmsHash() {
        return this.smsHash;
    }

    public final RealtimeSmsUploadEntity copy(long smsTimestamp, String smsHash) {
        Intrinsics.checkNotNullParameter(smsHash, "smsHash");
        return new RealtimeSmsUploadEntity(smsTimestamp, smsHash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeSmsUploadEntity)) {
            return false;
        }
        RealtimeSmsUploadEntity realtimeSmsUploadEntity = (RealtimeSmsUploadEntity) other;
        return this.smsTimestamp == realtimeSmsUploadEntity.smsTimestamp && Intrinsics.areEqual(this.smsHash, realtimeSmsUploadEntity.smsHash);
    }

    public final String getSmsHash() {
        return this.smsHash;
    }

    public final long getSmsTimestamp() {
        return this.smsTimestamp;
    }

    public int hashCode() {
        return (Long.hashCode(this.smsTimestamp) * 31) + this.smsHash.hashCode();
    }

    public String toString() {
        return "RealtimeSmsUploadEntity(smsTimestamp=" + this.smsTimestamp + ", smsHash=" + this.smsHash + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RealtimeSmsUploadEntity(SmsDedupeItem smsData) {
        Intrinsics.checkNotNullParameter(smsData, "smsData");
        String strAXYSYCVY = RFQ3AA8.eszJ2B0a.aXYSYCVY(smsData);
        Long smsDateTime = smsData.getSmsDateTime();
        this(smsDateTime != null ? smsDateTime.longValue() : -1L, strAXYSYCVY);
    }
}
