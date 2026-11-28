package net.one97.paytm.nativesdk.orflow.promo.model;

import java.util.ArrayList;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.common.model.TwoFAConfig;
import net.one97.paytm.nativesdk.instruments.upipush.model.VpaBankAccountDetail;
import net.one97.paytm.nativesdk.paymethods.model.fetchBalance.CJRFetchBalanceResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PromoPayOptionAdapterParam {
    private int VIEWTYPE;
    private TwoFAConfig WalletTwoFAConfig;
    private String cardNumber;
    private int cardSizeMinimum;
    private int cardSizeShouldBe;
    private BaseDataModel data;
    private CJRFetchBalanceResponse fetchBalanceResponse;
    private String inputError;
    private boolean isSelected;
    private String mode;
    private ArrayList<PromoPayOptionAdapterParam> nbTopBankList;
    private String nonPromoErrorMessage;
    private String promoErrorMessage;
    private int sortingOrder;
    private boolean supportsBothCreditAndDebitCard;
    private TransactionType transactionType;
    private String upiAddress;
    private Double upiWalletBalance;
    private VpaBankAccountDetail vpaBankAccountDetail;
    private String walletDisableErrorMessage;
    private NetworkCallState networkCallState = NetworkCallState.Default;
    private double walletBalance = 0.0d;
    private boolean isWalletDisabled = false;
    private Boolean userWalletReactivation = Boolean.FALSE;
    private Boolean shouldContinueReactivation = Boolean.TRUE;
    private Double upiBankBalance = null;
    private boolean isVpaDisabled = false;
    private boolean isUpiWalletSynced = false;
    private boolean isUpiWalletSyncedFailed = false;
    private boolean isUpiWalletSyncCalled = false;

    /* JADX INFO: compiled from: Obfuscated */
    public enum NetworkCallState {
        Default,
        Processing,
        Success,
        Failed
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum TransactionType {
        UserInput,
        NonUserInput
    }

    public PromoPayOptionAdapterParam(int i10, BaseDataModel baseDataModel) {
        this.data = baseDataModel;
        this.VIEWTYPE = i10;
    }

    public String getCardNumber() {
        String str = this.cardNumber;
        return str == null ? str : str.replace(SDKConstants.cardNumberSpace.toString(), "").replaceAll("....(?!$)", "$0 ");
    }

    public int getCardSizeMinimum() {
        return this.cardSizeMinimum;
    }

    public int getCardSizeShouldBe() {
        return this.cardSizeShouldBe;
    }

    public BaseDataModel getData() {
        return this.data;
    }

    public CJRFetchBalanceResponse getFetchBalanceResponse() {
        return this.fetchBalanceResponse;
    }

    public String getInputError() {
        return this.inputError;
    }

    public String getMode() {
        return this.mode;
    }

    public ArrayList<PromoPayOptionAdapterParam> getNbTopBankList() {
        return this.nbTopBankList;
    }

    public NetworkCallState getNetworkCallState() {
        return this.networkCallState;
    }

    public String getNonPromoErrorMessage() {
        return this.nonPromoErrorMessage;
    }

    public String getPromoErrorMessage() {
        return this.promoErrorMessage;
    }

    public Boolean getShouldContinueReactivation() {
        return this.shouldContinueReactivation;
    }

    public int getSortingOrder() {
        return this.sortingOrder;
    }

    public TransactionType getTransactionType() {
        return this.transactionType;
    }

    public String getUpiAddress() {
        return this.upiAddress;
    }

    public Double getUpiBankBalance() {
        return this.upiBankBalance;
    }

    public Double getUpiWalletBalance() {
        return this.upiWalletBalance;
    }

    public Boolean getUserWalletReactivation() {
        return this.userWalletReactivation;
    }

    public int getVIEWTYPE() {
        return this.VIEWTYPE;
    }

    public VpaBankAccountDetail getVpaBankAccountDetail() {
        return this.vpaBankAccountDetail;
    }

    public double getWalletBalance() {
        return this.walletBalance;
    }

    public String getWalletDisableErrorMessage() {
        return this.walletDisableErrorMessage;
    }

    public TwoFAConfig getWalletTwoFAConfig() {
        return this.WalletTwoFAConfig;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public boolean isSupportsBothCreditAndDebitCard() {
        return this.supportsBothCreditAndDebitCard;
    }

    public boolean isUpiWalletSyncCalled() {
        return this.isUpiWalletSyncCalled;
    }

    public boolean isUpiWalletSynced() {
        return this.isUpiWalletSynced;
    }

    public boolean isUpiWalletSyncedFailed() {
        return this.isUpiWalletSyncedFailed;
    }

    public boolean isVpaDisabled() {
        return this.isVpaDisabled;
    }

    public boolean isWalletDisabled() {
        return this.isWalletDisabled;
    }

    public void setCardNumber(String str) {
        this.cardNumber = str;
    }

    public void setCardSizeMinimum(int i10) {
        this.cardSizeMinimum = i10;
    }

    public void setCardSizeShouldBe(int i10) {
        this.cardSizeShouldBe = i10;
    }

    public void setData(BaseDataModel baseDataModel) {
        this.data = baseDataModel;
    }

    public void setFetchBalanceResponse(CJRFetchBalanceResponse cJRFetchBalanceResponse) {
        this.fetchBalanceResponse = cJRFetchBalanceResponse;
    }

    public void setInputError(String str) {
        this.inputError = str;
    }

    public void setMode(String str) {
        this.mode = str;
    }

    public void setNbTopBankList(ArrayList<PromoPayOptionAdapterParam> arrayList) {
        this.nbTopBankList = arrayList;
    }

    public void setNetworkCallState(NetworkCallState networkCallState) {
        this.networkCallState = networkCallState;
    }

    public void setNonPromoErrorMessage(String str) {
        this.nonPromoErrorMessage = str;
    }

    public void setPromoErrorMessage(String str) {
        this.promoErrorMessage = str;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public void setShouldContinueReactivation(Boolean bool) {
        this.shouldContinueReactivation = bool;
    }

    public void setSortingOrder(int i10) {
        this.sortingOrder = i10;
    }

    public void setSupportsBothCreditAndDebitCard(boolean z10) {
        this.supportsBothCreditAndDebitCard = z10;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public void setUpiAddress(String str) {
        this.upiAddress = str;
    }

    public void setUpiBankBalance(Double d10) {
        this.upiBankBalance = d10;
    }

    public void setUpiWalletBalance(Double d10) {
        this.upiWalletBalance = d10;
    }

    public void setUpiWalletSyncCalled(boolean z10) {
        this.isUpiWalletSyncCalled = z10;
    }

    public void setUpiWalletSynced(boolean z10) {
        this.isUpiWalletSynced = z10;
    }

    public void setUpiWalletSyncedFailed(boolean z10) {
        this.isUpiWalletSyncedFailed = z10;
    }

    public void setUserWalletReactivation(Boolean bool) {
        this.userWalletReactivation = bool;
    }

    public void setVIEWTYPE(int i10) {
        this.VIEWTYPE = i10;
    }

    public void setVpaBankAccountDetail(VpaBankAccountDetail vpaBankAccountDetail) {
        this.vpaBankAccountDetail = vpaBankAccountDetail;
    }

    public void setVpaDisabled(boolean z10) {
        this.isVpaDisabled = z10;
    }

    public void setWalletBalance(double d10) {
        this.walletBalance = d10;
    }

    public void setWalletDisableErrorMessage(String str) {
        this.walletDisableErrorMessage = str;
    }

    public void setWalletDisabled(boolean z10) {
        this.isWalletDisabled = z10;
    }

    public void setWalletTwoFAConfig(TwoFAConfig twoFAConfig) {
        this.WalletTwoFAConfig = twoFAConfig;
    }
}
