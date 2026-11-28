package kotlinx.datetime.internal.format;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Gyx10a extends MY3jR {
    public final String aXYSYCVY;
    public final Object eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public final VVpVRy zDWsfFRp;

    public /* synthetic */ Gyx10a(AAnYcst aAnYcst, String str, Object obj, VVpVRy vVpVRy, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, (i10 & 2) != 0 ? aAnYcst.getName() : str, (i10 & 4) != 0 ? null : obj, (i10 & 8) != 0 ? null : vVpVRy);
    }

    @Override // kotlinx.datetime.internal.format.SFMiYa
    public AAnYcst aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // kotlinx.datetime.internal.format.SFMiYa
    public VVpVRy eLbhX59K() {
        return this.zDWsfFRp;
    }

    @Override // kotlinx.datetime.internal.format.SFMiYa
    public Object eszJ2B0a() {
        return this.eLbhX59K;
    }

    @Override // kotlinx.datetime.internal.format.SFMiYa
    public String getName() {
        return this.aXYSYCVY;
    }

    public Gyx10a(AAnYcst accessor, String name, Object obj, VVpVRy vVpVRy) {
        Intrinsics.checkNotNullParameter(accessor, "accessor");
        Intrinsics.checkNotNullParameter(name, "name");
        this.eszJ2B0a = accessor;
        this.aXYSYCVY = name;
        this.eLbhX59K = obj;
        this.zDWsfFRp = vVpVRy;
    }
}
