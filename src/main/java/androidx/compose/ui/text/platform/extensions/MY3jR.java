package androidx.compose.ui.text.platform.extensions;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import androidx.compose.ui.text.platform.W7Cnq5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void aXYSYCVY(W7Cnq5 w7Cnq5, yerx2.N1vNRFSd n1vNRFSd) {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(n1vNRFSd, 10));
        Iterator<E> it2 = n1vNRFSd.iterator();
        while (it2.hasNext()) {
            arrayList.add(((yerx2.LNd998w) it2.next()).aXYSYCVY());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        w7Cnq5.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public final Object eszJ2B0a(yerx2.N1vNRFSd n1vNRFSd) {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(n1vNRFSd, 10));
        Iterator<E> it2 = n1vNRFSd.iterator();
        while (it2.hasNext()) {
            arrayList.add(((yerx2.LNd998w) it2.next()).aXYSYCVY());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
