package p614u3;

import androidx.recyclerview.widget.JQAVH;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class W7Cnq5 extends JQAVH.XbU7b {
    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(MY3jR oldItem, MY3jR newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof MY3jR.C2276MY3jR) && (newItem instanceof MY3jR.C2276MY3jR)) {
            return Intrinsics.areEqual(((MY3jR.C2276MY3jR) oldItem).aXYSYCVY().channelUrl, ((MY3jR.C2276MY3jR) newItem).aXYSYCVY().channelUrl);
        }
        if ((oldItem instanceof MY3jR.AAnYcst) && (newItem instanceof MY3jR.AAnYcst)) {
            return Intrinsics.areEqual(oldItem, newItem);
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.JQAVH.XbU7b
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(MY3jR oldItem, MY3jR newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof MY3jR.C2276MY3jR) && (newItem instanceof MY3jR.C2276MY3jR)) {
            return Intrinsics.areEqual(oldItem, newItem);
        }
        if ((oldItem instanceof MY3jR.AAnYcst) && (newItem instanceof MY3jR.AAnYcst)) {
            return Intrinsics.areEqual(oldItem, newItem);
        }
        return false;
    }
}
