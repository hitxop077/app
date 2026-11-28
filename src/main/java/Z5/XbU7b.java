package Z5;

import Y5.JQAVH;
import com.paytm.notification.models.db.PushData;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements N1vNRFSd {
    public final JQAVH eszJ2B0a;

    public XbU7b(JQAVH pushDao) {
        Intrinsics.checkNotNullParameter(pushDao, "pushDao");
        this.eszJ2B0a = pushDao;
    }

    @Override // Z5.N1vNRFSd
    public List aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    @Override // Z5.N1vNRFSd
    public void eLbhX59K(PushData pushData) {
        Intrinsics.checkNotNullParameter(pushData, "pushData");
        JQAVH jqavh = this.eszJ2B0a;
        String pushIdentifier = pushData.getPushIdentifier();
        if (pushIdentifier == null) {
            pushIdentifier = "";
        }
        PushData pushDataIvfTYNl = jqavh.ivfTYNl(pushIdentifier);
        Objects.toString(pushDataIvfTYNl);
        if (pushDataIvfTYNl != null) {
            this.eszJ2B0a.eLbhX59K(pushDataIvfTYNl.getId(), pushData.getExpiry());
        }
    }

    @Override // Z5.N1vNRFSd
    public void eszJ2B0a(long j10) {
        this.eszJ2B0a.eszJ2B0a(j10);
    }

    @Override // Z5.N1vNRFSd
    public void zDWsfFRp(PushData pushData) {
        Intrinsics.checkNotNullParameter(pushData, "pushData");
        this.eszJ2B0a.zDWsfFRp(pushData);
    }
}
