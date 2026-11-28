package com.paytmbank.walletnew;

import android.graphics.Color;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.scanner.models.QrScanSessionLogger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class C1os3 {
    public static final C1os3 eszJ2B0a = new C1os3();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003e, code lost:
    
        if (r4.equals("57") == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0048, code lost:
    
        if (r4.equals("56") == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0052, code lost:
    
        if (r4.equals("55") == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00af, code lost:
    
        if (r4.equals("59") == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b8, code lost:
    
        return r3.getString(com.paytmbank.walletnew.KOcix7AQ.wallet_passbook_pb_other_wallets);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String aXYSYCVY(android.content.Context r3, java.lang.String r4) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.walletnew.C1os3.aXYSYCVY(android.content.Context, java.lang.String):java.lang.String");
    }

    public final boolean dUI84(String month) throws ParseException {
        Intrinsics.checkNotNullParameter(month, "month");
        Date date = new SimpleDateFormat("MMMM yyyy").parse(StringsKt.split$default((CharSequence) month, new String[]{","}, false, 0, 6, (Object) null).get(0) + " " + StringsKt.split$default((CharSequence) month, new String[]{","}, false, 0, 6, (Object) null).get(1));
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(2) + 1 == Calendar.getInstance().get(2) + 1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Integer eLbhX59K(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1922936957:
                    if (str.equals(QrScanSessionLogger.ACTION_OTHERS)) {
                        return Integer.valueOf(Color.parseColor("#506d85"));
                    }
                    break;
                case -1781830854:
                    if (str.equals("Travel")) {
                        return Integer.valueOf(Color.parseColor("#8278f4"));
                    }
                    break;
                case -1439515420:
                    if (str.equals("Dairy & Groceries")) {
                        return Integer.valueOf(Color.parseColor("#41cc99"));
                    }
                    break;
                case -1238342200:
                    if (str.equals("Transfers")) {
                        return Integer.valueOf(Color.parseColor("#00aeed"));
                    }
                    break;
                case -882097093:
                    if (str.equals("Food & Beverage")) {
                        return Integer.valueOf(Color.parseColor("#f0bf44"));
                    }
                    break;
                case -279816824:
                    if (str.equals("Shopping")) {
                        return Integer.valueOf(Color.parseColor("#f575b5"));
                    }
                    break;
                case -237997464:
                    if (str.equals("Taxi & Transportation")) {
                        return Integer.valueOf(Color.parseColor("#ed8a8a"));
                    }
                    break;
                case 340973982:
                    if (str.equals("Fuel & Automobiles")) {
                        return Integer.valueOf(Color.parseColor("#c278f4"));
                    }
                    break;
                case 654576827:
                    if (str.equals("Recharges & Bill Payment")) {
                        return Integer.valueOf(Color.parseColor("#6ca6fc"));
                    }
                    break;
                case 1298968424:
                    if (str.equals("Entertainment")) {
                        return Integer.valueOf(Color.parseColor("#f5916c"));
                    }
                    break;
                case 1443853438:
                    if (str.equals("Services")) {
                        return Integer.valueOf(Color.parseColor("#f5a76c"));
                    }
                    break;
                case 1478121371:
                    if (str.equals("Personal & Health Care")) {
                        return Integer.valueOf(Color.parseColor("#4dcdc9"));
                    }
                    break;
            }
        }
        return Integer.valueOf(Color.parseColor("#506d85"));
    }

    public final Spanned eszJ2B0a(String str) {
        if (str == null) {
            return new SpannableString("");
        }
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return spannedFromHtml;
    }

    public final String ivfTYNl(String month) throws ParseException {
        Intrinsics.checkNotNullParameter(month, "month");
        Date date = new SimpleDateFormat("MMMM yyyy").parse(StringsKt.split$default((CharSequence) month, new String[]{","}, false, 0, 6, (Object) null).get(0) + " " + StringsKt.split$default((CharSequence) month, new String[]{","}, false, 0, 6, (Object) null).get(1));
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int actualMaximum = calendar.getActualMaximum(5);
        int i10 = calendar.get(2) + 1;
        return ((String) StringsKt.split$default((CharSequence) month, new String[]{","}, false, 0, 6, (Object) null).get(1)) + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + i10 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + actualMaximum + " 23:59:59";
    }

    public final String osx7Pl0E(String month) throws ParseException {
        Intrinsics.checkNotNullParameter(month, "month");
        Date date = new SimpleDateFormat("MMMM").parse((String) StringsKt.split$default((CharSequence) month, new String[]{","}, false, 0, 6, (Object) null).get(0));
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int i10 = calendar.get(2) + 1;
        return ((String) StringsKt.split$default((CharSequence) month, new String[]{","}, false, 0, 6, (Object) null).get(1)) + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + i10 + "-01 00:00:00";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0037, code lost:
    
        if (r4.equals("57") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0041, code lost:
    
        if (r4.equals("56") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004b, code lost:
    
        if (r4.equals("55") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a8, code lost:
    
        if (r4.equals("59") == false) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b3, code lost:
    
        return java.lang.Integer.valueOf(android.graphics.Color.parseColor("#506D85"));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Integer zDWsfFRp(java.lang.String r4) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytmbank.walletnew.C1os3.zDWsfFRp(java.lang.String):java.lang.Integer");
    }
}
