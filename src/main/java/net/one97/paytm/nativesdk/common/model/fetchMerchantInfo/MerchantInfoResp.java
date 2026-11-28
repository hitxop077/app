package net.one97.paytm.nativesdk.common.model.fetchMerchantInfo;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/fetchMerchantInfo/MerchantInfoResp;", "", "merBusName", "", "merLogoUrl", "merDispname", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMerBusName", "()Ljava/lang/String;", "getMerLogoUrl", "getMerDispname", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MerchantInfoResp {
    public static final int $stable = 0;

    @SerializedName("merBusName")
    private final String merBusName;

    @SerializedName("merDispname")
    private final String merDispname;

    @SerializedName("merLogoUrl")
    private final String merLogoUrl;

    public MerchantInfoResp() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ MerchantInfoResp copy$default(MerchantInfoResp merchantInfoResp, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = merchantInfoResp.merBusName;
        }
        if ((i10 & 2) != 0) {
            str2 = merchantInfoResp.merLogoUrl;
        }
        if ((i10 & 4) != 0) {
            str3 = merchantInfoResp.merDispname;
        }
        return merchantInfoResp.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMerBusName() {
        return this.merBusName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMerLogoUrl() {
        return this.merLogoUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMerDispname() {
        return this.merDispname;
    }

    public final MerchantInfoResp copy(String merBusName, String merLogoUrl, String merDispname) {
        return new MerchantInfoResp(merBusName, merLogoUrl, merDispname);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MerchantInfoResp)) {
            return false;
        }
        MerchantInfoResp merchantInfoResp = (MerchantInfoResp) other;
        return Intrinsics.areEqual(this.merBusName, merchantInfoResp.merBusName) && Intrinsics.areEqual(this.merLogoUrl, merchantInfoResp.merLogoUrl) && Intrinsics.areEqual(this.merDispname, merchantInfoResp.merDispname);
    }

    public final String getMerBusName() {
        return this.merBusName;
    }

    public final String getMerDispname() {
        return this.merDispname;
    }

    public final String getMerLogoUrl() {
        return this.merLogoUrl;
    }

    public int hashCode() {
        String str = this.merBusName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.merLogoUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.merDispname;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "MerchantInfoResp(merBusName=" + this.merBusName + ", merLogoUrl=" + this.merLogoUrl + ", merDispname=" + this.merDispname + ")";
    }

    public MerchantInfoResp(String str, String str2, String str3) {
        this.merBusName = str;
        this.merLogoUrl = str2;
        this.merDispname = str3;
    }

    public /* synthetic */ MerchantInfoResp(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }
}
