package bcbyb2;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.measurement.Y1UruIs;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class O4dWSEah extends IoNC2g6m {
    public final IY86dI dUI84;
    public char eLbhX59K;
    public String ivfTYNl;
    public final IY86dI oZ7qYn;
    public final IY86dI osx7Pl0E;
    public final IY86dI q1ORKN;
    public final IY86dI qLLw0g;
    public final IY86dI rjljd6i;
    public final IY86dI uTIfLNK0;
    public final IY86dI uYRSwDm;
    public long zDWsfFRp;
    public final IY86dI zPJpxWz;

    public O4dWSEah(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
        this.eLbhX59K = (char) 0;
        this.zDWsfFRp = -1L;
        this.osx7Pl0E = new IY86dI(this, 6, false, false);
        this.dUI84 = new IY86dI(this, 6, true, false);
        this.oZ7qYn = new IY86dI(this, 6, false, true);
        this.rjljd6i = new IY86dI(this, 5, false, false);
        this.zPJpxWz = new IY86dI(this, 5, true, false);
        this.qLLw0g = new IY86dI(this, 5, false, true);
        this.q1ORKN = new IY86dI(this, 4, false, false);
        this.uTIfLNK0 = new IY86dI(this, 3, false, false);
        this.uYRSwDm = new IY86dI(this, 2, false, false);
    }

    public static String bsO5Vo(boolean z10, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strN84TFkA9 = n84TFkA9(z10, obj);
        String strN84TFkA10 = n84TFkA9(z10, obj2);
        String strN84TFkA11 = n84TFkA9(z10, obj3);
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strN84TFkA9)) {
            sb2.append(str2);
            sb2.append(strN84TFkA9);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strN84TFkA10)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(strN84TFkA10);
        }
        if (!TextUtils.isEmpty(strN84TFkA11)) {
            sb2.append(str3);
            sb2.append(strN84TFkA11);
        }
        return sb2.toString();
    }

    public static String n84TFkA9(boolean z10, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z10) {
                return String.valueOf(obj);
            }
            Long l10 = (Long) obj;
            if (Math.abs(l10.longValue()) < 100) {
                return String.valueOf(obj);
            }
            String str = String.valueOf(obj).charAt(0) == '-' ? Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER : "";
            String strValueOf = String.valueOf(Math.abs(l10.longValue()));
            return str + Math.round(Math.pow(10.0d, strValueOf.length() - 1)) + p497q7.SFMiYa.ELLIPSIZE + str + Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
        }
        if (obj instanceof Boolean) {
            return String.valueOf(obj);
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof JjvEnYw) {
                return ((JjvEnYw) obj).eszJ2B0a;
            }
            return z10 ? Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER : String.valueOf(obj);
        }
        Throwable th2 = (Throwable) obj;
        StringBuilder sb2 = new StringBuilder(z10 ? th2.getClass().getName() : th2.toString());
        String strWtGiK9b = wtGiK9b(RwTuuqnz.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && wtGiK9b(className).equals(strWtGiK9b)) {
                sb2.append(": ");
                sb2.append(stackTraceElement);
                break;
            }
        }
        return sb2.toString();
    }

    public static Object oyaOvpOs(String str) {
        if (str == null) {
            return null;
        }
        return new JjvEnYw(str);
    }

    public static String wtGiK9b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            return (Y1UruIs.eszJ2B0a() && ((Boolean) Qq2TyU2J.oG3PNj.eszJ2B0a(null)).booleanValue()) ? "" : str;
        }
        return str.substring(0, iLastIndexOf);
    }

    private final String ydGaB1bU() {
        String str;
        synchronized (this) {
            try {
                if (this.ivfTYNl == null) {
                    this.ivfTYNl = this.eszJ2B0a.sgXstV() != null ? this.eszJ2B0a.sgXstV() : "FA";
                }
                f5zilcb.VVpVRy.uTIfLNK0(this.ivfTYNl);
                str = this.ivfTYNl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    public final void c1pvtY(int i10, boolean z10, boolean z11, String str, Object obj, Object obj2, Object obj3) {
        if (!z10 && eTQUrp(i10)) {
            sMxPLer(i10, bsO5Vo(false, str, obj, obj2, obj3));
        }
        if (z11 || i10 < 5) {
            return;
        }
        f5zilcb.VVpVRy.uTIfLNK0(str);
        DbVfpSJ dbVfpSJGA0EO = this.eszJ2B0a.gA0EO();
        if (dbVfpSJGA0EO == null) {
            sMxPLer(6, "Scheduler not set. Not logging error/warn");
            return;
        }
        if (!dbVfpSJGA0EO.rJCQt16()) {
            sMxPLer(6, "Scheduler not initialized. Not logging error/warn");
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        if (i10 >= 9) {
            i10 = 8;
        }
        dbVfpSJGA0EO.nyeBEo(new Sg6cNNJ(this, i10, str, obj, obj2, obj3));
    }

    public final IY86dI ceTXybVl() {
        return this.uYRSwDm;
    }

    public final IY86dI d3penA() {
        return this.rjljd6i;
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    public final boolean eTQUrp(int i10) {
        return Log.isLoggable(ydGaB1bU(), i10);
    }

    public final IY86dI egsKh() {
        return this.q1ORKN;
    }

    public final IY86dI f4bPf() {
        return this.qLLw0g;
    }

    public final IY86dI fk0tr() {
        return this.oZ7qYn;
    }

    public final IY86dI gA0EO() {
        return this.osx7Pl0E;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.IoNC2g6m
    public final boolean jAM6dcNA() {
        return false;
    }

    public final IY86dI jdF33N() {
        return this.uTIfLNK0;
    }

    public final IY86dI myMyVU() {
        return this.zPJpxWz;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void q1ORKN() {
        super.q1ORKN();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void rjljd6i() {
        super.rjljd6i();
    }

    public final void sMxPLer(int i10, String str) {
        Log.println(i10, ydGaB1bU(), str);
    }

    public final String sgXstV() {
        Pair pairEszJ2B0a;
        if (osx7Pl0E().osx7Pl0E == null || (pairEszJ2B0a = osx7Pl0E().osx7Pl0E.eszJ2B0a()) == null || pairEszJ2B0a == JWMyM.nyeBEo) {
            return null;
        }
        return String.valueOf(pairEszJ2B0a.second) + p497q7.SFMiYa.COLON + ((String) pairEszJ2B0a.first);
    }

    public final IY86dI z3luKc() {
        return this.dUI84;
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void zPJpxWz() {
        super.zPJpxWz();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ an89d.XbU7b zzb() {
        return super.zzb();
    }
}
