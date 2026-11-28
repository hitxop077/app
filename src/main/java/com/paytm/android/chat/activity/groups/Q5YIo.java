package com.paytm.android.chat.activity.groups;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum Q5YIo {
    NEW_CHAT("New Chat"),
    CHAT("Chat"),
    BOTTOMBAR("Bottombar"),
    BOTTOMSHEET("BottomSheet"),
    PASSBOOK("Passbook"),
    MONEY_TRANSFER_POST_SUCCESS("MT Post Success"),
    DEEPLINK("Deeplink"),
    CHAT_HOME("Chat Home"),
    PAYMENT_CARD("PaymentCard");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String title;

    Q5YIo(String str) {
        this.title = str;
    }

    public static EnumEntries<Q5YIo> getEntries() {
        return $ENTRIES;
    }

    public final String getTitle() {
        return this.title;
    }
}
