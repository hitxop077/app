package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ItX6BnZf extends RFQ3AA8 implements GMtmhHQ, RandomAccess {
    public static final ItX6BnZf gmzPK;
    public static final GMtmhHQ zYD7SXW6;
    public final List vo5p9AUA;

    static {
        ItX6BnZf itX6BnZf = new ItX6BnZf();
        gmzPK = itX6BnZf;
        itX6BnZf.uTIfLNK0();
        zYD7SXW6 = itX6BnZf;
    }

    public ItX6BnZf() {
        this(10);
    }

    public static String zDWsfFRp(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof HicDZW ? ((HicDZW) obj).toStringUtf8() : IMpOqqn.zPJpxWz((byte[]) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.RFQ3AA8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.RFQ3AA8, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        aXYSYCVY();
        this.vo5p9AUA.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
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

    @Override // com.google.crypto.tink.shaded.protobuf.RFQ3AA8, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GMtmhHQ
    public void fDw2PHn(HicDZW hicDZW) {
        aXYSYCVY();
        this.vo5p9AUA.add(hicDZW);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.RFQ3AA8, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.IMpOqqn.LNd998w
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public ItX6BnZf zPJpxWz(int i10) {
        if (i10 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(this.vo5p9AUA);
        return new ItX6BnZf(arrayList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GMtmhHQ
    public Object jAM6dcNA(int i10) {
        return this.vo5p9AUA.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GMtmhHQ
    public GMtmhHQ mK94T() {
        return rJCQt16() ? new BcXKTU(this) : this;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public String set(int i10, String str) {
        aXYSYCVY();
        return zDWsfFRp(this.vo5p9AUA.set(i10, str));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.RFQ3AA8, com.google.crypto.tink.shaded.protobuf.IMpOqqn.LNd998w
    public /* bridge */ /* synthetic */ boolean rJCQt16() {
        return super.rJCQt16();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.RFQ3AA8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.RFQ3AA8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.vo5p9AUA.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.GMtmhHQ
    public List uYRSwDm() {
        return Collections.unmodifiableList(this.vo5p9AUA);
    }

    public ItX6BnZf(int i10) {
        this(new ArrayList(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.RFQ3AA8, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.RFQ3AA8, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        aXYSYCVY();
        if (collection instanceof GMtmhHQ) {
            collection = ((GMtmhHQ) collection).uYRSwDm();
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
        if (obj instanceof HicDZW) {
            HicDZW hicDZW = (HicDZW) obj;
            String stringUtf8 = hicDZW.toStringUtf8();
            if (hicDZW.isValidUtf8()) {
                this.vo5p9AUA.set(i10, stringUtf8);
            }
            return stringUtf8;
        }
        byte[] bArr = (byte[]) obj;
        String strZPJpxWz = IMpOqqn.zPJpxWz(bArr);
        if (IMpOqqn.dUI84(bArr)) {
            this.vo5p9AUA.set(i10, strZPJpxWz);
        }
        return strZPJpxWz;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.RFQ3AA8, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public ItX6BnZf(ArrayList arrayList) {
        this.vo5p9AUA = arrayList;
    }
}
