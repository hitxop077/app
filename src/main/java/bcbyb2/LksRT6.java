package bcbyb2;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LksRT6 {
    public static final LksRT6 osx7Pl0E = new LksRT6(null, 100);
    public final String aXYSYCVY;
    public final Boolean eLbhX59K;
    public final int eszJ2B0a;
    public final EnumMap ivfTYNl;
    public final String zDWsfFRp;

    public LksRT6(Boolean bool, int i10) {
        this(bool, i10, (Boolean) null, (String) null);
    }

    public static LksRT6 aXYSYCVY(Bundle bundle, int i10) {
        if (bundle == null) {
            return new LksRT6(null, i10);
        }
        EnumMap enumMap = new EnumMap(MoZI6DVe.MY3jR.class);
        for (MoZI6DVe.MY3jR mY3jR : YPuLKyXn.DMA.zza()) {
            enumMap.put(mY3jR, MoZI6DVe.ivfTYNl(bundle.getString(mY3jR.zze)));
        }
        return new LksRT6(enumMap, i10, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public static LksRT6 eLbhX59K(U8IuGi0 u8IuGi0, int i10) {
        EnumMap enumMap = new EnumMap(MoZI6DVe.MY3jR.class);
        enumMap.put(MoZI6DVe.MY3jR.AD_USER_DATA, u8IuGi0);
        return new LksRT6(enumMap, -10, (Boolean) null, (String) null);
    }

    public static Boolean ivfTYNl(Bundle bundle) {
        U8IuGi0 u8IuGi0IvfTYNl;
        if (bundle == null || (u8IuGi0IvfTYNl = MoZI6DVe.ivfTYNl(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int i10 = H8UuVVi.eszJ2B0a[u8IuGi0IvfTYNl.ordinal()];
        if (i10 == 3) {
            return Boolean.FALSE;
        }
        if (i10 != 4) {
            return null;
        }
        return Boolean.TRUE;
    }

    public static LksRT6 zDWsfFRp(String str) {
        if (str == null || str.length() <= 0) {
            return osx7Pl0E;
        }
        String[] strArrSplit = str.split(p497q7.SFMiYa.COLON);
        int i10 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(MoZI6DVe.MY3jR.class);
        MoZI6DVe.MY3jR[] mY3jRArrZza = YPuLKyXn.DMA.zza();
        int length = mY3jRArrZza.length;
        int i11 = 1;
        int i12 = 0;
        while (i12 < length) {
            enumMap.put(mY3jRArrZza[i12], MoZI6DVe.eLbhX59K(strArrSplit[i11].charAt(0)));
            i12++;
            i11++;
        }
        return new LksRT6(enumMap, i10, (Boolean) null, (String) null);
    }

    public final U8IuGi0 dUI84() {
        U8IuGi0 u8IuGi0 = (U8IuGi0) this.ivfTYNl.get(MoZI6DVe.MY3jR.AD_USER_DATA);
        return u8IuGi0 == null ? U8IuGi0.UNINITIALIZED : u8IuGi0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        if (this.aXYSYCVY.equalsIgnoreCase(lksRT6.aXYSYCVY) && Objects.equals(this.eLbhX59K, lksRT6.eLbhX59K)) {
            return Objects.equals(this.zDWsfFRp, lksRT6.zDWsfFRp);
        }
        return false;
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final int hashCode() {
        int i10;
        Boolean bool = this.eLbhX59K;
        if (bool == null) {
            i10 = 3;
        } else {
            i10 = bool == Boolean.TRUE ? 7 : 13;
        }
        String str = this.zDWsfFRp;
        return this.aXYSYCVY.hashCode() + (i10 * 29) + ((str == null ? 17 : str.hashCode()) * 137);
    }

    public final Boolean oZ7qYn() {
        return this.eLbhX59K;
    }

    public final Bundle osx7Pl0E() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.ivfTYNl.entrySet()) {
            String strJAM6dcNA = MoZI6DVe.jAM6dcNA((U8IuGi0) entry.getValue());
            if (strJAM6dcNA != null) {
                bundle.putString(((MoZI6DVe.MY3jR) entry.getKey()).zze, strJAM6dcNA);
            }
        }
        Boolean bool = this.eLbhX59K;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        String str = this.zDWsfFRp;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public final String q1ORKN() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.eszJ2B0a);
        for (MoZI6DVe.MY3jR mY3jR : YPuLKyXn.DMA.zza()) {
            sb2.append(p497q7.SFMiYa.COLON);
            sb2.append(MoZI6DVe.eszJ2B0a((U8IuGi0) this.ivfTYNl.get(mY3jR)));
        }
        return sb2.toString();
    }

    public final boolean qLLw0g() {
        Iterator it2 = this.ivfTYNl.values().iterator();
        while (it2.hasNext()) {
            if (((U8IuGi0) it2.next()) != U8IuGi0.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final String rjljd6i() {
        return this.zDWsfFRp;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(MoZI6DVe.zPJpxWz(this.eszJ2B0a));
        for (MoZI6DVe.MY3jR mY3jR : YPuLKyXn.DMA.zza()) {
            sb2.append(",");
            sb2.append(mY3jR.zze);
            sb2.append(p497q7.SFMiYa.EQUAL_TO);
            U8IuGi0 u8IuGi0 = (U8IuGi0) this.ivfTYNl.get(mY3jR);
            if (u8IuGi0 == null) {
                sb2.append("uninitialized");
            } else {
                int i10 = H8UuVVi.eszJ2B0a[u8IuGi0.ordinal()];
                if (i10 == 1) {
                    sb2.append("uninitialized");
                } else if (i10 == 2) {
                    sb2.append("eu_consent_policy");
                } else if (i10 == 3) {
                    sb2.append("denied");
                } else if (i10 == 4) {
                    sb2.append("granted");
                }
            }
        }
        if (this.eLbhX59K != null) {
            sb2.append(",isDmaRegion=");
            sb2.append(this.eLbhX59K);
        }
        if (this.zDWsfFRp != null) {
            sb2.append(",cpsDisplayStr=");
            sb2.append(this.zDWsfFRp);
        }
        return sb2.toString();
    }

    public final String zPJpxWz() {
        return this.aXYSYCVY;
    }

    public LksRT6(Boolean bool, int i10, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(MoZI6DVe.MY3jR.class);
        this.ivfTYNl = enumMap;
        enumMap.put(MoZI6DVe.MY3jR.AD_USER_DATA, MoZI6DVe.zDWsfFRp(bool));
        this.eszJ2B0a = i10;
        this.aXYSYCVY = q1ORKN();
        this.eLbhX59K = bool2;
        this.zDWsfFRp = str;
    }

    public LksRT6(EnumMap enumMap, int i10, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(MoZI6DVe.MY3jR.class);
        this.ivfTYNl = enumMap2;
        enumMap2.putAll(enumMap);
        this.eszJ2B0a = i10;
        this.aXYSYCVY = q1ORKN();
        this.eLbhX59K = bool;
        this.zDWsfFRp = str;
    }
}
