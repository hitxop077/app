package p513qo;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import net.one97.paytm.cllibsdk.analytics.AnalyticsEventBuilder;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.common.utils.QLaNltKD;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.transaction.deeplink.UPIQRScanDeeplinkActivity;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class LNd998w {
    public final String eszJ2B0a = "BharatQrHelper";
    public final String aXYSYCVY = "Invalid QR code";
    public final String eLbhX59K = " Incomplete transaction details";

    public static boolean dUI84(String str) {
        String strWtGiK9b = UpiGTMLoader.pv6OM().wtGiK9b();
        String strJdF33N = UpiGTMLoader.pv6OM().jdF33N();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strWtGiK9b)) {
            for (String str2 : strWtGiK9b.split(",")) {
                if (str.startsWith(str2) && str.contains(strJdF33N)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String aXYSYCVY(RFQ3AA8 rfq3aa8) {
        return UpiGTMLoader.pv6OM().lyNDS() ? zDWsfFRp(rfq3aa8) : eLbhX59K(rfq3aa8);
    }

    public String eLbhX59K(RFQ3AA8 rfq3aa8) throws Exception {
        if (rfq3aa8 == null) {
            throw new Exception();
        }
        StringBuilder sb2 = new StringBuilder("upi://pay?");
        if (rfq3aa8.rjljd6i() == null || TextUtils.isEmpty(rfq3aa8.rjljd6i().eszJ2B0a())) {
            if (TextUtils.isEmpty(rfq3aa8.zDWsfFRp()) || TextUtils.isEmpty(rfq3aa8.eLbhX59K())) {
                if (rfq3aa8.eszJ2B0a() == null || TextUtils.isEmpty(rfq3aa8.eszJ2B0a().eszJ2B0a())) {
                    throw new Exception();
                }
                if ("0000".equalsIgnoreCase(rfq3aa8.ivfTYNl()) || rfq3aa8.zPJpxWz() == null || TextUtils.isEmpty(rfq3aa8.zPJpxWz().eszJ2B0a())) {
                    throw new Exception();
                }
                if (sb2.toString().endsWith("?")) {
                    sb2.append("pa=" + rfq3aa8.eszJ2B0a().eszJ2B0a() + "@aadhaar.npci");
                } else {
                    sb2.append("&pa=" + rfq3aa8.eszJ2B0a().eszJ2B0a() + "@aadhaar.npci");
                }
            } else {
                if ("0000".equalsIgnoreCase(rfq3aa8.ivfTYNl()) || rfq3aa8.zPJpxWz() == null || TextUtils.isEmpty(rfq3aa8.zPJpxWz().eszJ2B0a())) {
                    throw new Exception();
                }
                if (sb2.toString().endsWith("?")) {
                    sb2.append("pa=" + rfq3aa8.eLbhX59K() + "@" + rfq3aa8.zDWsfFRp() + ".ifsc.npci");
                } else {
                    sb2.append("&pa=" + rfq3aa8.eLbhX59K() + "@" + rfq3aa8.zDWsfFRp() + ".ifsc.npci");
                }
            }
        } else if (sb2.toString().endsWith("?")) {
            sb2.append("pa=" + rfq3aa8.rjljd6i().eszJ2B0a());
        } else {
            sb2.append("&pa=" + rfq3aa8.rjljd6i().eszJ2B0a());
        }
        if (rfq3aa8.rjljd6i() != null && !TextUtils.isEmpty(rfq3aa8.rjljd6i().aXYSYCVY())) {
            if (sb2.toString().endsWith("?")) {
                sb2.append("mam=" + rfq3aa8.rjljd6i().aXYSYCVY());
            } else {
                sb2.append("&mam=" + rfq3aa8.rjljd6i().aXYSYCVY());
            }
        }
        if (rfq3aa8.zPJpxWz() != null && !TextUtils.isEmpty(rfq3aa8.zPJpxWz().eszJ2B0a())) {
            if (sb2.toString().endsWith("?")) {
                sb2.append("tr=" + rfq3aa8.zPJpxWz().eszJ2B0a());
            } else {
                sb2.append("&tr=" + rfq3aa8.zPJpxWz().eszJ2B0a());
            }
        }
        if (rfq3aa8.zPJpxWz() != null && !TextUtils.isEmpty(rfq3aa8.zPJpxWz().aXYSYCVY())) {
            if (sb2.toString().endsWith("?")) {
                sb2.append(SFMiYa.DEEPLINK_URL_PREFIX + rfq3aa8.zPJpxWz().aXYSYCVY());
            } else {
                sb2.append("&url=" + rfq3aa8.zPJpxWz().aXYSYCVY());
            }
        }
        if (!TextUtils.isEmpty(rfq3aa8.ivfTYNl())) {
            if (sb2.toString().endsWith("?")) {
                sb2.append("mc=" + rfq3aa8.ivfTYNl());
            } else {
                sb2.append("&mc=" + rfq3aa8.ivfTYNl());
            }
        }
        if (!TextUtils.isEmpty(rfq3aa8.oZ7qYn())) {
            if (sb2.toString().endsWith("?")) {
                sb2.append("cu=" + rfq3aa8.oZ7qYn());
            } else {
                sb2.append("&cu=" + rfq3aa8.oZ7qYn());
            }
        }
        if (!TextUtils.isEmpty(rfq3aa8.dUI84())) {
            if (sb2.toString().endsWith("?")) {
                sb2.append("am=" + rfq3aa8.dUI84());
            } else {
                sb2.append("&am=" + rfq3aa8.dUI84());
            }
        }
        if (!TextUtils.isEmpty(rfq3aa8.osx7Pl0E())) {
            if (sb2.toString().endsWith("?")) {
                sb2.append("pn=" + rfq3aa8.osx7Pl0E());
            } else {
                sb2.append("&pn=" + rfq3aa8.osx7Pl0E());
            }
        }
        if (rfq3aa8.aXYSYCVY() != null && !TextUtils.isEmpty(rfq3aa8.aXYSYCVY().eszJ2B0a())) {
            if (sb2.toString().endsWith("?")) {
                sb2.append("tn=" + rfq3aa8.aXYSYCVY().eszJ2B0a());
            } else {
                sb2.append("&tn=" + rfq3aa8.aXYSYCVY().eszJ2B0a());
            }
        }
        sb2.append("&bharatqr=1");
        O0DWnU.zDWsfFRp("BharatQrHelper", "UPI Deeplink - " + ((Object) sb2));
        return sb2.toString();
    }

    public void eszJ2B0a(Context context, RFQ3AA8 rfq3aa8, Long l10, Long l11, boolean z10, String str) {
        ivfTYNl(context, aXYSYCVY(rfq3aa8), l10, l11, z10, str);
    }

    public final void ivfTYNl(Context context, String str, Long l10, Long l11, boolean z10, String str2) {
        QLaNltKD.eLbhX59K(context.getApplicationContext(), QLaNltKD.eszJ2B0a.eszJ2B0a(), U080F.LAUNCH).qLLw0g("is_upi_user", false, true);
        Intent intent = new Intent(context, (Class<?>) UPIQRScanDeeplinkActivity.class);
        intent.setData(Uri.parse(str));
        intent.putExtra("upi_source", 2);
        intent.putExtra(SFMiYa.IS_FROM_SCAN, true);
        intent.putExtra("eventStartTime", l11);
        intent.putExtra("eventScanTime", l10);
        intent.putExtra("isMidScan", z10);
        intent.putExtra("utm_medium", str2);
        intent.setFlags(335544320);
        context.startActivity(intent);
    }

    public boolean jAM6dcNA(Context context, RFQ3AA8 rfq3aa8) {
        if (rfq3aa8.rjljd6i() == null || TextUtils.isEmpty(rfq3aa8.rjljd6i().eszJ2B0a())) {
            if ("0000".equals(rfq3aa8.ivfTYNl())) {
                mTWLV(context, "Invalid QR code", "Non merchant transaction");
                throw new IllegalStateException("Non merchant transaction");
            }
            if (rfq3aa8.zPJpxWz() == null || TextUtils.isEmpty(rfq3aa8.zPJpxWz().eszJ2B0a())) {
                mTWLV(context, "Invalid QR code", " Incomplete transaction details");
                throw new IllegalStateException("Invalid QR code");
            }
        }
        if (TextUtils.isEmpty(rfq3aa8.ivfTYNl())) {
            O0DWnU.aXYSYCVY("BharatQrHelper", "Empty MCC");
            mTWLV(context, "Invalid QR code", " Incomplete transaction details");
            throw new IllegalStateException("Invalid QR code");
        }
        if (TextUtils.isEmpty(rfq3aa8.oZ7qYn())) {
            O0DWnU.aXYSYCVY("BharatQrHelper", "Empty CC");
            mTWLV(context, "Invalid QR code", " Incomplete transaction details");
            throw new IllegalStateException("Invalid QR code");
        }
        if (TextUtils.isEmpty(rfq3aa8.osx7Pl0E())) {
            O0DWnU.aXYSYCVY("BharatQrHelper", "Empty merchant name");
            mTWLV(context, "Invalid QR code", " Incomplete transaction details");
            throw new IllegalStateException("Invalid QR code");
        }
        if (!TextUtils.isEmpty(rfq3aa8.dUI84()) && rfq3aa8.rjljd6i() != null && !TextUtils.isEmpty(rfq3aa8.rjljd6i().aXYSYCVY())) {
            try {
                if (Double.compare(Double.parseDouble(rfq3aa8.dUI84()), Double.parseDouble(rfq3aa8.rjljd6i().aXYSYCVY())) < 0) {
                    O0DWnU.aXYSYCVY("BharatQrHelper", "Empty amount");
                    return false;
                }
            } catch (NumberFormatException unused) {
                O0DWnU.aXYSYCVY("BharatQrHelper", "Error while parsing amount");
                return false;
            }
        }
        O0DWnU.aXYSYCVY("BharatQrHelper", "Valid QR");
        return true;
    }

    public final void mTWLV(Context context, String str, String str2) {
        throw new IllegalArgumentException("Invalid QR code");
    }

    public final MY3jR oZ7qYn(String str) {
        MY3jR mY3jR = new MY3jR();
        while (!TextUtils.isEmpty(str)) {
            try {
                String strSubstring = str.substring(0, 2);
                String strSubstring2 = str.substring(2);
                int i10 = Integer.parseInt(strSubstring2.substring(0, 2));
                String strSubstring3 = strSubstring2.substring(2);
                String strSubstring4 = strSubstring3.substring(0, i10);
                if ("00".equals(strSubstring)) {
                    mY3jR.eLbhX59K(strSubstring4);
                    O0DWnU.zDWsfFRp("BharatQrHelper", "AadhaarRupayId = " + strSubstring4);
                } else if (WebLogin.RESPONSE_CODE_SUCCESS.equals(strSubstring)) {
                    mY3jR.aXYSYCVY(strSubstring4);
                    O0DWnU.zDWsfFRp("BharatQrHelper", "AadhaarNumber = " + strSubstring4);
                }
                if (strSubstring3.length() <= i10) {
                    break;
                }
                str = strSubstring3.substring(i10);
            } catch (Exception e10) {
                O0DWnU.eszJ2B0a("BharatQrHelper", "parseAadhaarDetails loop exception: " + e10.getMessage());
            }
        }
        return mY3jR;
    }

    public void osx7Pl0E(Context context, String str, boolean z10, Long l10, boolean z11, Long l11, String str2) throws Exception {
        RFQ3AA8 rfq3aa8ZPJpxWz;
        try {
            rfq3aa8ZPJpxWz = zPJpxWz(str.replace("\\n", "").replace("\\r", "").trim());
            try {
                if (rJCQt16(context, rfq3aa8ZPJpxWz)) {
                    eszJ2B0a(context, rfq3aa8ZPJpxWz, l11, l10, z11, str2);
                }
            } catch (Exception e10) {
                e = e10;
                ZKBAd.ivfTYNl(e);
                if (!rJCQt16(context, rfq3aa8ZPJpxWz)) {
                    throw new Exception();
                }
                eszJ2B0a(context, rfq3aa8ZPJpxWz, l11, l10, z11, str2);
            }
        } catch (Exception e11) {
            e = e11;
            rfq3aa8ZPJpxWz = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:172:0x03e7 A[Catch: Exception -> 0x007e, TRY_LEAVE, TryCatch #13 {Exception -> 0x007e, blocks: (B:12:0x0078, B:170:0x03e1, B:172:0x03e7), top: B:217:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x046c  */
    /* JADX WARN: Code duplicated, block: B:193:0x03ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x00c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x03ef A[EDGE_INSN: B:241:0x03ef->B:174:0x03ef BREAK  A[LOOP:0: B:5:0x0034->B:173:0x03eb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x03ef A[EDGE_INSN: B:242:0x03ef->B:174:0x03ef BREAK  A[LOOP:0: B:5:0x0034->B:173:0x03eb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00e0 A[Catch: Exception -> 0x017b, TRY_ENTER, TRY_LEAVE, TryCatch #16 {Exception -> 0x017b, blocks: (B:20:0x0092, B:28:0x00e0, B:35:0x0107, B:37:0x010f, B:40:0x0119, B:42:0x0121, B:45:0x012b, B:47:0x0133, B:50:0x013d, B:52:0x0145, B:66:0x017e, B:68:0x0186, B:71:0x0190, B:73:0x0198, B:74:0x019d, B:76:0x01a5, B:77:0x01aa, B:79:0x01b2, B:80:0x01b7, B:86:0x01d8, B:92:0x01fb, B:94:0x0203, B:96:0x0209, B:99:0x0212, B:105:0x0243, B:111:0x0268, B:117:0x028d, B:123:0x02b2, B:129:0x02d7, B:135:0x02fc, B:141:0x0321, B:147:0x0346, B:149:0x034e, B:150:0x0354), top: B:223:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0107 A[Catch: Exception -> 0x017b, TRY_ENTER, TryCatch #16 {Exception -> 0x017b, blocks: (B:20:0x0092, B:28:0x00e0, B:35:0x0107, B:37:0x010f, B:40:0x0119, B:42:0x0121, B:45:0x012b, B:47:0x0133, B:50:0x013d, B:52:0x0145, B:66:0x017e, B:68:0x0186, B:71:0x0190, B:73:0x0198, B:74:0x019d, B:76:0x01a5, B:77:0x01aa, B:79:0x01b2, B:80:0x01b7, B:86:0x01d8, B:92:0x01fb, B:94:0x0203, B:96:0x0209, B:99:0x0212, B:105:0x0243, B:111:0x0268, B:117:0x028d, B:123:0x02b2, B:129:0x02d7, B:135:0x02fc, B:141:0x0321, B:147:0x0346, B:149:0x034e, B:150:0x0354), top: B:223:0x0092 }] */
    public RFQ3AA8 q1ORKN(String str) throws Exception {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        N1vNRFSd n1vNRFSd;
        XbU7b xbU7b;
        MY3jR mY3jR;
        AAnYcst aAnYcst;
        int length;
        String strTrim;
        String str11;
        String str12;
        LNd998w lNd998w = this;
        if (TextUtils.isEmpty(str)) {
            throw new Exception();
        }
        String strSubstring = str;
        String str13 = "";
        String str14 = str13;
        String str15 = str14;
        String str16 = str15;
        String str17 = str16;
        String str18 = str17;
        String str19 = str18;
        String str20 = str19;
        String str21 = str20;
        String str22 = str21;
        String str23 = str22;
        String str24 = str23;
        String str25 = str24;
        String str26 = str25;
        String str27 = str26;
        String str28 = str27;
        String str29 = str28;
        String str30 = str29;
        String str31 = str30;
        N1vNRFSd n1vNRFSdUTIfLNK0 = null;
        XbU7b xbU7bUYRSwDm = null;
        MY3jR mY3jROZ7qYn = null;
        AAnYcst aAnYcstRjljd6i = null;
        int i10 = 0;
        while (true) {
            if (TextUtils.isEmpty(strSubstring) || strSubstring.length() <= 2) {
                String str32 = str26;
                str2 = str25;
                str3 = str32;
                str4 = str23;
                str5 = str24;
                str6 = str27;
                str7 = str28;
                str8 = str29;
                str9 = str30;
                str10 = str31;
                n1vNRFSd = n1vNRFSdUTIfLNK0;
                xbU7b = xbU7bUYRSwDm;
                mY3jR = mY3jROZ7qYn;
                aAnYcst = aAnYcstRjljd6i;
                str13 = str13;
                str14 = str14;
            } else {
                try {
                    O0DWnU.zDWsfFRp("BharatQrHelper", "qr = " + strSubstring);
                    String strSubstring2 = strSubstring.substring(0, 2);
                    strSubstring = strSubstring.substring(2).trim();
                    length = Integer.parseInt(strSubstring.substring(0, 2));
                    try {
                        strSubstring = strSubstring.substring(2).trim();
                        if (length <= strSubstring.length()) {
                            strTrim = strSubstring.substring(0, length).trim();
                            str11 = str13;
                            StringBuilder sb2 = new StringBuilder();
                            str12 = str14;
                            sb2.append("tag = ");
                            sb2.append(strSubstring2);
                            sb2.append(", len = ");
                            sb2.append(length);
                            sb2.append(", value = ");
                            sb2.append(strTrim);
                            sb2.append(", qr : ");
                            sb2.append(strSubstring);
                            O0DWnU.zDWsfFRp("BharatQrHelper", sb2.toString());
                            if ("00".equals(strSubstring2)) {
                                if (WebLogin.RESPONSE_CODE_SUCCESS.equals(strSubstring2)) {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "initiationMethod = " + strTrim);
                                    str14 = strTrim;
                                    str13 = str11;
                                } else if ("02".equals(strSubstring2)) {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "visaMerchantId = " + strTrim);
                                    str15 = strTrim;
                                    str13 = str11;
                                } else {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "visaMerchantId = " + strTrim);
                                    str15 = strTrim;
                                    str13 = str11;
                                }
                                if (strSubstring.length() > length) {
                                    break;
                                    break;
                                }
                                strSubstring = strSubstring.substring(length);
                                i10 = length;
                            } else {
                                O0DWnU.zDWsfFRp("BharatQrHelper", "version = " + strTrim);
                                str13 = strTrim;
                            }
                            str14 = str12;
                            if (strSubstring.length() > length) {
                                break;
                                break;
                            }
                            strSubstring = strSubstring.substring(length);
                            i10 = length;
                        } else {
                            try {
                                length = strSubstring.length();
                                strTrim = strSubstring.substring(0, length).trim();
                                str11 = str13;
                                try {
                                    StringBuilder sb3 = new StringBuilder();
                                    str12 = str14;
                                    try {
                                        sb3.append("tag = ");
                                        sb3.append(strSubstring2);
                                        sb3.append(", len = ");
                                        sb3.append(length);
                                        sb3.append(", value = ");
                                        sb3.append(strTrim);
                                        sb3.append(", qr : ");
                                        sb3.append(strSubstring);
                                        O0DWnU.zDWsfFRp("BharatQrHelper", sb3.toString());
                                        if ("00".equals(strSubstring2)) {
                                            if (WebLogin.RESPONSE_CODE_SUCCESS.equals(strSubstring2)) {
                                                try {
                                                    O0DWnU.zDWsfFRp("BharatQrHelper", "initiationMethod = " + strTrim);
                                                    str14 = strTrim;
                                                    str13 = str11;
                                                } catch (Exception e10) {
                                                    e = e10;
                                                    str14 = strTrim;
                                                    str13 = str11;
                                                    Exception exc = e;
                                                    new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc.getClass().getSimpleName()).label(3, exc.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                    if (strSubstring.length() <= length) {
                                                        String str33 = str26;
                                                        str2 = str25;
                                                        str3 = str33;
                                                        str4 = str23;
                                                        str5 = str24;
                                                        str6 = str27;
                                                        str7 = str28;
                                                        str8 = str29;
                                                        str9 = str30;
                                                        str10 = str31;
                                                        n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                        xbU7b = xbU7bUYRSwDm;
                                                        mY3jR = mY3jROZ7qYn;
                                                        aAnYcst = aAnYcstRjljd6i;
                                                        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
                                                        rfq3aa8.z3luKc(str13);
                                                        rfq3aa8.jAM6dcNA(str14);
                                                        rfq3aa8.mK94T(str15);
                                                        rfq3aa8.c1pvtY(str16);
                                                        rfq3aa8.eImdmIyv(str17);
                                                        rfq3aa8.sMxPLer(str18);
                                                        rfq3aa8.oyaOvpOs(str19);
                                                        rfq3aa8.rtsRj(str20);
                                                        rfq3aa8.gA0EO(n1vNRFSd);
                                                        rfq3aa8.fk0tr(xbU7b);
                                                        rfq3aa8.qLLw0g(mY3jR);
                                                        rfq3aa8.n84TFkA9(str21);
                                                        rfq3aa8.jdF33N(str22);
                                                        rfq3aa8.wtGiK9b(str4);
                                                        rfq3aa8.uYRSwDm(str5);
                                                        rfq3aa8.rJCQt16(str2);
                                                        rfq3aa8.uTIfLNK0(str3);
                                                        rfq3aa8.yxejkub(str6);
                                                        rfq3aa8.eTQUrp(str7);
                                                        rfq3aa8.bsO5Vo(str8);
                                                        rfq3aa8.nyeBEo(str9);
                                                        rfq3aa8.q1ORKN(aAnYcst);
                                                        rfq3aa8.mTWLV(str10);
                                                        return rfq3aa8;
                                                    }
                                                    strSubstring = strSubstring.substring(length);
                                                    lNd998w = this;
                                                }
                                            } else if ("02".equals(strSubstring2) || "03".equals(strSubstring2)) {
                                                try {
                                                    O0DWnU.zDWsfFRp("BharatQrHelper", "visaMerchantId = " + strTrim);
                                                    str15 = strTrim;
                                                    str13 = str11;
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    str15 = strTrim;
                                                    str13 = str11;
                                                    str14 = str12;
                                                    Exception exc2 = e;
                                                    new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc2.getClass().getSimpleName()).label(3, exc2.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                    if (strSubstring.length() <= length) {
                                                        String str34 = str26;
                                                        str2 = str25;
                                                        str3 = str34;
                                                        str4 = str23;
                                                        str5 = str24;
                                                        str6 = str27;
                                                        str7 = str28;
                                                        str8 = str29;
                                                        str9 = str30;
                                                        str10 = str31;
                                                        n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                        xbU7b = xbU7bUYRSwDm;
                                                        mY3jR = mY3jROZ7qYn;
                                                        aAnYcst = aAnYcstRjljd6i;
                                                        RFQ3AA8 rfq3aa9 = new RFQ3AA8();
                                                        rfq3aa9.z3luKc(str13);
                                                        rfq3aa9.jAM6dcNA(str14);
                                                        rfq3aa9.mK94T(str15);
                                                        rfq3aa9.c1pvtY(str16);
                                                        rfq3aa9.eImdmIyv(str17);
                                                        rfq3aa9.sMxPLer(str18);
                                                        rfq3aa9.oyaOvpOs(str19);
                                                        rfq3aa9.rtsRj(str20);
                                                        rfq3aa9.gA0EO(n1vNRFSd);
                                                        rfq3aa9.fk0tr(xbU7b);
                                                        rfq3aa9.qLLw0g(mY3jR);
                                                        rfq3aa9.n84TFkA9(str21);
                                                        rfq3aa9.jdF33N(str22);
                                                        rfq3aa9.wtGiK9b(str4);
                                                        rfq3aa9.uYRSwDm(str5);
                                                        rfq3aa9.rJCQt16(str2);
                                                        rfq3aa9.uTIfLNK0(str3);
                                                        rfq3aa9.yxejkub(str6);
                                                        rfq3aa9.eTQUrp(str7);
                                                        rfq3aa9.bsO5Vo(str8);
                                                        rfq3aa9.nyeBEo(str9);
                                                        rfq3aa9.q1ORKN(aAnYcst);
                                                        rfq3aa9.mTWLV(str10);
                                                        return rfq3aa9;
                                                    }
                                                    strSubstring = strSubstring.substring(length);
                                                    lNd998w = this;
                                                }
                                            } else if ("04".equals(strSubstring2) || "05".equals(strSubstring2)) {
                                                try {
                                                    O0DWnU.zDWsfFRp("BharatQrHelper", "mastercardMerchantId = " + strTrim);
                                                    str16 = strTrim;
                                                    str13 = str11;
                                                } catch (Exception e12) {
                                                    e = e12;
                                                    str16 = strTrim;
                                                    str13 = str11;
                                                    str14 = str12;
                                                    Exception exc3 = e;
                                                    new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc3.getClass().getSimpleName()).label(3, exc3.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                    if (strSubstring.length() <= length) {
                                                        String str35 = str26;
                                                        str2 = str25;
                                                        str3 = str35;
                                                        str4 = str23;
                                                        str5 = str24;
                                                        str6 = str27;
                                                        str7 = str28;
                                                        str8 = str29;
                                                        str9 = str30;
                                                        str10 = str31;
                                                        n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                        xbU7b = xbU7bUYRSwDm;
                                                        mY3jR = mY3jROZ7qYn;
                                                        aAnYcst = aAnYcstRjljd6i;
                                                        RFQ3AA8 rfq3aa10 = new RFQ3AA8();
                                                        rfq3aa10.z3luKc(str13);
                                                        rfq3aa10.jAM6dcNA(str14);
                                                        rfq3aa10.mK94T(str15);
                                                        rfq3aa10.c1pvtY(str16);
                                                        rfq3aa10.eImdmIyv(str17);
                                                        rfq3aa10.sMxPLer(str18);
                                                        rfq3aa10.oyaOvpOs(str19);
                                                        rfq3aa10.rtsRj(str20);
                                                        rfq3aa10.gA0EO(n1vNRFSd);
                                                        rfq3aa10.fk0tr(xbU7b);
                                                        rfq3aa10.qLLw0g(mY3jR);
                                                        rfq3aa10.n84TFkA9(str21);
                                                        rfq3aa10.jdF33N(str22);
                                                        rfq3aa10.wtGiK9b(str4);
                                                        rfq3aa10.uYRSwDm(str5);
                                                        rfq3aa10.rJCQt16(str2);
                                                        rfq3aa10.uTIfLNK0(str3);
                                                        rfq3aa10.yxejkub(str6);
                                                        rfq3aa10.eTQUrp(str7);
                                                        rfq3aa10.bsO5Vo(str8);
                                                        rfq3aa10.nyeBEo(str9);
                                                        rfq3aa10.q1ORKN(aAnYcst);
                                                        rfq3aa10.mTWLV(str10);
                                                        return rfq3aa10;
                                                    }
                                                    strSubstring = strSubstring.substring(length);
                                                    lNd998w = this;
                                                }
                                            } else if ("06".equals(strSubstring2) || "07".equals(strSubstring2)) {
                                                try {
                                                    O0DWnU.zDWsfFRp("BharatQrHelper", "npciMerchantId = " + strTrim);
                                                    str17 = strTrim;
                                                    str13 = str11;
                                                } catch (Exception e13) {
                                                    e = e13;
                                                    str17 = strTrim;
                                                    str13 = str11;
                                                    str14 = str12;
                                                    Exception exc4 = e;
                                                    new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc4.getClass().getSimpleName()).label(3, exc4.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                    if (strSubstring.length() <= length) {
                                                        String str36 = str26;
                                                        str2 = str25;
                                                        str3 = str36;
                                                        str4 = str23;
                                                        str5 = str24;
                                                        str6 = str27;
                                                        str7 = str28;
                                                        str8 = str29;
                                                        str9 = str30;
                                                        str10 = str31;
                                                        n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                        xbU7b = xbU7bUYRSwDm;
                                                        mY3jR = mY3jROZ7qYn;
                                                        aAnYcst = aAnYcstRjljd6i;
                                                        RFQ3AA8 rfq3aa11 = new RFQ3AA8();
                                                        rfq3aa11.z3luKc(str13);
                                                        rfq3aa11.jAM6dcNA(str14);
                                                        rfq3aa11.mK94T(str15);
                                                        rfq3aa11.c1pvtY(str16);
                                                        rfq3aa11.eImdmIyv(str17);
                                                        rfq3aa11.sMxPLer(str18);
                                                        rfq3aa11.oyaOvpOs(str19);
                                                        rfq3aa11.rtsRj(str20);
                                                        rfq3aa11.gA0EO(n1vNRFSd);
                                                        rfq3aa11.fk0tr(xbU7b);
                                                        rfq3aa11.qLLw0g(mY3jR);
                                                        rfq3aa11.n84TFkA9(str21);
                                                        rfq3aa11.jdF33N(str22);
                                                        rfq3aa11.wtGiK9b(str4);
                                                        rfq3aa11.uYRSwDm(str5);
                                                        rfq3aa11.rJCQt16(str2);
                                                        rfq3aa11.uTIfLNK0(str3);
                                                        rfq3aa11.yxejkub(str6);
                                                        rfq3aa11.eTQUrp(str7);
                                                        rfq3aa11.bsO5Vo(str8);
                                                        rfq3aa11.nyeBEo(str9);
                                                        rfq3aa11.q1ORKN(aAnYcst);
                                                        rfq3aa11.mTWLV(str10);
                                                        return rfq3aa11;
                                                    }
                                                    strSubstring = strSubstring.substring(length);
                                                    lNd998w = this;
                                                }
                                            } else if ("08".equals(strSubstring2)) {
                                                String strSubstring3 = strTrim.substring(0, 11);
                                                try {
                                                    String strSubstring4 = strTrim.substring(11);
                                                    try {
                                                        O0DWnU.zDWsfFRp("BharatQrHelper", "merchantBankIfsc = " + strSubstring3 + " merchantAccountNumber = " + strSubstring4);
                                                        str20 = strSubstring4;
                                                        str19 = strSubstring3;
                                                        str13 = str11;
                                                    } catch (Exception e14) {
                                                        e = e14;
                                                        str20 = strSubstring4;
                                                        str19 = strSubstring3;
                                                        str13 = str11;
                                                        str14 = str12;
                                                        Exception exc5 = e;
                                                        new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc5.getClass().getSimpleName()).label(3, exc5.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                        if (strSubstring.length() <= length) {
                                                            String str37 = str26;
                                                            str2 = str25;
                                                            str3 = str37;
                                                            str4 = str23;
                                                            str5 = str24;
                                                            str6 = str27;
                                                            str7 = str28;
                                                            str8 = str29;
                                                            str9 = str30;
                                                            str10 = str31;
                                                            n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                            xbU7b = xbU7bUYRSwDm;
                                                            mY3jR = mY3jROZ7qYn;
                                                            aAnYcst = aAnYcstRjljd6i;
                                                            RFQ3AA8 rfq3aa12 = new RFQ3AA8();
                                                            rfq3aa12.z3luKc(str13);
                                                            rfq3aa12.jAM6dcNA(str14);
                                                            rfq3aa12.mK94T(str15);
                                                            rfq3aa12.c1pvtY(str16);
                                                            rfq3aa12.eImdmIyv(str17);
                                                            rfq3aa12.sMxPLer(str18);
                                                            rfq3aa12.oyaOvpOs(str19);
                                                            rfq3aa12.rtsRj(str20);
                                                            rfq3aa12.gA0EO(n1vNRFSd);
                                                            rfq3aa12.fk0tr(xbU7b);
                                                            rfq3aa12.qLLw0g(mY3jR);
                                                            rfq3aa12.n84TFkA9(str21);
                                                            rfq3aa12.jdF33N(str22);
                                                            rfq3aa12.wtGiK9b(str4);
                                                            rfq3aa12.uYRSwDm(str5);
                                                            rfq3aa12.rJCQt16(str2);
                                                            rfq3aa12.uTIfLNK0(str3);
                                                            rfq3aa12.yxejkub(str6);
                                                            rfq3aa12.eTQUrp(str7);
                                                            rfq3aa12.bsO5Vo(str8);
                                                            rfq3aa12.nyeBEo(str9);
                                                            rfq3aa12.q1ORKN(aAnYcst);
                                                            rfq3aa12.mTWLV(str10);
                                                            return rfq3aa12;
                                                        }
                                                        strSubstring = strSubstring.substring(length);
                                                        lNd998w = this;
                                                    }
                                                } catch (Exception e15) {
                                                    e = e15;
                                                }
                                            } else if ("11".equals(strSubstring2) || SFConstants.DEFAULT_RADIUS_YOUTUBE_WIDGET.equals(strSubstring2)) {
                                                try {
                                                    O0DWnU.zDWsfFRp("BharatQrHelper", "amexMerchantId = " + strTrim);
                                                    str18 = strTrim;
                                                    str13 = str11;
                                                } catch (Exception e16) {
                                                    e = e16;
                                                    str18 = strTrim;
                                                    str13 = str11;
                                                    str14 = str12;
                                                    Exception exc6 = e;
                                                    new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc6.getClass().getSimpleName()).label(3, exc6.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                    if (strSubstring.length() <= length) {
                                                        String str38 = str26;
                                                        str2 = str25;
                                                        str3 = str38;
                                                        str4 = str23;
                                                        str5 = str24;
                                                        str6 = str27;
                                                        str7 = str28;
                                                        str8 = str29;
                                                        str9 = str30;
                                                        str10 = str31;
                                                        n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                        xbU7b = xbU7bUYRSwDm;
                                                        mY3jR = mY3jROZ7qYn;
                                                        aAnYcst = aAnYcstRjljd6i;
                                                        RFQ3AA8 rfq3aa13 = new RFQ3AA8();
                                                        rfq3aa13.z3luKc(str13);
                                                        rfq3aa13.jAM6dcNA(str14);
                                                        rfq3aa13.mK94T(str15);
                                                        rfq3aa13.c1pvtY(str16);
                                                        rfq3aa13.eImdmIyv(str17);
                                                        rfq3aa13.sMxPLer(str18);
                                                        rfq3aa13.oyaOvpOs(str19);
                                                        rfq3aa13.rtsRj(str20);
                                                        rfq3aa13.gA0EO(n1vNRFSd);
                                                        rfq3aa13.fk0tr(xbU7b);
                                                        rfq3aa13.qLLw0g(mY3jR);
                                                        rfq3aa13.n84TFkA9(str21);
                                                        rfq3aa13.jdF33N(str22);
                                                        rfq3aa13.wtGiK9b(str4);
                                                        rfq3aa13.uYRSwDm(str5);
                                                        rfq3aa13.rJCQt16(str2);
                                                        rfq3aa13.uTIfLNK0(str3);
                                                        rfq3aa13.yxejkub(str6);
                                                        rfq3aa13.eTQUrp(str7);
                                                        rfq3aa13.bsO5Vo(str8);
                                                        rfq3aa13.nyeBEo(str9);
                                                        rfq3aa13.q1ORKN(aAnYcst);
                                                        rfq3aa13.mTWLV(str10);
                                                        return rfq3aa13;
                                                    }
                                                    strSubstring = strSubstring.substring(length);
                                                    lNd998w = this;
                                                }
                                            } else {
                                                if ("26".equals(strSubstring2)) {
                                                    n1vNRFSdUTIfLNK0 = lNd998w.uTIfLNK0(strTrim);
                                                } else if ("27".equals(strSubstring2)) {
                                                    xbU7bUYRSwDm = lNd998w.uYRSwDm(strTrim);
                                                } else if ("28".equals(strSubstring2)) {
                                                    mY3jROZ7qYn = lNd998w.oZ7qYn(strTrim);
                                                } else if ("52".equals(strSubstring2)) {
                                                    try {
                                                        O0DWnU.zDWsfFRp("BharatQrHelper", "merchantCategoryCode = " + strTrim);
                                                        str21 = strTrim;
                                                    } catch (Exception e17) {
                                                        e = e17;
                                                        str21 = strTrim;
                                                        str13 = str11;
                                                        str14 = str12;
                                                        Exception exc7 = e;
                                                        new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc7.getClass().getSimpleName()).label(3, exc7.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                        if (strSubstring.length() <= length) {
                                                            String str39 = str26;
                                                            str2 = str25;
                                                            str3 = str39;
                                                            str4 = str23;
                                                            str5 = str24;
                                                            str6 = str27;
                                                            str7 = str28;
                                                            str8 = str29;
                                                            str9 = str30;
                                                            str10 = str31;
                                                            n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                            xbU7b = xbU7bUYRSwDm;
                                                            mY3jR = mY3jROZ7qYn;
                                                            aAnYcst = aAnYcstRjljd6i;
                                                            RFQ3AA8 rfq3aa14 = new RFQ3AA8();
                                                            rfq3aa14.z3luKc(str13);
                                                            rfq3aa14.jAM6dcNA(str14);
                                                            rfq3aa14.mK94T(str15);
                                                            rfq3aa14.c1pvtY(str16);
                                                            rfq3aa14.eImdmIyv(str17);
                                                            rfq3aa14.sMxPLer(str18);
                                                            rfq3aa14.oyaOvpOs(str19);
                                                            rfq3aa14.rtsRj(str20);
                                                            rfq3aa14.gA0EO(n1vNRFSd);
                                                            rfq3aa14.fk0tr(xbU7b);
                                                            rfq3aa14.qLLw0g(mY3jR);
                                                            rfq3aa14.n84TFkA9(str21);
                                                            rfq3aa14.jdF33N(str22);
                                                            rfq3aa14.wtGiK9b(str4);
                                                            rfq3aa14.uYRSwDm(str5);
                                                            rfq3aa14.rJCQt16(str2);
                                                            rfq3aa14.uTIfLNK0(str3);
                                                            rfq3aa14.yxejkub(str6);
                                                            rfq3aa14.eTQUrp(str7);
                                                            rfq3aa14.bsO5Vo(str8);
                                                            rfq3aa14.nyeBEo(str9);
                                                            rfq3aa14.q1ORKN(aAnYcst);
                                                            rfq3aa14.mTWLV(str10);
                                                            return rfq3aa14;
                                                        }
                                                        strSubstring = strSubstring.substring(length);
                                                        lNd998w = this;
                                                    }
                                                } else if ("53".equals(strSubstring2)) {
                                                    try {
                                                        O0DWnU.zDWsfFRp("BharatQrHelper", "currencyCode = " + strTrim);
                                                        str22 = strTrim;
                                                    } catch (Exception e18) {
                                                        e = e18;
                                                        str22 = strTrim;
                                                        str13 = str11;
                                                        str14 = str12;
                                                        Exception exc8 = e;
                                                        new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc8.getClass().getSimpleName()).label(3, exc8.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                        if (strSubstring.length() <= length) {
                                                            String str310 = str26;
                                                            str2 = str25;
                                                            str3 = str310;
                                                            str4 = str23;
                                                            str5 = str24;
                                                            str6 = str27;
                                                            str7 = str28;
                                                            str8 = str29;
                                                            str9 = str30;
                                                            str10 = str31;
                                                            n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                            xbU7b = xbU7bUYRSwDm;
                                                            mY3jR = mY3jROZ7qYn;
                                                            aAnYcst = aAnYcstRjljd6i;
                                                            RFQ3AA8 rfq3aa15 = new RFQ3AA8();
                                                            rfq3aa15.z3luKc(str13);
                                                            rfq3aa15.jAM6dcNA(str14);
                                                            rfq3aa15.mK94T(str15);
                                                            rfq3aa15.c1pvtY(str16);
                                                            rfq3aa15.eImdmIyv(str17);
                                                            rfq3aa15.sMxPLer(str18);
                                                            rfq3aa15.oyaOvpOs(str19);
                                                            rfq3aa15.rtsRj(str20);
                                                            rfq3aa15.gA0EO(n1vNRFSd);
                                                            rfq3aa15.fk0tr(xbU7b);
                                                            rfq3aa15.qLLw0g(mY3jR);
                                                            rfq3aa15.n84TFkA9(str21);
                                                            rfq3aa15.jdF33N(str22);
                                                            rfq3aa15.wtGiK9b(str4);
                                                            rfq3aa15.uYRSwDm(str5);
                                                            rfq3aa15.rJCQt16(str2);
                                                            rfq3aa15.uTIfLNK0(str3);
                                                            rfq3aa15.yxejkub(str6);
                                                            rfq3aa15.eTQUrp(str7);
                                                            rfq3aa15.bsO5Vo(str8);
                                                            rfq3aa15.nyeBEo(str9);
                                                            rfq3aa15.q1ORKN(aAnYcst);
                                                            rfq3aa15.mTWLV(str10);
                                                            return rfq3aa15;
                                                        }
                                                        strSubstring = strSubstring.substring(length);
                                                        lNd998w = this;
                                                    }
                                                } else if ("54".equals(strSubstring2)) {
                                                    if (TextUtils.isEmpty(strTrim) || strTrim.equalsIgnoreCase(SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                                                        str13 = str11;
                                                        str14 = str12;
                                                        str23 = null;
                                                    } else {
                                                        String string = Double.valueOf(Double.parseDouble(strTrim)).toString();
                                                        try {
                                                            O0DWnU.zDWsfFRp("BharatQrHelper", "amount = " + strTrim);
                                                            str23 = string;
                                                        } catch (Exception e19) {
                                                            e = e19;
                                                            str23 = string;
                                                            str13 = str11;
                                                            str14 = str12;
                                                            Exception exc9 = e;
                                                            new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc9.getClass().getSimpleName()).label(3, exc9.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                            if (strSubstring.length() <= length) {
                                                                String str311 = str26;
                                                                str2 = str25;
                                                                str3 = str311;
                                                                str4 = str23;
                                                                str5 = str24;
                                                                str6 = str27;
                                                                str7 = str28;
                                                                str8 = str29;
                                                                str9 = str30;
                                                                str10 = str31;
                                                                n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                                xbU7b = xbU7bUYRSwDm;
                                                                mY3jR = mY3jROZ7qYn;
                                                                aAnYcst = aAnYcstRjljd6i;
                                                                RFQ3AA8 rfq3aa16 = new RFQ3AA8();
                                                                rfq3aa16.z3luKc(str13);
                                                                rfq3aa16.jAM6dcNA(str14);
                                                                rfq3aa16.mK94T(str15);
                                                                rfq3aa16.c1pvtY(str16);
                                                                rfq3aa16.eImdmIyv(str17);
                                                                rfq3aa16.sMxPLer(str18);
                                                                rfq3aa16.oyaOvpOs(str19);
                                                                rfq3aa16.rtsRj(str20);
                                                                rfq3aa16.gA0EO(n1vNRFSd);
                                                                rfq3aa16.fk0tr(xbU7b);
                                                                rfq3aa16.qLLw0g(mY3jR);
                                                                rfq3aa16.n84TFkA9(str21);
                                                                rfq3aa16.jdF33N(str22);
                                                                rfq3aa16.wtGiK9b(str4);
                                                                rfq3aa16.uYRSwDm(str5);
                                                                rfq3aa16.rJCQt16(str2);
                                                                rfq3aa16.uTIfLNK0(str3);
                                                                rfq3aa16.yxejkub(str6);
                                                                rfq3aa16.eTQUrp(str7);
                                                                rfq3aa16.bsO5Vo(str8);
                                                                rfq3aa16.nyeBEo(str9);
                                                                rfq3aa16.q1ORKN(aAnYcst);
                                                                rfq3aa16.mTWLV(str10);
                                                                return rfq3aa16;
                                                            }
                                                            strSubstring = strSubstring.substring(length);
                                                            lNd998w = this;
                                                        }
                                                    }
                                                } else if ("55".equals(strSubstring2)) {
                                                    try {
                                                        O0DWnU.zDWsfFRp("BharatQrHelper", "convenienceIndicator = " + strTrim);
                                                        str24 = strTrim;
                                                    } catch (Exception e20) {
                                                        e = e20;
                                                        str24 = strTrim;
                                                        str13 = str11;
                                                        str14 = str12;
                                                        Exception exc10 = e;
                                                        new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc10.getClass().getSimpleName()).label(3, exc10.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                        if (strSubstring.length() <= length) {
                                                            String str312 = str26;
                                                            str2 = str25;
                                                            str3 = str312;
                                                            str4 = str23;
                                                            str5 = str24;
                                                            str6 = str27;
                                                            str7 = str28;
                                                            str8 = str29;
                                                            str9 = str30;
                                                            str10 = str31;
                                                            n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                            xbU7b = xbU7bUYRSwDm;
                                                            mY3jR = mY3jROZ7qYn;
                                                            aAnYcst = aAnYcstRjljd6i;
                                                            RFQ3AA8 rfq3aa17 = new RFQ3AA8();
                                                            rfq3aa17.z3luKc(str13);
                                                            rfq3aa17.jAM6dcNA(str14);
                                                            rfq3aa17.mK94T(str15);
                                                            rfq3aa17.c1pvtY(str16);
                                                            rfq3aa17.eImdmIyv(str17);
                                                            rfq3aa17.sMxPLer(str18);
                                                            rfq3aa17.oyaOvpOs(str19);
                                                            rfq3aa17.rtsRj(str20);
                                                            rfq3aa17.gA0EO(n1vNRFSd);
                                                            rfq3aa17.fk0tr(xbU7b);
                                                            rfq3aa17.qLLw0g(mY3jR);
                                                            rfq3aa17.n84TFkA9(str21);
                                                            rfq3aa17.jdF33N(str22);
                                                            rfq3aa17.wtGiK9b(str4);
                                                            rfq3aa17.uYRSwDm(str5);
                                                            rfq3aa17.rJCQt16(str2);
                                                            rfq3aa17.uTIfLNK0(str3);
                                                            rfq3aa17.yxejkub(str6);
                                                            rfq3aa17.eTQUrp(str7);
                                                            rfq3aa17.bsO5Vo(str8);
                                                            rfq3aa17.nyeBEo(str9);
                                                            rfq3aa17.q1ORKN(aAnYcst);
                                                            rfq3aa17.mTWLV(str10);
                                                            return rfq3aa17;
                                                        }
                                                        strSubstring = strSubstring.substring(length);
                                                        lNd998w = this;
                                                    }
                                                } else if ("56".equals(strSubstring2)) {
                                                    try {
                                                        O0DWnU.zDWsfFRp("BharatQrHelper", "convenienceFee = " + strTrim);
                                                        str25 = strTrim;
                                                    } catch (Exception e21) {
                                                        e = e21;
                                                        str25 = strTrim;
                                                        str13 = str11;
                                                        str14 = str12;
                                                        Exception exc11 = e;
                                                        new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc11.getClass().getSimpleName()).label(3, exc11.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                        if (strSubstring.length() <= length) {
                                                            String str313 = str26;
                                                            str2 = str25;
                                                            str3 = str313;
                                                            str4 = str23;
                                                            str5 = str24;
                                                            str6 = str27;
                                                            str7 = str28;
                                                            str8 = str29;
                                                            str9 = str30;
                                                            str10 = str31;
                                                            n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                            xbU7b = xbU7bUYRSwDm;
                                                            mY3jR = mY3jROZ7qYn;
                                                            aAnYcst = aAnYcstRjljd6i;
                                                            RFQ3AA8 rfq3aa18 = new RFQ3AA8();
                                                            rfq3aa18.z3luKc(str13);
                                                            rfq3aa18.jAM6dcNA(str14);
                                                            rfq3aa18.mK94T(str15);
                                                            rfq3aa18.c1pvtY(str16);
                                                            rfq3aa18.eImdmIyv(str17);
                                                            rfq3aa18.sMxPLer(str18);
                                                            rfq3aa18.oyaOvpOs(str19);
                                                            rfq3aa18.rtsRj(str20);
                                                            rfq3aa18.gA0EO(n1vNRFSd);
                                                            rfq3aa18.fk0tr(xbU7b);
                                                            rfq3aa18.qLLw0g(mY3jR);
                                                            rfq3aa18.n84TFkA9(str21);
                                                            rfq3aa18.jdF33N(str22);
                                                            rfq3aa18.wtGiK9b(str4);
                                                            rfq3aa18.uYRSwDm(str5);
                                                            rfq3aa18.rJCQt16(str2);
                                                            rfq3aa18.uTIfLNK0(str3);
                                                            rfq3aa18.yxejkub(str6);
                                                            rfq3aa18.eTQUrp(str7);
                                                            rfq3aa18.bsO5Vo(str8);
                                                            rfq3aa18.nyeBEo(str9);
                                                            rfq3aa18.q1ORKN(aAnYcst);
                                                            rfq3aa18.mTWLV(str10);
                                                            return rfq3aa18;
                                                        }
                                                        strSubstring = strSubstring.substring(length);
                                                        lNd998w = this;
                                                    }
                                                } else if ("57".equals(strSubstring2)) {
                                                    try {
                                                        O0DWnU.zDWsfFRp("BharatQrHelper", "convenienceFeePercentage = " + strTrim);
                                                        str26 = strTrim;
                                                    } catch (Exception e22) {
                                                        e = e22;
                                                        str26 = strTrim;
                                                        str13 = str11;
                                                        str14 = str12;
                                                        Exception exc12 = e;
                                                        new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc12.getClass().getSimpleName()).label(3, exc12.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                        if (strSubstring.length() <= length) {
                                                            String str314 = str26;
                                                            str2 = str25;
                                                            str3 = str314;
                                                            str4 = str23;
                                                            str5 = str24;
                                                            str6 = str27;
                                                            str7 = str28;
                                                            str8 = str29;
                                                            str9 = str30;
                                                            str10 = str31;
                                                            n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                            xbU7b = xbU7bUYRSwDm;
                                                            mY3jR = mY3jROZ7qYn;
                                                            aAnYcst = aAnYcstRjljd6i;
                                                            RFQ3AA8 rfq3aa19 = new RFQ3AA8();
                                                            rfq3aa19.z3luKc(str13);
                                                            rfq3aa19.jAM6dcNA(str14);
                                                            rfq3aa19.mK94T(str15);
                                                            rfq3aa19.c1pvtY(str16);
                                                            rfq3aa19.eImdmIyv(str17);
                                                            rfq3aa19.sMxPLer(str18);
                                                            rfq3aa19.oyaOvpOs(str19);
                                                            rfq3aa19.rtsRj(str20);
                                                            rfq3aa19.gA0EO(n1vNRFSd);
                                                            rfq3aa19.fk0tr(xbU7b);
                                                            rfq3aa19.qLLw0g(mY3jR);
                                                            rfq3aa19.n84TFkA9(str21);
                                                            rfq3aa19.jdF33N(str22);
                                                            rfq3aa19.wtGiK9b(str4);
                                                            rfq3aa19.uYRSwDm(str5);
                                                            rfq3aa19.rJCQt16(str2);
                                                            rfq3aa19.uTIfLNK0(str3);
                                                            rfq3aa19.yxejkub(str6);
                                                            rfq3aa19.eTQUrp(str7);
                                                            rfq3aa19.bsO5Vo(str8);
                                                            rfq3aa19.nyeBEo(str9);
                                                            rfq3aa19.q1ORKN(aAnYcst);
                                                            rfq3aa19.mTWLV(str10);
                                                            return rfq3aa19;
                                                        }
                                                        strSubstring = strSubstring.substring(length);
                                                        lNd998w = this;
                                                    }
                                                } else if ("58".equals(strSubstring2)) {
                                                    try {
                                                        O0DWnU.zDWsfFRp("BharatQrHelper", "countryCode = " + strTrim);
                                                        str27 = strTrim;
                                                    } catch (Exception e23) {
                                                        e = e23;
                                                        str27 = strTrim;
                                                        str13 = str11;
                                                        str14 = str12;
                                                        Exception exc13 = e;
                                                        new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc13.getClass().getSimpleName()).label(3, exc13.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                        if (strSubstring.length() <= length) {
                                                            String str315 = str26;
                                                            str2 = str25;
                                                            str3 = str315;
                                                            str4 = str23;
                                                            str5 = str24;
                                                            str6 = str27;
                                                            str7 = str28;
                                                            str8 = str29;
                                                            str9 = str30;
                                                            str10 = str31;
                                                            n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                            xbU7b = xbU7bUYRSwDm;
                                                            mY3jR = mY3jROZ7qYn;
                                                            aAnYcst = aAnYcstRjljd6i;
                                                            RFQ3AA8 rfq3aa110 = new RFQ3AA8();
                                                            rfq3aa110.z3luKc(str13);
                                                            rfq3aa110.jAM6dcNA(str14);
                                                            rfq3aa110.mK94T(str15);
                                                            rfq3aa110.c1pvtY(str16);
                                                            rfq3aa110.eImdmIyv(str17);
                                                            rfq3aa110.sMxPLer(str18);
                                                            rfq3aa110.oyaOvpOs(str19);
                                                            rfq3aa110.rtsRj(str20);
                                                            rfq3aa110.gA0EO(n1vNRFSd);
                                                            rfq3aa110.fk0tr(xbU7b);
                                                            rfq3aa110.qLLw0g(mY3jR);
                                                            rfq3aa110.n84TFkA9(str21);
                                                            rfq3aa110.jdF33N(str22);
                                                            rfq3aa110.wtGiK9b(str4);
                                                            rfq3aa110.uYRSwDm(str5);
                                                            rfq3aa110.rJCQt16(str2);
                                                            rfq3aa110.uTIfLNK0(str3);
                                                            rfq3aa110.yxejkub(str6);
                                                            rfq3aa110.eTQUrp(str7);
                                                            rfq3aa110.bsO5Vo(str8);
                                                            rfq3aa110.nyeBEo(str9);
                                                            rfq3aa110.q1ORKN(aAnYcst);
                                                            rfq3aa110.mTWLV(str10);
                                                            return rfq3aa110;
                                                        }
                                                        strSubstring = strSubstring.substring(length);
                                                        lNd998w = this;
                                                    }
                                                } else if ("59".equals(strSubstring2)) {
                                                    try {
                                                        O0DWnU.zDWsfFRp("BharatQrHelper", "merchantName = " + strTrim);
                                                        str28 = strTrim;
                                                    } catch (Exception e24) {
                                                        e = e24;
                                                        str28 = strTrim;
                                                        str13 = str11;
                                                        str14 = str12;
                                                        Exception exc14 = e;
                                                        new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc14.getClass().getSimpleName()).label(3, exc14.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                        if (strSubstring.length() <= length) {
                                                            String str316 = str26;
                                                            str2 = str25;
                                                            str3 = str316;
                                                            str4 = str23;
                                                            str5 = str24;
                                                            str6 = str27;
                                                            str7 = str28;
                                                            str8 = str29;
                                                            str9 = str30;
                                                            str10 = str31;
                                                            n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                            xbU7b = xbU7bUYRSwDm;
                                                            mY3jR = mY3jROZ7qYn;
                                                            aAnYcst = aAnYcstRjljd6i;
                                                            RFQ3AA8 rfq3aa111 = new RFQ3AA8();
                                                            rfq3aa111.z3luKc(str13);
                                                            rfq3aa111.jAM6dcNA(str14);
                                                            rfq3aa111.mK94T(str15);
                                                            rfq3aa111.c1pvtY(str16);
                                                            rfq3aa111.eImdmIyv(str17);
                                                            rfq3aa111.sMxPLer(str18);
                                                            rfq3aa111.oyaOvpOs(str19);
                                                            rfq3aa111.rtsRj(str20);
                                                            rfq3aa111.gA0EO(n1vNRFSd);
                                                            rfq3aa111.fk0tr(xbU7b);
                                                            rfq3aa111.qLLw0g(mY3jR);
                                                            rfq3aa111.n84TFkA9(str21);
                                                            rfq3aa111.jdF33N(str22);
                                                            rfq3aa111.wtGiK9b(str4);
                                                            rfq3aa111.uYRSwDm(str5);
                                                            rfq3aa111.rJCQt16(str2);
                                                            rfq3aa111.uTIfLNK0(str3);
                                                            rfq3aa111.yxejkub(str6);
                                                            rfq3aa111.eTQUrp(str7);
                                                            rfq3aa111.bsO5Vo(str8);
                                                            rfq3aa111.nyeBEo(str9);
                                                            rfq3aa111.q1ORKN(aAnYcst);
                                                            rfq3aa111.mTWLV(str10);
                                                            return rfq3aa111;
                                                        }
                                                        strSubstring = strSubstring.substring(length);
                                                        lNd998w = this;
                                                    }
                                                } else if (SFMiYa.HOTEL_VIRTICAL_ID.equals(strSubstring2)) {
                                                    try {
                                                        O0DWnU.zDWsfFRp("BharatQrHelper", "merchantCity = " + strTrim);
                                                        str29 = strTrim;
                                                    } catch (Exception e25) {
                                                        e = e25;
                                                        str29 = strTrim;
                                                        str13 = str11;
                                                        str14 = str12;
                                                        Exception exc15 = e;
                                                        new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc15.getClass().getSimpleName()).label(3, exc15.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                        if (strSubstring.length() <= length) {
                                                            String str317 = str26;
                                                            str2 = str25;
                                                            str3 = str317;
                                                            str4 = str23;
                                                            str5 = str24;
                                                            str6 = str27;
                                                            str7 = str28;
                                                            str8 = str29;
                                                            str9 = str30;
                                                            str10 = str31;
                                                            n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                            xbU7b = xbU7bUYRSwDm;
                                                            mY3jR = mY3jROZ7qYn;
                                                            aAnYcst = aAnYcstRjljd6i;
                                                            RFQ3AA8 rfq3aa112 = new RFQ3AA8();
                                                            rfq3aa112.z3luKc(str13);
                                                            rfq3aa112.jAM6dcNA(str14);
                                                            rfq3aa112.mK94T(str15);
                                                            rfq3aa112.c1pvtY(str16);
                                                            rfq3aa112.eImdmIyv(str17);
                                                            rfq3aa112.sMxPLer(str18);
                                                            rfq3aa112.oyaOvpOs(str19);
                                                            rfq3aa112.rtsRj(str20);
                                                            rfq3aa112.gA0EO(n1vNRFSd);
                                                            rfq3aa112.fk0tr(xbU7b);
                                                            rfq3aa112.qLLw0g(mY3jR);
                                                            rfq3aa112.n84TFkA9(str21);
                                                            rfq3aa112.jdF33N(str22);
                                                            rfq3aa112.wtGiK9b(str4);
                                                            rfq3aa112.uYRSwDm(str5);
                                                            rfq3aa112.rJCQt16(str2);
                                                            rfq3aa112.uTIfLNK0(str3);
                                                            rfq3aa112.yxejkub(str6);
                                                            rfq3aa112.eTQUrp(str7);
                                                            rfq3aa112.bsO5Vo(str8);
                                                            rfq3aa112.nyeBEo(str9);
                                                            rfq3aa112.q1ORKN(aAnYcst);
                                                            rfq3aa112.mTWLV(str10);
                                                            return rfq3aa112;
                                                        }
                                                        strSubstring = strSubstring.substring(length);
                                                        lNd998w = this;
                                                    }
                                                } else if ("61".equals(strSubstring2)) {
                                                    try {
                                                        O0DWnU.zDWsfFRp("BharatQrHelper", "postalCode = " + strTrim);
                                                        str30 = strTrim;
                                                    } catch (Exception e26) {
                                                        e = e26;
                                                        str30 = strTrim;
                                                        str13 = str11;
                                                        str14 = str12;
                                                        Exception exc16 = e;
                                                        new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc16.getClass().getSimpleName()).label(3, exc16.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                        if (strSubstring.length() <= length) {
                                                            String str318 = str26;
                                                            str2 = str25;
                                                            str3 = str318;
                                                            str4 = str23;
                                                            str5 = str24;
                                                            str6 = str27;
                                                            str7 = str28;
                                                            str8 = str29;
                                                            str9 = str30;
                                                            str10 = str31;
                                                            n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                            xbU7b = xbU7bUYRSwDm;
                                                            mY3jR = mY3jROZ7qYn;
                                                            aAnYcst = aAnYcstRjljd6i;
                                                            RFQ3AA8 rfq3aa113 = new RFQ3AA8();
                                                            rfq3aa113.z3luKc(str13);
                                                            rfq3aa113.jAM6dcNA(str14);
                                                            rfq3aa113.mK94T(str15);
                                                            rfq3aa113.c1pvtY(str16);
                                                            rfq3aa113.eImdmIyv(str17);
                                                            rfq3aa113.sMxPLer(str18);
                                                            rfq3aa113.oyaOvpOs(str19);
                                                            rfq3aa113.rtsRj(str20);
                                                            rfq3aa113.gA0EO(n1vNRFSd);
                                                            rfq3aa113.fk0tr(xbU7b);
                                                            rfq3aa113.qLLw0g(mY3jR);
                                                            rfq3aa113.n84TFkA9(str21);
                                                            rfq3aa113.jdF33N(str22);
                                                            rfq3aa113.wtGiK9b(str4);
                                                            rfq3aa113.uYRSwDm(str5);
                                                            rfq3aa113.rJCQt16(str2);
                                                            rfq3aa113.uTIfLNK0(str3);
                                                            rfq3aa113.yxejkub(str6);
                                                            rfq3aa113.eTQUrp(str7);
                                                            rfq3aa113.bsO5Vo(str8);
                                                            rfq3aa113.nyeBEo(str9);
                                                            rfq3aa113.q1ORKN(aAnYcst);
                                                            rfq3aa113.mTWLV(str10);
                                                            return rfq3aa113;
                                                        }
                                                        strSubstring = strSubstring.substring(length);
                                                        lNd998w = this;
                                                    }
                                                } else if ("62".equals(strSubstring2)) {
                                                    aAnYcstRjljd6i = lNd998w.rjljd6i(strTrim);
                                                } else if ("63".equals(strSubstring2)) {
                                                    try {
                                                        O0DWnU.zDWsfFRp("BharatQrHelper", "crc = " + strTrim);
                                                        str31 = strTrim;
                                                    } catch (Exception e27) {
                                                        e = e27;
                                                        str31 = strTrim;
                                                        str13 = str11;
                                                        str14 = str12;
                                                        Exception exc17 = e;
                                                        new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc17.getClass().getSimpleName()).label(3, exc17.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                        if (strSubstring.length() <= length) {
                                                            String str319 = str26;
                                                            str2 = str25;
                                                            str3 = str319;
                                                            str4 = str23;
                                                            str5 = str24;
                                                            str6 = str27;
                                                            str7 = str28;
                                                            str8 = str29;
                                                            str9 = str30;
                                                            str10 = str31;
                                                            n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                            xbU7b = xbU7bUYRSwDm;
                                                            mY3jR = mY3jROZ7qYn;
                                                            aAnYcst = aAnYcstRjljd6i;
                                                            RFQ3AA8 rfq3aa114 = new RFQ3AA8();
                                                            rfq3aa114.z3luKc(str13);
                                                            rfq3aa114.jAM6dcNA(str14);
                                                            rfq3aa114.mK94T(str15);
                                                            rfq3aa114.c1pvtY(str16);
                                                            rfq3aa114.eImdmIyv(str17);
                                                            rfq3aa114.sMxPLer(str18);
                                                            rfq3aa114.oyaOvpOs(str19);
                                                            rfq3aa114.rtsRj(str20);
                                                            rfq3aa114.gA0EO(n1vNRFSd);
                                                            rfq3aa114.fk0tr(xbU7b);
                                                            rfq3aa114.qLLw0g(mY3jR);
                                                            rfq3aa114.n84TFkA9(str21);
                                                            rfq3aa114.jdF33N(str22);
                                                            rfq3aa114.wtGiK9b(str4);
                                                            rfq3aa114.uYRSwDm(str5);
                                                            rfq3aa114.rJCQt16(str2);
                                                            rfq3aa114.uTIfLNK0(str3);
                                                            rfq3aa114.yxejkub(str6);
                                                            rfq3aa114.eTQUrp(str7);
                                                            rfq3aa114.bsO5Vo(str8);
                                                            rfq3aa114.nyeBEo(str9);
                                                            rfq3aa114.q1ORKN(aAnYcst);
                                                            rfq3aa114.mTWLV(str10);
                                                            return rfq3aa114;
                                                        }
                                                        strSubstring = strSubstring.substring(length);
                                                        lNd998w = this;
                                                    }
                                                }
                                                str13 = str11;
                                            }
                                            if (strSubstring.length() > length) {
                                                break;
                                            }
                                            strSubstring = strSubstring.substring(length);
                                            i10 = length;
                                        } else {
                                            try {
                                                O0DWnU.zDWsfFRp("BharatQrHelper", "version = " + strTrim);
                                                str13 = strTrim;
                                            } catch (Exception e28) {
                                                e = e28;
                                                str13 = strTrim;
                                                str14 = str12;
                                                Exception exc18 = e;
                                                new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc18.getClass().getSimpleName()).label(3, exc18.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                                if (strSubstring.length() <= length) {
                                                    String str3110 = str26;
                                                    str2 = str25;
                                                    str3 = str3110;
                                                    str4 = str23;
                                                    str5 = str24;
                                                    str6 = str27;
                                                    str7 = str28;
                                                    str8 = str29;
                                                    str9 = str30;
                                                    str10 = str31;
                                                    n1vNRFSd = n1vNRFSdUTIfLNK0;
                                                    xbU7b = xbU7bUYRSwDm;
                                                    mY3jR = mY3jROZ7qYn;
                                                    aAnYcst = aAnYcstRjljd6i;
                                                    RFQ3AA8 rfq3aa115 = new RFQ3AA8();
                                                    rfq3aa115.z3luKc(str13);
                                                    rfq3aa115.jAM6dcNA(str14);
                                                    rfq3aa115.mK94T(str15);
                                                    rfq3aa115.c1pvtY(str16);
                                                    rfq3aa115.eImdmIyv(str17);
                                                    rfq3aa115.sMxPLer(str18);
                                                    rfq3aa115.oyaOvpOs(str19);
                                                    rfq3aa115.rtsRj(str20);
                                                    rfq3aa115.gA0EO(n1vNRFSd);
                                                    rfq3aa115.fk0tr(xbU7b);
                                                    rfq3aa115.qLLw0g(mY3jR);
                                                    rfq3aa115.n84TFkA9(str21);
                                                    rfq3aa115.jdF33N(str22);
                                                    rfq3aa115.wtGiK9b(str4);
                                                    rfq3aa115.uYRSwDm(str5);
                                                    rfq3aa115.rJCQt16(str2);
                                                    rfq3aa115.uTIfLNK0(str3);
                                                    rfq3aa115.yxejkub(str6);
                                                    rfq3aa115.eTQUrp(str7);
                                                    rfq3aa115.bsO5Vo(str8);
                                                    rfq3aa115.nyeBEo(str9);
                                                    rfq3aa115.q1ORKN(aAnYcst);
                                                    rfq3aa115.mTWLV(str10);
                                                    return rfq3aa115;
                                                }
                                                strSubstring = strSubstring.substring(length);
                                                lNd998w = this;
                                            }
                                        }
                                        str14 = str12;
                                        if (strSubstring.length() > length) {
                                            break;
                                            break;
                                        }
                                        strSubstring = strSubstring.substring(length);
                                        i10 = length;
                                    } catch (Exception e29) {
                                        e = e29;
                                    }
                                } catch (Exception e30) {
                                    e = e30;
                                }
                            } catch (Exception e31) {
                                e = e31;
                                Exception exc19 = e;
                                new AnalyticsEventBuilder("Bharat QR Parsing failed Event").action("bharat_qr_parsing_failed").category("bharat_qr").screenName("BharatQrHelper").label(1, strSubstring).label(2, exc19.getClass().getSimpleName()).label(3, exc19.getLocalizedMessage()).send(QChIE25g.zDWsfFRp().ivfTYNl().getApplicationContext());
                                if (strSubstring.length() <= length) {
                                    String str3111 = str26;
                                    str2 = str25;
                                    str3 = str3111;
                                    str4 = str23;
                                    str5 = str24;
                                    str6 = str27;
                                    str7 = str28;
                                    str8 = str29;
                                    str9 = str30;
                                    str10 = str31;
                                    n1vNRFSd = n1vNRFSdUTIfLNK0;
                                    xbU7b = xbU7bUYRSwDm;
                                    mY3jR = mY3jROZ7qYn;
                                    aAnYcst = aAnYcstRjljd6i;
                                    RFQ3AA8 rfq3aa116 = new RFQ3AA8();
                                    rfq3aa116.z3luKc(str13);
                                    rfq3aa116.jAM6dcNA(str14);
                                    rfq3aa116.mK94T(str15);
                                    rfq3aa116.c1pvtY(str16);
                                    rfq3aa116.eImdmIyv(str17);
                                    rfq3aa116.sMxPLer(str18);
                                    rfq3aa116.oyaOvpOs(str19);
                                    rfq3aa116.rtsRj(str20);
                                    rfq3aa116.gA0EO(n1vNRFSd);
                                    rfq3aa116.fk0tr(xbU7b);
                                    rfq3aa116.qLLw0g(mY3jR);
                                    rfq3aa116.n84TFkA9(str21);
                                    rfq3aa116.jdF33N(str22);
                                    rfq3aa116.wtGiK9b(str4);
                                    rfq3aa116.uYRSwDm(str5);
                                    rfq3aa116.rJCQt16(str2);
                                    rfq3aa116.uTIfLNK0(str3);
                                    rfq3aa116.yxejkub(str6);
                                    rfq3aa116.eTQUrp(str7);
                                    rfq3aa116.bsO5Vo(str8);
                                    rfq3aa116.nyeBEo(str9);
                                    rfq3aa116.q1ORKN(aAnYcst);
                                    rfq3aa116.mTWLV(str10);
                                    return rfq3aa116;
                                }
                                strSubstring = strSubstring.substring(length);
                                lNd998w = this;
                                i10 = length;
                            }
                        }
                    } catch (Exception e32) {
                        e = e32;
                    }
                } catch (Exception e33) {
                    e = e33;
                    length = i10;
                }
            }
            RFQ3AA8 rfq3aa117 = new RFQ3AA8();
            rfq3aa117.z3luKc(str13);
            rfq3aa117.jAM6dcNA(str14);
            rfq3aa117.mK94T(str15);
            rfq3aa117.c1pvtY(str16);
            rfq3aa117.eImdmIyv(str17);
            rfq3aa117.sMxPLer(str18);
            rfq3aa117.oyaOvpOs(str19);
            rfq3aa117.rtsRj(str20);
            rfq3aa117.gA0EO(n1vNRFSd);
            rfq3aa117.fk0tr(xbU7b);
            rfq3aa117.qLLw0g(mY3jR);
            rfq3aa117.n84TFkA9(str21);
            rfq3aa117.jdF33N(str22);
            rfq3aa117.wtGiK9b(str4);
            rfq3aa117.uYRSwDm(str5);
            rfq3aa117.rJCQt16(str2);
            rfq3aa117.uTIfLNK0(str3);
            rfq3aa117.yxejkub(str6);
            rfq3aa117.eTQUrp(str7);
            rfq3aa117.bsO5Vo(str8);
            rfq3aa117.nyeBEo(str9);
            rfq3aa117.q1ORKN(aAnYcst);
            rfq3aa117.mTWLV(str10);
            return rfq3aa117;
        }
        String str3112 = str26;
        str2 = str25;
        str3 = str3112;
        str4 = str23;
        str5 = str24;
        str6 = str27;
        str7 = str28;
        str8 = str29;
        str9 = str30;
        str10 = str31;
        n1vNRFSd = n1vNRFSdUTIfLNK0;
        xbU7b = xbU7bUYRSwDm;
        mY3jR = mY3jROZ7qYn;
        aAnYcst = aAnYcstRjljd6i;
        RFQ3AA8 rfq3aa118 = new RFQ3AA8();
        rfq3aa118.z3luKc(str13);
        rfq3aa118.jAM6dcNA(str14);
        rfq3aa118.mK94T(str15);
        rfq3aa118.c1pvtY(str16);
        rfq3aa118.eImdmIyv(str17);
        rfq3aa118.sMxPLer(str18);
        rfq3aa118.oyaOvpOs(str19);
        rfq3aa118.rtsRj(str20);
        rfq3aa118.gA0EO(n1vNRFSd);
        rfq3aa118.fk0tr(xbU7b);
        rfq3aa118.qLLw0g(mY3jR);
        rfq3aa118.n84TFkA9(str21);
        rfq3aa118.jdF33N(str22);
        rfq3aa118.wtGiK9b(str4);
        rfq3aa118.uYRSwDm(str5);
        rfq3aa118.rJCQt16(str2);
        rfq3aa118.uTIfLNK0(str3);
        rfq3aa118.yxejkub(str6);
        rfq3aa118.eTQUrp(str7);
        rfq3aa118.bsO5Vo(str8);
        rfq3aa118.nyeBEo(str9);
        rfq3aa118.q1ORKN(aAnYcst);
        rfq3aa118.mTWLV(str10);
        return rfq3aa118;
    }

    public boolean rJCQt16(Context context, RFQ3AA8 rfq3aa8) {
        return UpiGTMLoader.pv6OM().lyNDS() ? rtsRj(context, rfq3aa8) : jAM6dcNA(context, rfq3aa8);
    }

    public final AAnYcst rjljd6i(String str) {
        AAnYcst aAnYcst = new AAnYcst();
        while (!TextUtils.isEmpty(str) && str.length() > 1) {
            String strSubstring = str.substring(0, 2);
            String strSubstring2 = str.substring(2);
            int length = Integer.parseInt(strSubstring2.substring(0, 2));
            String strSubstring3 = strSubstring2.substring(2);
            if (length > strSubstring3.length()) {
                length = strSubstring3.length();
            }
            String strSubstring4 = strSubstring3.substring(0, length);
            if (WebLogin.RESPONSE_CODE_SUCCESS.equals(strSubstring)) {
                aAnYcst.aXYSYCVY(strSubstring4);
                O0DWnU.zDWsfFRp("BharatQrHelper", "BillNumber = " + strSubstring4);
            } else if ("02".equals(strSubstring)) {
                aAnYcst.ivfTYNl(strSubstring4);
                O0DWnU.zDWsfFRp("BharatQrHelper", "MobileNumber = " + strSubstring4);
            } else if ("03".equals(strSubstring)) {
                aAnYcst.oZ7qYn(strSubstring4);
                O0DWnU.zDWsfFRp("BharatQrHelper", "StoreId = " + strSubstring4);
            } else if ("04".equals(strSubstring)) {
                aAnYcst.zDWsfFRp(strSubstring4);
                O0DWnU.zDWsfFRp("BharatQrHelper", "LoyaltyNumber = " + strSubstring4);
            } else if ("05".equals(strSubstring)) {
                aAnYcst.dUI84(strSubstring4);
                O0DWnU.zDWsfFRp("BharatQrHelper", "ReferenceId = " + strSubstring4);
            } else if ("06".equals(strSubstring)) {
                aAnYcst.eLbhX59K(strSubstring4);
                O0DWnU.zDWsfFRp("BharatQrHelper", "ConsumerId = " + strSubstring4);
            } else if ("07".equals(strSubstring)) {
                aAnYcst.rjljd6i(strSubstring4);
                O0DWnU.zDWsfFRp("BharatQrHelper", "TerminalId = " + strSubstring4);
            } else if ("08".equals(strSubstring)) {
                if (strSubstring4.contains("***")) {
                    aAnYcst.osx7Pl0E(null);
                } else {
                    aAnYcst.osx7Pl0E(strSubstring4);
                }
                O0DWnU.zDWsfFRp("BharatQrHelper", "Purpose = " + strSubstring4);
            }
            if (strSubstring3.length() <= length) {
                break;
            }
            str = strSubstring3.substring(length);
        }
        return aAnYcst;
    }

    public boolean rtsRj(Context context, RFQ3AA8 rfq3aa8) {
        if (rfq3aa8.rjljd6i() != null && !TextUtils.isEmpty(rfq3aa8.rjljd6i().eszJ2B0a())) {
            return true;
        }
        if (TextUtils.isEmpty(rfq3aa8.eLbhX59K()) || TextUtils.isEmpty(rfq3aa8.zDWsfFRp())) {
            return (rfq3aa8.eszJ2B0a() == null || TextUtils.isEmpty(rfq3aa8.eszJ2B0a().eszJ2B0a())) ? false : true;
        }
        return true;
    }

    public N1vNRFSd uTIfLNK0(String str) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        while (!TextUtils.isEmpty(str)) {
            String strSubstring = str.substring(0, 2);
            String strSubstring2 = str.substring(2);
            int i10 = Integer.parseInt(strSubstring2.substring(0, 2));
            String strSubstring3 = strSubstring2.substring(2);
            String strSubstring4 = strSubstring3.substring(0, i10);
            if ("00".equals(strSubstring)) {
                n1vNRFSd.ivfTYNl(strSubstring4);
                O0DWnU.zDWsfFRp("BharatQrHelper", "UpiRupayId = " + strSubstring4);
            } else if (WebLogin.RESPONSE_CODE_SUCCESS.equals(strSubstring)) {
                n1vNRFSd.eLbhX59K(strSubstring4);
                O0DWnU.zDWsfFRp("BharatQrHelper", "UpiAddress = " + strSubstring4);
            } else if ("02".equals(strSubstring)) {
                if (TextUtils.isEmpty(strSubstring4) || strSubstring4.equalsIgnoreCase(SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                    n1vNRFSd.zDWsfFRp(null);
                } else {
                    n1vNRFSd.zDWsfFRp(strSubstring4);
                }
                O0DWnU.zDWsfFRp("BharatQrHelper", "UpiMinimumAmount = " + strSubstring4);
            }
            if (strSubstring3.length() <= i10) {
                break;
            }
            str = strSubstring3.substring(i10);
        }
        return n1vNRFSd;
    }

    public final XbU7b uYRSwDm(String str) {
        XbU7b xbU7b = new XbU7b();
        while (!TextUtils.isEmpty(str)) {
            String strSubstring = str.substring(0, 2);
            String strTrim = str.substring(2).trim();
            int i10 = Integer.parseInt(strTrim.substring(0, 2));
            String strTrim2 = strTrim.substring(2).trim();
            String strTrim3 = strTrim2.substring(0, i10).trim();
            if ("00".equals(strSubstring)) {
                xbU7b.zDWsfFRp(strTrim3);
                O0DWnU.zDWsfFRp("BharatQrHelper", "UpiReferenceRupayId = " + strTrim3);
            } else if (WebLogin.RESPONSE_CODE_SUCCESS.equals(strSubstring)) {
                xbU7b.eLbhX59K(strTrim3);
                O0DWnU.zDWsfFRp("BharatQrHelper", "TransactionReference = " + strTrim3);
            } else if ("02".equals(strSubstring)) {
                xbU7b.ivfTYNl(strTrim3);
                O0DWnU.zDWsfFRp("BharatQrHelper", "UrlReference = " + strTrim3);
            }
            if (strTrim2.length() <= i10) {
                break;
            }
            str = strTrim2.substring(i10);
        }
        return xbU7b;
    }

    public String yxejkub(String str) {
        try {
            if (dUI84(str)) {
                RFQ3AA8 rfq3aa8ZPJpxWz = zPJpxWz(str);
                if (rJCQt16(null, rfq3aa8ZPJpxWz)) {
                    return aXYSYCVY(rfq3aa8ZPJpxWz);
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public String zDWsfFRp(RFQ3AA8 rfq3aa8) throws Exception {
        if (rfq3aa8 == null) {
            throw new Exception();
        }
        Uri.Builder builderAuthority = new Uri.Builder().scheme("upi").authority("pay");
        if (rfq3aa8.rjljd6i() != null && !TextUtils.isEmpty(rfq3aa8.rjljd6i().eszJ2B0a())) {
            builderAuthority.appendQueryParameter("pa", rfq3aa8.rjljd6i().eszJ2B0a());
        } else if (!TextUtils.isEmpty(rfq3aa8.zDWsfFRp()) && !TextUtils.isEmpty(rfq3aa8.eLbhX59K())) {
            builderAuthority.appendQueryParameter("pa", rfq3aa8.eLbhX59K() + "@" + rfq3aa8.zDWsfFRp() + ".ifsc.npci");
        } else {
            if (rfq3aa8.eszJ2B0a() == null || TextUtils.isEmpty(rfq3aa8.eszJ2B0a().eszJ2B0a())) {
                throw new Exception();
            }
            builderAuthority.appendQueryParameter("pa", rfq3aa8.eszJ2B0a().eszJ2B0a() + "@aadhaar.npci");
        }
        if (rfq3aa8.rjljd6i() != null && !TextUtils.isEmpty(rfq3aa8.rjljd6i().aXYSYCVY())) {
            builderAuthority.appendQueryParameter("mam", rfq3aa8.rjljd6i().aXYSYCVY());
        }
        if (rfq3aa8.zPJpxWz() != null && !TextUtils.isEmpty(rfq3aa8.zPJpxWz().eszJ2B0a())) {
            builderAuthority.appendQueryParameter("tr", rfq3aa8.zPJpxWz().eszJ2B0a());
        }
        if (rfq3aa8.zPJpxWz() != null && !TextUtils.isEmpty(rfq3aa8.zPJpxWz().aXYSYCVY())) {
            builderAuthority.appendQueryParameter("url", rfq3aa8.zPJpxWz().aXYSYCVY());
        }
        if (!TextUtils.isEmpty(rfq3aa8.ivfTYNl())) {
            builderAuthority.appendQueryParameter("mc", rfq3aa8.ivfTYNl());
        }
        if (!TextUtils.isEmpty(rfq3aa8.oZ7qYn())) {
            builderAuthority.appendQueryParameter("cu", rfq3aa8.oZ7qYn());
        }
        if (!TextUtils.isEmpty(rfq3aa8.dUI84())) {
            builderAuthority.appendQueryParameter("am", rfq3aa8.dUI84());
        }
        if (!TextUtils.isEmpty(rfq3aa8.osx7Pl0E())) {
            builderAuthority.appendQueryParameter("pn", rfq3aa8.osx7Pl0E());
        }
        if (rfq3aa8.aXYSYCVY() != null && !TextUtils.isEmpty(rfq3aa8.aXYSYCVY().eszJ2B0a())) {
            builderAuthority.appendQueryParameter("tn", rfq3aa8.aXYSYCVY().eszJ2B0a());
        }
        builderAuthority.appendQueryParameter("bharatqr", "1");
        String string = builderAuthority.build().toString();
        O0DWnU.eszJ2B0a("BharatQrHelper", "UPI Deeplink - " + string);
        return string;
    }

    public RFQ3AA8 zPJpxWz(String str) {
        return UpiGTMLoader.pv6OM().lyNDS() ? q1ORKN(str) : qLLw0g(str);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x03d3 A[LOOP:0: B:5:0x002d->B:112:0x03d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x03db A[SYNTHETIC] */
    public RFQ3AA8 qLLw0g(String str) throws Exception {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        N1vNRFSd n1vNRFSd;
        XbU7b xbU7b;
        MY3jR mY3jR;
        AAnYcst aAnYcst;
        if (TextUtils.isEmpty(str)) {
            throw new Exception();
        }
        String str7 = "";
        String str8 = str7;
        String str9 = str8;
        String strTrim = str9;
        String str10 = strTrim;
        String str11 = str10;
        String strSubstring = str11;
        String strSubstring2 = strSubstring;
        String str12 = strSubstring2;
        String str13 = str12;
        String string = str13;
        String str14 = string;
        String str15 = str14;
        String str16 = str15;
        String str17 = str16;
        String str18 = str17;
        String str19 = str18;
        String str20 = str19;
        String str21 = str20;
        N1vNRFSd n1vNRFSdUTIfLNK0 = null;
        XbU7b xbU7bUYRSwDm = null;
        MY3jR mY3jROZ7qYn = null;
        AAnYcst aAnYcstRjljd6i = null;
        String strSubstring3 = str;
        while (true) {
            if (!TextUtils.isEmpty(strSubstring3)) {
                StringBuilder sb2 = new StringBuilder();
                String str22 = str7;
                sb2.append("qr = ");
                sb2.append(strSubstring3);
                O0DWnU.zDWsfFRp("BharatQrHelper", sb2.toString());
                String str23 = str8;
                String str24 = str9;
                String strSubstring4 = strSubstring3.substring(0, 2);
                String strTrim2 = strSubstring3.substring(2).trim();
                int length = Integer.parseInt(strTrim2.substring(0, 2));
                String strTrim3 = strTrim2.substring(2).trim();
                if (length > strTrim3.length()) {
                    length = strTrim3.length();
                }
                String str25 = strTrim;
                strTrim = strTrim3.substring(0, length).trim();
                StringBuilder sb3 = new StringBuilder();
                String str26 = str10;
                sb3.append("tag = ");
                sb3.append(strSubstring4);
                sb3.append(", len = ");
                sb3.append(length);
                sb3.append(", value = ");
                sb3.append(strTrim);
                sb3.append(", qr : ");
                sb3.append(strTrim3);
                O0DWnU.zDWsfFRp("BharatQrHelper", sb3.toString());
                if (!"00".equals(strSubstring4)) {
                    if (!WebLogin.RESPONSE_CODE_SUCCESS.equals(strSubstring4)) {
                        if ("02".equals(strSubstring4) || "03".equals(strSubstring4)) {
                            O0DWnU.zDWsfFRp("BharatQrHelper", "visaMerchantId = " + strTrim);
                            str7 = str22;
                            str9 = strTrim;
                            str10 = str26;
                            strTrim = str25;
                        } else if ("04".equals(strSubstring4) || "05".equals(strSubstring4)) {
                            O0DWnU.zDWsfFRp("BharatQrHelper", "mastercardMerchantId = " + strTrim);
                            str7 = str22;
                            str9 = str24;
                            str10 = str26;
                        } else {
                            if ("06".equals(strSubstring4) || "07".equals(strSubstring4)) {
                                O0DWnU.zDWsfFRp("BharatQrHelper", "npciMerchantId = " + strTrim);
                                str7 = str22;
                                str10 = strTrim;
                                str9 = str24;
                            } else {
                                if ("08".equals(strSubstring4)) {
                                    if (UpiGTMLoader.pv6OM().zPJpxWz()) {
                                        try {
                                            strSubstring = strTrim.substring(0, 11);
                                            strSubstring2 = strTrim.substring(11);
                                        } catch (Exception e10) {
                                            O0DWnU.eszJ2B0a("BharatQrHelper", "BQ IFSC substring exception: " + e10.getMessage());
                                        }
                                    } else {
                                        strSubstring = strTrim.substring(0, 11);
                                        strSubstring2 = strTrim.substring(11);
                                    }
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "merchantBankIfsc = " + strSubstring + " merchantAccountNumber = " + strSubstring2);
                                } else if ("11".equals(strSubstring4) || SFConstants.DEFAULT_RADIUS_YOUTUBE_WIDGET.equals(strSubstring4)) {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "amexMerchantId = " + strTrim);
                                    str7 = str22;
                                    str11 = strTrim;
                                } else if ("26".equals(strSubstring4)) {
                                    n1vNRFSdUTIfLNK0 = uTIfLNK0(strTrim);
                                } else if ("27".equals(strSubstring4)) {
                                    xbU7bUYRSwDm = uYRSwDm(strTrim);
                                } else if ("28".equals(strSubstring4)) {
                                    mY3jROZ7qYn = oZ7qYn(strTrim);
                                } else if ("52".equals(strSubstring4)) {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "merchantCategoryCode = " + strTrim);
                                    str7 = str22;
                                    str12 = strTrim;
                                } else if ("53".equals(strSubstring4)) {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "currencyCode = " + strTrim);
                                    str7 = str22;
                                    str13 = strTrim;
                                } else if ("54".equals(strSubstring4)) {
                                    if (TextUtils.isEmpty(strTrim) || strTrim.equalsIgnoreCase(SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
                                        string = null;
                                    } else {
                                        try {
                                            string = Double.valueOf(Double.parseDouble(strTrim)).toString();
                                        } catch (NumberFormatException e11) {
                                            ZKBAd.zDWsfFRp(e11);
                                        }
                                    }
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "amount = " + strTrim);
                                } else if ("55".equals(strSubstring4)) {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "convenienceIndicator = " + strTrim);
                                    str7 = str22;
                                    str14 = strTrim;
                                } else if ("56".equals(strSubstring4)) {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "convenienceFee = " + strTrim);
                                    str7 = str22;
                                    str15 = strTrim;
                                } else if ("57".equals(strSubstring4)) {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "convenienceFeePercentage = " + strTrim);
                                    str7 = str22;
                                    str16 = strTrim;
                                } else if ("58".equals(strSubstring4)) {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "countryCode = " + strTrim);
                                    str7 = str22;
                                    str17 = strTrim;
                                } else if ("59".equals(strSubstring4)) {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "merchantName = " + strTrim);
                                    str7 = str22;
                                    str18 = strTrim;
                                } else if (SFMiYa.HOTEL_VIRTICAL_ID.equals(strSubstring4)) {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "merchantCity = " + strTrim);
                                    str7 = str22;
                                    str19 = strTrim;
                                } else if ("61".equals(strSubstring4)) {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "postalCode = " + strTrim);
                                    str7 = str22;
                                    str20 = strTrim;
                                } else if ("62".equals(strSubstring4)) {
                                    aAnYcstRjljd6i = rjljd6i(strTrim);
                                } else if ("63".equals(strSubstring4)) {
                                    O0DWnU.zDWsfFRp("BharatQrHelper", "crc = " + strTrim);
                                    str7 = str22;
                                    str21 = strTrim;
                                }
                                str7 = str22;
                            }
                            strTrim = str25;
                        }
                        if (strTrim3.length() > length) {
                            String str27 = str18;
                            str2 = str16;
                            str3 = str27;
                            str4 = str19;
                            str5 = str20;
                            str6 = str21;
                            n1vNRFSd = n1vNRFSdUTIfLNK0;
                            xbU7b = xbU7bUYRSwDm;
                            mY3jR = mY3jROZ7qYn;
                            aAnYcst = aAnYcstRjljd6i;
                            str8 = str23;
                            break;
                        }
                        strSubstring3 = strTrim3.substring(length);
                        str8 = str23;
                    } else {
                        O0DWnU.zDWsfFRp("BharatQrHelper", "initiationMethod = " + strTrim);
                        str7 = str22;
                        str23 = strTrim;
                    }
                } else {
                    O0DWnU.zDWsfFRp("BharatQrHelper", jGfEYZZVjlBl.oqfNR + strTrim);
                    str7 = strTrim;
                }
                str9 = str24;
                str10 = str26;
                strTrim = str25;
                if (strTrim3.length() > length) {
                    String str28 = str18;
                    str2 = str16;
                    str3 = str28;
                    str4 = str19;
                    str5 = str20;
                    str6 = str21;
                    n1vNRFSd = n1vNRFSdUTIfLNK0;
                    xbU7b = xbU7bUYRSwDm;
                    mY3jR = mY3jROZ7qYn;
                    aAnYcst = aAnYcstRjljd6i;
                    str8 = str23;
                    break;
                }
                strSubstring3 = strTrim3.substring(length);
                str8 = str23;
            } else {
                String str29 = str18;
                str2 = str16;
                str3 = str29;
                str4 = str19;
                str5 = str20;
                str6 = str21;
                n1vNRFSd = n1vNRFSdUTIfLNK0;
                xbU7b = xbU7bUYRSwDm;
                mY3jR = mY3jROZ7qYn;
                aAnYcst = aAnYcstRjljd6i;
                break;
            }
        }
        String str30 = str15;
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        rfq3aa8.z3luKc(str7);
        rfq3aa8.jAM6dcNA(str8);
        rfq3aa8.mK94T(str9);
        rfq3aa8.c1pvtY(strTrim);
        rfq3aa8.eImdmIyv(str10);
        rfq3aa8.sMxPLer(str11);
        rfq3aa8.oyaOvpOs(strSubstring);
        rfq3aa8.rtsRj(strSubstring2);
        rfq3aa8.gA0EO(n1vNRFSd);
        rfq3aa8.fk0tr(xbU7b);
        rfq3aa8.qLLw0g(mY3jR);
        rfq3aa8.n84TFkA9(str12);
        rfq3aa8.jdF33N(str13);
        rfq3aa8.wtGiK9b(string);
        rfq3aa8.uYRSwDm(str14);
        rfq3aa8.rJCQt16(str30);
        rfq3aa8.uTIfLNK0(str2);
        rfq3aa8.yxejkub(str17);
        rfq3aa8.eTQUrp(str3);
        rfq3aa8.bsO5Vo(str4);
        rfq3aa8.nyeBEo(str5);
        rfq3aa8.q1ORKN(aAnYcst);
        rfq3aa8.mTWLV(str6);
        return rfq3aa8;
    }
}
