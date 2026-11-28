package Y7;

import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.commontools.utils.BankModulesInitChecksResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class JQAVH extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BankModulesInitChecksResponse f529a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JQAVH(BankModulesInitChecksResponse bankModulesInitChecksResponse, Continuation continuation) {
        super(2, continuation);
        this.f529a = bankModulesInitChecksResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new JQAVH(this.f529a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new JQAVH(this.f529a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        BankAppManager.INSTANCE.aXYSYCVY().checkAndRefreshData$commontools_release(this.f529a);
        return Unit.INSTANCE;
    }
}
