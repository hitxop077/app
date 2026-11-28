package net.one97.paytm.upi;

import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.text.TextUtils;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import net.one97.paytm.utils.CPitRVD;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: net.one97.paytm.upi.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C2041MY3jR implements InstallReferrerStateListener {
        public final /* synthetic */ InstallReferrerClient aXYSYCVY;
        public final /* synthetic */ Context eszJ2B0a;

        public C2041MY3jR(Context context, InstallReferrerClient installReferrerClient) {
            this.eszJ2B0a = context;
            this.aXYSYCVY = installReferrerClient;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
            this.aXYSYCVY.startConnection(this);
        }

        /* JADX WARN: Code duplicated, block: B:63:0x00f7 A[PHI: r17
  0x00f7: PHI (r17v7 java.lang.String) = 
  (r17v1 java.lang.String)
  (r17v2 java.lang.String)
  (r17v3 java.lang.String)
  (r17v4 java.lang.String)
  (r17v5 java.lang.String)
  (r17v8 java.lang.String)
 binds: [B:61:0x00f3, B:58:0x00e6, B:55:0x00d9, B:52:0x00ce, B:49:0x00c1, B:46:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int i10) {
            String str;
            String str2;
            byte b10;
            String str3 = "UTF-8";
            if (i10 == 0) {
                MY3jR.rjljd6i(this.eszJ2B0a);
                try {
                    if (!this.aXYSYCVY.isReady()) {
                        return;
                    }
                    ReferrerDetails installReferrer = this.aXYSYCVY.getInstallReferrer();
                    String installReferrer2 = installReferrer != null ? installReferrer.getInstallReferrer() : "";
                    if (TextUtils.isEmpty(installReferrer2)) {
                        return;
                    }
                    try {
                        String strDecode = URLDecoder.decode(installReferrer2, "UTF-8");
                        if (!TextUtils.isEmpty(strDecode) && strDecode.startsWith("paytmmp") && strDecode.contains(p497q7.SFMiYa.URL_TYPE_UPI_LANDING)) {
                            MY3jR.zPJpxWz(strDecode, this.eszJ2B0a);
                            return;
                        }
                        String[] strArrSplit = strDecode.split("&");
                        HashMap map = new HashMap();
                        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(this.eszJ2B0a.getApplicationContext());
                        int length = strArrSplit.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 < length) {
                                String[] strArrSplit2 = strArrSplit[i11].split(p497q7.SFMiYa.EQUAL_TO);
                                str = installReferrer2;
                                try {
                                    if (strArrSplit2[0].equalsIgnoreCase("deeplink")) {
                                        String strDecode2 = URLDecoder.decode(strArrSplit2[1], str3);
                                        if (!TextUtils.isEmpty(strDecode2) && strDecode2.contains(p497q7.SFMiYa.URL_TYPE_UPI_LANDING)) {
                                            MY3jR.zPJpxWz(strDecode, this.eszJ2B0a);
                                        }
                                    } else {
                                        String str4 = strArrSplit2[0];
                                        switch (str4.hashCode()) {
                                            case -1539894552:
                                                str2 = str3;
                                                if (!str4.equals("utm_content")) {
                                                    b10 = -1;
                                                } else {
                                                    b10 = 3;
                                                }
                                                break;
                                            case -64687999:
                                                str2 = str3;
                                                if (!str4.equals("utm_campaign")) {
                                                    b10 = -1;
                                                } else {
                                                    b10 = 2;
                                                }
                                                break;
                                            case 98179115:
                                                str2 = str3;
                                                if (!str4.equals(p497q7.SFMiYa.GCLID)) {
                                                    b10 = -1;
                                                } else {
                                                    b10 = 4;
                                                }
                                                break;
                                            case 1889642278:
                                                str2 = str3;
                                                if (!str4.equals("utm_medium")) {
                                                    b10 = -1;
                                                } else {
                                                    b10 = 0;
                                                }
                                                break;
                                            case 2071166924:
                                                str2 = str3;
                                                if (!str4.equals("utm_source")) {
                                                    b10 = -1;
                                                } else {
                                                    b10 = 1;
                                                }
                                                break;
                                            default:
                                                str2 = str3;
                                                b10 = -1;
                                                break;
                                        }
                                        if (b10 == 0) {
                                            map.put(p497q7.SFMiYa.ACQUISITION_MEDIUM, strArrSplit2[1]);
                                            aAnYcstEszJ2B0a.wtGiK9b(p497q7.SFMiYa.ACQUISITION_MEDIUM, strArrSplit2[1], false);
                                            map.toString();
                                        } else if (b10 == 1) {
                                            map.put(p497q7.SFMiYa.ACQUISITION_SOURCE, strArrSplit2[1]);
                                            aAnYcstEszJ2B0a.wtGiK9b(p497q7.SFMiYa.ACQUISITION_SOURCE, strArrSplit2[1], false);
                                            map.toString();
                                        } else if (b10 == 2) {
                                            map.put(p497q7.SFMiYa.ACQUISITION_CAMPAIGN, strArrSplit2[1]);
                                            aAnYcstEszJ2B0a.wtGiK9b(p497q7.SFMiYa.ACQUISITION_CAMPAIGN, strArrSplit2[1], false);
                                            map.toString();
                                        } else if (b10 == 3) {
                                            map.put(p497q7.SFMiYa.ACQUISITION_CONTENT, strArrSplit2[1]);
                                            aAnYcstEszJ2B0a.wtGiK9b(p497q7.SFMiYa.ACQUISITION_CONTENT, strArrSplit2[1], false);
                                            map.toString();
                                        } else if (b10 == 4) {
                                            map.put(p497q7.SFMiYa.GCLID, strArrSplit2[1]);
                                            aAnYcstEszJ2B0a.wtGiK9b(p497q7.SFMiYa.GCLID, strArrSplit2[1], false);
                                            map.toString();
                                        }
                                        i11++;
                                        installReferrer2 = str;
                                        str3 = str2;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    e.getMessage();
                                }
                            } else {
                                str = installReferrer2;
                            }
                        }
                        MY3jR.qLLw0g(str);
                    } catch (Exception e11) {
                        e = e11;
                        str = installReferrer2;
                    }
                } catch (RemoteException e12) {
                    e12.getMessage();
                }
            }
            MY3jR.q1ORKN(this.eszJ2B0a);
            MY3jR.uTIfLNK0(this.aXYSYCVY);
        }
    }

    public static void dUI84(Context context) {
        if (oZ7qYn(context)) {
            return;
        }
        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(context).build();
        try {
            installReferrerClientBuild.startConnection(new C2041MY3jR(context, installReferrerClientBuild));
        } catch (RuntimeException e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
    }

    public static boolean oZ7qYn(Context context) {
        return CPitRVD.eszJ2B0a(context.getApplicationContext()).qLLw0g("is_referral_client_used", false, false);
    }

    public static String osx7Pl0E(String str) {
        if (str.equals("")) {
            return null;
        }
        return str;
    }

    public static void q1ORKN(Context context) {
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(context);
        String strBsO5Vo = aAnYcstEszJ2B0a.bsO5Vo(p497q7.SFMiYa.ACQUISITION_SOURCE, "", false);
        String strBsO5Vo2 = aAnYcstEszJ2B0a.bsO5Vo(p497q7.SFMiYa.ACQUISITION_MEDIUM, "", false);
        String strBsO5Vo3 = aAnYcstEszJ2B0a.bsO5Vo(p497q7.SFMiYa.ACQUISITION_CAMPAIGN, "", false);
        String strBsO5Vo4 = aAnYcstEszJ2B0a.bsO5Vo(p497q7.SFMiYa.ACQUISITION_CONTENT, "", false);
        String strBsO5Vo5 = aAnYcstEszJ2B0a.bsO5Vo(p497q7.SFMiYa.GCLID, "", false);
        HashMap map = new HashMap();
        map.put(p497q7.SFMiYa.ACQUISITION_SOURCE, osx7Pl0E(strBsO5Vo));
        map.put(p497q7.SFMiYa.ACQUISITION_MEDIUM, osx7Pl0E(strBsO5Vo2));
        map.put(p497q7.SFMiYa.ACQUISITION_CAMPAIGN, osx7Pl0E(strBsO5Vo3));
        map.put(p497q7.SFMiYa.ACQUISITION_CONTENT, osx7Pl0E(strBsO5Vo4));
        map.put(p497q7.SFMiYa.ACQUISITION_GCLID, osx7Pl0E(strBsO5Vo5));
        net.one97.paytm.gtm.LNd998w.jwHWK("first_app_launch", map, context);
    }

    public static void qLLw0g(String str) {
        HashMap map = new HashMap();
        try {
            String strDecode = URLDecoder.decode(str, "UTF-8");
            if (!strDecode.contains("?")) {
                strDecode = "?" + strDecode;
            }
            Uri uri = Uri.parse(strDecode);
            for (String strReplace : uri.getQueryParameterNames()) {
                String queryParameter = uri.getQueryParameter(strReplace);
                if (!strReplace.equalsIgnoreCase("utm_source") && !strReplace.equalsIgnoreCase("utm_medium") && !strReplace.equalsIgnoreCase("utm_campaign")) {
                    strReplace = strReplace.startsWith("utm") ? strReplace.replace(p497q7.SFMiYa.UTM_PREFIX, "fai_") : "fai_" + strReplace;
                }
                map.put(strReplace, queryParameter);
            }
            map.put(GAUtil.EVENT, "freshAppInstalls");
            net.one97.paytm.gtm.LNd998w.g6RGH0(map, "freshAppInstalls", false, false, false);
        } catch (UnsupportedEncodingException e10) {
            Ac.HicDZW.eLbhX59K("referrerUrl1:" + str + e10.getMessage());
            Ac.HicDZW.eLbhX59K("referrerUrl2:" + str + e10.toString());
        } catch (Exception e11) {
            Ac.HicDZW.eLbhX59K("referrerUrl1:" + str + e11.getMessage());
            Ac.HicDZW.eLbhX59K("referrerUrl2:" + str + e11.toString());
        }
    }

    public static void rjljd6i(Context context) {
        CPitRVD.eszJ2B0a(context.getApplicationContext()).eImdmIyv("is_referral_client_used", true, false);
    }

    public static void uTIfLNK0(InstallReferrerClient installReferrerClient) {
        if (installReferrerClient == null || !installReferrerClient.isReady()) {
            return;
        }
        installReferrerClient.endConnection();
    }

    public static void zPJpxWz(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        CPitRVD.eszJ2B0a(context.getApplicationContext()).wtGiK9b("upi_landing_refferer_deeplink", str.replace("deeplink=", ""), false);
    }
}
