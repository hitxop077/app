package fe722t;

import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ANdw3bYe extends SuspendLambda implements Function2 {
    public final /* synthetic */ String IIO011l0l1;
    public final /* synthetic */ List IIllllIO;
    public final /* synthetic */ NUIvmoc O010OlO1O1;
    public /* synthetic */ Object OI0Ol00lIIll;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ANdw3bYe(NUIvmoc nUIvmoc, String str, List list, Continuation continuation) {
        super(2, continuation);
        this.O010OlO1O1 = nUIvmoc;
        this.IIO011l0l1 = str;
        this.IIllllIO = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ANdw3bYe aNdw3bYe = new ANdw3bYe(this.O010OlO1O1, this.IIO011l0l1, this.IIllllIO, continuation);
        aNdw3bYe.OI0Ol00lIIll = obj;
        return aNdw3bYe;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ANdw3bYe) create((androidx.datastore.preferences.core.RFQ3AA8) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        androidx.datastore.preferences.core.RFQ3AA8 rfq3aa8 = (androidx.datastore.preferences.core.RFQ3AA8) this.OI0Ol00lIIll;
        rfq3aa8.zPJpxWz(androidx.datastore.preferences.core.HicDZW.dUI84(this.O010OlO1O1 == NUIvmoc.OI0Ol00lIIll ? JyjRhy.eszJ2B0a() : JyjRhy.uYRSwDm()), this.IIO011l0l1);
        Iterator it2 = this.IIllllIO.iterator();
        while (it2.hasNext()) {
            rfq3aa8.rjljd6i(androidx.datastore.preferences.core.HicDZW.dUI84((String) it2.next()));
        }
        return Unit.INSTANCE;
    }
}
