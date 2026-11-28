package p679w9;

import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import java.util.Date;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class N1vNRFSd {
    public final int aXYSYCVY;
    public final Date eLbhX59K;
    public final int eszJ2B0a;
    public SpannableStringBuilder ivfTYNl;
    public String zDWsfFRp;

    public N1vNRFSd(int i10, int i11, Date date, String str) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = date;
        this.zDWsfFRp = str;
        String strSubstring = str.substring(0, str.indexOf(" "));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strSubstring + str.substring(str.indexOf(" "), str.length()));
        this.ivfTYNl = spannableStringBuilder;
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, strSubstring.length(), 33);
    }

    public String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public int eLbhX59K() {
        return this.eszJ2B0a;
    }

    public Date eszJ2B0a() {
        return this.eLbhX59K;
    }

    public void ivfTYNl(String str) {
        this.zDWsfFRp = str;
        String strSubstring = str.substring(0, str.indexOf(" "));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strSubstring + str.substring(str.indexOf(" "), str.length()));
        this.ivfTYNl = spannableStringBuilder;
        spannableStringBuilder.setSpan(new StyleSpan(1), 0, strSubstring.length(), 33);
    }

    public String toString() {
        return "MonthDescriptor{label='" + this.zDWsfFRp + "', month=" + this.eszJ2B0a + ", year=" + this.aXYSYCVY + '}';
    }

    public int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
