package net.one97.paytm.smssdk.common.arch.task.fraud;

import android.content.Context;
import java.util.Calendar;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.smssdk.JQAVH;
import p086cn.TaskSummaryEventModel;
import p086cn.W7Cnq5;
import p423nn.FraudSms;
import p482pn.NUIvmoc;
import p482pn.Payload;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w implements p116dn.MY3jR {
    public static final /* synthetic */ KProperty[] oZ7qYn = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(LNd998w.class, "startedTime", "getStartedTime()J", 0))};
    public final String aXYSYCVY;
    public final Lazy dUI84;
    public final Lazy eLbhX59K;
    public final p116dn.RFQ3AA8 eszJ2B0a;
    public final Lazy ivfTYNl;
    public int osx7Pl0E;
    public final ReadWriteProperty zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Payload $sms;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Payload payload, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$sms = payload;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new AAnYcst(this.$sms, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p056bn.MY3jR mY3jROyaOvpOs = JQAVH.eszJ2B0a.oyaOvpOs();
            Context contextRtsRj = LNd998w.this.rtsRj();
            Intrinsics.checkNotNullExpressionValue(contextRtsRj, "access$getContext(...)");
            return Boxing.boxBoolean(mY3jROyaOvpOs.getContactName(contextRtsRj, this.$sms.getSmsSenderID()) == null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.arch.task.fraud.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C2014LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ List<FraudSms> $fraudSmsList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2014LNd998w(List<FraudSms> list, Continuation<? super C2014LNd998w> continuation) {
            super(2, continuation);
            this.$fraudSmsList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2014LNd998w(this.$fraudSmsList, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.smssdk.fraud.repository.RFQ3AA8 rfq3aa8OZ7qYn = net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a.oZ7qYn();
                List<FraudSms> list = this.$fraudSmsList;
                this.label = 1;
                if (rfq3aa8OZ7qYn.mTWLV(list, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            net.one97.paytm.smssdk.fraud.work.AAnYcst.MY3jR mY3jR = net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a;
            mY3jR.oZ7qYn().oyaOvpOs();
            mY3jR.oZ7qYn().bsO5Vo();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C2014LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.ivfTYNl(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.oZ7qYn(null, this);
        }
    }

    public LNd998w(p116dn.RFQ3AA8 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.eszJ2B0a = source;
        this.aXYSYCVY = "FraudSmsTask";
        this.eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.common.arch.task.fraud.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.rJCQt16();
            }
        });
        this.zDWsfFRp = Delegates.INSTANCE.notNull();
        this.ivfTYNl = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.common.arch.task.fraud.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LNd998w.jAM6dcNA(this.njNibPNp);
            }
        });
        this.dUI84 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.common.arch.task.fraud.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(LNd998w.sMxPLer());
            }
        });
    }

    public static final p452on.MY3jR jAM6dcNA(LNd998w lNd998w) {
        return lNd998w.bsO5Vo() instanceof dn.RFQ3AA8.AAnYcst ? p452on.MY3jR.BROADCAST_RECEIVER : p452on.MY3jR.HOME_SETTLE;
    }

    public static final Context rJCQt16() {
        return JQAVH.eszJ2B0a.mTWLV().getContext().getApplicationContext();
    }

    public static final long sMxPLer() {
        return System.currentTimeMillis();
    }

    @Override // p116dn.MY3jR
    public net.one97.paytm.smssdk.common.arch.utils.LNd998w.AAnYcst aXYSYCVY() {
        return p116dn.MY3jR.C1321MY3jR.aXYSYCVY(this);
    }

    public p116dn.RFQ3AA8 bsO5Vo() {
        return this.eszJ2B0a;
    }

    public final void c1pvtY(long j10) {
        this.zDWsfFRp.setValue(this, oZ7qYn[0], Long.valueOf(j10));
    }

    @Override // p116dn.AAnYcst
    public Object dUI84(Continuation continuation) {
        getName();
        return net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a.oZ7qYn().yxejkub(oyaOvpOs(), continuation);
    }

    @Override // p116dn.AAnYcst
    public Object eLbhX59K(Continuation continuation) {
        return p116dn.MY3jR.C1321MY3jR.ivfTYNl(this, continuation);
    }

    @Override // p116dn.AAnYcst
    public Object eszJ2B0a(Throwable th2, Continuation continuation) {
        return p116dn.MY3jR.C1321MY3jR.zDWsfFRp(this, th2, continuation);
    }

    @Override // p116dn.AAnYcst
    public String getName() {
        return "FraudSmsTask";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p116dn.AAnYcst
    public Object ivfTYNl(Payload payload, Continuation continuation) {
        MY3jR mY3jR;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object objDUI84 = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
            AAnYcst aAnYcst = new AAnYcst(payload, null);
            mY3jR.label = 1;
            objDUI84 = HicDZW.dUI84(ujGBKKwAXYSYCVY, aAnYcst, mY3jR);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return Boxing.boxBoolean(((Boolean) objDUI84).booleanValue());
    }

    public final long n84TFkA9() {
        return ((Number) this.dUI84.getValue()).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e2, code lost:
    
        if (r1 == r3) goto L31;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00e2 -> B:32:0x00e5). Please report as a decompilation issue!!! */
    @Override // p116dn.AAnYcst
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object oZ7qYn(p086cn.N1vNRFSd r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.common.arch.task.fraud.LNd998w.oZ7qYn(cn.N1vNRFSd, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p116dn.AAnYcst
    public void osx7Pl0E(String str) {
        p116dn.MY3jR.C1321MY3jR.eLbhX59K(this, str);
    }

    public final p452on.MY3jR oyaOvpOs() {
        return (p452on.MY3jR) this.ivfTYNl.getValue();
    }

    @Override // p116dn.MY3jR
    public String q1ORKN() {
        return p116dn.MY3jR.C1321MY3jR.eszJ2B0a(this);
    }

    @Override // p116dn.MY3jR
    public p086cn.AAnYcst qLLw0g() {
        long longFromLaunchPref = JQAVH.eszJ2B0a.oyaOvpOs().getLongFromLaunchPref("fraud_sms_last_scan_timestamp", 0L);
        long jOsx7Pl0E = net.one97.paytm.smssdk.fraud.utils.RFQ3AA8.eszJ2B0a.osx7Pl0E("fraud_sms_scan_max_age", 1209600000L, net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a.oZ7qYn().qLLw0g());
        if (longFromLaunchPref == 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(14, (int) (-jOsx7Pl0E));
            calendar.getTimeInMillis();
        }
        return new p086cn.AAnYcst(new W7Cnq5.MY3jR(longFromLaunchPref), new W7Cnq5.MY3jR(n84TFkA9()));
    }

    @Override // p116dn.AAnYcst
    public boolean rjljd6i() {
        getName();
        c1pvtY(System.currentTimeMillis());
        net.one97.paytm.smssdk.fraud.work.AAnYcst.MY3jR mY3jR = net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a;
        Context contextRtsRj = rtsRj();
        Intrinsics.checkNotNullExpressionValue(contextRtsRj, "<get-context>(...)");
        NUIvmoc nUIvmocDUI84 = mY3jR.dUI84(contextRtsRj, oyaOvpOs());
        getName();
        nUIvmocDUI84.eszJ2B0a();
        nUIvmocDUI84.aXYSYCVY();
        return nUIvmocDUI84.eszJ2B0a();
    }

    public final Context rtsRj() {
        return (Context) this.eLbhX59K.getValue();
    }

    @Override // p116dn.AAnYcst
    public Object zDWsfFRp(TaskSummaryEventModel taskSummaryEventModel, Continuation continuation) {
        if (taskSummaryEventModel != null) {
            taskSummaryEventModel.setSmsCount(this.osx7Pl0E);
        }
        JQAVH.eszJ2B0a.oyaOvpOs().pushTaskSummaryEvent(taskSummaryEventModel);
        return Unit.INSTANCE;
    }

    @Override // p116dn.MY3jR
    public String zPJpxWz() {
        return "date ASC LIMIT 1000";
    }
}
