package net.one97.paytm.phoenix.util;

import Vi.LanguageCodeModel;
import android.content.Context;
import android.net.UrlQuerySanitizer;
import android.webkit.WebResourceResponse;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRLocaleData;
import net.one97.paytm.common.entity.LangEntity;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.locale.storage.LocaleDBContract;
import net.one97.paytm.locale.storage.LocaleDBQuery;
import net.one97.paytm.phoenix.plugin.BUkEd;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class QLaNltKD {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ MY3jR vo5p9AUA;
        public final /* synthetic */ String zYD7SXW6;

        public AAnYcst(MY3jR mY3jR, String str, String str2) {
            this.vo5p9AUA = mY3jR;
            this.gmzPK = str;
            this.zYD7SXW6 = str2;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            if (networkCustomError == null || networkCustomError.networkResponse == null) {
                return;
            }
            this.vo5p9AUA.onResult(null);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            if (iJRPaytmDataModel instanceof CJRLocaleData) {
                CJRLocaleData cJRLocaleData = (CJRLocaleData) iJRPaytmDataModel;
                if (cJRLocaleData.ERROR == null) {
                    QLaNltKD.this.qLLw0g(this.vo5p9AUA, cJRLocaleData, this.gmzPK, this.zYD7SXW6);
                } else {
                    this.vo5p9AUA.onResult(null);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ ArrayList<LangEntity> $langData;
        final /* synthetic */ String $mLanguageCode;
        final /* synthetic */ String $mServiceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(String str, ArrayList<LangEntity> arrayList, String str2, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$mLanguageCode = str;
            this.$langData = arrayList;
            this.$mServiceId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$mLanguageCode, this.$langData, this.$mServiceId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(LocaleDBQuery.getDB().saveData(this.$mLanguageCode, this.$langData, this.$mServiceId));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ String $languageCode;
        final /* synthetic */ String $serviceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(String str, String str2, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$languageCode = str;
            this.$serviceId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$languageCode, this.$serviceId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(LocaleDBQuery.getDB().insertLanguageAndServiceIdTimestamp(this.$languageCode, this.$serviceId));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public interface MY3jR {
        void onResult(CJRLocaleData cJRLocaleData);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ MY3jR $callback;
        final /* synthetic */ String $languageCode;
        final /* synthetic */ CJRLocaleData $response;
        final /* synthetic */ String $serviceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(CJRLocaleData cJRLocaleData, String str, String str2, MY3jR mY3jR, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$response = cJRLocaleData;
            this.$languageCode = str;
            this.$serviceId = str2;
            this.$callback = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QLaNltKD.this.new N1vNRFSd(this.$response, this.$languageCode, this.$serviceId, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = QLaNltKD.this;
                CJRLocaleData cJRLocaleData = this.$response;
                String str = this.$languageCode;
                String str2 = this.$serviceId;
                this.label = 1;
                if (qLaNltKD.q1ORKN(cJRLocaleData, str, str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$callback.onResult(this.$response);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements PaytmCommonApiListener {
        public final /* synthetic */ Continuation gmzPK;
        public final /* synthetic */ Map vo5p9AUA;

        public RFQ3AA8(Map map, Continuation continuation) {
            this.vo5p9AUA = map;
            this.gmzPK = continuation;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            try {
                this.gmzPK.resumeWith(Result.m429constructorimpl(new WebResourceResponse("application/json", Charsets.UTF_8.name(), i10, "failure", this.vo5p9AUA, null)));
            } catch (Exception unused) {
                this.gmzPK.resumeWith(Result.m429constructorimpl(new WebResourceResponse("application/json", Charsets.UTF_8.name(), 500, "failure", this.vo5p9AUA, null)));
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
            JSONObject jSONObjectOZ7qYn;
            int i10;
            String str;
            try {
                if (iJRPaytmDataModel instanceof LanguageCodeModel) {
                    new JSONObject();
                    byte[] data = ((LanguageCodeModel) iJRPaytmDataModel).getNetworkResponse().data;
                    Intrinsics.checkNotNullExpressionValue(data, "data");
                    Charset charset = Charsets.UTF_8;
                    JSONObject jSONObject = new JSONObject(new String(data, charset));
                    if (((LanguageCodeModel) iJRPaytmDataModel).getERROR() == null) {
                        jSONObjectOZ7qYn = QLaNltKD.this.oZ7qYn(true, jSONObject);
                        str = "success";
                        i10 = 200;
                    } else {
                        String error = ((LanguageCodeModel) iJRPaytmDataModel).getERROR();
                        int i11 = error != null ? Integer.parseInt(error) : 0;
                        jSONObjectOZ7qYn = QLaNltKD.this.oZ7qYn(false, jSONObject);
                        i10 = i11;
                        str = "failure";
                    }
                    String strName = charset.name();
                    Map map = this.vo5p9AUA;
                    String string = jSONObjectOZ7qYn.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    byte[] bytes = string.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    this.gmzPK.resumeWith(Result.m429constructorimpl(new WebResourceResponse("application/json", strName, i10, str, map, new ByteArrayInputStream(bytes))));
                }
            } catch (Throwable th2) {
                WebResourceResponse webResourceResponse = new WebResourceResponse("application/json", Charsets.UTF_8.name(), 500, "failure", this.vo5p9AUA, null);
                Ac.HicDZW.zDWsfFRp(th2);
                this.gmzPK.resumeWith(Result.m429constructorimpl(webResourceResponse));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QLaNltKD.this.uTIfLNK0(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QLaNltKD.this.q1ORKN(null, null, null, this);
        }
    }

    public static /* synthetic */ JSONObject rjljd6i(QLaNltKD qLaNltKD, boolean z10, Object obj, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            obj = new JSONObject();
        }
        return qLaNltKD.oZ7qYn(z10, obj);
    }

    public final Object dUI84(String str, Context context, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        HashMap map = new HashMap();
        map.put("Accept-Encoding", "gzip");
        Map mapEszJ2B0a = BUkEd.eszJ2B0a.eszJ2B0a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, CJRCommonNetworkCall.VerticalId.f809H5);
        linkedHashMap.put("setDefaultParamsNeeded", Boxing.boxBoolean(false));
        linkedHashMap.put("retry_count", Boxing.boxInt(2));
        CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = new ZTkvew3().eszJ2B0a(context, GTMLoader.pGHyP().mO2eijT("fetch_supported_lang_list_url") + "?service=" + str, new RFQ3AA8(mapEszJ2B0a, safeContinuation), map, null, CJRCommonNetworkCall.MethodType.GET, null, new LanguageCodeModel(null, null, null, 7, null), CJRCommonNetworkCall.UserFacing.USER_FACING, linkedHashMap);
        if (p497q7.LNd998w.dhljW(context) && cJRCommonNetworkCallEszJ2B0a != null) {
            cJRCommonNetworkCallEszJ2B0a.performNetworkRequest();
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final void ivfTYNl(MY3jR callback, String serviceId, String languageCode, p503qe.Lx1jI pageInfo, Context context, long j10) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        Intrinsics.checkNotNullParameter(pageInfo, "pageInfo");
        Intrinsics.checkNotNullParameter(context, "context");
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("Accept-Encoding", "gzip"));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, CJRCommonNetworkCall.VerticalId.f809H5);
        linkedHashMap.put("setDefaultParamsNeeded", Boolean.FALSE);
        String strNZaGFW = GTMLoader.pGHyP().nZaGFW();
        UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer(strNZaGFW);
        if (!Intrinsics.areEqual(serviceId, LocaleDBContract.DEFAULT_SERVICE_ID)) {
            String value = urlQuerySanitizer.getValue("service");
            Intrinsics.checkNotNull(strNZaGFW);
            Intrinsics.checkNotNull(value);
            strNZaGFW = StringsKt.replace$default(strNZaGFW, value, serviceId, false, 4, (Object) null);
        }
        String str = strNZaGFW + "&language=" + languageCode + "-IN&page=" + pageInfo.eszJ2B0a() + "&pageSize=15000";
        if (j10 != 0) {
            str = str + "&timestamp=" + j10;
        }
        CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = new ZTkvew3().eszJ2B0a(context, str, new AAnYcst(callback, languageCode, serviceId), mapMutableMapOf, null, CJRCommonNetworkCall.MethodType.GET, null, new CJRLocaleData(), CJRCommonNetworkCall.UserFacing.USER_FACING, linkedHashMap);
        if (!p497q7.LNd998w.dhljW(context) || cJRCommonNetworkCallEszJ2B0a == null) {
            return;
        }
        cJRCommonNetworkCallEszJ2B0a.performNetworkRequest();
    }

    public final JSONObject oZ7qYn(boolean z10, Object data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", z10);
        jSONObject.put("data", data);
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r6.zPJpxWz(r7, r8, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object q1ORKN(net.one97.paytm.common.entity.CJRLocaleData r6, java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof net.one97.paytm.phoenix.util.QLaNltKD.XbU7b
            if (r0 == 0) goto L13
            r0 = r9
            net.one97.paytm.phoenix.util.QLaNltKD$XbU7b r0 = (net.one97.paytm.phoenix.util.QLaNltKD.XbU7b) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            net.one97.paytm.phoenix.util.QLaNltKD$XbU7b r0 = new net.one97.paytm.phoenix.util.QLaNltKD$XbU7b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)
            goto L69
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$2
            r8 = r6
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r6 = r0.L$1
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$0
            net.one97.paytm.phoenix.util.QLaNltKD r6 = (net.one97.paytm.phoenix.util.QLaNltKD) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L59
        L46:
            kotlin.ResultKt.throwOnFailure(r9)
            r0.L$0 = r5
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r6 = r5.uTIfLNK0(r6, r7, r8, r0)
            if (r6 != r1) goto L58
            goto L68
        L58:
            r6 = r5
        L59:
            r9 = 0
            r0.L$0 = r9
            r0.L$1 = r9
            r0.L$2 = r9
            r0.label = r3
            java.lang.Object r6 = r6.zPJpxWz(r7, r8, r0)
            if (r6 != r1) goto L69
        L68:
            return r1
        L69:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.phoenix.util.QLaNltKD.q1ORKN(net.one97.paytm.common.entity.CJRLocaleData, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void qLLw0g(MY3jR mY3jR, CJRLocaleData cJRLocaleData, String str, String str2) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.aXYSYCVY()), null, null, new N1vNRFSd(cJRLocaleData, str, str2, mY3jR, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uTIfLNK0(CJRLocaleData cJRLocaleData, String str, String str2, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        ArrayList<LangEntity> data;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object objDUI84 = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            if (cJRLocaleData != null && (data = cJRLocaleData.getData()) != null) {
                kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
                GU39Hcg gU39Hcg = new GU39Hcg(str, data, str2, null);
                w7Cnq5.label = 1;
                objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, gU39Hcg, w7Cnq5);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objDUI84);
        Boxing.boxBoolean(((Boolean) objDUI84).booleanValue());
        return Unit.INSTANCE;
    }

    public final boolean zDWsfFRp(long j10) {
        return System.currentTimeMillis() > j10 + PaytmPhoenixCommonUtil.eszJ2B0a.mTWLV();
    }

    public final Object zPJpxWz(String str, String str2, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(kotlinx.coroutines.Q5YIo.aXYSYCVY(), new LNd998w(str, str2, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }
}
