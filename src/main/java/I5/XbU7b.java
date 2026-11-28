package I5;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b extends SuspendLambda implements Function1 {
    public final /* synthetic */ J5.AAnYcst zzzipaaa;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(J5.AAnYcst aAnYcst, Continuation continuation) {
        super(1, continuation);
        this.zzzipaaa = aAnYcst;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new XbU7b(this.zzzipaaa, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new XbU7b(this.zzzipaaa, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Process processExec;
        Pair pair;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"which", p497q7.SFMiYa.BINARY_SU});
            try {
                pair = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null ? new Pair(Boolean.TRUE, "") : new Pair(Boolean.FALSE, "");
            } catch (Throwable unused) {
                try {
                    pair = new Pair(Boolean.FALSE, "");
                    return pair;
                } finally {
                    if (processExec != null) {
                        processExec.destroy();
                    }
                }
            }
        } catch (Throwable unused2) {
            processExec = null;
        }
        return pair;
    }
}
