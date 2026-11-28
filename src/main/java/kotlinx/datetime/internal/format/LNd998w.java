package kotlinx.datetime.internal.format;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w {
    public final List eszJ2B0a = new ArrayList();

    public final GU39Hcg aXYSYCVY() {
        return new GU39Hcg(this.eszJ2B0a);
    }

    public final void eszJ2B0a(U080F format) {
        Intrinsics.checkNotNullParameter(format, "format");
        if (format instanceof O5Z56VT6) {
            this.eszJ2B0a.add(format);
        } else if (format instanceof GU39Hcg) {
            Iterator it2 = ((GU39Hcg) format).eLbhX59K().iterator();
            while (it2.hasNext()) {
                this.eszJ2B0a.add((O5Z56VT6) it2.next());
            }
        }
    }
}
