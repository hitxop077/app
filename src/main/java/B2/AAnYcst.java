package B2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class AAnYcst {
    public final String aXYSYCVY;
    public final int dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final boolean ivfTYNl;
    public final float osx7Pl0E;
    public final String zDWsfFRp;

    public AAnYcst(String groupId, String groupName, String channelUrl, String photoUri, boolean z10, float f10, int i10) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(photoUri, "photoUri");
        this.eszJ2B0a = groupId;
        this.aXYSYCVY = groupName;
        this.eLbhX59K = channelUrl;
        this.zDWsfFRp = photoUri;
        this.ivfTYNl = z10;
        this.osx7Pl0E = f10;
        this.dUI84 = i10;
    }

    public static /* synthetic */ AAnYcst aXYSYCVY(AAnYcst aAnYcst, String str, String str2, String str3, String str4, boolean z10, float f10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = aAnYcst.eszJ2B0a;
        }
        if ((i11 & 2) != 0) {
            str2 = aAnYcst.aXYSYCVY;
        }
        if ((i11 & 4) != 0) {
            str3 = aAnYcst.eLbhX59K;
        }
        if ((i11 & 8) != 0) {
            str4 = aAnYcst.zDWsfFRp;
        }
        if ((i11 & 16) != 0) {
            z10 = aAnYcst.ivfTYNl;
        }
        if ((i11 & 32) != 0) {
            f10 = aAnYcst.osx7Pl0E;
        }
        if ((i11 & 64) != 0) {
            i10 = aAnYcst.dUI84;
        }
        float f11 = f10;
        int i12 = i10;
        boolean z11 = z10;
        String str5 = str3;
        return aAnYcst.eszJ2B0a(str, str2, str5, str4, z11, f11, i12);
    }

    public final boolean dUI84() {
        return this.ivfTYNl;
    }

    public final String eLbhX59K() {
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
        return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, aAnYcst.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, aAnYcst.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp) && this.ivfTYNl == aAnYcst.ivfTYNl && Float.compare(this.osx7Pl0E, aAnYcst.osx7Pl0E) == 0 && this.dUI84 == aAnYcst.dUI84;
    }

    public final AAnYcst eszJ2B0a(String groupId, String groupName, String channelUrl, String photoUri, boolean z10, float f10, int i10) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(photoUri, "photoUri");
        return new AAnYcst(groupId, groupName, channelUrl, photoUri, z10, f10, i10);
    }

    public int hashCode() {
        return (((((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode()) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + Float.hashCode(this.osx7Pl0E)) * 31) + Integer.hashCode(this.dUI84);
    }

    public final String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final float osx7Pl0E() {
        return this.osx7Pl0E;
    }

    public String toString() {
        return "Group(groupId=" + this.eszJ2B0a + ", groupName=" + this.aXYSYCVY + ", channelUrl=" + this.eLbhX59K + ", photoUri=" + this.zDWsfFRp + ", isSelected=" + this.ivfTYNl + ", rowAlpha=" + this.osx7Pl0E + ", memberCount=" + this.dUI84 + ")";
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public /* synthetic */ AAnYcst(String str, String str2, String str3, String str4, boolean z10, float f10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i11 & 16) != 0 ? false : z10, (i11 & 32) != 0 ? 1.0f : f10, i10);
    }
}
