package androidx.constraintlayout.compose;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI implements androidx.compose.ui.layout.RkdvoZ {
    public final Object gmzPK;
    public final XbU7b njNibPNp;
    public final Function1 vo5p9AUA;

    public Lx1jI(XbU7b ref, Function1 constrain) {
        Intrinsics.checkNotNullParameter(ref, "ref");
        Intrinsics.checkNotNullParameter(constrain, "constrain");
        this.njNibPNp = ref;
        this.vo5p9AUA = constrain;
        this.gmzPK = ref.eLbhX59K();
    }

    public final XbU7b aXYSYCVY() {
        return this.njNibPNp;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return Intrinsics.areEqual(this.njNibPNp.eLbhX59K(), lx1jI.njNibPNp.eLbhX59K()) && Intrinsics.areEqual(this.vo5p9AUA, lx1jI.vo5p9AUA);
    }

    public final Function1 eszJ2B0a() {
        return this.vo5p9AUA;
    }

    public int hashCode() {
        return (this.njNibPNp.eLbhX59K().hashCode() * 31) + this.vo5p9AUA.hashCode();
    }

    @Override // androidx.compose.ui.layout.RkdvoZ
    public Object leZeY() {
        return this.gmzPK;
    }
}
