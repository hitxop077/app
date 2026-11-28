package Z0;

import S0.XR9Xco;
import android.app.Activity;
import android.telephony.PhoneNumberUtils;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p065c1.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR extends W7Cnq5 {
    public static final DateFormat[] uTIfLNK0;
    public static final int[] uYRSwDm;
    public int q1ORKN;
    public final boolean[] qLLw0g;

    static {
        Locale locale = Locale.ENGLISH;
        DateFormat[] dateFormatArr = {new SimpleDateFormat("yyyyMMdd", locale), new SimpleDateFormat("yyyyMMdd'T'HHmmss", locale), new SimpleDateFormat("yyyy-MM-dd", locale), new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", locale)};
        uTIfLNK0 = dateFormatArr;
        for (DateFormat dateFormat : dateFormatArr) {
            dateFormat.setLenient(false);
        }
        uYRSwDm = new int[]{XR9Xco.button_add_contact, XR9Xco.button_show_map, XR9Xco.button_dial, XR9Xco.button_email};
    }

    public MY3jR(Activity activity, Gyx10a gyx10a) {
        String str;
        super(activity, gyx10a);
        p065c1.LNd998w lNd998w = (p065c1.LNd998w) gyx10a;
        String[] strArrOsx7Pl0E = lNd998w.osx7Pl0E();
        boolean z10 = (strArrOsx7Pl0E == null || strArrOsx7Pl0E.length <= 0 || (str = strArrOsx7Pl0E[0]) == null || str.isEmpty()) ? false : true;
        String[] strArrMTWLV = lNd998w.mTWLV();
        boolean z11 = strArrMTWLV != null && strArrMTWLV.length > 0;
        String[] strArrRjljd6i = lNd998w.rjljd6i();
        this.qLLw0g = new boolean[]{true, z10, z11, strArrRjljd6i != null && strArrRjljd6i.length > 0};
        this.q1ORKN = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            if (this.qLLw0g[i10]) {
                this.q1ORKN++;
            }
        }
    }

    public static Date uYRSwDm(String str) {
        for (DateFormat dateFormat : uTIfLNK0) {
            try {
                return dateFormat.parse(str);
            } catch (ParseException unused) {
            }
        }
        return null;
    }

    @Override // Z0.W7Cnq5
    public CharSequence zDWsfFRp() {
        Date dateUYRSwDm;
        p065c1.LNd998w lNd998w = (p065c1.LNd998w) osx7Pl0E();
        StringBuilder sb2 = new StringBuilder(100);
        Gyx10a.zDWsfFRp(lNd998w.q1ORKN(), sb2);
        int length = sb2.length();
        String strJAM6dcNA = lNd998w.jAM6dcNA();
        if (strJAM6dcNA != null && !strJAM6dcNA.isEmpty()) {
            sb2.append("\n(");
            sb2.append(strJAM6dcNA);
            sb2.append(')');
        }
        Gyx10a.eLbhX59K(lNd998w.rtsRj(), sb2);
        Gyx10a.eLbhX59K(lNd998w.yxejkub(), sb2);
        Gyx10a.zDWsfFRp(lNd998w.osx7Pl0E(), sb2);
        String[] strArrMTWLV = lNd998w.mTWLV();
        if (strArrMTWLV != null) {
            for (String str : strArrMTWLV) {
                if (str != null) {
                    Gyx10a.eLbhX59K(PhoneNumberUtils.formatNumber(str), sb2);
                }
            }
        }
        Gyx10a.zDWsfFRp(lNd998w.rjljd6i(), sb2);
        Gyx10a.zDWsfFRp(lNd998w.oyaOvpOs(), sb2);
        String strDUI84 = lNd998w.dUI84();
        if (strDUI84 != null && !strDUI84.isEmpty() && (dateUYRSwDm = uYRSwDm(strDUI84)) != null) {
            Gyx10a.eLbhX59K(DateFormat.getDateInstance(2).format(Long.valueOf(dateUYRSwDm.getTime())), sb2);
        }
        Gyx10a.eLbhX59K(lNd998w.uYRSwDm(), sb2);
        if (length <= 0) {
            return sb2.toString();
        }
        SpannableString spannableString = new SpannableString(sb2.toString());
        spannableString.setSpan(new StyleSpan(1), 0, length, 0);
        return spannableString;
    }
}
