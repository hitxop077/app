package com.paytm.android.chat.viewmodels;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.compose.ui.graphics.IY86dI;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.paytm.android.chat.base.BaseViewModel;
import com.paytm.android.chat.base.VPCBaseViewModelV2;
import com.paytm.android.chat.bean.BehaviourType;
import com.paytm.android.chat.bean.ChannelMetaData;
import com.paytm.android.chat.bean.ChatType;
import com.paytm.android.chat.bean.CtaType;
import com.paytm.android.chat.bean.UserType;
import com.paytm.android.chat.bean.jsonbean.TxNotifyData;
import com.paytm.android.chat.data.db.room.entry.MarkAsReadUpdateState;
import com.paytm.android.chat.data.mapper.MessageMapper;
import com.paytm.android.chat.data.models.channels.membersdata.ChannelMemberState;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.data.models.messages.MessagePaymentStatus;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.android.chat.view.MenuItem;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import java.net.URL;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.moneytransfer.BankingInfo;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.MerchantChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails;
import net.one97.paytm.common.entity.chat.moneytransfer.VpaChatPayeeUser;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCPulseFlow;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.CollectRequestType;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyActionModel;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyError;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import p217h2.ChatHeadBusinessTagConfig;
import p217h2.ChatReminderButtonConfig;
import p217h2.CollectAndIntentNoteConfig;
import p217h2.GoToBusinessAcConfig;
import p217h2.VerifiedTickConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Þ\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\bG\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 ´\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\fð\u0003ñ\u0003ò\u0003ó\u0003ô\u0003õ\u0003BÝ\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\b\b\u0001\u0010&\u001a\u00020%\u0012\b\b\u0001\u0010'\u001a\u00020%\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u000208H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000208H\u0002¢\u0006\u0004\b;\u0010:J\u000f\u0010<\u001a\u000208H\u0002¢\u0006\u0004\b<\u0010:J\u000f\u0010=\u001a\u000208H\u0002¢\u0006\u0004\b=\u0010:J\u0018\u0010@\u001a\u0002082\u0006\u0010?\u001a\u00020>H\u0082@¢\u0006\u0004\b@\u0010AJ,\u0010G\u001a\u00020F2\u0006\u0010C\u001a\u00020B2\b\u0010D\u001a\u0004\u0018\u00010B2\b\u0010E\u001a\u0004\u0018\u00010BH\u0082@¢\u0006\u0004\bG\u0010HJ\u0018\u0010K\u001a\u0002082\u0006\u0010J\u001a\u00020IH\u0082@¢\u0006\u0004\bK\u0010LJ\u0018\u0010M\u001a\u0002082\u0006\u0010?\u001a\u00020>H\u0082@¢\u0006\u0004\bM\u0010AJ\u000f\u0010N\u001a\u000208H\u0002¢\u0006\u0004\bN\u0010:J\u0017\u0010O\u001a\u0002082\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u0002082\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bQ\u0010PJ\u000f\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bS\u0010TJ\u0010\u0010U\u001a\u000208H\u0082@¢\u0006\u0004\bU\u0010VJ\u001f\u0010X\u001a\u0002082\u0006\u0010?\u001a\u00020>2\u0006\u0010W\u001a\u00020BH\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u0002082\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bZ\u0010PJ\u0017\u0010]\u001a\u0002082\u0006\u0010\\\u001a\u00020[H\u0002¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u000208H\u0002¢\u0006\u0004\b_\u0010:J!\u0010a\u001a\u0002082\b\u0010`\u001a\u0004\u0018\u00010B2\u0006\u0010\\\u001a\u00020[H\u0002¢\u0006\u0004\ba\u0010bJ*\u0010e\u001a\u00020B2\u0006\u0010d\u001a\u00020c2\b\u0010`\u001a\u0004\u0018\u00010B2\u0006\u0010\\\u001a\u00020[H\u0082@¢\u0006\u0004\be\u0010fJ!\u0010g\u001a\u00020B2\b\u0010`\u001a\u0004\u0018\u00010B2\u0006\u0010\\\u001a\u00020[H\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u0002082\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bi\u0010PJ\u0010\u0010j\u001a\u00020RH\u0082@¢\u0006\u0004\bj\u0010VJ\u000f\u0010k\u001a\u000208H\u0002¢\u0006\u0004\bk\u0010:J\u0017\u0010l\u001a\u0002082\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bl\u0010PJ\u000f\u0010m\u001a\u000208H\u0002¢\u0006\u0004\bm\u0010:J\u0019\u0010o\u001a\u0002082\b\u0010n\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\bo\u0010PJ\u0019\u0010r\u001a\u0002082\b\u0010q\u001a\u0004\u0018\u00010pH\u0002¢\u0006\u0004\br\u0010sJ\u001f\u0010t\u001a\u0002082\u0006\u0010?\u001a\u00020>2\u0006\u0010q\u001a\u00020pH\u0002¢\u0006\u0004\bt\u0010uJ\u0017\u0010v\u001a\u0002082\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bv\u0010PJ\u001f\u0010y\u001a\u0002082\u0006\u0010w\u001a\u00020B2\u0006\u0010x\u001a\u00020BH\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010{\u001a\u00020R2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b{\u0010|J\"\u0010\u007f\u001a\u00020B2\u0006\u0010?\u001a\u00020>2\b\u0010~\u001a\u0004\u0018\u00010}H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001c\u0010\u0081\u0001\u001a\u0004\u0018\u00010B2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u0019\u0010\u0083\u0001\u001a\u00020R2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0005\b\u0083\u0001\u0010|J\u001a\u0010\u0084\u0001\u001a\u00020B2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0006\b\u0084\u0001\u0010\u0082\u0001J\u0019\u0010\u0085\u0001\u001a\u00020R2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0005\b\u0085\u0001\u0010|J/\u0010\u0088\u0001\u001a\u0002082\u0006\u0010?\u001a\u00020>2\u0007\u0010\u0086\u0001\u001a\u00020B2\t\b\u0002\u0010\u0087\u0001\u001a\u00020RH\u0082@¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001d\u0010\u008b\u0001\u001a\u0004\u0018\u00010B2\u0007\u0010\u008a\u0001\u001a\u00020RH\u0002¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0019\u0010\u008d\u0001\u001a\u00020R2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0005\b\u008d\u0001\u0010|J\u0011\u0010\u008e\u0001\u001a\u000208H\u0002¢\u0006\u0005\b\u008e\u0001\u0010:J%\u0010\u0090\u0001\u001a\u0002082\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010B2\u0007\u0010\u0086\u0001\u001a\u00020BH\u0002¢\u0006\u0005\b\u0090\u0001\u0010zJ0\u0010\u0095\u0001\u001a\u0002082\b\u0010\u0092\u0001\u001a\u00030\u0091\u00012\u0007\u0010\u0093\u0001\u001a\u00020R2\t\b\u0002\u0010\u0094\u0001\u001a\u00020RH\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u0019\u0010\u0097\u0001\u001a\u0002082\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0005\b\u0097\u0001\u0010PJ\u0011\u0010\u0098\u0001\u001a\u000208H\u0002¢\u0006\u0005\b\u0098\u0001\u0010:J)\u0010\u009c\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009b\u00010\u009a\u00010\u0099\u00012\u0006\u0010?\u001a\u00020>H\u0082@¢\u0006\u0005\b\u009c\u0001\u0010AJ!\u0010\u009d\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009b\u00010\u009a\u00010\u0099\u0001H\u0082@¢\u0006\u0005\b\u009d\u0001\u0010VJ)\u0010\u009e\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009b\u00010\u009a\u00010\u0099\u00012\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J5\u0010£\u0001\u001a\u0005\u0018\u00010 \u00012\u0006\u0010?\u001a\u00020>2\n\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00012\n\u0010¢\u0001\u001a\u0005\u0018\u00010 \u0001H\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J5\u0010¥\u0001\u001a\u0005\u0018\u00010 \u00012\u0006\u0010?\u001a\u00020>2\n\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00012\n\u0010¢\u0001\u001a\u0005\u0018\u00010 \u0001H\u0002¢\u0006\u0006\b¥\u0001\u0010¤\u0001J\u0019\u0010¦\u0001\u001a\u00020R2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0005\b¦\u0001\u0010|J5\u0010ª\u0001\u001a\n\u0012\u0005\u0012\u00030\u009b\u00010\u009a\u00012\u000f\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030\u009b\u00010\u009a\u00012\b\u0010©\u0001\u001a\u00030¨\u0001H\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001J&\u0010\u00ad\u0001\u001a\u00030\u009b\u00012\b\u0010¬\u0001\u001a\u00030\u009b\u00012\u0006\u0010?\u001a\u00020>H\u0082@¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001d\u0010¯\u0001\u001a\u0005\u0018\u00010 \u00012\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0013\u0010±\u0001\u001a\u00030 \u0001H\u0002¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0019\u0010³\u0001\u001a\u0002082\u0006\u0010n\u001a\u00020>H\u0002¢\u0006\u0005\b³\u0001\u0010PJ\u0011\u0010´\u0001\u001a\u000208H\u0002¢\u0006\u0005\b´\u0001\u0010:J%\u0010¸\u0001\u001a\u0002082\u0007\u0010µ\u0001\u001a\u00020B2\b\u0010·\u0001\u001a\u00030¶\u0001H\u0002¢\u0006\u0006\b¸\u0001\u0010¹\u0001J)\u0010½\u0001\u001a\u0002082\b\u0010»\u0001\u001a\u00030º\u00012\u000b\b\u0002\u0010¼\u0001\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u001c\u0010¿\u0001\u001a\u0002082\b\u0010»\u0001\u001a\u00030º\u0001H\u0002¢\u0006\u0006\b¿\u0001\u0010À\u0001J$\u0010Â\u0001\u001a\u0002082\u0006\u0010?\u001a\u00020>2\b\u0010»\u0001\u001a\u00030Á\u0001H\u0002¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0011\u0010Ä\u0001\u001a\u000208H\u0002¢\u0006\u0005\bÄ\u0001\u0010:J$\u0010Å\u0001\u001a\u0002082\b\u0010»\u0001\u001a\u00030Á\u00012\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J\u0019\u0010Ç\u0001\u001a\u0002082\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0005\bÇ\u0001\u0010PJ\u0019\u0010È\u0001\u001a\u0002082\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0005\bÈ\u0001\u0010PJ\u001b\u0010Ê\u0001\u001a\u0002082\u0007\u0010É\u0001\u001a\u00020BH\u0002¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J%\u0010Í\u0001\u001a\u0002082\u0007\u0010µ\u0001\u001a\u00020B2\b\u0010»\u0001\u001a\u00030Ì\u0001H\u0002¢\u0006\u0006\bÍ\u0001\u0010Î\u0001J\u001d\u0010Ð\u0001\u001a\u0002082\b\u0010·\u0001\u001a\u00030Ï\u0001H\u0082@¢\u0006\u0006\bÐ\u0001\u0010Ñ\u0001J\u0011\u0010Ò\u0001\u001a\u000208H\u0002¢\u0006\u0005\bÒ\u0001\u0010:J&\u0010Ó\u0001\u001a\n\u0012\u0005\u0012\u00030\u009b\u00010\u009a\u0001*\n\u0012\u0005\u0012\u00030 \u00010\u009a\u0001H\u0002¢\u0006\u0006\bÓ\u0001\u0010Ô\u0001J#\u0010×\u0001\u001a\u0002082\u0007\u0010Õ\u0001\u001a\u00020B2\u0007\u0010Ö\u0001\u001a\u00020BH\u0002¢\u0006\u0005\b×\u0001\u0010zJ\u001b\u0010Ù\u0001\u001a\u00030Ø\u00012\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J(\u0010Ý\u0001\u001a\u0002082\b\u0010?\u001a\u0004\u0018\u00010>2\n\u0010Ü\u0001\u001a\u0005\u0018\u00010Û\u0001H\u0002¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J&\u0010á\u0001\u001a\u0002082\b\u0010à\u0001\u001a\u00030ß\u00012\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0006\bá\u0001\u0010â\u0001J&\u0010ã\u0001\u001a\u0002082\b\u0010à\u0001\u001a\u00030ß\u00012\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0006\bã\u0001\u0010â\u0001J0\u0010ä\u0001\u001a\u0002082\b\u0010à\u0001\u001a\u00030ß\u00012\b\u0010?\u001a\u0004\u0018\u00010>2\b\u0010Ü\u0001\u001a\u00030Û\u0001H\u0002¢\u0006\u0006\bä\u0001\u0010å\u0001J\u0019\u0010æ\u0001\u001a\u00020R2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0005\bæ\u0001\u0010|J\u0019\u0010ç\u0001\u001a\u00020R2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0005\bç\u0001\u0010|J\u000f\u0010è\u0001\u001a\u000208¢\u0006\u0005\bè\u0001\u0010:J\u001b\u0010é\u0001\u001a\u0002082\n\b\u0002\u0010n\u001a\u0004\u0018\u00010>¢\u0006\u0005\bé\u0001\u0010PJ\u0013\u0010ë\u0001\u001a\u0005\u0018\u00010ê\u0001¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u0010\u0010í\u0001\u001a\u00020B¢\u0006\u0006\bí\u0001\u0010î\u0001J\u0012\u0010ï\u0001\u001a\u0004\u0018\u00010B¢\u0006\u0006\bï\u0001\u0010î\u0001J\u001a\u0010ð\u0001\u001a\u00020R2\b\u0010`\u001a\u0004\u0018\u00010B¢\u0006\u0006\bð\u0001\u0010ñ\u0001J\u0019\u0010ó\u0001\u001a\u0002082\u0007\u0010ò\u0001\u001a\u00020B¢\u0006\u0006\bó\u0001\u0010Ë\u0001J\"\u0010õ\u0001\u001a\u0002082\u0007\u0010ò\u0001\u001a\u00020B2\u0007\u0010ô\u0001\u001a\u00020R¢\u0006\u0006\bõ\u0001\u0010ö\u0001J+\u0010ú\u0001\u001a\u0002082\b\u0010ø\u0001\u001a\u00030÷\u00012\u0006\u0010?\u001a\u00020>2\u0007\u0010ù\u0001\u001a\u00020B¢\u0006\u0006\bú\u0001\u0010û\u0001JH\u0010\u0082\u0002\u001a\u0002082\n\u0010ý\u0001\u001a\u0005\u0018\u00010ü\u00012\u0007\u0010µ\u0001\u001a\u00020B2\n\u0010ÿ\u0001\u001a\u0005\u0018\u00010þ\u00012\b\u0010\u0081\u0002\u001a\u00030\u0080\u00022\u000b\b\u0002\u0010¼\u0001\u001a\u0004\u0018\u00010B¢\u0006\u0006\b\u0082\u0002\u0010\u0083\u0002J_\u0010\u0088\u0002\u001a\u0002082\u0007\u0010\u0086\u0001\u001a\u00020B2\u0007\u0010µ\u0001\u001a\u00020B2\t\u0010\u0084\u0002\u001a\u0004\u0018\u00010B2\t\u0010\u0085\u0002\u001a\u0004\u0018\u00010B2\u0007\u0010\u0086\u0002\u001a\u00020B2\u0006\u0010?\u001a\u00020>2\t\u0010\u0087\u0002\u001a\u0004\u0018\u00010R2\t\u0010¼\u0001\u001a\u0004\u0018\u00010B¢\u0006\u0006\b\u0088\u0002\u0010\u0089\u0002J#\u0010\u008b\u0002\u001a\u0002082\t\u0010\u008a\u0002\u001a\u0004\u0018\u00010B2\u0007\u0010\u0086\u0001\u001a\u00020B¢\u0006\u0005\b\u008b\u0002\u0010zJ \u0010\u008d\u0002\u001a\u0002082\u0006\u0010w\u001a\u00020B2\u0007\u0010\u008c\u0002\u001a\u00020B¢\u0006\u0005\b\u008d\u0002\u0010zJ\u001a\u0010\u008f\u0002\u001a\u00030ß\u00012\u0007\u0010\u008e\u0002\u001a\u00020B¢\u0006\u0006\b\u008f\u0002\u0010\u0090\u0002J4\u0010\u0097\u0002\u001a\u0002082\b\u0010\u0092\u0002\u001a\u00030\u0091\u00022\u000f\u0010\u0095\u0002\u001a\n\u0012\u0005\u0012\u00030\u0094\u00020\u0093\u00022\u0007\u0010\u0096\u0002\u001a\u00020R¢\u0006\u0006\b\u0097\u0002\u0010\u0098\u0002J\u001b\u0010\u009a\u0002\u001a\u0002082\t\u0010\u0099\u0002\u001a\u0004\u0018\u00010B¢\u0006\u0006\b\u009a\u0002\u0010Ë\u0001J\u0019\u0010\u009c\u0002\u001a\u0002082\u0007\u0010\u009b\u0002\u001a\u00020B¢\u0006\u0006\b\u009c\u0002\u0010Ë\u0001J\u000f\u0010\u009d\u0002\u001a\u000208¢\u0006\u0005\b\u009d\u0002\u0010:J\u000f\u0010\u009e\u0002\u001a\u000208¢\u0006\u0005\b\u009e\u0002\u0010:J8\u0010¥\u0002\u001a\u0002082\b\u0010ø\u0001\u001a\u00030÷\u00012\b\u0010 \u0002\u001a\u00030\u009f\u00022\b\u0010¢\u0002\u001a\u00030¡\u00022\b\u0010¤\u0002\u001a\u00030£\u0002¢\u0006\u0006\b¥\u0002\u0010¦\u0002J%\u0010«\u0002\u001a\n\u0012\u0005\u0012\u00030ª\u00020©\u00022\b\u0010¨\u0002\u001a\u00030§\u0002H\u0086@¢\u0006\u0006\b«\u0002\u0010¬\u0002J8\u0010±\u0002\u001a\u0002082\b\u0010ø\u0001\u001a\u00030÷\u00012\b\u0010®\u0002\u001a\u00030\u00ad\u00022\u0007\u0010¯\u0002\u001a\u00020B2\t\u0010\\\u001a\u0005\u0018\u00010°\u0002¢\u0006\u0006\b±\u0002\u0010²\u0002J\u000f\u0010³\u0002\u001a\u000208¢\u0006\u0005\b³\u0002\u0010:J\u0019\u0010´\u0002\u001a\u0002082\u0007\u0010\u0086\u0001\u001a\u00020B¢\u0006\u0006\b´\u0002\u0010Ë\u0001J\u000f\u0010µ\u0002\u001a\u00020R¢\u0006\u0005\bµ\u0002\u0010TJ\u000f\u0010¶\u0002\u001a\u00020R¢\u0006\u0005\b¶\u0002\u0010TJ\u0013\u0010·\u0002\u001a\u00020R*\u00020>¢\u0006\u0005\b·\u0002\u0010|J#\u0010º\u0002\u001a\u0002082\u0007\u0010\u0099\u0002\u001a\u00020B2\b\u0010¹\u0002\u001a\u00030¸\u0002¢\u0006\u0006\bº\u0002\u0010»\u0002J\u001a\u0010¼\u0002\u001a\u0002082\b\u0010ý\u0001\u001a\u00030ü\u0001¢\u0006\u0006\b¼\u0002\u0010½\u0002J\u0010\u0010¾\u0002\u001a\u00020B¢\u0006\u0006\b¾\u0002\u0010î\u0001J\u0010\u0010¿\u0002\u001a\u00020B¢\u0006\u0006\b¿\u0002\u0010î\u0001J!\u0010À\u0002\u001a\u0002082\u000f\u0010\u0095\u0002\u001a\n\u0012\u0005\u0012\u00030 \u00010\u0093\u0002¢\u0006\u0006\bÀ\u0002\u0010Á\u0002J\u0011\u0010Â\u0002\u001a\u000208H\u0014¢\u0006\u0005\bÂ\u0002\u0010:J\u0019\u0010Ä\u0002\u001a\u0002082\u0007\u0010Ã\u0002\u001a\u00020R¢\u0006\u0006\bÄ\u0002\u0010Å\u0002J!\u0010È\u0002\u001a\u0002082\u0007\u0010Æ\u0002\u001a\u00020B2\u0007\u0010Ç\u0002\u001a\u00020B¢\u0006\u0005\bÈ\u0002\u0010zJ\u000f\u0010É\u0002\u001a\u000208¢\u0006\u0005\bÉ\u0002\u0010:J\u000f\u0010Ê\u0002\u001a\u000208¢\u0006\u0005\bÊ\u0002\u0010:J\u000f\u0010Ë\u0002\u001a\u00020R¢\u0006\u0005\bË\u0002\u0010TJ\u000f\u0010Ì\u0002\u001a\u00020R¢\u0006\u0005\bÌ\u0002\u0010TJ\u000f\u0010Í\u0002\u001a\u000208¢\u0006\u0005\bÍ\u0002\u0010:R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010Î\u0002R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0002\u0010Ð\u0002R\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\bí\u0001\u0010Ñ\u0002R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0002\u0010Ó\u0002R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0002\u0010Õ\u0002R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010Ö\u0002R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0002\u0010Ø\u0002R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0002\u0010Ú\u0002R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0002\u0010Ü\u0002R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010Ý\u0002R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009e\u0001\u0010Þ\u0002R\u0016\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0002\u0010à\u0002R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010á\u0002R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bâ\u0002\u0010ã\u0002R\u0016\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010ä\u0002R\u0016\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0002\u0010æ\u0002R\u0016\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bç\u0002\u0010è\u0002R\u0016\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bï\u0001\u0010é\u0002R\u0016\u0010'\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bê\u0002\u0010é\u0002R\u0016\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0002\u0010ì\u0002R\u0015\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010í\u0002R\u0016\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0084\u0001\u0010î\u0002R\u0015\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bN\u0010ï\u0002R\u0016\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010ð\u0002R\u0016\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bñ\u0002\u0010ò\u0002R\u0019\u0010õ\u0002\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0002\u0010ô\u0002R\u0019\u0010÷\u0002\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0002\u0010ô\u0002R\u0019\u0010ø\u0002\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010ô\u0002R\u0018\u0010ù\u0002\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bi\u0010ô\u0002R\u0019\u0010û\u0002\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0002\u0010ô\u0002R(\u0010þ\u0002\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÂ\u0001\u0010ô\u0002\u001a\u0005\bü\u0002\u0010T\"\u0006\bý\u0002\u0010Å\u0002R\u0019\u0010ÿ\u0002\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0002\u0010ô\u0002R\u001c\u0010\u0082\u0003\u001a\u0005\u0018\u00010\u0080\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010\u0081\u0003R,\u0010à\u0001\u001a\u0005\u0018\u00010ß\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0083\u0003\u0010\u0084\u0003\u001a\u0006\bÔ\u0002\u0010\u0085\u0003\"\u0006\b\u0086\u0003\u0010\u0087\u0003R.\u0010\u008a\u0003\u001a\u0004\u0018\u00010B2\t\u0010\u0088\u0003\u001a\u0004\u0018\u00010B8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u0089\u0003\u001a\u0006\bÙ\u0002\u0010î\u0001R\u001c\u0010\u008c\u0003\u001a\u0005\u0018\u00010Û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010\u008b\u0003R5\u0010\u0090\u0003\u001a\u0004\u0018\u00010>2\t\u0010\u0088\u0003\u001a\u0004\u0018\u00010>8\u0006@BX\u0086\u000e¢\u0006\u0017\n\u0006\bð\u0001\u0010\u008d\u0003\u001a\u0006\b×\u0002\u0010\u008e\u0003\"\u0005\b\u008f\u0003\u0010PR\u0017\u0010\u0091\u0003\u001a\u00020B8\u0002X\u0082D¢\u0006\b\n\u0006\b¶\u0002\u0010\u0089\u0003R(\u0010\u0094\u0003\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b·\u0002\u0010ô\u0002\u001a\u0005\b\u0092\u0003\u0010T\"\u0006\b\u0093\u0003\u0010Å\u0002R\u001b\u0010\u0095\u0003\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010\u0089\u0003R\u0019\u0010\u0096\u0003\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0002\u0010ô\u0002R\u0018\u0010\u0097\u0003\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bj\u0010ô\u0002R\u001c\u0010\u0098\u0003\u001a\u0005\u0018\u00010\u0080\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0003\u0010\u0081\u0003R+\u0010\u009b\u0003\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bµ\u0002\u0010\u0089\u0003\u001a\u0006\b\u0099\u0003\u0010î\u0001\"\u0006\b\u009a\u0003\u0010Ë\u0001R*\u0010\u009f\u0003\u001a\u0010\u0012\u0004\u0012\u00020B\u0012\u0005\u0012\u00030¶\u00010\u009c\u00038\u0006¢\u0006\u0010\n\u0006\bË\u0002\u0010\u009d\u0003\u001a\u0006\bâ\u0002\u0010\u009e\u0003R\u001f\u0010£\u0003\u001a\n\u0012\u0005\u0012\u00030¡\u00030 \u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bü\u0002\u0010¢\u0003R$\u0010§\u0003\u001a\n\u0012\u0005\u0012\u00030¡\u00030¤\u00038\u0006¢\u0006\u0010\n\u0006\b³\u0001\u0010¥\u0003\u001a\u0006\bÏ\u0002\u0010¦\u0003R+\u0010¬\u0003\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0097\u0001\u0010¨\u0003\u001a\u0006\bÛ\u0002\u0010©\u0003\"\u0006\bª\u0003\u0010«\u0003R!\u0010°\u0003\u001a\u00030\u00ad\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b«\u0002\u0010®\u0003\u001a\u0006\bå\u0002\u0010¯\u0003R(\u0010±\u0003\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u00ad\u0001\u0010ô\u0002\u001a\u0005\b±\u0003\u0010T\"\u0006\b²\u0003\u0010Å\u0002R'\u0010µ\u0003\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bl\u0010ô\u0002\u001a\u0005\b³\u0003\u0010T\"\u0006\b´\u0003\u0010Å\u0002R\u0018\u0010¸\u0003\u001a\u00030¶\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0002\u0010·\u0003R\u0018\u0010»\u0003\u001a\u00030¹\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010º\u0003R!\u0010¾\u0003\u001a\u00030¼\u00038FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010®\u0003\u001a\u0006\bç\u0002\u0010½\u0003R\u0019\u0010À\u0003\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0003\u0010ô\u0002R\u0019\u0010Á\u0003\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0002\u0010ô\u0002R)\u0010Â\u0003\u001a\u00020R2\u0007\u0010\u0088\u0003\u001a\u00020R8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bÍ\u0002\u0010ô\u0002\u001a\u0005\bë\u0002\u0010TR\u0019\u0010Ã\u0003\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0002\u0010ô\u0002R\u0019\u0010Ä\u0003\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0002\u0010ô\u0002R\u0018\u0010Ç\u0003\u001a\u00030Å\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0002\u0010Æ\u0003R&\u0010È\u0003\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009b\u00010\u009a\u00010 \u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0002\u0010¢\u0003R\u001f\u0010Ë\u0003\u001a\n\u0012\u0005\u0012\u00030É\u00030 \u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0003\u0010¢\u0003R$\u0010©\u0001\u001a\n\u0012\u0005\u0012\u00030É\u00030¤\u00038\u0006¢\u0006\u0010\n\u0006\b¥\u0002\u0010¥\u0003\u001a\u0006\bÒ\u0002\u0010¦\u0003R\u0019\u0010Ì\u0003\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0002\u0010ô\u0002R\u0019\u0010Í\u0003\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0002\u0010ô\u0002R&\u0010Ñ\u0003\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030¨\u00010\u0093\u00020Î\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0003\u0010Ð\u0003R)\u0010Ó\u0003\u001a\u00020B8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009c\u0002\u0010\u0089\u0003\u001a\u0006\bê\u0002\u0010î\u0001\"\u0006\bÒ\u0003\u0010Ë\u0001R\u0019\u0010Ô\u0003\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0002\u0010ô\u0002R \u0010Ö\u0003\u001a\t\u0012\u0004\u0012\u00020B0\u0093\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0002\u0010Õ\u0003R \u0010×\u0003\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010>0Î\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0002\u0010Ð\u0003R\u001c\u0010Ø\u0003\u001a\u0005\u0018\u00010\u0080\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010\u0081\u0003R'\u0010Ù\u0003\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bU\u0010ô\u0002\u001a\u0005\bÙ\u0003\u0010T\"\u0006\bÚ\u0003\u0010Å\u0002R)\u0010ß\u0003\u001a\u0013\u0012\u0005\u0012\u00030Ü\u0003\u0012\u0005\u0012\u00030Ý\u0003\u0018\u00010Û\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b<\u0010Þ\u0003R\u001c\u0010â\u0003\u001a\u0005\u0018\u00010à\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010á\u0003R\u001c\u0010ä\u0003\u001a\u0005\u0018\u00010\u0080\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0003\u0010\u0081\u0003R%\u0010é\u0003\u001a\u000e\u0012\u0007\u0012\u0005\u0018\u00010æ\u0003\u0018\u00010å\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0003\u0010è\u0003R\u001f\u0010í\u0003\u001a\n\u0012\u0005\u0012\u00030ë\u00030ê\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0001\u0010ì\u0003R\u001c\u0010ï\u0003\u001a\u0005\u0018\u00010\u0080\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0003\u0010\u0081\u0003¨\u0006ö\u0003"}, d2 = {"Lcom/paytm/android/chat/viewmodels/VPCChat;", "Lcom/paytm/android/chat/base/VPCBaseViewModelV2;", "LY2/W7Cnq5;", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "repository", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "syncmanager", "Lcom/paytm/android/chat/managers/connectivity/HicDZW;", "nexusManager", "Lcom/paytm/android/chat/data/mapper/MessageMapper$MY3jR;", "mapperFactory", "Lcom/paytm/android/chat/data/paging/MY3jR$AAnYcst;", "messagesMediatorFactory", "Le3/LNd998w;", "utility", "LS2/MY3jR;", "sessionManager", "Lcom/paytm/android/chat/data/MY3jR;", "configStore", "Lcom/paytm/android/chat/usecase/Gyx10a;", "resolvePaymentTransferDetail", "Lcom/paytm/android/chat/usecase/moneytransfer/W7Cnq5;", "preLoadMoneyTransfer", "Lcom/paytm/android/chat/usecase/moneytransfer/VVpVRy;", "updateBankName", "LR2/N1vNRFSd;", "analyticsManager", "Ld3/LNd998w;", "preloadMtAnalytics", "Lcom/paytm/android/chat/managers/messaging/RFQ3AA8;", "chatMessagingService", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "sharedPreferencesUtil", "Lcom/paytm/android/chat/usecase/prefetch/MY3jR;", "channelAndMessagePrefetchUseCase", "Lcom/paytm/android/chat/usecase/messaging/MY3jR;", "daakRolloutUseCase", "Lkotlinx/coroutines/UjGBKKw;", "defaultDispatcher", "ioDispatcher", "Lcom/paytm/android/chat/AAnYcst;", "chatCommunicator", "Lcom/paytm/android/chat/usecase/channel/Gyx10a;", "pinUnPinUseCase", "Lcom/paytm/android/chat/usecase/channel/RFQ3AA8;", "blockUnblockUseCase", "Lcom/paytm/android/chat/managers/file/MY3jR;", "fileCacheManager", "Lcom/paytm/android/chat/usecase/messaging/LNd998w;", "localTransferMessageUseCase", "Lcom/paytm/android/chat/usecase/messaging/W7Cnq5;", "messageChangeLogUseCase", "Lcom/paytm/android/chat/usecase/N1vNRFSd;", "mapperSeedingUsecase", "<init>", "(Lcom/paytm/android/chat/data/repository/RFQ3AA8;Lcom/paytm/android/chat/managers/syncing/MY3jR;Lcom/paytm/android/chat/managers/connectivity/HicDZW;Lcom/paytm/android/chat/data/mapper/MessageMapper$MY3jR;Lcom/paytm/android/chat/data/paging/MY3jR$AAnYcst;Le3/LNd998w;LS2/MY3jR;Lcom/paytm/android/chat/data/MY3jR;Lcom/paytm/android/chat/usecase/Gyx10a;Lcom/paytm/android/chat/usecase/moneytransfer/W7Cnq5;Lcom/paytm/android/chat/usecase/moneytransfer/VVpVRy;LR2/N1vNRFSd;Ld3/LNd998w;Lcom/paytm/android/chat/managers/messaging/RFQ3AA8;Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;Lcom/paytm/android/chat/usecase/prefetch/MY3jR;Lcom/paytm/android/chat/usecase/messaging/MY3jR;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;Lcom/paytm/android/chat/AAnYcst;Lcom/paytm/android/chat/usecase/channel/Gyx10a;Lcom/paytm/android/chat/usecase/channel/RFQ3AA8;Lcom/paytm/android/chat/managers/file/MY3jR;Lcom/paytm/android/chat/usecase/messaging/LNd998w;Lcom/paytm/android/chat/usecase/messaging/W7Cnq5;Lcom/paytm/android/chat/usecase/N1vNRFSd;)V", "", "yfybksym", "()V", "eKMa02P", "x1WJE9FH", "zmu1x", "Lw2/U080F;", "channel", "gYrer6", "(Lw2/U080F;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "userId", "type", "identifier", "Lcom/paytm/android/chat/bean/jsonbean/U080F;", "jZtQfzH", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/android/chat/managers/channel/RFQ3AA8$MY3jR;", "channelResult", "pnM8H", "(Lcom/paytm/android/chat/managers/channel/RFQ3AA8$MY3jR;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ncaY0ovd", "unpHX", "yhZm6", "(Lw2/U080F;)V", "nimiGA", "", "vjNfR5j", "()Z", "jLPNJQ", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapperInfoType", "fRUMnd", "(Lw2/U080F;Ljava/lang/String;)V", "lF33E", "Lcom/paytm/android/chat/view/PayButtonView$Type;", "ctaType", "loUCr", "(Lcom/paytm/android/chat/view/PayButtonView$Type;)V", "hob1ko", "customType", "jbJcSKo", "(Ljava/lang/String;Lcom/paytm/android/chat/view/PayButtonView$Type;)V", "Lj2/MY3jR;", "bottomBarHint", "rq4qoQ", "(Lj2/MY3jR;Ljava/lang/String;Lcom/paytm/android/chat/view/PayButtonView$Type;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ldrPnFf5", "(Ljava/lang/String;Lcom/paytm/android/chat/view/PayButtonView$Type;)Ljava/lang/String;", "tsE7SX", "qIFPdAS", "cD2sVQK", "w8CBmK", "puVo4fuE", "mpcChannel", "z4RQA", "Lcom/paytm/android/chat/bean/jsonbean/MY3jR;", "blockData", "uvpAZ", "(Lcom/paytm/android/chat/bean/jsonbean/MY3jR;)V", "v8p4FNN", "(Lw2/U080F;Lcom/paytm/android/chat/bean/jsonbean/MY3jR;)V", "dq5uT66", "title", "phoneNumber", "nDrscDv", "(Ljava/lang/String;Ljava/lang/String;)V", "z8FYmQ", "(Lw2/U080F;)Z", "Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails;", "subTitleDetails", "lxTJQA", "(Lw2/U080F;Lnet/one97/paytm/common/entity/chat/moneytransfer/SubTitleDetails;)Ljava/lang/String;", "fNlKEW8", "(Lw2/U080F;)Ljava/lang/String;", "baCZg", "c7YX1WU9", "mOqPmzTu", "source", "shouldHideOnError", "a3NdtE", "(Lw2/U080F;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showScanButton", "lw3QOa", "(Z)Ljava/lang/String;", "quq9gmL", "xDFeab8G", "amount", "kbvYIwF", "Lcom/paytm/android/chat/usecase/onboarding/RFQ3AA8;", "onBoardingItem", "showShimmer", "isFromShellUI", "mWpOmnr5", "(Lcom/paytm/android/chat/usecase/onboarding/RFQ3AA8;ZZ)V", "lMYBjm1Z", "v89owQ", "Lkotlinx/coroutines/flow/HicDZW;", "Landroidx/paging/CWlPQz9u;", "Lcom/paytm/android/chat/data/models/messages/HicDZW;", "bBHqyf", "sRtu3PUY", "xnFvJEz", "(Lw2/U080F;)Lkotlinx/coroutines/flow/HicDZW;", "Lcom/paytm/android/chat/data/models/messages/HicDZW$AAnYcst;", "after", "before", "fgJ48", "(Lw2/U080F;Lcom/paytm/android/chat/data/models/messages/HicDZW$AAnYcst;Lcom/paytm/android/chat/data/models/messages/HicDZW$AAnYcst;)Lcom/paytm/android/chat/data/models/messages/HicDZW$AAnYcst;", "gW1Jxr", "dUMDR3", "paging", "Lcom/paytm/android/chat/viewmodels/LNd998w;", GAUtil.EVENT, "lyNDS", "(Landroidx/paging/CWlPQz9u;Lcom/paytm/android/chat/viewmodels/LNd998w;)Landroidx/paging/CWlPQz9u;", "baseChatMessage", "xKNXp", "(Lcom/paytm/android/chat/data/models/messages/HicDZW;Lw2/U080F;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adXMZ", "(Lw2/U080F;)Lcom/paytm/android/chat/data/models/messages/HicDZW$AAnYcst;", "k1LND7E1", "()Lcom/paytm/android/chat/data/models/messages/HicDZW$AAnYcst;", "x7Pg0Y", "jMJwZ", "id", "Lcom/paytm/android/chat/data/models/messages/MessagePaymentStatus;", "status", "kizXFy", "(Ljava/lang/String;Lcom/paytm/android/chat/data/models/messages/MessagePaymentStatus;)V", "LY2/Gyx10a;", "state", "textOnCtaForPulse", "cb8NZGY", "(LY2/Gyx10a;Ljava/lang/String;)V", "dJso1", "(LY2/Gyx10a;)V", "LY2/Gyx10a$AAnYcst;", "gWHlGdCk", "(Lw2/U080F;LY2/Gyx10a$AAnYcst;)V", "vdTItb1", "h8vFiYqL", "(LY2/Gyx10a$AAnYcst;Lw2/U080F;)V", "jm5yZfKh", "bHQIPFRl", "noteContent", "dqdxF", "(Ljava/lang/String;)V", "Lcom/paytm/android/chat/viewmodels/N1vNRFSd;", "ut8kMkOs", "(Ljava/lang/String;Lcom/paytm/android/chat/viewmodels/N1vNRFSd;)V", "Lz2/MY3jR;", "jac3rpKK", "(Lz2/MY3jR;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cYUiV", "kTQyJgB", "(Landroidx/paging/CWlPQz9u;)Landroidx/paging/CWlPQz9u;", "from", "isDecline", "pdXyh7Bq", "Landroidx/compose/ui/text/LNd998w;", "njNibPNp", "(Lw2/U080F;)Landroidx/compose/ui/text/LNd998w;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;", "receiverUserState", "w3z30k", "(Lw2/U080F;Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;)V", "Lh2/MY3jR;", "launchParams", "d1Kf5", "(Lh2/MY3jR;Lw2/U080F;)V", "hE6Cgm", "sTQ00MK", "(Lh2/MY3jR;Lw2/U080F;Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;)V", "jpIDt", "oXeC8", "xcLzV", "iAc5tE", "Lh2/GU39Hcg;", "zYD7SXW6", "()Lh2/GU39Hcg;", "fdmP9GD", "()Ljava/lang/String;", "nhkrxQ", "qfNLGfG", "(Ljava/lang/String;)Z", "messageId", "fl0uGCpi", "showAnim", "mEx3H", "(Ljava/lang/String;Z)V", "Landroid/content/Context;", "context", "payClickId", "b1ifR025", "(Landroid/content/Context;Lw2/U080F;Ljava/lang/String;)V", "Landroid/app/Activity;", "activity", "Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;", "receiverDetail", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "sourceTracker", "j22Ow9vN", "(Landroid/app/Activity;Ljava/lang/String;Lnet/one97/paytm/common/entity/wallet/chatintegration/MTSDKReceiverDetail;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;Ljava/lang/String;)V", "payeeId", "paymentAmount", "comment", "isCommentEditable", "e6J7pX", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lw2/U080F;Ljava/lang/Boolean;Ljava/lang/String;)V", "ctaText", "c7h0nDNJ", "ctaLabel", "ioVdxLDA", "mid", "dNE3s", "(Ljava/lang/String;)Lh2/MY3jR;", "Landroid/app/DownloadManager;", "dm", "", "Lcom/paytm/android/chat/data/models/messages/VI3TfJlk;", "messages", "downloadIfNeeded", "vzUOf", "(Landroid/app/DownloadManager;Ljava/util/List;Z)V", "message", "t6vEnjR", "sbId", "wF4dOnYr", "rpQQ1bZ", "fuOP47Cb", "Lcom/paytm/android/chat/data/models/messages/H8UuVVi;", "cta", "Lcom/paytm/android/chat/data/models/messages/IMpOqqn;", "data", "LP2/MY3jR;", "listener", "fUgw8K", "(Landroid/content/Context;Lcom/paytm/android/chat/data/models/messages/H8UuVVi;Lcom/paytm/android/chat/data/models/messages/IMpOqqn;LP2/MY3jR;)V", "Lcom/paytm/android/chat/bean/jsonbean/VVpVRy;", "request", "Lkotlin/Result;", "LV2/AAnYcst;", "fhDfH", "(Lcom/paytm/android/chat/bean/jsonbean/VVpVRy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnet/one97/paytm/common/entity/moneytransfer/requestmoney/RequestMoneyError;", "errorType", "errorMessage", "Lcom/paytm/android/chat/bean/CtaType;", "mmRtg", "(Landroid/content/Context;Lnet/one97/paytm/common/entity/moneytransfer/requestmoney/RequestMoneyError;Ljava/lang/String;Lcom/paytm/android/chat/bean/CtaType;)V", "qOG2riO", "v5dmPkk", "rVVCuD", "iKLSkMU1", "pl7gz", "Lcom/paytm/android/chat/utils/UjGBKKw;", "snackBarVariant", "csdTuPIG", "(Ljava/lang/String;Lcom/paytm/android/chat/utils/UjGBKKw;)V", "i1TWm", "(Landroid/app/Activity;)V", "gmzPK", "mMP995", "yTL1Gt", "(Ljava/util/List;)V", "onCleared", "showJumpToBottom", "iSYsk6K", "(Z)V", "splitName", "splitId", "pVONR3", "pShAnnp", "vuQglJb", "jG3Kcwxd", "utI2b6", "gCEutX", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "xINpNt2d", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "Lcom/paytm/android/chat/managers/connectivity/HicDZW;", "vskcqLTQ", "Lcom/paytm/android/chat/data/mapper/MessageMapper$MY3jR;", "pz7TsV", "Lcom/paytm/android/chat/data/paging/MY3jR$AAnYcst;", "Le3/LNd998w;", "i2VlO", "LS2/MY3jR;", "zigsCJW", "Lcom/paytm/android/chat/data/MY3jR;", "ca3iT", "Lcom/paytm/android/chat/usecase/Gyx10a;", "Lcom/paytm/android/chat/usecase/moneytransfer/W7Cnq5;", "Lcom/paytm/android/chat/usecase/moneytransfer/VVpVRy;", "cOkM2", "LR2/N1vNRFSd;", "Ld3/LNd998w;", "ytgMq", "Lcom/paytm/android/chat/managers/messaging/RFQ3AA8;", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "qLTwSRg", "Lcom/paytm/android/chat/usecase/prefetch/MY3jR;", "kEFka3", "Lcom/paytm/android/chat/usecase/messaging/MY3jR;", "Lkotlinx/coroutines/UjGBKKw;", "gzG2nSGx", "aunfN", "Lcom/paytm/android/chat/usecase/channel/Gyx10a;", "Lcom/paytm/android/chat/usecase/channel/RFQ3AA8;", "Lcom/paytm/android/chat/managers/file/MY3jR;", "Lcom/paytm/android/chat/usecase/messaging/LNd998w;", "Lcom/paytm/android/chat/usecase/messaging/W7Cnq5;", "egwiL", "Lcom/paytm/android/chat/usecase/N1vNRFSd;", "hPPIn", "Z", "isVMActive", "tEbMphw", "isScrollIdSet", "isEventFired", "isScreenLoadEventFired", "rNBr2J6", "isOnBoardingEventFired", "pLwVUFgf", "gTWZq6s", "isWalletUser", "hasFetchedMessagesFromSendbird", "Lkotlinx/coroutines/IDClkQ0;", "Lkotlinx/coroutines/IDClkQ0;", "observeMessageJob", "jjhZYMmG", "Lh2/MY3jR;", "()Lh2/MY3jR;", "mC2esWGU", "(Lh2/MY3jR;)V", "value", "Ljava/lang/String;", "mChannelUrl", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;", "mReceiverUserState", "Lw2/U080F;", "()Lw2/U080F;", "s7zrvy2V", "mChannel", "CHANNEL_HANDLER_ID", "rIHX3", "setNewChannel", "isNewChannel", "lastMessageId", "isLastMessageBySelf", "preLoadMTCalled", "paymentJob", "getPayButtonClickSource", "jHUNSAOY", "payButtonClickSource", "", "Ljava/util/Map;", "()Ljava/util/Map;", "messagePaymentStatus", "Lkotlinx/coroutines/flow/AliKj1I;", "Lcom/paytm/android/chat/viewmodels/MY3jR;", "Lkotlinx/coroutines/flow/AliKj1I;", "_chatState", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "Lkotlinx/coroutines/flow/Qq2TyU2J;", "()Lkotlinx/coroutines/flow/Qq2TyU2J;", "chatState", "Lcom/paytm/android/chat/bean/jsonbean/U080F;", "()Lcom/paytm/android/chat/bean/jsonbean/U080F;", "lCjgB6Qn", "(Lcom/paytm/android/chat/bean/jsonbean/U080F;)V", "mUserInfoJson", "Lcom/paytm/android/chat/usecase/onboarding/MY3jR;", "Lkotlin/Lazy;", "()Lcom/paytm/android/chat/usecase/onboarding/MY3jR;", "onBoardingConfig", "isOnBoardingDismissedForcefully", "setOnBoardingDismissedForcefully", "getShowPSSButtonInBottomSheet", "setShowPSSButtonInBottomSheet", "showPSSButtonInBottomSheet", "Lh2/N1vNRFSd;", "Lh2/N1vNRFSd;", "blackListedVpaConfig", "Lh2/CWlPQz9u;", "Lh2/CWlPQz9u;", "selfTransferCtaConfig", "Lcom/paytm/android/chat/utils/GMtmhHQ;", "()Lcom/paytm/android/chat/utils/GMtmhHQ;", "pssButtonState", "pJRO5", "isChannelAlreadySet", "isDeactivated", "showingInvite", "wasChannelUnRead", "canAnimate", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isGUIInProgress", "messagesSharedFlow", "Lcom/paytm/android/chat/viewmodels/AAnYcst;", "n9X1Hwmn", "_event", "isOnBoardingDismissed", "isPinned", "Lkotlinx/coroutines/flow/ItX6BnZf;", "p6iT88D", "Lkotlinx/coroutines/flow/ItX6BnZf;", "modificationEvents", "setSelfUserId", "selfUserId", "isSplitNotifShown", "Ljava/util/List;", "joinedMembersSBIDs", "channelStateFlow", "headerStatusAnimation", "isSendRupee1PulseFired", "setSendRupee1PulseFired", "Landroidx/paging/ECK8f;", "", "Ls2/MY3jR;", "Landroidx/paging/ECK8f;", "pagingSource", "Lcom/paytm/android/chat/data/mapper/MessageMapper;", "Lcom/paytm/android/chat/data/mapper/MessageMapper;", "mapper", "cVvgdo", "channelSyncStatusJob", "Lkotlinx/coroutines/ZTkvew3;", "Landroid/net/Uri;", "d2pAT", "Lkotlinx/coroutines/ZTkvew3;", "mapperInviteImageDeferred", "", "Lcom/paytm/android/chat/utils/AXWzg4r;", "Ljava/util/Set;", "downloadQueue", "kZTVc", "channelObserveJob", "RFQ3AA8", "N1vNRFSd", "LNd998w", "MY3jR", "XbU7b", "AAnYcst", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPCChat extends VPCBaseViewModelV2<Y2.W7Cnq5> {
    public static final int uvpAZ = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.channel.Gyx10a pinUnPinUseCase;

    /* JADX INFO: renamed from: b1ifR025, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 headerStatusAnimation;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.moneytransfer.W7Cnq5 preLoadMoneyTransfer;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final com.paytm.android.chat.managers.file.MY3jR fileCacheManager;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: cVvgdo, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 channelSyncStatusJob;

    /* JADX INFO: renamed from: cYUiV, reason: from kotlin metadata */
    public final p217h2.CWlPQz9u selfTransferCtaConfig;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.Gyx10a resolvePaymentTransferDetail;

    /* JADX INFO: renamed from: cb8NZGY, reason: from kotlin metadata */
    public final Set downloadQueue;

    /* JADX INFO: renamed from: d2pAT, reason: from kotlin metadata */
    public kotlinx.coroutines.ZTkvew3 mapperInviteImageDeferred;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final p126e3.LNd998w utility;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public String lastMessageId;

    /* JADX INFO: renamed from: e6J7pX, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.AliKj1I messagesSharedFlow;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.N1vNRFSd mapperSeedingUsecase;

    /* JADX INFO: renamed from: fUgw8K, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.Qq2TyU2J event;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final com.paytm.android.chat.managers.connectivity.HicDZW nexusManager;

    /* JADX INFO: renamed from: fhDfH, reason: from kotlin metadata */
    public final Lazy onBoardingConfig;

    /* JADX INFO: renamed from: fuOP47Cb, reason: from kotlin metadata */
    public boolean wasChannelUnRead;

    /* JADX INFO: renamed from: gCEutX, reason: from kotlin metadata */
    public boolean showingInvite;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public boolean isWalletUser;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw ioDispatcher;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public boolean isVMActive;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final S2.MY3jR sessionManager;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 observeMessageJob;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public final String CHANNEL_HANDLER_ID;

    /* JADX INFO: renamed from: iSYsk6K, reason: from kotlin metadata */
    public boolean isPinned;

    /* JADX INFO: renamed from: j22Ow9vN, reason: from kotlin metadata */
    public final AtomicBoolean isGUIInProgress;

    /* JADX INFO: renamed from: jG3Kcwxd, reason: from kotlin metadata */
    public final Map messagePaymentStatus;

    /* JADX INFO: renamed from: jLPNJQ, reason: from kotlin metadata */
    public boolean isSendRupee1PulseFired;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.messaging.W7Cnq5 messageChangeLogUseCase;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public p217h2.MY3jR launchParams;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public ReceiverUserState mReceiverUserState;

    /* JADX INFO: renamed from: kZTVc, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 channelObserveJob;

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public com.paytm.android.chat.bean.jsonbean.U080F mUserInfoJson;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPreferencesUtil;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.channel.RFQ3AA8 blockUnblockUseCase;

    /* JADX INFO: renamed from: mMP995, reason: from kotlin metadata */
    public boolean isSplitNotifShown;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public boolean hasFetchedMessagesFromSendbird;

    /* JADX INFO: renamed from: n9X1Hwmn, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.AliKj1I _event;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw defaultDispatcher;

    /* JADX INFO: renamed from: p6iT88D, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.ItX6BnZf modificationEvents;

    /* JADX INFO: renamed from: pJRO5, reason: from kotlin metadata */
    public boolean isChannelAlreadySet;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.AliKj1I _chatState;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public boolean isNewChannel;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.paging.MY3jR.AAnYcst messagesMediatorFactory;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public boolean preLoadMTCalled;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.prefetch.MY3jR channelAndMessagePrefetchUseCase;

    /* JADX INFO: renamed from: qOG2riO, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.ItX6BnZf channelStateFlow;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public p672w2.U080F mChannel;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 paymentJob;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public boolean isOnBoardingEventFired;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public String payButtonClickSource;

    /* JADX INFO: renamed from: rpQQ1bZ, reason: from kotlin metadata */
    public boolean canAnimate;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final p097d3.LNd998w preloadMtAnalytics;

    /* JADX INFO: renamed from: t6vEnjR, reason: from kotlin metadata */
    public boolean isDeactivated;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public boolean isScrollIdSet;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public boolean isScreenLoadEventFired;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.messaging.LNd998w localTransferMessageUseCase;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public boolean isLastMessageBySelf;

    /* JADX INFO: renamed from: v5dmPkk, reason: from kotlin metadata */
    public List joinedMembersSBIDs;

    /* JADX INFO: renamed from: v89owQ, reason: from kotlin metadata */
    public final Lazy pssButtonState;

    /* JADX INFO: renamed from: vdTItb1, reason: from kotlin metadata */
    public MessageMapper mapper;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final MessageMapper.MY3jR mapperFactory;

    /* JADX INFO: renamed from: vuQglJb, reason: from kotlin metadata */
    public boolean isOnBoardingDismissed;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public boolean isEventFired;

    /* JADX INFO: renamed from: w8CBmK, reason: from kotlin metadata */
    public boolean showPSSButtonInBottomSheet;

    /* JADX INFO: renamed from: wF4dOnYr, reason: from kotlin metadata */
    public String selfUserId;

    /* JADX INFO: renamed from: x1WJE9FH, reason: from kotlin metadata */
    public androidx.paging.ECK8f pagingSource;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public final kotlinx.coroutines.flow.Qq2TyU2J chatState;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public String mChannelUrl;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final com.paytm.android.chat.managers.syncing.MY3jR syncmanager;

    /* JADX INFO: renamed from: xKNXp, reason: from kotlin metadata */
    public boolean isOnBoardingDismissedForcefully;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.moneytransfer.VVpVRy updateBankName;

    /* JADX INFO: renamed from: yTL1Gt, reason: from kotlin metadata */
    public final p217h2.N1vNRFSd blackListedVpaConfig;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final com.paytm.android.chat.managers.messaging.RFQ3AA8 chatMessagingService;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.RFQ3AA8 repository;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.MY3jR configStore;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AL02fFI extends SuspendLambda implements Function2 {
        final /* synthetic */ String $id$inlined;
        final /* synthetic */ String $source$inlined;
        final /* synthetic */ String $textOnCtaForPulse$inlined;
        final /* synthetic */ kotlinx.coroutines.flow.HicDZW $this_transform;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ VPCChat this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ String gmzPK;
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ VPCChat vo5p9AUA;
            public final /* synthetic */ String xINpNt2d;
            public final /* synthetic */ String zYD7SXW6;

            /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCChat$AL02fFI$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1049MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C1049MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, VPCChat vPCChat, String str, String str2, String str3) {
                this.vo5p9AUA = vPCChat;
                this.gmzPK = str;
                this.zYD7SXW6 = str2;
                this.xINpNt2d = str3;
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:46:0x0106  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x008d, code lost:
            
                if (r11.emit(r10, r0) == r1) goto L48;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x00ac, code lost:
            
                if (r11.emit(r10, r0) == r1) goto L48;
             */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x00d3, code lost:
            
                if (r11.emit(r10, r0) == r1) goto L48;
             */
            /* JADX WARN: Code restructure failed: missing block: B:47:0x0113, code lost:
            
                if (r10.emit(r11, r0) == r1) goto L48;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
                /*
                    Method dump skipped, instruction units count: 305
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.AL02fFI.MY3jR.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AL02fFI(kotlinx.coroutines.flow.HicDZW hicDZW, Continuation continuation, VPCChat vPCChat, String str, String str2, String str3) {
            super(2, continuation);
            this.$this_transform = hicDZW;
            this.this$0 = vPCChat;
            this.$id$inlined = str;
            this.$source$inlined = str2;
            this.$textOnCtaForPulse$inlined = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AL02fFI aL02fFI = new AL02fFI(this.$this_transform, continuation, this.this$0, this.$id$inlined, this.$source$inlined, this.$textOnCtaForPulse$inlined);
            aL02fFI.L$0 = obj;
            return aL02fFI;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.JQAVH jqavh = (kotlinx.coroutines.flow.JQAVH) this.L$0;
                kotlinx.coroutines.flow.HicDZW hicDZW = this.$this_transform;
                MY3jR mY3jR = new MY3jR(jqavh, this.this$0, this.$id$inlined, this.$source$inlined, this.$textOnCtaForPulse$inlined);
                this.label = 1;
                if (hicDZW.collect(mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((AL02fFI) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ANa7XE extends SuspendLambda implements Function2 {
        final /* synthetic */ String $messageId;
        final /* synthetic */ boolean $showAnim;
        int label;
        final /* synthetic */ VPCChat this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ANa7XE(String str, VPCChat vPCChat, boolean z10, Continuation<? super ANa7XE> continuation) {
            super(2, continuation);
            this.$messageId = str;
            this.this$0 = vPCChat;
            this.$showAnim = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new ANa7XE(this.$messageId, this.this$0, this.$showAnim, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Long longOrNull = StringsKt.toLongOrNull(this.$messageId);
                if (longOrNull != null) {
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.this$0.repository;
                    long jLongValue = longOrNull.longValue();
                    boolean z10 = this.$showAnim;
                    this.label = 1;
                    if (rfq3aa8.gOqrBax(jLongValue, z10, this) == coroutine_suspended) {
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
            return ((ANa7XE) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AXWzg4r(Continuation<? super AXWzg4r> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(androidx.paging.CWlPQz9u cWlPQz9u, List<? extends com.paytm.android.chat.viewmodels.LNd998w> list, Continuation<? super androidx.paging.CWlPQz9u> continuation) {
            AXWzg4r aXWzg4r = VPCChat.this.new AXWzg4r(continuation);
            aXWzg4r.L$0 = cWlPQz9u;
            aXWzg4r.L$1 = list;
            return aXWzg4r.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            androidx.paging.CWlPQz9u cWlPQz9uLyNDS = (androidx.paging.CWlPQz9u) this.L$0;
            List list = (List) this.L$1;
            VPCChat vPCChat = VPCChat.this;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                cWlPQz9uLyNDS = vPCChat.lyNDS(cWlPQz9uLyNDS, (com.paytm.android.chat.viewmodels.LNd998w) it2.next());
            }
            return cWlPQz9uLyNDS;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AfGFIA extends SuspendLambda implements Function2 {
        int label;

        public AfGFIA(Continuation<? super AfGFIA> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.W7Cnq5 invokeSuspend$lambda$2(String str, Y2.W7Cnq5 w7Cnq5) {
            return Y2.W7Cnq5.aXYSYCVY(w7Cnq5, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, new Y2.GU39Hcg(true, str), false, -1, 12287, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.W7Cnq5 invokeSuspend$lambda$3(Y2.W7Cnq5 w7Cnq5) {
            return Y2.W7Cnq5.aXYSYCVY(w7Cnq5, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, new Y2.GU39Hcg(false, ""), false, -1, 12287, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new AfGFIA(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<String> customTypes;
            List<String> regexList;
            G2.VI3TfJlk vI3TfJlkGbFHS2;
            String strEszJ2B0a;
            p701x2.LNd998w lNd998wOG3PNj;
            p701x2.LNd998w lNd998wOG3PNj2;
            G2.VI3TfJlk vI3TfJlkZDWsfFRp;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CollectAndIntentNoteConfig collectAndIntentNoteConfigGbFHS2 = VPCChat.this.configStore.gbFHS2();
            p672w2.U080F mChannel = VPCChat.this.getMChannel();
            String strFIz14cTt = mChannel != null ? mChannel.fIz14cTt() : null;
            p672w2.U080F mChannel2 = VPCChat.this.getMChannel();
            com.paytm.android.chat.bean.jsonbean.U080F u080fYRhi0ouT = (mChannel2 == null || (lNd998wOG3PNj2 = mChannel2.oG3PNj()) == null || (vI3TfJlkZDWsfFRp = x2.N1vNRFSd.MY3jR.zDWsfFRp(lNd998wOG3PNj2, null, 1, null)) == null) ? null : vI3TfJlkZDWsfFRp.yRhi0ouT();
            p672w2.U080F mChannel3 = VPCChat.this.getMChannel();
            String strDUI84 = mChannel3 != null ? com.paytm.android.chat.utils.U080F.dUI84(mChannel3, u080fYRhi0ouT) : null;
            p672w2.U080F mChannel4 = VPCChat.this.getMChannel();
            boolean zAXYSYCVY = (mChannel4 == null || (lNd998wOG3PNj = mChannel4.oG3PNj()) == null) ? false : x2.RFQ3AA8.MY3jR.aXYSYCVY(lNd998wOG3PNj, null, 1, null);
            if (collectAndIntentNoteConfigGbFHS2 == null || !collectAndIntentNoteConfigGbFHS2.getEnabled() || strDUI84 == null || VPCChat.this.iKLSkMU1() || zAXYSYCVY || !((customTypes = collectAndIntentNoteConfigGbFHS2.getCustomTypes()) == null || CollectionsKt.contains(customTypes, strFIz14cTt))) {
                return Unit.INSTANCE;
            }
            final String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(VPCChat.this.getChatCommunicator().zDWsfFRp(VPCChat.this.utility.getString(com.paytm.android.chat.LksRT6.chat_collect_and_intent_note_localisation_key)));
            if (strGA0EO == null) {
                strGA0EO = "";
            }
            if (Intrinsics.areEqual(strDUI84, "0")) {
                if (Intrinsics.areEqual(VPCChat.this.blackListedVpaConfig.getEnabled(), Boxing.boxBoolean(true)) && (regexList = VPCChat.this.blackListedVpaConfig.getRegexList()) != null) {
                    VPCChat vPCChat = VPCChat.this;
                    for (String str : regexList) {
                        p672w2.U080F mChannel5 = vPCChat.getMChannel();
                        if (mChannel5 != null && (vI3TfJlkGbFHS2 = mChannel5.gbFHS2()) != null && (strEszJ2B0a = vI3TfJlkGbFHS2.eszJ2B0a()) != null && new Regex(str).matches(strEszJ2B0a)) {
                            return Unit.INSTANCE;
                        }
                    }
                }
                VPCChat.this.dqdxF(strGA0EO);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AfGFIA) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AjKBk extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AjKBk(p672w2.U080F u080f, Continuation<? super AjKBk> continuation) {
            super(2, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new AjKBk(this.$channel, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:63:0x0114  */
        /* JADX WARN: Code duplicated, block: B:66:0x0126  */
        /* JADX WARN: Code duplicated, block: B:72:0x013d  */
        /* JADX WARN: Code duplicated, block: B:74:0x0145  */
        /* JADX WARN: Code duplicated, block: B:75:0x014a  */
        /* JADX WARN: Code duplicated, block: B:92:0x0138 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
        
            if (r14.emit(r5, r13) == r0) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0167, code lost:
        
            if (r14.pIeOLUO0(r1, r13) == r0) goto L79;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 399
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.AjKBk.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AjKBk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AliKj1I extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AliKj1I(Continuation<? super AliKj1I> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AliKj1I aliKj1I = new AliKj1I(continuation);
            aliKj1I.L$0 = obj;
            return aliKj1I;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            G2.VI3TfJlk vI3TfJlkGbFHS2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p672w2.U080F u080f = (p672w2.U080F) this.L$0;
            String strEszJ2B0a = null;
            boolean z10 = true;
            if (!StringsKt.equals("p2c::self_transfer", u080f != null ? u080f.fIz14cTt() : null, true)) {
                if (u080f != null && (vI3TfJlkGbFHS2 = u080f.gbFHS2()) != null) {
                    strEszJ2B0a = vI3TfJlkGbFHS2.eszJ2B0a();
                }
                if (strEszJ2B0a == null) {
                    z10 = false;
                }
            }
            return Boxing.boxBoolean(z10);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(p672w2.U080F u080f, Continuation<? super Boolean> continuation) {
            return ((AliKj1I) create(u080f, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class B7egvu extends SuspendLambda implements Function2 {
        final /* synthetic */ String $sbId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public B7egvu(String str, Continuation<? super B7egvu> continuation) {
            super(2, continuation);
            this.$sbId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new B7egvu(this.$sbId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCChat.this._chatState;
                com.paytm.android.chat.viewmodels.MY3jR.LNd998w lNd998w = new com.paytm.android.chat.viewmodels.MY3jR.LNd998w(this.$sbId);
                this.label = 1;
                if (aliKj1I.emit(lNd998w, this) == coroutine_suspended) {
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
            return ((B7egvu) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class BcXKTU extends SuspendLambda implements Function2 {
        int label;

        public BcXKTU(Continuation<? super BcXKTU> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new BcXKTU(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = VPCChat.this.modificationEvents;
                List listListOf = CollectionsKt.listOf(new com.paytm.android.chat.viewmodels.LNd998w.MY3jR());
                this.label = 1;
                if (itX6BnZf.emit(listListOf, this) == coroutine_suspended) {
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
            return ((BcXKTU) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class BgOcqi extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BgOcqi(p672w2.U080F u080f, Continuation<? super BgOcqi> continuation) {
            super(2, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            BgOcqi bgOcqi = VPCChat.this.new BgOcqi(this.$channel, continuation);
            bgOcqi.L$0 = obj;
            return bgOcqi;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    VPCChat vPCChat = VPCChat.this;
                    p672w2.U080F u080f = this.$channel;
                    Result.Companion companion = Result.INSTANCE;
                    p672w2.U080F mChannel = vPCChat.getMChannel();
                    if (mChannel != null) {
                        mChannel.yeAakhkZ(0);
                    }
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = vPCChat.repository;
                    List listListOf = CollectionsKt.listOf(u080f.myMyVU());
                    this.label = 1;
                    if (rfq3aa8.bJd1xA(listListOf, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((BgOcqi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ String $message;
        final /* synthetic */ com.paytm.android.chat.utils.UjGBKKw $snackBarVariant;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(String str, com.paytm.android.chat.utils.UjGBKKw ujGBKKw, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$message = str;
            this.$snackBarVariant = ujGBKKw;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new Bv3FS(this.$message, this.$snackBarVariant, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCChat.this._event;
                AAnYcst.MY3jR mY3jR = new AAnYcst.MY3jR(this.$message, this.$snackBarVariant);
                this.label = 1;
                if (aliKj1I.emit(mY3jR, this) == coroutine_suspended) {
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
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class CPitRVD extends SuspendLambda implements Function2 {
        int label;

        public CPitRVD(Continuation<? super CPitRVD> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new CPitRVD(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = VPCChat.this.modificationEvents;
                List listListOf = CollectionsKt.listOf(new com.paytm.android.chat.viewmodels.LNd998w.MY3jR());
                this.label = 1;
                if (itX6BnZf.emit(listListOf, this) == coroutine_suspended) {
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
            return ((CPitRVD) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class CWlPQz9u extends SuspendLambda implements Function2 {
        int label;

        public CWlPQz9u(Continuation<? super CWlPQz9u> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new CWlPQz9u(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCChat.this._event;
                AAnYcst.RFQ3AA8 rfq3aa8 = new AAnYcst.RFQ3AA8(VPCChat.this.isLastMessageBySelf, false, 2, null);
                this.label = 1;
                if (aliKj1I.emit(rfq3aa8, this) == coroutine_suspended) {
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
            return ((CWlPQz9u) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class CpUzy extends SuspendLambda implements Function2 {
        final /* synthetic */ String $id;
        final /* synthetic */ MessagePaymentStatus $status;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CpUzy(String str, MessagePaymentStatus messagePaymentStatus, Continuation<? super CpUzy> continuation) {
            super(2, continuation);
            this.$id = str;
            this.$status = messagePaymentStatus;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new CpUzy(this.$id, this.$status, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPCChat.this.getMessagePaymentStatus().put(this.$id, this.$status);
                kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = VPCChat.this.modificationEvents;
                List listListOf = CollectionsKt.listOf(new com.paytm.android.chat.viewmodels.LNd998w.RFQ3AA8(this.$id, this.$status));
                this.label = 1;
                if (itX6BnZf.emit(listListOf, this) == coroutine_suspended) {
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
            return ((CpUzy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Ctz0A extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Ctz0A(p672w2.U080F u080f, Continuation<? super Ctz0A> continuation) {
            super(2, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new Ctz0A(this.$channel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPCChat vPCChat = VPCChat.this;
                p672w2.U080F u080f = this.$channel;
                this.label = 1;
                if (vPCChat.ncaY0ovd(u080f, this) == coroutine_suspended) {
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
            return ((Ctz0A) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class CuakH3s9 extends SuspendLambda implements Function2 {
        int label;

        public CuakH3s9(Continuation<? super CuakH3s9> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new CuakH3s9(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            T2.MY3jR mY3jR = T2.MY3jR.eszJ2B0a;
            mY3jR.yxejkub();
            mY3jR.mTWLV();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((CuakH3s9) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class D4KLUvX extends SuspendLambda implements Function2 {
        int label;

        public D4KLUvX(Continuation<? super D4KLUvX> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.W7Cnq5 invokeSuspend$lambda$0(VPCChat vPCChat, Y2.W7Cnq5 w7Cnq5) {
            return Y2.W7Cnq5.aXYSYCVY(w7Cnq5, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, vPCChat.configStore.rE2D9ww(), null, null, false, -1, 15359, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new D4KLUvX(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VPCChat.this.configStore.pfHToxF();
            VPCChat.this.configStore.ax4dV();
            VPCChat.this.configStore.eTQUrp();
            VPCChat.this.configStore.osx7Pl0E();
            VPCChat.this.configStore.zlPyDfl();
            VPCChat.this.configStore.mK94T();
            final VPCChat vPCChat = VPCChat.this;
            vPCChat.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.IJQvNt
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VPCChat.D4KLUvX.invokeSuspend$lambda$0(vPCChat, (Y2.W7Cnq5) obj2);
                }
            });
            VPCChat.this.configStore.fk0tr();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((D4KLUvX) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Db8eU7XV extends SuspendLambda implements Function2 {
        final /* synthetic */ String $source;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Db8eU7XV(String str, Continuation<? super Db8eU7XV> continuation) {
            super(2, continuation);
            this.$source = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.W7Cnq5 invokeSuspend$lambda$0(VPCChat vPCChat, p672w2.U080F u080f, Y2.W7Cnq5 w7Cnq5) {
            return Y2.W7Cnq5.aXYSYCVY(w7Cnq5, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, vPCChat.quq9gmL(u080f), null, false, null, 0, null, null, false, -1, 16287, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new Db8eU7XV(this.$source, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00ae, code lost:
        
            if (r13.emit(r1, r12) == r0) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 228
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.Db8eU7XV.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Db8eU7XV) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class DrXCNOo9 extends SuspendLambda implements Function2 {
        final /* synthetic */ TxNotifyData $txNotifyRequest;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DrXCNOo9(TxNotifyData txNotifyData, Continuation<? super DrXCNOo9> continuation) {
            super(2, continuation);
            this.$txNotifyRequest = txNotifyData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new DrXCNOo9(this.$txNotifyRequest, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPCChat vPCChat = VPCChat.this;
                TxNotifyData txNotifyData = this.$txNotifyRequest;
                this.label = 1;
                if (vPCChat.fhDfH(txNotifyData, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ((Result) obj).getValue();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((DrXCNOo9) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ECK8f extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCChat njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCChat$ECK8f$AAnYcst$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1050AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ p672w2.U080F $channel;
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ VPCChat this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1050AAnYcst(VPCChat vPCChat, p672w2.U080F u080f, Continuation<? super C1050AAnYcst> continuation) {
                    super(2, continuation);
                    this.this$0 = vPCChat;
                    this.$channel = u080f;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C1050AAnYcst c1050AAnYcst = new C1050AAnYcst(this.this$0, this.$channel, continuation);
                    c1050AAnYcst.L$0 = obj;
                    return c1050AAnYcst;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW hicDZW, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW> continuation) {
                    return ((C1050AAnYcst) create(hicDZW, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    com.paytm.android.chat.data.models.messages.HicDZW hicDZW = (com.paytm.android.chat.data.models.messages.HicDZW) this.L$0;
                    VPCChat vPCChat = this.this$0;
                    p672w2.U080F u080f = this.$channel;
                    this.label = 1;
                    Object objXKNXp = vPCChat.xKNXp(hicDZW, u080f, this);
                    return objXKNXp == coroutine_suspended ? coroutine_suspended : objXKNXp;
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public MY3jR(Continuation<? super MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return AAnYcst.this.emit(null, this);
                }
            }

            public AAnYcst(VPCChat vPCChat) {
                this.njNibPNp = vPCChat;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Y2.W7Cnq5 osx7Pl0E(Y2.W7Cnq5 it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -4194305, 16383, null);
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
            public final Object emit(String str, Continuation continuation) {
                MY3jR mY3jR;
                p672w2.U080F mChannel;
                Object objEszJ2B0a;
                p672w2.U080F u080f;
                if (continuation instanceof MY3jR) {
                    mY3jR = (MY3jR) continuation;
                    int i10 = mY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        mY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        mY3jR = new MY3jR(continuation);
                    }
                } else {
                    mY3jR = new MY3jR(continuation);
                }
                Object obj = mY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = mY3jR.label;
                if (i11 != 0) {
                    if (i11 == 1) {
                        p672w2.U080F u080f2 = (p672w2.U080F) mY3jR.L$0;
                        ResultKt.throwOnFailure(obj);
                        objEszJ2B0a = obj;
                        mChannel = u080f2;
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        u080f = (p672w2.U080F) mY3jR.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    this.njNibPNp.yhZm6(u080f);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                mChannel = this.njNibPNp.getMChannel();
                if (mChannel != null && !this.njNibPNp.daakRolloutUseCase.eszJ2B0a(mChannel.fIz14cTt())) {
                    mChannel.myMyVU();
                    com.paytm.android.chat.managers.messaging.RFQ3AA8 rfq3aa8 = this.njNibPNp.chatMessagingService;
                    mY3jR.L$0 = mChannel;
                    mY3jR.label = 1;
                    objEszJ2B0a = rfq3aa8.eszJ2B0a(mChannel, mY3jR);
                    if (objEszJ2B0a != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
                Pair pair = (Pair) objEszJ2B0a;
                boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                List list = (List) pair.component2();
                this.njNibPNp.hasFetchedMessagesFromSendbird = zBooleanValue;
                if (!list.isEmpty()) {
                    this.njNibPNp.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.Db8eU7XV
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return VPCChat.ECK8f.AAnYcst.osx7Pl0E((Y2.W7Cnq5) obj2);
                        }
                    });
                    androidx.paging.CWlPQz9u cWlPQz9uZDWsfFRp = androidx.paging.Kuh1mAB7.zDWsfFRp(this.njNibPNp.kTQyJgB(androidx.paging.CWlPQz9u.ivfTYNl.aXYSYCVY(list)), new C1050AAnYcst(this.njNibPNp, mChannel, null));
                    kotlinx.coroutines.flow.AliKj1I aliKj1I = this.njNibPNp.messagesSharedFlow;
                    mY3jR.L$0 = mChannel;
                    mY3jR.label = 2;
                    if (aliKj1I.emit(cWlPQz9uZDWsfFRp, mY3jR) != coroutine_suspended) {
                        u080f = mChannel;
                        this.njNibPNp.yhZm6(u080f);
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.L$0 = th2;
                return mY3jR.invokeSuspend(Unit.INSTANCE);
            }
        }

        public ECK8f(Continuation<? super ECK8f> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new ECK8f(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(VPCChat.this.syncmanager.qLLw0g(), new MY3jR(null));
                AAnYcst aAnYcst = new AAnYcst(VPCChat.this);
                this.label = 1;
                if (hicDZWDUI84.collect(aAnYcst, this) == coroutine_suspended) {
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
            return ((ECK8f) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class EY5bX extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        final /* synthetic */ p217h2.MY3jR $mLaunchParams;
        final /* synthetic */ Y2.Gyx10a.AAnYcst $state;
        Object L$0;
        int label;
        final /* synthetic */ VPCChat this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EY5bX(Y2.Gyx10a.AAnYcst aAnYcst, VPCChat vPCChat, p672w2.U080F u080f, p217h2.MY3jR mY3jR, Continuation<? super EY5bX> continuation) {
            super(2, continuation);
            this.$state = aAnYcst;
            this.this$0 = vPCChat;
            this.$channel = u080f;
            this.$mLaunchParams = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new EY5bX(this.$state, this.this$0, this.$channel, this.$mLaunchParams, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0079  */
        /* JADX WARN: Code duplicated, block: B:30:0x0099  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ReceiverUserState receiverUserStateRjljd6i;
            EY5bX eY5bX;
            com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8;
            ReceiverUserState receiverUserState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                receiverUserStateRjljd6i = this.$state.rjljd6i();
                if (receiverUserStateRjljd6i != null) {
                    this.this$0.gTWZq6s(this.$state.rjljd6i() == ReceiverUserState.WALLET);
                    if (this.$state.rjljd6i() == ReceiverUserState.USER_NOT_SEEDED_ON_MAPPER) {
                        this.this$0.vdTItb1();
                    }
                    com.paytm.android.chat.usecase.onboarding.MY3jR mY3jRQLTwSRg = this.this$0.qLTwSRg();
                    p672w2.U080F u080f = this.$channel;
                    p217h2.MY3jR mY3jR = this.$mLaunchParams;
                    ReceiverUserState receiverUserStateRjljd6i2 = this.$state.rjljd6i();
                    com.paytm.android.chat.utils.GMtmhHQ gMtmhHQKEFka3 = this.this$0.kEFka3();
                    this.L$0 = receiverUserStateRjljd6i;
                    this.label = 1;
                    eY5bX = this;
                    Object objAXYSYCVY = mY3jRQLTwSRg.aXYSYCVY(u080f, mY3jR, receiverUserStateRjljd6i2, gMtmhHQKEFka3, "PreLoadState.LoadingCompleted", eY5bX);
                    if (objAXYSYCVY == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    receiverUserState = receiverUserStateRjljd6i;
                    obj = objAXYSYCVY;
                } else {
                    eY5bX = this;
                    rfq3aa8 = null;
                }
                if (rfq3aa8 != null) {
                    eY5bX.this$0.showingInvite = eY5bX.$state.rjljd6i() != ReceiverUserState.DORMANT || eY5bX.$state.rjljd6i() == ReceiverUserState.INVITE || eY5bX.$state.rjljd6i() == ReceiverUserState.USER_NOT_SEEDED_ON_MAPPER;
                    VPCChat.hbAvDA5(eY5bX.this$0, rfq3aa8, false, false, 4, null);
                    if (receiverUserStateRjljd6i != null) {
                        eY5bX.this$0.sTQ00MK(eY5bX.$mLaunchParams, eY5bX.$channel, receiverUserStateRjljd6i);
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            receiverUserState = (ReceiverUserState) this.L$0;
            ResultKt.throwOnFailure(obj);
            eY5bX = this;
            rfq3aa8 = (com.paytm.android.chat.usecase.onboarding.RFQ3AA8) obj;
            receiverUserStateRjljd6i = receiverUserState;
            if (rfq3aa8 != null) {
                eY5bX.this$0.showingInvite = eY5bX.$state.rjljd6i() != ReceiverUserState.DORMANT || eY5bX.$state.rjljd6i() == ReceiverUserState.INVITE || eY5bX.$state.rjljd6i() == ReceiverUserState.USER_NOT_SEEDED_ON_MAPPER;
                VPCChat.hbAvDA5(eY5bX.this$0, rfq3aa8, false, false, 4, null);
                if (receiverUserStateRjljd6i != null) {
                    eY5bX.this$0.sTQ00MK(eY5bX.$mLaunchParams, eY5bX.$channel, receiverUserStateRjljd6i);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((EY5bX) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class FjjWA4N extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public FjjWA4N(Continuation<? super FjjWA4N> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPCChat.this.pnM8H(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class FsJiNjAN extends SuspendLambda implements Function2 {
        final /* synthetic */ List<com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst> $messages;
        Object L$0;
        int label;
        final /* synthetic */ VPCChat this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FsJiNjAN(List<com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst> list, VPCChat vPCChat, Continuation<? super FsJiNjAN> continuation) {
            super(2, continuation);
            this.$messages = list;
            this.this$0 = vPCChat;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new FsJiNjAN(this.$messages, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Iterator<com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst> it2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                it2 = this.$messages.iterator();
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = (Iterator) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            while (it2.hasNext()) {
                com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst next = it2.next();
                Long longOrNull = StringsKt.toLongOrNull(next.zDWsfFRp().zPJpxWz());
                String strOsx7Pl0E = next.zDWsfFRp().osx7Pl0E();
                boolean zRjljd6i = next.zDWsfFRp().rjljd6i();
                if (longOrNull != null && strOsx7Pl0E != null && !StringsKt.isBlank(strOsx7Pl0E) && !zRjljd6i) {
                    R2.N1vNRFSd.uTIfLNK0(this.this$0.analyticsManager, "engage-message", R2.W7Cnq5.MESSAGE_VIEWED, new String[]{strOsx7Pl0E, R2.N1vNRFSd.osx7Pl0E(this.this$0.analyticsManager, this.this$0.getMChannel(), null, 2, null)}, new String[]{"compose-mlp"}, null, 16, null);
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = this.this$0.repository;
                    long jLongValue = longOrNull.longValue();
                    this.L$0 = it2;
                    this.label = 1;
                    if (rfq3aa8.dhljW(jLongValue, true, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((FsJiNjAN) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class FtRxP0tp extends SuspendLambda implements Function2 {
        final /* synthetic */ com.paytm.android.chat.bean.jsonbean.MY3jR $blockData;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FtRxP0tp(com.paytm.android.chat.bean.jsonbean.MY3jR mY3jR, Continuation<? super FtRxP0tp> continuation) {
            super(2, continuation);
            this.$blockData = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            FtRxP0tp ftRxP0tp = VPCChat.this.new FtRxP0tp(this.$blockData, continuation);
            ftRxP0tp.L$0 = obj;
            return ftRxP0tp;
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
        
            if (r1.pIeOLUO0(r7, r6) == r0) goto L30;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L28
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L12
                goto L72
            L12:
                r7 = move-exception
                goto L78
            L14:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1c:
                java.lang.Object r1 = r6.L$1
                com.paytm.android.chat.bean.jsonbean.MY3jR r1 = (com.paytm.android.chat.bean.jsonbean.MY3jR) r1
                java.lang.Object r3 = r6.L$0
                com.paytm.android.chat.viewmodels.VPCChat r3 = (com.paytm.android.chat.viewmodels.VPCChat) r3
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L12
                goto L56
            L28:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.L$0
                kotlinx.coroutines.QLaNltKD r7 = (kotlinx.coroutines.QLaNltKD) r7
                com.paytm.android.chat.viewmodels.VPCChat r7 = com.paytm.android.chat.viewmodels.VPCChat.this
                w2.U080F r7 = r7.getMChannel()
                if (r7 == 0) goto L81
                java.lang.String r7 = r7.myMyVU()
                if (r7 == 0) goto L81
                com.paytm.android.chat.viewmodels.VPCChat r1 = com.paytm.android.chat.viewmodels.VPCChat.this
                com.paytm.android.chat.bean.jsonbean.MY3jR r4 = r6.$blockData
                kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L12
                com.paytm.android.chat.data.repository.RFQ3AA8 r5 = com.paytm.android.chat.viewmodels.VPCChat.ewis9(r1)     // Catch: java.lang.Throwable -> L12
                r6.L$0 = r1     // Catch: java.lang.Throwable -> L12
                r6.L$1 = r4     // Catch: java.lang.Throwable -> L12
                r6.label = r3     // Catch: java.lang.Throwable -> L12
                java.lang.Object r7 = r5.ivfTYNl(r7, r6)     // Catch: java.lang.Throwable -> L12
                if (r7 != r0) goto L54
                goto L71
            L54:
                r3 = r1
                r1 = r4
            L56:
                w2.U080F r7 = (p672w2.U080F) r7     // Catch: java.lang.Throwable -> L12
                r4 = 0
                if (r7 == 0) goto L74
                if (r1 == 0) goto L61
                com.paytm.android.chat.viewmodels.VPCChat.vX83xAS8(r3, r7, r1)     // Catch: java.lang.Throwable -> L12
                goto L72
            L61:
                com.paytm.android.chat.data.repository.RFQ3AA8 r1 = com.paytm.android.chat.viewmodels.VPCChat.ewis9(r3)     // Catch: java.lang.Throwable -> L12
                r6.L$0 = r4     // Catch: java.lang.Throwable -> L12
                r6.L$1 = r4     // Catch: java.lang.Throwable -> L12
                r6.label = r2     // Catch: java.lang.Throwable -> L12
                java.lang.Object r7 = r1.pIeOLUO0(r7, r6)     // Catch: java.lang.Throwable -> L12
                if (r7 != r0) goto L72
            L71:
                return r0
            L72:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L12
            L74:
                kotlin.Result.m429constructorimpl(r4)     // Catch: java.lang.Throwable -> L12
                goto L81
            L78:
                kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
                java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)
                kotlin.Result.m429constructorimpl(r7)
            L81:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.FtRxP0tp.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((FtRxP0tp) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GMtmhHQ extends SuspendLambda implements Function2 {
        final /* synthetic */ DownloadManager $dm;
        final /* synthetic */ boolean $downloadIfNeeded;
        final /* synthetic */ List<com.paytm.android.chat.data.models.messages.VI3TfJlk> $messages;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        final /* synthetic */ VPCChat this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCChat njNibPNp;

            public AAnYcst(VPCChat vPCChat) {
                this.njNibPNp = vPCChat;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(p759z2.MY3jR mY3jR, Continuation continuation) {
                Object objJac3rpKK = this.njNibPNp.jac3rpKK(mY3jR, continuation);
                return objJac3rpKK == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objJac3rpKK : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.L$0 = th2;
                return mY3jR.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GMtmhHQ(List<com.paytm.android.chat.data.models.messages.VI3TfJlk> list, VPCChat vPCChat, boolean z10, DownloadManager downloadManager, Continuation<? super GMtmhHQ> continuation) {
            super(2, continuation);
            this.$messages = list;
            this.this$0 = vPCChat;
            this.$downloadIfNeeded = z10;
            this.$dm = downloadManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new GMtmhHQ(this.$messages, this.this$0, this.$downloadIfNeeded, this.$dm, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VPCChat vPCChat;
            DownloadManager downloadManager;
            Iterator it2;
            boolean z10;
            com.paytm.android.chat.utils.AXWzg4r.MY3jR mY3jR;
            com.paytm.android.chat.utils.AXWzg4r.MY3jR mY3jR2;
            com.paytm.android.chat.utils.AXWzg4r aXWzg4r;
            kotlinx.coroutines.flow.HicDZW hicDZWDUI84;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<com.paytm.android.chat.data.models.messages.VI3TfJlk> list = this.$messages;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        com.paytm.android.chat.data.models.messages.VI3TfJlk vI3TfJlk = (com.paytm.android.chat.data.models.messages.VI3TfJlk) obj2;
                        String strELbhX59K = vI3TfJlk.eLbhX59K();
                        if (strELbhX59K != null && !StringsKt.isBlank(strELbhX59K) && vI3TfJlk.zDWsfFRp() == null) {
                            arrayList.add(obj2);
                        }
                    }
                    boolean z11 = this.$downloadIfNeeded;
                    DownloadManager downloadManager2 = this.$dm;
                    vPCChat = this.this$0;
                    downloadManager = downloadManager2;
                    it2 = arrayList.iterator();
                    z10 = z11;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    z10 = this.Z$0;
                    it2 = (Iterator) this.L$2;
                    vPCChat = (VPCChat) this.L$1;
                    downloadManager = (DownloadManager) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                loop0: while (true) {
                    VPCChat vPCChat2 = vPCChat;
                    while (true) {
                        if (!it2.hasNext()) {
                            this.this$0.downloadQueue.size();
                            break loop0;
                        }
                        com.paytm.android.chat.data.models.messages.VI3TfJlk vI3TfJlk2 = (com.paytm.android.chat.data.models.messages.VI3TfJlk) it2.next();
                        if (z10 || vI3TfJlk2.aXYSYCVY() != null) {
                            String strEszJ2B0a = vI3TfJlk2.eszJ2B0a();
                            int iHashCode = strEszJ2B0a.hashCode();
                            if (iHashCode != 2189724) {
                                if (iHashCode != 63613878) {
                                    if (iHashCode == 70760763 && strEszJ2B0a.equals(SFConstants.IMAGE)) {
                                        mY3jR = com.paytm.android.chat.utils.AXWzg4r.MY3jR.IMAGE;
                                        mY3jR2 = mY3jR;
                                    } else {
                                        mY3jR2 = null;
                                    }
                                } else if (strEszJ2B0a.equals("Audio")) {
                                    mY3jR = com.paytm.android.chat.utils.AXWzg4r.MY3jR.AUDIO;
                                    mY3jR2 = mY3jR;
                                } else {
                                    mY3jR2 = null;
                                }
                            } else if (strEszJ2B0a.equals("File")) {
                                mY3jR = com.paytm.android.chat.utils.AXWzg4r.MY3jR.FILE;
                                mY3jR2 = mY3jR;
                            } else {
                                mY3jR2 = null;
                            }
                            if (mY3jR2 != null) {
                                aXWzg4r = new com.paytm.android.chat.utils.AXWzg4r(downloadManager, vI3TfJlk2.ivfTYNl(), vI3TfJlk2.eLbhX59K(), String.valueOf(com.paytm.android.chat.utils.SFMiYa.eszJ2B0a()), mY3jR2);
                                Long lAXYSYCVY = vI3TfJlk2.aXYSYCVY();
                                hicDZWDUI84 = lAXYSYCVY != null ? aXWzg4r.dUI84(lAXYSYCVY.longValue()) : z10 ? aXWzg4r.eLbhX59K() : null;
                                if (hicDZWDUI84 == null || !vPCChat2.downloadQueue.add(aXWzg4r)) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    aXWzg4r.ivfTYNl();
                    kotlinx.coroutines.flow.HicDZW hicDZWDUI85 = kotlinx.coroutines.flow.Lx1jI.dUI84(hicDZWDUI84, new MY3jR(null));
                    AAnYcst aAnYcst = new AAnYcst(vPCChat2);
                    this.L$0 = downloadManager;
                    this.L$1 = vPCChat2;
                    this.L$2 = it2;
                    this.Z$0 = z10;
                    this.label = 1;
                    if (hicDZWDUI85.collect(aAnYcst, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    vPCChat = vPCChat2;
                }
            } catch (Throwable unused) {
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((GMtmhHQ) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCChat njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCChat$GU39Hcg$AAnYcst$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1051AAnYcst extends SuspendLambda implements Function2 {
                final /* synthetic */ p672w2.U080F $channel;
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ VPCChat this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C1051AAnYcst(VPCChat vPCChat, p672w2.U080F u080f, Continuation<? super C1051AAnYcst> continuation) {
                    super(2, continuation);
                    this.this$0 = vPCChat;
                    this.$channel = u080f;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C1051AAnYcst c1051AAnYcst = new C1051AAnYcst(this.this$0, this.$channel, continuation);
                    c1051AAnYcst.L$0 = obj;
                    return c1051AAnYcst;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW hicDZW, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW> continuation) {
                    return ((C1051AAnYcst) create(hicDZW, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    com.paytm.android.chat.data.models.messages.HicDZW hicDZW = (com.paytm.android.chat.data.models.messages.HicDZW) this.L$0;
                    VPCChat vPCChat = this.this$0;
                    p672w2.U080F u080f = this.$channel;
                    this.label = 1;
                    Object objXKNXp = vPCChat.xKNXp(hicDZW, u080f, this);
                    return objXKNXp == coroutine_suspended ? coroutine_suspended : objXKNXp;
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends ContinuationImpl {
                Object L$0;
                boolean Z$0;
                int label;
                /* synthetic */ Object result;

                public MY3jR(Continuation<? super MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return AAnYcst.this.emit(null, this);
                }
            }

            public AAnYcst(VPCChat vPCChat) {
                this.njNibPNp = vPCChat;
            }

            public static final Y2.W7Cnq5 osx7Pl0E(Y2.W7Cnq5 it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -4194305, 16383, null);
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
            public final Object emit(com.paytm.android.chat.managers.connectivity.SFMiYa sFMiYa, Continuation continuation) {
                MY3jR mY3jR;
                p672w2.U080F mChannel;
                boolean zBooleanValue;
                boolean z10;
                if (continuation instanceof MY3jR) {
                    mY3jR = (MY3jR) continuation;
                    int i10 = mY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        mY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        mY3jR = new MY3jR(continuation);
                    }
                } else {
                    mY3jR = new MY3jR(continuation);
                }
                Object objEszJ2B0a = mY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = mY3jR.label;
                if (i11 != 0) {
                    if (i11 == 1) {
                        mChannel = (p672w2.U080F) mY3jR.L$0;
                        ResultKt.throwOnFailure(objEszJ2B0a);
                    } else {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z10 = mY3jR.Z$0;
                        ResultKt.throwOnFailure(objEszJ2B0a);
                    }
                    zBooleanValue = z10;
                    this.njNibPNp.hasFetchedMessagesFromSendbird = zBooleanValue;
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(objEszJ2B0a);
                if (sFMiYa instanceof com.paytm.android.chat.managers.connectivity.SFMiYa.AAnYcst) {
                    this.njNibPNp.uvpAZ(null);
                    mChannel = this.njNibPNp.getMChannel();
                    if (mChannel != null && !this.njNibPNp.daakRolloutUseCase.eszJ2B0a(mChannel.fIz14cTt())) {
                        mChannel.myMyVU();
                        com.paytm.android.chat.managers.messaging.RFQ3AA8 rfq3aa8 = this.njNibPNp.chatMessagingService;
                        mY3jR.L$0 = mChannel;
                        mY3jR.label = 1;
                        objEszJ2B0a = rfq3aa8.eszJ2B0a(mChannel, mY3jR);
                        if (objEszJ2B0a != coroutine_suspended) {
                        }
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
                Pair pair = (Pair) objEszJ2B0a;
                zBooleanValue = ((Boolean) pair.component1()).booleanValue();
                List list = (List) pair.component2();
                if (!list.isEmpty()) {
                    this.njNibPNp.yhZm6(mChannel);
                    this.njNibPNp.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.ECK8f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VPCChat.GU39Hcg.AAnYcst.osx7Pl0E((Y2.W7Cnq5) obj);
                        }
                    });
                    androidx.paging.CWlPQz9u cWlPQz9uZDWsfFRp = androidx.paging.Kuh1mAB7.zDWsfFRp(this.njNibPNp.kTQyJgB(androidx.paging.CWlPQz9u.ivfTYNl.aXYSYCVY(list)), new C1051AAnYcst(this.njNibPNp, mChannel, null));
                    kotlinx.coroutines.flow.AliKj1I aliKj1I = this.njNibPNp.messagesSharedFlow;
                    mY3jR.L$0 = null;
                    mY3jR.Z$0 = zBooleanValue;
                    mY3jR.label = 2;
                    if (aliKj1I.emit(cWlPQz9uZDWsfFRp, mY3jR) != coroutine_suspended) {
                        z10 = zBooleanValue;
                        zBooleanValue = z10;
                    }
                    return coroutine_suspended;
                }
                this.njNibPNp.hasFetchedMessagesFromSendbird = zBooleanValue;
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.L$0 = th2;
                return mY3jR.invokeSuspend(Unit.INSTANCE);
            }
        }

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(VPCChat.this.nexusManager.ivfTYNl(), new MY3jR(null));
                AAnYcst aAnYcst = new AAnYcst(VPCChat.this);
                this.label = 1;
                if (hicDZWDUI84.collect(aAnYcst, this) == coroutine_suspended) {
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
    public static final class Gyx10a extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public Gyx10a(Continuation<? super Gyx10a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Gyx10a gyx10a = new Gyx10a(continuation);
            gyx10a.L$0 = obj;
            return gyx10a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst, Continuation<? super Boolean> continuation) {
            return ((Gyx10a) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(!(((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.L$0).zDWsfFRp() instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.JmXmcSi));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class H8UuVVi extends SuspendLambda implements Function3 {
        final /* synthetic */ p672w2.U080F $channel;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public H8UuVVi(p672w2.U080F u080f, Continuation<? super H8UuVVi> continuation) {
            super(3, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst, com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst2, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst> continuation) {
            H8UuVVi h8UuVVi = VPCChat.this.new H8UuVVi(this.$channel, continuation);
            h8UuVVi.L$0 = aAnYcst;
            h8UuVVi.L$1 = aAnYcst2;
            return h8UuVVi.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return VPCChat.this.gW1Jxr(this.$channel, (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.L$0, (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.L$1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HUwff extends SuspendLambda implements Function2 {
        final /* synthetic */ String $it;
        int label;
        final /* synthetic */ VPCChat this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HUwff(String str, VPCChat vPCChat, Continuation<? super HUwff> continuation) {
            super(2, continuation);
            this.$it = str;
            this.this$0 = vPCChat;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new HUwff(this.$it, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String file = new URL(this.$it).getFile();
            Intrinsics.checkNotNullExpressionValue(file, "getFile(...)");
            String strSubstringBeforeLast$default = StringsKt.substringBeforeLast$default(StringsKt.substringAfterLast$default(file, "/", (String) null, 2, (Object) null), ".", (String) null, 2, (Object) null);
            com.paytm.android.chat.managers.file.MY3jR mY3jR = this.this$0.fileCacheManager;
            String str = this.$it;
            this.label = 1;
            Object objUYRSwDm = mY3jR.uYRSwDm(strSubstringBeforeLast$default, str, this);
            return objUYRSwDm == coroutine_suspended ? coroutine_suspended : objUYRSwDm;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Uri> continuation) {
            return ((HUwff) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ com.paytm.android.chat.viewmodels.LNd998w $event;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ VPCChat this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(com.paytm.android.chat.viewmodels.LNd998w lNd998w, VPCChat vPCChat, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$event = lNd998w;
            this.this$0 = vPCChat;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = new HicDZW(this.$event, this.this$0, continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW hicDZW, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW> continuation) {
            return ((HicDZW) create(hicDZW, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objZDWsfFRp;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.models.messages.HicDZW hicDZW = (com.paytm.android.chat.data.models.messages.HicDZW) this.L$0;
                com.paytm.android.chat.viewmodels.LNd998w lNd998w = this.$event;
                if (lNd998w instanceof com.paytm.android.chat.viewmodels.LNd998w.RFQ3AA8) {
                    if (!(hicDZW instanceof com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst)) {
                        return hicDZW;
                    }
                    com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZW;
                    if (!Intrinsics.areEqual(aAnYcst.zDWsfFRp().zPJpxWz().toString(), ((com.paytm.android.chat.viewmodels.LNd998w.RFQ3AA8) this.$event).eszJ2B0a())) {
                        return hicDZW;
                    }
                    com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5ZDWsfFRp = aAnYcst.zDWsfFRp();
                    if (w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS) {
                        return com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst.eLbhX59K(aAnYcst, com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS.q1ORKN((com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS) aAnYcst.zDWsfFRp(), null, null, false, null, 0L, null, null, 0, null, null, null, null, 0, false, null, null, false, null, null, false, null, ((com.paytm.android.chat.viewmodels.LNd998w.RFQ3AA8) this.$event).aXYSYCVY(), null, false, null, null, null, null, null, null, null, null, null, null, false, false, null, false, false, 0L, null, false, null, false, false, -2097153, 8191, null), null, 2, null);
                    }
                    return w7Cnq5ZDWsfFRp instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.Gyx10a ? com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst.eLbhX59K(aAnYcst, com.paytm.android.chat.data.models.messages.W7Cnq5.Gyx10a.q1ORKN((com.paytm.android.chat.data.models.messages.W7Cnq5.Gyx10a) aAnYcst.zDWsfFRp(), null, null, null, null, ((com.paytm.android.chat.viewmodels.LNd998w.RFQ3AA8) this.$event).aXYSYCVY(), null, null, 0L, 0L, null, false, null, null, null, false, null, null, null, null, null, null, null, null, false, false, 0.0d, 0, false, null, null, null, false, -17, null), null, 2, null) : aAnYcst;
                }
                if (lNd998w instanceof com.paytm.android.chat.viewmodels.LNd998w.MY3jR) {
                    if (!(hicDZW instanceof com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst)) {
                        return hicDZW;
                    }
                    com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst2 = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZW;
                    if (aAnYcst2.zDWsfFRp() instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS) {
                        return com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst.eLbhX59K(aAnYcst2, com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS.q1ORKN((com.paytm.android.chat.data.models.messages.W7Cnq5.Bv3FS) aAnYcst2.zDWsfFRp(), null, null, false, null, 0L, null, null, 0, null, null, null, null, 0, false, null, null, false, null, null, false, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, false, null, false, false, 0L, null, false, null, false, false, -1, 8095, null), null, 2, null);
                    }
                    return aAnYcst2.zDWsfFRp() instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI ? com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst.eLbhX59K(aAnYcst2, com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI.q1ORKN((com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI) aAnYcst2.zDWsfFRp(), null, null, false, null, 0L, null, null, 0, null, null, null, null, 0, false, null, null, false, null, null, false, null, null, null, false, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, 0L, null, false, null, null, null, false, -1, 65487, null), null, 2, null) : aAnYcst2;
                }
                if (!(lNd998w instanceof com.paytm.android.chat.viewmodels.LNd998w.AAnYcst)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!Intrinsics.areEqual(((com.paytm.android.chat.viewmodels.LNd998w.AAnYcst) lNd998w).eszJ2B0a().eszJ2B0a(), "ACTIVE") || !(hicDZW instanceof com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst)) {
                    return hicDZW;
                }
                com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst3 = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZW;
                if (!(aAnYcst3.zDWsfFRp() instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd) || !Intrinsics.areEqual(((com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd) aAnYcst3.zDWsfFRp()).zPJpxWz(), "runtime_mapper_widget_id")) {
                    return hicDZW;
                }
                com.paytm.android.chat.usecase.N1vNRFSd n1vNRFSd = this.this$0.mapperSeedingUsecase;
                p672w2.U080F mChannel = this.this$0.getMChannel();
                String strFIz14cTt = mChannel != null ? mChannel.fIz14cTt() : null;
                com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd2 = (com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd) aAnYcst3.zDWsfFRp();
                this.label = 1;
                objZDWsfFRp = n1vNRFSd.zDWsfFRp(strFIz14cTt, n1vNRFSd2, this);
                if (objZDWsfFRp == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objZDWsfFRp = obj;
            }
            return (com.paytm.android.chat.data.models.messages.HicDZW) objZDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class I1KGSb0S extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public I1KGSb0S(Continuation<? super I1KGSb0S> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst, com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst2, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW> continuation) {
            I1KGSb0S i1KGSb0S = VPCChat.this.new I1KGSb0S(continuation);
            i1KGSb0S.L$0 = aAnYcst;
            i1KGSb0S.L$1 = aAnYcst2;
            return i1KGSb0S.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.L$0;
            com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst2 = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.L$1;
            if ((aAnYcst != null ? aAnYcst.zDWsfFRp() : null) instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.JmXmcSi) {
                return null;
            }
            if ((aAnYcst2 != null ? aAnYcst2.zDWsfFRp() : null) instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.JmXmcSi) {
                return null;
            }
            if (aAnYcst2 == null && aAnYcst != null) {
                String strUTIfLNK0 = VPCChat.this.utility.uTIfLNK0(aAnYcst.zDWsfFRp().eszJ2B0a());
                return new com.paytm.android.chat.data.models.messages.HicDZW.MY3jR(strUTIfLNK0, strUTIfLNK0 + "_" + aAnYcst.aXYSYCVY());
            }
            if (aAnYcst2 == null || aAnYcst == null || com.paytm.android.chat.utils.NUIvmoc.q1ORKN(aAnYcst2.zDWsfFRp().eszJ2B0a(), aAnYcst.zDWsfFRp().eszJ2B0a())) {
                return null;
            }
            String strUTIfLNK1 = VPCChat.this.utility.uTIfLNK0(aAnYcst.zDWsfFRp().eszJ2B0a());
            return new com.paytm.android.chat.data.models.messages.HicDZW.MY3jR(strUTIfLNK1, strUTIfLNK1 + "_" + aAnYcst.aXYSYCVY());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class IJQvNt extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ p672w2.U080F $channel;
            final /* synthetic */ com.paytm.android.chat.usecase.prefetch.AAnYcst.MY3jR $it;
            int label;
            final /* synthetic */ VPCChat this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(VPCChat vPCChat, com.paytm.android.chat.usecase.prefetch.AAnYcst.MY3jR mY3jR, p672w2.U080F u080f, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = vPCChat;
                this.$it = mY3jR;
                this.$channel = u080f;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.this$0, this.$it, this.$channel, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!this.this$0.isChannelAlreadySet) {
                        VPCChat vPCChat = this.this$0;
                        com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR mY3jREszJ2B0a = ((com.paytm.android.chat.usecase.prefetch.AAnYcst.MY3jR.LNd998w) this.$it).eszJ2B0a();
                        this.label = 1;
                        if (vPCChat.pnM8H(mY3jREszJ2B0a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.lMYBjm1Z(this.$channel);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends SuspendLambda implements Function2 {
            final /* synthetic */ com.paytm.android.chat.usecase.prefetch.AAnYcst.MY3jR $it;
            int label;
            final /* synthetic */ VPCChat this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(VPCChat vPCChat, com.paytm.android.chat.usecase.prefetch.AAnYcst.MY3jR mY3jR, Continuation<? super LNd998w> continuation) {
                super(2, continuation);
                this.this$0 = vPCChat;
                this.$it = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new LNd998w(this.this$0, this.$it, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
            
                if (r6.emit(r1, r5) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r5.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L4e
                L12:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r0)
                    throw r6
                L1a:
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L2c
                L1e:
                    kotlin.ResultKt.throwOnFailure(r6)
                    r5.label = r3
                    r3 = 300(0x12c, double:1.48E-321)
                    java.lang.Object r6 = kotlinx.coroutines.VX4rr.aXYSYCVY(r3, r5)
                    if (r6 != r0) goto L2c
                    goto L4d
                L2c:
                    com.paytm.android.chat.viewmodels.VPCChat r6 = r5.this$0
                    kotlinx.coroutines.flow.AliKj1I r6 = com.paytm.android.chat.viewmodels.VPCChat.qIyFhFZs(r6)
                    com.paytm.android.chat.viewmodels.MY3jR$RFQ3AA8 r1 = new com.paytm.android.chat.viewmodels.MY3jR$RFQ3AA8
                    com.paytm.android.chat.usecase.prefetch.AAnYcst$MY3jR r3 = r5.$it
                    com.paytm.android.chat.usecase.prefetch.AAnYcst$MY3jR$MY3jR r3 = (com.paytm.android.chat.usecase.prefetch.AAnYcst.MY3jR.C1032MY3jR) r3
                    java.lang.Throwable r3 = r3.eszJ2B0a()
                    com.paytm.android.chat.viewmodels.VPCChat$MY3jR r3 = (com.paytm.android.chat.viewmodels.VPCChat.MY3jR) r3
                    com.paytm.android.chat.managers.channel.MY3jR$LNd998w r3 = r3.getFallBackNavigation()
                    r1.<init>(r3)
                    r5.label = r2
                    java.lang.Object r6 = r6.emit(r1, r5)
                    if (r6 != r0) goto L4e
                L4d:
                    return r0
                L4e:
                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.IJQvNt.LNd998w.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ com.paytm.android.chat.usecase.prefetch.AAnYcst.MY3jR $it;
            int label;
            final /* synthetic */ VPCChat this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCChat vPCChat, com.paytm.android.chat.usecase.prefetch.AAnYcst.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCChat;
                this.$it = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$it, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    VPCChat vPCChat = this.this$0;
                    com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR mY3jREszJ2B0a = ((com.paytm.android.chat.usecase.prefetch.AAnYcst.MY3jR.C1031AAnYcst) this.$it).eszJ2B0a();
                    this.label = 1;
                    if (vPCChat.pnM8H(mY3jREszJ2B0a, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            final /* synthetic */ p672w2.U080F $channel;
            final /* synthetic */ com.paytm.android.chat.usecase.prefetch.AAnYcst.MY3jR $it;
            int label;
            final /* synthetic */ VPCChat this$0;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ p672w2.U080F $channel;
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ VPCChat this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(VPCChat vPCChat, p672w2.U080F u080f, Continuation<? super MY3jR> continuation) {
                    super(2, continuation);
                    this.this$0 = vPCChat;
                    this.$channel = u080f;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    MY3jR mY3jR = new MY3jR(this.this$0, this.$channel, continuation);
                    mY3jR.L$0 = obj;
                    return mY3jR;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW hicDZW, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW> continuation) {
                    return ((MY3jR) create(hicDZW, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    com.paytm.android.chat.data.models.messages.HicDZW hicDZW = (com.paytm.android.chat.data.models.messages.HicDZW) this.L$0;
                    VPCChat vPCChat = this.this$0;
                    p672w2.U080F u080f = this.$channel;
                    this.label = 1;
                    Object objXKNXp = vPCChat.xKNXp(hicDZW, u080f, this);
                    return objXKNXp == coroutine_suspended ? coroutine_suspended : objXKNXp;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(VPCChat vPCChat, com.paytm.android.chat.usecase.prefetch.AAnYcst.MY3jR mY3jR, p672w2.U080F u080f, Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
                this.this$0 = vPCChat;
                this.$it = mY3jR;
                this.$channel = u080f;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Y2.W7Cnq5 invokeSuspend$lambda$0(Y2.W7Cnq5 w7Cnq5) {
                return Y2.W7Cnq5.aXYSYCVY(w7Cnq5, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -6291457, 16383, null);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new RFQ3AA8(this.this$0, this.$it, this.$channel, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:22:0x00bf  */
            /* JADX WARN: Code duplicated, block: B:25:0x00e5  */
            /* JADX WARN: Code duplicated, block: B:31:0x0110  */
            /* JADX WARN: Code duplicated, block: B:39:0x0131  */
            /* JADX WARN: Code duplicated, block: B:42:0x0139  */
            /* JADX WARN: Code duplicated, block: B:44:0x0145  */
            /* JADX WARN: Code duplicated, block: B:49:0x0158  */
            /* JADX WARN: Code duplicated, block: B:58:0x00f8 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:60:0x00df A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:62:0x011f A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:63:0x012c A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:66:0x010a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:69:0x016e A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:71:0x0152 A[SYNTHETIC] */
            /* JADX WARN: Code restructure failed: missing block: B:53:0x0180, code lost:
            
                if (r10.eszJ2B0a(r1, r9) == r0) goto L54;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    Method dump skipped, instruction units count: 390
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.IJQvNt.RFQ3AA8.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public IJQvNt(Continuation<? super IJQvNt> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.W7Cnq5 invokeSuspend$lambda$2(Y2.W7Cnq5 w7Cnq5) {
            return Y2.W7Cnq5.aXYSYCVY(w7Cnq5, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -3145729, 16383, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            IJQvNt iJQvNt = VPCChat.this.new IJQvNt(continuation);
            iJQvNt.L$0 = obj;
            return iJQvNt;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(com.paytm.android.chat.usecase.prefetch.AAnYcst.MY3jR mY3jR, Continuation<? super Unit> continuation) {
            return ((IJQvNt) create(mY3jR, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x0102  */
        /* JADX WARN: Code duplicated, block: B:37:0x0112  */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0166, code lost:
        
            if (r12 == r0) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x019e, code lost:
        
            if (r12 == r0) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x01ec, code lost:
        
            if (r12.emit(r1, r11) == r0) goto L85;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0231, code lost:
        
            if (r12.emit(r1, r11) == r0) goto L85;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 586
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.IJQvNt.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class IMpOqqn extends SuspendLambda implements Function3 {
        final /* synthetic */ p672w2.U080F $channel;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IMpOqqn(p672w2.U080F u080f, Continuation<? super IMpOqqn> continuation) {
            super(3, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW hicDZW, com.paytm.android.chat.data.models.messages.HicDZW hicDZW2, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW> continuation) {
            IMpOqqn iMpOqqn = VPCChat.this.new IMpOqqn(this.$channel, continuation);
            iMpOqqn.L$0 = hicDZW;
            iMpOqqn.L$1 = hicDZW2;
            return iMpOqqn.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.data.models.messages.HicDZW hicDZW = (com.paytm.android.chat.data.models.messages.HicDZW) this.L$0;
            if (((com.paytm.android.chat.data.models.messages.HicDZW) this.L$1) == null || hicDZW != null) {
                return null;
            }
            return VPCChat.this.adXMZ(this.$channel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ItX6BnZf extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public ItX6BnZf(Continuation<? super ItX6BnZf> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPCChat.this.jac3rpKK(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class IvVqPzQ extends SuspendLambda implements Function2 {
        int label;

        public IvVqPzQ(Continuation<? super IvVqPzQ> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new IvVqPzQ(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!VPCChat.this.sharedPreferencesUtil.q1ORKN()) {
                VPCChat.this.utility.zPJpxWz();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((IvVqPzQ) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ String $splitId;
        final /* synthetic */ String $splitName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(String str, String str2, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$splitName = str;
            this.$splitId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new JQAVH(this.$splitName, this.$splitId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0060 A[Catch: all -> 0x0083, TRY_ENTER, TryCatch #1 {all -> 0x0083, blocks: (B:19:0x004d, B:22:0x0060, B:25:0x0086, B:16:0x0045), top: B:44:0x0045 }] */
        /* JADX WARN: Code duplicated, block: B:25:0x0086 A[Catch: all -> 0x0083, TRY_LEAVE, TryCatch #1 {all -> 0x0083, blocks: (B:19:0x004d, B:22:0x0060, B:25:0x0086, B:16:0x0045), top: B:44:0x0045 }] */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00e9, code lost:
        
            if (r12.emit(r0, r11) == r1) goto L39;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 239
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.JQAVH.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public Jg4Z0Io9(Continuation<? super Jg4Z0Io9> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPCChat.this.sRtu3PUY(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ p672w2.U080F gmzPK;
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ VPCChat vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ p672w2.U080F gmzPK;
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ VPCChat vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCChat$JmXmcSi$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1052MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1052MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, VPCChat vPCChat, p672w2.U080F u080f) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = vPCChat;
                this.gmzPK = u080f;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1052MY3jR c1052MY3jR;
                if (continuation instanceof C1052MY3jR) {
                    c1052MY3jR = (C1052MY3jR) continuation;
                    int i10 = c1052MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1052MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1052MY3jR = new C1052MY3jR(continuation);
                    }
                } else {
                    c1052MY3jR = new C1052MY3jR(continuation);
                }
                Object obj2 = c1052MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1052MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    androidx.paging.KpPYc30 kpPYc30 = androidx.paging.KpPYc30.SOURCE_COMPLETE;
                    androidx.paging.CWlPQz9u cWlPQz9uAXYSYCVY = androidx.paging.Kuh1mAB7.aXYSYCVY(androidx.paging.Kuh1mAB7.aXYSYCVY(androidx.paging.Kuh1mAB7.aXYSYCVY(androidx.paging.Kuh1mAB7.aXYSYCVY(androidx.paging.Kuh1mAB7.aXYSYCVY((androidx.paging.CWlPQz9u) obj, kpPYc30, this.vo5p9AUA.new XR9Xco(this.gmzPK, null)), kpPYc30, this.vo5p9AUA.new H8UuVVi(this.gmzPK, null)), kpPYc30, this.vo5p9AUA.new LksRT6(null)), kpPYc30, this.vo5p9AUA.new RkdvoZ(this.gmzPK, null)), kpPYc30, this.vo5p9AUA.new IMpOqqn(this.gmzPK, null));
                    c1052MY3jR.label = 1;
                    if (jqavh.emit(cWlPQz9uAXYSYCVY, c1052MY3jR) == coroutine_suspended) {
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

        public JmXmcSi(kotlinx.coroutines.flow.HicDZW hicDZW, VPCChat vPCChat, p672w2.U080F u080f) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = vPCChat;
            this.gmzPK = u080f;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA, this.gmzPK), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class KpPYc30 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $imageUrl;
        int label;
        final /* synthetic */ VPCChat this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KpPYc30(String str, VPCChat vPCChat, Continuation<? super KpPYc30> continuation) {
            super(2, continuation);
            this.$imageUrl = str;
            this.this$0 = vPCChat;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new KpPYc30(this.$imageUrl, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            String file = new URL(this.$imageUrl).getFile();
            Intrinsics.checkNotNullExpressionValue(file, "getFile(...)");
            String strSubstringBeforeLast$default = StringsKt.substringBeforeLast$default(StringsKt.substringAfterLast$default(file, "/", (String) null, 2, (Object) null), ".", (String) null, 2, (Object) null);
            com.paytm.android.chat.managers.file.MY3jR mY3jR = this.this$0.fileCacheManager;
            String str = this.$imageUrl;
            this.label = 1;
            Object objUYRSwDm = mY3jR.uYRSwDm(strSubstringBeforeLast$default, str, this);
            return objUYRSwDm == coroutine_suspended ? coroutine_suspended : objUYRSwDm;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Uri> continuation) {
            return ((KpPYc30) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Kuh1mAB7 extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCChat njNibPNp;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public MY3jR(Continuation<? super MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return AAnYcst.this.emit(null, this);
                }
            }

            public AAnYcst(VPCChat vPCChat) {
                this.njNibPNp = vPCChat;
            }

            public static final Y2.W7Cnq5 osx7Pl0E(Y2.W7Cnq5 it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -67108865, 16383, null);
            }

            /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:43:0x00f7, code lost:
            
                if (r12.a3NdtE(r11, "observeDBChannel", false, r0) == r1) goto L44;
             */
            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(p672w2.U080F r11, kotlin.coroutines.Continuation r12) {
                /*
                    Method dump skipped, instruction units count: 303
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.Kuh1mAB7.AAnYcst.emit(w2.U080F, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                MY3jR mY3jR = new MY3jR(continuation);
                mY3jR.L$0 = th2;
                return mY3jR.invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Kuh1mAB7(p672w2.U080F u080f, Continuation<? super Kuh1mAB7> continuation) {
            super(2, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new Kuh1mAB7(this.$channel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(VPCChat.this.repository.pfHToxF(this.$channel.nZaGFW()), new MY3jR(null));
                AAnYcst aAnYcst = new AAnYcst(VPCChat.this);
                this.label = 1;
                if (hicDZWDUI84.collect(aAnYcst, this) == coroutine_suspended) {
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
            return ((Kuh1mAB7) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends IllegalStateException {
        public static final int $stable = 8;
        private final ChatPayeeUser receiver;

        public LNd998w(ChatPayeeUser receiver) {
            Intrinsics.checkNotNullParameter(receiver, "receiver");
            this.receiver = receiver;
        }

        public final ChatPayeeUser getReceiver() {
            return this.receiver;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LksRT6 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public LksRT6(Continuation<? super LksRT6> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst, com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst2, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW> continuation) {
            LksRT6 lksRT6 = VPCChat.this.new LksRT6(continuation);
            lksRT6.L$0 = aAnYcst;
            lksRT6.L$1 = aAnYcst2;
            return lksRT6.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5ZDWsfFRp;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.L$0;
            com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst2 = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.L$1;
            if (aAnYcst2 == null && aAnYcst != null) {
                String strUTIfLNK0 = VPCChat.this.utility.uTIfLNK0(aAnYcst.zDWsfFRp().eszJ2B0a());
                return new com.paytm.android.chat.data.models.messages.HicDZW.MY3jR(strUTIfLNK0, strUTIfLNK0 + "_" + aAnYcst.aXYSYCVY());
            }
            if (aAnYcst2 != null && aAnYcst != null) {
                if (com.paytm.android.chat.utils.NUIvmoc.q1ORKN(aAnYcst2.zDWsfFRp().eszJ2B0a(), aAnYcst.zDWsfFRp().eszJ2B0a())) {
                    return null;
                }
                String strUTIfLNK1 = VPCChat.this.utility.uTIfLNK0(aAnYcst.zDWsfFRp().eszJ2B0a());
                return new com.paytm.android.chat.data.models.messages.HicDZW.MY3jR(strUTIfLNK1, strUTIfLNK1 + "_" + aAnYcst.aXYSYCVY());
            }
            VPCChat.this.lastMessageId = aAnYcst2 != null ? aAnYcst2.aXYSYCVY() : null;
            VPCChat vPCChat = VPCChat.this;
            boolean z10 = false;
            if (aAnYcst2 != null && (w7Cnq5ZDWsfFRp = aAnYcst2.zDWsfFRp()) != null && w7Cnq5ZDWsfFRp.eLbhX59K()) {
                z10 = true;
            }
            vPCChat.isLastMessageBySelf = z10;
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ String $message;
        final /* synthetic */ String $phoneNumber;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String str, String str2, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$phoneNumber = str;
            this.$message = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.W7Cnq5 invokeSuspend$lambda$0(VPCChat vPCChat, Y2.W7Cnq5 w7Cnq5) {
            return Y2.W7Cnq5.aXYSYCVY(w7Cnq5, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, vPCChat.utility.getString(com.paytm.android.chat.LksRT6.chat_tap_to_add_to_contacts), false, false, false, null, false, false, null, false, null, 0, null, null, false, -1, 16382, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.W7Cnq5 invokeSuspend$lambda$1(String str, Y2.W7Cnq5 w7Cnq5) {
            return Y2.W7Cnq5.aXYSYCVY(w7Cnq5, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, str, false, false, false, null, false, false, null, false, null, 0, null, null, false, -1, 16382, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new Lx1jI(this.$phoneNumber, this.$message, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
        
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(com.paytm.sprint.sdk.SprintConfig.DEFAULT_CACHE_TIMEOUT, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4c
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L2c
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                r5.label = r3
                r3 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r6 = kotlinx.coroutines.VX4rr.aXYSYCVY(r3, r5)
                if (r6 != r0) goto L2c
                goto L4b
            L2c:
                com.paytm.android.chat.viewmodels.VPCChat r6 = com.paytm.android.chat.viewmodels.VPCChat.this
                com.paytm.android.chat.viewmodels.ZTkvew3 r1 = new com.paytm.android.chat.viewmodels.ZTkvew3
                r1.<init>()
                r6.pRC4y(r1)
                com.paytm.android.chat.viewmodels.VPCChat r6 = com.paytm.android.chat.viewmodels.VPCChat.this
                S2.MY3jR r6 = com.paytm.android.chat.viewmodels.VPCChat.sgsBv(r6)
                java.lang.String r1 = r5.$phoneNumber
                r6.q1ORKN(r1)
                r5.label = r2
                r1 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r6 = kotlinx.coroutines.VX4rr.aXYSYCVY(r1, r5)
                if (r6 != r0) goto L4c
            L4b:
                return r0
            L4c:
                com.paytm.android.chat.viewmodels.VPCChat r6 = com.paytm.android.chat.viewmodels.VPCChat.this
                java.lang.String r0 = r5.$message
                com.paytm.android.chat.viewmodels.ZQB7k r1 = new com.paytm.android.chat.viewmodels.ZQB7k
                r1.<init>()
                r6.pRC4y(r1)
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.Lx1jI.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LzHtV extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public LzHtV(Continuation<? super LzHtV> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPCChat.this.a3NdtE(null, null, false, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MCUSO extends SuspendLambda implements Function2 {
        final /* synthetic */ PayButtonView.Type $ctaType;
        final /* synthetic */ String $customType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MCUSO(String str, PayButtonView.Type type, Continuation<? super MCUSO> continuation) {
            super(2, continuation);
            this.$customType = str;
            this.$ctaType = type;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.W7Cnq5 invokeSuspend$lambda$0(String str, Y2.W7Cnq5 w7Cnq5) {
            return Y2.W7Cnq5.aXYSYCVY(w7Cnq5, false, null, false, false, null, 0, null, null, null, 0, str, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -1025, 16383, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new MCUSO(this.$customType, this.$ctaType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final String strLdrPnFf5;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p278j2.MY3jR mY3jRCNOKsX = VPCChat.this.configStore.cNOKsX();
                if (mY3jRCNOKsX != null) {
                    VPCChat vPCChat = VPCChat.this;
                    String str = this.$customType;
                    PayButtonView.Type type = this.$ctaType;
                    this.label = 1;
                    obj = vPCChat.rq4qoQ(mY3jRCNOKsX, str, type, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    strLdrPnFf5 = VPCChat.this.ldrPnFf5(this.$customType, this.$ctaType);
                }
                VPCChat.this.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.D4KLUvX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return VPCChat.MCUSO.invokeSuspend$lambda$0(strLdrPnFf5, (Y2.W7Cnq5) obj2);
                    }
                });
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            strLdrPnFf5 = (String) obj;
            VPCChat.this.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.D4KLUvX
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VPCChat.MCUSO.invokeSuspend$lambda$0(strLdrPnFf5, (Y2.W7Cnq5) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MCUSO) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends IllegalStateException {
        public static final int $stable = 8;
        private final com.paytm.android.chat.managers.channel.MY3jR.LNd998w fallBackNavigation;

        public MY3jR(com.paytm.android.chat.managers.channel.MY3jR.LNd998w fallBackNavigation) {
            Intrinsics.checkNotNullParameter(fallBackNavigation, "fallBackNavigation");
            this.fallBackNavigation = fallBackNavigation;
        }

        public final com.paytm.android.chat.managers.channel.MY3jR.LNd998w getFallBackNavigation() {
            return this.fallBackNavigation;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends IllegalStateException {
        public static final int $stable = 8;
        private final ChatPayeeUser receiver;
        private final ChatPayeeUser sender;

        public N1vNRFSd(ChatPayeeUser sender, ChatPayeeUser receiver) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            Intrinsics.checkNotNullParameter(receiver, "receiver");
            this.sender = sender;
            this.receiver = receiver;
        }

        public final ChatPayeeUser getReceiver() {
            return this.receiver;
        }

        public final ChatPayeeUser getSender() {
            return this.sender;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public NUIvmoc(Continuation<? super NUIvmoc> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst, com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst2, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW> continuation) {
            NUIvmoc nUIvmoc = VPCChat.this.new NUIvmoc(continuation);
            nUIvmoc.L$0 = aAnYcst;
            nUIvmoc.L$1 = aAnYcst2;
            return nUIvmoc.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5ZDWsfFRp;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.L$0;
            com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst2 = (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.L$1;
            if (aAnYcst2 == null && aAnYcst != null) {
                String strUTIfLNK0 = VPCChat.this.utility.uTIfLNK0(aAnYcst.zDWsfFRp().eszJ2B0a());
                return new com.paytm.android.chat.data.models.messages.HicDZW.MY3jR(strUTIfLNK0, strUTIfLNK0 + "_" + aAnYcst.aXYSYCVY());
            }
            if (aAnYcst2 != null && aAnYcst != null) {
                if (com.paytm.android.chat.utils.NUIvmoc.q1ORKN(aAnYcst2.zDWsfFRp().eszJ2B0a(), aAnYcst.zDWsfFRp().eszJ2B0a())) {
                    return null;
                }
                String strUTIfLNK1 = VPCChat.this.utility.uTIfLNK0(aAnYcst.zDWsfFRp().eszJ2B0a());
                return new com.paytm.android.chat.data.models.messages.HicDZW.MY3jR(strUTIfLNK1, strUTIfLNK1 + "_" + aAnYcst.aXYSYCVY());
            }
            VPCChat.this.lastMessageId = aAnYcst2 != null ? aAnYcst2.aXYSYCVY() : null;
            VPCChat vPCChat = VPCChat.this;
            boolean z10 = false;
            if (aAnYcst2 != null && (w7Cnq5ZDWsfFRp = aAnYcst2.zDWsfFRp()) != null && w7Cnq5ZDWsfFRp.eLbhX59K()) {
                z10 = true;
            }
            vPCChat.isLastMessageBySelf = z10;
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O0DWnU extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isBlocked;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O0DWnU(boolean z10, Continuation<? super O0DWnU> continuation) {
            super(2, continuation);
            this.$isBlocked = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Y2.W7Cnq5 invokeSuspend$lambda$0(boolean z10, Y2.W7Cnq5 w7Cnq5) {
            return Y2.W7Cnq5.aXYSYCVY(w7Cnq5, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, z10, false, null, false, null, 0, null, null, false, -1, 16351, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new O0DWnU(this.$isBlocked, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VPCChat vPCChat = VPCChat.this;
            final boolean z10 = this.$isBlocked;
            vPCChat.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.DrXCNOo9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VPCChat.O0DWnU.invokeSuspend$lambda$0(z10, (Y2.W7Cnq5) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((O0DWnU) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public O5Z56VT6(p672w2.U080F u080f, Continuation<? super O5Z56VT6> continuation) {
            super(2, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            O5Z56VT6 o5z56vt6 = VPCChat.this.new O5Z56VT6(this.$channel, continuation);
            o5z56vt6.L$0 = obj;
            return o5z56vt6;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW hicDZW, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW> continuation) {
            return ((O5Z56VT6) create(hicDZW, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.data.models.messages.HicDZW hicDZW = (com.paytm.android.chat.data.models.messages.HicDZW) this.L$0;
            VPCChat vPCChat = VPCChat.this;
            p672w2.U080F u080f = this.$channel;
            this.label = 1;
            Object objXKNXp = vPCChat.xKNXp(hicDZW, u080f, this);
            return objXKNXp == coroutine_suspended ? coroutine_suspended : objXKNXp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class OhhnIqrf extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        Object L$0;
        int label;
        final /* synthetic */ VPCChat this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OhhnIqrf(p672w2.U080F u080f, VPCChat vPCChat, Continuation<? super OhhnIqrf> continuation) {
            super(2, continuation);
            this.$channel = u080f;
            this.this$0 = vPCChat;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new OhhnIqrf(this.$channel, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VPCChat vPCChat;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$channel.gGesuy64()) {
                    VPCChat vPCChat2 = this.this$0;
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = vPCChat2.repository;
                    String strMyMyVU = this.$channel.myMyVU();
                    this.L$0 = vPCChat2;
                    this.label = 1;
                    Object objZDWsfFRp = rfq3aa8.zDWsfFRp(strMyMyVU, this);
                    if (objZDWsfFRp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    vPCChat = vPCChat2;
                    obj = objZDWsfFRp;
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vPCChat = (VPCChat) this.L$0;
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) obj) {
                if (((p552s2.LNd998w) obj2).aXYSYCVY() == ChannelMemberState.JOINED) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((p552s2.LNd998w) it2.next()).eLbhX59K());
            }
            vPCChat.joinedMembersSBIDs = arrayList2;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((OhhnIqrf) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class PGzD6265 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public PGzD6265(Continuation<? super PGzD6265> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(androidx.paging.CWlPQz9u cWlPQz9u, List<? extends com.paytm.android.chat.viewmodels.LNd998w> list, Continuation<? super androidx.paging.CWlPQz9u> continuation) {
            PGzD6265 pGzD6265 = VPCChat.this.new PGzD6265(continuation);
            pGzD6265.L$0 = cWlPQz9u;
            pGzD6265.L$1 = list;
            return pGzD6265.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            androidx.paging.CWlPQz9u cWlPQz9uLyNDS = (androidx.paging.CWlPQz9u) this.L$0;
            List list = (List) this.L$1;
            VPCChat vPCChat = VPCChat.this;
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                cWlPQz9uLyNDS = vPCChat.lyNDS(cWlPQz9uLyNDS, (com.paytm.android.chat.viewmodels.LNd998w) it2.next());
            }
            return cWlPQz9uLyNDS;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class PNhZ1c extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PNhZ1c(p672w2.U080F u080f, Continuation<? super PNhZ1c> continuation) {
            super(2, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new PNhZ1c(this.$channel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = VPCChat.this.repository;
                p672w2.U080F u080f = this.$channel;
                this.label = 1;
                if (rfq3aa8.pIeOLUO0(u080f, this) == coroutine_suspended) {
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
            return ((PNhZ1c) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Q5YIo extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $payClickId;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCChat njNibPNp;

            public MY3jR(VPCChat vPCChat) {
                this.njNibPNp = vPCChat;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Y2.Gyx10a gyx10a, Continuation continuation) {
                VPCChat.kZTVc(this.njNibPNp, gyx10a, null, 2, null);
                this.njNibPNp.dJso1(gyx10a);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Q5YIo(Context context, p672w2.U080F u080f, String str, Continuation<? super Q5YIo> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$channel = u080f;
            this.$payClickId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new Q5YIo(this.$context, this.$channel, this.$payClickId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MPCChatSourceTracker source;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p217h2.MY3jR launchParams = VPCChat.this.getLaunchParams();
                boolean zIsVpaEntered = launchParams != null ? launchParams.isVpaEntered() : false;
                com.paytm.android.chat.usecase.moneytransfer.W7Cnq5 w7Cnq5 = VPCChat.this.preLoadMoneyTransfer;
                Context context = this.$context;
                kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = androidx.lifecycle.CuakH3s9.eszJ2B0a(VPCChat.this);
                p672w2.U080F u080f = this.$channel;
                p217h2.MY3jR launchParams2 = VPCChat.this.getLaunchParams();
                Map<String, String> extraInfo = null;
                String refId = launchParams2 != null ? launchParams2.getRefId() : null;
                String str = this.$payClickId;
                p217h2.MY3jR launchParams3 = VPCChat.this.getLaunchParams();
                if (launchParams3 != null && (source = launchParams3.getSource()) != null) {
                    extraInfo = source.getExtraInfo();
                }
                kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = w7Cnq5.eLbhX59K(context, qLaNltKDEszJ2B0a, u080f, refId, str, extraInfo, zIsVpaEntered);
                MY3jR mY3jR = new MY3jR(VPCChat.this);
                this.label = 1;
                if (hicDZWELbhX59K.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((Q5YIo) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class QChIE25g extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $mpcChannel;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCChat njNibPNp;
            public final /* synthetic */ p672w2.U080F vo5p9AUA;

            public AAnYcst(VPCChat vPCChat, p672w2.U080F u080f) {
                this.njNibPNp = vPCChat;
                this.vo5p9AUA = u080f;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Y2.W7Cnq5 osx7Pl0E(Y2.W7Cnq5 it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, true, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -2099201, 16383, null);
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
            public final Object emit(Pair pair, Continuation continuation) {
                this.njNibPNp.syncmanager.uTIfLNK0();
                if (Intrinsics.areEqual(this.vo5p9AUA.myMyVU(), pair.getFirst())) {
                    this.njNibPNp.syncmanager.uTIfLNK0();
                    this.njNibPNp.pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.ZnYtB8l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VPCChat.QChIE25g.AAnYcst.osx7Pl0E((Y2.W7Cnq5) obj);
                        }
                    });
                    p672w2.U080F u080f = (p672w2.U080F) pair.getSecond();
                    p217h2.MY3jR launchParams = this.njNibPNp.getLaunchParams();
                    if (launchParams != null) {
                        launchParams.setChannelUrl(u080f.myMyVU());
                    }
                    this.njNibPNp.jMJwZ();
                    this.njNibPNp.iAc5tE(u080f);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function3 {
            int label;

            public MY3jR(Continuation<? super MY3jR> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
                return new MY3jR(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QChIE25g(p672w2.U080F u080f, Continuation<? super QChIE25g> continuation) {
            super(2, continuation);
            this.$mpcChannel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new QChIE25g(this.$mpcChannel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWDUI84 = kotlinx.coroutines.flow.Lx1jI.dUI84(VPCChat.this.syncmanager.q1ORKN(), new MY3jR(null));
                AAnYcst aAnYcst = new AAnYcst(VPCChat.this, this.$mpcChannel);
                this.label = 1;
                if (hicDZWDUI84.collect(aAnYcst, this) == coroutine_suspended) {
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
            return ((QChIE25g) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class QLaNltKD extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public QLaNltKD(Continuation<? super QLaNltKD> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            Object objFhDfH = VPCChat.this.fhDfH(null, this);
            return objFhDfH == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFhDfH : Result.m428boximpl(objFhDfH);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Qq2TyU2J extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $mpcChannel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ VPCChat this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCChat vPCChat, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCChat;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR = this.this$0.sharedPreferencesUtil;
                    this.label = 1;
                    if (mY3jR.oyaOvpOs(this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Qq2TyU2J(p672w2.U080F u080f, Continuation<? super Qq2TyU2J> continuation) {
            super(2, continuation);
            this.$mpcChannel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Qq2TyU2J qq2TyU2J = VPCChat.this.new Qq2TyU2J(this.$mpcChannel, continuation);
            qq2TyU2J.L$0 = obj;
            return qq2TyU2J;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlinx.coroutines.QLaNltKD qLaNltKD;
            kotlinx.coroutines.QLaNltKD qLaNltKD2;
            Object value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD3 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                VPCChat vPCChat = VPCChat.this;
                this.L$0 = qLaNltKD3;
                this.label = 1;
                Object objQIFPdAS = vPCChat.qIFPdAS(this);
                if (objQIFPdAS != coroutine_suspended) {
                    qLaNltKD = qLaNltKD3;
                    obj = objQIFPdAS;
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i10 == 2) {
                qLaNltKD2 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
                VPCChat.this.lMYBjm1Z(this.$mpcChannel);
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qLaNltKD2 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD2, null, null, new MY3jR(VPCChat.this, null), 3, null);
            return Unit.INSTANCE;
            if (((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            if (this.$mpcChannel != null) {
                kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = VPCChat.this.channelStateFlow;
                p672w2.U080F u080f = this.$mpcChannel;
                do {
                    value = itX6BnZf.getValue();
                } while (!itX6BnZf.compareAndSet(value, u080f));
                VPCChat vPCChat2 = VPCChat.this;
                com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR mY3jR = new com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR(this.$mpcChannel, false, null);
                this.L$0 = qLaNltKD;
                this.label = 2;
                if (vPCChat2.pnM8H(mY3jR, this) != coroutine_suspended) {
                    qLaNltKD2 = qLaNltKD;
                    VPCChat.this.lMYBjm1Z(this.$mpcChannel);
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD2, null, null, new MY3jR(VPCChat.this, null), 3, null);
                    return Unit.INSTANCE;
                }
            } else {
                VPCChat vPCChat3 = VPCChat.this;
                this.L$0 = qLaNltKD;
                this.label = 3;
                if (vPCChat3.jLPNJQ(this) != coroutine_suspended) {
                    qLaNltKD2 = qLaNltKD;
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD2, null, null, new MY3jR(VPCChat.this, null), 3, null);
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Qq2TyU2J) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends IllegalStateException {
        public static final int $stable = 8;
        private final ChatPayeeUser receiver;
        private final ChatPayeeUser sender;

        public RFQ3AA8(ChatPayeeUser sender, ChatPayeeUser receiver) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            Intrinsics.checkNotNullParameter(receiver, "receiver");
            this.sender = sender;
            this.receiver = receiver;
        }

        public final ChatPayeeUser getReceiver() {
            return this.receiver;
        }

        public final ChatPayeeUser getSender() {
            return this.sender;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RNKsLmd extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public RNKsLmd(Continuation<? super RNKsLmd> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RNKsLmd rNKsLmd = new RNKsLmd(continuation);
            rNKsLmd.L$0 = obj;
            return rNKsLmd;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst, Continuation<? super Boolean> continuation) {
            return ((RNKsLmd) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(!(((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.L$0).zDWsfFRp() instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.JmXmcSi));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ROakya extends SuspendLambda implements Function2 {
        final /* synthetic */ Y2.Gyx10a $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ROakya(Y2.Gyx10a gyx10a, Continuation<? super ROakya> continuation) {
            super(2, continuation);
            this.$state = gyx10a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new ROakya(this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                p672w2.U080F mChannel = VPCChat.this.getMChannel();
                if (mChannel == null) {
                    return Unit.INSTANCE;
                }
                com.paytm.android.chat.usecase.moneytransfer.VVpVRy vVpVRy = VPCChat.this.updateBankName;
                String strQLLw0g = ((Y2.Gyx10a.AAnYcst) this.$state).qLLw0g();
                String strDUI84 = ((Y2.Gyx10a.AAnYcst) this.$state).dUI84();
                ChatUserType chatUserTypeZPJpxWz = ((Y2.Gyx10a.AAnYcst) this.$state).zPJpxWz();
                String strZDWsfFRp = ((Y2.Gyx10a.AAnYcst) this.$state).zDWsfFRp();
                this.label = 1;
                if (vVpVRy.eszJ2B0a(mChannel, strQLLw0g, strDUI84, chatUserTypeZPJpxWz, strZDWsfFRp, this) == coroutine_suspended) {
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
            return ((ROakya) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RkdvoZ extends SuspendLambda implements Function3 {
        final /* synthetic */ p672w2.U080F $channel;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RkdvoZ(p672w2.U080F u080f, Continuation<? super RkdvoZ> continuation) {
            super(3, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW hicDZW, com.paytm.android.chat.data.models.messages.HicDZW hicDZW2, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW> continuation) {
            RkdvoZ rkdvoZ = VPCChat.this.new RkdvoZ(this.$channel, continuation);
            rkdvoZ.L$0 = hicDZW;
            rkdvoZ.L$1 = hicDZW2;
            return rkdvoZ.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.models.messages.HicDZW hicDZW = (com.paytm.android.chat.data.models.messages.HicDZW) this.L$0;
                com.paytm.android.chat.data.models.messages.HicDZW hicDZW2 = (com.paytm.android.chat.data.models.messages.HicDZW) this.L$1;
                if (hicDZW2 == null || hicDZW != null) {
                    return null;
                }
                boolean zELbhX59K = hicDZW2 instanceof com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst ? ((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZW2).zDWsfFRp().eLbhX59K() : false;
                com.paytm.android.chat.usecase.N1vNRFSd n1vNRFSd = VPCChat.this.mapperSeedingUsecase;
                String strFIz14cTt = this.$channel.fIz14cTt();
                if (strFIz14cTt == null) {
                    strFIz14cTt = "NA";
                }
                String strDUI84 = com.paytm.android.chat.Bv3FS.dUI84(VPCChat.this.getLaunchParams(), "NA");
                this.L$0 = null;
                this.label = 1;
                obj = n1vNRFSd.eLbhX59K(strFIz14cTt, zELbhX59K, strDUI84, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) obj;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ p278j2.MY3jR $bottomBarHint;
        final /* synthetic */ PayButtonView.Type $ctaType;
        final /* synthetic */ String $customType;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[PayButtonView.Type.values().length];
                try {
                    iArr[PayButtonView.Type.PAY_BUTTON.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PayButtonView.Type.SCAN_BUTTON.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(p278j2.MY3jR mY3jR, String str, PayButtonView.Type type, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$bottomBarHint = mY3jR;
            this.$customType = str;
            this.$ctaType = type;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new SFMiYa(this.$bottomBarHint, this.$customType, this.$ctaType, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList<String> types;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(VPCChat.this.getChatCommunicator().zDWsfFRp(this.$bottomBarHint.getDefaultMessageKey()));
            T t10 = strGA0EO;
            if (strGA0EO == null) {
                String defaultMessage = this.$bottomBarHint.getDefaultMessage();
                t10 = defaultMessage;
                if (defaultMessage == null) {
                    t10 = "Send Message";
                }
            }
            objectRef.element = t10;
            ArrayList<p278j2.AAnYcst> hintText = this.$bottomBarHint.getHintText();
            if (hintText != null) {
                String str = this.$customType;
                PayButtonView.Type type = this.$ctaType;
                VPCChat vPCChat = VPCChat.this;
                for (p278j2.AAnYcst aAnYcst : hintText) {
                    ArrayList<String> types2 = aAnYcst.getTypes();
                    if (types2 != null && !types2.isEmpty() && (types = aAnYcst.getTypes()) != null && CollectionsKt.contains(types, str)) {
                        int i10 = MY3jR.eszJ2B0a[type.ordinal()];
                        if (i10 == 1) {
                            String strGA0EO2 = com.paytm.android.chat.Bv3FS.gA0EO(vPCChat.getChatCommunicator().zDWsfFRp(aAnYcst.getMessageKey1()));
                            T t11 = strGA0EO2;
                            if (strGA0EO2 == null) {
                                String message1 = aAnYcst.getMessage1();
                                t11 = message1;
                                if (message1 == null) {
                                    t11 = (String) objectRef.element;
                                }
                            }
                            objectRef.element = t11;
                        } else if (i10 != 2) {
                            String strGA0EO3 = com.paytm.android.chat.Bv3FS.gA0EO(vPCChat.getChatCommunicator().zDWsfFRp(aAnYcst.getMessageKey0()));
                            T t12 = strGA0EO3;
                            if (strGA0EO3 == null) {
                                String message0 = aAnYcst.getMessage0();
                                t12 = message0;
                                if (message0 == null) {
                                    t12 = (String) objectRef.element;
                                }
                            }
                            objectRef.element = t12;
                        } else {
                            String strGA0EO4 = com.paytm.android.chat.Bv3FS.gA0EO(vPCChat.getChatCommunicator().zDWsfFRp(aAnYcst.getMessageKey2()));
                            T t13 = strGA0EO4;
                            if (strGA0EO4 == null) {
                                String message2 = aAnYcst.getMessage2();
                                t13 = message2;
                                if (message2 == null) {
                                    t13 = (String) objectRef.element;
                                }
                            }
                            objectRef.element = t13;
                        }
                    }
                }
            }
            return objectRef.element;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class TPlO3 extends SuspendLambda implements Function2 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        public TPlO3(Continuation<? super TPlO3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new TPlO3(continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p672w2.U080F mChannel;
            Object objZDWsfFRp;
            VPCChat vPCChat;
            ?? r10;
            String strName;
            p217h2.GU39Hcg gU39HcgCeTXybVl;
            ChatType chatTypeEszJ2B0a;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                mChannel = VPCChat.this.getMChannel();
                if (mChannel != null) {
                    VPCChat vPCChat2 = VPCChat.this;
                    boolean z10 = !mChannel.jwHWK();
                    HashMap map = new HashMap();
                    map.put(mChannel.myMyVU(), Boxing.boxInt(-1));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(mChannel.myMyVU(), mChannel);
                    com.paytm.android.chat.usecase.channel.Gyx10a gyx10a = vPCChat2.pinUnPinUseCase;
                    this.L$0 = vPCChat2;
                    this.L$1 = mChannel;
                    this.I$0 = z10 ? 1 : 0;
                    this.label = 1;
                    objZDWsfFRp = gyx10a.zDWsfFRp(z10, "kebab menu", map, linkedHashMap, "ChatSingleChat", this);
                    if (objZDWsfFRp == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    vPCChat = vPCChat2;
                    r10 = z10;
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i11 = this.I$0;
            p672w2.U080F u080f = (p672w2.U080F) this.L$1;
            vPCChat = (VPCChat) this.L$0;
            ResultKt.throwOnFailure(obj);
            mChannel = u080f;
            r10 = i11;
            objZDWsfFRp = obj;
            com.paytm.android.chat.usecase.channel.Bv3FS bv3FS = (com.paytm.android.chat.usecase.channel.Bv3FS) objZDWsfFRp;
            if (bv3FS instanceof com.paytm.android.chat.usecase.channel.Bv3FS.MY3jR) {
                vPCChat.csdTuPIG(vPCChat.utility.q1ORKN(com.paytm.android.chat.LksRT6.chat_cannot_fav_more_than_five_chat_error, String.valueOf(vPCChat.configStore.pGHyP())), com.paytm.android.chat.utils.UjGBKKw.ERROR);
            } else {
                if (!(bv3FS instanceof com.paytm.android.chat.usecase.channel.Bv3FS.AAnYcst)) {
                    throw new NoWhenBranchMatchedException();
                }
                vPCChat.isPinned = r10 != 0;
                vPCChat.csdTuPIG(r10 != 0 ? vPCChat.utility.getString(com.paytm.android.chat.LksRT6.chat_module_toast_fav_user_success) : vPCChat.utility.getString(com.paytm.android.chat.LksRT6.chat_module_toast_unfav_user_success), com.paytm.android.chat.utils.UjGBKKw.SUCCESS);
                p672w2.U080F mChannel2 = vPCChat.getMChannel();
                if (mChannel2 == null || !mChannel2.gGesuy64()) {
                    p672w2.U080F mChannel3 = vPCChat.getMChannel();
                    strName = (mChannel3 == null || (gU39HcgCeTXybVl = mChannel3.ceTXybVl()) == null || (chatTypeEszJ2B0a = gU39HcgCeTXybVl.eszJ2B0a()) == null) ? null : chatTypeEszJ2B0a.name();
                } else {
                    strName = "";
                }
                if (strName != null) {
                    R2.N1vNRFSd.uTIfLNK0(vPCChat.analyticsManager, "main-chat-screen", R2.W7Cnq5.PIN_CHAT_CLICK, new String[]{mChannel.gGesuy64() ? "" : mChannel.ceTXybVl().eszJ2B0a().name(), "N/A", (mChannel.rE2D9ww() != 0) + "|" + (mChannel.yiLiUsMh() != null), SDKConstants.FALSE, String.valueOf(r10 != 0), "kebab menu"}, new String[]{"compose-mlp"}, null, 16, null);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((TPlO3) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ p672w2.U080F gmzPK;
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ VPCChat vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ p672w2.U080F gmzPK;
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ VPCChat vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCChat$U080F$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1053MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1053MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, VPCChat vPCChat, p672w2.U080F u080f) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = vPCChat;
                this.gmzPK = u080f;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1053MY3jR c1053MY3jR;
                if (continuation instanceof C1053MY3jR) {
                    c1053MY3jR = (C1053MY3jR) continuation;
                    int i10 = c1053MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1053MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1053MY3jR = new C1053MY3jR(continuation);
                    }
                } else {
                    c1053MY3jR = new C1053MY3jR(continuation);
                }
                Object obj2 = c1053MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1053MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    androidx.paging.CWlPQz9u cWlPQz9uZDWsfFRp = androidx.paging.Kuh1mAB7.zDWsfFRp(androidx.paging.Kuh1mAB7.aXYSYCVY(androidx.paging.Kuh1mAB7.eszJ2B0a(androidx.paging.Kuh1mAB7.zDWsfFRp((androidx.paging.CWlPQz9u) obj, this.vo5p9AUA.new VI3TfJlk(null)), new Gyx10a(null)), androidx.paging.KpPYc30.SOURCE_COMPLETE, this.vo5p9AUA.new NUIvmoc(null)), this.vo5p9AUA.new O5Z56VT6(this.gmzPK, null));
                    c1053MY3jR.label = 1;
                    if (jqavh.emit(cWlPQz9uZDWsfFRp, c1053MY3jR) == coroutine_suspended) {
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

        public U080F(kotlinx.coroutines.flow.HicDZW hicDZW, VPCChat vPCChat, p672w2.U080F u080f) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = vPCChat;
            this.gmzPK = u080f;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA, this.gmzPK), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class UjGBKKw extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public UjGBKKw(Continuation<? super UjGBKKw> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPCChat.this.qIFPdAS(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class UvR31Td extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPCChat this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCChat vPCChat, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCChat;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.paging.CWlPQz9u cWlPQz9u, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(cWlPQz9u, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.paging.CWlPQz9u cWlPQz9u = (androidx.paging.CWlPQz9u) this.L$0;
                    kotlinx.coroutines.flow.AliKj1I aliKj1I = this.this$0.messagesSharedFlow;
                    this.label = 1;
                    if (aliKj1I.emit(cWlPQz9u, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UvR31Td(p672w2.U080F u080f, Continuation<? super UvR31Td> continuation) {
            super(2, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new UvR31Td(this.$channel, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
        
            if (kotlinx.coroutines.flow.Lx1jI.qLLw0g((kotlinx.coroutines.flow.HicDZW) r6, r1, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r6)
                goto L41
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                kotlin.ResultKt.throwOnFailure(r6)
                goto L2e
            L1e:
                kotlin.ResultKt.throwOnFailure(r6)
                com.paytm.android.chat.viewmodels.VPCChat r6 = com.paytm.android.chat.viewmodels.VPCChat.this
                w2.U080F r1 = r5.$channel
                r5.label = r3
                java.lang.Object r6 = com.paytm.android.chat.viewmodels.VPCChat.kD6QDVn(r6, r1, r5)
                if (r6 != r0) goto L2e
                goto L40
            L2e:
                kotlinx.coroutines.flow.HicDZW r6 = (kotlinx.coroutines.flow.HicDZW) r6
                com.paytm.android.chat.viewmodels.VPCChat$UvR31Td$MY3jR r1 = new com.paytm.android.chat.viewmodels.VPCChat$UvR31Td$MY3jR
                com.paytm.android.chat.viewmodels.VPCChat r3 = com.paytm.android.chat.viewmodels.VPCChat.this
                r4 = 0
                r1.<init>(r3, r4)
                r5.label = r2
                java.lang.Object r6 = kotlinx.coroutines.flow.Lx1jI.qLLw0g(r6, r1, r5)
                if (r6 != r0) goto L41
            L40:
                return r0
            L41:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.UvR31Td.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((UvR31Td) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public VI3TfJlk(Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            VI3TfJlk vI3TfJlk = VPCChat.this.new VI3TfJlk(continuation);
            vI3TfJlk.L$0 = obj;
            return vI3TfJlk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcstUTIfLNK0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p552s2.MY3jR mY3jR = (p552s2.MY3jR) this.L$0;
            MessageMapper messageMapper = VPCChat.this.mapper;
            return (messageMapper == null || (aAnYcstUTIfLNK0 = messageMapper.uTIfLNK0(mY3jR)) == null) ? VPCChat.this.k1LND7E1() : aAnYcstUTIfLNK0;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(p552s2.MY3jR mY3jR, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst> continuation) {
            return ((VI3TfJlk) create(mY3jR, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPCChat.this.jZtQfzH(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VX4rr extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ String $id;
        final /* synthetic */ MTSDKReceiverDetail $receiverDetail;
        final /* synthetic */ MPCChatSourceTracker $sourceTracker;
        final /* synthetic */ String $textOnCtaForPulse;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCChat njNibPNp;
            public final /* synthetic */ String vo5p9AUA;

            public MY3jR(VPCChat vPCChat, String str) {
                this.njNibPNp = vPCChat;
                this.vo5p9AUA = str;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Y2.Gyx10a gyx10a, Continuation continuation) {
                this.njNibPNp.cb8NZGY(gyx10a, this.vo5p9AUA);
                this.njNibPNp.dJso1(gyx10a);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VX4rr(Activity activity, String str, MTSDKReceiverDetail mTSDKReceiverDetail, MPCChatSourceTracker mPCChatSourceTracker, String str2, Continuation<? super VX4rr> continuation) {
            super(2, continuation);
            this.$activity = activity;
            this.$id = str;
            this.$receiverDetail = mTSDKReceiverDetail;
            this.$sourceTracker = mPCChatSourceTracker;
            this.$textOnCtaForPulse = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new VX4rr(this.$activity, this.$id, this.$receiverDetail, this.$sourceTracker, this.$textOnCtaForPulse, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWAXYSYCVY = VPCChat.this.preLoadMoneyTransfer.aXYSYCVY(this.$activity, androidx.lifecycle.CuakH3s9.eszJ2B0a(VPCChat.this), this.$id, this.$receiverDetail, this.$sourceTracker);
                MY3jR mY3jR = new MY3jR(VPCChat.this, this.$textOnCtaForPulse);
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VX4rr) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VaiTyLF extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPCChat this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCChat vPCChat, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCChat;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(com.paytm.android.chat.usecase.Bv3FS bv3FS, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(bv3FS, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    com.paytm.android.chat.usecase.Bv3FS bv3FS = (com.paytm.android.chat.usecase.Bv3FS) this.L$0;
                    if (this.this$0.jG3Kcwxd() && Intrinsics.areEqual(bv3FS.eszJ2B0a(), "ACTIVE")) {
                        kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.this$0.modificationEvents;
                        List listListOf = CollectionsKt.listOf(new com.paytm.android.chat.viewmodels.LNd998w.AAnYcst(bv3FS));
                        this.label = 1;
                        if (itX6BnZf.emit(listListOf, this) == coroutine_suspended) {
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
        }

        public VaiTyLF(Continuation<? super VaiTyLF> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new VaiTyLF(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWIvfTYNl = VPCChat.this.mapperSeedingUsecase.ivfTYNl();
                MY3jR mY3jR = new MY3jR(VPCChat.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZWIvfTYNl, mY3jR, this) == coroutine_suspended) {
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
            return ((VaiTyLF) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class W7Cnq5 {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eLbhX59K;
        public static final /* synthetic */ int[] eszJ2B0a;
        public static final /* synthetic */ int[] ivfTYNl;
        public static final /* synthetic */ int[] osx7Pl0E;
        public static final /* synthetic */ int[] zDWsfFRp;

        static {
            int[] iArr = new int[ChatType.values().length];
            try {
                iArr[ChatType.P2M.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatType.P2P.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatType.P2VPA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatType.P2VPAM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ChatType.P2BK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ChatType.P2C.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[PayButtonView.Type.values().length];
            try {
                iArr2[PayButtonView.Type.SCAN_BUTTON.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PayButtonView.Type.PAY_BUTTON.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PayButtonView.Type.EBD_BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[PayButtonView.Type.SELF_TRANSFER_BUTTON.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[PayButtonView.Type.SPLIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            aXYSYCVY = iArr2;
            int[] iArr3 = new int[ReceiverUserState.values().length];
            try {
                iArr3[ReceiverUserState.INVITE.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[ReceiverUserState.WALLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[ReceiverUserState.DORMANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[ReceiverUserState.USER_NOT_SEEDED_ON_MAPPER.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            eLbhX59K = iArr3;
            int[] iArr4 = new int[CPCSyncState.values().length];
            try {
                iArr4[CPCSyncState.UNSYNCED.ordinal()] = 1;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr4[CPCSyncState.SYNCED.ordinal()] = 2;
            } catch (NoSuchFieldError unused17) {
            }
            zDWsfFRp = iArr4;
            int[] iArr5 = new int[CtaType.values().length];
            try {
                iArr5[CtaType.UPI_PAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr5[CtaType.UPI_CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr5[CtaType.UPI_DECLINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr5[CtaType.UPI_MARK_AS_SPAM.ordinal()] = 4;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr5[CtaType.UPI_EXPIRED.ordinal()] = 5;
            } catch (NoSuchFieldError unused22) {
            }
            ivfTYNl = iArr5;
            int[] iArr6 = new int[RequestMoneyError.values().length];
            try {
                iArr6[RequestMoneyError.ERROR_401.ordinal()] = 1;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr6[RequestMoneyError.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr6[RequestMoneyError.NO_UPI_COMBINATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr6[RequestMoneyError.USER_NOT_ONBOARDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused26) {
            }
            osx7Pl0E = iArr6;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Wg91SLQ extends SuspendLambda implements Function2 {
        final /* synthetic */ Activity $activity;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPCChat njNibPNp;

            public MY3jR(VPCChat vPCChat) {
                this.njNibPNp = vPCChat;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Y2.Gyx10a gyx10a, Continuation continuation) {
                VPCChat.kZTVc(this.njNibPNp, gyx10a, null, 2, null);
                this.njNibPNp.dJso1(gyx10a);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Wg91SLQ(Activity activity, Continuation<? super Wg91SLQ> continuation) {
            super(2, continuation);
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new Wg91SLQ(this.$activity, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a = VPCChat.this.preLoadMoneyTransfer.eszJ2B0a(this.$activity, androidx.lifecycle.CuakH3s9.eszJ2B0a(VPCChat.this));
                MY3jR mY3jR = new MY3jR(VPCChat.this);
                this.label = 1;
                if (hicDZWEszJ2B0a.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((Wg91SLQ) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XR9Xco extends SuspendLambda implements Function3 {
        final /* synthetic */ p672w2.U080F $channel;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XR9Xco(p672w2.U080F u080f, Continuation<? super XR9Xco> continuation) {
            super(3, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst, com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst aAnYcst2, Continuation<? super com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst> continuation) {
            XR9Xco xR9Xco = VPCChat.this.new XR9Xco(this.$channel, continuation);
            xR9Xco.L$0 = aAnYcst;
            xR9Xco.L$1 = aAnYcst2;
            return xR9Xco.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return VPCChat.this.fgJ48(this.$channel, (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.L$0, (com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) this.L$1);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Exception {
        public static final int $stable = 8;
        private final p672w2.U080F channel;

        public XbU7b(p672w2.U080F channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.channel = channel;
        }

        public final p672w2.U080F getChannel() {
            return this.channel;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class YcaGN extends SuspendLambda implements Function2 {
        final /* synthetic */ TxNotifyData $request;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public YcaGN(TxNotifyData txNotifyData, Continuation<? super YcaGN> continuation) {
            super(2, continuation);
            this.$request = txNotifyData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            YcaGN ycaGN = VPCChat.this.new YcaGN(this.$request, continuation);
            ycaGN.L$0 = obj;
            return ycaGN;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM429constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    VPCChat vPCChat = VPCChat.this;
                    TxNotifyData txNotifyData = this.$request;
                    Result.Companion companion = Result.INSTANCE;
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = vPCChat.repository;
                    CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
                    this.label = 1;
                    obj = rfq3aa8.ax4dV(txNotifyData, userFacing, "ChatSingleChat", this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM429constructorimpl = Result.m429constructorimpl((V2.AAnYcst) obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            return Result.m428boximpl(objM429constructorimpl);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Result<? extends V2.AAnYcst>> continuation) {
            return ((YcaGN) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ZIAa4n extends SuspendLambda implements Function2 {
        int label;

        public ZIAa4n(Continuation<? super ZIAa4n> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new ZIAa4n(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String strFIz14cTt;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                R2.N1vNRFSd n1vNRFSd = VPCChat.this.analyticsManager;
                R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.MLP_BOTTOM_ARROW_CLICK;
                p672w2.U080F mChannel = VPCChat.this.getMChannel();
                if (mChannel == null || (strFIz14cTt = mChannel.fIz14cTt()) == null) {
                    strFIz14cTt = "N/A";
                }
                R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, new String[]{strFIz14cTt}, new String[]{"compose-mlp"}, null, 16, null);
                kotlinx.coroutines.flow.AliKj1I aliKj1I = VPCChat.this._event;
                AAnYcst.RFQ3AA8 rfq3aa8 = new AAnYcst.RFQ3AA8(false, true);
                this.label = 1;
                if (aliKj1I.emit(rfq3aa8, this) == coroutine_suspended) {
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
            return ((ZIAa4n) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ZKBAd implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            List<MenuItem> items = ((MenuItem) obj2).getItems();
            Integer numValueOf = items != null ? Integer.valueOf(items.size()) : null;
            List<MenuItem> items2 = ((MenuItem) obj).getItems();
            return ComparisonsKt.compareValues(numValueOf, items2 != null ? Integer.valueOf(items2.size()) : null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ZQB7k extends SuspendLambda implements Function2 {
        final /* synthetic */ p672w2.U080F $channel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ZQB7k(p672w2.U080F u080f, Continuation<? super ZQB7k> continuation) {
            super(2, continuation);
            this.$channel = u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new ZQB7k(this.$channel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = VPCChat.this.repository;
                p672w2.U080F u080f = this.$channel;
                this.label = 1;
                if (rfq3aa8.pIeOLUO0(u080f, this) == coroutine_suspended) {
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
            return ((ZQB7k) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ZTkvew3 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $message;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Uri $_image;
            final /* synthetic */ String $message;
            int label;
            final /* synthetic */ VPCChat this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCChat vPCChat, String str, Uri uri, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCChat;
                this.$message = str;
                this.$_image = uri;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$message, this.$_image, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.AliKj1I aliKj1I = this.this$0._chatState;
                    com.paytm.android.chat.viewmodels.MY3jR.N1vNRFSd n1vNRFSd = new com.paytm.android.chat.viewmodels.MY3jR.N1vNRFSd(this.$message, this.$_image);
                    this.label = 1;
                    if (aliKj1I.emit(n1vNRFSd, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ZTkvew3(String str, Continuation<? super ZTkvew3> continuation) {
            super(2, continuation);
            this.$message = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChat.this.new ZTkvew3(this.$message, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        
            if (r8 == r0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
        
            if (kotlinx.coroutines.HicDZW.dUI84(r1, r4, r7) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r8)
                goto L4d
            L13:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1b:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L33
            L1f:
                kotlin.ResultKt.throwOnFailure(r8)
                com.paytm.android.chat.viewmodels.VPCChat r8 = com.paytm.android.chat.viewmodels.VPCChat.this
                kotlinx.coroutines.ZTkvew3 r8 = com.paytm.android.chat.viewmodels.VPCChat.cSLNcU(r8)
                if (r8 == 0) goto L36
                r7.label = r4
                java.lang.Object r8 = r8.rjljd6i(r7)
                if (r8 != r0) goto L33
                goto L4c
            L33:
                android.net.Uri r8 = (android.net.Uri) r8
                goto L37
            L36:
                r8 = r2
            L37:
                kotlinx.coroutines.MNBnd r1 = kotlinx.coroutines.Q5YIo.eLbhX59K()
                com.paytm.android.chat.viewmodels.VPCChat$ZTkvew3$MY3jR r4 = new com.paytm.android.chat.viewmodels.VPCChat$ZTkvew3$MY3jR
                com.paytm.android.chat.viewmodels.VPCChat r5 = com.paytm.android.chat.viewmodels.VPCChat.this
                java.lang.String r6 = r7.$message
                r4.<init>(r5, r6, r8, r2)
                r7.label = r3
                java.lang.Object r8 = kotlinx.coroutines.HicDZW.dUI84(r1, r4, r7)
                if (r8 != r0) goto L4d
            L4c:
                return r0
            L4d:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.ZTkvew3.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((ZTkvew3) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class ZnYtB8l extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ com.paytm.android.chat.viewmodels.MY3jR $state;
            int label;
            final /* synthetic */ VPCChat this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCChat vPCChat, com.paytm.android.chat.viewmodels.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCChat;
                this.$state = mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$state, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.flow.AliKj1I aliKj1I = this.this$0._chatState;
                    com.paytm.android.chat.viewmodels.MY3jR mY3jR = this.$state;
                    this.label = 1;
                    if (aliKj1I.emit(mY3jR, this) == coroutine_suspended) {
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
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public ZnYtB8l(Continuation<? super ZnYtB8l> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            ZnYtB8l znYtB8l = VPCChat.this.new ZnYtB8l(continuation);
            znYtB8l.L$0 = obj;
            return znYtB8l;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(com.paytm.android.chat.viewmodels.MY3jR mY3jR, Continuation<? super Unit> continuation) {
            return ((ZnYtB8l) create(mY3jR, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.paytm.android.chat.viewmodels.MY3jR mY3jR = (com.paytm.android.chat.viewmodels.MY3jR) this.L$0;
            VPCChat vPCChat = VPCChat.this;
            BaseViewModel.wsnPLH(vPCChat, null, new MY3jR(vPCChat, mY3jR, null), 1, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPCChat(com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.managers.syncing.MY3jR syncmanager, com.paytm.android.chat.managers.connectivity.HicDZW nexusManager, MessageMapper.MY3jR mapperFactory, com.paytm.android.chat.data.paging.MY3jR.AAnYcst messagesMediatorFactory, p126e3.LNd998w lNd998w, S2.MY3jR sessionManager, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.usecase.Gyx10a resolvePaymentTransferDetail, com.paytm.android.chat.usecase.moneytransfer.W7Cnq5 preLoadMoneyTransfer, com.paytm.android.chat.usecase.moneytransfer.VVpVRy updateBankName, R2.N1vNRFSd analyticsManager, p097d3.LNd998w preloadMtAnalytics, com.paytm.android.chat.managers.messaging.RFQ3AA8 chatMessagingService, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPreferencesUtil, com.paytm.android.chat.usecase.prefetch.MY3jR channelAndMessagePrefetchUseCase, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase, kotlinx.coroutines.UjGBKKw defaultDispatcher, kotlinx.coroutines.UjGBKKw ioDispatcher, final com.paytm.android.chat.AAnYcst chatCommunicator, com.paytm.android.chat.usecase.channel.Gyx10a pinUnPinUseCase, com.paytm.android.chat.usecase.channel.RFQ3AA8 blockUnblockUseCase, com.paytm.android.chat.managers.file.MY3jR fileCacheManager, com.paytm.android.chat.usecase.messaging.LNd998w localTransferMessageUseCase, com.paytm.android.chat.usecase.messaging.W7Cnq5 messageChangeLogUseCase, com.paytm.android.chat.usecase.N1vNRFSd mapperSeedingUsecase) {
        super(Y2.W7Cnq5.hOK23P5.eszJ2B0a(), chatCommunicator);
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(syncmanager, "syncmanager");
        Intrinsics.checkNotNullParameter(nexusManager, "nexusManager");
        Intrinsics.checkNotNullParameter(mapperFactory, "mapperFactory");
        Intrinsics.checkNotNullParameter(messagesMediatorFactory, "messagesMediatorFactory");
        Intrinsics.checkNotNullParameter(lNd998w, DxFIWmn.GCbaK);
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(resolvePaymentTransferDetail, "resolvePaymentTransferDetail");
        Intrinsics.checkNotNullParameter(preLoadMoneyTransfer, "preLoadMoneyTransfer");
        Intrinsics.checkNotNullParameter(updateBankName, "updateBankName");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(preloadMtAnalytics, "preloadMtAnalytics");
        Intrinsics.checkNotNullParameter(chatMessagingService, "chatMessagingService");
        Intrinsics.checkNotNullParameter(sharedPreferencesUtil, "sharedPreferencesUtil");
        Intrinsics.checkNotNullParameter(channelAndMessagePrefetchUseCase, "channelAndMessagePrefetchUseCase");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(chatCommunicator, "chatCommunicator");
        Intrinsics.checkNotNullParameter(pinUnPinUseCase, "pinUnPinUseCase");
        Intrinsics.checkNotNullParameter(blockUnblockUseCase, "blockUnblockUseCase");
        Intrinsics.checkNotNullParameter(fileCacheManager, "fileCacheManager");
        Intrinsics.checkNotNullParameter(localTransferMessageUseCase, "localTransferMessageUseCase");
        Intrinsics.checkNotNullParameter(messageChangeLogUseCase, "messageChangeLogUseCase");
        Intrinsics.checkNotNullParameter(mapperSeedingUsecase, "mapperSeedingUsecase");
        this.repository = repository;
        this.syncmanager = syncmanager;
        this.nexusManager = nexusManager;
        this.mapperFactory = mapperFactory;
        this.messagesMediatorFactory = messagesMediatorFactory;
        this.utility = lNd998w;
        this.sessionManager = sessionManager;
        this.configStore = configStore;
        this.resolvePaymentTransferDetail = resolvePaymentTransferDetail;
        this.preLoadMoneyTransfer = preLoadMoneyTransfer;
        this.updateBankName = updateBankName;
        this.analyticsManager = analyticsManager;
        this.preloadMtAnalytics = preloadMtAnalytics;
        this.chatMessagingService = chatMessagingService;
        this.sharedPreferencesUtil = sharedPreferencesUtil;
        this.channelAndMessagePrefetchUseCase = channelAndMessagePrefetchUseCase;
        this.daakRolloutUseCase = daakRolloutUseCase;
        this.defaultDispatcher = defaultDispatcher;
        this.ioDispatcher = ioDispatcher;
        this.pinUnPinUseCase = pinUnPinUseCase;
        this.blockUnblockUseCase = blockUnblockUseCase;
        this.fileCacheManager = fileCacheManager;
        this.localTransferMessageUseCase = localTransferMessageUseCase;
        this.messageChangeLogUseCase = messageChangeLogUseCase;
        this.mapperSeedingUsecase = mapperSeedingUsecase;
        this.isVMActive = true;
        this.CHANNEL_HANDLER_ID = "CHANNEL_HANDLER_GROUP_CHANNEL_CHAT";
        this.messagePaymentStatus = new LinkedHashMap();
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(0, 0, null, 7, null);
        this._chatState = aliKj1IAXYSYCVY;
        this.chatState = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY);
        this.onBoardingConfig = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.viewmodels.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPCChat.pJRO5(this.njNibPNp, chatCommunicator);
            }
        });
        this.blackListedVpaConfig = configStore.nyeBEo();
        this.selfTransferCtaConfig = configStore.n84TFkA9();
        this.pssButtonState = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.viewmodels.XR9Xco
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPCChat.cVvgdo(this.njNibPNp);
            }
        });
        this.canAnimate = true;
        this.isGUIInProgress = new AtomicBoolean(false);
        this.messagesSharedFlow = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(1, 0, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 2, null);
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY2 = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(1, 0, null, 6, null);
        this._event = aliKj1IAXYSYCVY2;
        this.event = kotlinx.coroutines.flow.Lx1jI.eszJ2B0a(aliKj1IAXYSYCVY2);
        this.modificationEvents = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(CollectionsKt.emptyList());
        this.joinedMembersSBIDs = CollectionsKt.emptyList();
        this.channelStateFlow = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(null);
        this.selfUserId = sharedPreferencesUtil.getUserId();
        cD2sVQK();
        puVo4fuE();
        v89owQ();
        zmu1x();
        x1WJE9FH();
        eKMa02P();
        xcLzV();
        this.downloadQueue = new LinkedHashSet();
    }

    public static final Y2.W7Cnq5 aYNvW(boolean z10, VPCChat vPCChat, p672w2.U080F u080f, String str, boolean z11, boolean z12, boolean z13, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        int i10 = z10 ? 2 : 1;
        p217h2.MY3jR mY3jR = vPCChat.launchParams;
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, str, i10, u080f.e13FQ6(), null, u080f.myMyVU(), 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, z11, vPCChat.lxTJQA(u080f, mY3jR != null ? mY3jR.getSubTitleDetails() : null), !vPCChat.isDeactivated, z12, z13, null, false, false, null, false, null, 0, null, null, false, 1069545103, 16368, null);
    }

    public static final androidx.paging.ECK8f cOkM2(VPCChat vPCChat, p672w2.U080F u080f) {
        androidx.paging.ECK8f eCK8fE13FQ6 = vPCChat.repository.e13FQ6(u080f.myMyVU(), u080f.sVizei());
        MessageMapper.MY3jR mY3jR = vPCChat.mapperFactory;
        p672w2.U080F u080f2 = vPCChat.mChannel;
        if (u080f2 != null) {
            u080f = u080f2;
        }
        vPCChat.mapper = mY3jR.eszJ2B0a(u080f);
        vPCChat.pagingSource = eCK8fE13FQ6;
        return eCK8fE13FQ6;
    }

    public static final Y2.W7Cnq5 cVesuPTl(String str, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, str, null, false, -1, 14335, null);
    }

    public static final com.paytm.android.chat.utils.GMtmhHQ cVvgdo(final VPCChat vPCChat) {
        return new com.paytm.android.chat.utils.GMtmhHQ(vPCChat.configStore.o2Yc6s8().canUserSeeSplitOnMessageList(vPCChat.sharedPreferencesUtil.eImdmIyv()), vPCChat.configStore.zPJpxWz().contains(vPCChat.sharedPreferencesUtil.eImdmIyv()), vPCChat.blackListedVpaConfig, vPCChat.selfTransferCtaConfig, new Function0() { // from class: com.paytm.android.chat.viewmodels.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(VPCChat.d2pAT(this.njNibPNp));
            }
        });
    }

    public static final Y2.W7Cnq5 catQJwg(com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, n1vNRFSd, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -32769, 16383, null);
    }

    public static final boolean d2pAT(VPCChat vPCChat) {
        return vPCChat.showPSSButtonInBottomSheet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dJso1(Y2.Gyx10a state) {
        String strEszJ2B0a;
        if (!(state instanceof Y2.Gyx10a.AAnYcst)) {
            if (state instanceof Y2.Gyx10a.RFQ3AA8) {
                Y2.Gyx10a.RFQ3AA8 rfq3aa8 = (Y2.Gyx10a.RFQ3AA8) state;
                if (rfq3aa8.eszJ2B0a()) {
                    kizXFy(rfq3aa8.aXYSYCVY(), MessagePaymentStatus.IN_PROGRESS);
                    ut8kMkOs(rfq3aa8.aXYSYCVY(), com.paytm.android.chat.viewmodels.N1vNRFSd.SHOW);
                }
                pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.Qq2TyU2J
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VPCChat.sKXAQ1t((Y2.W7Cnq5) obj);
                    }
                });
                return;
            }
            if (!(state instanceof Y2.Gyx10a.MY3jR)) {
                Unit unit = Unit.INSTANCE;
                return;
            }
            T2.MY3jR.eszJ2B0a.pXVfQS();
            Y2.Gyx10a.MY3jR mY3jR = (Y2.Gyx10a.MY3jR) state;
            ut8kMkOs(mY3jR.zDWsfFRp(), com.paytm.android.chat.viewmodels.N1vNRFSd.HIDE);
            kizXFy(mY3jR.zDWsfFRp(), MessagePaymentStatus.IDLE);
            if (mY3jR.eLbhX59K() && (strEszJ2B0a = mY3jR.eszJ2B0a()) != null && !StringsKt.isBlank(strEszJ2B0a)) {
                csdTuPIG(mY3jR.eszJ2B0a(), com.paytm.android.chat.utils.UjGBKKw.ERROR);
            }
            pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.O0DWnU
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VPCChat.nQhc4EwB((Y2.W7Cnq5) obj);
                }
            });
            return;
        }
        Y2.Gyx10a.AAnYcst aAnYcst = (Y2.Gyx10a.AAnYcst) state;
        boolean z10 = aAnYcst.rjljd6i() == ReceiverUserState.DORMANT || aAnYcst.rjljd6i() == ReceiverUserState.INVITE;
        this.mReceiverUserState = aAnYcst.rjljd6i();
        if (!z10) {
            BaseViewModel.wsnPLH(this, null, new ROakya(state, null), 1, null);
        }
        if (aAnYcst.eLbhX59K()) {
            T2.MY3jR.eszJ2B0a.pXVfQS();
            kizXFy(aAnYcst.osx7Pl0E(), MessagePaymentStatus.IDLE);
            ut8kMkOs(aAnYcst.osx7Pl0E(), com.paytm.android.chat.viewmodels.N1vNRFSd.HIDE);
        }
        p672w2.U080F u080f = this.mChannel;
        if (u080f == null) {
            return;
        }
        G2.VI3TfJlk vI3TfJlkGbFHS2 = u080f.gbFHS2();
        String strEszJ2B0a2 = vI3TfJlkGbFHS2 != null ? vI3TfJlkGbFHS2.eszJ2B0a() : null;
        if (strEszJ2B0a2 != null && aAnYcst.rjljd6i() != null) {
            this.sessionManager.ivfTYNl().put(strEszJ2B0a2, aAnYcst.rjljd6i());
        }
        kEFka3().uYRSwDm(aAnYcst.rjljd6i());
        kEFka3().uTIfLNK0(u080f);
        boolean z11 = (u080f.yiLiUsMh() == null && this.lastMessageId == null) ? false : true;
        aAnYcst.rjljd6i();
        if (!z11) {
            gWHlGdCk(u080f, aAnYcst);
            Unit unit2 = Unit.INSTANCE;
            return;
        }
        ReceiverUserState receiverUserStateRjljd6i = aAnYcst.rjljd6i();
        int i10 = receiverUserStateRjljd6i == null ? -1 : W7Cnq5.eLbhX59K[receiverUserStateRjljd6i.ordinal()];
        if (i10 == 3) {
            lF33E(u080f);
            jm5yZfKh(u080f);
            BaseViewModel.wsnPLH(this, null, new CPitRVD(null), 1, null);
        } else if (i10 != 4) {
            h8vFiYqL(aAnYcst, u080f);
            Unit unit3 = Unit.INSTANCE;
        } else {
            lF33E(u080f);
            bHQIPFRl(u080f);
            BaseViewModel.wsnPLH(this, null, new BcXKTU(null), 1, null);
        }
    }

    public static final Y2.W7Cnq5 dxmdhl6(p672w2.U080F u080f, VPCChat vPCChat, Y2.W7Cnq5 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return Y2.W7Cnq5.aXYSYCVY(state, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, (u080f.cSo0B() || u080f.egsKh().eszJ2B0a() == BehaviourType.GROUP) && vPCChat.quq9gmL(u080f), null, false, null, 0, null, null, false, -1, 16319, null);
    }

    public static final boolean egwiL(p759z2.MY3jR mY3jR, com.paytm.android.chat.utils.AXWzg4r it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.ivfTYNl(), ((z2.MY3jR.AAnYcst) mY3jR).eszJ2B0a());
    }

    public static final Y2.W7Cnq5 ekiPo(com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, n1vNRFSd, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -16385, 16383, null);
    }

    public static final Y2.W7Cnq5 f6F84m(Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -1, 16351, null);
    }

    public static final Y2.W7Cnq5 fhuc3(String str, String str2, p217h2.AliKj1I aliKj1I, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, new Y2.PGzD6265(str, str2, Intrinsics.areEqual(aliKj1I.getShowCta(), Boolean.TRUE), aliKj1I.getWhatsappMessage()), false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -536870913, 16383, null);
    }

    public static final boolean hPPIn(p759z2.MY3jR mY3jR, com.paytm.android.chat.utils.AXWzg4r it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.ivfTYNl(), ((z2.MY3jR.W7Cnq5) mY3jR).eszJ2B0a());
    }

    public static /* synthetic */ void hbAvDA5(VPCChat vPCChat, com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        vPCChat.mWpOmnr5(rfq3aa8, z10, z11);
    }

    public static final Y2.W7Cnq5 iAHTCl(String str, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, str, false, false, false, null, false, false, null, false, null, 0, null, null, false, -1, 16382, null);
    }

    public static final Y2.W7Cnq5 idA9qq(VPCChat vPCChat, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, new Y2.GMtmhHQ(vPCChat.messagesSharedFlow), false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -3, 16383, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x008e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a5, code lost:
    
        if (r2.sVizei(r4, r9, r0) == r1) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00fa, code lost:
    
        if (r2.sVizei(r4, null, r0) == r1) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0138, code lost:
    
        if (r3.yiLiUsMh(r4, r10, r0) == r1) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x016d, code lost:
    
        if (r2.ceTXybVl(r3, r9, r0) == r1) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0190, code lost:
    
        if (r2.sVizei(r4, null, r0) == r1) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object jac3rpKK(final p759z2.MY3jR r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.jac3rpKK(z2.MY3jR, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void jjhZYMmG(VPCChat vPCChat, p672w2.U080F u080f, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            u080f = null;
        }
        vPCChat.iAc5tE(u080f);
    }

    public static /* synthetic */ void kZTVc(VPCChat vPCChat, Y2.Gyx10a gyx10a, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        vPCChat.cb8NZGY(gyx10a, str);
    }

    public static /* synthetic */ void n9X1Hwmn(VPCChat vPCChat, Activity activity, String str, MTSDKReceiverDetail mTSDKReceiverDetail, MPCChatSourceTracker mPCChatSourceTracker, String str2, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str2 = null;
        }
        vPCChat.j22Ow9vN(activity, str, mTSDKReceiverDetail, mPCChatSourceTracker, str2);
    }

    public static final Y2.W7Cnq5 nQhc4EwB(Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -67108865, 16383, null);
    }

    public static final Y2.W7Cnq5 nZssKt(Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -134217729, 16383, null);
    }

    public static /* synthetic */ Object ngYtJ1cC(VPCChat vPCChat, p672w2.U080F u080f, String str, boolean z10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return vPCChat.a3NdtE(u080f, str, z10, continuation);
    }

    public static final Y2.W7Cnq5 oBgel(VPCChat vPCChat, p672w2.U080F u080f, Y2.W7Cnq5 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return Y2.W7Cnq5.aXYSYCVY(state, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, vPCChat.quq9gmL(u080f), null, false, null, 0, null, null, false, -1, 16319, null);
    }

    public static final Y2.W7Cnq5 oXxpXY(VPCChat vPCChat, p672w2.U080F u080f, Y2.W7Cnq5 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return Y2.W7Cnq5.aXYSYCVY(state, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, vPCChat.quq9gmL(u080f), null, false, null, 0, null, null, false, -1, 16319, null);
    }

    public static final Y2.W7Cnq5 p6iT88D(boolean z10, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, z10, -1, 8191, null);
    }

    public static final com.paytm.android.chat.usecase.onboarding.AAnYcst pJRO5(VPCChat vPCChat, com.paytm.android.chat.AAnYcst aAnYcst) {
        return new com.paytm.android.chat.usecase.onboarding.AAnYcst(vPCChat.configStore, vPCChat.utility, vPCChat.sharedPreferencesUtil, aAnYcst, vPCChat.ioDispatcher);
    }

    public static final Y2.W7Cnq5 pWVfDNv(Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, "", false, false, false, null, true, false, null, false, null, 0, null, null, false, -1, 16350, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Y2.W7Cnq5 qH1ZRC(VPCChat vPCChat, Ref.BooleanRef booleanRef, com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8, Ref.ObjectRef objectRef, boolean z10, boolean z11, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, z10, false, null, null, null, null, null, false, false, false, false, !vPCChat.isOnBoardingDismissedForcefully, booleanRef.element && !it2.egsKh() && rfq3aa8.rtsRj(), (String) objectRef.element, rfq3aa8, z11, null, null, null, !vPCChat.isOnBoardingDismissedForcefully, false, null, false, false, false, null, false, (rfq3aa8.yxejkub() || it2.egsKh()) ? false : true, null, false, null, 0, null, null, false, -1203767297, 16319, null);
    }

    public static final Y2.W7Cnq5 qg4zObi(String str, String str2, p217h2.AXWzg4r aXWzg4r, String str3, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, new Y2.RkdvoZ(str, str2, Intrinsics.areEqual(aXWzg4r.getShowCta(), Boolean.TRUE), str3), null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -268435457, 16383, null);
    }

    public static final Y2.W7Cnq5 rNBr2J6(List list, VPCChat vPCChat, p672w2.U080F u080f, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, ComposeList.INSTANCE.eszJ2B0a(list), false, vPCChat.quq9gmL(u080f), null, false, null, 0, null, null, false, -1, 16303, null);
    }

    public static final Y2.W7Cnq5 rezJjFJo(Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -268435457, 16383, null);
    }

    public static final Y2.W7Cnq5 rmtav5sj(VPCChat vPCChat, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, vPCChat.jG3Kcwxd(), null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -2, 16383, null);
    }

    public static final Y2.W7Cnq5 rnrPz2FW(com.paytm.android.chat.viewmodels.N1vNRFSd n1vNRFSd, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, n1vNRFSd, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -65537, 16383, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s7zrvy2V(p672w2.U080F u080f) {
        this.mChannel = u080f;
        if (u080f != null) {
            BaseViewModel.wsnPLH(this, null, new O0DWnU(pl7gz(u080f), null), 1, null);
        }
    }

    public static final Y2.W7Cnq5 sKXAQ1t(Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, true, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -67108865, 16383, null);
    }

    public static final boolean tEbMphw(p759z2.MY3jR mY3jR, com.paytm.android.chat.utils.AXWzg4r it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Intrinsics.areEqual(it2.ivfTYNl(), ((p759z2.MY3jR.C2390MY3jR) mY3jR).eszJ2B0a());
    }

    public static final Y2.W7Cnq5 tGEOvI2(VPCChat vPCChat, androidx.compose.ui.text.LNd998w lNd998w, Y2.W7Cnq5 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return Y2.W7Cnq5.aXYSYCVY(state, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, lNd998w, false, vPCChat.kEFka3().q1ORKN(), 0, null, null, false, -1, 15743, null);
    }

    public static final Y2.W7Cnq5 vo5p9AUA(boolean z10, boolean z11, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, z10, false, null, z11, null, 0, null, null, false, -1, 16095, null);
    }

    public static final String wAaBOFLE(boolean z10, boolean z11) {
        if (z10) {
            return "1";
        }
        return z11 ? "2" : "";
    }

    public static final Y2.W7Cnq5 wPmIc(VPCChat vPCChat, p672w2.U080F u080f, Y2.W7Cnq5 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return Y2.W7Cnq5.aXYSYCVY(state, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, true, vPCChat.quq9gmL(u080f), null, true, null, 0, null, null, false, -1, 16031, null);
    }

    public static final void xAtQNfA(VPCChat vPCChat, String str, String str2) {
        kotlinx.coroutines.IDClkQ0 iDClkQ0;
        kotlinx.coroutines.IDClkQ0 iDClkQ1 = vPCChat.headerStatusAnimation;
        if (iDClkQ1 != null && iDClkQ1.isActive() && (iDClkQ0 = vPCChat.headerStatusAnimation) != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        vPCChat.headerStatusAnimation = BaseViewModel.wsnPLH(vPCChat, null, vPCChat.new Lx1jI(str, str2, null), 1, null);
    }

    public static final Y2.W7Cnq5 ymaVJO(Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -536870913, 16383, null);
    }

    public static final Y2.W7Cnq5 zECWbFJ(Y2.W7Cnq5 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return Y2.W7Cnq5.aXYSYCVY(state, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -1, 16319, null);
    }

    public static final Y2.W7Cnq5 zJbzlQN(Y2.Gyx10a.AAnYcst aAnYcst, String str, String str2, GoToBusinessAcConfig goToBusinessAcConfig, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, new Y2.IMpOqqn(aAnYcst.ivfTYNl(), str, str2, Intrinsics.areEqual(goToBusinessAcConfig.getShowCta(), Boolean.TRUE)), null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -134217729, 16383, null);
    }

    public static final Y2.W7Cnq5 zQo6G(int i10, Y2.W7Cnq5 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Y2.W7Cnq5.aXYSYCVY(it2, false, null, false, false, null, 0, null, null, null, i10 >= 0 ? i10 : 0, null, false, false, null, null, null, null, null, false, false, false, false, false, false, null, null, false, null, null, null, false, false, null, false, false, false, null, false, false, null, false, null, 0, null, null, false, -513, 16383, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object a3NdtE(p672w2.U080F u080f, String str, boolean z10, Continuation continuation) {
        LzHtV lzHtV;
        ReceiverUserState receiverUserState;
        p672w2.U080F u080f2;
        com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8;
        ReceiverUserState receiverUserState2;
        boolean z11;
        p672w2.U080F u080f3;
        ReceiverUserState receiverUserState3;
        SubTitleDetails subTitleDetails;
        BankingInfo bankingInfo;
        p672w2.U080F u080f4 = u080f;
        boolean z12 = z10;
        if (continuation instanceof LzHtV) {
            lzHtV = (LzHtV) continuation;
            int i10 = lzHtV.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lzHtV.label = i10 - Integer.MIN_VALUE;
            } else {
                lzHtV = new LzHtV(continuation);
            }
        } else {
            lzHtV = new LzHtV(continuation);
        }
        LzHtV lzHtV2 = lzHtV;
        Object objAXYSYCVY = lzHtV2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lzHtV2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objAXYSYCVY);
            p217h2.MY3jR mY3jR = this.launchParams;
            if (mY3jR != null && (subTitleDetails = mY3jR.getSubTitleDetails()) != null && (bankingInfo = subTitleDetails.getBankingInfo()) != null && (receiverUserState = bankingInfo.getReceiverUserState()) != null) {
                receiverUserState = receiverUserState;
            } else if (this.isWalletUser) {
                ReceiverUserState receiverUserState4 = ReceiverUserState.WALLET;
                receiverUserState = receiverUserState4;
            } else {
                receiverUserState = null;
            }
            int i12 = receiverUserState == null ? -1 : W7Cnq5.eLbhX59K[receiverUserState.ordinal()];
            if (i12 != 1) {
                if (i12 == 2 || i12 == 3 || i12 == 4) {
                    if (receiverUserState == ReceiverUserState.USER_NOT_SEEDED_ON_MAPPER) {
                        vdTItb1();
                    }
                    p217h2.MY3jR mY3jR2 = this.launchParams;
                    if (mY3jR2 != null) {
                        com.paytm.android.chat.usecase.onboarding.MY3jR mY3jRQLTwSRg = qLTwSRg();
                        com.paytm.android.chat.utils.GMtmhHQ gMtmhHQKEFka3 = kEFka3();
                        lzHtV2.L$0 = u080f4;
                        lzHtV2.L$1 = receiverUserState;
                        lzHtV2.Z$0 = z12;
                        lzHtV2.label = 1;
                        ReceiverUserState receiverUserState5 = receiverUserState;
                        objAXYSYCVY = mY3jRQLTwSRg.aXYSYCVY(u080f4, mY3jR2, receiverUserState5, gMtmhHQKEFka3, str, lzHtV2);
                        if (objAXYSYCVY != coroutine_suspended) {
                            receiverUserState2 = receiverUserState5;
                            z11 = z12;
                            u080f3 = u080f;
                            rfq3aa8 = (com.paytm.android.chat.usecase.onboarding.RFQ3AA8) objAXYSYCVY;
                            z12 = z11;
                            receiverUserState = receiverUserState2;
                            u080f2 = u080f3;
                        }
                    }
                } else {
                    p217h2.MY3jR mY3jR3 = this.launchParams;
                    if (mY3jR3 != null) {
                        com.paytm.android.chat.usecase.onboarding.MY3jR mY3jRQLTwSRg2 = qLTwSRg();
                        com.paytm.android.chat.utils.GMtmhHQ gMtmhHQKEFka4 = kEFka3();
                        lzHtV2.L$0 = u080f4;
                        lzHtV2.L$1 = receiverUserState;
                        lzHtV2.Z$0 = z12;
                        lzHtV2.label = 2;
                        objAXYSYCVY = mY3jRQLTwSRg2.zDWsfFRp(u080f4, mY3jR3, gMtmhHQKEFka4, str, lzHtV2);
                        if (objAXYSYCVY != coroutine_suspended) {
                            receiverUserState3 = receiverUserState;
                            rfq3aa8 = (com.paytm.android.chat.usecase.onboarding.RFQ3AA8) objAXYSYCVY;
                            u080f2 = u080f4;
                            receiverUserState = receiverUserState3;
                        }
                    } else {
                        rfq3aa8 = null;
                        u080f2 = u080f4;
                    }
                }
                return coroutine_suspended;
            }
            u080f2 = u080f;
            rfq3aa8 = null;
        } else if (i11 == 1) {
            z11 = lzHtV2.Z$0;
            receiverUserState2 = (ReceiverUserState) lzHtV2.L$1;
            u080f3 = (p672w2.U080F) lzHtV2.L$0;
            ResultKt.throwOnFailure(objAXYSYCVY);
            rfq3aa8 = (com.paytm.android.chat.usecase.onboarding.RFQ3AA8) objAXYSYCVY;
            z12 = z11;
            receiverUserState = receiverUserState2;
            u080f2 = u080f3;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z13 = lzHtV2.Z$0;
            receiverUserState3 = (ReceiverUserState) lzHtV2.L$1;
            p672w2.U080F u080f5 = (p672w2.U080F) lzHtV2.L$0;
            ResultKt.throwOnFailure(objAXYSYCVY);
            z12 = z13;
            u080f4 = u080f5;
            rfq3aa8 = (com.paytm.android.chat.usecase.onboarding.RFQ3AA8) objAXYSYCVY;
            u080f2 = u080f4;
            receiverUserState = receiverUserState3;
        }
        if (rfq3aa8 != null) {
            hbAvDA5(this, com.paytm.android.chat.usecase.onboarding.RFQ3AA8.aXYSYCVY(rfq3aa8, null, null, null, null, null, null, null, false, false, false, false, null, null, null, false, false, false, false, null, null, null, null, null, false, null, lw3QOa(rfq3aa8.oyaOvpOs()), 33554431, null), false, false, 4, null);
            w3z30k(u080f2, receiverUserState);
        } else if (z12) {
            yhZm6(u080f2);
        }
        return Unit.INSTANCE;
    }

    public final com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst adXMZ(p672w2.U080F channel) {
        if (!Intrinsics.areEqual(this.configStore.c1pvtY().isEnabled(), Boolean.TRUE) || !StringsKt.equals(channel.fIz14cTt(), ChannelCustomType.Types.P2C.VPA, true)) {
            return null;
        }
        long jEszJ2B0a = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
        com.paytm.android.chat.ui.components.message.ZnYtB8l znYtB8l = new com.paytm.android.chat.ui.components.message.ZnYtB8l(null, null, this.utility.q1ORKN(com.paytm.android.chat.LksRT6.chat_refer_and_earn_widget_content, channel.aB0u11()), null, CollectionsKt.listOf(new com.paytm.android.chat.data.models.messages.H8UuVVi(this.utility.getString(com.paytm.android.chat.LksRT6.chat_refer_and_earn_widget_cta), this.configStore.c1pvtY().getCtaDeeplink(), "DEEPLINK")), null);
        C2.RFQ3AA8 rfq3aa8 = new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList()));
        ChatMessageState chatMessageState = ChatMessageState.READ;
        String strIvfTYNl = com.paytm.android.chat.utils.NUIvmoc.ivfTYNl(jEszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "formatTimeWithMarker(...)");
        com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd n1vNRFSd = new com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd("runtime_refer_widget_id", rfq3aa8, false, "other_sender_id", jEszJ2B0a, jEszJ2B0a, "GENERIC_NOTIF", false, "runtime_refer_widget_id", null, null, null, null, this.utility.uTIfLNK0(jEszJ2B0a), null, false, chatMessageState, znYtB8l, strIvfTYNl, null, null, false, 0, 0, true, false, null, false, 14680192, null);
        n1vNRFSd.toString();
        return new com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst(n1vNRFSd, "runtime_refer_widget_id");
    }

    /* JADX INFO: renamed from: aunfN, reason: from getter */
    public final boolean getShowingInvite() {
        return this.showingInvite;
    }

    public final void b1ifR025(Context context, p672w2.U080F channel, String payClickId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(payClickId, "payClickId");
        if (this.preLoadMTCalled) {
            return;
        }
        this.preLoadMTCalled = true;
        q621agW(this.ioDispatcher, new Q5YIo(context, channel, payClickId, null));
    }

    public final Object bBHqyf(p672w2.U080F u080f, Continuation continuation) {
        if (this.daakRolloutUseCase.eszJ2B0a(u080f.fIz14cTt())) {
            u080f.myMyVU();
            return sRtu3PUY(continuation);
        }
        u080f.myMyVU();
        return xnFvJEz(u080f);
    }

    public final void bHQIPFRl(p672w2.U080F channel) {
        final p217h2.AliKj1I aliKj1IGA0EO = this.configStore.gA0EO();
        if (aliKj1IGA0EO == null) {
            return;
        }
        if (channel.gGesuy64() || !Intrinsics.areEqual(aliKj1IGA0EO.getEnabled(), Boolean.TRUE)) {
            return;
        }
        String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(aliKj1IGA0EO.getWhatsappImageUrl());
        this.mapperInviteImageDeferred = strGA0EO != null ? kotlinx.coroutines.Lx1jI.aXYSYCVY(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new HUwff(strGA0EO, this, null), 3, null) : null;
        final String strGA0EO2 = com.paytm.android.chat.Bv3FS.gA0EO(getChatCommunicator().zDWsfFRp(aliKj1IGA0EO.getNoteLocalisedKey()));
        if (strGA0EO2 == null && (strGA0EO2 = aliKj1IGA0EO.getNoteContent()) == null) {
            strGA0EO2 = "";
        }
        String strGA0EO3 = com.paytm.android.chat.Bv3FS.gA0EO(getChatCommunicator().zDWsfFRp(aliKj1IGA0EO.getCtaLocalisedKey()));
        final String str = (strGA0EO3 == null && (strGA0EO3 = aliKj1IGA0EO.getCtaLbl()) == null) ? "" : strGA0EO3;
        dqdxF(strGA0EO2);
    }

    public final boolean baCZg(p672w2.U080F channel) {
        p217h2.TPlO3 tPlO3IvfTYNl;
        return StringsKt.equals$default(channel.fIz14cTt(), ChannelCustomType.Types.P2C.STORE, false, 2, null) && x2.N1vNRFSd.MY3jR.oZ7qYn(channel.oG3PNj(), null, 1, null) && !(this.configStore.bJd1xA() && ((channel.gGesuy64() || (tPlO3IvfTYNl = x2.N1vNRFSd.MY3jR.ivfTYNl(channel.oG3PNj(), null, 1, null)) == null) ? false : tPlO3IvfTYNl.eTQUrp()));
    }

    public final String c7YX1WU9(p672w2.U080F channel) {
        String name;
        p217h2.MY3jR mY3jR = this.launchParams;
        MobileNumberChatPayeeUser vpaFlowMobilePayeeUser = mY3jR != null ? mY3jR.getVpaFlowMobilePayeeUser() : null;
        return (vpaFlowMobilePayeeUser == null || (name = vpaFlowMobilePayeeUser.getName()) == null || StringsKt.isBlank(name)) ? channel.aB0u11() : vpaFlowMobilePayeeUser.getName();
    }

    public final void c7h0nDNJ(String ctaText, String source) {
        String strName;
        String strFIz14cTt;
        ChatType chatTypeAXYSYCVY;
        Intrinsics.checkNotNullParameter(source, "source");
        p672w2.U080F u080f = this.mChannel;
        p701x2.MY3jR mY3jR = u080f != null ? new p701x2.MY3jR(u080f) : null;
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.MAPPER_INVITE_SCREEN_CTA;
        if (mY3jR == null || (chatTypeAXYSYCVY = mY3jR.aXYSYCVY()) == null || (strName = chatTypeAXYSYCVY.name()) == null) {
            strName = "";
        }
        p217h2.MY3jR mY3jR2 = this.launchParams;
        String str = (mY3jR2 == null || !mY3jR2.isFromMT()) ? "chat" : "MT";
        p672w2.U080F u080f2 = this.mChannel;
        if (u080f2 == null || (strFIz14cTt = u080f2.fIz14cTt()) == null) {
            strFIz14cTt = "N/A";
        }
        if (ctaText == null) {
            ctaText = "N/A";
        }
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, new String[]{source, strName, str, strFIz14cTt, ctaText}, new String[]{"compose-mlp"}, null, 16, null);
    }

    public final void cD2sVQK() {
        q621agW(this.ioDispatcher, new GU39Hcg(null));
    }

    public final void cYUiV() {
        p672w2.U080F u080f = this.mChannel;
        if (u080f != null) {
            kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.channelObserveJob;
            if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
                this.channelObserveJob = BaseViewModel.wsnPLH(this, null, new Kuh1mAB7(u080f, null), 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: ca3iT, reason: from getter */
    public final com.paytm.android.chat.bean.jsonbean.U080F getMUserInfoJson() {
        return this.mUserInfoJson;
    }

    public final void cb8NZGY(Y2.Gyx10a state, String textOnCtaForPulse) {
        String strFIz14cTt;
        p097d3.LNd998w lNd998w = this.preloadMtAnalytics;
        p672w2.U080F u080f = this.mChannel;
        String str = (u080f == null || (strFIz14cTt = u080f.fIz14cTt()) == null) ? "N/A" : strFIz14cTt;
        p217h2.MY3jR mY3jR = this.launchParams;
        String str2 = (mY3jR == null || !mY3jR.isFromMT()) ? "Chat" : "MT";
        boolean zYxejkub = this.syncmanager.yxejkub();
        String str3 = this.payButtonClickSource;
        String str4 = (String) this.analyticsManager.jAM6dcNA(this.mChannel, null).getFirst();
        if (textOnCtaForPulse == null) {
            textOnCtaForPulse = "N/A";
        }
        lNd998w.eszJ2B0a(state, "main-chat-screen", str, str2, zYxejkub, str3, str4, new String[]{"compose-mlp", "", "", textOnCtaForPulse});
    }

    public final void csdTuPIG(String message, com.paytm.android.chat.utils.UjGBKKw snackBarVariant) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(snackBarVariant, "snackBarVariant");
        BaseViewModel.wsnPLH(this, null, new Bv3FS(message, snackBarVariant, null), 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:53:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00eb A[PHI: r9
  0x00eb: PHI (r9v10 java.lang.String) = (r9v6 java.lang.String), (r9v11 java.lang.String) binds: [B:64:0x00f6, B:58:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:68:0x0103  */
    /* JADX WARN: Code duplicated, block: B:70:0x0107  */
    /* JADX WARN: Code duplicated, block: B:77:0x0132  */
    /* JADX WARN: Code duplicated, block: B:84:0x015a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d1Kf5(p217h2.MY3jR launchParams, p672w2.U080F channel) {
        String strName;
        CJRCommonNetworkCall.VerticalId verticalID;
        String str;
        boolean zJwHWK;
        boolean z10;
        String strFIz14cTt;
        Object objCn2fu;
        String strValueOf;
        MPCChatSourceTracker source;
        MPCPulseFlow pulseFlow;
        String strFIz14cTt2;
        String str2;
        String label5;
        String strDUI84;
        String str3;
        String strFIz14cTt3;
        MPCChatSourceTracker source2 = launchParams.getSource();
        if (source2 == null || (strName = source2.getName()) == null) {
            MPCChatSourceTracker source3 = launchParams.getSource();
            strName = (source3 == null || (verticalID = source3.getVerticalID()) == null) ? null : verticalID.name();
        }
        if (launchParams.isFromDeeplink() || launchParams.isFromFCM()) {
            strName = "Deeplink";
        } else {
            if (!launchParams.isFromMT()) {
                if (strName == null || StringsKt.isBlank(strName)) {
                    str = "Chat";
                }
                Pair pairRtsRj = R2.N1vNRFSd.rtsRj(this.analyticsManager, channel, null, 2, null);
                String strValueOf2 = String.valueOf(this.isNewChannel);
                if (channel != null) {
                    zJwHWK = channel.jwHWK();
                } else {
                    zJwHWK = false;
                }
                if (channel == null && channel.rrOpSI() != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
                R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.CHAT_SCREEN_LOAD;
                String[] strArr = new String[6];
                strArr[0] = pairRtsRj.getFirst();
                strArr[1] = str;
                if (channel != null || (strFIz14cTt = channel.fIz14cTt()) == null) {
                    strFIz14cTt = "N/A";
                }
                strArr[2] = strFIz14cTt;
                strArr[3] = strValueOf2;
                if (channel != null || (objCn2fu = channel.cn2fu()) == null) {
                    objCn2fu = "N/A";
                }
                strArr[4] = objCn2fu.toString();
                if (channel != null || (strValueOf = String.valueOf(jpIDt(channel))) == null) {
                    strValueOf = "N/A";
                }
                strArr[5] = strValueOf;
                R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, strArr, new String[]{"compose-mlp", wAaBOFLE(zJwHWK, z10)}, null, 16, null);
                source = launchParams.getSource();
                if (source != null) {
                    pulseFlow = source.getPulseFlow(com.paytm.android.chat.Bv3FS.dUI84(launchParams, "Chat"));
                } else {
                    pulseFlow = null;
                }
                launchParams.getSource();
                String strGmzPK = gmzPK();
                R2.N1vNRFSd n1vNRFSd2 = this.analyticsManager;
                R2.W7Cnq5 w7Cnq6 = R2.W7Cnq5.MT_CHAT_SCREEN_LOADED;
                if (pulseFlow != null || (strFIz14cTt2 = pulseFlow.getLabel4()) == null) {
                    if (channel != null) {
                        strFIz14cTt2 = channel.fIz14cTt();
                    } else {
                        strFIz14cTt2 = null;
                    }
                    if (strFIz14cTt2 == null) {
                        str2 = "N/A";
                    } else {
                        str2 = strFIz14cTt2;
                    }
                } else {
                    str2 = strFIz14cTt2;
                }
                if (pulseFlow != null) {
                    label5 = pulseFlow.getLabel5();
                } else {
                    label5 = null;
                }
                R2.N1vNRFSd.q1ORKN(n1vNRFSd2, strGmzPK, w7Cnq6, "/mt_main_chat_screen", "compose-mlp", "", "", "", str2, label5, pulseFlow != null ? pulseFlow.getLabel6() : null, null, null, 3072, null);
                R2.N1vNRFSd n1vNRFSd3 = this.analyticsManager;
                if (pulseFlow != null || (strDUI84 = pulseFlow.getEventCategory()) == null) {
                    strDUI84 = com.paytm.android.chat.Bv3FS.dUI84(launchParams, "Chat");
                }
                String str4 = strDUI84;
                R2.W7Cnq5 w7Cnq7 = R2.W7Cnq5.PAY_CTA_POSITION_IMPRESSION;
                String str5 = (String) pairRtsRj.getFirst();
                String strMMP995 = mMP995();
                String strValueOf3 = String.valueOf(this.syncmanager.yxejkub());
                if (channel != null || (strFIz14cTt3 = channel.fIz14cTt()) == null) {
                    str3 = "N/A";
                } else {
                    str3 = strFIz14cTt3;
                }
                R2.N1vNRFSd.q1ORKN(n1vNRFSd3, str4, w7Cnq7, "/mt_main_chat_screen", "compose-mlp", str5, strMMP995, strValueOf2, strValueOf3, str, str3, null, null, 3072, null);
            }
            strName = "MT";
        }
        str = strName;
        Pair pairRtsRj2 = R2.N1vNRFSd.rtsRj(this.analyticsManager, channel, null, 2, null);
        String strValueOf4 = String.valueOf(this.isNewChannel);
        if (channel != null) {
            zJwHWK = channel.jwHWK();
        } else {
            zJwHWK = false;
        }
        if (channel == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        R2.N1vNRFSd n1vNRFSd4 = this.analyticsManager;
        R2.W7Cnq5 w7Cnq8 = R2.W7Cnq5.CHAT_SCREEN_LOAD;
        String[] strArr2 = new String[6];
        strArr2[0] = pairRtsRj2.getFirst();
        strArr2[1] = str;
        if (channel != null) {
            strFIz14cTt = "N/A";
        } else {
            strFIz14cTt = "N/A";
        }
        strArr2[2] = strFIz14cTt;
        strArr2[3] = strValueOf4;
        if (channel != null) {
            objCn2fu = "N/A";
        } else {
            objCn2fu = "N/A";
        }
        strArr2[4] = objCn2fu.toString();
        if (channel != null) {
            strValueOf = "N/A";
        } else {
            strValueOf = "N/A";
        }
        strArr2[5] = strValueOf;
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSd4, "main-chat-screen", w7Cnq8, strArr2, new String[]{"compose-mlp", wAaBOFLE(zJwHWK, z10)}, null, 16, null);
        source = launchParams.getSource();
        if (source != null) {
            pulseFlow = source.getPulseFlow(com.paytm.android.chat.Bv3FS.dUI84(launchParams, "Chat"));
        } else {
            pulseFlow = null;
        }
        launchParams.getSource();
        String strGmzPK2 = gmzPK();
        R2.N1vNRFSd n1vNRFSd5 = this.analyticsManager;
        R2.W7Cnq5 w7Cnq9 = R2.W7Cnq5.MT_CHAT_SCREEN_LOADED;
        if (pulseFlow != null) {
            if (channel != null) {
                strFIz14cTt2 = channel.fIz14cTt();
            } else {
                strFIz14cTt2 = null;
            }
            if (strFIz14cTt2 == null) {
                str2 = "N/A";
            } else {
                str2 = strFIz14cTt2;
            }
        } else {
            if (channel != null) {
                strFIz14cTt2 = channel.fIz14cTt();
            } else {
                strFIz14cTt2 = null;
            }
            if (strFIz14cTt2 == null) {
                str2 = "N/A";
            } else {
                str2 = strFIz14cTt2;
            }
        }
        if (pulseFlow != null) {
            label5 = pulseFlow.getLabel5();
        } else {
            label5 = null;
        }
        R2.N1vNRFSd.q1ORKN(n1vNRFSd5, strGmzPK2, w7Cnq9, "/mt_main_chat_screen", "compose-mlp", "", "", "", str2, label5, pulseFlow != null ? pulseFlow.getLabel6() : null, null, null, 3072, null);
        R2.N1vNRFSd n1vNRFSd6 = this.analyticsManager;
        if (pulseFlow != null) {
            strDUI84 = com.paytm.android.chat.Bv3FS.dUI84(launchParams, "Chat");
        } else {
            strDUI84 = com.paytm.android.chat.Bv3FS.dUI84(launchParams, "Chat");
        }
        String str6 = strDUI84;
        R2.W7Cnq5 w7Cnq10 = R2.W7Cnq5.PAY_CTA_POSITION_IMPRESSION;
        String str7 = (String) pairRtsRj2.getFirst();
        String strMMP996 = mMP995();
        String strValueOf5 = String.valueOf(this.syncmanager.yxejkub());
        if (channel != null) {
            str3 = "N/A";
        } else {
            str3 = "N/A";
        }
        R2.N1vNRFSd.q1ORKN(n1vNRFSd6, str6, w7Cnq10, "/mt_main_chat_screen", "compose-mlp", str7, strMMP996, strValueOf4, strValueOf5, str, str3, null, null, 3072, null);
    }

    public final p217h2.MY3jR dNE3s(String mid) {
        String strC7YX1WU9;
        Intrinsics.checkNotNullParameter(mid, "mid");
        CustomerChatPayeeUser customerChatPayeeUser = new CustomerChatPayeeUser(this.sharedPreferencesUtil.eImdmIyv(), this.sharedPreferencesUtil.sMxPLer(), this.sharedPreferencesUtil.getMobileNumber(), null, null);
        p672w2.U080F u080f = this.mChannel;
        if (u080f == null || (strC7YX1WU9 = c7YX1WU9(u080f)) == null) {
            strC7YX1WU9 = "";
        }
        MerchantChatPayeeUser merchantChatPayeeUser = new MerchantChatPayeeUser(mid, strC7YX1WU9, strC7YX1WU9, null);
        p217h2.MY3jR mY3jR = this.launchParams;
        if (mY3jR == null) {
            mY3jR = new p217h2.MY3jR(null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, null, false, -1, 3, null);
        }
        return p217h2.MY3jR.copy$default(mY3jR, "", null, null, null, null, null, customerChatPayeeUser, merchantChatPayeeUser, null, null, false, false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, null, false, -194, 3, null);
    }

    public final boolean dUMDR3(p672w2.U080F channel) {
        if (!this.daakRolloutUseCase.eszJ2B0a(channel.fIz14cTt())) {
            return false;
        }
        p217h2.ItX6BnZf itX6BnZfPIeOLUO0 = this.configStore.pIeOLUO0();
        Long lYdGaB1bU = channel.ydGaB1bU();
        Integer maxHistoryDays = itX6BnZfPIeOLUO0.getMaxHistoryDays();
        itX6BnZfPIeOLUO0.getShowCta();
        itX6BnZfPIeOLUO0.getCtaDeeplink();
        itX6BnZfPIeOLUO0.getMaxHistoryDays();
        return (lYdGaB1bU == null || maxHistoryDays == null || !AppUtilKt.ceTXybVl(lYdGaB1bU.longValue(), maxHistoryDays.intValue(), 0L, 4, null)) ? false : true;
    }

    public final void dq5uT66(final p672w2.U080F channel) {
        final boolean zMOqPmzTu = mOqPmzTu(channel);
        p217h2.Lx1jI lx1jIOsx7Pl0E = this.configStore.osx7Pl0E();
        String strFIz14cTt = channel.fIz14cTt();
        if (strFIz14cTt == null) {
            strFIz14cTt = "";
        }
        final boolean zShouldSupportTwoLineTitle = lx1jIOsx7Pl0E.shouldSupportTwoLineTitle(strFIz14cTt);
        boolean zPl7gz = pl7gz(channel);
        final String strC7YX1WU9 = c7YX1WU9(channel);
        String strAXYSYCVY = x2.AAnYcst.MY3jR.aXYSYCVY(channel.oG3PNj(), null, 1, null);
        final boolean zJpIDt = jpIDt(channel);
        final boolean zOXeC8 = oXeC8(channel);
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.AfGFIA
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCChat.aYNvW(zShouldSupportTwoLineTitle, this, channel, strC7YX1WU9, zMOqPmzTu, zJpIDt, zOXeC8, (Y2.W7Cnq5) obj);
            }
        });
        if (zPl7gz) {
            pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.RNKsLmd
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VPCChat.pWVfDNv((Y2.W7Cnq5) obj);
                }
            });
            return;
        }
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.I1KGSb0S
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCChat.f6F84m((Y2.W7Cnq5) obj);
            }
        });
        if (strAXYSYCVY == null || StringsKt.isBlank(strAXYSYCVY) || !z8FYmQ(channel)) {
            return;
        }
        nDrscDv(channel.aB0u11(), strAXYSYCVY);
    }

    public final void dqdxF(String noteContent) {
        String strFIz14cTt;
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.BOTTOM_BAR_NOTE_IMPRESSION;
        p672w2.U080F u080f = this.mChannel;
        if (u080f == null || (strFIz14cTt = u080f.fIz14cTt()) == null) {
            strFIz14cTt = "";
        }
        String strValueOf = String.valueOf(this.isNewChannel);
        String strValueOf2 = String.valueOf(this.syncmanager.yxejkub());
        p217h2.MY3jR mY3jR = this.launchParams;
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, new String[]{strFIz14cTt, strValueOf, strValueOf2, (mY3jR == null || !mY3jR.isFromMT()) ? "Chat" : "MT", noteContent}, new String[]{"compose-mlp"}, null, 16, null);
    }

    public final void e6J7pX(String source, String id2, String payeeId, String paymentAmount, String comment, p672w2.U080F channel, Boolean isCommentEditable, String textOnCtaForPulse) {
        kotlinx.coroutines.flow.HicDZW hicDZWEszJ2B0a;
        MPCChatSourceTracker source2;
        Map<String, String> extraInfo;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Map map = this.messagePaymentStatus;
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() == MessagePaymentStatus.IN_PROGRESS || entry.getValue() == MessagePaymentStatus.PRE_PROCESSING_IN_PROGRESS) {
                    return;
                }
            }
        }
        p217h2.MY3jR mY3jR = this.launchParams;
        ChatPayeeUser receiver = mY3jR != null ? mY3jR.getReceiver() : null;
        p217h2.MY3jR mY3jR2 = this.launchParams;
        IJRDataModel paymentOption = mY3jR2 != null ? mY3jR2.getPaymentOption() : null;
        p217h2.MY3jR mY3jR3 = this.launchParams;
        boolean zIsVpaEntered = mY3jR3 != null ? mY3jR3.isVpaEntered() : false;
        if (channel.gGesuy64()) {
            hicDZWEszJ2B0a = com.paytm.android.chat.usecase.Gyx10a.MY3jR.eszJ2B0a(this.resolvePaymentTransferDetail, source, channel, null, payeeId, null, paymentAmount, false, comment, isCommentEditable, null, zIsVpaEntered, p497q7.SFMiYa.RESULT_CODE_AUTO_ADD, null);
        } else {
            p217h2.MY3jR mY3jR4 = this.launchParams;
            hicDZWEszJ2B0a = com.paytm.android.chat.usecase.Gyx10a.MY3jR.eszJ2B0a(this.resolvePaymentTransferDetail, source, channel, paymentOption, null, receiver, paymentAmount, false, comment, isCommentEditable, (mY3jR4 == null || (source2 = mY3jR4.getSource()) == null || (extraInfo = source2.getExtraInfo()) == null) ? null : extraInfo.get("mte_cust_id_vpa_dont_use"), zIsVpaEntered, 72, null);
        }
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.egsKh(new AL02fFI(hicDZWEszJ2B0a, null, this, id2, source, textOnCtaForPulse)), new ZnYtB8l(null)), androidx.lifecycle.CuakH3s9.eszJ2B0a(this));
    }

    public final void eKMa02P() {
        q621agW(this.ioDispatcher, new IvVqPzQ(null));
    }

    public final String fNlKEW8(p672w2.U080F channel) {
        String vpa;
        ChatPayeeUser chatPayeeUserEszJ2B0a = x2.XbU7b.MY3jR.eszJ2B0a(channel.oG3PNj(), null, 1, null);
        VpaChatPayeeUser vpaChatPayeeUser = chatPayeeUserEszJ2B0a instanceof VpaChatPayeeUser ? (VpaChatPayeeUser) chatPayeeUserEszJ2B0a : null;
        if (vpaChatPayeeUser != null && (vpa = vpaChatPayeeUser.getVpa()) != null) {
            if (StringsKt.isBlank(vpa)) {
                vpa = null;
            }
            if (vpa != null) {
                return vpa;
            }
        }
        String strEszJ2B0a = x2.N1vNRFSd.MY3jR.eszJ2B0a(channel.oG3PNj(), null, 1, null);
        if (strEszJ2B0a != null) {
            if (StringsKt.isBlank(strEszJ2B0a)) {
                strEszJ2B0a = null;
            }
            if (strEszJ2B0a != null) {
                return AppUtilKt.qLLw0g(strEszJ2B0a);
            }
        }
        return null;
    }

    public final void fRUMnd(p672w2.U080F channel, String mapperInfoType) {
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.VIEW_MAPPER_WIDGET;
        String strFIz14cTt = channel.fIz14cTt();
        if (strFIz14cTt == null) {
            strFIz14cTt = "NA";
        }
        String strIvfTYNl = this.sharedPreferencesUtil.ivfTYNl();
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, new String[]{strFIz14cTt, strIvfTYNl != null ? strIvfTYNl : "NA"}, new String[]{mapperInfoType}, null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void fUgw8K(Context context, com.paytm.android.chat.data.models.messages.H8UuVVi cta, com.paytm.android.chat.data.models.messages.IMpOqqn data, P2.MY3jR listener) {
        String strFIz14cTt;
        String strFIz14cTt2;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strOsx7Pl0E = data.osx7Pl0E();
        String str2 = "";
        String str3 = strOsx7Pl0E == null ? "" : strOsx7Pl0E;
        String strEszJ2B0a = data.eszJ2B0a();
        String str4 = strEszJ2B0a == null ? "" : strEszJ2B0a;
        String strZDWsfFRp = data.zDWsfFRp();
        String str5 = strZDWsfFRp == null ? "" : strZDWsfFRp;
        String strIvfTYNl = data.ivfTYNl();
        String str6 = strIvfTYNl == null ? "" : strIvfTYNl;
        String strRjljd6i = data.rjljd6i();
        String str7 = strRjljd6i == null ? "" : strRjljd6i;
        String strELbhX59K = data.eLbhX59K();
        RequestMoneyActionModel requestMoneyActionModel = new RequestMoneyActionModel(str3, str4, str5, str6, str7, strELbhX59K == null ? "" : strELbhX59K);
        CtaType ctaTypeAXYSYCVY = cta.aXYSYCVY();
        int i10 = ctaTypeAXYSYCVY == null ? -1 : W7Cnq5.ivfTYNl[ctaTypeAXYSYCVY.ordinal()];
        if (i10 == 1) {
            getChatCommunicator().hOK23P5((androidx.lifecycle.RkdvoZ) context, context, requestMoneyActionModel, CollectRequestType.PAY, CtaType.UPI_PAY, listener);
            p217h2.GU39Hcg gU39HcgZYD7SXW6 = zYD7SXW6();
            if ((gU39HcgZYD7SXW6 != null ? gU39HcgZYD7SXW6.eszJ2B0a() : null) != null) {
                p217h2.MY3jR mY3jR = this.launchParams;
                String str8 = (mY3jR == null || !mY3jR.isFromMT()) ? "Chat" : "MT";
                R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
                R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.PAY_CTA_CLICK_SUCCESS;
                String[] strArr = new String[6];
                strArr[0] = n1vNRFSd.jAM6dcNA(this.mChannel, null).getFirst();
                strArr[1] = "RequestCard";
                strArr[2] = String.valueOf(this.isNewChannel);
                strArr[3] = String.valueOf(this.syncmanager.yxejkub());
                strArr[4] = str8;
                p672w2.U080F u080f = this.mChannel;
                if (u080f == null || (strFIz14cTt = u080f.fIz14cTt()) == null) {
                    strFIz14cTt = "N/A";
                }
                strArr[5] = strFIz14cTt;
                R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, strArr, new String[]{"compose-mlp"}, null, 16, null);
                return;
            }
            return;
        }
        if (i10 == 2) {
            getChatCommunicator().hOK23P5((androidx.lifecycle.RkdvoZ) context, context, requestMoneyActionModel, CollectRequestType.DECLINE, CtaType.UPI_CANCEL, listener);
            pdXyh7Bq("Sender", SDKConstants.GA_NO);
            return;
        }
        if (i10 == 3) {
            getChatCommunicator().hOK23P5((androidx.lifecycle.RkdvoZ) context, context, requestMoneyActionModel, CollectRequestType.DECLINE, CtaType.UPI_DECLINE, listener);
            pdXyh7Bq("Receiver", SDKConstants.GA_YES);
            return;
        }
        if (i10 != 4) {
            if (i10 == 5 && (str = this.mChannelUrl) != null) {
                BaseViewModel.wsnPLH(this, null, new DrXCNOo9(TxNotifyData.INSTANCE.aXYSYCVY(str, data), null), 1, null);
                return;
            }
            return;
        }
        getChatCommunicator().hOK23P5((androidx.lifecycle.RkdvoZ) context, context, requestMoneyActionModel, CollectRequestType.MARK_AS_SPAM, CtaType.UPI_MARK_AS_SPAM, listener);
        p217h2.GU39Hcg gU39HcgZYD7SXW7 = zYD7SXW6();
        if (gU39HcgZYD7SXW7 != null) {
            R2.N1vNRFSd n1vNRFSd2 = this.analyticsManager;
            R2.W7Cnq5 w7Cnq6 = R2.W7Cnq5.REQUEST_MARK_AS_SPAM;
            String strName = gU39HcgZYD7SXW7.eszJ2B0a().name();
            String strValueOf = String.valueOf(this.isNewChannel);
            String strValueOf2 = String.valueOf(this.syncmanager.yxejkub());
            p672w2.U080F u080f2 = this.mChannel;
            if (u080f2 != null && (strFIz14cTt2 = u080f2.fIz14cTt()) != null) {
                str2 = strFIz14cTt2;
            }
            R2.N1vNRFSd.uTIfLNK0(n1vNRFSd2, "main-chat-screen", w7Cnq6, new String[]{strName, strValueOf, strValueOf2, str2}, new String[]{"compose-mlp"}, null, 16, null);
        }
    }

    public final String fdmP9GD() {
        return this.configStore.yiLiUsMh();
    }

    public final com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst fgJ48(p672w2.U080F channel, com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst after, com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst before) {
        if (!this.daakRolloutUseCase.eszJ2B0a(channel.fIz14cTt()) || !Intrinsics.areEqual(channel.fIz14cTt(), ChannelCustomType.Types.P2BK.BANK) || before != null || after == null) {
            return null;
        }
        com.paytm.android.chat.data.models.messages.W7Cnq5.MY3jR mY3jR = new com.paytm.android.chat.data.models.messages.W7Cnq5.MY3jR("beneficiary_added_message", new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w(this.utility.q1ORKN(com.paytm.android.chat.LksRT6.chat_beneficiary_added_note, c7YX1WU9(channel)), null, null, 6, null), com.paytm.android.chat.data.models.messages.JQAVH.eszJ2B0a(new androidx.compose.ui.text.LNd998w.RFQ3AA8[0])), false, "", after.zDWsfFRp().eszJ2B0a(), after.zDWsfFRp().eszJ2B0a(), "BENEFICIARY_ADDED_NOTE", false, "beneficiary_added_message", null, null, null, null, "", null, false, null, null, null, null, false, 1097856, null);
        return new com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst(mY3jR, mY3jR.aXYSYCVY());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fhDfH(TxNotifyData txNotifyData, Continuation continuation) {
        QLaNltKD qLaNltKD;
        if (continuation instanceof QLaNltKD) {
            qLaNltKD = (QLaNltKD) continuation;
            int i10 = qLaNltKD.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qLaNltKD.label = i10 - Integer.MIN_VALUE;
            } else {
                qLaNltKD = new QLaNltKD(continuation);
            }
        } else {
            qLaNltKD = new QLaNltKD(continuation);
        }
        Object objDUI84 = qLaNltKD.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = qLaNltKD.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            kotlinx.coroutines.UjGBKKw ujGBKKw = this.ioDispatcher;
            YcaGN ycaGN = new YcaGN(txNotifyData, null);
            qLaNltKD.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, ycaGN, qLaNltKD);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDUI84);
        }
        return ((Result) objDUI84).getValue();
    }

    public final void fl0uGCpi(final String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCChat.cVesuPTl(messageId, (Y2.W7Cnq5) obj);
            }
        });
    }

    public final void fuOP47Cb() {
        this.isOnBoardingDismissedForcefully = true;
        p672w2.U080F u080f = this.mChannel;
        if (u080f != null) {
            unpHX();
            p217h2.GU39Hcg gU39HcgCeTXybVl = u080f.ceTXybVl();
            R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.ONBOARDING_CROSS_CLICK;
            String strName = u080f.gGesuy64() ? "" : gU39HcgCeTXybVl.eszJ2B0a().name();
            String strValueOf = String.valueOf(this.isNewChannel);
            String strValueOf2 = String.valueOf(this.syncmanager.yxejkub());
            p217h2.MY3jR mY3jR = this.launchParams;
            String str = (mY3jR == null || !mY3jR.isFromMT()) ? "Chat" : "MT";
            String strFIz14cTt = u080f.fIz14cTt();
            if (strFIz14cTt == null) {
                strFIz14cTt = "N/A";
            }
            R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, new String[]{strName, "", strValueOf, strValueOf2, str, strFIz14cTt}, new String[]{"compose-mlp"}, null, 16, null);
            this.isOnBoardingDismissed = true;
            yhZm6(u080f);
        }
    }

    public final void gCEutX() {
        p672w2.U080F u080f = this.mChannel;
        if (u080f != null) {
            yhZm6(u080f);
        }
    }

    public final void gTWZq6s(boolean z10) {
        this.isWalletUser = z10;
    }

    public final com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst gW1Jxr(p672w2.U080F channel, com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst after, com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst before) {
        com.paytm.android.chat.data.models.messages.W7Cnq5 w7Cnq5ZDWsfFRp;
        Y2.U080F.MY3jR mY3jR = null;
        if (before != null || !dUMDR3(channel)) {
            return null;
        }
        p217h2.ItX6BnZf itX6BnZfPIeOLUO0 = this.configStore.pIeOLUO0();
        Boolean showCta = itX6BnZfPIeOLUO0.getShowCta();
        boolean zBooleanValue = showCta != null ? showCta.booleanValue() : false;
        String ctaDeeplink = itX6BnZfPIeOLUO0.getCtaDeeplink();
        if (zBooleanValue && ctaDeeplink != null) {
            mY3jR = new Y2.U080F.MY3jR(this.utility.getString(com.paytm.android.chat.LksRT6.chat_pc_max_history_note_cta), ctaDeeplink);
        }
        long jEszJ2B0a = (after == null || (w7Cnq5ZDWsfFRp = after.zDWsfFRp()) == null) ? com.paytm.android.chat.utils.SFMiYa.eszJ2B0a() : w7Cnq5ZDWsfFRp.eszJ2B0a();
        p126e3.LNd998w lNd998w = this.utility;
        int i10 = com.paytm.android.chat.LksRT6.chat_pc_max_history_note_message;
        com.paytm.android.chat.data.models.messages.W7Cnq5.C0947W7Cnq5 c0947W7Cnq5 = new com.paytm.android.chat.data.models.messages.W7Cnq5.C0947W7Cnq5("max_history_message", new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w(lNd998w.getString(i10), null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList())), false, null, jEszJ2B0a, jEszJ2B0a, "MAX_HISTORY_NOTE", false, "max_history_message", null, null, null, null, "", null, false, false, new Y2.U080F(this.utility.getString(i10), mY3jR), 114828, null);
        return new com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst(c0947W7Cnq5, c0947W7Cnq5.aXYSYCVY());
    }

    public final void gWHlGdCk(p672w2.U080F channel, Y2.Gyx10a.AAnYcst state) {
        p217h2.MY3jR mY3jR = this.launchParams;
        if (mY3jR != null && this.lastMessageId == null && channel.yiLiUsMh() == null) {
            BaseViewModel.wsnPLH(this, null, new EY5bX(state, this, channel, mY3jR, null), 1, null);
        }
    }

    public final Object gYrer6(p672w2.U080F u080f, Continuation continuation) {
        q621agW(this.ioDispatcher, new AjKBk(u080f, null));
        return Unit.INSTANCE;
    }

    public final String gmzPK() {
        p217h2.MY3jR mY3jR = this.launchParams;
        MPCChatSourceTracker source = mY3jR != null ? mY3jR.getSource() : null;
        if (source == null) {
            p217h2.MY3jR mY3jR2 = this.launchParams;
            if ((mY3jR2 != null ? mY3jR2.getDlSource() : null) == null) {
                return "to_chat_CHAT_msgListScreen";
            }
            p217h2.MY3jR mY3jR3 = this.launchParams;
            return "to_chat_" + (mY3jR3 != null ? mY3jR3.getDlSource() : null);
        }
        String str = source.getAnLabels().get("event_category");
        if (str != null) {
            return str;
        }
        if (source.getName() == null) {
            return "to_chat_" + source.getVerticalID();
        }
        return "to_chat_" + source.getVerticalID() + "_" + source.getName();
    }

    /* JADX INFO: renamed from: gzG2nSGx, reason: from getter */
    public final String getSelfUserId() {
        return this.selfUserId;
    }

    public final void h8vFiYqL(final Y2.Gyx10a.AAnYcst state, p672w2.U080F channel) {
        G2.VI3TfJlk vI3TfJlkGbFHS2;
        if (channel.gGesuy64() || (vI3TfJlkGbFHS2 = channel.gbFHS2()) == null) {
            return;
        }
        final GoToBusinessAcConfig goToBusinessAcConfigAx4dV = this.configStore.ax4dV();
        if (goToBusinessAcConfigAx4dV != null ? Intrinsics.areEqual(goToBusinessAcConfigAx4dV.getEnabled(), Boolean.TRUE) : false) {
            String strIvfTYNl = state.ivfTYNl();
            if (!(strIvfTYNl == null || StringsKt.isBlank(strIvfTYNl)) && !Intrinsics.areEqual(state.ivfTYNl(), vI3TfJlkGbFHS2.eszJ2B0a())) {
                final String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(getChatCommunicator().zDWsfFRp(goToBusinessAcConfigAx4dV.getNoteLocalisedKey()));
                if (strGA0EO == null && (strGA0EO = goToBusinessAcConfigAx4dV.getNoteContent()) == null) {
                    strGA0EO = "";
                }
                String strGA0EO2 = com.paytm.android.chat.Bv3FS.gA0EO(getChatCommunicator().zDWsfFRp(goToBusinessAcConfigAx4dV.getCtaLocalisedKey()));
                final String str = (strGA0EO2 == null && (strGA0EO2 = goToBusinessAcConfigAx4dV.getCtaLbl()) == null) ? "" : strGA0EO2;
                dqdxF(strGA0EO);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void hE6Cgm(p217h2.MY3jR launchParams, p672w2.U080F channel) {
        String strFIz14cTt;
        MPCChatSourceTracker source = launchParams.getSource();
        String strOZ7qYn = source != null ? com.paytm.android.chat.Bv3FS.oZ7qYn(source) : null;
        if (launchParams.isFromDeeplink() || launchParams.isFromFCM()) {
            strOZ7qYn = "deeplink";
        } else if (launchParams.isFromMT()) {
            strOZ7qYn = "MT";
        } else if (strOZ7qYn == null || StringsKt.isBlank(strOZ7qYn)) {
            strOZ7qYn = "Chat";
        }
        Pair pairRtsRj = R2.N1vNRFSd.rtsRj(this.analyticsManager, channel, null, 2, null);
        String strValueOf = String.valueOf(this.isNewChannel);
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.ONBOARDING_SCREEN_LOAD;
        String[] strArr = new String[6];
        strArr[0] = pairRtsRj.getFirst();
        strArr[1] = String.valueOf(this.syncmanager.yxejkub());
        strArr[2] = strValueOf;
        strArr[3] = strOZ7qYn;
        strArr[4] = "";
        if (channel == null || (strFIz14cTt = channel.fIz14cTt()) == null) {
            strFIz14cTt = "N/A";
        }
        strArr[5] = strFIz14cTt;
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, strArr, new String[]{"compose-mlp"}, null, 16, null);
    }

    public final void hob1ko() {
        ChatPayeeUser receiver;
        ChatPayeeUser receiver2;
        ChatUserType type = null;
        if (this.syncmanager.mTWLV()) {
            T2.MY3jR mY3jR = T2.MY3jR.eszJ2B0a;
            p217h2.MY3jR mY3jR2 = this.launchParams;
            if (mY3jR2 != null && (receiver2 = mY3jR2.getReceiver()) != null) {
                type = receiver2.getType();
            }
            mY3jR.eLbhX59K("online", type);
            return;
        }
        T2.MY3jR mY3jR3 = T2.MY3jR.eszJ2B0a;
        p217h2.MY3jR mY3jR4 = this.launchParams;
        if (mY3jR4 != null && (receiver = mY3jR4.getReceiver()) != null) {
            type = receiver.getType();
        }
        mY3jR3.eLbhX59K(p497q7.SFMiYa.STORE_DISCOVERABILITY_OFFLINE, type);
    }

    public final void i1TWm(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.paymentJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.paymentJob = q621agW(this.ioDispatcher, new Wg91SLQ(activity, null));
    }

    /* JADX INFO: renamed from: i2VlO, reason: from getter */
    public final p672w2.U080F getMChannel() {
        return this.mChannel;
    }

    public final void iAc5tE(p672w2.U080F mpcChannel) {
        String channelUrl;
        SubTitleDetails subTitleDetails;
        BankingInfo bankingInfo;
        if (mpcChannel == null || (channelUrl = mpcChannel.myMyVU()) == null) {
            p217h2.MY3jR mY3jR = this.launchParams;
            channelUrl = mY3jR != null ? mY3jR.getChannelUrl() : null;
        }
        this.mChannelUrl = channelUrl;
        p217h2.MY3jR mY3jR2 = this.launchParams;
        this.mReceiverUserState = (mY3jR2 == null || (subTitleDetails = mY3jR2.getSubTitleDetails()) == null || (bankingInfo = subTitleDetails.getBankingInfo()) == null) ? null : bankingInfo.getReceiverUserState();
        q621agW(this.ioDispatcher, new Qq2TyU2J(mpcChannel, null));
    }

    public final boolean iKLSkMU1() {
        if (jG3Kcwxd()) {
            return false;
        }
        return ((Y2.W7Cnq5) getState().getValue()).egsKh();
    }

    public final void iSYsk6K(final boolean showJumpToBottom) {
        String strFIz14cTt;
        if (Intrinsics.areEqual(this.configStore.ajI4U().getEnableOnMLP(), Boolean.TRUE)) {
            if (showJumpToBottom) {
                R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
                R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.MLP_BOTTOM_ARROW_IMPRESSION;
                p672w2.U080F u080f = this.mChannel;
                if (u080f == null || (strFIz14cTt = u080f.fIz14cTt()) == null) {
                    strFIz14cTt = "N/A";
                }
                R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, new String[]{strFIz14cTt}, new String[]{"compose-mlp"}, null, 16, null);
            }
            pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.AliKj1I
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VPCChat.p6iT88D(showJumpToBottom, (Y2.W7Cnq5) obj);
                }
            });
        }
    }

    public final void ioVdxLDA(String title, String ctaLabel) {
        String strFIz14cTt;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(ctaLabel, "ctaLabel");
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.BOTTOM_BAR_NOTE_CTA_CLICK;
        p672w2.U080F u080f = this.mChannel;
        if (u080f == null || (strFIz14cTt = u080f.fIz14cTt()) == null) {
            strFIz14cTt = "N/A";
        }
        String str = strFIz14cTt;
        String strValueOf = String.valueOf(this.isNewChannel);
        String strValueOf2 = String.valueOf(this.syncmanager.yxejkub());
        p217h2.MY3jR mY3jR = this.launchParams;
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, new String[]{str, strValueOf, strValueOf2, (mY3jR == null || !mY3jR.isFromMT()) ? "Chat" : "MT", title, ctaLabel}, new String[]{"compose-mlp"}, null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j22Ow9vN(Activity activity, String id2, MTSDKReceiverDetail receiverDetail, MPCChatSourceTracker sourceTracker, String textOnCtaForPulse) {
        String strFIz14cTt;
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(sourceTracker, "sourceTracker");
        if (activity == null || receiverDetail == null) {
            return;
        }
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.paymentJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.paymentJob = q621agW(this.ioDispatcher, new VX4rr(activity, id2, receiverDetail, sourceTracker, textOnCtaForPulse, null));
        if (((Y2.W7Cnq5) getState().getValue()).d3penA()) {
            this.payButtonClickSource = "Bottombar";
            p217h2.MY3jR mY3jR = this.launchParams;
            String str = (mY3jR == null || !mY3jR.isFromMT()) ? "Chat" : "MT";
            R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.PAY_CTA_CLICK_SUCCESS;
            String[] strArr = new String[6];
            strArr[0] = n1vNRFSd.jAM6dcNA(this.mChannel, null).getFirst();
            strArr[1] = "Bottombar";
            strArr[2] = String.valueOf(this.isNewChannel);
            strArr[3] = String.valueOf(this.syncmanager.yxejkub());
            strArr[4] = str;
            p672w2.U080F u080f = this.mChannel;
            if (u080f == null || (strFIz14cTt = u080f.fIz14cTt()) == null) {
                strFIz14cTt = "N/A";
            }
            strArr[5] = strFIz14cTt;
            R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, strArr, new String[]{"compose-mlp"}, null, 16, null);
            T2.MY3jR.eszJ2B0a.sMxPLer();
        }
    }

    public final boolean jG3Kcwxd() {
        com.paytm.android.chat.usecase.messaging.MY3jR mY3jR = this.daakRolloutUseCase;
        p672w2.U080F u080f = this.mChannel;
        return mY3jR.eszJ2B0a(u080f != null ? u080f.fIz14cTt() : null);
    }

    public final void jHUNSAOY(String str) {
        this.payButtonClickSource = str;
    }

    public final Object jLPNJQ(Continuation continuation) {
        Object objQLLw0g = kotlinx.coroutines.flow.Lx1jI.qLLw0g(kotlinx.coroutines.flow.Lx1jI.hOK23P5(this.channelAndMessagePrefetchUseCase.aXYSYCVY(), new CuakH3s9(null)), new IJQvNt(null), continuation);
        return objQLLw0g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQLLw0g : Unit.INSTANCE;
    }

    public final void jMJwZ() {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.channelObserveJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        kotlinx.coroutines.IDClkQ0 iDClkQ1 = this.observeMessageJob;
        if (iDClkQ1 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ1, null, 1, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
    
        if (r12 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        if (r12 == r0) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object jZtQfzH(java.lang.String r9, java.lang.String r10, java.lang.String r11, kotlin.coroutines.Continuation r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof com.paytm.android.chat.viewmodels.VPCChat.VVpVRy
            if (r0 == 0) goto L14
            r0 = r12
            com.paytm.android.chat.viewmodels.VPCChat$VVpVRy r0 = (com.paytm.android.chat.viewmodels.VPCChat.VVpVRy) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            com.paytm.android.chat.viewmodels.VPCChat$VVpVRy r0 = new com.paytm.android.chat.viewmodels.VPCChat$VVpVRy
            r0.<init>(r12)
            goto L12
        L1a:
            java.lang.Object r12 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L42
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L32
            java.lang.Object r9 = r7.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7b
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            java.lang.Object r9 = r7.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r12)
            goto L5d
        L42:
            kotlin.ResultKt.throwOnFailure(r12)
            if (r10 == 0) goto L60
            if (r11 == 0) goto L60
            com.paytm.android.chat.data.repository.RFQ3AA8 r1 = r8.repository
            com.paytm.network.CJRCommonNetworkCall$UserFacing r5 = com.paytm.network.CJRCommonNetworkCall.UserFacing.USER_FACING
            r7.L$0 = r9
            r7.label = r3
            java.lang.String r6 = "ChatSingleChat"
            r2 = r9
            r3 = r10
            r4 = r11
            java.lang.Object r12 = r1.uYRSwDm(r2, r3, r4, r5, r6, r7)
            if (r12 != r0) goto L5d
            goto L7a
        L5d:
            I2.MY3jR r12 = (I2.MY3jR) r12
            goto L7d
        L60:
            com.paytm.android.chat.data.repository.RFQ3AA8 r1 = r8.repository
            r10 = r2
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
            java.util.List r4 = kotlin.collections.CollectionsKt.listOf(r9)
            com.paytm.network.CJRCommonNetworkCall$UserFacing r5 = com.paytm.network.CJRCommonNetworkCall.UserFacing.USER_FACING
            r7.L$0 = r9
            r7.label = r10
            r3 = 0
            java.lang.String r6 = "ChatSingleChat"
            java.lang.Object r12 = r1.mTWLV(r2, r3, r4, r5, r6, r7)
            if (r12 != r0) goto L7b
        L7a:
            return r0
        L7b:
            I2.MY3jR r12 = (I2.MY3jR) r12
        L7d:
            I2.AAnYcst r10 = r12.getData()
            if (r10 == 0) goto L90
            java.util.Map r10 = r10.getUserDTOMap()
            if (r10 == 0) goto L90
            java.lang.Object r9 = r10.get(r9)
            com.paytm.android.chat.bean.jsonbean.U080F r9 = (com.paytm.android.chat.bean.jsonbean.U080F) r9
            goto L91
        L90:
            r9 = 0
        L91:
            if (r9 == 0) goto L95
            r8.mUserInfoJson = r9
        L95:
            if (r9 == 0) goto L98
            return r9
        L98:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Can't fetch user info"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.jZtQfzH(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void jbJcSKo(String customType, PayButtonView.Type ctaType) {
        BaseViewModel.wsnPLH(this, null, new MCUSO(customType, ctaType, null), 1, null);
    }

    public final void jm5yZfKh(p672w2.U080F channel) {
        final p217h2.AXWzg4r aXWzg4rSgXstV = this.configStore.sgXstV();
        if (aXWzg4rSgXstV == null) {
            return;
        }
        if (channel.gGesuy64() || !Intrinsics.areEqual(aXWzg4rSgXstV.getQ7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON java.lang.String(), Boolean.TRUE)) {
            return;
        }
        final String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(getChatCommunicator().zDWsfFRp(aXWzg4rSgXstV.getNoteLocalisedKey()));
        if (strGA0EO == null && (strGA0EO = aXWzg4rSgXstV.getNoteContent()) == null) {
            strGA0EO = "";
        }
        String strGA0EO2 = com.paytm.android.chat.Bv3FS.gA0EO(getChatCommunicator().zDWsfFRp(aXWzg4rSgXstV.getCtaLocalisedKey()));
        final String str = (strGA0EO2 == null && (strGA0EO2 = aXWzg4rSgXstV.getCtaLbl()) == null) ? "" : strGA0EO2;
        p701x2.LNd998w lNd998wOG3PNj = channel.oG3PNj();
        final String strEszJ2B0a = x2.N1vNRFSd.MY3jR.oZ7qYn(lNd998wOG3PNj, null, 1, null) ? null : x2.N1vNRFSd.MY3jR.eszJ2B0a(lNd998wOG3PNj, null, 1, null);
        dqdxF(strGA0EO);
    }

    public final boolean jpIDt(p672w2.U080F channel) {
        List<String> customTypes;
        VerifiedTickConfig verifiedTickConfigPfHToxF = this.configStore.pfHToxF();
        if (Intrinsics.areEqual(verifiedTickConfigPfHToxF.getEnabled(), Boolean.FALSE) || !verifiedTickConfigPfHToxF.isScreenWhitelisted(p217h2.CuakH3s9.MLP_HEADER)) {
            return false;
        }
        p701x2.LNd998w lNd998wOG3PNj = channel.oG3PNj();
        return !x2.RFQ3AA8.MY3jR.aXYSYCVY(lNd998wOG3PNj, null, 1, null) && x2.AAnYcst.MY3jR.ivfTYNl(lNd998wOG3PNj, null, 1, null) == null && Intrinsics.areEqual(x2.N1vNRFSd.MY3jR.osx7Pl0E(lNd998wOG3PNj, null, 1, null) != UserType.BANK ? x2.AAnYcst.MY3jR.oZ7qYn(lNd998wOG3PNj, null, 1, null) : null, AppUtilKt.gbFHS2(channel.aB0u11())) && (customTypes = verifiedTickConfigPfHToxF.getCustomTypes()) != null && CollectionsKt.contains(customTypes, channel.fIz14cTt());
    }

    public final com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst k1LND7E1() {
        return new com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst(new com.paytm.android.chat.data.models.messages.W7Cnq5.JmXmcSi("0", null, false, null, com.paytm.android.chat.utils.SFMiYa.eszJ2B0a(), 0L, "N/A", false, "0", "", "", 0L, "", "", "", false, false, 65678, null), String.valueOf(com.paytm.android.chat.utils.SFMiYa.eszJ2B0a()));
    }

    public final com.paytm.android.chat.utils.GMtmhHQ kEFka3() {
        return (com.paytm.android.chat.utils.GMtmhHQ) this.pssButtonState.getValue();
    }

    public final androidx.paging.CWlPQz9u kTQyJgB(androidx.paging.CWlPQz9u cWlPQz9u) {
        return androidx.paging.Kuh1mAB7.aXYSYCVY(androidx.paging.Kuh1mAB7.eszJ2B0a(cWlPQz9u, new RNKsLmd(null)), androidx.paging.KpPYc30.SOURCE_COMPLETE, new I1KGSb0S(null));
    }

    public final void kizXFy(String id2, MessagePaymentStatus status) {
        BaseViewModel.wsnPLH(this, null, new CpUzy(id2, status, null), 1, null);
    }

    public final void lCjgB6Qn(com.paytm.android.chat.bean.jsonbean.U080F u080f) {
        this.mUserInfoJson = u080f;
    }

    public final void lF33E(final p672w2.U080F channel) {
        final androidx.compose.ui.text.LNd998w lNd998wNjNibPNp = njNibPNp(channel);
        kEFka3().uTIfLNK0(channel);
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCChat.tGEOvI2(this.njNibPNp, lNd998wNjNibPNp, (Y2.W7Cnq5) obj);
            }
        });
        loUCr(((Y2.W7Cnq5) getState().getValue()).oZ7qYn());
        hob1ko();
        jbJcSKo(channel.fIz14cTt(), kEFka3().q1ORKN());
        final int iFk0tr = this.configStore.fk0tr();
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCChat.zQo6G(iFk0tr, (Y2.W7Cnq5) obj);
            }
        });
        boolean zPl7gz = pl7gz(channel);
        boolean z10 = this.isDeactivated;
        if ((zPl7gz || z10) && channel.egsKh().eszJ2B0a() != BehaviourType.GROUP) {
            pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.SFMiYa
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VPCChat.wPmIc(this.njNibPNp, channel, (Y2.W7Cnq5) obj);
                }
            });
            return;
        }
        try {
            p217h2.GU39Hcg gU39HcgZYD7SXW6 = zYD7SXW6();
            ChatType chatTypeEszJ2B0a = gU39HcgZYD7SXW6 != null ? gU39HcgZYD7SXW6.eszJ2B0a() : null;
            switch (chatTypeEszJ2B0a == null ? -1 : W7Cnq5.eszJ2B0a[chatTypeEszJ2B0a.ordinal()]) {
                case 1:
                case 2:
                    pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.U080F
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VPCChat.dxmdhl6(channel, this, (Y2.W7Cnq5) obj);
                        }
                    });
                    break;
                case 3:
                case 4:
                case 5:
                    pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VPCChat.oXxpXY(this.njNibPNp, channel, (Y2.W7Cnq5) obj);
                        }
                    });
                    break;
                case 6:
                    if (!Intrinsics.areEqual(channel.fIz14cTt(), "p2c::self_transfer")) {
                        tsE7SX(channel);
                        Unit unit = Unit.INSTANCE;
                    } else {
                        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.Gyx10a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return VPCChat.oBgel(this.njNibPNp, channel, (Y2.W7Cnq5) obj);
                            }
                        });
                    }
                    break;
                default:
                    pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.NUIvmoc
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VPCChat.zECWbFJ((Y2.W7Cnq5) obj);
                        }
                    });
                    break;
            }
        } catch (Exception unused) {
        }
    }

    public final void lMYBjm1Z(p672w2.U080F channel) {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.observeMessageJob;
        if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
            this.observeMessageJob = q621agW(this.ioDispatcher, new UvR31Td(channel, null));
            if (!this.isScrollIdSet) {
                p217h2.MY3jR mY3jR = this.launchParams;
                String messageIdToScroll = mY3jR != null ? mY3jR.getMessageIdToScroll() : null;
                if (messageIdToScroll != null && !StringsKt.isBlank(messageIdToScroll)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        fl0uGCpi(messageIdToScroll);
                        this.isScrollIdSet = true;
                        Result.m429constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m429constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            }
            if (channel.rE2D9ww() > 0 || channel.jNLC3lHE() != MarkAsReadUpdateState.REMOTE) {
                w8CBmK(channel);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092 A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        if (r5.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2C.STORE) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r5.equals("p2c::brand") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r5.equals("p2c::self_transfer") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        if (r5.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2BK.BANK) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        if (r5.equals("p2c::mini_app") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
    
        if (r5.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2C.VPAM) == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0069, code lost:
    
        if (r5.equals("p2p::self") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006c, code lost:
    
        r5 = com.paytm.android.chat.viewmodels.VPCChat.W7Cnq5.aXYSYCVY[r6.ordinal()];
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0076, code lost:
    
        if (r5 == 1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0078, code lost:
    
        if (r5 == 2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007a, code lost:
    
        return "Add note";
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x007b, code lost:
    
        return "Enter amount or add note";
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007e, code lost:
    
        return "Add note";
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        if (r5.equals(net.one97.paytm.common.entity.chat.content.model.ChannelCustomType.Types.P2C.VPA) == false) goto L53;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String ldrPnFf5(java.lang.String r5, com.paytm.android.chat.view.PayButtonView.Type r6) {
        /*
            r4 = this;
            java.lang.String r0 = "Send message"
            if (r5 == 0) goto L98
            int r1 = r5.hashCode()
            r2 = 2
            r3 = 1
            switch(r1) {
                case -1392098159: goto L7f;
                case -1291487494: goto L63;
                case -1291414663: goto L5a;
                case -803607946: goto L51;
                case 55966151: goto L48;
                case 227727130: goto L3f;
                case 474319559: goto L36;
                case 701327165: goto L2d;
                case 1716539974: goto L23;
                case 1732312992: goto L19;
                case 1941468006: goto Lf;
                default: goto Ld;
            }
        Ld:
            goto L98
        Lf:
            java.lang.String r1 = "p2c::vpa"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L6c
            goto L98
        L19:
            java.lang.String r1 = "p2c::store"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L6c
            goto L98
        L23:
            java.lang.String r1 = "p2c::brand"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L6c
            goto L98
        L2d:
            java.lang.String r1 = "p2c::self_transfer"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L6c
            goto L98
        L36:
            java.lang.String r1 = "p2bk::bank"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L6c
            goto L98
        L3f:
            java.lang.String r1 = "p2c::mini_app"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L6c
            goto L98
        L48:
            java.lang.String r1 = "p2c::vpam"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L6c
            goto L98
        L51:
            java.lang.String r1 = "p2p::merchant"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L88
            goto L98
        L5a:
            java.lang.String r1 = "p2p::user"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L88
            goto L98
        L63:
            java.lang.String r1 = "p2p::self"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L6c
            goto L98
        L6c:
            int[] r5 = com.paytm.android.chat.viewmodels.VPCChat.W7Cnq5.aXYSYCVY
            int r6 = r6.ordinal()
            r5 = r5[r6]
            java.lang.String r6 = "Add note"
            if (r5 == r3) goto L7e
            if (r5 == r2) goto L7b
            return r6
        L7b:
            java.lang.String r5 = "Enter amount or add note"
            return r5
        L7e:
            return r6
        L7f:
            java.lang.String r1 = "p2p::group"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L88
            goto L98
        L88:
            int[] r5 = com.paytm.android.chat.viewmodels.VPCChat.W7Cnq5.aXYSYCVY
            int r6 = r6.ordinal()
            r5 = r5[r6]
            if (r5 == r3) goto L98
            if (r5 == r2) goto L95
            return r0
        L95:
            java.lang.String r5 = "Enter amount or message"
            return r5
        L98:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.ldrPnFf5(java.lang.String, com.paytm.android.chat.view.PayButtonView$Type):java.lang.String");
    }

    public final void loUCr(PayButtonView.Type ctaType) {
        int i10 = W7Cnq5.aXYSYCVY[ctaType.ordinal()];
        if (i10 == 1) {
            T2.MY3jR.eszJ2B0a.e13FQ6();
            return;
        }
        if (i10 == 2) {
            T2.MY3jR.eszJ2B0a.dhljW();
            return;
        }
        if (i10 == 3) {
            T2.MY3jR.eszJ2B0a.sVizei();
        } else if (i10 == 4) {
            T2.MY3jR.eszJ2B0a.ajI4U();
        } else {
            if (i10 != 5) {
                return;
            }
            T2.MY3jR.eszJ2B0a.yRhi0ouT();
        }
    }

    public final String lw3QOa(boolean showScanButton) {
        List<String> customTypes;
        List<String> regexList;
        G2.VI3TfJlk vI3TfJlkGbFHS2;
        String strEszJ2B0a;
        p701x2.LNd998w lNd998wOG3PNj;
        p701x2.LNd998w lNd998wOG3PNj2;
        G2.VI3TfJlk vI3TfJlkZDWsfFRp;
        if (showScanButton) {
            return this.utility.getString(com.paytm.android.chat.LksRT6.chat_scan_qr_note);
        }
        CollectAndIntentNoteConfig collectAndIntentNoteConfigGbFHS2 = this.configStore.gbFHS2();
        p672w2.U080F u080f = this.mChannel;
        String strFIz14cTt = u080f != null ? u080f.fIz14cTt() : null;
        p672w2.U080F u080f2 = this.mChannel;
        com.paytm.android.chat.bean.jsonbean.U080F u080fYRhi0ouT = (u080f2 == null || (lNd998wOG3PNj2 = u080f2.oG3PNj()) == null || (vI3TfJlkZDWsfFRp = x2.N1vNRFSd.MY3jR.zDWsfFRp(lNd998wOG3PNj2, null, 1, null)) == null) ? null : vI3TfJlkZDWsfFRp.yRhi0ouT();
        p672w2.U080F u080f3 = this.mChannel;
        String strDUI84 = u080f3 != null ? com.paytm.android.chat.utils.U080F.dUI84(u080f3, u080fYRhi0ouT) : null;
        p672w2.U080F u080f4 = this.mChannel;
        boolean zAXYSYCVY = (u080f4 == null || (lNd998wOG3PNj = u080f4.oG3PNj()) == null) ? false : x2.RFQ3AA8.MY3jR.aXYSYCVY(lNd998wOG3PNj, null, 1, null);
        if (collectAndIntentNoteConfigGbFHS2 != null && collectAndIntentNoteConfigGbFHS2.getEnabled() && strDUI84 != null && !iKLSkMU1() && !zAXYSYCVY && ((customTypes = collectAndIntentNoteConfigGbFHS2.getCustomTypes()) == null || CollectionsKt.contains(customTypes, strFIz14cTt))) {
            String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(getChatCommunicator().zDWsfFRp(this.utility.getString(com.paytm.android.chat.LksRT6.chat_collect_and_intent_note_localisation_key)));
            if (strGA0EO == null) {
                strGA0EO = "";
            }
            if (Intrinsics.areEqual(strDUI84, "0")) {
                if (Intrinsics.areEqual(this.blackListedVpaConfig.getEnabled(), Boolean.TRUE) && (regexList = this.blackListedVpaConfig.getRegexList()) != null) {
                    for (String str : regexList) {
                        p672w2.U080F u080f5 = this.mChannel;
                        if (u080f5 != null && (vI3TfJlkGbFHS2 = u080f5.gbFHS2()) != null && (strEszJ2B0a = vI3TfJlkGbFHS2.eszJ2B0a()) != null && new Regex(str).matches(strEszJ2B0a)) {
                            return null;
                        }
                    }
                }
                dqdxF(strGA0EO);
                return strGA0EO;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    public final String lxTJQA(p672w2.U080F channel, SubTitleDetails subTitleDetails) {
        String strFNlKEW8;
        if (baCZg(channel)) {
            return "";
        }
        if (channel.gGesuy64()) {
            return this.utility.getString(com.paytm.android.chat.LksRT6.chat_tap_to_view_group_info);
        }
        p217h2.MY3jR mY3jR = this.launchParams;
        if (mY3jR == null || !mY3jR.isVpaEntered()) {
            p217h2.MY3jR mY3jR2 = this.launchParams;
            if (mY3jR2 != null ? Intrinsics.areEqual(mY3jR2.isEnteredMobileNo(), Boolean.TRUE) : false) {
                strFNlKEW8 = fNlKEW8(channel);
            } else {
                strFNlKEW8 = null;
            }
        } else {
            strFNlKEW8 = fNlKEW8(channel);
        }
        if (strFNlKEW8 != null) {
            return strFNlKEW8;
        }
        if (subTitleDetails instanceof SubTitleDetails.UpiId) {
            return AppUtilKt.wtGiK9b(((SubTitleDetails.UpiId) subTitleDetails).getId(), channel.aB0u11());
        }
        return subTitleDetails instanceof SubTitleDetails.Vpa ? ((SubTitleDetails.Vpa) subTitleDetails).getVpa() : channel.iQPti();
    }

    public final androidx.paging.CWlPQz9u lyNDS(androidx.paging.CWlPQz9u paging, com.paytm.android.chat.viewmodels.LNd998w event) {
        return androidx.paging.Kuh1mAB7.zDWsfFRp(paging, new HicDZW(event, this, null));
    }

    public final void mC2esWGU(p217h2.MY3jR mY3jR) {
        this.launchParams = mY3jR;
    }

    public final void mEx3H(String messageId, boolean showAnim) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        q621agW(this.ioDispatcher, new ANa7XE(messageId, this, showAnim, null));
    }

    public final String mMP995() {
        return "Bottombar";
    }

    public final boolean mOqPmzTu(p672w2.U080F channel) {
        ChatHeadBusinessTagConfig chatHeadBusinessTagConfigBsO5Vo = this.configStore.bsO5Vo();
        if (chatHeadBusinessTagConfigBsO5Vo != null && !chatHeadBusinessTagConfigBsO5Vo.getEnabled()) {
            return false;
        }
        G2.VI3TfJlk vI3TfJlkZDWsfFRp = x2.N1vNRFSd.MY3jR.zDWsfFRp(channel.oG3PNj(), null, 1, null);
        CPCSyncState cPCSyncStateELbhX59K = vI3TfJlkZDWsfFRp != null ? vI3TfJlkZDWsfFRp.eLbhX59K() : null;
        int i10 = cPCSyncStateELbhX59K == null ? -1 : W7Cnq5.zDWsfFRp[cPCSyncStateELbhX59K.ordinal()];
        if (i10 == 1) {
            G2.VI3TfJlk vI3TfJlkGbFHS2 = channel.gbFHS2();
            return (vI3TfJlkGbFHS2 != null ? vI3TfJlkGbFHS2.sgXstV() : null) == ChatUserType.MERCHANT;
        }
        if (i10 != 2) {
            return false;
        }
        return qfNLGfG(channel.fIz14cTt());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final void mWpOmnr5(final com.paytm.android.chat.usecase.onboarding.RFQ3AA8 onBoardingItem, final boolean showShimmer, final boolean isFromShellUI) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (vjNfR5j()) {
            String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(this.configStore.zlPyDfl().getAmount());
            ?? r10 = strGA0EO;
            if (strGA0EO == null) {
                r10 = "1";
            }
            objectRef.element = r10;
            kbvYIwF(r10, "SecondaryCentreCta");
            booleanRef.element = true;
        }
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCChat.qH1ZRC(this.njNibPNp, booleanRef, onBoardingItem, objectRef, isFromShellUI, showShimmer, (Y2.W7Cnq5) obj);
            }
        });
        if (isFromShellUI) {
            return;
        }
        T2.MY3jR.eszJ2B0a.kOOHmYh(this.syncmanager.mTWLV() ? "online" : p497q7.SFMiYa.STORE_DISCOVERABILITY_OFFLINE);
    }

    public final void mmRtg(Context context, RequestMoneyError errorType, String errorMessage, CtaType ctaType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        com.paytm.android.chat.Bv3FS.rtsRj(androidx.compose.ui.graphics.ANa7XE.aXYSYCVY, "#FD5154");
        String str = !TextUtils.isEmpty(errorMessage) ? errorMessage : "Something went wrong";
        int i10 = W7Cnq5.osx7Pl0E[errorType.ordinal()];
        if (i10 == 1) {
            getChatCommunicator().showSessionTimeOutAlert((Activity) context, null, null, new NetworkCustomError(), false, true);
            return;
        }
        if (i10 != 2) {
            if (i10 == 3 || i10 == 4) {
                csdTuPIG(str, com.paytm.android.chat.utils.UjGBKKw.ERROR);
                return;
            } else {
                csdTuPIG(str, com.paytm.android.chat.utils.UjGBKKw.ERROR);
                return;
            }
        }
        if (ctaType != null && TextUtils.isEmpty(errorMessage)) {
            int i11 = W7Cnq5.ivfTYNl[ctaType.ordinal()];
            if (i11 == 2) {
                str = "Unable to cancel your request, please try again.";
            } else if (i11 == 3) {
                str = "Unable to decline your request, please try again.";
            } else if (i11 == 4) {
                str = "Unable to mark as spam, please try again.";
            }
        }
        csdTuPIG(str, com.paytm.android.chat.utils.UjGBKKw.ERROR);
    }

    public final void nDrscDv(String title, String phoneNumber) {
        final String str = !StringsKt.equals(title, phoneNumber, true) ? phoneNumber : "";
        if (this.utility.rjljd6i("android.permission.READ_CONTACTS") && !this.sessionManager.dUI84(phoneNumber)) {
            xAtQNfA(this, phoneNumber, str);
            return;
        }
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.headerStatusAnimation;
        if (iDClkQ0 == null || iDClkQ0 == null || !iDClkQ0.isActive()) {
            pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.UvR31Td
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VPCChat.iAHTCl(str, (Y2.W7Cnq5) obj);
                }
            });
        }
    }

    public final Object ncaY0ovd(p672w2.U080F u080f, Continuation continuation) {
        return Unit.INSTANCE;
    }

    public final String nhkrxQ() {
        return com.paytm.android.chat.Bv3FS.gA0EO(this.configStore.n84TFkA9().getDeeplink());
    }

    public final void nimiGA(p672w2.U080F channel) {
        String strName;
        ChatType chatTypeEszJ2B0a;
        if (this.isScreenLoadEventFired) {
            return;
        }
        this.isScreenLoadEventFired = true;
        p217h2.MY3jR mY3jR = this.launchParams;
        if (mY3jR != null) {
            d1Kf5(mY3jR, channel);
            if (mY3jR.isPreTxnFromMT()) {
                R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
                R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.TRANSITION_FROM_MT_TO_CHAT;
                p217h2.GU39Hcg gU39HcgZYD7SXW6 = zYD7SXW6();
                if (gU39HcgZYD7SXW6 == null || (chatTypeEszJ2B0a = gU39HcgZYD7SXW6.eszJ2B0a()) == null || (strName = chatTypeEszJ2B0a.name()) == null) {
                    strName = "N/A";
                }
                String strValueOf = String.valueOf(this.isNewChannel);
                String strValueOf2 = String.valueOf(this.syncmanager.yxejkub());
                String strFIz14cTt = channel.fIz14cTt();
                R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, new String[]{strName, strValueOf, strValueOf2, strFIz14cTt != null ? strFIz14cTt : "N/A"}, new String[]{"compose-mlp"}, null, 16, null);
            }
        }
    }

    public final androidx.compose.ui.text.LNd998w njNibPNp(p672w2.U080F channel) {
        final boolean zAXYSYCVY = x2.RFQ3AA8.MY3jR.aXYSYCVY(channel.oG3PNj(), null, 1, null);
        final boolean zPl7gz = pl7gz(channel);
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.QChIE25g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCChat.vo5p9AUA(zPl7gz, zAXYSYCVY, (Y2.W7Cnq5) obj);
            }
        });
        if (zAXYSYCVY) {
            androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
            mY3jR.zPJpxWz(this.utility.getString(com.paytm.android.chat.LksRT6.chat_deactivate_hint));
            return mY3jR.rJCQt16();
        }
        if (!zPl7gz) {
            return new androidx.compose.ui.text.LNd998w("", null, null, 6, null);
        }
        if (this.showingInvite) {
            return new androidx.compose.ui.text.LNd998w("", null, null, 6, null);
        }
        ChannelMetaData channelMetaDataPXVfQS = channel.pXVfQS();
        ChatType chatType = channelMetaDataPXVfQS != null ? channelMetaDataPXVfQS.getChatType() : null;
        int i10 = chatType == null ? -1 : W7Cnq5.eszJ2B0a[chatType.ordinal()];
        String string = (i10 == 2 || i10 == 3) ? this.utility.getString(com.paytm.android.chat.LksRT6.chat_unblock_hint_p2p_p2vpa) : this.utility.getString(com.paytm.android.chat.LksRT6.chat_unblock_hint_others);
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, "unblock", 0, true, 2, (Object) null);
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR2 = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
        mY3jR2.zPJpxWz(string);
        if (iIndexOf$default != -1) {
            mY3jR2.zDWsfFRp(new androidx.compose.ui.text.EY5bX(p007a3.MY3jR.eszJ2B0a.eszJ2B0a(), 0L, (androidx.compose.ui.text.font.ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null), iIndexOf$default, string.length());
            mY3jR2.aXYSYCVY("unblock", "unblock", iIndexOf$default, string.length());
        }
        return mY3jR2.rJCQt16();
    }

    public final boolean oXeC8(p672w2.U080F channel) {
        List<String> customTypesForReminderButton;
        ChatReminderButtonConfig chatReminderButtonConfigYdGaB1bU = this.configStore.ydGaB1bU();
        return (Intrinsics.areEqual(chatReminderButtonConfigYdGaB1bU.getEnable(), Boolean.FALSE) || (customTypesForReminderButton = chatReminderButtonConfigYdGaB1bU.getCustomTypesForReminderButton()) == null || !CollectionsKt.contains(customTypesForReminderButton, channel.fIz14cTt())) ? false : true;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        super.onCleared();
        this.sessionManager.osx7Pl0E().evictAll();
        this.sessionManager.ivfTYNl().evictAll();
    }

    /* JADX INFO: renamed from: pLwVUFgf, reason: from getter */
    public final boolean getIsWalletUser() {
        return this.isWalletUser;
    }

    public final void pShAnnp() {
        BaseViewModel.wsnPLH(this, null, new ZIAa4n(null), 1, null);
    }

    public final void pVONR3(String splitName, String splitId) {
        Intrinsics.checkNotNullParameter(splitName, "splitName");
        Intrinsics.checkNotNullParameter(splitId, "splitId");
        BaseViewModel.wsnPLH(this, null, new JQAVH(splitName, splitId, null), 1, null);
    }

    public final void pdXyh7Bq(String from, String isDecline) {
        String strFIz14cTt;
        p217h2.GU39Hcg gU39HcgZYD7SXW6 = zYD7SXW6();
        if (gU39HcgZYD7SXW6 != null) {
            R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.PAYMENT_REQUEST_DECLINE;
            String strName = gU39HcgZYD7SXW6.eszJ2B0a().name();
            String strValueOf = String.valueOf(this.isNewChannel);
            String strValueOf2 = String.valueOf(this.syncmanager.yxejkub());
            p672w2.U080F u080f = this.mChannel;
            if (u080f == null || (strFIz14cTt = u080f.fIz14cTt()) == null) {
                strFIz14cTt = "";
            }
            R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, new String[]{strName, strValueOf, strValueOf2, strFIz14cTt, from, isDecline}, new String[]{"compose-mlp"}, null, 16, null);
        }
    }

    public final boolean pl7gz(p672w2.U080F u080f) {
        Intrinsics.checkNotNullParameter(u080f, "<this>");
        if (jG3Kcwxd()) {
            return false;
        }
        return x2.RFQ3AA8.MY3jR.eszJ2B0a(u080f.oG3PNj(), null, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:101:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:105:0x0207  */
    /* JADX WARN: Code duplicated, block: B:106:0x020c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0225  */
    /* JADX WARN: Code duplicated, block: B:17:0x0056 A[PHI: r2
  0x0056: PHI (r2v11 w2.U080F) = (r2v8 w2.U080F), (r2v28 w2.U080F) binds: [B:63:0x016d, B:16:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c7 A[PHI: r2
  0x00c7: PHI (r2v5 w2.U080F) = (r2v4 w2.U080F), (r2v4 w2.U080F), (r2v7 w2.U080F) binds: [B:25:0x00a7, B:27:0x00c3, B:19:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:50:0x010a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0129  */
    /* JADX WARN: Code duplicated, block: B:59:0x0138  */
    /* JADX WARN: Code duplicated, block: B:62:0x0153 A[PHI: r2
  0x0153: PHI (r2v8 w2.U080F) = (r2v5 w2.U080F), (r2v10 w2.U080F) binds: [B:60:0x014f, B:18:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x0177  */
    /* JADX WARN: Code duplicated, block: B:73:0x0185  */
    /* JADX WARN: Code duplicated, block: B:74:0x018a  */
    /* JADX WARN: Code duplicated, block: B:76:0x018d  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ed  */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0219, code lost:
    
        if (r1.emit(r3, r4) == r7) goto L109;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object pnM8H(com.paytm.android.chat.managers.channel.RFQ3AA8.MY3jR r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instruction units count: 582
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChat.pnM8H(com.paytm.android.chat.managers.channel.RFQ3AA8$MY3jR, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: pz7TsV, reason: from getter */
    public final p217h2.MY3jR getLaunchParams() {
        return this.launchParams;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object qIFPdAS(Continuation continuation) {
        UjGBKKw ujGBKKw;
        com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8;
        ChatPayeeUser receiver;
        SubTitleDetails subTitleDetails;
        BankingInfo bankingInfo;
        p217h2.MY3jR mY3jR;
        if (continuation instanceof UjGBKKw) {
            ujGBKKw = (UjGBKKw) continuation;
            int i10 = ujGBKKw.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                ujGBKKw.label = i10 - Integer.MIN_VALUE;
            } else {
                ujGBKKw = new UjGBKKw(continuation);
            }
        } else {
            ujGBKKw = new UjGBKKw(continuation);
        }
        Object objELbhX59K = ujGBKKw.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = ujGBKKw.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objELbhX59K);
            p217h2.MY3jR mY3jR2 = this.launchParams;
            ReceiverUserState receiverUserState = (mY3jR2 == null || (subTitleDetails = mY3jR2.getSubTitleDetails()) == null || (bankingInfo = subTitleDetails.getBankingInfo()) == null) ? null : bankingInfo.getReceiverUserState();
            if ((receiverUserState == null ? -1 : W7Cnq5.eLbhX59K[receiverUserState.ordinal()]) == 1) {
                this.showingInvite = true;
                p217h2.MY3jR mY3jR3 = this.launchParams;
                if (mY3jR3 == null || (receiver = mY3jR3.getReceiver()) == null) {
                    rfq3aa8 = null;
                } else {
                    com.paytm.android.chat.usecase.onboarding.MY3jR mY3jRQLTwSRg = qLTwSRg();
                    ujGBKKw.label = 1;
                    objELbhX59K = mY3jRQLTwSRg.eLbhX59K(receiver, ujGBKKw);
                    if (objELbhX59K == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (rfq3aa8 != null) {
                    hbAvDA5(this, rfq3aa8, false, false, 4, null);
                    mY3jR = this.launchParams;
                    if (mY3jR != null) {
                        d1Kf5(mY3jR, null);
                    }
                    w3z30k(null, ReceiverUserState.INVITE);
                    return Boxing.boxBoolean(true);
                }
            }
            return Boxing.boxBoolean(false);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objELbhX59K);
        rfq3aa8 = (com.paytm.android.chat.usecase.onboarding.RFQ3AA8) objELbhX59K;
        if (rfq3aa8 != null) {
            hbAvDA5(this, rfq3aa8, false, false, 4, null);
            mY3jR = this.launchParams;
            if (mY3jR != null) {
                d1Kf5(mY3jR, null);
            }
            w3z30k(null, ReceiverUserState.INVITE);
            return Boxing.boxBoolean(true);
        }
        return Boxing.boxBoolean(false);
    }

    public final com.paytm.android.chat.usecase.onboarding.MY3jR qLTwSRg() {
        return (com.paytm.android.chat.usecase.onboarding.MY3jR) this.onBoardingConfig.getValue();
    }

    public final void qOG2riO() {
        q621agW(this.ioDispatcher, new TPlO3(null));
    }

    public final boolean qfNLGfG(String customType) {
        List<String> customTypes;
        ChatHeadBusinessTagConfig chatHeadBusinessTagConfigBsO5Vo = this.configStore.bsO5Vo();
        return (chatHeadBusinessTagConfigBsO5Vo == null || (customTypes = chatHeadBusinessTagConfigBsO5Vo.getCustomTypes()) == null || !CollectionsKt.contains(customTypes, customType)) ? false : true;
    }

    public final boolean quq9gmL(p672w2.U080F channel) {
        com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8UYRSwDm;
        if (CollectionsKt.contains(CollectionsKt.listOf((Object[]) new String[]{"p2c::vertical", "p2c::mini_app"}), channel.fIz14cTt())) {
            return false;
        }
        return (((Y2.W7Cnq5) getState().getValue()).uYRSwDm() == null || !((rfq3aa8UYRSwDm = ((Y2.W7Cnq5) getState().getValue()).uYRSwDm()) == null || rfq3aa8UYRSwDm.yxejkub())) && !pl7gz(channel) && !x2.RFQ3AA8.MY3jR.aXYSYCVY(channel.oG3PNj(), null, 1, null) && channel.cSo0B();
    }

    /* JADX INFO: renamed from: rIHX3, reason: from getter */
    public final boolean getIsNewChannel() {
        return this.isNewChannel;
    }

    /* JADX INFO: renamed from: rVVCuD, reason: from getter */
    public final boolean getIsPinned() {
        return this.isPinned;
    }

    public final void rpQQ1bZ() {
        this.isVMActive = false;
        p672w2.U080F u080f = this.mChannel;
        if (u080f != null) {
            q621agW(kotlinx.coroutines.F2eIDhA8.njNibPNp, new ZQB7k(u080f, null));
        }
        this.downloadQueue.clear();
    }

    public final Object rq4qoQ(p278j2.MY3jR mY3jR, String str, PayButtonView.Type type, Continuation continuation) {
        return kotlinx.coroutines.HicDZW.dUI84(this.ioDispatcher, new SFMiYa(mY3jR, str, type, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sRtu3PUY(Continuation continuation) {
        Jg4Z0Io9 jg4Z0Io9;
        G2.VI3TfJlk vI3TfJlkGbFHS2;
        if (continuation instanceof Jg4Z0Io9) {
            jg4Z0Io9 = (Jg4Z0Io9) continuation;
            int i10 = jg4Z0Io9.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jg4Z0Io9.label = i10 - Integer.MIN_VALUE;
            } else {
                jg4Z0Io9 = new Jg4Z0Io9(continuation);
            }
        } else {
            jg4Z0Io9 = new Jg4Z0Io9(continuation);
        }
        Object objWtGiK9b = jg4Z0Io9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = jg4Z0Io9.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objWtGiK9b);
            kotlinx.coroutines.flow.ItX6BnZf itX6BnZf = this.channelStateFlow;
            AliKj1I aliKj1I = new AliKj1I(null);
            jg4Z0Io9.label = 1;
            objWtGiK9b = kotlinx.coroutines.flow.Lx1jI.wtGiK9b(itX6BnZf, aliKj1I, jg4Z0Io9);
            if (objWtGiK9b == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWtGiK9b);
        }
        p672w2.U080F u080f = (p672w2.U080F) objWtGiK9b;
        if (u080f == null) {
            return kotlinx.coroutines.flow.Lx1jI.sMxPLer();
        }
        com.paytm.android.chat.AAnYcst chatCommunicator = getChatCommunicator();
        String strEszJ2B0a = ("p2c::self_transfer".equals(u080f.fIz14cTt()) || (vI3TfJlkGbFHS2 = u080f.gbFHS2()) == null) ? null : vI3TfJlkGbFHS2.eszJ2B0a();
        String strFIz14cTt = u080f.fIz14cTt();
        if (strFIz14cTt == null) {
            strFIz14cTt = "";
        }
        return kotlinx.coroutines.flow.Lx1jI.ceTXybVl(androidx.paging.XbU7b.eszJ2B0a(kotlinx.coroutines.flow.Lx1jI.sgXstV(new JmXmcSi(chatCommunicator.iQPti(strEszJ2B0a, strFIz14cTt, true, "chat_mlp"), this, u080f), kotlinx.coroutines.Q5YIo.eszJ2B0a()), androidx.lifecycle.CuakH3s9.eszJ2B0a(this)), this.modificationEvents, new PGzD6265(null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void sTQ00MK(p217h2.MY3jR launchParams, p672w2.U080F channel, ReceiverUserState receiverUserState) {
        String strFIz14cTt;
        if (this.isOnBoardingEventFired) {
            return;
        }
        this.isOnBoardingEventFired = true;
        MPCChatSourceTracker source = launchParams.getSource();
        String strOZ7qYn = source != null ? com.paytm.android.chat.Bv3FS.oZ7qYn(source) : null;
        if (launchParams.isFromDeeplink() || launchParams.isFromFCM()) {
            strOZ7qYn = "deeplink";
        } else if (launchParams.isFromMT()) {
            strOZ7qYn = "MT";
        } else if (strOZ7qYn == null || StringsKt.isBlank(strOZ7qYn)) {
            strOZ7qYn = "Chat";
        }
        Pair pairRtsRj = R2.N1vNRFSd.rtsRj(this.analyticsManager, channel, null, 2, null);
        String strValueOf = String.valueOf(this.isNewChannel);
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.ONBOARDING_SCREEN_UPDATE_LOAD;
        String[] strArr = new String[6];
        strArr[0] = pairRtsRj.getFirst();
        strArr[1] = String.valueOf(this.syncmanager.yxejkub());
        strArr[2] = strValueOf;
        strArr[3] = strOZ7qYn;
        strArr[4] = receiverUserState.name();
        if (channel == null || (strFIz14cTt = channel.fIz14cTt()) == null) {
            strFIz14cTt = "N/A";
        }
        strArr[5] = strFIz14cTt;
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, strArr, new String[]{"compose-mlp"}, null, 16, null);
    }

    public final void t6vEnjR(String message) {
        q621agW(this.ioDispatcher, new ZTkvew3(message, null));
    }

    public final void tsE7SX(final p672w2.U080F channel) {
        final List listEmptyList;
        List<MenuItem> menuItems;
        G2.VI3TfJlk vI3TfJlkGbFHS2 = channel.gbFHS2();
        p217h2.Db8eU7XV db8eU7XVZgyCN88q = vI3TfJlkGbFHS2 != null ? vI3TfJlkGbFHS2.zgyCN88q() : null;
        if (db8eU7XVZgyCN88q == null || (menuItems = db8eU7XVZgyCN88q.getMenuItems()) == null || (listEmptyList = CollectionsKt.sortedWith(menuItems, new ZKBAd())) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.ItX6BnZf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCChat.rNBr2J6(listEmptyList, this, channel, (Y2.W7Cnq5) obj);
            }
        });
    }

    public final void unpHX() {
        p672w2.U080F u080f = this.mChannel;
        if (u080f == null || !u080f.gGesuy64()) {
            xDFeab8G();
        }
    }

    public final void ut8kMkOs(String id2, final com.paytm.android.chat.viewmodels.N1vNRFSd state) {
        if (Intrinsics.areEqual(id2, "MessageListingBottomBar")) {
            pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.QLaNltKD
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VPCChat.rnrPz2FW(state, (Y2.W7Cnq5) obj);
                }
            });
        } else if (Intrinsics.areEqual(id2, "MessageListingOnboarding")) {
            pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.YcaGN
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VPCChat.ekiPo(state, (Y2.W7Cnq5) obj);
                }
            });
        } else if (Intrinsics.areEqual(id2, "MessageListingOnboardingSecondary")) {
            pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.CWlPQz9u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VPCChat.catQJwg(state, (Y2.W7Cnq5) obj);
                }
            });
        }
    }

    public final boolean utI2b6() {
        return this.daakRolloutUseCase.eLbhX59K();
    }

    public final void uvpAZ(com.paytm.android.chat.bean.jsonbean.MY3jR blockData) {
        q621agW(this.ioDispatcher, new FtRxP0tp(blockData, null));
    }

    public final void v5dmPkk(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        q621agW(this.ioDispatcher, new Db8eU7XV(source, null));
    }

    public final void v89owQ() {
        BaseViewModel.wsnPLH(this, null, new ECK8f(null), 1, null);
    }

    public final void v8p4FNN(p672w2.U080F channel, com.paytm.android.chat.bean.jsonbean.MY3jR blockData) {
        List<G2.VI3TfJlk> listOqgjooY = channel.oqgjooY();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listOqgjooY, 10));
        for (G2.VI3TfJlk vI3TfJlk : listOqgjooY) {
            if (Intrinsics.areEqual(vI3TfJlk.aXYSYCVY(), blockData.getBlockUserId())) {
                vI3TfJlk.gGesuy64(((Y2.W7Cnq5) getState().getValue()).egsKh());
            }
            arrayList.add(vI3TfJlk);
        }
        BaseViewModel.wsnPLH(this, null, new PNhZ1c(channel, null), 1, null);
    }

    public final void vdTItb1() {
        String whatsappImageUrl = this.configStore.ivfTYNl().getWhatsappImageUrl();
        String strGA0EO = whatsappImageUrl != null ? com.paytm.android.chat.Bv3FS.gA0EO(whatsappImageUrl) : null;
        if (strGA0EO == null || StringsKt.isBlank(strGA0EO)) {
            return;
        }
        this.mapperInviteImageDeferred = kotlinx.coroutines.Lx1jI.aXYSYCVY(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), null, null, new KpPYc30(strGA0EO, this, null), 3, null);
    }

    public final boolean vjNfR5j() {
        List<String> customTypes;
        com.paytm.android.chat.usecase.onboarding.RFQ3AA8 rfq3aa8UYRSwDm;
        if (!Intrinsics.areEqual(this.configStore.zlPyDfl().getEnabled(), Boolean.TRUE) || (customTypes = this.configStore.zlPyDfl().getCustomTypes()) == null) {
            return false;
        }
        List<String> list = customTypes;
        p672w2.U080F u080f = this.mChannel;
        return CollectionsKt.contains(list, u080f != null ? u080f.fIz14cTt() : null) && (rfq3aa8UYRSwDm = ((Y2.W7Cnq5) getState().getValue()).uYRSwDm()) != null && rfq3aa8UYRSwDm.rtsRj() && !iKLSkMU1();
    }

    /* JADX INFO: renamed from: vskcqLTQ, reason: from getter */
    public final kotlinx.coroutines.flow.Qq2TyU2J getEvent() {
        return this.event;
    }

    public final void vuQglJb() {
        this.isVMActive = true;
    }

    public final void vzUOf(DownloadManager dm2, List messages, boolean downloadIfNeeded) {
        Intrinsics.checkNotNullParameter(dm2, "dm");
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (messages.isEmpty()) {
            return;
        }
        q621agW(this.ioDispatcher, new GMtmhHQ(messages, this, downloadIfNeeded, dm2, null));
    }

    public final void w3z30k(p672w2.U080F channel, ReceiverUserState receiverUserState) {
        p217h2.MY3jR mY3jR = this.launchParams;
        if (mY3jR != null) {
            if (!this.isEventFired) {
                this.isEventFired = true;
                hE6Cgm(mY3jR, channel);
            }
            if (!this.isEventFired || receiverUserState == null) {
                return;
            }
            sTQ00MK(mY3jR, channel, receiverUserState);
        }
    }

    public final void w8CBmK(p672w2.U080F channel) {
        if (this.isVMActive) {
            q621agW(this.ioDispatcher, new BgOcqi(channel, null));
        }
    }

    public final void wF4dOnYr(String sbId) {
        Intrinsics.checkNotNullParameter(sbId, "sbId");
        BaseViewModel.wsnPLH(this, null, new B7egvu(sbId, null), 1, null);
    }

    public final void x1WJE9FH() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.ioDispatcher, null, new D4KLUvX(null), 2, null);
    }

    public final void x7Pg0Y(p672w2.U080F mpcChannel) {
        if (mpcChannel.aXYSYCVY() == CPCSyncState.UNSYNCED && this.channelSyncStatusJob == null) {
            this.syncmanager.uTIfLNK0();
            this.channelSyncStatusJob = BaseViewModel.wsnPLH(this, null, new QChIE25g(mpcChannel, null), 1, null);
        }
    }

    public final void xDFeab8G() {
        q621agW(this.ioDispatcher, new AfGFIA(null));
    }

    /* JADX INFO: renamed from: xINpNt2d, reason: from getter */
    public final kotlinx.coroutines.flow.Qq2TyU2J getChatState() {
        return this.chatState;
    }

    public final Object xKNXp(com.paytm.android.chat.data.models.messages.HicDZW hicDZW, p672w2.U080F u080f, Continuation continuation) {
        Object objM429constructorimpl;
        boolean z10;
        com.paytm.android.chat.data.models.messages.HicDZW hicDZWELbhX59K = hicDZW;
        try {
            Result.Companion companion = Result.INSTANCE;
            boolean zAreEqual = Intrinsics.areEqual(hicDZWELbhX59K.aXYSYCVY(), this.lastMessageId);
            if (zAreEqual) {
                BaseViewModel.wsnPLH(this, null, new CWlPQz9u(null), 1, null);
            }
            if ((hicDZWELbhX59K instanceof com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) && (((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZWELbhX59K).zDWsfFRp() instanceof com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd) && this.hasFetchedMessagesFromSendbird && this.canAnimate && Intrinsics.areEqual(u080f.fIz14cTt(), "p2c::vertical")) {
                Integer shimmerCTABasis = this.configStore.dhljW().getShimmerCTABasis();
                int iIntValue = shimmerCTABasis != null ? shimmerCTABasis.intValue() : 1;
                Integer shimmerCount = this.configStore.dhljW().getShimmerCount();
                int iIntValue2 = shimmerCount != null ? shimmerCount.intValue() : 5;
                p217h2.MY3jR mY3jR = this.launchParams;
                if (mY3jR == null || !mY3jR.isFromChatHome()) {
                    p217h2.MY3jR mY3jR2 = this.launchParams;
                    String messageIdToScroll = mY3jR2 != null ? mY3jR2.getMessageIdToScroll() : null;
                    if (messageIdToScroll != null) {
                        zAreEqual = Intrinsics.areEqual(messageIdToScroll, ((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZWELbhX59K).aXYSYCVY());
                    }
                } else {
                    if (this.wasChannelUnRead && zAreEqual) {
                        z10 = true;
                    } else {
                        zAreEqual = false;
                    }
                    hicDZWELbhX59K = com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst.eLbhX59K((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZWELbhX59K, com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd.q1ORKN((com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd) ((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZWELbhX59K).zDWsfFRp(), null, null, false, null, 0L, 0L, null, false, null, null, null, null, null, null, null, false, null, null, null, null, null, z10, iIntValue, iIntValue2, false, false, null, false, 253755391, null), null, 2, null);
                }
                z10 = zAreEqual;
                hicDZWELbhX59K = com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst.eLbhX59K((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZWELbhX59K, com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd.q1ORKN((com.paytm.android.chat.data.models.messages.W7Cnq5.N1vNRFSd) ((com.paytm.android.chat.data.models.messages.HicDZW.AAnYcst) hicDZWELbhX59K).zDWsfFRp(), null, null, false, null, 0L, 0L, null, false, null, null, null, null, null, null, null, false, null, null, null, null, null, z10, iIntValue, iIntValue2, false, false, null, false, 253755391, null), null, 2, null);
            }
            objM429constructorimpl = Result.m429constructorimpl(hicDZWELbhX59K);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        com.paytm.android.chat.data.models.messages.HicDZW hicDZW2 = (com.paytm.android.chat.data.models.messages.HicDZW) (Result.m435isFailureimpl(objM429constructorimpl) ? null : objM429constructorimpl);
        return hicDZW2 == null ? k1LND7E1() : hicDZW2;
    }

    public final void xcLzV() {
        q621agW(this.ioDispatcher, new VaiTyLF(null));
    }

    public final kotlinx.coroutines.flow.HicDZW xnFvJEz(final p672w2.U080F channel) {
        return kotlinx.coroutines.flow.Lx1jI.ceTXybVl(androidx.paging.XbU7b.eszJ2B0a(kotlinx.coroutines.flow.Lx1jI.sgXstV(new U080F(new androidx.paging.QLaNltKD(new androidx.paging.YcaGN(35, 0, true, 0, 0, 0, 58, null), null, this.messagesMediatorFactory.eszJ2B0a(channel), new Function0() { // from class: com.paytm.android.chat.viewmodels.UjGBKKw
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPCChat.cOkM2(this.njNibPNp, channel);
            }
        }, 2, null).eszJ2B0a(), this, channel), kotlinx.coroutines.Q5YIo.eszJ2B0a()), androidx.lifecycle.CuakH3s9.eszJ2B0a(this)), this.modificationEvents, new AXWzg4r(null));
    }

    public final void yTL1Gt(List messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (messages.isEmpty()) {
            return;
        }
        q621agW(this.ioDispatcher, new FsJiNjAN(messages, this, null));
    }

    public final void yfybksym() {
        p217h2.MY3jR mY3jR;
        if (!this.configStore.mK94T() || (mY3jR = this.launchParams) == null || !mY3jR.isFromSplit() || this.isSplitNotifShown) {
            return;
        }
        this.isSplitNotifShown = true;
        csdTuPIG(this.utility.getString(com.paytm.android.chat.LksRT6.chat_split_sent_notification_text), com.paytm.android.chat.utils.UjGBKKw.SUCCESS);
    }

    public final void yhZm6(p672w2.U080F channel) {
        T2.MY3jR mY3jR = T2.MY3jR.eszJ2B0a;
        mY3jR.mK94T();
        dq5uT66(channel);
        lF33E(channel);
        mY3jR.oFBLnx7();
    }

    /* JADX INFO: renamed from: ytgMq, reason: from getter */
    public final Map getMessagePaymentStatus() {
        return this.messagePaymentStatus;
    }

    public final void z4RQA(p672w2.U080F mpcChannel) {
        String strFIz14cTt;
        p217h2.GU39Hcg gU39HcgCeTXybVl = mpcChannel != null ? mpcChannel.ceTXybVl() : null;
        if (gU39HcgCeTXybVl != null) {
            R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.PAYMENT_REQUEST_RECEIVED;
            String strName = gU39HcgCeTXybVl.eszJ2B0a().name();
            String strValueOf = String.valueOf(this.isNewChannel);
            String strValueOf2 = String.valueOf(this.syncmanager.yxejkub());
            p672w2.U080F u080f = this.mChannel;
            if (u080f == null || (strFIz14cTt = u080f.fIz14cTt()) == null) {
                strFIz14cTt = "";
            }
            R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, new String[]{strName, strValueOf, strValueOf2, strFIz14cTt}, new String[]{"compose-mlp"}, null, 16, null);
        }
    }

    public final boolean z8FYmQ(p672w2.U080F channel) {
        p217h2.MY3jR mY3jR = this.launchParams;
        return (mY3jR != null ? mY3jR.getSubTitleDetails() : null) == null && p218h3.MY3jR.eLbhX59K(channel);
    }

    public final p217h2.GU39Hcg zYD7SXW6() {
        p672w2.U080F u080f = this.mChannel;
        if (u080f != null) {
            return u080f.ceTXybVl();
        }
        return null;
    }

    /* JADX INFO: renamed from: zigsCJW, reason: from getter */
    public final String getMChannelUrl() {
        return this.mChannelUrl;
    }

    public final void zmu1x() {
        pRC4y(new Function1() { // from class: com.paytm.android.chat.viewmodels.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPCChat.idA9qq(this.njNibPNp, (Y2.W7Cnq5) obj);
            }
        });
    }

    public final void kbvYIwF(String amount, String source) {
        String strFIz14cTt;
        ChatType chatTypeEszJ2B0a;
        String strName;
        if (amount == null || this.isSendRupee1PulseFired) {
            return;
        }
        this.isSendRupee1PulseFired = true;
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.SEND_RUPEE_1_CTA;
        p217h2.GU39Hcg gU39HcgZYD7SXW6 = zYD7SXW6();
        String str = jGfEYZZVjlBl.fjrmvGoQIbzhQ;
        String str2 = (gU39HcgZYD7SXW6 == null || (chatTypeEszJ2B0a = gU39HcgZYD7SXW6.eszJ2B0a()) == null || (strName = chatTypeEszJ2B0a.name()) == null) ? str : strName;
        String strValueOf = String.valueOf(this.syncmanager.yxejkub());
        String strValueOf2 = String.valueOf(this.isNewChannel);
        p217h2.MY3jR mY3jR = this.launchParams;
        String str3 = (mY3jR == null || !mY3jR.isFromMT()) ? "Chat" : "MT";
        p672w2.U080F u080f = this.mChannel;
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSd, "main-chat-screen", w7Cnq5, new String[]{str2, strValueOf, strValueOf2, str3, source, (u080f == null || (strFIz14cTt = u080f.fIz14cTt()) == null) ? str : strFIz14cTt}, new String[]{"compose-mlp", this.utility.q1ORKN(com.paytm.android.chat.LksRT6.chat_send_rupee_1, amount)}, null, 16, null);
    }

    public final void puVo4fuE() {
    }
}
