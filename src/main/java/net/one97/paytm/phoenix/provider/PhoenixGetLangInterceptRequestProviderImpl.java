package net.one97.paytm.phoenix.provider;

import android.content.Context;
import android.webkit.WebResourceResponse;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.channels.H8UuVVi;
import kotlinx.coroutines.channels.JmXmcSi;
import net.one97.paytm.common.entity.CJRLocaleData;
import net.one97.paytm.common.entity.LangEntity;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.locale.storage.LocaleDBQuery;
import net.one97.paytm.phoenix.plugin.BUkEd;
import net.one97.paytm.phoenix.util.QLaNltKD;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J2\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ$\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050 0\u001f2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixGetLangInterceptRequestProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixGetLangInterceptRequestProvider;", "<init>", "()V", "", "Lnet/one97/paytm/common/entity/LangEntity;", "dataFromDB", "", "languageCode", "Lorg/json/JSONObject;", "createWebResponseJSON", "(Ljava/util/List;Ljava/lang/String;)Lorg/json/JSONObject;", "Ljava/io/ByteArrayInputStream;", "stream", "Landroid/webkit/WebResourceResponse;", "createWebResourceResponse", "(Ljava/io/ByteArrayInputStream;)Landroid/webkit/WebResourceResponse;", "serviceId", "", CJRConstants.KEY_KEYS, "Landroid/content/Context;", "context", "getTranslationsForServiceID", "(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "refreshLocalisationDB", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "getLanguagesForServiceID", "(Ljava/lang/String;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "lastUpdatedTimestamp", "Lkotlinx/coroutines/flow/HicDZW;", "", "fetchLanguageTranslations", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;J)Lkotlinx/coroutines/flow/HicDZW;", "Lqe/Lx1jI;", "mPageInfo", "Lqe/Lx1jI;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixGetLangInterceptRequestProviderImpl implements PhoenixGetLangInterceptRequestProvider {
    public static final int $stable = 8;
    private p503qe.Lx1jI mPageInfo = new p503qe.Lx1jI();

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProviderImpl$fetchLanguageTranslations$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/channels/JmXmcSi;", "", "Lnet/one97/paytm/common/entity/LangEntity;", "", "<anonymous>", "(Lkotlinx/coroutines/channels/JmXmcSi;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProviderImpl$fetchLanguageTranslations$1", f = "PhoenixGetLangInterceptRequestProviderImpl.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<JmXmcSi, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $languageCode;
        final /* synthetic */ long $lastUpdatedTimestamp;
        final /* synthetic */ String $serviceId;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PhoenixGetLangInterceptRequestProviderImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, PhoenixGetLangInterceptRequestProviderImpl phoenixGetLangInterceptRequestProviderImpl, Context context, long j10, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$serviceId = str;
            this.$languageCode = str2;
            this.this$0 = phoenixGetLangInterceptRequestProviderImpl;
            this.$context = context;
            this.$lastUpdatedTimestamp = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(JmXmcSi jmXmcSi) {
            H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi.getChannel(), null, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$serviceId, this.$languageCode, this.this$0, this.$context, this.$lastUpdatedTimestamp, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                final QLaNltKD qLaNltKD = new QLaNltKD();
                final PhoenixGetLangInterceptRequestProviderImpl phoenixGetLangInterceptRequestProviderImpl = this.this$0;
                final String str = this.$serviceId;
                final String str2 = this.$languageCode;
                final Context context = this.$context;
                final long j10 = this.$lastUpdatedTimestamp;
                qLaNltKD.ivfTYNl(new QLaNltKD.MY3jR() { // from class: net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProviderImpl.fetchLanguageTranslations.1.1
                    @Override // net.one97.paytm.phoenix.util.QLaNltKD.MY3jR
                    public void onResult(CJRLocaleData localeData) {
                        if (localeData == null || localeData.getData() == null) {
                            H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                            return;
                        }
                        JmXmcSi jmXmcSi2 = jmXmcSi;
                        ArrayList<LangEntity> data = localeData.getData();
                        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                        jmXmcSi2.eLbhX59K(data);
                        if (!localeData.hasNext) {
                            H8UuVVi.MY3jR.eszJ2B0a(jmXmcSi, null, 1, null);
                        } else {
                            phoenixGetLangInterceptRequestProviderImpl.mPageInfo.aXYSYCVY();
                            qLaNltKD.ivfTYNl(this, str, str2, phoenixGetLangInterceptRequestProviderImpl.mPageInfo, context, j10);
                        }
                    }
                }, this.$serviceId, this.$languageCode, this.this$0.mPageInfo, this.$context, (32 & 32) != 0 ? 0L : 0L);
                Function0 function0 = new Function0() { // from class: net.one97.paytm.phoenix.provider.SFMiYa
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PhoenixGetLangInterceptRequestProviderImpl.AnonymousClass1.invokeSuspend$lambda$0(jmXmcSi);
                    }
                };
                this.label = 1;
                if (kotlinx.coroutines.channels.O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProviderImpl$getTranslationsForServiceID$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProviderImpl", f = "PhoenixGetLangInterceptRequestProviderImpl.kt", i = {0, 0, 0, 0, 0}, l = {41}, m = "getTranslationsForServiceID", n = {"this", "serviceId", CJRConstants.KEY_KEYS, "it", "languageCode"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class C27171 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C27171(Continuation<? super C27171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhoenixGetLangInterceptRequestProviderImpl.this.getTranslationsForServiceID(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProviderImpl$refreshLocalisationDB$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProviderImpl$refreshLocalisationDB$1", f = "PhoenixGetLangInterceptRequestProviderImpl.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27181 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $languageCode;
        final /* synthetic */ String $serviceId;
        int label;
        final /* synthetic */ PhoenixGetLangInterceptRequestProviderImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27181(String str, String str2, PhoenixGetLangInterceptRequestProviderImpl phoenixGetLangInterceptRequestProviderImpl, Context context, Continuation<? super C27181> continuation) {
            super(2, continuation);
            this.$languageCode = str;
            this.$serviceId = str2;
            this.this$0 = phoenixGetLangInterceptRequestProviderImpl;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C27181(this.$languageCode, this.$serviceId, this.this$0, this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                QLaNltKD qLaNltKD = new QLaNltKD();
                Long lastTimestampForLanguageAndServiceId = LocaleDBQuery.getDB().getLastTimestampForLanguageAndServiceId(this.$languageCode, this.$serviceId);
                Intrinsics.checkNotNull(lastTimestampForLanguageAndServiceId);
                if (qLaNltKD.zDWsfFRp(lastTimestampForLanguageAndServiceId.longValue())) {
                    kotlinx.coroutines.flow.HicDZW hicDZWFetchLanguageTranslations = this.this$0.fetchLanguageTranslations(this.$serviceId, this.$languageCode, this.$context, lastTimestampForLanguageAndServiceId.longValue());
                    kotlinx.coroutines.flow.JQAVH jqavh = new kotlinx.coroutines.flow.JQAVH() { // from class: net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProviderImpl.refreshLocalisationDB.1.1
                        @Override // kotlinx.coroutines.flow.JQAVH
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((List<LangEntity>) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(List<LangEntity> list, Continuation<? super Unit> continuation) {
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (hicDZWFetchLanguageTranslations.collect(jqavh, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27181) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final WebResourceResponse createWebResourceResponse(ByteArrayInputStream stream) {
        return new WebResourceResponse("application/json", Charsets.UTF_8.name(), 200, "success", BUkEd.eszJ2B0a.eszJ2B0a(), stream);
    }

    private final JSONObject createWebResponseJSON(List<? extends LangEntity> dataFromDB, String languageCode) throws JSONException {
        QLaNltKD qLaNltKD = new QLaNltKD();
        if (dataFromDB.isEmpty()) {
            return QLaNltKD.rjljd6i(qLaNltKD, false, null, 2, null);
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        for (LangEntity langEntity : dataFromDB) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("key", langEntity.getKey());
            jSONObject2.put("message", langEntity.getValue());
            jSONArray.put(jSONObject2);
        }
        jSONObject.put(languageCode + "-IN", jSONArray);
        return qLaNltKD.oZ7qYn(true, jSONObject);
    }

    public static /* synthetic */ kotlinx.coroutines.flow.HicDZW fetchLanguageTranslations$default(PhoenixGetLangInterceptRequestProviderImpl phoenixGetLangInterceptRequestProviderImpl, String str, String str2, Context context, long j10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            j10 = 0;
        }
        return phoenixGetLangInterceptRequestProviderImpl.fetchLanguageTranslations(str, str2, context, j10);
    }

    public final kotlinx.coroutines.flow.HicDZW fetchLanguageTranslations(String serviceId, String languageCode, Context context, long lastUpdatedTimestamp) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        Intrinsics.checkNotNullParameter(context, "context");
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new AnonymousClass1(serviceId, languageCode, this, context, lastUpdatedTimestamp, null));
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProvider
    public Object getLanguagesForServiceID(String str, Context context, Continuation<? super WebResourceResponse> continuation) {
        if (context == null) {
            return null;
        }
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new PhoenixGetLangInterceptRequestProviderImpl$getLanguagesForServiceID$2$1(str, context, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : (WebResourceResponse) objDUI84;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProvider
    public Object getTranslationsForServiceID(String str, String[] strArr, Context context, Continuation<? super WebResourceResponse> continuation) {
        C27171 c27171;
        String strEszJ2B0a;
        List<LangEntity> dataListForServiceId;
        PhoenixGetLangInterceptRequestProviderImpl phoenixGetLangInterceptRequestProviderImpl;
        Context context2;
        String str2;
        String str3;
        PhoenixGetLangInterceptRequestProviderImpl phoenixGetLangInterceptRequestProviderImpl2;
        if (continuation instanceof C27171) {
            c27171 = (C27171) continuation;
            int i10 = c27171.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c27171.label = i10 - Integer.MIN_VALUE;
            } else {
                c27171 = new C27171(continuation);
            }
        } else {
            c27171 = new C27171(continuation);
        }
        C27171 c27172 = c27171;
        Object obj = c27172.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c27172.label;
        WebResourceResponse webResourceResponseCreateWebResourceResponse = null;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                if (context == null) {
                    return null;
                }
                strEszJ2B0a = p503qe.Bv3FS.eszJ2B0a(context.getApplicationContext());
                this.mPageInfo = new p503qe.Lx1jI();
                dataListForServiceId = LocaleDBQuery.getDB().getDataListForServiceId(strEszJ2B0a, str, strArr);
                if (dataListForServiceId.isEmpty()) {
                    Intrinsics.checkNotNull(strEszJ2B0a);
                    kotlinx.coroutines.flow.HicDZW hicDZWFetchLanguageTranslations$default = fetchLanguageTranslations$default(this, str, strEszJ2B0a, context, 0L, 8, null);
                    kotlinx.coroutines.flow.JQAVH jqavh = new kotlinx.coroutines.flow.JQAVH() { // from class: net.one97.paytm.phoenix.provider.PhoenixGetLangInterceptRequestProviderImpl$getTranslationsForServiceID$2$1
                        @Override // kotlinx.coroutines.flow.JQAVH
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation2) {
                            return emit((List<LangEntity>) obj2, (Continuation<? super Unit>) continuation2);
                        }

                        public final Object emit(List<LangEntity> list, Continuation<? super Unit> continuation2) {
                            return Unit.INSTANCE;
                        }
                    };
                    c27172.L$0 = this;
                    c27172.L$1 = str;
                    c27172.L$2 = strArr;
                    c27172.L$3 = context;
                    c27172.L$4 = strEszJ2B0a;
                    c27172.label = 1;
                    if (hicDZWFetchLanguageTranslations$default.collect(jqavh, c27172) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str2 = str;
                    str3 = strEszJ2B0a;
                    phoenixGetLangInterceptRequestProviderImpl2 = this;
                    context2 = context;
                } else {
                    phoenixGetLangInterceptRequestProviderImpl = this;
                    context2 = context;
                }
                Intrinsics.checkNotNull(dataListForServiceId);
                Intrinsics.checkNotNull(strEszJ2B0a);
                String string = phoenixGetLangInterceptRequestProviderImpl.createWebResponseJSON(dataListForServiceId, strEszJ2B0a).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                byte[] bytes = string.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                webResourceResponseCreateWebResourceResponse = phoenixGetLangInterceptRequestProviderImpl.createWebResourceResponse(new ByteArrayInputStream(bytes));
                return webResourceResponseCreateWebResourceResponse;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c27172.L$4;
            Context context3 = (Context) c27172.L$3;
            String[] strArr2 = (String[]) c27172.L$2;
            str2 = (String) c27172.L$1;
            phoenixGetLangInterceptRequestProviderImpl2 = (PhoenixGetLangInterceptRequestProviderImpl) c27172.L$0;
            ResultKt.throwOnFailure(obj);
            context2 = context3;
            strArr = strArr2;
            webResourceResponseCreateWebResourceResponse = phoenixGetLangInterceptRequestProviderImpl.createWebResourceResponse(new ByteArrayInputStream(bytes));
        } catch (Throwable th2) {
            try {
                Ac.HicDZW.zDWsfFRp(th2);
            } finally {
                phoenixGetLangInterceptRequestProviderImpl.refreshLocalisationDB(context2, strEszJ2B0a, str);
            }
        }
        dataListForServiceId = LocaleDBQuery.getDB().getDataListForServiceId(str3, str2, strArr);
        String str4 = str2;
        strEszJ2B0a = str3;
        str = str4;
        phoenixGetLangInterceptRequestProviderImpl = phoenixGetLangInterceptRequestProviderImpl2;
        Intrinsics.checkNotNull(dataListForServiceId);
        Intrinsics.checkNotNull(strEszJ2B0a);
        String string2 = phoenixGetLangInterceptRequestProviderImpl.createWebResponseJSON(dataListForServiceId, strEszJ2B0a).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        byte[] bytes2 = string2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        return webResourceResponseCreateWebResourceResponse;
    }

    public final void refreshLocalisationDB(Context context, String languageCode, String serviceId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new C27181(languageCode, serviceId, this, context, null), 3, null);
    }
}
