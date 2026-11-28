package X9;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst {
    public static LinkedHashMap aXYSYCVY(int i10) {
        return new LinkedHashMap(eszJ2B0a(i10));
    }

    public static int eszJ2B0a(int i10) {
        if (i10 < 3) {
            return i10 + 1;
        }
        return i10 < 1073741824 ? (int) ((i10 / 0.75f) + 1.0f) : IntCompanionObject.MAX_VALUE;
    }
}
