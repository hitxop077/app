package Bf;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final byte[] eszJ2B0a;

    public MY3jR(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.eszJ2B0a = bytes;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MY3jR) {
            return Arrays.equals(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }
        return false;
    }

    public final byte[] eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return Arrays.hashCode(this.eszJ2B0a);
    }
}
