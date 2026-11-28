package com.google.android.gms.internal.mlkit_vision_text_common;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Ctz0A implements ANa7XE {
    public final int eLbhX59K;
    public final LzHtV zDWsfFRp;

    public Ctz0A(int i10, LzHtV lzHtV) {
        this.eLbhX59K = i10;
        this.zDWsfFRp = lzHtV;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return ANa7XE.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ANa7XE)) {
            return false;
        }
        ANa7XE aNa7XE = (ANa7XE) obj;
        return this.eLbhX59K == aNa7XE.zza() && this.zDWsfFRp.equals(aNa7XE.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.eLbhX59K ^ 14552422) + (this.zDWsfFRp.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.eLbhX59K + "intEncoding=" + this.zDWsfFRp + ')';
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.ANa7XE
    public final int zza() {
        return this.eLbhX59K;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.ANa7XE
    public final LzHtV zzb() {
        return this.zDWsfFRp;
    }
}
