package com.paytmbank.paymentsBank;

import G8.FOuNY;
import G8.LzHtV;
import G8.MNBnd;
import G8.NUIvmoc;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.RiskAnalysis.DeviceAccount;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SFMiYa.MY3jR {
        public final /* synthetic */ Context eszJ2B0a;

        public MY3jR(Context context) {
            this.eszJ2B0a = context;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.paytmbank.paymentsBank.SFMiYa.MY3jR
        public void eszJ2B0a(String key, SFMiYa.AAnYcst aAnYcst) {
            Intrinsics.checkNotNullParameter(key, "key");
            if (aAnYcst == null) {
                return;
            }
            switch (key.hashCode()) {
                case -1940613496:
                    if (key.equals("networkType")) {
                        aAnYcst.onResult(p497q7.Lx1jI.nCkWf(this.eszJ2B0a));
                        return;
                    }
                    break;
                case -1459599807:
                    if (key.equals(p497q7.SFMiYa.KEY_SIGN_UP_LAST_NAME)) {
                        aAnYcst.onResult(p497q7.Lx1jI.pwNLHN6(this.eszJ2B0a));
                        return;
                    }
                    break;
                case -1133543344:
                    if (key.equals("deviceLocale")) {
                        aAnYcst.onResult(p497q7.Lx1jI.xAepMXB());
                        return;
                    }
                    break;
                case -1068855134:
                    if (key.equals("mobile")) {
                        aAnYcst.onResult(p497q7.Lx1jI.jQ1un5PA(this.eszJ2B0a));
                        return;
                    }
                    break;
                case -836030906:
                    if (key.equals("userId")) {
                        aAnYcst.onResult(p497q7.Lx1jI.mdZSo(this.eszJ2B0a));
                        return;
                    }
                    break;
                case -662089212:
                    if (key.equals("appVersionCode")) {
                        aAnYcst.onResult(1);
                        return;
                    }
                    break;
                case -661774686:
                    if (key.equals("appVersionName")) {
                        aAnYcst.onResult(p497q7.Lx1jI.aNB31q(this.eszJ2B0a));
                        return;
                    }
                    break;
                case 96619420:
                    if (key.equals("email")) {
                        aAnYcst.onResult(p497q7.Lx1jI.ajI4U(this.eszJ2B0a));
                        return;
                    }
                    break;
                case 124644323:
                    if (key.equals(p497q7.SFMiYa.HAS_CREDIT_CARD)) {
                        aAnYcst.onResult(Boolean.valueOf(RFQ3AA8.eszJ2B0a.osx7Pl0E(this.eszJ2B0a)));
                        return;
                    }
                    break;
                case 132835675:
                    if (key.equals(p497q7.SFMiYa.KEY_SIGN_UP_FIRST_NAME)) {
                        aAnYcst.onResult(p497q7.Lx1jI.ax4dV(this.eszJ2B0a));
                        return;
                    }
                    break;
                case 780851262:
                    if (key.equals("deviceImei")) {
                        aAnYcst.onResult(RFQ3AA8.eszJ2B0a.zDWsfFRp(this.eszJ2B0a));
                        return;
                    }
                    break;
                case 780988929:
                    if (key.equals(PayUtility.DEVICE_NAME)) {
                        aAnYcst.onResult(Build.MODEL);
                        return;
                    }
                    break;
                case 802258218:
                    if (key.equals(SDKConstants.KEY_SSO_TOKEN)) {
                        aAnYcst.onResult(p497q7.VVpVRy.zDWsfFRp(this.eszJ2B0a));
                        return;
                    }
                    break;
                case 1109191185:
                    if (key.equals("deviceId")) {
                        aAnYcst.onResult(p497q7.LNd998w.rrOpSI(this.eszJ2B0a.getApplicationContext()));
                        return;
                    }
                    break;
                case 1170165752:
                    if (key.equals("isPlaystoreInstall")) {
                        aAnYcst.onResult(Boolean.valueOf(RFQ3AA8.eszJ2B0a.zPJpxWz(this.eszJ2B0a)));
                        return;
                    }
                    break;
                case 1812004436:
                    if (key.equals("osVersion")) {
                        aAnYcst.onResult(Integer.valueOf(p497q7.Lx1jI.wzitIAJ8()));
                        return;
                    }
                    break;
                case 1843562588:
                    if (key.equals("deviceAccounts")) {
                        aAnYcst.onResult(RFQ3AA8.eszJ2B0a.eszJ2B0a(this.eszJ2B0a).toString());
                        return;
                    }
                    break;
                case 1874684019:
                    if (key.equals(PayUtility.PLATFORM)) {
                        aAnYcst.onResult(SDKConstants.OS_TYPE);
                        return;
                    }
                    break;
                case 1998308679:
                    if (key.equals("deviceManufacturer")) {
                        aAnYcst.onResult(Build.MANUFACTURER);
                        return;
                    }
                    break;
            }
            aAnYcst.onResult("");
        }
    }

    public final void eLbhX59K(Context context, String str) {
        String str2;
        String path;
        Intrinsics.checkNotNullParameter(context, "context");
        String strELbhX59K = FOuNY.eLbhX59K();
        String str3 = "";
        if (str != null) {
            Uri uri = Uri.parse(str);
            if (TextUtils.isEmpty(str) || (path = uri.getPath()) == null) {
                path = "";
            }
            if (!TextUtils.isEmpty(uri.getQuery())) {
                str3 = "?" + uri.getQuery();
            }
            String str4 = str3;
            str3 = path;
            str2 = str4;
        } else {
            str2 = "";
        }
        oZ7qYn(context);
        Bundle bundle = new Bundle();
        bundle.putBoolean("showTitleBar", false);
        bundle.putBoolean("titleVerticalDivider", false);
        bundle.putString("paytmChangeBackButtonColor", "#000000");
        bundle.putBoolean("showProgress", false);
        MNBnd.eszJ2B0a.eszJ2B0a(context, PaymentBankConstants.FEATURE_DBT, "5308954f07fdf70d67658a02673b1c4a55f0a667", strELbhX59K + ((Object) str3) + str2, bundle, "", false);
    }

    public final JSONArray eszJ2B0a(Context context) {
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = NUIvmoc.rtsRj.vZVj6pRS(context).iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            jSONArray.put(((DeviceAccount) next).getValue());
        }
        return jSONArray;
    }

    public final void oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SFMiYa.eszJ2B0a.aXYSYCVY(PaymentBankConstants.FEATURE_DBT, new MY3jR(context));
    }

    public final boolean osx7Pl0E(Context context) {
        if (context != null) {
            return LzHtV.eszJ2B0a.ivfTYNl(context, "isCreditCard", false, true);
        }
        return false;
    }

    public final String zDWsfFRp(Context context) {
        try {
            String strRrOpSI = p497q7.LNd998w.rrOpSI(context.getApplicationContext());
            Intrinsics.checkNotNullExpressionValue(strRrOpSI, "getUniqueDeviceId(...)");
            return strRrOpSI;
        } catch (Exception unused) {
            return "";
        }
    }

    public final boolean zPJpxWz(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            String installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
            if (TextUtils.isEmpty(installerPackageName)) {
                return false;
            }
            return StringsKt.equals(SFConstants.COM_ANDROID_VENDING, installerPackageName, true);
        } catch (Exception unused) {
            return false;
        }
    }
}
