package p186g2;

import androidx.recyclerview.widget.JQAVH;
import kotlin.jvm.internal.Intrinsics;
import p217h2.TPlO3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VVpVRy extends JQAVH.XbU7b {
    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(TPlO3 oldItem, TPlO3 newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem.rJCQt16(), newItem.rJCQt16());
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(TPlO3 oldItem, TPlO3 newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem, newItem);
    }
}
