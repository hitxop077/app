package fe6rs;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Q5YIo implements Runnable {
    public final /* synthetic */ LNd998w njNibPNp;
    public final /* synthetic */ GU39Hcg vo5p9AUA;

    public Q5YIo(GU39Hcg gU39Hcg, LNd998w lNd998w) {
        this.vo5p9AUA = gU39Hcg;
        this.njNibPNp = lNd998w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TPlO3 tPlO3 = this.vo5p9AUA.aXYSYCVY;
        List listAXYSYCVY = this.njNibPNp.aXYSYCVY();
        List listQ1ORKN = GU39Hcg.q1ORKN(this.njNibPNp.eszJ2B0a());
        Bundle bundle = new Bundle();
        bundle.putInt(p497q7.SFMiYa.SESSION_ID, 0);
        bundle.putInt("status", 5);
        bundle.putInt("error_code", 0);
        if (!listAXYSYCVY.isEmpty()) {
            bundle.putStringArrayList("module_names", new ArrayList<>(listAXYSYCVY));
        }
        if (!listQ1ORKN.isEmpty()) {
            bundle.putStringArrayList("languages", new ArrayList<>(listQ1ORKN));
        }
        bundle.putLong("total_bytes_to_download", 0L);
        bundle.putLong("bytes_downloaded", 0L);
        tPlO3.rjljd6i(N1vNRFSd.uYRSwDm(bundle));
    }
}
