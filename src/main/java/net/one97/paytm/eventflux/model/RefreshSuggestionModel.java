package net.one97.paytm.eventflux.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p289jd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/eventflux/model/RefreshSuggestionModel;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "Ljd/Lx1jI;", "reason", "<init>", "(Ljd/Lx1jI;)V", "component1", "()Ljd/Lx1jI;", "copy", "(Ljd/Lx1jI;)Lnet/one97/paytm/eventflux/model/RefreshSuggestionModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljd/Lx1jI;", "getReason", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RefreshSuggestionModel extends GU39Hcg {

    @SerializedName("reason")
    private final Lx1jI reason;

    public RefreshSuggestionModel(Lx1jI reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
    }

    public static /* synthetic */ RefreshSuggestionModel copy$default(RefreshSuggestionModel refreshSuggestionModel, Lx1jI lx1jI, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lx1jI = refreshSuggestionModel.reason;
        }
        return refreshSuggestionModel.copy(lx1jI);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Lx1jI getReason() {
        return this.reason;
    }

    public final RefreshSuggestionModel copy(Lx1jI reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return new RefreshSuggestionModel(reason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RefreshSuggestionModel) && this.reason == ((RefreshSuggestionModel) other).reason;
    }

    public final Lx1jI getReason() {
        return this.reason;
    }

    public int hashCode() {
        return this.reason.hashCode();
    }

    public String toString() {
        return "RefreshSuggestionModel(reason=" + this.reason + ")";
    }
}
