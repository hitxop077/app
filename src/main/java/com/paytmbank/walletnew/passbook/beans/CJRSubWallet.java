package com.paytmbank.walletnew.passbook.beans;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import p497q7.IJQvNt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u001b\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\bH\u0016J\n\u0010\"\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010#\u001a\u00020\u001d2\b\u0010$\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010%\u001a\u00020\fH\u0016J\u0010\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\fH\u0016J\n\u0010(\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010)\u001a\u00020\u001d2\b\u0010*\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010+\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010,\u001a\u00020\u001d2\b\u0010-\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010.\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010/\u001a\u00020\u001d2\b\u00100\u001a\u0004\u0018\u00010\nH\u0016J\n\u00101\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u00102\u001a\u00020\u001d2\b\u00103\u001a\u0004\u0018\u00010\nH\u0016J\b\u00104\u001a\u00020\bH\u0016J\u0010\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u00020\bH\u0016J\n\u00107\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u00108\u001a\u00020\u001d2\b\u00109\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010:\u001a\u00020\u001d2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\n\u0010;\u001a\u0004\u0018\u00010\u001aH\u0016J\n\u0010<\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010=\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010>\u001a\u00020\u001d2\b\u0010?\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010@\u001a\u00020\u0006H\u0016J\n\u0010A\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010B\u001a\u00020\u001d2\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010C\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010D\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010E\u001a\u00020\u001d2\b\u0010F\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010G\u001a\u00020HH\u0016J\b\u0010I\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/paytmbank/walletnew/passbook/beans/CJRSubWallet;", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "Lcom/paytmbank/walletnew/walletlibalias/WalletIJRPaytmBankDataModel;", "<init>", "()V", "serialVersionUID", "", "mId", "", "mDisplayName", "", "mBalance", "", "mIssuerMetadata", "mSubTitle", "mMetaData", "mExpiry", "mImageUrl", "mWalletType", "mSubWalletType", "mAccountNumber", "issuedOn", "subWalletName", "mIssuerId", "footerText", Item.KEY_TAG, "", "getAccountNumber", "setAccountNumber", "", "accountNumber", "getId", "setId", "id", "getDisplayName", "setDisplayName", "displayName", "getBalance", "setBalance", SFConstants.UPI_LITE_BALANCE, "getIssuerMetadata", "setIssuerMetadata", "issuerMetadata", "getExpiry", "setExpiry", "expiry", "getImageUrl", "setImageUrl", SFMiYa.KEY_CONTACT_IMAGEURL, "getWalletType", "setWalletType", "walletType", "getSubWalletType", "setSubWalletType", "subWalletType", "getSubTitle", "setSubTitle", "subTitle", "setTag", "getTag", "getIssuedOn", "getMetaData", "setMetaData", "metaData", "getIssuedOnTime", "getFooterText", "setFooterText", "getSubWalletName", "getmIssuerId", "setmIssuerId", AddMoneyDeepLinkConstant.QUERY_PARAMETER_ISSUER_ID, "isExpired", "", "toString", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class CJRSubWallet extends PBNetworkDataModel {

    @SerializedName("footerText")
    private String footerText;

    @SerializedName("issuedOn")
    private final String issuedOn;

    @SerializedName("accountNumber")
    private String mAccountNumber;

    @SerializedName(SFConstants.UPI_LITE_BALANCE)
    private double mBalance;

    @SerializedName("displayName")
    private String mDisplayName;

    @SerializedName("expiry")
    private String mExpiry;

    @SerializedName("id")
    private int mId;

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGEURL)
    private String mImageUrl;

    @SerializedName(AddMoneyDeepLinkConstant.QUERY_PARAMETER_ISSUER_ID)
    private String mIssuerId;

    @SerializedName("issuerMetadata")
    private String mIssuerMetadata;

    @SerializedName("mMetaData")
    private String mMetaData;

    @SerializedName("mSubTitle")
    private String mSubTitle;

    @SerializedName("subWalletType")
    private int mSubWalletType;

    @SerializedName("walletType")
    private String mWalletType;
    private final long serialVersionUID = 1;

    @SerializedName("subWalletName")
    private final String subWalletName;

    @SerializedName(Item.KEY_TAG)
    private Object tag;

    /* JADX INFO: renamed from: getAccountNumber, reason: from getter */
    public String getMAccountNumber() {
        return this.mAccountNumber;
    }

    /* JADX INFO: renamed from: getBalance, reason: from getter */
    public double getMBalance() {
        return this.mBalance;
    }

    public String getDisplayName() {
        return (StringsKt.equals(SFMiYa.URL_TYPE_GAMEPIND, this.mIssuerMetadata, true) && getMSubWalletType() == 7) ? "Gamepind Bonus" : this.mDisplayName;
    }

    /* JADX INFO: renamed from: getExpiry, reason: from getter */
    public String getMExpiry() {
        return this.mExpiry;
    }

    public String getFooterText() {
        return this.footerText;
    }

    /* JADX INFO: renamed from: getId, reason: from getter */
    public int getMId() {
        return this.mId;
    }

    /* JADX INFO: renamed from: getImageUrl, reason: from getter */
    public String getMImageUrl() {
        return this.mImageUrl;
    }

    public String getIssuedOn() {
        return this.issuedOn;
    }

    public long getIssuedOnTime() {
        if (IJQvNt.aXYSYCVY(getIssuedOn())) {
            return 0L;
        }
        try {
            return new SimpleDateFormat("dd-MM-yyyy").parse(getIssuedOn()).getTime();
        } catch (ParseException unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: getIssuerMetadata, reason: from getter */
    public String getMIssuerMetadata() {
        return this.mIssuerMetadata;
    }

    /* JADX INFO: renamed from: getMetaData, reason: from getter */
    public String getMMetaData() {
        return this.mMetaData;
    }

    /* JADX INFO: renamed from: getSubTitle, reason: from getter */
    public String getMSubTitle() {
        return this.mSubTitle;
    }

    public String getSubWalletName() {
        return this.subWalletName;
    }

    /* JADX INFO: renamed from: getSubWalletType, reason: from getter */
    public int getMSubWalletType() {
        return this.mSubWalletType;
    }

    public Object getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: getWalletType, reason: from getter */
    public String getMWalletType() {
        return this.mWalletType;
    }

    /* JADX INFO: renamed from: getmIssuerId, reason: from getter */
    public String getMIssuerId() {
        return this.mIssuerId;
    }

    public boolean isExpired() {
        if (IJQvNt.aXYSYCVY(this.mExpiry)) {
            return false;
        }
        try {
            return System.currentTimeMillis() > new SimpleDateFormat("dd-MM-yyyy").parse(this.mExpiry).getTime();
        } catch (ParseException unused) {
        }
    }

    public void setAccountNumber(String accountNumber) {
        this.mAccountNumber = accountNumber;
    }

    public void setBalance(double balance) {
        this.mBalance = balance;
    }

    public void setDisplayName(String displayName) {
        this.mDisplayName = displayName;
    }

    public void setExpiry(String expiry) {
        this.mExpiry = expiry;
    }

    public void setFooterText(String footerText) {
        this.footerText = footerText;
    }

    public void setId(int id2) {
        this.mId = id2;
    }

    public void setImageUrl(String imageUrl) {
        this.mImageUrl = imageUrl;
    }

    public void setIssuerMetadata(String issuerMetadata) {
        this.mIssuerMetadata = issuerMetadata;
    }

    public void setMetaData(String metaData) {
        this.mMetaData = metaData;
    }

    public void setSubTitle(String subTitle) {
        this.mSubTitle = subTitle;
    }

    public void setSubWalletType(int subWalletType) {
        this.mSubWalletType = subWalletType;
    }

    public void setTag(Object tag) {
        this.tag = tag;
    }

    public void setWalletType(String walletType) {
        this.mWalletType = walletType;
    }

    public void setmIssuerId(String issuerId) {
        this.mIssuerId = issuerId;
    }

    public String toString() {
        new Gson().toJson(this);
        return super.toString();
    }
}
