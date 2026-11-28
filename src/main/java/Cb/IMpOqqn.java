package Cb;

import java.lang.annotation.Annotation;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class IMpOqqn {
    public static final p739yb.AAnYcst aXYSYCVY(String serialName, Enum[] values) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        return new RkdvoZ(serialName, values);
    }

    public static final p739yb.AAnYcst eszJ2B0a(String serialName, Enum[] values, String[] names, Annotation[][] entryAnnotations, Annotation[] annotationArr) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(entryAnnotations, "entryAnnotations");
        H8UuVVi h8UuVVi = new H8UuVVi(serialName, values.length);
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                h8UuVVi.bsO5Vo(annotation);
            }
        }
        int length = values.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            Enum r10 = values[i10];
            int i12 = i11 + 1;
            String strName = (String) ArraysKt.getOrNull(names, i11);
            if (strName == null) {
                strName = r10.name();
            }
            KpPYc30.yxejkub(h8UuVVi, strName, false, 2, null);
            Annotation[] annotationArr2 = (Annotation[]) ArraysKt.getOrNull(entryAnnotations, i11);
            if (annotationArr2 != null) {
                for (Annotation annotation2 : annotationArr2) {
                    h8UuVVi.n84TFkA9(annotation2);
                }
            }
            i10++;
            i11 = i12;
        }
        return new RkdvoZ(serialName, values, h8UuVVi);
    }
}
