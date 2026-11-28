package com.paytmbank.paymentsBank.utils;

import G8.IGmZk;
import android.graphics.Bitmap;
import android.net.Uri;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class PDCSingletonHolder {
    private static PDCSingletonHolder instance;
    private Bitmap cardBitmap;
    private String deeplink;
    private String fdId;
    private String gotoScreen;
    private IGmZk h5CallBack;
    private boolean isResetBankLogin;
    private String orderId;
    private String qrCodeId;
    private boolean tokenRefreshInNative;

    private PDCSingletonHolder() {
    }

    public static PDCSingletonHolder getInstance() {
        if (instance == null) {
            instance = new PDCSingletonHolder();
        }
        return instance;
    }

    public Bitmap getCardBitmap() {
        return this.cardBitmap;
    }

    public String getDeeplink() {
        return this.deeplink;
    }

    public String getFdId() {
        return this.fdId;
    }

    public String getFeatureType() {
        if (getDeeplink() == null) {
            return "bank_landing";
        }
        Uri uri = Uri.parse(getDeeplink());
        return uri.getQueryParameter("featuretype") != null ? uri.getQueryParameter("featuretype") : "bank_landing";
    }

    public String getGotoScreen() {
        return this.gotoScreen;
    }

    public IGmZk getH5CallBack() {
        return this.h5CallBack;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getQrCodeId() {
        return this.qrCodeId;
    }

    public String getSource() {
        if (getDeeplink() == null) {
            return CJRConstants.APP;
        }
        Uri uri = Uri.parse(getDeeplink());
        return uri.getQueryParameter("source") != null ? uri.getQueryParameter("source") : CJRConstants.APP;
    }

    public boolean isResetBankLogin() {
        return this.isResetBankLogin;
    }

    public boolean isTokenRefreshInNative() {
        return this.tokenRefreshInNative;
    }

    public void setCardBitmap(Bitmap bitmap) {
        this.cardBitmap = bitmap;
    }

    public void setDeeplink(String str) {
        this.deeplink = str;
    }

    public void setFdId(String str) {
        this.fdId = str;
    }

    public void setGotoScreen(String str) {
        this.gotoScreen = str;
    }

    public void setH5CallBack(IGmZk iGmZk) {
        this.h5CallBack = iGmZk;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setQrCodeId(String str) {
        this.qrCodeId = str;
    }

    public void setResetBankLogin(boolean z10) {
        this.isResetBankLogin = z10;
    }

    public void setTokenRefreshInNative(boolean z10) {
        this.tokenRefreshInNative = z10;
    }
}
