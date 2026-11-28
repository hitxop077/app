package net.one97.paytm.moneytransfer.eas_revamp.ui;

import Mj.UpiSinglePspBankAccount;
import Oj.UpiPluginServiceActionResponse;
import Vn.PYiNAdIe;
import Vn.ZbNvtLI;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadSystemException;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.view.PxxW8Q1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.ToNumberPolicy;
import com.google.gson.reflect.TypeToken;
import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import com.paytm.integrity.standard.StandardIntegrity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.passbook.utility.PassbookAppUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import easypay.manager.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.MNBnd;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.KYCDataUpdateModel;
import net.one97.paytm.eventflux.model.ProfileState;
import net.one97.paytm.eventflux.model.UpiProfileEventFluxModel;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.databinding.EasComposeFragmentBinding;
import net.one97.paytm.moneytransfer.eas.combination.PCRepository;
import net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.AlertBottomSheetButton;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.EasAlertBottomSheetUiModel;
import net.one97.paytm.moneytransfer.eas.model.bottomsheet.PreSelectionAlertUiModel;
import net.one97.paytm.moneytransfer.eas.view.activity.MTEnterAmountActivity;
import net.one97.paytm.moneytransfer.eas.viewmodel.AlertBottomSheetViewModel;
import net.one97.paytm.moneytransfer.eas_revamp.components.ComposeList;
import net.one97.paytm.moneytransfer.eas_revamp.components.GAJbYy;
import net.one97.paytm.moneytransfer.eas_revamp.components.HUx1xD;
import net.one97.paytm.moneytransfer.eas_revamp.viewmodel.EasComposeVM;
import net.one97.paytm.moneytransfer.postpayment.model.PostPaymentFlowAndDataModel;
import net.one97.paytm.moneytransfer.postpayment.view.MTPostTxnV2;
import net.one97.paytm.moneytransfer.toself.view.ToSelfActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.model.transaction.BottomSheetData;
import net.one97.paytm.pluginupi.common.model.transaction.CampaignInfo;
import net.one97.paytm.pluginupi.common.model.transaction.CurrencyConversionData;
import net.one97.paytm.pluginupi.common.model.transaction.UpiPluginInternationalTxnReqDetails;
import net.one97.paytm.pluginupi.common.utils.ExtensionsKt;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.pluginupi.lite.XVd5q;
import net.one97.paytm.postpaymentsdk.model.p002enum.PPSTxnChannel;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentPrefetchSource;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentSourceVertical;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.transaction.common.models.InstrumentMetaDetails;
import net.one97.paytm.upi.transaction.common.models.payment.BalanceData;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.SuggestedTagModel;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.deeplink.DeeplinkPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.UpiMerchantIntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.fragment.SFBaseFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000È\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u0088\u00022\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0089\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ5\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b#\u0010$J+\u0010*\u001a\u00020\b2\u0006\u0010&\u001a\u00020%2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\b0'H\u0002¢\u0006\u0004\b*\u0010+J\u0011\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\u0005J\u000f\u00100\u001a\u00020(H\u0002¢\u0006\u0004\b0\u00101J/\u00105\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u000b2\b\u00104\u001a\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\b2\u0006\u00107\u001a\u00020\u000bH\u0002¢\u0006\u0004\b8\u0010\u000eJ\u000f\u00109\u001a\u00020\bH\u0002¢\u0006\u0004\b9\u0010\u0005J\u000f\u0010:\u001a\u00020(H\u0002¢\u0006\u0004\b:\u00101J\u000f\u0010;\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u0010\u0005JC\u0010>\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u000b2\b\u0010<\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010=\u001a\u00020(2\b\u00104\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\bH\u0002¢\u0006\u0004\b@\u0010\u0005J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0005J\u0019\u0010C\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bC\u0010DJ%\u0010E\u001a\u00020B2\b\u00102\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\b2\u0006\u0010G\u001a\u00020(H\u0002¢\u0006\u0004\bH\u0010IJ=\u0010P\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020N0Mj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020N`O2\u0006\u0010K\u001a\u00020J2\b\u0010L\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bP\u0010QJ>\u0010X\u001a\u00020\b2\u0006\u0010S\u001a\u00020R2%\b\u0002\u0010W\u001a\u001f\u0012\u0013\u0012\u00110(¢\u0006\f\bT\u0012\b\bU\u0012\u0004\b\b(V\u0012\u0004\u0012\u00020\b\u0018\u00010'H\u0002¢\u0006\u0004\bX\u0010YJ\u001f\u0010\\\u001a\u00020\b2\u0006\u0010Z\u001a\u00020(2\u0006\u0010[\u001a\u00020RH\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\bH\u0002¢\u0006\u0004\b^\u0010\u0005J\u000f\u0010_\u001a\u00020\bH\u0002¢\u0006\u0004\b_\u0010\u0005J\u0017\u0010b\u001a\u00020\b2\u0006\u0010a\u001a\u00020`H\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\bd\u0010$J\u0019\u0010g\u001a\u00020\b2\b\u0010f\u001a\u0004\u0018\u00010eH\u0002¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u00020\bH\u0002¢\u0006\u0004\bi\u0010\u0005J!\u0010m\u001a\u00020\b2\b\u0010j\u001a\u0004\u0018\u00010\u000b2\u0006\u0010l\u001a\u00020kH\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\bH\u0002¢\u0006\u0004\bo\u0010\u0005J#\u0010s\u001a\u00020\b2\u0006\u0010q\u001a\u00020p2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bs\u0010tJ\u0019\u0010u\u001a\u00020\b2\b\u0010U\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\bu\u0010\u000eJ\u000f\u0010v\u001a\u00020\bH\u0002¢\u0006\u0004\bv\u0010\u0005J\u0017\u0010w\u001a\u00020\b2\u0006\u0010q\u001a\u00020pH\u0002¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020\bH\u0002¢\u0006\u0004\by\u0010\u0005J\u0017\u0010{\u001a\u00020\b2\u0006\u0010z\u001a\u00020\u000bH\u0002¢\u0006\u0004\b{\u0010\u000eJ\u000f\u0010|\u001a\u00020\bH\u0002¢\u0006\u0004\b|\u0010\u0005J\u000f\u0010}\u001a\u00020\bH\u0002¢\u0006\u0004\b}\u0010\u0005J\u0017\u0010~\u001a\u00020\b2\u0006\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\b~\u0010\u007fJ\u0012\u0010\u0080\u0001\u001a\u00020\u000bH\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J4\u0010\u0088\u0001\u001a\u00030\u0087\u00012\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001c\u0010\u008a\u0001\u001a\u00020\b2\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0005\b\u008a\u0001\u0010DJ\u000f\u0010\u008b\u0001\u001a\u00020\b¢\u0006\u0005\b\u008b\u0001\u0010\u0005J\u001a\u0010\u008e\u0001\u001a\u00020\b2\b\u0010\u008d\u0001\u001a\u00030\u008c\u0001¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J'\u0010\u0091\u0001\u001a\u00020\b2\b\u0010\u0090\u0001\u001a\u00030\u0087\u00012\t\u0010\u0086\u0001\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001a\u0010\u0094\u0001\u001a\u00020\b2\u0007\u0010\u0093\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u0094\u0001\u0010\u0012J\u000f\u0010\u0095\u0001\u001a\u00020\b¢\u0006\u0005\b\u0095\u0001\u0010\u0005J\u000f\u0010\u0096\u0001\u001a\u00020\b¢\u0006\u0005\b\u0096\u0001\u0010\u0005J\u0082\u0001\u0010\u009f\u0001\u001a\u00020\b2\u000b\b\u0002\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u000b2\u000b\b\u0002\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\t\b\u0002\u0010\u0099\u0001\u001a\u00020(2\u000b\b\u0002\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u000b2\u000b\b\u0002\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u000b2\u000b\b\u0002\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u000b2\u000b\b\u0002\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u000b2\u000b\b\u0002\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u000b¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u000f\u0010¡\u0001\u001a\u00020\b¢\u0006\u0005\b¡\u0001\u0010\u0005J\u0018\u0010£\u0001\u001a\u00020\b2\u0007\u0010¢\u0001\u001a\u00020\u000b¢\u0006\u0005\b£\u0001\u0010\u000eJ\u000f\u0010¤\u0001\u001a\u00020\b¢\u0006\u0005\b¤\u0001\u0010\u0005J\u0018\u0010¦\u0001\u001a\u00020\b2\u0007\u0010¥\u0001\u001a\u00020(¢\u0006\u0005\b¦\u0001\u0010IJ\u000f\u0010§\u0001\u001a\u00020\b¢\u0006\u0005\b§\u0001\u0010\u0005J\u000f\u0010¨\u0001\u001a\u00020\b¢\u0006\u0005\b¨\u0001\u0010\u0005J\u0017\u0010©\u0001\u001a\u00020\b2\u0006\u00107\u001a\u00020\u000b¢\u0006\u0005\b©\u0001\u0010\u000eJ\"\u0010¬\u0001\u001a\u00020\b2\b\u0010«\u0001\u001a\u00030ª\u00012\u0006\u0010[\u001a\u00020R¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J1\u0010²\u0001\u001a\u00020\b2\b\u0010¯\u0001\u001a\u00030®\u00012\b\u0010°\u0001\u001a\u00030®\u00012\t\u0010&\u001a\u0005\u0018\u00010±\u0001H\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001J\u0018\u0010µ\u0001\u001a\u00020\b2\u0007\u0010´\u0001\u001a\u00020\u000b¢\u0006\u0005\bµ\u0001\u0010\u000eJ\u0011\u0010¶\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b¶\u0001\u0010\u0005J\u0011\u0010·\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b·\u0001\u0010\u0005J\u000f\u0010¸\u0001\u001a\u00020\b¢\u0006\u0005\b¸\u0001\u0010\u0005J\u0011\u0010¹\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b¹\u0001\u0010\u0005J\u0011\u0010º\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\bº\u0001\u0010\u0005J\u0011\u0010»\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b»\u0001\u0010\u0005J\u0011\u0010¼\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b¼\u0001\u0010\u0005J\u0011\u0010½\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b½\u0001\u0010\u0005J\u0011\u0010¾\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b¾\u0001\u0010\u0005J\u0011\u0010¿\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b¿\u0001\u0010\u0005J\u001a\u0010Á\u0001\u001a\u00020\b2\u0007\u0010À\u0001\u001a\u00020(H\u0016¢\u0006\u0005\bÁ\u0001\u0010IJ\u0011\u0010Â\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\bÂ\u0001\u0010\u0005J\u0011\u0010Ã\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\bÃ\u0001\u0010\u0005J\u0011\u0010Ä\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\bÄ\u0001\u0010\u0005J\u0018\u0010Æ\u0001\u001a\u00020\b2\u0007\u0010Å\u0001\u001a\u00020\u000b¢\u0006\u0005\bÆ\u0001\u0010\u000eR*\u0010Î\u0001\u001a\u00030Ç\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R!\u0010Ô\u0001\u001a\u00030Ï\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001R\u001c\u0010Ø\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R!\u0010Ü\u0001\u001a\n\u0012\u0005\u0012\u00030±\u00010Ù\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u001c\u0010à\u0001\u001a\u0005\u0018\u00010Ý\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u001c\u0010ä\u0001\u001a\u0005\u0018\u00010á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u001a\u0010è\u0001\u001a\u00030å\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u001c\u0010ì\u0001\u001a\u0005\u0018\u00010é\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u001c\u0010ð\u0001\u001a\u0005\u0018\u00010í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u001c\u0010ô\u0001\u001a\u0005\u0018\u00010ñ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u001c\u0010ø\u0001\u001a\u0005\u0018\u00010õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u001f\u0010û\u0001\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bù\u0001\u0010Ñ\u0001\u001a\u0005\bú\u0001\u00101R!\u0010\u0080\u0002\u001a\u00030ü\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bý\u0001\u0010Ñ\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u001e\u0010\u0084\u0002\u001a\t\u0012\u0004\u0012\u00020(0\u0081\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R\u001e\u0010\u0087\u0002\u001a\t\u0012\u0004\u0012\u00020(0\u0081\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0085\u0002\u0010\u0086\u0002¨\u0006\u008a\u0002"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas_revamp/ui/EasComposeFragment;", "LKe/MY3jR;", "Lnet/one97/paytm/moneytransfer/eas/helper/Bv3FS;", "LAo/MY3jR;", "<init>", "()V", "Landroid/view/Window;", "window", "", "hTBFqFPh", "(Landroid/view/Window;)V", "", "message", "yhHcx", "(Ljava/lang/String;)V", "Landroid/content/Context;", "fragmentContext", "aI4k8", "(Landroid/content/Context;)V", "loadedUrl", "k3ZBqHt3", "url", "urlFromCombinationOrChat", "vpa", "mcc", "hYBrF", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "vxfwH", "qxaeMne0", "ot8ywK", "Lef/LNd998w;", "hmKWj3", "()Lef/LNd998w;", "Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;", AddMoneyConstants.THIRD_PARTY_ERROR, "hb3ZhO", "(Lnet/one97/paytm/pluginupi/common/network/N1vNRFSd;)V", "Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/EasAlertBottomSheetUiModel;", "data", "Lkotlin/Function1;", "", "isShown", "eHqOrL0f", "(Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/EasAlertBottomSheetUiModel;Lkotlin/jvm/functions/Function1;)V", "Landroidx/fragment/app/FragmentActivity;", "nXpFZpm", "()Landroidx/fragment/app/FragmentActivity;", "rTaR0", "fXhhr6w", "()Z", "mpin", "arqc", "bioAuthCred", "bdisc7a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "reason", "fqMRXWn", "o5jRF", "hjl7J", "eeNMl", "walletPasscodeToken", "isWalletTxn", "waq9tYt", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "bJbjytx9", "rDW7xvU", "Landroid/os/Bundle;", "h0P4LE", "(Landroid/os/Bundle;)V", "vpxfL5", "(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;", "isTwoFAApplicable", "ag50RLn1", "(Z)V", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;", "baseClass", SDKConstants.KEY_REFERENCE_ID, "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "bglEEIR", "(Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentBaseClass;Ljava/lang/String;)Ljava/util/HashMap;", "Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;", "instrumentItem", "Lkotlin/ParameterName;", "name", "success", "actionAfterBalanceFetched", "l9JoL", "(Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;Lkotlin/jvm/functions/Function1;)V", "showWithoutReEnter", "instrument", "i73tA", "(ZLnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;)V", "b4SuACK", "vxViW", "Lnet/one97/paytm/eventflux/model/UpiProfileEventFluxModel;", "model", "oc8Tbfa", "(Lnet/one97/paytm/eventflux/model/UpiProfileEventFluxModel;)V", "oUtADv", "Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/PreSelectionAlertUiModel;", "uiModel", "dNJwzjp3", "(Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/PreSelectionAlertUiModel;)V", "yx4qN1St", "typeOfBottomSheet", "Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/AlertBottomSheetButton;", "button", "gqSXcI", "(Ljava/lang/String;Lnet/one97/paytm/moneytransfer/eas/model/bottomsheet/AlertBottomSheetButton;)V", "ybuvckV", "LBf/N1vNRFSd;", "dialogType", "galleryScanName", "xpah1X", "(LBf/N1vNRFSd;Ljava/lang/String;)V", "cAStK", "ofGNXQ6U", "t9z87atr", "(LBf/N1vNRFSd;)V", "f5ULtAb", "member", "gVPJ4", "nixfT0", "r3XKhbvb", "bnJzqfq", "(Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;)V", "lJbmTkk", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "yuVF0a", "Lkf/MY3jR$N1vNRFSd;", "state", "pI1P8L2", "(Lkf/MY3jR$N1vNRFSd;)V", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "context", "onAttach", "mJ8rD82V", "veWbWp", "typeOfBottomsheet", "title", "isCancellable", "positiveButtonText", "neutralButtonText", "positiveButtonAction", "neutralButtonAction", "dismissAction", "aNX6Tlo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "zLvhw", p524r4.HicDZW.KEY_ACC_REF_ID, "xDJjduz", "loOdI", "is2FAApplicable", "tfU2Um2C", "ilErYR", "eHSR2Y6h", "rqdlQdup", "Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceErrorEnum;", "errorUPI", "mCGnzV2j", "(Lnet/one97/paytm/common/utility/UPICheckBalanceWrapper$UPICheckBalanceErrorEnum;Lnet/one97/paytm/upi/transaction/common/models/payment/PaymentInstrumentItem;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "deepLink", "uIJsixdt", "onStop", "onDestroyView", "s6YWl", "xtQACAHT", "dPwO8aR", "jLPNJQ", "iqeJCB", "fUgw8K", "mtvoSHYx", "gSaZIdj", "isVerified", "j22Ow9vN", "z8FYmQ", "pShAnnp", "onResume", "type", "gQPRgpV", "LUe/AAnYcst;", "vo5p9AUA", "LUe/AAnYcst;", "qi41xwp", "()LUe/AAnYcst;", "setMtViewModelFactory", "(LUe/AAnYcst;)V", "mtViewModelFactory", "Lnet/one97/paytm/moneytransfer/eas/viewmodel/AlertBottomSheetViewModel;", "gmzPK", "Lkotlin/Lazy;", "yCg4C59z", "()Lnet/one97/paytm/moneytransfer/eas/viewmodel/AlertBottomSheetViewModel;", "alertViewModel", "Lnet/one97/paytm/moneytransfer/eas/view/fragment/O5Z56VT6;", "zYD7SXW6", "Lnet/one97/paytm/moneytransfer/eas/view/fragment/O5Z56VT6;", "easAlertBottomSheet", "Lby9d0b1/AAnYcst;", "xINpNt2d", "Lby9d0b1/AAnYcst;", "setMpinResult", "Lcom/paytm/integrity/securitymonitor/DeviceIntegrityObserver;", "fdmP9GD", "Lcom/paytm/integrity/securitymonitor/DeviceIntegrityObserver;", "deviceIntegrityObserver", "Lkotlinx/coroutines/IDClkQ0;", "vskcqLTQ", "Lkotlinx/coroutines/IDClkQ0;", "eventSubscriberJob", "Lnet/one97/paytm/upi/onboarding/registration/view/MY3jR;", "pz7TsV", "Lnet/one97/paytm/upi/onboarding/registration/view/MY3jR;", "securityPopup", "Lnet/one97/storefront/view/fragment/SFBaseFragment;", "dNE3s", "Lnet/one97/storefront/view/fragment/SFBaseFragment;", "sfFragment", "Lnet/one97/paytm/moneytransfer/databinding/EasComposeFragmentBinding;", "i2VlO", "Lnet/one97/paytm/moneytransfer/databinding/EasComposeFragmentBinding;", "binding", "Lnet/one97/paytm/moneytransfer/eas_revamp/ui/FtRxP0tp;", "zigsCJW", "Lnet/one97/paytm/moneytransfer/eas_revamp/ui/FtRxP0tp;", "instrumentSheet", "Lnet/one97/paytm/moneytransfer/eas_revamp/ui/MCUSO;", "ca3iT", "Lnet/one97/paytm/moneytransfer/eas_revamp/ui/MCUSO;", "preSelectionComposeSheetFragment", "bBHqyf", "m4NIP", "is3DotsMenuEnabled", "Lnet/one97/paytm/moneytransfer/eas_revamp/viewmodel/EasComposeVM;", "xnFvJEz", "ydWkWRd", "()Lnet/one97/paytm/moneytransfer/eas_revamp/viewmodel/EasComposeVM;", "viewModel", "Landroidx/lifecycle/AfGFIA;", "cOkM2", "Landroidx/lifecycle/AfGFIA;", "legacyConsentCBLiveData", "qg4zObi", "()Landroidx/lifecycle/AfGFIA;", "consentCBLiveData", "sRtu3PUY", "MY3jR", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EasComposeFragment extends Ke.MY3jR implements net.one97.paytm.moneytransfer.eas.helper.Bv3FS, Ao.MY3jR {

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ytgMq = 8;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final androidx.lifecycle.AfGFIA legacyConsentCBLiveData;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public MCUSO preSelectionComposeSheetFragment;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public SFBaseFragment sfFragment;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public DeviceIntegrityObserver deviceIntegrityObserver;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public EasComposeFragmentBinding binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public net.one97.paytm.upi.onboarding.registration.view.MY3jR securityPopup;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Ue.AAnYcst mtViewModelFactory;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public IDClkQ0 eventSubscriberJob;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public by9d0b1.AAnYcst setMpinResult;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public net.one97.paytm.moneytransfer.eas.view.fragment.O5Z56VT6 easAlertBottomSheet;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public FtRxP0tp instrumentSheet;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy alertViewModel = androidx.fragment.app.BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(AlertBottomSheetViewModel.class), new SFMiYa(this), new U080F(null, this), new VI3TfJlk(this));

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy is3DotsMenuEnabled = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(EasComposeFragment.xpUQKT(this.njNibPNp));
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Ge.AAnYcst.values().length];
            try {
                iArr[Ge.AAnYcst.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Ge.AAnYcst.ABORTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Ge.AAnYcst.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Ge.AAnYcst.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[Bf.N1vNRFSd.values().length];
            try {
                iArr2[Bf.N1vNRFSd.GALLERY_SCAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Bf.N1vNRFSd.UNVERIFIED_MERCHANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AXWzg4r(Function0 function0, Lazy lazy) {
            super(0);
            this.$extrasProducer = function0;
            this.$owner$delegate = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            if (function0 != null && (mY3jR = (giothpj5.MY3jR) function0.invoke()) != null) {
                return mY3jR;
            }
            androidx.lifecycle.VaiTyLF vaiTyLFELbhX59K = androidx.fragment.app.BgOcqi.eLbhX59K(this.$owner$delegate);
            androidx.lifecycle.SFMiYa sFMiYa = vaiTyLFELbhX59K instanceof androidx.lifecycle.SFMiYa ? (androidx.lifecycle.SFMiYa) vaiTyLFELbhX59K : null;
            return sFMiYa != null ? sFMiYa.getDefaultViewModelCreationExtras() : giothpj5.MY3jR.AAnYcst.eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements net.one97.paytm.upi.onboarding.registration.view.MY3jR.InterfaceC2062MY3jR {
        public Bv3FS() {
        }

        @Override // net.one97.paytm.upi.onboarding.registration.view.MY3jR.InterfaceC2062MY3jR
        public void onDismiss() {
            p138ef.LNd998w lNd998wHmKWj3 = EasComposeFragment.this.hmKWj3();
            if (lNd998wHmKWj3 != null) {
                PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
                lNd998wHmKWj3.asrpyB(pYiNAdIe.frLjyfw(), pYiNAdIe.jqOPz(), EasComposeFragment.this.getString(net.one97.paytm.moneytransfer.XR9Xco.f3944ok));
            }
            EasComposeFragment.this.mJ8rD82V();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $$this$launch;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ EasComposeFragment this$0;

            /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.ui.EasComposeFragment$GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1662MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[p168ff.MY3jR.values().length];
                    try {
                        iArr[p168ff.MY3jR.DARK_PATTERN.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[p168ff.MY3jR.INLINE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[p168ff.MY3jR.CHECK_BALANCE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(EasComposeFragment easComposeFragment, kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = easComposeFragment;
                this.$$this$launch = qLaNltKD;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$18$lambda$13$lambda$12$lambda$11$lambda$10(PaymentInstrumentItem paymentInstrumentItem, EasComposeFragment easComposeFragment, p322kf.MY3jR.AbstractC1491MY3jR abstractC1491MY3jR, String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
                if (str == null || str.length() == 0) {
                    easComposeFragment.ydWkWRd().d2pAT(p291jf.VI3TfJlk.CHECK_BALANCE, ((p322kf.MY3jR.AbstractC1491MY3jR.C1492MY3jR) abstractC1491MY3jR).eszJ2B0a(), false);
                } else {
                    easComposeFragment.ydWkWRd().vdTItb1(new net.one97.paytm.moneytransfer.eas.helper.AAnYcst(null, str, SDKConstants.SAVINGS, paymentInstrumentItem.getPaymentItemIdentifier()), paymentInstrumentItem);
                    easComposeFragment.ydWkWRd().d2pAT(p291jf.VI3TfJlk.CHECK_BALANCE, ((p322kf.MY3jR.AbstractC1491MY3jR.C1492MY3jR) abstractC1491MY3jR).eszJ2B0a(), true);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$18$lambda$15$lambda$14(EasComposeFragment easComposeFragment, PaymentInstrumentItem paymentInstrumentItem, p322kf.MY3jR.AbstractC1491MY3jR abstractC1491MY3jR, net.one97.paytm.moneytransfer.eas.helper.AAnYcst aAnYcst, UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum, String str) {
                Double doubleOrNull;
                if (aAnYcst != null) {
                    easComposeFragment.ydWkWRd().vdTItb1(aAnYcst, paymentInstrumentItem);
                    easComposeFragment.ydWkWRd().d2pAT(p291jf.VI3TfJlk.CHECK_BALANCE, ((p322kf.MY3jR.AbstractC1491MY3jR.C1492MY3jR) abstractC1491MY3jR).eszJ2B0a(), true);
                    p138ef.LNd998w analytics = easComposeFragment.ydWkWRd().getAnalytics();
                    if (analytics != null) {
                        String strELbhX59K = aAnYcst.eLbhX59K();
                        analytics.cn2fu((strELbhX59K == null || (doubleOrNull = StringsKt.toDoubleOrNull(strELbhX59K)) == null) ? -1.0d : doubleOrNull.doubleValue());
                    }
                } else if (uPICheckBalanceErrorEnum != null) {
                    easComposeFragment.ydWkWRd().d2pAT(p291jf.VI3TfJlk.CHECK_BALANCE, ((p322kf.MY3jR.AbstractC1491MY3jR.C1492MY3jR) abstractC1491MY3jR).eszJ2B0a(), false);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$18$lambda$16(EasComposeFragment easComposeFragment, PaymentInstrumentItem paymentInstrumentItem, p322kf.MY3jR.AbstractC1491MY3jR abstractC1491MY3jR, net.one97.paytm.moneytransfer.eas.helper.AAnYcst aAnYcst, UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum, String str) {
                if (aAnYcst != null) {
                    easComposeFragment.ydWkWRd().vdTItb1(aAnYcst, paymentInstrumentItem);
                }
                easComposeFragment.ydWkWRd().d2pAT(p291jf.VI3TfJlk.CHECK_BALANCE, ((p322kf.MY3jR.AbstractC1491MY3jR.C1492MY3jR) abstractC1491MY3jR).eszJ2B0a(), aAnYcst != null);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$18$lambda$17(EasComposeFragment easComposeFragment, p322kf.MY3jR.AbstractC1491MY3jR abstractC1491MY3jR, boolean z10) {
                easComposeFragment.ydWkWRd().d2pAT(p291jf.VI3TfJlk.CHECK_BALANCE, ((p322kf.MY3jR.AbstractC1491MY3jR.C1492MY3jR) abstractC1491MY3jR).eszJ2B0a(), z10);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$2$lambda$1(EasComposeFragment easComposeFragment, EasAlertBottomSheetUiModel easAlertBottomSheetUiModel, BottomSheetData bottomSheetData, boolean z10) {
                p138ef.LNd998w lNd998wHmKWj3;
                if (z10 && (lNd998wHmKWj3 = easComposeFragment.hmKWj3()) != null) {
                    boolean showTimer = easAlertBottomSheetUiModel.getShowTimer();
                    String stripType = bottomSheetData.getStripType();
                    HashMap extendedInfo = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                    lNd998wHmKWj3.d3penA(false, null, showTimer, stripType, extendedInfo != null ? (String) extendedInfo.getOrDefault("combinationRequestId", null) : null);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$20(EasComposeFragment easComposeFragment, p322kf.MY3jR.AbstractC1491MY3jR abstractC1491MY3jR) {
                FragmentActivity fragmentActivityNXpFZpm;
                FtRxP0tp ftRxP0tp;
                if (easComposeFragment.nXpFZpm() == null || (fragmentActivityNXpFZpm = easComposeFragment.nXpFZpm()) == null || fragmentActivityNXpFZpm.isFinishing() || !easComposeFragment.isAdded() || easComposeFragment.getChildFragmentManager().tV9jQB5() || easComposeFragment.getChildFragmentManager().ixFdeR()) {
                    return;
                }
                FtRxP0tp ftRxP0tp2 = easComposeFragment.instrumentSheet;
                if (ftRxP0tp2 != null && true == ftRxP0tp2.isAdded() && (ftRxP0tp = easComposeFragment.instrumentSheet) != null) {
                    ftRxP0tp.dismiss();
                }
                net.one97.paytm.moneytransfer.eas.view.fragment.AliKj1I.Companion mY3jR = net.one97.paytm.moneytransfer.eas.view.fragment.AliKj1I.INSTANCE;
                p322kf.MY3jR.AbstractC1491MY3jR.O5Z56VT6 o5z56vt6 = (p322kf.MY3jR.AbstractC1491MY3jR.O5Z56VT6) abstractC1491MY3jR;
                String strAXYSYCVY = o5z56vt6.aXYSYCVY();
                int iELbhX59K = o5z56vt6.eLbhX59K();
                String strEszJ2B0a = o5z56vt6.eszJ2B0a();
                p751yo.LNd998w tracker = easComposeFragment.ydWkWRd().pz7TsV().getTracker();
                mY3jR.aXYSYCVY(strAXYSYCVY, iELbhX59K, strEszJ2B0a, tracker != null ? tracker.getCategory() : null).showNow(easComposeFragment.getChildFragmentManager(), net.one97.paytm.moneytransfer.eas.view.fragment.AliKj1I.class.getName());
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$4(EasComposeFragment easComposeFragment) {
                FragmentActivity fragmentActivityNXpFZpm;
                FtRxP0tp ftRxP0tp;
                FtRxP0tp ftRxP0tp2;
                FtRxP0tp ftRxP0tp3;
                FtRxP0tp ftRxP0tp4;
                MCUSO mcuso;
                if (easComposeFragment.instrumentSheet != null) {
                    if ((easComposeFragment.preSelectionComposeSheetFragment != null && ((mcuso = easComposeFragment.preSelectionComposeSheetFragment) == null || mcuso.isAdded())) || easComposeFragment.nXpFZpm() == null || (fragmentActivityNXpFZpm = easComposeFragment.nXpFZpm()) == null || fragmentActivityNXpFZpm.isFinishing() || !easComposeFragment.isAdded() || easComposeFragment.getChildFragmentManager().tV9jQB5() || easComposeFragment.getChildFragmentManager().ixFdeR() || (ftRxP0tp = easComposeFragment.instrumentSheet) == null || !(!ftRxP0tp.isAdded()) || (ftRxP0tp2 = easComposeFragment.instrumentSheet) == null || !(!ftRxP0tp2.isVisible()) || (ftRxP0tp3 = easComposeFragment.instrumentSheet) == null || !(!ftRxP0tp3.isResumed()) || (ftRxP0tp4 = easComposeFragment.instrumentSheet) == null) {
                        return;
                    }
                    ftRxP0tp4.showNow(easComposeFragment.getChildFragmentManager(), FtRxP0tp.class.getName());
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$9$lambda$7(p322kf.MY3jR.AbstractC1491MY3jR abstractC1491MY3jR, EasComposeFragment easComposeFragment, PaymentInstrumentItem paymentInstrumentItem, Mf.RFQ3AA8 rfq3aa8) {
                if ((rfq3aa8 instanceof Mf.RFQ3AA8.LNd998w) || (rfq3aa8 instanceof Mf.RFQ3AA8.C0123RFQ3AA8)) {
                    int i10 = C1662MY3jR.eszJ2B0a[((p322kf.MY3jR.AbstractC1491MY3jR.HicDZW) abstractC1491MY3jR).aXYSYCVY().ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        easComposeFragment.ydWkWRd().zmu1x();
                    }
                } else if (rfq3aa8 instanceof Mf.RFQ3AA8.AAnYcst) {
                    easComposeFragment.ydWkWRd().wF4dOnYr(Intrinsics.areEqual(((Mf.RFQ3AA8.AAnYcst) rfq3aa8).eszJ2B0a().get("awaiting_secured_banner"), "true"), paymentInstrumentItem != null ? paymentInstrumentItem.getAccRefId() : null);
                } else {
                    if (!(rfq3aa8 instanceof Mf.RFQ3AA8.MY3jR)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Objects.toString(((p322kf.MY3jR.AbstractC1491MY3jR.HicDZW) abstractC1491MY3jR).aXYSYCVY());
                    easComposeFragment.ydWkWRd().lCjgB6Qn();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, this.$$this$launch, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            /* JADX WARN: Code duplicated, block: B:156:0x0413  */
            /* JADX WARN: Code duplicated, block: B:43:0x00fa  */
            /* JADX WARN: Code duplicated, block: B:45:0x0102  */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                String accRefId;
                String pspName;
                InstrumentMetaDetails metaDetails;
                InstrumentMetaDetails metaDetails2;
                FtRxP0tp ftRxP0tp;
                p138ef.LNd998w lNd998wHmKWj3;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                final p322kf.MY3jR.AbstractC1491MY3jR abstractC1491MY3jR = (p322kf.MY3jR.AbstractC1491MY3jR) this.L$0;
                if (Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.W7Cnq5.eszJ2B0a)) {
                    FragmentActivity fragmentActivityNXpFZpm = this.this$0.nXpFZpm();
                    if (fragmentActivityNXpFZpm != null) {
                        SvaBAkIt.aXYSYCVY.eLbhX59K().dUI84(fragmentActivityNXpFZpm, this.this$0, null, null, new NetworkCustomError(), false, true);
                    }
                } else if (Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.GU39Hcg.eszJ2B0a)) {
                    this.this$0.mJ8rD82V();
                } else if (Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.RFQ3AA8.eszJ2B0a)) {
                    this.this$0.yx4qN1St();
                } else if (abstractC1491MY3jR instanceof p322kf.MY3jR.AbstractC1491MY3jR.JQAVH) {
                    net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
                    Context contextRequireContext = this.this$0.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    p322kf.MY3jR.AbstractC1491MY3jR.JQAVH jqavh = (p322kf.MY3jR.AbstractC1491MY3jR.JQAVH) abstractC1491MY3jR;
                    rfq3aa8ELbhX59K.oZ7qYn(contextRequireContext, jqavh.aXYSYCVY(), "", jqavh.ivfTYNl(), jqavh.zDWsfFRp(), jqavh.eLbhX59K(), jqavh.eszJ2B0a());
                    FragmentActivity activity = this.this$0.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                } else {
                    net.one97.paytm.moneytransfer.sprint.bioauth.VVpVRy vVpVRy = null;
                    vVpVRy = null;
                    if (abstractC1491MY3jR instanceof p322kf.MY3jR.AbstractC1491MY3jR.SFMiYa) {
                        net.one97.paytm.moneytransfer.eas.helper.HicDZW.eszJ2B0a.yxejkub("preSelectionSheet");
                        this.this$0.ydWkWRd().ueK9oLv(p322kf.MY3jR.AbstractC1491MY3jR.AAnYcst.eszJ2B0a);
                        p322kf.MY3jR.AbstractC1491MY3jR.SFMiYa sFMiYa = (p322kf.MY3jR.AbstractC1491MY3jR.SFMiYa) abstractC1491MY3jR;
                        PreSelectionAlertUiModel preSelectionAlertUiModelEszJ2B0a = sFMiYa.eszJ2B0a();
                        String type = preSelectionAlertUiModelEszJ2B0a != null ? preSelectionAlertUiModelEszJ2B0a.getType() : null;
                        if (Intrinsics.areEqual(type, "COOL_OFF_TIMER") || Intrinsics.areEqual(type, Ac.RFQ3AA8.GTM_KEY_BUS_SEAT_SELECTION_SCREEN_INFO)) {
                            final BottomSheetData preSelectionBottomSheetData = this.this$0.ydWkWRd().pz7TsV().getPreSelectionBottomSheetData();
                            EasComposeFragment easComposeFragment = this.this$0;
                            String string = easComposeFragment.getString(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, easComposeFragment.ydWkWRd().p7HVIC());
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            if (preSelectionBottomSheetData != null) {
                                final EasComposeFragment easComposeFragment2 = this.this$0;
                                final EasAlertBottomSheetUiModel easAlertBottomSheetUiModelPRC4y = easComposeFragment2.yCg4C59z().pRC4y(preSelectionBottomSheetData, null, string);
                                easComposeFragment2.eHqOrL0f(easAlertBottomSheetUiModelPRC4y, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.RNKsLmd
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return EasComposeFragment.GU39Hcg.MY3jR.invokeSuspend$lambda$2$lambda$1(easComposeFragment2, easAlertBottomSheetUiModelPRC4y, preSelectionBottomSheetData, ((Boolean) obj2).booleanValue());
                                    }
                                });
                            }
                        } else {
                            this.this$0.dNJwzjp3(sFMiYa.eszJ2B0a());
                            PreSelectionAlertUiModel preSelectionAlertUiModelEszJ2B0a2 = sFMiYa.eszJ2B0a();
                            if (StringsKt.equals$default(preSelectionAlertUiModelEszJ2B0a2 != null ? preSelectionAlertUiModelEszJ2B0a2.getType() : null, "SENDER_BANK_HEALTH_RED", false, 2, null)) {
                                lNd998wHmKWj3 = this.this$0.hmKWj3();
                                if (lNd998wHmKWj3 != null) {
                                    lNd998wHmKWj3.yiLiUsMh(this.this$0.ydWkWRd().z4RQA(this.this$0.ydWkWRd().pz7TsV()));
                                }
                            } else {
                                PreSelectionAlertUiModel preSelectionAlertUiModelEszJ2B0a3 = sFMiYa.eszJ2B0a();
                                if (StringsKt.equals$default(preSelectionAlertUiModelEszJ2B0a3 != null ? preSelectionAlertUiModelEszJ2B0a3.getType() : null, "RECEIVER_BANK_HEALTH_RED", false, 2, null)) {
                                    lNd998wHmKWj3 = this.this$0.hmKWj3();
                                    if (lNd998wHmKWj3 != null) {
                                        lNd998wHmKWj3.yiLiUsMh(this.this$0.ydWkWRd().z4RQA(this.this$0.ydWkWRd().pz7TsV()));
                                    }
                                }
                            }
                        }
                        p138ef.LNd998w lNd998wHmKWj4 = this.this$0.hmKWj3();
                        if (lNd998wHmKWj4 != null) {
                            PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
                            String strJAcTr = pYiNAdIe.jAcTr();
                            String strYO9p7V = pYiNAdIe.yO9p7V();
                            String strFAt2c = pYiNAdIe.fAt2c();
                            PreSelectionAlertUiModel preSelectionAlertUiModelEszJ2B0a4 = sFMiYa.eszJ2B0a();
                            String message = preSelectionAlertUiModelEszJ2B0a4 != null ? preSelectionAlertUiModelEszJ2B0a4.getMessage() : null;
                            PreSelectionAlertUiModel preSelectionAlertUiModelEszJ2B0a5 = sFMiYa.eszJ2B0a();
                            lNd998wHmKWj4.q1ORKN(strJAcTr, strYO9p7V, strFAt2c, message, preSelectionAlertUiModelEszJ2B0a5 != null ? preSelectionAlertUiModelEszJ2B0a5.getErrorCode() : null);
                        }
                    } else if (Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.Lx1jI.eszJ2B0a)) {
                        this.this$0.ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
                        if (this.this$0.instrumentSheet == null) {
                            this.this$0.instrumentSheet = new FtRxP0tp();
                        }
                        Handler handler = new Handler(Looper.getMainLooper());
                        final EasComposeFragment easComposeFragment3 = this.this$0;
                        Boxing.boxBoolean(handler.postDelayed(new Runnable() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.I1KGSb0S
                            @Override // java.lang.Runnable
                            public final void run() {
                                EasComposeFragment.GU39Hcg.MY3jR.invokeSuspend$lambda$4(easComposeFragment3);
                            }
                        }, 100L));
                    } else if (Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.AAnYcst.eszJ2B0a)) {
                        FtRxP0tp ftRxP0tp2 = this.this$0.instrumentSheet;
                        if (ftRxP0tp2 != null && true == ftRxP0tp2.isAdded() && (ftRxP0tp = this.this$0.instrumentSheet) != null) {
                            ftRxP0tp.dismiss();
                        }
                    } else if (!Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.Bv3FS.eszJ2B0a) && !Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.VVpVRy.eszJ2B0a)) {
                        if (Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.N1vNRFSd.eszJ2B0a)) {
                            this.this$0.s6YWl();
                        } else if (Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.U080F.eszJ2B0a)) {
                            this.this$0.yhHcx("Proceed to payment called");
                            this.this$0.rTaR0();
                        } else if (abstractC1491MY3jR instanceof p322kf.MY3jR.AbstractC1491MY3jR.HicDZW) {
                            p322kf.MY3jR.AbstractC1491MY3jR.HicDZW hicDZW = (p322kf.MY3jR.AbstractC1491MY3jR.HicDZW) abstractC1491MY3jR;
                            p291jf.HicDZW hicDZWEszJ2B0a = hicDZW.eszJ2B0a();
                            FragmentActivity fragmentActivityNXpFZpm2 = this.this$0.nXpFZpm();
                            if (fragmentActivityNXpFZpm2 != null) {
                                final EasComposeFragment easComposeFragment4 = this.this$0;
                                final PaymentInstrumentItem paymentInstrumentItemLdrPnFf5 = easComposeFragment4.ydWkWRd().ldrPnFf5(hicDZWEszJ2B0a.osx7Pl0E());
                                String bioAuthInviteAccRefID = (paymentInstrumentItemLdrPnFf5 == null || (metaDetails2 = paymentInstrumentItemLdrPnFf5.getMetaDetails()) == null) ? null : metaDetails2.getBioAuthInviteAccRefID();
                                String bioAuthInviteVpa = (paymentInstrumentItemLdrPnFf5 == null || (metaDetails = paymentInstrumentItemLdrPnFf5.getMetaDetails()) == null) ? null : metaDetails.getBioAuthInviteVpa();
                                if (bioAuthInviteAccRefID != null && bioAuthInviteVpa != null) {
                                    String strZPJpxWz = hicDZWEszJ2B0a.zPJpxWz();
                                    String strOZ7qYn = hicDZWEszJ2B0a.oZ7qYn();
                                    if (strOZ7qYn == null) {
                                        strOZ7qYn = "";
                                    }
                                    String strLJbmTkk = easComposeFragment4.lJbmTkk();
                                    p291jf.VVpVRy vVpVRyJAM6dcNA = hicDZWEszJ2B0a.jAM6dcNA();
                                    String strEszJ2B0a = vVpVRyJAM6dcNA != null ? vVpVRyJAM6dcNA.eszJ2B0a() : null;
                                    String strD1Kf5 = easComposeFragment4.ydWkWRd().d1Kf5();
                                    String bioAuthRef = paymentInstrumentItemLdrPnFf5.getBioAuthRef();
                                    vVpVRy = new net.one97.paytm.moneytransfer.sprint.bioauth.VVpVRy(strZPJpxWz, strOZ7qYn, strLJbmTkk, strEszJ2B0a, bioAuthInviteAccRefID, bioAuthInviteVpa, "", strD1Kf5, bioAuthRef == null ? "" : bioAuthRef, paymentInstrumentItemLdrPnFf5.getBankRefUrl(), net.one97.paytm.moneytransfer.sprint.bioauth.SFMiYa.eszJ2B0a(paymentInstrumentItemLdrPnFf5.getCredsAllowed()), null, easComposeFragment4.ydWkWRd().z4RQA(easComposeFragment4.ydWkWRd().pz7TsV()), easComposeFragment4.ydWkWRd().p7HVIC(), EmiUtil.EMI_PLAN_REQUEST_CODE, null);
                                }
                                Function1 function1 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.UjGBKKw
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return EasComposeFragment.GU39Hcg.MY3jR.invokeSuspend$lambda$9$lambda$7(abstractC1491MY3jR, easComposeFragment4, paymentInstrumentItemLdrPnFf5, (Mf.RFQ3AA8) obj2);
                                    }
                                };
                                if (vVpVRy != null) {
                                    int i10 = C1662MY3jR.eszJ2B0a[hicDZW.aXYSYCVY().ordinal()];
                                    if (i10 == 1) {
                                        easComposeFragment4.ydWkWRd().b1ifR025(hicDZWEszJ2B0a);
                                    } else if (i10 != 2) {
                                        if (i10 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        easComposeFragment4.ydWkWRd().qOG2riO(hicDZWEszJ2B0a);
                                    }
                                    net.one97.paytm.moneytransfer.sprint.bioauth.Bv3FS.eszJ2B0a.oZ7qYn(fragmentActivityNXpFZpm2, hicDZW.aXYSYCVY(), vVpVRy, function1);
                                }
                            }
                        } else if (Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.JmXmcSi.eszJ2B0a)) {
                            this.this$0.yhHcx("ShowInstrumentRules");
                            this.this$0.veWbWp();
                        } else if (Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.XbU7b.eszJ2B0a)) {
                            EasComposeFragment easComposeFragment5 = this.this$0;
                            ExtensionsKt.z3luKc(easComposeFragment5, easComposeFragment5.getString(net.one97.paytm.moneytransfer.XR9Xco.mt_international_concent_denied), 0, 2, null);
                        } else if (Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.LNd998w.eszJ2B0a)) {
                            EasComposeFragment easComposeFragment6 = this.this$0;
                            ExtensionsKt.z3luKc(easComposeFragment6, easComposeFragment6.getString(net.one97.paytm.moneytransfer.XR9Xco.mt_disabled_step_two), 0, 2, null);
                            EasComposeVM.s7zrvy2V(this.this$0.ydWkWRd(), "eas_disabled_step_two", null, null, null, null, null, null, null, 254, null);
                        } else if (abstractC1491MY3jR instanceof p322kf.MY3jR.AbstractC1491MY3jR.C1492MY3jR) {
                            p322kf.MY3jR.AbstractC1491MY3jR.C1492MY3jR c1492MY3jR = (p322kf.MY3jR.AbstractC1491MY3jR.C1492MY3jR) abstractC1491MY3jR;
                            final PaymentInstrumentItem paymentInstrumentItemLdrPnFf6 = this.this$0.ydWkWRd().ldrPnFf5(c1492MY3jR.eszJ2B0a().osx7Pl0E());
                            if (paymentInstrumentItemLdrPnFf6 != null) {
                                final EasComposeFragment easComposeFragment7 = this.this$0;
                                if (StringsKt.equals$default(paymentInstrumentItemLdrPnFf6.getPaymentMode(), "UPI_LITE", false, 2, null)) {
                                    FragmentActivity activity2 = easComposeFragment7.getActivity();
                                    String accRefId2 = paymentInstrumentItemLdrPnFf6.getAccRefId();
                                    if (accRefId2 != null && (pspName = paymentInstrumentItemLdrPnFf6.getPspName()) != null) {
                                        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
                                        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
                                        upiPluginUPILiteInteractor.elpzZmY((PaytmActivity) activity2, accRefId2, pspName, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, "LiteBalanceEAS", easComposeFragment7.ydWkWRd().d1Kf5(), androidx.lifecycle.CuakH3s9.eszJ2B0a(easComposeFragment7.ydWkWRd()), new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.QChIE25g
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj2, Object obj3) {
                                                return EasComposeFragment.GU39Hcg.MY3jR.invokeSuspend$lambda$18$lambda$13$lambda$12$lambda$11$lambda$10(paymentInstrumentItemLdrPnFf6, easComposeFragment7, abstractC1491MY3jR, (String) obj2, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj3);
                                            }
                                        });
                                    }
                                } else if (StringsKt.equals$default(paymentInstrumentItemLdrPnFf6.getPaymentMode(), "BALANCE", false, 2, null)) {
                                    final PaymentInstrumentItem paymentInstrumentItemLdrPnFf7 = easComposeFragment7.ydWkWRd().ldrPnFf5(c1492MY3jR.eszJ2B0a().osx7Pl0E());
                                    if (paymentInstrumentItemLdrPnFf7 != null) {
                                        easComposeFragment7.ydWkWRd().x2wCHV(paymentInstrumentItemLdrPnFf7, new Function3() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.UvR31Td
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                                return EasComposeFragment.GU39Hcg.MY3jR.invokeSuspend$lambda$18$lambda$15$lambda$14(easComposeFragment7, paymentInstrumentItemLdrPnFf7, abstractC1491MY3jR, (net.one97.paytm.moneytransfer.eas.helper.AAnYcst) obj2, (UPICheckBalanceWrapper.UPICheckBalanceErrorEnum) obj3, (String) obj4);
                                            }
                                        });
                                    }
                                } else if (net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.LNd998w.ivfTYNl(paymentInstrumentItemLdrPnFf6)) {
                                    UhFXwfhx uhFXwfhxQ1ORKN = UhFXwfhx.pOWyalWZ.q1ORKN();
                                    Context contextRequireContext2 = easComposeFragment7.requireContext();
                                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                                    if (uhFXwfhxQ1ORKN.loUCr(contextRequireContext2)) {
                                        easComposeFragment7.ydWkWRd().vZVj6pRS(paymentInstrumentItemLdrPnFf6, new Function3() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.O0DWnU
                                            @Override // kotlin.jvm.functions.Function3
                                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                                return EasComposeFragment.GU39Hcg.MY3jR.invokeSuspend$lambda$18$lambda$16(easComposeFragment7, paymentInstrumentItemLdrPnFf6, abstractC1491MY3jR, (net.one97.paytm.moneytransfer.eas.helper.AAnYcst) obj2, (UPICheckBalanceWrapper.UPICheckBalanceErrorEnum) obj3, (String) obj4);
                                            }
                                        });
                                    } else {
                                        easComposeFragment7.l9JoL(paymentInstrumentItemLdrPnFf6, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.QLaNltKD
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj2) {
                                                return EasComposeFragment.GU39Hcg.MY3jR.invokeSuspend$lambda$18$lambda$17(easComposeFragment7, abstractC1491MY3jR, ((Boolean) obj2).booleanValue());
                                            }
                                        });
                                    }
                                } else {
                                    easComposeFragment7.l9JoL(paymentInstrumentItemLdrPnFf6, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.QLaNltKD
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return EasComposeFragment.GU39Hcg.MY3jR.invokeSuspend$lambda$18$lambda$17(easComposeFragment7, abstractC1491MY3jR, ((Boolean) obj2).booleanValue());
                                        }
                                    });
                                }
                            }
                        } else if (abstractC1491MY3jR instanceof p322kf.MY3jR.AbstractC1491MY3jR.Gyx10a) {
                            PaymentInstrumentItem paymentInstrumentItemLdrPnFf8 = this.this$0.ydWkWRd().ldrPnFf5(((p322kf.MY3jR.AbstractC1491MY3jR.Gyx10a) abstractC1491MY3jR).eszJ2B0a().osx7Pl0E());
                            if (paymentInstrumentItemLdrPnFf8 != null && (accRefId = paymentInstrumentItemLdrPnFf8.getAccRefId()) != null) {
                                this.this$0.xDJjduz(accRefId);
                            }
                        } else if (abstractC1491MY3jR instanceof p322kf.MY3jR.AbstractC1491MY3jR.Jg4Z0Io9) {
                            this.this$0.uIJsixdt(((p322kf.MY3jR.AbstractC1491MY3jR.Jg4Z0Io9) abstractC1491MY3jR).eszJ2B0a());
                        } else if (abstractC1491MY3jR instanceof p322kf.MY3jR.AbstractC1491MY3jR.XR9Xco) {
                            this.this$0.oUtADv(((p322kf.MY3jR.AbstractC1491MY3jR.XR9Xco) abstractC1491MY3jR).eszJ2B0a());
                        } else if (abstractC1491MY3jR instanceof p322kf.MY3jR.AbstractC1491MY3jR.AXWzg4r) {
                            this.this$0.xpah1X(Bf.N1vNRFSd.GALLERY_SCAN, ((p322kf.MY3jR.AbstractC1491MY3jR.AXWzg4r) abstractC1491MY3jR).eszJ2B0a());
                        } else if (Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.NUIvmoc.eszJ2B0a)) {
                            EasComposeFragment.eQ6LSz5a(this.this$0, Bf.N1vNRFSd.UNVERIFIED_MERCHANT, null, 2, null);
                        } else if (Intrinsics.areEqual(abstractC1491MY3jR, p322kf.MY3jR.AbstractC1491MY3jR.VI3TfJlk.eszJ2B0a)) {
                            EasComposeVM.csdTuPIG(this.this$0.ydWkWRd(), true, false, 2, null);
                        } else {
                            if (!(abstractC1491MY3jR instanceof p322kf.MY3jR.AbstractC1491MY3jR.O5Z56VT6)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Handler handler2 = new Handler(Looper.getMainLooper());
                            final EasComposeFragment easComposeFragment8 = this.this$0;
                            Boxing.boxBoolean(handler2.postDelayed(new Runnable() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.YcaGN
                                @Override // java.lang.Runnable
                                public final void run() {
                                    EasComposeFragment.GU39Hcg.MY3jR.invokeSuspend$lambda$20(easComposeFragment8, abstractC1491MY3jR);
                                }
                            }, 150L));
                        }
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(p322kf.MY3jR.AbstractC1491MY3jR abstractC1491MY3jR, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(abstractC1491MY3jR, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = EasComposeFragment.this.new GU39Hcg(continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                kotlinx.coroutines.flow.HicDZW effect = EasComposeFragment.this.ydWkWRd().getEffect();
                androidx.lifecycle.VI3TfJlk lifecycle = EasComposeFragment.this.getLifecycle();
                Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = androidx.lifecycle.JQAVH.aXYSYCVY(effect, lifecycle, null, 2, null);
                MY3jR mY3jR = new MY3jR(EasComposeFragment.this, qLaNltKD, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZWAXYSYCVY, mY3jR, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Fragment invoke() {
            return this.$this_viewModels;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EasComposeFragment.this.new HicDZW(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FragmentActivity fragmentActivityNXpFZpm = EasComposeFragment.this.nXpFZpm();
            if (fragmentActivityNXpFZpm != null) {
                EasComposeFragment.this.deviceIntegrityObserver = DeviceIntegrityObserver.INSTANCE.init(fragmentActivityNXpFZpm, net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.sMxPLer(fragmentActivityNXpFZpm));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements Ve.RFQ3AA8.AAnYcst {
        public JQAVH() {
        }

        @Override // Ve.RFQ3AA8.AAnYcst
        public void eszJ2B0a(com.paytm.eventflux.sdk.GU39Hcg eventFluxModel, com.paytm.eventflux.sdk.HicDZW hicDZW) {
            CampaignInfo campaignInfo;
            EasComposeFragment easComposeFragment;
            p138ef.LNd998w lNd998wHmKWj3;
            Map sourceInstruments;
            Collection collectionValues;
            Object next;
            InstrumentData instrumentData;
            Map sourceInstruments2;
            Collection<PaymentInstrumentItem> collectionValues2;
            Intrinsics.checkNotNullParameter(eventFluxModel, "eventFluxModel");
            if (eventFluxModel instanceof UpiProfileEventFluxModel) {
                EasComposeFragment.this.yhHcx("onProfileUpdated() called");
                EasComposeFragment.this.oc8Tbfa((UpiProfileEventFluxModel) eventFluxModel);
            } else if (eventFluxModel instanceof KYCDataUpdateModel) {
                EasComposeFragment.this.yhHcx("KYC detail updated");
                if (((KYCDataUpdateModel) eventFluxModel).getStatus()) {
                    EasComposeVM.csdTuPIG(EasComposeFragment.this.ydWkWRd(), true, false, 2, null);
                }
            } else if (eventFluxModel instanceof net.one97.paytm.pluginupi.eventflux.MY3jR) {
                if (StringsKt.equals(((net.one97.paytm.pluginupi.eventflux.MY3jR) eventFluxModel).getSource(), "sync", true)) {
                    InstrumentData instrumentData2 = EasComposeFragment.this.ydWkWRd().pz7TsV().getInstrumentData();
                    if (instrumentData2 != null && (sourceInstruments = instrumentData2.getSourceInstruments()) != null && (collectionValues = sourceInstruments.values()) != null) {
                        Iterator it2 = collectionValues.iterator();
                        do {
                            if (!it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!Intrinsics.areEqual(((PaymentInstrumentItem) next).getPaymentMode(), "UPI_LITE"));
                        PaymentInstrumentItem paymentInstrumentItem = (PaymentInstrumentItem) next;
                        if (paymentInstrumentItem != null) {
                            BalanceData balanceData = paymentInstrumentItem.getBalanceData();
                            if (balanceData != null) {
                                balanceData.setTotalBalanceInString(null);
                                balanceData.setTotalBalance(null);
                                balanceData.setTotalBalanceNarration(null);
                                balanceData.setTotalBalancePrefix(null);
                                balanceData.setTotalBalancePreExpansionDescription(null);
                            }
                            paymentInstrumentItem.setErrorSubHeading(null);
                            paymentInstrumentItem.setErrorSubHeadingColorCode(null);
                        }
                    }
                    EasComposeVM.dxmdhl6(EasComposeFragment.this.ydWkWRd(), null, 1, null);
                }
            } else if (eventFluxModel instanceof p289jd.LNd998w) {
                p289jd.LNd998w lNd998w = (p289jd.LNd998w) eventFluxModel;
                JsonObject data = lNd998w.getData();
                String strOZ7qYn = data != null ? ExtensionsKt.oZ7qYn(data, "action") : null;
                EasComposeFragment.this.yhHcx("lastAction -> " + strOZ7qYn);
                if (Intrinsics.areEqual(lNd998w.getFlow(), "userOnboarding")) {
                    EasComposeFragment easComposeFragment2 = EasComposeFragment.this;
                    Pair fluxCampaignInfoActionPair = easComposeFragment2.ydWkWRd().getFluxCampaignInfoActionPair();
                    easComposeFragment2.yhHcx("moneyTransferv2PaymentViewModel.fluxCampaignInfoActionPair?.first -> " + (fluxCampaignInfoActionPair != null ? (CampaignInfo) fluxCampaignInfoActionPair.getFirst() : null));
                    EasComposeFragment.this.yhHcx("eventFluxModel.data != null -> " + (lNd998w.getData() != null));
                    if (lNd998w.getData() != null && strOZ7qYn != null && strOZ7qYn.length() != 0) {
                        Pair fluxCampaignInfoActionPair2 = EasComposeFragment.this.ydWkWRd().getFluxCampaignInfoActionPair();
                        if ((fluxCampaignInfoActionPair2 != null ? (CampaignInfo) fluxCampaignInfoActionPair2.getFirst() : null) != null) {
                            EasComposeVM easComposeVMYdWkWRd = EasComposeFragment.this.ydWkWRd();
                            Pair fluxCampaignInfoActionPair3 = EasComposeFragment.this.ydWkWRd().getFluxCampaignInfoActionPair();
                            easComposeVMYdWkWRd.aYNvW(new Pair(fluxCampaignInfoActionPair3 != null ? (CampaignInfo) fluxCampaignInfoActionPair3.getFirst() : null, strOZ7qYn));
                            Pair fluxCampaignInfoActionPair4 = EasComposeFragment.this.ydWkWRd().getFluxCampaignInfoActionPair();
                            if (fluxCampaignInfoActionPair4 != null && (campaignInfo = (CampaignInfo) fluxCampaignInfoActionPair4.getFirst()) != null && (lNd998wHmKWj3 = (easComposeFragment = EasComposeFragment.this).hmKWj3()) != null) {
                                lNd998wHmKWj3.gA0EO(campaignInfo, strOZ7qYn, easComposeFragment.ydWkWRd().adXMZ().zDWsfFRp());
                            }
                            EasComposeFragment.this.ydWkWRd().adXMZ().egsKh(null);
                            EasComposeVM.csdTuPIG(EasComposeFragment.this.ydWkWRd(), true, false, 2, null);
                        }
                    }
                }
            }
            if (hicDZW != EventType.BIO_AUTH_DEREGISTER || (instrumentData = EasComposeFragment.this.ydWkWRd().pz7TsV().getInstrumentData()) == null || (sourceInstruments2 = instrumentData.getSourceInstruments()) == null || (collectionValues2 = sourceInstruments2.values()) == null) {
                return;
            }
            for (PaymentInstrumentItem paymentInstrumentItem2 : collectionValues2) {
                InstrumentMetaDetails metaDetails = paymentInstrumentItem2.getMetaDetails();
                if (metaDetails != null) {
                    metaDetails.setBioAuthRef(null);
                }
                JsonObject metaDataJson = paymentInstrumentItem2.getMetaDataJson();
                if (metaDataJson != null) {
                    p604to.MY3jR.aXYSYCVY(metaDataJson, Hj.NUIvmoc.eszJ2B0a.uYRSwDm());
                }
                if (metaDataJson != null) {
                    paymentInstrumentItem2.setMetaDataJson(metaDataJson);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends SuspendLambda implements Function2 {
        final /* synthetic */ PaymentBaseClass $baseclass;
        final /* synthetic */ Ref.ObjectRef<Double> $walletBal;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ boolean $is2FAApplicable;
            final /* synthetic */ Ref.ObjectRef<Double> $walletBal;
            int label;
            final /* synthetic */ EasComposeFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(Ref.ObjectRef<Double> objectRef, EasComposeFragment easComposeFragment, boolean z10, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$walletBal = objectRef;
                this.this$0 = easComposeFragment;
                this.$is2FAApplicable = z10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$walletBal, this.this$0, this.$is2FAApplicable, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.$walletBal.element.doubleValue() >= Double.parseDouble(this.this$0.ydWkWRd().p7HVIC())) {
                    this.this$0.ag50RLn1(this.$is2FAApplicable);
                } else {
                    this.this$0.tfU2Um2C(this.$is2FAApplicable);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Object $instrument;
            final /* synthetic */ boolean $is2FAApplicable;
            int label;
            final /* synthetic */ EasComposeFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Object obj, EasComposeFragment easComposeFragment, boolean z10, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$instrument = obj;
                this.this$0 = easComposeFragment;
                this.$is2FAApplicable = z10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$instrument, this.this$0, this.$is2FAApplicable, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Double totalBalance;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                BalanceData balanceData = ((PaymentInstrumentItem) this.$instrument).getBalanceData();
                if (((balanceData == null || (totalBalance = balanceData.getTotalBalance()) == null) ? 0.0d : totalBalance.doubleValue()) >= this.this$0.ydWkWRd().puVo4fuE()) {
                    this.this$0.ag50RLn1(this.$is2FAApplicable);
                } else {
                    this.this$0.tfU2Um2C(this.$is2FAApplicable);
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JmXmcSi(Ref.ObjectRef<Double> objectRef, PaymentBaseClass paymentBaseClass, Continuation<? super JmXmcSi> continuation) {
            super(2, continuation);
            this.$walletBal = objectRef;
            this.$baseclass = paymentBaseClass;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(final EasComposeFragment easComposeFragment, final PaymentBaseClass paymentBaseClass, final boolean z10, List list) {
            final Object obj = list.get(1);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem");
            easComposeFragment.ydWkWRd().x2wCHV((PaymentInstrumentItem) obj, new Function3() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.CWlPQz9u
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return EasComposeFragment.JmXmcSi.invokeSuspend$lambda$2$lambda$1(paymentBaseClass, easComposeFragment, obj, z10, (net.one97.paytm.moneytransfer.eas.helper.AAnYcst) obj2, (UPICheckBalanceWrapper.UPICheckBalanceErrorEnum) obj3, (String) obj4);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$lambda$1(PaymentBaseClass paymentBaseClass, EasComposeFragment easComposeFragment, Object obj, boolean z10, net.one97.paytm.moneytransfer.eas.helper.AAnYcst aAnYcst, UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum, String str) {
            PaymentInstrumentItem selectedSenderInstrument;
            if (aAnYcst != null) {
                InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
                if (instrumentData != null && (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) != null) {
                    easComposeFragment.ydWkWRd().vdTItb1(aAnYcst, selectedSenderInstrument);
                }
                androidx.lifecycle.RkdvoZ viewLifecycleOwner = easComposeFragment.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), kotlinx.coroutines.Q5YIo.eLbhX59K(), null, new MY3jR(obj, easComposeFragment, z10, null), 2, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EasComposeFragment.this.new JmXmcSi(this.$walletBal, this.$baseclass, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final boolean zAVvcBYIN = EasComposeFragment.this.ydWkWRd().aVvcBYIN();
                if (this.$walletBal.element == null) {
                    UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
                    Context contextRequireContext = EasComposeFragment.this.requireContext();
                    InstrumentData instrumentData = this.$baseclass.getInstrumentData();
                    Object[] objArr = {contextRequireContext, instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null};
                    final EasComposeFragment easComposeFragment = EasComposeFragment.this;
                    final PaymentBaseClass paymentBaseClass = this.$baseclass;
                    upiUtilsKT.aB0u11(objArr, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.BgOcqi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return EasComposeFragment.JmXmcSi.invokeSuspend$lambda$2(easComposeFragment, paymentBaseClass, zAVvcBYIN, (List) obj2);
                        }
                    });
                } else {
                    MNBnd mNBndELbhX59K = kotlinx.coroutines.Q5YIo.eLbhX59K();
                    AAnYcst aAnYcst = new AAnYcst(this.$walletBal, EasComposeFragment.this, zAVvcBYIN, null);
                    this.label = 1;
                    if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, aAnYcst, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JmXmcSi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1<Boolean, Unit> $actionAfterBalanceFetched;
        final /* synthetic */ PaymentInstrumentItem $instrumentItem;
        final /* synthetic */ PaymentInstrumentItem $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(PaymentInstrumentItem paymentInstrumentItem, Function1<? super Boolean, Unit> function1, PaymentInstrumentItem paymentInstrumentItem2, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$it = paymentInstrumentItem;
            this.$actionAfterBalanceFetched = function1;
            this.$instrumentItem = paymentInstrumentItem2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EasComposeFragment.this.new LNd998w(this.$it, this.$actionAfterBalanceFetched, this.$instrumentItem, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Context contextRequireContext = EasComposeFragment.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    EasComposeFragment easComposeFragment = EasComposeFragment.this;
                    PaymentInstrumentItem paymentInstrumentItem = this.$it;
                    this.label = 1;
                    obj = net.one97.paytm.moneytransfer.eas.helper.MY3jR.eszJ2B0a(contextRequireContext, 0, easComposeFragment, paymentInstrumentItem, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                EasComposeFragment.this.ydWkWRd().vdTItb1((net.one97.paytm.moneytransfer.eas.helper.AAnYcst) obj, this.$it);
                Function1<Boolean, Unit> function1 = this.$actionAfterBalanceFetched;
                if (function1 != null) {
                    function1.invoke(Boxing.boxBoolean(true));
                }
            } catch (net.one97.paytm.moneytransfer.eas.helper.RFQ3AA8 e10) {
                Function1<Boolean, Unit> function2 = this.$actionAfterBalanceFetched;
                if (function2 != null) {
                    function2.invoke(Boxing.boxBoolean(false));
                }
                EasComposeFragment.this.mCGnzV2j(e10.getError(), this.$instrumentItem);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements androidx.lifecycle.RNKsLmd, FunctionAdapter {
        public final /* synthetic */ Function1 njNibPNp;

        public Lx1jI(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.njNibPNp = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.RNKsLmd) && (obj instanceof FunctionAdapter)) {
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

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.ui.EasComposeFragment$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion implements net.one97.paytm.moneytransfer.eas.view.fragment.MY3jR {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // net.one97.paytm.moneytransfer.eas.view.fragment.MY3jR
        /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
        public EasComposeFragment eLbhX59K(PaymentBaseClass model, net.one97.paytm.upi.transaction.common.models.GU39Hcg enterAmountFlow, boolean z10) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
            model.sVizei(enterAmountFlow);
            EasComposeFragment easComposeFragment = new EasComposeFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("is_fragment_flow", Boolean.valueOf(z10));
            bundle.putParcelable(PaymentBaseClass.class.getSimpleName(), model);
            easComposeFragment.setArguments(bundle);
            return easComposeFragment;
        }

        @Override // net.one97.paytm.moneytransfer.eas.view.fragment.MY3jR
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public EasComposeFragment zDWsfFRp(DeeplinkPaymentModel model, net.one97.paytm.upi.transaction.common.models.GU39Hcg enterAmountFlow) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
            return eLbhX59K(model, enterAmountFlow, false);
        }

        @Override // net.one97.paytm.moneytransfer.eas.view.fragment.MY3jR
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public EasComposeFragment eszJ2B0a(UpiMerchantIntentPaymentModelClass intentPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg enterAmountFlow) {
            Intrinsics.checkNotNullParameter(intentPaymentModelClass, "intentPaymentModelClass");
            Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
            return eLbhX59K(intentPaymentModelClass, enterAmountFlow, false);
        }

        @Override // net.one97.paytm.moneytransfer.eas.view.fragment.MY3jR
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public EasComposeFragment aXYSYCVY(PaymentBaseClass scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg enterAmountFlow, boolean z10) {
            Intrinsics.checkNotNullParameter(scanPaymentModelClass, "scanPaymentModelClass");
            Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
            return eLbhX59K(scanPaymentModelClass, enterAmountFlow, false);
        }

        @Override // net.one97.paytm.moneytransfer.eas.view.fragment.MY3jR
        /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
        public EasComposeFragment osx7Pl0E(CollectPaymentModelClass collectModel, net.one97.paytm.upi.transaction.common.models.GU39Hcg enterAmountFlow) {
            Intrinsics.checkNotNullParameter(collectModel, "collectModel");
            Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
            return eLbhX59K(collectModel, enterAmountFlow, false);
        }

        public final boolean uTIfLNK0(boolean z10, Boolean bool, Boolean bool2) {
            if (bool == null || bool2 == null) {
                return false;
            }
            return !z10 || bool.booleanValue() || bool2.booleanValue();
        }

        @Override // net.one97.paytm.moneytransfer.eas.view.fragment.MY3jR
        /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
        public EasComposeFragment ivfTYNl(IntentPaymentModelClass intentPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg enterAmountFlow) {
            Intrinsics.checkNotNullParameter(intentPaymentModelClass, "intentPaymentModelClass");
            Intrinsics.checkNotNullParameter(enterAmountFlow, "enterAmountFlow");
            return eLbhX59K(intentPaymentModelClass, enterAmountFlow, false);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends Lambda implements Function0 {
        final /* synthetic */ Function0 $ownerProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(Function0 function0) {
            super(0);
            this.$ownerProducer = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.VaiTyLF invoke() {
            return (androidx.lifecycle.VaiTyLF) this.$ownerProducer.invoke();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends Lambda implements Function0 {
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(Lazy lazy) {
            super(0);
            this.$owner$delegate = lazy;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.PNhZ1c invoke() {
            return androidx.fragment.app.BgOcqi.eLbhX59K(this.$owner$delegate).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EasComposeFragment.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PaymentInstrumentItem selectedSenderInstrument;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            InstrumentData instrumentData = EasComposeFragment.this.ydWkWRd().pz7TsV().getInstrumentData();
            String accRefId = (instrumentData == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument.getAccRefId();
            if (accRefId != null) {
                EasComposeFragment.this.xDJjduz(accRefId);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.PNhZ1c invoke() {
            return this.$this_activityViewModels.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(Function0 function0, Fragment fragment) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends Lambda implements Function0 {
        final /* synthetic */ Fragment $this_activityViewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(Fragment fragment) {
            super(0);
            this.$this_activityViewModels = fragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.KpPYc30.RFQ3AA8 invoke() {
            return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy implements net.one97.paytm.upi.common.util.Bv3FS.AAnYcst {
        public final /* synthetic */ PaymentInstrumentItem aXYSYCVY;

        public VVpVRy(PaymentInstrumentItem paymentInstrumentItem) {
            this.aXYSYCVY = paymentInstrumentItem;
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void aXYSYCVY() {
            String accRefId = this.aXYSYCVY.getAccRefId();
            if (accRefId != null) {
                EasComposeFragment.this.xDJjduz(accRefId);
            }
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eLbhX59K() {
            Object next;
            ComposeList composeListJAM6dcNA = ((kf.MY3jR.LNd998w) EasComposeFragment.this.ydWkWRd().mdZSo().getValue()).jAM6dcNA();
            PaymentInstrumentItem paymentInstrumentItem = this.aXYSYCVY;
            Iterator<T> it2 = composeListJAM6dcNA.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((p291jf.HicDZW) next).osx7Pl0E(), paymentInstrumentItem.getPaymentItemIdentifier()));
            p291jf.HicDZW hicDZW = (p291jf.HicDZW) next;
            if (hicDZW != null) {
                EasComposeFragment.this.ydWkWRd().cVvgdo(p291jf.VI3TfJlk.CHECK_BALANCE, hicDZW);
            }
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eszJ2B0a() {
            net.one97.paytm.upi.common.util.Bv3FS.AAnYcst.MY3jR.eszJ2B0a(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Function2 {
        public final /* synthetic */ Kuh1mAB7 vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function2 {
            public final /* synthetic */ EasComposeFragment njNibPNp;
            public final /* synthetic */ Kuh1mAB7 vo5p9AUA;

            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class AAnYcst extends FunctionReferenceImpl implements Function1 {
                public AAnYcst(Object obj) {
                    super(1, obj, EasComposeFragment.class, "handleProfileDisplayStateChanged", "handleProfileDisplayStateChanged(Lnet/one97/paytm/moneytransfer/eas_revamp/reducer/EASReducer$ProfileDisplayState;)V", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((kf.MY3jR.N1vNRFSd) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(kf.MY3jR.N1vNRFSd p10) {
                    Intrinsics.checkNotNullParameter(p10, "p0");
                    ((EasComposeFragment) this.receiver).pI1P8L2(p10);
                }
            }

            /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas_revamp.ui.EasComposeFragment$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1663MY3jR extends FunctionReferenceImpl implements Function1 {
                public C1663MY3jR(Object obj) {
                    super(1, obj, EasComposeFragment.class, "onProfileShown", "onProfileShown(Ljava/lang/String;)V", 0);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(String p10) {
                    Intrinsics.checkNotNullParameter(p10, "p0");
                    ((EasComposeFragment) this.receiver).gQPRgpV(p10);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ EasComposeFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public RFQ3AA8(EasComposeFragment easComposeFragment, Continuation<? super RFQ3AA8> continuation) {
                    super(2, continuation);
                    this.this$0 = easComposeFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new RFQ3AA8(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    try {
                        FragmentActivity activity = this.this$0.getActivity();
                        if (activity != null) {
                            activity.reportFullyDrawn();
                        }
                    } catch (Exception e10) {
                        this.this$0.yhHcx("reportFullyDrawn exception: " + e10.getMessage());
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(EasComposeFragment easComposeFragment, Kuh1mAB7 kuh1mAB7) {
                this.njNibPNp = easComposeFragment;
                this.vo5p9AUA = kuh1mAB7;
            }

            public static final Unit bsO5Vo(EasComposeFragment easComposeFragment) {
                easComposeFragment.ydWkWRd().vzUOf();
                return Unit.INSTANCE;
            }

            public static final Unit c1pvtY(EasComposeFragment easComposeFragment) {
                EasComposeVM.unpHX(easComposeFragment.ydWkWRd(), false, 1, null);
                return Unit.INSTANCE;
            }

            public static final Unit eImdmIyv(EasComposeFragment easComposeFragment, String it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                easComposeFragment.ydWkWRd().kZTVc(it2);
                return Unit.INSTANCE;
            }

            public static final Unit eTQUrp(EasComposeFragment easComposeFragment, androidx.compose.ui.text.input.CWlPQz9u it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                easComposeFragment.ydWkWRd().p6iT88D(it2);
                return Unit.INSTANCE;
            }

            public static final Unit jAM6dcNA(EasComposeFragment easComposeFragment, boolean z10) {
                easComposeFragment.ydWkWRd().nQhc4EwB(z10);
                return Unit.INSTANCE;
            }

            public static final Unit mK94T(EasComposeFragment easComposeFragment) {
                easComposeFragment.ydWkWRd().i1TWm();
                return Unit.INSTANCE;
            }

            public static final Unit mTWLV(EasComposeFragment easComposeFragment, String msg, boolean z10, boolean z11) {
                String value;
                Intrinsics.checkNotNullParameter(msg, "msg");
                p138ef.LNd998w lNd998wHmKWj3 = easComposeFragment.hmKWj3();
                if (lNd998wHmKWj3 != null) {
                    if (z11) {
                        value = p199gf.VVpVRy.AMOUNT_BASED.getValue();
                    } else if (z10) {
                        value = p199gf.VVpVRy.GENERIC.getValue();
                    } else {
                        p199gf.VVpVRy vVpVRyJAM6dcNA = easComposeFragment.ydWkWRd().adXMZ().jAM6dcNA();
                        p199gf.VVpVRy vVpVRy = p199gf.VVpVRy.PREFILLED;
                        value = vVpVRyJAM6dcNA == vVpVRy ? vVpVRy.getValue() : p199gf.VVpVRy.TYPED.getValue();
                    }
                    lNd998wHmKWj3.jdF33N(msg, value);
                }
                return Unit.INSTANCE;
            }

            public static final Unit n84TFkA9(EasComposeFragment easComposeFragment) {
                easComposeFragment.ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.HicDZW.eszJ2B0a);
                return Unit.INSTANCE;
            }

            public static final Unit oyaOvpOs(EasComposeFragment easComposeFragment) {
                easComposeFragment.vxfwH();
                return Unit.INSTANCE;
            }

            public static final Unit rJCQt16(EasComposeFragment easComposeFragment, String message, boolean z10, boolean z11) {
                Intrinsics.checkNotNullParameter(message, "message");
                easComposeFragment.ydWkWRd().qg4zObi(message, z10, z11);
                return Unit.INSTANCE;
            }

            public static final Unit rtsRj(EasComposeFragment easComposeFragment, int i10, String names) {
                Intrinsics.checkNotNullParameter(names, "names");
                easComposeFragment.ydWkWRd().sKXAQ1t(i10, names);
                return Unit.INSTANCE;
            }

            public static final Unit sMxPLer(EasComposeFragment easComposeFragment, int i10) {
                ReceiverData receiverData = easComposeFragment.ydWkWRd().pz7TsV().getReceiverData();
                if (receiverData != null) {
                    receiverData.ydGaB1bU(Integer.valueOf(i10));
                }
                return Unit.INSTANCE;
            }

            public static final Unit yxejkub(EasComposeFragment easComposeFragment) {
                easComposeFragment.ydWkWRd().ueK9oLv(p322kf.MY3jR.AbstractC1491MY3jR.N1vNRFSd.eszJ2B0a);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                uYRSwDm((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code duplicated, block: B:76:0x01fa  */
            /* JADX WARN: Code duplicated, block: B:81:0x0231  */
            /* JADX WARN: Code duplicated, block: B:86:0x0262  */
            /* JADX WARN: Code duplicated, block: B:91:0x028b  */
            /* JADX WARN: Code duplicated, block: B:96:0x02e2  */
            public final void uYRSwDm(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Function0 function0;
                boolean zANB31q;
                Object objSgXstV;
                boolean zANB31q2;
                Object objSgXstV2;
                boolean zANB31q3;
                Object objSgXstV3;
                boolean zANB31q4;
                Object objSgXstV4;
                boolean zANB31q5;
                Object objSgXstV5;
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1909835062, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.ui.EasComposeFragment.installEasComposeContent.<anonymous>.<anonymous> (EasComposeFragment.kt:458)");
                }
                if (this.njNibPNp.getContext() != null) {
                    final EasComposeFragment easComposeFragment = this.njNibPNp;
                    Kuh1mAB7 kuh1mAB7 = this.vo5p9AUA;
                    sFMiYa.rJCQt16(-783420197);
                    boolean zANB31q6 = sFMiYa.aNB31q(easComposeFragment);
                    Object objSgXstV6 = sFMiYa.sgXstV();
                    if (zANB31q6 || objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV6 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.XR9Xco
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EasComposeFragment.W7Cnq5.MY3jR.yxejkub(easComposeFragment);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV6);
                    }
                    Function0 function1 = (Function0) objSgXstV6;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-783417017);
                    boolean zANB31q7 = sFMiYa.aNB31q(easComposeFragment);
                    Object objSgXstV7 = sFMiYa.sgXstV();
                    if (zANB31q7 || objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV7 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.ItX6BnZf
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EasComposeFragment.W7Cnq5.MY3jR.c1pvtY(easComposeFragment);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV7);
                    }
                    Function0 function2 = (Function0) objSgXstV7;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-783413886);
                    boolean zANB31q8 = sFMiYa.aNB31q(easComposeFragment);
                    Object objSgXstV8 = sFMiYa.sgXstV();
                    if (zANB31q8 || objSgXstV8 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV8 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.GMtmhHQ
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EasComposeFragment.W7Cnq5.MY3jR.eImdmIyv(easComposeFragment, (String) obj);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV8);
                    }
                    Function1 function3 = (Function1) objSgXstV8;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-783411153);
                    boolean zANB31q9 = sFMiYa.aNB31q(easComposeFragment);
                    Object objSgXstV9 = sFMiYa.sgXstV();
                    if (zANB31q9 || objSgXstV9 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV9 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.ZKBAd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EasComposeFragment.W7Cnq5.MY3jR.mK94T(easComposeFragment);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV9);
                    }
                    Function0 function4 = (Function0) objSgXstV9;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-783407581);
                    boolean zANB31q10 = sFMiYa.aNB31q(easComposeFragment);
                    Object objSgXstV10 = sFMiYa.sgXstV();
                    if (zANB31q10 || objSgXstV10 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV10 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.EY5bX
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EasComposeFragment.W7Cnq5.MY3jR.eTQUrp(easComposeFragment, (androidx.compose.ui.text.input.CWlPQz9u) obj);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV10);
                    }
                    Function1 function5 = (Function1) objSgXstV10;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-783403364);
                    boolean zANB31q11 = sFMiYa.aNB31q(easComposeFragment);
                    Object objSgXstV11 = sFMiYa.sgXstV();
                    if (zANB31q11 || objSgXstV11 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV11 = new Function3() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Qq2TyU2J
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return EasComposeFragment.W7Cnq5.MY3jR.mTWLV(easComposeFragment, (String) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV11);
                    }
                    Function3 function6 = (Function3) objSgXstV11;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-783382280);
                    boolean zANB31q12 = sFMiYa.aNB31q(easComposeFragment);
                    Object objSgXstV12 = sFMiYa.sgXstV();
                    if (zANB31q12 || objSgXstV12 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV12 = new Function3() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.AfGFIA
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return EasComposeFragment.W7Cnq5.MY3jR.rJCQt16(easComposeFragment, (String) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV12);
                    }
                    Function3 function7 = (Function3) objSgXstV12;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-783376370);
                    boolean zANB31q13 = sFMiYa.aNB31q(easComposeFragment);
                    Object objSgXstV13 = sFMiYa.sgXstV();
                    if (zANB31q13 || objSgXstV13 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV13 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.H8UuVVi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EasComposeFragment.W7Cnq5.MY3jR.jAM6dcNA(easComposeFragment, ((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV13);
                    }
                    Function1 function8 = (Function1) objSgXstV13;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-783370673);
                    boolean zANB31q14 = sFMiYa.aNB31q(easComposeFragment);
                    Object objSgXstV14 = sFMiYa.sgXstV();
                    if (zANB31q14 || objSgXstV14 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV14 = new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.LksRT6
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return EasComposeFragment.W7Cnq5.MY3jR.rtsRj(easComposeFragment, ((Integer) obj).intValue(), (String) obj2);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV14);
                    }
                    Function2 function9 = (Function2) objSgXstV14;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-783365733);
                    boolean zANB31q15 = sFMiYa.aNB31q(easComposeFragment);
                    Object objSgXstV15 = sFMiYa.sgXstV();
                    if (zANB31q15 || objSgXstV15 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV15 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.RkdvoZ
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EasComposeFragment.W7Cnq5.MY3jR.oyaOvpOs(easComposeFragment);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV15);
                    }
                    Function0 function10 = (Function0) objSgXstV15;
                    sFMiYa.uYRSwDm();
                    boolean zZDWsfFRp = kuh1mAB7.zDWsfFRp();
                    boolean zOsx7Pl0E = kuh1mAB7.osx7Pl0E();
                    sFMiYa.rJCQt16(-783357718);
                    boolean zANB31q16 = sFMiYa.aNB31q(easComposeFragment);
                    Object objSgXstV16 = sFMiYa.sgXstV();
                    if (zANB31q16) {
                        function0 = function2;
                    } else {
                        function0 = function2;
                        if (objSgXstV16 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        }
                        Function0 function11 = (Function0) objSgXstV16;
                        sFMiYa.uYRSwDm();
                        sFMiYa.rJCQt16(-783353843);
                        zANB31q = sFMiYa.aNB31q(easComposeFragment);
                        objSgXstV = sFMiYa.sgXstV();
                        if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.PGzD6265
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return EasComposeFragment.W7Cnq5.MY3jR.bsO5Vo(easComposeFragment);
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV);
                        }
                        Function0 function12 = (Function0) objSgXstV;
                        sFMiYa.uYRSwDm();
                        boolean zELbhX59K = kuh1mAB7.eLbhX59K();
                        Pair pairEszJ2B0a = kuh1mAB7.eszJ2B0a();
                        boolean zIvfTYNl = kuh1mAB7.ivfTYNl();
                        boolean zDUI84 = kuh1mAB7.dUI84();
                        sFMiYa.rJCQt16(-783341366);
                        zANB31q2 = sFMiYa.aNB31q(easComposeFragment);
                        objSgXstV2 = sFMiYa.sgXstV();
                        if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.AliKj1I
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return EasComposeFragment.W7Cnq5.MY3jR.sMxPLer(easComposeFragment, ((Integer) obj).intValue());
                                }
                            };
                            sFMiYa.z3luKc(objSgXstV2);
                        }
                        Function1 function13 = (Function1) objSgXstV2;
                        sFMiYa.uYRSwDm();
                        kotlinx.coroutines.flow.CWlPQz9u cWlPQz9uMdZSo = easComposeFragment.ydWkWRd().mdZSo();
                        sFMiYa.rJCQt16(-783304173);
                        zANB31q3 = sFMiYa.aNB31q(easComposeFragment);
                        objSgXstV3 = sFMiYa.sgXstV();
                        if (zANB31q3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new C1663MY3jR(easComposeFragment);
                            sFMiYa.z3luKc(objSgXstV3);
                        }
                        sFMiYa.uYRSwDm();
                        Function1 function14 = (Function1) ((KFunction) objSgXstV3);
                        sFMiYa.rJCQt16(-783301819);
                        zANB31q4 = sFMiYa.aNB31q(easComposeFragment);
                        objSgXstV4 = sFMiYa.sgXstV();
                        if (zANB31q4 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV4 = new AAnYcst(easComposeFragment);
                            sFMiYa.z3luKc(objSgXstV4);
                        }
                        sFMiYa.uYRSwDm();
                        boolean zM4NIP = easComposeFragment.m4NIP();
                        boolean zAXYSYCVY = kuh1mAB7.aXYSYCVY();
                        boolean zOZ7qYn = kuh1mAB7.oZ7qYn();
                        GAJbYy.q1ORKN(cWlPQz9uMdZSo, function1, function0, function3, function4, function5, function6, function7, function8, function9, function10, zOsx7Pl0E, zZDWsfFRp, function12, function11, function14, (Function1) ((KFunction) objSgXstV4), pairEszJ2B0a, zM4NIP, zAXYSYCVY, zIvfTYNl, zDUI84, zELbhX59K, zOZ7qYn, function13, sFMiYa, 0, 0, 0, 0);
                        Unit unit = Unit.INSTANCE;
                        sFMiYa.rJCQt16(-783280216);
                        zANB31q5 = sFMiYa.aNB31q(easComposeFragment);
                        objSgXstV5 = sFMiYa.sgXstV();
                        if (zANB31q5 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV5 = new RFQ3AA8(easComposeFragment, null);
                            sFMiYa.z3luKc(objSgXstV5);
                        }
                        sFMiYa.uYRSwDm();
                        androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV5, sFMiYa, 6);
                    }
                    objSgXstV16 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.IMpOqqn
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return EasComposeFragment.W7Cnq5.MY3jR.n84TFkA9(easComposeFragment);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV16);
                    Function0 function15 = (Function0) objSgXstV16;
                    sFMiYa.uYRSwDm();
                    sFMiYa.rJCQt16(-783353843);
                    zANB31q = sFMiYa.aNB31q(easComposeFragment);
                    objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.PGzD6265
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EasComposeFragment.W7Cnq5.MY3jR.bsO5Vo(easComposeFragment);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.PGzD6265
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return EasComposeFragment.W7Cnq5.MY3jR.bsO5Vo(easComposeFragment);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    Function0 function16 = (Function0) objSgXstV;
                    sFMiYa.uYRSwDm();
                    boolean zELbhX59K2 = kuh1mAB7.eLbhX59K();
                    Pair pairEszJ2B0a2 = kuh1mAB7.eszJ2B0a();
                    boolean zIvfTYNl2 = kuh1mAB7.ivfTYNl();
                    boolean zDUI85 = kuh1mAB7.dUI84();
                    sFMiYa.rJCQt16(-783341366);
                    zANB31q2 = sFMiYa.aNB31q(easComposeFragment);
                    objSgXstV2 = sFMiYa.sgXstV();
                    if (zANB31q2) {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.AliKj1I
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EasComposeFragment.W7Cnq5.MY3jR.sMxPLer(easComposeFragment, ((Integer) obj).intValue());
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.AliKj1I
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return EasComposeFragment.W7Cnq5.MY3jR.sMxPLer(easComposeFragment, ((Integer) obj).intValue());
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV2);
                    }
                    Function1 function17 = (Function1) objSgXstV2;
                    sFMiYa.uYRSwDm();
                    kotlinx.coroutines.flow.CWlPQz9u cWlPQz9uMdZSo2 = easComposeFragment.ydWkWRd().mdZSo();
                    sFMiYa.rJCQt16(-783304173);
                    zANB31q3 = sFMiYa.aNB31q(easComposeFragment);
                    objSgXstV3 = sFMiYa.sgXstV();
                    if (zANB31q3) {
                        objSgXstV3 = new C1663MY3jR(easComposeFragment);
                        sFMiYa.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new C1663MY3jR(easComposeFragment);
                        sFMiYa.z3luKc(objSgXstV3);
                    }
                    sFMiYa.uYRSwDm();
                    Function1 function18 = (Function1) ((KFunction) objSgXstV3);
                    sFMiYa.rJCQt16(-783301819);
                    zANB31q4 = sFMiYa.aNB31q(easComposeFragment);
                    objSgXstV4 = sFMiYa.sgXstV();
                    if (zANB31q4) {
                        objSgXstV4 = new AAnYcst(easComposeFragment);
                        sFMiYa.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new AAnYcst(easComposeFragment);
                        sFMiYa.z3luKc(objSgXstV4);
                    }
                    sFMiYa.uYRSwDm();
                    boolean zM4NIP2 = easComposeFragment.m4NIP();
                    boolean zAXYSYCVY2 = kuh1mAB7.aXYSYCVY();
                    boolean zOZ7qYn2 = kuh1mAB7.oZ7qYn();
                    GAJbYy.q1ORKN(cWlPQz9uMdZSo2, function1, function0, function3, function4, function5, function6, function7, function8, function9, function10, zOsx7Pl0E, zZDWsfFRp, function16, function15, function18, (Function1) ((KFunction) objSgXstV4), pairEszJ2B0a2, zM4NIP2, zAXYSYCVY2, zIvfTYNl2, zDUI85, zELbhX59K2, zOZ7qYn2, function17, sFMiYa, 0, 0, 0, 0);
                    Unit unit2 = Unit.INSTANCE;
                    sFMiYa.rJCQt16(-783280216);
                    zANB31q5 = sFMiYa.aNB31q(easComposeFragment);
                    objSgXstV5 = sFMiYa.sgXstV();
                    if (zANB31q5) {
                        objSgXstV5 = new RFQ3AA8(easComposeFragment, null);
                        sFMiYa.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new RFQ3AA8(easComposeFragment, null);
                        sFMiYa.z3luKc(objSgXstV5);
                    }
                    sFMiYa.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(unit2, (Function2) objSgXstV5, sFMiYa, 6);
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public W7Cnq5(Kuh1mAB7 kuh1mAB7) {
            this.vo5p9AUA = kuh1mAB7;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1317253111, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.ui.EasComposeFragment.installEasComposeContent.<anonymous> (EasComposeFragment.kt:457)");
            }
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            HUx1xD.aXYSYCVY(boolAkPTh9t.booleanValue(), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1909835062, true, new MY3jR(EasComposeFragment.this, this.vo5p9AUA), sFMiYa, 54), sFMiYa, 48, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public EasComposeFragment() {
        Function0 function0 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EasComposeFragment.mfomz4e(this.njNibPNp);
            }
        };
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new NUIvmoc(new Gyx10a(this)));
        this.viewModel = androidx.fragment.app.BgOcqi.aXYSYCVY(this, Reflection.getOrCreateKotlinClass(EasComposeVM.class), new O5Z56VT6(lazy), new AXWzg4r(null, lazy), function0);
        this.legacyConsentCBLiveData = new androidx.lifecycle.AfGFIA();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit aDOYv(EasComposeFragment easComposeFragment, String str, Ref.ObjectRef objectRef, C6.AAnYcst aAnYcst, Gson gson, net.one97.paytm.pluginupi.common.utils.GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) {
            easComposeFragment.yhHcx("FAILED TO GET BANK DATA - UpiPluginSdkInteractor.getInstrumentForAccRefId - isFailure - accRefId : " + str + " | error message " + ((net.one97.paytm.pluginupi.common.network.N1vNRFSd) ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.MY3jR) it2).eLbhX59K()).getAlertMessage());
            EasComposeVM.csdTuPIG(easComposeFragment.ydWkWRd(), true, false, 2, null);
            return Unit.INSTANCE;
        }
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst aAnYcst2 = (net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) it2;
            easComposeFragment.yhHcx("SUCCESS TO GET BANK DATA - UpiPluginSdkInteractor.getInstrumentForAccRefId - isSuccess - accRefId : " + str + " | bankAccount : " + aAnYcst2.eLbhX59K());
            UpiSinglePspBankAccount upiSinglePspBankAccount = (UpiSinglePspBankAccount) aAnYcst2.eLbhX59K();
            String maskedAccountNumber = upiSinglePspBankAccount.getMaskedAccountNumber();
            String accountType = upiSinglePspBankAccount.getAccountType();
            String ifsc = upiSinglePspBankAccount.getIfsc();
            if (maskedAccountNumber == null || maskedAccountNumber.length() == 0 || maskedAccountNumber.length() < 4 || accountType == null || accountType.length() == 0 || ifsc == null || ifsc.length() == 0) {
                easComposeFragment.yhHcx("Validation failed - accRefId : " + str + " | maskedAccountNumber : " + maskedAccountNumber + " | accountType : " + accountType + " | ifsc : " + ifsc);
                return Unit.INSTANCE;
            }
            if (!Intrinsics.areEqual(accountType, "CREDIT")) {
                String strTakeLast = StringsKt.takeLast(maskedAccountNumber, 4);
                Locale locale = Locale.ROOT;
                String upperCase = ifsc.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                String lowerCase = accountType.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                maskedAccountNumber = strTakeLast + "_" + upperCase + "_" + lowerCase;
            }
            ((Map) objectRef.element).put(maskedAccountNumber, Long.valueOf(System.currentTimeMillis()));
            aAnYcst.wtGiK9b("reset_mpin_timestamp_map", gson.toJson(objectRef.element), false);
            easComposeFragment.yhHcx("Pref is updated with key " + maskedAccountNumber + " and value " + ((HashMap) objectRef.element).get(maskedAccountNumber));
            Object obj = objectRef.element;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Pref is updated with map ");
            sb2.append(obj);
            easComposeFragment.yhHcx(sb2.toString());
            EasComposeVM.csdTuPIG(easComposeFragment.ydWkWRd(), true, false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit aIDER(UpiPluginServiceActionResponse upiPluginServiceActionResponse, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        Objects.toString(upiPluginServiceActionResponse);
        Objects.toString(n1vNRFSd);
        return Unit.INSTANCE;
    }

    public static final void dmQvF(EasComposeFragment easComposeFragment, final String str, final FragmentActivity fragmentActivity) {
        PaymentInstrumentItem selectedReceiverInstrument;
        String accRefId;
        PaymentInstrumentItem selectedSenderInstrument;
        String pspName;
        InstrumentData instrumentData = easComposeFragment.ydWkWRd().pz7TsV().getInstrumentData();
        if (instrumentData != null && (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) != null && (pspName = selectedSenderInstrument.getPspName()) != null) {
            zDOLcbc(fragmentActivity, str + "&psp=" + pspName);
            return;
        }
        InstrumentData instrumentData2 = easComposeFragment.ydWkWRd().pz7TsV().getInstrumentData();
        if (instrumentData2 == null || (selectedReceiverInstrument = instrumentData2.getSelectedReceiverInstrument()) == null || (accRefId = selectedReceiverInstrument.getAccRefId()) == null) {
            zDOLcbc(fragmentActivity, str);
        } else {
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.aXYSYCVY(accRefId, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EasComposeFragment.zYSqZs0r(str, fragmentActivity, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
                }
            });
        }
    }

    public static /* synthetic */ void eQ6LSz5a(EasComposeFragment easComposeFragment, Bf.N1vNRFSd n1vNRFSd, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        easComposeFragment.xpah1X(n1vNRFSd, str);
    }

    public static final void fHcjTPEy(EasComposeFragment easComposeFragment, ActivityResult it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2.getNet.one97.paytm.nativesdk.Constants.SDKConstants.GA_KEY_RESULT_CODE java.lang.String() != -1) {
            easComposeFragment.ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
            p138ef.LNd998w lNd998wHmKWj3 = easComposeFragment.hmKWj3();
            if (lNd998wHmKWj3 != null) {
                InstrumentData instrumentData = easComposeFragment.ydWkWRd().pz7TsV().getInstrumentData();
                lNd998wHmKWj3.nyeBEo(instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null, PYiNAdIe.eszJ2B0a.vf9EUwQM());
                return;
            }
            return;
        }
        easComposeFragment.ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
        easComposeFragment.ydWkWRd().iAHTCl(true, true);
        p138ef.LNd998w lNd998wHmKWj4 = easComposeFragment.hmKWj3();
        if (lNd998wHmKWj4 != null) {
            InstrumentData instrumentData2 = easComposeFragment.ydWkWRd().pz7TsV().getInstrumentData();
            lNd998wHmKWj4.nyeBEo(instrumentData2 != null ? instrumentData2.getSelectedSenderInstrument() : null, PYiNAdIe.eszJ2B0a.tgls5xml());
        }
    }

    private final boolean fXhhr6w() {
        FragmentActivity fragmentActivityNXpFZpm;
        return nXpFZpm() != null && (fragmentActivityNXpFZpm = nXpFZpm()) != null && (fragmentActivityNXpFZpm.isFinishing() ^ true) && isResumed();
    }

    public static final Unit gPR8wSDL(UpiPluginServiceActionResponse upiPluginServiceActionResponse, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        Objects.toString(upiPluginServiceActionResponse);
        Objects.toString(n1vNRFSd);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void hKDYFgjB(EasComposeFragment easComposeFragment, String str, Bundle bundle) {
        PaymentInstrumentItem selectedSenderInstrument;
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("clickedOn");
        String string2 = bundle.getString("ctaLabel");
        PaymentBaseClass paymentBaseClassPz7TsV = easComposeFragment.ydWkWRd().pz7TsV();
        String accRefId = null;
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModel = paymentBaseClassPz7TsV instanceof BeneficiaryContactPaymentModel ? (BeneficiaryContactPaymentModel) paymentBaseClassPz7TsV : null;
        String txnErrorCode = beneficiaryContactPaymentModel != null ? beneficiaryContactPaymentModel.getTxnErrorCode() : null;
        if (string == null || string.length() == 0) {
            return;
        }
        p138ef.LNd998w lNd998wHmKWj3 = easComposeFragment.hmKWj3();
        if (lNd998wHmKWj3 != null) {
            lNd998wHmKWj3.ajI4U(string2);
        }
        if (string != null) {
            switch (string.hashCode()) {
                case -1156331923:
                    if (string.equals("try_another_account")) {
                        p138ef.LNd998w lNd998wHmKWj4 = easComposeFragment.hmKWj3();
                        if (lNd998wHmKWj4 != null) {
                            lNd998wHmKWj4.f4bPf(txnErrorCode, PYiNAdIe.eszJ2B0a.cj8yzs5());
                            return;
                        }
                        return;
                    }
                    break;
                case 108405416:
                    if (string.equals("retry")) {
                        p138ef.LNd998w lNd998wHmKWj5 = easComposeFragment.hmKWj3();
                        if (lNd998wHmKWj5 != null) {
                            lNd998wHmKWj5.f4bPf(txnErrorCode, PYiNAdIe.eszJ2B0a.jo1gJ());
                            return;
                        }
                        return;
                    }
                    break;
                case 1051152332:
                    if (string.equals("failure_eas_dismissed")) {
                        p138ef.LNd998w lNd998wHmKWj6 = easComposeFragment.hmKWj3();
                        if (lNd998wHmKWj6 != null) {
                            lNd998wHmKWj6.f4bPf(txnErrorCode, PYiNAdIe.eszJ2B0a.nsR8Hga3());
                            return;
                        }
                        return;
                    }
                    break;
                case 2024128165:
                    if (string.equals("reset_pin")) {
                        p138ef.LNd998w lNd998wHmKWj7 = easComposeFragment.hmKWj3();
                        if (lNd998wHmKWj7 != null) {
                            lNd998wHmKWj7.f4bPf(txnErrorCode, PYiNAdIe.eszJ2B0a.slDsOX());
                        }
                        InstrumentData instrumentData = easComposeFragment.ydWkWRd().pz7TsV().getInstrumentData();
                        if (instrumentData != null && (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) != null) {
                            accRefId = selectedSenderInstrument.getAccRefId();
                        }
                        if (accRefId != null) {
                            easComposeFragment.xDJjduz(accRefId);
                            return;
                        }
                        return;
                    }
                    break;
            }
        }
        easComposeFragment.yhHcx("invalid KEY_FAILURE_EAS_BOTTOMSHEET_RESULT_API type -> " + string);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0019  */
    /* JADX WARN: Code duplicated, block: B:22:0x0031  */
    /* JADX WARN: Code duplicated, block: B:30:0x0048  */
    private final void hb3ZhO(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        String strOoeq5BJc;
        String strOoeq5BJc2;
        String strOoeq5BJc3;
        String value;
        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
        if (lNd998wHmKWj3 != null) {
            if (error == null || (strOoeq5BJc = error.getAlertMessage()) == null) {
                strOoeq5BJc = PYiNAdIe.eszJ2B0a.ooeq5BJc();
            } else {
                if (StringsKt.isBlank(strOoeq5BJc)) {
                    strOoeq5BJc = null;
                }
                if (strOoeq5BJc == null) {
                    strOoeq5BJc = PYiNAdIe.eszJ2B0a.ooeq5BJc();
                }
            }
            if (error == null || (strOoeq5BJc2 = error.getmErrorCode()) == null) {
                strOoeq5BJc2 = PYiNAdIe.eszJ2B0a.ooeq5BJc();
            } else {
                if (StringsKt.isBlank(strOoeq5BJc2)) {
                    strOoeq5BJc2 = null;
                }
                if (strOoeq5BJc2 == null) {
                    strOoeq5BJc2 = PYiNAdIe.eszJ2B0a.ooeq5BJc();
                }
            }
            if (error == null || (value = error.getValue()) == null) {
                strOoeq5BJc3 = PYiNAdIe.eszJ2B0a.ooeq5BJc();
            } else {
                strOoeq5BJc3 = StringsKt.isBlank(value) ? null : value;
                if (strOoeq5BJc3 == null) {
                    strOoeq5BJc3 = PYiNAdIe.eszJ2B0a.ooeq5BJc();
                }
            }
            lNd998wHmKWj3.dUI84(strOoeq5BJc, strOoeq5BJc2, strOoeq5BJc3);
        }
    }

    public static final Unit jMuFaJ(EasComposeFragment easComposeFragment, PaymentInstrumentItem paymentInstrumentItem, p291jf.HicDZW hicDZW, String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        easComposeFragment.ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
        if (str != null && str.length() != 0) {
            easComposeFragment.ydWkWRd().vdTItb1(new net.one97.paytm.moneytransfer.eas.helper.AAnYcst(null, str, SDKConstants.SAVINGS, paymentInstrumentItem.getPaymentItemIdentifier()), paymentInstrumentItem);
            if ((str != null ? StringsKt.toDoubleOrNull(str) : null) == null || Double.parseDouble(str) < easComposeFragment.ydWkWRd().puVo4fuE()) {
                easComposeFragment.ydWkWRd().wPmIc(str);
            } else {
                easComposeFragment.ilErYR();
            }
        } else if (hicDZW != null) {
            easComposeFragment.ydWkWRd().d2pAT(p291jf.VI3TfJlk.CHECK_BALANCE, hicDZW, false);
        }
        return Unit.INSTANCE;
    }

    public static final Unit kNsovV(EasComposeFragment easComposeFragment, boolean z10) {
        if (z10) {
            easComposeFragment.ydWkWRd().c7YX1WU9(true);
        }
        return Unit.INSTANCE;
    }

    public static final void lgDOB(EasComposeFragment easComposeFragment, String str, Bf.N1vNRFSd n1vNRFSd, String str2, String str3, Bundle bundle) {
        Context context;
        Context applicationContext;
        Intrinsics.checkNotNullParameter(str3, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        easComposeFragment.getChildFragmentManager().mK94T("paytm_protect_result");
        String string = bundle.getString("paytm_protect_button_action");
        String string2 = bundle.getString("paytm_protect_button_deeplink");
        if (bundle.getBoolean("paytm_protect_checkbox_checked", false) && (context = easComposeFragment.getContext()) != null && (applicationContext = context.getApplicationContext()) != null) {
            net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a.aXYSYCVY(applicationContext).eImdmIyv(str2, false, false);
        }
        if (Intrinsics.areEqual(string, "DISMISS") || Intrinsics.areEqual(string, "PROCEED") || Intrinsics.areEqual(string, "deeplink")) {
            p138ef.LNd998w lNd998wHmKWj3 = easComposeFragment.hmKWj3();
            if (lNd998wHmKWj3 != null) {
                lNd998wHmKWj3.asrpyB(str, string, easComposeFragment.getString(net.one97.paytm.moneytransfer.XR9Xco.f3944ok));
            }
            if (n1vNRFSd == Bf.N1vNRFSd.UNVERIFIED_MERCHANT) {
                easComposeFragment.mJ8rD82V();
            }
        }
        if (!Intrinsics.areEqual(string, "deeplink") || string2 == null || string2.length() == 0) {
            return;
        }
        net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().egsKh(easComposeFragment.requireActivity(), string2);
    }

    public static final androidx.lifecycle.KpPYc30.RFQ3AA8 mfomz4e(EasComposeFragment easComposeFragment) {
        EasComposeFragment easComposeFragment2;
        Bundle arguments;
        Ue.AAnYcst aAnYcstQi41xwp = easComposeFragment.qi41xwp();
        if (easComposeFragment.getContext() == null || (arguments = easComposeFragment.getArguments()) == null || !arguments.getBoolean("is_fragment_flow")) {
            FragmentActivity fragmentActivityRequireActivity = easComposeFragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            easComposeFragment2 = fragmentActivityRequireActivity;
        } else {
            easComposeFragment2 = easComposeFragment;
        }
        Application application = easComposeFragment.requireActivity().getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        return new Ue.RFQ3AA8(aAnYcstQi41xwp, easComposeFragment2, application, null, 8, null);
    }

    public static final Unit mr1fTNK(EasComposeFragment easComposeFragment, Ge.MY3jR mY3jR) {
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        String strQ9lhf = pYiNAdIe.q9lhf();
        String string = easComposeFragment.getString(net.one97.paytm.moneytransfer.XR9Xco.error);
        int i10 = net.one97.paytm.moneytransfer.XR9Xco.something_went_wrong_cl_lib;
        qYChtxHu(easComposeFragment, strQ9lhf, string, easComposeFragment.getString(i10), true, easComposeFragment.getString(net.one97.paytm.moneytransfer.XR9Xco.f3944ok), null, "dismiss", null, "dismiss", Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, null);
        p138ef.LNd998w lNd998wHmKWj3 = easComposeFragment.hmKWj3();
        if (lNd998wHmKWj3 != null) {
            String strQ9lhf2 = pYiNAdIe.q9lhf();
            String strYO9p7V = pYiNAdIe.yO9p7V();
            String strVtyN1 = pYiNAdIe.vtyN1();
            String string2 = easComposeFragment.getString(i10);
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY = mY3jR.aXYSYCVY();
            lNd998wHmKWj3.q1ORKN(strQ9lhf2, strYO9p7V, strVtyN1, string2, n1vNRFSdAXYSYCVY != null ? n1vNRFSdAXYSYCVY.getAlertMessage() : null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit odQfI1(EasComposeFragment easComposeFragment, PreSelectionAlertUiModel it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (easComposeFragment.nXpFZpm() != null) {
            easComposeFragment.dNJwzjp3(it2);
        }
        return Unit.INSTANCE;
    }

    public static final void pjQhqb(EasComposeFragment easComposeFragment, Function1 function1) {
        FragmentActivity fragmentActivityNXpFZpm;
        net.one97.paytm.moneytransfer.eas.view.fragment.O5Z56VT6 o5z56vt6;
        net.one97.paytm.moneytransfer.eas.view.fragment.O5Z56VT6 o5z56vt7;
        net.one97.paytm.moneytransfer.eas.view.fragment.O5Z56VT6 o5z56vt8;
        if (easComposeFragment.easAlertBottomSheet == null || easComposeFragment.nXpFZpm() == null || (fragmentActivityNXpFZpm = easComposeFragment.nXpFZpm()) == null || fragmentActivityNXpFZpm.isFinishing() || !easComposeFragment.isAdded() || easComposeFragment.getChildFragmentManager().tV9jQB5() || easComposeFragment.getChildFragmentManager().ixFdeR() || (o5z56vt6 = easComposeFragment.easAlertBottomSheet) == null || o5z56vt6.isAdded() || (o5z56vt7 = easComposeFragment.easAlertBottomSheet) == null || o5z56vt7.isVisible() || (o5z56vt8 = easComposeFragment.easAlertBottomSheet) == null || o5z56vt8.isResumed()) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        easComposeFragment.yhHcx("show alert bottom sheet");
        function1.invoke(Boolean.TRUE);
        net.one97.paytm.moneytransfer.eas.view.fragment.O5Z56VT6 o5z56vt9 = easComposeFragment.easAlertBottomSheet;
        if (o5z56vt9 != null) {
            o5z56vt9.showNow(easComposeFragment.getChildFragmentManager(), net.one97.paytm.moneytransfer.eas.view.fragment.O5Z56VT6.class.getName());
        }
    }

    public static final Unit pkC1aPfm(EasComposeFragment easComposeFragment, Pair it2) {
        p138ef.LNd998w lNd998wHmKWj3;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (((Boolean) it2.getFirst()).booleanValue() && it2.getSecond() == CJRCommonNetworkCall.VerticalId.SCAN_AND_PAY && (lNd998wHmKWj3 = easComposeFragment.hmKWj3()) != null) {
            PaymentBaseClass paymentBaseClassPz7TsV = easComposeFragment.ydWkWRd().pz7TsV();
            boolean zUYRSwDm = easComposeFragment.ydWkWRd().adXMZ().uYRSwDm();
            boolean zYxejkub = easComposeFragment.ydWkWRd().adXMZ().yxejkub();
            String strGWHlGdCk = easComposeFragment.ydWkWRd().gWHlGdCk();
            p138ef.LNd998w lNd998wHmKWj4 = easComposeFragment.hmKWj3();
            lNd998wHmKWj3.k1RnCK1W(paymentBaseClassPz7TsV, zUYRSwDm, zYxejkub, strGWHlGdCk, lNd998wHmKWj4 != null ? lNd998wHmKWj4.rJCQt16(easComposeFragment.ydWkWRd().adXMZ()) : null, ((kf.MY3jR.LNd998w) easComposeFragment.ydWkWRd().mdZSo().getValue()).sgXstV());
        }
        return Unit.INSTANCE;
    }

    public static final Unit qCGxj(final EasComposeFragment easComposeFragment, final PaymentInstrumentItem paymentInstrumentItem, List list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<destruct>");
        Object obj = list.get(0);
        Object obj2 = list.get(1);
        Iterator<T> it2 = ((kf.MY3jR.LNd998w) easComposeFragment.ydWkWRd().mdZSo().getValue()).jAM6dcNA().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((p291jf.HicDZW) next).qLLw0g(), "UPI_LITE"));
        final p291jf.HicDZW hicDZW = (p291jf.HicDZW) next;
        if (hicDZW != null) {
            easComposeFragment.ydWkWRd().d2pAT(p291jf.VI3TfJlk.LOADING, hicDZW, false);
        }
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
        FragmentActivity activity = easComposeFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        upiPluginUPILiteInteractor.elpzZmY((PaytmActivity) activity, (String) obj, (String) obj2, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, "LiteBalanceEAS", easComposeFragment.ydWkWRd().d1Kf5(), androidx.lifecycle.CuakH3s9.eszJ2B0a(easComposeFragment.ydWkWRd()), new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Bv3FS
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj3, Object obj4) {
                return EasComposeFragment.jMuFaJ(this.njNibPNp, paymentInstrumentItem, hicDZW, (String) obj3, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj4);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void qYChtxHu(EasComposeFragment easComposeFragment, String str, String str2, String str3, boolean z10, String str4, String str5, String str6, String str7, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            str5 = null;
        }
        if ((i10 & 64) != 0) {
            str6 = null;
        }
        if ((i10 & 128) != 0) {
            str7 = null;
        }
        if ((i10 & 256) != 0) {
            str8 = null;
        }
        easComposeFragment.aNX6Tlo(str, str2, str3, z10, str4, str5, str6, str7, str8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rTaR0() throws Throwable {
        if (!p497q7.LNd998w.dhljW(getActivity())) {
            ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
            try {
                FragmentActivity fragmentActivityNXpFZpm = nXpFZpm();
                if (fragmentActivityNXpFZpm != null) {
                    if (!fragmentActivityNXpFZpm.isFinishing()) {
                        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
                        String strB7yPF = pYiNAdIe.b7yPF();
                        String string = getString(net.one97.paytm.moneytransfer.XR9Xco.mt_no_network_title);
                        int i10 = net.one97.paytm.moneytransfer.XR9Xco.mt_no_network_desc;
                        qYChtxHu(this, strB7yPF, string, getString(i10), true, getString(net.one97.paytm.moneytransfer.XR9Xco.f3944ok), null, "dismiss", null, "dismiss", Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, null);
                        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
                        if (lNd998wHmKWj3 != null) {
                            lNd998wHmKWj3.q1ORKN(pYiNAdIe.pRKddu2(), pYiNAdIe.yO9p7V(), pYiNAdIe.vtyN1(), getString(i10), pYiNAdIe.b7yPF());
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                return;
            } catch (Exception e10) {
                net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
                Unit unit2 = Unit.INSTANCE;
                return;
            }
        }
        p199gf.U080F u080fEszJ2B0a = ydWkWRd().mmRtg().eszJ2B0a(ydWkWRd().pz7TsV());
        if (u080fEszJ2B0a instanceof gf.U080F.GU39Hcg) {
            loOdI();
            return;
        }
        if (!(u080fEszJ2B0a instanceof gf.U080F.AAnYcst)) {
            if (u080fEszJ2B0a instanceof gf.U080F.N1vNRFSd) {
                ilErYR();
                return;
            }
            if (u080fEszJ2B0a instanceof gf.U080F.LNd998w) {
                bnJzqfq(((gf.U080F.LNd998w) u080fEszJ2B0a).eszJ2B0a());
                return;
            }
            if (u080fEszJ2B0a instanceof gf.U080F.W7Cnq5) {
                bJbjytx9();
                return;
            }
            if (u080fEszJ2B0a instanceof gf.U080F.XbU7b) {
                xDJjduz(((gf.U080F.XbU7b) u080fEszJ2B0a).eszJ2B0a());
                return;
            } else if (u080fEszJ2B0a instanceof gf.U080F.MY3jR) {
                eHSR2Y6h();
                return;
            } else {
                if (!(u080fEszJ2B0a instanceof gf.U080F.RFQ3AA8)) {
                    throw new NoWhenBranchMatchedException();
                }
                rqdlQdup(((gf.U080F.RFQ3AA8) u080fEszJ2B0a).eszJ2B0a());
                return;
            }
        }
        HashMap hawkeyeMap = ydWkWRd().getHawkeyeMap();
        String strP7HVIC = ydWkWRd().p7HVIC();
        String strI2VlO = ydWkWRd().i2VlO();
        String strIoVdxLDA = ydWkWRd().ioVdxLDA();
        PaymentData paymentData = ydWkWRd().pz7TsV().getPaymentData();
        String txnId = paymentData != null ? paymentData.getTxnId() : null;
        net.one97.paytm.pluginupi.common.utils.ZnYtB8l znYtB8l = net.one97.paytm.pluginupi.common.utils.ZnYtB8l.eszJ2B0a;
        hawkeyeMap.put("eMpinSuccess", "Entered_Amount : " + strP7HVIC + " , Bundle_Amount : " + strI2VlO + " , Converted_Amount : " + strIoVdxLDA + " , TxnId : " + txnId + " method gv , DebDatToLog : " + znYtB8l.eLbhX59K() + ", DebCheckbox : " + znYtB8l.eLbhX59K());
        waq9tYt(null, null, null, true, null);
    }

    public static final void uQYm2Wum(final EasComposeFragment easComposeFragment, View view, final Ge.MY3jR it2) throws Throwable {
        String strEszJ2B0a;
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2.eLbhX59K() == Ge.AAnYcst.SUCCESS) {
            net.one97.paytm.moneytransfer.eas.helper.HicDZW hicDZW = net.one97.paytm.moneytransfer.eas.helper.HicDZW.eszJ2B0a;
            if (hicDZW.ivfTYNl() > 0 && hicDZW.oZ7qYn() == 0) {
                hicDZW.eTQUrp(System.currentTimeMillis());
                hicDZW.q1ORKN("T2_MPIN_CALLBACK", "MPIN callback received. mpinCallbackTimestamp=" + hicDZW.oZ7qYn());
            }
        }
        if (it2.eLbhX59K() != Ge.AAnYcst.LOADING) {
            net.one97.paytm.moneytransfer.eas.helper.HicDZW.eszJ2B0a.c1pvtY(null);
            if (UhFXwfhx.pOWyalWZ.q1ORKN().aYNvW()) {
                easComposeFragment.ydWkWRd().hbAvDA5();
            }
        }
        int i10 = AAnYcst.eszJ2B0a[it2.eLbhX59K().ordinal()];
        if (i10 == 1) {
            net.one97.paytm.moneytransfer.eas.helper.HicDZW.eszJ2B0a.uYRSwDm();
            return;
        }
        if (i10 == 2) {
            easComposeFragment.ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
            easComposeFragment.fqMRXWn("cl_aborted");
            net.one97.paytm.moneytransfer.eas.helper.HicDZW.eszJ2B0a.oyaOvpOs();
            return;
        }
        if (i10 == 3) {
            p199gf.RFQ3AA8 rfq3aa8 = (p199gf.RFQ3AA8) it2.eszJ2B0a();
            String strAXYSYCVY = rfq3aa8 != null ? rfq3aa8.aXYSYCVY() : null;
            if (strAXYSYCVY != null && strAXYSYCVY.length() != 0) {
                p199gf.RFQ3AA8 rfq3aa9 = (p199gf.RFQ3AA8) it2.eszJ2B0a();
                easComposeFragment.bdisc7a(null, rfq3aa9 != null ? rfq3aa9.aXYSYCVY() : null, null);
                return;
            }
            p199gf.RFQ3AA8 rfq3aa10 = (p199gf.RFQ3AA8) it2.eszJ2B0a();
            String strIvfTYNl = rfq3aa10 != null ? rfq3aa10.ivfTYNl() : null;
            if (strIvfTYNl != null && strIvfTYNl.length() != 0) {
                p199gf.RFQ3AA8 rfq3aa11 = (p199gf.RFQ3AA8) it2.eszJ2B0a();
                easComposeFragment.bdisc7a(rfq3aa11 != null ? rfq3aa11.ivfTYNl() : null, null, null);
                p138ef.LNd998w lNd998wHmKWj3 = easComposeFragment.hmKWj3();
                if (lNd998wHmKWj3 != null) {
                    lNd998wHmKWj3.gbFHS2();
                    return;
                }
                return;
            }
            p199gf.RFQ3AA8 rfq3aa12 = (p199gf.RFQ3AA8) it2.eszJ2B0a();
            String strZDWsfFRp = rfq3aa12 != null ? rfq3aa12.zDWsfFRp() : null;
            if (strZDWsfFRp != null && strZDWsfFRp.length() != 0) {
                p199gf.RFQ3AA8 rfq3aa13 = (p199gf.RFQ3AA8) it2.eszJ2B0a();
                easComposeFragment.bdisc7a(null, null, rfq3aa13 != null ? rfq3aa13.zDWsfFRp() : null);
                p138ef.LNd998w lNd998wHmKWj4 = easComposeFragment.hmKWj3();
                if (lNd998wHmKWj4 != null) {
                    lNd998wHmKWj4.gbFHS2();
                    return;
                }
                return;
            }
            p199gf.RFQ3AA8 rfq3aa14 = (p199gf.RFQ3AA8) it2.eszJ2B0a();
            if (rfq3aa14 == null || !rfq3aa14.osx7Pl0E()) {
                p199gf.RFQ3AA8 rfq3aa15 = (p199gf.RFQ3AA8) it2.eszJ2B0a();
                if (rfq3aa15 != null && rfq3aa15.eLbhX59K()) {
                    easComposeFragment.bdisc7a(null, null, null);
                    return;
                }
                easComposeFragment.fqMRXWn("forget_mpin");
                easComposeFragment.ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
                EasComposeVM.s7zrvy2V(easComposeFragment.ydWkWRd(), "mpin_callback", "mpin,arqc both null", null, null, null, null, null, null, 252, null);
                return;
            }
            easComposeFragment.ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
            easComposeFragment.fqMRXWn("forget_mpin");
            p199gf.RFQ3AA8 rfq3aa16 = (p199gf.RFQ3AA8) it2.eszJ2B0a();
            if (rfq3aa16 != null && (strEszJ2B0a = rfq3aa16.eszJ2B0a()) != null) {
                easComposeFragment.xDJjduz(strEszJ2B0a);
            }
            p138ef.LNd998w lNd998wHmKWj5 = easComposeFragment.hmKWj3();
            if (lNd998wHmKWj5 != null) {
                lNd998wHmKWj5.dUI84("FORGET_MPIN", "FORGET_MPIN", "FORGET_MPIN");
                return;
            }
            return;
        }
        if (i10 != 4) {
            easComposeFragment.ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
            net.one97.paytm.moneytransfer.eas.helper.HicDZW.eszJ2B0a.oyaOvpOs();
            EasComposeVM.s7zrvy2V(easComposeFragment.ydWkWRd(), "mpin_callback", "Unknown Status", null, null, null, null, null, null, 252, null);
            return;
        }
        easComposeFragment.ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
        easComposeFragment.fqMRXWn("cl_error");
        net.one97.paytm.moneytransfer.eas.helper.HicDZW.eszJ2B0a.oyaOvpOs();
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY = it2.aXYSYCVY();
        if (n1vNRFSdAXYSYCVY != null && Intrinsics.areEqual(n1vNRFSdAXYSYCVY.getmErrorCode(), "ss_not_enabled")) {
            easComposeFragment.rDW7xvU();
        } else if (n1vNRFSdAXYSYCVY != null && Intrinsics.areEqual(n1vNRFSdAXYSYCVY.getmErrorCode(), XVd5q.eszJ2B0a.iQPti())) {
            String alertMessage = n1vNRFSdAXYSYCVY.getAlertMessage();
            if (alertMessage == null) {
                alertMessage = "Device binding failed";
            }
            easComposeFragment.rqdlQdup(alertMessage);
        } else if (it2.aXYSYCVY() != null) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY2 = it2.aXYSYCVY();
            String alertMessage2 = n1vNRFSdAXYSYCVY2 != null ? n1vNRFSdAXYSYCVY2.getAlertMessage() : null;
            if (alertMessage2 != null && alertMessage2.length() != 0 && view != null) {
                ExtensionsKt.yxejkub(view, 1000L, new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Jg4Z0Io9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return EasComposeFragment.mr1fTNK(this.njNibPNp, it2);
                    }
                });
            }
        }
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY3 = it2.aXYSYCVY();
        if (n1vNRFSdAXYSYCVY3 == null || n1vNRFSdAXYSYCVY3.getRawErrorCode() != -111) {
            easComposeFragment.hb3ZhO(it2.aXYSYCVY());
            EasComposeVM easComposeVMYdWkWRd = easComposeFragment.ydWkWRd();
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY4 = it2.aXYSYCVY();
            String str = "ErroCode : " + (n1vNRFSdAXYSYCVY4 != null ? n1vNRFSdAXYSYCVY4.getmErrorCode() : null);
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY5 = it2.aXYSYCVY();
            String str2 = "ErrorMessage : " + (n1vNRFSdAXYSYCVY5 != null ? n1vNRFSdAXYSYCVY5.getValue() : null);
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY6 = it2.aXYSYCVY();
            EasComposeVM.s7zrvy2V(easComposeVMYdWkWRd, "mpin_callback", str, str2, null, null, null, n1vNRFSdAXYSYCVY6 != null ? n1vNRFSdAXYSYCVY6.getAlertMessage() : null, null, 184, null);
            return;
        }
        p138ef.LNd998w lNd998wHmKWj6 = easComposeFragment.hmKWj3();
        if (lNd998wHmKWj6 != null) {
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY7 = it2.aXYSYCVY();
            String str3 = n1vNRFSdAXYSYCVY7 != null ? n1vNRFSdAXYSYCVY7.getmErrorCode() : null;
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY8 = it2.aXYSYCVY();
            String alertMessage3 = n1vNRFSdAXYSYCVY8 != null ? n1vNRFSdAXYSYCVY8.getAlertMessage() : null;
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY9 = it2.aXYSYCVY();
            String uniqueReference = n1vNRFSdAXYSYCVY9 != null ? n1vNRFSdAXYSYCVY9.getUniqueReference() : null;
            net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY10 = it2.aXYSYCVY();
            lNd998wHmKWj6.htsFy(str3, alertMessage3, uniqueReference, n1vNRFSdAXYSYCVY10 != null ? n1vNRFSdAXYSYCVY10.getValue() : null);
        }
        EasComposeVM easComposeVMYdWkWRd2 = easComposeFragment.ydWkWRd();
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY11 = it2.aXYSYCVY();
        String str4 = "ErroCode : " + (n1vNRFSdAXYSYCVY11 != null ? n1vNRFSdAXYSYCVY11.getUniqueReference() : null);
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY12 = it2.aXYSYCVY();
        String str5 = "ErrorMessage : " + (n1vNRFSdAXYSYCVY12 != null ? n1vNRFSdAXYSYCVY12.getValue() : null);
        net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSdAXYSYCVY13 = it2.aXYSYCVY();
        EasComposeVM.s7zrvy2V(easComposeVMYdWkWRd2, "arqc_callback", str4, str5, null, null, null, n1vNRFSdAXYSYCVY13 != null ? n1vNRFSdAXYSYCVY13.getAlertMessage() : null, null, 184, null);
    }

    public static final void uwVTjyq(EasComposeFragment easComposeFragment, Window window) {
        easComposeFragment.hTBFqFPh(window);
    }

    public static final boolean xpUQKT(EasComposeFragment easComposeFragment) {
        Application application;
        FragmentActivity activity = easComposeFragment.getActivity();
        if (activity == null || (application = activity.getApplication()) == null) {
            return false;
        }
        return UhFXwfhx.pOWyalWZ.q1ORKN().lCjgB6Qn(application);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AlertBottomSheetViewModel yCg4C59z() {
        return (AlertBottomSheetViewModel) this.alertViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EasComposeVM ydWkWRd() {
        return (EasComposeVM) this.viewModel.getValue();
    }

    public static final void zDOLcbc(FragmentActivity fragmentActivity, String str) {
        SvaBAkIt.aXYSYCVY.eLbhX59K().checkDeepLinking(fragmentActivity, str);
    }

    public static final Unit zYSqZs0r(String str, FragmentActivity fragmentActivity, net.one97.paytm.pluginupi.common.utils.GMtmhHQ it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (it2 instanceof net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) {
            zDOLcbc(fragmentActivity, str + "&psp=" + ((net.one97.paytm.pluginupi.common.utils.GMtmhHQ.AAnYcst) it2).eLbhX59K());
        } else {
            zDOLcbc(fragmentActivity, str);
        }
        return Unit.INSTANCE;
    }

    public static final Unit zYX19F2d(PaymentInstrumentItem paymentInstrumentItem, EasComposeFragment easComposeFragment, EasAlertBottomSheetUiModel easAlertBottomSheetUiModel, String str, boolean z10) {
        String paymentItemIdentifier;
        if (z10) {
            if (paymentInstrumentItem != null && (paymentItemIdentifier = paymentInstrumentItem.getPaymentItemIdentifier()) != null) {
                easComposeFragment.yCg4C59z().wsnPLH(paymentItemIdentifier);
            }
            p138ef.LNd998w lNd998wHmKWj3 = easComposeFragment.hmKWj3();
            if (lNd998wHmKWj3 != null) {
                PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
                lNd998wHmKWj3.q1ORKN(pYiNAdIe.pRKddu2(), pYiNAdIe.xrttrJ5(), pYiNAdIe.fAt2c(), easAlertBottomSheetUiModel.getMessage(), str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:223:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:225:0x05da  */
    /* JADX WARN: Code duplicated, block: B:227:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:256:0x06c3  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:256:0x06c3, please report this as an issue */
    public static final void zqnm7T(final EasComposeFragment easComposeFragment, String str, Bundle bundle) throws Throwable {
        String text;
        InstrumentData instrumentData;
        PaymentInstrumentItem selectedSenderInstrument;
        FragmentActivity fragmentActivityNXpFZpm;
        PaymentInstrumentItem selectedSenderInstrument2;
        String deeplink;
        PaymentInstrumentItem selectedSenderInstrument3;
        PaymentInstrumentItem selectedSenderInstrument4;
        String deeplink2;
        FragmentActivity fragmentActivityNXpFZpm2;
        p138ef.LNd998w lNd998wHmKWj3;
        FragmentActivity fragmentActivityNXpFZpm3;
        PaymentInstrumentItem selectedSenderInstrument5;
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("clickedOn");
        String string2 = bundle.getString("positionName");
        Serializable serializable = bundle.getSerializable("ctaItem");
        String paymentType = null;
        AlertBottomSheetButton alertBottomSheetButton = serializable instanceof AlertBottomSheetButton ? (AlertBottomSheetButton) serializable : null;
        String str2 = "";
        if (string != null && string.length() != 0) {
            if (string != null) {
                switch (string.hashCode()) {
                    case -1590109421:
                        if (!string.equals("bioauth_deregister")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            InstrumentData instrumentData2 = easComposeFragment.ydWkWRd().pz7TsV().getInstrumentData();
                            if (instrumentData2 != null && (selectedSenderInstrument2 = instrumentData2.getSelectedSenderInstrument()) != null) {
                                paymentType = selectedSenderInstrument2.getPaymentType();
                            }
                            if (Intrinsics.areEqual(paymentType, "UPI") && (instrumentData = easComposeFragment.ydWkWRd().pz7TsV().getInstrumentData()) != null && (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) != null && (fragmentActivityNXpFZpm = easComposeFragment.nXpFZpm()) != null) {
                                new Ik.XbU7b().qLLw0g(fragmentActivityNXpFZpm, false, true, selectedSenderInstrument.getAccRefId(), selectedSenderInstrument.getVpaId(), "deregister_call_from_ptl_action", easComposeFragment.ydWkWRd().d1Kf5(), Oj.MY3jR.SYSTEM_PTL, new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.GU39Hcg
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return EasComposeFragment.aIDER((UpiPluginServiceActionResponse) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                                    }
                                });
                            }
                        }
                        break;
                    case -1306795054:
                        if (!string.equals("alert_sheet_close_btn")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            easComposeFragment.ydWkWRd().jHZuq(false);
                            p138ef.LNd998w lNd998wHmKWj4 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj4 != null) {
                                String strBzTbT = ZbNvtLI.eszJ2B0a.bzTbT();
                                Long lMdZSo = easComposeFragment.yCg4C59z().mdZSo();
                                String strFFImWrZ = PYiNAdIe.eszJ2B0a.fFImWrZ();
                                HashMap extendedInfo = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj4, strBzTbT, lMdZSo, strFFImWrZ, null, null, null, extendedInfo != null ? (String) extendedInfo.getOrDefault("combinationRequestId", null) : null, 56, null);
                            }
                        }
                        break;
                    case -1156331923:
                        if (!string.equals("try_another_account")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            lNd998wHmKWj3 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj3 != null) {
                                Long lMdZSo2 = easComposeFragment.yCg4C59z().mdZSo();
                                HashMap extendedInfo2 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj3, string2, lMdZSo2, null, null, null, null, extendedInfo2 != null ? (String) extendedInfo2.getOrDefault("combinationRequestId", null) : null, 60, null);
                            }
                            easComposeFragment.ydWkWRd().ueK9oLv(p322kf.MY3jR.AbstractC1491MY3jR.Lx1jI.eszJ2B0a);
                        }
                        break;
                    case -665167642:
                        if (!string.equals("alert_sheet_dismissed")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            easComposeFragment.ydWkWRd().jHZuq(false);
                            p138ef.LNd998w lNd998wHmKWj5 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj5 != null) {
                                String strBzTbT2 = ZbNvtLI.eszJ2B0a.bzTbT();
                                Long lMdZSo3 = easComposeFragment.yCg4C59z().mdZSo();
                                String strRqyBw = PYiNAdIe.eszJ2B0a.rqyBw();
                                HashMap extendedInfo3 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj5, strBzTbT2, lMdZSo3, strRqyBw, null, null, null, extendedInfo3 != null ? (String) extendedInfo3.getOrDefault("combinationRequestId", null) : null, 56, null);
                            }
                        }
                        break;
                    case -386891942:
                        if (!string.equals("try_lower_amount")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            boolean zQfNLGfG = easComposeFragment.ydWkWRd().qfNLGfG("");
                            boolean z10 = UpiUtilsKT.eszJ2B0a.zlPyDfl(easComposeFragment.ydWkWRd().p7HVIC()) > 0.0d;
                            if (!zQfNLGfG && z10) {
                                p138ef.LNd998w lNd998wHmKWj6 = easComposeFragment.hmKWj3();
                                if (lNd998wHmKWj6 != null) {
                                    Long lMdZSo4 = easComposeFragment.yCg4C59z().mdZSo();
                                    String strDmg3OM = PYiNAdIe.eszJ2B0a.dmg3OM();
                                    HashMap extendedInfo4 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                    ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj6, string2, lMdZSo4, null, null, null, strDmg3OM, extendedInfo4 != null ? (String) extendedInfo4.getOrDefault("combinationRequestId", null) : null, 28, null);
                                }
                                easComposeFragment.ydWkWRd().jHZuq(true);
                            } else {
                                p138ef.LNd998w lNd998wHmKWj7 = easComposeFragment.hmKWj3();
                                if (lNd998wHmKWj7 != null) {
                                    Long lMdZSo5 = easComposeFragment.yCg4C59z().mdZSo();
                                    String strPWSbhcW = PYiNAdIe.eszJ2B0a.pWSbhcW();
                                    HashMap extendedInfo5 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                    ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj7, string2, lMdZSo5, null, null, null, strPWSbhcW, extendedInfo5 != null ? (String) extendedInfo5.getOrDefault("combinationRequestId", null) : null, 28, null);
                                }
                            }
                        }
                        break;
                    case -337328332:
                        if (!string.equals("dismiss_and_pop")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            p138ef.LNd998w lNd998wHmKWj8 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj8 != null) {
                                Long lMdZSo6 = easComposeFragment.yCg4C59z().mdZSo();
                                HashMap extendedInfo6 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj8, string2, lMdZSo6, null, null, null, null, extendedInfo6 != null ? (String) extendedInfo6.getOrDefault("combinationRequestId", null) : null, 60, null);
                            }
                            FragmentActivity fragmentActivityNXpFZpm4 = easComposeFragment.nXpFZpm();
                            if (fragmentActivityNXpFZpm4 != null) {
                                fragmentActivityNXpFZpm4.finish();
                            }
                        }
                        break;
                    case -309519186:
                        if (!string.equals(p497q7.SFMiYa.PUSH_GOLD_PROCEED)) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            easComposeFragment.mJ8rD82V();
                            p138ef.LNd998w lNd998wHmKWj9 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj9 != null) {
                                Long lMdZSo7 = easComposeFragment.yCg4C59z().mdZSo();
                                HashMap extendedInfo7 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj9, string2, lMdZSo7, null, null, null, null, extendedInfo7 != null ? (String) extendedInfo7.getOrDefault("combinationRequestId", null) : null, 60, null);
                            }
                        }
                        break;
                    case -254258673:
                        if (!string.equals("alert_sheet_timer_finished")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            easComposeFragment.ydWkWRd().jHZuq(false);
                            p138ef.LNd998w lNd998wHmKWj10 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj10 != null) {
                                String strBzTbT3 = ZbNvtLI.eszJ2B0a.bzTbT();
                                Long lMdZSo8 = easComposeFragment.yCg4C59z().mdZSo();
                                String strBBH8K6 = PYiNAdIe.eszJ2B0a.bBH8K6();
                                HashMap extendedInfo8 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj10, strBzTbT3, lMdZSo8, strBBH8K6, null, null, null, extendedInfo8 != null ? (String) extendedInfo8.getOrDefault("combinationRequestId", null) : null, 56, null);
                            }
                        }
                        break;
                    case 111185:
                        if (!string.equals("pop")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else if (alertBottomSheetButton != null && (deeplink = alertBottomSheetButton.getDeeplink()) != null) {
                            FragmentActivity fragmentActivityNXpFZpm5 = easComposeFragment.nXpFZpm();
                            if (fragmentActivityNXpFZpm5 != null) {
                                easComposeFragment.yhHcx("h5 deeplink fired");
                                net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().egsKh(fragmentActivityNXpFZpm5, deeplink);
                            }
                            p138ef.LNd998w lNd998wHmKWj11 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj11 != null) {
                                Long lMdZSo9 = easComposeFragment.yCg4C59z().mdZSo();
                                HashMap extendedInfo9 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj11, string2, lMdZSo9, null, null, null, null, extendedInfo9 != null ? (String) extendedInfo9.getOrDefault("combinationRequestId", null) : null, 60, null);
                            }
                            FragmentActivity fragmentActivityNXpFZpm6 = easComposeFragment.nXpFZpm();
                            if (fragmentActivityNXpFZpm6 != null) {
                                fragmentActivityNXpFZpm6.finish();
                            }
                        }
                        break;
                    case 74085029:
                        if (!string.equals(SDKConstants.GA_CHECK_BALANCE_ACTION)) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            InstrumentData instrumentData3 = easComposeFragment.ydWkWRd().pz7TsV().getInstrumentData();
                            if (!Intrinsics.areEqual((instrumentData3 == null || (selectedSenderInstrument4 = instrumentData3.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument4.getPaymentType(), "UPI")) {
                                p138ef.LNd998w lNd998wHmKWj12 = easComposeFragment.hmKWj3();
                                if (lNd998wHmKWj12 != null) {
                                    Long lMdZSo10 = easComposeFragment.yCg4C59z().mdZSo();
                                    String strD6Mm7 = PYiNAdIe.eszJ2B0a.d6Mm7();
                                    HashMap extendedInfo10 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                    ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj12, string2, lMdZSo10, null, null, strD6Mm7, null, extendedInfo10 != null ? (String) extendedInfo10.getOrDefault("combinationRequestId", null) : null, 44, null);
                                }
                            } else {
                                InstrumentData instrumentData4 = easComposeFragment.ydWkWRd().pz7TsV().getInstrumentData();
                                if (instrumentData4 != null && (selectedSenderInstrument3 = instrumentData4.getSelectedSenderInstrument()) != null) {
                                    easComposeFragment.l9JoL(selectedSenderInstrument3, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.W7Cnq5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return EasComposeFragment.kNsovV(this.njNibPNp, ((Boolean) obj).booleanValue());
                                        }
                                    });
                                }
                                p138ef.LNd998w lNd998wHmKWj13 = easComposeFragment.hmKWj3();
                                if (lNd998wHmKWj13 != null) {
                                    Long lMdZSo11 = easComposeFragment.yCg4C59z().mdZSo();
                                    String strFKwCm = PYiNAdIe.eszJ2B0a.fKwCm();
                                    HashMap extendedInfo11 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                    ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj13, string2, lMdZSo11, null, null, strFKwCm, null, extendedInfo11 != null ? (String) extendedInfo11.getOrDefault("combinationRequestId", null) : null, 44, null);
                                }
                            }
                        }
                        break;
                    case 493689551:
                        if (!string.equals("dismiss_and_open_kb")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else if (!easComposeFragment.ydWkWRd().qfNLGfG("")) {
                            easComposeFragment.ydWkWRd().jHZuq(true);
                            p138ef.LNd998w lNd998wHmKWj14 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj14 != null) {
                                Long lMdZSo12 = easComposeFragment.yCg4C59z().mdZSo();
                                String strVA0H4HRl = PYiNAdIe.eszJ2B0a.vA0H4HRl();
                                HashMap extendedInfo12 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj14, string2, lMdZSo12, null, strVA0H4HRl, null, null, extendedInfo12 != null ? (String) extendedInfo12.getOrDefault("combinationRequestId", null) : null, 52, null);
                            }
                        } else {
                            p138ef.LNd998w lNd998wHmKWj15 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj15 != null) {
                                Long lMdZSo13 = easComposeFragment.yCg4C59z().mdZSo();
                                String strRZCVM1 = PYiNAdIe.eszJ2B0a.rZCVM1();
                                HashMap extendedInfo13 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj15, string2, lMdZSo13, null, strRZCVM1, null, null, extendedInfo13 != null ? (String) extendedInfo13.getOrDefault("combinationRequestId", null) : null, 52, null);
                            }
                        }
                        break;
                    case 629233382:
                        if (!string.equals("deeplink")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else if (alertBottomSheetButton != null && (deeplink2 = alertBottomSheetButton.getDeeplink()) != null && (fragmentActivityNXpFZpm2 = easComposeFragment.nXpFZpm()) != null) {
                            easComposeFragment.yhHcx("h5 deeplink fired");
                            net.one97.paytm.upi.QChIE25g.zDWsfFRp().ivfTYNl().egsKh(fragmentActivityNXpFZpm2, deeplink2);
                            p138ef.LNd998w lNd998wHmKWj16 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj16 != null) {
                                Long lMdZSo14 = easComposeFragment.yCg4C59z().mdZSo();
                                HashMap extendedInfo14 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj16, string2, lMdZSo14, null, null, null, null, extendedInfo14 != null ? (String) extendedInfo14.getOrDefault("combinationRequestId", null) : null, 60, null);
                            }
                        }
                        break;
                    case 743053913:
                        if (!string.equals("continue_with_amount")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else if (easComposeFragment.ydWkWRd().qfNLGfG("")) {
                            p138ef.LNd998w lNd998wHmKWj17 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj17 != null) {
                                Long lMdZSo15 = easComposeFragment.yCg4C59z().mdZSo();
                                String strRZCVM2 = PYiNAdIe.eszJ2B0a.rZCVM1();
                                HashMap extendedInfo15 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj17, string2, lMdZSo15, null, strRZCVM2, null, null, extendedInfo15 != null ? (String) extendedInfo15.getOrDefault("combinationRequestId", null) : null, 52, null);
                            }
                        } else if ((alertBottomSheetButton != null ? alertBottomSheetButton.getUpiMaxLimit() : null) == null) {
                            p138ef.LNd998w lNd998wHmKWj18 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj18 != null) {
                                Long lMdZSo16 = easComposeFragment.yCg4C59z().mdZSo();
                                String strIoCYg59q = PYiNAdIe.eszJ2B0a.ioCYg59q();
                                HashMap extendedInfo16 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj18, string2, lMdZSo16, null, strIoCYg59q, null, null, extendedInfo16 != null ? (String) extendedInfo16.getOrDefault("combinationRequestId", null) : null, 52, null);
                            }
                        } else {
                            p138ef.LNd998w lNd998wHmKWj19 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj19 != null) {
                                Long lMdZSo17 = easComposeFragment.yCg4C59z().mdZSo();
                                String strVA0H4HRl2 = PYiNAdIe.eszJ2B0a.vA0H4HRl();
                                HashMap extendedInfo17 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj19, string2, lMdZSo17, null, strVA0H4HRl2, null, null, extendedInfo17 != null ? (String) extendedInfo17.getOrDefault("combinationRequestId", null) : null, 52, null);
                            }
                            String strUTIfLNK0 = Je.GU39Hcg.uTIfLNK0(alertBottomSheetButton.getUpiMaxLimit());
                            EasComposeVM easComposeVMYdWkWRd = easComposeFragment.ydWkWRd();
                            Intrinsics.checkNotNull(strUTIfLNK0);
                            easComposeVMYdWkWRd.rnrPz2FW(strUTIfLNK0);
                        }
                        break;
                    case 960644202:
                        if (!string.equals("preselection_cta_handling")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            AlertBottomSheetButton alertBottomSheetButton2 = (AlertBottomSheetButton) bundle.getParcelable("preselection_cta_data");
                            String string3 = bundle.getString("preselection_bottom_sheet_type");
                            if (alertBottomSheetButton2 != null) {
                                easComposeFragment.gqSXcI(string3, alertBottomSheetButton2);
                            }
                        }
                        break;
                    case 1000049532:
                        if (!string.equals("try_with_another_account")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            lNd998wHmKWj3 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj3 != null) {
                                Long lMdZSo18 = easComposeFragment.yCg4C59z().mdZSo();
                                HashMap extendedInfo18 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj3, string2, lMdZSo18, null, null, null, null, extendedInfo18 != null ? (String) extendedInfo18.getOrDefault("combinationRequestId", null) : null, 60, null);
                            }
                            easComposeFragment.ydWkWRd().ueK9oLv(p322kf.MY3jR.AbstractC1491MY3jR.Lx1jI.eszJ2B0a);
                        }
                        break;
                    case 1418445429:
                        if (!string.equals("bioauth_deregister_all")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            InstrumentData instrumentData5 = easComposeFragment.ydWkWRd().pz7TsV().getInstrumentData();
                            if (instrumentData5 != null && (selectedSenderInstrument5 = instrumentData5.getSelectedSenderInstrument()) != null) {
                                paymentType = selectedSenderInstrument5.getPaymentType();
                            }
                            if (Intrinsics.areEqual(paymentType, "UPI") && (fragmentActivityNXpFZpm3 = easComposeFragment.nXpFZpm()) != null) {
                                new Ik.XbU7b().qLLw0g(fragmentActivityNXpFZpm3, true, true, null, null, "deregister_call_from_ptl_action", easComposeFragment.ydWkWRd().d1Kf5(), Oj.MY3jR.SYSTEM_PTL, new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.HicDZW
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return EasComposeFragment.gPR8wSDL((UpiPluginServiceActionResponse) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                                    }
                                });
                            }
                        }
                        break;
                    case 1671672458:
                        if (!string.equals("dismiss")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            easComposeFragment.ydWkWRd().jHZuq(false);
                            p138ef.LNd998w lNd998wHmKWj20 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj20 != null) {
                                Long lMdZSo19 = easComposeFragment.yCg4C59z().mdZSo();
                                HashMap extendedInfo19 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj20, string2, lMdZSo19, null, null, null, null, extendedInfo19 != null ? (String) extendedInfo19.getOrDefault("combinationRequestId", null) : null, 60, null);
                            }
                        }
                        break;
                    case 2024128165:
                        if (!string.equals("reset_pin")) {
                            easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        } else {
                            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(easComposeFragment), null, null, easComposeFragment.new RFQ3AA8(null), 3, null);
                            p138ef.LNd998w lNd998wHmKWj21 = easComposeFragment.hmKWj3();
                            if (lNd998wHmKWj21 != null) {
                                Long lMdZSo20 = easComposeFragment.yCg4C59z().mdZSo();
                                HashMap extendedInfo20 = easComposeFragment.ydWkWRd().pz7TsV().getExtendedInfo();
                                ef.LNd998w.MY3jR.aXYSYCVY(lNd998wHmKWj21, string2, lMdZSo20, null, null, null, null, extendedInfo20 != null ? (String) extendedInfo20.getOrDefault("combinationRequestId", null) : null, 60, null);
                            }
                        }
                        break;
                    default:
                        easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
                        break;
                }
            } else {
                easComposeFragment.yhHcx("invalid KEY_ALERT_BOTTOMSHEET_RESULT_API type -> " + string);
            }
        }
        p138ef.LNd998w lNd998wHmKWj22 = easComposeFragment.hmKWj3();
        if (lNd998wHmKWj22 != null) {
            String strXrttrJ5 = PYiNAdIe.eszJ2B0a.xrttrJ5();
            if (alertBottomSheetButton != null && (text = alertBottomSheetButton.getText()) != null) {
                str2 = text;
            }
            lNd998wHmKWj22.asrpyB(strXrttrJ5, string, str2);
        }
    }

    public final void aI4k8(Context fragmentContext) {
        ComposeView composeView;
        Kuh1mAB7 kuh1mAB7EszJ2B0a = ECK8f.eszJ2B0a(fragmentContext);
        EasComposeFragmentBinding easComposeFragmentBinding = this.binding;
        if (easComposeFragmentBinding == null || (composeView = easComposeFragmentBinding.composeView) == null) {
            return;
        }
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1317253111, true, new W7Cnq5(kuh1mAB7EszJ2B0a)));
    }

    public final void aNX6Tlo(String typeOfBottomsheet, String title, String message, boolean isCancellable, String positiveButtonText, String neutralButtonText, String positiveButtonAction, String neutralButtonAction, String dismissAction) {
        zLvhw();
        ArrayList arrayList = new ArrayList();
        if (positiveButtonText != null) {
            arrayList.add(new AlertBottomSheetButton(positiveButtonText, "template_blue", positiveButtonAction, null, null, 24, null));
        }
        if (neutralButtonText != null) {
            arrayList.add(new AlertBottomSheetButton(neutralButtonText, "template_white", neutralButtonAction, null, null, 24, null));
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new AlertBottomSheetButton(getString(net.one97.paytm.moneytransfer.XR9Xco.f3944ok), "template_blue", positiveButtonAction, null, null, 24, null));
        }
        PreSelectionAlertUiModel preSelectionAlertUiModel = new PreSelectionAlertUiModel(typeOfBottomsheet, title, message, arrayList, null, null, false, null, null, isCancellable, dismissAction, null, 2304, null);
        if (isAdded() && fXhhr6w()) {
            yhHcx("Fragment in added state, showing preselection bottom sheet");
            dNJwzjp3(preSelectionAlertUiModel);
        } else {
            yhHcx("Fragment not in added state, storing data in view model");
            ydWkWRd().a3NdtE(preSelectionAlertUiModel);
        }
    }

    public final void ag50RLn1(boolean isTwoFAApplicable) {
        String str;
        String refId;
        PaymentInstrumentItem selectedSenderInstrument;
        InstrumentMetaDetails metaDetails;
        if (getActivity() != null) {
            FragmentActivity activity = getActivity();
            if (activity == null || !activity.isFinishing()) {
                PaymentBaseClass paymentBaseClassPz7TsV = ydWkWRd().pz7TsV();
                PaymentData paymentData = paymentBaseClassPz7TsV.getPaymentData();
                Double amount = paymentData != null ? paymentData.getAmount() : null;
                InstrumentData instrumentData = paymentBaseClassPz7TsV.getInstrumentData();
                Boolean isPasscodeExist = (instrumentData == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null || (metaDetails = selectedSenderInstrument.getMetaDetails()) == null) ? null : metaDetails.getIsPasscodeExist();
                p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
                if (lNd998wHmKWj3 != null) {
                    lNd998wHmKWj3.kOOHmYh(true, isTwoFAApplicable, Intrinsics.areEqual(isPasscodeExist, Boolean.TRUE), true);
                }
                ReceiverData receiverData = paymentBaseClassPz7TsV.getReceiverData();
                if (receiverData == null || (name = receiverData.getUserVerifiedName()) == null) {
                    ReceiverData receiverData2 = paymentBaseClassPz7TsV.getReceiverData();
                    if (receiverData2 != null) {
                        String name = receiverData2.getName();
                        str = name;
                    } else {
                        str = null;
                    }
                } else {
                    str = name;
                }
                Context context = getContext();
                String strJU0WYe = context != null ? ydWkWRd().jU0WYe(context) : null;
                if (!isTwoFAApplicable) {
                    SvaBAkIt.aXYSYCVY.eLbhX59K().uYRSwDm(getActivity(), new Xe.MY3jR("wallet_p2m", "eas_screen", "TPAP_MONEYTRANSFER"), new N1vNRFSd(isTwoFAApplicable));
                    return;
                }
                Xe.AAnYcst aAnYcst = Xe.AAnYcst.UNKNOWN_STATUS;
                if (isPasscodeExist != null) {
                    aAnYcst = Intrinsics.areEqual(Boolean.TRUE, isPasscodeExist) ? Xe.AAnYcst.PASSCODE_EXIST : Xe.AAnYcst.PASSCODE_DOES_NOT_EXIST;
                }
                Xe.AAnYcst aAnYcst2 = aAnYcst;
                FragmentActivity activity2 = getActivity();
                String string = amount != null ? amount.toString() : null;
                IntentPaymentModelClass intentPaymentModelClass = paymentBaseClassPz7TsV instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) paymentBaseClassPz7TsV : null;
                Xe.RFQ3AA8 rfq3aa8JAM6dcNA = Je.GU39Hcg.jAM6dcNA(activity2, aAnYcst2, str, string, (intentPaymentModelClass == null || (refId = intentPaymentModelClass.getRefId()) == null) ? strJU0WYe : refId, bglEEIR(paymentBaseClassPz7TsV, strJU0WYe), Xe.N1vNRFSd.P2M);
                Intrinsics.checkNotNullExpressionValue(rfq3aa8JAM6dcNA, "getTwoFaAuthModelForWallet(...)");
                ydWkWRd().adXMZ().akPTh9t(System.currentTimeMillis());
                SvaBAkIt.aXYSYCVY.eLbhX59K().osx7Pl0E(getActivity(), this, rfq3aa8JAM6dcNA);
            }
        }
    }

    public final void b4SuACK() {
        if (nXpFZpm() != null) {
            p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
            if (lNd998wHmKWj3 != null) {
                PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
                lNd998wHmKWj3.q1ORKN(pYiNAdIe.qfhf7wS(), pYiNAdIe.cCVAmHv(), pYiNAdIe.fAt2c(), getString(net.one97.paytm.moneytransfer.XR9Xco.mt_eas_auth_error_message), pYiNAdIe.qfhf7wS());
            }
            qYChtxHu(this, PYiNAdIe.eszJ2B0a.qfhf7wS(), getString(net.one97.paytm.moneytransfer.XR9Xco.mt_eas_auth_error_header), getString(net.one97.paytm.moneytransfer.XR9Xco.mt_eas_auth_error_message), false, getString(net.one97.paytm.moneytransfer.XR9Xco.f3944ok), null, "dismiss_and_pop", null, null, 416, null);
        }
    }

    public final void bJbjytx9() {
        FragmentActivity fragmentActivityNXpFZpm = nXpFZpm();
        if (fragmentActivityNXpFZpm != null) {
            EasComposeVM.vvJ24K(ydWkWRd(), (PaytmActivity) fragmentActivityNXpFZpm, this.deviceIntegrityObserver, false, 4, null);
        } else {
            ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
        }
    }

    public final void bdisc7a(String mpin, String arqc, String bioAuthCred) throws Throwable {
        String str;
        PaymentData paymentData;
        Intent intent;
        Intent intent2;
        HashMap hawkeyeMap = ydWkWRd().getHawkeyeMap();
        net.one97.paytm.moneytransfer.eas.helper.HicDZW hicDZW = net.one97.paytm.moneytransfer.eas.helper.HicDZW.eszJ2B0a;
        PaymentData paymentData2 = ydWkWRd().pz7TsV().getPaymentData();
        hawkeyeMap.put("eAmountTrace", hicDZW.aXYSYCVY(paymentData2 != null ? paymentData2.getAmountInString() : null));
        HashMap hawkeyeMap2 = ydWkWRd().getHawkeyeMap();
        String strP7HVIC = ydWkWRd().p7HVIC();
        String strI2VlO = ydWkWRd().i2VlO();
        String strIoVdxLDA = ydWkWRd().ioVdxLDA();
        PaymentData paymentData3 = ydWkWRd().pz7TsV().getPaymentData();
        String txnId = paymentData3 != null ? paymentData3.getTxnId() : null;
        if (mpin == null || StringsKt.isBlank(mpin)) {
            str = (arqc == null || StringsKt.isBlank(arqc)) ? "bioauth" : "arqc";
        } else {
            str = "mpin";
        }
        net.one97.paytm.pluginupi.common.utils.ZnYtB8l znYtB8l = net.one97.paytm.pluginupi.common.utils.ZnYtB8l.eszJ2B0a;
        hawkeyeMap2.put("eMpinSuccess", "Entered_Amount : " + strP7HVIC + " , Bundle_Amount : " + strI2VlO + " , Converted_Amount : " + strIoVdxLDA + " , TxnId : " + txnId + " method " + str + " , DebDatToLog : " + znYtB8l.eLbhX59K() + ", DebCheckbox : " + znYtB8l.eLbhX59K());
        ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
        eeNMl();
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || !intent.getBooleanExtra(p497q7.SFMiYa.INTENT_EXTRA_IS_OFFLINE_PG, false)) {
            if (!Je.LNd998w.ivfTYNl(ydWkWRd().pz7TsV()) || Je.LNd998w.osx7Pl0E(ydWkWRd().pz7TsV())) {
                waq9tYt(mpin, arqc, null, false, bioAuthCred);
                return;
            }
            if (bioAuthCred != null && (paymentData = ydWkWRd().pz7TsV().getPaymentData()) != null) {
                paymentData.jdF33N(bioAuthCred);
            }
            h0P4LE(vpxfL5(mpin, arqc));
            return;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (intent2 = activity2.getIntent()) != null) {
            intent2.putExtra(SDKConstants.EXTRA_UPI_MPIN, mpin);
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            FragmentActivity activity4 = getActivity();
            activity3.setResult(-1, activity4 != null ? activity4.getIntent() : null);
        }
        FragmentActivity fragmentActivityNXpFZpm = nXpFZpm();
        if (fragmentActivityNXpFZpm != null) {
            fragmentActivityNXpFZpm.finish();
        }
    }

    public final HashMap bglEEIR(PaymentBaseClass baseClass, String referenceId) {
        InstrumentData instrumentData;
        HashMap map = new HashMap();
        String receiverMid = null;
        IntentPaymentModelClass intentPaymentModelClass = baseClass instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) baseClass : null;
        String refId = intentPaymentModelClass != null ? intentPaymentModelClass.getRefId() : null;
        if (baseClass != null && (instrumentData = baseClass.getInstrumentData()) != null) {
            receiverMid = instrumentData.getReceiverMid();
        }
        if (refId != null && refId.length() != 0) {
            map.put(p497q7.SFMiYa.EXTRA_INTENT_ORDER_ID, refId);
        }
        if (referenceId != null && referenceId.length() != 0) {
            map.put("referenceID", referenceId);
        }
        if (receiverMid != null && receiverMid.length() != 0) {
            map.put(SDKConstants.KEY_PPBL_PRIMARY_MID, receiverMid);
        }
        map.put("flowType", SDKConstants.PPBL_FLOW_TYPE_PAY_DIRECT);
        return map;
    }

    public final void bnJzqfq(final PaymentInstrumentItem instrumentItem) {
        ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.SFMiYa.eszJ2B0a);
        UpiUtilsKT.eszJ2B0a.aB0u11(new Object[]{instrumentItem.getAccRefId(), instrumentItem.getPspName()}, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EasComposeFragment.qCGxj(this.njNibPNp, instrumentItem, (List) obj);
            }
        });
    }

    public final void cAStK(String name) {
        FragmentActivity fragmentActivityNXpFZpm;
        if (nXpFZpm() == null || (fragmentActivityNXpFZpm = nXpFZpm()) == null || fragmentActivityNXpFZpm.isFinishing() || !isAdded() || isStateSaved()) {
            return;
        }
        net.one97.paytm.upi.onboarding.registration.view.MY3jR mY3jR = this.securityPopup;
        net.one97.paytm.upi.onboarding.registration.view.MY3jR mY3jR2 = null;
        if (mY3jR != null) {
            if (mY3jR != null) {
                if (mY3jR == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("securityPopup");
                    mY3jR = null;
                }
                if (mY3jR.isVisible()) {
                    net.one97.paytm.upi.onboarding.registration.view.MY3jR mY3jR3 = this.securityPopup;
                    if (mY3jR3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("securityPopup");
                        mY3jR3 = null;
                    }
                    if (mY3jR3.isAdded()) {
                        net.one97.paytm.upi.onboarding.registration.view.MY3jR mY3jR4 = this.securityPopup;
                        if (mY3jR4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("securityPopup");
                            mY3jR4 = null;
                        }
                        net.one97.paytm.upi.onboarding.registration.view.MY3jR.zQo6G(mY3jR4, false, name, 1, null);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        this.securityPopup = new net.one97.paytm.upi.onboarding.registration.view.MY3jR();
        Bundle bundle = new Bundle();
        bundle.putBoolean("from_scan_pay", true);
        bundle.putBoolean("mid_scan_pay", ydWkWRd().gmzPK());
        bundle.putString("name", name);
        net.one97.paytm.upi.onboarding.registration.view.MY3jR mY3jR5 = this.securityPopup;
        if (mY3jR5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("securityPopup");
            mY3jR5 = null;
        }
        mY3jR5.setArguments(bundle);
        net.one97.paytm.upi.onboarding.registration.view.MY3jR mY3jR6 = this.securityPopup;
        if (mY3jR6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("securityPopup");
        } else {
            mY3jR2 = mY3jR6;
        }
        mY3jR2.show(getChildFragmentManager(), "GalleryScan");
        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
        if (lNd998wHmKWj3 != null) {
            PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
            lNd998wHmKWj3.q1ORKN(pYiNAdIe.xh6K3PZz(), pYiNAdIe.cCVAmHv(), pYiNAdIe.vtyN1(), null, pYiNAdIe.aYQHQzm4());
        }
    }

    public final void dNJwzjp3(PreSelectionAlertUiModel uiModel) {
        yx4qN1St();
        ydWkWRd().jHZuq(false);
        MCUSO mcusoEszJ2B0a = MCUSO.INSTANCE.eszJ2B0a(uiModel);
        this.preSelectionComposeSheetFragment = mcusoEszJ2B0a;
        if (mcusoEszJ2B0a != null) {
            mcusoEszJ2B0a.show(getChildFragmentManager(), "PreSelectionAlertComposeSheet");
        }
    }

    @Override // net.one97.paytm.moneytransfer.eas.helper.Bv3FS
    public void dPwO8aR() {
        gVPJ4("paymentInstrumentDownArrowClicked");
    }

    public final void eHSR2Y6h() {
        PPSTxnChannel pPSTxnChannel;
        InstrumentData instrumentData;
        FragmentActivity fragmentActivityNXpFZpm = nXpFZpm();
        if (fragmentActivityNXpFZpm != null) {
            o5jRF();
            ydWkWRd().lOS5q((PaytmActivity) fragmentActivityNXpFZpm, this.deviceIntegrityObserver);
        }
        PaymentBaseClass paymentBaseClassPz7TsV = ydWkWRd().pz7TsV();
        PostPaymentSourceVertical postPaymentSourceVertical = (paymentBaseClassPz7TsV == null || (instrumentData = paymentBaseClassPz7TsV.getInstrumentData()) == null || !instrumentData.oyaOvpOs()) ? PostPaymentSourceVertical.P2P : PostPaymentSourceVertical.P2M;
        String strZ4RQA = ydWkWRd().z4RQA(ydWkWRd().pz7TsV());
        PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
        if (Intrinsics.areEqual(strZ4RQA, pYiNAdIe.vAWIe())) {
            pPSTxnChannel = PPSTxnChannel.P2P;
        } else {
            pPSTxnChannel = Intrinsics.areEqual(strZ4RQA, pYiNAdIe.lbvd5O0k()) ? PPSTxnChannel.P2M : PPSTxnChannel.UNKNOWN;
        }
        PPSTxnChannel pPSTxnChannel2 = pPSTxnChannel;
        postPaymentSourceVertical.name();
        net.one97.paytm.postpaymentsdk.viewmodel.RFQ3AA8.bsO5Vo(net.one97.paytm.postpaymentsdk.viewmodel.RFQ3AA8.njNibPNp, PostPaymentPrefetchSource.PRE_MPIN, pPSTxnChannel2, null, 4, null);
    }

    public final void eHqOrL0f(EasAlertBottomSheetUiModel data, final Function1 isShown) {
        yhHcx("showPostSelectionBottomSheet()");
        this.easAlertBottomSheet = net.one97.paytm.moneytransfer.eas.view.fragment.O5Z56VT6.cOkM2.aXYSYCVY(data);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                EasComposeFragment.pjQhqb(this.njNibPNp, isShown);
            }
        }, 150L);
    }

    /* JADX WARN: Code duplicated, block: B:175:0x036b  */
    /* JADX WARN: Code duplicated, block: B:177:0x0379  */
    public final void eeNMl() {
        List listFUgw8K;
        Object next;
        p199gf.VVpVRy vVpVRyJAM6dcNA;
        p291jf.O5Z56VT6 o5z56vt6ZPJpxWz;
        InstrumentData instrumentData;
        PaymentInstrumentItem selectedSenderInstrument;
        InstrumentMetaDetails metaDetails;
        String bin;
        Double amount;
        PaymentInstrumentItem selectedSenderInstrument2;
        InstrumentMetaDetails metaDetails2;
        Boolean isPostpaidUser;
        String contactBookName;
        String utmMedium;
        PaymentBaseClass paymentBaseClassPz7TsV = ydWkWRd().pz7TsV();
        if (paymentBaseClassPz7TsV.getExtendedInfo() == null) {
            paymentBaseClassPz7TsV.m7KrVcu(new HashMap());
        }
        HashMap extendedInfo = paymentBaseClassPz7TsV.getExtendedInfo();
        if (extendedInfo != null) {
            String tag = null;
            ScanPaymentModelClass scanPaymentModelClass = paymentBaseClassPz7TsV instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) paymentBaseClassPz7TsV : null;
            if (scanPaymentModelClass != null && (utmMedium = scanPaymentModelClass.getUtmMedium()) != null && !StringsKt.isBlank(utmMedium)) {
                extendedInfo.put("scanner_entrypoint", scanPaymentModelClass.getUtmMedium());
            }
            extendedInfo.put("receiverToken", ydWkWRd().zYD7SXW6());
            extendedInfo.put("fallback", String.valueOf(ydWkWRd().xKNXp()));
            Context context = getContext();
            boolean z10 = false;
            extendedInfo.put("p2mt_contactpermission", String.valueOf(context != null ? com.paytm.utility.permission.VVpVRy.eLbhX59K(context, "android.permission.READ_CONTACTS") : false));
            ReceiverData receiverData = paymentBaseClassPz7TsV.getReceiverData();
            if (receiverData != null && (contactBookName = receiverData.getContactBookName()) != null) {
                if (StringsKt.isBlank(contactBookName)) {
                    contactBookName = null;
                }
                if (contactBookName != null) {
                    extendedInfo.put("receiverContactName", contactBookName);
                }
            }
            InstrumentData instrumentData2 = paymentBaseClassPz7TsV.getInstrumentData();
            if (instrumentData2 != null && (selectedSenderInstrument2 = instrumentData2.getSelectedSenderInstrument()) != null && (metaDetails2 = selectedSenderInstrument2.getMetaDetails()) != null && (isPostpaidUser = metaDetails2.getIsPostpaidUser()) != null) {
                extendedInfo.put("isPostpaidUser", String.valueOf(isPostpaidUser.booleanValue()));
            }
            InstrumentData instrumentData3 = paymentBaseClassPz7TsV.getInstrumentData();
            PaymentInstrumentItem paymentInstrumentItemAXYSYCVY = net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.LNd998w.aXYSYCVY(instrumentData3 != null ? instrumentData3.getSourceInstruments() : null);
            if (paymentInstrumentItemAXYSYCVY != null) {
                PaymentData paymentData = paymentBaseClassPz7TsV.getPaymentData();
                double dDoubleValue = (paymentData == null || (amount = paymentData.getAmount()) == null) ? 0.0d : amount.doubleValue();
                Context context2 = getContext();
                if (context2 != null) {
                    UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
                    if (mY3jR.q1ORKN().loUCr(context2) || mY3jR.q1ORKN().yfybksym(context2)) {
                        z10 = true;
                    }
                }
                String strDUI84 = net.one97.paytm.moneytransfer.eas_revamp.usecase.postpaid.LNd998w.dUI84(paymentInstrumentItemAXYSYCVY, dDoubleValue, z10, null, null, 12, null);
                if (strDUI84 != null) {
                    extendedInfo.put("isPostPaidEnabled", strDUI84);
                }
            }
            if (ydWkWRd().xKNXp() && (instrumentData = paymentBaseClassPz7TsV.getInstrumentData()) != null && (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) != null && (metaDetails = selectedSenderInstrument.getMetaDetails()) != null && (bin = metaDetails.getBin()) != null) {
                extendedInfo.put("bin", bin);
            }
            if (ydWkWRd().adXMZ().mK94T()) {
                extendedInfo.put("instrumentSelectionLogic", "app_changed");
            } else if (ydWkWRd().adXMZ().qLLw0g()) {
                extendedInfo.put("instrumentSelectionLogic", "user_changed");
            } else {
                extendedInfo.put("instrumentSelectionLogic", "default");
            }
            extendedInfo.put("entryPoint", ydWkWRd().w3z30k());
            IntentPaymentModelClass intentPaymentModelClass = paymentBaseClassPz7TsV instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) paymentBaseClassPz7TsV : null;
            if (intentPaymentModelClass != null) {
                String referrer = intentPaymentModelClass.getReferrer();
                if (referrer != null) {
                    if (StringsKt.isBlank(referrer)) {
                        referrer = null;
                    }
                    if (referrer != null) {
                        extendedInfo.put("referrer", referrer);
                    }
                }
                String referrerName = intentPaymentModelClass.getReferrerName();
                if (referrerName != null) {
                    if (StringsKt.isBlank(referrerName)) {
                        referrerName = null;
                    }
                    if (referrerName != null) {
                        extendedInfo.put("referrerName", referrerName);
                    }
                }
            }
            if (!ydWkWRd().xKNXp()) {
                Pair pairFgJ48 = ydWkWRd().fgJ48();
                extendedInfo.put("hmsStateGreen", String.valueOf(((Number) pairFgJ48.getFirst()).intValue()));
                extendedInfo.put("hmsStateRed", String.valueOf(((Number) pairFgJ48.getSecond()).intValue()));
            }
            extendedInfo.put("bottomsheetDefaultState", ydWkWRd().adXMZ().eTQUrp() ? "open" : p497q7.SFMiYa.CLOSE_ACTION);
            InstrumentData instrumentData4 = paymentBaseClassPz7TsV.getInstrumentData();
            if (instrumentData4 != null && instrumentData4.getReceiverCustId() != null) {
                InstrumentData instrumentData5 = paymentBaseClassPz7TsV.getInstrumentData();
                extendedInfo.put("receiverCustId", instrumentData5 != null ? instrumentData5.getReceiverCustId() : null);
            }
            String strJZtQfzH = ydWkWRd().jZtQfzH();
            extendedInfo.put("isConvFeeApplied", (strJZtQfzH == null || StringsKt.isBlank(strJZtQfzH)) ? SDKConstants.FALSE : "true");
            String strSRtu3PUY = ydWkWRd().sRtu3PUY();
            if (strSRtu3PUY != null) {
                extendedInfo.put("taskSegment", strSRtu3PUY);
            }
            StringBuilder sb2 = new StringBuilder("3");
            if (net.one97.paytm.pluginupi.common.utils.ZnYtB8l.eszJ2B0a.oZ7qYn()) {
                sb2.append("_vpa_creation_consent_");
                p291jf.O5Z56VT6 o5z56vt6ZPJpxWz2 = ((kf.MY3jR.LNd998w) ydWkWRd().mdZSo().getValue()).zPJpxWz();
                sb2.append((o5z56vt6ZPJpxWz2 == null || !o5z56vt6ZPJpxWz2.osx7Pl0E() || (o5z56vt6ZPJpxWz = ((kf.MY3jR.LNd998w) ydWkWRd().mdZSo().getValue()).zPJpxWz()) == null || !o5z56vt6ZPJpxWz.zDWsfFRp()) ? PYiNAdIe.eszJ2B0a.t2UfVpR() : PYiNAdIe.eszJ2B0a.v09KCMQ());
                sb2.append("_");
                sb2.append((String) extendedInfo.get("shouldNudgeUserToOnboardOnOtherPsp"));
            }
            extendedInfo.put("easType", sb2.toString());
            String strVskcqLTQ = ydWkWRd().vskcqLTQ();
            if (strVskcqLTQ == null || StringsKt.isBlank(strVskcqLTQ)) {
                return;
            }
            if ((ydWkWRd().adXMZ().jAM6dcNA() == p199gf.VVpVRy.GENERIC || ydWkWRd().adXMZ().jAM6dcNA() == p199gf.VVpVRy.AMOUNT_BASED) && (listFUgw8K = ydWkWRd().fUgw8K()) != null) {
                List list = listFUgw8K;
                if ((list instanceof Collection) && list.isEmpty()) {
                    vVpVRyJAM6dcNA = ydWkWRd().adXMZ().jAM6dcNA();
                    if (vVpVRyJAM6dcNA != null) {
                        tag = vVpVRyJAM6dcNA.getValue();
                    }
                } else {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((SuggestedTagModel) it2.next()).getNote().equals(ydWkWRd().vskcqLTQ())) {
                            String value = p199gf.VVpVRy.SUGGESTED.getValue();
                            List listFUgw8K2 = ydWkWRd().fUgw8K();
                            if (listFUgw8K2 != null) {
                                Iterator it3 = listFUgw8K2.iterator();
                                do {
                                    if (!it3.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it3.next();
                                } while (!((SuggestedTagModel) next).getNote().equals(ydWkWRd().vskcqLTQ()));
                                SuggestedTagModel suggestedTagModel = (SuggestedTagModel) next;
                                if (suggestedTagModel != null) {
                                    tag = suggestedTagModel.getTag();
                                }
                            }
                            tag = value + "::" + tag;
                        }
                    }
                    vVpVRyJAM6dcNA = ydWkWRd().adXMZ().jAM6dcNA();
                    if (vVpVRyJAM6dcNA != null) {
                        tag = vVpVRyJAM6dcNA.getValue();
                    }
                }
            } else {
                vVpVRyJAM6dcNA = ydWkWRd().adXMZ().jAM6dcNA();
                if (vVpVRyJAM6dcNA != null) {
                    tag = vVpVRyJAM6dcNA.getValue();
                }
            }
            extendedInfo.put("txnNote", tag);
        }
    }

    public final void f5ULtAb() {
        Ao.RFQ3AA8 rfq3aa8 = new Ao.RFQ3AA8();
        Bundle bundle = new Bundle();
        bundle.putString("amount", ydWkWRd().p7HVIC());
        bundle.putBoolean("newIntentUi", true);
        rfq3aa8.setArguments(bundle);
        rfq3aa8.show(getChildFragmentManager(), rfq3aa8.getAi.protectt.app.security.attestation.RkpDetection.RKP_TAG java.lang.String());
        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
        if (lNd998wHmKWj3 != null) {
            lNd998wHmKWj3.aNB31q();
        }
    }

    @Override // net.one97.paytm.moneytransfer.eas.helper.Bv3FS
    public void fUgw8K() throws Throwable {
        s6YWl();
    }

    public final void fqMRXWn(String reason) {
        if (Jf.VI3TfJlk.ivfTYNl()) {
            Jf.VVpVRy vVpVRy = Jf.VVpVRy.eszJ2B0a;
            Jf.AAnYcst aAnYcstELbhX59K = vVpVRy.eLbhX59K();
            if (aAnYcstELbhX59K == null) {
                vVpVRy.aXYSYCVY();
                return;
            }
            Jf.Gyx10a.eszJ2B0a("Payment cancelled before post-payment screen (" + reason + ") — closing live updates.");
            aAnYcstELbhX59K.eImdmIyv(reason);
        }
    }

    public final void gQPRgpV(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (ydWkWRd().adXMZ().oyaOvpOs()) {
            return;
        }
        ydWkWRd().adXMZ().kOOHmYh(true);
        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
        if (lNd998wHmKWj3 != null) {
            lNd998wHmKWj3.yRhi0ouT(type);
        }
    }

    @Override // net.one97.paytm.moneytransfer.eas.helper.Bv3FS
    public void gSaZIdj() {
        gVPJ4("securityInfoArrowClicked");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00d1, code lost:
    
        if (r0.equals(net.one97.storefront.client.internal.SFContainerImpl.REFRESH_TAG) == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00db, code lost:
    
        if (r0.equals("retry") == false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00df, code lost:
    
        yx4qN1St();
        r0 = hmKWj3();
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e6, code lost:
    
        if (r0 == null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e8, code lost:
    
        r2 = r6.getAction();
        r6 = r6.getText();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f0, code lost:
    
        if (r6 != null) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f3, code lost:
    
        r1 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f4, code lost:
    
        r0.asrpyB(r5, r2, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f7, code lost:
    
        ydWkWRd().iAHTCl(true, true);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void gqSXcI(java.lang.String r5, net.one97.paytm.moneytransfer.eas.model.bottomsheet.AlertBottomSheetButton r6) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas_revamp.ui.EasComposeFragment.gqSXcI(java.lang.String, net.one97.paytm.moneytransfer.eas.model.bottomsheet.AlertBottomSheetButton):void");
    }

    public final void h0P4LE(Bundle data) {
        net.one97.paytm.moneytransfer.intent.Lx1jI lx1jI = new net.one97.paytm.moneytransfer.intent.Lx1jI();
        if (data != null) {
            PaymentBaseClass paymentBaseClassPz7TsV = ydWkWRd().pz7TsV();
            IntentPaymentModelClass intentPaymentModelClass = paymentBaseClassPz7TsV instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) paymentBaseClassPz7TsV : null;
            data.putParcelable("uri", intentPaymentModelClass != null ? intentPaymentModelClass.pwNLHN6() : null);
        }
        if (data != null) {
            data.putBoolean("doPayment", true);
        }
        if (data != null) {
            data.putBoolean("newIntentUI", true);
        }
        if (data != null) {
            PaymentBaseClass paymentBaseClassPz7TsV2 = ydWkWRd().pz7TsV();
            IntentPaymentModelClass intentPaymentModelClass2 = paymentBaseClassPz7TsV2 instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) paymentBaseClassPz7TsV2 : null;
            data.putString(SDKConstants.KEY_UTM_SOURCE, intentPaymentModelClass2 != null ? intentPaymentModelClass2.getNet.one97.paytm.nativesdk.Constants.SDKConstants.KEY_UTM_SOURCE_MANDATE java.lang.String() : null);
        }
        lx1jI.setArguments(data);
        lx1jI.show(getChildFragmentManager(), lx1jI.getTAG());
        ydWkWRd().ueK9oLv(p322kf.MY3jR.AbstractC1491MY3jR.AAnYcst.eszJ2B0a);
    }

    public final void hTBFqFPh(Window window) {
        WindowInsetsController insetsController;
        View decorView = window.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-2));
        if (Build.VERSION.SDK_INT < 30 || (insetsController = window.getInsetsController()) == null) {
            return;
        }
        insetsController.setSystemBarsAppearance(0, 4);
    }

    public final String hYBrF(String url, String urlFromCombinationOrChat, String vpa, String mcc) {
        if (url.equals(urlFromCombinationOrChat)) {
            return "pictureLogo";
        }
        if (vpa == null || !StringsKt.contains$default((CharSequence) url, (CharSequence) vpa, false, 2, (Object) null)) {
            return (mcc == null || !StringsKt.contains$default((CharSequence) url, (CharSequence) mcc, false, 2, (Object) null)) ? PYiNAdIe.eszJ2B0a.ooeq5BJc() : "mcc";
        }
        return "vpa";
    }

    public final boolean hjl7J() {
        FragmentActivity activity;
        if (ydWkWRd().fhDfH()) {
            return false;
        }
        PaymentBaseClass paymentBaseClassPz7TsV = ydWkWRd().pz7TsV();
        CollectPaymentModelClass collectPaymentModelClass = paymentBaseClassPz7TsV instanceof CollectPaymentModelClass ? (CollectPaymentModelClass) paymentBaseClassPz7TsV : null;
        if ((collectPaymentModelClass != null ? Intrinsics.areEqual(collectPaymentModelClass.getIsMandateAFA(), Boolean.TRUE) : false) || (activity = getActivity()) == null) {
            return false;
        }
        return net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.isSuccessScreenRevampFeatureApplicable(activity);
    }

    public final p138ef.LNd998w hmKWj3() {
        String strCD2sVQK;
        Intent intent;
        FragmentActivity activity = getActivity();
        DeepLinkData deepLinkData = (activity == null || (intent = activity.getIntent()) == null) ? null : (DeepLinkData) intent.getParcelableExtra("EXTRA_DEEP_LINK_DATA");
        if (ydWkWRd().getAnalytics() == null) {
            p751yo.LNd998w tracker = ydWkWRd().pz7TsV().getTracker();
            if (tracker == null || (strCD2sVQK = tracker.getCategory()) == null) {
                strCD2sVQK = ydWkWRd().cD2sVQK(ydWkWRd().pz7TsV(), deepLinkData);
            }
            ydWkWRd().tsE7SX(strCD2sVQK, ydWkWRd().d1Kf5(), "TPAP_MONEYTRANSFER", "");
            p751yo.LNd998w tracker2 = ydWkWRd().pz7TsV().getTracker();
            if (tracker2 != null) {
                tracker2.setCategory(strCD2sVQK);
            }
        }
        return ydWkWRd().getAnalytics();
    }

    public final void i73tA(boolean showWithoutReEnter, PaymentInstrumentItem instrument) {
        if (isAdded()) {
            net.one97.paytm.upi.common.util.Bv3FS.Companion companion = net.one97.paytm.upi.common.util.Bv3FS.INSTANCE;
            VVpVRy vVpVRy = new VVpVRy(instrument);
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            companion.eszJ2B0a(vVpVRy, childFragmentManager, showWithoutReEnter);
        }
    }

    public final void ilErYR() {
        FragmentActivity fragmentActivityNXpFZpm = nXpFZpm();
        if (fragmentActivityNXpFZpm != null) {
            o5jRF();
            ydWkWRd().tsmgBj0M((PaytmActivity) fragmentActivityNXpFZpm, this.deviceIntegrityObserver);
        }
    }

    @Override // net.one97.paytm.moneytransfer.eas.helper.Bv3FS
    public void iqeJCB() {
        gVPJ4("proceedClicked");
    }

    @Override // net.one97.paytm.moneytransfer.eas.helper.Bv3FS
    public void j22Ow9vN(boolean isVerified) {
        gVPJ4("verifiedNameTickClicked(isVerified=" + isVerified + ")");
    }

    @Override // net.one97.paytm.moneytransfer.eas.helper.Bv3FS
    public void jLPNJQ() {
        gVPJ4("payClicked");
    }

    public final void k3ZBqHt3(String loadedUrl) {
        PaymentBaseClass paymentBaseClassPz7TsV = ydWkWRd().pz7TsV();
        InstrumentData instrumentData = paymentBaseClassPz7TsV.getInstrumentData();
        String receiverVPA = instrumentData != null ? instrumentData.getReceiverVPA() : null;
        PaymentData paymentData = paymentBaseClassPz7TsV.getPaymentData();
        String mcc = paymentData != null ? paymentData.getMcc() : null;
        ReceiverData receiverData = paymentBaseClassPz7TsV.getReceiverData();
        String strHYBrF = hYBrF(loadedUrl, receiverData != null ? receiverData.getImageURL() : null, receiverVPA, mcc);
        p138ef.LNd998w analytics = ydWkWRd().getAnalytics();
        if (analytics != null) {
            analytics.akPTh9t(strHYBrF);
        }
    }

    public final void l9JoL(PaymentInstrumentItem instrumentItem, Function1 actionAfterBalanceFetched) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new LNd998w(instrumentItem, actionAfterBalanceFetched, instrumentItem, null), 3, null);
    }

    public final String lJbmTkk() {
        String strHOK23P5 = net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.hOK23P5(UpiGTMLoader.pv6OM().eszJ2B0a());
        if (strHOK23P5 == null) {
            strHOK23P5 = "";
        }
        String string = getString(net.one97.paytm.moneytransfer.XR9Xco.mt_bio_activation_badge_text, strHOK23P5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void loOdI() {
        PaymentInstrumentItem selectedSenderInstrument;
        BalanceData balanceData;
        PaymentBaseClass paymentBaseClassPz7TsV = ydWkWRd().pz7TsV();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InstrumentData instrumentData = paymentBaseClassPz7TsV.getInstrumentData();
        objectRef.element = (instrumentData == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null || (balanceData = selectedSenderInstrument.getBalanceData()) == null) ? 0 : balanceData.getTotalBalance();
        ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(viewLifecycleOwner), kotlinx.coroutines.Q5YIo.aXYSYCVY(), null, new JmXmcSi(objectRef, paymentBaseClassPz7TsV, null), 2, null);
    }

    public final boolean m4NIP() {
        return ((Boolean) this.is3DotsMenuEnabled.getValue()).booleanValue();
    }

    public final void mCGnzV2j(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum errorUPI, PaymentInstrumentItem instrument) {
        Intrinsics.checkNotNullParameter(errorUPI, "errorUPI");
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        if (errorUPI == UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN) {
            i73tA(false, instrument);
            return;
        }
        if (errorUPI == UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN_TOO_MANY_TIMES) {
            i73tA(true, instrument);
            return;
        }
        if (errorUPI == UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.CL_DEVICE_ERR0R) {
            ydWkWRd().ueK9oLv(new p322kf.MY3jR.AbstractC1491MY3jR.SFMiYa(new PreSelectionAlertUiModel("ERROR", getString(net.one97.paytm.moneytransfer.XR9Xco.mt_npci_device_check_message), getString(net.one97.paytm.moneytransfer.XR9Xco.mt_npci_device_check_action), CollectionsKt.listOf(new AlertBottomSheetButton(getString(net.one97.paytm.moneytransfer.XR9Xco.ok_got_it), "template_blue", "dismiss_and_pop", null, null, 24, null)), null, null, false, "CL_DEVICE_CHECK", null, false, null, null, 3920, null)));
            return;
        }
        if (errorUPI != UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.NO_NETWORK) {
            net.one97.paytm.pluginupi.common.utils.ZTkvew3.m7KrVcu(getActivity(), errorUPI);
            return;
        }
        if (nXpFZpm() != null) {
            qYChtxHu(this, PYiNAdIe.eszJ2B0a.b7yPF(), getString(net.one97.paytm.moneytransfer.XR9Xco.mt_no_network_title), getString(net.one97.paytm.moneytransfer.XR9Xco.mt_no_network_desc), true, getString(net.one97.paytm.moneytransfer.XR9Xco.f3944ok), null, "dismiss", null, "dismiss", Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, null);
        }
        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
        if (lNd998wHmKWj3 != null) {
            PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
            lNd998wHmKWj3.q1ORKN(pYiNAdIe.rnzNQ(), pYiNAdIe.cCVAmHv(), pYiNAdIe.vtyN1(), getString(net.one97.paytm.moneytransfer.XR9Xco.mt_no_network_desc), pYiNAdIe.b7yPF());
        }
    }

    public final void mJ8rD82V() {
        String paymentItemIdentifier;
        InstrumentData instrumentData = ydWkWRd().pz7TsV().getInstrumentData();
        Boolean boolValueOf = null;
        PaymentInstrumentItem selectedSenderInstrument = instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null;
        if (selectedSenderInstrument != null && (paymentItemIdentifier = selectedSenderInstrument.getPaymentItemIdentifier()) != null) {
            boolValueOf = Boolean.valueOf(yCg4C59z().vY04b(paymentItemIdentifier));
        }
        Objects.toString(selectedSenderInstrument);
        ydWkWRd().uvpAZ(Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
    }

    @Override // net.one97.paytm.moneytransfer.eas.helper.Bv3FS
    public void mtvoSHYx() {
        gVPJ4("securityHeaderClicked");
    }

    public final FragmentActivity nXpFZpm() {
        try {
            return requireActivity();
        } catch (Exception unused) {
            return null;
        }
    }

    public final void nixfT0() {
        getChildFragmentManager().ueK9oLv("alertBottomSheetResultApi", getViewLifecycleOwner(), new androidx.fragment.app.RNKsLmd() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.JmXmcSi
            @Override // androidx.fragment.app.RNKsLmd
            public final void eszJ2B0a(String str, Bundle bundle) throws Throwable {
                EasComposeFragment.zqnm7T(this.eszJ2B0a, str, bundle);
            }
        });
    }

    public final void o5jRF() {
        String txnId;
        Context context;
        if (!Jf.VI3TfJlk.ivfTYNl()) {
            PaymentBaseClass paymentBaseClassPz7TsV = ydWkWRd().pz7TsV();
            PaymentData paymentData = paymentBaseClassPz7TsV.getPaymentData();
            String txnId2 = paymentData != null ? paymentData.getTxnId() : null;
            p751yo.LNd998w tracker = paymentBaseClassPz7TsV.getTracker();
            Jf.UjGBKKw.zDWsfFRp(txnId2, false, 0L, tracker != null ? tracker.getCategory() : null, 4, null);
            return;
        }
        PaymentBaseClass paymentBaseClassPz7TsV2 = ydWkWRd().pz7TsV();
        PaymentData paymentData2 = paymentBaseClassPz7TsV2.getPaymentData();
        if (paymentData2 == null || (txnId = paymentData2.getTxnId()) == null || (context = getContext()) == null) {
            return;
        }
        Jf.AAnYcst aAnYcstOsx7Pl0E = Jf.VI3TfJlk.osx7Pl0E();
        Jf.Gyx10a.aXYSYCVY(txnId, "Pay tapped — preparing live payment updates for post-payment screen.");
        String strP7HVIC = ydWkWRd().p7HVIC();
        if (StringsKt.isBlank(strP7HVIC)) {
            strP7HVIC = null;
        }
        if (strP7HVIC == null) {
            PaymentData paymentData3 = paymentBaseClassPz7TsV2.getPaymentData();
            strP7HVIC = paymentData3 != null ? paymentData3.getAmountInString() : null;
        }
        aAnYcstOsx7Pl0E.q1ORKN(context, txnId, new Jf.AXWzg4r(p497q7.Lx1jI.gOqrBax(strP7HVIC), true, hjl7J(), UpiGTMLoader.pv6OM().gmzPK(), UpiGTMLoader.pv6OM().pdXyh7Bq()));
        p751yo.LNd998w tracker2 = paymentBaseClassPz7TsV2.getTracker();
        aAnYcstOsx7Pl0E.eTQUrp(txnId, tracker2 != null ? tracker2.getCategory() : null);
        Jf.VVpVRy.eszJ2B0a.eszJ2B0a(aAnYcstOsx7Pl0E);
    }

    public final void oUtADv(net.one97.paytm.pluginupi.common.network.N1vNRFSd error) {
        String alertMessage;
        String alertTitle = error.getAlertTitle();
        if (alertTitle == null || alertTitle.length() == 0 || (alertMessage = error.getAlertMessage()) == null || alertMessage.length() == 0 || !fXhhr6w()) {
            return;
        }
        net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR mY3jR = error.getmRetryActions();
        net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR mY3jR2 = net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.RETRY;
        String string = mY3jR == mY3jR2 ? getString(net.one97.paytm.moneytransfer.XR9Xco.retry) : getString(net.one97.paytm.moneytransfer.XR9Xco.f3944ok);
        Intrinsics.checkNotNull(string);
        if (error.getmRetryActions() != mY3jR2) {
            PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
            qYChtxHu(this, pYiNAdIe.nnZwW(), error.getAlertTitle(), error.getAlertMessage(), true, string, null, error.getmRetryActions() == net.one97.paytm.pluginupi.common.network.Lx1jI.MY3jR.FINISH ? "dismiss_and_pop" : "dismiss", null, "dismiss_and_pop", Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, null);
            p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
            if (lNd998wHmKWj3 != null) {
                lNd998wHmKWj3.q1ORKN(pYiNAdIe.jAcTr(), pYiNAdIe.yO9p7V(), pYiNAdIe.zKbXgfx(), error.getAlertMessage(), pYiNAdIe.nnZwW());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [T, java.util.HashMap] */
    public final void oc8Tbfa(UpiProfileEventFluxModel model) {
        String strVf9EUwQM;
        yhHcx("onProfileDataEvent() called");
        ProfileState profileState = model.getProfileState();
        boolean z10 = profileState instanceof ProfileState.MPinSet;
        boolean z11 = profileState instanceof ProfileState.MPinChange;
        final String accRefId = model.getAccRefId();
        ProfileState.BankAccountAdded bankAccountAdded = profileState instanceof ProfileState.BankAccountAdded ? (ProfileState.BankAccountAdded) profileState : null;
        ProfileState.UpiCreditCardAdded upiCreditCardAdded = profileState instanceof ProfileState.UpiCreditCardAdded ? (ProfileState.UpiCreditCardAdded) profileState : null;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new HashMap();
        final Gson gsonCreate = new GsonBuilder().setObjectToNumberStrategy(ToNumberPolicy.LONG_OR_DOUBLE).create();
        yhHcx("ProfileState : " + profileState + " \n| isMpinSetFlow : " + z10 + " \n| isMPinChange : " + z11 + " \n| accRefId : " + accRefId + " \n| isBankAccountAdded : " + (bankAccountAdded != null ? Boolean.valueOf(bankAccountAdded.getValue()) : null) + ")");
        if ((!z10 && !z11) || accRefId.length() <= 0) {
            if (bankAccountAdded != null) {
                p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
                if (lNd998wHmKWj3 != null) {
                    if (bankAccountAdded.getValue()) {
                        EasComposeVM.csdTuPIG(ydWkWRd(), true, false, 2, null);
                        strVf9EUwQM = PYiNAdIe.eszJ2B0a.tgls5xml();
                    } else {
                        strVf9EUwQM = PYiNAdIe.eszJ2B0a.vf9EUwQM();
                    }
                    lNd998wHmKWj3.uTIfLNK0(strVf9EUwQM);
                    return;
                }
                return;
            }
            if (upiCreditCardAdded != null) {
                if (!upiCreditCardAdded.getValue()) {
                    p138ef.LNd998w lNd998wHmKWj4 = hmKWj3();
                    if (lNd998wHmKWj4 != null) {
                        lNd998wHmKWj4.ceTXybVl(PYiNAdIe.eszJ2B0a.vf9EUwQM());
                        return;
                    }
                    return;
                }
                EasComposeVM.csdTuPIG(ydWkWRd(), true, false, 2, null);
                p138ef.LNd998w lNd998wHmKWj5 = hmKWj3();
                if (lNd998wHmKWj5 != null) {
                    lNd998wHmKWj5.ceTXybVl(PYiNAdIe.eszJ2B0a.tgls5xml());
                    return;
                }
                return;
            }
            return;
        }
        FragmentActivity fragmentActivityNXpFZpm = nXpFZpm();
        if (fragmentActivityNXpFZpm != null) {
            C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
            Context applicationContext = fragmentActivityNXpFZpm.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            final C6.AAnYcst aAnYcstOsx7Pl0E = mY3jR.osx7Pl0E(applicationContext, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER);
            if (aAnYcstOsx7Pl0E.dUI84("reset_mpin_timestamp_map", false)) {
                String strSMxPLer = C6.AAnYcst.sMxPLer(aAnYcstOsx7Pl0E, "reset_mpin_timestamp_map", "", false, 4, null);
                if (strSMxPLer == null || strSMxPLer.length() == 0) {
                    yhHcx("prefMap is empty");
                } else {
                    try {
                        Object objFromJson = gsonCreate.fromJson(strSMxPLer, new TypeToken<HashMap<String, Long>>() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.EasComposeFragment$onProfileDataEvent$1$type$1
                        }.getType());
                        T t10 = objFromJson instanceof HashMap ? (HashMap) objFromJson : 0;
                        yhHcx("casted map from pref : " + t10);
                        if (t10 != 0) {
                            objectRef.element = t10;
                        }
                    } catch (Exception e10) {
                        yhHcx("exception while parsing map from pref : " + e10.getMessage());
                    }
                }
            }
            net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.yxejkub(fragmentActivityNXpFZpm, accRefId, new net.one97.paytm.pluginupi.AAnYcst("EAS", "ResetPinEvent", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value, "", null, null, 48, null), new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.VVpVRy
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EasComposeFragment.aDOYv(this.njNibPNp, accRefId, objectRef, aAnYcstOsx7Pl0E, gsonCreate, (net.one97.paytm.pluginupi.common.utils.GMtmhHQ) obj);
                }
            });
        }
    }

    public final void ofGNXQ6U() {
        FragmentActivity fragmentActivityNXpFZpm;
        if (nXpFZpm() == null || (fragmentActivityNXpFZpm = nXpFZpm()) == null || fragmentActivityNXpFZpm.isFinishing() || !isAdded() || isStateSaved() || this.securityPopup != null) {
            return;
        }
        this.securityPopup = new net.one97.paytm.upi.onboarding.registration.view.MY3jR();
        Bundle bundle = new Bundle();
        bundle.putBoolean("IS_FROM_COLLECT", true);
        InstrumentData instrumentData = ydWkWRd().pz7TsV().getInstrumentData();
        net.one97.paytm.upi.onboarding.registration.view.MY3jR mY3jR = null;
        bundle.putString("collect_vpa", instrumentData != null ? instrumentData.getReceiverVPA() : null);
        net.one97.paytm.upi.onboarding.registration.view.MY3jR mY3jR2 = this.securityPopup;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("securityPopup");
            mY3jR2 = null;
        }
        mY3jR2.setArguments(bundle);
        net.one97.paytm.upi.onboarding.registration.view.MY3jR mY3jR3 = this.securityPopup;
        if (mY3jR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("securityPopup");
            mY3jR3 = null;
        }
        mY3jR3.zECWbFJ(new Bv3FS());
        ydWkWRd().pWVfDNv(true);
        net.one97.paytm.upi.onboarding.registration.view.MY3jR mY3jR4 = this.securityPopup;
        if (mY3jR4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("securityPopup");
        } else {
            mY3jR = mY3jR4;
        }
        mY3jR.show(getChildFragmentManager(), "CollectSecurity");
        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
        if (lNd998wHmKWj3 != null) {
            PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
            lNd998wHmKWj3.q1ORKN(pYiNAdIe.xh6K3PZz(), pYiNAdIe.cCVAmHv(), pYiNAdIe.vtyN1(), null, pYiNAdIe.frLjyfw());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws Throwable {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3) {
            if (resultCode == -1) {
                p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
                if (lNd998wHmKWj3 != null) {
                    lNd998wHmKWj3.oqgjooY(PYiNAdIe.eszJ2B0a.tgls5xml());
                }
                EasComposeVM.csdTuPIG(ydWkWRd(), true, false, 2, null);
                return;
            }
            p138ef.LNd998w lNd998wHmKWj4 = hmKWj3();
            if (lNd998wHmKWj4 != null) {
                lNd998wHmKWj4.oqgjooY(PYiNAdIe.eszJ2B0a.vf9EUwQM());
            }
            b4SuACK();
            return;
        }
        if (requestCode != 1701) {
            if (requestCode != 2026) {
                return;
            }
            if (resultCode == -1) {
                bdisc7a(null, null, null);
                return;
            } else {
                ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
                return;
            }
        }
        if (resultCode == 0) {
            p138ef.LNd998w lNd998wHmKWj5 = hmKWj3();
            if (lNd998wHmKWj5 != null) {
                lNd998wHmKWj5.ydGaB1bU(false, ydWkWRd().adXMZ().bsO5Vo());
                return;
            }
            return;
        }
        String stringExtra = data != null ? data.getStringExtra("passcode") : null;
        boolean z10 = stringExtra != null;
        p138ef.LNd998w lNd998wHmKWj6 = hmKWj3();
        if (lNd998wHmKWj6 != null) {
            lNd998wHmKWj6.ydGaB1bU(z10, ydWkWRd().adXMZ().bsO5Vo());
        }
        if (stringExtra != null) {
            HashMap hawkeyeMap = ydWkWRd().getHawkeyeMap();
            String strP7HVIC = ydWkWRd().p7HVIC();
            String strI2VlO = ydWkWRd().i2VlO();
            String strIoVdxLDA = ydWkWRd().ioVdxLDA();
            PaymentData paymentData = ydWkWRd().pz7TsV().getPaymentData();
            String txnId = paymentData != null ? paymentData.getTxnId() : null;
            net.one97.paytm.pluginupi.common.utils.ZnYtB8l znYtB8l = net.one97.paytm.pluginupi.common.utils.ZnYtB8l.eszJ2B0a;
            hawkeyeMap.put("eMpinSuccess", "Entered_Amount : " + strP7HVIC + " , Bundle_Amount : " + strI2VlO + " , Converted_Amount : " + strIoVdxLDA + " , TxnId : " + txnId + " method wallet , DebDatToLog : " + znYtB8l.eLbhX59K() + ", DebCheckbox : " + znYtB8l.eLbhX59K());
            waq9tYt(null, null, stringExtra, true, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Je.LNd998w.aXYSYCVY().eszJ2B0a(this);
        Je.LNd998w.aXYSYCVY().aXYSYCVY().create().eszJ2B0a(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Window window;
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
            Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
            Uc.AAnYcst.qLLw0g(activity, boolAkPTh9t.booleanValue());
            Context context = getContext();
            if (context != null) {
                int iEszJ2B0a = Yc.XbU7b.eszJ2B0a.eszJ2B0a(context, net.one97.paytm.moneytransfer.U080F.surface1, fc6oya3h.RFQ3AA8.eLbhX59K(context, net.one97.paytm.moneytransfer.VI3TfJlk.white));
                activity.getWindow().setStatusBarColor(iEszJ2B0a);
                activity.getWindow().setNavigationBarColor(iEszJ2B0a);
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 != null && (window = activity2.getWindow()) != null) {
                androidx.core.view.ZIAa4n.eLbhX59K(window, false);
                PxxW8Q1 pxxW8Q1AXYSYCVY = androidx.core.view.ZIAa4n.aXYSYCVY(window, window.getDecorView());
                Intrinsics.checkNotNullExpressionValue(pxxW8Q1AXYSYCVY, "getInsetsController(...)");
                pxxW8Q1AXYSYCVY.zDWsfFRp(!p497q7.LNd998w.akPTh9t().booleanValue());
                pxxW8Q1AXYSYCVY.ivfTYNl(!p497q7.LNd998w.akPTh9t().booleanValue());
            }
            UpiUtilsKT.zDWsfFRp(getActivity(), "mt_enter_amount");
        }
        SvaBAkIt.aXYSYCVY.eLbhX59K().uTIfLNK0(cf.MY3jR.AAnYcst.START_EAS_MEASURE, "", "EASCompose");
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(activity3);
        }
        this.setMpinResult = registerForActivityResult(new bvyou.JQAVH(), new by9d0b1.MY3jR() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.VI3TfJlk
            @Override // by9d0b1.MY3jR
            public final void eszJ2B0a(Object obj) {
                EasComposeFragment.fHcjTPEy(this.eszJ2B0a, (ActivityResult) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        yhHcx("onCreateView - \u007f" + System.currentTimeMillis());
        View viewInflate = inflater.inflate(net.one97.paytm.moneytransfer.AXWzg4r.eas_compose_fragment, container, false);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Window window;
        super.onDestroyView();
        Context context = getContext();
        if (context != null) {
            net.one97.paytm.pluginupi.common.utils.ZnYtB8l znYtB8l = net.one97.paytm.pluginupi.common.utils.ZnYtB8l.eszJ2B0a;
            p291jf.O5Z56VT6 o5z56vt6ZPJpxWz = ((kf.MY3jR.LNd998w) ydWkWRd().mdZSo().getValue()).zPJpxWz();
            boolean z10 = false;
            if (o5z56vt6ZPJpxWz != null && o5z56vt6ZPJpxWz.zDWsfFRp()) {
                z10 = true;
            }
            znYtB8l.rjljd6i(context, z10);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            androidx.core.view.ZIAa4n.eLbhX59K(window, true);
        }
        IDClkQ0 iDClkQ0 = this.eventSubscriberJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        ydWkWRd().gQqCm();
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            PCRepository.eszJ2B0a.zPJpxWz(activity2, "combination_api");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        final Window window;
        super.onResume();
        net.one97.paytm.moneytransfer.eas.helper.HicDZW hicDZW = net.one97.paytm.moneytransfer.eas.helper.HicDZW.eszJ2B0a;
        if (hicDZW.ivfTYNl() > 0 && hicDZW.dUI84() == 0) {
            hicDZW.mK94T(System.currentTimeMillis());
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && Je.LNd998w.dUI84(ydWkWRd().pz7TsV())) {
            window.getDecorView().post(new Runnable() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.U080F
                @Override // java.lang.Runnable
                public final void run() {
                    EasComposeFragment.uwVTjyq(this.njNibPNp, window);
                }
            });
        }
        SvaBAkIt.aXYSYCVY.eLbhX59K().uTIfLNK0(cf.MY3jR.AAnYcst.EAS_SETTLE, ydWkWRd().njNibPNp(), "EASCompose");
        if (!(ydWkWRd().pz7TsV() instanceof ScanPaymentModelClass) || ydWkWRd().adXMZ().uTIfLNK0()) {
            return;
        }
        ydWkWRd().adXMZ().sVizei(true);
        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
        if (lNd998wHmKWj3 != null) {
            lNd998wHmKWj3.gOqrBax(ydWkWRd().pz7TsV());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        ydWkWRd().vOPeUOp(net.one97.paytm.moneytransfer.eas_revamp.autoclick.MY3jR.LIFECYCLE_STOPPED);
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.binding = EasComposeFragmentBinding.bind(view);
        Bundle arguments = getArguments();
        PaymentBaseClass paymentBaseClass = arguments != null ? (PaymentBaseClass) arguments.getParcelable(PaymentBaseClass.class.getSimpleName()) : null;
        if (paymentBaseClass == null) {
            paymentBaseClass = null;
        }
        if (paymentBaseClass != null) {
            ydWkWRd().l7N8t(paymentBaseClass);
        }
        yuVF0a();
        EasComposeVM easComposeVMYdWkWRd = ydWkWRd();
        FragmentActivity activity = getActivity();
        easComposeVMYdWkWRd.aunfN(paymentBaseClass, (activity == null || (intent = activity.getIntent()) == null) ? null : (DeepLinkData) intent.getParcelableExtra("EXTRA_DEEP_LINK_DATA"));
        if (paymentBaseClass == null) {
            return;
        }
        EasComposeVM easComposeVMYdWkWRd2 = ydWkWRd();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        easComposeVMYdWkWRd2.rNBr2J6(new net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.HicDZW(fragmentActivityRequireActivity, ydWkWRd().pLwVUFgf(), androidx.lifecycle.CuakH3s9.eszJ2B0a(ydWkWRd())));
        vxViW();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new GU39Hcg(null), 3, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new HicDZW(null), 3, null);
        Je.VVpVRy unifiedDialogLiveData = ydWkWRd().getUnifiedDialogLiveData();
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        unifiedDialogLiveData.observe(viewLifecycleOwner, new Lx1jI(new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.Gyx10a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EasComposeFragment.odQfI1(this.njNibPNp, (PreSelectionAlertUiModel) obj);
            }
        }));
        ydWkWRd().getMpinARQCData().observe(getViewLifecycleOwner(), new androidx.lifecycle.RNKsLmd() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.NUIvmoc
            @Override // androidx.lifecycle.RNKsLmd
            public final void onChanged(Object obj) throws Throwable {
                EasComposeFragment.uQYm2Wum(this.njNibPNp, view, (Ge.MY3jR) obj);
            }
        });
        if (savedInstanceState != null) {
            UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
            if (mY3jR.q1ORKN().aYNvW()) {
                EasComposeVM easComposeVMYdWkWRd3 = ydWkWRd();
                PaymentData paymentData = ydWkWRd().pz7TsV().getPaymentData();
                EasComposeVM.s7zrvy2V(easComposeVMYdWkWRd3, "Process_kill_handling_tag", "EAS recreated with savedInstanceState:: TxnId=" + (paymentData != null ? paymentData.getTxnId() : null), null, null, null, null, null, null, 252, null);
                p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
                if (lNd998wHmKWj3 != null) {
                    lNd998wHmKWj3.ax4dV();
                }
                if (getContext() != null) {
                    net.one97.paytm.pluginupi.common.utils.ECK8f eCK8f = net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a;
                    Context contextRequireContext = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    if (eCK8f.zDWsfFRp(contextRequireContext, mY3jR.q1ORKN().hob1ko()) && ydWkWRd().nhkrxQ()) {
                        EasComposeVM.s7zrvy2V(ydWkWRd(), "Process_kill_handling_tag", "EAS finishing due to incomplete data after process kill", null, null, null, null, null, null, 252, null);
                        FragmentActivity activity2 = getActivity();
                        if (activity2 != null) {
                            activity2.finish();
                            return;
                        }
                        return;
                    }
                }
                ydWkWRd().zJbzlQN();
            }
        }
        EasComposeVM easComposeVMYdWkWRd4 = ydWkWRd();
        androidx.lifecycle.RkdvoZ viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        easComposeVMYdWkWRd4.fhuc3(viewLifecycleOwner2);
        ydWkWRd().sgsBv();
        nixfT0();
        r3XKhbvb();
        qxaeMne0();
        net.one97.paytm.upi.transaction.mandate.utils.JQAVH mtBackPressedEvent = SvaBAkIt.aXYSYCVY.eLbhX59K().getMtBackPressedEvent();
        androidx.lifecycle.RkdvoZ viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        mtBackPressedEvent.observe(viewLifecycleOwner3, new Lx1jI(new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.O5Z56VT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EasComposeFragment.pkC1aPfm(this.njNibPNp, (Pair) obj);
            }
        }));
        Context context = getContext();
        if (context != null && net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, "token_integrity")) {
            StandardIntegrity.Companion companion = StandardIntegrity.eszJ2B0a;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            companion.getInstance(contextRequireContext2).aXYSYCVY(P5.MY3jR.TRANSACTION);
        }
        ot8ywK();
        net.one97.paytm.pluginupi.common.utils.filedownload.JQAVH.eszJ2B0a.uTIfLNK0(getContext());
    }

    public final void ot8ywK() {
        try {
            p539rk.W7Cnq5 w7Cnq5RJCQt16 = p539rk.W7Cnq5.rJCQt16(getContext(), new XbU7b());
            if (w7Cnq5RJCQt16.mK94T()) {
                return;
            }
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 rfq3aa8ELbhX59K = SvaBAkIt.aXYSYCVY.eLbhX59K();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            net.one97.paytm.moneytransfer.base.helper.RFQ3AA8.MY3jR.aXYSYCVY(rfq3aa8ELbhX59K, contextRequireContext, "Initializing CL", "EASMpin", "clservice", null, 16, null);
            w7Cnq5RJCQt16.sMxPLer();
        } catch (Exception e10) {
            yhHcx("initCLService exception: " + e10.getMessage());
        }
    }

    public final void pI1P8L2(kf.MY3jR.N1vNRFSd state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state instanceof kf.MY3jR.N1vNRFSd.C1493MY3jR) {
            kf.MY3jR.N1vNRFSd.C1493MY3jR c1493MY3jR = (kf.MY3jR.N1vNRFSd.C1493MY3jR) state;
            c1493MY3jR.aXYSYCVY();
            c1493MY3jR.eszJ2B0a();
            k3ZBqHt3(c1493MY3jR.eszJ2B0a());
            ydWkWRd().adXMZ().jNLC3lHE(PassbookAppUtils.TYPE_URL);
            return;
        }
        if (!(state instanceof kf.MY3jR.N1vNRFSd.AAnYcst)) {
            throw new NoWhenBranchMatchedException();
        }
        kf.MY3jR.N1vNRFSd.AAnYcst aAnYcst = (kf.MY3jR.N1vNRFSd.AAnYcst) state;
        aAnYcst.aXYSYCVY();
        aAnYcst.eszJ2B0a();
        aAnYcst.eLbhX59K();
        ydWkWRd().vjNfR5j(aAnYcst.eszJ2B0a(), aAnYcst.eLbhX59K());
        ydWkWRd().adXMZ().jNLC3lHE("INITIALS");
    }

    @Override // Ao.MY3jR
    public void pShAnnp() {
        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
        if (lNd998wHmKWj3 != null) {
            lNd998wHmKWj3.mTWLV(false);
        }
    }

    @Override // net.one97.paytm.moneytransfer.eas.helper.Bv3FS
    /* JADX INFO: renamed from: qg4zObi, reason: from getter */
    public androidx.lifecycle.AfGFIA getLegacyConsentCBLiveData() {
        return this.legacyConsentCBLiveData;
    }

    public final Ue.AAnYcst qi41xwp() {
        Ue.AAnYcst aAnYcst = this.mtViewModelFactory;
        if (aAnYcst != null) {
            return aAnYcst;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mtViewModelFactory");
        return null;
    }

    public final void qxaeMne0() {
        EasComposeFragmentBinding easComposeFragmentBinding;
        FrameLayout frameLayout;
        if (!m4NIP() || (easComposeFragmentBinding = this.binding) == null || (frameLayout = easComposeFragmentBinding.bannerFragmentContainer) == null) {
            return;
        }
        String strDalcauvV = UhFXwfhx.pOWyalWZ.q1ORKN().dalcauvV();
        this.sfFragment = new net.one97.paytm.moneytransfer.toself.view.MY3jR();
        Bundle bundle = new Bundle();
        bundle.putString("deeplink", "paytmmp://sflandingslider?url=" + strDalcauvV);
        SFBaseFragment sFBaseFragment = this.sfFragment;
        if (sFBaseFragment != null) {
            sFBaseFragment.setArguments(bundle);
        }
        Je.GU39Hcg.eTQUrp(frameLayout.getId(), this.sfFragment, "sfBanner", getChildFragmentManager());
    }

    public final void r3XKhbvb() {
        getChildFragmentManager().ueK9oLv("failureEasBottomSheetResultApi", getViewLifecycleOwner(), new androidx.fragment.app.RNKsLmd() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.AXWzg4r
            @Override // androidx.fragment.app.RNKsLmd
            public final void eszJ2B0a(String str, Bundle bundle) {
                EasComposeFragment.hKDYFgjB(this.eszJ2B0a, str, bundle);
            }
        });
    }

    public final void rDW7xvU() {
        ydWkWRd().vY04b(new kf.MY3jR.RFQ3AA8.GMtmhHQ(p199gf.Gyx10a.SLIDER, ydWkWRd().cOkM2()));
        dNJwzjp3(new PreSelectionAlertUiModel(SDKConstants.KEY_UPI_CIRCLE, getString(net.one97.paytm.moneytransfer.XR9Xco.mt_upi_circle_shield_title), getString(net.one97.paytm.moneytransfer.XR9Xco.mt_upi_circle_shield_message), CollectionsKt.listOf((Object[]) new AlertBottomSheetButton[]{new AlertBottomSheetButton(getString(net.one97.paytm.moneytransfer.XR9Xco.mt_upi_circle_shield_enable_cta), "template_blue", "upi_circle_enable_shield", null, null, 24, null), new AlertBottomSheetButton(getString(net.one97.paytm.moneytransfer.XR9Xco.mt_upi_circle_shield_go_back_cta), "template_blue_text_only", "upi_circle_go_back", null, null, 24, null)}), null, null, false, null, null, true, "upi_circle_close_shield", new xf.N1vNRFSd.MY3jR(net.one97.paytm.moneytransfer.NUIvmoc.ic_shield), 496, null));
        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
        if (lNd998wHmKWj3 != null) {
            lNd998wHmKWj3.eLbhX59K(PYiNAdIe.eszJ2B0a.dAI7L());
        }
    }

    public final void rqdlQdup(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        ydWkWRd().vY04b(kf.MY3jR.RFQ3AA8.W7Cnq5.eszJ2B0a);
        EasComposeVM.s7zrvy2V(ydWkWRd(), "eas_step2", reason, null, null, null, null, null, null, 252, null);
        if (nXpFZpm() != null) {
            qYChtxHu(this, PYiNAdIe.eszJ2B0a.qfhf7wS(), getString(net.one97.paytm.moneytransfer.XR9Xco.mt_eas_auth_error_header), getString(net.one97.paytm.moneytransfer.XR9Xco.mt_eas_auth_error_message), true, getString(net.one97.paytm.moneytransfer.XR9Xco.f3944ok), null, "dismiss_and_pop", null, "dismiss", Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, null);
        }
        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
        if (lNd998wHmKWj3 != null) {
            PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
            lNd998wHmKWj3.q1ORKN(pYiNAdIe.fgN6X(), pYiNAdIe.cCVAmHv(), pYiNAdIe.vtyN1(), getString(net.one97.paytm.moneytransfer.XR9Xco.mt_eas_auth_error_message), reason);
        }
    }

    public final void s6YWl() throws Throwable {
        androidx.activity.EY5bX onBackPressedDispatcher;
        HashMap hawkeyeMap = ydWkWRd().getHawkeyeMap();
        PaymentData paymentData = ydWkWRd().pz7TsV().getPaymentData();
        String txnId = paymentData != null ? paymentData.getTxnId() : null;
        hawkeyeMap.put("eBackPressed", "TxnId - " + txnId + " , Amount - " + ydWkWRd().p7HVIC());
        ydWkWRd().j22Ow9vN();
        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
        if (lNd998wHmKWj3 != null) {
            PaymentBaseClass paymentBaseClassPz7TsV = ydWkWRd().pz7TsV();
            boolean zUYRSwDm = ydWkWRd().adXMZ().uYRSwDm();
            boolean zYxejkub = ydWkWRd().adXMZ().yxejkub();
            String strGWHlGdCk = ydWkWRd().gWHlGdCk();
            p138ef.LNd998w lNd998wHmKWj4 = hmKWj3();
            lNd998wHmKWj3.k1RnCK1W(paymentBaseClassPz7TsV, zUYRSwDm, zYxejkub, strGWHlGdCk, lNd998wHmKWj4 != null ? lNd998wHmKWj4.rJCQt16(ydWkWRd().adXMZ()) : null, ((kf.MY3jR.LNd998w) ydWkWRd().mdZSo().getValue()).sgXstV());
        }
        if (!(getActivity() instanceof MTEnterAmountActivity)) {
            FragmentActivity activity = getActivity();
            if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
                return;
            }
            onBackPressedDispatcher.q1ORKN();
            return;
        }
        if (ydWkWRd().pz7TsV() instanceof DeeplinkPaymentModel) {
            FragmentActivity fragmentActivityNXpFZpm = nXpFZpm();
            if (fragmentActivityNXpFZpm != null) {
                fragmentActivityNXpFZpm.finish();
                return;
            }
            return;
        }
        if ((ydWkWRd().pz7TsV() instanceof ScanPaymentModelClass) && !(ydWkWRd().pz7TsV() instanceof DeeplinkPaymentModel)) {
            FragmentActivity fragmentActivityNXpFZpm2 = nXpFZpm();
            if (fragmentActivityNXpFZpm2 != null) {
                fragmentActivityNXpFZpm2.finish();
                return;
            }
            return;
        }
        if (Je.LNd998w.osx7Pl0E(ydWkWRd().pz7TsV())) {
            FragmentActivity fragmentActivityNXpFZpm3 = nXpFZpm();
            if (fragmentActivityNXpFZpm3 != null) {
                fragmentActivityNXpFZpm3.finish();
                return;
            }
            return;
        }
        if (ydWkWRd().pz7TsV() instanceof IntentPaymentModelClass) {
            PaymentBaseClass paymentBaseClassPz7TsV2 = ydWkWRd().pz7TsV();
            Intrinsics.checkNotNull(paymentBaseClassPz7TsV2, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass");
            if (!((IntentPaymentModelClass) paymentBaseClassPz7TsV2).pv6OM()) {
                f5ULtAb();
                return;
            }
        }
        FragmentActivity fragmentActivityNXpFZpm4 = nXpFZpm();
        if (fragmentActivityNXpFZpm4 != null) {
            fragmentActivityNXpFZpm4.finish();
        }
    }

    public final void t9z87atr(final Bf.N1vNRFSd dialogType) {
        Pair pair;
        if (nXpFZpm() != null) {
            FragmentActivity fragmentActivityNXpFZpm = nXpFZpm();
            if ((fragmentActivityNXpFZpm == null || !fragmentActivityNXpFZpm.isFinishing()) && isAdded() && !isStateSaved()) {
                Bf.XbU7b xbU7bDUI84 = new Bf.W7Cnq5().dUI84(dialogType, null, null);
                int i10 = AAnYcst.aXYSYCVY[dialogType.ordinal()];
                if (i10 == 1) {
                    pair = new Pair("upi_scan_pay_popup", PYiNAdIe.eszJ2B0a.aYQHQzm4());
                } else if (i10 != 2) {
                    return;
                } else {
                    pair = new Pair("upi_security_popup", PYiNAdIe.eszJ2B0a.frLjyfw());
                }
                final String str = (String) pair.component1();
                final String str2 = (String) pair.component2();
                getChildFragmentManager().ueK9oLv("paytm_protect_result", getViewLifecycleOwner(), new androidx.fragment.app.RNKsLmd() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.LNd998w
                    @Override // androidx.fragment.app.RNKsLmd
                    public final void eszJ2B0a(String str3, Bundle bundle) {
                        EasComposeFragment.lgDOB(this.eszJ2B0a, str2, dialogType, str, str3, bundle);
                    }
                });
                if (dialogType == Bf.N1vNRFSd.UNVERIFIED_MERCHANT) {
                    ydWkWRd().pWVfDNv(true);
                }
                BcXKTU.INSTANCE.eszJ2B0a(xbU7bDUI84).show(getChildFragmentManager(), "PaytmProtect");
                p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
                if (lNd998wHmKWj3 != null) {
                    PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
                    lNd998wHmKWj3.q1ORKN(pYiNAdIe.xh6K3PZz(), pYiNAdIe.cCVAmHv(), pYiNAdIe.vtyN1(), null, str2);
                }
            }
        }
    }

    public final void tfU2Um2C(boolean is2FAApplicable) {
        PaymentInstrumentItem selectedSenderInstrument;
        InstrumentMetaDetails metaDetails;
        Toast.makeText(getContext(), getString(net.one97.paytm.moneytransfer.XR9Xco.mt_eas_insufficient_balance), 0).show();
        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
        if (lNd998wHmKWj3 != null) {
            InstrumentData instrumentData = ydWkWRd().pz7TsV().getInstrumentData();
            lNd998wHmKWj3.kOOHmYh(false, is2FAApplicable, (instrumentData == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null || (metaDetails = selectedSenderInstrument.getMetaDetails()) == null) ? false : Intrinsics.areEqual(Boolean.TRUE, metaDetails.getIsPasscodeExist()), false);
        }
    }

    public final void uIJsixdt(String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        FragmentActivity fragmentActivityNXpFZpm = nXpFZpm();
        if (fragmentActivityNXpFZpm != null) {
            boolean zCeTXybVl = ydWkWRd().pz7TsV().ceTXybVl();
            String str = deepLink + "&source=" + ydWkWRd().d1Kf5() + "&srcVal=" + ydWkWRd().d1Kf5();
            if (zCeTXybVl) {
                dmQvF(this, str, fragmentActivityNXpFZpm);
            } else {
                zDOLcbc(fragmentActivityNXpFZpm, str);
            }
        }
    }

    public final void veWbWp() {
        PaymentInstrumentItem selectedSenderInstrument;
        BalanceData balanceData;
        InstrumentData instrumentData = ydWkWRd().pz7TsV().getInstrumentData();
        String string = null;
        final PaymentInstrumentItem selectedSenderInstrument2 = instrumentData != null ? instrumentData.getSelectedSenderInstrument() : null;
        final String ruleCode = selectedSenderInstrument2 != null ? selectedSenderInstrument2.getRuleCode() : null;
        HashMap postSelectionBottomSheetData = ydWkWRd().pz7TsV().getPostSelectionBottomSheetData();
        BottomSheetData bottomSheetData = postSelectionBottomSheetData != null ? (BottomSheetData) postSelectionBottomSheetData.get(ruleCode) : null;
        InstrumentData instrumentData2 = ydWkWRd().pz7TsV().getInstrumentData();
        String totalBalanceInString = (instrumentData2 == null || (selectedSenderInstrument = instrumentData2.getSelectedSenderInstrument()) == null || (balanceData = selectedSenderInstrument.getBalanceData()) == null) ? null : balanceData.getTotalBalanceInString();
        if (totalBalanceInString != null && totalBalanceInString.length() != 0) {
            string = getString(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, totalBalanceInString);
        }
        String string2 = getString(net.one97.paytm.moneytransfer.XR9Xco.mt_rupees_with_amount, ydWkWRd().p7HVIC());
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (bottomSheetData != null) {
            final EasAlertBottomSheetUiModel easAlertBottomSheetUiModelPRC4y = yCg4C59z().pRC4y(bottomSheetData, string, string2);
            eHqOrL0f(easAlertBottomSheetUiModelPRC4y, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.ui.XbU7b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EasComposeFragment.zYX19F2d(selectedSenderInstrument2, this, easAlertBottomSheetUiModelPRC4y, ruleCode, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    public final Bundle vpxfL5(String mpin, String arqc) {
        String name;
        String url;
        PaymentInstrumentItem selectedSenderInstrument;
        PaymentInstrumentItem selectedSenderInstrument2;
        String phoneNumber;
        PaymentInstrumentItem selectedSenderInstrument3;
        PaymentInstrumentItem selectedSenderInstrument4;
        PaymentInstrumentItem selectedSenderInstrument5;
        PaymentInstrumentItem selectedSenderInstrument6;
        PaymentInstrumentItem selectedSenderInstrument7;
        PaymentBaseClass paymentBaseClassPz7TsV = ydWkWRd().pz7TsV();
        net.one97.paytm.moneytransfer.eas.helper.GU39Hcg gU39Hcg = net.one97.paytm.moneytransfer.eas.helper.GU39Hcg.eszJ2B0a;
        InstrumentData instrumentData = paymentBaseClassPz7TsV.getInstrumentData();
        gU39Hcg.qCP0O(Intrinsics.areEqual((instrumentData == null || (selectedSenderInstrument7 = instrumentData.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument7.getPaymentMode(), "UPI_LITE") ? p573so.LNd998w.UPI_LITE : p573so.LNd998w.UPI);
        ydWkWRd().ewis9();
        Bundle bundle = new Bundle();
        bundle.putString("extra_key_mpin", mpin);
        PaymentData paymentData = paymentBaseClassPz7TsV.getPaymentData();
        bundle.putString("extra_key_deeplink_txn_id", paymentData != null ? paymentData.getTxnId() : null);
        ReceiverData receiverData = paymentBaseClassPz7TsV.getReceiverData();
        if (receiverData == null || (name = receiverData.getUserVerifiedName()) == null) {
            ReceiverData receiverData2 = paymentBaseClassPz7TsV.getReceiverData();
            name = receiverData2 != null ? receiverData2.getName() : null;
        }
        bundle.putString("payee_name", name);
        bundle.putString("amount", ydWkWRd().ioVdxLDA());
        bundle.putString("extra_key_comments", ydWkWRd().vskcqLTQ());
        InstrumentData instrumentData2 = paymentBaseClassPz7TsV.getInstrumentData();
        bundle.putString(SDKConstants.NATIVESDK_PAYEE_VPA, instrumentData2 != null ? instrumentData2.getReceiverVPA() : null);
        InstrumentData instrumentData3 = paymentBaseClassPz7TsV.getInstrumentData();
        bundle.putString(p524r4.HicDZW.KEY_ACC_REF_ID, (instrumentData3 == null || (selectedSenderInstrument6 = instrumentData3.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument6.getAccRefId());
        InstrumentData instrumentData4 = paymentBaseClassPz7TsV.getInstrumentData();
        bundle.putString(ScanNPayPaymentsConstants.EXTRA_PAYER_VPA, (instrumentData4 == null || (selectedSenderInstrument5 = instrumentData4.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument5.getVpaId());
        PaymentData paymentData2 = paymentBaseClassPz7TsV.getPaymentData();
        bundle.putString("extra_key_mcc", paymentData2 != null ? paymentData2.getMcc() : null);
        boolean z10 = paymentBaseClassPz7TsV instanceof IntentPaymentModelClass;
        IntentPaymentModelClass intentPaymentModelClass = z10 ? (IntentPaymentModelClass) paymentBaseClassPz7TsV : null;
        String str = "";
        if (intentPaymentModelClass == null || (url = intentPaymentModelClass.getUrl()) == null) {
            url = "";
        }
        bundle.putString("extra_key_ref_url", url);
        IntentPaymentModelClass intentPaymentModelClass2 = z10 ? (IntentPaymentModelClass) paymentBaseClassPz7TsV : null;
        bundle.putString("extra_key_ref_id", intentPaymentModelClass2 != null ? intentPaymentModelClass2.getRefId() : null);
        IntentPaymentModelClass intentPaymentModelClass3 = z10 ? (IntentPaymentModelClass) paymentBaseClassPz7TsV : null;
        bundle.putString("extra_key_upi_min_amount", intentPaymentModelClass3 != null ? intentPaymentModelClass3.getMinAmount() : null);
        bundle.putSerializable("key_entended_info", paymentBaseClassPz7TsV.getExtendedInfo());
        InstrumentData instrumentData5 = paymentBaseClassPz7TsV.getInstrumentData();
        if (Intrinsics.areEqual((instrumentData5 == null || (selectedSenderInstrument4 = instrumentData5.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument4.getPaymentMode(), "UPI_LITE") && arqc != null) {
            gU39Hcg.qCP0O(p573so.LNd998w.UPI_LITE);
            bundle.putBoolean("is_upi_lite_flow", true);
            InstrumentData instrumentData6 = paymentBaseClassPz7TsV.getInstrumentData();
            bundle.putString("upi_lite_lrn", (instrumentData6 == null || (selectedSenderInstrument3 = instrumentData6.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument3.getLrn());
            EasComposeVM easComposeVMYdWkWRd = ydWkWRd();
            ReceiverData receiverData3 = paymentBaseClassPz7TsV.getReceiverData();
            if (receiverData3 != null && (phoneNumber = receiverData3.getPhoneNumber()) != null) {
                str = phoneNumber;
            }
            InstrumentData instrumentData7 = paymentBaseClassPz7TsV.getInstrumentData();
            String accRefId = (instrumentData7 == null || (selectedSenderInstrument2 = instrumentData7.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument2.getAccRefId();
            InstrumentData instrumentData8 = paymentBaseClassPz7TsV.getInstrumentData();
            bundle.putParcelable("lite_data_model", easComposeVMYdWkWRd.xINpNt2d(str, accRefId, (instrumentData8 == null || (selectedSenderInstrument = instrumentData8.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument.getLrn(), arqc));
            bundle.putString("arqc", arqc);
        }
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModel = paymentBaseClassPz7TsV instanceof BeneficiaryContactPaymentModel ? (BeneficiaryContactPaymentModel) paymentBaseClassPz7TsV : null;
        bundle.putString("extra_key_cmid", beneficiaryContactPaymentModel != null ? beneficiaryContactPaymentModel.getCmId() : null);
        bundle.putParcelable(PaymentBaseClass.class.getSimpleName(), paymentBaseClassPz7TsV);
        return bundle;
    }

    public final void vxViW() {
        yhHcx("registerEventSubscribers() called");
        IDClkQ0 iDClkQ0 = this.eventSubscriberJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.eventSubscriberJob = Ve.RFQ3AA8.vo5p9AUA.eszJ2B0a().osx7Pl0E(new JQAVH());
    }

    public final void vxfwH() {
        SFBaseFragment sFBaseFragment;
        EasComposeFragmentBinding easComposeFragmentBinding = this.binding;
        if (easComposeFragmentBinding == null || easComposeFragmentBinding.bannerFragmentContainer == null || (sFBaseFragment = this.sfFragment) == null) {
            return;
        }
        sFBaseFragment.showMenuItems();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ec A[PHI: r7
  0x00ec: PHI (r7v56 java.lang.String) = (r7v42 java.lang.String), (r7v58 java.lang.String) binds: [B:39:0x0105, B:30:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    public final void waq9tYt(String mpin, String arqc, String walletPasscodeToken, boolean isWalletTxn, String bioAuthCred) throws Throwable {
        PaymentInstrumentItem selectedSenderInstrument;
        long jLongValue;
        androidx.lifecycle.PNhZ1c viewModelStore;
        ComposeView composeView;
        ComposeView composeView2;
        Window window;
        Window window2;
        PaymentInstrumentItem selectedSenderInstrument2;
        PaymentInstrumentItem selectedSenderInstrument3;
        String phoneNumber;
        PaymentInstrumentItem selectedSenderInstrument4;
        boolean z10;
        Long eventScanTime;
        Long eventStartTime;
        p291jf.O5Z56VT6 o5z56vt6ZPJpxWz;
        String currency;
        String str;
        PaymentData paymentData;
        CurrencyConversionData currentConversionData;
        CurrencyConversionData currentConversionData2;
        CurrencyConversionData currentConversionData3;
        Intent intent = new Intent(getActivity(), (Class<?>) MTPostTxnV2.class);
        FragmentActivity activity = getActivity();
        if (activity != null && net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(activity, "pps_multiple_screen_fix")) {
            intent.setFlags(335544320);
        }
        PaymentBaseClass paymentBaseClassPz7TsV = ydWkWRd().pz7TsV();
        boolean z11 = true;
        intent.putExtra("is_eas_revamp", true);
        paymentBaseClassPz7TsV.z3luKc();
        PaymentData paymentData2 = paymentBaseClassPz7TsV.getPaymentData();
        if (paymentData2 != null) {
            paymentData2.m7KrVcu(ydWkWRd().z4RQA(ydWkWRd().pz7TsV()));
        }
        ReceiverData receiverData = paymentBaseClassPz7TsV.getReceiverData();
        if (receiverData != null) {
            receiverData.c1pvtY(ydWkWRd().adXMZ().rtsRj());
        }
        PaymentData paymentData3 = paymentBaseClassPz7TsV.getPaymentData();
        if (paymentData3 != null) {
            paymentData3.hOK23P5(ydWkWRd().vskcqLTQ());
        }
        PaymentData paymentData4 = paymentBaseClassPz7TsV.getPaymentData();
        if (paymentData4 != null) {
            paymentData4.myMyVU(ydWkWRd().vskcqLTQ());
        }
        PostPaymentFlowAndDataModel postPaymentFlowAndDataModel = new PostPaymentFlowAndDataModel(false, false, false, false, false, null, null, null, null, null, null, null, null, null, false, 32767, null);
        String str2 = "";
        String lrn = null;
        if (ydWkWRd().fhDfH()) {
            String strHob1ko = ydWkWRd().hob1ko();
            String str3 = strHob1ko == null ? "" : strHob1ko;
            String strKbvYIwF = ydWkWRd().kbvYIwF();
            PaymentData paymentData5 = ydWkWRd().pz7TsV().getPaymentData();
            if (paymentData5 == null || (currentConversionData3 = paymentData5.getCurrentConversionData()) == null || (currency = currentConversionData3.getMerchantCurrency()) == null) {
                PaymentBaseClass paymentBaseClassPz7TsV2 = ydWkWRd().pz7TsV();
                currency = (paymentBaseClassPz7TsV2 == null || (paymentData = paymentBaseClassPz7TsV2.getPaymentData()) == null) ? null : paymentData.getCurrency();
                if (currency == null) {
                    str = "";
                } else {
                    str = currency;
                }
            } else {
                str = currency;
            }
            PaymentData paymentData6 = ydWkWRd().pz7TsV().getPaymentData();
            Double dValueOf = (paymentData6 == null || (currentConversionData2 = paymentData6.getCurrentConversionData()) == null) ? null : Double.valueOf(currentConversionData2.getMkup());
            PaymentData paymentData7 = ydWkWRd().pz7TsV().getPaymentData();
            UpiPluginInternationalTxnReqDetails upiPluginInternationalTxnReqDetails = new UpiPluginInternationalTxnReqDetails(true, str3, strKbvYIwF, str, dValueOf, (paymentData7 == null || (currentConversionData = paymentData7.getCurrentConversionData()) == null) ? null : Double.valueOf(currentConversionData.getFX()));
            postPaymentFlowAndDataModel.oyaOvpOs("UPI_INTERNATIONAL");
            postPaymentFlowAndDataModel.yxejkub(upiPluginInternationalTxnReqDetails);
            PaymentData paymentData8 = ydWkWRd().pz7TsV().getPaymentData();
            if (paymentData8 != null) {
                paymentData8.ceTXybVl(upiPluginInternationalTxnReqDetails);
            }
            PaymentData paymentData9 = ydWkWRd().pz7TsV().getPaymentData();
            if (paymentData9 != null) {
                paymentData9.yiLiUsMh("UPI_INTERNATIONAL");
            }
        }
        postPaymentFlowAndDataModel.uTIfLNK0(ydWkWRd().getAccountNumberOrVpaSelected());
        Bundle arguments = getArguments();
        postPaymentFlowAndDataModel.uYRSwDm(arguments != null ? arguments.getBoolean("post_txn_scan_flow") : false);
        p291jf.O5Z56VT6 o5z56vt6ZPJpxWz2 = ((kf.MY3jR.LNd998w) ydWkWRd().mdZSo().getValue()).zPJpxWz();
        if ((o5z56vt6ZPJpxWz2 == null || !o5z56vt6ZPJpxWz2.osx7Pl0E() || (o5z56vt6ZPJpxWz = ((kf.MY3jR.LNd998w) ydWkWRd().mdZSo().getValue()).zPJpxWz()) == null || !o5z56vt6ZPJpxWz.zDWsfFRp()) && !net.one97.paytm.pluginupi.common.utils.ZnYtB8l.eszJ2B0a.q1ORKN()) {
            z11 = false;
        }
        postPaymentFlowAndDataModel.sMxPLer(z11);
        if (mpin != null) {
            postPaymentFlowAndDataModel.jAM6dcNA(mpin);
            PaymentData paymentData10 = paymentBaseClassPz7TsV.getPaymentData();
            if (paymentData10 != null) {
                paymentData10.d3penA(mpin);
            }
        }
        if (arqc != null) {
            postPaymentFlowAndDataModel.mTWLV(arqc);
            PaymentData paymentData11 = paymentBaseClassPz7TsV.getPaymentData();
            if (paymentData11 != null) {
                paymentData11.wtGiK9b(arqc);
            }
        }
        if (bioAuthCred != null) {
            postPaymentFlowAndDataModel.rJCQt16(bioAuthCred);
            PaymentData paymentData12 = paymentBaseClassPz7TsV.getPaymentData();
            if (paymentData12 != null) {
                paymentData12.jdF33N(bioAuthCred);
            }
        }
        if (!isWalletTxn) {
            net.one97.paytm.moneytransfer.eas.helper.GU39Hcg gU39Hcg = net.one97.paytm.moneytransfer.eas.helper.GU39Hcg.eszJ2B0a;
            InstrumentData instrumentData = paymentBaseClassPz7TsV.getInstrumentData();
            gU39Hcg.qCP0O(Intrinsics.areEqual((instrumentData == null || (selectedSenderInstrument = instrumentData.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument.getPaymentMode(), "UPI_LITE") ? p573so.LNd998w.UPI_LITE : p573so.LNd998w.UPI);
        } else if (walletPasscodeToken != null && walletPasscodeToken.length() != 0) {
            PaymentData paymentData13 = paymentBaseClassPz7TsV.getPaymentData();
            if (paymentData13 != null) {
                paymentData13.gOqrBax(walletPasscodeToken);
            }
            postPaymentFlowAndDataModel.rtsRj(walletPasscodeToken);
        }
        long jLongValue2 = -1;
        if (ydWkWRd().vo5p9AUA() && ((z10 = paymentBaseClassPz7TsV instanceof ScanPaymentModelClass))) {
            ScanPaymentModelClass scanPaymentModelClass = z10 ? (ScanPaymentModelClass) paymentBaseClassPz7TsV : null;
            jLongValue = (scanPaymentModelClass == null || (eventStartTime = scanPaymentModelClass.getEventStartTime()) == null) ? -1L : eventStartTime.longValue();
            ScanPaymentModelClass scanPaymentModelClass2 = z10 ? (ScanPaymentModelClass) paymentBaseClassPz7TsV : null;
            if (scanPaymentModelClass2 != null && (eventScanTime = scanPaymentModelClass2.getEventScanTime()) != null) {
                jLongValue2 = eventScanTime.longValue();
            }
        } else {
            jLongValue = -1;
        }
        PaymentData paymentData14 = paymentBaseClassPz7TsV.getPaymentData();
        if (paymentData14 != null) {
            paymentData14.ydGaB1bU(jLongValue2);
        }
        PaymentData paymentData15 = paymentBaseClassPz7TsV.getPaymentData();
        if (paymentData15 != null) {
            paymentData15.aNB31q(jLongValue);
        }
        PaymentData paymentData16 = paymentBaseClassPz7TsV.getPaymentData();
        if (paymentData16 != null) {
            paymentData16.fIz14cTt(System.currentTimeMillis());
        }
        InstrumentData instrumentData2 = paymentBaseClassPz7TsV.getInstrumentData();
        if (Intrinsics.areEqual((instrumentData2 == null || (selectedSenderInstrument4 = instrumentData2.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument4.getPaymentMode(), "UPI_LITE")) {
            Boolean bool = Boolean.TRUE;
            postPaymentFlowAndDataModel.bsO5Vo(bool);
            postPaymentFlowAndDataModel.n84TFkA9(bool);
            EasComposeVM easComposeVMYdWkWRd = ydWkWRd();
            ReceiverData receiverData2 = paymentBaseClassPz7TsV.getReceiverData();
            if (receiverData2 != null && (phoneNumber = receiverData2.getPhoneNumber()) != null) {
                str2 = phoneNumber;
            }
            InstrumentData instrumentData3 = paymentBaseClassPz7TsV.getInstrumentData();
            String accRefId = (instrumentData3 == null || (selectedSenderInstrument3 = instrumentData3.getSelectedSenderInstrument()) == null) ? null : selectedSenderInstrument3.getAccRefId();
            InstrumentData instrumentData4 = paymentBaseClassPz7TsV.getInstrumentData();
            if (instrumentData4 != null && (selectedSenderInstrument2 = instrumentData4.getSelectedSenderInstrument()) != null) {
                lrn = selectedSenderInstrument2.getLrn();
            }
            intent.putExtra("lite_data_model", easComposeVMYdWkWRd.xINpNt2d(str2, accRefId, lrn, arqc));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.setResult(-1);
        }
        intent.putExtra("key_pps_flows", postPaymentFlowAndDataModel);
        intent.putExtra(PaymentBaseClass.class.getSimpleName(), ydWkWRd().pz7TsV());
        if (!isWalletTxn) {
            ydWkWRd().ewis9();
        }
        ydWkWRd().j22Ow9vN();
        FtRxP0tp ftRxP0tp = this.instrumentSheet;
        if (ftRxP0tp != null) {
            Dialog dialog = ftRxP0tp.getDialog();
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                window2.setDimAmount(0.0f);
            }
            Dialog dialog2 = ftRxP0tp.getDialog();
            if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                window.setWindowAnimations(0);
            }
            ftRxP0tp.zECWbFJ();
        }
        EasComposeFragmentBinding easComposeFragmentBinding = this.binding;
        if (easComposeFragmentBinding != null && (composeView = easComposeFragmentBinding.composeView) != null) {
            composeView.setViewCompositionStrategy(A1EmNsWL.N1vNRFSd.aXYSYCVY);
            EasComposeFragmentBinding easComposeFragmentBinding2 = this.binding;
            if (easComposeFragmentBinding2 != null && (composeView2 = easComposeFragmentBinding2.composeView) != null) {
                composeView2.setContent(MY3jR.eszJ2B0a.eszJ2B0a());
            }
        }
        startActivity(intent);
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            activity3.overridePendingTransition(0, 0);
        }
        FragmentActivity activity4 = getActivity();
        if (activity4 != null) {
            activity4.finish();
        }
        FragmentActivity activity5 = getActivity();
        if (activity5 == null || (viewModelStore = activity5.getViewModelStore()) == null) {
            return;
        }
        viewModelStore.eszJ2B0a();
    }

    public final void xDJjduz(String accRefId) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        if (p497q7.LNd998w.dhljW(getActivity())) {
            FragmentActivity fragmentActivityNXpFZpm = nXpFZpm();
            if (fragmentActivityNXpFZpm != null) {
                net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
                net.one97.paytm.pluginupi.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.AAnYcst(ydWkWRd().d1Kf5(), "set_mpin_from_cta", "TPAP_MONEYTRANSFER", "set_mpin_from_cta", null, null, 48, null);
                by9d0b1.AAnYcst aAnYcst2 = this.setMpinResult;
                if (aAnYcst2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("setMpinResult");
                    aAnYcst2 = null;
                }
                gU39Hcg.nyeBEo(accRefId, fragmentActivityNXpFZpm, aAnYcst, aAnYcst2);
                return;
            }
            return;
        }
        try {
            FragmentActivity fragmentActivityNXpFZpm2 = nXpFZpm();
            if (fragmentActivityNXpFZpm2 != null) {
                if (!fragmentActivityNXpFZpm2.isFinishing()) {
                    PYiNAdIe pYiNAdIe = PYiNAdIe.eszJ2B0a;
                    String strB7yPF = pYiNAdIe.b7yPF();
                    String string = getString(net.one97.paytm.moneytransfer.XR9Xco.mt_no_network_title);
                    int i10 = net.one97.paytm.moneytransfer.XR9Xco.mt_no_network_desc;
                    try {
                        qYChtxHu(this, strB7yPF, string, getString(i10), true, getString(net.one97.paytm.moneytransfer.XR9Xco.f3944ok), null, "dismiss", null, "dismiss", Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, null);
                        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
                        if (lNd998wHmKWj3 != null) {
                            lNd998wHmKWj3.q1ORKN(pYiNAdIe.slDsOX(), pYiNAdIe.cCVAmHv(), pYiNAdIe.vtyN1(), getString(i10), pYiNAdIe.b7yPF());
                        }
                    } catch (Exception e10) {
                        e = e10;
                    }
                }
                Unit unit = Unit.INSTANCE;
                return;
            }
            return;
        } catch (Exception e11) {
            e = e11;
        }
        net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e);
        Unit unit2 = Unit.INSTANCE;
    }

    public final void xpah1X(Bf.N1vNRFSd dialogType, String galleryScanName) {
        net.one97.paytm.pluginupi.common.utils.ECK8f eCK8f = net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        if (eCK8f.zDWsfFRp(contextRequireContext, "paytm_protect_v1") && !UpiGTMLoader.pv6OM().xnFvJEz(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value)) {
            t9z87atr(dialogType);
            return;
        }
        int i10 = AAnYcst.aXYSYCVY[dialogType.ordinal()];
        if (i10 == 1) {
            cAStK(galleryScanName);
        } else {
            if (i10 != 2) {
                return;
            }
            ofGNXQ6U();
        }
    }

    @Override // net.one97.paytm.moneytransfer.eas.helper.Bv3FS
    public void xtQACAHT() {
        gVPJ4("checkBalanceClicked");
    }

    public final void ybuvckV() {
        Intent intent = new Intent(requireContext(), (Class<?>) ToSelfActivity.class);
        DeepLinkData deepLinkData = new DeepLinkData();
        deepLinkData.setMFeatureType("money_transfer_self");
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.putExtra("EXTRA_DEEP_LINK_FLAG", true);
        startActivity(intent);
        FragmentActivity fragmentActivityNXpFZpm = nXpFZpm();
        if (fragmentActivityNXpFZpm != null) {
            fragmentActivityNXpFZpm.finish();
        }
    }

    public final void yuVF0a() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (!UhFXwfhx.pOWyalWZ.q1ORKN().jpIDt(context)) {
            try {
                aI4k8(context);
                return;
            } catch (DeadSystemException unused) {
                FragmentActivity activity = getActivity();
                if (!isAdded() || activity == null || activity.isFinishing() || activity.isDestroyed()) {
                    return;
                }
                yhHcx("addComposeContent skipped - fragment/activity in valid state");
                activity.finish();
                return;
            }
        }
        try {
            aI4k8(context);
        } catch (Throwable th2) {
            FragmentActivity activity2 = getActivity();
            Boolean boolValueOf = activity2 != null ? Boolean.valueOf(activity2.isFinishing()) : null;
            Boolean boolValueOf2 = activity2 != null ? Boolean.valueOf(activity2.isDestroyed()) : null;
            boolean zUTIfLNK0 = INSTANCE.uTIfLNK0(isAdded(), boolValueOf, boolValueOf2);
            try {
                EasComposeVM.s7zrvy2V(ydWkWRd(), "eas_compose_build_error", "addComposeContent failed | ex=" + th2.getClass().getSimpleName() + ": " + th2.getMessage() + " | isAdded=" + isAdded() + " | finishing=" + boolValueOf + " | destroyed=" + boolValueOf2 + " | finishedHost=" + zUTIfLNK0, null, null, null, null, th2.getMessage(), null, 188, null);
            } catch (Exception e10) {
                yhHcx("addComposeContent: hawkeye push failed: " + e10.getMessage());
            }
            if (zUTIfLNK0) {
                yhHcx("addComposeContent: fragment/activity no longer in a valid state - finishing host");
                if (activity2 != null) {
                    activity2.finish();
                }
            }
        }
    }

    public final void yx4qN1St() {
        MCUSO mcuso = this.preSelectionComposeSheetFragment;
        if (mcuso != null && mcuso.isVisible()) {
            mcuso.dismiss();
        }
        this.preSelectionComposeSheetFragment = null;
    }

    @Override // Ao.MY3jR
    public void z8FYmQ() {
        p138ef.LNd998w lNd998wHmKWj3 = hmKWj3();
        if (lNd998wHmKWj3 != null) {
            lNd998wHmKWj3.mTWLV(true);
        }
    }

    public final void zLvhw() {
        List<Fragment> listOG3PNj = getChildFragmentManager().oG3PNj();
        Intrinsics.checkNotNullExpressionValue(listOG3PNj, "getFragments(...)");
        for (Fragment fragment : listOG3PNj) {
            if (fragment instanceof com.google.android.material.bottomsheet.RFQ3AA8) {
                com.google.android.material.bottomsheet.RFQ3AA8 rfq3aa8 = (com.google.android.material.bottomsheet.RFQ3AA8) fragment;
                if (rfq3aa8.isVisible()) {
                    rfq3aa8.dismissAllowingStateLoss();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements rk.W7Cnq5.XbU7b {
        @Override // rk.W7Cnq5.XbU7b
        public void onServiceConnected() {
        }

        @Override // rk.W7Cnq5.XbU7b
        public void onServiceDisconnected() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements net.one97.paytm.moneytransfer.eas.helper.VVpVRy {
        final /* synthetic */ boolean $isTwoFAApplicable;

        public N1vNRFSd(boolean z10) {
            this.$isTwoFAApplicable = z10;
        }

        @Override // net.one97.paytm.moneytransfer.eas.helper.VVpVRy
        public void onDeviceBindingSuccess() throws Throwable {
            HashMap hawkeyeMap = EasComposeFragment.this.ydWkWRd().getHawkeyeMap();
            String strP7HVIC = EasComposeFragment.this.ydWkWRd().p7HVIC();
            String strI2VlO = EasComposeFragment.this.ydWkWRd().i2VlO();
            String strIoVdxLDA = EasComposeFragment.this.ydWkWRd().ioVdxLDA();
            PaymentData paymentData = EasComposeFragment.this.ydWkWRd().pz7TsV().getPaymentData();
            String txnId = paymentData != null ? paymentData.getTxnId() : null;
            net.one97.paytm.pluginupi.common.utils.ZnYtB8l znYtB8l = net.one97.paytm.pluginupi.common.utils.ZnYtB8l.eszJ2B0a;
            hawkeyeMap.put("eMpinSuccess", "Entered_Amount : " + strP7HVIC + " , Bundle_Amount : " + strI2VlO + " , Converted_Amount : " + strIoVdxLDA + " , TxnId : " + txnId + " method wallet , DebDatToLog : " + znYtB8l.eLbhX59K() + ", DebCheckbox : " + znYtB8l.eLbhX59K());
            EasComposeFragment.this.waq9tYt(null, null, null, true, null);
            p138ef.LNd998w lNd998wHmKWj3 = EasComposeFragment.this.hmKWj3();
            if (lNd998wHmKWj3 != null) {
                lNd998wHmKWj3.e13FQ6(true, this.$isTwoFAApplicable);
            }
        }

        @Override // net.one97.paytm.moneytransfer.eas.helper.VVpVRy
        public void onFailure(boolean z10, String str, NetworkCustomError networkCustomError) {
            p138ef.LNd998w lNd998wHmKWj3 = EasComposeFragment.this.hmKWj3();
            if (lNd998wHmKWj3 != null) {
                lNd998wHmKWj3.e13FQ6(false, this.$isTwoFAApplicable);
            }
            if (networkCustomError != null) {
                networkCustomError.getAlertMessage();
            }
        }

        @Override // net.one97.paytm.moneytransfer.eas.helper.VVpVRy
        public void onPasscodeSuccess(String str) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yhHcx(String message) {
    }

    public final void gVPJ4(String member) {
    }
}
