package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PI2oT3rO extends CancellationException implements ZKBAd {
    private final transient IDClkQ0 _job;

    public PI2oT3rO(String str, Throwable th2, IDClkQ0 iDClkQ0) {
        super(str);
        this._job = iDClkQ0;
        if (th2 != null) {
            initCause(th2);
        }
    }

    @Override // kotlinx.coroutines.ZKBAd
    public PI2oT3rO createCopy() {
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PI2oT3rO)) {
            return false;
        }
        PI2oT3rO pI2oT3rO = (PI2oT3rO) obj;
        return Intrinsics.areEqual(pI2oT3rO.getMessage(), getMessage()) && Intrinsics.areEqual(pI2oT3rO.getJob$kotlinx_coroutines_core(), getJob$kotlinx_coroutines_core()) && Intrinsics.areEqual(pI2oT3rO.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final IDClkQ0 getJob$kotlinx_coroutines_core() {
        IDClkQ0 iDClkQ0 = this._job;
        return iDClkQ0 == null ? F2eIDhA8.njNibPNp : iDClkQ0;
    }

    public int hashCode() {
        String message = getMessage();
        Intrinsics.checkNotNull(message);
        int iHashCode = message.hashCode() * 31;
        IDClkQ0 job$kotlinx_coroutines_core = getJob$kotlinx_coroutines_core();
        int iHashCode2 = (iHashCode + (job$kotlinx_coroutines_core != null ? job$kotlinx_coroutines_core.hashCode() : 0)) * 31;
        Throwable cause = getCause();
        return iHashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + getJob$kotlinx_coroutines_core();
    }
}
