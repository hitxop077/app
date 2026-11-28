package y2bg43qq;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements RFQ3AA8 {
        @Override // y2bg43qq.HicDZW.RFQ3AA8
        public boolean aXYSYCVY(String str, PackageManager packageManager, Bv3FS bv3FS) {
            List listEszJ2B0a;
            if (str.equals(bv3FS.dUI84()) && (listEszJ2B0a = eszJ2B0a(str, packageManager)) != null) {
                return bv3FS.equals(Bv3FS.eLbhX59K(str, listEszJ2B0a));
            }
            return false;
        }

        @Override // y2bg43qq.HicDZW.RFQ3AA8
        public List eszJ2B0a(String str, PackageManager packageManager) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 64);
            ArrayList arrayList = new ArrayList(packageInfo.signatures.length);
            for (Signature signature : packageInfo.signatures) {
                byte[] bArrEszJ2B0a = HicDZW.eszJ2B0a(signature);
                if (bArrEszJ2B0a == null) {
                    return null;
                }
                arrayList.add(bArrEszJ2B0a);
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements RFQ3AA8 {
        @Override // y2bg43qq.HicDZW.RFQ3AA8
        public boolean aXYSYCVY(String str, PackageManager packageManager, Bv3FS bv3FS) {
            List listEszJ2B0a;
            if (bv3FS.dUI84().equals(str) && (listEszJ2B0a = eszJ2B0a(str, packageManager)) != null) {
                return listEszJ2B0a.size() == 1 ? packageManager.hasSigningCertificate(str, bv3FS.osx7Pl0E(0), 1) : bv3FS.equals(Bv3FS.eLbhX59K(str, listEszJ2B0a));
            }
            return false;
        }

        @Override // y2bg43qq.HicDZW.RFQ3AA8
        public List eszJ2B0a(String str, PackageManager packageManager) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 134217728);
            ArrayList arrayList = new ArrayList();
            SigningInfo signingInfo = packageInfo.signingInfo;
            if (!signingInfo.hasMultipleSigners()) {
                arrayList.add(HicDZW.eszJ2B0a(signingInfo.getSigningCertificateHistory()[0]));
                return arrayList;
            }
            for (Signature signature : signingInfo.getApkContentsSigners()) {
                arrayList.add(HicDZW.eszJ2B0a(signature));
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        boolean aXYSYCVY(String str, PackageManager packageManager, Bv3FS bv3FS);

        List eszJ2B0a(String str, PackageManager packageManager);
    }

    public static List aXYSYCVY(String str, PackageManager packageManager) {
        try {
            return eLbhX59K().eszJ2B0a(str, packageManager);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static RFQ3AA8 eLbhX59K() {
        return Build.VERSION.SDK_INT >= 28 ? new MY3jR() : new AAnYcst();
    }

    public static byte[] eszJ2B0a(Signature signature) {
        try {
            return MessageDigest.getInstance("SHA256").digest(signature.toByteArray());
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static boolean zDWsfFRp(String str, PackageManager packageManager, Bv3FS bv3FS) {
        try {
            return eLbhX59K().aXYSYCVY(str, packageManager, bv3FS);
        } catch (PackageManager.NameNotFoundException | IOException unused) {
            return false;
        }
    }
}
