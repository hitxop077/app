package p090cr;

import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class Lx1jI {
    public final boolean aXYSYCVY;
    public final Long dUI84;
    public final UjGBKKw eLbhX59K;
    public final boolean eszJ2B0a;
    public final Long ivfTYNl;
    public final Map oZ7qYn;
    public final Long osx7Pl0E;
    public final Long zDWsfFRp;

    public Lx1jI(boolean z10, boolean z11, UjGBKKw ujGBKKw, Long l10, Long l11, Long l12, Long l13, Map extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.eszJ2B0a = z10;
        this.aXYSYCVY = z11;
        this.eLbhX59K = ujGBKKw;
        this.zDWsfFRp = l10;
        this.ivfTYNl = l11;
        this.osx7Pl0E = l12;
        this.dUI84 = l13;
        this.oZ7qYn = MapsKt.toMap(extras);
    }

    public static /* synthetic */ Lx1jI aXYSYCVY(Lx1jI lx1jI, boolean z10, boolean z11, UjGBKKw ujGBKKw, Long l10, Long l11, Long l12, Long l13, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = lx1jI.eszJ2B0a;
        }
        if ((i10 & 2) != 0) {
            z11 = lx1jI.aXYSYCVY;
        }
        if ((i10 & 4) != 0) {
            ujGBKKw = lx1jI.eLbhX59K;
        }
        if ((i10 & 8) != 0) {
            l10 = lx1jI.zDWsfFRp;
        }
        if ((i10 & 16) != 0) {
            l11 = lx1jI.ivfTYNl;
        }
        if ((i10 & 32) != 0) {
            l12 = lx1jI.osx7Pl0E;
        }
        if ((i10 & 64) != 0) {
            l13 = lx1jI.dUI84;
        }
        if ((i10 & 128) != 0) {
            map = lx1jI.oZ7qYn;
        }
        Long l14 = l13;
        Map map2 = map;
        Long l15 = l11;
        Long l16 = l12;
        return lx1jI.eszJ2B0a(z10, z11, ujGBKKw, l10, l15, l16, l14, map2);
    }

    public final Long eLbhX59K() {
        return this.osx7Pl0E;
    }

    public final UjGBKKw ivfTYNl() {
        return this.eLbhX59K;
    }

    public final boolean osx7Pl0E() {
        return this.aXYSYCVY;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.eszJ2B0a) {
            arrayList.add("isRegularFile");
        }
        if (this.aXYSYCVY) {
            arrayList.add("isDirectory");
        }
        if (this.zDWsfFRp != null) {
            arrayList.add("byteCount=" + this.zDWsfFRp);
        }
        if (this.ivfTYNl != null) {
            arrayList.add("createdAt=" + this.ivfTYNl);
        }
        if (this.osx7Pl0E != null) {
            arrayList.add("lastModifiedAt=" + this.osx7Pl0E);
        }
        if (this.dUI84 != null) {
            arrayList.add("lastAccessedAt=" + this.dUI84);
        }
        if (!this.oZ7qYn.isEmpty()) {
            arrayList.add("extras=" + this.oZ7qYn);
        }
        return CollectionsKt.joinToString$default(arrayList, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }

    public final Long zDWsfFRp() {
        return this.zDWsfFRp;
    }

    public final Lx1jI eszJ2B0a(boolean z10, boolean z11, UjGBKKw ujGBKKw, Long l10, Long l11, Long l12, Long l13, Map map) {
        Intrinsics.checkNotNullParameter(map, lqJkkIVotwJU.jcDEdCqfA);
        return new Lx1jI(z10, z11, ujGBKKw, l10, l11, l12, l13, map);
    }

    public /* synthetic */ Lx1jI(boolean z10, boolean z11, UjGBKKw ujGBKKw, Long l10, Long l11, Long l12, Long l13, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? null : ujGBKKw, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : l11, (i10 & 32) != 0 ? null : l12, (i10 & 64) != 0 ? null : l13, (i10 & 128) != 0 ? MapsKt.emptyMap() : map);
    }
}
