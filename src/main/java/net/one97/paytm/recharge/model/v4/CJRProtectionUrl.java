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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRProtectionUrl;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "android", "", "<init>", "(Ljava/lang/String;)V", "getAndroid", "()Ljava/lang/String;", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRProtectionUrl extends IJRPaytmDataModel {

    @SerializedName("android")
    private final String android;

    public CJRProtectionUrl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ CJRProtectionUrl copy$default(CJRProtectionUrl cJRProtectionUrl, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cJRProtectionUrl.android;
        }
        return cJRProtectionUrl.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAndroid() {
        return this.android;
    }

    public final CJRProtectionUrl copy(String android2) {
        return new CJRProtectionUrl(android2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CJRProtectionUrl) && Intrinsics.areEqual(this.android, ((CJRProtectionUrl) other).android);
    }

    public final String getAndroid() {
        return this.android;
    }

    public int hashCode() {
        String str = this.android;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "CJRProtectionUrl(android=" + this.android + ")";
    }

    public /* synthetic */ CJRProtectionUrl(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str);
    }

    public CJRProtectionUrl(String str) {
        this.android = str;
    }
}
