package S8;

import android.os.Bundle;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.PhoenixManager;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O0DWnU {
    public static final O0DWnU eszJ2B0a = new O0DWnU();
    public static final String aXYSYCVY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCknhsytDzXe9JYs2aJ7ggIHsB3\nfL/7xFPxWdvwaKb5wN81Y2WCgmyoSsEc/dRmY/mQ4evSthuY2yZ/D660Y8qi7TPi\nF/Hy565Xra1ZWWsjbJtlFF2TwhGRHSZDWyty4w2QoRzXP+28wve00rxmWjxiA54q\n8/Ygwa12hlpaOwq1PQIDAQAB";

    public final void eszJ2B0a(String verticalName, String appId, String url, Bundle bundle, String deepLinkData, boolean z10) throws JSONException {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(new GMtmhHQ(verticalName));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new EY5bX());
        PhoenixManager.loadPage$default(appId, url, null, bundle, deepLinkData, z10, arrayList, arrayListArrayListOf, null, 256, null);
    }
}
