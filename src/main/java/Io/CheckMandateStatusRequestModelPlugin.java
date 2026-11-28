package Io;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: Io.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b \u0010\u000b¨\u0006!"}, d2 = {"LIo/AAnYcst;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "", SDKConstants.SEQUENCE_NUMBER, "txnId", "deviceId", "channelCode", "mobile", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LIo/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSeqNo", "getTxnId", "getDeviceId", "getChannelCode", "getMobile", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CheckMandateStatusRequestModelPlugin extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("channel-code")
    private final String channelCode;

    @SerializedName("device-id")
    private final String deviceId;

    @SerializedName("mobile")
    private final String mobile;

    @SerializedName("seq-no")
    private final String seqNo;

    @SerializedName("txn-id")
    private final String txnId;

    public CheckMandateStatusRequestModelPlugin(String seqNo, String txnId, String deviceId, String channelCode, String mobile) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        this.seqNo = seqNo;
        this.txnId = txnId;
        this.deviceId = deviceId;
        this.channelCode = channelCode;
        this.mobile = mobile;
    }

    public static /* synthetic */ CheckMandateStatusRequestModelPlugin copy$default(CheckMandateStatusRequestModelPlugin checkMandateStatusRequestModelPlugin, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = checkMandateStatusRequestModelPlugin.seqNo;
        }
        if ((i10 & 2) != 0) {
            str2 = checkMandateStatusRequestModelPlugin.txnId;
        }
        if ((i10 & 4) != 0) {
            str3 = checkMandateStatusRequestModelPlugin.deviceId;
        }
        if ((i10 & 8) != 0) {
            str4 = checkMandateStatusRequestModelPlugin.channelCode;
        }
        if ((i10 & 16) != 0) {
            str5 = checkMandateStatusRequestModelPlugin.mobile;
        }
        String str6 = str5;
        String str7 = str3;
        return checkMandateStatusRequestModelPlugin.copy(str, str2, str7, str4, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSeqNo() {
        return this.seqNo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTxnId() {
        return this.txnId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getChannelCode() {
        return this.channelCode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    public final CheckMandateStatusRequestModelPlugin copy(String seqNo, String txnId, String deviceId, String channelCode, String mobile) {
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(txnId, "txnId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(channelCode, "channelCode");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        return new CheckMandateStatusRequestModelPlugin(seqNo, txnId, deviceId, channelCode, mobile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckMandateStatusRequestModelPlugin)) {
            return false;
        }
        CheckMandateStatusRequestModelPlugin checkMandateStatusRequestModelPlugin = (CheckMandateStatusRequestModelPlugin) other;
        return Intrinsics.areEqual(this.seqNo, checkMandateStatusRequestModelPlugin.seqNo) && Intrinsics.areEqual(this.txnId, checkMandateStatusRequestModelPlugin.txnId) && Intrinsics.areEqual(this.deviceId, checkMandateStatusRequestModelPlugin.deviceId) && Intrinsics.areEqual(this.channelCode, checkMandateStatusRequestModelPlugin.channelCode) && Intrinsics.areEqual(this.mobile, checkMandateStatusRequestModelPlugin.mobile);
    }

    public final String getChannelCode() {
        return this.channelCode;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getMobile() {
        return this.mobile;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public int hashCode() {
        return (((((((this.seqNo.hashCode() * 31) + this.txnId.hashCode()) * 31) + this.deviceId.hashCode()) * 31) + this.channelCode.hashCode()) * 31) + this.mobile.hashCode();
    }

    public String toString() {
        return "CheckMandateStatusRequestModelPlugin(seqNo=" + this.seqNo + ", txnId=" + this.txnId + ", deviceId=" + this.deviceId + ", channelCode=" + this.channelCode + ", mobile=" + this.mobile + ")";
    }
}
