package bb5cu;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public int eszJ2B0a;

    public AAnYcst(int i10) {
        this.eszJ2B0a = i10;
    }

    public final void aXYSYCVY(int i10) {
        this.eszJ2B0a += i10;
    }

    public final void eLbhX59K(int i10) {
        this.eszJ2B0a = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AAnYcst) && this.eszJ2B0a == ((AAnYcst) obj).eszJ2B0a;
    }

    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return Integer.hashCode(this.eszJ2B0a);
    }

    public String toString() {
        return "DeltaCounter(count=" + this.eszJ2B0a + ')';
    }

    public /* synthetic */ AAnYcst(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}
