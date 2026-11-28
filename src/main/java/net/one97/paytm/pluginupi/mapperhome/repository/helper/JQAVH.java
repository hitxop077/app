package net.one97.paytm.pluginupi.mapperhome.repository.helper;

import android.content.Context;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class JQAVH {
    public static final JQAVH eszJ2B0a = new JQAVH();

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        CHECK_BALANCE(SDKConstants.GA_CHECK_BALANCE_ACTION),
        SET_PIN("set_pin"),
        RESET_PIN("reset_pin"),
        DEB("deb");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        AAnYcst(String str) {
            this.value = str;
        }

        public static EnumEntries<AAnYcst> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        DEEPLINK_SOURCE_EMPTY("DEEPLINK_SOURCE_EMPTY"),
        UNABLE_ACTIVATE_MAPPER("UNABLE_ACTIVATE_MAPPER"),
        OPERATION_TYPE_EMPTY("OPERATION_TYPE_EMPTY"),
        CMID_TYPE_EMPTY("CMID_TYPE_EMPTY"),
        PRIMARY_VPA_EMPTY("PRIMARY_VPA_EMPTY"),
        PREV_VPA_EMPTY("PREV_VPA_EMPTY"),
        PROFILE_EMPTY("PROFILE_EMPTY"),
        UNABLE_GET_MAPPER_STATUS("UNABLE_GET_MAPPER_STATUS"),
        NO_PSP_DEB("NO_PSP_DEB"),
        VPA_CORRESPONDING_TO_PSP_NOT_FOUND("VPA_CORRESPONDING_TO_PSP_NOT_FOUND"),
        NO_PRIMARY_BANK_EXIST("NO_PRIMARY_BANK_EXIST"),
        PAYTM_PRIMARY_PSP("PAYTM_PRIMARY_PSP"),
        SEEDED_ON_PAYTM("SEEDED_ON_PAYTM"),
        TIMEOUT_BREACHED("TIMEOUT_BREACHED"),
        UNKNWON_ERROR("UNKNWON_ERROR"),
        PARAMETERS_MISSING("PARAMETERS_MISSING"),
        NON_UPI_USER("NON_UPI_USER"),
        CMID_DETAILS_NOT_FOUND("CMID_DETAILS_NOT_FOUND"),
        PRIMARY_PSP_NOT_DEB("PRIMARY_PSP_NOT_DEB"),
        CREATE_CMID_CALLED("CREATE_CMID_CALLED"),
        CREATE_MAPPER_SUCCESS("CREATE_MAPPER_SUCCESS"),
        CREATE_MAPPER_FAILED("CREATE_MAPPER_FAILED"),
        ACTIVATE_MAPPER_CALLED("ACTIVATE_MAPPER_CALLED"),
        ACTIVATE_MAPPER_SUCCESS("ACTIVATE_MAPPER_SUCCESS"),
        ACTIVATE_MAPPER_FAILED("ACTIVATE_MAPPER_FAILED");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String value;

        MY3jR(String str) {
            this.value = str;
        }

        public static EnumEntries<MY3jR> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }
    }

    public static /* synthetic */ void aXYSYCVY(JQAVH jqavh, MY3jR mY3jR, String str, Context context, AAnYcst aAnYcst, String str2, String str3, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            aAnYcst = AAnYcst.DEB;
        }
        jqavh.eszJ2B0a(mY3jR, str, context, aAnYcst, (i10 & 16) != 0 ? "" : str2, (i10 & 32) != 0 ? "" : str3);
    }

    public final void eszJ2B0a(MY3jR action, String source, Context context, AAnYcst flowType, String eventLabel3, String eventLabel4) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(eventLabel3, "eventLabel3");
        Intrinsics.checkNotNullParameter(eventLabel4, "eventLabel4");
        LNd998w.eszJ2B0a.eszJ2B0a(context, action.getValue(), source, "", flowType.getValue(), eventLabel3, eventLabel4, "", "", "mapper_utility_event", "mapper_auth_flow");
    }
}
