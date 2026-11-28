package com.google.firebase.perf.util;

import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class VVpVRy {
    public final URL eszJ2B0a;

    public VVpVRy(URL url) {
        this.eszJ2B0a = url;
    }

    public URLConnection eszJ2B0a() {
        return this.eszJ2B0a.openConnection();
    }

    public String toString() {
        return this.eszJ2B0a.toString();
    }
}
