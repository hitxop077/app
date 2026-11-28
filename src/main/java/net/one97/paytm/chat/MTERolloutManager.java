package net.one97.paytm.chat;

import android.content.Context;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MTERolloutManager {
    public static final MTERolloutManager eszJ2B0a = new MTERolloutManager();

    public final int aXYSYCVY(String str) {
        return GTMLoader.pGHyP().pIeOLUO0(str, -1);
    }

    public final String eLbhX59K(String str) {
        String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(str, "");
        Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
        return strKHUok5hr;
    }

    public final boolean eszJ2B0a(Context context, String key) {
        long j10;
        long jLongValue;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        key.length();
        if (key.length() == 0) {
            return false;
        }
        List listIvfTYNl = ivfTYNl("MTEWhiteListedUserFor_" + key);
        int iAXYSYCVY = aXYSYCVY("MTERolloutPercentageFor_" + key);
        String strELbhX59K = eLbhX59K("MTERolloutPercentageRangeFor_" + key);
        Objects.toString(listIvfTYNl);
        String strGOqrBax = p497q7.LNd998w.gOqrBax(context);
        try {
            Result.Companion companion = Result.INSTANCE;
            jLongValue = (strGOqrBax == null || strGOqrBax.length() == 0 || (longOrNull = StringsKt.toLongOrNull(strGOqrBax)) == null) ? 0L : longOrNull.longValue();
            try {
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                long j11 = jLongValue;
                th = th2;
                j10 = j11;
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th));
                jLongValue = j10;
            }
        } catch (Throwable th3) {
            th = th3;
            j10 = 0;
        }
        if (jLongValue <= 0) {
            return false;
        }
        if (!CollectionsKt.contains(listIvfTYNl, strGOqrBax)) {
            if (iAXYSYCVY == -1) {
                return false;
            }
            if (iAXYSYCVY <= 99) {
                long j12 = 100;
                long j13 = jLongValue % j12;
                int i10 = (int) (j13 + (j12 & (((j13 ^ j12) & ((-j13) | j13)) >> 63)));
                if ((iAXYSYCVY < 0 || i10 > iAXYSYCVY) && !zDWsfFRp(i10, strELbhX59K)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final List ivfTYNl(String str) {
        try {
            Result.Companion companion = Result.INSTANCE;
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr(str, "");
            Intrinsics.checkNotNull(strKHUok5hr);
            if (strKHUok5hr.length() == 0) {
                return CollectionsKt.emptyList();
            }
            Object objFromJson = new Gson().fromJson(strKHUok5hr, new TypeToken<List<? extends String>>() { // from class: net.one97.paytm.chat.MTERolloutManager$whitelistedUsers$1$type$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (List) objFromJson;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = null;
            }
            Object obj = (Void) objM429constructorimpl;
            return obj != null ? (List) obj : CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    public final boolean zDWsfFRp(int i10, String str) {
        Object objM429constructorimpl;
        boolean z10 = true;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (StringsKt.contains$default((CharSequence) str, (CharSequence) Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, false, 2, (Object) null)) {
                List listSplit$default = StringsKt.split$default((CharSequence) str, new char[]{'-'}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    arrayList.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
                }
                int iIntValue = ((Number) arrayList.get(0)).intValue();
                int iIntValue2 = ((Number) arrayList.get(1)).intValue();
                if (iIntValue > i10 || i10 > iIntValue2) {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Boolean bool = (Boolean) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
