package bcbyb2;

import java.util.EnumMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW {
    public final EnumMap eszJ2B0a;

    public HicDZW() {
        this.eszJ2B0a = new EnumMap(MoZI6DVe.MY3jR.class);
    }

    public static HicDZW eszJ2B0a(String str) {
        EnumMap enumMap = new EnumMap(MoZI6DVe.MY3jR.class);
        if (str.length() >= MoZI6DVe.MY3jR.values().length) {
            int i10 = 0;
            if (str.charAt(0) == '1') {
                MoZI6DVe.MY3jR[] mY3jRArrValues = MoZI6DVe.MY3jR.values();
                int length = mY3jRArrValues.length;
                int i11 = 1;
                while (i10 < length) {
                    enumMap.put(mY3jRArrValues[i10], Lx1jI.zza(str.charAt(i11)));
                    i10++;
                    i11++;
                }
                return new HicDZW(enumMap);
            }
        }
        return new HicDZW();
    }

    public final Lx1jI aXYSYCVY(MoZI6DVe.MY3jR mY3jR) {
        Lx1jI lx1jI = (Lx1jI) this.eszJ2B0a.get(mY3jR);
        return lx1jI == null ? Lx1jI.UNSET : lx1jI;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    public final void eLbhX59K(MoZI6DVe.MY3jR mY3jR, int i10) {
        Lx1jI lx1jI = Lx1jI.UNSET;
        if (i10 == -30) {
            lx1jI = Lx1jI.TCF;
        } else if (i10 == -20) {
            lx1jI = Lx1jI.API;
        } else if (i10 == -10) {
            lx1jI = Lx1jI.MANIFEST;
        } else if (i10 == 0) {
            lx1jI = Lx1jI.API;
        } else if (i10 == 30) {
            lx1jI = Lx1jI.INITIALIZATION;
        }
        this.eszJ2B0a.put(mY3jR, lx1jI);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("1");
        for (MoZI6DVe.MY3jR mY3jR : MoZI6DVe.MY3jR.values()) {
            Lx1jI lx1jI = (Lx1jI) this.eszJ2B0a.get(mY3jR);
            if (lx1jI == null) {
                lx1jI = Lx1jI.UNSET;
            }
            sb2.append(lx1jI.zzl);
        }
        return sb2.toString();
    }

    public final void zDWsfFRp(MoZI6DVe.MY3jR mY3jR, Lx1jI lx1jI) {
        this.eszJ2B0a.put(mY3jR, lx1jI);
    }

    public HicDZW(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(MoZI6DVe.MY3jR.class);
        this.eszJ2B0a = enumMap2;
        enumMap2.putAll(enumMap);
    }
}
