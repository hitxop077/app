package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd implements O5Z56VT6 {
    public final Bv3FS eszJ2B0a;

    public N1vNRFSd(Bv3FS directive) {
        Intrinsics.checkNotNullParameter(directive, "directive");
        this.eszJ2B0a = directive;
    }

    @Override // kotlinx.datetime.internal.format.U080F
    public kotlinx.datetime.internal.format.parser.Gyx10a aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    public final Bv3FS eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof N1vNRFSd) && Intrinsics.areEqual(this.eszJ2B0a, ((N1vNRFSd) obj).eszJ2B0a);
    }

    @Override // kotlinx.datetime.internal.format.U080F
    public p530rb.N1vNRFSd eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "BasicFormatStructure(" + this.eszJ2B0a + ')';
    }
}
