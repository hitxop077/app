package net.one97.paytm.smssdk;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.work.PGzD6265;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import net.one97.paytm.smssdk.communicators.SmsClassifierCommunicator;
import net.one97.paytm.smssdk.workman.SmsProcessWorker;
import p482pn.ConsentMetaData;
import p482pn.SmsRegexV2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JQAVH {
    public static p056bn.MY3jR aXYSYCVY;
    public static SmsRegexV2 ivfTYNl;
    public static boolean osx7Pl0E;
    public static p056bn.N1vNRFSd zDWsfFRp;
    public static final JQAVH eszJ2B0a = new JQAVH();
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return JQAVH.hOK23P5();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.smssdk.common.dedupe.N1vNRFSd n1vNRFSd = net.one97.paytm.smssdk.common.dedupe.N1vNRFSd.eszJ2B0a;
                Context context = this.$context;
                this.label = 1;
                if (net.one97.paytm.smssdk.common.dedupe.N1vNRFSd.zDWsfFRp(n1vNRFSd, context, null, this, 2, null) == coroutine_suspended) {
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
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JQAVH.this.zPJpxWz(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $forceReschedule;
        final /* synthetic */ boolean $isImmediateIngest;
        final /* synthetic */ Boolean $smsSdkOn;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, Boolean bool, boolean z10, boolean z11, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$smsSdkOn = bool;
            this.$forceReschedule = z10;
            this.$isImmediateIngest = z11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$context, this.$smsSdkOn, this.$forceReschedule, this.$isImmediateIngest, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:38:0x00b4  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Boolean bool;
            PGzD6265 pGzD6265ZDWsfFRp;
            p345l7.AAnYcst aAnYcst;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JQAVH jqavh = JQAVH.eszJ2B0a;
                Pair pairFIz14cTt = jqavh.fIz14cTt(this.$context);
                boolean zBooleanValue = ((Boolean) pairFIz14cTt.component1()).booleanValue();
                List list = (List) pairFIz14cTt.component2();
                if (zBooleanValue) {
                    Context context = this.$context;
                    this.label = 1;
                    obj = jqavh.zPJpxWz(context, list, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                bool = this.$smsSdkOn;
                if (bool == null && bool.booleanValue()) {
                    net.one97.paytm.smssdk.consent.RFQ3AA8 rfq3aa8 = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a;
                    Context context2 = this.$context;
                    JQAVH jqavh2 = JQAVH.eszJ2B0a;
                    if (rfq3aa8.dUI84(context2, jqavh2.qLLw0g()).size() > 0) {
                        try {
                            long jEImdmIyv = jqavh2.eImdmIyv();
                            if (this.$forceReschedule) {
                                SmsSdkUtils.eszJ2B0a.f4bPf(true);
                                aAnYcst = p345l7.AAnYcst.REPLACE;
                            } else {
                                SmsSdkUtils.eszJ2B0a.f4bPf(true);
                                aAnYcst = p345l7.AAnYcst.KEEP;
                            }
                            jqavh2.f4bPf(this.$context, jEImdmIyv, aAnYcst, this.$isImmediateIngest);
                            net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a.eszJ2B0a(this.$context).nyeBEo("sms_wm_freq", jEImdmIyv, false);
                        } catch (InterruptedException e10) {
                            e10.getMessage();
                        } catch (ExecutionException e11) {
                            e11.getMessage();
                        }
                    } else {
                        pGzD6265ZDWsfFRp = JQAVH.eszJ2B0a.zDWsfFRp(this.$context, "sms-process-worker");
                        if (pGzD6265ZDWsfFRp != null) {
                            Objects.toString(pGzD6265ZDWsfFRp.getState().getValue());
                        }
                    }
                } else {
                    pGzD6265ZDWsfFRp = JQAVH.eszJ2B0a.zDWsfFRp(this.$context, "sms-process-worker");
                    if (pGzD6265ZDWsfFRp != null) {
                        Objects.toString(pGzD6265ZDWsfFRp.getState().getValue());
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            bool = this.$smsSdkOn;
            if (bool == null) {
                pGzD6265ZDWsfFRp = JQAVH.eszJ2B0a.zDWsfFRp(this.$context, "sms-process-worker");
                if (pGzD6265ZDWsfFRp != null) {
                    Objects.toString(pGzD6265ZDWsfFRp.getState().getValue());
                }
            } else {
                pGzD6265ZDWsfFRp = JQAVH.eszJ2B0a.zDWsfFRp(this.$context, "sms-process-worker");
                if (pGzD6265ZDWsfFRp != null) {
                    Objects.toString(pGzD6265ZDWsfFRp.getState().getValue());
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final SmsClassifierCommunicator hOK23P5() {
        return eszJ2B0a.nyeBEo();
    }

    public final void aNB31q(SmsRegexV2 smsRegexV2) {
        ivfTYNl = smsRegexV2;
    }

    public final SmsRegexV2 bsO5Vo() {
        return ivfTYNl;
    }

    public final String c1pvtY() {
        return oyaOvpOs().getSSOToken();
    }

    public final void ceTXybVl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        zDWsfFRp(context, "sms-process-worker");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(context, null), 3, null);
        SmsSdkUtils.eszJ2B0a.zDWsfFRp(context);
        net.one97.paytm.smssdk.common.receiver.MY3jR.eszJ2B0a.qLLw0g(context);
    }

    public final void d3penA(Map consentStatusMap) {
        Intrinsics.checkNotNullParameter(consentStatusMap, "consentStatusMap");
        Objects.toString(consentStatusMap);
        Iterator it2 = new p299jn.MY3jR().eszJ2B0a().iterator();
        while (it2.hasNext()) {
            ((p268in.MY3jR) it2.next()).eLbhX59K(consentStatusMap);
        }
    }

    public final String dUI84() {
        String string;
        try {
            String str = (String) CollectionsKt.getOrNull(StringsKt.split$default((CharSequence) n84TFkA9(), new String[]{","}, false, 2, 2, (Object) null), 1);
            return (str == null || (string = StringsKt.trim((CharSequence) str).toString()) == null) ? "" : string;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return "https://webappsstatic.paytm.com/oclassets/sms/v12/sms_regex.json";
        }
    }

    public final int eImdmIyv() {
        return oZ7qYn().uTIfLNK0();
    }

    public final List eTQUrp() {
        return oZ7qYn().uYRSwDm();
    }

    public final void egsKh(net.one97.paytm.smssdk.consent.LNd998w listener, int i10) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.aXYSYCVY(false, i10, "FAILURE", null, null);
    }

    public final void f4bPf(Context context, long j10, p345l7.AAnYcst aAnYcst, boolean z10) {
        androidx.work.N1vNRFSd n1vNRFSdEszJ2B0a = new androidx.work.N1vNRFSd.MY3jR().eLbhX59K(true).aXYSYCVY(androidx.work.LksRT6.CONNECTED).eszJ2B0a();
        com.paytm.taskpilot.JQAVH.eszJ2B0a.eszJ2B0a(context).dUI84(p376m7.MY3jR.SMS_SDK_PERIODIC, aAnYcst, new o7.AAnYcst.MY3jR(SmsProcessWorker.class, TimeUnit.SECONDS.toMinutes(j10)).eszJ2B0a("sms-process-worker").yxejkub(n1vNRFSdEszJ2B0a).uTIfLNK0(androidx.work.MY3jR.EXPONENTIAL, rJCQt16(context), TimeUnit.MINUTES).rJCQt16(new androidx.work.XbU7b.MY3jR().ivfTYNl("IS_IMMEDIATE_INGEST_TASK", z10).eszJ2B0a()).aXYSYCVY());
    }

    public final Pair fIz14cTt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.smssdk.consent.RFQ3AA8 rfq3aa8 = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a;
        boolean zUYRSwDm = rfq3aa8.uYRSwDm(context);
        boolean z10 = false;
        boolean z11 = rfq3aa8.zDWsfFRp(context, q1ORKN()) != null;
        boolean z12 = rfq3aa8.zDWsfFRp(context, eTQUrp()) != null;
        boolean booleanFromGTM = mTWLV().getBooleanFromGTM("oauthUpsConsentVisible", false);
        boolean z13 = (zUYRSwDm || !gA0EO() || booleanFromGTM) ? false : true;
        boolean z14 = (z12 || booleanFromGTM) ? false : true;
        if (!z11 && net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a.rjljd6i(p452on.MY3jR.HOME_SETTLE)) {
            z10 = true;
        }
        ArrayList arrayList = new ArrayList();
        if (z13) {
            arrayList.addAll(eszJ2B0a.qLLw0g());
        }
        if (z10) {
            arrayList.addAll(eszJ2B0a.q1ORKN());
        }
        if (z14) {
            arrayList.addAll(eszJ2B0a.eTQUrp());
        }
        CollectionsKt.toList(arrayList);
        arrayList.toString();
        arrayList.isEmpty();
        return new Pair(Boolean.valueOf(!arrayList.isEmpty()), arrayList);
    }

    public final boolean fk0tr() {
        return oZ7qYn().rJCQt16();
    }

    public final boolean gA0EO() {
        return oZ7qYn().mTWLV();
    }

    public final void ivfTYNl(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Fragment fragmentIQPti = supportFragmentManager.iQPti("SingleConsentGlobalDialog");
        Fragment fragmentIQPti2 = supportFragmentManager.iQPti("CombinedConsentGlobalDailog");
        if (fragmentIQPti != null) {
            ((p361ln.XbU7b) fragmentIQPti).dismiss();
        }
        if (fragmentIQPti2 != null) {
            ((p361ln.RFQ3AA8) fragmentIQPti2).dismiss();
        }
    }

    public final String jAM6dcNA() {
        return oZ7qYn().rjljd6i();
    }

    public final void jdF33N(p056bn.MY3jR provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        ydGaB1bU(provider);
        Context applicationContext = provider.getContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        sgXstV(applicationContext, Boolean.valueOf(oZ7qYn().mTWLV()), false, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f8, code lost:
    
        if (r5.size() == 1) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7KrVcu(androidx.fragment.app.FragmentActivity r17, p482pn.ConsentMetaData r18, net.one97.paytm.smssdk.consent.LNd998w r19) {
        /*
            Method dump skipped, instruction units count: 595
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.JQAVH.m7KrVcu(androidx.fragment.app.FragmentActivity, pn.LNd998w, net.one97.paytm.smssdk.consent.LNd998w):void");
    }

    public final String mK94T() {
        return oyaOvpOs().getUserId();
    }

    public final p056bn.MY3jR mTWLV() {
        p056bn.MY3jR mY3jR = aXYSYCVY;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("provider");
        return null;
    }

    public final void myMyVU(boolean z10) {
        sgXstV(mTWLV().getContext(), Boolean.valueOf(oZ7qYn().mTWLV()), true, z10);
    }

    public final String n84TFkA9() {
        return oZ7qYn().zPJpxWz();
    }

    public final SmsClassifierCommunicator nyeBEo() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        try {
            Context context = mTWLV().getContext();
            if (!mTWLV().isMLDynamicModuleAvailable()) {
                return null;
            }
            Object objNewInstance = Class.forName("net.one97.paytm.ml_parser.smsClassifier.LNd998w").getDeclaredConstructor(Context.class).newInstance(context);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type net.one97.paytm.smssdk.communicators.SmsClassifierCommunicator");
            return (SmsClassifierCommunicator) objNewInstance;
        } catch (ClassNotFoundException e10) {
            e10.getMessage();
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    public final p056bn.N1vNRFSd oZ7qYn() {
        p056bn.N1vNRFSd n1vNRFSd = zDWsfFRp;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        p056bn.N1vNRFSd n1vNRFSdProvideSmsSdkConfig = oyaOvpOs().provideSmsSdkConfig();
        zDWsfFRp = n1vNRFSdProvideSmsSdkConfig;
        return n1vNRFSdProvideSmsSdkConfig;
    }

    public final List osx7Pl0E() {
        return oZ7qYn().eLbhX59K();
    }

    public final p056bn.MY3jR oyaOvpOs() {
        if (aXYSYCVY == null) {
            wtGiK9b();
        }
        return mTWLV();
    }

    public final List q1ORKN() {
        return oZ7qYn().ivfTYNl();
    }

    public final List qLLw0g() {
        return oZ7qYn().zDWsfFRp();
    }

    public final long rJCQt16(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0 ? 1L : 10L;
    }

    public final void rjljd6i(Context context, List consentKeys, net.one97.paytm.smssdk.consent.LNd998w listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentKeys, "consentKeys");
        Intrinsics.checkNotNullParameter(listener, "listener");
        net.one97.paytm.smssdk.consent.RFQ3AA8 rfq3aa8 = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        net.one97.paytm.smssdk.consent.RFQ3AA8.rjljd6i(rfq3aa8, applicationContext, consentKeys, listener, null, 8, null);
    }

    public final void rrOpSI(FragmentActivity fragmentActivity, ConsentMetaData consentMetaData, net.one97.paytm.smssdk.consent.LNd998w lNd998w) {
        p361ln.XbU7b.INSTANCE.eszJ2B0a(fragmentActivity, consentMetaData, lNd998w);
        net.one97.paytm.smssdk.common.MY3jR.C2013MY3jR c2013MY3jR = net.one97.paytm.smssdk.common.MY3jR.eszJ2B0a;
        Context applicationContext = fragmentActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        c2013MY3jR.eszJ2B0a(applicationContext).nyeBEo("global_consent_time", System.currentTimeMillis(), false);
        osx7Pl0E = true;
    }

    public final SmsClassifierCommunicator rtsRj() {
        return (SmsClassifierCommunicator) eLbhX59K.getValue();
    }

    public final int sMxPLer() {
        return oZ7qYn().q1ORKN();
    }

    public final void sVizei(FragmentActivity activity, String consentMetadataJson, net.one97.paytm.smssdk.consent.LNd998w listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(consentMetadataJson, "consentMetadataJson");
        Intrinsics.checkNotNullParameter(listener, "listener");
        SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (companion.z3luKc(applicationContext)) {
            return;
        }
        try {
            ConsentMetaData consentMetaData = (ConsentMetaData) new GsonBuilder().create().fromJson(consentMetadataJson, ConsentMetaData.class);
            Objects.toString(consentMetaData);
            Intrinsics.checkNotNull(consentMetaData);
            m7KrVcu(activity, consentMetaData, listener);
        } catch (JsonSyntaxException e10) {
            egsKh(listener, -3);
            e10.getMessage();
        }
    }

    public final void sgXstV(Context context, Boolean bool, boolean z10, boolean z11) {
        if (SmsSdkUtils.eszJ2B0a.z3luKc(context)) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new RFQ3AA8(context, bool, z10, z11, null), 3, null);
    }

    public final String uTIfLNK0() {
        return oZ7qYn().oZ7qYn();
    }

    public final int uYRSwDm() {
        return oZ7qYn().qLLw0g();
    }

    public final void wtGiK9b() {
        SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
        String str = Intrinsics.areEqual(companion.qLLw0g(), "com.paytm.business") ? "com.paytm.business.utility.smsparser.SmsSdkProviderImpl" : "net.one97.paytm.smssdk.SmsSdkProviderImpl";
        companion.qLLw0g();
        try {
            Class.forName(str).getMethod("initSmsSdk", null).invoke(null, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void ydGaB1bU(p056bn.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        aXYSYCVY = mY3jR;
    }

    public final void yiLiUsMh(Context context, String consentKey, boolean z10, net.one97.paytm.smssdk.consent.LNd998w listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(consentKey, "consentKey");
        Intrinsics.checkNotNullParameter(listener, "listener");
        net.one97.paytm.smssdk.consent.RFQ3AA8 rfq3aa8 = net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        rfq3aa8.rJCQt16(applicationContext, consentKey, z10, listener);
    }

    public final String yxejkub() {
        return oyaOvpOs().getMerchantId();
    }

    public final boolean z3luKc() {
        String strC1pvtY = c1pvtY();
        return !(strC1pvtY == null || StringsKt.isBlank(strC1pvtY));
    }

    public final PGzD6265 zDWsfFRp(Context context, String str) {
        return com.paytm.taskpilot.JQAVH.eszJ2B0a.eszJ2B0a(context).eLbhX59K(str);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b5, code lost:
    
        if (r12 == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object zPJpxWz(android.content.Context r10, java.util.List r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.smssdk.JQAVH.zPJpxWz(android.content.Context, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
