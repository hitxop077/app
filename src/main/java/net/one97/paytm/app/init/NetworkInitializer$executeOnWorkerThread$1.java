package net.one97.paytm.app.init;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.utils.NetworkModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.Xad7syi;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class NetworkInitializer$executeOnWorkerThread$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ NetworkInitializer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkInitializer$executeOnWorkerThread$1(NetworkInitializer networkInitializer, Continuation<? super NetworkInitializer$executeOnWorkerThread$1> continuation) {
        super(2, continuation);
        this.this$0 = networkInitializer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkInitializer$executeOnWorkerThread$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Ai.MY3jR mY3jR = Ai.MY3jR.APPLICATION_ON_CREATE;
        GTMLoader gTMLoaderPGHyP = GTMLoader.pGHyP();
        NetworkModule.setApiPriority(gTMLoaderPGHyP.kHUok5hr("api_priority_urls", "{ \"immediate\": [], \"high\": [\"https://storefront.paytm.com/v2/h/paytm-homepage\", https://storefront.paytm.com/preconnect ], \"low\": [ \"https://accounts-analyticsapp.paytm.com/appdebuganalytics/triggers/save\" ], \"normal\": [] }"));
        gTMLoaderPGHyP.kHUok5hr("api_priority_urls", "{ \"immediate\": [], \"high\": [\"https://storefront.paytm.com/v2/h/paytm-homepage\", https://storefront.paytm.com/preconnect ], \"low\": [ \"https://accounts-analyticsapp.paytm.com/appdebuganalytics/triggers/save\" ], \"normal\": [] }");
        try {
            Object objFromJson = new Gson().fromJson(gTMLoaderPGHyP.kHUok5hr("serverLatencyApis", SFMiYa.SMS_CONSENT_LIST_V2), new TypeToken<List<? extends String>>() { // from class: net.one97.paytm.app.init.NetworkInitializer$executeOnWorkerThread$1$serverLatencyApisList$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            NetworkModule.setServerLatencyApis((List) objFromJson);
        } catch (Exception e10) {
            String unused = this.this$0.eLbhX59K;
            e10.getMessage();
        }
        String strKHUok5hr = gTMLoaderPGHyP.kHUok5hr("intexcl_dmns", "sig.paytm.com,hawkeye-api.paytm.com,storefront.paytm.com");
        try {
            Intrinsics.checkNotNull(strKHUok5hr);
            List listSplit$default = StringsKt.split$default((CharSequence) strKHUok5hr, new String[]{","}, false, 0, 6, (Object) null);
            NetworkModule.setIntegrityExcludingDomains(listSplit$default);
            Objects.toString(listSplit$default);
        } catch (Exception e11) {
            String unused2 = this.this$0.eLbhX59K;
            e11.getMessage();
        }
        String strKHUok5hr2 = gTMLoaderPGHyP.kHUok5hr("smvHttpWhitelistedDomains", "airtel.in,jio.com,ipification.com");
        if (strKHUok5hr2 != null && !StringsKt.isBlank(strKHUok5hr2)) {
            List listSplit$default2 = StringsKt.split$default((CharSequence) strKHUok5hr2, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
            Iterator it2 = listSplit$default2.iterator();
            while (it2.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((String) obj2).length() > 0) {
                    arrayList2.add(obj2);
                }
            }
            if (!arrayList2.isEmpty()) {
                NetworkModule.setHttpWhitelistedDomains(arrayList2);
                arrayList2.toString();
            }
        }
        NetworkModule.setBrotliEnabledApis(gTMLoaderPGHyP.kHUok5hr("brotliEnabledApis", SFMiYa.SMS_CONSENT_LIST_V2));
        gTMLoaderPGHyP.kHUok5hr("brotliEnabledApis", SFMiYa.SMS_CONSENT_LIST_V2);
        Xad7syi.eszJ2B0a.rjljd6i(this.this$0.eszJ2B0a);
        net.one97.paytm.utils.RFQ3AA8.eszJ2B0a(this.this$0.eszJ2B0a);
        if (this.this$0.eszJ2B0a.getIsBackgroundLaunch()) {
            net.one97.paytm.smssdk.common.receiver.MY3jR.eszJ2B0a.qLLw0g(this.this$0.eszJ2B0a);
        }
        Ai.AAnYcst.aXYSYCVY(this.this$0.eszJ2B0a, "gpu_class", "{\"high\":[\".*Adreno.*[6-8][0-9][0-9].*\",\".*Adreno.*5[3-9][0-9].*\",\".*Mali-G7[0-9].*\",\".*Mali-G8[0-9].*\",\".*Mali-G9[0-9].*\",\".*Mali-T8[8-9][0-9].*\",\".*Immortalis.*\",\".*PowerVR.*GT[7-9].*\",\".*PowerVR.*XT.*\",\".*Xclipse\\\\s?5[3-9][0-9].*\",\".*Xclipse\\\\s?9[2-4][0-9].*\",\".*Xclipse.*\"],\"average\":[\".*Adreno.*[4-5][0-5][0-9].*\",\".*Mali-G[3-6][0-9].*\",\".*Mali-T7[6-8][0-9].*\",\".*Mali-T830.*\",\".*PowerVR.*GE.*\",\".*PowerVR.*GM.*\",\".*PowerVR.*BXM-8-256.*\"],\"low\":[\".*Adreno.*[3-4][0-2][0-9].*\",\".*Mali-[4-5][0-9][0-9].*\",\".*Mali-T6[0-5][0-9].*\",\".*PowerVR.*SGX.*\",\".*VideoCore.*\"]}");
        p763z6.MY3jR.Companion.zDWsfFRp(this.this$0.eszJ2B0a, Ai.AAnYcst.aXYSYCVY(this.this$0.eszJ2B0a, "gpu_class", "{\"high\":[\".*Adreno.*[6-8][0-9][0-9].*\",\".*Adreno.*5[3-9][0-9].*\",\".*Mali-G7[0-9].*\",\".*Mali-G8[0-9].*\",\".*Mali-G9[0-9].*\",\".*Mali-T8[8-9][0-9].*\",\".*Immortalis.*\",\".*PowerVR.*GT[7-9].*\",\".*PowerVR.*XT.*\",\".*Xclipse\\\\s?5[3-9][0-9].*\",\".*Xclipse\\\\s?9[2-4][0-9].*\",\".*Xclipse.*\"],\"average\":[\".*Adreno.*[4-5][0-5][0-9].*\",\".*Mali-G[3-6][0-9].*\",\".*Mali-T7[6-8][0-9].*\",\".*Mali-T830.*\",\".*PowerVR.*GE.*\",\".*PowerVR.*GM.*\",\".*PowerVR.*BXM-8-256.*\"],\"low\":[\".*Adreno.*[3-4][0-2][0-9].*\",\".*Mali-[4-5][0-9][0-9].*\",\".*Mali-T6[0-5][0-9].*\",\".*PowerVR.*SGX.*\",\".*VideoCore.*\"]}"));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((NetworkInitializer$executeOnWorkerThread$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
