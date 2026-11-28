package com.paytmbank.paymentsBank.twofa;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel;", "", "<init>", "()V", "", "Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel$PBWidgetRowItem;", "rowList", "Ljava/util/List;", "getRowList", "()Ljava/util/List;", "setRowList", "(Ljava/util/List;)V", "Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel$PBWidgetFooterItem;", "footerItem", "Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel$PBWidgetFooterItem;", "getFooterItem", "()Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel$PBWidgetFooterItem;", "setFooterItem", "(Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel$PBWidgetFooterItem;)V", "", "isShowBackButton", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setShowBackButton", "(Ljava/lang/Boolean;)V", "PBWidgetRowItem", "PBWidgetFooterItem", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PB2FAWidgetModel implements Serializable {

    @SerializedName("footerItem")
    private PBWidgetFooterItem footerItem;

    @SerializedName("isShowBackButton")
    private Boolean isShowBackButton = Boolean.TRUE;

    @SerializedName("rowList")
    private List<PBWidgetRowItem> rowList;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel$PBWidgetFooterItem;", "", "<init>", "()V", "", "leftText", "Ljava/lang/String;", "getLeftText", "()Ljava/lang/String;", "setLeftText", "(Ljava/lang/String;)V", "rightText", "getRightText", "setRightText", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PBWidgetFooterItem implements Serializable {

        @SerializedName("leftText")
        private String leftText = "";

        @SerializedName("rightText")
        private String rightText = "";

        public final String getLeftText() {
            return this.leftText;
        }

        public final String getRightText() {
            return this.rightText;
        }

        public final void setLeftText(String str) {
            this.leftText = str;
        }

        public final void setRightText(String str) {
            this.rightText = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0015\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/paytmbank/paymentsBank/twofa/PB2FAWidgetModel$PBWidgetRowItem;", "", "<init>", "()V", "", "image", "Ljava/lang/Integer;", "getImage", "()Ljava/lang/Integer;", "setImage", "(Ljava/lang/Integer;)V", "", "rightText", "Ljava/lang/String;", "getRightText", "()Ljava/lang/String;", "setRightText", "(Ljava/lang/String;)V", "leftTitle", "getLeftTitle", "setLeftTitle", "leftSubTitle", "getLeftSubTitle", "setLeftSubTitle", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PBWidgetRowItem implements Serializable {

        @SerializedName("image")
        private Integer image;

        @SerializedName("rightText")
        private String rightText = "";

        @SerializedName("leftTitle")
        private String leftTitle = "";

        @SerializedName("leftSubTitle")
        private String leftSubTitle = "";

        public final Integer getImage() {
            return this.image;
        }

        public final String getLeftSubTitle() {
            return this.leftSubTitle;
        }

        public final String getLeftTitle() {
            return this.leftTitle;
        }

        public final String getRightText() {
            return this.rightText;
        }

        public final void setImage(Integer num) {
            this.image = num;
        }

        public final void setLeftSubTitle(String str) {
            this.leftSubTitle = str;
        }

        public final void setLeftTitle(String str) {
            this.leftTitle = str;
        }

        public final void setRightText(String str) {
            this.rightText = str;
        }
    }

    public final PBWidgetFooterItem getFooterItem() {
        return this.footerItem;
    }

    public final List<PBWidgetRowItem> getRowList() {
        return this.rowList;
    }

    /* JADX INFO: renamed from: isShowBackButton, reason: from getter */
    public final Boolean getIsShowBackButton() {
        return this.isShowBackButton;
    }

    public final void setFooterItem(PBWidgetFooterItem pBWidgetFooterItem) {
        this.footerItem = pBWidgetFooterItem;
    }

    public final void setRowList(List<PBWidgetRowItem> list) {
        this.rowList = list;
    }

    public final void setShowBackButton(Boolean bool) {
        this.isShowBackButton = bool;
    }
}
