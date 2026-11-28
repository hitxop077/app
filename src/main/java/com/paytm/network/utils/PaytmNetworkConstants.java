package com.paytm.network.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0018\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/paytm/network/utils/PaytmNetworkConstants;", "", "<init>", "()V", "FLOW_NAME", "", "DECOMPRESSION_TIME", "DECOMPRESSED_SIZE", "SCREEN_NAME", "SUB_VERTICAL_NAME", "RETRY_COUNT", "PREVIOUS_ERROR_CODE", "SSL_PINS", "HOME_SETTLED", "X_APP_RID", "SERVER_RESPONSE_TIME_HEADER_KEY", "SIM_SUBSCRIPTION_HEADER_KEY", "DEB_STATUS_HEADER_KEY", "NETWORK_LIBRARY_USED", "PROTOCOL_USED", "NETWORK_REQUEST_TYPE", "DOWNLOAD_MANAGER", "EXTRA_LOGGING_ENABLED", "IS_REQUEST_SENT", "WAS_REQUEST_SENT_EVER_TRUE", "CUSTOM_DNS_RESOLVER", "CUSTOM_DNS_ATTEMPT_INDEX", "DEFAULT_DNS_RESOLVER_TAG", "REDIRECT_CHAIN", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmNetworkConstants {
    public static final String CUSTOM_DNS_ATTEMPT_INDEX = "customDnsAttemptIndex";
    public static final String CUSTOM_DNS_RESOLVER = "customDnsResolver";
    public static final String DEB_STATUS_HEADER_KEY = "x-deb-status";
    public static final String DECOMPRESSED_SIZE = "decompressedSize";
    public static final String DECOMPRESSION_TIME = "decompressionTime";
    public static final String DEFAULT_DNS_RESOLVER_TAG = "system";
    public static final String DOWNLOAD_MANAGER = "download_manager";
    public static final String EXTRA_LOGGING_ENABLED = "extra_logging_enabled";
    public static final String FLOW_NAME = "flowName";
    public static final String HOME_SETTLED = "homeSettled";
    public static final PaytmNetworkConstants INSTANCE = new PaytmNetworkConstants();
    public static final String IS_REQUEST_SENT = "isRequestSent";
    public static final String NETWORK_LIBRARY_USED = "network_library_name";
    public static final String NETWORK_REQUEST_TYPE = "network-request_type";
    public static final String PREVIOUS_ERROR_CODE = "cv3";
    public static final String PROTOCOL_USED = "protocol";
    public static final String REDIRECT_CHAIN = "redirectChain";
    public static final String RETRY_COUNT = "retryCount";
    public static final String SCREEN_NAME = "screen_name";
    public static final String SERVER_RESPONSE_TIME_HEADER_KEY = "x-get-server-response-time";
    public static final String SIM_SUBSCRIPTION_HEADER_KEY = "x-sim-sub-id";
    public static final String SSL_PINS = "sslPins";
    public static final String SUB_VERTICAL_NAME = "subVerticalName";
    public static final String WAS_REQUEST_SENT_EVER_TRUE = "wasRequestSentEverTrue";
    public static final String X_APP_RID = "x-app-rid";

    private PaytmNetworkConstants() {
    }
}
