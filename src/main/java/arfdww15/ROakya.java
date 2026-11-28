package arfdww15;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ROakya {
    public final List eszJ2B0a = new ArrayList();

    public final void aXYSYCVY(int i10) {
        this.eszJ2B0a.add(BcXKTU.eLbhX59K(i10, System.currentTimeMillis()));
    }

    public final List eszJ2B0a() {
        ArrayList arrayList = new ArrayList();
        for (BcXKTU bcXKTU : this.eszJ2B0a) {
            Bundle bundle = new Bundle();
            bundle.putInt(GAUtil.EVENT_TYPE, bcXKTU.eszJ2B0a());
            bundle.putLong("event_timestamp", bcXKTU.aXYSYCVY());
            arrayList.add(bundle);
        }
        return arrayList;
    }
}
