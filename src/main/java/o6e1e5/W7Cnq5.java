package o6e1e5;

import android.media.MediaCodec;
import android.util.Range;
import androidx.camera.core.impl.BcXKTU;
import androidx.camera.core.impl.CuakH3s9;
import androidx.camera.core.impl.EzDLb;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public final boolean aXYSYCVY(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return false;
        }
        Iterator it2 = collection2.iterator();
        while (it2.hasNext()) {
            BcXKTU bcXKTUOsx7Pl0E = ((EzDLb.XbU7b) it2.next()).osx7Pl0E();
            Intrinsics.checkNotNullExpressionValue(bcXKTUOsx7Pl0E, "getSurface(...)");
            if (zDWsfFRp(bcXKTUOsx7Pl0E)) {
                return true;
            }
        }
        return false;
    }

    public final boolean eLbhX59K(Range range) {
        return ((Number) range.getUpper()).intValue() >= 120 && Intrinsics.areEqual(range.getLower(), range.getUpper());
    }

    public final boolean eszJ2B0a(CuakH3s9.MY3jR mY3jR) {
        Set setUTIfLNK0 = mY3jR.uTIfLNK0();
        Intrinsics.checkNotNullExpressionValue(setUTIfLNK0, "getSurfaces(...)");
        Set<BcXKTU> set = setUTIfLNK0;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        for (BcXKTU bcXKTU : set) {
            Intrinsics.checkNotNull(bcXKTU);
            if (zDWsfFRp(bcXKTU)) {
                return true;
            }
        }
        return false;
    }

    public final void ivfTYNl(Collection outputConfigs, CuakH3s9.MY3jR repeatingConfigBuilder) {
        Range rangeQ1ORKN;
        Intrinsics.checkNotNullParameter(outputConfigs, "outputConfigs");
        Intrinsics.checkNotNullParameter(repeatingConfigBuilder, "repeatingConfigBuilder");
        if (outputConfigs.size() != 2 || !aXYSYCVY(outputConfigs) || eszJ2B0a(repeatingConfigBuilder) || (rangeQ1ORKN = repeatingConfigBuilder.q1ORKN()) == null) {
            return;
        }
        if (!eLbhX59K(rangeQ1ORKN)) {
            rangeQ1ORKN = null;
        }
        if (rangeQ1ORKN != null) {
            repeatingConfigBuilder.rJCQt16(osx7Pl0E(rangeQ1ORKN));
        }
    }

    public final Range osx7Pl0E(Range range) {
        Range range2 = new Range(30, range.getUpper());
        nuw20tz.BcXKTU.eszJ2B0a("HighSpeedFpsModifier", "Modified high-speed FPS range from " + range + " to " + range2);
        return range2;
    }

    public final boolean zDWsfFRp(BcXKTU bcXKTU) {
        return Intrinsics.areEqual(bcXKTU.dUI84(), MediaCodec.class);
    }
}
