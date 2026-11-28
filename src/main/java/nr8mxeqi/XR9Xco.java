package nr8mxeqi;

import android.os.Bundle;
import com.google.common.collect.QeEV5ji;
import com.google.common.collect.UhFXwfhx;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import muq3905x.DrXCNOo9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco implements com.google.android.exoplayer2.NUIvmoc {
    public final QeEV5ji njNibPNp;
    public static final XR9Xco vo5p9AUA = new XR9Xco(QeEV5ji.of());
    public static final com.google.android.exoplayer2.NUIvmoc.MY3jR gmzPK = new com.google.android.exoplayer2.NUIvmoc.MY3jR() { // from class: nr8mxeqi.Jg4Z0Io9
        @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
        public final com.google.android.exoplayer2.NUIvmoc eszJ2B0a(Bundle bundle) {
            return XR9Xco.eszJ2B0a(bundle);
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final HashMap eszJ2B0a;

        public AAnYcst aXYSYCVY(int i10) {
            Iterator it2 = this.eszJ2B0a.values().iterator();
            while (it2.hasNext()) {
                if (((RFQ3AA8) it2.next()).aXYSYCVY() == i10) {
                    it2.remove();
                }
            }
            return this;
        }

        public AAnYcst eLbhX59K(RFQ3AA8 rfq3aa8) {
            aXYSYCVY(rfq3aa8.aXYSYCVY());
            this.eszJ2B0a.put(rfq3aa8.njNibPNp, rfq3aa8);
            return this;
        }

        public XR9Xco eszJ2B0a() {
            return new XR9Xco(this.eszJ2B0a);
        }

        public AAnYcst(Map map) {
            this.eszJ2B0a = new HashMap(map);
        }
    }

    public static /* synthetic */ XR9Xco eszJ2B0a(Bundle bundle) {
        List listELbhX59K = t3jmd7k.RFQ3AA8.eLbhX59K(RFQ3AA8.gmzPK, bundle.getParcelableArrayList(zDWsfFRp(0)), UhFXwfhx.of());
        QeEV5ji.AAnYcst aAnYcst = new QeEV5ji.AAnYcst();
        for (int i10 = 0; i10 < listELbhX59K.size(); i10++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) listELbhX59K.get(i10);
            aAnYcst.oZ7qYn(rfq3aa8.njNibPNp, rfq3aa8);
        }
        return new XR9Xco(aAnYcst.zDWsfFRp());
    }

    private static String zDWsfFRp(int i10) {
        return Integer.toString(i10, 36);
    }

    public AAnYcst aXYSYCVY() {
        return new AAnYcst(this.njNibPNp);
    }

    public RFQ3AA8 eLbhX59K(DrXCNOo9 drXCNOo9) {
        return (RFQ3AA8) this.njNibPNp.get(drXCNOo9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || XR9Xco.class != obj.getClass()) {
            return false;
        }
        return this.njNibPNp.equals(((XR9Xco) obj).njNibPNp);
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    @Override // com.google.android.exoplayer2.NUIvmoc
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(zDWsfFRp(0), t3jmd7k.RFQ3AA8.dUI84(this.njNibPNp.values()));
        return bundle;
    }

    public XR9Xco(Map map) {
        this.njNibPNp = QeEV5ji.copyOf(map);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements com.google.android.exoplayer2.NUIvmoc {
        public static final com.google.android.exoplayer2.NUIvmoc.MY3jR gmzPK = new com.google.android.exoplayer2.NUIvmoc.MY3jR() { // from class: nr8mxeqi.H8UuVVi
            @Override // com.google.android.exoplayer2.NUIvmoc.MY3jR
            public final com.google.android.exoplayer2.NUIvmoc eszJ2B0a(Bundle bundle) {
                return XR9Xco.RFQ3AA8.eszJ2B0a(bundle);
            }
        };
        public final DrXCNOo9 njNibPNp;
        public final UhFXwfhx vo5p9AUA;

        public RFQ3AA8(DrXCNOo9 drXCNOo9) {
            this.njNibPNp = drXCNOo9;
            UhFXwfhx.MY3jR mY3jR = new UhFXwfhx.MY3jR();
            for (int i10 = 0; i10 < drXCNOo9.njNibPNp; i10++) {
                mY3jR.eszJ2B0a(Integer.valueOf(i10));
            }
            this.vo5p9AUA = mY3jR.ivfTYNl();
        }

        private static String eLbhX59K(int i10) {
            return Integer.toString(i10, 36);
        }

        public static /* synthetic */ RFQ3AA8 eszJ2B0a(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(eLbhX59K(0));
            t3jmd7k.MY3jR.ivfTYNl(bundle2);
            DrXCNOo9 drXCNOo9 = (DrXCNOo9) DrXCNOo9.xINpNt2d.eszJ2B0a(bundle2);
            int[] intArray = bundle.getIntArray(eLbhX59K(1));
            return intArray == null ? new RFQ3AA8(drXCNOo9) : new RFQ3AA8(drXCNOo9, com.google.common.primitives.LNd998w.eLbhX59K(intArray));
        }

        public int aXYSYCVY() {
            return t3jmd7k.XR9Xco.rjljd6i(this.njNibPNp.eLbhX59K(0).ca3iT);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && RFQ3AA8.class == obj.getClass()) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
                if (this.njNibPNp.equals(rfq3aa8.njNibPNp) && this.vo5p9AUA.equals(rfq3aa8.vo5p9AUA)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return this.njNibPNp.hashCode() + (this.vo5p9AUA.hashCode() * 31);
        }

        @Override // com.google.android.exoplayer2.NUIvmoc
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle(eLbhX59K(0), this.njNibPNp.toBundle());
            bundle.putIntArray(eLbhX59K(1), com.google.common.primitives.LNd998w.zPJpxWz(this.vo5p9AUA));
            return bundle;
        }

        public RFQ3AA8(DrXCNOo9 drXCNOo9, List list) {
            if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= drXCNOo9.njNibPNp)) {
                throw new IndexOutOfBoundsException();
            }
            this.njNibPNp = drXCNOo9;
            this.vo5p9AUA = UhFXwfhx.copyOf((Collection) list);
        }
    }
}
