package M8;

import android.content.Context;
import android.text.TextUtils;
import com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils;
import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class M9pTPo extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView f331b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M9pTPo(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, Continuation continuation) {
        super(2, continuation);
        this.f331b = bankPPSMTPpsPrimaryCardView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        M9pTPo m9pTPo = new M9pTPo(this.f331b, continuation);
        m9pTPo.f330a = obj;
        return m9pTPo;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        M9pTPo m9pTPo = new M9pTPo(this.f331b, (Continuation) obj2);
        m9pTPo.f330a = (kotlinx.coroutines.QLaNltKD) obj;
        return m9pTPo.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.f330a;
        String paymentSuccessGreenBgUrl = BankPPSMtPPSGTMHelper.INSTANCE.getPaymentSuccessGreenBgUrl();
        BankPPSFileDownloadUtils bankPPSFileDownloadUtils = BankPPSFileDownloadUtils.INSTANCE;
        Context context = this.f331b.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (bankPPSFileDownloadUtils.fileExists(context, paymentSuccessGreenBgUrl)) {
            String fileTextAsJsonString = bankPPSFileDownloadUtils.getFileTextAsJsonString(this.f331b.getContext(), paymentSuccessGreenBgUrl);
            if (TextUtils.isEmpty(fileTextAsJsonString)) {
                BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView = this.f331b;
                bankPPSMTPpsPrimaryCardView.getClass();
                kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new WGMCB1(bankPPSMTPpsPrimaryCardView, null), 3, null);
            } else {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new ZT9LCB5(this.f331b, fileTextAsJsonString, paymentSuccessGreenBgUrl, null), 2, null);
            }
        } else {
            BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView2 = this.f331b;
            bankPPSMTPpsPrimaryCardView2.getClass();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new WGMCB1(bankPPSMTPpsPrimaryCardView2, null), 3, null);
        }
        return Unit.INSTANCE;
    }
}
