package net.one97.paytm.postpaymentsdk.share.view;

import Tk.JmXmcSi;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.cllibsdk.util.CllibSdkUtils;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.p002enum.PaymentInstrumentTypes;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentBottomLogoType;
import net.one97.paytm.postpaymentsdk.share.model.ShareReceipt;
import net.one97.paytm.postpaymentsdk.util.O5Z56VT6;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\fJ\u000f\u0010!\u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\fJ%\u0010%\u001a\u00020\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J%\u0010'\u001a\u00020\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00062\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b'\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/share/view/PostPaymentShareViewV2;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "n84TFkA9", "()V", "Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentBottomLogoType;", "bottomLogoType", "q1ORKN", "(Lnet/one97/paytm/postpaymentsdk/model/enum/PostPaymentBottomLogoType;)V", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "data", "setData", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "uiData", "Lnet/one97/paytm/postpaymentsdk/share/model/ShareReceipt;", "shareReceiptData", "setPayerData", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;Lnet/one97/paytm/postpaymentsdk/share/model/ShareReceipt;)V", "yxejkub", "LZk/VVpVRy;", "shareReceipt", "oyaOvpOs", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;LZk/VVpVRy;)V", "uTIfLNK0", "zPJpxWz", "bsO5Vo", "logoResId", "", "logoUrl", "mTWLV", "(Ljava/lang/Integer;Ljava/lang/String;)V", "jAM6dcNA", "i2VlO", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "uiDataModel", "", "zigsCJW", "Ljava/lang/CharSequence;", "shareReceiptAmountDisplayText", "LTk/JmXmcSi;", "ca3iT", "Lkotlin/Lazy;", "getBinding", "()LTk/JmXmcSi;", "binding", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PostPaymentShareViewV2 extends CardView {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy binding;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public PostPaymentTransactionUIDataModel uiDataModel;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public CharSequence shareReceiptAmountDisplayText;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            PostPaymentShareViewV2.this.getBinding().lxTJQA.setImageDrawable(drawable);
            PostPaymentShareViewV2.this.getBinding().lxTJQA.setVisibility(0);
            PostPaymentShareViewV2.this.bsO5Vo();
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            PostPaymentShareViewV2.this.getBinding().lxTJQA.setVisibility(8);
            PostPaymentShareViewV2.this.bsO5Vo();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements B7.RFQ3AA8 {
        public final /* synthetic */ PostPaymentShareViewV2 aXYSYCVY;
        public final /* synthetic */ String eszJ2B0a;

        public LNd998w(String str, PostPaymentShareViewV2 postPaymentShareViewV2) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = postPaymentShareViewV2;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            if (drawable != null) {
                PostPaymentShareViewV2 postPaymentShareViewV2 = this.aXYSYCVY;
                postPaymentShareViewV2.getBinding().qLTwSRg.setImageDrawable(drawable);
                postPaymentShareViewV2.getBinding().qLTwSRg.setVisibility(0);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.aXYSYCVY.getBinding().qLTwSRg.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements View.OnLayoutChangeListener {
        public final /* synthetic */ TextView njNibPNp;
        public final /* synthetic */ CharSequence vo5p9AUA;

        public MY3jR(TextView textView, CharSequence charSequence) {
            this.njNibPNp = textView;
            this.vo5p9AUA = charSequence;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            int width = (this.njNibPNp.getWidth() - this.njNibPNp.getPaddingLeft()) - this.njNibPNp.getPaddingRight();
            if (width > 0) {
                CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.vo5p9AUA, this.njNibPNp.getPaint(), width, TextUtils.TruncateAt.END);
                if (TextUtils.equals(charSequenceEllipsize, this.vo5p9AUA)) {
                    return;
                }
                this.njNibPNp.setText(charSequenceEllipsize);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements B7.RFQ3AA8 {
        public final /* synthetic */ PostPaymentShareViewV2 aXYSYCVY;
        public final /* synthetic */ String eszJ2B0a;

        public RFQ3AA8(String str, PostPaymentShareViewV2 postPaymentShareViewV2) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = postPaymentShareViewV2;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            if (drawable != null) {
                PostPaymentShareViewV2 postPaymentShareViewV2 = this.aXYSYCVY;
                postPaymentShareViewV2.getBinding().cOkM2.setImageDrawable(drawable);
                postPaymentShareViewV2.getBinding().cOkM2.setVisibility(0);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            this.aXYSYCVY.getBinding().cOkM2.setVisibility(8);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentShareViewV2(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JmXmcSi getBinding() {
        return (JmXmcSi) this.binding.getValue();
    }

    private final void n84TFkA9() {
        String commentMessage;
        setVisibility(4);
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null) {
            JmXmcSi binding = getBinding();
            if (Q7.N1vNRFSd.zDWsfFRp.eszJ2B0a().uTIfLNK0()) {
                binding.xnFvJEz.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Kc.N1vNRFSd.ic_paytm_inverse));
            } else {
                binding.xnFvJEz.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Kc.N1vNRFSd.ic_paytm));
            }
            binding.gzG2nSGx.setText(getContext().getString(Sk.GU39Hcg.rupees_with_amount, ""));
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            String amountInInr = postPaymentTransactionUIDataModel.getAmountInInr();
            String str = amountInInr != null ? amountInInr : "";
            Context context = binding.zYD7SXW6.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            o5z56vt6.oqgjooY(str, context, binding.zYD7SXW6);
            this.shareReceiptAmountDisplayText = binding.zYD7SXW6.getText();
            zPJpxWz();
            if (TextUtils.isEmpty(postPaymentTransactionUIDataModel.getTxnMessage()) || StringsKt.equals(postPaymentTransactionUIDataModel.getTxnMessage(), "NA", true)) {
                commentMessage = (!TextUtils.isEmpty(postPaymentTransactionUIDataModel.getTxnMessage()) || TextUtils.isEmpty(postPaymentTransactionUIDataModel.getCommentMessage())) ? null : postPaymentTransactionUIDataModel.getCommentMessage();
            } else {
                commentMessage = postPaymentTransactionUIDataModel.getTxnMessage();
            }
            if (commentMessage == null || StringsKt.isBlank(commentMessage)) {
                p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
                TextView notesTv = binding.i2VlO;
                Intrinsics.checkNotNullExpressionValue(notesTv, "notesTv");
                mY3jR.eszJ2B0a(notesTv);
            } else {
                binding.i2VlO.setText(commentMessage);
                p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
                TextView notesTv2 = binding.i2VlO;
                Intrinsics.checkNotNullExpressionValue(notesTv2, "notesTv");
                mY3jR2.qLLw0g(notesTv2);
            }
        }
        bsO5Vo();
    }

    private final void q1ORKN(PostPaymentBottomLogoType bottomLogoType) {
        getBinding().lxTJQA.setVisibility(8);
        getBinding().lxTJQA.setImageDrawable(null);
        bsO5Vo();
        Context context = getBinding().lxTJQA.getContext();
        if (context != null) {
            CllibSdkUtils cllibSdkUtils = CllibSdkUtils.INSTANCE;
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
            cllibSdkUtils.getCommonPoweredByLogo(context, postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getPspName() : null, O5Z56VT6.eszJ2B0a.o2Yc6s8(bottomLogoType), Q7.N1vNRFSd.zDWsfFRp.eszJ2B0a().uTIfLNK0(), new AAnYcst());
        }
    }

    public static final JmXmcSi qLLw0g(Context context, PostPaymentShareViewV2 postPaymentShareViewV2) {
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        return JmXmcSi.eLbhX59K((LayoutInflater) systemService, postPaymentShareViewV2, true);
    }

    public static /* synthetic */ void rJCQt16(PostPaymentShareViewV2 postPaymentShareViewV2, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        postPaymentShareViewV2.mTWLV(num, str);
    }

    public static /* synthetic */ void rtsRj(PostPaymentShareViewV2 postPaymentShareViewV2, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        postPaymentShareViewV2.jAM6dcNA(num, str);
    }

    public static final Unit uYRSwDm(PostPaymentShareViewV2 postPaymentShareViewV2) {
        postPaymentShareViewV2.bsO5Vo();
        return Unit.INSTANCE;
    }

    public final void bsO5Vo() {
        ViewGroup.LayoutParams layoutParams = getBinding().fdmP9GD.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        int dimensionPixelSize = getResources().getDimensionPixelSize(Sk.RFQ3AA8.dimen_16dp);
        if (getBinding().lxTJQA.getVisibility() == 0) {
            layoutParams2.q1ORKN = -1;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
        } else {
            layoutParams2.q1ORKN = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = dimensionPixelSize;
        }
        getBinding().fdmP9GD.setLayoutParams(layoutParams2);
    }

    public final void jAM6dcNA(Integer logoResId, String logoUrl) {
        if (logoResId != null && logoResId.intValue() != 0) {
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), logoResId.intValue());
            if (drawableOsx7Pl0E != null) {
                getBinding().qLTwSRg.setImageDrawable(drawableOsx7Pl0E);
                getBinding().qLTwSRg.setVisibility(0);
                return;
            }
            return;
        }
        String string = logoUrl != null ? StringsKt.trim((CharSequence) logoUrl).toString() : null;
        if (string == null || StringsKt.isBlank(string)) {
            getBinding().qLTwSRg.setVisibility(8);
            return;
        }
        getBinding().qLTwSRg.setVisibility(0);
        if (logoUrl != null) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), logoUrl, null, 2, null).gbFHS2(null, new LNd998w(logoUrl, this));
        }
    }

    public final void mTWLV(Integer logoResId, String logoUrl) {
        if (logoResId != null && logoResId.intValue() != 0) {
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), logoResId.intValue());
            if (drawableOsx7Pl0E != null) {
                getBinding().cOkM2.setImageDrawable(drawableOsx7Pl0E);
                getBinding().cOkM2.setVisibility(0);
                return;
            }
            return;
        }
        String string = logoUrl != null ? StringsKt.trim((CharSequence) logoUrl).toString() : null;
        if (string == null || StringsKt.isBlank(string)) {
            getBinding().cOkM2.setVisibility(8);
        } else if (logoUrl != null) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), logoUrl, null, 2, null).gbFHS2(null, new RFQ3AA8(logoUrl, this));
        }
    }

    public final void setData(PostPaymentTransactionUIDataModel data) {
        if (data == null) {
            setVisibility(8);
        } else {
            this.uiDataModel = data;
            n84TFkA9();
        }
    }

    public final void setPayerData(PostPaymentTransactionUIDataModel uiData, ShareReceipt shareReceiptData) {
        p297jl.XbU7b.eszJ2B0a.oZ7qYn(shareReceiptData);
        Zk.VVpVRy vVpVRyEszJ2B0a = Zk.VVpVRy.INSTANCE.eszJ2B0a(uiData != null ? uiData.getShareReceipt() : null);
        if (uiData == null || vVpVRyEszJ2B0a == null) {
            yxejkub(uiData, shareReceiptData);
        } else {
            oyaOvpOs(uiData, vVpVRyEszJ2B0a);
        }
        uTIfLNK0();
    }

    public final void uTIfLNK0() {
        ArrayList<String> bottomLogos;
        ArrayList<String> bottomLogos2;
        ArrayList<String> bottomLogos3;
        String poweredByLogoUrl;
        Drawable drawableOsx7Pl0E;
        Wk.MY3jR mY3jR = Wk.MY3jR.eszJ2B0a;
        if (mY3jR.sxIF4R1() && mY3jR.jwHWK()) {
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
            if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getPpsPaymnetInstrumentType() : null) == PaymentInstrumentTypes.UpiCircle && (drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Sk.LNd998w.ic_upi_circle_logo)) != null) {
                getBinding().lxTJQA.setImageDrawable(drawableOsx7Pl0E);
                getBinding().lxTJQA.setVisibility(0);
                bsO5Vo();
                return;
            }
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.uiDataModel;
            String poweredByLogoUrl2 = postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getPoweredByLogoUrl() : null;
            if (poweredByLogoUrl2 == null || StringsKt.isBlank(poweredByLogoUrl2)) {
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel3 = this.uiDataModel;
                if (postPaymentTransactionUIDataModel3 == null || (bottomLogos3 = postPaymentTransactionUIDataModel3.getBottomLogos()) == null || !bottomLogos3.contains("UPI")) {
                    PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel4 = this.uiDataModel;
                    if (postPaymentTransactionUIDataModel4 == null || (bottomLogos2 = postPaymentTransactionUIDataModel4.getBottomLogos()) == null || !bottomLogos2.contains("UPI_RUPAY")) {
                        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel5 = this.uiDataModel;
                        if (postPaymentTransactionUIDataModel5 == null || (bottomLogos = postPaymentTransactionUIDataModel5.getBottomLogos()) == null || !bottomLogos.contains("UPI_AUTOPAY")) {
                            getBinding().lxTJQA.setVisibility(8);
                        } else {
                            q1ORKN(PostPaymentBottomLogoType.UPI_AUTOPAY);
                        }
                    } else {
                        q1ORKN(PostPaymentBottomLogoType.UPI_RUPAY);
                    }
                } else {
                    q1ORKN(PostPaymentBottomLogoType.UPI);
                }
            } else {
                getBinding().lxTJQA.setVisibility(8);
                getBinding().lxTJQA.setImageDrawable(null);
                bsO5Vo();
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel6 = this.uiDataModel;
                if (postPaymentTransactionUIDataModel6 != null && (poweredByLogoUrl = postPaymentTransactionUIDataModel6.getPoweredByLogoUrl()) != null) {
                    O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    o5z56vt6.i8UtiT(context, poweredByLogoUrl, getBinding().lxTJQA, 8, new Function0() { // from class: net.one97.paytm.postpaymentsdk.share.view.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PostPaymentShareViewV2.uYRSwDm(this.njNibPNp);
                        }
                    });
                }
            }
        } else {
            getBinding().lxTJQA.setVisibility(8);
        }
        bsO5Vo();
    }

    public final void yxejkub(PostPaymentTransactionUIDataModel uiData, ShareReceipt shareReceiptData) {
        int i10;
        String refNoDescription;
        String senderName;
        if (uiData == null) {
            return;
        }
        JmXmcSi binding = getBinding();
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        if (o5z56vt6.k3b39g5(uiData.getAmountInInr())) {
            i10 = Sk.GU39Hcg.pps_share_receipt_paid_successfully;
        } else {
            i10 = o5z56vt6.wsnPLH(uiData.getAmountInInr()) ? Sk.GU39Hcg.pps_share_receipt_rupee_paid_successfully : Sk.GU39Hcg.pps_share_receipt_rupees_paid_successfully;
        }
        int i11 = i10;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        O5Z56VT6.RFQ3AA8 rfq3aa8EImdmIyv = O5Z56VT6.eImdmIyv(o5z56vt6, context, uiData.getAmountInInr(), i11, null, 8, null);
        if (StringsKt.isBlank(rfq3aa8EImdmIyv.eszJ2B0a())) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            TextView amountInWordsFirstLineTv = binding.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(amountInWordsFirstLineTv, "amountInWordsFirstLineTv");
            mY3jR.eszJ2B0a(amountInWordsFirstLineTv);
        } else {
            binding.vo5p9AUA.setText(rfq3aa8EImdmIyv.eszJ2B0a());
            p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
            TextView amountInWordsFirstLineTv2 = binding.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(amountInWordsFirstLineTv2, "amountInWordsFirstLineTv");
            mY3jR2.qLLw0g(amountInWordsFirstLineTv2);
        }
        if (StringsKt.isBlank(rfq3aa8EImdmIyv.aXYSYCVY())) {
            p236hl.MY3jR mY3jR3 = p236hl.MY3jR.eszJ2B0a;
            ConstraintLayout paidSuccessfullyLayout = binding.ca3iT;
            Intrinsics.checkNotNullExpressionValue(paidSuccessfullyLayout, "paidSuccessfullyLayout");
            mY3jR3.eszJ2B0a(paidSuccessfullyLayout);
        } else {
            TextView textView = binding.bBHqyf;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setText(o5z56vt6.eTQUrp(context2, rfq3aa8EImdmIyv.aXYSYCVY()));
            p236hl.MY3jR mY3jR4 = p236hl.MY3jR.eszJ2B0a;
            ConstraintLayout paidSuccessfullyLayout2 = binding.ca3iT;
            Intrinsics.checkNotNullExpressionValue(paidSuccessfullyLayout2, "paidSuccessfullyLayout");
            mY3jR4.qLLw0g(paidSuccessfullyLayout2);
        }
        TextView textView2 = binding.lw3QOa;
        p236hl.MY3jR mY3jR5 = p236hl.MY3jR.eszJ2B0a;
        textView2.setText(mY3jR5.rJCQt16(uiData.getReceiversName()));
        TextView receiverName = binding.lw3QOa;
        Intrinsics.checkNotNullExpressionValue(receiverName, "receiverName");
        mY3jR5.qLLw0g(receiverName);
        TextView textView3 = binding.vskcqLTQ;
        String strRJCQt16 = (shareReceiptData == null || (senderName = shareReceiptData.getSenderName()) == null) ? null : mY3jR5.rJCQt16(senderName);
        String str = "";
        if (strRJCQt16 == null) {
            strRJCQt16 = "";
        }
        textView3.setText(strRJCQt16);
        TextView fromSenderLabel = binding.vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(fromSenderLabel, "fromSenderLabel");
        mY3jR5.qLLw0g(fromSenderLabel);
        p297jl.N1vNRFSd n1vNRFSd = p297jl.N1vNRFSd.eszJ2B0a;
        TextView senderInstrumentDesTv = binding.kEFka3;
        Intrinsics.checkNotNullExpressionValue(senderInstrumentDesTv, "senderInstrumentDesTv");
        String senderInstrumentDescV2 = shareReceiptData != null ? shareReceiptData.getSenderInstrumentDescV2() : null;
        p297jl.W7Cnq5 w7Cnq5 = p297jl.W7Cnq5.SHARE_RECEIPT;
        n1vNRFSd.oZ7qYn(senderInstrumentDesTv, senderInstrumentDescV2, w7Cnq5);
        String senderInstrumentDescV3 = shareReceiptData != null ? shareReceiptData.getSenderInstrumentDescV2() : null;
        if (senderInstrumentDescV3 == null || StringsKt.isBlank(senderInstrumentDescV3)) {
            ImageView senderBankIcon = binding.qLTwSRg;
            Intrinsics.checkNotNullExpressionValue(senderBankIcon, "senderBankIcon");
            mY3jR5.eszJ2B0a(senderBankIcon);
        } else {
            jAM6dcNA(shareReceiptData != null ? shareReceiptData.getSenderBankLogoRes() : null, shareReceiptData != null ? shareReceiptData.getSenderBankLogoURL() : null);
        }
        String receiverInstrumentDesc = uiData.getReceiverInstrumentDesc();
        if (receiverInstrumentDesc == null || StringsKt.isBlank(receiverInstrumentDesc)) {
            binding.sRtu3PUY.setText("");
            ImageView receiverBankIcon = binding.cOkM2;
            Intrinsics.checkNotNullExpressionValue(receiverBankIcon, "receiverBankIcon");
            mY3jR5.eszJ2B0a(receiverBankIcon);
            ConstraintLayout receiverInstrumentLayout = binding.ytgMq;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentLayout, "receiverInstrumentLayout");
            mY3jR5.eszJ2B0a(receiverInstrumentLayout);
        } else {
            ConstraintLayout receiverInstrumentLayout2 = binding.ytgMq;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentLayout2, "receiverInstrumentLayout");
            mY3jR5.qLLw0g(receiverInstrumentLayout2);
            TextView receiverInstrumentDesTv = binding.sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentDesTv, "receiverInstrumentDesTv");
            String receiverInstrumentDesc2 = uiData.getReceiverInstrumentDesc();
            n1vNRFSd.oZ7qYn(receiverInstrumentDesTv, receiverInstrumentDesc2 != null ? StringsKt.trim((CharSequence) receiverInstrumentDesc2).toString() : null, w7Cnq5);
            mTWLV(shareReceiptData != null ? shareReceiptData.getReceiverBankLogoRes() : null, shareReceiptData != null ? shareReceiptData.getReceiverBankLogoURL() : null);
        }
        binding.aunfN.setText(getContext().getString(Sk.GU39Hcg.from_sender));
        DottedDividerTextView shareReceiptFromLabel = binding.aunfN;
        Intrinsics.checkNotNullExpressionValue(shareReceiptFromLabel, "shareReceiptFromLabel");
        mY3jR5.qLLw0g(shareReceiptFromLabel);
        String timeStamp = uiData.getTimeStamp();
        String dateFromMiliSeconds = o5z56vt6.getDateFromMiliSeconds(timeStamp != null ? Long.valueOf(Long.parseLong(timeStamp)) : null, "dd MMM, hh:mm a");
        TextView textView4 = binding.fdmP9GD;
        Context context3 = getContext();
        int i12 = Sk.GU39Hcg.combined_ref;
        if (shareReceiptData != null && (refNoDescription = shareReceiptData.getRefNoDescription()) != null) {
            str = refNoDescription;
        }
        textView4.setText(context3.getString(i12, dateFromMiliSeconds, str));
    }

    public final void zPJpxWz() {
        TextView amountTv = getBinding().zYD7SXW6;
        Intrinsics.checkNotNullExpressionValue(amountTv, "amountTv");
        CharSequence charSequence = this.shareReceiptAmountDisplayText;
        if (charSequence == null) {
            return;
        }
        amountTv.setText(charSequence);
        if (!amountTv.isLaidOut() || amountTv.isLayoutRequested()) {
            amountTv.addOnLayoutChangeListener(new MY3jR(amountTv, charSequence));
            return;
        }
        int width = (amountTv.getWidth() - amountTv.getPaddingLeft()) - amountTv.getPaddingRight();
        if (width > 0) {
            CharSequence charSequenceEllipsize = TextUtils.ellipsize(charSequence, amountTv.getPaint(), width, TextUtils.TruncateAt.END);
            if (TextUtils.equals(charSequenceEllipsize, charSequence)) {
                return;
            }
            amountTv.setText(charSequenceEllipsize);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PostPaymentShareViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PostPaymentShareViewV2(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void oyaOvpOs(PostPaymentTransactionUIDataModel uiData, Zk.VVpVRy shareReceipt) {
        int i10;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        JmXmcSi binding = getBinding();
        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
        if (o5z56vt6.k3b39g5(uiData.getAmountInInr())) {
            i10 = Sk.GU39Hcg.pps_share_receipt_paid_successfully;
        } else if (o5z56vt6.wsnPLH(uiData.getAmountInInr())) {
            i10 = Sk.GU39Hcg.pps_share_receipt_rupee_paid_successfully;
        } else {
            i10 = Sk.GU39Hcg.pps_share_receipt_rupees_paid_successfully;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        O5Z56VT6.RFQ3AA8 rfq3aa8C1pvtY = o5z56vt6.c1pvtY(context, uiData.getAmountInInr(), i10, shareReceipt.getAmountInWords());
        if (StringsKt.isBlank(rfq3aa8C1pvtY.eszJ2B0a())) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            TextView amountInWordsFirstLineTv = binding.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(amountInWordsFirstLineTv, "amountInWordsFirstLineTv");
            mY3jR.eszJ2B0a(amountInWordsFirstLineTv);
        } else {
            binding.vo5p9AUA.setText(rfq3aa8C1pvtY.eszJ2B0a());
            p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
            TextView amountInWordsFirstLineTv2 = binding.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(amountInWordsFirstLineTv2, "amountInWordsFirstLineTv");
            mY3jR2.qLLw0g(amountInWordsFirstLineTv2);
        }
        if (StringsKt.isBlank(rfq3aa8C1pvtY.aXYSYCVY())) {
            p236hl.MY3jR mY3jR3 = p236hl.MY3jR.eszJ2B0a;
            ConstraintLayout paidSuccessfullyLayout = binding.ca3iT;
            Intrinsics.checkNotNullExpressionValue(paidSuccessfullyLayout, "paidSuccessfullyLayout");
            mY3jR3.eszJ2B0a(paidSuccessfullyLayout);
        } else {
            TextView textView = binding.bBHqyf;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setText(o5z56vt6.eTQUrp(context2, rfq3aa8C1pvtY.aXYSYCVY()));
            p236hl.MY3jR mY3jR4 = p236hl.MY3jR.eszJ2B0a;
            ConstraintLayout paidSuccessfullyLayout2 = binding.ca3iT;
            Intrinsics.checkNotNullExpressionValue(paidSuccessfullyLayout2, "paidSuccessfullyLayout");
            mY3jR4.qLLw0g(paidSuccessfullyLayout2);
        }
        String payeeName = shareReceipt.getPayeeName();
        if (payeeName != null) {
            string = StringsKt.trim((CharSequence) payeeName).toString();
        } else {
            string = null;
        }
        String str = "";
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            p236hl.MY3jR mY3jR5 = p236hl.MY3jR.eszJ2B0a;
            TextView receiverName = binding.lw3QOa;
            Intrinsics.checkNotNullExpressionValue(receiverName, "receiverName");
            mY3jR5.eszJ2B0a(receiverName);
        } else {
            TextView textView2 = binding.lw3QOa;
            p236hl.MY3jR mY3jR6 = p236hl.MY3jR.eszJ2B0a;
            textView2.setText(mY3jR6.rJCQt16(string));
            TextView receiverName2 = binding.lw3QOa;
            Intrinsics.checkNotNullExpressionValue(receiverName2, "receiverName");
            mY3jR6.qLLw0g(receiverName2);
        }
        String payeeUpiId = shareReceipt.getPayeeUpiId();
        if (payeeUpiId != null) {
            string2 = StringsKt.trim((CharSequence) payeeUpiId).toString();
        } else {
            string2 = null;
        }
        if (string2 == null) {
            string2 = "";
        }
        String payeeIdentifier = shareReceipt.getPayeeIdentifier();
        if (payeeIdentifier != null) {
            string3 = StringsKt.trim((CharSequence) payeeIdentifier).toString();
        } else {
            string3 = null;
        }
        if (string3 == null) {
            string3 = "";
        }
        boolean z10 = false;
        if (string2.length() <= 0) {
            if (string3.length() <= 0) {
                string2 = "";
            } else {
                string2 = string3;
                z10 = true;
            }
        }
        if (string2.length() > 0) {
            String payeeAppName = shareReceipt.getPayeeAppName();
            if (payeeAppName != null) {
                string9 = StringsKt.trim((CharSequence) payeeAppName).toString();
            } else {
                string9 = null;
            }
            if (string9 == null) {
                string9 = "";
            }
            if (string9.length() > 0) {
                string2 = string2 + " on " + string9;
            }
        }
        if (string2.length() == 0) {
            binding.sRtu3PUY.setText("");
            p236hl.MY3jR mY3jR7 = p236hl.MY3jR.eszJ2B0a;
            ImageView receiverBankIcon = binding.cOkM2;
            Intrinsics.checkNotNullExpressionValue(receiverBankIcon, "receiverBankIcon");
            mY3jR7.eszJ2B0a(receiverBankIcon);
            ConstraintLayout receiverInstrumentLayout = binding.ytgMq;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentLayout, "receiverInstrumentLayout");
            mY3jR7.eszJ2B0a(receiverInstrumentLayout);
        } else {
            p236hl.MY3jR mY3jR8 = p236hl.MY3jR.eszJ2B0a;
            ConstraintLayout receiverInstrumentLayout2 = binding.ytgMq;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentLayout2, "receiverInstrumentLayout");
            mY3jR8.qLLw0g(receiverInstrumentLayout2);
            p297jl.N1vNRFSd n1vNRFSd = p297jl.N1vNRFSd.eszJ2B0a;
            TextView receiverInstrumentDesTv = binding.sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentDesTv, "receiverInstrumentDesTv");
            n1vNRFSd.oZ7qYn(receiverInstrumentDesTv, string2, p297jl.W7Cnq5.SHARE_RECEIPT);
            if (z10) {
                String payeeBankLogo = shareReceipt.getPayeeBankLogo();
                if (payeeBankLogo != null) {
                    string4 = StringsKt.trim((CharSequence) payeeBankLogo).toString();
                } else {
                    string4 = null;
                }
                rJCQt16(this, null, string4, 1, null);
            } else {
                ImageView receiverBankIcon2 = binding.cOkM2;
                Intrinsics.checkNotNullExpressionValue(receiverBankIcon2, "receiverBankIcon");
                mY3jR8.eszJ2B0a(receiverBankIcon2);
            }
        }
        String payerName = shareReceipt.getPayerName();
        if (payerName != null) {
            string5 = StringsKt.trim((CharSequence) payerName).toString();
        } else {
            string5 = null;
        }
        if (string5 == null) {
            string5 = "";
        }
        if (string5.length() == 0) {
            p236hl.MY3jR mY3jR9 = p236hl.MY3jR.eszJ2B0a;
            TextView fromSenderLabel = binding.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(fromSenderLabel, "fromSenderLabel");
            mY3jR9.eszJ2B0a(fromSenderLabel);
        } else {
            TextView textView3 = binding.vskcqLTQ;
            p236hl.MY3jR mY3jR10 = p236hl.MY3jR.eszJ2B0a;
            textView3.setText(mY3jR10.rJCQt16(string5));
            TextView fromSenderLabel2 = binding.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(fromSenderLabel2, "fromSenderLabel");
            mY3jR10.qLLw0g(fromSenderLabel2);
        }
        String payerInstrument = shareReceipt.getPayerInstrument();
        if (payerInstrument != null) {
            string6 = StringsKt.trim((CharSequence) payerInstrument).toString();
        } else {
            string6 = null;
        }
        if (string6 == null) {
            string6 = "";
        }
        String payerAccountNumber = shareReceipt.getPayerAccountNumber();
        if (payerAccountNumber != null) {
            string7 = StringsKt.trim((CharSequence) payerAccountNumber).toString();
        } else {
            string7 = null;
        }
        if (string7 == null) {
            string7 = "";
        }
        if (string6.length() > 0 && string7.length() > 0) {
            string6 = string6 + unxpZGuGQEiNMG.OzhaU + string7;
        } else if (string6.length() <= 0) {
            if (string7.length() <= 0) {
                string6 = "";
            } else {
                string6 = string7;
            }
        }
        if (string6.length() == 0) {
            binding.kEFka3.setText("");
            p236hl.MY3jR mY3jR11 = p236hl.MY3jR.eszJ2B0a;
            ImageView senderBankIcon = binding.qLTwSRg;
            Intrinsics.checkNotNullExpressionValue(senderBankIcon, "senderBankIcon");
            mY3jR11.eszJ2B0a(senderBankIcon);
        } else {
            p297jl.N1vNRFSd n1vNRFSd2 = p297jl.N1vNRFSd.eszJ2B0a;
            TextView senderInstrumentDesTv = binding.kEFka3;
            Intrinsics.checkNotNullExpressionValue(senderInstrumentDesTv, "senderInstrumentDesTv");
            n1vNRFSd2.oZ7qYn(senderInstrumentDesTv, string6, p297jl.W7Cnq5.SHARE_RECEIPT);
            String payerBankLogo = shareReceipt.getPayerBankLogo();
            if (payerBankLogo == null || (string8 = StringsKt.trim((CharSequence) payerBankLogo).toString()) == null) {
                String payerInstrumentLogoUrl = shareReceipt.getPayerInstrumentLogoUrl();
                if (payerInstrumentLogoUrl != null) {
                    string8 = StringsKt.trim((CharSequence) payerInstrumentLogoUrl).toString();
                } else {
                    string8 = null;
                }
            }
            rtsRj(this, null, string8, 1, null);
        }
        binding.aunfN.setText(getContext().getString(Sk.GU39Hcg.from_sender));
        p236hl.MY3jR mY3jR12 = p236hl.MY3jR.eszJ2B0a;
        DottedDividerTextView shareReceiptFromLabel = binding.aunfN;
        Intrinsics.checkNotNullExpressionValue(shareReceiptFromLabel, "shareReceiptFromLabel");
        mY3jR12.qLLw0g(shareReceiptFromLabel);
        TextView textView4 = binding.fdmP9GD;
        Context context3 = getContext();
        int i11 = Sk.GU39Hcg.combined_ref;
        String timestamp = shareReceipt.getTimestamp();
        if (timestamp == null) {
            timestamp = "";
        }
        String rrn = shareReceipt.getRrn();
        if (rrn != null) {
            str = rrn;
        }
        textView4.setText(context3.getString(i11, timestamp, str));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostPaymentShareViewV2(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.share.view.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PostPaymentShareViewV2.qLLw0g(context, this);
            }
        });
    }
}
