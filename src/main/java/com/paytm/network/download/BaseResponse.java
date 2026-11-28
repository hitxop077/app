package com.paytm.network.download;

import com.paytm.network.utils.CommonRequestUtils;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/network/download/BaseResponse;", "", "<init>", "()V", "FileDownloadError", "FileDownloadResponse", "Lcom/paytm/network/download/BaseResponse$FileDownloadError;", "Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseResponse {

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/paytm/network/download/BaseResponse$FileDownloadError;", "Lcom/paytm/network/download/BaseResponse;", "Ljava/io/Serializable;", "errorType", "Lcom/paytm/network/download/ErrorType;", "extraMessage", "", "networkDownloadResponse", "Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "<init>", "(Lcom/paytm/network/download/ErrorType;Ljava/lang/String;Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;)V", "getErrorType", "()Lcom/paytm/network/download/ErrorType;", "getExtraMessage", "()Ljava/lang/String;", "getNetworkDownloadResponse", "()Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FileDownloadError extends BaseResponse implements Serializable {
        private final ErrorType errorType;
        private final String extraMessage;
        private final FileDownloadResponse networkDownloadResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileDownloadError(ErrorType errorType, String extraMessage, FileDownloadResponse networkDownloadResponse) {
            super(null);
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            Intrinsics.checkNotNullParameter(extraMessage, "extraMessage");
            Intrinsics.checkNotNullParameter(networkDownloadResponse, "networkDownloadResponse");
            this.errorType = errorType;
            this.extraMessage = extraMessage;
            this.networkDownloadResponse = networkDownloadResponse;
        }

        public static /* synthetic */ FileDownloadError copy$default(FileDownloadError fileDownloadError, ErrorType errorType, String str, FileDownloadResponse fileDownloadResponse, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                errorType = fileDownloadError.errorType;
            }
            if ((i10 & 2) != 0) {
                str = fileDownloadError.extraMessage;
            }
            if ((i10 & 4) != 0) {
                fileDownloadResponse = fileDownloadError.networkDownloadResponse;
            }
            return fileDownloadError.copy(errorType, str, fileDownloadResponse);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ErrorType getErrorType() {
            return this.errorType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getExtraMessage() {
            return this.extraMessage;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final FileDownloadResponse getNetworkDownloadResponse() {
            return this.networkDownloadResponse;
        }

        public final FileDownloadError copy(ErrorType errorType, String extraMessage, FileDownloadResponse networkDownloadResponse) {
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            Intrinsics.checkNotNullParameter(extraMessage, "extraMessage");
            Intrinsics.checkNotNullParameter(networkDownloadResponse, "networkDownloadResponse");
            return new FileDownloadError(errorType, extraMessage, networkDownloadResponse);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FileDownloadError)) {
                return false;
            }
            FileDownloadError fileDownloadError = (FileDownloadError) other;
            return this.errorType == fileDownloadError.errorType && Intrinsics.areEqual(this.extraMessage, fileDownloadError.extraMessage) && Intrinsics.areEqual(this.networkDownloadResponse, fileDownloadError.networkDownloadResponse);
        }

        public final ErrorType getErrorType() {
            return this.errorType;
        }

        public final String getExtraMessage() {
            return this.extraMessage;
        }

        public final FileDownloadResponse getNetworkDownloadResponse() {
            return this.networkDownloadResponse;
        }

        public int hashCode() {
            return this.networkDownloadResponse.hashCode() + ((this.extraMessage.hashCode() + (this.errorType.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "FileDownloadError(errorType=" + this.errorType + ", extraMessage=" + this.extraMessage + ", networkDownloadResponse=" + this.networkDownloadResponse + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B)\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u0016\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0002\b\u0019J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010H\u0001¢\u0006\u0002\b\u001dJ\u0015\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u001fJ\u0015\u0010 \u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b!J\u0006\u0010\"\u001a\u00020\u0013J\u0015\u0010#\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0000¢\u0006\u0002\b$J\u0006\u0010%\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010&\u001a\u00020\u0007J\t\u0010'\u001a\u00020\u0004HÆ\u0003J\u001b\u0010(\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006HÆ\u0003J/\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006HÆ\u0001J\u0013\u0010*\u001a\u00020\u00152\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020\u0004HÖ\u0001J\t\u0010.\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "Lcom/paytm/network/download/BaseResponse;", "Ljava/io/Serializable;", "statusCode", "", "headers", "", "", "", "<init>", "(ILjava/util/Map;)V", "getStatusCode", "()I", "getHeaders", "()Ljava/util/Map;", "responseBytes", "", "responseDesPath", "totalTime", "", "isCached", "", "getContentLength", "()Ljava/lang/Long;", "getResponseByteArray", "getResponseByteArray$networkmodule_release", "setResponseByteArray", "", "response", "setResponseByteArray$networkmodule_release", "setResponseDestinationPath", "setResponseDestinationPath$networkmodule_release", "setResponseTime", "setResponseTime$networkmodule_release", "getTotalTime", "setCached", "setCached$networkmodule_release", "getMaxAge", "getFileDestinationPath", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "Companion", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FileDownloadResponse extends BaseResponse implements Serializable {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Map<String, List<String>> headers;
        private boolean isCached;
        private byte[] responseBytes;
        private String responseDesPath;
        private final int statusCode;
        private long totalTime;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/network/download/BaseResponse$FileDownloadResponse$Companion;", "", "<init>", "()V", "getFileDownloadResponse", "Lcom/paytm/network/download/BaseResponse$FileDownloadResponse;", "response", "Lorg/chromium/net/UrlResponseInfo;", "networkmodule_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final FileDownloadResponse getFileDownloadResponse(UrlResponseInfo response) {
                Intrinsics.checkNotNullParameter(response, "response");
                int httpStatusCode = response.getHttpStatusCode();
                Map<String, List<String>> allHeaders = response.getAllHeaders();
                Intrinsics.checkNotNullExpressionValue(allHeaders, "getAllHeaders(...)");
                return new FileDownloadResponse(httpStatusCode, allHeaders);
            }

            private Companion() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public FileDownloadResponse(int i10, Map<String, ? extends List<String>> headers) {
            super(null);
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.statusCode = i10;
            this.headers = headers;
            this.responseDesPath = "";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FileDownloadResponse copy$default(FileDownloadResponse fileDownloadResponse, int i10, Map map, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = fileDownloadResponse.statusCode;
            }
            if ((i11 & 2) != 0) {
                map = fileDownloadResponse.headers;
            }
            return fileDownloadResponse.copy(i10, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStatusCode() {
            return this.statusCode;
        }

        public final Map<String, List<String>> component2() {
            return this.headers;
        }

        public final FileDownloadResponse copy(int statusCode, Map<String, ? extends List<String>> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            return new FileDownloadResponse(statusCode, headers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FileDownloadResponse)) {
                return false;
            }
            FileDownloadResponse fileDownloadResponse = (FileDownloadResponse) other;
            return this.statusCode == fileDownloadResponse.statusCode && Intrinsics.areEqual(this.headers, fileDownloadResponse.headers);
        }

        public final Long getContentLength() {
            String str;
            List<String> list = this.headers.get("Content-Length");
            if (list == null) {
                Map<String, List<String>> map = this.headers;
                String lowerCase = "Content-Length".toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                list = map.get(lowerCase);
            }
            if (list == null || (str = list.get(0)) == null) {
                return null;
            }
            return StringsKt.toLongOrNull(str);
        }

        /* JADX INFO: renamed from: getFileDestinationPath, reason: from getter */
        public final String getResponseDesPath() {
            return this.responseDesPath;
        }

        public final Map<String, List<String>> getHeaders() {
            return this.headers;
        }

        public final byte[] getResponseByteArray$networkmodule_release() {
            byte[] bArr = this.responseBytes;
            if (bArr != null) {
                return bArr;
            }
            return null;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }

        public final long getTotalTime() {
            return this.totalTime;
        }

        public int hashCode() {
            return this.headers.hashCode() + (Integer.hashCode(this.statusCode) * 31);
        }

        /* JADX INFO: renamed from: isCached, reason: from getter */
        public final boolean getIsCached() {
            return this.isCached;
        }

        public final void setCached$networkmodule_release(boolean isCached) {
            this.isCached = isCached;
        }

        public final void setResponseByteArray$networkmodule_release(byte[] response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.responseBytes = response;
        }

        public final void setResponseDestinationPath$networkmodule_release(String responseDesPath) {
            Intrinsics.checkNotNullParameter(responseDesPath, "responseDesPath");
            this.responseDesPath = responseDesPath;
        }

        public final void setResponseTime$networkmodule_release(long totalTime) {
            this.totalTime = totalTime;
        }

        public String toString() {
            return "FileDownloadResponse(statusCode=" + this.statusCode + ", headers=" + this.headers + ")";
        }

        public final long getMaxAge() {
            String str;
            List<String> list = this.headers.get(CommonRequestUtils.CACHE_CONTROL_HEADER);
            if (list == null || (str = list.get(0)) == null) {
                return 0L;
            }
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                List listSplit$default2 = StringsKt.split$default((CharSequence) obj, new String[]{aOrlEQzSQza.RYqkwtRu}, false, 0, 6, (Object) null);
                if (listSplit$default2.size() == 2) {
                    String str2 = (String) listSplit$default2.get(0);
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                    String lowerCase = str2.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (Intrinsics.areEqual(lowerCase, "max-age")) {
                        try {
                            return Long.parseLong((String) listSplit$default2.get(1));
                        } catch (NumberFormatException unused) {
                            return FileDownloadManager.INSTANCE.getFileExpiryTime();
                        }
                    }
                }
            }
            return FileDownloadManager.INSTANCE.getFileExpiryTime();
        }
    }

    public /* synthetic */ BaseResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private BaseResponse() {
    }
}
