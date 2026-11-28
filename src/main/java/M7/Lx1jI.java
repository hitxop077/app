package M7;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI implements Comparable {
    public final AAnYcst njNibPNp;

    public Lx1jI(AAnYcst pdsInQueueModel) {
        Intrinsics.checkNotNullParameter(pdsInQueueModel, "pdsInQueueModel");
        this.njNibPNp = pdsInQueueModel;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Lx1jI) && Intrinsics.areEqual(this.njNibPNp, ((Lx1jI) obj).njNibPNp);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Lx1jI other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iCompare = Intrinsics.compare(this.njNibPNp.zDWsfFRp(), other.njNibPNp.zDWsfFRp());
        this.njNibPNp.zDWsfFRp();
        other.njNibPNp.zDWsfFRp();
        return iCompare;
    }

    public int hashCode() {
        return this.njNibPNp.hashCode();
    }

    public final AAnYcst osx7Pl0E() {
        return this.njNibPNp;
    }

    public String toString() {
        return "PdsLaws(pdsInQueueModel=" + this.njNibPNp + ")";
    }
}
