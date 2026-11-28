package xu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class LNd998w {
    public static String eszJ2B0a(Integer num) {
        String str;
        if (num != null && num.intValue() == 215) {
            str = "AppBlockListing";
        } else if (num != null && num.intValue() == 12) {
            str = "detectScreenMirroring";
        } else if (num != null && num.intValue() == 1089) {
            str = "detectTvScreenMirroring";
        } else if (num != null && num.intValue() == 44) {
            str = "isAnyInstalledAppHaveAccessibilityPermission";
        } else {
            str = (num != null && num.intValue() == 35) ? "isAdminPermissionEnable" : null;
        }
        if (str == null) {
            str = "isHookingAppInstalled";
            if ((num == null || num.intValue() != 6) && (num == null || num.intValue() != 1025)) {
                str = (num != null && num.intValue() == 1103) ? "i4cServerConfig" : null;
            }
            if (str == null) {
                str = "harmfulapplicationdetectionblock";
                if ((num == null || num.intValue() != 1032) && (num == null || num.intValue() != 1075)) {
                    str = "harmfulapplicationdetectionwarning";
                    if ((num == null || num.intValue() != 1033) && (num == null || num.intValue() != 1076)) {
                        str = "harmfulapplicationdetectionlog";
                        if ((num == null || num.intValue() != 1031) && (num == null || num.intValue() != 1074)) {
                            str = null;
                        }
                    }
                }
                if (str == null) {
                    if (num != null && num.intValue() == 1037) {
                        str = "getSendSMSAppList";
                    } else if (num != null && num.intValue() == 1077) {
                        str = "getSendSMSAppListV2";
                    } else if (num != null && num.intValue() == 1040) {
                        str = "getSendSMSNoConfirmationAppList";
                    } else if (num != null && num.intValue() == 1039) {
                        str = "getBroadcastSMSAppList";
                    } else {
                        str = (num != null && num.intValue() == 1041) ? "getCallPhonePermissionAppList" : null;
                    }
                    if (str == null) {
                        if (num != null && num.intValue() == 1038) {
                            return "getHiddenAppList";
                        }
                        if (num != null && num.intValue() == 1061) {
                            return "getFakeAppSignVerifiedList";
                        }
                        if (num != null && num.intValue() == 1084) {
                            return "isMaliciousApp";
                        }
                        return null;
                    }
                }
            }
        }
        return str;
    }
}
