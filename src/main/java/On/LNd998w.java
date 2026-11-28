package On;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.google.gson.Gson;
import net.one97.paytm.common.entity.trustlist.MessageInfo;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;
import net.one97.paytm.trustlist.TMDbManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w {
    public static void aXYSYCVY(String str, String str2, String str3, MessageInfo messageInfo, String str4) {
        try {
            String strAXYSYCVY = AAnYcst.aXYSYCVY(str);
            SQLiteDatabase sQLiteDatabaseAXYSYCVY = TMDbManager.eszJ2B0a().aXYSYCVY();
            ContentValues contentValues = new ContentValues();
            contentValues.put("amount", strAXYSYCVY);
            contentValues.put(PaytmDbTables$EventLogColumns.COLUMN_TIME, str2);
            contentValues.put("manualOtp", str3);
            contentValues.put("retryCount", (Integer) 0);
            contentValues.put("mask_mobile_no", str4);
            new Gson().toJson(messageInfo);
            if (messageInfo != null) {
                messageInfo.toString();
                contentValues.put("smsList", new Gson().toJson(messageInfo));
            }
            sQLiteDatabaseAXYSYCVY.insert("trustmanagerSmsTable", null, contentValues);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void eLbhX59K(String str, String str2) {
        try {
            String strAXYSYCVY = AAnYcst.aXYSYCVY(str);
            SQLiteDatabase sQLiteDatabaseAXYSYCVY = TMDbManager.eszJ2B0a().aXYSYCVY();
            ContentValues contentValues = new ContentValues();
            contentValues.put("txnId", str2);
            sQLiteDatabaseAXYSYCVY.update("trustmanagerSmsTable", contentValues, "amount = ?", new String[]{strAXYSYCVY});
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void eszJ2B0a() {
        try {
            TMDbManager.eszJ2B0a().aXYSYCVY().delete("trustmanagerSmsTable", null, null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
