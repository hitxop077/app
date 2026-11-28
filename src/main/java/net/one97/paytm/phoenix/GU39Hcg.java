package net.one97.paytm.phoenix;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.provider.AppData;
import net.one97.paytm.phoenix.provider.PhoenixLaunchAppDataObservable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();
    public static final Map aXYSYCVY = new LinkedHashMap();
    public static final int eLbhX59K = 8;

    public final PhoenixLaunchAppDataObservable aXYSYCVY(String appUniqueId) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Map map = aXYSYCVY;
        if (!map.containsKey(appUniqueId) || map.get(appUniqueId) == null) {
            PhoenixLaunchAppDataObservable phoenixLaunchAppDataObservable = new PhoenixLaunchAppDataObservable();
            map.put(appUniqueId, phoenixLaunchAppDataObservable);
            return phoenixLaunchAppDataObservable;
        }
        Object obj = map.get(appUniqueId);
        Intrinsics.checkNotNull(obj);
        return (PhoenixLaunchAppDataObservable) obj;
    }

    public final PhoenixLaunchAppDataObservable eLbhX59K(String appUniqueId) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        return (PhoenixLaunchAppDataObservable) aXYSYCVY.get(appUniqueId);
    }

    public final void eszJ2B0a(String appUniqueId) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Map map = aXYSYCVY;
        if (map.containsKey(appUniqueId)) {
            map.remove(appUniqueId);
        }
    }

    public final void zDWsfFRp(String appUniqueId, AppData data) {
        Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
        Intrinsics.checkNotNullParameter(data, "data");
        PhoenixLaunchAppDataObservable phoenixLaunchAppDataObservableELbhX59K = eLbhX59K(appUniqueId);
        if (phoenixLaunchAppDataObservableELbhX59K != null) {
            eszJ2B0a(appUniqueId);
            phoenixLaunchAppDataObservableELbhX59K.publishAppData(data);
        }
    }
}
