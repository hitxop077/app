package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class F2eIDhA8 extends AbstractCoroutineContextElement implements IDClkQ0 {
    public static final F2eIDhA8 njNibPNp = new F2eIDhA8();

    public F2eIDhA8() {
        super(IDClkQ0.eTQUrp);
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public JmXmcSi bsO5Vo(XR9Xco xR9Xco) {
        return CadWAic.njNibPNp;
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public CancellationException eTQUrp() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public Sequence getChildren() {
        return SequencesKt.emptySequence();
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public boolean isActive() {
        return true;
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public boolean isCancelled() {
        return false;
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public IJQvNt mK94T(boolean z10, boolean z11, Function1 function1) {
        return CadWAic.njNibPNp;
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public IJQvNt q1ORKN(Function1 function1) {
        return CadWAic.njNibPNp;
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public Object rrOpSI(Continuation continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public kotlinx.coroutines.selects.N1vNRFSd rtsRj() {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public boolean start() {
        return false;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public boolean yxejkub() {
        return false;
    }

    @Override // kotlinx.coroutines.IDClkQ0
    public void dUI84(CancellationException cancellationException) {
    }
}
