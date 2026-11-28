package com.google.android.gms.internal.mlkit_vision_text_common;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VVpVRy extends U080F implements Serializable {
    private transient Map zza;
    private transient int zzb;

    public VVpVRy(Map map) {
        if (!map.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.zza = map;
    }

    public static /* bridge */ /* synthetic */ void zzk(VVpVRy vVpVRy, Object obj) {
        Object objRemove;
        Map map = vVpVRy.zza;
        map.getClass();
        try {
            objRemove = map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            vVpVRy.zzb -= size;
        }
    }

    public abstract Collection zza();

    public Collection zzb(Object obj, Collection collection) {
        throw null;
    }

    public final Collection zze(Object obj) {
        Collection collectionZza = (Collection) this.zza.get(obj);
        if (collectionZza == null) {
            collectionZza = zza();
        }
        return zzb(obj, collectionZza);
    }

    public final List zzf(Object obj, List list, JQAVH jqavh) {
        return list instanceof RandomAccess ? new GU39Hcg(this, obj, list, jqavh) : new Bv3FS(this, obj, list, jqavh);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.U080F
    public final Map zzh() {
        return new N1vNRFSd(this, this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.U080F
    public final Set zzi() {
        return new W7Cnq5(this, this.zza);
    }

    public final void zzl() {
        Iterator it2 = this.zza.values().iterator();
        while (it2.hasNext()) {
            ((Collection) it2.next()).clear();
        }
        this.zza.clear();
        this.zzb = 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.TPlO3
    public final boolean zzm(Object obj, Object obj2) {
        Collection collection = (Collection) this.zza.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.zzb++;
            return true;
        }
        Collection collectionZza = zza();
        if (!collectionZza.add(obj2)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.zzb++;
        this.zza.put(obj, collectionZza);
        return true;
    }
}
