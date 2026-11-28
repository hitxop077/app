package com.google.android.gms.internal.mlkit_vision_text_common;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IGmZk {
    public final Map aXYSYCVY;
    public final I.N1vNRFSd eLbhX59K;
    public final Map eszJ2B0a;

    public IGmZk(Map map, Map map2, I.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = map;
        this.aXYSYCVY = map2;
        this.eLbhX59K = n1vNRFSd;
    }

    public final byte[] eszJ2B0a(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new IvVqPzQ(byteArrayOutputStream, this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K).qLLw0g(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
