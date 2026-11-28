package Kh;

import Ph.LNd998w;
import kotlin.collections.CollectionsKt;
import net.one97.paytm.passbook.utility.Q5YIo;
import net.one97.paytm.passbook.utility.RNKsLmd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final void aXYSYCVY(Integer num, long j10, int i10) {
        RNKsLmd.eszJ2B0a.rxiMtKDl(new Q5YIo.MY3jR("UTH_SYNC_MGR", "Total_Cache_Rec_Count", String.valueOf(num != null ? num.intValue() : 0), String.valueOf(j10), null, null, null, 112, null));
        LNd998w.zPJpxWz(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext(), "uth_passbook", "uth_passbook_caching_completed", CollectionsKt.arrayListOf(String.valueOf(num), String.valueOf(j10)), null, "/uth_passbook_caching");
    }

    public final void eszJ2B0a(Integer num, long j10, int i10) {
        LNd998w.zPJpxWz(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getApplicationContext(), "uth_passbook", "uth_passbook_caching_initiated", CollectionsKt.arrayListOf(String.valueOf(num), String.valueOf(j10)), null, "/uth_passbook_caching");
    }
}
