package Od;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst implements RFQ3AA8 {
    public final Map aXYSYCVY;
    public final int eszJ2B0a;

    public AAnYcst(int i10, Map actionData) {
        Intrinsics.checkNotNullParameter(actionData, "actionData");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = actionData;
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.eszJ2B0a == aAnYcst.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY);
    }

    public final Map eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "HomeParentActionModel(actionType=" + this.eszJ2B0a + ", actionData=" + this.aXYSYCVY + ")";
    }
}
