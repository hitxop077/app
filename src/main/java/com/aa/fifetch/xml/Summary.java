package com.aa.fifetch.xml;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.transcation.PayUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001a\u0010!\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001a\u0010$\u001a\u00020%X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010*\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010\bR\u001a\u0010-\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010\b¨\u00060"}, d2 = {"Lcom/aa/fifetch/xml/Summary;", "", "()V", "balanceDateTime", "", "getBalanceDateTime", "()Ljava/lang/String;", "setBalanceDateTime", "(Ljava/lang/String;)V", "branch", "getBranch", "setBranch", PayUtility.CURRENCY, "getCurrency", "setCurrency", "currentBalance", "getCurrentBalance", "setCurrentBalance", "currentODLimit", "getCurrentODLimit", "setCurrentODLimit", "drawingLimit", "getDrawingLimit", "setDrawingLimit", "exchgeRate", "getExchgeRate", "setExchgeRate", "facility", "getFacility", "setFacility", "ifscCode", "getIfscCode", "setIfscCode", "openingDate", "getOpeningDate", "setOpeningDate", "pending", "Lcom/aa/fifetch/xml/Pending;", "getPending", "()Lcom/aa/fifetch/xml/Pending;", "setPending", "(Lcom/aa/fifetch/xml/Pending;)V", "status", "getStatus", "setStatus", "type", "getType", "setType", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Summary {
    public String balanceDateTime;
    public String branch;
    public String currency;
    public String currentBalance;
    public String currentODLimit;
    public String drawingLimit;
    public String exchgeRate;
    public String facility;
    public String ifscCode;
    public String openingDate;
    public Pending pending;
    public String status;
    public String type;

    public final String getBalanceDateTime() {
        String str = this.balanceDateTime;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("balanceDateTime");
        return null;
    }

    public final String getBranch() {
        String str = this.branch;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("branch");
        return null;
    }

    public final String getCurrency() {
        String str = this.currency;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(PayUtility.CURRENCY);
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

    public final String getCurrentODLimit() {
        String str = this.currentODLimit;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentODLimit");
        return null;
    }

    public final String getDrawingLimit() {
        String str = this.drawingLimit;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("drawingLimit");
        return null;
    }

    public final String getExchgeRate() {
        String str = this.exchgeRate;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("exchgeRate");
        return null;
    }

    public final String getFacility() {
        String str = this.facility;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facility");
        return null;
    }

    public final String getIfscCode() {
        String str = this.ifscCode;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ifscCode");
        return null;
    }

    public final String getOpeningDate() {
        String str = this.openingDate;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("openingDate");
        return null;
    }

    public final Pending getPending() {
        Pending pending = this.pending;
        if (pending != null) {
            return pending;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pending");
        return null;
    }

    public final String getStatus() {
        String str = this.status;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("status");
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

    public final void setBalanceDateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.balanceDateTime = str;
    }

    public final void setBranch(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.branch = str;
    }

    public final void setCurrency(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currency = str;
    }

    public final void setCurrentBalance(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentBalance = str;
    }

    public final void setCurrentODLimit(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.currentODLimit = str;
    }

    public final void setDrawingLimit(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.drawingLimit = str;
    }

    public final void setExchgeRate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.exchgeRate = str;
    }

    public final void setFacility(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.facility = str;
    }

    public final void setIfscCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ifscCode = str;
    }

    public final void setOpeningDate(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.openingDate = str;
    }

    public final void setPending(Pending pending) {
        Intrinsics.checkNotNullParameter(pending, "<set-?>");
        this.pending = pending;
    }

    public final void setStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.status = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }
}
