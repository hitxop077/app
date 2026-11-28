package com.google.android.gms.internal.mlkit_vision_common;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JM2ea8B extends D49PXsbM implements Set {
    private transient VGS72NY zza;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return AAnYcst.eszJ2B0a(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.D49PXsbM, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: zzd */
    public abstract RFQ3AA8 iterator();

    public final VGS72NY zzf() {
        VGS72NY vgs72ny = this.zza;
        if (vgs72ny != null) {
            return vgs72ny;
        }
        VGS72NY vgs72nyZzg = zzg();
        this.zza = vgs72nyZzg;
        return vgs72nyZzg;
    }

    public VGS72NY zzg() {
        return VGS72NY.zzg(toArray());
    }
}
