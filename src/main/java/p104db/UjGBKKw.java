package p104db;

import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class UjGBKKw {
    public static Context aXYSYCVY;
    public static UjGBKKw eszJ2B0a;

    public UjGBKKw(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void eszJ2B0a(final Rule rule, Activity currentActivity, Context mockContext) {
        Intrinsics.checkNotNullParameter(rule, "mt");
        Intrinsics.checkNotNullParameter(mockContext, "mockContext");
        Intrinsics.checkNotNullParameter(currentActivity, "currentActivity");
        try {
            Object systemService = mockContext.getSystemService("location");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
            final LocationManager locationManager = (LocationManager) systemService;
            if (RFQ3AA8.eszJ2B0a(mockContext, "android.permission.ACCESS_FINE_LOCATION") == 0 && RFQ3AA8.eszJ2B0a(mockContext, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                LogUtil.INSTANCE.getClass();
                try {
                    final long j10 = 100;
                    final float f10 = 500.0f;
                    currentActivity.runOnUiThread(new Runnable() { // from class: db.I1KGSb0S
                        @Override // java.lang.Runnable
                        public final void run() {
                            UjGBKKw.aXYSYCVY(this.njNibPNp, rule, locationManager, j10, f10);
                        }
                    });
                    return;
                } catch (Exception unused) {
                    LogUtil.INSTANCE.getClass();
                    return;
                }
            }
            LogUtil.INSTANCE.getClass();
            Intrinsics.checkNotNullParameter(rule, "rule");
            Intrinsics.checkNotNullParameter("You need to give Location Permission", "reason");
            Response response = new Response(Integer.valueOf(rule.getRuleid()), "ERROR", rule.getTitle(), "You need to give Location Permission");
            N5ObrQe n5ObrQe = N5ObrQe.jEgI;
            if (n5ObrQe != null) {
                n5ObrQe.qrcgs(response);
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "IsMockDetected", e10.toString(), null, 4, null);
        }
    }

    public static final void aXYSYCVY(UjGBKKw this$0, Rule mt2, LocationManager locationManager, long j10, float f10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(mt2, "$mt");
        Intrinsics.checkNotNullParameter(locationManager, jGfEYZZVjlBl.dGuVOTlSrm);
        this$0.getClass();
        QLaNltKD qLaNltKD = new QLaNltKD(mt2);
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{"gps", "network"});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (locationManager.getAllProviders().contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            String str = (String) arrayList.get(i10);
            try {
                locationManager.requestLocationUpdates(str, j10, f10, qLaNltKD);
            } catch (Exception e10) {
                LogUtil.INSTANCE.error("IsMockDetected", "Failed to request updates for " + str + ": " + e10, e10);
            }
            i10 = i11;
        }
    }
}
