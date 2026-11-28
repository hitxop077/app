package bcbyb2;

import android.os.Bundle;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MoZI6DVe {
    public static final MoZI6DVe eLbhX59K = new MoZI6DVe(null, null, 100);
    public final int aXYSYCVY;
    public final EnumMap eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        AD_STORAGE("ad_storage"),
        ANALYTICS_STORAGE("analytics_storage"),
        AD_USER_DATA("ad_user_data"),
        AD_PERSONALIZATION("ad_personalization");

        public final String zze;

        MY3jR(String str) {
            this.zze = str;
        }
    }

    public MoZI6DVe(EnumMap enumMap, int i10) {
        EnumMap enumMap2 = new EnumMap(MY3jR.class);
        this.eszJ2B0a = enumMap2;
        enumMap2.putAll(enumMap);
        this.aXYSYCVY = i10;
    }

    public static MoZI6DVe dUI84(U8IuGi0 u8IuGi0, U8IuGi0 u8IuGi1, int i10) {
        EnumMap enumMap = new EnumMap(MY3jR.class);
        enumMap.put(MY3jR.AD_STORAGE, u8IuGi0);
        enumMap.put(MY3jR.ANALYTICS_STORAGE, u8IuGi1);
        return new MoZI6DVe(enumMap, -10);
    }

    public static U8IuGi0 eLbhX59K(char c10) {
        if (c10 == '+') {
            return U8IuGi0.POLICY;
        }
        if (c10 != '0') {
            return c10 != '1' ? U8IuGi0.UNINITIALIZED : U8IuGi0.GRANTED;
        }
        return U8IuGi0.DENIED;
    }

    public static char eszJ2B0a(U8IuGi0 u8IuGi0) {
        if (u8IuGi0 == null) {
            return '-';
        }
        int iOrdinal = u8IuGi0.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static U8IuGi0 ivfTYNl(String str) {
        if (str == null) {
            return U8IuGi0.UNINITIALIZED;
        }
        if (str.equals("granted")) {
            return U8IuGi0.GRANTED;
        }
        return str.equals("denied") ? U8IuGi0.DENIED : U8IuGi0.UNINITIALIZED;
    }

    public static String jAM6dcNA(U8IuGi0 u8IuGi0) {
        int iOrdinal = u8IuGi0.ordinal();
        if (iOrdinal == 2) {
            return "denied";
        }
        if (iOrdinal != 3) {
            return null;
        }
        return "granted";
    }

    public static MoZI6DVe osx7Pl0E(Bundle bundle, int i10) {
        if (bundle == null) {
            return new MoZI6DVe(null, null, i10);
        }
        EnumMap enumMap = new EnumMap(MY3jR.class);
        for (MY3jR mY3jR : YPuLKyXn.STORAGE.zzd) {
            enumMap.put(mY3jR, ivfTYNl(bundle.getString(mY3jR.zze)));
        }
        return new MoZI6DVe(enumMap, i10);
    }

    public static boolean q1ORKN(int i10, int i11) {
        if (i10 == -20 && i11 == -30) {
            return true;
        }
        return (i10 == -30 && i11 == -20) || i10 == i11 || i10 < i11;
    }

    public static String qLLw0g(Bundle bundle) {
        String string;
        MY3jR[] mY3jRArr = YPuLKyXn.STORAGE.zzd;
        int length = mY3jRArr.length;
        int i10 = 0;
        while (true) {
            Boolean bool = null;
            if (i10 >= length) {
                return null;
            }
            MY3jR mY3jR = mY3jRArr[i10];
            if (bundle.containsKey(mY3jR.zze) && (string = bundle.getString(mY3jR.zze)) != null) {
                if (string.equals("granted")) {
                    bool = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    bool = Boolean.FALSE;
                }
                if (bool == null) {
                    return string;
                }
            }
            i10++;
        }
    }

    public static MoZI6DVe rJCQt16(String str) {
        return rjljd6i(str, 100);
    }

    public static MoZI6DVe rjljd6i(String str, int i10) {
        EnumMap enumMap = new EnumMap(MY3jR.class);
        if (str == null) {
            str = "";
        }
        MY3jR[] mY3jRArrZza = YPuLKyXn.STORAGE.zza();
        for (int i11 = 0; i11 < mY3jRArrZza.length; i11++) {
            MY3jR mY3jR = mY3jRArrZza[i11];
            int i12 = i11 + 2;
            if (i12 < str.length()) {
                enumMap.put(mY3jR, eLbhX59K(str.charAt(i12)));
            } else {
                enumMap.put(mY3jR, U8IuGi0.UNINITIALIZED);
            }
        }
        return new MoZI6DVe(enumMap, i10);
    }

    public static U8IuGi0 zDWsfFRp(Boolean bool) {
        if (bool == null) {
            return U8IuGi0.UNINITIALIZED;
        }
        return bool.booleanValue() ? U8IuGi0.GRANTED : U8IuGi0.DENIED;
    }

    public static String zPJpxWz(int i10) {
        if (i10 == -30) {
            return "TCF";
        }
        if (i10 == -20) {
            return "API";
        }
        if (i10 == -10) {
            return "MANIFEST";
        }
        if (i10 == 0) {
            return "1P_API";
        }
        if (i10 == 30) {
            return "1P_INIT";
        }
        if (i10 != 90) {
            return i10 != 100 ? CJRConstants.MERCHANT_TYPE_OTHER : "UNKNOWN";
        }
        return "REMOTE_CONFIG";
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final U8IuGi0 bsO5Vo() {
        U8IuGi0 u8IuGi0 = (U8IuGi0) this.eszJ2B0a.get(MY3jR.ANALYTICS_STORAGE);
        return u8IuGi0 == null ? U8IuGi0.UNINITIALIZED : u8IuGi0;
    }

    public final Boolean c1pvtY() {
        U8IuGi0 u8IuGi0 = (U8IuGi0) this.eszJ2B0a.get(MY3jR.ANALYTICS_STORAGE);
        if (u8IuGi0 == null) {
            return null;
        }
        int iOrdinal = u8IuGi0.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return Boolean.FALSE;
            }
            if (iOrdinal != 3) {
                return null;
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    public final String eImdmIyv() {
        int iOrdinal;
        StringBuilder sb2 = new StringBuilder("G1");
        for (MY3jR mY3jR : YPuLKyXn.STORAGE.zza()) {
            U8IuGi0 u8IuGi0 = (U8IuGi0) this.eszJ2B0a.get(mY3jR);
            char c10 = '-';
            if (u8IuGi0 != null && (iOrdinal = u8IuGi0.ordinal()) != 0) {
                if (iOrdinal == 1) {
                    c10 = '1';
                } else if (iOrdinal == 2) {
                    c10 = '0';
                } else if (iOrdinal == 3) {
                    c10 = '1';
                }
            }
            sb2.append(c10);
        }
        return sb2.toString();
    }

    public final boolean eTQUrp() {
        return uTIfLNK0(MY3jR.AD_STORAGE);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof MoZI6DVe)) {
            return false;
        }
        MoZI6DVe moZI6DVe = (MoZI6DVe) obj;
        for (MY3jR mY3jR : YPuLKyXn.STORAGE.zzd) {
            if (this.eszJ2B0a.get(mY3jR) != moZI6DVe.eszJ2B0a.get(mY3jR)) {
                return false;
            }
        }
        return this.aXYSYCVY == moZI6DVe.aXYSYCVY;
    }

    public final int hashCode() {
        int iHashCode = this.aXYSYCVY * 17;
        Iterator it2 = this.eszJ2B0a.values().iterator();
        while (it2.hasNext()) {
            iHashCode = (iHashCode * 31) + ((U8IuGi0) it2.next()).hashCode();
        }
        return iHashCode;
    }

    public final String mK94T() {
        StringBuilder sb2 = new StringBuilder("G1");
        for (MY3jR mY3jR : YPuLKyXn.STORAGE.zza()) {
            sb2.append(eszJ2B0a((U8IuGi0) this.eszJ2B0a.get(mY3jR)));
        }
        return sb2.toString();
    }

    public final MoZI6DVe mTWLV(MoZI6DVe moZI6DVe) {
        EnumMap enumMap = new EnumMap(MY3jR.class);
        for (MY3jR mY3jR : YPuLKyXn.STORAGE.zzd) {
            U8IuGi0 u8IuGi0 = (U8IuGi0) this.eszJ2B0a.get(mY3jR);
            if (u8IuGi0 == U8IuGi0.UNINITIALIZED) {
                u8IuGi0 = (U8IuGi0) moZI6DVe.eszJ2B0a.get(mY3jR);
            }
            if (u8IuGi0 != null) {
                enumMap.put(mY3jR, u8IuGi0);
            }
        }
        return new MoZI6DVe(enumMap, this.aXYSYCVY);
    }

    public final boolean n84TFkA9(MoZI6DVe moZI6DVe) {
        return rtsRj(moZI6DVe, (MY3jR[]) this.eszJ2B0a.keySet().toArray(new MY3jR[0]));
    }

    public final boolean nyeBEo() {
        return uTIfLNK0(MY3jR.ANALYTICS_STORAGE);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    public final MoZI6DVe oZ7qYn(MoZI6DVe moZI6DVe) {
        EnumMap enumMap = new EnumMap(MY3jR.class);
        for (MY3jR mY3jR : YPuLKyXn.STORAGE.zzd) {
            U8IuGi0 u8IuGi0 = (U8IuGi0) this.eszJ2B0a.get(mY3jR);
            U8IuGi0 u8IuGi1 = (U8IuGi0) moZI6DVe.eszJ2B0a.get(mY3jR);
            if (u8IuGi0 == null) {
                u8IuGi0 = u8IuGi1;
            } else if (u8IuGi1 != null) {
                U8IuGi0 u8IuGi2 = U8IuGi0.UNINITIALIZED;
                if (u8IuGi0 == u8IuGi2) {
                    u8IuGi0 = u8IuGi1;
                } else if (u8IuGi1 != u8IuGi2) {
                    U8IuGi0 u8IuGi3 = U8IuGi0.POLICY;
                    if (u8IuGi0 == u8IuGi3) {
                        u8IuGi0 = u8IuGi1;
                    } else if (u8IuGi1 != u8IuGi3) {
                        U8IuGi0 u8IuGi4 = U8IuGi0.DENIED;
                        u8IuGi0 = (u8IuGi0 == u8IuGi4 || u8IuGi1 == u8IuGi4) ? u8IuGi4 : U8IuGi0.GRANTED;
                    }
                }
            }
            if (u8IuGi0 != null) {
                enumMap.put(mY3jR, u8IuGi0);
            }
        }
        return new MoZI6DVe(enumMap, 100);
    }

    public final U8IuGi0 oyaOvpOs() {
        U8IuGi0 u8IuGi0 = (U8IuGi0) this.eszJ2B0a.get(MY3jR.AD_STORAGE);
        return u8IuGi0 == null ? U8IuGi0.UNINITIALIZED : u8IuGi0;
    }

    public final boolean rtsRj(MoZI6DVe moZI6DVe, MY3jR... mY3jRArr) {
        for (MY3jR mY3jR : mY3jRArr) {
            U8IuGi0 u8IuGi0 = (U8IuGi0) this.eszJ2B0a.get(mY3jR);
            U8IuGi0 u8IuGi1 = (U8IuGi0) moZI6DVe.eszJ2B0a.get(mY3jR);
            U8IuGi0 u8IuGi2 = U8IuGi0.DENIED;
            if (u8IuGi0 == u8IuGi2 && u8IuGi1 != u8IuGi2) {
                return true;
            }
        }
        return false;
    }

    public final Boolean sMxPLer() {
        U8IuGi0 u8IuGi0 = (U8IuGi0) this.eszJ2B0a.get(MY3jR.AD_STORAGE);
        if (u8IuGi0 == null) {
            return null;
        }
        int iOrdinal = u8IuGi0.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return Boolean.FALSE;
            }
            if (iOrdinal != 3) {
                return null;
            }
        }
        return Boolean.TRUE;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(zPJpxWz(this.aXYSYCVY));
        for (MY3jR mY3jR : YPuLKyXn.STORAGE.zzd) {
            sb2.append(",");
            sb2.append(mY3jR.zze);
            sb2.append(p497q7.SFMiYa.EQUAL_TO);
            U8IuGi0 u8IuGi0 = (U8IuGi0) this.eszJ2B0a.get(mY3jR);
            if (u8IuGi0 == null) {
                u8IuGi0 = U8IuGi0.UNINITIALIZED;
            }
            sb2.append(u8IuGi0);
        }
        return sb2.toString();
    }

    public final boolean uTIfLNK0(MY3jR mY3jR) {
        return ((U8IuGi0) this.eszJ2B0a.get(mY3jR)) != U8IuGi0.DENIED;
    }

    public final boolean uYRSwDm(MoZI6DVe moZI6DVe, MY3jR... mY3jRArr) {
        for (MY3jR mY3jR : mY3jRArr) {
            if (!moZI6DVe.uTIfLNK0(mY3jR) && uTIfLNK0(mY3jR)) {
                return true;
            }
        }
        return false;
    }

    public final boolean wtGiK9b() {
        Iterator it2 = this.eszJ2B0a.values().iterator();
        while (it2.hasNext()) {
            if (((U8IuGi0) it2.next()) != U8IuGi0.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final Bundle yxejkub() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.eszJ2B0a.entrySet()) {
            String strJAM6dcNA = jAM6dcNA((U8IuGi0) entry.getValue());
            if (strJAM6dcNA != null) {
                bundle.putString(((MY3jR) entry.getKey()).zze, strJAM6dcNA);
            }
        }
        return bundle;
    }

    public MoZI6DVe(Boolean bool, Boolean bool2, int i10) {
        EnumMap enumMap = new EnumMap(MY3jR.class);
        this.eszJ2B0a = enumMap;
        enumMap.put(MY3jR.AD_STORAGE, zDWsfFRp(bool));
        enumMap.put(MY3jR.ANALYTICS_STORAGE, zDWsfFRp(bool2));
        this.aXYSYCVY = i10;
    }
}
