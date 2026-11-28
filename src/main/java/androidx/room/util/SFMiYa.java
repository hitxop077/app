package androidx.room.util;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class SFMiYa {
    public static final int aXYSYCVY(subv8.LNd998w stmt, String name) {
        Intrinsics.checkNotNullParameter(stmt, "stmt");
        Intrinsics.checkNotNullParameter(name, "name");
        return VVpVRy.eszJ2B0a(stmt, name);
    }

    public static final int eLbhX59K(subv8.LNd998w stmt, String name) {
        Intrinsics.checkNotNullParameter(stmt, "stmt");
        Intrinsics.checkNotNullParameter(name, "name");
        int iEszJ2B0a = VVpVRy.eszJ2B0a(stmt, name);
        if (iEszJ2B0a >= 0) {
            return iEszJ2B0a;
        }
        int columnCount = stmt.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i10 = 0; i10 < columnCount; i10++) {
            arrayList.add(stmt.getColumnName(i10));
        }
        throw new IllegalArgumentException("Column '" + name + "' does not exist. Available columns: [" + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null) + ']');
    }

    public static final int eszJ2B0a(subv8.LNd998w lNd998w, String name) {
        Intrinsics.checkNotNullParameter(lNd998w, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        int columnCount = lNd998w.getColumnCount();
        for (int i10 = 0; i10 < columnCount; i10++) {
            if (Intrinsics.areEqual(name, lNd998w.getColumnName(i10))) {
                return i10;
            }
        }
        return -1;
    }
}
