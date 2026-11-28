package p354lg;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewpager.widget.MY3jR;
import com.paytm.utility.imagelib.VVpVRy;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.fragment.EY5bX;
import net.one97.paytm.oauth.fragment.Qq2TyU2J;
import net.one97.paytm.oauth.utils.OAuthUtils;
import p261ig.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst extends MY3jR {
    public final Context gmzPK;
    public final EY5bX njNibPNp;
    public final ArrayList vo5p9AUA;

    public AAnYcst(EY5bX dialogFragment, ArrayList dataList) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.njNibPNp = dialogFragment;
        this.vo5p9AUA = dataList;
        Context context = dialogFragment.getContext();
        Intrinsics.checkNotNull(context);
        this.gmzPK = context;
    }

    public static final void osx7Pl0E(AAnYcst aAnYcst, Qq2TyU2J qq2TyU2J, View view) {
        OauthModule.uTIfLNK0().invokeCustomFlow(aAnYcst.gmzPK, OAuthUtils.mTWLV("LOGIN_SIGNUP", qq2TyU2J.eszJ2B0a()));
        EY5bX eY5bX = aAnYcst.njNibPNp;
        if (eY5bX != null) {
            eY5bX.oBgel(true);
        }
        EY5bX eY5bX2 = aAnYcst.njNibPNp;
        if (eY5bX2 != null) {
            eY5bX2.dismissAllowingStateLoss();
        }
    }

    @Override // androidx.viewpager.widget.MY3jR
    public void destroyItem(ViewGroup container, int i10, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        container.removeView((ImageView) object);
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getCount() {
        return this.vo5p9AUA.size();
    }

    @Override // androidx.viewpager.widget.MY3jR
    public int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public Object instantiateItem(ViewGroup container, int i10) {
        Intrinsics.checkNotNullParameter(container, "container");
        AppCompatImageView appCompatImageView = new AppCompatImageView(container.getContext());
        Object obj = this.vo5p9AUA.get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        final Qq2TyU2J qq2TyU2J = (Qq2TyU2J) obj;
        if (TextUtils.isEmpty(qq2TyU2J.aXYSYCVY())) {
            appCompatImageView.setImageResource(qq2TyU2J.eLbhX59K());
            appCompatImageView.setOnClickListener(null);
        } else {
            VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(VVpVRy.dhljW.eszJ2B0a(this.gmzPK), qq2TyU2J.aXYSYCVY(), null, 2, null).pv6OM(this.gmzPK.getResources().getDimensionPixelSize(SFMiYa.dimen_320dp), this.gmzPK.getResources().getDimensionPixelSize(SFMiYa.dimen_190dp)), appCompatImageView, null, 2, null);
            if (!TextUtils.isEmpty(qq2TyU2J.eszJ2B0a())) {
                appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: lg.MY3jR
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        AAnYcst.osx7Pl0E(this.njNibPNp, qq2TyU2J, view);
                    }
                });
            }
        }
        container.addView(appCompatImageView, new ViewGroup.LayoutParams(-2, -2));
        return appCompatImageView;
    }

    @Override // androidx.viewpager.widget.MY3jR
    public boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == ((ImageView) object);
    }
}
