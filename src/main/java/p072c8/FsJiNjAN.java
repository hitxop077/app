package p072c8;

import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.concurrent.Future;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class FsJiNjAN {
    public ArrayList eszJ2B0a = new ArrayList();
    public ArrayList aXYSYCVY = new ArrayList();

    public final void aXYSYCVY() {
        ArrayList arrayList = this.eszJ2B0a;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            Future future = (Future) obj;
            if (!future.isCancelled() && !future.isDone()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        int size2 = arrayList2.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj2 = arrayList2.get(i12);
            i12++;
            arrayList3.add(Boolean.valueOf(((Future) obj2).cancel(true)));
        }
        ArrayList arrayList4 = this.aXYSYCVY;
        int size3 = arrayList4.size();
        while (i10 < size3) {
            Object obj3 = arrayList4.get(i10);
            i10++;
            Pair pair = (Pair) obj3;
            ((ZKBAd) pair.getFirst()).removeObserver((RNKsLmd) pair.getSecond());
        }
    }

    public final void eszJ2B0a() {
        aXYSYCVY();
    }
}
