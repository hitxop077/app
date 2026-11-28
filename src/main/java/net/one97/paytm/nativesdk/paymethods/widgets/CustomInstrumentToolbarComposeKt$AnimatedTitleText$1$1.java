package net.one97.paytm.nativesdk.paymethods.widgets;

import androidx.compose.runtime.FjjWA4N;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.nativesdk.paymethods.model.FeesAndDiscountInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentToolbarComposeKt$AnimatedTitleText$1$1", f = "CustomInstrumentToolbarCompose.kt", i = {0, 0, 0, 0, 0}, l = {710}, m = "invokeSuspend", n = {"startAmount", "steps", "stepDuration", "stepSize", "step"}, s = {"D$0", "I$0", "J$0", "D$1", "I$2"})
public final class CustomInstrumentToolbarComposeKt$AnimatedTitleText$1$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ FjjWA4N $displayAmount$delegate;
    final /* synthetic */ FeesAndDiscountInfo $feesAndDiscountInfo;
    final /* synthetic */ boolean $hasAmount;
    final /* synthetic */ double $totalAmount;
    double D$0;
    double D$1;
    int I$0;
    int I$1;
    int I$2;
    long J$0;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomInstrumentToolbarComposeKt$AnimatedTitleText$1$1(boolean z10, FeesAndDiscountInfo feesAndDiscountInfo, double d10, FjjWA4N fjjWA4N, Continuation<? super CustomInstrumentToolbarComposeKt$AnimatedTitleText$1$1> continuation) {
        super(2, continuation);
        this.$hasAmount = z10;
        this.$feesAndDiscountInfo = feesAndDiscountInfo;
        this.$totalAmount = d10;
        this.$displayAmount$delegate = fjjWA4N;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomInstrumentToolbarComposeKt$AnimatedTitleText$1$1(this.$hasAmount, this.$feesAndDiscountInfo, this.$totalAmount, this.$displayAmount$delegate, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    /* JADX WARN: Code duplicated, block: B:20:0x006e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x006f -> B:22:0x0070). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r14.label
            r2 = 1
            if (r1 == 0) goto L27
            if (r1 != r2) goto L1f
            int r1 = r14.I$2
            int r3 = r14.I$1
            double r4 = r14.D$1
            long r6 = r14.J$0
            int r8 = r14.I$0
            double r9 = r14.D$0
            java.lang.Object r11 = r14.L$0
            androidx.compose.runtime.FjjWA4N r11 = (androidx.compose.runtime.FjjWA4N) r11
            kotlin.ResultKt.throwOnFailure(r15)
            goto L70
        L1f:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L27:
            kotlin.ResultKt.throwOnFailure(r15)
            boolean r15 = r14.$hasAmount
            if (r15 == 0) goto L84
            net.one97.paytm.nativesdk.paymethods.model.FeesAndDiscountInfo r15 = r14.$feesAndDiscountInfo
            boolean r15 = r15.getShowLoader()
            if (r15 == 0) goto L37
            goto L84
        L37:
            androidx.compose.runtime.FjjWA4N r15 = r14.$displayAmount$delegate
            double r3 = net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentToolbarComposeKt.access$AnimatedTitleText$lambda$82(r15)
            double r5 = r14.$totalAmount
            int r15 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r15 != 0) goto L44
            goto L81
        L44:
            r7 = 600(0x258, double:2.964E-321)
            r15 = 8
            long r9 = (long) r15
            long r7 = r7 / r9
            double r5 = r5 - r3
            double r9 = (double) r15
            double r5 = r5 / r9
            androidx.compose.runtime.FjjWA4N r1 = r14.$displayAmount$delegate
            r9 = 0
            r11 = r1
            r1 = r9
            r9 = r3
            r4 = r5
            r6 = r7
            r8 = r15
        L56:
            if (r1 >= r8) goto L7a
            r14.L$0 = r11
            r14.D$0 = r9
            r14.I$0 = r8
            r14.J$0 = r6
            r14.D$1 = r4
            r14.I$1 = r1
            r14.I$2 = r1
            r14.label = r2
            java.lang.Object r15 = kotlinx.coroutines.VX4rr.aXYSYCVY(r6, r14)
            if (r15 != r0) goto L6f
            return r0
        L6f:
            r3 = r1
        L70:
            int r1 = r1 + r2
            double r12 = (double) r1
            double r12 = r12 * r4
            double r12 = r12 + r9
            net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentToolbarComposeKt.access$AnimatedTitleText$lambda$83(r11, r12)
            int r1 = r3 + 1
            goto L56
        L7a:
            androidx.compose.runtime.FjjWA4N r15 = r14.$displayAmount$delegate
            double r0 = r14.$totalAmount
            net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentToolbarComposeKt.access$AnimatedTitleText$lambda$83(r15, r0)
        L81:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            return r15
        L84:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.nativesdk.paymethods.widgets.CustomInstrumentToolbarComposeKt$AnimatedTitleText$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((CustomInstrumentToolbarComposeKt$AnimatedTitleText$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
