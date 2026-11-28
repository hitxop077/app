package net.one97.paytm.nativesdk.orflow.promo.datasource;

import android.content.Context;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.NetworkHandler.VolleyRequestQueue;
import net.one97.paytm.nativesdk.Utils.NetworkUrlUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtils;
import net.one97.paytm.nativesdk.app.VerifyPromoResultListener;
import net.one97.paytm.nativesdk.interfaces.PromoSearchListener;
import net.one97.paytm.nativesdk.network.GenericApiContinuationHandlingCallback;
import net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack;
import net.one97.paytm.nativesdk.orflow.promo.model.OfferDetailModel;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoList;
import net.one97.paytm.nativesdk.paymethods.datasource.GenericApiCall;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000eH\u0016J\u001e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u0014\u0010\u0014\u001a\u00020\u00072\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/datasource/PromoSearchRepository;", "Lnet/one97/paytm/nativesdk/orflow/promo/datasource/PromoDataSource;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getAllPromos", "", "promoSearchRequest", "Lnet/one97/paytm/nativesdk/orflow/promo/model/Request;", "callback", "Lnet/one97/paytm/nativesdk/interfaces/PromoSearchListener;", "validatePromo", "validatePromoRequest", "Lnet/one97/paytm/nativesdk/app/VerifyPromoResultListener;", "getOfferDetail", "url", "", "Lnet/one97/paytm/nativesdk/orflow/promo/datasource/PromoDataSource$Callback;", "Lnet/one97/paytm/nativesdk/orflow/promo/model/OfferDetailModel;", "executeRequest", "request", "Lcom/android/volley/Request;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PromoSearchRepository implements PromoDataSource {
    private static PromoSearchRepository INSTANCE;
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\nR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/promo/datasource/PromoSearchRepository$Companion;", "", "<init>", "()V", "INSTANCE", "Lnet/one97/paytm/nativesdk/orflow/promo/datasource/PromoSearchRepository;", "getInstance", "context", "Landroid/content/Context;", "destroy", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void destroy() {
            PromoSearchRepository.INSTANCE = null;
        }

        public final PromoSearchRepository getInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (PromoSearchRepository.INSTANCE == null) {
                PromoSearchRepository.INSTANCE = new PromoSearchRepository(context, null);
            }
            PromoSearchRepository promoSearchRepository = PromoSearchRepository.INSTANCE;
            Intrinsics.checkNotNull(promoSearchRepository);
            return promoSearchRepository;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PromoSearchRepository(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    private final void executeRequest(Request<?> request) {
        if (NetworkUrlUtils.isNetworkAvailable(this.context)) {
            VolleyRequestQueue.getInstance(this.context).addToRequestQueue(request);
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.datasource.PromoDataSource
    public void getAllPromos(net.one97.paytm.nativesdk.orflow.promo.model.Request promoSearchRequest, final PromoSearchListener callback) {
        Intrinsics.checkNotNullParameter(promoSearchRequest, "promoSearchRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (NetworkUrlUtils.isNetworkAvailable(this.context)) {
            GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, promoSearchRequest.getUrl(), promoSearchRequest.getRequestBody(), new PromoList(null, 1, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.orflow.promo.datasource.PromoSearchRepository.getAllPromos.1
                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                    callback.onPromoSearchError(error);
                }

                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onResponse(IJRPaytmDataModel response) {
                    Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.orflow.promo.model.PromoList");
                    callback.onPromoSearchSuccess(new Gson().toJson((PromoList) response));
                }
            }, promoSearchRequest.getUrl()), promoSearchRequest.getHeaders(), false, 0, 2, SDKUtils.INSTANCE.getCjrMethodType(promoSearchRequest.getRequestType()), (HashMap) promoSearchRequest.getParams(), 96, null);
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.datasource.PromoDataSource
    public void getOfferDetail(String url, final PromoDataSource.Callback<OfferDetailModel> callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (NetworkUrlUtils.isNetworkAvailable(this.context)) {
            GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, url, null, new OfferDetailModel(null, null, null, 7, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.orflow.promo.datasource.PromoSearchRepository.getOfferDetail.1
                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                    callback.onErrorResponse(error);
                }

                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onResponse(IJRPaytmDataModel response) {
                    PromoDataSource.Callback<OfferDetailModel> callback2 = callback;
                    Intrinsics.checkNotNull(response, "null cannot be cast to non-null type net.one97.paytm.nativesdk.orflow.promo.model.OfferDetailModel");
                    callback2.onResponse((OfferDetailModel) response);
                }
            }, url), null, false, 0, 2, CJRCommonNetworkCall.MethodType.GET, null, 624, null);
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.promo.datasource.PromoDataSource
    public void validatePromo(net.one97.paytm.nativesdk.orflow.promo.model.Request validatePromoRequest, VerifyPromoResultListener callback) {
        Intrinsics.checkNotNullParameter(validatePromoRequest, "validatePromoRequest");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    private PromoSearchRepository(Context context) {
        this.context = context;
    }
}
