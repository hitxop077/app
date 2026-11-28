package com.travel.train.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum U080F {
    BOOK_TICKETS(300, "book_tickets"),
    PNR_STATUS(300, p497q7.SFMiYa.PNR_STATUS_ACTION),
    LIVE_TRAIN_STATUS(300, p497q7.SFMiYa.LIVE_STATUS_ACTION),
    METRO_RAIL(300, "metro_rail"),
    HANDLE_WITH_DEEPLINK(301, "deeplink"),
    IGNORE_TYPE(203, "ignore_type"),
    TRAIN_CALENDAR(300, "train_calendar");

    private int index;
    private String nameStr;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final U080F eszJ2B0a(String actionName) {
            Intrinsics.checkNotNullParameter(actionName, "actionName");
            for (U080F u080f : U080F.values()) {
                if (u080f.getNameStr().equals(actionName)) {
                    return u080f;
                }
            }
            return U080F.IGNORE_TYPE;
        }

        public MY3jR() {
        }
    }

    U080F(int i10, String str) {
        this.index = i10;
        this.nameStr = str;
    }

    public static EnumEntries<U080F> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public final String getNameStr() {
        return this.nameStr;
    }

    public final void setIndex(int i10) {
        this.index = i10;
    }

    public final void setNameStr(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nameStr = str;
    }
}
