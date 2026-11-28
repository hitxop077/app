package p104db;

import Z9.Ncz6mJ;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Rule;
import tf9n8a5.O4Wup9pT;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class QLaNltKD implements LocationListener {
    public final /* synthetic */ Rule eszJ2B0a;

    public QLaNltKD(Rule rule) {
        this.eszJ2B0a = rule;
    }

    public static boolean aXYSYCVY(Context context, String str) {
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            try {
                Intrinsics.checkNotNull(str);
                PackageInfo packageInfo = packageManager.getPackageInfo(str, 4096);
                Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
                String[] strArr = packageInfo.requestedPermissions;
                if (strArr == null) {
                    return false;
                }
                Iterator it2 = ArrayIteratorKt.iterator(strArr);
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual((String) it2.next(), "android.permission.ACCESS_MOCK_LOCATION")) {
                        return true;
                    }
                }
                return false;
            } catch (PackageManager.NameNotFoundException unused) {
                LogUtil.INSTANCE.getClass();
                return false;
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "IsMockDetected", e10.toString(), null, 4, null);
            return false;
        }
        LogUtil.error$default(LogUtil.INSTANCE, "IsMockDetected", e10.toString(), null, 4, null);
        return false;
    }

    public static ArrayList eszJ2B0a(Context context) {
        ArrayList arrayList = new ArrayList();
        try {
            O4Wup9pT o4Wup9pT = O4Wup9pT.eszJ2B0a;
            Intrinsics.checkNotNullParameter(context, "context");
            List listOsx7Pl0E = o4Wup9pT.osx7Pl0E(context);
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listOsx7Pl0E.iterator();
            while (it2.hasNext()) {
                ApplicationInfo applicationInfo = ((PackageInfo) it2.next()).applicationInfo;
                if (applicationInfo != null) {
                    arrayList2.add(applicationInfo);
                }
            }
            int size = arrayList2.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList2.get(i10);
                i10++;
                ApplicationInfo applicationInfo2 = (ApplicationInfo) obj;
                if ((applicationInfo2.flags & 1) == 0 && aXYSYCVY(context, applicationInfo2.packageName)) {
                    String packageName = applicationInfo2.packageName;
                    Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
                    String strZDWsfFRp = O4Wup9pT.zDWsfFRp(context, packageName, null, null);
                    if (strZDWsfFRp != null) {
                        packageName = strZDWsfFRp;
                    }
                    arrayList.add(packageName);
                }
            }
        } catch (Exception e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "IsMockDetected", e10.toString(), null, 4, null);
        }
        return arrayList;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location currentLocation) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(currentLocation, "currentLocation");
        try {
            LogUtil logUtil = LogUtil.INSTANCE;
            currentLocation.getLatitude();
            currentLocation.getLongitude();
            logUtil.getClass();
            try {
                try {
                    Object objInvoke = currentLocation.getClass().getDeclaredMethod(Build.VERSION.SDK_INT <= 30 ? "isFromMockProvider" : "isMock", null).invoke(currentLocation, null);
                    Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                } catch (Exception e10) {
                    LogUtil.error$default(LogUtil.INSTANCE, "IsMockDetected", e10.toString(), null, 4, null);
                    zBooleanValue = false;
                }
            } catch (Exception e11) {
                LogUtil.error$default(LogUtil.INSTANCE, "IsMockDetected", "Catch statement --" + e11, null, 4, null);
            }
            LogUtil.INSTANCE.getClass();
            if (!zBooleanValue) {
                Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
                Ncz6mJ.oyaOvpOs(this.eszJ2B0a.getRuleid(), this.eszJ2B0a);
                return;
            }
            Ncz6mJ ncz6mJ2 = Ncz6mJ.eszJ2B0a;
            Rule rule = this.eszJ2B0a;
            Context context = UjGBKKw.aXYSYCVY;
            Intrinsics.checkNotNull(context);
            Ncz6mJ.xAepMXB(rule, eszJ2B0a(context).toString());
        } catch (Exception e12) {
            LogUtil.error$default(LogUtil.INSTANCE, "IsMockDetected", e12.toString(), null, 4, null);
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i10, Bundle bundle) {
    }
}
