package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.model.transaction.XR9Xco, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\u0005¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/pluginupi/common/model/transaction/XR9Xco;", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "Lnet/one97/paytm/pluginupi/common/model/transaction/Jg4Z0Io9;", p497q7.SFMiYa.KEY_DETAILS, "<init>", "(Lnet/one97/paytm/pluginupi/common/model/transaction/Jg4Z0Io9;)V", "component1", "()Lnet/one97/paytm/pluginupi/common/model/transaction/Jg4Z0Io9;", "copy", "(Lnet/one97/paytm/pluginupi/common/model/transaction/Jg4Z0Io9;)Lnet/one97/paytm/pluginupi/common/model/transaction/XR9Xco;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Lnet/one97/paytm/pluginupi/common/model/transaction/Jg4Z0Io9;", "getDetails", "setDetails", "paytmupiplugin_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PendingRequestsModelPlugin extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;

    @SerializedName(p497q7.SFMiYa.KEY_DETAILS)
    private Jg4Z0Io9 details;

    public PendingRequestsModelPlugin(Jg4Z0Io9 jg4Z0Io9) {
        this.details = jg4Z0Io9;
    }

    public static /* synthetic */ PendingRequestsModelPlugin copy$default(PendingRequestsModelPlugin pendingRequestsModelPlugin, Jg4Z0Io9 jg4Z0Io9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            jg4Z0Io9 = pendingRequestsModelPlugin.details;
        }
        return pendingRequestsModelPlugin.copy(jg4Z0Io9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Jg4Z0Io9 getDetails() {
        return this.details;
    }

    public final PendingRequestsModelPlugin copy(Jg4Z0Io9 details) {
        return new PendingRequestsModelPlugin(details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PendingRequestsModelPlugin) && Intrinsics.areEqual(this.details, ((PendingRequestsModelPlugin) other).details);
    }

    public final Jg4Z0Io9 getDetails() {
        return this.details;
    }

    public int hashCode() {
        Jg4Z0Io9 jg4Z0Io9 = this.details;
        if (jg4Z0Io9 == null) {
            return 0;
        }
        return jg4Z0Io9.hashCode();
    }

    public final void setDetails(Jg4Z0Io9 jg4Z0Io9) {
        this.details = jg4Z0Io9;
    }

    public String toString() {
        return "PendingRequestsModelPlugin(details=" + this.details + ")";
    }
}
