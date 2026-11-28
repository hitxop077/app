package Jc;

import android.content.Context;
import android.net.Uri;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.PaytmDebugDeeplinkHandler;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final C0091MY3jR dUI84 = new C0091MY3jR(null);
    public static final int oZ7qYn = 8;
    public final PaytmDebugDeeplinkHandler.DebuggingRequest aXYSYCVY;
    public final String eLbhX59K;
    public final Context eszJ2B0a;
    public CJRCommonNetworkCall.VerticalId ivfTYNl;
    public C6.AAnYcst osx7Pl0E;
    public final HashMap zDWsfFRp;

    /* JADX INFO: renamed from: Jc.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0091MY3jR {
        public /* synthetic */ C0091MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0091MY3jR() {
        }
    }

    public MY3jR(Context context, PaytmDebugDeeplinkHandler.DebuggingRequest debugRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(debugRequest, "debugRequest");
        this.eszJ2B0a = context;
        this.aXYSYCVY = debugRequest;
        this.eLbhX59K = Reflection.getOrCreateKotlinClass(MY3jR.class).getSimpleName();
        this.zDWsfFRp = new HashMap();
    }

    public void aXYSYCVY() {
        CJRCommonNetworkCall.VerticalId verticalIdFromValue = CJRCommonNetworkCall.VerticalId.fromValue(this.aXYSYCVY.getVerticalID());
        if (verticalIdFromValue == null) {
            this.aXYSYCVY.getFunctionName();
            PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler = PaytmDebugDeeplinkHandler.eszJ2B0a;
            paytmDebugDeeplinkHandler.myMyVU(this.eszJ2B0a, "debugDeeplink", this.aXYSYCVY.getDeeplink(), this.aXYSYCVY.getDeeplinkId(), this.aXYSYCVY.getSource(), this.aXYSYCVY.getFunctionName(), "Invalid verticalID", "Failure");
            PaytmDebugDeeplinkHandler.f4bPf(paytmDebugDeeplinkHandler, this.eszJ2B0a, this.aXYSYCVY.getDeeplink(), this.zDWsfFRp, null, null, "Invalid verticalID", 24, null);
            return;
        }
        this.ivfTYNl = verticalIdFromValue;
        C6.AAnYcst aAnYcstEszJ2B0a = Ic.MY3jR.eszJ2B0a.eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY, verticalIdFromValue);
        if (aAnYcstEszJ2B0a == null) {
            this.aXYSYCVY.getFunctionName();
            PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler2 = PaytmDebugDeeplinkHandler.eszJ2B0a;
            paytmDebugDeeplinkHandler2.myMyVU(this.eszJ2B0a, "debugDeeplink", this.aXYSYCVY.getDeeplink(), this.aXYSYCVY.getDeeplinkId(), this.aXYSYCVY.getSource(), this.aXYSYCVY.getFunctionName(), "Invalid preference name", "Failure");
            PaytmDebugDeeplinkHandler.f4bPf(paytmDebugDeeplinkHandler2, this.eszJ2B0a, this.aXYSYCVY.getDeeplink(), this.zDWsfFRp, null, null, "Invalid preference name", 24, null);
            return;
        }
        this.osx7Pl0E = aAnYcstEszJ2B0a;
        List keys = this.aXYSYCVY.getKeys();
        if (keys == null || keys.isEmpty() || (this.aXYSYCVY.getKeys().size() == 1 && StringsKt.isBlank((CharSequence) this.aXYSYCVY.getKeys().get(0)))) {
            this.aXYSYCVY.getFunctionName();
            PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler3 = PaytmDebugDeeplinkHandler.eszJ2B0a;
            paytmDebugDeeplinkHandler3.myMyVU(this.eszJ2B0a, "debugDeeplink", this.aXYSYCVY.getDeeplink(), this.aXYSYCVY.getDeeplinkId(), this.aXYSYCVY.getSource(), this.aXYSYCVY.getFunctionName(), "keys are empty", "Failure");
            PaytmDebugDeeplinkHandler.f4bPf(paytmDebugDeeplinkHandler3, this.eszJ2B0a, this.aXYSYCVY.getDeeplink(), this.zDWsfFRp, null, null, "keys are empty", 24, null);
            return;
        }
        zDWsfFRp(this.aXYSYCVY.getKeys());
        PaytmDebugDeeplinkHandler paytmDebugDeeplinkHandler4 = PaytmDebugDeeplinkHandler.eszJ2B0a;
        paytmDebugDeeplinkHandler4.myMyVU(this.eszJ2B0a, "debugDeeplink", this.aXYSYCVY.getDeeplink(), this.aXYSYCVY.getDeeplinkId(), this.aXYSYCVY.getSource(), this.aXYSYCVY.getFunctionName(), new Gson().toJson(this.zDWsfFRp), "Success");
        PaytmDebugDeeplinkHandler.f4bPf(paytmDebugDeeplinkHandler4, this.eszJ2B0a, this.aXYSYCVY.getDeeplink(), this.zDWsfFRp, null, null, null, 56, null);
    }

    public final Pair eLbhX59K(String str) {
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
        Objects.toString(listSplit$default);
        if (listSplit$default.size() < 1) {
            return null;
        }
        String strDecode = Uri.decode((String) listSplit$default.get(0));
        Boolean boolAXYSYCVY = Ic.MY3jR.eszJ2B0a.aXYSYCVY((String) (1 < listSplit$default.size() ? listSplit$default.get(1) : SDKConstants.FALSE));
        if (boolAXYSYCVY != null) {
            return new Pair(strDecode, boolAXYSYCVY);
        }
        return null;
    }

    public final void eszJ2B0a(String str, boolean z10) {
        C6.AAnYcst aAnYcst = this.osx7Pl0E;
        C6.AAnYcst aAnYcst2 = null;
        if (aAnYcst == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preference");
            aAnYcst = null;
        }
        if (!aAnYcst.dUI84(str, z10)) {
            this.zDWsfFRp.put(str, Boolean.FALSE);
            return;
        }
        C6.AAnYcst aAnYcst3 = this.osx7Pl0E;
        if (aAnYcst3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preference");
        } else {
            aAnYcst2 = aAnYcst3;
        }
        aAnYcst2.oZ7qYn(str, z10);
        this.zDWsfFRp.put(str, Boolean.TRUE);
    }

    public final void zDWsfFRp(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            Pair pairELbhX59K = eLbhX59K(str);
            if (pairELbhX59K == null) {
                this.zDWsfFRp.put(str, Boolean.FALSE);
            } else {
                eszJ2B0a((String) pairELbhX59K.component1(), ((Boolean) pairELbhX59K.component2()).booleanValue());
            }
        }
    }
}
