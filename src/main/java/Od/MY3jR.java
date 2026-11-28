package Od;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR implements RFQ3AA8 {
    public final Map aXYSYCVY;
    public final int eszJ2B0a;

    public MY3jR(int i10, Map actionData) {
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
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
    }

    public final Map eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (Integer.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "HomeActionModel(actionType=" + this.eszJ2B0a + ", actionData=" + this.aXYSYCVY + ")";
    }
}
