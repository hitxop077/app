package p269io.ktor.util.pipeline;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import p499qa.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {
    public final List aXYSYCVY;
    public int eLbhX59K;
    public final AAnYcst eszJ2B0a;
    private volatile /* synthetic */ Object interceptors$delegate;
    public HicDZW ivfTYNl;
    public boolean zDWsfFRp;

    public LNd998w(HicDZW... phases) {
        Intrinsics.checkNotNullParameter(phases, "phases");
        this.eszJ2B0a = p499qa.LNd998w.eszJ2B0a(true);
        this.aXYSYCVY = CollectionsKt.mutableListOf(Arrays.copyOf(phases, phases.length));
        this.interceptors$delegate = null;
    }

    public final List aXYSYCVY() {
        int lastIndex;
        int i10 = this.eLbhX59K;
        if (i10 == 0) {
            uTIfLNK0(CollectionsKt.emptyList());
            return CollectionsKt.emptyList();
        }
        List list = this.aXYSYCVY;
        int i11 = 0;
        if (i10 == 1 && (lastIndex = CollectionsKt.getLastIndex(list)) >= 0) {
            int i12 = 0;
            while (true) {
                Object obj = list.get(i12);
                RFQ3AA8 rfq3aa8 = obj instanceof RFQ3AA8 ? (RFQ3AA8) obj : null;
                if (rfq3aa8 != null && !rfq3aa8.oZ7qYn()) {
                    List listRjljd6i = rfq3aa8.rjljd6i();
                    mTWLV(rfq3aa8);
                    return listRjljd6i;
                }
                if (i12 == lastIndex) {
                    break;
                }
                i12++;
            }
        }
        ArrayList arrayList = new ArrayList();
        int lastIndex2 = CollectionsKt.getLastIndex(list);
        if (lastIndex2 >= 0) {
            while (true) {
                Object obj2 = list.get(i11);
                RFQ3AA8 rfq3aa9 = obj2 instanceof RFQ3AA8 ? (RFQ3AA8) obj2 : null;
                if (rfq3aa9 != null) {
                    rfq3aa9.aXYSYCVY(arrayList);
                }
                if (i11 == lastIndex2) {
                    break;
                }
                i11++;
            }
        }
        uTIfLNK0(arrayList);
        return arrayList;
    }

    public abstract boolean dUI84();

    public final N1vNRFSd eLbhX59K(Object obj, Object obj2, CoroutineContext coroutineContext) {
        return XbU7b.eszJ2B0a(obj, rJCQt16(), obj2, coroutineContext, dUI84());
    }

    public final RFQ3AA8 ivfTYNl(HicDZW hicDZW) {
        List list = this.aXYSYCVY;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (obj == hicDZW) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(hicDZW, JQAVH.RFQ3AA8.eszJ2B0a);
                list.set(i10, rfq3aa8);
                return rfq3aa8;
            }
            if (obj instanceof RFQ3AA8) {
                RFQ3AA8 rfq3aa9 = (RFQ3AA8) obj;
                if (rfq3aa9.ivfTYNl() == hicDZW) {
                    return rfq3aa9;
                }
            }
        }
        return null;
    }

    public final boolean jAM6dcNA(HicDZW hicDZW, Function3 function3) {
        List listOZ7qYn = oZ7qYn();
        if (this.aXYSYCVY.isEmpty() || listOZ7qYn == null || this.zDWsfFRp || !TypeIntrinsics.isMutableList(listOZ7qYn)) {
            return false;
        }
        if (Intrinsics.areEqual(this.ivfTYNl, hicDZW)) {
            listOZ7qYn.add(function3);
            return true;
        }
        if (!Intrinsics.areEqual(hicDZW, CollectionsKt.last(this.aXYSYCVY)) && osx7Pl0E(hicDZW) != CollectionsKt.getLastIndex(this.aXYSYCVY)) {
            return false;
        }
        RFQ3AA8 rfq3aa8IvfTYNl = ivfTYNl(hicDZW);
        Intrinsics.checkNotNull(rfq3aa8IvfTYNl);
        rfq3aa8IvfTYNl.eszJ2B0a(function3);
        listOZ7qYn.add(function3);
        return true;
    }

    public final void mTWLV(RFQ3AA8 rfq3aa8) {
        yxejkub(rfq3aa8.rjljd6i());
        this.zDWsfFRp = false;
        this.ivfTYNl = rfq3aa8.ivfTYNl();
    }

    public final List oZ7qYn() {
        return (List) this.interceptors$delegate;
    }

    public final int osx7Pl0E(HicDZW hicDZW) {
        List list = this.aXYSYCVY;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (obj == hicDZW || ((obj instanceof RFQ3AA8) && ((RFQ3AA8) obj).ivfTYNl() == hicDZW)) {
                return i10;
            }
        }
        return -1;
    }

    public final void q1ORKN(HicDZW phase, Function3 block) {
        Intrinsics.checkNotNullParameter(phase, "phase");
        Intrinsics.checkNotNullParameter(block, "block");
        RFQ3AA8 rfq3aa8IvfTYNl = ivfTYNl(phase);
        if (rfq3aa8IvfTYNl == null) {
            throw new AAnYcst("Phase " + phase + " was not registered for this pipeline");
        }
        if (jAM6dcNA(phase, block)) {
            this.eLbhX59K++;
            return;
        }
        rfq3aa8IvfTYNl.eszJ2B0a(block);
        this.eLbhX59K++;
        uYRSwDm();
        eszJ2B0a();
    }

    public final void qLLw0g(HicDZW reference, HicDZW phase) throws AAnYcst {
        Intrinsics.checkNotNullParameter(reference, "reference");
        Intrinsics.checkNotNullParameter(phase, "phase");
        if (rjljd6i(phase)) {
            return;
        }
        int iOsx7Pl0E = osx7Pl0E(reference);
        if (iOsx7Pl0E != -1) {
            this.aXYSYCVY.add(iOsx7Pl0E, new RFQ3AA8(phase, new JQAVH.AAnYcst(reference)));
            return;
        }
        throw new AAnYcst("Phase " + reference + " was not registered for this pipeline");
    }

    public final List rJCQt16() {
        if (oZ7qYn() == null) {
            aXYSYCVY();
        }
        this.zDWsfFRp = true;
        List listOZ7qYn = oZ7qYn();
        Intrinsics.checkNotNull(listOZ7qYn);
        return listOZ7qYn;
    }

    public final boolean rjljd6i(HicDZW hicDZW) {
        List list = this.aXYSYCVY;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (obj == hicDZW) {
                return true;
            }
            if ((obj instanceof RFQ3AA8) && ((RFQ3AA8) obj).ivfTYNl() == hicDZW) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return super.toString();
    }

    public final void uTIfLNK0(List list) {
        yxejkub(list);
        this.zDWsfFRp = false;
        this.ivfTYNl = null;
    }

    public final void uYRSwDm() {
        yxejkub(null);
        this.zDWsfFRp = false;
        this.ivfTYNl = null;
    }

    public final void yxejkub(List list) {
        this.interceptors$delegate = list;
    }

    public final Object zDWsfFRp(Object obj, Object obj2, Continuation continuation) {
        return eLbhX59K(obj, obj2, continuation.getContext()).eszJ2B0a(obj2, continuation);
    }

    public final void zPJpxWz(HicDZW reference, HicDZW phase) throws AAnYcst {
        JQAVH jqavhOsx7Pl0E;
        HicDZW hicDZWEszJ2B0a;
        Intrinsics.checkNotNullParameter(reference, "reference");
        Intrinsics.checkNotNullParameter(phase, "phase");
        if (rjljd6i(phase)) {
            return;
        }
        int iOsx7Pl0E = osx7Pl0E(reference);
        if (iOsx7Pl0E == -1) {
            throw new AAnYcst("Phase " + reference + " was not registered for this pipeline");
        }
        int i10 = iOsx7Pl0E + 1;
        int lastIndex = CollectionsKt.getLastIndex(this.aXYSYCVY);
        if (i10 <= lastIndex) {
            while (true) {
                Object obj = this.aXYSYCVY.get(i10);
                RFQ3AA8 rfq3aa8 = obj instanceof RFQ3AA8 ? (RFQ3AA8) obj : null;
                if (rfq3aa8 != null && (jqavhOsx7Pl0E = rfq3aa8.osx7Pl0E()) != null) {
                    JQAVH.MY3jR mY3jR = jqavhOsx7Pl0E instanceof JQAVH.MY3jR ? (JQAVH.MY3jR) jqavhOsx7Pl0E : null;
                    if (mY3jR != null && (hicDZWEszJ2B0a = mY3jR.eszJ2B0a()) != null && Intrinsics.areEqual(hicDZWEszJ2B0a, reference)) {
                        iOsx7Pl0E = i10;
                    }
                    if (i10 == lastIndex) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    break;
                }
            }
        }
        this.aXYSYCVY.add(iOsx7Pl0E + 1, new RFQ3AA8(phase, new JQAVH.MY3jR(reference)));
    }

    public void eszJ2B0a() {
    }
}
