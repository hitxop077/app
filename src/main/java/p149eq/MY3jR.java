package p149eq;

import Kc.LNd998w;
import Mp.XbU7b;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.CircularImageView;
import net.one97.paytm.vipcashback.utils.CommonMethods;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class MY3jR {
    public final Context eszJ2B0a;

    public MY3jR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public final void aXYSYCVY(CircularImageView ivBg, CircularImageView ivIcon, p411nc.MY3jR campaign) {
        Intrinsics.checkNotNullParameter(ivBg, "ivBg");
        Intrinsics.checkNotNullParameter(ivIcon, "ivIcon");
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        if (eszJ2B0a(campaign.getOffusTransaction())) {
            ViewGroup.LayoutParams layoutParams = ivIcon.getLayoutParams();
            Resources resources = this.eszJ2B0a.getResources();
            int i10 = LNd998w.dimen_48dp;
            layoutParams.width = resources.getDimensionPixelSize(i10);
            layoutParams.height = this.eszJ2B0a.getResources().getDimensionPixelSize(i10);
            ivIcon.setLayoutParams(layoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = ivIcon.getLayoutParams();
            Resources resources2 = this.eszJ2B0a.getResources();
            int i11 = LNd998w.dimen_60dp;
            layoutParams2.width = resources2.getDimensionPixelSize(i11);
            layoutParams2.height = this.eszJ2B0a.getResources().getDimensionPixelSize(i11);
            ivIcon.setLayoutParams(layoutParams2);
        }
        if (!eszJ2B0a(campaign.getOffusTransaction()) || TextUtils.isEmpty(campaign.getBackgroundImageUrl())) {
            ivBg.setVisibility(8);
        } else {
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this.eszJ2B0a), campaign.getBackgroundImageUrl(), null, 2, null).aB0u11(Integer.valueOf(XbU7b.cashback_bg_place_holder)).pv6OM(ivBg.getLayoutParams().height, ivBg.getLayoutParams().width), ivBg, null, 2, null);
            ivBg.setVisibility(0);
        }
        if (!TextUtils.isEmpty(campaign.getNewOffersImageUrl())) {
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this.eszJ2B0a), campaign.getNewOffersImageUrl(), null, 2, null).aB0u11(Integer.valueOf(XbU7b.cashback_icon_holder)).pv6OM(ivIcon.getLayoutParams().height, ivIcon.getLayoutParams().width), ivIcon, null, 2, null);
            return;
        }
        CommonMethods.Companion companion = CommonMethods.eszJ2B0a;
        Resources resources3 = this.eszJ2B0a.getResources();
        Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
        ivIcon.setImageBitmap(companion.nyeBEo(resources3, XbU7b.cashback_icon_holder, ivIcon.getLayoutParams().width, ivIcon.getLayoutParams().height));
    }

    public final boolean eszJ2B0a(Boolean bool) {
        return bool != null && bool.booleanValue();
    }
}
