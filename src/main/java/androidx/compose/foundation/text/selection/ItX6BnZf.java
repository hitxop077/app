package androidx.compose.foundation.text.selection;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ItX6BnZf implements XR9Xco {
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final boolean eszJ2B0a;
    public final JQAVH ivfTYNl;
    public final Lx1jI zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public ItX6BnZf(boolean z10, int i10, int i11, Lx1jI lx1jI, JQAVH jqavh) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = lx1jI;
        this.ivfTYNl = jqavh;
    }

    @Override // androidx.compose.foundation.text.selection.XR9Xco
    public int aXYSYCVY() {
        return 1;
    }

    @Override // androidx.compose.foundation.text.selection.XR9Xco
    public JQAVH dUI84() {
        return this.ivfTYNl;
    }

    @Override // androidx.compose.foundation.text.selection.XR9Xco
    public JQAVH eLbhX59K() {
        return this.ivfTYNl;
    }

    @Override // androidx.compose.foundation.text.selection.XR9Xco
    public boolean eszJ2B0a() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.foundation.text.selection.XR9Xco
    public Lx1jI ivfTYNl() {
        return this.zDWsfFRp;
    }

    @Override // androidx.compose.foundation.text.selection.XR9Xco
    public JQAVH oZ7qYn() {
        return this.ivfTYNl;
    }

    @Override // androidx.compose.foundation.text.selection.XR9Xco
    public boolean osx7Pl0E(XR9Xco xR9Xco) {
        if (ivfTYNl() == null || xR9Xco == null || !(xR9Xco instanceof ItX6BnZf)) {
            return true;
        }
        ItX6BnZf itX6BnZf = (ItX6BnZf) xR9Xco;
        return (rjljd6i() == itX6BnZf.rjljd6i() && qLLw0g() == itX6BnZf.qLLw0g() && eszJ2B0a() == itX6BnZf.eszJ2B0a() && !this.ivfTYNl.uTIfLNK0(itX6BnZf.ivfTYNl)) ? false : true;
    }

    @Override // androidx.compose.foundation.text.selection.XR9Xco
    public int qLLw0g() {
        return this.eLbhX59K;
    }

    @Override // androidx.compose.foundation.text.selection.XR9Xco
    public int rjljd6i() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "SingleSelectionLayout(isStartHandle=" + eszJ2B0a() + ", crossed=" + zDWsfFRp() + ", info=\n\t" + this.ivfTYNl + ')';
    }

    @Override // androidx.compose.foundation.text.selection.XR9Xco
    public N1vNRFSd zDWsfFRp() {
        if (rjljd6i() < qLLw0g()) {
            return N1vNRFSd.NOT_CROSSED;
        }
        return rjljd6i() > qLLw0g() ? N1vNRFSd.CROSSED : this.ivfTYNl.zDWsfFRp();
    }

    @Override // androidx.compose.foundation.text.selection.XR9Xco
    public JQAVH zPJpxWz() {
        return this.ivfTYNl;
    }

    @Override // androidx.compose.foundation.text.selection.XR9Xco
    public void q1ORKN(Function1 function1) {
    }
}
