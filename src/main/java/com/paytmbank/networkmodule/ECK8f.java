package com.paytmbank.networkmodule;

import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class ECK8f {
    public static HicDZW eszJ2B0a(byte[] bodyBytes, String str) throws Exception {
        Intrinsics.checkNotNullParameter(bodyBytes, "bodyBytes");
        Charset charset = Charsets.UTF_8;
        new String(bodyBytes, charset);
        try {
            String str2 = new String(bodyBytes, charset);
            return new HicDZW(str2, -1L, Long.valueOf(str2.length()));
        } catch (Exception e10) {
            e10.getMessage();
            throw e10;
        }
    }
}
