package S0;

import android.content.Context;
import android.preference.PreferenceManager;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SFMiYa {
    public static final Map aXYSYCVY;
    public static final Map eLbhX59K;
    public static final Map eszJ2B0a;
    public static final Collection zDWsfFRp;

    static {
        HashMap map = new HashMap();
        eszJ2B0a = map;
        map.put("AR", "com.ar");
        map.put("AU", "com.au");
        map.put("BR", "com.br");
        map.put("BG", "bg");
        map.put(Locale.CANADA.getCountry(), "ca");
        map.put(Locale.CHINA.getCountry(), "cn");
        map.put("CZ", "cz");
        map.put("DK", "dk");
        map.put("FI", "fi");
        Locale locale = Locale.FRANCE;
        map.put(locale.getCountry(), "fr");
        Locale locale2 = Locale.GERMANY;
        map.put(locale2.getCountry(), "de");
        map.put("GR", "gr");
        map.put("HU", "hu");
        map.put("ID", "co.id");
        map.put("IL", "co.il");
        Locale locale3 = Locale.ITALY;
        map.put(locale3.getCountry(), "it");
        Locale locale4 = Locale.JAPAN;
        map.put(locale4.getCountry(), "co.jp");
        map.put(Locale.KOREA.getCountry(), "co.kr");
        map.put("NL", "nl");
        map.put("PL", "pl");
        map.put("PT", ThreatDetectionStatus.TYPE_PROTECTT);
        map.put("RO", "ro");
        map.put("RU", "ru");
        map.put("SK", "sk");
        map.put("SI", "si");
        map.put("ES", "es");
        map.put("SE", "se");
        map.put("CH", "ch");
        map.put(Locale.TAIWAN.getCountry(), "tw");
        map.put("TR", "com.tr");
        map.put("UA", "com.ua");
        Locale locale5 = Locale.UK;
        map.put(locale5.getCountry(), "co.uk");
        Locale locale6 = Locale.US;
        map.put(locale6.getCountry(), "com");
        HashMap map2 = new HashMap();
        aXYSYCVY = map2;
        map2.put("AU", "com.au");
        map2.put(locale.getCountry(), "fr");
        map2.put(locale2.getCountry(), "de");
        map2.put(locale3.getCountry(), "it");
        map2.put(locale4.getCountry(), "co.jp");
        map2.put("NL", "nl");
        map2.put("ES", "es");
        map2.put("CH", "ch");
        map2.put(locale5.getCountry(), "co.uk");
        map2.put(locale6.getCountry(), "com");
        eLbhX59K = map;
        zDWsfFRp = Arrays.asList("de", "en", "es", "fr", "it", "ja", "ko", "nl", ThreatDetectionStatus.TYPE_PROTECTT, "ru", "uk", "zh-rCN", "zh-rTW", "zh-rHK");
    }

    public static String aXYSYCVY(Context context) {
        return eszJ2B0a(eLbhX59K, context);
    }

    public static boolean dUI84(String str) {
        return str.startsWith("http://google.com/books") || str.startsWith("http://books.google.");
    }

    public static String eLbhX59K(Context context) {
        String string = PreferenceManager.getDefaultSharedPreferences(context).getString("preferences_search_country", Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
        return (string == null || string.isEmpty() || Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER.equals(string)) ? zDWsfFRp() : string;
    }

    public static String eszJ2B0a(Map map, Context context) {
        String str = (String) map.get(eLbhX59K(context));
        return str == null ? "com" : str;
    }

    public static String ivfTYNl() {
        Locale locale = Locale.getDefault();
        if (locale == null) {
            return "en";
        }
        String language = locale.getLanguage();
        if (!Locale.SIMPLIFIED_CHINESE.getLanguage().equals(language)) {
            return language;
        }
        return language + "-r" + zDWsfFRp();
    }

    public static String osx7Pl0E() {
        String strIvfTYNl = ivfTYNl();
        return zDWsfFRp.contains(strIvfTYNl) ? strIvfTYNl : "en";
    }

    public static String zDWsfFRp() {
        Locale locale = Locale.getDefault();
        return locale == null ? "US" : locale.getCountry();
    }
}
