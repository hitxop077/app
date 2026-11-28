package net.one97.paytm.moneytransfer;

import Ef.CommonPayResponseModel;
import Ef.LitePayResponseModel;
import Mj.UpiBankPspDetail;
import Mj.UpiLrnDetails;
import Mj.UpiMultiPspBankAccount;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.android.volley.NetworkResponse;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytm.integrity.securitymonitor.DeviceIntegrityObserver;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.paymentsBank.twofa.DeviceBindingConfig;
import com.paytmbank.paymentsBank.twofa.DeviceBindingManager;
import com.paytmbank.paymentsBank.twofa.PBAuthServiceV2;
import com.paytmbank.paymentsBank.twofa.PBFailure;
import com.paytmbank.paymentsBank.twofa.PBServiceDelegate;
import com.paytmbank.paymentsBank.twofa.PBSucess;
import com.paytmbank.paymentsBank.twofa.PasscodeSetStatus;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.Uax1Qkb;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.chat.ChatLaunchOption;
import net.one97.paytm.common.entity.chat.moneytransfer.BankingInfo;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.chat.split.SplitLaunchDetail;
import net.one97.paytm.common.entity.passbook.PTLUthQueryBuilder;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.controller.RiskInformationController;
import net.one97.paytm.deeplink.AL02fFI;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.deeplink.ZTkvew3;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.UpiLiteTxnEventModel;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.moneytransfer.base.helper.MTSDKInteractor;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.moneytransfer.eas.model.ContactDetail;
import net.one97.paytm.moneytransfer.eas_revamp.ui.EasComposeFragment;
import net.one97.paytm.moneytransfer.postpayment.view.MTPostTxnV2;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.pluginupi.common.model.transaction.CWlPQz9u;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.pluginupi.common.utils.ZKBAd;
import net.one97.paytm.pluginupi.lite.UpiPluginUPILiteInteractor;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.upi.UpiLiteTxnBridgeData;
import net.one97.paytm.upi.ppsmapper.LitePayModel;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.UvR31Td;
import net.one97.storefront.utils.GAUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p483po.MandateResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ü\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 A2\u00020\u0001:\u0002ñ\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001c\u0010\u000fJ3\u0010!\u001a\u00020\r2\b\b\u0002\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\nH\u0003¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\r2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020)H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u0002032\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u0004\u0018\u00010\n2\u0006\u00106\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u00108J!\u00107\u001a\u0004\u0018\u00010\n2\u0006\u00106\u001a\u00020\n2\u0006\u00109\u001a\u00020\nH\u0016¢\u0006\u0004\b7\u0010:J\u001f\u0010;\u001a\u00020&2\u0006\u00106\u001a\u00020\n2\u0006\u00109\u001a\u00020&H\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020=2\u0006\u00106\u001a\u00020\n2\u0006\u00109\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020@2\u0006\u00106\u001a\u00020\n2\u0006\u00109\u001a\u00020@H\u0016¢\u0006\u0004\bA\u0010BJ\u001f\u0010D\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\u0006\u0010C\u001a\u00020\nH\u0016¢\u0006\u0004\bD\u0010EJ'\u0010L\u001a\n\u0012\u0004\u0012\u00020K\u0018\u00010J2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bL\u0010MJW\u0010T\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\u0006\u0010N\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0016\u0010Q\u001a\u0012\u0012\u0004\u0012\u00020\n0Oj\b\u0012\u0004\u0012\u00020\n`P2\u0006\u0010R\u001a\u00020\n2\u0006\u0010S\u001a\u00020\n2\u0006\u0010G\u001a\u00020\nH\u0016¢\u0006\u0004\bT\u0010UJU\u0010X\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\u0006\u0010N\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010V\u001a\u00020\n2\b\u0010W\u001a\u0004\u0018\u00010\n2\b\u0010R\u001a\u0004\u0018\u00010\n2\b\u0010S\u001a\u0004\u0018\u00010\n2\u0006\u0010G\u001a\u00020\nH\u0016¢\u0006\u0004\bX\u0010YJ'\u0010[\u001a\u00020\r2\u0006\u0010S\u001a\u00020\n2\u0006\u0010Z\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b[\u0010\\J-\u0010c\u001a\u00020\r2\b\u0010^\u001a\u0004\u0018\u00010]2\b\u0010`\u001a\u0004\u0018\u00010_2\b\u0010b\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\bc\u0010dJU\u0010o\u001a\u00020\r2\u0006\u0010^\u001a\u00020]2\b\u0010f\u001a\u0004\u0018\u00010e2\b\u0010g\u001a\u0004\u0018\u00010\n2\b\u0010i\u001a\u0004\u0018\u00010h2\u000e\u0010l\u001a\n\u0018\u00010jj\u0004\u0018\u0001`k2\u0006\u0010m\u001a\u00020&2\u0006\u0010n\u001a\u00020&H\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010q\u001a\u00020\r2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\bq\u0010,JK\u0010r\u001a\u00020\r2\u0006\u0010^\u001a\u00020]2\b\u0010g\u001a\u0004\u0018\u00010\n2\b\u0010i\u001a\u0004\u0018\u00010h2\u000e\u0010l\u001a\n\u0018\u00010jj\u0004\u0018\u0001`k2\u0006\u0010m\u001a\u00020&2\u0006\u0010n\u001a\u00020&H\u0016¢\u0006\u0004\br\u0010sJ]\u0010u\u001a\u00020\r2\u0006\u0010^\u001a\u00020]2\b\u0010f\u001a\u0004\u0018\u00010e2\b\u0010g\u001a\u0004\u0018\u00010\n2\b\u0010i\u001a\u0004\u0018\u00010h2\u000e\u0010l\u001a\n\u0018\u00010jj\u0004\u0018\u0001`k2\u0006\u0010m\u001a\u00020&2\u0006\u0010n\u001a\u00020&2\u0006\u0010t\u001a\u00020=H\u0016¢\u0006\u0004\bu\u0010vJ7\u0010|\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\u0006\u0010w\u001a\u00020\u00072\u0006\u0010x\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020y2\u0006\u0010{\u001a\u00020zH\u0016¢\u0006\u0004\b|\u0010}J<\u0010\u0080\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\u0006\u0010~\u001a\u00020\n2\u0006\u0010S\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\b\u0010\u007f\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J0\u0010\u0084\u0001\u001a\u00020\r2\b\u0010^\u001a\u0004\u0018\u00010]2\b\u0010f\u001a\u0004\u0018\u00010e2\b\u0010\u0083\u0001\u001a\u00030\u0082\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J'\u0010\u008b\u0001\u001a\u00030\u008a\u00012\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\b\u0010\u0089\u0001\u001a\u00030\u0088\u0001H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J%\u0010\u008e\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020F0\u00170\u008d\u0001H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J%\u0010\u0091\u0001\u001a\u00020&2\b\u0010\u0087\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0090\u0001\u001a\u00020&H\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J\u001b\u0010\u0094\u0001\u001a\u00020&2\u0007\u0010\u0093\u0001\u001a\u00020\nH\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0011\u0010\u0096\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b\u0096\u0001\u0010\u0003J\u0011\u0010\u0097\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\b\u0097\u0001\u0010\u0003JF\u0010\u009c\u0001\u001a\u00020\r2\u0006\u0010^\u001a\u00020]2\u0006\u0010w\u001a\u00020\u00072\u0006\u0010x\u001a\u00020\u00072\u0007\u0010\u0098\u0001\u001a\u00020y2\b\u0010\u009a\u0001\u001a\u00030\u0099\u00012\u0007\u0010\u009b\u0001\u001a\u00020zH\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J8\u0010¢\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\u0007\u0010\u009e\u0001\u001a\u00020\n2\t\u0010\u009f\u0001\u001a\u0004\u0018\u00010\n2\b\u0010¡\u0001\u001a\u00030 \u0001H\u0016¢\u0006\u0006\b¢\u0001\u0010£\u0001JG\u0010¥\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\u0006\u0010~\u001a\u00020\n2\t\u0010¤\u0001\u001a\u0004\u0018\u00010\n2\u0006\u0010S\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\b\u0010\u007f\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0006\b¥\u0001\u0010¦\u0001J-\u0010©\u0001\u001a\u00020\r2\u0007\u0010\u001e\u001a\u00030§\u00012\u0007\u0010\u009b\u0001\u001a\u00020\n2\u0007\u0010¨\u0001\u001a\u00020\nH\u0016¢\u0006\u0006\b©\u0001\u0010ª\u0001JU\u0010´\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\t\u0010«\u0001\u001a\u0004\u0018\u00010\n2\u0007\u0010¬\u0001\u001a\u00020\n2\b\u0010®\u0001\u001a\u00030\u00ad\u00012\b\u0010°\u0001\u001a\u00030¯\u00012\b\u0010²\u0001\u001a\u00030±\u00012\u0007\u0010³\u0001\u001a\u00020zH\u0016¢\u0006\u0006\b´\u0001\u0010µ\u0001Jg\u0010º\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\u0006\u0010~\u001a\u00020\n2\u0007\u0010¤\u0001\u001a\u00020\n2\u0006\u0010S\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\t\u0010¶\u0001\u001a\u0004\u0018\u00010\n2\t\u0010·\u0001\u001a\u0004\u0018\u00010=2\t\u0010¸\u0001\u001a\u0004\u0018\u00010=2\t\u0010¹\u0001\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0006\bº\u0001\u0010»\u0001J\u0012\u0010¼\u0001\u001a\u00020\nH\u0016¢\u0006\u0006\b¼\u0001\u0010½\u0001J$\u0010À\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\b\u0010¿\u0001\u001a\u00030¾\u0001H\u0016¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u000f\u0010Â\u0001\u001a\u00020\r¢\u0006\u0005\bÂ\u0001\u0010\u0003J3\u0010Æ\u0001\u001a\u00020\r2\u0007\u0010^\u001a\u00030Ã\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u000e\u0010Å\u0001\u001a\t\u0012\u0004\u0012\u00020\r0Ä\u0001H\u0007¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J\u0017\u0010É\u0001\u001a\u00020\n*\u0005\u0018\u00010È\u0001¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001J\u000f\u0010Ë\u0001\u001a\u00020\r¢\u0006\u0005\bË\u0001\u0010\u0003JU\u0010Ï\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\t\u0010Ì\u0001\u001a\u0004\u0018\u00010@2\t\u0010Í\u0001\u001a\u0004\u0018\u00010@2\t\u0010Î\u0001\u001a\u0004\u0018\u00010@2\b\u0010Z\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010S\u001a\u00020\nH\u0016¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J$\u0010Ó\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\b\u0010Ò\u0001\u001a\u00030Ñ\u0001H\u0016¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J\u0019\u0010Õ\u0001\u001a\u00020\r2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0005\bÕ\u0001\u0010,J\u001b\u0010×\u0001\u001a\u00020&2\u0007\u0010Ö\u0001\u001a\u00020\nH\u0016¢\u0006\u0006\b×\u0001\u0010\u0095\u0001J\u0011\u0010Ø\u0001\u001a\u00020&H\u0016¢\u0006\u0005\bØ\u0001\u0010(J\u001c\u0010Ú\u0001\u001a\u0004\u0018\u00010\n2\u0007\u0010Ù\u0001\u001a\u00020\nH\u0016¢\u0006\u0005\bÚ\u0001\u00108R*\u0010Ü\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020F0\u00170\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010Û\u0001R\u001c\u0010ß\u0001\u001a\u0005\u0018\u00010Ý\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Þ\u0001R\u0018\u0010â\u0001\u001a\u00030à\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010á\u0001R\u0018\u0010ã\u0001\u001a\u00030à\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010á\u0001R \u0010æ\u0001\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÀ\u0001\u0010ä\u0001\u001a\u0006\bå\u0001\u0010½\u0001R \u0010è\u0001\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010ä\u0001\u001a\u0006\bç\u0001\u0010½\u0001R\u001f\u0010ê\u0001\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\bo\u0010ä\u0001\u001a\u0006\bé\u0001\u0010½\u0001R \u0010ì\u0001\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b´\u0001\u0010ä\u0001\u001a\u0006\bë\u0001\u0010½\u0001R \u0010î\u0001\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÓ\u0001\u0010ä\u0001\u001a\u0006\bí\u0001\u0010½\u0001R \u0010ð\u0001\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010ä\u0001\u001a\u0006\bï\u0001\u0010½\u0001¨\u0006ò\u0001"}, d2 = {"Lnet/one97/paytm/moneytransfer/MoneyTransferImplProvider;", "Lnet/one97/paytm/moneytransfer/base/helper/RFQ3AA8;", "<init>", "()V", "LC6/AAnYcst;", "oqgjooY", "()LC6/AAnYcst;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "gbFHS2", "()Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "", "methodName", "message", "", "yRhi0ouT", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/upi/UjGBKKw;", "txnBridgeData", "arqc", "ax4dV", "(Lnet/one97/paytm/upi/UjGBKKw;Ljava/lang/String;)V", "Lnet/one97/paytm/pluginupi/common/model/SFMiYa;", "response", "Lkotlin/Pair;", "kOOHmYh", "(Lnet/one97/paytm/pluginupi/common/model/SFMiYa;)Lkotlin/Pair;", "pollingConfig", "txnId", "asrpyB", "flow", "action", "status", p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_API, "pGHyP", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/upi/ppsmapper/LitePayModel;", "pXVfQS", "(Lnet/one97/paytm/upi/UjGBKKw;Ljava/lang/String;)Lnet/one97/paytm/upi/ppsmapper/LitePayModel;", "", "qCP0O", "()Z", "Landroid/content/Context;", "context", "aB0u11", "(Landroid/content/Context;)V", "yiLiUsMh", "getApplicationContext", "()Landroid/content/Context;", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "Landroid/content/ContextWrapper;", "getBaseContext", "(Landroid/content/Context;)Landroid/content/ContextWrapper;", "key", "getStringfromGTM", "(Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getBooleanfromGTM", "(Ljava/lang/String;Z)Z", "", "getIntfromGTM", "(Ljava/lang/String;I)I", "", "qLLw0g", "(Ljava/lang/String;J)J", "url", "checkDeepLinking", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lnet/one97/paytm/common/entity/passbook/PTLUthQueryBuilder;", p497q7.SFMiYa.INTENT_QUERY, "Lkotlinx/coroutines/flow/HicDZW;", "Lnet/one97/paytm/common/entity/passbook/PTLUthQueryResultState;", "mTWLV", "(Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/paytm/common/entity/passbook/PTLUthQueryBuilder;)Lkotlinx/coroutines/flow/HicDZW;", "category", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "labels", "value", "screenName", "sendNewCustomGTMEventsWithMultipleLabel", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "label1", "label2", "sendNewCustomGTMEvents", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "vertical", "sendOpenScreenWithDeviceInfo", "(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "Landroid/app/Activity;", "activity", "LXe/MY3jR;", "debConfig", "Lnet/one97/paytm/moneytransfer/eas/helper/VVpVRy;", "listener", "uYRSwDm", "(Landroid/app/Activity;LXe/MY3jR;Lnet/one97/paytm/moneytransfer/eas/helper/VVpVRy;)V", "Landroidx/fragment/app/Fragment;", "fragment", "targetClassName", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "Ljava/lang/Exception;", "Lkotlin/Exception;", "error1", "finishCurrent", "startForResult", "dUI84", "(Landroid/app/Activity;Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Exception;ZZ)V", "fireP2PGAEvent", "showSessionTimeoutAlert", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Exception;ZZ)V", CJRWalletConstants.REQUEST_CODE, "q1ORKN", "(Landroid/app/Activity;Landroidx/fragment/app/Fragment;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Exception;ZZI)V", "sender", "receiver", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKPostPaymentResponse;", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "sourceTracker", "jAM6dcNA", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKPostPaymentResponse;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)V", "customMessage", "errorCode", "sMxPLer", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "LXe/RFQ3AA8;", "twoFaWalletModelForAuth", "osx7Pl0E", "(Landroid/app/Activity;Landroidx/fragment/app/Fragment;LXe/RFQ3AA8;)V", "Landroid/net/Uri;", "uri", "Lorg/json/JSONObject;", "extraParams", "Lsd/HicDZW;", "baBvqf", "(Landroid/net/Uri;Lorg/json/JSONObject;)Lsd/HicDZW;", "Lnet/one97/paytm/upi/transaction/mandate/utils/JQAVH;", "n84TFkA9", "()Lnet/one97/paytm/upi/transaction/mandate/utils/JQAVH;", "isProprietaryQr", "e13FQ6", "(Landroid/net/Uri;Z)Z", "merchantVpa", "rJCQt16", "(Ljava/lang/String;)Z", "rCZ0V", "iQPti", "paymentOption", "Lnet/one97/paytm/common/entity/chat/ChatLaunchOption;", "launchOptions", "source", "zPJpxWz", "(Landroid/app/Activity;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKPostPaymentResponse;Lnet/one97/paytm/common/entity/chat/ChatLaunchOption;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)V", "mandateData", "flowName", "LBe/RFQ3AA8;", "autoPayH5Callback", "ajI4U", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;LBe/RFQ3AA8;)V", "customMessage1", "oyaOvpOs", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Lcf/MY3jR$AAnYcst;", "easSrc", "uTIfLNK0", "(Lcf/MY3jR$AAnYcst;Ljava/lang/String;Ljava/lang/String;)V", "name", "identifier", "Lvo/RFQ3AA8;", "transferMode", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;", "receiverUserState", "Lnet/one97/paytm/moneytransfer/eas/model/LNd998w;", "payee", "mpcChatSourceTracker", "oZ7qYn", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lvo/RFQ3AA8;Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;Lnet/one97/paytm/moneytransfer/eas/model/LNd998w;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)V", "verticalName", "customValue", "timeTaken", "pollcount", "zDWsfFRp", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "yxejkub", "()Ljava/lang/String;", "Lnet/one97/paytm/common/entity/chat/split/SplitLaunchDetail;", "splitLaunchDetail", "ivfTYNl", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/split/SplitLaunchDetail;)V", "sgCXktTD", "Lnet/one97/paytm/activity/PaytmActivity;", "Lkotlin/Function0;", "onArqcFetchCompleted", "k1RnCK1W", "(Lnet/one97/paytm/activity/PaytmActivity;Lnet/one97/paytm/upi/UjGBKKw;Lkotlin/jvm/functions/Function0;)V", "", "supclA", "(Ljava/lang/Object;)Ljava/lang/String;", "nZaGFW", "cv", "cv1", "respTime", "eLbhX59K", "(Landroid/content/Context;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lgf/Bv3FS;", GAUtil.EVENT, "rjljd6i", "(Landroid/content/Context;Lgf/Bv3FS;)V", "pv6OM", "featureName", "aXYSYCVY", "eszJ2B0a", "raw", "rtsRj", "Lnet/one97/paytm/upi/transaction/mandate/utils/JQAVH;", "mtBackPressedEvent", "Lkotlinx/coroutines/IDClkQ0;", "Lkotlinx/coroutines/IDClkQ0;", "processLifecycleJob", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasValidatedBioAuthOnLaunch", "isBioAuthValidationInFlight", "Lkotlin/Lazy;", "akPTh9t", "FETCH_ARQC_STATUS", "htsFy", "LITE_PAY_DEBIT_API_STATUS", "dhljW", "LITE_PAY_TXN_STATUS", "oFBLnx7", "SUCCESS", "wZvYQ", "FAILURE", "zlPyDfl", "PENDING", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MoneyTransferImplProvider implements net.one97.paytm.moneytransfer.base.helper.RFQ3AA8 {
    public static MoneyTransferImplProvider uTIfLNK0;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public IDClkQ0 processLifecycleJob;

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int q1ORKN = 8;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final net.one97.paytm.upi.transaction.mandate.utils.JQAVH mtBackPressedEvent = new net.one97.paytm.upi.transaction.mandate.utils.JQAVH();

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public final AtomicBoolean hasValidatedBioAuthOnLaunch = new AtomicBoolean(false);

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final AtomicBoolean isBioAuthValidationInFlight = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final Lazy FETCH_ARQC_STATUS = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MoneyTransferImplProvider.egsKh();
        }
    });

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final Lazy LITE_PAY_DEBIT_API_STATUS = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MoneyTransferImplProvider.ceTXybVl();
        }
    });

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public final Lazy LITE_PAY_TXN_STATUS = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MoneyTransferImplProvider.d3penA();
        }
    });

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public final Lazy SUCCESS = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MoneyTransferImplProvider.myMyVU();
        }
    });

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public final Lazy FAILURE = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MoneyTransferImplProvider.z3luKc();
        }
    });

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    public final Lazy PENDING = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MoneyTransferImplProvider.f4bPf();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Xe.AAnYcst.values().length];
            try {
                iArr[Xe.AAnYcst.PASSCODE_EXIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Xe.AAnYcst.PASSCODE_DOES_NOT_EXIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Xe.AAnYcst.UNKNOWN_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[cf.MY3jR.AAnYcst.values().length];
            try {
                iArr2[cf.MY3jR.AAnYcst.START_EAS_MEASURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[cf.MY3jR.AAnYcst.EAS_SETTLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ net.one97.paytm.app.MY3jR $flowProvider;
        int label;
        final /* synthetic */ MoneyTransferImplProvider this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ MoneyTransferImplProvider njNibPNp;
            public final /* synthetic */ Context vo5p9AUA;

            public MY3jR(MoneyTransferImplProvider moneyTransferImplProvider, Context context) {
                this.njNibPNp = moneyTransferImplProvider;
                this.vo5p9AUA = context;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.lifecycle.VI3TfJlk.MY3jR mY3jR, Continuation continuation) {
                if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_START) {
                    MoneyTransferImplProvider moneyTransferImplProvider = this.njNibPNp;
                    Context context = this.vo5p9AUA;
                    Intrinsics.checkNotNull(context);
                    moneyTransferImplProvider.yiLiUsMh(context);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(net.one97.paytm.app.MY3jR mY3jR, MoneyTransferImplProvider moneyTransferImplProvider, Context context, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$flowProvider = mY3jR;
            this.this$0 = moneyTransferImplProvider;
            this.$appContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GU39Hcg(this.$flowProvider, this.this$0, this.$appContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = this.$flowProvider.aXYSYCVY();
                MY3jR mY3jR = new MY3jR(this.this$0, this.$appContext);
                this.label = 1;
                if (hicDZWAXYSYCVY.collect(mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ JSONObject $inputObject;
        final /* synthetic */ JSONObject $lrnObject;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(JSONObject jSONObject, JSONObject jSONObject2, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$lrnObject = jSONObject;
            this.$inputObject = jSONObject2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(String str) {
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = MoneyTransferImplProvider.this.new HicDZW(this.$lrnObject, this.$inputObject, continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String strN84TFkA9 = net.one97.paytm.pluginupi.common.utils.VVpVRy.n84TFkA9(MoneyTransferImplProvider.this.getApplicationContext());
            if (strN84TFkA9 != null) {
                JSONObject jSONObject = this.$lrnObject;
                JSONObject jSONObject2 = this.$inputObject;
                if (!StringsKt.isBlank(strN84TFkA9)) {
                    jSONObject.put(p524r4.HicDZW.KEY_ACC_REF_ID, strN84TFkA9);
                    jSONObject2.put("lrnDetails", jSONObject);
                    UpiPluginUPILiteInteractor.eszJ2B0a.zlPyDfl(jSONObject2, new Function1() { // from class: net.one97.paytm.moneytransfer.VVpVRy
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return MoneyTransferImplProvider.HicDZW.invokeSuspend$lambda$1$lambda$0((String) obj2);
                        }
                    });
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.MoneyTransferImplProvider$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY() {
            if (eszJ2B0a() == null) {
                zDWsfFRp(new MoneyTransferImplProvider());
                SvaBAkIt.MY3jR mY3jR = SvaBAkIt.aXYSYCVY;
                MoneyTransferImplProvider moneyTransferImplProviderEszJ2B0a = eszJ2B0a();
                Intrinsics.checkNotNull(moneyTransferImplProviderEszJ2B0a);
                mY3jR.zDWsfFRp(moneyTransferImplProviderEszJ2B0a);
            }
        }

        public final JsonObject eLbhX59K(Map map) {
            if (map != null) {
                try {
                    if (map.isEmpty()) {
                        map = null;
                    }
                    if (map != null) {
                        return new Gson().toJsonTree(map).getAsJsonObject();
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return null;
        }

        public final MoneyTransferImplProvider eszJ2B0a() {
            return MoneyTransferImplProvider.uTIfLNK0;
        }

        public final void zDWsfFRp(MoneyTransferImplProvider moneyTransferImplProvider) {
            MoneyTransferImplProvider.uTIfLNK0 = moneyTransferImplProvider;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $appContext;
        final /* synthetic */ AtomicBoolean $completionGuard;
        final /* synthetic */ UpiMultiPspProfileResponse $response;
        int label;
        final /* synthetic */ MoneyTransferImplProvider this$0;

        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes12.dex */
        public static final class MY3jR implements net.one97.paytm.pluginupi.common.utils.MY3jR.InterfaceC1878MY3jR {
            public final /* synthetic */ AtomicBoolean aXYSYCVY;
            public final /* synthetic */ MoneyTransferImplProvider eLbhX59K;
            public final /* synthetic */ Context eszJ2B0a;

            public MY3jR(Context context, AtomicBoolean atomicBoolean, MoneyTransferImplProvider moneyTransferImplProvider) {
                this.eszJ2B0a = context;
                this.aXYSYCVY = atomicBoolean;
                this.eLbhX59K = moneyTransferImplProvider;
            }

            @Override // net.one97.paytm.pluginupi.common.utils.MY3jR.InterfaceC1878MY3jR
            public void aXYSYCVY() {
                MoneyTransferImplProvider.jNLC3lHE(this.eszJ2B0a, "deregister_call_biometric_changed", Oj.MY3jR.SYSTEM_BIOMETRICS_CHANGED);
                MoneyTransferImplProvider.bzHsCEa(this.aXYSYCVY, this.eLbhX59K);
            }

            @Override // net.one97.paytm.pluginupi.common.utils.MY3jR.InterfaceC1878MY3jR
            public void eLbhX59K(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                MoneyTransferImplProvider.jNLC3lHE(this.eszJ2B0a, "deregister_call_biometric_detection_error", Oj.MY3jR.SYSTEM_DEVICE_BIOAUTH_DETECTION_ERROR);
                MoneyTransferImplProvider.bzHsCEa(this.aXYSYCVY, this.eLbhX59K);
            }

            @Override // net.one97.paytm.pluginupi.common.utils.MY3jR.InterfaceC1878MY3jR
            public void eszJ2B0a() {
                MoneyTransferImplProvider.bzHsCEa(this.aXYSYCVY, this.eLbhX59K);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(UpiMultiPspProfileResponse upiMultiPspProfileResponse, Context context, AtomicBoolean atomicBoolean, MoneyTransferImplProvider moneyTransferImplProvider, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$response = upiMultiPspProfileResponse;
            this.$appContext = context;
            this.$completionGuard = atomicBoolean;
            this.this$0 = moneyTransferImplProvider;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$response, this.$appContext, this.$completionGuard, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            UpiRespDetails upiRespDetails;
            UpiProfileDetail upiProfileDetail;
            ArrayList<UpiMultiPspBankAccount> upiMultiPspBankAccounts;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                UpiMultiPspProfileResponse upiMultiPspProfileResponse = this.$response;
                if (upiMultiPspProfileResponse != null && (upiRespDetails = upiMultiPspProfileResponse.getUpiRespDetails()) != null && (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) != null && (upiMultiPspBankAccounts = upiProfileDetail.getUpiMultiPspBankAccounts()) != null && !upiMultiPspBankAccounts.isEmpty()) {
                    Iterator<T> it2 = upiMultiPspBankAccounts.iterator();
                    while (it2.hasNext()) {
                        Map<String, UpiBankPspDetail> pspWiseLinkedDetails = ((UpiMultiPspBankAccount) it2.next()).getPspWiseLinkedDetails();
                        if (pspWiseLinkedDetails != null && !pspWiseLinkedDetails.isEmpty()) {
                            Iterator<Map.Entry<String, UpiBankPspDetail>> it3 = pspWiseLinkedDetails.entrySet().iterator();
                            while (it3.hasNext()) {
                                if (Intrinsics.areEqual(it3.next().getValue().getBioAuthStatus(), Hj.NUIvmoc.eszJ2B0a.uTIfLNK0())) {
                                    net.one97.paytm.pluginupi.common.utils.MY3jR mY3jR = net.one97.paytm.pluginupi.common.utils.MY3jR.eszJ2B0a;
                                    Context context = this.$appContext;
                                    Intrinsics.checkNotNull(context);
                                    if (!mY3jR.rjljd6i(context)) {
                                        MoneyTransferImplProvider.jNLC3lHE(this.$appContext, "deregister_call_from_home_profile", Oj.MY3jR.SYSTEM_DEREGISTER_AUTO_PROFILE);
                                        MoneyTransferImplProvider.bzHsCEa(this.$completionGuard, this.this$0);
                                        return Unit.INSTANCE;
                                    }
                                    Context context2 = this.$appContext;
                                    Intrinsics.checkNotNull(context2);
                                    mY3jR.zDWsfFRp(context2, new MY3jR(this.$appContext, this.$completionGuard, this.this$0));
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                    }
                }
                MoneyTransferImplProvider.bzHsCEa(this.$completionGuard, this.this$0);
                return Unit.INSTANCE;
            } catch (Exception e10) {
                e10.getMessage();
                MoneyTransferImplProvider.bzHsCEa(this.$completionGuard, this.this$0);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class W7Cnq5 implements ip.MY3jR.AAnYcst {
        public W7Cnq5() {
        }

        @Override // ip.MY3jR.AAnYcst
        public void aXYSYCVY(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            MoneyTransferImplProvider.this.yRhi0ouT("startCheckStatusApiCall", "onPending()");
            Pair pairKOOHmYh = MoneyTransferImplProvider.this.kOOHmYh(sFMiYa);
            String strZlPyDfl = (String) pairKOOHmYh.component1();
            String str = (String) pairKOOHmYh.component2();
            MoneyTransferImplProvider moneyTransferImplProvider = MoneyTransferImplProvider.this;
            String strDhljW = moneyTransferImplProvider.dhljW();
            if (strZlPyDfl == null) {
                strZlPyDfl = MoneyTransferImplProvider.this.zlPyDfl();
            }
            MoneyTransferImplProvider.zgyCN88q(moneyTransferImplProvider, null, strDhljW, strZlPyDfl, str, 1, null);
        }

        @Override // ip.MY3jR.AAnYcst
        public void eszJ2B0a(net.one97.paytm.pluginupi.common.model.SFMiYa sFMiYa) {
            MoneyTransferImplProvider.this.yRhi0ouT("startCheckStatusApiCall", "onSuccess()");
            Pair pairKOOHmYh = MoneyTransferImplProvider.this.kOOHmYh(sFMiYa);
            String strOFBLnx7 = (String) pairKOOHmYh.component1();
            String str = (String) pairKOOHmYh.component2();
            MoneyTransferImplProvider moneyTransferImplProvider = MoneyTransferImplProvider.this;
            String strDhljW = moneyTransferImplProvider.dhljW();
            if (strOFBLnx7 == null) {
                strOFBLnx7 = MoneyTransferImplProvider.this.oFBLnx7();
            }
            MoneyTransferImplProvider.zgyCN88q(moneyTransferImplProvider, null, strDhljW, strOFBLnx7, str, 1, null);
        }

        @Override // ip.MY3jR.AAnYcst
        public void onError(net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
            String string;
            NetworkResponse networkResponse;
            byte[] data;
            MoneyTransferImplProvider.this.yRhi0ouT("startCheckStatusApiCall", "onError()");
            if (n1vNRFSd == null || (networkResponse = n1vNRFSd.networkResponse) == null || (data = networkResponse.data) == null) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("respCode", n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null);
                jsonObject.addProperty("respMessage", n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null);
                string = jsonObject.toString();
                Intrinsics.checkNotNull(string);
            } else {
                Intrinsics.checkNotNullExpressionValue(data, "data");
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                string = new String(data, UTF_8);
            }
            String str = string;
            MoneyTransferImplProvider moneyTransferImplProvider = MoneyTransferImplProvider.this;
            MoneyTransferImplProvider.zgyCN88q(moneyTransferImplProvider, null, moneyTransferImplProvider.dhljW(), MoneyTransferImplProvider.this.wZvYQ(), str, 1, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class XbU7b implements Df.AAnYcst {
        public final /* synthetic */ UpiLiteTxnBridgeData aXYSYCVY;

        public XbU7b(UpiLiteTxnBridgeData upiLiteTxnBridgeData) {
            this.aXYSYCVY = upiLiteTxnBridgeData;
        }

        @Override // Df.AAnYcst
        public void onError(NetworkResponse networkResponse) {
            String string;
            byte[] data;
            MoneyTransferImplProvider.this.yRhi0ouT("startCallLitePayApiCall", "onError() -> " + networkResponse);
            if (networkResponse == null || (data = networkResponse.data) == null) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("respCode", networkResponse != null ? Integer.valueOf(networkResponse.statusCode).toString() : null);
                string = jsonObject.toString();
                Intrinsics.checkNotNull(string);
            } else {
                Intrinsics.checkNotNullExpressionValue(data, "data");
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                string = new String(data, UTF_8);
            }
            String str = string;
            MoneyTransferImplProvider moneyTransferImplProvider = MoneyTransferImplProvider.this;
            MoneyTransferImplProvider.zgyCN88q(moneyTransferImplProvider, null, moneyTransferImplProvider.htsFy(), MoneyTransferImplProvider.this.wZvYQ(), str, 1, null);
        }

        @Override // Df.AAnYcst
        public void onSuccess(CommonPayResponseModel commonPayResponseModel) {
            MoneyTransferImplProvider.this.yRhi0ouT("startCallLitePayApiCall", "invalid case = onSuccess(response: CommonPayResponseModel?)");
        }

        @Override // Df.AAnYcst
        public void onSuccess(LitePayResponseModel litePayResponseModel) {
            String strWZvYQ;
            MoneyTransferImplProvider.this.yRhi0ouT("startCallLitePayApiCall", "onSuccess() -> " + litePayResponseModel);
            if (litePayResponseModel != null) {
                litePayResponseModel.setNetworkResponse(null);
            }
            if (litePayResponseModel == null || !(Intrinsics.areEqual(litePayResponseModel.getRespCode(), "92") || Intrinsics.areEqual(litePayResponseModel.getRespCode(), "91") || Intrinsics.areEqual(litePayResponseModel.getRespCode(), "RB"))) {
                MoneyTransferImplProvider moneyTransferImplProvider = MoneyTransferImplProvider.this;
                String strHtsFy = moneyTransferImplProvider.htsFy();
                if (litePayResponseModel == null || (strWZvYQ = litePayResponseModel.getStatus()) == null) {
                    strWZvYQ = MoneyTransferImplProvider.this.wZvYQ();
                }
                MoneyTransferImplProvider.zgyCN88q(moneyTransferImplProvider, null, strHtsFy, strWZvYQ, MoneyTransferImplProvider.this.supclA(litePayResponseModel), 1, null);
                MoneyTransferImplProvider.this.yRhi0ouT("startCallLitePayApiCall", "onSuccess() -> response == null\n|| response.txnId.isNullOrBlank()\n || response.respCode != 92");
                return;
            }
            MoneyTransferImplProvider moneyTransferImplProvider2 = MoneyTransferImplProvider.this;
            String strHtsFy2 = moneyTransferImplProvider2.htsFy();
            String status = litePayResponseModel.getStatus();
            if (status == null) {
                status = MoneyTransferImplProvider.this.zlPyDfl();
            }
            MoneyTransferImplProvider.zgyCN88q(moneyTransferImplProvider2, null, strHtsFy2, status, MoneyTransferImplProvider.this.supclA(litePayResponseModel), 1, null);
            MoneyTransferImplProvider.this.yRhi0ouT("startCallLitePayApiCall", "onSuccess() -> starting startCheckStatusApiCall()");
            MoneyTransferImplProvider moneyTransferImplProvider3 = MoneyTransferImplProvider.this;
            String checkStatusPolling = this.aXYSYCVY.getCheckStatusPolling();
            Intrinsics.checkNotNull(checkStatusPolling);
            String txnId = this.aXYSYCVY.getTxnId();
            Intrinsics.checkNotNull(txnId);
            moneyTransferImplProvider3.asrpyB(checkStatusPolling, txnId);
        }

        @Override // Df.AAnYcst
        public void onSuccess(MandateResponse mandateResponse) {
            MoneyTransferImplProvider.this.yRhi0ouT("startCallLitePayApiCall", "invalid case = onSuccess(response: MandateResponse?)");
        }
    }

    public static final void bzHsCEa(AtomicBoolean atomicBoolean, MoneyTransferImplProvider moneyTransferImplProvider) {
        if (atomicBoolean.compareAndSet(false, true)) {
            moneyTransferImplProvider.isBioAuthValidationInFlight.set(false);
        }
    }

    public static final Unit cNOKsX(Function0 function0, final MoneyTransferImplProvider moneyTransferImplProvider, final UpiLiteTxnBridgeData upiLiteTxnBridgeData, final String str, final net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, final boolean z10, final Map map) {
        function0.invoke();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: net.one97.paytm.moneytransfer.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                MoneyTransferImplProvider.u4hrVG5i(this.njNibPNp, str, n1vNRFSd, z10, map, upiLiteTxnBridgeData);
            }
        }, 1000L);
        return Unit.INSTANCE;
    }

    public static final String ceTXybVl() {
        return "litePayDebitApiStatus";
    }

    public static final void cn2fu() {
        INSTANCE.aXYSYCVY();
    }

    public static final String d3penA() {
        return "litePayTxnStatus";
    }

    public static final String egsKh() {
        return "fetchArqcStatus";
    }

    public static final String f4bPf() {
        return "PENDING";
    }

    public static final Unit gOqrBax(Context context, AtomicBoolean atomicBoolean, MoneyTransferImplProvider moneyTransferImplProvider, UpiMultiPspProfileResponse upiMultiPspProfileResponse, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new RFQ3AA8(upiMultiPspProfileResponse, context, atomicBoolean, moneyTransferImplProvider, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final void jNLC3lHE(Context context, String str, Oj.MY3jR mY3jR) {
        Ik.XbU7b xbU7b = new Ik.XbU7b();
        Intrinsics.checkNotNull(context);
        xbU7b.qLLw0g(context, true, false, null, null, str, "HOME", mY3jR, null);
    }

    public static final String myMyVU() {
        return "SUCCESS";
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, com.paytm.integrity.securitymonitor.DeviceIntegrityObserver] */
    public static final void pIeOLUO0(Ref.ObjectRef objectRef, PaytmActivity paytmActivity) {
        objectRef.element = DeviceIntegrityObserver.INSTANCE.init(paytmActivity, net.one97.paytm.pluginupi.common.utils.Gyx10a.eszJ2B0a.sMxPLer(paytmActivity));
    }

    public static final void u4hrVG5i(MoneyTransferImplProvider moneyTransferImplProvider, String str, net.one97.paytm.pluginupi.common.network.N1vNRFSd n1vNRFSd, boolean z10, Map map, UpiLiteTxnBridgeData upiLiteTxnBridgeData) {
        moneyTransferImplProvider.yRhi0ouT("startH5LiteTxnFlow", "arqc recieved -> " + str);
        if (str != null && !StringsKt.isBlank(str)) {
            zgyCN88q(moneyTransferImplProvider, null, moneyTransferImplProvider.akPTh9t(), moneyTransferImplProvider.oFBLnx7(), null, 1, null);
            moneyTransferImplProvider.ax4dV(upiLiteTxnBridgeData, str);
            return;
        }
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("respCode", n1vNRFSd != null ? n1vNRFSd.getmErrorCode() : null);
            jsonObject.addProperty("respMessage", n1vNRFSd != null ? n1vNRFSd.getAlertMessage() : null);
            jsonObject.addProperty("suppressError", Boolean.valueOf(z10));
            JsonObject jsonObjectELbhX59K = INSTANCE.eLbhX59K(map);
            if (jsonObjectELbhX59K != null) {
                jsonObject.add("additionalMetadata", jsonObjectELbhX59K);
            }
            zgyCN88q(moneyTransferImplProvider, null, moneyTransferImplProvider.akPTh9t(), moneyTransferImplProvider.wZvYQ(), jsonObject.toString(), 1, null);
        } catch (Exception e10) {
            moneyTransferImplProvider.yRhi0ouT("startH5LiteTxnFlow", "error in parsing error data -> " + e10.getLocalizedMessage());
        }
    }

    public static final String z3luKc() {
        return "FAILURE";
    }

    public static /* synthetic */ void zgyCN88q(MoneyTransferImplProvider moneyTransferImplProvider, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "liteTxn";
        }
        moneyTransferImplProvider.pGHyP(str, str2, str3, str4);
    }

    public final void aB0u11(Context context) {
        if (this.processLifecycleJob != null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        net.one97.paytm.app.MY3jR processLifecycleFlowProvider = CJRJarvisApplication.INSTANCE.aXYSYCVY().getProcessLifecycleFlowProvider();
        if (processLifecycleFlowProvider == null) {
            return;
        }
        this.processLifecycleJob = kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new GU39Hcg(processLifecycleFlowProvider, this, applicationContext, null), 3, null);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public boolean aXYSYCVY(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return net.one97.paytm.chat.Gyx10a.eszJ2B0a.zPJpxWz(featureName, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER);
    }

    public void ajI4U(Context context, String mandateData, String flowName, Be.RFQ3AA8 autoPayH5Callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mandateData, "mandateData");
        Intrinsics.checkNotNullParameter(autoPayH5Callback, "autoPayH5Callback");
        context.startActivity(MTPostTxnV2.INSTANCE.aXYSYCVY(context, mandateData, flowName, autoPayH5Callback));
        try {
            Activity activity = (Activity) context;
            if (!Intrinsics.areEqual(flowName, "AioSDK") && !Intrinsics.areEqual(flowName, "LitePlugin")) {
                return;
            }
            activity.finish();
        } catch (Exception e10) {
            e10.getLocalizedMessage();
        }
    }

    public final String akPTh9t() {
        return (String) this.FETCH_ARQC_STATUS.getValue();
    }

    public final void asrpyB(String pollingConfig, String txnId) {
        yRhi0ouT("startCheckStatusApiCall", "starting check status api call");
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        MTSDKInteractor.eszJ2B0a.eImdmIyv(getApplicationContext(), new p332kp.MY3jR(pollingConfig, net.one97.paytm.pluginupi.common.network.LNd998w.AXWzg4r.oZ7qYn(true, false, false, false, 12, null), txnId, false, "H5Page", "H5LiteTxn", 8, null), CJRCommonNetworkCall.VerticalId.f809H5, w7Cnq5);
    }

    public final void ax4dV(UpiLiteTxnBridgeData txnBridgeData, String arqc) {
        yRhi0ouT("startCallLitePayApiCall", "starting lite pay call");
        MTSDKInteractor.eszJ2B0a.c1pvtY(getApplicationContext(), pXVfQS(txnBridgeData, arqc), new XbU7b(txnBridgeData), CJRCommonNetworkCall.VerticalId.f809H5);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0204 A[Catch: Exception -> 0x020a, TRY_LEAVE, TryCatch #1 {Exception -> 0x020a, blocks: (B:86:0x01b9, B:87:0x01c2, B:89:0x01cc, B:90:0x01d0, B:92:0x01da, B:93:0x01de, B:95:0x01e8, B:96:0x01ec, B:98:0x01f6, B:99:0x01fa, B:101:0x0204), top: B:250:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x020d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0212  */
    /* JADX WARN: Code duplicated, block: B:110:0x0221 A[Catch: Exception -> 0x026a, TryCatch #0 {Exception -> 0x026a, blocks: (B:108:0x0213, B:110:0x0221, B:111:0x0225, B:113:0x022f, B:114:0x0233, B:116:0x023d, B:117:0x0241, B:119:0x024b, B:120:0x024f, B:122:0x0259, B:123:0x025d, B:125:0x0267), top: B:249:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0225 A[Catch: Exception -> 0x026a, TryCatch #0 {Exception -> 0x026a, blocks: (B:108:0x0213, B:110:0x0221, B:111:0x0225, B:113:0x022f, B:114:0x0233, B:116:0x023d, B:117:0x0241, B:119:0x024b, B:120:0x024f, B:122:0x0259, B:123:0x025d, B:125:0x0267), top: B:249:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x022f A[Catch: Exception -> 0x026a, TryCatch #0 {Exception -> 0x026a, blocks: (B:108:0x0213, B:110:0x0221, B:111:0x0225, B:113:0x022f, B:114:0x0233, B:116:0x023d, B:117:0x0241, B:119:0x024b, B:120:0x024f, B:122:0x0259, B:123:0x025d, B:125:0x0267), top: B:249:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0233 A[Catch: Exception -> 0x026a, TryCatch #0 {Exception -> 0x026a, blocks: (B:108:0x0213, B:110:0x0221, B:111:0x0225, B:113:0x022f, B:114:0x0233, B:116:0x023d, B:117:0x0241, B:119:0x024b, B:120:0x024f, B:122:0x0259, B:123:0x025d, B:125:0x0267), top: B:249:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x023d A[Catch: Exception -> 0x026a, TryCatch #0 {Exception -> 0x026a, blocks: (B:108:0x0213, B:110:0x0221, B:111:0x0225, B:113:0x022f, B:114:0x0233, B:116:0x023d, B:117:0x0241, B:119:0x024b, B:120:0x024f, B:122:0x0259, B:123:0x025d, B:125:0x0267), top: B:249:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0241 A[Catch: Exception -> 0x026a, TryCatch #0 {Exception -> 0x026a, blocks: (B:108:0x0213, B:110:0x0221, B:111:0x0225, B:113:0x022f, B:114:0x0233, B:116:0x023d, B:117:0x0241, B:119:0x024b, B:120:0x024f, B:122:0x0259, B:123:0x025d, B:125:0x0267), top: B:249:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x024b A[Catch: Exception -> 0x026a, TryCatch #0 {Exception -> 0x026a, blocks: (B:108:0x0213, B:110:0x0221, B:111:0x0225, B:113:0x022f, B:114:0x0233, B:116:0x023d, B:117:0x0241, B:119:0x024b, B:120:0x024f, B:122:0x0259, B:123:0x025d, B:125:0x0267), top: B:249:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x024f A[Catch: Exception -> 0x026a, TryCatch #0 {Exception -> 0x026a, blocks: (B:108:0x0213, B:110:0x0221, B:111:0x0225, B:113:0x022f, B:114:0x0233, B:116:0x023d, B:117:0x0241, B:119:0x024b, B:120:0x024f, B:122:0x0259, B:123:0x025d, B:125:0x0267), top: B:249:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x0259 A[Catch: Exception -> 0x026a, TryCatch #0 {Exception -> 0x026a, blocks: (B:108:0x0213, B:110:0x0221, B:111:0x0225, B:113:0x022f, B:114:0x0233, B:116:0x023d, B:117:0x0241, B:119:0x024b, B:120:0x024f, B:122:0x0259, B:123:0x025d, B:125:0x0267), top: B:249:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x025d A[Catch: Exception -> 0x026a, TryCatch #0 {Exception -> 0x026a, blocks: (B:108:0x0213, B:110:0x0221, B:111:0x0225, B:113:0x022f, B:114:0x0233, B:116:0x023d, B:117:0x0241, B:119:0x024b, B:120:0x024f, B:122:0x0259, B:123:0x025d, B:125:0x0267), top: B:249:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0267 A[Catch: Exception -> 0x026a, TRY_LEAVE, TryCatch #0 {Exception -> 0x026a, blocks: (B:108:0x0213, B:110:0x0221, B:111:0x0225, B:113:0x022f, B:114:0x0233, B:116:0x023d, B:117:0x0241, B:119:0x024b, B:120:0x024f, B:122:0x0259, B:123:0x025d, B:125:0x0267), top: B:249:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x027b A[Catch: Exception -> 0x02c9, TRY_ENTER, TryCatch #2 {Exception -> 0x02c9, blocks: (B:126:0x026a, B:129:0x027b, B:130:0x0284, B:132:0x028e, B:133:0x0292, B:135:0x029c, B:136:0x02a0, B:138:0x02aa, B:139:0x02ae, B:141:0x02b8, B:142:0x02bc, B:144:0x02c6), top: B:251:0x026a }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0284 A[Catch: Exception -> 0x02c9, TryCatch #2 {Exception -> 0x02c9, blocks: (B:126:0x026a, B:129:0x027b, B:130:0x0284, B:132:0x028e, B:133:0x0292, B:135:0x029c, B:136:0x02a0, B:138:0x02aa, B:139:0x02ae, B:141:0x02b8, B:142:0x02bc, B:144:0x02c6), top: B:251:0x026a }] */
    /* JADX WARN: Code duplicated, block: B:132:0x028e A[Catch: Exception -> 0x02c9, TryCatch #2 {Exception -> 0x02c9, blocks: (B:126:0x026a, B:129:0x027b, B:130:0x0284, B:132:0x028e, B:133:0x0292, B:135:0x029c, B:136:0x02a0, B:138:0x02aa, B:139:0x02ae, B:141:0x02b8, B:142:0x02bc, B:144:0x02c6), top: B:251:0x026a }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0292 A[Catch: Exception -> 0x02c9, TryCatch #2 {Exception -> 0x02c9, blocks: (B:126:0x026a, B:129:0x027b, B:130:0x0284, B:132:0x028e, B:133:0x0292, B:135:0x029c, B:136:0x02a0, B:138:0x02aa, B:139:0x02ae, B:141:0x02b8, B:142:0x02bc, B:144:0x02c6), top: B:251:0x026a }] */
    /* JADX WARN: Code duplicated, block: B:135:0x029c A[Catch: Exception -> 0x02c9, TryCatch #2 {Exception -> 0x02c9, blocks: (B:126:0x026a, B:129:0x027b, B:130:0x0284, B:132:0x028e, B:133:0x0292, B:135:0x029c, B:136:0x02a0, B:138:0x02aa, B:139:0x02ae, B:141:0x02b8, B:142:0x02bc, B:144:0x02c6), top: B:251:0x026a }] */
    /* JADX WARN: Code duplicated, block: B:136:0x02a0 A[Catch: Exception -> 0x02c9, TryCatch #2 {Exception -> 0x02c9, blocks: (B:126:0x026a, B:129:0x027b, B:130:0x0284, B:132:0x028e, B:133:0x0292, B:135:0x029c, B:136:0x02a0, B:138:0x02aa, B:139:0x02ae, B:141:0x02b8, B:142:0x02bc, B:144:0x02c6), top: B:251:0x026a }] */
    /* JADX WARN: Code duplicated, block: B:138:0x02aa A[Catch: Exception -> 0x02c9, TryCatch #2 {Exception -> 0x02c9, blocks: (B:126:0x026a, B:129:0x027b, B:130:0x0284, B:132:0x028e, B:133:0x0292, B:135:0x029c, B:136:0x02a0, B:138:0x02aa, B:139:0x02ae, B:141:0x02b8, B:142:0x02bc, B:144:0x02c6), top: B:251:0x026a }] */
    /* JADX WARN: Code duplicated, block: B:139:0x02ae A[Catch: Exception -> 0x02c9, TryCatch #2 {Exception -> 0x02c9, blocks: (B:126:0x026a, B:129:0x027b, B:130:0x0284, B:132:0x028e, B:133:0x0292, B:135:0x029c, B:136:0x02a0, B:138:0x02aa, B:139:0x02ae, B:141:0x02b8, B:142:0x02bc, B:144:0x02c6), top: B:251:0x026a }] */
    /* JADX WARN: Code duplicated, block: B:141:0x02b8 A[Catch: Exception -> 0x02c9, TryCatch #2 {Exception -> 0x02c9, blocks: (B:126:0x026a, B:129:0x027b, B:130:0x0284, B:132:0x028e, B:133:0x0292, B:135:0x029c, B:136:0x02a0, B:138:0x02aa, B:139:0x02ae, B:141:0x02b8, B:142:0x02bc, B:144:0x02c6), top: B:251:0x026a }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02bc A[Catch: Exception -> 0x02c9, TryCatch #2 {Exception -> 0x02c9, blocks: (B:126:0x026a, B:129:0x027b, B:130:0x0284, B:132:0x028e, B:133:0x0292, B:135:0x029c, B:136:0x02a0, B:138:0x02aa, B:139:0x02ae, B:141:0x02b8, B:142:0x02bc, B:144:0x02c6), top: B:251:0x026a }] */
    /* JADX WARN: Code duplicated, block: B:144:0x02c6 A[Catch: Exception -> 0x02c9, TRY_LEAVE, TryCatch #2 {Exception -> 0x02c9, blocks: (B:126:0x026a, B:129:0x027b, B:130:0x0284, B:132:0x028e, B:133:0x0292, B:135:0x029c, B:136:0x02a0, B:138:0x02aa, B:139:0x02ae, B:141:0x02b8, B:142:0x02bc, B:144:0x02c6), top: B:251:0x026a }] */
    /* JADX WARN: Code duplicated, block: B:147:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e5 A[Catch: Exception -> 0x0337, TRY_ENTER, TryCatch #4 {Exception -> 0x0337, blocks: (B:152:0x02e5, B:154:0x02ea, B:156:0x02f4, B:159:0x02fb, B:161:0x0305, B:162:0x0309, B:164:0x0313, B:165:0x0317, B:167:0x0321, B:168:0x0325, B:170:0x032f), top: B:254:0x02e3 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x02ea A[Catch: Exception -> 0x0337, TryCatch #4 {Exception -> 0x0337, blocks: (B:152:0x02e5, B:154:0x02ea, B:156:0x02f4, B:159:0x02fb, B:161:0x0305, B:162:0x0309, B:164:0x0313, B:165:0x0317, B:167:0x0321, B:168:0x0325, B:170:0x032f), top: B:254:0x02e3 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x02f4 A[Catch: Exception -> 0x0337, TryCatch #4 {Exception -> 0x0337, blocks: (B:152:0x02e5, B:154:0x02ea, B:156:0x02f4, B:159:0x02fb, B:161:0x0305, B:162:0x0309, B:164:0x0313, B:165:0x0317, B:167:0x0321, B:168:0x0325, B:170:0x032f), top: B:254:0x02e3 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:159:0x02fb A[Catch: Exception -> 0x0337, TryCatch #4 {Exception -> 0x0337, blocks: (B:152:0x02e5, B:154:0x02ea, B:156:0x02f4, B:159:0x02fb, B:161:0x0305, B:162:0x0309, B:164:0x0313, B:165:0x0317, B:167:0x0321, B:168:0x0325, B:170:0x032f), top: B:254:0x02e3 }] */
    /* JADX WARN: Code duplicated, block: B:161:0x0305 A[Catch: Exception -> 0x0337, TryCatch #4 {Exception -> 0x0337, blocks: (B:152:0x02e5, B:154:0x02ea, B:156:0x02f4, B:159:0x02fb, B:161:0x0305, B:162:0x0309, B:164:0x0313, B:165:0x0317, B:167:0x0321, B:168:0x0325, B:170:0x032f), top: B:254:0x02e3 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0309 A[Catch: Exception -> 0x0337, TryCatch #4 {Exception -> 0x0337, blocks: (B:152:0x02e5, B:154:0x02ea, B:156:0x02f4, B:159:0x02fb, B:161:0x0305, B:162:0x0309, B:164:0x0313, B:165:0x0317, B:167:0x0321, B:168:0x0325, B:170:0x032f), top: B:254:0x02e3 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0313 A[Catch: Exception -> 0x0337, TryCatch #4 {Exception -> 0x0337, blocks: (B:152:0x02e5, B:154:0x02ea, B:156:0x02f4, B:159:0x02fb, B:161:0x0305, B:162:0x0309, B:164:0x0313, B:165:0x0317, B:167:0x0321, B:168:0x0325, B:170:0x032f), top: B:254:0x02e3 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0317 A[Catch: Exception -> 0x0337, TryCatch #4 {Exception -> 0x0337, blocks: (B:152:0x02e5, B:154:0x02ea, B:156:0x02f4, B:159:0x02fb, B:161:0x0305, B:162:0x0309, B:164:0x0313, B:165:0x0317, B:167:0x0321, B:168:0x0325, B:170:0x032f), top: B:254:0x02e3 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0321 A[Catch: Exception -> 0x0337, TryCatch #4 {Exception -> 0x0337, blocks: (B:152:0x02e5, B:154:0x02ea, B:156:0x02f4, B:159:0x02fb, B:161:0x0305, B:162:0x0309, B:164:0x0313, B:165:0x0317, B:167:0x0321, B:168:0x0325, B:170:0x032f), top: B:254:0x02e3 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0325 A[Catch: Exception -> 0x0337, TryCatch #4 {Exception -> 0x0337, blocks: (B:152:0x02e5, B:154:0x02ea, B:156:0x02f4, B:159:0x02fb, B:161:0x0305, B:162:0x0309, B:164:0x0313, B:165:0x0317, B:167:0x0321, B:168:0x0325, B:170:0x032f), top: B:254:0x02e3 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x032f A[Catch: Exception -> 0x0337, TRY_LEAVE, TryCatch #4 {Exception -> 0x0337, blocks: (B:152:0x02e5, B:154:0x02ea, B:156:0x02f4, B:159:0x02fb, B:161:0x0305, B:162:0x0309, B:164:0x0313, B:165:0x0317, B:167:0x0321, B:168:0x0325, B:170:0x032f), top: B:254:0x02e3 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x034b A[Catch: Exception -> 0x039a, TRY_ENTER, TryCatch #7 {Exception -> 0x039a, blocks: (B:178:0x034b, B:179:0x034f, B:181:0x0359, B:184:0x0360, B:186:0x036a, B:187:0x036e, B:189:0x0378, B:190:0x037c, B:192:0x0386, B:193:0x038a, B:195:0x0394), top: B:260:0x0349 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x034f A[Catch: Exception -> 0x039a, TryCatch #7 {Exception -> 0x039a, blocks: (B:178:0x034b, B:179:0x034f, B:181:0x0359, B:184:0x0360, B:186:0x036a, B:187:0x036e, B:189:0x0378, B:190:0x037c, B:192:0x0386, B:193:0x038a, B:195:0x0394), top: B:260:0x0349 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0359 A[Catch: Exception -> 0x039a, TryCatch #7 {Exception -> 0x039a, blocks: (B:178:0x034b, B:179:0x034f, B:181:0x0359, B:184:0x0360, B:186:0x036a, B:187:0x036e, B:189:0x0378, B:190:0x037c, B:192:0x0386, B:193:0x038a, B:195:0x0394), top: B:260:0x0349 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x035f  */
    /* JADX WARN: Code duplicated, block: B:184:0x0360 A[Catch: Exception -> 0x039a, TryCatch #7 {Exception -> 0x039a, blocks: (B:178:0x034b, B:179:0x034f, B:181:0x0359, B:184:0x0360, B:186:0x036a, B:187:0x036e, B:189:0x0378, B:190:0x037c, B:192:0x0386, B:193:0x038a, B:195:0x0394), top: B:260:0x0349 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x036a A[Catch: Exception -> 0x039a, TryCatch #7 {Exception -> 0x039a, blocks: (B:178:0x034b, B:179:0x034f, B:181:0x0359, B:184:0x0360, B:186:0x036a, B:187:0x036e, B:189:0x0378, B:190:0x037c, B:192:0x0386, B:193:0x038a, B:195:0x0394), top: B:260:0x0349 }] */
    /* JADX WARN: Code duplicated, block: B:187:0x036e A[Catch: Exception -> 0x039a, TryCatch #7 {Exception -> 0x039a, blocks: (B:178:0x034b, B:179:0x034f, B:181:0x0359, B:184:0x0360, B:186:0x036a, B:187:0x036e, B:189:0x0378, B:190:0x037c, B:192:0x0386, B:193:0x038a, B:195:0x0394), top: B:260:0x0349 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0378 A[Catch: Exception -> 0x039a, TryCatch #7 {Exception -> 0x039a, blocks: (B:178:0x034b, B:179:0x034f, B:181:0x0359, B:184:0x0360, B:186:0x036a, B:187:0x036e, B:189:0x0378, B:190:0x037c, B:192:0x0386, B:193:0x038a, B:195:0x0394), top: B:260:0x0349 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x037c A[Catch: Exception -> 0x039a, TryCatch #7 {Exception -> 0x039a, blocks: (B:178:0x034b, B:179:0x034f, B:181:0x0359, B:184:0x0360, B:186:0x036a, B:187:0x036e, B:189:0x0378, B:190:0x037c, B:192:0x0386, B:193:0x038a, B:195:0x0394), top: B:260:0x0349 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0386 A[Catch: Exception -> 0x039a, TryCatch #7 {Exception -> 0x039a, blocks: (B:178:0x034b, B:179:0x034f, B:181:0x0359, B:184:0x0360, B:186:0x036a, B:187:0x036e, B:189:0x0378, B:190:0x037c, B:192:0x0386, B:193:0x038a, B:195:0x0394), top: B:260:0x0349 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x038a A[Catch: Exception -> 0x039a, TryCatch #7 {Exception -> 0x039a, blocks: (B:178:0x034b, B:179:0x034f, B:181:0x0359, B:184:0x0360, B:186:0x036a, B:187:0x036e, B:189:0x0378, B:190:0x037c, B:192:0x0386, B:193:0x038a, B:195:0x0394), top: B:260:0x0349 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x0394 A[Catch: Exception -> 0x039a, TRY_LEAVE, TryCatch #7 {Exception -> 0x039a, blocks: (B:178:0x034b, B:179:0x034f, B:181:0x0359, B:184:0x0360, B:186:0x036a, B:187:0x036e, B:189:0x0378, B:190:0x037c, B:192:0x0386, B:193:0x038a, B:195:0x0394), top: B:260:0x0349 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x03ac A[Catch: Exception -> 0x03fb, TRY_ENTER, TryCatch #6 {Exception -> 0x03fb, blocks: (B:199:0x039b, B:202:0x03ac, B:203:0x03b0, B:205:0x03ba, B:209:0x03c4, B:211:0x03ce, B:212:0x03d2, B:214:0x03dc, B:215:0x03e0, B:217:0x03ea, B:218:0x03ee, B:220:0x03f8), top: B:258:0x039b }] */
    /* JADX WARN: Code duplicated, block: B:203:0x03b0 A[Catch: Exception -> 0x03fb, TryCatch #6 {Exception -> 0x03fb, blocks: (B:199:0x039b, B:202:0x03ac, B:203:0x03b0, B:205:0x03ba, B:209:0x03c4, B:211:0x03ce, B:212:0x03d2, B:214:0x03dc, B:215:0x03e0, B:217:0x03ea, B:218:0x03ee, B:220:0x03f8), top: B:258:0x039b }] */
    /* JADX WARN: Code duplicated, block: B:205:0x03ba A[Catch: Exception -> 0x03fb, TryCatch #6 {Exception -> 0x03fb, blocks: (B:199:0x039b, B:202:0x03ac, B:203:0x03b0, B:205:0x03ba, B:209:0x03c4, B:211:0x03ce, B:212:0x03d2, B:214:0x03dc, B:215:0x03e0, B:217:0x03ea, B:218:0x03ee, B:220:0x03f8), top: B:258:0x039b }] */
    /* JADX WARN: Code duplicated, block: B:207:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:208:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:209:0x03c4 A[Catch: Exception -> 0x03fb, TryCatch #6 {Exception -> 0x03fb, blocks: (B:199:0x039b, B:202:0x03ac, B:203:0x03b0, B:205:0x03ba, B:209:0x03c4, B:211:0x03ce, B:212:0x03d2, B:214:0x03dc, B:215:0x03e0, B:217:0x03ea, B:218:0x03ee, B:220:0x03f8), top: B:258:0x039b }] */
    /* JADX WARN: Code duplicated, block: B:211:0x03ce A[Catch: Exception -> 0x03fb, TryCatch #6 {Exception -> 0x03fb, blocks: (B:199:0x039b, B:202:0x03ac, B:203:0x03b0, B:205:0x03ba, B:209:0x03c4, B:211:0x03ce, B:212:0x03d2, B:214:0x03dc, B:215:0x03e0, B:217:0x03ea, B:218:0x03ee, B:220:0x03f8), top: B:258:0x039b }] */
    /* JADX WARN: Code duplicated, block: B:212:0x03d2 A[Catch: Exception -> 0x03fb, TryCatch #6 {Exception -> 0x03fb, blocks: (B:199:0x039b, B:202:0x03ac, B:203:0x03b0, B:205:0x03ba, B:209:0x03c4, B:211:0x03ce, B:212:0x03d2, B:214:0x03dc, B:215:0x03e0, B:217:0x03ea, B:218:0x03ee, B:220:0x03f8), top: B:258:0x039b }] */
    /* JADX WARN: Code duplicated, block: B:214:0x03dc A[Catch: Exception -> 0x03fb, TryCatch #6 {Exception -> 0x03fb, blocks: (B:199:0x039b, B:202:0x03ac, B:203:0x03b0, B:205:0x03ba, B:209:0x03c4, B:211:0x03ce, B:212:0x03d2, B:214:0x03dc, B:215:0x03e0, B:217:0x03ea, B:218:0x03ee, B:220:0x03f8), top: B:258:0x039b }] */
    /* JADX WARN: Code duplicated, block: B:215:0x03e0 A[Catch: Exception -> 0x03fb, TryCatch #6 {Exception -> 0x03fb, blocks: (B:199:0x039b, B:202:0x03ac, B:203:0x03b0, B:205:0x03ba, B:209:0x03c4, B:211:0x03ce, B:212:0x03d2, B:214:0x03dc, B:215:0x03e0, B:217:0x03ea, B:218:0x03ee, B:220:0x03f8), top: B:258:0x039b }] */
    /* JADX WARN: Code duplicated, block: B:217:0x03ea A[Catch: Exception -> 0x03fb, TryCatch #6 {Exception -> 0x03fb, blocks: (B:199:0x039b, B:202:0x03ac, B:203:0x03b0, B:205:0x03ba, B:209:0x03c4, B:211:0x03ce, B:212:0x03d2, B:214:0x03dc, B:215:0x03e0, B:217:0x03ea, B:218:0x03ee, B:220:0x03f8), top: B:258:0x039b }] */
    /* JADX WARN: Code duplicated, block: B:218:0x03ee A[Catch: Exception -> 0x03fb, TryCatch #6 {Exception -> 0x03fb, blocks: (B:199:0x039b, B:202:0x03ac, B:203:0x03b0, B:205:0x03ba, B:209:0x03c4, B:211:0x03ce, B:212:0x03d2, B:214:0x03dc, B:215:0x03e0, B:217:0x03ea, B:218:0x03ee, B:220:0x03f8), top: B:258:0x039b }] */
    /* JADX WARN: Code duplicated, block: B:220:0x03f8 A[Catch: Exception -> 0x03fb, TRY_LEAVE, TryCatch #6 {Exception -> 0x03fb, blocks: (B:199:0x039b, B:202:0x03ac, B:203:0x03b0, B:205:0x03ba, B:209:0x03c4, B:211:0x03ce, B:212:0x03d2, B:214:0x03dc, B:215:0x03e0, B:217:0x03ea, B:218:0x03ee, B:220:0x03f8), top: B:258:0x039b }] */
    /* JADX WARN: Code duplicated, block: B:224:0x041b  */
    /* JADX WARN: Code duplicated, block: B:225:0x0421  */
    /* JADX WARN: Code duplicated, block: B:228:0x0465  */
    /* JADX WARN: Code duplicated, block: B:231:0x0479  */
    /* JADX WARN: Code duplicated, block: B:233:0x0495  */
    /* JADX WARN: Code duplicated, block: B:236:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:66:0x0157 A[Catch: Exception -> 0x01a5, TRY_ENTER, TryCatch #9 {Exception -> 0x01a5, blocks: (B:63:0x0146, B:66:0x0157, B:67:0x015b, B:69:0x0165, B:70:0x0169, B:72:0x0173, B:73:0x0177, B:75:0x0181, B:76:0x018a, B:78:0x0194, B:79:0x0198, B:81:0x01a2), top: B:264:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x015b A[Catch: Exception -> 0x01a5, TryCatch #9 {Exception -> 0x01a5, blocks: (B:63:0x0146, B:66:0x0157, B:67:0x015b, B:69:0x0165, B:70:0x0169, B:72:0x0173, B:73:0x0177, B:75:0x0181, B:76:0x018a, B:78:0x0194, B:79:0x0198, B:81:0x01a2), top: B:264:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0165 A[Catch: Exception -> 0x01a5, TryCatch #9 {Exception -> 0x01a5, blocks: (B:63:0x0146, B:66:0x0157, B:67:0x015b, B:69:0x0165, B:70:0x0169, B:72:0x0173, B:73:0x0177, B:75:0x0181, B:76:0x018a, B:78:0x0194, B:79:0x0198, B:81:0x01a2), top: B:264:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0169 A[Catch: Exception -> 0x01a5, TryCatch #9 {Exception -> 0x01a5, blocks: (B:63:0x0146, B:66:0x0157, B:67:0x015b, B:69:0x0165, B:70:0x0169, B:72:0x0173, B:73:0x0177, B:75:0x0181, B:76:0x018a, B:78:0x0194, B:79:0x0198, B:81:0x01a2), top: B:264:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0173 A[Catch: Exception -> 0x01a5, TryCatch #9 {Exception -> 0x01a5, blocks: (B:63:0x0146, B:66:0x0157, B:67:0x015b, B:69:0x0165, B:70:0x0169, B:72:0x0173, B:73:0x0177, B:75:0x0181, B:76:0x018a, B:78:0x0194, B:79:0x0198, B:81:0x01a2), top: B:264:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0177 A[Catch: Exception -> 0x01a5, TryCatch #9 {Exception -> 0x01a5, blocks: (B:63:0x0146, B:66:0x0157, B:67:0x015b, B:69:0x0165, B:70:0x0169, B:72:0x0173, B:73:0x0177, B:75:0x0181, B:76:0x018a, B:78:0x0194, B:79:0x0198, B:81:0x01a2), top: B:264:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0181 A[Catch: Exception -> 0x01a5, TryCatch #9 {Exception -> 0x01a5, blocks: (B:63:0x0146, B:66:0x0157, B:67:0x015b, B:69:0x0165, B:70:0x0169, B:72:0x0173, B:73:0x0177, B:75:0x0181, B:76:0x018a, B:78:0x0194, B:79:0x0198, B:81:0x01a2), top: B:264:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x018a A[Catch: Exception -> 0x01a5, TryCatch #9 {Exception -> 0x01a5, blocks: (B:63:0x0146, B:66:0x0157, B:67:0x015b, B:69:0x0165, B:70:0x0169, B:72:0x0173, B:73:0x0177, B:75:0x0181, B:76:0x018a, B:78:0x0194, B:79:0x0198, B:81:0x01a2), top: B:264:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0194 A[Catch: Exception -> 0x01a5, TryCatch #9 {Exception -> 0x01a5, blocks: (B:63:0x0146, B:66:0x0157, B:67:0x015b, B:69:0x0165, B:70:0x0169, B:72:0x0173, B:73:0x0177, B:75:0x0181, B:76:0x018a, B:78:0x0194, B:79:0x0198, B:81:0x01a2), top: B:264:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0198 A[Catch: Exception -> 0x01a5, TryCatch #9 {Exception -> 0x01a5, blocks: (B:63:0x0146, B:66:0x0157, B:67:0x015b, B:69:0x0165, B:70:0x0169, B:72:0x0173, B:73:0x0177, B:75:0x0181, B:76:0x018a, B:78:0x0194, B:79:0x0198, B:81:0x01a2), top: B:264:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01a2 A[Catch: Exception -> 0x01a5, TRY_LEAVE, TryCatch #9 {Exception -> 0x01a5, blocks: (B:63:0x0146, B:66:0x0157, B:67:0x015b, B:69:0x0165, B:70:0x0169, B:72:0x0173, B:73:0x0177, B:75:0x0181, B:76:0x018a, B:78:0x0194, B:79:0x0198, B:81:0x01a2), top: B:264:0x0146 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01b9 A[Catch: Exception -> 0x020a, TRY_ENTER, TryCatch #1 {Exception -> 0x020a, blocks: (B:86:0x01b9, B:87:0x01c2, B:89:0x01cc, B:90:0x01d0, B:92:0x01da, B:93:0x01de, B:95:0x01e8, B:96:0x01ec, B:98:0x01f6, B:99:0x01fa, B:101:0x0204), top: B:250:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01c2 A[Catch: Exception -> 0x020a, TryCatch #1 {Exception -> 0x020a, blocks: (B:86:0x01b9, B:87:0x01c2, B:89:0x01cc, B:90:0x01d0, B:92:0x01da, B:93:0x01de, B:95:0x01e8, B:96:0x01ec, B:98:0x01f6, B:99:0x01fa, B:101:0x0204), top: B:250:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x01cc A[Catch: Exception -> 0x020a, TryCatch #1 {Exception -> 0x020a, blocks: (B:86:0x01b9, B:87:0x01c2, B:89:0x01cc, B:90:0x01d0, B:92:0x01da, B:93:0x01de, B:95:0x01e8, B:96:0x01ec, B:98:0x01f6, B:99:0x01fa, B:101:0x0204), top: B:250:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01d0 A[Catch: Exception -> 0x020a, TryCatch #1 {Exception -> 0x020a, blocks: (B:86:0x01b9, B:87:0x01c2, B:89:0x01cc, B:90:0x01d0, B:92:0x01da, B:93:0x01de, B:95:0x01e8, B:96:0x01ec, B:98:0x01f6, B:99:0x01fa, B:101:0x0204), top: B:250:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01da A[Catch: Exception -> 0x020a, TryCatch #1 {Exception -> 0x020a, blocks: (B:86:0x01b9, B:87:0x01c2, B:89:0x01cc, B:90:0x01d0, B:92:0x01da, B:93:0x01de, B:95:0x01e8, B:96:0x01ec, B:98:0x01f6, B:99:0x01fa, B:101:0x0204), top: B:250:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01de A[Catch: Exception -> 0x020a, TryCatch #1 {Exception -> 0x020a, blocks: (B:86:0x01b9, B:87:0x01c2, B:89:0x01cc, B:90:0x01d0, B:92:0x01da, B:93:0x01de, B:95:0x01e8, B:96:0x01ec, B:98:0x01f6, B:99:0x01fa, B:101:0x0204), top: B:250:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01e8 A[Catch: Exception -> 0x020a, TryCatch #1 {Exception -> 0x020a, blocks: (B:86:0x01b9, B:87:0x01c2, B:89:0x01cc, B:90:0x01d0, B:92:0x01da, B:93:0x01de, B:95:0x01e8, B:96:0x01ec, B:98:0x01f6, B:99:0x01fa, B:101:0x0204), top: B:250:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01ec A[Catch: Exception -> 0x020a, TryCatch #1 {Exception -> 0x020a, blocks: (B:86:0x01b9, B:87:0x01c2, B:89:0x01cc, B:90:0x01d0, B:92:0x01da, B:93:0x01de, B:95:0x01e8, B:96:0x01ec, B:98:0x01f6, B:99:0x01fa, B:101:0x0204), top: B:250:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01f6 A[Catch: Exception -> 0x020a, TryCatch #1 {Exception -> 0x020a, blocks: (B:86:0x01b9, B:87:0x01c2, B:89:0x01cc, B:90:0x01d0, B:92:0x01da, B:93:0x01de, B:95:0x01e8, B:96:0x01ec, B:98:0x01f6, B:99:0x01fa, B:101:0x0204), top: B:250:0x01b7 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01fa A[Catch: Exception -> 0x020a, TryCatch #1 {Exception -> 0x020a, blocks: (B:86:0x01b9, B:87:0x01c2, B:89:0x01cc, B:90:0x01d0, B:92:0x01da, B:93:0x01de, B:95:0x01e8, B:96:0x01ec, B:98:0x01f6, B:99:0x01fa, B:101:0x0204), top: B:250:0x01b7 }] */
    public p562sd.HicDZW baBvqf(Uri uri, JSONObject extraParams) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Long lValueOf;
        Long lValueOf2;
        Long l10;
        Boolean boolValueOf3;
        boolean zBooleanValue;
        Boolean boolValueOf4;
        boolean zBooleanValue2;
        boolean z10;
        String str;
        Long l11;
        String string;
        String str2;
        String str3;
        ScanPaymentModelClass scanPaymentModelClassI8UtiT;
        ExtraDataPlugin extraDataPluginYxejkub;
        InstrumentData instrumentDataMTWLV;
        String queryParameter;
        MPCChatSourceTracker mPCChatSourceTrackerCeTXybVl;
        KClass orCreateKotlinClass;
        String string2;
        KClass orCreateKotlinClass2;
        KClass orCreateKotlinClass3;
        String string3;
        KClass orCreateKotlinClass4;
        KClass orCreateKotlinClass5;
        KClass orCreateKotlinClass6;
        KClass orCreateKotlinClass7;
        Class cls = Double.TYPE;
        Class cls2 = Long.TYPE;
        Class cls3 = Integer.TYPE;
        Class cls4 = Boolean.TYPE;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        ScanPaymentModelClass scanPaymentModelClass = new ScanPaymentModelClass();
        try {
            KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(Boolean.class);
            if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(cls4))) {
                boolValueOf = Boolean.valueOf(extraParams.getBoolean("isFromGalleryScan"));
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(String.class))) {
                    extraParams.getString("isFromGalleryScan");
                } else if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(cls3))) {
                    extraParams.getInt("isFromGalleryScan");
                } else if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(cls2))) {
                    extraParams.getLong("isFromGalleryScan");
                } else if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(cls))) {
                    extraParams.getDouble("isFromGalleryScan");
                } else if (Intrinsics.areEqual(orCreateKotlinClass8, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                    extraParams.getJSONObject("isFromGalleryScan");
                }
                boolValueOf = null;
            }
        } catch (Exception unused) {
        }
        try {
            KClass orCreateKotlinClass9 = Reflection.getOrCreateKotlinClass(Boolean.class);
            if (Intrinsics.areEqual(orCreateKotlinClass9, Reflection.getOrCreateKotlinClass(cls4))) {
                boolValueOf2 = Boolean.valueOf(extraParams.getBoolean("isMidScan"));
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass9, Reflection.getOrCreateKotlinClass(String.class))) {
                    extraParams.getString("isMidScan");
                } else if (Intrinsics.areEqual(orCreateKotlinClass9, Reflection.getOrCreateKotlinClass(cls3))) {
                    extraParams.getInt("isMidScan");
                } else if (Intrinsics.areEqual(orCreateKotlinClass9, Reflection.getOrCreateKotlinClass(cls2))) {
                    extraParams.getLong("isMidScan");
                } else if (Intrinsics.areEqual(orCreateKotlinClass9, Reflection.getOrCreateKotlinClass(cls))) {
                    extraParams.getDouble("isMidScan");
                } else if (Intrinsics.areEqual(orCreateKotlinClass9, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                    extraParams.getJSONObject("isMidScan");
                }
                boolValueOf2 = null;
            }
        } catch (Exception unused2) {
        }
        try {
            KClass orCreateKotlinClass10 = Reflection.getOrCreateKotlinClass(Long.class);
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (Intrinsics.areEqual(orCreateKotlinClass10, Reflection.getOrCreateKotlinClass(cls4))) {
                                                        extraParams.getBoolean("scanTime");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass10, Reflection.getOrCreateKotlinClass(String.class))) {
                                                        extraParams.getString("scanTime");
                                                    } else {
                                                        if (!Intrinsics.areEqual(orCreateKotlinClass10, Reflection.getOrCreateKotlinClass(cls3))) {
                                                            if (Intrinsics.areEqual(orCreateKotlinClass10, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                lValueOf = Long.valueOf(extraParams.getLong("scanTime"));
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass10, Reflection.getOrCreateKotlinClass(cls))) {
                                                                extraParams.getDouble("scanTime");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass10, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                extraParams.getJSONObject("scanTime");
                                                            }
                                                            orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Long.class);
                                                            if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                extraParams.getBoolean("startTime");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                extraParams.getString("startTime");
                                                            } else {
                                                                if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                    if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                        lValueOf2 = Long.valueOf(extraParams.getLong("startTime"));
                                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(cls))) {
                                                                        extraParams.getDouble("startTime");
                                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                        extraParams.getJSONObject("startTime");
                                                                    }
                                                                    orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Boolean.class);
                                                                    l10 = lValueOf;
                                                                    if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                        boolValueOf3 = Boolean.valueOf(extraParams.getBoolean("isProprietaryQr"));
                                                                    } else {
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                            extraParams.getString("isProprietaryQr");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                            extraParams.getInt("isProprietaryQr");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                            extraParams.getLong("isProprietaryQr");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls))) {
                                                                            extraParams.getDouble("isProprietaryQr");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                            extraParams.getJSONObject("isProprietaryQr");
                                                                        }
                                                                        boolValueOf3 = null;
                                                                    }
                                                                    if (boolValueOf3 != null) {
                                                                        zBooleanValue = boolValueOf3.booleanValue();
                                                                    } else {
                                                                        zBooleanValue = false;
                                                                    }
                                                                    orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
                                                                    if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                        extraParams.getBoolean("source");
                                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                        extraParams.getString("source");
                                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                        extraParams.getInt("source");
                                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                        extraParams.getLong("source");
                                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls))) {
                                                                        extraParams.getDouble("source");
                                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                        extraParams.getJSONObject("source");
                                                                    }
                                                                    orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Boolean.class);
                                                                    if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                        boolValueOf4 = Boolean.valueOf(extraParams.getBoolean("isPaytmMerchant"));
                                                                    } else {
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                            extraParams.getString("isPaytmMerchant");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                            extraParams.getInt("isPaytmMerchant");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                            extraParams.getLong("isPaytmMerchant");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls))) {
                                                                            extraParams.getDouble("isPaytmMerchant");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                            extraParams.getJSONObject("isPaytmMerchant");
                                                                        }
                                                                        boolValueOf4 = null;
                                                                    }
                                                                    if (boolValueOf4 != null) {
                                                                        zBooleanValue2 = boolValueOf4.booleanValue();
                                                                    } else {
                                                                        zBooleanValue2 = false;
                                                                    }
                                                                    orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                                                                    z10 = zBooleanValue;
                                                                    if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                        extraParams.getBoolean("utmMedium");
                                                                    } else {
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                            string3 = extraParams.getString("utmMedium");
                                                                            if (string3 == null) {
                                                                            }
                                                                            str = string3;
                                                                            orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                                                            l11 = lValueOf2;
                                                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                                extraParams.getBoolean(SDKConstants.KEY_REFERENCE_ID);
                                                                            } else {
                                                                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                                    string = extraParams.getString(SDKConstants.KEY_REFERENCE_ID);
                                                                                    if (string == null) {
                                                                                    }
                                                                                    orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                                        extraParams.getBoolean("taskSegment");
                                                                                    } else {
                                                                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                                            string2 = extraParams.getString("taskSegment");
                                                                                            if (string2 == null) {
                                                                                                str2 = string2;
                                                                                            }
                                                                                            String str4 = str2;
                                                                                            str3 = string;
                                                                                            scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                                            extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                                            if (extraDataPluginYxejkub != null) {
                                                                                                extraDataPluginYxejkub.setRefId(str3);
                                                                                                Unit unit = Unit.INSTANCE;
                                                                                            } else {
                                                                                                ExtraDataPlugin extraDataPlugin = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                                extraDataPlugin.setRefId(str3);
                                                                                                scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin);
                                                                                                Unit unit2 = Unit.INSTANCE;
                                                                                            }
                                                                                            instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                                            if (instrumentDataMTWLV != null) {
                                                                                                instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                                            }
                                                                                            scanPaymentModelClass.pYrsb(str4);
                                                                                            net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                                            queryParameter = uri.getQueryParameter("source");
                                                                                            if (queryParameter != null || (mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl(queryParameter, CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", queryParameter), new Pair("event_label5", "fragment")))) == null) {
                                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                                            }
                                                                                            scanPaymentModelClass.zlPyDfl(sFMiYa.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                                            if (str != null) {
                                                                                                scanPaymentModelClass.yRR2N(str);
                                                                                            }
                                                                                            return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                                        }
                                                                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                                            extraParams.getInt("taskSegment");
                                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                                            extraParams.getLong("taskSegment");
                                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                                                            extraParams.getDouble("taskSegment");
                                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                                            extraParams.getJSONObject("taskSegment");
                                                                                        }
                                                                                    }
                                                                                    str2 = null;
                                                                                    String str5 = str2;
                                                                                    str3 = string;
                                                                                    scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                                    extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                                    if (extraDataPluginYxejkub != null) {
                                                                                        extraDataPluginYxejkub.setRefId(str3);
                                                                                        Unit unit3 = Unit.INSTANCE;
                                                                                    } else {
                                                                                        ExtraDataPlugin extraDataPlugin2 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                        extraDataPlugin2.setRefId(str3);
                                                                                        scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin2);
                                                                                        Unit unit4 = Unit.INSTANCE;
                                                                                    }
                                                                                    instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                                    if (instrumentDataMTWLV != null) {
                                                                                        instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                                    }
                                                                                    scanPaymentModelClass.pYrsb(str5);
                                                                                    net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa2 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                                    queryParameter = uri.getQueryParameter("source");
                                                                                    if (queryParameter != null) {
                                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                                    } else {
                                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                                    }
                                                                                    scanPaymentModelClass.zlPyDfl(sFMiYa2.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                                    if (str != null) {
                                                                                        scanPaymentModelClass.yRR2N(str);
                                                                                    }
                                                                                    return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                                }
                                                                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                                    extraParams.getInt(SDKConstants.KEY_REFERENCE_ID);
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                                    extraParams.getLong(SDKConstants.KEY_REFERENCE_ID);
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                                                                    extraParams.getDouble(SDKConstants.KEY_REFERENCE_ID);
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                                    extraParams.getJSONObject(SDKConstants.KEY_REFERENCE_ID);
                                                                                }
                                                                            }
                                                                            string = null;
                                                                            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                                extraParams.getBoolean("taskSegment");
                                                                            } else {
                                                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                                    string2 = extraParams.getString("taskSegment");
                                                                                    if (string2 == null) {
                                                                                        str2 = string2;
                                                                                    }
                                                                                    String str6 = str2;
                                                                                    str3 = string;
                                                                                    scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                                    extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                                    if (extraDataPluginYxejkub != null) {
                                                                                        extraDataPluginYxejkub.setRefId(str3);
                                                                                        Unit unit5 = Unit.INSTANCE;
                                                                                    } else {
                                                                                        ExtraDataPlugin extraDataPlugin3 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                        extraDataPlugin3.setRefId(str3);
                                                                                        scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin3);
                                                                                        Unit unit6 = Unit.INSTANCE;
                                                                                    }
                                                                                    instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                                    if (instrumentDataMTWLV != null) {
                                                                                        instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                                    }
                                                                                    scanPaymentModelClass.pYrsb(str6);
                                                                                    net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa3 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                                    queryParameter = uri.getQueryParameter("source");
                                                                                    if (queryParameter != null) {
                                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                                    } else {
                                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                                    }
                                                                                    scanPaymentModelClass.zlPyDfl(sFMiYa3.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                                    if (str != null) {
                                                                                        scanPaymentModelClass.yRR2N(str);
                                                                                    }
                                                                                    return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                                }
                                                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                                    extraParams.getInt("taskSegment");
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                                    extraParams.getLong("taskSegment");
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                                                    extraParams.getDouble("taskSegment");
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                                    extraParams.getJSONObject("taskSegment");
                                                                                }
                                                                            }
                                                                            str2 = null;
                                                                            String str7 = str2;
                                                                            str3 = string;
                                                                            scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                            extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                            if (extraDataPluginYxejkub != null) {
                                                                                extraDataPluginYxejkub.setRefId(str3);
                                                                                Unit unit7 = Unit.INSTANCE;
                                                                            } else {
                                                                                ExtraDataPlugin extraDataPlugin4 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                extraDataPlugin4.setRefId(str3);
                                                                                scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin4);
                                                                                Unit unit8 = Unit.INSTANCE;
                                                                            }
                                                                            instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                            if (instrumentDataMTWLV != null) {
                                                                                instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                            }
                                                                            scanPaymentModelClass.pYrsb(str7);
                                                                            net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa4 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                            queryParameter = uri.getQueryParameter("source");
                                                                            if (queryParameter != null) {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            } else {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            }
                                                                            scanPaymentModelClass.zlPyDfl(sFMiYa4.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                            if (str != null) {
                                                                                scanPaymentModelClass.yRR2N(str);
                                                                            }
                                                                            return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                        }
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                            extraParams.getInt("utmMedium");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                            extraParams.getLong("utmMedium");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls))) {
                                                                            extraParams.getDouble("utmMedium");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                            extraParams.getJSONObject("utmMedium");
                                                                        }
                                                                    }
                                                                    string3 = null;
                                                                    str = string3;
                                                                    orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                                                    l11 = lValueOf2;
                                                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                        extraParams.getBoolean(SDKConstants.KEY_REFERENCE_ID);
                                                                    } else {
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                            string = extraParams.getString(SDKConstants.KEY_REFERENCE_ID);
                                                                            if (string == null) {
                                                                            }
                                                                            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                                extraParams.getBoolean("taskSegment");
                                                                            } else {
                                                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                                    string2 = extraParams.getString("taskSegment");
                                                                                    if (string2 == null) {
                                                                                        str2 = string2;
                                                                                    }
                                                                                    String str8 = str2;
                                                                                    str3 = string;
                                                                                    scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                                    extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                                    if (extraDataPluginYxejkub != null) {
                                                                                        extraDataPluginYxejkub.setRefId(str3);
                                                                                        Unit unit9 = Unit.INSTANCE;
                                                                                    } else {
                                                                                        ExtraDataPlugin extraDataPlugin5 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                        extraDataPlugin5.setRefId(str3);
                                                                                        scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin5);
                                                                                        Unit unit10 = Unit.INSTANCE;
                                                                                    }
                                                                                    instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                                    if (instrumentDataMTWLV != null) {
                                                                                        instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                                    }
                                                                                    scanPaymentModelClass.pYrsb(str8);
                                                                                    net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa5 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                                    queryParameter = uri.getQueryParameter("source");
                                                                                    if (queryParameter != null) {
                                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                                    } else {
                                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                                    }
                                                                                    scanPaymentModelClass.zlPyDfl(sFMiYa5.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                                    if (str != null) {
                                                                                        scanPaymentModelClass.yRR2N(str);
                                                                                    }
                                                                                    return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                                }
                                                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                                    extraParams.getInt("taskSegment");
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                                    extraParams.getLong("taskSegment");
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                                                    extraParams.getDouble("taskSegment");
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                                    extraParams.getJSONObject("taskSegment");
                                                                                }
                                                                            }
                                                                            str2 = null;
                                                                            String str9 = str2;
                                                                            str3 = string;
                                                                            scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                            extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                            if (extraDataPluginYxejkub != null) {
                                                                                extraDataPluginYxejkub.setRefId(str3);
                                                                                Unit unit11 = Unit.INSTANCE;
                                                                            } else {
                                                                                ExtraDataPlugin extraDataPlugin6 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                extraDataPlugin6.setRefId(str3);
                                                                                scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin6);
                                                                                Unit unit12 = Unit.INSTANCE;
                                                                            }
                                                                            instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                            if (instrumentDataMTWLV != null) {
                                                                                instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                            }
                                                                            scanPaymentModelClass.pYrsb(str9);
                                                                            net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa6 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                            queryParameter = uri.getQueryParameter("source");
                                                                            if (queryParameter != null) {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            } else {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            }
                                                                            scanPaymentModelClass.zlPyDfl(sFMiYa6.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                            if (str != null) {
                                                                                scanPaymentModelClass.yRR2N(str);
                                                                            }
                                                                            return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                        }
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                            extraParams.getInt(SDKConstants.KEY_REFERENCE_ID);
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                            extraParams.getLong(SDKConstants.KEY_REFERENCE_ID);
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                                                            extraParams.getDouble(SDKConstants.KEY_REFERENCE_ID);
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                            extraParams.getJSONObject(SDKConstants.KEY_REFERENCE_ID);
                                                                        }
                                                                    }
                                                                    string = null;
                                                                    orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                        extraParams.getBoolean("taskSegment");
                                                                    } else {
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                            string2 = extraParams.getString("taskSegment");
                                                                            if (string2 == null) {
                                                                                str2 = string2;
                                                                            }
                                                                            String str10 = str2;
                                                                            str3 = string;
                                                                            scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                            extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                            if (extraDataPluginYxejkub != null) {
                                                                                extraDataPluginYxejkub.setRefId(str3);
                                                                                Unit unit13 = Unit.INSTANCE;
                                                                            } else {
                                                                                ExtraDataPlugin extraDataPlugin7 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                extraDataPlugin7.setRefId(str3);
                                                                                scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin7);
                                                                                Unit unit14 = Unit.INSTANCE;
                                                                            }
                                                                            instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                            if (instrumentDataMTWLV != null) {
                                                                                instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                            }
                                                                            scanPaymentModelClass.pYrsb(str10);
                                                                            net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa7 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                            queryParameter = uri.getQueryParameter("source");
                                                                            if (queryParameter != null) {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            } else {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            }
                                                                            scanPaymentModelClass.zlPyDfl(sFMiYa7.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                            if (str != null) {
                                                                                scanPaymentModelClass.yRR2N(str);
                                                                            }
                                                                            return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                        }
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                            extraParams.getInt("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                            extraParams.getLong("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                                            extraParams.getDouble("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                            extraParams.getJSONObject("taskSegment");
                                                                        }
                                                                    }
                                                                    str2 = null;
                                                                    String str11 = str2;
                                                                    str3 = string;
                                                                    scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                    extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                    if (extraDataPluginYxejkub != null) {
                                                                        extraDataPluginYxejkub.setRefId(str3);
                                                                        Unit unit15 = Unit.INSTANCE;
                                                                    } else {
                                                                        ExtraDataPlugin extraDataPlugin8 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                        extraDataPlugin8.setRefId(str3);
                                                                        scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin8);
                                                                        Unit unit16 = Unit.INSTANCE;
                                                                    }
                                                                    instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                    if (instrumentDataMTWLV != null) {
                                                                        instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                    }
                                                                    scanPaymentModelClass.pYrsb(str11);
                                                                    net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa8 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                    queryParameter = uri.getQueryParameter("source");
                                                                    if (queryParameter != null) {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    } else {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    }
                                                                    scanPaymentModelClass.zlPyDfl(sFMiYa8.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                    if (str != null) {
                                                                        scanPaymentModelClass.yRR2N(str);
                                                                    }
                                                                    return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                }
                                                                extraParams.getInt("startTime");
                                                            }
                                                            lValueOf2 = null;
                                                            orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Boolean.class);
                                                            l10 = lValueOf;
                                                            if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                boolValueOf3 = Boolean.valueOf(extraParams.getBoolean("isProprietaryQr"));
                                                            } else {
                                                                if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                    extraParams.getString("isProprietaryQr");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                    extraParams.getInt("isProprietaryQr");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                    extraParams.getLong("isProprietaryQr");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls))) {
                                                                    extraParams.getDouble("isProprietaryQr");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                    extraParams.getJSONObject("isProprietaryQr");
                                                                }
                                                                boolValueOf3 = null;
                                                            }
                                                            if (boolValueOf3 != null) {
                                                                zBooleanValue = boolValueOf3.booleanValue();
                                                            } else {
                                                                zBooleanValue = false;
                                                            }
                                                            orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
                                                            if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                extraParams.getBoolean("source");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                extraParams.getString("source");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                extraParams.getInt("source");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                extraParams.getLong("source");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls))) {
                                                                extraParams.getDouble("source");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                extraParams.getJSONObject("source");
                                                            }
                                                            orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Boolean.class);
                                                            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                boolValueOf4 = Boolean.valueOf(extraParams.getBoolean("isPaytmMerchant"));
                                                            } else {
                                                                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                    extraParams.getString("isPaytmMerchant");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                    extraParams.getInt("isPaytmMerchant");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                    extraParams.getLong("isPaytmMerchant");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls))) {
                                                                    extraParams.getDouble("isPaytmMerchant");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                    extraParams.getJSONObject("isPaytmMerchant");
                                                                }
                                                                boolValueOf4 = null;
                                                            }
                                                            if (boolValueOf4 != null) {
                                                                zBooleanValue2 = boolValueOf4.booleanValue();
                                                            } else {
                                                                zBooleanValue2 = false;
                                                            }
                                                            orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                                                            z10 = zBooleanValue;
                                                            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                extraParams.getBoolean("utmMedium");
                                                            } else {
                                                                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                    string3 = extraParams.getString("utmMedium");
                                                                    if (string3 == null) {
                                                                    }
                                                                    str = string3;
                                                                    orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                                                    l11 = lValueOf2;
                                                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                        extraParams.getBoolean(SDKConstants.KEY_REFERENCE_ID);
                                                                    } else {
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                            string = extraParams.getString(SDKConstants.KEY_REFERENCE_ID);
                                                                            if (string == null) {
                                                                            }
                                                                            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                                extraParams.getBoolean("taskSegment");
                                                                            } else {
                                                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                                    string2 = extraParams.getString("taskSegment");
                                                                                    if (string2 == null) {
                                                                                        str2 = string2;
                                                                                    }
                                                                                    String str12 = str2;
                                                                                    str3 = string;
                                                                                    scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                                    extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                                    if (extraDataPluginYxejkub != null) {
                                                                                        extraDataPluginYxejkub.setRefId(str3);
                                                                                        Unit unit17 = Unit.INSTANCE;
                                                                                    } else {
                                                                                        ExtraDataPlugin extraDataPlugin9 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                        extraDataPlugin9.setRefId(str3);
                                                                                        scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin9);
                                                                                        Unit unit18 = Unit.INSTANCE;
                                                                                    }
                                                                                    instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                                    if (instrumentDataMTWLV != null) {
                                                                                        instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                                    }
                                                                                    scanPaymentModelClass.pYrsb(str12);
                                                                                    net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa9 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                                    queryParameter = uri.getQueryParameter("source");
                                                                                    if (queryParameter != null) {
                                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                                    } else {
                                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                                    }
                                                                                    scanPaymentModelClass.zlPyDfl(sFMiYa9.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                                    if (str != null) {
                                                                                        scanPaymentModelClass.yRR2N(str);
                                                                                    }
                                                                                    return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                                }
                                                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                                    extraParams.getInt("taskSegment");
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                                    extraParams.getLong("taskSegment");
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                                                    extraParams.getDouble("taskSegment");
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                                    extraParams.getJSONObject("taskSegment");
                                                                                }
                                                                            }
                                                                            str2 = null;
                                                                            String str13 = str2;
                                                                            str3 = string;
                                                                            scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                            extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                            if (extraDataPluginYxejkub != null) {
                                                                                extraDataPluginYxejkub.setRefId(str3);
                                                                                Unit unit19 = Unit.INSTANCE;
                                                                            } else {
                                                                                ExtraDataPlugin extraDataPlugin10 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                extraDataPlugin10.setRefId(str3);
                                                                                scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin10);
                                                                                Unit unit110 = Unit.INSTANCE;
                                                                            }
                                                                            instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                            if (instrumentDataMTWLV != null) {
                                                                                instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                            }
                                                                            scanPaymentModelClass.pYrsb(str13);
                                                                            net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa10 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                            queryParameter = uri.getQueryParameter("source");
                                                                            if (queryParameter != null) {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            } else {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            }
                                                                            scanPaymentModelClass.zlPyDfl(sFMiYa10.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                            if (str != null) {
                                                                                scanPaymentModelClass.yRR2N(str);
                                                                            }
                                                                            return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                        }
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                            extraParams.getInt(SDKConstants.KEY_REFERENCE_ID);
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                            extraParams.getLong(SDKConstants.KEY_REFERENCE_ID);
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                                                            extraParams.getDouble(SDKConstants.KEY_REFERENCE_ID);
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                            extraParams.getJSONObject(SDKConstants.KEY_REFERENCE_ID);
                                                                        }
                                                                    }
                                                                    string = null;
                                                                    orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                        extraParams.getBoolean("taskSegment");
                                                                    } else {
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                            string2 = extraParams.getString("taskSegment");
                                                                            if (string2 == null) {
                                                                                str2 = string2;
                                                                            }
                                                                            String str14 = str2;
                                                                            str3 = string;
                                                                            scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                            extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                            if (extraDataPluginYxejkub != null) {
                                                                                extraDataPluginYxejkub.setRefId(str3);
                                                                                Unit unit111 = Unit.INSTANCE;
                                                                            } else {
                                                                                ExtraDataPlugin extraDataPlugin11 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                extraDataPlugin11.setRefId(str3);
                                                                                scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin11);
                                                                                Unit unit112 = Unit.INSTANCE;
                                                                            }
                                                                            instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                            if (instrumentDataMTWLV != null) {
                                                                                instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                            }
                                                                            scanPaymentModelClass.pYrsb(str14);
                                                                            net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa11 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                            queryParameter = uri.getQueryParameter("source");
                                                                            if (queryParameter != null) {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            } else {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            }
                                                                            scanPaymentModelClass.zlPyDfl(sFMiYa11.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                            if (str != null) {
                                                                                scanPaymentModelClass.yRR2N(str);
                                                                            }
                                                                            return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                        }
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                            extraParams.getInt("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                            extraParams.getLong("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                                            extraParams.getDouble("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                            extraParams.getJSONObject("taskSegment");
                                                                        }
                                                                    }
                                                                    str2 = null;
                                                                    String str15 = str2;
                                                                    str3 = string;
                                                                    scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                    extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                    if (extraDataPluginYxejkub != null) {
                                                                        extraDataPluginYxejkub.setRefId(str3);
                                                                        Unit unit113 = Unit.INSTANCE;
                                                                    } else {
                                                                        ExtraDataPlugin extraDataPlugin12 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                        extraDataPlugin12.setRefId(str3);
                                                                        scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin12);
                                                                        Unit unit114 = Unit.INSTANCE;
                                                                    }
                                                                    instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                    if (instrumentDataMTWLV != null) {
                                                                        instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                    }
                                                                    scanPaymentModelClass.pYrsb(str15);
                                                                    net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa12 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                    queryParameter = uri.getQueryParameter("source");
                                                                    if (queryParameter != null) {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    } else {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    }
                                                                    scanPaymentModelClass.zlPyDfl(sFMiYa12.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                    if (str != null) {
                                                                        scanPaymentModelClass.yRR2N(str);
                                                                    }
                                                                    return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                }
                                                                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                    extraParams.getInt("utmMedium");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                    extraParams.getLong("utmMedium");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls))) {
                                                                    extraParams.getDouble("utmMedium");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                    extraParams.getJSONObject("utmMedium");
                                                                }
                                                            }
                                                            string3 = null;
                                                            str = string3;
                                                            orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                                            l11 = lValueOf2;
                                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                extraParams.getBoolean(SDKConstants.KEY_REFERENCE_ID);
                                                            } else {
                                                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                    string = extraParams.getString(SDKConstants.KEY_REFERENCE_ID);
                                                                    if (string == null) {
                                                                    }
                                                                    orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                        extraParams.getBoolean("taskSegment");
                                                                    } else {
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                            string2 = extraParams.getString("taskSegment");
                                                                            if (string2 == null) {
                                                                                str2 = string2;
                                                                            }
                                                                            String str16 = str2;
                                                                            str3 = string;
                                                                            scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                            extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                            if (extraDataPluginYxejkub != null) {
                                                                                extraDataPluginYxejkub.setRefId(str3);
                                                                                Unit unit115 = Unit.INSTANCE;
                                                                            } else {
                                                                                ExtraDataPlugin extraDataPlugin13 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                extraDataPlugin13.setRefId(str3);
                                                                                scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin13);
                                                                                Unit unit116 = Unit.INSTANCE;
                                                                            }
                                                                            instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                            if (instrumentDataMTWLV != null) {
                                                                                instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                            }
                                                                            scanPaymentModelClass.pYrsb(str16);
                                                                            net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa13 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                            queryParameter = uri.getQueryParameter("source");
                                                                            if (queryParameter != null) {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            } else {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            }
                                                                            scanPaymentModelClass.zlPyDfl(sFMiYa13.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                            if (str != null) {
                                                                                scanPaymentModelClass.yRR2N(str);
                                                                            }
                                                                            return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                        }
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                            extraParams.getInt("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                            extraParams.getLong("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                                            extraParams.getDouble("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                            extraParams.getJSONObject("taskSegment");
                                                                        }
                                                                    }
                                                                    str2 = null;
                                                                    String str17 = str2;
                                                                    str3 = string;
                                                                    scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                    extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                    if (extraDataPluginYxejkub != null) {
                                                                        extraDataPluginYxejkub.setRefId(str3);
                                                                        Unit unit117 = Unit.INSTANCE;
                                                                    } else {
                                                                        ExtraDataPlugin extraDataPlugin14 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                        extraDataPlugin14.setRefId(str3);
                                                                        scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin14);
                                                                        Unit unit118 = Unit.INSTANCE;
                                                                    }
                                                                    instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                    if (instrumentDataMTWLV != null) {
                                                                        instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                    }
                                                                    scanPaymentModelClass.pYrsb(str17);
                                                                    net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa14 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                    queryParameter = uri.getQueryParameter("source");
                                                                    if (queryParameter != null) {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    } else {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    }
                                                                    scanPaymentModelClass.zlPyDfl(sFMiYa14.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                    if (str != null) {
                                                                        scanPaymentModelClass.yRR2N(str);
                                                                    }
                                                                    return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                }
                                                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                    extraParams.getInt(SDKConstants.KEY_REFERENCE_ID);
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                    extraParams.getLong(SDKConstants.KEY_REFERENCE_ID);
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                                                    extraParams.getDouble(SDKConstants.KEY_REFERENCE_ID);
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                    extraParams.getJSONObject(SDKConstants.KEY_REFERENCE_ID);
                                                                }
                                                            }
                                                            string = null;
                                                            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                extraParams.getBoolean("taskSegment");
                                                            } else {
                                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                    string2 = extraParams.getString("taskSegment");
                                                                    if (string2 == null) {
                                                                        str2 = string2;
                                                                    }
                                                                    String str18 = str2;
                                                                    str3 = string;
                                                                    scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                    extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                    if (extraDataPluginYxejkub != null) {
                                                                        extraDataPluginYxejkub.setRefId(str3);
                                                                        Unit unit119 = Unit.INSTANCE;
                                                                    } else {
                                                                        ExtraDataPlugin extraDataPlugin15 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                        extraDataPlugin15.setRefId(str3);
                                                                        scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin15);
                                                                        Unit unit1110 = Unit.INSTANCE;
                                                                    }
                                                                    instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                    if (instrumentDataMTWLV != null) {
                                                                        instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                    }
                                                                    scanPaymentModelClass.pYrsb(str18);
                                                                    net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa15 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                    queryParameter = uri.getQueryParameter("source");
                                                                    if (queryParameter != null) {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    } else {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    }
                                                                    scanPaymentModelClass.zlPyDfl(sFMiYa15.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                    if (str != null) {
                                                                        scanPaymentModelClass.yRR2N(str);
                                                                    }
                                                                    return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                }
                                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                    extraParams.getInt("taskSegment");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                    extraParams.getLong("taskSegment");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                                    extraParams.getDouble("taskSegment");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                    extraParams.getJSONObject("taskSegment");
                                                                }
                                                            }
                                                            str2 = null;
                                                            String str19 = str2;
                                                            str3 = string;
                                                            scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                            extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                            if (extraDataPluginYxejkub != null) {
                                                                extraDataPluginYxejkub.setRefId(str3);
                                                                Unit unit1111 = Unit.INSTANCE;
                                                            } else {
                                                                ExtraDataPlugin extraDataPlugin16 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                extraDataPlugin16.setRefId(str3);
                                                                scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin16);
                                                                Unit unit1112 = Unit.INSTANCE;
                                                            }
                                                            instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                            if (instrumentDataMTWLV != null) {
                                                                instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                            }
                                                            scanPaymentModelClass.pYrsb(str19);
                                                            net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa16 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                            queryParameter = uri.getQueryParameter("source");
                                                            if (queryParameter != null) {
                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                            } else {
                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                            }
                                                            scanPaymentModelClass.zlPyDfl(sFMiYa16.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                            if (str != null) {
                                                                scanPaymentModelClass.yRR2N(str);
                                                            }
                                                            return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                        }
                                                        extraParams.getInt("scanTime");
                                                    }
                                                    if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(cls4))) {
                                                        extraParams.getBoolean("startTime");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(String.class))) {
                                                        extraParams.getString("startTime");
                                                    } else {
                                                        if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(cls3))) {
                                                            if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                lValueOf2 = Long.valueOf(extraParams.getLong("startTime"));
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(cls))) {
                                                                extraParams.getDouble("startTime");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass7, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                extraParams.getJSONObject("startTime");
                                                            }
                                                            orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Boolean.class);
                                                            l10 = lValueOf;
                                                            if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                boolValueOf3 = Boolean.valueOf(extraParams.getBoolean("isProprietaryQr"));
                                                            } else {
                                                                if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                    extraParams.getString("isProprietaryQr");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                    extraParams.getInt("isProprietaryQr");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                    extraParams.getLong("isProprietaryQr");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls))) {
                                                                    extraParams.getDouble("isProprietaryQr");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                    extraParams.getJSONObject("isProprietaryQr");
                                                                }
                                                                boolValueOf3 = null;
                                                            }
                                                            if (boolValueOf3 != null) {
                                                                zBooleanValue = boolValueOf3.booleanValue();
                                                            } else {
                                                                zBooleanValue = false;
                                                            }
                                                            orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
                                                            if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                extraParams.getBoolean("source");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                extraParams.getString("source");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                extraParams.getInt("source");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                extraParams.getLong("source");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls))) {
                                                                extraParams.getDouble("source");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                extraParams.getJSONObject("source");
                                                            }
                                                            orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Boolean.class);
                                                            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                boolValueOf4 = Boolean.valueOf(extraParams.getBoolean("isPaytmMerchant"));
                                                            } else {
                                                                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                    extraParams.getString("isPaytmMerchant");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                    extraParams.getInt("isPaytmMerchant");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                    extraParams.getLong("isPaytmMerchant");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls))) {
                                                                    extraParams.getDouble("isPaytmMerchant");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                    extraParams.getJSONObject("isPaytmMerchant");
                                                                }
                                                                boolValueOf4 = null;
                                                            }
                                                            if (boolValueOf4 != null) {
                                                                zBooleanValue2 = boolValueOf4.booleanValue();
                                                            } else {
                                                                zBooleanValue2 = false;
                                                            }
                                                            orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                                                            z10 = zBooleanValue;
                                                            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                extraParams.getBoolean("utmMedium");
                                                            } else {
                                                                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                    string3 = extraParams.getString("utmMedium");
                                                                    if (string3 == null) {
                                                                    }
                                                                    str = string3;
                                                                    orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                                                    l11 = lValueOf2;
                                                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                        extraParams.getBoolean(SDKConstants.KEY_REFERENCE_ID);
                                                                    } else {
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                            string = extraParams.getString(SDKConstants.KEY_REFERENCE_ID);
                                                                            if (string == null) {
                                                                            }
                                                                            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                                extraParams.getBoolean("taskSegment");
                                                                            } else {
                                                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                                    string2 = extraParams.getString("taskSegment");
                                                                                    if (string2 == null) {
                                                                                        str2 = string2;
                                                                                    }
                                                                                    String str110 = str2;
                                                                                    str3 = string;
                                                                                    scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                                    extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                                    if (extraDataPluginYxejkub != null) {
                                                                                        extraDataPluginYxejkub.setRefId(str3);
                                                                                        Unit unit1113 = Unit.INSTANCE;
                                                                                    } else {
                                                                                        ExtraDataPlugin extraDataPlugin17 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                        extraDataPlugin17.setRefId(str3);
                                                                                        scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin17);
                                                                                        Unit unit1114 = Unit.INSTANCE;
                                                                                    }
                                                                                    instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                                    if (instrumentDataMTWLV != null) {
                                                                                        instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                                    }
                                                                                    scanPaymentModelClass.pYrsb(str110);
                                                                                    net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa17 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                                    queryParameter = uri.getQueryParameter("source");
                                                                                    if (queryParameter != null) {
                                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                                    } else {
                                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                                    }
                                                                                    scanPaymentModelClass.zlPyDfl(sFMiYa17.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                                    if (str != null) {
                                                                                        scanPaymentModelClass.yRR2N(str);
                                                                                    }
                                                                                    return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                                }
                                                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                                    extraParams.getInt("taskSegment");
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                                    extraParams.getLong("taskSegment");
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                                                    extraParams.getDouble("taskSegment");
                                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                                    extraParams.getJSONObject("taskSegment");
                                                                                }
                                                                            }
                                                                            str2 = null;
                                                                            String str111 = str2;
                                                                            str3 = string;
                                                                            scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                            extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                            if (extraDataPluginYxejkub != null) {
                                                                                extraDataPluginYxejkub.setRefId(str3);
                                                                                Unit unit1115 = Unit.INSTANCE;
                                                                            } else {
                                                                                ExtraDataPlugin extraDataPlugin18 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                extraDataPlugin18.setRefId(str3);
                                                                                scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin18);
                                                                                Unit unit1116 = Unit.INSTANCE;
                                                                            }
                                                                            instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                            if (instrumentDataMTWLV != null) {
                                                                                instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                            }
                                                                            scanPaymentModelClass.pYrsb(str111);
                                                                            net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa18 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                            queryParameter = uri.getQueryParameter("source");
                                                                            if (queryParameter != null) {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            } else {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            }
                                                                            scanPaymentModelClass.zlPyDfl(sFMiYa18.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                            if (str != null) {
                                                                                scanPaymentModelClass.yRR2N(str);
                                                                            }
                                                                            return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                        }
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                            extraParams.getInt(SDKConstants.KEY_REFERENCE_ID);
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                            extraParams.getLong(SDKConstants.KEY_REFERENCE_ID);
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                                                            extraParams.getDouble(SDKConstants.KEY_REFERENCE_ID);
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                            extraParams.getJSONObject(SDKConstants.KEY_REFERENCE_ID);
                                                                        }
                                                                    }
                                                                    string = null;
                                                                    orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                        extraParams.getBoolean("taskSegment");
                                                                    } else {
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                            string2 = extraParams.getString("taskSegment");
                                                                            if (string2 == null) {
                                                                                str2 = string2;
                                                                            }
                                                                            String str112 = str2;
                                                                            str3 = string;
                                                                            scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                            extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                            if (extraDataPluginYxejkub != null) {
                                                                                extraDataPluginYxejkub.setRefId(str3);
                                                                                Unit unit1117 = Unit.INSTANCE;
                                                                            } else {
                                                                                ExtraDataPlugin extraDataPlugin19 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                extraDataPlugin19.setRefId(str3);
                                                                                scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin19);
                                                                                Unit unit1118 = Unit.INSTANCE;
                                                                            }
                                                                            instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                            if (instrumentDataMTWLV != null) {
                                                                                instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                            }
                                                                            scanPaymentModelClass.pYrsb(str112);
                                                                            net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa19 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                            queryParameter = uri.getQueryParameter("source");
                                                                            if (queryParameter != null) {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            } else {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            }
                                                                            scanPaymentModelClass.zlPyDfl(sFMiYa19.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                            if (str != null) {
                                                                                scanPaymentModelClass.yRR2N(str);
                                                                            }
                                                                            return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                        }
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                            extraParams.getInt("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                            extraParams.getLong("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                                            extraParams.getDouble("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                            extraParams.getJSONObject("taskSegment");
                                                                        }
                                                                    }
                                                                    str2 = null;
                                                                    String str113 = str2;
                                                                    str3 = string;
                                                                    scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                    extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                    if (extraDataPluginYxejkub != null) {
                                                                        extraDataPluginYxejkub.setRefId(str3);
                                                                        Unit unit1119 = Unit.INSTANCE;
                                                                    } else {
                                                                        ExtraDataPlugin extraDataPlugin110 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                        extraDataPlugin110.setRefId(str3);
                                                                        scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin110);
                                                                        Unit unit11110 = Unit.INSTANCE;
                                                                    }
                                                                    instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                    if (instrumentDataMTWLV != null) {
                                                                        instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                    }
                                                                    scanPaymentModelClass.pYrsb(str113);
                                                                    net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa110 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                    queryParameter = uri.getQueryParameter("source");
                                                                    if (queryParameter != null) {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    } else {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    }
                                                                    scanPaymentModelClass.zlPyDfl(sFMiYa110.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                    if (str != null) {
                                                                        scanPaymentModelClass.yRR2N(str);
                                                                    }
                                                                    return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                }
                                                                if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                    extraParams.getInt("utmMedium");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                    extraParams.getLong("utmMedium");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls))) {
                                                                    extraParams.getDouble("utmMedium");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                    extraParams.getJSONObject("utmMedium");
                                                                }
                                                            }
                                                            string3 = null;
                                                            str = string3;
                                                            orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                                            l11 = lValueOf2;
                                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                extraParams.getBoolean(SDKConstants.KEY_REFERENCE_ID);
                                                            } else {
                                                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                    string = extraParams.getString(SDKConstants.KEY_REFERENCE_ID);
                                                                    if (string == null) {
                                                                    }
                                                                    orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                        extraParams.getBoolean("taskSegment");
                                                                    } else {
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                            string2 = extraParams.getString("taskSegment");
                                                                            if (string2 == null) {
                                                                                str2 = string2;
                                                                            }
                                                                            String str114 = str2;
                                                                            str3 = string;
                                                                            scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                            extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                            if (extraDataPluginYxejkub != null) {
                                                                                extraDataPluginYxejkub.setRefId(str3);
                                                                                Unit unit11111 = Unit.INSTANCE;
                                                                            } else {
                                                                                ExtraDataPlugin extraDataPlugin111 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                                extraDataPlugin111.setRefId(str3);
                                                                                scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin111);
                                                                                Unit unit11112 = Unit.INSTANCE;
                                                                            }
                                                                            instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                            if (instrumentDataMTWLV != null) {
                                                                                instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                            }
                                                                            scanPaymentModelClass.pYrsb(str114);
                                                                            net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa111 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                            queryParameter = uri.getQueryParameter("source");
                                                                            if (queryParameter != null) {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            } else {
                                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                            }
                                                                            scanPaymentModelClass.zlPyDfl(sFMiYa111.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                            if (str != null) {
                                                                                scanPaymentModelClass.yRR2N(str);
                                                                            }
                                                                            return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                        }
                                                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                            extraParams.getInt("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                            extraParams.getLong("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                                            extraParams.getDouble("taskSegment");
                                                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                            extraParams.getJSONObject("taskSegment");
                                                                        }
                                                                    }
                                                                    str2 = null;
                                                                    String str115 = str2;
                                                                    str3 = string;
                                                                    scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                    extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                    if (extraDataPluginYxejkub != null) {
                                                                        extraDataPluginYxejkub.setRefId(str3);
                                                                        Unit unit11113 = Unit.INSTANCE;
                                                                    } else {
                                                                        ExtraDataPlugin extraDataPlugin112 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                        extraDataPlugin112.setRefId(str3);
                                                                        scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin112);
                                                                        Unit unit11114 = Unit.INSTANCE;
                                                                    }
                                                                    instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                    if (instrumentDataMTWLV != null) {
                                                                        instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                    }
                                                                    scanPaymentModelClass.pYrsb(str115);
                                                                    net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa112 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                    queryParameter = uri.getQueryParameter("source");
                                                                    if (queryParameter != null) {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    } else {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    }
                                                                    scanPaymentModelClass.zlPyDfl(sFMiYa112.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                    if (str != null) {
                                                                        scanPaymentModelClass.yRR2N(str);
                                                                    }
                                                                    return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                }
                                                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                    extraParams.getInt(SDKConstants.KEY_REFERENCE_ID);
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                    extraParams.getLong(SDKConstants.KEY_REFERENCE_ID);
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                                                    extraParams.getDouble(SDKConstants.KEY_REFERENCE_ID);
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                    extraParams.getJSONObject(SDKConstants.KEY_REFERENCE_ID);
                                                                }
                                                            }
                                                            string = null;
                                                            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                                extraParams.getBoolean("taskSegment");
                                                            } else {
                                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                    string2 = extraParams.getString("taskSegment");
                                                                    if (string2 == null) {
                                                                        str2 = string2;
                                                                    }
                                                                    String str116 = str2;
                                                                    str3 = string;
                                                                    scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                    extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                    if (extraDataPluginYxejkub != null) {
                                                                        extraDataPluginYxejkub.setRefId(str3);
                                                                        Unit unit11115 = Unit.INSTANCE;
                                                                    } else {
                                                                        ExtraDataPlugin extraDataPlugin113 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                        extraDataPlugin113.setRefId(str3);
                                                                        scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin113);
                                                                        Unit unit11116 = Unit.INSTANCE;
                                                                    }
                                                                    instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                    if (instrumentDataMTWLV != null) {
                                                                        instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                    }
                                                                    scanPaymentModelClass.pYrsb(str116);
                                                                    net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa113 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                    queryParameter = uri.getQueryParameter("source");
                                                                    if (queryParameter != null) {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    } else {
                                                                        mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                    }
                                                                    scanPaymentModelClass.zlPyDfl(sFMiYa113.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                    if (str != null) {
                                                                        scanPaymentModelClass.yRR2N(str);
                                                                    }
                                                                    return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                                }
                                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                    extraParams.getInt("taskSegment");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                    extraParams.getLong("taskSegment");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                                    extraParams.getDouble("taskSegment");
                                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                    extraParams.getJSONObject("taskSegment");
                                                                }
                                                            }
                                                            str2 = null;
                                                            String str117 = str2;
                                                            str3 = string;
                                                            scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                            extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                            if (extraDataPluginYxejkub != null) {
                                                                extraDataPluginYxejkub.setRefId(str3);
                                                                Unit unit11117 = Unit.INSTANCE;
                                                            } else {
                                                                ExtraDataPlugin extraDataPlugin114 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                extraDataPlugin114.setRefId(str3);
                                                                scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin114);
                                                                Unit unit11118 = Unit.INSTANCE;
                                                            }
                                                            instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                            if (instrumentDataMTWLV != null) {
                                                                instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                            }
                                                            scanPaymentModelClass.pYrsb(str117);
                                                            net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa114 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                            queryParameter = uri.getQueryParameter("source");
                                                            if (queryParameter != null) {
                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                            } else {
                                                                mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                            }
                                                            scanPaymentModelClass.zlPyDfl(sFMiYa114.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                            if (str != null) {
                                                                scanPaymentModelClass.yRR2N(str);
                                                            }
                                                            return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                        }
                                                        extraParams.getInt("startTime");
                                                    }
                                                    orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(String.class);
                                                    if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls4))) {
                                                        extraParams.getBoolean("source");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(String.class))) {
                                                        extraParams.getString("source");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls3))) {
                                                        extraParams.getInt("source");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls2))) {
                                                        extraParams.getLong("source");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(cls))) {
                                                        extraParams.getDouble("source");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass5, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                        extraParams.getJSONObject("source");
                                                    }
                                                } catch (Exception unused3) {
                                                }
                                                if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls4))) {
                                                    boolValueOf3 = Boolean.valueOf(extraParams.getBoolean("isProprietaryQr"));
                                                } else {
                                                    if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(String.class))) {
                                                        extraParams.getString("isProprietaryQr");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls3))) {
                                                        extraParams.getInt("isProprietaryQr");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls2))) {
                                                        extraParams.getLong("isProprietaryQr");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(cls))) {
                                                        extraParams.getDouble("isProprietaryQr");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass6, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                        extraParams.getJSONObject("isProprietaryQr");
                                                    }
                                                    boolValueOf3 = null;
                                                }
                                            } catch (Exception unused4) {
                                            }
                                            orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(Boolean.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls4))) {
                                                boolValueOf4 = Boolean.valueOf(extraParams.getBoolean("isPaytmMerchant"));
                                            } else {
                                                if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(String.class))) {
                                                    extraParams.getString("isPaytmMerchant");
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls3))) {
                                                    extraParams.getInt("isPaytmMerchant");
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls2))) {
                                                    extraParams.getLong("isPaytmMerchant");
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(cls))) {
                                                    extraParams.getDouble("isPaytmMerchant");
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass4, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                    extraParams.getJSONObject("isPaytmMerchant");
                                                }
                                                boolValueOf4 = null;
                                            }
                                        } catch (Exception unused5) {
                                        }
                                        if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls4))) {
                                            extraParams.getBoolean("utmMedium");
                                        } else {
                                            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(String.class))) {
                                                string3 = extraParams.getString("utmMedium");
                                                if (string3 == null) {
                                                }
                                                str = string3;
                                                orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                                l11 = lValueOf2;
                                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls4))) {
                                                    extraParams.getBoolean(SDKConstants.KEY_REFERENCE_ID);
                                                } else {
                                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                                        string = extraParams.getString(SDKConstants.KEY_REFERENCE_ID);
                                                        if (string == null) {
                                                        }
                                                        orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                            extraParams.getBoolean("taskSegment");
                                                        } else {
                                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                                string2 = extraParams.getString("taskSegment");
                                                                if (string2 == null) {
                                                                    str2 = string2;
                                                                }
                                                                String str118 = str2;
                                                                str3 = string;
                                                                scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                                extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                                if (extraDataPluginYxejkub != null) {
                                                                    extraDataPluginYxejkub.setRefId(str3);
                                                                    Unit unit11119 = Unit.INSTANCE;
                                                                } else {
                                                                    ExtraDataPlugin extraDataPlugin115 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                                    extraDataPlugin115.setRefId(str3);
                                                                    scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin115);
                                                                    Unit unit111110 = Unit.INSTANCE;
                                                                }
                                                                instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                                if (instrumentDataMTWLV != null) {
                                                                    instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                                }
                                                                scanPaymentModelClass.pYrsb(str118);
                                                                net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa115 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                                queryParameter = uri.getQueryParameter("source");
                                                                if (queryParameter != null) {
                                                                    mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                } else {
                                                                    mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                                }
                                                                scanPaymentModelClass.zlPyDfl(sFMiYa115.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                                if (str != null) {
                                                                    scanPaymentModelClass.yRR2N(str);
                                                                }
                                                                return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                            }
                                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                                extraParams.getInt("taskSegment");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                                extraParams.getLong("taskSegment");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                                extraParams.getDouble("taskSegment");
                                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                                extraParams.getJSONObject("taskSegment");
                                                            }
                                                        }
                                                        str2 = null;
                                                        String str119 = str2;
                                                        str3 = string;
                                                        scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                        extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                        if (extraDataPluginYxejkub != null) {
                                                            extraDataPluginYxejkub.setRefId(str3);
                                                            Unit unit111111 = Unit.INSTANCE;
                                                        } else {
                                                            ExtraDataPlugin extraDataPlugin116 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                            extraDataPlugin116.setRefId(str3);
                                                            scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin116);
                                                            Unit unit111112 = Unit.INSTANCE;
                                                        }
                                                        instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                        if (instrumentDataMTWLV != null) {
                                                            instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                        }
                                                        scanPaymentModelClass.pYrsb(str119);
                                                        net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa116 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                        queryParameter = uri.getQueryParameter("source");
                                                        if (queryParameter != null) {
                                                            mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                        } else {
                                                            mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                        }
                                                        scanPaymentModelClass.zlPyDfl(sFMiYa116.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                        if (str != null) {
                                                            scanPaymentModelClass.yRR2N(str);
                                                        }
                                                        return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                    }
                                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls3))) {
                                                        extraParams.getInt(SDKConstants.KEY_REFERENCE_ID);
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls2))) {
                                                        extraParams.getLong(SDKConstants.KEY_REFERENCE_ID);
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                                        extraParams.getDouble(SDKConstants.KEY_REFERENCE_ID);
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                        extraParams.getJSONObject(SDKConstants.KEY_REFERENCE_ID);
                                                    }
                                                }
                                                string = null;
                                                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                    extraParams.getBoolean("taskSegment");
                                                } else {
                                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                        string2 = extraParams.getString("taskSegment");
                                                        if (string2 == null) {
                                                            str2 = string2;
                                                        }
                                                        String str1110 = str2;
                                                        str3 = string;
                                                        scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                        extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                        if (extraDataPluginYxejkub != null) {
                                                            extraDataPluginYxejkub.setRefId(str3);
                                                            Unit unit111113 = Unit.INSTANCE;
                                                        } else {
                                                            ExtraDataPlugin extraDataPlugin117 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                            extraDataPlugin117.setRefId(str3);
                                                            scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin117);
                                                            Unit unit111114 = Unit.INSTANCE;
                                                        }
                                                        instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                        if (instrumentDataMTWLV != null) {
                                                            instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                        }
                                                        scanPaymentModelClass.pYrsb(str1110);
                                                        net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa117 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                        queryParameter = uri.getQueryParameter("source");
                                                        if (queryParameter != null) {
                                                            mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                        } else {
                                                            mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                        }
                                                        scanPaymentModelClass.zlPyDfl(sFMiYa117.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                        if (str != null) {
                                                            scanPaymentModelClass.yRR2N(str);
                                                        }
                                                        return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                    }
                                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                        extraParams.getInt("taskSegment");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                        extraParams.getLong("taskSegment");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                        extraParams.getDouble("taskSegment");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                        extraParams.getJSONObject("taskSegment");
                                                    }
                                                }
                                                str2 = null;
                                                String str1111 = str2;
                                                str3 = string;
                                                scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                if (extraDataPluginYxejkub != null) {
                                                    extraDataPluginYxejkub.setRefId(str3);
                                                    Unit unit111115 = Unit.INSTANCE;
                                                } else {
                                                    ExtraDataPlugin extraDataPlugin118 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                    extraDataPlugin118.setRefId(str3);
                                                    scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin118);
                                                    Unit unit111116 = Unit.INSTANCE;
                                                }
                                                instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                if (instrumentDataMTWLV != null) {
                                                    instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                }
                                                scanPaymentModelClass.pYrsb(str1111);
                                                net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa118 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                queryParameter = uri.getQueryParameter("source");
                                                if (queryParameter != null) {
                                                    mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                } else {
                                                    mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                }
                                                scanPaymentModelClass.zlPyDfl(sFMiYa118.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                if (str != null) {
                                                    scanPaymentModelClass.yRR2N(str);
                                                }
                                                return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                            }
                                            if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls3))) {
                                                extraParams.getInt("utmMedium");
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls2))) {
                                                extraParams.getLong("utmMedium");
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(cls))) {
                                                extraParams.getDouble("utmMedium");
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass3, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                extraParams.getJSONObject("utmMedium");
                                            }
                                        }
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls4))) {
                                            extraParams.getBoolean(SDKConstants.KEY_REFERENCE_ID);
                                        } else {
                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(String.class))) {
                                                string = extraParams.getString(SDKConstants.KEY_REFERENCE_ID);
                                                if (string == null) {
                                                }
                                                orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                                                    extraParams.getBoolean("taskSegment");
                                                } else {
                                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                                        string2 = extraParams.getString("taskSegment");
                                                        if (string2 == null) {
                                                            str2 = string2;
                                                        }
                                                        String str1112 = str2;
                                                        str3 = string;
                                                        scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                        extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                        if (extraDataPluginYxejkub != null) {
                                                            extraDataPluginYxejkub.setRefId(str3);
                                                            Unit unit111117 = Unit.INSTANCE;
                                                        } else {
                                                            ExtraDataPlugin extraDataPlugin119 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                            extraDataPlugin119.setRefId(str3);
                                                            scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin119);
                                                            Unit unit111118 = Unit.INSTANCE;
                                                        }
                                                        instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                        if (instrumentDataMTWLV != null) {
                                                            instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                        }
                                                        scanPaymentModelClass.pYrsb(str1112);
                                                        net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa119 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                        queryParameter = uri.getQueryParameter("source");
                                                        if (queryParameter != null) {
                                                            mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                        } else {
                                                            mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                        }
                                                        scanPaymentModelClass.zlPyDfl(sFMiYa119.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                        if (str != null) {
                                                            scanPaymentModelClass.yRR2N(str);
                                                        }
                                                        return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                                    }
                                                    if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                                        extraParams.getInt("taskSegment");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                                        extraParams.getLong("taskSegment");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                                        extraParams.getDouble("taskSegment");
                                                    } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                        extraParams.getJSONObject("taskSegment");
                                                    }
                                                }
                                                str2 = null;
                                                String str1113 = str2;
                                                str3 = string;
                                                scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                                extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                                if (extraDataPluginYxejkub != null) {
                                                    extraDataPluginYxejkub.setRefId(str3);
                                                    Unit unit111119 = Unit.INSTANCE;
                                                } else {
                                                    ExtraDataPlugin extraDataPlugin1110 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                                    extraDataPlugin1110.setRefId(str3);
                                                    scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin1110);
                                                    Unit unit1111110 = Unit.INSTANCE;
                                                }
                                                instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                                if (instrumentDataMTWLV != null) {
                                                    instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                                }
                                                scanPaymentModelClass.pYrsb(str1113);
                                                net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa1110 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                                queryParameter = uri.getQueryParameter("source");
                                                if (queryParameter != null) {
                                                    mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                } else {
                                                    mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                                }
                                                scanPaymentModelClass.zlPyDfl(sFMiYa1110.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                                if (str != null) {
                                                    scanPaymentModelClass.yRR2N(str);
                                                }
                                                return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                                            }
                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls3))) {
                                                extraParams.getInt(SDKConstants.KEY_REFERENCE_ID);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls2))) {
                                                extraParams.getLong(SDKConstants.KEY_REFERENCE_ID);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(cls))) {
                                                extraParams.getDouble(SDKConstants.KEY_REFERENCE_ID);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                                extraParams.getJSONObject(SDKConstants.KEY_REFERENCE_ID);
                                            }
                                        }
                                    } catch (Exception unused6) {
                                    }
                                    orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                    l11 = lValueOf2;
                                } catch (Exception unused7) {
                                    l11 = lValueOf2;
                                }
                                string3 = null;
                                str = string3;
                            } catch (Exception unused8) {
                                str = null;
                            }
                            orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(String.class);
                            z10 = zBooleanValue;
                        } catch (Exception unused9) {
                            z10 = zBooleanValue;
                        }
                        orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls4))) {
                            extraParams.getBoolean("taskSegment");
                        } else {
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                                string2 = extraParams.getString("taskSegment");
                                if (string2 == null) {
                                    str2 = string2;
                                }
                                String str1114 = str2;
                                str3 = string;
                                scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
                                extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                                if (extraDataPluginYxejkub != null) {
                                    extraDataPluginYxejkub.setRefId(str3);
                                    Unit unit1111111 = Unit.INSTANCE;
                                } else {
                                    ExtraDataPlugin extraDataPlugin1111 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
                                    extraDataPlugin1111.setRefId(str3);
                                    scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin1111);
                                    Unit unit1111112 = Unit.INSTANCE;
                                }
                                instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
                                if (instrumentDataMTWLV != null) {
                                    instrumentDataMTWLV.jdF33N(zBooleanValue2);
                                }
                                scanPaymentModelClass.pYrsb(str1114);
                                net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa1111 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
                                queryParameter = uri.getQueryParameter("source");
                                if (queryParameter != null) {
                                    mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                } else {
                                    mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
                                }
                                scanPaymentModelClass.zlPyDfl(sFMiYa1111.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
                                if (str != null) {
                                    scanPaymentModelClass.yRR2N(str);
                                }
                                return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
                            }
                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls3))) {
                                extraParams.getInt("taskSegment");
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls2))) {
                                extraParams.getLong("taskSegment");
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(cls))) {
                                extraParams.getDouble("taskSegment");
                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(JSONObject.class))) {
                                extraParams.getJSONObject("taskSegment");
                            }
                        }
                    } catch (Exception unused10) {
                    }
                    orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(Boolean.class);
                    l10 = lValueOf;
                } catch (Exception unused11) {
                    l10 = lValueOf;
                }
                orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(Long.class);
            } catch (Exception unused12) {
            }
        } catch (Exception unused13) {
        }
        lValueOf = null;
        lValueOf2 = null;
        if (boolValueOf3 != null) {
            zBooleanValue = boolValueOf3.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (boolValueOf4 != null) {
            zBooleanValue2 = boolValueOf4.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        string = null;
        str2 = null;
        String str1115 = str2;
        str3 = string;
        scanPaymentModelClassI8UtiT = ScanPaymentModelClass.i8UtiT(scanPaymentModelClass, uri, boolValueOf2, boolValueOf, l11, l10, Boolean.valueOf(z10), null, 64, null);
        extraDataPluginYxejkub = scanPaymentModelClassI8UtiT.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
        if (extraDataPluginYxejkub != null) {
            extraDataPluginYxejkub.setRefId(str3);
            Unit unit1111113 = Unit.INSTANCE;
        } else {
            ExtraDataPlugin extraDataPlugin1112 = new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null);
            extraDataPlugin1112.setRefId(str3);
            scanPaymentModelClassI8UtiT.rrOpSI(extraDataPlugin1112);
            Unit unit1111114 = Unit.INSTANCE;
        }
        instrumentDataMTWLV = scanPaymentModelClass.getInstrumentData();
        if (instrumentDataMTWLV != null) {
            instrumentDataMTWLV.jdF33N(zBooleanValue2);
        }
        scanPaymentModelClass.pYrsb(str1115);
        net.one97.paytm.moneytransfer.eas.helper.SFMiYa sFMiYa1112 = net.one97.paytm.moneytransfer.eas.helper.SFMiYa.eszJ2B0a;
        queryParameter = uri.getQueryParameter("source");
        if (queryParameter != null) {
            mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
        } else {
            mPCChatSourceTrackerCeTXybVl = UpiUtilsKT.eszJ2B0a.ceTXybVl("3p_qr", CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER, MapsKt.mapOf(new Pair("event_category", "3p_qr"), new Pair("event_label5", "fragment")));
        }
        scanPaymentModelClass.zlPyDfl(sFMiYa1112.oZ7qYn(mPCChatSourceTrackerCeTXybVl));
        if (str != null) {
            scanPaymentModelClass.yRR2N(str);
        }
        return EasComposeFragment.INSTANCE.eLbhX59K(scanPaymentModelClass, net.one97.paytm.upi.transaction.common.models.GU39Hcg.JQAVH.INSTANCE, true);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void checkDeepLinking(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        p745yi.MY3jR.aXYSYCVY(context, url);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void dUI84(Activity activity, Fragment fragment, String targetClassName, Bundle bundle, Exception error1, boolean finishCurrent, boolean startForResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        UvR31Td.uYRSwDm(activity, fragment, targetClassName, bundle, error1, finishCurrent, startForResult);
    }

    public final String dhljW() {
        return (String) this.LITE_PAY_TXN_STATUS.getValue();
    }

    public boolean e13FQ6(Uri uri, boolean isProprietaryQr) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.contains$default((CharSequence) string, (CharSequence) SDKConstants.DEEP_LINK_UPI_QUERY, false, 2, (Object) null) && !isProprietaryQr;
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void eLbhX59K(Context context, Long cv, Long cv1, Long respTime, String vertical, String flow, String screenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        try {
            PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
            n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value);
            n1vNRFSd.qTUhfZ(screenName);
            n1vNRFSd.tV9jQB5(flow);
            n1vNRFSd.aB0u11((cv != null ? Integer.valueOf((int) cv.longValue()) : null).intValue());
            n1vNRFSd.sgCXktTD((cv1 != null ? Integer.valueOf((int) cv1.longValue()) : null).intValue());
            if (respTime != null) {
                n1vNRFSd.tF6en9aP(respTime.longValue());
            }
            PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, context);
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public boolean eszJ2B0a() {
        return OAuthPreferenceHelper.eszJ2B0a.ceTXybVl();
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void fireP2PGAEvent(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RiskInformationController.aXYSYCVY().eszJ2B0a();
        p454op.HicDZW hicDZWAXYSYCVY = p454op.HicDZW.aXYSYCVY(context);
        hicDZWAXYSYCVY.zPJpxWz(op.HicDZW.N1vNRFSd.SEND_MONEY_SUMMARY);
        hicDZWAXYSYCVY.osx7Pl0E(op.HicDZW.MY3jR.SUCCESSFUL_TRANS);
        hicDZWAXYSYCVY.ivfTYNl(context);
    }

    public final ChatPayeeUser gbFHS2() {
        String strGOqrBax = p497q7.LNd998w.gOqrBax(getApplicationContext());
        if (strGOqrBax == null || StringsKt.isBlank(strGOqrBax)) {
            return null;
        }
        return new CustomerChatPayeeUser(strGOqrBax, p497q7.Lx1jI.ueK9oLv(getApplicationContext()), p497q7.Lx1jI.jQ1un5PA(getApplicationContext()), p497q7.Lx1jI.ueK9oLv(getApplicationContext()), p497q7.Lx1jI.k3b39g5(getApplicationContext()));
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public Application getApplication() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public Context getApplicationContext() {
        return CJRJarvisApplication.INSTANCE.aXYSYCVY();
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public ContextWrapper getBaseContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(context);
        Intrinsics.checkNotNullExpressionValue(contextThemeWrapperOsx7Pl0E, "wrapContext(...)");
        return contextThemeWrapperOsx7Pl0E;
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public boolean getBooleanfromGTM(String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mK94T(key, defaultValue);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public int getIntfromGTM(String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().pIeOLUO0(key, defaultValue);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public String getStringfromGTM(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().mO2eijT(key);
    }

    public final String htsFy() {
        return (String) this.LITE_PAY_DEBIT_API_STATUS.getValue();
    }

    public void iQPti() {
        oqgjooY().nyeBEo("app_stopped_timestamp", System.currentTimeMillis(), true);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void ivfTYNl(Context context, SplitLaunchDetail splitLaunchDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(splitLaunchDetail, "splitLaunchDetail");
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void jAM6dcNA(Context context, ChatPayeeUser sender, ChatPayeeUser receiver, MTSDKPostPaymentResponse response, MPCChatSourceTracker sourceTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        ChatDeepLinkHandler.eszJ2B0a.nyeBEo(context, sender, receiver, response, null, new ChatLaunchOption.None(), sourceTracker);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k1RnCK1W(final PaytmActivity activity, final UpiLiteTxnBridgeData txnBridgeData, final Function0 onArqcFetchCompleted) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(txnBridgeData, "txnBridgeData");
        Intrinsics.checkNotNullParameter(onArqcFetchCompleted, "onArqcFetchCompleted");
        yRhi0ouT("startH5LiteTxnFlow", "started arqc flow");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        activity.runOnUiThread(new Runnable() { // from class: net.one97.paytm.moneytransfer.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                MoneyTransferImplProvider.pIeOLUO0(objectRef, activity);
            }
        });
        UpiPluginUPILiteInteractor upiPluginUPILiteInteractor = UpiPluginUPILiteInteractor.eszJ2B0a;
        String txnId = txnBridgeData.getTxnId();
        Intrinsics.checkNotNull(txnId);
        String amount = txnBridgeData.getAmount();
        Intrinsics.checkNotNull(amount);
        UpiLrnDetails lrnBlock = txnBridgeData.getLrnBlock();
        Intrinsics.checkNotNull(lrnBlock);
        String payeeVpa = txnBridgeData.getPayeeVpa();
        Intrinsics.checkNotNull(payeeVpa);
        String payeeName = txnBridgeData.getPayeeName();
        Intrinsics.checkNotNull(payeeName);
        String payerVpa = txnBridgeData.getPayerVpa();
        Intrinsics.checkNotNull(payerVpa);
        String type = net.one97.paytm.pluginupi.common.utils.NUIvmoc.Pay.getType();
        String pspName = txnBridgeData.getPspName();
        Intrinsics.checkNotNull(pspName);
        upiPluginUPILiteInteractor.asrpyB(activity, txnId, amount, lrnBlock, payeeVpa, payeeName, payerVpa, type, pspName, CJRCommonNetworkCall.VerticalId.f809H5, "H5LiteTxn", "H5Page", (DeviceIntegrityObserver) objectRef.element, new Function4() { // from class: net.one97.paytm.moneytransfer.JQAVH
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MoneyTransferImplProvider.cNOKsX(onArqcFetchCompleted, this, txnBridgeData, (String) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2, ((Boolean) obj3).booleanValue(), (Map) obj4);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00ae  */
    public final Pair kOOHmYh(net.one97.paytm.pluginupi.common.model.SFMiYa response) {
        JsonObject asJsonObject;
        String status;
        net.one97.paytm.pluginupi.common.model.AAnYcst aAnYcst = response instanceof net.one97.paytm.pluginupi.common.model.AAnYcst ? (net.one97.paytm.pluginupi.common.model.AAnYcst) response : null;
        try {
            asJsonObject = new Gson().toJsonTree(aAnYcst).getAsJsonObject();
            if (aAnYcst != null) {
                try {
                    aAnYcst.setNetworkResponse(null);
                    Object mobileAppData = aAnYcst.getMobileAppData();
                    CWlPQz9u cWlPQz9u = mobileAppData instanceof CWlPQz9u ? (CWlPQz9u) mobileAppData : null;
                    if (cWlPQz9u != null) {
                        cWlPQz9u.setNetworkResponse(null);
                        CWlPQz9u.MY3jR details = cWlPQz9u.getDetails();
                        if (details == null) {
                            details = null;
                        }
                        if (details != null) {
                            status = details.getStatus();
                            try {
                                details.setNetworkResponse(null);
                                JsonObject asJsonObject2 = new Gson().toJsonTree(aAnYcst).getAsJsonObject();
                                asJsonObject2.remove("isUpiLite");
                                asJsonObject2.remove("response");
                                asJsonObject2.remove("isPaytmOp");
                                asJsonObject2.remove("isCommonPayApi");
                                asJsonObject2.remove("success");
                                asJsonObject2.remove("MobileAppData");
                                JsonObject asJsonObject3 = new Gson().toJsonTree(details).getAsJsonObject();
                                asJsonObject3.remove("type");
                                for (Map.Entry<String, JsonElement> entry : asJsonObject3.entrySet()) {
                                    Intrinsics.checkNotNull(entry);
                                    asJsonObject2.add(entry.getKey(), entry.getValue());
                                }
                                asJsonObject = asJsonObject2;
                            } catch (Exception e10) {
                                e = e10;
                                yRhi0ouT("startCheckStatusApiCall", "exception in success -> " + e.getLocalizedMessage());
                            }
                        } else {
                            status = null;
                        }
                    } else {
                        status = null;
                    }
                } catch (Exception e11) {
                    e = e11;
                    status = null;
                }
            } else {
                status = null;
            }
        } catch (Exception e12) {
            e = e12;
            asJsonObject = null;
            status = null;
        }
        return new Pair(status, asJsonObject != null ? asJsonObject.toString() : null);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public kotlinx.coroutines.flow.HicDZW mTWLV(CJRCommonNetworkCall.VerticalId verticalId, PTLUthQueryBuilder query) {
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(query, "query");
        return ZTkvew3.eszJ2B0a.ivfTYNl(verticalId, query);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    /* JADX INFO: renamed from: n84TFkA9, reason: from getter */
    public net.one97.paytm.upi.transaction.mandate.utils.JQAVH getMtBackPressedEvent() {
        return this.mtBackPressedEvent;
    }

    public final void nZaGFW() {
        JSONObject jSONObject = new JSONObject();
        try {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new HicDZW(new JSONObject(), jSONObject, null), 3, null);
        } catch (Exception e10) {
            e10.toString();
        }
    }

    public final String oFBLnx7() {
        return (String) this.SUCCESS.getValue();
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void oZ7qYn(Context context, String name, String identifier, p664vo.RFQ3AA8 transferMode, ReceiverUserState receiverUserState, ContactDetail payee, MPCChatSourceTracker mpcChatSourceTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(transferMode, "transferMode");
        Intrinsics.checkNotNullParameter(receiverUserState, "receiverUserState");
        Intrinsics.checkNotNullParameter(payee, "payee");
        Intrinsics.checkNotNullParameter(mpcChatSourceTracker, "mpcChatSourceTracker");
        ChatPayeeUser chatPayeeUserGbFHS2 = gbFHS2();
        if (chatPayeeUserGbFHS2 == null) {
            return;
        }
        ChatDeepLinkHandler.aNB31q(ChatDeepLinkHandler.eszJ2B0a, context, chatPayeeUserGbFHS2, new CustomerChatPayeeUser(identifier, name, payee.getPrimaryPhoneNumber(), name, payee.getDisplayImageUrl()), null, null, null, new SubTitleDetails.UpiId(identifier, new BankingInfo(null, null, null, null, receiverUserState)), mpcChatSourceTracker, false, false, 768, null);
    }

    public final C6.AAnYcst oqgjooY() {
        return CPitRVD.eszJ2B0a.eszJ2B0a(CJRJarvisApplication.INSTANCE.aXYSYCVY());
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void osx7Pl0E(Activity activity, Fragment fragment, Xe.RFQ3AA8 twoFaWalletModelForAuth) {
        Intrinsics.checkNotNullParameter(twoFaWalletModelForAuth, "twoFaWalletModelForAuth");
        if (activity == null || activity.isFinishing()) {
            return;
        }
        PBAuthServiceV2 pBAuthServiceV2 = new PBAuthServiceV2();
        pBAuthServiceV2.setScope(twoFaWalletModelForAuth.getScope());
        pBAuthServiceV2.setClientId(twoFaWalletModelForAuth.getClientId());
        pBAuthServiceV2.setUserToken(twoFaWalletModelForAuth.getUserToken());
        pBAuthServiceV2.setJwToken(twoFaWalletModelForAuth.getJwToken());
        pBAuthServiceV2.setFlowType(twoFaWalletModelForAuth.getFlowType());
        pBAuthServiceV2.setRequestId(twoFaWalletModelForAuth.getRequestId());
        pBAuthServiceV2.setSingleUseToken(twoFaWalletModelForAuth.isSingleUseToken());
        pBAuthServiceV2.setContextId(twoFaWalletModelForAuth.getContextId());
        pBAuthServiceV2.setContextMetaData(twoFaWalletModelForAuth.getContextMetaData());
        pBAuthServiceV2.setDeviceBindingConfig(new DeviceBindingConfig(twoFaWalletModelForAuth.getDeviceBindingConfig().getFlowName(), twoFaWalletModelForAuth.getDeviceBindingConfig().getScreenName(), twoFaWalletModelForAuth.getDeviceBindingConfig().getVerticalName()));
        int i10 = AAnYcst.eszJ2B0a[twoFaWalletModelForAuth.getPasscodeStatus().ordinal()];
        if (i10 == 1) {
            pBAuthServiceV2.setPasscodeExist(PasscodeSetStatus.PASSCODE_SET);
        } else if (i10 == 2) {
            pBAuthServiceV2.setPasscodeExist(PasscodeSetStatus.PASSCODE_NOT_SET);
        } else if (i10 != 3) {
            pBAuthServiceV2.setPasscodeExist(PasscodeSetStatus.PASSCODE_SET_UNKNOWN);
        } else {
            pBAuthServiceV2.setPasscodeExist(PasscodeSetStatus.PASSCODE_SET_UNKNOWN);
        }
        PBAuthServiceV2.PBUIService pBUIService = new PBAuthServiceV2.PBUIService();
        Xe.LNd998w twoFaWalletAuthUIModel = twoFaWalletModelForAuth.getTwoFaWalletAuthUIModel();
        String title = twoFaWalletAuthUIModel != null ? twoFaWalletAuthUIModel.getTitle() : null;
        if (title == null) {
            title = "";
        }
        pBUIService.setTitle(title);
        Xe.LNd998w twoFaWalletAuthUIModel2 = twoFaWalletModelForAuth.getTwoFaWalletAuthUIModel();
        String descp = twoFaWalletAuthUIModel2 != null ? twoFaWalletAuthUIModel2.getDescp() : null;
        pBUIService.setDescp(descp != null ? descp : "");
        Xe.LNd998w twoFaWalletAuthUIModel3 = twoFaWalletModelForAuth.getTwoFaWalletAuthUIModel();
        pBUIService.setBiometricRequired(twoFaWalletAuthUIModel3 != null ? twoFaWalletAuthUIModel3.isBiometricRequired() : false);
        Xe.LNd998w twoFaWalletAuthUIModel4 = twoFaWalletModelForAuth.getTwoFaWalletAuthUIModel();
        pBUIService.setForgetPasscodeFlowRequired(twoFaWalletAuthUIModel4 != null ? twoFaWalletAuthUIModel4.isForgetPasscodeFlowRequired() : false);
        pBAuthServiceV2.setUiService(pBUIService);
        AL02fFI.qLLw0g(AL02fFI.eszJ2B0a, activity, pBAuthServiceV2, new N1vNRFSd(), null, 8, null);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void oyaOvpOs(Context context, String customMessage, String customMessage1, String screenName, String flow, Integer errorCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flow, "flow");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value);
        n1vNRFSd.qTUhfZ(screenName);
        n1vNRFSd.tV9jQB5(flow);
        n1vNRFSd.pIeOLUO0(customMessage);
        n1vNRFSd.cNOKsX(customMessage1);
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, context);
    }

    public final void pGHyP(String flow, String action, String status, String apiResponse) {
        try {
            net.one97.paytm.pluginupi.eventflux.GU39Hcg.njNibPNp.q1ORKN(EventType.NATIVE_TO_H5_FLOW, new UpiLiteTxnEventModel(flow, action, status, apiResponse));
        } catch (Exception e10) {
            yRhi0ouT("publishH5FluxEvent", "exception firing h5 flux event-> " + e10.getLocalizedMessage());
        }
    }

    public final LitePayModel pXVfQS(UpiLiteTxnBridgeData txnBridgeData, String arqc) {
        String txnId = txnBridgeData.getTxnId();
        Intrinsics.checkNotNull(txnId);
        String amount = txnBridgeData.getAmount();
        Intrinsics.checkNotNull(amount);
        String txnType = txnBridgeData.getTxnType();
        Intrinsics.checkNotNull(txnType);
        String payMode = txnBridgeData.getPayMode();
        String payerVpa = txnBridgeData.getPayerVpa();
        Intrinsics.checkNotNull(payerVpa);
        String payerMobileNo = txnBridgeData.getPayerMobileNo();
        Intrinsics.checkNotNull(payerMobileNo);
        UpiLrnDetails lrnBlock = txnBridgeData.getLrnBlock();
        String lrn = lrnBlock != null ? lrnBlock.getLrn() : null;
        Intrinsics.checkNotNull(lrn);
        String payeeName = txnBridgeData.getPayeeName();
        Intrinsics.checkNotNull(payeeName);
        String payeeVpa = txnBridgeData.getPayeeVpa();
        Intrinsics.checkNotNull(payeeVpa);
        String payeeMobileNo = txnBridgeData.getPayeeMobileNo();
        String payeeType = txnBridgeData.getPayeeType();
        Intrinsics.checkNotNull(payeeType);
        return new LitePayModel(txnId, amount, txnType, payMode, payerVpa, payerMobileNo, lrn, payeeName, payeeVpa, payeeMobileNo, payeeType, txnBridgeData.getPayeeMcc(), arqc, txnBridgeData.getNote(), txnBridgeData.getInitiationMode(), txnBridgeData.getData(), txnBridgeData.getMerchantTxnId(), txnBridgeData.getMerchantOrderId(), txnBridgeData.getMerchantId(), txnBridgeData.getRefId(), txnBridgeData.getLiteBalance(), txnBridgeData.getPurpose(), txnBridgeData.getExtendedInfo(), txnBridgeData.getOnusMerchant(), txnBridgeData.getChannelCode());
    }

    public void pv6OM(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        if (qCP0O()) {
            Intrinsics.checkNotNull(applicationContext);
            aB0u11(applicationContext);
        }
        if (this.hasValidatedBioAuthOnLaunch.compareAndSet(false, true)) {
            Intrinsics.checkNotNull(applicationContext);
            yiLiUsMh(applicationContext);
        }
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void q1ORKN(Activity activity, Fragment fragment, String targetClassName, Bundle bundle, Exception error1, boolean finishCurrent, boolean startForResult, int requestCode) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        UvR31Td.mK94T(activity, fragment, targetClassName, bundle, error1, finishCurrent, startForResult, requestCode);
    }

    public final boolean qCP0O() {
        return GTMLoader.pGHyP().mK94T("mt_enable_bioauth_fg", false);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public long qLLw0g(String key, long defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return GTMLoader.pGHyP().r5PETn(key, defaultValue);
    }

    public void rCZ0V() {
        C6.AAnYcst aAnYcstOqgjooY = oqgjooY();
        long jRtsRj = aAnYcstOqgjooY.rtsRj("app_stopped_timestamp", -1L, true);
        if (jRtsRj == -1 || TimeUnit.MILLISECONDS.toMinutes(System.currentTimeMillis() - jRtsRj) <= GTMLoader.pGHyP().r5PETn("liteSyncTime", 30L)) {
            return;
        }
        aAnYcstOqgjooY.nyeBEo("app_stopped_timestamp", -1L, true);
        if (aAnYcstOqgjooY.dUI84("upi_plugin_pref_key_lite_auto_pay_threshold", true)) {
            aAnYcstOqgjooY.eImdmIyv("forceLiteSyncRequired", true, false);
            CJRJarvisApplication.Companion companion = CJRJarvisApplication.INSTANCE;
            CJRJarvisApplication cJRJarvisApplicationAXYSYCVY = companion.aXYSYCVY();
            if (cJRJarvisApplicationAXYSYCVY == null || cJRJarvisApplicationAXYSYCVY.isAppLaunching()) {
                return;
            }
            UpiPluginUPILiteInteractor.eszJ2B0a.hOufK(companion.aXYSYCVY());
        }
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public boolean rJCQt16(String merchantVpa) {
        Intrinsics.checkNotNullParameter(merchantVpa, "merchantVpa");
        return p454op.MY3jR.n84TFkA9(merchantVpa);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void rjljd6i(Context context, p199gf.Bv3FS event) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        String strZPJpxWz = event.zPJpxWz();
        if (strZPJpxWz != null) {
            n1vNRFSd.vBYu1(strZPJpxWz);
        }
        String strRjljd6i = event.rjljd6i();
        if (strRjljd6i != null) {
            n1vNRFSd.qTUhfZ(strRjljd6i);
        }
        n1vNRFSd.tV9jQB5(event.dUI84());
        Integer numELbhX59K = event.eLbhX59K();
        if (numELbhX59K != null) {
            n1vNRFSd.aB0u11(numELbhX59K.intValue());
        }
        Integer numZDWsfFRp = event.zDWsfFRp();
        if (numZDWsfFRp != null) {
            n1vNRFSd.sgCXktTD(numZDWsfFRp.intValue());
        }
        String strEszJ2B0a = event.eszJ2B0a();
        if (strEszJ2B0a != null) {
            n1vNRFSd.pIeOLUO0(strEszJ2B0a);
        }
        String strAXYSYCVY = event.aXYSYCVY();
        if (strAXYSYCVY != null) {
            n1vNRFSd.cNOKsX(strAXYSYCVY);
        }
        Integer numIvfTYNl = event.ivfTYNl();
        if (numIvfTYNl != null) {
            n1vNRFSd.r5PETn(numIvfTYNl.intValue());
        }
        String strOsx7Pl0E = event.osx7Pl0E();
        if (strOsx7Pl0E != null) {
            n1vNRFSd.pfHToxF(strOsx7Pl0E);
        }
        Integer numOZ7qYn = event.oZ7qYn();
        if (numOZ7qYn != null) {
            n1vNRFSd.tF6en9aP(numOZ7qYn.intValue());
        }
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, context);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public String rtsRj(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        Vf.MY3jR mY3jRIvfTYNl = Vf.AAnYcst.eszJ2B0a.ivfTYNl(raw);
        if (mY3jRIvfTYNl != null) {
            return mY3jRIvfTYNl.aXYSYCVY();
        }
        return null;
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void sMxPLer(Context context, String customMessage, String screenName, String flow, Integer errorCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flow, "flow");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value);
        n1vNRFSd.qTUhfZ(screenName);
        n1vNRFSd.tV9jQB5(flow);
        n1vNRFSd.pIeOLUO0(customMessage);
        n1vNRFSd.pfHToxF("Exception");
        if (errorCode != null) {
            n1vNRFSd.r5PETn(errorCode.intValue());
        }
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, context);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void sendNewCustomGTMEvents(Context context, String category, String action, String label1, String label2, String value, String screenName, String verticalId) {
        String verticalId2 = verticalId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(label1, "label1");
        Intrinsics.checkNotNullParameter(verticalId2, "verticalId");
        if (TextUtils.isEmpty(verticalId2) || StringsKt.equals(verticalId2, "moneytransfer", true) || StringsKt.equals(verticalId2, "upi", true)) {
            verticalId2 = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value;
        }
        net.one97.paytm.gtm.LNd998w.tLvuDX9(context, category, action, label1, label2, value, screenName, verticalId2);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void sendNewCustomGTMEventsWithMultipleLabel(Context context, String category, String action, ArrayList labels, String value, String screenName, String verticalId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        if (TextUtils.isEmpty(verticalId) || StringsKt.equals(verticalId, "moneytransfer", true) || StringsKt.equals(verticalId, "upi", true)) {
            verticalId = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value;
        }
        net.one97.paytm.gtm.LNd998w.iH2Sq1o7(context, category, action, labels, value, screenName, verticalId);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void sendOpenScreenWithDeviceInfo(String screenName, String vertical, Context context) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.isEmpty(vertical) || StringsKt.equals(vertical, "moneytransfer", true) || StringsKt.equals(vertical, "upi", true)) {
            vertical = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value;
        }
        net.one97.paytm.gtm.LNd998w.wsnPLH(screenName, vertical, context);
    }

    public final void sgCXktTD() {
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a.eszJ2B0a(getApplicationContext());
        String strBsO5Vo = net.one97.paytm.pluginupi.common.utils.QLaNltKD.eszJ2B0a.aXYSYCVY(getApplicationContext()).bsO5Vo("upi_plugin_pref_key_lite_auto_pay_threshold", null, true);
        aAnYcstEszJ2B0a.bsO5Vo("upi_plugin_pref_key_lite_auto_pay_threshold", null, true);
        if (Intrinsics.areEqual(aAnYcstEszJ2B0a.bsO5Vo("upi_plugin_pref_key_lite_auto_pay_threshold", null, true), strBsO5Vo)) {
            return;
        }
        aAnYcstEszJ2B0a.wtGiK9b("upi_plugin_pref_key_lite_auto_pay_threshold", strBsO5Vo, true);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void showSessionTimeoutAlert(Activity activity, String targetClassName, Bundle bundle, Exception error1, boolean finishCurrent, boolean startForResult) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        UvR31Td.wtGiK9b(activity, targetClassName, bundle, error1, finishCurrent, startForResult);
    }

    public final String supclA(Object obj) {
        String json;
        try {
            if (obj == null) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("respCode", "SerialNullObject");
                jsonObject.addProperty("respMessage", "Object is null");
                json = jsonObject.toString();
            } else {
                json = new Gson().toJson(obj);
            }
            Intrinsics.checkNotNull(json);
            return json;
        } catch (Exception e10) {
            yRhi0ouT("getSerialisedResultJson", "exception serialising object -> " + e10.getLocalizedMessage());
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("respCode", "JsonExceptionResult");
            jsonObject2.addProperty("respMessage", e10.getLocalizedMessage());
            String string = jsonObject2.toString();
            Intrinsics.checkNotNull(string);
            return string;
        }
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void uTIfLNK0(cf.MY3jR.AAnYcst action, String source, String easSrc) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(easSrc, "easSrc");
        int i10 = AAnYcst.aXYSYCVY[action.ordinal()];
        if (i10 == 1) {
            QrScanSessionLogger.getInstance().startEASMeasure();
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            QrScanSessionLogger.getInstance().onEnterAmountScreenSettled(QrScanSessionLogger.ACTION_EAS_LAUNCHED, source, easSrc);
            QrScanSessionLogger.getInstance().onQR2EnterAmountScreenSettled(QrScanSessionLogger.ACTION_EAS_LAUNCHED, source, easSrc);
        }
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void uYRSwDm(Activity activity, Xe.MY3jR debConfig, net.one97.paytm.moneytransfer.eas.helper.VVpVRy listener) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        DeviceBindingManager deviceBindingManager = new DeviceBindingManager(new DeviceBindingConfig(debConfig != null ? debConfig.getFlowName() : null, debConfig != null ? debConfig.getScreenName() : null, debConfig != null ? debConfig.getVerticalName() : null));
        if (!deviceBindingManager.isDeviceBindingExist()) {
            deviceBindingManager.initiateDeviceBinding((AppCompatActivity) activity, new LNd998w(listener));
        } else if (listener != null) {
            listener.onDeviceBindingSuccess();
        }
    }

    public final String wZvYQ() {
        return (String) this.FAILURE.getValue();
    }

    public final void yiLiUsMh(Context context) {
        if (this.isBioAuthValidationInFlight.compareAndSet(false, true)) {
            final Context applicationContext = context.getApplicationContext();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
                UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
                Intrinsics.checkNotNull(applicationContext);
                upiUtilsKT.bzHsCEa(applicationContext, true, new Function2() { // from class: net.one97.paytm.moneytransfer.Bv3FS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MoneyTransferImplProvider.gOqrBax(applicationContext, atomicBoolean, this, (UpiMultiPspProfileResponse) obj, (net.one97.paytm.pluginupi.common.network.N1vNRFSd) obj2);
                    }
                });
            } catch (Exception e10) {
                e10.getMessage();
                bzHsCEa(atomicBoolean, this);
            }
        }
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public String yxejkub() {
        return "10.86.13";
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void zDWsfFRp(Context context, String customMessage, String customMessage1, String screenName, String flow, String verticalName, Integer customValue, Integer timeTaken, Integer pollcount) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(customMessage1, "customMessage1");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(flow, "flow");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        if (verticalName == null) {
            verticalName = CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value;
        }
        n1vNRFSd.vBYu1(verticalName);
        n1vNRFSd.qTUhfZ(screenName);
        n1vNRFSd.tV9jQB5(flow);
        n1vNRFSd.pIeOLUO0(customMessage);
        n1vNRFSd.cNOKsX(customMessage1);
        if (customValue != null) {
            n1vNRFSd.aB0u11(customValue.intValue());
        }
        if (timeTaken != null) {
            n1vNRFSd.sgCXktTD(timeTaken.intValue());
        }
        if (pollcount != null) {
            n1vNRFSd.yRR2N(pollcount.intValue());
        }
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.PerformanceLog.stringValue, context);
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public void zPJpxWz(Activity activity, ChatPayeeUser sender, ChatPayeeUser receiver, MTSDKPostPaymentResponse paymentOption, ChatLaunchOption launchOptions, MPCChatSourceTracker source) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(paymentOption, "paymentOption");
        Intrinsics.checkNotNullParameter(launchOptions, "launchOptions");
        Intrinsics.checkNotNullParameter(source, "source");
        ChatDeepLinkHandler chatDeepLinkHandler = ChatDeepLinkHandler.eszJ2B0a;
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        chatDeepLinkHandler.nyeBEo(applicationContext, sender, receiver, paymentOption, null, launchOptions, source);
    }

    public final String zlPyDfl() {
        return (String) this.PENDING.getValue();
    }

    @Override // net.one97.paytm.moneytransfer.base.helper.RFQ3AA8
    public String getStringfromGTM(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return GTMLoader.pGHyP().kHUok5hr(key, defaultValue);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class LNd998w implements PBServiceDelegate {
        final /* synthetic */ net.one97.paytm.moneytransfer.eas.helper.VVpVRy $listener;

        public LNd998w(net.one97.paytm.moneytransfer.eas.helper.VVpVRy vVpVRy) {
            this.$listener = vVpVRy;
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onError(boolean z10, PBFailure pBFailure) {
            if (this.$listener == null || pBFailure == null) {
                return;
            }
            this.$listener.onFailure(z10, pBFailure.getDataBindingError() != null ? pBFailure.getDataBindingError() : null, Uax1Qkb.eszJ2B0a.dUI84(pBFailure.getNetworkCustomError()));
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onSuccess(PBSucess pBSucess) {
            net.one97.paytm.moneytransfer.eas.helper.VVpVRy vVpVRy = this.$listener;
            if (vVpVRy == null || pBSucess == null || pBSucess != PBSucess.DEVICE_BINDING_SUCCESS) {
                return;
            }
            vVpVRy.onDeviceBindingSuccess();
        }

        @Override // com.paytmbank.paymentsBank.twofa.PBServiceDelegate
        public void onBankPasscodeBackPressed() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class N1vNRFSd implements PBServiceDelegate {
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

    public final void yRhi0ouT(String methodName, String message) {
    }
}
