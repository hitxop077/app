package o6e1e5;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import nuw20tz.Sk4GIh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public final Collection aXYSYCVY;
    public final Sk4GIh dUI84;
    public final List eLbhX59K;
    public final Collection eszJ2B0a;
    public final List ivfTYNl;
    public final Map oZ7qYn;
    public final n71byuu.W7Cnq5 osx7Pl0E;
    public final Bv3FS rjljd6i;
    public final List zDWsfFRp;
    public final Bv3FS zPJpxWz;

    public AAnYcst(Collection appUseCases, Collection cameraUseCases, List cameraUseCasesToAttach, List cameraUseCasesToKeep, List cameraUseCasesToDetach, n71byuu.W7Cnq5 w7Cnq5, Sk4GIh sk4GIh, Map useCaseConfigs, Bv3FS primaryStreamSpecResult, Bv3FS bv3FS) {
        Intrinsics.checkNotNullParameter(appUseCases, "appUseCases");
        Intrinsics.checkNotNullParameter(cameraUseCases, "cameraUseCases");
        Intrinsics.checkNotNullParameter(cameraUseCasesToAttach, "cameraUseCasesToAttach");
        Intrinsics.checkNotNullParameter(cameraUseCasesToKeep, "cameraUseCasesToKeep");
        Intrinsics.checkNotNullParameter(cameraUseCasesToDetach, "cameraUseCasesToDetach");
        Intrinsics.checkNotNullParameter(useCaseConfigs, "useCaseConfigs");
        Intrinsics.checkNotNullParameter(primaryStreamSpecResult, "primaryStreamSpecResult");
        this.eszJ2B0a = appUseCases;
        this.aXYSYCVY = cameraUseCases;
        this.eLbhX59K = cameraUseCasesToAttach;
        this.zDWsfFRp = cameraUseCasesToKeep;
        this.ivfTYNl = cameraUseCasesToDetach;
        this.osx7Pl0E = w7Cnq5;
        this.dUI84 = sk4GIh;
        this.oZ7qYn = useCaseConfigs;
        this.rjljd6i = primaryStreamSpecResult;
        this.zPJpxWz = bv3FS;
    }

    public final Collection aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final Bv3FS dUI84() {
        return this.rjljd6i;
    }

    public final List eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, aAnYcst.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, aAnYcst.osx7Pl0E) && Intrinsics.areEqual(this.dUI84, aAnYcst.dUI84) && Intrinsics.areEqual(this.oZ7qYn, aAnYcst.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, aAnYcst.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, aAnYcst.zPJpxWz);
    }

    public final Collection eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode()) * 31;
        n71byuu.W7Cnq5 w7Cnq5 = this.osx7Pl0E;
        int iHashCode2 = (iHashCode + (w7Cnq5 == null ? 0 : w7Cnq5.hashCode())) * 31;
        Sk4GIh sk4GIh = this.dUI84;
        int iHashCode3 = (((((iHashCode2 + (sk4GIh == null ? 0 : sk4GIh.hashCode())) * 31) + this.oZ7qYn.hashCode()) * 31) + this.rjljd6i.hashCode()) * 31;
        Bv3FS bv3FS = this.zPJpxWz;
        return iHashCode3 + (bv3FS != null ? bv3FS.hashCode() : 0);
    }

    public final List ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final Bv3FS oZ7qYn() {
        return this.zPJpxWz;
    }

    public final Sk4GIh osx7Pl0E() {
        return this.dUI84;
    }

    public final n71byuu.W7Cnq5 rjljd6i() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "CalculatedUseCaseInfo(appUseCases=" + this.eszJ2B0a + ", cameraUseCases=" + this.aXYSYCVY + ", cameraUseCasesToAttach=" + this.eLbhX59K + ", cameraUseCasesToKeep=" + this.zDWsfFRp + ", cameraUseCasesToDetach=" + this.ivfTYNl + ", streamSharing=" + this.osx7Pl0E + ", placeholderForExtensions=" + this.dUI84 + ", useCaseConfigs=" + this.oZ7qYn + ", primaryStreamSpecResult=" + this.rjljd6i + ", secondaryStreamSpecResult=" + this.zPJpxWz + ')';
    }

    public final List zDWsfFRp() {
        return this.ivfTYNl;
    }

    public final Map zPJpxWz() {
        return this.oZ7qYn;
    }
}
