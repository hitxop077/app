package net.one97.paytm.eventflux.model.chat;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u009e\u0001\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019¨\u00067"}, d2 = {"Lnet/one97/paytm/eventflux/model/chat/ChatPaymentEventEnrichData;", "", SDKConstants.CUI_KEY_PAYMENT_STATUS, "Lnet/one97/paytm/eventflux/model/chat/ChatPaymentStatus;", "paymentTimeTaken", "", "txnUniqueKey", "", "amount", "receiverTxnNote", "senderTxnNote", "rawStatus", "senderPaymentInsURL", "receiverPaymentInsURL", "rrn", "senderInsLabel", "receiverInsLabel", "<init>", "(Lnet/one97/paytm/eventflux/model/chat/ChatPaymentStatus;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPaymentStatus", "()Lnet/one97/paytm/eventflux/model/chat/ChatPaymentStatus;", "getPaymentTimeTaken", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTxnUniqueKey", "()Ljava/lang/String;", "getAmount", "getReceiverTxnNote", "getSenderTxnNote", "getRawStatus", "getSenderPaymentInsURL", "getReceiverPaymentInsURL", "getRrn", "getSenderInsLabel", "getReceiverInsLabel", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Lnet/one97/paytm/eventflux/model/chat/ChatPaymentStatus;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lnet/one97/paytm/eventflux/model/chat/ChatPaymentEventEnrichData;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChatPaymentEventEnrichData {
    private final String amount;
    private final ChatPaymentStatus paymentStatus;
    private final Long paymentTimeTaken;
    private final String rawStatus;
    private final String receiverInsLabel;
    private final String receiverPaymentInsURL;
    private final String receiverTxnNote;
    private final String rrn;
    private final String senderInsLabel;
    private final String senderPaymentInsURL;
    private final String senderTxnNote;
    private final String txnUniqueKey;

    public ChatPaymentEventEnrichData(ChatPaymentStatus chatPaymentStatus, Long l10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.paymentStatus = chatPaymentStatus;
        this.paymentTimeTaken = l10;
        this.txnUniqueKey = str;
        this.amount = str2;
        this.receiverTxnNote = str3;
        this.senderTxnNote = str4;
        this.rawStatus = str5;
        this.senderPaymentInsURL = str6;
        this.receiverPaymentInsURL = str7;
        this.rrn = str8;
        this.senderInsLabel = str9;
        this.receiverInsLabel = str10;
    }

    public static /* synthetic */ ChatPaymentEventEnrichData copy$default(ChatPaymentEventEnrichData chatPaymentEventEnrichData, ChatPaymentStatus chatPaymentStatus, Long l10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            chatPaymentStatus = chatPaymentEventEnrichData.paymentStatus;
        }
        if ((i10 & 2) != 0) {
            l10 = chatPaymentEventEnrichData.paymentTimeTaken;
        }
        if ((i10 & 4) != 0) {
            str = chatPaymentEventEnrichData.txnUniqueKey;
        }
        if ((i10 & 8) != 0) {
            str2 = chatPaymentEventEnrichData.amount;
        }
        if ((i10 & 16) != 0) {
            str3 = chatPaymentEventEnrichData.receiverTxnNote;
        }
        if ((i10 & 32) != 0) {
            str4 = chatPaymentEventEnrichData.senderTxnNote;
        }
        if ((i10 & 64) != 0) {
            str5 = chatPaymentEventEnrichData.rawStatus;
        }
        if ((i10 & 128) != 0) {
            str6 = chatPaymentEventEnrichData.senderPaymentInsURL;
        }
        if ((i10 & 256) != 0) {
            str7 = chatPaymentEventEnrichData.receiverPaymentInsURL;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str8 = chatPaymentEventEnrichData.rrn;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str9 = chatPaymentEventEnrichData.senderInsLabel;
        }
        if ((i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            str10 = chatPaymentEventEnrichData.receiverInsLabel;
        }
        String str11 = str9;
        String str12 = str10;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        String str17 = str3;
        String str18 = str4;
        return chatPaymentEventEnrichData.copy(chatPaymentStatus, l10, str, str2, str17, str18, str15, str16, str13, str14, str11, str12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ChatPaymentStatus getPaymentStatus() {
        return this.paymentStatus;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRrn() {
        return this.rrn;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSenderInsLabel() {
        return this.senderInsLabel;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getReceiverInsLabel() {
        return this.receiverInsLabel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getPaymentTimeTaken() {
        return this.paymentTimeTaken;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTxnUniqueKey() {
        return this.txnUniqueKey;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getReceiverTxnNote() {
        return this.receiverTxnNote;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSenderTxnNote() {
        return this.senderTxnNote;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRawStatus() {
        return this.rawStatus;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSenderPaymentInsURL() {
        return this.senderPaymentInsURL;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getReceiverPaymentInsURL() {
        return this.receiverPaymentInsURL;
    }

    public final ChatPaymentEventEnrichData copy(ChatPaymentStatus paymentStatus, Long paymentTimeTaken, String txnUniqueKey, String amount, String receiverTxnNote, String senderTxnNote, String rawStatus, String senderPaymentInsURL, String receiverPaymentInsURL, String rrn, String senderInsLabel, String receiverInsLabel) {
        return new ChatPaymentEventEnrichData(paymentStatus, paymentTimeTaken, txnUniqueKey, amount, receiverTxnNote, senderTxnNote, rawStatus, senderPaymentInsURL, receiverPaymentInsURL, rrn, senderInsLabel, receiverInsLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatPaymentEventEnrichData)) {
            return false;
        }
        ChatPaymentEventEnrichData chatPaymentEventEnrichData = (ChatPaymentEventEnrichData) other;
        return this.paymentStatus == chatPaymentEventEnrichData.paymentStatus && Intrinsics.areEqual(this.paymentTimeTaken, chatPaymentEventEnrichData.paymentTimeTaken) && Intrinsics.areEqual(this.txnUniqueKey, chatPaymentEventEnrichData.txnUniqueKey) && Intrinsics.areEqual(this.amount, chatPaymentEventEnrichData.amount) && Intrinsics.areEqual(this.receiverTxnNote, chatPaymentEventEnrichData.receiverTxnNote) && Intrinsics.areEqual(this.senderTxnNote, chatPaymentEventEnrichData.senderTxnNote) && Intrinsics.areEqual(this.rawStatus, chatPaymentEventEnrichData.rawStatus) && Intrinsics.areEqual(this.senderPaymentInsURL, chatPaymentEventEnrichData.senderPaymentInsURL) && Intrinsics.areEqual(this.receiverPaymentInsURL, chatPaymentEventEnrichData.receiverPaymentInsURL) && Intrinsics.areEqual(this.rrn, chatPaymentEventEnrichData.rrn) && Intrinsics.areEqual(this.senderInsLabel, chatPaymentEventEnrichData.senderInsLabel) && Intrinsics.areEqual(this.receiverInsLabel, chatPaymentEventEnrichData.receiverInsLabel);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final ChatPaymentStatus getPaymentStatus() {
        return this.paymentStatus;
    }

    public final Long getPaymentTimeTaken() {
        return this.paymentTimeTaken;
    }

    public final String getRawStatus() {
        return this.rawStatus;
    }

    public final String getReceiverInsLabel() {
        return this.receiverInsLabel;
    }

    public final String getReceiverPaymentInsURL() {
        return this.receiverPaymentInsURL;
    }

    public final String getReceiverTxnNote() {
        return this.receiverTxnNote;
    }

    public final String getRrn() {
        return this.rrn;
    }

    public final String getSenderInsLabel() {
        return this.senderInsLabel;
    }

    public final String getSenderPaymentInsURL() {
        return this.senderPaymentInsURL;
    }

    public final String getSenderTxnNote() {
        return this.senderTxnNote;
    }

    public final String getTxnUniqueKey() {
        return this.txnUniqueKey;
    }

    public int hashCode() {
        ChatPaymentStatus chatPaymentStatus = this.paymentStatus;
        int iHashCode = (chatPaymentStatus == null ? 0 : chatPaymentStatus.hashCode()) * 31;
        Long l10 = this.paymentTimeTaken;
        int iHashCode2 = (iHashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str = this.txnUniqueKey;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.amount;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.receiverTxnNote;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.senderTxnNote;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.rawStatus;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.senderPaymentInsURL;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.receiverPaymentInsURL;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.rrn;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.senderInsLabel;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.receiverInsLabel;
        return iHashCode11 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "ChatPaymentEventEnrichData(paymentStatus=" + this.paymentStatus + ", paymentTimeTaken=" + this.paymentTimeTaken + ", txnUniqueKey=" + this.txnUniqueKey + ", amount=" + this.amount + ", receiverTxnNote=" + this.receiverTxnNote + ", senderTxnNote=" + this.senderTxnNote + ", rawStatus=" + this.rawStatus + pdEt.ntoerGrUhvc + this.senderPaymentInsURL + ", receiverPaymentInsURL=" + this.receiverPaymentInsURL + ", rrn=" + this.rrn + ", senderInsLabel=" + this.senderInsLabel + ", receiverInsLabel=" + this.receiverInsLabel + ")";
    }
}
