package net.one97.paytm.nativesdk.unified_onus.model;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/nativesdk/unified_onus/model/UnifiedOfferDetailsForCheckout;", "", SDKConstants.KEY_UNIFIED_OFFERS_TOKEN, "", "paymentDetails", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "getUnifiedOffersToken", "()Ljava/lang/String;", "setUnifiedOffersToken", "(Ljava/lang/String;)V", "getPaymentDetails", "()Ljava/lang/Object;", "setPaymentDetails", "(Ljava/lang/Object;)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UnifiedOfferDetailsForCheckout {
    public static final int $stable = 8;
    private Object paymentDetails;
    private String unifiedOffersToken;

    public UnifiedOfferDetailsForCheckout(String str, Object obj) {
        this.unifiedOffersToken = str;
        this.paymentDetails = obj;
    }

    public static /* synthetic */ UnifiedOfferDetailsForCheckout copy$default(UnifiedOfferDetailsForCheckout unifiedOfferDetailsForCheckout, String str, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = unifiedOfferDetailsForCheckout.unifiedOffersToken;
        }
        if ((i10 & 2) != 0) {
            obj = unifiedOfferDetailsForCheckout.paymentDetails;
        }
        return unifiedOfferDetailsForCheckout.copy(str, obj);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUnifiedOffersToken() {
        return this.unifiedOffersToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getPaymentDetails() {
        return this.paymentDetails;
    }

    public final UnifiedOfferDetailsForCheckout copy(String unifiedOffersToken, Object paymentDetails) {
        return new UnifiedOfferDetailsForCheckout(unifiedOffersToken, paymentDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnifiedOfferDetailsForCheckout)) {
            return false;
        }
        UnifiedOfferDetailsForCheckout unifiedOfferDetailsForCheckout = (UnifiedOfferDetailsForCheckout) other;
        return Intrinsics.areEqual(this.unifiedOffersToken, unifiedOfferDetailsForCheckout.unifiedOffersToken) && Intrinsics.areEqual(this.paymentDetails, unifiedOfferDetailsForCheckout.paymentDetails);
    }

    public final Object getPaymentDetails() {
        return this.paymentDetails;
    }

    public final String getUnifiedOffersToken() {
        return this.unifiedOffersToken;
    }

    public int hashCode() {
        String str = this.unifiedOffersToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Object obj = this.paymentDetails;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final void setPaymentDetails(Object obj) {
        this.paymentDetails = obj;
    }

    public final void setUnifiedOffersToken(String str) {
        this.unifiedOffersToken = str;
    }

    public String toString() {
        return "UnifiedOfferDetailsForCheckout(unifiedOffersToken=" + this.unifiedOffersToken + ", paymentDetails=" + this.paymentDetails + ")";
    }
}
