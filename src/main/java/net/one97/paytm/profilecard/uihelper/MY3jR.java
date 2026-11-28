package net.one97.paytm.profilecard.uihelper;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.landingpage.databinding.ProfileContainerLayoutBinding;
import net.one97.paytm.profilecard.activity.ProfileCardActivity;
import net.one97.paytm.utils.ROakya;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public final Context aXYSYCVY;
    public final ProfileContainerLayoutBinding eszJ2B0a;

    public MY3jR(ProfileContainerLayoutBinding binding, Context context) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = binding;
        this.aXYSYCVY = context;
    }

    public final void aXYSYCVY() {
        this.eszJ2B0a.actionButton.setBackgroundTintList(ColorStateList.valueOf(ROakya.BACKGROUND_PRIMARY_STRONG.resolveColor(this.aXYSYCVY, p229he.LNd998w.color_004299, null, false)));
        this.eszJ2B0a.actionButton.setTextColor(ROakya.TEXT_UNIVERSAL_LIGHT.resolveColor(this.aXYSYCVY, p229he.LNd998w.white, null, false));
        TextView textView = this.eszJ2B0a.actionButton;
        ROakya rOakya = ROakya.SURFACE_1;
        textView.setForeground(rOakya.setCustomForeground(this.aXYSYCVY, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(40))));
        this.eszJ2B0a.copyUpiIv.setBackgroundTintList(ColorStateList.valueOf(ROakya.ICON_PRIMARY_MEDIUM.resolveColor(this.aXYSYCVY, p229he.LNd998w.color_1576DB, null, false)));
        this.eszJ2B0a.copyUpiIv.setForegroundTintList(ColorStateList.valueOf(rOakya.resolveColor(this.aXYSYCVY, p229he.LNd998w.gray_background_color, null, false)));
        this.eszJ2B0a.linkedBankCtaTv.setForeground(rOakya.setCustomForeground(this.aXYSYCVY, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(0))));
    }

    public final void eLbhX59K() {
        boolean zEszJ2B0a = p502qd.N1vNRFSd.eszJ2B0a.eszJ2B0a();
        osx7Pl0E();
        aXYSYCVY();
        eszJ2B0a();
        zDWsfFRp(zEszJ2B0a);
    }

    public final void eszJ2B0a() {
        this.eszJ2B0a.errorViewBg.setBackgroundTintList(ColorStateList.valueOf(ROakya.BACKGROUND_OFFSET_1_WEAK.resolveColor(this.aXYSYCVY, p229he.LNd998w.color_ccffffff, null, false)));
        Context context = this.aXYSYCVY;
        this.eszJ2B0a.accProfileContainerLayout.setBackgroundTintList(ColorStateList.valueOf(context instanceof ProfileCardActivity ? ROakya.SURFACE_4.resolveColor(context, p229he.LNd998w.transparent, null, false) : ROakya.TRANSPARENT.resolveColor(context, p229he.LNd998w.transparent, null, false)));
        View view = this.eszJ2B0a.linkedBankView;
        net.one97.paytm.profilecard.utils.AAnYcst aAnYcst = new net.one97.paytm.profilecard.utils.AAnYcst();
        Context context2 = this.aXYSYCVY;
        view.setBackground(net.one97.paytm.profilecard.utils.AAnYcst.zDWsfFRp(aAnYcst, context2, ROakya.SURFACE_1.resolveColor(context2, p229he.LNd998w.white, null, false), p497q7.LNd998w.osx7Pl0E(24), 0, 0, 24, null));
    }

    public final void ivfTYNl(TextView textView, ConstraintLayout constraintLayout) {
        if (textView != null) {
            textView.setTextColor(ROakya.TEXT_NEUTRAL_STRONG.resolveColor(this.aXYSYCVY, p229he.LNd998w.home_text_color, null, false));
        }
        if (constraintLayout != null) {
            constraintLayout.setBackgroundTintList(ColorStateList.valueOf(ROakya.SURFACE_1.resolveColor(this.aXYSYCVY, p229he.LNd998w.white, null, false)));
        }
        if (constraintLayout != null) {
            constraintLayout.setForeground(ROakya.SURFACE_1.setCustomForeground(this.aXYSYCVY, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(40))));
        }
    }

    public final void osx7Pl0E() {
        AppCompatTextView appCompatTextView = this.eszJ2B0a.lnNameTv;
        ROakya rOakya = ROakya.TEXT_NEUTRAL_STRONG;
        Context context = this.aXYSYCVY;
        int i10 = p229he.LNd998w.color_101010;
        appCompatTextView.setTextColor(rOakya.resolveColor(context, i10, null, false));
        this.eszJ2B0a.upiIdTv.setTextColor(rOakya.resolveColor(this.aXYSYCVY, i10, null, false));
        TextView textView = this.eszJ2B0a.linkedBankTv;
        Context context2 = this.aXYSYCVY;
        int i11 = p229he.LNd998w.home_text_color;
        textView.setTextColor(rOakya.resolveColor(context2, i11, null, false));
        this.eszJ2B0a.qrFailedTV.setTextColor(rOakya.resolveColor(this.aXYSYCVY, i11, null, false));
        this.eszJ2B0a.linkedBankCtaTv.setTextColor(ROakya.TEXT_PRIMARY_VARIANT.resolveColor(this.aXYSYCVY, p229he.LNd998w.color_1576DB, null, false));
    }

    public final void zDWsfFRp(boolean z10) {
        if (!z10) {
            this.eszJ2B0a.qrCodeImageViewBg.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.aXYSYCVY, p229he.XbU7b.home_qr_bg));
            this.eszJ2B0a.cameraIcon.setImageResource(p229he.XbU7b.ic_camera_fill_light);
            this.eszJ2B0a.ivLeftNavi.setImageResource(p229he.XbU7b.home_profile_default);
            this.eszJ2B0a.qrCodeImageView.setImageResource(p229he.XbU7b.home_ic_qr_loading);
            return;
        }
        this.eszJ2B0a.ivPaytmLogo.setColorFilter(fc6oya3h.RFQ3AA8.eLbhX59K(this.aXYSYCVY, p229he.LNd998w.white));
        this.eszJ2B0a.qrCodeImageViewBg.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(this.aXYSYCVY, p229he.XbU7b.home_qr_bg_dark));
        this.eszJ2B0a.cameraIcon.setImageResource(p229he.XbU7b.ic_camera_fill_dark);
        this.eszJ2B0a.ivLeftNavi.setImageResource(p229he.XbU7b.home_profile_default_dark);
        this.eszJ2B0a.qrCodeImageView.setImageResource(p229he.XbU7b.home_ic_qr_loading_dark);
    }
}
