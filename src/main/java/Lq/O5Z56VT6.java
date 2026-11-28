package Lq;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class O5Z56VT6 implements JmXmcSi.AAnYcst {
    public final boolean aXYSYCVY;
    public final U080F eszJ2B0a;

    public O5Z56VT6(U080F connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.eszJ2B0a = connection;
        this.aXYSYCVY = true;
    }

    @Override // Lq.JmXmcSi.AAnYcst
    public U080F aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // Lq.JmXmcSi.AAnYcst
    public /* bridge */ /* synthetic */ JmXmcSi.MY3jR dUI84() {
        return (JmXmcSi.MY3jR) zDWsfFRp();
    }

    @Override // Lq.JmXmcSi.AAnYcst
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public Void cancel() {
        throw new IllegalStateException("unexpected cancel");
    }

    @Override // Lq.JmXmcSi.AAnYcst
    public boolean eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // Lq.JmXmcSi.AAnYcst
    public /* bridge */ /* synthetic */ JmXmcSi.MY3jR ivfTYNl() {
        return (JmXmcSi.MY3jR) osx7Pl0E();
    }

    public final U080F oZ7qYn() {
        return this.eszJ2B0a;
    }

    public Void osx7Pl0E() {
        throw new IllegalStateException("already connected");
    }

    @Override // Lq.JmXmcSi.AAnYcst
    public /* bridge */ /* synthetic */ JmXmcSi.AAnYcst retry() {
        return (JmXmcSi.AAnYcst) rjljd6i();
    }

    public Void rjljd6i() {
        throw new IllegalStateException("unexpected retry");
    }

    public Void zDWsfFRp() {
        throw new IllegalStateException("already connected");
    }
}
