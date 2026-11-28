package net.one97.paytm.phoenix.plugin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class BfwhFBL extends net.one97.paytm.phoenix.core.AAnYcst {
    public static final MY3jR njNibPNp = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public BfwhFBL() {
        super("paytmIsThreatDetected");
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean handleEvent(H5Event event, Fi.RFQ3AA8 bridgeContext) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        super.handleEvent(event, bridgeContext);
        if (getContainerActivity() == null) {
            sendErrorWithAdditionalMessage(event, Fi.AAnYcst.NOT_FOUND, "Activity not found");
            return false;
        }
        PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixAppUtilityProvider.class.getName());
        if (phoenixAppUtilityProvider == null) {
            sendErrorWithAdditionalMessage(event, Fi.AAnYcst.NOT_FOUND, "PhoenixAppUtilityProvider not found");
            return false;
        }
        ThreatDetectionStatus threatDetectionStatus = phoenixAppUtilityProvider.getThreatDetectionStatus();
        addDataInResult("success", Boolean.valueOf(threatDetectionStatus.getSuccess()));
        addDataInResult("rule", Integer.valueOf(threatDetectionStatus.getRule()));
        addDataInResult("type", threatDetectionStatus.getType());
        addDataInResult("vulnAction", threatDetectionStatus.getVulnAction());
        net.one97.paytm.phoenix.core.AAnYcst.sendSuccessResult$default(this, event, null, false, 6, null);
        return true;
    }

    @Override // net.one97.paytm.phoenix.core.AAnYcst
    public boolean isValidParam(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }
}
