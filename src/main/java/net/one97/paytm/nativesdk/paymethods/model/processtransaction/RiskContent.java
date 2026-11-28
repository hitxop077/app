package net.one97.paytm.nativesdk.paymethods.model.processtransaction;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/RiskContent;", "Ljava/io/Serializable;", Constants.RISK_EVENT_LINK_ID, "", "<init>", "(Ljava/lang/String;)V", "()V", "getEventLinkId", "()Ljava/lang/String;", "setEventLinkId", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RiskContent implements Serializable {
    public static final int $stable = 8;
    private String eventLinkId;

    public RiskContent(String str) {
        this.eventLinkId = str;
    }

    public static /* synthetic */ RiskContent copy$default(RiskContent riskContent, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = riskContent.eventLinkId;
        }
        return riskContent.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEventLinkId() {
        return this.eventLinkId;
    }

    public final RiskContent copy(String eventLinkId) {
        return new RiskContent(eventLinkId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RiskContent) && Intrinsics.areEqual(this.eventLinkId, ((RiskContent) other).eventLinkId);
    }

    public final String getEventLinkId() {
        return this.eventLinkId;
    }

    public int hashCode() {
        String str = this.eventLinkId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setEventLinkId(String str) {
        this.eventLinkId = str;
    }

    public String toString() {
        return "RiskContent(eventLinkId=" + this.eventLinkId + ")";
    }

    public RiskContent() {
        this(null);
    }
}
