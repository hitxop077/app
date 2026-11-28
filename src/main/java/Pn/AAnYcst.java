package Pn;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonParser;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import net.one97.paytm.common.entity.trustLogin.SavedAppData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static String aXYSYCVY(Context context, String str) {
        PackageInfo packageInfo;
        CertificateFactory certificateFactory;
        X509Certificate x509Certificate;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 64);
        } catch (PackageManager.NameNotFoundException e10) {
            e10.getMessage();
            packageInfo = null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(packageInfo.signatures[0].toByteArray());
        try {
            certificateFactory = CertificateFactory.getInstance("X509");
        } catch (CertificateException e11) {
            e11.getMessage();
            certificateFactory = null;
        }
        try {
            x509Certificate = (X509Certificate) certificateFactory.generateCertificate(byteArrayInputStream);
        } catch (CertificateException e12) {
            e12.getMessage();
            x509Certificate = null;
        }
        try {
            return eszJ2B0a(MessageDigest.getInstance("SHA-256").digest(x509Certificate.getEncoded()));
        } catch (NoSuchAlgorithmException e13) {
            e13.getMessage();
            return null;
        } catch (CertificateEncodingException e14) {
            e14.getMessage();
            return null;
        }
    }

    public static boolean eLbhX59K() {
        return true;
    }

    public static String eszJ2B0a(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            String hexString = Integer.toHexString(bArr[i10]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0" + hexString;
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb2.append(hexString.toUpperCase());
            if (i10 < bArr.length - 1) {
                sb2.append(':');
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.io.InputStream] */
    public static String ivfTYNl(Context context) throws Throwable {
        Throwable th2;
        InputStream inputStreamOpen;
        try {
            try {
                try {
                    inputStreamOpen = context.getAssets().open("requestorApps.json");
                    try {
                        byte[] bArr = new byte[inputStreamOpen.available()];
                        inputStreamOpen.read(bArr);
                        String str = new String(bArr, "UTF-8");
                        try {
                            inputStreamOpen.close();
                            return str;
                        } catch (IOException e10) {
                            e10.getMessage();
                            return str;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        e.getMessage();
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                        return null;
                    } catch (Exception e12) {
                        e = e12;
                        e.getMessage();
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                        return null;
                    }
                } catch (IOException e13) {
                    e = e13;
                    inputStreamOpen = null;
                } catch (Exception e14) {
                    e = e14;
                    inputStreamOpen = null;
                } catch (Throwable th3) {
                    th2 = th3;
                    context = 0;
                    if (context != 0) {
                        try {
                            context.close();
                        } catch (IOException e15) {
                            e15.getMessage();
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
                if (context != 0) {
                    context.close();
                }
                throw th2;
            }
        } catch (IOException e16) {
            e16.getMessage();
        }
    }

    public static SavedAppData.AppData osx7Pl0E(Context context, String str, String str2) throws Throwable {
        ArrayList<SavedAppData.AppData> app_data;
        String strIvfTYNl = ivfTYNl(context);
        SavedAppData.AppData appData = null;
        if (TextUtils.isEmpty(strIvfTYNl)) {
            return null;
        }
        SavedAppData savedAppData = (SavedAppData) new Gson().fromJson(new JsonParser().parse(strIvfTYNl), SavedAppData.class);
        if (savedAppData == null || savedAppData.getData() == null || savedAppData.getData().size() <= 0) {
            app_data = null;
        } else {
            app_data = null;
            for (SavedAppData.BuildDataList buildDataList : savedAppData.getData()) {
                if (!TextUtils.isEmpty(str) && buildDataList.getBuildvariant().equalsIgnoreCase(str)) {
                    app_data = buildDataList.getApp_data();
                }
            }
        }
        if (app_data != null && app_data.size() > 0) {
            for (SavedAppData.AppData appData2 : app_data) {
                if (str2 != null && appData2.getApp_package_name() != null && appData2.getApp_package_name().equals(str2)) {
                    appData = appData2;
                }
            }
        }
        return appData;
    }

    public static boolean zDWsfFRp(Context context, String str, SavedAppData.AppData appData) {
        if (appData != null && str != null) {
            String strAXYSYCVY = aXYSYCVY(context, str);
            String sha256_signature = appData.getSha256_signature();
            if (strAXYSYCVY != null && sha256_signature != null && sha256_signature.equals(strAXYSYCVY)) {
                return true;
            }
        }
        return false;
    }
}
