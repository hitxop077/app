package C4;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 implements MY3jR {
    public final String eszJ2B0a;

    public RFQ3AA8(String accRefId) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        this.eszJ2B0a = accRefId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RFQ3AA8) && Intrinsics.areEqual(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "SetMPin(accRefId=" + this.eszJ2B0a + ")";
    }
}
