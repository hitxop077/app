package net.one97.paytm.profilecard.entity;

import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public final Item eszJ2B0a;

    public AAnYcst(Item item) {
        this.eszJ2B0a = item;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
    }

    public final Item eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        Item item = this.eszJ2B0a;
        return item != null ? item.hashCode() : super.hashCode();
    }

    public String toString() {
        return "FlyoutHeaderModel(item=" + this.eszJ2B0a + ")";
    }
}
