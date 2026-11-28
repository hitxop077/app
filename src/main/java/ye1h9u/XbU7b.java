package ye1h9u;

import android.view.KeyEvent;
import androidx.compose.ui.JQAVH;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends JQAVH.RFQ3AA8 implements N1vNRFSd {
    public Function1 cOkM2;
    public Function1 xnFvJEz;

    public XbU7b(Function1 function1, Function1 function2) {
        this.xnFvJEz = function1;
        this.cOkM2 = function2;
    }

    public final void aJzbOa5L(Function1 function1) {
        this.cOkM2 = function1;
    }

    public final void mbqfW(Function1 function1) {
        this.xnFvJEz = function1;
    }

    @Override // ye1h9u.N1vNRFSd
    public boolean oFBLnx7(KeyEvent keyEvent) {
        Function1 function1 = this.cOkM2;
        if (function1 != null) {
            return ((Boolean) function1.invoke(AAnYcst.eszJ2B0a(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // ye1h9u.N1vNRFSd
    public boolean owktvLvb(KeyEvent keyEvent) {
        Function1 function1 = this.xnFvJEz;
        if (function1 != null) {
            return ((Boolean) function1.invoke(AAnYcst.eszJ2B0a(keyEvent))).booleanValue();
        }
        return false;
    }
}
