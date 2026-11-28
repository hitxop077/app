package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class QLaNltKD extends Qq2TyU2J implements Set {
    private transient QChIE25g zza;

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
        return ROakya.eszJ2B0a(this);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.Qq2TyU2J, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: zzd */
    public abstract AjKBk iterator();

    public final QChIE25g zzf() {
        QChIE25g qChIE25g = this.zza;
        if (qChIE25g != null) {
            return qChIE25g;
        }
        QChIE25g qChIE25gZzg = zzg();
        this.zza = qChIE25gZzg;
        return qChIE25gZzg;
    }

    public QChIE25g zzg() {
        Object[] array = toArray();
        int i10 = QChIE25g.zzd;
        return QChIE25g.zzg(array, array.length);
    }
}
