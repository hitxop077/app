package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZnYtB8l extends AL02fFI {
    public final String eszJ2B0a;

    public ZnYtB8l(String str) {
        super(null);
        this.eszJ2B0a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZnYtB8l) && Intrinsics.areEqual(this.eszJ2B0a, ((ZnYtB8l) obj).eszJ2B0a);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "VerbatimTtsAnnotation(verbatim=" + this.eszJ2B0a + ')';
    }
}
