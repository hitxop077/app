package net.one97.paytm.scanner.QRHandler;

import android.content.Context;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final void aXYSYCVY(boolean z10) {
        HashMap map = new HashMap();
        map.put("new_wallet_screen_type", "send_money");
        map.put(Ac.RFQ3AA8.GTM_KEY_PAY_FLASH_OPTION, "autoFlashOn");
        map.put(Ac.RFQ3AA8.GTM_KEY_SCAN_SOURCE, z10 ? Ac.RFQ3AA8.GTM_VALUE_SCAN_SOURCE_SCAN : Ac.RFQ3AA8.GTM_VALUE_SCAN_SOURCE_PAY);
        MY3jR.eszJ2B0a.osx7Pl0E(Ac.RFQ3AA8.GTM_EVENT_OFFLINE_PAYMENTS_VERTICAL_NAME, "scan_screen_autoFlashOn", z10 ? "flow_through_scan_icon" : "flow_through_pay_icon", 0L, eszJ2B0a(), "home/pay-send/post-scan");
        Ec.MY3jR.eszJ2B0a().sendCustomGTMEvent(eszJ2B0a(), Ac.RFQ3AA8.GTM_EVENT_WALLET_FLASH_OPTIONS_CLICKED, map);
    }

    public final void dUI84(String type, boolean z10) {
        Intrinsics.checkNotNullParameter(type, "type");
        HashMap map = new HashMap();
        map.put(Ac.RFQ3AA8.GTM_KEY_SCAN_SOURCE, z10 ? Ac.RFQ3AA8.GTM_VALUE_SCAN_SOURCE_SCAN : Ac.RFQ3AA8.GTM_VALUE_SCAN_SOURCE_PAY);
        map.put(Ac.RFQ3AA8.GTM_SCAN_DEST, type);
        Ec.MY3jR.eszJ2B0a().sendCustomGTMEvent(eszJ2B0a(), Ac.RFQ3AA8.GTM_EVENT_WALLET_QR_SCAN_SUCESSFULL_NON_P2P, map);
    }

    public final void eLbhX59K(boolean z10, boolean z11) {
        HashMap map = new HashMap();
        map.put("new_wallet_screen_type", "send_money");
        map.put(Ac.RFQ3AA8.GTM_KEY_PAY_FLASH_OPTION, z10 ? "flashOFF" : "flashOn");
        map.put(Ac.RFQ3AA8.GTM_KEY_SCAN_SOURCE, z11 ? Ac.RFQ3AA8.GTM_VALUE_SCAN_SOURCE_SCAN : Ac.RFQ3AA8.GTM_VALUE_SCAN_SOURCE_PAY);
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        mY3jR.osx7Pl0E(Ac.RFQ3AA8.GTM_EVENT_OFFLINE_PAYMENTS_VERTICAL_NAME, z10 ? "scan_screen_flashoff_clicked" : "scan_screen_flashon_clicked", z11 ? "flow_through_scan_icon" : "flow_through_pay_icon", 0L, eszJ2B0a(), "home/pay-send/post-scan");
        mY3jR.osx7Pl0E("offline_payments_1", !z10 ? "flash_off" : "flash_on", "", 0L, eszJ2B0a(), "scanning_QR");
        Ec.MY3jR.eszJ2B0a().sendCustomGTMEvent(eszJ2B0a(), Ac.RFQ3AA8.GTM_EVENT_WALLET_FLASH_OPTIONS_CLICKED, map);
    }

    public final Context eszJ2B0a() {
        Context context = Ec.MY3jR.eszJ2B0a().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final void ivfTYNl() {
        try {
            HashMap map = new HashMap();
            map.put(Ac.RFQ3AA8.GTM_KEY_SEND_MONEY_OPTION, Ac.RFQ3AA8.GTM_KEY_SEND_MONEY_OPTION_QR);
            Ec.MY3jR.eszJ2B0a().sendCustomGTMEvent(eszJ2B0a(), Ac.RFQ3AA8.GTM_KEY_WALLET_PAY_SCREEN_SELECTED, map);
        } catch (Exception unused) {
        }
    }

    public final void oZ7qYn(boolean z10) {
        MY3jR.eszJ2B0a.osx7Pl0E("offline_payments_1", "scan_completed", z10 ? "gallery_photo" : "camera", 0L, eszJ2B0a(), "scanning_QR");
    }

    public final void osx7Pl0E() {
        try {
            HashMap map = new HashMap();
            map.put("wallet_screen_type", SFMiYa.CHAT_SEND_MONEY_CLICKED);
            Ec.MY3jR.eszJ2B0a().sendCustomGTMEvent(Ec.MY3jR.eszJ2B0a().getContext(), "wallet_screen_loaded", map);
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.toString();
            }
        }
    }

    public final void rjljd6i() {
        String scannerCoreRevampPulseScreenName;
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        Context contextEszJ2B0a = eszJ2B0a();
        if (Sm.W7Cnq5.qLLw0g()) {
            scannerCoreRevampPulseScreenName = p454op.AAnYcst.zDWsfFRp().getScannerCoreRevampPulseScreenName();
            Intrinsics.checkNotNullExpressionValue(scannerCoreRevampPulseScreenName, "getScannerCoreRevampPulseScreenName(...)");
        } else {
            scannerCoreRevampPulseScreenName = "scanning_QR";
        }
        mY3jR.osx7Pl0E("offline_payments_1", "screen_open", "", 0L, contextEszJ2B0a, scannerCoreRevampPulseScreenName);
    }

    public final void zDWsfFRp(boolean z10) {
        HashMap map = new HashMap();
        map.put("new_wallet_screen_type", "send_money");
        map.put(Ac.RFQ3AA8.GTM_KEY_SCAN_SOURCE, z10 ? Ac.RFQ3AA8.GTM_VALUE_SCAN_SOURCE_SCAN : Ac.RFQ3AA8.GTM_VALUE_SCAN_SOURCE_PAY);
        Ec.MY3jR.eszJ2B0a().sendCustomGTMEvent(eszJ2B0a(), Ac.RFQ3AA8.GTM_EVENT_WALLET_PAY_GALLERY_ICON_CLICKED, map);
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        mY3jR.osx7Pl0E(Ac.RFQ3AA8.GTM_EVENT_OFFLINE_PAYMENTS_VERTICAL_NAME, "scan_screen_gallery_clicked", z10 ? "flow_through_scan_icon" : "flow_through_pay_icon", 0L, eszJ2B0a(), "home/pay-send/post-scan");
        mY3jR.osx7Pl0E("offline_payments_1", "gallery_icon_clciked", "", 0L, eszJ2B0a(), "scanning_QR");
    }
}
