package net.one97.paytm.phoenix.provider;

import android.content.Context;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixAddCustomViewProvider;", "", "getTitleView", "Lnet/one97/paytm/phoenix/provider/PhoenixViewResult;", "context", "Landroid/content/Context;", "podsTitleConfig", "Lorg/json/JSONObject;", "podsTitleViewClickEvent", "Lnet/one97/paytm/phoenix/provider/PhoenixViewEventListener;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixAddCustomViewProvider {
    PhoenixViewResult getTitleView(Context context, JSONObject podsTitleConfig, PhoenixViewEventListener podsTitleViewClickEvent);
}
