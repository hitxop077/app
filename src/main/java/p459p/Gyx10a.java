package p459p;

import a4dh7ol.Lx1jI;
import android.content.Context;
import com.google.android.gms.common.api.LNd998w;
import com.google.android.gms.tasks.Task;
import com.google.firebase.appindexing.internal.Thing;
import com.google.firebase.appindexing.internal.zzz;
import p399n.GU39Hcg;
import p399n.N1vNRFSd;
import p399n.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Gyx10a extends RFQ3AA8 {
    public final LNd998w aXYSYCVY;
    public final VI3TfJlk eLbhX59K;
    public final Context zDWsfFRp;

    public Gyx10a(Context context) {
        Lx1jI lx1jI = new Lx1jI(context);
        this.aXYSYCVY = lx1jI;
        this.zDWsfFRp = context;
        this.eLbhX59K = new VI3TfJlk(lx1jI);
    }

    @Override // p399n.RFQ3AA8
    public final Task aXYSYCVY(GU39Hcg... gU39HcgArr) {
        Thing[] thingArr;
        if (gU39HcgArr == null) {
            thingArr = null;
        } else {
            try {
                int length = gU39HcgArr.length;
                Thing[] thingArr2 = new Thing[length];
                System.arraycopy(gU39HcgArr, 0, thingArr2, 0, length);
                thingArr = thingArr2;
            } catch (ArrayStoreException unused) {
                return Lx1jI.ivfTYNl(new N1vNRFSd("Custom Indexable-objects are not allowed. Please use the 'Indexables'-class for creating the objects."));
            }
        }
        if (thingArr == null) {
            return Lx1jI.ivfTYNl(new N1vNRFSd("Indexables cannot be null."));
        }
        return this.eLbhX59K.eszJ2B0a(new zzz(1, thingArr, null, null, null, null, null));
    }
}
