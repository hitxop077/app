package org.npci.upi.security.pinactivitycomponent;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o00O00 extends o0OO00O {
    public static o0OOO0o OooOOO;
    public Integer OooO;
    public Context OooO0O0;
    public String OooO0OO;
    public String OooO0Oo;
    public String OooO0o;
    public String OooO0o0;
    public String OooO0oO;
    public Integer OooO0oo;
    public String OooOO0;
    public String OooOO0O;
    public String OooOO0o;
    public String OooO00o = "token_metadata_";
    public String OooOOO0 = "";

    public o00O00(String str, Context context) {
        this.OooO00o += str;
        this.OooOO0o = str;
        this.OooO0O0 = context;
        OooOOO = new o0OOO0o(context);
    }

    public static String OooO() {
        return oo0o0Oo.OooO0OO("value");
    }

    public void OooO00o(String str) {
        this.OooOOO0 = str;
    }

    public void OooO0O0(String str) {
        this.OooO0o0 = str;
    }

    public void OooO0OO(String str) {
        this.OooOO0O = str;
    }

    public void OooO0Oo(String str) {
        this.OooO0OO = str;
    }

    public void OooO0o(String str) {
        this.OooOO0 = str;
    }

    public void OooO0o0(String str) {
        this.OooO0oO = str;
    }

    public void OooO0oO(String str) {
        this.OooO0o = str;
    }

    public void OooO0oo(String str) {
        this.OooO0Oo = str;
    }

    public String[] OooOO0() {
        return new String[]{OooO0o0(), OooO(), OooO0OO(), OooO0oo(), OooO0o(), OooO00o(), OooO0O0(), OooO0oO(), OooO0Oo()};
    }

    public String OooOO0O() {
        return "CREATE TABLE IF NOT EXISTS " + OooOOO.OooO0oO(this.OooO00o) + "(" + OooOOO.OooO0oO("_id") + " TEXT PRIMARY KEY," + OooOOO.OooO0oO("value") + " TEXT NOT NULL," + OooOOO.OooO0oO("serialNo") + " TEXT NOT NULL," + OooOOO.OooO0oO("tokenType") + " TEXT NOT NULL," + OooOOO.OooO0oO("tokenRuleId") + " TEXT NOT NULL," + OooOOO.OooO0oO("isAvailable") + " INTEGER NOT NULL," + OooOOO.OooO0oO("isOfflineSpendable") + " INTEGER NOT NULL," + OooOOO.OooO0oO("tokenTagHash") + " TEXT NOT NULL," + OooOOO.OooO0oO("tokenData") + " TEXT NOT NULL) WITHOUT ROWID";
    }

    public String OooOO0o() {
        return "DROP TABLE IF EXISTS " + oo0o0Oo.OooO0OO(this.OooO00o);
    }

    public Integer OooOOO() {
        return this.OooO;
    }

    public Integer OooOOO0() {
        return this.OooO0oo;
    }

    public String OooOOOO() {
        return this.OooOOO0;
    }

    public String OooOOOo() {
        return this.OooO0o0;
    }

    public String OooOOo() {
        return this.OooOO0O;
    }

    public String OooOOo0() {
        return oo0o0Oo.OooO0OO(this.OooO00o);
    }

    public String OooOOoo() {
        return this.OooO0OO;
    }

    public ContentValues OooOo() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(OooO0o0(), this.OooO0OO);
        contentValues.put(OooO(), this.OooO0Oo);
        contentValues.put(OooO0OO(), this.OooO0o0);
        contentValues.put(OooO0oo(), this.OooO0o);
        contentValues.put(OooO0o(), this.OooO0oO);
        contentValues.put(OooO00o(), this.OooO0oo);
        contentValues.put(OooO0O0(), this.OooO);
        contentValues.put(OooO0oO(), this.OooOO0);
        contentValues.put(OooO0Oo(), this.OooOO0O);
        return contentValues;
    }

    public String OooOo0() {
        return this.OooOO0;
    }

    public String OooOo00() {
        return this.OooO0oO;
    }

    public String OooOo0O() {
        return this.OooO0o;
    }

    public String OooOo0o() {
        return this.OooO0Oo;
    }

    public static String OooO0OO() {
        return oo0o0Oo.OooO0OO("serialNo");
    }

    public static String OooO0Oo() {
        return oo0o0Oo.OooO0OO("tokenData");
    }

    public static String OooO0o() {
        return oo0o0Oo.OooO0OO("tokenRuleId");
    }

    public static String OooO0o0() {
        return oo0o0Oo.OooO0OO("_id");
    }

    public static String OooO0oO() {
        return oo0o0Oo.OooO0OO("tokenTagHash");
    }

    public static String OooO0oo() {
        return oo0o0Oo.OooO0OO("tokenType");
    }

    public void OooO00o(Integer num) {
        this.OooO0oo = num;
    }

    public void OooO0O0(Integer num) {
        this.OooO = num;
    }

    public static String OooO00o() {
        return oo0o0Oo.OooO0OO("isAvailable");
    }

    public static String OooO0O0() {
        return oo0o0Oo.OooO0OO("isOfflineSpendable");
    }

    public o00O00[] OooO00o(Cursor cursor, Context context) {
        ArrayList arrayList = new ArrayList();
        if (cursor.moveToFirst()) {
            do {
                o00O00 o00o00 = new o00O00(this.OooOO0o, context);
                o00o00.OooO0Oo(cursor.getString(0));
                o00o00.OooO0oo(cursor.getString(1));
                o00o00.OooO0O0(cursor.getString(2));
                o00o00.OooO0oO(cursor.getString(3));
                o00o00.OooO0o0(cursor.getString(4));
                o00o00.OooO00o(Integer.valueOf(cursor.getInt(5)));
                o00o00.OooO0O0(Integer.valueOf(cursor.getInt(6)));
                o00o00.OooO0o(cursor.getString(7));
                o00o00.OooO0OO(cursor.getString(8));
                arrayList.add(o00o00);
            } while (cursor.moveToNext());
        }
        return (o00O00[]) arrayList.toArray(new o00O00[0]);
    }
}
