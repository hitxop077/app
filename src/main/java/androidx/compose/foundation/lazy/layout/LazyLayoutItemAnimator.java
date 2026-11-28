package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.graphics.Uax1Qkb;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LazyLayoutItemAnimator {
    public H8UuVVi aXYSYCVY;
    public int eLbhX59K;
    public androidx.compose.ui.node.NUIvmoc zPJpxWz;
    public final androidx.collection.I1KGSb0S eszJ2B0a = androidx.collection.Kuh1mAB7.zDWsfFRp();
    public final androidx.collection.UjGBKKw zDWsfFRp = androidx.collection.ZTkvew3.eszJ2B0a();
    public final List ivfTYNl = new ArrayList();
    public final List osx7Pl0E = new ArrayList();
    public final List dUI84 = new ArrayList();
    public final List oZ7qYn = new ArrayList();
    public final List rjljd6i = new ArrayList();
    public final androidx.compose.ui.JQAVH qLLw0g = new DisplayingDisappearingItemsElement(this);

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst {
        public fxz8mb.AAnYcst aXYSYCVY;
        public int dUI84;
        public int eLbhX59K;
        public VI3TfJlk[] eszJ2B0a = NUIvmoc.eszJ2B0a;
        public int ivfTYNl = 1;
        public int osx7Pl0E;
        public int zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ LazyLayoutItemAnimator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LazyLayoutItemAnimator lazyLayoutItemAnimator) {
                super(0);
                this.this$0 = lazyLayoutItemAnimator;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m93invoke() {
                androidx.compose.ui.node.NUIvmoc nUIvmoc = this.this$0.zPJpxWz;
                if (nUIvmoc != null) {
                    androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(nUIvmoc);
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m93invoke();
                return Unit.INSTANCE;
            }
        }

        public AAnYcst() {
        }

        public static /* synthetic */ void q1ORKN(AAnYcst aAnYcst, PGzD6265 pGzD6265, kotlinx.coroutines.QLaNltKD qLaNltKD, Uax1Qkb uax1Qkb, int i10, int i11, int i12, int i13, Object obj) {
            if ((i13 & 32) != 0) {
                i12 = LazyLayoutItemAnimator.this.osx7Pl0E(pGzD6265);
            }
            aAnYcst.qLLw0g(pGzD6265, qLaNltKD, uax1Qkb, i10, i11, i12);
        }

        public final fxz8mb.AAnYcst aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final int dUI84() {
            return this.ivfTYNl;
        }

        public final int eLbhX59K() {
            return this.eLbhX59K;
        }

        public final VI3TfJlk[] eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public final int ivfTYNl() {
            return this.dUI84;
        }

        public final boolean oZ7qYn() {
            for (VI3TfJlk vI3TfJlk : this.eszJ2B0a) {
                if (vI3TfJlk != null && vI3TfJlk.c1pvtY()) {
                    return true;
                }
            }
            return false;
        }

        public final int osx7Pl0E() {
            return this.osx7Pl0E;
        }

        public final void qLLw0g(PGzD6265 pGzD6265, kotlinx.coroutines.QLaNltKD qLaNltKD, Uax1Qkb uax1Qkb, int i10, int i11, int i12) {
            if (!oZ7qYn()) {
                this.osx7Pl0E = i10;
                this.dUI84 = i11;
            }
            int length = this.eszJ2B0a.length;
            for (int iELbhX59K = pGzD6265.eLbhX59K(); iELbhX59K < length; iELbhX59K++) {
                VI3TfJlk vI3TfJlk = this.eszJ2B0a[iELbhX59K];
                if (vI3TfJlk != null) {
                    vI3TfJlk.eImdmIyv();
                }
            }
            if (this.eszJ2B0a.length != pGzD6265.eLbhX59K()) {
                Object[] objArrCopyOf = Arrays.copyOf(this.eszJ2B0a, pGzD6265.eLbhX59K());
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                this.eszJ2B0a = (VI3TfJlk[]) objArrCopyOf;
            }
            this.aXYSYCVY = fxz8mb.AAnYcst.eszJ2B0a(pGzD6265.zDWsfFRp());
            this.eLbhX59K = i12;
            this.zDWsfFRp = pGzD6265.uYRSwDm();
            this.ivfTYNl = pGzD6265.rjljd6i();
            int iELbhX59K2 = pGzD6265.eLbhX59K();
            LazyLayoutItemAnimator lazyLayoutItemAnimator = LazyLayoutItemAnimator.this;
            for (int i13 = 0; i13 < iELbhX59K2; i13++) {
                HicDZW hicDZWELbhX59K = NUIvmoc.eLbhX59K(pGzD6265.q1ORKN(i13));
                if (hicDZWELbhX59K == null) {
                    VI3TfJlk vI3TfJlk2 = this.eszJ2B0a[i13];
                    if (vI3TfJlk2 != null) {
                        vI3TfJlk2.eImdmIyv();
                    }
                    this.eszJ2B0a[i13] = null;
                } else {
                    VI3TfJlk vI3TfJlk3 = this.eszJ2B0a[i13];
                    if (vI3TfJlk3 == null) {
                        vI3TfJlk3 = new VI3TfJlk(qLaNltKD, uax1Qkb, new MY3jR(lazyLayoutItemAnimator));
                        this.eszJ2B0a[i13] = vI3TfJlk3;
                    }
                    vI3TfJlk3.wtGiK9b(hicDZWELbhX59K.mbqfW());
                    vI3TfJlk3.ceTXybVl(hicDZWELbhX59K.ygu2r());
                    vI3TfJlk3.jdF33N(hicDZWELbhX59K.aJzbOa5L());
                }
            }
        }

        public final void rjljd6i(int i10) {
            this.zDWsfFRp = i10;
        }

        public final int zDWsfFRp() {
            return this.zDWsfFRp;
        }

        public final void zPJpxWz(int i10) {
            this.ivfTYNl = i10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;", "Landroidx/compose/ui/node/Kuh1mAB7;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$MY3jR;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "animator", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;)V", "q1ORKN", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$MY3jR;", "node", "", "uTIfLNK0", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$MY3jR;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "zDWsfFRp", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class DisplayingDisappearingItemsElement extends androidx.compose.ui.node.Kuh1mAB7 {

        /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata and from toString */
        public final LazyLayoutItemAnimator animator;

        public DisplayingDisappearingItemsElement(LazyLayoutItemAnimator lazyLayoutItemAnimator) {
            this.animator = lazyLayoutItemAnimator;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DisplayingDisappearingItemsElement) && Intrinsics.areEqual(this.animator, ((DisplayingDisappearingItemsElement) other).animator);
        }

        public int hashCode() {
            return this.animator.hashCode();
        }

        @Override // androidx.compose.ui.node.Kuh1mAB7
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public MY3jR getNode() {
            return new MY3jR(this.animator);
        }

        public String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.animator + ')';
        }

        @Override // androidx.compose.ui.node.Kuh1mAB7
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public void qLLw0g(MY3jR node) {
            node.mbqfW(this.animator);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Comparator {
        public final /* synthetic */ H8UuVVi njNibPNp;

        public LNd998w(H8UuVVi h8UuVVi) {
            this.njNibPNp = h8UuVVi;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(this.njNibPNp.getIndex(((PGzD6265) obj).getKey())), Integer.valueOf(this.njNibPNp.getIndex(((PGzD6265) obj2).getKey())));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.NUIvmoc {
        public LazyLayoutItemAnimator xnFvJEz;

        public MY3jR(LazyLayoutItemAnimator lazyLayoutItemAnimator) {
            this.xnFvJEz = lazyLayoutItemAnimator;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.xnFvJEz, ((MY3jR) obj).xnFvJEz);
        }

        public int hashCode() {
            return this.xnFvJEz.hashCode();
        }

        @Override // androidx.compose.ui.node.NUIvmoc
        public void jAM6dcNA(androidx.compose.ui.graphics.drawscope.RFQ3AA8 rfq3aa8) {
            List list = this.xnFvJEz.rjljd6i;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                VI3TfJlk vI3TfJlk = (VI3TfJlk) list.get(i10);
                androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8MTWLV = vI3TfJlk.mTWLV();
                if (rfq3aa8MTWLV != null) {
                    float fZPJpxWz = fxz8mb.SFMiYa.zPJpxWz(vI3TfJlk.yxejkub());
                    float fQLLw0g = fxz8mb.SFMiYa.qLLw0g(vI3TfJlk.yxejkub());
                    float fZPJpxWz2 = fZPJpxWz - fxz8mb.SFMiYa.zPJpxWz(rfq3aa8MTWLV.sMxPLer());
                    float fQLLw0g2 = fQLLw0g - fxz8mb.SFMiYa.qLLw0g(rfq3aa8MTWLV.sMxPLer());
                    rfq3aa8.oG3PNj().dUI84().eLbhX59K(fZPJpxWz2, fQLLw0g2);
                    try {
                        androidx.compose.ui.graphics.layer.N1vNRFSd.eszJ2B0a(rfq3aa8, rfq3aa8MTWLV);
                        rfq3aa8.oG3PNj().dUI84().eLbhX59K(-fZPJpxWz2, -fQLLw0g2);
                    } catch (Throwable th2) {
                        rfq3aa8.oG3PNj().dUI84().eLbhX59K(-fZPJpxWz2, -fQLLw0g2);
                        throw th2;
                    }
                }
            }
            rfq3aa8.rD35B();
        }

        @Override // androidx.compose.ui.JQAVH.RFQ3AA8
        public void lJEvO() {
            this.xnFvJEz.yxejkub();
        }

        @Override // androidx.compose.ui.JQAVH.RFQ3AA8
        public void m8rcW6() {
            this.xnFvJEz.zPJpxWz = this;
        }

        public final void mbqfW(LazyLayoutItemAnimator lazyLayoutItemAnimator) {
            if (Intrinsics.areEqual(this.xnFvJEz, lazyLayoutItemAnimator) || !wtGiK9b().aaT6EaG()) {
                return;
            }
            this.xnFvJEz.yxejkub();
            lazyLayoutItemAnimator.zPJpxWz = this;
            this.xnFvJEz = lazyLayoutItemAnimator;
        }

        public String toString() {
            return "DisplayingDisappearingItemsNode(animator=" + this.xnFvJEz + ')';
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Comparator {
        public final /* synthetic */ H8UuVVi njNibPNp;

        public N1vNRFSd(H8UuVVi h8UuVVi) {
            this.njNibPNp = h8UuVVi;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(this.njNibPNp.getIndex(((PGzD6265) obj2).getKey())), Integer.valueOf(this.njNibPNp.getIndex(((PGzD6265) obj).getKey())));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Comparator {
        public final /* synthetic */ H8UuVVi njNibPNp;

        public RFQ3AA8(H8UuVVi h8UuVVi) {
            this.njNibPNp = h8UuVVi;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(this.njNibPNp.getIndex(((PGzD6265) obj).getKey())), Integer.valueOf(this.njNibPNp.getIndex(((PGzD6265) obj2).getKey())));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Comparator {
        public final /* synthetic */ H8UuVVi njNibPNp;

        public XbU7b(H8UuVVi h8UuVVi) {
            this.njNibPNp = h8UuVVi;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(Integer.valueOf(this.njNibPNp.getIndex(((PGzD6265) obj2).getKey())), Integer.valueOf(this.njNibPNp.getIndex(((PGzD6265) obj).getKey())));
        }
    }

    public static /* synthetic */ void q1ORKN(LazyLayoutItemAnimator lazyLayoutItemAnimator, PGzD6265 pGzD6265, int i10, AAnYcst aAnYcst, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            Object objELbhX59K = lazyLayoutItemAnimator.eszJ2B0a.eLbhX59K(pGzD6265.getKey());
            Intrinsics.checkNotNull(objELbhX59K);
            aAnYcst = (AAnYcst) objELbhX59K;
        }
        lazyLayoutItemAnimator.qLLw0g(pGzD6265, i10, aAnYcst);
    }

    public static /* synthetic */ void rJCQt16(LazyLayoutItemAnimator lazyLayoutItemAnimator, PGzD6265 pGzD6265, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        lazyLayoutItemAnimator.mTWLV(pGzD6265, z10);
    }

    public final boolean dUI84(PGzD6265 pGzD6265) {
        int iELbhX59K = pGzD6265.eLbhX59K();
        for (int i10 = 0; i10 < iELbhX59K; i10++) {
            if (NUIvmoc.eLbhX59K(pGzD6265.q1ORKN(i10)) != null) {
                return true;
            }
        }
        return false;
    }

    public final VI3TfJlk ivfTYNl(Object obj, int i10) {
        VI3TfJlk[] vI3TfJlkArrEszJ2B0a;
        AAnYcst aAnYcst = (AAnYcst) this.eszJ2B0a.eLbhX59K(obj);
        if (aAnYcst == null || (vI3TfJlkArrEszJ2B0a = aAnYcst.eszJ2B0a()) == null) {
            return null;
        }
        return vI3TfJlkArrEszJ2B0a[i10];
    }

    public final int jAM6dcNA(int[] iArr, PGzD6265 pGzD6265) {
        int iUYRSwDm = pGzD6265.uYRSwDm();
        int iRjljd6i = pGzD6265.rjljd6i() + iUYRSwDm;
        int iMax = 0;
        while (iUYRSwDm < iRjljd6i) {
            int iQLLw0g = iArr[iUYRSwDm] + pGzD6265.qLLw0g();
            iArr[iUYRSwDm] = iQLLw0g;
            iMax = Math.max(iMax, iQLLw0g);
            iUYRSwDm++;
        }
        return iMax;
    }

    public final void mTWLV(PGzD6265 pGzD6265, boolean z10) {
        Object objELbhX59K = this.eszJ2B0a.eLbhX59K(pGzD6265.getKey());
        Intrinsics.checkNotNull(objELbhX59K);
        VI3TfJlk[] vI3TfJlkArrEszJ2B0a = ((AAnYcst) objELbhX59K).eszJ2B0a();
        int length = vI3TfJlkArrEszJ2B0a.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            VI3TfJlk vI3TfJlk = vI3TfJlkArrEszJ2B0a[i10];
            int i12 = i11 + 1;
            if (vI3TfJlk != null) {
                long jUTIfLNK0 = pGzD6265.uTIfLNK0(i11);
                long jRtsRj = vI3TfJlk.rtsRj();
                if (!fxz8mb.SFMiYa.rjljd6i(jRtsRj, VI3TfJlk.rtsRj.eszJ2B0a()) && !fxz8mb.SFMiYa.rjljd6i(jRtsRj, jUTIfLNK0)) {
                    vI3TfJlk.uTIfLNK0(fxz8mb.SFMiYa.uTIfLNK0(jUTIfLNK0, jRtsRj), z10);
                }
                vI3TfJlk.d3penA(jUTIfLNK0);
            }
            i10++;
            i11 = i12;
        }
    }

    public final int oZ7qYn(PGzD6265 pGzD6265) {
        long jUTIfLNK0 = pGzD6265.uTIfLNK0(0);
        return pGzD6265.osx7Pl0E() ? fxz8mb.SFMiYa.qLLw0g(jUTIfLNK0) : fxz8mb.SFMiYa.zPJpxWz(jUTIfLNK0);
    }

    public final int osx7Pl0E(PGzD6265 pGzD6265) {
        long jUTIfLNK0 = pGzD6265.uTIfLNK0(0);
        return !pGzD6265.osx7Pl0E() ? fxz8mb.SFMiYa.qLLw0g(jUTIfLNK0) : fxz8mb.SFMiYa.zPJpxWz(jUTIfLNK0);
    }

    public final void qLLw0g(PGzD6265 pGzD6265, int i10, AAnYcst aAnYcst) {
        int i11 = 0;
        long jUTIfLNK0 = pGzD6265.uTIfLNK0(0);
        long jDUI84 = pGzD6265.osx7Pl0E() ? fxz8mb.SFMiYa.dUI84(jUTIfLNK0, 0, i10, 1, null) : fxz8mb.SFMiYa.dUI84(jUTIfLNK0, i10, 0, 2, null);
        VI3TfJlk[] vI3TfJlkArrEszJ2B0a = aAnYcst.eszJ2B0a();
        int length = vI3TfJlkArrEszJ2B0a.length;
        int i12 = 0;
        while (i11 < length) {
            VI3TfJlk vI3TfJlk = vI3TfJlkArrEszJ2B0a[i11];
            int i13 = i12 + 1;
            if (vI3TfJlk != null) {
                vI3TfJlk.d3penA(fxz8mb.SFMiYa.uYRSwDm(jDUI84, fxz8mb.SFMiYa.uTIfLNK0(pGzD6265.uTIfLNK0(i12), jUTIfLNK0)));
            }
            i11++;
            i12 = i13;
        }
    }

    public final long rjljd6i() {
        long jEszJ2B0a = fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a();
        List list = this.rjljd6i;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            VI3TfJlk vI3TfJlk = (VI3TfJlk) list.get(i10);
            androidx.compose.ui.graphics.layer.RFQ3AA8 rfq3aa8MTWLV = vI3TfJlk.mTWLV();
            if (rfq3aa8MTWLV != null) {
                jEszJ2B0a = fxz8mb.O5Z56VT6.eszJ2B0a(Math.max(fxz8mb.NUIvmoc.dUI84(jEszJ2B0a), fxz8mb.SFMiYa.zPJpxWz(vI3TfJlk.rtsRj()) + fxz8mb.NUIvmoc.dUI84(rfq3aa8MTWLV.bsO5Vo())), Math.max(fxz8mb.NUIvmoc.osx7Pl0E(jEszJ2B0a), fxz8mb.SFMiYa.qLLw0g(vI3TfJlk.rtsRj()) + fxz8mb.NUIvmoc.osx7Pl0E(rfq3aa8MTWLV.bsO5Vo())));
            }
        }
        return jEszJ2B0a;
    }

    public final void uTIfLNK0(int i10, int i11, int i12, List list, H8UuVVi h8UuVVi, AliKj1I aliKj1I, boolean z10, boolean z11, int i13, boolean z12, int i14, int i15, kotlinx.coroutines.QLaNltKD qLaNltKD, Uax1Qkb uax1Qkb) {
        H8UuVVi h8UuVVi2;
        boolean z13;
        int i16;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        int i17;
        VI3TfJlk[] vI3TfJlkArr;
        int i18;
        int i19;
        int i20;
        H8UuVVi h8UuVVi3;
        int index;
        int i21;
        long[] jArr3;
        int i22 = i13;
        H8UuVVi h8UuVVi4 = this.aXYSYCVY;
        this.aXYSYCVY = h8UuVVi;
        int size = list.size();
        int i23 = 0;
        while (true) {
            if (i23 >= size) {
                if (!this.eszJ2B0a.osx7Pl0E()) {
                    break;
                }
                yxejkub();
                return;
            } else if (dUI84((PGzD6265) list.get(i23))) {
                break;
            } else {
                i23++;
            }
        }
        int i24 = this.eLbhX59K;
        PGzD6265 pGzD6265 = (PGzD6265) CollectionsKt.firstOrNull(list);
        this.eLbhX59K = pGzD6265 != null ? pGzD6265.getIndex() : 0;
        long jEszJ2B0a = z10 ? fxz8mb.U080F.eszJ2B0a(0, i10) : fxz8mb.U080F.eszJ2B0a(i10, 0);
        boolean z14 = z11 || !z12;
        androidx.collection.I1KGSb0S i1KGSb0S = this.eszJ2B0a;
        Object[] objArr3 = i1KGSb0S.aXYSYCVY;
        long[] jArr4 = i1KGSb0S.eszJ2B0a;
        int length = jArr4.length - 2;
        if (length >= 0) {
            int i25 = 0;
            z13 = z14;
            while (true) {
                long j10 = jArr4[i25];
                h8UuVVi2 = h8UuVVi4;
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i26 = 8 - ((~(i25 - length)) >>> 31);
                    int i27 = 0;
                    while (i27 < i26) {
                        if ((j10 & 255) < 128) {
                            this.zDWsfFRp.oZ7qYn(objArr3[(i25 << 3) + i27]);
                        }
                        j10 >>= 8;
                        i27++;
                        jArr4 = jArr4;
                    }
                    jArr3 = jArr4;
                    if (i26 != 8) {
                        break;
                    }
                } else {
                    jArr3 = jArr4;
                }
                if (i25 == length) {
                    break;
                }
                i25++;
                h8UuVVi4 = h8UuVVi2;
                jArr4 = jArr3;
            }
        } else {
            h8UuVVi2 = h8UuVVi4;
            z13 = z14;
        }
        int size2 = list.size();
        int i28 = 0;
        while (i28 < size2) {
            PGzD6265 pGzD6266 = (PGzD6265) list.get(i28);
            this.zDWsfFRp.c1pvtY(pGzD6266.getKey());
            if (dUI84(pGzD6266)) {
                AAnYcst aAnYcst = (AAnYcst) this.eszJ2B0a.eLbhX59K(pGzD6266.getKey());
                if (h8UuVVi2 != null) {
                    h8UuVVi3 = h8UuVVi2;
                    index = h8UuVVi3.getIndex(pGzD6266.getKey());
                } else {
                    h8UuVVi3 = h8UuVVi2;
                    index = -1;
                }
                boolean z15 = index == -1 && h8UuVVi3 != null;
                if (aAnYcst == null) {
                    AAnYcst aAnYcst2 = new AAnYcst();
                    AAnYcst.q1ORKN(aAnYcst2, pGzD6266, qLaNltKD, uax1Qkb, i14, i15, 0, 32, null);
                    i18 = size2;
                    this.eszJ2B0a.rtsRj(pGzD6266.getKey(), aAnYcst2);
                    if (pGzD6266.getIndex() == index || index == -1) {
                        long jUTIfLNK0 = pGzD6266.uTIfLNK0(0);
                        qLLw0g(pGzD6266, pGzD6266.osx7Pl0E() ? fxz8mb.SFMiYa.qLLw0g(jUTIfLNK0) : fxz8mb.SFMiYa.zPJpxWz(jUTIfLNK0), aAnYcst2);
                        if (z15) {
                            VI3TfJlk[] vI3TfJlkArrEszJ2B0a = aAnYcst2.eszJ2B0a();
                            for (VI3TfJlk vI3TfJlk : vI3TfJlkArrEszJ2B0a) {
                                if (vI3TfJlk != null) {
                                    vI3TfJlk.qLLw0g();
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                        }
                    } else if (index < i24) {
                        this.ivfTYNl.add(pGzD6266);
                    } else {
                        this.osx7Pl0E.add(pGzD6266);
                    }
                } else {
                    i18 = size2;
                    if (z13) {
                        AAnYcst.q1ORKN(aAnYcst, pGzD6266, qLaNltKD, uax1Qkb, i14, i15, 0, 32, null);
                        VI3TfJlk[] vI3TfJlkArrEszJ2B0a2 = aAnYcst.eszJ2B0a();
                        int length2 = vI3TfJlkArrEszJ2B0a2.length;
                        int i29 = 0;
                        while (i29 < length2) {
                            VI3TfJlk vI3TfJlk2 = vI3TfJlkArrEszJ2B0a2[i29];
                            VI3TfJlk[] vI3TfJlkArr2 = vI3TfJlkArrEszJ2B0a2;
                            int i30 = i24;
                            if (vI3TfJlk2 != null) {
                                i21 = i28;
                                if (!fxz8mb.SFMiYa.rjljd6i(vI3TfJlk2.rtsRj(), VI3TfJlk.rtsRj.eszJ2B0a())) {
                                    vI3TfJlk2.d3penA(fxz8mb.SFMiYa.uYRSwDm(vI3TfJlk2.rtsRj(), jEszJ2B0a));
                                }
                            } else {
                                i21 = i28;
                            }
                            i29++;
                            vI3TfJlkArrEszJ2B0a2 = vI3TfJlkArr2;
                            i24 = i30;
                            i28 = i21;
                        }
                        i19 = i24;
                        i20 = i28;
                        if (z15) {
                            for (VI3TfJlk vI3TfJlk3 : aAnYcst.eszJ2B0a()) {
                                if (vI3TfJlk3 != null) {
                                    if (vI3TfJlk3.bsO5Vo()) {
                                        this.rjljd6i.remove(vI3TfJlk3);
                                        androidx.compose.ui.node.NUIvmoc nUIvmoc = this.zPJpxWz;
                                        if (nUIvmoc != null) {
                                            androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(nUIvmoc);
                                            Unit unit2 = Unit.INSTANCE;
                                        }
                                    }
                                    vI3TfJlk3.qLLw0g();
                                }
                            }
                        }
                        rJCQt16(this, pGzD6266, false, 2, null);
                    }
                }
                i19 = i24;
                i20 = i28;
            } else {
                i18 = size2;
                i19 = i24;
                i20 = i28;
                h8UuVVi3 = h8UuVVi2;
                uYRSwDm(pGzD6266.getKey());
            }
            i28 = i20 + 1;
            h8UuVVi2 = h8UuVVi3;
            i24 = i19;
            size2 = i18;
        }
        H8UuVVi h8UuVVi5 = h8UuVVi2;
        int i31 = 0;
        int i32 = 2;
        int[] iArr = new int[i22];
        int i33 = 0;
        while (i33 < i22) {
            iArr[i33] = i31;
            i33++;
            i31 = 0;
        }
        if (!z13 || h8UuVVi5 == null) {
            i16 = 2;
        } else {
            if (this.ivfTYNl.isEmpty()) {
                i16 = 2;
            } else {
                List list2 = this.ivfTYNl;
                if (list2.size() > 1) {
                    CollectionsKt.sortWith(list2, new N1vNRFSd(h8UuVVi5));
                }
                List list3 = this.ivfTYNl;
                int size3 = list3.size();
                int i34 = 0;
                while (i34 < size3) {
                    PGzD6265 pGzD6267 = (PGzD6265) list3.get(i34);
                    int i35 = i32;
                    q1ORKN(this, pGzD6267, i14 - jAM6dcNA(iArr, pGzD6267), null, 4, null);
                    rJCQt16(this, pGzD6267, false, i35, null);
                    i34++;
                    i32 = i35;
                }
                i16 = i32;
                ArraysKt.fill$default(iArr, 0, 0, 0, 6, (Object) null);
            }
            if (!this.osx7Pl0E.isEmpty()) {
                List list4 = this.osx7Pl0E;
                if (list4.size() > 1) {
                    CollectionsKt.sortWith(list4, new RFQ3AA8(h8UuVVi5));
                }
                List list5 = this.osx7Pl0E;
                int size4 = list5.size();
                for (int i36 = 0; i36 < size4; i36++) {
                    PGzD6265 pGzD6268 = (PGzD6265) list5.get(i36);
                    q1ORKN(this, pGzD6268, (i15 + jAM6dcNA(iArr, pGzD6268)) - pGzD6268.qLLw0g(), null, 4, null);
                    rJCQt16(this, pGzD6268, false, i16, null);
                }
                ArraysKt.fill$default(iArr, 0, 0, 0, 6, (Object) null);
            }
        }
        androidx.collection.UjGBKKw ujGBKKw = this.zDWsfFRp;
        Object[] objArr4 = ujGBKKw.aXYSYCVY;
        long[] jArr5 = ujGBKKw.eszJ2B0a;
        int length3 = jArr5.length - i16;
        if (length3 >= 0) {
            int i37 = 0;
            while (true) {
                long j11 = jArr5[i37];
                if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i38 = 8 - ((~(i37 - length3)) >>> 31);
                    long j12 = j11;
                    int i39 = 0;
                    while (i39 < i38) {
                        if ((j12 & 255) < 128) {
                            Object obj = objArr4[(i37 << 3) + i39];
                            jArr2 = jArr5;
                            Object objELbhX59K = this.eszJ2B0a.eLbhX59K(obj);
                            Intrinsics.checkNotNull(objELbhX59K);
                            AAnYcst aAnYcst3 = (AAnYcst) objELbhX59K;
                            objArr2 = objArr4;
                            int index2 = h8UuVVi.getIndex(obj);
                            i17 = i39;
                            aAnYcst3.zPJpxWz(Math.min(i22, aAnYcst3.dUI84()));
                            aAnYcst3.rjljd6i(Math.min(i22 - aAnYcst3.dUI84(), aAnYcst3.zDWsfFRp()));
                            if (index2 == -1) {
                                VI3TfJlk[] vI3TfJlkArrEszJ2B0a3 = aAnYcst3.eszJ2B0a();
                                int length4 = vI3TfJlkArrEszJ2B0a3.length;
                                int i40 = 0;
                                int i41 = 0;
                                boolean z16 = false;
                                while (i40 < length4) {
                                    AAnYcst aAnYcst4 = aAnYcst3;
                                    VI3TfJlk vI3TfJlk4 = vI3TfJlkArrEszJ2B0a3[i40];
                                    int i42 = i41 + 1;
                                    if (vI3TfJlk4 != null) {
                                        if (vI3TfJlk4.bsO5Vo()) {
                                            vI3TfJlkArr = vI3TfJlkArrEszJ2B0a3;
                                        } else {
                                            if (vI3TfJlk4.n84TFkA9()) {
                                                vI3TfJlk4.eImdmIyv();
                                                aAnYcst4.eszJ2B0a()[i41] = null;
                                                vI3TfJlkArr = vI3TfJlkArrEszJ2B0a3;
                                                this.rjljd6i.remove(vI3TfJlk4);
                                                androidx.compose.ui.node.NUIvmoc nUIvmoc2 = this.zPJpxWz;
                                                if (nUIvmoc2 != null) {
                                                    androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(nUIvmoc2);
                                                    Unit unit3 = Unit.INSTANCE;
                                                }
                                            } else {
                                                vI3TfJlkArr = vI3TfJlkArrEszJ2B0a3;
                                                if (vI3TfJlk4.mTWLV() != null) {
                                                    vI3TfJlk4.q1ORKN();
                                                }
                                                if (vI3TfJlk4.bsO5Vo()) {
                                                    this.rjljd6i.add(vI3TfJlk4);
                                                    androidx.compose.ui.node.NUIvmoc nUIvmoc3 = this.zPJpxWz;
                                                    if (nUIvmoc3 != null) {
                                                        androidx.compose.ui.node.O5Z56VT6.eszJ2B0a(nUIvmoc3);
                                                        Unit unit4 = Unit.INSTANCE;
                                                    }
                                                } else {
                                                    vI3TfJlk4.eImdmIyv();
                                                    aAnYcst4.eszJ2B0a()[i41] = null;
                                                }
                                            }
                                            i40++;
                                            vI3TfJlkArrEszJ2B0a3 = vI3TfJlkArr;
                                            i41 = i42;
                                            aAnYcst3 = aAnYcst4;
                                        }
                                        z16 = true;
                                        i40++;
                                        vI3TfJlkArrEszJ2B0a3 = vI3TfJlkArr;
                                        i41 = i42;
                                        aAnYcst3 = aAnYcst4;
                                    } else {
                                        vI3TfJlkArr = vI3TfJlkArrEszJ2B0a3;
                                    }
                                    i40++;
                                    vI3TfJlkArrEszJ2B0a3 = vI3TfJlkArr;
                                    i41 = i42;
                                    aAnYcst3 = aAnYcst4;
                                }
                                if (!z16) {
                                    uYRSwDm(obj);
                                }
                            } else {
                                fxz8mb.AAnYcst aAnYcstAXYSYCVY = aAnYcst3.aXYSYCVY();
                                Intrinsics.checkNotNull(aAnYcstAXYSYCVY);
                                PGzD6265 pGzD6265EszJ2B0a = aliKj1I.eszJ2B0a(index2, aAnYcst3.zDWsfFRp(), aAnYcst3.dUI84(), aAnYcstAXYSYCVY.jAM6dcNA());
                                pGzD6265EszJ2B0a.ivfTYNl(true);
                                VI3TfJlk[] vI3TfJlkArrEszJ2B0a4 = aAnYcst3.eszJ2B0a();
                                int length5 = vI3TfJlkArrEszJ2B0a4.length;
                                int i43 = 0;
                                while (true) {
                                    if (i43 < length5) {
                                        VI3TfJlk vI3TfJlk5 = vI3TfJlkArrEszJ2B0a4[i43];
                                        int i44 = i43;
                                        if (vI3TfJlk5 != null && vI3TfJlk5.sMxPLer()) {
                                        }
                                        i43 = i44 + 1;
                                        length5 = length5;
                                    } else if (h8UuVVi5 != null && index2 == h8UuVVi5.getIndex(obj)) {
                                        uYRSwDm(obj);
                                    }
                                    aAnYcst3.qLLw0g(pGzD6265EszJ2B0a, qLaNltKD, uax1Qkb, i14, i15, aAnYcst3.eLbhX59K());
                                    if (index2 < this.eLbhX59K) {
                                        this.dUI84.add(pGzD6265EszJ2B0a);
                                    } else {
                                        this.oZ7qYn.add(pGzD6265EszJ2B0a);
                                    }
                                }
                            }
                        } else {
                            jArr2 = jArr5;
                            objArr2 = objArr4;
                            i17 = i39;
                        }
                        j12 >>= 8;
                        i39 = i17 + 1;
                        i22 = i13;
                        jArr5 = jArr2;
                        objArr4 = objArr2;
                    }
                    jArr = jArr5;
                    objArr = objArr4;
                    if (i38 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr5;
                    objArr = objArr4;
                }
                if (i37 == length3) {
                    break;
                }
                i37++;
                i22 = i13;
                jArr5 = jArr;
                objArr4 = objArr;
            }
        }
        if (!this.dUI84.isEmpty()) {
            List list6 = this.dUI84;
            if (list6.size() > 1) {
                CollectionsKt.sortWith(list6, new XbU7b(h8UuVVi));
            }
            List list7 = this.dUI84;
            int size5 = list7.size();
            for (int i45 = 0; i45 < size5; i45++) {
                PGzD6265 pGzD6269 = (PGzD6265) list7.get(i45);
                Object objELbhX59K2 = this.eszJ2B0a.eLbhX59K(pGzD6269.getKey());
                Intrinsics.checkNotNull(objELbhX59K2);
                AAnYcst aAnYcst5 = (AAnYcst) objELbhX59K2;
                pGzD6269.dUI84((z11 ? oZ7qYn((PGzD6265) CollectionsKt.first(list)) : aAnYcst5.osx7Pl0E()) - jAM6dcNA(iArr, pGzD6269), aAnYcst5.eLbhX59K(), i11, i12);
                if (z13) {
                    mTWLV(pGzD6269, true);
                }
            }
            ArraysKt.fill$default(iArr, 0, 0, 0, 6, (Object) null);
        }
        if (!this.oZ7qYn.isEmpty()) {
            List list8 = this.oZ7qYn;
            if (list8.size() > 1) {
                CollectionsKt.sortWith(list8, new LNd998w(h8UuVVi));
            }
            List list9 = this.oZ7qYn;
            int size6 = list9.size();
            for (int i46 = 0; i46 < size6; i46++) {
                PGzD6265 pGzD62610 = (PGzD6265) list9.get(i46);
                Object objELbhX59K3 = this.eszJ2B0a.eLbhX59K(pGzD62610.getKey());
                Intrinsics.checkNotNull(objELbhX59K3);
                AAnYcst aAnYcst6 = (AAnYcst) objELbhX59K3;
                pGzD62610.dUI84((z11 ? oZ7qYn((PGzD6265) CollectionsKt.last(list)) : aAnYcst6.ivfTYNl() - pGzD62610.qLLw0g()) + jAM6dcNA(iArr, pGzD62610), aAnYcst6.eLbhX59K(), i11, i12);
                if (z13) {
                    mTWLV(pGzD62610, true);
                }
            }
        }
        List list10 = this.dUI84;
        CollectionsKt.reverse(list10);
        Unit unit5 = Unit.INSTANCE;
        list.addAll(0, list10);
        list.addAll(this.oZ7qYn);
        this.ivfTYNl.clear();
        this.osx7Pl0E.clear();
        this.dUI84.clear();
        this.oZ7qYn.clear();
        this.zDWsfFRp.uTIfLNK0();
    }

    public final void uYRSwDm(Object obj) {
        VI3TfJlk[] vI3TfJlkArrEszJ2B0a;
        AAnYcst aAnYcst = (AAnYcst) this.eszJ2B0a.mTWLV(obj);
        if (aAnYcst == null || (vI3TfJlkArrEszJ2B0a = aAnYcst.eszJ2B0a()) == null) {
            return;
        }
        for (VI3TfJlk vI3TfJlk : vI3TfJlkArrEszJ2B0a) {
            if (vI3TfJlk != null) {
                vI3TfJlk.eImdmIyv();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005b A[LOOP:0: B:7:0x0015->B:22:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[EDGE_INSN: B:27:0x005e->B:23:0x005e BREAK  A[LOOP:0: B:7:0x0015->B:22:0x005b], SYNTHETIC] */
    public final void yxejkub() {
        if (this.eszJ2B0a.dUI84()) {
            androidx.collection.I1KGSb0S i1KGSb0S = this.eszJ2B0a;
            Object[] objArr = i1KGSb0S.eLbhX59K;
            long[] jArr = i1KGSb0S.eszJ2B0a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                for (VI3TfJlk vI3TfJlk : ((AAnYcst) objArr[(i10 << 3) + i12]).eszJ2B0a()) {
                                    if (vI3TfJlk != null) {
                                        vI3TfJlk.eImdmIyv();
                                    }
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            this.eszJ2B0a.rjljd6i();
        }
        this.aXYSYCVY = H8UuVVi.eszJ2B0a;
        this.eLbhX59K = -1;
    }

    public final androidx.compose.ui.JQAVH zPJpxWz() {
        return this.qLLw0g;
    }
}
