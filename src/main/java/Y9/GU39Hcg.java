package Y9;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class GU39Hcg {
    public static final List eLbhX59K = new ArrayList();
    public GU39Hcg aXYSYCVY;
    public Object eszJ2B0a;

    public static void eszJ2B0a(GU39Hcg gU39Hcg) {
        gU39Hcg.eszJ2B0a = null;
        gU39Hcg.aXYSYCVY = null;
        List list = eLbhX59K;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(gU39Hcg);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
