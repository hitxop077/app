package Z9;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SUkpKn2 {
    public final ArrayList aXYSYCVY;
    public final String eszJ2B0a;

    public SUkpKn2(String str, ArrayList installDetails) {
        Intrinsics.checkNotNullParameter(installDetails, "installDetails");
        this.eszJ2B0a = str;
        this.aXYSYCVY = installDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SUkpKn2)) {
            return false;
        }
        SUkpKn2 sUkpKn2 = (SUkpKn2) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, sUkpKn2.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, sUkpKn2.aXYSYCVY);
    }

    public final int hashCode() {
        String str = this.eszJ2B0a;
        return this.aXYSYCVY.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "InstallInfo(installer=" + this.eszJ2B0a + ", installDetails=" + this.aXYSYCVY + ")";
    }
}
