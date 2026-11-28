package p532rd;

import B7.LNd998w;
import B7.RFQ3AA8;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.flyout.viewmodel.LeftFlyoutViewModel;
import net.one97.paytm.profilecard.utils.AAnYcst;
import net.one97.paytm.utils.ROakya;
import net.one97.paytm.widget.HomeImageView;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import p229he.W7Cnq5;
import p229he.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class JQAVH extends RecyclerView.GMtmhHQ {
    public final HomeImageView njNibPNp;
    public final ImageView vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RFQ3AA8 {
        public final /* synthetic */ Item aXYSYCVY;

        public MY3jR(Item item) {
            this.aXYSYCVY = item;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, LNd998w lNd998w) {
            JQAVH.this.njNibPNp.setImageDrawable(drawable);
            JQAVH.this.njNibPNp.setUrl(this.aXYSYCVY.getmImageUrl());
            RecyclerView.GU39Hcg bindingAdapter = JQAVH.this.getBindingAdapter();
            SFRVHybridAdapter sFRVHybridAdapter = bindingAdapter instanceof SFRVHybridAdapter ? (SFRVHybridAdapter) bindingAdapter : null;
            IGAHandlerListener gaListener = sFRVHybridAdapter != null ? sFRVHybridAdapter.getGaListener() : null;
            if (gaListener != null) {
                gaListener.fireImpression(this.aXYSYCVY, 0);
            }
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            JQAVH.this.njNibPNp.setImageResource(XbU7b.paytm_accepted_here);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JQAVH(View itemView, final LeftFlyoutViewModel leftFlyoutViewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(leftFlyoutViewModel, "leftFlyoutViewModel");
        View viewFindViewById = itemView.findViewById(W7Cnq5.logo_iv);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.njNibPNp = (HomeImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(W7Cnq5.iv_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById2;
        this.vo5p9AUA = imageView;
        imageView.setClickable(true);
        imageView.setFocusable(true);
        AAnYcst aAnYcst = new AAnYcst();
        CharSequence text = itemView.getContext().getResources().getText(p229he.JQAVH.go_homepage);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        aAnYcst.eszJ2B0a(imageView, text);
        ROakya rOakya = ROakya.TEXT_NEUTRAL_STRONG;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setImageTintList(ColorStateList.valueOf(ROakya.resolveColor$default(rOakya, context, p229he.LNd998w.color_7E7E7E, null, 4, null)));
        ROakya rOakya2 = ROakya.SURFACE_1;
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageView.setForeground(rOakya2.setCustomForeground(context2, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(30))));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: rd.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JQAVH.sMxPLer(leftFlyoutViewModel, view);
            }
        });
    }

    public static final void mK94T(Item item, Context context, JQAVH jqavh, View view) {
        item.getmName();
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(context instanceof Activity ? (Activity) context : null, item);
        RecyclerView.GU39Hcg bindingAdapter = jqavh.getBindingAdapter();
        SFRVHybridAdapter sFRVHybridAdapter = bindingAdapter instanceof SFRVHybridAdapter ? (SFRVHybridAdapter) bindingAdapter : null;
        IGAHandlerListener gaListener = sFRVHybridAdapter != null ? sFRVHybridAdapter.getGaListener() : null;
        if (gaListener != null) {
            gaListener.onItemClick(item, 0);
        }
    }

    public static final void sMxPLer(LeftFlyoutViewModel leftFlyoutViewModel, View view) {
        leftFlyoutViewModel.i8UtiT(true);
    }

    public final void eImdmIyv(net.one97.paytm.profilecard.entity.AAnYcst aAnYcst) {
        final Item itemEszJ2B0a;
        final Context context = this.itemView.getContext();
        if (context != null) {
            HomeImageView homeImageView = this.njNibPNp;
            homeImageView.getUrl();
            Item itemEszJ2B0a2 = aAnYcst != null ? aAnYcst.eszJ2B0a() : null;
            Objects.toString(homeImageView);
            Objects.toString(itemEszJ2B0a2);
            if (aAnYcst == null || (itemEszJ2B0a = aAnYcst.eszJ2B0a()) == null) {
                this.njNibPNp.setImageResource(XbU7b.paytm_accepted_here);
                return;
            }
            HomeImageView homeImageView2 = this.njNibPNp;
            homeImageView2.getUrl();
            itemEszJ2B0a.getmImageUrl();
            Objects.toString(homeImageView2);
            String str = itemEszJ2B0a.getmImageUrl();
            if (str != null && str.length() != 0 && !Intrinsics.areEqual(this.njNibPNp.getUrl(), itemEszJ2B0a.getmImageUrl())) {
                VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(context), itemEszJ2B0a.getmImageUrl(), null, 2, null).ivfTYNl(B7.AAnYcst.ALL).pwNLHN6(false).e13FQ6(true), null, new MY3jR(itemEszJ2B0a), 1, null);
                this.njNibPNp.setOnClickListener(new View.OnClickListener() { // from class: rd.HicDZW
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        JQAVH.mK94T(itemEszJ2B0a, context, this, view);
                    }
                });
                return;
            }
            String str2 = itemEszJ2B0a.getmImageUrl();
            if (str2 == null || str2.length() == 0) {
                this.njNibPNp.setImageResource(XbU7b.paytm_accepted_here);
            }
        }
    }
}
