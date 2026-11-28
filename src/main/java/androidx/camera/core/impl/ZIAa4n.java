package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZIAa4n {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements z4yzqcs.RFQ3AA8 {
        public final /* synthetic */ androidx.concurrent.futures.RFQ3AA8.MY3jR aXYSYCVY;
        public final /* synthetic */ boolean eszJ2B0a;

        public MY3jR(boolean z10, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = mY3jR;
        }

        @Override // z4yzqcs.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List list) {
            wodoxfe.HicDZW.dUI84(list);
            ArrayList arrayList = new ArrayList(list);
            if (this.eszJ2B0a) {
                arrayList.removeAll(Collections.singleton(null));
            }
            this.aXYSYCVY.eLbhX59K(arrayList);
        }

        @Override // z4yzqcs.RFQ3AA8
        public void onFailure(Throwable th2) {
            if (th2 instanceof TimeoutException) {
                this.aXYSYCVY.osx7Pl0E(th2);
            } else {
                this.aXYSYCVY.eLbhX59K(Collections.EMPTY_LIST);
            }
        }
    }

    public static void eLbhX59K(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((BcXKTU) it2.next()).ivfTYNl();
        }
    }

    public static /* synthetic */ Object eszJ2B0a(final kh5243.N1vNRFSd n1vNRFSd, Executor executor, boolean z10, Collection collection, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        mY3jR.eszJ2B0a(new Runnable() { // from class: androidx.camera.core.impl.Wg91SLQ
            @Override // java.lang.Runnable
            public final void run() {
                n1vNRFSd.cancel(true);
            }
        }, executor);
        z4yzqcs.SFMiYa.zPJpxWz(n1vNRFSd, new MY3jR(z10, mY3jR), executor);
        return "surfaceList[" + collection + "]";
    }

    public static kh5243.N1vNRFSd ivfTYNl(final Collection collection, final boolean z10, long j10, final Executor executor, ScheduledExecutorService scheduledExecutorService) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            arrayList.add(z4yzqcs.SFMiYa.rtsRj(((BcXKTU) it2.next()).zPJpxWz()));
        }
        final kh5243.N1vNRFSd n1vNRFSdJAM6dcNA = z4yzqcs.SFMiYa.jAM6dcNA(j10, scheduledExecutorService, z4yzqcs.SFMiYa.sMxPLer(arrayList));
        return androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: androidx.camera.core.impl.AjKBk
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return ZIAa4n.eszJ2B0a(n1vNRFSdJAM6dcNA, executor, z10, collection, mY3jR);
            }
        });
    }

    public static void zDWsfFRp(List list) throws BcXKTU.MY3jR {
        if (list.isEmpty()) {
            return;
        }
        int i10 = 0;
        do {
            try {
                ((BcXKTU) list.get(i10)).q1ORKN();
                i10++;
            } catch (BcXKTU.MY3jR e10) {
                for (int i11 = i10 - 1; i11 >= 0; i11--) {
                    ((BcXKTU) list.get(i11)).ivfTYNl();
                }
                throw e10;
            }
        } while (i10 < list.size());
    }
}
