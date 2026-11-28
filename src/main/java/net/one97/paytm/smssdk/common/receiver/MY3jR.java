package net.one97.paytm.smssdk.common.receiver;

import Ac.HicDZW;
import android.content.ComponentName;
import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.utility.permission.VVpVRy;
import java.nio.charset.Charset;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import net.one97.paytm.smssdk.consent.RFQ3AA8;
import p452on.SmsReceiverPayload;
import p482pn.CommonSmsRegex;
import p482pn.JmXmcSi;
import p482pn.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ SmsReceiverPayload $smsPayload;
        final /* synthetic */ long $startTime;
        private /* synthetic */ Object L$0;
        boolean Z$0;
        boolean Z$1;
        int label;

        /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.receiver.MY3jR$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2025AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ CommonSmsRegex $commonSmsRegex;
            final /* synthetic */ Context $context;
            final /* synthetic */ SmsReceiverPayload $smsPayload;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2025AAnYcst(SmsReceiverPayload smsReceiverPayload, Context context, CommonSmsRegex commonSmsRegex, Continuation<? super C2025AAnYcst> continuation) {
                super(2, continuation);
                this.$smsPayload = smsReceiverPayload;
                this.$context = context;
                this.$commonSmsRegex = commonSmsRegex;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2025AAnYcst(this.$smsPayload, this.$context, this.$commonSmsRegex, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Objects.toString(this.$smsPayload);
                    net.one97.paytm.smssdk.recharge.work.AAnYcst aAnYcst = net.one97.paytm.smssdk.recharge.work.AAnYcst.eszJ2B0a;
                    boolean zIvfTYNl = aAnYcst.ivfTYNl(this.$smsPayload);
                    boolean zOsx7Pl0E = aAnYcst.osx7Pl0E(this.$context, this.$smsPayload);
                    if (zIvfTYNl && !zOsx7Pl0E) {
                        Context context = this.$context;
                        SmsReceiverPayload smsReceiverPayload = this.$smsPayload;
                        CommonSmsRegex commonSmsRegex = this.$commonSmsRegex;
                        this.label = 1;
                        if (aAnYcst.dUI84(context, smsReceiverPayload, commonSmsRegex, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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
                return ((C2025AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.receiver.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C2026MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ CommonSmsRegex $commonSmsRegex;
            final /* synthetic */ Context $context;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C2026MY3jR(Context context, CommonSmsRegex commonSmsRegex, Continuation<? super C2026MY3jR> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$commonSmsRegex = commonSmsRegex;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C2026MY3jR(this.$context, this.$commonSmsRegex, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    net.one97.paytm.smssdk.fraud.work.AAnYcst.MY3jR mY3jR = net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a;
                    Context context = this.$context;
                    CommonSmsRegex commonSmsRegex = this.$commonSmsRegex;
                    this.label = 1;
                    if (mY3jR.zDWsfFRp(context, commonSmsRegex, this) == coroutine_suspended) {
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
                return ((C2026MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(SmsReceiverPayload smsReceiverPayload, Context context, long j10, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$smsPayload = smsReceiverPayload;
            this.$context = context;
            this.$startTime = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$smsPayload, this.$context, this.$startTime, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean zRjljd6i;
            QLaNltKD qLaNltKD;
            boolean z10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD2 = (QLaNltKD) this.L$0;
                zRjljd6i = net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a.rjljd6i(p452on.MY3jR.BROADCAST_RECEIVER);
                boolean zOsx7Pl0E = net.one97.paytm.smssdk.recharge.helper.MY3jR.eszJ2B0a.osx7Pl0E();
                if (!zRjljd6i && !zOsx7Pl0E) {
                    return Unit.INSTANCE;
                }
                if (this.$smsPayload.getMsgBody().length() > 0) {
                    MY3jR mY3jR = MY3jR.eszJ2B0a;
                    if (!mY3jR.eLbhX59K(this.$context).eszJ2B0a()) {
                        return Unit.INSTANCE;
                    }
                    MY3jR.rjljd6i(mY3jR, this.$smsPayload.getFlow() + "_start", System.currentTimeMillis() - this.$startTime, null, 4, null);
                    Context context = this.$context;
                    this.L$0 = qLaNltKD2;
                    this.Z$0 = zRjljd6i;
                    this.Z$1 = zOsx7Pl0E;
                    this.label = 1;
                    Object objAXYSYCVY = mY3jR.aXYSYCVY(context, this);
                    if (objAXYSYCVY == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    qLaNltKD = qLaNltKD2;
                    obj = objAXYSYCVY;
                    z10 = zOsx7Pl0E;
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = this.Z$1;
            zRjljd6i = this.Z$0;
            qLaNltKD = (QLaNltKD) this.L$0;
            ResultKt.throwOnFailure(obj);
            CommonSmsRegex commonSmsRegex = (CommonSmsRegex) obj;
            if (commonSmsRegex == null) {
                commonSmsRegex = new CommonSmsRegex(null, null, 3, null);
            }
            commonSmsRegex.toString();
            if (zRjljd6i && commonSmsRegex.getFraudSmsRegex() != null) {
                Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.aXYSYCVY(), null, new C2026MY3jR(this.$context, commonSmsRegex, null), 2, null);
            }
            if (z10) {
                Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.eszJ2B0a(), null, new C2025AAnYcst(this.$smsPayload, this.$context, commonSmsRegex, null), 2, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.smssdk.common.receiver.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C2027MY3jR implements PaytmCommonApiListener {
        public final /* synthetic */ SFMiYa njNibPNp;

        public C2027MY3jR(SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            NetworkCustomError.ErrorType errorType = networkCustomError != null ? networkCustomError.getErrorType() : null;
            if (networkCustomError != null) {
                networkCustomError.getMessage();
            }
            Objects.toString(errorType);
            if (this.njNibPNp.isActive()) {
                this.njNibPNp.resumeWith(Result.m429constructorimpl(null));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof CommonSmsRegex) {
                byte[] data = ((CommonSmsRegex) iJRPaytmDataModel).getNetworkResponse().data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                new String(data, charsetForName);
                if (this.njNibPNp.isActive()) {
                    this.njNibPNp.resumeWith(Result.m429constructorimpl(iJRPaytmDataModel));
                }
            }
        }
    }

    public static /* synthetic */ void rjljd6i(MY3jR mY3jR, String str, long j10, Long l10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            l10 = null;
        }
        mY3jR.oZ7qYn(str, j10, l10);
    }

    public final Object aXYSYCVY(Context context, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        C2027MY3jR c2027MY3jR = new C2027MY3jR(vI3TfJlk);
        JQAVH jqavh = JQAVH.eszJ2B0a;
        CJRCommonNetworkCall cJRCommonNetworkCallAXYSYCVY = net.one97.paytm.smssdk.MY3jR.eszJ2B0a.aXYSYCVY(context, c2027MY3jR, jqavh.oyaOvpOs().getStringFromGTM(p497q7.SFMiYa.KEY_COMMON_REGEX_CLOUD_URL, "https://webappsstatic.paytm.com/oclassets/sms/common/v6/regex.json"), StringsKt.toIntOrNull(jqavh.oyaOvpOs().getStringFromGTM(p497q7.SFMiYa.KEY_COMMON_REGEX_REQUEST_TIMEOUT, p497q7.SFMiYa.DEFAULT_COMMON_REGEX_REQUEST_TIMEOUT)), StringsKt.toIntOrNull(jqavh.oyaOvpOs().getStringFromGTM(p497q7.SFMiYa.KEY_COMMON_REGEX_RETRY_COUNT, "0")), "SmsSdkReceiver", Boxing.boxBoolean(true), "sms-realtime");
        if (cJRCommonNetworkCallAXYSYCVY != null) {
            cJRCommonNetworkCallAXYSYCVY.performNetworkRequest();
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final void dUI84(Context context, ComponentName component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(component, "component");
        JQAVH.eszJ2B0a.oyaOvpOs().sendPulseEvent(new p572sn.MY3jR("common_sms_receiver_state", p497q7.SFMiYa.PARAM_TYPE_UPDATE, "", String.valueOf(context.getPackageManager().getComponentEnabledSetting(component)), null, null, 48, null));
    }

    public final NUIvmoc eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (JQAVH.eszJ2B0a.oyaOvpOs().getSSOToken() == null) {
            return new NUIvmoc(false, "User not logged in.");
        }
        if (p497q7.Lx1jI.j7Fl83(context)) {
            return new NUIvmoc(false, "User session is expired!");
        }
        if (p497q7.Lx1jI.wzitIAJ8() < 23 || VVpVRy.eLbhX59K(context, "android.permission.READ_SMS")) {
            return !RFQ3AA8.eszJ2B0a.eLbhX59K("ocl.permission.universal.sms_read_consent") ? new NUIvmoc(false, "Sms read consent not available.") : new NUIvmoc(true, null, 2, null);
        }
        return new NUIvmoc(false, "Read sms permission not given.");
    }

    public final boolean eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return eLbhX59K(context).eszJ2B0a() && (net.one97.paytm.smssdk.fraud.work.AAnYcst.eszJ2B0a.rjljd6i(p452on.MY3jR.BROADCAST_RECEIVER) || net.one97.paytm.smssdk.recharge.helper.MY3jR.eszJ2B0a.osx7Pl0E());
    }

    public final NUIvmoc ivfTYNl(Context context, CommonSmsRegex commonSmsRegex) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new NUIvmoc(true, null, 2, null);
    }

    public final void oZ7qYn(String eventName, long j10, Long l10) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        JQAVH.eszJ2B0a.oyaOvpOs().pushEvent(new JmXmcSi(j10, SmsSdkUtils.eszJ2B0a.uYRSwDm(), 0, 1, null, null, null, null, l10, null, Long.valueOf(j10), eventName, null, null, null, null, null, null, null, null, null, 2093808, null));
    }

    public final boolean osx7Pl0E(Context context, ComponentName component, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(component, "component");
        int componentEnabledSetting = context.getPackageManager().getComponentEnabledSetting(component);
        if (componentEnabledSetting == 1 && z10) {
            return true;
        }
        return componentEnabledSetting == 2 && !z10;
    }

    public final void qLLw0g(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zEszJ2B0a = eszJ2B0a(context);
        ComponentName componentName = new ComponentName(context, (Class<?>) CommonSmsListener.class);
        if (osx7Pl0E(context, componentName, zEszJ2B0a)) {
            return;
        }
        try {
            context.getPackageManager().setComponentEnabledSetting(componentName, zEszJ2B0a ? 1 : 2, 1);
            dUI84(context, componentName);
        } catch (Exception e10) {
            e10.getMessage();
            HicDZW.zDWsfFRp(e10);
        }
    }

    public final NUIvmoc zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (p497q7.Lx1jI.wzitIAJ8() < 23 || VVpVRy.eLbhX59K(context, "android.permission.READ_CONTACTS")) {
            return !RFQ3AA8.eszJ2B0a.eLbhX59K("ocl.user.consent.security_center_autoscan_enabled") ? new NUIvmoc(false, "Sms auto scan consent not available.") : new NUIvmoc(true, null, 2, null);
        }
        return new NUIvmoc(false, "Contacts permission not given.");
    }

    public final Object zPJpxWz(Context context, long j10, SmsReceiverPayload smsReceiverPayload, Continuation continuation) {
        Object objELbhX59K = S104V.eLbhX59K(new AAnYcst(smsReceiverPayload, context, j10, null), continuation);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }
}
