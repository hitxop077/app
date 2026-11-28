package p731y3;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: y3.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001:\u0001(B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J:\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000e\"\u0004\b\"\u0010#R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Ly3/MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "mqttToken", "", "mqttTokenExpiry", "", "Ly3/MY3jR$MY3jR;", "mqttAllowedTopics", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Long;", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/util/List;)Ly3/MY3jR;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMqttToken", "setMqttToken", "(Ljava/lang/String;)V", "Ljava/lang/Long;", "getMqttTokenExpiry", "setMqttTokenExpiry", "(Ljava/lang/Long;)V", "Ljava/util/List;", "getMqttAllowedTopics", "setMqttAllowedTopics", "(Ljava/util/List;)V", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EMQXAuthData implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("mqttAllowedTopics")
    private List<AllowedTopic> mqttAllowedTopics;

    @SerializedName("mqttToken")
    private String mqttToken;

    @SerializedName("mqttTokenExpiry")
    private Long mqttTokenExpiry;

    /* JADX INFO: renamed from: y3.MY3jR$MY3jR, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ly3/MY3jR$MY3jR;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "topic", "", "qos", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Ly3/MY3jR$MY3jR;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTopic", "setTopic", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "getQos", "setQos", "(Ljava/lang/Integer;)V", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AllowedTopic implements IJRDataModel {
        public static final int $stable = 8;

        @SerializedName("qos")
        private Integer qos;

        @SerializedName("topic")
        private String topic;

        public AllowedTopic() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ AllowedTopic copy$default(AllowedTopic allowedTopic, String str, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = allowedTopic.topic;
            }
            if ((i10 & 2) != 0) {
                num = allowedTopic.qos;
            }
            return allowedTopic.copy(str, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTopic() {
            return this.topic;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getQos() {
            return this.qos;
        }

        public final AllowedTopic copy(String topic, Integer qos) {
            return new AllowedTopic(topic, qos);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AllowedTopic)) {
                return false;
            }
            AllowedTopic allowedTopic = (AllowedTopic) other;
            return Intrinsics.areEqual(this.topic, allowedTopic.topic) && Intrinsics.areEqual(this.qos, allowedTopic.qos);
        }

        public final Integer getQos() {
            return this.qos;
        }

        public final String getTopic() {
            return this.topic;
        }

        public int hashCode() {
            String str = this.topic;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.qos;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public final void setQos(Integer num) {
            this.qos = num;
        }

        public final void setTopic(String str) {
            this.topic = str;
        }

        public String toString() {
            return "AllowedTopic(topic=" + this.topic + ", qos=" + this.qos + ")";
        }

        public AllowedTopic(String str, Integer num) {
            this.topic = str;
            this.qos = num;
        }

        public /* synthetic */ AllowedTopic(String str, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : num);
        }
    }

    public EMQXAuthData() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EMQXAuthData copy$default(EMQXAuthData eMQXAuthData, String str, Long l10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = eMQXAuthData.mqttToken;
        }
        if ((i10 & 2) != 0) {
            l10 = eMQXAuthData.mqttTokenExpiry;
        }
        if ((i10 & 4) != 0) {
            list = eMQXAuthData.mqttAllowedTopics;
        }
        return eMQXAuthData.copy(str, l10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMqttToken() {
        return this.mqttToken;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getMqttTokenExpiry() {
        return this.mqttTokenExpiry;
    }

    public final List<AllowedTopic> component3() {
        return this.mqttAllowedTopics;
    }

    public final EMQXAuthData copy(String mqttToken, Long mqttTokenExpiry, List<AllowedTopic> mqttAllowedTopics) {
        return new EMQXAuthData(mqttToken, mqttTokenExpiry, mqttAllowedTopics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EMQXAuthData)) {
            return false;
        }
        EMQXAuthData eMQXAuthData = (EMQXAuthData) other;
        return Intrinsics.areEqual(this.mqttToken, eMQXAuthData.mqttToken) && Intrinsics.areEqual(this.mqttTokenExpiry, eMQXAuthData.mqttTokenExpiry) && Intrinsics.areEqual(this.mqttAllowedTopics, eMQXAuthData.mqttAllowedTopics);
    }

    public final List<AllowedTopic> getMqttAllowedTopics() {
        return this.mqttAllowedTopics;
    }

    public final String getMqttToken() {
        return this.mqttToken;
    }

    public final Long getMqttTokenExpiry() {
        return this.mqttTokenExpiry;
    }

    public int hashCode() {
        String str = this.mqttToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.mqttTokenExpiry;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        List<AllowedTopic> list = this.mqttAllowedTopics;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setMqttAllowedTopics(List<AllowedTopic> list) {
        this.mqttAllowedTopics = list;
    }

    public final void setMqttToken(String str) {
        this.mqttToken = str;
    }

    public final void setMqttTokenExpiry(Long l10) {
        this.mqttTokenExpiry = l10;
    }

    public String toString() {
        return "EMQXAuthData(mqttToken=" + this.mqttToken + ", mqttTokenExpiry=" + this.mqttTokenExpiry + ", mqttAllowedTopics=" + this.mqttAllowedTopics + ")";
    }

    public EMQXAuthData(String str, Long l10, List<AllowedTopic> list) {
        this.mqttToken = str;
        this.mqttTokenExpiry = l10;
        this.mqttAllowedTopics = list;
    }

    public /* synthetic */ EMQXAuthData(String str, Long l10, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : list);
    }
}
