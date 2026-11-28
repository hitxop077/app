package com.paytmbank.walletnew.googleflow.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import androidx.navigation.internal.BX.meAnPBps;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.Gson;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.walletnew.A0;
import com.paytmbank.walletnew.CuakH3s9;
import com.paytmbank.walletnew.I4xWns;
import com.paytmbank.walletnew.IFn8JoK;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.IoNC2g6m;
import com.paytmbank.walletnew.PI2oT3rO;
import com.paytmbank.walletnew.Q1tGL;
import com.paytmbank.walletnew.QLQNwrw;
import com.paytmbank.walletnew.TtSjNo;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.V5yw5Kcl;
import com.paytmbank.walletnew.X7A0Z9c;
import com.paytmbank.walletnew.googleflow.view.GoogleTopUpRedirectionActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.utilitycommon.UtilsConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity;
import com.paytmbank.walletnew.walletwrapper.WalletBaseActivity;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.SFMiYa;
import p497q7.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001tB\u0007¢\u0006\u0004\b\u0003\u0010\u0004JK\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0019\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u0004J?\u0010'\u001a\u00020\f2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\f2\b\u0010*\u001a\u0004\u0018\u00010)H\u0014¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\f¢\u0006\u0004\b-\u0010\u0004J\r\u0010.\u001a\u00020\f¢\u0006\u0004\b.\u0010\u0004J7\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/2\b\b\u0002\u0010\u0016\u001a\u00020\u00052\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b1\u00102J\u001d\u00107\u001a\u00020\f2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\f2\u0006\u00109\u001a\u00020\u0005¢\u0006\u0004\b:\u0010\u0018J)\u0010?\u001a\u00020\f2\u0006\u0010;\u001a\u0002032\u0006\u0010<\u001a\u0002032\b\u0010>\u001a\u0004\u0018\u00010=H\u0014¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\fH\u0014¢\u0006\u0004\bA\u0010\u0004R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010J\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010GR\u0016\u0010;\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\"\u0010T\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010\u0013\"\u0004\bR\u0010SR$\u0010Y\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010G\u001a\u0004\bV\u0010W\"\u0004\bX\u0010\u0018R$\u0010a\u001a\u0004\u0018\u00010Z8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001c\u0010d\u001a\n b*\u0004\u0018\u00010\u00050\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010GR$\u0010k\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR$\u0010s\u001a\u0004\u0018\u00010l8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010r¨\u0006u"}, d2 = {"Lcom/paytmbank/walletnew/googleflow/view/GoogleTopUpRedirectionActivity;", "Lcom/paytmbank/walletnew/walletwrapper/WalletBaseActivity;", "Lcom/paytmbank/walletnew/walletlibalias/WalletPaytmBankActivity;", "<init>", "()V", "", GAUtil.EVENT, "action", "Ljava/util/ArrayList;", "labels", "", "custom", "", "ytgMq", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/Map;)V", "showProgressDialog", "hideProgressDialog", "", "z4RQA", "()Z", "gWHlGdCk", "c", "errorMsg", "tEbMphw", "(Ljava/lang/String;)V", "rNBr2J6", "jjhZYMmG", "tsE7SX", "Lcom/paytmbank/walletnew/Q1tGL;", "state", "c7YX1WU9", "(Lcom/paytmbank/walletnew/Q1tGL;)V", "xnFvJEz", "xDFeab8G", "vzUOf", "b", "isSuccess", "isUserValidation", "errorCode", "sRtu3PUY", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "h", SFMiYa.DEBIT_BANK, "Lcom/paytmbank/walletnew/googleflow/view/GoogleTopUpRedirectionActivity$MY3jR;", SFMiYa.KEY_RESPONSE_TYPE, "ldrPnFf5", "(Lcom/paytmbank/walletnew/googleflow/view/GoogleTopUpRedirectionActivity$MY3jR;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "", "resultType", "Lorg/json/JSONObject;", "jsonData", "nimiGA", "(ILorg/json/JSONObject;)V", "mOrderId", "d", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "Lcom/paytmbank/walletnew/A0;", "njNibPNp", "Lcom/paytmbank/walletnew/A0;", "viewModel", "vo5p9AUA", "Ljava/lang/String;", "gspassociationId", "gmzPK", "topUpRequest", "zYD7SXW6", "requestId", "xINpNt2d", "I", "fdmP9GD", "Z", "getDoCheckOrderStatusByPolling", "setDoCheckOrderStatusByPolling", "(Z)V", "doCheckOrderStatusByPolling", "vskcqLTQ", "getAmountAdded", "()Ljava/lang/String;", "setAmountAdded", "amountAdded", "", "pz7TsV", "Ljava/lang/Long;", "getPgpPublicKeyID", "()Ljava/lang/Long;", "setPgpPublicKeyID", "(Ljava/lang/Long;)V", "pgpPublicKeyID", "kotlin.jvm.PlatformType", "dNE3s", RkpDetection.RKP_TAG, "i2VlO", "Ljava/lang/Boolean;", "jac3rpKK", "()Ljava/lang/Boolean;", "setCartObserverCalled", "(Ljava/lang/Boolean;)V", "cartObserverCalled", "Lcom/airbnb/lottie/LottieAnimationView;", "zigsCJW", "Lcom/airbnb/lottie/LottieAnimationView;", "getLotieAnimationView", "()Lcom/airbnb/lottie/LottieAnimationView;", "setLotieAnimationView", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "lotieAnimationView", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleTopUpRedirectionActivity extends WalletBaseActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String topUpRequest;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public A0 viewModel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Long pgpPublicKeyID;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String gspassociationId;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String requestId;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public LottieAnimationView lotieAnimationView;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int requestCode = 10;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean doCheckOrderStatusByPolling = true;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String amountAdded = "";

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final String TAG = GoogleTopUpRedirectionActivity.class.getSimpleName();

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public Boolean cartObserverCalled = Boolean.FALSE;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Q1tGL.values().length];
            try {
                iArr[Q1tGL.SUCCESS_INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Q1tGL.SUCCESS_DETAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Q1tGL.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Q1tGL.FULLFILMENT_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Q1tGL.FAILURE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Q1tGL.LOADING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Q1tGL.INITIAL.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[MY3jR.values().length];
            try {
                iArr2[MY3jR.ABONDONED.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[MY3jR.SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[MY3jR.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[MY3jR.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public Lx1jI(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RNKsLmd) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return this.njNibPNp;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.RNKsLmd
        public final /* synthetic */ void onChanged(Object obj) {
            this.njNibPNp.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        SUCCESS,
        ERROR,
        ABONDONED,
        PENDING;


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ EnumEntries f3435f = EnumEntriesKt.enumEntries(a());
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements RNKsLmd {
        public N1vNRFSd() {
        }

        @Override // androidx.lifecycle.RNKsLmd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Q1tGL state) throws JSONException {
            Intrinsics.checkNotNullParameter(state, "state");
            String unused = GoogleTopUpRedirectionActivity.this.TAG;
            state.name();
            if (Intrinsics.areEqual(GoogleTopUpRedirectionActivity.this.getCartObserverCalled(), Boolean.FALSE)) {
                String unused2 = GoogleTopUpRedirectionActivity.this.TAG;
                state.name();
                GoogleTopUpRedirectionActivity.this.c7YX1WU9(state);
                GoogleTopUpRedirectionActivity.this.xnFvJEz(state);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
    }

    public static /* synthetic */ void fdmP9GD(GoogleTopUpRedirectionActivity googleTopUpRedirectionActivity, String str, String str2, ArrayList arrayList, Map map, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        if ((i10 & 4) != 0) {
            arrayList = new ArrayList();
        }
        if ((i10 & 8) != 0) {
            map = null;
        }
        googleTopUpRedirectionActivity.ytgMq(str, str2, arrayList, map);
    }

    private final void hideProgressDialog() {
        try {
            LottieAnimationView lottieAnimationView = this.lotieAnimationView;
            if (lottieAnimationView != null) {
                net.one97.paytm.common.widgets.MY3jR.aXYSYCVY(lottieAnimationView);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public static final void i2VlO(GoogleTopUpRedirectionActivity googleTopUpRedirectionActivity, Pair pair) throws JSONException {
        PBNetworkCustomError pBNetworkCustomError;
        PBNetworkCustomError pBNetworkCustomError2;
        String strZDWsfFRp = null;
        if (TextUtils.isEmpty((pair == null || (pBNetworkCustomError2 = (PBNetworkCustomError) pair.getSecond()) == null) ? null : pBNetworkCustomError2.getMessage())) {
            strZDWsfFRp = CuakH3s9.eszJ2B0a.zDWsfFRp();
        } else {
            if (pair != null && (pBNetworkCustomError = (PBNetworkCustomError) pair.getSecond()) != null) {
                strZDWsfFRp = pBNetworkCustomError.getMessage();
            }
            Intrinsics.checkNotNull(strZDWsfFRp);
        }
        String str = strZDWsfFRp;
        googleTopUpRedirectionActivity.tEbMphw(CuakH3s9.eszJ2B0a.zDWsfFRp());
        vo5p9AUA(googleTopUpRedirectionActivity, MY3jR.ERROR, str, null, null, 12, null);
    }

    public static final void nhkrxQ(GoogleTopUpRedirectionActivity googleTopUpRedirectionActivity, Pair pair) throws JSONException {
        PBNetworkCustomError pBNetworkCustomError;
        PBNetworkCustomError pBNetworkCustomError2;
        String strRtsRj = null;
        if (TextUtils.isEmpty((pair == null || (pBNetworkCustomError2 = (PBNetworkCustomError) pair.getSecond()) == null) ? null : pBNetworkCustomError2.getMessage())) {
            strRtsRj = CuakH3s9.eszJ2B0a.rtsRj();
        } else {
            if (pair != null && (pBNetworkCustomError = (PBNetworkCustomError) pair.getSecond()) != null) {
                strRtsRj = pBNetworkCustomError.getMessage();
            }
            Intrinsics.checkNotNull(strRtsRj);
        }
        String str = strRtsRj;
        googleTopUpRedirectionActivity.tEbMphw(str);
        xINpNt2d(googleTopUpRedirectionActivity, Boolean.FALSE, Boolean.TRUE, str, null, 8, null);
    }

    public static final void njNibPNp(GoogleTopUpRedirectionActivity googleTopUpRedirectionActivity, PBNetworkDataModel pBNetworkDataModel) throws JSONException {
        String name;
        try {
            HashMap map = new HashMap();
            map.put(HawkEyeUtils.FILE_NAME, googleTopUpRedirectionActivity.TAG);
            new XbU7b();
            Method enclosingMethod = XbU7b.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            map.put(HawkEyeUtils.FUNCTION_NAME, name);
            map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
            map.put("origin", "LOG_DATA");
            map.put("flowType", "THIRD_PARTY_APP");
            map.put(HawkEyeUtils.FLOW_DATA, new Gson().toJson(pBNetworkDataModel));
            map.put(HawkEyeUtils.FLOW_DATA_TYPE, CuakH3s9.eszJ2B0a.oyaOvpOs());
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.FLOW_NAME_HANDLE_GOOGLE_PLAY_REQUEST, (HashMap<String, String>) map, "", "");
        } catch (Exception e10) {
            String str = googleTopUpRedirectionActivity.TAG;
            e10.getMessage();
        }
        if (!(pBNetworkDataModel instanceof PI2oT3rO)) {
            String strB = QLQNwrw.INVALID_DATA_FETCHED.b();
            googleTopUpRedirectionActivity.tEbMphw(strB);
            xINpNt2d(googleTopUpRedirectionActivity, Boolean.FALSE, Boolean.TRUE, strB, null, 8, null);
            return;
        }
        PI2oT3rO pI2oT3rO = (PI2oT3rO) pBNetworkDataModel;
        if (!StringsKt.equals(pI2oT3rO.getStatus(), "success", true) || TextUtils.isEmpty(pI2oT3rO.getUserId())) {
            String message = !TextUtils.isEmpty(pI2oT3rO.getMessage()) ? pI2oT3rO.getMessage() : null;
            if (message == null) {
                message = CuakH3s9.eszJ2B0a.n84TFkA9();
            }
            String str2 = message;
            googleTopUpRedirectionActivity.tEbMphw(str2);
            xINpNt2d(googleTopUpRedirectionActivity, Boolean.FALSE, Boolean.TRUE, str2, null, 8, null);
            return;
        }
        if (StringsKt.equals(pI2oT3rO.getUserId(), p497q7.Lx1jI.mdZSo(googleTopUpRedirectionActivity), true)) {
            Boolean bool = Boolean.TRUE;
            xINpNt2d(googleTopUpRedirectionActivity, bool, bool, null, null, 12, null);
        } else {
            QLQNwrw qLQNwrw = QLQNwrw.USER_ID_MISMATCH;
            googleTopUpRedirectionActivity.tEbMphw(qLQNwrw.b());
            xINpNt2d(googleTopUpRedirectionActivity, Boolean.FALSE, Boolean.TRUE, qLQNwrw.b(), null, 8, null);
        }
    }

    private final void showProgressDialog() {
        try {
            LottieAnimationView lottieAnimationView = this.lotieAnimationView;
            if (lottieAnimationView != null) {
                net.one97.paytm.common.widgets.MY3jR.eszJ2B0a(lottieAnimationView);
            }
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public static final Unit unpHX(GoogleTopUpRedirectionActivity googleTopUpRedirectionActivity, Q1tGL q1tGL) throws JSONException {
        if (Intrinsics.areEqual(googleTopUpRedirectionActivity.cartObserverCalled, Boolean.FALSE)) {
            googleTopUpRedirectionActivity.cartObserverCalled = Boolean.TRUE;
            if (q1tGL != null) {
                q1tGL.name();
            }
            Intrinsics.checkNotNull(q1tGL);
            googleTopUpRedirectionActivity.c7YX1WU9(q1tGL);
            googleTopUpRedirectionActivity.xnFvJEz(q1tGL);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void vo5p9AUA(GoogleTopUpRedirectionActivity googleTopUpRedirectionActivity, MY3jR mY3jR, String str, String str2, Boolean bool, int i10, Object obj) throws JSONException {
        if ((i10 & 2) != 0) {
            str = "";
        }
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        if ((i10 & 8) != 0) {
            bool = Boolean.FALSE;
        }
        googleTopUpRedirectionActivity.ldrPnFf5(mY3jR, str, str2, bool);
    }

    public static /* synthetic */ void xINpNt2d(GoogleTopUpRedirectionActivity googleTopUpRedirectionActivity, Boolean bool, Boolean bool2, String str, String str2, int i10, Object obj) throws JSONException {
        if ((i10 & 1) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i10 & 2) != 0) {
            bool2 = Boolean.FALSE;
        }
        if ((i10 & 4) != 0) {
            str = "";
        }
        if ((i10 & 8) != 0) {
            str2 = "";
        }
        googleTopUpRedirectionActivity.sRtu3PUY(bool, bool2, str, str2);
    }

    private final void ytgMq(String event, String action, ArrayList labels, Map custom) {
        V5yw5Kcl.mTWLV(this, event, action, labels, com.paytmbank.walletnew.utilitycommon.XbU7b.oZ7qYn(), AddMoneyConstants.TOP_UP_CLIENT_NAME, GAConstants.THIRD_PARTY_APP_REDIRECTION_SCREEN_NAME, custom);
    }

    public final void b() throws JSONException {
        if (!p497q7.Lx1jI.eGN7m5(this)) {
            String strB = QLQNwrw.INTERNET_NOT_AVAILABLE.b();
            tEbMphw(strB);
            xINpNt2d(this, Boolean.FALSE, Boolean.TRUE, strB, null, 8, null);
        } else {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            A0 a10 = this.viewModel;
            if (a10 != null) {
                a10.zY0gbzI(AddMoneyConstants.TOP_UP_CLIENT_NAME, string, this);
            }
        }
    }

    public final void c() throws JSONException {
        String name;
        String name2;
        if (getIntent() != null && getIntent().hasExtra(AddMoneyConstants.GSP_ASSOCIATION_ID)) {
            Intent intent = getIntent();
            this.gspassociationId = intent != null ? intent.getStringExtra(AddMoneyConstants.GSP_ASSOCIATION_ID) : null;
        }
        if (getIntent() == null || !getIntent().hasExtra(AddMoneyConstants.GSP_TOP_UP_REQUEST)) {
            tEbMphw(CuakH3s9.eszJ2B0a.oZ7qYn());
        } else {
            Intent intent2 = getIntent();
            String stringExtra = intent2 != null ? intent2.getStringExtra(AddMoneyConstants.GSP_TOP_UP_REQUEST) : null;
            try {
                HashMap map = new HashMap();
                map.put(HawkEyeUtils.FILE_NAME, this.TAG);
                new RFQ3AA8();
                Method enclosingMethod = RFQ3AA8.class.getEnclosingMethod();
                if (enclosingMethod == null || (name2 = enclosingMethod.getName()) == null) {
                    name2 = "";
                }
                map.put(HawkEyeUtils.FUNCTION_NAME, name2);
                map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
                map.put("origin", "LOG_DATA");
                map.put("flowType", "THIRD_PARTY_APP");
                map.put(HawkEyeUtils.FLOW_DATA, String.valueOf(stringExtra));
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.FLOW_NAME_HANDLE_GOOGLE_PLAY_REQUEST, (HashMap<String, String>) map, "", "");
            } catch (Exception e10) {
                e10.getMessage();
            }
            if (TextUtils.isEmpty(stringExtra)) {
                String strB = QLQNwrw.PAYLOAD_MISSING.b();
                tEbMphw(strB);
                sRtu3PUY(Boolean.FALSE, Boolean.TRUE, strB, "MISSING_REQUIRED_FIELD");
                return;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                this.pgpPublicKeyID = X7A0Z9c.eszJ2B0a(byteArrayOutputStream, stringExtra, TtSjNo.GOOGLE, IFn8JoK.BASE64);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                Charset charsetForName = Charset.forName("UTF-8");
                Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                this.topUpRequest = new String(byteArray, charsetForName);
                try {
                    HashMap map2 = new HashMap();
                    map2.put(HawkEyeUtils.FILE_NAME, this.TAG);
                    new LNd998w();
                    Method enclosingMethod2 = LNd998w.class.getEnclosingMethod();
                    if (enclosingMethod2 == null || (name = enclosingMethod2.getName()) == null) {
                        name = "";
                    }
                    map2.put(HawkEyeUtils.FUNCTION_NAME, name);
                    map2.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
                    map2.put("origin", "LOG_DATA");
                    map2.put("flowType", "THIRD_PARTY_APP");
                    map2.put(HawkEyeUtils.FLOW_DATA, String.valueOf(this.topUpRequest));
                    HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.FLOW_NAME_HANDLE_GOOGLE_PLAY_REQUEST, (HashMap<String, String>) map2, "", "");
                } catch (Exception e11) {
                    e11.getMessage();
                }
            } catch (Exception unused) {
                String strB2 = QLQNwrw.INVALID_PAYLOAD_ENCRYPTION.b();
                tEbMphw(strB2 + "decryption failed");
                sRtu3PUY(Boolean.FALSE, Boolean.TRUE, strB2, "INVALID_PAYLOAD_ENCRYPTION");
                return;
            }
        }
        if (!TextUtils.isEmpty(this.topUpRequest)) {
            JSONObject jSONObject = new JSONObject(this.topUpRequest);
            CuakH3s9.MY3jR mY3jR = CuakH3s9.eszJ2B0a;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(mY3jR.mTWLV());
            this.requestId = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(mY3jR.rJCQt16()) : null;
            if (TextUtils.isEmpty(this.gspassociationId)) {
                this.gspassociationId = jSONObject.optString(mY3jR.eLbhX59K());
            }
        }
        if (TextUtils.isEmpty(this.requestId) || TextUtils.isEmpty(this.gspassociationId)) {
            String strB3 = QLQNwrw.PRECONDITION_FAILED.b();
            tEbMphw(strB3);
            sRtu3PUY(Boolean.FALSE, Boolean.TRUE, strB3, "INVALID_DECRYPTED_REQUEST");
            return;
        }
        A0 a10 = this.viewModel;
        if (a10 != null) {
            String str = this.gspassociationId;
            Intrinsics.checkNotNull(str);
            a10.rOicYIrx(str);
        }
        A0 a11 = this.viewModel;
        if (a11 != null) {
            String str2 = this.requestId;
            Intrinsics.checkNotNull(str2);
            a11.hOufK(str2);
        }
        b();
    }

    public final void c7YX1WU9(Q1tGL state) {
        String name;
        try {
            HashMap map = new HashMap();
            map.put(HawkEyeUtils.FILE_NAME, this.TAG);
            new Bv3FS();
            Method enclosingMethod = Bv3FS.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            map.put(HawkEyeUtils.FUNCTION_NAME, name);
            map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
            map.put("origin", "LOG_DATA");
            map.put("flowType", "THIRD_PARTY_APP");
            map.put(HawkEyeUtils.FLOW_DATA, new Gson().toJson(state));
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.FLOW_NAME_HANDLE_GOOGLE_PLAY_REQUEST, (HashMap<String, String>) map, "", "");
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void d(String mOrderId) {
        Intrinsics.checkNotNullParameter(mOrderId, "mOrderId");
        A0 a10 = this.viewModel;
        if (a10 != null) {
            a10.xaBTL6e(true);
        }
        A0 a11 = this.viewModel;
        if (a11 != null) {
            a11.mO2eijT(Boolean.TRUE);
        }
        A0 a12 = this.viewModel;
        if (a12 != null) {
            a12.fxjjp3L(mOrderId, this.doCheckOrderStatusByPolling);
        }
    }

    public final void gWHlGdCk() {
        D();
    }

    public final void h() {
        UtilsConstants utilsConstants = UtilsConstants.INSTANCE;
        AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
        IAddMoneyListener addMoneyListener = companion.getAddMoneyListener();
        String DEFAULT_PGP_KEY_ARRAY_VALUE = I4xWns.aXYSYCVY;
        Intrinsics.checkNotNullExpressionValue(DEFAULT_PGP_KEY_ARRAY_VALUE, "DEFAULT_PGP_KEY_ARRAY_VALUE");
        utilsConstants.setAM_PGP_KEY(addMoneyListener.getStringfromGTM(AddMoneyGTMConstants.AM_PGP_KEY_LIST_NAME, DEFAULT_PGP_KEY_ARRAY_VALUE));
        IAddMoneyListener addMoneyListener2 = companion.getAddMoneyListener();
        String DEFAULT_PGP_PASS_ARRAY_VALUE = I4xWns.eszJ2B0a;
        Intrinsics.checkNotNullExpressionValue(DEFAULT_PGP_PASS_ARRAY_VALUE, "DEFAULT_PGP_PASS_ARRAY_VALUE");
        utilsConstants.setAM_PGP_PASSPHRASE(addMoneyListener2.getStringfromGTM(AddMoneyGTMConstants.AM_PGP_PASSPHRASE_LIST_NAME, DEFAULT_PGP_PASS_ARRAY_VALUE));
        IAddMoneyListener addMoneyListener3 = companion.getAddMoneyListener();
        String DEFAULT_PGP_KEY = I4xWns.eLbhX59K;
        Intrinsics.checkNotNullExpressionValue(DEFAULT_PGP_KEY, "DEFAULT_PGP_KEY");
        utilsConstants.setAM_DEFAULT_PGP_KEY(addMoneyListener3.getStringfromGTM(AddMoneyGTMConstants.AM_PGP_DEFAULT_PGP_KEY, DEFAULT_PGP_KEY));
    }

    /* JADX INFO: renamed from: jac3rpKK, reason: from getter */
    public final Boolean getCartObserverCalled() {
        return this.cartObserverCalled;
    }

    public final void jjhZYMmG() {
        ZKBAd zKBAdEGN7m5;
        A0 a10 = this.viewModel;
        if (a10 == null || (zKBAdEGN7m5 = a10.eGN7m5()) == null) {
            return;
        }
        zKBAdEGN7m5.observe(this, new RNKsLmd() { // from class: V8.LNd998w
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) throws JSONException {
                GoogleTopUpRedirectionActivity.njNibPNp(this.njNibPNp, (PBNetworkDataModel) obj);
            }
        });
    }

    public final void nimiGA(int resultType, JSONObject jsonData) {
        char c10;
        String name;
        String name2;
        Intrinsics.checkNotNullParameter(jsonData, "jsonData");
        Intent intent = new Intent();
        String string = jsonData.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        try {
            HashMap map = new HashMap();
            c10 = 0;
            try {
                map.put(HawkEyeUtils.FILE_NAME, this.TAG);
                new HicDZW();
                Method enclosingMethod = HicDZW.class.getEnclosingMethod();
                if (enclosingMethod == null || (name2 = enclosingMethod.getName()) == null) {
                    name2 = "";
                }
                map.put(HawkEyeUtils.FUNCTION_NAME, name2);
                map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
                map.put("origin", "LOG_DATA");
                map.put("flowType", "THIRD_PARTY_APP");
                map.put(HawkEyeUtils.FLOW_DATA, string + resultType);
                HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.FLOW_NAME_HANDLE_GOOGLE_PLAY_REQUEST, (HashMap<String, String>) map, "", "");
            } catch (Exception e10) {
                e = e10;
                e.getMessage();
            }
        } catch (Exception e11) {
            e = e11;
            c10 = 0;
        }
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        cJRWalletUtility.getPrefWalletBalance(this);
        cJRWalletUtility.getPrefGVAndWalletCombinedBalance(this);
        try {
            string = X7A0Z9c.aXYSYCVY(string, TtSjNo.GOOGLE, this.pgpPublicKeyID, IFn8JoK.BASE64);
        } catch (Exception unused) {
        }
        A0 a10 = this.viewModel;
        String strO8XBpFs = a10 != null ? a10.o8XBpFs() : null;
        try {
            HashMap map2 = new HashMap();
            map2.put(HawkEyeUtils.FILE_NAME, this.TAG);
            new JQAVH();
            Method enclosingMethod2 = JQAVH.class.getEnclosingMethod();
            if (enclosingMethod2 == null || (name = enclosingMethod2.getName()) == null) {
                name = "";
            }
            map2.put(HawkEyeUtils.FUNCTION_NAME, name);
            map2.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[c10].getLineNumber()));
            map2.put("origin", "LOG_DATA");
            map2.put("flowType", "THIRD_PARTY_APP");
            map2.put(HawkEyeUtils.FLOW_DATA, "encryptedData::" + string + "redirectRequestId::" + strO8XBpFs);
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.FLOW_NAME_HANDLE_GOOGLE_PLAY_REQUEST, (HashMap<String, String>) map2, "", "");
        } catch (Exception e12) {
            e12.getMessage();
        }
        CuakH3s9.MY3jR mY3jR = CuakH3s9.eszJ2B0a;
        intent.putExtra(mY3jR.uTIfLNK0(), string);
        intent.putExtra(mY3jR.yxejkub(), strO8XBpFs);
        setResult(resultType, intent);
        finish();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws JSONException {
        Boolean boolValueOf;
        String str;
        Boolean boolValueOf2;
        String str2;
        String name;
        super.onActivityResult(requestCode, resultCode, data);
        String stringExtra = (data == null || !data.hasExtra("orderId")) ? "" : data.getStringExtra("orderId");
        try {
            HashMap map = new HashMap();
            map.put(HawkEyeUtils.FILE_NAME, this.TAG);
            new GU39Hcg();
            Method enclosingMethod = GU39Hcg.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            map.put(HawkEyeUtils.FUNCTION_NAME, name);
            map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
            map.put("origin", "LOG_DATA");
            map.put("flowType", "THIRD_PARTY_APP");
            String str3 = "googleactivity__requestCode::" + requestCode + "resultCode::" + resultCode + "orderId=" + stringExtra + "associationid=" + this.gspassociationId;
            if (str3 == null) {
                str3 = "";
            }
            map.put(HawkEyeUtils.FLOW_DATA, str3);
            map.put(HawkEyeUtils.FLOW_DATA_TYPE, "callback on google activity from add money activity");
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.FLOW_NAME_HANDLE_GOOGLE_PLAY_REQUEST, (HashMap<String, String>) map, "", "");
        } catch (Exception e10) {
            e10.getMessage();
        }
        if (resultCode == -1) {
            Boolean boolValueOf3 = data != null ? Boolean.valueOf(data.hasExtra("orderId")) : null;
            Intrinsics.checkNotNull(boolValueOf3);
            if (boolValueOf3.booleanValue()) {
                String stringExtra2 = data.getStringExtra("orderId");
                if (TextUtils.isEmpty(stringExtra2)) {
                    vo5p9AUA(this, MY3jR.ERROR, QLQNwrw.ORDER_ID_NULL.b(), null, null, 12, null);
                    return;
                }
                if (data.hasExtra("amount")) {
                    this.amountAdded = data.getStringExtra("amount");
                }
                Intrinsics.checkNotNull(stringExtra2);
                d(stringExtra2);
                return;
            }
            return;
        }
        if (resultCode == 0) {
            String strB = QLQNwrw.USER_ABORTED_ERROR.b();
            if (data != null) {
                try {
                    boolValueOf = Boolean.valueOf(data.hasExtra(AddMoneyConstants.THIRD_PARTY_ERROR));
                } catch (Exception e11) {
                    e11.getMessage();
                    tEbMphw(e11.getMessage() + "error in google onactivity result cancelled");
                }
            } else {
                boolValueOf = null;
            }
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                String stringExtra3 = data != null ? data.getStringExtra(AddMoneyConstants.THIRD_PARTY_ERROR) : null;
                Intrinsics.checkNotNull(stringExtra3);
                str = stringExtra3;
            } else {
                str = strB;
            }
            vo5p9AUA(this, MY3jR.ABONDONED, str, null, null, 12, null);
            return;
        }
        if (resultCode != 1) {
            return;
        }
        String strB2 = QLQNwrw.TOP_UP_ERROR.b();
        if (data != null) {
            try {
                boolValueOf2 = Boolean.valueOf(data.hasExtra(AddMoneyConstants.THIRD_PARTY_ERROR));
            } catch (Exception e12) {
                e12.getMessage();
                tEbMphw(e12.getMessage() + "error in google onactivity result first user");
            }
        } else {
            boolValueOf2 = null;
        }
        Intrinsics.checkNotNull(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            String stringExtra4 = data != null ? data.getStringExtra(AddMoneyConstants.THIRD_PARTY_ERROR) : null;
            Intrinsics.checkNotNull(stringExtra4);
            str2 = stringExtra4;
        } else {
            str2 = strB2;
        }
        vo5p9AUA(this, MY3jR.ERROR, str2, null, null, 12, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws JSONException {
        super.onCreate(savedInstanceState);
        boolean booleanValueFromGTM = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getBooleanValueFromGTM(AddMoneyGTMConstants.AM_IS_GOOGLE_PLAY_SDK_ENABLED, true);
        h();
        if (!booleanValueFromGTM) {
            String strB = QLQNwrw.APP_NOT_AUTHORISED.b();
            tEbMphw(strB);
            xINpNt2d(this, Boolean.FALSE, Boolean.TRUE, strB, null, 8, null);
            return;
        }
        kos7u.MY3jR.eLbhX59K(this);
        setContentView(UpCEL.activity_addmoney_redirection_flow);
        View viewFindViewById = findViewById(IN53Wicu.progress_bar_view);
        this.lotieAnimationView = viewFindViewById instanceof LottieAnimationView ? (LottieAnimationView) viewFindViewById : null;
        showProgressDialog();
        this.amountAdded = "";
        fdmP9GD(this, UtilsConstants.EVENT_TYPE_OPEN_SCREEN, GAConstants.THIRD_PARTY_APP_SCREEN_LOAD_ACTION_NAME, null, null, 12, null);
        if (!z4RQA()) {
            String strB2 = QLQNwrw.USER_NOT_LOGGED_IN.b();
            tEbMphw(strB2);
            xINpNt2d(this, Boolean.FALSE, Boolean.TRUE, strB2, null, 8, null);
            return;
        }
        gWHlGdCk();
        this.viewModel = (A0) new KpPYc30(this).eszJ2B0a(A0.class);
        jjhZYMmG();
        vzUOf();
        xDFeab8G();
        tsE7SX();
        rNBr2J6();
        c();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        hideProgressDialog();
    }

    public final void rNBr2J6() {
        ZKBAd zKBAdEeGvX4e;
        A0 a10 = this.viewModel;
        if (a10 == null || (zKBAdEeGvX4e = a10.eeGvX4e()) == null) {
            return;
        }
        zKBAdEeGvX4e.observe(this, new Lx1jI(new Function1() { // from class: V8.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GoogleTopUpRedirectionActivity.unpHX(this.njNibPNp, (Q1tGL) obj);
            }
        }));
    }

    public final void tEbMphw(String errorMsg) {
        String name;
        try {
            HashMap map = new HashMap();
            map.put(HawkEyeUtils.FILE_NAME, this.TAG);
            new W7Cnq5();
            Method enclosingMethod = W7Cnq5.class.getEnclosingMethod();
            if (enclosingMethod == null || (name = enclosingMethod.getName()) == null) {
                name = "";
            }
            map.put(HawkEyeUtils.FUNCTION_NAME, name);
            map.put(HawkEyeUtils.LINE_NUMBER, String.valueOf(new Throwable().getStackTrace()[0].getLineNumber()));
            map.put("origin", "LOCAL_ERROR");
            map.put("flowType", "THIRD_PARTY_APP");
            Intrinsics.checkNotNull(errorMsg);
            String str = errorMsg + "associationId=" + this.gspassociationId;
            if (str == null) {
                str = "";
            }
            map.put(HawkEyeUtils.FLOW_DATA, str);
            HawkEyeUtils.sendSilentHawkEyeEvent(HawkEyeUtils.FLOW_NAME_HANDLE_GOOGLE_PLAY_REQUEST, (HashMap<String, String>) map, errorMsg, "");
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void tsE7SX() {
        AfGFIA afGFIARGuJugJ;
        A0 a10 = this.viewModel;
        if (a10 == null || (afGFIARGuJugJ = a10.rGuJugJ()) == null) {
            return;
        }
        afGFIARGuJugJ.observe(this, new N1vNRFSd());
    }

    public final void vzUOf() {
        AfGFIA afGFIANTsRtF9;
        A0 a10 = this.viewModel;
        if (a10 == null || (afGFIANTsRtF9 = a10.nTsRtF9()) == null) {
            return;
        }
        afGFIANTsRtF9.observe(this, new RNKsLmd() { // from class: V8.AAnYcst
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) throws JSONException {
                GoogleTopUpRedirectionActivity.i2VlO(this.njNibPNp, (Pair) obj);
            }
        });
    }

    public final void xDFeab8G() {
        AfGFIA afGFIAMbqfW;
        A0 a10 = this.viewModel;
        if (a10 == null || (afGFIAMbqfW = a10.mbqfW()) == null) {
            return;
        }
        afGFIAMbqfW.observe(this, new RNKsLmd() { // from class: V8.RFQ3AA8
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) throws JSONException {
                GoogleTopUpRedirectionActivity.nhkrxQ(this.njNibPNp, (Pair) obj);
            }
        });
    }

    public final void xnFvJEz(Q1tGL state) throws JSONException {
        if (state != null) {
            state.name();
        }
        switch (AAnYcst.eszJ2B0a[state.ordinal()]) {
            case 1:
            case 2:
                this.cartObserverCalled = Boolean.TRUE;
                vo5p9AUA(this, MY3jR.SUCCESS, null, null, null, 14, null);
                return;
            case 3:
            case 4:
                vo5p9AUA(this, MY3jR.PENDING, QLQNwrw.MONEY_ADDED_TO_WALLET_PENDING.b(), null, null, 12, null);
                return;
            case 5:
                vo5p9AUA(this, MY3jR.ERROR, QLQNwrw.MONEY_ADDED_TO_WALLET_FAILED.b(), null, null, 12, null);
                return;
            case 6:
            case 7:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean z4RQA() {
        return !TextUtils.isEmpty(VVpVRy.zDWsfFRp(this));
    }

    public final void D() {
        try {
            InputStream inputStreamOpenRawResource = getResources().openRawResource(IoNC2g6m.secring);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            Charset charset = Charsets.UTF_8;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, charset), 8192);
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                InputStream inputStreamOpenRawResource2 = getResources().openRawResource(IoNC2g6m.pubring);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource2, "openRawResource(...)");
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource2, charset), 8192);
                try {
                    String text2 = TextStreamsKt.readText(bufferedReader2);
                    CloseableKt.closeFinally(bufferedReader2, null);
                    AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
                    String stringfromGTM = companion.getAddMoneyListener().getStringfromGTM(meAnPBps.ZWQTpHX, text);
                    String stringfromGTM2 = companion.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_PGP_PUBRING_KEY, text2);
                    byte[] bytes = stringfromGTM.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
                    byte[] bytes2 = stringfromGTM2.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bytes2);
                    I4xWns.osx7Pl0E(byteArrayInputStream);
                    I4xWns.zDWsfFRp(byteArrayInputStream2);
                    byteArrayInputStream.close();
                    byteArrayInputStream2.close();
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(bufferedReader2, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    CloseableKt.closeFinally(bufferedReader, th4);
                    throw th5;
                }
            }
        } catch (Exception e10) {
            tEbMphw(e10.getMessage() + "issue in reading public private keys");
        }
    }

    public final void ldrPnFf5(MY3jR responseType, String errorMsg, String errorCode, Boolean isUserValidation) throws JSONException {
        String strValueOf;
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        responseType.name();
        JSONObject jSONObject = new JSONObject();
        CuakH3s9.MY3jR mY3jR = CuakH3s9.eszJ2B0a;
        String strYxejkub = mY3jR.yxejkub();
        A0 a10 = this.viewModel;
        jSONObject.put(strYxejkub, a10 != null ? a10.o8XBpFs() : null);
        int i10 = AAnYcst.aXYSYCVY[responseType.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            if (Intrinsics.areEqual(isUserValidation, Boolean.FALSE)) {
                fdmP9GD(this, "custom_event", GAConstants.THIRD_PARTY_RESPONSE_REDIRECT_ACTION_NAME, CollectionsKt.arrayListOf("failed", errorMsg), null, 8, null);
            } else {
                fdmP9GD(this, "custom_event", GAConstants.THIRD_PARTY_USER_VALIDATION_ACTION_NAME, CollectionsKt.arrayListOf("failed", errorMsg), null, 8, null);
            }
            jSONObject.put(mY3jR.eszJ2B0a(), new JSONObject());
            jSONObject.toString();
            i11 = 0;
        } else if (i10 == 2) {
            boolean zAreEqual = Intrinsics.areEqual(isUserValidation, Boolean.FALSE);
            String str = lLImZ.atQG;
            if (zAreEqual) {
                fdmP9GD(this, "custom_event", GAConstants.THIRD_PARTY_RESPONSE_REDIRECT_ACTION_NAME, CollectionsKt.arrayListOf(str), null, 8, null);
            } else {
                fdmP9GD(this, "custom_event", GAConstants.THIRD_PARTY_USER_VALIDATION_ACTION_NAME, CollectionsKt.arrayListOf(str), null, 8, null);
            }
            try {
                strValueOf = String.valueOf(new BigDecimal(CJRWalletUtility.INSTANCE.getPrefWalletBalance(this)).add(new BigDecimal(this.amountAdded)).intValue());
            } catch (Exception unused) {
                strValueOf = "";
            }
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            CuakH3s9.MY3jR mY3jR2 = CuakH3s9.eszJ2B0a;
            jSONObject3.put(mY3jR2.aXYSYCVY(), strValueOf);
            jSONObject3.put(mY3jR2.ivfTYNl(), mY3jR2.osx7Pl0E());
            jSONObject2.put(mY3jR2.dUI84(), jSONObject3);
            jSONObject.put(mY3jR2.jAM6dcNA(), jSONObject2);
            jSONObject.toString();
            i11 = -1;
        } else {
            if (i10 != 3 && i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            String strQ1ORKN = responseType == MY3jR.ERROR ? mY3jR.q1ORKN() : mY3jR.uYRSwDm();
            if (Intrinsics.areEqual(isUserValidation, Boolean.FALSE)) {
                fdmP9GD(this, "custom_event", GAConstants.THIRD_PARTY_RESPONSE_REDIRECT_ACTION_NAME, CollectionsKt.arrayListOf(strQ1ORKN, errorMsg), null, 8, null);
            } else {
                fdmP9GD(this, "custom_event", GAConstants.THIRD_PARTY_USER_VALIDATION_ACTION_NAME, CollectionsKt.arrayListOf(strQ1ORKN, errorMsg), null, 8, null);
            }
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(mY3jR.rjljd6i(), errorMsg);
            jSONObject4.put(mY3jR.qLLw0g(), errorCode);
            jSONObject.put(mY3jR.zPJpxWz(), jSONObject4);
            jSONObject.toString();
        }
        nimiGA(i11, jSONObject);
    }

    public final void sRtu3PUY(Boolean isSuccess, Boolean isUserValidation, String errorMsg, String errorCode) throws JSONException {
        Intrinsics.checkNotNull(isSuccess);
        if (isSuccess.booleanValue()) {
            fdmP9GD(this, "custom_event", GAConstants.THIRD_PARTY_USER_VALIDATION_ACTION_NAME, CollectionsKt.arrayListOf("success"), null, 8, null);
            Intent intent = new Intent(this, (Class<?>) AddMoneyNewActivity.class);
            intent.putExtra(AddMoneyConstants.IS_FROM_THIRD_PARTY_APP_KEY, true);
            intent.putExtra(pdEt.vaUVHcbGm, AddMoneyConstants.TOP_UP_CLIENT_NAME);
            startActivityForResult(intent, this.requestCode);
            return;
        }
        MY3jR mY3jR = MY3jR.ERROR;
        Intrinsics.checkNotNull(errorMsg);
        ldrPnFf5(mY3jR, errorMsg, errorCode, isUserValidation);
    }
}
