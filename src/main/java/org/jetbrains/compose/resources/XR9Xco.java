package org.jetbrains.compose.resources;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class XR9Xco {
    public final List eszJ2B0a;

    public XR9Xco(List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.eszJ2B0a = items;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XR9Xco) && Intrinsics.areEqual(this.eszJ2B0a, ((XR9Xco) obj).eszJ2B0a);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "Array(items=" + this.eszJ2B0a + ")";
    }
}
