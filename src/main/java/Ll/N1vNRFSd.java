package Ll;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.paytm.ads.GU39Hcg;
import com.paytm.ads.PaytmAdView;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJRHomePageLayoutV2;
import net.one97.paytm.recharge.Lx1jI;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.ExtensionsKt;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 &2\u00020\u0001:\u0002'(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0010\u0010\u001c\u001a\f\u0018\u00010\u0019R\u00060\u001aR\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\"\u0010\u0016R\u0018\u0010%\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006)"}, d2 = {"LLl/N1vNRFSd;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", TooltipItemAddressModel.TYPE_ITEM, "", "position", "k1LND7E1", "(Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;I)V", "Lcom/paytm/ads/PaytmAdView;", "adView", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageLayoutV2$Displaymetadata$Metadata;", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageLayoutV2$Displaymetadata;", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageLayoutV2;", "mmetadata", "", "newadid", "catQJwg", "(Lcom/paytm/ads/PaytmAdView;Lnet/one97/paytm/common/entity/shopping/CJRHomePageLayoutV2$Displaymetadata$Metadata;Ljava/lang/String;)V", "pageItem", "fNlKEW8", "njNibPNp", "Ljava/lang/String;", "gaScreenName", "vo5p9AUA", "MY3jR", "AAnYcst", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class N1vNRFSd extends Fragment {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String gaScreenName;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends PaytmAdView.AAnYcst {
        public final /* synthetic */ N1vNRFSd gmzPK;
        public final CJRHomePageItem njNibPNp;
        public final int vo5p9AUA;

        public AAnYcst(N1vNRFSd n1vNRFSd, CJRHomePageItem pageItem, int i10) {
            Intrinsics.checkNotNullParameter(pageItem, "pageItem");
            this.gmzPK = n1vNRFSd;
            this.njNibPNp = pageItem;
            this.vo5p9AUA = i10;
        }

        @Override // com.paytm.ads.PaytmAdView.AAnYcst
        public void eszJ2B0a(View view) {
            this.gmzPK.fNlKEW8(this.njNibPNp, this.vo5p9AUA);
        }
    }

    /* JADX INFO: renamed from: Ll.N1vNRFSd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a(CJRHomePageItem pageItem, int i10, String requestId, int i11, boolean z10, String gaScreenName) {
            Intrinsics.checkNotNullParameter(pageItem, "pageItem");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(gaScreenName, "gaScreenName");
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            Bundle bundle = new Bundle();
            bundle.putSerializable(TooltipItemAddressModel.TYPE_ITEM, pageItem);
            bundle.putInt("layoutId", i10);
            bundle.putString("requestId", requestId);
            bundle.putInt("position", i11);
            bundle.putBoolean("roundedCorner", z10);
            bundle.putString("gaScreenName", gaScreenName);
            n1vNRFSd.setArguments(bundle);
            return n1vNRFSd;
        }

        public Companion() {
        }
    }

    public final void catQJwg(PaytmAdView adView, CJRHomePageLayoutV2.Displaymetadata.Metadata mmetadata, String newadid) {
        if (mmetadata == null) {
            return;
        }
        try {
            adView.n84TFkA9(new GU39Hcg(mmetadata.getVendor_key(), mmetadata.getVerification_parameters(), mmetadata.getJavascript_resource_url())).rtsRj(newadid).oyaOvpOs(mmetadata.getImpression_pixel1()).oyaOvpOs(mmetadata.getImpression_pixel2()).oyaOvpOs(mmetadata.getImpression_pixel3());
        } catch (Exception unused) {
        }
    }

    public final void fNlKEW8(CJRHomePageItem pageItem, int position) {
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        cJRRechargeUtilities.loadPage(context, pageItem.getURLType(), pageItem, "rechAdClp", position, null, false, "rechAdClp");
        k1LND7E1(pageItem, position);
    }

    public final void k1LND7E1(CJRHomePageItem item, int position) {
        try {
            Ql.AAnYcst aAnYcst = Ql.AAnYcst.eszJ2B0a;
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            String str = this.gaScreenName;
            if (str == null) {
                str = "";
            }
            aAnYcst.uTIfLNK0(item, context, position, "", str + "/");
        } catch (Throwable unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        Integer numValueOf = arguments != null ? Integer.valueOf(arguments.getInt("layoutId")) : null;
        Intrinsics.checkNotNull(numValueOf);
        return inflater.inflate(numValueOf.intValue(), container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) throws Exception {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        PaytmAdView paytmAdView = (PaytmAdView) view.findViewById(VVpVRy.paytmAdView);
        Bundle arguments = getArguments();
        String str = null;
        Serializable serializable = arguments != null ? arguments.getSerializable(TooltipItemAddressModel.TYPE_ITEM) : null;
        CJRHomePageItem cJRHomePageItem = serializable instanceof CJRHomePageItem ? (CJRHomePageItem) serializable : null;
        if (cJRHomePageItem == null) {
            return;
        }
        Bundle arguments2 = getArguments();
        int i10 = arguments2 != null ? arguments2.getInt("position") : -1;
        Bundle arguments3 = getArguments();
        boolean z10 = arguments3 != null ? arguments3.getBoolean("roundedCorner") : false;
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string = arguments4.getString("gaScreenName")) == null) {
            string = "";
        }
        this.gaScreenName = string;
        if (cJRHomePageItem.getDisplaymetadata() != null && cJRHomePageItem.getDisplaymetadata().getMmetadata() != null) {
            Bundle arguments5 = getArguments();
            String string2 = arguments5 != null ? arguments5.getString("requestId") : null;
            if (!TextUtils.isEmpty(string2)) {
                str = string2 + " + " + cJRHomePageItem.getItemID();
            }
            if (!TextUtils.isEmpty(str)) {
                Intrinsics.checkNotNull(paytmAdView);
                CJRHomePageLayoutV2.Displaymetadata.Metadata mmetadata = cJRHomePageItem.getDisplaymetadata().getMmetadata();
                Intrinsics.checkNotNull(str);
                catQJwg(paytmAdView, mmetadata, str);
            }
        }
        if (z10) {
            if (paytmAdView != null) {
                String imageUrl = cJRHomePageItem.getImageUrl();
                Intrinsics.checkNotNullExpressionValue(imageUrl, "getImageUrl(...)");
                ExtensionsKt.oZ7qYn(paytmAdView, imageUrl, (int) getResources().getDimension(Lx1jI.dimen_6dp), 0, z7.RFQ3AA8.MY3jR.ALL);
            }
        } else if (paytmAdView != null) {
            String imageUrl2 = cJRHomePageItem.getImageUrl();
            Intrinsics.checkNotNullExpressionValue(imageUrl2, "getImageUrl(...)");
            ExtensionsKt.eLbhX59K(paytmAdView, imageUrl2);
        }
        if (i10 != -1) {
            paytmAdView.setOnClickListener(new AAnYcst(this, cJRHomePageItem, i10));
        }
    }
}
