package Ei;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.CJRAppUtility;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.util.Db8eU7XV;
import net.one97.paytm.phoenix.util.LksRT6;
import net.one97.paytm.phoenix.util.QChIE25g;
import net.one97.paytm.phoenix.util.ZTkvew3;
import net.one97.paytm.phoenix.viewmodel.PhoenixViewModel;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.O0DWnU;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONArray;
import org.json.JSONObject;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ¢\u00012\u00020\u00012\u00020\u0002:\u0002£\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0004J)\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b \u0010!J-\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\u00020\u000b2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J)\u00108\u001a\u00020\u000b2\u0006\u00105\u001a\u0002042\u0006\u00101\u001a\u0002002\b\u00107\u001a\u0004\u0018\u000106H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\u000b2\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010AR\"\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010A\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010Q\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010>\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020S0R8\u0006¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR$\u0010`\u001a\u0004\u0018\u00010Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010h\u001a\u0004\u0018\u00010a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR$\u0010p\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR$\u0010t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010A\u001a\u0004\br\u0010I\"\u0004\bs\u0010KR$\u0010x\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010A\u001a\u0004\bv\u0010I\"\u0004\bw\u0010KR$\u0010|\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010A\u001a\u0004\bz\u0010I\"\u0004\b{\u0010KR%\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b}\u0010A\u001a\u0004\b~\u0010I\"\u0004\b\u007f\u0010KR,\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R,\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R,\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010\u009b\u0001\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R!\u0010¡\u0001\u001a\u00030\u009c\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001¨\u0006¤\u0001"}, d2 = {"LEi/N1vNRFSd;", "Lsd/W7Cnq5;", "LSi/NUIvmoc;", "<init>", "()V", "", "regex", "field", "", "eYV4OT", "(Ljava/lang/String;Ljava/lang/String;)Z", "", "iQdQxA", "str", "tncUrl", "appName", "Landroid/text/SpannableStringBuilder;", "sxFvHXY", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/text/SpannableStringBuilder;", "Landroidx/fragment/app/VVpVRy;", "fragment", "nixfT0", "(Landroidx/fragment/app/VVpVRy;)V", "LFi/RFQ3AA8;", "bridgeCtx", "egPsQi", "(LFi/RFQ3AA8;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "getTheme", "()I", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "Landroid/app/Activity;", "activity", "zqnm7T", "(Landroid/app/Activity;)V", "Lnet/one97/paytm/phoenix/api/H5Event;", GAUtil.EVENT, "LPi/MY3jR;", "archServiceProviderImpl", "lJEvO", "(Lnet/one97/paytm/phoenix/api/H5Event;Landroid/app/Activity;LPi/MY3jR;)V", "um2Aw", "(Lnet/one97/paytm/phoenix/api/H5Event;)V", "Lorg/json/JSONObject;", "njNibPNp", "Lorg/json/JSONObject;", "dataObj", "vo5p9AUA", "Ljava/lang/String;", "appUniqueId", "gmzPK", "LFi/RFQ3AA8;", "zYD7SXW6", "appIcon", "xINpNt2d", "xdu68", "()Ljava/lang/String;", "ujRx4Hw0", "(Ljava/lang/String;)V", "fdmP9GD", "y2LsG", "()Lorg/json/JSONObject;", "setConsentData", "(Lorg/json/JSONObject;)V", "consentData", "", "", "vskcqLTQ", "Ljava/util/List;", "getList", "()Ljava/util/List;", "list", "Lcom/airbnb/lottie/LottieAnimationView;", "pz7TsV", "Lcom/airbnb/lottie/LottieAnimationView;", "oTNo2", "()Lcom/airbnb/lottie/LottieAnimationView;", "setMLoader", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "mLoader", "Landroid/widget/RelativeLayout;", "dNE3s", "Landroid/widget/RelativeLayout;", "aDAs2Wj", "()Landroid/widget/RelativeLayout;", "setRl_loader_parent", "(Landroid/widget/RelativeLayout;)V", "rl_loader_parent", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "i2VlO", "Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "getRootview", "()Landroidx/coordinatorlayout/widget/CoordinatorLayout;", "setRootview", "(Landroidx/coordinatorlayout/widget/CoordinatorLayout;)V", "rootview", "zigsCJW", "l67YuttP", "bbm3Ae8Q", "nameValidationError", "ca3iT", "rVUZ0kT", "xUx1Ru", "emailValidationError", "bBHqyf", "verQq", "b2Rm3GCi", "namePlaceHolder", "xnFvJEz", "bPMWP", "eLTtT", "emailPlaceHolder", "Landroid/widget/Button;", "cOkM2", "Landroid/widget/Button;", "cHqesYC", "()Landroid/widget/Button;", "setBtnAllow", "(Landroid/widget/Button;)V", "btnAllow", "Lcom/google/android/material/textfield/TextInputEditText;", "sRtu3PUY", "Lcom/google/android/material/textfield/TextInputEditText;", "k5jtefQd", "()Lcom/google/android/material/textfield/TextInputEditText;", "setEtFullNameView", "(Lcom/google/android/material/textfield/TextInputEditText;)V", "etFullNameView", "Landroid/widget/TextView;", "ytgMq", "Landroid/widget/TextView;", "getTvFullName", "()Landroid/widget/TextView;", "setTvFullName", "(Landroid/widget/TextView;)V", "tvFullName", "lw3QOa", "I", "retryCount", "Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "qLTwSRg", "Lkotlin/Lazy;", "dtqdTx", "()Lnet/one97/paytm/phoenix/viewmodel/PhoenixViewModel;", "phoenixViewModel", "kEFka3", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N1vNRFSd extends p562sd.W7Cnq5 implements Si.NUIvmoc {

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int nhkrxQ = 8;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String namePlaceHolder;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public Button btnAllow;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String emailValidationError;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public RelativeLayout rl_loader_parent;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Fi.RFQ3AA8 bridgeCtx;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public CoordinatorLayout rootview;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public int retryCount;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public LottieAnimationView mLoader;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public TextInputEditText etFullNameView;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String emailPlaceHolder;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public TextView tvFullName;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String nameValidationError;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public JSONObject dataObj = new JSONObject();

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String appUniqueId = "";

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String appIcon = "";

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String appName = "";

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public JSONObject consentData = new JSONObject();

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final List list = new ArrayList();

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Lazy phoenixViewModel = LazyKt.lazy(new Function0() { // from class: Ei.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return N1vNRFSd.ii763sXT(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ClickableSpan {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ String vo5p9AUA;

        public AAnYcst(String str, String str2) {
            this.vo5p9AUA = str;
            this.gmzPK = str2;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            if (N1vNRFSd.this.requireActivity().isFinishing()) {
                return;
            }
            N1vNRFSd.this.nixfT0(H8UuVVi.INSTANCE.eszJ2B0a(this.vo5p9AUA, this.gmzPK));
            net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("TnC Tapped", N1vNRFSd.this.dtqdTx().getPhoenixContainerData().wtGiK9b(), N1vNRFSd.this.dtqdTx().getPhoenixContainerData().eTQUrp(), N1vNRFSd.this.dtqdTx().getPhoenixContainerData().jdF33N(), "", N1vNRFSd.this.dtqdTx().getPhoenixContainerData().fk0tr());
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            Intrinsics.checkNotNullParameter(textPaint, "textPaint");
            FragmentActivity activity = N1vNRFSd.this.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
            textPaint.setColor(activity.getResources().getColor(R.color.paytm_blue));
            textPaint.setUnderlineText(true);
        }
    }

    /* JADX INFO: renamed from: Ei.N1vNRFSd$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final N1vNRFSd eszJ2B0a(JSONObject dataObj, String appUniqueId) {
            Intrinsics.checkNotNullParameter(dataObj, "dataObj");
            Intrinsics.checkNotNullParameter(appUniqueId, "appUniqueId");
            N1vNRFSd n1vNRFSd = new N1vNRFSd();
            Bundle bundle = new Bundle();
            bundle.putString("data_obj", dataObj.toString());
            bundle.putString("app_unique_id", appUniqueId);
            n1vNRFSd.setArguments(bundle);
            return n1vNRFSd;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements PaytmCommonApiListener {
        public XbU7b() {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            RelativeLayout rl_loader_parent = N1vNRFSd.this.getRl_loader_parent();
            if (rl_loader_parent != null) {
                rl_loader_parent.setVisibility(8);
            }
            Db8eU7XV.eszJ2B0a.oZ7qYn(false);
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(N1vNRFSd.this.getMLoader());
            if (N1vNRFSd.this.requireActivity().isFinishing()) {
                return;
            }
            if (i10 != 410) {
                N1vNRFSd.this.dismiss();
                Bv3FS bv3FSEszJ2B0a = Bv3FS.INSTANCE.eszJ2B0a(N1vNRFSd.this.getAppName(), "UserNameUpdation", N1vNRFSd.this.dataObj, N1vNRFSd.this.appUniqueId, "");
                bv3FSEszJ2B0a.zQo6G(N1vNRFSd.this.bridgeCtx);
                N1vNRFSd.this.nixfT0(bv3FSEszJ2B0a);
                return;
            }
            if (N1vNRFSd.this.retryCount <= 0) {
                N1vNRFSd.this.retryCount++;
                QChIE25g.eszJ2B0a.dUI84(N1vNRFSd.this);
                return;
            }
            if (N1vNRFSd.this.requireActivity().isFinishing()) {
                return;
            }
            N1vNRFSd n1vNRFSd = N1vNRFSd.this;
            FragmentActivity fragmentActivityRequireActivity = n1vNRFSd.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            n1vNRFSd.zqnm7T(fragmentActivityRequireActivity);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel dataModel) {
            Intrinsics.checkNotNullParameter(dataModel, "dataModel");
            String.valueOf(dataModel.getNetworkResponse().statusCode);
            RelativeLayout rl_loader_parent = N1vNRFSd.this.getRl_loader_parent();
            if (rl_loader_parent != null) {
                rl_loader_parent.setVisibility(8);
            }
            net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(N1vNRFSd.this.getMLoader());
            Button btnAllow = N1vNRFSd.this.getBtnAllow();
            if (btnAllow != null) {
                FragmentActivity activity = N1vNRFSd.this.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
                btnAllow.setBackground(activity.getResources().getDrawable(R.drawable.ph5_bottom_sheet_corners));
            }
            if (dataModel.getNetworkResponse().statusCode != 200) {
                Db8eU7XV.eszJ2B0a.oZ7qYn(false);
                N1vNRFSd.this.dismiss();
                Bv3FS bv3FSEszJ2B0a = Bv3FS.INSTANCE.eszJ2B0a(N1vNRFSd.this.getAppName(), "UserNameUpdation", N1vNRFSd.this.dataObj, N1vNRFSd.this.appUniqueId, "");
                bv3FSEszJ2B0a.zQo6G(N1vNRFSd.this.bridgeCtx);
                N1vNRFSd.this.nixfT0(bv3FSEszJ2B0a);
                return;
            }
            Db8eU7XV.eszJ2B0a.oZ7qYn(true);
            QChIE25g.MY3jR mY3jR = QChIE25g.eszJ2B0a;
            if (!mY3jR.osx7Pl0E() || mY3jR.ivfTYNl()) {
                N1vNRFSd.this.dismiss();
                Jg4Z0Io9 jg4Z0Io9EszJ2B0a = Jg4Z0Io9.INSTANCE.eszJ2B0a(N1vNRFSd.this.getAppName(), N1vNRFSd.this.dataObj, N1vNRFSd.this.appUniqueId);
                jg4Z0Io9EszJ2B0a.aDAs2Wj(N1vNRFSd.this.bridgeCtx);
                N1vNRFSd.this.nixfT0(jg4Z0Io9EszJ2B0a);
            } else {
                FragmentActivity activity2 = N1vNRFSd.this.getActivity();
                FragmentActivity activity3 = N1vNRFSd.this.getActivity();
                Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type android.content.Context");
                Toast.makeText(activity2, activity3.getResources().getString(R.string.jr_h5_NameUpdatedSuccessfully), 0).show();
                N1vNRFSd.this.dismiss();
                N1vNRFSd n1vNRFSdEszJ2B0a = N1vNRFSd.INSTANCE.eszJ2B0a(N1vNRFSd.this.dataObj, N1vNRFSd.this.appUniqueId);
                n1vNRFSdEszJ2B0a.egPsQi(N1vNRFSd.this.bridgeCtx);
                N1vNRFSd.this.nixfT0(n1vNRFSdEszJ2B0a);
                net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Details Populated Successfully", N1vNRFSd.this.dtqdTx().getPhoenixContainerData().wtGiK9b(), N1vNRFSd.this.dtqdTx().getPhoenixContainerData().eTQUrp(), N1vNRFSd.this.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Updated", N1vNRFSd.this.dtqdTx().getPhoenixContainerData().fk0tr());
            }
            CPitRVD.MY3jR mY3jR2 = CPitRVD.eszJ2B0a;
            FragmentActivity activity4 = N1vNRFSd.this.getActivity();
            Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type android.content.Context");
            Context applicationContext = activity4.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            C6.AAnYcst aAnYcstAXYSYCVY = mY3jR2.aXYSYCVY(applicationContext);
            TextInputEditText etFullNameView = N1vNRFSd.this.getEtFullNameView();
            aAnYcstAXYSYCVY.wtGiK9b("display_name", String.valueOf(etFullNameView != null ? etFullNameView.getText() : null), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PhoenixViewModel dtqdTx() {
        return (PhoenixViewModel) this.phoenixViewModel.getValue();
    }

    public static final void gPR8wSDL(p497q7.JmXmcSi jmXmcSi, Activity activity, View view) {
        jmXmcSi.cancel();
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, activity, "paytmmp://login?screen=signOutLogin", null, null, 8, null);
    }

    public static final PhoenixViewModel ii763sXT(N1vNRFSd n1vNRFSd) {
        return PhoenixViewModel.INSTANCE.getPhoenixViewModel(Si.MY3jR.rjljd6i(n1vNRFSd));
    }

    public static final void wfoNLtWI(TextView textView, EditText editText, Context context, View view, boolean z10) {
        textView.setVisibility(8);
        if (z10) {
            editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context, R.color.grey));
        } else {
            editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context, R.color.paytm_blue));
        }
    }

    public static final void zHXKq7(TextView textView, EditText editText, Context context, View view, boolean z10) {
        textView.setVisibility(8);
        if (z10) {
            editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context, R.color.grey));
        } else {
            editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context, R.color.paytm_blue));
        }
    }

    /* JADX INFO: renamed from: aDAs2Wj, reason: from getter */
    public final RelativeLayout getRl_loader_parent() {
        return this.rl_loader_parent;
    }

    public final void b2Rm3GCi(String str) {
        this.namePlaceHolder = str;
    }

    /* JADX INFO: renamed from: bPMWP, reason: from getter */
    public final String getEmailPlaceHolder() {
        return this.emailPlaceHolder;
    }

    public final void bbm3Ae8Q(String str) {
        this.nameValidationError = str;
    }

    /* JADX INFO: renamed from: cHqesYC, reason: from getter */
    public final Button getBtnAllow() {
        return this.btnAllow;
    }

    public final void eLTtT(String str) {
        this.emailPlaceHolder = str;
    }

    public final boolean eYV4OT(String regex, String field) {
        Pattern patternCompile = regex != null ? Pattern.compile(regex) : null;
        Matcher matcher = patternCompile != null ? patternCompile.matcher(field) : null;
        if (matcher != null) {
            return matcher.find();
        }
        return false;
    }

    public final void egPsQi(Fi.RFQ3AA8 bridgeCtx) {
        this.bridgeCtx = bridgeCtx;
    }

    @Override // androidx.fragment.app.VVpVRy
    public int getTheme() {
        return R.style.AppBottomSheetDialogTheme;
    }

    public final void iQdQxA() {
        TextView textView = this.tvFullName;
        if (textView != null) {
            textView.setVisibility(8);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            TextInputEditText textInputEditText = this.etFullNameView;
            jSONObject.put("username", String.valueOf(textInputEditText != null ? textInputEditText.getText() : null));
        } catch (Exception unused) {
        }
        String strNTsRtF9 = GTMLoader.pGHyP().nTsRtF9();
        Intrinsics.checkNotNullExpressionValue(strNTsRtF9, "getUserInfoUpdationUrl(...)");
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        Map mapZDWsfFRp = O0DWnU.zDWsfFRp(activity);
        RelativeLayout relativeLayout = this.rl_loader_parent;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
        }
        net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(this.mLoader);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("setDefaultParamsNeeded", Boolean.FALSE);
        linkedHashMap.put("timeOut", 0);
        linkedHashMap.put(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, CJRCommonNetworkCall.VerticalId.f809H5);
        CJRCommonNetworkCall cJRCommonNetworkCallEszJ2B0a = new ZTkvew3().eszJ2B0a(getContext(), strNTsRtF9, new XbU7b(), mapZDWsfFRp, null, CJRCommonNetworkCall.MethodType.PUT, jSONObject.toString(), new Vi.LNd998w(), CJRCommonNetworkCall.UserFacing.USER_FACING, linkedHashMap);
        if (cJRCommonNetworkCallEszJ2B0a != null) {
            cJRCommonNetworkCallEszJ2B0a.performNetworkRequest();
        }
    }

    /* JADX INFO: renamed from: k5jtefQd, reason: from getter */
    public final TextInputEditText getEtFullNameView() {
        return this.etFullNameView;
    }

    /* JADX INFO: renamed from: l67YuttP, reason: from getter */
    public final String getNameValidationError() {
        return this.nameValidationError;
    }

    @Override // Si.NUIvmoc
    public void lJEvO(H5Event event, Activity activity, Pi.MY3jR archServiceProviderImpl) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(activity, "activity");
        iQdQxA();
    }

    public final void nixfT0(androidx.fragment.app.VVpVRy fragment) {
        if (!isAdded() || getParentFragmentManager().ixFdeR()) {
            return;
        }
        fragment.show(getParentFragmentManager(), fragment.getTag());
    }

    /* JADX INFO: renamed from: oTNo2, reason: from getter */
    public final LottieAnimationView getMLoader() {
        return this.mLoader;
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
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
        View viewInflate = inflater.inflate(R.layout.fragment_consent_bottom_sheet, container, false);
        JSONObject jSONObject = this.dataObj;
        String strOptString = jSONObject != null ? jSONObject.optString("consentData") : null;
        if (strOptString != null) {
            this.consentData = new JSONObject(strOptString);
        }
        final FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(16);
        }
        final EditText editText = (EditText) viewInflate.findViewById(R.id.etFullName);
        final EditText editText2 = (EditText) viewInflate.findViewById(R.id.etEmailId);
        final TextView textView = (TextView) viewInflate.findViewById(R.id.txtFullName);
        final TextView textView2 = (TextView) viewInflate.findViewById(R.id.txtEmailID);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R.id.txtInputLayoutFullName);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(R.id.txtInputLayoutEmailId);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.tvNote);
        this.mLoader = (LottieAnimationView) viewInflate.findViewById(R.id.lottie_loader);
        this.rl_loader_parent = (RelativeLayout) viewInflate.findViewById(R.id.rlLottieLoader);
        this.rootview = (CoordinatorLayout) viewInflate.findViewById(R.id.rootView);
        this.btnAllow = (Button) viewInflate.findViewById(R.id.btnAllow);
        this.etFullNameView = (TextInputEditText) viewInflate.findViewById(R.id.etFullName);
        this.tvFullName = (TextView) viewInflate.findViewById(R.id.txtFullName);
        JSONObject jSONObject2 = this.consentData;
        JSONArray jSONArrayOptJSONArray = jSONObject2 != null ? jSONObject2.optJSONArray("permissions") : null;
        JSONObject jSONObject3 = this.consentData;
        String strOptString2 = jSONObject3 != null ? jSONObject3.optString("note") : null;
        JSONObject jSONObject4 = this.consentData;
        String strOptString3 = jSONObject4 != null ? jSONObject4.optString("tncUrl") : null;
        if (isAdded()) {
            net.one97.paytm.h5.provider.RFQ3AA8.rtsRj(activity, this.appUniqueId, new RFQ3AA8(viewInflate, strOptString2, textView3, strOptString3, textInputLayout, textInputLayout2, textView, textView2, editText, editText2, jSONArrayOptJSONArray, activity));
        }
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: Ei.AAnYcst
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                N1vNRFSd.zHXKq7(textView, editText, activity, view, z10);
            }
        });
        editText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: Ei.RFQ3AA8
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                N1vNRFSd.wfoNLtWI(textView2, editText2, activity, view, z10);
            }
        });
        editText.addTextChangedListener(new LNd998w(textView, editText, activity));
        editText2.addTextChangedListener(new C0036N1vNRFSd(textView2, editText2, activity));
        return viewInflate;
    }

    /* JADX INFO: renamed from: rVUZ0kT, reason: from getter */
    public final String getEmailValidationError() {
        return this.emailValidationError;
    }

    public final SpannableStringBuilder sxFvHXY(String str, String tncUrl, String appName) {
        Resources resources;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "(", 0, false, 6, (Object) null);
        if (iIndexOf$default != -1) {
            String strSubstring = str.substring(iIndexOf$default, StringsKt.indexOf$default((CharSequence) str, ")", iIndexOf$default, false, 4, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int length = strSubstring.length() + iIndexOf$default;
            spannableStringBuilder.setSpan(new AAnYcst(tncUrl, appName), iIndexOf$default, length - 1, 0);
            Context context = getContext();
            spannableStringBuilder.setSpan((context == null || (resources = context.getResources()) == null) ? null : new ForegroundColorSpan(resources.getColor(R.color.paytm_blue)), iIndexOf$default, length, 33);
        }
        return spannableStringBuilder;
    }

    public final void ujRx4Hw0(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.appName = str;
    }

    @Override // Si.NUIvmoc
    public void um2Aw(H5Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LksRT6.MY3jR mY3jREszJ2B0a = LksRT6.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.eszJ2B0a("SkipLogin", this);
        }
    }

    /* JADX INFO: renamed from: verQq, reason: from getter */
    public final String getNamePlaceHolder() {
        return this.namePlaceHolder;
    }

    public final void xUx1Ru(String str) {
        this.emailValidationError = str;
    }

    /* JADX INFO: renamed from: xdu68, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* JADX INFO: renamed from: y2LsG, reason: from getter */
    public final JSONObject getConsentData() {
        return this.consentData;
    }

    public final void zqnm7T(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LksRT6.MY3jR mY3jREszJ2B0a = LksRT6.eszJ2B0a.eszJ2B0a();
        if (mY3jREszJ2B0a != null) {
            mY3jREszJ2B0a.eLbhX59K();
        }
        p227hc.LNd998w.rtsRj(activity, false);
        final p497q7.JmXmcSi jmXmcSi = new p497q7.JmXmcSi(activity);
        jmXmcSi.setTitle(activity.getResources().getString(R.string.jr_h5_sessionTimeOutTitle));
        jmXmcSi.zDWsfFRp(activity.getResources().getString(R.string.jr_h5_sessionTimeOutMessage));
        jmXmcSi.setCancelable(false);
        jmXmcSi.eLbhX59K(-3, activity.getResources().getString(R.string.jr_h5_OK), new View.OnClickListener() { // from class: Ei.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                N1vNRFSd.gPR8wSDL(jmXmcSi, activity, view);
            }
        });
        jmXmcSi.show();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements net.one97.paytm.h5.provider.RFQ3AA8.MY3jR {
        public final /* synthetic */ View aXYSYCVY;
        public final /* synthetic */ TextInputLayout dUI84;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ TextView oZ7qYn;
        public final /* synthetic */ TextInputLayout osx7Pl0E;
        public final /* synthetic */ JSONArray q1ORKN;
        public final /* synthetic */ EditText qLLw0g;
        public final /* synthetic */ TextView rjljd6i;
        public final /* synthetic */ Context uTIfLNK0;
        public final /* synthetic */ TextView zDWsfFRp;
        public final /* synthetic */ EditText zPJpxWz;

        public RFQ3AA8(View view, String str, TextView textView, String str2, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextView textView2, TextView textView3, EditText editText, EditText editText2, JSONArray jSONArray, Context context) {
            this.aXYSYCVY = view;
            this.eLbhX59K = str;
            this.zDWsfFRp = textView;
            this.ivfTYNl = str2;
            this.osx7Pl0E = textInputLayout;
            this.dUI84 = textInputLayout2;
            this.oZ7qYn = textView2;
            this.rjljd6i = textView3;
            this.zPJpxWz = editText;
            this.qLLw0g = editText2;
            this.q1ORKN = jSONArray;
            this.uTIfLNK0 = context;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x02ff  */
        /* JADX WARN: Code duplicated, block: B:10:0x002a  */
        /* JADX WARN: Code duplicated, block: B:36:0x009b  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:40:0x00af  */
        /* JADX WARN: Code duplicated, block: B:51:0x00f9  */
        /* JADX WARN: Code duplicated, block: B:53:0x0103  */
        /* JADX WARN: Code duplicated, block: B:54:0x0108  */
        /* JADX WARN: Code duplicated, block: B:57:0x0115  */
        /* JADX WARN: Code duplicated, block: B:60:0x0131  */
        /* JADX WARN: Code duplicated, block: B:62:0x013b  */
        /* JADX WARN: Code duplicated, block: B:63:0x0140  */
        /* JADX WARN: Code duplicated, block: B:66:0x014b  */
        /* JADX WARN: Code duplicated, block: B:69:0x0167  */
        /* JADX WARN: Code duplicated, block: B:71:0x018b  */
        /* JADX WARN: Code duplicated, block: B:72:0x0190  */
        /* JADX WARN: Code duplicated, block: B:75:0x019e  */
        /* JADX WARN: Code duplicated, block: B:78:0x01af  */
        /* JADX WARN: Code duplicated, block: B:80:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:81:0x01bf  */
        /* JADX WARN: Code duplicated, block: B:82:0x01d3  */
        /* JADX WARN: Code duplicated, block: B:84:0x01e0  */
        /* JADX WARN: Code duplicated, block: B:85:0x0200  */
        /* JADX WARN: Code duplicated, block: B:88:0x021b  */
        /* JADX WARN: Code duplicated, block: B:90:0x0261  */
        /* JADX WARN: Code duplicated, block: B:92:0x0267  */
        /* JADX WARN: Code duplicated, block: B:98:0x02b9  */
        public static final void ivfTYNl(N1vNRFSd n1vNRFSd, Context context, TextInputLayout textInputLayout, TextInputLayout textInputLayout2, TextView textView, EditText editText, Context context2, TextView textView2, EditText editText2, View view) {
            String strELbhX59K;
            EditText editText3;
            Editable text;
            String strELbhX59K2;
            EditText editText4;
            Editable text2;
            String strAXYSYCVY;
            EditText editText5;
            Editable text3;
            EditText editText6;
            Editable text4;
            QChIE25g.MY3jR mY3jR = QChIE25g.eszJ2B0a;
            if (mY3jR.osx7Pl0E() && mY3jR.ivfTYNl()) {
                Db8eU7XV db8eU7XV = Db8eU7XV.eszJ2B0a;
                if (!db8eU7XV.zDWsfFRp() || !db8eU7XV.eLbhX59K()) {
                    if (mY3jR.osx7Pl0E()) {
                        strELbhX59K = mY3jR.eLbhX59K();
                        editText3 = textInputLayout.getEditText();
                        if (editText3 != null) {
                            text = editText3.getText();
                        } else {
                            text = null;
                        }
                        if (n1vNRFSd.eYV4OT(strELbhX59K, String.valueOf(text))) {
                            strELbhX59K2 = mY3jR.eLbhX59K();
                            editText4 = textInputLayout.getEditText();
                            if (editText4 != null) {
                                text2 = editText4.getText();
                            } else {
                                text2 = null;
                            }
                            if (n1vNRFSd.eYV4OT(strELbhX59K2, String.valueOf(text2))) {
                                strAXYSYCVY = mY3jR.aXYSYCVY();
                                editText5 = textInputLayout2.getEditText();
                                if (editText5 != null) {
                                    text3 = editText5.getText();
                                } else {
                                    text3 = null;
                                }
                                if (n1vNRFSd.eYV4OT(strAXYSYCVY, String.valueOf(text3))) {
                                    editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                    editText6 = textInputLayout.getEditText();
                                    if (editText6 != null) {
                                        text4 = editText6.getText();
                                    } else {
                                        text4 = null;
                                    }
                                    mY3jR.uTIfLNK0(String.valueOf(text4));
                                    EditText editText7 = textInputLayout2.getEditText();
                                    mY3jR.oZ7qYn(String.valueOf(editText7 != null ? editText7.getText() : null));
                                    if (mY3jR.osx7Pl0E()) {
                                        textView.setVisibility(8);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.iQdQxA();
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    } else {
                                        textView.setVisibility(4);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.dismiss();
                                            Jg4Z0Io9 jg4Z0Io9EszJ2B0a = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                            jg4Z0Io9EszJ2B0a.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                            n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a);
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    }
                                } else {
                                    editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                    editText6 = textInputLayout.getEditText();
                                    if (editText6 != null) {
                                        text4 = editText6.getText();
                                    } else {
                                        text4 = null;
                                    }
                                    mY3jR.uTIfLNK0(String.valueOf(text4));
                                    EditText editText8 = textInputLayout2.getEditText();
                                    mY3jR.oZ7qYn(String.valueOf(editText8 != null ? editText8.getText() : null));
                                    if (mY3jR.osx7Pl0E()) {
                                        textView.setVisibility(8);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.iQdQxA();
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    } else {
                                        textView.setVisibility(4);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.dismiss();
                                            Jg4Z0Io9 jg4Z0Io9EszJ2B0a2 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                            jg4Z0Io9EszJ2B0a2.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                            n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a2);
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    }
                                }
                            } else {
                                strAXYSYCVY = mY3jR.aXYSYCVY();
                                editText5 = textInputLayout2.getEditText();
                                if (editText5 != null) {
                                    text3 = editText5.getText();
                                } else {
                                    text3 = null;
                                }
                                if (n1vNRFSd.eYV4OT(strAXYSYCVY, String.valueOf(text3))) {
                                    editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                    editText6 = textInputLayout.getEditText();
                                    if (editText6 != null) {
                                        text4 = editText6.getText();
                                    } else {
                                        text4 = null;
                                    }
                                    mY3jR.uTIfLNK0(String.valueOf(text4));
                                    EditText editText9 = textInputLayout2.getEditText();
                                    mY3jR.oZ7qYn(String.valueOf(editText9 != null ? editText9.getText() : null));
                                    if (mY3jR.osx7Pl0E()) {
                                        textView.setVisibility(8);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.iQdQxA();
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    } else {
                                        textView.setVisibility(4);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.dismiss();
                                            Jg4Z0Io9 jg4Z0Io9EszJ2B0a3 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                            jg4Z0Io9EszJ2B0a3.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                            n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a3);
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    }
                                } else {
                                    editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                    editText6 = textInputLayout.getEditText();
                                    if (editText6 != null) {
                                        text4 = editText6.getText();
                                    } else {
                                        text4 = null;
                                    }
                                    mY3jR.uTIfLNK0(String.valueOf(text4));
                                    EditText editText10 = textInputLayout2.getEditText();
                                    mY3jR.oZ7qYn(String.valueOf(editText10 != null ? editText10.getText() : null));
                                    if (mY3jR.osx7Pl0E()) {
                                        textView.setVisibility(8);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.iQdQxA();
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    } else {
                                        textView.setVisibility(4);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.dismiss();
                                            Jg4Z0Io9 jg4Z0Io9EszJ2B0a4 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                            jg4Z0Io9EszJ2B0a4.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                            n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a4);
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    }
                                }
                            }
                        } else {
                            strELbhX59K2 = mY3jR.eLbhX59K();
                            editText4 = textInputLayout.getEditText();
                            if (editText4 != null) {
                                text2 = editText4.getText();
                            } else {
                                text2 = null;
                            }
                            if (n1vNRFSd.eYV4OT(strELbhX59K2, String.valueOf(text2))) {
                                strAXYSYCVY = mY3jR.aXYSYCVY();
                                editText5 = textInputLayout2.getEditText();
                                if (editText5 != null) {
                                    text3 = editText5.getText();
                                } else {
                                    text3 = null;
                                }
                                if (n1vNRFSd.eYV4OT(strAXYSYCVY, String.valueOf(text3))) {
                                    editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                    editText6 = textInputLayout.getEditText();
                                    if (editText6 != null) {
                                        text4 = editText6.getText();
                                    } else {
                                        text4 = null;
                                    }
                                    mY3jR.uTIfLNK0(String.valueOf(text4));
                                    EditText editText11 = textInputLayout2.getEditText();
                                    mY3jR.oZ7qYn(String.valueOf(editText11 != null ? editText11.getText() : null));
                                    if (mY3jR.osx7Pl0E()) {
                                        textView.setVisibility(8);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.iQdQxA();
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    } else {
                                        textView.setVisibility(4);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.dismiss();
                                            Jg4Z0Io9 jg4Z0Io9EszJ2B0a5 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                            jg4Z0Io9EszJ2B0a5.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                            n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a5);
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    }
                                } else {
                                    editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                    editText6 = textInputLayout.getEditText();
                                    if (editText6 != null) {
                                        text4 = editText6.getText();
                                    } else {
                                        text4 = null;
                                    }
                                    mY3jR.uTIfLNK0(String.valueOf(text4));
                                    EditText editText12 = textInputLayout2.getEditText();
                                    mY3jR.oZ7qYn(String.valueOf(editText12 != null ? editText12.getText() : null));
                                    if (mY3jR.osx7Pl0E()) {
                                        textView.setVisibility(8);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.iQdQxA();
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    } else {
                                        textView.setVisibility(4);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.dismiss();
                                            Jg4Z0Io9 jg4Z0Io9EszJ2B0a6 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                            jg4Z0Io9EszJ2B0a6.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                            n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a6);
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    }
                                }
                            } else {
                                strAXYSYCVY = mY3jR.aXYSYCVY();
                                editText5 = textInputLayout2.getEditText();
                                if (editText5 != null) {
                                    text3 = editText5.getText();
                                } else {
                                    text3 = null;
                                }
                                if (n1vNRFSd.eYV4OT(strAXYSYCVY, String.valueOf(text3))) {
                                    editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                    editText6 = textInputLayout.getEditText();
                                    if (editText6 != null) {
                                        text4 = editText6.getText();
                                    } else {
                                        text4 = null;
                                    }
                                    mY3jR.uTIfLNK0(String.valueOf(text4));
                                    EditText editText13 = textInputLayout2.getEditText();
                                    mY3jR.oZ7qYn(String.valueOf(editText13 != null ? editText13.getText() : null));
                                    if (mY3jR.osx7Pl0E()) {
                                        textView.setVisibility(8);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.iQdQxA();
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    } else {
                                        textView.setVisibility(4);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.dismiss();
                                            Jg4Z0Io9 jg4Z0Io9EszJ2B0a7 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                            jg4Z0Io9EszJ2B0a7.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                            n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a7);
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    }
                                } else {
                                    editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                    Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                    editText6 = textInputLayout.getEditText();
                                    if (editText6 != null) {
                                        text4 = editText6.getText();
                                    } else {
                                        text4 = null;
                                    }
                                    mY3jR.uTIfLNK0(String.valueOf(text4));
                                    EditText editText14 = textInputLayout2.getEditText();
                                    mY3jR.oZ7qYn(String.valueOf(editText14 != null ? editText14.getText() : null));
                                    if (mY3jR.osx7Pl0E()) {
                                        textView.setVisibility(8);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.iQdQxA();
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    } else {
                                        textView.setVisibility(4);
                                        textView2.setVisibility(8);
                                        if (CJRAppUtility.isNetworkAvailable(context2)) {
                                            n1vNRFSd.dismiss();
                                            Jg4Z0Io9 jg4Z0Io9EszJ2B0a8 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                            jg4Z0Io9EszJ2B0a8.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                            n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a8);
                                        } else {
                                            Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                        }
                                    }
                                }
                            }
                        }
                        if (Db8eU7XV.eszJ2B0a.aXYSYCVY()) {
                            net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Update Details Tapped", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Email Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                            return;
                        }
                        if (!mY3jR.osx7Pl0E()) {
                        }
                        if (mY3jR.ivfTYNl()) {
                            net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Update Details Tapped", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Email Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                            return;
                        } else {
                            net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Update Details Tapped", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                            return;
                        }
                    }
                    strELbhX59K = mY3jR.eLbhX59K();
                    editText3 = textInputLayout.getEditText();
                    if (editText3 != null) {
                        text = editText3.getText();
                    } else {
                        text = null;
                    }
                    if (n1vNRFSd.eYV4OT(strELbhX59K, String.valueOf(text))) {
                        strELbhX59K2 = mY3jR.eLbhX59K();
                        editText4 = textInputLayout.getEditText();
                        if (editText4 != null) {
                            text2 = editText4.getText();
                        } else {
                            text2 = null;
                        }
                        if (n1vNRFSd.eYV4OT(strELbhX59K2, String.valueOf(text2))) {
                            strAXYSYCVY = mY3jR.aXYSYCVY();
                            editText5 = textInputLayout2.getEditText();
                            if (editText5 != null) {
                                text3 = editText5.getText();
                            } else {
                                text3 = null;
                            }
                            if (n1vNRFSd.eYV4OT(strAXYSYCVY, String.valueOf(text3))) {
                                editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                editText6 = textInputLayout.getEditText();
                                if (editText6 != null) {
                                    text4 = editText6.getText();
                                } else {
                                    text4 = null;
                                }
                                mY3jR.uTIfLNK0(String.valueOf(text4));
                                EditText editText15 = textInputLayout2.getEditText();
                                mY3jR.oZ7qYn(String.valueOf(editText15 != null ? editText15.getText() : null));
                                if (mY3jR.osx7Pl0E()) {
                                    textView.setVisibility(8);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.iQdQxA();
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                } else {
                                    textView.setVisibility(4);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.dismiss();
                                        Jg4Z0Io9 jg4Z0Io9EszJ2B0a9 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                        jg4Z0Io9EszJ2B0a9.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                        n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a9);
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                }
                            } else {
                                editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                editText6 = textInputLayout.getEditText();
                                if (editText6 != null) {
                                    text4 = editText6.getText();
                                } else {
                                    text4 = null;
                                }
                                mY3jR.uTIfLNK0(String.valueOf(text4));
                                EditText editText16 = textInputLayout2.getEditText();
                                mY3jR.oZ7qYn(String.valueOf(editText16 != null ? editText16.getText() : null));
                                if (mY3jR.osx7Pl0E()) {
                                    textView.setVisibility(8);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.iQdQxA();
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                } else {
                                    textView.setVisibility(4);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.dismiss();
                                        Jg4Z0Io9 jg4Z0Io9EszJ2B0a10 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                        jg4Z0Io9EszJ2B0a10.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                        n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a10);
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                }
                            }
                        } else {
                            strAXYSYCVY = mY3jR.aXYSYCVY();
                            editText5 = textInputLayout2.getEditText();
                            if (editText5 != null) {
                                text3 = editText5.getText();
                            } else {
                                text3 = null;
                            }
                            if (n1vNRFSd.eYV4OT(strAXYSYCVY, String.valueOf(text3))) {
                                editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                editText6 = textInputLayout.getEditText();
                                if (editText6 != null) {
                                    text4 = editText6.getText();
                                } else {
                                    text4 = null;
                                }
                                mY3jR.uTIfLNK0(String.valueOf(text4));
                                EditText editText17 = textInputLayout2.getEditText();
                                mY3jR.oZ7qYn(String.valueOf(editText17 != null ? editText17.getText() : null));
                                if (mY3jR.osx7Pl0E()) {
                                    textView.setVisibility(8);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.iQdQxA();
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                } else {
                                    textView.setVisibility(4);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.dismiss();
                                        Jg4Z0Io9 jg4Z0Io9EszJ2B0a11 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                        jg4Z0Io9EszJ2B0a11.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                        n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a11);
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                }
                            } else {
                                editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                editText6 = textInputLayout.getEditText();
                                if (editText6 != null) {
                                    text4 = editText6.getText();
                                } else {
                                    text4 = null;
                                }
                                mY3jR.uTIfLNK0(String.valueOf(text4));
                                EditText editText18 = textInputLayout2.getEditText();
                                mY3jR.oZ7qYn(String.valueOf(editText18 != null ? editText18.getText() : null));
                                if (mY3jR.osx7Pl0E()) {
                                    textView.setVisibility(8);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.iQdQxA();
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                } else {
                                    textView.setVisibility(4);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.dismiss();
                                        Jg4Z0Io9 jg4Z0Io9EszJ2B0a12 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                        jg4Z0Io9EszJ2B0a12.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                        n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a12);
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                }
                            }
                        }
                    } else {
                        strELbhX59K2 = mY3jR.eLbhX59K();
                        editText4 = textInputLayout.getEditText();
                        if (editText4 != null) {
                            text2 = editText4.getText();
                        } else {
                            text2 = null;
                        }
                        if (n1vNRFSd.eYV4OT(strELbhX59K2, String.valueOf(text2))) {
                            strAXYSYCVY = mY3jR.aXYSYCVY();
                            editText5 = textInputLayout2.getEditText();
                            if (editText5 != null) {
                                text3 = editText5.getText();
                            } else {
                                text3 = null;
                            }
                            if (n1vNRFSd.eYV4OT(strAXYSYCVY, String.valueOf(text3))) {
                                editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                editText6 = textInputLayout.getEditText();
                                if (editText6 != null) {
                                    text4 = editText6.getText();
                                } else {
                                    text4 = null;
                                }
                                mY3jR.uTIfLNK0(String.valueOf(text4));
                                EditText editText19 = textInputLayout2.getEditText();
                                mY3jR.oZ7qYn(String.valueOf(editText19 != null ? editText19.getText() : null));
                                if (mY3jR.osx7Pl0E()) {
                                    textView.setVisibility(8);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.iQdQxA();
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                } else {
                                    textView.setVisibility(4);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.dismiss();
                                        Jg4Z0Io9 jg4Z0Io9EszJ2B0a13 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                        jg4Z0Io9EszJ2B0a13.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                        n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a13);
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                }
                            } else {
                                editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                editText6 = textInputLayout.getEditText();
                                if (editText6 != null) {
                                    text4 = editText6.getText();
                                } else {
                                    text4 = null;
                                }
                                mY3jR.uTIfLNK0(String.valueOf(text4));
                                EditText editText110 = textInputLayout2.getEditText();
                                mY3jR.oZ7qYn(String.valueOf(editText110 != null ? editText110.getText() : null));
                                if (mY3jR.osx7Pl0E()) {
                                    textView.setVisibility(8);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.iQdQxA();
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                } else {
                                    textView.setVisibility(4);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.dismiss();
                                        Jg4Z0Io9 jg4Z0Io9EszJ2B0a14 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                        jg4Z0Io9EszJ2B0a14.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                        n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a14);
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                }
                            }
                        } else {
                            strAXYSYCVY = mY3jR.aXYSYCVY();
                            editText5 = textInputLayout2.getEditText();
                            if (editText5 != null) {
                                text3 = editText5.getText();
                            } else {
                                text3 = null;
                            }
                            if (n1vNRFSd.eYV4OT(strAXYSYCVY, String.valueOf(text3))) {
                                editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                editText6 = textInputLayout.getEditText();
                                if (editText6 != null) {
                                    text4 = editText6.getText();
                                } else {
                                    text4 = null;
                                }
                                mY3jR.uTIfLNK0(String.valueOf(text4));
                                EditText editText111 = textInputLayout2.getEditText();
                                mY3jR.oZ7qYn(String.valueOf(editText111 != null ? editText111.getText() : null));
                                if (mY3jR.osx7Pl0E()) {
                                    textView.setVisibility(8);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.iQdQxA();
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                } else {
                                    textView.setVisibility(4);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.dismiss();
                                        Jg4Z0Io9 jg4Z0Io9EszJ2B0a15 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                        jg4Z0Io9EszJ2B0a15.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                        n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a15);
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                }
                            } else {
                                editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                editText6 = textInputLayout.getEditText();
                                if (editText6 != null) {
                                    text4 = editText6.getText();
                                } else {
                                    text4 = null;
                                }
                                mY3jR.uTIfLNK0(String.valueOf(text4));
                                EditText editText112 = textInputLayout2.getEditText();
                                mY3jR.oZ7qYn(String.valueOf(editText112 != null ? editText112.getText() : null));
                                if (mY3jR.osx7Pl0E()) {
                                    textView.setVisibility(8);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.iQdQxA();
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                } else {
                                    textView.setVisibility(4);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.dismiss();
                                        Jg4Z0Io9 jg4Z0Io9EszJ2B0a16 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                        jg4Z0Io9EszJ2B0a16.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                        n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a16);
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                }
                            }
                        }
                    }
                    if (Db8eU7XV.eszJ2B0a.aXYSYCVY()) {
                        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Update Details Tapped", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Email Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                        return;
                    }
                    if (!mY3jR.osx7Pl0E()) {
                    }
                    if (mY3jR.ivfTYNl()) {
                        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Update Details Tapped", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Email Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                        return;
                    } else {
                        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Update Details Tapped", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                        return;
                    }
                }
            } else if ((mY3jR.osx7Pl0E() || !Db8eU7XV.eszJ2B0a.zDWsfFRp() || mY3jR.ivfTYNl()) && ((!mY3jR.ivfTYNl() || !Db8eU7XV.eszJ2B0a.eLbhX59K() || mY3jR.osx7Pl0E()) && (mY3jR.ivfTYNl() || mY3jR.osx7Pl0E()))) {
                strELbhX59K = mY3jR.eLbhX59K();
                editText3 = textInputLayout.getEditText();
                if (editText3 != null) {
                    text = editText3.getText();
                } else {
                    text = null;
                }
                if (n1vNRFSd.eYV4OT(strELbhX59K, String.valueOf(text)) || !mY3jR.osx7Pl0E()) {
                    strELbhX59K2 = mY3jR.eLbhX59K();
                    editText4 = textInputLayout.getEditText();
                    if (editText4 != null) {
                        text2 = editText4.getText();
                    } else {
                        text2 = null;
                    }
                    if (n1vNRFSd.eYV4OT(strELbhX59K2, String.valueOf(text2)) || !mY3jR.osx7Pl0E()) {
                        strAXYSYCVY = mY3jR.aXYSYCVY();
                        editText5 = textInputLayout2.getEditText();
                        if (editText5 != null) {
                            text3 = editText5.getText();
                        } else {
                            text3 = null;
                        }
                        if (n1vNRFSd.eYV4OT(strAXYSYCVY, String.valueOf(text3)) || !mY3jR.ivfTYNl()) {
                            editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                            editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                            Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                            editText6 = textInputLayout.getEditText();
                            if (editText6 != null) {
                                text4 = editText6.getText();
                            } else {
                                text4 = null;
                            }
                            mY3jR.uTIfLNK0(String.valueOf(text4));
                            EditText editText113 = textInputLayout2.getEditText();
                            mY3jR.oZ7qYn(String.valueOf(editText113 != null ? editText113.getText() : null));
                            if (mY3jR.osx7Pl0E()) {
                                textView.setVisibility(8);
                                textView2.setVisibility(8);
                                if (CJRAppUtility.isNetworkAvailable(context2)) {
                                    n1vNRFSd.iQdQxA();
                                } else {
                                    Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                }
                            } else {
                                textView.setVisibility(4);
                                textView2.setVisibility(8);
                                if (CJRAppUtility.isNetworkAvailable(context2)) {
                                    n1vNRFSd.dismiss();
                                    Jg4Z0Io9 jg4Z0Io9EszJ2B0a17 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                    jg4Z0Io9EszJ2B0a17.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                    n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a17);
                                } else {
                                    Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                }
                            }
                        } else {
                            textView.setVisibility(8);
                            textView2.setVisibility(0);
                            textView2.setText(n1vNRFSd.getEmailValidationError());
                            editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.red));
                        }
                    } else {
                        textView.setVisibility(0);
                        textView.setText(n1vNRFSd.getNameValidationError());
                        editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.red));
                        textView2.setVisibility(8);
                    }
                } else {
                    String strAXYSYCVY2 = mY3jR.aXYSYCVY();
                    EditText editText20 = textInputLayout2.getEditText();
                    if (n1vNRFSd.eYV4OT(strAXYSYCVY2, String.valueOf(editText20 != null ? editText20.getText() : null)) || !mY3jR.ivfTYNl()) {
                        strELbhX59K2 = mY3jR.eLbhX59K();
                        editText4 = textInputLayout.getEditText();
                        if (editText4 != null) {
                            text2 = editText4.getText();
                        } else {
                            text2 = null;
                        }
                        if (n1vNRFSd.eYV4OT(strELbhX59K2, String.valueOf(text2))) {
                            strAXYSYCVY = mY3jR.aXYSYCVY();
                            editText5 = textInputLayout2.getEditText();
                            if (editText5 != null) {
                                text3 = editText5.getText();
                            } else {
                                text3 = null;
                            }
                            if (n1vNRFSd.eYV4OT(strAXYSYCVY, String.valueOf(text3))) {
                                editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                editText6 = textInputLayout.getEditText();
                                if (editText6 != null) {
                                    text4 = editText6.getText();
                                } else {
                                    text4 = null;
                                }
                                mY3jR.uTIfLNK0(String.valueOf(text4));
                                EditText editText114 = textInputLayout2.getEditText();
                                mY3jR.oZ7qYn(String.valueOf(editText114 != null ? editText114.getText() : null));
                                if (mY3jR.osx7Pl0E()) {
                                    textView.setVisibility(8);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.iQdQxA();
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                } else {
                                    textView.setVisibility(4);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.dismiss();
                                        Jg4Z0Io9 jg4Z0Io9EszJ2B0a18 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                        jg4Z0Io9EszJ2B0a18.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                        n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a18);
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                }
                            } else {
                                editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                editText6 = textInputLayout.getEditText();
                                if (editText6 != null) {
                                    text4 = editText6.getText();
                                } else {
                                    text4 = null;
                                }
                                mY3jR.uTIfLNK0(String.valueOf(text4));
                                EditText editText115 = textInputLayout2.getEditText();
                                mY3jR.oZ7qYn(String.valueOf(editText115 != null ? editText115.getText() : null));
                                if (mY3jR.osx7Pl0E()) {
                                    textView.setVisibility(8);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.iQdQxA();
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                } else {
                                    textView.setVisibility(4);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.dismiss();
                                        Jg4Z0Io9 jg4Z0Io9EszJ2B0a19 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                        jg4Z0Io9EszJ2B0a19.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                        n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a19);
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                }
                            }
                        } else {
                            strAXYSYCVY = mY3jR.aXYSYCVY();
                            editText5 = textInputLayout2.getEditText();
                            if (editText5 != null) {
                                text3 = editText5.getText();
                            } else {
                                text3 = null;
                            }
                            if (n1vNRFSd.eYV4OT(strAXYSYCVY, String.valueOf(text3))) {
                                editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                editText6 = textInputLayout.getEditText();
                                if (editText6 != null) {
                                    text4 = editText6.getText();
                                } else {
                                    text4 = null;
                                }
                                mY3jR.uTIfLNK0(String.valueOf(text4));
                                EditText editText116 = textInputLayout2.getEditText();
                                mY3jR.oZ7qYn(String.valueOf(editText116 != null ? editText116.getText() : null));
                                if (mY3jR.osx7Pl0E()) {
                                    textView.setVisibility(8);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.iQdQxA();
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                } else {
                                    textView.setVisibility(4);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.dismiss();
                                        Jg4Z0Io9 jg4Z0Io9EszJ2B0a110 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                        jg4Z0Io9EszJ2B0a110.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                        n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a110);
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                }
                            } else {
                                editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.paytm_blue));
                                Db8eU7XV.eszJ2B0a.ivfTYNl(String.valueOf(editText2.getText()));
                                editText6 = textInputLayout.getEditText();
                                if (editText6 != null) {
                                    text4 = editText6.getText();
                                } else {
                                    text4 = null;
                                }
                                mY3jR.uTIfLNK0(String.valueOf(text4));
                                EditText editText117 = textInputLayout2.getEditText();
                                mY3jR.oZ7qYn(String.valueOf(editText117 != null ? editText117.getText() : null));
                                if (mY3jR.osx7Pl0E()) {
                                    textView.setVisibility(8);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.iQdQxA();
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                } else {
                                    textView.setVisibility(4);
                                    textView2.setVisibility(8);
                                    if (CJRAppUtility.isNetworkAvailable(context2)) {
                                        n1vNRFSd.dismiss();
                                        Jg4Z0Io9 jg4Z0Io9EszJ2B0a111 = Jg4Z0Io9.INSTANCE.eszJ2B0a(n1vNRFSd.getAppName(), n1vNRFSd.dataObj, n1vNRFSd.appUniqueId);
                                        jg4Z0Io9EszJ2B0a111.aDAs2Wj(n1vNRFSd.bridgeCtx);
                                        n1vNRFSd.nixfT0(jg4Z0Io9EszJ2B0a111);
                                    } else {
                                        Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                                    }
                                }
                            }
                        }
                    } else {
                        textView.setVisibility(0);
                        textView.setText(n1vNRFSd.getNameValidationError());
                        editText.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.red));
                        textView2.setVisibility(0);
                        textView2.setText(n1vNRFSd.getEmailValidationError());
                        editText2.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context2, R.color.red));
                    }
                }
                if (Db8eU7XV.eszJ2B0a.aXYSYCVY()) {
                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Update Details Tapped", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Email Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                    return;
                }
                if (!mY3jR.osx7Pl0E() && mY3jR.ivfTYNl()) {
                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Update Details Tapped", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name and Email Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                    return;
                } else if (mY3jR.ivfTYNl()) {
                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Update Details Tapped", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Email Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                    return;
                } else {
                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Update Details Tapped", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                    return;
                }
            }
            FragmentActivity activity = n1vNRFSd.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
            if (!CJRAppUtility.isNetworkAvailable(activity)) {
                Toast.makeText(n1vNRFSd.getActivity(), context.getResources().getString(R.string.jr_h5_NoInternetConnectivity), 1).show();
                return;
            }
            n1vNRFSd.dismiss();
            LksRT6.MY3jR mY3jREszJ2B0a = LksRT6.eszJ2B0a.eszJ2B0a();
            if (mY3jREszJ2B0a != null) {
                mY3jREszJ2B0a.aXYSYCVY(true);
            }
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0430  */
        /* JADX WARN: Code duplicated, block: B:106:0x043c  */
        /* JADX WARN: Code duplicated, block: B:111:0x044d  */
        /* JADX WARN: Code duplicated, block: B:114:0x0477  */
        /* JADX WARN: Code duplicated, block: B:117:0x04a0  */
        /* JADX WARN: Code duplicated, block: B:120:0x04e1  */
        /* JADX WARN: Code duplicated, block: B:122:0x04e7  */
        /* JADX WARN: Code duplicated, block: B:125:0x0528  */
        /* JADX WARN: Code duplicated, block: B:127:0x052e  */
        /* JADX WARN: Code duplicated, block: B:38:0x0167  */
        /* JADX WARN: Code duplicated, block: B:59:0x0287  */
        /* JADX WARN: Code duplicated, block: B:64:0x02cd  */
        /* JADX WARN: Code duplicated, block: B:66:0x02d3  */
        /* JADX WARN: Code duplicated, block: B:68:0x02db  */
        /* JADX WARN: Code duplicated, block: B:70:0x02f1  */
        /* JADX WARN: Code duplicated, block: B:72:0x0306  */
        /* JADX WARN: Code duplicated, block: B:74:0x032c  */
        /* JADX WARN: Code duplicated, block: B:76:0x0364  */
        /* JADX WARN: Code duplicated, block: B:78:0x036b  */
        /* JADX WARN: Code duplicated, block: B:80:0x038b  */
        /* JADX WARN: Code duplicated, block: B:82:0x03b2  */
        /* JADX WARN: Code duplicated, block: B:88:0x03c9  */
        /* JADX WARN: Code duplicated, block: B:91:0x03d2  */
        /* JADX WARN: Code duplicated, block: B:93:0x03f7  */
        /* JADX WARN: Code duplicated, block: B:97:0x0404  */
        public static final void zDWsfFRp(p712xd.MY3jR mY3jR, final N1vNRFSd n1vNRFSd, View view, String str, TextView textView, String str2, final TextInputLayout textInputLayout, final TextInputLayout textInputLayout2, final TextView textView2, final TextView textView3, final EditText editText, final EditText editText2, JSONArray jSONArray, final Context context) {
            String strBsO5Vo;
            String strBsO5Vo2;
            QChIE25g.MY3jR mY3jR2;
            int length;
            int i10;
            String strOptString;
            String str3;
            boolean zEquals;
            String str4;
            String str5;
            boolean z10;
            int i11;
            Db8eU7XV db8eU7XV;
            if (mY3jR != null) {
                String appName = mY3jR.getAppName();
                if (appName == null) {
                    appName = "";
                }
                n1vNRFSd.ujRx4Hw0(appName);
                if (n1vNRFSd.isAdded()) {
                    final FragmentActivity activity = n1vNRFSd.getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
                    String strOptString2 = n1vNRFSd.getConsentData().optString(SFAsyncDataSourceManager.DESTINATION_HEADER);
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    ((TextView) view.findViewById(R.id.tvDescription)).setText(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(strOptString2, "$", "", false, 4, (Object) null), "{", "", false, 4, (Object) null), CJRConstants.APP, n1vNRFSd.getAppName(), false, 4, (Object) null), "}", "", false, 4, (Object) null));
                    if (!TextUtils.isEmpty(str)) {
                        if (textView != null) {
                            textView.setVisibility(0);
                        }
                        String str6 = str + " (" + activity.getResources().getString(R.string.jr_h5_link) + ")";
                        if (textView != null) {
                            textView.setMovementMethod(LinkMovementMethod.getInstance());
                        }
                        if (textView != null) {
                            textView.setText(n1vNRFSd.sxFvHXY(str6, String.valueOf(str2), n1vNRFSd.getAppName()));
                        }
                    }
                    String string = activity.getResources().getString(R.string.jr_h5_updateDetails_login);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str7 = String.format(string, Arrays.copyOf(new Object[]{n1vNRFSd.getAppName()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                    String string2 = activity.getResources().getString(R.string.jr_h5_loginInApp);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str8 = String.format(string2, Arrays.copyOf(new Object[]{n1vNRFSd.getAppName()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                    QChIE25g.MY3jR mY3jR3 = QChIE25g.eszJ2B0a;
                    if ((mY3jR3.osx7Pl0E() && Db8eU7XV.eszJ2B0a.zDWsfFRp() && !mY3jR3.ivfTYNl()) || (mY3jR3.ivfTYNl() && Db8eU7XV.eszJ2B0a.eLbhX59K() && !mY3jR3.osx7Pl0E())) {
                        textInputLayout.setVisibility(8);
                        textInputLayout2.setVisibility(8);
                        textView2.setVisibility(8);
                        textView3.setVisibility(8);
                        ((TextView) view.findViewById(R.id.tvHeader)).setText(str8);
                        ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_Login));
                    } else {
                        if (mY3jR3.ivfTYNl()) {
                            Db8eU7XV db8eU7XV2 = Db8eU7XV.eszJ2B0a;
                            if (db8eU7XV2.eLbhX59K() && mY3jR3.osx7Pl0E() && db8eU7XV2.zDWsfFRp()) {
                                textInputLayout.setVisibility(8);
                                textInputLayout2.setVisibility(8);
                                textView2.setVisibility(8);
                                textView3.setVisibility(8);
                                ((TextView) view.findViewById(R.id.tvHeader)).setText(str8);
                                ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_Login));
                            }
                        }
                        if (mY3jR3.ivfTYNl() && mY3jR3.osx7Pl0E() && !Db8eU7XV.eszJ2B0a.zDWsfFRp()) {
                            editText.setText(mY3jR3.zDWsfFRp());
                            editText2.setText(mY3jR3.eszJ2B0a());
                            textInputLayout.setVisibility(0);
                            textInputLayout2.setVisibility(0);
                            textView2.setVisibility(8);
                            textView3.setVisibility(8);
                            String string3 = activity.getResources().getString(R.string.jr_h5_updateDetails_login);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            String str9 = String.format(string3, Arrays.copyOf(new Object[]{n1vNRFSd.getAppName()}, 1));
                            Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                            ((TextView) view.findViewById(R.id.tvHeader)).setText(str9);
                            ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                        } else if (mY3jR3.ivfTYNl() && mY3jR3.osx7Pl0E()) {
                            Db8eU7XV db8eU7XV3 = Db8eU7XV.eszJ2B0a;
                            if (!db8eU7XV3.eLbhX59K()) {
                                editText.setText(mY3jR3.zDWsfFRp());
                                editText2.setText(mY3jR3.eszJ2B0a());
                                textInputLayout.setVisibility(0);
                                textInputLayout2.setVisibility(0);
                                if (db8eU7XV3.aXYSYCVY()) {
                                    textInputLayout.setVisibility(8);
                                    textView2.setVisibility(4);
                                    textView3.setVisibility(0);
                                    textView3.setText(activity.getResources().getString(R.string.jr_h5_EmailLinkedToAnotherAccount));
                                } else {
                                    textView2.setVisibility(8);
                                    textView3.setVisibility(8);
                                }
                                ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                            } else if (!mY3jR3.osx7Pl0E()) {
                                if (mY3jR3.ivfTYNl()) {
                                    db8eU7XV = Db8eU7XV.eszJ2B0a;
                                    if (db8eU7XV.eLbhX59K()) {
                                        CPitRVD.MY3jR mY3jR4 = CPitRVD.eszJ2B0a;
                                        FragmentActivity activity2 = n1vNRFSd.getActivity();
                                        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type android.content.Context");
                                        Context applicationContext = activity2.getApplicationContext();
                                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                        strBsO5Vo = mY3jR4.aXYSYCVY(applicationContext).bsO5Vo("display_name", null, true);
                                        FragmentActivity activity3 = n1vNRFSd.getActivity();
                                        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type android.content.Context");
                                        Context applicationContext2 = activity3.getApplicationContext();
                                        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                                        strBsO5Vo2 = mY3jR4.aXYSYCVY(applicationContext2).bsO5Vo("email", null, true);
                                        if (jSONArray != null) {
                                            length = jSONArray.length();
                                            i10 = 0;
                                            while (i10 < length) {
                                                strOptString = jSONArray.optJSONObject(i10).optString("key");
                                                str3 = strBsO5Vo2;
                                                zEquals = StringsKt.equals(strOptString, "name", true);
                                                str4 = pJAFbdR.CpqtGXVxJCXPPgO;
                                                int i12 = length;
                                                if (zEquals) {
                                                    QChIE25g.MY3jR mY3jR5 = QChIE25g.eszJ2B0a;
                                                    str5 = strBsO5Vo;
                                                    mY3jR5.qLLw0g(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                                    n1vNRFSd.bbm3Ae8Q(jSONArray.optJSONObject(i10).optString("validationError"));
                                                    n1vNRFSd.b2Rm3GCi(jSONArray.optJSONObject(i10).optString(str4));
                                                    if (str5 != null) {
                                                    }
                                                    z10 = true;
                                                    mY3jR5.q1ORKN(true);
                                                    textInputLayout.setVisibility(0);
                                                    if (StringsKt.equals(strOptString, "email", z10)) {
                                                        QChIE25g.MY3jR mY3jR6 = QChIE25g.eszJ2B0a;
                                                        mY3jR6.zPJpxWz(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                                        n1vNRFSd.xUx1Ru(jSONArray.optJSONObject(i10).optString("validationError"));
                                                        n1vNRFSd.eLTtT(jSONArray.optJSONObject(i10).optString(str4));
                                                        if (str3 != null) {
                                                        }
                                                        i11 = 1;
                                                        mY3jR6.rjljd6i(true);
                                                        textInputLayout2.setVisibility(0);
                                                    } else {
                                                        i11 = 1;
                                                    }
                                                    i10 += i11;
                                                    strBsO5Vo2 = str3;
                                                    length = i12;
                                                    strBsO5Vo = str5;
                                                } else {
                                                    str5 = strBsO5Vo;
                                                }
                                                z10 = true;
                                                if (StringsKt.equals(strOptString, "email", z10)) {
                                                    QChIE25g.MY3jR mY3jR7 = QChIE25g.eszJ2B0a;
                                                    mY3jR7.zPJpxWz(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                                    n1vNRFSd.xUx1Ru(jSONArray.optJSONObject(i10).optString("validationError"));
                                                    n1vNRFSd.eLTtT(jSONArray.optJSONObject(i10).optString(str4));
                                                    if (str3 != null) {
                                                    }
                                                    i11 = 1;
                                                    mY3jR7.rjljd6i(true);
                                                    textInputLayout2.setVisibility(0);
                                                } else {
                                                    i11 = 1;
                                                }
                                                i10 += i11;
                                                strBsO5Vo2 = str3;
                                                length = i12;
                                                strBsO5Vo = str5;
                                            }
                                        }
                                        textInputLayout.setHint(n1vNRFSd.getNamePlaceHolder());
                                        textInputLayout2.setHint(n1vNRFSd.getEmailPlaceHolder());
                                        mY3jR2 = QChIE25g.eszJ2B0a;
                                        if (mY3jR2.osx7Pl0E()) {
                                            textView2.setVisibility(8);
                                        } else {
                                            textView2.setVisibility(8);
                                        }
                                        if (mY3jR2.osx7Pl0E()) {
                                            ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                            ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                                        } else {
                                            ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                            ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                                        }
                                        if (!mY3jR2.osx7Pl0E()) {
                                            if (!mY3jR2.osx7Pl0E()) {
                                                if (mY3jR2.osx7Pl0E()) {
                                                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                                }
                                            } else if (mY3jR2.osx7Pl0E()) {
                                                net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                            }
                                        } else if (!mY3jR2.osx7Pl0E()) {
                                            if (mY3jR2.osx7Pl0E()) {
                                                net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                            }
                                        } else if (mY3jR2.osx7Pl0E()) {
                                            net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                        }
                                    } else {
                                        editText2.setText(mY3jR3.eszJ2B0a());
                                        textInputLayout2.setVisibility(0);
                                        textInputLayout.setVisibility(8);
                                        if (db8eU7XV.aXYSYCVY()) {
                                            textView2.setVisibility(4);
                                            textView3.setVisibility(0);
                                            textView3.setText(activity.getResources().getString(R.string.jr_h5_EmailLinkedToAnotherAccount));
                                        } else {
                                            textView2.setVisibility(8);
                                            textView3.setVisibility(8);
                                        }
                                        ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                        ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                                    }
                                } else {
                                    CPitRVD.MY3jR mY3jR8 = CPitRVD.eszJ2B0a;
                                    FragmentActivity activity4 = n1vNRFSd.getActivity();
                                    Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type android.content.Context");
                                    Context applicationContext3 = activity4.getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                                    strBsO5Vo = mY3jR8.aXYSYCVY(applicationContext3).bsO5Vo("display_name", null, true);
                                    FragmentActivity activity5 = n1vNRFSd.getActivity();
                                    Intrinsics.checkNotNull(activity5, "null cannot be cast to non-null type android.content.Context");
                                    Context applicationContext4 = activity5.getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
                                    strBsO5Vo2 = mY3jR8.aXYSYCVY(applicationContext4).bsO5Vo("email", null, true);
                                    if (jSONArray != null) {
                                        length = jSONArray.length();
                                        i10 = 0;
                                        while (i10 < length) {
                                            strOptString = jSONArray.optJSONObject(i10).optString("key");
                                            str3 = strBsO5Vo2;
                                            zEquals = StringsKt.equals(strOptString, "name", true);
                                            str4 = pJAFbdR.CpqtGXVxJCXPPgO;
                                            int i13 = length;
                                            if (zEquals) {
                                                QChIE25g.MY3jR mY3jR9 = QChIE25g.eszJ2B0a;
                                                str5 = strBsO5Vo;
                                                mY3jR9.qLLw0g(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                                n1vNRFSd.bbm3Ae8Q(jSONArray.optJSONObject(i10).optString("validationError"));
                                                n1vNRFSd.b2Rm3GCi(jSONArray.optJSONObject(i10).optString(str4));
                                                if (str5 != null) {
                                                }
                                                z10 = true;
                                                mY3jR9.q1ORKN(true);
                                                textInputLayout.setVisibility(0);
                                                if (StringsKt.equals(strOptString, "email", z10)) {
                                                    QChIE25g.MY3jR mY3jR10 = QChIE25g.eszJ2B0a;
                                                    mY3jR10.zPJpxWz(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                                    n1vNRFSd.xUx1Ru(jSONArray.optJSONObject(i10).optString("validationError"));
                                                    n1vNRFSd.eLTtT(jSONArray.optJSONObject(i10).optString(str4));
                                                    if (str3 != null) {
                                                    }
                                                    i11 = 1;
                                                    mY3jR10.rjljd6i(true);
                                                    textInputLayout2.setVisibility(0);
                                                } else {
                                                    i11 = 1;
                                                }
                                                i10 += i11;
                                                strBsO5Vo2 = str3;
                                                length = i13;
                                                strBsO5Vo = str5;
                                            } else {
                                                str5 = strBsO5Vo;
                                            }
                                            z10 = true;
                                            if (StringsKt.equals(strOptString, "email", z10)) {
                                                QChIE25g.MY3jR mY3jR11 = QChIE25g.eszJ2B0a;
                                                mY3jR11.zPJpxWz(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                                n1vNRFSd.xUx1Ru(jSONArray.optJSONObject(i10).optString("validationError"));
                                                n1vNRFSd.eLTtT(jSONArray.optJSONObject(i10).optString(str4));
                                                if (str3 != null) {
                                                }
                                                i11 = 1;
                                                mY3jR11.rjljd6i(true);
                                                textInputLayout2.setVisibility(0);
                                            } else {
                                                i11 = 1;
                                            }
                                            i10 += i11;
                                            strBsO5Vo2 = str3;
                                            length = i13;
                                            strBsO5Vo = str5;
                                        }
                                    }
                                    textInputLayout.setHint(n1vNRFSd.getNamePlaceHolder());
                                    textInputLayout2.setHint(n1vNRFSd.getEmailPlaceHolder());
                                    mY3jR2 = QChIE25g.eszJ2B0a;
                                    if (mY3jR2.osx7Pl0E()) {
                                        textView2.setVisibility(8);
                                    } else {
                                        textView2.setVisibility(8);
                                    }
                                    if (mY3jR2.osx7Pl0E()) {
                                        ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                        ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                                    } else {
                                        ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                        ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                                    }
                                    if (!mY3jR2.osx7Pl0E()) {
                                        if (!mY3jR2.osx7Pl0E()) {
                                            if (mY3jR2.osx7Pl0E()) {
                                                net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                            }
                                        } else if (mY3jR2.osx7Pl0E()) {
                                            net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                        }
                                    } else if (!mY3jR2.osx7Pl0E()) {
                                        if (mY3jR2.osx7Pl0E()) {
                                            net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                        }
                                    } else if (mY3jR2.osx7Pl0E()) {
                                        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                    }
                                }
                            } else if (mY3jR3.ivfTYNl()) {
                                db8eU7XV = Db8eU7XV.eszJ2B0a;
                                if (db8eU7XV.eLbhX59K()) {
                                    editText2.setText(mY3jR3.eszJ2B0a());
                                    textInputLayout2.setVisibility(0);
                                    textInputLayout.setVisibility(8);
                                    if (db8eU7XV.aXYSYCVY()) {
                                        textView2.setVisibility(4);
                                        textView3.setVisibility(0);
                                        textView3.setText(activity.getResources().getString(R.string.jr_h5_EmailLinkedToAnotherAccount));
                                    } else {
                                        textView2.setVisibility(8);
                                        textView3.setVisibility(8);
                                    }
                                    ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                    ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                                } else {
                                    CPitRVD.MY3jR mY3jR12 = CPitRVD.eszJ2B0a;
                                    FragmentActivity activity6 = n1vNRFSd.getActivity();
                                    Intrinsics.checkNotNull(activity6, "null cannot be cast to non-null type android.content.Context");
                                    Context applicationContext5 = activity6.getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext5, "getApplicationContext(...)");
                                    strBsO5Vo = mY3jR12.aXYSYCVY(applicationContext5).bsO5Vo("display_name", null, true);
                                    FragmentActivity activity7 = n1vNRFSd.getActivity();
                                    Intrinsics.checkNotNull(activity7, "null cannot be cast to non-null type android.content.Context");
                                    Context applicationContext6 = activity7.getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext6, "getApplicationContext(...)");
                                    strBsO5Vo2 = mY3jR12.aXYSYCVY(applicationContext6).bsO5Vo("email", null, true);
                                    if (jSONArray != null) {
                                        length = jSONArray.length();
                                        i10 = 0;
                                        while (i10 < length) {
                                            strOptString = jSONArray.optJSONObject(i10).optString("key");
                                            str3 = strBsO5Vo2;
                                            zEquals = StringsKt.equals(strOptString, "name", true);
                                            str4 = pJAFbdR.CpqtGXVxJCXPPgO;
                                            int i14 = length;
                                            if (zEquals) {
                                                QChIE25g.MY3jR mY3jR13 = QChIE25g.eszJ2B0a;
                                                str5 = strBsO5Vo;
                                                mY3jR13.qLLw0g(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                                n1vNRFSd.bbm3Ae8Q(jSONArray.optJSONObject(i10).optString("validationError"));
                                                n1vNRFSd.b2Rm3GCi(jSONArray.optJSONObject(i10).optString(str4));
                                                if (str5 != null) {
                                                }
                                                z10 = true;
                                                mY3jR13.q1ORKN(true);
                                                textInputLayout.setVisibility(0);
                                                if (StringsKt.equals(strOptString, "email", z10)) {
                                                    QChIE25g.MY3jR mY3jR14 = QChIE25g.eszJ2B0a;
                                                    mY3jR14.zPJpxWz(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                                    n1vNRFSd.xUx1Ru(jSONArray.optJSONObject(i10).optString("validationError"));
                                                    n1vNRFSd.eLTtT(jSONArray.optJSONObject(i10).optString(str4));
                                                    if (str3 != null) {
                                                    }
                                                    i11 = 1;
                                                    mY3jR14.rjljd6i(true);
                                                    textInputLayout2.setVisibility(0);
                                                } else {
                                                    i11 = 1;
                                                }
                                                i10 += i11;
                                                strBsO5Vo2 = str3;
                                                length = i14;
                                                strBsO5Vo = str5;
                                            } else {
                                                str5 = strBsO5Vo;
                                            }
                                            z10 = true;
                                            if (StringsKt.equals(strOptString, "email", z10)) {
                                                QChIE25g.MY3jR mY3jR15 = QChIE25g.eszJ2B0a;
                                                mY3jR15.zPJpxWz(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                                n1vNRFSd.xUx1Ru(jSONArray.optJSONObject(i10).optString("validationError"));
                                                n1vNRFSd.eLTtT(jSONArray.optJSONObject(i10).optString(str4));
                                                if (str3 != null) {
                                                }
                                                i11 = 1;
                                                mY3jR15.rjljd6i(true);
                                                textInputLayout2.setVisibility(0);
                                            } else {
                                                i11 = 1;
                                            }
                                            i10 += i11;
                                            strBsO5Vo2 = str3;
                                            length = i14;
                                            strBsO5Vo = str5;
                                        }
                                    }
                                    textInputLayout.setHint(n1vNRFSd.getNamePlaceHolder());
                                    textInputLayout2.setHint(n1vNRFSd.getEmailPlaceHolder());
                                    mY3jR2 = QChIE25g.eszJ2B0a;
                                    if (mY3jR2.osx7Pl0E()) {
                                        textView2.setVisibility(8);
                                    } else {
                                        textView2.setVisibility(8);
                                    }
                                    if (mY3jR2.osx7Pl0E()) {
                                        ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                        ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                                    } else {
                                        ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                        ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                                    }
                                    if (!mY3jR2.osx7Pl0E()) {
                                        if (!mY3jR2.osx7Pl0E()) {
                                            if (mY3jR2.osx7Pl0E()) {
                                                net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                            }
                                        } else if (mY3jR2.osx7Pl0E()) {
                                            net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                        }
                                    } else if (!mY3jR2.osx7Pl0E()) {
                                        if (mY3jR2.osx7Pl0E()) {
                                            net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                        }
                                    } else if (mY3jR2.osx7Pl0E()) {
                                        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                    }
                                }
                            } else {
                                CPitRVD.MY3jR mY3jR16 = CPitRVD.eszJ2B0a;
                                FragmentActivity activity8 = n1vNRFSd.getActivity();
                                Intrinsics.checkNotNull(activity8, "null cannot be cast to non-null type android.content.Context");
                                Context applicationContext7 = activity8.getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext7, "getApplicationContext(...)");
                                strBsO5Vo = mY3jR16.aXYSYCVY(applicationContext7).bsO5Vo("display_name", null, true);
                                FragmentActivity activity9 = n1vNRFSd.getActivity();
                                Intrinsics.checkNotNull(activity9, "null cannot be cast to non-null type android.content.Context");
                                Context applicationContext8 = activity9.getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext8, "getApplicationContext(...)");
                                strBsO5Vo2 = mY3jR16.aXYSYCVY(applicationContext8).bsO5Vo("email", null, true);
                                if (jSONArray != null) {
                                    length = jSONArray.length();
                                    i10 = 0;
                                    while (i10 < length) {
                                        strOptString = jSONArray.optJSONObject(i10).optString("key");
                                        str3 = strBsO5Vo2;
                                        zEquals = StringsKt.equals(strOptString, "name", true);
                                        str4 = pJAFbdR.CpqtGXVxJCXPPgO;
                                        int i15 = length;
                                        if (zEquals) {
                                            QChIE25g.MY3jR mY3jR17 = QChIE25g.eszJ2B0a;
                                            str5 = strBsO5Vo;
                                            mY3jR17.qLLw0g(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                            n1vNRFSd.bbm3Ae8Q(jSONArray.optJSONObject(i10).optString("validationError"));
                                            n1vNRFSd.b2Rm3GCi(jSONArray.optJSONObject(i10).optString(str4));
                                            if (str5 != null) {
                                            }
                                            z10 = true;
                                            mY3jR17.q1ORKN(true);
                                            textInputLayout.setVisibility(0);
                                            if (StringsKt.equals(strOptString, "email", z10)) {
                                                QChIE25g.MY3jR mY3jR18 = QChIE25g.eszJ2B0a;
                                                mY3jR18.zPJpxWz(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                                n1vNRFSd.xUx1Ru(jSONArray.optJSONObject(i10).optString("validationError"));
                                                n1vNRFSd.eLTtT(jSONArray.optJSONObject(i10).optString(str4));
                                                if (str3 != null) {
                                                }
                                                i11 = 1;
                                                mY3jR18.rjljd6i(true);
                                                textInputLayout2.setVisibility(0);
                                            } else {
                                                i11 = 1;
                                            }
                                            i10 += i11;
                                            strBsO5Vo2 = str3;
                                            length = i15;
                                            strBsO5Vo = str5;
                                        } else {
                                            str5 = strBsO5Vo;
                                        }
                                        z10 = true;
                                        if (StringsKt.equals(strOptString, "email", z10)) {
                                            QChIE25g.MY3jR mY3jR19 = QChIE25g.eszJ2B0a;
                                            mY3jR19.zPJpxWz(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                            n1vNRFSd.xUx1Ru(jSONArray.optJSONObject(i10).optString("validationError"));
                                            n1vNRFSd.eLTtT(jSONArray.optJSONObject(i10).optString(str4));
                                            if (str3 != null) {
                                            }
                                            i11 = 1;
                                            mY3jR19.rjljd6i(true);
                                            textInputLayout2.setVisibility(0);
                                        } else {
                                            i11 = 1;
                                        }
                                        i10 += i11;
                                        strBsO5Vo2 = str3;
                                        length = i15;
                                        strBsO5Vo = str5;
                                    }
                                }
                                textInputLayout.setHint(n1vNRFSd.getNamePlaceHolder());
                                textInputLayout2.setHint(n1vNRFSd.getEmailPlaceHolder());
                                mY3jR2 = QChIE25g.eszJ2B0a;
                                if (mY3jR2.osx7Pl0E()) {
                                    textView2.setVisibility(8);
                                } else {
                                    textView2.setVisibility(8);
                                }
                                if (mY3jR2.osx7Pl0E()) {
                                    ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                    ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                                } else {
                                    ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                    ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                                }
                                if (!mY3jR2.osx7Pl0E()) {
                                    if (!mY3jR2.osx7Pl0E()) {
                                        if (mY3jR2.osx7Pl0E()) {
                                            net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                        }
                                    } else if (mY3jR2.osx7Pl0E()) {
                                        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                    }
                                } else if (!mY3jR2.osx7Pl0E()) {
                                    if (mY3jR2.osx7Pl0E()) {
                                        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                    }
                                } else if (mY3jR2.osx7Pl0E()) {
                                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                }
                            }
                        } else if (!mY3jR3.osx7Pl0E() && !Db8eU7XV.eszJ2B0a.zDWsfFRp()) {
                            editText.setText(mY3jR3.zDWsfFRp());
                            textInputLayout.setVisibility(0);
                            textInputLayout2.setVisibility(8);
                            textView2.setVisibility(8);
                            textView3.setVisibility(8);
                            ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                            ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                        } else if (mY3jR3.ivfTYNl()) {
                            db8eU7XV = Db8eU7XV.eszJ2B0a;
                            if (db8eU7XV.eLbhX59K()) {
                                editText2.setText(mY3jR3.eszJ2B0a());
                                textInputLayout2.setVisibility(0);
                                textInputLayout.setVisibility(8);
                                if (db8eU7XV.aXYSYCVY()) {
                                    textView2.setVisibility(4);
                                    textView3.setVisibility(0);
                                    textView3.setText(activity.getResources().getString(R.string.jr_h5_EmailLinkedToAnotherAccount));
                                } else {
                                    textView2.setVisibility(8);
                                    textView3.setVisibility(8);
                                }
                                ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                            } else {
                                CPitRVD.MY3jR mY3jR110 = CPitRVD.eszJ2B0a;
                                FragmentActivity activity10 = n1vNRFSd.getActivity();
                                Intrinsics.checkNotNull(activity10, "null cannot be cast to non-null type android.content.Context");
                                Context applicationContext9 = activity10.getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext9, "getApplicationContext(...)");
                                strBsO5Vo = mY3jR110.aXYSYCVY(applicationContext9).bsO5Vo("display_name", null, true);
                                FragmentActivity activity11 = n1vNRFSd.getActivity();
                                Intrinsics.checkNotNull(activity11, "null cannot be cast to non-null type android.content.Context");
                                Context applicationContext10 = activity11.getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext10, "getApplicationContext(...)");
                                strBsO5Vo2 = mY3jR110.aXYSYCVY(applicationContext10).bsO5Vo("email", null, true);
                                if (jSONArray != null) {
                                    length = jSONArray.length();
                                    i10 = 0;
                                    while (i10 < length) {
                                        strOptString = jSONArray.optJSONObject(i10).optString("key");
                                        str3 = strBsO5Vo2;
                                        zEquals = StringsKt.equals(strOptString, "name", true);
                                        str4 = pJAFbdR.CpqtGXVxJCXPPgO;
                                        int i16 = length;
                                        if (zEquals) {
                                            QChIE25g.MY3jR mY3jR111 = QChIE25g.eszJ2B0a;
                                            str5 = strBsO5Vo;
                                            mY3jR111.qLLw0g(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                            n1vNRFSd.bbm3Ae8Q(jSONArray.optJSONObject(i10).optString("validationError"));
                                            n1vNRFSd.b2Rm3GCi(jSONArray.optJSONObject(i10).optString(str4));
                                            if (str5 != null || str5.length() == 0) {
                                                z10 = true;
                                                mY3jR111.q1ORKN(true);
                                                textInputLayout.setVisibility(0);
                                            } else {
                                                textInputLayout.setVisibility(8);
                                            }
                                            if (StringsKt.equals(strOptString, "email", z10)) {
                                                QChIE25g.MY3jR mY3jR112 = QChIE25g.eszJ2B0a;
                                                mY3jR112.zPJpxWz(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                                n1vNRFSd.xUx1Ru(jSONArray.optJSONObject(i10).optString("validationError"));
                                                n1vNRFSd.eLTtT(jSONArray.optJSONObject(i10).optString(str4));
                                                if (str3 != null || str3.length() == 0) {
                                                    i11 = 1;
                                                    mY3jR112.rjljd6i(true);
                                                    textInputLayout2.setVisibility(0);
                                                } else {
                                                    textInputLayout2.setVisibility(8);
                                                    i11 = 1;
                                                }
                                            } else {
                                                i11 = 1;
                                            }
                                            i10 += i11;
                                            strBsO5Vo2 = str3;
                                            length = i16;
                                            strBsO5Vo = str5;
                                        } else {
                                            str5 = strBsO5Vo;
                                        }
                                        z10 = true;
                                        if (StringsKt.equals(strOptString, "email", z10)) {
                                            QChIE25g.MY3jR mY3jR113 = QChIE25g.eszJ2B0a;
                                            mY3jR113.zPJpxWz(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                            n1vNRFSd.xUx1Ru(jSONArray.optJSONObject(i10).optString("validationError"));
                                            n1vNRFSd.eLTtT(jSONArray.optJSONObject(i10).optString(str4));
                                            if (str3 != null) {
                                            }
                                            i11 = 1;
                                            mY3jR113.rjljd6i(true);
                                            textInputLayout2.setVisibility(0);
                                        } else {
                                            i11 = 1;
                                        }
                                        i10 += i11;
                                        strBsO5Vo2 = str3;
                                        length = i16;
                                        strBsO5Vo = str5;
                                    }
                                }
                                textInputLayout.setHint(n1vNRFSd.getNamePlaceHolder());
                                textInputLayout2.setHint(n1vNRFSd.getEmailPlaceHolder());
                                mY3jR2 = QChIE25g.eszJ2B0a;
                                if (mY3jR2.osx7Pl0E() || !(mY3jR2.osx7Pl0E() || mY3jR2.ivfTYNl())) {
                                    textView2.setVisibility(8);
                                } else {
                                    textView2.setVisibility(4);
                                }
                                if (mY3jR2.osx7Pl0E() || mY3jR2.ivfTYNl()) {
                                    ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                    ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                                } else {
                                    ((TextView) view.findViewById(R.id.tvHeader)).setText(str8);
                                    ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_Login));
                                }
                                if (!mY3jR2.osx7Pl0E() && mY3jR2.ivfTYNl()) {
                                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name and Email Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                } else if (!mY3jR2.osx7Pl0E() && mY3jR2.ivfTYNl()) {
                                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Email Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                } else if (mY3jR2.osx7Pl0E() && !mY3jR2.ivfTYNl()) {
                                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                }
                            }
                        } else {
                            CPitRVD.MY3jR mY3jR114 = CPitRVD.eszJ2B0a;
                            FragmentActivity activity12 = n1vNRFSd.getActivity();
                            Intrinsics.checkNotNull(activity12, "null cannot be cast to non-null type android.content.Context");
                            Context applicationContext11 = activity12.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext11, "getApplicationContext(...)");
                            strBsO5Vo = mY3jR114.aXYSYCVY(applicationContext11).bsO5Vo("display_name", null, true);
                            FragmentActivity activity13 = n1vNRFSd.getActivity();
                            Intrinsics.checkNotNull(activity13, "null cannot be cast to non-null type android.content.Context");
                            Context applicationContext12 = activity13.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext12, "getApplicationContext(...)");
                            strBsO5Vo2 = mY3jR114.aXYSYCVY(applicationContext12).bsO5Vo("email", null, true);
                            if (jSONArray != null) {
                                length = jSONArray.length();
                                i10 = 0;
                                while (i10 < length) {
                                    strOptString = jSONArray.optJSONObject(i10).optString("key");
                                    str3 = strBsO5Vo2;
                                    zEquals = StringsKt.equals(strOptString, "name", true);
                                    str4 = pJAFbdR.CpqtGXVxJCXPPgO;
                                    int i17 = length;
                                    if (zEquals) {
                                        QChIE25g.MY3jR mY3jR115 = QChIE25g.eszJ2B0a;
                                        str5 = strBsO5Vo;
                                        mY3jR115.qLLw0g(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                        n1vNRFSd.bbm3Ae8Q(jSONArray.optJSONObject(i10).optString("validationError"));
                                        n1vNRFSd.b2Rm3GCi(jSONArray.optJSONObject(i10).optString(str4));
                                        if (str5 != null) {
                                        }
                                        z10 = true;
                                        mY3jR115.q1ORKN(true);
                                        textInputLayout.setVisibility(0);
                                        if (StringsKt.equals(strOptString, "email", z10)) {
                                            QChIE25g.MY3jR mY3jR116 = QChIE25g.eszJ2B0a;
                                            mY3jR116.zPJpxWz(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                            n1vNRFSd.xUx1Ru(jSONArray.optJSONObject(i10).optString("validationError"));
                                            n1vNRFSd.eLTtT(jSONArray.optJSONObject(i10).optString(str4));
                                            if (str3 != null) {
                                            }
                                            i11 = 1;
                                            mY3jR116.rjljd6i(true);
                                            textInputLayout2.setVisibility(0);
                                        } else {
                                            i11 = 1;
                                        }
                                        i10 += i11;
                                        strBsO5Vo2 = str3;
                                        length = i17;
                                        strBsO5Vo = str5;
                                    } else {
                                        str5 = strBsO5Vo;
                                    }
                                    z10 = true;
                                    if (StringsKt.equals(strOptString, "email", z10)) {
                                        QChIE25g.MY3jR mY3jR117 = QChIE25g.eszJ2B0a;
                                        mY3jR117.zPJpxWz(jSONArray.optJSONObject(i10).optString("validationRegex"));
                                        n1vNRFSd.xUx1Ru(jSONArray.optJSONObject(i10).optString("validationError"));
                                        n1vNRFSd.eLTtT(jSONArray.optJSONObject(i10).optString(str4));
                                        if (str3 != null) {
                                        }
                                        i11 = 1;
                                        mY3jR117.rjljd6i(true);
                                        textInputLayout2.setVisibility(0);
                                    } else {
                                        i11 = 1;
                                    }
                                    i10 += i11;
                                    strBsO5Vo2 = str3;
                                    length = i17;
                                    strBsO5Vo = str5;
                                }
                            }
                            textInputLayout.setHint(n1vNRFSd.getNamePlaceHolder());
                            textInputLayout2.setHint(n1vNRFSd.getEmailPlaceHolder());
                            mY3jR2 = QChIE25g.eszJ2B0a;
                            if (mY3jR2.osx7Pl0E()) {
                                textView2.setVisibility(8);
                            } else {
                                textView2.setVisibility(8);
                            }
                            if (mY3jR2.osx7Pl0E()) {
                                ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                            } else {
                                ((TextView) view.findViewById(R.id.tvHeader)).setText(str7);
                                ((Button) view.findViewById(R.id.btnAllow)).setText(activity.getResources().getString(R.string.jr_h5_UpdateDetails));
                            }
                            if (!mY3jR2.osx7Pl0E()) {
                                if (!mY3jR2.osx7Pl0E()) {
                                    if (mY3jR2.osx7Pl0E()) {
                                        net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                    }
                                } else if (mY3jR2.osx7Pl0E()) {
                                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                }
                            } else if (!mY3jR2.osx7Pl0E()) {
                                if (mY3jR2.osx7Pl0E()) {
                                    net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                                }
                            } else if (mY3jR2.osx7Pl0E()) {
                                net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Popup shown", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                            }
                        }
                    }
                    ((Button) view.findViewById(R.id.btnAllow)).setOnClickListener(new View.OnClickListener() { // from class: Ei.W7Cnq5
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            N1vNRFSd.RFQ3AA8.ivfTYNl(n1vNRFSd, activity, textInputLayout, textInputLayout2, textView2, editText, context, textView3, editText2, view2);
                        }
                    });
                    ((Button) view.findViewById(R.id.btnSkip)).setOnClickListener(new View.OnClickListener() { // from class: Ei.GU39Hcg
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            N1vNRFSd.RFQ3AA8.osx7Pl0E(n1vNRFSd, view2);
                        }
                    });
                }
            }
        }

        @Override // net.one97.paytm.h5.provider.RFQ3AA8.MY3jR
        public void onAppDataFetched(final p712xd.MY3jR mY3jR, boolean z10) {
            FragmentActivity activity = N1vNRFSd.this.getActivity();
            if (activity != null) {
                final N1vNRFSd n1vNRFSd = N1vNRFSd.this;
                final View view = this.aXYSYCVY;
                final String str = this.eLbhX59K;
                final TextView textView = this.zDWsfFRp;
                final String str2 = this.ivfTYNl;
                final TextInputLayout textInputLayout = this.osx7Pl0E;
                final TextInputLayout textInputLayout2 = this.dUI84;
                final TextView textView2 = this.oZ7qYn;
                final TextView textView3 = this.rjljd6i;
                final EditText editText = this.zPJpxWz;
                final EditText editText2 = this.qLLw0g;
                final JSONArray jSONArray = this.q1ORKN;
                final Context context = this.uTIfLNK0;
                activity.runOnUiThread(new Runnable() { // from class: Ei.XbU7b
                    @Override // java.lang.Runnable
                    public final void run() {
                        N1vNRFSd.RFQ3AA8.zDWsfFRp(mY3jR, n1vNRFSd, view, str, textView, str2, textInputLayout, textInputLayout2, textView2, textView3, editText, editText2, jSONArray, context);
                    }
                });
            }
        }

        @Override // net.one97.paytm.h5.provider.RFQ3AA8.MY3jR
        public void onError(net.one97.paytm.h5.provider.RFQ3AA8.AAnYcst miniAppDataError) {
            Intrinsics.checkNotNullParameter(miniAppDataError, "miniAppDataError");
        }

        public static final void osx7Pl0E(N1vNRFSd n1vNRFSd, View view) {
            n1vNRFSd.dismiss();
            LksRT6.MY3jR mY3jREszJ2B0a = LksRT6.eszJ2B0a.eszJ2B0a();
            if (mY3jREszJ2B0a != null) {
                mY3jREszJ2B0a.aXYSYCVY(false);
            }
            QChIE25g.MY3jR mY3jR = QChIE25g.eszJ2B0a;
            if (mY3jR.osx7Pl0E() && mY3jR.ivfTYNl()) {
                net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Skip Tapped", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), SMGb.YVy, n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
                return;
            }
            if (mY3jR.ivfTYNl()) {
                net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Skip Tapped", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Email Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
            } else {
                net.one97.paytm.phoenix.util.Gyx10a.eszJ2B0a.eszJ2B0a("Skip Tapped", n1vNRFSd.dtqdTx().getPhoenixContainerData().wtGiK9b(), n1vNRFSd.dtqdTx().getPhoenixContainerData().eTQUrp(), n1vNRFSd.dtqdTx().getPhoenixContainerData().jdF33N(), "Name Required", n1vNRFSd.dtqdTx().getPhoenixContainerData().fk0tr());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements TextWatcher {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ TextView njNibPNp;
        public final /* synthetic */ EditText vo5p9AUA;

        public LNd998w(TextView textView, EditText editText, Context context) {
            this.njNibPNp = textView;
            this.vo5p9AUA = editText;
            this.gmzPK = context;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            this.njNibPNp.setVisibility(8);
            this.vo5p9AUA.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(this.gmzPK, R.color.paytm_blue));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: Ei.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0036N1vNRFSd implements TextWatcher {
        public final /* synthetic */ Context gmzPK;
        public final /* synthetic */ TextView njNibPNp;
        public final /* synthetic */ EditText vo5p9AUA;

        public C0036N1vNRFSd(TextView textView, EditText editText, Context context) {
            this.njNibPNp = textView;
            this.vo5p9AUA = editText;
            this.gmzPK = context;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics.checkNotNullParameter(s10, "s");
            this.njNibPNp.setVisibility(8);
            this.vo5p9AUA.setBackgroundTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(this.gmzPK, R.color.paytm_blue));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
