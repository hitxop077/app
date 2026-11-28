package net.one97.paytm.postpaymentsdk.view.custom;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.postpaymentsdk.model.CTA;
import net.one97.paytm.postpaymentsdk.model.MetaInfo;
import net.one97.paytm.postpaymentsdk.model.PostPaymentTransactionUIDataModel;
import net.one97.paytm.postpaymentsdk.model.Timeline;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;
import net.one97.paytm.postpaymentsdk.model.TxnReferenceInfo;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTAType;
import net.one97.paytm.postpaymentsdk.model.p002enum.TimeLineNodeStatus;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentAnalyticsViewModel;
import net.one97.paytm.postpaymentsdk.viewmodel.PostPaymentEventSharedViewModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010!\u001a\u00020\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\nH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b%\u0010\u001eJ\u0015\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\r¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u000f¢\u0006\u0004\b-\u0010$J\r\u0010.\u001a\u00020\u000f¢\u0006\u0004\b.\u0010$J\r\u0010/\u001a\u00020\u000f¢\u0006\u0004\b/\u0010$J\u0015\u00102\u001a\u00020\u000f2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103R\u001a\u00108\u001a\u00020\r8\u0006X\u0086D¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R$\u0010H\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010O\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010S\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010C\u001a\u0004\bQ\u0010E\"\u0004\bR\u0010GR$\u0010[\u001a\u0004\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010`\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006a"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/custom/SecondaryCardView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lnet/one97/paytm/postpaymentsdk/model/Timeline;", "timeLines", "", "source", "", "q1ORKN", "(Ljava/util/List;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "Lnet/one97/paytm/postpaymentsdk/model/CTA;", "ctaModel", "resId", "", "isFromTimeliine", "rjljd6i", "(Landroid/view/ViewGroup;Lnet/one97/paytm/postpaymentsdk/model/CTA;IZ)V", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "data", "uYRSwDm", "(Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;)V", "Lnet/one97/paytm/postpaymentsdk/model/MetaInfo;", "metaInfo", "qLLw0g", "(Ljava/util/List;)V", "mTWLV", "()V", "setData", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "sharedViewModel", "setSharedViewModel", "(Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;)V", PayUtility.AVAILABLE_BALANCE, "jAM6dcNA", "(Ljava/lang/String;)V", "yxejkub", "oyaOvpOs", "rtsRj", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "analyticsViewModel", "setAnalyticsViewModel", "(Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;)V", "i2VlO", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", RkpDetection.RKP_TAG, "LTk/AliKj1I;", "zigsCJW", "Lkotlin/Lazy;", "getBinding", "()LTk/AliKj1I;", "binding", "ca3iT", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentEventSharedViewModel;", "Landroid/view/View;", "bBHqyf", "Landroid/view/View;", "getCbButtonView", "()Landroid/view/View;", "setCbButtonView", "(Landroid/view/View;)V", "cbButtonView", "xnFvJEz", "Landroid/view/ViewGroup;", "getCbvParent", "()Landroid/view/ViewGroup;", "setCbvParent", "(Landroid/view/ViewGroup;)V", "cbvParent", "cOkM2", "getCbvTextView", "setCbvTextView", "cbvTextView", "LTk/W7Cnq5;", "sRtu3PUY", "LTk/W7Cnq5;", "getCbvParentBinding", "()LTk/W7Cnq5;", "setCbvParentBinding", "(LTk/W7Cnq5;)V", "cbvParentBinding", "ytgMq", "Lnet/one97/paytm/postpaymentsdk/viewmodel/PostPaymentAnalyticsViewModel;", "lw3QOa", "Lnet/one97/paytm/postpaymentsdk/model/PostPaymentTransactionUIDataModel;", "modelData", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SecondaryCardView extends CardView {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public View cbButtonView;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public View cbvTextView;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public PostPaymentEventSharedViewModel sharedViewModel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public PostPaymentTransactionUIDataModel modelData;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Tk.W7Cnq5 cbvParentBinding;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public ViewGroup cbvParent;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public PostPaymentAnalyticsViewModel analyticsViewModel;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy binding;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[TimeLineNodeStatus.values().length];
            try {
                iArr[TimeLineNodeStatus.FUTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[PostPaymentCTAType.values().length];
            try {
                iArr2[PostPaymentCTAType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[PostPaymentCTAType.INLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SecondaryCardView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final Tk.AliKj1I getBinding() {
        return (Tk.AliKj1I) this.binding.getValue();
    }

    public static final void rJCQt16(SecondaryCardView secondaryCardView, PostPaymentTransactionUIDataModel postPaymentTransactionUIDataModel, View view) {
        TxnMeta txnMeta;
        TxnReferenceInfo txnReferenceInfo;
        String referenceNo;
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel;
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = secondaryCardView.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = secondaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            postPaymentAnalyticsViewModel.e6rmnLZn(context, postPaymentTransactionUIDataModel);
        }
        ArrayList<TxnMeta> txnMeta2 = postPaymentTransactionUIDataModel.getTxnMeta();
        if (txnMeta2 == null || (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta2)) == null || (txnReferenceInfo = txnMeta.getTxnReferenceInfo()) == null || (referenceNo = txnReferenceInfo.getReferenceNo()) == null || (postPaymentEventSharedViewModel = secondaryCardView.sharedViewModel) == null) {
            return;
        }
        postPaymentEventSharedViewModel.copyTextToClipBoard(referenceNo);
    }

    public static final Tk.AliKj1I uTIfLNK0(Context context, SecondaryCardView secondaryCardView) {
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        return Tk.AliKj1I.eLbhX59K((LayoutInflater) systemService, secondaryCardView, true);
    }

    public final View getCbButtonView() {
        return this.cbButtonView;
    }

    public final ViewGroup getCbvParent() {
        return this.cbvParent;
    }

    public final Tk.W7Cnq5 getCbvParentBinding() {
        return this.cbvParentBinding;
    }

    public final View getCbvTextView() {
        return this.cbvTextView;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void jAM6dcNA(String availableBalance) {
        TextView textView;
        Group group;
        Intrinsics.checkNotNullParameter(availableBalance, "availableBalance");
        View view = this.cbButtonView;
        Object tag = view != null ? view.getTag() : null;
        View view2 = this.cbvTextView;
        if (view2 != null) {
            view2.getId();
        }
        Objects.toString(tag);
        mTWLV();
        oyaOvpOs();
        Tk.W7Cnq5 w7Cnq5 = this.cbvParentBinding;
        if (w7Cnq5 != null && (group = w7Cnq5.gmzPK) != null) {
            p236hl.MY3jR.eszJ2B0a.qLLw0g(group);
        }
        Tk.W7Cnq5 w7Cnq6 = this.cbvParentBinding;
        if (w7Cnq6 == null || (textView = w7Cnq6.vo5p9AUA) == null) {
            return;
        }
        p236hl.AAnYcst.osx7Pl0E(textView, availableBalance);
    }

    public final void mTWLV() {
        ViewParent parent;
        View view = this.cbButtonView;
        if (view == null || (parent = view.getParent()) == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.cbvParent = viewGroup;
        View viewIvfTYNl = p236hl.AAnYcst.ivfTYNl(viewGroup, Sk.XbU7b.layout_available_balance, false, 2, null);
        this.cbvTextView = viewIvfTYNl;
        if (viewIvfTYNl != null) {
            this.cbvParentBinding = Tk.W7Cnq5.eszJ2B0a(viewIvfTYNl);
        }
        View view2 = this.cbvTextView;
        if (view2 != null) {
            View view3 = this.cbButtonView;
            view2.setLayoutParams(view3 != null ? view3.getLayoutParams() : null);
        }
        View view4 = this.cbButtonView;
        if (view4 != null) {
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(view4);
        }
        ViewGroup viewGroup2 = this.cbvParent;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
        }
        ViewGroup viewGroup3 = this.cbvParent;
        if (viewGroup3 != null) {
            viewGroup3.addView(this.cbButtonView);
        }
        ViewGroup viewGroup4 = this.cbvParent;
        if (viewGroup4 != null) {
            viewGroup4.addView(this.cbvTextView);
        }
        View view5 = this.cbvTextView;
        if (view5 != null) {
            p236hl.MY3jR.eszJ2B0a.qLLw0g(view5);
        }
    }

    public final void oyaOvpOs() {
        Group group;
        Group group2;
        Tk.W7Cnq5 w7Cnq5 = this.cbvParentBinding;
        net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(w7Cnq5 != null ? w7Cnq5.fdmP9GD : null);
        Tk.W7Cnq5 w7Cnq6 = this.cbvParentBinding;
        if (w7Cnq6 != null && (group2 = w7Cnq6.vskcqLTQ) != null) {
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(group2);
        }
        Tk.W7Cnq5 w7Cnq7 = this.cbvParentBinding;
        if (w7Cnq7 == null || (group = w7Cnq7.gmzPK) == null) {
            return;
        }
        p236hl.MY3jR.eszJ2B0a.eszJ2B0a(group);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    public final void q1ORKN(List timeLines, String source) {
        CTA cta;
        List list = timeLines;
        if (list == null || list.isEmpty()) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            LinearLayout timelineLl = getBinding().xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(timelineLl, "timelineLl");
            mY3jR.eszJ2B0a(timelineLl);
            return;
        }
        p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
        LinearLayout timelineLl2 = getBinding().xnFvJEz;
        Intrinsics.checkNotNullExpressionValue(timelineLl2, "timelineLl");
        mY3jR2.qLLw0g(timelineLl2);
        getBinding().xnFvJEz.removeAllViews();
        ?? r10 = 0;
        int i10 = 0;
        for (Object obj : timeLines) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Timeline timeline = (Timeline) obj;
            LinearLayout timelineLl3 = getBinding().xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(timelineLl3, "timelineLl");
            View viewIvfTYNl = p236hl.AAnYcst.ivfTYNl(timelineLl3, Sk.XbU7b.item_timeline_node, r10, 2, null);
            Tk.XbU7b xbU7bEszJ2B0a = Tk.XbU7b.eszJ2B0a(viewIvfTYNl);
            Intrinsics.checkNotNullExpressionValue(xbU7bEszJ2B0a, "bind(...)");
            p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iKOOHmYh = o5z56vt6.kOOHmYh(context);
            TextView titleTv = xbU7bEszJ2B0a.pz7TsV;
            Intrinsics.checkNotNullExpressionValue(titleTv, "titleTv");
            p236hl.AAnYcst.osx7Pl0E(titleTv, timeline.getTitle());
            xbU7bEszJ2B0a.pz7TsV.setTextColor(iKOOHmYh);
            String message = timeline.getMessage();
            if (message == null || message.length() == 0) {
                xbU7bEszJ2B0a.xINpNt2d.setVisibility(8);
            } else {
                TextView descTv = xbU7bEszJ2B0a.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(descTv, "descTv");
                String message2 = timeline.getMessage();
                if (message2 == null) {
                    message2 = "";
                }
                p236hl.AAnYcst.osx7Pl0E(descTv, message2);
                xbU7bEszJ2B0a.xINpNt2d.setTextColor(iKOOHmYh);
                xbU7bEszJ2B0a.xINpNt2d.setVisibility(r10);
            }
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt7 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            int iFDw2PHn = o5z56vt7.fDw2PHn(timeline.getNodeStatusRes());
            String imageurl = timeline.getImageurl();
            if (imageurl == null || imageurl.length() == 0) {
                com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR3 = com.paytm.utility.imagelib.VVpVRy.dhljW;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR3.eszJ2B0a(context2).bJd1xA(source, source + "post-transaction"), Integer.valueOf(iFDw2PHn), null, 2, null).aB0u11(Integer.valueOf(iFDw2PHn)).zPJpxWz(Integer.valueOf(iFDw2PHn)).osx7Pl0E(), xbU7bEszJ2B0a.vskcqLTQ, null, 2, null);
            } else {
                String imageurl2 = timeline.getImageurl();
                if (imageurl2 != null) {
                    ImageView statusIv = xbU7bEszJ2B0a.vskcqLTQ;
                    Intrinsics.checkNotNullExpressionValue(statusIv, "statusIv");
                    o5z56vt7.vZ7b2(imageurl2, statusIv, iFDw2PHn);
                }
            }
            TimeLineNodeStatus nodeStatusRes = timeline.getNodeStatusRes();
            if ((nodeStatusRes == null ? -1 : MY3jR.eszJ2B0a[nodeStatusRes.ordinal()]) == 1) {
                ImageView imageView = xbU7bEszJ2B0a.vskcqLTQ;
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                androidx.core.widget.W7Cnq5.eLbhX59K(imageView, ColorStateList.valueOf(o5z56vt6.gA0EO(context3)));
            } else {
                androidx.core.widget.W7Cnq5.eLbhX59K(xbU7bEszJ2B0a.vskcqLTQ, null);
            }
            ArrayList ctas = timeline.getCtas();
            if (ctas != null && (cta = (CTA) CollectionsKt.firstOrNull((List) ctas)) != null) {
                int i12 = MY3jR.aXYSYCVY[cta.getType().ordinal()];
                if (i12 == 1) {
                    LinearLayout ctasLl = xbU7bEszJ2B0a.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(ctasLl, "ctasLl");
                    rjljd6i(ctasLl, cta, Sk.HicDZW.PpsCTALinkBgStyle, true);
                } else {
                    if (i12 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    LinearLayout ctasLl2 = xbU7bEszJ2B0a.zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(ctasLl2, "ctasLl");
                    rjljd6i(ctasLl2, cta, Sk.HicDZW.PpsCTAPrimaryBgStyle, true);
                }
            }
            if (i10 == timeLines.size() - 1) {
                p236hl.MY3jR mY3jR4 = p236hl.MY3jR.eszJ2B0a;
                View progressLine = xbU7bEszJ2B0a.fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(progressLine, "progressLine");
                mY3jR4.eszJ2B0a(progressLine);
            }
            getBinding().xnFvJEz.addView(viewIvfTYNl);
            i10 = i11;
            r10 = 0;
        }
    }

    public final void qLLw0g(List metaInfo) {
        List list = metaInfo;
        if (list == null || list.isEmpty()) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            LinearLayout metaInfoList = getBinding().pz7TsV;
            Intrinsics.checkNotNullExpressionValue(metaInfoList, "metaInfoList");
            mY3jR.eszJ2B0a(metaInfoList);
            return;
        }
        p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
        LinearLayout metaInfoList2 = getBinding().pz7TsV;
        Intrinsics.checkNotNullExpressionValue(metaInfoList2, "metaInfoList");
        mY3jR2.qLLw0g(metaInfoList2);
        getBinding().pz7TsV.removeAllViews();
        int i10 = 0;
        for (Object obj : metaInfo) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            MetaInfo metaInfo2 = (MetaInfo) obj;
            LinearLayout metaInfoList3 = getBinding().pz7TsV;
            Intrinsics.checkNotNullExpressionValue(metaInfoList3, "metaInfoList");
            View viewIvfTYNl = p236hl.AAnYcst.ivfTYNl(metaInfoList3, Sk.XbU7b.item_meta_info_node, false, 2, null);
            Tk.RFQ3AA8 rfq3aa8EszJ2B0a = Tk.RFQ3AA8.eszJ2B0a(viewIvfTYNl);
            Intrinsics.checkNotNullExpressionValue(rfq3aa8EszJ2B0a, "bind(...)");
            TextView metaLabelTv = rfq3aa8EszJ2B0a.zYD7SXW6;
            Intrinsics.checkNotNullExpressionValue(metaLabelTv, "metaLabelTv");
            String label = metaInfo2.getLabel();
            if (label == null) {
                label = "";
            }
            p236hl.AAnYcst.osx7Pl0E(metaLabelTv, label);
            TextView textView = rfq3aa8EszJ2B0a.zYD7SXW6;
            String label2 = metaInfo2.getLabel();
            textView.setVisibility((label2 == null || label2.length() == 0) ? 8 : 0);
            CTA cta = metaInfo2.getCta();
            if (cta != null) {
                int i12 = MY3jR.aXYSYCVY[cta.getType().ordinal()];
                if (i12 == 1) {
                    LinearLayout ctasMi = rfq3aa8EszJ2B0a.gmzPK;
                    Intrinsics.checkNotNullExpressionValue(ctasMi, "ctasMi");
                    rjljd6i(ctasMi, metaInfo2.getCta(), Sk.HicDZW.PpsCTALinkBgStyle, false);
                } else {
                    if (i12 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    LinearLayout ctasMi2 = rfq3aa8EszJ2B0a.gmzPK;
                    Intrinsics.checkNotNullExpressionValue(ctasMi2, "ctasMi");
                    rjljd6i(ctasMi2, metaInfo2.getCta(), Sk.HicDZW.PpsCTAPrimaryBgStyle, false);
                }
            }
            getBinding().pz7TsV.addView(viewIvfTYNl);
            i10 = i11;
        }
    }

    public final void rjljd6i(ViewGroup parent, final CTA ctaModel, int resId, boolean isFromTimeliine) {
        TextView textView = new TextView(parent.getContext());
        p236hl.MY3jR.ivfTYNl(p236hl.MY3jR.eszJ2B0a, textView, ctaModel.getTheme(), false, 2, null);
        textView.setId(View.generateViewId());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams.setMargins(0, 0, 0, p236hl.AAnYcst.eLbhX59K(context, Sk.RFQ3AA8.dimen_10dp));
        textView.setLayoutParams(layoutParams);
        textView.setText(ctaModel.getLabel());
        if (Intrinsics.areEqual(ctaModel.getDeeplink(), "CHECK_BALANCE")) {
            this.cbButtonView = textView.getRootView();
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.UUkLID
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SecondaryCardView.zPJpxWz(this.njNibPNp, ctaModel, view);
            }
        });
        parent.addView(textView);
    }

    public final void rtsRj() {
        Group group;
        mTWLV();
        Tk.W7Cnq5 w7Cnq5 = this.cbvParentBinding;
        if (w7Cnq5 != null && (group = w7Cnq5.vskcqLTQ) != null) {
            p236hl.MY3jR.eszJ2B0a.qLLw0g(group);
        }
        Tk.W7Cnq5 w7Cnq6 = this.cbvParentBinding;
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(w7Cnq6 != null ? w7Cnq6.fdmP9GD : null);
    }

    public final void setAnalyticsViewModel(PostPaymentAnalyticsViewModel analyticsViewModel) {
        Intrinsics.checkNotNullParameter(analyticsViewModel, "analyticsViewModel");
        this.analyticsViewModel = analyticsViewModel;
    }

    public final void setCbButtonView(View view) {
        this.cbButtonView = view;
    }

    public final void setCbvParent(ViewGroup viewGroup) {
        this.cbvParent = viewGroup;
    }

    public final void setCbvParentBinding(Tk.W7Cnq5 w7Cnq5) {
        this.cbvParentBinding = w7Cnq5;
    }

    public final void setCbvTextView(View view) {
        this.cbvTextView = view;
    }

    public final void setData(final PostPaymentTransactionUIDataModel data) {
        String header;
        TxnMeta txnMeta;
        ArrayList metaInfo;
        TxnMeta txnMeta2;
        TxnReferenceInfo txnReferenceInfo;
        TxnMeta txnMeta3;
        TxnReferenceInfo txnReferenceInfo2;
        TxnMeta txnMeta4;
        TxnReferenceInfo txnReferenceInfo3;
        TxnMeta txnMeta5;
        TxnReferenceInfo txnReferenceInfo4;
        String referenceNo;
        TxnMeta txnMeta6;
        TxnReferenceInfo txnReferenceInfo5;
        String referenceLabel;
        TxnMeta txnMeta7;
        TxnReferenceInfo txnReferenceInfo6;
        String referenceDescription;
        TxnMeta txnMeta8;
        TxnReferenceInfo txnReferenceInfo7;
        String referenceDescription2;
        TxnMeta txnMeta9;
        String header2;
        TxnMeta txnMeta10;
        TxnMeta txnMeta11;
        if (data == null || BlcPEwBI.eszJ2B0a()) {
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(this);
            return;
        }
        uYRSwDm(data);
        this.modelData = data;
        ArrayList timeLine = null;
        int i10 = 8;
        if (data.getEnableDualCardProcessing()) {
            getBinding().vo5p9AUA.setVisibility(8);
            getBinding().zigsCJW.setVisibility(8);
            getBinding().i2VlO.setVisibility(8);
            getBinding().ca3iT.setVisibility(8);
            getBinding().zYD7SXW6.setVisibility(8);
            getBinding().bBHqyf.setVisibility(8);
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            LinearLayout metaInfoList = getBinding().pz7TsV;
            Intrinsics.checkNotNullExpressionValue(metaInfoList, "metaInfoList");
            mY3jR.eszJ2B0a(metaInfoList);
            TextView tvUmn = getBinding().sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(tvUmn, "tvUmn");
            mY3jR.eszJ2B0a(tvUmn);
            TextView tvUmnCopy = getBinding().ytgMq;
            Intrinsics.checkNotNullExpressionValue(tvUmnCopy, "tvUmnCopy");
            mY3jR.eszJ2B0a(tvUmnCopy);
        } else {
            TextView cardTitleTv = getBinding().vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(cardTitleTv, "cardTitleTv");
            ArrayList<TxnMeta> txnMeta12 = data.getTxnMeta();
            String str = "";
            if (txnMeta12 == null || (txnMeta10 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta12)) == null || (header = txnMeta10.getHeader()) == null) {
                header = "";
            }
            p236hl.AAnYcst.osx7Pl0E(cardTitleTv, header);
            TextView textView = getBinding().vo5p9AUA;
            ArrayList<TxnMeta> txnMeta13 = data.getTxnMeta();
            textView.setVisibility((txnMeta13 == null || (txnMeta9 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta13)) == null || (header2 = txnMeta9.getHeader()) == null || header2.length() == 0) ? 8 : 0);
            p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
            TextView tvUmn2 = getBinding().sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(tvUmn2, "tvUmn");
            mY3jR2.eszJ2B0a(tvUmn2);
            TextView tvUmnCopy2 = getBinding().ytgMq;
            Intrinsics.checkNotNullExpressionValue(tvUmnCopy2, "tvUmnCopy");
            mY3jR2.eszJ2B0a(tvUmnCopy2);
            TextView textView2 = getBinding().ca3iT;
            ArrayList<TxnMeta> txnMeta14 = data.getTxnMeta();
            textView2.setVisibility((txnMeta14 == null || (txnMeta8 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta14)) == null || (txnReferenceInfo7 = txnMeta8.getTxnReferenceInfo()) == null || (referenceDescription2 = txnReferenceInfo7.getReferenceDescription()) == null || referenceDescription2.length() == 0) ? 8 : 0);
            TextView referenceDescTv = getBinding().ca3iT;
            Intrinsics.checkNotNullExpressionValue(referenceDescTv, "referenceDescTv");
            ArrayList<TxnMeta> txnMeta15 = data.getTxnMeta();
            if (txnMeta15 != null && (txnMeta7 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta15)) != null && (txnReferenceInfo6 = txnMeta7.getTxnReferenceInfo()) != null && (referenceDescription = txnReferenceInfo6.getReferenceDescription()) != null) {
                str = referenceDescription;
            }
            p236hl.AAnYcst.osx7Pl0E(referenceDescTv, str);
            getBinding().zYD7SXW6.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.IstGFG
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SecondaryCardView.rJCQt16(this.njNibPNp, data, view);
                }
            });
            TextView textView3 = getBinding().i2VlO;
            ArrayList<TxnMeta> txnMeta16 = data.getTxnMeta();
            textView3.setVisibility((txnMeta16 == null || (txnMeta6 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta16)) == null || (txnReferenceInfo5 = txnMeta6.getTxnReferenceInfo()) == null || (referenceLabel = txnReferenceInfo5.getReferenceLabel()) == null || referenceLabel.length() == 0) ? 8 : 0);
            TextView textView4 = getBinding().zigsCJW;
            ArrayList<TxnMeta> txnMeta17 = data.getTxnMeta();
            textView4.setVisibility((txnMeta17 == null || (txnMeta5 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta17)) == null || (txnReferenceInfo4 = txnMeta5.getTxnReferenceInfo()) == null || (referenceNo = txnReferenceInfo4.getReferenceNo()) == null || referenceNo.length() == 0) ? 8 : 0);
            TextView textView5 = getBinding().i2VlO;
            ArrayList<TxnMeta> txnMeta18 = data.getTxnMeta();
            textView5.setText((txnMeta18 == null || (txnMeta4 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta18)) == null || (txnReferenceInfo3 = txnMeta4.getTxnReferenceInfo()) == null) ? null : txnReferenceInfo3.getReferenceLabel());
            TextView textView6 = getBinding().zigsCJW;
            ArrayList<TxnMeta> txnMeta19 = data.getTxnMeta();
            textView6.setText((txnMeta19 == null || (txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta19)) == null || (txnReferenceInfo2 = txnMeta3.getTxnReferenceInfo()) == null) ? null : txnReferenceInfo2.getReferenceNo());
            TextView textView7 = getBinding().zYD7SXW6;
            ArrayList<TxnMeta> txnMeta20 = data.getTxnMeta();
            if (txnMeta20 != null && (txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta20)) != null && (txnReferenceInfo = txnMeta2.getTxnReferenceInfo()) != null && txnReferenceInfo.getIstxnNoCopyEnabled()) {
                i10 = 0;
            }
            textView7.setVisibility(i10);
            getBinding().bBHqyf.setVisibility(0);
            TextView textView8 = getBinding().bBHqyf;
            net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
            textView8.setText(o5z56vt6.getDateFromMiliSeconds(Long.valueOf(o5z56vt6.lLajV96G(data.getTimeStamp())), "dd MMM yyyy , hh:mm aa"));
            ArrayList<TxnMeta> txnMeta21 = data.getTxnMeta();
            if (txnMeta21 != null && (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta21)) != null && (metaInfo = txnMeta.getMetaInfo()) != null) {
                qLLw0g(metaInfo);
            }
        }
        ArrayList<TxnMeta> txnMeta22 = data.getTxnMeta();
        if (txnMeta22 != null && (txnMeta11 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta22)) != null) {
            timeLine = txnMeta11.getTimeLine();
        }
        q1ORKN(timeLine, PostPaymentConstants.INSTANCE.getVerticalName(data.getSource()));
    }

    public final void setSharedViewModel(PostPaymentEventSharedViewModel sharedViewModel) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        this.sharedViewModel = sharedViewModel;
    }

    public final void uYRSwDm(PostPaymentTransactionUIDataModel data) {
        TxnMeta txnMeta;
        TxnMeta txnMeta2;
        TxnMeta txnMeta3;
        ArrayList<TxnMeta> txnMeta4 = data.getTxnMeta();
        ArrayList metaInfo = null;
        ArrayList timeLine = (txnMeta4 == null || (txnMeta3 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta4)) == null) ? null : txnMeta3.getTimeLine();
        if (timeLine == null || timeLine.isEmpty() || data.getEnableDualCardProcessing()) {
            p236hl.MY3jR mY3jR = p236hl.MY3jR.eszJ2B0a;
            View divider1 = getBinding().xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(divider1, "divider1");
            mY3jR.eszJ2B0a(divider1);
        } else {
            p236hl.MY3jR mY3jR2 = p236hl.MY3jR.eszJ2B0a;
            View divider2 = getBinding().xINpNt2d;
            Intrinsics.checkNotNullExpressionValue(divider2, "divider1");
            mY3jR2.qLLw0g(divider2);
        }
        ArrayList<TxnMeta> txnMeta5 = data.getTxnMeta();
        ArrayList timeLine2 = (txnMeta5 == null || (txnMeta2 = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta5)) == null) ? null : txnMeta2.getTimeLine();
        if (timeLine2 != null && !timeLine2.isEmpty()) {
            ArrayList<TxnMeta> txnMeta6 = data.getTxnMeta();
            if (txnMeta6 != null && (txnMeta = (TxnMeta) CollectionsKt.firstOrNull((List) txnMeta6)) != null) {
                metaInfo = txnMeta.getMetaInfo();
            }
            if (metaInfo != null && !metaInfo.isEmpty()) {
                p236hl.MY3jR mY3jR3 = p236hl.MY3jR.eszJ2B0a;
                View divider3 = getBinding().fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(divider3, "divider2");
                mY3jR3.qLLw0g(divider3);
                return;
            }
        }
        p236hl.MY3jR mY3jR4 = p236hl.MY3jR.eszJ2B0a;
        View divider4 = getBinding().fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(divider4, "divider2");
        mY3jR4.eszJ2B0a(divider4);
    }

    public final void yxejkub() {
        oyaOvpOs();
        View view = this.cbButtonView;
        if (view != null) {
            p236hl.MY3jR.eszJ2B0a.qLLw0g(view);
        }
        View view2 = this.cbvTextView;
        if (view2 != null) {
            p236hl.MY3jR.eszJ2B0a.eszJ2B0a(view2);
        }
        ViewGroup viewGroup = this.cbvParent;
        if (viewGroup != null) {
            viewGroup.removeView(this.cbvTextView);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SecondaryCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void zPJpxWz(SecondaryCardView secondaryCardView, CTA cta, View view) {
        PostPaymentAnalyticsViewModel postPaymentAnalyticsViewModel = secondaryCardView.analyticsViewModel;
        if (postPaymentAnalyticsViewModel != null) {
            Context context = secondaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            postPaymentAnalyticsViewModel.mpAwBV(cta, context, secondaryCardView.modelData);
        }
        if (Intrinsics.areEqual(cta.getDeeplink(), aOrlEQzSQza.rIVGL)) {
            secondaryCardView.cbButtonView = view;
        }
        PostPaymentEventSharedViewModel postPaymentEventSharedViewModel = secondaryCardView.sharedViewModel;
        if (postPaymentEventSharedViewModel != null) {
            postPaymentEventSharedViewModel.ctaClicked$PaytmPps_release(cta);
        }
    }

    public /* synthetic */ SecondaryCardView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecondaryCardView(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "MTPPSDK";
        setCardBackgroundColor(p205gl.O5Z56VT6.cn2fu());
        this.binding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.postpaymentsdk.view.custom.AJaMBK
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SecondaryCardView.uTIfLNK0(context, this);
            }
        });
    }
}
