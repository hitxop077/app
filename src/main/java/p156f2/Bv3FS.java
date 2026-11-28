package p156f2;

import androidx.recyclerview.widget.JQAVH;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Bv3FS extends JQAVH.XbU7b {
    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    public boolean areContentsTheSame(Item oldItem, Item newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem.getmName(), newItem.getmName()) && Intrinsics.areEqual(oldItem.getMUrl(), newItem.getMUrl()) && Intrinsics.areEqual(oldItem.getIconUrl(), newItem.getIconUrl());
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    public boolean areItemsTheSame(Item oldItem, Item newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem.getmItemId(), newItem.getmItemId());
    }
}
