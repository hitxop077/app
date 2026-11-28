package androidx.compose.ui.text.font;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ {
    public final boolean aXYSYCVY;
    public final List eszJ2B0a;

    public GMtmhHQ(ItX6BnZf... itX6BnZfArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (itX6BnZfArr.length > 0) {
            ItX6BnZf itX6BnZf = itX6BnZfArr[0];
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.size() != 1) {
                throw new IllegalArgumentException(('\'' + str + "' must be unique. Actual [ [" + CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null) + ']').toString());
            }
            CollectionsKt.addAll(arrayList, list);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.eszJ2B0a = arrayList2;
        if (arrayList2.size() > 0) {
            android.support.v4.media.MY3jR.eszJ2B0a(arrayList2.get(0));
            throw null;
        }
        this.aXYSYCVY = false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GMtmhHQ) && Intrinsics.areEqual(this.eszJ2B0a, ((GMtmhHQ) obj).eszJ2B0a);
    }

    public final List eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }
}
