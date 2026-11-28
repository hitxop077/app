package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class IMpOqqn implements kotlinx.coroutines.flow.JQAVH {
    public final kotlinx.coroutines.channels.H8UuVVi njNibPNp;

    public IMpOqqn(kotlinx.coroutines.channels.H8UuVVi h8UuVVi) {
        this.njNibPNp = h8UuVVi;
    }

    @Override // kotlinx.coroutines.flow.JQAVH
    public Object emit(Object obj, Continuation continuation) {
        Object objNyeBEo = this.njNibPNp.nyeBEo(obj, continuation);
        return objNyeBEo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objNyeBEo : Unit.INSTANCE;
    }
}
