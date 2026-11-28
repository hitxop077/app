package net.one97.storefront.constant;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lnet/one97/storefront/constant/TimerPosition;", "", "pos", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPos", "()Ljava/lang/String;", "LEFT_TOP", "LEFT_CENTER", "LEFT_BOTTOM", "CENTER_TOP", "CENTER", "CENTER_BOTTOM", "RIGHT_TOP", "RIGHT_CENTER", "RIGHT_BOTTOM", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum TimerPosition {
    LEFT_TOP("LEFT_TOP"),
    LEFT_CENTER("LEFT_CENTER"),
    LEFT_BOTTOM("LEFT_BOTTOM"),
    CENTER_TOP("CENTER_TOP"),
    CENTER("CENTER"),
    CENTER_BOTTOM("CENTER_BOTTOM"),
    RIGHT_TOP("RIGHT_TOP"),
    RIGHT_CENTER("RIGHT_CENTER"),
    RIGHT_BOTTOM("RIGHT_BOTTOM");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String pos;

    TimerPosition(String str) {
        this.pos = str;
    }

    public static EnumEntries<TimerPosition> getEntries() {
        return $ENTRIES;
    }

    public final String getPos() {
        return this.pos;
    }
}
