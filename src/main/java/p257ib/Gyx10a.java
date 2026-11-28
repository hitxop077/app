package p257ib;

import androidx.concurrent.futures.AAnYcst;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class Gyx10a {
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;
    public static final /* synthetic */ AtomicReferenceFieldUpdater njNibPNp = AtomicReferenceFieldUpdater.newUpdater(Gyx10a.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater vo5p9AUA = AtomicReferenceFieldUpdater.newUpdater(Gyx10a.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater gmzPK = AtomicReferenceFieldUpdater.newUpdater(Gyx10a.class, Object.class, "_removedRef$volatile");

    public final Gyx10a dUI84() {
        Gyx10a gyx10a;
        Object obj;
        while (true) {
            Gyx10a gyx10a2 = (Gyx10a) vo5p9AUA.get(this);
            gyx10a = gyx10a2;
            while (true) {
                Gyx10a gyx10a3 = null;
                while (true) {
                    obj = njNibPNp.get(gyx10a);
                    if (obj == this) {
                        if (gyx10a2 != gyx10a && !AAnYcst.eszJ2B0a(vo5p9AUA, this, gyx10a2, gyx10a)) {
                            break;
                        }
                        break;
                    }
                    if (mTWLV()) {
                        return null;
                    }
                    if (!(obj instanceof IMpOqqn)) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        gyx10a3 = gyx10a;
                        gyx10a = (Gyx10a) obj;
                    } else {
                        if (gyx10a3 != null) {
                            break;
                        }
                        gyx10a = (Gyx10a) vo5p9AUA.get(gyx10a);
                    }
                }
                if (!AAnYcst.eszJ2B0a(njNibPNp, gyx10a3, gyx10a, ((IMpOqqn) obj).eszJ2B0a)) {
                    break;
                }
                gyx10a = gyx10a3;
            }
        }
        return gyx10a;
    }

    public final boolean eLbhX59K(Gyx10a gyx10a, int i10) {
        Gyx10a gyx10aQ1ORKN;
        do {
            gyx10aQ1ORKN = q1ORKN();
            if (gyx10aQ1ORKN instanceof U080F) {
                return (((U080F) gyx10aQ1ORKN).zYD7SXW6 & i10) == 0 && gyx10aQ1ORKN.eLbhX59K(gyx10a, i10);
            }
        } while (!gyx10aQ1ORKN.zDWsfFRp(gyx10a, this));
        return true;
    }

    public final boolean ivfTYNl(Gyx10a gyx10a) {
        vo5p9AUA.set(gyx10a, this);
        njNibPNp.set(gyx10a, this);
        while (zPJpxWz() == this) {
            if (AAnYcst.eszJ2B0a(njNibPNp, this, this, gyx10a)) {
                gyx10a.rjljd6i(this);
                return true;
            }
        }
        return false;
    }

    public final Gyx10a jAM6dcNA() {
        Object objZPJpxWz;
        Gyx10a gyx10a;
        do {
            objZPJpxWz = zPJpxWz();
            if (objZPJpxWz instanceof IMpOqqn) {
                return ((IMpOqqn) objZPJpxWz).eszJ2B0a;
            }
            if (objZPJpxWz == this) {
                return (Gyx10a) objZPJpxWz;
            }
            Intrinsics.checkNotNull(objZPJpxWz, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            gyx10a = (Gyx10a) objZPJpxWz;
        } while (!AAnYcst.eszJ2B0a(njNibPNp, this, objZPJpxWz, gyx10a.rtsRj()));
        gyx10a.dUI84();
        return null;
    }

    public boolean mTWLV() {
        return zPJpxWz() instanceof IMpOqqn;
    }

    public final Gyx10a oZ7qYn(Gyx10a gyx10a) {
        while (gyx10a.mTWLV()) {
            gyx10a = (Gyx10a) vo5p9AUA.get(gyx10a);
        }
        return gyx10a;
    }

    public final void osx7Pl0E(int i10) {
        eLbhX59K(new U080F(i10), i10);
    }

    public final Gyx10a q1ORKN() {
        Gyx10a gyx10aDUI84 = dUI84();
        return gyx10aDUI84 == null ? oZ7qYn((Gyx10a) vo5p9AUA.get(this)) : gyx10aDUI84;
    }

    public final Gyx10a qLLw0g() {
        Gyx10a gyx10a;
        Object objZPJpxWz = zPJpxWz();
        IMpOqqn iMpOqqn = objZPJpxWz instanceof IMpOqqn ? (IMpOqqn) objZPJpxWz : null;
        if (iMpOqqn != null && (gyx10a = iMpOqqn.eszJ2B0a) != null) {
            return gyx10a;
        }
        Intrinsics.checkNotNull(objZPJpxWz, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (Gyx10a) objZPJpxWz;
    }

    public boolean rJCQt16() {
        return jAM6dcNA() == null;
    }

    public final void rjljd6i(Gyx10a gyx10a) {
        Gyx10a gyx10a2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = vo5p9AUA;
        do {
            gyx10a2 = (Gyx10a) atomicReferenceFieldUpdater.get(gyx10a);
            if (zPJpxWz() != gyx10a) {
                return;
            }
        } while (!AAnYcst.eszJ2B0a(vo5p9AUA, gyx10a, gyx10a2, this));
        if (mTWLV()) {
            gyx10a.dUI84();
        }
    }

    public final IMpOqqn rtsRj() {
        IMpOqqn iMpOqqn = (IMpOqqn) gmzPK.get(this);
        if (iMpOqqn != null) {
            return iMpOqqn;
        }
        IMpOqqn iMpOqqn2 = new IMpOqqn(this);
        gmzPK.set(this, iMpOqqn2);
        return iMpOqqn2;
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: ib.Gyx10a.MY3jR
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return FsJiNjAN.eszJ2B0a(this.receiver);
            }
        } + '@' + FsJiNjAN.aXYSYCVY(this);
    }

    public final boolean zDWsfFRp(Gyx10a gyx10a, Gyx10a gyx10a2) {
        vo5p9AUA.set(gyx10a, this);
        njNibPNp.set(gyx10a, gyx10a2);
        if (!AAnYcst.eszJ2B0a(njNibPNp, this, gyx10a2, gyx10a)) {
            return false;
        }
        gyx10a.rjljd6i(gyx10a2);
        return true;
    }

    public final Object zPJpxWz() {
        return njNibPNp.get(this);
    }
}
