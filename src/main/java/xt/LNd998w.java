package xt;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public interface LNd998w {
    int decode(String str, OutputStream outputStream);

    int decode(byte[] bArr, int i10, int i11, OutputStream outputStream);

    int encode(byte[] bArr, int i10, int i11, OutputStream outputStream);

    int getEncodedLength(int i10);
}
