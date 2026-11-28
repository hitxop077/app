package net.one97.paytm.phoenix.provider;

import android.content.Context;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixGenerateShortLinkProvider;", "", "generateShortLink", "", "context", "Landroid/content/Context;", "params", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "callback", "Lnet/one97/paytm/phoenix/provider/PhoenixGenerateShortLinkProviderCallback;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixGenerateShortLinkProvider {
    void generateShortLink(Context context, HashMap<String, String> params, PhoenixGenerateShortLinkProviderCallback callback);
}
