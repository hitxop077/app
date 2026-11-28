package com.google.zxing;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk {
    public final byte[] aXYSYCVY;
    public final long dUI84;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final MY3jR ivfTYNl;
    public Map osx7Pl0E;
    public NUIvmoc[] zDWsfFRp;

    public VI3TfJlk(String str, byte[] bArr, NUIvmoc[] nUIvmocArr, MY3jR mY3jR) {
        this(str, bArr, nUIvmocArr, mY3jR, System.currentTimeMillis());
    }

    public MY3jR aXYSYCVY() {
        return this.ivfTYNl;
    }

    public void dUI84(Map map) {
        if (map != null) {
            Map map2 = this.osx7Pl0E;
            if (map2 == null) {
                this.osx7Pl0E = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    public byte[] eLbhX59K() {
        return this.aXYSYCVY;
    }

    public void eszJ2B0a(NUIvmoc[] nUIvmocArr) {
        NUIvmoc[] nUIvmocArr2 = this.zDWsfFRp;
        if (nUIvmocArr2 == null) {
            this.zDWsfFRp = nUIvmocArr;
            return;
        }
        if (nUIvmocArr == null || nUIvmocArr.length <= 0) {
            return;
        }
        NUIvmoc[] nUIvmocArr3 = new NUIvmoc[nUIvmocArr2.length + nUIvmocArr.length];
        System.arraycopy(nUIvmocArr2, 0, nUIvmocArr3, 0, nUIvmocArr2.length);
        System.arraycopy(nUIvmocArr, 0, nUIvmocArr3, nUIvmocArr2.length, nUIvmocArr.length);
        this.zDWsfFRp = nUIvmocArr3;
    }

    public NUIvmoc[] ivfTYNl() {
        return this.zDWsfFRp;
    }

    public void oZ7qYn(Gyx10a gyx10a, Object obj) {
        if (this.osx7Pl0E == null) {
            this.osx7Pl0E = new EnumMap(Gyx10a.class);
        }
        this.osx7Pl0E.put(gyx10a, obj);
    }

    public String osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return this.eszJ2B0a;
    }

    public Map zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public VI3TfJlk(String str, byte[] bArr, NUIvmoc[] nUIvmocArr, MY3jR mY3jR, long j10) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, nUIvmocArr, mY3jR, j10);
    }

    public VI3TfJlk(String str, byte[] bArr, int i10, NUIvmoc[] nUIvmocArr, MY3jR mY3jR, long j10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = bArr;
        this.eLbhX59K = i10;
        this.zDWsfFRp = nUIvmocArr;
        this.ivfTYNl = mY3jR;
        this.osx7Pl0E = null;
        this.dUI84 = j10;
    }
}
