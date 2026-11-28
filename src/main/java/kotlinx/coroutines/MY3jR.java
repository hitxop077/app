package kotlinx.coroutines;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR extends GJpNs6 implements IDClkQ0, Continuation, QLaNltKD {
    public final CoroutineContext gmzPK;

    public MY3jR(CoroutineContext coroutineContext, boolean z10, boolean z11) {
        super(z11);
        if (z10) {
            ax4dV((IDClkQ0) coroutineContext.get(IDClkQ0.eTQUrp));
        }
        this.gmzPK = coroutineContext.plus(this);
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.gmzPK;
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.gmzPK;
    }

    @Override // kotlinx.coroutines.GJpNs6, kotlinx.coroutines.IDClkQ0
    public boolean isActive() {
        return super.isActive();
    }

    public void ixFdeR(Object obj) {
        fIz14cTt(obj);
    }

    @Override // kotlinx.coroutines.GJpNs6
    public final void pfHToxF(Object obj) {
        if (!(obj instanceof AliKj1I)) {
            nCkWf(obj);
        } else {
            AliKj1I aliKj1I = (AliKj1I) obj;
            yeAakhkZ(aliKj1I.eszJ2B0a, aliKj1I.eszJ2B0a());
        }
    }

    @Override // kotlinx.coroutines.GJpNs6
    public String pv6OM() {
        String strDUI84 = RNKsLmd.dUI84(this.gmzPK);
        if (strDUI84 == null) {
            return super.pv6OM();
        }
        return Typography.quote + strDUI84 + "\":" + super.pv6OM();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Object objSgCXktTD = sgCXktTD(GMtmhHQ.aXYSYCVY(obj));
        if (objSgCXktTD == EfnyevO.aXYSYCVY) {
            return;
        }
        ixFdeR(objSgCXktTD);
    }

    @Override // kotlinx.coroutines.GJpNs6
    public String wZvYQ() {
        return FsJiNjAN.eszJ2B0a(this) + " was cancelled";
    }

    public final void wzitIAJ8(CWlPQz9u cWlPQz9u, Object obj, Function2 function2) {
        cWlPQz9u.invoke(function2, obj, this);
    }

    @Override // kotlinx.coroutines.GJpNs6
    public final void zgyCN88q(Throwable th2) {
        UvR31Td.eszJ2B0a(this.gmzPK, th2);
    }

    public void nCkWf(Object obj) {
    }

    public void yeAakhkZ(Throwable th2, boolean z10) {
    }
}
