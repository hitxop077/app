package p423nn;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: nn.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JD\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b#\u0010\u000fR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013¨\u0006&"}, d2 = {"Lnn/MY3jR;", "Ljava/io/Serializable;", "", "id", "", "idDeviceSmsDb", "senderId", "smsBody", "", "smsTimestamp", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()J", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lnn/MY3jR;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getId", "Ljava/lang/String;", "getIdDeviceSmsDb", "getSenderId", "getSmsBody", "J", "getSmsTimestamp", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FraudSms implements Serializable {

    @SerializedName("id")
    private final Integer id;

    @SerializedName("idDeviceSmsDb")
    private final String idDeviceSmsDb;

    @SerializedName("senderId")
    private final String senderId;

    @SerializedName("smsBody")
    private final String smsBody;

    @SerializedName("smsTimestamp")
    private final long smsTimestamp;

    public FraudSms(Integer num, String idDeviceSmsDb, String senderId, String smsBody, long j10) {
        Intrinsics.checkNotNullParameter(idDeviceSmsDb, "idDeviceSmsDb");
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        Intrinsics.checkNotNullParameter(smsBody, "smsBody");
        this.id = num;
        this.idDeviceSmsDb = idDeviceSmsDb;
        this.senderId = senderId;
        this.smsBody = smsBody;
        this.smsTimestamp = j10;
    }

    public static /* synthetic */ FraudSms copy$default(FraudSms fraudSms, Integer num, String str, String str2, String str3, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = fraudSms.id;
        }
        if ((i10 & 2) != 0) {
            str = fraudSms.idDeviceSmsDb;
        }
        if ((i10 & 4) != 0) {
            str2 = fraudSms.senderId;
        }
        if ((i10 & 8) != 0) {
            str3 = fraudSms.smsBody;
        }
        if ((i10 & 16) != 0) {
            j10 = fraudSms.smsTimestamp;
        }
        long j11 = j10;
        return fraudSms.copy(num, str, str2, str3, j11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIdDeviceSmsDb() {
        return this.idDeviceSmsDb;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSenderId() {
        return this.senderId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSmsBody() {
        return this.smsBody;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getSmsTimestamp() {
        return this.smsTimestamp;
    }

    public final FraudSms copy(Integer id2, String idDeviceSmsDb, String senderId, String smsBody, long smsTimestamp) {
        Intrinsics.checkNotNullParameter(idDeviceSmsDb, "idDeviceSmsDb");
        Intrinsics.checkNotNullParameter(senderId, "senderId");
        Intrinsics.checkNotNullParameter(smsBody, "smsBody");
        return new FraudSms(id2, idDeviceSmsDb, senderId, smsBody, smsTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FraudSms)) {
            return false;
        }
        FraudSms fraudSms = (FraudSms) other;
        return Intrinsics.areEqual(this.id, fraudSms.id) && Intrinsics.areEqual(this.idDeviceSmsDb, fraudSms.idDeviceSmsDb) && Intrinsics.areEqual(this.senderId, fraudSms.senderId) && Intrinsics.areEqual(this.smsBody, fraudSms.smsBody) && this.smsTimestamp == fraudSms.smsTimestamp;
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getIdDeviceSmsDb() {
        return this.idDeviceSmsDb;
    }

    public final String getSenderId() {
        return this.senderId;
    }

    public final String getSmsBody() {
        return this.smsBody;
    }

    public final long getSmsTimestamp() {
        return this.smsTimestamp;
    }

    public int hashCode() {
        Integer num = this.id;
        return ((((((((num == null ? 0 : num.hashCode()) * 31) + this.idDeviceSmsDb.hashCode()) * 31) + this.senderId.hashCode()) * 31) + this.smsBody.hashCode()) * 31) + Long.hashCode(this.smsTimestamp);
    }

    public String toString() {
        return "FraudSms(id=" + this.id + ", idDeviceSmsDb=" + this.idDeviceSmsDb + ", senderId=" + this.senderId + ", smsBody=" + this.smsBody + ", smsTimestamp=" + this.smsTimestamp + ")";
    }

    public /* synthetic */ FraudSms(Integer num, String str, String str2, String str3, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, str, str2, str3, j10);
    }
}
