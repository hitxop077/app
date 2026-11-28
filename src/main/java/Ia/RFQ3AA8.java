package Ia;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RFQ3AA8 implements AXWzg4r {
    @Override // java.util.concurrent.Future
    public Object get() throws ExecutionException {
        c1pvtY();
        Throwable thOsx7Pl0E = osx7Pl0E();
        if (thOsx7Pl0E == null) {
            return bsO5Vo();
        }
        if (thOsx7Pl0E instanceof CancellationException) {
            throw ((CancellationException) thOsx7Pl0E);
        }
        throw new ExecutionException(thOsx7Pl0E);
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        if (rjljd6i(j10, timeUnit)) {
            Throwable thOsx7Pl0E = osx7Pl0E();
            if (thOsx7Pl0E == null) {
                return bsO5Vo();
            }
            if (thOsx7Pl0E instanceof CancellationException) {
                throw ((CancellationException) thOsx7Pl0E);
            }
            throw new ExecutionException(thOsx7Pl0E);
        }
        throw new TimeoutException("timeout after " + j10 + " " + timeUnit.name().toLowerCase(Locale.ENGLISH));
    }
}
