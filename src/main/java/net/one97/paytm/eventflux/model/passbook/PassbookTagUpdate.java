package net.one97.paytm.eventflux.model.passbook;

import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007¨\u0006\u0015"}, d2 = {"Lnet/one97/paytm/eventflux/model/passbook/PassbookTagUpdate;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "", "isTagUpdated", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lnet/one97/paytm/eventflux/model/passbook/PassbookTagUpdate;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PassbookTagUpdate extends GU39Hcg {
    private final boolean isTagUpdated;

    public PassbookTagUpdate(boolean z10) {
        this.isTagUpdated = z10;
    }

    public static /* synthetic */ PassbookTagUpdate copy$default(PassbookTagUpdate passbookTagUpdate, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = passbookTagUpdate.isTagUpdated;
        }
        return passbookTagUpdate.copy(z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsTagUpdated() {
        return this.isTagUpdated;
    }

    public final PassbookTagUpdate copy(boolean isTagUpdated) {
        return new PassbookTagUpdate(isTagUpdated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PassbookTagUpdate) && this.isTagUpdated == ((PassbookTagUpdate) other).isTagUpdated;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isTagUpdated);
    }

    public final boolean isTagUpdated() {
        return this.isTagUpdated;
    }

    public String toString() {
        return "PassbookTagUpdate(isTagUpdated=" + this.isTagUpdated + ")";
    }
}
