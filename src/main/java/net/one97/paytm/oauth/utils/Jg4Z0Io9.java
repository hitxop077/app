package net.one97.paytm.oauth.utils;

import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import androidx.navigation.internal.BX.meAnPBps;
import com.google.gson.Gson;
import com.paytm.network.model.Header;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.PSPInfo;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.asynctask.SilentDebPollingWorker;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class Jg4Z0Io9 {
    public static CountDownTimer aXYSYCVY;
    public static final Jg4Z0Io9 eszJ2B0a = new Jg4Z0Io9();
    public static final Map eLbhX59K = MapsKt.mapOf(TuplesKt.to(1, "("), TuplesKt.to(2, " "), TuplesKt.to(3, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER));
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ int $bindingTimeout;
        final /* synthetic */ Ref.IntRef $currentTimeRemaining;
        final /* synthetic */ ArrayList<p475pg.PGzD6265> $multiPspSilentData;
        final /* synthetic */ androidx.work.XbU7b.MY3jR $silentDebData;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends CountDownTimer {
            public final /* synthetic */ int aXYSYCVY;
            public final /* synthetic */ androidx.work.XbU7b.MY3jR eLbhX59K;
            public final /* synthetic */ Ref.IntRef eszJ2B0a;
            public final /* synthetic */ ArrayList zDWsfFRp;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Ref.IntRef intRef, int i10, androidx.work.XbU7b.MY3jR mY3jR, ArrayList arrayList, long j10) {
                super(j10, 1000L);
                this.eszJ2B0a = intRef;
                this.aXYSYCVY = i10;
                this.eLbhX59K = mY3jR;
                this.zDWsfFRp = arrayList;
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                SilentDebPollingWorker.INSTANCE.eszJ2B0a();
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j10) {
                SilentDebPollingWorker.Companion mY3jR = SilentDebPollingWorker.INSTANCE;
                mY3jR.eszJ2B0a();
                this.eszJ2B0a.element = (int) (j10 / ((long) 1000));
                if (((long) this.aXYSYCVY) - j10 == 15000) {
                    mY3jR.eszJ2B0a();
                    this.eLbhX59K.q1ORKN("psp_ids_info", new Gson().toJson(this.zDWsfFRp));
                    Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                    jg4Z0Io9.n84TFkA9(this.eLbhX59K, false, this.eszJ2B0a.element);
                    CountDownTimer countDownTimerOyaOvpOs = jg4Z0Io9.oyaOvpOs();
                    if (countDownTimerOyaOvpOs != null) {
                        countDownTimerOyaOvpOs.cancel();
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(int i10, Ref.IntRef intRef, androidx.work.XbU7b.MY3jR mY3jR, ArrayList<p475pg.PGzD6265> arrayList, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$bindingTimeout = i10;
            this.$currentTimeRemaining = intRef;
            this.$silentDebData = mY3jR;
            this.$multiPspSilentData = arrayList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$bindingTimeout, this.$currentTimeRemaining, this.$silentDebData, this.$multiPspSilentData, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            jg4Z0Io9.c1pvtY(new MY3jR(this.$currentTimeRemaining, this.$bindingTimeout, this.$silentDebData, this.$multiPspSilentData, ((long) this.$bindingTimeout) * 1000));
            CountDownTimer countDownTimerOyaOvpOs = jg4Z0Io9.oyaOvpOs();
            if (countDownTimerOyaOvpOs != null) {
                countDownTimerOyaOvpOs.start();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class MY3jR implements p445og.LNd998w {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa aXYSYCVY;
        public final /* synthetic */ AAnYcst eszJ2B0a;

        public MY3jR(AAnYcst aAnYcst, kotlinx.coroutines.SFMiYa sFMiYa) {
            this.eszJ2B0a = aAnYcst;
            this.aXYSYCVY = sFMiYa;
        }

        @Override // p445og.LNd998w
        public void ceTXybVl() {
            this.eszJ2B0a.cancel();
            if (this.aXYSYCVY.isActive()) {
                kotlinx.coroutines.SFMiYa sFMiYa = this.aXYSYCVY;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(Unit.INSTANCE));
            }
        }

        @Override // p445og.LNd998w
        public void mTWLV(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            SilentDebPollingWorker.INSTANCE.eszJ2B0a();
            this.eszJ2B0a.cancel();
            if (this.aXYSYCVY.isActive()) {
                kotlinx.coroutines.SFMiYa sFMiYa = this.aXYSYCVY;
                if (reason.length() == 0) {
                    reason = "Unknown error";
                }
                Exception exc = new Exception(reason);
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(exc)));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.IntRef $currentTimeRemaining;
        final /* synthetic */ ArrayList<p475pg.PGzD6265> $multiPSPData;
        final /* synthetic */ ArrayList<p475pg.PGzD6265> $multiPspSilentData;
        final /* synthetic */ androidx.work.XbU7b.MY3jR $silentDebData;
        final /* synthetic */ String $smsDelay;
        final /* synthetic */ String $smscNumber;
        final /* synthetic */ String $subscriptionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, ArrayList<p475pg.PGzD6265> arrayList, String str2, String str3, androidx.work.XbU7b.MY3jR mY3jR, ArrayList<p475pg.PGzD6265> arrayList2, Ref.IntRef intRef, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$subscriptionId = str;
            this.$multiPSPData = arrayList;
            this.$smscNumber = str2;
            this.$smsDelay = str3;
            this.$silentDebData = mY3jR;
            this.$multiPspSilentData = arrayList2;
            this.$currentTimeRemaining = intRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$subscriptionId, this.$multiPSPData, this.$smscNumber, this.$smsDelay, this.$silentDebData, this.$multiPspSilentData, this.$currentTimeRemaining, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            N1vNRFSd n1vNRFSd;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                SilentDebPollingWorker.INSTANCE.eszJ2B0a();
                Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
                String str = this.$subscriptionId;
                ArrayList<p475pg.PGzD6265> arrayList = this.$multiPSPData;
                String str2 = this.$smscNumber;
                String str3 = this.$smsDelay;
                this.label = 1;
                n1vNRFSd = this;
                if (jg4Z0Io9.sMxPLer(str, arrayList, str2, str3, n1vNRFSd) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                n1vNRFSd = this;
            }
            n1vNRFSd.$silentDebData.q1ORKN("psp_ids_info", new Gson().toJson(n1vNRFSd.$multiPspSilentData));
            SilentDebPollingWorker.INSTANCE.eszJ2B0a();
            Objects.toString(n1vNRFSd.$multiPspSilentData);
            Jg4Z0Io9.eszJ2B0a.n84TFkA9(n1vNRFSd.$silentDebData, false, n1vNRFSd.$currentTimeRemaining.element);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Jg4Z0Io9.this.sMxPLer(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class XbU7b implements p445og.LNd998w {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ androidx.work.XbU7b.MY3jR eLbhX59K;
        public final /* synthetic */ Ref.BooleanRef eszJ2B0a;
        public final /* synthetic */ Ref.IntRef zDWsfFRp;

        public XbU7b(Ref.BooleanRef booleanRef, String str, androidx.work.XbU7b.MY3jR mY3jR, Ref.IntRef intRef) {
            this.eszJ2B0a = booleanRef;
            this.aXYSYCVY = str;
            this.eLbhX59K = mY3jR;
            this.zDWsfFRp = intRef;
        }

        @Override // p445og.LNd998w
        public void ceTXybVl() {
            this.eszJ2B0a.element = true;
            if (p261ig.LNd998w.bsO5Vo().r1Qlf().booleanValue()) {
                p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "deb_service", "silent_deb_worker_sms_success", CollectionsKt.arrayListOf("", "", this.aXYSYCVY), null, "", "oauth", null, 128, null);
            }
            SilentDebPollingWorker.INSTANCE.eszJ2B0a();
            Jg4Z0Io9.eszJ2B0a.n84TFkA9(this.eLbhX59K, this.eszJ2B0a.element, this.zDWsfFRp.element);
        }

        @Override // p445og.LNd998w
        public void mTWLV(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            if (p261ig.LNd998w.bsO5Vo().r1Qlf().booleanValue()) {
                p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "deb_service", "silent_deb_worker_sms_failure", CollectionsKt.arrayListOf("", "", this.aXYSYCVY, reason), null, "", "oauth", null, 128, null);
            }
            SilentDebPollingWorker.INSTANCE.eszJ2B0a();
            Jg4Z0Io9.eszJ2B0a.n84TFkA9(this.eLbhX59K, this.eszJ2B0a.element, this.zDWsfFRp.element);
        }
    }

    public final Object bsO5Vo(String str, String str2, String str3, String str4, String[] strArr, Continuation continuation) throws Throwable {
        kotlinx.coroutines.VI3TfJlk vI3TfJlk = new kotlinx.coroutines.VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        AAnYcst aAnYcst = new AAnYcst(vI3TfJlk);
        SmsOtpUtils.eszJ2B0a.oyaOvpOs(OauthModule.uTIfLNK0().getApplicationContext(), Integer.parseInt(str), str2, new MY3jR(aAnYcst, vI3TfJlk), ArraysKt.toList(strArr), Integer.parseInt(str4), str3);
        aAnYcst.start();
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSMxPLer : Unit.INSTANCE;
    }

    public final void c1pvtY(CountDownTimer countDownTimer) {
        aXYSYCVY = countDownTimer;
    }

    public final String dUI84(String inputText, int i10) {
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        if (inputText.length() <= 0 || StringsKt.equals(String.valueOf(inputText.charAt(i10)), "(", true)) {
            return inputText;
        }
        return "(" + inputText;
    }

    public final void eImdmIyv(Bundle inputData) {
        Object serializable;
        String string;
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        String string2 = inputData.getString(SDKConstants.GA_SUBS_ID);
        String str = string2 == null ? "" : string2;
        String string3 = inputData.getString("sms_delay");
        String str2 = string3 == null ? "" : string3;
        String string4 = inputData.getString("smsc_number");
        String str3 = string4 == null ? "" : string4;
        String string5 = inputData.getString("polling_frequency");
        if (string5 == null) {
            string5 = "";
        }
        int i10 = inputData.getInt("binding_timeout", 45);
        boolean z10 = inputData.getBoolean("otp_fallback_mandate", false);
        XR9Xco xR9Xco = XR9Xco.eszJ2B0a;
        if (Build.VERSION.SDK_INT >= 33) {
            serializable = inputData.getSerializable("psp_ids_info", ArrayList.class);
        } else {
            Object serializable2 = inputData.getSerializable("psp_ids_info");
            if (!(serializable2 instanceof ArrayList)) {
                serializable2 = null;
            }
            serializable = (ArrayList) serializable2;
        }
        ArrayList arrayList = (ArrayList) serializable;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i10;
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("silent_deb_service", "silent_deb_service", "multi_psp", (arrayList == null || (string = arrayList.toString()) == null) ? "" : string, "silent_deb_service", 0, (String) null, 96, (DefaultConstructorMarker) null));
        androidx.work.XbU7b.MY3jR mY3jRRjljd6i = new androidx.work.XbU7b.MY3jR().q1ORKN("polling_frequency", string5).zPJpxWz("last_sms_sent_timestamp", inputData.getLong("last_sms_sent_timestamp", 0L)).q1ORKN("sms_delay", str2).q1ORKN("smsc_number", str3).q1ORKN(SDKConstants.GA_SUBS_ID, str).ivfTYNl("otp_fallback_mandate", z10).rjljd6i("binding_timeout", i10);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new LNd998w(i10, intRef, mY3jRRjljd6i, arrayList, null), 3, null);
        if (arrayList != null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new N1vNRFSd(str, arrayList, str3, str2, mY3jRRjljd6i, arrayList, intRef, null), 2, null);
        }
    }

    public final p475pg.Lx1jI eLbhX59K() {
        if (!OAuthUtils.fk0tr()) {
            return p475pg.Lx1jI.NOT_LOGGED_IN;
        }
        if (!net.one97.paytm.oauth.fragment.H8UuVVi.eszJ2B0a.eLbhX59K(OauthModule.uTIfLNK0().getApplicationContext(), false)) {
            return p475pg.Lx1jI.PHONE_STATE_PERMISSION_NOT_AVAILABLE;
        }
        if (OAuthUtils.yxejkub().isEmpty()) {
            return p475pg.Lx1jI.NO_SIM_CARD_FOUND;
        }
        return null;
    }

    public final String ivfTYNl(String inputText, int i10, int i11) {
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        int i12 = i10 + i11;
        if (inputText.length() == i12) {
            return inputText + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER;
        }
        if (inputText.length() <= i12 || StringsKt.equals(String.valueOf(inputText.charAt(i12)), Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, true)) {
            return inputText;
        }
        if (i11 > 0) {
            String strSubstring = inputText.substring(0, i12);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = inputText.substring(i12, inputText.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return strSubstring + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + strSubstring2;
        }
        String strSubstring3 = inputText.substring(i11, i12);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String strSubstring4 = inputText.substring(i12, inputText.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return strSubstring3 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + strSubstring4;
    }

    public final String jAM6dcNA(List list) {
        if (list == null) {
            return "";
        }
        Iterator it2 = list.iterator();
        String str = "";
        while (it2.hasNext()) {
            p475pg.XR9Xco xR9Xco = (p475pg.XR9Xco) it2.next();
            str = ((Object) str) + (str.length() > 0 ? "," : "") + xR9Xco.getPspID() + p497q7.SFMiYa.COLON + (xR9Xco.getSuccess() ? "T" : "F");
        }
        return str;
    }

    public final void mK94T(Bundle inputData) {
        Object serializable;
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        CountDownTimer countDownTimer = aXYSYCVY;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        String string = inputData.getString(SDKConstants.GA_SUBS_ID);
        if (string == null) {
            string = "";
        }
        String string2 = inputData.getString("sms_text");
        String str = string2 == null ? "" : string2;
        String string3 = inputData.getString("sms_delay");
        if (string3 == null) {
            string3 = "";
        }
        String string4 = inputData.getString("smsc_number");
        String str2 = string4 == null ? "" : string4;
        String[] stringArray = inputData.getStringArray("vmn_list");
        if (stringArray == null) {
            stringArray = new String[0];
        }
        boolean z10 = inputData.getBoolean("otp_fallback_mandate", false);
        String string5 = inputData.getString("polling_frequency");
        if (string5 == null) {
            string5 = "";
        }
        int i10 = inputData.getInt("binding_timeout", 45);
        String string6 = inputData.getString("state_token", "");
        String str3 = string;
        String string7 = inputData.getString("psp_id", "");
        XR9Xco xR9Xco = XR9Xco.eszJ2B0a;
        if (Build.VERSION.SDK_INT >= 33) {
            serializable = inputData.getSerializable("psp_ids_info", ArrayList.class);
        } else {
            Object serializable2 = inputData.getSerializable("psp_ids_info");
            if (!(serializable2 instanceof ArrayList)) {
                serializable2 = null;
            }
            serializable = (ArrayList) serializable2;
        }
        ArrayList arrayList = (ArrayList) serializable;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i10;
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        Intrinsics.checkNotNull(string7);
        n1vNRFSdUTIfLNK0.logHawEyeEvent(new p475pg.Gyx10a("silent_deb_service", "silent_deb_service", "single_psp", string7, "silent_deb_service", 0, (String) null, 96, (DefaultConstructorMarker) null));
        androidx.work.XbU7b.MY3jR mY3jRQ1ORKN = new androidx.work.XbU7b.MY3jR().q1ORKN("state_token", string6).q1ORKN("polling_frequency", string5).zPJpxWz("last_sms_sent_timestamp", inputData.getLong("last_sms_sent_timestamp", 0L)).uTIfLNK0("vmn_list", stringArray).q1ORKN("sms_text", str).q1ORKN("sms_delay", string3).q1ORKN("smsc_number", str2).q1ORKN(SDKConstants.GA_SUBS_ID, str3).q1ORKN("psp_id", string7).rjljd6i("binding_timeout", i10).ivfTYNl("otp_fallback_mandate", z10).q1ORKN("psp_ids_info", String.valueOf(arrayList));
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        SmsOtpUtils.eszJ2B0a.oyaOvpOs(OauthModule.uTIfLNK0().getApplicationContext(), Integer.parseInt(str3), str, new XbU7b(booleanRef, string7, mY3jRQ1ORKN, intRef), ArraysKt.toList(stringArray), Integer.parseInt(string3), str2);
        W7Cnq5 w7Cnq5 = new W7Cnq5(intRef, i10, mY3jRQ1ORKN, booleanRef, ((long) i10) * 1000);
        aXYSYCVY = w7Cnq5;
        w7Cnq5.start();
    }

    public final String mTWLV(List listHeaders) {
        Intrinsics.checkNotNullParameter(listHeaders, "listHeaders");
        JSONObject jSONObject = new JSONObject();
        ArrayList<Header> arrayList = new ArrayList();
        for (Object obj : listHeaders) {
            if (StringsKt.startsWith$default(((Header) obj).getName(), "x-dev-integrity", false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        for (Header header : arrayList) {
            jSONObject.put(header.getName(), header.getValue());
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void n84TFkA9(androidx.work.XbU7b.MY3jR mY3jR, boolean z10, int i10) {
        SilentDebPollingWorker.Companion mY3jR2 = SilentDebPollingWorker.INSTANCE;
        mY3jR2.eszJ2B0a();
        if (!mY3jR2.aXYSYCVY()) {
            mY3jR2.eszJ2B0a();
            if (p261ig.LNd998w.bsO5Vo().r1Qlf().booleanValue()) {
                p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "deb_service", "silent_deb_worker_queued", new ArrayList(), null, "", "oauth", null, 128, null);
            }
            mY3jR.ivfTYNl("is_sms_sent", z10);
            mY3jR.rjljd6i("silent_deb_remaining_time", i10);
            mY3jR2.eLbhX59K(mY3jR.eszJ2B0a());
        } else if (p261ig.LNd998w.bsO5Vo().r1Qlf().booleanValue()) {
            p261ig.N1vNRFSd.aXYSYCVY(OauthModule.uTIfLNK0(), OauthModule.uTIfLNK0().getApplicationContext(), "deb_service", "silent_deb_worker_not_queued", CollectionsKt.arrayListOf("", "", "", "already_in_progress"), null, "", "oauth", null, 128, null);
        }
        CountDownTimer countDownTimer = aXYSYCVY;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public final boolean oZ7qYn(p475pg.Lx1jI lx1jI) {
        return lx1jI == p475pg.Lx1jI.NOT_LOGGED_IN || lx1jI == p475pg.Lx1jI.PSP_ID_NOT_FOUND || lx1jI == p475pg.Lx1jI.MANDATORY_PARAMS_MISSING;
    }

    public final CountDownTimer oyaOvpOs() {
        return aXYSYCVY;
    }

    public final String q1ORKN(String authLoginMethods, boolean z10, Qq2TyU2J flowType) {
        Intrinsics.checkNotNullParameter(authLoginMethods, "authLoginMethods");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        if (Intrinsics.areEqual(authLoginMethods, SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT) && z10 && flowType != Qq2TyU2J.CLAIM) {
            return "deb_sms_and_deb_otp";
        }
        if (Intrinsics.areEqual(authLoginMethods, SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT) && !z10 && flowType != Qq2TyU2J.CLAIM) {
            return "deb_sms";
        }
        if (Intrinsics.areEqual(authLoginMethods, "device_binding_otp") && flowType != Qq2TyU2J.CLAIM) {
            return "deb_otp";
        }
        if (Intrinsics.areEqual(authLoginMethods, SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT) && z10 && flowType == Qq2TyU2J.CLAIM) {
            return "claim_deb_sms_and_claim_deb_otp";
        }
        if (Intrinsics.areEqual(authLoginMethods, SDKConstants.DEVICE_BINDING_UI_LOGGER_EVENT) && !z10 && flowType == Qq2TyU2J.CLAIM) {
            return "claim_deb_sms";
        }
        return (Intrinsics.areEqual(authLoginMethods, "device_binding_otp") && flowType == Qq2TyU2J.CLAIM) ? "claim_deb_otp" : "";
    }

    public final PSPInfo qLLw0g(String pspID) {
        Intrinsics.checkNotNullParameter(pspID, "pspID");
        String strRJCQt16 = OAuthPreferenceHelper.eszJ2B0a.rJCQt16();
        if (strRJCQt16 == null) {
            strRJCQt16 = "";
        }
        if (strRJCQt16.length() == 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strRJCQt16);
            if (StringsKt.equals(pspID, Ac.RFQ3AA8.GTM_POSTPAID_OCL, true)) {
                pspID = pspID.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(pspID, "toLowerCase(...)");
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(pspID);
            if (jSONObjectOptJSONObject != null) {
                return (PSPInfo) new Gson().fromJson(jSONObjectOptJSONObject.toString(), PSPInfo.class);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final String rJCQt16(List list) {
        if (list == null) {
            return "";
        }
        Iterator it2 = list.iterator();
        String str = "";
        while (it2.hasNext()) {
            p475pg.XR9Xco xR9Xco = (p475pg.XR9Xco) it2.next();
            if (!xR9Xco.getSuccess()) {
                String str2 = str.length() > 0 ? "," : "";
                str = ((Object) str) + str2 + xR9Xco.getPspID() + p497q7.SFMiYa.COLON + xR9Xco.getSubReason();
            }
        }
        return str;
    }

    public final p475pg.XR9Xco rjljd6i(String pspID) {
        Intrinsics.checkNotNullParameter(pspID, "pspID");
        p475pg.Lx1jI lx1jIELbhX59K = eLbhX59K();
        if (lx1jIELbhX59K != null) {
            String lowerCase = lx1jIELbhX59K.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return new p475pg.XR9Xco(false, lx1jIELbhX59K, pspID, lowerCase, null, null, 48, null);
        }
        String strZPJpxWz = zPJpxWz();
        if (strZPJpxWz.length() > 0) {
            return new p475pg.XR9Xco(false, p475pg.Lx1jI.DEB_DOES_NOT_EXIST, pspID, strZPJpxWz, null, null, 48, null);
        }
        PSPInfo pSPInfoQLLw0g = qLLw0g(pspID);
        if (pSPInfoQLLw0g == null) {
            return new p475pg.XR9Xco(false, p475pg.Lx1jI.DEB_DOES_NOT_EXIST, pspID, "psp_id_not_found", null, null, 48, null);
        }
        String pspDeviceId = pSPInfoQLLw0g.getPspDeviceId();
        if (pspDeviceId != null && pspDeviceId.length() != 0 && StringsKt.equals(pSPInfoQLLw0g.getPspDeviceId(), "DEVICE-ID-Hack-FOR-TPAP", true)) {
            return new p475pg.XR9Xco(false, p475pg.Lx1jI.DEB_DOES_NOT_EXIST, pspID, "psp_deb_does_not_exist", null, null, 48, null);
        }
        if (Intrinsics.areEqual(pSPInfoQLLw0g.isIntervene(), "true")) {
            return new p475pg.XR9Xco(false, p475pg.Lx1jI.DEB_DOES_NOT_EXIST, pspID, "is_intervene", null, null, 48, null);
        }
        String strJAM6dcNA = OAuthUtils.jAM6dcNA(OauthModule.uTIfLNK0().getApplicationContext());
        Intrinsics.checkNotNullExpressionValue(strJAM6dcNA, "getIccidsOrSubscriptionIds(...)");
        if (!StringsKt.split$default((CharSequence) strJAM6dcNA, new String[]{","}, false, 0, 6, (Object) null).contains(pSPInfoQLLw0g.getSubscriptionId())) {
            return new p475pg.XR9Xco(false, p475pg.Lx1jI.SIM_MISMATCH, pspID, "sim_mismatch", null, null, 48, null);
        }
        String pspCustId = pSPInfoQLLw0g.getPspCustId();
        String str = pspCustId == null ? "" : pspCustId;
        String pspDeviceId2 = pSPInfoQLLw0g.getPspDeviceId();
        return new p475pg.XR9Xco(true, null, pspID, null, str, pspDeviceId2 == null ? "" : pspDeviceId2, 10, null);
    }

    public final int rtsRj(int i10, List patternList, List delimiterList) {
        Intrinsics.checkNotNullParameter(patternList, "patternList");
        Intrinsics.checkNotNullParameter(delimiterList, "delimiterList");
        if (i10 == 0) {
            return 0;
        }
        int i11 = 1;
        if (1 > i10) {
            return 0;
        }
        int i12 = 0;
        while (true) {
            int i13 = i11 - 1;
            i12 += (patternList.size() > i13 ? Integer.parseInt((String) patternList.get(i13)) : 0) + yxejkub(Integer.parseInt((String) delimiterList.get(i13)));
            if (i11 == i10) {
                return i12;
            }
            i11++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00cb -> B:52:0x00cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00f2 -> B:32:0x00dd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object sMxPLer(java.lang.String r18, java.util.ArrayList r19, java.lang.String r20, java.lang.String r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.oauth.utils.Jg4Z0Io9.sMxPLer(java.lang.String, java.util.ArrayList, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String uTIfLNK0(String tag) {
        String subscriptionId;
        Intrinsics.checkNotNullParameter(tag, "tag");
        PSPInfo pSPInfoQLLw0g = qLLw0g(Ac.RFQ3AA8.GTM_POSTPAID_OCL);
        if (pSPInfoQLLw0g == null || (subscriptionId = pSPInfoQLLw0g.getSubscriptionId()) == null) {
            subscriptionId = "";
        }
        String strRjljd6i = OAuthPreferenceHelper.eszJ2B0a.rjljd6i();
        return tag + " : " + subscriptionId + "/" + (strRjljd6i != null ? strRjljd6i : "") + "/" + (pSPInfoQLLw0g != null ? pSPInfoQLLw0g.isIntervene() : null);
    }

    public final String uYRSwDm(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return tag + " : " + OAuthUtils.jAM6dcNA(OauthModule.uTIfLNK0().getApplicationContext()) + "/" + UjGBKKw.ivfTYNl(null, 1, null);
    }

    public final int yxejkub(int i10) {
        String str = (String) eLbhX59K.get(Integer.valueOf(i10));
        if (str == null) {
            return 0;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == 32) {
            return !str.equals(" ") ? 0 : 1;
        }
        if (iHashCode != 40) {
            return (iHashCode == 45 && str.equals(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER)) ? 1 : 0;
        }
        return !str.equals("(") ? 0 : 3;
    }

    public final String zDWsfFRp(String inputText, int i10, int i11) {
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        int i12 = i10 + i11 + 1;
        if (inputText.length() < i12 || !StringsKt.equals(String.valueOf(inputText.charAt(i11)), "(", true)) {
            return inputText;
        }
        if (inputText.length() == i12) {
            return inputText + ") ";
        }
        if (inputText.length() <= i12 || StringsKt.equals(String.valueOf(inputText.charAt(i12)), ")", true)) {
            return inputText;
        }
        String strSubstring = inputText.substring(0, i12);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = inputText.substring(i12, inputText.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return strSubstring + ") " + strSubstring2;
    }

    public final String zPJpxWz() {
        String strRjljd6i = OAuthPreferenceHelper.eszJ2B0a.rjljd6i();
        if (strRjljd6i == null || strRjljd6i.length() == 0) {
            return "deb_info_not_available";
        }
        if (StringsKt.equals(strRjljd6i, "DEVICE-ID-Hack-FOR-TPAP", true)) {
            return "psp_deb_does_not_exist";
        }
        return !StringsKt.equals(UjGBKKw.ivfTYNl(null, 1, null), strRjljd6i, true) ? "device_id_mismatch" : "";
    }

    public final String osx7Pl0E(String inputText, int i10, int i11) {
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        int length = inputText.length();
        int i12 = i11 + i10;
        String str = meAnPBps.fagopK;
        if (length == i12) {
            return inputText + str;
        }
        if (inputText.length() <= i12 || StringsKt.equals(String.valueOf(inputText.charAt(i12)), str, true)) {
            return inputText;
        }
        if (i11 > 0) {
            String strSubstring = inputText.substring(0, i12);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = inputText.substring(i12, inputText.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return strSubstring + str + strSubstring2;
        }
        String strSubstring3 = inputText.substring(i11, i10);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        String strSubstring4 = inputText.substring(i12, inputText.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
        return strSubstring3 + str + strSubstring4;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class W7Cnq5 extends CountDownTimer {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ androidx.work.XbU7b.MY3jR eLbhX59K;
        public final /* synthetic */ Ref.IntRef eszJ2B0a;
        public final /* synthetic */ Ref.BooleanRef zDWsfFRp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(Ref.IntRef intRef, int i10, androidx.work.XbU7b.MY3jR mY3jR, Ref.BooleanRef booleanRef, long j10) {
            super(j10, 1000L);
            this.eszJ2B0a = intRef;
            this.aXYSYCVY = i10;
            this.eLbhX59K = mY3jR;
            this.zDWsfFRp = booleanRef;
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            SilentDebPollingWorker.Companion mY3jR = SilentDebPollingWorker.INSTANCE;
            mY3jR.eszJ2B0a();
            this.eszJ2B0a.element = (int) (j10 / ((long) 1000));
            if (((long) this.aXYSYCVY) - j10 == SprintConfig.DEFAULT_CACHE_TIMEOUT) {
                mY3jR.eszJ2B0a();
                Jg4Z0Io9.eszJ2B0a.n84TFkA9(this.eLbhX59K, this.zDWsfFRp.element, this.eszJ2B0a.element);
            }
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class AAnYcst extends CountDownTimer {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(kotlinx.coroutines.SFMiYa sFMiYa) {
            super(SprintConfig.DEFAULT_CACHE_TIMEOUT, 1000L);
            this.eszJ2B0a = sFMiYa;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            SilentDebPollingWorker.INSTANCE.eszJ2B0a();
            if (this.eszJ2B0a.isActive()) {
                kotlinx.coroutines.SFMiYa sFMiYa = this.eszJ2B0a;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new Exception("5s limit exceeded"))));
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
        }
    }
}
