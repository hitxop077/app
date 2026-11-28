package com.travel.train.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.Telephony;
import android.text.TextUtils;
import com.travel.train.model.SmsItem;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public final SmsItem eszJ2B0a(Context context) {
        SmsItem smsItem;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = Telephony.Sms.Inbox.CONTENT_URI;
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"thread_id"}, "lower(address) LIKE ? OR lower(address) LIKE ? OR lower(address) LIKE ?", new String[]{"%irctci%", "%-irctci%", "%- irctci%"}, "date DESC LIMIT 1");
            long j10 = (cursorQuery == null || !cursorQuery.moveToFirst()) ? -1L : cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("thread_id"));
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            if (j10 == -1) {
                return null;
            }
            Cursor cursorQuery2 = context.getContentResolver().query(uri, new String[]{"_id", "address", ScanNPayPaymentsConstants.BODY, "date"}, "thread_id = ?", new String[]{String.valueOf(j10)}, "date DESC");
            if (cursorQuery2 == null) {
                return null;
            }
            while (cursorQuery2.moveToNext()) {
                long j11 = cursorQuery2.getLong(cursorQuery2.getColumnIndexOrThrow("_id"));
                String string = cursorQuery2.getString(cursorQuery2.getColumnIndexOrThrow("address"));
                String string2 = cursorQuery2.getString(cursorQuery2.getColumnIndexOrThrow(ScanNPayPaymentsConstants.BODY));
                long j12 = cursorQuery2.getLong(cursorQuery2.getColumnIndexOrThrow("date"));
                if (!TextUtils.isEmpty(CJRTrainUtils.jdF33N(string, string2))) {
                    smsItem = new SmsItem(j11, string, string2, j12);
                    cursorQuery2.close();
                    return smsItem;
                }
            }
            smsItem = null;
            cursorQuery2.close();
            return smsItem;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }
}
