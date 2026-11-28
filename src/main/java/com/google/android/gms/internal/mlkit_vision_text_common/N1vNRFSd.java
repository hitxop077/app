package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends B7egvu {
    public final transient Map gmzPK;
    public final /* synthetic */ VVpVRy zYD7SXW6;

    public N1vNRFSd(VVpVRy vVpVRy, Map map) {
        this.zYD7SXW6 = vVpVRy;
        this.gmzPK = map;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        VVpVRy vVpVRy = this.zYD7SXW6;
        if (this.gmzPK == vVpVRy.zza) {
            vVpVRy.zzl();
        } else {
            YcaGN.eszJ2B0a(new LNd998w(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return Db8eU7XV.aXYSYCVY(this.gmzPK, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        return this == obj || this.gmzPK.equals(obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.B7egvu
    public final Set eszJ2B0a() {
        return new RFQ3AA8(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        Collection collection = (Collection) Db8eU7XV.eszJ2B0a(this.gmzPK, obj);
        if (collection == null) {
            return null;
        }
        return this.zYD7SXW6.zzb(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.gmzPK.hashCode();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.zYD7SXW6.zzo();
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
