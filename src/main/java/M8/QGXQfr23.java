package M8;

import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnViewModelBankPPS;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class QGXQfr23 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BankPPSPostTxnViewModelBankPPS f354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BankPPSPostTxnViewModelBankPPS f356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f357d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QGXQfr23(BankPPSPostTxnViewModelBankPPS bankPPSPostTxnViewModelBankPPS, Continuation continuation) {
        super(continuation);
        this.f356c = bankPPSPostTxnViewModelBankPPS;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f355b = obj;
        this.f357d |= Integer.MIN_VALUE;
        return this.f356c.startAnimationFileDownload(this);
    }
}
