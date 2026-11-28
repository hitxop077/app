package p778zm;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Metadata;
import net.one97.paytm.common.entity.offline_pg.pgTransactionRequest.CJRPGTransactionRequestUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b4\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0087D¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0010\u001a\u00020\t8\u0006X\u0087D¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R$\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0019R$\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u0019R$\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010\u0019R$\u0010 \u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u000b\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u0019R$\u0010#\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u000b\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u0019R$\u0010&\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u000b\u001a\u0004\b'\u0010\r\"\u0004\b(\u0010\u0019R\"\u0010)\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0014\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010,R\"\u0010-\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0014\u001a\u0004\b-\u0010\u0015\"\u0004\b.\u0010,R\"\u0010/\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0014\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010,R$\u00101\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010\u000b\u001a\u0004\b2\u0010\r\"\u0004\b3\u0010\u0019R$\u00104\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010\u000b\u001a\u0004\b5\u0010\r\"\u0004\b6\u0010\u0019R$\u00107\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010\u000b\u001a\u0004\b8\u0010\r\"\u0004\b9\u0010\u0019R$\u0010:\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010\u000b\u001a\u0004\b;\u0010\r\"\u0004\b<\u0010\u0019R$\u0010=\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010\u000b\u001a\u0004\b>\u0010\r\"\u0004\b?\u0010\u0019R\"\u0010@\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010\u0014\u001a\u0004\b@\u0010\u0015\"\u0004\bA\u0010,R\"\u0010B\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010\u0014\u001a\u0004\bB\u0010\u0015\"\u0004\bC\u0010,R\"\u0010D\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010\u0014\u001a\u0004\bD\u0010\u0015\"\u0004\bE\u0010,¨\u0006F"}, d2 = {"Lzm/AAnYcst;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "", "serialVersionUID", "J", "getSerialVersionUID", "()J", "", "CREDIT_CARD", "Ljava/lang/String;", "getCREDIT_CARD", "()Ljava/lang/String;", "DEBIT_CARD", "getDEBIT_CARD", "CARD_XXX", "getCARD_XXX", "", "isChecked", "Z", "()Z", "mCardID", "getMCardID", "setMCardID", "(Ljava/lang/String;)V", "mCardbin", "getMCardbin", "setMCardbin", "mCardlastdigit", "getMCardlastdigit", "setMCardlastdigit", "mPaymentmode", "getMPaymentmode", "setMPaymentmode", "mCardtype", "getMCardtype", "setMCardtype", "mBankname", "getMBankname", "setMBankname", "Card2FAStatus", "getCard2FAStatus", "setCard2FAStatus", "(Z)V", "isCardCoft", "setCardCoft", "isEligibleForCoft", "setEligibleForCoft", "par", "getPar", "setPar", "tokenStatus", "getTokenStatus", "setTokenStatus", "customDisplayName", "getCustomDisplayName", "setCustomDisplayName", "instOfficialName", "getInstOfficialName", "setInstOfficialName", "bankLogo", "getBankLogo", "setBankLogo", "isProgress", "setProgress", "isNewCardView", "setNewCardView", "isDisable", "setDisable", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AAnYcst extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("Card2FAStatus")
    private boolean Card2FAStatus;

    @SerializedName("BANK_LOGO")
    private String bankLogo;

    @SerializedName("customDisplayName")
    private String customDisplayName;

    @SerializedName("instOfficialName")
    private String instOfficialName;

    @SerializedName("isCardCoft")
    private boolean isCardCoft;

    @SerializedName("isChecked")
    private final boolean isChecked;
    private boolean isDisable;

    @SerializedName("isEligibleForCoft")
    private boolean isEligibleForCoft;

    @SerializedName("isNewCardView")
    private boolean isNewCardView;

    @SerializedName("isProgress")
    private boolean isProgress;

    @SerializedName(AddMoneyConstants.PAYER_BANK_NAME)
    private String mBankname;

    @SerializedName("SAVE_CARD_ID")
    private String mCardID;

    @SerializedName("CARDBIN")
    private String mCardbin;

    @SerializedName("CARDLASTDIGIT")
    private String mCardlastdigit;

    @SerializedName(CJRPGTransactionRequestUtils.CARD_TYPE)
    private String mCardtype;

    @SerializedName("PAYMENTMODE")
    private String mPaymentmode;

    @SerializedName("par")
    private String par;

    @SerializedName("tokenStatus")
    private String tokenStatus;

    @SerializedName("serialVersionUID")
    private final long serialVersionUID = 1;

    @SerializedName("CREDIT_CARD")
    private final String CREDIT_CARD = "Credit Card";

    @SerializedName("DEBIT_CARD")
    private final String DEBIT_CARD = "Debit Card";

    @SerializedName("CARD_XXX")
    private final String CARD_XXX = "XX ";

    public final String getBankLogo() {
        return this.bankLogo;
    }

    public final String getCARD_XXX() {
        return this.CARD_XXX;
    }

    public final String getCREDIT_CARD() {
        return this.CREDIT_CARD;
    }

    public final boolean getCard2FAStatus() {
        return this.Card2FAStatus;
    }

    public final String getCustomDisplayName() {
        return this.customDisplayName;
    }

    public final String getDEBIT_CARD() {
        return this.DEBIT_CARD;
    }

    public final String getInstOfficialName() {
        return this.instOfficialName;
    }

    public final String getMBankname() {
        return this.mBankname;
    }

    public final String getMCardID() {
        return this.mCardID;
    }

    public final String getMCardbin() {
        return this.mCardbin;
    }

    public final String getMCardlastdigit() {
        return this.mCardlastdigit;
    }

    public final String getMCardtype() {
        return this.mCardtype;
    }

    public final String getMPaymentmode() {
        return this.mPaymentmode;
    }

    public final String getPar() {
        return this.par;
    }

    public final long getSerialVersionUID() {
        return this.serialVersionUID;
    }

    public final String getTokenStatus() {
        return this.tokenStatus;
    }

    /* JADX INFO: renamed from: isCardCoft, reason: from getter */
    public final boolean getIsCardCoft() {
        return this.isCardCoft;
    }

    /* JADX INFO: renamed from: isChecked, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    /* JADX INFO: renamed from: isDisable, reason: from getter */
    public final boolean getIsDisable() {
        return this.isDisable;
    }

    /* JADX INFO: renamed from: isEligibleForCoft, reason: from getter */
    public final boolean getIsEligibleForCoft() {
        return this.isEligibleForCoft;
    }

    /* JADX INFO: renamed from: isNewCardView, reason: from getter */
    public final boolean getIsNewCardView() {
        return this.isNewCardView;
    }

    /* JADX INFO: renamed from: isProgress, reason: from getter */
    public final boolean getIsProgress() {
        return this.isProgress;
    }

    public final void setBankLogo(String str) {
        this.bankLogo = str;
    }

    public final void setCard2FAStatus(boolean z10) {
        this.Card2FAStatus = z10;
    }

    public final void setCardCoft(boolean z10) {
        this.isCardCoft = z10;
    }

    public final void setCustomDisplayName(String str) {
        this.customDisplayName = str;
    }

    public final void setDisable(boolean z10) {
        this.isDisable = z10;
    }

    public final void setEligibleForCoft(boolean z10) {
        this.isEligibleForCoft = z10;
    }

    public final void setInstOfficialName(String str) {
        this.instOfficialName = str;
    }

    public final void setMBankname(String str) {
        this.mBankname = str;
    }

    public final void setMCardID(String str) {
        this.mCardID = str;
    }

    public final void setMCardbin(String str) {
        this.mCardbin = str;
    }

    public final void setMCardlastdigit(String str) {
        this.mCardlastdigit = str;
    }

    public final void setMCardtype(String str) {
        this.mCardtype = str;
    }

    public final void setMPaymentmode(String str) {
        this.mPaymentmode = str;
    }

    public final void setNewCardView(boolean z10) {
        this.isNewCardView = z10;
    }

    public final void setPar(String str) {
        this.par = str;
    }

    public final void setProgress(boolean z10) {
        this.isProgress = z10;
    }

    public final void setTokenStatus(String str) {
        this.tokenStatus = str;
    }
}
