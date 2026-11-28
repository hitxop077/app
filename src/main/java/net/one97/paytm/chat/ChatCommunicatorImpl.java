package net.one97.paytm.chat;

import Mj.UpiCmIdDetails;
import Mj.UpiMultiPspProfileResponse;
import Mj.UpiProfileDetail;
import Mj.UpiRespDetails;
import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import com.paytm.android.chat.activity.PaytmChatMainActivity;
import com.paytm.android.chat.bean.CtaType;
import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.callback.ContactLazilyQueryCallback;
import com.paytm.contactsSdk.api.callback.ContactsQueryCallback;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.model.ContactSDKProfileData;
import com.paytm.contactsSdk.api.model.Resource;
import com.paytm.contactsSdk.api.query.ContactsQuery;
import com.paytm.contactsSdk.api.query.EnrichmentQuery;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytmbank.paymentsBank.utils.DeeplinkManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.channels.H8UuVVi;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import net.one97.paytm.AJREmbedWebView;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.ChatLaunchOption;
import net.one97.paytm.common.entity.chat.content.model.EPCChannelFishnetOptions;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.BankChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatBankBeneficiary;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatMobileUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates;
import net.one97.paytm.common.entity.chat.moneytransfer.MTPaymentTransactionMode;
import net.one97.paytm.common.entity.chat.moneytransfer.MerchantChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.chat.split.SplitLaunchDetail;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.CollectRequestSource;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.CollectRequestType;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyActionListener;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyActionModel;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyError;
import net.one97.paytm.common.entity.pd.MPDSearchConfig;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.deeplink.PDDeeplinkHandler;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.RefreshSuggestionModel;
import net.one97.paytm.eventflux.model.chat.ChatEventModel;
import net.one97.paytm.eventflux.model.chat.ChatPaymentEventModel;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.utils.AliKj1I;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.UvR31Td;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import p217h2.RkdvoZ;
import p497q7.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000þ\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00112\u00020\u00012\u00020\u0002:\u0002Í\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0014JA\u0010!\u001a\u00020 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000e2&\u0010\u001f\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001eH\u0016¢\u0006\u0004\b!\u0010\"J#\u0010$\u001a\u00020 2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010#\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b$\u0010%JK\u00100\u001a\u00020 2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101JE\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000b0;2\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u0010\n\u001a\u00020\t2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\t2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b<\u0010=J5\u0010A\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010>\u001a\u0004\u0018\u00010\t2\b\u0010?\u001a\u0004\u0018\u00010\t2\b\u0010@\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bA\u0010BJO\u0010H\u001a\u00020\t2\u0006\u00105\u001a\u0002042\u0006\u0010D\u001a\u00020C2&\u0010E\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u0001`\u001e2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ%\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000b0;2\u0006\u00108\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\bJ\u0010KJ\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020L0;2\u0006\u00108\u001a\u00020\tH\u0016¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020 2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\bO\u0010PJ'\u0010S\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020F2\u0006\u0010R\u001a\u00020FH\u0016¢\u0006\u0004\bS\u0010TJ\u001d\u0010U\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010R\u001a\u00020F¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020 H\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020 H\u0016¢\u0006\u0004\bY\u0010XJ\u0019\u0010[\u001a\u00020\t2\b\u0010Z\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b[\u0010\\J\u0015\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00150]H\u0016¢\u0006\u0004\b^\u0010_J\u0099\u0001\u0010m\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010`\u001a\u0004\u0018\u00010\t2\b\u0010a\u001a\u0004\u0018\u00010\t2\b\u0010b\u001a\u0004\u0018\u00010\t2\b\u0010c\u001a\u0004\u0018\u00010\t2\b\u0010d\u001a\u0004\u0018\u00010\t2\b\u0010e\u001a\u0004\u0018\u00010\t2\b\u0010f\u001a\u0004\u0018\u00010\t2\u0006\u0010g\u001a\u00020F2\u0006\u0010h\u001a\u00020F2\b\u0010i\u001a\u0004\u0018\u00010\t2\b\u0010j\u001a\u0004\u0018\u00010\t2\u0006\u0010k\u001a\u00020F2\u0006\u0010:\u001a\u00020\t2\u0006\u0010l\u001a\u00020\tH\u0016¢\u0006\u0004\bm\u0010nJ/\u0010o\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010`\u001a\u00020\t2\u0006\u0010:\u001a\u00020\t2\u0006\u0010l\u001a\u00020\tH\u0016¢\u0006\u0004\bo\u0010BJA\u0010u\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010q\u001a\u00020p2\u0006\u0010s\u001a\u00020r2\b\u0010t\u001a\u0004\u0018\u00010F2\u0006\u0010:\u001a\u00020\t2\u0006\u0010l\u001a\u00020\tH\u0016¢\u0006\u0004\bu\u0010vJA\u0010x\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010q\u001a\u00020p2\u0006\u0010s\u001a\u00020r2\b\u0010t\u001a\u0004\u0018\u00010F2\u0006\u0010w\u001a\u0002092\u0006\u0010l\u001a\u00020\tH\u0016¢\u0006\u0004\bx\u0010yJR\u0010\u007f\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010z\u001a\u00020p2\u0006\u0010q\u001a\u00020p2\u0006\u0010|\u001a\u00020{2\u0006\u0010~\u001a\u00020}2\b\u00108\u001a\u0004\u0018\u00010\t2\u0006\u0010w\u001a\u0002092\u0006\u0010l\u001a\u00020\tH\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001Jx\u0010\u0087\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010z\u001a\u00020p2\u0006\u0010q\u001a\u00020p2\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00012\b\u00108\u001a\u0004\u0018\u00010\t2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010F2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\u0006\u0010w\u001a\u0002092\u0006\u0010l\u001a\u00020\t2\u0007\u0010\u0086\u0001\u001a\u00020F2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001Jy\u0010\u008a\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010z\u001a\u00020p2\u0007\u0010q\u001a\u00030\u0089\u00012\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00012\b\u00108\u001a\u0004\u0018\u00010\t2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010F2\n\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\u0006\u0010w\u001a\u0002092\u0006\u0010l\u001a\u00020\t2\u0007\u0010\u0086\u0001\u001a\u00020F2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001Jm\u0010\u0091\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010z\u001a\u00020p2\u0006\u0010q\u001a\u00020p2\u0006\u0010~\u001a\u00020}2\b\u0010`\u001a\u0004\u0018\u00010\t2\u0007\u0010\u008c\u0001\u001a\u00020F2\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u00012\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0006\u0010w\u001a\u0002092\u0006\u0010l\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001Jm\u0010\u0093\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010z\u001a\u00020p2\u0006\u0010q\u001a\u00020p2\u0006\u0010~\u001a\u00020}2\b\u0010`\u001a\u0004\u0018\u00010\t2\u0007\u0010\u008c\u0001\u001a\u00020F2\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008d\u00012\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0006\u0010:\u001a\u00020\t2\u0006\u0010l\u001a\u00020\tH\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J$\u0010\u0097\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0096\u0001\u001a\u00030\u0095\u0001H\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J9\u0010\u009c\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\n\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u00012\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\t2\u0006\u0010:\u001a\u00020\tH\u0016¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J2\u0010\u009f\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0007\u0010\u009e\u0001\u001a\u00020\t2\u0006\u0010`\u001a\u00020\t2\u0006\u0010:\u001a\u00020\tH\u0016¢\u0006\u0005\b\u009f\u0001\u0010BJa\u0010£\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0007\u0010 \u0001\u001a\u00020r2\b\u0010¢\u0001\u001a\u00030¡\u00012\b\u00108\u001a\u0004\u0018\u00010\t2\u0006\u0010w\u001a\u0002092\u0006\u0010l\u001a\u00020\t2\u0007\u0010\u0086\u0001\u001a\u00020F2\u0006\u0010G\u001a\u00020F2\u0007\u0010\u0083\u0001\u001a\u00020FH\u0016¢\u0006\u0006\b£\u0001\u0010¤\u0001JH\u0010©\u0001\u001a\u00020 2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\t\u0010)\u001a\u0005\u0018\u00010¥\u00012\t\u0010¦\u0001\u001a\u0004\u0018\u00010\u00152\t\u0010§\u0001\u001a\u0004\u0018\u00010\u00152\t\u0010¨\u0001\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0006\b©\u0001\u0010ª\u0001J?\u0010°\u0001\u001a\u001d\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020F\u0012\f\u0012\n\u0012\u0005\u0012\u00030¯\u00010®\u00010\u00ad\u00010;2\u0007\u0010«\u0001\u001a\u00020F2\u0007\u0010¬\u0001\u001a\u00020FH\u0016¢\u0006\u0006\b°\u0001\u0010±\u0001J0\u0010´\u0001\u001a\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d0³\u00012\u000e\u0010²\u0001\u001a\t\u0012\u0004\u0012\u00020\t0®\u0001H\u0096@¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u001b\u0010·\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010¶\u00010;H\u0016¢\u0006\u0006\b·\u0001\u0010¸\u0001J#\u0010º\u0001\u001a\n\u0012\u0005\u0012\u00030¹\u00010®\u00012\u0006\u00103\u001a\u000202H\u0096@¢\u0006\u0006\bº\u0001\u0010»\u0001JQ\u0010Ã\u0001\u001a\u00020 2\b\u00103\u001a\u0004\u0018\u0001022\t\u0010¼\u0001\u001a\u0004\u0018\u00010\t2\n\u0010¾\u0001\u001a\u0005\u0018\u00010½\u00012\n\u0010À\u0001\u001a\u0005\u0018\u00010¿\u00012\u0007\u0010Á\u0001\u001a\u00020F2\u0007\u0010Â\u0001\u001a\u00020FH\u0016¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u0011\u0010Å\u0001\u001a\u00020\tH\u0016¢\u0006\u0005\bÅ\u0001\u0010\u0014J*\u0010È\u0001\u001a\u0004\u0018\u00010\t2\t\u0010Æ\u0001\u001a\u0004\u0018\u00010\t2\t\u0010Ç\u0001\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0006\bÈ\u0001\u0010É\u0001J'\u0010Ì\u0001\u001a\u0005\u0018\u00010Ë\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\u0007\u0010Ê\u0001\u001a\u00020FH\u0096@¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J&\u0010Ï\u0001\u001a\u00020\u00152\t\u0010Æ\u0001\u001a\u0004\u0018\u00010\t2\u0007\u0010Î\u0001\u001a\u00020\u0015H\u0016¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u0012\u0010Ñ\u0001\u001a\u00020\u0015H\u0016¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u000f\u0010Ó\u0001\u001a\u00020 ¢\u0006\u0005\bÓ\u0001\u0010XJy\u0010Ü\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0007\u0010Ô\u0001\u001a\u00020\t2\u0007\u0010Õ\u0001\u001a\u00020\t2\t\u0010Ö\u0001\u001a\u0004\u0018\u00010\t2\t\u0010×\u0001\u001a\u0004\u0018\u00010\t2\t\u0010Ø\u0001\u001a\u0004\u0018\u00010\t2\t\u0010Ù\u0001\u001a\u0004\u0018\u00010\t2\t\u0010¨\u0001\u001a\u0004\u0018\u00010\t2\t\u0010Ú\u0001\u001a\u0004\u0018\u00010\u00152\t\u0010Û\u0001\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0006\bÜ\u0001\u0010Ý\u0001Js\u0010â\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\t\u0010¢\u0001\u001a\u0004\u0018\u00010\t2'\u0010Þ\u0001\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u001cj\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u0001`\u001e2\u001a\u0010à\u0001\u001a\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001d0ß\u00012\u0007\u0010á\u0001\u001a\u00020\u0015H\u0016¢\u0006\u0006\bâ\u0001\u0010ã\u0001J\"\u0010å\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0007\u0010ä\u0001\u001a\u00020\tH\u0016¢\u0006\u0005\bå\u0001\u0010%J$\u0010è\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010ç\u0001\u001a\u00030æ\u0001H\u0016¢\u0006\u0006\bè\u0001\u0010é\u0001J&\u0010ë\u0001\u001a\u00020F2\t\u0010Æ\u0001\u001a\u0004\u0018\u00010\t2\u0007\u0010ê\u0001\u001a\u00020FH\u0016¢\u0006\u0006\bë\u0001\u0010ì\u0001JA\u0010í\u0001\u001a\u00020\t2\u0007\u0010¢\u0001\u001a\u00020\t2#\u0010Þ\u0001\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u001cj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\u001eH\u0096@¢\u0006\u0006\bí\u0001\u0010î\u0001J$\u0010ñ\u0001\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010ð\u0001\u001a\u00030ï\u0001H\u0016¢\u0006\u0006\bñ\u0001\u0010ò\u0001J\u0013\u0010ô\u0001\u001a\u00030ó\u0001H\u0016¢\u0006\u0006\bô\u0001\u0010õ\u0001J\u001a\u0010ö\u0001\u001a\u00020F2\u0006\u0010Z\u001a\u00020\tH\u0016¢\u0006\u0006\bö\u0001\u0010÷\u0001J\u001e\u0010ù\u0001\u001a\u00020 2\n\u0010ø\u0001\u001a\u0005\u0018\u00010Ë\u0001H\u0016¢\u0006\u0006\bù\u0001\u0010ú\u0001J\u0011\u0010û\u0001\u001a\u00020 H\u0016¢\u0006\u0005\bû\u0001\u0010XJ\u001c\u0010þ\u0001\u001a\u00020 2\b\u0010ý\u0001\u001a\u00030ü\u0001H\u0016¢\u0006\u0006\bþ\u0001\u0010ÿ\u0001J-\u0010\u0084\u0002\u001a\n\u0012\u0005\u0012\u00030\u0083\u00020\u0082\u00022\b\u0010\u0081\u0002\u001a\u00030\u0080\u00022\u0006\u0010w\u001a\u000209H\u0096@¢\u0006\u0006\b\u0084\u0002\u0010\u0085\u0002J'\u0010\u008a\u0002\u001a\u00030\u0089\u00022\u0007\u0010\u0086\u0002\u001a\u00020p2\b\u0010\u0088\u0002\u001a\u00030\u0087\u0002H\u0096@¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002J\u0011\u0010\u008c\u0002\u001a\u00020 H\u0016¢\u0006\u0005\b\u008c\u0002\u0010XJ\"\u0010\u008e\u0002\u001a\u00020 2\u000e\u0010\u008d\u0002\u001a\t\u0012\u0004\u0012\u00020\t0®\u0001H\u0016¢\u0006\u0006\b\u008e\u0002\u0010\u008f\u0002J\"\u0010\u0090\u0002\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010w\u001a\u000209H\u0016¢\u0006\u0006\b\u0090\u0002\u0010\u0091\u0002J\"\u0010\u0093\u0002\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0007\u0010\u0092\u0002\u001a\u00020\tH\u0016¢\u0006\u0005\b\u0093\u0002\u0010%J@\u0010\u0098\u0002\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0095\u0002\u001a\u00030\u0094\u00022\u0007\u0010\u0096\u0002\u001a\u00020\t2\t\u0010\u0097\u0002\u001a\u0004\u0018\u00010\t2\u0006\u0010w\u001a\u000209H\u0016¢\u0006\u0006\b\u0098\u0002\u0010\u0099\u0002J\u001d\u0010\u009a\u0002\u001a\u00020F2\b\u0010¢\u0001\u001a\u00030¡\u0001H\u0096@¢\u0006\u0006\b\u009a\u0002\u0010\u009b\u0002J,\u0010\u009c\u0002\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010¢\u0001\u001a\u00030¡\u00012\u0006\u0010:\u001a\u00020\tH\u0016¢\u0006\u0006\b\u009c\u0002\u0010\u009d\u0002JW\u0010¢\u0002\u001a\u00020 2\u0007\u00103\u001a\u00030\u009e\u00022\b\u0010¢\u0001\u001a\u00030¡\u00012\u0007\u0010\u0097\u0002\u001a\u00020\t2\u0007\u0010\u009f\u0002\u001a\u00020\t2\u0007\u0010Õ\u0001\u001a\u00020\t2\u0015\u0010¡\u0002\u001a\u0010\u0012\u0005\u0012\u00030¡\u0001\u0012\u0004\u0012\u00020 0 \u0002H\u0016¢\u0006\u0006\b¢\u0002\u0010£\u0002J\u001b\u0010¥\u0002\u001a\u00020F2\u0007\u0010¤\u0002\u001a\u00020\tH\u0016¢\u0006\u0006\b¥\u0002\u0010÷\u0001JE\u0010ª\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030©\u00020¨\u00020;2\t\u0010\u0096\u0002\u001a\u0004\u0018\u00010\t2\u0007\u0010¦\u0002\u001a\u00020\t2\u0007\u0010§\u0002\u001a\u00020F2\u0006\u0010:\u001a\u00020\tH\u0016¢\u0006\u0006\bª\u0002\u0010«\u0002J\u001a\u0010¬\u0002\u001a\u00020 2\u0006\u0010:\u001a\u00020\tH\u0016¢\u0006\u0006\b¬\u0002\u0010\u00ad\u0002J?\u0010°\u0002\u001a\u00020 2\u0006\u0010\u000f\u001a\u00020\u000e2\u0007\u0010®\u0002\u001a\u00020\t2\u0007\u0010ä\u0001\u001a\u00020\t2\b\u0010¾\u0001\u001a\u00030½\u00012\u0007\u0010¯\u0002\u001a\u00020FH\u0016¢\u0006\u0006\b°\u0002\u0010±\u0002R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0002\u0010³\u0002R\u001a\u0010¶\u0002\u001a\u0005\u0018\u00010´\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0002\u0010µ\u0002R\u0018\u0010¹\u0002\u001a\u00030·\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0001\u0010¸\u0002R\u0017\u0010¼\u0002\u001a\u00030º\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b[\u0010»\u0002R\u0018\u0010¿\u0002\u001a\u00030½\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010¾\u0002R\u0017\u0010Â\u0002\u001a\u00030À\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b$\u0010Á\u0002R\u0018\u0010Æ\u0002\u001a\u00030Ã\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0002\u0010Å\u0002R\u0018\u0010Ê\u0002\u001a\u00030Ç\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0002\u0010É\u0002R\u0016\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0002\u0010Ì\u0002¨\u0006Î\u0002"}, d2 = {"Lnet/one97/paytm/chat/ChatCommunicatorImpl;", "Lcom/paytm/android/chat/AAnYcst;", "Lnet/one97/paytm/deeplink/ChatDeepLinkHandler$AAnYcst;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates;", "state", "", "payClickId", "LY2/Gyx10a;", "u4hrVG5i", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/MTChatStates;Ljava/lang/String;)LY2/Gyx10a;", "Landroid/content/Context;", "context", "Landroid/content/ContextWrapper;", "zPJpxWz", "(Landroid/content/Context;)Landroid/content/ContextWrapper;", "f4bPf", "()Ljava/lang/String;", "", "value", "Lnet/one97/paytm/common/entity/chat/moneytransfer/TintedDrawable;", "kOOHmYh", "(I)Lnet/one97/paytm/common/entity/chat/moneytransfer/TintedDrawable;", "htsFy", "p0", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "hashMap", "", "rJCQt16", "(Landroid/content/Context;Ljava/util/HashMap;)V", "deeplink", "osx7Pl0E", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroidx/lifecycle/RkdvoZ;", "lifecycleOwner", "Lnet/one97/paytm/common/entity/moneytransfer/requestmoney/RequestMoneyActionModel;", "request", "Lnet/one97/paytm/common/entity/moneytransfer/requestmoney/CollectRequestType;", "requestType", "Lcom/paytm/android/chat/bean/CtaType;", "ctaType", "LP2/MY3jR;", "listener", "hOK23P5", "(Landroidx/lifecycle/RkdvoZ;Landroid/content/Context;Lnet/one97/paytm/common/entity/moneytransfer/requestmoney/RequestMoneyActionModel;Lnet/one97/paytm/common/entity/moneytransfer/requestmoney/CollectRequestType;Lcom/paytm/android/chat/bean/CtaType;LP2/MY3jR;)V", "Landroid/app/Activity;", "activity", "Lkotlinx/coroutines/QLaNltKD;", "scope", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;", "receiverDetail", "refId", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "source", "Lkotlinx/coroutines/flow/HicDZW;", "sVizei", "(Landroid/app/Activity;Lkotlinx/coroutines/QLaNltKD;Ljava/lang/String;Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)Lkotlinx/coroutines/flow/HicDZW;", "deeplinkUrl", "paymentMode", "txnId", "jNLC3lHE", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode;", "mode", "extraInfo", "", "isVpaEntered", "jdF33N", "(Lkotlinx/coroutines/QLaNltKD;Lnet/one97/paytm/common/entity/chat/moneytransfer/MTPaymentTransactionMode;Ljava/util/HashMap;Z)Ljava/lang/String;", "aNB31q", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/HicDZW;", "Lcom/paytm/android/chat/SFMiYa;", "ajI4U", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/HicDZW;", "yiLiUsMh", "(Landroid/app/Activity;)V", "isFromFCM", "showSnackBarIfChannelNA", "z3luKc", "(Landroid/content/Context;ZZ)V", "cNOKsX", "(Landroid/content/Context;Z)V", "baBvqf", "()V", "ceTXybVl", "key", "zDWsfFRp", "(Ljava/lang/String;)Ljava/lang/String;", "Landroidx/lifecycle/AfGFIA;", "zlPyDfl", "()Landroidx/lifecycle/AfGFIA;", "channelUrl", "phoneName", "phoneNumber", "paytmChannelId", "chatType", p497q7.SFMiYa.DEEP_LINK_URL, "defaultMessage", "fromFCM", p497q7.SFMiYa.IS_FROM_NOTIFICATION, "channelCustomType", "messageCustomType", "autoSendDefaultMessage", "sourceMethod", "m7KrVcu", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "myMyVU", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "receiver", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "verticalID", "canPay", "e13FQ6", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "sourceTracker", "oyaOvpOs", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Ljava/lang/Boolean;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;Ljava/lang/String;)V", "sender", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKPostPaymentResponse;", "txDetail", "Lnet/one97/paytm/common/entity/chat/ChatLaunchOption;", "launchOption", "bzHsCEa", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKPostPaymentResponse;Lnet/one97/paytm/common/entity/chat/ChatLaunchOption;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;Ljava/lang/String;)V", "Lnet/one97/paytm/common/entity/IJRDataModel;", "paymentOption", "isEnteredMobileNo", "Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails;", "subTitleDetails", "isFromMT", "sgXstV", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/IJRDataModel;Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;Ljava/lang/String;ZZ)V", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatMobileUser;", "akPTh9t", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatMobileUser;Lnet/one97/paytm/common/entity/IJRDataModel;Ljava/lang/String;Ljava/lang/Boolean;Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;Ljava/lang/String;ZZ)V", "isFromDeepLink", "Lcom/paytm/android/chat/managers/channel/MY3jR$RFQ3AA8;", "deepLinkType", "Lcom/paytm/android/chat/managers/channel/MY3jR$LNd998w;", "fallBackNavigation", "eTQUrp", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/ChatLaunchOption;Ljava/lang/String;ZLcom/paytm/android/chat/managers/channel/MY3jR$RFQ3AA8;Lcom/paytm/android/chat/managers/channel/MY3jR$LNd998w;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;Ljava/lang/String;)V", "jAM6dcNA", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/ChatLaunchOption;Ljava/lang/String;ZLcom/paytm/android/chat/managers/channel/MY3jR$RFQ3AA8;Lcom/paytm/android/chat/managers/channel/MY3jR$LNd998w;Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/paytm/common/entity/chat/split/SplitLaunchDetail;", "splitDetail", "ivfTYNl", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/split/SplitLaunchDetail;)V", "", "amount", "note", "pXVfQS", "(Landroid/content/Context;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "messageId", "egsKh", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "channel", "gbFHS2", "(Landroid/content/Context;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;Ljava/lang/String;ZZZ)V", "Lcom/paytm/android/chat/network/HicDZW;", "responseCode", "errorCode", "errorMessage", "yxejkub", "(Landroid/content/Context;Lcom/paytm/android/chat/network/HicDZW;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "fromLocal", "shouldFetchFromPaytm", "Lkotlin/Pair;", "", "Lv2/MY3jR;", "mTWLV", "(ZZ)Lkotlinx/coroutines/flow/HicDZW;", "phoneNumbers", "", "yRhi0ouT", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "d3penA", "()Lkotlinx/coroutines/flow/HicDZW;", "Lh2/RkdvoZ;", "supclA", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "className", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "Ljava/lang/Exception;", "e", "finishCurrent", "startForResult", "showSessionTimeOutAlert", "(Landroid/app/Activity;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Exception;ZZ)V", "getBuildType", "s", p497q7.SFMiYa.SELLAR_S1, "eLbhX59K", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "isRefreshRequired", "Lcom/paytm/android/chat/usecase/Bv3FS;", "n84TFkA9", "(Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultValue", "getIntFromGTM", "(Ljava/lang/String;I)I", "c1pvtY", "()I", "pIeOLUO0", "eventName", "screenName", "flowName", "customMessage", "customMessage1", "customMessage2", "customValue", "customValue1", "dhljW", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", Item.CTA_URL_TYPE_MAP, "Lkotlin/Function2;", "generateShortUrl", "position", "cn2fu", "(Landroid/content/Context;Ljava/lang/String;Ljava/util/HashMap;Lkotlin/jvm/functions/Function2;I)V", "url", "gA0EO", "Lnet/one97/paytm/common/entity/pd/MPDSearchConfig;", "searchConfig", "sMxPLer", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/pd/MPDSearchConfig;)V", "b", "getBooleanFromGTM", "(Ljava/lang/String;Z)Z", "fIz14cTt", "(Ljava/lang/String;Ljava/util/HashMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "uri", "oFBLnx7", "(Landroid/content/Context;Landroid/net/Uri;)V", "Landroid/content/Intent;", "nyeBEo", "()Landroid/content/Intent;", "uTIfLNK0", "(Ljava/lang/String;)Z", "mobileMapperSeedingStatus", "mK94T", "(Lcom/paytm/android/chat/usecase/Bv3FS;)V", "wZvYQ", "Lcom/paytm/eventflux/sdk/GU39Hcg;", "model", "gOqrBax", "(Lcom/paytm/eventflux/sdk/GU39Hcg;)V", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatBankBeneficiary;", "bankBeneficiary", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatMTResult;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatBankBeneficiaryWithAccRefId;", "rtsRj", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatBankBeneficiary;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "chatPayeeUser", "Lnet/one97/paytm/common/entity/chat/content/model/EPCChannelFishnetOptions;", "fishnetOptions", "Lnet/one97/paytm/common/entity/chat/content/model/EPCChannelFishnetResult;", "qLLw0g", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Lnet/one97/paytm/common/entity/chat/content/model/EPCChannelFishnetOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "wtGiK9b", "txnIdList", "rrOpSI", "(Ljava/util/List;)V", "fk0tr", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)V", "eventAction", "eImdmIyv", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatUserType;", "userType", "identifier", "name", "qCP0O", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatUserType;Ljava/lang/String;Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;)V", "q1ORKN", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ydGaB1bU", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;Ljava/lang/String;)V", "Landroidx/fragment/app/FragmentActivity;", "pulseCategory", "Lkotlin/Function1;", "onFavourite", "oqgjooY", "(Landroidx/fragment/app/FragmentActivity;Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "featureName", "aXYSYCVY", "customType", "enablePlaceholders", "Landroidx/paging/CWlPQz9u;", "Lcom/paytm/android/chat/data/models/messages/HicDZW$AAnYcst;", "iQPti", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lkotlinx/coroutines/flow/HicDZW;", "uYRSwDm", "(Ljava/lang/String;)V", "aid", "isH5ActivityTransparent", "bsO5Vo", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Z)V", "eszJ2B0a", "Landroid/app/Application;", "Lse/U080F;", "Lse/U080F;", "restringResources", "LR2/N1vNRFSd;", "LR2/N1vNRFSd;", "analyticsManager", "Lcom/paytm/android/chat/GU39Hcg;", "Lcom/paytm/android/chat/GU39Hcg;", "genericChatInteractionHelper", "Lcom/paytm/android/chat/managers/dataprovider/MY3jR;", "Lcom/paytm/android/chat/managers/dataprovider/MY3jR;", "chatDataProvider", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "sharedPrefs", "Lnet/one97/paytm/chat/uth/LNd998w;", "dUI84", "Lnet/one97/paytm/chat/uth/LNd998w;", "chatUthDataProvider", "Lcom/paytm/android/chat/N1vNRFSd;", "oZ7qYn", "Lcom/paytm/android/chat/N1vNRFSd;", "chatManager", "rjljd6i", "Lkotlinx/coroutines/QLaNltKD;", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatCommunicatorImpl implements com.paytm.android.chat.AAnYcst, ChatDeepLinkHandler.AAnYcst {
    public static ChatCommunicatorImpl uTIfLNK0;
    public static boolean uYRSwDm;
    public static IDClkQ0 yxejkub;

    /* JADX INFO: renamed from: aXYSYCVY, reason: from kotlin metadata */
    public final p563se.U080F restringResources;

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public final net.one97.paytm.chat.uth.LNd998w chatUthDataProvider;

    /* JADX INFO: renamed from: eLbhX59K, reason: from kotlin metadata */
    public final R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: eszJ2B0a, reason: from kotlin metadata */
    public final Application application;

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final com.paytm.android.chat.managers.dataprovider.MY3jR chatDataProvider;

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public final com.paytm.android.chat.N1vNRFSd chatManager;

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs;

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public final QLaNltKD scope;

    /* JADX INFO: renamed from: zDWsfFRp, reason: from kotlin metadata */
    public final com.paytm.android.chat.GU39Hcg genericChatInteractionHelper;

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int qLLw0g = 8;
    public static final String q1ORKN = "ChatCommunicatorImpl";

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ Continuation njNibPNp;

        public AAnYcst(Continuation continuation) {
            this.njNibPNp = continuation;
        }

        public final void eszJ2B0a(String deepLink, int i10) {
            Intrinsics.checkNotNullParameter(deepLink, "deepLink");
            this.njNibPNp.resumeWith(Result.m429constructorimpl(deepLink));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((String) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class Bv3FS implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ ChatCommunicatorImpl vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ ChatCommunicatorImpl vo5p9AUA;

            /* JADX INFO: renamed from: net.one97.paytm.chat.ChatCommunicatorImpl$Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1595MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1595MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, ChatCommunicatorImpl chatCommunicatorImpl, String str) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = chatCommunicatorImpl;
                this.gmzPK = str;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1595MY3jR c1595MY3jR;
                if (continuation instanceof C1595MY3jR) {
                    c1595MY3jR = (C1595MY3jR) continuation;
                    int i10 = c1595MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1595MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1595MY3jR = new C1595MY3jR(continuation);
                    }
                } else {
                    c1595MY3jR = new C1595MY3jR(continuation);
                }
                Object obj2 = c1595MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1595MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    Y2.Gyx10a gyx10aU4hrVG5i = this.vo5p9AUA.u4hrVG5i((MTChatStates) obj, this.gmzPK);
                    c1595MY3jR.label = 1;
                    if (jqavh.emit(gyx10aU4hrVG5i, c1595MY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public Bv3FS(kotlinx.coroutines.flow.HicDZW hicDZW, ChatCommunicatorImpl chatCommunicatorImpl, String str) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = chatCommunicatorImpl;
            this.gmzPK = str;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA, this.gmzPK), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class GU39Hcg implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ ChatCommunicatorImpl vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ ChatCommunicatorImpl vo5p9AUA;

            /* JADX INFO: renamed from: net.one97.paytm.chat.ChatCommunicatorImpl$GU39Hcg$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1596MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1596MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, ChatCommunicatorImpl chatCommunicatorImpl, String str) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = chatCommunicatorImpl;
                this.gmzPK = str;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1596MY3jR c1596MY3jR;
                if (continuation instanceof C1596MY3jR) {
                    c1596MY3jR = (C1596MY3jR) continuation;
                    int i10 = c1596MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1596MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1596MY3jR = new C1596MY3jR(continuation);
                    }
                } else {
                    c1596MY3jR = new C1596MY3jR(continuation);
                }
                Object obj2 = c1596MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1596MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    Y2.Gyx10a gyx10aU4hrVG5i = this.vo5p9AUA.u4hrVG5i((MTChatStates) obj, this.gmzPK);
                    c1596MY3jR.label = 1;
                    if (jqavh.emit(gyx10aU4hrVG5i, c1596MY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public GU39Hcg(kotlinx.coroutines.flow.HicDZW hicDZW, ChatCommunicatorImpl chatCommunicatorImpl, String str) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = chatCommunicatorImpl;
            this.gmzPK = str;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA, this.gmzPK), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ String $refId;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ JmXmcSi $$this$callbackFlow;
            final /* synthetic */ String $refId;
            int label;

            /* JADX INFO: renamed from: net.one97.paytm.chat.ChatCommunicatorImpl$HicDZW$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1597MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ JmXmcSi njNibPNp;

                /* JADX INFO: renamed from: net.one97.paytm.chat.ChatCommunicatorImpl$HicDZW$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C1598MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C1598MY3jR(Continuation<? super C1598MY3jR> continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C1597MY3jR.this.emit(null, this);
                    }
                }

                public C1597MY3jR(JmXmcSi jmXmcSi) {
                    this.njNibPNp = jmXmcSi;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                /* JADX WARN: Code restructure failed: missing block: B:25:0x0073, code lost:
                
                    if (r9.nyeBEo(r2, r0) == r1) goto L43;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
                
                    r8 = r7;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:29:0x0084, code lost:
                
                    if (r8.nyeBEo(r9, r0) == r1) goto L43;
                 */
                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates r8, kotlin.coroutines.Continuation r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof net.one97.paytm.chat.ChatCommunicatorImpl.HicDZW.MY3jR.C1597MY3jR.C1598MY3jR
                        if (r0 == 0) goto L13
                        r0 = r9
                        net.one97.paytm.chat.ChatCommunicatorImpl$HicDZW$MY3jR$MY3jR$MY3jR r0 = (net.one97.paytm.chat.ChatCommunicatorImpl.HicDZW.MY3jR.C1597MY3jR.C1598MY3jR) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        net.one97.paytm.chat.ChatCommunicatorImpl$HicDZW$MY3jR$MY3jR$MY3jR r0 = new net.one97.paytm.chat.ChatCommunicatorImpl$HicDZW$MY3jR$MY3jR$MY3jR
                        r0.<init>(r9)
                    L18:
                        java.lang.Object r9 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 3
                        r4 = 2
                        r5 = 0
                        r6 = 1
                        if (r2 == 0) goto L45
                        if (r2 == r6) goto L3d
                        if (r2 == r4) goto L3d
                        if (r2 != r3) goto L35
                        java.lang.Object r8 = r0.L$0
                        net.one97.paytm.chat.ChatCommunicatorImpl$HicDZW$MY3jR$MY3jR r8 = (net.one97.paytm.chat.ChatCommunicatorImpl.HicDZW.MY3jR.C1597MY3jR) r8
                        kotlin.ResultKt.throwOnFailure(r9)
                        goto Lbc
                    L35:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r9)
                        throw r8
                    L3d:
                        java.lang.Object r8 = r0.L$0
                        net.one97.paytm.chat.ChatCommunicatorImpl$HicDZW$MY3jR$MY3jR r8 = (net.one97.paytm.chat.ChatCommunicatorImpl.HicDZW.MY3jR.C1597MY3jR) r8
                        kotlin.ResultKt.throwOnFailure(r9)
                        goto L87
                    L45:
                        kotlin.ResultKt.throwOnFailure(r9)
                        net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates$Loading r9 = net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates.Loading.INSTANCE
                        boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
                        if (r9 == 0) goto L54
                        kotlin.Unit r8 = kotlin.Unit.INSTANCE
                        goto Lc5
                    L54:
                        boolean r9 = r8 instanceof net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates.Success
                        if (r9 == 0) goto L91
                        net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates$Success r8 = (net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates.Success) r8
                        net.one97.paytm.common.entity.chat.moneytransfer.MTChatData r8 = r8.get_data()
                        net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser r8 = r8.getVpaChatPayeeUser()
                        if (r8 == 0) goto L78
                        kotlinx.coroutines.channels.JmXmcSi r9 = r7.njNibPNp
                        com.paytm.android.chat.SFMiYa$RFQ3AA8 r2 = new com.paytm.android.chat.SFMiYa$RFQ3AA8
                        r2.<init>(r8)
                        r0.L$0 = r7
                        r0.label = r6
                        java.lang.Object r8 = r9.nyeBEo(r2, r0)
                        if (r8 != r1) goto L76
                        goto Lba
                    L76:
                        r8 = r7
                        goto L87
                    L78:
                        kotlinx.coroutines.channels.JmXmcSi r8 = r7.njNibPNp
                        com.paytm.android.chat.SFMiYa$AAnYcst r9 = com.paytm.android.chat.SFMiYa.AAnYcst.eszJ2B0a
                        r0.L$0 = r7
                        r0.label = r4
                        java.lang.Object r8 = r8.nyeBEo(r9, r0)
                        if (r8 != r1) goto L76
                        goto Lba
                    L87:
                        kotlinx.coroutines.channels.JmXmcSi r8 = r8.njNibPNp
                        boolean r8 = kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(r8, r5, r6, r5)
                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
                        goto Lc5
                    L91:
                        net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates$Error r9 = net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates.Error.INSTANCE
                        boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
                        if (r9 != 0) goto Lac
                        net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates$WrongInput r9 = net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates.WrongInput.INSTANCE
                        boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
                        if (r9 != 0) goto Lac
                        boolean r8 = r8 instanceof net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates.ValidationError
                        if (r8 == 0) goto La6
                        goto Lac
                    La6:
                        kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
                        r8.<init>()
                        throw r8
                    Lac:
                        kotlinx.coroutines.channels.JmXmcSi r8 = r7.njNibPNp
                        com.paytm.android.chat.SFMiYa$MY3jR r9 = com.paytm.android.chat.SFMiYa.MY3jR.eszJ2B0a
                        r0.L$0 = r7
                        r0.label = r3
                        java.lang.Object r8 = r8.nyeBEo(r9, r0)
                        if (r8 != r1) goto Lbb
                    Lba:
                        return r1
                    Lbb:
                        r8 = r7
                    Lbc:
                        kotlinx.coroutines.channels.JmXmcSi r8 = r8.njNibPNp
                        boolean r8 = kotlinx.coroutines.channels.H8UuVVi.MY3jR.eszJ2B0a(r8, r5, r6, r5)
                        kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
                    Lc5:
                        kotlin.Unit r8 = kotlin.Unit.INSTANCE
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.chat.ChatCommunicatorImpl.HicDZW.MY3jR.C1597MY3jR.emit(net.one97.paytm.common.entity.chat.moneytransfer.MTChatStates, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(String str, JmXmcSi jmXmcSi, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$refId = str;
                this.$$this$callbackFlow = jmXmcSi;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$refId, this.$$this$callbackFlow, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a = p078cf.W7Cnq5.eszJ2B0a.eszJ2B0a(this.$refId);
                    C1597MY3jR c1597MY3jR = new C1597MY3jR(this.$$this$callbackFlow);
                    this.label = 1;
                    if (hicDZWEszJ2B0a.collect(c1597MY3jR, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(String str, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$refId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(IDClkQ0 iDClkQ0) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = new HicDZW(this.$refId, continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                final IDClkQ0 iDClkQ0ZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(jmXmcSi, null, null, new MY3jR(this.$refId, jmXmcSi, null), 3, null);
                Function0 function0 = new Function0() { // from class: net.one97.paytm.chat.AAnYcst
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatCommunicatorImpl.HicDZW.invokeSuspend$lambda$0(iDClkQ0ZDWsfFRp);
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $isRefreshRequired;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(Context context, boolean z10, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$isRefreshRequired = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(JmXmcSi jmXmcSi, GMtmhHQ gMtmhHQ) {
            UpiCmIdDetails upiCmIdDetails;
            Object next;
            UpiCmIdDetails upiCmIdDetails2;
            if (gMtmhHQ instanceof GMtmhHQ.MY3jR) {
                ChatCommunicatorImpl.INSTANCE.zDWsfFRp();
                ((net.one97.paytm.pluginupi.common.network.N1vNRFSd) ((GMtmhHQ.MY3jR) gMtmhHQ).eLbhX59K()).getMessage();
                jmXmcSi.eLbhX59K(null);
                YcaGN.osx7Pl0E(jmXmcSi, null, 1, null);
            } else {
                if (!(gMtmhHQ instanceof GMtmhHQ.AAnYcst)) {
                    throw new NoWhenBranchMatchedException();
                }
                ChatCommunicatorImpl.INSTANCE.zDWsfFRp();
                GMtmhHQ.AAnYcst aAnYcst = (GMtmhHQ.AAnYcst) gMtmhHQ;
                ArrayList arrayList = (ArrayList) aAnYcst.eLbhX59K();
                if (arrayList != null) {
                    arrayList.size();
                }
                ArrayList arrayList2 = (ArrayList) aAnYcst.eLbhX59K();
                if (arrayList2 != null) {
                    Iterator it2 = arrayList2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        upiCmIdDetails2 = (UpiCmIdDetails) next;
                        ChatCommunicatorImpl.INSTANCE.zDWsfFRp();
                        upiCmIdDetails2.getCmIdType();
                        upiCmIdDetails2.getCmId();
                        upiCmIdDetails2.getStatus();
                    } while (!Intrinsics.areEqual(upiCmIdDetails2.getCmIdType(), Ac.RFQ3AA8.GTM_KEY_MOBILE));
                    upiCmIdDetails = (UpiCmIdDetails) next;
                } else {
                    upiCmIdDetails = null;
                }
                jmXmcSi.eLbhX59K(upiCmIdDetails != null ? new com.paytm.android.chat.usecase.Bv3FS(upiCmIdDetails.getStatus()) : null);
                YcaGN.osx7Pl0E(jmXmcSi, null, 1, null);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            JQAVH jqavh = new JQAVH(this.$context, this.$isRefreshRequired, continuation);
            jqavh.L$0 = obj;
            return jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.uYRSwDm(this.$context, new net.one97.paytm.pluginupi.AAnYcst(null, null, "CHAT", "Chat", Boxing.boxBoolean(false), null, 35, null), this.$isRefreshRequired, new Function1() { // from class: net.one97.paytm.chat.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatCommunicatorImpl.JQAVH.invokeSuspend$lambda$1(jmXmcSi, (GMtmhHQ) obj2);
                    }
                });
                Function0 function0 = new Function0() { // from class: net.one97.paytm.chat.LNd998w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ ArrayList<p643v2.MY3jR> $contactsList;
        final /* synthetic */ boolean $fromLocal;
        final /* synthetic */ ContactsQuery $query;
        final /* synthetic */ Ref.BooleanRef $shouldSort;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ChatCommunicatorImpl this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements ContactLazilyQueryCallback {
            public final /* synthetic */ JmXmcSi aXYSYCVY;
            public final /* synthetic */ ArrayList eLbhX59K;
            public final /* synthetic */ ChatCommunicatorImpl eszJ2B0a;
            public final /* synthetic */ boolean ivfTYNl;
            public final /* synthetic */ Ref.BooleanRef zDWsfFRp;

            public MY3jR(ChatCommunicatorImpl chatCommunicatorImpl, JmXmcSi jmXmcSi, ArrayList arrayList, Ref.BooleanRef booleanRef, boolean z10) {
                this.eszJ2B0a = chatCommunicatorImpl;
                this.aXYSYCVY = jmXmcSi;
                this.eLbhX59K = arrayList;
                this.zDWsfFRp = booleanRef;
                this.ivfTYNl = z10;
            }

            @Override // com.paytm.contactsSdk.api.callback.ContactLazilyQueryCallback
            public void onContactBatchAvailable(ContactSDKProfileData contactSDKProfileData) {
                String strName;
                ContactsErrorType errorType;
                ContactsErrorType errorType2;
                ArrayList arrayList;
                if (contactSDKProfileData == null || contactSDKProfileData.getErrorType() != ContactsErrorType.NO_ERROR) {
                    R2.N1vNRFSd n1vNRFSd = this.eszJ2B0a.analyticsManager;
                    R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.COMS_FAILURE;
                    if (contactSDKProfileData == null || (errorType2 = contactSDKProfileData.getErrorType()) == null || (strName = errorType2.name()) == null) {
                        strName = "N/A";
                    }
                    n1vNRFSd.rjljd6i("contact-screen", w7Cnq5, strName);
                    try {
                        YcaGN.ivfTYNl(this.aXYSYCVY, "Error: " + ((contactSDKProfileData == null || (errorType = contactSDKProfileData.getErrorType()) == null) ? null : errorType.name()), null, 2, null);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                List<ContactModel> contacts = contactSDKProfileData.getContacts();
                if (contacts != null) {
                    List<ContactModel> list = contacts;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (ContactModel contactModel : list) {
                        arrayList.add(new p643v2.MY3jR(String.valueOf(contactModel.getId()), contactModel.getName(), contactModel.getSanitisedNumber(), contactModel.getPhotoUri(), contactModel.getFeatureJson()));
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null && !arrayList.isEmpty()) {
                    this.eLbhX59K.addAll(arrayList);
                }
                if (contactSDKProfileData.getProgress() < 100) {
                    this.zDWsfFRp.element = true;
                    return;
                }
                try {
                    this.aXYSYCVY.eLbhX59K(new Triple(this.eLbhX59K, Boolean.valueOf(this.zDWsfFRp.element), Boolean.valueOf(this.ivfTYNl)));
                    H8UuVVi.MY3jR.eszJ2B0a(this.aXYSYCVY.getChannel(), null, 1, null);
                } catch (Exception unused2) {
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(ContactsQuery contactsQuery, ChatCommunicatorImpl chatCommunicatorImpl, ArrayList<p643v2.MY3jR> arrayList, Ref.BooleanRef booleanRef, boolean z10, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$query = contactsQuery;
            this.this$0 = chatCommunicatorImpl;
            this.$contactsList = arrayList;
            this.$shouldSort = booleanRef;
            this.$fromLocal = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = new LNd998w(this.$query, this.this$0, this.$contactsList, this.$shouldSort, this.$fromLocal, continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                ContactsProvider.fetchContactsLazily$default(ContactsProvider.INSTANCE, new MY3jR(this.this$0, jmXmcSi, this.$contactsList, this.$shouldSort, this.$fromLocal), this.$query, CJRCommonNetworkCall.VerticalId.CHAT, 0, false, 24, null);
                Function0 function0 = new Function0() { // from class: net.one97.paytm.chat.MY3jR
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(Activity activity, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$activity = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(JmXmcSi jmXmcSi, GMtmhHQ gMtmhHQ) {
            UpiProfileDetail upiProfileDetail;
            List<UpiSinglePspBankAccount> bankAccountList;
            String str;
            Objects.toString(gMtmhHQ);
            if (gMtmhHQ instanceof GMtmhHQ.MY3jR) {
                jmXmcSi.eLbhX59K(CollectionsKt.emptyList());
                YcaGN.osx7Pl0E(jmXmcSi, null, 1, null);
            } else {
                if (!(gMtmhHQ instanceof GMtmhHQ.AAnYcst)) {
                    throw new NoWhenBranchMatchedException();
                }
                UpiRespDetails upiRespDetails = ((UpiMultiPspProfileResponse) ((GMtmhHQ.AAnYcst) gMtmhHQ).eLbhX59K()).getUpiRespDetails();
                if (upiRespDetails != null && (upiProfileDetail = upiRespDetails.getUpiProfileDetail()) != null && (bankAccountList = upiProfileDetail.getBankAccountList()) != null) {
                    List<UpiSinglePspBankAccount> list = bankAccountList;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    for (UpiSinglePspBankAccount upiSinglePspBankAccount : list) {
                        String bank = upiSinglePspBankAccount.getBank();
                        String str2 = "";
                        if (bank == null || StringsKt.isBlank(bank)) {
                            str = "";
                        } else {
                            String bank2 = upiSinglePspBankAccount.getBank();
                            String displayAccountNumber = upiSinglePspBankAccount.getDisplayAccountNumber();
                            if (displayAccountNumber == null) {
                                displayAccountNumber = "";
                            }
                            str = bank2 + displayAccountNumber;
                        }
                        String ifsc = upiSinglePspBankAccount.getIfsc();
                        if (ifsc == null) {
                            ifsc = "";
                        }
                        String derivedAccRefId = upiSinglePspBankAccount.getDerivedAccRefId();
                        if (derivedAccRefId == null) {
                            derivedAccRefId = "";
                        }
                        String logoUrl = upiSinglePspBankAccount.getLogoUrl();
                        if (logoUrl != null) {
                            str2 = logoUrl;
                        }
                        arrayList.add(new RkdvoZ(str, ifsc, derivedAccRefId, str2));
                    }
                    jmXmcSi.eLbhX59K(arrayList);
                    YcaGN.osx7Pl0E(jmXmcSi, null, 1, null);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Lx1jI lx1jI = new Lx1jI(this.$activity, continuation);
            lx1jI.L$0 = obj;
            return lx1jI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                final JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a.sMxPLer(this.$activity, new net.one97.paytm.pluginupi.AAnYcst("ProfileScreen", "Profile Account Section", "CHAT", "Chat", Boxing.boxBoolean(false), null, 32, null), new Function1() { // from class: net.one97.paytm.chat.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatCommunicatorImpl.Lx1jI.invokeSuspend$lambda$2(jmXmcSi, (GMtmhHQ) obj2);
                    }
                });
                Function0 function0 = new Function0() { // from class: net.one97.paytm.chat.XbU7b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, function0, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.chat.ChatCommunicatorImpl$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return p480pl.MY3jR.mTWLV() ? "VVR" : "https://digitalapiproxy.paytm.com/pcchat";
        }

        public final void dUI84(boolean z10) {
            ChatCommunicatorImpl.uYRSwDm = z10;
        }

        public final ChatCommunicatorImpl eLbhX59K() {
            return ChatCommunicatorImpl.uTIfLNK0;
        }

        public final synchronized void ivfTYNl(Application application) {
            try {
                Intrinsics.checkNotNullParameter(application, "application");
                if (eLbhX59K() == null) {
                    ChatCommunicatorImpl chatCommunicatorImpl = new ChatCommunicatorImpl(application);
                    ChatDeepLinkHandler.eszJ2B0a.dhljW(chatCommunicatorImpl);
                    Companion companion = ChatCommunicatorImpl.INSTANCE;
                    Context applicationContext = application.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    companion.osx7Pl0E(applicationContext);
                    oZ7qYn(chatCommunicatorImpl);
                }
                dUI84(true);
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public final void oZ7qYn(ChatCommunicatorImpl chatCommunicatorImpl) {
            ChatCommunicatorImpl.uTIfLNK0 = chatCommunicatorImpl;
        }

        public final void osx7Pl0E(Context context) {
            IDClkQ0 iDClkQ0;
            if (ChatCommunicatorImpl.yxejkub == null || ((iDClkQ0 = ChatCommunicatorImpl.yxejkub) != null && iDClkQ0.yxejkub())) {
                ChatCommunicatorImpl.yxejkub = p441oc.AAnYcst.njNibPNp.aXYSYCVY(context);
            }
        }

        public final String zDWsfFRp() {
            return ChatCommunicatorImpl.q1ORKN;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd implements Comparator {
        public final /* synthetic */ Comparator njNibPNp;

        public N1vNRFSd(Comparator comparator) {
            this.njNibPNp = comparator;
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Comparator comparator = this.njNibPNp;
            String strELbhX59K = ((p643v2.MY3jR) obj).eLbhX59K();
            if (strELbhX59K == null) {
                strELbhX59K = "";
            }
            String strELbhX59K2 = ((p643v2.MY3jR) obj2).eLbhX59K();
            return comparator.compare(strELbhX59K, strELbhX59K2 != null ? strELbhX59K2 : "");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.chat.ChatCommunicatorImpl$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1599MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1599MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1599MY3jR c1599MY3jR;
                if (continuation instanceof C1599MY3jR) {
                    c1599MY3jR = (C1599MY3jR) continuation;
                    int i10 = c1599MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1599MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1599MY3jR = new C1599MY3jR(continuation);
                    }
                } else {
                    c1599MY3jR = new C1599MY3jR(continuation);
                }
                Object obj2 = c1599MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1599MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    Triple triple = (Triple) obj;
                    List list = (List) triple.component1();
                    boolean zBooleanValue = ((Boolean) triple.component2()).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) triple.component3()).booleanValue();
                    Pair pair = zBooleanValue ? new Pair(Boxing.boxBoolean(zBooleanValue2), CollectionsKt.sortedWith(list, new N1vNRFSd(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE)))) : new Pair(Boxing.boxBoolean(zBooleanValue2), list);
                    c1599MY3jR.label = 1;
                    if (jqavh.emit(pair, c1599MY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class SFMiYa implements RequestMoneyActionListener {
        public final /* synthetic */ CtaType aXYSYCVY;
        public final /* synthetic */ CollectRequestType eLbhX59K;
        public final /* synthetic */ P2.MY3jR eszJ2B0a;

        public SFMiYa(P2.MY3jR mY3jR, CtaType ctaType, CollectRequestType collectRequestType) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = ctaType;
            this.eLbhX59K = collectRequestType;
        }

        @Override // net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyActionListener
        public void hideLoading() {
            P2.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.zDWsfFRp(this.aXYSYCVY);
            }
        }

        @Override // net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyActionListener
        public void onError(RequestMoneyError error, String message, CollectRequestType type) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(type, "type");
            P2.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.eLbhX59K(error, message, type, this.aXYSYCVY);
            }
        }

        @Override // net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyActionListener
        public void onSuccess(MTSDKPostPaymentResponse response) {
            Intrinsics.checkNotNullParameter(response, "response");
            P2.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.aXYSYCVY(response, this.eLbhX59K, this.aXYSYCVY);
            }
        }

        @Override // net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyActionListener
        public void showLoading() {
            P2.MY3jR mY3jR = this.eszJ2B0a;
            if (mY3jR != null) {
                mY3jR.eszJ2B0a(this.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class U080F extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $identifier;
        final /* synthetic */ String $name;
        final /* synthetic */ MPCChatSourceTracker $sourceTracker;
        final /* synthetic */ ChatUserType $userType;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[ChatUserType.values().length];
                try {
                    iArr[ChatUserType.VPA.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ChatUserType.BANK.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ChatUserType.CUSTOMER.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ChatUserType.MERCHANT.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ChatUserType.MOBILE_NUMBER.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public U080F(ChatUserType chatUserType, String str, Context context, MPCChatSourceTracker mPCChatSourceTracker, String str2, Continuation<? super U080F> continuation) {
            super(2, continuation);
            this.$userType = chatUserType;
            this.$identifier = str;
            this.$context = context;
            this.$sourceTracker = mPCChatSourceTracker;
            this.$name = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatCommunicatorImpl.this.new U080F(this.$userType, this.$identifier, this.$context, this.$sourceTracker, this.$name, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ChatPayeeUser vpaChatPayeeUser;
            Object objEgsKh;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String strGOqrBax = p497q7.LNd998w.gOqrBax(ChatCommunicatorImpl.this.application);
                Intrinsics.checkNotNull(strGOqrBax);
                CustomerChatPayeeUser customerChatPayeeUser = new CustomerChatPayeeUser(strGOqrBax, null, null, null, null);
                int i11 = MY3jR.eszJ2B0a[this.$userType.ordinal()];
                if (i11 == 1) {
                    String str2 = this.$identifier;
                    vpaChatPayeeUser = new VpaChatPayeeUser(str2, str2, "dummy", null, null, null, null, null, null);
                } else if (i11 == 2) {
                    String str3 = this.$identifier;
                    vpaChatPayeeUser = new BankChatPayeeUser(str3, "dummy", str3, "dummy", null, null, null, null, null, null);
                } else if (i11 == 3) {
                    vpaChatPayeeUser = new CustomerChatPayeeUser(this.$identifier, null, null, null, null);
                } else if (i11 == 4) {
                    vpaChatPayeeUser = new MerchantChatPayeeUser(this.$identifier, "dummy", null, null);
                } else {
                    if (i11 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    vpaChatPayeeUser = new MobileNumberChatPayeeUser(this.$identifier, null, null, null);
                }
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8NyeBEo = N2.MY3jR.eszJ2B0a().nyeBEo();
                this.label = 1;
                objEgsKh = rfq3aa8NyeBEo.egsKh(customerChatPayeeUser, vpaChatPayeeUser, this);
                if (objEgsKh == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objEgsKh = obj;
            }
            p672w2.U080F u080f = (p672w2.U080F) objEgsKh;
            if (u080f != null) {
                com.paytm.android.chat.GU39Hcg.egsKh(ChatCommunicatorImpl.this.genericChatInteractionHelper, this.$context, u080f.myMyVU(), null, false, this.$sourceTracker, "interface", false, 76, null);
            } else {
                int i12 = MY3jR.eszJ2B0a[this.$userType.ordinal()];
                if (i12 == 1) {
                    str = "paytmmp://pay?pa=" + this.$identifier;
                } else if (i12 == 2) {
                    str = "paytmmp://pay?paytmAr=" + this.$identifier + "&pn=" + this.$name;
                } else if (i12 == 3) {
                    str = "paytmmp://pay?pyUid=" + this.$identifier;
                } else if (i12 == 4) {
                    str = "paytmmp://pay?pyMid=" + this.$identifier;
                } else {
                    if (i12 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    str = "paytmmp://pay?pyPh=" + this.$identifier;
                }
                ChatCommunicatorImpl.this.osx7Pl0E(this.$context, str);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class VI3TfJlk extends SuspendLambda implements Function1 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VI3TfJlk(Context context, Continuation<? super VI3TfJlk> continuation) {
            super(1, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return ChatCommunicatorImpl.this.new VI3TfJlk(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ChatCommunicatorImpl.this.osx7Pl0E(this.$context, "paytmmp://cash_wallet?featuretype=money_transfer_self&popToRoot=false");
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((VI3TfJlk) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ StringBuilder $loggingTypeAndReason;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(StringBuilder sb2, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$loggingTypeAndReason = sb2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(StringBuilder sb2) {
            Ac.HicDZW.zDWsfFRp(new Exception(sb2.toString()));
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            VVpVRy vVpVRy = new VVpVRy(this.$loggingTypeAndReason, continuation);
            vVpVRy.L$0 = obj;
            return vVpVRy;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Y2.Gyx10a gyx10a, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(gyx10a, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Y2.Gyx10a gyx10a = (Y2.Gyx10a) this.L$0;
            if (gyx10a instanceof Y2.Gyx10a.MY3jR) {
                Y2.Gyx10a.MY3jR mY3jR = (Y2.Gyx10a.MY3jR) gyx10a;
                String str = "onValidationFailed error message: " + mY3jR.eszJ2B0a() + ", errorType: " + mY3jR.aXYSYCVY();
                this.$loggingTypeAndReason.append(" reason=" + str);
                final StringBuilder sb2 = this.$loggingTypeAndReason;
                AppUtilKt.kOOHmYh("logException error", new Function0() { // from class: net.one97.paytm.chat.W7Cnq5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatCommunicatorImpl.VVpVRy.invokeSuspend$lambda$0(sb2);
                    }
                });
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class W7Cnq5 implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.chat.ChatCommunicatorImpl$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1600MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1600MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1600MY3jR c1600MY3jR;
                if (continuation instanceof C1600MY3jR) {
                    c1600MY3jR = (C1600MY3jR) continuation;
                    int i10 = c1600MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1600MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1600MY3jR = new C1600MY3jR(continuation);
                    }
                } else {
                    c1600MY3jR = new C1600MY3jR(continuation);
                }
                Object obj2 = c1600MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1600MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    Object data = ((Resource) obj).getData();
                    c1600MY3jR.label = 1;
                    if (jqavh.emit(data, c1600MY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public W7Cnq5(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class XbU7b implements ContactsQueryCallback {
        public final /* synthetic */ Continuation eszJ2B0a;

        public XbU7b(Continuation continuation) {
            this.eszJ2B0a = continuation;
        }

        @Override // com.paytm.contactsSdk.api.callback.ContactsQueryCallback
        public void onContactsAvailable(List list, ContactsErrorType contactsErrorType) {
            Intrinsics.checkNotNullParameter(contactsErrorType, "contactsErrorType");
            if (list == null || contactsErrorType != ContactsErrorType.NO_ERROR) {
                Continuation continuation = this.eszJ2B0a;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new Exception("Error: " + contactsErrorType.name()))));
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ContactModel contactModel = (ContactModel) it2.next();
                String sanitisedNumber = contactModel.getSanitisedNumber();
                if (sanitisedNumber != null) {
                    linkedHashMap.put(sanitisedNumber, new p643v2.MY3jR(String.valueOf(contactModel.getId()), contactModel.getName(), sanitisedNumber, contactModel.getPhotoUri(), contactModel.getFeatureJson()));
                }
            }
            this.eszJ2B0a.resumeWith(Result.m429constructorimpl(linkedHashMap));
        }
    }

    public ChatCommunicatorImpl(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.application = application;
        this.scope = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null));
        CJRJarvisApplication cJRJarvisApplication = application instanceof CJRJarvisApplication ? (CJRJarvisApplication) application : null;
        net.one97.paytm.app.MY3jR processLifecycleFlowProvider = cJRJarvisApplication != null ? cJRJarvisApplication.getProcessLifecycleFlowProvider() : null;
        if (processLifecycleFlowProvider == null) {
            throw new IllegalArgumentException("Chat requires ProcessLifecycleEventFlowProvider; ensure Application is CJRJarvisApplication and provider is set in addPaytmLifecycleObservers().");
        }
        com.paytm.android.chat.MY3jR.zDWsfFRp.aXYSYCVY(application, this, INSTANCE.aXYSYCVY(), processLifecycleFlowProvider);
        com.paytm.android.chat.GU39Hcg gU39HcgEgsKh = N2.MY3jR.eszJ2B0a().egsKh();
        this.genericChatInteractionHelper = gU39HcgEgsKh;
        gU39HcgEgsKh.bzHsCEa();
        gU39HcgEgsKh.jNLC3lHE();
        this.chatDataProvider = N2.MY3jR.eszJ2B0a().eLbhX59K();
        this.sharedPrefs = N2.MY3jR.eszJ2B0a().mK94T();
        this.chatUthDataProvider = new net.one97.paytm.chat.uth.LNd998w(N2.MY3jR.eszJ2B0a().uTIfLNK0(), this);
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(application);
        p563se.HicDZW hicDZW = contextThemeWrapperOsx7Pl0E instanceof p563se.HicDZW ? (p563se.HicDZW) contextThemeWrapperOsx7Pl0E : null;
        Resources resources = hicDZW != null ? hicDZW.getResources() : null;
        this.restringResources = resources instanceof p563se.U080F ? (p563se.U080F) resources : null;
        this.analyticsManager = N2.MY3jR.eszJ2B0a().osx7Pl0E();
        this.chatManager = N2.MY3jR.eszJ2B0a().rJCQt16();
    }

    @JvmStatic
    public static final synchronized void init(Application application) {
        INSTANCE.ivfTYNl(application);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public kotlinx.coroutines.flow.HicDZW aNB31q(String refId, String payClickId) {
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(payClickId, "payClickId");
        return new GU39Hcg(p078cf.W7Cnq5.eszJ2B0a.eszJ2B0a(refId), this, payClickId);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public boolean aXYSYCVY(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return Gyx10a.eszJ2B0a.zPJpxWz(featureName, CJRCommonNetworkCall.VerticalId.CHAT);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public kotlinx.coroutines.flow.HicDZW ajI4U(String refId) {
        Intrinsics.checkNotNullParameter(refId, "refId");
        return kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new HicDZW(refId, null));
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void akPTh9t(Context context, ChatPayeeUser sender, ChatMobileUser receiver, IJRDataModel paymentOption, String refId, Boolean isEnteredMobileNo, SubTitleDetails subTitleDetails, MPCChatSourceTracker sourceTracker, String sourceMethod, boolean isFromMT, boolean isVpaEntered) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        this.genericChatInteractionHelper.jdF33N(context, sender, receiver, paymentOption, refId, isEnteredMobileNo, subTitleDetails, sourceTracker, sourceMethod, isFromMT, isVpaEntered);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void baBvqf() {
        com.paytm.android.chat.N1vNRFSd n1vNRFSd = this.chatManager;
        n1vNRFSd.dUI84();
        n1vNRFSd.aXYSYCVY();
        n1vNRFSd.zDWsfFRp();
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void bsO5Vo(Context context, String aid, String url, Bundle bundle, boolean isH5ActivityTransparent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        UjGBKKw.qLLw0g().n84TFkA9(CJRCommonNetworkCall.VerticalId.CHAT.value, aid, url, bundle, null, isH5ActivityTransparent, context);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void bzHsCEa(Context context, ChatPayeeUser sender, ChatPayeeUser receiver, MTSDKPostPaymentResponse txDetail, ChatLaunchOption launchOption, String refId, MPCChatSourceTracker sourceTracker, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(txDetail, "txDetail");
        Intrinsics.checkNotNullParameter(launchOption, "launchOption");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        this.genericChatInteractionHelper.oyaOvpOs(context, sender, receiver, txDetail, launchOption, refId, sourceTracker, sourceMethod);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public int c1pvtY() {
        return R.drawable.ic_launcher_small;
    }

    public final void cNOKsX(Context context, boolean showSnackBarIfChannelNA) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) PaytmChatMainActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("showSnackBarIfChannelNA", showSnackBarIfChannelNA);
        context.startActivity(intent);
        ((Activity) context).overridePendingTransition(R.anim.flyout_slide_in_right, R.anim.slide_out_left);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void ceTXybVl() {
        this.chatDataProvider.eImdmIyv();
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void cn2fu(Context context, String channel, HashMap map, Function2 generateShortUrl, int position) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(generateShortUrl, "generateShortUrl");
        AliKj1I.eszJ2B0a.jAM6dcNA(context, channel, map, generateShortUrl, position);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public kotlinx.coroutines.flow.HicDZW d3penA() {
        return new W7Cnq5(ContactsProvider.INSTANCE.getAllContactQueryChangesLive(CJRCommonNetworkCall.VerticalId.CHAT));
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void dhljW(Context context, String eventName, String screenName, String flowName, String customMessage, String customMessage1, String customMessage2, String errorMessage, Integer customValue, Integer customValue1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.xAepMXB(PI2oT3rO.RFQ3AA8.ApiLog.stringValue);
        n1vNRFSd.vBYu1("CHAT");
        n1vNRFSd.qTUhfZ(screenName);
        if (flowName == null) {
            flowName = "";
        }
        n1vNRFSd.tV9jQB5(flowName);
        n1vNRFSd.rD35B(eventName);
        if (customMessage == null) {
            customMessage = "";
        }
        n1vNRFSd.pIeOLUO0(customMessage);
        if (customMessage1 == null) {
            customMessage1 = "";
        }
        n1vNRFSd.cNOKsX(customMessage1);
        if (customMessage2 == null) {
            customMessage2 = "";
        }
        n1vNRFSd.u4hrVG5i(customMessage2);
        if (errorMessage == null) {
            errorMessage = "";
        }
        n1vNRFSd.pfHToxF(errorMessage);
        if (customValue != null) {
            n1vNRFSd.aB0u11(customValue.intValue());
        }
        if (customValue1 != null) {
            n1vNRFSd.sgCXktTD(customValue1.intValue());
        }
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.ApiError.stringValue, context);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void e13FQ6(Context context, ChatPayeeUser receiver, CJRCommonNetworkCall.VerticalId verticalID, Boolean canPay, String source, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(verticalID, "verticalID");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        this.genericChatInteractionHelper.sgXstV(context, receiver, verticalID, canPay, source, sourceMethod);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void eImdmIyv(Context context, String eventAction) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Pair pair = TuplesKt.to("event_category", "chat-home-screen");
        Pair pair2 = TuplesKt.to("event_action", eventAction);
        Pair pair3 = TuplesKt.to("screenName", "chat-home-screen");
        String lowerCase = "VERTICAL_NAME".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Map mapMutableMapOf = MapsKt.mutableMapOf(pair, pair2, pair3, TuplesKt.to(lowerCase, "moneytransfer_chat"));
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(p497q7.LNd998w.gOqrBax(context));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = null;
        }
        String str = (String) objM429constructorimpl;
        if (str != null && !StringsKt.isBlank(str)) {
            mapMutableMapOf.put(GAUtil.CUSTOMER_ID, str);
        }
        net.one97.paytm.gtm.LNd998w.wzitIAJ8(mapMutableMapOf, "custom_event", false);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public String eLbhX59K(String s10, String s11) {
        return GTMLoader.pGHyP().kHUok5hr(s10, s11);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void eTQUrp(Context context, ChatPayeeUser sender, ChatPayeeUser receiver, ChatLaunchOption launchOption, String channelUrl, boolean isFromDeepLink, com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 deepLinkType, com.paytm.android.chat.managers.channel.MY3jR.LNd998w fallBackNavigation, MPCChatSourceTracker sourceTracker, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(launchOption, "launchOption");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        this.genericChatInteractionHelper.rJCQt16(context, sender, receiver, launchOption, channelUrl, isFromDeepLink, deepLinkType, fallBackNavigation, sourceTracker, sourceMethod);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void egsKh(Context context, String messageId, String channelUrl, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(source, "source");
        this.genericChatInteractionHelper.sVizei(context, messageId, channelUrl, source);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public String f4bPf() {
        return "10.86.13";
    }

    @Override // com.paytm.android.chat.AAnYcst
    public Object fIz14cTt(String str, HashMap map, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        AliKj1I.eszJ2B0a.jAM6dcNA(this.application.getApplicationContext(), str, map, new AAnYcst(safeContinuation), 0);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void fk0tr(Context context, MPCChatSourceTracker sourceTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        this.genericChatInteractionHelper.baBvqf(context, sourceTracker, "interface", new VI3TfJlk(context, null));
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void gA0EO(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intent = new Intent(context, (Class<?>) AJREmbedWebView.class);
        intent.putExtra("url", url);
        intent.putExtra("text", "");
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void gOqrBax(com.paytm.eventflux.sdk.GU39Hcg model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model instanceof ChatEventModel) {
            Objects.toString(model);
            p441oc.RFQ3AA8.njNibPNp.eszJ2B0a(EventType.CHAT_EVENT, model);
        } else if (model instanceof ChatPaymentEventModel) {
            Objects.toString(model);
            p441oc.RFQ3AA8.njNibPNp.eszJ2B0a(EventType.CHAT_PPS_EVENT, model);
        } else if (model instanceof RefreshSuggestionModel) {
            Objects.toString(model);
            p441oc.RFQ3AA8.njNibPNp.eszJ2B0a(EventType.SUGGESTION_REFRESH, model);
        }
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void gbFHS2(Context context, CJRCommonNetworkCall.VerticalId verticalId, MPCChatChannel channel, String refId, MPCChatSourceTracker sourceTracker, String sourceMethod, boolean isFromMT, boolean isVpaEntered, boolean isEnteredMobileNo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        this.genericChatInteractionHelper.mK94T(context, verticalId, channel, refId, sourceTracker, sourceMethod, isFromMT, isVpaEntered, isEnteredMobileNo);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public boolean getBooleanFromGTM(String s10, boolean b10) {
        return GTMLoader.pGHyP().mK94T(s10, b10);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public String getBuildType() {
        String strELbhX59K = p480pl.MY3jR.eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getBuildType(...)");
        return strELbhX59K;
    }

    @Override // com.paytm.android.chat.AAnYcst
    public int getIntFromGTM(String s10, int defaultValue) {
        return GTMLoader.pGHyP().pIeOLUO0(s10, defaultValue);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void hOK23P5(androidx.lifecycle.RkdvoZ lifecycleOwner, Context context, RequestMoneyActionModel request, CollectRequestType requestType, CtaType ctaType, P2.MY3jR listener) {
        Objects.toString(request);
        Objects.toString(requestType);
        Objects.toString(ctaType);
        if (context == null || lifecycleOwner == null || requestType == null || request == null || ctaType == null) {
            return;
        }
        p543ro.N1vNRFSd.njNibPNp.q1ORKN(lifecycleOwner, context, request, CollectRequestSource.CHAT, requestType, new SFMiYa(listener, ctaType, requestType));
    }

    @Override // com.paytm.android.chat.AAnYcst
    public String htsFy() {
        return String.valueOf(CJRJarvisApplication.INSTANCE.aXYSYCVY().getCurrentVersionCodeNumber());
    }

    @Override // com.paytm.android.chat.AAnYcst
    public kotlinx.coroutines.flow.HicDZW iQPti(String identifier, String customType, boolean enablePlaceholders, String source) {
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(source, "source");
        N2.MY3jR.eszJ2B0a().uTIfLNK0();
        return this.chatUthDataProvider.rjljd6i(identifier, customType, enablePlaceholders, source, CJRCommonNetworkCall.VerticalId.CHAT);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void ivfTYNl(Context context, SplitLaunchDetail splitDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(splitDetail, "splitDetail");
        this.genericChatInteractionHelper.rrOpSI(context, splitDetail);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void jAM6dcNA(Context context, ChatPayeeUser sender, ChatPayeeUser receiver, ChatLaunchOption launchOption, String channelUrl, boolean isFromDeepLink, com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 deepLinkType, com.paytm.android.chat.managers.channel.MY3jR.LNd998w fallBackNavigation, String source, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(launchOption, "launchOption");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        this.genericChatInteractionHelper.mTWLV(context, sender, receiver, launchOption, channelUrl, isFromDeepLink, deepLinkType, fallBackNavigation, source, sourceMethod);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c6  */
    @Override // com.paytm.android.chat.AAnYcst
    public void jNLC3lHE(Context context, String deeplinkUrl, String paymentMode, String txnId) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (deeplinkUrl != null && !TextUtils.isEmpty(deeplinkUrl)) {
            net.one97.paytm.chat.JQAVH.MY3jR mY3jR = net.one97.paytm.chat.JQAVH.eszJ2B0a;
            if (!StringsKt.contains$default((CharSequence) deeplinkUrl, (CharSequence) mY3jR.eLbhX59K(), false, 2, (Object) null) || !GTMLoader.pGHyP().mK94T(mY3jR.eszJ2B0a(), true)) {
                net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, context, deeplinkUrl, null, null, 8, null);
                return;
            } else if (Zj.GU39Hcg.ivfTYNl.eszJ2B0a().rtsRj().nyeBEo(this.application)) {
                net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, context, mY3jR.aXYSYCVY(), null, null, 8, null);
                return;
            } else {
                net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, context, deeplinkUrl, null, null, 8, null);
                return;
            }
        }
        if (paymentMode == null) {
            net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, context, "paytmmp://cash_wallet?featuretype=cash_ledger", null, null, 8, null);
            return;
        }
        String upperCase = paymentMode.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase) {
            case "WALLET":
                str = "paytmmp://transaction_detail?id=" + txnId + "&system=wallet";
                break;
            case "UPI":
                str = "paytmmp://cash_wallet?featuretype=cash_ledger&tab=payment_history&id=" + txnId + "&streamSource=UPI&openSource=Chat";
                break;
            case "BANK":
            case "IMPS":
            case "NEFT":
                str = DeeplinkManager.DEEPLINK_SAVING_ACCOUNT_PASSBOOK;
                break;
            default:
                str = "paytmmp://cash_wallet?featuretype=cash_ledger";
                break;
        }
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, context, str, null, null, 8, null);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public String jdF33N(QLaNltKD scope, MTPaymentTransactionMode mode, HashMap extraInfo, boolean isVpaEntered) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Reflection.getOrCreateKotlinClass(mode.getClass()).getSimpleName();
        if (extraInfo != null) {
        }
        return p693wo.MY3jR.eszJ2B0a.eszJ2B0a(this.application, mode, extraInfo, scope);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public TintedDrawable kOOHmYh(int value) {
        return ChatDeepLinkHandler.eszJ2B0a.bsO5Vo(value);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void m7KrVcu(Context context, String channelUrl, String phoneName, String phoneNumber, String paytmChannelId, String chatType, String deepLinkUrl, String defaultMessage, boolean fromFCM, boolean isFromNotification, String channelCustomType, String messageCustomType, boolean autoSendDefaultMessage, String source, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        this.genericChatInteractionHelper.fk0tr(context, channelUrl, phoneName, phoneNumber, paytmChannelId, defaultMessage, fromFCM, isFromNotification, channelCustomType, messageCustomType, autoSendDefaultMessage, source, sourceMethod);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void mK94T(com.paytm.android.chat.usecase.Bv3FS mobileMapperSeedingStatus) {
        this.genericChatInteractionHelper.zlPyDfl(mobileMapperSeedingStatus);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public kotlinx.coroutines.flow.HicDZW mTWLV(boolean fromLocal, boolean shouldFetchFromPaytm) {
        ContactsQuery contactsQueryBuild;
        ArrayList arrayList = new ArrayList();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (fromLocal) {
            contactsQueryBuild = new ContactsQuery.Builder().offset(0).isIndianMobNumOnly(true).build();
        } else {
            contactsQueryBuild = new ContactsQuery.Builder().offset(0).isIndianMobNumOnly(true).enrichmentQuery(shouldFetchFromPaytm ? EnrichmentQuery.Builder.and$default(new EnrichmentQuery.Builder(), 1L, 0L, 0L, 0L, 14, null).build() : new EnrichmentQuery.Builder().build()).build();
        }
        return kotlinx.coroutines.flow.Lx1jI.sgXstV(new RFQ3AA8(kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new LNd998w(contactsQueryBuild, this, arrayList, booleanRef, fromLocal, null))), Q5YIo.aXYSYCVY());
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void myMyVU(Context context, String channelUrl, String source, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channelUrl, "channelUrl");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        this.genericChatInteractionHelper.myMyVU(context, channelUrl, source, sourceMethod);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public Object n84TFkA9(Context context, boolean z10, Continuation continuation) {
        return kotlinx.coroutines.flow.Lx1jI.nyeBEo(kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new JQAVH(context, z10, null)), continuation);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public Intent nyeBEo() {
        return net.one97.paytm.utils.YcaGN.eszJ2B0a.zDWsfFRp(this.application);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void oFBLnx7(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.genericChatInteractionHelper.wtGiK9b(context, uri);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void oqgjooY(FragmentActivity activity, MPCChatChannel channel, String name, String pulseCategory, String screenName, Function1 onFavourite) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pulseCategory, "pulseCategory");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(onFavourite, "onFavourite");
        PDDeeplinkHandler.eszJ2B0a.sMxPLer(activity, channel, name, pulseCategory, screenName, onFavourite);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void osx7Pl0E(Context context, String deeplink) {
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, context, deeplink, null, null, 8, null);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void oyaOvpOs(Context context, ChatPayeeUser receiver, CJRCommonNetworkCall.VerticalId verticalID, Boolean canPay, MPCChatSourceTracker sourceTracker, String sourceMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(verticalID, "verticalID");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        this.genericChatInteractionHelper.ydGaB1bU(context, receiver, verticalID, canPay, sourceTracker, sourceMethod);
    }

    public final void pIeOLUO0() {
        this.chatManager.zDWsfFRp();
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void pXVfQS(Context context, Double amount, String note, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        this.genericChatInteractionHelper.m7KrVcu(context, amount, note, source);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public Object q1ORKN(MPCChatChannel mPCChatChannel, Continuation continuation) {
        return PDDeeplinkHandler.eszJ2B0a.uTIfLNK0(this.application, mPCChatChannel, continuation);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void qCP0O(Context context, ChatUserType userType, String identifier, String name, MPCChatSourceTracker sourceTracker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.scope, Q5YIo.eszJ2B0a(), null, new U080F(userType, identifier, context, sourceTracker, name, null), 2, null);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public Object qLLw0g(ChatPayeeUser chatPayeeUser, EPCChannelFishnetOptions ePCChannelFishnetOptions, Continuation continuation) {
        return this.genericChatInteractionHelper.yxejkub(chatPayeeUser, ePCChannelFishnetOptions, continuation);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void rJCQt16(Context p10, HashMap hashMap) {
        net.one97.paytm.gtm.LNd998w.wzitIAJ8(hashMap, "custom_event", false);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void rrOpSI(List txnIdList) {
        Intrinsics.checkNotNullParameter(txnIdList, "txnIdList");
        this.genericChatInteractionHelper.kOOHmYh(txnIdList);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public Object rtsRj(ChatBankBeneficiary chatBankBeneficiary, MPCChatSourceTracker mPCChatSourceTracker, Continuation continuation) {
        return this.genericChatInteractionHelper.gOqrBax(chatBankBeneficiary, mPCChatSourceTracker, continuation);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void sMxPLer(Context context, MPDSearchConfig searchConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchConfig, "searchConfig");
        PDDeeplinkHandler.eszJ2B0a.c1pvtY(context, searchConfig);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public kotlinx.coroutines.flow.HicDZW sVizei(Activity activity, QLaNltKD scope, String payClickId, MTSDKReceiverDetail receiverDetail, String refId, MPCChatSourceTracker source) {
        MPCChatSourceTracker mPCChatSourceTrackerCopy$default;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(payClickId, "payClickId");
        Intrinsics.checkNotNullParameter(receiverDetail, "receiverDetail");
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(source, "source");
        String name = source.getName();
        if (name == null || StringsKt.isBlank(name)) {
            mPCChatSourceTrackerCopy$default = source;
        } else {
            mPCChatSourceTrackerCopy$default = MPCChatSourceTracker.copy$default(source, source.getName() + "_chat", null, null, null, 14, null);
        }
        Objects.toString(receiverDetail);
        Objects.toString(mPCChatSourceTrackerCopy$default);
        Objects.toString(mPCChatSourceTrackerCopy$default);
        StringBuilder sb2 = new StringBuilder("type=ChatPayJarvis");
        Ee.AAnYcst.eszJ2B0a.zDWsfFRp();
        return kotlinx.coroutines.flow.Lx1jI.rrOpSI(new Bv3FS(p078cf.W7Cnq5.eszJ2B0a.aXYSYCVY(activity, refId, receiverDetail, mPCChatSourceTrackerCopy$default, new HashMap(mPCChatSourceTrackerCopy$default.getExtraInfo()), scope), this, payClickId), new VVpVRy(sb2, null));
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void sgXstV(Context context, ChatPayeeUser sender, ChatPayeeUser receiver, IJRDataModel paymentOption, String refId, Boolean isEnteredMobileNo, SubTitleDetails subTitleDetails, MPCChatSourceTracker sourceTracker, String sourceMethod, boolean isFromMT, boolean isVpaEntered) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        this.genericChatInteractionHelper.gA0EO(context, sender, receiver, paymentOption, refId, isEnteredMobileNo, subTitleDetails, sourceTracker, sourceMethod, isFromMT, isVpaEntered);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void showSessionTimeOutAlert(Activity activity, String className, Bundle bundle, Exception e10, boolean finishCurrent, boolean startForResult) {
        com.paytm.android.chat.N1vNRFSd n1vNRFSd = this.chatManager;
        n1vNRFSd.dUI84();
        n1vNRFSd.aXYSYCVY();
        n1vNRFSd.zDWsfFRp();
        UvR31Td.wtGiK9b(activity, className, bundle, null, finishCurrent, startForResult);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public Object supclA(Activity activity, Continuation continuation) {
        return kotlinx.coroutines.flow.Lx1jI.mK94T(kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new Lx1jI(activity, null)), continuation);
    }

    public final Y2.Gyx10a u4hrVG5i(MTChatStates state, String payClickId) {
        if (Intrinsics.areEqual(state, MTChatStates.Loading.INSTANCE)) {
            return new Y2.Gyx10a.RFQ3AA8(payClickId, false, 2, null);
        }
        if (state instanceof MTChatStates.Success) {
            MTChatStates.Success success = (MTChatStates.Success) state;
            return new Y2.Gyx10a.AAnYcst(success.get_data().getBankVerifiedName(), success.get_data().getPrimaryBankDetail(), payClickId, success.get_data().getReceiverUserState(), null, null, false, success.get_data().getMid(), success.get_data().getBankDetails(), 112, null);
        }
        if (Intrinsics.areEqual(state, MTChatStates.Error.INSTANCE)) {
            return new Y2.Gyx10a.MY3jR(payClickId, "Something went wrong. Please try again", false, Y2.Lx1jI.UNKNOWN, 4, null);
        }
        if (state instanceof MTChatStates.ValidationError) {
            return new Y2.Gyx10a.MY3jR(payClickId, ((MTChatStates.ValidationError) state).getErrorMessage(), false, Y2.Lx1jI.MT_VALIDATION_FAILED, 4, null);
        }
        if (Intrinsics.areEqual(state, MTChatStates.WrongInput.INSTANCE)) {
            return new Y2.Gyx10a.MY3jR(payClickId, "Something went wrong. Please try again", false, Y2.Lx1jI.INCORRECT_IDENTIFIER, 4, null);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.paytm.android.chat.AAnYcst
    public boolean uTIfLNK0(String key) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            MTERolloutManager mTERolloutManager = MTERolloutManager.eszJ2B0a;
            Context applicationContext = this.application.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(mTERolloutManager.eszJ2B0a(applicationContext, key)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            objM429constructorimpl = bool;
        }
        return ((Boolean) objM429constructorimpl).booleanValue();
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void uYRSwDm(String source) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(source, "source");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (N2.MY3jR.eszJ2B0a().c1pvtY().eLbhX59K()) {
                net.one97.paytm.passbook.MY3jR.C1718MY3jR.eLbhX59K(net.one97.paytm.passbook.AAnYcst.aXYSYCVY(), source, CJRCommonNetworkCall.VerticalId.CHAT, null, 4, null);
            }
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void wZvYQ() {
        PDDeeplinkHandler.eszJ2B0a.eTQUrp(this.application);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void wtGiK9b() {
        this.genericChatInteractionHelper.yiLiUsMh();
    }

    @Override // com.paytm.android.chat.AAnYcst
    public Object yRhi0ouT(List list, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        ContactsProvider.INSTANCE.getContactByPhoneNumberOnBgThread(list, new XbU7b(safeContinuation), CJRCommonNetworkCall.VerticalId.CHAT);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void yiLiUsMh(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intent intentNyeBEo = nyeBEo();
        intentNyeBEo.putExtra(p497q7.SFMiYa.EXTRA_OPEN_CHAT_FEED_TAB, true);
        activity.startActivity(intentNyeBEo);
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void yxejkub(Context context, com.paytm.android.chat.network.HicDZW request, Integer responseCode, Integer errorCode, String errorMessage) {
        if (context == null || request == null || errorCode == null) {
            return;
        }
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        String strIvfTYNl = request.ivfTYNl();
        if (strIvfTYNl == null) {
            strIvfTYNl = request.getRequestHeaders().get("x-app-rid");
        }
        n1vNRFSd.q621agW(strIvfTYNl);
        n1vNRFSd.iqeJCB(responseCode != null ? responseCode.intValue() : 0);
        PI2oT3rO.RFQ3AA8 rfq3aa8 = PI2oT3rO.RFQ3AA8.ApiError;
        n1vNRFSd.xAepMXB(rfq3aa8.stringValue);
        n1vNRFSd.hykDcAq(p497q7.Lx1jI.sgsBv(request.getUrl()));
        n1vNRFSd.r5PETn(errorCode.intValue());
        n1vNRFSd.pfHToxF(errorMessage);
        CJRCommonNetworkCall.VerticalId verticalId = request.getVerticalId();
        n1vNRFSd.vBYu1(verticalId != null ? verticalId.toString() : null);
        n1vNRFSd.qTUhfZ(request.getScreenName());
        CJRCommonNetworkCall.UserFacing userFacing = request.getUserFacing();
        n1vNRFSd.ksKCnVS(userFacing != null ? userFacing.toString() : null);
        PI2oT3rO.qLLw0g(n1vNRFSd, rfq3aa8.stringValue, context);
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public void z3luKc(Context context, boolean isFromFCM, boolean showSnackBarIfChannelNA) {
        Intrinsics.checkNotNullParameter(context, "context");
        cNOKsX(context, showSnackBarIfChannelNA);
        if (isFromFCM) {
            this.analyticsManager.rjljd6i("chat-notification", isFromFCM ? R2.W7Cnq5.PUSH_NOTIFICATION_CLICK : R2.W7Cnq5.IN_APP_NOTIFICATION_CLICK, "N/A", "N/A");
        }
    }

    @Override // com.paytm.android.chat.AAnYcst
    public String zDWsfFRp(String key) {
        p563se.U080F u080f;
        p563se.N1vNRFSd n1vNRFSdZDWsfFRp;
        String strIvfTYNl;
        return (key == null || (u080f = this.restringResources) == null || (n1vNRFSdZDWsfFRp = u080f.zDWsfFRp()) == null || (strIvfTYNl = n1vNRFSdZDWsfFRp.ivfTYNl(BgOcqi.eLbhX59K(this.application), key, 0)) == null) ? "" : strIvfTYNl;
    }

    @Override // com.paytm.android.chat.AAnYcst
    public ContextWrapper zPJpxWz(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ContextThemeWrapper contextThemeWrapperOsx7Pl0E = p563se.W7Cnq5.osx7Pl0E(context);
        Intrinsics.checkNotNullExpressionValue(contextThemeWrapperOsx7Pl0E, "wrapContext(...)");
        return contextThemeWrapperOsx7Pl0E;
    }

    @Override // net.one97.paytm.deeplink.ChatDeepLinkHandler.AAnYcst
    public AfGFIA zlPyDfl() {
        return this.chatDataProvider.rtsRj();
    }

    @Override // com.paytm.android.chat.AAnYcst
    public void ydGaB1bU(Context context, MPCChatChannel channel, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, lLImZ.toXcs);
        Intrinsics.checkNotNullParameter(source, "source");
        PDDeeplinkHandler.eszJ2B0a.eImdmIyv(context, channel, source);
    }
}
