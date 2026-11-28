package androidx.paging;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg implements kotlinx.coroutines.flow.JQAVH {
    public final kotlinx.coroutines.channels.H8UuVVi njNibPNp;

    public GU39Hcg(kotlinx.coroutines.channels.H8UuVVi channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.njNibPNp = channel;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public Object emit(Object obj, Continuation continuation) {
        Object objNyeBEo = this.njNibPNp.nyeBEo(obj, continuation);
        return objNyeBEo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNyeBEo : Unit.INSTANCE;
    }
}
