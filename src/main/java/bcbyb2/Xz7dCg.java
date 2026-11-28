package bcbyb2;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzbc;
import com.google.android.gms.measurement.internal.zzbh;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Xz7dCg {
    public static final AtomicReference aXYSYCVY = new AtomicReference();
    public static final AtomicReference eLbhX59K = new AtomicReference();
    public static final AtomicReference zDWsfFRp = new AtomicReference();
    public final XlD7V eszJ2B0a;

    public Xz7dCg(XlD7V xlD7V) {
        this.eszJ2B0a = xlD7V;
    }

    public static String zDWsfFRp(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        f5zilcb.VVpVRy.uTIfLNK0(strArr);
        f5zilcb.VVpVRy.uTIfLNK0(strArr2);
        f5zilcb.VVpVRy.uTIfLNK0(atomicReference);
        f5zilcb.VVpVRy.eszJ2B0a(strArr.length == strArr2.length);
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (Objects.equals(str, strArr[i10])) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        if (strArr3[i10] == null) {
                            strArr3[i10] = strArr2[i10] + "(" + strArr[i10] + ")";
                        }
                        str2 = strArr3[i10];
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    public final String aXYSYCVY(zzbh zzbhVar) {
        String string = null;
        if (zzbhVar == null) {
            return null;
        }
        if (!this.eszJ2B0a.zza()) {
            return zzbhVar.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("origin=");
        sb2.append(zzbhVar.gmzPK);
        sb2.append(",name=");
        sb2.append(eLbhX59K(zzbhVar.njNibPNp));
        sb2.append(",params=");
        zzbc zzbcVar = zzbhVar.vo5p9AUA;
        if (zzbcVar != null) {
            string = !this.eszJ2B0a.zza() ? zzbcVar.toString() : eszJ2B0a(zzbcVar.egsKh());
        }
        sb2.append(string);
        return sb2.toString();
    }

    public final String dUI84(String str) {
        if (str == null) {
            return null;
        }
        if (!this.eszJ2B0a.zza()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return zDWsfFRp(str, EIrKRl7y.aXYSYCVY, EIrKRl7y.eszJ2B0a, zDWsfFRp);
        }
        return "experiment_id(" + str + ")";
    }

    public final String eLbhX59K(String str) {
        if (str == null) {
            return null;
        }
        return !this.eszJ2B0a.zza() ? str : zDWsfFRp(str, GYgUjW6.eLbhX59K, GYgUjW6.eszJ2B0a, aXYSYCVY);
    }

    public final String eszJ2B0a(Bundle bundle) {
        String strIvfTYNl;
        if (bundle == null) {
            return null;
        }
        if (!this.eszJ2B0a.zza()) {
            return bundle.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb2.length() != 8) {
                sb2.append(", ");
            }
            sb2.append(osx7Pl0E(str));
            sb2.append(p497q7.SFMiYa.EQUAL_TO);
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strIvfTYNl = ivfTYNl(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strIvfTYNl = ivfTYNl((Object[]) obj);
            } else {
                strIvfTYNl = obj instanceof ArrayList ? ivfTYNl(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sb2.append(strIvfTYNl);
        }
        sb2.append("}]");
        return sb2.toString();
    }

    public final String ivfTYNl(Object[] objArr) {
        if (objArr == null) {
            return p497q7.SFMiYa.SMS_CONSENT_LIST_V2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        for (Object obj : objArr) {
            String strEszJ2B0a = obj instanceof Bundle ? eszJ2B0a((Bundle) obj) : String.valueOf(obj);
            if (strEszJ2B0a != null) {
                if (sb2.length() != 1) {
                    sb2.append(", ");
                }
                sb2.append(strEszJ2B0a);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public final String osx7Pl0E(String str) {
        if (str == null) {
            return null;
        }
        return !this.eszJ2B0a.zza() ? str : zDWsfFRp(str, L6ItbIS.aXYSYCVY, L6ItbIS.eszJ2B0a, eLbhX59K);
    }
}
