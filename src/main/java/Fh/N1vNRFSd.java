package Fh;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd extends androidx.recyclerview.widget.JQAVH.XbU7b {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(MY3jR oldItem, MY3jR newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        LNd998w lNd998w = oldItem instanceof LNd998w ? (LNd998w) oldItem : null;
        if (lNd998w != null) {
            LNd998w lNd998w2 = newItem instanceof LNd998w ? (LNd998w) newItem : null;
            if (lNd998w2 != null) {
                return Intrinsics.areEqual(lNd998w.dUI84(), lNd998w2.dUI84());
            }
        }
        return oldItem == newItem;
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(MY3jR oldItem, MY3jR newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return Intrinsics.areEqual(oldItem, newItem);
    }
}
