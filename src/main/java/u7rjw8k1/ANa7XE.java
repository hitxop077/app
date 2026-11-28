package u7rjw8k1;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ANa7XE {
    public final kotlinx.coroutines.flow.ItX6BnZf aXYSYCVY;
    public final kotlinx.coroutines.flow.ItX6BnZf eLbhX59K;
    public final androidx.navigation.internal.IMpOqqn eszJ2B0a = new androidx.navigation.internal.IMpOqqn();
    public final kotlinx.coroutines.flow.CWlPQz9u ivfTYNl;
    public final kotlinx.coroutines.flow.CWlPQz9u osx7Pl0E;
    public boolean zDWsfFRp;

    public ANa7XE() {
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(CollectionsKt.emptyList());
        this.aXYSYCVY = itX6BnZfEszJ2B0a;
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZfEszJ2B0a2 = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(SetsKt.emptySet());
        this.eLbhX59K = itX6BnZfEszJ2B0a2;
        this.ivfTYNl = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        this.osx7Pl0E = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
    }

    public abstract LksRT6 aXYSYCVY(B7egvu b7egvu, Bundle bundle);

    public void dUI84(LksRT6 backStackEntry) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        synchronized (this.eszJ2B0a) {
            try {
                List mutableList = CollectionsKt.toMutableList((Collection) eLbhX59K().getValue());
                ListIterator listIterator = mutableList.listIterator(mutableList.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    } else if (Intrinsics.areEqual(((LksRT6) listIterator.previous()).osx7Pl0E(), backStackEntry.osx7Pl0E())) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                mutableList.set(iNextIndex, backStackEntry);
                this.aXYSYCVY.setValue(mutableList);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final kotlinx.coroutines.flow.CWlPQz9u eLbhX59K() {
        return this.ivfTYNl;
    }

    public final boolean ivfTYNl() {
        return this.zDWsfFRp;
    }

    public void oZ7qYn(LksRT6 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        List list = (List) this.ivfTYNl.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            LksRT6 lksRT6 = (LksRT6) listIterator.previous();
            if (Intrinsics.areEqual(lksRT6.osx7Pl0E(), backStackEntry.osx7Pl0E())) {
                kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.eLbhX59K;
                itX6BnZf.setValue(SetsKt.plus((Set<? extends LksRT6>) SetsKt.plus((Set<? extends LksRT6>) itX6BnZf.getValue(), lksRT6), backStackEntry));
                dUI84(backStackEntry);
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public void osx7Pl0E(LksRT6 entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.eLbhX59K;
        itX6BnZf.setValue(SetsKt.minus((Set<? extends LksRT6>) itX6BnZf.getValue(), entry));
    }

    public void q1ORKN(LksRT6 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        synchronized (this.eszJ2B0a) {
            this.aXYSYCVY.setValue(CollectionsKt.plus((Collection<? extends LksRT6>) this.aXYSYCVY.getValue(), backStackEntry));
            Unit unit = Unit.INSTANCE;
        }
    }

    public void qLLw0g(LksRT6 entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.eLbhX59K;
        itX6BnZf.setValue(SetsKt.plus((Set<? extends LksRT6>) itX6BnZf.getValue(), entry));
    }

    public void rjljd6i(LksRT6 popUpTo, boolean z10) {
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        synchronized (this.eszJ2B0a) {
            try {
                kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.aXYSYCVY;
                Iterable iterable = (Iterable) this.aXYSYCVY.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterable) {
                    if (Intrinsics.areEqual((LksRT6) obj, popUpTo)) {
                        break;
                    } else {
                        arrayList.add(obj);
                    }
                }
                itX6BnZf.setValue(arrayList);
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void uTIfLNK0(LksRT6 backStackEntry) {
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        Iterable iterable = (Iterable) this.eLbhX59K.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                if (((LksRT6) it2.next()) == backStackEntry) {
                    Iterable iterable2 = (Iterable) this.ivfTYNl.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        Iterator it3 = iterable2.iterator();
                        while (it3.hasNext()) {
                            if (((LksRT6) it3.next()) == backStackEntry) {
                                return;
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
        LksRT6 lksRT6 = (LksRT6) CollectionsKt.lastOrNull((List) this.ivfTYNl.getValue());
        if (lksRT6 != null) {
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.eLbhX59K;
            itX6BnZf.setValue(SetsKt.plus((Set<? extends LksRT6>) itX6BnZf.getValue(), lksRT6));
        }
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf2 = this.eLbhX59K;
        itX6BnZf2.setValue(SetsKt.plus((Set<? extends LksRT6>) itX6BnZf2.getValue(), backStackEntry));
        q1ORKN(backStackEntry);
    }

    public final void uYRSwDm(boolean z10) {
        this.zDWsfFRp = z10;
    }

    public final kotlinx.coroutines.flow.CWlPQz9u zDWsfFRp() {
        return this.osx7Pl0E;
    }

    public void zPJpxWz(LksRT6 popUpTo, boolean z10) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(popUpTo, "popUpTo");
        Iterable iterable = (Iterable) this.eLbhX59K.getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                if (((LksRT6) it2.next()) == popUpTo) {
                    Iterable iterable2 = (Iterable) this.ivfTYNl.getValue();
                    if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                        return;
                    }
                    Iterator it3 = iterable2.iterator();
                    while (it3.hasNext()) {
                        if (((LksRT6) it3.next()) == popUpTo) {
                            break;
                        }
                    }
                    return;
                }
            }
        }
        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.eLbhX59K;
        itX6BnZf.setValue(SetsKt.plus((Set<? extends LksRT6>) itX6BnZf.getValue(), popUpTo));
        List list = (List) this.ivfTYNl.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            LksRT6 lksRT6 = (LksRT6) objPrevious;
            if (!Intrinsics.areEqual(lksRT6, popUpTo) && ((List) this.ivfTYNl.getValue()).lastIndexOf(lksRT6) < ((List) this.ivfTYNl.getValue()).lastIndexOf(popUpTo)) {
                break;
            }
        }
        LksRT6 lksRT7 = (LksRT6) objPrevious;
        if (lksRT7 != null) {
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf2 = this.eLbhX59K;
            itX6BnZf2.setValue(SetsKt.plus((Set<? extends LksRT6>) itX6BnZf2.getValue(), lksRT7));
        }
        rjljd6i(popUpTo, z10);
    }
}
