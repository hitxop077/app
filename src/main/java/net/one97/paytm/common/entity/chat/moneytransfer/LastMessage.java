package net.one97.paytm.common.entity.chat.moneytransfer;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/LastMessage;", "", "isHidden", "", "<init>", "(Z)V", "()Z", "PaymentMessage", "OtherMessage", "Lnet/one97/paytm/common/entity/chat/moneytransfer/LastMessage$OtherMessage;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/LastMessage$PaymentMessage;", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class LastMessage {
    private final boolean isHidden;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\tHÆ\u0001J\u0013\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\f\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0015¨\u0006%"}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/LastMessage$OtherMessage;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/LastMessage;", "previewText", "", "prefixIcon", "", "messageType", "messageStatus", "isSender", "", "timestamp", "", "isHidden", "<init>", "(Ljava/lang/String;ILjava/lang/String;IZJZ)V", "getPreviewText", "()Ljava/lang/String;", "getPrefixIcon", "()I", "getMessageType", "getMessageStatus", "()Z", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OtherMessage extends LastMessage {
        private final boolean isHidden;
        private final boolean isSender;
        private final int messageStatus;
        private final String messageType;
        private final int prefixIcon;
        private final String previewText;
        private final long timestamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OtherMessage(String previewText, int i10, String messageType, int i11, boolean z10, long j10, boolean z11) {
            super(z11, null);
            Intrinsics.checkNotNullParameter(previewText, "previewText");
            Intrinsics.checkNotNullParameter(messageType, "messageType");
            this.previewText = previewText;
            this.prefixIcon = i10;
            this.messageType = messageType;
            this.messageStatus = i11;
            this.isSender = z10;
            this.timestamp = j10;
            this.isHidden = z11;
        }

        public static /* synthetic */ OtherMessage copy$default(OtherMessage otherMessage, String str, int i10, String str2, int i11, boolean z10, long j10, boolean z11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = otherMessage.previewText;
            }
            if ((i12 & 2) != 0) {
                i10 = otherMessage.prefixIcon;
            }
            if ((i12 & 4) != 0) {
                str2 = otherMessage.messageType;
            }
            if ((i12 & 8) != 0) {
                i11 = otherMessage.messageStatus;
            }
            if ((i12 & 16) != 0) {
                z10 = otherMessage.isSender;
            }
            if ((i12 & 32) != 0) {
                j10 = otherMessage.timestamp;
            }
            if ((i12 & 64) != 0) {
                z11 = otherMessage.isHidden;
            }
            boolean z12 = z11;
            long j11 = j10;
            boolean z13 = z10;
            String str3 = str2;
            return otherMessage.copy(str, i10, str3, i11, z13, j11, z12);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPreviewText() {
            return this.previewText;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPrefixIcon() {
            return this.prefixIcon;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessageType() {
            return this.messageType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getMessageStatus() {
            return this.messageStatus;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getIsSender() {
            return this.isSender;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getIsHidden() {
            return this.isHidden;
        }

        public final OtherMessage copy(String previewText, int prefixIcon, String messageType, int messageStatus, boolean isSender, long timestamp, boolean isHidden) {
            Intrinsics.checkNotNullParameter(previewText, "previewText");
            Intrinsics.checkNotNullParameter(messageType, "messageType");
            return new OtherMessage(previewText, prefixIcon, messageType, messageStatus, isSender, timestamp, isHidden);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OtherMessage)) {
                return false;
            }
            OtherMessage otherMessage = (OtherMessage) other;
            return Intrinsics.areEqual(this.previewText, otherMessage.previewText) && this.prefixIcon == otherMessage.prefixIcon && Intrinsics.areEqual(this.messageType, otherMessage.messageType) && this.messageStatus == otherMessage.messageStatus && this.isSender == otherMessage.isSender && this.timestamp == otherMessage.timestamp && this.isHidden == otherMessage.isHidden;
        }

        public final int getMessageStatus() {
            return this.messageStatus;
        }

        public final String getMessageType() {
            return this.messageType;
        }

        public final int getPrefixIcon() {
            return this.prefixIcon;
        }

        public final String getPreviewText() {
            return this.previewText;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        public int hashCode() {
            return (((((((((((this.previewText.hashCode() * 31) + Integer.hashCode(this.prefixIcon)) * 31) + this.messageType.hashCode()) * 31) + Integer.hashCode(this.messageStatus)) * 31) + Boolean.hashCode(this.isSender)) * 31) + Long.hashCode(this.timestamp)) * 31) + Boolean.hashCode(this.isHidden);
        }

        @Override // net.one97.paytm.common.entity.chat.moneytransfer.LastMessage
        /* JADX INFO: renamed from: isHidden */
        public boolean getIsHidden() {
            return this.isHidden;
        }

        public final boolean isSender() {
            return this.isSender;
        }

        public String toString() {
            return "OtherMessage(previewText=" + this.previewText + ", prefixIcon=" + this.prefixIcon + ", messageType=" + this.messageType + ", messageStatus=" + this.messageStatus + ", isSender=" + this.isSender + ", timestamp=" + this.timestamp + ", isHidden=" + this.isHidden + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u0007HÆ\u0001J\u0013\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\tHÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0014\u0010\r\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0014¨\u0006("}, d2 = {"Lnet/one97/paytm/common/entity/chat/moneytransfer/LastMessage$PaymentMessage;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/LastMessage;", "amount", "", "txnTimestamp", "", "isSender", "", "txnStatus", "", "messageStatus", "messageType", "prefixIcon", "isHidden", "<init>", "(Ljava/lang/String;JZIILjava/lang/String;IZ)V", "getAmount", "()Ljava/lang/String;", "getTxnTimestamp", "()J", "()Z", "getTxnStatus", "()I", "getMessageStatus", "getMessageType", "getPrefixIcon", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PaymentMessage extends LastMessage {
        private final String amount;
        private final boolean isHidden;
        private final boolean isSender;
        private final int messageStatus;
        private final String messageType;
        private final int prefixIcon;
        private final int txnStatus;
        private final long txnTimestamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PaymentMessage(String amount, long j10, boolean z10, int i10, int i11, String messageType, int i12, boolean z11) {
            super(z11, null);
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(messageType, "messageType");
            this.amount = amount;
            this.txnTimestamp = j10;
            this.isSender = z10;
            this.txnStatus = i10;
            this.messageStatus = i11;
            this.messageType = messageType;
            this.prefixIcon = i12;
            this.isHidden = z11;
        }

        public static /* synthetic */ PaymentMessage copy$default(PaymentMessage paymentMessage, String str, long j10, boolean z10, int i10, int i11, String str2, int i12, boolean z11, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                str = paymentMessage.amount;
            }
            if ((i13 & 2) != 0) {
                j10 = paymentMessage.txnTimestamp;
            }
            if ((i13 & 4) != 0) {
                z10 = paymentMessage.isSender;
            }
            if ((i13 & 8) != 0) {
                i10 = paymentMessage.txnStatus;
            }
            if ((i13 & 16) != 0) {
                i11 = paymentMessage.messageStatus;
            }
            if ((i13 & 32) != 0) {
                str2 = paymentMessage.messageType;
            }
            if ((i13 & 64) != 0) {
                i12 = paymentMessage.prefixIcon;
            }
            if ((i13 & 128) != 0) {
                z11 = paymentMessage.isHidden;
            }
            int i14 = i12;
            boolean z12 = z11;
            return paymentMessage.copy(str, j10, z10, i10, i11, str2, i14, z12);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAmount() {
            return this.amount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getTxnTimestamp() {
            return this.txnTimestamp;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsSender() {
            return this.isSender;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTxnStatus() {
            return this.txnStatus;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getMessageStatus() {
            return this.messageStatus;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getMessageType() {
            return this.messageType;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getPrefixIcon() {
            return this.prefixIcon;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getIsHidden() {
            return this.isHidden;
        }

        public final PaymentMessage copy(String amount, long txnTimestamp, boolean isSender, int txnStatus, int messageStatus, String messageType, int prefixIcon, boolean isHidden) {
            Intrinsics.checkNotNullParameter(amount, "amount");
            Intrinsics.checkNotNullParameter(messageType, "messageType");
            return new PaymentMessage(amount, txnTimestamp, isSender, txnStatus, messageStatus, messageType, prefixIcon, isHidden);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentMessage)) {
                return false;
            }
            PaymentMessage paymentMessage = (PaymentMessage) other;
            return Intrinsics.areEqual(this.amount, paymentMessage.amount) && this.txnTimestamp == paymentMessage.txnTimestamp && this.isSender == paymentMessage.isSender && this.txnStatus == paymentMessage.txnStatus && this.messageStatus == paymentMessage.messageStatus && Intrinsics.areEqual(this.messageType, paymentMessage.messageType) && this.prefixIcon == paymentMessage.prefixIcon && this.isHidden == paymentMessage.isHidden;
        }

        public final String getAmount() {
            return this.amount;
        }

        public final int getMessageStatus() {
            return this.messageStatus;
        }

        public final String getMessageType() {
            return this.messageType;
        }

        public final int getPrefixIcon() {
            return this.prefixIcon;
        }

        public final int getTxnStatus() {
            return this.txnStatus;
        }

        public final long getTxnTimestamp() {
            return this.txnTimestamp;
        }

        public int hashCode() {
            return (((((((((((((this.amount.hashCode() * 31) + Long.hashCode(this.txnTimestamp)) * 31) + Boolean.hashCode(this.isSender)) * 31) + Integer.hashCode(this.txnStatus)) * 31) + Integer.hashCode(this.messageStatus)) * 31) + this.messageType.hashCode()) * 31) + Integer.hashCode(this.prefixIcon)) * 31) + Boolean.hashCode(this.isHidden);
        }

        @Override // net.one97.paytm.common.entity.chat.moneytransfer.LastMessage
        /* JADX INFO: renamed from: isHidden */
        public boolean getIsHidden() {
            return this.isHidden;
        }

        public final boolean isSender() {
            return this.isSender;
        }

        public String toString() {
            return "PaymentMessage(amount=" + this.amount + ", txnTimestamp=" + this.txnTimestamp + ", isSender=" + this.isSender + ", txnStatus=" + this.txnStatus + ", messageStatus=" + this.messageStatus + ", messageType=" + this.messageType + ", prefixIcon=" + this.prefixIcon + ", isHidden=" + this.isHidden + ")";
        }
    }

    public /* synthetic */ LastMessage(boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10);
    }

    /* JADX INFO: renamed from: isHidden, reason: from getter */
    public boolean getIsHidden() {
        return this.isHidden;
    }

    private LastMessage(boolean z10) {
        this.isHidden = z10;
    }
}
