package net.one97.paytm.ups.network.model.consent;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/ups/network/model/consent/Request;", "", "preferenceKey", "", "preferenceValue", "", "<init>", "(Ljava/lang/String;Z)V", "getPreferenceKey", "()Ljava/lang/String;", "getPreferenceValue", "()Z", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Request {
    private final String preferenceKey;
    private final boolean preferenceValue;

    public Request(String preferenceKey, boolean z10) {
        Intrinsics.checkNotNullParameter(preferenceKey, "preferenceKey");
        this.preferenceKey = preferenceKey;
        this.preferenceValue = z10;
    }

    public static /* synthetic */ Request copy$default(Request request, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = request.preferenceKey;
        }
        if ((i10 & 2) != 0) {
            z10 = request.preferenceValue;
        }
        return request.copy(str, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPreferenceKey() {
        return this.preferenceKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getPreferenceValue() {
        return this.preferenceValue;
    }

    public final Request copy(String preferenceKey, boolean preferenceValue) {
        Intrinsics.checkNotNullParameter(preferenceKey, "preferenceKey");
        return new Request(preferenceKey, preferenceValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Request)) {
            return false;
        }
        Request request = (Request) other;
        return Intrinsics.areEqual(this.preferenceKey, request.preferenceKey) && this.preferenceValue == request.preferenceValue;
    }

    public final String getPreferenceKey() {
        return this.preferenceKey;
    }

    public final boolean getPreferenceValue() {
        return this.preferenceValue;
    }

    public int hashCode() {
        return (this.preferenceKey.hashCode() * 31) + Boolean.hashCode(this.preferenceValue);
    }

    public String toString() {
        return "Request(preferenceKey=" + this.preferenceKey + ", preferenceValue=" + this.preferenceValue + ")";
    }
}
