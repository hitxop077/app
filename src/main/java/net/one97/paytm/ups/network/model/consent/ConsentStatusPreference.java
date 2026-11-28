package net.one97.paytm.ups.network.model.consent;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lnet/one97/paytm/ups/network/model/consent/ConsentStatusPreference;", "", "isDefault", "", "key", "", "value", "<init>", "(ZLjava/lang/String;Z)V", "()Z", "getKey", "()Ljava/lang/String;", "getValue", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConsentStatusPreference {
    private final boolean isDefault;
    private final String key;
    private final boolean value;

    public ConsentStatusPreference(boolean z10, String key, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.isDefault = z10;
        this.key = key;
        this.value = z11;
    }

    public static /* synthetic */ ConsentStatusPreference copy$default(ConsentStatusPreference consentStatusPreference, boolean z10, String str, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = consentStatusPreference.isDefault;
        }
        if ((i10 & 2) != 0) {
            str = consentStatusPreference.key;
        }
        if ((i10 & 4) != 0) {
            z11 = consentStatusPreference.value;
        }
        return consentStatusPreference.copy(z10, str, z11);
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

    public final ConsentStatusPreference copy(boolean isDefault, String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new ConsentStatusPreference(isDefault, key, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentStatusPreference)) {
            return false;
        }
        ConsentStatusPreference consentStatusPreference = (ConsentStatusPreference) other;
        return this.isDefault == consentStatusPreference.isDefault && Intrinsics.areEqual(this.key, consentStatusPreference.key) && this.value == consentStatusPreference.value;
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
        return "ConsentStatusPreference(isDefault=" + this.isDefault + ", key=" + this.key + ", value=" + this.value + ")";
    }
}
