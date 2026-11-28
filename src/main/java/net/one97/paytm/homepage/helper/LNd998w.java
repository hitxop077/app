package net.one97.paytm.homepage.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public enum LNd998w {
    BEGIN_PROCESSING("begin"),
    INITIATE_HOME_NETWORK_TRACE("init_home_net_trace"),
    CANCEL_HOME_NETWORK_TRACE("cancel_home_net_trace"),
    INIT_HOME_API_CALL("home_api"),
    INIT_HOME_PRE_WARMING("init_pre_warming"),
    ADD_ATTRIBUTE_NETWORK_TRACE("add_attr");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String mName;

    LNd998w(String str) {
        this.mName = str;
    }

    public static EnumEntries<LNd998w> getEntries() {
        return $ENTRIES;
    }

    public final String getMName() {
        return this.mName;
    }
}
