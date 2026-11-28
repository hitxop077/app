package M8;

import android.content.Context;
import com.paytmbank.ppssdk.R0;
import com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils;
import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsMandatePrimaryCardView;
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
public final class XyHtCm extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BankPPSMTPpsMandatePrimaryCardView f433c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XyHtCm(String str, Context context, BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView, Continuation continuation) {
        super(2, continuation);
        this.f431a = str;
        this.f432b = context;
        this.f433c = bankPPSMTPpsMandatePrimaryCardView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new XyHtCm(this.f431a, this.f432b, this.f433c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((XyHtCm) create((kotlinx.coroutines.QLaNltKD) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z10;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        String paymentSuccessAudioFile = this.f431a;
        if (paymentSuccessAudioFile == null) {
            paymentSuccessAudioFile = BankPPSMtPPSGTMHelper.INSTANCE.getPaymentSuccessAudioFile();
        }
        BankPPSFileDownloadUtils bankPPSFileDownloadUtils = BankPPSFileDownloadUtils.INSTANCE;
        Context applicationContext = this.f432b.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (bankPPSFileDownloadUtils.fileExists(applicationContext, paymentSuccessAudioFile)) {
            BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView = this.f433c;
            Context applicationContext2 = this.f432b.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            String filePath = bankPPSFileDownloadUtils.getFilePath(applicationContext2, paymentSuccessAudioFile);
            int i10 = BankPPSMTPpsMandatePrimaryCardView.xnFvJEz;
            bankPPSMTPpsMandatePrimaryCardView.uYRSwDm(filePath);
            z10 = true;
        } else {
            BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView2 = this.f433c;
            if (bankPPSMTPpsMandatePrimaryCardView2.ca3iT != null) {
                R0.n40GqHTQ(this.f432b, bankPPSMTPpsMandatePrimaryCardView2.zigsCJW);
            }
            EfnyevO.eszJ2B0a(this.f432b, "Primary Card View:: playSound(context, fileUrl) :: file not exist");
            z10 = false;
        }
        return Boxing.boxBoolean(z10);
    }
}
