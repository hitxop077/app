package net.one97.paytm.phoenix.provider;

import android.content.Context;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0013Jn\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0007H&J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00032\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0012H&¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixHttpProvider;", "", "performRequest", "", "url", "data", "headersMap", "", "method", "context", "Landroid/content/Context;", "response", "Lnet/one97/paytm/phoenix/provider/PhoenixHttpProvider$PhoenixHttpResponseListener;", "paramsMap", "logAdditionalNetworkData", "", "requestId", "additionalParams", "", "PhoenixHttpResponseListener", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixHttpProvider {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ String performRequest$default(PhoenixHttpProvider phoenixHttpProvider, String str, String str2, Map map, String str3, Context context, PhoenixHttpResponseListener phoenixHttpResponseListener, Map map2, int i10, Object obj) {
            if (obj == null) {
                return phoenixHttpProvider.performRequest(str, str2, map, str3, context, phoenixHttpResponseListener, (i10 & 64) != 0 ? null : map2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performRequest");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001JV\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u000722\u0010\t\u001a.\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0018\u00010\nj\u0016\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0018\u0001`\fH&¨\u0006\r"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixHttpProvider$PhoenixHttpResponseListener;", "", "onResponse", "", "statusCode", "", "statusMessage", "", "data", Item.CTA_URL_TYPE_MAP, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface PhoenixHttpResponseListener {
        void onResponse(int statusCode, String statusMessage, String data, HashMap<String, List<String>> map);
    }

    void logAdditionalNetworkData(String requestId, Map<String, String> additionalParams);

    String performRequest(String url, String data, Map<String, String> headersMap, String method, Context context, PhoenixHttpResponseListener response, Map<String, Object> paramsMap);
}
