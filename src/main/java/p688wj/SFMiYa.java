package p688wj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum SFMiYa {
    ACCOUNT_PROVIDER("LAP"),
    BENEFIT("BenefitsScreen"),
    REGISTRATION("DeviceBinding"),
    CONGRATULATION("CongratulationScreen"),
    SET_M_PIN("SetMPin"),
    SET_M_PIN_PASSCODE("SetMPinPasscode"),
    SET_M_PIN_CARD("SetMPinCard"),
    CHECK_BALANCE("CheckBalance"),
    BANK_LINKING("BankLinking"),
    M_PIN("mpin"),
    ARQC("arqc_interface");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String screenName;

    SFMiYa(String str) {
        this.screenName = str;
    }

    public static EnumEntries<SFMiYa> getEntries() {
        return $ENTRIES;
    }

    public final String getScreenName() {
        return this.screenName;
    }
}
