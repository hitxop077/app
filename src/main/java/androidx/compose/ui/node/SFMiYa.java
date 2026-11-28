package androidx.compose.ui.node;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa {
    public final Lazy aXYSYCVY = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AAnYcst.INSTANCE);
    public final Comparator eLbhX59K;
    public final boolean eszJ2B0a;
    public final IDClkQ0 zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        public static final AAnYcst INSTANCE = new AAnYcst();

        public AAnYcst() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Map<EY5bX, Integer> invoke() {
            return new LinkedHashMap();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(EY5bX eY5bX, EY5bX eY5bX2) {
            int iCompare = Intrinsics.compare(eY5bX.aNB31q(), eY5bX2.aNB31q());
            return iCompare != 0 ? iCompare : Intrinsics.compare(eY5bX.hashCode(), eY5bX2.hashCode());
        }
    }

    public SFMiYa(boolean z10) {
        this.eszJ2B0a = z10;
        MY3jR mY3jR = new MY3jR();
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = new IDClkQ0(mY3jR);
    }

    public final boolean aXYSYCVY(EY5bX eY5bX) {
        boolean zContains = this.zDWsfFRp.contains(eY5bX);
        if (this.eszJ2B0a) {
            if (!(zContains == eLbhX59K().containsKey(eY5bX))) {
                hery3p.MY3jR.aXYSYCVY("inconsistency in TreeSet");
            }
        }
        return zContains;
    }

    public final Map eLbhX59K() {
        return (Map) this.aXYSYCVY.getValue();
    }

    public final void eszJ2B0a(EY5bX eY5bX) {
        if (!eY5bX.oyaOvpOs()) {
            hery3p.MY3jR.aXYSYCVY("DepthSortedSet.add called on an unattached node");
        }
        if (this.eszJ2B0a) {
            Integer num = (Integer) eLbhX59K().get(eY5bX);
            if (num == null) {
                eLbhX59K().put(eY5bX, Integer.valueOf(eY5bX.aNB31q()));
            } else {
                if (!(num.intValue() == eY5bX.aNB31q())) {
                    hery3p.MY3jR.aXYSYCVY("invalid node depth");
                }
            }
        }
        this.zDWsfFRp.add(eY5bX);
    }

    public final EY5bX ivfTYNl() {
        EY5bX eY5bX = (EY5bX) this.zDWsfFRp.first();
        osx7Pl0E(eY5bX);
        return eY5bX;
    }

    public final boolean osx7Pl0E(EY5bX eY5bX) {
        if (!eY5bX.oyaOvpOs()) {
            hery3p.MY3jR.aXYSYCVY("DepthSortedSet.remove called on an unattached node");
        }
        boolean zRemove = this.zDWsfFRp.remove(eY5bX);
        if (this.eszJ2B0a) {
            if (!Intrinsics.areEqual((Integer) eLbhX59K().remove(eY5bX), zRemove ? Integer.valueOf(eY5bX.aNB31q()) : null)) {
                hery3p.MY3jR.aXYSYCVY("invalid node depth");
            }
        }
        return zRemove;
    }

    public String toString() {
        return this.zDWsfFRp.toString();
    }

    public final boolean zDWsfFRp() {
        return this.zDWsfFRp.isEmpty();
    }
}
