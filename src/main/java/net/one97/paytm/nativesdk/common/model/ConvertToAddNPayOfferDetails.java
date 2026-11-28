package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR&\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/ConvertToAddNPayOfferDetails;", "", "<init>", "()V", SDKConstants.KEY_OFFER_DETAILS, "", "Lnet/one97/paytm/nativesdk/common/model/PaymentOffer$Offer;", "getOfferDetails", "()Ljava/util/List;", "setOfferDetails", "(Ljava/util/List;)V", SDKConstants.PAY_METHODS, "Lnet/one97/paytm/nativesdk/common/model/PayMethod;", "getPayMethods", "setPayMethods", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConvertToAddNPayOfferDetails {
    public static final int $stable = 8;

    @SerializedName(SDKConstants.KEY_OFFER_DETAILS)
    @Expose
    private List<? extends PaymentOffer.Offer> offerDetails;

    @SerializedName(SDKConstants.PAY_METHODS)
    @Expose
    private List<PayMethod> payMethods;

    public final List<PaymentOffer.Offer> getOfferDetails() {
        return this.offerDetails;
    }

    public final List<PayMethod> getPayMethods() {
        return this.payMethods;
    }

    public final void setOfferDetails(List<? extends PaymentOffer.Offer> list) {
        this.offerDetails = list;
    }

    public final void setPayMethods(List<PayMethod> list) {
        this.payMethods = list;
    }
}
