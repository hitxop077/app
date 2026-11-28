package com.google.android.gms.internal.icing;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CuakH3s9 extends IMpOqqn implements RandomAccess, IJQvNt {
    public static final CuakH3s9 gmzPK;
    public static final IJQvNt zYD7SXW6;
    public final List vo5p9AUA;

    static {
        CuakH3s9 cuakH3s9 = new CuakH3s9(10);
        gmzPK = cuakH3s9;
        cuakH3s9.zzb();
        zYD7SXW6 = cuakH3s9;
    }

    public CuakH3s9(int i10) {
        this.vo5p9AUA = new ArrayList(i10);
    }

    public static String zDWsfFRp(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof UvR31Td ? ((UvR31Td) obj).zzk(TPlO3.eszJ2B0a) : TPlO3.zDWsfFRp((byte[]) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        aXYSYCVY();
        this.vo5p9AUA.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        aXYSYCVY();
        if (collection instanceof IJQvNt) {
            collection = ((IJQvNt) collection).zzh();
        }
        boolean zAddAll = this.vo5p9AUA.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        aXYSYCVY();
        this.vo5p9AUA.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public final String get(int i10) {
        Object obj = this.vo5p9AUA.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof UvR31Td) {
            UvR31Td uvR31Td = (UvR31Td) obj;
            String strZzk = uvR31Td.zzk(TPlO3.eszJ2B0a);
            if (uvR31Td.zzh()) {
                this.vo5p9AUA.set(i10, strZzk);
            }
            return strZzk;
        }
        byte[] bArr = (byte[]) obj;
        String strZDWsfFRp = TPlO3.zDWsfFRp(bArr);
        if (TPlO3.eLbhX59K(bArr)) {
            this.vo5p9AUA.set(i10, strZDWsfFRp);
        }
        return strZDWsfFRp;
    }

    @Override // com.google.android.gms.internal.icing.IJQvNt
    public final IJQvNt oZ7qYn() {
        return zza() ? new B7jyquGm(this) : this;
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        aXYSYCVY();
        Object objRemove = this.vo5p9AUA.remove(i10);
        ((AbstractList) this).modCount++;
        return zDWsfFRp(objRemove);
    }

    @Override // com.google.android.gms.internal.icing.Db8eU7XV
    public final /* bridge */ /* synthetic */ Db8eU7XV rrOpSI(int i10) {
        if (i10 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(this.vo5p9AUA);
        return new CuakH3s9(arrayList);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        aXYSYCVY();
        return zDWsfFRp(this.vo5p9AUA.set(i10, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.vo5p9AUA.size();
    }

    @Override // com.google.android.gms.internal.icing.IJQvNt
    public final List zzh() {
        return Collections.unmodifiableList(this.vo5p9AUA);
    }

    public CuakH3s9(ArrayList arrayList) {
        this.vo5p9AUA = arrayList;
    }

    @Override // com.google.android.gms.internal.icing.IMpOqqn, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
