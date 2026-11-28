package net.one97.paytm.phoenix.provider;

import android.content.Context;
import android.webkit.WebResourceResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\nJ\"\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH¦@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixGetLangInterceptRequestProvider;", "", "getTranslationsForServiceID", "Landroid/webkit/WebResourceResponse;", "serviceId", "", CJRConstants.KEY_KEYS, "", "context", "Landroid/content/Context;", "(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLanguagesForServiceID", "(Ljava/lang/String;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixGetLangInterceptRequestProvider {
    Object getLanguagesForServiceID(String str, Context context, Continuation<? super WebResourceResponse> continuation);

    Object getTranslationsForServiceID(String str, String[] strArr, Context context, Continuation<? super WebResourceResponse> continuation);
}
