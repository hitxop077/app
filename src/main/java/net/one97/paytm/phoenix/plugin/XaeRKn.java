package net.one97.paytm.phoenix.plugin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.provider.PhoenixTtsProvider;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XaeRKn extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR njNibPNp = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ H5Event $event;
        final /* synthetic */ String $lang;
        final /* synthetic */ net.one97.paytm.phoenix.service.MY3jR $ttsService;
        int label;
        final /* synthetic */ XaeRKn this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(net.one97.paytm.phoenix.service.MY3jR mY3jR, String str, XaeRKn xaeRKn, H5Event h5Event, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$ttsService = mY3jR;
            this.$lang = str;
            this.this$0 = xaeRKn;
            this.$event = h5Event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$ttsService, this.$lang, this.this$0, this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objIvfTYNl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.phoenix.service.MY3jR mY3jR = this.$ttsService;
                String str = this.$lang;
                this.label = 1;
                objIvfTYNl = mY3jR.ivfTYNl(str, this);
                if (objIvfTYNl == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objIvfTYNl = ((Result) obj).getValue();
            }
            XaeRKn xaeRKn = this.this$0;
            H5Event h5Event = this.$event;
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objIvfTYNl);
            if (thM432exceptionOrNullimpl == null) {
                List list = (List) objIvfTYNl;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new JSONObject((Map) it2.next()));
                }
                xaeRKn.addDataInResult("success", Boxing.boxBoolean(true));
                xaeRKn.addDataInResult("voices", new JSONArray((Collection) arrayList));
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(xaeRKn, h5Event, null, false, 6, null);
            } else {
                Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
                String message = thM432exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "Failed to get voices";
                }
                xaeRKn.sendErrorWithAdditionalMessage(h5Event, aAnYcst, message);
                PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
                if (phoenixAnalyticsEventProvider != null) {
                    phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(thM432exceptionOrNullimpl);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ H5Event $event;
        final /* synthetic */ String $text;
        final /* synthetic */ net.one97.paytm.phoenix.service.MY3jR $ttsService;
        final /* synthetic */ String $voiceName;
        int label;
        final /* synthetic */ XaeRKn this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(net.one97.paytm.phoenix.service.MY3jR mY3jR, String str, String str2, XaeRKn xaeRKn, H5Event h5Event, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$ttsService = mY3jR;
            this.$text = str;
            this.$voiceName = str2;
            this.this$0 = xaeRKn;
            this.$event = h5Event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$ttsService, this.$text, this.$voiceName, this.this$0, this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objDUI84;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.phoenix.service.MY3jR mY3jR = this.$ttsService;
                String str = this.$text;
                String str2 = this.$voiceName;
                this.label = 1;
                objDUI84 = mY3jR.dUI84(str, str2, this);
                if (objDUI84 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objDUI84 = ((Result) obj).getValue();
            }
            XaeRKn xaeRKn = this.this$0;
            H5Event h5Event = this.$event;
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objDUI84);
            if (thM432exceptionOrNullimpl == null) {
                xaeRKn.addDataInResult("success", Boxing.boxBoolean(true));
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(xaeRKn, h5Event, null, false, 6, null);
            } else {
                Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
                String message = thM432exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "Error in speaking";
                }
                xaeRKn.sendErrorWithAdditionalMessage(h5Event, aAnYcst, message);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ H5Event $event;
        final /* synthetic */ net.one97.paytm.phoenix.service.MY3jR $ttsService;
        int label;
        final /* synthetic */ XaeRKn this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(net.one97.paytm.phoenix.service.MY3jR mY3jR, XaeRKn xaeRKn, H5Event h5Event, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$ttsService = mY3jR;
            this.this$0 = xaeRKn;
            this.$event = h5Event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new N1vNRFSd(this.$ttsService, this.this$0, this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objOZ7qYn;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.phoenix.service.MY3jR mY3jR = this.$ttsService;
                this.label = 1;
                objOZ7qYn = mY3jR.oZ7qYn(this);
                if (objOZ7qYn == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objOZ7qYn = ((Result) obj).getValue();
            }
            XaeRKn xaeRKn = this.this$0;
            H5Event h5Event = this.$event;
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objOZ7qYn);
            if (thM432exceptionOrNullimpl == null) {
                xaeRKn.addDataInResult("success", Boxing.boxBoolean(true));
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(xaeRKn, h5Event, null, false, 6, null);
            } else {
                Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
                String message = thM432exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "Error in stopping";
                }
                xaeRKn.sendErrorWithAdditionalMessage(h5Event, aAnYcst, message);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ H5Event $event;
        final /* synthetic */ String $locale;
        final /* synthetic */ net.one97.paytm.phoenix.service.MY3jR $ttsService;
        int label;
        final /* synthetic */ XaeRKn this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(net.one97.paytm.phoenix.service.MY3jR mY3jR, String str, XaeRKn xaeRKn, H5Event h5Event, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$ttsService = mY3jR;
            this.$locale = str;
            this.this$0 = xaeRKn;
            this.$event = h5Event;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$ttsService, this.$locale, this.this$0, this.$event, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object objZDWsfFRp;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                net.one97.paytm.phoenix.service.MY3jR mY3jR = this.$ttsService;
                String str = this.$locale;
                this.label = 1;
                objZDWsfFRp = mY3jR.zDWsfFRp(str, this);
                if (objZDWsfFRp == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objZDWsfFRp = ((Result) obj).getValue();
            }
            XaeRKn xaeRKn = this.this$0;
            H5Event h5Event = this.$event;
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objZDWsfFRp);
            if (thM432exceptionOrNullimpl == null) {
                xaeRKn.addDataInResult("success", Boxing.boxBoolean(true));
                xaeRKn.addDataInResult("languages", new JSONArray((Collection) objZDWsfFRp));
                net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(xaeRKn, h5Event, null, false, 6, null);
            } else {
                Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
                String message = thM432exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "Failed to get locales";
                }
                xaeRKn.sendErrorWithAdditionalMessage(h5Event, aAnYcst, message);
                PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
                if (phoenixAnalyticsEventProvider != null) {
                    phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(thM432exceptionOrNullimpl);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public XaeRKn() {
        super("textToSpeech");
    }

    /* JADX WARN: Code duplicated, block: B:118:0x018a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0087 A[FALL_THROUGH] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY;
        H5Event h5Event;
        H5Event h5Event2;
        Pi.MY3jR archServiceProviderImpl;
        String country;
        Locale localeIvfTYNl;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        JSONObject jSONObjectOptJSONObject2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        Pi.MY3jR archServiceProviderImpl2 = getArchServiceProviderImpl();
        if (archServiceProviderImpl2 == null || (ujGBKKwAXYSYCVY = archServiceProviderImpl2.osx7Pl0E()) == null) {
            ujGBKKwAXYSYCVY = kotlinx.coroutines.Q5YIo.aXYSYCVY();
        }
        kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = kotlinx.coroutines.YcaGN.eszJ2B0a(ujGBKKwAXYSYCVY);
        try {
            Xi.LNd998w lNd998w = Xi.LNd998w.eszJ2B0a;
            String name = PhoenixTtsProvider.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            Object objAXYSYCVY = lNd998w.aXYSYCVY(name);
            String strOptString2 = null;
            PhoenixTtsProvider phoenixTtsProvider = objAXYSYCVY instanceof PhoenixTtsProvider ? (PhoenixTtsProvider) objAXYSYCVY : null;
            net.one97.paytm.phoenix.service.MY3jR ttsService = phoenixTtsProvider != null ? phoenixTtsProvider.getTtsService() : null;
            if (ttsService == null) {
                sendErrorWithAdditionalMessage(event, Fi.AAnYcst.NOT_FOUND, "PhoenixTtsProvider not registered or available.");
                return false;
            }
            JSONObject params = event.getParams();
            String strOptString3 = params != null ? params.optString("function") : null;
            try {
                if (strOptString3 == null || StringsKt.isBlank(strOptString3)) {
                    sendErrorWithAdditionalMessage(event, Fi.AAnYcst.INVALID_PARAM, "Missing function Parameter");
                    return false;
                }
                JSONObject params2 = event.getParams();
                String strOptString4 = params2 != null ? params2.optString("function") : null;
                if (strOptString4 != null) {
                    try {
                        switch (strOptString4.hashCode()) {
                            case -583669501:
                                H5Event h5Event3 = event;
                                if (strOptString4.equals("getSupportedLanguages")) {
                                    JSONObject params3 = h5Event3.getParams();
                                    if (params3 == null || (jSONObjectOptJSONObject = params3.optJSONObject("payload")) == null || (strOptString = jSONObjectOptJSONObject.optString("locale")) == null) {
                                        archServiceProviderImpl = getArchServiceProviderImpl();
                                        if (archServiceProviderImpl != null || (localeIvfTYNl = archServiceProviderImpl.ivfTYNl()) == null) {
                                            country = null;
                                        } else {
                                            country = localeIvfTYNl.getCountry();
                                        }
                                    } else {
                                        if (StringsKt.isBlank(strOptString)) {
                                            strOptString = null;
                                        }
                                        if (strOptString == null) {
                                            archServiceProviderImpl = getArchServiceProviderImpl();
                                            if (archServiceProviderImpl != null) {
                                                country = null;
                                            } else {
                                                country = null;
                                            }
                                        } else {
                                            country = strOptString;
                                        }
                                    }
                                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new RFQ3AA8(ttsService, country, this, h5Event3, null), 3, null);
                                    return true;
                                }
                                h5Event2 = h5Event3;
                                break;
                            case 3540994:
                                H5Event h5Event4 = event;
                                if (strOptString4.equals("stop")) {
                                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new N1vNRFSd(ttsService, this, h5Event4, null), 3, null);
                                    return true;
                                }
                                h5Event2 = h5Event4;
                                break;
                            case 109641682:
                                H5Event h5Event5 = event;
                                if (strOptString4.equals("speak")) {
                                    JSONObject params4 = h5Event5.getParams();
                                    JSONObject jSONObjectOptJSONObject3 = params4 != null ? params4.optJSONObject("payload") : null;
                                    String strOptString5 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("voice") : null;
                                    strOptString2 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("text") : null;
                                    if (strOptString5 != null && strOptString5.length() != 0 && strOptString2 != null && strOptString2.length() != 0) {
                                        try {
                                            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new LNd998w(ttsService, strOptString2, strOptString5, this, h5Event5, null), 3, null);
                                            return true;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            h5Event = h5Event5;
                                            net.one97.paytm.phoenix.util.YcaGN.eszJ2B0a.aXYSYCVY("PaytmTextToSpeechPlugin", "Error handling TTS event: " + th.getMessage());
                                            Fi.AAnYcst aAnYcst = Fi.AAnYcst.UNKNOWN_ERROR;
                                            String message = th.getMessage();
                                            if (message == null) {
                                                message = "An unexpected error occurred.";
                                            }
                                            sendErrorWithAdditionalMessage(h5Event, aAnYcst, message);
                                            return false;
                                        }
                                    }
                                    sendErrorWithAdditionalMessage(h5Event5, Fi.AAnYcst.INVALID_PARAM, "Missing voice or text for speak");
                                    return false;
                                }
                                h5Event2 = h5Event5;
                                break;
                            case 885024887:
                                if (strOptString4.equals("getVoices")) {
                                    JSONObject params5 = event.getParams();
                                    if (params5 != null && (jSONObjectOptJSONObject2 = params5.optJSONObject("payload")) != null) {
                                        strOptString2 = jSONObjectOptJSONObject2.optString("language");
                                    }
                                    if (strOptString2 == null || strOptString2.length() == 0) {
                                        sendErrorWithAdditionalMessage(event, Fi.AAnYcst.INVALID_PARAM, "Missing language for voices");
                                        return false;
                                    }
                                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKDEszJ2B0a, null, null, new AAnYcst(ttsService, strOptString2, this, event, null), 3, null);
                                    return true;
                                }
                                break;
                            default:
                                h5Event2 = event;
                                break;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        h5Event = "payload";
                    }
                } else {
                    h5Event2 = event;
                }
                sendErrorWithAdditionalMessage(h5Event2, Fi.AAnYcst.NOT_FOUND, "Invalid function parameter");
                return false;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            h5Event = event;
        }
    }
}
