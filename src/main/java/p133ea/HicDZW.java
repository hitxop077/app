package p133ea;

import cflp1x3.MY3jR;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.random.Random;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class HicDZW {
    public static final List aXYSYCVY;
    public static final List eLbhX59K;
    public static final List eszJ2B0a;

    static {
        CollectionsKt.listOf((Object[]) new Function0[]{SFMiYa.ihueSqAL, JQAVH.ihueSqAL});
        eszJ2B0a = CollectionsKt.listOf((Object[]) new Function0[]{AAnYcst.ihueSqAL, W7Cnq5.ihueSqAL});
        aXYSYCVY = CollectionsKt.listOf((Object[]) new Function0[]{N1vNRFSd.ihueSqAL, MY3jR.ihueSqAL, VVpVRy.ihueSqAL, Lx1jI.ihueSqAL});
        eLbhX59K = CollectionsKt.listOf((Object[]) new Function0[]{XbU7b.ihueSqAL, GU39Hcg.ihueSqAL, Bv3FS.ihueSqAL, LNd998w.ihueSqAL});
    }

    public static void eszJ2B0a(List list) {
        MY3jR.eszJ2B0a.eszJ2B0a();
        int iNextInt = Random.INSTANCE.nextInt(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ((Function0) list.get((iNextInt + i10) % list.size())).invoke();
            } catch (Throwable unused) {
            }
        }
    }
}
