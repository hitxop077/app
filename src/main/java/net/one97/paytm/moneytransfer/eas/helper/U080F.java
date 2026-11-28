package net.one97.paytm.moneytransfer.eas.helper;

import android.content.Context;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.XR9Xco;
import p780zo.ValidateVpaResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum U080F {
    E_INT_91("91"),
    E_INT_1007("INT-1007"),
    E_INT_1013("INT-1013"),
    E_INT_1074("INT-1074"),
    E_37("37"),
    E_U13("U13"),
    E_17("U17"),
    E_INT_1452("INT-1452"),
    E_9999("9999"),
    E_ZE("ZE"),
    E_U80("U80"),
    E_SESSION_TOKEN_INVALID("SESSION_TOKEN_INVALID"),
    E_514("514"),
    E_401("401"),
    E_XH("XH"),
    E_J02("J02"),
    E_U17("U17"),
    E_0037("0037"),
    E_INT_1470("INT-1470"),
    E_1006("1006"),
    E_OTHERS("OTHERS");

    private String mErrorCode;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Companion = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final net.one97.paytm.pluginupi.common.network.N1vNRFSd aXYSYCVY(Context context, ValidateVpaResponse validateVpaResponse, String str) {
            if (validateVpaResponse == null) {
                U080F u080f = U080F.E_INT_91;
                if (Intrinsics.areEqual(str, u080f.getMErrorCode())) {
                    return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_title) : null, context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.RETRY);
                }
                U080F u080f2 = U080F.E_INT_1007;
                if (Intrinsics.areEqual(str, u080f2.getMErrorCode())) {
                    return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f2.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_title) : null, context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.RETRY);
                }
                U080F u080f3 = U080F.E_INT_1013;
                if (Intrinsics.areEqual(str, u080f3.getMErrorCode())) {
                    return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f3.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_title) : null, context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.RETRY);
                }
                U080F u080f4 = U080F.E_U13;
                if (Intrinsics.areEqual(str, u080f4.getMErrorCode())) {
                    return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f4.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_title) : null, context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.RETRY);
                }
                U080F u080f5 = U080F.E_17;
                if (Intrinsics.areEqual(str, u080f5.getMErrorCode())) {
                    return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f5.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_invalid_vpa_title) : null, context != null ? context.getString(XR9Xco.mt_invalid_vpa_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.FINISH);
                }
                U080F u080f6 = U080F.E_INT_1452;
                if (Intrinsics.areEqual(str, u080f6.getMErrorCode())) {
                    return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f6.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_invalid_vpa_title) : null, context != null ? context.getString(XR9Xco.mt_invalid_vpa_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.FINISH);
                }
                U080F u080f7 = U080F.E_9999;
                if (Intrinsics.areEqual(str, u080f7.getMErrorCode())) {
                    return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f7.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_title) : null, context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.RETRY);
                }
                U080F u080f8 = U080F.E_U80;
                if (Intrinsics.areEqual(str, u080f8.getMErrorCode())) {
                    return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f8.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_title) : null, context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.RETRY);
                }
                U080F u080f9 = U080F.E_SESSION_TOKEN_INVALID;
                if (Intrinsics.areEqual(str, u080f9.getMErrorCode())) {
                    return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f9.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_title) : null, context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.RETRY);
                }
            }
            U080F u080f10 = U080F.E_514;
            if (Intrinsics.areEqual(str, u080f10.getMErrorCode())) {
                return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f10.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_invalid_vpa_title) : null, context != null ? context.getString(XR9Xco.mt_invalid_vpa_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.DISMISS);
            }
            U080F u080f11 = U080F.E_401;
            if (Intrinsics.areEqual(str, u080f11.getMErrorCode())) {
                return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f11.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_invalid_vpa_title) : null, context != null ? context.getString(XR9Xco.mt_invalid_vpa_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.DISMISS);
            }
            U080F u080f12 = U080F.E_XH;
            if (Intrinsics.areEqual(str, u080f12.getMErrorCode())) {
                return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f12.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_invalid_vpa_title) : null, context != null ? context.getString(XR9Xco.mt_invalid_vpa_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.FINISH);
            }
            U080F u080f13 = U080F.E_J02;
            if (Intrinsics.areEqual(str, u080f13.getMErrorCode())) {
                return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f13.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_invalid_vpa_title) : null, context != null ? context.getString(XR9Xco.mt_invalid_vpa_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.FINISH);
            }
            U080F u080f14 = U080F.E_U17;
            if (Intrinsics.areEqual(str, u080f14.getMErrorCode())) {
                return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f14.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_invalid_vpa_title) : null, context != null ? context.getString(XR9Xco.mt_invalid_vpa_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.FINISH);
            }
            U080F u080f15 = U080F.E_0037;
            if (Intrinsics.areEqual(str, u080f15.getMErrorCode())) {
                return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f15.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_invalid_vpa_title) : null, context != null ? context.getString(XR9Xco.mt_invalid_vpa_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.FINISH);
            }
            U080F u080f16 = U080F.E_INT_1470;
            if (Intrinsics.areEqual(str, u080f16.getMErrorCode())) {
                return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f16.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_invalid_vpa_title) : null, context != null ? context.getString(XR9Xco.mt_invalid_vpa_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.FINISH);
            }
            U080F u080f17 = U080F.E_INT_1074;
            if (Intrinsics.areEqual(str, u080f17.getMErrorCode())) {
                return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f17.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_invalid_vpa_title) : null, context != null ? context.getString(XR9Xco.mt_invalid_vpa_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.FINISH);
            }
            U080F u080f18 = U080F.E_37;
            if (Intrinsics.areEqual(str, u080f18.getMErrorCode())) {
                return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f18.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_invalid_vpa_title) : null, context != null ? context.getString(XR9Xco.mt_invalid_vpa_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.FINISH);
            }
            U080F u080f19 = U080F.E_ZE;
            if (Intrinsics.areEqual(str, u080f19.getMErrorCode())) {
                return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f19.getMErrorCode(), context != null ? context.getString(XR9Xco.error_transaction_not_permitted_to_upi_id) : null, context != null ? context.getString(XR9Xco.error_you_can_not_send_money_to_this_upi_id_for_further) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.FINISH);
            }
            U080F u080f20 = U080F.E_1006;
            if (Intrinsics.areEqual(str, u080f20.getMErrorCode())) {
                return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f20.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_invalid_vpa_title) : null, context != null ? context.getString(XR9Xco.mt_invalid_vpa_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.FINISH);
            }
            U080F u080f21 = U080F.E_OTHERS;
            if (Intrinsics.areEqual(str, u080f21.getMErrorCode())) {
                return new net.one97.paytm.pluginupi.common.network.N1vNRFSd(u080f21.getMErrorCode(), context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_title) : null, context != null ? context.getString(XR9Xco.mt_due_to_validate_technical_issue_message) : null, net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.RETRY);
            }
            return null;
        }

        public final net.one97.paytm.pluginupi.common.network.N1vNRFSd eszJ2B0a(Context context, String str) {
            if (str == null || StringsKt.isBlank(str) || Intrinsics.areEqual(str, "0")) {
                return null;
            }
            return aXYSYCVY(context, null, str);
        }

        public MY3jR() {
        }
    }

    U080F(String str) {
        this.mErrorCode = str;
    }

    public static EnumEntries<U080F> getEntries() {
        return $ENTRIES;
    }

    public final String getMErrorCode() {
        return this.mErrorCode;
    }

    public final void setMErrorCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mErrorCode = str;
    }
}
