package M8;

import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class X6H9XP extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BankPPSPostTxnViewModelBankPPS f416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BankPPSPostTxnViewModelBankPPS f418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f419d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X6H9XP(BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS, Continuation continuation) {
        super(continuation);
        this.f418c = bankPPSPostTxnViewModelBankPPS;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f417b = obj;
        this.f419d |= Integer.MIN_VALUE;
        return this.f418c.callCheckUserRegisteredOnWhatsAppApi(null, this);
    }
}
