package net.one97.paytm.eventflux.model.chat;

import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010Jj\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b\n\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b,\u0010\u0010R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b-\u0010\u0010¨\u0006."}, d2 = {"Lnet/one97/paytm/eventflux/model/chat/ChatPaymentEventModel;", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "", "bck", "bcv", "", "eventReceptionTS", "txnUniqueKey", "amount", "", "isCurrentUserSender", "rawStatus", "source", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()J", "component4", "component5", "component6", "()Z", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/eventflux/model/chat/ChatPaymentEventModel;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getBck", "getBcv", "J", "getEventReceptionTS", "getTxnUniqueKey", "getAmount", "Z", "getRawStatus", "getSource", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChatPaymentEventModel extends GU39Hcg {
    private final String amount;
    private final String bck;
    private final String bcv;
    private final long eventReceptionTS;
    private final boolean isCurrentUserSender;
    private final String rawStatus;
    private final String source;
    private final String txnUniqueKey;

    public ChatPaymentEventModel(String str, String str2, long j10, String str3, String str4, boolean z10, String str5, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.bck = str;
        this.bcv = str2;
        this.eventReceptionTS = j10;
        this.txnUniqueKey = str3;
        this.amount = str4;
        this.isCurrentUserSender = z10;
        this.rawStatus = str5;
        this.source = source;
    }

    public static /* synthetic */ ChatPaymentEventModel copy$default(ChatPaymentEventModel chatPaymentEventModel, String str, String str2, long j10, String str3, String str4, boolean z10, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = chatPaymentEventModel.bck;
        }
        if ((i10 & 2) != 0) {
            str2 = chatPaymentEventModel.bcv;
        }
        if ((i10 & 4) != 0) {
            j10 = chatPaymentEventModel.eventReceptionTS;
        }
        if ((i10 & 8) != 0) {
            str3 = chatPaymentEventModel.txnUniqueKey;
        }
        if ((i10 & 16) != 0) {
            str4 = chatPaymentEventModel.amount;
        }
        if ((i10 & 32) != 0) {
            z10 = chatPaymentEventModel.isCurrentUserSender;
        }
        if ((i10 & 64) != 0) {
            str5 = chatPaymentEventModel.rawStatus;
        }
        if ((i10 & 128) != 0) {
            str6 = chatPaymentEventModel.source;
        }
        String str7 = str6;
        boolean z11 = z10;
        String str8 = str3;
        long j11 = j10;
        return chatPaymentEventModel.copy(str, str2, j11, str8, str4, z11, str5, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBck() {
        return this.bck;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBcv() {
        return this.bcv;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getEventReceptionTS() {
        return this.eventReceptionTS;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTxnUniqueKey() {
        return this.txnUniqueKey;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsCurrentUserSender() {
        return this.isCurrentUserSender;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRawStatus() {
        return this.rawStatus;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    public final ChatPaymentEventModel copy(String bck, String bcv, long eventReceptionTS, String txnUniqueKey, String amount, boolean isCurrentUserSender, String rawStatus, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new ChatPaymentEventModel(bck, bcv, eventReceptionTS, txnUniqueKey, amount, isCurrentUserSender, rawStatus, source);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatPaymentEventModel)) {
            return false;
        }
        ChatPaymentEventModel chatPaymentEventModel = (ChatPaymentEventModel) other;
        return Intrinsics.areEqual(this.bck, chatPaymentEventModel.bck) && Intrinsics.areEqual(this.bcv, chatPaymentEventModel.bcv) && this.eventReceptionTS == chatPaymentEventModel.eventReceptionTS && Intrinsics.areEqual(this.txnUniqueKey, chatPaymentEventModel.txnUniqueKey) && Intrinsics.areEqual(this.amount, chatPaymentEventModel.amount) && this.isCurrentUserSender == chatPaymentEventModel.isCurrentUserSender && Intrinsics.areEqual(this.rawStatus, chatPaymentEventModel.rawStatus) && Intrinsics.areEqual(this.source, chatPaymentEventModel.source);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getBck() {
        return this.bck;
    }

    public final String getBcv() {
        return this.bcv;
    }

    public final long getEventReceptionTS() {
        return this.eventReceptionTS;
    }

    public final String getRawStatus() {
        return this.rawStatus;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTxnUniqueKey() {
        return this.txnUniqueKey;
    }

    public int hashCode() {
        String str = this.bck;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bcv;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.eventReceptionTS)) * 31;
        String str3 = this.txnUniqueKey;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.amount;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.isCurrentUserSender)) * 31;
        String str5 = this.rawStatus;
        return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.source.hashCode();
    }

    public final boolean isCurrentUserSender() {
        return this.isCurrentUserSender;
    }

    public String toString() {
        return "ChatPaymentEventModel(bck=" + this.bck + ", bcv=" + this.bcv + ", eventReceptionTS=" + this.eventReceptionTS + ", txnUniqueKey=" + this.txnUniqueKey + ", amount=" + this.amount + ", isCurrentUserSender=" + this.isCurrentUserSender + ", rawStatus=" + this.rawStatus + ", source=" + this.source + ")";
    }
}
