package com.paytmbank.oauth.utils;

import Ac.HicDZW;
import C8.RFQ3AA8;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telephony.SmsManager;
import com.paytm.utility.permission.VVpVRy;
import com.paytmbank.oauth.OauthModule;
import com.paytmbank.oauth.utils.OauthSmsManager;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class OauthSmsManager {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public final p707x8.MY3jR aXYSYCVY;
    public BroadcastReceiver dUI84;
    public boolean eLbhX59K;
    public final Context eszJ2B0a;
    public int ivfTYNl;
    public BroadcastReceiver osx7Pl0E;
    public Handler zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OauthSmsManager eszJ2B0a(Context context, p707x8.MY3jR iSmsSendListener) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(iSmsSendListener, "iSmsSendListener");
            return new OauthSmsManager(context, iSmsSendListener);
        }

        public MY3jR() {
        }
    }

    public OauthSmsManager(Context context, p707x8.MY3jR iSmsSendListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iSmsSendListener, "iSmsSendListener");
        this.eszJ2B0a = context;
        this.aXYSYCVY = iSmsSendListener;
        this.osx7Pl0E = new BroadcastReceiver() { // from class: com.paytmbank.oauth.utils.OauthSmsManager$smsSentReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                int unused = this.eszJ2B0a.ivfTYNl;
                getResultCode();
                Objects.toString(intent);
                RFQ3AA8.aXYSYCVY(RFQ3AA8.eszJ2B0a, "resultCode [" + getResultCode() + "] | smsSentBroadcastCount [" + this.eszJ2B0a.ivfTYNl + "]", null, null, "OauthSmsManager | smsSentReceiver", 6, null);
                int resultCode = getResultCode();
                if (resultCode == -1) {
                    int unused2 = this.eszJ2B0a.ivfTYNl;
                    return;
                }
                if (resultCode == 1) {
                    this.eszJ2B0a.aXYSYCVY.mTWLV("RESULT_ERROR_GENERIC_FAILURE");
                    return;
                }
                if (resultCode == 2) {
                    this.eszJ2B0a.aXYSYCVY.mTWLV("RESULT_ERROR_RADIO_OFF");
                    return;
                }
                if (resultCode == 3) {
                    this.eszJ2B0a.aXYSYCVY.mTWLV("RESULT_ERROR_NULL_PDU");
                    return;
                }
                if (resultCode == 4) {
                    this.eszJ2B0a.aXYSYCVY.mTWLV("RESULT_ERROR_NO_SERVICE");
                    return;
                }
                if (resultCode == 5) {
                    this.eszJ2B0a.aXYSYCVY.mTWLV("RESULT_ERROR_LIMIT_EXCEEDED");
                    return;
                }
                if (resultCode == 7) {
                    this.eszJ2B0a.aXYSYCVY.mTWLV("RESULT_ERROR_SHORT_CODE_NOT_ALLOWED");
                    return;
                }
                if (resultCode == 8) {
                    this.eszJ2B0a.aXYSYCVY.mTWLV("RESULT_ERROR_SHORT_CODE_NEVER_ALLOWED");
                    return;
                }
                this.eszJ2B0a.aXYSYCVY.mTWLV("UNKNOWN : errorCode : " + getResultCode());
            }
        };
        this.dUI84 = new BroadcastReceiver() { // from class: com.paytmbank.oauth.utils.OauthSmsManager$smsDeliveredReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                RFQ3AA8.aXYSYCVY(RFQ3AA8.eszJ2B0a, "resultCode [" + getResultCode() + "] | smsSentBroadcastCount [" + this.eszJ2B0a.ivfTYNl + "] ", null, null, "OauthSmsManager | smsDeliveredReceiver", 6, null);
                if (getResultCode() == -1) {
                    int unused = this.eszJ2B0a.ivfTYNl;
                    this.eszJ2B0a.aXYSYCVY.ceTXybVl();
                } else {
                    this.eszJ2B0a.aXYSYCVY.mTWLV("UNKNOWN : errorCode : " + getResultCode());
                }
                this.eszJ2B0a.ivfTYNl++;
                if (this.eszJ2B0a.ivfTYNl >= 1) {
                    OauthSmsManager oauthSmsManager = this.eszJ2B0a;
                    oauthSmsManager.q1ORKN(oauthSmsManager.eszJ2B0a);
                }
            }
        };
    }

    public static /* synthetic */ void oZ7qYn(OauthSmsManager oauthSmsManager, int i10, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str3 = null;
        }
        oauthSmsManager.dUI84(i10, str, str2, str3);
    }

    public static final void zPJpxWz(String str, Context context, int i10, String str2, String str3, PendingIntent pendingIntent, PendingIntent pendingIntent2, OauthSmsManager oauthSmsManager) {
        SmsManager smsManagerForSubscriptionId;
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                Object systemService = context.getSystemService((Class<Object>) SmsManager.class);
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.SmsManager");
                smsManagerForSubscriptionId = ((SmsManager) systemService).createForSubscriptionId(i10);
                Intrinsics.checkNotNull(smsManagerForSubscriptionId);
            } else {
                smsManagerForSubscriptionId = SmsManager.getSmsManagerForSubscriptionId(i10);
                Intrinsics.checkNotNullExpressionValue(smsManagerForSubscriptionId, "getSmsManagerForSubscriptionId(...)");
            }
            SmsManager smsManager = smsManagerForSubscriptionId;
            if (str2 == null || str2.length() == 0) {
                str2 = null;
            }
            smsManager.sendTextMessage(str, str2, str3, pendingIntent, pendingIntent2);
            System.currentTimeMillis();
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
            e10.printStackTrace();
            String localizedMessage = e10.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "UNKNOWN";
            }
            String localizedMessage2 = e10.getLocalizedMessage();
            if (localizedMessage2 == null || localizedMessage2.length() == 0) {
                localizedMessage = e10.toString();
            }
            oauthSmsManager.aXYSYCVY.mTWLV(localizedMessage);
        }
    }

    public final void dUI84(int i10, String smsText, String vmn, String str) {
        Intrinsics.checkNotNullParameter(smsText, "smsText");
        Intrinsics.checkNotNullParameter(vmn, "vmn");
        PendingIntent broadcast = PendingIntent.getBroadcast(this.eszJ2B0a, 0, new Intent("SMS_SENT"), 67108864);
        PendingIntent broadcast2 = PendingIntent.getBroadcast(this.eszJ2B0a, 0, new Intent("SMS_DELIVERED"), 67108864);
        fc6oya3h.RFQ3AA8.uYRSwDm(this.eszJ2B0a, this.osx7Pl0E, new IntentFilter("SMS_SENT"), 2);
        fc6oya3h.RFQ3AA8.uYRSwDm(this.eszJ2B0a, this.dUI84, new IntentFilter("SMS_DELIVERED"), 2);
        rjljd6i(this.eszJ2B0a, i10, vmn, smsText, broadcast, broadcast2, str);
    }

    public final String ivfTYNl(List list) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = list.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            int i11 = i10 + 1;
            String str = (String) it2.next();
            sb2.append("'");
            if (!StringsKt.contains$default((CharSequence) str, (CharSequence) "+91", false, 2, (Object) null)) {
                str = "+91" + str;
            }
            sb2.append(str);
            sb2.append("'");
            if (i10 != list.size() - 1) {
                sb2.append(",");
            }
            i10 = i11;
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void osx7Pl0E() {
        Handler handler = this.zDWsfFRp;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.zDWsfFRp = null;
    }

    public final void q1ORKN(Context context) {
        BroadcastReceiver broadcastReceiver = this.osx7Pl0E;
        if (broadcastReceiver != null) {
            if (context != null) {
                try {
                    context.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException e10) {
                    e10.printStackTrace();
                }
            }
            this.osx7Pl0E = null;
        }
        BroadcastReceiver broadcastReceiver2 = this.dUI84;
        if (broadcastReceiver2 != null) {
            if (context != null) {
                try {
                    context.unregisterReceiver(broadcastReceiver2);
                } catch (IllegalArgumentException e11) {
                    e11.printStackTrace();
                }
            }
            this.dUI84 = null;
        }
    }

    public final void qLLw0g(boolean z10) {
        this.eLbhX59K = z10;
    }

    public final void rjljd6i(final Context context, final int i10, String str, final String str2, final PendingIntent pendingIntent, final PendingIntent pendingIntent2, final String str3) {
        final String str4 = "+91" + str;
        if (this.zDWsfFRp == null) {
            this.zDWsfFRp = new Handler(Looper.getMainLooper());
        }
        Handler handler = this.zDWsfFRp;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: C8.HicDZW
                @Override // java.lang.Runnable
                public final void run() {
                    OauthSmsManager.zPJpxWz(str4, context, i10, str3, str2, pendingIntent, pendingIntent2, this);
                }
            }, 0L);
        }
    }

    public final void uTIfLNK0(long j10, List vmns, String smsText, Function2 callback) {
        Intrinsics.checkNotNullParameter(vmns, "vmns");
        Intrinsics.checkNotNullParameter(smsText, "smsText");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context applicationContext = OauthModule.getOathDataProvider().getApplicationContext();
        if (!VVpVRy.eLbhX59K(applicationContext, "android.permission.READ_SMS")) {
            callback.invoke(Boolean.FALSE, "READ_SMS permission not available");
            return;
        }
        String[] strArr = {"address", "date", ScanNPayPaymentsConstants.BODY};
        String strIvfTYNl = ivfTYNl(vmns);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        Cursor cursorQuery = contentResolver != null ? contentResolver.query(Uri.parse("content://sms/sent"), strArr, "address IN (" + strIvfTYNl + ") AND date > ? ", new String[]{String.valueOf(j10)}, "date DESC LIMIT 6") : null;
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            callback.invoke(Boolean.FALSE, "data not accessible");
            return;
        }
        do {
            int columnCount = cursorQuery.getColumnCount();
            String str = "";
            for (int i10 = 0; i10 < columnCount; i10++) {
                str = str + " " + cursorQuery.getColumnName(i10) + SFMiYa.COLON + cursorQuery.getString(i10);
            }
            int columnIndex = cursorQuery.getColumnIndex(ScanNPayPaymentsConstants.BODY);
            if (columnIndex < 0) {
                callback.invoke(Boolean.FALSE, "Body data not present");
                return;
            } else if (cursorQuery.getString(columnIndex).equals(smsText)) {
                callback.invoke(Boolean.TRUE, "");
                return;
            }
        } while (cursorQuery.moveToNext());
        if (cursorQuery.moveToNext()) {
            return;
        }
        cursorQuery.close();
        callback.invoke(Boolean.FALSE, "Data not present");
    }
}
