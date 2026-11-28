package xl5xlb0t;

import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import java.util.Map;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static final void aXYSYCVY(LNd998w lNd998w, ViewStructure viewStructure) {
        int iEszJ2B0a = GU39Hcg.eszJ2B0a.eszJ2B0a(viewStructure, lNd998w.aXYSYCVY().eszJ2B0a().size());
        for (Map.Entry entry : lNd998w.aXYSYCVY().eszJ2B0a().entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            android.support.v4.media.MY3jR.eszJ2B0a(entry.getValue());
            GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
            ViewStructure viewStructureAXYSYCVY = gU39Hcg.aXYSYCVY(viewStructure, iEszJ2B0a);
            if (viewStructureAXYSYCVY != null) {
                NUIvmoc nUIvmoc = NUIvmoc.eszJ2B0a;
                AutofillId autofillIdEszJ2B0a = nUIvmoc.eszJ2B0a(viewStructure);
                Intrinsics.checkNotNull(autofillIdEszJ2B0a);
                nUIvmoc.dUI84(viewStructureAXYSYCVY, autofillIdEszJ2B0a, iIntValue);
                gU39Hcg.zDWsfFRp(viewStructureAXYSYCVY, iIntValue, lNd998w.eLbhX59K().getContext().getPackageName(), null, null);
                nUIvmoc.oZ7qYn(viewStructureAXYSYCVY, H8UuVVi.eszJ2B0a.eszJ2B0a());
                throw null;
            }
            iEszJ2B0a++;
        }
    }

    public static final void eszJ2B0a(LNd998w lNd998w, SparseArray sparseArray) {
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            int iKeyAt = sparseArray.keyAt(i10);
            AutofillValue autofillValueEszJ2B0a = N1vNRFSd.eszJ2B0a(sparseArray.get(iKeyAt));
            NUIvmoc nUIvmoc = NUIvmoc.eszJ2B0a;
            if (nUIvmoc.zDWsfFRp(autofillValueEszJ2B0a)) {
                lNd998w.aXYSYCVY().aXYSYCVY(iKeyAt, nUIvmoc.rjljd6i(autofillValueEszJ2B0a).toString());
            } else {
                if (nUIvmoc.aXYSYCVY(autofillValueEszJ2B0a)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (nUIvmoc.eLbhX59K(autofillValueEszJ2B0a)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (nUIvmoc.ivfTYNl(autofillValueEszJ2B0a)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }
}
