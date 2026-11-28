package fe6rs;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn extends ItX6BnZf {
    public IMpOqqn(GMtmhHQ gMtmhHQ, a4dh7ol.HicDZW hicDZW) {
        super(gMtmhHQ, hicDZW);
    }

    @Override // fe6rs.ItX6BnZf, arfdww15.YcaGN
    public final void h50zL1N(List list) {
        super.h50zL1N(list);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(N1vNRFSd.uYRSwDm((Bundle) it2.next()));
        }
        this.njNibPNp.ivfTYNl(arrayList);
    }
}
