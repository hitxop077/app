package androidx.compose.foundation.text.input.internal;

import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FjjWA4N {
    public static final FjjWA4N eszJ2B0a = new FjjWA4N();

    public final void eszJ2B0a(EditorInfo editorInfo, yerx2.N1vNRFSd n1vNRFSd) {
        if (Intrinsics.areEqual(n1vNRFSd, yerx2.N1vNRFSd.gmzPK.aXYSYCVY())) {
            editorInfo.hintLocales = null;
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(n1vNRFSd, 10));
        Iterator<E> it2 = n1vNRFSd.iterator();
        while (it2.hasNext()) {
            arrayList.add(((yerx2.LNd998w) it2.next()).aXYSYCVY());
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
