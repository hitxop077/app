package com.paytmbank.upgradeKyc.utils;

import com.paytmbank.upgradeKyc.AAnYcst;
import java.net.URLEncoder;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class DeeplinkManager {
    public static String deeplinkSchemaName() {
        return AAnYcst.eszJ2B0a.zDWsfFRp();
    }

    public static String getAddAadhaarDeeplink(String str, String str2, boolean z10) {
        return deeplinkSchemaName() + "add_aadhaar?call_back_url" + SFMiYa.EQUAL_TO + URLEncoder.encode(str, "UTF-8") + "&vertical" + SFMiYa.EQUAL_TO + str2 + "&dbt_consent" + SFMiYa.EQUAL_TO + z10;
    }

    public static String getAddPanDeeplink(String str, String str2, boolean z10) {
        return deeplinkSchemaName() + "add_pan?call_back_url" + SFMiYa.EQUAL_TO + URLEncoder.encode(str, "UTF-8") + "&vertical" + SFMiYa.EQUAL_TO + str2 + "&form_60" + SFMiYa.EQUAL_TO + z10;
    }

    public static String getUpgradeKycDeeplink(String str, String str2, boolean z10, boolean z11) {
        return deeplinkSchemaName() + "upgrade_wallet?call_back_url" + SFMiYa.EQUAL_TO + URLEncoder.encode(str, "UTF-8") + "&vertical" + SFMiYa.EQUAL_TO + str2 + "&aadhaar_otp" + SFMiYa.EQUAL_TO + z10 + "&non_aadhaar" + SFMiYa.EQUAL_TO + z11;
    }
}
