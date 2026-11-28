package Yb;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: Yb.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0243MY3jR {
        public static void aXYSYCVY(MY3jR mY3jR, ItemTable... list) {
            Intrinsics.checkNotNullParameter(list, "list");
            if (mY3jR.eszJ2B0a() == 0) {
                mY3jR.zDWsfFRp((ItemTable[]) Arrays.copyOf(list, list.length));
                return;
            }
            for (ItemTable itemTable : list) {
                List listIvfTYNl = mY3jR.ivfTYNl(itemTable.getKeyValue());
                if (listIvfTYNl == null || listIvfTYNl.isEmpty()) {
                    mY3jR.oZ7qYn(itemTable);
                } else {
                    itemTable.zDWsfFRp(((ItemTable) listIvfTYNl.get(0)).getId());
                    mY3jR.dUI84(itemTable);
                }
            }
        }

        public static void eszJ2B0a(MY3jR mY3jR, ItemTable... list) {
            Intrinsics.checkNotNullParameter(list, "list");
            mY3jR.osx7Pl0E();
            mY3jR.zDWsfFRp((ItemTable[]) Arrays.copyOf(list, list.length));
        }
    }

    void aXYSYCVY(ItemTable... itemTableArr);

    void dUI84(ItemTable itemTable);

    void eLbhX59K(ItemTable... itemTableArr);

    int eszJ2B0a();

    List getData();

    List ivfTYNl(String str);

    void oZ7qYn(ItemTable itemTable);

    void osx7Pl0E();

    void zDWsfFRp(ItemTable... itemTableArr);
}
