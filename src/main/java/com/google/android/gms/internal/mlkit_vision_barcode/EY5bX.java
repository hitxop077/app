package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EY5bX extends IvVqPzQ {
    public final /* synthetic */ AfGFIA njNibPNp;

    public EY5bX(AfGFIA afGFIA) {
        this.njNibPNp = afGFIA;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.IvVqPzQ
    public final Map aXYSYCVY() {
        return this.njNibPNp;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.IvVqPzQ, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Set setEntrySet = this.njNibPNp.gmzPK.entrySet();
        setEntrySet.getClass();
        try {
            return setEntrySet.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new Qq2TyU2J(this.njNibPNp);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        AfGFIA afGFIA = this.njNibPNp;
        CWlPQz9u.zzr(afGFIA.zYD7SXW6, entry.getKey());
        return true;
    }
}
