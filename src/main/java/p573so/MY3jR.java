package p573so;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.regex.Pattern;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class MY3jR implements InputFilter {
    public final int aXYSYCVY;
    public final Pattern eLbhX59K;
    public final int eszJ2B0a;

    public MY3jR(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(([₹]{1})?([\\s]{1})?([1-9]{1})([0-9,]{0,");
        sb2.append(i10 - 1);
        sb2.append("})?)(?:\\.[0-9]{0,");
        sb2.append(i11);
        sb2.append("})?");
        this.eLbhX59K = Pattern.compile(sb2.toString());
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        StringBuilder sb2 = new StringBuilder(spanned);
        sb2.replace(i12, i13, charSequence.subSequence(i10, i11).toString());
        try {
            if (this.eLbhX59K.matcher(sb2.toString()).matches()) {
                return null;
            }
            return "";
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return null;
        }
    }

    public MY3jR(int i10, int i11, String str) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = Pattern.compile(str);
    }
}
