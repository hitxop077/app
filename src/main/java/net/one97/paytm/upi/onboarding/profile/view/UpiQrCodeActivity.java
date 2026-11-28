package net.one97.paytm.upi.onboarding.profile.view;

import Mj.UpiSinglePspBankAccount;
import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.LksRT6;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.common.util.U080F;
import net.one97.paytm.upi.transaction.common.CustomAmountTextInputEditText;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p746yj.Qq2TyU2J;
import ypmo8tp.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \\2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001]B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\t\u0010\u0005J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J%\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0005J#\u0010,\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b,\u0010-J#\u00100\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010\n2\b\u0010/\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b0\u0010-J-\u00107\u001a\u00020\u00062\u0006\u00102\u001a\u0002012\f\u00104\u001a\b\u0012\u0004\u0012\u00020\n032\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\nH\u0016¢\u0006\u0004\b>\u0010\rJ)\u0010B\u001a\u00020\u00062\u0006\u00102\u001a\u0002012\u0006\u0010?\u001a\u0002012\b\u0010A\u001a\u0004\u0018\u00010@H\u0014¢\u0006\u0004\bB\u0010CJ\u0019\u0010F\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0006H\u0014¢\u0006\u0004\bH\u0010\u0005R\u0016\u0010K\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010JR\u0016\u0010M\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010OR\u0016\u0010S\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010U\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010TR\u0018\u0010W\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010VR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010Z¨\u0006^"}, d2 = {"Lnet/one97/paytm/upi/onboarding/profile/view/UpiQrCodeActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "LZn/JQAVH;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "xINpNt2d", "setClickListeners", "nhkrxQ", "", "formattedAmount", "xnFvJEz", "(Ljava/lang/String;)V", "unpHX", "njNibPNp", "fdmP9GD", "gmzPK", "Landroid/graphics/Bitmap;", "bitmap", "jac3rpKK", "(Landroid/graphics/Bitmap;Ljava/lang/String;)V", "sRtu3PUY", "vo5p9AUA", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "LZn/HicDZW;", "presenter", "qLTwSRg", "(LZn/HicDZW;)V", "showLoading", "hideLoading", "qrContent", "kuaYnerb", "(Ljava/lang/String;Ljava/lang/String;)V", "name", "vpa", "eGN7m5", "", CJRWalletConstants.REQUEST_CODE, "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "msg", "zDWsfFRp", SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "eszJ2B0a", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "onDestroy", "Lnet/one97/paytm/upi/databinding/HicDZW;", "Lnet/one97/paytm/upi/databinding/HicDZW;", "binding", "LZn/HicDZW;", "mPresenter", "Lnet/one97/paytm/pluginupi/common/model/LksRT6;", "Lnet/one97/paytm/pluginupi/common/model/LksRT6;", "upiProfileDefaultBank", "zYD7SXW6", "Z", "mSaveToGallery", "Landroid/graphics/Bitmap;", "qrWithoutAmountBitmap", "Landroid/view/View;", "shareableView", "Landroid/net/Uri;", "vskcqLTQ", "Landroid/net/Uri;", "garbageUri", "pz7TsV", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiQrCodeActivity extends PaytmActivity implements Zn.JQAVH, View.OnClickListener {

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public View shareableView;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public LksRT6 upiProfileDefaultBank;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public net.one97.paytm.upi.databinding.HicDZW binding;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Zn.HicDZW mPresenter;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public Uri garbageUri;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Bitmap qrWithoutAmountBitmap;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean mSaveToGallery;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Uri uri, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$it = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            net.one97.paytm.upi.common.util.VVpVRy.eszJ2B0a.aXYSYCVY(this.$it);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.onboarding.profile.view.UpiQrCodeActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a(Context context, UpiSinglePspBankAccount upiSinglePspBankAccount) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) UpiQrCodeActivity.class);
            intent.putExtra("vpa-data", upiSinglePspBankAccount);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    public static final void c7YX1WU9(UpiQrCodeActivity upiQrCodeActivity) {
        View view = upiQrCodeActivity.shareableView;
        if (view != null) {
            try {
                Pair pairOsx7Pl0E = net.one97.paytm.upi.common.util.VVpVRy.osx7Pl0E(net.one97.paytm.upi.common.util.VVpVRy.eszJ2B0a, view, 0, null, 4, null);
                upiQrCodeActivity.garbageUri = pairOsx7Pl0E != null ? (Uri) pairOsx7Pl0E.getSecond() : null;
                AliKj1I.MY3jR mY3jRDUI84 = AliKj1I.MY3jR.zDWsfFRp(upiQrCodeActivity).dUI84(pairOsx7Pl0E != null ? (Uri) pairOsx7Pl0E.getFirst() : null);
                int i10 = Gyx10a.qr_share_subject_new;
                AliKj1I.MY3jR mY3jRRjljd6i = mY3jRDUI84.oZ7qYn(upiQrCodeActivity.getString(i10)).osx7Pl0E(upiQrCodeActivity.getString(i10)).zPJpxWz("image/jpeg").rjljd6i(upiQrCodeActivity.getString(Gyx10a.upi_qr_share_body_new));
                Intrinsics.checkNotNullExpressionValue(mY3jRRjljd6i, "setText(...)");
                Intent intentELbhX59K = mY3jRRjljd6i.eLbhX59K();
                Intrinsics.checkNotNullExpressionValue(intentELbhX59K, "createChooserIntent(...)");
                PackageManager packageManager = upiQrCodeActivity.getPackageManager();
                if ((packageManager != null ? intentELbhX59K.resolveActivity(packageManager) : null) != null) {
                    View view2 = upiQrCodeActivity.shareableView;
                    if (view2 != null) {
                        ZKBAd.eszJ2B0a(view2);
                    }
                    upiQrCodeActivity.startActivity(intentELbhX59K);
                    return;
                }
                View view3 = upiQrCodeActivity.shareableView;
                if (view3 != null) {
                    ZKBAd.eszJ2B0a(view3);
                }
                ExtensionsKt.gA0EO(upiQrCodeActivity, Gyx10a.no_app_found, 0, 2, null);
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
                View view4 = upiQrCodeActivity.shareableView;
                if (view4 != null) {
                    ZKBAd.eszJ2B0a(view4);
                }
            }
        }
    }

    public static final void i2VlO(UpiQrCodeActivity upiQrCodeActivity) {
        int width;
        net.one97.paytm.upi.databinding.HicDZW hicDZW = upiQrCodeActivity.binding;
        net.one97.paytm.upi.databinding.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        CustomAmountTextInputEditText customAmountTextInputEditText = hicDZW.gmzPK.gmzPK;
        net.one97.paytm.upi.databinding.HicDZW hicDZW3 = upiQrCodeActivity.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW3 = null;
        }
        ImageView qrCodeIv = hicDZW3.gmzPK.nhkrxQ;
        Intrinsics.checkNotNullExpressionValue(qrCodeIv, "qrCodeIv");
        if (ExtensionsKt.qLLw0g(qrCodeIv)) {
            net.one97.paytm.upi.databinding.HicDZW hicDZW4 = upiQrCodeActivity.binding;
            if (hicDZW4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW4 = null;
            }
            TextView textView = hicDZW4.gmzPK.dNE3s;
            net.one97.paytm.upi.databinding.HicDZW hicDZW5 = upiQrCodeActivity.binding;
            if (hicDZW5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW5 = null;
            }
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(hicDZW5.gmzPK.pz7TsV.getWidth(), Integer.MIN_VALUE);
            net.one97.paytm.upi.databinding.HicDZW hicDZW6 = upiQrCodeActivity.binding;
            if (hicDZW6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW6 = null;
            }
            textView.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(hicDZW6.gmzPK.pz7TsV.getHeight(), Integer.MIN_VALUE));
            net.one97.paytm.upi.databinding.HicDZW hicDZW7 = upiQrCodeActivity.binding;
            if (hicDZW7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW7 = null;
            }
            int width2 = hicDZW7.gmzPK.nhkrxQ.getWidth();
            net.one97.paytm.upi.databinding.HicDZW hicDZW8 = upiQrCodeActivity.binding;
            if (hicDZW8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                hicDZW2 = hicDZW8;
            }
            width = (width2 - hicDZW2.gmzPK.dNE3s.getMeasuredWidth()) - p497q7.Lx1jI.mTWLV(33.0f, upiQrCodeActivity);
        } else {
            net.one97.paytm.upi.databinding.HicDZW hicDZW9 = upiQrCodeActivity.binding;
            if (hicDZW9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                hicDZW2 = hicDZW9;
            }
            width = hicDZW2.gmzPK.vo5p9AUA.getWidth() - p497q7.Lx1jI.mTWLV(33.0f, upiQrCodeActivity);
        }
        customAmountTextInputEditText.setMinWidth(width);
    }

    public static /* synthetic */ void tEbMphw(UpiQrCodeActivity upiQrCodeActivity, Bitmap bitmap, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        upiQrCodeActivity.jac3rpKK(bitmap, str);
    }

    public static final Unit ytgMq(UpiQrCodeActivity upiQrCodeActivity, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        upiQrCodeActivity.nhkrxQ();
        return Unit.INSTANCE;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        if (QChIE25g.zDWsfFRp().ivfTYNl() == null) {
            super.attachBaseContext(newBase);
        }
        ContextWrapper contextWrapperIvfTYNl = QChIE25g.zDWsfFRp().ivfTYNl().ivfTYNl(newBase);
        if (contextWrapperIvfTYNl != null) {
            super.attachBaseContext(contextWrapperIvfTYNl);
        } else {
            super.attachBaseContext(newBase);
        }
    }

    @Override // Zn.JQAVH
    public void eGN7m5(String name, String vpa) {
        net.one97.paytm.upi.databinding.HicDZW hicDZW = this.binding;
        net.one97.paytm.upi.databinding.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        TextView nameTv = hicDZW.gmzPK.sRtu3PUY;
        Intrinsics.checkNotNullExpressionValue(nameTv, "nameTv");
        ExtensionsKt.bsO5Vo(nameTv, name);
        if (vpa == null || vpa.length() == 0) {
            net.one97.paytm.upi.databinding.HicDZW hicDZW3 = this.binding;
            if (hicDZW3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW3 = null;
            }
            TextView vpaTv = hicDZW3.gmzPK.c7YX1WU9;
            Intrinsics.checkNotNullExpressionValue(vpaTv, "vpaTv");
            ZKBAd.eszJ2B0a(vpaTv);
            net.one97.paytm.upi.databinding.HicDZW hicDZW4 = this.binding;
            if (hicDZW4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW4 = null;
            }
            TextView copyTv = hicDZW4.gmzPK.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(copyTv, "copyTv");
            ZKBAd.eszJ2B0a(copyTv);
        } else {
            net.one97.paytm.upi.databinding.HicDZW hicDZW5 = this.binding;
            if (hicDZW5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW5 = null;
            }
            TextView vpaTv2 = hicDZW5.gmzPK.c7YX1WU9;
            Intrinsics.checkNotNullExpressionValue(vpaTv2, "vpaTv");
            ZKBAd.osx7Pl0E(vpaTv2);
            net.one97.paytm.upi.databinding.HicDZW hicDZW6 = this.binding;
            if (hicDZW6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW6 = null;
            }
            TextView copyTv2 = hicDZW6.gmzPK.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(copyTv2, "copyTv");
            ZKBAd.osx7Pl0E(copyTv2);
            net.one97.paytm.upi.databinding.HicDZW hicDZW7 = this.binding;
            if (hicDZW7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW7 = null;
            }
            TextView textView = hicDZW7.gmzPK.c7YX1WU9;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getString(Gyx10a.upi_address_value);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{vpa}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
        String strJQ1un5PA = p497q7.Lx1jI.jQ1un5PA(this);
        if (strJQ1un5PA == null || strJQ1un5PA.length() == 0) {
            net.one97.paytm.upi.databinding.HicDZW hicDZW8 = this.binding;
            if (hicDZW8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW8 = null;
            }
            TextView mobileTv = hicDZW8.gmzPK.xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(mobileTv, "mobileTv");
            ZKBAd.eszJ2B0a(mobileTv);
        } else {
            net.one97.paytm.upi.databinding.HicDZW hicDZW9 = this.binding;
            if (hicDZW9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW9 = null;
            }
            TextView mobileTv2 = hicDZW9.gmzPK.xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(mobileTv2, "mobileTv");
            ZKBAd.osx7Pl0E(mobileTv2);
            net.one97.paytm.upi.databinding.HicDZW hicDZW10 = this.binding;
            if (hicDZW10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW10 = null;
            }
            TextView textView2 = hicDZW10.gmzPK.xnFvJEz;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = getString(Gyx10a.upi_mobile_no, strJQ1un5PA);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[0], 0));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView2.setText(str2);
        }
        net.one97.paytm.upi.common.util.N1vNRFSd n1vNRFSd = net.one97.paytm.upi.common.util.N1vNRFSd.eszJ2B0a;
        net.one97.paytm.upi.databinding.HicDZW hicDZW11 = this.binding;
        if (hicDZW11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW11 = null;
        }
        ImageView profileIv = hicDZW11.gmzPK.qLTwSRg;
        Intrinsics.checkNotNullExpressionValue(profileIv, "profileIv");
        String strK3b39g5 = p497q7.Lx1jI.k3b39g5(this);
        int i10 = net.one97.paytm.upi.Lx1jI.profile_logout;
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, i10);
        Intrinsics.checkNotNull(drawableOsx7Pl0E);
        Drawable drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(this, i10);
        Intrinsics.checkNotNull(drawableOsx7Pl0E2);
        net.one97.paytm.upi.databinding.HicDZW hicDZW12 = this.binding;
        if (hicDZW12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW12;
        }
        TextView nameInitialsTv = hicDZW2.gmzPK.cOkM2;
        Intrinsics.checkNotNullExpressionValue(nameInitialsTv, "nameInitialsTv");
        net.one97.paytm.upi.common.util.N1vNRFSd.osx7Pl0E(profileIv, strK3b39g5, drawableOsx7Pl0E2, drawableOsx7Pl0E, nameInitialsTv, name, null, null);
    }

    @Override // Zn.JQAVH
    public void eszJ2B0a(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        if (error != null) {
            if (StringsKt.equals("401", error.getMessage(), true) || StringsKt.equals("410", error.getMessage(), true)) {
                QChIE25g.zDWsfFRp().eszJ2B0a().mK94T(this, error, UpiQrCodeActivity.class.getSimpleName(), null, "");
            } else {
                p497q7.Lx1jI.iu8f9oI(this, getString(Gyx10a.error), error.getAlertMessage());
            }
        }
    }

    public final void fdmP9GD() {
        net.one97.paytm.upi.databinding.HicDZW hicDZW = this.binding;
        net.one97.paytm.upi.databinding.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        CustomAmountTextInputEditText amountEt = hicDZW.gmzPK.gmzPK;
        Intrinsics.checkNotNullExpressionValue(amountEt, "amountEt");
        ZKBAd.osx7Pl0E(amountEt);
        net.one97.paytm.upi.databinding.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW3 = null;
        }
        hicDZW3.gmzPK.gmzPK.requestFocus();
        net.one97.paytm.upi.databinding.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW4 = null;
        }
        TextView doneTv = hicDZW4.gmzPK.dNE3s;
        Intrinsics.checkNotNullExpressionValue(doneTv, "doneTv");
        ZKBAd.osx7Pl0E(doneTv);
        net.one97.paytm.upi.databinding.HicDZW hicDZW5 = this.binding;
        if (hicDZW5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW5 = null;
        }
        TextView addAmountTv = hicDZW5.gmzPK.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(addAmountTv, "addAmountTv");
        ZKBAd.eszJ2B0a(addAmountTv);
        net.one97.paytm.upi.databinding.HicDZW hicDZW6 = this.binding;
        if (hicDZW6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW6;
        }
        CustomAmountTextInputEditText amountEt2 = hicDZW2.gmzPK.gmzPK;
        Intrinsics.checkNotNullExpressionValue(amountEt2, "amountEt");
        net.one97.paytm.upi.common.util.W7Cnq5.osx7Pl0E(amountEt2);
    }

    public final void gmzPK() {
        if (!net.one97.paytm.pluginupi.common.utils.Gyx10a.sVizei(this)) {
            IMpOqqn.rjljd6i(this, getString(Gyx10a.no_connection), getString(Gyx10a.no_internet));
            return;
        }
        net.one97.paytm.upi.databinding.HicDZW hicDZW = this.binding;
        net.one97.paytm.upi.databinding.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        String strValueOf = String.valueOf(hicDZW.gmzPK.gmzPK.getText());
        if (TextUtils.isEmpty(strValueOf)) {
            net.one97.paytm.upi.databinding.HicDZW hicDZW3 = this.binding;
            if (hicDZW3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                hicDZW2 = hicDZW3;
            }
            hicDZW2.gmzPK.gmzPK.setError(getString(Gyx10a.upi_qr_add_amount_empty_error));
            return;
        }
        int iNCkWf = UpiGTMLoader.pv6OM().nCkWf();
        try {
            String strUYRSwDm = net.one97.paytm.pluginupi.common.utils.VVpVRy.uYRSwDm(strValueOf);
            Intrinsics.checkNotNullExpressionValue(strUYRSwDm, "getCleanString(...)");
            if (Double.parseDouble(strUYRSwDm) > iNCkWf) {
                net.one97.paytm.upi.databinding.HicDZW hicDZW4 = this.binding;
                if (hicDZW4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    hicDZW4 = null;
                }
                hicDZW4.gmzPK.gmzPK.setError(getString(Gyx10a.upi_qr_max_add_amount_error, Integer.valueOf(iNCkWf)));
                return;
            }
            Zn.HicDZW hicDZW5 = this.mPresenter;
            if (hicDZW5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                hicDZW5 = null;
            }
            hicDZW5.eImdmIyv(strValueOf);
            net.one97.paytm.upi.databinding.HicDZW hicDZW6 = this.binding;
            if (hicDZW6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                hicDZW2 = hicDZW6;
            }
            CustomAmountTextInputEditText amountEt = hicDZW2.gmzPK.gmzPK;
            Intrinsics.checkNotNullExpressionValue(amountEt, "amountEt");
            net.one97.paytm.upi.common.util.W7Cnq5.aXYSYCVY(amountEt);
        } catch (Exception unused) {
            net.one97.paytm.upi.databinding.HicDZW hicDZW7 = this.binding;
            if (hicDZW7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                hicDZW2 = hicDZW7;
            }
            hicDZW2.gmzPK.gmzPK.setError(getString(Gyx10a.something_went_wrong));
        }
    }

    @Override // Zn.JQAVH
    public void hideLoading() {
        net.one97.paytm.upi.databinding.HicDZW hicDZW = this.binding;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        ProgressBar progressBar = hicDZW.gmzPK.kEFka3;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        ZKBAd.eszJ2B0a(progressBar);
    }

    public final void jac3rpKK(Bitmap bitmap, String formattedAmount) {
        if (bitmap == null) {
            xnFvJEz(formattedAmount);
            return;
        }
        net.one97.paytm.upi.databinding.HicDZW hicDZW = this.binding;
        net.one97.paytm.upi.databinding.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        ImageView qrCodeIv = hicDZW.gmzPK.nhkrxQ;
        Intrinsics.checkNotNullExpressionValue(qrCodeIv, "qrCodeIv");
        ZKBAd.osx7Pl0E(qrCodeIv);
        net.one97.paytm.upi.databinding.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW3;
        }
        hicDZW2.gmzPK.nhkrxQ.setImageBitmap(bitmap);
    }

    @Override // Zn.JQAVH
    public void kuaYnerb(String qrContent, String formattedAmount) {
        UpiQrCodeActivity upiQrCodeActivity;
        Bitmap bitmapZDWsfFRp;
        net.one97.paytm.upi.databinding.HicDZW hicDZW = null;
        try {
            U080F u080f = U080F.eszJ2B0a;
            net.one97.paytm.pluginupi.common.utils.Gyx10a gyx10a = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a;
            Resources resources = getResources();
            int i10 = net.one97.paytm.upi.JQAVH.dimen_204dp;
            int iRjljd6i = gyx10a.rjljd6i(resources.getDimension(i10), this);
            upiQrCodeActivity = this;
            try {
                bitmapZDWsfFRp = U080F.zDWsfFRp(u080f, qrContent, upiQrCodeActivity, iRjljd6i, gyx10a.rjljd6i(getResources().getDimension(i10), this), false, 0, 0, null, 224, null);
            } catch (Exception unused) {
                bitmapZDWsfFRp = null;
            }
        } catch (Exception unused2) {
            upiQrCodeActivity = this;
        }
        if (TextUtils.isEmpty(formattedAmount)) {
            upiQrCodeActivity.qrWithoutAmountBitmap = bitmapZDWsfFRp;
        } else {
            net.one97.paytm.upi.databinding.HicDZW hicDZW2 = upiQrCodeActivity.binding;
            if (hicDZW2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW2 = null;
            }
            CustomAmountTextInputEditText amountEt = hicDZW2.gmzPK.gmzPK;
            Intrinsics.checkNotNullExpressionValue(amountEt, "amountEt");
            ZKBAd.eszJ2B0a(amountEt);
            net.one97.paytm.upi.databinding.HicDZW hicDZW3 = upiQrCodeActivity.binding;
            if (hicDZW3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW3 = null;
            }
            TextView doneTv = hicDZW3.gmzPK.dNE3s;
            Intrinsics.checkNotNullExpressionValue(doneTv, "doneTv");
            ZKBAd.eszJ2B0a(doneTv);
            net.one97.paytm.upi.databinding.HicDZW hicDZW4 = upiQrCodeActivity.binding;
            if (hicDZW4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW4 = null;
            }
            ImageView cancelAmountIv = hicDZW4.gmzPK.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(cancelAmountIv, "cancelAmountIv");
            ZKBAd.osx7Pl0E(cancelAmountIv);
            net.one97.paytm.upi.databinding.HicDZW hicDZW5 = upiQrCodeActivity.binding;
            if (hicDZW5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW5 = null;
            }
            TextView enteredAmountTv = hicDZW5.gmzPK.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(enteredAmountTv, "enteredAmountTv");
            ZKBAd.osx7Pl0E(enteredAmountTv);
            String string = getString(Gyx10a.upi_qr_amount, formattedAmount);
            net.one97.paytm.upi.databinding.HicDZW hicDZW6 = upiQrCodeActivity.binding;
            if (hicDZW6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                hicDZW = hicDZW6;
            }
            net.one97.paytm.pluginupi.common.utils.VVpVRy.bzHsCEa(string, hicDZW.gmzPK.zigsCJW);
        }
        jac3rpKK(bitmapZDWsfFRp, formattedAmount);
    }

    public final void nhkrxQ() {
        net.one97.paytm.upi.databinding.HicDZW hicDZW = this.binding;
        net.one97.paytm.upi.databinding.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        CustomAmountTextInputEditText amountEt = hicDZW.gmzPK.gmzPK;
        Intrinsics.checkNotNullExpressionValue(amountEt, "amountEt");
        net.one97.paytm.upi.common.util.W7Cnq5.aXYSYCVY(amountEt);
        vo5p9AUA();
        Qq2TyU2J.aXYSYCVY(this, "paytm_bhim_upi", "share_qr_clicked", "", "", "", "/bhim-upi/qr", "paytm");
        this.mSaveToGallery = false;
        if (this.shareableView == null) {
            net.one97.paytm.upi.databinding.HicDZW hicDZW3 = this.binding;
            if (hicDZW3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                hicDZW2 = hicDZW3;
            }
            this.shareableView = hicDZW2.fdmP9GD.inflate();
        }
        sRtu3PUY();
        new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.upi.onboarding.profile.view.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                UpiQrCodeActivity.c7YX1WU9(this.njNibPNp);
            }
        }, 200L);
    }

    public final void njNibPNp() {
        LksRT6 lksRT6 = this.upiProfileDefaultBank;
        String virtualAddress = lksRT6 != null ? lksRT6.getVirtualAddress() : null;
        if (virtualAddress == null || virtualAddress.length() == 0) {
            return;
        }
        LksRT6 lksRT7 = this.upiProfileDefaultBank;
        ZTkvew3.dUI84(this, "vpa", lksRT7 != null ? lksRT7.getVirtualAddress() : null);
        String string = getString(Gyx10a.upi_vpa_copied);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ExtensionsKt.fk0tr(this, string, 0, 2, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        View view;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 101 || (view = this.shareableView) == null) {
            return;
        }
        ZKBAd.eszJ2B0a(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        int id2 = v10.getId();
        if (id2 == net.one97.paytm.upi.Bv3FS.backIv) {
            onBackPressed();
            return;
        }
        if (id2 == net.one97.paytm.upi.Bv3FS.addAmountTv) {
            fdmP9GD();
            return;
        }
        if (id2 == net.one97.paytm.upi.Bv3FS.doneTv) {
            gmzPK();
            return;
        }
        if (id2 == net.one97.paytm.upi.Bv3FS.cancelAmountIv) {
            unpHX();
        } else if (id2 == net.one97.paytm.upi.Bv3FS.copyTv) {
            njNibPNp();
        } else if (id2 == net.one97.paytm.upi.Bv3FS.initialContainer) {
            xINpNt2d();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        net.one97.paytm.upi.databinding.HicDZW hicDZWELbhX59K = net.one97.paytm.upi.databinding.HicDZW.eLbhX59K(getLayoutInflater());
        this.binding = hicDZWELbhX59K;
        net.one97.paytm.upi.databinding.HicDZW hicDZW = null;
        if (hicDZWELbhX59K == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZWELbhX59K = null;
        }
        RelativeLayout root = hicDZWELbhX59K.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        ZTkvew3.gbFHS2(R.color.white, this);
        net.one97.paytm.upi.databinding.HicDZW hicDZW2 = this.binding;
        if (hicDZW2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW2 = null;
        }
        setSupportActionBar(hicDZW2.pz7TsV);
        Intent intent = getIntent();
        if (intent != null) {
            if (intent.hasExtra("vpa-data")) {
                Serializable serializableExtra = intent.getSerializableExtra("vpa-data");
                Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type net.one97.paytm.pluginupi.common.model.UpiPluginProfileDefaultBank");
                this.upiProfileDefaultBank = (LksRT6) serializableExtra;
            }
            this.mPresenter = new net.one97.paytm.upi.onboarding.profile.presenter.N1vNRFSd(this, this.upiProfileDefaultBank, Vj.MY3jR.oZ7qYn(this));
        }
        setClickListeners();
        net.one97.paytm.upi.databinding.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW3 = null;
        }
        hicDZW3.gmzPK.gmzPK.addTextChangedListener(new RFQ3AA8());
        net.one97.paytm.upi.databinding.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW = hicDZW4;
        }
        hicDZW.gmzPK.gmzPK.post(new Runnable() { // from class: net.one97.paytm.upi.onboarding.profile.view.W7Cnq5
            @Override // java.lang.Runnable
            public final void run() {
                UpiQrCodeActivity.i2VlO(this.njNibPNp);
            }
        });
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        vo5p9AUA();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // p775zj.AAnYcst
    /* JADX INFO: renamed from: qLTwSRg, reason: merged with bridge method [inline-methods] */
    public void setPresenter(Zn.HicDZW presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        presenter.start();
    }

    public final void sRtu3PUY() {
        View view = this.shareableView;
        if (view != null) {
            ZKBAd.aXYSYCVY(view);
            net.one97.paytm.upi.databinding.HicDZW hicDZW = this.binding;
            net.one97.paytm.upi.databinding.HicDZW hicDZW2 = null;
            if (hicDZW == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW = null;
            }
            TextView nameTv = hicDZW.gmzPK.sRtu3PUY;
            Intrinsics.checkNotNullExpressionValue(nameTv, "nameTv");
            net.one97.paytm.upi.databinding.HicDZW hicDZW3 = this.binding;
            if (hicDZW3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW3 = null;
            }
            ExtensionsKt.bsO5Vo(nameTv, hicDZW3.gmzPK.sRtu3PUY.getText());
            net.one97.paytm.upi.databinding.HicDZW hicDZW4 = this.binding;
            if (hicDZW4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW4 = null;
            }
            TextView vpaTv = hicDZW4.gmzPK.c7YX1WU9;
            Intrinsics.checkNotNullExpressionValue(vpaTv, "vpaTv");
            net.one97.paytm.upi.databinding.HicDZW hicDZW5 = this.binding;
            if (hicDZW5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW5 = null;
            }
            ExtensionsKt.bsO5Vo(vpaTv, hicDZW5.gmzPK.c7YX1WU9.getText());
            net.one97.paytm.upi.databinding.HicDZW hicDZW6 = this.binding;
            if (hicDZW6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW6 = null;
            }
            TextView mobileTv = hicDZW6.gmzPK.xnFvJEz;
            Intrinsics.checkNotNullExpressionValue(mobileTv, "mobileTv");
            net.one97.paytm.upi.databinding.HicDZW hicDZW7 = this.binding;
            if (hicDZW7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW7 = null;
            }
            ExtensionsKt.bsO5Vo(mobileTv, hicDZW7.gmzPK.xnFvJEz.getText());
            net.one97.paytm.upi.databinding.HicDZW hicDZW8 = this.binding;
            if (hicDZW8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW8 = null;
            }
            TextView enteredAmountTv = hicDZW8.gmzPK.zigsCJW;
            Intrinsics.checkNotNullExpressionValue(enteredAmountTv, "enteredAmountTv");
            net.one97.paytm.upi.databinding.HicDZW hicDZW9 = this.binding;
            if (hicDZW9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW9 = null;
            }
            ExtensionsKt.bsO5Vo(enteredAmountTv, hicDZW9.gmzPK.zigsCJW.getText());
            net.one97.paytm.upi.databinding.HicDZW hicDZW10 = this.binding;
            if (hicDZW10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW10 = null;
            }
            TextView copyTv = hicDZW10.gmzPK.vskcqLTQ;
            Intrinsics.checkNotNullExpressionValue(copyTv, "copyTv");
            ZKBAd.eszJ2B0a(copyTv);
            net.one97.paytm.upi.databinding.HicDZW hicDZW11 = this.binding;
            if (hicDZW11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW11 = null;
            }
            ImageView cancelAmountIv = hicDZW11.gmzPK.fdmP9GD;
            Intrinsics.checkNotNullExpressionValue(cancelAmountIv, "cancelAmountIv");
            ZKBAd.eszJ2B0a(cancelAmountIv);
            net.one97.paytm.upi.databinding.HicDZW hicDZW12 = this.binding;
            if (hicDZW12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW12 = null;
            }
            TextView addAmountTv = hicDZW12.gmzPK.vo5p9AUA;
            Intrinsics.checkNotNullExpressionValue(addAmountTv, "addAmountTv");
            ZKBAd.eszJ2B0a(addAmountTv);
            net.one97.paytm.upi.databinding.HicDZW hicDZW13 = this.binding;
            if (hicDZW13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW13 = null;
            }
            CustomAmountTextInputEditText amountEt = hicDZW13.gmzPK.gmzPK;
            Intrinsics.checkNotNullExpressionValue(amountEt, "amountEt");
            ZKBAd.eszJ2B0a(amountEt);
            net.one97.paytm.upi.databinding.HicDZW hicDZW14 = this.binding;
            if (hicDZW14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW14 = null;
            }
            TextView doneTv = hicDZW14.gmzPK.dNE3s;
            Intrinsics.checkNotNullExpressionValue(doneTv, "doneTv");
            ZKBAd.eszJ2B0a(doneTv);
            net.one97.paytm.upi.common.util.N1vNRFSd n1vNRFSd = net.one97.paytm.upi.common.util.N1vNRFSd.eszJ2B0a;
            net.one97.paytm.upi.databinding.HicDZW hicDZW15 = this.binding;
            if (hicDZW15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW15 = null;
            }
            ImageView profileIv = hicDZW15.gmzPK.qLTwSRg;
            Intrinsics.checkNotNullExpressionValue(profileIv, "profileIv");
            net.one97.paytm.upi.databinding.HicDZW hicDZW16 = this.binding;
            if (hicDZW16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW16 = null;
            }
            String string = hicDZW16.gmzPK.sRtu3PUY.getText().toString();
            String strK3b39g5 = p497q7.Lx1jI.k3b39g5(this);
            int i10 = net.one97.paytm.upi.Lx1jI.profile_logout;
            Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, i10);
            Intrinsics.checkNotNull(drawableOsx7Pl0E);
            Drawable drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(this, i10);
            Intrinsics.checkNotNull(drawableOsx7Pl0E2);
            net.one97.paytm.upi.databinding.HicDZW hicDZW17 = this.binding;
            if (hicDZW17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW17 = null;
            }
            TextView nameInitialsTv = hicDZW17.gmzPK.cOkM2;
            Intrinsics.checkNotNullExpressionValue(nameInitialsTv, "nameInitialsTv");
            net.one97.paytm.upi.common.util.N1vNRFSd.osx7Pl0E(profileIv, strK3b39g5, drawableOsx7Pl0E2, drawableOsx7Pl0E, nameInitialsTv, string, null, null);
            net.one97.paytm.upi.databinding.HicDZW hicDZW18 = this.binding;
            if (hicDZW18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW18 = null;
            }
            Drawable drawable = hicDZW18.gmzPK.nhkrxQ.getDrawable();
            if (drawable == null) {
                net.one97.paytm.upi.databinding.HicDZW hicDZW19 = this.binding;
                if (hicDZW19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    hicDZW2 = hicDZW19;
                }
                ImageView qrCodeIv = hicDZW2.gmzPK.nhkrxQ;
                Intrinsics.checkNotNullExpressionValue(qrCodeIv, "qrCodeIv");
                ZKBAd.eszJ2B0a(qrCodeIv);
                return;
            }
            net.one97.paytm.upi.databinding.HicDZW hicDZW20 = this.binding;
            if (hicDZW20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW20 = null;
            }
            ImageView qrCodeIv2 = hicDZW20.gmzPK.nhkrxQ;
            Intrinsics.checkNotNullExpressionValue(qrCodeIv2, "qrCodeIv");
            ZKBAd.osx7Pl0E(qrCodeIv2);
            net.one97.paytm.upi.databinding.HicDZW hicDZW21 = this.binding;
            if (hicDZW21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                hicDZW2 = hicDZW21;
            }
            hicDZW2.gmzPK.nhkrxQ.setImageDrawable(drawable);
        }
    }

    public final void setClickListeners() {
        net.one97.paytm.upi.databinding.HicDZW hicDZW = this.binding;
        net.one97.paytm.upi.databinding.HicDZW hicDZW2 = null;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        hicDZW.vo5p9AUA.setOnClickListener(this);
        net.one97.paytm.upi.databinding.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW3 = null;
        }
        ImageView shareIv = hicDZW3.xINpNt2d;
        Intrinsics.checkNotNullExpressionValue(shareIv, "shareIv");
        net.one97.paytm.upi.common.util.W7Cnq5.zDWsfFRp(shareIv, 0, new Function1() { // from class: net.one97.paytm.upi.onboarding.profile.view.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpiQrCodeActivity.ytgMq(this.njNibPNp, (View) obj);
            }
        }, 1, null);
        net.one97.paytm.upi.databinding.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW4 = null;
        }
        hicDZW4.gmzPK.vo5p9AUA.setOnClickListener(this);
        net.one97.paytm.upi.databinding.HicDZW hicDZW5 = this.binding;
        if (hicDZW5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW5 = null;
        }
        hicDZW5.gmzPK.dNE3s.setOnClickListener(this);
        net.one97.paytm.upi.databinding.HicDZW hicDZW6 = this.binding;
        if (hicDZW6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW6 = null;
        }
        hicDZW6.gmzPK.fdmP9GD.setOnClickListener(this);
        net.one97.paytm.upi.databinding.HicDZW hicDZW7 = this.binding;
        if (hicDZW7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW7 = null;
        }
        hicDZW7.gmzPK.vskcqLTQ.setOnClickListener(this);
        net.one97.paytm.upi.databinding.HicDZW hicDZW8 = this.binding;
        if (hicDZW8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW2 = hicDZW8;
        }
        hicDZW2.gmzPK.getRoot().setOnClickListener(this);
    }

    @Override // Zn.JQAVH
    public void showLoading() {
        net.one97.paytm.upi.databinding.HicDZW hicDZW = this.binding;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        ProgressBar progressBar = hicDZW.gmzPK.kEFka3;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        ZKBAd.osx7Pl0E(progressBar);
    }

    public final void unpHX() {
        net.one97.paytm.upi.databinding.HicDZW hicDZW = this.binding;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        ImageView cancelAmountIv = hicDZW.gmzPK.fdmP9GD;
        Intrinsics.checkNotNullExpressionValue(cancelAmountIv, "cancelAmountIv");
        ZKBAd.eszJ2B0a(cancelAmountIv);
        net.one97.paytm.upi.databinding.HicDZW hicDZW2 = this.binding;
        if (hicDZW2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW2 = null;
        }
        TextView enteredAmountTv = hicDZW2.gmzPK.zigsCJW;
        Intrinsics.checkNotNullExpressionValue(enteredAmountTv, "enteredAmountTv");
        ZKBAd.eszJ2B0a(enteredAmountTv);
        net.one97.paytm.upi.databinding.HicDZW hicDZW3 = this.binding;
        if (hicDZW3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW3 = null;
        }
        TextView addAmountTv = hicDZW3.gmzPK.vo5p9AUA;
        Intrinsics.checkNotNullExpressionValue(addAmountTv, "addAmountTv");
        ZKBAd.osx7Pl0E(addAmountTv);
        net.one97.paytm.upi.databinding.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW4 = null;
        }
        hicDZW4.gmzPK.gmzPK.setText("");
        Zn.HicDZW hicDZW5 = this.mPresenter;
        if (hicDZW5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            hicDZW5 = null;
        }
        hicDZW5.setAmount("");
        net.one97.paytm.upi.databinding.HicDZW hicDZW6 = this.binding;
        if (hicDZW6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW6 = null;
        }
        hicDZW6.gmzPK.zigsCJW.setText("");
        tEbMphw(this, this.qrWithoutAmountBitmap, null, 2, null);
    }

    public final void vo5p9AUA() {
        Uri uri = this.garbageUri;
        if (uri != null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new AAnYcst(uri, null), 3, null);
        }
    }

    public final void xINpNt2d() {
        net.one97.paytm.upi.databinding.HicDZW hicDZW = this.binding;
        if (hicDZW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW = null;
        }
        CharSequence error = hicDZW.gmzPK.gmzPK.getError();
        if (error == null || error.length() == 0) {
            return;
        }
        net.one97.paytm.upi.databinding.HicDZW hicDZW2 = this.binding;
        if (hicDZW2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW2 = null;
        }
        hicDZW2.gmzPK.gmzPK.setError(null);
    }

    public final void xnFvJEz(String formattedAmount) {
        net.one97.paytm.upi.databinding.HicDZW hicDZW = null;
        if (TextUtils.isEmpty(formattedAmount)) {
            net.one97.paytm.upi.databinding.HicDZW hicDZW2 = this.binding;
            if (hicDZW2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW2 = null;
            }
            ImageView qrCodeIv = hicDZW2.gmzPK.nhkrxQ;
            Intrinsics.checkNotNullExpressionValue(qrCodeIv, "qrCodeIv");
            ZKBAd.eszJ2B0a(qrCodeIv);
            net.one97.paytm.upi.databinding.HicDZW hicDZW3 = this.binding;
            if (hicDZW3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW3 = null;
            }
            hicDZW3.gmzPK.nhkrxQ.setImageDrawable(null);
            p497q7.Lx1jI.iu8f9oI(this, "Error", getString(Gyx10a.upi_qr_error_txt));
            return;
        }
        net.one97.paytm.upi.databinding.HicDZW hicDZW4 = this.binding;
        if (hicDZW4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hicDZW4 = null;
        }
        CustomAmountTextInputEditText amountEt = hicDZW4.gmzPK.gmzPK;
        Intrinsics.checkNotNullExpressionValue(amountEt, "amountEt");
        ZKBAd.eszJ2B0a(amountEt);
        net.one97.paytm.upi.databinding.HicDZW hicDZW5 = this.binding;
        if (hicDZW5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hicDZW = hicDZW5;
        }
        TextView doneTv = hicDZW.gmzPK.dNE3s;
        Intrinsics.checkNotNullExpressionValue(doneTv, "doneTv");
        ZKBAd.eszJ2B0a(doneTv);
        unpHX();
    }

    @Override // Zn.JQAVH
    public void zDWsfFRp(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!TextUtils.isEmpty(msg)) {
            ExtensionsKt.fk0tr(this, msg, 0, 2, null);
            return;
        }
        String string = getString(Gyx10a.something_went_wrong);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ExtensionsKt.fk0tr(this, string, 0, 2, null);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public RFQ3AA8() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            net.one97.paytm.upi.databinding.HicDZW hicDZW = UpiQrCodeActivity.this.binding;
            if (hicDZW == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hicDZW = null;
            }
            hicDZW.gmzPK.gmzPK.setError(null);
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            if (charSequence != null) {
                UpiQrCodeActivity upiQrCodeActivity = UpiQrCodeActivity.this;
                net.one97.paytm.upi.databinding.HicDZW hicDZW = null;
                if (Intrinsics.areEqual(charSequence.toString(), "")) {
                    net.one97.paytm.upi.databinding.HicDZW hicDZW2 = upiQrCodeActivity.binding;
                    if (hicDZW2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        hicDZW2 = null;
                    }
                    hicDZW2.gmzPK.gzG2nSGx.setTextColor(upiQrCodeActivity.getResources().getColor(net.one97.paytm.upi.HicDZW.color_999999));
                    net.one97.paytm.upi.databinding.HicDZW hicDZW3 = upiQrCodeActivity.binding;
                    if (hicDZW3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        hicDZW = hicDZW3;
                    }
                    hicDZW.gmzPK.gzG2nSGx.setHint("₹ ");
                    return;
                }
                net.one97.paytm.upi.databinding.HicDZW hicDZW4 = upiQrCodeActivity.binding;
                if (hicDZW4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    hicDZW4 = null;
                }
                hicDZW4.gmzPK.gzG2nSGx.setTextColor(upiQrCodeActivity.getResources().getColor(net.one97.paytm.upi.HicDZW.black));
                net.one97.paytm.upi.databinding.HicDZW hicDZW5 = upiQrCodeActivity.binding;
                if (hicDZW5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    hicDZW = hicDZW5;
                }
                hicDZW.gmzPK.gzG2nSGx.setText("₹ ");
            }
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    }
}
