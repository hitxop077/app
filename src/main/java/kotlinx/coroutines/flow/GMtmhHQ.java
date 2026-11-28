package kotlinx.coroutines.flow;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GMtmhHQ implements Qq2TyU2J, RFQ3AA8, kotlinx.coroutines.flow.internal.NUIvmoc {
    public final /* synthetic */ Qq2TyU2J njNibPNp;
    public final IDClkQ0 vo5p9AUA;

    public GMtmhHQ(Qq2TyU2J qq2TyU2J, IDClkQ0 iDClkQ0) {
        this.njNibPNp = qq2TyU2J;
        this.vo5p9AUA = iDClkQ0;
    }

    @Override // kotlinx.coroutines.flow.Qq2TyU2J, kotlinx.coroutines.flow.HicDZW
    public Object collect(JQAVH jqavh, Continuation continuation) {
        return this.njNibPNp.collect(jqavh, continuation);
    }

    @Override // kotlinx.coroutines.flow.Qq2TyU2J
    public List eszJ2B0a() {
        return this.njNibPNp.eszJ2B0a();
    }

    @Override // kotlinx.coroutines.flow.internal.NUIvmoc
    public HicDZW ivfTYNl(CoroutineContext coroutineContext, int i10, kotlinx.coroutines.channels.MY3jR mY3jR) {
        return RNKsLmd.ivfTYNl(this, coroutineContext, i10, mY3jR);
    }
}
