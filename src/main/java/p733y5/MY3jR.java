package p733y5;

import android.content.Context;
import android.telephony.TelephonyManager;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p524r4.HicDZW;
import p762z5.AAnYcst;
import p762z5.N1vNRFSd;
import p762z5.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final AAnYcst aXYSYCVY;
    public final XbU7b eLbhX59K;
    public final Context eszJ2B0a;

    public MY3jR(Context context) {
        p762z5.MY3jR buildInfoProvider = p762z5.MY3jR.eszJ2B0a;
        N1vNRFSd fileChecker = N1vNRFSd.eszJ2B0a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buildInfoProvider, "buildInfoProvider");
        Intrinsics.checkNotNullParameter(fileChecker, "fileChecker");
        this.eszJ2B0a = context;
        this.aXYSYCVY = buildInfoProvider;
        this.eLbhX59K = fileChecker;
    }

    public final Pair aXYSYCVY(List paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        paths.size();
        Iterator it2 = paths.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (((N1vNRFSd) this.eLbhX59K).eszJ2B0a(str)) {
                return new Pair(Boolean.TRUE, str);
            }
        }
        return new Pair(Boolean.FALSE, "");
    }

    public final Pair eLbhX59K(List knownNumbers) {
        Intrinsics.checkNotNullParameter(knownNumbers, "knownNumbers");
        knownNumbers.size();
        Object systemService = this.eszJ2B0a.getSystemService(HicDZW.KEY_PHONE);
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        if (telephonyManager == null) {
            return new Pair(Boolean.FALSE, "");
        }
        try {
            String line1Number = telephonyManager.getLine1Number();
            if (line1Number != null && line1Number.length() != 0) {
                Iterator it2 = knownNumbers.iterator();
                while (it2.hasNext()) {
                    if (StringsKt.equals((String) it2.next(), line1Number, true)) {
                        return new Pair(Boolean.TRUE, line1Number);
                    }
                }
                return new Pair(Boolean.FALSE, "");
            }
            return new Pair(Boolean.FALSE, "");
        } catch (SecurityException e10) {
            e10.toString();
        } catch (Exception e11) {
            e11.toString();
        }
    }

    public final Pair eszJ2B0a(List keywords) {
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        keywords.size();
        for (String str : CollectionsKt.listOf((Object[]) new String[]{((p762z5.MY3jR) this.aXYSYCVY).osx7Pl0E(), ((p762z5.MY3jR) this.aXYSYCVY).dUI84(), ((p762z5.MY3jR) this.aXYSYCVY).ivfTYNl(), ((p762z5.MY3jR) this.aXYSYCVY).zDWsfFRp(), ((p762z5.MY3jR) this.aXYSYCVY).oZ7qYn(), ((p762z5.MY3jR) this.aXYSYCVY).eszJ2B0a(), ((p762z5.MY3jR) this.aXYSYCVY).aXYSYCVY(), ((p762z5.MY3jR) this.aXYSYCVY).eLbhX59K()})) {
            if (str != null) {
                Iterator it2 = keywords.iterator();
                while (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    Locale locale = Locale.ROOT;
                    String lowerCase = str.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String lowerCase2 = str2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                        try {
                            p585t5.AAnYcst.mK94T(p585t5.AAnYcst.eszJ2B0a, "emu", str, null, 4, null);
                        } catch (Exception unused) {
                        }
                        return new Pair(Boolean.TRUE, str2);
                    }
                }
            }
        }
        return new Pair(Boolean.FALSE, "");
    }
}
