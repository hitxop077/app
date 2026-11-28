package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ItX6BnZf extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public Function3 xnFvJEz;

    public ItX6BnZf(Function3 function3) {
        this.xnFvJEz = function3;
    }

    public final void mbqfW(Function3 function3) {
        this.xnFvJEz = function3;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public O0DWnU osx7Pl0E(QLaNltKD qLaNltKD, QChIE25g qChIE25g, long j10) {
        return (O0DWnU) this.xnFvJEz.invoke(qLaNltKD, qChIE25g, fxz8mb.AAnYcst.eszJ2B0a(j10));
    }

    public String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.xnFvJEz + ')';
    }
}
