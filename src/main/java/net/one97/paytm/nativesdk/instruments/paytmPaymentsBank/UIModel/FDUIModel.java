package net.one97.paytm.nativesdk.instruments.paytmPaymentsBank.UIModel;

import java.util.List;
import kotlin.Metadata;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0011\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/UIModel/FDUIModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "rowList", "", "Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/UIModel/FDUIModel$WidgetRowItem;", "getRowList", "()Ljava/util/List;", "setRowList", "(Ljava/util/List;)V", "footerItem", "Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/UIModel/FDUIModel$WidgetFooterItem;", "getFooterItem", "()Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/UIModel/FDUIModel$WidgetFooterItem;", "setFooterItem", "(Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/UIModel/FDUIModel$WidgetFooterItem;)V", "WidgetRowItem", "WidgetFooterItem", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FDUIModel implements IJRDataModel {
    public static final int $stable = 8;
    private WidgetFooterItem footerItem;
    private List<WidgetRowItem> rowList;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/UIModel/FDUIModel$WidgetFooterItem;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "leftText", "", "getLeftText", "()Ljava/lang/String;", "setLeftText", "(Ljava/lang/String;)V", "rightText", "getRightText", "setRightText", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WidgetFooterItem implements IJRDataModel {
        public static final int $stable = 8;
        private String leftText = "";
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
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/paytmPaymentsBank/UIModel/FDUIModel$WidgetRowItem;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "image", "", "getImage", "()Ljava/lang/Integer;", "setImage", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "rightText", "", "getRightText", "()Ljava/lang/String;", "setRightText", "(Ljava/lang/String;)V", "leftTitle", "getLeftTitle", "setLeftTitle", "leftSubTitle", "getLeftSubTitle", "setLeftSubTitle", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class WidgetRowItem implements IJRDataModel {
        public static final int $stable = 8;
        private Integer image;
        private String rightText = "";
        private String leftTitle = "";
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

    public final WidgetFooterItem getFooterItem() {
        return this.footerItem;
    }

    public final List<WidgetRowItem> getRowList() {
        return this.rowList;
    }

    public final void setFooterItem(WidgetFooterItem widgetFooterItem) {
        this.footerItem = widgetFooterItem;
    }

    public final void setRowList(List<WidgetRowItem> list) {
        this.rowList = list;
    }
}
