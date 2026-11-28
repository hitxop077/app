package p186g2;

import B2.LNd998w;
import B2.MY3jR;
import B2.XbU7b;
import androidx.recyclerview.widget.JQAVH;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class O5Z56VT6 extends JQAVH.XbU7b {
    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(LNd998w oldItem, LNd998w newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        boolean z10 = oldItem instanceof MY3jR;
        if (z10 && (newItem instanceof MY3jR)) {
            return true;
        }
        if ((oldItem instanceof XbU7b) && (newItem instanceof XbU7b)) {
            return Intrinsics.areEqual(((XbU7b) oldItem).rtsRj(), ((XbU7b) newItem).rtsRj());
        }
        if (z10 && (newItem instanceof MY3jR)) {
            return Intrinsics.areEqual(oldItem, newItem);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(LNd998w oldItem, LNd998w newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof MY3jR) && (newItem instanceof MY3jR)) {
            return true;
        }
        if ((oldItem instanceof XbU7b) && (newItem instanceof XbU7b)) {
            XbU7b xbU7b = (XbU7b) oldItem;
            XbU7b xbU7b2 = (XbU7b) newItem;
            if (Intrinsics.areEqual(xbU7b.zPJpxWz(), xbU7b2.zPJpxWz()) && Intrinsics.areEqual(xbU7b.rtsRj(), xbU7b2.rtsRj()) && Intrinsics.areEqual(xbU7b.qLLw0g(), xbU7b2.qLLw0g()) && Intrinsics.areEqual(xbU7b.uYRSwDm(), xbU7b2.uYRSwDm()) && Intrinsics.areEqual(xbU7b.oZ7qYn(), xbU7b2.oZ7qYn()) && Intrinsics.areEqual(xbU7b.yxejkub(), xbU7b2.yxejkub()) && xbU7b.jAM6dcNA() == xbU7b2.jAM6dcNA() && xbU7b.c1pvtY() == xbU7b2.c1pvtY() && xbU7b.eImdmIyv() == xbU7b2.eImdmIyv() && xbU7b.bsO5Vo() == xbU7b2.bsO5Vo() && xbU7b.nyeBEo() == xbU7b2.nyeBEo() && xbU7b.oyaOvpOs() == xbU7b2.oyaOvpOs() && xbU7b.eTQUrp() == xbU7b2.eTQUrp() && xbU7b.uTIfLNK0() == xbU7b2.uTIfLNK0() && xbU7b.mK94T() == xbU7b2.mK94T() && xbU7b.wtGiK9b() == xbU7b2.wtGiK9b() && xbU7b.n84TFkA9() == xbU7b2.n84TFkA9()) {
                return true;
            }
        }
        return false;
    }
}
