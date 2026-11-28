package p750yn;

import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.communicators.SmsClassifierCommunicator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final String aXYSYCVY = "MlClassifierUtils";

    public final boolean aXYSYCVY() {
        return JQAVH.eszJ2B0a.oyaOvpOs().isMLParserEnabled();
    }

    public final boolean eLbhX59K() {
        SmsClassifierCommunicator smsClassifierCommunicatorRtsRj = JQAVH.eszJ2B0a.rtsRj();
        if (smsClassifierCommunicatorRtsRj != null) {
            return smsClassifierCommunicatorRtsRj.isModelAndVocabAvailable();
        }
        return false;
    }

    public final boolean eszJ2B0a() {
        return JQAVH.eszJ2B0a.oyaOvpOs().isMLDynamicModuleAvailable();
    }
}
