package p158f4;

import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.menusheet.model.SFMenuModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final SFMenuModel eszJ2B0a;

    public MY3jR(SFMenuModel menuModel) {
        Intrinsics.checkNotNullParameter(menuModel, "menuModel");
        this.eszJ2B0a = menuModel;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
    }

    public final SFMenuModel eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "KebabMenuState(menuModel=" + this.eszJ2B0a + ")";
    }
}
