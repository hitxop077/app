package yerx2;

import android.os.LocaleList;
import androidx.compose.ui.text.platform.AXWzg4r;
import androidx.compose.ui.text.platform.O5Z56VT6;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements XbU7b {
    public N1vNRFSd aXYSYCVY;
    public final AXWzg4r eLbhX59K = O5Z56VT6.eszJ2B0a();
    public LocaleList eszJ2B0a;

    @Override // yerx2.XbU7b
    public N1vNRFSd aXYSYCVY() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (this.eLbhX59K) {
            N1vNRFSd n1vNRFSd = this.aXYSYCVY;
            if (n1vNRFSd != null && localeList == this.eszJ2B0a) {
                return n1vNRFSd;
            }
            int size = localeList.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(new LNd998w(localeList.get(i10)));
            }
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd(arrayList);
            this.eszJ2B0a = localeList;
            this.aXYSYCVY = n1vNRFSd2;
            return n1vNRFSd2;
        }
    }

    @Override // yerx2.XbU7b
    public Locale eszJ2B0a(String str) {
        Locale localeForLanguageTag = Locale.forLanguageTag(str);
        if (Intrinsics.areEqual(localeForLanguageTag.toLanguageTag(), "und")) {
            String unused = AAnYcst.eszJ2B0a;
        }
        return localeForLanguageTag;
    }
}
