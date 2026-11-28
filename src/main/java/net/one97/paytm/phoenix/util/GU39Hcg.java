package net.one97.paytm.phoenix.util;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.google.android.exoplayer2.WRf.SMGb;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg {
    public final String eszJ2B0a = "COMSBridgeHandler";

    public final JSONObject eszJ2B0a(Context context, Intent data) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            Uri data2 = data.getData();
            ContentResolver contentResolver = context.getContentResolver();
            Intrinsics.checkNotNull(data2);
            Cursor cursorQuery = contentResolver.query(data2, null, null, null, null);
            Intrinsics.checkNotNull(cursorQuery);
            String string = "";
            if (cursorQuery.moveToFirst()) {
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("_id"));
                String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
                try {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("photo_uri"));
                } catch (Exception unused) {
                }
                String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("has_phone_number"));
                Intrinsics.checkNotNull(string4);
                int i10 = Integer.parseInt(string4);
                YcaGN.eszJ2B0a.eszJ2B0a("CONTACT", "contactID: " + string2 + ", contactName: " + string3 + SMGb.BYha + string);
                if (i10 == 1) {
                    Cursor cursorQuery2 = context.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, "contact_id = " + string2, null, null);
                    Cursor cursorQuery3 = context.getContentResolver().query(ContactsContract.CommonDataKinds.Email.CONTENT_URI, null, "contact_id = " + string2, null, null);
                    while (true) {
                        Intrinsics.checkNotNull(cursorQuery2);
                        if (!cursorQuery2.moveToNext()) {
                            break;
                        }
                        String string5 = cursorQuery2.getString(cursorQuery2.getColumnIndex("data1"));
                        YcaGN.eszJ2B0a.eszJ2B0a("CONTACT", "contactNumber: " + string5);
                        jSONArray.put(string5);
                    }
                    while (true) {
                        Intrinsics.checkNotNull(cursorQuery3);
                        if (!cursorQuery3.moveToNext()) {
                            break;
                        }
                        String string6 = cursorQuery3.getString(cursorQuery3.getColumnIndex("data1"));
                        YcaGN.eszJ2B0a.eszJ2B0a("CONTACT", "email: " + string6);
                        jSONArray2.put(string6);
                    }
                    cursorQuery2.close();
                    cursorQuery3.close();
                }
                cursorQuery.close();
                str = string;
                string = string3;
            } else {
                str = "";
            }
            jSONObject.put("success", true);
            jSONObject.put("contactName", string);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("contactThumbnail", str);
            }
            jSONObject.put("phoneNumber", jSONArray);
            if (jSONArray2.length() > 0) {
                jSONObject.put("email", jSONArray2);
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
        return jSONObject;
    }
}
