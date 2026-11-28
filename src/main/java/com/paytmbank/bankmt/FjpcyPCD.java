package com.paytmbank.bankmt;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.view.Display;
import android.view.View;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.moneytransfer.ppsNew.MTCommManager;
import com.paytmbank.bankmt.moneytransfer.ppsNew.activity.BankMTPostPaymentActivity;
import com.paytmbank.bankmt.mtwallet.models.DeviceBindingConfig;
import com.paytmbank.bankmt.mtwallet.models.TwoFaPassCodeStatus;
import com.paytmbank.bankmt.mtwallet.models.TwoFaWalletAuthModel;
import com.paytmbank.bankmt.mtwallet.models.TwoFaWalletAuthUI;
import java.util.Calendar;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.RiskAnalysis.RiskExtendedInfo;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanPayDeeplinkConstants;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FjpcyPCD {
    public static final String aXYSYCVY;
    public static final FjpcyPCD eszJ2B0a = new FjpcyPCD();

    static {
        String simpleName = FjpcyPCD.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        aXYSYCVY = simpleName;
    }

    public static final Intent q1ORKN(Context context) {
        return new Intent();
    }

    public static final boolean qLLw0g(O1 o10) {
        return o10 != null && !TextUtils.isEmpty(o10.eszJ2B0a()) && o10.c1pvtY().a() && NUIvmoc.uYRSwDm(o10.eszJ2B0a()) > o10.c1pvtY().b();
    }

    public static final void zPJpxWz(p497q7.JmXmcSi jmXmcSi, Activity activity, View view) {
        jmXmcSi.cancel();
        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
        if (mTCommunicator == null || !mTCommunicator.isFromAppEvoke(activity)) {
            return;
        }
        activity.finish();
    }

    public final TwoFaWalletAuthModel aXYSYCVY(Activity mActivity, TwoFaPassCodeStatus twoFaPassCodeStatus, String str, String str2, C7hy1o walletPaymentType, String str3, HashMap map) {
        String strValueOf;
        String strValueOf2;
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(walletPaymentType, "walletPaymentType");
        BankMTInterface bankMTInterfaceEszJ2B0a = NUIvmoc.eszJ2B0a();
        if (bankMTInterfaceEszJ2B0a == null || !bankMTInterfaceEszJ2B0a.isStagingEnvironment()) {
            BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
            strValueOf = String.valueOf(mTCommunicator != null ? mTCommunicator.getStringFromGTM("bank_mt_p2p_2fa_client_id", "bank-oauth-wallet-prod") : null);
            BankMTInterface mTCommunicator2 = MTCommManager.getMTCommunicator();
            strValueOf2 = String.valueOf(mTCommunicator2 != null ? mTCommunicator2.getStringFromGTM("bank_mt_p2p_2fa_client_secret", "91c0060c-c43c-4a25-af88-4259996e864b") : null);
        } else {
            BankMTInterface mTCommunicator3 = MTCommManager.getMTCommunicator();
            strValueOf = String.valueOf(mTCommunicator3 != null ? mTCommunicator3.getStringFromGTM("bank_mt_p2p_2fa_client_id", "bank-oauth-wallet-prod") : null);
            BankMTInterface mTCommunicator4 = MTCommManager.getMTCommunicator();
            strValueOf2 = String.valueOf(mTCommunicator4 != null ? mTCommunicator4.getStringFromGTM("bank_mt_p2p_2fa_client_secret", "91c0060c-c43c-4a25-af88-4259996e864b") : null);
        }
        String str4 = strValueOf;
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(mActivity);
        Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "getSSOToken(...)");
        String strOsx7Pl0E = osx7Pl0E(str4, strValueOf2);
        C7hy1o c7hy1o = C7hy1o.P2M;
        int i10 = walletPaymentType == c7hy1o ? Kuh1mAB7.bank_mt_two_fa_wallet_title_p2m : Kuh1mAB7.bank_mt_two_fa_wallet_title_p2p;
        int i11 = walletPaymentType == c7hy1o ? Kuh1mAB7.bank_mt_two_fa_wallet_description_p2m : Kuh1mAB7.bank_mt_two_fa_wallet_description_p2p;
        String str5 = walletPaymentType == c7hy1o ? ScanPayDeeplinkConstants.FT_CASHIER_SHEET : "mt";
        String strB = (walletPaymentType == c7hy1o ? GJpNs6.MONEYTRANSFER_P2M : GJpNs6.MONEYTRANSFER_P2P).b();
        DeviceBindingConfig deviceBindingConfig = new DeviceBindingConfig(strB, str5, "PB_MONEY_TRANSFER");
        String string = mActivity.getString(i10, str2, str);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = mActivity.getString(i11);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new TwoFaWalletAuthModel(HUx1xD.WALLET_TXN.b(), str4, strZDWsfFRp, strOsx7Pl0E, strB, 1701, twoFaPassCodeStatus, true, new TwoFaWalletAuthUI(string, string2, true, true), deviceBindingConfig, str3, map);
    }

    public final String dUI84(String text, String insert, int i10) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(insert, "insert");
        String str = "";
        if (TextUtils.isEmpty(text)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(text.length() + (insert.length() * (text.length() / i10)) + 1);
        int i11 = 0;
        while (i11 < text.length()) {
            sb2.append(str);
            int i12 = i11 + i10;
            String strSubstring = text.substring(i11, (int) Math.min(i12, text.length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb2.append(strSubstring);
            i11 = i12;
            str = insert;
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (Exception unused) {
            return "-1";
        }
    }

    public final Point eszJ2B0a(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Intrinsics.checkNotNullExpressionValue(defaultDisplay, "getDefaultDisplay(...)");
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point;
    }

    public final String ivfTYNl(String text, int i10) {
        Intrinsics.checkNotNullParameter(text, "text");
        return TextUtils.isEmpty(text) ? "" : dUI84(text, " ", i10);
    }

    public final void jAM6dcNA(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        oZ7qYn(activity, activity.getResources().getString(Kuh1mAB7.bank_mt_no_connection), activity.getResources().getString(Kuh1mAB7.bank_mt_no_internet));
    }

    public final void mTWLV(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (RiskInformationController.aXYSYCVY().ivfTYNl() == null) {
            RiskInformationController.aXYSYCVY().rjljd6i(new RiskExtendedInfo());
        }
        RiskInformationController.aXYSYCVY().ivfTYNl().setTerminalType(SDKConstants.APP).setDeviceId(p497q7.Lx1jI.dhljW(context.getApplicationContext())).setAppVersion(p497q7.Lx1jI.aNB31q(context.getApplicationContext())).setVersionCode(eLbhX59K(context)).setOsType(SDKConstants.OS_TYPE).setScreenResolution(uYRSwDm(context)).setIsRooted(p497q7.Lx1jI.ygu2r()).setPhoneModel(p497q7.Lx1jI.zlPyDfl()).setDeviceManufacturer(p497q7.Lx1jI.oFBLnx7()).setDeviceLanguage(p497q7.Lx1jI.f4bPf(context)).setTimeZone(Calendar.getInstance().getTimeZone().getDisplayName(false, 0)).setClientIp(yxejkub(context)).setIsOfflineMerchant(true).setIsOnlineMerchant(false).setOperationOrigin("consumer app").setPaymentFlow("").setOperationType(SFConstants.PAYMENT).setFuzzyDeviceId(p497q7.Lx1jI.dhljW(context));
    }

    public final void oZ7qYn(final Activity activity, String str, String str2) {
        if (activity != null) {
            try {
                if (activity.isFinishing()) {
                    return;
                }
                if (str == null) {
                    str = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(activity);
                jmXmcSi.setTitle(str);
                jmXmcSi.zDWsfFRp(str2);
                jmXmcSi.eLbhX59K(-3, activity.getResources().getString(Kuh1mAB7.bank_mt_wallet_ok), new View.OnClickListener() { // from class: com.paytmbank.bankmt.Jgaqro
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        FjpcyPCD.zPJpxWz(jmXmcSi, activity, view);
                    }
                });
                jmXmcSi.setCancelable(true);
                if (activity.isFinishing()) {
                    return;
                }
                jmXmcSi.show();
            } catch (Exception e10) {
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e10.toString();
                }
            }
        }
    }

    public final String osx7Pl0E(String clientId, String str) {
        String strEszJ2B0a;
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        HashMap map = new HashMap();
        map.put("typ", "JWT");
        map.put("alg", "HS256");
        HashMap map2 = new HashMap();
        map2.put("client-id", clientId);
        map2.put("iss", "bos");
        try {
            strEszJ2B0a = B7jyquGm.eszJ2B0a(map, map2, "", str);
        } catch (Exception e10) {
            e10.getMessage();
            strEszJ2B0a = null;
        }
        return strEszJ2B0a == null ? "" : strEszJ2B0a;
    }

    public final Intent rJCQt16(Context context) {
        return new Intent(context, (Class<?>) BankMTPostPaymentActivity.class);
    }

    public final void rjljd6i(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipData clipDataNewPlainText = ClipData.newPlainText("Copied Text", str);
            Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
            ((ClipboardManager) systemService).setPrimaryClip(clipDataNewPlainText);
        } catch (Exception e10) {
            e10.toString();
        }
    }

    public final FOuNY uTIfLNK0(O1 walletPaymentModelForMT) {
        Intrinsics.checkNotNullParameter(walletPaymentModelForMT, "walletPaymentModelForMT");
        if (TextUtils.isEmpty(walletPaymentModelForMT.mK94T()) || TextUtils.isEmpty(walletPaymentModelForMT.eszJ2B0a())) {
            return FOuNY.NA;
        }
        if (walletPaymentModelForMT.eszJ2B0a() != null && walletPaymentModelForMT.mK94T() != null) {
            String strEszJ2B0a = walletPaymentModelForMT.eszJ2B0a();
            Intrinsics.checkNotNull(strEszJ2B0a);
            double d10 = Double.parseDouble(strEszJ2B0a);
            String strMK94T = walletPaymentModelForMT.mK94T();
            Intrinsics.checkNotNull(strMK94T);
            if (d10 > Double.parseDouble(strMK94T)) {
                return FOuNY.BALANCE_IN_SUFFICIENT;
            }
        }
        return FOuNY.BALANCE_SUFFICIENT;
    }

    public final String uYRSwDm(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Point pointEszJ2B0a = eszJ2B0a(activity);
        return pointEszJ2B0a.x + "x" + pointEszJ2B0a.y;
    }

    public final String yxejkub(Context context) {
        if (context != null) {
            try {
                Object systemService = context.getApplicationContext().getSystemService("wifi");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                return Formatter.formatIpAddress(((WifiManager) systemService).getConnectionInfo().getIpAddress());
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public final String zDWsfFRp(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (TextUtils.isEmpty(number) || number.length() <= 4) {
            return "Wallet linked to " + number;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("******");
        String strSubstring = number.substring(number.length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return "Wallet linked to " + ((Object) sb2) + strSubstring;
    }
}
