package Y7;

import com.paytmbank.commontools.V;
import com.paytmbank.commontools.modulesmanager.ui.BankModulesManagerActivity;
import com.paytmbank.commontools.utils.BankModulesInitChecksResponse;
import com.paytmbank.commontools.utils.PBLogs;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class VVpVRy extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BankModulesManagerActivity f568a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VVpVRy(BankModulesManagerActivity bankModulesManagerActivity, Continuation continuation) {
        super(2, continuation);
        this.f568a = bankModulesManagerActivity;
    }

    public static final Unit a(BankModulesManagerActivity bankModulesManagerActivity, Jg4Z0Io9 jg4Z0Io9) {
        if (jg4Z0Io9 instanceof Gyx10a) {
            PBLogs.INSTANCE.d("BankModulesManager", "registerObservers:: Success");
            BankModulesInitChecksResponse bankModulesInitChecksResponse = BankModulesManagerActivity.gmzPK;
            if (bankModulesInitChecksResponse != null) {
                bankModulesInitChecksResponse.onSuccess();
            }
            bankModulesManagerActivity.finish();
        } else {
            PBLogs.INSTANCE.d("BankModulesManager", "registerObservers:: else");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VVpVRy(this.f568a, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new VVpVRy(this.f568a, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.lifecycle.AfGFIA afGFIA;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        final BankModulesManagerActivity bankModulesManagerActivity = this.f568a;
        V v10 = bankModulesManagerActivity.vo5p9AUA;
        if (v10 != null && (afGFIA = v10.vo5p9AUA) != null) {
            afGFIA.observe(bankModulesManagerActivity, new SFMiYa(new Function1() { // from class: Y7.Bv3FS
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VVpVRy.a(bankModulesManagerActivity, (Jg4Z0Io9) obj2);
                }
            }));
        }
        return Unit.INSTANCE;
    }
}
