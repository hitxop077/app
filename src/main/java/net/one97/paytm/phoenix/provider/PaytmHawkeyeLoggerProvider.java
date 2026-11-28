package net.one97.paytm.phoenix.provider;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.paytm.utils.FtzTzIH2;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016J0\u0010\f\u001a\u00020\u00052&\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000ej\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\u000fH\u0016¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PaytmHawkeyeLoggerProvider;", "Lnet/one97/paytm/phoenix/provider/PhoenixHawkeyeLoggerProvider;", "<init>", "()V", "pushDomainToHawkeye", "", CJRConstants.KEY_DOMAIN, "", "appUniqueId", "appName", "eventName", "url", "pushLogsToHawkeye", Item.CTA_URL_TYPE_MAP, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmHawkeyeLoggerProvider implements PhoenixHawkeyeLoggerProvider {
    public static final int $stable = 0;

    @Override // net.one97.paytm.phoenix.provider.PhoenixHawkeyeLoggerProvider
    public void pushLogsToHawkeye(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        FtzTzIH2.aXYSYCVY(map, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixHawkeyeLoggerProvider
    public void pushDomainToHawkeye(String domain, String appUniqueId, String appName, String eventName, String url) throws InterruptedException {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(eventName, YiyAhAFssd.Zkhm);
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.xAepMXB(PI2oT3rO.RFQ3AA8.LocalError.stringValue);
        n1vNRFSd.vBYu1("H5");
        n1vNRFSd.bYzRfh(appUniqueId);
        n1vNRFSd.hykDcAq(domain);
        n1vNRFSd.tV9jQB5(eventName);
        n1vNRFSd.pIeOLUO0(appName);
        n1vNRFSd.ksKCnVS(PI2oT3rO.XbU7b.USER_FACING.toString());
        n1vNRFSd.pfHToxF(url);
        Thread.sleep(2000L);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.ApiLog.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }
}
