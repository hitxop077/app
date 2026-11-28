package p454op;

import android.content.Context;
import java.util.HashMap;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.Lx1jI;
import p524r4.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class HicDZW {
    public static HicDZW uYRSwDm;
    public String dUI84;
    public String oZ7qYn;
    public MY3jR q1ORKN;
    public AAnYcst qLLw0g;
    public String rjljd6i;
    public String uTIfLNK0;
    public N1vNRFSd zPJpxWz;
    public N1vNRFSd eszJ2B0a = N1vNRFSd.WALLET_PAY;
    public AAnYcst aXYSYCVY = AAnYcst.WAlLET_SEND_MONEY;
    public MY3jR eLbhX59K = MY3jR.PROCEED_TO_PAY;
    public RFQ3AA8 zDWsfFRp = RFQ3AA8.CONTACT_SELECTED;
    public LNd998w ivfTYNl = LNd998w.P2P;
    public String osx7Pl0E = "no";

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        WAlLET_SEND_MONEY("wallet_send_money", "event_category"),
        PAY_CLICKED_NEW(Ac.RFQ3AA8.GTM_EVENT_OFFLINE_PAYMENTS_VERTICAL_NAME, "event_category");

        private String eventCategory;
        private String key;

        AAnYcst(String str, String str2) {
            this.eventCategory = str;
            this.key = str2;
        }

        public String getEventCategory() {
            return this.eventCategory;
        }

        public String getKey() {
            return this.key;
        }

        public void setEventCategory(String str) {
            this.eventCategory = str;
        }

        public void setKey(String str) {
            this.key = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        P2P("p2p"),
        UPI_TO_PAYTM_UPI("upi_to_paytm_upi"),
        UPI_TO_PPB("upi_to_ppb"),
        UPI_TO_OBA("upi_to_oba"),
        PPB_TO_PPB("ppb_to_ppb"),
        PPB_TO_OBA("ppb_to_oba");

        private String eventLabelType;

        LNd998w(String str) {
            this.eventLabelType = str;
        }

        public String getEventLabelType() {
            return this.eventLabelType;
        }

        public void setEventLabelType(String str) {
            this.eventLabelType = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        SUCCESSFUL_TRANS("success_screen_loaded", "event_action"),
        SCAN_QR_TO_PAY_CLICKED("scan_qr_to_pay_clicked", "event_action"),
        CONTACT_ICON_CLICKED(VI3TfJlk.SOURCE_CONTACT_ICON_CLICKED, "event_action"),
        CONTACT_PROCEED_CLICKED("contact_proceed_clicked", "event_action"),
        PAYMENT_OPTION_CHANGED(SDKConstants.NATIVESDK_USER_CHANGES, "event_action"),
        PROCEED_TO_PAY("proceed_to_pay_clicked", "event_action"),
        PAY_CLICKED_NEW("pay_icon_clicked", "event_action"),
        PAY_TYPE_P2P("pay_type_p2p", "event_action"),
        PAY_TYPE_P2M("pay_type_p2m", "event_action"),
        ADD_MESSAGE_CLICKED(Ac.RFQ3AA8.MONEY_TRANSFER_EVENT_ACTION_ADD_MESSAGE_CLICKED, "event_action"),
        PAY_USING_DROP_DOWN("pay_using_dropdown_clicked", "event_action"),
        PAY_USING_OPTION_SELECTED("pay_using_option_selected", "event_action"),
        CHECK_BALANCE_CLICKED(Ac.RFQ3AA8.MONEY_TRANSFER_EVENT_ACTION_CHECK_BALANCE, "event_action"),
        INSUFFICICENT_POPUP_LOADED("insufficient_popup_loaded", "event_action"),
        ADD_PAY_CLICKED("add_and_pay_clicked", "event_action");

        private String eventAction;
        private String key;

        MY3jR(String str, String str2) {
            this.eventAction = str;
            this.key = str2;
        }

        public String getEventAction() {
            return this.eventAction;
        }

        public String getKey() {
            return this.key;
        }

        public void setEventAction(String str) {
            this.eventAction = str;
        }

        public void setKey(String str) {
            this.key = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        SEND_MONEY_SUMMARY("send money summary screen", "screenName"),
        CONATCT_SCREEN("contact screen", "screenName"),
        WALLET_PAY("wallet pay screen", "screenName"),
        PAYMENT_SCREEN("payment screen", "screenName"),
        PAYMENT_SUCCESS_SCREEN("payment success screen", "screenName"),
        SEND_MONEY("send money screen", "screenName"),
        NEW_WALLET_PAY_CLICK("home/pay-send", "screenName");

        private String key;
        private String screenName;

        N1vNRFSd(String str, String str2) {
            this.screenName = str;
            this.key = str2;
        }

        public String getKey() {
            return this.key;
        }

        public String getScreenName() {
            return this.screenName;
        }

        public void setKey(String str) {
            this.key = str;
        }

        public void setScreenName(String str) {
            this.screenName = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        QR_SCAN_PAYTM_P2P("qr_scan_paytm_p2p"),
        QR_SCAN_PAYTM_PROFILE("qr_scan_paytm_profile"),
        MOBILE_NUMBER_ENTERED("mobile_number_entered"),
        CONTACT_SELECTED("contact_selected"),
        EXTERNAL("external");

        private String eventLabelFlow;

        RFQ3AA8(String str) {
            this.eventLabelFlow = str;
        }

        public String getEventLabelFlow() {
            return this.eventLabelFlow;
        }

        public void setEventLabelFlow(String str) {
            this.eventLabelFlow = str;
        }
    }

    public HicDZW(Context context) {
    }

    public static HicDZW aXYSYCVY(Context context) {
        if (uYRSwDm == null) {
            synchronized (HicDZW.class) {
                uYRSwDm = new HicDZW(context);
            }
        }
        return uYRSwDm;
    }

    public static void eLbhX59K() {
        if (uYRSwDm != null) {
            synchronized (HicDZW.class) {
                uYRSwDm = null;
            }
        }
    }

    public void dUI84(MY3jR mY3jR) {
        this.q1ORKN = mY3jR;
    }

    public final String eszJ2B0a() {
        try {
            return "flow_" + this.zDWsfFRp.getEventLabelFlow() + ";type_" + this.ivfTYNl.getEventLabelType() + ";recent_scan_" + this.osx7Pl0E + ";pay_instrument_" + this.uTIfLNK0;
        } catch (Exception unused) {
            return "";
        }
    }

    public void ivfTYNl(Context context) {
        try {
            HashMap map = new HashMap();
            map.put(this.eszJ2B0a.getKey(), this.eszJ2B0a.getScreenName());
            map.put(this.aXYSYCVY.getKey(), this.aXYSYCVY.getEventCategory());
            map.put(this.eLbhX59K.getKey(), this.eLbhX59K.getEventAction());
            map.put("event_label", eszJ2B0a());
            map.put("event_label2", this.dUI84);
            map.put("event_value", this.oZ7qYn);
            map.put("vertical_name", "wallet");
            map.put("user_id", Lx1jI.mdZSo(context));
            Ec.MY3jR.eszJ2B0a().sendCustomGTMEvent(context, "custom_event", map);
            if (this.eLbhX59K.equals(MY3jR.SUCCESSFUL_TRANS)) {
                eLbhX59K();
            }
        } catch (Exception unused) {
        }
    }

    public void oZ7qYn(AAnYcst aAnYcst) {
        this.qLLw0g = aAnYcst;
    }

    public void osx7Pl0E(MY3jR mY3jR) {
        this.eLbhX59K = mY3jR;
    }

    public void qLLw0g(N1vNRFSd n1vNRFSd) {
        this.zPJpxWz = n1vNRFSd;
    }

    public void rjljd6i(String str) {
        this.rjljd6i = str;
    }

    public void zDWsfFRp(Context context) {
        try {
            HashMap map = new HashMap();
            if (this.zPJpxWz == null) {
                this.zPJpxWz = N1vNRFSd.PAYMENT_SUCCESS_SCREEN;
            }
            map.put(this.zPJpxWz.getKey(), this.zPJpxWz.getScreenName());
            map.put(this.qLLw0g.getKey(), this.qLLw0g.getEventCategory());
            MY3jR mY3jR = this.q1ORKN;
            if (mY3jR != null) {
                map.put(mY3jR.getKey(), this.q1ORKN.getEventAction());
            }
            map.put("event_label", this.rjljd6i);
            map.put("vertical_name", "wallet");
            map.put("user_id", Lx1jI.mdZSo(context));
            Ec.MY3jR.eszJ2B0a().sendCustomGTMEvent(context, "custom_event", map);
            if (this.eLbhX59K.equals(MY3jR.SUCCESSFUL_TRANS)) {
                eLbhX59K();
            }
        } catch (Exception unused) {
        }
    }

    public void zPJpxWz(N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = n1vNRFSd;
    }
}
