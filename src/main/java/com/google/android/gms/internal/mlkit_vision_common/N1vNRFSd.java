package com.google.android.gms.internal.mlkit_vision_common;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements JQAVH {
    public final int eLbhX59K;
    public final HicDZW zDWsfFRp;

    public N1vNRFSd(int i10, HicDZW hicDZW) {
        this.eLbhX59K = i10;
        this.zDWsfFRp = hicDZW;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return JQAVH.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JQAVH)) {
            return false;
        }
        JQAVH jqavh = (JQAVH) obj;
        return this.eLbhX59K == jqavh.zza() && this.zDWsfFRp.equals(jqavh.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.eLbhX59K ^ 14552422) + (this.zDWsfFRp.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.eLbhX59K + "intEncoding=" + this.zDWsfFRp + ')';
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.JQAVH
    public final int zza() {
        return this.eLbhX59K;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.JQAVH
    public final HicDZW zzb() {
        return this.zDWsfFRp;
    }
}
