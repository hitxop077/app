package net.one97.paytm.phoenix.provider;

import android.content.Context;
import java.util.HashMap;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJG\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2&\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\f2\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0014\u001a\u00020\u00132&\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bj\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\fH&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0004H&¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixComsContactProvider;", "", "LNi/MY3jR;", "activityRequestResultHandler", "", "type", "", "chooseContact", "(LNi/MY3jR;Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "dataMap", "Lnet/one97/paytm/phoenix/provider/PhoenixContactBridgeCallback;", "phoenixContactBridgeCallback", "", "fetchContactsLazily", "(Landroid/content/Context;Ljava/util/HashMap;Lnet/one97/paytm/phoenix/provider/PhoenixContactBridgeCallback;)V", "Lorg/json/JSONObject;", "fetchContactDetails", "(Ljava/util/HashMap;)Lorg/json/JSONObject;", "fetchComsStatus", "()Lorg/json/JSONObject;", "appUniqueId", "isWhiteListedForAccess", "(Ljava/lang/String;)Z", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixComsContactProvider {
    boolean chooseContact(Ni.MY3jR activityRequestResultHandler, String type);

    JSONObject fetchComsStatus();

    JSONObject fetchContactDetails(HashMap<String, Object> dataMap);

    void fetchContactsLazily(Context context, HashMap<String, Object> dataMap, PhoenixContactBridgeCallback phoenixContactBridgeCallback);

    boolean isWhiteListedForAccess(String appUniqueId);
}
