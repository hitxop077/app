package net.one97.paytm.nativesdk.common.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J)\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/AddNPayConsentAvailability;", "", "isAvailable", "", "consentText", "", "defaultCheckValue", "<init>", "(ZLjava/lang/String;Z)V", "()Z", "setAvailable", "(Z)V", "getConsentText", "()Ljava/lang/String;", "setConsentText", "(Ljava/lang/String;)V", "getDefaultCheckValue", "setDefaultCheckValue", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AddNPayConsentAvailability {
    public static final int $stable = 8;
    private String consentText;
    private boolean defaultCheckValue;
    private boolean isAvailable;

    public AddNPayConsentAvailability(boolean z10, String str, boolean z11) {
        this.isAvailable = z10;
        this.consentText = str;
        this.defaultCheckValue = z11;
    }

    public static /* synthetic */ AddNPayConsentAvailability copy$default(AddNPayConsentAvailability addNPayConsentAvailability, boolean z10, String str, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = addNPayConsentAvailability.isAvailable;
        }
        if ((i10 & 2) != 0) {
            str = addNPayConsentAvailability.consentText;
        }
        if ((i10 & 4) != 0) {
            z11 = addNPayConsentAvailability.defaultCheckValue;
        }
        return addNPayConsentAvailability.copy(z10, str, z11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsAvailable() {
        return this.isAvailable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConsentText() {
        return this.consentText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getDefaultCheckValue() {
        return this.defaultCheckValue;
    }

    public final AddNPayConsentAvailability copy(boolean isAvailable, String consentText, boolean defaultCheckValue) {
        return new AddNPayConsentAvailability(isAvailable, consentText, defaultCheckValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddNPayConsentAvailability)) {
            return false;
        }
        AddNPayConsentAvailability addNPayConsentAvailability = (AddNPayConsentAvailability) other;
        return this.isAvailable == addNPayConsentAvailability.isAvailable && Intrinsics.areEqual(this.consentText, addNPayConsentAvailability.consentText) && this.defaultCheckValue == addNPayConsentAvailability.defaultCheckValue;
    }

    public final String getConsentText() {
        return this.consentText;
    }

    public final boolean getDefaultCheckValue() {
        return this.defaultCheckValue;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isAvailable) * 31;
        String str = this.consentText;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.defaultCheckValue);
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final void setAvailable(boolean z10) {
        this.isAvailable = z10;
    }

    public final void setConsentText(String str) {
        this.consentText = str;
    }

    public final void setDefaultCheckValue(boolean z10) {
        this.defaultCheckValue = z10;
    }

    public String toString() {
        return "AddNPayConsentAvailability(isAvailable=" + this.isAvailable + ", consentText=" + this.consentText + ", defaultCheckValue=" + this.defaultCheckValue + ")";
    }
}
