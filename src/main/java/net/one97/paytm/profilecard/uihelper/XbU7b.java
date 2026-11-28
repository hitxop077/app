package net.one97.paytm.profilecard.uihelper;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.landingpage.databinding.ProfileContainerLayoutBinding;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XbU7b {
    public final Context aXYSYCVY;
    public final Function1 dUI84;
    public final net.one97.paytm.profilecard.uihelper.MY3jR eLbhX59K;
    public final ProfileContainerLayoutBinding eszJ2B0a;
    public final IGAHandlerListener ivfTYNl;
    public boolean mTWLV;
    public final Function1 oZ7qYn;
    public final Function1 osx7Pl0E;
    public View q1ORKN;
    public View qLLw0g;
    public int rJCQt16;
    public final Function0 rjljd6i;
    public View uTIfLNK0;
    public View uYRSwDm;
    public View yxejkub;
    public final Activity zDWsfFRp;
    public View zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements B7.RFQ3AA8 {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ TextView eLbhX59K;

        public AAnYcst(int i10, TextView textView) {
            this.aXYSYCVY = i10;
            this.eLbhX59K = textView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            TextView textView = this.eLbhX59K;
            if (textView != null) {
                net.one97.paytm.profilecard.utils.AAnYcst aAnYcst = new net.one97.paytm.profilecard.utils.AAnYcst();
                Context context = XbU7b.this.aXYSYCVY;
                int i10 = this.aXYSYCVY;
                textView.setCompoundDrawables(net.one97.paytm.profilecard.utils.AAnYcst.zPJpxWz(aAnYcst, context, drawable, i10, i10, null, 16, null), null, null, null);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            net.one97.paytm.profilecard.utils.AAnYcst aAnYcst = new net.one97.paytm.profilecard.utils.AAnYcst();
            Context context = XbU7b.this.aXYSYCVY;
            int i10 = p229he.XbU7b.picasso_default_placeholder;
            int i11 = this.aXYSYCVY;
            Drawable drawableRjljd6i = net.one97.paytm.profilecard.utils.AAnYcst.rjljd6i(aAnYcst, context, i10, i11, i11, null, 16, null);
            if (p502qd.N1vNRFSd.eszJ2B0a.eszJ2B0a() && drawableRjljd6i != null) {
                drawableRjljd6i.setTint(ROakya.BACKGROUND_OFFSET_1_WEAK.resolveColor(XbU7b.this.aXYSYCVY, p229he.LNd998w.color_181616, null, false));
            }
            TextView textView = this.eLbhX59K;
            if (textView != null) {
                textView.setCompoundDrawables(drawableRjljd6i, null, null, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements B7.RFQ3AA8 {
        public final /* synthetic */ ImageView aXYSYCVY;
        public final /* synthetic */ Drawable eszJ2B0a;

        public MY3jR(Drawable drawable, ImageView imageView) {
            this.eszJ2B0a = drawable;
            this.aXYSYCVY = imageView;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, B7.LNd998w lNd998w) {
            this.aXYSYCVY.setImageDrawable(drawable);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            Drawable drawable = this.eszJ2B0a;
            if (drawable != null) {
                this.aXYSYCVY.setImageDrawable(drawable);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Animator.AnimatorListener {
        public RFQ3AA8() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            XbU7b.this.mTWLV = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            XbU7b.this.rJCQt16--;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }
    }

    public XbU7b(ProfileContainerLayoutBinding binding, Context context, net.one97.paytm.profilecard.uihelper.MY3jR colorHelper, Activity activity, IGAHandlerListener iGAHandlerListener, Function1 onShareClick, Function1 onDownloadClick, Function1 onDeeplinkClick, Function0 onLinkBankClick) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(colorHelper, "colorHelper");
        Intrinsics.checkNotNullParameter(onShareClick, "onShareClick");
        Intrinsics.checkNotNullParameter(onDownloadClick, "onDownloadClick");
        Intrinsics.checkNotNullParameter(onDeeplinkClick, "onDeeplinkClick");
        Intrinsics.checkNotNullParameter(onLinkBankClick, "onLinkBankClick");
        this.eszJ2B0a = binding;
        this.aXYSYCVY = context;
        this.eLbhX59K = colorHelper;
        this.zDWsfFRp = activity;
        this.ivfTYNl = iGAHandlerListener;
        this.osx7Pl0E = onShareClick;
        this.dUI84 = onDownloadClick;
        this.oZ7qYn = onDeeplinkClick;
        this.rjljd6i = onLinkBankClick;
        this.rJCQt16 = 2;
    }

    public static final void qLLw0g(Item item, XbU7b xbU7b, View view) {
        if (StringsKt.equals("share", item != null ? item.getTag() : null, true)) {
            xbU7b.osx7Pl0E.invoke(item != null ? item.getmName() : null);
            return;
        }
        if (StringsKt.equals(Item.CTA_URL_TYPE_DOWNLOAD, item != null ? item.getTag() : null, true)) {
            xbU7b.dUI84.invoke(item != null ? item.getmName() : null);
            return;
        }
        if (!StringsKt.equals("deeplink", item != null ? item.getTag() : null, true) || item == null) {
            return;
        }
        xbU7b.oZ7qYn.invoke(item);
    }

    public static final void rJCQt16(XbU7b xbU7b, View view) {
        xbU7b.rjljd6i.invoke();
    }

    public static final void rtsRj(XbU7b xbU7b, View view) {
        xbU7b.rjljd6i.invoke();
    }

    public final void bsO5Vo(androidx.databinding.Gyx10a gyx10a, List list, int i10, boolean z10, CustomAction customAction) {
        ViewStub viewStubRjljd6i;
        View viewOZ7qYn;
        if (gyx10a != null && (viewOZ7qYn = gyx10a.oZ7qYn()) != null) {
            viewOZ7qYn.setVisibility(0);
        }
        View viewInflate = null;
        if ((gyx10a != null ? gyx10a.rjljd6i() : null) != null && !gyx10a.zPJpxWz() && (viewStubRjljd6i = gyx10a.rjljd6i()) != null) {
            viewStubRjljd6i.inflate();
        }
        View viewOZ7qYn2 = gyx10a != null ? gyx10a.oZ7qYn() : null;
        ViewStub viewStub = viewOZ7qYn2 != null ? (ViewStub) viewOZ7qYn2.findViewById(p229he.W7Cnq5.row_action1) : null;
        ViewStub viewStub2 = viewOZ7qYn2 != null ? (ViewStub) viewOZ7qYn2.findViewById(p229he.W7Cnq5.row_action2) : null;
        ViewStub viewStub3 = viewOZ7qYn2 != null ? (ViewStub) viewOZ7qYn2.findViewById(p229he.W7Cnq5.row_action3) : null;
        View viewFindViewById = viewOZ7qYn2 != null ? viewOZ7qYn2.findViewById(p229he.W7Cnq5.marginView1) : null;
        View viewFindViewById2 = viewOZ7qYn2 != null ? viewOZ7qYn2.findViewById(p229he.W7Cnq5.marginView2) : null;
        View viewInflate2 = this.uTIfLNK0;
        if (viewInflate2 == null) {
            viewInflate2 = viewStub != null ? viewStub.inflate() : null;
        }
        this.uTIfLNK0 = viewInflate2;
        if (i10 >= 2) {
            View viewInflate3 = this.uYRSwDm;
            if (viewInflate3 == null) {
                viewInflate3 = viewStub2 != null ? viewStub2.inflate() : null;
            }
            this.uYRSwDm = viewInflate3;
        }
        if (i10 >= 3) {
            View view = this.yxejkub;
            if (view != null) {
                viewInflate = view;
            } else if (viewStub3 != null) {
                viewInflate = viewStub3.inflate();
            }
            this.yxejkub = viewInflate;
        }
        View view2 = this.uYRSwDm;
        if (view2 != null) {
            view2.setVisibility(i10 >= 2 ? 0 : 8);
        }
        View view3 = this.yxejkub;
        if (view3 != null) {
            view3.setVisibility(i10 >= 3 ? 0 : 8);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(i10 >= 2 ? 0 : 8);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(i10 < 3 ? 8 : 0);
        }
        q1ORKN(this.uTIfLNK0, (Item) list.get(3), z10, customAction, 3);
        if (i10 >= 2) {
            q1ORKN(this.uYRSwDm, (Item) list.get(4), z10, customAction, 4);
        }
        if (i10 >= 3) {
            q1ORKN(this.yxejkub, (Item) list.get(5), z10, customAction, 5);
        }
    }

    public final void jAM6dcNA(Item item) {
        String strQLLw0g;
        String strQLLw0g2;
        ItemCTA cta;
        ItemCTA cta2;
        this.eszJ2B0a.linkedBankIv.setVisibility(0);
        this.eszJ2B0a.linkedBankTv.setVisibility(0);
        this.eszJ2B0a.linkedBankCtaTv.setVisibility(0);
        String altLabel = null;
        uTIfLNK0(this.eszJ2B0a.linkedBankIv, item != null ? item.getmImageUrl() : null, fc6oya3h.RFQ3AA8.osx7Pl0E(this.aXYSYCVY, p229he.XbU7b.ic_brand_add_bank_light));
        TextView textView = this.eszJ2B0a.linkedBankTv;
        if (TextUtils.isEmpty(item != null ? item.getmTitle() : null)) {
            strQLLw0g = fc6oya3h.RFQ3AA8.qLLw0g(this.aXYSYCVY, p229he.JQAVH.jr_home_receive_money_in_bank_ac);
        } else {
            strQLLw0g = item != null ? item.getmTitle() : null;
        }
        textView.setText(strQLLw0g);
        TextView textView2 = this.eszJ2B0a.linkedBankCtaTv;
        if (TextUtils.isEmpty((item == null || (cta2 = item.getCta()) == null) ? null : cta2.getAltLabel())) {
            strQLLw0g2 = fc6oya3h.RFQ3AA8.qLLw0g(this.aXYSYCVY, p229he.JQAVH.jr_lp_profile_Link_Bank_Account);
        } else {
            if (item != null && (cta = item.getCta()) != null) {
                altLabel = cta.getAltLabel();
            }
            strQLLw0g2 = altLabel;
        }
        textView2.setText(strQLLw0g2);
        this.eszJ2B0a.linkedBankCtaTv.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.profilecard.uihelper.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.rtsRj(this.njNibPNp, view);
            }
        });
    }

    public final void mTWLV(boolean z10, Item item, net.one97.paytm.profilecard.entity.LNd998w profileData, CustomAction customAction) {
        String strQLLw0g;
        ItemCTA cta;
        ItemCTA cta2;
        Intrinsics.checkNotNullParameter(profileData, "profileData");
        String label = null;
        if (item != null) {
            TextView textView = this.eszJ2B0a.linkedBankCtaTv;
            ROakya rOakya = ROakya.TEXT_PRIMARY_VARIANT;
            Context context = this.aXYSYCVY;
            int i10 = p229he.LNd998w.color_1576DB;
            ItemCTA cta3 = item.getCta();
            textView.setTextColor(rOakya.resolveColor(context, i10, cta3 != null ? cta3.getLabelTextColor() : null, false));
        }
        if (!z10) {
            if (net.one97.paytm.profilecard.entity.RFQ3AA8.LINK_BANK == profileData.oZ7qYn()) {
                this.eszJ2B0a.linkedBankView.setVisibility(0);
                jAM6dcNA(item);
                return;
            }
            return;
        }
        TextView textView2 = this.eszJ2B0a.linkedBankCtaTv;
        if (TextUtils.isEmpty((item == null || (cta2 = item.getCta()) == null) ? null : cta2.getLabel())) {
            strQLLw0g = fc6oya3h.RFQ3AA8.qLLw0g(this.aXYSYCVY, p229he.JQAVH.jr_home_change_bank);
        } else {
            if (item != null && (cta = item.getCta()) != null) {
                label = cta.getLabel();
            }
            strQLLw0g = label;
        }
        textView2.setText(strQLLw0g);
        this.eszJ2B0a.linkedBankCtaTv.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.profilecard.uihelper.RFQ3AA8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.rJCQt16(this.njNibPNp, view);
            }
        });
    }

    public final void n84TFkA9(net.one97.paytm.profilecard.entity.LNd998w profileData, CustomAction customAction, boolean z10) {
        Intrinsics.checkNotNullParameter(profileData, "profileData");
        androidx.databinding.Gyx10a firstRowStub = this.eszJ2B0a.firstRowStub;
        Intrinsics.checkNotNullExpressionValue(firstRowStub, "firstRowStub");
        androidx.databinding.Gyx10a secondRowStub = this.eszJ2B0a.secondRowStub;
        Intrinsics.checkNotNullExpressionValue(secondRowStub, "secondRowStub");
        View viewOZ7qYn = secondRowStub.oZ7qYn();
        if (viewOZ7qYn != null) {
            viewOZ7qYn.setVisibility(8);
        }
        List<Item> listUYRSwDm = profileData.uYRSwDm();
        if (listUYRSwDm != null) {
            listUYRSwDm.size();
        }
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        if (listUYRSwDm != null) {
            for (Item item : listUYRSwDm) {
                if (StringsKt.equals("share", item.getTag(), true) || StringsKt.equals(Item.CTA_URL_TYPE_DOWNLOAD, item.getTag(), true) || StringsKt.equals("deeplink", item.getTag(), true)) {
                    arrayList.add(item);
                } else if (StringsKt.equals("link_bank", item.getTag(), true)) {
                    mTWLV(z10, item, profileData, customAction);
                    z11 = true;
                }
            }
        }
        if (!z11) {
            mTWLV(z10, null, profileData, customAction);
        }
        if (arrayList.size() > 6) {
            arrayList.subList(6, arrayList.size()).clear();
        }
        if (arrayList.isEmpty()) {
            Item item2 = new Item();
            item2.setmName(fc6oya3h.RFQ3AA8.qLLw0g(this.aXYSYCVY, p229he.JQAVH.home_share));
            item2.setmId("share");
            item2.setmTag("share");
            arrayList.add(item2);
            Item item3 = new Item();
            item3.setmName(fc6oya3h.RFQ3AA8.qLLw0g(this.aXYSYCVY, p229he.JQAVH.home_download));
            item3.setmId(Item.CTA_URL_TYPE_DOWNLOAD);
            item3.setmTag(Item.CTA_URL_TYPE_DOWNLOAD);
            arrayList.add(item3);
        }
        int iCoerceAtMost = RangesKt.coerceAtMost(arrayList.size(), 6);
        oyaOvpOs(firstRowStub, arrayList, RangesKt.coerceAtMost(iCoerceAtMost, 3), z10, customAction);
        if (iCoerceAtMost > 3) {
            bsO5Vo(secondRowStub, arrayList, iCoerceAtMost - 3, z10, customAction);
        }
    }

    public final void oZ7qYn(TextView textView, Item item) {
        if (textView != null) {
            textView.setCompoundDrawablePadding(!TextUtils.isEmpty(item != null ? item.getmName() : null) ? (int) this.aXYSYCVY.getResources().getDimension(p229he.N1vNRFSd.dimen_4dp) : 0);
        }
    }

    public final void oyaOvpOs(androidx.databinding.Gyx10a gyx10a, List list, int i10, boolean z10, CustomAction customAction) {
        ViewStub viewStubRjljd6i;
        View viewInflate = null;
        if ((gyx10a != null ? gyx10a.rjljd6i() : null) != null && !gyx10a.zPJpxWz() && (viewStubRjljd6i = gyx10a.rjljd6i()) != null) {
            viewStubRjljd6i.inflate();
        }
        View viewOZ7qYn = gyx10a != null ? gyx10a.oZ7qYn() : null;
        ViewStub viewStub = viewOZ7qYn != null ? (ViewStub) viewOZ7qYn.findViewById(p229he.W7Cnq5.row_action1) : null;
        ViewStub viewStub2 = viewOZ7qYn != null ? (ViewStub) viewOZ7qYn.findViewById(p229he.W7Cnq5.row_action2) : null;
        ViewStub viewStub3 = viewOZ7qYn != null ? (ViewStub) viewOZ7qYn.findViewById(p229he.W7Cnq5.row_action3) : null;
        View viewFindViewById = viewOZ7qYn != null ? viewOZ7qYn.findViewById(p229he.W7Cnq5.marginView1) : null;
        View viewFindViewById2 = viewOZ7qYn != null ? viewOZ7qYn.findViewById(p229he.W7Cnq5.marginView2) : null;
        View viewInflate2 = this.zPJpxWz;
        if (viewInflate2 == null) {
            viewInflate2 = viewStub != null ? viewStub.inflate() : null;
        }
        this.zPJpxWz = viewInflate2;
        if (i10 >= 2) {
            View viewInflate3 = this.qLLw0g;
            if (viewInflate3 == null) {
                viewInflate3 = viewStub2 != null ? viewStub2.inflate() : null;
            }
            this.qLLw0g = viewInflate3;
        }
        if (i10 >= 3) {
            View view = this.q1ORKN;
            if (view != null) {
                viewInflate = view;
            } else if (viewStub3 != null) {
                viewInflate = viewStub3.inflate();
            }
            this.q1ORKN = viewInflate;
        }
        View view2 = this.qLLw0g;
        if (view2 != null) {
            view2.setVisibility(i10 >= 2 ? 0 : 8);
        }
        View view3 = this.q1ORKN;
        if (view3 != null) {
            view3.setVisibility(i10 >= 3 ? 0 : 8);
        }
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(i10 >= 2 ? 0 : 8);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(i10 >= 3 ? 0 : 8);
        }
        q1ORKN(this.zPJpxWz, (Item) list.get(0), z10, customAction, 0);
        if (i10 >= 2) {
            q1ORKN(this.qLLw0g, (Item) list.get(1), z10, customAction, 1);
        }
        if (i10 >= 3) {
            q1ORKN(this.q1ORKN, (Item) list.get(2), z10, customAction, 2);
        }
    }

    public final void q1ORKN(View view, Item item, boolean z10, CustomAction customAction, int i10) {
        ConstraintLayout constraintLayout = view != null ? (ConstraintLayout) view.findViewById(p229he.W7Cnq5.flyout_action_container) : null;
        TextView textView = view != null ? (TextView) view.findViewById(p229he.W7Cnq5.flyout_action_text) : null;
        LottieAnimationView lottieAnimationView = view != null ? (LottieAnimationView) view.findViewById(p229he.W7Cnq5.flyout_action_lottie) : null;
        this.eLbhX59K.ivfTYNl(textView, constraintLayout);
        uYRSwDm(item, textView);
        oZ7qYn(textView, item);
        int dimension = (int) this.aXYSYCVY.getResources().getDimension(p229he.N1vNRFSd.dimen_8dp);
        if (textView != null) {
            textView.setPadding(dimension, dimension, dimension, dimension);
        }
        if (textView != null) {
            textView.setText(item != null ? item.getmName() : null);
        }
        rjljd6i(constraintLayout, item);
        if (!z10) {
            if (constraintLayout != null) {
                constraintLayout.setAlpha(0.5f);
            }
            if (constraintLayout != null) {
                constraintLayout.setFocusable(false);
            }
            if (constraintLayout != null) {
                constraintLayout.setClickable(false);
            }
            if (Build.VERSION.SDK_INT >= 28 && constraintLayout != null) {
                constraintLayout.setScreenReaderFocusable(false);
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
                return;
            }
            return;
        }
        if (constraintLayout != null) {
            constraintLayout.setAlpha(1.0f);
        }
        if (constraintLayout != null) {
            constraintLayout.setFocusable(true);
        }
        if (constraintLayout != null) {
            constraintLayout.setClickable(true);
        }
        if (Build.VERSION.SDK_INT >= 28 && constraintLayout != null) {
            constraintLayout.setScreenReaderFocusable(true);
        }
        zPJpxWz(item, constraintLayout, customAction);
        yxejkub(item, lottieAnimationView);
        IGAHandlerListener iGAHandlerListener = this.ivfTYNl;
        if (iGAHandlerListener != null) {
            iGAHandlerListener.fireImpression(item, i10);
        }
    }

    public final void rjljd6i(ConstraintLayout constraintLayout, Item item) {
        if (constraintLayout != null) {
            String strQLLw0g = null;
            String str = item != null ? item.getmId() : null;
            if (Intrinsics.areEqual(str, "share")) {
                strQLLw0g = fc6oya3h.RFQ3AA8.qLLw0g(this.aXYSYCVY, p229he.JQAVH.description_flyout_qr_share);
            } else if (Intrinsics.areEqual(str, Item.CTA_URL_TYPE_DOWNLOAD)) {
                strQLLw0g = fc6oya3h.RFQ3AA8.qLLw0g(this.aXYSYCVY, p229he.JQAVH.description_flyout_qr_download);
            } else if (item != null) {
                strQLLw0g = item.getmName();
            }
            constraintLayout.setContentDescription(strQLLw0g);
        }
    }

    public final void uTIfLNK0(ImageView imageView, String str, Drawable drawable) {
        if (imageView == null) {
            return;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.aXYSYCVY), str, null, 2, null), null, new MY3jR(drawable, imageView), 1, null);
    }

    public final void uYRSwDm(Item item, TextView textView) {
        Pair pair;
        int dimension = (int) this.aXYSYCVY.getResources().getDimension(p229he.N1vNRFSd.dimen_16dp);
        if (!TextUtils.isEmpty(item != null ? item.getmImageUrl() : null)) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(this.aXYSYCVY), item != null ? item.getmImageUrl() : null, null, 2, null), null, new AAnYcst(dimension, textView), 1, null);
            return;
        }
        String str = item != null ? item.getmId() : null;
        if (Intrinsics.areEqual(str, "share")) {
            pair = new Pair(Integer.valueOf(p229he.XbU7b.share_android), Integer.valueOf(ROakya.ICON_NEUTRAL_STRONG.resolveColor(this.aXYSYCVY, p229he.LNd998w.black, null, false)));
        } else {
            pair = Intrinsics.areEqual(str, Item.CTA_URL_TYPE_DOWNLOAD) ? new Pair(Integer.valueOf(p229he.XbU7b.download), Integer.valueOf(ROakya.ICON_NEUTRAL_STRONG.resolveColor(this.aXYSYCVY, p229he.LNd998w.black, null, false))) : new Pair(Integer.valueOf(p229he.XbU7b.picasso_default_placeholder), Integer.valueOf(ROakya.BACKGROUND_OFFSET_1_WEAK.resolveColor(this.aXYSYCVY, p229he.LNd998w.white, null, false)));
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        if (textView != null) {
            textView.setCompoundDrawables(new net.one97.paytm.profilecard.utils.AAnYcst().dUI84(this.aXYSYCVY, iIntValue, dimension, dimension, Integer.valueOf(iIntValue2)), null, null, null);
        }
    }

    public final void yxejkub(Item item, LottieAnimationView lottieAnimationView) {
        SFJsonObject customProperties;
        if (item == null || (customProperties = item.getCustomProperties()) == null || !customProperties.getBoolean(SFConstants.SHOW_ANIMATION) || this.mTWLV) {
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
                return;
            }
            return;
        }
        if (this.rJCQt16 < 0) {
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.removeAllAnimatorListeners();
                return;
            }
            return;
        }
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        if (lottieAnimationView != null) {
            lottieAnimationView.setRepeatCount(this.rJCQt16);
        }
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation(p229he.HicDZW.flyout_pills_shine);
        }
        if (lottieAnimationView != null) {
            lottieAnimationView.addAnimatorListener(new RFQ3AA8());
        }
        this.rJCQt16--;
    }

    public final void zPJpxWz(final Item item, ConstraintLayout constraintLayout, CustomAction customAction) {
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.profilecard.uihelper.N1vNRFSd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XbU7b.qLLw0g(item, this, view);
                }
            });
        }
    }
}
