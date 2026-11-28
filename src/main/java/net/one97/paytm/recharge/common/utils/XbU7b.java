package net.one97.paytm.recharge.common.utils;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class XbU7b implements p777zl.N1vNRFSd {
    public FragmentManager aXYSYCVY;
    public int dUI84;
    public MY3jR eLbhX59K;
    public Activity eszJ2B0a;
    public Long ivfTYNl;
    public BottomSheetBehavior.W7Cnq5 oZ7qYn;
    public View.OnClickListener osx7Pl0E;
    public String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends BottomSheetBehavior.W7Cnq5 {
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onSlide(View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.W7Cnq5
        public void onStateChanged(View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void aXYSYCVY();

        void eLbhX59K();

        void eszJ2B0a();

        void zDWsfFRp();
    }

    public XbU7b(Activity context, String rechargeNumber, FragmentManager childManager, Long l10, MY3jR listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeNumber, "rechargeNumber");
        Intrinsics.checkNotNullParameter(childManager, "childManager");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eszJ2B0a = context;
        this.aXYSYCVY = childManager;
        this.eLbhX59K = listener;
        this.zDWsfFRp = rechargeNumber;
        this.ivfTYNl = l10;
        this.dUI84 = -1;
        p777zl.RFQ3AA8 rfq3aa8AXYSYCVY = p777zl.RFQ3AA8.fdmP9GD.aXYSYCVY(context, this);
        if (rfq3aa8AXYSYCVY != null) {
            rfq3aa8AXYSYCVY.ivfTYNl("check_subscription", rechargeNumber, p481pm.AAnYcst.eszJ2B0a.rtsRj());
        }
        this.oZ7qYn = new AAnYcst();
    }

    public static final void ivfTYNl(XbU7b xbU7b, View view) {
        MY3jR mY3jR = xbU7b.eLbhX59K;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
        View.OnClickListener onClickListener = xbU7b.osx7Pl0E;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public static final void osx7Pl0E(XbU7b xbU7b, View view) {
        View.OnClickListener onClickListener;
        int id2 = view.getId();
        if (id2 != net.one97.paytm.recharge.VVpVRy.action_button) {
            if (id2 != net.one97.paytm.recharge.VVpVRy.close || (onClickListener = xbU7b.osx7Pl0E) == null) {
                return;
            }
            onClickListener.onClick(view);
            return;
        }
        View.OnClickListener onClickListener2 = xbU7b.osx7Pl0E;
        if (onClickListener2 != null) {
            onClickListener2.onClick(view);
        }
        MY3jR mY3jR = xbU7b.eLbhX59K;
        if (mY3jR != null) {
            mY3jR.eLbhX59K();
        }
    }

    @Override // p777zl.N1vNRFSd
    public void aXYSYCVY() {
        MY3jR mY3jR = this.eLbhX59K;
        if (mY3jR != null) {
            mY3jR.zDWsfFRp();
        }
    }

    @Override // p777zl.N1vNRFSd
    public void eszJ2B0a(boolean z10, String str, Integer num) {
        Activity activity = this.eszJ2B0a;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (activity.isFinishing()) {
                return;
            }
            Activity activity2 = this.eszJ2B0a;
            Intrinsics.checkNotNull(activity2);
            if (activity2.isDestroyed()) {
                return;
            }
            if (!z10) {
                MY3jR mY3jR = this.eLbhX59K;
                if (mY3jR != null) {
                    mY3jR.zDWsfFRp();
                    return;
                }
                return;
            }
            if (this.aXYSYCVY == null) {
                return;
            }
            MY3jR mY3jR2 = this.eLbhX59K;
            if (mY3jR2 != null) {
                mY3jR2.aXYSYCVY();
            }
            int iEszJ2B0a = p777zl.RFQ3AA8.fdmP9GD.eszJ2B0a();
            if (num != null && num.intValue() == iEszJ2B0a) {
                p748yl.RFQ3AA8.Companion companion = p748yl.RFQ3AA8.INSTANCE;
                Activity activity3 = this.eszJ2B0a;
                Intrinsics.checkNotNull(activity3);
                Activity activity4 = this.eszJ2B0a;
                Intrinsics.checkNotNull(activity4);
                String string = activity4.getString(net.one97.paytm.recharge.Gyx10a.automatic_already_set);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Activity activity5 = this.eszJ2B0a;
                Intrinsics.checkNotNull(activity5);
                String string2 = activity5.getString(net.one97.paytm.recharge.Gyx10a.available_subscribed_by_someone_else);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Activity activity6 = this.eszJ2B0a;
                Intrinsics.checkNotNull(activity6);
                String string3 = activity6.getString(net.one97.paytm.recharge.Gyx10a.ok_re);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                com.google.android.material.bottomsheet.RFQ3AA8 rfq3aa8EszJ2B0a = companion.eszJ2B0a(activity3, string, string2, string3, new View.OnClickListener() { // from class: net.one97.paytm.recharge.common.utils.LNd998w
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        XbU7b.ivfTYNl(this.njNibPNp, view);
                    }
                }, this.oZ7qYn);
                FragmentManager fragmentManager = this.aXYSYCVY;
                Intrinsics.checkNotNull(fragmentManager);
                rfq3aa8EszJ2B0a.show(fragmentManager, p748yl.RFQ3AA8.class.getSimpleName());
                return;
            }
            p748yl.RFQ3AA8.Companion companion2 = p748yl.RFQ3AA8.INSTANCE;
            Activity activity7 = this.eszJ2B0a;
            Intrinsics.checkNotNull(activity7);
            Activity activity8 = this.eszJ2B0a;
            Intrinsics.checkNotNull(activity8);
            String string4 = activity8.getString(net.one97.paytm.recharge.Gyx10a.automatic_already_set);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Activity activity9 = this.eszJ2B0a;
            Intrinsics.checkNotNull(activity9);
            String string5 = activity9.getString(net.one97.paytm.recharge.Gyx10a.available_subscribed_by_user);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            Activity activity10 = this.eszJ2B0a;
            Intrinsics.checkNotNull(activity10);
            String string6 = activity10.getString(net.one97.paytm.recharge.Gyx10a.manage_settings);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            com.google.android.material.bottomsheet.RFQ3AA8 rfq3aa8EszJ2B0a2 = companion2.eszJ2B0a(activity7, string4, string5, string6, new View.OnClickListener() { // from class: net.one97.paytm.recharge.common.utils.N1vNRFSd
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    XbU7b.osx7Pl0E(this.njNibPNp, view);
                }
            }, this.oZ7qYn);
            FragmentManager fragmentManager2 = this.aXYSYCVY;
            Intrinsics.checkNotNull(fragmentManager2);
            rfq3aa8EszJ2B0a2.show(fragmentManager2, p748yl.RFQ3AA8.class.getSimpleName());
        }
    }
}
