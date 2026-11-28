package org.jetbrains.compose.resources;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class LksRT6 {
    public final String eszJ2B0a;

    public LksRT6(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.eszJ2B0a = text;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LksRT6) && Intrinsics.areEqual(this.eszJ2B0a, ((LksRT6) obj).eszJ2B0a);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "Value(text=" + this.eszJ2B0a + ")";
    }
}
