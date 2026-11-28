package net.one97.paytm.nativesdk.orflow.promo.model;

import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\t¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/model/ValidatePromoResponse;", "", "<init>", "()V", "paytm_promocode", "", "getPaytm_promocode", "()Ljava/lang/String;", "setPaytm_promocode", "(Ljava/lang/String;)V", "promostatus", "getPromostatus", "setPromostatus", "promofailuretext", "getPromofailuretext", "setPromofailuretext", "payment_instruments", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "getPayment_instruments", "()Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "setPayment_instruments", "(Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;)V", SDKConstants.IS_BANK_OFFER, "", "()Z", "setBankOffer", "(Z)V", "responseString", "getResponseString", "setResponseString", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ValidatePromoResponse {
    public static final int $stable = 8;
    private boolean isBankOffer;
    private CJPayMethodResponse payment_instruments;
    private String paytm_promocode;
    private String promofailuretext;
    private String promostatus;
    private String responseString;

    public final CJPayMethodResponse getPayment_instruments() {
        return this.payment_instruments;
    }

    public final String getPaytm_promocode() {
        return this.paytm_promocode;
    }

    public final String getPromofailuretext() {
        return this.promofailuretext;
    }

    public final String getPromostatus() {
        return this.promostatus;
    }

    public final String getResponseString() {
        return this.responseString;
    }

    /* JADX INFO: renamed from: isBankOffer, reason: from getter */
    public final boolean getIsBankOffer() {
        return this.isBankOffer;
    }

    public final void setBankOffer(boolean z10) {
        this.isBankOffer = z10;
    }

    public final void setPayment_instruments(CJPayMethodResponse cJPayMethodResponse) {
        this.payment_instruments = cJPayMethodResponse;
    }

    public final void setPaytm_promocode(String str) {
        this.paytm_promocode = str;
    }

    public final void setPromofailuretext(String str) {
        this.promofailuretext = str;
    }

    public final void setPromostatus(String str) {
        this.promostatus = str;
    }

    public final void setResponseString(String str) {
        this.responseString = str;
    }
}
