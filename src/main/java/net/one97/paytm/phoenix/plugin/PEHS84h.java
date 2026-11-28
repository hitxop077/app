package net.one97.paytm.phoenix.plugin;

import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PEHS84h extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR njNibPNp = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public PEHS84h() {
        super("invokeIntegritySDK");
    }

    public static final void n84TFkA9(Function2 function2, Object obj, Object obj2) {
        function2.invoke(obj, obj2);
    }

    public static final Unit oyaOvpOs(JSONObject jSONObject, String monitor, Boolean result) throws JSONException {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(result, "result");
        jSONObject.put(monitor, result.booleanValue());
        return Unit.INSTANCE;
    }

    public static final Unit rtsRj(Set set, PEHS84h pEHS84h, H5Event h5Event, Map results) throws JSONException {
        Intrinsics.checkNotNullParameter(results, "results");
        if (results.isEmpty() && !set.isEmpty()) {
            pEHS84h.sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "monitors parameter missing or is not valid");
        }
        final JSONObject jSONObject = new JSONObject();
        final Function2 function2 = new Function2() { // from class: net.one97.paytm.phoenix.plugin.OKFkKs
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PEHS84h.oyaOvpOs(jSONObject, (String) obj, (Boolean) obj2);
            }
        };
        results.forEach(new BiConsumer() { // from class: net.one97.paytm.phoenix.plugin.Mxizm49z
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                PEHS84h.n84TFkA9(function2, obj, obj2);
            }
        });
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("success", true);
        jSONObject2.put("status", jSONObject);
        pEHS84h.addDataInResult("data", jSONObject2);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(pEHS84h, h5Event, null, false, 6, null);
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidParam(event)) {
            return false;
        }
        FragmentActivity containerActivity = getContainerActivity();
        if (containerActivity != null) {
            return jAM6dcNA(event, containerActivity);
        }
        sendErrorWithAdditionalMessage(event, Fi.AAnYcst.NOT_FOUND, "Activity not found");
        return false;
    }

    public final boolean jAM6dcNA(final H5Event h5Event, ComponentActivity componentActivity) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAppUtilityProvider.class.getName());
        if (phoenixAppUtilityProvider == null) {
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.NOT_FOUND, "PhoenixAppUtilityProvider not found");
            return false;
        }
        JSONObject params = h5Event.getParams();
        if (params == null || (jSONArrayOptJSONArray = params.optJSONArray("monitors")) == null) {
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "monitors parameter missing or is not valid");
            return false;
        }
        final LinkedHashSet linkedHashSet = new LinkedHashSet(jSONArrayOptJSONArray.length());
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            Object objOpt = jSONArrayOptJSONArray.opt(i10);
            String str = objOpt instanceof String ? (String) objOpt : null;
            if (str != null) {
                linkedHashSet.add(str);
            }
        }
        if (linkedHashSet.isEmpty()) {
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "monitors parameter missing or is not valid");
            return false;
        }
        phoenixAppUtilityProvider.getDeviceIntegrityStatus(componentActivity, linkedHashSet, new Function1() { // from class: net.one97.paytm.phoenix.plugin.AM305
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PEHS84h.rtsRj(linkedHashSet, this, h5Event, (Map) obj);
            }
        });
        return true;
    }
}
