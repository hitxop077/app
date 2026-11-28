package uchv3v;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class I1KGSb0S extends UjGBKKw {
    public final Callable osx7Pl0E;

    public /* synthetic */ I1KGSb0S(Callable callable, byte[] bArr) {
        super(false, 1, 5, null, null, -1L, null);
        this.osx7Pl0E = callable;
    }

    @Override // uchv3v.UjGBKKw
    public final String eszJ2B0a() {
        try {
            return (String) this.osx7Pl0E.call();
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }
}
