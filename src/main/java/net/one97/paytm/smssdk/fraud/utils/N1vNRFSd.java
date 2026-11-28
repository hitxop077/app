package net.one97.paytm.smssdk.fraud.utils;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p423nn.FraudSms;
import p482pn.MaskRegex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static MaskRegex aXYSYCVY;
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final MaskRegex eLbhX59K = new MaskRegex("(\\w+@[a-zA-Z]+)|(((([Rr][sS].?)|₹)\\s?)(-?\\d+(\\.\\d+)?))|((?<!(\\+))(\\d{12,}))", 80);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;

            public AAnYcst(Continuation<? super AAnYcst> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.this.eLbhX59K(null, this);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.smssdk.fraud.utils.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2029MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public C2029MY3jR(Continuation<? super C2029MY3jR> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.this.eszJ2B0a(null, null, this);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p572sn.MY3jR aXYSYCVY(p452on.MY3jR invocationSource, int i10) {
            Intrinsics.checkNotNullParameter(invocationSource, "invocationSource");
            return new p572sn.MY3jR("paytm_protect", "sms_read_non_zero", invocationSource.name(), String.valueOf(i10), null, null);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x006c  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object eLbhX59K(FraudSms fraudSms, Continuation continuation) {
            AAnYcst aAnYcst;
            MaskRegex maskRegex;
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
            Object objUYRSwDm = aAnYcst.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = aAnYcst.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(objUYRSwDm);
                if (N1vNRFSd.aXYSYCVY == null) {
                    net.one97.paytm.smssdk.fraud.repository.RFQ3AA8 rfq3aa8OZ7qYn = net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a.oZ7qYn();
                    aAnYcst.L$0 = fraudSms;
                    aAnYcst.label = 1;
                    objUYRSwDm = rfq3aa8OZ7qYn.uYRSwDm(aAnYcst);
                    if (objUYRSwDm == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                String senderId = fraudSms.getSenderId();
                RFQ3AA8.MY3jR mY3jR = RFQ3AA8.eszJ2B0a;
                String smsBody = fraudSms.getSmsBody();
                maskRegex = N1vNRFSd.aXYSYCVY;
                if (maskRegex == null) {
                    maskRegex = N1vNRFSd.eLbhX59K;
                }
                return new p572sn.MY3jR("paytm_protect", "false_positive_submitted", "", senderId, mY3jR.eLbhX59K(smsBody, maskRegex), null);
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fraudSms = (FraudSms) aAnYcst.L$0;
            ResultKt.throwOnFailure(objUYRSwDm);
            MaskRegex maskRegex2 = (MaskRegex) objUYRSwDm;
            if (maskRegex2 == null) {
                maskRegex2 = N1vNRFSd.eLbhX59K;
            }
            N1vNRFSd.aXYSYCVY = maskRegex2;
            String senderId2 = fraudSms.getSenderId();
            RFQ3AA8.MY3jR mY3jR2 = RFQ3AA8.eszJ2B0a;
            String smsBody2 = fraudSms.getSmsBody();
            maskRegex = N1vNRFSd.aXYSYCVY;
            if (maskRegex == null) {
                maskRegex = N1vNRFSd.eLbhX59K;
            }
            return new p572sn.MY3jR("paytm_protect", "false_positive_submitted", "", senderId2, mY3jR2.eLbhX59K(smsBody2, maskRegex), null);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0077  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object eszJ2B0a(FraudSms fraudSms, p452on.MY3jR mY3jR, Continuation continuation) {
            C2029MY3jR c2029MY3jR;
            MaskRegex maskRegex;
            if (continuation instanceof C2029MY3jR) {
                c2029MY3jR = (C2029MY3jR) continuation;
                int i10 = c2029MY3jR.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c2029MY3jR.label = i10 - Integer.MIN_VALUE;
                } else {
                    c2029MY3jR = new C2029MY3jR(continuation);
                }
            } else {
                c2029MY3jR = new C2029MY3jR(continuation);
            }
            Object objUYRSwDm = c2029MY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = c2029MY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(objUYRSwDm);
                if (N1vNRFSd.aXYSYCVY == null) {
                    net.one97.paytm.smssdk.fraud.repository.RFQ3AA8 rfq3aa8OZ7qYn = net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a.oZ7qYn();
                    c2029MY3jR.L$0 = fraudSms;
                    c2029MY3jR.L$1 = mY3jR;
                    c2029MY3jR.label = 1;
                    objUYRSwDm = rfq3aa8OZ7qYn.uYRSwDm(c2029MY3jR);
                    if (objUYRSwDm == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                String strName = mY3jR.name();
                String senderId = fraudSms.getSenderId();
                RFQ3AA8.MY3jR mY3jR2 = RFQ3AA8.eszJ2B0a;
                String smsBody = fraudSms.getSmsBody();
                maskRegex = N1vNRFSd.aXYSYCVY;
                if (maskRegex == null) {
                    maskRegex = N1vNRFSd.eLbhX59K;
                }
                return new p572sn.MY3jR("paytm_protect", "fraud_sms_detected", strName, senderId, mY3jR2.eLbhX59K(smsBody, maskRegex), null);
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (p452on.MY3jR) c2029MY3jR.L$1;
            fraudSms = (FraudSms) c2029MY3jR.L$0;
            ResultKt.throwOnFailure(objUYRSwDm);
            MaskRegex maskRegex2 = (MaskRegex) objUYRSwDm;
            if (maskRegex2 == null) {
                maskRegex2 = N1vNRFSd.eLbhX59K;
            }
            N1vNRFSd.aXYSYCVY = maskRegex2;
            String strName2 = mY3jR.name();
            String senderId2 = fraudSms.getSenderId();
            RFQ3AA8.MY3jR mY3jR3 = RFQ3AA8.eszJ2B0a;
            String smsBody2 = fraudSms.getSmsBody();
            maskRegex = N1vNRFSd.aXYSYCVY;
            if (maskRegex == null) {
                maskRegex = N1vNRFSd.eLbhX59K;
            }
            return new p572sn.MY3jR("paytm_protect", "fraud_sms_detected", strName2, senderId2, mY3jR3.eLbhX59K(smsBody2, maskRegex), null);
        }

        public MY3jR() {
        }
    }
}
