package com.paytmbank.bankmt.moneytransfer.ppsNew.activity;

import M8.S9Hj6Bxi;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.BatteryManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.activity.ZKBAd;
import androidx.appcompat.app.ActionBar;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.D4KLUvX;
import androidx.lifecycle.IMpOqqn;
import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.YcaGN;
import com.paytmbank.bankmt.F2eIDhA8;
import com.paytmbank.bankmt.FjpcyPCD;
import com.paytmbank.bankmt.Kuh1mAB7;
import com.paytmbank.bankmt.P2PPostPaymentDataModel;
import com.paytmbank.bankmt.P2PTxnInfo;
import com.paytmbank.bankmt.PPSTransactionResponse;
import com.paytmbank.bankmt.PUGL0nwi;
import com.paytmbank.bankmt.S104V;
import com.paytmbank.bankmt.SvaBAkIt;
import com.paytmbank.bankmt.TxnDetails;
import com.paytmbank.bankmt.b1;
import com.paytmbank.bankmt.k0;
import com.paytmbank.bankmt.moneytransfer.ppsNew.BankMTInterface;
import com.paytmbank.bankmt.moneytransfer.ppsNew.MTCommManager;
import com.paytmbank.bankmt.moneytransfer.ppsNew.activity.BankMTPostPaymentActivity;
import com.paytmbank.contactDiscovery.contacts.utils.ContactUpdateRecent;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.ppssdk.model.BankPPSBalanceState;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSPostTransactionUIDataModel;
import com.paytmbank.ppssdk.model.BankPPSPostTxnAnalyticsDataModel;
import com.paytmbank.ppssdk.model.BankPPSShareReceipt;
import com.paytmbank.ppssdk.model.BankPPSTimerAndProgressState;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTAAction;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSTxnStatus;
import com.paytmbank.ppssdk.util.BankMTPpsConstants;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import com.paytmbank.ppssdk.view.fragments.BankPPSMinimalisticBottomSheetDialogFragment;
import com.paytmbank.ppssdk.viewmodel.BankPPSPostTxnEventSharedViewModelBankPPS;
import com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack;
import com.paytmbank.walletnew.walletforMT.WalletAPIManager;
import com.paytmbank.walletnew.walletforMT.WalletApiListener;
import com.paytmbank.walletnew.walletlanding.model.AMCashWalletV2;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u0083\u00012\u00020\u00012\u00020\u0002:\u0002\u0084\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0014¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0007H\u0014¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0007H\u0014¢\u0006\u0004\b-\u0010\u0004J\u0019\u00100\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J!\u00105\u001a\u00020\u00072\b\u00103\u001a\u0004\u0018\u0001022\u0006\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b5\u00106R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0016\u0010?\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u0004\u0018\u00010@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010E\u001a\u0004\u0018\u00010@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010BR\u0016\u0010H\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010I\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010>R\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR'\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u00109\u001a\u0004\bP\u0010QR\u001b\u0010V\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u00109\u001a\u0004\bT\u0010UR\u001b\u0010Z\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u00109\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u00109\u001a\u0004\b]\u0010^R\u001d\u00103\u001a\u0004\u0018\u0001028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u00109\u001a\u0004\ba\u0010bR!\u0010g\u001a\b\u0012\u0004\u0012\u00020J0c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u00109\u001a\u0004\be\u0010fR\u0016\u0010j\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010iR\u001b\u0010o\u001a\u00020k8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u00109\u001a\u0004\bm\u0010nR\u0016\u0010r\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010u\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010#\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010GR\u0016\u0010x\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010LR\u0014\u0010{\u001a\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\by\u0010zR\u0016\u0010\u007f\u001a\u0004\u0018\u00010|8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R\u0014\u0010\u001f\u001a\u00030\u0080\u00018F¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/paytmbank/bankmt/moneytransfer/ppsNew/activity/BankMTPostPaymentActivity;", "Lcom/paytmbank/bankmt/k0;", "Landroid/hardware/SensorEventListener;", "<init>", "()V", "", "state", "", p497q7.SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, "(I)V", "Landroidx/lifecycle/RNKsLmd;", "", "b1ifR025", "()Landroidx/lifecycle/RNKsLmd;", "s", "Lcom/paytmbank/ppssdk/model/BankPPSCTA;", "cta", "fdmP9GD", "(Lcom/paytmbank/ppssdk/model/BankPPSCTA;)V", "wF4dOnYr", "jLPNJQ", "x1WJE9FH", "v5dmPkk", "d", "f4bPf", "egsKh", "fUgw8K", "vuQglJb", "e", "c", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "data", "i2VlO", "(Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;)V", "errorCode", "payMode", "status", "xnFvJEz", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroy", "Landroid/hardware/SensorEvent;", GAUtil.EVENT, "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "Landroid/hardware/Sensor;", "sensor", "accuracy", "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "Lcom/paytmbank/bankmt/b1;", "njNibPNp", "Lkotlin/Lazy;", "j22Ow9vN", "()Lcom/paytmbank/bankmt/b1;", "viewModel", "vo5p9AUA", "Ljava/lang/Integer;", "batteryThreshold", "", "gmzPK", "Ljava/lang/Boolean;", "shouldOverrideAdaptiveBrightness", "zYD7SXW6", "isAdaptiveBrightnessFeatureEnabled", "xINpNt2d", "Ljava/lang/String;", "adaptiveBrightnessThresholds", "minLuminanceDelta", "", "vskcqLTQ", "F", "defaultBrightness", "", "pz7TsV", "dUMDR3", "()Ljava/util/Map;", "brightnessThresholdMap", "dNE3s", "qOG2riO", "()Z", "isAdaptiveBrightnessOn", "Lcom/paytmbank/bankmt/PUGL0nwi;", "xDFeab8G", "()Lcom/paytmbank/bankmt/PUGL0nwi;", "brightnessObserver", "Landroid/hardware/SensorManager;", "zigsCJW", "t6vEnjR", "()Landroid/hardware/SensorManager;", "sensorManager", "ca3iT", "lMYBjm1Z", "()Landroid/hardware/Sensor;", "Landroidx/lifecycle/AfGFIA;", "bBHqyf", "gWHlGdCk", "()Landroidx/lifecycle/AfGFIA;", "brightnessLiveData", "Lcom/paytmbank/bankmt/SvaBAkIt;", "Lcom/paytmbank/bankmt/SvaBAkIt;", "binding", "Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnEventSharedViewModelBankPPS;", "cOkM2", "rVVCuD", "()Lcom/paytmbank/ppssdk/viewmodel/BankPPSPostTxnEventSharedViewModelBankPPS;", "eventViewModel", "sRtu3PUY", "I", "index", "ytgMq", "Lcom/paytmbank/ppssdk/model/BankPPSPostTransactionUIDataModel;", "ppsDataModel", "lw3QOa", "qLTwSRg", "lastUpdatedLuminance", "vzUOf", "()Lcom/paytmbank/bankmt/moneytransfer/ppsNew/activity/BankMTPostPaymentActivity;", "activity", "Lcom/paytmbank/bankmt/EfnyevO;", "tsE7SX", "()Lcom/paytmbank/bankmt/EfnyevO;", "bffData", "Lcom/paytmbank/bankmt/FjjWA4N;", "utI2b6", "()Lcom/paytmbank/bankmt/FjjWA4N;", "kEFka3", "MY3jR", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankMTPostPaymentActivity extends k0 implements SensorEventListener {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy brightnessLiveData;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Lazy eventViewModel;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy sensor;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy isAdaptiveBrightnessOn;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Integer minLuminanceDelta;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Boolean shouldOverrideAdaptiveBrightness;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy brightnessObserver;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public String payMode;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy viewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(b1.class), new U080F(this), new SFMiYa(this), new VI3TfJlk(null, this));

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy brightnessThresholdMap;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public float lastUpdatedLuminance;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public int index;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Integer batteryThreshold;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public float defaultBrightness;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final String adaptiveBrightnessThresholds;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public SvaBAkIt binding;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public BankPPSPostTransactionUIDataModel ppsDataModel;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Boolean isAdaptiveBrightnessFeatureEnabled;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy sensorManager;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[BankPPSTxnStatus.values().length];
            try {
                iArr[BankPPSTxnStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BankPPSTxnStatus.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BankPPSTxnStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends ZKBAd {
        public Bv3FS() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            BankMTPostPaymentActivity.this.vuQglJb();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1621a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1623a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BankMTPostPaymentActivity f1624b;

            /* JADX INFO: renamed from: com.paytmbank.bankmt.moneytransfer.ppsNew.activity.BankMTPostPaymentActivity$GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1254MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ BankMTPostPaymentActivity njNibPNp;

                public C1254MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
                    this.njNibPNp = bankMTPostPaymentActivity;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
                }

                public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                    if (z10) {
                        this.njNibPNp.vuQglJb();
                        this.njNibPNp.rVVCuD().backIconClicked(false);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity, Continuation continuation) {
                super(2, continuation);
                this.f1624b = bankMTPostPaymentActivity;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new MY3jR(this.f1624b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.f1623a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Qq2TyU2J backIconClicked = this.f1624b.rVVCuD().getBackIconClicked();
                    C1254MY3jR c1254MY3jR = new C1254MY3jR(this.f1624b);
                    this.f1623a = 1;
                    if (backIconClicked.collect(c1254MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        public GU39Hcg(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BankMTPostPaymentActivity.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1621a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                BankMTPostPaymentActivity bankMTPostPaymentActivity = BankMTPostPaymentActivity.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(bankMTPostPaymentActivity, null);
                this.f1621a = 1;
                if (YcaGN.aXYSYCVY(bankMTPostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ComponentActivity f1625a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(ComponentActivity componentActivity) {
            super(0);
            this.f1625a = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.f1625a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1626a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1628a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BankMTPostPaymentActivity f1629b;

            /* JADX INFO: renamed from: com.paytmbank.bankmt.moneytransfer.ppsNew.activity.BankMTPostPaymentActivity$HicDZW$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1255MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ BankMTPostPaymentActivity njNibPNp;

                public C1255MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
                    this.njNibPNp = bankMTPostPaymentActivity;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
                }

                public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                    this.njNibPNp.c();
                    if (z10) {
                        this.njNibPNp.d();
                        this.njNibPNp.rVVCuD().helpIconClicked(false);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity, Continuation continuation) {
                super(2, continuation);
                this.f1629b = bankMTPostPaymentActivity;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new MY3jR(this.f1629b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.f1628a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Qq2TyU2J helpIconClicked = this.f1629b.rVVCuD().getHelpIconClicked();
                    C1255MY3jR c1255MY3jR = new C1255MY3jR(this.f1629b);
                    this.f1628a = 1;
                    if (helpIconClicked.collect(c1255MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        public HicDZW(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BankMTPostPaymentActivity.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1626a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                BankMTPostPaymentActivity bankMTPostPaymentActivity = BankMTPostPaymentActivity.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(bankMTPostPaymentActivity, null);
                this.f1626a = 1;
                if (YcaGN.aXYSYCVY(bankMTPostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1630a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1632a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BankMTPostPaymentActivity f1633b;

            /* JADX INFO: renamed from: com.paytmbank.bankmt.moneytransfer.ppsNew.activity.BankMTPostPaymentActivity$JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1256MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ BankMTPostPaymentActivity njNibPNp;

                public C1256MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
                    this.njNibPNp = bankMTPostPaymentActivity;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(BankPPSTxnStatus bankPPSTxnStatus, Continuation continuation) {
                    this.njNibPNp.c();
                    if (bankPPSTxnStatus == BankPPSTxnStatus.SUCCESS) {
                        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
                        if (mTCommunicator != null) {
                            Boxing.boxBoolean(mTCommunicator.handleDeepLink(this.njNibPNp.vzUOf(), "paytmmp://cash_wallet?featuretype=add_money&tab=wallet", new Bundle()));
                        }
                        this.njNibPNp.finish();
                    } else if (bankPPSTxnStatus == BankPPSTxnStatus.FAILURE) {
                        this.njNibPNp.egsKh();
                    } else if (bankPPSTxnStatus == BankPPSTxnStatus.PENDING) {
                        BankMTInterface mTCommunicator2 = MTCommManager.getMTCommunicator();
                        if (mTCommunicator2 != null) {
                            Boxing.boxBoolean(mTCommunicator2.handleDeepLink(this.njNibPNp.vzUOf(), "paytmmp://cash_wallet?featuretype=add_money&tab=wallet", new Bundle()));
                        }
                        this.njNibPNp.finish();
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity, Continuation continuation) {
                super(2, continuation);
                this.f1633b = bankMTPostPaymentActivity;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new MY3jR(this.f1633b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.f1632a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Qq2TyU2J bottomButtonClicked = this.f1633b.rVVCuD().getBottomButtonClicked();
                    C1256MY3jR c1256MY3jR = new C1256MY3jR(this.f1633b);
                    this.f1632a = 1;
                    if (bottomButtonClicked.collect(c1256MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        public JQAVH(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BankMTPostPaymentActivity.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1630a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                BankMTPostPaymentActivity bankMTPostPaymentActivity = BankMTPostPaymentActivity.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(bankMTPostPaymentActivity, null);
                this.f1630a = 1;
                if (YcaGN.aXYSYCVY(bankMTPostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1634a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1636a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f1637b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ BankMTPostPaymentActivity f1638c;

            /* JADX INFO: renamed from: com.paytmbank.bankmt.moneytransfer.ppsNew.activity.BankMTPostPaymentActivity$LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1257MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ BankMTPostPaymentActivity njNibPNp;
                public final /* synthetic */ QLaNltKD vo5p9AUA;

                /* JADX INFO: renamed from: com.paytmbank.bankmt.moneytransfer.ppsNew.activity.BankMTPostPaymentActivity$LNd998w$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1258MY3jR implements WalletMTCallBack {
                    public final /* synthetic */ BankMTPostPaymentActivity eszJ2B0a;

                    public C1258MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
                        this.eszJ2B0a = bankMTPostPaymentActivity;
                    }

                    @Override // com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack
                    public void onError(PBNetworkCustomError pBNetworkCustomError) {
                        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD = this.eszJ2B0a.rVVCuD();
                        String string = this.eszJ2B0a.getString(Kuh1mAB7.bank_mt_wallet_available_balance);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD.changeBalanceState(new BankPPSBalanceState.ShowBankPPSBalance(string, 1));
                    }

                    @Override // com.paytmbank.walletnew.walletaddmoney.WalletMTCallBack
                    public void onSuccess(PBNetworkDataModel pBNetworkDataModel) {
                        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD = this.eszJ2B0a.rVVCuD();
                        F2eIDhA8 f2eIDhA8 = F2eIDhA8.eszJ2B0a;
                        Intrinsics.checkNotNull(pBNetworkDataModel, "null cannot be cast to non-null type com.paytmbank.walletnew.walletlanding.model.AMCashWalletV2");
                        bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD.changeBalanceState(new BankPPSBalanceState.ShowBankPPSBalance(f2eIDhA8.rjljd6i(String.valueOf(((AMCashWalletV2) pBNetworkDataModel).getResponse().getMPaytmBankWalletBalance())), 1));
                    }
                }

                public C1257MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity, QLaNltKD qLaNltKD) {
                    this.njNibPNp = bankMTPostPaymentActivity;
                    this.vo5p9AUA = qLaNltKD;
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Code duplicated, block: B:24:0x0055  */
                /* JADX WARN: Code duplicated, block: B:40:0x00be  */
                /* JADX WARN: Code duplicated, block: B:42:0x00c4  */
                /* JADX WARN: Code duplicated, block: B:44:0x00cc  */
                /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
                /* JADX WARN: Code duplicated, block: B:50:0x00ed  */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(BankPPSCTA bankPPSCTA, Continuation continuation) {
                    String deeplink;
                    BankMTPostPaymentActivity bankMTPostPaymentActivity;
                    Boolean boolBoxBoolean;
                    String strMnnFu;
                    this.njNibPNp.c();
                    String deeplink2 = bankPPSCTA.getDeeplink();
                    if (deeplink2 != null) {
                        switch (deeplink2.hashCode()) {
                            case -1169283483:
                                if (!deeplink2.equals("CHECK_BALANCE")) {
                                    deeplink = bankPPSCTA.getDeeplink();
                                    if (deeplink != null) {
                                        this.njNibPNp.fdmP9GD(bankPPSCTA);
                                    } else {
                                        bankMTPostPaymentActivity = this.njNibPNp;
                                        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
                                        boolBoxBoolean = mTCommunicator != null ? Boxing.boxBoolean(mTCommunicator.handleDeepLink(bankMTPostPaymentActivity.vzUOf(), deeplink, new Bundle())) : null;
                                        bankMTPostPaymentActivity.finish();
                                        if (boolBoxBoolean != null && (!boolBoxBoolean.booleanValue())) {
                                            bankMTPostPaymentActivity.fdmP9GD(bankPPSCTA);
                                        }
                                    }
                                } else if (!p497q7.Lx1jI.eGN7m5(this.njNibPNp) && ((strMnnFu = this.njNibPNp.j22Ow9vN().mnnFu()) == null || strMnnFu.length() == 0)) {
                                    FjpcyPCD.eszJ2B0a.jAM6dcNA(this.njNibPNp);
                                    this.njNibPNp.rVVCuD().changeBalanceState(BankPPSBalanceState.EmptyStateBankPPS.INSTANCE);
                                } else {
                                    this.njNibPNp.rVVCuD().changeBalanceState(new BankPPSBalanceState.ShowLoader(1));
                                    WalletApiListener.MY3jR.eszJ2B0a(WalletAPIManager.INSTANCE, new C1258MY3jR(this.njNibPNp), null, 2, null);
                                }
                                break;
                            case -402723510:
                                if (!deeplink2.equals(BankPPSCTAAction.NEED_HELP)) {
                                    deeplink = bankPPSCTA.getDeeplink();
                                    if (deeplink != null) {
                                        this.njNibPNp.fdmP9GD(bankPPSCTA);
                                    } else {
                                        bankMTPostPaymentActivity = this.njNibPNp;
                                        BankMTInterface mTCommunicator2 = MTCommManager.getMTCommunicator();
                                        if (mTCommunicator2 != null) {
                                        }
                                        bankMTPostPaymentActivity.finish();
                                        if (boolBoxBoolean != null) {
                                            bankMTPostPaymentActivity.fdmP9GD(bankPPSCTA);
                                        }
                                    }
                                } else {
                                    this.njNibPNp.d();
                                }
                                break;
                            case -391317248:
                                if (!deeplink2.equals(BankPPSCTAAction.PAY_FROM_OTHER_ACCOUNT_CTA_ACTION)) {
                                    deeplink = bankPPSCTA.getDeeplink();
                                    if (deeplink != null) {
                                        this.njNibPNp.fdmP9GD(bankPPSCTA);
                                    } else {
                                        bankMTPostPaymentActivity = this.njNibPNp;
                                        BankMTInterface mTCommunicator3 = MTCommManager.getMTCommunicator();
                                        if (mTCommunicator3 != null) {
                                        }
                                        bankMTPostPaymentActivity.finish();
                                        if (boolBoxBoolean != null) {
                                            bankMTPostPaymentActivity.fdmP9GD(bankPPSCTA);
                                        }
                                    }
                                } else {
                                    this.njNibPNp.f4bPf();
                                }
                                break;
                            case 2104194:
                                if (!deeplink2.equals(BankPPSCTAAction.DONE_CTA_ACTION)) {
                                    deeplink = bankPPSCTA.getDeeplink();
                                    if (deeplink != null) {
                                        this.njNibPNp.fdmP9GD(bankPPSCTA);
                                    } else {
                                        bankMTPostPaymentActivity = this.njNibPNp;
                                        BankMTInterface mTCommunicator4 = MTCommManager.getMTCommunicator();
                                        if (mTCommunicator4 != null) {
                                        }
                                        bankMTPostPaymentActivity.finish();
                                        if (boolBoxBoolean != null) {
                                            bankMTPostPaymentActivity.fdmP9GD(bankPPSCTA);
                                        }
                                    }
                                } else {
                                    this.njNibPNp.vuQglJb();
                                }
                                break;
                            case 77867656:
                                if (!deeplink2.equals(BankPPSCTAAction.RETRY_CTA_ACTION)) {
                                    deeplink = bankPPSCTA.getDeeplink();
                                    if (deeplink != null) {
                                        this.njNibPNp.fdmP9GD(bankPPSCTA);
                                    } else {
                                        bankMTPostPaymentActivity = this.njNibPNp;
                                        BankMTInterface mTCommunicator5 = MTCommManager.getMTCommunicator();
                                        if (mTCommunicator5 != null) {
                                        }
                                        bankMTPostPaymentActivity.finish();
                                        if (boolBoxBoolean != null) {
                                            bankMTPostPaymentActivity.fdmP9GD(bankPPSCTA);
                                        }
                                    }
                                } else {
                                    this.njNibPNp.f4bPf();
                                }
                                break;
                            case 174292524:
                                if (!deeplink2.equals("SPLIT_BILL")) {
                                    deeplink = bankPPSCTA.getDeeplink();
                                    if (deeplink != null) {
                                        this.njNibPNp.fdmP9GD(bankPPSCTA);
                                    } else {
                                        bankMTPostPaymentActivity = this.njNibPNp;
                                        BankMTInterface mTCommunicator6 = MTCommManager.getMTCommunicator();
                                        if (mTCommunicator6 != null) {
                                        }
                                        bankMTPostPaymentActivity.finish();
                                        if (boolBoxBoolean != null) {
                                            bankMTPostPaymentActivity.fdmP9GD(bankPPSCTA);
                                        }
                                    }
                                }
                                break;
                            case 1628748610:
                                if (!deeplink2.equals(BankPPSCTAAction.REPEAT_PAYMENT_CTA_ACTION)) {
                                    deeplink = bankPPSCTA.getDeeplink();
                                    if (deeplink != null) {
                                        this.njNibPNp.fdmP9GD(bankPPSCTA);
                                    } else {
                                        bankMTPostPaymentActivity = this.njNibPNp;
                                        BankMTInterface mTCommunicator7 = MTCommManager.getMTCommunicator();
                                        if (mTCommunicator7 != null) {
                                        }
                                        bankMTPostPaymentActivity.finish();
                                        if (boolBoxBoolean != null) {
                                            bankMTPostPaymentActivity.fdmP9GD(bankPPSCTA);
                                        }
                                    }
                                } else {
                                    this.njNibPNp.egsKh();
                                }
                                break;
                            default:
                                deeplink = bankPPSCTA.getDeeplink();
                                if (deeplink != null) {
                                    this.njNibPNp.fdmP9GD(bankPPSCTA);
                                } else {
                                    bankMTPostPaymentActivity = this.njNibPNp;
                                    BankMTInterface mTCommunicator8 = MTCommManager.getMTCommunicator();
                                    if (mTCommunicator8 != null) {
                                    }
                                    bankMTPostPaymentActivity.finish();
                                    if (boolBoxBoolean != null) {
                                        bankMTPostPaymentActivity.fdmP9GD(bankPPSCTA);
                                    }
                                }
                                break;
                        }
                    } else {
                        deeplink = bankPPSCTA.getDeeplink();
                        if (deeplink != null) {
                            bankMTPostPaymentActivity = this.njNibPNp;
                            BankMTInterface mTCommunicator9 = MTCommManager.getMTCommunicator();
                            if (mTCommunicator9 != null) {
                            }
                            bankMTPostPaymentActivity.finish();
                            if (boolBoxBoolean != null) {
                                bankMTPostPaymentActivity.fdmP9GD(bankPPSCTA);
                            }
                        } else {
                            this.njNibPNp.fdmP9GD(bankPPSCTA);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity, Continuation continuation) {
                super(2, continuation);
                this.f1638c = bankMTPostPaymentActivity;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                MY3jR mY3jR = new MY3jR(this.f1638c, continuation);
                mY3jR.f1637b = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.f1636a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    QLaNltKD qLaNltKD = (QLaNltKD) this.f1637b;
                    Qq2TyU2J bankPPSCTAClicked = this.f1638c.rVVCuD().getBankPPSCTAClicked();
                    C1257MY3jR c1257MY3jR = new C1257MY3jR(this.f1638c, qLaNltKD);
                    this.f1636a = 1;
                    if (bankPPSCTAClicked.collect(c1257MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        public LNd998w(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BankMTPostPaymentActivity.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1634a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                BankMTPostPaymentActivity bankMTPostPaymentActivity = BankMTPostPaymentActivity.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(bankMTPostPaymentActivity, null);
                this.f1634a = 1;
                if (YcaGN.aXYSYCVY(bankMTPostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1639a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1641a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BankMTPostPaymentActivity f1642b;

            /* JADX INFO: renamed from: com.paytmbank.bankmt.moneytransfer.ppsNew.activity.BankMTPostPaymentActivity$Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1259MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ BankMTPostPaymentActivity njNibPNp;

                public C1259MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
                    this.njNibPNp = bankMTPostPaymentActivity;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(Pair pair, Continuation continuation) {
                    if (((CharSequence) pair.getFirst()).length() != 0) {
                        this.njNibPNp.e();
                    }
                    BankMTPpsUtils.INSTANCE.copyTextToClipboard(this.njNibPNp, "copied Text", ((String) pair.getFirst()).toString());
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity, Continuation continuation) {
                super(2, continuation);
                this.f1642b = bankMTPostPaymentActivity;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new MY3jR(this.f1642b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.f1641a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Qq2TyU2J copiedText = this.f1642b.rVVCuD().getCopiedText();
                    C1259MY3jR c1259MY3jR = new C1259MY3jR(this.f1642b);
                    this.f1641a = 1;
                    if (copiedText.collect(c1259MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        public Lx1jI(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BankMTPostPaymentActivity.this.new Lx1jI(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1639a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                BankMTPostPaymentActivity bankMTPostPaymentActivity = BankMTPostPaymentActivity.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(bankMTPostPaymentActivity, null);
                this.f1639a = 1;
                if (YcaGN.aXYSYCVY(bankMTPostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1643a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1645a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BankMTPostPaymentActivity f1646b;

            /* JADX INFO: renamed from: com.paytmbank.bankmt.moneytransfer.ppsNew.activity.BankMTPostPaymentActivity$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1260MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ BankMTPostPaymentActivity njNibPNp;

                public C1260MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
                    this.njNibPNp = bankMTPostPaymentActivity;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(BankPPSBalanceState bankPPSBalanceState, Continuation continuation) {
                    this.njNibPNp.c();
                    if (bankPPSBalanceState instanceof BankPPSBalanceState.ShowLoader) {
                        this.njNibPNp.index = bankPPSBalanceState.getIndexVal();
                        this.njNibPNp.j22Ow9vN().a();
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity, Continuation continuation) {
                super(2, continuation);
                this.f1646b = bankMTPostPaymentActivity;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new MY3jR(this.f1646b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.f1645a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Qq2TyU2J bankPPSBalanceState = this.f1646b.rVVCuD().getBankPPSBalanceState();
                    C1260MY3jR c1260MY3jR = new C1260MY3jR(this.f1646b);
                    this.f1645a = 1;
                    if (bankPPSBalanceState.collect(c1260MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        public N1vNRFSd(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BankMTPostPaymentActivity.this.new N1vNRFSd(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1643a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                BankMTPostPaymentActivity bankMTPostPaymentActivity = BankMTPostPaymentActivity.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.CREATED;
                MY3jR mY3jR = new MY3jR(bankMTPostPaymentActivity, null);
                this.f1643a = 1;
                if (YcaGN.aXYSYCVY(bankMTPostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ComponentActivity f1647a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(ComponentActivity componentActivity) {
            super(0);
            this.f1647a = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PNhZ1c invoke() {
            return this.f1647a.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f1648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ComponentActivity f1649b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.f1648a = function0;
            this.f1649b = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.f1648a;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.f1649b.getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1650a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ BankPPSPostTransactionUIDataModel f1652c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel, Continuation continuation) {
            super(2, continuation);
            this.f1652c = bankPPSPostTransactionUIDataModel;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BankMTPostPaymentActivity.this.new RFQ3AA8(this.f1652c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1650a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ContactUpdateRecent contactUpdateRecent = ContactUpdateRecent.INSTANCE;
                BankMTPostPaymentActivity bankMTPostPaymentActivity = BankMTPostPaymentActivity.this;
                String receiversName = this.f1652c.getReceiversName();
                String amountInInr = this.f1652c.getAmountInInr();
                String strKYt7w = BankMTPostPaymentActivity.this.j22Ow9vN().kYt7w();
                String timeStamp = this.f1652c.getTimeStamp();
                this.f1650a = 1;
                if (contactUpdateRecent.updateRecent(bankMTPostPaymentActivity, receiversName, amountInInr, strKYt7w, "", timeStamp, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ComponentActivity f1653a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(ComponentActivity componentActivity) {
            super(0);
            this.f1653a = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final KpPYc30.RFQ3AA8 invoke() {
            return this.f1653a.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ComponentActivity f1654a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(ComponentActivity componentActivity) {
            super(0);
            this.f1654a = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PNhZ1c invoke() {
            return this.f1654a.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0 f1655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ComponentActivity f1656b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.f1655a = function0;
            this.f1656b = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.f1655a;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.f1656b.getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public VVpVRy(Function1 function) {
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
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1657a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1659a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BankMTPostPaymentActivity f1660b;

            /* JADX INFO: renamed from: com.paytmbank.bankmt.moneytransfer.ppsNew.activity.BankMTPostPaymentActivity$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1261MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ BankMTPostPaymentActivity njNibPNp;

                public C1261MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
                    this.njNibPNp = bankMTPostPaymentActivity;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return eszJ2B0a(((Boolean) obj).booleanValue(), continuation);
                }

                public final Object eszJ2B0a(boolean z10, Continuation continuation) {
                    if (z10) {
                        this.njNibPNp.vuQglJb();
                        this.njNibPNp.rVVCuD().doneIconClicked(false);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity, Continuation continuation) {
                super(2, continuation);
                this.f1660b = bankMTPostPaymentActivity;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new MY3jR(this.f1660b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.f1659a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    CWlPQz9u doneIconClicked = this.f1660b.rVVCuD().getDoneIconClicked();
                    C1261MY3jR c1261MY3jR = new C1261MY3jR(this.f1660b);
                    this.f1659a = 1;
                    if (doneIconClicked.collect(c1261MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        public W7Cnq5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BankMTPostPaymentActivity.this.new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1657a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                BankMTPostPaymentActivity bankMTPostPaymentActivity = BankMTPostPaymentActivity.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(bankMTPostPaymentActivity, null);
                this.f1657a = 1;
                if (YcaGN.aXYSYCVY(bankMTPostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1661a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f1663a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ BankMTPostPaymentActivity f1664b;

            /* JADX INFO: renamed from: com.paytmbank.bankmt.moneytransfer.ppsNew.activity.BankMTPostPaymentActivity$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1262MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ BankMTPostPaymentActivity njNibPNp;

                public C1262MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
                    this.njNibPNp = bankMTPostPaymentActivity;
                }

                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(BankPPSCTA bankPPSCTA, Continuation continuation) {
                    this.njNibPNp.c();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(BankMTPostPaymentActivity bankMTPostPaymentActivity, Continuation continuation) {
                super(2, continuation);
                this.f1664b = bankMTPostPaymentActivity;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new MY3jR(this.f1664b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.f1663a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Qq2TyU2J shareBankPPSCTAClicked = this.f1664b.rVVCuD().getShareBankPPSCTAClicked();
                    C1262MY3jR c1262MY3jR = new C1262MY3jR(this.f1664b);
                    this.f1663a = 1;
                    if (shareBankPPSCTAClicked.collect(c1262MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        public XbU7b(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(QLaNltKD qLaNltKD, Continuation continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BankMTPostPaymentActivity.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.f1661a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                BankMTPostPaymentActivity bankMTPostPaymentActivity = BankMTPostPaymentActivity.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(bankMTPostPaymentActivity, null);
                this.f1661a = 1;
                if (YcaGN.aXYSYCVY(bankMTPostPaymentActivity, aAnYcst, mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public BankMTPostPaymentActivity() {
        BankMTInterface bankMTInterfaceEszJ2B0a = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a();
        this.batteryThreshold = bankMTInterfaceEszJ2B0a != null ? Integer.valueOf(bankMTInterfaceEszJ2B0a.getIntegerFromGTM("bank_mt_key_p2p_batteryThreshold", 30)) : null;
        BankMTInterface bankMTInterfaceEszJ2B0a2 = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a();
        this.shouldOverrideAdaptiveBrightness = bankMTInterfaceEszJ2B0a2 != null ? Boolean.valueOf(bankMTInterfaceEszJ2B0a2.getBooleanFromGTM("bank_mt_key_p2p_shouldOverrideAdaptive", false)) : null;
        BankMTInterface bankMTInterfaceEszJ2B0a3 = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a();
        this.isAdaptiveBrightnessFeatureEnabled = bankMTInterfaceEszJ2B0a3 != null ? Boolean.valueOf(bankMTInterfaceEszJ2B0a3.getBooleanFromGTM("bank_mt_key_p2p_adaptiveBrightnessOn", true)) : null;
        BankMTInterface bankMTInterfaceEszJ2B0a4 = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a();
        this.adaptiveBrightnessThresholds = bankMTInterfaceEszJ2B0a4 != null ? bankMTInterfaceEszJ2B0a4.getStringFromGTM("bank_mt_key_p2p_luminanceBrightnessMap") : null;
        BankMTInterface bankMTInterfaceEszJ2B0a5 = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a();
        this.minLuminanceDelta = bankMTInterfaceEszJ2B0a5 != null ? Integer.valueOf(bankMTInterfaceEszJ2B0a5.getIntegerFromGTM("bank_mt_key_p2p_luminanceDelta", 50)) : null;
        this.brightnessThresholdMap = LazyKt.lazy(new Function0() { // from class: W7.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankMTPostPaymentActivity.rIHX3(this.njNibPNp);
            }
        });
        this.isAdaptiveBrightnessOn = LazyKt.lazy(new Function0() { // from class: W7.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(BankMTPostPaymentActivity.fuOP47Cb(this.njNibPNp));
            }
        });
        this.brightnessObserver = LazyKt.lazy(new Function0() { // from class: W7.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankMTPostPaymentActivity.iKLSkMU1(this.njNibPNp);
            }
        });
        this.sensorManager = LazyKt.lazy(new Function0() { // from class: W7.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankMTPostPaymentActivity.rpQQ1bZ(this.njNibPNp);
            }
        });
        this.sensor = LazyKt.lazy(new Function0() { // from class: W7.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankMTPostPaymentActivity.e6J7pX(this.njNibPNp);
            }
        });
        this.brightnessLiveData = LazyKt.lazy(new Function0() { // from class: W7.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BankMTPostPaymentActivity.sRtu3PUY();
            }
        });
        this.eventViewModel = new D4KLUvX(Reflection.getOrCreateKotlinClass(BankPPSPostTxnEventSharedViewModelBankPPS.class), new NUIvmoc(this), new Gyx10a(this), new O5Z56VT6(null, this));
        this.index = -1;
        this.payMode = "";
        this.lastUpdatedLuminance = -100.0f;
    }

    public static final Sensor e6J7pX(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
        return bankMTPostPaymentActivity.t6vEnjR().getDefaultSensor(5);
    }

    public static final boolean fuOP47Cb(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
        return Settings.System.getInt(bankMTPostPaymentActivity.getContentResolver(), "screen_brightness_mode", 0) == 1;
    }

    public static final PUGL0nwi iKLSkMU1(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
        return new PUGL0nwi(new WeakReference(bankMTPostPaymentActivity.vzUOf()), bankMTPostPaymentActivity.gWHlGdCk());
    }

    public static final Unit ldrPnFf5(BankMTPostPaymentActivity bankMTPostPaymentActivity, Integer num) {
        Intrinsics.checkNotNull(num);
        bankMTPostPaymentActivity.a(num.intValue());
        return Unit.INSTANCE;
    }

    public static final Unit nhkrxQ(BankMTPostPaymentActivity bankMTPostPaymentActivity, Boolean bool) {
        BankMTInterface bankMTInterfaceEszJ2B0a;
        String respCode;
        BankMTInterface bankMTInterfaceEszJ2B0a2;
        TxnDetails txnDetails;
        TxnDetails txnDetails2;
        PPSTransactionResponse pPSTransactionResponseTsE7SX = bankMTPostPaymentActivity.tsE7SX();
        String strJ = null;
        String txnStatus = (pPSTransactionResponseTsE7SX == null || (txnDetails2 = pPSTransactionResponseTsE7SX.getTxnDetails()) == null) ? null : txnDetails2.getTxnStatus();
        if ((bankMTPostPaymentActivity.tsE7SX() == null || !Intrinsics.areEqual(txnStatus, "FAILURE")) && !Intrinsics.areEqual(txnStatus, "TXN_FAILURE")) {
            try {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModelFxjjp3L = bankMTPostPaymentActivity.j22Ow9vN().fxjjp3L(S104V.FAILED);
                bankMTPostPaymentActivity.rVVCuD().updatePollingTimerStatus(BankPPSTimerAndProgressState.BankPPSTimerFinished.INSTANCE);
                bankMTPostPaymentActivity.rVVCuD().updateUiData(MY3jR.eszJ2B0a.zDWsfFRp(bankPPSPostTransactionUIDataModelFxjjp3L, bankMTPostPaymentActivity.j22Ow9vN().kYt7w(), bankMTPostPaymentActivity.j22Ow9vN().eeGvX4e(), bankMTPostPaymentActivity.j22Ow9vN().eGN7m5(), bankMTPostPaymentActivity.j22Ow9vN().xaBTL6e(), bankMTPostPaymentActivity.j22Ow9vN().jcL6PiUV()));
            } catch (Exception e10) {
                if (e10.getMessage() == null) {
                    e10.getLocalizedMessage();
                }
                Context contextZPJpxWz = com.paytmbank.bankmt.NUIvmoc.zPJpxWz();
                if (contextZPJpxWz != null && (bankMTInterfaceEszJ2B0a = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a()) != null) {
                    bankMTInterfaceEszJ2B0a.sendHawkeyeCustomMessage(contextZPJpxWz, "pps_failed_txn_ptc_parsing_error", "BankMTPostPaymentActivity", "error:" + e10 + " model: " + bankMTPostPaymentActivity.j22Ow9vN().hOufK(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                }
            }
            P2PTxnInfo txnInfo = bankMTPostPaymentActivity.utI2b6().getTxnInfo();
            String respCode2 = txnInfo != null ? txnInfo.getRespCode() : null;
            strJ = bankMTPostPaymentActivity.utI2b6().j();
            respCode = respCode2;
        } else {
            try {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModelP5ixf7A = bankMTPostPaymentActivity.j22Ow9vN().p5ixf7A(S104V.FAILED);
                bankMTPostPaymentActivity.rVVCuD().updatePollingTimerStatus(BankPPSTimerAndProgressState.BankPPSTimerFinished.INSTANCE);
                bankMTPostPaymentActivity.rVVCuD().updateUiData(bankPPSPostTransactionUIDataModelP5ixf7A);
            } catch (Exception e11) {
                if (e11.getMessage() == null) {
                    e11.getLocalizedMessage();
                }
                Context contextZPJpxWz2 = com.paytmbank.bankmt.NUIvmoc.zPJpxWz();
                if (contextZPJpxWz2 != null && (bankMTInterfaceEszJ2B0a2 = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a()) != null) {
                    bankMTInterfaceEszJ2B0a2.sendHawkeyeCustomMessage(contextZPJpxWz2, "pps_failed_txn_bff_parsing_error", "BankMTPostPaymentActivity", "error:" + e11 + " bffModel: " + bankMTPostPaymentActivity.tsE7SX(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                }
            }
            PPSTransactionResponse pPSTransactionResponseTsE7SX2 = bankMTPostPaymentActivity.tsE7SX();
            respCode = (pPSTransactionResponseTsE7SX2 == null || (txnDetails = pPSTransactionResponseTsE7SX2.getTxnDetails()) == null) ? null : txnDetails.getRespCode();
            PPSTransactionResponse pPSTransactionResponseTsE7SX3 = bankMTPostPaymentActivity.tsE7SX();
            if (pPSTransactionResponseTsE7SX3 != null) {
                strJ = pPSTransactionResponseTsE7SX3.i();
            }
        }
        if (respCode == null) {
            respCode = "";
        }
        if (strJ == null) {
            strJ = "";
        }
        bankMTPostPaymentActivity.xnFvJEz(respCode, strJ, "FAILURE");
        bankMTPostPaymentActivity.fUgw8K();
        return Unit.INSTANCE;
    }

    public static final Unit nimiGA(BankMTPostPaymentActivity bankMTPostPaymentActivity, Boolean bool) {
        BankMTInterface bankMTInterfaceEszJ2B0a;
        BankMTInterface bankMTInterfaceEszJ2B0a2;
        TxnDetails txnDetails;
        PPSTransactionResponse pPSTransactionResponseTsE7SX = bankMTPostPaymentActivity.tsE7SX();
        String txnStatus = (pPSTransactionResponseTsE7SX == null || (txnDetails = pPSTransactionResponseTsE7SX.getTxnDetails()) == null) ? null : txnDetails.getTxnStatus();
        if ((bankMTPostPaymentActivity.tsE7SX() == null || !Intrinsics.areEqual(txnStatus, "SUCCESS")) && !Intrinsics.areEqual(txnStatus, "TXN_SUCCESS")) {
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD = bankMTPostPaymentActivity.rVVCuD();
            Long lKwniG = bankMTPostPaymentActivity.j22Ow9vN().kwniG();
            bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD.updateTxnStartTime(lKwniG != null ? lKwniG.longValue() : System.currentTimeMillis());
            try {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModelFxjjp3L = bankMTPostPaymentActivity.j22Ow9vN().fxjjp3L(S104V.PROCESSING);
                bankMTPostPaymentActivity.rVVCuD().updatePollingTimerStatus(BankPPSTimerAndProgressState.BankPPSTimerFinished.INSTANCE);
                BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD2 = bankMTPostPaymentActivity.rVVCuD();
                MY3jR mY3jR = MY3jR.eszJ2B0a;
                bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD2.updateUiData(mY3jR.yxejkub(bankPPSPostTransactionUIDataModelFxjjp3L, bankMTPostPaymentActivity.j22Ow9vN().kYt7w(), bankMTPostPaymentActivity.j22Ow9vN().eGN7m5(), mY3jR.rjljd6i(p497q7.Lx1jI.ueK9oLv(bankMTPostPaymentActivity), p497q7.Lx1jI.jQ1un5PA(bankMTPostPaymentActivity)), bankMTPostPaymentActivity.j22Ow9vN().xaBTL6e(), bankMTPostPaymentActivity.j22Ow9vN().jcL6PiUV()));
                bankMTPostPaymentActivity.i2VlO(bankPPSPostTransactionUIDataModelFxjjp3L);
                Unit unit = Unit.INSTANCE;
            } catch (Exception e10) {
                if (e10.getMessage() == null) {
                    e10.getLocalizedMessage();
                }
                Context contextZPJpxWz = com.paytmbank.bankmt.NUIvmoc.zPJpxWz();
                if (contextZPJpxWz != null && (bankMTInterfaceEszJ2B0a = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a()) != null) {
                    bankMTInterfaceEszJ2B0a.sendHawkeyeCustomMessage(contextZPJpxWz, "pps_success_txn_ptc_parsing_error", "BankMTPostPaymentActivity", "error:" + e10 + " model: " + bankMTPostPaymentActivity.j22Ow9vN().hOufK(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        } else {
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD3 = bankMTPostPaymentActivity.rVVCuD();
            Long lKwniG2 = bankMTPostPaymentActivity.j22Ow9vN().kwniG();
            bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD3.updateTxnStartTime(lKwniG2 != null ? lKwniG2.longValue() : System.currentTimeMillis());
            try {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModelP5ixf7A = bankMTPostPaymentActivity.j22Ow9vN().p5ixf7A(S104V.PROCESSING);
                bankMTPostPaymentActivity.rVVCuD().updatePollingTimerStatus(BankPPSTimerAndProgressState.BankPPSTimerFinished.INSTANCE);
                bankMTPostPaymentActivity.rVVCuD().updateUiData(bankPPSPostTransactionUIDataModelP5ixf7A);
                Unit unit3 = Unit.INSTANCE;
            } catch (Exception e11) {
                if (e11.getMessage() == null) {
                    e11.getLocalizedMessage();
                }
                Context contextZPJpxWz2 = com.paytmbank.bankmt.NUIvmoc.zPJpxWz();
                if (contextZPJpxWz2 != null && (bankMTInterfaceEszJ2B0a2 = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a()) != null) {
                    bankMTInterfaceEszJ2B0a2.sendHawkeyeCustomMessage(contextZPJpxWz2, "pps_success_txn_bff_parsing_error", "BankMTPostPaymentActivity", "error:" + e11 + " bffModel: " + bankMTPostPaymentActivity.tsE7SX(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                    Unit unit4 = Unit.INSTANCE;
                }
            }
        }
        bankMTPostPaymentActivity.xnFvJEz("", "", "SUCCESS");
        bankMTPostPaymentActivity.fUgw8K();
        return Unit.INSTANCE;
    }

    public static final void pJRO5(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
        bankMTPostPaymentActivity.setResult(-1, new Intent());
        bankMTPostPaymentActivity.finish();
    }

    public static final void pLwVUFgf(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
        bankMTPostPaymentActivity.setResult(-1, new Intent());
        bankMTPostPaymentActivity.finish();
    }

    public static final Map rIHX3(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
        return MY3jR.eszJ2B0a.n84TFkA9(bankMTPostPaymentActivity.adaptiveBrightnessThresholds);
    }

    public static final SensorManager rpQQ1bZ(BankMTPostPaymentActivity bankMTPostPaymentActivity) {
        Object systemService = bankMTPostPaymentActivity.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        return (SensorManager) systemService;
    }

    public static final AfGFIA sRtu3PUY() {
        return new AfGFIA();
    }

    public static final void xINpNt2d(BankMTPostPaymentActivity bankMTPostPaymentActivity, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (StringsKt.isBlank(it2)) {
            bankMTPostPaymentActivity.rVVCuD().changeBalanceState(BankPPSBalanceState.EmptyStateBankPPS.INSTANCE);
            return;
        }
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD = bankMTPostPaymentActivity.rVVCuD();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = bankMTPostPaymentActivity.getString(Kuh1mAB7.bank_mt_available_balance_html);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{p497q7.Lx1jI.asrpyB(it2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        int i10 = bankMTPostPaymentActivity.index;
        bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD.changeBalanceState(new BankPPSBalanceState.ShowBankPPSBalance(str, i10 != -1 ? i10 : 1));
    }

    public static final Unit ytgMq(BankMTPostPaymentActivity bankMTPostPaymentActivity, Boolean bool) {
        BankMTInterface bankMTInterfaceEszJ2B0a;
        String respCode;
        TxnDetails txnDetails;
        BankMTInterface bankMTInterfaceEszJ2B0a2;
        String strI = null;
        if (bankMTPostPaymentActivity.tsE7SX() != null) {
            try {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModelP5ixf7A = bankMTPostPaymentActivity.j22Ow9vN().p5ixf7A(S104V.PENDING);
                bankMTPostPaymentActivity.rVVCuD().updatePollingTimerStatus(BankPPSTimerAndProgressState.BankPPSTimerFinished.INSTANCE);
                bankMTPostPaymentActivity.rVVCuD().updateUiData(bankPPSPostTransactionUIDataModelP5ixf7A);
            } catch (Exception e10) {
                if (e10.getMessage() == null) {
                    e10.getLocalizedMessage();
                }
                Context contextZPJpxWz = com.paytmbank.bankmt.NUIvmoc.zPJpxWz();
                if (contextZPJpxWz != null && (bankMTInterfaceEszJ2B0a = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a()) != null) {
                    bankMTInterfaceEszJ2B0a.sendHawkeyeCustomMessage(contextZPJpxWz, "pps_pending_txn_bff_parsing_error", "BankMTPostPaymentActivity", "error:" + e10 + " bffModel: " + bankMTPostPaymentActivity.tsE7SX(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                }
            }
            PPSTransactionResponse pPSTransactionResponseTsE7SX = bankMTPostPaymentActivity.tsE7SX();
            respCode = (pPSTransactionResponseTsE7SX == null || (txnDetails = pPSTransactionResponseTsE7SX.getTxnDetails()) == null) ? null : txnDetails.getRespCode();
            PPSTransactionResponse pPSTransactionResponseTsE7SX2 = bankMTPostPaymentActivity.tsE7SX();
            if (pPSTransactionResponseTsE7SX2 != null) {
                strI = pPSTransactionResponseTsE7SX2.i();
            }
        } else {
            try {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModelFxjjp3L = bankMTPostPaymentActivity.j22Ow9vN().fxjjp3L(S104V.PENDING);
                bankMTPostPaymentActivity.rVVCuD().updatePollingTimerStatus(BankPPSTimerAndProgressState.BankPPSTimerFinished.INSTANCE);
                bankMTPostPaymentActivity.rVVCuD().updateUiData(MY3jR.eszJ2B0a.eLbhX59K(bankPPSPostTransactionUIDataModelFxjjp3L, bankMTPostPaymentActivity.j22Ow9vN().kYt7w(), bankMTPostPaymentActivity.j22Ow9vN().eGN7m5(), bankMTPostPaymentActivity.j22Ow9vN().xaBTL6e(), bankMTPostPaymentActivity.j22Ow9vN().jcL6PiUV()));
            } catch (Exception e11) {
                if (e11.getMessage() == null) {
                    e11.getLocalizedMessage();
                }
                Context contextZPJpxWz2 = com.paytmbank.bankmt.NUIvmoc.zPJpxWz();
                if (contextZPJpxWz2 != null && (bankMTInterfaceEszJ2B0a2 = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a()) != null) {
                    bankMTInterfaceEszJ2B0a2.sendHawkeyeCustomMessage(contextZPJpxWz2, "pps_pending_txn_ptc_parsing_error", "BankMTPostPaymentActivity", "error:" + e11 + " model: " + bankMTPostPaymentActivity.j22Ow9vN().hOufK(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                }
            }
            P2PTxnInfo txnInfo = bankMTPostPaymentActivity.utI2b6().getTxnInfo();
            String respCode2 = txnInfo != null ? txnInfo.getRespCode() : null;
            strI = bankMTPostPaymentActivity.utI2b6().j();
            respCode = respCode2;
        }
        if (respCode == null) {
            respCode = "";
        }
        if (strI == null) {
            strI = "";
        }
        bankMTPostPaymentActivity.xnFvJEz(respCode, strI, "PENDING");
        bankMTPostPaymentActivity.fUgw8K();
        return Unit.INSTANCE;
    }

    public final void a(int state) {
        BankMTInterface bankMTInterfaceEszJ2B0a;
        String respCode;
        BankMTInterface bankMTInterfaceEszJ2B0a2;
        TxnDetails txnDetails;
        BankMTInterface bankMTInterfaceEszJ2B0a3;
        BankMTInterface bankMTInterfaceEszJ2B0a4;
        if (state == MY3jR.EnumC1263MY3jR.NO_LOADER.b()) {
            if (tsE7SX() != null) {
                try {
                    this.ppsDataModel = j22Ow9vN().p5ixf7A(S104V.PROCESSING);
                } catch (Exception e10) {
                    if (e10.getMessage() == null) {
                        e10.getLocalizedMessage();
                    }
                    Context contextZPJpxWz = com.paytmbank.bankmt.NUIvmoc.zPJpxWz();
                    if (contextZPJpxWz != null && (bankMTInterfaceEszJ2B0a3 = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a()) != null) {
                        bankMTInterfaceEszJ2B0a3.sendHawkeyeCustomMessage(contextZPJpxWz, "pps_processing_no_loader_parsing_error", "BankMTPostPaymentActivity", "error:" + e10 + " bffModel: " + tsE7SX(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                    }
                }
            } else {
                try {
                    this.ppsDataModel = j22Ow9vN().fxjjp3L(S104V.PROCESSING);
                    Unit unit = Unit.INSTANCE;
                } catch (Exception e11) {
                    if (e11.getMessage() == null) {
                        e11.getLocalizedMessage();
                    }
                    Context contextZPJpxWz2 = com.paytmbank.bankmt.NUIvmoc.zPJpxWz();
                    if (contextZPJpxWz2 != null && (bankMTInterfaceEszJ2B0a4 = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a()) != null) {
                        bankMTInterfaceEszJ2B0a4.sendHawkeyeCustomMessage(contextZPJpxWz2, "pps_processing_no_loader_parsing_error", "BankMTPostPaymentActivity", "error:" + e11 + " model: " + j22Ow9vN().hOufK(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            }
            BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.ppsDataModel;
            if (bankPPSPostTransactionUIDataModel != null) {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModelCopy$default = BankPPSPostTransactionUIDataModel.copy$default(bankPPSPostTransactionUIDataModel, null, null, null, null, null, null, FjpcyPCD.eszJ2B0a.zDWsfFRp(j22Ow9vN().kYt7w()), null, Integer.valueOf(S9Hj6Bxi.bank_pps_ic_wallet_pps), null, null, null, null, false, null, null, null, null, null, false, null, null, null, null, null, null, null, null, false, null, null, false, 0.0f, false, null, null, null, -321, 31, null);
                if (this.ppsDataModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ppsDataModel");
                }
                rVVCuD().updateUiData(bankPPSPostTransactionUIDataModelCopy$default);
                return;
            }
            return;
        }
        if (state == MY3jR.EnumC1263MY3jR.CLOCK_LOADER.b()) {
            rVVCuD().updatePollingTimerStatus(BankPPSTimerAndProgressState.BankPPSTimerStarted.INSTANCE);
            return;
        }
        if (state == MY3jR.EnumC1263MY3jR.ICON_LOADER.b()) {
            rVVCuD().updatePollingTimerStatus(BankPPSTimerAndProgressState.PendingProgressBarStateBankPPS.INSTANCE);
            String strJ = null;
            if (tsE7SX() != null) {
                rVVCuD().updatePollingTimerStatus(BankPPSTimerAndProgressState.BankPPSTimerFinished.INSTANCE);
                try {
                    this.ppsDataModel = j22Ow9vN().p5ixf7A(S104V.DEEMED);
                } catch (Exception e12) {
                    if (e12.getMessage() == null) {
                        e12.getLocalizedMessage();
                    }
                    Context contextZPJpxWz3 = com.paytmbank.bankmt.NUIvmoc.zPJpxWz();
                    if (contextZPJpxWz3 != null && (bankMTInterfaceEszJ2B0a2 = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a()) != null) {
                        bankMTInterfaceEszJ2B0a2.sendHawkeyeCustomMessage(contextZPJpxWz3, "pps_processing_icon_loader_bff_parsing_error", "BankMTPostPaymentActivity", "error:" + e12 + " bffModel: " + tsE7SX(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                    }
                }
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.ppsDataModel;
                if (bankPPSPostTransactionUIDataModel2 != null) {
                    rVVCuD().updateUiData(bankPPSPostTransactionUIDataModel2);
                }
                PPSTransactionResponse pPSTransactionResponseTsE7SX = tsE7SX();
                respCode = (pPSTransactionResponseTsE7SX == null || (txnDetails = pPSTransactionResponseTsE7SX.getTxnDetails()) == null) ? null : txnDetails.getRespCode();
                PPSTransactionResponse pPSTransactionResponseTsE7SX2 = tsE7SX();
                if (pPSTransactionResponseTsE7SX2 != null) {
                    strJ = pPSTransactionResponseTsE7SX2.i();
                }
            } else {
                try {
                    this.ppsDataModel = j22Ow9vN().fxjjp3L(S104V.DEEMED);
                } catch (Exception e13) {
                    if (e13.getMessage() == null) {
                        e13.getLocalizedMessage();
                    }
                    Context contextZPJpxWz4 = com.paytmbank.bankmt.NUIvmoc.zPJpxWz();
                    if (contextZPJpxWz4 != null && (bankMTInterfaceEszJ2B0a = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a()) != null) {
                        bankMTInterfaceEszJ2B0a.sendHawkeyeCustomMessage(contextZPJpxWz4, "pps_processing_no_loader_ptc_parsing_error", "BankMTPostPaymentActivity", "error:" + e13 + " model: " + j22Ow9vN().hOufK(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                    }
                }
                P2PTxnInfo txnInfo = utI2b6().getTxnInfo();
                String respCode2 = txnInfo != null ? txnInfo.getRespCode() : null;
                strJ = utI2b6().j();
                respCode = respCode2;
            }
            if (respCode == null) {
                respCode = "";
            }
            if (strJ == null) {
                strJ = "";
            }
            xnFvJEz(respCode, strJ, "DEEMED");
        }
    }

    public final RNKsLmd b1ifR025() {
        return new RNKsLmd() { // from class: W7.AAnYcst
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) {
                BankMTPostPaymentActivity.xINpNt2d(this.njNibPNp, (String) obj);
            }
        };
    }

    public final void c() {
        p497q7.Lx1jI.eGN7m5(this);
    }

    public final void d() {
        BankMTInterface bankMTInterfaceEszJ2B0a = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a();
        String str = "paytmpb://mini-app?aId=5bdde7c737ee423b98beb769b281df5e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXJhbXMiOiI/ZmVhdHVyZXR5cGU9Y29tbW9uX21pbmkmb3Blbl9zY3JlZW49Y3N0X2Zsb3cifQ==&verticalId=2";
        String stringFromGTM = bankMTInterfaceEszJ2B0a != null ? bankMTInterfaceEszJ2B0a.getStringFromGTM("bank_mt_key_p2p_helpContactUs_v2", "paytmpb://mini-app?aId=5bdde7c737ee423b98beb769b281df5e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXJhbXMiOiI/ZmVhdHVyZXR5cGU9Y29tbW9uX21pbmkmb3Blbl9zY3JlZW49Y3N0X2Zsb3cifQ==&verticalId=2") : null;
        if (stringFromGTM != null && stringFromGTM.length() != 0) {
            str = stringFromGTM;
        }
        BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
        if (mTCommunicator != null) {
            mTCommunicator.handleDeepLink(vzUOf(), str, new Bundle());
        }
    }

    public final Map dUMDR3() {
        return (Map) this.brightnessThresholdMap.getValue();
    }

    public final void e() {
        if (tsE7SX() == null) {
            FjpcyPCD.eszJ2B0a.rjljd6i(this, utI2b6().i());
            String strI = utI2b6().i();
            if (strI == null || strI.length() == 0) {
                com.paytmbank.bankmt.NUIvmoc.oZ7qYn(this, getString(Kuh1mAB7.bank_mt_transaction_id_copied));
                return;
            } else {
                com.paytmbank.bankmt.NUIvmoc.oZ7qYn(this, getString(Kuh1mAB7.bank_mt_order_id_copied));
                return;
            }
        }
        FjpcyPCD fjpcyPCD = FjpcyPCD.eszJ2B0a;
        PPSTransactionResponse pPSTransactionResponseTsE7SX = tsE7SX();
        fjpcyPCD.rjljd6i(this, pPSTransactionResponseTsE7SX != null ? pPSTransactionResponseTsE7SX.h() : null);
        String strI2 = utI2b6().i();
        if (strI2 == null || strI2.length() == 0) {
            com.paytmbank.bankmt.NUIvmoc.oZ7qYn(this, getString(Kuh1mAB7.bank_mt_transaction_id_copied));
        } else {
            com.paytmbank.bankmt.NUIvmoc.oZ7qYn(this, getString(Kuh1mAB7.bank_mt_order_id_copied));
        }
    }

    public final void egsKh() {
        PPSTransactionResponse pPSTransactionResponseTsE7SX;
        if (tsE7SX() != null) {
            PPSTransactionResponse pPSTransactionResponseTsE7SX2 = tsE7SX();
            if ((pPSTransactionResponseTsE7SX2 == null || !pPSTransactionResponseTsE7SX2.getIsFromMobileNumber()) && ((pPSTransactionResponseTsE7SX = tsE7SX()) == null || !pPSTransactionResponseTsE7SX.getIsOnlyMidFlow())) {
                MY3jR mY3jR = MY3jR.eszJ2B0a;
                PPSTransactionResponse pPSTransactionResponseTsE7SX3 = tsE7SX();
                String scanResult = pPSTransactionResponseTsE7SX3 != null ? pPSTransactionResponseTsE7SX3.getScanResult() : null;
                PPSTransactionResponse pPSTransactionResponseTsE7SX4 = tsE7SX();
                mY3jR.uTIfLNK0(this, scanResult, pPSTransactionResponseTsE7SX4 != null ? pPSTransactionResponseTsE7SX4.getIsUpiInstant() : false);
            } else {
                MY3jR mY3jR2 = MY3jR.eszJ2B0a;
                PPSTransactionResponse pPSTransactionResponseTsE7SX5 = tsE7SX();
                String strC = pPSTransactionResponseTsE7SX5 != null ? pPSTransactionResponseTsE7SX5.c() : null;
                PPSTransactionResponse pPSTransactionResponseTsE7SX6 = tsE7SX();
                String strD = pPSTransactionResponseTsE7SX6 != null ? pPSTransactionResponseTsE7SX6.d() : null;
                PPSTransactionResponse pPSTransactionResponseTsE7SX7 = tsE7SX();
                mY3jR2.jAM6dcNA(this, strC, strD, pPSTransactionResponseTsE7SX7 != null ? pPSTransactionResponseTsE7SX7.getMerchantLogo() : null);
            }
        } else {
            MY3jR.eszJ2B0a.qLLw0g(this, utI2b6());
        }
        finish();
    }

    public final void f4bPf() {
        PPSTransactionResponse pPSTransactionResponseTsE7SX;
        if (tsE7SX() != null) {
            PPSTransactionResponse pPSTransactionResponseTsE7SX2 = tsE7SX();
            if ((pPSTransactionResponseTsE7SX2 == null || !pPSTransactionResponseTsE7SX2.getIsFromMobileNumber()) && ((pPSTransactionResponseTsE7SX = tsE7SX()) == null || !pPSTransactionResponseTsE7SX.getIsOnlyMidFlow())) {
                MY3jR mY3jR = MY3jR.eszJ2B0a;
                PPSTransactionResponse pPSTransactionResponseTsE7SX3 = tsE7SX();
                String scanResult = pPSTransactionResponseTsE7SX3 != null ? pPSTransactionResponseTsE7SX3.getScanResult() : null;
                PPSTransactionResponse pPSTransactionResponseTsE7SX4 = tsE7SX();
                String comment = pPSTransactionResponseTsE7SX4 != null ? pPSTransactionResponseTsE7SX4.getComment() : null;
                PPSTransactionResponse pPSTransactionResponseTsE7SX5 = tsE7SX();
                mY3jR.q1ORKN(this, scanResult, comment, pPSTransactionResponseTsE7SX5 != null ? pPSTransactionResponseTsE7SX5.getAmount() : null);
            } else {
                MY3jR mY3jR2 = MY3jR.eszJ2B0a;
                PPSTransactionResponse pPSTransactionResponseTsE7SX6 = tsE7SX();
                String strC = pPSTransactionResponseTsE7SX6 != null ? pPSTransactionResponseTsE7SX6.c() : null;
                PPSTransactionResponse pPSTransactionResponseTsE7SX7 = tsE7SX();
                String strD = pPSTransactionResponseTsE7SX7 != null ? pPSTransactionResponseTsE7SX7.d() : null;
                PPSTransactionResponse pPSTransactionResponseTsE7SX8 = tsE7SX();
                mY3jR2.jAM6dcNA(this, strC, strD, pPSTransactionResponseTsE7SX8 != null ? pPSTransactionResponseTsE7SX8.getMerchantLogo() : null);
            }
        } else if (utI2b6().getIsFromMobileNumber() || utI2b6().getIsOnlyMidFlow()) {
            MY3jR.eszJ2B0a.jAM6dcNA(this, utI2b6().d(), utI2b6().e(), utI2b6().getMerchantLogo());
        } else {
            MY3jR.eszJ2B0a.q1ORKN(this, utI2b6().getScanResult(), utI2b6().getComment(), utI2b6().getAmount());
        }
        finish();
    }

    public final void fUgw8K() {
        if (tsE7SX() == null) {
            if (utI2b6().getIsFromAppEvoke()) {
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: W7.LNd998w
                    @Override // java.lang.Runnable
                    public final void run() {
                        BankMTPostPaymentActivity.pJRO5(this.njNibPNp);
                    }
                }, 2000L);
            }
        } else {
            PPSTransactionResponse pPSTransactionResponseTsE7SX = tsE7SX();
            if (pPSTransactionResponseTsE7SX == null || !pPSTransactionResponseTsE7SX.getIsFromAppEvoke()) {
                return;
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: W7.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    BankMTPostPaymentActivity.pLwVUFgf(this.njNibPNp);
                }
            }, 2000L);
        }
    }

    public final AfGFIA gWHlGdCk() {
        return (AfGFIA) this.brightnessLiveData.getValue();
    }

    public final void i2VlO(BankPPSPostTransactionUIDataModel data) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new RFQ3AA8(data, null), 3, null);
    }

    public final b1 j22Ow9vN() {
        return (b1) this.viewModel.getValue();
    }

    public final void jLPNJQ() {
        Boolean bool = this.isAdaptiveBrightnessFeatureEnabled;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            if (!qOG2riO() || Intrinsics.areEqual(this.shouldOverrideAdaptiveBrightness, bool2)) {
                Object systemService = getSystemService("batterymanager");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
                int intProperty = ((BatteryManager) systemService).getIntProperty(4);
                Integer num = this.batteryThreshold;
                if (num == null || intProperty <= num.intValue()) {
                    return;
                }
                this.defaultBrightness = MY3jR.eszJ2B0a.eszJ2B0a(this);
                xDFeab8G().osx7Pl0E(this.defaultBrightness);
                t6vEnjR().registerListener(this, lMYBjm1Z(), 2, 1000000);
                getLifecycle().eszJ2B0a(xDFeab8G());
            }
        }
    }

    public final Sensor lMYBjm1Z() {
        return (Sensor) this.sensor.getValue();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        BankPPSPostTxnAnalyticsDataModel analyticsDataModel;
        String labelPaymentMode;
        BankPPSPostTxnAnalyticsDataModel analyticsDataModel2;
        String labelPaymentMode2;
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            rVVCuD().setActivityRecreated(true);
        }
        try {
            p497q7.Lx1jI.pYrsb(this, q7.Lx1jI.AAnYcst.Allowed);
            SvaBAkIt svaBAkItAXYSYCVY = SvaBAkIt.aXYSYCVY(getLayoutInflater());
            this.binding = svaBAkItAXYSYCVY;
            if (svaBAkItAXYSYCVY == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                svaBAkItAXYSYCVY = null;
            }
            setContentView(svaBAkItAXYSYCVY.getRoot());
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.uTIfLNK0();
            }
            a();
            v5dmPkk();
            s();
            wF4dOnYr();
            if (p497q7.Lx1jI.eGN7m5(this)) {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.ppsDataModel;
                if (bankPPSPostTransactionUIDataModel != null && (analyticsDataModel = bankPPSPostTransactionUIDataModel.getAnalyticsDataModel()) != null && (labelPaymentMode = analyticsDataModel.getLabelPaymentMode()) != null) {
                    this.payMode = labelPaymentMode;
                }
            } else {
                BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel2 = this.ppsDataModel;
                if (bankPPSPostTransactionUIDataModel2 != null && (analyticsDataModel2 = bankPPSPostTransactionUIDataModel2.getAnalyticsDataModel()) != null && (labelPaymentMode2 = analyticsDataModel2.getLabelPaymentMode()) != null) {
                    this.payMode = labelPaymentMode2;
                }
            }
            getOnBackPressedDispatcher().rjljd6i(this, new Bv3FS());
        } catch (Exception e10) {
            Log.getStackTraceString(e10);
            finish();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        x1WJE9FH();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        jLPNJQ();
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        if (event != null) {
            float f10 = event.values[0];
            if (this.minLuminanceDelta == null || Math.abs(f10 - this.lastUpdatedLuminance) < this.minLuminanceDelta.intValue()) {
                return;
            }
            List listSortedDescending = CollectionsKt.sortedDescending(dUMDR3().keySet());
            Iterator it2 = listSortedDescending.iterator();
            while (it2.hasNext()) {
                int iIntValue = ((Number) it2.next()).intValue();
                if (f10 > iIntValue) {
                    Integer num = (Integer) dUMDR3().get(Integer.valueOf(iIntValue));
                    Float fValueOf = num != null ? Float.valueOf(num.intValue() / 100) : null;
                    if (fValueOf != null && fValueOf.floatValue() > this.defaultBrightness) {
                        this.lastUpdatedLuminance = f10;
                        gWHlGdCk().setValue(fValueOf);
                        return;
                    }
                }
            }
            if (f10 >= ((Number) CollectionsKt.last(listSortedDescending)).intValue() || this.lastUpdatedLuminance <= ((Number) CollectionsKt.last(listSortedDescending)).intValue()) {
                return;
            }
            this.lastUpdatedLuminance = f10;
            gWHlGdCk().setValue(Float.valueOf(this.defaultBrightness));
        }
    }

    public final boolean qOG2riO() {
        return ((Boolean) this.isAdaptiveBrightnessOn.getValue()).booleanValue();
    }

    public final BankPPSPostTxnEventSharedViewModelBankPPS rVVCuD() {
        return (BankPPSPostTxnEventSharedViewModelBankPPS) this.eventViewModel.getValue();
    }

    public final void s() {
        b1 b1VarJ22Ow9vN = j22Ow9vN();
        b1VarJ22Ow9vN.dQccS3().observe(this, b1ifR025());
        b1VarJ22Ow9vN.rJZoEBN().observe(this, new VVpVRy(new Function1() { // from class: W7.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BankMTPostPaymentActivity.ldrPnFf5(this.njNibPNp, (Integer) obj);
            }
        }));
        b1VarJ22Ow9vN.gUh8W().observe(this, new VVpVRy(new Function1() { // from class: W7.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BankMTPostPaymentActivity.nimiGA(this.njNibPNp, (Boolean) obj);
            }
        }));
        b1VarJ22Ow9vN.nTsRtF9().observe(this, new VVpVRy(new Function1() { // from class: W7.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BankMTPostPaymentActivity.ytgMq(this.njNibPNp, (Boolean) obj);
            }
        }));
        b1VarJ22Ow9vN.lJEvO().observe(this, new VVpVRy(new Function1() { // from class: W7.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BankMTPostPaymentActivity.nhkrxQ(this.njNibPNp, (Boolean) obj);
            }
        }));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new LNd998w(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new N1vNRFSd(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new XbU7b(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new W7Cnq5(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new GU39Hcg(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new HicDZW(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new JQAVH(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(IMpOqqn.eszJ2B0a(this), null, null, new Lx1jI(null), 3, null);
    }

    public final SensorManager t6vEnjR() {
        return (SensorManager) this.sensorManager.getValue();
    }

    public final PPSTransactionResponse tsE7SX() {
        return j22Ow9vN().lRish();
    }

    public final P2PPostPaymentDataModel utI2b6() {
        return j22Ow9vN().hOufK();
    }

    public final void v5dmPkk() throws JSONException {
        j22Ow9vN().lLajV96G(getIntent());
        BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD = rVVCuD();
        Intent intent = getIntent();
        bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD.updateSuccessAnimationPlayTime(intent != null ? intent.getLongExtra(ScanNPayPaymentsConstants.SUCCESS_ANIMATION_PLAY_TIME, 0L) : 0L);
    }

    public final void vuQglJb() {
        P2PPostPaymentDataModel p2PPostPaymentDataModelUtI2b6 = utI2b6();
        if (j22Ow9vN().mtvoSHYx()) {
            finish();
            return;
        }
        if (p2PPostPaymentDataModelUtI2b6.getIsFromAppEvoke()) {
            setResult(-1, new Intent());
            finish();
        } else {
            BankMTInterface mTCommunicator = MTCommManager.getMTCommunicator();
            if (mTCommunicator != null) {
                mTCommunicator.handleDeepLink(vzUOf(), "paytmmp://cash_wallet?featuretype=add_money&tab=wallet", new Bundle());
            }
            finish();
        }
    }

    public final void wF4dOnYr() {
        BankMTInterface bankMTInterfaceEszJ2B0a;
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModelYxejkub;
        BankMTInterface bankMTInterfaceEszJ2B0a2;
        if (tsE7SX() != null) {
            try {
                this.ppsDataModel = j22Ow9vN().p5ixf7A(S104V.PROCESSING);
            } catch (Exception e10) {
                if (e10.getMessage() == null) {
                    e10.getLocalizedMessage();
                }
                Context contextZPJpxWz = com.paytmbank.bankmt.NUIvmoc.zPJpxWz();
                if (contextZPJpxWz != null && (bankMTInterfaceEszJ2B0a = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a()) != null) {
                    bankMTInterfaceEszJ2B0a.sendHawkeyeCustomMessage(contextZPJpxWz, "pps_inflate_ui_bff_parsing_error", "BankMTPostPaymentActivity", "error: " + e10 + " bffModel: " + tsE7SX(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                }
            }
        } else {
            try {
                this.ppsDataModel = j22Ow9vN().fxjjp3L(S104V.PROCESSING);
                Unit unit = Unit.INSTANCE;
            } catch (Exception e11) {
                if (e11.getMessage() == null) {
                    e11.getLocalizedMessage();
                }
                Context contextZPJpxWz2 = com.paytmbank.bankmt.NUIvmoc.zPJpxWz();
                if (contextZPJpxWz2 != null && (bankMTInterfaceEszJ2B0a2 = com.paytmbank.bankmt.NUIvmoc.eszJ2B0a()) != null) {
                    bankMTInterfaceEszJ2B0a2.sendHawkeyeCustomMessage(contextZPJpxWz2, "pps_inflate_ui_ptc_parsing_error", "BankMTPostPaymentActivity", "error: " + e11 + " model: " + j22Ow9vN().hOufK(), PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER);
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
        BankPPSPostTransactionUIDataModel bankPPSPostTransactionUIDataModel = this.ppsDataModel;
        if (bankPPSPostTransactionUIDataModel != null) {
            int i10 = AAnYcst.eszJ2B0a[bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus().ordinal()];
            if (i10 == 1) {
                MY3jR mY3jR = MY3jR.eszJ2B0a;
                bankPPSPostTransactionUIDataModelYxejkub = mY3jR.yxejkub(bankPPSPostTransactionUIDataModel, j22Ow9vN().kYt7w(), j22Ow9vN().eGN7m5(), mY3jR.rjljd6i(p497q7.Lx1jI.ueK9oLv(this), p497q7.Lx1jI.jQ1un5PA(this)), j22Ow9vN().xaBTL6e(), j22Ow9vN().jcL6PiUV());
            } else if (i10 != 2) {
                bankPPSPostTransactionUIDataModelYxejkub = i10 != 3 ? MY3jR.eszJ2B0a.eLbhX59K(bankPPSPostTransactionUIDataModel, j22Ow9vN().kYt7w(), j22Ow9vN().eGN7m5(), j22Ow9vN().xaBTL6e(), j22Ow9vN().jcL6PiUV()) : MY3jR.eszJ2B0a.eLbhX59K(bankPPSPostTransactionUIDataModel, j22Ow9vN().kYt7w(), j22Ow9vN().eGN7m5(), j22Ow9vN().xaBTL6e(), j22Ow9vN().jcL6PiUV());
            } else {
                bankPPSPostTransactionUIDataModelYxejkub = MY3jR.eszJ2B0a.zDWsfFRp(bankPPSPostTransactionUIDataModel, j22Ow9vN().kYt7w(), j22Ow9vN().eeGvX4e(), j22Ow9vN().eGN7m5(), j22Ow9vN().xaBTL6e(), j22Ow9vN().jcL6PiUV());
            }
            rVVCuD().updateUiData(bankPPSPostTransactionUIDataModelYxejkub);
            BankMTPpsUtils bankMTPpsUtils = BankMTPpsUtils.INSTANCE;
            bankMTPpsUtils.loadPostTxnFragment(this, com.paytmbank.bankmt.CWlPQz9u.fragmentContainerView, BankMTPpsConstants.BANK_PPS_FRAGMENT_TAG, getSupportFragmentManager());
            BankPPSPostTxnEventSharedViewModelBankPPS bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD = rVVCuD();
            if (bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD != null) {
                bankPPSPostTxnEventSharedViewModelBankPPSRVVCuD.updateShareReceiptData(new BankPPSShareReceipt(p497q7.Lx1jI.ueK9oLv(this), p497q7.Lx1jI.jQ1un5PA(this), "", "Paytm Payments Bank Wallet", "", "", " ", "", "", false, j22Ow9vN().kYt7w()));
            }
            if (bankPPSPostTransactionUIDataModel.getBankPPSTxnStatus() != BankPPSTxnStatus.FAILURE || tsE7SX() == null || bankPPSPostTransactionUIDataModel.getBankPPSTxnMeta() == null) {
                return;
            }
            bankMTPpsUtils.loadBottomSheetFragment(bankPPSPostTransactionUIDataModel, BankPPSMinimalisticBottomSheetDialogFragment.TAG, bankMTPpsUtils.getDateFromMiliSeconds(Long.valueOf(Long.parseLong(bankPPSPostTransactionUIDataModel.getTimeStamp())), "dd MMM, hh:mm a"), vzUOf().getSupportFragmentManager(), false);
        }
    }

    public final void x1WJE9FH() {
        if (Intrinsics.areEqual(this.isAdaptiveBrightnessFeatureEnabled, Boolean.TRUE)) {
            t6vEnjR().unregisterListener(this);
            getLifecycle().zDWsfFRp(xDFeab8G());
        }
    }

    public final PUGL0nwi xDFeab8G() {
        return (PUGL0nwi) this.brightnessObserver.getValue();
    }

    public final void xnFvJEz(String errorCode, String payMode, String status) {
        try {
            vzUOf();
            CollectionsKt.arrayListOf(payMode, "PG_P2M", status, "PAY", errorCode, PostPaymentConstants.PPS_SOURCE_POSITION);
        } catch (Exception e10) {
            Log.getStackTraceString(e10);
        }
    }

    public final BankMTPostPaymentActivity vzUOf() {
        return this;
    }

    public final void fdmP9GD(BankPPSCTA cta) {
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }
}
