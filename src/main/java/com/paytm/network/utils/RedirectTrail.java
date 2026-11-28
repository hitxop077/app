package com.paytm.network.utils;

import java.net.URI;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006J\"\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\rJ\u0006\u0010\u0017\u001a\u00020\u0006R\u001e\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/paytm/network/utils/RedirectTrail;", "", "<init>", "()V", "hops", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "lastTarget", "finalSegment", "record", "", "statusCode", "", "fromUrl", "setLastTarget", "url", "recordFinal", "fallbackUrl", "message", "isEmpty", "", "count", "serialize", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RedirectTrail {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int MAX_HOPS = 10;
    public static final int MAX_MESSAGE_LEN = 120;
    public static final int MAX_SERIALIZED_LEN = 1024;
    private String finalSegment;
    private final ArrayList<String> hops = new ArrayList<>();
    private String lastTarget;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007J\u0012\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0007J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/paytm/network/utils/RedirectTrail$Companion;", "", "<init>", "()V", "MAX_HOPS", "", "MAX_SERIALIZED_LEN", "MAX_MESSAGE_LEN", "sanitizeMessage", "", "message", "redact", "url", "stripQueryAndFragment", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String stripQueryAndFragment(String url) {
            int length = url.length();
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) url, '?', 0, false, 6, (Object) null);
            if (iIndexOf$default >= 0 && iIndexOf$default < length) {
                length = iIndexOf$default;
            }
            int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) url, '#', 0, false, 6, (Object) null);
            if (iIndexOf$default2 >= 0 && iIndexOf$default2 < length) {
                length = iIndexOf$default2;
            }
            String strSubstring = url.substring(0, length);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        @JvmStatic
        public final String redact(String url) {
            String str = "";
            if (url == null || url.length() == 0) {
                return "";
            }
            try {
                URI uri = new URI(url);
                String host = uri.getHost();
                if (host != null && host.length() != 0) {
                    String scheme = uri.getScheme();
                    String rawPath = uri.getRawPath();
                    if (rawPath != null) {
                        str = rawPath;
                    }
                    StringBuilder sb2 = new StringBuilder();
                    if (scheme != null && scheme.length() != 0) {
                        sb2.append(scheme);
                        sb2.append("://");
                    }
                    sb2.append(host);
                    sb2.append(str);
                    return sb2.toString();
                }
                return stripQueryAndFragment(url);
            } catch (Exception unused) {
                return stripQueryAndFragment(url);
            }
        }

        @JvmStatic
        public final String sanitizeMessage(String message) {
            if (message == null || message.length() == 0) {
                return "";
            }
            String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.trim((CharSequence) message).toString(), '\n', ' ', false, 4, (Object) null), '\r', ' ', false, 4, (Object) null), '|', '/', false, 4, (Object) null), Typography.greater, ')', false, 4, (Object) null);
            if (strReplace$default.length() <= 120) {
                return strReplace$default;
            }
            String strSubstring = strReplace$default.substring(0, 120);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring + "…";
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final String redact(String str) {
        return INSTANCE.redact(str);
    }

    @JvmStatic
    public static final String sanitizeMessage(String str) {
        return INSTANCE.sanitizeMessage(str);
    }

    public final synchronized int count() {
        return this.hops.size();
    }

    public final synchronized boolean isEmpty() {
        return this.hops.isEmpty();
    }

    public final synchronized void record(int statusCode, String fromUrl) {
        if (this.hops.size() >= 10) {
            return;
        }
        this.hops.add(statusCode + "|" + INSTANCE.redact(fromUrl));
    }

    public final synchronized void recordFinal(int statusCode, String fallbackUrl, String message) {
        try {
            String strRedact = this.lastTarget;
            if (strRedact == null) {
                strRedact = INSTANCE.redact(fallbackUrl);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(statusCode);
            sb2.append('|');
            sb2.append(strRedact);
            String strSanitizeMessage = INSTANCE.sanitizeMessage(message);
            if (strSanitizeMessage.length() > 0) {
                sb2.append('|');
                sb2.append(strSanitizeMessage);
            }
            this.finalSegment = sb2.toString();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized String serialize() {
        try {
            StringBuilder sb2 = new StringBuilder();
            int size = this.hops.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (i10 > 0) {
                    sb2.append(Typography.greater);
                }
                sb2.append(this.hops.get(i10));
            }
            String str = this.finalSegment;
            if (str != null) {
                if (sb2.length() > 0) {
                    sb2.append(Typography.greater);
                }
                sb2.append(str);
            }
            if (sb2.length() <= 1024) {
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            return sb2.substring(0, MAX_SERIALIZED_LEN) + "…";
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void setLastTarget(String url) {
        if (url != null) {
            if (url.length() != 0) {
                this.lastTarget = INSTANCE.redact(url);
            }
        }
    }
}
