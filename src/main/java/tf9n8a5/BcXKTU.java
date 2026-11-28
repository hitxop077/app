package tf9n8a5;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.main.NVYHbAY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class BcXKTU {
    public static final WeakHashMap eszJ2B0a = new WeakHashMap();

    public static final String eszJ2B0a(PackageInfo packageInfo) {
        String str;
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(packageInfo, "<this>");
        WeakHashMap weakHashMap = eszJ2B0a;
        synchronized (weakHashMap) {
            str = (String) weakHashMap.get(packageInfo);
        }
        if (str != null) {
            return str;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            O4Wup9pT o4Wup9pT = O4Wup9pT.eszJ2B0a;
            NVYHbAY nVYHbAY = N5ObrQe.zhrt;
            Context contextYDLVZ = NVYHbAY.yDLVZ();
            String packageName = packageInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            objM429constructorimpl = Result.m429constructorimpl(O4Wup9pT.eLbhX59K(contextYDLVZ, packageName));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = "";
        }
        String str2 = (String) objM429constructorimpl;
        WeakHashMap weakHashMap2 = eszJ2B0a;
        synchronized (weakHashMap2) {
            weakHashMap2.put(packageInfo, str2);
            Unit unit = Unit.INSTANCE;
        }
        return str2;
    }
}
