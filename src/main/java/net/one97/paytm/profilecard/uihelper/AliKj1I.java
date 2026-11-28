package net.one97.paytm.profilecard.uihelper;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PersistableBundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.B7egvu;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.landingpage.databinding.ProfileContainerLayoutBinding;
import net.one97.paytm.profilecard.activity.ProfileCardActivity;
import net.one97.paytm.profilecard.viewmodel.ProfileCardViewModel;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.utils.DeeplLinkHandler;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AliKj1I {
    public final String aXYSYCVY;
    public CustomAction dUI84;
    public final ProfileCardViewModel eLbhX59K;
    public final ProfileContainerLayoutBinding eszJ2B0a;
    public String ivfTYNl;
    public final GU39Hcg jAM6dcNA;
    public final Handler mTWLV;
    public final IGAHandlerListener oZ7qYn;
    public final Activity osx7Pl0E;
    public final XbU7b oyaOvpOs;
    public androidx.lifecycle.O5Z56VT6 q1ORKN;
    public net.one97.paytm.profilecard.entity.LNd998w qLLw0g;
    public final net.one97.paytm.profilecard.uihelper.MY3jR rJCQt16;
    public boolean rjljd6i;
    public final Bv3FS rtsRj;
    public final double uTIfLNK0;
    public final AfGFIA uYRSwDm;
    public boolean yxejkub;
    public String zDWsfFRp;
    public final Context zPJpxWz;
    public static final MY3jR n84TFkA9 = new MY3jR(null);
    public static final int bsO5Vo = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[net.one97.paytm.profilecard.entity.RFQ3AA8.values().length];
            try {
                iArr[net.one97.paytm.profilecard.entity.RFQ3AA8.LINK_BANK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[net.one97.paytm.profilecard.entity.RFQ3AA8.ACTIVATE_ACCOUNT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[net.one97.paytm.profilecard.entity.RFQ3AA8.SHOW_QR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[net.one97.paytm.profilecard.entity.RFQ3AA8.NO_INTERNET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[net.one97.paytm.profilecard.entity.RFQ3AA8.FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[net.one97.paytm.profilecard.entity.RFQ3AA8.DEFAULT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[net.one97.paytm.profilecard.entity.RFQ3AA8.SHIMMER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends androidx.core.view.MY3jR {
        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.ajI4U(n61oxo9k.LksRT6.MY3jR.rjljd6i);
            info.u4hrVG5i(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements B7.RFQ3AA8 {
        public final /* synthetic */ ViewGroup.MarginLayoutParams aXYSYCVY;

        public N1vNRFSd(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.aXYSYCVY = marginLayoutParams;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            if (AliKj1I.this.c1pvtY()) {
                AliKj1I.this.eszJ2B0a.linkedBankIv.setBackground(drawable);
            } else {
                AliKj1I.this.eszJ2B0a.linkedBankIv.setImageDrawable(drawable);
            }
            AliKj1I.this.eszJ2B0a.linkedBankIv.setVisibility(0);
            this.aXYSYCVY.setMarginStart(0);
            AliKj1I.this.eszJ2B0a.linkedBankTv.setLayoutParams(this.aXYSYCVY);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            if (AliKj1I.this.c1pvtY()) {
                AliKj1I.this.eszJ2B0a.linkedBankIv.setBackground(null);
            } else {
                AliKj1I.this.eszJ2B0a.linkedBankIv.setImageDrawable(null);
            }
            this.aXYSYCVY.setMarginStart(p497q7.LNd998w.osx7Pl0E(16));
            AliKj1I.this.eszJ2B0a.linkedBankTv.setLayoutParams(this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends androidx.core.view.MY3jR {
        public final /* synthetic */ CharSequence eszJ2B0a;

        public RFQ3AA8(CharSequence charSequence) {
            this.eszJ2B0a = charSequence;
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View host, n61oxo9k.LksRT6 info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.aXYSYCVY(new n61oxo9k.LksRT6.MY3jR(16, this.eszJ2B0a));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AliKj1I(ProfileContainerLayoutBinding profileCardBinding, String eventCategory, ProfileCardViewModel viewModel, String verticalName, String storefrontUiType, Activity activity, CustomAction customAction, IGAHandlerListener iGAHandlerListener) {
        Intrinsics.checkNotNullParameter(profileCardBinding, "profileCardBinding");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.eszJ2B0a = profileCardBinding;
        this.aXYSYCVY = eventCategory;
        this.eLbhX59K = viewModel;
        this.zDWsfFRp = verticalName;
        this.ivfTYNl = storefrontUiType;
        this.osx7Pl0E = activity;
        this.dUI84 = customAction;
        this.oZ7qYn = iGAHandlerListener;
        Context context = profileCardBinding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.zPJpxWz = context;
        this.uTIfLNK0 = 0.897d;
        this.uYRSwDm = new AfGFIA();
        this.yxejkub = true;
        this.mTWLV = new Handler(Looper.getMainLooper());
        net.one97.paytm.profilecard.uihelper.MY3jR mY3jR = new net.one97.paytm.profilecard.uihelper.MY3jR(profileCardBinding, context);
        this.rJCQt16 = mY3jR;
        GU39Hcg gU39Hcg = new GU39Hcg(profileCardBinding, context, viewModel, this.ivfTYNl);
        this.jAM6dcNA = gU39Hcg;
        this.rtsRj = new Bv3FS(context, profileCardBinding, activity, eventCategory, gU39Hcg, new Function2() { // from class: net.one97.paytm.profilecard.uihelper.JmXmcSi
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AliKj1I.supclA(this.njNibPNp, (Bitmap) obj, (String) obj2);
            }
        });
        this.oyaOvpOs = new XbU7b(profileCardBinding, context, mY3jR, activity, iGAHandlerListener, new Function1() { // from class: net.one97.paytm.profilecard.uihelper.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AliKj1I.rrOpSI(this.njNibPNp, (String) obj);
            }
        }, new Function1() { // from class: net.one97.paytm.profilecard.uihelper.XR9Xco
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AliKj1I.hOK23P5(this.njNibPNp, (String) obj);
            }
        }, new Function1() { // from class: net.one97.paytm.profilecard.uihelper.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AliKj1I.yiLiUsMh(this.njNibPNp, (Item) obj);
            }
        }, new Function0() { // from class: net.one97.paytm.profilecard.uihelper.LksRT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AliKj1I.gOqrBax(this.njNibPNp);
            }
        });
        profileCardBinding.copyUpiIv.setCompoundDrawables(new net.one97.paytm.profilecard.utils.AAnYcst().dUI84(context, p229he.XbU7b.copy, p497q7.LNd998w.osx7Pl0E(20), p497q7.LNd998w.osx7Pl0E(20), Integer.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(context, p229he.LNd998w.color_1576DB))), null, null, null);
        profileCardBinding.lnNameTv.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.profilecard.uihelper.RkdvoZ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AliKj1I.rJCQt16(this.njNibPNp, view);
            }
        });
        baBvqf();
        mY3jR.eLbhX59K();
        ImageView qrCodeImageView = profileCardBinding.qrCodeImageView;
        Intrinsics.checkNotNullExpressionValue(qrCodeImageView, "qrCodeImageView");
        n84TFkA9(qrCodeImageView);
        AppCompatTextView qrFailedTV = profileCardBinding.qrFailedTV;
        Intrinsics.checkNotNullExpressionValue(qrFailedTV, "qrFailedTV");
        n84TFkA9(qrFailedTV);
        androidx.lifecycle.RkdvoZ rkdvoZ = activity instanceof androidx.lifecycle.RkdvoZ ? (androidx.lifecycle.RkdvoZ) activity : null;
        if (rkdvoZ != null) {
            ceTXybVl(rkdvoZ);
        }
    }

    public static final void akPTh9t(AliKj1I aliKj1I, View view) {
        aliKj1I.oqgjooY();
    }

    public static final void d3penA(final AliKj1I aliKj1I, Pair pair) {
        if (aliKj1I.yxejkub) {
            aliKj1I.yxejkub = false;
            aliKj1I.mTWLV.postDelayed(new Runnable() { // from class: net.one97.paytm.profilecard.uihelper.O5Z56VT6
                @Override // java.lang.Runnable
                public final void run() {
                    AliKj1I.f4bPf(this.njNibPNp);
                }
            }, SFConstants.SF_INFO_BAR_SWITCHING_DELAY);
            Bv3FS bv3FS = aliKj1I.rtsRj;
            Bitmap bitmap = (Bitmap) pair.getFirst();
            String str = (String) pair.getSecond();
            net.one97.paytm.profilecard.entity.LNd998w lNd998w = aliKj1I.qLLw0g;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileData");
                lNd998w = null;
            }
            bv3FS.rjljd6i(bitmap, str, lNd998w, aliKj1I.zDWsfFRp, aliKj1I.ivfTYNl, aliKj1I.dUI84);
        }
    }

    public static final void eTQUrp(AliKj1I aliKj1I, View view) {
        aliKj1I.nyeBEo();
    }

    public static final void f4bPf(AliKj1I aliKj1I) {
        aliKj1I.yxejkub = true;
    }

    public static final void fk0tr(AliKj1I aliKj1I, View view) {
        aliKj1I.m7KrVcu();
    }

    public static final void gA0EO(AliKj1I aliKj1I, View view) {
        aliKj1I.aNB31q();
    }

    public static final Unit gOqrBax(AliKj1I aliKj1I) {
        TextView linkedBankCtaTv = aliKj1I.eszJ2B0a.linkedBankCtaTv;
        Intrinsics.checkNotNullExpressionValue(linkedBankCtaTv, "linkedBankCtaTv");
        aliKj1I.ydGaB1bU(linkedBankCtaTv);
        return Unit.INSTANCE;
    }

    public static final Unit hOK23P5(AliKj1I aliKj1I, String str) {
        aliKj1I.myMyVU(str);
        return Unit.INSTANCE;
    }

    public static final void jNLC3lHE(AliKj1I aliKj1I, View view) {
        aliKj1I.kOOHmYh();
    }

    public static final void pXVfQS(AliKj1I aliKj1I, androidx.lifecycle.O5Z56VT6 o5z56vt6) {
        if (aliKj1I.eszJ2B0a.accProfileShimmerContainer.getVisibility() == 0) {
            net.one97.paytm.profilecard.entity.LNd998w lNd998w = aliKj1I.qLLw0g;
            net.one97.paytm.profilecard.entity.LNd998w lNd998w2 = null;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileData");
                lNd998w = null;
            }
            if (lNd998w.oZ7qYn() == net.one97.paytm.profilecard.entity.RFQ3AA8.SHIMMER) {
                net.one97.paytm.profilecard.entity.LNd998w lNd998w3 = aliKj1I.qLLw0g;
                if (lNd998w3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileData");
                    lNd998w3 = null;
                }
                lNd998w3.c1pvtY(net.one97.paytm.profilecard.entity.RFQ3AA8.DEFAULT);
                net.one97.paytm.profilecard.entity.LNd998w lNd998w4 = aliKj1I.qLLw0g;
                if (lNd998w4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("profileData");
                } else {
                    lNd998w2 = lNd998w4;
                }
                aliKj1I.wtGiK9b(lNd998w2, o5z56vt6);
            }
        }
    }

    public static final void rJCQt16(AliKj1I aliKj1I, View view) {
        aliKj1I.fIz14cTt();
    }

    public static final Unit rrOpSI(AliKj1I aliKj1I, String str) {
        aliKj1I.sVizei(str);
        return Unit.INSTANCE;
    }

    public static final Unit supclA(AliKj1I aliKj1I, Bitmap bitmap, String str) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        aliKj1I.uYRSwDm.postValue(new Pair(bitmap, str));
        return Unit.INSTANCE;
    }

    public static final Unit yiLiUsMh(AliKj1I aliKj1I, Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        aliKj1I.sgXstV(item);
        return Unit.INSTANCE;
    }

    public static final void z3luKc(AliKj1I aliKj1I, View view) {
        Intrinsics.checkNotNull(view);
        aliKj1I.ydGaB1bU(view);
    }

    public static final void zlPyDfl(AliKj1I aliKj1I, Ref.IntRef intRef) {
        int measuredWidth = aliKj1I.eszJ2B0a.qrCodeImageViewBg.getMeasuredWidth();
        double d10 = measuredWidth;
        aliKj1I.eszJ2B0a.qrCodeImageViewBg.getLayoutParams().height = (int) (d10 / aliKj1I.uTIfLNK0);
        int i10 = measuredWidth - (intRef.element * 2);
        aliKj1I.eszJ2B0a.qrCodeImageView.getLayoutParams().height = i10;
        aliKj1I.eszJ2B0a.qrCodeImageView.getLayoutParams().width = i10;
        aliKj1I.eszJ2B0a.qrCodeShimmerBgView.getLayoutParams().height = (int) (d10 / aliKj1I.uTIfLNK0);
    }

    public final void aNB31q() {
        String strOZ7qYn;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w = null;
        }
        if (lNd998w.zDWsfFRp().length() == 0 && ((strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(this.zPJpxWz, "homeEditProfile")) == null || StringsKt.isBlank(strOZ7qYn))) {
            net.one97.paytm.profilecard.entity.LNd998w lNd998w3 = this.qLLw0g;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileData");
                lNd998w3 = null;
            }
            lNd998w3.oyaOvpOs("paytmmp://mini-app?aId=c16ff022b4bd1378ca02214ec26e41250ed5b542&data=eyJwYXJhbXMiOiIiLCJwYXRoIjoiL2g1LXNldHRpbmdzdnVlL3YyL2luZGV4Lmh0bWwjL2g1LXNldHRpbmdzL3Byb2ZpbGUtcGFnZSIsInNwYXJhbXMiOnsic2hvd1RpdGxlQmFyIjp0cnVlLCJkZWZhdWx0VGl0bGUiOiJQcm9maWxlIn19");
        }
        Context context = this.zPJpxWz;
        Item item = new Item();
        net.one97.paytm.profilecard.entity.LNd998w lNd998w4 = this.qLLw0g;
        if (lNd998w4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w4 = null;
        }
        item.setUrl(lNd998w4.zDWsfFRp());
        Unit unit = Unit.INSTANCE;
        sMxPLer(context, item);
        p740yc.LNd998w lNd998wELbhX59K = p740yc.RFQ3AA8.eLbhX59K();
        Context applicationContext = this.zPJpxWz.getApplicationContext();
        net.one97.paytm.profilecard.entity.LNd998w lNd998w5 = this.qLLw0g;
        if (lNd998w5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
        } else {
            lNd998w2 = lNd998w5;
        }
        lNd998wELbhX59K.jAM6dcNA(applicationContext, lNd998w2.zPJpxWz(), this.zDWsfFRp, "user_edit_profile", this.aXYSYCVY, this.ivfTYNl);
    }

    public final void ajI4U(net.one97.paytm.profilecard.entity.LNd998w lNd998w) {
        net.one97.storefront.modal.sfcommon.View viewYxejkub;
        MetaLayout metaLayout;
        if ((this.zPJpxWz instanceof ProfileCardActivity) || (viewYxejkub = lNd998w.yxejkub()) == null || (metaLayout = viewYxejkub.getmMetaLayout()) == null) {
            return;
        }
        if (metaLayout.getBgColor() == null && metaLayout.getMBgGradient() == null) {
            return;
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        net.one97.storefront.modal.sfcommon.View viewYxejkub2 = lNd998w.yxejkub();
        Context context = this.zPJpxWz;
        LinearLayout accProfileContainerLayout = this.eszJ2B0a.accProfileContainerLayout;
        Intrinsics.checkNotNullExpressionValue(accProfileContainerLayout, "accProfileContainerLayout");
        WidgetUtil.setBgAndRadiusV2$default(widgetUtil, viewYxejkub2, context, accProfileContainerLayout, null, 8, null);
        if (c1pvtY()) {
            this.eszJ2B0a.accProfileContainerLayout.setBackgroundTintList(null);
        }
        ViewGroup.LayoutParams layoutParams = this.eszJ2B0a.accProfileContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, p497q7.LNd998w.osx7Pl0E(10), marginLayoutParams.rightMargin, marginLayoutParams.getMarginEnd());
    }

    public final void baBvqf() {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = p497q7.LNd998w.osx7Pl0E(33);
        if (!this.eLbhX59K.getIsTabVisible() || (this.zPJpxWz instanceof ProfileCardActivity)) {
            this.eszJ2B0a.ivPaytmLogo.setVisibility(8);
        } else {
            this.eszJ2B0a.ivPaytmLogo.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.eszJ2B0a.qrCodeImageView.getLayoutParams();
            layoutParams.width = p497q7.LNd998w.osx7Pl0E(210);
            layoutParams.height = p497q7.LNd998w.osx7Pl0E(210);
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(20);
            }
            intRef.element = p497q7.LNd998w.osx7Pl0E(52);
        }
        this.eszJ2B0a.qrCodeImageViewBg.post(new Runnable() { // from class: net.one97.paytm.profilecard.uihelper.NUIvmoc
            @Override // java.lang.Runnable
            public final void run() {
                AliKj1I.zlPyDfl(this.njNibPNp, intRef);
            }
        });
    }

    public final void bsO5Vo() {
        ISFContainerDataProvider isfContainerDataProvider;
        ITooltipManager tooltipManager;
        CustomAction customAction = this.dUI84;
        if (customAction == null || (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) == null || (tooltipManager = isfContainerDataProvider.getTooltipManager()) == null) {
            return;
        }
        tooltipManager.resetWalkthroughFromVertical();
    }

    public final void bzHsCEa() {
        String string = this.zPJpxWz.getString(p229he.JQAVH.jr_lp_profile_UPI_Activate_subtxt);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        oFBLnx7(string, p229he.XbU7b.error_circle_light, p229he.XbU7b.error_circle_dark);
        this.eszJ2B0a.actionButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.profilecard.uihelper.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AliKj1I.jNLC3lHE(this.njNibPNp, view);
            }
        });
        String string2 = this.zPJpxWz.getString(p229he.JQAVH.home_Activate_account);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        htsFy(string2);
        XbU7b xbU7b = this.oyaOvpOs;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w = null;
        }
        xbU7b.n84TFkA9(lNd998w, this.dUI84, false);
    }

    public final boolean c1pvtY() {
        return p502qd.N1vNRFSd.eszJ2B0a.eszJ2B0a();
    }

    public final void ceTXybVl(androidx.lifecycle.RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.uYRSwDm.observe(owner, new RNKsLmd() { // from class: net.one97.paytm.profilecard.uihelper.VI3TfJlk
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                AliKj1I.d3penA(this.njNibPNp, (Pair) obj);
            }
        });
    }

    public final void cn2fu(net.one97.paytm.profilecard.entity.LNd998w lNd998w, androidx.lifecycle.O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a.qrCodeImageView.setVisibility(0);
        this.eszJ2B0a.qrCodeImageViewBg.setVisibility(0);
        net.one97.paytm.profilecard.entity.LNd998w lNd998w2 = null;
        this.eszJ2B0a.qrCodeImageView.setImageTintList(null);
        this.eszJ2B0a.qrCodeImageView.setImageBitmap(lNd998w.rjljd6i());
        this.eszJ2B0a.qrFailedTV.setVisibility(8);
        this.eszJ2B0a.errorViewGroup.setVisibility(8);
        this.eszJ2B0a.actionButton.setVisibility(8);
        this.eszJ2B0a.ivPaytmLogo.setAlpha(1.0f);
        this.eszJ2B0a.qrCodeImageView.setFocusable(true);
        ViewGroup.LayoutParams layoutParams = this.eszJ2B0a.linkedBankTv.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.zPJpxWz);
        net.one97.paytm.profilecard.entity.LNd998w lNd998w3 = this.qLLw0g;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w3 = null;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, lNd998w3.eszJ2B0a(), null, 2, null);
        if (c1pvtY()) {
            c1237MY3jRU4hrVG5i.oZ7qYn();
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i, null, new N1vNRFSd(marginLayoutParams), 1, null);
        XbU7b xbU7b = this.oyaOvpOs;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w4 = this.qLLw0g;
        if (lNd998w4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
        } else {
            lNd998w2 = lNd998w4;
        }
        xbU7b.n84TFkA9(lNd998w2, this.dUI84, true);
    }

    public final void dhljW(final androidx.lifecycle.O5Z56VT6 lifecycleScope) {
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        Handler handler = this.mTWLV;
        Runnable runnable = new Runnable() { // from class: net.one97.paytm.profilecard.uihelper.Gyx10a
            @Override // java.lang.Runnable
            public final void run() {
                AliKj1I.pXVfQS(this.njNibPNp, lifecycleScope);
            }
        };
        Long VERTICAL_TIMEOUT = p740yc.AAnYcst.eszJ2B0a;
        Intrinsics.checkNotNullExpressionValue(VERTICAL_TIMEOUT, "VERTICAL_TIMEOUT");
        handler.postDelayed(runnable, VERTICAL_TIMEOUT.longValue());
    }

    public final void e13FQ6() {
        this.eszJ2B0a.accProfileShimmerContainer.setVisibility(8);
        this.eszJ2B0a.accProfileShimmerContainer.mTWLV();
        this.eszJ2B0a.dynamicLayoutShareDownload.setVisibility(0);
    }

    public final boolean eImdmIyv() {
        return p497q7.Lx1jI.eGN7m5(this.zPJpxWz);
    }

    public final void egsKh(net.one97.paytm.profilecard.entity.LNd998w lNd998w) {
        ConstraintLayout constraintLayout = this.eszJ2B0a.accProfileContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        ImageView imageView = this.eszJ2B0a.ivLeftNavi;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        TextView textView = this.eszJ2B0a.icUserNameImg;
        if (textView != null) {
            textView.setVisibility(4);
        }
        ImageView imageView2 = this.eszJ2B0a.cameraIcon;
        if (imageView2 != null) {
            imageView2.setVisibility(4);
        }
        AppCompatTextView appCompatTextView = this.eszJ2B0a.lnNameTv;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        TextView textView2 = this.eszJ2B0a.upiIdTv;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        AppCompatTextView appCompatTextView2 = this.eszJ2B0a.copyUpiIv;
        if (appCompatTextView2 != null) {
            appCompatTextView2.setVisibility(8);
        }
        LinearLayout linearLayout = this.eszJ2B0a.dynamicLayoutShareDownload;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        ImageView imageView3 = this.eszJ2B0a.qrCodeImageView;
        if (imageView3 != null) {
            imageView3.setVisibility(4);
        }
        View view = this.eszJ2B0a.qrCodeImageViewBg;
        if (view != null) {
            view.setVisibility(4);
        }
        AppCompatTextView appCompatTextView3 = this.eszJ2B0a.qrFailedTV;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setVisibility(8);
        }
        this.eszJ2B0a.linkedBankView.setVisibility(8);
        qCP0O(lNd998w);
    }

    public final void fIz14cTt() {
        Context context = this.zPJpxWz;
        Item item = new Item();
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w = null;
        }
        item.setUrl(lNd998w.zDWsfFRp());
        Unit unit = Unit.INSTANCE;
        sMxPLer(context, item);
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        HashMap map = new HashMap();
        map.put("event_action", "user_name_tap");
        net.one97.paytm.profilecard.entity.LNd998w lNd998w3 = this.qLLw0g;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w3 = null;
        }
        map.put("event_label", String.valueOf(lNd998w3.qLLw0g()));
        net.one97.paytm.profilecard.entity.LNd998w lNd998w4 = this.qLLw0g;
        if (lNd998w4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
        } else {
            lNd998w2 = lNd998w4;
        }
        map.put("screenName", lNd998w2.zPJpxWz());
        map.put("vertical_name", this.zDWsfFRp);
        map.put("is_dark", Boolean.valueOf(CustomActionHelper.INSTANCE.isDarkModeEnabled(this.dUI84)));
        mY3jRAXYSYCVY.sendCustomEventWithMap("custom_event", map, this.zPJpxWz);
    }

    public final void gbFHS2(androidx.lifecycle.O5Z56VT6 o5z56vt6) {
        String strOsx7Pl0E;
        AppCompatTextView appCompatTextView = this.eszJ2B0a.lnNameTv;
        if (appCompatTextView != null) {
            net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileData");
                lNd998w = null;
            }
            appCompatTextView.setText(lNd998w.osx7Pl0E());
            net.one97.paytm.profilecard.entity.LNd998w lNd998w2 = this.qLLw0g;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileData");
                lNd998w2 = null;
            }
            appCompatTextView.setContentDescription(lNd998w2.osx7Pl0E());
        }
        net.one97.paytm.profilecard.entity.LNd998w lNd998w3 = this.qLLw0g;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w3 = null;
        }
        String strOsx7Pl0E2 = lNd998w3.osx7Pl0E();
        net.one97.paytm.profilecard.entity.LNd998w lNd998w4 = this.qLLw0g;
        if (lNd998w4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w4 = null;
        }
        if (Intrinsics.areEqual(strOsx7Pl0E2, lNd998w4.q1ORKN())) {
            strOsx7Pl0E = "";
        } else {
            net.one97.paytm.profilecard.entity.LNd998w lNd998w5 = this.qLLw0g;
            if (lNd998w5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileData");
                lNd998w5 = null;
            }
            strOsx7Pl0E = lNd998w5.osx7Pl0E();
        }
        this.jAM6dcNA.uYRSwDm(strOsx7Pl0E, false, null, o5z56vt6);
    }

    public final void htsFy(String str) {
        this.eszJ2B0a.actionButton.setClickable(true);
        this.eszJ2B0a.actionButton.setFocusable(true);
        this.eszJ2B0a.actionButton.setVisibility(0);
        this.eszJ2B0a.actionButton.setText(str);
        this.eszJ2B0a.actionButton.setContentDescription(str);
    }

    public final void jdF33N(net.one97.paytm.profilecard.entity.LNd998w lNd998w, androidx.lifecycle.O5Z56VT6 o5z56vt6) {
        if (lNd998w.oZ7qYn() != net.one97.paytm.profilecard.entity.RFQ3AA8.SHIMMER) {
            this.eszJ2B0a.ivLeftNavi.setVisibility(0);
            this.eszJ2B0a.cameraIcon.setVisibility(0);
            if (lNd998w.oZ7qYn() != net.one97.paytm.profilecard.entity.RFQ3AA8.LOGOUT) {
                gbFHS2(o5z56vt6);
            } else {
                this.jAM6dcNA.uYRSwDm(lNd998w.osx7Pl0E(), false, null, o5z56vt6);
            }
        }
        this.eszJ2B0a.ivLeftNavi.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.profilecard.uihelper.IMpOqqn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AliKj1I.gA0EO(this.njNibPNp, view);
            }
        });
        this.eszJ2B0a.lnNameTv.setVisibility(0);
        String strQLLw0g = lNd998w.qLLw0g();
        if (strQLLw0g == null || StringsKt.isBlank(strQLLw0g)) {
            this.eszJ2B0a.upiIdTv.setVisibility(8);
            this.eszJ2B0a.copyUpiIv.setVisibility(8);
        } else {
            this.eszJ2B0a.upiIdTv.setVisibility(0);
            this.eszJ2B0a.copyUpiIv.setVisibility(0);
            this.eszJ2B0a.upiIdTv.setText(lNd998w.qLLw0g());
            this.eszJ2B0a.upiIdView.setContentDescription(lNd998w.qLLw0g());
            View upiIdView = this.eszJ2B0a.upiIdView;
            Intrinsics.checkNotNullExpressionValue(upiIdView, "upiIdView");
            CharSequence text = this.zPJpxWz.getResources().getText(p229he.JQAVH.accessibility_copy_upi_id);
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            oyaOvpOs(upiIdView, text);
            this.eszJ2B0a.upiIdView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.profilecard.uihelper.PGzD6265
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AliKj1I.fk0tr(this.njNibPNp, view);
                }
            });
        }
        if (lNd998w.osx7Pl0E().length() > 0 && lNd998w.dUI84() == yc.AAnYcst.W7Cnq5.BANK_ACCOUNT_NAME.getValue()) {
            String str = lNd998w.osx7Pl0E() + " * ";
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            spannableStringBuilder.setSpan(new net.one97.paytm.profilecard.utils.AAnYcst().ivfTYNl(this.zPJpxWz), str.length() - 2, str.length() - 1, 18);
            this.eszJ2B0a.lnNameTv.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        }
        if (lNd998w.osx7Pl0E().length() > 0) {
            this.eszJ2B0a.lnNameTv.setContentDescription(lNd998w.osx7Pl0E());
        }
        if (this.zPJpxWz instanceof ProfileCardActivity) {
            this.eszJ2B0a.linkedBankTv.setCompoundDrawables(null, null, null, null);
        }
        this.eszJ2B0a.linkedBankCtaTv.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.profilecard.uihelper.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AliKj1I.z3luKc(this.njNibPNp, view);
            }
        });
        if (lNd998w.aXYSYCVY().length() <= 0 || lNd998w.ivfTYNl().length() <= 0) {
            XbU7b xbU7b = this.oyaOvpOs;
            net.one97.paytm.profilecard.entity.LNd998w lNd998w2 = this.qLLw0g;
            if (lNd998w2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileData");
                lNd998w2 = null;
            }
            xbU7b.mTWLV(false, null, lNd998w2, this.dUI84);
            return;
        }
        TextView textView = this.eszJ2B0a.linkedBankTv;
        Resources resources = this.zPJpxWz.getResources();
        int i10 = p229he.JQAVH.home_default_bank_text;
        textView.setText(resources.getString(i10, lNd998w.aXYSYCVY(), lNd998w.ivfTYNl()));
        this.eszJ2B0a.linkedBankTv.setVisibility(0);
        this.eszJ2B0a.linkedBankCtaTv.setVisibility(0);
        this.eszJ2B0a.linkedBankView.setVisibility(0);
        this.eszJ2B0a.linkedBankTv.setContentDescription(this.zPJpxWz.getResources().getString(i10, lNd998w.aXYSYCVY(), lNd998w.ivfTYNl()) + " - " + this.zPJpxWz.getResources().getString(p229he.JQAVH.check_switch__primary_bank_account));
    }

    public final void kOOHmYh() {
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        Context context = this.zPJpxWz;
        String str = this.aXYSYCVY;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w = null;
        }
        mY3jRAXYSYCVY.sendCustomGTMEvents(context, str, "activate_account_clicked", "", null, lNd998w.zPJpxWz(), this.zDWsfFRp);
        p740yc.RFQ3AA8.eLbhX59K().q1ORKN(this.zPJpxWz);
    }

    public final void m7KrVcu() {
        try {
            net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
            net.one97.paytm.profilecard.entity.LNd998w lNd998w2 = null;
            if (lNd998w == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileData");
                lNd998w = null;
            }
            ClipData clipDataNewPlainText = ClipData.newPlainText("Paytm UPI ID", lNd998w.qLLw0g());
            ClipDescription description = clipDataNewPlainText.getDescription();
            PersistableBundle persistableBundle = new PersistableBundle();
            if (Build.VERSION.SDK_INT >= 33) {
                persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
            } else {
                persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", true);
            }
            description.setExtras(persistableBundle);
            Object systemService = this.zPJpxWz.getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(clipDataNewPlainText);
            Context context = this.zPJpxWz;
            Toast.makeText(context, context.getString(p229he.JQAVH.upi_id_copied), 0).show();
            p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
            HashMap map = new HashMap();
            map.put("event_category", this.aXYSYCVY);
            map.put("event_action", "upi_copy");
            net.one97.paytm.profilecard.entity.LNd998w lNd998w3 = this.qLLw0g;
            if (lNd998w3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileData");
                lNd998w3 = null;
            }
            map.put("event_label", String.valueOf(lNd998w3.qLLw0g()));
            net.one97.paytm.profilecard.entity.LNd998w lNd998w4 = this.qLLw0g;
            if (lNd998w4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("profileData");
            } else {
                lNd998w2 = lNd998w4;
            }
            map.put("screenName", lNd998w2.zPJpxWz());
            map.put("vertical_name", this.zDWsfFRp);
            map.put("storefront_ui_type", this.ivfTYNl);
            map.put("is_dark", Boolean.valueOf(CustomActionHelper.INSTANCE.isDarkModeEnabled(this.dUI84)));
            Unit unit = Unit.INSTANCE;
            mY3jRAXYSYCVY.sendCustomEventWithMap("custom_event", map, this.zPJpxWz);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void mK94T() {
        String string = this.zPJpxWz.getString(p229he.JQAVH.home_link_bank_account_info);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        oFBLnx7(string, p229he.XbU7b.add_bank_light, p229he.XbU7b.add_bank_dark);
        this.eszJ2B0a.actionButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.profilecard.uihelper.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AliKj1I.eTQUrp(this.njNibPNp, view);
            }
        });
        String string2 = this.zPJpxWz.getString(p229he.JQAVH.jr_lp_profile_Link_Bank_Account);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        htsFy(string2);
        XbU7b xbU7b = this.oyaOvpOs;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w = null;
        }
        xbU7b.n84TFkA9(lNd998w, this.dUI84, false);
    }

    public final void myMyVU(String str) {
        Bv3FS bv3FS = this.rtsRj;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w = null;
        }
        androidx.lifecycle.O5Z56VT6 o5z56vt6 = this.q1ORKN;
        if (o5z56vt6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleScope");
            o5z56vt6 = null;
        }
        bv3FS.zPJpxWz(str, lNd998w, o5z56vt6, this.zDWsfFRp, this.ivfTYNl, this.dUI84);
    }

    public final void n84TFkA9(View view) {
        B7egvu.iQPti(view, new LNd998w());
    }

    public final void nyeBEo() {
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        Context context = this.zPJpxWz;
        String str = this.aXYSYCVY;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w = null;
        }
        mY3jRAXYSYCVY.sendCustomGTMEvents(context, str, "link_account_clicked", "", null, lNd998w.zPJpxWz(), this.zDWsfFRp);
        Context context2 = this.zPJpxWz;
        Item item = new Item();
        item.setUrl("paytmmp://upi_landing");
        Unit unit = Unit.INSTANCE;
        sMxPLer(context2, item);
    }

    public final void oFBLnx7(String str, int i10, int i11) {
        this.eszJ2B0a.upiIdTv.setVisibility(8);
        this.eszJ2B0a.copyUpiIv.setVisibility(8);
        this.eszJ2B0a.ivPaytmLogo.setAlpha(0.1f);
        this.eszJ2B0a.qrCodeImageView.setImageResource(c1pvtY() ? p229he.XbU7b.home_ic_qr_loading_dark : p229he.XbU7b.home_ic_qr_loading);
        this.eszJ2B0a.qrFailedTV.setCompoundDrawables(null, net.one97.paytm.profilecard.utils.AAnYcst.rjljd6i(new net.one97.paytm.profilecard.utils.AAnYcst(), this.zPJpxWz, c1pvtY() ? i11 : i10, p497q7.LNd998w.osx7Pl0E(48), p497q7.LNd998w.osx7Pl0E(48), null, 16, null), null, null);
        this.eszJ2B0a.qrCodeImageView.setVisibility(0);
        this.eszJ2B0a.qrCodeImageViewBg.setVisibility(0);
        this.eszJ2B0a.qrFailedTV.setText(str);
        this.eszJ2B0a.qrFailedTV.setVisibility(0);
        this.eszJ2B0a.qrCodeImageView.setFocusable(false);
        this.eszJ2B0a.errorViewGroup.setVisibility(0);
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w = null;
        }
        if (lNd998w.oZ7qYn() != net.one97.paytm.profilecard.entity.RFQ3AA8.LINK_BANK) {
            this.eszJ2B0a.linkedBankTv.setVisibility(8);
            this.eszJ2B0a.linkedBankIv.setVisibility(8);
            this.eszJ2B0a.linkedBankCtaTv.setVisibility(8);
            this.eszJ2B0a.linkedBankView.setVisibility(8);
            return;
        }
        XbU7b xbU7b = this.oyaOvpOs;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w2 = this.qLLw0g;
        if (lNd998w2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w2 = null;
        }
        xbU7b.mTWLV(false, null, lNd998w2, this.dUI84);
    }

    public final void oqgjooY() {
        String str;
        this.rjljd6i = false;
        if (eImdmIyv()) {
            this.eLbhX59K.n40GqHTQ(true);
            str = "other_reason";
        } else {
            str = p497q7.SFMiYa.WEEX_GPS_STATUS_CODE_NO_INTERNET;
        }
        String str2 = str;
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        Context context = this.zPJpxWz;
        String str3 = this.aXYSYCVY;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w = null;
        }
        mY3jRAXYSYCVY.sendCustomGTMEvents(context, str3, "try_again_clicked", str2, null, lNd998w.zPJpxWz(), this.zDWsfFRp);
    }

    public final void oyaOvpOs(View view, CharSequence charSequence) {
        B7egvu.iQPti(view, new RFQ3AA8(charSequence));
    }

    public final void qCP0O(net.one97.paytm.profilecard.entity.LNd998w lNd998w) {
        yRhi0ouT(lNd998w);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(ROakya.BACKGROUND_NEUTRAL_WEAK.resolveColor(this.zPJpxWz, p229he.LNd998w.white, null, false));
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        this.eszJ2B0a.accProfileShimmerContainer.setVisibility(0);
        this.eszJ2B0a.ivLeftNaviShimmer.setBackgroundTintList(colorStateListValueOf);
        this.eszJ2B0a.textShimmer1.setBackgroundTintList(colorStateListValueOf);
        this.eszJ2B0a.textShimmer5.setBackgroundTintList(colorStateListValueOf);
        this.eszJ2B0a.textShimmer3.setBackgroundTintList(colorStateListValueOf);
        this.eszJ2B0a.textShimmer4.setBackgroundTintList(colorStateListValueOf);
        this.eszJ2B0a.qrCodeShimmerBgView.setBackgroundResource(c1pvtY() ? p229he.XbU7b.home_qr_bg_shimmer_dark : p229he.XbU7b.home_qr_bg_shimmer);
        this.eszJ2B0a.accProfileShimmerContainer.yxejkub();
    }

    public final void sMxPLer(Context context, Item item) {
        bsO5Vo();
        SFArtifact.getInstance().getCommunicationListener().handleDeeplinkUrl(context, item);
    }

    public final void sVizei(String str) {
        Bv3FS bv3FS = this.rtsRj;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w = null;
        }
        androidx.lifecycle.O5Z56VT6 o5z56vt6 = this.q1ORKN;
        if (o5z56vt6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleScope");
            o5z56vt6 = null;
        }
        bv3FS.qLLw0g(str, lNd998w, o5z56vt6, this.zDWsfFRp, this.ivfTYNl, this.dUI84);
    }

    public final void sgXstV(Item item) {
        Activity activity = this.osx7Pl0E;
        if (activity != null) {
            DeeplLinkHandler.INSTANCE.handleDeepLink(activity, item);
        }
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        HashMap map = new HashMap();
        map.put("event_category", this.aXYSYCVY);
        map.put("event_action", "Deeplink_clicked");
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w = null;
        }
        map.put("screenName", lNd998w.zPJpxWz());
        String str = item.getmName();
        if (str == null) {
            str = "";
        }
        map.put("event_label", str);
        map.put("vertical_name", this.zDWsfFRp);
        map.put("storefront_ui_type", this.ivfTYNl);
        map.put("is_dark", Boolean.valueOf(CustomActionHelper.INSTANCE.isDarkModeEnabled(this.dUI84)));
        Unit unit = Unit.INSTANCE;
        mY3jRAXYSYCVY.sendCustomEventWithMap("custom_event", map, this.zPJpxWz);
    }

    public final void wZvYQ(String str, int i10, int i11) {
        oFBLnx7(str, i10, i11);
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = this.qLLw0g;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w2 = null;
        if (lNd998w == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
            lNd998w = null;
        }
        if (lNd998w.osx7Pl0E().length() == 0) {
            this.eszJ2B0a.lnNameTv.setText(p497q7.LNd998w.fk0tr(this.zPJpxWz));
        }
        this.eszJ2B0a.actionButton.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.profilecard.uihelper.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AliKj1I.akPTh9t(this.njNibPNp, view);
            }
        });
        String string = this.zPJpxWz.getString(p229he.JQAVH.jr_home_try_again);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        htsFy(string);
        XbU7b xbU7b = this.oyaOvpOs;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w3 = this.qLLw0g;
        if (lNd998w3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
        } else {
            lNd998w2 = lNd998w3;
        }
        xbU7b.n84TFkA9(lNd998w2, this.dUI84, false);
    }

    public final void wtGiK9b(net.one97.paytm.profilecard.entity.LNd998w profileData, androidx.lifecycle.O5Z56VT6 lifecycleScope) {
        Intrinsics.checkNotNullParameter(profileData, "profileData");
        Intrinsics.checkNotNullParameter(lifecycleScope, "lifecycleScope");
        this.q1ORKN = lifecycleScope;
        if (this.rjljd6i) {
            return;
        }
        ajI4U(profileData);
        this.qLLw0g = profileData;
        if (profileData.uTIfLNK0().length() > 0) {
            this.zDWsfFRp = profileData.uTIfLNK0();
        }
        if (profileData.oZ7qYn() != net.one97.paytm.profilecard.entity.RFQ3AA8.SHIMMER) {
            e13FQ6();
        }
        jdF33N(profileData, lifecycleScope);
        switch (AAnYcst.eszJ2B0a[profileData.oZ7qYn().ordinal()]) {
            case 1:
                mK94T();
                break;
            case 2:
                bzHsCEa();
                break;
            case 3:
                cn2fu(profileData, lifecycleScope);
                break;
            case 4:
                String string = this.zPJpxWz.getString(p229he.JQAVH.no_internet_qr_info);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                wZvYQ(string, p229he.XbU7b.no_wifi_light, p229he.XbU7b.no_wifi_dark);
                break;
            case 5:
                this.rjljd6i = true;
                String string2 = this.zPJpxWz.getString(p229he.JQAVH.faild_to_fetch_qr_info);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                wZvYQ(string2, p229he.XbU7b.error_triangle_light, p229he.XbU7b.error_triangle_dark);
                break;
            case 6:
                profileData.c1pvtY(eImdmIyv() ? net.one97.paytm.profilecard.entity.RFQ3AA8.FAILED : net.one97.paytm.profilecard.entity.RFQ3AA8.NO_INTERNET);
                wtGiK9b(profileData, lifecycleScope);
                break;
            case 7:
                egsKh(profileData);
                break;
        }
    }

    public final void yRhi0ouT(net.one97.paytm.profilecard.entity.LNd998w lNd998w) {
        MetaLayout metaLayout;
        net.one97.storefront.modal.sfcommon.View viewYxejkub = lNd998w.yxejkub();
        if (viewYxejkub == null || (metaLayout = viewYxejkub.getmMetaLayout()) == null) {
            return;
        }
        if (metaLayout.getBgColor() == null && metaLayout.getMBgGradient() == null) {
            return;
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        net.one97.storefront.modal.sfcommon.View viewYxejkub2 = lNd998w.yxejkub();
        Context context = this.zPJpxWz;
        ShimmerFrameLayout accProfileShimmerContainer = this.eszJ2B0a.accProfileShimmerContainer;
        Intrinsics.checkNotNullExpressionValue(accProfileShimmerContainer, "accProfileShimmerContainer");
        WidgetUtil.setBgAndRadiusV2$default(widgetUtil, viewYxejkub2, context, accProfileShimmerContainer, null, 8, null);
    }

    public final void ydGaB1bU(View view) {
        String strOZ7qYn;
        Context context = this.zPJpxWz;
        net.one97.paytm.profilecard.entity.LNd998w lNd998w = null;
        if (context instanceof ProfileCardActivity) {
            if (!((ProfileCardActivity) context).isFinishing()) {
                ((ProfileCardActivity) this.zPJpxWz).finish();
            }
            strOZ7qYn = "paytmmp://upi_landing";
        } else {
            strOZ7qYn = p740yc.RFQ3AA8.aXYSYCVY().oZ7qYn(view.getContext(), "mt_linked_bank_acc_popup");
            if (strOZ7qYn == null || StringsKt.isBlank(strOZ7qYn)) {
                strOZ7qYn = null;
            }
            if (strOZ7qYn == null) {
                strOZ7qYn = "paytmmp://upi?featuretype=select_default_bank&source=flyout";
            }
        }
        bsO5Vo();
        p740yc.RFQ3AA8.aXYSYCVY().checkDeepLinking(view.getContext(), strOZ7qYn);
        p740yc.MY3jR mY3jRAXYSYCVY = p740yc.RFQ3AA8.aXYSYCVY();
        HashMap map = new HashMap();
        map.put("event_category", this.aXYSYCVY);
        map.put("event_action", "linked_bank_clicked");
        map.put("event_label", strOZ7qYn);
        net.one97.paytm.profilecard.entity.LNd998w lNd998w2 = this.qLLw0g;
        if (lNd998w2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileData");
        } else {
            lNd998w = lNd998w2;
        }
        map.put("screenName", lNd998w.zPJpxWz());
        map.put("vertical_name", this.zDWsfFRp);
        map.put("storefront_ui_type", this.ivfTYNl);
        map.put("is_dark", Boolean.valueOf(CustomActionHelper.INSTANCE.isDarkModeEnabled(this.dUI84)));
        Unit unit = Unit.INSTANCE;
        mY3jRAXYSYCVY.sendCustomEventWithMap("custom_event", map, this.zPJpxWz);
    }

    public /* synthetic */ AliKj1I(ProfileContainerLayoutBinding profileContainerLayoutBinding, String str, ProfileCardViewModel profileCardViewModel, String str2, String str3, Activity activity, CustomAction customAction, IGAHandlerListener iGAHandlerListener, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(profileContainerLayoutBinding, str, profileCardViewModel, (i10 & 8) != 0 ? "/" : str2, (i10 & 16) != 0 ? "v1" : str3, activity, (i10 & 64) != 0 ? null : customAction, (i10 & 128) != 0 ? null : iGAHandlerListener);
    }
}
