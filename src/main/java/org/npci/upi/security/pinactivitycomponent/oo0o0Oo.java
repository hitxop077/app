package org.npci.upi.security.pinactivitycomponent;

import X7.bmQ.LXsi;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.security.keystore.KeyGenParameterSpec;
import easypay.manager.Constants;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.MGF1ParameterSpec;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.security.auth.x500.X500Principal;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.json.JSONArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class oo0o0Oo extends SQLiteOpenHelper {
    public static SharedPreferences OooO0Oo;
    public static oo0o0Oo OooO0o;
    public static o0OOO0o OooO0o0;
    public static oo0o0Oo OooO0oO;
    public final SharedPreferences OooO00o;
    public final String OooO0O0;
    public final Context OooO0OO;

    public oo0o0Oo(Context context, String str) {
        super(context, OooO00o(context) + ".db", (SQLiteDatabase.CursorFactory) null, 1);
        this.OooO0OO = context;
        this.OooO00o = context.getSharedPreferences("Data" + str, 0);
        if (OooO0Oo == null) {
            OooO0Oo = context.getSharedPreferences("DataERUPEE", 0);
        }
        if (!str.equals("ERUPEE")) {
            this.OooO0O0 = "NPCI-UPI";
        } else {
            OooO0Oo();
            this.OooO0O0 = "NPCI-ERUPEE";
        }
    }

    public static oo0o0Oo OooO00o(Context context, String str) {
        if (str.equals("UPI")) {
            if (OooO0o == null) {
                OooO0o = new oo0o0Oo(context, str);
            }
            return OooO0o;
        }
        if (!str.equals("ERUPEE")) {
            return null;
        }
        if (OooO0oO == null) {
            OooO0oO = new oo0o0Oo(context, str);
        }
        return OooO0oO;
    }

    public static void OooO0O0(String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = OooO0Oo.edit();
            editorEdit.putString(str, str2);
            editorEdit.commit();
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
        }
    }

    public static String OooO0OO(String str) {
        try {
            return OooO0Oo.getString(str, "");
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
            return "";
        }
    }

    public final void OooO0Oo() {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            String string = this.OooO00o.getString("dbHashSignature", "");
            String string2 = this.OooO00o.getString("dbHashIv", "");
            if (!OooO0o0.OooO00o(OooO00o(this.OooO0OO), OooO00o(writableDatabase, string2), string2, string, this.OooO0OO)) {
                OooO00o(writableDatabase);
            }
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
            OooO00o(writableDatabase);
        } finally {
            writableDatabase.close();
        }
    }

    public String OooO0OO() {
        return ((o00O000o) OooO0O0().get(0)).OooO0Oo();
    }

    public void OooO0OO(o00O00 o00o00) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.insertOrThrow(o00o00.OooOOo0(), null, o00o00.OooOo());
        writableDatabase.close();
        OooO00o(Boolean.TRUE);
    }

    public List OooO0O0() {
        ArrayList arrayList = new ArrayList();
        try {
            String string = this.OooO00o.getString("id", "");
            String string2 = this.OooO00o.getString("k0", "");
            String string3 = this.OooO00o.getString("date", "");
            String string4 = this.OooO00o.getString("token", "");
            String string5 = this.OooO00o.getString("datak", "");
            byte[] bArrOooO00o = OooOO0O.OooO00o(this.OooO00o.getString("random", ""), 2);
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias(this.OooO0O0) || string5.equals("")) {
                return arrayList;
            }
            byte[] bArrOooO00o2 = OooO00o((PrivateKey) keyStore.getKey(this.OooO0O0, null), string5);
            o0OOO0o o0ooo0o = new o0OOO0o(this.OooO0OO);
            int iIntValue = Integer.valueOf(new String(o0ooo0o.OooO00o(OooOO0O.OooO00o(string, 2), bArrOooO00o2, bArrOooO00o))).intValue();
            String str = new String(o0ooo0o.OooO00o(OooOO0O.OooO00o(string2, 2), bArrOooO00o2, bArrOooO00o));
            String str2 = new String(o0ooo0o.OooO00o(OooOO0O.OooO00o(string4, 2), bArrOooO00o2, bArrOooO00o));
            String str3 = new String(o0ooo0o.OooO00o(OooOO0O.OooO00o(string3, 2), bArrOooO00o2, bArrOooO00o));
            o00O000o o00o000o = new o00O000o();
            o00o000o.OooO00o(iIntValue);
            o00o000o.OooO0O0(str);
            o00o000o.OooO0OO(str2);
            o00o000o.OooO00o(str3);
            arrayList.add(o00o000o);
            return arrayList;
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
            return arrayList;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    public void OooO0OO(ArrayList arrayList) {
        byte b10;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                o00O00 o00o00 = (o00O00) arrayList.get(i10);
                ContentValues contentValues = new ContentValues();
                String strOooOOOO = o00o00.OooOOOO();
                int iHashCode = strOooOOOO.hashCode();
                if (iHashCode != -1787112636) {
                    if (iHashCode != -1785516855) {
                        if (iHashCode != 1272700245) {
                            if (iHashCode == 2012838315 && strOooOOOO.equals("DELETE")) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                        } else if (strOooOOOO.equals("DELETE_AND_INSERT")) {
                            b10 = 3;
                        } else {
                            b10 = -1;
                        }
                    } else if (strOooOOOO.equals("UPDATE")) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                } else if (strOooOOOO.equals("UNLOCK")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
                if (b10 == 0) {
                    contentValues.put(o00O00.OooO00o(), (Integer) 1);
                    writableDatabase.update(o00o00.OooOOo0(), contentValues, o00o00.OooOO0()[0] + " = ?", new String[]{String.valueOf(o00o00.OooOOoo())});
                } else if (b10 == 1) {
                    contentValues.put(o00O00.OooO0Oo(), o00o00.OooOOo());
                    writableDatabase.update(o00o00.OooOOo0(), contentValues, o00o00.OooOO0()[0] + " = ?", new String[]{String.valueOf(o00o00.OooOOoo())});
                } else if (b10 == 2) {
                    writableDatabase.delete(o00o00.OooOOo0(), o00O00.OooO0o0() + " = ?", new String[]{String.valueOf(o00o00.OooOOoo())});
                } else if (b10 == 3) {
                    writableDatabase.delete(o00o00.OooOOo0(), o00O00.OooO0o0() + " = ?", new String[]{String.valueOf(o00o00.OooOOoo())});
                    writableDatabase.insertOrThrow(o00o00.OooOOo0(), null, o00o00.OooOo());
                }
            } catch (Throwable th2) {
                writableDatabase.endTransaction();
                writableDatabase.close();
                OooO00o(Boolean.TRUE);
                throw th2;
            }
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        writableDatabase.close();
        OooO00o(Boolean.TRUE);
    }

    public static String OooO00o(Context context) {
        OooO0o0 = new o0OOO0o(context);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update("TokenSdkVault".getBytes(StandardCharsets.UTF_8));
            return OooO0o0.OooOOOO(OooOO0O.OooO0OO(messageDigest.digest(), 2));
        } catch (NoSuchAlgorithmException e10) {
            o000Oo0.OooO00o(e10);
            return null;
        }
    }

    public void OooO0Oo(o00O00 o00o00) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(o00O00.OooO00o(), (Integer) 1);
        writableDatabase.update(o00o00.OooOOo0(), contentValues, o00o00.OooOO0()[0] + " = ?", new String[]{String.valueOf(o00o00.OooOOoo())});
        writableDatabase.close();
        OooO00o(Boolean.FALSE);
    }

    public void OooO00o(String str, String str2) {
        try {
            SharedPreferences.Editor editorEdit = this.OooO00o.edit();
            editorEdit.putString(str, str2);
            editorEdit.commit();
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
        }
    }

    public void OooO00o(o00O000o o00o000o) {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (!keyStore.containsAlias(this.OooO0O0)) {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(this.OooO0O0, 3).setDigests("SHA-256").setEncryptionPaddings("OAEPPadding").setKeySize(EmiUtil.EMI_PLAN_REQUEST_CODE).setCertificateSubject(new X500Principal("CN=NPCI_CERT")).setCertificateSerialNumber(BigInteger.ONE).build());
                keyPairGenerator.generateKeyPair();
            }
            PublicKey publicKey = keyStore.getCertificate(this.OooO0O0).getPublicKey();
            KeyGenerator keyGenerator = KeyGenerator.getInstance(Constants.ALGTHM_TYPE_AES);
            keyGenerator.init(256);
            byte[] encoded = keyGenerator.generateKey().getEncoded();
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPwithSHA-256andMGF1Padding");
            cipher.init(1, publicKey, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT));
            String strOooO0OO = OooOO0O.OooO0OO(cipher.doFinal(encoded), 2);
            byte[] bArrOooO0O0 = OooO0o0.OooO0O0();
            String strOooO0OO2 = OooOO0O.OooO0OO(bArrOooO0O0, 2);
            String strOooO0OO3 = OooOO0O.OooO0OO(OooO0o0.OooO0O0(String.valueOf(o00o000o.OooO0O0()).getBytes(), encoded, bArrOooO0O0), 2);
            String strOooO0OO4 = OooOO0O.OooO0OO(OooO0o0.OooO0O0(String.valueOf(o00o000o.OooO0OO()).getBytes(), encoded, bArrOooO0O0), 2);
            String strOooO0OO5 = OooOO0O.OooO0OO(OooO0o0.OooO0O0(String.valueOf(o00o000o.OooO00o()).getBytes(), encoded, bArrOooO0O0), 2);
            String strOooO0OO6 = OooOO0O.OooO0OO(OooO0o0.OooO0O0(String.valueOf(o00o000o.OooO0Oo()).getBytes(), encoded, bArrOooO0O0), 2);
            SharedPreferences.Editor editorEdit = this.OooO00o.edit();
            editorEdit.putString("id", strOooO0OO3);
            editorEdit.putString("k0", strOooO0OO4);
            editorEdit.putString("date", strOooO0OO5);
            editorEdit.putString("token", strOooO0OO6);
            editorEdit.putString("datak", strOooO0OO);
            editorEdit.putString("random", strOooO0OO2);
            editorEdit.commit();
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
        }
    }

    public void OooO0O0(String str) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.execSQL(new o00O00(str, this.OooO0OO).OooOO0o());
        writableDatabase.close();
        OooO00o(Boolean.TRUE);
    }

    public void OooO0O0(ArrayList arrayList) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                o00O00 o00o00 = (o00O00) arrayList.get(i10);
                ContentValues contentValues = new ContentValues();
                contentValues.put(o00O00.OooO00o(), (Integer) 0);
                writableDatabase.update(o00o00.OooOOo0(), contentValues, o00o00.OooOO0()[0] + " = ?", new String[]{String.valueOf(o00o00.OooOOoo())});
            } catch (Throwable th2) {
                writableDatabase.endTransaction();
                writableDatabase.close();
                OooO00o(Boolean.TRUE);
                throw th2;
            }
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        writableDatabase.close();
        OooO00o(Boolean.TRUE);
    }

    public o00O00 OooO0O0(o00O00 o00o00, String str) {
        try {
            SQLiteDatabase readableDatabase = getReadableDatabase();
            o00O00[] o00o00ArrOooO00o = o00o00.OooO00o(readableDatabase.query(o00o00.OooOOo0(), o00o00.OooOO0(), o00o00.OooOO0()[0] + " = '" + str + "'", null, null, null, null, null), this.OooO0OO);
            readableDatabase.close();
            return o00o00ArrOooO00o[0];
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public o00O00[] OooO0O0(o00O00 o00o00) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        o00O00[] o00o00ArrOooO00o = o00o00.OooO00o(readableDatabase.query(o00o00.OooOOo0(), o00o00.OooOO0(), null, null, null, null, null, "1"), this.OooO0OO);
        readableDatabase.close();
        return o00o00ArrOooO00o;
    }

    public String OooO00o(String str, String str2, String str3) {
        return ((o00O000o) OooO0O0().get(0)).OooO0OO();
    }

    public void OooO00o() {
        SharedPreferences.Editor editorEdit = this.OooO00o.edit();
        editorEdit.remove("id");
        editorEdit.remove("k0");
        editorEdit.remove("date");
        editorEdit.remove("token");
        editorEdit.remove("datak");
        editorEdit.remove("random");
        editorEdit.commit();
    }

    public byte[] OooO00o(PrivateKey privateKey, String str) {
        byte[] bArrOooO00o = OooOO0O.OooO00o(str, 2);
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPwithSHA-256andMGF1Padding");
            cipher.init(2, privateKey, new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA1, PSource.PSpecified.DEFAULT));
            return cipher.doFinal(bArrOooO00o);
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
            o000Oo0.OooO0O0("Exception while decrypting data");
            return null;
        }
    }

    public final void OooO00o(Boolean bool) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        try {
            String strOooO0OO = OooOO0O.OooO0OO(OooO0o0.OooO0O0(), 2);
            String strOooO00o = OooO0o0.OooO00o(OooO00o(this.OooO0OO), OooO00o(writableDatabase, strOooO0OO), strOooO0OO, bool, this.OooO0OO);
            SharedPreferences.Editor editorEdit = this.OooO00o.edit();
            editorEdit.putString("dbHashSignature", strOooO00o);
            editorEdit.putString("dbHashIv", strOooO0OO);
            editorEdit.commit();
        } catch (Exception unused) {
            OooO00o(writableDatabase);
        } finally {
            writableDatabase.close();
        }
    }

    public final void OooO00o(SQLiteDatabase sQLiteDatabase) {
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
            while (cursorRawQuery.moveToNext()) {
                String string = cursorRawQuery.getString(0);
                if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                    sQLiteDatabase.delete(string, null, null);
                }
            }
            cursorRawQuery.close();
            String strOooO0OO = OooOO0O.OooO0OO(OooO0o0.OooO0O0(), 2);
            String strOooO00o = OooO00o(sQLiteDatabase, strOooO0OO);
            sQLiteDatabase.close();
            String strOooO00o2 = OooO0o0.OooO00o(OooO00o(this.OooO0OO), strOooO00o, strOooO0OO, Boolean.TRUE, this.OooO0OO);
            SharedPreferences.Editor editorEdit = this.OooO00o.edit();
            editorEdit.putString("dbHashSignature", strOooO00o2);
            editorEdit.putString("dbHashIv", strOooO0OO);
            editorEdit.commit();
        } catch (Exception e10) {
            o000Oo0.OooO00o(e10);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    public final String OooO00o(SQLiteDatabase sQLiteDatabase, String str) {
        JSONArray jSONArray = new JSONArray();
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
        while (cursorRawQuery.moveToNext()) {
            String string = cursorRawQuery.getString(0);
            if (!string.equals("android_metadata") && !string.equals("sqlite_sequence")) {
                jSONArray.put(string);
            }
        }
        cursorRawQuery.close();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            Cursor cursorRawQuery2 = sQLiteDatabase.rawQuery("SELECT * FROM " + jSONArray.getString(i10), null);
            if (cursorRawQuery2.moveToFirst()) {
                int columnCount = cursorRawQuery2.getColumnCount();
                while (!cursorRawQuery2.isAfterLast()) {
                    for (int i11 = 0; i11 < columnCount; i11++) {
                        sb2.append(cursorRawQuery2.getString(i11));
                        sb2.append("|");
                    }
                    cursorRawQuery2.moveToNext();
                }
            }
            cursorRawQuery2.close();
        }
        return o0OOO0o.OooO0O0(sb2.toString(), str);
    }

    public void OooO00o(String str) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.execSQL(new o00O00(str, this.OooO0OO).OooOO0O());
        writableDatabase.close();
        OooO00o(Boolean.TRUE);
    }

    public void OooO00o(ArrayList arrayList) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                o00O00 o00o00 = (o00O00) arrayList.get(i10);
                writableDatabase.insertOrThrow(o00o00.OooOOo0(), null, o00o00.OooOo());
            } catch (Throwable th2) {
                writableDatabase.endTransaction();
                writableDatabase.close();
                OooO00o(Boolean.TRUE);
                throw th2;
            }
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        writableDatabase.close();
        OooO00o(Boolean.TRUE);
    }

    public void OooO00o(o00O00 o00o00, String str) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.delete(o00o00.OooOOo0(), o00O00.OooO0o0() + " = ?", new String[]{String.valueOf(str)});
        writableDatabase.close();
        OooO00o(Boolean.TRUE);
    }

    public void OooO00o(o00O00 o00o00, ArrayList arrayList) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                writableDatabase.delete(o00o00.OooOOo0(), o00O00.OooO0o0() + " = ?", new String[]{String.valueOf(arrayList.get(i10))});
            } catch (Throwable th2) {
                writableDatabase.endTransaction();
                writableDatabase.close();
                OooO00o(Boolean.TRUE);
                throw th2;
            }
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        writableDatabase.close();
        OooO00o(Boolean.TRUE);
    }

    public void OooO00o(String str, ArrayList arrayList) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            try {
                o00O00 o00o00 = (o00O00) arrayList.get(i10);
                ContentValues contentValues = new ContentValues();
                if (str.equals("UNLOCK")) {
                    contentValues.put(o00O00.OooO00o(), (Integer) 1);
                } else if (str.equals("UPDATE")) {
                    contentValues.put(o00O00.OooO0Oo(), o00o00.OooOOo());
                }
                writableDatabase.update(o00o00.OooOOo0(), contentValues, o00o00.OooOO0()[0] + " = ?", new String[]{String.valueOf(o00o00.OooOOoo())});
            } catch (Throwable th2) {
                writableDatabase.endTransaction();
                writableDatabase.close();
                OooO00o(Boolean.TRUE);
                throw th2;
            }
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
        writableDatabase.close();
        OooO00o(Boolean.TRUE);
    }

    public void OooO00o(o00O00 o00o00, String str, String str2) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(o00O00.OooO0oo(), str2);
        writableDatabase.update(o00o00.OooOOo0(), contentValues, o00o00.OooOO0()[0] + " = ?", new String[]{String.valueOf(str)});
        writableDatabase.close();
        OooO00o(Boolean.TRUE);
    }

    public o00O00[] OooO00o(int i10, double d10, o00O00 o00o00, boolean z10) {
        String str = new DecimalFormat("0.00").format(d10);
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String str2 = o00o00.OooOO0()[1] + " = '" + str + LXsi.YNGJyDKxTBwC + o00o00.OooOO0()[5] + " = '1' AND " + o00o00.OooOO0()[3] + " = 'RCBDC'";
        if (z10) {
            str2 = str2 + " AND " + o00o00.OooOO0()[6] + " = '1'";
        }
        String strOooOOo0 = o00o00.OooOOo0();
        String[] strArrOooOO0 = o00o00.OooOO0();
        o00O00[] o00o00ArrOooO00o = o00o00.OooO00o(readableDatabase.query(strOooOOo0, strArrOooOO0, str2, null, null, null, null, i10 + ""), this.OooO0OO);
        readableDatabase.close();
        return o00o00ArrOooO00o;
    }

    public o00O00[] OooO00o(int i10, double d10, String str, o00O00 o00o00, boolean z10) {
        String str2 = new DecimalFormat("0.00").format(d10);
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String str3 = o00o00.OooOO0()[1] + " = '" + str2 + "' AND " + o00o00.OooOO0()[5] + " = '1' AND " + o00o00.OooOO0()[3] + " = 'PCBDC' AND (" + o00o00.OooOO0()[4] + " LIKE '%\"" + str + "\"%' OR " + o00o00.OooOO0()[4] + " = '[]')";
        if (z10) {
            str3 = str3 + " AND " + o00o00.OooOO0()[6] + " = '1'";
        }
        String strOooOOo0 = o00o00.OooOOo0();
        String[] strArrOooOO0 = o00o00.OooOO0();
        o00O00[] o00o00ArrOooO00o = o00o00.OooO00o(readableDatabase.query(strOooOOo0, strArrOooOO0, str3, null, null, null, o00o00.OooOO0()[4], i10 + ""), this.OooO0OO);
        readableDatabase.close();
        return o00o00ArrOooO00o;
    }

    public o00O00[] OooO00o(o00O00 o00o00, boolean z10) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        String str = o00o00.OooOO0()[5] + " = '1'";
        if (z10) {
            str = str + " AND " + o00o00.OooOO0()[6] + " = '1'";
        }
        o00O00[] o00o00ArrOooO00o = o00o00.OooO00o(readableDatabase.query(o00o00.OooOOo0(), o00o00.OooOO0(), str, null, null, null, null, null), this.OooO0OO);
        readableDatabase.close();
        return o00o00ArrOooO00o;
    }

    public o00O00[] OooO00o(o00O00 o00o00) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        o00O00[] o00o00ArrOooO00o = o00o00.OooO00o(readableDatabase.query(o00o00.OooOOo0(), o00o00.OooOO0(), null, null, null, null, null, null), this.OooO0OO);
        readableDatabase.close();
        return o00o00ArrOooO00o;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
