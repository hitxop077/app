package com.paytmbank.ppssdk;

import M8.Ctz0A;
import android.app.Application;
import android.content.Context;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.ppssdk.helper.BankPPSIPPSListener;
import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
import com.paytmbank.ppssdk.helper.BankPpsAppCommunicator;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class R0 extends r {
    public boolean njNibPNp;
    public boolean vo5p9AUA;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
    }

    public static void hdY4U1I(Context context, BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("bottom_sheet_cta_clicked", "eventDescription");
        Ctz0A ctz0AEszJ2B0a = new Ctz0A("bottom_sheet_cta_clicked").eLbhX59K("event_action", "bottom_sheet_cta_clicked").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null));
        BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
        ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel), 5).aXYSYCVY("BottomSheetCTA", 6);
    }

    public static void mdZSo(BankPPSCTA bankPPSCTA, Context context, BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel, int i10) {
        String eventDescription;
        Intrinsics.checkNotNullParameter(bankPPSCTA, "bankPPSCTA");
        Intrinsics.checkNotNullParameter(context, "context");
        if (i10 == 0) {
            eventDescription = "primary_left_clicked";
        } else if (i10 != 1) {
            eventDescription = i10 != 2 ? "" : "primary_right_clicked";
        } else {
            eventDescription = "primary_center_clicked";
        }
        Intrinsics.checkNotNullParameter(eventDescription, "eventDescription");
        Ctz0A ctz0AEszJ2B0a = new Ctz0A(eventDescription).eLbhX59K("event_action", eventDescription).eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null));
        BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
        ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel), 5).aXYSYCVY(bankPPSCTA.getLabel(), 6);
    }

    public static void n40GqHTQ(Context context, BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("Sound file not exist", "soundNotPlayedReason");
        Intrinsics.checkNotNullParameter("pps_sound_not_played", "eventDescription");
        Ctz0A ctz0AEszJ2B0a = new Ctz0A("pps_sound_not_played").eLbhX59K("event_action", "pps_sound_not_played").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null));
        BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
        ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel), 5).aXYSYCVY("Sound file not exist", 6);
    }

    public static void pRC4y(BankPPSCTA bankPPSCTA, Context context, BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel, String eventDescription) {
        Intrinsics.checkNotNullParameter(bankPPSCTA, "bankPPSCTA");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventDescription, "eventAction");
        Intrinsics.checkNotNullParameter(eventDescription, "eventDescription");
        Ctz0A ctz0AEszJ2B0a = new Ctz0A(eventDescription).eLbhX59K("event_action", eventDescription).eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null));
        BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
        ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel), 5).aXYSYCVY(bankPPSCTA.getLabel(), 6);
    }

    public static void q621agW(Context context, BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel, String soundNotPlayedReason) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(soundNotPlayedReason, "soundNotPlayedReason");
        Intrinsics.checkNotNullParameter("pps_sound_not_played_exception", "eventDescription");
        Ctz0A ctz0AEszJ2B0a = new Ctz0A("pps_sound_not_played_exception").eLbhX59K("event_action", "pps_sound_not_played").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null));
        BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
        ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel), 5).aXYSYCVY(soundNotPlayedReason, 6);
    }

    public static void ueK9oLv(Context context, BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("pps_sound_played", "eventDescription");
        Ctz0A ctz0AEszJ2B0a = new Ctz0A("pps_sound_played").eLbhX59K("event_action", "pps_sound_played").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null));
        BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
        ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel), 5);
    }

    public static void wsnPLH(R0 r10, Context context, String flow, String customMessage, BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel) {
        BankPPSIPPSListener ppsListener;
        r10.getClass();
        Intrinsics.checkNotNullParameter(BankMTPpsConstants.BANK_PPS_HAWK_PPS_SCREEN, "screenName");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(BankMTPpsConstants.BANK_PPS_HAWK_PPS_SCREEN, "screenName");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        if (!BankPPSMtPPSGTMHelper.INSTANCE.shouldSendHawkEyeEvent() || context == null || BankPpsAppCommunicator.INSTANCE == null || (ppsListener = BankPpsAppCommunicator.getPpsListener()) == null) {
            return;
        }
        ppsListener.sendHawkeyeCustomMessage(context, flow, BankMTPpsConstants.BANK_PPS_HAWK_PPS_SCREEN, customMessage, "", "", PBCommonNetworkCall.VerticalId.PB_POST_PAYMENT, bankPPSPostTransactionUIDataModel);
    }
}
