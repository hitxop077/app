package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class EY5bX extends RFQ3AA8 implements Qq2TyU2J, RandomAccess {
    public static final EY5bX gmzPK;
    public static final Qq2TyU2J zYD7SXW6;
    public final List vo5p9AUA;

    static {
        EY5bX eY5bX = new EY5bX();
        gmzPK = eY5bX;
        eY5bX.uTIfLNK0();
        zYD7SXW6 = eY5bX;
    }

    public EY5bX() {
        this(10);
    }

    public static String zDWsfFRp(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof GU39Hcg ? ((GU39Hcg) obj).toStringUtf8() : RkdvoZ.rjljd6i((byte[]) obj);
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        aXYSYCVY();
        this.vo5p9AUA.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public String remove(int i10) {
        aXYSYCVY();
        Object objRemove = this.vo5p9AUA.remove(i10);
        ((AbstractList) this).modCount++;
        return zDWsfFRp(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public void add(int i10, String str) {
        aXYSYCVY();
        this.vo5p9AUA.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.protobuf.Qq2TyU2J
    public void gOqrBax(GU39Hcg gU39Hcg) {
        aXYSYCVY();
        this.vo5p9AUA.add(gU39Hcg);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.protobuf.RkdvoZ.N1vNRFSd
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public EY5bX zPJpxWz(int i10) {
        if (i10 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(this.vo5p9AUA);
        return new EY5bX(arrayList);
    }

    @Override // com.google.protobuf.Qq2TyU2J
    public Object jAM6dcNA(int i10) {
        return this.vo5p9AUA.get(i10);
    }

    @Override // com.google.protobuf.Qq2TyU2J
    public Qq2TyU2J mK94T() {
        return rJCQt16() ? new FjjWA4N(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public String set(int i10, String str) {
        aXYSYCVY();
        return zDWsfFRp(this.vo5p9AUA.set(i10, str));
    }

    @Override // com.google.protobuf.RFQ3AA8, com.google.protobuf.RkdvoZ.N1vNRFSd
    public /* bridge */ /* synthetic */ boolean rJCQt16() {
        return super.rJCQt16();
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.vo5p9AUA.size();
    }

    @Override // com.google.protobuf.Qq2TyU2J
    public List uYRSwDm() {
        return Collections.unmodifiableList(this.vo5p9AUA);
    }

    public EY5bX(int i10) {
        this(new ArrayList(i10));
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        aXYSYCVY();
        if (collection instanceof Qq2TyU2J) {
            collection = ((Qq2TyU2J) collection).uYRSwDm();
        }
        boolean zAddAll = this.vo5p9AUA.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i10) {
        Object obj = this.vo5p9AUA.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof GU39Hcg) {
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            String stringUtf8 = gU39Hcg.toStringUtf8();
            if (gU39Hcg.isValidUtf8()) {
                this.vo5p9AUA.set(i10, stringUtf8);
            }
            return stringUtf8;
        }
        byte[] bArr = (byte[]) obj;
        String strRjljd6i = RkdvoZ.rjljd6i(bArr);
        if (RkdvoZ.dUI84(bArr)) {
            this.vo5p9AUA.set(i10, strRjljd6i);
        }
        return strRjljd6i;
    }

    @Override // com.google.protobuf.RFQ3AA8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public EY5bX(ArrayList arrayList) {
        this.vo5p9AUA = arrayList;
    }
}
