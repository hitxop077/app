package net.one97.paytm.moneytransfer.eas_revamp.usecase.pay.steptwo;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public String aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ PaymentBaseClass $paymentBaseClass;
        final /* synthetic */ Ref.ObjectRef<String> $taskSegment;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Ref.ObjectRef<String> objectRef, PaymentBaseClass paymentBaseClass, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$taskSegment = objectRef;
            this.$paymentBaseClass = paymentBaseClass;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFQ3AA8.this.new MY3jR(this.$taskSegment, this.$paymentBaseClass, continuation);
        }

        /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Object, java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v11, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String taskSegment;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            for (String str : StringsKt.split$default((CharSequence) UhFXwfhx.pOWyalWZ.q1ORKN().v8p4FNN(), new String[]{","}, false, 0, 6, (Object) null)) {
                if (ECK8f.eszJ2B0a.zDWsfFRp(RFQ3AA8.this.aXYSYCVY(), str) || UhFXwfhx.pOWyalWZ.q1ORKN().mVdmkF(str) || SvaBAkIt.aXYSYCVY.eLbhX59K().aXYSYCVY(str)) {
                    Ref.ObjectRef<String> objectRef = this.$taskSegment;
                    objectRef.element = ((Object) objectRef.element) + str + ",";
                }
            }
            PaymentBaseClass paymentBaseClass = this.$paymentBaseClass;
            ScanPaymentModelClass scanPaymentModelClass = paymentBaseClass instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) paymentBaseClass : null;
            if (scanPaymentModelClass != null && (taskSegment = scanPaymentModelClass.getTaskSegment()) != null) {
                if (StringsKt.isBlank(taskSegment)) {
                    taskSegment = null;
                }
                if (taskSegment != null) {
                    Ref.ObjectRef<String> objectRef2 = this.$taskSegment;
                    objectRef2.element = ((Object) objectRef2.element) + taskSegment + ",";
                }
            }
            if (StringsKt.endsWith$default(this.$taskSegment.element, ",", false, 2, (Object) null)) {
                Ref.ObjectRef<String> objectRef3 = this.$taskSegment;
                String str2 = objectRef3.element;
                ?? Substring = str2.substring(0, str2.length() - 1);
                Intrinsics.checkNotNullExpressionValue(Substring, "substring(...)");
                objectRef3.element = Substring;
            }
            RFQ3AA8.this.aXYSYCVY = this.$taskSegment.element;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final Context aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final String eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final void zDWsfFRp(QLaNltKD scope, PaymentBaseClass paymentBaseClass, UjGBKKw dispatcher) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Lx1jI.zDWsfFRp(scope, dispatcher, null, new MY3jR(objectRef, paymentBaseClass, null), 2, null);
    }

    public RFQ3AA8(Context context) {
        Intrinsics.checkNotNullParameter(context, zkhTrzmEWKTQ.BxgMeEtS);
        this.eszJ2B0a = context;
    }
}
