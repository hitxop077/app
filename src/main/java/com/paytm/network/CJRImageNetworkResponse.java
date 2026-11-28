package com.paytm.network;

import com.android.volley.Header;
import com.android.volley.NetworkResponse;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class CJRImageNetworkResponse extends NetworkResponse {
    long contentLength;
    InputStream inputStream;

    public CJRImageNetworkResponse(int i10, byte[] bArr, boolean z10, long j10, List<Header> list, InputStream inputStream, long j11) {
        super(i10, bArr, z10, j10, list);
        this.inputStream = inputStream;
        this.contentLength = j11;
    }
}
