package p257ib;

import androidx.concurrent.futures.AAnYcst;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class NUIvmoc {
    public static final /* synthetic */ AtomicReferenceFieldUpdater eszJ2B0a = AtomicReferenceFieldUpdater.newUpdater(NUIvmoc.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public NUIvmoc(boolean z10) {
        this._cur$volatile = new O5Z56VT6(8, z10);
    }

    public final void aXYSYCVY() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = eszJ2B0a;
        while (true) {
            O5Z56VT6 o5z56vt6 = (O5Z56VT6) atomicReferenceFieldUpdater.get(this);
            if (o5z56vt6.zDWsfFRp()) {
                return;
            } else {
                AAnYcst.eszJ2B0a(eszJ2B0a, this, o5z56vt6, o5z56vt6.q1ORKN());
            }
        }
    }

    public final int eLbhX59K() {
        return ((O5Z56VT6) eszJ2B0a.get(this)).dUI84();
    }

    public final boolean eszJ2B0a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = eszJ2B0a;
        while (true) {
            O5Z56VT6 o5z56vt6 = (O5Z56VT6) atomicReferenceFieldUpdater.get(this);
            int iEszJ2B0a = o5z56vt6.eszJ2B0a(obj);
            if (iEszJ2B0a == 0) {
                return true;
            }
            if (iEszJ2B0a == 1) {
                AAnYcst.eszJ2B0a(eszJ2B0a, this, o5z56vt6, o5z56vt6.q1ORKN());
            } else if (iEszJ2B0a == 2) {
                return false;
            }
        }
    }

    public final Object ivfTYNl() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = eszJ2B0a;
        while (true) {
            O5Z56VT6 o5z56vt6 = (O5Z56VT6) atomicReferenceFieldUpdater.get(this);
            Object objUTIfLNK0 = o5z56vt6.uTIfLNK0();
            if (objUTIfLNK0 != O5Z56VT6.oZ7qYn) {
                return objUTIfLNK0;
            }
            AAnYcst.eszJ2B0a(eszJ2B0a, this, o5z56vt6, o5z56vt6.q1ORKN());
        }
    }
}
