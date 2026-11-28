package p430o;

import android.os.Bundle;
import com.google.firebase.appindexing.internal.Thing;
import com.google.firebase.appindexing.internal.zzac;
import f5zilcb.VVpVRy;
import java.util.Arrays;
import net.one97.paytm.phoenix.provider.download.FileDownloadDefaultParamsKt;
import p399n.GU39Hcg;
import p399n.HicDZW;
import p459p.H8UuVVi;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public final String aXYSYCVY;
    public zzac eLbhX59K;
    public final Bundle eszJ2B0a;
    public String zDWsfFRp;

    public AAnYcst(String str) {
        VVpVRy.uTIfLNK0(str);
        VVpVRy.dUI84(str);
        this.eszJ2B0a = new Bundle();
        this.aXYSYCVY = str;
    }

    public static Object[] dUI84(Object[] objArr) {
        if (objArr.length < 100) {
            return objArr;
        }
        H8UuVVi.eszJ2B0a("Input Array of elements is too big, cutting off.");
        return Arrays.copyOf(objArr, 100);
    }

    public static void osx7Pl0E(Bundle bundle, String str, String... strArr) {
        VVpVRy.uTIfLNK0(str);
        VVpVRy.uTIfLNK0(strArr);
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        if (strArr2.length <= 0) {
            H8UuVVi.eszJ2B0a("String array is empty and is ignored by put method.");
            return;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < Math.min(strArr2.length, 100); i11++) {
            String str2 = strArr2[i11];
            strArr2[i10] = str2;
            if (strArr2[i11] == null) {
                StringBuilder sb2 = new StringBuilder(59);
                sb2.append("String at ");
                sb2.append(i11);
                sb2.append(" is null and is ignored by put method.");
                H8UuVVi.eszJ2B0a(sb2.toString());
            } else {
                int length = str2.length();
                int i12 = FileDownloadDefaultParamsKt.DOWNLOAD_DEFAULT_TIMEOUT;
                if (length > 20000) {
                    StringBuilder sb3 = new StringBuilder(53);
                    sb3.append("String at ");
                    sb3.append(i11);
                    sb3.append(" is too long, truncating string.");
                    H8UuVVi.eszJ2B0a(sb3.toString());
                    String strSubstring = strArr2[i10];
                    if (strSubstring.length() > 20000) {
                        if (Character.isHighSurrogate(strSubstring.charAt(19999)) && Character.isLowSurrogate(strSubstring.charAt(FileDownloadDefaultParamsKt.DOWNLOAD_DEFAULT_TIMEOUT))) {
                            i12 = 19999;
                        }
                        strSubstring = strSubstring.substring(0, i12);
                    }
                    strArr2[i10] = strSubstring;
                }
                i10++;
            }
        }
        if (i10 > 0) {
            bundle.putStringArray(str, (String[]) dUI84((String[]) Arrays.copyOfRange(strArr2, 0, i10)));
        }
    }

    public AAnYcst aXYSYCVY(String str, String... strArr) {
        osx7Pl0E(this.eszJ2B0a, str, strArr);
        return this;
    }

    public final AAnYcst eLbhX59K(String str) {
        VVpVRy.uTIfLNK0(str);
        return aXYSYCVY(SFMiYa.UTILITY_KEY_DESCRIPTION, str);
    }

    public final GU39Hcg eszJ2B0a() {
        Bundle bundle = new Bundle(this.eszJ2B0a);
        zzac zzacVarEszJ2B0a = this.eLbhX59K;
        if (zzacVarEszJ2B0a == null) {
            zzacVarEszJ2B0a = new HicDZW().eszJ2B0a();
        }
        return new Thing(bundle, zzacVarEszJ2B0a, this.zDWsfFRp, this.aXYSYCVY);
    }

    public final AAnYcst ivfTYNl(String str) {
        VVpVRy.uTIfLNK0(str);
        this.zDWsfFRp = str;
        return this;
    }

    public final AAnYcst zDWsfFRp(String str) {
        VVpVRy.uTIfLNK0(str);
        return aXYSYCVY("name", str);
    }
}
