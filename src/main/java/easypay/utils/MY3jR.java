package easypay.utils;

import easypay.manager.AssistMerchantDetails;
import easypay.manager.Constants;
import java.util.HashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR {
    public static MY3jR aXYSYCVY;
    public final HashSet eszJ2B0a = new HashSet();

    public static synchronized MY3jR eLbhX59K() {
        try {
            if (aXYSYCVY == null) {
                aXYSYCVY = new MY3jR();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return aXYSYCVY;
    }

    public static void eszJ2B0a() {
        aXYSYCVY = null;
    }

    public void aXYSYCVY(AssistMerchantDetails assistMerchantDetails, String str) {
        if (this.eszJ2B0a.contains(str)) {
            return;
        }
        this.eszJ2B0a.add(str);
        if (assistMerchantDetails == null || assistMerchantDetails.getAssistGAEventsListener() == null) {
            return;
        }
        assistMerchantDetails.getAssistGAEventsListener().sendGaEvents(d.zDWsfFRp(assistMerchantDetails.getIsPayTypeNB() ? Constants.GA_KEY_EVENT_CATEGORY_NB : Constants.GA_KEY_EVENT_CATEGORY_CARD, str, !assistMerchantDetails.getIsPayTypeNB() ? assistMerchantDetails.getCardScheme() : "", assistMerchantDetails.getIsPayTypeNB() ? "" : assistMerchantDetails.getPayType(), assistMerchantDetails.getBankName(), "", d.q1ORKN(), "", "", "", ""));
    }
}
