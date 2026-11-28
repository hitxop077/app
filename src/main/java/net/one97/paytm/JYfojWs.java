package net.one97.paytm;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class JYfojWs {
    public static final androidx.recyclerview.widget.JQAVH.XbU7b eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.recyclerview.widget.JQAVH.XbU7b {
        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public boolean areItemsTheSame(IWl30kg oldItem, IWl30kg newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.eszJ2B0a(), newItem.eszJ2B0a());
        }

        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public boolean areContentsTheSame(IWl30kg oldItem, IWl30kg newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    }

    public static final androidx.recyclerview.widget.JQAVH.XbU7b eszJ2B0a() {
        return eszJ2B0a;
    }
}
