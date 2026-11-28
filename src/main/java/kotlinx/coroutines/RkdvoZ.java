package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class RkdvoZ {
    public static /* synthetic */ H8UuVVi aXYSYCVY(IDClkQ0 iDClkQ0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iDClkQ0 = null;
        }
        return eszJ2B0a(iDClkQ0);
    }

    public static final boolean eLbhX59K(H8UuVVi h8UuVVi, Object obj) {
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(obj);
        return thM432exceptionOrNullimpl == null ? h8UuVVi.uYRSwDm(obj) : h8UuVVi.eszJ2B0a(thM432exceptionOrNullimpl);
    }

    public static final H8UuVVi eszJ2B0a(IDClkQ0 iDClkQ0) {
        return new LksRT6(iDClkQ0);
    }
}
