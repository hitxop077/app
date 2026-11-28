package org.jetbrains.compose.resources;

import easypay.manager.Constants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public enum LNd998w implements Bv3FS {
    LDPI(120),
    MDPI(Constants.ACTION_NB_PREVIOUS_BTN_CLICKED),
    HDPI(240),
    XHDPI(320),
    XXHDPI(480),
    XXXHDPI(640);

    private final int dpi;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LNd998w aXYSYCVY(int i10) {
            LNd998w lNd998w = LNd998w.LDPI;
            if (i10 <= lNd998w.getDpi()) {
                return lNd998w;
            }
            LNd998w lNd998w2 = LNd998w.MDPI;
            if (i10 <= lNd998w2.getDpi()) {
                return lNd998w2;
            }
            LNd998w lNd998w3 = LNd998w.HDPI;
            if (i10 <= lNd998w3.getDpi()) {
                return lNd998w3;
            }
            LNd998w lNd998w4 = LNd998w.XHDPI;
            if (i10 <= lNd998w4.getDpi()) {
                return lNd998w4;
            }
            LNd998w lNd998w5 = LNd998w.XXHDPI;
            return i10 <= lNd998w5.getDpi() ? lNd998w5 : LNd998w.XXXHDPI;
        }

        public final LNd998w eszJ2B0a(float f10) {
            double d10 = f10;
            if (d10 <= 0.75d) {
                return LNd998w.LDPI;
            }
            if (d10 <= 1.0d) {
                return LNd998w.MDPI;
            }
            if (d10 <= 1.5d) {
                return LNd998w.HDPI;
            }
            if (d10 <= 2.0d) {
                return LNd998w.XHDPI;
            }
            return d10 <= 3.0d ? LNd998w.XXHDPI : LNd998w.XXXHDPI;
        }

        public MY3jR() {
        }
    }

    LNd998w(int i10) {
        this.dpi = i10;
    }

    public static EnumEntries<LNd998w> getEntries() {
        return $ENTRIES;
    }

    public final int getDpi() {
        return this.dpi;
    }
}
