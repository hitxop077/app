package Bf;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:142:0x017b A[RETURN] */
    public final String eszJ2B0a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key) {
            case "pp_network_vpn_header":
                return "VPN connection detected";
            case "pp_usb_debugging_header":
                return "USB Debugging is enabled";
            case "pp_unverified_merchant_subheader":
                return "Entering your PIN deducts money. No PIN needed to receive.";
            case "pp_developer_options_subheader":
                return "Please disable developer options to proceed safely";
            case "pp_dont_show_this_message_again":
                return "Don’t show this message again";
            case "pp_network_proxy_subheader":
                return "Please disable any proxy settings before proceeding";
            case "pp_developer_options_header":
                return "Developer options are enabled";
            case "mt_pp_know_more":
                return "Know More";
            case "pp_gallery_scan_subheader":
                return "You do not need to enter your UPI PIN to receive money. Entering your PIN means you are paying money.";
            case "pp_malicious_certificate_subheader":
                return "Please remove the suspicious certificate from your device to proceed safely";
            case "pp_network_vpn_subheader":
                return "Please disconnect from the VPN to proceed securely";
            case "pp_cl_device_check_subheader":
                return "Please reset your device to factory settings to continue safely";
            case "pp_active_call_subheader":
                return "Entering your PIN deducts money. No PIN needed to receive.";
            case "pp_network_secure_wifi_header":
                return "Unsecured Wi-Fi detected";
            case "pp_cl_device_check_header":
                return "Device security check failed";
            case "pp_active_call_header":
                return "You are on a call";
            case "pp_malicious_certificate_header":
                return "Unverified certificate found";
            case "pp_emulator_header":
                return "Device security check failed";
            case "pp_gallery_scan_header":
                return "Entering your PIN deducts money. No PIN needed to receive.";
            case "pp_cta_okay_i_understand":
                return "Okay, I understand";
            case "pp_usb_debugging_subheader":
                return "Please disable developer options to proceed safely";
            case "pp_cta_continue_anyway":
                return "Proceed to Pay";
            case "pp_active_screen_recording_header":
                return "Screen recording detected";
            case "pp_active_screen_recording_subheader":
                return "Turn off screen sharing. It can be used to steal your money.";
            case "pp_unverified_merchant_header":
                return "Payment request from an unverified merchant";
            case "pp_rooted_header":
                return "Device security check failed";
            case "pp_emulator_subheader":
                return "Please restore your phone to the manufacturer's official firmware to continue";
            case "pp_rooted_subheader":
                return "Please restore your phone to the manufacturer's official firmware to continue";
            case "pp_network_secure_wifi_subheader":
                return "Please switch to a secure Wi-Fi connection to continue";
            case "pp_network_proxy_header":
                return "Proxy network in use";
            default:
                return key;
        }
    }
}
