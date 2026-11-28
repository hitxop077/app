package kotlinx.coroutines.channels;

import java.util.concurrent.CancellationException;
import kotlinx.coroutines.AjKBk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class SFMiYa {
    public static final void eszJ2B0a(XR9Xco xR9Xco, Throwable th2) {
        CancellationException cancellationExceptionEszJ2B0a = null;
        if (th2 != null) {
            cancellationExceptionEszJ2B0a = th2 instanceof CancellationException ? (CancellationException) th2 : null;
            if (cancellationExceptionEszJ2B0a == null) {
                cancellationExceptionEszJ2B0a = AjKBk.eszJ2B0a("Channel was consumed, consumer had failed", th2);
            }
        }
        xR9Xco.dUI84(cancellationExceptionEszJ2B0a);
    }
}
