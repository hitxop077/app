package net.one97.paytm.phoenix.plugin;

import android.app.Activity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.api.H5Event;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR njNibPNp = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public Bv3FS() {
        super("paytmAppCalling");
    }

    public static final Unit rJCQt16(Fi.RFQ3AA8 rfq3aa8, H5Event h5Event, Bv3FS bv3FS, p381mc.RFQ3AA8 outcome) {
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        rfq3aa8.zDWsfFRp(h5Event, bv3FS.mTWLV(outcome));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(final H5Event event, final Fi.RFQ3AA8 bridgeContext) {
        Activity activity;
        String strOptString;
        String strOptString2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (!isValidEvent(event, bridgeContext) || (activity = event.getActivity()) == null) {
            return true;
        }
        JSONObject params = event.getParams();
        String str = null;
        if (params == null || (strOptString = params.optString("callTo")) == null) {
            strOptString = "xyz@agentic-voice-opensips-appcalling.paytm.com";
        } else {
            if (StringsKt.isBlank(strOptString)) {
                strOptString = null;
            }
            if (strOptString == null) {
                strOptString = "xyz@agentic-voice-opensips-appcalling.paytm.com";
            }
        }
        JSONObject params2 = event.getParams();
        if (params2 != null && (strOptString2 = params2.optString("callerName")) != null && !StringsKt.isBlank(strOptString2)) {
            str = strOptString2;
        }
        p381mc.GMtmhHQ.eszJ2B0a.oZ7qYn(activity, strOptString, str, new Function1() { // from class: net.one97.paytm.phoenix.plugin.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.rJCQt16(bridgeContext, event, this, (p381mc.RFQ3AA8) obj);
            }
        });
        return true;
    }

    public final JSONObject mTWLV(p381mc.RFQ3AA8 outcome) throws JSONException {
        Pair pair;
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        if (outcome instanceof p381mc.RFQ3AA8.C1564RFQ3AA8) {
            pair = TuplesKt.to(Boolean.TRUE, "launched");
        } else if (outcome instanceof mc.RFQ3AA8.MY3jR) {
            pair = TuplesKt.to(Boolean.TRUE, "cancelled");
        } else {
            if (!(outcome instanceof mc.RFQ3AA8.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            pair = TuplesKt.to(Boolean.FALSE, AddMoneyConstants.THIRD_PARTY_ERROR);
        }
        boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
        String str = (String) pair.component2();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", zBooleanValue);
        jSONObject.put("data", new JSONObject().put("status", str));
        return jSONObject;
    }
}
