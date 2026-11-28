package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AfGFIA {
    public static final AfGFIA aXYSYCVY;
    public static final AfGFIA eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends AfGFIA {
        public static final Class eLbhX59K = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        public AAnYcst() {
            super();
        }

        public static List dUI84(Object obj, long j10, int i10) {
            List listZPJpxWz;
            List listOsx7Pl0E = osx7Pl0E(obj, j10);
            if (listOsx7Pl0E.isEmpty()) {
                if (listOsx7Pl0E instanceof Qq2TyU2J) {
                    listZPJpxWz = new EY5bX(i10);
                } else {
                    listZPJpxWz = ((listOsx7Pl0E instanceof B7egvu) && (listOsx7Pl0E instanceof RkdvoZ.N1vNRFSd)) ? ((RkdvoZ.N1vNRFSd) listOsx7Pl0E).zPJpxWz(i10) : new ArrayList(i10);
                }
                Ctz0A.bzHsCEa(obj, j10, listZPJpxWz);
                return listZPJpxWz;
            }
            if (eLbhX59K.isAssignableFrom(listOsx7Pl0E.getClass())) {
                ArrayList arrayList = new ArrayList(listOsx7Pl0E.size() + i10);
                arrayList.addAll(listOsx7Pl0E);
                Ctz0A.bzHsCEa(obj, j10, arrayList);
                return arrayList;
            }
            if (listOsx7Pl0E instanceof FjjWA4N) {
                EY5bX eY5bX = new EY5bX(listOsx7Pl0E.size() + i10);
                eY5bX.addAll((FjjWA4N) listOsx7Pl0E);
                Ctz0A.bzHsCEa(obj, j10, eY5bX);
                return eY5bX;
            }
            if ((listOsx7Pl0E instanceof B7egvu) && (listOsx7Pl0E instanceof RkdvoZ.N1vNRFSd)) {
                RkdvoZ.N1vNRFSd n1vNRFSd = (RkdvoZ.N1vNRFSd) listOsx7Pl0E;
                if (!n1vNRFSd.rJCQt16()) {
                    RkdvoZ.N1vNRFSd n1vNRFSdZPJpxWz = n1vNRFSd.zPJpxWz(listOsx7Pl0E.size() + i10);
                    Ctz0A.bzHsCEa(obj, j10, n1vNRFSdZPJpxWz);
                    return n1vNRFSdZPJpxWz;
                }
            }
            return listOsx7Pl0E;
        }

        public static List osx7Pl0E(Object obj, long j10) {
            return (List) Ctz0A.z3luKc(obj, j10);
        }

        @Override // com.google.protobuf.AfGFIA
        public void eLbhX59K(Object obj, long j10) {
            Object objUnmodifiableList;
            List list = (List) Ctz0A.z3luKc(obj, j10);
            if (list instanceof Qq2TyU2J) {
                objUnmodifiableList = ((Qq2TyU2J) list).mK94T();
            } else {
                if (eLbhX59K.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof B7egvu) && (list instanceof RkdvoZ.N1vNRFSd)) {
                    RkdvoZ.N1vNRFSd n1vNRFSd = (RkdvoZ.N1vNRFSd) list;
                    if (n1vNRFSd.rJCQt16()) {
                        n1vNRFSd.uTIfLNK0();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            Ctz0A.bzHsCEa(obj, j10, objUnmodifiableList);
        }

        @Override // com.google.protobuf.AfGFIA
        public List ivfTYNl(Object obj, long j10) {
            return dUI84(obj, j10, 10);
        }

        @Override // com.google.protobuf.AfGFIA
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
            Ctz0A.bzHsCEa(obj, j10, listOsx7Pl0E);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AfGFIA {
        public RFQ3AA8() {
            super();
        }

        public static RkdvoZ.N1vNRFSd osx7Pl0E(Object obj, long j10) {
            return (RkdvoZ.N1vNRFSd) Ctz0A.z3luKc(obj, j10);
        }

        @Override // com.google.protobuf.AfGFIA
        public void eLbhX59K(Object obj, long j10) {
            osx7Pl0E(obj, j10).uTIfLNK0();
        }

        @Override // com.google.protobuf.AfGFIA
        public List ivfTYNl(Object obj, long j10) {
            RkdvoZ.N1vNRFSd n1vNRFSdOsx7Pl0E = osx7Pl0E(obj, j10);
            if (n1vNRFSdOsx7Pl0E.rJCQt16()) {
                return n1vNRFSdOsx7Pl0E;
            }
            int size = n1vNRFSdOsx7Pl0E.size();
            RkdvoZ.N1vNRFSd n1vNRFSdZPJpxWz = n1vNRFSdOsx7Pl0E.zPJpxWz(size == 0 ? 10 : size * 2);
            Ctz0A.bzHsCEa(obj, j10, n1vNRFSdZPJpxWz);
            return n1vNRFSdZPJpxWz;
        }

        @Override // com.google.protobuf.AfGFIA
        public void zDWsfFRp(Object obj, Object obj2, long j10) {
            RkdvoZ.N1vNRFSd n1vNRFSdOsx7Pl0E = osx7Pl0E(obj, j10);
            RkdvoZ.N1vNRFSd n1vNRFSdOsx7Pl0E2 = osx7Pl0E(obj2, j10);
            int size = n1vNRFSdOsx7Pl0E.size();
            int size2 = n1vNRFSdOsx7Pl0E2.size();
            if (size > 0 && size2 > 0) {
                if (!n1vNRFSdOsx7Pl0E.rJCQt16()) {
                    n1vNRFSdOsx7Pl0E = n1vNRFSdOsx7Pl0E.zPJpxWz(size2 + size);
                }
                n1vNRFSdOsx7Pl0E.addAll(n1vNRFSdOsx7Pl0E2);
            }
            if (size > 0) {
                n1vNRFSdOsx7Pl0E2 = n1vNRFSdOsx7Pl0E;
            }
            Ctz0A.bzHsCEa(obj, j10, n1vNRFSdOsx7Pl0E2);
        }
    }

    static {
        eszJ2B0a = new AAnYcst();
        aXYSYCVY = new RFQ3AA8();
    }

    public static AfGFIA aXYSYCVY() {
        return aXYSYCVY;
    }

    public static AfGFIA eszJ2B0a() {
        return eszJ2B0a;
    }

    public abstract void eLbhX59K(Object obj, long j10);

    public abstract List ivfTYNl(Object obj, long j10);

    public abstract void zDWsfFRp(Object obj, Object obj2, long j10);

    public AfGFIA() {
    }
}
