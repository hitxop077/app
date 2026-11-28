package net.one97.paytm.smssdk.recharge.repository;

import android.content.Context;
import android.os.Build;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.common.SmsSdkUtils;
import p482pn.Preference;
import p482pn.SmsDataUploadResponse;
import p482pn.SmsPayload;
import p497q7.Lx1jI;
import p497q7.ZQB7k;
import p692wn.RechargeSmsData;
import p692wn.RechargeSmsRegex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class RFQ3AA8 implements net.one97.paytm.smssdk.recharge.repository.MY3jR {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.smssdk.recharge.repository.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RFQ3AA8.rtsRj();
        }
    });
    public boolean eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ List<Preference> $preference;
        final /* synthetic */ RechargeSmsData $smsData;
        Object L$0;
        int label;
        final /* synthetic */ RFQ3AA8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Context context, RFQ3AA8 rfq3aa8, RechargeSmsData rechargeSmsData, List<Preference> list, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$context = context;
            this.this$0 = rfq3aa8;
            this.$smsData = rechargeSmsData;
            this.$preference = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$context, this.this$0, this.$smsData, this.$preference, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x007c  */
        /* JADX WARN: Code duplicated, block: B:33:0x0089 A[PHI: r1 r12
  0x0089: PHI (r1v10 java.lang.String) = (r1v7 java.lang.String), (r1v14 java.lang.String) binds: [B:31:0x0086, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x0089: PHI (r12v18 java.lang.Object) = (r12v13 java.lang.Object), (r12v0 java.lang.Object) binds: [B:31:0x0086, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:35:0x0091  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a4 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:38:0x00a5 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            p056bn.AAnYcst e10;
            Object objJAM6dcNA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!Lx1jI.eGN7m5(this.$context)) {
                    return new Pair(Boxing.boxBoolean(false), "Network Not Available");
                }
                String strRJCQt16 = this.this$0.rJCQt16(this.$context, this.$smsData, this.$preference);
                try {
                    p721xn.MY3jR.eLbhX59K("RechargeSmsRepositoryImpl", "Pushing SMS Data.");
                    RFQ3AA8 rfq3aa8 = this.this$0;
                    Context context = this.$context;
                    this.L$0 = strRJCQt16;
                    this.label = 1;
                    Object objJAM6dcNA2 = rfq3aa8.jAM6dcNA(context, strRJCQt16, this);
                    if (objJAM6dcNA2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objJAM6dcNA2;
                } catch (p056bn.AAnYcst e11) {
                    str = strRJCQt16;
                    e10 = e11;
                    p721xn.MY3jR.zDWsfFRp("RechargeSmsRepositoryImpl", "Session Expired. Trying to Refresh Token", e10);
                    if (!this.this$0.eszJ2B0a) {
                        RFQ3AA8 rfq3aa9 = this.this$0;
                        this.L$0 = str;
                        this.label = 2;
                        obj = rfq3aa9.oyaOvpOs(this);
                        if (obj != coroutine_suspended) {
                            if (((Boolean) obj).booleanValue()) {
                                p721xn.MY3jR.eLbhX59K("RechargeSmsRepositoryImpl", "Token Refreshed. Trying Push Again.");
                                RFQ3AA8 rfq3aa10 = this.this$0;
                                Context context2 = this.$context;
                                this.L$0 = null;
                                this.label = 3;
                                objJAM6dcNA = rfq3aa10.jAM6dcNA(context2, str, this);
                                if (objJAM6dcNA == coroutine_suspended) {
                                    return objJAM6dcNA;
                                }
                            }
                        }
                    }
                    p721xn.MY3jR.ivfTYNl("RechargeSmsRepositoryImpl", "Could Not Refresh Token. Is token refreshed once = " + this.this$0.eszJ2B0a, null, 4, null);
                    return new Pair(Boxing.boxBoolean(false), "Session Expired. Could Not Refresh Token.");
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (((Boolean) obj).booleanValue()) {
                    p721xn.MY3jR.eLbhX59K("RechargeSmsRepositoryImpl", "Token Refreshed. Trying Push Again.");
                    RFQ3AA8 rfq3aa11 = this.this$0;
                    Context context3 = this.$context;
                    this.L$0 = null;
                    this.label = 3;
                    objJAM6dcNA = rfq3aa11.jAM6dcNA(context3, str, this);
                    if (objJAM6dcNA == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return objJAM6dcNA;
                }
                p721xn.MY3jR.ivfTYNl("RechargeSmsRepositoryImpl", "Could Not Refresh Token. Is token refreshed once = " + this.this$0.eszJ2B0a, null, 4, null);
                return new Pair(Boxing.boxBoolean(false), "Session Expired. Could Not Refresh Token.");
            }
            str = (String) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                return obj;
            } catch (p056bn.AAnYcst e12) {
                e10 = e12;
            }
            p721xn.MY3jR.zDWsfFRp("RechargeSmsRepositoryImpl", "Session Expired. Trying to Refresh Token", e10);
            if (!this.this$0.eszJ2B0a) {
                RFQ3AA8 rfq3aa12 = this.this$0;
                this.L$0 = str;
                this.label = 2;
                obj = rfq3aa12.oyaOvpOs(this);
                if (obj != coroutine_suspended) {
                    if (((Boolean) obj).booleanValue()) {
                        p721xn.MY3jR.eLbhX59K("RechargeSmsRepositoryImpl", "Token Refreshed. Trying Push Again.");
                        RFQ3AA8 rfq3aa13 = this.this$0;
                        Context context4 = this.$context;
                        this.L$0 = null;
                        this.label = 3;
                        objJAM6dcNA = rfq3aa13.jAM6dcNA(context4, str, this);
                        if (objJAM6dcNA == coroutine_suspended) {
                            return objJAM6dcNA;
                        }
                    }
                }
                return coroutine_suspended;
            }
            p721xn.MY3jR.ivfTYNl("RechargeSmsRepositoryImpl", "Could Not Refresh Token. Is token refreshed once = " + this.this$0.eszJ2B0a, null, 4, null);
            return new Pair(Boxing.boxBoolean(false), "Session Expired. Could Not Refresh Token.");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Pair<Boolean, String>> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.this.oyaOvpOs(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class N1vNRFSd implements p056bn.LNd998w {
        public final /* synthetic */ SFMiYa eszJ2B0a;

        public N1vNRFSd(SFMiYa sFMiYa) {
            this.eszJ2B0a = sFMiYa;
        }

        @Override // p056bn.LNd998w
        public void eszJ2B0a() {
            p721xn.MY3jR.eLbhX59K("RechargeSmsRepositoryImpl", "Refresh Token Failed!");
            SFMiYa sFMiYa = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(Boolean.FALSE));
        }

        @Override // p056bn.LNd998w
        public void onSuccess() {
            p721xn.MY3jR.eLbhX59K("RechargeSmsRepositoryImpl", "Refresh Token Successful!");
            SFMiYa sFMiYa = this.eszJ2B0a;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(Boolean.TRUE));
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.smssdk.recharge.repository.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class C2034RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ SFMiYa njNibPNp;

        public C2034RFQ3AA8(SFMiYa sFMiYa) {
            this.njNibPNp = sFMiYa;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            String alertMessage;
            NetworkResponse networkResponse;
            p721xn.MY3jR.eLbhX59K("RechargeSmsRepositoryImpl", "SMS data push failed: " + ((iJRPaytmDataModel == null || (networkResponse = iJRPaytmDataModel.getNetworkResponse()) == null) ? null : Integer.valueOf(networkResponse.statusCode)));
            p721xn.MY3jR.eLbhX59K("RechargeSmsRepositoryImpl", "Response: " + new Gson().toJson(iJRPaytmDataModel));
            if (SmsSdkUtils.eszJ2B0a.nyeBEo(i10)) {
                SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new p056bn.AAnYcst())));
                return;
            }
            if (iJRPaytmDataModel instanceof SmsDataUploadResponse) {
                SmsDataUploadResponse smsDataUploadResponse = (SmsDataUploadResponse) iJRPaytmDataModel;
                if (smsDataUploadResponse.getStatusMessage() != null) {
                    SFMiYa sFMiYa2 = this.njNibPNp;
                    Result.Companion companion2 = Result.INSTANCE;
                    sFMiYa2.resumeWith(Result.m429constructorimpl(new Pair(Boolean.FALSE, smsDataUploadResponse.getStatusMessage())));
                    return;
                }
            }
            SFMiYa sFMiYa3 = this.njNibPNp;
            Boolean bool = Boolean.FALSE;
            if (networkCustomError == null || (alertMessage = networkCustomError.getAlertMessage()) == null) {
                String message = networkCustomError != null ? networkCustomError.getMessage() : null;
                alertMessage = message == null ? "Network Error!" : message;
            }
            sFMiYa3.resumeWith(Result.m429constructorimpl(new Pair(bool, alertMessage)));
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            NetworkResponse networkResponse;
            p721xn.MY3jR.eLbhX59K("RechargeSmsRepositoryImpl", "SMS data pushed successfully: " + ((iJRPaytmDataModel == null || (networkResponse = iJRPaytmDataModel.getNetworkResponse()) == null) ? null : Integer.valueOf(networkResponse.statusCode)));
            SFMiYa sFMiYa = this.njNibPNp;
            Result.Companion companion = Result.INSTANCE;
            sFMiYa.resumeWith(Result.m429constructorimpl(new Pair(Boolean.TRUE, "SUCCESS")));
        }
    }

    public static final HashMap rtsRj() {
        JQAVH jqavh = JQAVH.eszJ2B0a;
        String stringFromGTM = jqavh.oyaOvpOs().getStringFromGTM(p497q7.SFMiYa.KEY_RECHARGE_SMS_PROCESSOR_CONFIG, jqavh.fk0tr() ? "{\"ru_sms_ingest_url\":\"https://stg-cdp-insights.mypaytm.com/ingest/\",\"ru_sms_ingest_timeout\":\"3000\",\"ru_sms_ingest_retry_count\":\"0\"}" : "{\"ru_sms_ingest_url\":\"https://cdp-insights.paytm.com/ingest/\",\"ru_sms_ingest_timeout\":\"3000\",\"ru_sms_ingest_retry_count\":\"0\"}");
        p721xn.MY3jR.eLbhX59K("RechargeSmsRepositoryImpl", "ru_sms_processor_config: " + stringFromGTM);
        return SmsSdkUtils.eszJ2B0a.egsKh(stringFromGTM);
    }

    @Override // net.one97.paytm.smssdk.recharge.repository.MY3jR
    public boolean aXYSYCVY() {
        return JQAVH.eszJ2B0a.oyaOvpOs().getBooleanFromGTM(p497q7.SFMiYa.KEY_RECHARGE_SMS_PROCESSOR, false);
    }

    @Override // net.one97.paytm.smssdk.recharge.repository.MY3jR
    public List eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.qLLw0g(context);
    }

    @Override // net.one97.paytm.smssdk.recharge.repository.MY3jR
    public RechargeSmsRegex eszJ2B0a() {
        try {
            RechargeSmsRegex rechargeSmsRegex = (RechargeSmsRegex) new Gson().fromJson(JQAVH.eszJ2B0a.oyaOvpOs().getStringFromGTM(p497q7.SFMiYa.KEY_RECHARGE_SMS_FALLBACK_REGEX, p497q7.SFMiYa.DEFAULT_RECHARGE_SMS_REGEX), RechargeSmsRegex.class);
            if ((rechargeSmsRegex != null ? rechargeSmsRegex.getSenderRegex() : null) == null || rechargeSmsRegex.getBodyNegativeRegex() == null || rechargeSmsRegex.getDefaultBodyPositiveRegex() == null) {
                return null;
            }
            return rechargeSmsRegex;
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            p721xn.MY3jR.zDWsfFRp("tryWithReturn", message, e10);
            return null;
        }
    }

    public final Object jAM6dcNA(Context context, String str, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        CJRCommonNetworkCall cJRCommonNetworkCallOZ7qYn = net.one97.paytm.smssdk.MY3jR.eszJ2B0a.oZ7qYn(context, mTWLV(), str, Boxing.boxInt(yxejkub()), Boxing.boxInt(uYRSwDm()), "recharge_sms", new C2034RFQ3AA8(vI3TfJlk));
        if (cJRCommonNetworkCallOZ7qYn != null) {
            cJRCommonNetworkCallOZ7qYn.performNetworkRequest();
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final String mTWLV() {
        String str = JQAVH.eszJ2B0a.fk0tr() ? "https://stg-cdp-insights.mypaytm.com/ingest/" : "https://cdp-insights.paytm.com/ingest/";
        String str2 = (String) uTIfLNK0().get("ru_sms_ingest_url");
        return str2 == null ? str : str2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object oyaOvpOs(Continuation continuation) throws Throwable {
        LNd998w lNd998w;
        Boolean bool;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object objSMxPLer = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(objSMxPLer);
                this.eszJ2B0a = true;
                lNd998w.L$0 = lNd998w;
                lNd998w.label = 1;
                VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(lNd998w), 1);
                vI3TfJlk.z3luKc();
                JQAVH.eszJ2B0a.oyaOvpOs().handleSessionExpired(new N1vNRFSd(vI3TfJlk));
                objSMxPLer = vI3TfJlk.sMxPLer();
                if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(lNd998w);
                }
                if (objSMxPLer == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objSMxPLer);
            }
            bool = (Boolean) objSMxPLer;
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            p721xn.MY3jR.zDWsfFRp("tryWithReturn", message, e10);
            bool = null;
        }
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    public final String rJCQt16(Context context, RechargeSmsData rechargeSmsData, List list) {
        String strANB31q = Lx1jI.aNB31q(context);
        Intrinsics.checkNotNullExpressionValue(strANB31q, "getAppVersionName(...)");
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        JQAVH jqavh = JQAVH.eszJ2B0a;
        String strMK94T = jqavh.mK94T();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strYxejkub = jqavh.yxejkub();
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        String strValueOf = String.valueOf(Lx1jI.wzitIAJ8());
        ArrayList arrayListArrayListOf = CollectionsKt.arrayListOf(rechargeSmsData);
        long jIvfTYNl = ZQB7k.eszJ2B0a.ivfTYNl();
        String strNCkWf = Lx1jI.nCkWf(context);
        Intrinsics.checkNotNullExpressionValue(strNCkWf, "getNetworkType(...)");
        int iHOK23P5 = Lx1jI.hOK23P5(context);
        SmsSdkUtils.Companion companion = SmsSdkUtils.eszJ2B0a;
        double dRtsRj = companion.rtsRj(context);
        double dOyaOvpOs = companion.oyaOvpOs(context);
        int iZPJpxWz = companion.zPJpxWz(context, jqavh.osx7Pl0E());
        String strDhljW = Lx1jI.dhljW(context);
        Intrinsics.checkNotNullExpressionValue(strDhljW, "getDeviceID(...)");
        String json = new Gson().toJson(new SmsPayload(strANB31q, BRAND, strMK94T, "androidapp", jCurrentTimeMillis, "smsEvent", strYxejkub, MODEL, "android", strValueOf, arrayListArrayListOf, list, jIvfTYNl, "sms", strNCkWf, iHOK23P5, dRtsRj, dOyaOvpOs, iZPJpxWz, false, true, 0L, 0L, strDhljW, net.one97.paytm.smssdk.consent.RFQ3AA8.eszJ2B0a.eLbhX59K("ocl.permission.universal.sms_read_consent")));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final HashMap uTIfLNK0() {
        return (HashMap) this.aXYSYCVY.getValue();
    }

    public final int uYRSwDm() {
        Integer numValueOf;
        String str = (String) uTIfLNK0().get("ru_sms_ingest_retry_count");
        if (str == null) {
            str = "0";
        }
        try {
            numValueOf = Integer.valueOf(Integer.parseInt(str));
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            p721xn.MY3jR.zDWsfFRp("tryWithReturn", message, e10);
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public final int yxejkub() {
        Integer numValueOf;
        String str = (String) uTIfLNK0().get("ru_sms_ingest_timeout");
        if (str == null) {
            str = p497q7.SFMiYa.DEFAULT_COMMON_REGEX_REQUEST_TIMEOUT;
        }
        try {
            numValueOf = Integer.valueOf(Integer.parseInt(str));
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            p721xn.MY3jR.zDWsfFRp("tryWithReturn", message, e10);
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // net.one97.paytm.smssdk.recharge.repository.MY3jR
    public Object zDWsfFRp(Context context, RechargeSmsData rechargeSmsData, List list, Continuation continuation) {
        return HicDZW.dUI84(Q5YIo.aXYSYCVY(), new AAnYcst(context, this, rechargeSmsData, list, null), continuation);
    }
}
