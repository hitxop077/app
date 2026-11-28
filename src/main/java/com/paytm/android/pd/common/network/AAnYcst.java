package com.paytm.android.pd.common.network;

import Z3.QRInfoResponse;
import android.content.Context;
import android.net.Uri;
import android.telephony.TelephonyManager;
import android.webkit.URLUtil;
import com.google.gson.JsonObject;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytm.network.NetworkRetryPolicy;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import com.paytm.network.utils.BrotliUtils;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.network.utils.GzipUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Reader;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.view.viewmodel.HomeResponse;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import p497q7.VVpVRy;
import p524r4.SuggestionExperiment;
import p524r4.SuggestionRuleConfig;
import p554s4.ReminderPaginationData;
import p554s4.RemindersApiResponse;
import p554s4.ResponseModel;
import p557s7.Timeouts;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class AAnYcst implements com.paytm.android.pd.common.network.MY3jR {
    public final H3.MY3jR aXYSYCVY;
    public final UjGBKKw eLbhX59K;
    public final Context eszJ2B0a;

    /* JADX INFO: renamed from: com.paytm.android.pd.common.network.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C1083AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $screenName;
        final /* synthetic */ Throwable $stackTraceThrowable;
        final /* synthetic */ String $upiNumber;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: renamed from: com.paytm.android.pd.common.network.AAnYcst$AAnYcst$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ Throwable gmzPK;
            public final /* synthetic */ Continuation njNibPNp;
            public final /* synthetic */ String vo5p9AUA;

            public MY3jR(Continuation continuation, String str, Throwable th2) {
                this.njNibPNp = continuation;
                this.vo5p9AUA = str;
                this.gmzPK = th2;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Continuation continuation = this.njNibPNp;
                Throwable thDUI84 = C3.RFQ3AA8.dUI84(new Exception("Mapper Api Failed with error:: " + error), error, this.gmzPK);
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thDUI84)));
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                p219h4.AAnYcst aAnYcst = iJRPaytmDataModel instanceof p219h4.AAnYcst ? (p219h4.AAnYcst) iJRPaytmDataModel : null;
                if (aAnYcst != null && StringsKt.equals("success", aAnYcst.getStatus(), true)) {
                    Continuation continuation = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(new j4.MY3jR.AAnYcst(new Pair(this.vo5p9AUA, aAnYcst))));
                    return;
                }
                if (!Intrinsics.areEqual(aAnYcst != null ? aAnYcst.getRespCode() : null, "BT_INV_402")) {
                    Continuation continuation2 = this.njNibPNp;
                    Throwable thDUI84 = C3.RFQ3AA8.dUI84(new Exception("Mapper API Failed"), this.gmzPK);
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thDUI84)));
                    return;
                }
                Continuation continuation3 = this.njNibPNp;
                String respCode = aAnYcst.getRespCode();
                if (respCode == null) {
                    respCode = "";
                }
                continuation3.resumeWith(Result.m429constructorimpl(new p280j4.MY3jR.C1467MY3jR(respCode)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1083AAnYcst(String str, String str2, Throwable th2, Continuation<? super C1083AAnYcst> continuation) {
            super(2, continuation);
            this.$upiNumber = str;
            this.$screenName = str2;
            this.$stackTraceThrowable = th2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new C1083AAnYcst(this.$upiNumber, this.$screenName, this.$stackTraceThrowable, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            AAnYcst aAnYcst = AAnYcst.this;
            String str = this.$upiNumber;
            String str2 = this.$screenName;
            Throwable th2 = this.$stackTraceThrowable;
            this.L$0 = aAnYcst;
            this.L$1 = str;
            this.L$2 = str2;
            this.L$3 = th2;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            HashMap mapMK94T = aAnYcst.mK94T();
            mapMK94T.put("receiverCmId", str);
            String string = Uri.parse(aAnYcst.aXYSYCVY.r5PETn()).buildUpon().appendQueryParameter("pcProfileVersion", "1.0").build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            new CJRCommonNetworkCallBuilder().setContext(aAnYcst.eszJ2B0a).setUrl(string).setVerticalId(CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setScreenName(str2).setForceReceiveUiThread(false).setModel(new p219h4.AAnYcst(null, null, null, null, null, 31, null)).setType(CJRCommonNetworkCall.MethodType.GET).setRequestHeaders(mapMK94T).setPaytmCommonApiListener(new MY3jR(safeContinuation, str, th2)).build().performNetworkRequest();
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p280j4.MY3jR> continuation) {
            return ((C1083AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ p583t3.MY3jR.InterfaceC2254MY3jR $callback;
        final /* synthetic */ String $data;
        final /* synthetic */ String $requestTag;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $vpa;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(String str, String str2, String str3, String str4, p583t3.MY3jR.InterfaceC2254MY3jR interfaceC2254MY3jR, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$requestTag = str;
            this.$vpa = str2;
            this.$data = str3;
            this.$screenName = str4;
            this.$callback = interfaceC2254MY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new Bv3FS(this.$requestTag, this.$vpa, this.$data, this.$screenName, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p760z3.AAnYcst.zDWsfFRp.eszJ2B0a().zDWsfFRp().eTQUrp(AAnYcst.this.eszJ2B0a, this.$requestTag, this.$vpa, this.$data, this.$screenName, this.$callback);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = new GU39Hcg(continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            Object objM429constructorimpl2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Result.Companion companion = Result.INSTANCE;
                JsonObject jsonObjectUYRSwDm = p557s7.XbU7b.eszJ2B0a.uYRSwDm("suggestionsConfig");
                objM429constructorimpl = Result.m429constructorimpl(jsonObjectUYRSwDm != null ? jsonObjectUYRSwDm.toString() : null);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                thM432exceptionOrNullimpl.getMessage();
                return new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("config_parse_error", "Malformed suggestionsConfig", null, 4, null);
            }
            String str = (String) objM429constructorimpl;
            if (str == null || StringsKt.isBlank(str)) {
                return new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("config_absent", "No Experiments found", null, 4, null);
            }
            try {
                objM429constructorimpl2 = Result.m429constructorimpl((SuggestionRuleConfig) com.paytm.eventflux.sdk.W7Cnq5.eszJ2B0a.eszJ2B0a().fromJson(str, SuggestionRuleConfig.class));
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable thM432exceptionOrNullimpl2 = Result.m432exceptionOrNullimpl(objM429constructorimpl2);
            if (thM432exceptionOrNullimpl2 != null) {
                thM432exceptionOrNullimpl2.getMessage();
                return new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("config_parse_error", "Malformed suggestionsConfig", null, 4, null);
            }
            SuggestionRuleConfig suggestionRuleConfig = (SuggestionRuleConfig) objM429constructorimpl2;
            List<SuggestionExperiment> suggestionExperiments = suggestionRuleConfig != null ? suggestionRuleConfig.getSuggestionExperiments() : null;
            return suggestionExperiments != null ? new com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst(suggestionExperiments) : new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("config_no_experiments", "No Experiments found", null, 4, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.pd.common.network.N1vNRFSd> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ JSONArray $jsonArray;
        final /* synthetic */ String $openSource;
        final /* synthetic */ ReminderPaginationData $reminderPagination;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ Continuation njNibPNp;

            public MY3jR(Continuation continuation) {
                this.njNibPNp = continuation;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError error) {
                Object objM429constructorimpl;
                byte[] bArr;
                Intrinsics.checkNotNullParameter(error, "error");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    NetworkResponse networkResponse = error.networkResponse;
                    objM429constructorimpl = Result.m429constructorimpl((networkResponse == null || (bArr = networkResponse.data) == null) ? null : new JSONObject(new String(bArr, Charsets.UTF_8)));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m432exceptionOrNullimpl(objM429constructorimpl);
                JSONObject jSONObject = (JSONObject) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
                if (jSONObject == null) {
                    this.njNibPNp.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("-1", "Suggestion API Failed", null, 4, null)));
                    return;
                }
                Continuation continuation = this.njNibPNp;
                String strOptString = jSONObject.optString("respCode", "-1");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = jSONObject.optString("respMessage", "Suggestion API Failed");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                continuation.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR(strOptString, strOptString2, null, 4, null)));
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                RemindersApiResponse remindersApiResponse = iJRPaytmDataModel instanceof RemindersApiResponse ? (RemindersApiResponse) iJRPaytmDataModel : null;
                if (remindersApiResponse == null) {
                    Continuation continuation = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("-1", "Parsing error", null, 4, null)));
                    return;
                }
                if (StringsKt.equals(remindersApiResponse.getStatus(), "success", true)) {
                    Continuation continuation2 = this.njNibPNp;
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation2.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst(remindersApiResponse)));
                } else if (StringsKt.equals(remindersApiResponse.getStatus(), "failure", true)) {
                    Continuation continuation3 = this.njNibPNp;
                    String responseCode = remindersApiResponse.getResponseCode();
                    if (responseCode == null) {
                        responseCode = "-1";
                    }
                    String message = remindersApiResponse.getMessage();
                    if (message == null) {
                        message = "Suggestion API Failed";
                    }
                    continuation3.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR(responseCode, message, null, 4, null)));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(ReminderPaginationData reminderPaginationData, JSONArray jSONArray, AAnYcst aAnYcst, String str, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$reminderPagination = reminderPaginationData;
            this.$jsonArray = jSONArray;
            this.this$0 = aAnYcst;
            this.$openSource = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(this.$reminderPagination, this.$jsonArray, this.this$0, this.$openSource, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ReminderPaginationData reminderPaginationData = this.$reminderPagination;
            JSONObject jSONObject = null;
            if ((reminderPaginationData != null ? reminderPaginationData.getDateTime() : null) != null) {
                jSONObject = new JSONObject();
                jSONObject.put("dateTime", this.$reminderPagination.getDateTime());
            }
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = this.$jsonArray;
            jSONObject2.put("pagination", jSONObject);
            jSONObject2.put("type", jSONArray);
            AAnYcst aAnYcst = this.this$0;
            String str = this.$openSource;
            this.L$0 = jSONObject2;
            this.L$1 = aAnYcst;
            this.L$2 = str;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            String string = Uri.parse(aAnYcst.aXYSYCVY.jwHWK()).buildUpon().appendQueryParameter("openSource", str).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            new CJRCommonNetworkCallBuilder().setContext(aAnYcst.eszJ2B0a).setVerticalId(CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY).setUrl(string).setRequestBody(jSONObject2.toString()).setType(CJRCommonNetworkCall.MethodType.POST).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setForceReceiveUiThread(false).setScreenName("reminders").setModel(new RemindersApiResponse(null, null, null, null, null, null, 63, null)).setRequestHeaders(aAnYcst.eTQUrp()).setPaytmCommonApiListener(new MY3jR(safeContinuation)).build().performNetworkRequest();
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.pd.common.network.N1vNRFSd> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ String $openSource;
        final /* synthetic */ String $recPayId;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ Continuation njNibPNp;

            public MY3jR(Continuation continuation) {
                this.njNibPNp = continuation;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError error) {
                Object objM429constructorimpl;
                byte[] bArr;
                Intrinsics.checkNotNullParameter(error, "error");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    NetworkResponse networkResponse = error.networkResponse;
                    objM429constructorimpl = Result.m429constructorimpl((networkResponse == null || (bArr = networkResponse.data) == null) ? null : new JSONObject(new String(bArr, Charsets.UTF_8)));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m432exceptionOrNullimpl(objM429constructorimpl);
                JSONObject jSONObject = (JSONObject) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
                if (jSONObject == null) {
                    this.njNibPNp.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("-1", "Delete Reminder API Failed", null, 4, null)));
                    return;
                }
                Continuation continuation = this.njNibPNp;
                String strOptString = jSONObject.optString("respCode", "-1");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = jSONObject.optString("respMessage", "Delete Reminder API Failed");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                continuation.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR(strOptString, strOptString2, null, 4, null)));
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                ResponseModel responseModel = iJRPaytmDataModel instanceof ResponseModel ? (ResponseModel) iJRPaytmDataModel : null;
                if (responseModel == null) {
                    Continuation continuation = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("-1", "Parsing error", null, 4, null)));
                } else {
                    if (StringsKt.equals(responseModel.getStatus(), "Success", true)) {
                        Continuation continuation2 = this.njNibPNp;
                        Result.Companion companion2 = Result.INSTANCE;
                        continuation2.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst(Unit.INSTANCE)));
                        return;
                    }
                    Continuation continuation3 = this.njNibPNp;
                    String responseCode = responseModel.getResponseCode();
                    if (responseCode == null) {
                        responseCode = "-1";
                    }
                    String message = responseModel.getMessage();
                    if (message == null) {
                        message = "Delete Reminder API Failed";
                    }
                    continuation3.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR(responseCode, message, null, 4, null)));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(String str, String str2, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$openSource = str;
            this.$recPayId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new JQAVH(this.$openSource, this.$recPayId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            AAnYcst aAnYcst = AAnYcst.this;
            String str = this.$openSource;
            String str2 = this.$recPayId;
            this.L$0 = aAnYcst;
            this.L$1 = str;
            this.L$2 = str2;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            String string = Uri.parse(aAnYcst.aXYSYCVY.eTQUrp()).buildUpon().appendQueryParameter("openSource", str).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            HashMap mapETQUrp = aAnYcst.eTQUrp();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("recPayId", str2);
            jSONObject.put("state", "PAID");
            new CJRCommonNetworkCallBuilder().setContext(aAnYcst.eszJ2B0a).setVerticalId(CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY).setUrl(string).setRequestBody(jSONObject.toString()).setType(CJRCommonNetworkCall.MethodType.POST).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setForceReceiveUiThread(false).setScreenName("reminders").setModel(new ResponseModel(null, null, null, null, null, 31, null)).setRequestHeaders(mapETQUrp).setPaytmCommonApiListener(new MY3jR(safeContinuation)).build().performNetworkRequest();
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.pd.common.network.N1vNRFSd> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $appVersion;
        final /* synthetic */ String $qrData;
        final /* synthetic */ Throwable $throwable;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ Continuation njNibPNp;
            public final /* synthetic */ Throwable vo5p9AUA;

            public MY3jR(Continuation continuation, Throwable th2) {
                this.njNibPNp = continuation;
                this.vo5p9AUA = th2;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Continuation continuation = this.njNibPNp;
                Throwable thDUI84 = C3.RFQ3AA8.dUI84(new Exception("QR Info API Failed"), error, this.vo5p9AUA);
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thDUI84)));
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                QRInfoResponse qRInfoResponse = iJRPaytmDataModel instanceof QRInfoResponse ? (QRInfoResponse) iJRPaytmDataModel : null;
                if (qRInfoResponse != null) {
                    this.njNibPNp.resumeWith(Result.m429constructorimpl(qRInfoResponse));
                    return;
                }
                Continuation continuation = this.njNibPNp;
                Throwable thDUI84 = C3.RFQ3AA8.dUI84(new Exception("QR Info API Failed"), this.vo5p9AUA);
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thDUI84)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, String str2, Throwable th2, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$appVersion = str;
            this.$qrData = str2;
            this.$throwable = th2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new LNd998w(this.$appVersion, this.$qrData, this.$throwable, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            AAnYcst aAnYcst = AAnYcst.this;
            String strSMxPLer = aAnYcst.sMxPLer(aAnYcst.aXYSYCVY.jAM6dcNA());
            JSONObject jSONObject = new JSONObject();
            AAnYcst aAnYcst2 = AAnYcst.this;
            String str = this.$qrData;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("requestTimestamp", System.currentTimeMillis());
            jSONObject2.put("channelId", SDKConstants.APP);
            jSONObject2.put("requestId", aAnYcst2.gA0EO());
            Unit unit = Unit.INSTANCE;
            jSONObject.put(ScanNPayPaymentsConstants.HEAD, jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("qrCodeId", str);
            jSONObject3.put("tpap", true);
            jSONObject.put(ScanNPayPaymentsConstants.BODY, jSONObject3);
            Map<String, String> mapMapOf = MapsKt.mapOf(TuplesKt.to("token", p497q7.LNd998w.d3penA(AAnYcst.this.eszJ2B0a)), TuplesKt.to("tokenType", SDKConstants.SSO), TuplesKt.to("Content-Type", "application/json"));
            Map mapMapOf2 = MapsKt.mapOf(TuplesKt.to("appVersion", this.$appVersion));
            AAnYcst aAnYcst3 = AAnYcst.this;
            Throwable th2 = this.$throwable;
            this.L$0 = strSMxPLer;
            this.L$1 = jSONObject;
            this.L$2 = mapMapOf;
            this.L$3 = mapMapOf2;
            this.L$4 = aAnYcst3;
            this.L$5 = th2;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            new CJRCommonNetworkCallBuilder().setContext(aAnYcst3.eszJ2B0a).setVerticalId(CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY).setUrl(strSMxPLer).setRequestBody(jSONObject.toString()).setRequestQueryParamsMap(mapMapOf2).setType(CJRCommonNetworkCall.MethodType.POST).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setForceReceiveUiThread(false).setScreenName("Scanner").setModel(new QRInfoResponse(null, 1, null)).setRequestHeaders(mapMapOf).setPaytmCommonApiListener(new MY3jR(safeContinuation, th2)).build().performNetworkRequest();
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super QRInfoResponse> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ String $screenName;
        final /* synthetic */ Throwable $stackTraceThrowable;
        final /* synthetic */ String $url;
        final /* synthetic */ CJRCommonNetworkCall.UserFacing $userFacing;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX INFO: renamed from: com.paytm.android.pd.common.network.AAnYcst$Lx1jI$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1084AAnYcst extends IJRPaytmDataModel {
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ Throwable gmzPK;
            public final /* synthetic */ AAnYcst njNibPNp;
            public final /* synthetic */ Continuation vo5p9AUA;

            public MY3jR(AAnYcst aAnYcst, Continuation continuation, Throwable th2) {
                this.njNibPNp = aAnYcst;
                this.vo5p9AUA = continuation;
                this.gmzPK = th2;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError p10) {
                Intrinsics.checkNotNullParameter(p10, "p2");
                Continuation continuation = this.vo5p9AUA;
                Throwable thDUI84 = C3.RFQ3AA8.dUI84(p10, this.gmzPK);
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thDUI84)));
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel p10) {
                Intrinsics.checkNotNullParameter(p10, "p0");
                AAnYcst aAnYcst = this.njNibPNp;
                NetworkResponse networkResponse = p10.getNetworkResponse();
                Intrinsics.checkNotNullExpressionValue(networkResponse, "getNetworkResponse(...)");
                String strNyeBEo = aAnYcst.nyeBEo(networkResponse);
                if (strNyeBEo != null) {
                    this.vo5p9AUA.resumeWith(Result.m429constructorimpl((HomeResponse) com.paytm.eventflux.sdk.W7Cnq5.eszJ2B0a.eszJ2B0a().fromJson(strNyeBEo, HomeResponse.class)));
                } else {
                    Continuation continuation = this.vo5p9AUA;
                    Throwable thDUI84 = C3.RFQ3AA8.dUI84(new Throwable("Response is null"), this.gmzPK);
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thDUI84)));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String str, AAnYcst aAnYcst, CJRCommonNetworkCall.UserFacing userFacing, String str2, Throwable th2, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$url = str;
            this.this$0 = aAnYcst;
            this.$userFacing = userFacing;
            this.$screenName = str2;
            this.$stackTraceThrowable = th2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Lx1jI(this.$url, this.this$0, this.$userFacing, this.$screenName, this.$stackTraceThrowable, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$url;
            AAnYcst aAnYcst = this.this$0;
            CJRCommonNetworkCall.UserFacing userFacing = this.$userFacing;
            String str2 = this.$screenName;
            Throwable th2 = this.$stackTraceThrowable;
            this.L$0 = str;
            this.L$1 = aAnYcst;
            this.L$2 = userFacing;
            this.L$3 = str2;
            this.L$4 = th2;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            String strEszJ2B0a = VVpVRy.eszJ2B0a(str, p497q7.LNd998w.akPTh9t());
            Intrinsics.checkNotNull(strEszJ2B0a);
            String str3 = aAnYcst.sMxPLer(strEszJ2B0a) + "&client=androidapp";
            CJRCommonNetworkCallBuilder cJRCommonNetworkCallBuilder = new CJRCommonNetworkCallBuilder();
            cJRCommonNetworkCallBuilder.setContext(aAnYcst.eszJ2B0a);
            cJRCommonNetworkCallBuilder.setUrl(aAnYcst.sMxPLer(str3));
            cJRCommonNetworkCallBuilder.setRequestHeaders(aAnYcst.eImdmIyv());
            cJRCommonNetworkCallBuilder.setUserFacing(userFacing);
            cJRCommonNetworkCallBuilder.setScreenName(str2);
            cJRCommonNetworkCallBuilder.setVerticalId(CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY);
            cJRCommonNetworkCallBuilder.setType(CJRCommonNetworkCall.MethodType.POST);
            cJRCommonNetworkCallBuilder.setRequestBody(null);
            cJRCommonNetworkCallBuilder.setForceReceiveUiThread(false);
            cJRCommonNetworkCallBuilder.setPaytmCommonApiListener(new MY3jR(aAnYcst, safeContinuation, th2));
            cJRCommonNetworkCallBuilder.setModel(new C1084AAnYcst());
            cJRCommonNetworkCallBuilder.setShouldSkipCache(false);
            cJRCommonNetworkCallBuilder.setmEnableHeaderCaching(true);
            cJRCommonNetworkCallBuilder.setDefaultParamsNeeded(true);
            cJRCommonNetworkCallBuilder.build().performNetworkRequestWithId();
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super HomeResponse> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $openSource;
        final /* synthetic */ String $recPayId;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.paytm.android.pd.common.network.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1085MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ Continuation njNibPNp;

            public C1085MY3jR(Continuation continuation) {
                this.njNibPNp = continuation;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError error) {
                Object objM429constructorimpl;
                byte[] bArr;
                Intrinsics.checkNotNullParameter(error, "error");
                NetworkCustomError.ErrorType errorType = error.getErrorType();
                NetworkCustomError.ErrorType errorType2 = NetworkCustomError.ErrorType.NoConnectionError;
                if (errorType == errorType2) {
                    Continuation continuation = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("-1", "No internet connection", errorType2)));
                    return;
                }
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    NetworkResponse networkResponse = error.networkResponse;
                    objM429constructorimpl = Result.m429constructorimpl((networkResponse == null || (bArr = networkResponse.data) == null) ? null : new JSONObject(new String(bArr, Charsets.UTF_8)));
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m432exceptionOrNullimpl(objM429constructorimpl);
                JSONObject jSONObject = (JSONObject) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
                if (jSONObject == null) {
                    this.njNibPNp.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("-1", "Delete Reminder API Failed", null, 4, null)));
                    return;
                }
                Continuation continuation2 = this.njNibPNp;
                String strOptString = jSONObject.optString("respCode", "-1");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = jSONObject.optString("respMessage", "Delete Reminder API Failed");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                continuation2.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR(strOptString, strOptString2, null, 4, null)));
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                ResponseModel responseModel = iJRPaytmDataModel instanceof ResponseModel ? (ResponseModel) iJRPaytmDataModel : null;
                if (responseModel == null) {
                    Continuation continuation = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("-1", "Parsing error", null, 4, null)));
                } else {
                    if (StringsKt.equals(responseModel.getStatus(), "Success", true)) {
                        Continuation continuation2 = this.njNibPNp;
                        Result.Companion companion2 = Result.INSTANCE;
                        continuation2.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst(Unit.INSTANCE)));
                        return;
                    }
                    Continuation continuation3 = this.njNibPNp;
                    String responseCode = responseModel.getResponseCode();
                    if (responseCode == null) {
                        responseCode = "-1";
                    }
                    String message = responseModel.getMessage();
                    if (message == null) {
                        message = "Delete Reminder API Failed";
                    }
                    continuation3.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR(responseCode, message, null, 4, null)));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$openSource = str;
            this.$recPayId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new MY3jR(this.$openSource, this.$recPayId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            AAnYcst aAnYcst = AAnYcst.this;
            String str = this.$openSource;
            String str2 = this.$recPayId;
            this.L$0 = aAnYcst;
            this.L$1 = str;
            this.L$2 = str2;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            String string = Uri.parse(aAnYcst.aXYSYCVY.zDWsfFRp()).buildUpon().appendQueryParameter("openSource", str).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            HashMap mapETQUrp = aAnYcst.eTQUrp();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("recPayId", str2);
            new CJRCommonNetworkCallBuilder().setContext(aAnYcst.eszJ2B0a).setVerticalId(CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY).setUrl(string).setRequestBody(jSONObject.toString()).setType(CJRCommonNetworkCall.MethodType.POST).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setForceReceiveUiThread(false).setScreenName("reminders").setModel(new ResponseModel(null, null, null, null, null, 31, null)).setRequestHeaders(mapETQUrp).setPaytmCommonApiListener(new C1085MY3jR(safeContinuation)).build().performNetworkRequest();
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.pd.common.network.N1vNRFSd> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $screenName;
        final /* synthetic */ Throwable $stackTraceThrowable;
        final /* synthetic */ String $vpa;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ Continuation njNibPNp;
            public final /* synthetic */ Throwable vo5p9AUA;

            public MY3jR(Continuation continuation, Throwable th2) {
                this.njNibPNp = continuation;
                this.vo5p9AUA = th2;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError error) {
                Object objM429constructorimpl;
                byte[] bArr;
                Intrinsics.checkNotNullParameter(error, "error");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    NetworkResponse networkResponse = error.networkResponse;
                    objM429constructorimpl = Result.m429constructorimpl((networkResponse == null || (bArr = networkResponse.data) == null) ? null : new JSONObject(new String(bArr, Charsets.UTF_8)));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m432exceptionOrNullimpl(objM429constructorimpl);
                JSONObject jSONObject = (JSONObject) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
                if (jSONObject != null && Intrinsics.areEqual(jSONObject.optString("respCode"), "BT_INV_420")) {
                    this.njNibPNp.resumeWith(Result.m429constructorimpl(new p250i4.MY3jR("FAILURE", "BT_INV_420", jSONObject.optString("respMessage"), null, null, 24, null)));
                    return;
                }
                this.njNibPNp.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(C3.RFQ3AA8.dUI84(new Exception("VPA Api Failed with error: " + error), error, this.vo5p9AUA))));
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                p250i4.MY3jR mY3jR = iJRPaytmDataModel instanceof p250i4.MY3jR ? (p250i4.MY3jR) iJRPaytmDataModel : null;
                if (mY3jR != null && StringsKt.equals("success", mY3jR.getStatus(), true)) {
                    this.njNibPNp.resumeWith(Result.m429constructorimpl(mY3jR));
                    return;
                }
                Continuation continuation = this.njNibPNp;
                Throwable thDUI84 = C3.RFQ3AA8.dUI84(new Exception("UPI id not found"), this.vo5p9AUA);
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thDUI84)));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, String str2, Throwable th2, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$vpa = str;
            this.$screenName = str2;
            this.$stackTraceThrowable = th2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new N1vNRFSd(this.$vpa, this.$screenName, this.$stackTraceThrowable, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            AAnYcst aAnYcst = AAnYcst.this;
            String str = this.$vpa;
            String str2 = this.$screenName;
            Throwable th2 = this.$stackTraceThrowable;
            this.L$0 = aAnYcst;
            this.L$1 = str;
            this.L$2 = str2;
            this.L$3 = th2;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            HashMap mapMK94T = aAnYcst.mK94T();
            String strAsrpyB = aAnYcst.aXYSYCVY.asrpyB();
            mapMK94T.put("receiverVpa", str);
            new CJRCommonNetworkCallBuilder().setContext(aAnYcst.eszJ2B0a).setUrl(strAsrpyB).setVerticalId(CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setScreenName(str2).setForceReceiveUiThread(false).setModel(new p250i4.MY3jR(null, null, null, null, null, 31, null)).setType(CJRCommonNetworkCall.MethodType.GET).setRequestHeaders(mapMK94T).setPaytmCommonApiListener(new MY3jR(safeContinuation, th2)).build().performNetworkRequest();
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super p250i4.MY3jR> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $audioUrl;
        final /* synthetic */ Throwable $stackTraceThrowable;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ Continuation njNibPNp;
            public final /* synthetic */ Throwable vo5p9AUA;

            public MY3jR(Continuation continuation, Throwable th2) {
                this.njNibPNp = continuation;
                this.vo5p9AUA = th2;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Continuation continuation = this.njNibPNp;
                Throwable thDUI84 = C3.RFQ3AA8.dUI84(new Exception("Api Failed"), error, this.vo5p9AUA);
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thDUI84)));
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                com.paytm.android.pd.common.network.LNd998w lNd998w = iJRPaytmDataModel instanceof com.paytm.android.pd.common.network.LNd998w ? (com.paytm.android.pd.common.network.LNd998w) iJRPaytmDataModel : null;
                if (lNd998w != null) {
                    Continuation continuation = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(lNd998w.getByteArray()));
                } else {
                    Continuation continuation2 = this.njNibPNp;
                    Throwable thDUI84 = C3.RFQ3AA8.dUI84(new Exception("Audio URL is invalid"), this.vo5p9AUA);
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation2.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thDUI84)));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(String str, Throwable th2, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$audioUrl = str;
            this.$stackTraceThrowable = th2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new RFQ3AA8(this.$audioUrl, this.$stackTraceThrowable, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            AAnYcst aAnYcst = AAnYcst.this;
            String str = this.$audioUrl;
            Throwable th2 = this.$stackTraceThrowable;
            this.L$0 = aAnYcst;
            this.L$1 = str;
            this.L$2 = th2;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            new CJRCommonNetworkCallBuilder().setContext(aAnYcst.eszJ2B0a).setVerticalId(CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY).setUrl(str).setRequestBody(null).setType(CJRCommonNetworkCall.MethodType.GET).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setForceReceiveUiThread(false).setScreenName("toMobile").setModel(new com.paytm.android.pd.common.network.LNd998w()).setPaytmCommonApiListener(new MY3jR(safeContinuation, th2)).build().performNetworkRequest();
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super byte[]> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ JSONArray $jsonArray;
        final /* synthetic */ String $openSource;
        final /* synthetic */ ReminderPaginationData $reminderPagination;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ AAnYcst this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ Continuation njNibPNp;

            public MY3jR(Continuation continuation) {
                this.njNibPNp = continuation;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError error) {
                Object objM429constructorimpl;
                byte[] bArr;
                Intrinsics.checkNotNullParameter(error, "error");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    NetworkResponse networkResponse = error.networkResponse;
                    objM429constructorimpl = Result.m429constructorimpl((networkResponse == null || (bArr = networkResponse.data) == null) ? null : new JSONObject(new String(bArr, Charsets.UTF_8)));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m432exceptionOrNullimpl(objM429constructorimpl);
                JSONObject jSONObject = (JSONObject) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
                if (jSONObject == null) {
                    this.njNibPNp.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("-1", "Delta API Failed", null, 4, null)));
                    return;
                }
                Continuation continuation = this.njNibPNp;
                String strOptString = jSONObject.optString("respCode", "-1");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = jSONObject.optString("respMessage", "Delta API Failed");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                continuation.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR(strOptString, strOptString2, null, 4, null)));
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                RemindersApiResponse remindersApiResponse = iJRPaytmDataModel instanceof RemindersApiResponse ? (RemindersApiResponse) iJRPaytmDataModel : null;
                if (remindersApiResponse == null) {
                    Continuation continuation = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("-1", "Parsing error", null, 4, null)));
                    return;
                }
                remindersApiResponse.toString();
                if (StringsKt.equals(remindersApiResponse.getStatus(), "success", true)) {
                    Continuation continuation2 = this.njNibPNp;
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation2.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst(remindersApiResponse)));
                } else if (StringsKt.equals(remindersApiResponse.getStatus(), "failure", true)) {
                    Continuation continuation3 = this.njNibPNp;
                    String responseCode = remindersApiResponse.getResponseCode();
                    if (responseCode == null) {
                        responseCode = "-1";
                    }
                    String message = remindersApiResponse.getMessage();
                    if (message == null) {
                        message = "Delta API Failed";
                    }
                    continuation3.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR(responseCode, message, null, 4, null)));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(ReminderPaginationData reminderPaginationData, JSONArray jSONArray, AAnYcst aAnYcst, String str, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$reminderPagination = reminderPaginationData;
            this.$jsonArray = jSONArray;
            this.this$0 = aAnYcst;
            this.$openSource = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(this.$reminderPagination, this.$jsonArray, this.this$0, this.$openSource, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            ReminderPaginationData reminderPaginationData = this.$reminderPagination;
            JSONObject jSONObject = null;
            if ((reminderPaginationData != null ? reminderPaginationData.getDateTime() : null) != null) {
                jSONObject = new JSONObject();
                jSONObject.put("dateTime", this.$reminderPagination.getDateTime());
            }
            JSONObject jSONObject2 = new JSONObject();
            JSONArray jSONArray = this.$jsonArray;
            jSONObject2.put("pagination", jSONObject);
            jSONObject2.put("type", jSONArray);
            AAnYcst aAnYcst = this.this$0;
            String str = this.$openSource;
            this.L$0 = jSONObject2;
            this.L$1 = aAnYcst;
            this.L$2 = str;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            String string = Uri.parse(aAnYcst.aXYSYCVY.zPJpxWz()).buildUpon().appendQueryParameter("openSource", str).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            new CJRCommonNetworkCallBuilder().setContext(aAnYcst.eszJ2B0a).setVerticalId(CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY).setUrl(string).setRequestBody(jSONObject2.toString()).setType(CJRCommonNetworkCall.MethodType.POST).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).setForceReceiveUiThread(false).setScreenName("reminders").setModel(new RemindersApiResponse(null, null, null, null, null, null, 63, null)).setRequestHeaders(aAnYcst.eTQUrp()).setPaytmCommonApiListener(new MY3jR(safeContinuation)).build().performNetworkRequest();
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.pd.common.network.N1vNRFSd> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ String $ifscCode;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements PaytmCommonApiListener {
            public final /* synthetic */ Continuation njNibPNp;

            public MY3jR(Continuation continuation) {
                this.njNibPNp = continuation;
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError error) {
                Object objM429constructorimpl;
                byte[] bArr;
                Intrinsics.checkNotNullParameter(error, "error");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    NetworkResponse networkResponse = error.networkResponse;
                    objM429constructorimpl = Result.m429constructorimpl((networkResponse == null || (bArr = networkResponse.data) == null) ? null : new JSONObject(new String(bArr, Charsets.UTF_8)));
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                }
                Result.m432exceptionOrNullimpl(objM429constructorimpl);
                JSONObject jSONObject = (JSONObject) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
                if (jSONObject == null) {
                    this.njNibPNp.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR(String.valueOf(i10), "Get Bank Details API Failed", null, 4, null)));
                    return;
                }
                Continuation continuation = this.njNibPNp;
                String strOptString = jSONObject.optString("statusCode", String.valueOf(i10));
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String strOptString2 = jSONObject.optString("statusMessage", "Get Bank Details API Failed");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                continuation.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR(strOptString, strOptString2, null, 4, null)));
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                p553s3.RFQ3AA8 rfq3aa8 = iJRPaytmDataModel instanceof p553s3.RFQ3AA8 ? (p553s3.RFQ3AA8) iJRPaytmDataModel : null;
                if (rfq3aa8 != null) {
                    Continuation continuation = this.njNibPNp;
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.AAnYcst(rfq3aa8)));
                } else {
                    Continuation continuation2 = this.njNibPNp;
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation2.resumeWith(Result.m429constructorimpl(new com.paytm.android.pd.common.network.N1vNRFSd.MY3jR("-1", "Parsing error", null, 4, null)));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(String str, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$ifscCode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AAnYcst.this.new XbU7b(this.$ifscCode, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NetworkRetryPolicy networkRetryPolicy;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            AAnYcst aAnYcst = AAnYcst.this;
            String str = this.$ifscCode;
            this.L$0 = aAnYcst;
            this.L$1 = str;
            this.label = 1;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
            Throwable th2 = new Throwable();
            String strRCZ0V = aAnYcst.aXYSYCVY.rCZ0V();
            if (URLUtil.isValidUrl(strRCZ0V)) {
                String strBsO5Vo = aAnYcst.bsO5Vo(strRCZ0V);
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("ifscCode", str);
                } catch (Exception e10) {
                    e10.getMessage();
                }
                HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("userToken", p497q7.LNd998w.d3penA(aAnYcst.eszJ2B0a)), TuplesKt.to("userId", p497q7.LNd998w.gOqrBax(aAnYcst.eszJ2B0a)), TuplesKt.to("requestId", aAnYcst.gA0EO()), TuplesKt.to("Content-Type", "application/json"));
                int iOyaOvpOs = aAnYcst.aXYSYCVY.oyaOvpOs();
                boolean zSupclA = aAnYcst.aXYSYCVY.supclA();
                Timeouts timeoutsRJCQt16 = p557s7.XbU7b.eszJ2B0a.rJCQt16(strBsO5Vo);
                if (timeoutsRJCQt16 != null) {
                    int iRE2D9ww = aAnYcst.aXYSYCVY.rE2D9ww();
                    int iElpzZmY = aAnYcst.aXYSYCVY.elpzZmY();
                    int iYRhi0ouT = aAnYcst.aXYSYCVY.yRhi0ouT();
                    Integer connectTimeout = timeoutsRJCQt16.getConnectTimeout();
                    if (connectTimeout != null) {
                        iRE2D9ww = connectTimeout.intValue();
                    }
                    int i11 = iRE2D9ww;
                    Integer writeTimeout = timeoutsRJCQt16.getWriteTimeout();
                    if (writeTimeout != null) {
                        iYRhi0ouT = writeTimeout.intValue();
                    }
                    int i12 = iYRhi0ouT;
                    Integer readTimeout = timeoutsRJCQt16.getReadTimeout();
                    if (readTimeout != null) {
                        iElpzZmY = readTimeout.intValue();
                    }
                    int i13 = iElpzZmY;
                    Integer maxNumRetries = timeoutsRJCQt16.getMaxNumRetries();
                    int iIntValue = maxNumRetries != null ? maxNumRetries.intValue() : 1;
                    Float backoffMultiplier = timeoutsRJCQt16.getBackoffMultiplier();
                    networkRetryPolicy = new NetworkRetryPolicy(i11, i12, i13, iIntValue, backoffMultiplier != null ? backoffMultiplier.floatValue() : 1.0f);
                    timeoutsRJCQt16.getConnectTimeout();
                    timeoutsRJCQt16.getWriteTimeout();
                    timeoutsRJCQt16.getReadTimeout();
                    timeoutsRJCQt16.getMaxNumRetries();
                    timeoutsRJCQt16.getBackoffMultiplier();
                } else {
                    networkRetryPolicy = null;
                }
                CJRCommonNetworkCallBuilder paytmCommonApiListener = new CJRCommonNetworkCallBuilder().appendSimSubscriptionId(true).setContext(aAnYcst.eszJ2B0a).setUrl(strBsO5Vo).setVerticalId(CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY).setUserFacing(CJRCommonNetworkCall.UserFacing.USER_FACING).enableRetryCount(zSupclA).enableExtraLogging().setScreenName("enterBankDetails").setForceReceiveUiThread(false).setModel(new p553s3.RFQ3AA8()).setType(CJRCommonNetworkCall.MethodType.POST).setRequestHeaders(mapHashMapOf).setRequestQueryParamsMap(null).setRequestBody(jSONObject.toString()).setDefaultParamsNeeded(true).setPaytmCommonApiListener(new MY3jR(safeContinuation));
                if (networkRetryPolicy != null) {
                    paytmCommonApiListener.setRetryPolicy(networkRetryPolicy);
                } else if (iOyaOvpOs != -1) {
                    paytmCommonApiListener.setRetryCount(iOyaOvpOs);
                }
                paytmCommonApiListener.build().performNetworkRequest();
            } else {
                Throwable thDUI84 = C3.RFQ3AA8.dUI84(new Exception("Invalid URL: " + strRCZ0V), th2);
                Result.Companion companion = Result.INSTANCE;
                safeContinuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(thDUI84)));
            }
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super com.paytm.android.pd.common.network.N1vNRFSd> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AAnYcst(Context context, H3.MY3jR configStore, UjGBKKw ioDispatcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        this.eszJ2B0a = context;
        this.aXYSYCVY = configStore;
        this.eLbhX59K = ioDispatcher;
    }

    @Override // com.paytm.android.pd.common.network.MY3jR
    public Object aXYSYCVY(String str, String str2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new C1083AAnYcst(str, str2, new Throwable(), null), continuation);
    }

    public final String bsO5Vo(String str) {
        String strC1pvtY = c1pvtY();
        if (!StringsKt.isBlank(str) && StringsKt.contains$default((CharSequence) str, (CharSequence) "?", false, 2, (Object) null)) {
            String strSubstring = strC1pvtY.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            strC1pvtY = "&" + strSubstring;
        }
        return str + strC1pvtY;
    }

    @Override // com.paytm.android.pd.common.network.MY3jR
    public Object dUI84(String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new RFQ3AA8(str, new Throwable(), null), continuation);
    }

    public final Map eImdmIyv() {
        HashMap mapOsx7Pl0E = p497q7.Lx1jI.osx7Pl0E(new HashMap(), this.eszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(mapOsx7Pl0E, "addSSOTokenInHeader(...)");
        return mapOsx7Pl0E;
    }

    public final HashMap eTQUrp() {
        String strGA0EO = gA0EO();
        HashMap map = new HashMap();
        map.put("userToken", p497q7.LNd998w.d3penA(this.eszJ2B0a));
        map.put("userId", p497q7.LNd998w.gOqrBax(this.eszJ2B0a));
        map.put("reqId", strGA0EO);
        return map;
    }

    public final String gA0EO() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return "PTM" + StringsKt.padEnd(StringsKt.replace$default(string, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null), 32, '9');
    }

    @Override // com.paytm.android.pd.common.network.MY3jR
    public Object ivfTYNl(String str, String str2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new LNd998w(str2, str, new Throwable(), null), continuation);
    }

    @Override // com.paytm.android.pd.common.network.MY3jR
    public Object jAM6dcNA(String str, CJRCommonNetworkCall.UserFacing userFacing, String str2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new Lx1jI(str, this, userFacing, str2, new Throwable(), null), continuation);
    }

    public final boolean jdF33N(Map map) {
        String str;
        return StringsKt.equals("gzip", (map == null || (str = (String) map.get("Content-Encoding")) == null) ? null : C3.RFQ3AA8.oZ7qYn(str), true);
    }

    public final HashMap mK94T() {
        HashMap map = new HashMap();
        map.put(AddMoneyConstants.USER_TOKEN, p497q7.LNd998w.d3penA(this.eszJ2B0a));
        map.put(SFMiYa.REQUEST_TOKEN, gA0EO());
        map.put("userId", p497q7.LNd998w.gOqrBax(this.eszJ2B0a));
        return map;
    }

    @Override // com.paytm.android.pd.common.network.MY3jR
    public Object mTWLV(String str, String str2, String str3, String str4, p583t3.MY3jR.InterfaceC2254MY3jR interfaceC2254MY3jR, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new Bv3FS(str, str2, str3, str4, interfaceC2254MY3jR, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final String nyeBEo(NetworkResponse networkResponse) {
        try {
            if (jdF33N(networkResponse.headers)) {
                return GzipUtils.convertString(GzipUtils.convertReader(networkResponse.data));
            }
            if (!wtGiK9b(networkResponse.headers)) {
                byte[] data = networkResponse.data;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                return new String(data, Charsets.UTF_8);
            }
            byte[] data2 = networkResponse.data;
            Intrinsics.checkNotNullExpressionValue(data2, "data");
            Reader readerConvertReader = BrotliUtils.convertReader(data2);
            if (readerConvertReader != null) {
                return BrotliUtils.convertString(readerConvertReader);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.paytm.android.pd.common.network.MY3jR
    public Object osx7Pl0E(String str, String str2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new N1vNRFSd(str, str2, new Throwable(), null), continuation);
    }

    @Override // com.paytm.android.pd.common.network.MY3jR
    public Object rJCQt16(ReminderPaginationData reminderPaginationData, JSONArray jSONArray, String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new HicDZW(reminderPaginationData, jSONArray, this, str, null), continuation);
    }

    @Override // com.paytm.android.pd.common.network.MY3jR
    public Object rjljd6i(String str, String str2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new JQAVH(str2, str, null), continuation);
    }

    @Override // com.paytm.android.pd.common.network.MY3jR
    public Object rtsRj(String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new XbU7b(str, null), continuation);
    }

    public final String sMxPLer(String str) {
        String strELbhX59K = p497q7.Lx1jI.eLbhX59K(this.eszJ2B0a, str);
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "addDefaultParamsWithoutSSO(...)");
        return strELbhX59K;
    }

    @Override // com.paytm.android.pd.common.network.MY3jR
    public Object uYRSwDm(String str, String str2, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new MY3jR(str2, str, null), continuation);
    }

    public final boolean wtGiK9b(Map map) {
        String str;
        return StringsKt.equals("br", (map == null || (str = (String) map.get("Content-Encoding")) == null) ? null : C3.RFQ3AA8.oZ7qYn(str), true);
    }

    @Override // com.paytm.android.pd.common.network.MY3jR
    public Object yxejkub(ReminderPaginationData reminderPaginationData, JSONArray jSONArray, String str, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new W7Cnq5(reminderPaginationData, jSONArray, this, str, null), continuation);
    }

    @Override // com.paytm.android.pd.common.network.MY3jR
    public Object zDWsfFRp(Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.eLbhX59K, new GU39Hcg(null), continuation);
    }

    public final String c1pvtY() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("?");
        String strMK94T = p497q7.LNd998w.mK94T(this.eszJ2B0a);
        String strGA0EO = p497q7.LNd998w.gA0EO(this.eszJ2B0a);
        if (strMK94T == null || StringsKt.isBlank(strMK94T)) {
            strMK94T = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        if (strGA0EO == null || StringsKt.isBlank(strGA0EO)) {
            strGA0EO = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        int length = sb2.length();
        String str = jGfEYZZVjlBl.cDCz;
        if (length > 1) {
            sb2.append("&latitude" + str + strMK94T + "&longitude" + str + strGA0EO);
        } else {
            sb2.append("latitude" + str + strMK94T + "&longitude" + str + strGA0EO);
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        if (sb2.length() > 1) {
            sb2.append("&timestamp" + str + strValueOf);
        } else {
            sb2.append("timestamp" + str + strValueOf);
        }
        Context context = this.eszJ2B0a;
        Object systemService = context.getSystemService(p524r4.HicDZW.KEY_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        String strQ621agW = p497q7.Lx1jI.q621agW(context, (TelephonyManager) systemService);
        if (strQ621agW != null && strQ621agW.length() != 0) {
            if (sb2.length() > 1) {
                sb2.append("&deviceId" + str + strQ621agW);
            } else {
                sb2.append("deviceId" + str + strQ621agW);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
