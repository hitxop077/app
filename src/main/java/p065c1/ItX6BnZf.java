package p065c1;

import com.google.zxing.VI3TfJlk;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ItX6BnZf extends JmXmcSi {
    public static final Pattern ivfTYNl = Pattern.compile("[a-zA-Z][a-zA-Z0-9+-.]+:");
    public static final Pattern osx7Pl0E = Pattern.compile("([a-zA-Z0-9\\-]+\\.){1,6}[a-zA-Z]{2,}(:\\d{1,5})?(/|\\?|$)");

    public static boolean yxejkub(String str) {
        if (str.contains(" ")) {
            return false;
        }
        Matcher matcher = ivfTYNl.matcher(str);
        if (matcher.find() && matcher.start() == 0) {
            return true;
        }
        Matcher matcher2 = osx7Pl0E.matcher(str);
        return matcher2.find() && matcher2.start() == 0;
    }

    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public AliKj1I rjljd6i(VI3TfJlk vI3TfJlk) {
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        if (strELbhX59K.startsWith("URL:") || strELbhX59K.startsWith("URI:")) {
            return new AliKj1I(strELbhX59K.substring(4).trim(), null);
        }
        String strTrim = strELbhX59K.trim();
        if (yxejkub(strTrim)) {
            return new AliKj1I(strTrim, null);
        }
        return null;
    }
}
