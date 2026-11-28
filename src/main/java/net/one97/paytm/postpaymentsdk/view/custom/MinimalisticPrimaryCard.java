package net.one97.paytm.postpaymentsdk.view.custom;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.TransactionStatus;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentAnalyticsViewModel;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\fJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\fJ\u000f\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\fJ\u000f\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010\fR\u0018\u0010#\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/custom/MinimalisticPrimaryCard;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "oyaOvpOs", "()V", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "data", "setHeader", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "setData", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "eventViewModel", "setEventViewModel", "(Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "Landroid/widget/TextView;", "textView", "q1ORKN", "(Landroid/graphics/drawable/Drawable;Landroid/widget/TextView;)V", "uYRSwDm", "mTWLV", "jAM6dcNA", "rtsRj", "rJCQt16", "i2VlO", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "uiDataModel", "zigsCJW", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "ca3iT", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "analyticsViewModel", "LTk/LksRT6;", "bBHqyf", "Lkotlin/Lazy;", "getBinding", "()LTk/LksRT6;", "binding", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinimalisticPrimaryCard extends CardView {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy binding;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public PostPaymentAnalyticsViewModel analyticsViewModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public PostPaymentTransactionUIDataModel uiDataModel;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public PostPaymentEventSharedViewModel eventViewModel;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements B7.RFQ3AA8 {
        public MY3jR() {
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) throws wndzh.MY3jR {
            PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = MinimalisticPrimaryCard.this.analyticsViewModel;
            if (postPaymentAnalyticsViewModel != null) {
                Context context = MinimalisticPrimaryCard.this.getContext();
                PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = MinimalisticPrimaryCard.this.uiDataModel;
                PostPaymentAnalyticsViewModel.vZ7b2(postPaymentAnalyticsViewModel, context, PostPaymentConstants.HAWK_PPS_SCREEN, PostPaymentConstants.HAWK_PPS_FLOW_MINI_PRIMARY_CARD, "setReceiverImage failed with url = " + (postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getReceiversImage() : null), null, null, null, 112, null);
            }
        }

        @Override // B7.RFQ3AA8
        public void onSuccess(Object obj, B7.LNd998w lNd998w) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel;
            if (obj != null) {
                MinimalisticPrimaryCard minimalisticPrimaryCard = MinimalisticPrimaryCard.this;
                if (!(obj instanceof Drawable) || (postPaymentEventSharedViewModel = minimalisticPrimaryCard.eventViewModel) == null) {
                    return;
                }
                postPaymentEventSharedViewModel.savePayeeDrawable$PaytmPps_release((Drawable) obj);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MinimalisticPrimaryCard(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Tk.LksRT6 getBinding() {
        return (Tk.LksRT6) this.binding.getValue();
    }

    private final void oyaOvpOs() {
        TxnMeta txnMeta;
        TxnReferenceInfo txnReferenceInfo;
        TxnMeta txnMeta2;
        TxnReferenceInfo txnReferenceInfo2;
        TxnMeta txnMeta3;
        TxnReferenceInfo txnReferenceInfo3;
        TxnMeta txnMeta4;
        TxnReferenceInfo txnReferenceInfo4;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null) {
            p297jl.XbU7b.eszJ2B0a.rjljd6i(postPaymentTransactionUIDataModel);
            rJCQt16();
            TextView receiverNameTv = getBinding().bBHqyf;
            Intrinsics.checkNotNullExpressionValue(receiverNameTv, "receiverNameTv");
            p236hl.AAnYcst.osx7Pl0E(receiverNameTv, PrimaryCardView.INSTANCE.eszJ2B0a(postPaymentTransactionUIDataModel));
            rtsRj();
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            String referenceNo = null;
            if (o5z56vt6.hykDcAq(postPaymentTransactionUIDataModel)) {
                TextView textView = getBinding().cOkM2;
                ArrayList<TxnMeta> txnMeta5 = postPaymentTransactionUIDataModel.getTxnMeta();
                textView.setText((txnMeta5 == null || (txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta5)) == null || (txnReferenceInfo4 = txnMeta4.getTxnReferenceInfo()) == null) ? null : txnReferenceInfo4.getReferenceLabel());
                TextView textView2 = getBinding().vo5p9AUA;
                ArrayList<TxnMeta> txnMeta6 = postPaymentTransactionUIDataModel.getTxnMeta();
                if (txnMeta6 != null && (txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta6)) != null && (txnReferenceInfo3 = txnMeta3.getTxnReferenceInfo()) != null) {
                    referenceNo = txnReferenceInfo3.getReferenceNo();
                }
                textView2.setText(referenceNo);
                p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
                TextView TxnNumber = getBinding().vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(TxnNumber, "TxnNumber");
                mY3jR.qLLw0g(TxnNumber);
            } else {
                TextView textView3 = getBinding().cOkM2;
                ArrayList<TxnMeta> txnMeta7 = postPaymentTransactionUIDataModel.getTxnMeta();
                String referenceLabel = (txnMeta7 == null || (txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta7)) == null || (txnReferenceInfo2 = txnMeta2.getTxnReferenceInfo()) == null) ? null : txnReferenceInfo2.getReferenceLabel();
                ArrayList<TxnMeta> txnMeta8 = postPaymentTransactionUIDataModel.getTxnMeta();
                if (txnMeta8 != null && (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta8)) != null && (txnReferenceInfo = txnMeta.getTxnReferenceInfo()) != null) {
                    referenceNo = txnReferenceInfo.getReferenceNo();
                }
                textView3.setText(referenceLabel + referenceNo);
                p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
                TextView TxnNumber2 = getBinding().vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(TxnNumber2, "TxnNumber");
                mY3jR2.eszJ2B0a(TxnNumber2);
            }
            mTWLV();
            String string = getBinding().gmzPK.getText().toString();
            Context context = getBinding().gmzPK.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6.yiLiUsMh(o5z56vt6, string, context, postPaymentTransactionUIDataModel.getCurrency(), getBinding().gmzPK, false, 16, null);
            ConstraintLayout constraintLayout = getBinding().pz7TsV;
            p205gl.O5Z56VT6 o5z56vt7 = p205gl.O5Z56VT6.eszJ2B0a;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            constraintLayout.setBackgroundColor(o5z56vt7.f4bPf(context2, postPaymentTransactionUIDataModel.getTxnStatus()));
            uYRSwDm();
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            if (!o5z56vt6.dSqtT(context3)) {
                setHeader(postPaymentTransactionUIDataModel);
                return;
            }
            p236hl.MY3jR mY3jR3 = p236hl.MY3jR.eszJ2B0a;
            TextView header = getBinding().xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(header, "header");
            mY3jR3.eszJ2B0a(header);
            getBinding().pz7TsV.setPadding(0, 0, 0, (int) getResources().getDimension(Sk.RFQ3AA8.dimen_24dp));
        }
    }

    private final void setHeader(PostPaymentTransactionUIDataModel data) {
        String txnHeader = data.getTxnHeader();
        if (txnHeader != null) {
            TextView header = getBinding().xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(header, "header");
            p236hl.AAnYcst.osx7Pl0E(header, txnHeader);
        }
        TextView textView = getBinding().xINpNt2d;
        textView.setVisibility(0);
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) != TransactionStatus.FAILURE) {
            p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setBackgroundColor(o5z56vt6.oZ7qYn(context));
            Context context2 = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView.setTextColor(o5z56vt6.zlPyDfl(context2));
            return;
        }
        p205gl.O5Z56VT6 o5z56vt7 = p205gl.O5Z56VT6.eszJ2B0a;
        Context context3 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView.setBackgroundColor(o5z56vt7.zDWsfFRp(context3));
        Context context4 = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        textView.setTextColor(o5z56vt7.zlPyDfl(context4));
    }

    public static final void uTIfLNK0(Drawable drawable, TextView textView, MinimalisticPrimaryCard minimalisticPrimaryCard) {
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel;
        if (drawable != null) {
            int lineCount = textView.getLineCount();
            if (lineCount == 0) {
                lineCount = 1;
            }
            int height = (textView.getHeight() / lineCount) - 5;
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            CharSequence text = textView.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            SpannableString spannableStringNuVNgEgU = o5z56vt6.nuVNgEgU(text, drawable, height);
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = minimalisticPrimaryCard.eventViewModel;
            if (postPaymentEventSharedViewModel2 != null) {
                postPaymentEventSharedViewModel2.saveBankInstrumentDesSpannable$PaytmPps_release(spannableStringNuVNgEgU);
            }
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel3 = minimalisticPrimaryCard.eventViewModel;
            String bankInstrumentDesString = postPaymentEventSharedViewModel3 != null ? postPaymentEventSharedViewModel3.getBankInstrumentDesString() : null;
            if ((bankInstrumentDesString == null || StringsKt.isBlank(bankInstrumentDesString)) && (postPaymentEventSharedViewModel = minimalisticPrimaryCard.eventViewModel) != null) {
                postPaymentEventSharedViewModel.saveBankInstrumentDesString$PaytmPps_release(StringsKt.trim((CharSequence) textView.getText().toString()).toString());
            }
            textView.setText(spannableStringNuVNgEgU);
        }
    }

    public static final Tk.LksRT6 yxejkub(Context context, MinimalisticPrimaryCard minimalisticPrimaryCard) {
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        return Tk.LksRT6.eLbhX59K((LayoutInflater) systemService, minimalisticPrimaryCard, true);
    }

    public final void jAM6dcNA() {
        String receiverInstrumentLogoUrl;
        Integer receiverInstrumentLogoRes;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null) {
            String receiverInstrumentDesc = postPaymentTransactionUIDataModel.getReceiverInstrumentDesc();
            String string = receiverInstrumentDesc != null ? StringsKt.trim((CharSequence) receiverInstrumentDesc).toString() : null;
            if (string == null || string.length() == 0) {
                return;
            }
            if (postPaymentTransactionUIDataModel.getReceiverInstrumentLogoRes() != null && ((receiverInstrumentLogoRes = postPaymentTransactionUIDataModel.getReceiverInstrumentLogoRes()) == null || receiverInstrumentLogoRes.intValue() != 0)) {
                Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), postPaymentTransactionUIDataModel.getReceiverInstrumentLogoRes().intValue());
                TextView receiverInstrumentDescTv = getBinding().i2VlO;
                Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv, "receiverInstrumentDescTv");
                q1ORKN(drawableOsx7Pl0E, receiverInstrumentDescTv);
                return;
            }
            String receiverInstrumentLogoUrl2 = postPaymentTransactionUIDataModel.getReceiverInstrumentLogoUrl();
            if (receiverInstrumentLogoUrl2 == null || receiverInstrumentLogoUrl2.length() == 0 || (receiverInstrumentLogoUrl = postPaymentTransactionUIDataModel.getReceiverInstrumentLogoUrl()) == null) {
                return;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), receiverInstrumentLogoUrl, null, 2, null).gbFHS2(null, new AAnYcst());
        }
    }

    public final void mTWLV() {
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if (postPaymentTransactionUIDataModel != null) {
            String amountInForeignCurrency = postPaymentTransactionUIDataModel.getAmountInForeignCurrency();
            String string = amountInForeignCurrency != null ? StringsKt.trim((CharSequence) amountInForeignCurrency).toString() : null;
            if (string == null || string.length() == 0) {
                getBinding().gmzPK.setText(getContext().getString(Sk.GU39Hcg.rupees_with_amount, StringsKt.trim((CharSequence) postPaymentTransactionUIDataModel.getAmountInInr()).toString()));
                p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
                TextView inrOnIntlCurrency = getBinding().fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency, "inrOnIntlCurrency");
                mY3jR.eszJ2B0a(inrOnIntlCurrency);
                return;
            }
            TextView textView = getBinding().gmzPK;
            String currency = postPaymentTransactionUIDataModel.getCurrency();
            String amountInForeignCurrency2 = postPaymentTransactionUIDataModel.getAmountInForeignCurrency();
            textView.setText(currency + (amountInForeignCurrency2 != null ? StringsKt.trim((CharSequence) amountInForeignCurrency2).toString() : null));
            getBinding().fdmP9GD.setText(getContext().getString(Sk.GU39Hcg.inr_rupees_with_amount, StringsKt.trim((CharSequence) postPaymentTransactionUIDataModel.getAmountInInr()).toString()));
            p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
            TextView inrOnIntlCurrency2 = getBinding().fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency2, "inrOnIntlCurrency");
            mY3jR2.qLLw0g(inrOnIntlCurrency2);
        }
    }

    public final void q1ORKN(final Drawable drawable, final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.postDelayed(new Runnable() { // from class: net.one97.paytm.postpaymentsdk.view.custom.MNBnd
            @Override // java.lang.Runnable
            public final void run() {
                MinimalisticPrimaryCard.uTIfLNK0(drawable, textView, this);
            }
        }, 50L);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void rJCQt16() {
        HashMap<String, String> extraInfo;
        HashMap<String, String> extraInfo2;
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        String str = null;
        str = null;
        if ((postPaymentEventSharedViewModel != null ? postPaymentEventSharedViewModel.getPayeeDrawable() : null) != null) {
            ImageView imageView = getBinding().zigsCJW;
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
            imageView.setImageDrawable(postPaymentEventSharedViewModel2 != null ? postPaymentEventSharedViewModel2.getPayeeDrawable() : null);
            return;
        }
        net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
        ImageView receiverIv = getBinding().zigsCJW;
        Intrinsics.checkNotNullExpressionValue(receiverIv, "receiverIv");
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        String receiversImage = postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getReceiversImage() : null;
        TextView nameInitialsTv = getBinding().vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(nameInitialsTv, "nameInitialsTv");
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.uiDataModel;
        String receiversName = postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getReceiversName() : null;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel3 = this.uiDataModel;
        String str2 = (postPaymentTransactionUIDataModel3 == null || (extraInfo2 = postPaymentTransactionUIDataModel3.getExtraInfo()) == null) ? null : extraInfo2.get("profile_bg_color");
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel4 = this.uiDataModel;
        if (postPaymentTransactionUIDataModel4 != null && (extraInfo = postPaymentTransactionUIDataModel4.getExtraInfo()) != null) {
            str = extraInfo.get(PostPaymentConstants.KEY_PROFILE_TEXT_COLOR);
        }
        o5z56vt6.hk3cm(receiverIv, receiversImage, nameInitialsTv, receiversName, str2, str, new MY3jR());
    }

    public final void rtsRj() {
        SpannableString bankInstrumentDesSpannable;
        String bankInstrumentDesString;
        String receiverInstrumentDesc;
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        String string = null;
        String string2 = (postPaymentTransactionUIDataModel == null || (receiverInstrumentDesc = postPaymentTransactionUIDataModel.getReceiverInstrumentDesc()) == null) ? null : StringsKt.trim((CharSequence) receiverInstrumentDesc).toString();
        if (string2 == null || string2.length() == 0) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            TextView receiverInstrumentDescTv = getBinding().i2VlO;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv, "receiverInstrumentDescTv");
            mY3jR.eszJ2B0a(receiverInstrumentDescTv);
            return;
        }
        p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
        TextView receiverInstrumentDescTv2 = getBinding().i2VlO;
        Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv2, "receiverInstrumentDescTv");
        mY3jR2.qLLw0g(receiverInstrumentDescTv2);
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = this.eventViewModel;
        if ((postPaymentEventSharedViewModel != null ? postPaymentEventSharedViewModel.getBankInstrumentDesSpannable() : null) != null) {
            PostPaymentEventSharedViewModel postPaymentEventSharedViewModel2 = this.eventViewModel;
            if (Intrinsics.areEqual((postPaymentEventSharedViewModel2 == null || (bankInstrumentDesString = postPaymentEventSharedViewModel2.getBankInstrumentDesString()) == null) ? null : StringsKt.trim((CharSequence) bankInstrumentDesString).toString(), string2)) {
                TextView textView = getBinding().i2VlO;
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel3 = this.eventViewModel;
                textView.setText(postPaymentEventSharedViewModel3 != null ? postPaymentEventSharedViewModel3.getBankInstrumentDesSpannable() : null);
                TextView textView2 = getBinding().i2VlO;
                PostPaymentEventSharedViewModel postPaymentEventSharedViewModel4 = this.eventViewModel;
                if (postPaymentEventSharedViewModel4 != null && (bankInstrumentDesSpannable = postPaymentEventSharedViewModel4.getBankInstrumentDesSpannable()) != null) {
                    string = bankInstrumentDesSpannable.toString();
                }
                textView2.setContentDescription(string);
                return;
            }
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel5 = this.eventViewModel;
        if (postPaymentEventSharedViewModel5 != null) {
            postPaymentEventSharedViewModel5.saveBankInstrumentDesString$PaytmPps_release(string2 == null ? "" : string2);
        }
        p297jl.N1vNRFSd n1vNRFSd = p297jl.N1vNRFSd.eszJ2B0a;
        TextView receiverInstrumentDescTv3 = getBinding().i2VlO;
        Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv3, "receiverInstrumentDescTv");
        n1vNRFSd.oZ7qYn(receiverInstrumentDescTv3, string2, p297jl.W7Cnq5.PRIMARY_CARD);
        jAM6dcNA();
    }

    public final void setData(PostPaymentTransactionUIDataModel data) {
        if (data == null) {
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(this);
        } else {
            this.uiDataModel = data;
            oyaOvpOs();
        }
    }

    public final void setEventViewModel(PostPaymentEventSharedViewModel eventViewModel) {
        Intrinsics.checkNotNullParameter(eventViewModel, "eventViewModel");
        this.eventViewModel = eventViewModel;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    public final void uYRSwDm() {
        int iKOOHmYh;
        Context context = getContext();
        if (context == null) {
            return;
        }
        PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel = this.uiDataModel;
        if ((postPaymentTransactionUIDataModel != null ? postPaymentTransactionUIDataModel.getTxnStatus() : null) == TransactionStatus.FAILURE) {
            iKOOHmYh = p205gl.O5Z56VT6.eszJ2B0a.kOOHmYh(context);
        } else {
            PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel2 = this.uiDataModel;
            if ((postPaymentTransactionUIDataModel2 != null ? postPaymentTransactionUIDataModel2.getTxnStatus() : null) == TransactionStatus.PENDING) {
                iKOOHmYh = p205gl.O5Z56VT6.eszJ2B0a.kOOHmYh(context);
            } else {
                iKOOHmYh = p205gl.O5Z56VT6.eszJ2B0a.pXVfQS(context);
            }
        }
        getBinding().bBHqyf.setTextColor(iKOOHmYh);
        getBinding().i2VlO.setTextColor(iKOOHmYh);
        getBinding().gmzPK.setTextColor(iKOOHmYh);
        getBinding().fdmP9GD.setTextColor(iKOOHmYh);
        getBinding().cOkM2.setTextColor(iKOOHmYh);
        getBinding().vo5p9AUA.setTextColor(iKOOHmYh);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MinimalisticPrimaryCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MinimalisticPrimaryCard(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MinimalisticPrimaryCard(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.C7hy1o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MinimalisticPrimaryCard.yxejkub(context, this);
            }
        });
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            MinimalisticPrimaryCard minimalisticPrimaryCard = MinimalisticPrimaryCard.this;
            TextView receiverInstrumentDescTv = minimalisticPrimaryCard.getBinding().i2VlO;
            Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv, "receiverInstrumentDescTv");
            minimalisticPrimaryCard.q1ORKN(drawable, receiverInstrumentDescTv);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
        }
    }
}
