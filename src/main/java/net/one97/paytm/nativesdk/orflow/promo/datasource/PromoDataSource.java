package net.one97.paytm.nativesdk.orflow.promo.datasource;

import com.android.volley.Response;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.app.VerifyPromoResultListener;
import net.one97.paytm.nativesdk.interfaces.PromoSearchListener;
import net.one97.paytm.nativesdk.orflow.promo.model.OfferDetailModel;
import net.one97.paytm.nativesdk.orflow.promo.model.Request;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0010J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\nH&J\u001e\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/datasource/PromoDataSource;", "", "getAllPromos", "", "promoSearchRequest", "Lnet/one97/paytm/nativesdk/orflow/promo/model/Request;", "callback", "Lnet/one97/paytm/nativesdk/interfaces/PromoSearchListener;", "validatePromo", "validatePromoRequest", "Lnet/one97/paytm/nativesdk/app/VerifyPromoResultListener;", "getOfferDetail", "url", "", "Lnet/one97/paytm/nativesdk/orflow/promo/datasource/PromoDataSource$Callback;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/OfferDetailModel;", "Callback", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PromoDataSource {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/datasource/PromoDataSource$Callback;", "T", "Lcom/android/volley/Response$Listener;", "Lcom/android/volley/Response$ErrorListener;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Callback<T> extends Response.Listener<T>, Response.ErrorListener {
    }

    void getAllPromos(Request promoSearchRequest, PromoSearchListener callback);

    void getOfferDetail(String url, Callback<OfferDetailModel> callback);

    void validatePromo(Request validatePromoRequest, VerifyPromoResultListener callback);
}
