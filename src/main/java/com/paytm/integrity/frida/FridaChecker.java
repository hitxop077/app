package com.paytm.integrity.frida;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0086 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0086 ¢\u0006\u0004\b\u0005\u0010\u0004J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0086 ¢\u0006\u0004\b\u0006\u0010\u0004J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0086 ¢\u0006\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/paytm/integrity/frida/FridaChecker;", "", "", "checkFridaPipes", "()Ljava/lang/String;", "checkFridaThreads", "checkMemoryTampering", "checkFridaWebSocket", "android-module-integrity_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FridaChecker {
    static {
        System.loadLibrary("amplitude_analytics");
    }

    public final native String checkFridaPipes();

    public final native String checkFridaThreads();

    public final native String checkFridaWebSocket();

    public final native String checkMemoryTampering();
}
