package androidx.compose.ui.node;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UvR31Td {
    public final U080F aXYSYCVY;
    public final List eLbhX59K;
    public final EY5bX eszJ2B0a;

    public UvR31Td(EY5bX eY5bX, U080F u080f, List list) {
        this.eszJ2B0a = eY5bX;
        this.aXYSYCVY = u080f;
        this.eLbhX59K = list;
    }

    public static final void ivfTYNl(UvR31Td uvR31Td, StringBuilder sb2, EY5bX eY5bX, int i10) {
        String strOsx7Pl0E = uvR31Td.osx7Pl0E(eY5bX);
        if (strOsx7Pl0E.length() > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append("..");
            }
            sb2.append(strOsx7Pl0E);
            Intrinsics.checkNotNullExpressionValue(sb2, "append(value)");
            sb2.append('\n');
            Intrinsics.checkNotNullExpressionValue(sb2, "append('\\n')");
            i10++;
        }
        List listF4bPf = eY5bX.f4bPf();
        int size = listF4bPf.size();
        for (int i12 = 0; i12 < size; i12++) {
            ivfTYNl(uvR31Td, sb2, (EY5bX) listF4bPf.get(i12), i10);
        }
    }

    public final boolean aXYSYCVY(EY5bX eY5bX) {
        Object obj;
        EY5bX eY5bXRCZ0V = eY5bX.rCZ0V();
        Object obj2 = null;
        EY5bX.N1vNRFSd n1vNRFSdKOOHmYh = eY5bXRCZ0V != null ? eY5bXRCZ0V.kOOHmYh() : null;
        if (eY5bX.bsO5Vo() || (eY5bX.pGHyP() != Integer.MAX_VALUE && eY5bXRCZ0V != null && eY5bXRCZ0V.bsO5Vo())) {
            if (eY5bX.baBvqf()) {
                List list = this.eLbhX59K;
                int size = list.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        obj = null;
                        break;
                    }
                    obj = list.get(i10);
                    CWlPQz9u.MY3jR mY3jR = (CWlPQz9u.MY3jR) obj;
                    if (Intrinsics.areEqual(mY3jR.eszJ2B0a(), eY5bX) && !mY3jR.eLbhX59K()) {
                        break;
                    }
                    i10++;
                }
                if (obj != null) {
                    return true;
                }
            }
            if (eY5bX.baBvqf()) {
                return this.aXYSYCVY.zDWsfFRp(eY5bX) || eY5bX.kOOHmYh() == EY5bX.N1vNRFSd.LookaheadMeasuring || (eY5bXRCZ0V != null && eY5bXRCZ0V.baBvqf()) || ((eY5bXRCZ0V != null && eY5bXRCZ0V.akPTh9t()) || n1vNRFSdKOOHmYh == EY5bX.N1vNRFSd.Measuring);
            }
            if (eY5bX.jNLC3lHE()) {
                return this.aXYSYCVY.zDWsfFRp(eY5bX) || eY5bXRCZ0V == null || eY5bXRCZ0V.baBvqf() || eY5bXRCZ0V.jNLC3lHE() || n1vNRFSdKOOHmYh == EY5bX.N1vNRFSd.Measuring || n1vNRFSdKOOHmYh == EY5bX.N1vNRFSd.LayingOut;
            }
        }
        if (Intrinsics.areEqual(eY5bX.rD35B(), Boolean.TRUE)) {
            if (eY5bX.akPTh9t()) {
                List list2 = this.eLbhX59K;
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    Object obj3 = list2.get(i11);
                    CWlPQz9u.MY3jR mY3jR2 = (CWlPQz9u.MY3jR) obj3;
                    if (Intrinsics.areEqual(mY3jR2.eszJ2B0a(), eY5bX) && mY3jR2.eLbhX59K()) {
                        obj2 = obj3;
                        break;
                    }
                }
                if (obj2 != null) {
                    return true;
                }
            }
            if (eY5bX.akPTh9t()) {
                return this.aXYSYCVY.ivfTYNl(eY5bX, true) || (eY5bXRCZ0V != null && eY5bXRCZ0V.akPTh9t()) || n1vNRFSdKOOHmYh == EY5bX.N1vNRFSd.LookaheadMeasuring || (eY5bXRCZ0V != null && eY5bXRCZ0V.baBvqf() && Intrinsics.areEqual(eY5bX.htsFy(), eY5bX));
            }
            if (eY5bX.wZvYQ() && !this.aXYSYCVY.ivfTYNl(eY5bX, true) && eY5bXRCZ0V != null && !eY5bXRCZ0V.akPTh9t() && !eY5bXRCZ0V.wZvYQ() && n1vNRFSdKOOHmYh != EY5bX.N1vNRFSd.LookaheadMeasuring && n1vNRFSdKOOHmYh != EY5bX.N1vNRFSd.LookaheadLayingOut && (!eY5bXRCZ0V.jNLC3lHE() || !Intrinsics.areEqual(eY5bX.htsFy(), eY5bX))) {
                return false;
            }
        }
        return true;
    }

    public final boolean eLbhX59K(EY5bX eY5bX) {
        if (!aXYSYCVY(eY5bX)) {
            return false;
        }
        List listF4bPf = eY5bX.f4bPf();
        int size = listF4bPf.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!eLbhX59K((EY5bX) listF4bPf.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public final void eszJ2B0a() {
        if (eLbhX59K(this.eszJ2B0a)) {
            return;
        }
        zDWsfFRp();
        System.out.getClass();
        throw new IllegalStateException("Inconsistency found!");
    }

    public final String osx7Pl0E(EY5bX eY5bX) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(eY5bX);
        StringBuilder sb3 = new StringBuilder();
        sb3.append('[');
        sb3.append(eY5bX.kOOHmYh());
        sb3.append(']');
        sb2.append(sb3.toString());
        if (!eY5bX.bsO5Vo()) {
            sb2.append("[!isPlaced]");
        }
        sb2.append("[measuredByParent=" + eY5bX.oFBLnx7() + ']');
        if (!aXYSYCVY(eY5bX)) {
            sb2.append("[INCONSISTENT]");
        }
        return sb2.toString();
    }

    public final String zDWsfFRp() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Tree state:");
        Intrinsics.checkNotNullExpressionValue(sb2, "append(value)");
        sb2.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb2, "append('\\n')");
        ivfTYNl(this, sb2, this.eszJ2B0a, 0);
        return sb2.toString();
    }
}
