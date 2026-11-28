package androidx.compose.ui.node;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FsJiNjAN {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[EY5bX.N1vNRFSd.values().length];
            try {
                iArr[EY5bX.N1vNRFSd.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EY5bX.N1vNRFSd.LookaheadLayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EY5bX.N1vNRFSd.Measuring.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EY5bX.N1vNRFSd.LayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EY5bX.N1vNRFSd.Idle.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final boolean aXYSYCVY(EY5bX eY5bX) {
        int i10 = MY3jR.eszJ2B0a[eY5bX.kOOHmYh().ordinal()];
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        if (i10 == 3 || i10 == 4) {
            return false;
        }
        if (i10 != 5) {
            throw new NoWhenBranchMatchedException();
        }
        EY5bX eY5bXRCZ0V = eY5bX.rCZ0V();
        if (eY5bXRCZ0V != null) {
            return aXYSYCVY(eY5bXRCZ0V);
        }
        throw new IllegalArgumentException("no parent for idle node");
    }

    public static final List eszJ2B0a(androidx.compose.ui.layout.NUIvmoc nUIvmoc) {
        Intrinsics.checkNotNull(nUIvmoc, "null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode");
        EY5bX eY5bXJwHWK = ((BgOcqi) nUIvmoc).jwHWK();
        boolean zAXYSYCVY = aXYSYCVY(eY5bXJwHWK);
        List listFIz14cTt = eY5bXJwHWK.fIz14cTt();
        ArrayList arrayList = new ArrayList(listFIz14cTt.size());
        int size = listFIz14cTt.size();
        for (int i10 = 0; i10 < size; i10++) {
            EY5bX eY5bX = (EY5bX) listFIz14cTt.get(i10);
            arrayList.add(zAXYSYCVY ? eY5bX.ceTXybVl() : eY5bX.d3penA());
        }
        return arrayList;
    }
}
