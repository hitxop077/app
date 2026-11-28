package androidx.work.impl;

import android.content.Context;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RNKsLmd {
    public static final RNKsLmd eszJ2B0a = new RNKsLmd();

    public static final void zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RNKsLmd rNKsLmd = eszJ2B0a;
        if (rNKsLmd.aXYSYCVY(context).exists()) {
            androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(I1KGSb0S.eszJ2B0a, "Migrating WorkDatabase to the no-backup directory");
            for (Map.Entry entry : rNKsLmd.ivfTYNl(context).entrySet()) {
                File file = (File) entry.getKey();
                File file2 = (File) entry.getValue();
                if (file.exists()) {
                    if (file2.exists()) {
                        androidx.work.H8UuVVi.ivfTYNl().qLLw0g(I1KGSb0S.eszJ2B0a, "Over-writing contents of " + file2);
                    }
                    androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(I1KGSb0S.eszJ2B0a, file.renameTo(file2) ? "Migrated " + file + "to " + file2 : "Renaming " + file + " to " + file2 + " failed");
                }
            }
        }
    }

    public final File aXYSYCVY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        Intrinsics.checkNotNullExpressionValue(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        return databasePath;
    }

    public final File eLbhX59K(Context context) {
        return new File(MY3jR.eszJ2B0a.eszJ2B0a(context), "androidx.work.workdb");
    }

    public final File eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return eLbhX59K(context);
    }

    public final Map ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File fileAXYSYCVY = aXYSYCVY(context);
        File fileEszJ2B0a = eszJ2B0a(context);
        String[] strArr = I1KGSb0S.aXYSYCVY;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(strArr.length), 16));
        for (String str : strArr) {
            Pair pair = TuplesKt.to(new File(fileAXYSYCVY.getPath() + str), new File(fileEszJ2B0a.getPath() + str));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return MapsKt.plus(linkedHashMap, TuplesKt.to(fileAXYSYCVY, fileEszJ2B0a));
    }
}
