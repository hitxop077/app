package p297jl;

import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.PostPaymentMandateInfoDataModel;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTAType;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSourceVertical;
import net.one97.paytm.postpaymentsdk.share.model.ShareReceipt;
import net.one97.paytm.postpaymentsdk.share.model.ShareToWhatsAppModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public final String aXYSYCVY(PostPaymentMandateInfoDataModel postPaymentMandateInfoDataModel) {
        if (postPaymentMandateInfoDataModel == null) {
            return SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        String mandateType = postPaymentMandateInfoDataModel.getMandateType();
        String mandateSubType = postPaymentMandateInfoDataModel.getMandateSubType();
        ArrayList itemList = postPaymentMandateInfoDataModel.getItemList();
        return "MandateInfo(mandateType=" + mandateType + ", mandateSubType=" + mandateSubType + ", itemCount=" + (itemList != null ? itemList.size() : 0) + ")";
    }

    public final String dUI84(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return "<empty>";
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, '@', 0, false, 6, (Object) null);
        if (iIndexOf$default <= 0) {
            return zDWsfFRp(str.length());
        }
        if (iIndexOf$default < 5) {
            String strZDWsfFRp = zDWsfFRp(iIndexOf$default);
            String strSubstring = str.substring(iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strZDWsfFRp + strSubstring;
        }
        String str2 = StringsKt.first(str) + zDWsfFRp(iIndexOf$default - 1);
        String strSubstring2 = str.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        return str2 + strSubstring2;
    }

    public final String eLbhX59K(Map map) {
        if (map == null) {
            return SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        return "keys=" + map.keySet();
    }

    public final String eszJ2B0a(CTA cta) {
        if (cta == null) {
            return SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        String id2 = cta.getId();
        PostPaymentCTAType type = cta.getType();
        String deeplink = cta.getDeeplink();
        boolean z10 = deeplink == null || deeplink.length() == 0;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CTA(id=");
        sb2.append(id2);
        sb2.append(", type=");
        sb2.append(type);
        sb2.append(", hasDeeplink=");
        sb2.append(!z10);
        sb2.append(")");
        return sb2.toString();
    }

    public final String ivfTYNl(String str) {
        return (str == null || StringsKt.isBlank(str)) ? "<empty>" : "<redacted>";
    }

    public final String oZ7qYn(ShareReceipt shareReceipt) {
        if (shareReceipt == null) {
            return SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        return "ShareReceipt(isSelfTransfer=" + shareReceipt.getIsSelfTransfer() + ", senderMobile=" + osx7Pl0E(shareReceipt.getSenderMobile()) + ", senderVpa=" + dUI84(shareReceipt.getSenderVpa()) + ", receiverMobile=" + osx7Pl0E(shareReceipt.getReceiverMobile()) + ")";
    }

    public final String osx7Pl0E(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return "<empty>";
        }
        if (str.length() < 5) {
            return zDWsfFRp(str.length());
        }
        String strTakeLast = StringsKt.takeLast(str, 2);
        return zDWsfFRp(str.length() - strTakeLast.length()) + strTakeLast;
    }

    public final String rjljd6i(PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel) {
        if (postPaymentTransactionUIDataModel == null) {
            return SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        return "UIModel(txnId=" + postPaymentTransactionUIDataModel.getTxnId() + ", txnStatus=" + postPaymentTransactionUIDataModel.getTxnStatus() + ", source=" + postPaymentTransactionUIDataModel.getSource() + ", txnChannel=" + postPaymentTransactionUIDataModel.getTxnChannel() + ", amount=" + ivfTYNl(postPaymentTransactionUIDataModel.getAmountInInr()) + ", hasMandateInfo=" + (postPaymentTransactionUIDataModel.getMandateInfo() != null) + ", hasShareReceipt=" + (postPaymentTransactionUIDataModel.getShareReceipt() != null) + ")";
    }

    public final String zDWsfFRp(int i10) {
        return StringsKt.repeat(ku.XbU7b.ANY_MARKER, i10);
    }

    public final String zPJpxWz(ShareToWhatsAppModel shareToWhatsAppModel) {
        if (shareToWhatsAppModel == null) {
            return SFMiYa.ORDER_SUMMARY_STATUS_NULL;
        }
        PostPaymentSourceVertical sourceVertical = shareToWhatsAppModel.getSourceVertical();
        String strOsx7Pl0E = osx7Pl0E(shareToWhatsAppModel.getUserDetails().getPhone());
        boolean z10 = shareToWhatsAppModel.getBitmapUri() != null;
        String shareableMsg = shareToWhatsAppModel.getShareableMsg();
        return "WhatsAppModel(sourceVertical=" + sourceVertical + ", phone=" + strOsx7Pl0E + ", hasImage=" + z10 + ", hasMessage=" + (!(shareableMsg == null || shareableMsg.length() == 0)) + ")";
    }
}
