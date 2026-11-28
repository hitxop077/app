package net.one97.paytm.phoenix.provider;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0012Jr\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2&\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\u0011H&¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/phoenix/provider/NetworkRequestProvider;", "", "networkRequest", "", Item.CTA_URL_TYPE_MAP, "", "context", "Landroid/content/Context;", "headersMap", "", "methodType", "requestBodyObject", "Lorg/json/JSONObject;", "response", "Lnet/one97/paytm/phoenix/provider/NetworkRequestProvider$NetworkRequestResponseListener;", "paramsMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "NetworkRequestResponseListener", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface NetworkRequestProvider {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&J\"\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¨\u0006\n"}, d2 = {"Lnet/one97/paytm/phoenix/provider/NetworkRequestProvider$NetworkRequestResponseListener;", "", "onResponse", "", "statusCode", "", "statusMessage", "", "data", "onErrorResponse", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface NetworkRequestResponseListener {
        void onErrorResponse(int statusCode, String statusMessage, String data);

        void onResponse(int statusCode, String statusMessage, String data);
    }

    void networkRequest(String map, Context context, Map<String, String> headersMap, String methodType, JSONObject requestBodyObject, NetworkRequestResponseListener response, HashMap<String, Object> paramsMap);
}
