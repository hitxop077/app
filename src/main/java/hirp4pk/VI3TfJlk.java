package hirp4pk;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class VI3TfJlk {
    public static final Map eszJ2B0a = new HashMap();

    public static Integer eszJ2B0a(Integer num) {
        if (num == null) {
            return Integer.valueOf(IntCompanionObject.MAX_VALUE);
        }
        Map map = eszJ2B0a;
        Integer num2 = (Integer) map.get(num);
        if (num2 != null) {
            return num2;
        }
        Integer numValueOf = Integer.valueOf(new Random().nextInt(IntCompanionObject.MAX_VALUE));
        map.put(num, numValueOf);
        return numValueOf;
    }
}
