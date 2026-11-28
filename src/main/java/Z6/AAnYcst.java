package Z6;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final J6.AAnYcst.MY3jR aXYSYCVY;
    public final List eszJ2B0a;

    public AAnYcst(List barcodes, J6.AAnYcst.MY3jR metadata) {
        Intrinsics.checkNotNullParameter(barcodes, "barcodes");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.eszJ2B0a = barcodes;
        this.aXYSYCVY = metadata;
    }

    public final J6.AAnYcst.MY3jR aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
    }

    public final List eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "BarcodeData(barcodes=" + this.eszJ2B0a + ", metadata=" + this.aXYSYCVY + ")";
    }
}
