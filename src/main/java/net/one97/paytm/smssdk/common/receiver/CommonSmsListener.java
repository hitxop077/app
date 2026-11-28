package net.one97.paytm.smssdk.common.receiver;

import Ac.HicDZW;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Ctz0A;
import kotlinx.coroutines.LV4CzgpJ;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.PxxW8Q1;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZIAa4n;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import p452on.SmsReceiverPayload;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102'\u0010\u0017\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0012¢\u0006\u0002\b\u0016H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lnet/one97/paytm/smssdk/common/receiver/CommonSmsListener;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "Lon/LNd998w;", "eLbhX59K", "(Landroid/content/Intent;Landroid/os/Bundle;)Lon/LNd998w;", "", "startTime", "Lkotlin/Function2;", "Lkotlinx/coroutines/QLaNltKD;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "zDWsfFRp", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "eszJ2B0a", "MY3jR", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CommonSmsListener extends BroadcastReceiver {
    public static final ZIAa4n aXYSYCVY;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommonSmsListener.this.zDWsfFRp(0L, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Bundle $bundle;
        final /* synthetic */ Context $context;
        final /* synthetic */ Intent $intent;
        final /* synthetic */ long $startTime;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ SmsReceiverPayload $smsReceiverPayload;
            final /* synthetic */ long $startTime;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Context context, long j10, SmsReceiverPayload smsReceiverPayload, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$startTime = j10;
                this.$smsReceiverPayload = smsReceiverPayload;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$context, this.$startTime, this.$smsReceiverPayload, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    net.one97.paytm.smssdk.common.receiver.MY3jR mY3jR = net.one97.paytm.smssdk.common.receiver.MY3jR.eszJ2B0a;
                    Context context = this.$context;
                    long j10 = this.$startTime;
                    SmsReceiverPayload smsReceiverPayload = this.$smsReceiverPayload;
                    this.label = 1;
                    if (mY3jR.zPJpxWz(context, j10, smsReceiverPayload, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Intent intent, Bundle bundle, long j10, Context context, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$intent = intent;
            this.$bundle = bundle;
            this.$startTime = j10;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CommonSmsListener.this.new LNd998w(this.$intent, this.$bundle, this.$startTime, this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SmsReceiverPayload smsReceiverPayloadELbhX59K = CommonSmsListener.this.eLbhX59K(this.$intent, this.$bundle);
                    smsReceiverPayloadELbhX59K.setFlow("common_sms_listener_work");
                    CommonSmsListener commonSmsListener = CommonSmsListener.this;
                    long j10 = this.$startTime;
                    MY3jR mY3jR = new MY3jR(this.$context, j10, smsReceiverPayloadELbhX59K, null);
                    this.label = 1;
                    if (commonSmsListener.zDWsfFRp(j10, mY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<QLaNltKD, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ long $startTime;
        final /* synthetic */ Ref.LongRef $timeTakenFromSmsEventTillJobEnd;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function2<? super QLaNltKD, ? super Continuation<? super Unit>, ? extends Object> function2, Ref.LongRef longRef, long j10, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$block = function2;
            this.$timeTakenFromSmsEventTillJobEnd = longRef;
            this.$startTime = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.$block, this.$timeTakenFromSmsEventTillJobEnd, this.$startTime, continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v5, types: [net.one97.paytm.smssdk.common.receiver.MY3jR] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            int i11 = 1000;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
                    Function2<QLaNltKD, Continuation<? super Unit>, Object> function2 = this.$block;
                    this.label = 1;
                    if (function2.invoke(qLaNltKD, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$timeTakenFromSmsEventTillJobEnd.element = System.currentTimeMillis() - this.$startTime;
                long j10 = this.$timeTakenFromSmsEventTillJobEnd.element / ((long) 1000);
                i11 = MY3jR.eszJ2B0a;
                MY3jR.rjljd6i(i11, "common_sms_listener_work", this.$timeTakenFromSmsEventTillJobEnd.element, null, 4, null);
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                this.$timeTakenFromSmsEventTillJobEnd.element = System.currentTimeMillis() - this.$startTime;
                long j11 = this.$timeTakenFromSmsEventTillJobEnd.element / ((long) i11);
                MY3jR.rjljd6i(MY3jR.eszJ2B0a, "common_sms_listener_work", this.$timeTakenFromSmsEventTillJobEnd.element, null, 4, null);
                throw th2;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        aXYSYCVY = Ctz0A.eLbhX59K(executorServiceNewSingleThreadExecutor);
    }

    public final SmsReceiverPayload eLbhX59K(Intent intent, Bundle bundle) {
        String originatingAddress;
        SmsMessage[] messagesFromIntent = Telephony.Sms.Intents.getMessagesFromIntent(intent);
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = ArrayIteratorKt.iterator(messagesFromIntent);
        while (true) {
            originatingAddress = null;
            if (!it2.hasNext()) {
                break;
            }
            SmsMessage smsMessage = (SmsMessage) it2.next();
            if (smsMessage != null) {
                originatingAddress = smsMessage.getMessageBody();
            }
            sb2.append(originatingAddress);
        }
        SmsMessage smsMessage2 = messagesFromIntent[0];
        originatingAddress = smsMessage2 != null ? smsMessage2.getOriginatingAddress() : null;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new SmsReceiverPayload(originatingAddress, lValueOf, string, null, bundle.getInt(SDKConstants.GA_FLOWTYPE_SUBSCRIPTION, -1), bundle.getInt("slot", -1), 8, null);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String packageName;
        SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
        if (context == null || (packageName = context.getPackageName()) == null) {
            packageName = "net.one97.paytm";
        }
        companion.d3penA(packageName);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (StringsKt.equals$default(intent != null ? intent.getAction() : null, "android.provider.Telephony.SMS_RECEIVED", false, 2, null)) {
            Bundle extras = intent != null ? intent.getExtras() : null;
            if (extras == null || context == null) {
                return;
            }
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(aXYSYCVY), null, null, new LNd998w(intent, extras, jCurrentTimeMillis, context, null), 3, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object zDWsfFRp(long j10, Function2 function2, Continuation continuation) {
        AAnYcst aAnYcst;
        long j11;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.LongRef longRef = new Ref.LongRef();
            try {
                long jAXYSYCVY = net.one97.paytm.smssdk.fraud.utils.RFQ3AA8.eszJ2B0a.aXYSYCVY();
                j11 = j10;
                try {
                    RFQ3AA8 rfq3aa8 = new RFQ3AA8(function2, longRef, j11, null);
                    aAnYcst.J$0 = j11;
                    aAnYcst.label = 1;
                    if (PxxW8Q1.eLbhX59K(jAXYSYCVY, rfq3aa8, aAnYcst) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (LV4CzgpJ e10) {
                    e = e10;
                    MY3jR.rjljd6i(MY3jR.eszJ2B0a, "common_sms_work_timeout", System.currentTimeMillis() - j11, null, 4, null);
                    e.getMessage();
                }
            } catch (LV4CzgpJ e11) {
                e = e11;
                j11 = j10;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j12 = aAnYcst.J$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (LV4CzgpJ e12) {
                e = e12;
                j11 = j12;
                MY3jR.rjljd6i(MY3jR.eszJ2B0a, "common_sms_work_timeout", System.currentTimeMillis() - j11, null, 4, null);
                e.getMessage();
            }
        }
        return Unit.INSTANCE;
    }
}
