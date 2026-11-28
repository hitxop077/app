package com.keyprotectt.plugin;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/keyprotectt/plugin/KeyProtectt;", "", "<init>", "()V", "", "cipherhex", "eszJ2B0a", "(Ljava/lang/String;)Ljava/lang/String;", "decryptNdk", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KeyProtectt {
    public static final KeyProtectt eszJ2B0a = new KeyProtectt();

    static {
        System.loadLibrary("plugin");
    }

    private final native String decryptNdk(String cipherhex);

    public static final String eszJ2B0a(String cipherhex) {
        Intrinsics.checkNotNullParameter(cipherhex, "cipherhex");
        return eszJ2B0a.decryptNdk(cipherhex);
    }
}
