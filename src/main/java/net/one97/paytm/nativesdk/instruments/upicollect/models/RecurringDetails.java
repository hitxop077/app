package net.one97.paytm.nativesdk.instruments.upicollect.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/upicollect/models/RecurringDetails;", "Ljava/io/Serializable;", "pspSupportedRecurring", "", "bankSupportedRecurring", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getPspSupportedRecurring", "()Ljava/lang/Boolean;", "setPspSupportedRecurring", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getBankSupportedRecurring", "setBankSupportedRecurring", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lnet/one97/paytm/nativesdk/instruments/upicollect/models/RecurringDetails;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecurringDetails implements Serializable {
    public static final int $stable = 8;
    private Boolean bankSupportedRecurring;
    private Boolean pspSupportedRecurring;

    public RecurringDetails(Boolean bool, Boolean bool2) {
        this.pspSupportedRecurring = bool;
        this.bankSupportedRecurring = bool2;
    }

    public static /* synthetic */ RecurringDetails copy$default(RecurringDetails recurringDetails, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = recurringDetails.pspSupportedRecurring;
        }
        if ((i10 & 2) != 0) {
            bool2 = recurringDetails.bankSupportedRecurring;
        }
        return recurringDetails.copy(bool, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getPspSupportedRecurring() {
        return this.pspSupportedRecurring;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getBankSupportedRecurring() {
        return this.bankSupportedRecurring;
    }

    public final RecurringDetails copy(Boolean pspSupportedRecurring, Boolean bankSupportedRecurring) {
        return new RecurringDetails(pspSupportedRecurring, bankSupportedRecurring);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecurringDetails)) {
            return false;
        }
        RecurringDetails recurringDetails = (RecurringDetails) other;
        return Intrinsics.areEqual(this.pspSupportedRecurring, recurringDetails.pspSupportedRecurring) && Intrinsics.areEqual(this.bankSupportedRecurring, recurringDetails.bankSupportedRecurring);
    }

    public final Boolean getBankSupportedRecurring() {
        return this.bankSupportedRecurring;
    }

    public final Boolean getPspSupportedRecurring() {
        return this.pspSupportedRecurring;
    }

    public int hashCode() {
        Boolean bool = this.pspSupportedRecurring;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.bankSupportedRecurring;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final void setBankSupportedRecurring(Boolean bool) {
        this.bankSupportedRecurring = bool;
    }

    public final void setPspSupportedRecurring(Boolean bool) {
        this.pspSupportedRecurring = bool;
    }

    public String toString() {
        return "RecurringDetails(pspSupportedRecurring=" + this.pspSupportedRecurring + ", bankSupportedRecurring=" + this.bankSupportedRecurring + ")";
    }
}
