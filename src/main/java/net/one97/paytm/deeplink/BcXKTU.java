package net.one97.paytm.deeplink;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.paytm.notification.schedulers.jobs.NotificationWorker;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class BcXKTU {
    public static final BcXKTU eszJ2B0a = new BcXKTU();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();
        public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.deeplink.CPitRVD
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BcXKTU.MY3jR.eLbhX59K();
            }
        });
        public static final int eLbhX59K = 8;

        public static final List eLbhX59K() {
            return CollectionsKt.listOf("apiCall");
        }

        public final List aXYSYCVY() {
            return (List) aXYSYCVY.getValue();
        }
    }

    public final JmXmcSi aXYSYCVY(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        return Intrinsics.areEqual(mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter("func") : null, "apiCall") ? zDWsfFRp(context, deepLinkData) : new JmXmcSi.MY3jR("Invalid Input Function");
    }

    public final boolean eLbhX59K(String str) {
        return CollectionsKt.contains(MY3jR.eszJ2B0a.aXYSYCVY(), str);
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri == null) {
            return false;
        }
        mDeepLinkUri.getHost();
        mDeepLinkUri.getScheme();
        return Intrinsics.areEqual(mDeepLinkUri.getHost(), "pnExtra") && Intrinsics.areEqual(mDeepLinkUri.getScheme(), "paytmmp") && eLbhX59K(mDeepLinkUri.getQueryParameter("func"));
    }

    public final JmXmcSi zDWsfFRp(Context context, DeepLinkData deepLinkData) {
        Set<String> queryParameterNames;
        Bundle mBundle = deepLinkData.getMBundle();
        String string = mBundle != null ? mBundle.getString("httpRequest") : null;
        if (string == null) {
            return new JmXmcSi.MY3jR("Http Request Data is empty");
        }
        androidx.work.XbU7b.MY3jR mY3jR = new androidx.work.XbU7b.MY3jR();
        mY3jR.aXYSYCVY("arg_http_request", string);
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri != null && (queryParameterNames = mDeepLinkUri.getQueryParameterNames()) != null) {
            ArrayList<String> arrayList = new ArrayList();
            for (Object obj : queryParameterNames) {
                if (!Intrinsics.areEqual((String) obj, "apiCall")) {
                    arrayList.add(obj);
                }
            }
            for (String str : arrayList) {
                Intrinsics.checkNotNull(str);
                Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                mY3jR.aXYSYCVY(str, mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter(str) : null);
            }
        }
        com.paytm.taskpilot.JQAVH.eszJ2B0a.eszJ2B0a(context).osx7Pl0E(p376m7.MY3jR.NOTIFICATION_WORKER, p345l7.MY3jR.PARALLEL, new p437o7.MY3jR.C2138MY3jR(NotificationWorker.class).eszJ2B0a("NotificationWorker").rJCQt16(mY3jR.eszJ2B0a()).q1ORKN(androidx.work.MY3jR.EXPONENTIAL, 10000L, TimeUnit.MILLISECONDS).uYRSwDm(new androidx.work.N1vNRFSd.MY3jR().aXYSYCVY(androidx.work.LksRT6.CONNECTED).eszJ2B0a()).aXYSYCVY());
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }
}
