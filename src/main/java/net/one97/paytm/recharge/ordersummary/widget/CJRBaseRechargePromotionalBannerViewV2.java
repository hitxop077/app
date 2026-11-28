package net.one97.paytm.recharge.ordersummary.widget;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRContext;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.common.entity.shopping.CJRUser;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.recharge.common.utils.CJRCustomRecyclerView;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.StringResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFInterface;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u008c\u0001B\u0081\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u000b\u001a\u00020\n\u0012\b\b\u0003\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010#\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00192\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0019H\u0002¢\u0006\u0004\b)\u0010\u001dJ\u000f\u0010*\u001a\u00020\u0019H\u0002¢\u0006\u0004\b*\u0010\u001dJ\u0015\u0010,\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0005¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00192\u0006\u0010.\u001a\u00020\u0005¢\u0006\u0004\b/\u0010-J\u001f\u00102\u001a\u00020\u00192\u0006\u00100\u001a\u00020\n2\b\b\u0002\u00101\u001a\u00020\u0007¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0005¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b6\u00107R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u00105\"\u0004\b?\u0010-R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010=\u001a\u0004\bC\u00105\"\u0004\bD\u0010-R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bI\u0010F\u001a\u0004\bJ\u0010HR\"\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010=\u001a\u0004\bL\u00105\"\u0004\bM\u0010-R\"\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010=\u001a\u0004\bO\u00105\"\u0004\bP\u0010-R\u0017\u0010\u000f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bQ\u0010A\u001a\u0004\b\u000f\u0010RR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u00107\"\u0004\bV\u0010WR\u0017\u0010\u0012\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bX\u0010A\u001a\u0004\b\u0012\u0010RR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010^\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010=R\u0018\u0010b\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010j\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010l\u001a\u0004\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010aR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010r\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010=R\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR$\u0010}\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R+\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\u000f\n\u0005\b\u0014\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006\u008d\u0001"}, d2 = {"Lnet/one97/paytm/recharge/ordersummary/widget/CJRBaseRechargePromotionalBannerViewV2;", "Landroid/widget/ScrollView;", "Ljm/AAnYcst;", "Landroidx/fragment/app/FragmentActivity;", "context", "", "promotionalUrl", "", "isHeaderVisible", "categoryId", "", "titleBgColor", "titleTextColor", "pScreenName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "isOrientationVertical", "Lcom/paytm/network/model/IJRPaytmDataModel;", "pSFResponse", "isEnabledPromoOfferBanners", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRBaseRechargePromotionalBannerViewV2$AAnYcst;", "listener", "<init>", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/String;Ljava/lang/String;ZLcom/paytm/network/model/IJRPaytmDataModel;ZLnet/one97/paytm/recharge/ordersummary/widget/CJRBaseRechargePromotionalBannerViewV2$AAnYcst;)V", "LNl/MY3jR;", "request", "", "oZ7qYn", "(LNl/MY3jR;)V", "ivfTYNl", "()V", Item.KEY_TAG, "Lnet/one97/storefront/modal/StringResponseModel;", "response", "", "hawkEyeModel", "osx7Pl0E", "(Ljava/lang/String;Lnet/one97/storefront/modal/StringResponseModel;Ljava/lang/Object;)V", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "sanitizeResponse", "dUI84", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "rjljd6i", "zPJpxWz", "pVerticalId", "setVerticalID", "(Ljava/lang/String;)V", "screenNameParams", "setScreenNameParams", "height", "isHeightInPixels", "setShimmerHeight", "(IZ)V", "getCurrentCategoryId", "()Ljava/lang/String;", "getSFResponse", "()Lcom/paytm/network/model/IJRPaytmDataModel;", "njNibPNp", "Landroidx/fragment/app/FragmentActivity;", "getContext", "()Landroidx/fragment/app/FragmentActivity;", "vo5p9AUA", "Ljava/lang/String;", "getPromotionalUrl", "setPromotionalUrl", "gmzPK", "Z", "zYD7SXW6", "getCategoryId", "setCategoryId", "xINpNt2d", "I", "getTitleBgColor", "()I", "fdmP9GD", "getTitleTextColor", "vskcqLTQ", "getPScreenName", "setPScreenName", "pz7TsV", "getVerticalId", "setVerticalId", "dNE3s", "()Z", "i2VlO", "Lcom/paytm/network/model/IJRPaytmDataModel;", "getPSFResponse", "setPSFResponse", "(Lcom/paytm/network/model/IJRPaytmDataModel;)V", "zigsCJW", "Landroid/widget/LinearLayout;", "ca3iT", "Landroid/widget/LinearLayout;", "containerLayout", "bBHqyf", "promotionalBannerGaKey", "Landroid/view/View;", "xnFvJEz", "Landroid/view/View;", "mainView", "Lnet/one97/paytm/recharge/common/utils/CJRCustomRecyclerView;", "cOkM2", "Lnet/one97/paytm/recharge/common/utils/CJRCustomRecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "sRtu3PUY", "Landroidx/recyclerview/widget/RecyclerView;", "dummyRecyclerView", "ytgMq", "infiniteBorderView", "Landroid/widget/TextView;", "lw3QOa", "Landroid/widget/TextView;", "headerView", "qLTwSRg", "requestId", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "kEFka3", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "shimmerLayout", "nhkrxQ", "Ljava/lang/Integer;", "getUserId", "()Ljava/lang/Integer;", "setUserId", "(Ljava/lang/Integer;)V", "userId", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "gzG2nSGx", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "gaListener", "aunfN", "Lnet/one97/storefront/modal/StringResponseModel;", "getMSFStrResponse", "()Lnet/one97/storefront/modal/StringResponseModel;", "setMSFStrResponse", "(Lnet/one97/storefront/modal/StringResponseModel;)V", "mSFStrResponse", "Lnet/one97/paytm/recharge/ordersummary/widget/CJRBaseRechargePromotionalBannerViewV2$AAnYcst;", "getListener", "()Lnet/one97/paytm/recharge/ordersummary/widget/CJRBaseRechargePromotionalBannerViewV2$AAnYcst;", "AAnYcst", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRBaseRechargePromotionalBannerViewV2 extends ScrollView implements p298jm.AAnYcst {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public StringResponseModel mSFStrResponse;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String promotionalBannerGaKey;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public CJRCustomRecyclerView recyclerView;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public LinearLayout containerLayout;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final boolean isOrientationVertical;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final int titleTextColor;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final boolean isHeaderVisible;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public StoreFrontGAHandler gaListener;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public IJRPaytmDataModel pSFResponse;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public ShimmerFrameLayout shimmerLayout;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public TextView headerView;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public Integer userId;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final FragmentActivity context;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String verticalId;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String requestId;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public RecyclerView dummyRecyclerView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String promotionalUrl;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String pScreenName;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final int titleBgColor;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public View mainView;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public View infiniteBorderView;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String categoryId;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final boolean isEnabledPromoOfferBanners;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends StoreFrontGAHandler {
        public MY3jR() {
        }

        @Override // net.one97.storefront.listeners.IClientListener
        public int getClient() {
            return 1007;
        }

        @Override // net.one97.storefront.listeners.IAdListener
        public String getClientRequestID() {
            return CJRBaseRechargePromotionalBannerViewV2.this.requestId;
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getScreenName() {
            return CJRBaseRechargePromotionalBannerViewV2.this.getPScreenName();
        }

        @Override // net.one97.storefront.listeners.IClientDataListener
        public String getVerticalID() {
            return CJRBaseRechargePromotionalBannerViewV2.this.getVerticalId();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Ml.JQAVH {
        public RFQ3AA8() {
        }

        @Override // Ml.JQAVH
        public void pz7TsV(String tag, int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            CJRBaseRechargePromotionalBannerViewV2.this.zPJpxWz();
            if (obj instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) obj;
                String strDUI84 = aAnYcst.dUI84();
                if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                    aAnYcst.jAM6dcNA(tag + " api error");
                }
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
            }
            View view = CJRBaseRechargePromotionalBannerViewV2.this.mainView;
            if (view != null) {
                ExtensionsKt.eszJ2B0a(view);
            }
        }

        @Override // Ml.JQAVH
        public void sisiEl(String tag, IJRPaytmDataModel iJRPaytmDataModel, Object obj) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            CJRBaseRechargePromotionalBannerViewV2.this.setMSFStrResponse(iJRPaytmDataModel instanceof StringResponseModel ? (StringResponseModel) iJRPaytmDataModel : null);
            CJRBaseRechargePromotionalBannerViewV2 cJRBaseRechargePromotionalBannerViewV2 = CJRBaseRechargePromotionalBannerViewV2.this;
            cJRBaseRechargePromotionalBannerViewV2.osx7Pl0E(tag, cJRBaseRechargePromotionalBannerViewV2.getMSFStrResponse(), obj);
        }
    }

    public /* synthetic */ CJRBaseRechargePromotionalBannerViewV2(FragmentActivity fragmentActivity, String str, boolean z10, String str2, int i10, int i11, String str3, String str4, boolean z11, IJRPaytmDataModel iJRPaytmDataModel, boolean z12, AAnYcst aAnYcst, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, str, (i12 & 4) != 0 ? false : z10, (i12 & 8) != 0 ? "" : str2, (i12 & 16) != 0 ? -1 : i10, (i12 & 32) != 0 ? -1 : i11, (i12 & 64) != 0 ? "" : str3, (i12 & 128) != 0 ? "" : str4, (i12 & 256) != 0 ? false : z11, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : iJRPaytmDataModel, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z12, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : aAnYcst);
    }

    private final void ivfTYNl() {
        String str = this.promotionalUrl;
        if (TextUtils.isEmpty(str)) {
            zPJpxWz();
            View view = this.mainView;
            if (view != null) {
                ExtensionsKt.eszJ2B0a(view);
                return;
            }
            return;
        }
        String str2 = str + p497q7.Bv3FS.eLbhX59K(this.context, false);
        String strPostRequestBodyForV2 = CJRRechargeUtilities.INSTANCE.postRequestBodyForV2(this.context, "PG page", "Summary Page");
        HashMap mapC8t6q = p497q7.Lx1jI.c8t6q();
        if (this.isEnabledPromoOfferBanners) {
            Intrinsics.checkNotNull(mapC8t6q);
            mapC8t6q.put("sso_token", p497q7.VVpVRy.zDWsfFRp(this.context));
        }
        if (!p497q7.Lx1jI.eGN7m5(this.context)) {
            View view2 = this.mainView;
            if (view2 != null) {
                ExtensionsKt.eszJ2B0a(view2);
                return;
            }
            return;
        }
        p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.mTWLV(strPostRequestBodyForV2);
        }
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.q1ORKN("UNDEFINED");
        }
        p451om.LNd998w lNd998wRjljd6i3 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i3 != null) {
            lNd998wRjljd6i3.zPJpxWz("OS_FETCH_PROMOTIONAL_BANNER_DATA");
        }
        oZ7qYn(new Nl.RFQ3AA8("fetch_promotional_banner_data", str2, new RFQ3AA8(), new StringResponseModel(), null, mapC8t6q, strPostRequestBodyForV2, aAnYcstRtsRj));
    }

    private final void oZ7qYn(Nl.MY3jR request) {
        if (p497q7.Lx1jI.eGN7m5(this.context)) {
            Nl.LNd998w.zDWsfFRp(this.context).eszJ2B0a(request);
        } else {
            setVisibility(8);
        }
    }

    public static /* synthetic */ void setShimmerHeight$default(CJRBaseRechargePromotionalBannerViewV2 cJRBaseRechargePromotionalBannerViewV2, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        cJRBaseRechargePromotionalBannerViewV2.setShimmerHeight(i10, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zPJpxWz() {
        ShimmerFrameLayout shimmerFrameLayout = this.shimmerLayout;
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.mTWLV();
        }
        ShimmerFrameLayout shimmerFrameLayout2 = this.shimmerLayout;
        if (shimmerFrameLayout2 != null) {
            ExtensionsKt.eszJ2B0a(shimmerFrameLayout2);
        }
    }

    public final void dUI84(SanitizedResponseModel sanitizeResponse) {
        zPJpxWz();
        p115dm.LNd998w lNd998w = new p115dm.LNd998w(this.context, this.gaListener, sanitizeResponse.getRvWidgets());
        CJRCustomRecyclerView cJRCustomRecyclerView = this.recyclerView;
        if (cJRCustomRecyclerView != null) {
            cJRCustomRecyclerView.setNestedScrollingEnabled(false);
        }
        CJRCustomRecyclerView cJRCustomRecyclerView2 = this.recyclerView;
        if (cJRCustomRecyclerView2 != null) {
            cJRCustomRecyclerView2.setAdapter(lNd998w);
        }
        CJRCustomRecyclerView cJRCustomRecyclerView3 = this.recyclerView;
        if (cJRCustomRecyclerView3 != null) {
            ExtensionsKt.qLLw0g(cJRCustomRecyclerView3);
        }
        if (!this.isHeaderVisible || lNd998w.getItemCount() <= 0) {
            if (lNd998w.getItemCount() > 0) {
                View view = this.mainView;
                if (view != null) {
                    ExtensionsKt.qLLw0g(view);
                    return;
                }
                return;
            }
            View view2 = this.mainView;
            if (view2 != null) {
                ExtensionsKt.eszJ2B0a(view2);
            }
            ExtensionsKt.eszJ2B0a(this);
            return;
        }
        int i10 = this.titleBgColor;
        if (i10 != -1 && this.titleTextColor != -1) {
            TextView textView = this.headerView;
            if (textView != null) {
                textView.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.context, i10));
            }
            TextView textView2 = this.headerView;
            if (textView2 != null) {
                textView2.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.context, this.titleTextColor));
            }
        }
        TextView textView3 = this.headerView;
        if (textView3 != null) {
            ExtensionsKt.qLLw0g(textView3);
        }
        View view3 = this.mainView;
        if (view3 != null) {
            ExtensionsKt.qLLw0g(view3);
        }
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    @Override // android.view.View
    public final FragmentActivity getContext() {
        return this.context;
    }

    public final String getCurrentCategoryId() {
        return this.categoryId;
    }

    public final AAnYcst getListener() {
        return null;
    }

    public final StringResponseModel getMSFStrResponse() {
        return this.mSFStrResponse;
    }

    public final IJRPaytmDataModel getPSFResponse() {
        return this.pSFResponse;
    }

    public final String getPScreenName() {
        return this.pScreenName;
    }

    public final String getPromotionalUrl() {
        return this.promotionalUrl;
    }

    public final IJRPaytmDataModel getSFResponse() {
        return this.pSFResponse;
    }

    public final int getTitleBgColor() {
        return this.titleBgColor;
    }

    public final int getTitleTextColor() {
        return this.titleTextColor;
    }

    public final Integer getUserId() {
        return this.userId;
    }

    public final String getVerticalId() {
        return this.verticalId;
    }

    public final void osx7Pl0E(String tag, StringResponseModel response, Object hawkEyeModel) {
        String str;
        CJRContext cJRContext;
        CJRContext cJRContext2;
        CJRUser cJRUser;
        try {
            if (response == null) {
                zPJpxWz();
                View view = this.mainView;
                if (view != null) {
                    ExtensionsKt.eszJ2B0a(view);
                    return;
                }
                return;
            }
            String rawResponse = response.getRawResponse();
            HomeResponse homeResponse = (HomeResponse) new Gson().fromJson(rawResponse, HomeResponse.class);
            IJRPaytmDataModel iJRPaytmDataModel = (IJRPaytmDataModel) new Gson().fromJson(rawResponse, CJRHomePageV2.class);
            this.pSFResponse = iJRPaytmDataModel;
            CJRHomePageV2 cJRHomePageV2 = iJRPaytmDataModel instanceof CJRHomePageV2 ? (CJRHomePageV2) iJRPaytmDataModel : null;
            this.userId = (cJRHomePageV2 == null || (cJRContext2 = cJRHomePageV2.cjrContext) == null || (cJRUser = cJRContext2.user) == null) ? null : Integer.valueOf(cJRUser.getUserID());
            this.promotionalBannerGaKey = cJRHomePageV2 != null ? cJRHomePageV2.getGAKey() : null;
            if (cJRHomePageV2 == null || (cJRContext = cJRHomePageV2.cjrContext) == null || (str = cJRContext.mrequestid) == null) {
                str = "";
            }
            this.requestId = str;
            if (homeResponse != null) {
                dUI84(SFInterface.INSTANCE.getSanitizedResponse(homeResponse, false));
            }
        } catch (Exception e10) {
            zPJpxWz();
            e10.getMessage();
            View view2 = this.mainView;
            if (view2 != null) {
                ExtensionsKt.eszJ2B0a(view2);
            }
            if (hawkEyeModel instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) hawkEyeModel;
                String strDUI84 = aAnYcst.dUI84();
                if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                    aAnYcst.jAM6dcNA(e10.getMessage());
                }
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
            }
        }
    }

    public final void rjljd6i() {
        CJRCustomRecyclerView cJRCustomRecyclerView = this.recyclerView;
        if (cJRCustomRecyclerView != null) {
            ExtensionsKt.eszJ2B0a(cJRCustomRecyclerView);
        }
        ShimmerFrameLayout shimmerFrameLayout = this.shimmerLayout;
        if (shimmerFrameLayout != null) {
            ExtensionsKt.qLLw0g(shimmerFrameLayout);
        }
        ShimmerFrameLayout shimmerFrameLayout2 = this.shimmerLayout;
        if (shimmerFrameLayout2 != null) {
            shimmerFrameLayout2.yxejkub();
        }
    }

    public final void setCategoryId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.categoryId = str;
    }

    public final void setMSFStrResponse(StringResponseModel stringResponseModel) {
        this.mSFStrResponse = stringResponseModel;
    }

    public final void setPSFResponse(IJRPaytmDataModel iJRPaytmDataModel) {
        this.pSFResponse = iJRPaytmDataModel;
    }

    public final void setPScreenName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pScreenName = str;
    }

    public final void setPromotionalUrl(String str) {
        this.promotionalUrl = str;
    }

    public final void setScreenNameParams(String screenNameParams) {
        Intrinsics.checkNotNullParameter(screenNameParams, "screenNameParams");
        this.pScreenName = screenNameParams;
    }

    public final void setShimmerHeight(int height, boolean isHeightInPixels) {
        if (this.isEnabledPromoOfferBanners) {
            if (!isHeightInPixels) {
                height = p497q7.Lx1jI.bsO5Vo(height);
            }
            View view = this.mainView;
            CardView cardView = view != null ? (CardView) view.findViewById(net.one97.paytm.recharge.VVpVRy.shimmer_item) : null;
            if (cardView != null) {
                ZQB7k.eszJ2B0a.wtGiK9b(cardView, height);
            }
        }
    }

    public final void setUserId(Integer num) {
        this.userId = num;
    }

    public final void setVerticalID(String pVerticalId) {
        Intrinsics.checkNotNullParameter(pVerticalId, "pVerticalId");
        this.verticalId = pVerticalId;
    }

    public final void setVerticalId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.verticalId = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRBaseRechargePromotionalBannerViewV2(FragmentActivity context, String str, boolean z10, String categoryId, int i10, int i11, String pScreenName, String verticalId, boolean z11, IJRPaytmDataModel iJRPaytmDataModel, boolean z12, AAnYcst aAnYcst) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(pScreenName, "pScreenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.context = context;
        this.promotionalUrl = str;
        this.isHeaderVisible = z10;
        this.categoryId = categoryId;
        this.titleBgColor = i10;
        this.titleTextColor = i11;
        this.pScreenName = pScreenName;
        this.verticalId = verticalId;
        this.isOrientationVertical = z11;
        this.pSFResponse = iJRPaytmDataModel;
        this.isEnabledPromoOfferBanners = z12;
        this.requestId = "";
        setBackgroundColor(-1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (!z12) {
            layoutParams.topMargin = p497q7.Lx1jI.bsO5Vo(5);
        }
        setLayoutParams(layoutParams);
        this.containerLayout = new LinearLayout(context);
        this.containerLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.containerLayout.setOrientation(1);
        this.containerLayout.setDescendantFocusability(393216);
        addView(this.containerLayout);
        View viewInflate = LayoutInflater.from(getContext()).inflate(net.one97.paytm.recharge.SFMiYa.banner_custom_widget_v2, (ViewGroup) null);
        this.mainView = viewInflate;
        LinearLayout linearLayout = viewInflate != null ? (LinearLayout) viewInflate.findViewById(net.one97.paytm.recharge.VVpVRy.container_shimmer_item) : null;
        if (z12) {
            LayoutInflater.from(getContext()).inflate(net.one97.paytm.recharge.SFMiYa.shimmer_lyt_item_store_front_offer_v2, (ViewGroup) linearLayout, true);
        } else {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            int i12 = net.one97.paytm.recharge.SFMiYa.shimmer_lyt_item_store_front_offer;
            layoutInflaterFrom.inflate(i12, (ViewGroup) linearLayout, true);
            LayoutInflater.from(getContext()).inflate(i12, (ViewGroup) linearLayout, true);
            LayoutInflater.from(getContext()).inflate(i12, (ViewGroup) linearLayout, true);
            LayoutInflater.from(getContext()).inflate(i12, (ViewGroup) linearLayout, true);
        }
        View view = this.mainView;
        RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(net.one97.paytm.recharge.VVpVRy.dummy_sticky_header) : null;
        Intrinsics.checkNotNull(recyclerView, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        this.dummyRecyclerView = recyclerView;
        View view2 = this.mainView;
        this.headerView = view2 != null ? (TextView) view2.findViewById(net.one97.paytm.recharge.VVpVRy.txt_title) : null;
        View view3 = this.mainView;
        this.infiniteBorderView = view3 != null ? view3.findViewById(net.one97.paytm.recharge.VVpVRy.infinite_border) : null;
        View view4 = this.mainView;
        this.shimmerLayout = view4 != null ? (ShimmerFrameLayout) view4.findViewById(net.one97.paytm.recharge.VVpVRy.shimmer_lyt) : null;
        View view5 = this.mainView;
        CJRCustomRecyclerView cJRCustomRecyclerView = view5 != null ? (CJRCustomRecyclerView) view5.findViewById(net.one97.paytm.recharge.VVpVRy.home_list) : null;
        this.recyclerView = cJRCustomRecyclerView;
        if (cJRCustomRecyclerView != null) {
            cJRCustomRecyclerView.setLayoutManager(new LinearLayoutManager(context.getBaseContext()));
        }
        if (z12) {
            CJRCustomRecyclerView cJRCustomRecyclerView2 = this.recyclerView;
            ViewGroup.LayoutParams layoutParams2 = cJRCustomRecyclerView2 != null ? cJRCustomRecyclerView2.getLayoutParams() : null;
            RelativeLayout.LayoutParams layoutParams3 = layoutParams2 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams3 != null) {
                layoutParams3.bottomMargin = p497q7.Lx1jI.bsO5Vo(-20);
            }
            CJRCustomRecyclerView cJRCustomRecyclerView3 = this.recyclerView;
            if (cJRCustomRecyclerView3 != null) {
                cJRCustomRecyclerView3.setLayoutParams(layoutParams3);
            }
        }
        View view6 = this.mainView;
        if (view6 != null) {
            view6.setContentDescription(getResources().getString(net.one97.paytm.recharge.Gyx10a.sf_offers));
        }
        this.containerLayout.addView(this.mainView);
        rjljd6i();
        this.gaListener = new MY3jR();
        StringResponseModel stringResponseModel = this.mSFStrResponse;
        if (stringResponseModel == null) {
            ivfTYNl();
        } else {
            osx7Pl0E("", stringResponseModel, p481pm.AAnYcst.eszJ2B0a.rtsRj());
        }
    }
}
