package androidx.compose.ui.focus;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w extends androidx.compose.ui.JQAVH.RFQ3AA8 implements W7Cnq5 {
    public ItX6BnZf cOkM2;
    public Function1 xnFvJEz;

    public LNd998w(Function1 function1) {
        this.xnFvJEz = function1;
    }

    public final void mbqfW(Function1 function1) {
        this.xnFvJEz = function1;
    }

    @Override // androidx.compose.ui.focus.W7Cnq5
    public void o2Yc6s8(ItX6BnZf itX6BnZf) {
        if (Intrinsics.areEqual(this.cOkM2, itX6BnZf)) {
            return;
        }
        this.cOkM2 = itX6BnZf;
        this.xnFvJEz.invoke(itX6BnZf);
    }
}
