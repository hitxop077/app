package Ei;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.CJRAppUtility;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import net.one97.paytm.R;
import net.one97.paytm.common.entity.auth.WebLogin;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.LksRT6;
import net.one97.paytm.phoenix.util.QChIE25g;
import net.one97.paytm.phoenix.viewmodel.PhoenixViewModel;
import net.one97.paytm.utils.O0DWnU;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ª\u00012\u00020\u00012\u00020\u0002:\u0002«\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J)\u0010.\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b0\u00101R$\u00109\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010\u0013R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010J\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00104\u001a\u0004\bH\u00106\"\u0004\bI\u00108R$\u0010R\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010V\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bS\u00104\u001a\u0004\bT\u00106\"\u0004\bU\u00108R\"\u0010Z\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u00104\u001a\u0004\bX\u00106\"\u0004\bY\u00108R$\u0010b\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR$\u0010f\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010]\u001a\u0004\bd\u0010_\"\u0004\be\u0010aR$\u0010j\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010]\u001a\u0004\bh\u0010_\"\u0004\bi\u0010aR$\u0010n\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010]\u001a\u0004\bl\u0010_\"\u0004\bm\u0010aR$\u0010r\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010]\u001a\u0004\bp\u0010_\"\u0004\bq\u0010aR$\u0010v\u001a\u0004\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010]\u001a\u0004\bt\u0010_\"\u0004\bu\u0010aR$\u0010z\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010M\u001a\u0004\bx\u0010O\"\u0004\by\u0010QR'\u0010\u0082\u0001\u001a\u0004\u0018\u00010{8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R(\u0010\u0086\u0001\u001a\u0004\u0018\u00010K8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010M\u001a\u0005\b\u0084\u0001\u0010O\"\u0005\b\u0085\u0001\u0010QR,\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R,\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R!\u0010\u009c\u0001\u001a\u00030\u0097\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R'\u0010£\u0001\u001a\r \u009e\u0001*\u0005\u0018\u00010\u009d\u00010\u009d\u00018\u0006¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R\u001d\u0010©\u0001\u001a\u00030¤\u00018\u0006¢\u0006\u0010\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001¨\u0006¬\u0001"}, d2 = {"LEi/Jg4Z0Io9;", "Lsd/W7Cnq5;", "LSi/NUIvmoc;", "<init>", "()V", "", "tGEOvI2", "Landroid/view/View;", SFConstants.VIEW, "zQo6G", "(Landroid/view/View;)V", "l67YuttP", "Landroidx/fragment/app/VVpVRy;", "fragment", "wfoNLtWI", "(Landroidx/fragment/app/VVpVRy;)V", "LFi/RFQ3AA8;", "bridgeCtx", "aDAs2Wj", "(LFi/RFQ3AA8;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getTheme", "()I", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "Lnet/one97/paytm/phoenix/api/H5Event;", GAUtil.EVENT, "Landroid/app/Activity;", "activity", "LPi/MY3jR;", "archServiceProviderImpl", "lJEvO", "(Lnet/one97/paytm/phoenix/api/H5Event;Landroid/app/Activity;LPi/MY3jR;)V", "um2Aw", "(Lnet/one97/paytm/phoenix/api/H5Event;)V", "", "njNibPNp", "Ljava/lang/String;", "ncaY0ovd", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", "appName", "vo5p9AUA", "LFi/RFQ3AA8;", "eKMa02P", "()LFi/RFQ3AA8;", "setBridgeCtx", "Lorg/json/JSONObject;", "gmzPK", "Lorg/json/JSONObject;", "awwDYus", "()Lorg/json/JSONObject;", "setDataObj", "(Lorg/json/JSONObject;)V", "dataObj", "zYD7SXW6", "kizXFy", "setAppUniqueId", "appUniqueId", "Landroid/widget/TextView;", "xINpNt2d", "Landroid/widget/TextView;", "rVUZ0kT", "()Landroid/widget/TextView;", "setTvRequestOtp", "(Landroid/widget/TextView;)V", "tvRequestOtp", "fdmP9GD", "cHqesYC", "zHXKq7", "stateToken", "vskcqLTQ", "yhZm6", "setApiType", "apiType", "Landroid/widget/EditText;", "pz7TsV", "Landroid/widget/EditText;", "getEtOtp1", "()Landroid/widget/EditText;", "setEtOtp1", "(Landroid/widget/EditText;)V", "etOtp1", "dNE3s", "getEtOtp2", "setEtOtp2", "etOtp2", "i2VlO", "getEtOtp3", "setEtOtp3", "etOtp3", "zigsCJW", "getEtOtp4", "setEtOtp4", "etOtp4", "ca3iT", "getEtOtp5", "setEtOtp5", "etOtp5", "bBHqyf", "getEtOtp6", "setEtOtp6", "etOtp6", "xnFvJEz", "getTvDescription", "setTvDescription", "tvDescription", "Landroid/widget/Button;", "cOkM2", "Landroid/widget/Button;", "nZA6mbkU", "()Landroid/widget/Button;", "setBtnContinue", "(Landroid/widget/Button;)V", "btnContinue", "sRtu3PUY", "bPMWP", "setTvOtpField", "tvOtpField", "Lcom/airbnb/lottie/LottieAnimationView;", "ytgMq", "Lcom/airbnb/lottie/LottieAnimationView;", "sxFvHXY", "()Lcom/airbnb/lottie/LottieAnimationView;", "setMLoader", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "mLoader", "Landroid/widget/RelativeLayout;", "lw3QOa", "Landroid/widget/RelativeLayout;", "xdu68", "()Landroid/widget/RelativeLayout;", "setRl_loader_parent", "(Landroid/widget/RelativeLayout;)V", "rl_loader_parent", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "qLTwSRg", "Lkotlin/Lazy;", "eYV4OT", "()Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "phoenixViewModel", "Landroid/os/CountDownTimer;", "kotlin.jvm.PlatformType", "kEFka3", "Landroid/os/CountDownTimer;", "y2LsG", "()Landroid/os/CountDownTimer;", "timer", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "nhkrxQ", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "getListener", "()Lcom/paytm/network/listener/PaytmCommonApiListener;", "listener", "gzG2nSGx", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Jg4Z0Io9 extends p562sd.W7Cnq5 implements Si.NUIvmoc {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public EditText etOtp6;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public Button btnContinue;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public EditText etOtp5;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public EditText etOtp2;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public EditText etOtp3;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public RelativeLayout rl_loader_parent;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String appName;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public EditText etOtp1;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextView tvOtpField;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Fi.RFQ3AA8 bridgeCtx;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView tvRequestOtp;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public TextView tvDescription;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public LottieAnimationView mLoader;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public EditText etOtp4;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int aunfN = 8;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public JSONObject dataObj = new JSONObject();

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String appUniqueId = "";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String stateToken = "";

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String apiType = "";

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy phoenixViewModel = LazyKt.lazy(new Function0() { // from class: Ei.NUIvmoc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Jg4Z0Io9.dtqdTx(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final CountDownTimer timer = new RFQ3AA8().start();

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final PaytmCommonApiListener listener = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements PaytmCommonApiListener {
        public AAnYcst() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            TextView tvOtpField = Jg4Z0Io9.this.getTvOtpField();
            if (tvOtpField != null) {
                tvOtpField.setVisibility(4);
            }
            TextView tvRequestOtp = Jg4Z0Io9.this.getTvRequestOtp();
            if (tvRequestOtp != null) {
                tvRequestOtp.setVisibility(0);
            }
            TextView tvRequestOtp2 = Jg4Z0Io9.this.getTvRequestOtp();
            if (tvRequestOtp2 != null) {
                tvRequestOtp2.setText(Jg4Z0Io9.this.getResources().getString(R.string.jr_h5_ResendOTP));
            }
            Context context = Jg4Z0Io9.this.getContext();
            if (context != null) {
                int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.paytm_blue);
                TextView tvRequestOtp3 = Jg4Z0Io9.this.getTvRequestOtp();
                if (tvRequestOtp3 != null) {
                    tvRequestOtp3.setTextColor(iELbhX59K);
                }
            }
            RelativeLayout rl_loader_parent = Jg4Z0Io9.this.getRl_loader_parent();
            if (rl_loader_parent != null) {
                rl_loader_parent.setVisibility(8);
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(Jg4Z0Io9.this.getMLoader());
            Button btnContinue = Jg4Z0Io9.this.getBtnContinue();
            if (btnContinue != null) {
                btnContinue.setBackground(Jg4Z0Io9.this.getResources().getDrawable(R.drawable.ph5_bottom_sheet_corners));
            }
            if (i10 == 410) {
                Jg4Z0Io9.this.dismiss();
                Jg4Z0Io9.this.getTimer().cancel();
                QChIE25g.eszJ2B0a.dUI84(Jg4Z0Io9.this);
            } else {
                Jg4Z0Io9.this.dismiss();
                Jg4Z0Io9.this.getTimer().cancel();
                Bv3FS bv3FSEszJ2B0a = Bv3FS.INSTANCE.eszJ2B0a(Jg4Z0Io9.this.getAppName(), "OTPScreen", Jg4Z0Io9.this.getDataObj(), Jg4Z0Io9.this.getAppUniqueId(), "");
                bv3FSEszJ2B0a.zQo6G(Jg4Z0Io9.this.getBridgeCtx());
                Jg4Z0Io9.this.wfoNLtWI(bv3FSEszJ2B0a);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel dataModel) {
            Resources resources;
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            RelativeLayout rl_loader_parent = Jg4Z0Io9.this.getRl_loader_parent();
            if (rl_loader_parent != null) {
                rl_loader_parent.setVisibility(8);
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(Jg4Z0Io9.this.getMLoader());
            Jg4Z0Io9.this.getTimer().start();
            Button btnContinue = Jg4Z0Io9.this.getBtnContinue();
            if (btnContinue != null) {
                btnContinue.setBackground(Jg4Z0Io9.this.getResources().getDrawable(R.drawable.ph5_bottom_sheet_corners));
            }
            byte[] data = dataModel.getNetworkResponse().data;
            Intrinsics.checkNotNullExpressionValue(data, "data");
            JSONObject jSONObject = new JSONObject(new String(data, Charsets.UTF_8));
            jSONObject.opt("message").toString();
            Object objOpt = jSONObject.opt("responseCode");
            if (TextUtils.isEmpty(Jg4Z0Io9.this.getStateToken())) {
                if (!Intrinsics.areEqual(objOpt, WebLogin.RESPONSE_CODE_SUCCESS)) {
                    if (Intrinsics.areEqual(objOpt, "531")) {
                        Jg4Z0Io9.this.l67YuttP();
                        return;
                    }
                    Jg4Z0Io9.this.dismiss();
                    Jg4Z0Io9.this.getTimer().cancel();
                    Bv3FS bv3FSEszJ2B0a = Bv3FS.INSTANCE.eszJ2B0a(Jg4Z0Io9.this.getAppName(), "OTPScreen", Jg4Z0Io9.this.getDataObj(), Jg4Z0Io9.this.getAppUniqueId(), "");
                    bv3FSEszJ2B0a.zQo6G(Jg4Z0Io9.this.getBridgeCtx());
                    Jg4Z0Io9.this.wfoNLtWI(bv3FSEszJ2B0a);
                    Objects.toString(objOpt);
                    return;
                }
                Jg4Z0Io9.this.zHXKq7(jSONObject.optString("state"));
                TextView tvOtpField = Jg4Z0Io9.this.getTvOtpField();
                if (tvOtpField != null) {
                    tvOtpField.setVisibility(0);
                }
                TextView tvOtpField2 = Jg4Z0Io9.this.getTvOtpField();
                if (tvOtpField2 != null) {
                    tvOtpField2.setText(Jg4Z0Io9.this.getResources().getString(R.string.jr_h5_OTPisSentToMobile));
                }
                Context context = Jg4Z0Io9.this.getContext();
                if (context != null) {
                    int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_gray);
                    TextView tvOtpField3 = Jg4Z0Io9.this.getTvOtpField();
                    if (tvOtpField3 != null) {
                        tvOtpField3.setTextColor(iELbhX59K);
                    }
                }
                Objects.toString(objOpt);
                return;
            }
            if (!Intrinsics.areEqual(Jg4Z0Io9.this.getApiType(), "VALIDATE")) {
                if (objOpt.equals("708")) {
                    Jg4Z0Io9.this.l67YuttP();
                    return;
                }
                TextView tvOtpField4 = Jg4Z0Io9.this.getTvOtpField();
                if (tvOtpField4 != null) {
                    tvOtpField4.setVisibility(0);
                }
                TextView tvOtpField5 = Jg4Z0Io9.this.getTvOtpField();
                if (tvOtpField5 != null) {
                    tvOtpField5.setText(Jg4Z0Io9.this.getResources().getString(R.string.jr_h5_OTPisSentToMobile));
                }
                TextView tvRequestOtp = Jg4Z0Io9.this.getTvRequestOtp();
                if (tvRequestOtp != null) {
                    tvRequestOtp.setVisibility(0);
                }
                TextView tvRequestOtp2 = Jg4Z0Io9.this.getTvRequestOtp();
                if (tvRequestOtp2 != null) {
                    tvRequestOtp2.setText(Jg4Z0Io9.this.getResources().getString(R.string.jr_h5_ResendOTP));
                }
                Context context2 = Jg4Z0Io9.this.getContext();
                if (context2 != null) {
                    int iELbhX59K2 = fc6oya3h.RFQ3AA8.eLbhX59K(context2, R.color.color_gray);
                    TextView tvOtpField6 = Jg4Z0Io9.this.getTvOtpField();
                    if (tvOtpField6 != null) {
                        tvOtpField6.setTextColor(iELbhX59K2);
                    }
                }
                Context context3 = Jg4Z0Io9.this.getContext();
                if (context3 != null) {
                    int iELbhX59K3 = fc6oya3h.RFQ3AA8.eLbhX59K(context3, R.color.paytm_blue);
                    TextView tvRequestOtp3 = Jg4Z0Io9.this.getTvRequestOtp();
                    if (tvRequestOtp3 != null) {
                        tvRequestOtp3.setTextColor(iELbhX59K3);
                        return;
                    }
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(objOpt, WebLogin.RESPONSE_CODE_SUCCESS)) {
                Jg4Z0Io9.this.zHXKq7(jSONObject.optString("state"));
                Jg4Z0Io9.this.dismiss();
                Jg4Z0Io9.this.getTimer().cancel();
                Gyx10a.Companion companion = Gyx10a.INSTANCE;
                Object objOpt2 = jSONObject.opt("state");
                Intrinsics.checkNotNull(objOpt2, "null cannot be cast to non-null type kotlin.String");
                Gyx10a gyx10aEszJ2B0a = companion.eszJ2B0a((String) objOpt2, Jg4Z0Io9.this.getAppName(), Jg4Z0Io9.this.getDataObj(), Jg4Z0Io9.this.getAppUniqueId());
                gyx10aEszJ2B0a.wfoNLtWI(Jg4Z0Io9.this.getBridgeCtx());
                Jg4Z0Io9.this.wfoNLtWI(gyx10aEszJ2B0a);
                Objects.toString(objOpt);
                return;
            }
            if (!Intrinsics.areEqual(objOpt, "403")) {
                if (Intrinsics.areEqual(objOpt, "708")) {
                    Jg4Z0Io9.this.l67YuttP();
                    return;
                }
                Jg4Z0Io9.this.dismiss();
                Jg4Z0Io9.this.getTimer().cancel();
                Bv3FS bv3FSEszJ2B0a2 = Bv3FS.INSTANCE.eszJ2B0a(Jg4Z0Io9.this.getAppName(), "OTPScreen", Jg4Z0Io9.this.getDataObj(), Jg4Z0Io9.this.getAppUniqueId(), "");
                bv3FSEszJ2B0a2.zQo6G(Jg4Z0Io9.this.getBridgeCtx());
                Jg4Z0Io9.this.wfoNLtWI(bv3FSEszJ2B0a2);
                Objects.toString(objOpt);
                return;
            }
            TextView tvOtpField7 = Jg4Z0Io9.this.getTvOtpField();
            if (tvOtpField7 != null) {
                tvOtpField7.setVisibility(0);
            }
            TextView tvOtpField8 = Jg4Z0Io9.this.getTvOtpField();
            if (tvOtpField8 != null) {
                tvOtpField8.setText(Jg4Z0Io9.this.getResources().getString(R.string.jr_h5_IncorrectOTP));
            }
            Context context4 = Jg4Z0Io9.this.getContext();
            if (context4 != null && (resources = context4.getResources()) != null) {
                int color = resources.getColor(R.color.red);
                TextView tvOtpField9 = Jg4Z0Io9.this.getTvOtpField();
                if (tvOtpField9 != null) {
                    tvOtpField9.setTextColor(color);
                }
            }
            TextView tvRequestOtp4 = Jg4Z0Io9.this.getTvRequestOtp();
            if (tvRequestOtp4 != null) {
                tvRequestOtp4.setVisibility(0);
            }
            TextView tvRequestOtp5 = Jg4Z0Io9.this.getTvRequestOtp();
            if (tvRequestOtp5 != null) {
                tvRequestOtp5.setText(Jg4Z0Io9.this.getResources().getString(R.string.jr_h5_ResendOTP));
            }
            Context context5 = Jg4Z0Io9.this.getContext();
            if (context5 != null) {
                int iELbhX59K4 = fc6oya3h.RFQ3AA8.eLbhX59K(context5, R.color.paytm_blue);
                TextView tvRequestOtp6 = Jg4Z0Io9.this.getTvRequestOtp();
                if (tvRequestOtp6 != null) {
                    tvRequestOtp6.setTextColor(iELbhX59K4);
                }
            }
            Objects.toString(objOpt);
        }
    }

    /* JADX INFO: renamed from: Ei.Jg4Z0Io9$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Jg4Z0Io9 eszJ2B0a(String str, JSONObject dataObj, String appUniqueId) {
            Intrinsics.checkNotNullParameter(dataObj, "dataObj");
            Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
            Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9();
            Bundle bundle = new Bundle();
            bundle.putString("app_name", str);
            bundle.putString("data_obj", dataObj.toString());
            bundle.putString("app_unique_id", appUniqueId);
            jg4Z0Io9.setArguments(bundle);
            return jg4Z0Io9;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends CountDownTimer {
        public RFQ3AA8() {
            super(56000L, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            TextView tvOtpField = Jg4Z0Io9.this.getTvOtpField();
            if (tvOtpField != null) {
                tvOtpField.setVisibility(4);
            }
            TextView tvRequestOtp = Jg4Z0Io9.this.getTvRequestOtp();
            if (tvRequestOtp != null) {
                tvRequestOtp.setVisibility(0);
            }
            TextView tvRequestOtp2 = Jg4Z0Io9.this.getTvRequestOtp();
            if (tvRequestOtp2 != null) {
                tvRequestOtp2.setText(Jg4Z0Io9.this.getResources().getString(R.string.jr_h5_ResendOTP));
            }
            Context context = Jg4Z0Io9.this.getContext();
            if (context != null) {
                int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.paytm_blue);
                TextView tvRequestOtp3 = Jg4Z0Io9.this.getTvRequestOtp();
                if (tvRequestOtp3 != null) {
                    tvRequestOtp3.setTextColor(iELbhX59K);
                }
            }
            TextView tvRequestOtp4 = Jg4Z0Io9.this.getTvRequestOtp();
            if (tvRequestOtp4 != null) {
                tvRequestOtp4.setClickable(true);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            String string = Jg4Z0Io9.this.getResources().getString(R.string.jr_h5_requestOTP);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(j10 / ((long) 1000))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            TextView tvRequestOtp = Jg4Z0Io9.this.getTvRequestOtp();
            if (tvRequestOtp != null) {
                tvRequestOtp.setVisibility(0);
            }
            TextView tvRequestOtp2 = Jg4Z0Io9.this.getTvRequestOtp();
            if (tvRequestOtp2 != null) {
                tvRequestOtp2.setText(str);
            }
            Context context = Jg4Z0Io9.this.getContext();
            if (context != null) {
                int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_gray);
                TextView tvRequestOtp3 = Jg4Z0Io9.this.getTvRequestOtp();
                if (tvRequestOtp3 != null) {
                    tvRequestOtp3.setTextColor(iELbhX59K);
                }
            }
            TextView tvRequestOtp4 = Jg4Z0Io9.this.getTvRequestOtp();
            if (tvRequestOtp4 != null) {
                tvRequestOtp4.setClickable(false);
            }
        }
    }

    public static final PhoenixViewModel dtqdTx(Jg4Z0Io9 jg4Z0Io9) {
        return PhoenixViewModel.INSTANCE.getPhoenixViewModel(Si.MY3jR.rjljd6i(jg4Z0Io9));
    }

    private final PhoenixViewModel eYV4OT() {
        return (PhoenixViewModel) this.phoenixViewModel.getValue();
    }

    public static final void k5jtefQd(Jg4Z0Io9 jg4Z0Io9, View view) {
        if (CJRAppUtility.isNetworkAvailable(jg4Z0Io9.getContext())) {
            EditText editText = jg4Z0Io9.etOtp1;
            Editable text = editText != null ? editText.getText() : null;
            EditText editText2 = jg4Z0Io9.etOtp2;
            Editable text2 = editText2 != null ? editText2.getText() : null;
            EditText editText3 = jg4Z0Io9.etOtp3;
            Editable text3 = editText3 != null ? editText3.getText() : null;
            EditText editText4 = jg4Z0Io9.etOtp4;
            Editable text4 = editText4 != null ? editText4.getText() : null;
            EditText editText5 = jg4Z0Io9.etOtp5;
            Editable text5 = editText5 != null ? editText5.getText() : null;
            EditText editText6 = jg4Z0Io9.etOtp6;
            Editable text6 = editText6 != null ? editText6.getText() : null;
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) text);
            sb2.append((Object) text2);
            sb2.append((Object) text3);
            sb2.append((Object) text4);
            sb2.append((Object) text5);
            sb2.append((Object) text6);
            String string = sb2.toString();
            if (string.length() < 6) {
                TextView textView = jg4Z0Io9.tvOtpField;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = jg4Z0Io9.tvOtpField;
                if (textView2 != null) {
                    textView2.setText(jg4Z0Io9.getResources().getString(R.string.jr_h5_enterOTPProceed));
                }
                Context context = jg4Z0Io9.getContext();
                if (context != null) {
                    int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.red);
                    TextView textView3 = jg4Z0Io9.tvOtpField;
                    if (textView3 != null) {
                        textView3.setTextColor(iELbhX59K);
                    }
                }
            } else {
                RelativeLayout relativeLayout = jg4Z0Io9.rl_loader_parent;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(jg4Z0Io9.mLoader);
                jg4Z0Io9.apiType = "VALIDATE";
                TextView textView4 = jg4Z0Io9.tvOtpField;
                if (textView4 != null) {
                    textView4.setVisibility(4);
                }
                Context context2 = jg4Z0Io9.getContext();
                if (context2 != null) {
                    int iELbhX59K2 = fc6oya3h.RFQ3AA8.eLbhX59K(context2, R.color.color_gray);
                    TextView textView5 = jg4Z0Io9.tvOtpField;
                    if (textView5 != null) {
                        textView5.setTextColor(iELbhX59K2);
                    }
                }
                p323kg.RFQ3AA8.gA0EO(jg4Z0Io9.listener, string, jg4Z0Io9.stateToken, O0DWnU.oZ7qYn(jg4Z0Io9.getActivity()));
            }
        } else {
            Toast.makeText(jg4Z0Io9.getActivity(), jg4Z0Io9.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 0).show();
        }
        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Confirm OTP Tapped", jg4Z0Io9.eYV4OT().getPhoenixContainerData().wtGiK9b(), jg4Z0Io9.eYV4OT().getPhoenixContainerData().eTQUrp(), jg4Z0Io9.eYV4OT().getPhoenixContainerData().jdF33N(), "Mobile OTP", jg4Z0Io9.eYV4OT().getPhoenixContainerData().fk0tr());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l67YuttP() {
        dismiss();
        this.timer.cancel();
        Bv3FS bv3FSEszJ2B0a = Bv3FS.INSTANCE.eszJ2B0a(this.appName, "OTPLimitExceeded", this.dataObj, this.appUniqueId, "");
        bv3FSEszJ2B0a.zQo6G(this.bridgeCtx);
        wfoNLtWI(bv3FSEszJ2B0a);
    }

    public static final void oTNo2(Jg4Z0Io9 jg4Z0Io9, View view) {
        if (CJRAppUtility.isNetworkAvailable(jg4Z0Io9.getContext())) {
            RelativeLayout relativeLayout = jg4Z0Io9.rl_loader_parent;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(jg4Z0Io9.mLoader);
            jg4Z0Io9.apiType = "RESEND";
            p323kg.RFQ3AA8.mK94T(jg4Z0Io9.listener, jg4Z0Io9.stateToken, null);
        } else {
            Toast.makeText(jg4Z0Io9.getActivity(), jg4Z0Io9.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 0).show();
        }
        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Resend OTP Tapped", jg4Z0Io9.eYV4OT().getPhoenixContainerData().wtGiK9b(), jg4Z0Io9.eYV4OT().getPhoenixContainerData().eTQUrp(), jg4Z0Io9.eYV4OT().getPhoenixContainerData().jdF33N(), "Mobile OTP", jg4Z0Io9.eYV4OT().getPhoenixContainerData().fk0tr());
    }

    private final void tGEOvI2() {
        EditText editText = this.etOtp1;
        if (editText != null) {
            editText.addTextChangedListener(new net.one97.paytm.phoenix.util.Bv3FS(this.etOtp2, this.etOtp1, this.tvOtpField));
        }
        EditText editText2 = this.etOtp2;
        if (editText2 != null) {
            editText2.addTextChangedListener(new net.one97.paytm.phoenix.util.Bv3FS(this.etOtp3, this.etOtp1, this.tvOtpField));
        }
        EditText editText3 = this.etOtp3;
        if (editText3 != null) {
            editText3.addTextChangedListener(new net.one97.paytm.phoenix.util.Bv3FS(this.etOtp4, this.etOtp2, this.tvOtpField));
        }
        EditText editText4 = this.etOtp4;
        if (editText4 != null) {
            editText4.addTextChangedListener(new net.one97.paytm.phoenix.util.Bv3FS(this.etOtp5, this.etOtp3, this.tvOtpField));
        }
        EditText editText5 = this.etOtp5;
        if (editText5 != null) {
            editText5.addTextChangedListener(new net.one97.paytm.phoenix.util.Bv3FS(this.etOtp6, this.etOtp4, this.tvOtpField));
        }
        EditText editText6 = this.etOtp6;
        if (editText6 != null) {
            editText6.addTextChangedListener(new net.one97.paytm.phoenix.util.Bv3FS(this.etOtp6, this.etOtp5, this.tvOtpField));
        }
        EditText editText7 = this.etOtp1;
        if (editText7 != null) {
            editText7.setOnKeyListener(new net.one97.paytm.phoenix.util.Lx1jI(this.etOtp1, null));
        }
        EditText editText8 = this.etOtp2;
        if (editText8 != null) {
            editText8.setOnKeyListener(new net.one97.paytm.phoenix.util.Lx1jI(this.etOtp2, this.etOtp1));
        }
        EditText editText9 = this.etOtp3;
        if (editText9 != null) {
            editText9.setOnKeyListener(new net.one97.paytm.phoenix.util.Lx1jI(this.etOtp3, this.etOtp2));
        }
        EditText editText10 = this.etOtp4;
        if (editText10 != null) {
            editText10.setOnKeyListener(new net.one97.paytm.phoenix.util.Lx1jI(this.etOtp4, this.etOtp3));
        }
        EditText editText11 = this.etOtp5;
        if (editText11 != null) {
            editText11.setOnKeyListener(new net.one97.paytm.phoenix.util.Lx1jI(this.etOtp5, this.etOtp4));
        }
        EditText editText12 = this.etOtp6;
        if (editText12 != null) {
            editText12.setOnKeyListener(new net.one97.paytm.phoenix.util.Lx1jI(this.etOtp6, this.etOtp5));
        }
    }

    public static final void verQq(Jg4Z0Io9 jg4Z0Io9, View view) {
        jg4Z0Io9.timer.cancel();
        jg4Z0Io9.dismiss();
        LksRT6.MY3jR mY3jREszJ2B0a = LksRT6.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.aXYSYCVY(false);
        }
        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Skip Tapped", jg4Z0Io9.eYV4OT().getPhoenixContainerData().wtGiK9b(), jg4Z0Io9.eYV4OT().getPhoenixContainerData().eTQUrp(), jg4Z0Io9.eYV4OT().getPhoenixContainerData().jdF33N(), "Mobile OTP", jg4Z0Io9.eYV4OT().getPhoenixContainerData().fk0tr());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wfoNLtWI(androidx.fragment.app.VVpVRy fragment) {
        if (!isAdded() || getParentFragmentManager().ixFdeR()) {
            return;
        }
        fragment.show(getParentFragmentManager(), fragment.getTag());
    }

    private final void zQo6G(View view) {
        this.etOtp1 = (EditText) view.findViewById(R.id.etOtp1);
        this.etOtp2 = (EditText) view.findViewById(R.id.etOtp2);
        this.etOtp3 = (EditText) view.findViewById(R.id.etOtp3);
        this.etOtp4 = (EditText) view.findViewById(R.id.etOtp4);
        this.etOtp5 = (EditText) view.findViewById(R.id.etOtp5);
        this.etOtp6 = (EditText) view.findViewById(R.id.etOtp6);
        this.tvRequestOtp = (TextView) view.findViewById(R.id.tvRequestOtp);
        this.tvDescription = (TextView) view.findViewById(R.id.tvDescription);
        this.tvOtpField = (TextView) view.findViewById(R.id.tvOtpField);
        this.btnContinue = (Button) view.findViewById(R.id.btnContinue);
        this.mLoader = (LottieAnimationView) view.findViewById(R.id.lottie_loader);
        this.rl_loader_parent = (RelativeLayout) view.findViewById(R.id.rlLottieLoader);
    }

    public final void aDAs2Wj(Fi.RFQ3AA8 bridgeCtx) {
        this.bridgeCtx = bridgeCtx;
    }

    /* JADX INFO: renamed from: awwDYus, reason: from getter */
    public final JSONObject getDataObj() {
        return this.dataObj;
    }

    /* JADX INFO: renamed from: bPMWP, reason: from getter */
    public final TextView getTvOtpField() {
        return this.tvOtpField;
    }

    /* JADX INFO: renamed from: cHqesYC, reason: from getter */
    public final String getStateToken() {
        return this.stateToken;
    }

    /* JADX INFO: renamed from: eKMa02P, reason: from getter */
    public final Fi.RFQ3AA8 getBridgeCtx() {
        return this.bridgeCtx;
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return R.style.AppBottomSheetDialogTheme;
    }

    /* JADX INFO: renamed from: kizXFy, reason: from getter */
    public final String getAppUniqueId() {
        return this.appUniqueId;
    }

    @Override // Si.NUIvmoc
    public void lJEvO(H5Event event, Activity activity, Pi.MY3jR archServiceProviderImpl) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing() || !(activity instanceof FragmentActivity)) {
            return;
        }
        Jg4Z0Io9 jg4Z0Io9EszJ2B0a = INSTANCE.eszJ2B0a(this.appName, this.dataObj, this.appUniqueId);
        jg4Z0Io9EszJ2B0a.aDAs2Wj(this.bridgeCtx);
        wfoNLtWI(jg4Z0Io9EszJ2B0a);
    }

    /* JADX INFO: renamed from: nZA6mbkU, reason: from getter */
    public final Button getBtnContinue() {
        return this.btnContinue;
    }

    /* JADX INFO: renamed from: ncaY0ovd, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        this.timer.cancel();
        LksRT6.MY3jR mY3jREszJ2B0a = LksRT6.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.aXYSYCVY(false);
        }
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.appName = arguments.getString("app_name");
            String string = arguments.getString("data_obj");
            if (string == null) {
                string = "{}";
            }
            this.dataObj = new JSONObject(string);
            String string2 = arguments.getString("app_unique_id");
            if (string2 == null) {
                string2 = "";
            }
            this.appUniqueId = string2;
        }
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(dialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogOnCreateDialog;
        QChIE25g.eszJ2B0a.uYRSwDm(bottomSheetDialog);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        View viewInflate = inflater.inflate(R.layout.fragment_otp_bottom_sheet, container, false);
        Intrinsics.checkNotNull(viewInflate);
        zQo6G(viewInflate);
        tGEOvI2();
        RelativeLayout relativeLayout = this.rl_loader_parent;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(this.mLoader);
        Button button = this.btnContinue;
        if (button != null) {
            button.setBackground(getResources().getDrawable(R.drawable.ph5_bottom_sheet_disabled_button));
        }
        p323kg.RFQ3AA8.nyeBEo(this.listener, p497q7.Lx1jI.jQ1un5PA(getContext()), "UPDATE_EMAIL");
        ((Button) viewInflate.findViewById(R.id.btnContinue)).setOnClickListener(new View.OnClickListener() { // from class: Ei.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Jg4Z0Io9.k5jtefQd(this.njNibPNp, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.tvRequestOtp)).setOnClickListener(new View.OnClickListener() { // from class: Ei.AXWzg4r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Jg4Z0Io9.oTNo2(this.njNibPNp, view);
            }
        });
        ((Button) viewInflate.findViewById(R.id.btnSkip)).setOnClickListener(new View.OnClickListener() { // from class: Ei.JmXmcSi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Jg4Z0Io9.verQq(this.njNibPNp, view);
            }
        });
        String string = getResources().getString(R.string.jr_h5_otpSent);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(string, Arrays.copyOf(new Object[]{p497q7.Lx1jI.jQ1un5PA(getContext())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        TextView textView = this.tvDescription;
        if (textView != null) {
            textView.setText(str);
        }
        return viewInflate;
    }

    /* JADX INFO: renamed from: rVUZ0kT, reason: from getter */
    public final TextView getTvRequestOtp() {
        return this.tvRequestOtp;
    }

    /* JADX INFO: renamed from: sxFvHXY, reason: from getter */
    public final LottieAnimationView getMLoader() {
        return this.mLoader;
    }

    @Override // Si.NUIvmoc
    public void um2Aw(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LksRT6.MY3jR mY3jREszJ2B0a = LksRT6.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.eszJ2B0a("SkipLogin", this);
        }
    }

    /* JADX INFO: renamed from: xdu68, reason: from getter */
    public final RelativeLayout getRl_loader_parent() {
        return this.rl_loader_parent;
    }

    /* JADX INFO: renamed from: y2LsG, reason: from getter */
    public final CountDownTimer getTimer() {
        return this.timer;
    }

    /* JADX INFO: renamed from: yhZm6, reason: from getter */
    public final String getApiType() {
        return this.apiType;
    }

    public final void zHXKq7(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.stateToken = str;
    }
}
