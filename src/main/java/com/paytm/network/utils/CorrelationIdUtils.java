package com.paytm.network.utils;

import android.content.Context;
import android.telephony.TelephonyManager;
import java.util.Calendar;
import p497q7.SFMiYa;
import p497q7.ZQB7k;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CorrelationIdUtils {
    private static final int MAX_VALUE_OF_2HexValue = 255;
    private static final int MAX_VALUE_OF_3HexValue = 4095;
    private static volatile int apiCallCount2HexSessionSeq = 1;
    private static volatile int apiCallCount3hexSeq = 0;
    private static boolean isFirstOnStartCall = true;

    private static synchronized String getApiCallCount2HexSessionSeq() {
        try {
            if (apiCallCount2HexSessionSeq >= 255) {
                apiCallCount2HexSessionSeq = 0;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return Integer.toHexString(apiCallCount2HexSessionSeq);
    }

    private static synchronized String getApiCallCount3hexSeq() {
        try {
            if (apiCallCount3hexSeq < MAX_VALUE_OF_3HexValue) {
                apiCallCount3hexSeq++;
            } else {
                apiCallCount3hexSeq = 0;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return Integer.toHexString(apiCallCount3hexSeq);
    }

    private static String getDeviceId(Context context) {
        return p497q7.LNd998w.hOK23P5(context, (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE));
    }

    public static synchronized String getXAppRid(Context context) {
        StringBuilder sb2;
        sb2 = new StringBuilder("");
        String deviceId = getDeviceId(context);
        if (deviceId == null) {
            deviceId = "";
        }
        sb2.append(deviceId);
        Calendar.getInstance();
        sb2.append(SFMiYa.COLON + ZQB7k.eszJ2B0a.ivfTYNl());
        sb2.append(SFMiYa.COLON + getApiCallCount2HexSessionSeq());
        sb2.append(SFMiYa.COLON + getApiCallCount3hexSeq());
        return sb2.toString();
    }

    public static synchronized void incrementSessionValue() {
        if (isFirstOnStartCall) {
            isFirstOnStartCall = false;
        } else {
            apiCallCount2HexSessionSeq++;
        }
    }
}
