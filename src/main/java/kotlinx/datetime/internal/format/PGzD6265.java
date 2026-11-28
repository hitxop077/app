package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PGzD6265 extends MY3jR {
    public final int aXYSYCVY;
    public final int dUI84;
    public final int eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public final Integer ivfTYNl;
    public final VVpVRy osx7Pl0E;
    public final String zDWsfFRp;

    public /* synthetic */ PGzD6265(AAnYcst aAnYcst, int i10, int i11, String str, Integer num, VVpVRy vVpVRy, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, i10, i11, (i12 & 8) != 0 ? aAnYcst.getName() : str, (i12 & 16) != 0 ? null : num, (i12 & 32) != 0 ? null : vVpVRy);
    }

    @Override // kotlinx.datetime.internal.format.SFMiYa
    public AAnYcst aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final int dUI84() {
        return this.aXYSYCVY;
    }

    @Override // kotlinx.datetime.internal.format.SFMiYa
    public VVpVRy eLbhX59K() {
        return this.osx7Pl0E;
    }

    @Override // kotlinx.datetime.internal.format.SFMiYa
    public String getName() {
        return this.zDWsfFRp;
    }

    public final int ivfTYNl() {
        return this.dUI84;
    }

    public final int osx7Pl0E() {
        return this.eLbhX59K;
    }

    @Override // kotlinx.datetime.internal.format.SFMiYa
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public Integer eszJ2B0a() {
        return this.ivfTYNl;
    }

    public PGzD6265(AAnYcst accessor, int i10, int i11, String name, Integer num, VVpVRy vVpVRy) {
        int i12;
        Intrinsics.checkNotNullParameter(accessor, "accessor");
        Intrinsics.checkNotNullParameter(name, "name");
        this.eszJ2B0a = accessor;
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = name;
        this.ivfTYNl = num;
        this.osx7Pl0E = vVpVRy;
        if (i11 < 10) {
            i12 = 1;
        } else if (i11 < 100) {
            i12 = 2;
        } else {
            if (i11 >= 1000) {
                throw new IllegalArgumentException("Max value " + i11 + " is too large");
            }
            i12 = 3;
        }
        this.dUI84 = i12;
    }
}
