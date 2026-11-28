package M8;

import android.text.TextUtils;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class WGMCB1 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView f413b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WGMCB1(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, Continuation continuation) {
        super(2, continuation);
        this.f413b = bankPPSMTPpsPrimaryCardView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WGMCB1 wgmcb1 = new WGMCB1(this.f413b, continuation);
        wgmcb1.f412a = obj;
        return wgmcb1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        WGMCB1 wgmcb1 = new WGMCB1(this.f413b, (Continuation) obj2);
        wgmcb1.f412a = (kotlinx.coroutines.QLaNltKD) obj;
        return wgmcb1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.f412a;
        BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView = this.f413b;
        int i10 = BankPPSMTPpsPrimaryCardView.lw3QOa;
        String strWtGiK9b = bankPPSMTPpsPrimaryCardView.wtGiK9b();
        if (!TextUtils.isEmpty(strWtGiK9b)) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new Eu8HaRy(this.f413b, strWtGiK9b, null), 2, null);
        }
        return Unit.INSTANCE;
    }
}
