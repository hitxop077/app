package com.paytmbank.networkmodule;

import com.android.volley.Header;
import com.android.volley.NetworkResponse;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class B7egvu extends NetworkResponse {
    public final long aXYSYCVY;
    public final InputStream eszJ2B0a;

    public B7egvu(int i10, byte[] bArr, long j10, List list, InputStream inputStream, long j11) {
        super(i10, bArr, false, j10, (List<Header>) list);
        this.eszJ2B0a = inputStream;
        this.aXYSYCVY = j11;
    }
}
