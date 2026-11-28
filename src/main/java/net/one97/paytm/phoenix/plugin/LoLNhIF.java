package net.one97.paytm.phoenix.plugin;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LoLNhIF extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR njNibPNp = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public LoLNhIF() {
        super("paytmHapticFeedback");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) {
        FragmentActivity containerActivity;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (isValidParam(event) && (containerActivity = getContainerActivity()) != null) {
            return yxejkub(event, containerActivity);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean yxejkub(H5Event h5Event, FragmentActivity fragmentActivity) throws JSONException {
        String strOptString;
        JSONObject params = h5Event.getParams();
        if (params == null || (strOptString = params.optString("feedbackType")) == null) {
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "feedbackType parameter missing or is not valid");
            return false;
        }
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAppUtilityProvider.class.getName());
        if (phoenixAppUtilityProvider == null) {
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.NOT_FOUND, "PhoenixAppUtilityProvider not found");
            return false;
        }
        View decorView = fragmentActivity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        boolean zPerformHapticFeedback = phoenixAppUtilityProvider.performHapticFeedback(decorView, strOptString);
        if (!zPerformHapticFeedback) {
            sendErrorWithAdditionalMessage(h5Event, Fi.AAnYcst.INVALID_PARAM, "feedbackType parameter missing or is not valid or is not supported");
            return zPerformHapticFeedback;
        }
        if (Xi.AAnYcst.eszJ2B0a.zPJpxWz() || PhoenixManager.INSTANCE.isBuildTypeLaunchTime$phoenix_release()) {
            String str = "HapticFeedbackConstants.LONG_PRESS";
            switch (strOptString.hashCode()) {
                case -1867169789:
                    if (!strOptString.equals("success")) {
                        str = "";
                    }
                    break;
                case -1078030475:
                    if (!strOptString.equals("medium")) {
                        str = "";
                    } else {
                        str = "HapticFeedbackConstants.KEYBOARD_PRESS";
                    }
                    break;
                case 96784904:
                    if (!strOptString.equals(AddMoneyConstants.THIRD_PARTY_ERROR)) {
                        str = "";
                    } else {
                        str = "HapticFeedbackConstants.REJECT";
                    }
                    break;
                case 99152071:
                    if (!strOptString.equals("heavy")) {
                        str = "";
                    }
                    break;
                case 102970646:
                    if (!strOptString.equals("light")) {
                        str = "";
                    } else {
                        str = "HapticFeedbackConstants.KEYBOARD_RELEASE";
                    }
                    break;
                default:
                    str = "";
                    break;
            }
            addDataInResult("osFunction", str);
        }
        addDataInResult("success", Boolean.TRUE);
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, h5Event, null, false, 6, null);
        return zPerformHapticFeedback;
    }
}
