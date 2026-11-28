package androidx.compose.foundation.lazy.layout;

import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI implements androidx.compose.ui.modifier.JQAVH, androidx.compose.ui.layout.GU39Hcg {
    public static final AAnYcst rjljd6i = new AAnYcst(null);
    public static final MY3jR zPJpxWz = new MY3jR();
    public final fxz8mb.AXWzg4r dUI84;
    public final JQAVH ivfTYNl;
    public final androidx.compose.foundation.gestures.AliKj1I oZ7qYn;
    public final boolean osx7Pl0E;
    public final VVpVRy zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements androidx.compose.ui.layout.GU39Hcg.MY3jR {
        public final /* synthetic */ Ref.ObjectRef aXYSYCVY;
        public final /* synthetic */ int eLbhX59K;

        public LNd998w(Ref.ObjectRef objectRef, int i10) {
            this.aXYSYCVY = objectRef;
            this.eLbhX59K = i10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.compose.ui.layout.GU39Hcg.MY3jR
        public boolean eszJ2B0a() {
            return Lx1jI.this.uYRSwDm((JQAVH.MY3jR) this.aXYSYCVY.element, this.eLbhX59K);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements androidx.compose.ui.layout.GU39Hcg.MY3jR {
        public final boolean eszJ2B0a;

        @Override // androidx.compose.ui.layout.GU39Hcg.MY3jR
        public boolean eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[fxz8mb.AXWzg4r.values().length];
            try {
                iArr[fxz8mb.AXWzg4r.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[fxz8mb.AXWzg4r.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public Lx1jI(VVpVRy vVpVRy, JQAVH jqavh, boolean z10, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.foundation.gestures.AliKj1I aliKj1I) {
        this.zDWsfFRp = vVpVRy;
        this.ivfTYNl = jqavh;
        this.osx7Pl0E = z10;
        this.dUI84 = aXWzg4r;
        this.oZ7qYn = aliKj1I;
    }

    @Override // androidx.compose.ui.modifier.JQAVH
    public androidx.compose.ui.modifier.Bv3FS getKey() {
        return androidx.compose.ui.layout.HicDZW.eszJ2B0a();
    }

    public final boolean mTWLV(int i10) {
        androidx.compose.ui.layout.GU39Hcg.AAnYcst.MY3jR mY3jR = androidx.compose.ui.layout.GU39Hcg.AAnYcst.eszJ2B0a;
        if (androidx.compose.ui.layout.GU39Hcg.AAnYcst.oZ7qYn(i10, mY3jR.eszJ2B0a()) ? true : androidx.compose.ui.layout.GU39Hcg.AAnYcst.oZ7qYn(i10, mY3jR.zDWsfFRp())) {
            return this.oZ7qYn == androidx.compose.foundation.gestures.AliKj1I.Horizontal;
        }
        if (androidx.compose.ui.layout.GU39Hcg.AAnYcst.oZ7qYn(i10, mY3jR.ivfTYNl()) ? true : androidx.compose.ui.layout.GU39Hcg.AAnYcst.oZ7qYn(i10, mY3jR.osx7Pl0E())) {
            return this.oZ7qYn == androidx.compose.foundation.gestures.AliKj1I.Vertical;
        }
        if (androidx.compose.ui.layout.GU39Hcg.AAnYcst.oZ7qYn(i10, mY3jR.eLbhX59K()) ? true : androidx.compose.ui.layout.GU39Hcg.AAnYcst.oZ7qYn(i10, mY3jR.aXYSYCVY())) {
            return false;
        }
        Bv3FS.eLbhX59K();
        throw new KotlinNothingValueException();
    }

    public final JQAVH.MY3jR q1ORKN(JQAVH.MY3jR mY3jR, int i10) {
        int iAXYSYCVY = mY3jR.aXYSYCVY();
        int iEszJ2B0a = mY3jR.eszJ2B0a();
        if (yxejkub(i10)) {
            iEszJ2B0a++;
        } else {
            iAXYSYCVY--;
        }
        return this.ivfTYNl.eszJ2B0a(iAXYSYCVY, iEszJ2B0a);
    }

    public final boolean uYRSwDm(JQAVH.MY3jR mY3jR, int i10) {
        if (mTWLV(i10)) {
            return false;
        }
        if (yxejkub(i10)) {
            return mY3jR.eszJ2B0a() < this.zDWsfFRp.getItemCount() - 1;
        }
        return mY3jR.aXYSYCVY() > 0;
    }

    public final boolean yxejkub(int i10) {
        androidx.compose.ui.layout.GU39Hcg.AAnYcst.MY3jR mY3jR = androidx.compose.ui.layout.GU39Hcg.AAnYcst.eszJ2B0a;
        if (androidx.compose.ui.layout.GU39Hcg.AAnYcst.oZ7qYn(i10, mY3jR.eLbhX59K())) {
            return false;
        }
        if (androidx.compose.ui.layout.GU39Hcg.AAnYcst.oZ7qYn(i10, mY3jR.aXYSYCVY())) {
            return true;
        }
        if (androidx.compose.ui.layout.GU39Hcg.AAnYcst.oZ7qYn(i10, mY3jR.eszJ2B0a())) {
            return this.osx7Pl0E;
        }
        if (androidx.compose.ui.layout.GU39Hcg.AAnYcst.oZ7qYn(i10, mY3jR.zDWsfFRp())) {
            return !this.osx7Pl0E;
        }
        if (androidx.compose.ui.layout.GU39Hcg.AAnYcst.oZ7qYn(i10, mY3jR.ivfTYNl())) {
            int i11 = RFQ3AA8.eszJ2B0a[this.dUI84.ordinal()];
            if (i11 == 1) {
                return this.osx7Pl0E;
            }
            if (i11 == 2) {
                return !this.osx7Pl0E;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!androidx.compose.ui.layout.GU39Hcg.AAnYcst.oZ7qYn(i10, mY3jR.osx7Pl0E())) {
            Bv3FS.eLbhX59K();
            throw new KotlinNothingValueException();
        }
        int i12 = RFQ3AA8.eszJ2B0a[this.dUI84.ordinal()];
        if (i12 == 1) {
            return !this.osx7Pl0E;
        }
        if (i12 == 2) {
            return this.osx7Pl0E;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, androidx.compose.foundation.lazy.layout.JQAVH$MY3jR] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, androidx.compose.foundation.lazy.layout.JQAVH$MY3jR] */
    @Override // androidx.compose.ui.layout.GU39Hcg
    public Object zDWsfFRp(int i10, Function1 function1) {
        if (this.zDWsfFRp.getItemCount() <= 0 || !this.zDWsfFRp.eLbhX59K()) {
            return function1.invoke(zPJpxWz);
        }
        int iZDWsfFRp = yxejkub(i10) ? this.zDWsfFRp.zDWsfFRp() : this.zDWsfFRp.aXYSYCVY();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.ivfTYNl.eszJ2B0a(iZDWsfFRp, iZDWsfFRp);
        Object objInvoke = null;
        while (objInvoke == null && uYRSwDm((JQAVH.MY3jR) objectRef.element, i10)) {
            ?? Q1ORKN = q1ORKN((JQAVH.MY3jR) objectRef.element, i10);
            this.ivfTYNl.ivfTYNl((JQAVH.MY3jR) objectRef.element);
            objectRef.element = Q1ORKN;
            this.zDWsfFRp.eszJ2B0a();
            objInvoke = function1.invoke(new LNd998w(objectRef, i10));
        }
        this.ivfTYNl.ivfTYNl((JQAVH.MY3jR) objectRef.element);
        this.zDWsfFRp.eszJ2B0a();
        return objInvoke;
    }

    @Override // androidx.compose.ui.modifier.JQAVH
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public androidx.compose.ui.layout.GU39Hcg getValue() {
        return this;
    }
}
