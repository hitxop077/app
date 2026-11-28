package p261ig;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.OauthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AAnYcst {
    public static final CJRCommonNetworkCallBuilder aXYSYCVY(String str) {
        CJRCommonNetworkCallBuilder retryCount = new CJRCommonNetworkCallBuilder().setContext(OauthModule.uTIfLNK0().getApplicationContext()).setScreenName(str).setVerticalId(CJRCommonNetworkCall.VerticalId.AUTH).setDefaultParamsNeeded(false).setShouldAddSiteIdInUrl(false).setRetryCount(0);
        Intrinsics.checkNotNullExpressionValue(retryCount, "setRetryCount(...)");
        return retryCount;
    }
}
