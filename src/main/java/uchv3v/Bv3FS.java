package uchv3v;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.RemoteException;
import android.os.StrictMode;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.Arrays;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Bv3FS {
    public static Bv3FS eLbhX59K;
    public volatile String aXYSYCVY;
    public final Context eszJ2B0a;

    public Bv3FS(Context context) {
        this.eszJ2B0a = context.getApplicationContext();
    }

    public static Bv3FS eszJ2B0a(Context context) {
        f5zilcb.VVpVRy.uTIfLNK0(context);
        synchronized (Bv3FS.class) {
            try {
                if (eLbhX59K == null) {
                    GMtmhHQ.eszJ2B0a(context);
                    eLbhX59K = new Bv3FS(context);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eLbhX59K;
    }

    public static RkdvoZ osx7Pl0E(PackageInfo packageInfo, RkdvoZ... rkdvoZArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        IMpOqqn iMpOqqn = new IMpOqqn(packageInfo.signatures[0].toByteArray());
        for (int i10 = 0; i10 < rkdvoZArr.length; i10++) {
            if (rkdvoZArr[i10].equals(iMpOqqn)) {
                return rkdvoZArr[i10];
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean zDWsfFRp(PackageInfo packageInfo, boolean z10) {
        com.google.android.gms.internal.common.HicDZW hicDZWZzj;
        if (packageInfo == null) {
            return false;
        }
        if (z10 && (SFConstants.COM_ANDROID_VENDING.equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z10 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        try {
            com.google.android.gms.internal.common.HicDZW hicDZW = z10 ? ItX6BnZf.eLbhX59K : ItX6BnZf.aXYSYCVY;
            Object obj = an89d.MY3jR.eszJ2B0a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 28) {
                Signature[] signatureArr = packageInfo.signatures;
                byte[] byteArray = null;
                if (signatureArr != null && signatureArr.length == 1) {
                    byteArray = signatureArr[0].toByteArray();
                }
                hicDZWZzj = byteArray != null ? com.google.android.gms.internal.common.HicDZW.zzk(byteArray) : com.google.android.gms.internal.common.HicDZW.zzj();
            } else {
                com.google.android.gms.internal.common.O5Z56VT6.eszJ2B0a(i10 >= 28);
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                    hicDZWZzj = com.google.android.gms.internal.common.HicDZW.zzj();
                } else {
                    int i11 = com.google.android.gms.internal.common.HicDZW.zzd;
                    com.google.android.gms.internal.common.N1vNRFSd n1vNRFSd = new com.google.android.gms.internal.common.N1vNRFSd();
                    for (Signature signature : signingInfo.getSigningCertificateHistory()) {
                        n1vNRFSd.aXYSYCVY(signature.toByteArray());
                    }
                    hicDZWZzj = n1vNRFSd.zDWsfFRp();
                }
            }
            if (hicDZWZzj.isEmpty()) {
                throw new IllegalArgumentException("Unable to obtain package certificate history.");
            }
            com.google.android.gms.internal.common.HicDZW hicDZWZzh = hicDZWZzj.zzh();
            int size = hicDZWZzh.size();
            int i12 = 0;
            while (i12 < size) {
                byte[] bArr = (byte[]) hicDZWZzh.get(i12);
                com.google.android.gms.internal.common.VVpVRy vVpVRyListIterator = hicDZW.listIterator(0);
                do {
                    int i13 = i12 + 1;
                    if (!vVpVRyListIterator.hasNext()) {
                        i12 = i13;
                    }
                } while (!Arrays.equals(bArr, (byte[]) vVpVRyListIterator.next()));
                return true;
            }
            return false;
        } catch (IllegalArgumentException unused) {
            return (z10 ? osx7Pl0E(packageInfo, ItX6BnZf.eszJ2B0a) : osx7Pl0E(packageInfo, ItX6BnZf.eszJ2B0a[0])) != null;
        }
    }

    public boolean aXYSYCVY(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (zDWsfFRp(packageInfo, false)) {
            return true;
        }
        return zDWsfFRp(packageInfo, true) && JQAVH.dUI84(this.eszJ2B0a);
    }

    public boolean eLbhX59K(int i10) {
        UjGBKKw ujGBKKwELbhX59K;
        String[] packagesForUid = this.eszJ2B0a.getPackageManager().getPackagesForUid(i10);
        if (packagesForUid == null || (packagesForUid.length) == 0) {
            ujGBKKwELbhX59K = UjGBKKw.eLbhX59K("no pkgs");
        } else {
            ujGBKKwELbhX59K = null;
            for (String str : packagesForUid) {
                ujGBKKwELbhX59K = ivfTYNl(str, false, false);
                if (!ujGBKKwELbhX59K.eszJ2B0a) {
                }
            }
            f5zilcb.VVpVRy.uTIfLNK0(ujGBKKwELbhX59K);
        }
        ujGBKKwELbhX59K.ivfTYNl();
        return ujGBKKwELbhX59K.eszJ2B0a;
    }

    public final UjGBKKw ivfTYNl(String str, boolean z10, boolean z11) {
        UjGBKKw ujGBKKwELbhX59K;
        ApplicationInfo applicationInfo;
        if (str == null) {
            return UjGBKKw.eLbhX59K("null pkg");
        }
        if (str.equals(this.aXYSYCVY)) {
            return UjGBKKw.aXYSYCVY();
        }
        AliKj1I aliKj1I = GMtmhHQ.eszJ2B0a;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            GMtmhHQ.aXYSYCVY();
            boolean zIvfTYNl = GMtmhHQ.dUI84.ivfTYNl();
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            if (zIvfTYNl) {
                AfGFIA afGFIA = new AfGFIA(null);
                afGFIA.eszJ2B0a(str);
                afGFIA.aXYSYCVY(JQAVH.dUI84(this.eszJ2B0a));
                afGFIA.eLbhX59K(true);
                ujGBKKwELbhX59K = GMtmhHQ.eLbhX59K(afGFIA.zDWsfFRp());
            } else {
                try {
                    PackageInfo packageInfo = this.eszJ2B0a.getPackageManager().getPackageInfo(str, Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                    boolean zDUI84 = JQAVH.dUI84(this.eszJ2B0a);
                    if (packageInfo == null) {
                        ujGBKKwELbhX59K = UjGBKKw.eLbhX59K("null pkg");
                    } else {
                        Signature[] signatureArr = packageInfo.signatures;
                        if (signatureArr == null || signatureArr.length != 1) {
                            ujGBKKwELbhX59K = UjGBKKw.eLbhX59K("single cert required");
                        } else {
                            IMpOqqn iMpOqqn = new IMpOqqn(packageInfo.signatures[0].toByteArray());
                            String str2 = packageInfo.packageName;
                            UjGBKKw ujGBKKwZDWsfFRp = GMtmhHQ.zDWsfFRp(str2, iMpOqqn, zDUI84, false);
                            ujGBKKwELbhX59K = (!ujGBKKwZDWsfFRp.eszJ2B0a || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !GMtmhHQ.zDWsfFRp(str2, iMpOqqn, false, true).eszJ2B0a) ? ujGBKKwZDWsfFRp : UjGBKKw.eLbhX59K("debuggable release cert app rejected");
                        }
                    }
                } catch (PackageManager.NameNotFoundException e10) {
                    return UjGBKKw.zDWsfFRp("no pkg ".concat(str), e10);
                }
            }
        } catch (RemoteException | DynamiteModule.MY3jR unused) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        } catch (Throwable th2) {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            throw th2;
        }
        if (ujGBKKwELbhX59K.eszJ2B0a) {
            this.aXYSYCVY = str;
        }
        return ujGBKKwELbhX59K;
    }
}
