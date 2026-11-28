package net.one97.paytm.nativesdk.paymethods.model.publickey;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/publickey/Head;", "", "algo", "", "<init>", "(Ljava/lang/String;)V", "getAlgo", "()Ljava/lang/String;", "setAlgo", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Head {
    public static final int $stable = 8;

    @SerializedName("requestId")
    private String algo;

    public Head() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ Head copy$default(Head head, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = head.algo;
        }
        return head.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAlgo() {
        return this.algo;
    }

    public final Head copy(String algo) {
        return new Head(algo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Head) && Intrinsics.areEqual(this.algo, ((Head) other).algo);
    }

    public final String getAlgo() {
        return this.algo;
    }

    public int hashCode() {
        String str = this.algo;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setAlgo(String str) {
        this.algo = str;
    }

    public String toString() {
        return "Head(algo=" + this.algo + ")";
    }

    public Head(String str) {
        this.algo = str;
    }

    public /* synthetic */ Head(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? "" : str);
    }
}
