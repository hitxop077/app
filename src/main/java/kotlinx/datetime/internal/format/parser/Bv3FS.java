package kotlinx.datetime.internal.format.parser;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((HicDZW) obj2).aXYSYCVY()), Integer.valueOf(((HicDZW) obj).aXYSYCVY()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final Gyx10a aXYSYCVY;
        public final int eLbhX59K;
        public final Object eszJ2B0a;

        public MY3jR(Object obj, Gyx10a parserStructure, int i10) {
            Intrinsics.checkNotNullParameter(parserStructure, "parserStructure");
            this.eszJ2B0a = obj;
            this.aXYSYCVY = parserStructure;
            this.eLbhX59K = i10;
        }

        public final Object aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public final Gyx10a eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return this.eLbhX59K;
        }
    }

    public static final RFQ3AA8 aXYSYCVY(Gyx10a gyx10a, CharSequence input, RFQ3AA8 initialContainer, int i10) throws JQAVH {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(initialContainer, "initialContainer");
        ArrayList arrayList = new ArrayList();
        List listMutableListOf = CollectionsKt.mutableListOf(new MY3jR(initialContainer, gyx10a, i10));
        while (true) {
            MY3jR mY3jR = (MY3jR) CollectionsKt.removeLastOrNull(listMutableListOf);
            if (mY3jR != null) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) ((RFQ3AA8) mY3jR.aXYSYCVY()).copy();
                int iEszJ2B0a = mY3jR.eszJ2B0a();
                Gyx10a gyx10aELbhX59K = mY3jR.eLbhX59K();
                int size = gyx10aELbhX59K.aXYSYCVY().size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        if (!gyx10aELbhX59K.eszJ2B0a().isEmpty()) {
                            int size2 = gyx10aELbhX59K.eszJ2B0a().size() - 1;
                            if (size2 < 0) {
                                break;
                            }
                            while (true) {
                                int i12 = size2 - 1;
                                listMutableListOf.add(new MY3jR(rfq3aa8, (Gyx10a) gyx10aELbhX59K.eszJ2B0a().get(size2), iEszJ2B0a));
                                if (i12 < 0) {
                                    break;
                                }
                                size2 = i12;
                            }
                        } else {
                            if (iEszJ2B0a != input.length()) {
                                arrayList.add(new HicDZW(iEszJ2B0a, VVpVRy.INSTANCE));
                                break;
                            }
                            return rfq3aa8;
                        }
                    } else {
                        Object objEszJ2B0a = ((U080F) gyx10aELbhX59K.aXYSYCVY().get(i11)).eszJ2B0a(rfq3aa8, input, iEszJ2B0a);
                        if (!(objEszJ2B0a instanceof Integer)) {
                            if (objEszJ2B0a instanceof HicDZW) {
                                arrayList.add((HicDZW) objEszJ2B0a);
                                break;
                            }
                            throw new IllegalStateException(("Unexpected parse result: " + objEszJ2B0a).toString());
                        }
                        iEszJ2B0a = ((Number) objEszJ2B0a).intValue();
                        i11++;
                    }
                }
            } else {
                if (arrayList.size() > 1) {
                    CollectionsKt.sortWith(arrayList, new AAnYcst());
                }
                throw new JQAVH(arrayList);
            }
        }
    }

    public static /* synthetic */ RFQ3AA8 eLbhX59K(Gyx10a gyx10a, CharSequence charSequence, RFQ3AA8 rfq3aa8, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return aXYSYCVY(gyx10a, charSequence, rfq3aa8, i10);
    }

    public static Gyx10a eszJ2B0a(Gyx10a commands) {
        Intrinsics.checkNotNullParameter(commands, "commands");
        return commands;
    }
}
