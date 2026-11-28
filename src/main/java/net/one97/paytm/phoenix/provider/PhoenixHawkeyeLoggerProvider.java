package net.one97.paytm.phoenix.provider;

import java.util.HashMap;
import kotlin.Metadata;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032&\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u0007H&J2\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0006H&¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixHawkeyeLoggerProvider;", "", "pushLogsToHawkeye", "", Item.CTA_URL_TYPE_MAP, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "pushDomainToHawkeye", CJRConstants.KEY_DOMAIN, "appUniqueId", "appName", "eventName", "url", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixHawkeyeLoggerProvider {
    void pushDomainToHawkeye(String domain, String appUniqueId, String appName, String eventName, String url);

    void pushLogsToHawkeye(HashMap<String, String> map);
}
