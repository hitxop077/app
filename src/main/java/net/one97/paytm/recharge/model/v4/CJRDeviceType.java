package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u0004\u0018\u00010\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRDeviceType;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "android", "", "listTypeLanding", "default", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAndroid", "()Ljava/lang/String;", "getListTypeLanding", "getDefault", "getAndroidType", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRDeviceType extends IJRPaytmDataModel {

    @SerializedName("android")
    private final String android;

    @SerializedName("defaultValue")
    private final String default;

    @SerializedName("list_type_landing")
    private final String listTypeLanding;

    public CJRDeviceType() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ CJRDeviceType copy$default(CJRDeviceType cJRDeviceType, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRDeviceType.android;
        }
        if ((i10 & 2) != 0) {
            str2 = cJRDeviceType.listTypeLanding;
        }
        if ((i10 & 4) != 0) {
            str3 = cJRDeviceType.default;
        }
        return cJRDeviceType.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAndroid() {
        return this.android;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getListTypeLanding() {
        return this.listTypeLanding;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDefault() {
        return this.default;
    }

    public final CJRDeviceType copy(String android2, String listTypeLanding, String str) {
        return new CJRDeviceType(android2, listTypeLanding, str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CJRDeviceType)) {
            return false;
        }
        CJRDeviceType cJRDeviceType = (CJRDeviceType) other;
        return Intrinsics.areEqual(this.android, cJRDeviceType.android) && Intrinsics.areEqual(this.listTypeLanding, cJRDeviceType.listTypeLanding) && Intrinsics.areEqual(this.default, cJRDeviceType.default);
    }

    public final String getAndroid() {
        return this.android;
    }

    public final String getAndroidType() {
        String str = this.android;
        return str != null ? str : this.default;
    }

    public final String getDefault() {
        return this.default;
    }

    public final String getListTypeLanding() {
        return this.listTypeLanding;
    }

    public int hashCode() {
        String str = this.android;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.listTypeLanding;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.default;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "CJRDeviceType(android=" + this.android + ", listTypeLanding=" + this.listTypeLanding + ", default=" + this.default + ")";
    }

    public /* synthetic */ CJRDeviceType(String str, String str2, String str3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public CJRDeviceType(String str, String str2, String str3) {
        this.android = str;
        this.listTypeLanding = str2;
        this.default = str3;
    }
}
