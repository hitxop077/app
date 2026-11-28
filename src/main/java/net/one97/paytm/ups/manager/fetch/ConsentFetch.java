package net.one97.paytm.ups.manager.fetch;

import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.ups.listener.ConsentFetchListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lnet/one97/paytm/ups/manager/fetch/ConsentFetch;", "", "fetch", "", "consentKeys", "", "", "listener", "Lnet/one97/paytm/ups/listener/ConsentFetchListener;", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ConsentFetch {
    void fetch(List<String> consentKeys, ConsentFetchListener listener);
}
