package androidx.compose.ui.platform;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends androidx.compose.ui.platform.MY3jR {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public static N1vNRFSd zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a() {
            if (N1vNRFSd.zDWsfFRp == null) {
                N1vNRFSd.zDWsfFRp = new N1vNRFSd(null);
            }
            N1vNRFSd n1vNRFSd = N1vNRFSd.zDWsfFRp;
            Intrinsics.checkNotNull(n1vNRFSd, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator");
            return n1vNRFSd;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ N1vNRFSd(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Override // androidx.compose.ui.platform.XbU7b
    public int[] aXYSYCVY(int i10) {
        int length = zDWsfFRp().length();
        if (length <= 0 || i10 <= 0) {
            return null;
        }
        if (i10 > length) {
            i10 = length;
        }
        while (i10 > 0 && zDWsfFRp().charAt(i10 - 1) == '\n' && !rjljd6i(i10)) {
            i10--;
        }
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        while (i11 > 0 && !zPJpxWz(i11)) {
            i11--;
        }
        return eLbhX59K(i11, i10);
    }

    @Override // androidx.compose.ui.platform.XbU7b
    public int[] eszJ2B0a(int i10) {
        int length = zDWsfFRp().length();
        if (length <= 0 || i10 >= length) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        while (i10 < length && zDWsfFRp().charAt(i10) == '\n' && !zPJpxWz(i10)) {
            i10++;
        }
        if (i10 >= length) {
            return null;
        }
        int i11 = i10 + 1;
        while (i11 < length && !rjljd6i(i11)) {
            i11++;
        }
        return eLbhX59K(i10, i11);
    }

    public final boolean rjljd6i(int i10) {
        if (i10 <= 0 || zDWsfFRp().charAt(i10 - 1) == '\n') {
            return false;
        }
        return i10 == zDWsfFRp().length() || zDWsfFRp().charAt(i10) == '\n';
    }

    public final boolean zPJpxWz(int i10) {
        if (zDWsfFRp().charAt(i10) != '\n') {
            return i10 == 0 || zDWsfFRp().charAt(i10 - 1) == '\n';
        }
        return false;
    }

    public N1vNRFSd() {
    }
}
