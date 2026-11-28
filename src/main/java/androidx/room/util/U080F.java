package androidx.room.util;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class U080F {
    public static final int aXYSYCVY(subv8.LNd998w lNd998w, String str) {
        if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
            int columnCount = lNd998w.getColumnCount();
            String str2 = '.' + str;
            String str3 = '.' + str + '`';
            for (int i10 = 0; i10 < columnCount; i10++) {
                String columnName = lNd998w.getColumnName(i10);
                if (columnName.length() >= str.length() + 2 && (StringsKt.endsWith$default(columnName, str2, false, 2, (Object) null) || (columnName.charAt(0) == '`' && StringsKt.endsWith$default(columnName, str3, false, 2, (Object) null)))) {
                    return i10;
                }
            }
        }
        return -1;
    }

    public static final int eszJ2B0a(subv8.LNd998w lNd998w, String name) {
        Intrinsics.checkNotNullParameter(lNd998w, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        int iAXYSYCVY = VVpVRy.aXYSYCVY(lNd998w, name);
        if (iAXYSYCVY >= 0) {
            return iAXYSYCVY;
        }
        int iAXYSYCVY2 = VVpVRy.aXYSYCVY(lNd998w, '`' + name + '`');
        return iAXYSYCVY2 >= 0 ? iAXYSYCVY2 : aXYSYCVY(lNd998w, name);
    }
}
