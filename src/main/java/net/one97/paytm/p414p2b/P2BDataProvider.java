package net.one97.paytm.p414p2b;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.CJRError;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.bankCommon.data.bankscope.BankTokenManager;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.networkmodule.model.PBNetworkError;
import com.paytmbank.payments.bank.utils.BankAccountStatusManager;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.twofa.DeviceBindingConfig;
import com.paytmbank.paymentsBank.twofa.DeviceBindingManager;
import com.paytmbank.paymentsBank.twofa.PBAuthServiceV2;
import com.paytmbank.paymentsBank.twofa.PBFailure;
import com.paytmbank.paymentsBank.twofa.PBServiceDelegate;
import com.paytmbank.paymentsBank.twofa.PBSucess;
import com.paytmbank.paymentsBank.twofa.PasscodeSetStatus;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.p2b.data.source.SendMoneyToBankDataSource;
import com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener;
import com.paytmbank.walletnew.p2b.listener.P2bAddMoneyInteractionListener;
import com.paytmbank.walletnew.p2b.listener.P2bWalletKycStateListener;
import com.paytmbank.walletnew.p2b.listener.TwoFADeviceBindingListener;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.CJRAddMoneyHelper;
import com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCStatus;
import com.paytmbank.walletnew.utilitycommon.CJRWalletKYCManager;
import com.paytmbank.walletnew.utilitycommon.CJRWalletUtility;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.utilitycommon.WalletPasscodeSetStatus;
import com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import com.paytmbank.walletnew.walletlanding.model.CJRUserDetailsResponse;
import com.paytmbank.walletnew.walletlanding.model.FetchUserDetailsIntent;
import com.paytmbank.walletnew.walletlanding.model.WalletCommonErrorRes;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.AJRRechargePaymentActivity;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.R;
import net.one97.paytm.Uax1Qkb;
import net.one97.paytm.addmoney.AddMoneyDataProvider;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.deeplink.AL02fFI;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.VpaFetch;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.pluginupi.common.network.VVpVRy;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.scanner.utils.NUIvmoc;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.UvR31Td;
import net.one97.paytm.utils.YcaGN;
import net.one97.paytm.wallet.activity.AJRConfirmIFSCActivity;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p411nc.O5Z56VT6;
import p497q7.SFMiYa;
import p745yi.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ö\u00012\u00020\u0001:\u0002÷\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b$\u0010%J#\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b$\u0010&J\u001b\u0010'\u001a\u0004\u0018\u00010\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b)\u0010*J\u0011\u0010+\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b+\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b,\u0010*J\u0011\u0010-\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b-\u0010*J\u0011\u0010.\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b.\u0010*J\u0011\u0010/\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b/\u0010*J\u0011\u00100\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b0\u0010*J\u0011\u00101\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b1\u0010*J\u0011\u00102\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b2\u0010*J_\u0010:\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u00103\u001a\u0004\u0018\u00010\u00042\b\u00104\u001a\u0004\u0018\u00010\u00042\b\u00105\u001a\u0004\u0018\u00010\u00042\b\u00106\u001a\u0004\u0018\u00010\u00042\b\u00107\u001a\u0004\u0018\u00010\u00042\b\u00108\u001a\u0004\u0018\u00010\u00042\b\u00109\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b:\u0010;J;\u0010@\u001a\u00020\u001c2\b\u0010<\u001a\u0004\u0018\u00010\u00042\u0016\u0010?\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010>0=2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b@\u0010AJ\u0011\u0010B\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bB\u0010*J\u0011\u0010C\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bC\u0010*J-\u0010I\u001a\u00020\u001c2\b\u0010D\u001a\u0004\u0018\u00010\u001f2\b\u0010F\u001a\u0004\u0018\u00010E2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bI\u0010JJ\u0011\u0010K\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bK\u0010*J\u0011\u0010L\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bL\u0010*J\u001b\u0010N\u001a\u0004\u0018\u00010\u00042\b\u0010M\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bN\u0010%J\u000f\u0010O\u001a\u00020\u0007H\u0016¢\u0006\u0004\bO\u0010\u0012J\u0011\u0010P\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bP\u0010*J\u0019\u0010S\u001a\u0004\u0018\u00010\u00042\u0006\u0010R\u001a\u00020QH\u0016¢\u0006\u0004\bS\u0010TJ%\u0010V\u001a\u0004\u0018\u00010\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010U\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bV\u0010WJM\u0010`\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u00182\b\u0010X\u001a\u0004\u0018\u00010\u00042\b\u0010Z\u001a\u0004\u0018\u00010Y2\u000e\u0010]\u001a\n\u0018\u00010[j\u0004\u0018\u0001`\\2\u0006\u0010^\u001a\u00020\u00072\u0006\u0010_\u001a\u00020\u0007H\u0016¢\u0006\u0004\b`\u0010aJ\u0019\u0010c\u001a\u00020\u001c2\b\u0010b\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\bc\u0010dJ\u0011\u0010e\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\be\u0010*J\u0017\u0010h\u001a\u00020\u001c2\u0006\u0010g\u001a\u00020fH\u0016¢\u0006\u0004\bh\u0010iJ\u0011\u0010j\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bj\u0010*J\u001b\u0010m\u001a\u0004\u0018\u00010l2\b\u0010k\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\bm\u0010nJ-\u0010q\u001a\u00020\u001c2\b\u0010b\u001a\u0004\u0018\u00010\u00182\b\u0010Z\u001a\u0004\u0018\u00010Y2\b\u0010p\u001a\u0004\u0018\u00010oH\u0016¢\u0006\u0004\bq\u0010rJ-\u0010w\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010t\u001a\u0004\u0018\u00010s2\b\u0010v\u001a\u0004\u0018\u00010uH\u0016¢\u0006\u0004\bw\u0010xJ\u001f\u0010}\u001a\u00020\u001c2\u0006\u0010z\u001a\u00020y2\u0006\u0010|\u001a\u00020{H\u0016¢\u0006\u0004\b}\u0010~J$\u0010\u007f\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u00182\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J&\u0010\u0081\u0001\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u00182\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0080\u0001J*\u0010\u0082\u0001\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010M\u001a\u00020\u00042\b\u0010Z\u001a\u0004\u0018\u00010Y¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J5\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00012\b\u0010 \u001a\u0004\u0018\u00010\u001f2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010Y2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010\u0089\u0001\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001f\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0086\u00012\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0011\u0010\u008e\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u008e\u0001\u0010\u0012J\u0012\u0010\u008f\u0001\u001a\u00020{H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001JO\u0010\u0092\u0001\u001a\u00020\u001c2\b\u0010<\u001a\u0004\u0018\u00010\u00042\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u00107\u001a\u0004\u0018\u00010\u00042\b\u00109\u001a\u0004\u0018\u00010\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J)\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0096\u00012\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J)\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0096\u00012\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010M\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J2\u0010\u009b\u0001\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\n\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u00012\b\u0010]\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0013\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0005\b\u009d\u0001\u0010*J\u001a\u0010\u009e\u0001\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J(\u0010¢\u0001\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\u0010¡\u0001\u001a\u0005\u0018\u00010 \u0001H\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001J\u0011\u0010¤\u0001\u001a\u00020\u001cH\u0016¢\u0006\u0005\b¤\u0001\u0010\u0003J[\u0010ª\u0001\u001a\u00020\u001c2\n\u0010¦\u0001\u001a\u0005\u0018\u00010¥\u00012\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010z\u001a\u0004\u0018\u00010y2\t\u0010§\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010©\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0006\bª\u0001\u0010«\u0001J1\u0010¯\u0001\u001a\u00020\u001c2\t\u0010¬\u0001\u001a\u0004\u0018\u00010\u00042\u0007\u0010\u00ad\u0001\u001a\u00020\u00072\t\u0010®\u0001\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0006\b¯\u0001\u0010°\u0001J.\u0010±\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u000e\u0010]\u001a\n\u0018\u00010[j\u0004\u0018\u0001`\\H\u0016¢\u0006\u0006\b±\u0001\u0010²\u0001JH\u0010µ\u0001\u001a\u00020\u001c2\b\u0010b\u001a\u0004\u0018\u00010\u00182\u000b\u0010³\u0001\u001a\u00060[j\u0002`\\2\b\u0010X\u001a\u0004\u0018\u00010\u00042\b\u0010Z\u001a\u0004\u0018\u00010Y2\t\u0010´\u0001\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0006\bµ\u0001\u0010¶\u0001J0\u0010¸\u0001\u001a\u00030\u0086\u00012\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0007\u0010·\u0001\u001a\u00020\u00072\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0006\b¸\u0001\u0010¹\u0001J\u0012\u0010º\u0001\u001a\u00020\u001fH\u0016¢\u0006\u0006\bº\u0001\u0010»\u0001J\"\u0010¼\u0001\u001a\u00020{2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020{H\u0016¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u0011\u0010¾\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\b¾\u0001\u0010*JA\u0010Ä\u0001\u001a\u00020\u001c2\n\u0010À\u0001\u001a\u0005\u0018\u00010¿\u00012\u0007\u0010Á\u0001\u001a\u00020{2\u0007\u0010Â\u0001\u001a\u00020\u00072\u0007\u0010Ã\u0001\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u0004H\u0016¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J1\u0010É\u0001\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00182\t\u0010Æ\u0001\u001a\u0004\u0018\u00010Y2\n\u0010È\u0001\u001a\u0005\u0018\u00010Ç\u0001H\u0016¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001JD\u0010Î\u0001\u001a\u00020\u001c2\b\u0010b\u001a\u0004\u0018\u00010\u00182\u0007\u0010Ë\u0001\u001a\u00020{2\u0007\u0010Ì\u0001\u001a\u00020\u00072\t\u0010Í\u0001\u001a\u0004\u0018\u00010\u00042\t\u0010Æ\u0001\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J1\u0010Ó\u0001\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001f2\u0015\u0010Ò\u0001\u001a\u0010\u0012\u0005\u0012\u00030Ñ\u0001\u0012\u0004\u0012\u00020\u001c0Ð\u0001H\u0016¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J$\u0010×\u0001\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001f2\b\u0010Ö\u0001\u001a\u00030Õ\u0001H\u0016¢\u0006\u0006\b×\u0001\u0010Ø\u0001J\u001a\u0010Ú\u0001\u001a\u00030Ù\u00012\u0007\u0010Æ\u0001\u001a\u00020Y¢\u0006\u0006\bÚ\u0001\u0010Û\u0001J\u0013\u0010Ü\u0001\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0005\bÜ\u0001\u0010*J\u0011\u0010Ý\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bÝ\u0001\u0010*J\u0011\u0010Þ\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bÞ\u0001\u0010*J\u0011\u0010ß\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bß\u0001\u0010*J\u0011\u0010à\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bà\u0001\u0010*J\u0011\u0010á\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bá\u0001\u0010*J\u0011\u0010â\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bâ\u0001\u0010*J\u0011\u0010ã\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bã\u0001\u0010*J\u0011\u0010ä\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bä\u0001\u0010*J\u0011\u0010å\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bå\u0001\u0010*J\u0011\u0010æ\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bæ\u0001\u0010*J\u0011\u0010ç\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bç\u0001\u0010*J\u0011\u0010è\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bè\u0001\u0010*J\u0011\u0010é\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bé\u0001\u0010*J\u0011\u0010ê\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bê\u0001\u0010*J\u0011\u0010ë\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0005\bë\u0001\u0010*R\u0017\u0010ì\u0001\u001a\u00020\u00048\u0002X\u0082D¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R\u0017\u0010î\u0001\u001a\u00020\u00048\u0002X\u0082D¢\u0006\b\n\u0006\bî\u0001\u0010í\u0001R,\u0010ð\u0001\u001a\u0005\u0018\u00010ï\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bð\u0001\u0010ñ\u0001\u001a\u0006\bò\u0001\u0010ó\u0001\"\u0006\bô\u0001\u0010õ\u0001¨\u0006ø\u0001"}, d2 = {"Lnet/one97/paytm/p2b/P2BDataProvider;", "Lcom/paytmbank/walletnew/p2b/listener/IP2bInteractionListener;", "<init>", "()V", "", "callbackUrl", "vertical", "", "isAadhaarOtp", "isNonAadhaar", "getUpgradeKycDeeplink", "(Ljava/lang/String;Ljava/lang/String;ZZ)Ljava/lang/String;", "clientId", SFMiYa.EXTRA_INTENT_SECRET_KEY, SFMiYa.KEY_CAMEL_CASE_CUSTOMER_ID, "getJWTAuthToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "isP2BBankDebSupportedVersion", "()Z", "key", "default", "getBooleanFromGtm", "(Ljava/lang/String;Z)Z", SDKConstants.KEY_SSO_TOKEN, "Landroid/app/Activity;", "mActivity", "Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;", "callbackListener", "", "fetchWalletSSOToken", "(Ljava/lang/String;Landroid/app/Activity;Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;)V", "Landroid/content/Context;", "context", "deeplink", "fireDeplink", "(Landroid/content/Context;Ljava/lang/String;)V", "getStringfromGTM", "(Ljava/lang/String;)Ljava/lang/String;", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getSSOToken", "(Landroid/content/Context;)Ljava/lang/String;", "getP2PLimitStatusUrl", "()Ljava/lang/String;", "getValidateBeneficiaryUrl", "getSearchUserTransactionHistoryUrl", "getEditBeneficiaryUrl", "getCheckUserBalanceServiceUrl", "getAddBeneficiaryUrl", "getBeneficiaryURL", "getBeneficiaryListUrl", "getBankUrl", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "eventLabel", "label2", "value", "screenName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "sendGTMEvents", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", GAUtil.EVENT, "", "", Item.CTA_URL_TYPE_MAP, "sendCustomEventWithMap", "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V", "getTransferToBankUrl", "getP2BStatusUrl", "mContext", "Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;", "rechargePayment", "Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$PaymentOptionsCallBack;", "callBack", "callFetchPay", "(Landroid/content/Context;Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;Lcom/paytmbank/walletnew/p2b/data/source/SendMoneyToBankDataSource$PaymentOptionsCallBack;)V", "getOrderDetailUrl", "getCartCheckout", "url", "initPreVerifyNativePGFlow", "isWalletAddMoneyCTAEnabled", "getP2bCcProductId", "Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;", "tokenList", "getPgToken", "(Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;)Ljava/lang/String;", "ifscCode", "getBankIconUrl", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "targetClassName", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "Ljava/lang/Exception;", "Lkotlin/Exception;", AddMoneyConstants.THIRD_PARTY_ERROR, "finishCurrent", "startActivityforResult", "showSessionTimeoutAlert", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Exception;ZZ)V", "activity", "openKycDeeplink", "(Landroid/app/Activity;)V", "getCachedWalletKycState", "Lcom/paytmbank/walletnew/p2b/listener/P2bWalletKycStateListener;", "kycStateListener", "getWalletKycStateFromAPI", "(Lcom/paytmbank/walletnew/p2b/listener/P2bWalletKycStateListener;)V", "getP2BBlockedStateStatus", "newBase", "Landroid/content/ContextWrapper;", "restringBase", "(Landroid/content/Context;)Landroid/content/ContextWrapper;", "Lnet/one97/paytm/DuA2vx;", "callback", "openH5", "(Landroid/app/Activity;Landroid/os/Bundle;Lnet/one97/paytm/DuA2vx;)V", "Landroid/widget/LinearLayout;", "tabContainer", "Landroid/view/View$OnClickListener;", "viewClickListener", "addBottomBarTab", "(Landroid/content/Context;Landroid/widget/LinearLayout;Landroid/view/View$OnClickListener;)V", "Landroidx/fragment/app/FragmentManager;", "supportFragmentManager", "", "deals_fragment_container", "loadPostPaymentDealFragment", "(Landroidx/fragment/app/FragmentManager;I)V", "openAddMoneyViaDeepLink", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "openPassBookViaDeepLink", "handleDeepLink", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;)V", "inLoadPageBundle", "homePageScreen", "Landroid/content/Intent;", "getIntentForHome", "(Landroid/content/Context;Landroid/os/Bundle;Ljava/lang/String;)Landroid/content/Intent;", "objects", "getHomeTabUrL", "(Ljava/lang/Object;)Ljava/lang/String;", "getIntentforAJRIfscActivity", "(Landroid/content/Context;)Landroid/content/Intent;", "getIsMinKyc", "getKYCUserStatus", "()I", "screenValue", "sendCustomEventScreenWithMap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", "volleyError", "Lcom/paytmbank/networkmodule/model/PBNetworkError;", "getError", "(Landroid/content/Context;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)Lcom/paytmbank/networkmodule/model/PBNetworkError;", "getDataDisplayError", "(Landroid/content/Context;Ljava/lang/String;)Lcom/paytmbank/networkmodule/model/PBNetworkError;", "reportError", "(Landroid/content/Context;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;Ljava/lang/String;)V", "getP2BInfoPopup", "checkIsMainActivity", "(Landroid/app/Activity;)Z", "Lcom/paytmbank/walletnew/p2b/listener/P2bAddMoneyInteractionListener;", "p2bAddMoneyInteractionListener", "onAttachToFragmentForAddMoneyP2b", "(Landroid/app/Activity;Lcom/paytmbank/walletnew/p2b/listener/P2bAddMoneyInteractionListener;)V", "onDetachFromFragment", "Lnet/one97/storefront/widgets/blueprints/IStaticWidget;", "sfWidget", "mBankTransactionId", "mWalletTransactionId", "orderId", "onTransactionComplete", "(Lnet/one97/storefront/widgets/blueprints/IStaticWidget;Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", SDKConstants.ADD_MONEY_AMOUNT, "inSendMoneyInsufficientBalanceError", "uniqRef", "addMoneyForInsufficientBalanceError", "(Ljava/lang/String;ZLjava/lang/String;)V", "checkErrorCode", "(Landroid/content/Context;Ljava/lang/Exception;)Ljava/lang/Boolean;", "error1", "isPreProcess", "handleError", "(Landroid/app/Activity;Ljava/lang/Exception;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Boolean;)V", "isViaCC", "getIntentForAJRRechargePayment", "(Landroid/content/Context;ZLcom/paytmbank/walletnew/coreModel/PBRechargePayment;)Landroid/content/Intent;", "getApplicationContext", "()Landroid/content/Context;", "getIntFromGtm", "(Ljava/lang/String;I)I", "getApplicationId", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "position", "isItemClick", "className", "onP2bAdSlotItemClick", "(Lnet/one97/storefront/modal/sfcommon/Item;IZLjava/lang/String;Ljava/lang/String;)V", SFMiYa.KEY_SEATS_INFO, "Lcom/paytmbank/walletnew/p2b/listener/TwoFADeviceBindingListener;", "deviceBindingListener", "checkForDeviceBinding", "(Landroid/app/Activity;Landroid/os/Bundle;Lcom/paytmbank/walletnew/p2b/listener/TwoFADeviceBindingListener;)V", CJRWalletConstants.REQUEST_CODE, "isPasscodeSet", "amount", "startPasscodeVerification", "(Landroid/app/Activity;IZLjava/lang/String;Landroid/os/Bundle;)V", "Lkotlin/Function1;", "Lcom/paytmbank/walletnew/utilitycommon/WalletPasscodeSetStatus;", "onResponseReceived", "getPasscodeStatus", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "Lcom/paytmbank/walletnew/utilitycommon/PBServiceDelegate;", "pbServiceDelegate", "perform2fa", "(Landroid/content/Context;Lcom/paytmbank/walletnew/utilitycommon/PBServiceDelegate;)V", "Lcom/paytmbank/paymentsBank/twofa/DeviceBindingConfig;", "getDeviceBindingConfig", "(Landroid/os/Bundle;)Lcom/paytmbank/paymentsBank/twofa/DeviceBindingConfig;", "getBankSSOToken", "getFastTagURL", "getFoodWalletURL", "getCheckUserBalanceAssociationURLProd", "getCheckUserBalanceAssociationURLStaging", "getOnHoldBlogURL", "getAboutLoyaltyPointURL", "getAboutGiftVouchers", "getKnowMoreFixedURL", "getOrderCheckOutURL", "getOrderVerifyURL", "getFetchPaymentOptionURL", "getBeneficiaryListStagingURL", "getBeneficiaryListProdURL", "getPaytmCheckUserBalanceURL", "getPaytmSecureCheckUserBalanceURL", "WALLET_P2B_DEB_SUPPORTED_VERSION_KEY", "Ljava/lang/String;", "WALLET_P2B_DEB_SUPPORTED_VERSION_VALUE", "Lcom/paytmbank/walletnew/utilitycommon/CJRAddMoneyHelper;", "addMoneyHelper", "Lcom/paytmbank/walletnew/utilitycommon/CJRAddMoneyHelper;", "getAddMoneyHelper", "()Lcom/paytmbank/walletnew/utilitycommon/CJRAddMoneyHelper;", "setAddMoneyHelper", "(Lcom/paytmbank/walletnew/utilitycommon/CJRAddMoneyHelper;)V", "Companion", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class P2BDataProvider implements IP2bInteractionListener {
    private static P2BDataProvider mInstance;
    private final String WALLET_P2B_DEB_SUPPORTED_VERSION_KEY = "walletBankDebInP2BSupportedVersion_Android";
    private final String WALLET_P2B_DEB_SUPPORTED_VERSION_VALUE = "10.71.0";
    private CJRAddMoneyHelper addMoneyHelper;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ String $className;
        final /* synthetic */ Item $item;
        final /* synthetic */ int $position;
        final /* synthetic */ String $verticalId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(Item item, int i10, String str, String str2, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$item = item;
            this.$position = i10;
            this.$className = str;
            this.$verticalId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HicDZW(this.$item, this.$position, this.$className, this.$verticalId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String containerinstatnceid;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Item item = this.$item;
                this.label = 1;
                obj = SFGsonUtils.getClientPojo(item, CJRHomePageItem.class, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) obj;
            if (cJRHomePageItem != null) {
                Item item2 = this.$item;
                cJRHomePageItem.setLayoutType(item2 != null ? item2.getParentType() : null);
            }
            if (cJRHomePageItem != null) {
                Item item3 = this.$item;
                cJRHomePageItem.setWidgetPosition(item3 != null ? item3.getParentBindPosition() : -1);
            }
            if (cJRHomePageItem != null) {
                Item item4 = this.$item;
                if (item4 == null || (containerinstatnceid = item4.getContainerinstatnceid()) == null) {
                    containerinstatnceid = "";
                }
                cJRHomePageItem.mContainerInstanceID = containerinstatnceid;
            }
            net.one97.paytm.gtm.LNd998w.p5ixf7A(cJRHomePageItem, CJRJarvisApplication.INSTANCE.aXYSYCVY(), this.$position, "", this.$className, this.$verticalId);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class JQAVH implements p411nc.LNd998w {
        public final /* synthetic */ IStaticWidget eszJ2B0a;

        public JQAVH(IStaticWidget iStaticWidget) {
            this.eszJ2B0a = iStaticWidget;
        }

        @Override // p411nc.LNd998w
        public void aXYSYCVY(String str) {
            IStaticWidget iStaticWidget = this.eszJ2B0a;
            if (iStaticWidget != null) {
                if (str == null) {
                    str = "cashback";
                }
                iStaticWidget.animateView(str);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class LNd998w implements PBServiceDelegate {
        final /* synthetic */ TwoFADeviceBindingListener $deviceBindingListener;

        public LNd998w(TwoFADeviceBindingListener twoFADeviceBindingListener) {
            this.$deviceBindingListener = twoFADeviceBindingListener;
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onBankPasscodeBackPressed() {
            PBServiceDelegate.DefaultImpls.onBankPasscodeBackPressed(this);
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onError(boolean z10, PBFailure pBFailure) {
            TwoFADeviceBindingListener twoFADeviceBindingListener = this.$deviceBindingListener;
            if (twoFADeviceBindingListener != null) {
                twoFADeviceBindingListener.deviceBindingFailure();
            }
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onSuccess(PBSucess pBSucess) {
            TwoFADeviceBindingListener twoFADeviceBindingListener = this.$deviceBindingListener;
            if (twoFADeviceBindingListener != null) {
                twoFADeviceBindingListener.deviceBindingSuccess();
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.p2b.P2BDataProvider$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void eszJ2B0a() {
            if (P2BDataProvider.mInstance == null) {
                P2BDataProvider.mInstance = new P2BDataProvider();
            }
            P2bListenerProvider.Companion companion = P2bListenerProvider.INSTANCE;
            P2BDataProvider p2BDataProvider = P2BDataProvider.mInstance;
            Intrinsics.checkNotNull(p2BDataProvider);
            companion.init(p2BDataProvider);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class N1vNRFSd implements PaytmCommonApiListener {
        public final /* synthetic */ PBNetworkCommonApiListener njNibPNp;

        public N1vNRFSd(PBNetworkCommonApiListener pBNetworkCommonApiListener) {
            this.njNibPNp = pBNetworkCommonApiListener;
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel ijrPaytmDataModel, NetworkCustomError networkCustomError) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
            Uax1Qkb uax1Qkb = Uax1Qkb.eszJ2B0a;
            PBNetworkCustomError pBNetworkCustomErrorOsx7Pl0E = uax1Qkb.osx7Pl0E(networkCustomError);
            PBNetworkDataModel pBNetworkDataModelIvfTYNl = uax1Qkb.ivfTYNl(ijrPaytmDataModel);
            PBNetworkCommonApiListener pBNetworkCommonApiListener = this.njNibPNp;
            if (pBNetworkCommonApiListener != null) {
                Intrinsics.checkNotNull(pBNetworkDataModelIvfTYNl, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkDataModel");
                Intrinsics.checkNotNull(pBNetworkCustomErrorOsx7Pl0E, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkCustomError");
                pBNetworkCommonApiListener.handleErrorCode(i10, pBNetworkDataModelIvfTYNl, pBNetworkCustomErrorOsx7Pl0E);
            }
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel ijrPaytmDataModel) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            PBNetworkCommonApiListener pBNetworkCommonApiListener = this.njNibPNp;
            if (pBNetworkCommonApiListener != null) {
                pBNetworkCommonApiListener.onApiSuccess(Uax1Qkb.eszJ2B0a.eszJ2B0a(ijrPaytmDataModel));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class RFQ3AA8 implements PBServiceDelegate {
        final /* synthetic */ TwoFADeviceBindingListener $deviceBindingListener;

        public RFQ3AA8(TwoFADeviceBindingListener twoFADeviceBindingListener) {
            this.$deviceBindingListener = twoFADeviceBindingListener;
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onBankPasscodeBackPressed() {
            PBServiceDelegate.DefaultImpls.onBankPasscodeBackPressed(this);
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onError(boolean z10, PBFailure pBFailure) {
            TwoFADeviceBindingListener twoFADeviceBindingListener = this.$deviceBindingListener;
            if (twoFADeviceBindingListener != null) {
                twoFADeviceBindingListener.deviceBindingFailure();
            }
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onSuccess(PBSucess pBSucess) {
            TwoFADeviceBindingListener twoFADeviceBindingListener = this.$deviceBindingListener;
            if (twoFADeviceBindingListener != null) {
                twoFADeviceBindingListener.deviceBindingSuccess();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class W7Cnq5 implements CJRFetchUserDetailsManager.FetchUserDetailsListener {
        public final /* synthetic */ P2bWalletKycStateListener eszJ2B0a;

        public W7Cnq5(P2bWalletKycStateListener p2bWalletKycStateListener) {
            this.eszJ2B0a = p2bWalletKycStateListener;
        }

        @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
        public void onError(WalletCommonErrorRes walletCommonErrorRes) {
            this.eszJ2B0a.onFailed();
        }

        @Override // com.paytmbank.walletnew.utilitycommon.CJRFetchUserDetailsManager.FetchUserDetailsListener
        public void onSuccess(CJRUserDetailsResponse cJRUserDetailsResponse) {
            String kycStatus;
            CJRUserDetailsResponse.Response response;
            P2bWalletKycStateListener p2bWalletKycStateListener = this.eszJ2B0a;
            if (cJRUserDetailsResponse == null || (response = cJRUserDetailsResponse.getResponse()) == null || (kycStatus = response.getKycStatus()) == null) {
                kycStatus = "";
            }
            p2bWalletKycStateListener.onSuccess(kycStatus);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class XbU7b implements BankAccountStatusManager.PasscodeStatusListener {
        public final /* synthetic */ Function1 eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[PasscodeSetStatus.values().length];
                try {
                    iArr[PasscodeSetStatus.PASSCODE_SET.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PasscodeSetStatus.PASSCODE_NOT_SET.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        public XbU7b(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        @Override // com.paytmbank.payments.bank.utils.BankAccountStatusManager.PasscodeStatusListener
        public void networkNotAvailable() {
            this.eszJ2B0a.invoke(WalletPasscodeSetStatus.PASSCODE_SET_UNKNOWN);
        }

        @Override // com.paytmbank.payments.bank.utils.BankAccountStatusManager.PasscodeStatusListener
        public void onPasscodeStatusFailure(PasscodeSetStatus passcodeSetStatus, PBNetworkCustomError pBNetworkCustomError) {
            this.eszJ2B0a.invoke(WalletPasscodeSetStatus.PASSCODE_SET_UNKNOWN);
        }

        @Override // com.paytmbank.payments.bank.utils.BankAccountStatusManager.PasscodeStatusListener
        public void onPasscodeStatusReceive(PasscodeSetStatus passcodeSetStatus, boolean z10) {
            WalletPasscodeSetStatus walletPasscodeSetStatus;
            if (passcodeSetStatus != null) {
                passcodeSetStatus.name();
            }
            int i10 = passcodeSetStatus == null ? -1 : MY3jR.eszJ2B0a[passcodeSetStatus.ordinal()];
            if (i10 != 1) {
                walletPasscodeSetStatus = i10 != 2 ? WalletPasscodeSetStatus.PASSCODE_SET_UNKNOWN : WalletPasscodeSetStatus.PASSCODE_NOT_SET;
            } else {
                walletPasscodeSetStatus = WalletPasscodeSetStatus.PASSCODE_SET;
            }
            this.eszJ2B0a.invoke(walletPasscodeSetStatus);
        }
    }

    private final String getJWTAuthToken(String clientId, String secretKey, String customerId) {
        HashMap map = new HashMap();
        map.put("typ", "JWT");
        map.put("alg", "HS256");
        HashMap map2 = new HashMap();
        map2.put("client-id", clientId);
        map2.put("iss", "bos");
        try {
            return NUIvmoc.eszJ2B0a(map, map2, "", secretKey);
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
            return null;
        }
    }

    private final String getUpgradeKycDeeplink(String callbackUrl, String vertical, boolean isAadhaarOtp, boolean isNonAadhaar) throws UnsupportedEncodingException {
        return MY3jR.zDWsfFRp() + "upgrade_wallet?call_back_url=" + URLEncoder.encode(callbackUrl, "UTF-8") + "&vertical=" + vertical + "&aadhaar_otp=" + isAadhaarOtp + "&non_aadhaar=" + isNonAadhaar;
    }

    @JvmStatic
    public static final void init() {
        INSTANCE.eszJ2B0a();
    }

    private final boolean isP2BBankDebSupportedVersion() {
        String stringfromGTM = getStringfromGTM(this.WALLET_P2B_DEB_SUPPORTED_VERSION_KEY, this.WALLET_P2B_DEB_SUPPORTED_VERSION_VALUE);
        String strANB31q = p497q7.Lx1jI.aNB31q(getApplicationContext());
        if (stringfromGTM == null) {
            return false;
        }
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        Intrinsics.checkNotNull(strANB31q);
        return cJRWalletUtility.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void addBottomBarTab(Context context, LinearLayout tabContainer, View.OnClickListener viewClickListener) {
        if (context != null) {
            p321ke.MY3jR[] mY3jRArrEszJ2B0a = p321ke.AAnYcst.aXYSYCVY().eszJ2B0a();
            HashMap map = new HashMap();
            if (mY3jRArrEszJ2B0a != null) {
                int length = mY3jRArrEszJ2B0a.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    p321ke.MY3jR mY3jR = mY3jRArrEszJ2B0a[i10];
                    int i12 = i11 + 1;
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.home_tab_item_layout, (ViewGroup) null, false);
                    viewInflate.setTag(mY3jR);
                    viewInflate.setOnClickListener(viewClickListener);
                    View viewFindViewById = viewInflate.findViewById(R.id.tab_img);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    ((ImageView) viewFindViewById).setImageDrawable(mY3jR.getIcon());
                    View viewFindViewById2 = viewInflate.findViewById(R.id.tab_txt);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                    TextView textView = (TextView) viewFindViewById2;
                    textView.setText(mY3jR.getText());
                    textView.setTextColor(fc6oya3h.RFQ3AA8.zDWsfFRp(context, mY3jR.getTextColorResource()));
                    map.put(mY3jR.getUrlType(), viewInflate);
                    viewInflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
                    if (tabContainer != null) {
                        tabContainer.addView(viewInflate, i11);
                    }
                    i10++;
                    i11 = i12;
                }
            }
            if (tabContainer != null) {
                PGzD6265.rtsRj(tabContainer);
            }
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void addMoneyForInsufficientBalanceError(String addMoneyAmount, boolean inSendMoneyInsufficientBalanceError, String uniqRef) {
        CJRAddMoneyHelper cJRAddMoneyHelper = this.addMoneyHelper;
        if (cJRAddMoneyHelper != null) {
            cJRAddMoneyHelper.addMoneyForInsufficientBalanceError(addMoneyAmount, inSendMoneyInsufficientBalanceError, uniqRef);
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void callFetchPay(Context mContext, PBRechargePayment rechargePayment, SendMoneyToBankDataSource.PaymentOptionsCallBack callBack) {
        CJRRechargePayment cJRRechargePayment = new CJRRechargePayment();
        cJRRechargePayment.setmOrderId(rechargePayment != null ? rechargePayment.getOrderId() : null);
        cJRRechargePayment.setmTxnToken(rechargePayment != null ? rechargePayment.getmTxnToken() : null);
        if (rechargePayment != null) {
            O0DWnU.aXYSYCVY(mContext != null ? mContext.getApplicationContext() : null, cJRRechargePayment, new AAnYcst(callBack));
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public Boolean checkErrorCode(Context context, Exception error) {
        return Boolean.valueOf(UvR31Td.ivfTYNl(context, Uax1Qkb.eszJ2B0a.dUI84((PBNetworkCustomError) error)));
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void checkForDeviceBinding(Activity context, Bundle info, TwoFADeviceBindingListener deviceBindingListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (info == null) {
            info = new Bundle();
        }
        DeviceBindingManager deviceBindingManager = new DeviceBindingManager(getDeviceBindingConfig(info));
        if ((isP2BBankDebSupportedVersion() && deviceBindingManager.isBankDeviceBindingExist()) || deviceBindingManager.isDeviceBindingExist()) {
            if (deviceBindingListener != null) {
                deviceBindingListener.deviceBindingSuccess();
            }
        } else if (isP2BBankDebSupportedVersion()) {
            deviceBindingManager.initiateBankDeviceBinding((AppCompatActivity) context, new RFQ3AA8(deviceBindingListener));
        } else {
            deviceBindingManager.initiateDeviceBinding((AppCompatActivity) context, new LNd998w(deviceBindingListener));
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public boolean checkIsMainActivity(Activity mActivity) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        return mActivity instanceof AJRMainActivity;
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void fetchWalletSSOToken(String ssoToken, Activity mActivity, PBNetworkCommonApiListener callbackListener) {
        O0DWnU.zPJpxWz(mActivity, new N1vNRFSd(callbackListener), CJRCommonNetworkCall.VerticalId.P2B);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void fireDeplink(Context context, String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, context, deeplink, null, null, 8, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getAboutGiftVouchers() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("aboutGiftVoucherUrl", "https://paytm.com/offer/about-gift-vouchers/");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getAboutLoyaltyPointURL() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("aboutLoyaltyPointsUrl", "https://paytm.com/offer/about-loyalty-points/");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getAddBeneficiaryUrl() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "addBeneficiaryKYC", null, 2, null);
    }

    public final CJRAddMoneyHelper getAddMoneyHelper() {
        return this.addMoneyHelper;
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public Context getApplicationContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getApplicationId() {
        return "net.one97.paytm";
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getBankIconUrl(Context context, String ifscCode) {
        return VVpVRy.eszJ2B0a(context, ifscCode);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getBankSSOToken() {
        BankTokenManager bankTokenManager = BankTokenManager.INSTANCE;
        PBCommonNetworkCall.VerticalId verticalId = PBCommonNetworkCall.VerticalId.PB_WALLET;
        bankTokenManager.getENCToken(verticalId);
        return bankTokenManager.getENCToken(verticalId);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getBankUrl() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "getBank", null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getBeneficiaryListProdURL() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("beneficiaryListProdUrl", "https://trust.paytm.in/service/v2/getBeneficiaryList");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getBeneficiaryListStagingURL() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("beneficiaryListStagingUrl", "https://wallet-staging.paytm.in/service/v2/getBeneficiaryList");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getBeneficiaryListUrl() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "BeneficiaryList", null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getBeneficiaryURL() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "getBeneficiaryKYC", null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public boolean getBooleanFromGtm(String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.INSTANCE.aXYSYCVY().getBoolean(key, z10);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getCachedWalletKycState() {
        CJRUserDetailsResponse.Response response;
        CJRUserDetailsResponse cJRUserDetailsResponseFetchUserDetailsFromCache = CJRFetchUserDetailsManager.fetchUserDetailsFromCache();
        if (cJRUserDetailsResponseFetchUserDetailsFromCache == null || (response = cJRUserDetailsResponseFetchUserDetailsFromCache.getResponse()) == null) {
            return null;
        }
        return response.getKycStatus();
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getCartCheckout() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), AddMoneyGTMConstants.KEY_CART_CHECKOUT, null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getCheckUserBalanceAssociationURLProd() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("checkUserBalanceAssociationURLProdUrl", "https://accounts.paytm.com/awsplus/external/cif/user/association");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getCheckUserBalanceAssociationURLStaging() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("checkUserBalanceAssociationURLStagingUrl", "https://accounts-staging.paytm.in/awsplus/external/cif/user/association");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getCheckUserBalanceServiceUrl() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "check_user_balance_service", null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public PBNetworkError getDataDisplayError(Context context, String url) {
        CJRError cJRErrorQLLw0g = UvR31Td.qLLw0g(context, url);
        PBNetworkError pBNetworkError = new PBNetworkError();
        pBNetworkError.setMessage(cJRErrorQLLw0g.getMessage());
        return pBNetworkError;
    }

    public final DeviceBindingConfig getDeviceBindingConfig(Bundle info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return new DeviceBindingConfig(info.getString("AUTH_FLOW_NAME", ""), info.getString("EVENT_KEY_SCREEN_NAME", ""), info.getString("AUTH_FLOW_VERTICAL_NAME", ""));
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getEditBeneficiaryUrl() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "editBeneficiaryKYC", null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public PBNetworkError getError(Context context, PBNetworkCustomError volleyError) {
        Intrinsics.checkNotNullParameter(volleyError, "volleyError");
        NetworkCustomError networkCustomError = new NetworkCustomError();
        networkCustomError.setAlertMessage(volleyError.getAlertMessage());
        networkCustomError.setUrl(volleyError.getUrl());
        networkCustomError.setmAlertTitle(volleyError.getAlertMessage());
        volleyError.getMessage();
        CJRError cJRErrorQ1ORKN = UvR31Td.q1ORKN(context, networkCustomError);
        PBNetworkError pBNetworkError = new PBNetworkError();
        pBNetworkError.setMessage(cJRErrorQ1ORKN.getMessage());
        pBNetworkError.setTitle(cJRErrorQ1ORKN.getTitle());
        return pBNetworkError;
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getFastTagURL() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("fastTagUrl", "https://www.paytm.com/fastag");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getFetchPaymentOptionURL() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("fetchPaymentOptionsUrl", "https://securegw-online.paytm.in/theia/api/v1/fetchPaymentOptions");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getFoodWalletURL() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("foodWalletUrl", "https://business.paytm.com/food-wallet");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getHomeTabUrL(Object objects) {
        if (objects instanceof p321ke.MY3jR) {
            return ((p321ke.MY3jR) objects).getUrlType();
        }
        return null;
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public int getIntFromGtm(String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.INSTANCE.aXYSYCVY().getInteger(key, i10);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public Intent getIntentForAJRRechargePayment(Context context, boolean isViaCC, PBRechargePayment rechargePayment) {
        Intent intent = new Intent(context, (Class<?>) AJRRechargePaymentActivity.class);
        intent.putExtra(SFMiYa.INTENT_EXTRA_IS_FROM_P2B_VIA_CC, isViaCC);
        intent.putExtra("Recharge_Payment_info", rechargePayment);
        CJRRechargePayment cJRRechargePayment = new CJRRechargePayment();
        cJRRechargePayment.setmTxnToken(rechargePayment != null ? rechargePayment.getmTxnToken() : null);
        cJRRechargePayment.setmMID(rechargePayment != null ? rechargePayment.getmMID() : null);
        cJRRechargePayment.setmOrderId(rechargePayment != null ? rechargePayment.getOrderId() : null);
        cJRRechargePayment.setTxnAmount(rechargePayment != null ? rechargePayment.getTxnAmount() : null);
        Qq2TyU2J.osx7Pl0E(cJRRechargePayment, intent);
        return intent;
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public Intent getIntentForHome(Context context, Bundle inLoadPageBundle, String homePageScreen) {
        if (context == null) {
            return null;
        }
        try {
            Intent intentELbhX59K = YcaGN.eszJ2B0a.eLbhX59K(context);
            if (intentELbhX59K != null) {
                intentELbhX59K.addFlags(67108864);
            }
            if (intentELbhX59K != null) {
                intentELbhX59K.addFlags(268435456);
            }
            if (intentELbhX59K != null) {
                intentELbhX59K.setFlags(536870912);
            }
            if (intentELbhX59K != null) {
                intentELbhX59K.putExtra(SFMiYa.CLEAR_MOBILE_DATA, true);
            }
            if (TextUtils.isEmpty(homePageScreen)) {
                if (intentELbhX59K != null) {
                    intentELbhX59K.putExtra("resultant fragment type", SFMiYa.URL_TYPE_MAIN);
                }
            } else if (intentELbhX59K != null) {
                intentELbhX59K.putExtra("resultant fragment type", homePageScreen);
            }
            if (intentELbhX59K != null) {
                intentELbhX59K.putExtra(SFMiYa.EXTRA_INTENT_STARTED_FROM_RECHARGE, true);
            }
            return intentELbhX59K;
        } catch (Exception e10) {
            e10.toString();
            return null;
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public Intent getIntentforAJRIfscActivity(Context context) {
        return new Intent(context, (Class<?>) AJRConfirmIFSCActivity.class);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public boolean getIsMinKyc() {
        CJRWWalletKYCStatus cachedKYCStatus = CJRWalletKYCManager.getCachedKYCStatus();
        return cachedKYCStatus != null && cachedKYCStatus == CJRWWalletKYCStatus.MIN_KYC;
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public int getKYCUserStatus() {
        CJRWWalletKYCStatus cachedKYCStatus = CJRWalletKYCManager.getCachedKYCStatus();
        return (cachedKYCStatus == null || cachedKYCStatus != CJRWWalletKYCStatus.FULL_KYC) ? 0 : 1;
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getKnowMoreFixedURL() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("knowMoreFixedDepositUrl", "https://paytm.com/offer/know-more-for-fixed-deposit/");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getOnHoldBlogURL() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("onHoldBlogUrl", SFMiYa.UBER_ON_HOLD_BLOG_URL);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getOrderCheckOutURL() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("walletOrderCheckOutUrl", "https://trust.paytm.in/wallet-fulfillment/v3/order/checkout");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getOrderDetailUrl() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "orderdetail", null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getOrderVerifyURL() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("walletOrderVerifyOutUrl", "https://trust.paytm.in/wallet-fulfillment/v3/order/verify");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getP2BBlockedStateStatus() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "P2BBlockedStates", null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getP2BInfoPopup() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "p2bpopuptext", null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getP2BStatusUrl() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), AddMoneyGTMConstants.KEY_P2B_STATUS, null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getP2PLimitStatusUrl() {
        String string$default = BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "walletLimitV2", null, 2, null);
        return TextUtils.isEmpty(string$default) ? "https://trust.paytm.in/wallet-web/v2/walletLimits" : string$default;
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getP2bCcProductId() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "p2b_cc_product_id", null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void getPasscodeStatus(Context context, Function1<? super WalletPasscodeSetStatus, Unit> onResponseReceived) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onResponseReceived, "onResponseReceived");
        BankSharedPrefs bankSharedPrefs = BankSharedPrefs.INSTANCE;
        PasscodeSetStatus passcodeSetStatus = PasscodeSetStatus.PASSCODE_SET_UNKNOWN;
        String str = bankSharedPrefs.get2FAPasscodeStatus(context, passcodeSetStatus.getPasscodeStatus());
        if (str == null || str.length() == 0 || Intrinsics.areEqual(str, passcodeSetStatus.getPasscodeStatus())) {
            BankAccountStatusManager companion = BankAccountStatusManager.INSTANCE.getInstance();
            if (companion != null) {
                companion.getPasscodeStatus((Activity) context, PaymentBankConstants.FEATURE_TYPE_WALLET_LANDING, new XbU7b(onResponseReceived));
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, PasscodeSetStatus.PASSCODE_SET.getPasscodeStatus())) {
            onResponseReceived.invoke(WalletPasscodeSetStatus.PASSCODE_SET);
        } else if (Intrinsics.areEqual(str, PasscodeSetStatus.PASSCODE_NOT_SET.getPasscodeStatus())) {
            onResponseReceived.invoke(WalletPasscodeSetStatus.PASSCODE_NOT_SET);
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getPaytmCheckUserBalanceURL() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("paytmCheckBalanceUrl", "https://trust.paytm.in/service/checkUserBalance");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getPaytmSecureCheckUserBalanceURL() {
        return BankAppManager.INSTANCE.aXYSYCVY().getString("paytmSecureCheckBalanceUrl", "https://securegw.paytm.in/service/checkUserBalance");
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getPgToken(PBPGTokenList tokenList) {
        Intrinsics.checkNotNullParameter(tokenList, "tokenList");
        return new AddMoneyDataProvider().getPgToken(tokenList);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getSSOToken(Context context) {
        return context != null ? O0DWnU.oZ7qYn(context) : "";
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getSearchUserTransactionHistoryUrl() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "searchUserTransactionHistoryUrl", null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getStringfromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), key, null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getTransferToBankUrl() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), ScanPayGtmKeys.KEY_TRANSFER_TO_BANK, null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getValidateBeneficiaryUrl() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "validateBeneficiaryKYC", null, 2, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void getWalletKycStateFromAPI(P2bWalletKycStateListener kycStateListener) {
        Intrinsics.checkNotNullParameter(kycStateListener, "kycStateListener");
        CJRFetchUserDetailsManager.fetchUserDetailsAndCache(FetchUserDetailsIntent.DATA_MISMATCH, new W7Cnq5(kycStateListener), false);
    }

    public final void handleDeepLink(Activity context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, context, url, bundle, null, 8, null);
        context.finish();
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void handleError(Activity activity, Exception error1, String targetClassName, Bundle bundle, Boolean isPreProcess) {
        Intrinsics.checkNotNullParameter(error1, "error1");
        if (isPreProcess != null) {
            UvR31Td.uTIfLNK0(activity, Uax1Qkb.eszJ2B0a.dUI84((PBNetworkCustomError) error1), targetClassName, bundle, isPreProcess.booleanValue());
        } else {
            UvR31Td.uTIfLNK0(activity, Uax1Qkb.eszJ2B0a.dUI84((PBNetworkCustomError) error1), targetClassName, bundle, false);
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String initPreVerifyNativePGFlow(String url) {
        return Qq2TyU2J.dUI84(url);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public boolean isWalletAddMoneyCTAEnabled() {
        String stringfromGTM = getStringfromGTM(AddMoneyGTMConstants.WALLET_ADD_MONEY_CTA_ENABLED, AddMoneyConstants.WALLET_COMPLIANCE_DEFAULT_VERSION);
        if (stringfromGTM == null || stringfromGTM.length() <= 0) {
            return false;
        }
        String strANB31q = p497q7.Lx1jI.aNB31q(getApplicationContext());
        CJRWalletUtility cJRWalletUtility = CJRWalletUtility.INSTANCE;
        Intrinsics.checkNotNull(strANB31q);
        return cJRWalletUtility.isFeatureCompatibleWithMinVersion(stringfromGTM, strANB31q);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void loadPostPaymentDealFragment(FragmentManager supportFragmentManager, int deals_fragment_container) {
        Intrinsics.checkNotNullParameter(supportFragmentManager, "supportFragmentManager");
        p333kq.RFQ3AA8 rfq3aa8 = new p333kq.RFQ3AA8();
        Bundle bundle = new Bundle();
        bundle.putInt("deal_type", 321);
        rfq3aa8.setArguments(bundle);
        supportFragmentManager.rtsRj().sMxPLer(0, 0).n84TFkA9(deals_fragment_container, rfq3aa8, p333kq.RFQ3AA8.gmzPK).zPJpxWz();
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void onAttachToFragmentForAddMoneyP2b(Activity mActivity, P2bAddMoneyInteractionListener p2bAddMoneyInteractionListener) {
        if (this.addMoneyHelper == null) {
            this.addMoneyHelper = new CJRAddMoneyHelper();
        }
        CJRAddMoneyHelper cJRAddMoneyHelper = this.addMoneyHelper;
        if (cJRAddMoneyHelper != null) {
            cJRAddMoneyHelper.onAttachToFragment(mActivity, new GU39Hcg(p2bAddMoneyInteractionListener));
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void onDetachFromFragment() {
        CJRAddMoneyHelper cJRAddMoneyHelper = this.addMoneyHelper;
        if (cJRAddMoneyHelper != null) {
            cJRAddMoneyHelper.onDetachFromFragment();
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void onP2bAdSlotItemClick(Item item, int position, boolean isItemClick, String className, String verticalId) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new HicDZW(item, position, className, verticalId, null), 3, null);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void onTransactionComplete(IStaticWidget sfWidget, Context context, FragmentManager supportFragmentManager, String mBankTransactionId, String mWalletTransactionId, String orderId, String verticalId) {
        p411nc.Gyx10a gyx10aEszJ2B0a;
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        if (net.one97.paytm.deeplink.RFQ3AA8.ivfTYNl() && (gyx10aEszJ2B0a = p411nc.JQAVH.eszJ2B0a()) != null && gyx10aEszJ2B0a.rpQQ1bZ(p514qp.MY3jR.P2B.getId(), 0)) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            gyx10aEszJ2B0a.unpHX((AppCompatActivity) context);
            O5Z56VT6.MY3jR mY3jR = new O5Z56VT6.MY3jR();
            if (mWalletTransactionId != null) {
                mY3jR.rjljd6i(mWalletTransactionId);
            }
            mY3jR.oZ7qYn("P2B");
            gyx10aEszJ2B0a.k85yoboL(mY3jR.eszJ2B0a(), new JQAVH(sfWidget));
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void openAddMoneyViaDeepLink(Activity context, Bundle bundle) {
        if (context != null) {
            handleDeepLink(context, AddMoneyDeepLinkConstant.INSTANCE.getADD_MONEY_WALLET_WITHOUT_AMOUNT(), bundle);
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void openH5(Activity activity, Bundle bundle, DuA2vx callback) {
        net.one97.paytm.deeplink.AAnYcst.q1ORKN(activity, bundle, callback);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void openKycDeeplink(Activity activity) {
        try {
            MY3jR.eszJ2B0a(activity, getUpgradeKycDeeplink("", "kyc", false, false));
        } catch (UnsupportedEncodingException e10) {
            e10.getMessage();
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void openPassBookViaDeepLink(Activity context, Bundle bundle) {
        if (context != null) {
            handleDeepLink(context, AddMoneyDeepLinkConstant.DL_OPEN_PB_WALLET, bundle);
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void perform2fa(Context context, com.paytmbank.walletnew.utilitycommon.PBServiceDelegate pbServiceDelegate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pbServiceDelegate, "pbServiceDelegate");
        Activity activity = (Activity) context;
        String stringfromGTM = getStringfromGTM("bank_2fa_client_id", "bank-oauth-androidapp-default-prod");
        if (stringfromGTM == null) {
            stringfromGTM = "";
        }
        String stringfromGTM2 = getStringfromGTM("bank_2fa_client_secret");
        String strMdZSo = p497q7.Lx1jI.mdZSo(activity);
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(activity);
        if (strMdZSo != null) {
            String jWTAuthToken = getJWTAuthToken(stringfromGTM, stringfromGTM2, strMdZSo);
            AL02fFI aL02fFI = AL02fFI.eszJ2B0a;
            PBAuthServiceV2 pBAuthServiceV2 = new PBAuthServiceV2();
            String stringfromGTM3 = getStringfromGTM("bank_2fa_scope", "login");
            if (stringfromGTM3 == null) {
                stringfromGTM3 = "";
            }
            pBAuthServiceV2.setScope(stringfromGTM3);
            pBAuthServiceV2.setRequestId(1234);
            pBAuthServiceV2.setClientId(stringfromGTM);
            if (jWTAuthToken == null) {
                jWTAuthToken = "";
            }
            pBAuthServiceV2.setJwToken(jWTAuthToken);
            pBAuthServiceV2.setUserToken(strZDWsfFRp);
            PBAuthServiceV2.PBUIService pBUIService = new PBAuthServiceV2.PBUIService();
            pBUIService.setTitle(activity.getString(R.string.fd_passcode_title, ""));
            pBUIService.setDescp(activity.getString(R.string.p2b_passocde_subtitle));
            pBAuthServiceV2.setUiService(pBUIService);
            String stringfromGTM4 = getStringfromGTM("bank_2fa_flow_type", SDKConstants.WALLET_FLOW_TYPE_BANK_AUTH);
            pBAuthServiceV2.setFlowType(stringfromGTM4 != null ? stringfromGTM4 : "");
            pBAuthServiceV2.setBankAuthDeb(true);
            pBAuthServiceV2.setDeviceBindingConfig(getDeviceBindingConfig(new Bundle()));
            Unit unit = Unit.INSTANCE;
            aL02fFI.zPJpxWz(activity, pBAuthServiceV2, new net.one97.paytm.p414p2b.AAnYcst(pbServiceDelegate), PBCommonNetworkCall.VerticalId.PB_WALLET);
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void reportError(Context context, PBNetworkCustomError volleyError, String error) {
        UvR31Td.rtsRj(context, Uax1Qkb.eszJ2B0a.dUI84(volleyError), error);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public ContextWrapper restringBase(Context newBase) {
        if (newBase != null) {
            return p563se.W7Cnq5.osx7Pl0E(newBase);
        }
        return null;
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void sendCustomEventScreenWithMap(String event, String screenValue, String key, String value, String verticalId, Context context) {
        net.one97.paytm.gtm.LNd998w.gGesuy64(event, screenValue, key, value, verticalId, context);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void sendCustomEventWithMap(String event, Map<String, Object> map, Context context) {
        Intrinsics.checkNotNullParameter(map, "map");
        net.one97.paytm.gtm.LNd998w.jwHWK(event, map, context);
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void sendGTMEvents(Context context, String eventCategory, String eventAction, String eventLabel, String label2, String value, String screenName, String verticalId) {
        net.one97.paytm.gtm.LNd998w.tLvuDX9(context, eventCategory, eventAction, eventLabel, label2, value, screenName, verticalId);
    }

    public final void setAddMoneyHelper(CJRAddMoneyHelper cJRAddMoneyHelper) {
        this.addMoneyHelper = cJRAddMoneyHelper;
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void showSessionTimeoutAlert(Activity context, String targetClassName, Bundle bundle, Exception error, boolean finishCurrent, boolean startActivityforResult) {
        if (context != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put("errorMsg", "Session Timed out");
            AddMoneyDataProvider addMoneyDataProviderEszJ2B0a = AddMoneyDataProvider.INSTANCE.eszJ2B0a();
            if (addMoneyDataProviderEszJ2B0a != null) {
                addMoneyDataProviderEszJ2B0a.sendSilentHawkEyeEvent(map);
            }
            BankTokenManager.INSTANCE.initiateBankPasscode(context, PBCommonNetworkCall.VerticalId.PB_WALLET, "", "", "", null, true, false);
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public void startPasscodeVerification(Activity activity, int requestCode, boolean isPasscodeSet, String amount, Bundle info) {
        String stringfromGTM;
        if (activity != null) {
            if (!isP2BBankDebSupportedVersion() ? (stringfromGTM = getStringfromGTM("p2b_2fa_cliend_id", "bank-oauth-wallet-prod")) == null : (stringfromGTM = getStringfromGTM("bank_p2b_2fa_cliend_id", AddMoneyConstants.WALLET_P2B_CLIENT_ID_FALLBACK)) == null) {
                stringfromGTM = "";
            }
            String stringfromGTM2 = isP2BBankDebSupportedVersion() ? getStringfromGTM("bank_p2b_2fa_client_secret", AddMoneyConstants.WALLET_P2B_SECRET_FALLBACK) : getStringfromGTM("p2b_2fa_client_secret");
            String strMdZSo = p497q7.Lx1jI.mdZSo(activity);
            String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(activity);
            Intrinsics.checkNotNull(strMdZSo);
            String jWTAuthToken = getJWTAuthToken(stringfromGTM, stringfromGTM2, strMdZSo);
            PasscodeSetStatus passcodeSetStatus = isPasscodeSet ? PasscodeSetStatus.PASSCODE_SET : PasscodeSetStatus.PASSCODE_NOT_SET;
            Bundle bundle = info == null ? new Bundle() : info;
            AL02fFI aL02fFI = AL02fFI.eszJ2B0a;
            PBAuthServiceV2 pBAuthServiceV2 = new PBAuthServiceV2();
            String stringfromGTM3 = getStringfromGTM("p2b_2fa_scope", SDKConstants.WALLET_SCOPE_BANK_AUTH);
            if (stringfromGTM3 == null) {
                stringfromGTM3 = "";
            }
            pBAuthServiceV2.setScope(stringfromGTM3);
            pBAuthServiceV2.setRequestId(requestCode);
            pBAuthServiceV2.setPasscodeExist(passcodeSetStatus);
            pBAuthServiceV2.setClientId(stringfromGTM);
            if (jWTAuthToken == null) {
                jWTAuthToken = "";
            }
            pBAuthServiceV2.setJwToken(jWTAuthToken);
            pBAuthServiceV2.setUserToken(strZDWsfFRp);
            String stringfromGTM4 = getStringfromGTM("p2b_2fa_flow_type", SDKConstants.WALLET_FLOW_TYPE_BANK_AUTH);
            if (stringfromGTM4 == null) {
                stringfromGTM4 = "";
            }
            pBAuthServiceV2.setFlowType(stringfromGTM4);
            PBAuthServiceV2.PBUIService pBUIService = new PBAuthServiceV2.PBUIService();
            pBUIService.setTitle(activity.getString(R.string.p2b_passocde_title, amount));
            pBUIService.setDescp(activity.getString(R.string.p2b_passocde_subtitle));
            pBAuthServiceV2.setUiService(pBUIService);
            pBAuthServiceV2.setBankAuthDeb(isP2BBankDebSupportedVersion());
            pBAuthServiceV2.setDeviceBindingConfig(getDeviceBindingConfig(bundle));
            Unit unit = Unit.INSTANCE;
            AL02fFI.qLLw0g(aL02fFI, activity, pBAuthServiceV2, new Lx1jI(), null, 8, null);
        }
    }

    @Override // com.paytmbank.walletnew.p2b.listener.IP2bInteractionListener
    public String getStringfromGTM(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        BankAppManager bankAppManagerAXYSYCVY = BankAppManager.INSTANCE.aXYSYCVY();
        if (str == null) {
            str = "";
        }
        return bankAppManagerAXYSYCVY.getString(key, str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class Lx1jI implements PBServiceDelegate {
        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onBankPasscodeBackPressed() {
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onSuccess(PBSucess pBSucess) {
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onError(boolean z10, PBFailure pBFailure) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class AAnYcst implements FetchPayOptionsListener {
        public final /* synthetic */ SendMoneyToBankDataSource.PaymentOptionsCallBack njNibPNp;

        public AAnYcst(SendMoneyToBankDataSource.PaymentOptionsCallBack paymentOptionsCallBack) {
            this.njNibPNp = paymentOptionsCallBack;
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onPaymentOptionsError() {
            SendMoneyToBankDataSource.PaymentOptionsCallBack paymentOptionsCallBack = this.njNibPNp;
            if (paymentOptionsCallBack != null) {
                paymentOptionsCallBack.onPaymentOptionsError();
            }
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onRequestEnd(CJPayMethodResponse cJPayMethodResponse, VpaFetch vpaFetch) {
            PaytmSDK.setResponse(cJPayMethodResponse, vpaFetch);
            SendMoneyToBankDataSource.PaymentOptionsCallBack paymentOptionsCallBack = this.njNibPNp;
            if (paymentOptionsCallBack != null) {
                paymentOptionsCallBack.onRequestEnd();
            }
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onRequestStart() {
            SendMoneyToBankDataSource.PaymentOptionsCallBack paymentOptionsCallBack = this.njNibPNp;
            if (paymentOptionsCallBack != null) {
                paymentOptionsCallBack.onRequestStart();
            }
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onPaymentOptionsReceived(CJPayMethodResponse cJPayMethodResponse) {
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onVpaReceived(VpaFetch vpaFetch) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class GU39Hcg implements IJRAddMoneyHelperListener {
        public final /* synthetic */ P2bAddMoneyInteractionListener njNibPNp;

        public GU39Hcg(P2bAddMoneyInteractionListener p2bAddMoneyInteractionListener) {
            this.njNibPNp = p2bAddMoneyInteractionListener;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public boolean isFromThirdPartyApp() {
            return false;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public boolean isManualPromoAppmanagerEnabled() {
            return false;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public boolean isOROffersFlowEnabled() {
            return false;
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void onAddMoneyInvalidAmountEntered(String str) {
            P2bAddMoneyInteractionListener p2bAddMoneyInteractionListener = this.njNibPNp;
            if (p2bAddMoneyInteractionListener != null) {
                p2bAddMoneyInteractionListener.onAddMoneyInvalidAmountEntered(str);
            }
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void onAddMoneyRequestComplete() {
            P2bAddMoneyInteractionListener p2bAddMoneyInteractionListener = this.njNibPNp;
            if (p2bAddMoneyInteractionListener != null) {
                p2bAddMoneyInteractionListener.onAddMoneyRequestComplete();
            }
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void onAddMoneyRequestStart() {
            P2bAddMoneyInteractionListener p2bAddMoneyInteractionListener = this.njNibPNp;
            if (p2bAddMoneyInteractionListener != null) {
                p2bAddMoneyInteractionListener.onAddMoneyRequestStart();
            }
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void onAddMoneyVerifyResponse(String str) {
            P2bAddMoneyInteractionListener p2bAddMoneyInteractionListener = this.njNibPNp;
            if (p2bAddMoneyInteractionListener != null) {
                p2bAddMoneyInteractionListener.onAddMoneyVerifyResponse(str);
            }
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void handlePromoClick(String str) {
        }

        @Override // com.paytmbank.walletnew.walletaddmoney.listeners.IJRAddMoneyHelperListener
        public void isExtraVerifyCall(boolean z10) {
        }
    }
}
