package p724xq;

import Aq.AAnYcst;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final JSONArray[] eszJ2B0a(ArrayList collection, int i10, AAnYcst serializationStrategy) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(serializationStrategy, "serializationStrategy");
        int size = collection.size();
        int i11 = size / i10;
        int i12 = size % i10;
        int i13 = (i12 > 0 ? 1 : 0) + i11;
        JSONArray[] jSONArrayArr = new JSONArray[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            jSONArrayArr[i14] = new JSONArray();
        }
        int i15 = 0;
        while (true) {
            if (i11 == 0 && i12 == 0) {
                return jSONArrayArr;
            }
            JSONArray jSONArray = new JSONArray();
            if (i11 != 0) {
                for (int i16 = 0; i16 < i10; i16++) {
                    Object obj = collection.get((i15 * i10) + i16);
                    Intrinsics.checkNotNullExpressionValue(obj, "collection[index]");
                    jSONArray.put(serializationStrategy.eszJ2B0a((p782zq.AAnYcst) obj));
                }
                i11--;
            } else {
                for (int i17 = 0; i17 < i12; i17++) {
                    Object obj2 = collection.get((i15 * i10) + i17);
                    Intrinsics.checkNotNullExpressionValue(obj2, "collection[index]");
                    jSONArray.put(serializationStrategy.eszJ2B0a((p782zq.AAnYcst) obj2));
                }
                i12 = 0;
            }
            jSONArrayArr[i15] = jSONArray;
            i15++;
        }
    }
}
