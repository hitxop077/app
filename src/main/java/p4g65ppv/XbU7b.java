package p4g65ppv;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static void aXYSYCVY(Configuration configuration, JQAVH jqavh) {
            configuration.setLocales((LocaleList) jqavh.oZ7qYn());
        }

        public static LocaleList eszJ2B0a(Configuration configuration) {
            return configuration.getLocales();
        }
    }

    public static void aXYSYCVY(Configuration configuration, JQAVH jqavh) {
        MY3jR.aXYSYCVY(configuration, jqavh);
    }

    public static JQAVH eszJ2B0a(Configuration configuration) {
        return JQAVH.rjljd6i(MY3jR.eszJ2B0a(configuration));
    }
}
