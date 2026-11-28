package net.one97.paytm.profilecard.entity;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public final String eszJ2B0a;

    public MY3jR(String storefrontUiType) {
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.eszJ2B0a = storefrontUiType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    public String toString() {
        return "FlyoutDebugSettings(storefrontUiType=" + this.eszJ2B0a + ")";
    }
}
