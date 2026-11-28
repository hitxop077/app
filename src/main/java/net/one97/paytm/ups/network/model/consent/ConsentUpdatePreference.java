package net.one97.paytm.ups.network.model.consent;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/ups/network/model/consent/ConsentUpdatePreference;", "", "key", "", "value", "", "<init>", "(Ljava/lang/String;Z)V", "getKey", "()Ljava/lang/String;", "setKey", "(Ljava/lang/String;)V", "getValue", "()Z", "setValue", "(Z)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConsentUpdatePreference {

    @SerializedName("key")
    private String key;

    @SerializedName("value")
    private boolean value;

    public ConsentUpdatePreference(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
        this.value = z10;
    }

    public static /* synthetic */ ConsentUpdatePreference copy$default(ConsentUpdatePreference consentUpdatePreference, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = consentUpdatePreference.key;
        }
        if ((i10 & 2) != 0) {
            z10 = consentUpdatePreference.value;
        }
        return consentUpdatePreference.copy(str, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getValue() {
        return this.value;
    }

    public final ConsentUpdatePreference copy(String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new ConsentUpdatePreference(key, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentUpdatePreference)) {
            return false;
        }
        ConsentUpdatePreference consentUpdatePreference = (ConsentUpdatePreference) other;
        return Intrinsics.areEqual(this.key, consentUpdatePreference.key) && this.value == consentUpdatePreference.value;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.key.hashCode() * 31) + Boolean.hashCode(this.value);
    }

    public final void setKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    public final void setValue(boolean z10) {
        this.value = z10;
    }

    public String toString() {
        return "ConsentUpdatePreference(key=" + this.key + ", value=" + this.value + ")";
    }
}
