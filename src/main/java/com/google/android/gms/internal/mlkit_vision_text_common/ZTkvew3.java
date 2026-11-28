package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ZTkvew3 {
    public static List eszJ2B0a(List list, T1nRB t1nRB) {
        return list instanceof RandomAccess ? new FsJiNjAN(list, t1nRB) : new ECK8f(list, t1nRB);
    }
}
