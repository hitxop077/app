package Gf;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR implements IJRDataModel {
    public static final int $stable = 0;
    private final String deeplink;
    private final String label;
    private final String position;
    private final String type;

    public MY3jR(String label, String deeplink, String type, String position) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(position, "position");
        this.label = label;
        this.deeplink = deeplink;
        this.type = type;
        this.position = position;
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = mY3jR.label;
        }
        if ((i10 & 2) != 0) {
            str2 = mY3jR.deeplink;
        }
        if ((i10 & 4) != 0) {
            str3 = mY3jR.type;
        }
        if ((i10 & 8) != 0) {
            str4 = mY3jR.position;
        }
        return mY3jR.copy(str, str2, str3, str4);
    }

    public final String component1() {
        return this.label;
    }

    public final String component2() {
        return this.deeplink;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.position;
    }

    public final MY3jR copy(String label, String deeplink, String type, String position) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(position, "position");
        return new MY3jR(label, deeplink, type, position);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.label, mY3jR.label) && Intrinsics.areEqual(this.deeplink, mY3jR.deeplink) && Intrinsics.areEqual(this.type, mY3jR.type) && Intrinsics.areEqual(this.position, mY3jR.position);
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getPosition() {
        return this.position;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((this.label.hashCode() * 31) + this.deeplink.hashCode()) * 31) + this.type.hashCode()) * 31) + this.position.hashCode();
    }

    public String toString() {
        return "Cta(label=" + this.label + ", deeplink=" + this.deeplink + ", type=" + this.type + ", position=" + this.position + ")";
    }
}
