package androidx.compose.ui.input.pointer;

import androidx.compose.ui.platform.TEyEX;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface AAnYcst extends fxz8mb.LNd998w {
    static /* synthetic */ Object m7KrVcu(AAnYcst aAnYcst, Gyx10a gyx10a, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitPointerEvent");
        }
        if ((i10 & 1) != 0) {
            gyx10a = Gyx10a.Main;
        }
        return aAnYcst.iqeJCB(gyx10a, continuation);
    }

    long aXYSYCVY();

    TEyEX getViewConfiguration();

    Object htsFy(long j10, Function2 function2, Continuation continuation);

    Object iqeJCB(Gyx10a gyx10a, Continuation continuation);

    Object pjLCAo(long j10, Function2 function2, Continuation continuation);

    long wzitIAJ8();

    U080F yRR2N();
}
