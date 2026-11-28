package I5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Jg4Z0Io9 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object zzzipaaa;
    public final /* synthetic */ J5.AAnYcst zzzipaab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jg4Z0Io9(J5.AAnYcst aAnYcst, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = aAnYcst;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(this.zzzipaab, continuation);
        jg4Z0Io9.zzzipaaa = obj;
        return jg4Z0Io9;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(this.zzzipaab, (Continuation) obj2);
        jg4Z0Io9.zzzipaaa = (List) obj;
        return jg4Z0Io9.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        List<String> blockedPackages = (List) this.zzzipaaa;
        Intrinsics.checkNotNullParameter(blockedPackages, "blockedPackages");
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/self/maps"));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                for (String str : blockedPackages) {
                    if (StringsKt.contains((CharSequence) line, (CharSequence) str, true)) {
                        return new Pair(Boolean.TRUE, str);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return new Pair(Boolean.FALSE, "");
    }
}
