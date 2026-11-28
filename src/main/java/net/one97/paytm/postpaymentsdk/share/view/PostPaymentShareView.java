package net.one97.paytm.postpaymentsdk.share.view;

import Tk.AXWzg4r;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.util.CllibSdkUtils;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.PaymentInstrumentTypes;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentBottomLogoType;
import net.one97.paytm.postpaymentsdk.share.model.ShareReceipt;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0016\u0010\u0010J\u0017\u0010\u0019\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/share/view/PostPaymentShareView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "zPJpxWz", "()V", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "uiData", "setReceiverImage", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentBottomLogoType;", "bottomLogoType", "rjljd6i", "(Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentBottomLogoType;)V", "data", "setData", "Lnet/one97/paytm/postpaymentsdk/share/model/ShareReceipt;", "shareReceiptData", "setPayerData", "(Lnet/one97/paytm/postpaymentsdk/share/model/ShareReceipt;)V", "i2VlO", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "uiDataModel", "LTk/AXWzg4r;", "zigsCJW", "Lkotlin/Lazy;", "getBinding", "()LTk/AXWzg4r;", "binding", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PostPaymentShareView extends CardView {

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public PostPaymentTransactionUIDataModel uiDataModel;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy binding;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements B7.RFQ3AA8 {
        public MY3jR() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            ImageView imageView;
            ImageView imageView2;
            PostPaymentShareView.this.getBinding();
            PostPaymentShareView postPaymentShareView = PostPaymentShareView.this;
            AXWzg4r binding = postPaymentShareView.getBinding();
            if (binding != null && (imageView2 = binding.jjhZYMmG) != null) {
                imageView2.setImageDrawable(drawable);
            }
            AXWzg4r binding2 = postPaymentShareView.getBinding();
            if (binding2 == null || (imageView = binding2.jjhZYMmG) == null) {
                return;
            }
            p236hl.MY3jR.eszJ2B0a.qLLw0g(imageView);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            ImageView imageView;
            PostPaymentShareView.this.getBinding();
            AXWzg4r binding = PostPaymentShareView.this.getBinding();
            if (binding == null || (imageView = binding.jjhZYMmG) == null) {
                return;
            }
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(imageView);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentShareView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AXWzg4r getBinding() {
        return (AXWzg4r) this.binding.getValue();
    }

    public static final AXWzg4r oZ7qYn(Context context, PostPaymentShareView postPaymentShareView) {
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        return AXWzg4r.eLbhX59K((LayoutInflater) systemService, postPaymentShareView, true);
    }

    private final void rjljd6i(PostPaymentBottomLogoType bottomLogoType) {
        ImageView imageView;
        Context context;
        AXWzg4r binding = getBinding();
        if (binding == null || (imageView = binding.jjhZYMmG) == null || (context = imageView.getContext()) == null) {
            return;
        }
        CllibSdkUtils cllibSdkUtils = CllibSdkUtils.INSTANCE;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        cllibSdkUtils.getCommonPoweredByLogo(context, postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getPspName() : null, O5Z56VT6.eszJ2B0a.o2Yc6s8(bottomLogoType), Q7.N1vNRFSd.zDWsfFRp.eszJ2B0a().uTIfLNK0(), new MY3jR());
    }

    private final void setReceiverImage(PostPaymentTransactionUIDataModel uiData) {
        HashMap<String, String> extraInfo;
        HashMap<String, String> extraInfo2;
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        ImageView receiverInstrumentLogoIv = getBinding().lw3QOa;
        Intrinsics.checkNotNullExpressionValue(receiverInstrumentLogoIv, "receiverInstrumentLogoIv");
        String str = null;
        String receiversImage = uiData != null ? uiData.getReceiversImage() : null;
        TextView receiverInitialsTv = getBinding().sRtu3PUY;
        Intrinsics.checkNotNullExpressionValue(receiverInitialsTv, "receiverInitialsTv");
        String receiversName = uiData != null ? uiData.getReceiversName() : null;
        String str2 = (uiData == null || (extraInfo2 = uiData.getExtraInfo()) == null) ? null : extraInfo2.get("profile_bg_color");
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null && (extraInfo = postPaymentTransactionUIDataModel.getExtraInfo()) != null) {
            str = extraInfo.get(PostPaymentConstants.KEY_PROFILE_TEXT_COLOR);
        }
        o5z56vt6.hk3cm(receiverInstrumentLogoIv, receiversImage, receiverInitialsTv, receiversName, str2, str, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x012e  */
    private final void zPJpxWz() {
        String string;
        String str;
        ArrayList<String> bottomLogos;
        ArrayList<String> bottomLogos2;
        ArrayList<String> bottomLogos3;
        String poweredByLogoUrl;
        String poweredByLogoUrl2;
        Drawable drawableOsx7Pl0E;
        TxnMeta txnMeta;
        TxnReferenceInfo txnReferenceInfo;
        setVisibility(4);
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null) {
            p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
            View relLightBlue = getBinding().xINpNt2d.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(relLightBlue, "relLightBlue");
            View relDarkBlue = getBinding().xINpNt2d.gmzPK;
            Intrinsics.checkNotNullExpressionValue(relDarkBlue, "relDarkBlue");
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            o5z56vt6.eszJ2B0a(relLightBlue, relDarkBlue, context);
            AXWzg4r binding = getBinding();
            if (getBinding().bBHqyf.getContext() != null) {
                if (Q7.N1vNRFSd.zDWsfFRp.eszJ2B0a().uTIfLNK0()) {
                    getBinding().bBHqyf.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Kc.N1vNRFSd.ic_paytm_inverse));
                } else {
                    getBinding().bBHqyf.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Kc.N1vNRFSd.ic_paytm));
                }
            }
            binding.zYD7SXW6.setText(getContext().getString(Sk.GU39Hcg.rupees_with_amount, postPaymentTransactionUIDataModel.getAmountInInr()));
            TextView textView = binding.gmzPK;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string2 = getContext().getString(Sk.GU39Hcg.pps_amount_in_words_placeholder);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{net.one97.paytm.postpaymentsdk.share.util.MY3jR.eszJ2B0a.aXYSYCVY(postPaymentTransactionUIDataModel.getAmountInInr())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView.setText(str2);
            O5Z56VT6 o5z56vt7 = O5Z56VT6.eszJ2B0a;
            String string3 = getBinding().zYD7SXW6.getText().toString();
            Context context2 = getBinding().zYD7SXW6.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            O5Z56VT6.yiLiUsMh(o5z56vt7, string3, context2, null, getBinding().zYD7SXW6, false, 16, null);
            TextView textView2 = binding.qLTwSRg;
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            textView2.setText(mY3jR.rJCQt16(postPaymentTransactionUIDataModel.getReceiversName()));
            TextView receiverInstrumentDesTv = binding.ytgMq;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentDesTv, "receiverInstrumentDesTv");
            p297jl.N1vNRFSd n1vNRFSd = p297jl.N1vNRFSd.eszJ2B0a;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            mY3jR.zPJpxWz(receiverInstrumentDesTv, n1vNRFSd.rJCQt16(context3, postPaymentTransactionUIDataModel.getReceiverInstrumentDesc(), p297jl.W7Cnq5.SHARE_RECEIPT));
            TextView textView3 = binding.ytgMq;
            CharSequence text = textView3.getText();
            if (text == null || (string = text.toString()) == null) {
                string = null;
            } else {
                if (!(string.length() > 0)) {
                    string = null;
                }
            }
            textView3.setContentDescription(string);
            if (!TextUtils.isEmpty(postPaymentTransactionUIDataModel.getTxnMessage()) && !StringsKt.equals(postPaymentTransactionUIDataModel.getTxnMessage(), "NA", true)) {
                str = "\"" + postPaymentTransactionUIDataModel.getTxnMessage() + "\"";
            } else if (!TextUtils.isEmpty(postPaymentTransactionUIDataModel.getTxnMessage()) || TextUtils.isEmpty(postPaymentTransactionUIDataModel.getCommentMessage())) {
                str = "";
            } else {
                str = "\"" + postPaymentTransactionUIDataModel.getCommentMessage() + "\"";
            }
            if (str.length() == 0) {
                TextView commentTv = binding.fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(commentTv, "commentTv");
                mY3jR.eszJ2B0a(commentTv);
            } else {
                binding.fdmP9GD.setText(str);
                TextView commentTv2 = binding.fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(commentTv2, "commentTv");
                mY3jR.qLLw0g(commentTv2);
            }
            binding.vskcqLTQ.setText(o5z56vt7.getDateFromMiliSeconds(Long.valueOf(o5z56vt7.lLajV96G(postPaymentTransactionUIDataModel.getTimeStamp())), "dd MMM yyyy , hh:mm aa"));
            ArrayList<TxnMeta> txnMeta2 = postPaymentTransactionUIDataModel.getTxnMeta();
            if (txnMeta2 != null && (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta2)) != null && (txnReferenceInfo = txnMeta.getTxnReferenceInfo()) != null) {
                binding.kEFka3.setText(o5z56vt7.akPTh9t(txnReferenceInfo.getReferenceLabel(), txnReferenceInfo.getReferenceNo()));
            }
            setReceiverImage(postPaymentTransactionUIDataModel);
            Wk.MY3jR mY3jR2 = Wk.MY3jR.eszJ2B0a;
            if (!mY3jR2.sxIF4R1() || !mY3jR2.jwHWK()) {
                ImageView txtPoweredBylogo = getBinding().jjhZYMmG;
                Intrinsics.checkNotNullExpressionValue(txtPoweredBylogo, "txtPoweredBylogo");
                mY3jR.eszJ2B0a(txtPoweredBylogo);
                return;
            }
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.uiDataModel;
            if ((postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getPpsPaymnetInstrumentType() : null) == PaymentInstrumentTypes.UpiCircle && (drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.ic_upi_circle_logo)) != null) {
                getBinding().jjhZYMmG.setImageDrawable(drawableOsx7Pl0E);
                ImageView txtPoweredBylogo2 = getBinding().jjhZYMmG;
                Intrinsics.checkNotNullExpressionValue(txtPoweredBylogo2, "txtPoweredBylogo");
                mY3jR.qLLw0g(txtPoweredBylogo2);
                return;
            }
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel3 = this.uiDataModel;
            if (postPaymentTransactionUIDataModel3 != null && (poweredByLogoUrl = postPaymentTransactionUIDataModel3.getPoweredByLogoUrl()) != null && (!StringsKt.isBlank(poweredByLogoUrl))) {
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel4 = this.uiDataModel;
                if (postPaymentTransactionUIDataModel4 == null || (poweredByLogoUrl2 = postPaymentTransactionUIDataModel4.getPoweredByLogoUrl()) == null) {
                    return;
                }
                Context context4 = getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                o5z56vt7.vY04b(context4, poweredByLogoUrl2, getBinding().jjhZYMmG);
                return;
            }
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel5 = this.uiDataModel;
            if (postPaymentTransactionUIDataModel5 != null && (bottomLogos3 = postPaymentTransactionUIDataModel5.getBottomLogos()) != null && bottomLogos3.contains("UPI")) {
                rjljd6i(PostPaymentBottomLogoType.UPI);
                return;
            }
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel6 = this.uiDataModel;
            if (postPaymentTransactionUIDataModel6 != null && (bottomLogos2 = postPaymentTransactionUIDataModel6.getBottomLogos()) != null && bottomLogos2.contains("UPI_RUPAY")) {
                rjljd6i(PostPaymentBottomLogoType.UPI_RUPAY);
                return;
            }
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel7 = this.uiDataModel;
            if (postPaymentTransactionUIDataModel7 != null && (bottomLogos = postPaymentTransactionUIDataModel7.getBottomLogos()) != null && bottomLogos.contains("UPI_AUTOPAY")) {
                rjljd6i(PostPaymentBottomLogoType.UPI_AUTOPAY);
                return;
            }
            ImageView txtPoweredBylogo3 = getBinding().jjhZYMmG;
            Intrinsics.checkNotNullExpressionValue(txtPoweredBylogo3, "txtPoweredBylogo");
            mY3jR.eszJ2B0a(txtPoweredBylogo3);
        }
    }

    public final void setData(PostPaymentTransactionUIDataModel data) {
        if (data == null) {
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(this);
        } else {
            this.uiDataModel = data;
            zPJpxWz();
        }
    }

    public final void setPayerData(ShareReceipt shareReceiptData) {
        String string;
        p297jl.XbU7b.eszJ2B0a.oZ7qYn(shareReceiptData);
        if (shareReceiptData != null) {
            AXWzg4r binding = getBinding();
            TextView textView = binding.lxTJQA;
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            textView.setText(mY3jR.rJCQt16(shareReceiptData.getSenderName()));
            TextView senderInstrumentDesTv = binding.gzG2nSGx;
            Intrinsics.checkNotNullExpressionValue(senderInstrumentDesTv, "senderInstrumentDesTv");
            p297jl.N1vNRFSd n1vNRFSd = p297jl.N1vNRFSd.eszJ2B0a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            mY3jR.zPJpxWz(senderInstrumentDesTv, n1vNRFSd.rJCQt16(context, shareReceiptData.getSenderInstrumentDesc(), p297jl.W7Cnq5.SHARE_RECEIPT));
            TextView textView2 = binding.gzG2nSGx;
            CharSequence text = textView2.getText();
            String str = null;
            if (text != null && (string = text.toString()) != null) {
                if (string.length() > 0) {
                    str = string;
                }
            }
            textView2.setContentDescription(str);
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            ImageView senderInstrumentLogoIv = getBinding().aunfN;
            Intrinsics.checkNotNullExpressionValue(senderInstrumentLogoIv, "senderInstrumentLogoIv");
            String senderLogoURL = shareReceiptData.getSenderLogoURL();
            TextView senderInitialsTv = getBinding().nhkrxQ;
            Intrinsics.checkNotNullExpressionValue(senderInitialsTv, "senderInitialsTv");
            o5z56vt6.hk3cm(senderInstrumentLogoIv, senderLogoURL, senderInitialsTv, shareReceiptData.getSenderName(), null, null, null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentShareView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PostPaymentShareView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostPaymentShareView(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.share.view.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PostPaymentShareView.oZ7qYn(context, this);
            }
        });
    }
}
