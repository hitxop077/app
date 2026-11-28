package p471pc;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.cllibsdk.hawkeye.CLlibHawkeyeEventBuilder;
import net.one97.paytm.cllibsdk.helper.CllibSdkAppCommunicator;
import net.one97.paytm.cllibsdk.helper.ICllibSdkListener;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.gtm.LNd998w;
import net.one97.paytm.utils.PI2oT3rO;
import p454op.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements ICllibSdkListener {
    public static final MY3jR eszJ2B0a;

    static {
        MY3jR mY3jR = new MY3jR();
        eszJ2B0a = mY3jR;
        CllibSdkAppCommunicator.INSTANCE.init(mY3jR);
    }

    @Override // net.one97.paytm.cllibsdk.helper.ICllibSdkListener
    public void fireP2PGAEvent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RiskInformationController.aXYSYCVY().eszJ2B0a();
        HicDZW hicDZWAXYSYCVY = HicDZW.aXYSYCVY(context);
        hicDZWAXYSYCVY.zPJpxWz(HicDZW.N1vNRFSd.SEND_MONEY_SUMMARY);
        hicDZWAXYSYCVY.osx7Pl0E(HicDZW.MY3jR.SUCCESSFUL_TRANS);
        hicDZWAXYSYCVY.ivfTYNl(context);
    }

    @Override // net.one97.paytm.cllibsdk.helper.ICllibSdkListener
    public boolean getBooleanFromGTM(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mK94T(key, z10);
    }

    @Override // net.one97.paytm.cllibsdk.helper.ICllibSdkListener
    public int getIntFromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().k1RnCK1W(key);
    }

    @Override // net.one97.paytm.cllibsdk.helper.ICllibSdkListener
    public String getStringFromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mO2eijT(key);
    }

    @Override // net.one97.paytm.cllibsdk.helper.ICllibSdkListener
    public void pushHawkEyeEvent(Context context, CLlibHawkeyeEventBuilder hawkEyeEvent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hawkEyeEvent, "hawkEyeEvent");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(hawkEyeEvent.getVerticalId());
        n1vNRFSd.qTUhfZ(hawkEyeEvent.getScreenName());
        n1vNRFSd.tV9jQB5(hawkEyeEvent.getFlow());
        n1vNRFSd.pIeOLUO0(hawkEyeEvent.getCustomMessage());
        n1vNRFSd.pfHToxF("Exception");
        hawkEyeEvent.getFlow();
        hawkEyeEvent.getCustomMessage();
        hawkEyeEvent.getScreenName();
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, context);
    }

    @Override // net.one97.paytm.cllibsdk.helper.ICllibSdkListener
    public void sendGTMEvents(Context context, AnalyticsEventBuilder eventBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventBuilder, "eventBuilder");
        eventBuilder.verticalId(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value);
        LNd998w.owktvLvb(context, eventBuilder.getAnalyticsEvent().getEventsMap());
    }

    @Override // net.one97.paytm.cllibsdk.helper.ICllibSdkListener
    public String getStringFromGTM(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return GTMLoader.pGHyP().kHUok5hr(key, defaultValue);
    }

    public static final void eszJ2B0a() {
    }
}
