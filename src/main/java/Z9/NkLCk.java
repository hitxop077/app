package Z9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NkLCk implements FUFQHvXg {
    public final String eszJ2B0a;

    public NkLCk(String resultInfo) {
        Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
        this.eszJ2B0a = resultInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NkLCk) && Intrinsics.areEqual(this.eszJ2B0a, ((NkLCk) obj).eszJ2B0a);
    }

    public final int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public final String toString() {
        return "Unsafe(resultInfo=" + this.eszJ2B0a + ")";
    }
}
