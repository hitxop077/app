package Z0;

import S0.XR9Xco;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Parcelable;
import android.preference.PreferenceManager;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.google.zxing.VI3TfJlk;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import p065c1.Gyx10a;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 {
    public final Activity aXYSYCVY;
    public final VI3TfJlk eLbhX59K;
    public final Gyx10a eszJ2B0a;
    public final String zDWsfFRp;
    public static final String[] ivfTYNl = {"home", "work", "mobile"};
    public static final String[] osx7Pl0E = {"home", "work", "mobile", "fax", "pager", SFMiYa.URL_TYPE_MAIN};
    public static final String[] dUI84 = {"home", "work"};
    public static final int[] oZ7qYn = {1, 2, 4};
    public static final int[] rjljd6i = {1, 3, 2, 4, 6, 12};
    public static final int[] zPJpxWz = {1, 2};

    public W7Cnq5(Activity activity, Gyx10a gyx10a) {
        this(activity, gyx10a, null);
    }

    public static int eLbhX59K(String str, String[] strArr, int[] iArr) {
        if (str == null) {
            return -1;
        }
        for (int i10 = 0; i10 < strArr.length; i10++) {
            String str2 = strArr[i10];
            if (str.startsWith(str2) || str.startsWith(str2.toUpperCase(Locale.ENGLISH))) {
                return iArr[i10];
            }
        }
        return -1;
    }

    public static int q1ORKN(String str) {
        return eLbhX59K(str, ivfTYNl, oZ7qYn);
    }

    public static int qLLw0g(String str) {
        return eLbhX59K(str, dUI84, zPJpxWz);
    }

    public static void rjljd6i(Intent intent, String str, String str2) {
        if (str2 == null || str2.isEmpty()) {
            return;
        }
        intent.putExtra(str, str2);
    }

    public static int uTIfLNK0(String str) {
        return eLbhX59K(str, osx7Pl0E, rjljd6i);
    }

    public boolean aXYSYCVY() {
        return false;
    }

    public final void dUI84(Intent intent) {
        try {
            zPJpxWz(intent);
        } catch (ActivityNotFoundException unused) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.aXYSYCVY);
            builder.setTitle(XR9Xco.app_name);
            builder.setMessage(XR9Xco.msg_intent_failed);
            builder.setPositiveButton(XR9Xco.button_ok, (DialogInterface.OnClickListener) null);
            builder.show();
        }
    }

    public final void eszJ2B0a(String[] strArr, String[] strArr2, String str, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String str2, String str3, String str4, String str5, String str6, String str7, String[] strArr7, String str8, String[] strArr8) {
        int iQLLw0g;
        int iQ1ORKN;
        int iUTIfLNK0;
        Intent intent = new Intent("android.intent.action.INSERT_OR_EDIT", ContactsContract.Contacts.CONTENT_URI);
        intent.setType("vnd.android.cursor.item/contact");
        rjljd6i(intent, "name", strArr != null ? strArr[0] : null);
        rjljd6i(intent, "phonetic_name", str);
        int iMin = Math.min(strArr3 != null ? strArr3.length : 0, S0.LNd998w.eszJ2B0a.length);
        for (int i10 = 0; i10 < iMin; i10++) {
            rjljd6i(intent, S0.LNd998w.eszJ2B0a[i10], strArr3[i10]);
            if (strArr4 != null && i10 < strArr4.length && (iUTIfLNK0 = uTIfLNK0(strArr4[i10])) >= 0) {
                intent.putExtra(S0.LNd998w.aXYSYCVY[i10], iUTIfLNK0);
            }
        }
        int iMin2 = Math.min(strArr5 != null ? strArr5.length : 0, S0.LNd998w.eLbhX59K.length);
        for (int i11 = 0; i11 < iMin2; i11++) {
            rjljd6i(intent, S0.LNd998w.eLbhX59K[i11], strArr5[i11]);
            if (strArr6 != null && i11 < strArr6.length && (iQ1ORKN = q1ORKN(strArr6[i11])) >= 0) {
                intent.putExtra(S0.LNd998w.zDWsfFRp[i11], iQ1ORKN);
            }
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        if (strArr7 != null) {
            for (String str9 : strArr7) {
                if (str9 != null && !str9.isEmpty()) {
                    ContentValues contentValues = new ContentValues(2);
                    contentValues.put("mimetype", "vnd.android.cursor.item/website");
                    contentValues.put("data1", str9);
                    arrayList.add(contentValues);
                    break;
                }
            }
        }
        if (str8 != null) {
            ContentValues contentValues2 = new ContentValues(3);
            contentValues2.put("mimetype", "vnd.android.cursor.item/contact_event");
            contentValues2.put("data2", (Integer) 3);
            contentValues2.put("data1", str8);
            arrayList.add(contentValues2);
        }
        if (strArr2 != null) {
            for (String str10 : strArr2) {
                if (str10 != null && !str10.isEmpty()) {
                    ContentValues contentValues3 = new ContentValues(3);
                    contentValues3.put("mimetype", "vnd.android.cursor.item/nickname");
                    contentValues3.put("data2", (Integer) 1);
                    contentValues3.put("data1", str10);
                    arrayList.add(contentValues3);
                    break;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            intent.putParcelableArrayListExtra("data", arrayList);
        }
        StringBuilder sb2 = new StringBuilder();
        if (str2 != null) {
            sb2.append('\n');
            sb2.append(str2);
        }
        if (strArr8 != null) {
            sb2.append('\n');
            sb2.append(strArr8[0]);
            sb2.append(',');
            sb2.append(strArr8[1]);
        }
        if (sb2.length() > 0) {
            rjljd6i(intent, "notes", sb2.substring(1));
        }
        rjljd6i(intent, "im_handle", str3);
        rjljd6i(intent, "postal", str4);
        if (str5 != null && (iQLLw0g = qLLw0g(str5)) >= 0) {
            intent.putExtra("postal_type", iQLLw0g);
        }
        rjljd6i(intent, "company", str6);
        rjljd6i(intent, "job_title", str7);
        dUI84(intent);
    }

    public String ivfTYNl() {
        p065c1.LNd998w lNd998w = (p065c1.LNd998w) this.eszJ2B0a;
        String[] strArrMTWLV = lNd998w.mTWLV();
        String[] strArrRJCQt16 = lNd998w.rJCQt16();
        int iMin = Math.min(strArrMTWLV != null ? strArrMTWLV.length : 0, S0.LNd998w.eszJ2B0a.length);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        for (int i10 = 0; i10 < iMin; i10++) {
            if (strArrRJCQt16 != null && i10 < strArrRJCQt16.length) {
                if (strArrRJCQt16[i10].toLowerCase().startsWith("mobile")) {
                    str2 = strArrMTWLV[i10];
                } else if (strArrRJCQt16[i10].toLowerCase().startsWith("work")) {
                    str3 = strArrMTWLV[i10];
                } else if (strArrRJCQt16[i10].toLowerCase().startsWith("home")) {
                    str4 = strArrMTWLV[i10];
                }
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        } else if (!TextUtils.isEmpty(str3)) {
            str = str3;
        } else if (!TextUtils.isEmpty(str4)) {
            str = str4;
        }
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith(ku.XbU7b.ANY_NON_NULL_MARKER) && str.length() == 13) {
                return str.substring(3);
            }
            if (str.length() == 12) {
                return str.substring(2);
            }
        }
        return str;
    }

    public final String oZ7qYn() {
        String string = PreferenceManager.getDefaultSharedPreferences(this.aXYSYCVY).getString("preferences_custom_product_search", null);
        if (string == null || !string.trim().isEmpty()) {
            return string;
        }
        return null;
    }

    public final Gyx10a osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public CharSequence zDWsfFRp() {
        return this.eszJ2B0a.eszJ2B0a().replace("\r", "");
    }

    public final void zPJpxWz(Intent intent) {
        if (intent != null) {
            intent.addFlags(524288);
            intent.toString();
            Objects.toString(intent.getExtras());
            this.aXYSYCVY.startActivity(intent);
        }
    }

    public W7Cnq5(Activity activity, Gyx10a gyx10a, VI3TfJlk vI3TfJlk) {
        this.eszJ2B0a = gyx10a;
        this.aXYSYCVY = activity;
        this.eLbhX59K = vI3TfJlk;
        this.zDWsfFRp = oZ7qYn();
    }
}
