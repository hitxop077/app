package Z3;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: renamed from: Z3.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0018"}, d2 = {"LZ3/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "LZ3/MY3jR$MY3jR;", ScanNPayPaymentsConstants.BODY, "<init>", "(LZ3/MY3jR$MY3jR;)V", "component1", "()LZ3/MY3jR$MY3jR;", "copy", "(LZ3/MY3jR$MY3jR;)LZ3/MY3jR;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LZ3/MY3jR$MY3jR;", "getBody", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QRInfoResponse extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private final Body body;

    /* JADX INFO: renamed from: Z3.MY3jR$MY3jR, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0018"}, d2 = {"LZ3/MY3jR$MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "LZ3/MY3jR$MY3jR$MY3jR;", "qrInfo", "<init>", "(LZ3/MY3jR$MY3jR$MY3jR;)V", "component1", "()LZ3/MY3jR$MY3jR$MY3jR;", "copy", "(LZ3/MY3jR$MY3jR$MY3jR;)LZ3/MY3jR$MY3jR;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "LZ3/MY3jR$MY3jR$MY3jR;", "getQrInfo", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Body extends IJRPaytmDataModel {
        public static final int $stable = 0;

        @SerializedName("qrInfo")
        private final QRInfo qrInfo;

        /* JADX INFO: renamed from: Z3.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001f"}, d2 = {"LZ3/MY3jR$MY3jR$MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "statusCode", "statusMessage", "LZ3/MY3jR$MY3jR$MY3jR$MY3jR;", "response", "<init>", "(Ljava/lang/String;Ljava/lang/String;LZ3/MY3jR$MY3jR$MY3jR$MY3jR;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()LZ3/MY3jR$MY3jR$MY3jR$MY3jR;", "copy", "(Ljava/lang/String;Ljava/lang/String;LZ3/MY3jR$MY3jR$MY3jR$MY3jR;)LZ3/MY3jR$MY3jR$MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatusCode", "getStatusMessage", "LZ3/MY3jR$MY3jR$MY3jR$MY3jR;", "getResponse", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class QRInfo extends IJRPaytmDataModel {
            public static final int $stable = 0;

            @SerializedName("response")
            private final Response response;

            @SerializedName("statusCode")
            private final String statusCode;

            @SerializedName("statusMessage")
            private final String statusMessage;

            /* JADX INFO: renamed from: Z3.MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name and from toString */
            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001eB%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001f"}, d2 = {"LZ3/MY3jR$MY3jR$MY3jR$MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "service", "qrCodeId", "LZ3/MY3jR$MY3jR$MY3jR$MY3jR$MY3jR;", "extendedInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;LZ3/MY3jR$MY3jR$MY3jR$MY3jR$MY3jR;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()LZ3/MY3jR$MY3jR$MY3jR$MY3jR$MY3jR;", "copy", "(Ljava/lang/String;Ljava/lang/String;LZ3/MY3jR$MY3jR$MY3jR$MY3jR$MY3jR;)LZ3/MY3jR$MY3jR$MY3jR$MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getService", "getQrCodeId", "LZ3/MY3jR$MY3jR$MY3jR$MY3jR$MY3jR;", "getExtendedInfo", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final /* data */ class Response extends IJRPaytmDataModel {
                public static final int $stable = 0;

                @SerializedName("extendedInfo")
                private final ExtendedInfo extendedInfo;

                @SerializedName("qrCodeId")
                private final String qrCodeId;

                @SerializedName("service")
                private final String service;

                /* JADX INFO: renamed from: Z3.MY3jR$MY3jR$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name and from toString */
                /* JADX INFO: compiled from: Obfuscated */
                @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004¨\u0006\u000f"}, d2 = {"LZ3/MY3jR$MY3jR$MY3jR$MY3jR$MY3jR;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "eszJ2B0a", "Ljava/lang/String;", "deeplink", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public static final /* data */ class ExtendedInfo {

                    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata and from toString */
                    @SerializedName("deepLink")
                    private final String deeplink;

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        return (other instanceof ExtendedInfo) && Intrinsics.areEqual(this.deeplink, ((ExtendedInfo) other).deeplink);
                    }

                    /* JADX INFO: renamed from: eszJ2B0a, reason: from getter */
                    public final String getDeeplink() {
                        return this.deeplink;
                    }

                    public int hashCode() {
                        String str = this.deeplink;
                        if (str == null) {
                            return 0;
                        }
                        return str.hashCode();
                    }

                    public String toString() {
                        return "ExtendedInfo(deeplink=" + this.deeplink + ")";
                    }
                }

                public Response(String str, String str2, ExtendedInfo extendedInfo) {
                    this.service = str;
                    this.qrCodeId = str2;
                    this.extendedInfo = extendedInfo;
                }

                public static /* synthetic */ Response copy$default(Response response, String str, String str2, ExtendedInfo extendedInfo, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        str = response.service;
                    }
                    if ((i10 & 2) != 0) {
                        str2 = response.qrCodeId;
                    }
                    if ((i10 & 4) != 0) {
                        extendedInfo = response.extendedInfo;
                    }
                    return response.copy(str, str2, extendedInfo);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getService() {
                    return this.service;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getQrCodeId() {
                    return this.qrCodeId;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final ExtendedInfo getExtendedInfo() {
                    return this.extendedInfo;
                }

                public final Response copy(String service, String qrCodeId, ExtendedInfo extendedInfo) {
                    return new Response(service, qrCodeId, extendedInfo);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Response)) {
                        return false;
                    }
                    Response response = (Response) other;
                    return Intrinsics.areEqual(this.service, response.service) && Intrinsics.areEqual(this.qrCodeId, response.qrCodeId) && Intrinsics.areEqual(this.extendedInfo, response.extendedInfo);
                }

                public final ExtendedInfo getExtendedInfo() {
                    return this.extendedInfo;
                }

                public final String getQrCodeId() {
                    return this.qrCodeId;
                }

                public final String getService() {
                    return this.service;
                }

                public int hashCode() {
                    String str = this.service;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.qrCodeId;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    ExtendedInfo extendedInfo = this.extendedInfo;
                    return iHashCode2 + (extendedInfo != null ? extendedInfo.hashCode() : 0);
                }

                public String toString() {
                    return "Response(service=" + this.service + ", qrCodeId=" + this.qrCodeId + ", extendedInfo=" + this.extendedInfo + ")";
                }
            }

            public QRInfo(String str, String str2, Response response) {
                this.statusCode = str;
                this.statusMessage = str2;
                this.response = response;
            }

            public static /* synthetic */ QRInfo copy$default(QRInfo qRInfo, String str, String str2, Response response, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = qRInfo.statusCode;
                }
                if ((i10 & 2) != 0) {
                    str2 = qRInfo.statusMessage;
                }
                if ((i10 & 4) != 0) {
                    response = qRInfo.response;
                }
                return qRInfo.copy(str, str2, response);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getStatusCode() {
                return this.statusCode;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getStatusMessage() {
                return this.statusMessage;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Response getResponse() {
                return this.response;
            }

            public final QRInfo copy(String statusCode, String statusMessage, Response response) {
                return new QRInfo(statusCode, statusMessage, response);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof QRInfo)) {
                    return false;
                }
                QRInfo qRInfo = (QRInfo) other;
                return Intrinsics.areEqual(this.statusCode, qRInfo.statusCode) && Intrinsics.areEqual(this.statusMessage, qRInfo.statusMessage) && Intrinsics.areEqual(this.response, qRInfo.response);
            }

            public final Response getResponse() {
                return this.response;
            }

            public final String getStatusCode() {
                return this.statusCode;
            }

            public final String getStatusMessage() {
                return this.statusMessage;
            }

            public int hashCode() {
                String str = this.statusCode;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.statusMessage;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                Response response = this.response;
                return iHashCode2 + (response != null ? response.hashCode() : 0);
            }

            public String toString() {
                return "QRInfo(statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ", response=" + this.response + ")";
            }
        }

        public Body(QRInfo qRInfo) {
            this.qrInfo = qRInfo;
        }

        public static /* synthetic */ Body copy$default(Body body, QRInfo qRInfo, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                qRInfo = body.qrInfo;
            }
            return body.copy(qRInfo);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QRInfo getQrInfo() {
            return this.qrInfo;
        }

        public final Body copy(QRInfo qrInfo) {
            return new Body(qrInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Body) && Intrinsics.areEqual(this.qrInfo, ((Body) other).qrInfo);
        }

        public final QRInfo getQrInfo() {
            return this.qrInfo;
        }

        public int hashCode() {
            QRInfo qRInfo = this.qrInfo;
            if (qRInfo == null) {
                return 0;
            }
            return qRInfo.hashCode();
        }

        public String toString() {
            return "Body(qrInfo=" + this.qrInfo + ")";
        }
    }

    public QRInfoResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ QRInfoResponse copy$default(QRInfoResponse qRInfoResponse, Body body, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            body = qRInfoResponse.body;
        }
        return qRInfoResponse.copy(body);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Body getBody() {
        return this.body;
    }

    public final QRInfoResponse copy(Body body) {
        return new QRInfoResponse(body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QRInfoResponse) && Intrinsics.areEqual(this.body, ((QRInfoResponse) other).body);
    }

    public final Body getBody() {
        return this.body;
    }

    public int hashCode() {
        Body body = this.body;
        if (body == null) {
            return 0;
        }
        return body.hashCode();
    }

    public String toString() {
        return "QRInfoResponse(body=" + this.body + ")";
    }

    public /* synthetic */ QRInfoResponse(Body body, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : body);
    }

    public QRInfoResponse(Body body) {
        this.body = body;
    }
}
