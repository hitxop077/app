package cx9d3;

import androidx.compose.ui.JQAVH;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst extends JQAVH.RFQ3AA8 implements MY3jR {
    public Function1 cOkM2;
    public Function1 xnFvJEz;

    public AAnYcst(Function1 function1, Function1 function2) {
        this.xnFvJEz = function1;
        this.cOkM2 = function2;
    }

    public final void aJzbOa5L(Function1 function1) {
        this.cOkM2 = function1;
    }

    @Override // cx9d3.MY3jR
    public boolean gOqrBax(RFQ3AA8 rfq3aa8) {
        Function1 function1 = this.cOkM2;
        if (function1 != null) {
            return ((Boolean) function1.invoke(rfq3aa8)).booleanValue();
        }
        return false;
    }

    public final void mbqfW(Function1 function1) {
        this.xnFvJEz = function1;
    }

    @Override // cx9d3.MY3jR
    public boolean wZvYQ(RFQ3AA8 rfq3aa8) {
        Function1 function1 = this.xnFvJEz;
        if (function1 != null) {
            return ((Boolean) function1.invoke(rfq3aa8)).booleanValue();
        }
        return false;
    }
}
