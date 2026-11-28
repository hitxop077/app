package X0;

import S0.XR9Xco;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.PhoneNumberUtils;
import com.google.zxing.JmXmcSi;
import com.google.zxing.Lx1jI;
import com.google.zxing.VI3TfJlk;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p065c1.Gyx10a;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public String aXYSYCVY;
    public final boolean dUI84;
    public String eLbhX59K;
    public final Context eszJ2B0a;
    public com.google.zxing.MY3jR ivfTYNl;
    public final int osx7Pl0E;
    public String zDWsfFRp;

    public N1vNRFSd(Context context, Intent intent, int i10, boolean z10) throws Throwable {
        this.eszJ2B0a = context;
        this.osx7Pl0E = i10;
        this.dUI84 = z10;
        String action = intent.getAction();
        if (action.equals("com.google.zxing.client.android.ENCODE")) {
            eLbhX59K(intent);
        } else if (action.equals("android.intent.action.SEND")) {
            aXYSYCVY(intent);
        }
    }

    public static List oZ7qYn(Bundle bundle, String[] strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            Object obj = bundle.get(str);
            arrayList.add(obj == null ? null : obj.toString());
        }
        return arrayList;
    }

    public static String q1ORKN(CharSequence charSequence) {
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (charSequence.charAt(i10) > 255) {
                return "UTF-8";
            }
        }
        return null;
    }

    public static List uYRSwDm(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        return Arrays.asList(strArr);
    }

    public final void aXYSYCVY(Intent intent) throws Throwable {
        if (intent.hasExtra("android.intent.extra.STREAM")) {
            zDWsfFRp(intent);
        } else {
            ivfTYNl(intent);
        }
    }

    public final void dUI84(p065c1.LNd998w lNd998w) {
        String[] strArrELbhX59K = (this.dUI84 ? new XbU7b() : new RFQ3AA8()).eLbhX59K(uYRSwDm(lNd998w.q1ORKN()), lNd998w.yxejkub(), uYRSwDm(lNd998w.osx7Pl0E()), uYRSwDm(lNd998w.mTWLV()), null, uYRSwDm(lNd998w.rjljd6i()), uYRSwDm(lNd998w.oyaOvpOs()), null);
        if (strArrELbhX59K[1].isEmpty()) {
            return;
        }
        this.aXYSYCVY = strArrELbhX59K[0];
        this.eLbhX59K = strArrELbhX59K[1];
        this.zDWsfFRp = this.eszJ2B0a.getString(XR9Xco.contents_contact);
    }

    public final boolean eLbhX59K(Intent intent) {
        String stringExtra = intent.getStringExtra("ENCODE_FORMAT");
        this.ivfTYNl = null;
        if (stringExtra != null) {
            try {
                this.ivfTYNl = com.google.zxing.MY3jR.valueOf(stringExtra);
            } catch (IllegalArgumentException unused) {
            }
        }
        com.google.zxing.MY3jR mY3jR = this.ivfTYNl;
        if (mY3jR == null || mY3jR == com.google.zxing.MY3jR.QR_CODE) {
            String stringExtra2 = intent.getStringExtra("ENCODE_TYPE");
            if (stringExtra2 == null || stringExtra2.isEmpty()) {
                return false;
            }
            this.ivfTYNl = com.google.zxing.MY3jR.QR_CODE;
            osx7Pl0E(intent, stringExtra2);
        } else {
            String stringExtra3 = intent.getStringExtra("ENCODE_DATA");
            if (stringExtra3 != null && !stringExtra3.isEmpty()) {
                this.aXYSYCVY = stringExtra3;
                this.eLbhX59K = stringExtra3;
                this.zDWsfFRp = this.eszJ2B0a.getString(XR9Xco.contents_text);
            }
        }
        String str = this.aXYSYCVY;
        return (str == null || str.isEmpty()) ? false : true;
    }

    public Bitmap eszJ2B0a() {
        EnumMap enumMap;
        String str = this.aXYSYCVY;
        if (str == null) {
            return null;
        }
        String strQ1ORKN = q1ORKN(str);
        if (strQ1ORKN != null) {
            EnumMap enumMap2 = new EnumMap(com.google.zxing.W7Cnq5.class);
            enumMap2.put(com.google.zxing.W7Cnq5.CHARACTER_SET, strQ1ORKN);
            enumMap = enumMap2;
        } else {
            enumMap = null;
        }
        try {
            Lx1jI lx1jI = new Lx1jI();
            com.google.zxing.MY3jR mY3jR = this.ivfTYNl;
            int i10 = this.osx7Pl0E;
            p095d1.AAnYcst aAnYcstEszJ2B0a = lx1jI.eszJ2B0a(str, mY3jR, i10, i10, enumMap);
            int iUYRSwDm = aAnYcstEszJ2B0a.uYRSwDm();
            int iRjljd6i = aAnYcstEszJ2B0a.rjljd6i();
            int[] iArr = new int[iUYRSwDm * iRjljd6i];
            for (int i11 = 0; i11 < iRjljd6i; i11++) {
                int i12 = i11 * iUYRSwDm;
                for (int i13 = 0; i13 < iUYRSwDm; i13++) {
                    iArr[i12 + i13] = aAnYcstEszJ2B0a.ivfTYNl(i13, i11) ? SFMiYa.QR_KEY_BLACK : -1;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iUYRSwDm, iRjljd6i, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, iUYRSwDm, 0, 0, iUYRSwDm, iRjljd6i);
            return bitmapCreateBitmap;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final void ivfTYNl(Intent intent) throws JmXmcSi {
        String strZDWsfFRp = MY3jR.zDWsfFRp(intent.getStringExtra("android.intent.extra.TEXT"));
        if (strZDWsfFRp == null && (strZDWsfFRp = MY3jR.zDWsfFRp(intent.getStringExtra("android.intent.extra.HTML_TEXT"))) == null && (strZDWsfFRp = MY3jR.zDWsfFRp(intent.getStringExtra("android.intent.extra.SUBJECT"))) == null) {
            String[] stringArrayExtra = intent.getStringArrayExtra("android.intent.extra.EMAIL");
            strZDWsfFRp = stringArrayExtra != null ? MY3jR.zDWsfFRp(stringArrayExtra[0]) : "?";
        }
        if (strZDWsfFRp == null || strZDWsfFRp.isEmpty()) {
            throw new JmXmcSi("Empty EXTRA_TEXT");
        }
        this.aXYSYCVY = strZDWsfFRp;
        this.ivfTYNl = com.google.zxing.MY3jR.QR_CODE;
        if (intent.hasExtra("android.intent.extra.SUBJECT")) {
            this.eLbhX59K = intent.getStringExtra("android.intent.extra.SUBJECT");
        } else if (intent.hasExtra("android.intent.extra.TITLE")) {
            this.eLbhX59K = intent.getStringExtra("android.intent.extra.TITLE");
        } else {
            this.eLbhX59K = this.aXYSYCVY;
        }
        this.zDWsfFRp = this.eszJ2B0a.getString(XR9Xco.contents_text);
    }

    public final void osx7Pl0E(Intent intent, String str) {
        str.getClass();
        switch (str) {
            case "PHONE_TYPE":
                String strZDWsfFRp = MY3jR.zDWsfFRp(intent.getStringExtra("ENCODE_DATA"));
                if (strZDWsfFRp != null) {
                    this.aXYSYCVY = SFMiYa.CALL_URI_CONSTANT_PREFIX + strZDWsfFRp;
                    this.eLbhX59K = PhoneNumberUtils.formatNumber(strZDWsfFRp);
                    this.zDWsfFRp = this.eszJ2B0a.getString(XR9Xco.contents_phone);
                    break;
                }
                break;
            case "CONTACT_TYPE":
                Bundle bundleExtra = intent.getBundleExtra("ENCODE_DATA");
                if (bundleExtra != null) {
                    String string = bundleExtra.getString("name");
                    String string2 = bundleExtra.getString("company");
                    String string3 = bundleExtra.getString("postal");
                    List listOZ7qYn = oZ7qYn(bundleExtra, S0.LNd998w.eszJ2B0a);
                    List listOZ7qYn2 = oZ7qYn(bundleExtra, S0.LNd998w.aXYSYCVY);
                    List listOZ7qYn3 = oZ7qYn(bundleExtra, S0.LNd998w.eLbhX59K);
                    String string4 = bundleExtra.getString("URL_KEY");
                    String[] strArrELbhX59K = (this.dUI84 ? new XbU7b() : new RFQ3AA8()).eLbhX59K(Collections.singletonList(string), string2, Collections.singletonList(string3), listOZ7qYn, listOZ7qYn2, listOZ7qYn3, string4 == null ? null : Collections.singletonList(string4), bundleExtra.getString("NOTE_KEY"));
                    if (!strArrELbhX59K[1].isEmpty()) {
                        this.aXYSYCVY = strArrELbhX59K[0];
                        this.eLbhX59K = strArrELbhX59K[1];
                        this.zDWsfFRp = this.eszJ2B0a.getString(XR9Xco.contents_contact);
                    }
                    break;
                }
                break;
            case "SMS_TYPE":
                String strZDWsfFRp2 = MY3jR.zDWsfFRp(intent.getStringExtra("ENCODE_DATA"));
                if (strZDWsfFRp2 != null) {
                    this.aXYSYCVY = "sms:" + strZDWsfFRp2;
                    this.eLbhX59K = PhoneNumberUtils.formatNumber(strZDWsfFRp2);
                    this.zDWsfFRp = this.eszJ2B0a.getString(XR9Xco.contents_sms);
                    break;
                }
                break;
            case "LOCATION_TYPE":
                Bundle bundleExtra2 = intent.getBundleExtra("ENCODE_DATA");
                if (bundleExtra2 != null) {
                    float f10 = bundleExtra2.getFloat("LAT", Float.MAX_VALUE);
                    float f11 = bundleExtra2.getFloat("LONG", Float.MAX_VALUE);
                    if (f10 != Float.MAX_VALUE && f11 != Float.MAX_VALUE) {
                        this.aXYSYCVY = "geo:" + f10 + ',' + f11;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(f10);
                        sb2.append(",");
                        sb2.append(f11);
                        this.eLbhX59K = sb2.toString();
                        this.zDWsfFRp = this.eszJ2B0a.getString(XR9Xco.contents_location);
                        break;
                    }
                }
                break;
            case "TEXT_TYPE":
                String stringExtra = intent.getStringExtra("ENCODE_DATA");
                if (stringExtra != null && !stringExtra.isEmpty()) {
                    this.aXYSYCVY = stringExtra;
                    this.eLbhX59K = stringExtra;
                    this.zDWsfFRp = this.eszJ2B0a.getString(XR9Xco.contents_text);
                    break;
                }
                break;
            case "EMAIL_TYPE":
                String strZDWsfFRp3 = MY3jR.zDWsfFRp(intent.getStringExtra("ENCODE_DATA"));
                if (strZDWsfFRp3 != null) {
                    this.aXYSYCVY = SFMiYa.EMAIL_URI_PREFIX_FOR_INTENT + strZDWsfFRp3;
                    this.eLbhX59K = strZDWsfFRp3;
                    this.zDWsfFRp = this.eszJ2B0a.getString(XR9Xco.contents_email);
                    break;
                }
                break;
        }
    }

    public String qLLw0g() {
        return this.zDWsfFRp;
    }

    public String rjljd6i() {
        return this.aXYSYCVY;
    }

    public boolean uTIfLNK0() {
        return this.dUI84;
    }

    public final void zDWsfFRp(Intent intent) throws Throwable {
        this.ivfTYNl = com.google.zxing.MY3jR.QR_CODE;
        Bundle extras = intent.getExtras();
        if (extras == null) {
            throw new JmXmcSi("No extras");
        }
        Uri uri = (Uri) extras.getParcelable("android.intent.extra.STREAM");
        if (uri == null) {
            throw new JmXmcSi("No EXTRA_STREAM");
        }
        InputStream inputStream = null;
        try {
            try {
                InputStream inputStreamOpenInputStream = this.eszJ2B0a.getContentResolver().openInputStream(uri);
                try {
                    if (inputStreamOpenInputStream == null) {
                        throw new JmXmcSi("Can't open stream for " + uri);
                    }
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[EmiUtil.EMI_PLAN_REQUEST_CODE];
                    while (true) {
                        int i10 = inputStreamOpenInputStream.read(bArr);
                        if (i10 <= 0) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr, 0, i10);
                        }
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    String str = new String(byteArray, 0, byteArray.length, "UTF-8");
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException unused) {
                    }
                    Gyx10a gyx10aQ1ORKN = p065c1.JmXmcSi.q1ORKN(new VI3TfJlk(str, byteArray, null, com.google.zxing.MY3jR.QR_CODE));
                    if (!(gyx10aQ1ORKN instanceof p065c1.LNd998w)) {
                        throw new JmXmcSi("Result was not an address");
                    }
                    dUI84((p065c1.LNd998w) gyx10aQ1ORKN);
                    String str2 = this.aXYSYCVY;
                    if (str2 == null || str2.isEmpty()) {
                        throw new JmXmcSi("No content to encode");
                    }
                } catch (IOException e10) {
                    e = e10;
                    throw new JmXmcSi(e);
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamOpenInputStream;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public String zPJpxWz() {
        return this.eLbhX59K;
    }
}
