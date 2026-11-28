package net.one97.paytm.smssdk.common.arch.task.upi;

import An.N1vNRFSd;
import An.UpiSmsConfig;
import An.UpiSmsLaunchData;
import Bn.XbU7b;
import android.content.Context;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.smssdk.JQAVH;
import p086cn.TaskSummaryEventModel;
import p086cn.W7Cnq5;
import p482pn.Payload;
import p482pn.SmsRegexV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements p116dn.MY3jR {
    public static final /* synthetic */ KProperty[] q1ORKN = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(RFQ3AA8.class, "startedTime", "getStartedTime()J", 0))};
    public static final MY3jR qLLw0g = new MY3jR(null);
    public final Lazy aXYSYCVY;
    public HashMap dUI84;
    public final ReadWriteProperty eLbhX59K;
    public final p116dn.RFQ3AA8 eszJ2B0a;
    public UpiSmsConfig ivfTYNl;
    public UpiSmsLaunchData oZ7qYn;
    public List osx7Pl0E;
    public boolean rjljd6i;
    public final LNd998w zDWsfFRp;
    public final Lazy zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Payload $sms;
        int label;
        final /* synthetic */ RFQ3AA8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Payload payload, RFQ3AA8 rfq3aa8, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$sms = payload;
            this.this$0 = rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$sms, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(XbU7b.eszJ2B0a.q1ORKN(this.$sms, this.this$0.osx7Pl0E, this.this$0.dUI84));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public long aXYSYCVY;
        public long eLbhX59K;
        public int eszJ2B0a;

        public final long aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final long eLbhX59K() {
            return this.eLbhX59K;
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public final void ivfTYNl(long j10) {
            this.aXYSYCVY = j10;
        }

        public final void osx7Pl0E(long j10) {
            this.eLbhX59K = j10;
        }

        public final void zDWsfFRp(int i10) {
            this.eszJ2B0a = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {

        /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.arch.task.upi.RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2016MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ UpiSmsLaunchData $launchData;
            final /* synthetic */ N1vNRFSd $resultListener;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2016MY3jR(UpiSmsLaunchData upiSmsLaunchData, N1vNRFSd n1vNRFSd, Continuation<? super C2016MY3jR> continuation) {
                super(2, continuation);
                this.$launchData = upiSmsLaunchData;
                this.$resultListener = n1vNRFSd;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2016MY3jR(this.$launchData, this.$resultListener, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Bn.MY3jR.eszJ2B0a.zDWsfFRp();
                    dn.RFQ3AA8.LNd998w lNd998w = dn.RFQ3AA8.LNd998w.eLbhX59K;
                    lNd998w.eLbhX59K(MapsKt.hashMapOf(TuplesKt.to("flow_name", "sms_upi_upload"), TuplesKt.to("launch_data", this.$launchData), TuplesKt.to("result_listener", this.$resultListener)));
                    net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst aAnYcst = new net.one97.paytm.smssdk.common.arch.taskamanager.AAnYcst(lNd998w);
                    this.label = 1;
                    if (aAnYcst.mTWLV(this) == coroutine_suspended) {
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
                return ((C2016MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(UpiSmsLaunchData launchData, N1vNRFSd resultListener) {
            Intrinsics.checkNotNullParameter(launchData, "launchData");
            Intrinsics.checkNotNullParameter(resultListener, "resultListener");
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a()), null, null, new C2016MY3jR(launchData, resultListener, null), 3, null);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.arch.task.upi.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2017RFQ3AA8 extends ContinuationImpl {
        long J$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C2017RFQ3AA8(Continuation<? super C2017RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.eLbhX59K(this);
        }
    }

    public RFQ3AA8(p116dn.RFQ3AA8 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.eszJ2B0a = source;
        this.aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.common.arch.task.upi.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RFQ3AA8.rJCQt16();
            }
        });
        this.eLbhX59K = Delegates.INSTANCE.notNull();
        this.zDWsfFRp = new LNd998w();
        this.osx7Pl0E = CollectionsKt.emptyList();
        this.dUI84 = new HashMap();
        this.zPJpxWz = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.common.arch.task.upi.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RFQ3AA8.eImdmIyv(this.njNibPNp);
            }
        });
    }

    public static final N1vNRFSd eImdmIyv(RFQ3AA8 rfq3aa8) {
        HashMap mapEszJ2B0a = rfq3aa8.bsO5Vo().eszJ2B0a();
        Object obj = mapEszJ2B0a != null ? mapEszJ2B0a.get("result_listener") : null;
        if (obj instanceof N1vNRFSd) {
            return (N1vNRFSd) obj;
        }
        return null;
    }

    private final void eTQUrp(long j10) {
        this.eLbhX59K.setValue(this, q1ORKN[0], Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context rJCQt16() {
        return JQAVH.eszJ2B0a.mTWLV().getContext().getApplicationContext();
    }

    private final Context rtsRj() {
        return (Context) this.aXYSYCVY.getValue();
    }

    private final long sMxPLer() {
        return ((Number) this.eLbhX59K.getValue(this, q1ORKN[0])).longValue();
    }

    @Override // p116dn.MY3jR
    public net.one97.paytm.smssdk.common.arch.utils.LNd998w.AAnYcst aXYSYCVY() {
        return p116dn.MY3jR.C1321MY3jR.aXYSYCVY(this);
    }

    public p116dn.RFQ3AA8 bsO5Vo() {
        return this.eszJ2B0a;
    }

    public final Pair c1pvtY() {
        Integer maxSmsReadRangeInDays = oyaOvpOs().getMaxSmsReadRangeInDays();
        if (maxSmsReadRangeInDays != null) {
            maxSmsReadRangeInDays.intValue();
        }
        Integer maxSmsReadCount = oyaOvpOs().getMaxSmsReadCount();
        if (maxSmsReadCount != null) {
            maxSmsReadCount.intValue();
        }
        Integer maxIFSCReturnCount = oyaOvpOs().getMaxIFSCReturnCount();
        if (maxIFSCReturnCount != null) {
            maxIFSCReturnCount.intValue();
        }
        String cdnConfigUrl = oyaOvpOs().getCdnConfigUrl();
        return (cdnConfigUrl == null || cdnConfigUrl.length() == 0) ? new Pair(Boolean.FALSE, "cdnConfigUrl is either null or empty") : new Pair(Boolean.TRUE, null);
    }

    @Override // p116dn.AAnYcst
    public Object dUI84(Continuation continuation) throws net.one97.paytm.smssdk.common.arch.utils.AAnYcst {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Pair pairRJCQt16 = XbU7b.eszJ2B0a.rJCQt16(this.osx7Pl0E);
        String str = (String) pairRJCQt16.component1();
        int iIntValue = ((Number) pairRJCQt16.component2()).intValue();
        UpiSmsConfig upiSmsConfig = this.ivfTYNl;
        if (upiSmsConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfigFromCDN");
            upiSmsConfig = null;
        }
        String source = upiSmsConfig.getSource();
        UpiSmsConfig upiSmsConfig2 = this.ivfTYNl;
        if (upiSmsConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfigFromCDN");
            upiSmsConfig2 = null;
        }
        SmsRegexV2 smsRegexV2 = new SmsRegexV2(null, null, null, null, null, null, upiSmsConfig2.getVersion(), source, 63, null);
        if (iIntValue > 0 && str != null && str.length() != 0) {
            if (str.length() > 0) {
                smsRegexV2.setSenderPosRegex(str);
            }
            this.zDWsfFRp.osx7Pl0E(System.currentTimeMillis() - jCurrentTimeMillis);
            return smsRegexV2;
        }
        getName();
        throw new net.one97.paytm.smssdk.common.arch.utils.AAnYcst("ifsc maps in actions lists are empty or null. task: " + getName(), null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p116dn.AAnYcst
    public Object eLbhX59K(Continuation continuation) throws net.one97.paytm.smssdk.common.arch.utils.MY3jR {
        C2017RFQ3AA8 c2017rfq3aa8;
        RFQ3AA8 rfq3aa8;
        long j10;
        if (continuation instanceof C2017RFQ3AA8) {
            c2017rfq3aa8 = (C2017RFQ3AA8) continuation;
            int i10 = c2017rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2017rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                c2017rfq3aa8 = new C2017RFQ3AA8(continuation);
            }
        } else {
            c2017rfq3aa8 = new C2017RFQ3AA8(continuation);
        }
        Object objUTIfLNK0 = c2017rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c2017rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objUTIfLNK0);
            getName();
            long jCurrentTimeMillis = System.currentTimeMillis();
            String cdnConfigUrl = oyaOvpOs().getCdnConfigUrl();
            if (cdnConfigUrl == null) {
                getName();
                throw new net.one97.paytm.smssdk.common.arch.utils.MY3jR("cdnConfigUrl is null for task: " + getName(), null, 2, null);
            }
            getName();
            XbU7b xbU7b = XbU7b.eszJ2B0a;
            Context contextRtsRj = rtsRj();
            Intrinsics.checkNotNullExpressionValue(contextRtsRj, "<get-context>(...)");
            c2017rfq3aa8.L$0 = this;
            c2017rfq3aa8.J$0 = jCurrentTimeMillis;
            c2017rfq3aa8.label = 1;
            objUTIfLNK0 = xbU7b.uTIfLNK0(contextRtsRj, cdnConfigUrl, c2017rfq3aa8);
            if (objUTIfLNK0 == coroutine_suspended) {
                return coroutine_suspended;
            }
            rfq3aa8 = this;
            j10 = jCurrentTimeMillis;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = c2017rfq3aa8.J$0;
            rfq3aa8 = (RFQ3AA8) c2017rfq3aa8.L$0;
            ResultKt.throwOnFailure(objUTIfLNK0);
        }
        UpiSmsConfig upiSmsConfig = (UpiSmsConfig) objUTIfLNK0;
        if (upiSmsConfig == null) {
            rfq3aa8.getName();
            throw new net.one97.paytm.smssdk.common.arch.utils.MY3jR("Config fetched from CDN is null for task: " + rfq3aa8.getName(), null, 2, null);
        }
        rfq3aa8.ivfTYNl = upiSmsConfig;
        rfq3aa8.getName();
        XbU7b xbU7b2 = XbU7b.eszJ2B0a;
        UpiSmsConfig upiSmsConfig2 = rfq3aa8.ivfTYNl;
        if (upiSmsConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConfigFromCDN");
            upiSmsConfig2 = null;
        }
        List listOyaOvpOs = xbU7b2.oyaOvpOs(upiSmsConfig2);
        rfq3aa8.osx7Pl0E = listOyaOvpOs;
        if (listOyaOvpOs.isEmpty()) {
            rfq3aa8.getName();
            throw new net.one97.paytm.smssdk.common.arch.utils.MY3jR("action items list in config is empty for task: " + rfq3aa8.getName(), null, 2, null);
        }
        rfq3aa8.getName();
        rfq3aa8.osx7Pl0E.size();
        rfq3aa8.dUI84 = xbU7b2.jAM6dcNA(rfq3aa8.osx7Pl0E);
        rfq3aa8.getName();
        rfq3aa8.zDWsfFRp.ivfTYNl(System.currentTimeMillis() - j10);
        return Unit.INSTANCE;
    }

    @Override // p116dn.AAnYcst
    public Object eszJ2B0a(Throwable th2, Continuation continuation) {
        getName();
        th2.getMessage();
        if (th2 instanceof net.one97.paytm.smssdk.common.arch.utils.N1vNRFSd) {
            String message = th2.getMessage();
            if (message == null) {
                message = "an exception occurred: " + th2;
            }
            jAM6dcNA(new An.XbU7b.MY3jR(message, (Exception) th2));
        } else {
            jAM6dcNA(new An.XbU7b.MY3jR("an exception occurred. exception: " + th2.getMessage(), new Exception(th2)));
        }
        return Unit.INSTANCE;
    }

    @Override // p116dn.AAnYcst
    public String getName() {
        return "UpiSmsTask";
    }

    @Override // p116dn.AAnYcst
    public Object ivfTYNl(Payload payload, Continuation continuation) {
        return HicDZW.dUI84(Q5YIo.eszJ2B0a(), new AAnYcst(payload, this, null), continuation);
    }

    public final void jAM6dcNA(An.XbU7b result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.rjljd6i) {
            return;
        }
        Bn.MY3jR.eszJ2B0a.ivfTYNl(result instanceof An.XbU7b.AAnYcst, this.osx7Pl0E.isEmpty() ? CollectionsKt.emptyList() : Bn.MY3jR.eszJ2B0a.eszJ2B0a(this.osx7Pl0E));
        N1vNRFSd n1vNRFSdN84TFkA9 = n84TFkA9();
        if (n1vNRFSdN84TFkA9 != null) {
            n1vNRFSdN84TFkA9.eszJ2B0a(result);
        }
        this.rjljd6i = true;
    }

    public final void mK94T(UpiSmsLaunchData upiSmsLaunchData) {
        Intrinsics.checkNotNullParameter(upiSmsLaunchData, "<set-?>");
        this.oZ7qYn = upiSmsLaunchData;
    }

    public final N1vNRFSd n84TFkA9() {
        return (N1vNRFSd) this.zPJpxWz.getValue();
    }

    @Override // p116dn.AAnYcst
    public Object oZ7qYn(p086cn.N1vNRFSd n1vNRFSd, Continuation continuation) {
        getName();
        List listEszJ2B0a = n1vNRFSd.eszJ2B0a();
        listEszJ2B0a.size();
        this.zDWsfFRp.zDWsfFRp(listEszJ2B0a.size());
        Integer maxIFSCReturnCount = oyaOvpOs().getMaxIFSCReturnCount();
        XbU7b.eszJ2B0a.sMxPLer(this.dUI84, (maxIFSCReturnCount == null || maxIFSCReturnCount.intValue() < 1) ? 10 : maxIFSCReturnCount.intValue());
        Objects.toString(this.dUI84);
        jAM6dcNA(new An.XbU7b.AAnYcst(this.dUI84));
        Bn.MY3jR mY3jR = Bn.MY3jR.eszJ2B0a;
        mY3jR.eLbhX59K(this.dUI84, mY3jR.aXYSYCVY(this.osx7Pl0E));
        return Unit.INSTANCE;
    }

    @Override // p116dn.AAnYcst
    public void osx7Pl0E(String failureReason) {
        String str;
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        getName();
        if (failureReason.length() > 0) {
            str = " reason: " + failureReason;
        } else {
            str = "";
        }
        jAM6dcNA(new An.XbU7b.MY3jR("pre-condition check failed." + str, null, 2, null));
    }

    public final UpiSmsLaunchData oyaOvpOs() {
        UpiSmsLaunchData upiSmsLaunchData = this.oZ7qYn;
        if (upiSmsLaunchData != null) {
            return upiSmsLaunchData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLaunchData");
        return null;
    }

    @Override // p116dn.MY3jR
    public String q1ORKN() {
        return p116dn.MY3jR.C1321MY3jR.eszJ2B0a(this);
    }

    @Override // p116dn.MY3jR
    public p086cn.AAnYcst qLLw0g() {
        Integer maxSmsReadRangeInDays = oyaOvpOs().getMaxSmsReadRangeInDays();
        int iIntValue = (maxSmsReadRangeInDays == null || maxSmsReadRangeInDays.intValue() < 1) ? 45 : maxSmsReadRangeInDays.intValue();
        Calendar calendar = Calendar.getInstance();
        calendar.add(5, -iIntValue);
        return new p086cn.AAnYcst(new W7Cnq5.MY3jR(calendar.getTimeInMillis()), W7Cnq5.AAnYcst.eszJ2B0a);
    }

    @Override // p116dn.AAnYcst
    public boolean rjljd6i() {
        getName();
        HashMap mapEszJ2B0a = bsO5Vo().eszJ2B0a();
        Object obj = mapEszJ2B0a != null ? mapEszJ2B0a.get("launch_data") : null;
        UpiSmsLaunchData upiSmsLaunchData = obj instanceof UpiSmsLaunchData ? (UpiSmsLaunchData) obj : null;
        if (upiSmsLaunchData == null) {
            getName();
            jAM6dcNA(new An.XbU7b.MY3jR("unable to load launch data", null, 2, null));
            return false;
        }
        mK94T(upiSmsLaunchData);
        getName();
        Objects.toString(oyaOvpOs());
        Pair pairC1pvtY = c1pvtY();
        boolean zBooleanValue = ((Boolean) pairC1pvtY.component1()).booleanValue();
        String str = (String) pairC1pvtY.component2();
        if (zBooleanValue) {
            getName();
            eTQUrp(System.currentTimeMillis());
            getName();
            sMxPLer();
            return true;
        }
        getName();
        jAM6dcNA(new An.XbU7b.MY3jR("launch data invalid. reason: " + str, null, 2, null));
        return false;
    }

    @Override // p116dn.AAnYcst
    public Object zDWsfFRp(TaskSummaryEventModel taskSummaryEventModel, Continuation continuation) {
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        xbU7b.ivfTYNl();
        taskSummaryEventModel.setAvgBodyNegProcessTime(Boxing.boxLong(xbU7b.uYRSwDm().aXYSYCVY()));
        taskSummaryEventModel.setAvgBodyPosProcessTime(Boxing.boxLong(xbU7b.uYRSwDm().eLbhX59K()));
        taskSummaryEventModel.setSmsCount(this.zDWsfFRp.eszJ2B0a());
        taskSummaryEventModel.setLastSyncTime(Boxing.boxLong(this.zDWsfFRp.aXYSYCVY()));
        taskSummaryEventModel.setTimeSinceLastWmWakeup(Boxing.boxLong(this.zDWsfFRp.eLbhX59K()));
        taskSummaryEventModel.setSmsBatchLimit(Boxing.boxInt(0));
        taskSummaryEventModel.setUploadSmsDbSize(Boxing.boxInt(0));
        JQAVH.eszJ2B0a.oyaOvpOs().pushTaskSummaryEvent(taskSummaryEventModel);
        return Unit.INSTANCE;
    }

    @Override // p116dn.MY3jR
    public String zPJpxWz() {
        Integer maxSmsReadCount = oyaOvpOs().getMaxSmsReadCount();
        return "date DESC LIMIT " + ((maxSmsReadCount == null || maxSmsReadCount.intValue() < 1) ? 500 : maxSmsReadCount.intValue());
    }
}
