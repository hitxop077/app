package p482pn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0003\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001b\u0010\n¨\u0006\u001c"}, d2 = {"Lpn/XbU7b;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "isDefault", "", "key", "value", "<init>", "(ZLjava/lang/String;Z)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "copy", "(ZLjava/lang/String;Z)Lpn/XbU7b;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "Ljava/lang/String;", "getKey", "getValue", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class XbU7b extends IJRPaytmDataModel {

    @SerializedName("isDefault")
    private final boolean isDefault;

    @SerializedName("key")
    private final String key;

    @SerializedName("value")
    private final boolean value;

    public XbU7b(boolean z10, String key, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.isDefault = z10;
        this.key = key;
        this.value = z11;
    }

    public static /* synthetic */ XbU7b copy$default(XbU7b xbU7b, boolean z10, String str, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = xbU7b.isDefault;
        }
        if ((i10 & 2) != 0) {
            str = xbU7b.key;
        }
        if ((i10 & 4) != 0) {
            z11 = xbU7b.value;
        }
        return xbU7b.copy(z10, str, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsDefault() {
        return this.isDefault;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getValue() {
        return this.value;
    }

    public final XbU7b copy(boolean isDefault, String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new XbU7b(isDefault, key, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) other;
        return this.isDefault == xbU7b.isDefault && Intrinsics.areEqual(this.key, xbU7b.key) && this.value == xbU7b.value;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean getValue() {
        return this.value;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isDefault) * 31) + this.key.hashCode()) * 31) + Boolean.hashCode(this.value);
    }

    public final boolean isDefault() {
        return this.isDefault;
    }

    public String toString() {
        return zkhTrzmEWKTQ.hxLWDUNzHpjgEx + this.isDefault + ", key=" + this.key + ", value=" + this.value + ")";
    }
}
