package p540rl;

import Ac.HicDZW;
import Ac.RFQ3AA8;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collections;
import net.one97.paytm.common.entity.quick_pay.StandingInstructionList;
import net.one97.paytm.scanner.database.PaytmDbTables$QuickPayTableColumns;
import p601tl.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MY3jR {
    public static void aXYSYCVY(Context context, String str) {
        try {
            net.one97.paytm.scanner.database.MY3jR mY3jRELbhX59K = net.one97.paytm.scanner.database.MY3jR.eLbhX59K(context);
            (!mY3jRELbhX59K.zDWsfFRp() ? mY3jRELbhX59K.ivfTYNl() : mY3jRELbhX59K.aXYSYCVY()).delete(str, null, null);
        } catch (Exception unused) {
        }
    }

    public static void eLbhX59K(Cursor cursor) {
        try {
            if ((true ^ cursor.isClosed()) && (cursor != null)) {
                cursor.close();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void eszJ2B0a(Context context, StandingInstructionList standingInstructionList) {
        net.one97.paytm.scanner.database.MY3jR mY3jRELbhX59K = net.one97.paytm.scanner.database.MY3jR.eLbhX59K(context);
        SQLiteDatabase sQLiteDatabaseIvfTYNl = !mY3jRELbhX59K.zDWsfFRp() ? mY3jRELbhX59K.ivfTYNl() : mY3jRELbhX59K.aXYSYCVY();
        sQLiteDatabaseIvfTYNl.beginTransaction();
        try {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("id", standingInstructionList.getId());
                contentValues.put(PaytmDbTables$QuickPayTableColumns.QUICK_PAY_DETAILS, new Gson().toJson(standingInstructionList));
                sQLiteDatabaseIvfTYNl.insertWithOnConflict(RFQ3AA8.GTM_QUICK_PAY_VALUE, "id", contentValues, 5);
            } catch (Exception e10) {
                e10.getMessage();
            }
            sQLiteDatabaseIvfTYNl.setTransactionSuccessful();
        } finally {
            sQLiteDatabaseIvfTYNl.endTransaction();
        }
    }

    public static StandingInstructionList ivfTYNl(Context context) throws Throwable {
        Cursor cursorRawQuery;
        net.one97.paytm.scanner.database.MY3jR mY3jRELbhX59K = net.one97.paytm.scanner.database.MY3jR.eLbhX59K(context);
        SQLiteDatabase sQLiteDatabaseIvfTYNl = !mY3jRELbhX59K.zDWsfFRp() ? mY3jRELbhX59K.ivfTYNl() : mY3jRELbhX59K.aXYSYCVY();
        HicDZW.zDWsfFRp(new Exception("Clearing rawQuery as Quick Pay feature is no longer available (for security fix VULN-25553)"));
        Cursor cursor = null;
        try {
            cursorRawQuery = sQLiteDatabaseIvfTYNl.rawQuery("", null);
            try {
                try {
                    if (cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id"));
                        StandingInstructionList standingInstructionList = (StandingInstructionList) new Gson().fromJson(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(PaytmDbTables$QuickPayTableColumns.QUICK_PAY_DETAILS)), StandingInstructionList.class);
                        String amount = standingInstructionList.getAmount();
                        if (!TextUtils.isEmpty(amount)) {
                            try {
                                standingInstructionList.setAmount(String.valueOf((long) Double.parseDouble(amount)));
                            } catch (NumberFormatException unused) {
                            }
                        }
                        eLbhX59K(cursorRawQuery);
                        return standingInstructionList;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorRawQuery;
                    eLbhX59K(cursor);
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
                e.getMessage();
            }
        } catch (Exception e11) {
            e = e11;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            eLbhX59K(cursor);
            throw th;
        }
        eLbhX59K(cursorRawQuery);
        return null;
    }

    public static ArrayList zDWsfFRp(Context context) {
        ArrayList arrayList = new ArrayList();
        net.one97.paytm.scanner.database.MY3jR mY3jRELbhX59K = net.one97.paytm.scanner.database.MY3jR.eLbhX59K(context);
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = (!mY3jRELbhX59K.zDWsfFRp() ? mY3jRELbhX59K.ivfTYNl() : mY3jRELbhX59K.aXYSYCVY()).rawQuery("SELECT * FROM quick_pay", new String[0]);
                if (cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                    do {
                        cursorRawQuery.getString(cursorRawQuery.getColumnIndex("id"));
                        StandingInstructionList standingInstructionList = (StandingInstructionList) new Gson().fromJson(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(PaytmDbTables$QuickPayTableColumns.QUICK_PAY_DETAILS)), StandingInstructionList.class);
                        String amount = standingInstructionList.getAmount();
                        if (!TextUtils.isEmpty(amount)) {
                            try {
                                standingInstructionList.setAmount(String.valueOf((long) Double.parseDouble(amount)));
                            } catch (NumberFormatException unused) {
                            }
                        }
                        if (standingInstructionList.getStatus() == null || !standingInstructionList.getStatus().equalsIgnoreCase(JQAVH.DEACTIVATE.getStatus())) {
                            arrayList.add(standingInstructionList);
                        }
                    } while (cursorRawQuery.moveToNext());
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            eLbhX59K(cursorRawQuery);
            Collections.reverse(arrayList);
            return arrayList;
        } catch (Throwable th2) {
            eLbhX59K(cursorRawQuery);
            throw th2;
        }
    }
}
