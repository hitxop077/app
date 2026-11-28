package net.one97.paytm.pluginupi.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum NUIvmoc {
    Pay("pay"),
    ChangeMpin("changeMpin"),
    SetMpin("setMpin"),
    ReqBalEnq("reqBalEnq"),
    Collect(SDKConstants.PUSH_FROM_COLLECT),
    ReqBalChk("reqBalChk"),
    Mandate("mandate"),
    Binding("binding"),
    BioAuth("setBioAuth"),
    InternationalFlow("setInternationalFlow");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String type;

    NUIvmoc(String str) {
        this.type = str;
    }

    public static EnumEntries<NUIvmoc> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
