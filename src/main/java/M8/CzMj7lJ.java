package M8;

import android.content.Context;
import com.paytmbank.ppssdk.R0;
import com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils;
import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class CzMj7lJ extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BankPPSMTPpsPrimaryCardView f279c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CzMj7lJ(String str, Context context, BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, Continuation continuation) {
        super(2, continuation);
        this.f277a = str;
        this.f278b = context;
        this.f279c = bankPPSMTPpsPrimaryCardView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CzMj7lJ(this.f277a, this.f278b, this.f279c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CzMj7lJ) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        String paymentSuccessAudioFile = this.f277a;
        if (paymentSuccessAudioFile == null) {
            paymentSuccessAudioFile = BankPPSMtPPSGTMHelper.INSTANCE.getPaymentSuccessAudioFile();
        }
        BankPPSFileDownloadUtils bankPPSFileDownloadUtils = BankPPSFileDownloadUtils.INSTANCE;
        Context applicationContext = this.f278b.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (!bankPPSFileDownloadUtils.fileExists(applicationContext, paymentSuccessAudioFile)) {
            BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView = this.f279c;
            if (bankPPSMTPpsPrimaryCardView.ca3iT != null) {
                R0.n40GqHTQ(this.f278b, bankPPSMTPpsPrimaryCardView.zigsCJW);
            }
            EfnyevO.eszJ2B0a(this.f278b, "Primary Card View:: playSound(context, fileUrl) :: file not exist");
            BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView2 = this.f279c;
            Context context = this.f278b;
            bankPPSMTPpsPrimaryCardView2.getClass();
            BankPPSMTPpsPrimaryCardView.qLLw0g(context);
            return Boxing.boxBoolean(false);
        }
        try {
            BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView3 = this.f279c;
            Context applicationContext2 = this.f278b.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            String filePath = bankPPSFileDownloadUtils.getFilePath(applicationContext2, paymentSuccessAudioFile);
            int i10 = BankPPSMTPpsPrimaryCardView.lw3QOa;
            bankPPSMTPpsPrimaryCardView3.mK94T(filePath);
            return Boxing.boxBoolean(true);
        } catch (Exception e10) {
            e10.printStackTrace();
            BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView4 = this.f279c;
            if (bankPPSMTPpsPrimaryCardView4.ca3iT != null) {
                R0.q621agW(this.f278b, bankPPSMTPpsPrimaryCardView4.zigsCJW, "Exception in downloaded sound: " + e10.getMessage());
            }
            BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView5 = this.f279c;
            Context context2 = this.f278b;
            bankPPSMTPpsPrimaryCardView5.getClass();
            BankPPSMTPpsPrimaryCardView.qLLw0g(context2);
            return Boxing.boxBoolean(false);
        }
    }
}
