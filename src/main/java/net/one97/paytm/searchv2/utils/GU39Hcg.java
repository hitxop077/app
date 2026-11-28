package net.one97.paytm.searchv2.utils;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class GU39Hcg {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends GU39Hcg {
        public final int aXYSYCVY;
        public final Object eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(int i10, Object model) {
            super(null);
            Intrinsics.checkNotNullParameter(model, "model");
            this.aXYSYCVY = i10;
            this.eLbhX59K = model;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.aXYSYCVY == aAnYcst.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K);
        }

        public final Object eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (Integer.hashCode(this.aXYSYCVY) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "Inserted(position=" + this.aXYSYCVY + ", model=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends GU39Hcg {
        public static final LNd998w aXYSYCVY = new LNd998w();

        public LNd998w() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Integer aXYSYCVY(List list, List list2) {
            int size = list2.size();
            Integer numValueOf = null;
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                if (i10 < list.size() && list.get(i10) == list2.get(i11)) {
                    i10++;
                } else {
                    if (numValueOf != null) {
                        return null;
                    }
                    numValueOf = Integer.valueOf(i11);
                }
            }
            if (i10 == list.size()) {
                return numValueOf;
            }
            return null;
        }

        public final boolean eLbhX59K(List list, List list2) {
            if (list.size() != list2.size()) {
                return false;
            }
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (list.get(i10) != list2.get(i10)) {
                    return false;
                }
            }
            return true;
        }

        public final GU39Hcg eszJ2B0a(List old, List list) {
            Intrinsics.checkNotNullParameter(old, "old");
            Intrinsics.checkNotNullParameter(list, "new");
            int size = list.size() - old.size();
            if (size == -1) {
                return ivfTYNl(aXYSYCVY(list, old), old);
            }
            if (size != 0) {
                return size != 1 ? N1vNRFSd.aXYSYCVY : zDWsfFRp(aXYSYCVY(old, list), list);
            }
            return eLbhX59K(old, list) ? LNd998w.aXYSYCVY : N1vNRFSd.aXYSYCVY;
        }

        public final GU39Hcg ivfTYNl(Integer num, List list) {
            Object obj;
            return (num == null || (obj = list.get(num.intValue())) == null) ? N1vNRFSd.aXYSYCVY : new RFQ3AA8(num.intValue(), obj);
        }

        public final GU39Hcg zDWsfFRp(Integer num, List list) {
            Object obj;
            return (num == null || (obj = list.get(num.intValue())) == null) ? N1vNRFSd.aXYSYCVY : new AAnYcst(num.intValue(), obj);
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends GU39Hcg {
        public static final N1vNRFSd aXYSYCVY = new N1vNRFSd();

        public N1vNRFSd() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends GU39Hcg {
        public final int aXYSYCVY;
        public final Object eLbhX59K;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(int i10, Object model) {
            super(null);
            Intrinsics.checkNotNullParameter(model, "model");
            this.aXYSYCVY = i10;
            this.eLbhX59K = model;
        }

        public final int aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RFQ3AA8)) {
                return false;
            }
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
            return this.aXYSYCVY == rfq3aa8.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, rfq3aa8.eLbhX59K);
        }

        public final Object eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int hashCode() {
            return (Integer.hashCode(this.aXYSYCVY) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "Removed(position=" + this.aXYSYCVY + ", model=" + this.eLbhX59K + ")";
        }
    }

    public /* synthetic */ GU39Hcg(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public GU39Hcg() {
    }
}
