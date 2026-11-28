package net.one97.paytm.smssdk.common.arch.task.smsupload;

import android.content.Context;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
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
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import p086cn.TaskSummaryEventModel;
import p086cn.W7Cnq5;
import p207gn.SmsDedupeItem;
import p482pn.JmXmcSi;
import p482pn.Payload;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class XbU7b implements p116dn.MY3jR {
    public static final /* synthetic */ KProperty[] uYRSwDm = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(XbU7b.class, "smsUploadRepository", "getSmsUploadRepository()Lnet/one97/paytm/smssdk/common/arch/task/smsupload/SmsUploadRepository;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(XbU7b.class, "smsBatchProcessor", "getSmsBatchProcessor()Lnet/one97/paytm/smssdk/common/arch/task/smsupload/SmsBatchProcessor;", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(XbU7b.class, "startedTime", "getStartedTime()J", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(XbU7b.class, "timeDiffFromLastWmWakeUp", "getTimeDiffFromLastWmWakeUp$smssdk_release()J", 0))};
    public final p750yn.MY3jR aXYSYCVY;
    public final ReadWriteProperty dUI84;
    public final String eLbhX59K;
    public final p116dn.RFQ3AA8 eszJ2B0a;
    public final p086cn.MY3jR ivfTYNl;
    public final ReadWriteProperty oZ7qYn;
    public final p086cn.MY3jR osx7Pl0E;
    public final List q1ORKN;
    public Integer qLLw0g;
    public boolean rjljd6i;
    public boolean uTIfLNK0;
    public final Context zDWsfFRp;
    public JmXmcSi zPJpxWz;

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
            return new AAnYcst(this.$sms, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(!net.one97.paytm.smssdk.common.dedupe.N1vNRFSd.eszJ2B0a.dUI84(new SmsDedupeItem(this.$sms.getSmsBody(), Boxing.boxLong(this.$sms.getSmsDateTime()), this.$sms.getSmsSenderID())));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ List<p146en.AAnYcst> $smsToUpload;
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(List<? extends p146en.AAnYcst> list, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$smsToUpload = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XbU7b.this.new LNd998w(this.$smsToUpload, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:27:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:29:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:32:0x0175  */
        /* JADX WARN: Code duplicated, block: B:34:0x017d  */
        /* JADX WARN: Code duplicated, block: B:38:0x0203  */
        /* JADX WARN: Code duplicated, block: B:41:0x0222  */
        /* JADX WARN: Code duplicated, block: B:44:0x0252  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0252 -> B:45:0x0258). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x026a -> B:46:0x0267). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r46) {
            /*
                Method dump skipped, instruction units count: 826
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.common.arch.task.smsupload.XbU7b.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
            return XbU7b.sMxPLer(XbU7b.this, null, this);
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
            return XbU7b.egsKh(XbU7b.this, this);
        }
    }

    public XbU7b(p116dn.RFQ3AA8 source, p750yn.MY3jR classifier) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(classifier, "classifier");
        this.eszJ2B0a = source;
        this.aXYSYCVY = classifier;
        this.eLbhX59K = "SmsUploadTask";
        this.zDWsfFRp = JQAVH.eszJ2B0a.mTWLV().getContext();
        this.ivfTYNl = new p086cn.MY3jR(new Function0() { // from class: net.one97.paytm.smssdk.common.arch.task.smsupload.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.ydGaB1bU(this.njNibPNp);
            }
        });
        this.osx7Pl0E = new p086cn.MY3jR(new Function0() { // from class: net.one97.paytm.smssdk.common.arch.task.smsupload.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return XbU7b.sgXstV(this.njNibPNp);
            }
        });
        Delegates delegates = Delegates.INSTANCE;
        this.dUI84 = delegates.notNull();
        this.oZ7qYn = delegates.notNull();
        this.q1ORKN = CollectionsKt.listOf((Object[]) new Integer[]{401, 403, 410});
    }

    public static /* synthetic */ Object bsO5Vo(XbU7b xbU7b, Continuation continuation) {
        String str = xbU7b.eLbhX59K;
        xbU7b.getName();
        return xbU7b.nyeBEo().eLbhX59K(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static /* synthetic */ Object egsKh(XbU7b xbU7b, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        XbU7b xbU7b2;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = xbU7b.new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = xbU7b.new RFQ3AA8(continuation);
        }
        Object objOsx7Pl0E = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOsx7Pl0E);
            net.one97.paytm.smssdk.common.dedupe.N1vNRFSd n1vNRFSd = net.one97.paytm.smssdk.common.dedupe.N1vNRFSd.eszJ2B0a;
            Context context = xbU7b.zDWsfFRp;
            rfq3aa8.L$0 = xbU7b;
            rfq3aa8.L$1 = xbU7b;
            rfq3aa8.label = 1;
            objOsx7Pl0E = n1vNRFSd.osx7Pl0E(context, rfq3aa8);
            if (objOsx7Pl0E == coroutine_suspended) {
                return coroutine_suspended;
            }
            xbU7b2 = xbU7b;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xbU7b = (XbU7b) rfq3aa8.L$1;
            xbU7b2 = (XbU7b) rfq3aa8.L$0;
            ResultKt.throwOnFailure(objOsx7Pl0E);
        }
        xbU7b.qLLw0g = (Integer) objOsx7Pl0E;
        String str = xbU7b2.eLbhX59K;
        return Unit.INSTANCE;
    }

    private final void f4bPf(long j10) {
        this.dUI84.setValue(this, uYRSwDm[2], Long.valueOf(j10));
    }

    public static /* synthetic */ Object fk0tr(XbU7b xbU7b, TaskSummaryEventModel taskSummaryEventModel, Continuation continuation) {
        JmXmcSi jmXmcSi = xbU7b.zPJpxWz;
        taskSummaryEventModel.setUploadFrequency(jmXmcSi != null ? jmXmcSi.getUploadFrequency() : null);
        JmXmcSi jmXmcSi2 = xbU7b.zPJpxWz;
        taskSummaryEventModel.setSmsCount(jmXmcSi2 != null ? jmXmcSi2.getSmsCount() : 0);
        JmXmcSi jmXmcSi3 = xbU7b.zPJpxWz;
        taskSummaryEventModel.setSmsBatchLimit(jmXmcSi3 != null ? jmXmcSi3.getSmsBatchLimit() : null);
        JmXmcSi jmXmcSi4 = xbU7b.zPJpxWz;
        taskSummaryEventModel.setTimeSinceLastWmWakeup(jmXmcSi4 != null ? jmXmcSi4.getTimeSinceLastWmWakeup() : null);
        JmXmcSi jmXmcSi5 = xbU7b.zPJpxWz;
        taskSummaryEventModel.setLastSyncTime(jmXmcSi5 != null ? Boxing.boxLong(jmXmcSi5.getLastSyncTime()) : null);
        JmXmcSi jmXmcSi6 = xbU7b.zPJpxWz;
        taskSummaryEventModel.setUploadSmsDbSize(jmXmcSi6 != null ? jmXmcSi6.getUploadSmsDbSize() : null);
        JmXmcSi jmXmcSi7 = xbU7b.zPJpxWz;
        taskSummaryEventModel.setLastDeletedSmsTime(jmXmcSi7 != null ? jmXmcSi7.getLastDeletedSmsTime() : null);
        taskSummaryEventModel.setCustomMessage(String.valueOf(xbU7b.uTIfLNK0));
        JQAVH.eszJ2B0a.oyaOvpOs().pushTaskSummaryEvent(taskSummaryEventModel);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static /* synthetic */ Object sMxPLer(XbU7b xbU7b, Payload payload, Continuation continuation) {
        MY3jR mY3jR;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = xbU7b.new MY3jR(continuation);
            }
        } else {
            mY3jR = xbU7b.new MY3jR(continuation);
        }
        Object objDUI84 = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            String str = xbU7b.eLbhX59K;
            payload.getSmsSenderID();
            UjGBKKw ujGBKKwEszJ2B0a = Q5YIo.eszJ2B0a();
            AAnYcst aAnYcst = new AAnYcst(payload, null);
            mY3jR.label = 1;
            objDUI84 = HicDZW.dUI84(ujGBKKwEszJ2B0a, aAnYcst, mY3jR);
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

    public static final net.one97.paytm.smssdk.common.arch.task.smsupload.AAnYcst sgXstV(XbU7b xbU7b) {
        return new net.one97.paytm.smssdk.common.arch.task.smsupload.AAnYcst(xbU7b.zDWsfFRp);
    }

    public static final net.one97.paytm.smssdk.common.arch.task.smsupload.RFQ3AA8 ydGaB1bU(XbU7b xbU7b) {
        return new net.one97.paytm.smssdk.common.arch.task.smsupload.RFQ3AA8(xbU7b.zDWsfFRp);
    }

    public static /* synthetic */ Object z3luKc(XbU7b xbU7b, p086cn.N1vNRFSd n1vNRFSd, Continuation continuation) {
        List arrayList;
        String str = xbU7b.eLbhX59K;
        xbU7b.getName();
        List listEszJ2B0a = n1vNRFSd.eszJ2B0a();
        listEszJ2B0a.size();
        p750yn.MY3jR mY3jR = xbU7b.aXYSYCVY;
        boolean z10 = Intrinsics.areEqual(xbU7b.wtGiK9b(), dn.RFQ3AA8.N1vNRFSd.eLbhX59K) && !listEszJ2B0a.isEmpty() && mY3jR.eszJ2B0a();
        xbU7b.uTIfLNK0 = z10;
        if (!z10) {
            mY3jR = null;
        }
        if (mY3jR == null || (arrayList = mY3jR.aXYSYCVY(listEszJ2B0a)) == null) {
            List list = listEszJ2B0a;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((Payload) it2.next()).toUploadEntity());
            }
        }
        Object objCeTXybVl = xbU7b.ceTXybVl(arrayList, continuation);
        return objCeTXybVl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCeTXybVl : Unit.INSTANCE;
    }

    @Override // p116dn.MY3jR
    public net.one97.paytm.smssdk.common.arch.utils.LNd998w.AAnYcst aXYSYCVY() {
        return p116dn.MY3jR.C1321MY3jR.aXYSYCVY(this);
    }

    public final List c1pvtY() {
        return this.q1ORKN;
    }

    public final Object ceTXybVl(List list, Continuation continuation) {
        Object objDUI84 = HicDZW.dUI84(Q5YIo.aXYSYCVY(), new LNd998w(list, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void d3penA(boolean z10) {
        this.uTIfLNK0 = z10;
    }

    @Override // p116dn.AAnYcst
    public Object dUI84(Continuation continuation) {
        return bsO5Vo(this, continuation);
    }

    public final p750yn.MY3jR eImdmIyv() {
        return this.aXYSYCVY;
    }

    @Override // p116dn.AAnYcst
    public Object eLbhX59K(Continuation continuation) {
        return egsKh(this, continuation);
    }

    public final net.one97.paytm.smssdk.common.arch.task.smsupload.AAnYcst eTQUrp() {
        return (net.one97.paytm.smssdk.common.arch.task.smsupload.AAnYcst) this.osx7Pl0E.getValue(this, uYRSwDm[1]);
    }

    @Override // p116dn.AAnYcst
    public Object eszJ2B0a(Throwable th2, Continuation continuation) {
        return p116dn.MY3jR.C1321MY3jR.zDWsfFRp(this, th2, continuation);
    }

    public final long gA0EO() {
        return ((Number) this.oZ7qYn.getValue(this, uYRSwDm[3])).longValue();
    }

    @Override // p116dn.AAnYcst
    public String getName() {
        return this.eLbhX59K;
    }

    @Override // p116dn.AAnYcst
    public Object ivfTYNl(Payload payload, Continuation continuation) {
        return sMxPLer(this, payload, continuation);
    }

    public final long jdF33N() {
        return ((Number) this.dUI84.getValue(this, uYRSwDm[2])).longValue();
    }

    public final boolean mK94T() {
        return this.uTIfLNK0;
    }

    public final void myMyVU(long j10) {
        this.oZ7qYn.setValue(this, uYRSwDm[3], Long.valueOf(j10));
    }

    public final net.one97.paytm.smssdk.common.arch.task.smsupload.RFQ3AA8 nyeBEo() {
        return (net.one97.paytm.smssdk.common.arch.task.smsupload.RFQ3AA8) this.ivfTYNl.getValue(this, uYRSwDm[0]);
    }

    @Override // p116dn.AAnYcst
    public Object oZ7qYn(p086cn.N1vNRFSd n1vNRFSd, Continuation continuation) {
        return z3luKc(this, n1vNRFSd, continuation);
    }

    @Override // p116dn.AAnYcst
    public void osx7Pl0E(String failureReason) {
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        getName();
        net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a.eszJ2B0a(this.zDWsfFRp).nyeBEo("LAST_SMS_WORKER_EXECUTED_TIME", System.currentTimeMillis(), false);
    }

    @Override // p116dn.MY3jR
    public String q1ORKN() {
        return p116dn.MY3jR.C1321MY3jR.eszJ2B0a(this);
    }

    @Override // p116dn.MY3jR
    public p086cn.AAnYcst qLLw0g() {
        long jJAM6dcNA = SmsSdkUtils.eszJ2B0a.jAM6dcNA(this.zDWsfFRp);
        if (jJAM6dcNA == 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(13, -JQAVH.eszJ2B0a.uYRSwDm());
            jJAM6dcNA = calendar.getTimeInMillis();
        }
        return new p086cn.AAnYcst(new W7Cnq5.MY3jR(jJAM6dcNA), W7Cnq5.AAnYcst.eszJ2B0a);
    }

    @Override // p116dn.AAnYcst
    public boolean rjljd6i() {
        getName();
        JQAVH jqavh = JQAVH.eszJ2B0a;
        if (!jqavh.gA0EO()) {
            return false;
        }
        f4bPf(System.currentTimeMillis());
        jdF33N();
        net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
        myMyVU(jdF33N() - c2013MY3jR.eszJ2B0a(this.zDWsfFRp).rtsRj("LAST_SMS_WORKER_EXECUTED_TIME", jdF33N(), false));
        long jGA0EO = gA0EO() / ((long) 1000);
        if (gA0EO() != 0 && gA0EO() < jqavh.eImdmIyv() * 1000) {
            return false;
        }
        c2013MY3jR.eszJ2B0a(this.zDWsfFRp).nyeBEo("LAST_SMS_WORKER_EXECUTED_TIME", jdF33N(), false);
        return Lx1jI.eGN7m5(this.zDWsfFRp);
    }

    public p116dn.RFQ3AA8 wtGiK9b() {
        return this.eszJ2B0a;
    }

    @Override // p116dn.AAnYcst
    public Object zDWsfFRp(TaskSummaryEventModel taskSummaryEventModel, Continuation continuation) {
        return fk0tr(this, taskSummaryEventModel, continuation);
    }

    @Override // p116dn.MY3jR
    public String zPJpxWz() {
        return "date ASC LIMIT 5000";
    }

    public /* synthetic */ XbU7b(p116dn.RFQ3AA8 rfq3aa8, p750yn.MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(rfq3aa8, (i10 & 2) != 0 ? new p750yn.AAnYcst() : mY3jR);
    }
}
