package net.one97.paytm.oauth.utils;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Telephony;
import android.telephony.SmsManager;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class SmsOtpUtils {
    public static BroadcastReceiver aXYSYCVY;
    public static BroadcastReceiver eLbhX59K;
    public static boolean ivfTYNl;
    public static Handler osx7Pl0E;
    public static Intent zDWsfFRp;
    public static final SmsOtpUtils eszJ2B0a = new SmsOtpUtils();
    public static final Regex dUI84 = new Regex("(?<!\\d)\\d{6}(?!\\d)");
    public static final String oZ7qYn = "SMS_SENT";
    public static final String rjljd6i = "SMS_DELIVERED";
    public static final String zPJpxWz = "SmsOtpUtils";
    public static final int qLLw0g = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        GOOGLE,
        PERMISSION;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }
    }

    public static final Unit eTQUrp(String str, Void r11) {
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("start_sms_retriever", "receive_sms_" + str, "SUCCESS", (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void gA0EO(SmsOtpUtils smsOtpUtils, Context context, OtpSmsRetrieveBroadcastReceiver otpSmsRetrieveBroadcastReceiver, String str, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = "";
        }
        smsOtpUtils.jdF33N(context, otpSmsRetrieveBroadcastReceiver, str);
    }

    public static /* synthetic */ void mK94T(SmsOtpUtils smsOtpUtils, Context context, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        smsOtpUtils.eImdmIyv(context, str);
    }

    public static final void n84TFkA9(String str, int i10, String str2, String str3, PendingIntent pendingIntent, PendingIntent pendingIntent2, String str4, p445og.LNd998w lNd998w) {
        try {
            SmsManager.getSmsManagerForSubscriptionId(i10).sendTextMessage(str2, (str == null || str.length() == 0) ? null : str, str3, pendingIntent, pendingIntent2);
            System.currentTimeMillis();
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sms_initiated", "send_sms", "subscriptionId=" + i10 + ", VMN=" + str4 + " smscNumber=" + str, (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            e10.getMessage();
            p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            n1vNRFSdUTIfLNK0.logHawEyeEvent(new p475pg.Gyx10a("sms_initiation_failed", "send_sms", message, "smscNumber=" + str, (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
            String localizedMessage = e10.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "UNKNOWN";
            }
            String localizedMessage2 = e10.getLocalizedMessage();
            if (localizedMessage2 == null || localizedMessage2.length() == 0) {
                localizedMessage = e10.toString();
            }
            lNd998w.mTWLV(localizedMessage);
        }
    }

    public static final void nyeBEo(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static /* synthetic */ OtpSmsRetrieveBroadcastReceiver rJCQt16(SmsOtpUtils smsOtpUtils, Context context, OtpSmsRetrieveBroadcastReceiver.MY3jR mY3jR, boolean z10, String str, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i10 & 16) != 0) {
            z11 = true;
        }
        return smsOtpUtils.mTWLV(context, mY3jR, z12, str2, z11);
    }

    public static /* synthetic */ void sMxPLer(SmsOtpUtils smsOtpUtils, int i10, String str, String str2, PendingIntent pendingIntent, p445og.LNd998w lNd998w, long j10, String str3, PendingIntent pendingIntent2, int i11, Object obj) {
        if ((i11 & 64) != 0) {
            str3 = null;
        }
        if ((i11 & 128) != 0) {
            pendingIntent2 = null;
        }
        smsOtpUtils.bsO5Vo(i10, str, str2, pendingIntent, lNd998w, j10, str3, pendingIntent2);
    }

    public static final void wtGiK9b(String str, Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("start_sms_retriever", "receive_sms_" + str, "FAILURE : " + e10.getMessage(), (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
        e10.getMessage();
    }

    public static /* synthetic */ String zPJpxWz(SmsOtpUtils smsOtpUtils, Context context, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        return smsOtpUtils.rjljd6i(context, str, str2);
    }

    public final void bsO5Vo(final int i10, final String number, final String smsText, final PendingIntent pendingIntent, final p445og.LNd998w listener, long j10, final String str, final PendingIntent pendingIntent2) {
        Intrinsics.checkNotNullParameter(number, "number");
        Intrinsics.checkNotNullParameter(smsText, "smsText");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final String str2 = "+91" + number;
        if (osx7Pl0E == null) {
            osx7Pl0E = new Handler(Looper.getMainLooper());
        }
        Handler handler = osx7Pl0E;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: net.one97.paytm.oauth.utils.PNhZ1c
                @Override // java.lang.Runnable
                public final void run() {
                    SmsOtpUtils.n84TFkA9(str, i10, str2, smsText, pendingIntent, pendingIntent2, number, listener);
                }
            }, j10);
        }
    }

    public final int c1pvtY() {
        return Build.VERSION.SDK_INT >= 33 ? 4 : 2;
    }

    public final Regex dUI84() {
        return dUI84;
    }

    public final void eImdmIyv(Context context, final String screenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        oflgh.RFQ3AA8 rfq3aa8AXYSYCVY = oflgh.AAnYcst.aXYSYCVY(context);
        Intrinsics.checkNotNullExpressionValue(rfq3aa8AXYSYCVY, "getClient(...)");
        Task taskZ3luKc = rfq3aa8AXYSYCVY.z3luKc();
        Intrinsics.checkNotNullExpressionValue(taskZ3luKc, "startSmsRetriever(...)");
        final Function1 function1 = new Function1() { // from class: net.one97.paytm.oauth.utils.D4KLUvX
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SmsOtpUtils.eTQUrp(screenName, (Void) obj);
            }
        };
        taskZ3luKc.oZ7qYn(new OnSuccessListener() { // from class: net.one97.paytm.oauth.utils.KpPYc30
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                SmsOtpUtils.nyeBEo(function1, obj);
            }
        });
        taskZ3luKc.ivfTYNl(new OnFailureListener() { // from class: net.one97.paytm.oauth.utils.FtRxP0tp
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                SmsOtpUtils.wtGiK9b(screenName, exc);
            }
        });
    }

    public final void fk0tr(Context context) {
        BroadcastReceiver broadcastReceiver = aXYSYCVY;
        if (broadcastReceiver != null) {
            if (context != null) {
                try {
                    context.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException e10) {
                    e10.getMessage();
                }
            }
            aXYSYCVY = null;
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sms_sent_receiver_unregistered", "send_sms", "SMS Sent Receiver unregistered", (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x018b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0192  */
    public final void ivfTYNl(long j10, long j11, boolean z10, Function5 autoReadPollingResponse) {
        String str;
        String value;
        Intrinsics.checkNotNullParameter(autoReadPollingResponse, "autoReadPollingResponse");
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        Long l10 = 0L;
        if (!com.paytm.utility.permission.VVpVRy.eLbhX59K(applicationContext, "android.permission.READ_SMS")) {
            autoReadPollingResponse.invoke(null, "READ_SMS permission not available", "", "", l10);
            return;
        }
        String[] strArr = {"address", "date", ScanNPayPaymentsConstants.BODY};
        try {
            ContentResolver contentResolver = applicationContext.getContentResolver();
            Cursor cursorQuery = contentResolver != null ? contentResolver.query(Telephony.Sms.Inbox.CONTENT_URI, strArr, "date >= ? AND date <= ? ", new String[]{String.valueOf(j10), String.valueOf(j10 + (((long) 1000) * j11))}, "date DESC LIMIT 6") : null;
            try {
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    autoReadPollingResponse.invoke(null, "Data not accessible", "", "", l10);
                    return;
                }
                do {
                    int columnIndex = cursorQuery.getColumnIndex(ScanNPayPaymentsConstants.BODY);
                    int columnIndex2 = cursorQuery.getColumnIndex("address");
                    if (columnIndex < 0 || columnIndex2 < 0) {
                        autoReadPollingResponse.invoke(null, "Body or address data not present", "", "", l10);
                        cursorQuery.close();
                        return;
                    }
                    String string = cursorQuery.getString(columnIndex2);
                    try {
                        if (q1ORKN(string)) {
                            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sms_polling_in_progress", "receive_sms", "Sender Id : " + string, (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                            String string2 = cursorQuery.getString(columnIndex);
                            String string3 = cursorQuery.getString(columnIndex2);
                            Regex regex = dUI84;
                            Intrinsics.checkNotNull(string2);
                            MatchResult matchResultFind$default = Regex.find$default(regex, string2, 0, 2, null);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (matchResultFind$default == null || (value = matchResultFind$default.getValue()) == null) {
                                value = "";
                            }
                            Intrinsics.checkNotNull(string3);
                            autoReadPollingResponse.invoke(value, "", string2, string3, Long.valueOf(jCurrentTimeMillis));
                            cursorQuery.close();
                            return;
                        }
                        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sms_polling_in_progress", "receive_sms", "Sender Id not valid : " + string, (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                    } catch (SQLiteException e10) {
                        e = e10;
                    } catch (SecurityException e11) {
                        e = e11;
                        l10 = l10;
                        String message = e.getMessage();
                        str = message != null ? message : "";
                        if (str.length() == 0) {
                            str = "Security exception occurred";
                        }
                        autoReadPollingResponse.invoke(null, str, "", "", l10);
                        Ac.HicDZW.zDWsfFRp(e);
                        return;
                    }
                } while (cursorQuery.moveToNext());
                if (cursorQuery.moveToNext()) {
                    return;
                }
                cursorQuery.close();
                autoReadPollingResponse.invoke(null, "Data not present", "", "", l10);
                return;
            } catch (SQLiteException e12) {
                e = e12;
            } catch (SecurityException e13) {
                e = e13;
                String message2 = e.getMessage();
                if (message2 != null) {
                }
                if (str.length() == 0) {
                    str = "Security exception occurred";
                }
                autoReadPollingResponse.invoke(null, str, "", "", l10);
                Ac.HicDZW.zDWsfFRp(e);
                return;
            }
        } catch (SQLiteException e14) {
            e = e14;
        } catch (SecurityException e15) {
            e = e15;
        }
        l10 = l10;
        String message3 = e.getMessage();
        str = message3 != null ? message3 : "";
        if (str.length() == 0) {
            str = "SQLite exception occurred";
        }
        autoReadPollingResponse.invoke(null, str, "", "", l10);
        Ac.HicDZW.zDWsfFRp(e);
    }

    public final void jAM6dcNA(Context context, BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver == null) {
            return;
        }
        try {
            context.unregisterReceiver(broadcastReceiver);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void jdF33N(Context context, OtpSmsRetrieveBroadcastReceiver otpSmsRetrieveBroadcastReceiver, String screenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (otpSmsRetrieveBroadcastReceiver != null) {
            try {
                OtpSmsRetrieveBroadcastReceiver otpSmsRetrieveBroadcastReceiverAXYSYCVY = otpSmsRetrieveBroadcastReceiver.getCompanionPermissionReceiver();
                if (otpSmsRetrieveBroadcastReceiverAXYSYCVY != null) {
                    otpSmsRetrieveBroadcastReceiverAXYSYCVY.dUI84(null);
                }
                SmsOtpUtils smsOtpUtils = eszJ2B0a;
                smsOtpUtils.jAM6dcNA(context, otpSmsRetrieveBroadcastReceiver.getCompanionPermissionReceiver());
                otpSmsRetrieveBroadcastReceiver.osx7Pl0E(null);
                otpSmsRetrieveBroadcastReceiver.dUI84(null);
                smsOtpUtils.jAM6dcNA(context, otpSmsRetrieveBroadcastReceiver);
                OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sms_receiver_unregistered", "receive_sms_" + screenName, "", (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
            } catch (Exception e10) {
                e10.getMessage();
                e10.getMessage();
                OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sms_receiver_unregistered", "receive_sms_" + screenName, e10.toString(), (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
            }
        }
    }

    public final OtpSmsRetrieveBroadcastReceiver mTWLV(Context context, OtpSmsRetrieveBroadcastReceiver.MY3jR listener, boolean z10, String screenName, boolean z11) {
        OtpSmsRetrieveBroadcastReceiver otpSmsRetrieveBroadcastReceiver;
        OtpSmsRetrieveBroadcastReceiver otpSmsRetrieveBroadcastReceiver2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        try {
            otpSmsRetrieveBroadcastReceiver = new OtpSmsRetrieveBroadcastReceiver();
            try {
                otpSmsRetrieveBroadcastReceiver.dUI84(listener);
                otpSmsRetrieveBroadcastReceiver.oZ7qYn(screenName);
                boolean z12 = p261ig.LNd998w.bsO5Vo().fJF5ikJ() && z10;
                IntentFilter intentFilter = new IntentFilter("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 26) {
                    fc6oya3h.RFQ3AA8.yxejkub(context, otpSmsRetrieveBroadcastReceiver, intentFilter, "com.google.android.gms.auth.api.phone.permission.SEND", null, 2);
                    otpSmsRetrieveBroadcastReceiver2 = otpSmsRetrieveBroadcastReceiver;
                } else {
                    otpSmsRetrieveBroadcastReceiver2 = otpSmsRetrieveBroadcastReceiver;
                    try {
                        context.registerReceiver(otpSmsRetrieveBroadcastReceiver2, intentFilter, "com.google.android.gms.auth.api.phone.permission.SEND", null);
                    } catch (Exception e10) {
                        e = e10;
                        otpSmsRetrieveBroadcastReceiver = otpSmsRetrieveBroadcastReceiver2;
                        if (otpSmsRetrieveBroadcastReceiver != null) {
                            eszJ2B0a.rtsRj(context, otpSmsRetrieveBroadcastReceiver);
                        }
                        e.getMessage();
                        e.getMessage();
                        p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
                        String str = "receive_sms_" + screenName;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        n1vNRFSdUTIfLNK0.logHawEyeEvent(new p475pg.Gyx10a("sms_receiver_registered", str, "", message, (String) null, 0, (String) null, 112, (DefaultConstructorMarker) null));
                        return null;
                    }
                }
                if (z12) {
                    OtpSmsRetrieveBroadcastReceiver otpSmsRetrieveBroadcastReceiver3 = new OtpSmsRetrieveBroadcastReceiver();
                    otpSmsRetrieveBroadcastReceiver3.dUI84(listener);
                    otpSmsRetrieveBroadcastReceiver3.oZ7qYn(screenName);
                    IntentFilter intentFilter2 = new IntentFilter("android.provider.Telephony.SMS_RECEIVED");
                    if (i10 >= 26) {
                        fc6oya3h.RFQ3AA8.yxejkub(context, otpSmsRetrieveBroadcastReceiver3, intentFilter2, "android.permission.RECEIVE_SMS", null, 2);
                    } else {
                        context.registerReceiver(otpSmsRetrieveBroadcastReceiver3, intentFilter2, "android.permission.RECEIVE_SMS", null);
                    }
                    otpSmsRetrieveBroadcastReceiver2.osx7Pl0E(otpSmsRetrieveBroadcastReceiver3);
                }
                OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sms_receiver_registered", "receive_sms_" + screenName, "", (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                return otpSmsRetrieveBroadcastReceiver2;
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Exception e12) {
            e = e12;
            otpSmsRetrieveBroadcastReceiver = null;
        }
    }

    public final String oZ7qYn(List list) {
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

    public final void osx7Pl0E(Map filters, String tableType, Function2 callback) {
        String string;
        boolean z10 = true;
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(tableType, "tableType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Uri uriQLLw0g = qLLw0g(tableType);
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : filters.entrySet()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry = (Map.Entry) obj;
            if (i10 > 0) {
                sb2.append(" AND ");
            }
            sb2.append(entry.getKey() + "=?");
            arrayList.add(entry.getValue());
            i10 = i11;
        }
        try {
            Cursor cursorQuery = applicationContext.getContentResolver().query(uriQLLw0g, null, sb2.length() == 0 ? null : sb2.toString(), arrayList.isEmpty() ? null : (String[]) arrayList.toArray(new String[0]), null);
            JSONArray jSONArray = new JSONArray();
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        int columnCount = cursorQuery.getColumnCount();
                        for (int i12 = 0; i12 < columnCount; i12++) {
                            String columnName = cursorQuery.getColumnName(i12);
                            try {
                                string = cursorQuery.getString(i12);
                            } catch (Exception unused) {
                                string = null;
                            }
                            jSONObject.put(columnName, string);
                        }
                        jSONArray.put(jSONObject);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            CloseableKt.closeFinally(cursorQuery, th2);
                            throw th3;
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, null);
            }
            if (jSONArray.length() <= 0) {
                z10 = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z10);
            String string2 = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            callback.invoke(boolValueOf, string2);
        } catch (SQLiteException e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            callback.invoke(Boolean.FALSE, "SQLiteException");
        } catch (SecurityException e11) {
            Ac.HicDZW.zDWsfFRp(e11);
            callback.invoke(Boolean.FALSE, "SecurityException");
        } catch (Exception e12) {
            Ac.HicDZW.zDWsfFRp(e12);
            Boolean bool = Boolean.FALSE;
            String message = e12.getMessage();
            if (message == null) {
                message = e12.getClass().getSimpleName();
            }
            callback.invoke(bool, "Exception: " + message);
        }
    }

    public final void oyaOvpOs(final Context context, int i10, String str, final p445og.LNd998w listener, final List vmnList, int i11, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        String smsText = str;
        Intrinsics.checkNotNullParameter(smsText, "smsText");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(vmnList, "vmnList");
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final String str3 = oZ7qYn + "_" + UUID.randomUUID();
        Intent intent = new Intent(str3);
        intent.setPackage(context.getPackageName());
        intent.putExtra("oauth_sms_sent_token", string);
        zDWsfFRp = intent;
        int i12 = 0;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 67108864);
        final Ref.IntRef intRef = new Ref.IntRef();
        aXYSYCVY = new BroadcastReceiver() { // from class: net.one97.paytm.oauth.utils.SmsOtpUtils$sendDirectSMS$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context arg0, Intent arg1) {
                if (Intrinsics.areEqual(arg1 != null ? arg1.getStringExtra("oauth_sms_sent_token") : null, string)) {
                    if (StringsKt.equals$default(arg1 != null ? arg1.getAction() : null, str3, false, 2, null)) {
                        int i13 = intRef.element;
                        Objects.toString(arg1);
                        int resultCode = getResultCode();
                        if (resultCode == -1) {
                            int i14 = intRef.element;
                            listener.ceTXybVl();
                            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sms_sent", "send_sms", "SMS Success:" + (intRef.element + 1), (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                        } else if (resultCode == 1) {
                            listener.mTWLV("RESULT_ERROR_GENERIC_FAILURE");
                            String stringExtra = arg1 != null ? arg1.getStringExtra("errorCode") : null;
                            if (stringExtra != null) {
                                OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("RESULT_ERROR_GENERIC_FAILURE", "/login_signup", "RESULT_ERROR_GENERIC_FAILURE " + stringExtra, (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                            }
                        } else if (resultCode == 2) {
                            listener.mTWLV("RESULT_ERROR_RADIO_OFF");
                        } else if (resultCode == 3) {
                            listener.mTWLV("RESULT_ERROR_NULL_PDU");
                        } else if (resultCode == 4) {
                            listener.mTWLV("RESULT_ERROR_NO_SERVICE");
                        } else if (resultCode == 5) {
                            listener.mTWLV("RESULT_ERROR_LIMIT_EXCEEDED");
                        } else if (resultCode == 7) {
                            listener.mTWLV("RESULT_ERROR_SHORT_CODE_NOT_ALLOWED");
                        } else if (resultCode != 8) {
                            listener.mTWLV("UNKNOWN : errorCode : " + getResultCode());
                        } else {
                            listener.mTWLV("RESULT_ERROR_SHORT_CODE_NEVER_ALLOWED");
                        }
                        Ref.IntRef intRef2 = intRef;
                        int i15 = intRef2.element + 1;
                        intRef2.element = i15;
                        if (i15 >= vmnList.size()) {
                            SmsOtpUtils.eszJ2B0a.fk0tr(context);
                        }
                    }
                }
            }
        };
        PendingIntent pendingIntent = null;
        if (Build.VERSION.SDK_INT >= 26) {
            fc6oya3h.RFQ3AA8.yxejkub(context, aXYSYCVY, new IntentFilter(str3), "android.permission.SEND_SMS", null, c1pvtY());
        } else {
            context.registerReceiver(aXYSYCVY, new IntentFilter(str3), "android.permission.SEND_SMS", null);
        }
        List list = vmnList;
        if (!list.isEmpty()) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            pendingIntent = (PendingIntent) yxejkub(applicationContext, vmnList.size()).component1();
        }
        PendingIntent pendingIntent2 = pendingIntent;
        Iterator it2 = vmnList.iterator();
        long j10 = 0;
        while (it2.hasNext()) {
            int i13 = i12 + 1;
            String str4 = (String) it2.next();
            if (i12 > 1) {
                break;
            }
            PendingIntent pendingIntent3 = broadcast;
            bsO5Vo(i10, str4, smsText, pendingIntent3, listener, j10, str2, pendingIntent2);
            j10 = ((long) i11) * 1000;
            smsText = str;
            broadcast = pendingIntent3;
            i12 = i13;
        }
        if (list.isEmpty()) {
            return;
        }
        net.one97.paytm.oauth.utils.helper.N1vNRFSd.q1ORKN(net.one97.paytm.oauth.utils.helper.N1vNRFSd.MY3jR.uYRSwDm, vmnList.toString());
    }

    public final boolean q1ORKN(String str) {
        List listEszJ2B0a = ZnYtB8l.eszJ2B0a.eszJ2B0a();
        List list = listEszJ2B0a;
        if (list == null || list.isEmpty()) {
            listEszJ2B0a = OAuthUtils.rtsRj();
        }
        if (str != null) {
            Intrinsics.checkNotNull(listEszJ2B0a);
            List<String> list2 = listEszJ2B0a;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            for (String str2 : list2) {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = str.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str2, false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Uri qLLw0g(String tableType) {
        Intrinsics.checkNotNullParameter(tableType, "tableType");
        switch (tableType.hashCode()) {
            case -1323779342:
                if (tableType.equals("drafts")) {
                    Uri CONTENT_URI = Telephony.Sms.Draft.CONTENT_URI;
                    Intrinsics.checkNotNullExpressionValue(CONTENT_URI, "CONTENT_URI");
                    return CONTENT_URI;
                }
                break;
            case -1005526083:
                if (tableType.equals("outbox")) {
                    Uri CONTENT_URI2 = Telephony.Sms.Outbox.CONTENT_URI;
                    Intrinsics.checkNotNullExpressionValue(CONTENT_URI2, "CONTENT_URI");
                    return CONTENT_URI2;
                }
                break;
            case 3526552:
                if (tableType.equals(p497q7.SFMiYa.TYPE_DIGITAL_GOLD_SENT)) {
                    Uri CONTENT_URI3 = Telephony.Sms.Sent.CONTENT_URI;
                    Intrinsics.checkNotNullExpressionValue(CONTENT_URI3, "CONTENT_URI");
                    return CONTENT_URI3;
                }
                break;
            case 100344454:
                if (tableType.equals(Ac.RFQ3AA8.GTM_VALUE_INBOX_VERTICAL_NAME)) {
                    Uri CONTENT_URI4 = Telephony.Sms.Inbox.CONTENT_URI;
                    Intrinsics.checkNotNullExpressionValue(CONTENT_URI4, "CONTENT_URI");
                    return CONTENT_URI4;
                }
                break;
        }
        Uri CONTENT_URI5 = Telephony.Sms.CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(CONTENT_URI5, "CONTENT_URI");
        return CONTENT_URI5;
    }

    public final String rjljd6i(Context context, String messageBody, String screenName) {
        Intrinsics.checkNotNullParameter(messageBody, "messageBody");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        String str = null;
        if (context == null) {
            return null;
        }
        if (fc6oya3h.RFQ3AA8.eszJ2B0a(context, "android.permission.READ_SMS") != 0) {
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("read_permission_not_granted", "receive_sms_" + screenName, "Read sms permission revoked by user", (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
            return null;
        }
        Cursor cursorQuery = context.getContentResolver().query(Telephony.Sms.CONTENT_URI, null, null, null, "_id DESC");
        int i10 = 10;
        while (cursorQuery != null && cursorQuery.moveToNext() && i10 > 0) {
            i10--;
            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(ScanNPayPaymentsConstants.BODY));
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("address"));
            String str2 = str;
            OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("otp_sender_id_in_sms", "receive_sms_" + screenName, "SMS SenderId:" + string2 + ", RowID:" + cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_id")) + ", Count:" + (10 - i10), (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
            cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_id"));
            if (StringsKt.equals(string, messageBody, true)) {
                cursorQuery.close();
                OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("auto_retrieved_otp_matched_with_sms_otp", "receive_sms_" + screenName, "Incoming otp matches otp in sms", (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                return string2;
            }
            str = str2;
        }
        String str3 = str;
        if (cursorQuery == null) {
            return str3;
        }
        cursorQuery.close();
        return str3;
    }

    public final void rtsRj(Context context, OtpSmsRetrieveBroadcastReceiver otpSmsRetrieveBroadcastReceiver) {
        OtpSmsRetrieveBroadcastReceiver otpSmsRetrieveBroadcastReceiverAXYSYCVY = otpSmsRetrieveBroadcastReceiver.getCompanionPermissionReceiver();
        if (otpSmsRetrieveBroadcastReceiverAXYSYCVY != null) {
            eszJ2B0a.jAM6dcNA(context, otpSmsRetrieveBroadcastReceiverAXYSYCVY);
        }
        otpSmsRetrieveBroadcastReceiver.osx7Pl0E(null);
        jAM6dcNA(context, otpSmsRetrieveBroadcastReceiver);
    }

    public final boolean uTIfLNK0(String str, String str2, String expectedSmsText, String hostingPackage, boolean z10) {
        Intrinsics.checkNotNullParameter(expectedSmsText, "expectedSmsText");
        Intrinsics.checkNotNullParameter(hostingPackage, "hostingPackage");
        return ((z10 && (str == null || str.length() == 0 || !Intrinsics.areEqual(str, hostingPackage))) || str2 == null || !StringsKt.equals(str2, expectedSmsText, true)) ? false : true;
    }

    public final boolean uYRSwDm() {
        return ivfTYNl;
    }

    public final Pair yxejkub(final Context context, final int i10) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = rjljd6i + "_" + UUID.randomUUID();
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, new Intent(str), 67108864);
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: net.one97.paytm.oauth.utils.SmsOtpUtils$registerSmsDeliveredReceiverForDeviceBinding$receiver$1

            /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
            public int deliveryCount;

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context ctx, Intent intent) {
                if (getResultCode() == -1) {
                    OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sms_delivered", "send_sms", "SMS Delivered:" + this.deliveryCount, (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                } else {
                    OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sms_delivery_failed", "send_sms", "SMS Delivery Failed resultCode:" + getResultCode(), (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                }
                int i11 = this.deliveryCount + 1;
                this.deliveryCount = i11;
                if (i11 >= i10) {
                    context.unregisterReceiver(this);
                }
            }
        };
        if (Build.VERSION.SDK_INT >= 26) {
            Intent intentYxejkub = fc6oya3h.RFQ3AA8.yxejkub(context, broadcastReceiver, new IntentFilter(str), "android.permission.SEND_SMS", null, 2);
            if (intentYxejkub != null) {
                intentYxejkub.setPackage(context.getPackageName());
            }
        } else {
            context.registerReceiver(broadcastReceiver, new IntentFilter(str), "android.permission.SEND_SMS", null);
        }
        eLbhX59K = broadcastReceiver;
        return new Pair(broadcast, broadcastReceiver);
    }

    public final void z3luKc(long j10, List vmns, String str, Function2 callback) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(vmns, "vmns");
        String smsText = str;
        Intrinsics.checkNotNullParameter(smsText, "smsText");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context applicationContext = OauthModule.uTIfLNK0().getApplicationContext();
        if (!com.paytm.utility.permission.VVpVRy.eLbhX59K(applicationContext, "android.permission.READ_SMS")) {
            callback.invoke(Boolean.FALSE, "READ_SMS permission not available");
            return;
        }
        String packageName = applicationContext.getPackageName();
        boolean zK85yoboL = p261ig.LNd998w.bsO5Vo().k85yoboL();
        String[] strArr = {"address", "date", ScanNPayPaymentsConstants.BODY, "creator"};
        String strOZ7qYn = oZ7qYn(vmns);
        try {
            ContentResolver contentResolver = applicationContext.getContentResolver();
            String str4 = null;
            Cursor cursorQuery = contentResolver != null ? contentResolver.query(Telephony.Sms.Sent.CONTENT_URI, strArr, "address IN (" + strOZ7qYn + ") AND date > ? ", new String[]{String.valueOf(j10)}, "date DESC LIMIT 6") : null;
            if (cursorQuery == null) {
                callback.invoke(Boolean.FALSE, "cursor returned null");
                return;
            }
            try {
                if (!cursorQuery.moveToFirst()) {
                    callback.invoke(Boolean.FALSE, "data not present");
                    CloseableKt.closeFinally(cursorQuery, null);
                    return;
                }
                while (true) {
                    int columnCount = cursorQuery.getColumnCount();
                    String str5 = "";
                    for (int i10 = 0; i10 < columnCount; i10++) {
                        str5 = str5 + " " + cursorQuery.getColumnName(i10) + p497q7.SFMiYa.COLON + cursorQuery.getString(i10);
                    }
                    int columnIndex = cursorQuery.getColumnIndex(ScanNPayPaymentsConstants.BODY);
                    if (columnIndex < 0) {
                        callback.invoke(Boolean.FALSE, "Body data not present");
                        break;
                    }
                    String string = cursorQuery.getString(columnIndex);
                    int columnIndex2 = cursorQuery.getColumnIndex("creator");
                    if (columnIndex2 < 0) {
                        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sent_sms_creator_index_not_present", "send_sms", "creatorIndex=" + columnIndex2 + ",enforceCreatorCheck=" + zK85yoboL, (String) null, (String) null, 0, (String) null, 120, (DefaultConstructorMarker) null));
                    }
                    String string2 = columnIndex2 >= 0 ? cursorQuery.getString(columnIndex2) : str4;
                    if (columnIndex2 >= 0) {
                        boolean z10 = string2 == null || string2.length() == 0;
                        str3 = string2;
                        OauthModule.uTIfLNK0().logHawEyeEvent(new p475pg.Gyx10a("sent_sms_creator_field_received", "send_sms", "creatorPresent=" + (!z10) + ",creatorMatchesHost=" + (!z10 && Intrinsics.areEqual(string2, packageName)) + ",enforceCreatorCheck=" + zK85yoboL, null, null, 0, null, null, str3, 248, null));
                    } else {
                        str3 = string2;
                    }
                    SmsOtpUtils smsOtpUtils = eszJ2B0a;
                    Intrinsics.checkNotNull(packageName);
                    if (smsOtpUtils.uTIfLNK0(str3, string, smsText, packageName, zK85yoboL)) {
                        callback.invoke(Boolean.TRUE, "");
                        break;
                    } else if (!cursorQuery.moveToNext()) {
                        callback.invoke(Boolean.FALSE, "Data not present");
                        break;
                    } else {
                        smsText = str;
                        str4 = null;
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cursorQuery, th2);
                    throw th3;
                }
            }
        } catch (SQLiteException e10) {
            e10.getMessage();
            Boolean bool = Boolean.FALSE;
            String message = e10.getMessage();
            str2 = message != null ? message : "";
            if (str2.length() == 0) {
                str2 = "SQLite exception occurred";
            }
            callback.invoke(bool, str2);
            Ac.HicDZW.zDWsfFRp(e10);
        } catch (SecurityException e11) {
            e11.getMessage();
            Boolean bool2 = Boolean.FALSE;
            String message2 = e11.getMessage();
            str2 = message2 != null ? message2 : "";
            if (str2.length() == 0) {
                str2 = "Security exception occurred";
            }
            callback.invoke(bool2, str2);
            Ac.HicDZW.zDWsfFRp(e11);
        }
    }
}
