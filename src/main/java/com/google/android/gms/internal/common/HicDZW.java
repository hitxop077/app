package com.google.android.gms.internal.common;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class HicDZW extends LNd998w implements List, RandomAccess {
    private static final VVpVRy zza = new XbU7b(Lx1jI.zza, 0);
    public static final /* synthetic */ int zzd = 0;

    public static HicDZW zzj() {
        return Lx1jI.zza;
    }

    public static HicDZW zzk(Object obj) {
        Object[] objArr = {obj};
        JQAVH.eszJ2B0a(objArr, 1);
        return zzq(objArr, 1);
    }

    public static HicDZW zzl(Object obj, Object obj2) {
        Object[] objArr = {obj, obj2};
        JQAVH.eszJ2B0a(objArr, 2);
        return zzq(objArr, 2);
    }

    public static HicDZW zzm(Object obj, Object obj2, Object obj3) {
        Object[] objArr = {obj, obj2, obj3};
        JQAVH.eszJ2B0a(objArr, 3);
        return zzq(objArr, 3);
    }

    public static HicDZW zzn(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Object[] objArr = {obj, obj2, obj3, obj4, obj5, obj6};
        JQAVH.eszJ2B0a(objArr, 6);
        return zzq(objArr, 6);
    }

    public static HicDZW zzo(Iterable iterable) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return zzp((Collection) iterable);
        }
        Iterator it2 = iterable.iterator();
        if (!it2.hasNext()) {
            return Lx1jI.zza;
        }
        Object next = it2.next();
        if (!it2.hasNext()) {
            return zzk(next);
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd(4);
        n1vNRFSd.aXYSYCVY(next);
        n1vNRFSd.eLbhX59K(it2);
        return n1vNRFSd.zDWsfFRp();
    }

    public static HicDZW zzp(Collection collection) {
        if (!(collection instanceof LNd998w)) {
            Object[] array = collection.toArray();
            int length = array.length;
            JQAVH.eszJ2B0a(array, length);
            return zzq(array, length);
        }
        HicDZW hicDZWZze = ((LNd998w) collection).zze();
        if (!hicDZWZze.zzf()) {
            return hicDZWZze;
        }
        Object[] array2 = hicDZWZze.toArray();
        return zzq(array2, array2.length);
    }

    public static HicDZW zzq(Object[] objArr, int i10) {
        return i10 == 0 ? Lx1jI.zza : new Lx1jI(objArr, i10);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        List list = (List) obj;
        int size = size();
        if (size != list.size()) {
            return false;
        }
        if (list instanceof RandomAccess) {
            for (int i10 = 0; i10 < size; i10++) {
                if (!Objects.equals(get(i10), list.get(i10))) {
                    return false;
                }
            }
            return true;
        }
        Iterator it2 = iterator();
        Iterator it3 = list.iterator();
        while (it2.hasNext()) {
            if (!it3.hasNext() || !Objects.equals(it2.next(), it3.next())) {
                return false;
            }
        }
        return !it3.hasNext();
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int size = size();
        int iHashCode = 1;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode = (iHashCode * 31) + get(i10).hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (obj.equals(get(i10))) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.common.LNd998w, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    @Deprecated
    public final Object remove(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final Object set(int i10, Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.common.LNd998w
    /* JADX INFO: renamed from: zza */
    public final Bv3FS iterator() {
        return listIterator(0);
    }

    @Override // com.google.android.gms.internal.common.LNd998w
    public int zzg(Object[] objArr, int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i11] = get(i11);
        }
        return size;
    }

    public HicDZW zzh() {
        return size() <= 1 ? this : new W7Cnq5(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public HicDZW subList(int i10, int i11) {
        O5Z56VT6.zDWsfFRp(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == size()) {
            return this;
        }
        return i12 == 0 ? Lx1jI.zza : new GU39Hcg(this, i10, i12);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: zzr, reason: merged with bridge method [inline-methods] */
    public final VVpVRy listIterator(int i10) {
        O5Z56VT6.eLbhX59K(i10, size(), "index");
        return isEmpty() ? zza : new XbU7b(this, i10);
    }

    @Override // com.google.android.gms.internal.common.LNd998w
    @Deprecated
    public final HicDZW zze() {
        return this;
    }
}
