package net.one97.paytm.upi.transaction.referral;

import Hj.AXWzg4r;
import android.app.Activity;
import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Telephony;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.SFMiYa;
import net.one97.paytm.pluginupi.common.model.transaction.UvR31Td;
import net.one97.paytm.pluginupi.common.network.N1vNRFSd;
import net.one97.paytm.pluginupi.common.repository.JQAVH;
import net.one97.paytm.pluginupi.common.utils.IMpOqqn;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.Bv3FS;
import net.one97.paytm.upi.Gyx10a;
import net.one97.paytm.upi.HicDZW;
import net.one97.paytm.upi.QChIE25g;
import net.one97.paytm.upi.VI3TfJlk;
import net.one97.paytm.upi.transaction.referral.UpiReferralActivity;
import p689wk.VVpVRy;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J!\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u0003J\r\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\u0003J)\u0010$\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J%\u0010)\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*J'\u0010.\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+2\u0006\u0010&\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0006¢\u0006\u0004\b0\u0010\u0003J\r\u00101\u001a\u00020\u0006¢\u0006\u0004\b1\u0010\u0003J\r\u00102\u001a\u00020\u0006¢\u0006\u0004\b2\u0010\u0003J\u0015\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u00020\n¢\u0006\u0004\b4\u00105R\u001a\u0010:\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010=\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\b<\u00109R\u001a\u0010@\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\b>\u00107\u001a\u0004\b?\u00109R\u001a\u0010C\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\bB\u00109R\u001a\u0010F\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\bD\u00107\u001a\u0004\bE\u00109R\u001a\u0010I\u001a\u00020\f8\u0006X\u0086D¢\u0006\f\n\u0004\bG\u00107\u001a\u0004\bH\u00109R#\u0010P\u001a\n K*\u0004\u0018\u00010J0J8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR#\u0010U\u001a\n K*\u0004\u0018\u00010Q0Q8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010M\u001a\u0004\bS\u0010TR#\u0010X\u001a\n K*\u0004\u0018\u00010J0J8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bV\u0010M\u001a\u0004\bW\u0010OR#\u0010[\u001a\n K*\u0004\u0018\u00010J0J8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bY\u0010M\u001a\u0004\bZ\u0010OR#\u0010^\u001a\n K*\u0004\u0018\u00010J0J8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010M\u001a\u0004\b]\u0010OR#\u0010a\u001a\n K*\u0004\u0018\u00010J0J8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b_\u0010M\u001a\u0004\b`\u0010OR#\u0010d\u001a\n K*\u0004\u0018\u00010J0J8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bb\u0010M\u001a\u0004\bc\u0010OR#\u0010g\u001a\n K*\u0004\u0018\u00010Q0Q8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\be\u0010M\u001a\u0004\bf\u0010TR#\u0010j\u001a\n K*\u0004\u0018\u00010Q0Q8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bh\u0010M\u001a\u0004\bi\u0010TR#\u0010m\u001a\n K*\u0004\u0018\u00010Q0Q8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bk\u0010M\u001a\u0004\bl\u0010TR#\u0010r\u001a\n K*\u0004\u0018\u00010n0n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bo\u0010M\u001a\u0004\bp\u0010qR\"\u0010x\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010\bR$\u0010|\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010t\u001a\u0004\bz\u0010v\"\u0004\b{\u0010\bR\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010}8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007f¨\u0006\u0081\u0001"}, d2 = {"Lnet/one97/paytm/upi/transaction/referral/UpiReferralActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "destination", "", "gYrer6", "(Ljava/lang/String;)V", "v8p4FNN", "", "isToShowNetworkDialog", "", "action", "dUMDR3", "(ZLjava/lang/Integer;)V", "nQhc4EwB", "(Ljava/lang/Integer;)V", "Landroid/text/Spanned;", "t6vEnjR", "()Landroid/text/Spanned;", "xcLzV", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initViews", "jbJcSKo", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "context", "packageName", "msg", "fl0uGCpi", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/app/Activity;", "actvity", "title", "iKLSkMU1", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "uvpAZ", "sKXAQ1t", "dJso1", "doShow", "pnM8H", "(Z)V", "njNibPNp", "I", "getBRANCH_LOGIN_REQUEST_CODE", "()I", "BRANCH_LOGIN_REQUEST_CODE", "vo5p9AUA", "getACTION_FACEBOOK_CLICK", "ACTION_FACEBOOK_CLICK", "gmzPK", "getACTION_WHATSAPP_CLICK", "ACTION_WHATSAPP_CLICK", "zYD7SXW6", "getACTION_TWITTER_CLICK", "ACTION_TWITTER_CLICK", "xINpNt2d", "getACTION_MESSENGER_CLICK", "ACTION_MESSENGER_CLICK", "fdmP9GD", "getACTION_INVITE_CLICK", "ACTION_INVITE_CLICK", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "vskcqLTQ", "Lkotlin/Lazy;", "utI2b6", "()Landroid/widget/ImageView;", "backIv", "Landroid/widget/TextView;", "pz7TsV", "pLwVUFgf", "()Landroid/widget/TextView;", "inviteBtn", "dNE3s", "pJRO5", "moreBtn", "i2VlO", "rVVCuD", "facebookBtn", "zigsCJW", "j22Ow9vN", "whatsappBtn", "ca3iT", "rpQQ1bZ", "twitterBtn", "bBHqyf", "lMYBjm1Z", "MessengerBtn", "xnFvJEz", "getTitleTv", "titleTv", "cOkM2", "rIHX3", "descTv", "sRtu3PUY", "fuOP47Cb", "tncTv", "Lcom/airbnb/lottie/LottieAnimationView;", "ytgMq", "getInviteLav", "()Lcom/airbnb/lottie/LottieAnimationView;", "inviteLav", "lw3QOa", "Ljava/lang/String;", "getSharingContent", "()Ljava/lang/String;", "pShAnnp", "sharingContent", "qLTwSRg", "getSharingTitle", "setSharingTitle", "sharingTitle", "Landroid/app/Dialog;", "kEFka3", "Landroid/app/Dialog;", "mProgressDialogNoText", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiReferralActivity extends PaytmActivity {

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public Dialog mProgressDialogNoText;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final int ACTION_FACEBOOK_CLICK;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final int BRANCH_LOGIN_REQUEST_CODE = 201;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int ACTION_WHATSAPP_CLICK = 1;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final int ACTION_TWITTER_CLICK = 2;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final int ACTION_MESSENGER_CLICK = 3;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final int ACTION_INVITE_CLICK = 4;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy backIv = LazyKt.lazy(new Function0() { // from class: cp.JmXmcSi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiReferralActivity.jjhZYMmG(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy inviteBtn = LazyKt.lazy(new Function0() { // from class: cp.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiReferralActivity.d2pAT(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy moreBtn = LazyKt.lazy(new Function0() { // from class: cp.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiReferralActivity.jMJwZ(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy facebookBtn = LazyKt.lazy(new Function0() { // from class: cp.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiReferralActivity.qfNLGfG(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy whatsappBtn = LazyKt.lazy(new Function0() { // from class: cp.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiReferralActivity.pWVfDNv(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy twitterBtn = LazyKt.lazy(new Function0() { // from class: cp.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiReferralActivity.aYNvW(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy MessengerBtn = LazyKt.lazy(new Function0() { // from class: cp.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiReferralActivity.rNBr2J6(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy titleTv = LazyKt.lazy(new Function0() { // from class: cp.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiReferralActivity.cVesuPTl(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Lazy descTv = LazyKt.lazy(new Function0() { // from class: cp.JQAVH
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiReferralActivity.xDFeab8G(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy tncTv = LazyKt.lazy(new Function0() { // from class: cp.Lx1jI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiReferralActivity.idA9qq(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final Lazy inviteLav = LazyKt.lazy(new Function0() { // from class: cp.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UpiReferralActivity.kZTVc(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String sharingContent = "";

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public String sharingTitle = "";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH {
        public final /* synthetic */ Integer aXYSYCVY;
        public final /* synthetic */ boolean eLbhX59K;

        public MY3jR(Integer num, boolean z10) {
            this.aXYSYCVY = num;
            this.eLbhX59K = z10;
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void eszJ2B0a(SFMiYa sFMiYa) {
            UpiReferralActivity.this.pnM8H(false);
            if (sFMiYa instanceof UvR31Td) {
                UvR31Td uvR31Td = (UvR31Td) sFMiYa;
                if (StringsKt.equals(uvR31Td.getStatus(), "success", true)) {
                    UpiReferralActivity.this.pShAnnp(uvR31Td.getReferralContent() + "\n" + uvR31Td.getReferralUrl());
                    Integer num = this.aXYSYCVY;
                    if (num != null) {
                        UpiReferralActivity.this.nQhc4EwB(Integer.valueOf(num.intValue()));
                    }
                }
            }
        }

        @Override // net.one97.paytm.pluginupi.common.repository.JQAVH
        public void onError(N1vNRFSd n1vNRFSd) {
            UpiReferralActivity.this.pnM8H(false);
            if ((n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null) == null || !n1vNRFSd.getmErrorCode().equals(p497q7.SFMiYa.NETWORK_ERROR_CODE)) {
                Toast.makeText(UpiReferralActivity.this, Gyx10a.upi_some_went_wrong, 0).show();
            } else if (this.eLbhX59K) {
                UpiReferralActivity upiReferralActivity = UpiReferralActivity.this;
                IMpOqqn.rjljd6i(upiReferralActivity, upiReferralActivity.getString(Gyx10a.no_connection), UpiReferralActivity.this.getString(Gyx10a.no_internet_new_message));
            }
        }
    }

    public static final ImageView aYNvW(UpiReferralActivity upiReferralActivity) {
        return (ImageView) upiReferralActivity.findViewById(Bv3FS.iv_twitter);
    }

    public static final void b1ifR025(UpiReferralActivity upiReferralActivity, View view) {
        upiReferralActivity.gYrer6("whatsapp");
        if (upiReferralActivity.sharingContent.length() == 0) {
            upiReferralActivity.dUMDR3(true, Integer.valueOf(upiReferralActivity.ACTION_WHATSAPP_CLICK));
        } else {
            upiReferralActivity.sKXAQ1t();
        }
    }

    public static final TextView cVesuPTl(UpiReferralActivity upiReferralActivity) {
        return (TextView) upiReferralActivity.findViewById(Bv3FS.tv_referral_title);
    }

    public static final TextView d2pAT(UpiReferralActivity upiReferralActivity) {
        return (TextView) upiReferralActivity.findViewById(Bv3FS.btn_invite);
    }

    public static final void e6J7pX(UpiReferralActivity upiReferralActivity, View view) {
        upiReferralActivity.finish();
    }

    public static final void fUgw8K(UpiReferralActivity upiReferralActivity, View view) {
        if (upiReferralActivity.sharingContent.length() == 0) {
            upiReferralActivity.dUMDR3(true, Integer.valueOf(upiReferralActivity.ACTION_INVITE_CLICK));
        } else {
            upiReferralActivity.v8p4FNN();
        }
    }

    public static final TextView idA9qq(UpiReferralActivity upiReferralActivity) {
        return (TextView) upiReferralActivity.findViewById(Bv3FS.tv_tnc);
    }

    public static final void jLPNJQ(UpiReferralActivity upiReferralActivity, View view) {
        upiReferralActivity.gYrer6("messenger");
        if (upiReferralActivity.sharingContent.length() == 0) {
            upiReferralActivity.dUMDR3(true, Integer.valueOf(upiReferralActivity.ACTION_MESSENGER_CLICK));
        } else {
            upiReferralActivity.xcLzV();
        }
    }

    public static final ImageView jMJwZ(UpiReferralActivity upiReferralActivity) {
        return (ImageView) upiReferralActivity.findViewById(Bv3FS.iv_more_logo);
    }

    public static final ImageView jjhZYMmG(UpiReferralActivity upiReferralActivity) {
        return (ImageView) upiReferralActivity.findViewById(Bv3FS.iv_back_arrow);
    }

    public static final LottieAnimationView kZTVc(UpiReferralActivity upiReferralActivity) {
        return (LottieAnimationView) upiReferralActivity.findViewById(Bv3FS.iv_referral_img);
    }

    public static final void lCjgB6Qn(BottomSheetDialog bottomSheetDialog, View view) {
        bottomSheetDialog.dismiss();
    }

    public static final ImageView pWVfDNv(UpiReferralActivity upiReferralActivity) {
        return (ImageView) upiReferralActivity.findViewById(Bv3FS.iv_whatsapp);
    }

    public static final void qOG2riO(UpiReferralActivity upiReferralActivity, View view) {
        upiReferralActivity.gYrer6("twitter");
        if (upiReferralActivity.sharingContent.length() == 0) {
            upiReferralActivity.dUMDR3(true, Integer.valueOf(upiReferralActivity.ACTION_TWITTER_CLICK));
        } else {
            upiReferralActivity.dJso1();
        }
    }

    public static final ImageView qfNLGfG(UpiReferralActivity upiReferralActivity) {
        return (ImageView) upiReferralActivity.findViewById(Bv3FS.iv_facebook);
    }

    public static final ImageView rNBr2J6(UpiReferralActivity upiReferralActivity) {
        return (ImageView) upiReferralActivity.findViewById(Bv3FS.iv_messenger);
    }

    public static final void v5dmPkk(UpiReferralActivity upiReferralActivity, View view) {
        upiReferralActivity.gYrer6(p497q7.SFMiYa.FACEBOOK);
        if (upiReferralActivity.sharingContent.length() == 0) {
            upiReferralActivity.dUMDR3(true, Integer.valueOf(upiReferralActivity.ACTION_FACEBOOK_CLICK));
        } else {
            upiReferralActivity.uvpAZ();
        }
    }

    public static final void vuQglJb(UpiReferralActivity upiReferralActivity, View view) {
        upiReferralActivity.gYrer6("more");
        if (upiReferralActivity.sharingContent.length() == 0) {
            upiReferralActivity.dUMDR3(true, Integer.valueOf(upiReferralActivity.ACTION_INVITE_CLICK));
        } else {
            upiReferralActivity.v8p4FNN();
        }
    }

    public static final void wF4dOnYr(UpiReferralActivity upiReferralActivity, View view) {
        upiReferralActivity.jbJcSKo();
    }

    public static final void x1WJE9FH(UpiReferralActivity upiReferralActivity) {
        View viewFindViewById = upiReferralActivity.findViewById(Bv3FS.iv_referral_img);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        ((LottieAnimationView) viewFindViewById).playAnimation();
    }

    public static final TextView xDFeab8G(UpiReferralActivity upiReferralActivity) {
        return (TextView) upiReferralActivity.findViewById(Bv3FS.tv_referral_desc);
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

    public final void dJso1() {
        String TW_PACKAGE_NAME = AXWzg4r.eLbhX59K;
        Intrinsics.checkNotNullExpressionValue(TW_PACKAGE_NAME, "TW_PACKAGE_NAME");
        fl0uGCpi(this, TW_PACKAGE_NAME, this.sharingContent);
    }

    public final void dUMDR3(boolean isToShowNetworkDialog, Integer action) {
        if (isToShowNetworkDialog) {
            pnM8H(true);
        }
        VVpVRy.egsKh(getApplicationContext()).eTQUrp(new MY3jR(action, isToShowNetworkDialog), "", "");
    }

    public final void fl0uGCpi(Context context, String packageName, String msg) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.setPackage(packageName);
        intent.putExtra("android.intent.extra.TEXT", msg);
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public final TextView fuOP47Cb() {
        return (TextView) this.tncTv.getValue();
    }

    public final void iKLSkMU1(Activity actvity, String context, String title) {
        Intrinsics.checkNotNullParameter(actvity, "actvity");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", context);
        intent.putExtra("android.intent.extra.SUBJECT", title);
        actvity.startActivity(Intent.createChooser(intent, "Share via"));
    }

    public final void initViews() {
        utI2b6().setOnClickListener(new View.OnClickListener() { // from class: cp.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiReferralActivity.e6J7pX(this.njNibPNp, view);
            }
        });
        pLwVUFgf().setOnClickListener(new View.OnClickListener() { // from class: cp.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiReferralActivity.fUgw8K(this.njNibPNp, view);
            }
        });
        pJRO5().setOnClickListener(new View.OnClickListener() { // from class: cp.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiReferralActivity.vuQglJb(this.njNibPNp, view);
            }
        });
        fuOP47Cb().setOnClickListener(new View.OnClickListener() { // from class: cp.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiReferralActivity.wF4dOnYr(this.njNibPNp, view);
            }
        });
        if (!net.one97.paytm.pluginupi.common.utils.VVpVRy.nyeBEo(this, AXWzg4r.eszJ2B0a)) {
            rVVCuD().setVisibility(8);
        }
        if (!net.one97.paytm.pluginupi.common.utils.VVpVRy.nyeBEo(this, AXWzg4r.eLbhX59K)) {
            rpQQ1bZ().setVisibility(8);
        }
        if (!net.one97.paytm.pluginupi.common.utils.VVpVRy.nyeBEo(this, AXWzg4r.aXYSYCVY)) {
            lMYBjm1Z().setVisibility(8);
        }
        if (!net.one97.paytm.pluginupi.common.utils.VVpVRy.nyeBEo(this, AXWzg4r.zDWsfFRp)) {
            j22Ow9vN().setVisibility(8);
        }
        rVVCuD().setOnClickListener(new View.OnClickListener() { // from class: cp.VI3TfJlk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiReferralActivity.v5dmPkk(this.njNibPNp, view);
            }
        });
        rpQQ1bZ().setOnClickListener(new View.OnClickListener() { // from class: cp.Gyx10a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiReferralActivity.qOG2riO(this.njNibPNp, view);
            }
        });
        j22Ow9vN().setOnClickListener(new View.OnClickListener() { // from class: cp.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiReferralActivity.b1ifR025(this.njNibPNp, view);
            }
        });
        lMYBjm1Z().setOnClickListener(new View.OnClickListener() { // from class: cp.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiReferralActivity.jLPNJQ(this.njNibPNp, view);
            }
        });
        rIHX3().setText(getString(Gyx10a.upi_invite_cashback_text));
        int i10 = Bv3FS.iv_referral_img;
        View viewFindViewById = findViewById(i10);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        ((LottieAnimationView) viewFindViewById).setAnimation(VI3TfJlk.upi_invite_and_earn);
        View viewFindViewById2 = findViewById(i10);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type com.airbnb.lottie.LottieAnimationView");
        ((LottieAnimationView) viewFindViewById2).setRepeatCount(-1);
        new Handler().postDelayed(new Runnable() { // from class: cp.AXWzg4r
            @Override // java.lang.Runnable
            public final void run() {
                UpiReferralActivity.x1WJE9FH(this.njNibPNp);
            }
        }, 50L);
    }

    public final ImageView j22Ow9vN() {
        return (ImageView) this.whatsappBtn.getValue();
    }

    public final void jbJcSKo() {
        View viewFindViewById;
        View viewInflate = getLayoutInflater().inflate(net.one97.paytm.upi.SFMiYa.offer_details_bottomsheet_lyt, (ViewGroup) null);
        final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        if (viewInflate != null) {
            bottomSheetDialog.setContentView(viewInflate);
        }
        bottomSheetDialog.show();
        TextView textView = viewInflate != null ? (TextView) viewInflate.findViewById(Bv3FS.tnc_text) : null;
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        if (textView != null) {
            textView.setText(t6vEnjR());
        }
        if (viewInflate == null || (viewFindViewById = viewInflate.findViewById(Bv3FS.close)) == null) {
            return;
        }
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: cp.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiReferralActivity.lCjgB6Qn(bottomSheetDialog, view);
            }
        });
    }

    public final ImageView lMYBjm1Z() {
        return (ImageView) this.MessengerBtn.getValue();
    }

    public final void nQhc4EwB(Integer action) {
        int i10 = this.ACTION_INVITE_CLICK;
        if (action != null && action.intValue() == i10) {
            v8p4FNN();
            return;
        }
        if (TextUtils.isEmpty(this.sharingContent)) {
            return;
        }
        int i11 = this.ACTION_WHATSAPP_CLICK;
        if (action != null && action.intValue() == i11) {
            sKXAQ1t();
            return;
        }
        int i12 = this.ACTION_FACEBOOK_CLICK;
        if (action != null && action.intValue() == i12) {
            uvpAZ();
            return;
        }
        int i13 = this.ACTION_TWITTER_CLICK;
        if (action != null && action.intValue() == i13) {
            dJso1();
            return;
        }
        int i14 = this.ACTION_MESSENGER_CLICK;
        if (action != null && action.intValue() == i14) {
            xcLzV();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == this.BRANCH_LOGIN_REQUEST_CODE && resultCode == -1) {
            v8p4FNN();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(net.one97.paytm.upi.SFMiYa.activity_upi_referral);
        ZTkvew3.gbFHS2(getResources().getColor(HicDZW.white), this);
        Qq2TyU2J.dUI84("/bhim-upi/referral", "TPAP_UPI", this);
        Qq2TyU2J.aXYSYCVY(this, "upi_onb_v1", "screen_open", "", "", "", "/upi_profile_invitiation_screen", "paytm");
        initViews();
        dUMDR3(false, null);
    }

    public final ImageView pJRO5() {
        return (ImageView) this.moreBtn.getValue();
    }

    public final TextView pLwVUFgf() {
        return (TextView) this.inviteBtn.getValue();
    }

    public final void pShAnnp(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sharingContent = str;
    }

    public final void pnM8H(boolean doShow) {
        Dialog dialog;
        Dialog dialog2;
        Dialog dialog3;
        if (!doShow) {
            if (isFinishing() || (dialog = this.mProgressDialogNoText) == null) {
                return;
            }
            Intrinsics.checkNotNull(dialog);
            if (!dialog.isShowing() || (dialog2 = this.mProgressDialogNoText) == null) {
                return;
            }
            dialog2.dismiss();
            return;
        }
        if (this.mProgressDialogNoText == null) {
            this.mProgressDialogNoText = net.one97.paytm.pluginupi.common.utils.VVpVRy.c1pvtY(this);
        }
        Dialog dialog4 = this.mProgressDialogNoText;
        if (dialog4 != null) {
            Intrinsics.checkNotNull(dialog4);
            if (dialog4.isShowing() || (dialog3 = this.mProgressDialogNoText) == null) {
                return;
            }
            dialog3.show();
        }
    }

    public final TextView rIHX3() {
        return (TextView) this.descTv.getValue();
    }

    public final ImageView rVVCuD() {
        return (ImageView) this.facebookBtn.getValue();
    }

    public final ImageView rpQQ1bZ() {
        return (ImageView) this.twitterBtn.getValue();
    }

    public final void sKXAQ1t() {
        String WT_PACKAGE_NAME = AXWzg4r.zDWsfFRp;
        Intrinsics.checkNotNullExpressionValue(WT_PACKAGE_NAME, "WT_PACKAGE_NAME");
        fl0uGCpi(this, WT_PACKAGE_NAME, this.sharingContent);
    }

    public final Spanned t6vEnjR() {
        return Html.fromHtml(UpiGTMLoader.pv6OM().nMgzJAb(), 0);
    }

    public final ImageView utI2b6() {
        return (ImageView) this.backIv.getValue();
    }

    public final void uvpAZ() {
        String FACEBOOK_PACKAGE_NAME = AXWzg4r.eszJ2B0a;
        Intrinsics.checkNotNullExpressionValue(FACEBOOK_PACKAGE_NAME, "FACEBOOK_PACKAGE_NAME");
        fl0uGCpi(this, FACEBOOK_PACKAGE_NAME, this.sharingContent);
    }

    public final void v8p4FNN() {
        if (this.sharingContent.length() == 0) {
            dUMDR3(true, Integer.valueOf(this.ACTION_INVITE_CLICK));
        } else {
            iKLSkMU1(this, this.sharingContent, this.sharingTitle);
        }
        Qq2TyU2J.aXYSYCVY(this, "paytm_bhim_upi", "invite_button_clicked", null, null, null, "/bhim-upi/referral", "TPAP_UPI");
    }

    public final void xcLzV() {
        String defaultSmsPackage = Telephony.Sms.getDefaultSmsPackage(this);
        if (defaultSmsPackage != null) {
            fl0uGCpi(this, defaultSmsPackage, this.sharingContent);
        }
    }

    public final void gYrer6(String destination) {
        Qq2TyU2J.aXYSYCVY(this, lkIInf.FNFirau, "invite_button_clicked", destination, "", "", "/upi_profile_invitiation_screen", "paytm");
    }
}
