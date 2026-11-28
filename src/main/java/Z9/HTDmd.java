package Z9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HTDmd extends Lambda implements Function1 {
    public final /* synthetic */ LinkedHashMap ihueSqAL;
    public final /* synthetic */ ArrayList zhrt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HTDmd(LinkedHashMap linkedHashMap, ArrayList arrayList) {
        super(1);
        this.ihueSqAL = linkedHashMap;
        this.zhrt = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.checkNotNullParameter(entry, "<name for destructuring parameter 0>");
        List<String> listEmptyList = (List) this.ihueSqAL.get((String) entry.getKey());
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = this.zhrt;
        boolean z10 = false;
        if (!(listEmptyList instanceof Collection) || !listEmptyList.isEmpty()) {
            loop0: for (String str : listEmptyList) {
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        if (StringsKt.equals((String) obj2, str, true)) {
                            z10 = true;
                            break loop0;
                        }
                    }
                }
            }
        }
        return Boolean.valueOf(z10);
    }
}
