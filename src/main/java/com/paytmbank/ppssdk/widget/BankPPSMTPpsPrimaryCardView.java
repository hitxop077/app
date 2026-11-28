package com.paytmbank.ppssdk.widget;

import M8.B56B0;
import M8.Ctz0A;
import M8.DfHk7;
import M8.EfnyevO;
import M8.GJpNs6;
import M8.Htm2j0A;
import M8.JH85XRg6;
import M8.JnxaAci;
import M8.KPH7ZX6;
import M8.KeEzd6Yp;
import M8.M9pTPo;
import M8.MF0hzK;
import M8.OkJT6HP;
import M8.PxxW8Q1;
import M8.S9Hj6Bxi;
import M8.SbVH8J;
import M8.SvaBAkIt;
import M8.TcB7WRNu;
import M8.UpCEL;
import M8.VvCWING;
import M8.W5mV2ako;
import M8.WhHljYR;
import M8.Y1YjOjK6;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RotateDrawable;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.lifecycle.RkdvoZ;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.ppssdk.R0;
import com.paytmbank.ppssdk.helper.BankPPSMtPPSGTMHelper;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.BankPPSTxnReferenceInfo;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSSourceVertical;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.w2;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsPrimaryCardView;
import fc6oya3h.RFQ3AA8;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.CWlPQz9u;
import qxqs40.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0006*\u0001&\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/paytmbank/ppssdk/widget/BankPPSMTPpsPrimaryCardView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "data", "", "setData", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)V", "Landroidx/lifecycle/RkdvoZ;", "owner", "setLifeCycleOwner", "(Landroidx/lifecycle/RkdvoZ;)V", "Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnEventSharedViewModelBankPPS;", "sharedViewModel", "setEventViewModel", "(Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnEventSharedViewModelBankPPS;)V", "Lcom/paytmbank/ppssdk/R0;", "analyticsViewModel", "setAnalyticsViewModel", "(Lcom/paytmbank/ppssdk/R0;)V", "LM8/GJpNs6;", "xnFvJEz", "Lkotlin/Lazy;", "getBinding", "()LM8/GJpNs6;", "binding", "Landroid/animation/ObjectAnimator;", "cOkM2", "getTimerAnimator", "()Landroid/animation/ObjectAnimator;", "timerAnimator", "M8/TcB7WRNu", "sRtu3PUY", "getTimer", "()LM8/TcB7WRNu;", "timer", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSMTPpsPrimaryCardView extends CardView {
    public static final /* synthetic */ int lw3QOa = 0;
    public RkdvoZ bBHqyf;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Lazy timerAnimator;
    public R0 ca3iT;
    public BankPPSPostTxnEventSharedViewModelBankPPS i2VlO;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy timer;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy binding;
    public boolean ytgMq;
    public BankPPSPostTransactionUIDataModel zigsCJW;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSMTPpsPrimaryCardView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final ObjectAnimator bsO5Vo(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView) {
        return ObjectAnimator.ofFloat(bankPPSMTPpsPrimaryCardView.getBinding().lw3QOa, "bankPPSprogress", 0.0f, 45.0f).setDuration(45000L);
    }

    public static final void c1pvtY(MediaPlayer mp2) {
        Intrinsics.checkNotNullParameter(mp2, "mp");
        mp2.start();
    }

    public static final TcB7WRNu dUI84(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, Context context) {
        return new TcB7WRNu(bankPPSMTPpsPrimaryCardView, context);
    }

    public static final void eImdmIyv(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, View view) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSMTPpsPrimaryCardView.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null || !bankPPSPostTxnEventSharedViewModelBankPPS.isValidateCTAClickTwoSecond()) {
            return;
        }
        if (bankPPSMTPpsPrimaryCardView.ca3iT != null) {
            Context context = bankPPSMTPpsPrimaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            R0.hdY4U1I(context, bankPPSMTPpsPrimaryCardView.zigsCJW);
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = bankPPSMTPpsPrimaryCardView.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS2 != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS2.showBottomSheet(true);
        }
    }

    private final TcB7WRNu getTimer() {
        return (TcB7WRNu) this.timer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ObjectAnimator getTimerAnimator() {
        return (ObjectAnimator) this.timerAnimator.getValue();
    }

    public static final void jAM6dcNA(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, BankPPSCTA bankPPSCTA, int i10, View view) {
        if (bankPPSMTPpsPrimaryCardView.ca3iT != null) {
            Context context = bankPPSMTPpsPrimaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            R0.mdZSo(bankPPSCTA, context, bankPPSMTPpsPrimaryCardView.zigsCJW, i10);
        }
        if (StringsKt.equals(bankPPSCTA.getLabel(), "SHARE", true)) {
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSMTPpsPrimaryCardView.i2VlO;
            if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
                bankPPSPostTxnEventSharedViewModelBankPPS.sharedCtaClicked(bankPPSCTA);
                return;
            }
            return;
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = bankPPSMTPpsPrimaryCardView.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS2 != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS2.ctaClicked(bankPPSCTA);
        }
    }

    public static final void mTWLV(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, View view) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSMTPpsPrimaryCardView.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null || !bankPPSPostTxnEventSharedViewModelBankPPS.isValidateCTAClickTwoSecond()) {
            return;
        }
        if (bankPPSMTPpsPrimaryCardView.ca3iT != null) {
            Context context = bankPPSMTPpsPrimaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            R0.hdY4U1I(context, bankPPSMTPpsPrimaryCardView.zigsCJW);
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = bankPPSMTPpsPrimaryCardView.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS2 != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS2.showBottomSheet(true);
        }
    }

    public static final void nyeBEo(MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.reset();
            mediaPlayer.release();
        }
    }

    public static final GJpNs6 osx7Pl0E(Context context, BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView) {
        View viewEszJ2B0a;
        View viewEszJ2B0a2;
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(SvaBAkIt.bank_pps_primary_card_view, (ViewGroup) bankPPSMTPpsPrimaryCardView, false);
        bankPPSMTPpsPrimaryCardView.addView(viewInflate);
        int i10 = KeEzd6Yp.amountTv;
        BankPPSShimmerTextView bankPPSShimmerTextView = (BankPPSShimmerTextView) AAnYcst.eszJ2B0a(viewInflate, i10);
        if (bankPPSShimmerTextView != null) {
            i10 = KeEzd6Yp.bottomGl;
            if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null && (viewEszJ2B0a = AAnYcst.eszJ2B0a(viewInflate, (i10 = KeEzd6Yp.bottomLines))) != null) {
                LinearLayout linearLayout = (LinearLayout) viewEszJ2B0a;
                int i11 = KeEzd6Yp.rel_light_blue;
                if (AAnYcst.eszJ2B0a(viewEszJ2B0a, i11) == null) {
                    throw new NullPointerException("Missing required view with ID: ".concat(viewEszJ2B0a.getResources().getResourceName(i11)));
                }
                VvCWING vvCWING = new VvCWING(linearLayout, linearLayout);
                i10 = KeEzd6Yp.clCashback;
                if (((ConstraintLayout) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                    i10 = KeEzd6Yp.clTxnCountDetails;
                    if (((ConstraintLayout) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                        i10 = KeEzd6Yp.commentTv;
                        BankPPSAccurateWidthTextView bankPPSAccurateWidthTextView = (BankPPSAccurateWidthTextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                        if (bankPPSAccurateWidthTextView != null) {
                            i10 = KeEzd6Yp.counterCloseIv;
                            if (((ImageView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                i10 = KeEzd6Yp.counterHintTv;
                                if (((TextView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                    i10 = KeEzd6Yp.ctaBarrier;
                                    if (((Barrier) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                        i10 = KeEzd6Yp.endGL;
                                        if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                            i10 = KeEzd6Yp.endGl;
                                            if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                i10 = KeEzd6Yp.icMessage;
                                                ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                if (imageView != null) {
                                                    i10 = KeEzd6Yp.inrOnIntlCurrency;
                                                    TextView textView = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                    if (textView != null) {
                                                        i10 = KeEzd6Yp.ivArrow;
                                                        if (((ImageView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                            i10 = KeEzd6Yp.ivStar;
                                                            if (((ImageView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                i10 = KeEzd6Yp.ivStarBg;
                                                                if (((ImageView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                    i10 = KeEzd6Yp.ivStarBg1;
                                                                    if (((ImageView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                        i10 = KeEzd6Yp.iv_txn_count_cross;
                                                                        if (((AppCompatImageView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                            i10 = KeEzd6Yp.iv_txn_count_tick;
                                                                            if (((AppCompatImageView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                i10 = KeEzd6Yp.ivblur;
                                                                                if (((ImageView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                    i10 = KeEzd6Yp.layoutComment;
                                                                                    ConstraintLayout constraintLayout = (ConstraintLayout) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                    if (constraintLayout != null) {
                                                                                        i10 = KeEzd6Yp.ll_time_takenView;
                                                                                        LinearLayout linearLayout2 = (LinearLayout) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                        if (linearLayout2 != null) {
                                                                                            i10 = KeEzd6Yp.ll_time_takenViewContainer;
                                                                                            if (((FrameLayout) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                i10 = KeEzd6Yp.nameInitialsTv;
                                                                                                TextView textView2 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                if (textView2 != null) {
                                                                                                    i10 = KeEzd6Yp.order_id_tv;
                                                                                                    TextView textView3 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                    if (textView3 != null) {
                                                                                                        i10 = KeEzd6Yp.payeeDetails;
                                                                                                        if (((ConstraintLayout) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                            i10 = KeEzd6Yp.paymentCounterCard;
                                                                                                            if (((CardView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                i10 = KeEzd6Yp.paymentCounterConLayout;
                                                                                                                if (((ConstraintLayout) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                    i10 = KeEzd6Yp.paymentCounterTv;
                                                                                                                    TextView textView4 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                    if (textView4 != null) {
                                                                                                                        i10 = KeEzd6Yp.paymentStatusTv;
                                                                                                                        TextView textView5 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                        if (textView5 != null) {
                                                                                                                            i10 = KeEzd6Yp.pollingStatusIv;
                                                                                                                            ImageView imageView2 = (ImageView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                            if (imageView2 != null) {
                                                                                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) viewInflate;
                                                                                                                                i10 = KeEzd6Yp.primaryCenterCtaBtn;
                                                                                                                                TextView textView6 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                if (textView6 != null) {
                                                                                                                                    i10 = KeEzd6Yp.primaryInfoBarrier;
                                                                                                                                    if (((Barrier) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                        i10 = KeEzd6Yp.primaryLeftCtaBtn;
                                                                                                                                        TextView textView7 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                        if (textView7 != null) {
                                                                                                                                            i10 = KeEzd6Yp.primaryRightCtaBtn;
                                                                                                                                            TextView textView8 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                            if (textView8 != null) {
                                                                                                                                                i10 = KeEzd6Yp.processPb;
                                                                                                                                                BankPPSCircularProgressBar bankPPSCircularProgressBar = (BankPPSCircularProgressBar) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                                if (bankPPSCircularProgressBar != null) {
                                                                                                                                                    i10 = KeEzd6Yp.receiverInstrumentDescTv;
                                                                                                                                                    BankPPSShimmerTextView bankPPSShimmerTextView2 = (BankPPSShimmerTextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                                    if (bankPPSShimmerTextView2 != null) {
                                                                                                                                                        i10 = KeEzd6Yp.receiverIv;
                                                                                                                                                        ImageView imageView3 = (ImageView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                                        if (imageView3 != null) {
                                                                                                                                                            i10 = KeEzd6Yp.receiverNameLayout;
                                                                                                                                                            if (((LinearLayoutCompat) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                                                i10 = KeEzd6Yp.receiverNameTv;
                                                                                                                                                                BankPPSShimmerTextView bankPPSShimmerTextView3 = (BankPPSShimmerTextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                                                if (bankPPSShimmerTextView3 != null) {
                                                                                                                                                                    i10 = KeEzd6Yp.rupeeIv;
                                                                                                                                                                    if (((ImageView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                                                        i10 = KeEzd6Yp.showBottomsheet;
                                                                                                                                                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                                                        if (constraintLayout3 != null) {
                                                                                                                                                                            i10 = KeEzd6Yp.startGL;
                                                                                                                                                                            if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                                                                i10 = KeEzd6Yp.startGl;
                                                                                                                                                                                if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                                                                    i10 = KeEzd6Yp.statusBarrier;
                                                                                                                                                                                    if (((Barrier) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                                                                        i10 = KeEzd6Yp.statusIv;
                                                                                                                                                                                        ImageView imageView4 = (ImageView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                                                                        if (imageView4 != null && (viewEszJ2B0a2 = AAnYcst.eszJ2B0a(viewInflate, (i10 = KeEzd6Yp.stubView))) != null) {
                                                                                                                                                                                            i10 = KeEzd6Yp.successLv;
                                                                                                                                                                                            LottieAnimationView lottieAnimationView = (LottieAnimationView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                                                                            if (lottieAnimationView != null) {
                                                                                                                                                                                                i10 = KeEzd6Yp.themeAnimLv;
                                                                                                                                                                                                if (((ImageView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                                                                                    i10 = KeEzd6Yp.timerTv;
                                                                                                                                                                                                    TextView textView9 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                                                                                    if (textView9 != null) {
                                                                                                                                                                                                        i10 = KeEzd6Yp.timestampTv;
                                                                                                                                                                                                        TextView textView10 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                                                                                        if (textView10 != null) {
                                                                                                                                                                                                            i10 = KeEzd6Yp.tvRewardPoints;
                                                                                                                                                                                                            if (((TextView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                                                                                                i10 = KeEzd6Yp.tvTimeRocket;
                                                                                                                                                                                                                if (((TextView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                                                                                                    i10 = KeEzd6Yp.tvTimeTaken;
                                                                                                                                                                                                                    TextView textView11 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                                                                                                    if (textView11 != null) {
                                                                                                                                                                                                                        i10 = KeEzd6Yp.tv_txn_count_subtitle;
                                                                                                                                                                                                                        if (((AppCompatTextView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                                                                                                            i10 = KeEzd6Yp.txnConvienceFeeTV;
                                                                                                                                                                                                                            TextView textView12 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                                                                                                            if (textView12 != null) {
                                                                                                                                                                                                                                i10 = KeEzd6Yp.txnCountBarrier;
                                                                                                                                                                                                                                if (((Barrier) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                                                                                                                    i10 = KeEzd6Yp.txnPrimaryMsg;
                                                                                                                                                                                                                                    TextView textView13 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                                                                                                                                                                                                    if (textView13 != null) {
                                                                                                                                                                                                                                        i10 = KeEzd6Yp.walletReferenceTv;
                                                                                                                                                                                                                                        if (((TextView) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                                                                                                                                                                                                                            return new GJpNs6(constraintLayout2, bankPPSShimmerTextView, vvCWING, bankPPSAccurateWidthTextView, imageView, textView, constraintLayout, linearLayout2, textView2, textView3, textView4, textView5, imageView2, constraintLayout2, textView6, textView7, textView8, bankPPSCircularProgressBar, bankPPSShimmerTextView2, imageView3, bankPPSShimmerTextView3, constraintLayout3, imageView4, viewEszJ2B0a2, lottieAnimationView, textView9, textView10, textView11, textView12, textView13);
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                }
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i10)));
    }

    public static final void q1ORKN(Drawable drawable, TextView textView, BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView) {
        if (drawable != null) {
            int lineCount = textView.getLineCount();
            if (lineCount == 0) {
                lineCount = 1;
            }
            int height = (textView.getHeight() / lineCount) - 5;
            SpannableString spannableString = new SpannableString(StringsKt.trim((CharSequence) textView.getText().toString()).toString() + "  ");
            int lastIndex = StringsKt.getLastIndex(spannableString);
            drawable.setBounds(0, 0, height, height);
            spannableString.setSpan(new ImageSpan(drawable, 0), lastIndex, lastIndex + 1, 17);
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSMTPpsPrimaryCardView.i2VlO;
            if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
                bankPPSPostTxnEventSharedViewModelBankPPS.saveBankInstrumentDesSpannable(spannableString);
            }
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = bankPPSMTPpsPrimaryCardView.i2VlO;
            if (bankPPSPostTxnEventSharedViewModelBankPPS2 != null) {
                bankPPSPostTxnEventSharedViewModelBankPPS2.saveBankInstrumentDesString(StringsKt.trim((CharSequence) textView.getText().toString()).toString());
            }
            textView.setText(spannableString);
        }
    }

    public static void qLLw0g(Context context) {
        try {
            MediaPlayer mediaPlayerCreate = MediaPlayer.create(context, JnxaAci.bank_pps_payment_success);
            Object systemService = context.getSystemService("audio");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            ((AudioManager) systemService).setStreamVolume(3, 10, 0);
            if (mediaPlayerCreate != null) {
                mediaPlayerCreate.start();
                mediaPlayerCreate.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: R8.O5Z56VT6
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer) {
                        BankPPSMTPpsPrimaryCardView.uYRSwDm(mediaPlayer);
                    }
                });
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final void rJCQt16(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, TextView textView, boolean z10) {
        RotateDrawable rotateDrawable;
        if (z10) {
            Drawable drawable = textView.getCompoundDrawables()[2];
            rotateDrawable = drawable instanceof RotateDrawable ? (RotateDrawable) drawable : null;
            if (rotateDrawable != null) {
                rotateDrawable.setFromDegrees(0.0f);
                rotateDrawable.setToDegrees(180.0f);
                ObjectAnimator.ofInt(rotateDrawable, "level", 0, ModuleDescriptor.MODULE_VERSION).start();
                return;
            }
            return;
        }
        Drawable drawable2 = textView.getCompoundDrawables()[2];
        rotateDrawable = drawable2 instanceof RotateDrawable ? (RotateDrawable) drawable2 : null;
        if (rotateDrawable != null) {
            rotateDrawable.setFromDegrees(180.0f);
            rotateDrawable.setToDegrees(0.0f);
            ObjectAnimator.ofInt(rotateDrawable, "level", 0, ModuleDescriptor.MODULE_VERSION).start();
        }
    }

    public static final void rtsRj(BankPPSMTPpsPrimaryCardView bankPPSMTPpsPrimaryCardView, Ref.IntRef intRef, String str) {
        bankPPSMTPpsPrimaryCardView.getBinding().pz7TsV.setBackgroundColor(Color.parseColor("#00b9f5"));
        bankPPSMTPpsPrimaryCardView.getBinding().pz7TsV.setLayerType(1, null);
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        LinearLayout llTimeTakenView = bankPPSMTPpsPrimaryCardView.getBinding().pz7TsV;
        Intrinsics.checkNotNullExpressionValue(llTimeTakenView, "llTimeTakenView");
        bankPpsExtensions.show(llTimeTakenView);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bankPPSMTPpsPrimaryCardView.getBinding().pz7TsV, "translationY", intRef.element, 0.0f);
        BankPPSMtPPSGTMHelper bankPPSMtPPSGTMHelper = BankPPSMtPPSGTMHelper.INSTANCE;
        objectAnimatorOfFloat.setDuration(bankPPSMtPPSGTMHelper.getPostTxnAnimationDuration());
        objectAnimatorOfFloat.start();
        bankPPSMTPpsPrimaryCardView.getBinding().pz7TsV.setVisibility(0);
        bankPPSMTPpsPrimaryCardView.getBinding().egwiL.setText(str);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(bankPPSMTPpsPrimaryCardView.getBinding().pz7TsV, "scaleY", 0.1f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(bankPPSMTPpsPrimaryCardView.getBinding().pz7TsV, "translationY", intRef.element);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        animatorSet.setDuration(bankPPSMtPPSGTMHelper.getPostTxnAnimationDuration());
        animatorSet.setStartDelay(bankPPSMtPPSGTMHelper.getPostTxnAnimationStartDelay());
        animatorSet.start();
        TuplesKt.to(objectAnimatorOfFloat, animatorSet);
        animatorSet.addListener(new MF0hzK(bankPPSMTPpsPrimaryCardView));
    }

    public static final void uYRSwDm(MediaPlayer mediaPlayer) {
        mediaPlayer.release();
    }

    public final void ceTXybVl() {
        getBinding().gzG2nSGx.setOnClickListener(new View.OnClickListener() { // from class: R8.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankPPSMTPpsPrimaryCardView.mTWLV(this.njNibPNp, view);
            }
        });
        TextView inrOnIntlCurrency = getBinding().fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency, "inrOnIntlCurrency");
        if (inrOnIntlCurrency.getVisibility() == 0) {
            getBinding().fdmP9GD.setOnClickListener(new View.OnClickListener() { // from class: R8.VI3TfJlk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BankPPSMTPpsPrimaryCardView.eImdmIyv(this.njNibPNp, view);
                }
            });
        }
    }

    public final void d3penA() {
        String commentMessage;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.zigsCJW;
        String string = (bankPPSPostTransactionUIDataModel == null || (commentMessage = bankPPSPostTransactionUIDataModel.getCommentMessage()) == null) ? null : StringsKt.trim((CharSequence) commentMessage).toString();
        if (string == null || string.length() == 0) {
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            ConstraintLayout layoutComment = getBinding().vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(layoutComment, "layoutComment");
            bankPpsExtensions.gone(layoutComment);
            return;
        }
        BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
        ConstraintLayout layoutComment2 = getBinding().vskcqLTQ;
        Intrinsics.checkNotNullExpressionValue(layoutComment2, "layoutComment");
        bankPpsExtensions2.show(layoutComment2);
    }

    public final void eTQUrp() {
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.zigsCJW;
        if ((bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() : null) != BankPPSTxnStatus.SUCCESS) {
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            ImageView statusIv = getBinding().aunfN;
            Intrinsics.checkNotNullExpressionValue(statusIv, "statusIv");
            bankPpsExtensions.show(statusIv);
        }
        BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
        BankPPSCircularProgressBar processPb = getBinding().lw3QOa;
        Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
        bankPpsExtensions2.gone(processPb);
        ImageView pollingStatusIv = getBinding().bBHqyf;
        Intrinsics.checkNotNullExpressionValue(pollingStatusIv, "pollingStatusIv");
        bankPpsExtensions2.gone(pollingStatusIv);
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0254  */
    /* JADX WARN: Code duplicated, block: B:113:0x0261  */
    /* JADX WARN: Code duplicated, block: B:115:0x0267  */
    /* JADX WARN: Code duplicated, block: B:116:0x0270  */
    /* JADX WARN: Code duplicated, block: B:138:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:141:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:143:0x02da  */
    public final void egsKh() {
        ArrayList<BankPPSCTA> bankPPSCTAList;
        Object obj;
        BankPPSTxnMeta bankPPSTxnMeta;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo;
        String referenceNo;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel;
        String receiverInstrumentDesc;
        String string;
        String receiverInstrumentLogoUrl;
        String string2;
        String receiverInstrumentLogoUrl2;
        Integer receiverInstrumentLogoRes;
        Object objM429constructorimpl;
        String bankInstrumentDesString;
        String receiverInstrumentDesc2;
        Integer paymentCounter;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo2;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.zigsCJW;
        if (bankPPSPostTransactionUIDataModel2 != null) {
            BankPPSShimmerTextView bankPPSShimmerTextView = getBinding().nhkrxQ;
            String receiversName = bankPPSPostTransactionUIDataModel2.getReceiversName();
            if (receiversName == null) {
                receiversName = "";
            }
            bankPPSShimmerTextView.setText(receiversName);
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            TextView paymentStatusTv = getBinding().ca3iT;
            Intrinsics.checkNotNullExpressionValue(paymentStatusTv, "paymentStatusTv");
            bankPpsExtensions.setOrHideText(paymentStatusTv, bankPPSPostTransactionUIDataModel2.getTxnHeader());
            TextView txnConvienceFeeTV = getBinding().hPPIn;
            Intrinsics.checkNotNullExpressionValue(txnConvienceFeeTV, "txnConvienceFeeTV");
            HashMap<String, String> extraInfo = bankPPSPostTransactionUIDataModel2.getExtraInfo();
            bankPpsExtensions.setOrHideText(txnConvienceFeeTV, extraInfo != null ? extraInfo.get("convenience_fee_hint") : null);
            TextView textView = getBinding().jac3rpKK;
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            textView.setText(bankMTPpsUtils.getDateFromMiliSeconds(Long.valueOf(Long.parseLong(bankPPSPostTransactionUIDataModel2.getTimeStamp())), "dd MMM, hh:mm a"));
            TextView orderIdTv = getBinding().i2VlO;
            Intrinsics.checkNotNullExpressionValue(orderIdTv, "orderIdTv");
            BankPPSTxnMeta bankPPSTxnMeta2 = bankPPSPostTransactionUIDataModel2.getBankPPSTxnMeta();
            bankPpsExtensions.setOrHideText(orderIdTv, (bankPPSTxnMeta2 == null || (bankPPSTxnReferenceInfo2 = bankPPSTxnMeta2.getBankPPSTxnReferenceInfo()) == null) ? null : bankPPSTxnReferenceInfo2.getReferenceNo());
            BankPPSAccurateWidthTextView bankPPSAccurateWidthTextView = getBinding().zYD7SXW6;
            String commentMessage = bankPPSPostTransactionUIDataModel2.getCommentMessage();
            bankPPSAccurateWidthTextView.setText(commentMessage != null ? commentMessage : "");
            TextView txnPrimaryMsg = getBinding().tEbMphw;
            Intrinsics.checkNotNullExpressionValue(txnPrimaryMsg, "txnPrimaryMsg");
            bankPpsExtensions.setOrHideText(txnPrimaryMsg, bankPPSPostTransactionUIDataModel2.getTxnMessage());
            getBinding().lw3QOa.setMaximum(45.0f);
            if (bankPPSPostTransactionUIDataModel2.getPaymentCounter() == null || ((paymentCounter = bankPPSPostTransactionUIDataModel2.getPaymentCounter()) != null && paymentCounter.intValue() == 0)) {
                TextView paymentCounterTv = getBinding().zigsCJW;
                Intrinsics.checkNotNullExpressionValue(paymentCounterTv, "paymentCounterTv");
                bankPpsExtensions.gone(paymentCounterTv);
            } else {
                getBinding().zigsCJW.setText(bankPPSPostTransactionUIDataModel2.getPaymentCounter().toString());
            }
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.i2VlO;
            if ((bankPPSPostTxnEventSharedViewModelBankPPS != null ? bankPPSPostTxnEventSharedViewModelBankPPS.getPayeeDrawable() : null) != null) {
                ImageView imageView = getBinding().kEFka3;
                BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = this.i2VlO;
                imageView.setImageDrawable(bankPPSPostTxnEventSharedViewModelBankPPS2 != null ? bankPPSPostTxnEventSharedViewModelBankPPS2.getPayeeDrawable() : null);
            } else {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel3 = this.zigsCJW;
                if ((bankPPSPostTransactionUIDataModel3 != null ? bankPPSPostTransactionUIDataModel3.getSource() : null) == BankPPSSourceVertical.P2M) {
                    BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel4 = this.zigsCJW;
                    String receiversImage = bankPPSPostTransactionUIDataModel4 != null ? bankPPSPostTransactionUIDataModel4.getReceiversImage() : null;
                    if (receiversImage == null || StringsKt.isBlank(receiversImage)) {
                        ImageView receiverIv = getBinding().kEFka3;
                        Intrinsics.checkNotNullExpressionValue(receiverIv, "receiverIv");
                        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel5 = this.zigsCJW;
                        String receiversImage2 = bankPPSPostTransactionUIDataModel5 != null ? bankPPSPostTransactionUIDataModel5.getReceiversImage() : null;
                        Context context = getContext();
                        int i10 = S9Hj6Bxi.bank_pps_ic_merchant_default_logo_pps;
                        Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(context, i10);
                        Drawable drawableOsx7Pl0E2 = RFQ3AA8.osx7Pl0E(getContext(), i10);
                        TextView nameInitialsTv = getBinding().dNE3s;
                        Intrinsics.checkNotNullExpressionValue(nameInitialsTv, "nameInitialsTv");
                        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel6 = this.zigsCJW;
                        String receiversName2 = bankPPSPostTransactionUIDataModel6 != null ? bankPPSPostTransactionUIDataModel6.getReceiversName() : null;
                        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.i2VlO;
                        bankMTPpsUtils.loadProfileImage(receiverIv, receiversImage2, drawableOsx7Pl0E, drawableOsx7Pl0E2, nameInitialsTv, receiversName2, bankPPSPostTxnEventSharedViewModelBankPPS3 != null ? bankPPSPostTxnEventSharedViewModelBankPPS3.getBgColor() : null, new Htm2j0A(this));
                    } else {
                        getBinding().dNE3s.setVisibility(8);
                        getBinding().kEFka3.setImageResource(S9Hj6Bxi.bank_pps_ic_merchant_default_logo_pps);
                    }
                } else {
                    ImageView receiverIv2 = getBinding().kEFka3;
                    Intrinsics.checkNotNullExpressionValue(receiverIv2, "receiverIv");
                    BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel7 = this.zigsCJW;
                    String receiversImage3 = bankPPSPostTransactionUIDataModel7 != null ? bankPPSPostTransactionUIDataModel7.getReceiversImage() : null;
                    Context context2 = getContext();
                    int i11 = S9Hj6Bxi.bank_pps_profile_logout_pps;
                    Drawable drawableOsx7Pl0E3 = RFQ3AA8.osx7Pl0E(context2, i11);
                    Drawable drawableOsx7Pl0E4 = RFQ3AA8.osx7Pl0E(getContext(), i11);
                    TextView nameInitialsTv2 = getBinding().dNE3s;
                    Intrinsics.checkNotNullExpressionValue(nameInitialsTv2, "nameInitialsTv");
                    BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel8 = this.zigsCJW;
                    String receiversName3 = bankPPSPostTransactionUIDataModel8 != null ? bankPPSPostTransactionUIDataModel8.getReceiversName() : null;
                    BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS4 = this.i2VlO;
                    bankMTPpsUtils.loadProfileImage(receiverIv2, receiversImage3, drawableOsx7Pl0E3, drawableOsx7Pl0E4, nameInitialsTv2, receiversName3, bankPPSPostTxnEventSharedViewModelBankPPS4 != null ? bankPPSPostTxnEventSharedViewModelBankPPS4.getBgColor() : null, new WhHljYR(this));
                }
            }
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel9 = this.zigsCJW;
            String string3 = (bankPPSPostTransactionUIDataModel9 == null || (receiverInstrumentDesc2 = bankPPSPostTransactionUIDataModel9.getReceiverInstrumentDesc()) == null) ? null : StringsKt.trim((CharSequence) receiverInstrumentDesc2).toString();
            if (string3 == null || string3.length() == 0) {
                BankPPSShimmerTextView receiverInstrumentDescTv = getBinding().qLTwSRg;
                Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv, "receiverInstrumentDescTv");
                bankPpsExtensions.show(receiverInstrumentDescTv);
            } else {
                BankPPSShimmerTextView receiverInstrumentDescTv2 = getBinding().qLTwSRg;
                Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv2, "receiverInstrumentDescTv");
                bankPpsExtensions.show(receiverInstrumentDescTv2);
                BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS5 = this.i2VlO;
                if ((bankPPSPostTxnEventSharedViewModelBankPPS5 != null ? bankPPSPostTxnEventSharedViewModelBankPPS5.getBankInstrumentDesSpannable() : null) == null) {
                    getBinding().qLTwSRg.setText(string3);
                    bankPPSPostTransactionUIDataModel = this.zigsCJW;
                    if (bankPPSPostTransactionUIDataModel != null) {
                        receiverInstrumentDesc = bankPPSPostTransactionUIDataModel.getReceiverInstrumentDesc();
                        if (receiverInstrumentDesc != null) {
                            string = StringsKt.trim((CharSequence) receiverInstrumentDesc).toString();
                        } else {
                            string = null;
                        }
                        if (string != null && string.length() != 0) {
                            if (bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoRes() != null || ((receiverInstrumentLogoRes = bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoRes()) != null && receiverInstrumentLogoRes.intValue() == 0)) {
                                receiverInstrumentLogoUrl = bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoUrl();
                                if (receiverInstrumentLogoUrl != null) {
                                    string2 = StringsKt.trim((CharSequence) receiverInstrumentLogoUrl).toString();
                                } else {
                                    string2 = null;
                                }
                                if (string2 != null && string2.length() != 0 && (receiverInstrumentLogoUrl2 = bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoUrl()) != null) {
                                    VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                                    Context context3 = getContext();
                                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                                    VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context3), receiverInstrumentLogoUrl2, null, 2, null).gbFHS2(null, new W5mV2ako(this));
                                }
                            } else {
                                try {
                                    Result.Companion companion = Result.INSTANCE;
                                    objM429constructorimpl = Result.m429constructorimpl(RFQ3AA8.osx7Pl0E(getContext(), bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoRes().intValue()));
                                } catch (Throwable th2) {
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                                }
                                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                                    objM429constructorimpl = null;
                                }
                                Drawable drawable = (Drawable) objM429constructorimpl;
                                if (drawable != null) {
                                    BankPPSShimmerTextView receiverInstrumentDescTv3 = getBinding().qLTwSRg;
                                    Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv3, "receiverInstrumentDescTv");
                                    uTIfLNK0(drawable, receiverInstrumentDescTv3);
                                }
                            }
                        }
                    }
                } else {
                    BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS6 = this.i2VlO;
                    if (Intrinsics.areEqual((bankPPSPostTxnEventSharedViewModelBankPPS6 == null || (bankInstrumentDesString = bankPPSPostTxnEventSharedViewModelBankPPS6.getBankInstrumentDesString()) == null) ? null : StringsKt.trim((CharSequence) bankInstrumentDesString).toString(), string3)) {
                        BankPPSShimmerTextView bankPPSShimmerTextView2 = getBinding().qLTwSRg;
                        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS7 = this.i2VlO;
                        bankPPSShimmerTextView2.setText(bankPPSPostTxnEventSharedViewModelBankPPS7 != null ? bankPPSPostTxnEventSharedViewModelBankPPS7.getBankInstrumentDesSpannable() : null);
                    } else {
                        getBinding().qLTwSRg.setText(string3);
                        bankPPSPostTransactionUIDataModel = this.zigsCJW;
                        if (bankPPSPostTransactionUIDataModel != null) {
                            receiverInstrumentDesc = bankPPSPostTransactionUIDataModel.getReceiverInstrumentDesc();
                            if (receiverInstrumentDesc != null) {
                                string = StringsKt.trim((CharSequence) receiverInstrumentDesc).toString();
                            } else {
                                string = null;
                            }
                            if (string != null) {
                                if (bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoRes() != null) {
                                    receiverInstrumentLogoUrl = bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoUrl();
                                    if (receiverInstrumentLogoUrl != null) {
                                        string2 = StringsKt.trim((CharSequence) receiverInstrumentLogoUrl).toString();
                                    } else {
                                        string2 = null;
                                    }
                                    if (string2 != null) {
                                        VVpVRy.MY3jR mY3jR2 = VVpVRy.dhljW;
                                        Context context4 = getContext();
                                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                                        VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context4), receiverInstrumentLogoUrl2, null, 2, null).gbFHS2(null, new W5mV2ako(this));
                                    }
                                } else {
                                    receiverInstrumentLogoUrl = bankPPSPostTransactionUIDataModel.getReceiverInstrumentLogoUrl();
                                    if (receiverInstrumentLogoUrl != null) {
                                        string2 = StringsKt.trim((CharSequence) receiverInstrumentLogoUrl).toString();
                                    } else {
                                        string2 = null;
                                    }
                                    if (string2 != null) {
                                        VVpVRy.MY3jR mY3jR3 = VVpVRy.dhljW;
                                        Context context5 = getContext();
                                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                                        VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR3.eszJ2B0a(context5), receiverInstrumentLogoUrl2, null, 2, null).gbFHS2(null, new W5mV2ako(this));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            z3luKc();
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel10 = this.zigsCJW;
            if (bankPPSPostTransactionUIDataModel10 != null && (bankPPSTxnMeta = bankPPSPostTransactionUIDataModel10.getBankPPSTxnMeta()) != null && (bankPPSTxnReferenceInfo = bankPPSTxnMeta.getBankPPSTxnReferenceInfo()) != null && (referenceNo = bankPPSTxnReferenceInfo.getReferenceNo()) != null) {
                if (referenceNo.length() == 0) {
                    referenceNo = null;
                }
                if (referenceNo != null) {
                    jdF33N();
                }
            }
            d3penA();
            ConstraintLayout constraintLayout = (ConstraintLayout) findViewWithTag("FETCHED_BALANCE_VIEW");
            if (constraintLayout != null) {
                getBinding().xnFvJEz.removeView(constraintLayout);
            }
            BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
            View stubView = getBinding().lxTJQA;
            Intrinsics.checkNotNullExpressionValue(stubView, "stubView");
            bankPpsExtensions2.show(stubView);
            Objects.toString(bankPPSPostTransactionUIDataModel2.getBankPPSTxnStatus());
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel11 = this.zigsCJW;
            setCardBackgroundColor(Color.parseColor(bankPPSPostTransactionUIDataModel11 != null ? bankPPSPostTransactionUIDataModel11.getPcColorCode() : null));
            int i12 = Y1YjOjK6.eszJ2B0a[bankPPSPostTransactionUIDataModel2.getBankPPSTxnStatus().ordinal()];
            if (i12 == 1) {
                ImageView statusIv = getBinding().aunfN;
                Intrinsics.checkNotNullExpressionValue(statusIv, "statusIv");
                bankPpsExtensions2.gone(statusIv);
                LottieAnimationView successLv = getBinding().c7YX1WU9;
                Intrinsics.checkNotNullExpressionValue(successLv, "successLv");
                bankPpsExtensions2.gone(successLv);
                BankPPSShimmerTextView receiverInstrumentDescTv4 = getBinding().qLTwSRg;
                Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv4, "receiverInstrumentDescTv");
                bankPpsExtensions2.show(receiverInstrumentDescTv4);
                BankPPSCircularProgressBar processPb = getBinding().lw3QOa;
                Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
                bankPpsExtensions2.show(processPb);
                ConstraintLayout layoutComment = getBinding().vskcqLTQ;
                Intrinsics.checkNotNullExpressionValue(layoutComment, "layoutComment");
                bankPpsExtensions2.gone(layoutComment);
                LinearLayout relBottom = getBinding().gmzPK.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(relBottom, "relBottom");
                bankPpsExtensions2.gone(relBottom);
                LinearLayout llTimeTakenView = getBinding().pz7TsV;
                Intrinsics.checkNotNullExpressionValue(llTimeTakenView, "llTimeTakenView");
                bankPpsExtensions2.gone(llTimeTakenView);
                TextView txnPrimaryMsg2 = getBinding().tEbMphw;
                Intrinsics.checkNotNullExpressionValue(txnPrimaryMsg2, "txnPrimaryMsg");
                bankPpsExtensions2.gone(txnPrimaryMsg2);
                TextView timestampTv = getBinding().jac3rpKK;
                Intrinsics.checkNotNullExpressionValue(timestampTv, "timestampTv");
                bankPpsExtensions2.gone(timestampTv);
                TextView orderIdTv2 = getBinding().i2VlO;
                Intrinsics.checkNotNullExpressionValue(orderIdTv2, "orderIdTv");
                bankPpsExtensions2.gone(orderIdTv2);
                if (getBinding().vo5p9AUA.getPaint().isStrikeThruText()) {
                    getBinding().vo5p9AUA.setPaintFlags(getBinding().vo5p9AUA.getPaintFlags());
                }
                if (getBinding().c7YX1WU9.isAnimating()) {
                    getBinding().c7YX1WU9.pauseAnimation();
                }
                getBinding().nhkrxQ.rjljd6i();
                getBinding().qLTwSRg.rjljd6i();
                getBinding().vo5p9AUA.rjljd6i();
            } else if (i12 == 2) {
                gA0EO();
            } else if (i12 == 3 || i12 == 4) {
                BankPPSAccurateWidthTextView commentTv = getBinding().zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(commentTv, "commentTv");
                bankPpsExtensions2.gone(commentTv);
                rjljd6i();
                getBinding().aunfN.setImageResource(S9Hj6Bxi.bank_pps_ic_status_pending_pps);
                if (getBinding().vo5p9AUA.getPaint().isStrikeThruText()) {
                    getBinding().vo5p9AUA.setPaintFlags(getBinding().vo5p9AUA.getPaintFlags());
                }
                ConstraintLayout layoutComment2 = getBinding().vskcqLTQ;
                Intrinsics.checkNotNullExpressionValue(layoutComment2, "layoutComment");
                bankPpsExtensions2.show(layoutComment2);
            } else {
                if (i12 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                rjljd6i();
                getBinding().aunfN.setImageResource(S9Hj6Bxi.bank_pps_ic_bank_pps_timeline_status_failed);
                ImageView statusIv2 = getBinding().aunfN;
                Intrinsics.checkNotNullExpressionValue(statusIv2, "statusIv");
                bankPpsExtensions2.show(statusIv2);
                TextView paymentStatusTv2 = getBinding().ca3iT;
                Intrinsics.checkNotNullExpressionValue(paymentStatusTv2, "paymentStatusTv");
                bankPpsExtensions2.show(paymentStatusTv2);
                d3penA();
                sMxPLer();
                eTQUrp();
            }
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel12 = this.zigsCJW;
            if (bankPPSPostTransactionUIDataModel12 != null && (bankPPSCTAList = bankPPSPostTransactionUIDataModel12.getBankPPSCTAList()) != null) {
                if (bankPPSCTAList.isEmpty()) {
                    GJpNs6 binding = getBinding();
                    TextView primaryLeftCtaBtn = binding.sRtu3PUY;
                    Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn, "primaryLeftCtaBtn");
                    bankPpsExtensions2.gone(primaryLeftCtaBtn);
                    TextView primaryCenterCtaBtn = binding.cOkM2;
                    Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn, "primaryCenterCtaBtn");
                    bankPpsExtensions2.gone(primaryCenterCtaBtn);
                    TextView primaryRightCtaBtn = binding.ytgMq;
                    Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn, "primaryRightCtaBtn");
                    bankPpsExtensions2.gone(primaryRightCtaBtn);
                    obj = binding;
                } else {
                    int size = bankPPSCTAList.size();
                    int i13 = 0;
                    int i14 = 0;
                    while (i13 < size) {
                        BankPPSCTA bankPPSCTA = bankPPSCTAList.get(i13);
                        i13++;
                        int i15 = i14 + 1;
                        if (i14 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        BankPPSCTA bankPPSCTA2 = bankPPSCTA;
                        if (i14 == 0) {
                            TextView primaryLeftCtaBtn2 = getBinding().sRtu3PUY;
                            Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn2, "primaryLeftCtaBtn");
                            yxejkub(primaryLeftCtaBtn2, bankPPSCTA2, i14);
                        } else if (i14 == 1) {
                            TextView primaryCenterCtaBtn2 = getBinding().cOkM2;
                            Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn2, "primaryCenterCtaBtn");
                            yxejkub(primaryCenterCtaBtn2, bankPPSCTA2, i14);
                        } else if (i14 == 2) {
                            TextView primaryRightCtaBtn2 = getBinding().ytgMq;
                            Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn2, "primaryRightCtaBtn");
                            yxejkub(primaryRightCtaBtn2, bankPPSCTA2, i14);
                        }
                        i14 = i15;
                    }
                    obj = Unit.INSTANCE;
                }
                if (obj != null) {
                    return;
                }
            }
            GJpNs6 binding2 = getBinding();
            BankPpsExtensions bankPpsExtensions3 = BankPpsExtensions.INSTANCE;
            TextView primaryLeftCtaBtn3 = binding2.sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn3, "primaryLeftCtaBtn");
            bankPpsExtensions3.gone(primaryLeftCtaBtn3);
            TextView primaryCenterCtaBtn3 = binding2.cOkM2;
            Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn3, "primaryCenterCtaBtn");
            bankPpsExtensions3.gone(primaryCenterCtaBtn3);
            TextView primaryRightCtaBtn3 = binding2.ytgMq;
            Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn3, "primaryRightCtaBtn");
            bankPpsExtensions3.gone(primaryRightCtaBtn3);
        }
    }

    public final void f4bPf() {
        if (this.ytgMq) {
            return;
        }
        if (this.ca3iT != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.zigsCJW;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter("Processing_screen_timer_impression", "eventDescription");
            Ctz0A ctz0AEszJ2B0a = new Ctz0A("Processing_screen_timer_impression").eLbhX59K("event_action", "Processing_screen_timer_impression").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null));
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            ctz0AEszJ2B0a.eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2);
        }
        this.ytgMq = true;
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        TextView txnPrimaryMsg = getBinding().tEbMphw;
        Intrinsics.checkNotNullExpressionValue(txnPrimaryMsg, "txnPrimaryMsg");
        bankPpsExtensions.setOrHideText(txnPrimaryMsg, getContext().getString(DfHk7.bank_pps_payment_pending_msg));
        BankPPSShimmerTextView receiverInstrumentDescTv = getBinding().qLTwSRg;
        Intrinsics.checkNotNullExpressionValue(receiverInstrumentDescTv, "receiverInstrumentDescTv");
        bankPpsExtensions.show(receiverInstrumentDescTv);
        BankPPSCircularProgressBar processPb = getBinding().lw3QOa;
        Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
        bankPpsExtensions.show(processPb);
        getBinding().lw3QOa.setIndeterminate(false);
        getBinding().lw3QOa.setBackground(RFQ3AA8.osx7Pl0E(getContext(), S9Hj6Bxi.bank_pps_circle_shape_orange_pps));
        getBinding().lw3QOa.setForegroundStrokeColor(getResources().getColor(PxxW8Q1.bank_pps_white, null));
        BankPPSCircularProgressBar processPb2 = getBinding().lw3QOa;
        Intrinsics.checkNotNullExpressionValue(processPb2, "processPb");
        bankPpsExtensions.show(processPb2);
        LottieAnimationView successLv = getBinding().c7YX1WU9;
        Intrinsics.checkNotNullExpressionValue(successLv, "successLv");
        bankPpsExtensions.gone(successLv);
        TextView timerTv = getBinding().unpHX;
        Intrinsics.checkNotNullExpressionValue(timerTv, "timerTv");
        bankPpsExtensions.show(timerTv);
        getTimerAnimator().start();
        getTimer().start();
    }

    public final void fk0tr() {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS.getHasSuccessActionPlayed();
        }
        synchronized (this) {
            try {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.zigsCJW;
                if ((bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() : null) == BankPPSTxnStatus.SUCCESS) {
                    Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new M9pTPo(this, null), 3, null);
                    BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = this.i2VlO;
                    if (bankPPSPostTxnEventSharedViewModelBankPPS2 != null && !bankPPSPostTxnEventSharedViewModelBankPPS2.getHasSuccessActionPlayed()) {
                        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.i2VlO;
                        if (bankPPSPostTxnEventSharedViewModelBankPPS3 != null) {
                            bankPPSPostTxnEventSharedViewModelBankPPS3.updateSuccessActionPlayed(true);
                        }
                        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS4 = this.i2VlO;
                        if (bankPPSPostTxnEventSharedViewModelBankPPS4 != null) {
                            bankPPSPostTxnEventSharedViewModelBankPPS4.updateSuccessAnimationStatus(false);
                        }
                        Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new UpCEL(this, null), 3, null);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0121  */
    public final void gA0EO() {
        String timeStamp;
        long txnStartTime;
        long jCoerceAtLeast;
        BankPPSTxnMeta bankPPSTxnMeta;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo;
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS.setLottieViewLocation(getBinding().c7YX1WU9);
        }
        getBinding().c7YX1WU9.setVisibility(4);
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        BankPPSCircularProgressBar processPb = getBinding().lw3QOa;
        Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
        bankPpsExtensions.gone(processPb);
        TextView timerTv = getBinding().unpHX;
        Intrinsics.checkNotNullExpressionValue(timerTv, "timerTv");
        bankPpsExtensions.gone(timerTv);
        TextView txnPrimaryMsg = getBinding().tEbMphw;
        Intrinsics.checkNotNullExpressionValue(txnPrimaryMsg, "txnPrimaryMsg");
        bankPpsExtensions.gone(txnPrimaryMsg);
        ImageView statusIv = getBinding().aunfN;
        Intrinsics.checkNotNullExpressionValue(statusIv, "statusIv");
        bankPpsExtensions.gone(statusIv);
        ImageView pollingStatusIv = getBinding().bBHqyf;
        Intrinsics.checkNotNullExpressionValue(pollingStatusIv, "pollingStatusIv");
        bankPpsExtensions.gone(pollingStatusIv);
        TextView paymentStatusTv = getBinding().ca3iT;
        Intrinsics.checkNotNullExpressionValue(paymentStatusTv, "paymentStatusTv");
        bankPpsExtensions.gone(paymentStatusTv);
        ImageView icMessage = getBinding().xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(icMessage, "icMessage");
        bankPpsExtensions.show(icMessage);
        d3penA();
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.zigsCJW;
        Long lValueOf = null;
        String referenceNo = (bankPPSPostTransactionUIDataModel == null || (bankPPSTxnMeta = bankPPSPostTransactionUIDataModel.getBankPPSTxnMeta()) == null || (bankPPSTxnReferenceInfo = bankPPSTxnMeta.getBankPPSTxnReferenceInfo()) == null) ? null : bankPPSTxnReferenceInfo.getReferenceNo();
        if (referenceNo != null && referenceNo.length() != 0) {
            jdF33N();
        }
        if (getBinding().vo5p9AUA.getPaint().isStrikeThruText()) {
            getBinding().vo5p9AUA.setPaintFlags(getBinding().vo5p9AUA.getPaintFlags());
        }
        getBinding().nhkrxQ.dUI84();
        getBinding().qLTwSRg.dUI84();
        getBinding().vo5p9AUA.dUI84();
        fk0tr();
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.zigsCJW;
        if ((bankPPSPostTransactionUIDataModel2 != null ? bankPPSPostTransactionUIDataModel2.getSource() : null) == BankPPSSourceVertical.P2M) {
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = this.i2VlO;
            if (bankPPSPostTxnEventSharedViewModelBankPPS2 != null) {
                txnStartTime = bankPPSPostTxnEventSharedViewModelBankPPS2.getTxnStartTime();
                lValueOf = Long.valueOf(txnStartTime);
            }
        } else {
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel3 = this.zigsCJW;
            if (bankPPSPostTransactionUIDataModel3 != null && (timeStamp = bankPPSPostTransactionUIDataModel3.getTimeStamp()) != null) {
                txnStartTime = Long.parseLong(timeStamp);
                lValueOf = Long.valueOf(txnStartTime);
            }
        }
        if (lValueOf != null) {
            jCoerceAtLeast = RangesKt.coerceAtLeast(System.currentTimeMillis() - lValueOf.longValue(), 0L);
            if (jCoerceAtLeast <= 0) {
                jCoerceAtLeast = 2000;
            }
        } else {
            jCoerceAtLeast = 2000;
        }
        long j10 = jCoerceAtLeast / ((long) 1000);
        LinearLayout relBottom = getBinding().gmzPK.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(relBottom, "relBottom");
        bankPpsExtensions.show(relBottom);
        BankPPSMtPPSGTMHelper bankPPSMtPPSGTMHelper = BankPPSMtPPSGTMHelper.INSTANCE;
        bankPPSMtPPSGTMHelper.getPostTxnAnimationDuration();
        bankPPSMtPPSGTMHelper.getPostTxnAnimationStartDelay();
        bankPPSMtPPSGTMHelper.getPostTxnCashBackAnimationDuration();
        bankPPSMtPPSGTMHelper.getPostTxnAnimationCashBackAStartDelay();
        bankPPSMtPPSGTMHelper.getPostTxnAnimationCashBackTranslationY();
        bankPPSMtPPSGTMHelper.getPostTxnAnimationTranslationY();
        zPJpxWz(jCoerceAtLeast);
    }

    public final GJpNs6 getBinding() {
        return (GJpNs6) this.binding.getValue();
    }

    public final void jdF33N() {
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel;
        BankPPSTxnMeta bankPPSTxnMeta;
        BankPPSTxnReferenceInfo bankPPSTxnReferenceInfo;
        String referenceNo;
        String orderId;
        GJpNs6 binding = getBinding();
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        TextView timestampTv = binding.jac3rpKK;
        Intrinsics.checkNotNullExpressionValue(timestampTv, "timestampTv");
        bankPpsExtensions.show(timestampTv);
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.zigsCJW;
        if ((bankPPSPostTransactionUIDataModel2 != null ? bankPPSPostTransactionUIDataModel2.getBankPPSTxnStatus() : null) != BankPPSTxnStatus.SUCCESS) {
            TextView orderIdTv = binding.i2VlO;
            Intrinsics.checkNotNullExpressionValue(orderIdTv, "orderIdTv");
            bankPpsExtensions.gone(orderIdTv);
            TextView timestampTv2 = binding.jac3rpKK;
            Intrinsics.checkNotNullExpressionValue(timestampTv2, "timestampTv");
            BankPpsExtensions.setMargins$default(bankPpsExtensions, timestampTv2, null, Integer.valueOf((int) getResources().getDimension(KPH7ZX6.dimen_8dp)), null, null, 13, null);
            return;
        }
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel3 = this.zigsCJW;
        if ((bankPPSPostTransactionUIDataModel3 != null ? bankPPSPostTransactionUIDataModel3.getIntTxnDetails() : null) != null) {
            TextView inrOnIntlCurrency = binding.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency, "inrOnIntlCurrency");
            bankPpsExtensions.show(inrOnIntlCurrency);
            Drawable drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(getContext(), S9Hj6Bxi.bank_pps_animated_rotate_arrow);
            if (drawableOsx7Pl0E != null) {
                binding.fdmP9GD.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawableOsx7Pl0E, (Drawable) null);
            }
            binding.fdmP9GD.setTextColor(RFQ3AA8.eLbhX59K(getContext(), PxxW8Q1.bank_pps_color_00b8f5));
            ceTXybVl();
            binding.fdmP9GD.setTypeface(null, 1);
            TextView inrOnIntlCurrency2 = binding.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency2, "inrOnIntlCurrency");
            BankPpsExtensions.setMargins$default(bankPpsExtensions, inrOnIntlCurrency2, null, Integer.valueOf((int) getResources().getDimension(KPH7ZX6.dimen_24dp)), null, null, 13, null);
            binding.jac3rpKK.setTypeface(null, 0);
            TextView timestampTv3 = binding.jac3rpKK;
            Intrinsics.checkNotNullExpressionValue(timestampTv3, "timestampTv");
            BankPpsExtensions.setMargins$default(bankPpsExtensions, timestampTv3, null, Integer.valueOf((int) getResources().getDimension(KPH7ZX6.dimen_22dp)), null, null, 13, null);
            TextView orderIdTv2 = binding.i2VlO;
            Intrinsics.checkNotNullExpressionValue(orderIdTv2, "orderIdTv");
            bankPpsExtensions.gone(orderIdTv2);
            return;
        }
        TextView orderIdTv3 = binding.i2VlO;
        Intrinsics.checkNotNullExpressionValue(orderIdTv3, "orderIdTv");
        bankPpsExtensions.show(orderIdTv3);
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel4 = this.zigsCJW;
        String string = (bankPPSPostTransactionUIDataModel4 == null || (orderId = bankPPSPostTransactionUIDataModel4.getOrderId()) == null) ? null : StringsKt.trim((CharSequence) orderId).toString();
        if ((string == null || string.length() == 0) && (bankPPSPostTransactionUIDataModel = this.zigsCJW) != null && (bankPPSTxnMeta = bankPPSPostTransactionUIDataModel.getBankPPSTxnMeta()) != null && (bankPPSTxnReferenceInfo = bankPPSTxnMeta.getBankPPSTxnReferenceInfo()) != null && (referenceNo = bankPPSTxnReferenceInfo.getReferenceNo()) != null) {
            binding.i2VlO.setText(getContext().getString(DfHk7.bank_pps_ref_no) + " " + referenceNo);
        }
        TextView timestampTv4 = binding.jac3rpKK;
        Intrinsics.checkNotNullExpressionValue(timestampTv4, "timestampTv");
        BankPpsExtensions.setMargins$default(bankPpsExtensions, timestampTv4, null, Integer.valueOf((int) getResources().getDimension(KPH7ZX6.dimen_24dp)), null, null, 13, null);
        binding.jac3rpKK.setTypeface(null, 1);
        ceTXybVl();
    }

    public final void mK94T(String str) {
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(str);
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: R8.Gyx10a
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    BankPPSMTPpsPrimaryCardView.c1pvtY(mediaPlayer2);
                }
            });
            mediaPlayer.prepareAsync();
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: R8.NUIvmoc
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    BankPPSMTPpsPrimaryCardView.nyeBEo(mediaPlayer2);
                }
            });
        } catch (Exception e10) {
            e10.printStackTrace();
            if (this.ca3iT != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                R0.q621agW(context, this.zigsCJW, "playSound(context) :: exceptioin occur message :: " + e10.getMessage());
            }
            EfnyevO.eszJ2B0a(getContext(), "Primary Card View:: playSound(path) :: exception occur message :: " + e10.getMessage());
        }
    }

    public final void myMyVU() {
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        ImageView statusIv = getBinding().aunfN;
        Intrinsics.checkNotNullExpressionValue(statusIv, "statusIv");
        bankPpsExtensions.gone(statusIv);
        BankPPSCircularProgressBar processPb = getBinding().lw3QOa;
        Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
        bankPpsExtensions.show(processPb);
        getBinding().lw3QOa.setForegroundStrokeColor(getResources().getColor(PxxW8Q1.bank_pps_transparent, null));
        ImageView pollingStatusIv = getBinding().bBHqyf;
        Intrinsics.checkNotNullExpressionValue(pollingStatusIv, "pollingStatusIv");
        bankPpsExtensions.gone(pollingStatusIv);
        getBinding().lw3QOa.setBackground(null);
    }

    public final void n84TFkA9(Throwable th2, String str) {
        th2.getMessage();
        Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new JH85XRg6(getContext(), str, null), 3, null);
        EfnyevO.eszJ2B0a(getContext(), "Primary Card View:: startSuccessAnim() :: exception : " + th2.getMessage());
    }

    public final void oyaOvpOs(final String str) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS.updateRibbonAnimationStatus(w2.RUNNING);
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        int postTxnAnimationTranslationY = BankPPSMtPPSGTMHelper.INSTANCE.getPostTxnAnimationTranslationY();
        intRef.element = postTxnAnimationTranslationY;
        if (postTxnAnimationTranslationY == 0) {
            intRef.element = 100;
        }
        getBinding().pz7TsV.setVisibility(0);
        getBinding().pz7TsV.post(new Runnable() { // from class: R8.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                BankPPSMTPpsPrimaryCardView.rtsRj(this.njNibPNp, intRef, str);
            }
        });
    }

    public final void rjljd6i() {
        String timeStamp;
        BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
        ImageView statusIv = getBinding().aunfN;
        Intrinsics.checkNotNullExpressionValue(statusIv, "statusIv");
        bankPpsExtensions.show(statusIv);
        ImageView pollingStatusIv = getBinding().bBHqyf;
        Intrinsics.checkNotNullExpressionValue(pollingStatusIv, "pollingStatusIv");
        bankPpsExtensions.gone(pollingStatusIv);
        TextView timerTv = getBinding().unpHX;
        Intrinsics.checkNotNullExpressionValue(timerTv, "timerTv");
        bankPpsExtensions.show(timerTv);
        LottieAnimationView successLv = getBinding().c7YX1WU9;
        Intrinsics.checkNotNullExpressionValue(successLv, "successLv");
        bankPpsExtensions.gone(successLv);
        LinearLayout relBottom = getBinding().gmzPK.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(relBottom, "relBottom");
        bankPpsExtensions.gone(relBottom);
        getBinding().nhkrxQ.dUI84();
        getBinding().qLTwSRg.dUI84();
        getBinding().vo5p9AUA.dUI84();
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.zigsCJW;
        String string = (bankPPSPostTransactionUIDataModel == null || (timeStamp = bankPPSPostTransactionUIDataModel.getTimeStamp()) == null) ? null : StringsKt.trim((CharSequence) timeStamp).toString();
        if (string == null || string.length() == 0) {
            TextView timestampTv = getBinding().jac3rpKK;
            Intrinsics.checkNotNullExpressionValue(timestampTv, "timestampTv");
            bankPpsExtensions.gone(timestampTv);
        } else {
            TextView timestampTv2 = getBinding().jac3rpKK;
            Intrinsics.checkNotNullExpressionValue(timestampTv2, "timestampTv");
            bankPpsExtensions.show(timestampTv2);
        }
    }

    public final void sMxPLer() {
        if (this.ytgMq) {
            this.ytgMq = false;
            getTimerAnimator().cancel();
            getBinding().lw3QOa.setBackground(RFQ3AA8.osx7Pl0E(getContext(), S9Hj6Bxi.bank_pps_circle_shape_white_pps));
            getBinding().lw3QOa.setForegroundStrokeColor(getResources().getColor(PxxW8Q1.bank_pps_status_processing_border, null));
            getTimer().cancel();
            getBinding().lw3QOa.setIndeterminate(true);
            getBinding().lw3QOa.setBackground(null);
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            BankPPSCircularProgressBar processPb = getBinding().lw3QOa;
            Intrinsics.checkNotNullExpressionValue(processPb, "processPb");
            bankPpsExtensions.gone(processPb);
            TextView timerTv = getBinding().unpHX;
            Intrinsics.checkNotNullExpressionValue(timerTv, "timerTv");
            bankPpsExtensions.gone(timerTv);
        }
    }

    public final void setAnalyticsViewModel(R0 analyticsViewModel) {
        Intrinsics.checkNotNullParameter(analyticsViewModel, "analyticsViewModel");
        this.ca3iT = analyticsViewModel;
    }

    public final void setData(BankPPSPostTransactionUIDataModel data) {
        if (data == null) {
            BankPpsExtensions.INSTANCE.gone(this);
            return;
        }
        this.zigsCJW = data;
        BankPpsExtensions.INSTANCE.show(this);
        egsKh();
    }

    public final void setEventViewModel(BankPPSPostTxnEventSharedViewModelBankPPS sharedViewModel) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        this.i2VlO = sharedViewModel;
        Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new OkJT6HP(this, null), 3, null);
        Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new B56B0(this, null), 3, null);
        Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new SbVH8J(this, null), 3, null);
    }

    public final void setLifeCycleOwner(RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.bBHqyf = owner;
    }

    public final void uTIfLNK0(final Drawable drawable, final BankPPSShimmerTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.postDelayed(new Runnable() { // from class: R8.VVpVRy
            @Override // java.lang.Runnable
            public final void run() {
                BankPPSMTPpsPrimaryCardView.q1ORKN(drawable, textView, this);
            }
        }, 50L);
    }

    public final String wtGiK9b() {
        try {
            InputStream inputStreamOpenRawResource = getContext().getResources().openRawResource(getContext().getResources().getIdentifier("bank_pps_payment_success_green_bg", "raw", getContext().getPackageName()));
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192);
            try {
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, null);
                    return text;
                } catch (Exception e10) {
                    e10.getMessage();
                    return null;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(bufferedReader, th2);
                    throw th3;
                }
            }
        } catch (Exception unused) {
            InputStream inputStreamOpen = getContext().getAssets().open("bank_pps_payment_success_green_bg");
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStreamOpen, Charsets.UTF_8), 8192);
            try {
                String text2 = TextStreamsKt.readText(bufferedReader2);
                CloseableKt.closeFinally(bufferedReader2, null);
                return text2;
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    CloseableKt.closeFinally(bufferedReader2, th4);
                    throw th5;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    public final void yxejkub(TextView textView, final BankPPSCTA bankPPSCTA, final int i10) {
        boolean z10;
        CWlPQz9u isPredefinedTxnIdFlow;
        if (bankPPSCTA != null) {
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            String deeplink = bankPPSCTA.getDeeplink();
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.i2VlO;
            if (bankPPSPostTxnEventSharedViewModelBankPPS != null && (isPredefinedTxnIdFlow = bankPPSPostTxnEventSharedViewModelBankPPS.getIsPredefinedTxnIdFlow()) != null) {
                z10 = ((Boolean) isPredefinedTxnIdFlow.getValue()).booleanValue();
            }
            if (!bankMTPpsUtils.isValidCTA(deeplink, z10)) {
                BankPpsExtensions.INSTANCE.gone(textView);
                return;
            }
            BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
            bankPpsExtensions.show(textView);
            textView.setText(bankPPSCTA.getLabel());
            bankPpsExtensions.setCTABg(textView, bankPPSCTA.getTheme());
            textView.setOnClickListener(new View.OnClickListener() { // from class: R8.SFMiYa
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BankPPSMTPpsPrimaryCardView.jAM6dcNA(this.njNibPNp, bankPPSCTA, i10, view);
                }
            });
        }
    }

    public final void z3luKc() {
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.zigsCJW;
        if (bankPPSPostTransactionUIDataModel != null) {
            String amountInInr = bankPPSPostTransactionUIDataModel.getAmountInInr();
            String string = amountInInr != null ? StringsKt.trim((CharSequence) amountInInr).toString() : null;
            if (string == null) {
                string = "";
            }
            String amountInForeignCurrency = bankPPSPostTransactionUIDataModel.getAmountInForeignCurrency();
            String string2 = amountInForeignCurrency != null ? StringsKt.trim((CharSequence) amountInForeignCurrency).toString() : null;
            if (string2 == null || string2.length() == 0) {
                BankPPSShimmerTextView bankPPSShimmerTextView = getBinding().vo5p9AUA;
                Context context = getContext();
                String string3 = context != null ? context.getString(DfHk7.bank_pps_rupees_with_amount, string) : null;
                bankPPSShimmerTextView.setText(string3 != null ? string3 : "");
                BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
                TextView inrOnIntlCurrency = getBinding().fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency, "inrOnIntlCurrency");
                bankPpsExtensions.gone(inrOnIntlCurrency);
            } else {
                BankPPSShimmerTextView bankPPSShimmerTextView2 = getBinding().vo5p9AUA;
                String currency = bankPPSPostTransactionUIDataModel.getCurrency();
                if (currency == null) {
                    currency = "";
                }
                String amountInForeignCurrency2 = bankPPSPostTransactionUIDataModel.getAmountInForeignCurrency();
                String string4 = amountInForeignCurrency2 != null ? StringsKt.trim((CharSequence) amountInForeignCurrency2).toString() : null;
                if (string4 == null) {
                    string4 = "";
                }
                bankPPSShimmerTextView2.setText(currency + string4);
                TextView textView = getBinding().fdmP9GD;
                Context context2 = getContext();
                String string5 = context2 != null ? context2.getString(DfHk7.bank_pps_inr_rupees_with_amount, string) : null;
                textView.setText(string5 != null ? string5 : "");
                BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
                TextView inrOnIntlCurrency2 = getBinding().fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(inrOnIntlCurrency2, "inrOnIntlCurrency");
                bankPpsExtensions2.show(inrOnIntlCurrency2);
            }
            Context context3 = getContext();
            if (context3 != null) {
                BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
                String string6 = getBinding().vo5p9AUA.getText().toString();
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.zigsCJW;
                bankMTPpsUtils.formatAmount(string6, context3, bankPPSPostTransactionUIDataModel2 != null ? bankPPSPostTransactionUIDataModel2.getCurrency() : null, getBinding().vo5p9AUA);
            }
        }
    }

    public final void zPJpxWz(long j10) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.i2VlO;
        if ((bankPPSPostTxnEventSharedViewModelBankPPS != null ? bankPPSPostTxnEventSharedViewModelBankPPS.getHasRibbonAnimationPlayed() : null) == w2.NOTSTARTED) {
            long j11 = j10 / ((long) 1000);
            int maxAnimationTime = BankPPSMtPPSGTMHelper.INSTANCE.getMaxAnimationTime();
            if (maxAnimationTime <= 0) {
                maxAnimationTime = 5000;
            }
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (Intrinsics.areEqual(bankMTPpsUtils.getMessagePostPaymentRocketAnimation(j10, context, maxAnimationTime), "")) {
                return;
            }
            if (this.ca3iT != null) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.zigsCJW;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter("pps_ribbon_impression", "eventDescription");
                new Ctz0A("pps_ribbon_impression").eLbhX59K("event_action", "pps_ribbon_impression").eLbhX59K("screenName", "mt_post_txn_screen_sdk").eszJ2B0a(BankMTPpsConstants.INSTANCE.getVerticalName(bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getSource() : null)).eLbhX59K("event_category", bankMTPpsUtils.getEventCategory(bankPPSPostTransactionUIDataModel)).aXYSYCVY(bankMTPpsUtils.getPaymentMode(bankPPSPostTransactionUIDataModel), 1).aXYSYCVY(bankMTPpsUtils.getPaymentCategory(bankPPSPostTransactionUIDataModel), 2).aXYSYCVY(bankMTPpsUtils.getPaymentStatus(bankPPSPostTransactionUIDataModel), 3).aXYSYCVY(bankMTPpsUtils.getTxnType(bankPPSPostTransactionUIDataModel), 4).aXYSYCVY(bankMTPpsUtils.getErrorCode(bankPPSPostTransactionUIDataModel), 5);
            }
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            oyaOvpOs(bankMTPpsUtils.getMessagePostPaymentRocketAnimation(j10, context3, maxAnimationTime));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSMTPpsPrimaryCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BankPPSMTPpsPrimaryCardView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankPPSMTPpsPrimaryCardView(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = LazyKt.lazy(new Function0() { // from class: R8.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankPPSMTPpsPrimaryCardView.osx7Pl0E(context, this);
            }
        });
        this.timerAnimator = LazyKt.lazy(new Function0() { // from class: R8.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankPPSMTPpsPrimaryCardView.bsO5Vo(this.njNibPNp);
            }
        });
        this.timer = LazyKt.lazy(new Function0() { // from class: R8.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankPPSMTPpsPrimaryCardView.dUI84(this.njNibPNp, context);
            }
        });
    }
}
