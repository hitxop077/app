package net.one97.paytm.phoenix.provider;

import android.content.Context;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.utils.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\"\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\rj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixGenerateShortLinkProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixGenerateShortLinkProvider;", "<init>", "()V", "channelName", "", "getChannelName", "()Ljava/lang/String;", "generateShortLink", "", "context", "Landroid/content/Context;", "params", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "callback", "Lnet/one97/paytm/phoenix/provider/PhoenixGenerateShortLinkProviderCallback;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixGenerateShortLinkProviderImpl implements PhoenixGenerateShortLinkProvider {
    public static final int $stable = 0;
    private final String channelName = "whatsapp";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit generateShortLink$lambda$0(PhoenixGenerateShortLinkProviderCallback phoenixGenerateShortLinkProviderCallback, String url, int i10) {
        Intrinsics.checkNotNullParameter(url, "url");
        phoenixGenerateShortLinkProviderCallback.onResult(url);
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixGenerateShortLinkProvider
    public void generateShortLink(Context context, HashMap<String, String> params, final PhoenixGenerateShortLinkProviderCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (params.size() <= 0) {
            callback.onResult("");
            return;
        }
        try {
            String str = params.get("af_dp");
            if (!TextUtils.isEmpty(str)) {
                params.put("af_dp", URLDecoder.decode(str, "UTF-8"));
            }
        } catch (UnsupportedEncodingException e10) {
            e10.getMessage();
        }
        AliKj1I.eszJ2B0a.jAM6dcNA(context, this.channelName, params, new Function2() { // from class: net.one97.paytm.phoenix.provider.VVpVRy
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PhoenixGenerateShortLinkProviderImpl.generateShortLink$lambda$0(callback, (String) obj, ((Integer) obj2).intValue());
            }
        }, 0);
    }

    public final String getChannelName() {
        return this.channelName;
    }
}
