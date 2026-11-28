package Y7;

import com.paytmbank.commontools.V;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.commontools.utils.PBLogs;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class H8UuVVi extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ V f517a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H8UuVVi(V v10, Continuation continuation) {
        super(2, continuation);
        this.f517a = v10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new H8UuVVi(this.f517a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new H8UuVVi(this.f517a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        this.f517a.njNibPNp.postValue(VI3TfJlk.eszJ2B0a);
        PBLogs.INSTANCE.d("BankModulesManager", "startChecking");
        BankAppManager.INSTANCE.aXYSYCVY().checkAndRefreshData$commontools_release(new XR9Xco(this.f517a));
        return Unit.INSTANCE;
    }
}
