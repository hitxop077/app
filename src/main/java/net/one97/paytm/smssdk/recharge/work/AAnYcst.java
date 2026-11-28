package net.one97.paytm.smssdk.recharge.work;

import Ac.HicDZW;
import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.LV4CzgpJ;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import p452on.SmsReceiverPayload;
import p482pn.CommonSmsRegex;
import p482pn.NUIvmoc;
import p603tn.RFQ3AA8;
import p692wn.RechargeSmsData;
import p692wn.RechargeSmsRegex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.recharge.work.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AAnYcst.oZ7qYn();
        }
    });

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
            return AAnYcst.this.dUI84(null, null, null, this);
        }
    }

    public static /* synthetic */ Pair eLbhX59K(AAnYcst aAnYcst, Context context, RechargeSmsData rechargeSmsData, RechargeSmsRegex rechargeSmsRegex, p603tn.AAnYcst aAnYcst2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            aAnYcst2 = RFQ3AA8.eszJ2B0a.eszJ2B0a(context);
        }
        return aAnYcst.aXYSYCVY(context, rechargeSmsData, rechargeSmsRegex, aAnYcst2);
    }

    public static final net.one97.paytm.smssdk.recharge.repository.RFQ3AA8 oZ7qYn() {
        return new net.one97.paytm.smssdk.recharge.repository.RFQ3AA8();
    }

    public final Pair aXYSYCVY(Context context, RechargeSmsData smsData, RechargeSmsRegex rechargeSmsRegex, p603tn.AAnYcst ruAlertingSystem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(smsData, "smsData");
        Intrinsics.checkNotNullParameter(rechargeSmsRegex, "rechargeSmsRegex");
        Intrinsics.checkNotNullParameter(ruAlertingSystem, "ruAlertingSystem");
        p603tn.MY3jR mY3jRZPJpxWz = zPJpxWz(smsData);
        if (mY3jRZPJpxWz == null) {
            return new Pair(Boolean.FALSE, "Unable to process sms data, templateId/senderId/msgBody might be empty");
        }
        boolean zEszJ2B0a = ruAlertingSystem.eszJ2B0a(mY3jRZPJpxWz, rechargeSmsRegex.getTemplates());
        p721xn.MY3jR.eLbhX59K("RechargeSmsProcessor", "Alerting System Enabled: " + zEszJ2B0a);
        if (zEszJ2B0a) {
            return ruAlertingSystem.eLbhX59K(mY3jRZPJpxWz);
        }
        p721xn.MY3jR.eLbhX59K("RechargeSmsProcessor", "Alerting System is not enabled for the given smsData");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object dUI84(Context context, SmsReceiverPayload smsReceiverPayload, CommonSmsRegex commonSmsRegex, Continuation continuation) {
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
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                NUIvmoc nUIvmocIvfTYNl = net.one97.paytm.smssdk.common.receiver.MY3jR.eszJ2B0a.ivfTYNl(context, commonSmsRegex);
                if (nUIvmocIvfTYNl.eszJ2B0a()) {
                    mY3jR.label = 1;
                    if (rjljd6i(context, smsReceiverPayload, commonSmsRegex, mY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    p721xn.MY3jR.eLbhX59K("launchRechargeSmsProcessor", "Could not start work. Exiting. Reason: " + nUIvmocIvfTYNl.aXYSYCVY());
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e10) {
            p721xn.MY3jR.zDWsfFRp("RechargeSmsProcessor", "Exception Occurred while executing Recharge SMS Processor Job", e10);
            if (!(e10 instanceof LV4CzgpJ)) {
                HicDZW.zDWsfFRp(e10);
            }
        }
        return Unit.INSTANCE;
    }

    public final boolean ivfTYNl(SmsReceiverPayload smsPayload) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(smsPayload, "smsPayload");
        SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
        if (companion.gA0EO(JQAVH.eszJ2B0a.oyaOvpOs().getContext())) {
            return true;
        }
        try {
            boolValueOf = Boolean.valueOf(companion.fk0tr(smsPayload.getMsgFrom()));
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            p721xn.MY3jR.zDWsfFRp("tryWithReturn", message, e10);
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final boolean osx7Pl0E(Context context, SmsReceiverPayload currentSms) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentSms, "currentSms");
        try {
            Long msgTimestamp = currentSms.getMsgTimestamp();
            return (msgTimestamp != null ? msgTimestamp.longValue() : System.currentTimeMillis()) <= SmsSdkUtils.eszJ2B0a.jAM6dcNA(context);
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            return false;
        }
    }

    public final Object rjljd6i(Context context, SmsReceiverPayload smsReceiverPayload, CommonSmsRegex commonSmsRegex, Continuation continuation) {
        RechargeSmsRegex rechargeSmsRegexEszJ2B0a;
        p721xn.MY3jR.eLbhX59K("RechargeSmsProcessor", "Starting Work");
        if ((commonSmsRegex == null || (rechargeSmsRegexEszJ2B0a = commonSmsRegex.getRechargeSmsRegex()) == null) && (rechargeSmsRegexEszJ2B0a = zDWsfFRp().eszJ2B0a()) == null) {
            throw new IllegalArgumentException("Unable to load Recharge SMS Regex");
        }
        RechargeSmsRegex rechargeSmsRegex = rechargeSmsRegexEszJ2B0a;
        net.one97.paytm.smssdk.recharge.helper.MY3jR mY3jR = net.one97.paytm.smssdk.recharge.helper.MY3jR.eszJ2B0a;
        RechargeSmsData rechargeSmsDataZDWsfFRp = mY3jR.zDWsfFRp(context, smsReceiverPayload);
        if (rechargeSmsDataZDWsfFRp == null) {
            p721xn.MY3jR.eLbhX59K("RechargeSmsProcessor", "SMS Data is NULL. Exiting.");
            return Unit.INSTANCE;
        }
        if (!mY3jR.eLbhX59K(rechargeSmsDataZDWsfFRp, rechargeSmsRegex)) {
            p721xn.MY3jR.eLbhX59K("RechargeSmsProcessor", "SMS is not a Valid Financial SMS. Exiting.");
            return Unit.INSTANCE;
        }
        Pair pairELbhX59K = eLbhX59K(this, context, rechargeSmsDataZDWsfFRp, rechargeSmsRegex, null, 8, null);
        rechargeSmsDataZDWsfFRp.setNotificationShown(pairELbhX59K != null ? (Boolean) pairELbhX59K.getFirst() : null);
        rechargeSmsDataZDWsfFRp.setNotificationError(pairELbhX59K != null ? (String) pairELbhX59K.getSecond() : null);
        p721xn.MY3jR.eLbhX59K("RechargeSmsProcessor", "SMS is a Valid Financial SMS. Uploading to Ingest.");
        Object objZPJpxWz = mY3jR.zPJpxWz(context, rechargeSmsDataZDWsfFRp, continuation);
        return objZPJpxWz == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZPJpxWz : Unit.INSTANCE;
    }

    public final net.one97.paytm.smssdk.recharge.repository.MY3jR zDWsfFRp() {
        return (net.one97.paytm.smssdk.recharge.repository.MY3jR) aXYSYCVY.getValue();
    }

    public final p603tn.MY3jR zPJpxWz(RechargeSmsData rechargeSmsData) {
        String smsBody;
        String smsSenderID;
        String smsTemplateId = rechargeSmsData.getSmsTemplateId();
        if (smsTemplateId == null || (smsBody = rechargeSmsData.getSmsBody()) == null || (smsSenderID = rechargeSmsData.getSmsSenderID()) == null) {
            return null;
        }
        p603tn.MY3jR mY3jR = new p603tn.MY3jR(smsBody, smsSenderID, smsTemplateId, rechargeSmsData.getSmsReceiverNumber(), rechargeSmsData.getSmsReceiverOperator());
        mY3jR.toString();
        return mY3jR;
    }
}
