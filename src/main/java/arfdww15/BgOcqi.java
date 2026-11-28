package arfdww15;

import android.content.Context;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class BgOcqi {
    public final Context eszJ2B0a;

    public BgOcqi(Context context) {
        this.eszJ2B0a = context;
    }

    public static String aXYSYCVY(Locale locale) {
        return String.valueOf(locale.getLanguage()).concat(locale.getCountry().isEmpty() ? "" : "_".concat(String.valueOf(locale.getCountry())));
    }

    public final List eszJ2B0a() {
        LocaleList locales = this.eszJ2B0a.getResources().getConfiguration().getLocales();
        ArrayList arrayList = new ArrayList(locales.size());
        for (int i10 = 0; i10 < locales.size(); i10++) {
            arrayList.add(aXYSYCVY(locales.get(i10)));
        }
        return arrayList;
    }
}
