package p520r0;

import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import p489q.HicDZW;
import p489q.LNd998w;
import p489q.RFQ3AA8;
import p489q.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst implements HicDZW {
    public static /* synthetic */ Object aXYSYCVY(String str, RFQ3AA8 rfq3aa8, LNd998w lNd998w) {
        try {
            RFQ3AA8.aXYSYCVY(str);
            return rfq3aa8.oZ7qYn().eszJ2B0a(lNd998w);
        } finally {
            RFQ3AA8.eszJ2B0a();
        }
    }

    @Override // p489q.HicDZW
    public List eszJ2B0a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final RFQ3AA8 rfq3aa8JAM6dcNA : componentRegistrar.getComponents()) {
            final String strRjljd6i = rfq3aa8JAM6dcNA.rjljd6i();
            if (strRjljd6i != null) {
                rfq3aa8JAM6dcNA = rfq3aa8JAM6dcNA.jAM6dcNA(new W7Cnq5() { // from class: r0.MY3jR
                    @Override // p489q.W7Cnq5
                    public final Object eszJ2B0a(LNd998w lNd998w) {
                        return AAnYcst.aXYSYCVY(strRjljd6i, rfq3aa8JAM6dcNA, lNd998w);
                    }
                });
            }
            arrayList.add(rfq3aa8JAM6dcNA);
        }
        return arrayList;
    }
}
