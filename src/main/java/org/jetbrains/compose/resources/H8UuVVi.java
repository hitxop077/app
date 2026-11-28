package org.jetbrains.compose.resources;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class H8UuVVi {
    public final Map eszJ2B0a;

    public H8UuVVi(Map items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.eszJ2B0a = items;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof H8UuVVi) && Intrinsics.areEqual(this.eszJ2B0a, ((H8UuVVi) obj).eszJ2B0a);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "Plurals(items=" + this.eszJ2B0a + ")";
    }
}
