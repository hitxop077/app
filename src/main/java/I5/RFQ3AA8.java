package I5;

import android.os.Build;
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
public final class RFQ3AA8 extends SuspendLambda implements Function2 {
    public /* synthetic */ Object zzzipaaa;
    public final /* synthetic */ J5.AAnYcst zzzipaab;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(J5.AAnYcst aAnYcst, Continuation continuation) {
        super(2, continuation);
        this.zzzipaab = aAnYcst;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.zzzipaab, continuation);
        rfq3aa8.zzzipaaa = obj;
        return rfq3aa8;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.zzzipaab, (Continuation) obj2);
        rfq3aa8.zzzipaaa = (List) obj;
        return rfq3aa8.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        List<String> tags = (List) this.zzzipaaa;
        J5.AAnYcst aAnYcst = this.zzzipaab;
        Intrinsics.checkNotNullParameter(tags, "tags");
        ((L5.MY3jR) aAnYcst.aXYSYCVY).getClass();
        String str = Build.TAGS;
        for (String str2 : tags) {
            if (str != null && StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                return new Pair(Boolean.TRUE, str2);
            }
        }
        return new Pair(Boolean.FALSE, "");
    }
}
