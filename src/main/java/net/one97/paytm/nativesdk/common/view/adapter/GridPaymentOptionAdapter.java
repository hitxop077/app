package net.one97.paytm.nativesdk.common.view.adapter;

import Kc.AAnYcst;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.ExtensionsKt;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.CardEmiUtils;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.GridPaymentOptionItem;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.common.view.activity.SdkThemeUtils;
import net.one97.paytm.nativesdk.instruments.common.GridCommunication;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\"#B3\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\u00172\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bR&\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001dR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006$"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter$GridPaymentOptionItemHolder;", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/GridPaymentOptionItem;", "Lkotlin/collections/ArrayList;", "mOptionItemList", "Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter$GridPaymentOptionClickListener;", "listener", "Lnet/one97/paytm/nativesdk/instruments/common/GridCommunication;", "gridCommunication", "<init>", "(Ljava/util/ArrayList;Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter$GridPaymentOptionClickListener;Lnet/one97/paytm/nativesdk/instruments/common/GridCommunication;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter$GridPaymentOptionItemHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter$GridPaymentOptionItemHolder;I)V", "setListener", "(Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter$GridPaymentOptionClickListener;)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter$GridPaymentOptionClickListener;", "Lnet/one97/paytm/nativesdk/instruments/common/GridCommunication;", "", "lastTimeClicked", "J", "GridPaymentOptionItemHolder", "GridPaymentOptionClickListener", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GridPaymentOptionAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private GridCommunication gridCommunication;
    private long lastTimeClicked;
    private GridPaymentOptionClickListener listener;
    private ArrayList<GridPaymentOptionItem> mOptionItemList;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter$GridPaymentOptionClickListener;", "", "onGridItemClick", "", "paymentOptionItem", "Lnet/one97/paytm/nativesdk/common/model/GridPaymentOptionItem;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface GridPaymentOptionClickListener {
        void onGridItemClick(GridPaymentOptionItem paymentOptionItem);
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0015R\u0014\u0010\u001b\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015R\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, d2 = {"Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter$GridPaymentOptionItemHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroid/view/View;", "mView", "<init>", "(Lnet/one97/paytm/nativesdk/common/view/adapter/GridPaymentOptionAdapter;Landroid/view/View;)V", "", "position", "", "bindView", "(I)V", "Landroid/view/View;", "Landroid/widget/ImageView;", "mIvPaymentOptionItemIcon", "Landroid/widget/ImageView;", "mIvLogo1", "mIvLogo2", "mIvLogo3", "mIvRightArrow", "Landroid/widget/TextView;", "tvMore", "Landroid/widget/TextView;", "Landroid/widget/LinearLayout;", "logoContainer", "Landroid/widget/LinearLayout;", "mTvPaymentOptionItemPrimaryInfo", "mTvGeneralPayModeInfoAvailable", "mTvLimitExhaust", "mTvSubText", "mParentContainer", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class GridPaymentOptionItemHolder extends RecyclerView.GMtmhHQ {
        private final LinearLayout logoContainer;
        private final ImageView mIvLogo1;
        private final ImageView mIvLogo2;
        private final ImageView mIvLogo3;
        private final ImageView mIvPaymentOptionItemIcon;
        private final ImageView mIvRightArrow;
        private final View mParentContainer;
        private final TextView mTvGeneralPayModeInfoAvailable;
        private final TextView mTvLimitExhaust;
        private final TextView mTvPaymentOptionItemPrimaryInfo;
        private final TextView mTvSubText;
        private final View mView;
        final /* synthetic */ GridPaymentOptionAdapter this$0;
        private final TextView tvMore;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GridPaymentOptionItemHolder(GridPaymentOptionAdapter gridPaymentOptionAdapter, View mView) {
            super(mView);
            Intrinsics.checkNotNullParameter(mView, "mView");
            this.this$0 = gridPaymentOptionAdapter;
            this.mView = mView;
            View viewFindViewById = mView.findViewById(R.id.iv_option_item_logo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.mIvPaymentOptionItemIcon = (ImageView) viewFindViewById;
            View viewFindViewById2 = mView.findViewById(R.id.iv_logo1);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.mIvLogo1 = (ImageView) viewFindViewById2;
            View viewFindViewById3 = mView.findViewById(R.id.iv_logo2);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.mIvLogo2 = (ImageView) viewFindViewById3;
            View viewFindViewById4 = mView.findViewById(R.id.iv_logo3);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.mIvLogo3 = (ImageView) viewFindViewById4;
            View viewFindViewById5 = mView.findViewById(R.id.iv_right_arrow);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.mIvRightArrow = (ImageView) viewFindViewById5;
            View viewFindViewById6 = mView.findViewById(R.id.tv_more);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.tvMore = (TextView) viewFindViewById6;
            View viewFindViewById7 = mView.findViewById(R.id.ll_sublogo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.logoContainer = (LinearLayout) viewFindViewById7;
            View viewFindViewById8 = mView.findViewById(R.id.tv_option_item_primary_info);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.mTvPaymentOptionItemPrimaryInfo = (TextView) viewFindViewById8;
            View viewFindViewById9 = mView.findViewById(R.id.tvGeneralPayModeInfo);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.mTvGeneralPayModeInfoAvailable = (TextView) viewFindViewById9;
            View viewFindViewById10 = mView.findViewById(R.id.tv_limit_exhaust);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
            this.mTvLimitExhaust = (TextView) viewFindViewById10;
            View viewFindViewById11 = mView.findViewById(R.id.tv_subtext);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
            this.mTvSubText = (TextView) viewFindViewById11;
            View viewFindViewById12 = mView.findViewById(R.id.grid_parent);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
            this.mParentContainer = viewFindViewById12;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindView$lambda$0(GridPaymentOptionAdapter gridPaymentOptionAdapter, GridPaymentOptionItem gridPaymentOptionItem, View view) {
            if (SystemClock.elapsedRealtime() - gridPaymentOptionAdapter.lastTimeClicked >= 1000) {
                GridPaymentOptionClickListener gridPaymentOptionClickListener = gridPaymentOptionAdapter.listener;
                if (gridPaymentOptionClickListener != null) {
                    gridPaymentOptionClickListener.onGridItemClick(gridPaymentOptionItem);
                }
                gridPaymentOptionAdapter.lastTimeClicked = SystemClock.elapsedRealtime();
            }
        }

        /* JADX WARN: Code duplicated, block: B:26:0x013a  */
        public final void bindView(int position) {
            String string;
            Object obj = this.this$0.mOptionItemList.get(position);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            final GridPaymentOptionItem gridPaymentOptionItem = (GridPaymentOptionItem) obj;
            if (CardEmiUtils.hasSubventionBanks() && Intrinsics.areEqual(gridPaymentOptionItem.getPrimaryInfo(), "EMI") && DirectPaymentBL.getInstance().getCjPayMethodResponse() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSimplifiedUnifiedOffers() != null && DirectPaymentBL.getInstance().getCjPayMethodResponse().getBody().getSimplifiedUnifiedOffers().getSubventionDetails() != null) {
                TextView textView = this.mTvGeneralPayModeInfoAvailable;
                textView.setText(textView.getContext().getString(R.string.pg_emi_subvention_available));
                this.mTvGeneralPayModeInfoAvailable.setVisibility(0);
                Drawable background = this.mTvGeneralPayModeInfoAvailable.getBackground();
                Context context = this.mTvGeneralPayModeInfoAvailable.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                background.setTint(SafeColors.color(context, AAnYcst.backgroundPositiveWeak, R.color.pg_background_positive_weak));
                TextView textView2 = this.mTvGeneralPayModeInfoAvailable;
                Context context2 = textView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView2.setTextColor(SafeColors.color(context2, AAnYcst.textPositiveStrong, R.color.pg_text_positive_strong));
            } else if (DirectPaymentBL.getInstance().isAddMoney()) {
                if (!Intrinsics.areEqual(gridPaymentOptionItem.getPrimaryInfo() + " " + gridPaymentOptionItem.getSecondaryInfo(), SDKConstants.NET_BANKING) || (string = GTMLoader.getString(SDKConstants.CF_LABEL_WV_GTM)) == null || !StringsKt.contains$default((CharSequence) string, (CharSequence) "NET_BANKING", false, 2, (Object) null) || DirectPaymentBL.getInstance().isSubsCriptionFlow()) {
                    this.mTvGeneralPayModeInfoAvailable.setVisibility(8);
                } else {
                    TextView textView3 = this.mTvGeneralPayModeInfoAvailable;
                    textView3.setText(textView3.getContext().getString(R.string.pg_add_money_net_banking_cf_applicable));
                    Drawable background2 = this.mTvGeneralPayModeInfoAvailable.getBackground();
                    Context context3 = this.mTvGeneralPayModeInfoAvailable.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    background2.setTint(SafeColors.color(context3, AAnYcst.backgroundNoticeWeak, R.color.pg_background_notice_weak));
                    TextView textView4 = this.mTvGeneralPayModeInfoAvailable;
                    Context context4 = textView4.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    textView4.setTextColor(SafeColors.color(context4, AAnYcst.textNoticeStrong, R.color.pg_text_notice_strong));
                    this.mTvGeneralPayModeInfoAvailable.setVisibility(0);
                }
            } else {
                this.mTvGeneralPayModeInfoAvailable.setVisibility(8);
            }
            if (TextUtils.isEmpty(gridPaymentOptionItem.getSubText())) {
                this.logoContainer.setVisibility(0);
                this.mTvSubText.setVisibility(8);
                if (gridPaymentOptionItem.getPrimaryInfo().equals("UPI")) {
                    VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
                    Context context5 = this.mView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context5), Integer.valueOf(R.drawable.paytm_upi_logo), null, 2, null), this.mIvLogo1, null, 2, null);
                    Context context6 = this.mView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context6), Integer.valueOf(R.drawable.phonepe_logo), null, 2, null), this.mIvLogo2, null, 2, null);
                    Context context7 = this.mView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context7), Integer.valueOf(R.drawable.gpay_logo), null, 2, null), this.mIvLogo3, null, 2, null);
                } else {
                    VVpVRy.MY3jR mY3jR2 = VVpVRy.dhljW;
                    Context context8 = this.mView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context8), Integer.valueOf(R.drawable.master_card), null, 2, null), this.mIvLogo1, null, 2, null);
                    Context context9 = this.mView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context9), Integer.valueOf(SdkThemeUtils.themedDrawableRes(R.drawable.rupay_new, R.drawable.rupay_new_dark)), null, 2, null), this.mIvLogo2, null, 2, null);
                    Context context10 = this.mView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
                    VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context10), Integer.valueOf(SdkThemeUtils.themedDrawableRes(R.drawable.visa_new, R.drawable.visa_new_dark)), null, 2, null), this.mIvLogo3, null, 2, null);
                }
            } else {
                this.mTvSubText.setText(gridPaymentOptionItem.getSubText());
                this.logoContainer.setVisibility(8);
                this.mTvSubText.setVisibility(0);
                Unit unit = Unit.INSTANCE;
            }
            VVpVRy.MY3jR mY3jR3 = VVpVRy.dhljW;
            Context context11 = this.mView.getContext();
            Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR3.eszJ2B0a(context11), Integer.valueOf(R.drawable.native_right_arrow), null, 2, null), this.mIvRightArrow, null, 2, null);
            Context context12 = this.mView.getContext();
            Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR3.eszJ2B0a(context12), gridPaymentOptionItem.getIcon(), null, 2, null), this.mIvPaymentOptionItemIcon, null, 2, null);
            String str = gridPaymentOptionItem.getPrimaryInfo() + " " + gridPaymentOptionItem.getSecondaryInfo();
            this.mTvPaymentOptionItemPrimaryInfo.setText(str);
            if (Intrinsics.areEqual(str, "EMI ")) {
                this.mTvPaymentOptionItemPrimaryInfo.setContentDescription(SDKUtility.wordInAString(str, "EMI"));
            }
            View view = this.mView;
            final GridPaymentOptionAdapter gridPaymentOptionAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.common.view.adapter.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    GridPaymentOptionAdapter.GridPaymentOptionItemHolder.bindView$lambda$0(gridPaymentOptionAdapter, gridPaymentOptionItem, view2);
                }
            });
            if (gridPaymentOptionItem.isLimitExhaust()) {
                this.mParentContainer.setAlpha(0.4f);
                this.mParentContainer.setClickable(false);
                this.mTvLimitExhaust.setText(gridPaymentOptionItem.getErrorMessage());
                this.mTvLimitExhaust.setVisibility(0);
                return;
            }
            if (!gridPaymentOptionItem.isDisabled() || !ExtensionsKt.isNotNullNotBlank(gridPaymentOptionItem.getErrorMessage())) {
                this.mParentContainer.setAlpha(1.0f);
                this.mParentContainer.setClickable(true);
                return;
            }
            this.mParentContainer.setAlpha(0.4f);
            this.mParentContainer.setClickable(false);
            GridCommunication gridCommunication = this.this$0.gridCommunication;
            if (gridCommunication != null) {
                gridCommunication.showErrorMsg(gridPaymentOptionItem.getErrorMessage());
            }
        }
    }

    public GridPaymentOptionAdapter(ArrayList<GridPaymentOptionItem> mOptionItemList, GridPaymentOptionClickListener gridPaymentOptionClickListener, GridCommunication gridCommunication) {
        Intrinsics.checkNotNullParameter(mOptionItemList, "mOptionItemList");
        this.mOptionItemList = mOptionItemList;
        this.listener = gridPaymentOptionClickListener;
        this.gridCommunication = gridCommunication;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.mOptionItemList.size();
    }

    public final void setListener(GridPaymentOptionClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(GridPaymentOptionItemHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindView(position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public GridPaymentOptionItemHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new GridPaymentOptionItemHolder(this, SdkThemeUtils.inflateSafely(context, R.layout.grid_payment_options_item, parent, false));
    }
}
