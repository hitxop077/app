package Nd;

import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.RecoUtilsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class HicDZW extends MY3jR {
    public static final int $stable = 8;
    private final Item item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(Item item) {
        super(yc.AAnYcst.LNd998w.PAYMENTNOTIFICATION);
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
    }

    public boolean equals(Object obj) {
        Item item;
        String strUniqueId;
        HicDZW hicDZW = obj instanceof HicDZW ? (HicDZW) obj : null;
        if (hicDZW == null || (item = hicDZW.item) == null || (strUniqueId = RecoUtilsKt.uniqueId(item)) == null) {
            return false;
        }
        return strUniqueId.equals(RecoUtilsKt.uniqueId(this.item));
    }

    public final Item getItem() {
        return this.item;
    }

    public int hashCode() {
        return RecoUtilsKt.uniqueId(this.item).hashCode();
    }
}
