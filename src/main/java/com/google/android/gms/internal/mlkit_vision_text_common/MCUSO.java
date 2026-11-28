package com.google.android.gms.internal.mlkit_vision_text_common;

import java.io.OutputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MCUSO extends OutputStream {
    public long njNibPNp = 0;

    public final long eszJ2B0a() {
        return this.njNibPNp;
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        this.njNibPNp++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.njNibPNp += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        int length;
        int i12;
        if (i10 >= 0 && i10 <= (length = bArr.length) && i11 >= 0 && (i12 = i10 + i11) <= length && i12 >= 0) {
            this.njNibPNp += (long) i11;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
