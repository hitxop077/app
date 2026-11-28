package com.paytmbank.ppssdk.widget;

import M8.BgOcqi;
import M8.C0PPI;
import M8.D4KLUvX;
import M8.EfnyevO;
import M8.H2DWl;
import M8.KeEzd6Yp;
import M8.Kzoay5;
import M8.Mxizm49z;
import M8.Rdh1Vb;
import M8.S9Hj6Bxi;
import M8.SvaBAkIt;
import M8.VvCWING;
import M8.WNxFDvX;
import M8.Xz7dCg;
import M8.ZwLPSrZ;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RotateDrawable;
import android.media.MediaPlayer;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.lifecycle.RkdvoZ;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.paytm.utility.imagelib.VVpVRy;
import com.paytmbank.ppssdk.R0;
import com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils;
import com.paytmbank.ppssdk.model.BankMTPPSMandateInfoDataModel;
import com.paytmbank.ppssdk.model.BankMTPPSMandateItemList;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.util.BankPpsExtensions;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.ppssdk.widget.BankPPSMTPpsMandatePrimaryCardView;
import fc6oya3h.RFQ3AA8;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.CWlPQz9u;
import qxqs40.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/paytmbank/ppssdk/widget/BankPPSMTPpsMandatePrimaryCardView;", "Landroidx/cardview/widget/CardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "data", "", "setData", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)V", "Landroidx/lifecycle/RkdvoZ;", "owner", "setLifeCycleOwner", "(Landroidx/lifecycle/RkdvoZ;)V", "Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnEventSharedViewModelBankPPS;", "sharedViewModel", "setEventViewModel", "(Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnEventSharedViewModelBankPPS;)V", "Lcom/paytmbank/ppssdk/R0;", "analyticsViewModel", "setAnalyticsViewModel", "(Lcom/paytmbank/ppssdk/R0;)V", "LM8/D4KLUvX;", "bBHqyf", "Lkotlin/Lazy;", "getBinding", "()LM8/D4KLUvX;", "binding", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSMTPpsMandatePrimaryCardView extends CardView {
    public static final /* synthetic */ int xnFvJEz = 0;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy binding;
    public R0 ca3iT;
    public BankPPSPostTxnEventSharedViewModelBankPPS i2VlO;
    public BankPPSPostTransactionUIDataModel zigsCJW;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSMTPpsMandatePrimaryCardView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void mTWLV(Drawable drawable, TextView textView, String str) {
        if (drawable != null) {
            int lineCount = textView.getLineCount();
            if (lineCount == 0) {
                lineCount = 1;
            }
            int height = (textView.getHeight() / lineCount) - 3;
            SpannableString spannableString = new SpannableString(BankMTPpsUtils.INSTANCE.getCompatableHtmlText(str + "&nbsp; "));
            int lastIndex = StringsKt.getLastIndex(spannableString);
            drawable.setBounds(0, 0, height, height);
            spannableString.setSpan(new ImageSpan(drawable, 0), lastIndex, lastIndex + 1, 17);
            textView.setText(spannableString, TextView.BufferType.SPANNABLE);
        }
    }

    public static void oZ7qYn(final Drawable drawable, final TextView textView, final String text) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(text, "text");
        textView.post(new Runnable() { // from class: R8.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                BankPPSMTPpsMandatePrimaryCardView.mTWLV(drawable, textView, text);
            }
        });
    }

    public static final D4KLUvX osx7Pl0E(Context context, BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView) {
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewInflate = ((LayoutInflater) systemService).inflate(SvaBAkIt.bank_pps_mandate_primary_card_view, (ViewGroup) bankPPSMTPpsMandatePrimaryCardView, false);
        bankPPSMTPpsMandatePrimaryCardView.addView(viewInflate);
        int i10 = KeEzd6Yp.bottomLines;
        View viewEszJ2B0a = AAnYcst.eszJ2B0a(viewInflate, i10);
        if (viewEszJ2B0a != null) {
            LinearLayout linearLayout = (LinearLayout) viewEszJ2B0a;
            int i11 = KeEzd6Yp.rel_light_blue;
            if (AAnYcst.eszJ2B0a(viewEszJ2B0a, i11) == null) {
                throw new NullPointerException("Missing required view with ID: ".concat(viewEszJ2B0a.getResources().getResourceName(i11)));
            }
            VvCWING vvCWING = new VvCWING(linearLayout, linearLayout);
            i10 = KeEzd6Yp.clMandateInfoContainer;
            LinearLayout linearLayout2 = (LinearLayout) AAnYcst.eszJ2B0a(viewInflate, i10);
            if (linearLayout2 != null) {
                i10 = KeEzd6Yp.ctaBarrier;
                if (((Barrier) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                    i10 = KeEzd6Yp.endGl;
                    if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                        i10 = KeEzd6Yp.imgPoweredBylogo;
                        ImageView imageView = (ImageView) AAnYcst.eszJ2B0a(viewInflate, i10);
                        if (imageView != null) {
                            i10 = KeEzd6Yp.primaryCenterCtaBtn;
                            TextView textView = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                            if (textView != null) {
                                i10 = KeEzd6Yp.primaryLeftCtaBtn;
                                TextView textView2 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                if (textView2 != null) {
                                    i10 = KeEzd6Yp.primaryRightCtaBtn;
                                    TextView textView3 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                    if (textView3 != null) {
                                        i10 = KeEzd6Yp.startGl;
                                        if (((Guideline) AAnYcst.eszJ2B0a(viewInflate, i10)) != null) {
                                            i10 = KeEzd6Yp.tvMandateStatusTitle;
                                            TextView textView4 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                            if (textView4 != null) {
                                                i10 = KeEzd6Yp.tvMandateSubtitle;
                                                TextView textView5 = (TextView) AAnYcst.eszJ2B0a(viewInflate, i10);
                                                if (textView5 != null) {
                                                    return new D4KLUvX((ConstraintLayout) viewInflate, vvCWING, linearLayout2, imageView, textView, textView2, textView3, textView4, textView5);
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

    public static final void q1ORKN(BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView, TextView textView, boolean z10) {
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

    public static final void qLLw0g(BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView, View view) {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSMTPpsMandatePrimaryCardView.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS == null || !bankPPSPostTxnEventSharedViewModelBankPPS.isValidateCTAClickTwoSecond()) {
            return;
        }
        if (bankPPSMTPpsMandatePrimaryCardView.ca3iT != null) {
            Context context = bankPPSMTPpsMandatePrimaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            R0.hdY4U1I(context, bankPPSMTPpsMandatePrimaryCardView.zigsCJW);
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = bankPPSMTPpsMandatePrimaryCardView.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS2 != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS2.showBottomSheet(true);
        }
    }

    public static final void rJCQt16(MediaPlayer mediaPlayer) {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.reset();
            mediaPlayer.release();
        }
    }

    public static final void rjljd6i(MediaPlayer mp2) {
        Intrinsics.checkNotNullParameter(mp2, "mp");
        mp2.start();
    }

    public static final void uTIfLNK0(BankPPSMTPpsMandatePrimaryCardView bankPPSMTPpsMandatePrimaryCardView, BankPPSCTA bankPPSCTA, int i10, View view) {
        if (bankPPSMTPpsMandatePrimaryCardView.ca3iT != null) {
            Context context = bankPPSMTPpsMandatePrimaryCardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            R0.mdZSo(bankPPSCTA, context, bankPPSMTPpsMandatePrimaryCardView.zigsCJW, i10);
        }
        if (StringsKt.equals(bankPPSCTA.getLabel(), "SHARE", true)) {
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = bankPPSMTPpsMandatePrimaryCardView.i2VlO;
            if (bankPPSPostTxnEventSharedViewModelBankPPS != null) {
                bankPPSPostTxnEventSharedViewModelBankPPS.sharedCtaClicked(bankPPSCTA);
                return;
            }
            return;
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = bankPPSMTPpsMandatePrimaryCardView.i2VlO;
        if (bankPPSPostTxnEventSharedViewModelBankPPS2 != null) {
            bankPPSPostTxnEventSharedViewModelBankPPS2.ctaClicked(bankPPSCTA);
        }
    }

    public final void dUI84() {
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS;
        synchronized (this) {
            try {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.zigsCJW;
                if ((bankPPSPostTransactionUIDataModel != null ? bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() : null) == BankPPSTxnStatus.SUCCESS && (bankPPSPostTxnEventSharedViewModelBankPPS = this.i2VlO) != null && !bankPPSPostTxnEventSharedViewModelBankPPS.getHasSuccessActionPlayed()) {
                    BankPPSFileDownloadUtils bankPPSFileDownloadUtils = BankPPSFileDownloadUtils.INSTANCE;
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    if (bankPPSFileDownloadUtils.areAnimationSoundFileExist(context)) {
                        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = this.i2VlO;
                        if (bankPPSPostTxnEventSharedViewModelBankPPS2 != null) {
                            bankPPSPostTxnEventSharedViewModelBankPPS2.updateSuccessActionPlayed(true);
                        }
                        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS3 = this.i2VlO;
                        if (bankPPSPostTxnEventSharedViewModelBankPPS3 != null) {
                            bankPPSPostTxnEventSharedViewModelBankPPS3.updateSuccessAnimationStatus(false);
                        }
                        Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new C0PPI(this, null), 3, null);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final D4KLUvX getBinding() {
        return (D4KLUvX) this.binding.getValue();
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
        R0 r10 = this.ca3iT;
        if (r10 != null) {
            R0.wsnPLH(r10, getContext(), BankMTPpsConstants.BANK_PPS_HAWK_PPS_FLOW_MANDATE_PRIMARY_CARD, "fun-- setData() #### Data = " + data, data);
        }
        BankPpsExtensions.INSTANCE.show(this);
        yxejkub();
    }

    public final void setEventViewModel(BankPPSPostTxnEventSharedViewModelBankPPS sharedViewModel) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        this.i2VlO = sharedViewModel;
        Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new Mxizm49z(this, null), 3, null);
        Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new Rdh1Vb(this, null), 3, null);
    }

    public final void setLifeCycleOwner(RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    public final void uYRSwDm(String str) {
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            mediaPlayer.setDataSource(str);
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: R8.RFQ3AA8
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    BankPPSMTPpsMandatePrimaryCardView.rjljd6i(mediaPlayer2);
                }
            });
            mediaPlayer.prepareAsync();
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: R8.LNd998w
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    BankPPSMTPpsMandatePrimaryCardView.rJCQt16(mediaPlayer2);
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

    /* JADX WARN: Code duplicated, block: B:103:0x025a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0182  */
    /* JADX WARN: Code duplicated, block: B:73:0x0191  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void yxejkub() {
        Drawable drawableOsx7Pl0E;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel;
        ArrayList<BankPPSCTA> bankPPSCTAList;
        Object obj;
        ArrayList<BankMTPPSMandateItemList> itemList;
        Drawable drawable;
        String str;
        String defaultLogo;
        String defaultLogo2;
        String header;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.zigsCJW;
        if (bankPPSPostTransactionUIDataModel2 != null) {
            setCardBackgroundColor(Color.parseColor(bankPPSPostTransactionUIDataModel2.getPcColorCode()));
            BankMTPPSMandateInfoDataModel mandateInfo = bankPPSPostTransactionUIDataModel2.getMandateInfo();
            if (mandateInfo != null && (header = mandateInfo.getHeader()) != null) {
                TextView tvMandateStatusTitle = getBinding().pz7TsV;
                Intrinsics.checkNotNullExpressionValue(tvMandateStatusTitle, "tvMandateStatusTitle");
                WNxFDvX.aXYSYCVY(tvMandateStatusTitle, header);
            }
            TextView textView = getBinding().dNE3s;
            BankMTPPSMandateInfoDataModel mandateInfo2 = bankPPSPostTransactionUIDataModel2.getMandateInfo();
            Drawable drawable2 = null;
            textView.setText(mandateInfo2 != null ? mandateInfo2.getSubHeader() : null);
            BankMTPPSMandateInfoDataModel mandateInfo3 = bankPPSPostTransactionUIDataModel2.getMandateInfo();
            String headerLogo = mandateInfo3 != null ? mandateInfo3.getHeaderLogo() : null;
            if (headerLogo != null && !StringsKt.isBlank(headerLogo)) {
                VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                VVpVRy.MY3jR.C1237MY3jR c1237MY3jRIvfTYNl = mY3jR.eszJ2B0a(context).ivfTYNl(B7.AAnYcst.ALL);
                BankMTPPSMandateInfoDataModel mandateInfo4 = bankPPSPostTransactionUIDataModel2.getMandateInfo();
                VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jRIvfTYNl, mandateInfo4 != null ? mandateInfo4.getHeaderLogo() : null, null, 2, null).gbFHS2(null, new Kzoay5(bankPPSPostTransactionUIDataModel2, this));
            }
            BankMTPPSMandateInfoDataModel mandateInfo5 = bankPPSPostTransactionUIDataModel2.getMandateInfo();
            if (mandateInfo5 != null && (itemList = mandateInfo5.getItemList()) != null) {
                if (!itemList.isEmpty()) {
                    BankPpsExtensions bankPpsExtensions = BankPpsExtensions.INSTANCE;
                    LinearLayout clMandateInfoContainer = getBinding().gmzPK;
                    Intrinsics.checkNotNullExpressionValue(clMandateInfoContainer, "clMandateInfoContainer");
                    bankPpsExtensions.show(clMandateInfoContainer);
                    getBinding().gmzPK.removeAllViews();
                    int size = itemList.size();
                    int i10 = 0;
                    int i11 = 0;
                    while (i10 < size) {
                        BankMTPPSMandateItemList bankMTPPSMandateItemList = itemList.get(i10);
                        i10++;
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        BankMTPPSMandateItemList bankMTPPSMandateItemList2 = bankMTPPSMandateItemList;
                        LinearLayout clMandateInfoContainer2 = getBinding().gmzPK;
                        Intrinsics.checkNotNullExpressionValue(clMandateInfoContainer2, "clMandateInfoContainer");
                        View viewEszJ2B0a = WNxFDvX.eszJ2B0a(clMandateInfoContainer2, SvaBAkIt.bank_pps_mandate_item_view);
                        int i13 = KeEzd6Yp.tvSubText;
                        TextView tvSubText = (TextView) AAnYcst.eszJ2B0a(viewEszJ2B0a, i13);
                        if (tvSubText != null) {
                            i13 = KeEzd6Yp.tvTitle;
                            TextView tvTitle = (TextView) AAnYcst.eszJ2B0a(viewEszJ2B0a, i13);
                            if (tvTitle != null) {
                                i13 = KeEzd6Yp.tvValue;
                                TextView tvValue = (TextView) AAnYcst.eszJ2B0a(viewEszJ2B0a, i13);
                                if (tvValue != null) {
                                    Intrinsics.checkNotNullExpressionValue(new BgOcqi((LinearLayout) viewEszJ2B0a, tvSubText, tvTitle, tvValue), "bind(...)");
                                    String title = bankMTPPSMandateItemList2.getTitle();
                                    if (title != null) {
                                        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
                                        WNxFDvX.aXYSYCVY(tvTitle, title);
                                    }
                                    String value = bankMTPPSMandateItemList2.getValue();
                                    if (value != null) {
                                        Intrinsics.checkNotNullExpressionValue(tvValue, "tvValue");
                                        WNxFDvX.aXYSYCVY(tvValue, value);
                                        String logo = bankMTPPSMandateItemList2.getLogo();
                                        String str2 = "";
                                        if (logo == null || StringsKt.isBlank(logo) ? !((defaultLogo = bankMTPPSMandateItemList2.getDefaultLogo()) == null || StringsKt.isBlank(defaultLogo) || (defaultLogo2 = bankMTPPSMandateItemList2.getDefaultLogo()) == null) : (defaultLogo2 = bankMTPPSMandateItemList2.getLogo()) != null) {
                                            str2 = defaultLogo2;
                                        }
                                        if (StringsKt.isBlank(str2)) {
                                            drawable = null;
                                        } else {
                                            VVpVRy.MY3jR mY3jR2 = VVpVRy.dhljW;
                                            Context context2 = getContext();
                                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                            VVpVRy.MY3jR.C1237MY3jR c1237MY3jRIvfTYNl2 = mY3jR2.eszJ2B0a(context2).ivfTYNl(B7.AAnYcst.ALL);
                                            drawable = null;
                                            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jRIvfTYNl2, str2, null, 2, null).gbFHS2(null, new Xz7dCg(this, tvValue, value));
                                        }
                                    } else {
                                        drawable = null;
                                    }
                                    String subTitle = bankMTPPSMandateItemList2.getSubTitle();
                                    if (subTitle != null) {
                                        boolean zIsBlank = StringsKt.isBlank(subTitle);
                                        str = subTitle;
                                        if (zIsBlank) {
                                            str = drawable;
                                        }
                                    } else {
                                        str = drawable;
                                    }
                                    if (str != 0) {
                                        BankPpsExtensions bankPpsExtensions2 = BankPpsExtensions.INSTANCE;
                                        Intrinsics.checkNotNullExpressionValue(tvSubText, "tvSubText");
                                        bankPpsExtensions2.show(tvSubText);
                                        Intrinsics.checkNotNullExpressionValue(tvSubText, "tvSubText");
                                        WNxFDvX.aXYSYCVY(tvSubText, str);
                                    }
                                    getBinding().gmzPK.addView(viewEszJ2B0a);
                                    i11 = i12;
                                    drawable2 = drawable;
                                    itemList = itemList;
                                }
                            }
                        }
                        throw new NullPointerException("Missing required view with ID: ".concat(viewEszJ2B0a.getResources().getResourceName(i13)));
                    }
                }
                BankPpsExtensions bankPpsExtensions3 = BankPpsExtensions.INSTANCE;
                LinearLayout clMandateInfoContainer3 = getBinding().gmzPK;
                Intrinsics.checkNotNullExpressionValue(clMandateInfoContainer3, "clMandateInfoContainer");
                bankPpsExtensions3.gone(clMandateInfoContainer3);
            }
            Drawable drawable3 = drawable2;
            dUI84();
            getBinding().dNE3s.setOnClickListener(new View.OnClickListener() { // from class: R8.XbU7b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BankPPSMTPpsMandatePrimaryCardView.qLLw0g(this.njNibPNp, view);
                }
            });
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel3 = this.zigsCJW;
            if (bankPPSPostTransactionUIDataModel3 == null || (bankPPSCTAList = bankPPSPostTransactionUIDataModel3.getBankPPSCTAList()) == null) {
                D4KLUvX binding = getBinding();
                BankPpsExtensions bankPpsExtensions4 = BankPpsExtensions.INSTANCE;
                TextView primaryLeftCtaBtn = binding.fdmP9GD;
                Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn, "primaryLeftCtaBtn");
                bankPpsExtensions4.gone(primaryLeftCtaBtn);
                TextView primaryCenterCtaBtn = binding.xINpNt2d;
                Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn, "primaryCenterCtaBtn");
                bankPpsExtensions4.gone(primaryCenterCtaBtn);
                TextView primaryRightCtaBtn = binding.vskcqLTQ;
                Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn, "primaryRightCtaBtn");
                bankPpsExtensions4.gone(primaryRightCtaBtn);
            } else {
                if (bankPPSCTAList.isEmpty()) {
                    D4KLUvX binding2 = getBinding();
                    BankPpsExtensions bankPpsExtensions5 = BankPpsExtensions.INSTANCE;
                    TextView primaryLeftCtaBtn2 = binding2.fdmP9GD;
                    Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn2, "primaryLeftCtaBtn");
                    bankPpsExtensions5.gone(primaryLeftCtaBtn2);
                    TextView primaryCenterCtaBtn2 = binding2.xINpNt2d;
                    Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn2, "primaryCenterCtaBtn");
                    bankPpsExtensions5.gone(primaryCenterCtaBtn2);
                    TextView primaryRightCtaBtn2 = binding2.vskcqLTQ;
                    Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn2, "primaryRightCtaBtn");
                    bankPpsExtensions5.gone(primaryRightCtaBtn2);
                    obj = binding2;
                } else {
                    int size2 = bankPPSCTAList.size();
                    int i14 = 0;
                    int i15 = 0;
                    while (i14 < size2) {
                        BankPPSCTA bankPPSCTA = bankPPSCTAList.get(i14);
                        i14++;
                        int i16 = i15 + 1;
                        if (i15 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        BankPPSCTA bankPPSCTA2 = bankPPSCTA;
                        if (i15 == 0) {
                            TextView primaryLeftCtaBtn3 = getBinding().fdmP9GD;
                            Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn3, "primaryLeftCtaBtn");
                            zPJpxWz(primaryLeftCtaBtn3, bankPPSCTA2, i15);
                        } else if (i15 == 1) {
                            TextView primaryCenterCtaBtn3 = getBinding().xINpNt2d;
                            Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn3, "primaryCenterCtaBtn");
                            zPJpxWz(primaryCenterCtaBtn3, bankPPSCTA2, i15);
                        } else if (i15 == 2) {
                            TextView primaryRightCtaBtn3 = getBinding().vskcqLTQ;
                            Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn3, "primaryRightCtaBtn");
                            zPJpxWz(primaryRightCtaBtn3, bankPPSCTA2, i15);
                        }
                        i15 = i16;
                    }
                    obj = Unit.INSTANCE;
                }
                if (obj == null) {
                    D4KLUvX binding3 = getBinding();
                    BankPpsExtensions bankPpsExtensions6 = BankPpsExtensions.INSTANCE;
                    TextView primaryLeftCtaBtn4 = binding3.fdmP9GD;
                    Intrinsics.checkNotNullExpressionValue(primaryLeftCtaBtn4, "primaryLeftCtaBtn");
                    bankPpsExtensions6.gone(primaryLeftCtaBtn4);
                    TextView primaryCenterCtaBtn4 = binding3.xINpNt2d;
                    Intrinsics.checkNotNullExpressionValue(primaryCenterCtaBtn4, "primaryCenterCtaBtn");
                    bankPpsExtensions6.gone(primaryCenterCtaBtn4);
                    TextView primaryRightCtaBtn4 = binding3.vskcqLTQ;
                    Intrinsics.checkNotNullExpressionValue(primaryRightCtaBtn4, "primaryRightCtaBtn");
                    bankPpsExtensions6.gone(primaryRightCtaBtn4);
                }
            }
            int i17 = ZwLPSrZ.eszJ2B0a[bankPPSPostTransactionUIDataModel2.getBankPPSTxnStatus().ordinal()];
            if (i17 == 1) {
                BankPpsExtensions bankPpsExtensions7 = BankPpsExtensions.INSTANCE;
                LinearLayout relBottom = getBinding().vo5p9AUA.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(relBottom, "relBottom");
                bankPpsExtensions7.show(relBottom);
            } else {
                if (i17 != 2 && i17 != 3 && i17 != 4 && i17 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                BankPpsExtensions bankPpsExtensions8 = BankPpsExtensions.INSTANCE;
                LinearLayout relBottom2 = getBinding().vo5p9AUA.vo5p9AUA;
                Intrinsics.checkNotNullExpressionValue(relBottom2, "relBottom");
                bankPpsExtensions8.gone(relBottom2);
            }
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS = this.i2VlO;
            if ((bankPPSPostTxnEventSharedViewModelBankPPS != null ? bankPPSPostTxnEventSharedViewModelBankPPS.getPcLogoDrawable() : drawable3) != null) {
                BankPpsExtensions bankPpsExtensions9 = BankPpsExtensions.INSTANCE;
                ImageView imgPoweredBylogo = getBinding().zYD7SXW6;
                Intrinsics.checkNotNullExpressionValue(imgPoweredBylogo, "imgPoweredBylogo");
                bankPpsExtensions9.show(imgPoweredBylogo);
                ImageView imageView = getBinding().zYD7SXW6;
                BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPS2 = this.i2VlO;
                imageView.setImageDrawable(bankPPSPostTxnEventSharedViewModelBankPPS2 != null ? bankPPSPostTxnEventSharedViewModelBankPPS2.getPcLogoDrawable() : drawable3);
            } else {
                Context context3 = getBinding().zYD7SXW6.getContext();
                if (context3 != null && (drawableOsx7Pl0E = RFQ3AA8.osx7Pl0E(context3, S9Hj6Bxi.bank_pps_ic_bank_pps_powered_by_paytm_payments_bank_colored)) != null && (bankPPSPostTransactionUIDataModel = this.zigsCJW) != null) {
                    BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
                    ImageView imgPoweredBylogo2 = getBinding().zYD7SXW6;
                    Intrinsics.checkNotNullExpressionValue(imgPoweredBylogo2, "imgPoweredBylogo");
                    bankMTPpsUtils.showPrimaryCardLogo(context3, bankPPSPostTransactionUIDataModel, imgPoweredBylogo2, drawableOsx7Pl0E, new H2DWl(this));
                }
            }
            R0 r10 = this.ca3iT;
            if (r10 != null) {
                R0.wsnPLH(r10, getContext(), BankMTPpsConstants.BANK_PPS_HAWK_PPS_FLOW_MANDATE_PRIMARY_CARD, "fun-- setViews() #### Data = " + bankPPSPostTransactionUIDataModel2, bankPPSPostTransactionUIDataModel2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    public final void zPJpxWz(TextView textView, final BankPPSCTA bankPPSCTA, final int i10) {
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
            textView.setOnClickListener(new View.OnClickListener() { // from class: R8.GU39Hcg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BankPPSMTPpsMandatePrimaryCardView.uTIfLNK0(this.njNibPNp, bankPPSCTA, i10, view);
                }
            });
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankPPSMTPpsMandatePrimaryCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BankPPSMTPpsMandatePrimaryCardView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankPPSMTPpsMandatePrimaryCardView(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = LazyKt.lazy(new Function0() { // from class: R8.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankPPSMTPpsMandatePrimaryCardView.osx7Pl0E(context, this);
            }
        });
    }
}
