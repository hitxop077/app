package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AfGFIA extends IGmZk {
    public final transient Map gmzPK;
    public final /* synthetic */ CWlPQz9u zYD7SXW6;

    public AfGFIA(CWlPQz9u cWlPQz9u, Map map) {
        this.zYD7SXW6 = cWlPQz9u;
        this.gmzPK = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        CWlPQz9u cWlPQz9u = this.zYD7SXW6;
        if (this.gmzPK == cWlPQz9u.zza) {
            cWlPQz9u.zzs();
        } else {
            HUwff.eszJ2B0a(new Qq2TyU2J(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return FtzTzIH2.aXYSYCVY(this.gmzPK, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.gmzPK.equals(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.IGmZk
    public final Set eszJ2B0a() {
        return new EY5bX(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.gmzPK.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.zYD7SXW6.zzw();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public final Collection get(Object obj) {
        Collection collection = (Collection) FtzTzIH2.eszJ2B0a(this.gmzPK, obj);
        if (collection == null) {
            return null;
        }
        return this.zYD7SXW6.zzd(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.gmzPK.remove(obj);
        if (collection == null) {
            return null;
        }
        Collection collectionZza = this.zYD7SXW6.zza();
        collectionZza.addAll(collection);
        this.zYD7SXW6.zzb -= collection.size();
        collection.clear();
        return collectionZza;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.gmzPK.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.gmzPK.toString();
    }
}
