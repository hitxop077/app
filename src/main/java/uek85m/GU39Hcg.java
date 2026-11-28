package uek85m;

import androidx.camera.core.impl.OhhnIqrf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg implements OhhnIqrf {
    public static GU39Hcg oZ7qYn(int i10, int i11, List list, List list2) {
        HicDZW.aXYSYCVY(!list2.isEmpty(), "Should contain at least one VideoProfile.");
        return new MY3jR(i10, i11, Collections.unmodifiableList(new ArrayList(list)), Collections.unmodifiableList(new ArrayList(list2)), !list.isEmpty() ? (OhhnIqrf.MY3jR) list.get(0) : null, (OhhnIqrf.RFQ3AA8) list2.get(0));
    }

    public static GU39Hcg rjljd6i(OhhnIqrf ohhnIqrf) {
        return oZ7qYn(ohhnIqrf.zDWsfFRp(), ohhnIqrf.aXYSYCVY(), ohhnIqrf.eLbhX59K(), ohhnIqrf.ivfTYNl());
    }

    public abstract OhhnIqrf.RFQ3AA8 qLLw0g();

    public abstract OhhnIqrf.MY3jR zPJpxWz();
}
