package uchv3v;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import com.google.android.gms.common.zzp;
import com.google.android.gms.common.zzr;
import com.google.android.gms.common.zzt;
import com.google.android.gms.dynamite.DynamiteModule;
import f5zilcb.BgOcqi;
import f5zilcb.FsJiNjAN;
import java.security.MessageDigest;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GMtmhHQ {
    public static volatile FsJiNjAN dUI84;
    public static Context rjljd6i;
    public static final AliKj1I eszJ2B0a = new AXWzg4r(RkdvoZ.ahxwvx7("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));
    public static final AliKj1I aXYSYCVY = new JmXmcSi(RkdvoZ.ahxwvx7("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));
    public static final AliKj1I eLbhX59K = new Jg4Z0Io9(RkdvoZ.ahxwvx7("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
    public static final AliKj1I zDWsfFRp = new XR9Xco(RkdvoZ.ahxwvx7("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
    public static final AliKj1I ivfTYNl = new H8UuVVi(RkdvoZ.ahxwvx7("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
    public static final AliKj1I osx7Pl0E = new LksRT6(RkdvoZ.ahxwvx7("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
    public static final Object oZ7qYn = new Object();

    public static void aXYSYCVY() {
        if (dUI84 != null) {
            return;
        }
        f5zilcb.VVpVRy.uTIfLNK0(rjljd6i);
        synchronized (oZ7qYn) {
            try {
                if (dUI84 == null) {
                    dUI84 = BgOcqi.ouycaSm(DynamiteModule.ivfTYNl(rjljd6i, DynamiteModule.osx7Pl0E, "com.google.android.gms.googlecertificates").zDWsfFRp("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static UjGBKKw eLbhX59K(RNKsLmd rNKsLmd) {
        UjGBKKw ujGBKKwZDWsfFRp;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            f5zilcb.VVpVRy.uTIfLNK0(rjljd6i);
            try {
                aXYSYCVY();
                f5zilcb.VVpVRy.uTIfLNK0(rjljd6i);
                zzp zzpVarAXYSYCVY = rNKsLmd.aXYSYCVY(rjljd6i);
                try {
                    zzr zzrVarPv6OM = rNKsLmd.eszJ2B0a() ? dUI84.pv6OM(zzpVarAXYSYCVY) : dUI84.pfHToxF(zzpVarAXYSYCVY);
                    if (zzrVarPv6OM.zza()) {
                        ujGBKKwZDWsfFRp = UjGBKKw.osx7Pl0E(zzrVarPv6OM.egsKh(), zzrVarPv6OM.q1ORKN());
                    } else {
                        String strQLLw0g = zzrVarPv6OM.qLLw0g();
                        PackageManager.NameNotFoundException nameNotFoundException = zzrVarPv6OM.yxejkub() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (strQLLw0g == null) {
                            strQLLw0g = "error checking package certificate";
                        }
                        ujGBKKwZDWsfFRp = UjGBKKw.dUI84(zzrVarPv6OM.egsKh(), zzrVarPv6OM.yxejkub(), strQLLw0g, nameNotFoundException);
                    }
                } catch (RemoteException e10) {
                    ujGBKKwZDWsfFRp = UjGBKKw.zDWsfFRp("module call", e10);
                }
            } catch (DynamiteModule.MY3jR e11) {
                ujGBKKwZDWsfFRp = UjGBKKw.zDWsfFRp("module init: ".concat(String.valueOf(e11.getMessage())), e11);
            }
            return ujGBKKwZDWsfFRp;
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    public static synchronized void eszJ2B0a(Context context) {
        if (rjljd6i == null) {
            if (context != null) {
                rjljd6i = context.getApplicationContext();
            }
        }
    }

    public static /* synthetic */ String ivfTYNl(boolean z10, String str, RkdvoZ rkdvoZ) {
        String str2 = (z10 || !osx7Pl0E(str, rkdvoZ, true, false).eszJ2B0a) ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigestAXYSYCVY = an89d.MY3jR.aXYSYCVY("SHA-256");
        f5zilcb.VVpVRy.uTIfLNK0(messageDigestAXYSYCVY);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, an89d.Lx1jI.eszJ2B0a(messageDigestAXYSYCVY.digest(rkdvoZ.jcL6PiUV())), Boolean.valueOf(z10), "12451000.false");
    }

    public static UjGBKKw osx7Pl0E(final String str, final RkdvoZ rkdvoZ, final boolean z10, boolean z11) {
        try {
            aXYSYCVY();
            f5zilcb.VVpVRy.uTIfLNK0(rjljd6i);
            try {
                return dUI84.pe41HzYS(new zzt(str, rkdvoZ, z10, z11), i19vi2zz.RFQ3AA8.ahxwvx7(rjljd6i.getPackageManager())) ? UjGBKKw.aXYSYCVY() : new I1KGSb0S(new Callable() { // from class: uchv3v.PGzD6265
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return GMtmhHQ.ivfTYNl(z10, str, rkdvoZ);
                    }
                }, null);
            } catch (RemoteException e10) {
                return UjGBKKw.zDWsfFRp("module call", e10);
            }
        } catch (DynamiteModule.MY3jR e11) {
            return UjGBKKw.zDWsfFRp("module init: ".concat(String.valueOf(e11.getMessage())), e11);
        }
    }

    public static UjGBKKw zDWsfFRp(String str, RkdvoZ rkdvoZ, boolean z10, boolean z11) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return osx7Pl0E(str, rkdvoZ, z10, z11);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }
}
