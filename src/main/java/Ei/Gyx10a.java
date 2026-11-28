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
import net.one97.paytm.phoenix.util.Db8eU7XV;
import net.one97.paytm.phoenix.util.LksRT6;
import net.one97.paytm.phoenix.util.QChIE25g;
import net.one97.paytm.phoenix.viewmodel.PhoenixViewModel;
import net.one97.paytm.utils.CPitRVD;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ª\u00012\u00020\u00012\u00020\u0002:\u0002«\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J)\u0010*\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010.¢\u0006\u0004\b0\u00101R\"\u00109\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010=\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00104\u001a\u0004\b;\u00106\"\u0004\b<\u00108R$\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u00101R\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010N\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u00104\u001a\u0004\bL\u00106\"\u0004\bM\u00108R$\u0010R\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u00104\u001a\u0004\bP\u00106\"\u0004\bQ\u00108R$\u0010Z\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010^\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010U\u001a\u0004\b\\\u0010W\"\u0004\b]\u0010YR$\u0010b\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010U\u001a\u0004\b`\u0010W\"\u0004\ba\u0010YR$\u0010f\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010U\u001a\u0004\bd\u0010W\"\u0004\be\u0010YR$\u0010j\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010U\u001a\u0004\bh\u0010W\"\u0004\bi\u0010YR$\u0010n\u001a\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010U\u001a\u0004\bl\u0010W\"\u0004\bm\u0010YR\"\u0010r\u001a\u0002028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u00104\u001a\u0004\bp\u00106\"\u0004\bq\u00108R$\u0010z\u001a\u0004\u0018\u00010s8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR$\u0010~\u001a\u0004\u0018\u00010s8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010u\u001a\u0004\b|\u0010w\"\u0004\b}\u0010yR+\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u007f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R,\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R,\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R!\u0010\u009c\u0001\u001a\u00030\u0097\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R'\u0010£\u0001\u001a\r \u009e\u0001*\u0005\u0018\u00010\u009d\u00010\u009d\u00018\u0006¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R\u001d\u0010©\u0001\u001a\u00030¤\u00018\u0006¢\u0006\u0010\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001¨\u0006¬\u0001"}, d2 = {"LEi/Gyx10a;", "Lsd/W7Cnq5;", "LSi/NUIvmoc;", "<init>", "()V", "", "zQo6G", "Landroid/view/View;", SFConstants.VIEW, "yhZm6", "(Landroid/view/View;)V", "aDAs2Wj", "Landroidx/fragment/app/VVpVRy;", "fragment", "ii763sXT", "(Landroidx/fragment/app/VVpVRy;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getTheme", "()I", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "Lnet/one97/paytm/phoenix/api/H5Event;", GAUtil.EVENT, "Landroid/app/Activity;", "activity", "LPi/MY3jR;", "archServiceProviderImpl", "lJEvO", "(Lnet/one97/paytm/phoenix/api/H5Event;Landroid/app/Activity;LPi/MY3jR;)V", "um2Aw", "(Lnet/one97/paytm/phoenix/api/H5Event;)V", "LFi/RFQ3AA8;", "bridgeCtx", "wfoNLtWI", "(LFi/RFQ3AA8;)V", "", "njNibPNp", "Ljava/lang/String;", "bPMWP", "()Ljava/lang/String;", "setStateToken", "(Ljava/lang/String;)V", "stateToken", "vo5p9AUA", "kizXFy", "setAppName", "appName", "gmzPK", "LFi/RFQ3AA8;", "nZA6mbkU", "()LFi/RFQ3AA8;", "setBridgeCtx", "Lorg/json/JSONObject;", "zYD7SXW6", "Lorg/json/JSONObject;", "sxFvHXY", "()Lorg/json/JSONObject;", "setDataObj", "(Lorg/json/JSONObject;)V", "dataObj", "xINpNt2d", "eKMa02P", "setAppUniqueId", "appUniqueId", "fdmP9GD", "eYV4OT", "iQdQxA", "emailStateToken", "Landroid/widget/EditText;", "vskcqLTQ", "Landroid/widget/EditText;", "getEtOtp1", "()Landroid/widget/EditText;", "setEtOtp1", "(Landroid/widget/EditText;)V", "etOtp1", "pz7TsV", "getEtOtp2", "setEtOtp2", "etOtp2", "dNE3s", "getEtOtp3", "setEtOtp3", "etOtp3", "i2VlO", "getEtOtp4", "setEtOtp4", "etOtp4", "zigsCJW", "getEtOtp5", "setEtOtp5", "etOtp5", "ca3iT", "getEtOtp6", "setEtOtp6", "etOtp6", "bBHqyf", "ncaY0ovd", "setApiType", "apiType", "Landroid/widget/TextView;", "xnFvJEz", "Landroid/widget/TextView;", "k5jtefQd", "()Landroid/widget/TextView;", "setTvOtpField", "(Landroid/widget/TextView;)V", "tvOtpField", "cOkM2", "oTNo2", "setTvRequestOtp", "tvRequestOtp", "Landroid/widget/Button;", "sRtu3PUY", "Landroid/widget/Button;", "awwDYus", "()Landroid/widget/Button;", "setBtnContinue", "(Landroid/widget/Button;)V", "btnContinue", "Lcom/airbnb/lottie/LottieAnimationView;", "ytgMq", "Lcom/airbnb/lottie/LottieAnimationView;", "xdu68", "()Lcom/airbnb/lottie/LottieAnimationView;", "setMLoader", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "mLoader", "Landroid/widget/RelativeLayout;", "lw3QOa", "Landroid/widget/RelativeLayout;", "y2LsG", "()Landroid/widget/RelativeLayout;", "setRl_loader_parent", "(Landroid/widget/RelativeLayout;)V", "rl_loader_parent", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "qLTwSRg", "Lkotlin/Lazy;", "cHqesYC", "()Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "phoenixViewModel", "Landroid/os/CountDownTimer;", "kotlin.jvm.PlatformType", "kEFka3", "Landroid/os/CountDownTimer;", "rVUZ0kT", "()Landroid/os/CountDownTimer;", "timer", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "nhkrxQ", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "getListener", "()Lcom/paytm/network/listener/PaytmCommonApiListener;", "listener", "gzG2nSGx", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Gyx10a extends p562sd.W7Cnq5 implements Si.NUIvmoc {

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public TextView tvRequestOtp;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public EditText etOtp6;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public EditText etOtp3;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String emailStateToken;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Fi.RFQ3AA8 bridgeCtx;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public EditText etOtp4;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public RelativeLayout rl_loader_parent;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public EditText etOtp2;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public Button btnContinue;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String appName;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public EditText etOtp1;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public TextView tvOtpField;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public LottieAnimationView mLoader;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public EditText etOtp5;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int aunfN = 8;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String stateToken = "";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public JSONObject dataObj = new JSONObject();

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String appUniqueId = "";

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String apiType = "";

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy phoenixViewModel = LazyKt.lazy(new Function0() { // from class: Ei.VI3TfJlk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Gyx10a.zHXKq7(this.njNibPNp);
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
            TextView tvOtpField = Gyx10a.this.getTvOtpField();
            if (tvOtpField != null) {
                tvOtpField.setVisibility(4);
            }
            TextView tvRequestOtp = Gyx10a.this.getTvRequestOtp();
            if (tvRequestOtp != null) {
                tvRequestOtp.setVisibility(0);
            }
            TextView tvRequestOtp2 = Gyx10a.this.getTvRequestOtp();
            if (tvRequestOtp2 != null) {
                tvRequestOtp2.setText(Gyx10a.this.getResources().getString(R.string.jr_h5_ResendOTP));
            }
            Context context = Gyx10a.this.getContext();
            if (context != null) {
                int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.paytm_blue);
                TextView tvRequestOtp3 = Gyx10a.this.getTvRequestOtp();
                if (tvRequestOtp3 != null) {
                    tvRequestOtp3.setTextColor(iELbhX59K);
                }
            }
            RelativeLayout rl_loader_parent = Gyx10a.this.getRl_loader_parent();
            if (rl_loader_parent != null) {
                rl_loader_parent.setVisibility(8);
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(Gyx10a.this.getMLoader());
            Button btnContinue = Gyx10a.this.getBtnContinue();
            if (btnContinue != null) {
                btnContinue.setBackground(Gyx10a.this.getResources().getDrawable(R.drawable.ph5_bottom_sheet_corners));
            }
            if (Intrinsics.areEqual(Gyx10a.this.getApiType(), "VALIDATE")) {
                Db8eU7XV.eszJ2B0a.dUI84(false);
                return;
            }
            if (i10 == 410) {
                Gyx10a.this.dismiss();
                Gyx10a.this.getTimer().cancel();
                QChIE25g.eszJ2B0a.dUI84(Gyx10a.this);
            } else {
                Gyx10a.this.dismiss();
                Gyx10a.this.getTimer().cancel();
                Bv3FS bv3FSEszJ2B0a = Bv3FS.INSTANCE.eszJ2B0a(Gyx10a.this.getAppName(), "EmailScreen", Gyx10a.this.getDataObj(), Gyx10a.this.getAppUniqueId(), Gyx10a.this.getStateToken());
                bv3FSEszJ2B0a.zQo6G(Gyx10a.this.getBridgeCtx());
                Gyx10a.this.ii763sXT(bv3FSEszJ2B0a);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel dataModel) {
            Resources resources;
            String string;
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            String.valueOf(dataModel.getNetworkResponse().statusCode);
            RelativeLayout rl_loader_parent = Gyx10a.this.getRl_loader_parent();
            if (rl_loader_parent != null) {
                rl_loader_parent.setVisibility(8);
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(Gyx10a.this.getMLoader());
            Button btnContinue = Gyx10a.this.getBtnContinue();
            if (btnContinue != null) {
                btnContinue.setBackground(Gyx10a.this.getResources().getDrawable(R.drawable.ph5_bottom_sheet_corners));
            }
            Gyx10a.this.getTimer().start();
            byte[] data = dataModel.getNetworkResponse().data;
            Intrinsics.checkNotNullExpressionValue(data, "data");
            JSONObject jSONObject = new JSONObject(new String(data, Charsets.UTF_8));
            Object objOpt = jSONObject.opt("responseCode");
            jSONObject.opt("message").toString();
            if (TextUtils.isEmpty(Gyx10a.this.getEmailStateToken())) {
                if (Intrinsics.areEqual(objOpt, "BE1400001")) {
                    TextView tvOtpField = Gyx10a.this.getTvOtpField();
                    if (tvOtpField != null) {
                        tvOtpField.setVisibility(0);
                    }
                    TextView tvOtpField2 = Gyx10a.this.getTvOtpField();
                    if (tvOtpField2 != null) {
                        tvOtpField2.setText(Gyx10a.this.getResources().getString(R.string.jr_h5_OTPisSentToEmail));
                    }
                    Context context = Gyx10a.this.getContext();
                    if (context != null) {
                        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_gray);
                        TextView tvOtpField3 = Gyx10a.this.getTvOtpField();
                        if (tvOtpField3 != null) {
                            tvOtpField3.setTextColor(iELbhX59K);
                        }
                    }
                    Gyx10a.this.iQdQxA((String) jSONObject.opt("state"));
                    Objects.toString(objOpt);
                    return;
                }
                if (Intrinsics.areEqual(objOpt, "BE1426010") || Intrinsics.areEqual(objOpt, "BE1424003")) {
                    Db8eU7XV.eszJ2B0a.osx7Pl0E(true);
                    Gyx10a.this.dismiss();
                    Gyx10a.this.getTimer().cancel();
                    Bv3FS bv3FSEszJ2B0a = Bv3FS.INSTANCE.eszJ2B0a(Gyx10a.this.getAppName(), "EmailAccountLinked", Gyx10a.this.getDataObj(), Gyx10a.this.getAppUniqueId(), Gyx10a.this.getStateToken());
                    bv3FSEszJ2B0a.zQo6G(Gyx10a.this.getBridgeCtx());
                    Gyx10a.this.ii763sXT(bv3FSEszJ2B0a);
                    Objects.toString(objOpt);
                    return;
                }
                if (Intrinsics.areEqual(objOpt, "531")) {
                    Gyx10a.this.aDAs2Wj();
                    return;
                }
                Gyx10a.this.dismiss();
                Gyx10a.this.getTimer().cancel();
                Bv3FS bv3FSEszJ2B0a2 = Bv3FS.INSTANCE.eszJ2B0a(Gyx10a.this.getAppName(), "EmailScreen", Gyx10a.this.getDataObj(), Gyx10a.this.getAppUniqueId(), Gyx10a.this.getStateToken());
                bv3FSEszJ2B0a2.zQo6G(Gyx10a.this.getBridgeCtx());
                Gyx10a.this.ii763sXT(bv3FSEszJ2B0a2);
                Objects.toString(objOpt);
                return;
            }
            if (!Intrinsics.areEqual(Gyx10a.this.getApiType(), "VALIDATE")) {
                if (objOpt.equals("708")) {
                    Gyx10a.this.aDAs2Wj();
                    return;
                }
                TextView tvOtpField4 = Gyx10a.this.getTvOtpField();
                if (tvOtpField4 != null) {
                    tvOtpField4.setVisibility(0);
                }
                TextView tvOtpField5 = Gyx10a.this.getTvOtpField();
                if (tvOtpField5 != null) {
                    tvOtpField5.setText(Gyx10a.this.getResources().getString(R.string.jr_h5_OTPisSentToEmail));
                }
                Context context2 = Gyx10a.this.getContext();
                if (context2 != null) {
                    int iELbhX59K2 = fc6oya3h.RFQ3AA8.eLbhX59K(context2, R.color.color_gray);
                    TextView tvOtpField6 = Gyx10a.this.getTvOtpField();
                    if (tvOtpField6 != null) {
                        tvOtpField6.setTextColor(iELbhX59K2);
                    }
                }
                TextView tvRequestOtp = Gyx10a.this.getTvRequestOtp();
                if (tvRequestOtp != null) {
                    tvRequestOtp.setVisibility(0);
                }
                TextView tvRequestOtp2 = Gyx10a.this.getTvRequestOtp();
                if (tvRequestOtp2 != null) {
                    tvRequestOtp2.setText(Gyx10a.this.getResources().getString(R.string.jr_h5_ResendOTP));
                }
                Context context3 = Gyx10a.this.getContext();
                if (context3 != null) {
                    int iELbhX59K3 = fc6oya3h.RFQ3AA8.eLbhX59K(context3, R.color.paytm_blue);
                    TextView tvRequestOtp3 = Gyx10a.this.getTvRequestOtp();
                    if (tvRequestOtp3 != null) {
                        tvRequestOtp3.setTextColor(iELbhX59K3);
                        return;
                    }
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(objOpt, WebLogin.RESPONSE_CODE_SUCCESS)) {
                CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
                FragmentActivity activity = Gyx10a.this.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
                Context applicationContext = activity.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                C6.AAnYcst aAnYcstAXYSYCVY = mY3jR.aXYSYCVY(applicationContext);
                Db8eU7XV db8eU7XV = Db8eU7XV.eszJ2B0a;
                aAnYcstAXYSYCVY.wtGiK9b("email", db8eU7XV.eszJ2B0a(), true);
                db8eU7XV.dUI84(true);
                Gyx10a.this.dismiss();
                if (db8eU7XV.eLbhX59K() && db8eU7XV.zDWsfFRp()) {
                    string = Gyx10a.this.getResources().getString(R.string.jr_h5_NameEmailUpdatedSuccessfully);
                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Details Populated Successfully", Gyx10a.this.cHqesYC().getPhoenixContainerData().wtGiK9b(), Gyx10a.this.cHqesYC().getPhoenixContainerData().eTQUrp(), Gyx10a.this.cHqesYC().getPhoenixContainerData().jdF33N(), "Name and Email Updated", Gyx10a.this.cHqesYC().getPhoenixContainerData().fk0tr());
                } else {
                    string = Gyx10a.this.getResources().getString(R.string.jr_h5_EmailUpdatedSuccessfully);
                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Details Populated Successfully", Gyx10a.this.cHqesYC().getPhoenixContainerData().wtGiK9b(), Gyx10a.this.cHqesYC().getPhoenixContainerData().eTQUrp(), Gyx10a.this.cHqesYC().getPhoenixContainerData().jdF33N(), "Email Updated", Gyx10a.this.cHqesYC().getPhoenixContainerData().fk0tr());
                }
                Toast.makeText(Gyx10a.this.getActivity(), string, 0).show();
                Gyx10a.this.dismiss();
                Gyx10a.this.getTimer().cancel();
                N1vNRFSd n1vNRFSdEszJ2B0a = N1vNRFSd.INSTANCE.eszJ2B0a(Gyx10a.this.getDataObj(), Gyx10a.this.getAppUniqueId());
                n1vNRFSdEszJ2B0a.egPsQi(Gyx10a.this.getBridgeCtx());
                Gyx10a.this.ii763sXT(n1vNRFSdEszJ2B0a);
                return;
            }
            if (!Intrinsics.areEqual(objOpt, "403")) {
                if (Intrinsics.areEqual(objOpt, "708")) {
                    Gyx10a.this.aDAs2Wj();
                    return;
                }
                Db8eU7XV.eszJ2B0a.dUI84(false);
                Gyx10a.this.dismiss();
                Gyx10a.this.getTimer().cancel();
                Bv3FS bv3FSEszJ2B0a3 = Bv3FS.INSTANCE.eszJ2B0a(Gyx10a.this.getAppName(), "EmailScreen", Gyx10a.this.getDataObj(), Gyx10a.this.getAppUniqueId(), Gyx10a.this.getStateToken());
                bv3FSEszJ2B0a3.zQo6G(Gyx10a.this.getBridgeCtx());
                Gyx10a.this.ii763sXT(bv3FSEszJ2B0a3);
                Objects.toString(objOpt);
                return;
            }
            TextView tvOtpField7 = Gyx10a.this.getTvOtpField();
            if (tvOtpField7 != null) {
                tvOtpField7.setVisibility(0);
            }
            TextView tvOtpField8 = Gyx10a.this.getTvOtpField();
            if (tvOtpField8 != null) {
                tvOtpField8.setText(Gyx10a.this.getResources().getString(R.string.jr_h5_IncorrectOTP));
            }
            Context context4 = Gyx10a.this.getContext();
            if (context4 != null && (resources = context4.getResources()) != null) {
                int color = resources.getColor(R.color.red);
                TextView tvOtpField9 = Gyx10a.this.getTvOtpField();
                if (tvOtpField9 != null) {
                    tvOtpField9.setTextColor(color);
                }
            }
            TextView tvRequestOtp4 = Gyx10a.this.getTvRequestOtp();
            if (tvRequestOtp4 != null) {
                tvRequestOtp4.setVisibility(0);
            }
            TextView tvRequestOtp5 = Gyx10a.this.getTvRequestOtp();
            if (tvRequestOtp5 != null) {
                tvRequestOtp5.setText(Gyx10a.this.getResources().getString(R.string.jr_h5_ResendOTP));
            }
            Context context5 = Gyx10a.this.getContext();
            if (context5 != null) {
                int iELbhX59K4 = fc6oya3h.RFQ3AA8.eLbhX59K(context5, R.color.paytm_blue);
                TextView tvRequestOtp6 = Gyx10a.this.getTvRequestOtp();
                if (tvRequestOtp6 != null) {
                    tvRequestOtp6.setTextColor(iELbhX59K4);
                }
            }
            Objects.toString(objOpt);
        }
    }

    /* JADX INFO: renamed from: Ei.Gyx10a$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Gyx10a eszJ2B0a(String stateToken, String str, JSONObject dataObj, String appUniqueId) {
            Intrinsics.checkNotNullParameter(stateToken, "stateToken");
            Intrinsics.checkNotNullParameter(dataObj, "dataObj");
            Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
            Gyx10a gyx10a = new Gyx10a();
            Bundle bundle = new Bundle();
            bundle.putString("state_token", stateToken);
            bundle.putString("app_name", str);
            bundle.putString("data_obj", dataObj.toString());
            bundle.putString("app_unique_id", appUniqueId);
            gyx10a.setArguments(bundle);
            return gyx10a;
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
            TextView tvOtpField = Gyx10a.this.getTvOtpField();
            if (tvOtpField != null) {
                tvOtpField.setVisibility(4);
            }
            TextView tvRequestOtp = Gyx10a.this.getTvRequestOtp();
            if (tvRequestOtp != null) {
                tvRequestOtp.setVisibility(0);
            }
            TextView tvRequestOtp2 = Gyx10a.this.getTvRequestOtp();
            if (tvRequestOtp2 != null) {
                tvRequestOtp2.setText(Gyx10a.this.getResources().getString(R.string.jr_h5_ResendOTP));
            }
            Context context = Gyx10a.this.getContext();
            if (context != null) {
                int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.paytm_blue);
                TextView tvRequestOtp3 = Gyx10a.this.getTvRequestOtp();
                if (tvRequestOtp3 != null) {
                    tvRequestOtp3.setTextColor(iELbhX59K);
                }
            }
            TextView tvRequestOtp4 = Gyx10a.this.getTvRequestOtp();
            if (tvRequestOtp4 != null) {
                tvRequestOtp4.setClickable(true);
            }
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            TextView tvRequestOtp = Gyx10a.this.getTvRequestOtp();
            if (tvRequestOtp != null) {
                tvRequestOtp.setVisibility(0);
            }
            String string = Gyx10a.this.getResources().getString(R.string.jr_h5_requestOTP);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(j10 / ((long) 1000))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            TextView tvRequestOtp2 = Gyx10a.this.getTvRequestOtp();
            if (tvRequestOtp2 != null) {
                tvRequestOtp2.setText(str);
            }
            Context context = Gyx10a.this.getContext();
            if (context != null) {
                int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.color_gray);
                TextView tvRequestOtp3 = Gyx10a.this.getTvRequestOtp();
                if (tvRequestOtp3 != null) {
                    tvRequestOtp3.setTextColor(iELbhX59K);
                }
            }
            TextView tvRequestOtp4 = Gyx10a.this.getTvRequestOtp();
            if (tvRequestOtp4 != null) {
                tvRequestOtp4.setClickable(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PhoenixViewModel cHqesYC() {
        return (PhoenixViewModel) this.phoenixViewModel.getValue();
    }

    public static final void dtqdTx(Gyx10a gyx10a, View view) {
        gyx10a.timer.cancel();
        gyx10a.dismiss();
        LksRT6.MY3jR mY3jREszJ2B0a = LksRT6.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.aXYSYCVY(false);
        }
        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Skip Tapped", gyx10a.cHqesYC().getPhoenixContainerData().wtGiK9b(), gyx10a.cHqesYC().getPhoenixContainerData().eTQUrp(), gyx10a.cHqesYC().getPhoenixContainerData().jdF33N(), "Email OTP", gyx10a.cHqesYC().getPhoenixContainerData().fk0tr());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ii763sXT(androidx.fragment.app.VVpVRy fragment) {
        if (!isAdded() || getParentFragmentManager().ixFdeR()) {
            return;
        }
        fragment.show(getParentFragmentManager(), fragment.getTag());
    }

    public static final void l67YuttP(Gyx10a gyx10a, View view) {
        if (CJRAppUtility.isNetworkAvailable(gyx10a.getContext())) {
            RelativeLayout relativeLayout = gyx10a.rl_loader_parent;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(gyx10a.mLoader);
            gyx10a.apiType = "RESEND";
            p323kg.RFQ3AA8.mK94T(gyx10a.listener, gyx10a.emailStateToken, null);
        } else {
            Toast.makeText(gyx10a.getActivity(), gyx10a.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 0).show();
        }
        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Resend OTP Tapped", gyx10a.cHqesYC().getPhoenixContainerData().wtGiK9b(), gyx10a.cHqesYC().getPhoenixContainerData().eTQUrp(), gyx10a.cHqesYC().getPhoenixContainerData().jdF33N(), "Email OTP", gyx10a.cHqesYC().getPhoenixContainerData().fk0tr());
    }

    public static final void verQq(Gyx10a gyx10a, View view) {
        if (CJRAppUtility.isNetworkAvailable(gyx10a.getContext())) {
            EditText editText = gyx10a.etOtp1;
            Editable text = editText != null ? editText.getText() : null;
            EditText editText2 = gyx10a.etOtp2;
            Editable text2 = editText2 != null ? editText2.getText() : null;
            EditText editText3 = gyx10a.etOtp3;
            Editable text3 = editText3 != null ? editText3.getText() : null;
            EditText editText4 = gyx10a.etOtp4;
            Editable text4 = editText4 != null ? editText4.getText() : null;
            EditText editText5 = gyx10a.etOtp5;
            Editable text5 = editText5 != null ? editText5.getText() : null;
            EditText editText6 = gyx10a.etOtp6;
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
                TextView textView = gyx10a.tvOtpField;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = gyx10a.tvOtpField;
                if (textView2 != null) {
                    textView2.setText(gyx10a.getResources().getString(R.string.jr_h5_enterOTPProceed));
                }
                Context context = gyx10a.getContext();
                if (context != null) {
                    int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.red);
                    TextView textView3 = gyx10a.tvOtpField;
                    if (textView3 != null) {
                        textView3.setTextColor(iELbhX59K);
                    }
                }
            } else {
                RelativeLayout relativeLayout = gyx10a.rl_loader_parent;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(gyx10a.mLoader);
                gyx10a.apiType = "VALIDATE";
                TextView textView4 = gyx10a.tvOtpField;
                if (textView4 != null) {
                    textView4.setVisibility(4);
                }
                Context context2 = gyx10a.getContext();
                if (context2 != null) {
                    int iELbhX59K2 = fc6oya3h.RFQ3AA8.eLbhX59K(context2, R.color.color_gray);
                    TextView textView5 = gyx10a.tvOtpField;
                    if (textView5 != null) {
                        textView5.setTextColor(iELbhX59K2);
                    }
                }
                p323kg.RFQ3AA8.jdF33N(gyx10a.listener, gyx10a.emailStateToken, string);
            }
        } else {
            Toast.makeText(gyx10a.getActivity(), gyx10a.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 0).show();
        }
        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Confirm OTP Tapped", gyx10a.cHqesYC().getPhoenixContainerData().wtGiK9b(), gyx10a.cHqesYC().getPhoenixContainerData().eTQUrp(), gyx10a.cHqesYC().getPhoenixContainerData().jdF33N(), "Email OTP", gyx10a.cHqesYC().getPhoenixContainerData().fk0tr());
    }

    public static final PhoenixViewModel zHXKq7(Gyx10a gyx10a) {
        return PhoenixViewModel.INSTANCE.getPhoenixViewModel(Si.MY3jR.rjljd6i(gyx10a));
    }

    public final void aDAs2Wj() {
        dismiss();
        this.timer.cancel();
        Bv3FS bv3FSEszJ2B0a = Bv3FS.INSTANCE.eszJ2B0a(this.appName, "OTPLimitExceeded", this.dataObj, this.appUniqueId, "");
        bv3FSEszJ2B0a.zQo6G(this.bridgeCtx);
        ii763sXT(bv3FSEszJ2B0a);
    }

    /* JADX INFO: renamed from: awwDYus, reason: from getter */
    public final Button getBtnContinue() {
        return this.btnContinue;
    }

    /* JADX INFO: renamed from: bPMWP, reason: from getter */
    public final String getStateToken() {
        return this.stateToken;
    }

    /* JADX INFO: renamed from: eKMa02P, reason: from getter */
    public final String getAppUniqueId() {
        return this.appUniqueId;
    }

    /* JADX INFO: renamed from: eYV4OT, reason: from getter */
    public final String getEmailStateToken() {
        return this.emailStateToken;
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return R.style.AppBottomSheetDialogTheme;
    }

    public final void iQdQxA(String str) {
        this.emailStateToken = str;
    }

    /* JADX INFO: renamed from: k5jtefQd, reason: from getter */
    public final TextView getTvOtpField() {
        return this.tvOtpField;
    }

    /* JADX INFO: renamed from: kizXFy, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    @Override // Si.NUIvmoc
    public void lJEvO(H5Event event, Activity activity, Pi.MY3jR archServiceProviderImpl) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing() || !(activity instanceof FragmentActivity)) {
            return;
        }
        ii763sXT(INSTANCE.eszJ2B0a(this.stateToken, this.appName, this.dataObj, this.appUniqueId));
    }

    /* JADX INFO: renamed from: nZA6mbkU, reason: from getter */
    public final Fi.RFQ3AA8 getBridgeCtx() {
        return this.bridgeCtx;
    }

    /* JADX INFO: renamed from: ncaY0ovd, reason: from getter */
    public final String getApiType() {
        return this.apiType;
    }

    /* JADX INFO: renamed from: oTNo2, reason: from getter */
    public final TextView getTvRequestOtp() {
        return this.tvRequestOtp;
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
            String string = arguments.getString("state_token");
            if (string == null) {
                string = "";
            }
            this.stateToken = string;
            this.appName = arguments.getString("app_name");
            String string2 = arguments.getString("data_obj");
            if (string2 == null) {
                string2 = "{}";
            }
            this.dataObj = new JSONObject(string2);
            String string3 = arguments.getString("app_unique_id");
            this.appUniqueId = string3 != null ? string3 : "";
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
        View viewInflate = inflater.inflate(R.layout.fragment_email_verification, container, false);
        yhZm6(viewInflate);
        zQo6G();
        RelativeLayout relativeLayout = this.rl_loader_parent;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(this.mLoader);
        PaytmCommonApiListener paytmCommonApiListener = this.listener;
        String str = this.stateToken;
        Db8eU7XV db8eU7XV = Db8eU7XV.eszJ2B0a;
        p323kg.RFQ3AA8.eTQUrp(paytmCommonApiListener, str, db8eU7XV.eszJ2B0a());
        ((Button) viewInflate.findViewById(R.id.btnContinue)).setOnClickListener(new View.OnClickListener() { // from class: Ei.VVpVRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Gyx10a.verQq(this.njNibPNp, view);
            }
        });
        ((TextView) viewInflate.findViewById(R.id.tvRequestOtp)).setOnClickListener(new View.OnClickListener() { // from class: Ei.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Gyx10a.l67YuttP(this.njNibPNp, view);
            }
        });
        ((Button) viewInflate.findViewById(R.id.btnSkip)).setOnClickListener(new View.OnClickListener() { // from class: Ei.U080F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Gyx10a.dtqdTx(this.njNibPNp, view);
            }
        });
        String string = getResources().getString(R.string.jr_h5_otpSent);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str2 = String.format(string, Arrays.copyOf(new Object[]{db8eU7XV.eszJ2B0a()}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        ((TextView) viewInflate.findViewById(R.id.tvDescription)).setText(str2);
        return viewInflate;
    }

    /* JADX INFO: renamed from: rVUZ0kT, reason: from getter */
    public final CountDownTimer getTimer() {
        return this.timer;
    }

    /* JADX INFO: renamed from: sxFvHXY, reason: from getter */
    public final JSONObject getDataObj() {
        return this.dataObj;
    }

    @Override // Si.NUIvmoc
    public void um2Aw(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LksRT6.MY3jR mY3jREszJ2B0a = LksRT6.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.eszJ2B0a("SkipLogin", this);
        }
    }

    public final void wfoNLtWI(Fi.RFQ3AA8 bridgeCtx) {
        this.bridgeCtx = bridgeCtx;
    }

    /* JADX INFO: renamed from: xdu68, reason: from getter */
    public final LottieAnimationView getMLoader() {
        return this.mLoader;
    }

    /* JADX INFO: renamed from: y2LsG, reason: from getter */
    public final RelativeLayout getRl_loader_parent() {
        return this.rl_loader_parent;
    }

    public final void yhZm6(View view) {
        this.etOtp1 = view != null ? (EditText) view.findViewById(R.id.etOtp1) : null;
        this.etOtp2 = view != null ? (EditText) view.findViewById(R.id.etOtp2) : null;
        this.etOtp3 = view != null ? (EditText) view.findViewById(R.id.etOtp3) : null;
        this.etOtp4 = view != null ? (EditText) view.findViewById(R.id.etOtp4) : null;
        this.etOtp5 = view != null ? (EditText) view.findViewById(R.id.etOtp5) : null;
        this.etOtp6 = view != null ? (EditText) view.findViewById(R.id.etOtp6) : null;
        this.tvRequestOtp = view != null ? (TextView) view.findViewById(R.id.tvRequestOtp) : null;
        this.btnContinue = view != null ? (Button) view.findViewById(R.id.btnContinue) : null;
        this.tvOtpField = view != null ? (TextView) view.findViewById(R.id.tvOtpField) : null;
        this.mLoader = view != null ? (LottieAnimationView) view.findViewById(R.id.lottie_loader) : null;
        this.rl_loader_parent = view != null ? (RelativeLayout) view.findViewById(R.id.rlLottieLoader) : null;
    }

    public final void zQo6G() {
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
}
