package net.one97.paytm.base;

import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Future;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 {
    public ArrayList eszJ2B0a = new ArrayList();
    public ArrayList aXYSYCVY = new ArrayList();

    public final void aXYSYCVY() {
        eLbhX59K();
    }

    public final void eLbhX59K() {
        ArrayList arrayList = this.eszJ2B0a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Future future = (Future) obj;
            if (!future.isCancelled() && !future.isDone()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Boolean.valueOf(((Future) it2.next()).cancel(true)));
        }
        for (Pair pair : this.aXYSYCVY) {
            ((ZKBAd) pair.getFirst()).removeObserver((RNKsLmd) pair.getSecond());
        }
    }

    public final void eszJ2B0a(Future future) {
        Intrinsics.checkNotNullParameter(future, "future");
        this.eszJ2B0a.add(future);
    }
}
