package X0;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 implements AAnYcst {
    public static final Pattern aXYSYCVY = Pattern.compile("([\\\\,;])");
    public static final Pattern eLbhX59K = Pattern.compile("\\n");
    public final List eszJ2B0a;

    public W7Cnq5() {
        this(null);
    }

    public static CharSequence aXYSYCVY(CharSequence charSequence, Map map) {
        StringBuilder sb2 = new StringBuilder();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Set set = (Set) entry.getValue();
                if (set != null && !set.isEmpty()) {
                    sb2.append(';');
                    sb2.append((String) entry.getKey());
                    sb2.append('=');
                    if (set.size() > 1) {
                        sb2.append(Typography.quote);
                    }
                    Iterator it2 = set.iterator();
                    sb2.append((String) it2.next());
                    while (it2.hasNext()) {
                        sb2.append(',');
                        sb2.append((String) it2.next());
                    }
                    if (set.size() > 1) {
                        sb2.append(Typography.quote);
                    }
                }
            }
        }
        sb2.append(':');
        sb2.append(charSequence);
        return sb2;
    }

    @Override // X0.AAnYcst
    public CharSequence eszJ2B0a(CharSequence charSequence, int i10) {
        String strReplaceAll = eLbhX59K.matcher(aXYSYCVY.matcher(charSequence).replaceAll("\\\\$1")).replaceAll("");
        List list = this.eszJ2B0a;
        return aXYSYCVY(strReplaceAll, (list == null || list.size() <= i10) ? null : (Map) this.eszJ2B0a.get(i10));
    }

    public W7Cnq5(List list) {
        this.eszJ2B0a = list;
    }
}
