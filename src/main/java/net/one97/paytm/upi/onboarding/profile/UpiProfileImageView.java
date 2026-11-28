package net.one97.paytm.upi.onboarding.profile;

import B7.LNd998w;
import B7.RFQ3AA8;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.paytm.utility.imagelib.VVpVRy;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.JQAVH;
import net.one97.paytm.upi.Lx1jI;
import net.one97.paytm.upi.SFMiYa;
import net.one97.paytm.upi.common.util.UpiCircularImageView;
import net.one97.paytm.upi.databinding.UjGBKKw;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0012\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\u0013J+\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001c\u0010$\u001a\n !*\u0004\u0018\u00010\n0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/UpiProfileImageView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "bgColor", "", "setupInitialsBackground", "(Ljava/lang/String;)V", "url", "name", "backgroundColor", "q1ORKN", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "getColorArray", "()[I", "setInitials", "Landroid/widget/ImageView;", "imageView", "fallback", "uTIfLNK0", "(Landroid/widget/ImageView;Ljava/lang/String;I)V", "Lnet/one97/paytm/upi/databinding/UjGBKKw;", "njNibPNp", "Lnet/one97/paytm/upi/databinding/UjGBKKw;", "profileImageViewLayoutBinding", "kotlin.jvm.PlatformType", "vo5p9AUA", "Ljava/lang/String;", RkpDetection.RKP_TAG, "gmzPK", "[I", "colorList", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiProfileImageView extends ConstraintLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int[] colorList;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public UjGBKKw profileImageViewLayoutBinding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final String TAG;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RFQ3AA8 {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;

        public MY3jR(String str, String str2) {
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
        }

        @Override // B7.RFQ3AA8
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Drawable drawable, LNd998w lNd998w) {
            TextView initialsTextView = UpiProfileImageView.this.profileImageViewLayoutBinding.gmzPK;
            Intrinsics.checkNotNullExpressionValue(initialsTextView, "initialsTextView");
            ZKBAd.eszJ2B0a(initialsTextView);
            UpiProfileImageView.this.profileImageViewLayoutBinding.vo5p9AUA.setPadding(0, 0, 0, 0);
        }

        @Override // B7.RFQ3AA8
        public void onError(Exception exc) {
            int dimensionPixelOffset = UpiProfileImageView.this.getContext().getResources().getDimensionPixelOffset(JQAVH.dimen_10dp);
            UpiProfileImageView.this.profileImageViewLayoutBinding.vo5p9AUA.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            UpiProfileImageView.this.setupInitialsBackground(this.aXYSYCVY);
            TextView initialsTextView = UpiProfileImageView.this.profileImageViewLayoutBinding.gmzPK;
            Intrinsics.checkNotNullExpressionValue(initialsTextView, "initialsTextView");
            ZKBAd.osx7Pl0E(initialsTextView);
            UpiProfileImageView.this.profileImageViewLayoutBinding.gmzPK.setText(ZTkvew3.egsKh(ZKBAd.dUI84(this.eLbhX59K)));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpiProfileImageView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void setInitials$default(UpiProfileImageView upiProfileImageView, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = "";
        }
        upiProfileImageView.setInitials(str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupInitialsBackground(String bgColor) {
        this.profileImageViewLayoutBinding.vo5p9AUA.setImageDrawable(null);
        int iRandom = (bgColor == null || bgColor.length() == 0) ? ArraysKt.random(getColorList(), (Random) Random.INSTANCE) : Color.parseColor(bgColor);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(iRandom);
        this.profileImageViewLayoutBinding.vo5p9AUA.setBackground(gradientDrawable);
    }

    public static /* synthetic */ void uYRSwDm(UpiProfileImageView upiProfileImageView, ImageView imageView, String str, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = Lx1jI.profile_logout;
        }
        upiProfileImageView.uTIfLNK0(imageView, str, i10);
    }

    /* JADX INFO: renamed from: getColorArray, reason: from getter */
    public final int[] getColorList() {
        return this.colorList;
    }

    public final void q1ORKN(String url, String name, String backgroundColor) {
        if (!TextUtils.isEmpty(url)) {
            VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context), url, null, 2, null).oZ7qYn().gbFHS2(this.profileImageViewLayoutBinding.vo5p9AUA, new MY3jR(backgroundColor, name));
            return;
        }
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(JQAVH.dimen_10dp);
        this.profileImageViewLayoutBinding.vo5p9AUA.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
        setupInitialsBackground(backgroundColor);
        TextView initialsTextView = this.profileImageViewLayoutBinding.gmzPK;
        Intrinsics.checkNotNullExpressionValue(initialsTextView, "initialsTextView");
        ZKBAd.osx7Pl0E(initialsTextView);
        this.profileImageViewLayoutBinding.gmzPK.setText(ZTkvew3.egsKh(ZKBAd.dUI84(name)));
    }

    public final void setInitials(String url, String name, String backgroundColor) {
        if (TextUtils.isEmpty(url)) {
            TextView initialsTextView = this.profileImageViewLayoutBinding.gmzPK;
            Intrinsics.checkNotNullExpressionValue(initialsTextView, "initialsTextView");
            ZKBAd.osx7Pl0E(initialsTextView);
            this.profileImageViewLayoutBinding.gmzPK.setText(name);
            setupInitialsBackground(backgroundColor);
            return;
        }
        TextView initialsTextView2 = this.profileImageViewLayoutBinding.gmzPK;
        Intrinsics.checkNotNullExpressionValue(initialsTextView2, "initialsTextView");
        ZKBAd.eszJ2B0a(initialsTextView2);
        this.profileImageViewLayoutBinding.vo5p9AUA.setBackground(null);
        UpiCircularImageView imageView = this.profileImageViewLayoutBinding.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        uYRSwDm(this, imageView, url, 0, 4, null);
    }

    public final void uTIfLNK0(ImageView imageView, String url, int fallback) {
        VVpVRy.MY3jR mY3jR = VVpVRy.dhljW;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VVpVRy.MY3jR.C1237MY3jR.supclA(VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context).asrpyB(false).e13FQ6(true), url, null, 2, null).oZ7qYn().aB0u11(Integer.valueOf(fallback)).zPJpxWz(Integer.valueOf(fallback)), imageView, null, 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpiProfileImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ UpiProfileImageView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpiProfileImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = UpiProfileImageView.class.getSimpleName();
        this.profileImageViewLayoutBinding = UjGBKKw.eszJ2B0a(LayoutInflater.from(context).inflate(SFMiYa.profile_image_view_layout, (ViewGroup) this, true));
        this.colorList = new int[]{Color.parseColor("#62ccb3"), Color.parseColor("#6c7cff"), Color.parseColor("#ffa400"), Color.parseColor("#b069ec"), Color.parseColor("#40cdd8"), Color.parseColor("#c46277"), Color.parseColor("#f2c110"), Color.parseColor("#f36bb4"), Color.parseColor("#3ab6f4"), Color.parseColor("#a6b7be")};
    }
}
