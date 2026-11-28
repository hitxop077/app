package y2bg43qq;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk {
    public final List aXYSYCVY;
    public final List eLbhX59K;
    public final Intent eszJ2B0a;

    public VI3TfJlk(Intent intent, List list, List list2) {
        this.eszJ2B0a = intent;
        this.aXYSYCVY = list;
        this.eLbhX59K = list2;
    }

    public final void aXYSYCVY(Context context) {
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            context.grantUriPermission(this.eszJ2B0a.getPackage(), (Uri) it2.next(), 1);
        }
        for (Uri uri : this.eLbhX59K) {
            if (context.checkCallingOrSelfUriPermission(uri, 1) == 0) {
                if (context.checkCallingOrSelfUriPermission(uri, 2) == 0) {
                    context.grantUriPermission(this.eszJ2B0a.getPackage(), uri, 3);
                } else {
                    context.grantUriPermission(this.eszJ2B0a.getPackage(), uri, 1);
                }
            }
        }
    }

    public void eLbhX59K(Context context) {
        aXYSYCVY(context);
        fc6oya3h.RFQ3AA8.rJCQt16(context, this.eszJ2B0a, null);
    }

    public Intent eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
