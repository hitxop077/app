package androidx.datastore.preferences.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR implements BgOcqi {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractC0595MY3jR implements BgOcqi.MY3jR {
        public static void ivfTYNl(Iterable iterable, List list) {
            RkdvoZ.eszJ2B0a(iterable);
            if (!(iterable instanceof ZKBAd)) {
                if (iterable instanceof DrXCNOo9) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    osx7Pl0E(iterable, list);
                    return;
                }
            }
            List listUYRSwDm = ((ZKBAd) iterable).uYRSwDm();
            ZKBAd zKBAd = (ZKBAd) list;
            int size = list.size();
            for (Object obj : listUYRSwDm) {
                if (obj == null) {
                    String str = "Element at index " + (zKBAd.size() - size) + " is null.";
                    for (int size2 = zKBAd.size() - 1; size2 >= size; size2--) {
                        zKBAd.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof GU39Hcg) {
                    zKBAd.rD35B((GU39Hcg) obj);
                } else if (obj instanceof byte[]) {
                    zKBAd.rD35B(GU39Hcg.copyFrom((byte[]) obj));
                } else {
                    zKBAd.add((String) obj);
                }
            }
        }

        public static CPitRVD oZ7qYn(BgOcqi bgOcqi) {
            return new CPitRVD(bgOcqi);
        }

        public static void osx7Pl0E(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }
    }

    public static void ivfTYNl(Iterable iterable, List list) {
        AbstractC0595MY3jR.ivfTYNl(iterable, list);
    }

    public CPitRVD dUI84() {
        return new CPitRVD(this);
    }

    public void oZ7qYn(OutputStream outputStream) {
        Lx1jI lx1jIWZvYQ = Lx1jI.wZvYQ(outputStream, Lx1jI.jdF33N(aXYSYCVY()));
        zDWsfFRp(lx1jIWZvYQ);
        lx1jIWZvYQ.bzHsCEa();
    }

    public abstract int osx7Pl0E(D4KLUvX d4KLUvX);
}
