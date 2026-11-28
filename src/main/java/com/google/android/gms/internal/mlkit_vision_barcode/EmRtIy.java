package com.google.android.gms.internal.mlkit_vision_barcode;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class EmRtIy implements Mxizm49z {
    public final int eLbhX59K;
    public final OKFkKs zDWsfFRp;

    public EmRtIy(int i10, OKFkKs oKFkKs) {
        this.eLbhX59K = i10;
        this.zDWsfFRp = oKFkKs;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return Mxizm49z.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Mxizm49z)) {
            return false;
        }
        Mxizm49z mxizm49z = (Mxizm49z) obj;
        return this.eLbhX59K == mxizm49z.zza() && this.zDWsfFRp.equals(mxizm49z.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.eLbhX59K ^ 14552422) + (this.zDWsfFRp.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.eLbhX59K + "intEncoding=" + this.zDWsfFRp + ')';
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Mxizm49z
    public final int zza() {
        return this.eLbhX59K;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.Mxizm49z
    public final OKFkKs zzb() {
        return this.zDWsfFRp;
    }
}
