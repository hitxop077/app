package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class O0DWnU extends AbstractCollection {
    public final O0DWnU gmzPK;
    public final Object njNibPNp;
    public Collection vo5p9AUA;
    public final /* synthetic */ CWlPQz9u xINpNt2d;
    public final Collection zYD7SXW6;

    public O0DWnU(CWlPQz9u cWlPQz9u, Object obj, Collection collection, O0DWnU o0DWnU) {
        this.xINpNt2d = cWlPQz9u;
        this.njNibPNp = obj;
        this.vo5p9AUA = collection;
        this.gmzPK = o0DWnU;
        this.zYD7SXW6 = o0DWnU == null ? null : o0DWnU.vo5p9AUA;
    }

    public final void aXYSYCVY() {
        O0DWnU o0DWnU = this.gmzPK;
        if (o0DWnU != null) {
            o0DWnU.aXYSYCVY();
            return;
        }
        CWlPQz9u cWlPQz9u = this.xINpNt2d;
        cWlPQz9u.zza.put(this.njNibPNp, this.vo5p9AUA);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        zzb();
        boolean zIsEmpty = this.vo5p9AUA.isEmpty();
        boolean zAdd = this.vo5p9AUA.add(obj);
        if (zAdd) {
            this.xINpNt2d.zzb++;
            if (zIsEmpty) {
                aXYSYCVY();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.vo5p9AUA.addAll(collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.vo5p9AUA.size();
        this.xINpNt2d.zzb += size2 - size;
        if (size != 0) {
            return zAddAll;
        }
        aXYSYCVY();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.vo5p9AUA.clear();
        this.xINpNt2d.zzb -= size;
        eLbhX59K();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        zzb();
        return this.vo5p9AUA.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        zzb();
        return this.vo5p9AUA.containsAll(collection);
    }

    public final void eLbhX59K() {
        O0DWnU o0DWnU = this.gmzPK;
        if (o0DWnU != null) {
            o0DWnU.eLbhX59K();
        } else if (this.vo5p9AUA.isEmpty()) {
            CWlPQz9u cWlPQz9u = this.xINpNt2d;
            cWlPQz9u.zza.remove(this.njNibPNp);
        }
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        zzb();
        return this.vo5p9AUA.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        zzb();
        return this.vo5p9AUA.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzb();
        return new UvR31Td(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        zzb();
        boolean zRemove = this.vo5p9AUA.remove(obj);
        if (zRemove) {
            this.xINpNt2d.zzb--;
            eLbhX59K();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.vo5p9AUA.removeAll(collection);
        if (zRemoveAll) {
            int size2 = this.vo5p9AUA.size();
            this.xINpNt2d.zzb += size2 - size;
            eLbhX59K();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.vo5p9AUA.retainAll(collection);
        if (zRetainAll) {
            int size2 = this.vo5p9AUA.size();
            this.xINpNt2d.zzb += size2 - size;
            eLbhX59K();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        zzb();
        return this.vo5p9AUA.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        zzb();
        return this.vo5p9AUA.toString();
    }

    public final void zzb() {
        O0DWnU o0DWnU = this.gmzPK;
        if (o0DWnU != null) {
            o0DWnU.zzb();
            O0DWnU o0DWnU2 = this.gmzPK;
            if (o0DWnU2.vo5p9AUA != this.zYD7SXW6) {
                throw new ConcurrentModificationException();
            }
            return;
        }
        if (this.vo5p9AUA.isEmpty()) {
            CWlPQz9u cWlPQz9u = this.xINpNt2d;
            Collection collection = (Collection) cWlPQz9u.zza.get(this.njNibPNp);
            if (collection != null) {
                this.vo5p9AUA = collection;
            }
        }
    }
}
