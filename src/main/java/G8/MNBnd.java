package G8;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.paytmbank.paymentsBank.n;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.PhoenixManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MNBnd {
    public static Bundle aXYSYCVY;
    public static final MNBnd eszJ2B0a = new MNBnd();
    public static final String eLbhX59K = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCknhsytDzXe9JYs2aJ7ggIHsB3\nfL/7xFPxWdvwaKb5wN81Y2WCgmyoSsEc/dRmY/mQ4evSthuY2yZ/D660Y8qi7TPi\nF/Hy565Xra1ZWWsjbJtlFF2TwhGRHSZDWyty4w2QoRzXP+28wve00rxmWjxiA54q\n8/Ygwa12hlpaOwq1PQIDAQAB";

    public final void aXYSYCVY(String verticalName, String appId, String url, Bundle bundle, String deepLinkData, boolean z10) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(new com.paytmbank.paymentsBank.LNd998w(verticalName));
        ArrayList arrayList = new ArrayList();
        Bundle bundle2 = aXYSYCVY;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        PhoenixManager.loadPage$default(appId, url, null, bundle, deepLinkData, z10, arrayList, arrayListArrayListOf, null, 256, null);
    }

    public final void eszJ2B0a(Context ctx, String verticalName, String appId, String url, Bundle bundle, String deepLinkData, boolean z10) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(new com.paytmbank.paymentsBank.LNd998w(verticalName));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.paytmbank.paymentsBank.VVpVRy());
        arrayList.add(new Wg91SLQ());
        arrayList.add(new HUwff());
        arrayList.add(new HTDmd());
        arrayList.add(new com.paytmbank.paymentsBank.N1vNRFSd());
        arrayList.add(new com.paytmbank.paymentsBank.MY3jR());
        arrayList.add(new com.paytmbank.paymentsBank.AAnYcst());
        arrayList.add(new IDClkQ0());
        arrayList.add(new n());
        Bundle bundle2 = aXYSYCVY;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        bundle.putString("vertical_name", "PB_CASA");
        PhoenixManager.loadPage(appId, url, null, bundle, deepLinkData, z10, arrayList, arrayListArrayListOf, ctx instanceof Activity ? (Activity) ctx : null);
    }
}
