package net.one97.paytm.profilecard.entity;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class W7Cnq5 implements Serializable {
    String ctaText;
    String ctaUrl;
    boolean isValidQR;
    String name;
    int nameType;
    byte[] qrBitmap;
    boolean resetWidget;

    public String getCtaText() {
        return this.ctaText;
    }

    public String getCtaUrl() {
        return this.ctaUrl;
    }

    public String getName() {
        return this.name;
    }

    public int getNameType() {
        return this.nameType;
    }

    public byte[] getQrBitmap() {
        return this.qrBitmap;
    }

    public boolean isResetWidget() {
        return this.resetWidget;
    }

    public boolean isValidQR() {
        return this.isValidQR;
    }

    public void setCtaText(String str) {
        this.ctaText = str;
    }

    public void setCtaUrl(String str) {
        this.ctaUrl = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNameType(int i10) {
        this.nameType = i10;
    }

    public void setQrBitmap(byte[] bArr) {
        this.qrBitmap = bArr;
    }

    public void setResetWidget(boolean z10) {
        this.resetWidget = z10;
    }

    public void setValidQR(boolean z10) {
        this.isValidQR = z10;
    }
}
