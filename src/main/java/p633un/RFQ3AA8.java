package p633un;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import p692wn.ParameterRegex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements MY3jR {
    public final List eszJ2B0a;

    public RFQ3AA8(List list) {
        this.eszJ2B0a = list;
    }

    @Override // p633un.MY3jR
    public Map eszJ2B0a(String smsBody) {
        String value;
        Intrinsics.checkNotNullParameter(smsBody, "smsBody");
        List list = this.eszJ2B0a;
        if (list == null) {
            return MapsKt.emptyMap();
        }
        List<ParameterRegex> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (ParameterRegex parameterRegex : list2) {
            String parameter = parameterRegex.getParameter();
            MatchResult matchResultFind$default = Regex.find$default(new Regex(parameterRegex.getRegex()), smsBody, 0, 2, null);
            if (matchResultFind$default == null || (value = matchResultFind$default.getValue()) == null) {
                throw new IllegalStateException("Parameter " + parameter + " not found in sms body");
            }
            Pair pair = TuplesKt.to(parameter, value);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }
}
