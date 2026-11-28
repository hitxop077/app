package net.one97.paytm.phoenix.provider;

import android.content.Context;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001JD\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052&\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001`\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bH&¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixBridgeInterceptorProvider;", "", "onBridgeCalled", "", "context", "Landroid/content/Context;", "params", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", p497q7.SFMiYa.EXTRAS, "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixBridgeInterceptorProvider {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void onBridgeCalled$default(PhoenixBridgeInterceptorProvider phoenixBridgeInterceptorProvider, Context context, HashMap map, String str, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onBridgeCalled");
            }
            if ((i10 & 4) != 0) {
                str = null;
            }
            phoenixBridgeInterceptorProvider.onBridgeCalled(context, map, str);
        }
    }

    void onBridgeCalled(Context context, HashMap<String, Object> params, String extras);
}
