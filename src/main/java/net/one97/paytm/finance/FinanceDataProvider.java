package net.one97.paytm.finance;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import java.util.Iterator;
import net.one97.paytm.common.entity.RiskAnalysis.DeviceAccount;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.PGzD6265;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONArray;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p497q7.SFMiYa;
import p624ud.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class FinanceDataProvider {
    public static final String ORIGIN = "paytm";

    private static JSONArray getAllEmails(Context context) {
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = PGzD6265.uYRSwDm(context).iterator();
        while (it2.hasNext()) {
            jSONArray.put(((DeviceAccount) it2.next()).getValue());
        }
        return jSONArray;
    }

    private static String getDeviceId(Context context) {
        try {
            return LNd998w.rrOpSI(context);
        } catch (Exception unused) {
            return "";
        }
    }

    private static boolean hasCC(Context context) {
        if (context != null) {
            return CPitRVD.aXYSYCVY(context.getApplicationContext()).qLLw0g("isCreditCard", false, true);
        }
        return false;
    }

    public static void initFianceApp(final Context context) {
        RFQ3AA8.eszJ2B0a.eszJ2B0a("gold", new RFQ3AA8.AAnYcst() { // from class: net.one97.paytm.finance.MY3jR
            @Override // ud.RFQ3AA8.AAnYcst
            public final void eszJ2B0a(String str, RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
                FinanceDataProvider.eszJ2B0a(context, str, interfaceC2281RFQ3AA8);
            }
        });
    }

    private static boolean isPlayStoreInstall(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            String installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
            if (TextUtils.isEmpty(installerPackageName)) {
                return false;
            }
            return SFConstants.COM_ANDROID_VENDING.equalsIgnoreCase(installerPackageName);
        } catch (Exception unused) {
            return false;
        }
    }

    public static /* synthetic */ void eszJ2B0a(Context context, String str, RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
        if (interfaceC2281RFQ3AA8 == null) {
        }
        str.getClass();
        byte b10 = -1;
        switch (str.hashCode()) {
            case -1940613496:
                if (str.equals("networkType")) {
                    b10 = 0;
                }
                break;
            case -1459599807:
                if (str.equals(SFMiYa.KEY_SIGN_UP_LAST_NAME)) {
                    b10 = 1;
                }
                break;
            case -1357712437:
                if (str.equals("client")) {
                    b10 = 2;
                }
                break;
            case -1133543344:
                if (str.equals("deviceLocale")) {
                    b10 = 3;
                }
                break;
            case -1068855134:
                if (str.equals("mobile")) {
                    b10 = 4;
                }
                break;
            case -1008619738:
                if (str.equals("origin")) {
                    b10 = 5;
                }
                break;
            case -836030906:
                if (str.equals(fhlIYZ.YWNRzn)) {
                    b10 = 6;
                }
                break;
            case -662089212:
                if (str.equals("appVersionCode")) {
                    b10 = 7;
                }
                break;
            case -661774686:
                if (str.equals("appVersionName")) {
                    b10 = 8;
                }
                break;
            case -586608551:
                if (str.equals("Authorization")) {
                    b10 = 9;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b10 = 10;
                }
                break;
            case 96619420:
                if (str.equals("email")) {
                    b10 = 11;
                }
                break;
            case 124644323:
                if (str.equals(SFMiYa.HAS_CREDIT_CARD)) {
                    b10 = 12;
                }
                break;
            case 132835675:
                if (str.equals(SFMiYa.KEY_SIGN_UP_FIRST_NAME)) {
                    b10 = 13;
                }
                break;
            case 780851262:
                if (str.equals("deviceImei")) {
                    b10 = 14;
                }
                break;
            case 780988929:
                if (str.equals(PayUtility.DEVICE_NAME)) {
                    b10 = 15;
                }
                break;
            case 802258218:
                if (str.equals(SDKConstants.KEY_SSO_TOKEN)) {
                    b10 = 16;
                }
                break;
            case 899225419:
                if (str.equals("h5Version")) {
                    b10 = 17;
                }
                break;
            case 908408390:
                if (str.equals("clientId")) {
                    b10 = 18;
                }
                break;
            case 1109191185:
                if (str.equals("deviceId")) {
                    b10 = 19;
                }
                break;
            case 1170165752:
                if (str.equals("isPlaystoreInstall")) {
                    b10 = 20;
                }
                break;
            case 1812004436:
                if (str.equals("osVersion")) {
                    b10 = 21;
                }
                break;
            case 1843562588:
                if (str.equals("deviceAccounts")) {
                    b10 = 22;
                }
                break;
            case 1874684019:
                if (str.equals(PayUtility.PLATFORM)) {
                    b10 = 23;
                }
                break;
            case 1998308679:
                if (str.equals("deviceManufacturer")) {
                    b10 = 24;
                }
                break;
        }
        switch (b10) {
            case 0:
                interfaceC2281RFQ3AA8.onResult(LNd998w.z3luKc(context));
                break;
            case 1:
                interfaceC2281RFQ3AA8.onResult(Lx1jI.pwNLHN6(context));
                break;
            case 2:
                interfaceC2281RFQ3AA8.onResult("androidapp");
                break;
            case 3:
                interfaceC2281RFQ3AA8.onResult(Lx1jI.xAepMXB());
                break;
            case 4:
                interfaceC2281RFQ3AA8.onResult(LNd998w.fk0tr(context));
                break;
            case 5:
                interfaceC2281RFQ3AA8.onResult("paytm");
                break;
            case 6:
                interfaceC2281RFQ3AA8.onResult(LNd998w.gOqrBax(context));
                break;
            case 7:
                interfaceC2281RFQ3AA8.onResult(722046);
                break;
            case 8:
                interfaceC2281RFQ3AA8.onResult(Lx1jI.aNB31q(context));
                break;
            case 9:
                interfaceC2281RFQ3AA8.onResult(Lx1jI.m7KrVcu());
                break;
            case 10:
                interfaceC2281RFQ3AA8.onResult(Lx1jI.supclA(context));
                break;
            case 11:
                interfaceC2281RFQ3AA8.onResult(LNd998w.bsO5Vo(context));
                break;
            case 12:
                interfaceC2281RFQ3AA8.onResult(Boolean.valueOf(hasCC(context)));
                break;
            case 13:
                interfaceC2281RFQ3AA8.onResult(Lx1jI.ax4dV(context));
                break;
            case 14:
                interfaceC2281RFQ3AA8.onResult(getDeviceId(context));
                break;
            case 15:
                interfaceC2281RFQ3AA8.onResult(Build.MODEL);
                break;
            case 16:
                interfaceC2281RFQ3AA8.onResult(O0DWnU.oZ7qYn(context));
                break;
            case 17:
                interfaceC2281RFQ3AA8.onResult("2.1.40-MB-07");
                break;
            case 18:
                interfaceC2281RFQ3AA8.onResult(p480pl.MY3jR.zDWsfFRp());
                break;
            case 19:
                interfaceC2281RFQ3AA8.onResult(Settings.Secure.getString(context.getContentResolver(), "android_id"));
                break;
            case 20:
                interfaceC2281RFQ3AA8.onResult(Boolean.valueOf(isPlayStoreInstall(context)));
                break;
            case 21:
                interfaceC2281RFQ3AA8.onResult(Integer.valueOf(Lx1jI.wzitIAJ8()));
                break;
            case 22:
                interfaceC2281RFQ3AA8.onResult(getAllEmails(context).toString());
                break;
            case 23:
                interfaceC2281RFQ3AA8.onResult(SDKConstants.OS_TYPE);
                break;
            case 24:
                interfaceC2281RFQ3AA8.onResult(Build.MANUFACTURER);
                break;
            default:
                interfaceC2281RFQ3AA8.onResult("");
                break;
        }
    }
}
