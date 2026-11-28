package net.one97.paytm.nativesdk.paymethods.viewmodel;

import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.Utils.UpiUtils;
import net.one97.paytm.nativesdk.paymethods.listeners.FetchPayInstrumentsListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1", f = "LoadingInstrumentSheetViewModel.kt", i = {0}, l = {287, CJRConstants.REQUEST_CODE_UPI_REGISTRATION}, m = "invokeSuspend", n = {"apiCall2"}, s = {"L$0"})
public final class LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LoadingInstrumentSheetViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1(LoadingInstrumentSheetViewModel loadingInstrumentSheetViewModel, Continuation<? super LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1> continuation) {
        super(2, continuation);
        this.this$0 = loadingInstrumentSheetViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(LoadingInstrumentSheetViewModel loadingInstrumentSheetViewModel) {
        if (PaymentModeUtils.isUpiIntentEnabled()) {
            UpiUtils.setLiteAndUpiProfile$default(DirectPaymentBL.getInstance().getUpiProfile(), false, 2, null);
        }
        FetchPayInstrumentsListener fetchPayInstrumentsListener = loadingInstrumentSheetViewModel.mFetchPayInstrumentsListener;
        if (fetchPayInstrumentsListener != null) {
            fetchPayInstrumentsListener.onResponseReceived(DirectPaymentBL.getInstance().getCjPayMethodResponse());
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1 loadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1 = new LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1(this.this$0, continuation);
        loadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1.L$0 = obj;
        return loadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
    
        if (r1.rjljd6i(r11) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L13
            kotlin.ResultKt.throwOnFailure(r12)
            goto L5b
        L13:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1b:
            java.lang.Object r1 = r11.L$0
            kotlinx.coroutines.ZTkvew3 r1 = (kotlinx.coroutines.ZTkvew3) r1
            kotlin.ResultKt.throwOnFailure(r12)
            goto L50
        L23:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.L$0
            r5 = r12
            kotlinx.coroutines.QLaNltKD r5 = (kotlinx.coroutines.QLaNltKD) r5
            net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1$apiCall1$1 r8 = new net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1$apiCall1$1
            net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel r12 = r11.this$0
            r8.<init>(r12, r4)
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            kotlinx.coroutines.ZTkvew3 r12 = kotlinx.coroutines.HicDZW.aXYSYCVY(r5, r6, r7, r8, r9, r10)
            net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1$apiCall2$1 r8 = new net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1$apiCall2$1
            net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel r1 = r11.this$0
            r8.<init>(r1, r4)
            kotlinx.coroutines.ZTkvew3 r1 = kotlinx.coroutines.HicDZW.aXYSYCVY(r5, r6, r7, r8, r9, r10)
            r11.L$0 = r1
            r11.label = r3
            java.lang.Object r12 = r12.rjljd6i(r11)
            if (r12 != r0) goto L50
            goto L5a
        L50:
            r11.L$0 = r4
            r11.label = r2
            java.lang.Object r12 = r1.rjljd6i(r11)
            if (r12 != r0) goto L5b
        L5a:
            return r0
        L5b:
            net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel r12 = r11.this$0
            android.content.Context r12 = r12.getContext()
            java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r12, r0)
            android.app.Activity r12 = (android.app.Activity) r12
            net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel r0 = r11.this$0
            net.one97.paytm.nativesdk.paymethods.viewmodel.N1vNRFSd r1 = new net.one97.paytm.nativesdk.paymethods.viewmodel.N1vNRFSd
            r1.<init>()
            r12.runOnUiThread(r1)
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.paymethods.viewmodel.LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((LoadingInstrumentSheetViewModel$getMappingRequest$1$onResponse$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
