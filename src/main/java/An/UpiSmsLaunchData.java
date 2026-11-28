package An;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: An.LNd998w, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ@\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\u001f\u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"LAn/LNd998w;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "maxSmsReadRangeInDays", "maxSmsReadCount", "maxIFSCReturnCount", "", "cdnConfigUrl", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "component3", "component4", "()Ljava/lang/String;", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)LAn/LNd998w;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getMaxSmsReadRangeInDays", "setMaxSmsReadRangeInDays", "(Ljava/lang/Integer;)V", "getMaxSmsReadCount", "setMaxSmsReadCount", "getMaxIFSCReturnCount", "setMaxIFSCReturnCount", "Ljava/lang/String;", "getCdnConfigUrl", "setCdnConfigUrl", "(Ljava/lang/String;)V", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UpiSmsLaunchData extends IJRPaytmDataModel {

    @SerializedName("cdnConfigUrl")
    private String cdnConfigUrl;

    @SerializedName("maxIFSCReturnCount")
    private Integer maxIFSCReturnCount;

    @SerializedName("maxSmsReadCount")
    private Integer maxSmsReadCount;

    @SerializedName("maxSmsReadRangeInDays")
    private Integer maxSmsReadRangeInDays;

    public UpiSmsLaunchData() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ UpiSmsLaunchData copy$default(UpiSmsLaunchData upiSmsLaunchData, Integer num, Integer num2, Integer num3, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = upiSmsLaunchData.maxSmsReadRangeInDays;
        }
        if ((i10 & 2) != 0) {
            num2 = upiSmsLaunchData.maxSmsReadCount;
        }
        if ((i10 & 4) != 0) {
            num3 = upiSmsLaunchData.maxIFSCReturnCount;
        }
        if ((i10 & 8) != 0) {
            str = upiSmsLaunchData.cdnConfigUrl;
        }
        return upiSmsLaunchData.copy(num, num2, num3, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getMaxSmsReadRangeInDays() {
        return this.maxSmsReadRangeInDays;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMaxSmsReadCount() {
        return this.maxSmsReadCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMaxIFSCReturnCount() {
        return this.maxIFSCReturnCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCdnConfigUrl() {
        return this.cdnConfigUrl;
    }

    public final UpiSmsLaunchData copy(Integer maxSmsReadRangeInDays, Integer maxSmsReadCount, Integer maxIFSCReturnCount, String cdnConfigUrl) {
        return new UpiSmsLaunchData(maxSmsReadRangeInDays, maxSmsReadCount, maxIFSCReturnCount, cdnConfigUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpiSmsLaunchData)) {
            return false;
        }
        UpiSmsLaunchData upiSmsLaunchData = (UpiSmsLaunchData) other;
        return Intrinsics.areEqual(this.maxSmsReadRangeInDays, upiSmsLaunchData.maxSmsReadRangeInDays) && Intrinsics.areEqual(this.maxSmsReadCount, upiSmsLaunchData.maxSmsReadCount) && Intrinsics.areEqual(this.maxIFSCReturnCount, upiSmsLaunchData.maxIFSCReturnCount) && Intrinsics.areEqual(this.cdnConfigUrl, upiSmsLaunchData.cdnConfigUrl);
    }

    public final String getCdnConfigUrl() {
        return this.cdnConfigUrl;
    }

    public final Integer getMaxIFSCReturnCount() {
        return this.maxIFSCReturnCount;
    }

    public final Integer getMaxSmsReadCount() {
        return this.maxSmsReadCount;
    }

    public final Integer getMaxSmsReadRangeInDays() {
        return this.maxSmsReadRangeInDays;
    }

    public int hashCode() {
        Integer num = this.maxSmsReadRangeInDays;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.maxSmsReadCount;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.maxIFSCReturnCount;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.cdnConfigUrl;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final void setCdnConfigUrl(String str) {
        this.cdnConfigUrl = str;
    }

    public final void setMaxIFSCReturnCount(Integer num) {
        this.maxIFSCReturnCount = num;
    }

    public final void setMaxSmsReadCount(Integer num) {
        this.maxSmsReadCount = num;
    }

    public final void setMaxSmsReadRangeInDays(Integer num) {
        this.maxSmsReadRangeInDays = num;
    }

    public String toString() {
        return "UpiSmsLaunchData(maxSmsReadRangeInDays=" + this.maxSmsReadRangeInDays + ", maxSmsReadCount=" + this.maxSmsReadCount + ", maxIFSCReturnCount=" + this.maxIFSCReturnCount + ", cdnConfigUrl=" + this.cdnConfigUrl + ")";
    }

    public /* synthetic */ UpiSmsLaunchData(Integer num, Integer num2, Integer num3, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2, (i10 & 4) != 0 ? null : num3, (i10 & 8) != 0 ? null : str);
    }

    public UpiSmsLaunchData(Integer num, Integer num2, Integer num3, String str) {
        this.maxSmsReadRangeInDays = num;
        this.maxSmsReadCount = num2;
        this.maxIFSCReturnCount = num3;
        this.cdnConfigUrl = str;
    }
}
