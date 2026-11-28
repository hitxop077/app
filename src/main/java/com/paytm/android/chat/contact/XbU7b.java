package com.paytm.android.chat.contact;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class XbU7b implements Serializable, Cloneable {
    private String featureJson;
    private boolean isSelected;
    private String mContactId;
    private boolean mIsHeading;
    private String mName;
    private String mPhnNo;
    private String mPhotoUri;
    private String userId;
    private boolean isValidUser = true;
    private boolean isDividerVisible = false;

    public XbU7b(String str, String str2, String str3, String str4, boolean z10, String str5) {
        this.mName = str;
        this.mPhnNo = str2;
        this.mPhotoUri = str3;
        this.mContactId = str4;
        this.mIsHeading = z10;
        this.featureJson = str5;
    }

    public Object clone() throws CloneNotSupportedException {
        try {
            return (XbU7b) super.clone();
        } catch (CloneNotSupportedException unused) {
            XbU7b xbU7b = new XbU7b(this.mName, this.mPhnNo, this.mPhotoUri, this.mContactId, this.mIsHeading, this.featureJson);
            xbU7b.setValidUser(this.isValidUser);
            xbU7b.setSelected(this.isSelected);
            xbU7b.setUserId(this.userId);
            xbU7b.setDividerVisible(this.isDividerVisible);
            return xbU7b;
        }
    }

    public String getContactId() {
        return this.mContactId;
    }

    public String getFeatureJson() {
        return this.featureJson;
    }

    public String getName() {
        return this.mName;
    }

    public String getPhnNo() {
        return this.mPhnNo;
    }

    public String getPhotoUri() {
        return this.mPhotoUri;
    }

    public String getUserId() {
        return this.userId;
    }

    public boolean isDividerVisible() {
        return this.isDividerVisible;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public boolean isValidUser() {
        return this.isValidUser;
    }

    public boolean ismIsHeading() {
        return this.mIsHeading;
    }

    public void setContactId(String str) {
        this.mContactId = str;
    }

    public void setDividerVisible(boolean z10) {
        this.isDividerVisible = z10;
    }

    public void setFeatureJson(String str) {
        this.featureJson = str;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public void setValidUser(boolean z10) {
        this.isValidUser = z10;
    }

    public void setmPhotoUri(String str) {
        this.mPhotoUri = str;
    }

    public XbU7b(String str, String str2, String str3, String str4, boolean z10) {
        this.mName = str;
        this.mPhnNo = str2;
        this.mPhotoUri = str3;
        this.mContactId = str4;
        this.mIsHeading = z10;
    }
}
