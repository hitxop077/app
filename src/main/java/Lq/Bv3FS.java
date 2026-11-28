package Lq;

import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Bv3FS implements JmXmcSi {
    public final Gyx10a eszJ2B0a;

    public Bv3FS(Gyx10a delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.eszJ2B0a = delegate;
    }

    @Override // Lq.JmXmcSi
    public ArrayDeque aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    @Override // Lq.JmXmcSi
    public boolean eLbhX59K(HttpUrl url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.eszJ2B0a.eLbhX59K(url);
    }

    @Override // Lq.JmXmcSi
    public boolean eszJ2B0a(U080F u080f) {
        return this.eszJ2B0a.eszJ2B0a(u080f);
    }

    @Override // Lq.JmXmcSi
    public boolean isCanceled() {
        return this.eszJ2B0a.isCanceled();
    }

    @Override // Lq.JmXmcSi
    public JmXmcSi.AAnYcst osx7Pl0E() {
        return this.eszJ2B0a.oZ7qYn();
    }

    @Override // Lq.JmXmcSi
    public Address zDWsfFRp() {
        return this.eszJ2B0a.zDWsfFRp();
    }
}
