package net.one97.paytm.addmoney;

import Qa.AXWzg4r;
import Qa.JmXmcSi;
import Qa.NUIvmoc;
import Qa.O5Z56VT6;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.bankCommon.data.bankscope.BankTokenManager;
import com.paytmbank.commontools.appmanager.BankAppManager;
import com.paytmbank.contactDiscovery.p2pDiscovery.activities.PBMTExperienceScanSearchActivity;
import com.paytmbank.erroranalytics.network.PBHawkeyeErrorHandler;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import com.paytmbank.payments.bank.utils.BankAccountStatusManager;
import com.paytmbank.payments.bank.utils.PaymentBankConstants;
import com.paytmbank.paymentsBank.utils.DeeplinkManager;
import com.paytmbank.upgradeKyc.manager.KYCDataManager;
import com.paytmbank.upgradeKyc.utils.Utility;
import com.paytmbank.walletnew.coreModel.PBOrderSummary;
import com.paytmbank.walletnew.coreModel.PBPGTokenList;
import com.paytmbank.walletnew.coreModel.PBRechargePayment;
import com.paytmbank.walletnew.gv.contract.FetchPaymentListener;
import com.paytmbank.walletnew.gv.view.AddMoneyToGVActivity;
import com.paytmbank.walletnew.p2b.listener.P2bHelperListener;
import com.paytmbank.walletnew.p2b.listener.TwoFADeviceBindingListener;
import com.paytmbank.walletnew.passbook.beans.CJRSubWallet;
import com.paytmbank.walletnew.passbook.genericPassbook.activity.PassbookL2Activity;
import com.paytmbank.walletnew.passbook.main.entity.MultiSubWallet;
import com.paytmbank.walletnew.passbook.subWallet.PassbookSubwalletActivity;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.CJRAddMoneyHelper;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCStatus;
import com.paytmbank.walletnew.utilitycommon.CJRWalletKYCManager;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import com.paytmbank.walletnew.utilitycommon.P2BHelper;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import com.paytmbank.walletnew.utils.CasaAccountExistListener;
import com.paytmbank.walletnew.walletaddmoney.AddMoneyPromoCallbackListener;
import com.paytmbank.walletnew.walletaddmoney.listeners.IJRSendMoneyHelperListenerAddMoney;
import com.paytmbank.walletnew.walletaddmoney.newdesign.listeners.NameInitailizeListenerAddMoneyKYC;
import com.paytmbank.walletnew.walletaddmoney.restring.LangEntity;
import com.paytmbank.walletnew.walletaddmoney.toppb.view.AddMoneyToPPBActivity;
import com.paytmbank.walletnew.walletlanding.model.AMSubWallet;
import com.paytmbank.walletnew.walletlanding.view.AddMoneyNewActivity;
import easypay.manager.Constants;
import hby71.NwCF.cGjUweLtXwkulA;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.AJRAddMoneyPaymentActivity;
import net.one97.paytm.AJREmbedWebView;
import net.one97.paytm.AJRForgotPassword;
import net.one97.paytm.AJROrderSummaryActivity;
import net.one97.paytm.AJRRechargePaymentActivity;
import net.one97.paytm.AJRWebViewActivity;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.Mxizm49z;
import net.one97.paytm.R;
import net.one97.paytm.Uax1Qkb;
import net.one97.paytm.addmoney.AddMoneyDataProvider;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.CJRPGToken;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.deeplink.AL02fFI;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.homepage.helper.LE.lqJkkIVotwJU;
import net.one97.paytm.locale.storage.LocaleDBQuery;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.NativeSdkPromoHelper;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener;
import net.one97.paytm.nativesdk.app.VerifyPromoResultListener;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.instruments.upipush.pojo.VpaFetch;
import net.one97.paytm.nativesdk.orflow.interfaces.OnPromoActivityDestroyListener;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.nativesdk.orflow.promo.model.Request;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.utils.Ctz0A;
import net.one97.paytm.utils.H8UuVVi;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.UvR31Td;
import net.one97.paytm.utils.YcaGN;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p321ke.MY3jR;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0080\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ð\u00022\u00020\u0001:\u0002ñ\u0002B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J#\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b!\u0010\u0003J\u0011\u0010\"\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010#J\u001f\u0010(\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0018H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0018H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u0004\u0018\u00010\u00062\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b-\u0010.J/\u00104\u001a\u00020\r2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020/H\u0016¢\u0006\u0004\b6\u00107J/\u0010=\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u00062\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J)\u0010B\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\u0006\u0010?\u001a\u00020\u00062\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u0019\u0010D\u001a\u0004\u0018\u00010\u00062\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bF\u0010\u0016J\u0017\u0010I\u001a\u00020H2\u0006\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bI\u0010JJ\u001d\u0010L\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010K\u001a\u00020\u0010¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020%2\u0006\u0010N\u001a\u00020%H\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bQ\u0010\u0016Jy\u0010_\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020R2\u0006\u0010S\u001a\u00020\u00062\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020\u00062\u0006\u0010W\u001a\u00020\u00062\u0006\u0010X\u001a\u00020\u00062\u0006\u0010Y\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020\u00062\b\u0010[\u001a\u0004\u0018\u00010\u00062\u0006\u00109\u001a\u00020\u00062\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u00062\u0006\u0010^\u001a\u00020\u0010H\u0016¢\u0006\u0004\b_\u0010`J\u0011\u0010a\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\ba\u0010#J\u0019\u0010c\u001a\u00020\r2\b\u0010b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\be\u0010fJ'\u0010g\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020R2\u0006\u0010S\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u0001H\u0016¢\u0006\u0004\bg\u0010hJ'\u0010l\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010j\u001a\u00020i2\u0006\u0010k\u001a\u00020\u0010H\u0016¢\u0006\u0004\bl\u0010mJ3\u0010r\u001a\u00020\r2\u0006\u0010n\u001a\u00020\u00062\u0012\u0010p\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020/0o2\u0006\u0010q\u001a\u00020%H\u0016¢\u0006\u0004\br\u0010sJ%\u0010x\u001a\b\u0012\u0004\u0012\u00020w0v2\u0006\u0010t\u001a\u00020\u00062\u0006\u0010u\u001a\u00020\u0006H\u0016¢\u0006\u0004\bx\u0010yJ\u0017\u0010z\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\bz\u0010{J\u0017\u0010|\u001a\u00020\r2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b|\u0010}J\u0017\u0010~\u001a\u00020\r2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b~\u0010}J\u0017\u0010\u007f\u001a\u00020\r2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b\u007f\u0010}J\"\u0010\u0081\u0001\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\u0007\u0010\u0080\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0005\b\u0081\u0001\u0010)J\u0019\u0010\u0082\u0001\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0005\b\u0082\u0001\u0010{J\u0019\u0010\u0083\u0001\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0005\b\u0083\u0001\u0010{J\u0019\u0010\u0084\u0001\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0005\b\u0084\u0001\u0010{J\u0019\u0010\u0085\u0001\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0005\b\u0085\u0001\u0010fJ\u0019\u0010\u0086\u0001\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0005\b\u0086\u0001\u0010fJ\u0019\u0010\u0087\u0001\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0005\b\u0087\u0001\u0010fJ\u0019\u0010\u0088\u0001\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0005\b\u0088\u0001\u0010fJ\u0019\u0010\u0089\u0001\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0005\b\u0089\u0001\u0010{J\u0019\u0010\u008a\u0001\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0005\b\u008a\u0001\u0010fJ$\u0010\u008d\u0001\u001a\u000b\u0012\u0006\b\u0001\u0012\u00020\u00130\u008c\u00012\u0007\u0010\u008b\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0011\u0010\u008f\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u008f\u0001\u0010#J$\u0010\u0090\u0001\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020R2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0019\u0010\u0092\u0001\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020%H\u0016¢\u0006\u0005\b\u0092\u0001\u0010fJ\u001a\u0010\u0093\u0001\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020RH\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u001a\u0010\u0095\u0001\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0011\u0010\u0097\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0097\u0001\u0010#J\u0011\u0010\u0098\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0098\u0001\u0010#J\u001b\u0010\u009a\u0001\u001a\u00030\u0099\u00012\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J\u001b\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u00062\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0005\b\u009c\u0001\u0010.J\u0019\u0010\u009d\u0001\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0005\b\u009d\u0001\u0010\u0016J\u001a\u0010\u009e\u0001\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u0096\u0001J\u0012\u0010\u009f\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0011\u0010¡\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0005\b¡\u0001\u0010 J\u0011\u0010¢\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b¢\u0001\u0010#J\u001c\u0010¥\u0001\u001a\u00020\r2\b\u0010¤\u0001\u001a\u00030£\u0001H\u0016¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001a\u0010§\u0001\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0006\b§\u0001\u0010\u0096\u0001JA\u0010ª\u0001\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u00062\b\u0010A\u001a\u0004\u0018\u00010@2\u0010\u0010j\u001a\f\u0018\u00010£\u0001j\u0005\u0018\u0001`©\u0001H\u0016¢\u0006\u0006\bª\u0001\u0010«\u0001JW\u0010ª\u0001\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\t\u0010¨\u0001\u001a\u0004\u0018\u00010\u00062\b\u0010A\u001a\u0004\u0018\u00010@2\u0010\u0010j\u001a\f\u0018\u00010£\u0001j\u0005\u0018\u0001`©\u00012\t\u0010¬\u0001\u001a\u0004\u0018\u00010\u00102\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0006\bª\u0001\u0010®\u0001J\u001b\u0010¯\u0001\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0005\b¯\u0001\u0010\bJ$\u0010²\u0001\u001a\u00020\u00062\u0007\u0010°\u0001\u001a\u00020\u00062\u0007\u0010±\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001J$\u0010µ\u0001\u001a\u00020\u00062\u0007\u0010°\u0001\u001a\u00020\u00062\u0007\u0010´\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\bµ\u0001\u0010³\u0001J\u0012\u0010¶\u0001\u001a\u00020%H\u0016¢\u0006\u0006\b¶\u0001\u0010·\u0001J\u001b\u0010¹\u0001\u001a\u00030¸\u00012\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001d\u0010¼\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010»\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\b¼\u0001\u0010½\u0001J$\u0010¼\u0001\u001a\u00020\u00062\u0007\u0010»\u0001\u001a\u00020\u00062\u0007\u0010¾\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\b¼\u0001\u0010³\u0001J$\u0010¿\u0001\u001a\u00020\u00102\u0007\u0010»\u0001\u001a\u00020\u00062\u0007\u0010¾\u0001\u001a\u00020\u0010H\u0017¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u0013\u0010Á\u0001\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0005\bÁ\u0001\u0010#J$\u0010Â\u0001\u001a\u00020\u00102\u0007\u0010»\u0001\u001a\u00020\u00062\u0007\u0010¾\u0001\u001a\u00020\u0010H\u0016¢\u0006\u0006\bÂ\u0001\u0010À\u0001J\u0011\u0010Ã\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\bÃ\u0001\u0010#J\u001b\u0010Ä\u0001\u001a\u00020\u00182\u0007\u0010»\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J$\u0010Ä\u0001\u001a\u00020\u00182\u0007\u0010»\u0001\u001a\u00020\u00062\u0007\u0010¾\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0006\bÄ\u0001\u0010Æ\u0001J\"\u0010Ç\u0001\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\u0006\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0080\u0001\u0010Ó\u0001\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\u0007\u0010É\u0001\u001a\u00020\u00062\u0007\u0010Ê\u0001\u001a\u00020\u00062\u001d\u0010Í\u0001\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0018\u00010Ë\u0001j\u000b\u0012\u0004\u0012\u00020\u0006\u0018\u0001`Ì\u00012\t\u0010Î\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010Ï\u0001\u001a\u00020\u00062\u0007\u0010Ð\u0001\u001a\u00020\u00062\u0016\u0010Ò\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010Ñ\u0001H\u0016¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001Ja\u0010×\u0001\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\u0007\u0010É\u0001\u001a\u00020\u00062\u0007\u0010Ê\u0001\u001a\u00020\u00062\t\u0010Õ\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010Ö\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010Î\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010Ï\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010Ð\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\b×\u0001\u0010Ø\u0001J,\u0010Ú\u0001\u001a\u00020\r2\u0007\u0010Ï\u0001\u001a\u00020\u00062\u0007\u0010Ù\u0001\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0006\bÚ\u0001\u0010Û\u0001J>\u0010Þ\u0001\u001a\u00020\r2\u0007\u0010Ü\u0001\u001a\u00020\u00062\u0007\u0010Ý\u0001\u001a\u00020\u00062\u0007\u0010»\u0001\u001a\u00020\u00062\u0007\u0010Î\u0001\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0006\bÞ\u0001\u0010ß\u0001J\u001a\u0010á\u0001\u001a\u00020\r2\u0007\u0010à\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\bá\u0001\u0010\u0016JD\u0010ã\u0001\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010%2\b\u0010W\u001a\u0004\u0018\u00010\u00062\b\u0010[\u001a\u0004\u0018\u00010\u00062\u0007\u0010â\u0001\u001a\u00020\u00102\t\u0010Î\u0001\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0006\bã\u0001\u0010ä\u0001J!\u0010å\u0001\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0005\bå\u0001\u0010\u000fJ.\u0010ç\u0001\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0007\u0010â\u0001\u001a\u00020\u00102\t\u0010æ\u0001\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0006\bç\u0001\u0010è\u0001J\u001a\u0010é\u0001\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020RH\u0016¢\u0006\u0006\bé\u0001\u0010\u0094\u0001J.\u0010ì\u0001\u001a\u00020\r2\b\u0010q\u001a\u0004\u0018\u00010%2\u0006\u0010\n\u001a\u00020\t2\b\u0010ë\u0001\u001a\u00030ê\u0001H\u0016¢\u0006\u0006\bì\u0001\u0010í\u0001J2\u0010ò\u0001\u001a\u00020\r2\t\u0010î\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010ï\u0001\u001a\u0004\u0018\u00010%2\b\u0010ñ\u0001\u001a\u00030ð\u0001H\u0016¢\u0006\u0006\bò\u0001\u0010ó\u0001J0\u0010ò\u0001\u001a\u00020\r2\t\u0010î\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010ô\u0001\u001a\u00020\u00132\b\u0010ñ\u0001\u001a\u00030ð\u0001H\u0016¢\u0006\u0006\bò\u0001\u0010õ\u0001J\u0011\u0010ö\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\bö\u0001\u0010\u0003J%\u0010ú\u0001\u001a\u00020\r2\b\u0010ø\u0001\u001a\u00030÷\u00012\u0007\u0010ù\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0006\bú\u0001\u0010û\u0001Jo\u0010\u0082\u0002\u001a\u0005\u0018\u00010\u0081\u00022\t\u0010ü\u0001\u001a\u0004\u0018\u00010/2\u0006\u0010&\u001a\u00020%2\b\u0010ø\u0001\u001a\u00030÷\u00012\t\u0010ý\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010æ\u0001\u001a\u0004\u0018\u00010/2\t\u0010´\u0001\u001a\u0004\u0018\u00010\u00062\u0007\u0010Ð\u0001\u001a\u00020\u00062\b\u0010ÿ\u0001\u001a\u00030þ\u00012\u0007\u0010\u0080\u0002\u001a\u00020\u0006H\u0016¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J\u0011\u0010\u0084\u0002\u001a\u00020\u0010H\u0016¢\u0006\u0005\b\u0084\u0002\u0010 J#\u0010\u0085\u0002\u001a\u00020\u00102\u0007\u0010ô\u0001\u001a\u00020%2\u0006\u0010j\u001a\u00020iH\u0016¢\u0006\u0006\b\u0085\u0002\u0010\u0086\u0002J\u001a\u0010\u0087\u0002\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0006\b\u0087\u0002\u0010½\u0001J%\u0010\u008a\u0002\u001a\u00020\r2\u0007\u0010ô\u0001\u001a\u00020\u00132\b\u0010\u0089\u0002\u001a\u00030\u0088\u0002H\u0016¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002J.\u0010\u0090\u0002\u001a\u00020\r2\b\u0010\u008d\u0002\u001a\u00030\u008c\u00022\b\u0010\u008f\u0002\u001a\u00030\u008e\u00022\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0006\b\u0090\u0002\u0010\u0091\u0002J$\u0010\u0093\u0002\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\b\u0010\u0092\u0002\u001a\u00030\u008c\u0002H\u0016¢\u0006\u0006\b\u0093\u0002\u0010\u0094\u0002J1\u0010\u0098\u0002\u001a\u00020\r2\n\u0010\u0096\u0002\u001a\u0005\u0018\u00010\u0095\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010%2\u0007\u0010\u0097\u0002\u001a\u00020\u0006H\u0016¢\u0006\u0006\b\u0098\u0002\u0010\u0099\u0002J:\u0010\u009b\u0002\u001a\u00020\r2\n\u0010\u0096\u0002\u001a\u0005\u0018\u00010\u0095\u00022\b\u0010&\u001a\u0004\u0018\u00010%2\u0007\u0010\u009a\u0002\u001a\u00020\u00182\u0007\u0010\u0097\u0002\u001a\u00020\u0006H\u0016¢\u0006\u0006\b\u009b\u0002\u0010\u009c\u0002J:\u0010\u009d\u0002\u001a\u00020\r2\n\u0010\u0096\u0002\u001a\u0005\u0018\u00010\u0095\u00022\b\u0010&\u001a\u0004\u0018\u00010%2\u0007\u0010\u009a\u0002\u001a\u00020\u00182\u0007\u0010\u0097\u0002\u001a\u00020\u0006H\u0016¢\u0006\u0006\b\u009d\u0002\u0010\u009c\u0002J3\u0010 \u0002\u001a\u00020\r2\u0007\u0010\u009e\u0002\u001a\u00020\u00062\u0007\u0010\u0097\u0002\u001a\u00020\u00062\r\u0010\u009f\u0002\u001a\b0£\u0001j\u0003`©\u0001H\u0016¢\u0006\u0006\b \u0002\u0010¡\u0002J%\u0010¢\u0002\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u00132\u0007\u0010Ï\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\b¢\u0002\u0010£\u0002J-\u0010¥\u0002\u001a\u00020\r2\u0007\u0010¤\u0002\u001a\u00020\u00062\u0007\u0010»\u0001\u001a\u00020\u00062\u0007\u0010Î\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\b¥\u0002\u0010¦\u0002J.\u0010«\u0002\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\b\u0010¨\u0002\u001a\u00030§\u00022\b\u0010ª\u0002\u001a\u00030©\u0002H\u0016¢\u0006\u0006\b«\u0002\u0010¬\u0002J9\u0010\u0082\u0002\u001a\u00030\u0081\u00022\u0006\u0010&\u001a\u00020%2\b\u0010ø\u0001\u001a\u00030÷\u00012\u0007\u0010ý\u0001\u001a\u00020\u00062\t\u0010æ\u0001\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0006\b\u0082\u0002\u0010\u00ad\u0002J%\u0010°\u0002\u001a\u00020\r2\u0007\u0010ï\u0001\u001a\u00020%2\b\u0010¯\u0002\u001a\u00030®\u0002H\u0016¢\u0006\u0006\b°\u0002\u0010±\u0002J\u0015\u0010³\u0002\u001a\u0005\u0018\u00010²\u0002H\u0016¢\u0006\u0006\b³\u0002\u0010´\u0002J\u0019\u0010µ\u0002\u001a\u00020\u00102\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0005\bµ\u0002\u0010{J\u0012\u0010¶\u0002\u001a\u00020\u0018H\u0016¢\u0006\u0006\b¶\u0002\u0010 \u0001J\u0011\u0010·\u0002\u001a\u00020\u0006H\u0016¢\u0006\u0005\b·\u0002\u0010#J,\u0010º\u0002\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\b\u0010¹\u0002\u001a\u00030¸\u0002H\u0016¢\u0006\u0006\bº\u0002\u0010»\u0002J$\u0010¾\u0002\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010½\u0002\u001a\u00030¼\u0002H\u0016¢\u0006\u0006\b¾\u0002\u0010¿\u0002J\"\u0010À\u0002\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0006\bÀ\u0002\u0010Á\u0002J:\u0010Ä\u0002\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\t\u0010Â\u0002\u001a\u0004\u0018\u00010\u00182\t\u0010Ã\u0002\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0006\bÄ\u0002\u0010Å\u0002J-\u0010Ç\u0002\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0007\u0010Æ\u0002\u001a\u00020\u001aH\u0016¢\u0006\u0006\bÇ\u0002\u0010È\u0002J\u0011\u0010É\u0002\u001a\u00020\u0006H\u0016¢\u0006\u0005\bÉ\u0002\u0010#J\u0011\u0010Ê\u0002\u001a\u00020\u0010H\u0016¢\u0006\u0005\bÊ\u0002\u0010 J8\u0010Í\u0002\u001a\u00020\r2$\u0010j\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060Ë\u0002j\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`Ì\u0002H\u0016¢\u0006\u0006\bÍ\u0002\u0010Î\u0002JI\u0010Ð\u0002\u001a\u00020\r2$\u0010j\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060Ë\u0002j\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006`Ì\u00022\u0007\u0010Ï\u0002\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0006\bÐ\u0002\u0010Ñ\u0002J\u0019\u0010Ó\u0002\u001a\u00020\r2\u0007\u0010Ò\u0002\u001a\u00020/¢\u0006\u0006\bÓ\u0002\u0010Ô\u0002J\u0015\u0010Õ\u0002\u001a\u0007\u0012\u0002\b\u00030\u008c\u0001¢\u0006\u0006\bÕ\u0002\u0010Ö\u0002J\"\u0010Ø\u0002\u001a\u00020\r2\u0007\u0010Ò\u0002\u001a\u00020/2\u0007\u0010×\u0002\u001a\u00020\u0006¢\u0006\u0006\bØ\u0002\u0010Ù\u0002J\u0015\u0010Ú\u0002\u001a\u0007\u0012\u0002\b\u00030\u008c\u0001¢\u0006\u0006\bÚ\u0002\u0010Ö\u0002J\u0015\u0010Û\u0002\u001a\u0007\u0012\u0002\b\u00030\u008c\u0001¢\u0006\u0006\bÛ\u0002\u0010Ö\u0002R,\u0010Ý\u0002\u001a\u0005\u0018\u00010Ü\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÝ\u0002\u0010Þ\u0002\u001a\u0006\bß\u0002\u0010à\u0002\"\u0006\bá\u0002\u0010â\u0002R\u001e\u0010ã\u0002\u001a\u00020\u00068\u0006X\u0086D¢\u0006\u000f\n\u0006\bã\u0002\u0010ä\u0002\u001a\u0005\bå\u0002\u0010#R\u001c\u0010ç\u0002\u001a\u0005\u0018\u00010æ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0002\u0010è\u0002R3\u0010ê\u0002\u001a\f\u0012\u0005\u0012\u00030¸\u0002\u0018\u00010é\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bê\u0002\u0010ë\u0002\u001a\u0006\bì\u0002\u0010í\u0002\"\u0006\bî\u0002\u0010ï\u0002¨\u0006ò\u0002"}, d2 = {"Lnet/one97/paytm/addmoney/AddMoneyDataProvider;", "Lcom/paytmbank/walletnew/utilitycommon/IAddMoneyListener;", "<init>", "()V", "Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;", "tokenList", "", "getPgTokenV2", "(Lcom/paytmbank/walletnew/coreModel/PBPGTokenList;)Ljava/lang/String;", "Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;", "rechargePayment", "Landroid/content/Intent;", SDKConstants.PUSH_FROM_INTENT, "", "initPostVerifyNativePGFlowV2", "(Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;Landroid/content/Intent;)V", "", "isNativePGEnabled", "(Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;)Z", "Landroid/app/Activity;", "activity", "showProgressBar", "(Landroid/app/Activity;)V", "hideProgressBar", "", "passbookType", "Lcom/paytmbank/walletnew/walletlanding/model/AMSubWallet;", "amSubWallet", "Lcom/paytmbank/walletnew/passbook/main/entity/MultiSubWallet;", "getPassbookWallet", "(Ljava/lang/Integer;Lcom/paytmbank/walletnew/walletlanding/model/AMSubWallet;)Lcom/paytmbank/walletnew/passbook/main/entity/MultiSubWallet;", "checkNoKycUser", "()Z", "clearBankToken", "getClientForForP4bApp", "()Ljava/lang/String;", "getApplicationId", "Landroid/content/Context;", "context", "transactionStatus", "createFDActivity", "(Landroid/content/Context;I)V", "message", "getString", "(I)Ljava/lang/String;", "getResourceId", "(Landroid/content/Context;)Ljava/lang/String;", "", "objects", SDKConstants.ADD_MONEY_AMOUNT, "inSendMoneyInsufficientBalanceError", "uniqRef", "addMoneyForInsufficientBalanceError", "(Ljava/lang/Object;Ljava/lang/String;ZLjava/lang/String;)V", "initCJRAddmoneyHelper", "()Ljava/lang/Object;", "", "amount", "reqUrl", "Lcom/paytmbank/walletnew/walletaddmoney/AddMoneyPromoCallbackListener;", "addMoneyPromoCallbackListener", "initApplyPromoFlow", "(Landroid/content/Context;DLjava/lang/String;Lcom/paytmbank/walletnew/walletaddmoney/AddMoneyPromoCallbackListener;)V", "url", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "handleDeepLink", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V", "getHomeTabUrL", "(Ljava/lang/Object;)Ljava/lang/String;", "getPaymentsBankBaseOpenAccountActivityIntent", "response", "Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "jsonToModel", "(Ljava/lang/String;)Lcom/paytmbank/networkmodule/model/PBNetworkDataModel;", "syncData", "launchContact", "(Landroid/app/Activity;Z)V", "newBase", "wrapContext", "(Landroid/content/Context;)Landroid/content/Context;", "startWalletAddAndFinishCurrent", "Landroidx/fragment/app/FragmentActivity;", "p2B_transfer", "Lcom/paytmbank/walletnew/walletaddmoney/listeners/IJRSendMoneyHelperListenerAddMoney;", "listenerIAddMoneyListener", "nickName", "senderName", Constants.EVENTS_BANK_NAME, "ifscCode", "cleanAccountNumber", "contactNo", "comment", "commissionValue", "isWalletSelected", "onSendMoney", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/paytmbank/walletnew/walletaddmoney/listeners/IJRSendMoneyHelperListenerAddMoney;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getBankSSOToken", "passcodeToken", "handlePasscodeSuccessForP2B", "(Ljava/lang/String;)V", "getIntentForAJRAddMoneyNativeActivity", "(Landroid/content/Context;)Landroid/content/Intent;", "onAttachToFragment", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Lcom/paytmbank/walletnew/utilitycommon/IAddMoneyListener;)V", "Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;", AddMoneyConstants.THIRD_PARTY_ERROR, "errorMail", "reportError", "(Landroid/app/Activity;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;Z)Z", "gtmEventWalletError", "", Item.CTA_URL_TYPE_MAP, "applicationContext", "sendCustomEventWithMap", "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V", "lang", "stringKey", "", "Lcom/paytmbank/walletnew/walletaddmoney/restring/LangEntity;", "getDataList", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "getIsPaymentBankuser", "(Landroid/content/Context;)Z", "setIsAccStatusNotApplied", "(Landroid/content/Context;)V", "setAccountStatusprocessing", "setBankAccStatusissued", "numVal", "setBankAccstatus", "getISPBCUStomer", "getISBankAccountIsuued", "getIsuserpasswordSet", "getIntentForAddBankActivity", "getAJREmbedWebViewIntent", "getIntentForAJRAccountActivity", "getIntentForAJRAutomaticSubscriptionList", "isMinKycDone", "getIntentForAJRAuthActivity", "name", "Ljava/lang/Class;", "getClassName", "(Ljava/lang/String;)Ljava/lang/Class;", "getJsonOfRiskExtendedInfo", "getIntentForAJRCSTOrderIssues", "(Landroidx/fragment/app/FragmentActivity;Landroid/os/Bundle;)V", "getIntentForAJRMainActivity", "getAJRAuthActivityIntent", "(Landroidx/fragment/app/FragmentActivity;)Landroid/content/Intent;", "getIntentForAJRWebViewActivity", "(Landroid/app/Activity;)Landroid/content/Intent;", "getBankRSA", "getClientId", "", "getWalletTokenExpireTime", "(Landroid/content/Context;)J", "getWalletSSOToken", "getAJRSetPasscodeIntent", "getAJRForgotpasswordIntent", "getKYCUserStatus", "()I", "getIsMinKyc", "getDeeplinkScheme", "Ljava/lang/Exception;", "exception", "logCrash", "(Ljava/lang/Exception;)V", "getIntentForAJRRechargePaymentActivity", "targetClassName", "Lkotlin/Exception;", "showSessionTimeoutAlert", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Exception;)V", "finishCurrent", "startActivityForResult", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Exception;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getPgToken", "mid", SFMiYa.EXTRA_INTENT_ORDER_ID, "getFetchPay", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "orderId", "getBinDetails", "getApplicationContext", "()Landroid/content/Context;", "Landroid/content/ContextWrapper;", "getBaseContext", "(Landroid/content/Context;)Landroid/content/ContextWrapper;", "key", "getStringfromGTM", "(Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "getBooleanfromGTM", "(Ljava/lang/String;Z)Z", "getBuildConfigBuildType", "getBooleanValueFromGTM", "getChildSiteId", "getIntfromGTM", "(Ljava/lang/String;)I", "(Ljava/lang/String;I)I", "checkDeepLinking", "(Landroid/content/Context;Ljava/lang/String;)V", "category", "action", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "value", "screenName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "", "customMap", "sendNewCustomGTMEventsWithMultipleLabel", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "label1", "label2", "sendNewCustomGTMEvents", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "vertical", "sendOpenScreenWithDeviceInfo", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", GAUtil.EVENT, "screenValue", "sendCustomEventScreenWithMap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "ctx", "callLoginActivity", "b", "setRiskExtendedInfo", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "initPostVerifyNativePGFlow", "o", "performSignOut", "(Landroid/app/Activity;ZLjava/lang/Object;)V", "getAJROrderSummaryActivity", "Lcom/paytmbank/walletnew/gv/contract/FetchPaymentListener;", "fetchPaymentListener", "fetchpaymentOptions", "(Landroid/content/Context;Lcom/paytmbank/walletnew/coreModel/PBRechargePayment;Lcom/paytmbank/walletnew/gv/contract/FetchPaymentListener;)V", SDKConstants.KEY_SSO_TOKEN, "mContext", "Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;", "paytmCommonApiListener", "getWalletToken", "(Ljava/lang/String;Landroid/content/Context;Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;)V", "mActivity", "(Ljava/lang/String;Landroid/app/Activity;Lcom/paytmbank/networkmodule/listener/PBNetworkCommonApiListener;)V", "clearRiskInformationController", "Landroidx/fragment/app/FragmentManager;", "supportFragmentManager", "deals_fragment_container", "loadPostPaymentDealFragment", "(Landroidx/fragment/app/FragmentManager;I)V", "sfWidget", "mBankTransactionId", "Lqp/MY3jR;", TxnTagBottomSheetV3.TRANSACTION_TYPE, SFMiYa.SELLAR_S2, "Landroid/view/View;", "onTransactionComplete", "(Ljava/lang/Object;Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lqp/MY3jR;Ljava/lang/String;)Landroid/view/View;", "p4BApp", "checkErrorCode", "(Landroid/content/Context;Lcom/paytmbank/networkmodule/model/PBNetworkCustomError;)Z", "initPreVerifyNativePGFlow", "Lnet/one97/paytm/common/entity/shopping/CJRCart;", "cart", "sendRechargeCheckOutEvent", "(Landroid/app/Activity;Lnet/one97/paytm/common/entity/shopping/CJRCart;)V", "Lcom/paytmbank/walletnew/coreModel/PBOrderSummary;", "orderSummary", "Lnet/one97/paytm/Mxizm49z;", "mPaytmAssistGAEventsData", "sendPaytmAssistGAEvents", "(Lcom/paytmbank/walletnew/coreModel/PBOrderSummary;Lnet/one97/paytm/Mxizm49z;Landroid/content/Context;)V", "mOrderSummary", "saveTransactionId", "(Landroid/content/Context;Lcom/paytmbank/walletnew/coreModel/PBOrderSummary;)V", "Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;", TooltipItemAddressModel.TYPE_ITEM, "s", "navigateScreenByUrlType", "(Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;Landroid/content/Context;Ljava/lang/String;)V", "i", "sendPromotionClickforevents", "(Lnet/one97/paytm/common/entity/shopping/CJRHomePageItem;Landroid/content/Context;ILjava/lang/String;)V", "sendPromotionImpression", "restringResources", "e", "logCrashlyticsException", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V", "logoutBank", "(Landroid/app/Activity;Ljava/lang/String;)V", "currentLang", "saveData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/widget/LinearLayout;", "tabContainer", "Landroid/view/View$OnClickListener;", "viewClickListener", "addBottomBarTab", "(Landroid/content/Context;Landroid/widget/LinearLayout;Landroid/view/View$OnClickListener;)V", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Ljava/lang/Object;)Landroid/view/View;", "Lcom/paytmbank/walletnew/walletaddmoney/newdesign/listeners/NameInitailizeListenerAddMoneyKYC;", "nameInitailizeListner", "getKycName", "(Landroid/content/Context;Lcom/paytmbank/walletnew/walletaddmoney/newdesign/listeners/NameInitailizeListenerAddMoneyKYC;)V", "Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "getPassCodeVerticalID", "()Lcom/paytmbank/networkmodule/PBCommonNetworkCall$VerticalId;", "onAddMoneyCardClick", "getSignInReqCode", "getSiteId", "Lcom/paytmbank/walletnew/utilitycommon/CJRAddMoneyHelper;", "addMoneyHelper", "invokePaymentDeferred", "(Landroid/app/Activity;Landroid/content/Intent;Lcom/paytmbank/walletnew/utilitycommon/CJRAddMoneyHelper;)V", "Lcom/paytmbank/walletnew/utils/CasaAccountExistListener;", "accountListener", "isCasaAccountExist", "(Landroid/app/Activity;Lcom/paytmbank/walletnew/utils/CasaAccountExistListener;)V", "verifyPasscodeActivity", "(Landroid/app/Activity;Landroid/content/Intent;)V", "wId", AddMoneyDeepLinkConstant.QUERY_PARAMETER_ISSUER_ID, "openGenericPassbook", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "wallet", "openOldPassbook", "(Landroid/content/Context;Ljava/lang/Integer;Lcom/paytmbank/walletnew/walletlanding/model/AMSubWallet;)V", "getBuildConfigVersionName", "isStaging", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "sendSilentHawkEyeEvent", "(Ljava/util/HashMap;)V", "title", "sendHawkEyeWithAlertEvent", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;)V", "obj", "onDetachFromFragment", "(Ljava/lang/Object;)V", "getIntentForAJrBankActivity", "()Ljava/lang/Class;", "amountString", "addMoney", "(Ljava/lang/Object;Ljava/lang/String;)V", "getAddmoneyToGvActivity", "getWalletAddMoneyActivity", "Lcom/paytmbank/walletnew/utilitycommon/P2BHelper;", "mSendMoneyToBankHelper", "Lcom/paytmbank/walletnew/utilitycommon/P2BHelper;", "getMSendMoneyToBankHelper", "()Lcom/paytmbank/walletnew/utilitycommon/P2BHelper;", "setMSendMoneyToBankHelper", "(Lcom/paytmbank/walletnew/utilitycommon/P2BHelper;)V", "notImplmented", "Ljava/lang/String;", "getNotImplmented", "Landroid/app/Dialog;", "mProgressDialog", "Landroid/app/Dialog;", "Ljava/lang/ref/WeakReference;", "addMoneyHelperRef", "Ljava/lang/ref/WeakReference;", "getAddMoneyHelperRef", "()Ljava/lang/ref/WeakReference;", "setAddMoneyHelperRef", "(Ljava/lang/ref/WeakReference;)V", "Companion", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AddMoneyDataProvider implements IAddMoneyListener {
    private static AddMoneyDataProvider mInstance;
    private WeakReference<CJRAddMoneyHelper> addMoneyHelperRef;
    private Dialog mProgressDialog;
    private P2BHelper mSendMoneyToBankHelper;
    private final String notImplmented = "not implemented";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[CJRWWalletKYCStatus.values().length];
            try {
                iArr[CJRWWalletKYCStatus.FULL_KYC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CJRWWalletKYCStatus.MIN_KYC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class Bv3FS implements p411nc.LNd998w {
        public final /* synthetic */ Object eszJ2B0a;

        public Bv3FS(Object obj) {
            this.eszJ2B0a = obj;
        }

        @Override // p411nc.LNd998w
        public void aXYSYCVY(String str) {
            Object obj = this.eszJ2B0a;
            if (obj != null) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.storefront.widgets.blueprints.IStaticWidget");
                IStaticWidget iStaticWidget = (IStaticWidget) obj;
                if (str == null) {
                    str = "cashback";
                }
                iStaticWidget.animateView(str);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class GU39Hcg implements PaytmCommonApiListener {
        public final /* synthetic */ PBNetworkCommonApiListener njNibPNp;

        public GU39Hcg(PBNetworkCommonApiListener pBNetworkCommonApiListener) {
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
            Intrinsics.checkNotNull(pBNetworkDataModelIvfTYNl, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkDataModel");
            Intrinsics.checkNotNull(pBNetworkCustomErrorOsx7Pl0E, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkCustomError");
            pBNetworkCommonApiListener.handleErrorCode(i10, pBNetworkDataModelIvfTYNl, pBNetworkCustomErrorOsx7Pl0E);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel ijrPaytmDataModel) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            this.njNibPNp.onApiSuccess(Uax1Qkb.eszJ2B0a.eszJ2B0a(ijrPaytmDataModel));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class HicDZW implements VerifyPromoCallbackListener {
        public final /* synthetic */ AddMoneyPromoCallbackListener eszJ2B0a;

        public HicDZW(AddMoneyPromoCallbackListener addMoneyPromoCallbackListener) {
            this.eszJ2B0a = addMoneyPromoCallbackListener;
        }

        @Override // net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener
        public void clearPromoCode(String str, PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener) {
            this.eszJ2B0a.clearPromoCode(str, applyAnotherOfferListener);
        }

        @Override // net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener
        public void onPaymentIntentSelected(String str, ArrayList arrayList, String str2, VerifyPromoResultListener verifyPromoResultListener) {
            this.eszJ2B0a.onPaymentIntentSelected(str, arrayList, str2, verifyPromoResultListener);
        }

        @Override // net.one97.paytm.nativesdk.app.VerifyPromoCallbackListener
        public void onPromoSelected(String str, int i10, String str2, VerifyPromoResultListener verifyPromoResultListener) {
            this.eszJ2B0a.onPromoSelected(str, i10, str2, verifyPromoResultListener);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class JQAVH implements BankAccountStatusManager.NewBankAccStatusListener {
        public final /* synthetic */ CasaAccountExistListener eszJ2B0a;

        public JQAVH(CasaAccountExistListener casaAccountExistListener) {
            this.eszJ2B0a = casaAccountExistListener;
        }

        @Override // com.paytmbank.payments.bank.utils.BankAccountStatusManager.NewBankAccStatusListener
        public void networkNotAvailable() {
            CasaAccountExistListener casaAccountExistListener = this.eszJ2B0a;
            if (casaAccountExistListener != null) {
                casaAccountExistListener.casaAccountError(AddMoneyConstants.THIRD_PARTY_ERROR);
            }
        }

        @Override // com.paytmbank.payments.bank.utils.BankAccountStatusManager.NewBankAccStatusListener
        public void onAccStatusFailure(PBNetworkCustomError pBNetworkCustomError) {
            CasaAccountExistListener casaAccountExistListener = this.eszJ2B0a;
            if (casaAccountExistListener != null) {
                casaAccountExistListener.casaAccountError(AddMoneyConstants.THIRD_PARTY_ERROR);
            }
        }

        @Override // com.paytmbank.payments.bank.utils.BankAccountStatusManager.NewBankAccStatusListener
        public void onAccStatusSuccess(String str, boolean z10, String str2) {
            CasaAccountExistListener casaAccountExistListener = this.eszJ2B0a;
            if (casaAccountExistListener != null) {
                casaAccountExistListener.isCasaAccountExist(z10, str2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w implements DuA2vx {
        public final /* synthetic */ FragmentActivity vo5p9AUA;

        public LNd998w(FragmentActivity fragmentActivity) {
            this.vo5p9AUA = fragmentActivity;
        }

        @Override // net.one97.paytm.DuA2vx
        public void dismiss() {
            AddMoneyDataProvider.this.hideProgressBar();
        }

        @Override // net.one97.paytm.DuA2vx
        public void show() {
            AddMoneyDataProvider.this.showProgressBar(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class Lx1jI implements P2bHelperListener {
        public final /* synthetic */ IJRSendMoneyHelperListenerAddMoney gmzPK;
        public final /* synthetic */ FragmentActivity vo5p9AUA;

        public Lx1jI(FragmentActivity fragmentActivity, IJRSendMoneyHelperListenerAddMoney iJRSendMoneyHelperListenerAddMoney) {
            this.vo5p9AUA = fragmentActivity;
            this.gmzPK = iJRSendMoneyHelperListenerAddMoney;
        }

        @Override // com.paytmbank.walletnew.p2b.listener.P2bHelperListener
        public void onMoneySent(PBNetworkDataModel pBNetworkDataModel) {
            this.gmzPK.onMoneySent(pBNetworkDataModel);
        }

        @Override // com.paytmbank.walletnew.p2b.listener.P2bHelperListener
        public void onSendMoneyRequestComplete() {
            this.gmzPK.onSendMoneyRequestComplete();
        }

        @Override // com.paytmbank.walletnew.p2b.listener.P2bHelperListener
        public void onSendMoneyRequestStart() {
            this.gmzPK.onSendMoneyRequestStart();
        }

        @Override // com.paytmbank.walletnew.p2b.listener.P2bHelperListener
        public void onSessionTimeOut() {
            AddMoneyDataProvider addMoneyDataProvider = AddMoneyDataProvider.this;
            FragmentActivity fragmentActivity = this.vo5p9AUA;
            addMoneyDataProvider.showSessionTimeoutAlert(fragmentActivity, fragmentActivity.getClass().getCanonicalName(), null, null, Boolean.TRUE, Boolean.FALSE);
        }

        @Override // com.paytmbank.walletnew.p2b.listener.P2bHelperListener
        public void openPbAuthFlow(boolean z10, String str, Bundle bundle) {
            P2bListenerProvider.INSTANCE.getP2bInteractionListener().startPasscodeVerification(this.vo5p9AUA, 1234, z10, str, bundle);
        }

        @Override // com.paytmbank.walletnew.p2b.listener.P2bHelperListener
        public void openPbDeviceBindingFlow(Activity activity, Bundle bundle, TwoFADeviceBindingListener twoFADeviceBindingListener) {
            if (activity != null) {
                P2bListenerProvider.INSTANCE.getP2bInteractionListener().checkForDeviceBinding(activity, bundle, twoFADeviceBindingListener);
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.addmoney.AddMoneyDataProvider$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY() {
            if (AddMoneyDataProvider.mInstance == null) {
                AddMoneyDataProvider.mInstance = new AddMoneyDataProvider();
            }
            AddMoneyListenerProvider.Companion companion = AddMoneyListenerProvider.INSTANCE;
            AddMoneyDataProvider addMoneyDataProvider = AddMoneyDataProvider.mInstance;
            Intrinsics.checkNotNull(addMoneyDataProvider);
            companion.init(addMoneyDataProvider);
        }

        public final AddMoneyDataProvider eszJ2B0a() {
            return AddMoneyDataProvider.mInstance;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd implements DuA2vx {
        public final /* synthetic */ FragmentActivity vo5p9AUA;

        public N1vNRFSd(FragmentActivity fragmentActivity) {
            this.vo5p9AUA = fragmentActivity;
        }

        @Override // net.one97.paytm.DuA2vx
        public void dismiss() {
            AddMoneyDataProvider.this.hideProgressBar();
        }

        @Override // net.one97.paytm.DuA2vx
        public void show() {
            AddMoneyDataProvider.this.showProgressBar(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements FetchPayOptionsListener {
        public final /* synthetic */ FetchPaymentListener njNibPNp;

        public RFQ3AA8(FetchPaymentListener fetchPaymentListener) {
            this.njNibPNp = fetchPaymentListener;
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onPaymentOptionsError() {
            this.njNibPNp.onPaymentOptionsError();
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onPaymentOptionsReceived(CJPayMethodResponse cjPayMethodResponse) {
            Intrinsics.checkNotNullParameter(cjPayMethodResponse, "cjPayMethodResponse");
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onRequestEnd(CJPayMethodResponse cJPayMethodResponse, VpaFetch vpaFetch) {
            PaytmSDK.setResponse(cJPayMethodResponse, vpaFetch);
            this.njNibPNp.onRequestEnd();
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onRequestStart() {
            this.njNibPNp.onRequestStart();
        }

        @Override // net.one97.paytm.nativesdk.Utils.FetchPayOptionsListener
        public void onVpaReceived(VpaFetch vpaFetch) {
            Intrinsics.checkNotNullParameter(vpaFetch, "vpaFetch");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class VVpVRy implements AXWzg4r {
        public final /* synthetic */ PBHawkeyeErrorHandler.PBHawkEyePayload njNibPNp;
        public final /* synthetic */ AddMoneyDataProvider vo5p9AUA;

        public VVpVRy(PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload, AddMoneyDataProvider addMoneyDataProvider) {
            this.njNibPNp = pBHawkEyePayload;
            this.vo5p9AUA = addMoneyDataProvider;
        }

        @Override // Qa.AXWzg4r
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(String t10) {
            Intrinsics.checkNotNullParameter(t10, "t");
            this.njNibPNp.setFlownName(t10);
            PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(this.njNibPNp, AddMoneyConstants.THIRD_PARTY_ERROR, this.vo5p9AUA.getApplicationContext(), true);
        }

        @Override // Qa.AXWzg4r
        public void onError(Throwable e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            PBHawkeyeErrorHandler.INSTANCE.sendEventToPaytmBankErrorAnalytics(this.njNibPNp, AddMoneyConstants.THIRD_PARTY_ERROR, this.vo5p9AUA.getApplicationContext(), true);
        }

        @Override // Qa.AXWzg4r
        public void onSubscribe(Ra.RFQ3AA8 d10) {
            Intrinsics.checkNotNullParameter(d10, "d");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class W7Cnq5 implements PaytmCommonApiListener {
        public final /* synthetic */ PBNetworkCommonApiListener njNibPNp;

        public W7Cnq5(PBNetworkCommonApiListener pBNetworkCommonApiListener) {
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
            Intrinsics.checkNotNull(pBNetworkDataModelIvfTYNl, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkDataModel");
            Intrinsics.checkNotNull(pBNetworkCustomErrorOsx7Pl0E, "null cannot be cast to non-null type com.paytmbank.networkmodule.model.PBNetworkCustomError");
            pBNetworkCommonApiListener.handleErrorCode(i10, pBNetworkDataModelIvfTYNl, pBNetworkCustomErrorOsx7Pl0E);
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel ijrPaytmDataModel) {
            Intrinsics.checkNotNullParameter(ijrPaytmDataModel, "ijrPaytmDataModel");
            this.njNibPNp.onApiSuccess(Uax1Qkb.eszJ2B0a.eszJ2B0a(ijrPaytmDataModel));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class XbU7b implements KYCDataManager.NameInitailizeListner {
        public final /* synthetic */ NameInitailizeListenerAddMoneyKYC eszJ2B0a;

        public XbU7b(NameInitailizeListenerAddMoneyKYC nameInitailizeListenerAddMoneyKYC) {
            this.eszJ2B0a = nameInitailizeListenerAddMoneyKYC;
        }

        @Override // com.paytmbank.upgradeKyc.manager.KYCDataManager.NameInitailizeListner
        public void onNameInitializationError(String str) {
            this.eszJ2B0a.onNameInitializationError(str);
        }

        @Override // com.paytmbank.upgradeKyc.manager.KYCDataManager.NameInitailizeListner
        public void onNameInitialize(String str) {
            this.eszJ2B0a.onNameInitialize(Utility.decryptToPlainText(str));
        }
    }

    private final MultiSubWallet getPassbookWallet(Integer passbookType, AMSubWallet amSubWallet) {
        try {
            Object objFromJson = new Gson().fromJson(new Gson().toJson(amSubWallet), (Class<Object>) CJRSubWallet.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            CJRSubWallet cJRSubWallet = (CJRSubWallet) objFromJson;
            MultiSubWallet multiSubWallet = new MultiSubWallet(passbookType != null ? passbookType.intValue() : 0, false);
            multiSubWallet.addSubWallet(cJRSubWallet);
            return multiSubWallet;
        } catch (Exception unused) {
            return null;
        }
    }

    private final String getPgTokenV2(PBPGTokenList tokenList) {
        long expires;
        List listEmptyList;
        ArrayList<CJRPGToken> pGTokenList = tokenList.getPGTokenList();
        String token = null;
        if (pGTokenList == null) {
            return null;
        }
        int size = pGTokenList.size();
        String resourceOwnerId = null;
        for (int i10 = 0; i10 < size; i10++) {
            CJRPGToken cJRPGToken = pGTokenList.get(i10);
            String scopes = cJRPGToken.getScopes();
            Intrinsics.checkNotNull(scopes);
            List<String> listSplit = new Regex(",").split(scopes, 0);
            if (listSplit.isEmpty()) {
                listEmptyList = CollectionsKt.emptyList();
                break;
            }
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
            String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
            int length = strArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                if (!TextUtils.isEmpty(strArr[i11]) && StringsKt.equals(strArr[i11], CJRCommonNetworkCall.VerticalId.WALLET.value, true)) {
                    token = cJRPGToken.getToken();
                    expires = cJRPGToken.getExpires();
                    O0DWnU.bsO5Vo(expires);
                    O0DWnU.n84TFkA9(token);
                    O0DWnU.oyaOvpOs(resourceOwnerId);
                    return token;
                }
            }
            if (resourceOwnerId == null) {
                resourceOwnerId = cJRPGToken.getResourceOwnerId();
            }
        }
        expires = 0;
        O0DWnU.bsO5Vo(expires);
        O0DWnU.n84TFkA9(token);
        O0DWnU.oyaOvpOs(resourceOwnerId);
        return token;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideProgressBar() {
        Dialog dialog;
        try {
            Dialog dialog2 = this.mProgressDialog;
            if (dialog2 == null || dialog2 == null || !dialog2.isShowing() || (dialog = this.mProgressDialog) == null) {
                return;
            }
            dialog.dismiss();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @JvmStatic
    public static final void init() {
        INSTANCE.aXYSYCVY();
    }

    private final void initPostVerifyNativePGFlowV2(PBRechargePayment rechargePayment, Intent intent) {
        if (!isNativePGEnabled(rechargePayment)) {
            intent.putExtra("nativeSdkEnabled", false);
            return;
        }
        intent.putExtra("txnToken", rechargePayment.getmTxnToken());
        intent.putExtra("mid", rechargePayment.getMID());
        intent.putExtra("orderid", rechargePayment.getOrderId());
        intent.putExtra("nativeSdkEnabled", true);
        intent.putExtra("price", rechargePayment.getTxnAmount());
    }

    private final boolean isNativePGEnabled(PBRechargePayment rechargePayment) {
        return rechargePayment != null && StringsKt.equals("1", rechargePayment.isNativeEnabled(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendSilentHawkEyeEvent$lambda$14(HashMap map, O5Z56VT6 emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (emitter.isDisposed()) {
            return;
        }
        try {
            String str = (String) map.get("flowName");
            if (str != null) {
                emitter.onSuccess(str);
            }
        } catch (Exception e10) {
            emitter.tryOnError(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showProgressBar(Activity activity) {
        Dialog dialog;
        try {
            if (this.mProgressDialog == null) {
                this.mProgressDialog = net.one97.paytm.pluginupi.common.utils.VVpVRy.c1pvtY(activity);
            }
            Dialog dialog2 = this.mProgressDialog;
            if (dialog2 != null) {
                if ((dialog2 == null || !dialog2.isShowing()) && (dialog = this.mProgressDialog) != null) {
                    dialog.show();
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void addBottomBarTab(Context context, LinearLayout tabContainer, View.OnClickListener viewClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabContainer, "tabContainer");
        Intrinsics.checkNotNullParameter(viewClickListener, "viewClickListener");
        MY3jR[] mY3jRArrEszJ2B0a = p321ke.AAnYcst.aXYSYCVY().eszJ2B0a();
        HashMap map = new HashMap();
        int length = mY3jRArrEszJ2B0a != null ? mY3jRArrEszJ2B0a.length : 0;
        for (int i10 = 0; i10 < length && mY3jRArrEszJ2B0a != null; i10++) {
            MY3jR mY3jR = mY3jRArrEszJ2B0a[i10];
            if (mY3jR == null) {
                break;
            }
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
            tabContainer.addView(viewInflate, i10);
        }
        PGzD6265.rtsRj(tabContainer);
    }

    public final void addMoney(Object obj, String amountString) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(amountString, "amountString");
        ((CJRAddMoneyHelper) obj).addMoney(amountString, null, false);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void addMoneyForInsufficientBalanceError(Object objects, String addMoneyAmount, boolean inSendMoneyInsufficientBalanceError, String uniqRef) {
        Intrinsics.checkNotNullParameter(objects, "objects");
        Intrinsics.checkNotNullParameter(addMoneyAmount, "addMoneyAmount");
        Intrinsics.checkNotNullParameter(uniqRef, "uniqRef");
        ((CJRAddMoneyHelper) objects).addMoneyForInsufficientBalanceError(addMoneyAmount, inSendMoneyInsufficientBalanceError, uniqRef);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void callLoginActivity(Activity ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intent intent = new Intent(ctx, (Class<?>) AJRAuthActivity.class);
        intent.putExtra("launchSignUp", false);
        intent.putExtra(SFMiYa.SET_RESULT_REQUIRED, true);
        intent.putExtra("VERTICAL_NAME", "Wallet");
        ctx.startActivityForResult(intent, 301);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void checkDeepLinking(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        p745yi.MY3jR.aXYSYCVY(context, url);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public boolean checkErrorCode(Context mActivity, PBNetworkCustomError error) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(error, "error");
        return UvR31Td.ivfTYNl(mActivity, Uax1Qkb.eszJ2B0a.dUI84(error));
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public boolean checkNoKycUser() {
        CJRWWalletKYCStatus cachedKYCStatus;
        return p497q7.LNd998w.iQPti(getApplicationContext()) && (cachedKYCStatus = CJRWalletKYCManager.getCachedKYCStatus()) != null && cachedKYCStatus == CJRWWalletKYCStatus.NO_KYC;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void clearBankToken() {
        BankTokenManager.INSTANCE.clearToken();
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void clearRiskInformationController() {
        RiskInformationController.aXYSYCVY().eszJ2B0a();
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void createFDActivity(Context context, int transactionStatus) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.setAction(PaymentBankConstants.ACTION_FD_CREATE_NEW_TASK);
        intent.putExtra("status", transactionStatus);
        AL02fFI.eszJ2B0a.osx7Pl0E(context, intent);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void fetchpaymentOptions(Context applicationContext, PBRechargePayment rechargePayment, FetchPaymentListener fetchPaymentListener) {
        Intrinsics.checkNotNullParameter(rechargePayment, "rechargePayment");
        Intrinsics.checkNotNullParameter(fetchPaymentListener, "fetchPaymentListener");
        CJRRechargePayment cJRRechargePayment = new CJRRechargePayment();
        cJRRechargePayment.setmOrderId(rechargePayment.getOrderId());
        cJRRechargePayment.setmTxnToken(rechargePayment.getmTxnToken());
        O0DWnU.aXYSYCVY(applicationContext, cJRRechargePayment, new RFQ3AA8(fetchPaymentListener));
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Intent getAJRAuthActivityIntent(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new Intent(activity, (Class<?>) AJRAuthActivity.class);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Intent getAJREmbedWebViewIntent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent(context, (Class<?>) AJREmbedWebView.class);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Intent getAJRForgotpasswordIntent(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new Intent(activity, (Class<?>) AJRForgotPassword.class);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Intent getAJROrderSummaryActivity(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new Intent(activity, (Class<?>) AJROrderSummaryActivity.class);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void getAJRSetPasscodeIntent(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        p745yi.MY3jR.eszJ2B0a(activity, PaymentBankConstants.ACTION_SET_PASSCODE);
    }

    public final WeakReference<CJRAddMoneyHelper> getAddMoneyHelperRef() {
        return this.addMoneyHelperRef;
    }

    public final Class<?> getAddmoneyToGvActivity() {
        return AddMoneyToGVActivity.class;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Context getApplicationContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getApplicationId() {
        return "net.one97.paytm";
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getBankRSA() {
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), "pb_rsa_key", null, 2, null);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getBankSSOToken() {
        BankTokenManager bankTokenManager = BankTokenManager.INSTANCE;
        PBCommonNetworkCall.VerticalId verticalId = PBCommonNetworkCall.VerticalId.PB_WALLET;
        bankTokenManager.getENCToken(verticalId);
        return bankTokenManager.getENCToken(verticalId);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public ContextWrapper getBaseContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ContextWrapper(context);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getBinDetails(String mid, String orderId) {
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        return "";
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public boolean getBooleanValueFromGTM(String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.INSTANCE.aXYSYCVY().getBoolean(key, defaultValue);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    @Deprecated(level = DeprecationLevel.WARNING, message = "Hard coded default value: false is used in Jarvis", replaceWith = @ReplaceWith(expression = "getBooleanValueFromGTM(key: String, defaultValue: Boolean)", imports = {}))
    public boolean getBooleanfromGTM(String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.INSTANCE.aXYSYCVY().getBoolean(key, false);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getBuildConfigBuildType() {
        return p480pl.MY3jR.eLbhX59K();
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getBuildConfigVersionName() {
        return "10.86.13";
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getChildSiteId() {
        return "";
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Class<? extends Activity> getClassName(String name) throws ClassNotFoundException {
        Intrinsics.checkNotNullParameter(name, "name");
        Class cls = Class.forName(name);
        Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<out android.app.Activity>");
        return cls;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getClientForForP4bApp() {
        return null;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getClientId() {
        String strZDWsfFRp = p480pl.MY3jR.zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "getClientId(...)");
        return strZDWsfFRp;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public List<LangEntity> getDataList(String lang, String stringKey) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(stringKey, "stringKey");
        List dataList = LocaleDBQuery.getDB().getDataList(lang, stringKey);
        Intrinsics.checkNotNull(dataList, "null cannot be cast to non-null type kotlin.collections.List<com.paytmbank.walletnew.walletaddmoney.restring.LangEntity>");
        return dataList;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getDeeplinkScheme() {
        String strZDWsfFRp = p745yi.MY3jR.zDWsfFRp();
        Intrinsics.checkNotNullExpressionValue(strZDWsfFRp, "deeplinkSchemaName(...)");
        return strZDWsfFRp;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getFetchPay(String mid, String orderID) {
        Intrinsics.checkNotNullParameter(mid, "mid");
        Intrinsics.checkNotNullParameter(orderID, "orderID");
        return "";
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getGiftVoucherTitleNew() {
        return IAddMoneyListener.MY3jR.eszJ2B0a(this);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getHomeTabUrL(Object objects) {
        Intrinsics.checkNotNullParameter(objects, "objects");
        if (objects instanceof MY3jR) {
            return ((MY3jR) objects).getUrlType();
        }
        return null;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public boolean getISBankAccountIsuued(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public boolean getISPBCUStomer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Intent getIntentForAJRAccountActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent();
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Intent getIntentForAJRAddMoneyNativeActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        throw new NotImplementedError("An operation is not implemented: " + this.notImplmented);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Intent getIntentForAJRAuthActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent(context, (Class<?>) AJRAuthActivity.class);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Intent getIntentForAJRAutomaticSubscriptionList(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent();
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void getIntentForAJRCSTOrderIssues(FragmentActivity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        showProgressBar(activity);
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            net.one97.paytm.deeplink.AAnYcst.q1ORKN(activity, bundle, new N1vNRFSd(activity));
        } else {
            bundle2.putString("intent_extra_cst_order_item", null);
            net.one97.paytm.deeplink.AAnYcst.q1ORKN(activity, bundle2, new LNd998w(activity));
        }
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Intent getIntentForAJRMainActivity(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return YcaGN.eszJ2B0a.eLbhX59K(activity);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Intent getIntentForAJRRechargePaymentActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return BankAppManager.INSTANCE.aXYSYCVY().getBoolean("isToUseDeferedFlowForAddMoney", true) ? new Intent(activity, (Class<?>) AJRAddMoneyPaymentActivity.class) : new Intent(activity, (Class<?>) AJRRechargePaymentActivity.class);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Intent getIntentForAJRWebViewActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new Intent(activity, (Class<?>) AJRWebViewActivity.class);
    }

    public final Class<?> getIntentForAJrBankActivity() {
        return AddMoneyToPPBActivity.class;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Intent getIntentForAddBankActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        p745yi.MY3jR.aXYSYCVY(context, DeeplinkManager.PPB_ADD_MONEY_BANK);
        return YcaGN.eszJ2B0a.eLbhX59K(context);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public int getIntfromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.getInteger$default(BankAppManager.INSTANCE.aXYSYCVY(), key, 0, 2, null);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public boolean getIsMinKyc() {
        CJRWWalletKYCStatus cachedKYCStatus = CJRWalletKYCManager.getCachedKYCStatus();
        return cachedKYCStatus != null && cachedKYCStatus == CJRWWalletKYCStatus.MIN_KYC;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public boolean getIsPaymentBankuser(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public boolean getIsuserpasswordSet(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getJsonOfRiskExtendedInfo() {
        String strELbhX59K = RiskInformationController.aXYSYCVY().eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getJsonOfRiskExtendedInfo(...)");
        return strELbhX59K;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public int getKYCUserStatus() {
        CJRWWalletKYCStatus cachedKYCStatus = CJRWalletKYCManager.getCachedKYCStatus();
        return (cachedKYCStatus == null || cachedKYCStatus != CJRWWalletKYCStatus.FULL_KYC) ? 0 : 1;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void getKycName(Context mContext, NameInitailizeListenerAddMoneyKYC nameInitailizeListner) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(nameInitailizeListner, "nameInitailizeListner");
        KYCDataManager.INSTANCE.getInstance().getKycName(mContext, new XbU7b(nameInitailizeListner));
    }

    public final P2BHelper getMSendMoneyToBankHelper() {
        return this.mSendMoneyToBankHelper;
    }

    public final String getNotImplmented() {
        return this.notImplmented;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public PBCommonNetworkCall.VerticalId getPassCodeVerticalID() {
        return BankTokenManager.INSTANCE.getPassCodeVerticaLID();
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getPaymentMethodOrderForPpb() {
        return IAddMoneyListener.MY3jR.aXYSYCVY(this);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void getPaymentsBankBaseOpenAccountActivityIntent(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        p745yi.MY3jR.eszJ2B0a(activity, "paytmmp://payment_bank?featuretype=open_acc_base&extraDefaultFrame=3");
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getPgToken(PBPGTokenList tokenList) {
        Intrinsics.checkNotNullParameter(tokenList, "tokenList");
        return getPgTokenV2(tokenList);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getResourceId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return O0DWnU.dUI84(context);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public int getSignInReqCode() {
        return 3;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getSiteId() {
        return "";
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getString(int message) {
        String string = getApplicationContext().getString(message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getStringfromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.getString$default(BankAppManager.INSTANCE.aXYSYCVY(), key, null, 2, null);
    }

    public final Class<?> getWalletAddMoneyActivity() {
        return AddMoneyNewActivity.class;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getWalletSSOToken(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return O0DWnU.rjljd6i(context);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void getWalletToken(String ssoToken, Context mContext, PBNetworkCommonApiListener paytmCommonApiListener) {
        Intrinsics.checkNotNullParameter(paytmCommonApiListener, "paytmCommonApiListener");
        O0DWnU.qLLw0g(mContext, new W7Cnq5(paytmCommonApiListener), CJRCommonNetworkCall.VerticalId.ADDMONEY);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public long getWalletTokenExpireTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return O0DWnU.q1ORKN(context);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void handleDeepLink(Context context, String url, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, context, url, bundle, null, 8, null);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void handlePasscodeSuccessForP2B(String passcodeToken) {
        P2BHelper p2BHelper;
        if (passcodeToken == null || (p2BHelper = this.mSendMoneyToBankHelper) == null) {
            return;
        }
        p2BHelper.handlePasscodeSuccess(passcodeToken);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void initApplyPromoFlow(Context context, double amount, String reqUrl, final AddMoneyPromoCallbackListener addMoneyPromoCallbackListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reqUrl, "reqUrl");
        Intrinsics.checkNotNullParameter(addMoneyPromoCallbackListener, "addMoneyPromoCallbackListener");
        PromoHelper.Configuration server = new PromoHelper.Configuration().setServer(p480pl.MY3jR.mTWLV() ? Server.STAGING : Server.PRODUCTION);
        String strOZ7qYn = O0DWnU.oZ7qYn(context);
        Intrinsics.checkNotNullExpressionValue(strOZ7qYn, "getSSOToken(...)");
        NativeSdkPromoHelper nativeSdkPromoHelper = new NativeSdkPromoHelper("", strOZ7qYn, "add_money", server, false, 16, null);
        HashMap map = new HashMap();
        String strZDWsfFRp = p497q7.VVpVRy.zDWsfFRp(context);
        if (strZDWsfFRp == null) {
            strZDWsfFRp = "";
        }
        map.put("sso_token", strZDWsfFRp);
        nativeSdkPromoHelper.startPromoSearchActivityWithoutData(context, Double.valueOf(amount), new Request(0, reqUrl, map, null, null), new HicDZW(addMoneyPromoCallbackListener));
        nativeSdkPromoHelper.setOnPromoActivityDestroyListener(new OnPromoActivityDestroyListener() { // from class: Ob.AAnYcst
            @Override // net.one97.paytm.nativesdk.orflow.interfaces.OnPromoActivityDestroyListener
            public final void onPromoSearchActivityDestroy(boolean z10) {
                addMoneyPromoCallbackListener.onPromoSearchActivityDestroy(z10);
            }
        });
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Object initCJRAddmoneyHelper() {
        return new CJRAddMoneyHelper();
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void initPostVerifyNativePGFlow(PBRechargePayment rechargePayment, Intent intent) {
        Intrinsics.checkNotNullParameter(rechargePayment, "rechargePayment");
        Intrinsics.checkNotNullParameter(intent, "intent");
        initPostVerifyNativePGFlowV2(rechargePayment, intent);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String initPreVerifyNativePGFlow(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strDUI84 = Qq2TyU2J.dUI84(url);
        Intrinsics.checkNotNullExpressionValue(strDUI84, "initPreVerifyNativePGFlow(...)");
        return strDUI84;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void invokePaymentDeferred(Activity activity, Intent intent, CJRAddMoneyHelper addMoneyHelper) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(addMoneyHelper, "addMoneyHelper");
        String stringExtra = intent.getStringExtra("payment_instruments");
        if (BankAppManager.INSTANCE.aXYSYCVY().getBoolean("isToUseDeferedFlowForAddMoney", true)) {
            PaytmSDK.setResponse((CJPayMethodResponse) new Gson().fromJson(stringExtra, CJPayMethodResponse.class), null);
        }
        this.addMoneyHelperRef = new WeakReference<>(addMoneyHelper);
        activity.startActivityForResult(intent, 104);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void isCasaAccountExist(Activity activity, CasaAccountExistListener accountListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(accountListener, "accountListener");
        BankAccountStatusManager companion = BankAccountStatusManager.INSTANCE.getInstance();
        if (companion != null) {
            companion.getBankAccStatus(activity, "Wallet", new JQAVH(accountListener));
        }
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public boolean isMinKycDone(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CJRWWalletKYCStatus cachedKYCStatus = CJRWalletKYCManager.getCachedKYCStatus();
        if (cachedKYCStatus == null) {
            return false;
        }
        int i10 = AAnYcst.eszJ2B0a[cachedKYCStatus.ordinal()];
        return i10 == 1 || i10 == 2;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public boolean isStaging() {
        return p480pl.MY3jR.mTWLV();
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public PBNetworkDataModel jsonToModel(String response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Object objEszJ2B0a = Ctz0A.eszJ2B0a(response, new TypeToken<com.paytmbank.walletnew.utilitycommon.common.paymethodresponse.CJPayMethodResponse>() { // from class: net.one97.paytm.addmoney.AddMoneyDataProvider.jsonToModel.1
        }.getType());
        Intrinsics.checkNotNull(objEszJ2B0a, "null cannot be cast to non-null type com.paytmbank.walletnew.utilitycommon.common.paymethodresponse.CJPayMethodResponse");
        return (com.paytmbank.walletnew.utilitycommon.common.paymethodresponse.CJPayMethodResponse) objEszJ2B0a;
    }

    public final void launchContact(Activity activity, boolean syncData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intent = new Intent(activity, (Class<?>) PBMTExperienceScanSearchActivity.class);
        intent.putExtra("syncData", true);
        activity.startActivity(intent);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void loadPostPaymentDealFragment(FragmentManager supportFragmentManager, int deals_fragment_container) {
        Intrinsics.checkNotNullParameter(supportFragmentManager, "supportFragmentManager");
        p333kq.RFQ3AA8 rfq3aa8 = new p333kq.RFQ3AA8();
        Bundle bundle = new Bundle();
        bundle.putInt("deal_type", 321);
        rfq3aa8.setArguments(bundle);
        supportFragmentManager.rtsRj().sMxPLer(0, 0).n84TFkA9(deals_fragment_container, rfq3aa8, p333kq.RFQ3AA8.gmzPK).qLLw0g();
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void logCrash(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Ac.HicDZW.zDWsfFRp(exception);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void logCrashlyticsException(String restringResources, String s10, Exception e10) {
        Intrinsics.checkNotNullParameter(restringResources, "restringResources");
        Intrinsics.checkNotNullParameter(s10, "s");
        Intrinsics.checkNotNullParameter(e10, "e");
        UvR31Td.rJCQt16(restringResources, s10, e10);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void logoutBank(Activity context, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void navigateScreenByUrlType(CJRHomePageItem item, Context activity, String s10) {
        Intrinsics.checkNotNullParameter(s10, "s");
        net.one97.paytm.landingpage.utils.MY3jR.eLbhX59K(item, activity, "Add_Money");
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public boolean onAddMoneyCardClick(Context context) {
        CJRWWalletKYCStatus cachedKYCStatus;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!p497q7.LNd998w.iQPti(getApplicationContext()) || (cachedKYCStatus = CJRWalletKYCManager.getCachedKYCStatus()) == null || cachedKYCStatus != CJRWWalletKYCStatus.NO_KYC) {
            return false;
        }
        try {
            p745yi.MY3jR.aXYSYCVY(context, H8UuVVi.q1ORKN("paytmmp://cash_wallet?featuretype=add_money&tab=wallet", "wallet"));
            return true;
        } catch (UnsupportedEncodingException e10) {
            e10.getMessage();
            return true;
        }
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void onAttachToFragment(FragmentActivity activity, String p2B_transfer, IAddMoneyListener listenerIAddMoneyListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(p2B_transfer, "p2B_transfer");
        Intrinsics.checkNotNullParameter(listenerIAddMoneyListener, "listenerIAddMoneyListener");
        throw new NotImplementedError("An operation is not implemented: " + this.notImplmented);
    }

    public final void onDetachFromFragment(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        ((CJRAddMoneyHelper) obj).onDetachFromFragment();
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void onSendMoney(FragmentActivity activity, String p2B_transfer, IJRSendMoneyHelperListenerAddMoney listenerIAddMoneyListener, String nickName, String senderName, String bankName, String ifscCode, String cleanAccountNumber, String contactNo, String amount, String comment, String commissionValue, boolean isWalletSelected) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(p2B_transfer, "p2B_transfer");
        Intrinsics.checkNotNullParameter(listenerIAddMoneyListener, "listenerIAddMoneyListener");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(senderName, "senderName");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        Intrinsics.checkNotNullParameter(ifscCode, "ifscCode");
        Intrinsics.checkNotNullParameter(cleanAccountNumber, "cleanAccountNumber");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(commissionValue, "commissionValue");
        P2BHelper p2BHelper = new P2BHelper();
        this.mSendMoneyToBankHelper = p2BHelper;
        p2BHelper.onAttachToFragment(activity, p2B_transfer, new Lx1jI(activity, listenerIAddMoneyListener));
        P2BHelper p2BHelper2 = this.mSendMoneyToBankHelper;
        if (p2BHelper2 != null) {
            p2BHelper2.sendMoney(activity, nickName, senderName, bankName, ifscCode, cleanAccountNumber, contactNo, amount, comment, commissionValue, isWalletSelected);
        }
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public View onTransactionComplete(Object sfWidget, Context context, FragmentManager supportFragmentManager, String mBankTransactionId, Object o10, String orderId, String verticalId, p514qp.MY3jR transactionType, String s10) {
        p411nc.Gyx10a gyx10aEszJ2B0a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(supportFragmentManager, "supportFragmentManager");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(transactionType, "transactionType");
        Intrinsics.checkNotNullParameter(s10, "s2");
        if (!net.one97.paytm.deeplink.RFQ3AA8.ivfTYNl() || (gyx10aEszJ2B0a = p411nc.JQAVH.eszJ2B0a()) == null || !gyx10aEszJ2B0a.rpQQ1bZ(transactionType.getId(), 0)) {
            return null;
        }
        gyx10aEszJ2B0a.unpHX((AppCompatActivity) context);
        nc.O5Z56VT6.MY3jR mY3jR = new nc.O5Z56VT6.MY3jR();
        if (orderId != null) {
            mY3jR.zDWsfFRp(orderId);
        }
        mY3jR.oZ7qYn("ADDMONEY");
        gyx10aEszJ2B0a.k85yoboL(mY3jR.eszJ2B0a(), new Bv3FS(sfWidget));
        return null;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void openGenericPassbook(Context context, Integer passbookType, Integer wId, String issuerId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) PassbookL2Activity.class);
        intent.putExtra("clicked_wallet_id", wId);
        context.startActivity(intent);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void openOldPassbook(Context context, Integer passbookType, AMSubWallet wallet) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wallet, "wallet");
        Intent intent = new Intent(context, (Class<?>) PassbookSubwalletActivity.class);
        intent.putExtra("display_name", wallet.getDisplayName());
        intent.putExtra("subwallet-list", getPassbookWallet(passbookType, wallet));
        intent.putExtra("isOpenFromNewPassbook", true);
        intent.setFlags(603979776);
        context.startActivity(intent);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public boolean p4BApp() {
        return false;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void performSignOut(Activity activity, boolean b10, Object o10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        p227hc.LNd998w.mTWLV(activity, false, null);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public boolean reportError(Activity activity, PBNetworkCustomError error, boolean errorMail) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(error, "error");
        return UvR31Td.rtsRj(activity, Uax1Qkb.eszJ2B0a.dUI84(error), null);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void saveData(String currentLang, String key, String value) {
        Intrinsics.checkNotNullParameter(currentLang, "currentLang");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        LocaleDBQuery.getDB().saveData(currentLang, key, value);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void sendCustomEventScreenWithMap(String event, String screenValue, String key, String value, Context context) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(screenValue, "screenValue");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.gtm.LNd998w.oG3PNj(event, screenValue, key, value, context);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void sendCustomEventWithMap(String gtmEventWalletError, Map<String, Object> map, Context applicationContext) {
        Intrinsics.checkNotNullParameter(gtmEventWalletError, "gtmEventWalletError");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        net.one97.paytm.gtm.LNd998w.jwHWK(gtmEventWalletError, map, applicationContext);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void sendCustomEventsWithScreenName(String str, String str2, Context context) {
        IAddMoneyListener.MY3jR.eLbhX59K(this, str, str2, context);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void sendHawkEyeWithAlertEvent(HashMap<String, String> error, String title, String message) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        sendSilentHawkEyeEvent(error);
        if (message.length() == 0) {
            return;
        }
        if (title.length() == 0) {
            p497q7.Lx1jI.gQqCm(getApplicationContext(), message, true, false);
        } else {
            p497q7.Lx1jI.bJqVw(getApplicationContext(), title, message, true, false);
        }
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void sendNewCustomGTMEventsWithMultipleLabel(Context context, String category, String action, ArrayList<String> labels, String value, String screenName, String verticalId, Map<String, String> customMap) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        net.one97.paytm.gtm.LNd998w.hykDcAq(context, category, action, labels, value, screenName, verticalId, customMap);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void sendOpenScreenWithDeviceInfo(String screenName, String vertical, Context context) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.gtm.LNd998w.wsnPLH(screenName, vertical, context);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void sendPaytmAssistGAEvents(PBOrderSummary orderSummary, Mxizm49z mPaytmAssistGAEventsData, Context context) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(mPaytmAssistGAEventsData, "mPaytmAssistGAEventsData");
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.gtm.LNd998w.vY04b((CJROrderSummary) net.one97.paytm.walletpassbook.MY3jR.aXYSYCVY(orderSummary, CJROrderSummary.class), mPaytmAssistGAEventsData, context);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void sendPromotionClickforevents(CJRHomePageItem item, Context context, int i10, String s10) {
        Intrinsics.checkNotNullParameter(s10, "s");
        net.one97.paytm.gtm.LNd998w.mO2eijT(item, context, i10, s10, getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"));
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void sendPromotionImpression(CJRHomePageItem item, Context context, int i10, String s10) {
        Intrinsics.checkNotNullParameter(s10, "s");
        net.one97.paytm.gtm.LNd998w.zY0gbzI(item, context, i10, s10, getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"));
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void sendRechargeCheckOutEvent(Activity mActivity, CJRCart cart) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(cart, "cart");
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void sendSilentHawkEyeEvent(final HashMap<String, String> error) {
        Intrinsics.checkNotNullParameter(error, "error");
        PBHawkeyeErrorHandler.PBHawkEyePayload pBHawkEyePayload = new PBHawkeyeErrorHandler.PBHawkEyePayload();
        String str = error.get("verticalName");
        if (str == null) {
            str = "PB_WALLET";
        }
        pBHawkEyePayload.setVerticalName(str);
        String str2 = error.get("errorCode");
        pBHawkEyePayload.setResponseCode(str2 != null ? Integer.parseInt(str2) : 0);
        String str3 = error.get("errorMsg");
        if (str3 == null) {
            str3 = "";
        }
        pBHawkEyePayload.setErrorMsg(str3);
        String str4 = error.get("url");
        if (str4 == null) {
            str4 = "";
        }
        pBHawkEyePayload.setUri(str4);
        String str5 = error.get("userFacing");
        if (str5 == null) {
            str5 = "";
        }
        pBHawkEyePayload.setUserFacing(str5);
        String str6 = error.get("screenName");
        if (str6 == null) {
            str6 = "";
        }
        pBHawkEyePayload.setScreenName(str6);
        String str7 = error.get("categoryId");
        if (str7 == null) {
            str7 = "";
        }
        pBHawkEyePayload.setCategoryId(str7);
        String str8 = error.get(SFMiYa.FAV_PRODUCT_ID);
        pBHawkEyePayload.setProductId(str8 != null ? str8 : "");
        NUIvmoc.aXYSYCVY(new JmXmcSi() { // from class: Ob.MY3jR
            @Override // Qa.JmXmcSi
            public final void eszJ2B0a(O5Z56VT6 o5z56vt6) {
                AddMoneyDataProvider.sendSilentHawkEyeEvent$lambda$14(error, o5z56vt6);
            }
        }).oZ7qYn(p014ab.MY3jR.zDWsfFRp()).zDWsfFRp(Pa.AAnYcst.zDWsfFRp()).eszJ2B0a(new VVpVRy(pBHawkEyePayload, this));
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void setAccountStatusprocessing(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setAddMoneyHelperRef(WeakReference<CJRAddMoneyHelper> weakReference) {
        this.addMoneyHelperRef = weakReference;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void setBankAccStatusissued(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void setBankAccstatus(Context context, int numVal) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void setIsAccStatusNotApplied(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setMSendMoneyToBankHelper(P2BHelper p2BHelper) {
        this.mSendMoneyToBankHelper = p2BHelper;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void setRiskExtendedInfo(Context activity, String senderName, String contactNo, boolean b10, String value) {
        RiskInformationController.aXYSYCVY().oZ7qYn(activity, senderName, contactNo, b10, value, p497q7.LNd998w.mK94T(activity), p497q7.LNd998w.gA0EO(activity));
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void showSessionTimeoutAlert(Activity activity, String targetClassName, Bundle bundle, Exception error) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        showSessionTimeoutAlert(activity, targetClassName, bundle, error, Boolean.TRUE, Boolean.FALSE);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void startWalletAddAndFinishCurrent(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        p395mq.MY3jR.eLbhX59K().ivfTYNl(activity, "wallet");
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void verifyPasscodeActivity(Activity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setAction(PaymentBankConstants.ACTION_PASSCODE_ACTIVITY);
        AL02fFI.eszJ2B0a.uTIfLNK0(activity, intent);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public Context wrapContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(newBase);
        Intrinsics.checkNotNullExpressionValue(contextThemeWrapperOsx7Pl0E, "wrapContext(...)");
        return contextThemeWrapperOsx7Pl0E;
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public int getIntfromGTM(String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return BankAppManager.INSTANCE.aXYSYCVY().getInteger(key, defaultValue);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public String getStringfromGTM(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return BankAppManager.INSTANCE.aXYSYCVY().getString(key, defaultValue);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void saveTransactionId(Context context, PBOrderSummary mOrderSummary) {
        Intrinsics.checkNotNullParameter(context, cGjUweLtXwkulA.LSjhC);
        Intrinsics.checkNotNullParameter(mOrderSummary, "mOrderSummary");
        On.AAnYcst.eszJ2B0a(context, (CJROrderSummary) net.one97.paytm.walletpassbook.MY3jR.aXYSYCVY(mOrderSummary, CJROrderSummary.class));
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void sendNewCustomGTMEvents(Context context, String category, String action, String label1, String label2, String value, String screenName, String verticalId) {
        Intrinsics.checkNotNullParameter(context, lqJkkIVotwJU.DZmHceRQBBAOfVn);
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        net.one97.paytm.gtm.LNd998w.tLvuDX9(context, category, action, label1, label2, value, screenName, verticalId);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void showSessionTimeoutAlert(Activity activity, String targetClassName, Bundle bundle, Exception error, Boolean finishCurrent, Boolean startActivityForResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        HashMap<String, String> map = new HashMap<>();
        map.put("errorMsg", "session timed out");
        sendSilentHawkEyeEvent(map);
        BankTokenManager.INSTANCE.initiateBankPasscode(activity, PBCommonNetworkCall.VerticalId.PB_WALLET, "", "", "", null, true, false);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public void getWalletToken(String ssoToken, Activity mActivity, PBNetworkCommonApiListener paytmCommonApiListener) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        Intrinsics.checkNotNullParameter(paytmCommonApiListener, "paytmCommonApiListener");
        O0DWnU.zPJpxWz(mActivity, new GU39Hcg(paytmCommonApiListener), CJRCommonNetworkCall.VerticalId.ADDMONEY);
    }

    @Override // com.paytmbank.walletnew.utilitycommon.IAddMoneyListener
    public View onTransactionComplete(Context context, FragmentManager supportFragmentManager, String mBankTransactionId, Object o10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(supportFragmentManager, "supportFragmentManager");
        Intrinsics.checkNotNullParameter(mBankTransactionId, "mBankTransactionId");
        if (net.one97.paytm.deeplink.RFQ3AA8.ivfTYNl()) {
            p411nc.Gyx10a gyx10aEszJ2B0a = p411nc.JQAVH.eszJ2B0a();
            gyx10aEszJ2B0a.unpHX((AppCompatActivity) context);
            gyx10aEszJ2B0a.k85yoboL(new nc.O5Z56VT6.MY3jR().eszJ2B0a(), null);
            return new View(context);
        }
        return new View(context);
    }
}
