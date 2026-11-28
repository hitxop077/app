package Bf;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[N1vNRFSd.values().length];
            try {
                iArr[N1vNRFSd.ACTIVE_CALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N1vNRFSd.NETWORK_PROXY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N1vNRFSd.NETWORK_SECURE_WIFI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[N1vNRFSd.NETWORK_VPN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[N1vNRFSd.USB_DEBUGGING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[N1vNRFSd.DEVELOPER_OPTIONS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[N1vNRFSd.MALICIOUS_CERTIFICATE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[N1vNRFSd.ACTIVE_SCREEN_RECORDING.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[N1vNRFSd.ROOTED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[N1vNRFSd.EMULATOR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[N1vNRFSd.CL_DEVICE_CHECK.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[N1vNRFSd.ACCESSIBILITY_APP_CHECK.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[N1vNRFSd.GALLERY_SCAN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[N1vNRFSd.UNVERIFIED_MERCHANT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[N1vNRFSd.PTL.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static /* synthetic */ XbU7b eLbhX59K(W7Cnq5 w7Cnq5, N1vNRFSd n1vNRFSd, String str, String str2, List list, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str3 = null;
        }
        if ((i10 & 32) != 0) {
            str4 = null;
        }
        if ((i10 & 64) != 0) {
            str5 = null;
        }
        return w7Cnq5.aXYSYCVY(n1vNRFSd, str, str2, list, str3, str4, str5);
    }

    public final XbU7b aXYSYCVY(N1vNRFSd n1vNRFSd, String str, String str2, List list, String str3, String str4, String str5) {
        return new XbU7b(n1vNRFSd, oZ7qYn(str), str3, str4, oZ7qYn(str2), null, null, false, list, osx7Pl0E(), false, false, str5, null, null, 26624, null);
    }

    public final XbU7b dUI84(N1vNRFSd dialogType, AAnYcst aAnYcst, String str) {
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        switch (MY3jR.eszJ2B0a[dialogType.ordinal()]) {
            case 1:
                return eLbhX59K(this, N1vNRFSd.ACTIVE_CALL, "pp_active_call_header", "pp_active_call_subheader", CollectionsKt.listOf(new RFQ3AA8(oZ7qYn("pp_cta_okay_i_understand"), "template_blue", "DISMISS", null, 8, null)), "res_red_warning", "res_active_on_call", null, 64, null);
            case 2:
                return eLbhX59K(this, N1vNRFSd.NETWORK_PROXY, "pp_network_proxy_header", "pp_network_proxy_subheader", CollectionsKt.listOf(new RFQ3AA8(oZ7qYn("pp_cta_okay_i_understand"), "template_blue", "DISMISS", null, 8, null)), "res_red_warning", "res_network_proxy", null, 64, null);
            case 3:
                return eLbhX59K(this, N1vNRFSd.NETWORK_SECURE_WIFI, "pp_network_secure_wifi_header", "pp_network_secure_wifi_subheader", CollectionsKt.listOf(new RFQ3AA8(oZ7qYn("pp_cta_continue_anyway"), "template_blue", "DISMISS", null, 8, null)), "res_red_warning", "res_unsecured_wifi", null, 64, null);
            case 4:
                return eLbhX59K(this, N1vNRFSd.NETWORK_VPN, "pp_network_vpn_header", "pp_network_vpn_subheader", CollectionsKt.listOf(new RFQ3AA8(oZ7qYn("pp_cta_continue_anyway"), "template_blue", "DISMISS", null, 8, null)), "res_red_warning", "res_vpn_emulator", null, 64, null);
            case 5:
                return eLbhX59K(this, N1vNRFSd.USB_DEBUGGING, "pp_usb_debugging_header", "pp_usb_debugging_subheader", CollectionsKt.listOf(new RFQ3AA8(oZ7qYn("pp_cta_continue_anyway"), "template_blue", "DISMISS", null, 8, null)), "res_red_warning", "res_usb_debugging", null, 64, null);
            case 6:
                return eLbhX59K(this, N1vNRFSd.DEVELOPER_OPTIONS, "pp_developer_options_header", "pp_developer_options_subheader", CollectionsKt.listOf(new RFQ3AA8(oZ7qYn("pp_cta_continue_anyway"), "template_blue", "DISMISS", null, 8, null)), "res_red_warning", "res_usb_debugging", null, 64, null);
            case 7:
                return eLbhX59K(this, N1vNRFSd.MALICIOUS_CERTIFICATE, "pp_malicious_certificate_header", "pp_malicious_certificate_subheader", CollectionsKt.listOf(new RFQ3AA8(oZ7qYn("pp_cta_continue_anyway"), "template_blue", "DISMISS", null, 8, null)), "res_red_warning", "res_malicious_certificate", null, 64, null);
            case 8:
                return eLbhX59K(this, N1vNRFSd.ACTIVE_SCREEN_RECORDING, "pp_active_screen_recording_header", "pp_active_screen_recording_subheader", CollectionsKt.listOf(new RFQ3AA8(oZ7qYn("pp_cta_okay_i_understand"), "template_blue", "DISMISS", null, 8, null)), "res_red_warning", "res_screen_sharing", null, 64, null);
            case 9:
                return eLbhX59K(this, N1vNRFSd.ROOTED, "pp_rooted_header", "pp_rooted_subheader", CollectionsKt.listOf(new RFQ3AA8(oZ7qYn("pp_cta_okay_i_understand"), "template_blue", "DISMISS", null, 8, null)), "res_red_warning", "res_rooted_jailbroken", null, 64, null);
            case 10:
                return eLbhX59K(this, N1vNRFSd.EMULATOR, "pp_emulator_header", "pp_emulator_subheader", CollectionsKt.listOf(new RFQ3AA8(oZ7qYn("pp_cta_okay_i_understand"), "template_blue", "DISMISS", null, 8, null)), "res_red_warning", "res_vpn_emulator", null, 64, null);
            case 11:
                return eLbhX59K(this, N1vNRFSd.CL_DEVICE_CHECK, "pp_cl_device_check_header", "pp_cl_device_check_subheader", CollectionsKt.listOf(new RFQ3AA8(oZ7qYn("pp_cta_continue_anyway"), "template_blue", "DISMISS", null, 8, null)), "res_red_warning", "res_vpn_emulator", null, 64, null);
            case 12:
                p684wf.MY3jR mY3jR = p684wf.MY3jR.eszJ2B0a;
                if (Intrinsics.areEqual(mY3jR.aXYSYCVY("auth_acsblty", Boolean.FALSE), Boolean.TRUE) && !mY3jR.dUI84()) {
                    mY3jR.qLLw0g("Accessibility Dialog Invoked for app shield", "", str == null ? "" : str, "kmmaccessibility");
                    p684wf.MY3jR.zPJpxWz(mY3jR, null, "txn_verify_app_shield", "integritykmm", "ACCESSIBILITY_APP_CHECK", str, "shield_not_enabled", null, null, null, 449, null);
                    N1vNRFSd n1vNRFSd = N1vNRFSd.ACCESSIBILITY_APP_CHECK;
                    List listCreateListBuilder = CollectionsKt.createListBuilder();
                    listCreateListBuilder.add(new RFQ3AA8(oZ7qYn("enable_app_shield"), "template_blue", "deeplink", mY3jR.eLbhX59K("pp_know_more_url", "paytmmp://login?screen=verifyOrActivateOrSetAppLock&requestCode=5656&title=Add%20an%20extra%20layer%20of%20security&verticalName=TPAP_MONEYTRANSFER&isInvokedFromAppLockOnDemandFlow=true&appLockRequestId=5656")));
                    listCreateListBuilder.add(new RFQ3AA8(oZ7qYn("app_shield_know_more"), "template_blue_text_only", "deeplink", mY3jR.eLbhX59K("pp_know_more_url", "paytmmp://mini-app?aId=e97e4c9d1bbf460d85e3936bd57b197f&data=eyJwYXJhbXMiOiI/c2ZOYW1lPWFjY2Vzc2liaWxpdHktaGVscC1wYWdlJnRpdGxlPUFjY2Vzc2liaWxpdHkiLCJwYXRoIjoiL3YxL2luZGV4Lmh0bWwjL3NmaDVwYWdlIn0=")));
                    Unit unit = Unit.INSTANCE;
                    return aXYSYCVY(n1vNRFSd, "app_shield_accessibility_on_header", "app_shield_off_accessibility_subheader", CollectionsKt.build(listCreateListBuilder), "res_red_warning", "res_accessibility", str);
                }
                mY3jR.qLLw0g("Accessibility Dialog Invoked for txn block", "", str == null ? "" : str, "kmmaccessibility");
                p684wf.MY3jR.zPJpxWz(mY3jR, null, "txn_blocked", "integritykmm", "ACCESSIBILITY_APP_CHECK", str, mY3jR.dUI84() ? "version_blocked" : "", null, null, null, 449, null);
                N1vNRFSd n1vNRFSd2 = N1vNRFSd.ACCESSIBILITY_APP_CHECK;
                List listCreateListBuilder2 = CollectionsKt.createListBuilder();
                String strZDWsfFRp = p684wf.MY3jR.zDWsfFRp(mY3jR, "pp_help_url", null, 2, null);
                if (strZDWsfFRp != null) {
                    String str2 = StringsKt.isBlank(strZDWsfFRp) ? null : strZDWsfFRp;
                    if (str2 != null) {
                        listCreateListBuilder2.add(new RFQ3AA8(oZ7qYn("mt_pp_know_more"), "template_blue", "deeplink", str2));
                    }
                }
                listCreateListBuilder2.add(new RFQ3AA8(oZ7qYn("pp_cta_okay_i_understand"), "template_blue_text_only", "DISMISS", null, 8, null));
                Unit unit2 = Unit.INSTANCE;
                return aXYSYCVY(n1vNRFSd2, "pp_accessibility_header", "pp_accessibility_subheader", CollectionsKt.build(listCreateListBuilder2), "res_red_warning", "res_accessibility", str);
            case 13:
                return eszJ2B0a();
            case 14:
                return ivfTYNl();
            case 15:
                XbU7b xbU7bZDWsfFRp = zDWsfFRp(aAnYcst);
                if (xbU7bZDWsfFRp != null) {
                    return xbU7bZDWsfFRp;
                }
                throw new NotImplementedError("An operation is not implemented: PTL not yet implemented");
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final XbU7b eszJ2B0a() {
        return new XbU7b(N1vNRFSd.GALLERY_SCAN, oZ7qYn("pp_gallery_scan_header"), "res_red_warning", "res_gallery_scan", oZ7qYn("pp_gallery_scan_subheader"), null, oZ7qYn("pp_dont_show_this_message_again"), false, CollectionsKt.listOf(new RFQ3AA8(oZ7qYn("pp_cta_continue_anyway"), "template_blue", "DISMISS", null, 8, null)), osx7Pl0E(), false, true, null, null, null, 28672, null);
    }

    public final XbU7b ivfTYNl() {
        return new XbU7b(N1vNRFSd.UNVERIFIED_MERCHANT, oZ7qYn("pp_unverified_merchant_header"), "res_red_warning", "res_collect_merchant", oZ7qYn("pp_unverified_merchant_subheader"), null, oZ7qYn("pp_dont_show_this_message_again"), false, CollectionsKt.listOf(new RFQ3AA8(oZ7qYn("pp_cta_continue_anyway"), "template_blue", "DISMISS", null, 8, null)), osx7Pl0E(), false, true, null, null, null, 28672, null);
    }

    public final String oZ7qYn(String str) {
        String strQ1ORKN = p684wf.MY3jR.eszJ2B0a.q1ORKN(str, new Object[0]);
        return (strQ1ORKN == null || Intrinsics.areEqual(strQ1ORKN, str)) ? LNd998w.eszJ2B0a.eszJ2B0a(str) : strQ1ORKN;
    }

    public final String osx7Pl0E() {
        return p684wf.MY3jR.eszJ2B0a.eLbhX59K("paytm_protect_anim_url", null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005b, code lost:
    
        if (r2.equals("NPCI_DEVICE_SUPPORTED_CHECK") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a0, code lost:
    
        if (r2.equals("CL_DEVICE_CHECK") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a3, code lost:
    
        r2 = Bf.N1vNRFSd.CL_DEVICE_CHECK;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final Bf.XbU7b rjljd6i(java.lang.String r2, java.lang.String r3, boolean r4) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Bf.W7Cnq5.rjljd6i(java.lang.String, java.lang.String, boolean):Bf.XbU7b");
    }

    public final XbU7b zDWsfFRp(AAnYcst aAnYcst) {
        return null;
    }
}
