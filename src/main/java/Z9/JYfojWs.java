package Z9;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class JYfojWs extends SuspendLambda implements Function2 {
    public final /* synthetic */ int ihueSqAL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JYfojWs(int i10, Continuation continuation) {
        super(2, continuation);
        this.ihueSqAL = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JYfojWs(this.ihueSqAL, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new JYfojWs(this.ihueSqAL, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        if (ANa7XE.hOK23P5()) {
            if (!N5ObrQe.vBdd.contains(Boxing.boxInt(this.ihueSqAL))) {
                CopyOnWriteArrayList copyOnWriteArrayList = N5ObrQe.jN7PT;
                if (copyOnWriteArrayList.contains(Boxing.boxInt(this.ihueSqAL))) {
                    copyOnWriteArrayList.remove(Boxing.boxInt(this.ihueSqAL));
                }
            }
            HashMap<Integer, Response> map = N5ObrQe.vSq6IVW;
            if (map.containsKey(Boxing.boxInt(this.ihueSqAL))) {
                map.remove(Boxing.boxInt(this.ihueSqAL));
                AppProtecttInteractorContract.SdkCallBacks sdkCallBacks = Ncz6mJ.rjljd6i.eszJ2B0a;
                if (sdkCallBacks != null) {
                    sdkCallBacks.safe(map);
                }
            }
        }
        return Unit.INSTANCE;
    }
}
