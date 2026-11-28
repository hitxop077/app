package Nd;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b extends MY3jR {
    public static final int $stable = 8;
    private final String amount;
    private final String amountHeader;
    private final String bgColor;
    private final String blockCTAText;
    private final String collectText;
    private final String ctaText;
    private final String declineCTAText;
    private final String imageUrl;
    private final boolean isSebiVerified;
    private final String merchant;
    private final String mtJson;
    private final String nameIntial;
    public yc.AAnYcst.RFQ3AA8 source;
    private final String title;
    private final String txnId;
    private final String upi;
    private final String verifiedImgUrl;

    public /* synthetic */ XbU7b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, boolean z10, String str15, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, (i10 & 4096) != 0 ? "" : str13, (i10 & 8192) != 0 ? "" : str14, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z10, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str15);
    }

    public final String component1() {
        return this.imageUrl;
    }

    public final String component10() {
        return this.nameIntial;
    }

    public final String component11() {
        return this.bgColor;
    }

    public final String component12() {
        return this.txnId;
    }

    public final String component13() {
        return this.declineCTAText;
    }

    public final String component14() {
        return this.blockCTAText;
    }

    public final boolean component15() {
        return this.isSebiVerified;
    }

    public final String component16() {
        return this.verifiedImgUrl;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.merchant;
    }

    public final String component4() {
        return this.upi;
    }

    public final String component5() {
        return this.amountHeader;
    }

    public final String component6() {
        return this.amount;
    }

    public final String component7() {
        return this.collectText;
    }

    public final String component8() {
        return this.ctaText;
    }

    public final String component9() {
        return this.mtJson;
    }

    public final XbU7b copy(String str, String title, String merchant, String str2, String str3, String amount, String collectText, String ctaText, String mtJson, String nameIntial, String bgColor, String str4, String declineCTAText, String blockCTAText, boolean z10, String str5) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(merchant, "merchant");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(collectText, "collectText");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(mtJson, "mtJson");
        Intrinsics.checkNotNullParameter(nameIntial, "nameIntial");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(declineCTAText, "declineCTAText");
        Intrinsics.checkNotNullParameter(blockCTAText, "blockCTAText");
        return new XbU7b(str, title, merchant, str2, str3, amount, collectText, ctaText, mtJson, nameIntial, bgColor, str4, declineCTAText, blockCTAText, z10, str5);
    }

    public boolean equals(Object obj) {
        String str;
        XbU7b xbU7b = obj instanceof XbU7b ? (XbU7b) obj : null;
        if (xbU7b == null || (str = xbU7b.txnId) == null) {
            return false;
        }
        String str2 = this.txnId;
        if (str2 == null) {
            str2 = "";
        }
        return str.equals(str2);
    }

    public final String getAmount() {
        return this.amount;
    }

    public final String getAmountHeader() {
        return this.amountHeader;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getBlockCTAText() {
        return this.blockCTAText;
    }

    public final String getCollectText() {
        return this.collectText;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    public final String getDeclineCTAText() {
        return this.declineCTAText;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getMerchant() {
        return this.merchant;
    }

    public final String getMtJson() {
        return this.mtJson;
    }

    public final String getNameIntial() {
        return this.nameIntial;
    }

    public final yc.AAnYcst.RFQ3AA8 getSource() {
        yc.AAnYcst.RFQ3AA8 rfq3aa8 = this.source;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("source");
        return null;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTxnId() {
        return this.txnId;
    }

    public final String getUpi() {
        return this.upi;
    }

    public final String getVerifiedImgUrl() {
        return this.verifiedImgUrl;
    }

    public int hashCode() {
        String str = this.txnId;
        return str != null ? str.hashCode() : super.hashCode();
    }

    public final boolean isSebiVerified() {
        return this.isSebiVerified;
    }

    public final void setSource(yc.AAnYcst.RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
        this.source = rfq3aa8;
    }

    public String toString() {
        return "MTCollectRequestModel(imageUrl=" + this.imageUrl + ", title=" + this.title + ", merchant=" + this.merchant + ", upi=" + this.upi + ", amountHeader=" + this.amountHeader + ", amount=" + this.amount + ", collectText=" + this.collectText + ", ctaText=" + this.ctaText + ", mtJson=" + this.mtJson + ", nameIntial=" + this.nameIntial + ", bgColor=" + this.bgColor + ", txnId=" + this.txnId + ", declineCTAText=" + this.declineCTAText + ", blockCTAText=" + this.blockCTAText + ", isSebiVerified=" + this.isSebiVerified + ", verifiedImgUrl=" + this.verifiedImgUrl + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XbU7b(String str, String title, String merchant, String str2, String str3, String amount, String collectText, String ctaText, String mtJson, String nameIntial, String bgColor, String str4, String declineCTAText, String blockCTAText, boolean z10, String str5) {
        super(yc.AAnYcst.LNd998w.COLLECT);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(merchant, "merchant");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(collectText, "collectText");
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(mtJson, "mtJson");
        Intrinsics.checkNotNullParameter(nameIntial, "nameIntial");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        Intrinsics.checkNotNullParameter(declineCTAText, "declineCTAText");
        Intrinsics.checkNotNullParameter(blockCTAText, "blockCTAText");
        this.imageUrl = str;
        this.title = title;
        this.merchant = merchant;
        this.upi = str2;
        this.amountHeader = str3;
        this.amount = amount;
        this.collectText = collectText;
        this.ctaText = ctaText;
        this.mtJson = mtJson;
        this.nameIntial = nameIntial;
        this.bgColor = bgColor;
        this.txnId = str4;
        this.declineCTAText = declineCTAText;
        this.blockCTAText = blockCTAText;
        this.isSebiVerified = z10;
        this.verifiedImgUrl = str5;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XbU7b(String txnId) {
        this(null, "", "", null, null, "", "", "", "", "", "", txnId, "", "", false, null, 49152, null);
        Intrinsics.checkNotNullParameter(txnId, "txnId");
    }
}
