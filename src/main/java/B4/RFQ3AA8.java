package B4;

import D4.GU39Hcg;
import D4.N1vNRFSd;
import D4.XbU7b;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.internal.SfDiffCallback;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 extends SfDiffCallback {
    @Override // net.one97.storefront.client.internal.SfDiffCallback
    public boolean areCustomItemContentSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof N1vNRFSd) && (newItem instanceof N1vNRFSd)) {
            return Intrinsics.areEqual(oldItem, newItem);
        }
        if ((oldItem instanceof XbU7b) && (newItem instanceof XbU7b)) {
            return Intrinsics.areEqual(oldItem, newItem);
        }
        if ((oldItem instanceof GU39Hcg) && (newItem instanceof GU39Hcg)) {
            return Intrinsics.areEqual(oldItem, newItem);
        }
        return false;
    }

    @Override // net.one97.storefront.client.internal.SfDiffCallback
    public boolean areCustomItemSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof N1vNRFSd) && (newItem instanceof N1vNRFSd)) {
            return true;
        }
        if ((oldItem instanceof XbU7b) && (newItem instanceof XbU7b)) {
            return true;
        }
        return (oldItem instanceof GU39Hcg) && (newItem instanceof GU39Hcg);
    }
}
