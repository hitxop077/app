package net.one97.paytm.moneytransfer.eas.model;

import Mj.UpiCredsAllowed;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import net.one97.paytm.pluginupi.common.model.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b extends net.one97.paytm.pluginupi.common.model.SFMiYa {
    public static final int $stable = 8;
    private String accountType;
    private String balance;
    private String bank;
    private ArrayList<String> bankAccountFeatureList;
    private String bin;
    private String bioAuthLimit;
    private String bioAuthRef;
    private Integer circleId;
    private Integer circleLimit;
    private String displayAccountNumber;
    private String ifsc;
    private boolean isLoading;
    private Boolean isPostpaidUser;
    private Boolean isPrimary;
    private Boolean isUpiCreditLine;
    private String logoUrl;
    private String lrn;
    private String maskedAccountNumber;
    private String mpinSet;
    private String name;
    private String paymentIdentifier;
    private LksRT6.MY3jR paymentMode;
    private String perTxnLimit;
    private String prefferedAccRefId;
    private String prefferedVpa;
    private String primaryVpaId;
    private String pspName;
    private String purposeCode;
    private String title;
    private String umn;
    private ArrayList<UpiCredsAllowed> upiCredsAllowed;
    private String vpa;

    public XbU7b() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, -1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XbU7b copy$default(XbU7b xbU7b, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Boolean bool2, ArrayList arrayList, ArrayList arrayList2, String str13, String str14, String str15, LksRT6.MY3jR mY3jR, String str16, boolean z10, String str17, String str18, String str19, Integer num, String str20, Integer num2, String str21, String str22, Boolean bool3, String str23, int i10, Object obj) {
        String str24;
        Boolean bool4;
        String str25 = (i10 & 1) != 0 ? xbU7b.bank : str;
        String str26 = (i10 & 2) != 0 ? xbU7b.ifsc : str2;
        String str27 = (i10 & 4) != 0 ? xbU7b.maskedAccountNumber : str3;
        String str28 = (i10 & 8) != 0 ? xbU7b.displayAccountNumber : str4;
        String str29 = (i10 & 16) != 0 ? xbU7b.accountType : str5;
        Boolean bool5 = (i10 & 32) != 0 ? xbU7b.isPrimary : bool;
        String str30 = (i10 & 64) != 0 ? xbU7b.prefferedVpa : str6;
        String str31 = (i10 & 128) != 0 ? xbU7b.prefferedAccRefId : str7;
        String str32 = (i10 & 256) != 0 ? xbU7b.name : str8;
        String str33 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? xbU7b.logoUrl : str9;
        String str34 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? xbU7b.vpa : str10;
        String str35 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? xbU7b.pspName : str11;
        String str36 = (i10 & 4096) != 0 ? xbU7b.mpinSet : str12;
        Boolean bool6 = (i10 & 8192) != 0 ? xbU7b.isUpiCreditLine : bool2;
        String str37 = str25;
        ArrayList arrayList3 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? xbU7b.bankAccountFeatureList : arrayList;
        ArrayList arrayList4 = (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? xbU7b.upiCredsAllowed : arrayList2;
        String str38 = (i10 & 65536) != 0 ? xbU7b.perTxnLimit : str13;
        String str39 = (i10 & 131072) != 0 ? xbU7b.paymentIdentifier : str14;
        String str40 = (i10 & 262144) != 0 ? xbU7b.lrn : str15;
        LksRT6.MY3jR mY3jR2 = (i10 & 524288) != 0 ? xbU7b.paymentMode : mY3jR;
        String str41 = (i10 & 1048576) != 0 ? xbU7b.title : str16;
        boolean z11 = (i10 & 2097152) != 0 ? xbU7b.isLoading : z10;
        String str42 = (i10 & 4194304) != 0 ? xbU7b.bioAuthRef : str17;
        String str43 = (i10 & 8388608) != 0 ? xbU7b.bioAuthLimit : str18;
        String str44 = (i10 & 16777216) != 0 ? xbU7b.balance : str19;
        Integer num3 = (i10 & 33554432) != 0 ? xbU7b.circleId : num;
        String str45 = (i10 & 67108864) != 0 ? xbU7b.primaryVpaId : str20;
        Integer num4 = (i10 & 134217728) != 0 ? xbU7b.circleLimit : num2;
        String str46 = (i10 & 268435456) != 0 ? xbU7b.purposeCode : str21;
        String str47 = (i10 & 536870912) != 0 ? xbU7b.umn : str22;
        Boolean bool7 = (i10 & 1073741824) != 0 ? xbU7b.isPostpaidUser : bool3;
        if ((i10 & Integer.MIN_VALUE) != 0) {
            bool4 = bool7;
            str24 = xbU7b.bin;
        } else {
            str24 = str23;
            bool4 = bool7;
        }
        return xbU7b.copy(str37, str26, str27, str28, str29, bool5, str30, str31, str32, str33, str34, str35, str36, bool6, arrayList3, arrayList4, str38, str39, str40, mY3jR2, str41, z11, str42, str43, str44, num3, str45, num4, str46, str47, bool4, str24);
    }

    public final String component1() {
        return this.bank;
    }

    public final String component10() {
        return this.logoUrl;
    }

    public final String component11() {
        return this.vpa;
    }

    public final String component12() {
        return this.pspName;
    }

    public final String component13() {
        return this.mpinSet;
    }

    public final Boolean component14() {
        return this.isUpiCreditLine;
    }

    public final ArrayList<String> component15() {
        return this.bankAccountFeatureList;
    }

    public final ArrayList<UpiCredsAllowed> component16() {
        return this.upiCredsAllowed;
    }

    public final String component17() {
        return this.perTxnLimit;
    }

    public final String component18() {
        return this.paymentIdentifier;
    }

    public final String component19() {
        return this.lrn;
    }

    public final String component2() {
        return this.ifsc;
    }

    public final LksRT6.MY3jR component20() {
        return this.paymentMode;
    }

    public final String component21() {
        return this.title;
    }

    public final boolean component22() {
        return this.isLoading;
    }

    public final String component23() {
        return this.bioAuthRef;
    }

    public final String component24() {
        return this.bioAuthLimit;
    }

    public final String component25() {
        return this.balance;
    }

    public final Integer component26() {
        return this.circleId;
    }

    public final String component27() {
        return this.primaryVpaId;
    }

    public final Integer component28() {
        return this.circleLimit;
    }

    public final String component29() {
        return this.purposeCode;
    }

    public final String component3() {
        return this.maskedAccountNumber;
    }

    public final String component30() {
        return this.umn;
    }

    public final Boolean component31() {
        return this.isPostpaidUser;
    }

    public final String component32() {
        return this.bin;
    }

    public final String component4() {
        return this.displayAccountNumber;
    }

    public final String component5() {
        return this.accountType;
    }

    public final Boolean component6() {
        return this.isPrimary;
    }

    public final String component7() {
        return this.prefferedVpa;
    }

    public final String component8() {
        return this.prefferedAccRefId;
    }

    public final String component9() {
        return this.name;
    }

    public final XbU7b copy(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Boolean bool2, ArrayList<String> arrayList, ArrayList<UpiCredsAllowed> arrayList2, String str13, String str14, String str15, LksRT6.MY3jR paymentMode, String str16, boolean z10, String str17, String str18, String str19, Integer num, String str20, Integer num2, String str21, String str22, Boolean bool3, String str23) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        return new XbU7b(str, str2, str3, str4, str5, bool, str6, str7, str8, str9, str10, str11, str12, bool2, arrayList, arrayList2, str13, str14, str15, paymentMode, str16, z10, str17, str18, str19, num, str20, num2, str21, str22, bool3, str23);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return Intrinsics.areEqual(this.bank, xbU7b.bank) && Intrinsics.areEqual(this.ifsc, xbU7b.ifsc) && Intrinsics.areEqual(this.maskedAccountNumber, xbU7b.maskedAccountNumber) && Intrinsics.areEqual(this.displayAccountNumber, xbU7b.displayAccountNumber) && Intrinsics.areEqual(this.accountType, xbU7b.accountType) && Intrinsics.areEqual(this.isPrimary, xbU7b.isPrimary) && Intrinsics.areEqual(this.prefferedVpa, xbU7b.prefferedVpa) && Intrinsics.areEqual(this.prefferedAccRefId, xbU7b.prefferedAccRefId) && Intrinsics.areEqual(this.name, xbU7b.name) && Intrinsics.areEqual(this.logoUrl, xbU7b.logoUrl) && Intrinsics.areEqual(this.vpa, xbU7b.vpa) && Intrinsics.areEqual(this.pspName, xbU7b.pspName) && Intrinsics.areEqual(this.mpinSet, xbU7b.mpinSet) && Intrinsics.areEqual(this.isUpiCreditLine, xbU7b.isUpiCreditLine) && Intrinsics.areEqual(this.bankAccountFeatureList, xbU7b.bankAccountFeatureList) && Intrinsics.areEqual(this.upiCredsAllowed, xbU7b.upiCredsAllowed) && Intrinsics.areEqual(this.perTxnLimit, xbU7b.perTxnLimit) && Intrinsics.areEqual(this.paymentIdentifier, xbU7b.paymentIdentifier) && Intrinsics.areEqual(this.lrn, xbU7b.lrn) && this.paymentMode == xbU7b.paymentMode && Intrinsics.areEqual(this.title, xbU7b.title) && this.isLoading == xbU7b.isLoading && Intrinsics.areEqual(this.bioAuthRef, xbU7b.bioAuthRef) && Intrinsics.areEqual(this.bioAuthLimit, xbU7b.bioAuthLimit) && Intrinsics.areEqual(this.balance, xbU7b.balance) && Intrinsics.areEqual(this.circleId, xbU7b.circleId) && Intrinsics.areEqual(this.primaryVpaId, xbU7b.primaryVpaId) && Intrinsics.areEqual(this.circleLimit, xbU7b.circleLimit) && Intrinsics.areEqual(this.purposeCode, xbU7b.purposeCode) && Intrinsics.areEqual(this.umn, xbU7b.umn) && Intrinsics.areEqual(this.isPostpaidUser, xbU7b.isPostpaidUser) && Intrinsics.areEqual(this.bin, xbU7b.bin);
    }

    public final String getAccountType() {
        return this.accountType;
    }

    public final String getBalance() {
        return this.balance;
    }

    public final String getBank() {
        return this.bank;
    }

    public final ArrayList<String> getBankAccountFeatureList() {
        return this.bankAccountFeatureList;
    }

    public final String getBin() {
        return this.bin;
    }

    public final String getBioAuthLimit() {
        return this.bioAuthLimit;
    }

    public final String getBioAuthRef() {
        return this.bioAuthRef;
    }

    public final Integer getCircleId() {
        return this.circleId;
    }

    public final Integer getCircleLimit() {
        return this.circleLimit;
    }

    public final String getDisplayAccountNumber() {
        return this.displayAccountNumber;
    }

    public final String getIfsc() {
        return this.ifsc;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final String getLrn() {
        return this.lrn;
    }

    public final String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public final String getMpinSet() {
        return this.mpinSet;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPaymentIdentifier() {
        return this.paymentIdentifier;
    }

    public final LksRT6.MY3jR getPaymentMode() {
        return this.paymentMode;
    }

    public final String getPerTxnLimit() {
        return this.perTxnLimit;
    }

    public final String getPrefferedAccRefId() {
        return this.prefferedAccRefId;
    }

    public final String getPrefferedVpa() {
        return this.prefferedVpa;
    }

    public final String getPrimaryVpaId() {
        return this.primaryVpaId;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final String getPurposeCode() {
        return this.purposeCode;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUmn() {
        return this.umn;
    }

    public final ArrayList<UpiCredsAllowed> getUpiCredsAllowed() {
        return this.upiCredsAllowed;
    }

    public final String getVpa() {
        return this.vpa;
    }

    public int hashCode() {
        String str = this.bank;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ifsc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.maskedAccountNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.displayAccountNumber;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.accountType;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isPrimary;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.prefferedVpa;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.prefferedAccRefId;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.name;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.logoUrl;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.vpa;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.pspName;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.mpinSet;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Boolean bool2 = this.isUpiCreditLine;
        int iHashCode14 = (iHashCode13 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        ArrayList<String> arrayList = this.bankAccountFeatureList;
        int iHashCode15 = (iHashCode14 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<UpiCredsAllowed> arrayList2 = this.upiCredsAllowed;
        int iHashCode16 = (iHashCode15 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        String str13 = this.perTxnLimit;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.paymentIdentifier;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.lrn;
        int iHashCode19 = (((iHashCode18 + (str15 == null ? 0 : str15.hashCode())) * 31) + this.paymentMode.hashCode()) * 31;
        String str16 = this.title;
        int iHashCode20 = (((iHashCode19 + (str16 == null ? 0 : str16.hashCode())) * 31) + Boolean.hashCode(this.isLoading)) * 31;
        String str17 = this.bioAuthRef;
        int iHashCode21 = (iHashCode20 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.bioAuthLimit;
        int iHashCode22 = (iHashCode21 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.balance;
        int iHashCode23 = (iHashCode22 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Integer num = this.circleId;
        int iHashCode24 = (iHashCode23 + (num == null ? 0 : num.hashCode())) * 31;
        String str20 = this.primaryVpaId;
        int iHashCode25 = (iHashCode24 + (str20 == null ? 0 : str20.hashCode())) * 31;
        Integer num2 = this.circleLimit;
        int iHashCode26 = (iHashCode25 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str21 = this.purposeCode;
        int iHashCode27 = (iHashCode26 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.umn;
        int iHashCode28 = (iHashCode27 + (str22 == null ? 0 : str22.hashCode())) * 31;
        Boolean bool3 = this.isPostpaidUser;
        int iHashCode29 = (iHashCode28 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str23 = this.bin;
        return iHashCode29 + (str23 != null ? str23.hashCode() : 0);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    public final Boolean isPostpaidUser() {
        return this.isPostpaidUser;
    }

    public final Boolean isPrimary() {
        return this.isPrimary;
    }

    public final Boolean isUpiCreditLine() {
        return this.isUpiCreditLine;
    }

    public final void setAccountType(String str) {
        this.accountType = str;
    }

    public final void setBalance(String str) {
        this.balance = str;
    }

    public final void setBank(String str) {
        this.bank = str;
    }

    public final void setBankAccountFeatureList(ArrayList<String> arrayList) {
        this.bankAccountFeatureList = arrayList;
    }

    public final void setBin(String str) {
        this.bin = str;
    }

    public final void setBioAuthLimit(String str) {
        this.bioAuthLimit = str;
    }

    public final void setBioAuthRef(String str) {
        this.bioAuthRef = str;
    }

    public final void setCircleId(Integer num) {
        this.circleId = num;
    }

    public final void setCircleLimit(Integer num) {
        this.circleLimit = num;
    }

    public final void setDisplayAccountNumber(String str) {
        this.displayAccountNumber = str;
    }

    public final void setIfsc(String str) {
        this.ifsc = str;
    }

    public final void setLoading(boolean z10) {
        this.isLoading = z10;
    }

    public final void setLogoUrl(String str) {
        this.logoUrl = str;
    }

    public final void setLrn(String str) {
        this.lrn = str;
    }

    public final void setMaskedAccountNumber(String str) {
        this.maskedAccountNumber = str;
    }

    public final void setMpinSet(String str) {
        this.mpinSet = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPaymentIdentifier(String str) {
        this.paymentIdentifier = str;
    }

    public final void setPaymentMode(LksRT6.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(mY3jR, "<set-?>");
        this.paymentMode = mY3jR;
    }

    public final void setPerTxnLimit(String str) {
        this.perTxnLimit = str;
    }

    public final void setPostpaidUser(Boolean bool) {
        this.isPostpaidUser = bool;
    }

    public final void setPrefferedAccRefId(String str) {
        this.prefferedAccRefId = str;
    }

    public final void setPrefferedVpa(String str) {
        this.prefferedVpa = str;
    }

    public final void setPrimary(Boolean bool) {
        this.isPrimary = bool;
    }

    public final void setPrimaryVpaId(String str) {
        this.primaryVpaId = str;
    }

    public final void setPspName(String str) {
        this.pspName = str;
    }

    public final void setPurposeCode(String str) {
        this.purposeCode = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUmn(String str) {
        this.umn = str;
    }

    public final void setUpiCreditLine(Boolean bool) {
        this.isUpiCreditLine = bool;
    }

    public final void setUpiCredsAllowed(ArrayList<UpiCredsAllowed> arrayList) {
        this.upiCredsAllowed = arrayList;
    }

    public final void setVpa(String str) {
        this.vpa = str;
    }

    public /* synthetic */ XbU7b(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Boolean bool2, ArrayList arrayList, ArrayList arrayList2, String str13, String str14, String str15, LksRT6.MY3jR mY3jR, String str16, boolean z10, String str17, String str18, String str19, Integer num, String str20, Integer num2, String str21, String str22, Boolean bool3, String str23, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : bool, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i10 & 4096) != 0 ? null : str12, (i10 & 8192) != 0 ? null : bool2, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : arrayList, (i10 & p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : arrayList2, (i10 & 65536) != 0 ? null : str13, (i10 & 131072) != 0 ? null : str14, (i10 & 262144) != 0 ? null : str15, (i10 & 524288) != 0 ? LksRT6.MY3jR.UPI : mY3jR, (i10 & 1048576) != 0 ? null : str16, (i10 & 2097152) != 0 ? false : z10, (i10 & 4194304) != 0 ? null : str17, (i10 & 8388608) != 0 ? null : str18, (i10 & 16777216) != 0 ? null : str19, (i10 & 33554432) != 0 ? null : num, (i10 & 67108864) != 0 ? null : str20, (i10 & 134217728) != 0 ? null : num2, (i10 & 268435456) != 0 ? null : str21, (i10 & 536870912) != 0 ? null : str22, (i10 & 1073741824) != 0 ? null : bool3, (i10 & Integer.MIN_VALUE) != 0 ? null : str23);
    }

    public String toString() {
        return "EASSinglePspBankAccountMappedClass(bank=" + this.bank + ", ifsc=" + this.ifsc + ", maskedAccountNumber=" + this.maskedAccountNumber + ", displayAccountNumber=" + this.displayAccountNumber + ", accountType=" + this.accountType + ", isPrimary=" + this.isPrimary + ", prefferedVpa=" + this.prefferedVpa + ", prefferedAccRefId=" + this.prefferedAccRefId + ", name=" + this.name + ", logoUrl=" + this.logoUrl + ", vpa=" + this.vpa + ", pspName=" + this.pspName + ", mpinSet=" + this.mpinSet + ", isUpiCreditLine=" + this.isUpiCreditLine + ", bankAccountFeatureList=" + this.bankAccountFeatureList + ", upiCredsAllowed=" + this.upiCredsAllowed + ", perTxnLimit=" + this.perTxnLimit + ", paymentIdentifier=" + this.paymentIdentifier + ", lrn=" + this.lrn + ", paymentMode=" + this.paymentMode + ", title=" + this.title + RMYshdd.kHkL + this.isLoading + ", bioAuthRef=" + this.bioAuthRef + ", bioAuthLimit=" + this.bioAuthLimit + ", balance=" + this.balance + ", circleId=" + this.circleId + ", primaryVpaId=" + this.primaryVpaId + ", circleLimit=" + this.circleLimit + ", purposeCode=" + this.purposeCode + ", umn=" + this.umn + ", isPostpaidUser=" + this.isPostpaidUser + ", bin=" + this.bin + ")";
    }

    public XbU7b(String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Boolean bool2, ArrayList<String> arrayList, ArrayList<UpiCredsAllowed> arrayList2, String str13, String str14, String str15, LksRT6.MY3jR paymentMode, String str16, boolean z10, String str17, String str18, String str19, Integer num, String str20, Integer num2, String str21, String str22, Boolean bool3, String str23) {
        Intrinsics.checkNotNullParameter(paymentMode, "paymentMode");
        this.bank = str;
        this.ifsc = str2;
        this.maskedAccountNumber = str3;
        this.displayAccountNumber = str4;
        this.accountType = str5;
        this.isPrimary = bool;
        this.prefferedVpa = str6;
        this.prefferedAccRefId = str7;
        this.name = str8;
        this.logoUrl = str9;
        this.vpa = str10;
        this.pspName = str11;
        this.mpinSet = str12;
        this.isUpiCreditLine = bool2;
        this.bankAccountFeatureList = arrayList;
        this.upiCredsAllowed = arrayList2;
        this.perTxnLimit = str13;
        this.paymentIdentifier = str14;
        this.lrn = str15;
        this.paymentMode = paymentMode;
        this.title = str16;
        this.isLoading = z10;
        this.bioAuthRef = str17;
        this.bioAuthLimit = str18;
        this.balance = str19;
        this.circleId = num;
        this.primaryVpaId = str20;
        this.circleLimit = num2;
        this.purposeCode = str21;
        this.umn = str22;
        this.isPostpaidUser = bool3;
        this.bin = str23;
    }
}
