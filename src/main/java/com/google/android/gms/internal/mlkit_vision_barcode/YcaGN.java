package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class YcaGN extends O0DWnU implements List {
    public final /* synthetic */ CWlPQz9u fdmP9GD;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YcaGN(CWlPQz9u cWlPQz9u, Object obj, List list, O0DWnU o0DWnU) {
        super(cWlPQz9u, obj, list, o0DWnU);
        this.fdmP9GD = cWlPQz9u;
    }

    @Override // java.util.List
    public final void add(int i10, Object obj) {
        zzb();
        boolean zIsEmpty = this.vo5p9AUA.isEmpty();
        ((List) this.vo5p9AUA).add(i10, obj);
        this.fdmP9GD.zzb++;
        if (zIsEmpty) {
            aXYSYCVY();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i10, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.vo5p9AUA).addAll(i10, collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.vo5p9AUA.size();
        this.fdmP9GD.zzb += size2 - size;
        if (size != 0) {
            return zAddAll;
        }
        aXYSYCVY();
        return true;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        zzb();
        return ((List) this.vo5p9AUA).get(i10);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        zzb();
        return ((List) this.vo5p9AUA).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        zzb();
        return ((List) this.vo5p9AUA).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        zzb();
        return new QLaNltKD(this);
    }

    @Override // java.util.List
    public final Object remove(int i10) {
        zzb();
        Object objRemove = ((List) this.vo5p9AUA).remove(i10);
        this.fdmP9GD.zzb--;
        eLbhX59K();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i10, Object obj) {
        zzb();
        return ((List) this.vo5p9AUA).set(i10, obj);
    }

    @Override // java.util.List
    public final List subList(int i10, int i11) {
        zzb();
        List listSubList = ((List) this.vo5p9AUA).subList(i10, i11);
        O0DWnU o0DWnU = this.gmzPK;
        if (o0DWnU == null) {
            o0DWnU = this;
        }
        return this.fdmP9GD.zzm(this.njNibPNp, listSubList, o0DWnU);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i10) {
        zzb();
        return new QLaNltKD(this, i10);
    }
}
