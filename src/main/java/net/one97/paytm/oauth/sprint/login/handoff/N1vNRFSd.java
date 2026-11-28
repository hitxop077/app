package net.one97.paytm.oauth.sprint.login.handoff;

import kotlin.collections.CollectionsKt;
import net.one97.paytm.oauth.OauthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    public final void aXYSYCVY() {
        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        n1vNRFSdUTIfLNK0.sendGAMultipleLabelEvent(n1vNRFSdUTIfLNK0.getApplicationContext(), "login_signup", "AP_THREAT_DETECTED", CollectionsKt.arrayListOf("LOGIN_PROCEED", "native_landing"), null, "/login_signup", "oauth", null);
    }

    public final boolean eszJ2B0a() {
        boolean zIsThreatDetected = p685wg.RFQ3AA8.LOGIN_PROCEED.isThreatDetected(OauthModule.uTIfLNK0().getApplicationContext());
        if (zIsThreatDetected) {
            aXYSYCVY();
        }
        return zIsThreatDetected;
    }
}
