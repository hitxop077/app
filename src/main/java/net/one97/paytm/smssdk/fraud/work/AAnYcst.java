package net.one97.paytm.smssdk.fraud.work;

import Ac.HicDZW;
import android.content.Context;
import com.paytm.utility.permission.VVpVRy;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.Ctz0A;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZIAa4n;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import net.one97.paytm.smssdk.fraud.repository.RFQ3AA8;
import p423nn.FraudSms;
import p482pn.CommonSmsRegex;
import p482pn.JmXmcSi;
import p482pn.NUIvmoc;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {
    public static final ZIAa4n eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final p086cn.MY3jR aXYSYCVY = new p086cn.MY3jR(new Function0() { // from class: net.one97.paytm.smssdk.fraud.work.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AAnYcst.zDWsfFRp();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ KProperty[] eszJ2B0a = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(MY3jR.class, "fraudSmsRepository", "getFraudSmsRepository()Lnet/one97/paytm/smssdk/fraud/repository/FraudSmsRepositoryImpl;", 0))};

        /* JADX INFO: renamed from: net.one97.paytm.smssdk.fraud.work.AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public static final class C2030AAnYcst extends ContinuationImpl {
            int label;
            /* synthetic */ Object result;

            public C2030AAnYcst(Continuation<? super C2030AAnYcst> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.this.zDWsfFRp(null, null, this);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public static final class LNd998w extends SuspendLambda implements Function3 {
            final /* synthetic */ p452on.MY3jR $invocationSource;
            /* synthetic */ long J$0;
            /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(p452on.MY3jR mY3jR, Continuation<? super LNd998w> continuation) {
                super(3, continuation);
                this.$invocationSource = mY3jR;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((List<FraudSms>) obj, ((Number) obj2).longValue(), (Continuation<? super Unit>) obj3);
            }

            /* JADX WARN: Code duplicated, block: B:19:0x007f  */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x0099, code lost:
            
                if (r7 == r0) goto L21;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0099 -> B:22:0x009c). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r6.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L31
                    if (r1 == r3) goto L27
                    if (r1 != r2) goto L1f
                    java.lang.Object r1 = r6.L$2
                    bn.MY3jR r1 = (p056bn.MY3jR) r1
                    java.lang.Object r3 = r6.L$1
                    java.util.Iterator r3 = (java.util.Iterator) r3
                    java.lang.Object r4 = r6.L$0
                    on.MY3jR r4 = (p452on.MY3jR) r4
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L9c
                L1f:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L27:
                    long r3 = r6.J$0
                    java.lang.Object r1 = r6.L$0
                    java.util.List r1 = (java.util.List) r1
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L58
                L31:
                    kotlin.ResultKt.throwOnFailure(r7)
                    java.lang.Object r7 = r6.L$0
                    r1 = r7
                    java.util.List r1 = (java.util.List) r1
                    long r4 = r6.J$0
                    r7 = r1
                    java.util.Collection r7 = (java.util.Collection) r7
                    boolean r7 = r7.isEmpty()
                    if (r7 != 0) goto La2
                    net.one97.paytm.smssdk.fraud.work.AAnYcst$MY3jR r7 = net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a
                    net.one97.paytm.smssdk.fraud.repository.RFQ3AA8 r7 = r7.oZ7qYn()
                    r6.L$0 = r1
                    r6.J$0 = r4
                    r6.label = r3
                    java.lang.Object r7 = r7.mTWLV(r1, r6)
                    if (r7 != r0) goto L57
                    goto L9b
                L57:
                    r3 = r4
                L58:
                    net.one97.paytm.smssdk.fraud.work.AAnYcst$MY3jR r7 = net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a
                    net.one97.paytm.smssdk.fraud.repository.RFQ3AA8 r5 = r7.oZ7qYn()
                    r5.n84TFkA9(r3)
                    net.one97.paytm.smssdk.fraud.repository.RFQ3AA8 r3 = r7.oZ7qYn()
                    r3.oyaOvpOs()
                    net.one97.paytm.smssdk.fraud.repository.RFQ3AA8 r7 = r7.oZ7qYn()
                    r7.bsO5Vo()
                    java.lang.Iterable r1 = (java.lang.Iterable) r1
                    on.MY3jR r7 = r6.$invocationSource
                    java.util.Iterator r1 = r1.iterator()
                    r4 = r7
                    r3 = r1
                L79:
                    boolean r7 = r3.hasNext()
                    if (r7 == 0) goto Lab
                    java.lang.Object r7 = r3.next()
                    nn.MY3jR r7 = (p423nn.FraudSms) r7
                    net.one97.paytm.smssdk.JQAVH r1 = net.one97.paytm.smssdk.JQAVH.eszJ2B0a
                    bn.MY3jR r1 = r1.oyaOvpOs()
                    net.one97.paytm.smssdk.fraud.utils.N1vNRFSd$MY3jR r5 = net.one97.paytm.smssdk.fraud.utils.N1vNRFSd.eszJ2B0a
                    r6.L$0 = r4
                    r6.L$1 = r3
                    r6.L$2 = r1
                    r6.label = r2
                    java.lang.Object r7 = r5.eszJ2B0a(r7, r4, r6)
                    if (r7 != r0) goto L9c
                L9b:
                    return r0
                L9c:
                    sn.MY3jR r7 = (p572sn.MY3jR) r7
                    r1.sendPulseEvent(r7)
                    goto L79
                La2:
                    net.one97.paytm.smssdk.fraud.work.AAnYcst$MY3jR r7 = net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a
                    net.one97.paytm.smssdk.fraud.repository.RFQ3AA8 r7 = r7.oZ7qYn()
                    r7.n84TFkA9(r4)
                Lab:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.fraud.work.AAnYcst.MY3jR.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(List<FraudSms> list, long j10, Continuation<? super Unit> continuation) {
                LNd998w lNd998w = new LNd998w(this.$invocationSource, continuation);
                lNd998w.L$0 = list;
                lNd998w.J$0 = j10;
                return lNd998w.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.smssdk.fraud.work.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public static final class C2031MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ p452on.MY3jR $invocationSource;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2031MY3jR(Context context, p452on.MY3jR mY3jR, Continuation<? super C2031MY3jR> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$invocationSource = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2031MY3jR(this.$context, this.$invocationSource, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MY3jR mY3jR = AAnYcst.eszJ2B0a;
                    NUIvmoc nUIvmocOsx7Pl0E = mY3jR.osx7Pl0E(this.$context, this.$invocationSource);
                    if (nUIvmocOsx7Pl0E.eszJ2B0a()) {
                        p452on.MY3jR mY3jR2 = this.$invocationSource;
                        this.label = 1;
                        if (MY3jR.qLLw0g(mY3jR, mY3jR2, null, this, 2, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        p056bn.RFQ3AA8.njNibPNp.eszJ2B0a(EventType.SMS_FRAUD_SCAN_COMPLETE, new p320kd.MY3jR(false, nUIvmocOsx7Pl0E.aXYSYCVY()));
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
                return ((C2031MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public static final class RFQ3AA8 extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return MY3jR.this.zPJpxWz(null, null, this);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void eLbhX59K(MY3jR mY3jR, Context context, p452on.MY3jR mY3jR2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                mY3jR2 = p452on.MY3jR.SECURITY_CENTER;
            }
            mY3jR.aXYSYCVY(context, mY3jR2);
        }

        public static /* synthetic */ Object qLLw0g(MY3jR mY3jR, p452on.MY3jR mY3jR2, CommonSmsRegex commonSmsRegex, Continuation continuation, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                commonSmsRegex = null;
            }
            return mY3jR.zPJpxWz(mY3jR2, commonSmsRegex, continuation);
        }

        public final void aXYSYCVY(Context context, p452on.MY3jR invocationSource) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(invocationSource, "invocationSource");
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(ivfTYNl()), null, null, new C2031MY3jR(context, invocationSource, null), 3, null);
        }

        public final NUIvmoc dUI84(Context context, p452on.MY3jR source) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(source, "source");
            if (!rjljd6i(source)) {
                return new NUIvmoc(false, "Sms fraud detection is disabled.");
            }
            if (VVpVRy.eLbhX59K(context, "android.permission.READ_CONTACTS")) {
                return (source == p452on.MY3jR.SECURITY_CENTER || net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.osx7Pl0E(context)) ? new NUIvmoc(true, null, 2, null) : new NUIvmoc(false, "Sms auto scan consent not available.");
            }
            return new NUIvmoc(false, "Contacts permission not given.");
        }

        public final ZIAa4n ivfTYNl() {
            return AAnYcst.eLbhX59K;
        }

        public final net.one97.paytm.smssdk.fraud.repository.RFQ3AA8 oZ7qYn() {
            return (net.one97.paytm.smssdk.fraud.repository.RFQ3AA8) AAnYcst.aXYSYCVY.getValue(this, eszJ2B0a[0]);
        }

        public final NUIvmoc osx7Pl0E(Context context, p452on.MY3jR source) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(source, "source");
            if (!rjljd6i(source)) {
                return new NUIvmoc(false, "Sms fraud detection is disabled.");
            }
            if (JQAVH.eszJ2B0a.oyaOvpOs().getSSOToken() == null) {
                return new NUIvmoc(false, "User not logged in.");
            }
            if (!VVpVRy.eLbhX59K(context, "android.permission.READ_SMS")) {
                return new NUIvmoc(false, "Read sms permission not given.");
            }
            net.one97.paytm.smssdk.consent.RFQ3AA8 rfq3aa8 = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a;
            if (!rfq3aa8.eLbhX59K("ocl.permission.universal.sms_read_consent")) {
                return new NUIvmoc(false, "Sms read consent not available.");
            }
            if (VVpVRy.eLbhX59K(context, "android.permission.READ_CONTACTS")) {
                return (source == p452on.MY3jR.SECURITY_CENTER || rfq3aa8.osx7Pl0E(context)) ? new NUIvmoc(true, null, 2, null) : new NUIvmoc(false, "Sms auto scan consent not available.");
            }
            return new NUIvmoc(false, "Contacts permission not given.");
        }

        public final boolean rjljd6i(p452on.MY3jR source) {
            Intrinsics.checkNotNullParameter(source, "source");
            JQAVH jqavh = JQAVH.eszJ2B0a;
            int intFromGTM = jqavh.oyaOvpOs().getIntFromGTM(SFMiYa.KEY_FRAUD_SMS_DETECTION, 0);
            boolean booleanFromLaunchPref = jqavh.oyaOvpOs().getBooleanFromLaunchPref("key_sms_sf_enable_fraud_detection", false);
            net.one97.paytm.smssdk.fraud.utils.MY3jR mY3jR = net.one97.paytm.smssdk.fraud.utils.MY3jR.CUG;
            if (intFromGTM == mY3jR.ordinal() && booleanFromLaunchPref) {
                jqavh.oyaOvpOs().pushEvent(new JmXmcSi(0L, SmsSdkUtils.eszJ2B0a.uYRSwDm(), 0, -1, null, null, null, "FB flag : " + intFromGTM + ", SF Flag : " + booleanFromLaunchPref, null, null, null, "sms-fraud-init", null, source.name(), null, null, null, null, null, null, null, 2086768, null));
            }
            if (intFromGTM == net.one97.paytm.smssdk.fraud.utils.MY3jR.ALL.ordinal()) {
                return true;
            }
            if (intFromGTM == mY3jR.ordinal()) {
                return booleanFromLaunchPref;
            }
            net.one97.paytm.smssdk.fraud.utils.MY3jR.NONE.ordinal();
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object zDWsfFRp(Context context, CommonSmsRegex commonSmsRegex, Continuation continuation) {
            C2030AAnYcst c2030AAnYcst;
            if (continuation instanceof C2030AAnYcst) {
                c2030AAnYcst = (C2030AAnYcst) continuation;
                int i10 = c2030AAnYcst.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c2030AAnYcst.label = i10 - Integer.MIN_VALUE;
                } else {
                    c2030AAnYcst = new C2030AAnYcst(continuation);
                }
            } else {
                c2030AAnYcst = new C2030AAnYcst(continuation);
            }
            Object obj = c2030AAnYcst.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = c2030AAnYcst.label;
            try {
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    NUIvmoc nUIvmocZDWsfFRp = net.one97.paytm.smssdk.common.receiver.MY3jR.eszJ2B0a.zDWsfFRp(context);
                    if (nUIvmocZDWsfFRp.eszJ2B0a()) {
                        p452on.MY3jR mY3jR = p452on.MY3jR.BROADCAST_RECEIVER;
                        c2030AAnYcst.label = 1;
                        if (zPJpxWz(mY3jR, commonSmsRegex, c2030AAnYcst) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        p056bn.RFQ3AA8.njNibPNp.eszJ2B0a(EventType.SMS_FRAUD_SCAN_COMPLETE, new p320kd.MY3jR(false, nUIvmocZDWsfFRp.aXYSYCVY()));
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e10) {
                HicDZW.zDWsfFRp(e10);
                p056bn.RFQ3AA8.njNibPNp.eszJ2B0a(EventType.SMS_FRAUD_SCAN_COMPLETE, new p320kd.MY3jR(false, "Exception Occurred: " + e10.getMessage()));
            }
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0019  */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0093, code lost:
        
            if (r5.rJCQt16(r0, r2, r9, r3) == r4) goto L37;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object zPJpxWz(p452on.MY3jR r30, p482pn.CommonSmsRegex r31, kotlin.coroutines.Continuation r32) {
            /*
                Method dump skipped, instruction units count: 264
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.fraud.work.AAnYcst.MY3jR.zPJpxWz(on.MY3jR, pn.RFQ3AA8, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public MY3jR() {
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        eLbhX59K = Ctz0A.eLbhX59K(executorServiceNewSingleThreadExecutor);
    }

    public static final RFQ3AA8 zDWsfFRp() {
        return new RFQ3AA8(JQAVH.eszJ2B0a.oyaOvpOs().getContext());
    }
}
