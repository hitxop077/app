package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.IDClkQ0;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J-\u0010\u0010\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0015\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixEventPubSubProviderImpl;", "Lnet/one97/paytm/phoenix/provider/EventPubSubProvider;", "<init>", "()V", "Lnet/one97/paytm/phoenix/api/H5Event;", GAUtil.EVENT, "Landroid/app/Activity;", "activity", "", "subscribeH5ForEvents", "(Lnet/one97/paytm/phoenix/api/H5Event;Landroid/app/Activity;)V", "removeSubscription", "", "aid", "landingUrl", "loadedUrl", "publishLandingPageLoadedEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "failingUrl", "", "errorCode", "publishErrorScreenShownEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Lkotlinx/coroutines/IDClkQ0;", "job", "Lkotlinx/coroutines/IDClkQ0;", "getJob", "()Lkotlinx/coroutines/IDClkQ0;", "setJob", "(Lkotlinx/coroutines/IDClkQ0;)V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixEventPubSubProviderImpl implements EventPubSubProvider {
    public static final int $stable = 8;
    private IDClkQ0 job;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit subscribeH5ForEvents$lambda$4$lambda$2(PhoenixEventPubSubProviderImpl phoenixEventPubSubProviderImpl, List list, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        com.paytm.eventflux.sdk.HicDZW hicDZWFromValue = EventType.INSTANCE.fromValue(Integer.parseInt(it2));
        if (hicDZWFromValue != null) {
            list.add(hicDZWFromValue);
        }
        return Unit.INSTANCE;
    }

    public final IDClkQ0 getJob() {
        return this.job;
    }

    @Override // net.one97.paytm.phoenix.provider.EventPubSubProvider
    public void publishErrorScreenShownEvent(String aid, String landingUrl, String failingUrl, Integer errorCode) {
        Mi.MY3jR.njNibPNp.aXYSYCVY(aid, landingUrl, failingUrl, errorCode);
    }

    @Override // net.one97.paytm.phoenix.provider.EventPubSubProvider
    public void publishLandingPageLoadedEvent(String aid, String landingUrl, String loadedUrl) {
        Mi.MY3jR.njNibPNp.eLbhX59K(aid, landingUrl, loadedUrl);
    }

    @Override // net.one97.paytm.phoenix.provider.EventPubSubProvider
    public void removeSubscription() {
        IDClkQ0 iDClkQ0 = this.job;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        Mi.N1vNRFSd.njNibPNp.eLbhX59K("");
    }

    public final void setJob(IDClkQ0 iDClkQ0) {
        this.job = iDClkQ0;
    }

    @Override // net.one97.paytm.phoenix.provider.EventPubSubProvider
    public void subscribeH5ForEvents(H5Event event, Activity activity) {
        Object objM429constructorimpl;
        Object obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(activity, "activity");
        IDClkQ0 iDClkQ0 = this.job;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        JSONObject params = event.getParams();
        JSONArray jSONArrayOptJSONArray = params != null ? params.optJSONArray("eventType") : null;
        String strOptString = params != null ? params.optString("subscriberName") : null;
        final ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.INSTANCE;
            if (jSONArrayOptJSONArray != null) {
                Si.MY3jR.ivfTYNl(jSONArrayOptJSONArray, new Function1() { // from class: net.one97.paytm.phoenix.provider.JQAVH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return PhoenixEventPubSubProviderImpl.subscribeH5ForEvents$lambda$4$lambda$2(this.njNibPNp, arrayList, (String) obj2);
                    }
                });
                obj = Unit.INSTANCE;
            } else {
                obj = new Function0() { // from class: net.one97.paytm.phoenix.provider.Lx1jI
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
            }
            objM429constructorimpl = Result.m429constructorimpl(obj);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
            Ac.HicDZW.zDWsfFRp(thM432exceptionOrNullimpl);
        }
        if (strOptString != null) {
            Mi.N1vNRFSd.njNibPNp.eLbhX59K(strOptString);
        }
        this.job = Mi.N1vNRFSd.njNibPNp.zDWsfFRp(arrayList, activity);
    }
}
