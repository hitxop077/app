package p770zd;

import Fi.RFQ3AA8;
import android.app.Activity;
import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.core.AAnYcst;
import net.one97.paytm.recharge.W7Cnq5;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR extends AAnYcst implements Wl.MY3jR {
    public static final C2397MY3jR njNibPNp = new C2397MY3jR(null);
    public static H5Event vo5p9AUA;

    /* JADX INFO: renamed from: zd.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2397MY3jR {
        public /* synthetic */ C2397MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C2397MY3jR() {
        }
    }

    public MY3jR() {
        super("paytmOpenPromoSDK");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, RFQ3AA8 bridgeContext) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidEvent(event, bridgeContext)) {
            vo5p9AUA = event;
            Activity activity = event.getActivity();
            if (activity != null && Intrinsics.areEqual(event.getBridgeName(), "paytmOpenPromoSDK")) {
                int i10 = W7Cnq5.eszJ2B0a;
                Object objNewInstance = W7Cnq5.class.newInstance();
                Method declaredMethod = W7Cnq5.class.getDeclaredMethod("initHelper", Context.class, JSONObject.class, String.class, Wl.MY3jR.class);
                JSONObject params = event.getParams();
                Object obj = params != null ? params.get("data") : null;
                JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
                if (jSONObject != null && jSONObject.has("removePromo") && jSONObject.getBoolean("removePromo")) {
                    PhoenixManager.removeSubScribeBridges("paytmOpenPromoSDKSubscription");
                    W7Cnq5.class.getDeclaredMethod("clearExistingPromoCode", null).invoke(objNewInstance, null);
                    return true;
                }
                PhoenixManager.addSubscribeBridges(CollectionsKt.mutableListOf("paytmOpenPromoSDKSubscription"));
                if (params != null && params.has("data")) {
                    declaredMethod.invoke(objNewInstance, activity, params.getJSONObject("data"), "", this);
                }
            }
        }
        return true;
    }
}
