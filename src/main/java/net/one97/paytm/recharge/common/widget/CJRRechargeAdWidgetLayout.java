package net.one97.paytm.recharge.common.widget;

import Ll.N1vNRFSd;
import Ml.JQAVH;
import Qa.VI3TfJlk;
import android.content.Context;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.UjGBKKw;
import androidx.viewpager.widget.ViewPager;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.shopping.CJRContext;
import net.one97.paytm.common.entity.shopping.CJRHomePageDetailV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageLayoutV2;
import net.one97.paytm.common.entity.shopping.CJRHomePageV2;
import net.one97.paytm.common.widgets.CirclePageIndicator;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.common.widget.CJRRechargeAdWidgetLayout;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ViewHolderFactory;
import p014ab.MY3jR;
import p176fn.XDu.zkhTrzmEWKTQ;
import p497q7.Bv3FS;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0002[\\B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00150\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ=\u0010#\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00192\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b#\u0010$J)\u0010%\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\f2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\f2\u0006\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u0010\u000eJ\u0017\u00102\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u001e2\b\u0010.\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b4\u00105R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b<\u0010;\u001a\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010Q\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010PR\u0018\u0010T\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u001e\u0010Y\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010X¨\u0006]"}, d2 = {"Lnet/one97/paytm/recharge/common/widget/CJRRechargeAdWidgetLayout;", "Landroid/widget/FrameLayout;", "LMl/JQAVH;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "fm", "", "requestedUrl", "gaScreenName", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Ljava/lang/String;)V", "", "qLLw0g", "()V", "yxejkub", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageLayoutV2;", "pageLayout", "osx7Pl0E", "(Lnet/one97/paytm/common/entity/shopping/CJRHomePageLayoutV2;)Ljava/lang/String;", "Ljava/util/HashMap;", "", "dUI84", "(Lnet/one97/paytm/common/entity/shopping/CJRHomePageLayoutV2;)Ljava/util/HashMap;", Item.KEY_TAG, "Lcom/paytm/network/model/IJRPaytmDataModel;", "dataModel", "hawkEyeModel", "sisiEl", "(Ljava/lang/String;Lcom/paytm/network/model/IJRPaytmDataModel;Ljava/lang/Object;)V", "", "statusCode", "ijrPaytmDataModel", "Lcom/paytm/network/model/NetworkCustomError;", "networkCustomError", "pz7TsV", "(Ljava/lang/String;ILcom/paytm/network/model/IJRPaytmDataModel;Lcom/paytm/network/model/NetworkCustomError;Ljava/lang/Object;)V", "q1ORKN", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "ivfTYNl", "(Ljava/lang/String;)Ljava/lang/String;", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;", "widgetData", "mTWLV", "(Lnet/one97/paytm/common/entity/shopping/CJRHomePageV2;)V", "position", SFMiYa.EXTRA_LAYOUT_TYPE, "uYRSwDm", "(ILjava/lang/String;)V", "zPJpxWz", "rjljd6i", "(Ljava/lang/String;)V", "oZ7qYn", "(Ljava/lang/String;)I", "njNibPNp", "Landroidx/fragment/app/FragmentManager;", "getFm", "()Landroidx/fragment/app/FragmentManager;", "vo5p9AUA", "Ljava/lang/String;", "gmzPK", "getGaScreenName", "()Ljava/lang/String;", "Landroid/view/View;", "zYD7SXW6", "Landroid/view/View;", "mMainView", "Landroidx/viewpager/widget/ViewPager;", "xINpNt2d", "Landroidx/viewpager/widget/ViewPager;", "mViewPager", "Lnet/one97/paytm/common/widgets/CirclePageIndicator;", "fdmP9GD", "Lnet/one97/paytm/common/widgets/CirclePageIndicator;", "mIndicator", "Landroidx/constraintlayout/widget/ConstraintLayout;", "vskcqLTQ", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mContainerLyt", "", "Ljava/lang/Boolean;", "mIsroundedCorner", "dNE3s", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageLayoutV2;", "adWidgetPage", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", "i2VlO", "Ljava/util/ArrayList;", "pageItems", "zigsCJW", "MY3jR", "AAnYcst", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRRechargeAdWidgetLayout extends FrameLayout implements JQAVH {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public CJRHomePageLayoutV2 adWidgetPage;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public CirclePageIndicator mIndicator;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final String gaScreenName;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public ArrayList pageItems;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final FragmentManager fm;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Boolean mIsroundedCorner;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String requestedUrl;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public ConstraintLayout mContainerLyt;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public ViewPager mViewPager;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public View mMainView;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends UjGBKKw {
        public final String gmzPK;
        public final ArrayList njNibPNp;
        public final int vo5p9AUA;
        public final /* synthetic */ CJRRechargeAdWidgetLayout xINpNt2d;
        public final boolean zYD7SXW6;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(CJRRechargeAdWidgetLayout cJRRechargeAdWidgetLayout, FragmentManager fm2, ArrayList pageItemList, int i10, String requestID, boolean z10) {
            super(fm2);
            Intrinsics.checkNotNullParameter(fm2, "fm");
            Intrinsics.checkNotNullParameter(pageItemList, "pageItemList");
            Intrinsics.checkNotNullParameter(requestID, "requestID");
            this.xINpNt2d = cJRRechargeAdWidgetLayout;
            this.njNibPNp = pageItemList;
            this.vo5p9AUA = i10;
            this.gmzPK = requestID;
            this.zYD7SXW6 = z10;
        }

        @Override // androidx.viewpager.widget.MY3jR
        public int getCount() {
            return this.njNibPNp.size();
        }

        @Override // androidx.fragment.app.UjGBKKw
        public Fragment getItem(int i10) {
            Object obj = this.njNibPNp.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) obj;
            CJRHomePageLayoutV2 cJRHomePageLayoutV2 = this.xINpNt2d.adWidgetPage;
            cJRHomePageItem.setParentName(cJRHomePageLayoutV2 != null ? cJRHomePageLayoutV2.getName() : null);
            CJRHomePageLayoutV2 cJRHomePageLayoutV3 = this.xINpNt2d.adWidgetPage;
            cJRHomePageItem.setParentItem(cJRHomePageLayoutV3 != null ? cJRHomePageLayoutV3.getName() : null);
            CJRHomePageLayoutV2 cJRHomePageLayoutV4 = this.xINpNt2d.adWidgetPage;
            cJRHomePageItem.setLayoutType(cJRHomePageLayoutV4 != null ? cJRHomePageLayoutV4.getLayout() : null);
            cJRHomePageItem.setWidgetPosition(i10);
            CJRRechargeAdWidgetLayout cJRRechargeAdWidgetLayout = this.xINpNt2d;
            cJRHomePageItem.setmContainerInstanceID(cJRRechargeAdWidgetLayout.osx7Pl0E(cJRRechargeAdWidgetLayout.adWidgetPage));
            CJRRechargeAdWidgetLayout cJRRechargeAdWidgetLayout2 = this.xINpNt2d;
            cJRHomePageItem.setSourceInfo(cJRRechargeAdWidgetLayout2.dUI84(cJRRechargeAdWidgetLayout2.adWidgetPage));
            N1vNRFSd.Companion companion = N1vNRFSd.INSTANCE;
            Object obj2 = this.njNibPNp.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            return companion.eszJ2B0a((CJRHomePageItem) obj2, this.vo5p9AUA, this.gmzPK, i10, this.zYD7SXW6, this.xINpNt2d.getGaScreenName());
        }

        @Override // androidx.fragment.app.UjGBKKw, androidx.viewpager.widget.MY3jR
        public void restoreState(Parcelable parcelable, ClassLoader classLoader) {
            try {
                super.restoreState(parcelable, classLoader);
            } catch (Exception e10) {
                CJRRechargeUtilities.INSTANCE.debugLogExceptions(e10);
            }
        }

        @Override // androidx.fragment.app.UjGBKKw, androidx.viewpager.widget.MY3jR
        public Parcelable saveState() {
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRRechargeAdWidgetLayout(Context context, FragmentManager fm2, String requestedUrl, String gaScreenName) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(requestedUrl, "requestedUrl");
        Intrinsics.checkNotNullParameter(gaScreenName, "gaScreenName");
        this.fm = fm2;
        this.requestedUrl = requestedUrl;
        this.gaScreenName = gaScreenName;
        this.mIsroundedCorner = Boolean.FALSE;
        qLLw0g();
    }

    private final void qLLw0g() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(net.one97.paytm.recharge.SFMiYa.layout_recharge_ads_widget, (ViewGroup) this, true);
        this.mMainView = viewInflate;
        this.mViewPager = viewInflate != null ? (ViewPager) viewInflate.findViewById(VVpVRy.viewPager) : null;
        View view = this.mMainView;
        this.mIndicator = view != null ? (CirclePageIndicator) view.findViewById(VVpVRy.view_page_indicator) : null;
        View view2 = this.mMainView;
        this.mContainerLyt = view2 != null ? (ConstraintLayout) view2.findViewById(VVpVRy.container_lyt) : null;
        if (TextUtils.isEmpty(this.requestedUrl)) {
            setVisibility(8);
            return;
        }
        p451om.AAnYcst aAnYcstRtsRj = p481pm.AAnYcst.eszJ2B0a.rtsRj();
        aAnYcstRtsRj.rtsRj(p451om.N1vNRFSd.UNDEFINED);
        p451om.LNd998w lNd998wRjljd6i = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i != null) {
            lNd998wRjljd6i.q1ORKN("UNDEFINED");
        }
        p451om.LNd998w lNd998wRjljd6i2 = aAnYcstRtsRj.rjljd6i();
        if (lNd998wRjljd6i2 != null) {
            lNd998wRjljd6i2.zPJpxWz("STOREFRONT_ADS_WIDGET");
        }
        q1ORKN("fetch_ads_widget_api", this.requestedUrl, aAnYcstRtsRj);
    }

    public static final void uTIfLNK0(String str, CJRRechargeAdWidgetLayout cJRRechargeAdWidgetLayout, Object obj, String str2, Qa.VVpVRy emitter) {
        p451om.LNd998w lNd998wRjljd6i;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (emitter.isDisposed()) {
            return;
        }
        String strIvfTYNl = cJRRechargeAdWidgetLayout.ivfTYNl(str);
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        Context context = cJRRechargeAdWidgetLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String storeFrontAdApiBody = cJRRechargeUtilities.getStoreFrontAdApiBody(context);
        HashMap map = new HashMap();
        String strMdZSo = Lx1jI.mdZSo(cJRRechargeAdWidgetLayout.getContext());
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(cJRRechargeAdWidgetLayout.getContext());
        if (!TextUtils.isEmpty(strMdZSo) && Lx1jI.ywA25jds(cJRRechargeAdWidgetLayout.getContext())) {
            map.put("user_id", strMdZSo);
        }
        if (!TextUtils.isEmpty(strZDWsfFRp)) {
            map.put("sso_token", strZDWsfFRp);
        }
        if ((obj instanceof p451om.AAnYcst) && (lNd998wRjljd6i = ((p451om.AAnYcst) obj).rjljd6i()) != null) {
            lNd998wRjljd6i.mTWLV(storeFrontAdApiBody);
        }
        Nl.LNd998w.zDWsfFRp(cJRRechargeAdWidgetLayout.getContext()).eszJ2B0a(new Nl.RFQ3AA8(str2, strIvfTYNl, cJRRechargeAdWidgetLayout, new CJRHomePageV2(), null, map, storeFrontAdApiBody, obj));
    }

    public final HashMap dUI84(CJRHomePageLayoutV2 pageLayout) {
        HashMap map = new HashMap();
        if (pageLayout != null && pageLayout.getDatasources() != null && pageLayout.getDatasources().size() > 0) {
            String str = pageLayout.getDatasources().get(0).getmContainerInstanceID();
            if (str == null) {
                str = "";
            }
            map.put(SFMiYa.SOURCE_CONTAINER_INSTANCE_ID_KEY, str);
            String str2 = pageLayout.getDatasources().get(0).getmContainerID();
            map.put(SFMiYa.SOURCE_CONTAINER_ID_KEY, str2 != null ? str2 : "");
        }
        return map;
    }

    public final FragmentManager getFm() {
        return this.fm;
    }

    public final String getGaScreenName() {
        return this.gaScreenName;
    }

    public final String ivfTYNl(String requestedUrl) {
        return requestedUrl + Bv3FS.eLbhX59K(getContext(), false) + "&device=android&resolution=" + Lx1jI.uTIfLNK0(getContext());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int oZ7qYn(String layoutType) {
        if (layoutType == null) {
            return -1;
        }
        switch (layoutType.hashCode()) {
            case -1010852669:
                if (layoutType.equals("new-h1-banner")) {
                    return net.one97.paytm.recharge.SFMiYa.layout_type_new_h1_banner;
                }
                return -1;
            case 326236211:
                if (layoutType.equals("new-thin-banner")) {
                    return net.one97.paytm.recharge.SFMiYa.layout_type_new_thin_banner;
                }
                return -1;
            case 388274352:
                if (layoutType.equals(ViewHolderFactory.TYPE_H1_BANNER)) {
                    return net.one97.paytm.recharge.SFMiYa.layout_type_h1_banner;
                }
                return -1;
            case 562539744:
                if (layoutType.equals("thin-banner")) {
                    return net.one97.paytm.recharge.SFMiYa.layout_type_thin_banner;
                }
                return -1;
            default:
                return -1;
        }
    }

    public final String osx7Pl0E(CJRHomePageLayoutV2 pageLayout) {
        String str;
        return (pageLayout == null || pageLayout.getDatasources() == null || pageLayout.getDatasources().size() <= 0 || (str = pageLayout.getDatasources().get(0).getmContainerInstanceID()) == null) ? "" : str;
    }

    @Override // Ml.JQAVH
    public void pz7TsV(String tag, int statusCode, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(tag, "fetch_ads_widget_api")) {
            zPJpxWz();
            if (hawkEyeModel instanceof p451om.AAnYcst) {
                p451om.AAnYcst aAnYcst = (p451om.AAnYcst) hawkEyeModel;
                String strDUI84 = aAnYcst.dUI84();
                if (strDUI84 == null || StringsKt.isBlank(strDUI84)) {
                    aAnYcst.jAM6dcNA("error while showing STOREFRONT_ADS_WIDGET");
                }
                ZQB7k.eszJ2B0a.eTQUrp(aAnYcst);
            }
        }
    }

    public final void q1ORKN(final String tag, final String requestedUrl, final Object hawkEyeModel) {
        if (Lx1jI.eGN7m5(getContext())) {
            Qa.Bv3FS.eLbhX59K(new Qa.SFMiYa() { // from class: Ol.MY3jR
                @Override // Qa.SFMiYa
                public final void eszJ2B0a(Qa.VVpVRy vVpVRy) {
                    CJRRechargeAdWidgetLayout.uTIfLNK0(requestedUrl, this, hawkEyeModel, tag, vVpVRy);
                }
            }).oyaOvpOs(MY3jR.zDWsfFRp()).q1ORKN(Pa.AAnYcst.zDWsfFRp()).eszJ2B0a(new RFQ3AA8());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0094  */
    public final void rjljd6i(String layoutType) {
        if (this.mViewPager == null) {
            return;
        }
        int iBsO5Vo = Lx1jI.bsO5Vo(12);
        ViewPager viewPager = this.mViewPager;
        Intrinsics.checkNotNull(viewPager);
        viewPager.setPageMargin(iBsO5Vo);
        androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
        rfq3aa8.mTWLV(this.mContainerLyt);
        switch (layoutType) {
            case "new-h1-banner":
                ViewPager viewPager2 = this.mViewPager;
                Intrinsics.checkNotNull(viewPager2);
                rfq3aa8.gOqrBax(viewPager2.getId(), "16:9");
                break;
            case "new-thin-banner":
                ViewPager viewPager3 = this.mViewPager;
                Intrinsics.checkNotNull(viewPager3);
                rfq3aa8.gOqrBax(viewPager3.getId(), "3:1");
                break;
            case "h1-banner":
                ViewPager viewPager4 = this.mViewPager;
                Intrinsics.checkNotNull(viewPager4);
                rfq3aa8.gOqrBax(viewPager4.getId(), "5:3");
                break;
            case "thin-banner":
                ViewPager viewPager5 = this.mViewPager;
                Intrinsics.checkNotNull(viewPager5);
                rfq3aa8.gOqrBax(viewPager5.getId(), "360:101");
                ViewPager viewPager6 = this.mViewPager;
                Intrinsics.checkNotNull(viewPager6);
                rfq3aa8.akPTh9t(viewPager6.getId(), 6, iBsO5Vo);
                ViewPager viewPager7 = this.mViewPager;
                Intrinsics.checkNotNull(viewPager7);
                rfq3aa8.akPTh9t(viewPager7.getId(), 7, iBsO5Vo);
                this.mIsroundedCorner = Boolean.TRUE;
                break;
            default:
                setVisibility(8);
                break;
        }
        rfq3aa8.rjljd6i(this.mContainerLyt);
    }

    @Override // Ml.JQAVH
    public void sisiEl(String tag, IJRPaytmDataModel dataModel, Object hawkEyeModel) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(tag, "fetch_ads_widget_api")) {
            p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
            aAnYcst.dUI84("AdsWidget api response received");
            if (getContext() != null && !this.fm.tV9jQB5()) {
                Intrinsics.checkNotNull(dataModel, "null cannot be cast to non-null type net.one97.paytm.common.entity.shopping.CJRHomePageV2");
                mTWLV((CJRHomePageV2) dataModel);
                return;
            }
            boolean z10 = getContext() == null;
            aAnYcst.dUI84("AdsWidget api response received : Context isNULL " + z10 + " | FM-Destroyed is " + this.fm.tV9jQB5());
        }
    }

    public final void uYRSwDm(int position, String layoutType) {
        try {
            ArrayList arrayList = this.pageItems;
            Intrinsics.checkNotNull(arrayList);
            Object obj = arrayList.get(position);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) obj;
            if (cJRHomePageItem.isItemViewed()) {
                return;
            }
            CJRRechargeUtilities.INSTANCE.debugLog("AdsWidget: isVisible");
            Ql.AAnYcst aAnYcst = Ql.AAnYcst.eszJ2B0a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            aAnYcst.oZ7qYn(cJRHomePageItem, position, "", "", context, this.gaScreenName, layoutType);
            cJRHomePageItem.setItemViewed();
        } catch (Throwable unused) {
        }
    }

    public final void yxejkub() {
        String layout;
        ViewPager viewPager = this.mViewPager;
        int currentItem = viewPager != null ? viewPager.getCurrentItem() : 0;
        CJRHomePageLayoutV2 cJRHomePageLayoutV2 = this.adWidgetPage;
        if (cJRHomePageLayoutV2 == null || (layout = cJRHomePageLayoutV2.getLayout()) == null) {
            layout = "";
        }
        uYRSwDm(currentItem, layout);
    }

    public final void zPJpxWz() {
        ConstraintLayout constraintLayout = this.mContainerLyt;
        if (constraintLayout != null) {
            ExtensionsKt.eszJ2B0a(constraintLayout);
        }
    }

    public final void mTWLV(CJRHomePageV2 widgetData) {
        String str;
        CJRContext cJRContext = widgetData.cjrContext;
        if (cJRContext == null || (str = cJRContext.mrequestid) == null) {
            str = zkhTrzmEWKTQ.JOLPQzeqUoBM;
        }
        String str2 = str;
        ArrayList<CJRHomePageDetailV2> arrayList = widgetData.mPage;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList<CJRHomePageLayoutV2> homePageLayoutList = arrayList.get(0).getHomePageLayoutList();
            if (homePageLayoutList != null && !homePageLayoutList.isEmpty()) {
                this.adWidgetPage = homePageLayoutList.get(0);
                String layout = homePageLayoutList.get(0).getLayout();
                Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
                rjljd6i(layout);
                int iOZ7qYn = oZ7qYn(homePageLayoutList.get(0).getLayout());
                if (iOZ7qYn != -1) {
                    ArrayList<CJRHomePageItem> homePageItemList = homePageLayoutList.get(0).getHomePageItemList();
                    this.pageItems = homePageItemList;
                    FragmentManager fragmentManager = this.fm;
                    Intrinsics.checkNotNull(homePageItemList);
                    Boolean bool = this.mIsroundedCorner;
                    AAnYcst aAnYcst = new AAnYcst(this, fragmentManager, homePageItemList, iOZ7qYn, str2, bool != null ? bool.booleanValue() : false);
                    ViewPager viewPager = this.mViewPager;
                    if (viewPager != null) {
                        viewPager.setAdapter(aAnYcst);
                    }
                    ArrayList arrayList2 = this.pageItems;
                    Intrinsics.checkNotNull(arrayList2);
                    if (arrayList2.size() > 1) {
                        CirclePageIndicator circlePageIndicator = this.mIndicator;
                        if (circlePageIndicator != null) {
                            ExtensionsKt.qLLw0g(circlePageIndicator);
                        }
                    } else {
                        CirclePageIndicator circlePageIndicator2 = this.mIndicator;
                        if (circlePageIndicator2 != null) {
                            ExtensionsKt.eszJ2B0a(circlePageIndicator2);
                        }
                    }
                    CirclePageIndicator circlePageIndicator3 = this.mIndicator;
                    if (circlePageIndicator3 != null) {
                        circlePageIndicator3.setViewPager(this.mViewPager);
                    }
                    CirclePageIndicator circlePageIndicator4 = this.mIndicator;
                    if (circlePageIndicator4 != null) {
                        circlePageIndicator4.setOnPageChangeListener(new LNd998w(homePageLayoutList));
                    }
                    ConstraintLayout constraintLayout = this.mContainerLyt;
                    if (constraintLayout != null) {
                        ExtensionsKt.qLLw0g(constraintLayout);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements VI3TfJlk {
        public RFQ3AA8() {
        }

        @Override // Qa.VI3TfJlk
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onNext(CJRHomePageV2 t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
        }

        @Override // Qa.VI3TfJlk
        public void onError(Throwable e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            CJRRechargeAdWidgetLayout.this.zPJpxWz();
        }

        @Override // Qa.VI3TfJlk
        public void onSubscribe(Ra.RFQ3AA8 d10) {
            Intrinsics.checkNotNullParameter(d10, "d");
        }

        @Override // Qa.VI3TfJlk
        public void onComplete() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements ViewPager.HicDZW {
        public final /* synthetic */ ArrayList vo5p9AUA;

        public LNd998w(ArrayList arrayList) {
            this.vo5p9AUA = arrayList;
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageSelected(int i10) {
            CJRRechargeAdWidgetLayout cJRRechargeAdWidgetLayout = CJRRechargeAdWidgetLayout.this;
            String layout = ((CJRHomePageLayoutV2) this.vo5p9AUA.get(0)).getLayout();
            Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
            cJRRechargeAdWidgetLayout.uYRSwDm(i10, layout);
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrolled(int i10, float f10, int i11) {
        }
    }
}
