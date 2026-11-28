package com.google.android.gms.internal.mlkit_vision_text_common;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AliKj1I extends AbstractMap implements Serializable {
    private static final Object zzd = new Object();
    transient int[] zza;
    transient Object[] zzb;
    transient Object[] zzc;
    private transient Object zze;
    private transient int zzf;
    private transient int zzg;
    private transient Set zzh;
    private transient Set zzi;
    private transient Collection zzj;

    public AliKj1I() {
        zzp(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int[] zzA() {
        int[] iArr = this.zza;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] zzB() {
        Object[] objArr = this.zzb;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] zzC() {
        Object[] objArr = this.zzc;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public static /* synthetic */ Object zzg(AliKj1I aliKj1I, int i10) {
        return aliKj1I.zzB()[i10];
    }

    public static /* synthetic */ Object zzi(AliKj1I aliKj1I) {
        Object obj = aliKj1I.zze;
        Objects.requireNonNull(obj);
        return obj;
    }

    public static /* synthetic */ Object zzj(AliKj1I aliKj1I, int i10) {
        return aliKj1I.zzC()[i10];
    }

    public static /* synthetic */ void zzn(AliKj1I aliKj1I, int i10, Object obj) {
        aliKj1I.zzC()[i10] = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzv() {
        return (1 << (this.zzf & 31)) - 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int zzw(Object obj) {
        if (zzr()) {
            return -1;
        }
        int iEszJ2B0a = GMtmhHQ.eszJ2B0a(obj);
        int iZzv = zzv();
        Object obj2 = this.zze;
        Objects.requireNonNull(obj2);
        int iELbhX59K = ItX6BnZf.eLbhX59K(obj2, iEszJ2B0a & iZzv);
        if (iELbhX59K != 0) {
            int i10 = ~iZzv;
            int i11 = iEszJ2B0a & i10;
            do {
                int i12 = iELbhX59K - 1;
                int i13 = zzA()[i12];
                if ((i13 & i10) == i11 && HNT2T7wl.eszJ2B0a(obj, zzB()[i12])) {
                    return i12;
                }
                iELbhX59K = i13 & iZzv;
            } while (iELbhX59K != 0);
        }
        return -1;
    }

    private final int zzx(int i10, int i11, int i12, int i13) {
        int i14 = i11 - 1;
        Object objZDWsfFRp = ItX6BnZf.zDWsfFRp(i11);
        if (i13 != 0) {
            ItX6BnZf.ivfTYNl(objZDWsfFRp, i12 & i14, i13 + 1);
        }
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        int[] iArrZzA = zzA();
        for (int i15 = 0; i15 <= i10; i15++) {
            int iELbhX59K = ItX6BnZf.eLbhX59K(obj, i15);
            while (iELbhX59K != 0) {
                int i16 = iELbhX59K - 1;
                int i17 = iArrZzA[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int iELbhX59K2 = ItX6BnZf.eLbhX59K(objZDWsfFRp, i19);
                ItX6BnZf.ivfTYNl(objZDWsfFRp, i19, iELbhX59K);
                iArrZzA[i16] = ((~i14) & i18) | (iELbhX59K2 & i14);
                iELbhX59K = i17 & i10;
            }
        }
        this.zze = objZDWsfFRp;
        zzz(i14);
        return i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzy(Object obj) {
        if (!zzr()) {
            int iZzv = zzv();
            Object obj2 = this.zze;
            Objects.requireNonNull(obj2);
            int iAXYSYCVY = ItX6BnZf.aXYSYCVY(obj, null, iZzv, obj2, zzA(), zzB(), null);
            if (iAXYSYCVY != -1) {
                Object obj3 = zzC()[iAXYSYCVY];
                zzq(iAXYSYCVY, iZzv);
                this.zzg--;
                zzo();
                return obj3;
            }
        }
        return zzd;
    }

    private final void zzz(int i10) {
        this.zzf = ((32 - Integer.numberOfLeadingZeros(i10)) & 31) | (this.zzf & (-32));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (zzr()) {
            return;
        }
        zzo();
        Map mapZzl = zzl();
        if (mapZzl != null) {
            this.zzf = ZIAa4n.eszJ2B0a(size(), 3, 1073741823);
            mapZzl.clear();
            this.zze = null;
            this.zzg = 0;
            return;
        }
        Arrays.fill(zzB(), 0, this.zzg, (Object) null);
        Arrays.fill(zzC(), 0, this.zzg, (Object) null);
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(zzA(), 0, this.zzg, 0);
        this.zzg = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.containsKey(obj);
        }
        return zzw(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.zzg; i10++) {
            if (HNT2T7wl.eszJ2B0a(obj, zzC()[i10])) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        Set set = this.zzi;
        if (set != null) {
            return set;
        }
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(this);
        this.zzi = jg4Z0Io9;
        return jg4Z0Io9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.get(obj);
        }
        int iZzw = zzw(obj);
        if (iZzw == -1) {
            return null;
        }
        return zzC()[iZzw];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        Set set = this.zzh;
        if (set != null) {
            return set;
        }
        LksRT6 lksRT6 = new LksRT6(this);
        this.zzh = lksRT6;
        return lksRT6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i10;
        if (zzr()) {
            Do6pME6L.zDWsfFRp(zzr(), "Arrays already allocated");
            int i11 = this.zzf;
            int iMax = Math.max(i11 + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.zze = ItX6BnZf.zDWsfFRp(iMax2);
            zzz(iMax2 - 1);
            this.zza = new int[i11];
            this.zzb = new Object[i11];
            this.zzc = new Object[i11];
        }
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.put(obj, obj2);
        }
        int[] iArrZzA = zzA();
        Object[] objArrZzB = zzB();
        Object[] objArrZzC = zzC();
        int i12 = this.zzg;
        int i13 = i12 + 1;
        int iEszJ2B0a = GMtmhHQ.eszJ2B0a(obj);
        int iZzv = zzv();
        int i14 = iEszJ2B0a & iZzv;
        Object obj3 = this.zze;
        Objects.requireNonNull(obj3);
        int iELbhX59K = ItX6BnZf.eLbhX59K(obj3, i14);
        if (iELbhX59K == 0) {
            if (i13 > iZzv) {
                iZzv = zzx(iZzv, ItX6BnZf.eszJ2B0a(iZzv), iEszJ2B0a, i12);
            } else {
                Object obj4 = this.zze;
                Objects.requireNonNull(obj4);
                ItX6BnZf.ivfTYNl(obj4, i14, i13);
            }
            i10 = 1;
        } else {
            int i15 = ~iZzv;
            int i16 = iEszJ2B0a & i15;
            int i17 = 0;
            while (true) {
                int i18 = iELbhX59K - 1;
                int i19 = iArrZzA[i18];
                i10 = 1;
                int i20 = i19 & i15;
                if (i20 == i16 && HNT2T7wl.eszJ2B0a(obj, objArrZzB[i18])) {
                    Object obj5 = objArrZzC[i18];
                    objArrZzC[i18] = obj2;
                    return obj5;
                }
                int i21 = i19 & iZzv;
                i17++;
                if (i21 == 0) {
                    if (i17 < 9) {
                        if (i13 <= iZzv) {
                            iArrZzA[i18] = (i13 & iZzv) | i20;
                            break;
                        }
                        iZzv = zzx(iZzv, ItX6BnZf.eszJ2B0a(iZzv), iEszJ2B0a, i12);
                        break;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(zzv() + 1, 1.0f);
                    int iZze = zze();
                    while (iZze >= 0) {
                        linkedHashMap.put(zzB()[iZze], zzC()[iZze]);
                        iZze = zzf(iZze);
                    }
                    this.zze = linkedHashMap;
                    this.zza = null;
                    this.zzb = null;
                    this.zzc = null;
                    zzo();
                    return linkedHashMap.put(obj, obj2);
                }
                iELbhX59K = i21;
            }
        }
        int length = zzA().length;
        if (i13 > length) {
            int i22 = i10;
            int iMin = Math.min(1073741823, (Math.max(i22, length >>> 1) + length) | i22);
            if (iMin != length) {
                this.zza = Arrays.copyOf(zzA(), iMin);
                this.zzb = Arrays.copyOf(zzB(), iMin);
                this.zzc = Arrays.copyOf(zzC(), iMin);
            }
        }
        zzA()[i12] = (~iZzv) & iEszJ2B0a;
        zzB()[i12] = obj;
        zzC()[i12] = obj2;
        this.zzg = i13;
        zzo();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapZzl = zzl();
        if (mapZzl != null) {
            return mapZzl.remove(obj);
        }
        Object objZzy = zzy(obj);
        if (objZzy == zzd) {
            return null;
        }
        return objZzy;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapZzl = zzl();
        return mapZzl != null ? mapZzl.size() : this.zzg;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        Collection collection = this.zzj;
        if (collection != null) {
            return collection;
        }
        IMpOqqn iMpOqqn = new IMpOqqn(this);
        this.zzj = iMpOqqn;
        return iMpOqqn;
    }

    public final int zze() {
        return isEmpty() ? -1 : 0;
    }

    public final int zzf(int i10) {
        int i11 = i10 + 1;
        if (i11 < this.zzg) {
            return i11;
        }
        return -1;
    }

    public final Map zzl() {
        Object obj = this.zze;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void zzo() {
        this.zzf += 32;
    }

    public final void zzp(int i10) {
        this.zzf = ZIAa4n.eszJ2B0a(i10, 1, 1073741823);
    }

    public final void zzq(int i10, int i11) {
        Object obj = this.zze;
        Objects.requireNonNull(obj);
        int[] iArrZzA = zzA();
        Object[] objArrZzB = zzB();
        Object[] objArrZzC = zzC();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            objArrZzB[i10] = null;
            objArrZzC[i10] = null;
            iArrZzA[i10] = 0;
            return;
        }
        int i13 = i10 + 1;
        Object obj2 = objArrZzB[i12];
        objArrZzB[i10] = obj2;
        objArrZzC[i10] = objArrZzC[i12];
        objArrZzB[i12] = null;
        objArrZzC[i12] = null;
        iArrZzA[i10] = iArrZzA[i12];
        iArrZzA[i12] = 0;
        int iEszJ2B0a = GMtmhHQ.eszJ2B0a(obj2) & i11;
        int iELbhX59K = ItX6BnZf.eLbhX59K(obj, iEszJ2B0a);
        if (iELbhX59K == size) {
            ItX6BnZf.ivfTYNl(obj, iEszJ2B0a, i13);
            return;
        }
        while (true) {
            int i14 = iELbhX59K - 1;
            int i15 = iArrZzA[i14];
            int i16 = i15 & i11;
            if (i16 == size) {
                iArrZzA[i14] = (i15 & (~i11)) | (i11 & i13);
                return;
            }
            iELbhX59K = i16;
        }
    }

    public final boolean zzr() {
        return this.zze == null;
    }

    public AliKj1I(int i10) {
        zzp(12);
    }
}
