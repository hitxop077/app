package net.one97.paytm.phoenix.core.web;

import android.webkit.JavascriptInterface;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.manager.EventPubSubManager;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Lnet/one97/paytm/phoenix/core/web/PhoenixJavascriptInterface;", "", "LPi/MY3jR;", "phoenixArchServiceProviderImpl", "<init>", "(LPi/MY3jR;)V", "", "messageAsJson", "", "postMessage", "(Ljava/lang/String;)V", "base64PDf", "LNi/MY3jR;", "activityRequestResultHandler", "eszJ2B0a", "(Ljava/lang/String;LNi/MY3jR;)V", "LPi/MY3jR;", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixJavascriptInterface {
    public static final int aXYSYCVY = Pi.MY3jR.zPJpxWz;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final Pi.MY3jR phoenixArchServiceProviderImpl;

    public PhoenixJavascriptInterface(Pi.MY3jR phoenixArchServiceProviderImpl) {
        Intrinsics.checkNotNullParameter(phoenixArchServiceProviderImpl, "phoenixArchServiceProviderImpl");
        this.phoenixArchServiceProviderImpl = phoenixArchServiceProviderImpl;
    }

    public final void eszJ2B0a(String base64PDf, Ni.MY3jR activityRequestResultHandler) {
        List listSplit$default = StringsKt.split$default((CharSequence) base64PDf, new String[]{","}, false, 0, 6, (Object) null);
        PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
        phoenixCommonUtils.r5PETn((String) listSplit$default.get(1));
        phoenixCommonUtils.rE2D9ww(phoenixCommonUtils.myMyVU((String) listSplit$default.get(0)));
        new Si.VVpVRy(this.phoenixArchServiceProviderImpl.q1ORKN(), null, 2, null).eszJ2B0a(activityRequestResultHandler);
    }

    @JavascriptInterface
    public final void postMessage(String messageAsJson) {
        Intrinsics.checkNotNullParameter(messageAsJson, "messageAsJson");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (StringsKt.startsWith$default(messageAsJson, "phoenix_blob", false, 2, (Object) null)) {
            eszJ2B0a(StringsKt.replace$default(messageAsJson, "phoenix_blob", "", false, 4, (Object) null), this.phoenixArchServiceProviderImpl.eszJ2B0a());
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(messageAsJson);
            H5Event h5Event = new H5Event(jSONObject.optString("bridgeName"), jSONObject.optString("msgType"), jSONObject.optJSONObject("params"), jSONObject.optString("callbackId"), jSONObject.optBoolean("keepCallback"));
            h5Event.setBridgeStartTime(jCurrentTimeMillis);
            if (jSONObject.has("metaData")) {
                h5Event.setRequestMetaData(jSONObject.optJSONObject("metaData"));
            }
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            String simpleName = PhoenixJavascriptInterface.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            ycaGN.ivfTYNl(simpleName, "event: " + h5Event);
            String simpleName2 = PhoenixJavascriptInterface.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
            ycaGN.ivfTYNl(simpleName2, "event params: " + h5Event.getParams());
            FragmentActivity containerActivity = this.phoenixArchServiceProviderImpl.q1ORKN().getContainerActivity();
            if (containerActivity != null) {
                h5Event.setActivity(containerActivity);
            }
            if (Si.MY3jR.zPJpxWz(this.phoenixArchServiceProviderImpl.dUI84().q1ORKN().aNB31q())) {
                h5Event.setFragment(this.phoenixArchServiceProviderImpl.q1ORKN().jZtQfzH());
            }
            String bridgeName = h5Event.getBridgeName();
            if (bridgeName != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("funcName", bridgeName);
                if (h5Event.getParams() == null) {
                    h5Event.setParams(jSONObject2);
                } else {
                    JSONObject params = h5Event.getParams();
                    if (params != null) {
                        params.accumulate("default", jSONObject2);
                    }
                }
                Fi.RFQ3AA8 rfq3aa8AXYSYCVY = this.phoenixArchServiceProviderImpl.aXYSYCVY();
                boolean zEszJ2B0a = this.phoenixArchServiceProviderImpl.qLLw0g().eszJ2B0a().eszJ2B0a(bridgeName);
                if (Intrinsics.areEqual(h5Event.getMsgType(), p497q7.SFMiYa.CST_CTA_CALL_ACTION) && zEszJ2B0a) {
                    h5Event.startTrace();
                    this.phoenixArchServiceProviderImpl.qLLw0g().eszJ2B0a().eLbhX59K(h5Event, this.phoenixArchServiceProviderImpl);
                    return;
                }
                if (!Intrinsics.areEqual(h5Event.getMsgType(), p497q7.SFMiYa.AUTOMATIC_SUBSCRIBE) && !Intrinsics.areEqual(h5Event.getMsgType(), "unsubscribe")) {
                    ycaGN.aXYSYCVY("PhoenixJavascriptInterface", "no plugin can handle this action");
                    rfq3aa8AXYSYCVY.dUI84(h5Event, 1, "not implemented!");
                    return;
                }
                h5Event.startTrace();
                EventPubSubManager eventPubSubManagerRjljd6i = this.phoenixArchServiceProviderImpl.rjljd6i();
                if (eventPubSubManagerRjljd6i != null) {
                    eventPubSubManagerRjljd6i.jdF33N(h5Event, this.phoenixArchServiceProviderImpl);
                }
            }
        } catch (Throwable th2) {
            YcaGN.eszJ2B0a.eLbhX59K("PhoenixJavascriptInterface", "Syntax error", th2);
            PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
            if (phoenixAnalyticsEventProvider != null) {
                phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
