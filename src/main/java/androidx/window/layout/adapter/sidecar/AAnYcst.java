package androidx.window.layout.adapter.sidecar;

import android.app.Activity;
import android.content.Context;
import androidx.window.core.Lx1jI;
import androidx.window.layout.JQAVH;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst implements j55dy3h5.MY3jR {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static final ReentrantLock ivfTYNl = new ReentrantLock();
    public static volatile AAnYcst zDWsfFRp;
    public final CopyOnWriteArrayList aXYSYCVY = new CopyOnWriteArrayList();
    public androidx.window.layout.adapter.sidecar.MY3jR eszJ2B0a;

    /* JADX INFO: renamed from: androidx.window.layout.adapter.sidecar.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public final class C0726AAnYcst implements androidx.window.layout.adapter.sidecar.MY3jR.InterfaceC0727MY3jR {
        public C0726AAnYcst() {
        }

        @Override // androidx.window.layout.adapter.sidecar.MY3jR.InterfaceC0727MY3jR
        public void eszJ2B0a(Activity activity, JQAVH newLayout) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(newLayout, "newLayout");
            for (RFQ3AA8 rfq3aa8 : AAnYcst.this.dUI84()) {
                if (Intrinsics.areEqual(rfq3aa8.zDWsfFRp(), activity)) {
                    rfq3aa8.aXYSYCVY(newLayout);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final androidx.window.layout.adapter.sidecar.MY3jR aXYSYCVY(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                if (eLbhX59K(SidecarCompat.osx7Pl0E.eLbhX59K())) {
                    SidecarCompat sidecarCompat = new SidecarCompat(context);
                    if (sidecarCompat.eszJ2B0a()) {
                        return sidecarCompat;
                    }
                    return null;
                }
            } catch (Throwable unused) {
            }
            return null;
        }

        public final boolean eLbhX59K(Lx1jI lx1jI) {
            return lx1jI != null && lx1jI.compareTo(Lx1jI.fdmP9GD.eszJ2B0a()) >= 0;
        }

        public final AAnYcst eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (AAnYcst.zDWsfFRp == null) {
                ReentrantLock reentrantLock = AAnYcst.ivfTYNl;
                reentrantLock.lock();
                try {
                    if (AAnYcst.zDWsfFRp == null) {
                        AAnYcst.zDWsfFRp = new AAnYcst(AAnYcst.eLbhX59K.aXYSYCVY(context));
                    }
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            AAnYcst aAnYcst = AAnYcst.zDWsfFRp;
            Intrinsics.checkNotNull(aAnYcst);
            return aAnYcst;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final Executor aXYSYCVY;
        public final wodoxfe.MY3jR eLbhX59K;
        public final Activity eszJ2B0a;
        public JQAVH zDWsfFRp;

        public RFQ3AA8(Activity activity, Executor executor, wodoxfe.MY3jR callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(executor, "executor");
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.eszJ2B0a = activity;
            this.aXYSYCVY = executor;
            this.eLbhX59K = callback;
        }

        public static final void eLbhX59K(RFQ3AA8 rfq3aa8, JQAVH jqavh) {
            rfq3aa8.eLbhX59K.accept(jqavh);
        }

        public final void aXYSYCVY(final JQAVH newLayoutInfo) {
            Intrinsics.checkNotNullParameter(newLayoutInfo, "newLayoutInfo");
            this.zDWsfFRp = newLayoutInfo;
            this.aXYSYCVY.execute(new Runnable() { // from class: ximl1q.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    androidx.window.layout.adapter.sidecar.AAnYcst.RFQ3AA8.eLbhX59K(this.njNibPNp, newLayoutInfo);
                }
            });
        }

        public final wodoxfe.MY3jR ivfTYNl() {
            return this.eLbhX59K;
        }

        public final JQAVH osx7Pl0E() {
            return this.zDWsfFRp;
        }

        public final Activity zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    public AAnYcst(androidx.window.layout.adapter.sidecar.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
        androidx.window.layout.adapter.sidecar.MY3jR mY3jR2 = this.eszJ2B0a;
        if (mY3jR2 != null) {
            mY3jR2.aXYSYCVY(new C0726AAnYcst());
        }
    }

    @Override // j55dy3h5.MY3jR
    public void aXYSYCVY(wodoxfe.MY3jR callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (ivfTYNl) {
            try {
                if (this.eszJ2B0a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (RFQ3AA8 rfq3aa8 : this.aXYSYCVY) {
                    if (rfq3aa8.ivfTYNl() == callback) {
                        Intrinsics.checkNotNull(rfq3aa8);
                        arrayList.add(rfq3aa8);
                    }
                }
                this.aXYSYCVY.removeAll(arrayList);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    osx7Pl0E(((RFQ3AA8) it2.next()).zDWsfFRp());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final CopyOnWriteArrayList dUI84() {
        return this.aXYSYCVY;
    }

    @Override // j55dy3h5.MY3jR
    public void eszJ2B0a(Context context, Executor executor, wodoxfe.MY3jR callback) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Unit unit = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            ReentrantLock reentrantLock = ivfTYNl;
            reentrantLock.lock();
            try {
                androidx.window.layout.adapter.sidecar.MY3jR mY3jR = this.eszJ2B0a;
                if (mY3jR == null) {
                    callback.accept(new JQAVH(CollectionsKt.emptyList()));
                    reentrantLock.unlock();
                    return;
                }
                boolean zOZ7qYn = oZ7qYn(activity);
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(activity, executor, callback);
                this.aXYSYCVY.add(rfq3aa8);
                if (zOZ7qYn) {
                    Iterator it2 = this.aXYSYCVY.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.areEqual(activity, ((RFQ3AA8) next).zDWsfFRp()));
                    RFQ3AA8 rfq3aa9 = (RFQ3AA8) next;
                    JQAVH jqavhOsx7Pl0E = rfq3aa9 != null ? rfq3aa9.osx7Pl0E() : null;
                    if (jqavhOsx7Pl0E != null) {
                        rfq3aa8.aXYSYCVY(jqavhOsx7Pl0E);
                    }
                } else {
                    mY3jR.eLbhX59K(activity);
                }
                Unit unit2 = Unit.INSTANCE;
                reentrantLock.unlock();
                unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        if (unit == null) {
            callback.accept(new JQAVH(CollectionsKt.emptyList()));
        }
    }

    public final boolean oZ7qYn(Activity activity) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.aXYSYCVY;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = copyOnWriteArrayList.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(((RFQ3AA8) it2.next()).zDWsfFRp(), activity)) {
                return true;
            }
        }
        return false;
    }

    public final void osx7Pl0E(Activity activity) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.aXYSYCVY;
        if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                if (Intrinsics.areEqual(((RFQ3AA8) it2.next()).zDWsfFRp(), activity)) {
                    return;
                }
            }
        }
        androidx.window.layout.adapter.sidecar.MY3jR mY3jR = this.eszJ2B0a;
        if (mY3jR != null) {
            mY3jR.zDWsfFRp(activity);
        }
    }
}
