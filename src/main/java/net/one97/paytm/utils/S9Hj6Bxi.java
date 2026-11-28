package net.one97.paytm.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.paytm.network.cronet.PaytmCronet;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.network.utils.NetworkModule;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import okhttp3.OkHttp;
import org.chromium.net.CronetEngine;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class S9Hj6Bxi {
    public static final S9Hj6Bxi eszJ2B0a = new S9Hj6Bxi();

    public final float aXYSYCVY(Context context) {
        double d10 = context.getResources().getDisplayMetrics().density;
        if (d10 > 1.5d) {
            return (float) Math.ceil(d10);
        }
        return (d10 > 1.5d || d10 <= 1.0d) ? 1.0f : 1.5f;
    }

    public final String eLbhX59K(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            String installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
            return (TextUtils.isEmpty(installerPackageName) || installerPackageName == null) ? SDKConstants.UNKNOWN : installerPackageName;
        } catch (Exception unused) {
        }
        return SDKConstants.UNKNOWN;
    }

    public final String eszJ2B0a() {
        return p480pl.MY3jR.uTIfLNK0() ? "Debug" : "Release";
    }

    public final String ivfTYNl(String str) throws UnsupportedEncodingException {
        String strEncode = URLEncoder.encode(StringsKt.replace$default(str, " ", "_", false, 4, (Object) null), "UTF-8");
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        return strEncode;
    }

    public final String zDWsfFRp(Context context) {
        String versionString;
        String strSubstringAfter$default;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            StringBuilder sb2 = new StringBuilder();
            SystemClock.elapsedRealtime();
            sb2.append("Paytm ");
            S9Hj6Bxi s9Hj6Bxi = eszJ2B0a;
            sb2.append(s9Hj6Bxi.eszJ2B0a() + "/");
            sb2.append(p497q7.Lx1jI.aNB31q(context) + "/");
            sb2.append("722046 (");
            sb2.append(p497q7.Lx1jI.fDw2PHn(context) + "; ");
            sb2.append("source=" + s9Hj6Bxi.eLbhX59K(context) + "; ");
            boolean zUYRSwDm = net.one97.paytm.integrity.Bv3FS.eszJ2B0a.uYRSwDm(context);
            String str = SDKConstants.FALSE;
            sb2.append("integrity=" + (!zUYRSwDm ? "true" : SDKConstants.FALSE));
            sb2.append("; ");
            if (p497q7.Lx1jI.ywA25jds(context)) {
                str = "true";
            }
            sb2.append("auth=" + str);
            sb2.append("; ");
            String strMyMyVU = p497q7.Lx1jI.myMyVU(context);
            if (strMyMyVU == null) {
                strMyMyVU = "";
            }
            sb2.append(strMyMyVU);
            sb2.append("; ");
            String networkStackUsed = NetworkModule.getNetworkStackUsed();
            Intrinsics.checkNotNullExpressionValue(networkStackUsed, "getNetworkStackUsed(...)");
            if (networkStackUsed.contentEquals(CJRNetworkConstants.KEY_CRONET_STACK)) {
                CronetEngine cronetEngine = PaytmCronet.INSTANCE.getCronetEngine();
                String strSubstringBefore$default = null;
                if (cronetEngine != null && (versionString = cronetEngine.getVersionString()) != null && (strSubstringAfter$default = StringsKt.substringAfter$default(versionString, "Cronet/", (String) null, 2, (Object) null)) != null) {
                    strSubstringBefore$default = StringsKt.substringBefore$default(strSubstringAfter$default, "@", (String) null, 2, (Object) null);
                }
                sb2.append("cronet " + strSubstringBefore$default + ") ");
            } else {
                sb2.append("okhttp " + OkHttp.VERSION + ") ");
            }
            sb2.append("Android/" + Build.VERSION.RELEASE + " ");
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
            sb2.append(s9Hj6Bxi.ivfTYNl(MANUFACTURER) + "/");
            String MODEL = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            sb2.append(s9Hj6Bxi.ivfTYNl(MODEL) + " (");
            sb2.append(Build.SUPPORTED_ABIS[0] + "; ");
            sb2.append("resolution=" + s9Hj6Bxi.aXYSYCVY(context) + "; ");
            sb2.append("cores=" + Runtime.getRuntime().availableProcessors() + ") ");
            return sb2.toString();
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return "Paytm " + eszJ2B0a() + "/ " + p497q7.Lx1jI.aNB31q(context) + " " + p497q7.Lx1jI.fDw2PHn(context) + " Android";
        }
    }
}
