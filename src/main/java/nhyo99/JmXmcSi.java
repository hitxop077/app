package nhyo99;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class JmXmcSi implements wodoxfe.MY3jR {
    public wodoxfe.MY3jR eszJ2B0a;

    @Override // wodoxfe.MY3jR
    public void accept(Object obj) {
        Intrinsics.checkNotNull(this.eszJ2B0a, "Listener is not set.");
        this.eszJ2B0a.accept(obj);
    }

    public void eszJ2B0a(wodoxfe.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }
}
