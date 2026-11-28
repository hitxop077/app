package p130e7;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Debug;
import com.paytm.security.IdentifyEmu;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AAnYcst {
    public static boolean aXYSYCVY(Context context) {
        return IdentifyEmu.dUI84(context) || IdentifyEmu.oZ7qYn(context) || IdentifyEmu.ivfTYNl(context) || IdentifyEmu.rjljd6i(context) || IdentifyEmu.q1ORKN() || IdentifyEmu.osx7Pl0E() || IdentifyEmu.aXYSYCVY() || IdentifyEmu.zPJpxWz() || IdentifyEmu.zDWsfFRp();
    }

    public static String dUI84(Context context, String str, String str2) {
        Signature[] signatureArr;
        if (context != null && str != null && !str.isEmpty()) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
                if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length != 0) {
                    try {
                        try {
                            X509Certificate x509Certificate = (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signatureArr[0].toByteArray()));
                            if (x509Certificate == null) {
                                return null;
                            }
                            try {
                                return eszJ2B0a(MessageDigest.getInstance(str2).digest(x509Certificate.getEncoded()));
                            } catch (NoSuchAlgorithmException e10) {
                                e10.getMessage();
                                return null;
                            } catch (CertificateEncodingException e11) {
                                e11.getMessage();
                                return null;
                            }
                        } catch (CertificateException e12) {
                            e12.getMessage();
                            return null;
                        }
                    } catch (CertificateException e13) {
                        e13.getMessage();
                    }
                }
                return null;
            } catch (PackageManager.NameNotFoundException e14) {
                e14.getMessage();
            }
        }
        return null;
    }

    public static boolean eLbhX59K(Context context) {
        return (context.getApplicationContext().getApplicationInfo().flags & 2) != 0;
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

    public static boolean ivfTYNl() throws Throwable {
        boolean zEszJ2B0a;
        try {
            zEszJ2B0a = RFQ3AA8.eszJ2B0a();
        } catch (Exception e10) {
            e10.getMessage();
            zEszJ2B0a = false;
        }
        return RFQ3AA8.aXYSYCVY() || zEszJ2B0a;
    }

    public static String osx7Pl0E(Context context, String str, int i10) {
        String str2;
        if (i10 == 0) {
            str2 = "SHA-1";
        } else if (i10 == 1) {
            str2 = "SHA256";
        } else {
            if (i10 != 2) {
                return null;
            }
            str2 = "MD5";
        }
        return dUI84(context, str, str2);
    }

    public static boolean zDWsfFRp() {
        return Debug.isDebuggerConnected();
    }
}
