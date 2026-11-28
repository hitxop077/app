package Rf;

import android.net.Uri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public String dUI84;
    public final Pattern eLbhX59K;
    public final String eszJ2B0a;
    public final String ivfTYNl;
    public Pattern oZ7qYn;
    public final String osx7Pl0E;
    public HashMap qLLw0g;
    public final List rjljd6i;
    public final String zDWsfFRp;
    public HashMap zPJpxWz;

    public AAnYcst(String pattern) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        this.eszJ2B0a = "\\{(\\w*?)\\}";
        this.aXYSYCVY = "\\([%\\\\w-.\\\\~!\\$&'\\\\(\\\\)\\\\*\\\\+,;=:\\\\[\\\\]@]+?\\)";
        this.eLbhX59K = Pattern.compile("\\{(\\w*?)\\}");
        this.zDWsfFRp = "(?:\\.\\{format\\})$";
        this.ivfTYNl = "(?:\\\\.\\([\\\\w%]+?\\))?";
        this.osx7Pl0E = "(?:\\?.*?)?$";
        this.rjljd6i = new ArrayList();
        this.zPJpxWz = new HashMap();
        this.qLLw0g = new HashMap();
        oZ7qYn(pattern);
        aXYSYCVY();
    }

    public final void aXYSYCVY() {
        eszJ2B0a();
        String str = this.dUI84;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlPattern");
            str = null;
        }
        this.oZ7qYn = Pattern.compile(new Regex(this.eszJ2B0a).replace(new Regex(this.zDWsfFRp).replaceFirst(str, this.ivfTYNl), this.aXYSYCVY) + this.osx7Pl0E);
    }

    public final boolean dUI84(String str) {
        Pattern pattern = this.oZ7qYn;
        Matcher matcher = pattern != null ? pattern.matcher(str) : null;
        if (matcher == null || !matcher.matches()) {
            return false;
        }
        this.zPJpxWz = eLbhX59K(matcher);
        this.qLLw0g = zDWsfFRp(str);
        return true;
    }

    public final HashMap eLbhX59K(Matcher matcher) {
        HashMap map = new HashMap();
        int iGroupCount = matcher.groupCount();
        int i10 = 0;
        while (i10 < iGroupCount) {
            int i11 = i10 + 1;
            String strGroup = matcher.group(i11);
            if (strGroup != null) {
                map.put(this.rjljd6i.get(i10), strGroup);
            }
            i10 = i11;
        }
        return map;
    }

    public final void eszJ2B0a() {
        Pattern pattern = this.eLbhX59K;
        String str = this.dUI84;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlPattern");
            str = null;
        }
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            List list = this.rjljd6i;
            String strGroup = matcher.group(1);
            Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
            list.add(strGroup);
        }
    }

    public final HashMap ivfTYNl() {
        return this.zPJpxWz;
    }

    public final void oZ7qYn(String str) {
        this.dUI84 = str;
    }

    public final HashMap osx7Pl0E() {
        return this.qLLw0g;
    }

    public final HashMap zDWsfFRp(String str) {
        HashMap map = new HashMap();
        try {
            Uri uri = Uri.parse(str);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str2 : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str2);
                if (queryParameter != null) {
                    map.put(str2, queryParameter);
                }
            }
        } catch (Exception unused) {
        }
        return map;
    }
}
