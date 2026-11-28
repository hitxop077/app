package androidx.camera.core.impl;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum PxxW8Q1 {
    DEFAULT(0),
    PREVIEW(1),
    VIDEO_RECORD(3),
    STILL_CAPTURE(2),
    VIDEO_CALL(5),
    PREVIEW_VIDEO_STILL(4),
    CROPPED_RAW(6);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final long value;

    PxxW8Q1(int i10) {
        this.value = i10;
    }

    public static EnumEntries<PxxW8Q1> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }
}
