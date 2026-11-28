package com.google.android.gms.internal.fido;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class U080F extends Bv3FS {
    public final Gyx10a gmzPK;

    public U080F(Gyx10a gyx10a, int i10) {
        super(gyx10a.size(), i10);
        this.gmzPK = gyx10a;
    }

    @Override // com.google.android.gms.internal.fido.Bv3FS
    public final Object eszJ2B0a(int i10) {
        return this.gmzPK.get(i10);
    }
}
