package p439oa;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final AAnYcst eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final List aXYSYCVY;
        public final List eLbhX59K;
        public final char eszJ2B0a;
        public final AAnYcst[] zDWsfFRp;

        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(char c10, List exact, List children) {
            Intrinsics.checkNotNullParameter(exact, "exact");
            Intrinsics.checkNotNullParameter(children, "children");
            this.eszJ2B0a = c10;
            this.aXYSYCVY = exact;
            this.eLbhX59K = children;
            AAnYcst[] aAnYcstArr = new AAnYcst[256];
            for (int i10 = 0; i10 < 256; i10++) {
                Iterator it2 = this.eLbhX59K.iterator();
                Object obj = null;
                boolean z10 = false;
                Object obj2 = null;
                while (true) {
                    if (!it2.hasNext()) {
                        if (!z10) {
                            break;
                        }
                        obj = obj2;
                        break;
                    } else {
                        Object next = it2.next();
                        if (((AAnYcst) next).eszJ2B0a == i10) {
                            if (z10) {
                                break;
                            }
                            z10 = true;
                            obj2 = next;
                        }
                    }
                }
                aAnYcstArr[i10] = obj;
            }
            this.zDWsfFRp = aAnYcstArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final char dUI84(CharSequence s10, int i10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            return s10.charAt(i10);
        }

        public static final int osx7Pl0E(CharSequence it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            return it2.length();
        }

        public final RFQ3AA8 eLbhX59K(List from) {
            Intrinsics.checkNotNullParameter(from, "from");
            return zDWsfFRp(from, new Function1() { // from class: oa.MY3jR
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(RFQ3AA8.MY3jR.osx7Pl0E((CharSequence) obj));
                }
            }, new Function2() { // from class: oa.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Character.valueOf(RFQ3AA8.MY3jR.dUI84((CharSequence) obj, ((Integer) obj2).intValue()));
                }
            });
        }

        public final void ivfTYNl(List list, List list2, int i10, int i11, Function1 function1, Function2 function2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : list2) {
                Character ch2 = (Character) function2.invoke(obj, Integer.valueOf(i11));
                ch2.charValue();
                Object arrayList = linkedHashMap.get(ch2);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(ch2, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                char cCharValue = ((Character) entry.getKey()).charValue();
                List list3 = (List) entry.getValue();
                int i12 = i11 + 1;
                ArrayList arrayList2 = new ArrayList();
                MY3jR mY3jR = RFQ3AA8.aXYSYCVY;
                List list4 = list3;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : list4) {
                    if (((Number) function1.invoke(obj2)).intValue() > i12) {
                        arrayList3.add(obj2);
                    }
                }
                mY3jR.ivfTYNl(arrayList2, arrayList3, i10, i12, function1, function2);
                arrayList2.trimToSize();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : list4) {
                    if (((Number) function1.invoke(obj3)).intValue() == i12) {
                        arrayList4.add(obj3);
                    }
                }
                list.add(new AAnYcst(cCharValue, arrayList4, arrayList2));
            }
        }

        public final RFQ3AA8 zDWsfFRp(List from, Function1 length, Function2 charAt) {
            Object obj;
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(length, "length");
            Intrinsics.checkNotNullParameter(charAt, "charAt");
            List list = from;
            Iterator it2 = list.iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                if (it2.hasNext()) {
                    Comparable comparable = (Comparable) length.invoke(next);
                    do {
                        Object next2 = it2.next();
                        Comparable comparable2 = (Comparable) length.invoke(next2);
                        if (comparable.compareTo(comparable2) < 0) {
                            next = next2;
                            comparable = comparable2;
                        }
                    } while (it2.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            if (obj == null) {
                throw new NoSuchElementException("Unable to build char tree from an empty list");
            }
            int iIntValue = ((Number) length.invoke(obj)).intValue();
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    if (((Number) length.invoke(it3.next())).intValue() == 0) {
                        throw new IllegalArgumentException("There should be no empty entries");
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            ivfTYNl(arrayList, from, iIntValue, 0, length, charAt);
            arrayList.trimToSize();
            return new RFQ3AA8(new AAnYcst((char) 0, CollectionsKt.emptyList(), arrayList));
        }

        public MY3jR() {
        }
    }

    public RFQ3AA8(AAnYcst root) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.eszJ2B0a = root;
    }
}
