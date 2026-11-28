package fvzau;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends j0ovot.AAnYcst {
    public static final MY3jR rjljd6i = new MY3jR(null);
    public static final AAnYcst zPJpxWz = AAnYcst.OFF;
    public final AAnYcst dUI84;
    public final fvzau.AAnYcst oZ7qYn;

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        OFF,
        ON,
        PREVIEW;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd(AAnYcst mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.dUI84 = mode;
        this.oZ7qYn = fvzau.AAnYcst.VIDEO_STABILIZATION;
    }

    @Override // j0ovot.AAnYcst
    public fvzau.AAnYcst eLbhX59K() {
        return this.oZ7qYn;
    }

    public final AAnYcst osx7Pl0E() {
        return this.dUI84;
    }

    public String toString() {
        return "VideoStabilizationFeature(mode=" + this.dUI84.name() + ')';
    }
}
