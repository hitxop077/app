package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/common/entity/shopping/CJRGroupDisplayValueKey;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "skuId", "", "price", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSkuId", "()Ljava/lang/String;", "getPrice", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRGroupDisplayValueKey implements IJRDataModel {

    @SerializedName("price")
    private final String price;

    @SerializedName("skuId")
    private final String skuId;

    public CJRGroupDisplayValueKey() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CJRGroupDisplayValueKey copy$default(CJRGroupDisplayValueKey cJRGroupDisplayValueKey, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRGroupDisplayValueKey.skuId;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRGroupDisplayValueKey.price;
        }
        return cJRGroupDisplayValueKey.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSkuId() {
        return this.skuId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPrice() {
        return this.price;
    }

    public final CJRGroupDisplayValueKey copy(String skuId, String price) {
        return new CJRGroupDisplayValueKey(skuId, price);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRGroupDisplayValueKey)) {
            return false;
        }
        CJRGroupDisplayValueKey cJRGroupDisplayValueKey = (CJRGroupDisplayValueKey) other;
        return Intrinsics.areEqual(this.skuId, cJRGroupDisplayValueKey.skuId) && Intrinsics.areEqual(this.price, cJRGroupDisplayValueKey.price);
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public int hashCode() {
        String str = this.skuId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.price;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CJRGroupDisplayValueKey(skuId=" + this.skuId + ", price=" + this.price + ")";
    }

    public CJRGroupDisplayValueKey(String str, String str2) {
        this.skuId = str;
        this.price = str2;
    }

    public /* synthetic */ CJRGroupDisplayValueKey(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }
}
