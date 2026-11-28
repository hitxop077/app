package com.paytm.android.chat.data.models.messages;

import com.google.gson.annotations.SerializedName;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.subWallet.PassbookSubwalletActivity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: renamed from: com.paytm.android.chat.data.models.messages.JmXmcSi, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0001>B¯\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0015J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0015J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0015J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0015J¸\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0015J\u0010\u0010'\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b1\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b2\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b3\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b4\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b5\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b6\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b8\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b9\u0010\u0015R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b:\u0010\u0015R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010.\u001a\u0004\b;\u0010\u0015R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010.\u001a\u0004\b<\u0010\u0015R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010.\u001a\u0004\b=\u0010\u0015¨\u0006?"}, d2 = {"Lcom/paytm/android/chat/data/models/messages/JmXmcSi;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "s_t", "r_t", "sender_desc", "receiver_desc", "s_ds", "s_data", PassbookSubwalletActivity.FRAG_DISPLAY_AMOUNT, "message", "", "status", "s_id", "receiver_preview_text", "sender_preview_text", "s_n", "i_s_n_e", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()Ljava/lang/Integer;", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/android/chat/data/models/messages/JmXmcSi;", "toString", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getS_t", "getR_t", "getSender_desc", "getReceiver_desc", "getS_ds", "getS_data", "getDisplay_amount", "getMessage", "Ljava/lang/Integer;", "getStatus", "getS_id", "getReceiver_preview_text", "getSender_preview_text", "getS_n", "getI_s_n_e", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SplitDataBean implements IJRDataModel {
    public static final int $stable = 0;

    @SerializedName(PassbookSubwalletActivity.FRAG_DISPLAY_AMOUNT)
    private final String display_amount;

    @SerializedName("i_s_n_e")
    private final String i_s_n_e;

    @SerializedName("message")
    private final String message;

    @SerializedName("r_t")
    private final String r_t;

    @SerializedName("receiver_desc")
    private final String receiver_desc;

    @SerializedName("receiver_preview_text")
    private final String receiver_preview_text;

    @SerializedName("s_data")
    private final String s_data;

    @SerializedName("s_ds")
    private final String s_ds;

    @SerializedName("s_id")
    private final String s_id;

    @SerializedName("s_n")
    private final String s_n;

    @SerializedName("s_t")
    private final String s_t;

    @SerializedName("sender_desc")
    private final String sender_desc;

    @SerializedName("sender_preview_text")
    private final String sender_preview_text;

    @SerializedName("status")
    private final Integer status;

    /* JADX INFO: renamed from: com.paytm.android.chat.data.models.messages.JmXmcSi$MY3jR */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final C0945MY3jR zDWsfFRp = new C0945MY3jR(null);
        public final SplitStatus aXYSYCVY;
        public final String eLbhX59K;
        public final double eszJ2B0a;

        /* JADX INFO: renamed from: com.paytm.android.chat.data.models.messages.JmXmcSi$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0945MY3jR {
            public /* synthetic */ C0945MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final HashMap eszJ2B0a(String rawData) {
                Intrinsics.checkNotNullParameter(rawData, "rawData");
                Object objFromJson = AppUtilKt.sMxPLer().fromJson(rawData, (Class<Object>) Map.class);
                Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                HashMap map = new HashMap();
                for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                    String str = (String) entry.getKey();
                    List listSplit$default = StringsKt.split$default((CharSequence) entry.getValue(), new String[]{p497q7.SFMiYa.COLON}, false, 0, 6, (Object) null);
                    map.put(str, new MY3jR(Double.parseDouble((String) listSplit$default.get(0)), SplitStatus.INSTANCE.eszJ2B0a(Integer.parseInt((String) listSplit$default.get(1))), str, null));
                }
                return map;
            }

            public C0945MY3jR() {
            }
        }

        public /* synthetic */ MY3jR(double d10, SplitStatus splitStatus, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(d10, splitStatus, str);
        }

        public static final HashMap zDWsfFRp(String str) {
            return zDWsfFRp.eszJ2B0a(str);
        }

        public final String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final SplitStatus eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Double.compare(this.eszJ2B0a, mY3jR.eszJ2B0a) == 0 && this.aXYSYCVY == mY3jR.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public final double eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((Double.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "MemberData(amount=" + this.eszJ2B0a + ", status=" + this.aXYSYCVY + ", sendbirdId=" + this.eLbhX59K + ")";
        }

        public MY3jR(double d10, SplitStatus splitStatus, String str) {
            this.eszJ2B0a = d10;
            this.aXYSYCVY = splitStatus;
            this.eLbhX59K = str;
        }
    }

    public SplitDataBean() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getS_t() {
        return this.s_t;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getS_id() {
        return this.s_id;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getReceiver_preview_text() {
        return this.receiver_preview_text;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSender_preview_text() {
        return this.sender_preview_text;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getS_n() {
        return this.s_n;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getI_s_n_e() {
        return this.i_s_n_e;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getR_t() {
        return this.r_t;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSender_desc() {
        return this.sender_desc;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReceiver_desc() {
        return this.receiver_desc;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getS_ds() {
        return this.s_ds;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getS_data() {
        return this.s_data;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDisplay_amount() {
        return this.display_amount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    public final SplitDataBean copy(String s_t, String r_t, String sender_desc, String receiver_desc, String s_ds, String s_data, String display_amount, String message, Integer status, String s_id, String receiver_preview_text, String sender_preview_text, String s_n, String i_s_n_e) {
        return new SplitDataBean(s_t, r_t, sender_desc, receiver_desc, s_ds, s_data, display_amount, message, status, s_id, receiver_preview_text, sender_preview_text, s_n, i_s_n_e);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplitDataBean)) {
            return false;
        }
        SplitDataBean splitDataBean = (SplitDataBean) other;
        return Intrinsics.areEqual(this.s_t, splitDataBean.s_t) && Intrinsics.areEqual(this.r_t, splitDataBean.r_t) && Intrinsics.areEqual(this.sender_desc, splitDataBean.sender_desc) && Intrinsics.areEqual(this.receiver_desc, splitDataBean.receiver_desc) && Intrinsics.areEqual(this.s_ds, splitDataBean.s_ds) && Intrinsics.areEqual(this.s_data, splitDataBean.s_data) && Intrinsics.areEqual(this.display_amount, splitDataBean.display_amount) && Intrinsics.areEqual(this.message, splitDataBean.message) && Intrinsics.areEqual(this.status, splitDataBean.status) && Intrinsics.areEqual(this.s_id, splitDataBean.s_id) && Intrinsics.areEqual(this.receiver_preview_text, splitDataBean.receiver_preview_text) && Intrinsics.areEqual(this.sender_preview_text, splitDataBean.sender_preview_text) && Intrinsics.areEqual(this.s_n, splitDataBean.s_n) && Intrinsics.areEqual(this.i_s_n_e, splitDataBean.i_s_n_e);
    }

    public final String getDisplay_amount() {
        return this.display_amount;
    }

    public final String getI_s_n_e() {
        return this.i_s_n_e;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getR_t() {
        return this.r_t;
    }

    public final String getReceiver_desc() {
        return this.receiver_desc;
    }

    public final String getReceiver_preview_text() {
        return this.receiver_preview_text;
    }

    public final String getS_data() {
        return this.s_data;
    }

    public final String getS_ds() {
        return this.s_ds;
    }

    public final String getS_id() {
        return this.s_id;
    }

    public final String getS_n() {
        return this.s_n;
    }

    public final String getS_t() {
        return this.s_t;
    }

    public final String getSender_desc() {
        return this.sender_desc;
    }

    public final String getSender_preview_text() {
        return this.sender_preview_text;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.s_t;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.r_t;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sender_desc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.receiver_desc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.s_ds;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.s_data;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.display_amount;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.message;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num = this.status;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        String str9 = this.s_id;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.receiver_preview_text;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.sender_preview_text;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.s_n;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.i_s_n_e;
        return iHashCode13 + (str13 != null ? str13.hashCode() : 0);
    }

    public String toString() {
        return "SplitDataBean(s_t=" + this.s_t + ", r_t=" + this.r_t + ", sender_desc=" + this.sender_desc + ", receiver_desc=" + this.receiver_desc + ", s_ds=" + this.s_ds + ", s_data=" + this.s_data + ", display_amount=" + this.display_amount + ", message=" + this.message + ", status=" + this.status + ", s_id=" + this.s_id + ", receiver_preview_text=" + this.receiver_preview_text + ", sender_preview_text=" + this.sender_preview_text + ", s_n=" + this.s_n + ", i_s_n_e=" + this.i_s_n_e + ")";
    }

    public SplitDataBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, String str10, String str11, String str12, String str13) {
        this.s_t = str;
        this.r_t = str2;
        this.sender_desc = str3;
        this.receiver_desc = str4;
        this.s_ds = str5;
        this.s_data = str6;
        this.display_amount = str7;
        this.message = str8;
        this.status = num;
        this.s_id = str9;
        this.receiver_preview_text = str10;
        this.sender_preview_text = str11;
        this.s_n = str12;
        this.i_s_n_e = str13;
    }

    public /* synthetic */ SplitDataBean(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, String str9, String str10, String str11, String str12, String str13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : num, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i10 & 4096) != 0 ? null : str12, (i10 & 8192) != 0 ? null : str13);
    }
}
