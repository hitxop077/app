package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VX4rr {
    public final String eszJ2B0a;

    public VX4rr(String str) {
        this.eszJ2B0a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VX4rr) && Intrinsics.areEqual(this.eszJ2B0a, ((VX4rr) obj).eszJ2B0a);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "UrlAnnotation(url=" + this.eszJ2B0a + ')';
    }
}
