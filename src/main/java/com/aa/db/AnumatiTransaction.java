package com.aa.db;

import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.SFConstants;
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012¨\u00062"}, d2 = {"Lcom/aa/db/AnumatiTransaction;", "", "consentId", "", "maskedAccNo", "fipId", "txns", SFConstants.UPI_LITE_BALANCE, "", "created", "updated", "dob", CJRConstants.PASS_ACCT_TYPE, "fiFromDate", "fiToDate", "linkRefNumber", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAccountType", "()Ljava/lang/String;", "getBalance", "()D", "getConsentId", "getCreated", "getDob", "getFiFromDate", "getFiToDate", "getFipId", "getLinkRefNumber", "getMaskedAccNo", "getTxns", "getUpdated", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "AAClients_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AnumatiTransaction {
    private final String accountType;
    private final double balance;
    private final String consentId;
    private final String created;
    private final String dob;
    private final String fiFromDate;
    private final String fiToDate;
    private final String fipId;
    private final String linkRefNumber;
    private final String maskedAccNo;
    private final String txns;
    private final String updated;

    public static /* synthetic */ AnumatiTransaction copy$default(AnumatiTransaction anumatiTransaction, String str, String str2, String str3, String str4, double d10, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = anumatiTransaction.consentId;
        }
        return anumatiTransaction.copy(str, (i10 & 2) != 0 ? anumatiTransaction.maskedAccNo : str2, (i10 & 4) != 0 ? anumatiTransaction.fipId : str3, (i10 & 8) != 0 ? anumatiTransaction.txns : str4, (i10 & 16) != 0 ? anumatiTransaction.balance : d10, (i10 & 32) != 0 ? anumatiTransaction.created : str5, (i10 & 64) != 0 ? anumatiTransaction.updated : str6, (i10 & 128) != 0 ? anumatiTransaction.dob : str7, (i10 & 256) != 0 ? anumatiTransaction.accountType : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? anumatiTransaction.fiFromDate : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? anumatiTransaction.fiToDate : str10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? anumatiTransaction.linkRefNumber : str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getConsentId() {
        return this.consentId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFiFromDate() {
        return this.fiFromDate;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFiToDate() {
        return this.fiToDate;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLinkRefNumber() {
        return this.linkRefNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMaskedAccNo() {
        return this.maskedAccNo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFipId() {
        return this.fipId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTxns() {
        return this.txns;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final double getBalance() {
        return this.balance;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCreated() {
        return this.created;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUpdated() {
        return this.updated;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDob() {
        return this.dob;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getAccountType() {
        return this.accountType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnumatiTransaction)) {
            return false;
        }
        AnumatiTransaction anumatiTransaction = (AnumatiTransaction) other;
        return Intrinsics.areEqual(this.consentId, anumatiTransaction.consentId) && Intrinsics.areEqual(this.maskedAccNo, anumatiTransaction.maskedAccNo) && Intrinsics.areEqual(this.fipId, anumatiTransaction.fipId) && Intrinsics.areEqual(this.txns, anumatiTransaction.txns) && Double.compare(this.balance, anumatiTransaction.balance) == 0 && Intrinsics.areEqual(this.created, anumatiTransaction.created) && Intrinsics.areEqual(this.updated, anumatiTransaction.updated) && Intrinsics.areEqual(this.dob, anumatiTransaction.dob) && Intrinsics.areEqual(this.accountType, anumatiTransaction.accountType) && Intrinsics.areEqual(this.fiFromDate, anumatiTransaction.fiFromDate) && Intrinsics.areEqual(this.fiToDate, anumatiTransaction.fiToDate) && Intrinsics.areEqual(this.linkRefNumber, anumatiTransaction.linkRefNumber);
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final double getBalance() {
        return this.balance;
    }

    public final String getConsentId() {
        return this.consentId;
    }

    public final String getCreated() {
        return this.created;
    }

    public final String getDob() {
        return this.dob;
    }

    public final String getFiFromDate() {
        return this.fiFromDate;
    }

    public final String getFiToDate() {
        return this.fiToDate;
    }

    public final String getFipId() {
        return this.fipId;
    }

    public final String getLinkRefNumber() {
        return this.linkRefNumber;
    }

    public final String getMaskedAccNo() {
        return this.maskedAccNo;
    }

    public final String getTxns() {
        return this.txns;
    }

    public final String getUpdated() {
        return this.updated;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.consentId.hashCode() * 31) + this.maskedAccNo.hashCode()) * 31) + this.fipId.hashCode()) * 31) + this.txns.hashCode()) * 31) + Double.hashCode(this.balance)) * 31) + this.created.hashCode()) * 31) + this.updated.hashCode()) * 31) + this.dob.hashCode()) * 31) + this.accountType.hashCode()) * 31) + this.fiFromDate.hashCode()) * 31) + this.fiToDate.hashCode()) * 31) + this.linkRefNumber.hashCode();
    }

    public String toString() {
        return "AnumatiTransaction(consentId=" + this.consentId + ", maskedAccNo=" + this.maskedAccNo + ", fipId=" + this.fipId + ", txns=" + this.txns + ", balance=" + this.balance + ", created=" + this.created + ", updated=" + this.updated + ", dob=" + this.dob + ", accountType=" + this.accountType + ", fiFromDate=" + this.fiFromDate + ", fiToDate=" + this.fiToDate + ", linkRefNumber=" + this.linkRefNumber + ')';
    }

    public AnumatiTransaction(String consentId, String maskedAccNo, String str, String txns, double d10, String created, String updated, String dob, String accountType, String fiFromDate, String fiToDate, String linkRefNumber) {
        Intrinsics.checkNotNullParameter(consentId, "consentId");
        Intrinsics.checkNotNullParameter(maskedAccNo, "maskedAccNo");
        Intrinsics.checkNotNullParameter(str, qYkcJkCHDCbfS.FHalNy);
        Intrinsics.checkNotNullParameter(txns, "txns");
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(updated, "updated");
        Intrinsics.checkNotNullParameter(dob, "dob");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        Intrinsics.checkNotNullParameter(fiFromDate, "fiFromDate");
        Intrinsics.checkNotNullParameter(fiToDate, "fiToDate");
        Intrinsics.checkNotNullParameter(linkRefNumber, "linkRefNumber");
        this.consentId = consentId;
        this.maskedAccNo = maskedAccNo;
        this.fipId = str;
        this.txns = txns;
        this.balance = d10;
        this.created = created;
        this.updated = updated;
        this.dob = dob;
        this.accountType = accountType;
        this.fiFromDate = fiFromDate;
        this.fiToDate = fiToDate;
        this.linkRefNumber = linkRefNumber;
    }

    public final AnumatiTransaction copy(String consentId, String maskedAccNo, String fipId, String txns, double balance, String created, String updated, String dob, String accountType, String fiFromDate, String fiToDate, String linkRefNumber) {
        Intrinsics.checkNotNullParameter(consentId, "consentId");
        Intrinsics.checkNotNullParameter(maskedAccNo, "maskedAccNo");
        Intrinsics.checkNotNullParameter(fipId, "fipId");
        Intrinsics.checkNotNullParameter(txns, "txns");
        Intrinsics.checkNotNullParameter(created, "created");
        Intrinsics.checkNotNullParameter(updated, "updated");
        Intrinsics.checkNotNullParameter(dob, "dob");
        Intrinsics.checkNotNullParameter(accountType, DxFIWmn.cWFLnWPzKMd);
        Intrinsics.checkNotNullParameter(fiFromDate, "fiFromDate");
        Intrinsics.checkNotNullParameter(fiToDate, "fiToDate");
        Intrinsics.checkNotNullParameter(linkRefNumber, "linkRefNumber");
        return new AnumatiTransaction(consentId, maskedAccNo, fipId, txns, balance, created, updated, dob, accountType, fiFromDate, fiToDate, linkRefNumber);
    }
}
