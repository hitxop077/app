package p561sc;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import net.one97.paytm.coins.activity.PaytmCoinLandingActivity;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.vipcashback.helper.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static void eszJ2B0a(Context context, DeepLinkData deepLinkData) {
        if (deepLinkData.getPushBundle() == null && deepLinkData.getMDeepLinkUri() == null) {
            return;
        }
        if ("paytmcoins".equals(deepLinkData.getUrlType())) {
            context.startActivity(new Intent(context, (Class<?>) PaytmCoinLandingActivity.class));
            return;
        }
        if ("redeemcoins".equalsIgnoreCase(deepLinkData.getUrlType())) {
            String queryParameter = deepLinkData.getMDeepLinkUri() != null ? deepLinkData.getMDeepLinkUri().getQueryParameter("flowType") : deepLinkData.getPushBundle().getString("flowType");
            if (!"net.one97.paytm".equals(N1vNRFSd.eLbhX59K().getApplicationId())) {
                N1vNRFSd.eLbhX59K().checkDeepLinking(context, "paytmba://business-app/billPayments?url=https://webappsstatic.paytm.com/h5dealsvue/v1/index.html#/?client=p4b");
            } else if (TextUtils.isEmpty(queryParameter)) {
                N1vNRFSd.eLbhX59K().checkDeepLinking(context, "paytmmp://mini-app?aId=c16ff022b4bd1378ca02214ec26e41250ed5b542&data=eyJwYXJhbXMiOiI/IiwicGF0aCI6Ii9oNWRlYWxzdnVlL3YxL2luZGV4Lmh0bWwiLCJzcGFyYW1zIjp7InB1bGxSZWZyZXNoIjpmYWxzZSwiY2FuUHVsbERvd24iOmZhbHNlLCJzaG93VGl0bGVCYXIiOmZhbHNlfX0=");
            } else {
                N1vNRFSd.eLbhX59K().checkDeepLinking(context, "paytmmp://mini-app?aId=c16ff022b4bd1378ca02214ec26e41250ed5b542&data=eyJwYXJhbXMiOiI/aXNwNGI9dHJ1ZSIsInBhdGgiOiIvaDVkZWFsc3Z1ZS92MS9pbmRleC5odG1sIy8iLCJzcGFyYW1zIjp7InB1bGxSZWZyZXNoIjpmYWxzZSwiY2FuUHVsbERvd24iOmZhbHNlLCJzaG93VGl0bGVCYXIiOmZhbHNlfX0=");
            }
        }
    }
}
