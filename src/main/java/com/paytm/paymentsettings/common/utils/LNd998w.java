package com.paytm.paymentsettings.common.utils;

import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.provider.Settings;
import android.util.TypedValue;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class LNd998w {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public MY3jR() {
        }

        public final String aXYSYCVY(String bankCode) {
            Intrinsics.checkParameterIsNotNull(bankCode, "bankCode");
            switch (bankCode.hashCode()) {
                case 79364:
                    return bankCode.equals("PNB") ? "Punjab National Bank" : "";
                case 81882:
                    return bankCode.equals("SBI") ? "State Bank of India" : "";
                case 2023329:
                    return bankCode.equals("AXIS") ? "AXIS Bank" : "";
                case 2212537:
                    return bankCode.equals("HDFC") ? "HDFC Bank" : "";
                case 2398226:
                    return bankCode.equals("NKMB") ? "Kotak Mahindra Bank" : "";
                case 69485333:
                    return bankCode.equals("ICICI") ? "ICICI Bank" : "";
                default:
                    return "";
            }
        }

        public final String eLbhX59K(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_PHONE_STATE") != 0) {
                return "";
            }
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            return string == null ? "2k3k4k34k3k" : string;
        }

        public final int eszJ2B0a(Context context, int i10) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            return (int) TypedValue.applyDimension(1, i10, resources.getDisplayMetrics());
        }

        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String zDWsfFRp(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            try {
                Object systemService = context.getSystemService("connectivity");
                if (systemService == null) {
                    throw new TypeCastException("null cannot be cast to non-null type android.net.ConnectivityManager");
                }
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    if (activeNetworkInfo.getType() == 1) {
                        return "WIFI";
                    }
                    if (activeNetworkInfo.getType() == 0) {
                        switch (activeNetworkInfo.getSubtype()) {
                            case 1:
                            case 2:
                            case 4:
                            case 7:
                            case 11:
                                return "2G";
                            case 3:
                            case 5:
                            case 6:
                            case 8:
                            case 9:
                            case 10:
                            case 12:
                            case 14:
                            case 15:
                                return "3G";
                            case 13:
                                return HKdYpEQOaC.jhPRBwjCCraDx;
                            default:
                                return null;
                        }
                    }
                }
                return null;
            } catch (Exception e10) {
                AAnYcst.eszJ2B0a(e10);
                return null;
            }
        }
    }
}
