package arfdww15;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.AssetManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SFMiYa {
    public final HicDZW aXYSYCVY;
    public final Context eLbhX59K;
    public final ssvz6b3.XbU7b eszJ2B0a;
    public PackageInfo ivfTYNl;
    public final VVpVRy zDWsfFRp;

    public SFMiYa(Context context, ssvz6b3.XbU7b xbU7b, HicDZW hicDZW) {
        VVpVRy vVpVRy = new VVpVRy(new ssvz6b3.AAnYcst(xbU7b));
        this.eszJ2B0a = xbU7b;
        this.aXYSYCVY = hicDZW;
        this.eLbhX59K = context;
        this.zDWsfFRp = vVpVRy;
    }

    public static X509Certificate ivfTYNl(Signature signature) {
        try {
            return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
        } catch (CertificateException unused) {
            return null;
        }
    }

    public final boolean aXYSYCVY(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (!this.eszJ2B0a.dUI84(((Intent) it2.next()).getStringExtra("split_id")).exists()) {
                return false;
            }
        }
        return true;
    }

    public final boolean eLbhX59K(File[] fileArr) {
        PackageInfo packageInfoZDWsfFRp = zDWsfFRp();
        ArrayList<X509Certificate> arrayList = null;
        if (packageInfoZDWsfFRp != null && packageInfoZDWsfFRp.signatures != null) {
            arrayList = new ArrayList();
            for (Signature signature : packageInfoZDWsfFRp.signatures) {
                X509Certificate x509CertificateIvfTYNl = ivfTYNl(signature);
                if (x509CertificateIvfTYNl != null) {
                    arrayList.add(x509CertificateIvfTYNl);
                }
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        int length = fileArr.length;
        loop1: while (true) {
            length--;
            if (length < 0) {
                return true;
            }
            try {
                X509Certificate[][] x509CertificateArrEszJ2B0a = D4KLUvX.eszJ2B0a(fileArr[length].getAbsolutePath());
                if (x509CertificateArrEszJ2B0a == null || x509CertificateArrEszJ2B0a.length == 0 || x509CertificateArrEszJ2B0a[0].length == 0 || arrayList.isEmpty()) {
                    break;
                    break;
                    break;
                    break;
                }
                for (X509Certificate x509Certificate : arrayList) {
                    for (X509Certificate[] x509CertificateArr : x509CertificateArrEszJ2B0a) {
                        if (!x509CertificateArr[0].equals(x509Certificate)) {
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public final boolean eszJ2B0a(File[] fileArr) {
        PackageInfo packageInfoZDWsfFRp = zDWsfFRp();
        long longVersionCode = Build.VERSION.SDK_INT >= 28 ? packageInfoZDWsfFRp.getLongVersionCode() : packageInfoZDWsfFRp.versionCode;
        AssetManager assetManager = (AssetManager) I1KGSb0S.eLbhX59K(AssetManager.class);
        int length = fileArr.length;
        do {
            length--;
            if (length < 0) {
                return true;
            }
            this.zDWsfFRp.aXYSYCVY(assetManager, fileArr[length]);
        } while (longVersionCode == this.zDWsfFRp.eszJ2B0a());
        return false;
    }

    public final PackageInfo zDWsfFRp() {
        if (this.ivfTYNl == null) {
            try {
                this.ivfTYNl = this.eLbhX59K.getPackageManager().getPackageInfo(this.eLbhX59K.getPackageName(), 64);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
        return this.ivfTYNl;
    }
}
