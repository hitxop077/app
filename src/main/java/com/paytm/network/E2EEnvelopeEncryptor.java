package com.paytm.network;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/paytm/network/E2EEnvelopeEncryptor;", "", "<init>", "()V", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class E2EEnvelopeEncryptor {
    private static final int B64_PREVIEW_HEAD = 20;
    private static final int B64_PREVIEW_TAIL = 8;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final byte DFP_ENC_FORMAT_VERSION = 5;
    public static final int E2E_DECRYPTION_FAILED_CODE = -777;
    public static final String E2E_DECRYPTION_FAILED_MESSAGE = "E2E response decryption failed";
    public static final int E2E_ENCRYPTION_FAILED_CODE = -776;
    public static final String E2E_ENCRYPTION_FAILED_MESSAGE = "E2E request encryption failed";
    public static final String E2E_TAG = "E2E_FLOW";
    public static final String INNER_ATS_TOKEN_KEY = "atsToken";
    public static final String INNER_DFP_ENC_KEY = "dfpEnc";
    public static final String INNER_DFP_KEY = "dfp";
    public static final String INNER_INTEGRITY_DATA_KEY = "integrityData";
    public static final String INNER_NONCE_KEY = "nonce";
    public static final String INNER_REQUEST_METHOD_KEY = "requestMethod";
    public static final String INNER_REQUEST_PATH_KEY = "requestPath";
    public static final String INNER_SIGNED_HEADERS_KEY = "signedHeaders";
    public static final String INNER_TIMESTAMP_KEY = "timestamp";
    public static final String INNER_TIME_SRC_KEY = "timeSrc";
    private static final int LOGCAT_MAX_LINE = 3900;
    private static final int LOG_MAX_CHARS = 480;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0005H\u0007J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0007J\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0013X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/paytm/network/E2EEnvelopeEncryptor$Companion;", "", "<init>", "()V", "E2E_TAG", "", "INNER_INTEGRITY_DATA_KEY", "INNER_ATS_TOKEN_KEY", "INNER_SIGNED_HEADERS_KEY", "INNER_DFP_KEY", "INNER_DFP_ENC_KEY", "DFP_ENC_FORMAT_VERSION", "", "INNER_NONCE_KEY", "INNER_TIMESTAMP_KEY", "INNER_TIME_SRC_KEY", "INNER_REQUEST_METHOD_KEY", "INNER_REQUEST_PATH_KEY", "E2E_DECRYPTION_FAILED_CODE", "", "E2E_DECRYPTION_FAILED_MESSAGE", "E2E_ENCRYPTION_FAILED_CODE", "E2E_ENCRYPTION_FAILED_MESSAGE", "LOG_MAX_CHARS", "B64_PREVIEW_HEAD", "B64_PREVIEW_TAIL", "LOGCAT_MAX_LINE", "truncateForLog", "value", "previewBase64", "b64", "logFullPayload", "", "prefix", "payload", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final void logFullPayload(String prefix, String payload) {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(payload, "payload");
            if ((prefix + payload).length() <= E2EEnvelopeEncryptor.LOGCAT_MAX_LINE) {
                return;
            }
            int length = 3884 - prefix.length();
            if (length <= 0) {
                truncateForLog(payload);
                return;
            }
            int length2 = ((payload.length() + length) - 1) / length;
            int i10 = 0;
            while (i10 < payload.length()) {
                int iMin = Math.min(i10 + length, payload.length());
                Intrinsics.checkNotNullExpressionValue(payload.substring(i10, iMin), "substring(...)");
                i10 = iMin;
            }
        }

        @JvmStatic
        public final String previewBase64(String b64) {
            Intrinsics.checkNotNullParameter(b64, "b64");
            if (b64.length() <= 31) {
                return b64;
            }
            return StringsKt.take(b64, 20) + "…" + StringsKt.takeLast(b64, 8) + " (" + b64.length() + " b64 chars)";
        }

        @JvmStatic
        public final String truncateForLog(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (value.length() <= 480) {
                return value;
            }
            return StringsKt.take(value, 480) + "...[+" + (value.length() - 480) + " chars]";
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final void logFullPayload(String str, String str2) {
        INSTANCE.logFullPayload(str, str2);
    }

    @JvmStatic
    public static final String previewBase64(String str) {
        return INSTANCE.previewBase64(str);
    }

    @JvmStatic
    public static final String truncateForLog(String str) {
        return INSTANCE.truncateForLog(str);
    }
}
