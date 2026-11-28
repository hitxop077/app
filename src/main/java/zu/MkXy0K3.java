package zu;

import Z9.KeEzd6Yp;
import Z9.Ncz6mJ;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import klo.yui.bnm.NativeInteractor;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p021ai.protectt.app.security.R;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.DeviceDetails;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.JTokenRequest;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.RequestInfo;
import p021ai.protectt.app.security.common.helper.LogUtil;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import tf9n8a5.KPH7ZX6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MkXy0K3 {
    public static MkXy0K3 eLbhX59K;
    public final String aXYSYCVY;
    public final Context eszJ2B0a;

    public MkXy0K3(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.aXYSYCVY = string;
        context.getPackageName();
        Object systemService2 = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.view.WindowManager");
        Object systemService3 = context.getSystemService("activity");
        Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.app.ActivityManager");
        Object systemService4 = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService4, "null cannot be cast to non-null type android.net.ConnectivityManager");
        Intrinsics.checkNotNullExpressionValue(context.getString(R.string.density), "getString(...)");
    }

    public static JTokenRequest eLbhX59K() {
        JTokenRequest jTokenRequest = new JTokenRequest();
        ClientInfo clientInfo = N5ObrQe.tJtGp6b;
        Integer numValueOf = clientInfo != null ? Integer.valueOf(clientInfo.getChannelId()) : null;
        Intrinsics.checkNotNull(numValueOf);
        jTokenRequest.setUsername(String.valueOf(numValueOf.intValue()));
        ClientInfo clientInfo2 = N5ObrQe.tJtGp6b;
        String password = clientInfo2 != null ? clientInfo2.getPassword() : null;
        Intrinsics.checkNotNull(password);
        jTokenRequest.setPassword(password.toString());
        ClientInfo clientInfo3 = N5ObrQe.tJtGp6b;
        Integer numValueOf2 = clientInfo3 != null ? Integer.valueOf(clientInfo3.getChannelId()) : null;
        Intrinsics.checkNotNull(numValueOf2);
        MkXy0K3 mkXy0K3 = eLbhX59K;
        String str = mkXy0K3 != null ? mkXy0K3.aXYSYCVY : null;
        Intrinsics.checkNotNull(str);
        jTokenRequest.setClient_id(numValueOf2 + "#" + str);
        jTokenRequest.setClient_secret(vu.U080F.aXYSYCVY("", "client_secret").toString());
        return jTokenRequest;
    }

    public static String eszJ2B0a() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String upperCase = StringsKt.replace$default(string, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String strSubstring = ("REAL" + upperCase).substring(0, 30);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static RequestInfo zDWsfFRp() {
        RequestInfo requestInfo = new RequestInfo();
        requestInfo.pspId = "1";
        String strEszJ2B0a = eszJ2B0a();
        Intrinsics.checkNotNull(strEszJ2B0a);
        requestInfo.pspRefNo = strEszJ2B0a;
        return requestInfo;
    }

    public final String aXYSYCVY() {
        try {
            String strValueOf = String.valueOf(Build.VERSION.SDK_INT >= 30 ? this.eszJ2B0a.getPackageManager().getInstallSourceInfo(this.eszJ2B0a.getPackageName()).getInstallingPackageName() : this.eszJ2B0a.getPackageManager().getInstallerPackageName(this.eszJ2B0a.getPackageName()));
            boolean z10 = N5ObrQe.g7XfShe;
            boolean zJwHWK = Z9.ANa7XE.jwHWK();
            String strValueOf2 = String.valueOf(osx7Pl0E());
            String sourceDir = this.eszJ2B0a.getApplicationInfo().sourceDir;
            Intrinsics.checkNotNullExpressionValue(sourceDir, "sourceDir");
            File[] fileArrListFiles = new File(StringsKt.removeSuffix(sourceDir, (CharSequence) "base.apk")).listFiles();
            Boolean boolValueOf = null;
            if (fileArrListFiles != null) {
                boolean z11 = false;
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt.startsWith$default(name, "split", false, 2, (Object) null)) {
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (StringsKt.endsWith$default(name2, ".apk", false, 2, (Object) null)) {
                            z11 = true;
                            break;
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(z11);
            }
            return "IS:-" + strValueOf + "#Debug:-" + z10 + "#Architecture:-" + ((boolValueOf == null || !boolValueOf.booleanValue()) ? "apk" : "aab") + "#VDevice:-" + zJwHWK + "#BATime:-" + KeEzd6Yp.zPJpxWz + "#AppC:" + strValueOf2;
        } catch (Exception e10) {
            LogUtil logUtil = LogUtil.INSTANCE;
            e10.toString();
            logUtil.getClass();
            return "";
        }
    }

    public final DeviceDetails ivfTYNl() {
        DeviceDetails deviceDetails = new DeviceDetails(null, 1, null);
        try {
            deviceDetails.setGeoCode("19.0911 ,72.9208");
            deviceDetails.setDeviceType("MOB");
            String str = KPH7ZX6.aXYSYCVY;
            deviceDetails.setOs(str);
            deviceDetails.setOsVersion(str);
            deviceDetails.setOsCategory(PaymentBankConstants.EXTRA_ALL_SLFD);
            deviceDetails.setWifiMac("02:00:00:00:00:00");
            deviceDetails.setAppGenId("1");
            deviceDetails.setAppVersionCode(Integer.valueOf(Integer.parseInt(vu.U080F.aXYSYCVY(13, "app_protectt_appversioncode").toString())));
            deviceDetails.setBuildDateTime(new Date(1792566738235L).toString());
            Ncz6mJ ncz6mJ = Ncz6mJ.eszJ2B0a;
            deviceDetails.setConnectedNetWork(Ncz6mJ.f4bPf(this.eszJ2B0a));
            deviceDetails.setSdkVersionCode(String.valueOf(Integer.parseInt(vu.U080F.aXYSYCVY(13, "app_protectt_appversioncode").toString())));
            deviceDetails.setDeviceModel(KPH7ZX6.eszJ2B0a);
            deviceDetails.setDeviceId(this.aXYSYCVY);
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            PackageManager packageManager = NVYHbAY.yDLVZ().getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            String packageName = NVYHbAY.yDLVZ().getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
            ArrayList arrayListEszJ2B0a = T9.AAnYcst.eszJ2B0a(packageManager, packageName);
            Intrinsics.checkNotNull(arrayListEszJ2B0a);
            deviceDetails.setTrust((String) arrayListEszJ2B0a.get(0));
            deviceDetails.setCheckSum((String) tf9n8a5.CWlPQz9u.aXYSYCVY(new File(NVYHbAY.yDLVZ().getApplicationInfo().sourceDir), CollectionsKt.listOf("SHA-512")).get("SHA-512"));
            deviceDetails.setRootStatus("safe");
            deviceDetails.setStoredDeviceID(vu.U080F.aXYSYCVY("", "app_protectt_d_id").toString());
            deviceDetails.setDeviceSig(StringsKt.trim((CharSequence) NativeInteractor.INSTANCE.getKeVersion()).toString());
            return deviceDetails;
        } catch (Exception e10) {
            LogUtil.INSTANCE.error("DeviceDetailsSingleton", "Error: " + e10, e10);
            return deviceDetails;
        }
    }

    public final Long osx7Pl0E() {
        PackageInfo packageInfo;
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 33) {
                packageInfo = this.eszJ2B0a.getPackageManager().getPackageInfo(this.eszJ2B0a.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
                Intrinsics.checkNotNull(packageInfo);
            } else {
                packageInfo = this.eszJ2B0a.getPackageManager().getPackageInfo(this.eszJ2B0a.getPackageName(), 0);
                Intrinsics.checkNotNull(packageInfo);
            }
            return Long.valueOf(i10 >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode);
        } catch (PackageManager.NameNotFoundException e10) {
            LogUtil.error$default(LogUtil.INSTANCE, "DeviceDetailsSingleton", e10.toString(), null, 4, null);
            return null;
        }
    }
}
