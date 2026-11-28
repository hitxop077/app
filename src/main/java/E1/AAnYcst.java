package E1;

import C1.SFMiYa;
import android.view.View;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class AAnYcst extends LNd998w {
    public static AAnYcst zYD7SXW6 = new AAnYcst();

    public static AAnYcst uYRSwDm() {
        return zYD7SXW6;
    }

    @Override // E1.LNd998w
    public boolean qLLw0g() {
        Iterator it2 = RFQ3AA8.ivfTYNl().eszJ2B0a().iterator();
        while (it2.hasNext()) {
            View viewUYRSwDm = ((SFMiYa) it2.next()).uYRSwDm();
            if (viewUYRSwDm != null && viewUYRSwDm.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }

    @Override // E1.LNd998w
    public void rjljd6i(boolean z10) {
        Iterator it2 = RFQ3AA8.ivfTYNl().eLbhX59K().iterator();
        while (it2.hasNext()) {
            ((SFMiYa) it2.next()).n84TFkA9().uYRSwDm(z10);
        }
    }
}
