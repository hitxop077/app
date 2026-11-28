package com.paytmbank.walletnew;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HIlq5 {
    public final Context aXYSYCVY;
    public final Context eszJ2B0a;

    public HIlq5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
        this.aXYSYCVY = context.getApplicationContext();
    }

    public final MwFCYRl aXYSYCVY(int i10, int i11, HQRREN hqrren, SKLHgO6 sKLHgO6) {
        String strSMxPLer = NaInibRC.rjljd6i().sMxPLer();
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        String bankSSOToken = PassbookHelper.getImplListener().getBankSSOToken();
        map.put("ssotoken", bankSSOToken != null ? com.paytmbank.walletnew.utilitycommon.XbU7b.eszJ2B0a.rjljd6i(bankSSOToken) : null);
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("count", i10);
            jSONObject2.put("startIndex", i11);
            jSONObject.put("request", jSONObject2);
            return new MwFCYRl(strSMxPLer, hqrren, sKLHgO6, new CkkwHOY(), null, map, jSONObject.toString(), PBCommonNetworkCall.MethodType.POST, PBCommonNetworkCall.VerticalId.PB_WALLET, PBCommonNetworkCall.UserFacing.SILENT, JO7H6w.class.getName());
        } catch (Exception unused) {
            return null;
        }
    }

    public final int dUI84(String str) {
        if (str == null) {
            return 0;
        }
        if (StringsKt.equals(str, UNtp9IIu.eszJ2B0a, true)) {
            return VxC6IxVA.wallet_pass_money_received;
        }
        if (StringsKt.equals(str, UNtp9IIu.aXYSYCVY, true)) {
            return VxC6IxVA.wallet_pass_money_sent;
        }
        return 0;
    }

    public final String eLbhX59K(String str) {
        String strMK94T = p497q7.Lx1jI.mK94T(str, "yyyy-MM-dd'T'HH:mm:ss", CJRConstants.TIME_FORMAT_PASSBOOK_ROW);
        Intrinsics.checkNotNullExpressionValue(strMK94T, "formatDate(...)");
        return strMK94T;
    }

    public final Bitmap eszJ2B0a() {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.eszJ2B0a.getResources(), VxC6IxVA.wallet_pass_car);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        Bitmap bitmapEszJ2B0a = MOQYNQe.eszJ2B0a.eszJ2B0a(bitmapDecodeResource, 5);
        Intrinsics.checkNotNull(bitmapEszJ2B0a);
        return bitmapEszJ2B0a;
    }

    public final Context ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final String oZ7qYn() {
        String string = this.eszJ2B0a.getResources().getString(KOcix7AQ.wallet_passbook_error);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String osx7Pl0E(String str) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = this.eszJ2B0a.getResources().getString(KOcix7AQ.wallet_passbook_paid_at);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public final String rjljd6i() {
        String string = this.eszJ2B0a.getResources().getString(KOcix7AQ.wallet_passbook_toll);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String zDWsfFRp(String str, String str2) {
        String string = this.eszJ2B0a.getResources().getString(KOcix7AQ.wallet_passbook_recharge_rs);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (str2 == null) {
            return string;
        }
        if (StringsKt.equals(str2, UNtp9IIu.eszJ2B0a, true)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str3 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return " + " + str3;
        }
        if (!StringsKt.equals(str2, UNtp9IIu.aXYSYCVY, true)) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str4 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            return str4;
        }
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str5 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        return " - " + str5;
    }

    public final String zPJpxWz(String str) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = this.eszJ2B0a.getResources().getString(KOcix7AQ.wallet_passbook_veh_reg_no);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }
}
