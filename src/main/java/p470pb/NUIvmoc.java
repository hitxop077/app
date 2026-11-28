package p470pb;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class NUIvmoc extends kotlinx.datetime.internal.format.NUIvmoc {
    public final O5Z56VT6 zDWsfFRp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NUIvmoc(O5Z56VT6 names) {
        super(HicDZW.eszJ2B0a.aXYSYCVY(), names.aXYSYCVY(), "dayOfWeekName");
        Intrinsics.checkNotNullParameter(names, "names");
        this.zDWsfFRp = names;
    }

    public boolean equals(Object obj) {
        return (obj instanceof NUIvmoc) && Intrinsics.areEqual(this.zDWsfFRp.aXYSYCVY(), ((NUIvmoc) obj).zDWsfFRp.aXYSYCVY());
    }

    public int hashCode() {
        return this.zDWsfFRp.aXYSYCVY().hashCode();
    }
}
