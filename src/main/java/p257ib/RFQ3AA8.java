package p257ib;

import androidx.concurrent.futures.AAnYcst;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class RFQ3AA8 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater njNibPNp = AtomicReferenceFieldUpdater.newUpdater(RFQ3AA8.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater vo5p9AUA = AtomicReferenceFieldUpdater.newUpdater(RFQ3AA8.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public RFQ3AA8(RFQ3AA8 rfq3aa8) {
        this._prev$volatile = rfq3aa8;
    }

    public final Object dUI84() {
        return njNibPNp.get(this);
    }

    public final void eLbhX59K() {
        vo5p9AUA.set(this, null);
    }

    public final RFQ3AA8 ivfTYNl() {
        RFQ3AA8 rfq3aa8Osx7Pl0E;
        RFQ3AA8 rfq3aa8Osx7Pl0E2 = osx7Pl0E();
        Intrinsics.checkNotNull(rfq3aa8Osx7Pl0E2);
        while (rfq3aa8Osx7Pl0E2.qLLw0g() && (rfq3aa8Osx7Pl0E = rfq3aa8Osx7Pl0E2.osx7Pl0E()) != null) {
            rfq3aa8Osx7Pl0E2 = rfq3aa8Osx7Pl0E;
        }
        return rfq3aa8Osx7Pl0E2;
    }

    public final RFQ3AA8 oZ7qYn() {
        return (RFQ3AA8) vo5p9AUA.get(this);
    }

    public final RFQ3AA8 osx7Pl0E() {
        Object objDUI84 = dUI84();
        if (objDUI84 == AAnYcst.eszJ2B0a) {
            return null;
        }
        return (RFQ3AA8) objDUI84;
    }

    public final boolean q1ORKN() {
        return osx7Pl0E() == null;
    }

    public abstract boolean qLLw0g();

    public final boolean uTIfLNK0() {
        return AAnYcst.eszJ2B0a(njNibPNp, this, null, AAnYcst.eszJ2B0a);
    }

    public final void uYRSwDm() {
        Object obj;
        if (q1ORKN()) {
            return;
        }
        while (true) {
            RFQ3AA8 rfq3aa8ZDWsfFRp = zDWsfFRp();
            RFQ3AA8 rfq3aa8IvfTYNl = ivfTYNl();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = vo5p9AUA;
            do {
                obj = atomicReferenceFieldUpdater.get(rfq3aa8IvfTYNl);
            } while (!AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, rfq3aa8IvfTYNl, obj, ((RFQ3AA8) obj) == null ? null : rfq3aa8ZDWsfFRp));
            if (rfq3aa8ZDWsfFRp != null) {
                njNibPNp.set(rfq3aa8ZDWsfFRp, rfq3aa8IvfTYNl);
            }
            if (!rfq3aa8IvfTYNl.qLLw0g() || rfq3aa8IvfTYNl.q1ORKN()) {
                if (rfq3aa8ZDWsfFRp == null || !rfq3aa8ZDWsfFRp.qLLw0g()) {
                    return;
                }
            }
        }
    }

    public final boolean yxejkub(RFQ3AA8 rfq3aa8) {
        return AAnYcst.eszJ2B0a(njNibPNp, this, null, rfq3aa8);
    }

    public final RFQ3AA8 zDWsfFRp() {
        RFQ3AA8 rfq3aa8OZ7qYn = oZ7qYn();
        while (rfq3aa8OZ7qYn != null && rfq3aa8OZ7qYn.qLLw0g()) {
            rfq3aa8OZ7qYn = (RFQ3AA8) vo5p9AUA.get(rfq3aa8OZ7qYn);
        }
        return rfq3aa8OZ7qYn;
    }
}
