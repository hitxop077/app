package com.aa.fifetch.xml;

import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\b¨\u0006!"}, d2 = {"Lcom/aa/fifetch/xml/Transaction;", "", "()V", "amount", "", "getAmount", "()Ljava/lang/String;", "setAmount", "(Ljava/lang/String;)V", "currentBalance", "getCurrentBalance", "setCurrentBalance", "mode", "getMode", "setMode", "narration", "getNarration", "setNarration", "reference", "getReference", "setReference", "transactionTimestamp", "getTransactionTimestamp", "setTransactionTimestamp", "txnId", "getTxnId", "setTxnId", "type", "getType", "setType", "valueDate", "getValueDate", "setValueDate", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Transaction {
    public String amount;
    public String currentBalance;
    public String mode;
    public String narration;
    public String reference;
    public String transactionTimestamp;
    public String txnId;
    public String type;
    public String valueDate;

    public final String getAmount() {
        String str = this.amount;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("amount");
        return null;
    }

    public final String getCurrentBalance() {
        String str = this.currentBalance;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentBalance");
        return null;
    }

    public final String getNarration() {
        String str = this.narration;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("narration");
        return null;
    }

    public final String getReference() {
        String str = this.reference;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reference");
        return null;
    }

    public final String getTransactionTimestamp() {
        String str = this.transactionTimestamp;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("transactionTimestamp");
        return null;
    }

    public final String getTxnId() {
        String str = this.txnId;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("txnId");
        return null;
    }

    public final String getType() {
        String str = this.type;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("type");
        return null;
    }

    public final String getValueDate() {
        String str = this.valueDate;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("valueDate");
        return null;
    }

    public final void setAmount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.amount = str;
    }

    public final void setCurrentBalance(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentBalance = str;
    }

    public final void setMode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mode = str;
    }

    public final void setNarration(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.narration = str;
    }

    public final void setReference(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.reference = str;
    }

    public final void setTransactionTimestamp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.transactionTimestamp = str;
    }

    public final void setTxnId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.txnId = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public final void setValueDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.valueDate = str;
    }

    public final String getMode() {
        String str = this.mode;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(lLImZ.kdnWu);
        return null;
    }
}
