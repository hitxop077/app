package net.one97.paytm.passbook.utility;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AXWzg4r {
    public static final AXWzg4r eszJ2B0a = new AXWzg4r();

    public static /* synthetic */ List aXYSYCVY(AXWzg4r aXWzg4r, List list, long j10, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 5;
        }
        return aXWzg4r.eszJ2B0a(list, j10, i10);
    }

    public final List dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return osx7Pl0E(CWlPQz9u.eszJ2B0a.eszJ2B0a(context).bsO5Vo("PB_LAST_BIO_AUTH_INVITE_DETAILS", null, true));
    }

    public final void eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CWlPQz9u.eszJ2B0a.eszJ2B0a(context).wtGiK9b("PB_LAST_BIO_AUTH_INVITE_DETAILS", "", true);
    }

    public final List eszJ2B0a(List existing, long j10, int i10) {
        Intrinsics.checkNotNullParameter(existing, "existing");
        List listListOf = CollectionsKt.listOf(Long.valueOf(j10));
        ArrayList arrayList = new ArrayList();
        for (Object obj : existing) {
            if (((Number) obj).longValue() != j10) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.take(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), RangesKt.coerceAtLeast(i10, 0));
    }

    public final String ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return zPJpxWz(dUI84(context));
    }

    public final void oZ7qYn(Context context, long j10) {
        Intrinsics.checkNotNullParameter(context, "context");
        List listAXYSYCVY = aXYSYCVY(this, dUI84(context), j10, 0, 4, null);
        C6.AAnYcst aAnYcstEszJ2B0a = CWlPQz9u.eszJ2B0a.eszJ2B0a(context);
        String strZPJpxWz = zPJpxWz(listAXYSYCVY);
        if (strZPJpxWz == null) {
            strZPJpxWz = "";
        }
        aAnYcstEszJ2B0a.wtGiK9b("PB_LAST_BIO_AUTH_INVITE_DETAILS", strZPJpxWz, true);
    }

    public final List osx7Pl0E(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return CollectionsKt.emptyList();
        }
        String string = StringsKt.trim((CharSequence) str).toString();
        if (!StringsKt.startsWith$default(string, "[", false, 2, (Object) null) || !StringsKt.endsWith$default(string, "]", false, 2, (Object) null)) {
            return CollectionsKt.emptyList();
        }
        String strSubstring = string.substring(1, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String string2 = StringsKt.trim((CharSequence) strSubstring).toString();
        if (string2.length() == 0) {
            return CollectionsKt.emptyList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) string2, new char[]{','}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            Long longOrNull = StringsKt.toLongOrNull(StringsKt.trim((CharSequence) it2.next()).toString());
            if (longOrNull != null) {
                arrayList.add(longOrNull);
            }
        }
        return arrayList;
    }

    public final void rjljd6i() {
        oZ7qYn(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext(), net.one97.paytm.passbook.AAnYcst.aXYSYCVY().currentTimeMillis() / 1000);
    }

    public final void zDWsfFRp() {
        eLbhX59K(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext());
    }

    public final String zPJpxWz(List timestamps) {
        Intrinsics.checkNotNullParameter(timestamps, "timestamps");
        if (timestamps.isEmpty()) {
            return null;
        }
        return CollectionsKt.joinToString$default(timestamps, ",", "[", "]", 0, null, null, 56, null);
    }
}
