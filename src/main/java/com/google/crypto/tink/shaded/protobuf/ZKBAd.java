package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ZKBAd {
    public static final ZKBAd aXYSYCVY;
    public static final ZKBAd eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ZKBAd {
        public static final Class eLbhX59K = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        public AAnYcst() {
            super();
        }

        public static List dUI84(Object obj, long j10, int i10) {
            List listZPJpxWz;
            List listOsx7Pl0E = osx7Pl0E(obj, j10);
            if (listOsx7Pl0E.isEmpty()) {
                if (listOsx7Pl0E instanceof GMtmhHQ) {
                    listZPJpxWz = new ItX6BnZf(i10);
                } else {
                    listZPJpxWz = ((listOsx7Pl0E instanceof VX4rr) && (listOsx7Pl0E instanceof IMpOqqn.LNd998w)) ? ((IMpOqqn.LNd998w) listOsx7Pl0E).zPJpxWz(i10) : new ArrayList(i10);
                }
                AjKBk.hOK23P5(obj, j10, listZPJpxWz);
                return listZPJpxWz;
            }
            if (eLbhX59K.isAssignableFrom(listOsx7Pl0E.getClass())) {
                ArrayList arrayList = new ArrayList(listOsx7Pl0E.size() + i10);
                arrayList.addAll(listOsx7Pl0E);
                AjKBk.hOK23P5(obj, j10, arrayList);
                return arrayList;
            }
            if (listOsx7Pl0E instanceof BcXKTU) {
                ItX6BnZf itX6BnZf = new ItX6BnZf(listOsx7Pl0E.size() + i10);
                itX6BnZf.addAll((BcXKTU) listOsx7Pl0E);
                AjKBk.hOK23P5(obj, j10, itX6BnZf);
                return itX6BnZf;
            }
            if ((listOsx7Pl0E instanceof VX4rr) && (listOsx7Pl0E instanceof IMpOqqn.LNd998w)) {
                IMpOqqn.LNd998w lNd998w = (IMpOqqn.LNd998w) listOsx7Pl0E;
                if (!lNd998w.rJCQt16()) {
                    IMpOqqn.LNd998w lNd998wZPJpxWz = lNd998w.zPJpxWz(listOsx7Pl0E.size() + i10);
                    AjKBk.hOK23P5(obj, j10, lNd998wZPJpxWz);
                    return lNd998wZPJpxWz;
                }
            }
            return listOsx7Pl0E;
        }

        public static List osx7Pl0E(Object obj, long j10) {
            return (List) AjKBk.gA0EO(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ZKBAd
        public void eLbhX59K(Object obj, long j10) {
            Object objUnmodifiableList;
            List list = (List) AjKBk.gA0EO(obj, j10);
            if (list instanceof GMtmhHQ) {
                objUnmodifiableList = ((GMtmhHQ) list).mK94T();
            } else {
                if (eLbhX59K.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof VX4rr) && (list instanceof IMpOqqn.LNd998w)) {
                    IMpOqqn.LNd998w lNd998w = (IMpOqqn.LNd998w) list;
                    if (lNd998w.rJCQt16()) {
                        lNd998w.uTIfLNK0();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            AjKBk.hOK23P5(obj, j10, objUnmodifiableList);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ZKBAd
        public List ivfTYNl(Object obj, long j10) {
            return dUI84(obj, j10, 10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ZKBAd
        public void zDWsfFRp(Object obj, Object obj2, long j10) {
            List listOsx7Pl0E = osx7Pl0E(obj2, j10);
            List listDUI84 = dUI84(obj, j10, listOsx7Pl0E.size());
            int size = listDUI84.size();
            int size2 = listOsx7Pl0E.size();
            if (size > 0 && size2 > 0) {
                listDUI84.addAll(listOsx7Pl0E);
            }
            if (size > 0) {
                listOsx7Pl0E = listDUI84;
            }
            AjKBk.hOK23P5(obj, j10, listOsx7Pl0E);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ZKBAd {
        public RFQ3AA8() {
            super();
        }

        public static IMpOqqn.LNd998w osx7Pl0E(Object obj, long j10) {
            return (IMpOqqn.LNd998w) AjKBk.gA0EO(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ZKBAd
        public void eLbhX59K(Object obj, long j10) {
            osx7Pl0E(obj, j10).uTIfLNK0();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ZKBAd
        public List ivfTYNl(Object obj, long j10) {
            IMpOqqn.LNd998w lNd998wOsx7Pl0E = osx7Pl0E(obj, j10);
            if (lNd998wOsx7Pl0E.rJCQt16()) {
                return lNd998wOsx7Pl0E;
            }
            int size = lNd998wOsx7Pl0E.size();
            IMpOqqn.LNd998w lNd998wZPJpxWz = lNd998wOsx7Pl0E.zPJpxWz(size == 0 ? 10 : size * 2);
            AjKBk.hOK23P5(obj, j10, lNd998wZPJpxWz);
            return lNd998wZPJpxWz;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ZKBAd
        public void zDWsfFRp(Object obj, Object obj2, long j10) {
            IMpOqqn.LNd998w lNd998wOsx7Pl0E = osx7Pl0E(obj, j10);
            IMpOqqn.LNd998w lNd998wOsx7Pl0E2 = osx7Pl0E(obj2, j10);
            int size = lNd998wOsx7Pl0E.size();
            int size2 = lNd998wOsx7Pl0E2.size();
            if (size > 0 && size2 > 0) {
                if (!lNd998wOsx7Pl0E.rJCQt16()) {
                    lNd998wOsx7Pl0E = lNd998wOsx7Pl0E.zPJpxWz(size2 + size);
                }
                lNd998wOsx7Pl0E.addAll(lNd998wOsx7Pl0E2);
            }
            if (size > 0) {
                lNd998wOsx7Pl0E2 = lNd998wOsx7Pl0E;
            }
            AjKBk.hOK23P5(obj, j10, lNd998wOsx7Pl0E2);
        }
    }

    static {
        eszJ2B0a = new AAnYcst();
        aXYSYCVY = new RFQ3AA8();
    }

    public static ZKBAd aXYSYCVY() {
        return aXYSYCVY;
    }

    public static ZKBAd eszJ2B0a() {
        return eszJ2B0a;
    }

    public abstract void eLbhX59K(Object obj, long j10);

    public abstract List ivfTYNl(Object obj, long j10);

    public abstract void zDWsfFRp(Object obj, Object obj2, long j10);

    public ZKBAd() {
    }
}
