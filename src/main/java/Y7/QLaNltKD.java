package Y7;

import com.paytmbank.commontools.securesharedprefs.BankSharedPrefUtil;
import com.paytmbank.commontools.utils.PBLogs;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class QLaNltKD extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ZTkvew3 f550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f551c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QLaNltKD(ZTkvew3 zTkvew3, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f550b = zTkvew3;
        this.f551c = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QLaNltKD(this.f550b, this.f551c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new QLaNltKD(this.f550b, this.f551c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.f549a;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            Qq2TyU2J qq2TyU2J = this.f550b.eszJ2B0a;
            this.f549a = 1;
            obj = qq2TyU2J.eszJ2B0a(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            PBLogs.INSTANCE.d("AppManagerRepository", "loadAppManagerData: lastFetchResponse = isEmpty");
            List listEszJ2B0a = ZTkvew3.eszJ2B0a();
            QChIE25g.eszJ2B0a("Loading Bank App Manager data from local json", "[isOldUser = " + BankSharedPrefUtil.getBooleanFromPref$default(BankSharedPrefUtil.INSTANCE, "isOldUser", false, 2, null) + "]", "[localJsonSize = " + listEszJ2B0a.size() + "]", null, null, 56);
            this.f551c.invoke(listEszJ2B0a);
        } else {
            PBLogs.INSTANCE.d("AppManagerRepository", "loadAppManagerData: lastFetchResponse = " + list.size());
            QChIE25g.eszJ2B0a("Loading Bank App Manager data from last saved data", "[localCacheListSize = " + list.size(), "[apiLastUpdatedAt = " + BankSharedPrefUtil.getStringFromPref$default(BankSharedPrefUtil.INSTANCE, "apiLastUpdateTime", null, 2, null) + "]", null, null, 56);
            this.f551c.invoke(list);
        }
        return Unit.INSTANCE;
    }
}
