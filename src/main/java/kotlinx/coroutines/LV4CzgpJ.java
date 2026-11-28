package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LV4CzgpJ extends CancellationException implements ZKBAd {
    public final transient IDClkQ0 coroutine;

    public LV4CzgpJ(String str, IDClkQ0 iDClkQ0) {
        super(str);
        this.coroutine = iDClkQ0;
    }

    @Override // kotlinx.coroutines.ZKBAd
    public LV4CzgpJ createCopy() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        LV4CzgpJ lV4CzgpJ = new LV4CzgpJ(message, this.coroutine);
        lV4CzgpJ.initCause(this);
        return lV4CzgpJ;
    }

    public LV4CzgpJ(String str) {
        this(str, null);
    }
}
