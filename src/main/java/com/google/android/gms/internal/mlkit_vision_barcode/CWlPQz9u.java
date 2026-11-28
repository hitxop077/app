package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class CWlPQz9u extends Kuh1mAB7 implements Serializable {
    private final transient Map zza;
    private transient int zzb;

    public CWlPQz9u(Map map) {
        LksRT6.zDWsfFRp(map.isEmpty());
        this.zza = map;
    }

    public static /* bridge */ /* synthetic */ void zzr(CWlPQz9u cWlPQz9u, Object obj) {
        Object objRemove;
        try {
            objRemove = cWlPQz9u.zza.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            objRemove = null;
        }
        Collection collection = (Collection) objRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            cWlPQz9u.zzb -= size;
        }
    }

    public abstract Collection zza();

    public Collection zzb() {
        throw null;
    }

    public Collection zzc(Collection collection) {
        throw null;
    }

    public Collection zzd(Object obj, Collection collection) {
        throw null;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HUx1xD
    public final int zzh() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Kuh1mAB7
    public final Collection zzi() {
        return new FsJiNjAN(this);
    }

    public final Collection zzj(Object obj) {
        Collection collectionZza = (Collection) this.zza.get(obj);
        if (collectionZza == null) {
            collectionZza = zza();
        }
        return zzd(obj, collectionZza);
    }

    public final Collection zzk(Object obj) {
        Collection collection = (Collection) this.zza.remove(obj);
        if (collection == null) {
            return zzb();
        }
        Collection collectionZza = zza();
        collectionZza.addAll(collection);
        this.zzb -= collection.size();
        collection.clear();
        return zzc(collectionZza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Kuh1mAB7
    public final Iterator zzl() {
        return new ZKBAd(this);
    }

    public final List zzm(Object obj, List list, O0DWnU o0DWnU) {
        return list instanceof RandomAccess ? new QChIE25g(this, obj, list, o0DWnU) : new YcaGN(this, obj, list, o0DWnU);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Kuh1mAB7
    public final Map zzo() {
        return new AfGFIA(this, this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Kuh1mAB7
    public final Set zzp() {
        return new UjGBKKw(this, this.zza);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HUx1xD
    public final void zzs() {
        Iterator it2 = this.zza.values().iterator();
        while (it2.hasNext()) {
            ((Collection) it2.next()).clear();
        }
        this.zza.clear();
        this.zzb = 0;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.HUx1xD
    public final boolean zzt(Object obj, Object obj2) {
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
