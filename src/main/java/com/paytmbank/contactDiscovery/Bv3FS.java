package com.paytmbank.contactDiscovery;

import android.content.Context;
import androidx.lifecycle.AfGFIA;
import com.paytmbank.contactDiscovery.Bv3FS;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import p072c8.ContactBeneficiaryProvider;
import p072c8.Db8eU7XV;
import p072c8.SyncMapHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class Bv3FS {
    public static boolean zDWsfFRp;
    public static final Bv3FS eszJ2B0a = new Bv3FS();
    public static int aXYSYCVY = O5Z56VT6.MY3jR.NONE.b();
    public static CopyOnWriteArrayList eLbhX59K = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements HicDZW.AAnYcst {
        public final /* synthetic */ HicDZW.AAnYcst eszJ2B0a;

        public AAnYcst(HicDZW.AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        @Override // com.paytmbank.contactDiscovery.HicDZW.AAnYcst
        public void a() {
            HicDZW.AAnYcst.MY3jR.eszJ2B0a(this);
        }

        @Override // com.paytmbank.contactDiscovery.HicDZW.AAnYcst
        public void aXYSYCVY(int i10, boolean z10, boolean z11) {
            HicDZW.AAnYcst.MY3jR.aXYSYCVY(this, i10, z10, z11);
        }

        @Override // com.paytmbank.contactDiscovery.HicDZW.AAnYcst
        public void eLbhX59K(boolean z10, int i10, int i11, boolean z11) {
            this.eszJ2B0a.aXYSYCVY(i10, z11, false);
        }

        @Override // com.paytmbank.contactDiscovery.HicDZW.AAnYcst
        public void eszJ2B0a(O5Z56VT6.HicDZW hicDZW, Context context, int i10, boolean z10) {
            HicDZW.AAnYcst.MY3jR.zDWsfFRp(this, hicDZW, context, i10, z10);
        }

        @Override // com.paytmbank.contactDiscovery.HicDZW.AAnYcst
        public void zDWsfFRp(O5Z56VT6.HicDZW hicDZW, Context context, int i10) {
            HicDZW.AAnYcst.MY3jR.eLbhX59K(this, hicDZW, context, i10);
        }

        @Override // com.paytmbank.contactDiscovery.HicDZW.AAnYcst
        public void a(boolean z10) {
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            Bv3FS.aXYSYCVY = O5Z56VT6.MY3jR.COMPLETED.b();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements HicDZW.AAnYcst {
        @Override // com.paytmbank.contactDiscovery.HicDZW.AAnYcst
        public void a() {
            HicDZW.AAnYcst.MY3jR.eszJ2B0a(this);
        }

        @Override // com.paytmbank.contactDiscovery.HicDZW.AAnYcst
        public void aXYSYCVY(int i10, boolean z10, boolean z11) {
            Bv3FS.eszJ2B0a.dUI84(i10, z10, z11);
        }

        @Override // com.paytmbank.contactDiscovery.HicDZW.AAnYcst
        public void eLbhX59K(boolean z10, int i10, int i11, boolean z11) {
            HicDZW.AAnYcst.MY3jR.osx7Pl0E(this, z10, i10, i11, z11);
        }

        @Override // com.paytmbank.contactDiscovery.HicDZW.AAnYcst
        public void eszJ2B0a(O5Z56VT6.HicDZW hicDZW, Context context, int i10, boolean z10) {
            HicDZW.AAnYcst.MY3jR.zDWsfFRp(this, hicDZW, context, i10, z10);
        }

        @Override // com.paytmbank.contactDiscovery.HicDZW.AAnYcst
        public void zDWsfFRp(O5Z56VT6.HicDZW hicDZW, Context context, int i10) {
            HicDZW.AAnYcst.MY3jR.eLbhX59K(this, hicDZW, context, i10);
        }

        @Override // com.paytmbank.contactDiscovery.HicDZW.AAnYcst
        public void a(boolean z10) {
            HicDZW.AAnYcst.MY3jR.ivfTYNl(this, z10);
        }
    }

    public static final void osx7Pl0E(final int i10, Context context, final HicDZW.AAnYcst aAnYcst) {
        Iterator it2 = eLbhX59K.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            SyncMapHolder syncMapHolder = (SyncMapHolder) it2.next();
            if (syncMapHolder.getContactType() == i10) {
                syncMapHolder.a(eszJ2B0a.aXYSYCVY(context, syncMapHolder.getContactType(), syncMapHolder.getLaunchfrom(), true));
                syncMapHolder.b(true);
            }
        }
        Db8eU7XV.eszJ2B0a().zDWsfFRp(new Runnable() { // from class: c8.OhhnIqrf
            @Override // java.lang.Runnable
            public final void run() {
                Bv3FS.qLLw0g(aAnYcst, i10);
            }
        });
    }

    public static final void qLLw0g(HicDZW.AAnYcst aAnYcst, int i10) {
        aAnYcst.aXYSYCVY(i10, aXYSYCVY == O5Z56VT6.MY3jR.IN_PROCESS.b(), true);
    }

    public final ArrayList aXYSYCVY(Context context, int i10, int i11, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return VVpVRy.eszJ2B0a.oZ7qYn(context, i10, i11, z10);
    }

    public final void dUI84(int i10, boolean z10, boolean z11) {
        eLbhX59K.size();
        CopyOnWriteArrayList copyOnWriteArrayList = eLbhX59K;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return;
        }
        Iterator it2 = eLbhX59K.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            SyncMapHolder syncMapHolder = (SyncMapHolder) it2.next();
            syncMapHolder.getContactType();
            syncMapHolder.getList().size();
            syncMapHolder.getIsModifiedFromAPI();
            if (!syncMapHolder.getIsModifiedFromAPI() || !z11) {
                if (syncMapHolder.a(i10) && (syncMapHolder.getIsModifiedFromAPI() || syncMapHolder.getIsModifiedFromCache())) {
                    syncMapHolder.getContactType();
                    syncMapHolder.getList().size();
                    syncMapHolder.getType().setValue(new ContactBeneficiaryProvider(z10, new LinkedHashSet(syncMapHolder.getList())));
                    if (!z10) {
                        eLbhX59K.remove(syncMapHolder);
                    }
                } else if (!z10 && aXYSYCVY != O5Z56VT6.MY3jR.IN_PROCESS.b()) {
                    eLbhX59K.remove(syncMapHolder);
                }
            }
        }
    }

    public final CopyOnWriteArrayList eLbhX59K() {
        return eLbhX59K;
    }

    public final AfGFIA eszJ2B0a(Context context, int i10, int i11, Integer[] syncingParms) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(syncingParms, "syncingParms");
        if (aXYSYCVY != O5Z56VT6.MY3jR.IN_PROCESS.b()) {
            zDWsfFRp = false;
        }
        AfGFIA afGFIA = new AfGFIA();
        ivfTYNl(i10, i11, afGFIA, syncingParms);
        oZ7qYn(context, i10, i11, syncingParms, new MY3jR());
        return afGFIA;
    }

    public final void ivfTYNl(int i10, int i11, AfGFIA afGFIA, Integer[] numArr) {
        if (eLbhX59K == null) {
            eLbhX59K = new CopyOnWriteArrayList();
        }
        eLbhX59K.add(new SyncMapHolder(i11, i10, afGFIA, ArraysKt.contains(numArr, Integer.valueOf(O5Z56VT6.W7Cnq5.NONE.b()))));
    }

    public final void oZ7qYn(Context context, int i10, int i11, Integer[] numArr, HicDZW.AAnYcst aAnYcst) {
        if (p497q7.Lx1jI.ywA25jds(context)) {
            int i12 = aXYSYCVY;
            O5Z56VT6.MY3jR mY3jR = O5Z56VT6.MY3jR.IN_PROCESS;
            boolean z10 = false;
            if (i12 != mY3jR.b() && !ArraysKt.contains(numArr, Integer.valueOf(O5Z56VT6.W7Cnq5.NONE.b()))) {
                zDWsfFRp = false;
                aXYSYCVY = mY3jR.b();
                z10 = true;
            }
            rjljd6i(context, i11, aAnYcst);
            if (z10) {
                zPJpxWz(context, i10, aAnYcst, i11, numArr);
            }
        }
    }

    public final void rjljd6i(final Context context, final int i10, final HicDZW.AAnYcst listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (zDWsfFRp) {
            return;
        }
        Db8eU7XV.eszJ2B0a().aXYSYCVY(new Runnable() { // from class: c8.Ctz0A
            @Override // java.lang.Runnable
            public final void run() {
                Bv3FS.osx7Pl0E(i10, context, listener);
            }
        });
    }

    public final void zPJpxWz(Context context, int i10, HicDZW.AAnYcst aAnYcst, int i11, Integer[] numArr) {
        new LNd998w(context, i10, new AAnYcst(aAnYcst), i11).ivfTYNl(numArr);
    }
}
