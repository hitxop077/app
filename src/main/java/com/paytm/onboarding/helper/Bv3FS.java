package com.paytm.onboarding.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum Bv3FS {
    REQ_CODE_UPI_FLOW(2001),
    REQ_CODE_WALLET_KYC_FLOW(2002),
    REQ_CODE_UPI_LAP_FLOW(2003);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean eszJ2B0a(int i10) {
            for (Bv3FS bv3FS : Bv3FS.values()) {
                if (bv3FS.getValue() == i10) {
                    return true;
                }
            }
            return false;
        }

        public MY3jR() {
        }
    }

    Bv3FS(int i10) {
        this.value = i10;
    }

    public static EnumEntries<Bv3FS> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
