package com.google.android.gms.internal.mlkit_common;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class JQAVH extends RFQ3AA8 implements Set {
    private transient XbU7b zza;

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
        return NUIvmoc.eszJ2B0a(this);
    }

    @Override // com.google.android.gms.internal.mlkit_common.RFQ3AA8, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: zzd */
    public abstract O5Z56VT6 iterator();

    public final XbU7b zzf() {
        XbU7b xbU7b = this.zza;
        if (xbU7b != null) {
            return xbU7b;
        }
        XbU7b xbU7bZzg = zzg();
        this.zza = xbU7bZzg;
        return xbU7bZzg;
    }

    public XbU7b zzg() {
        Object[] array = toArray();
        int i10 = XbU7b.zzd;
        return XbU7b.zzg(array, array.length);
    }
}
