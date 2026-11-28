package net.one97.paytm.utils;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import net.one97.storefront.listeners.IVerticalCallbackListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ECK8f {
    public static final CopyOnWriteArrayList eszJ2B0a = new CopyOnWriteArrayList();
    public static final AtomicInteger aXYSYCVY = new AtomicInteger(0);

    public static void aXYSYCVY() {
        CopyOnWriteArrayList copyOnWriteArrayList = eszJ2B0a;
        copyOnWriteArrayList.size();
        if (copyOnWriteArrayList.removeIf(new Predicate() { // from class: net.one97.paytm.utils.Kuh1mAB7
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ECK8f.eszJ2B0a((IVerticalCallbackListener) obj);
            }
        })) {
            copyOnWriteArrayList.size();
            copyOnWriteArrayList.size();
        }
    }

    public static void eLbhX59K(List list) {
        if (list == null) {
            return;
        }
        aXYSYCVY.incrementAndGet();
        CopyOnWriteArrayList<IVerticalCallbackListener> copyOnWriteArrayList = eszJ2B0a;
        copyOnWriteArrayList.size();
        list.size();
        for (IVerticalCallbackListener iVerticalCallbackListener : copyOnWriteArrayList) {
            if (iVerticalCallbackListener != null) {
                try {
                    iVerticalCallbackListener.onSuccess(list);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }
        aXYSYCVY();
    }

    public static /* synthetic */ boolean eszJ2B0a(IVerticalCallbackListener iVerticalCallbackListener) {
        return iVerticalCallbackListener == null;
    }

    public static boolean zDWsfFRp(IVerticalCallbackListener iVerticalCallbackListener) {
        if (iVerticalCallbackListener == null) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = eszJ2B0a;
        if (copyOnWriteArrayList.contains(iVerticalCallbackListener)) {
            return false;
        }
        copyOnWriteArrayList.add(iVerticalCallbackListener);
        copyOnWriteArrayList.size();
        return true;
    }
}
