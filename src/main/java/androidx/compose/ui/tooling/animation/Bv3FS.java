package androidx.compose.ui.tooling.animation;

import androidx.compose.animation.core.ROakya;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Bv3FS {
    public static final Lx1jI eszJ2B0a(ROakya rOakya) {
        Set of2;
        Object objOZ7qYn = rOakya.oZ7qYn();
        if (objOZ7qYn == null) {
            return null;
        }
        Object[] enumConstants = objOZ7qYn.getClass().getEnumConstants();
        if (enumConstants == null || (of2 = ArraysKt.toSet(enumConstants)) == null) {
            of2 = SetsKt.setOf(objOZ7qYn);
        }
        String strZPJpxWz = rOakya.zPJpxWz();
        if (strZPJpxWz == null) {
            strZPJpxWz = Reflection.getOrCreateKotlinClass(objOZ7qYn.getClass()).getSimpleName();
        }
        return new Lx1jI(rOakya, of2, strZPJpxWz);
    }
}
