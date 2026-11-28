package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ER8B1J implements LNzHhbfh {
    public abstract /* synthetic */ Object clone();

    @Override // com.google.android.gms.internal.measurement.LNzHhbfh
    public final /* synthetic */ LNzHhbfh fIz14cTt(byte[] bArr, ZNtCTIY zNtCTIY) {
        return osx7Pl0E(bArr, 0, bArr.length, zNtCTIY);
    }

    public abstract ER8B1J ivfTYNl(byte[] bArr, int i10, int i11);

    public abstract ER8B1J osx7Pl0E(byte[] bArr, int i10, int i11, ZNtCTIY zNtCTIY);

    @Override // com.google.android.gms.internal.measurement.LNzHhbfh
    public final /* synthetic */ LNzHhbfh vY04b(byte[] bArr) {
        return ivfTYNl(bArr, 0, bArr.length);
    }
}
