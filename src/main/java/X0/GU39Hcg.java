package X0;

import android.telephony.PhoneNumberUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements AAnYcst {
    public final List eszJ2B0a;

    public GU39Hcg(List list) {
        this.eszJ2B0a = list;
    }

    private static CharSequence aXYSYCVY(CharSequence charSequence, Map map) {
        if (map == null || map.isEmpty()) {
            return charSequence;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Set set = (Set) ((Map.Entry) it2.next()).getValue();
            if (set != null && !set.isEmpty()) {
                Iterator it3 = set.iterator();
                sb2.append((String) it3.next());
                while (it3.hasNext()) {
                    sb2.append(',');
                    sb2.append((String) it3.next());
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.append(' ');
        }
        sb2.append(charSequence);
        return sb2;
    }

    @Override // X0.AAnYcst
    public CharSequence eszJ2B0a(CharSequence charSequence, int i10) {
        String number = PhoneNumberUtils.formatNumber(charSequence.toString());
        List list = this.eszJ2B0a;
        return aXYSYCVY(number, (list == null || list.size() <= i10) ? null : (Map) this.eszJ2B0a.get(i10));
    }
}
