package androidx.room;

import java.lang.ref.WeakReference;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class D4KLUvX extends NUIvmoc.AAnYcst {
    public final NUIvmoc aXYSYCVY;
    public final WeakReference eLbhX59K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D4KLUvX(NUIvmoc tracker, NUIvmoc.AAnYcst delegate) {
        super(delegate.eszJ2B0a());
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.aXYSYCVY = tracker;
        this.eLbhX59K = new WeakReference(delegate);
    }

    @Override // androidx.room.NUIvmoc.AAnYcst
    public void eLbhX59K(Set tables) {
        Intrinsics.checkNotNullParameter(tables, "tables");
        NUIvmoc.AAnYcst aAnYcst = (NUIvmoc.AAnYcst) this.eLbhX59K.get();
        if (aAnYcst == null) {
            this.aXYSYCVY.nyeBEo(this);
        } else {
            aAnYcst.eLbhX59K(tables);
        }
    }
}
