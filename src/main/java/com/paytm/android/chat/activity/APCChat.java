package com.paytm.android.chat.activity;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.android.chat.activity.groups.APCSplitDetailActivity;
import com.paytm.android.chat.activity.groups.APCSplitPaymentActivity;
import com.paytm.android.chat.base.APCComposeBaseActivity;
import com.paytm.android.chat.bean.ChatType;
import com.paytm.android.chat.bean.CtaType;
import com.paytm.android.chat.bottomsheet.ChatRenameGroupBS;
import com.paytm.android.chat.bottomsheet.DeclinePaymentBottomSheet;
import com.paytm.android.chat.bottomsheet.MenuItemBottomSheet;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.view.MenuItem;
import com.paytm.android.chat.viewmodels.VPCChat;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.NetworkCustomError;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.Serializable;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.ChatLaunchOption;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.moneytransfer.BankingInfo;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCPulseFlow;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKReceiverDetail;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKTransferDetail;
import net.one97.paytm.design.element.PaytmOverflowMenu;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u008e\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e*\u0002´\u0002\b\u0007\u0018\u0000 Ä\u00022\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002Å\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\b2\u0006\u0010&\u001a\u00020\f2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010\u0005J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\b2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\bH\u0002¢\u0006\u0004\b6\u0010\u0005J\u0017\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u0010\u0005J/\u0010C\u001a\u00020\b2\u0006\u0010=\u001a\u00020<2\u0006\u0010?\u001a\u00020>2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020\u0006H\u0002¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020\b2\u0006\u0010E\u001a\u00020\fH\u0002¢\u0006\u0004\bF\u0010\u000fJ'\u0010K\u001a\u00020\b2\u000e\u0010I\u001a\n\u0012\u0004\u0012\u00020H\u0018\u00010G2\u0006\u0010J\u001a\u00020\fH\u0002¢\u0006\u0004\bK\u0010LJ+\u0010O\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010M\u001a\u0004\u0018\u00010\f2\b\u0010N\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bQ\u0010\u000fJ\u0017\u0010S\u001a\u00020\b2\u0006\u0010R\u001a\u00020\fH\u0002¢\u0006\u0004\bS\u0010\u000fJ)\u0010V\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010T\u001a\u00020\u00062\b\u0010U\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\bV\u0010WJ%\u0010[\u001a\u00020\b2\u0006\u0010X\u001a\u00020\u00062\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020H0YH\u0002¢\u0006\u0004\b[\u0010\\J\u0017\u0010]\u001a\u00020\b2\u0006\u0010?\u001a\u00020\fH\u0002¢\u0006\u0004\b]\u0010\u000fJ'\u0010a\u001a\u00020\b2\u0006\u0010^\u001a\u00020\f2\u0006\u0010_\u001a\u00020\f2\u0006\u0010A\u001a\u00020`H\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\bH\u0002¢\u0006\u0004\bc\u0010\u0005J\u0017\u0010f\u001a\u00020\b2\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020\b2\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bh\u0010gJ'\u0010l\u001a\u00020\b2\u0006\u0010i\u001a\u00020\f2\u0006\u0010j\u001a\u00020\f2\u0006\u0010k\u001a\u00020\fH\u0002¢\u0006\u0004\bl\u0010PJ\u001f\u0010n\u001a\u00020\b2\u0006\u0010m\u001a\u00020\f2\u0006\u0010k\u001a\u00020\fH\u0002¢\u0006\u0004\bn\u0010oJ\u0017\u0010p\u001a\u00020\b2\u0006\u0010i\u001a\u00020\fH\u0002¢\u0006\u0004\bp\u0010\u000fJ\u000f\u0010q\u001a\u00020\bH\u0002¢\u0006\u0004\bq\u0010\u0005J!\u0010v\u001a\u00020\b2\u0006\u0010s\u001a\u00020r2\b\u0010u\u001a\u0004\u0018\u00010tH\u0002¢\u0006\u0004\bv\u0010wJp\u0010\u007f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010x\u001a\u00020\f2\n\b\u0002\u0010y\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010z\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010{\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010|\u001a\u00020\f2\b\b\u0002\u0010}\u001a\u00020\u00062\n\b\u0002\u0010~\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J#\u0010\u0081\u0001\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010~\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0005\b\u0081\u0001\u0010oJ!\u0010\u0082\u0001\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010z\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0082\u0001\u0010oJ$\u0010\u0085\u0001\u001a\u00020\b2\b\u0010\u0084\u0001\u001a\u00030\u0083\u00012\u0006\u0010^\u001a\u00020\fH\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001b\u0010\u0088\u0001\u001a\u00020\b2\u0007\u0010\u001a\u001a\u00030\u0087\u0001H\u0002¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001Jf\u0010\u008a\u0001\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010x\u001a\u00020\f2\b\u0010y\u001a\u0004\u0018\u00010\f2\b\u0010z\u001a\u0004\u0018\u00010\f2\b\u0010{\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010|\u001a\u00020\f2\b\u0010}\u001a\u0004\u0018\u00010\u00062\b\u0010~\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J/\u0010\u008f\u0001\u001a\u00020\b2\b\u0010\u008d\u0001\u001a\u00030\u008c\u00012\t\u0010\u008e\u0001\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u0013\u0010\u0092\u0001\u001a\u00030\u0091\u0001H\u0002¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0011\u0010\u0094\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0094\u0001\u0010\u0005J\u0019\u0010\u0095\u0001\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0005\b\u0095\u0001\u0010\u000fJ\u0011\u0010\u0096\u0001\u001a\u00020\bH\u0002¢\u0006\u0005\b\u0096\u0001\u0010\u0005J\u001d\u0010\u0098\u0001\u001a\u00020\f2\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001JB\u0010\u009f\u0001\u001a\u00020\b2\u0007\u0010\u0097\u0001\u001a\u00020\f2\u0007\u0010\u009a\u0001\u001a\u00020\u00062\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010\f2\u0007\u0010\u009c\u0001\u001a\u00020\f2\b\u0010\u009e\u0001\u001a\u00030\u009d\u0001H\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0012\u0010¡\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0011\u0010£\u0001\u001a\u00020\bH\u0014¢\u0006\u0005\b£\u0001\u0010\u0005J\u0011\u0010¤\u0001\u001a\u00020\bH\u0014¢\u0006\u0005\b¤\u0001\u0010\u0005J\u0011\u0010¥\u0001\u001a\u00020\bH\u0014¢\u0006\u0005\b¥\u0001\u0010\u0005J\u0012\u0010¦\u0001\u001a\u00020\bH\u0015¢\u0006\u0006\b¦\u0001\u0010§\u0001J/\u0010«\u0001\u001a\u00020\b2\u0007\u0010¨\u0001\u001a\u00020\u00152\u0007\u0010©\u0001\u001a\u00020\u00152\t\u0010?\u001a\u0005\u0018\u00010ª\u0001H\u0014¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u0011\u0010\u00ad\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u00ad\u0001\u0010\u0005J*\u0010®\u0001\u001a\u00020\b2\b\u0010\u0084\u0001\u001a\u00030\u0083\u00012\u0006\u0010z\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0006\b®\u0001\u0010¯\u0001J\u0011\u0010°\u0001\u001a\u00020\bH\u0014¢\u0006\u0005\b°\u0001\u0010\u0005J\u0011\u0010±\u0001\u001a\u00020\bH\u0014¢\u0006\u0005\b±\u0001\u0010\u0005J\u0011\u0010²\u0001\u001a\u00020\bH\u0014¢\u0006\u0005\b²\u0001\u0010\u0005J\u001c\u0010´\u0001\u001a\u00020\b2\b\u0010³\u0001\u001a\u00030ª\u0001H\u0014¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u0019\u0010¶\u0001\u001a\u00020\b2\b\u0010^\u001a\u0004\u0018\u00010\f¢\u0006\u0005\b¶\u0001\u0010\u000fJ\u001c\u0010¹\u0001\u001a\u00020\b2\b\u0010¸\u0001\u001a\u00030·\u0001H\u0014¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001c\u0010¼\u0001\u001a\u00020\b2\b\u0010»\u0001\u001a\u00030·\u0001H\u0014¢\u0006\u0006\b¼\u0001\u0010º\u0001R*\u0010Ä\u0001\u001a\u00030½\u00018\u0010@\u0010X\u0091.¢\u0006\u0018\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R*\u0010Ì\u0001\u001a\u00030Å\u00018\u0010@\u0010X\u0091.¢\u0006\u0018\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R*\u0010Ô\u0001\u001a\u00030Í\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0006\bÒ\u0001\u0010Ó\u0001R*\u0010Ü\u0001\u001a\u00030Õ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÖ\u0001\u0010×\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0006\bÚ\u0001\u0010Û\u0001R*\u0010ä\u0001\u001a\u00030Ý\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÞ\u0001\u0010ß\u0001\u001a\u0006\bà\u0001\u0010á\u0001\"\u0006\bâ\u0001\u0010ã\u0001R*\u0010ì\u0001\u001a\u00030å\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bæ\u0001\u0010ç\u0001\u001a\u0006\bè\u0001\u0010é\u0001\"\u0006\bê\u0001\u0010ë\u0001R*\u0010ô\u0001\u001a\u00030í\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R*\u0010ü\u0001\u001a\u00030õ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bö\u0001\u0010÷\u0001\u001a\u0006\bø\u0001\u0010ù\u0001\"\u0006\bú\u0001\u0010û\u0001R*\u0010\u0084\u0002\u001a\u00030ý\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bþ\u0001\u0010ÿ\u0001\u001a\u0006\b\u0080\u0002\u0010\u0081\u0002\"\u0006\b\u0082\u0002\u0010\u0083\u0002R*\u0010\u008c\u0002\u001a\u00030\u0085\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0086\u0002\u0010\u0087\u0002\u001a\u0006\b\u0088\u0002\u0010\u0089\u0002\"\u0006\b\u008a\u0002\u0010\u008b\u0002R*\u0010\u0094\u0002\u001a\u00030\u008d\u00028\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008e\u0002\u0010\u008f\u0002\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002\"\u0006\b\u0092\u0002\u0010\u0093\u0002R\u001a\u0010\u0097\u0002\u001a\u00030\u0095\u00028\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¥\u0001\u0010\u0096\u0002R\u001c\u0010\u009b\u0002\u001a\u0005\u0018\u00010\u0098\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0002\u0010\u009a\u0002R!\u0010¡\u0002\u001a\u00030\u009c\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009d\u0002\u0010\u009e\u0002\u001a\u0006\b\u009f\u0002\u0010 \u0002R\u001c\u0010¥\u0002\u001a\u0005\u0018\u00010¢\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0002\u0010¤\u0002R!\u0010\r\u001a\u0004\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¦\u0002\u0010\u009e\u0002\u001a\u0006\b§\u0002\u0010¨\u0002R\u001c\u0010«\u0002\u001a\u0005\u0018\u00010©\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010ª\u0002R\u001c\u0010¯\u0002\u001a\u0005\u0018\u00010¬\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0002\u0010®\u0002R\"\u0010³\u0002\u001a\u000b\u0012\u0005\u0012\u00030°\u0002\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0002\u0010²\u0002R\u0018\u0010·\u0002\u001a\u00030´\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0002\u0010¶\u0002R!\u0010¼\u0002\u001a\u00030¸\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¹\u0002\u0010\u009e\u0002\u001a\u0006\bº\u0002\u0010»\u0002R \u0010À\u0002\u001a\u00020\u00028TX\u0094\u0084\u0002¢\u0006\u0010\n\u0006\b½\u0002\u0010\u009e\u0002\u001a\u0006\b¾\u0002\u0010¿\u0002R\u0019\u0010Ã\u0002\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0002\u0010Â\u0002¨\u0006Æ\u0002"}, d2 = {"Lcom/paytm/android/chat/activity/APCChat;", "Lcom/paytm/android/chat/base/APCComposeBaseActivity;", "Lcom/paytm/android/chat/viewmodels/VPCChat;", "LY2/W7Cnq5;", "<init>", "()V", "", OAuthDataProviderImpl.IS_DARK_MODE, "", "odQfI1", "(Z)V", "ybuvckV", "", "source", "k3ZBqHt3", "(Ljava/lang/String;)V", "aI4k8", "splitId", "uQYm2Wum", "", PayUtility.CREATED_AT, "", "configDurationInMonths", "bglEEIR", "(JI)Z", "Lcom/paytm/android/chat/data/models/messages/W7Cnq5$U080F;", "message", "xpUQKT", "(Lcom/paytm/android/chat/data/models/messages/W7Cnq5$U080F;)V", "Lv2/AAnYcst;", "payDetails", "isFromShellUI", "aDOYv", "(Lv2/AAnYcst;Z)V", "Lcom/paytm/android/chat/data/models/messages/W7Cnq5$MY3jR;", "adminMessage", "r3XKhbvb", "(Lcom/paytm/android/chat/data/models/messages/W7Cnq5$MY3jR;)V", "deepLink", "Lcom/paytm/android/chat/ui/components/message/ECK8f;", GAUtil.EVENT, "o5jRF", "(Ljava/lang/String;Lcom/paytm/android/chat/ui/components/message/ECK8f;)V", "rTaR0", "oc8Tbfa", "gQPRgpV", "Landroidx/compose/ui/layout/Jg4Z0Io9;", "coordinates", "yx4qN1St", "(Landroidx/compose/ui/layout/Jg4Z0Io9;)V", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "chatChannel", "bnJzqfq", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;)V", "zLvhw", "Landroid/view/View;", SFConstants.VIEW, "hTBFqFPh", "(Landroid/view/View;)V", "uwVTjyq", "Lcom/paytm/android/chat/data/models/messages/H8UuVVi;", "cta", "Lcom/paytm/android/chat/data/models/messages/IMpOqqn;", "data", "LP2/MY3jR;", "listener", "isSender", "qCGxj", "(Lcom/paytm/android/chat/data/models/messages/H8UuVVi;Lcom/paytm/android/chat/data/models/messages/IMpOqqn;LP2/MY3jR;Z)V", "mobileNumber", "l9JoL", "", "Lcom/paytm/android/chat/view/MenuItem;", "items", "headName", "mr1fTNK", "(Ljava/util/List;Ljava/lang/String;)V", "note1", "note2", "zHXKq7", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ydWkWRd", "title", "wfoNLtWI", "isWalletUser", "textOnCta", "ag50RLn1", "(Ljava/lang/String;ZLjava/lang/String;)V", "isBlocked", "Lcom/paytm/android/chat/data/models/messages/ComposeList;", "bottomBarMenuItems", "vxViW", "(ZLcom/paytm/android/chat/data/models/messages/ComposeList;)V", "gqSXcI", "url", "requestId", "Lcom/paytm/android/chat/services/HicDZW;", "ot8ywK", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytm/android/chat/services/HicDZW;)V", "qxaeMne0", "Lcom/paytm/android/chat/data/models/messages/VI3TfJlk;", "fileMsgDataModel", "pI1P8L2", "(Lcom/paytm/android/chat/data/models/messages/VI3TfJlk;)V", "dtqdTx", "fileUrl", "fileType", "messageId", "oUtADv", "imgUrl", "fXhhr6w", "(Ljava/lang/String;Ljava/lang/String;)V", "hjl7J", "jMuFaJ", "Lw2/U080F;", "channel", "Lnet/one97/paytm/common/entity/chat/ChatLaunchOption;", "launchOption", "hKDYFgjB", "(Lw2/U080F;Lnet/one97/paytm/common/entity/chat/ChatLaunchOption;)V", "payClickId", "payeeId", "amount", "note", "splitDescription", "isCommentEditable", "textOnCtaForPulse", "gVPJ4", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "s6YWl", "awwDYus", "Landroid/content/Context;", "context", "qi41xwp", "(Landroid/content/Context;Ljava/lang/String;)V", "Lcom/paytm/android/chat/data/models/messages/HicDZW;", "m4NIP", "(Lcom/paytm/android/chat/data/models/messages/HicDZW;)V", "fHcjTPEy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;", "receiver", "displayName", "bdisc7a", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/ChatPayeeUser;Ljava/lang/String;Lv2/AAnYcst;)V", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "yuVF0a", "()Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "lJbmTkk", "mJ8rD82V", "vpxfL5", SDKConstants.CUI_KEY_PAYMENT_STATUS, "nixfT0", "(Ljava/lang/Integer;)Ljava/lang/String;", "isTappable", p497q7.SFMiYa.UTILITY_KEY_DESCRIPTION, "chatAge", "Lcom/paytm/android/chat/data/models/sync/base/CPCSyncState;", "syncState", "iQdQxA", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/paytm/android/chat/data/models/sync/base/CPCSyncState;)V", "jjhZYMmG", "()Z", "init", "nhkrxQ", "sRtu3PUY", "tEbMphw", "(Landroidx/compose/runtime/SFMiYa;I)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "hYBrF", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "onPause", "onStop", "onResume", SDKConstants.PUSH_FROM_INTENT, "onNewIntent", "(Landroid/content/Intent;)V", "aDAs2Wj", "Landroid/os/Bundle;", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "savedInstanceState", "onRestoreInstanceState", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "xINpNt2d", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "gmzPK", "()Lcom/paytm/android/chat/managers/syncing/MY3jR;", "setSyncManager$imsdk_release", "(Lcom/paytm/android/chat/managers/syncing/MY3jR;)V", "syncManager", "Lcom/paytm/android/chat/contact/GU39Hcg;", "fdmP9GD", "Lcom/paytm/android/chat/contact/GU39Hcg;", "vo5p9AUA", "()Lcom/paytm/android/chat/contact/GU39Hcg;", "setContactsManager$imsdk_release", "(Lcom/paytm/android/chat/contact/GU39Hcg;)V", "contactsManager", "LR2/N1vNRFSd;", "vskcqLTQ", "LR2/N1vNRFSd;", "ujRx4Hw0", "()LR2/N1vNRFSd;", "setAnalyticsManager", "(LR2/N1vNRFSd;)V", "analyticsManager", "LS2/MY3jR;", "pz7TsV", "LS2/MY3jR;", "gPR8wSDL", "()LS2/MY3jR;", "setSessionManager", "(LS2/MY3jR;)V", "sessionManager", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "dNE3s", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "kNsovV", "()Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "setSharedPref", "(Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;)V", "sharedPref", "Lcom/paytm/android/chat/GU39Hcg;", "i2VlO", "Lcom/paytm/android/chat/GU39Hcg;", "xUx1Ru", "()Lcom/paytm/android/chat/GU39Hcg;", "setGenericChatInteractionHelper", "(Lcom/paytm/android/chat/GU39Hcg;)V", "genericChatInteractionHelper", "LQ2/RFQ3AA8;", "zigsCJW", "LQ2/RFQ3AA8;", "ii763sXT", "()LQ2/RFQ3AA8;", "setAccessibilityManager", "(LQ2/RFQ3AA8;)V", "accessibilityManager", "Lcom/paytm/android/chat/utils/notification/RFQ3AA8;", "ca3iT", "Lcom/paytm/android/chat/utils/notification/RFQ3AA8;", "b2Rm3GCi", "()Lcom/paytm/android/chat/utils/notification/RFQ3AA8;", "setNotificationManager", "(Lcom/paytm/android/chat/utils/notification/RFQ3AA8;)V", "notificationManager", "Lcom/paytm/android/chat/usecase/prefetch/MY3jR;", "bBHqyf", "Lcom/paytm/android/chat/usecase/prefetch/MY3jR;", "eLTtT", "()Lcom/paytm/android/chat/usecase/prefetch/MY3jR;", "setChannelAndMessagePrefetchUseCase", "(Lcom/paytm/android/chat/usecase/prefetch/MY3jR;)V", "channelAndMessagePrefetchUseCase", "Lcom/paytm/android/chat/managers/messaging/RFQ3AA8;", "xnFvJEz", "Lcom/paytm/android/chat/managers/messaging/RFQ3AA8;", "getChatMessagingService", "()Lcom/paytm/android/chat/managers/messaging/RFQ3AA8;", "setChatMessagingService", "(Lcom/paytm/android/chat/managers/messaging/RFQ3AA8;)V", "chatMessagingService", "Lcom/paytm/android/chat/usecase/SFMiYa;", "cOkM2", "Lcom/paytm/android/chat/usecase/SFMiYa;", "zqnm7T", "()Lcom/paytm/android/chat/usecase/SFMiYa;", "setReminderTooltipUseCase", "(Lcom/paytm/android/chat/usecase/SFMiYa;)V", "reminderTooltipUseCase", "Lh2/MY3jR;", "Lh2/MY3jR;", "launchParams", "Lcom/paytm/android/chat/services/MY3jR;", "ytgMq", "Lcom/paytm/android/chat/services/MY3jR;", "audioPlayerManager", "Landroid/media/AudioManager;", "lw3QOa", "Lkotlin/Lazy;", "egPsQi", "()Landroid/media/AudioManager;", "audioManager", "Landroid/media/MediaPlayer;", "qLTwSRg", "Landroid/media/MediaPlayer;", "mediaPlayer", "kEFka3", "aIDER", "()Ljava/lang/String;", "Lnet/one97/paytm/design/element/PaytmOverflowMenu;", "Lnet/one97/paytm/design/element/PaytmOverflowMenu;", "paytmOverflowMenu", "Landroidx/recyclerview/widget/RecyclerView;", "gzG2nSGx", "Landroidx/recyclerview/widget/RecyclerView;", "overflowRecyclerView", "LPc/XbU7b;", "aunfN", "Ljava/util/List;", "lastListPopupMenu", "com/paytm/android/chat/activity/APCChat$JQAVH", "lxTJQA", "Lcom/paytm/android/chat/activity/APCChat$JQAVH;", "popupClickListener", "LPc/LNd998w;", "c7YX1WU9", "bbm3Ae8Q", "()LPc/LNd998w;", "overflowMenuAdapter", "unpHX", "eeNMl", "()Lcom/paytm/android/chat/viewmodels/VPCChat;", "viewModel", "jac3rpKK", "Z", "isReminderButtonPositionedFirstTime", "egwiL", "MY3jR", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APCChat extends APCComposeBaseActivity<VPCChat, Y2.W7Cnq5> {

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int hPPIn = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public List lastListPopupMenu;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public com.paytm.android.chat.usecase.prefetch.MY3jR channelAndMessagePrefetchUseCase;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public com.paytm.android.chat.usecase.SFMiYa reminderTooltipUseCase;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public com.paytm.android.chat.utils.notification.RFQ3AA8 notificationManager;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPref;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public com.paytm.android.chat.contact.GU39Hcg contactsManager;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public RecyclerView overflowRecyclerView;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public com.paytm.android.chat.GU39Hcg genericChatInteractionHelper;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public PaytmOverflowMenu paytmOverflowMenu;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public S2.MY3jR sessionManager;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public MediaPlayer mediaPlayer;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public p217h2.MY3jR launchParams;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public R2.N1vNRFSd analyticsManager;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.syncing.MY3jR syncManager;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public com.paytm.android.chat.managers.messaging.RFQ3AA8 chatMessagingService;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public com.paytm.android.chat.services.MY3jR audioPlayerManager;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public Q2.RFQ3AA8 accessibilityManager;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Lazy audioManager = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.activity.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return APCChat.l67YuttP(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final Lazy source = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.activity.Bv3FS
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return APCChat.pkC1aPfm(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final JQAVH popupClickListener = new JQAVH();

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final Lazy overflowMenuAdapter = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.activity.XR9Xco
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return APCChat.yhHcx(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Lazy viewModel = new androidx.lifecycle.D4KLUvX(Reflection.getOrCreateKotlinClass(VPCChat.class), new VVpVRy(this), new Function0() { // from class: com.paytm.android.chat.activity.Qq2TyU2J
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return APCChat.h0P4LE(this.njNibPNp);
        }
    }, new SFMiYa(null, this));

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public boolean isReminderButtonPositionedFirstTime = true;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[CtaType.values().length];
            try {
                iArr[CtaType.DEEPLINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements p372m3.N1vNRFSd {
        public final /* synthetic */ List aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ MenuItemBottomSheet zDWsfFRp;

        public Bv3FS(List list, String str, MenuItemBottomSheet menuItemBottomSheet) {
            this.aXYSYCVY = list;
            this.eLbhX59K = str;
            this.zDWsfFRp = menuItemBottomSheet;
        }

        @Override // p372m3.N1vNRFSd
        public void eszJ2B0a(MenuItem item, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            APCChat aPCChat = APCChat.this;
            List list = this.aXYSYCVY;
            String str = this.eLbhX59K;
            try {
                Result.Companion companion = Result.INSTANCE;
                aPCChat.nimiGA().osx7Pl0E(aPCChat, item.getDeeplink());
                R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = aPCChat.ujRx4Hw0();
                R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.BOTTOM_BAR_MENU_OPTION_CLICK;
                String[] strArr = {"compose-mlp"};
                String strValueOf = String.valueOf(i10 + 1);
                String title = ((MenuItem) list.get(i10)).getTitle();
                if (title == null) {
                    title = "";
                }
                R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw0, "main-chat-screen", w7Cnq5, new String[]{strValueOf, title, str}, strArr, null, 16, null);
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements com.paytm.android.chat.services.GU39Hcg {
        public GU39Hcg() {
        }

        @Override // com.paytm.android.chat.services.GU39Hcg
        public void eszJ2B0a() {
            APCChat.this.mediaPlayer = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Pc.N1vNRFSd {
        public HicDZW() {
        }

        @Override // Pc.N1vNRFSd
        public void eszJ2B0a(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            AppUtilKt.zlPyDfl(APCChat.this, reason);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements Pc.LNd998w.AAnYcst {
        public JQAVH() {
        }

        @Override // Pc.LNd998w.AAnYcst
        public void eszJ2B0a(int i10) {
            Pc.XbU7b xbU7b;
            List list = APCChat.this.lastListPopupMenu;
            String strZDWsfFRp = (list == null || (xbU7b = (Pc.XbU7b) CollectionsKt.getOrNull(list, i10)) == null) ? null : xbU7b.zDWsfFRp();
            if (Intrinsics.areEqual(strZDWsfFRp, APCChat.this.getString(com.paytm.android.chat.LksRT6.chat_module_view_profile))) {
                APCChat.this.mJ8rD82V("kebab menu");
            } else if (Intrinsics.areEqual(strZDWsfFRp, APCChat.this.getString(com.paytm.android.chat.LksRT6.chat_module_unfav)) || Intrinsics.areEqual(strZDWsfFRp, APCChat.this.getString(com.paytm.android.chat.LksRT6.chat_module_fav))) {
                APCChat.this.eeNMl().qOG2riO();
            } else if (Intrinsics.areEqual(strZDWsfFRp, APCChat.this.getString(com.paytm.android.chat.LksRT6.chat_module_view_hidden_payments))) {
                APCChat.this.vpxfL5();
            }
            PaytmOverflowMenu paytmOverflowMenu = APCChat.this.paytmOverflowMenu;
            if (paytmOverflowMenu != null) {
                paytmOverflowMenu.yxejkub();
            }
            if (strZDWsfFRp != null) {
                R2.N1vNRFSd.uTIfLNK0(APCChat.this.ujRx4Hw0(), "main-chat-screen", R2.W7Cnq5.KEBAB_MENU_OPTION_CLICK, new String[]{"ChatChannel", strZDWsfFRp}, new String[]{"compose-mlp"}, null, 16, null);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.ui.layout.Jg4Z0Io9 $coordinates;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ MPCChatChannel $chatChannel;
            final /* synthetic */ Nc.Qq2TyU2J $nudgeData;
            final /* synthetic */ com.paytm.android.chat.usecase.VVpVRy $reminderState;
            int label;
            final /* synthetic */ APCChat this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(APCChat aPCChat, Nc.Qq2TyU2J qq2TyU2J, com.paytm.android.chat.usecase.VVpVRy vVpVRy, MPCChatChannel mPCChatChannel, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = aPCChat;
                this.$nudgeData = qq2TyU2J;
                this.$reminderState = vVpVRy;
                this.$chatChannel = mPCChatChannel;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(APCChat aPCChat, MPCChatChannel mPCChatChannel) {
                aPCChat.bnJzqfq(mPCChatChannel);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$1(APCChat aPCChat, MPCChatChannel mPCChatChannel) {
                aPCChat.bnJzqfq(mPCChatChannel);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$2(APCChat aPCChat, MPCChatChannel mPCChatChannel) {
                R2.N1vNRFSd.q1ORKN(aPCChat.ujRx4Hw0(), "main-chat-screen", R2.W7Cnq5.CHAT_REMINDER_TOOLTIP_DISMISSED, "/mt_main_chat_screen", mPCChatChannel.customType, null, null, null, null, null, null, null, null, 4080, null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$nudgeData, this.$reminderState, this.$chatChannel, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                APCChat aPCChat = this.this$0;
                String string = aPCChat.getString(com.paytm.android.chat.LksRT6.chat_reminder_tooltip_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = this.this$0.getString(com.paytm.android.chat.LksRT6.chat_reminder_tooltip_subtitle);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Nc.VI3TfJlk.MY3jR mY3jRQLLw0g = new Nc.VI3TfJlk.MY3jR(aPCChat, string, string2, this.$nudgeData).dUI84(Nc.AAnYcst.FIXED).uTIfLNK0(Boxing.boxInt(com.paytm.android.chat.AXWzg4r.chat_ic_reminder_tooltip)).ivfTYNl(this.this$0.getString(com.paytm.android.chat.LksRT6.chat_reminder_tooltip_cta)).eLbhX59K(this.$reminderState.eszJ2B0a()).qLLw0g(Nc.ECK8f.BOTTOM);
                final APCChat aPCChat2 = this.this$0;
                final MPCChatChannel mPCChatChannel = this.$chatChannel;
                Nc.VI3TfJlk.MY3jR mY3jRZPJpxWz = mY3jRQLLw0g.zPJpxWz(new Function0() { // from class: com.paytm.android.chat.activity.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCChat.LNd998w.MY3jR.invokeSuspend$lambda$0(aPCChat2, mPCChatChannel);
                    }
                });
                final APCChat aPCChat3 = this.this$0;
                final MPCChatChannel mPCChatChannel2 = this.$chatChannel;
                Nc.VI3TfJlk.MY3jR mY3jROZ7qYn = mY3jRZPJpxWz.oZ7qYn(new Function0() { // from class: com.paytm.android.chat.activity.BgOcqi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCChat.LNd998w.MY3jR.invokeSuspend$lambda$1(aPCChat3, mPCChatChannel2);
                    }
                });
                final APCChat aPCChat4 = this.this$0;
                final MPCChatChannel mPCChatChannel3 = this.$chatChannel;
                mY3jROZ7qYn.rjljd6i(new Function0() { // from class: com.paytm.android.chat.activity.FsJiNjAN
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCChat.LNd998w.MY3jR.invokeSuspend$lambda$2(aPCChat4, mPCChatChannel3);
                    }
                }).eszJ2B0a().bsO5Vo();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(androidx.compose.ui.layout.Jg4Z0Io9 jg4Z0Io9, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$coordinates = jg4Z0Io9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APCChat.this.new LNd998w(this.$coordinates, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:38:0x010b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objEszJ2B0a;
            com.paytm.android.chat.usecase.VVpVRy vVpVRy;
            p672w2.U080F mChannel;
            MPCChatChannel mPCChatChannelOsx7Pl0E;
            Object objQ1ORKN;
            com.paytm.android.chat.usecase.VVpVRy vVpVRy2;
            MPCChatChannel mPCChatChannel;
            kotlinx.coroutines.MNBnd mNBndELbhX59K;
            MY3jR mY3jR;
            MPCChatChannel mPCChatChannel2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.usecase.SFMiYa sFMiYaZqnm7T = APCChat.this.zqnm7T();
                this.label = 1;
                objEszJ2B0a = sFMiYaZqnm7T.eszJ2B0a(this);
                if (objEszJ2B0a != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                ResultKt.throwOnFailure(obj);
                objEszJ2B0a = obj;
            } else {
                if (i10 == 2) {
                    vVpVRy = (com.paytm.android.chat.usecase.VVpVRy) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mChannel = APCChat.this.eeNMl().getMChannel();
                    if (mChannel != null || (mPCChatChannelOsx7Pl0E = com.paytm.android.chat.data.models.channels.converter.AAnYcst.osx7Pl0E(mChannel, false, true, APCChat.this.eeNMl().utI2b6())) == null) {
                        return Unit.INSTANCE;
                    }
                    com.paytm.android.chat.AAnYcst aAnYcstNimiGA = APCChat.this.nimiGA();
                    this.L$0 = vVpVRy;
                    this.L$1 = mPCChatChannelOsx7Pl0E;
                    this.label = 3;
                    objQ1ORKN = aAnYcstNimiGA.q1ORKN(mPCChatChannelOsx7Pl0E, this);
                    if (objQ1ORKN != coroutine_suspended) {
                        vVpVRy2 = vVpVRy;
                        mPCChatChannel = mPCChatChannelOsx7Pl0E;
                        if (((Boolean) objQ1ORKN).booleanValue()) {
                            long jDUI84 = androidx.compose.ui.layout.XR9Xco.dUI84(this.$coordinates);
                            int iUTIfLNK0 = (int) fu36n3.W7Cnq5.uTIfLNK0(jDUI84);
                            int iUYRSwDm = (int) fu36n3.W7Cnq5.uYRSwDm(jDUI84);
                            int iDUI84 = fxz8mb.NUIvmoc.dUI84(this.$coordinates.aXYSYCVY());
                            int iOsx7Pl0E = fxz8mb.NUIvmoc.osx7Pl0E(this.$coordinates.aXYSYCVY());
                            View decorView = APCChat.this.getWindow().getDecorView();
                            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
                            Nc.Qq2TyU2J qq2TyU2J = new Nc.Qq2TyU2J(iUTIfLNK0, iUYRSwDm, iDUI84, iOsx7Pl0E, decorView, epklhjf.MY3jR.aXYSYCVY(APCChat.this, com.paytm.android.chat.AXWzg4r.chat_calendar_with_dates));
                            mNBndELbhX59K = kotlinx.coroutines.Q5YIo.eLbhX59K();
                            mY3jR = new MY3jR(APCChat.this, qq2TyU2J, vVpVRy2, mPCChatChannel, null);
                            this.L$0 = mPCChatChannel;
                            this.L$1 = null;
                            this.label = 4;
                            if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, mY3jR, this) != coroutine_suspended) {
                                mPCChatChannel2 = mPCChatChannel;
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
                if (i10 == 3) {
                    MPCChatChannel mPCChatChannel3 = (MPCChatChannel) this.L$1;
                    com.paytm.android.chat.usecase.VVpVRy vVpVRy3 = (com.paytm.android.chat.usecase.VVpVRy) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    mPCChatChannel = mPCChatChannel3;
                    vVpVRy2 = vVpVRy3;
                    objQ1ORKN = obj;
                    if (((Boolean) objQ1ORKN).booleanValue()) {
                        long jDUI85 = androidx.compose.ui.layout.XR9Xco.dUI84(this.$coordinates);
                        int iUTIfLNK1 = (int) fu36n3.W7Cnq5.uTIfLNK0(jDUI85);
                        int iUYRSwDm2 = (int) fu36n3.W7Cnq5.uYRSwDm(jDUI85);
                        int iDUI85 = fxz8mb.NUIvmoc.dUI84(this.$coordinates.aXYSYCVY());
                        int iOsx7Pl0E2 = fxz8mb.NUIvmoc.osx7Pl0E(this.$coordinates.aXYSYCVY());
                        View decorView2 = APCChat.this.getWindow().getDecorView();
                        Intrinsics.checkNotNullExpressionValue(decorView2, "getDecorView(...)");
                        Nc.Qq2TyU2J qq2TyU2J2 = new Nc.Qq2TyU2J(iUTIfLNK1, iUYRSwDm2, iDUI85, iOsx7Pl0E2, decorView2, epklhjf.MY3jR.aXYSYCVY(APCChat.this, com.paytm.android.chat.AXWzg4r.chat_calendar_with_dates));
                        mNBndELbhX59K = kotlinx.coroutines.Q5YIo.eLbhX59K();
                        mY3jR = new MY3jR(APCChat.this, qq2TyU2J2, vVpVRy2, mPCChatChannel, null);
                        this.L$0 = mPCChatChannel;
                        this.L$1 = null;
                        this.label = 4;
                        if (kotlinx.coroutines.HicDZW.dUI84(mNBndELbhX59K, mY3jR, this) != coroutine_suspended) {
                            mPCChatChannel2 = mPCChatChannel;
                        }
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mPCChatChannel2 = (MPCChatChannel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            R2.N1vNRFSd.q1ORKN(APCChat.this.ujRx4Hw0(), "main-chat-screen", R2.W7Cnq5.CHAT_REMINDER_TOOLTIP_SHOWN, "/mt_main_chat_screen", mPCChatChannel2.customType, null, null, null, null, null, null, null, null, 4080, null);
            return Unit.INSTANCE;
            vVpVRy = (com.paytm.android.chat.usecase.VVpVRy) objEszJ2B0a;
            if (!vVpVRy.eLbhX59K()) {
                return Unit.INSTANCE;
            }
            long jAXYSYCVY = vVpVRy.aXYSYCVY();
            this.L$0 = vVpVRy;
            this.label = 2;
            if (kotlinx.coroutines.VX4rr.aXYSYCVY(jAXYSYCVY, this) != coroutine_suspended) {
                mChannel = APCChat.this.eeNMl().getMChannel();
                if (mChannel != null) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements ChatRenameGroupBS.MY3jR {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ ChatRenameGroupBS eLbhX59K;

        public Lx1jI(String str, ChatRenameGroupBS chatRenameGroupBS) {
            this.aXYSYCVY = str;
            this.eLbhX59K = chatRenameGroupBS;
        }

        @Override // com.paytm.android.chat.bottomsheet.ChatRenameGroupBS.MY3jR
        public void eszJ2B0a(String str) {
            if (str != null && str.length() != 0) {
                APCChat.this.eeNMl().pVONR3(str, this.aXYSYCVY);
            }
            this.eLbhX59K.aXYSYCVY();
        }
    }

    /* JADX INFO: renamed from: com.paytm.android.chat.activity.APCChat$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void aXYSYCVY(Companion companion, Context context, p217h2.MY3jR mY3jR, com.paytm.android.chat.usecase.prefetch.MY3jR mY3jR2, String str, int i10, Object obj) {
            if ((i10 & 8) != 0) {
                str = null;
            }
            companion.eszJ2B0a(context, mY3jR, mY3jR2, str);
        }

        public final void eszJ2B0a(Context context, p217h2.MY3jR launchParams, com.paytm.android.chat.usecase.prefetch.MY3jR channelAndMessagePrefetchUseCase, String str) {
            BankingInfo bankingInfo;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(launchParams, "launchParams");
            Intrinsics.checkNotNullParameter(channelAndMessagePrefetchUseCase, "channelAndMessagePrefetchUseCase");
            ReceiverUserState receiverUserState = ReceiverUserState.INVITE;
            SubTitleDetails subTitleDetails = launchParams.getSubTitleDetails();
            if (receiverUserState != ((subTitleDetails == null || (bankingInfo = subTitleDetails.getBankingInfo()) == null) ? null : bankingInfo.getReceiverUserState())) {
                channelAndMessagePrefetchUseCase.eszJ2B0a(launchParams, "msgListScreen");
            }
            Intent intent = new Intent(context, (Class<?>) APCChat.class);
            Integer activityStartFlag = launchParams.getActivityStartFlag();
            int iIntValue = activityStartFlag != null ? activityStartFlag.intValue() : 67108864;
            if (!(context instanceof Activity)) {
                iIntValue |= 268435456;
            }
            intent.putExtra("chatActivityLaunchParams", launchParams);
            intent.addFlags(iIntValue);
            if (str != null && !StringsKt.isBlank(str)) {
                intent.putExtra("source", str);
            }
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements DeclinePaymentBottomSheet.MY3jR {
        public final /* synthetic */ com.paytm.android.chat.data.models.messages.H8UuVVi aXYSYCVY;
        public final /* synthetic */ com.paytm.android.chat.data.models.messages.IMpOqqn eLbhX59K;
        public final /* synthetic */ P2.MY3jR zDWsfFRp;

        public N1vNRFSd(com.paytm.android.chat.data.models.messages.H8UuVVi h8UuVVi, com.paytm.android.chat.data.models.messages.IMpOqqn iMpOqqn, P2.MY3jR mY3jR) {
            this.aXYSYCVY = h8UuVVi;
            this.eLbhX59K = iMpOqqn;
            this.zDWsfFRp = mY3jR;
        }

        @Override // com.paytm.android.chat.bottomsheet.DeclinePaymentBottomSheet.MY3jR
        public void eszJ2B0a() {
            APCChat.this.eeNMl().fUgw8K(APCChat.this, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends AbstractCoroutineContextElement implements kotlinx.coroutines.QChIE25g {
        public RFQ3AA8(kotlinx.coroutines.QChIE25g.MY3jR mY3jR) {
            super(mY3jR);
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            Ac.HicDZW.zDWsfFRp(th2);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends Lambda implements Function0 {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.$extrasProducer = function0;
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final giothpj5.MY3jR invoke() {
            giothpj5.MY3jR mY3jR;
            Function0 function0 = this.$extrasProducer;
            return (function0 == null || (mY3jR = (giothpj5.MY3jR) function0.invoke()) == null) ? this.$this_viewModels.getDefaultViewModelCreationExtras() : mY3jR;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends Lambda implements Function0 {
        final /* synthetic */ ComponentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(ComponentActivity componentActivity) {
            super(0);
            this.$this_viewModels = componentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final androidx.lifecycle.PNhZ1c invoke() {
            return this.$this_viewModels.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $messageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(String str, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$messageId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APCChat.this.new W7Cnq5(this.$messageId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            try {
                APCChat.this.eeNMl().fl0uGCpi(this.$messageId);
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ APCChat this$0;

            /* JADX INFO: renamed from: com.paytm.android.chat.activity.APCChat$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0910MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ APCChat njNibPNp;

                public C0910MY3jR(APCChat aPCChat) {
                    this.njNibPNp = aPCChat;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlinx.coroutines.flow.JQAVH
                /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
                public final Object emit(com.paytm.android.chat.viewmodels.MY3jR mY3jR, Continuation continuation) {
                    p217h2.MY3jR mY3jR2;
                    String strFIz14cTt;
                    String str;
                    String strFIz14cTt2;
                    String strFIz14cTt3;
                    p217h2.MY3jR mY3jR3;
                    if (mY3jR instanceof com.paytm.android.chat.viewmodels.MY3jR.W7Cnq5) {
                        this.njNibPNp.eeNMl().b1ifR025(this.njNibPNp, ((com.paytm.android.chat.viewmodels.MY3jR.W7Cnq5) mY3jR).eszJ2B0a(), "Preload");
                    } else {
                        p217h2.MY3jR mY3jR4 = null;
                        if (mY3jR instanceof com.paytm.android.chat.viewmodels.MY3jR.LNd998w) {
                            com.paytm.android.chat.viewmodels.MY3jR.LNd998w lNd998w = (com.paytm.android.chat.viewmodels.MY3jR.LNd998w) mY3jR;
                            if (!Intrinsics.areEqual(this.njNibPNp.eeNMl().getSelfUserId(), lNd998w.eszJ2B0a())) {
                                this.njNibPNp.gPR8wSDL().eszJ2B0a().put(this.njNibPNp.eeNMl().getMChannelUrl(), this.njNibPNp.eeNMl().getMChannel());
                                APCProfile.Companion mY3jR5 = APCProfile.INSTANCE;
                                APCChat aPCChat = this.njNibPNp;
                                p217h2.MY3jR mY3jR6 = aPCChat.launchParams;
                                if (mY3jR6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                                    mY3jR3 = null;
                                } else {
                                    mY3jR3 = mY3jR6;
                                }
                                mY3jR5.eszJ2B0a(aPCChat, p217h2.MY3jR.copy$default(mY3jR3, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, lNd998w.eszJ2B0a(), null, null, null, null, false, false, null, null, null, false, null, false, -2097153, 3, null), "Tagging");
                            }
                        } else {
                            String str2 = "N/A";
                            if (mY3jR instanceof com.paytm.android.chat.viewmodels.MY3jR.Lx1jI) {
                                R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.PAY_CTA_CLICK_FAIL;
                                p217h2.MY3jR mY3jR7 = this.njNibPNp.launchParams;
                                if (mY3jR7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                                    mY3jR7 = null;
                                }
                                str = mY3jR7.isFromMT() ? "MT" : "chat";
                                R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = this.njNibPNp.ujRx4Hw0();
                                com.paytm.android.chat.viewmodels.MY3jR.Lx1jI lx1jI = (com.paytm.android.chat.viewmodels.MY3jR.Lx1jI) mY3jR;
                                String strZDWsfFRp = lx1jI.zDWsfFRp();
                                if (strZDWsfFRp == null) {
                                    strZDWsfFRp = "N/A";
                                }
                                String[] strArr = {"compose-mlp", "", "", strZDWsfFRp};
                                String[] strArr2 = new String[6];
                                strArr2[0] = this.njNibPNp.ujRx4Hw0().jAM6dcNA(this.njNibPNp.eeNMl().getMChannel(), null).getFirst();
                                strArr2[1] = lx1jI.eLbhX59K();
                                strArr2[2] = lx1jI.eszJ2B0a();
                                strArr2[3] = String.valueOf(this.njNibPNp.gmzPK().yxejkub());
                                strArr2[4] = str;
                                p672w2.U080F mChannel = this.njNibPNp.eeNMl().getMChannel();
                                if (mChannel != null && (strFIz14cTt3 = mChannel.fIz14cTt()) != null) {
                                    str2 = strFIz14cTt3;
                                }
                                strArr2[5] = str2;
                                R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw0, "main-chat-screen", w7Cnq5, strArr2, strArr, null, 16, null);
                                if (lx1jI.aXYSYCVY() != null) {
                                    this.njNibPNp.eeNMl().csdTuPIG(lx1jI.aXYSYCVY(), com.paytm.android.chat.utils.UjGBKKw.ERROR);
                                }
                            } else if (mY3jR instanceof com.paytm.android.chat.viewmodels.MY3jR.XbU7b) {
                                com.paytm.android.chat.viewmodels.MY3jR.XbU7b xbU7b = (com.paytm.android.chat.viewmodels.MY3jR.XbU7b) mY3jR;
                                if (xbU7b.eszJ2B0a()) {
                                    R2.W7Cnq5 w7Cnq6 = R2.W7Cnq5.PAY_CTA_CLICK_GETUSERINFO;
                                    p217h2.MY3jR mY3jR8 = this.njNibPNp.launchParams;
                                    if (mY3jR8 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                                        mY3jR8 = null;
                                    }
                                    str = mY3jR8.isFromMT() ? "MT" : "chat";
                                    R2.N1vNRFSd n1vNRFSdUjRx4Hw1 = this.njNibPNp.ujRx4Hw0();
                                    String strELbhX59K = xbU7b.eLbhX59K();
                                    if (strELbhX59K == null) {
                                        strELbhX59K = "N/A";
                                    }
                                    String[] strArr3 = {"compose-mlp", "", "", strELbhX59K};
                                    String[] strArr4 = new String[6];
                                    strArr4[0] = this.njNibPNp.ujRx4Hw0().jAM6dcNA(this.njNibPNp.eeNMl().getMChannel(), null).getFirst();
                                    strArr4[1] = xbU7b.aXYSYCVY();
                                    strArr4[2] = String.valueOf(this.njNibPNp.eeNMl().getIsNewChannel());
                                    strArr4[3] = String.valueOf(this.njNibPNp.gmzPK().yxejkub());
                                    strArr4[4] = str;
                                    p672w2.U080F mChannel2 = this.njNibPNp.eeNMl().getMChannel();
                                    if (mChannel2 != null && (strFIz14cTt2 = mChannel2.fIz14cTt()) != null) {
                                        str2 = strFIz14cTt2;
                                    }
                                    strArr4[5] = str2;
                                    R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw1, "main-chat-screen", w7Cnq6, strArr4, strArr3, null, 16, null);
                                }
                            } else if (Intrinsics.areEqual(mY3jR, com.paytm.android.chat.viewmodels.MY3jR.GU39Hcg.eszJ2B0a)) {
                                this.njNibPNp.nimiGA().showSessionTimeOutAlert(this.njNibPNp, null, null, new NetworkCustomError(), false, false);
                            } else if (mY3jR instanceof com.paytm.android.chat.viewmodels.MY3jR.JQAVH) {
                                com.paytm.android.chat.viewmodels.MY3jR.JQAVH jqavh = (com.paytm.android.chat.viewmodels.MY3jR.JQAVH) mY3jR;
                                this.njNibPNp.eeNMl().j22Ow9vN(this.njNibPNp, jqavh.eszJ2B0a(), jqavh.zDWsfFRp(), this.njNibPNp.yuVF0a(), jqavh.eLbhX59K());
                                R2.W7Cnq5 w7Cnq7 = R2.W7Cnq5.PAY_CTA_CLICK_SUCCESS;
                                p217h2.MY3jR mY3jR9 = this.njNibPNp.launchParams;
                                if (mY3jR9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                                    mY3jR9 = null;
                                }
                                String str3 = mY3jR9.isFromMT() ? "MT" : "Chat";
                                R2.N1vNRFSd n1vNRFSdUjRx4Hw2 = this.njNibPNp.ujRx4Hw0();
                                String strELbhX59K2 = jqavh.eLbhX59K();
                                if (strELbhX59K2 == null) {
                                    strELbhX59K2 = "N/A";
                                }
                                String[] strArr5 = {"compose-mlp", "", "", strELbhX59K2};
                                String[] strArr6 = new String[6];
                                strArr6[0] = this.njNibPNp.ujRx4Hw0().jAM6dcNA(this.njNibPNp.eeNMl().getMChannel(), null).getFirst();
                                strArr6[1] = jqavh.aXYSYCVY();
                                strArr6[2] = String.valueOf(this.njNibPNp.eeNMl().getIsNewChannel());
                                strArr6[3] = String.valueOf(this.njNibPNp.gmzPK().yxejkub());
                                strArr6[4] = str3;
                                p672w2.U080F mChannel3 = this.njNibPNp.eeNMl().getMChannel();
                                if (mChannel3 != null && (strFIz14cTt = mChannel3.fIz14cTt()) != null) {
                                    str2 = strFIz14cTt;
                                }
                                strArr6[5] = str2;
                                R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw2, "main-chat-screen", w7Cnq7, strArr6, strArr5, null, 16, null);
                            } else if (mY3jR instanceof com.paytm.android.chat.viewmodels.MY3jR.HicDZW) {
                                AppUtilKt.zlPyDfl(this.njNibPNp, com.paytm.android.chat.ItX6BnZf.zDWsfFRp(((com.paytm.android.chat.viewmodels.MY3jR.HicDZW) mY3jR).eszJ2B0a(), this.njNibPNp));
                            } else if (mY3jR instanceof com.paytm.android.chat.viewmodels.MY3jR.Bv3FS) {
                                APCChat aPCChat2 = this.njNibPNp;
                                p217h2.MY3jR mY3jR10 = aPCChat2.launchParams;
                                if (mY3jR10 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                                    mY3jR2 = null;
                                } else {
                                    mY3jR2 = mY3jR10;
                                }
                                com.paytm.android.chat.viewmodels.MY3jR.Bv3FS bv3FS = (com.paytm.android.chat.viewmodels.MY3jR.Bv3FS) mY3jR;
                                aPCChat2.launchParams = p217h2.MY3jR.copy$default(mY3jR2, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, null, null, new SubTitleDetails.UpiId(bv3FS.eszJ2B0a().getIdentifier(), new BankingInfo(null, null, null, null, null)), bv3FS.eszJ2B0a(), false, false, null, null, null, false, null, false, -50331649, 3, null);
                                VPCChat vPCChatEeNMl = this.njNibPNp.eeNMl();
                                p217h2.MY3jR mY3jR11 = this.njNibPNp.launchParams;
                                if (mY3jR11 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                                } else {
                                    mY3jR4 = mY3jR11;
                                }
                                vPCChatEeNMl.mC2esWGU(mY3jR4);
                            } else if (mY3jR instanceof com.paytm.android.chat.viewmodels.MY3jR.RFQ3AA8) {
                                com.paytm.android.chat.viewmodels.MY3jR.RFQ3AA8 rfq3aa8 = (com.paytm.android.chat.viewmodels.MY3jR.RFQ3AA8) mY3jR;
                                com.paytm.android.chat.managers.channel.MY3jR.LNd998w lNd998wEszJ2B0a = rfq3aa8.eszJ2B0a();
                                if (lNd998wEszJ2B0a instanceof com.paytm.android.chat.managers.channel.MY3jR.LNd998w.C0966MY3jR) {
                                    this.njNibPNp.nimiGA().yiLiUsMh(this.njNibPNp);
                                } else if (lNd998wEszJ2B0a instanceof com.paytm.android.chat.managers.channel.MY3jR.LNd998w.AAnYcst) {
                                    if (((com.paytm.android.chat.managers.channel.MY3jR.LNd998w.AAnYcst) rfq3aa8.eszJ2B0a()).getTxnDate() != null) {
                                        ((com.paytm.android.chat.managers.channel.MY3jR.LNd998w.AAnYcst) rfq3aa8.eszJ2B0a()).getTxnDate();
                                        this.njNibPNp.nimiGA().osx7Pl0E(this.njNibPNp, "paytmmp://cash_wallet?featuretype=cash_ledger&tab=payment_history&id=" + ((com.paytm.android.chat.managers.channel.MY3jR.LNd998w.AAnYcst) rfq3aa8.eszJ2B0a()).getTxnId() + ":tDate:" + ((com.paytm.android.chat.managers.channel.MY3jR.LNd998w.AAnYcst) rfq3aa8.eszJ2B0a()).getTxnDate() + "&streamSource=" + ((com.paytm.android.chat.managers.channel.MY3jR.LNd998w.AAnYcst) rfq3aa8.eszJ2B0a()).getStreamSource() + "&openSource=" + CJRCommonNetworkCall.VerticalId.CHAT);
                                    } else {
                                        this.njNibPNp.nimiGA().osx7Pl0E(this.njNibPNp, "paytmmp://cash_wallet?featuretype=cash_ledger&tab=payment_history&id=" + ((com.paytm.android.chat.managers.channel.MY3jR.LNd998w.AAnYcst) rfq3aa8.eszJ2B0a()).getTxnId() + "&streamSource=" + ((com.paytm.android.chat.managers.channel.MY3jR.LNd998w.AAnYcst) rfq3aa8.eszJ2B0a()).getStreamSource() + "&openSource=" + CJRCommonNetworkCall.VerticalId.CHAT);
                                    }
                                    this.njNibPNp.finish();
                                }
                            } else if (mY3jR instanceof com.paytm.android.chat.viewmodels.MY3jR.AAnYcst) {
                                com.paytm.android.chat.viewmodels.MY3jR.AAnYcst aAnYcst = (com.paytm.android.chat.viewmodels.MY3jR.AAnYcst) mY3jR;
                                this.njNibPNp.hKDYFgjB(aAnYcst.eszJ2B0a(), aAnYcst.aXYSYCVY());
                            } else if (mY3jR instanceof com.paytm.android.chat.viewmodels.MY3jR.N1vNRFSd) {
                                Intent intent = new Intent();
                                intent.setAction("android.intent.action.SEND");
                                com.paytm.android.chat.viewmodels.MY3jR.N1vNRFSd n1vNRFSd = (com.paytm.android.chat.viewmodels.MY3jR.N1vNRFSd) mY3jR;
                                intent.putExtra("android.intent.extra.TEXT", n1vNRFSd.aXYSYCVY());
                                intent.addFlags(3);
                                if (n1vNRFSd.eszJ2B0a() != null) {
                                    Intrinsics.checkNotNull(intent.putExtra("android.intent.extra.STREAM", n1vNRFSd.eszJ2B0a()));
                                }
                                intent.setType("image/*");
                                this.njNibPNp.startActivity(Intent.createChooser(intent, ""));
                            } else {
                                if (!(mY3jR instanceof com.paytm.android.chat.viewmodels.MY3jR.C1048MY3jR)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                this.njNibPNp.finish();
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(APCChat aPCChat, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = aPCChat;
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
                    kotlinx.coroutines.flow.Qq2TyU2J chatState = this.this$0.eeNMl().getChatState();
                    C0910MY3jR c0910MY3jR = new C0910MY3jR(this.this$0);
                    this.label = 1;
                    if (chatState.collect(c0910MY3jR, this) == coroutine_suspended) {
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

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return APCChat.this.new XbU7b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                APCChat aPCChat = APCChat.this;
                androidx.lifecycle.VI3TfJlk.AAnYcst aAnYcst = androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED;
                MY3jR mY3jR = new MY3jR(aPCChat, null);
                this.label = 1;
                if (androidx.lifecycle.YcaGN.aXYSYCVY(aPCChat, aAnYcst, mY3jR, this) == coroutine_suspended) {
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
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit a3NdtE(APCChat aPCChat, com.paytm.android.chat.data.models.messages.H8UuVVi cta, com.paytm.android.chat.data.models.messages.IMpOqqn data, P2.MY3jR listener, boolean z10) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(listener, "listener");
        aPCChat.qCGxj(cta, data, listener, z10);
        return Unit.INSTANCE;
    }

    private final String aIDER() {
        return (String) this.source.getValue();
    }

    public static final Unit bHQIPFRl(APCChat aPCChat) {
        if (!aPCChat.eeNMl().getShowingInvite() || aPCChat.eeNMl().getIsWalletUser()) {
            aPCChat.mJ8rD82V("Onboarding");
            p672w2.U080F mChannel = aPCChat.eeNMl().getMChannel();
            if (mChannel != null) {
                p217h2.GU39Hcg gU39HcgCeTXybVl = mChannel.ceTXybVl();
                R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = aPCChat.ujRx4Hw0();
                R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.CENTRE_PROFILE_CLICK;
                String strName = mChannel.gGesuy64() ? "" : gU39HcgCeTXybVl.eszJ2B0a().name();
                String strValueOf = String.valueOf(aPCChat.eeNMl().getIsNewChannel());
                String strValueOf2 = String.valueOf(aPCChat.gmzPK().yxejkub());
                p217h2.MY3jR mY3jR = aPCChat.launchParams;
                if (mY3jR == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                    mY3jR = null;
                }
                String str = mY3jR.isFromMT() ? "MT" : "Chat";
                String strFIz14cTt = mChannel.fIz14cTt();
                if (strFIz14cTt == null) {
                    strFIz14cTt = "N/A";
                }
                R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw0, "main-chat-screen", w7Cnq5, new String[]{strName, "", strValueOf, strValueOf2, str, strFIz14cTt}, new String[]{"compose-mlp"}, null, 16, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit catQJwg(APCChat aPCChat) {
        String strName;
        String strFIz14cTt;
        ChatType chatTypeEszJ2B0a;
        p217h2.MY3jR mY3jR = aPCChat.launchParams;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR = null;
        }
        String str = mY3jR.isFromMT() ? "MT" : "Chat";
        R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = aPCChat.ujRx4Hw0();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.SCAN_QR_CTA_CLICK;
        p217h2.GU39Hcg gU39HcgZYD7SXW6 = aPCChat.eeNMl().zYD7SXW6();
        if (gU39HcgZYD7SXW6 == null || (chatTypeEszJ2B0a = gU39HcgZYD7SXW6.eszJ2B0a()) == null || (strName = chatTypeEszJ2B0a.name()) == null) {
            strName = "";
        }
        String strValueOf = String.valueOf(aPCChat.gmzPK().yxejkub());
        p672w2.U080F mChannel = aPCChat.eeNMl().getMChannel();
        if (mChannel == null || (strFIz14cTt = mChannel.fIz14cTt()) == null) {
            strFIz14cTt = "N/A";
        }
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw0, "main-chat-screen", w7Cnq5, new String[]{strName, "Bottombar", strValueOf, str, strFIz14cTt}, new String[]{"compose-mlp"}, null, 16, null);
        aPCChat.nimiGA().osx7Pl0E(aPCChat, aPCChat.njNibPNp().m7KrVcu() + "?utm_source=scan_and_pay&utm_medium=chat_mlp_bottomsheet");
        return Unit.INSTANCE;
    }

    public static final Unit dxmdhl6(APCChat aPCChat, com.paytm.android.chat.data.models.messages.VI3TfJlk it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        aPCChat.pI1P8L2(it2);
        return Unit.INSTANCE;
    }

    public static final Unit eKMa02P(APCChat aPCChat, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        aPCChat.tEbMphw(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit ekiPo(APCChat aPCChat) {
        String splitName;
        Double splitAmount;
        String string;
        com.paytm.android.chat.activity.groups.Q5YIo q5YIo = com.paytm.android.chat.activity.groups.Q5YIo.BOTTOMBAR;
        aPCChat.wfoNLtWI(q5YIo.getTitle());
        p217h2.MY3jR mY3jR = aPCChat.launchParams;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR = null;
        }
        p217h2.ZQB7k splitData = mY3jR.getSplitData();
        String strGA0EO = (splitData == null || (splitAmount = splitData.getSplitAmount()) == null || (string = splitAmount.toString()) == null) ? null : com.paytm.android.chat.Bv3FS.gA0EO(string);
        String strGA0EO2 = (splitData == null || (splitName = splitData.getSplitName()) == null) ? null : com.paytm.android.chat.Bv3FS.gA0EO(splitName);
        APCSplitPaymentActivity.Companion mY3jR2 = APCSplitPaymentActivity.INSTANCE;
        p672w2.U080F mChannel = aPCChat.eeNMl().getMChannel();
        mY3jR2.eszJ2B0a(aPCChat, false, true, mChannel != null ? mChannel.aB0u11() : null, aPCChat.eeNMl().getMChannelUrl(), q5YIo, strGA0EO, strGA0EO2);
        return Unit.INSTANCE;
    }

    public static final Unit fNlKEW8(APCChat aPCChat) {
        aPCChat.rTaR0();
        return Unit.INSTANCE;
    }

    public static final androidx.lifecycle.KpPYc30.RFQ3AA8 h0P4LE(APCChat aPCChat) {
        return aPCChat.fdmP9GD();
    }

    public static final Unit h8vFiYqL(APCChat aPCChat) {
        String strName;
        p701x2.LNd998w lNd998wOG3PNj;
        aPCChat.mJ8rD82V("Header click");
        p672w2.U080F mChannel = aPCChat.eeNMl().getMChannel();
        if (mChannel != null) {
            p217h2.GU39Hcg gU39HcgCeTXybVl = mChannel.ceTXybVl();
            p672w2.U080F mChannel2 = aPCChat.eeNMl().getMChannel();
            String strELbhX59K = null;
            if (mChannel2 != null && (lNd998wOG3PNj = mChannel2.oG3PNj()) != null) {
                strELbhX59K = x2.AAnYcst.MY3jR.eLbhX59K(lNd998wOG3PNj, null, 1, null);
            }
            if (strELbhX59K != null) {
                R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = aPCChat.ujRx4Hw0();
                R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.HEADER_CLICK;
                strName = mChannel.gGesuy64() ? "" : gU39HcgCeTXybVl.eszJ2B0a().name();
                String strFIz14cTt = mChannel.fIz14cTt();
                R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw0, "user-profile-screen", w7Cnq5, new String[]{strName, "true", strFIz14cTt != null ? strFIz14cTt : "N/A"}, new String[]{"compose-mlp"}, null, 16, null);
            } else {
                R2.N1vNRFSd n1vNRFSdUjRx4Hw1 = aPCChat.ujRx4Hw0();
                R2.W7Cnq5 w7Cnq6 = R2.W7Cnq5.HEADER_CLICK;
                strName = mChannel.gGesuy64() ? "" : gU39HcgCeTXybVl.eszJ2B0a().name();
                String strFIz14cTt2 = mChannel.fIz14cTt();
                R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw1, "user-profile-screen", w7Cnq6, new String[]{strName, SDKConstants.FALSE, strFIz14cTt2 != null ? strFIz14cTt2 : "N/A"}, new String[]{"compose-mlp"}, null, 16, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit hbAvDA5(APCChat aPCChat, boolean z10, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(menuItem, "menuItem");
        p217h2.MY3jR mY3jR = null;
        String str = (String) R2.N1vNRFSd.rtsRj(aPCChat.ujRx4Hw0(), aPCChat.eeNMl().getMChannel(), null, 2, null).getSecond();
        if (str == null) {
            str = "";
        }
        if (z10) {
            aPCChat.mr1fTNK(menuItem.getItems(), str);
        } else {
            p217h2.MY3jR mY3jR2 = aPCChat.launchParams;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            } else {
                mY3jR = mY3jR2;
            }
            String str2 = mY3jR.isFromDeeplink() ? "deeplink" : "Channel Listing";
            aPCChat.nimiGA().osx7Pl0E(aPCChat, menuItem.getDeeplink());
            R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = aPCChat.ujRx4Hw0();
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.BOTTOM_BAR_CLICK;
            String title = menuItem.getTitle();
            R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw0, "main-chat-screen", w7Cnq5, new String[]{str2, title != null ? title : "", str}, new String[]{"compose-mlp"}, null, 16, null);
        }
        return Unit.INSTANCE;
    }

    public static final void hmKWj3(APCChat aPCChat, MediaPlayer mediaPlayer) {
        com.paytm.android.chat.services.MY3jR mY3jR = aPCChat.audioPlayerManager;
        if (mY3jR != null) {
            mY3jR.release();
        }
    }

    private final void jMuFaJ() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new XbU7b(null), 3, null);
    }

    public static final Unit jm5yZfKh(APCChat aPCChat, p643v2.AAnYcst payDetails, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(payDetails, "payDetails");
        aPCChat.zHXKq7(payDetails.osx7Pl0E(), str, str2);
        if (str3 != null && !StringsKt.isBlank(str3)) {
            aPCChat.nimiGA().osx7Pl0E(aPCChat, str3);
        }
        return Unit.INSTANCE;
    }

    public static final Unit jpIDt(APCChat aPCChat, Y2.VI3TfJlk payState) {
        p643v2.AAnYcst aAnYcst;
        Intrinsics.checkNotNullParameter(payState, "payState");
        if (payState instanceof Y2.VI3TfJlk.MY3jR) {
            Y2.VI3TfJlk.MY3jR mY3jR = (Y2.VI3TfJlk.MY3jR) payState;
            aAnYcst = new p643v2.AAnYcst(aPCChat.eeNMl().mMP995(), mY3jR.eLbhX59K(), null, null, null, null, null, null, false, mY3jR.zDWsfFRp(), false, 1532, null);
        } else if (payState instanceof Y2.VI3TfJlk.AAnYcst) {
            Y2.VI3TfJlk.AAnYcst aAnYcst2 = (Y2.VI3TfJlk.AAnYcst) payState;
            aAnYcst = new p643v2.AAnYcst(aAnYcst2.aXYSYCVY(), aAnYcst2.eLbhX59K(), null, null, null, null, null, null, false, aAnYcst2.zDWsfFRp(), false, 1532, null);
        } else if (payState instanceof Y2.VI3TfJlk.RFQ3AA8) {
            Y2.VI3TfJlk.RFQ3AA8 rfq3aa8 = (Y2.VI3TfJlk.RFQ3AA8) payState;
            aAnYcst = new p643v2.AAnYcst(rfq3aa8.aXYSYCVY(), rfq3aa8.zDWsfFRp(), null, rfq3aa8.eLbhX59K(), rfq3aa8.osx7Pl0E(), null, null, rfq3aa8.dUI84(), false, rfq3aa8.ivfTYNl(), false, 1380, null);
        } else if (payState instanceof Y2.VI3TfJlk.LNd998w) {
            Y2.VI3TfJlk.LNd998w lNd998w = (Y2.VI3TfJlk.LNd998w) payState;
            aPCChat.zHXKq7(lNd998w.aXYSYCVY(), null, null);
            aAnYcst = new p643v2.AAnYcst(lNd998w.aXYSYCVY(), lNd998w.ivfTYNl(), lNd998w.osx7Pl0E(), lNd998w.eLbhX59K(), lNd998w.zDWsfFRp(), null, null, null, false, null, false, 992, null);
        } else if (payState instanceof Y2.VI3TfJlk.XbU7b) {
            Y2.VI3TfJlk.XbU7b xbU7b = (Y2.VI3TfJlk.XbU7b) payState;
            aAnYcst = new p643v2.AAnYcst(xbU7b.aXYSYCVY(), xbU7b.ivfTYNl(), xbU7b.dUI84(), xbU7b.eLbhX59K(), xbU7b.osx7Pl0E(), xbU7b.oZ7qYn(), xbU7b.zDWsfFRp(), null, false, null, false, 896, null);
        } else {
            if (!(payState instanceof Y2.VI3TfJlk.N1vNRFSd) && !(payState instanceof Y2.VI3TfJlk.W7Cnq5)) {
                throw new NoWhenBranchMatchedException();
            }
            aAnYcst = new p643v2.AAnYcst(payState.aXYSYCVY(), payState.eszJ2B0a(), null, null, null, null, null, null, false, null, false, 2044, null);
        }
        if (aAnYcst.aXYSYCVY().eszJ2B0a()) {
            aPCChat.ag50RLn1(aAnYcst.osx7Pl0E(), aPCChat.eeNMl().getIsWalletUser(), aAnYcst.rjljd6i());
        }
        if (aAnYcst.qLLw0g()) {
            aPCChat.zHXKq7("Pay Again", null, null);
        }
        aPCChat.aDOYv(aAnYcst, aAnYcst.aXYSYCVY().aXYSYCVY());
        return Unit.INSTANCE;
    }

    public static final Unit k1LND7E1(APCChat aPCChat, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        aPCChat.gqSXcI(it2);
        return Unit.INSTANCE;
    }

    public static final Unit kizXFy(APCChat aPCChat) {
        aPCChat.aI4k8("chat_mlp_bottombar");
        return Unit.INSTANCE;
    }

    public static final AudioManager l67YuttP(APCChat aPCChat) {
        Object systemService = aPCChat.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return (AudioManager) systemService;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    public static final Unit lF33E(APCChat aPCChat, C2.W7Cnq5 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        boolean zAreEqual = Intrinsics.areEqual(data.rjljd6i(), Boolean.TRUE);
        String strAXYSYCVY = data.aXYSYCVY();
        if (zAreEqual && strAXYSYCVY != null && !StringsKt.isBlank(strAXYSYCVY)) {
            if (aPCChat.eeNMl().utI2b6()) {
                aPCChat.nimiGA().jNLC3lHE(aPCChat, strAXYSYCVY, data.zDWsfFRp(), data.oZ7qYn());
            } else {
                long jEszJ2B0a = data.eszJ2B0a();
                Integer duration = aPCChat.njNibPNp().eTQUrp().getDuration();
                if (aPCChat.bglEEIR(jEszJ2B0a, duration != null ? duration.intValue() : 0)) {
                    VPCChat vPCChatEeNMl = aPCChat.eeNMl();
                    String string = aPCChat.getString(com.paytm.android.chat.LksRT6.chat_warning_msg_on_old_transfer_card_click);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    vPCChatEeNMl.csdTuPIG(string, com.paytm.android.chat.utils.UjGBKKw.WARNING);
                } else {
                    aPCChat.nimiGA().jNLC3lHE(aPCChat, strAXYSYCVY, data.zDWsfFRp(), data.oZ7qYn());
                }
            }
        }
        aPCChat.iQdQxA(aPCChat.nixfT0(data.ivfTYNl()), zAreEqual, data.eLbhX59K(), AppUtilKt.mTWLV(data.eszJ2B0a()), data.dUI84());
        return Unit.INSTANCE;
    }

    public static final Unit loUCr(APCChat aPCChat, View it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        aPCChat.hTBFqFPh(it2);
        return Unit.INSTANCE;
    }

    public static final Unit mCGnzV2j(StringBuilder sb2) {
        Ac.HicDZW.zDWsfFRp(new Exception(sb2.toString()));
        return Unit.INSTANCE;
    }

    public static final Unit mEx3H(APCChat aPCChat, String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        aPCChat.nimiGA().osx7Pl0E(aPCChat, deepLink);
        return Unit.INSTANCE;
    }

    public static final Unit mOqPmzTu(APCChat aPCChat, String url, String requestId, com.paytm.android.chat.services.HicDZW listener) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        aPCChat.ot8ywK(url, requestId, listener);
        return Unit.INSTANCE;
    }

    public static final void nXpFZpm(APCChat aPCChat, MediaPlayer mediaPlayer) {
        com.paytm.android.chat.services.MY3jR mY3jR = aPCChat.audioPlayerManager;
        if (mY3jR != null) {
            mY3jR.aXYSYCVY();
        }
    }

    public static final Unit nZA6mbkU(APCChat aPCChat, String url, String type, String messageId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        aPCChat.oUtADv(url, type, messageId);
        return Unit.INSTANCE;
    }

    public static final Unit ncaY0ovd(APCChat aPCChat) {
        aPCChat.k3ZBqHt3("chat_mlp_bottombar");
        return Unit.INSTANCE;
    }

    public static final Unit ngYtJ1cC(APCChat aPCChat) {
        aPCChat.zLvhw();
        return Unit.INSTANCE;
    }

    public static final Unit oBgel(APCChat aPCChat, String deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        if (!StringsKt.isBlank(deepLink)) {
            aPCChat.nimiGA().osx7Pl0E(aPCChat, deepLink);
        }
        return Unit.INSTANCE;
    }

    public static final Unit oXeC8(APCChat aPCChat) {
        aPCChat.qxaeMne0();
        return Unit.INSTANCE;
    }

    public static final Unit oXxpXY(APCChat aPCChat, Y2.IMpOqqn iMpOqqn) {
        if (iMpOqqn != null) {
            aPCChat.eeNMl().ioVdxLDA(iMpOqqn.zDWsfFRp(), iMpOqqn.eszJ2B0a());
            aPCChat.xUx1Ru().eImdmIyv(aPCChat, aPCChat.eeNMl().dNE3s(iMpOqqn.eLbhX59K()));
        }
        return Unit.INSTANCE;
    }

    private final void odQfI1(boolean isDarkMode) {
        androidx.core.view.ZIAa4n.aXYSYCVY(getWindow(), getWindow().getDecorView()).ivfTYNl(!isDarkMode);
        getWindow().setStatusBarColor(com.paytm.android.chat.Bv3FS.z3luKc(this, Kc.AAnYcst.surface4));
    }

    public static final String pkC1aPfm(APCChat aPCChat) {
        return aPCChat.getIntent().getStringExtra("source");
    }

    public static final Unit qH1ZRC(APCChat aPCChat, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        aPCChat.l9JoL(it2);
        return Unit.INSTANCE;
    }

    public static final Unit qg4zObi(APCChat aPCChat, p643v2.AAnYcst splitDetails) {
        Intrinsics.checkNotNullParameter(splitDetails, "splitDetails");
        String strOsx7Pl0E = splitDetails.osx7Pl0E();
        String strEszJ2B0a = splitDetails.eszJ2B0a();
        if (strEszJ2B0a == null) {
            strEszJ2B0a = "";
        }
        aPCChat.awwDYus(strOsx7Pl0E, strEszJ2B0a);
        return Unit.INSTANCE;
    }

    public static final Unit rezJjFJo(APCChat aPCChat, com.paytm.android.chat.data.models.messages.HicDZW splitMessage) {
        Intrinsics.checkNotNullParameter(splitMessage, "splitMessage");
        aPCChat.m4NIP(splitMessage);
        return Unit.INSTANCE;
    }

    public static final Unit rnrPz2FW(APCChat aPCChat, com.paytm.android.chat.data.models.messages.W7Cnq5.MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        aPCChat.r3XKhbvb(it2);
        return Unit.INSTANCE;
    }

    public static final Unit tGEOvI2(APCChat aPCChat, String splitId) {
        Intrinsics.checkNotNullParameter(splitId, "splitId");
        if (!aPCChat.isFinishing() && !aPCChat.isDestroyed()) {
            aPCChat.uQYm2Wum(splitId);
        }
        return Unit.INSTANCE;
    }

    public static final Unit ut8kMkOs(APCChat aPCChat, String deeplink, com.paytm.android.chat.ui.components.message.ECK8f event) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(event, "event");
        aPCChat.o5jRF(deeplink, event);
        return Unit.INSTANCE;
    }

    public static final Unit wPmIc(APCChat aPCChat, com.paytm.android.chat.data.models.messages.W7Cnq5.U080F message) {
        Intrinsics.checkNotNullParameter(message, "message");
        aPCChat.xpUQKT(message);
        return Unit.INSTANCE;
    }

    public static final boolean yCg4C59z(APCChat aPCChat, MediaPlayer mediaPlayer, int i10, int i11) {
        com.paytm.android.chat.services.MY3jR mY3jR = aPCChat.audioPlayerManager;
        if (mY3jR == null) {
            return true;
        }
        mY3jR.release();
        return true;
    }

    public static final Unit yfybksym(APCChat aPCChat, androidx.compose.ui.layout.Jg4Z0Io9 coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        aPCChat.yx4qN1St(coordinates);
        return Unit.INSTANCE;
    }

    public static final Pc.LNd998w yhHcx(APCChat aPCChat) {
        return new Pc.LNd998w(aPCChat.popupClickListener);
    }

    public static final Unit yhZm6(APCChat aPCChat, C2.LNd998w errorData, String senderNote) {
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        Intrinsics.checkNotNullParameter(senderNote, "senderNote");
        aPCChat.nimiGA().osx7Pl0E(aPCChat, errorData.aXYSYCVY());
        aPCChat.zHXKq7(errorData.eszJ2B0a(), senderNote, errorData.eLbhX59K());
        return Unit.INSTANCE;
    }

    public static final Unit ymaVJO(APCChat aPCChat, boolean z10, boolean z11, ComposeList bottomBarMenuItems) {
        Intrinsics.checkNotNullParameter(bottomBarMenuItems, "bottomBarMenuItems");
        aPCChat.vxViW(z11, bottomBarMenuItems);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MPCChatSourceTracker yuVF0a() {
        String strGmzPK = eeNMl().gmzPK();
        p217h2.MY3jR mY3jR = this.launchParams;
        p217h2.MY3jR mY3jR2 = null;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR = null;
        }
        MPCChatSourceTracker source = mY3jR.getSource();
        if (source != null) {
            Map mutableMap = MapsKt.toMutableMap(source.getAnLabels());
            mutableMap.put("event_category", strGmzPK);
            Unit unit = Unit.INSTANCE;
            MPCChatSourceTracker mPCChatSourceTrackerCopy$default = MPCChatSourceTracker.copy$default(source, null, null, mutableMap, null, 11, null);
            if (mPCChatSourceTrackerCopy$default != null) {
                return mPCChatSourceTrackerCopy$default;
            }
        }
        p217h2.MY3jR mY3jR3 = this.launchParams;
        if (mY3jR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
        } else {
            mY3jR2 = mY3jR3;
        }
        String dlSource = mY3jR2.getDlSource();
        if (dlSource == null) {
            dlSource = "msgListScreen";
        }
        return new MPCChatSourceTracker(dlSource, CJRCommonNetworkCall.VerticalId.CHAT, MapsKt.mapOf(TuplesKt.to("event_category", strGmzPK)), null, 8, null);
    }

    public static final Unit zECWbFJ(APCChat aPCChat, String contactDetail) {
        Intrinsics.checkNotNullParameter(contactDetail, "contactDetail");
        if (!aPCChat.isFinishing() && !aPCChat.isDestroyed()) {
            Intent intent = new Intent(aPCChat, (Class<?>) SendOrAddContactsActivity.class);
            intent.putExtra("IS_ADD", true);
            intent.putExtra("SELECTED_CONTACTS", contactDetail);
            aPCChat.startActivity(intent);
        }
        return Unit.INSTANCE;
    }

    public static final Unit zQo6G(APCChat aPCChat, Y2.RkdvoZ rkdvoZ) {
        if (rkdvoZ != null) {
            aPCChat.eeNMl().ioVdxLDA(rkdvoZ.eLbhX59K(), rkdvoZ.eszJ2B0a());
            String strZDWsfFRp = rkdvoZ.zDWsfFRp();
            String strZDWsfFRp2 = rkdvoZ.zDWsfFRp();
            if (strZDWsfFRp2 == null || StringsKt.isBlank(strZDWsfFRp2)) {
                aPCChat.nimiGA().osx7Pl0E(aPCChat, "paytmmp://referral?tag=referral_all&flow=invite");
            } else {
                aPCChat.nimiGA().osx7Pl0E(aPCChat, "paytmmp://referral?tag=referral_all&flow=invite&contact=" + strZDWsfFRp);
            }
        }
        return Unit.INSTANCE;
    }

    public final void aDAs2Wj(String url) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
        } catch (Exception unused) {
        }
    }

    public final void aDOYv(p643v2.AAnYcst payDetails, boolean isFromShellUI) {
        if (!isFromShellUI) {
            gVPJ4(payDetails.osx7Pl0E(), payDetails.zDWsfFRp(), payDetails.ivfTYNl(), payDetails.eszJ2B0a(), payDetails.eLbhX59K(), payDetails.oZ7qYn(), payDetails.dUI84(), payDetails.zPJpxWz(), payDetails.rjljd6i());
            return;
        }
        p217h2.MY3jR mY3jR = this.launchParams;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR = null;
        }
        ChatPayeeUser receiver = mY3jR.getReceiver();
        MobileNumberChatPayeeUser mobileNumberChatPayeeUser = receiver instanceof MobileNumberChatPayeeUser ? (MobileNumberChatPayeeUser) receiver : null;
        if (mobileNumberChatPayeeUser == null) {
            p217h2.MY3jR mY3jR2 = this.launchParams;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                mY3jR2 = null;
            }
            String phoneNumber = mY3jR2.getPhoneNumber();
            p217h2.MY3jR mY3jR3 = this.launchParams;
            if (mY3jR3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                mY3jR3 = null;
            }
            String phoneName = mY3jR3.getPhoneName();
            mobileNumberChatPayeeUser = phoneNumber != null ? new MobileNumberChatPayeeUser(phoneNumber, phoneName, phoneName, null) : null;
        }
        if (mobileNumberChatPayeeUser != null) {
            String displayName = mobileNumberChatPayeeUser.getDisplayName();
            if (displayName == null && (displayName = mobileNumberChatPayeeUser.getName()) == null) {
                displayName = mobileNumberChatPayeeUser.getIdentifier();
            }
            bdisc7a(mobileNumberChatPayeeUser, displayName, payDetails);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void aI4k8(String source) {
        String strFIz14cTt;
        String strNhkrxQ = eeNMl().nhkrxQ();
        if (strNhkrxQ == null || StringsKt.isBlank(strNhkrxQ)) {
            return;
        }
        nimiGA().osx7Pl0E(this, strNhkrxQ);
        R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = ujRx4Hw0();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.CHAT_SELF_TRANSFER_CTA_CLICK;
        String[] strArr = {"compose-mlp"};
        String[] strArr2 = new String[5];
        p217h2.MY3jR mY3jR = null;
        strArr2[0] = R2.N1vNRFSd.rtsRj(ujRx4Hw0(), eeNMl().getMChannel(), null, 2, null).getFirst();
        strArr2[1] = source;
        strArr2[2] = String.valueOf(gmzPK().yxejkub());
        p217h2.MY3jR mY3jR2 = this.launchParams;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
        } else {
            mY3jR = mY3jR2;
        }
        strArr2[3] = mY3jR.isFromMT() ? "MT" : "Chat";
        p672w2.U080F mChannel = eeNMl().getMChannel();
        if (mChannel == null || (strFIz14cTt = mChannel.fIz14cTt()) == null) {
            strFIz14cTt = "N/A";
        }
        strArr2[4] = strFIz14cTt;
        n1vNRFSdUjRx4Hw0.zPJpxWz("main-chat-screen", w7Cnq5, strArr2, strArr, "main-chat-screen");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ag50RLn1(String source, boolean isWalletUser, String textOnCta) {
        String strFIz14cTt;
        R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = ujRx4Hw0();
        R2.W7Cnq5 w7Cnq5 = isWalletUser ? R2.W7Cnq5.WALLET_USER_PAY_CTA_CLICK : R2.W7Cnq5.ONBOARDING_PAY_CTA_CLICK_SUCCESS;
        String str = "N/A";
        if (textOnCta == null) {
            textOnCta = "N/A";
        }
        String[] strArr = {"compose-mlp", "", "", textOnCta};
        String[] strArr2 = new String[6];
        p217h2.MY3jR mY3jR = null;
        strArr2[0] = ujRx4Hw0().jAM6dcNA(eeNMl().getMChannel(), null).getFirst();
        strArr2[1] = source;
        strArr2[2] = String.valueOf(eeNMl().getIsNewChannel());
        strArr2[3] = String.valueOf(gmzPK().yxejkub());
        p217h2.MY3jR mY3jR2 = this.launchParams;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
        } else {
            mY3jR = mY3jR2;
        }
        strArr2[4] = mY3jR.isFromMT() ? "MT" : "Chat";
        p672w2.U080F mChannel = eeNMl().getMChannel();
        if (mChannel != null && (strFIz14cTt = mChannel.fIz14cTt()) != null) {
            str = strFIz14cTt;
        }
        strArr2[5] = str;
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw0, "main-chat-screen", w7Cnq5, strArr2, strArr, null, 16, null);
    }

    public final void awwDYus(String source, String amount) {
        zHXKq7("Split Payment", null, null);
        wfoNLtWI(com.paytm.android.chat.activity.groups.Q5YIo.PAYMENT_CARD.getTitle());
        hYBrF(this, amount, source);
    }

    public final com.paytm.android.chat.utils.notification.RFQ3AA8 b2Rm3GCi() {
        com.paytm.android.chat.utils.notification.RFQ3AA8 rfq3aa8 = this.notificationManager;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationManager");
        return null;
    }

    public final Pc.LNd998w bbm3Ae8Q() {
        return (Pc.LNd998w) this.overflowMenuAdapter.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void bdisc7a(ChatPayeeUser receiver, String displayName, p643v2.AAnYcst payDetails) {
        String strFIz14cTt;
        T2.MY3jR.eszJ2B0a.sMxPLer();
        MTSDKTransferDetail mTSDKTransferDetail = new MTSDKTransferDetail(3, null, receiver.getIdentifier(), null, null, null, null, null, null, null, 1018, null);
        String str = displayName == null ? "" : displayName;
        String displayPicture = receiver.getDisplayPicture();
        p217h2.MY3jR mY3jR = this.launchParams;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR = null;
        }
        IJRDataModel paymentOption = mY3jR.getPaymentOption();
        p217h2.MY3jR mY3jR2 = this.launchParams;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR2 = null;
        }
        MTSDKReceiverDetail mTSDKReceiverDetail = new MTSDKReceiverDetail(mTSDKTransferDetail, null, str, displayPicture, null, null, null, null, paymentOption, null, null, Boolean.valueOf(mY3jR2.isVpaEntered()), 1776, null);
        p217h2.MY3jR mY3jR3 = this.launchParams;
        if (mY3jR3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR3 = null;
        }
        mY3jR3.isVpaEntered();
        VPCChat.n9X1Hwmn(eeNMl(), this, payDetails.zDWsfFRp(), mTSDKReceiverDetail, yuVF0a(), null, 16, null);
        String strOsx7Pl0E = payDetails.osx7Pl0E();
        eeNMl().jHUNSAOY(strOsx7Pl0E);
        p217h2.MY3jR mY3jR4 = this.launchParams;
        if (mY3jR4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR4 = null;
        }
        String str2 = mY3jR4.isFromMT() ? "MT" : "Chat";
        R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = ujRx4Hw0();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.PAY_CTA_CLICK_SUCCESS;
        String[] strArr = {"compose-mlp"};
        String[] strArr2 = new String[6];
        strArr2[0] = ujRx4Hw0().jAM6dcNA(eeNMl().getMChannel(), null).getFirst();
        strArr2[1] = strOsx7Pl0E;
        strArr2[2] = String.valueOf(eeNMl().getIsNewChannel());
        strArr2[3] = String.valueOf(gmzPK().yxejkub());
        strArr2[4] = str2;
        p672w2.U080F mChannel = eeNMl().getMChannel();
        if (mChannel == null || (strFIz14cTt = mChannel.fIz14cTt()) == null) {
            strFIz14cTt = "N/A";
        }
        strArr2[5] = strFIz14cTt;
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw0, "main-chat-screen", w7Cnq5, strArr2, strArr, null, 16, null);
    }

    public final boolean bglEEIR(long createdAt, int configDurationInMonths) {
        return createdAt < com.paytm.android.chat.utils.NUIvmoc.qLLw0g(configDurationInMonths);
    }

    public final void bnJzqfq(MPCChatChannel chatChannel) {
        nimiGA().ydGaB1bU(this, chatChannel, "chat_channel_tooltip");
        R2.N1vNRFSd.q1ORKN(ujRx4Hw0(), "main-chat-screen", R2.W7Cnq5.CHAT_REMINDER_CTA_CLICK, "/mt_main_chat_screen", chatChannel.customType, null, null, null, null, null, null, null, null, 4080, null);
    }

    public final void dtqdTx(com.paytm.android.chat.data.models.messages.VI3TfJlk fileMsgDataModel) {
        Object systemService = getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
        DownloadManager downloadManager = systemService instanceof DownloadManager ? (DownloadManager) systemService : null;
        if (downloadManager != null) {
            eeNMl().vzUOf(downloadManager, CollectionsKt.listOf(fileMsgDataModel), true);
        }
    }

    public final com.paytm.android.chat.usecase.prefetch.MY3jR eLTtT() {
        com.paytm.android.chat.usecase.prefetch.MY3jR mY3jR = this.channelAndMessagePrefetchUseCase;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("channelAndMessagePrefetchUseCase");
        return null;
    }

    public VPCChat eeNMl() {
        return (VPCChat) this.viewModel.getValue();
    }

    public final AudioManager egPsQi() {
        return (AudioManager) this.audioManager.getValue();
    }

    public final void fHcjTPEy(String source, String payClickId, String payeeId, String amount, String note, String splitId, String splitDescription, Boolean isCommentEditable, String textOnCtaForPulse) {
        final StringBuilder sb2 = new StringBuilder("type=ChatPay");
        sb2.append(" source=" + source);
        T2.MY3jR.eszJ2B0a.sMxPLer();
        eeNMl().jHUNSAOY(source);
        if (com.paytm.android.chat.utils.JmXmcSi.eszJ2B0a()) {
            p672w2.U080F mChannel = eeNMl().getMChannel();
            if (mChannel != null) {
                if (splitId != null) {
                    note = com.paytm.android.chat.utils.Bv3FS.eszJ2B0a(splitId, splitDescription);
                } else if (note == null) {
                    note = "";
                }
                if (splitId != null && !StringsKt.isBlank(splitId)) {
                    gPR8wSDL().uTIfLNK0(splitId, mChannel.myMyVU(), payClickId);
                }
                eeNMl().e6J7pX(source, payClickId, payeeId, amount, note, mChannel, isCommentEditable, textOnCtaForPulse);
                Unit unit = Unit.INSTANCE;
                return;
            }
            sb2.append(" reason=Channel");
        } else {
            sb2.append(" reason=MultiClick");
        }
        AppUtilKt.kOOHmYh("logException error", new Function0() { // from class: com.paytm.android.chat.activity.EY5bX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return APCChat.mCGnzV2j(sb2);
            }
        });
    }

    public final void fXhhr6w(String imgUrl, String messageId) {
        APCFullScreenSharedFilesActivity.Companion mY3jR = APCFullScreenSharedFilesActivity.INSTANCE;
        String mChannelUrl = eeNMl().getMChannelUrl();
        if (mChannelUrl == null) {
            mChannelUrl = "";
        }
        mY3jR.eszJ2B0a(this, messageId, mChannelUrl);
    }

    public final S2.MY3jR gPR8wSDL() {
        S2.MY3jR mY3jR = this.sessionManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionManager");
        return null;
    }

    public final void gQPRgpV() {
        try {
            RecyclerView recyclerView = this.overflowRecyclerView;
            if (recyclerView != null) {
                int childCount = recyclerView.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = recyclerView.getChildAt(i10);
                    Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                    ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                    if (viewGroup != null && viewGroup.getChildCount() >= 1) {
                        View viewEszJ2B0a = androidx.core.view.D4KLUvX.eszJ2B0a(viewGroup, 1);
                        if (viewEszJ2B0a instanceof TextView) {
                            Q2.RFQ3AA8.MY3jR.aXYSYCVY(ii763sXT(), childAt, ((TextView) viewEszJ2B0a).getText().toString(), true, null, 8, null);
                        }
                    }
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void gVPJ4(String source, String payClickId, String payeeId, String amount, String note, String splitId, String splitDescription, boolean isCommentEditable, String textOnCtaForPulse) {
        String str;
        if (gmzPK().rJCQt16()) {
            str = textOnCtaForPulse;
            fHcjTPEy(source, payClickId, payeeId, amount, note, splitId, splitDescription, Boolean.valueOf(isCommentEditable), str);
        } else {
            com.paytm.android.chat.utils.UvR31Td.zDWsfFRp(getString(com.paytm.android.chat.LksRT6.chat_no_internet_try_again), 3000);
            str = textOnCtaForPulse;
        }
        s6YWl(source, str);
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public com.paytm.android.chat.managers.syncing.MY3jR gmzPK() {
        com.paytm.android.chat.managers.syncing.MY3jR mY3jR = this.syncManager;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("syncManager");
        return null;
    }

    public final void gqSXcI(String data) {
        Intent intent = new Intent(this, (Class<?>) SendOrAddContactsActivity.class);
        intent.putExtra("IS_ADD", true);
        intent.putExtra("SELECTED_CONTACTS", data);
        startActivity(intent);
    }

    public final void hKDYFgjB(p672w2.U080F channel, ChatLaunchOption launchOption) {
        String strFIz14cTt;
        String str = "Chat Invoked";
        if (launchOption != null) {
            p217h2.MY3jR mY3jR = this.launchParams;
            p217h2.MY3jR mY3jR2 = null;
            if (mY3jR == null) {
                Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                mY3jR = null;
            }
            if (mY3jR.getLaunchOption() instanceof ChatLaunchOption.LaunchChatWithMessage) {
                p217h2.MY3jR mY3jR3 = this.launchParams;
                if (mY3jR3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                } else {
                    mY3jR2 = mY3jR3;
                }
                ChatLaunchOption launchOption2 = mY3jR2.getLaunchOption();
                Intrinsics.checkNotNull(launchOption2, "null cannot be cast to non-null type net.one97.paytm.common.entity.chat.ChatLaunchOption.LaunchChatWithMessage");
                if (((ChatLaunchOption.LaunchChatWithMessage) launchOption2).getMessage().length() > 0) {
                    str = "Chat Invoked with Message";
                }
            }
        }
        R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = ujRx4Hw0();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.TRANSITION_FROM_MT_TO_CHAT_POST_TXN;
        String[] strArr = {"compose-mlp"};
        String strName = channel.ceTXybVl().eszJ2B0a().name();
        String strValueOf = String.valueOf(eeNMl().getIsNewChannel());
        String strValueOf2 = String.valueOf(gmzPK().yxejkub());
        p672w2.U080F mChannel = eeNMl().getMChannel();
        if (mChannel == null || (strFIz14cTt = mChannel.fIz14cTt()) == null) {
            strFIz14cTt = "N/A";
        }
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw0, "main-chat-screen", w7Cnq5, new String[]{strName, strValueOf, strValueOf2, str, strFIz14cTt}, strArr, null, 16, null);
    }

    public final void hTBFqFPh(View view) {
        uwVTjyq();
        PaytmOverflowMenu paytmOverflowMenu = this.paytmOverflowMenu;
        if (paytmOverflowMenu != null) {
            paytmOverflowMenu.eImdmIyv(view);
        }
        gQPRgpV();
        R2.N1vNRFSd.q1ORKN(ujRx4Hw0(), "main-chat-screen", R2.W7Cnq5.KEBAB_MENU_CLICK, "ChatChannel", "compose-mlp", null, null, null, null, null, null, null, null, 4080, null);
    }

    public final void hYBrF(Context context, String amount, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(source, "source");
        String createSplitUrl = njNibPNp().qLLw0g().getCreateSplitUrl();
        if (createSplitUrl == null) {
            return;
        }
        String string = Uri.parse(createSplitUrl).buildUpon().appendQueryParameter("amount", amount).appendQueryParameter("source", source).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        qi41xwp(context, string);
    }

    public final void hjl7J(String fileUrl) {
        try {
            if (StringsKt.endsWith$default(fileUrl, "apk", false, 2, (Object) null)) {
                com.paytm.android.chat.utils.UvR31Td.eLbhX59K(getString(com.paytm.android.chat.LksRT6.chat_not_open_type_file));
                return;
            }
            if (com.paytm.android.chat.Bv3FS.eszJ2B0a(this)) {
                Uri uri = Uri.parse(fileUrl);
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.addFlags(1);
                intent.setDataAndType(uri, com.paytm.android.chat.utils.XR9Xco.aXYSYCVY(this, uri));
                startActivity(intent);
            }
        } catch (Exception unused) {
            com.paytm.android.chat.utils.UvR31Td.eLbhX59K(getString(com.paytm.android.chat.LksRT6.chat_module_open_file_error));
        }
    }

    public final void iQdQxA(String paymentStatus, boolean isTappable, String description, String chatAge, CPCSyncState syncState) {
        String strFIz14cTt;
        if (eeNMl().zYD7SXW6() != null) {
            String str = syncState == CPCSyncState.SYNCED ? "online card" : "offline card";
            R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = ujRx4Hw0();
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.PAYMENT_MESSAGE_CLICKED;
            String strValueOf = String.valueOf(!(description == null || StringsKt.isBlank(description)));
            String strValueOf2 = String.valueOf(gmzPK().yxejkub());
            p672w2.U080F mChannel = eeNMl().getMChannel();
            if (mChannel == null || (strFIz14cTt = mChannel.fIz14cTt()) == null) {
                strFIz14cTt = "N/A";
            }
            R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw0, "main-chat-screen", w7Cnq5, new String[]{chatAge, paymentStatus, strValueOf, strValueOf2, strFIz14cTt, String.valueOf(isTappable)}, new String[]{"compose-mlp", str}, null, 16, null);
        }
    }

    public final Q2.RFQ3AA8 ii763sXT() {
        Q2.RFQ3AA8 rfq3aa8 = this.accessibilityManager;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    @Override // com.paytm.android.chat.base.APCComposeBaseActivity
    public boolean jjhZYMmG() {
        return true;
    }

    public final void k3ZBqHt3(String source) {
        String strFdmP9GD = eeNMl().fdmP9GD();
        if (strFdmP9GD != null && !StringsKt.isBlank(strFdmP9GD)) {
            nimiGA().osx7Pl0E(this, strFdmP9GD);
        }
        ydWkWRd(source);
    }

    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR kNsovV() {
        com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR = this.sharedPref;
        if (mY3jR != null) {
            return mY3jR;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPref");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    public final void l9JoL(String mobileNumber) {
        String strAIDER = aIDER();
        p217h2.MY3jR mY3jR = this.launchParams;
        p217h2.MY3jR mY3jR2 = null;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR = null;
        }
        if (mY3jR.isFromDeeplink()) {
            strAIDER = "Deeplink";
        } else {
            p217h2.MY3jR mY3jR3 = this.launchParams;
            if (mY3jR3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                mY3jR3 = null;
            }
            if (mY3jR3.isFromFCM()) {
                strAIDER = "Deeplink";
            } else {
                p217h2.MY3jR mY3jR4 = this.launchParams;
                if (mY3jR4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                } else {
                    mY3jR2 = mY3jR4;
                }
                if (mY3jR2.isFromMT()) {
                    strAIDER = "MT";
                } else if (strAIDER == null || StringsKt.isBlank(strAIDER)) {
                    strAIDER = "Chat";
                }
            }
        }
        R2.N1vNRFSd.uTIfLNK0(ujRx4Hw0(), "main-chat-screen", R2.W7Cnq5.CHAT_UPI_INVITE_CLICK, new String[]{strAIDER}, new String[]{"compose-mlp"}, null, 16, null);
        nimiGA().osx7Pl0E(this, "paytmmp://referral?tag=referral_all&flow=invite&verticalName=chat&contact=" + com.paytm.android.chat.utils.GU39Hcg.ivfTYNl(mobileNumber));
    }

    public final void lJbmTkk() {
        Objects.toString(this.mediaPlayer);
        if (this.mediaPlayer == null) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.mediaPlayer = mediaPlayer;
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.paytm.android.chat.activity.AfGFIA
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    APCChat.nXpFZpm(this.eszJ2B0a, mediaPlayer2);
                }
            });
            MediaPlayer mediaPlayer2 = this.mediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.paytm.android.chat.activity.RNKsLmd
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public final boolean onError(MediaPlayer mediaPlayer3, int i10, int i11) {
                        return APCChat.yCg4C59z(this.njNibPNp, mediaPlayer3, i10, i11);
                    }
                });
            }
            MediaPlayer mediaPlayer3 = this.mediaPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.paytm.android.chat.activity.I1KGSb0S
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer4) {
                        APCChat.hmKWj3(this.njNibPNp, mediaPlayer4);
                    }
                });
            }
        }
    }

    public final void m4NIP(com.paytm.android.chat.data.models.messages.HicDZW message) {
        p672w2.U080F mChannel = eeNMl().getMChannel();
        if (mChannel != null) {
            APCSplitDetailActivity.Companion.aXYSYCVY(APCSplitDetailActivity.INSTANCE, this, mChannel, message, null, eeNMl().getIsNewChannel(), 8, null);
        }
    }

    public final void mJ8rD82V(String source) {
        p672w2.U080F mChannel = eeNMl().getMChannel();
        if (mChannel != null) {
            String strMyMyVU = mChannel.myMyVU();
            gPR8wSDL().eszJ2B0a().put(strMyMyVU, mChannel);
            APCProfile.Companion mY3jR = APCProfile.INSTANCE;
            p217h2.MY3jR mY3jR2 = this.launchParams;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                mY3jR2 = null;
            }
            mY3jR.eLbhX59K(this, strMyMyVU, 400, "", mY3jR2, source);
        }
    }

    public final void mr1fTNK(List items, String headName) {
        List list = items;
        if (list == null || list.isEmpty()) {
            return;
        }
        MenuItemBottomSheet menuItemBottomSheet = new MenuItemBottomSheet(this, items);
        menuItemBottomSheet.setClickListener(new Bv3FS(items, headName, menuItemBottomSheet));
        menuItemBottomSheet.eszJ2B0a();
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void nhkrxQ() {
        super.nhkrxQ();
        T2.MY3jR mY3jR = T2.MY3jR.eszJ2B0a;
        mY3jR.uYRSwDm();
        p217h2.MY3jR mY3jR2 = this.launchParams;
        p217h2.MY3jR mY3jR3 = null;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR2 = null;
        }
        if (!mY3jR2.isFromFCM()) {
            p217h2.MY3jR mY3jR4 = this.launchParams;
            if (mY3jR4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                mY3jR4 = null;
            }
            if (!mY3jR4.isFromMT()) {
                p217h2.MY3jR mY3jR5 = this.launchParams;
                if (mY3jR5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                } else {
                    mY3jR3 = mY3jR5;
                }
                if (!mY3jR3.isFromDeeplink()) {
                    mY3jR.rtsRj();
                }
            }
        }
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        odQfI1(boolAkPTh9t.booleanValue());
        jMuFaJ();
        oc8Tbfa();
        mY3jR.rrOpSI();
        ybuvckV();
    }

    public final String nixfT0(Integer paymentStatus) {
        if (paymentStatus != null && paymentStatus.intValue() == 2) {
            return "Pending";
        }
        if (paymentStatus != null && paymentStatus.intValue() == 1) {
            return "Failure";
        }
        return (paymentStatus != null && paymentStatus.intValue() == 0) ? "Success" : SDKConstants.UI_LOGGER_TRANACTION_STATUS_UNKNOWN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o5jRF(String deepLink, com.paytm.android.chat.ui.components.message.ECK8f event) {
        APCChat aPCChat;
        String strFIz14cTt;
        String strFIz14cTt2;
        String strIvfTYNl;
        if (StringsKt.isBlank(deepLink)) {
            return;
        }
        if (URLUtil.isNetworkUrl(deepLink)) {
            aDAs2Wj(deepLink);
            aPCChat = this;
        } else {
            aPCChat = this;
            nimiGA().osx7Pl0E(aPCChat, deepLink);
        }
        String str = "";
        if (!(event instanceof com.paytm.android.chat.ui.components.message.ECK8f.MY3jR)) {
            if (!(event instanceof com.paytm.android.chat.ui.components.message.ECK8f.AAnYcst)) {
                throw new NoWhenBranchMatchedException();
            }
            com.paytm.android.chat.ui.components.message.ECK8f.AAnYcst aAnYcst = (com.paytm.android.chat.ui.components.message.ECK8f.AAnYcst) event;
            String strAXYSYCVY = aAnYcst.aXYSYCVY();
            if (strAXYSYCVY != null && !StringsKt.isBlank(strAXYSYCVY)) {
                R2.N1vNRFSd.uTIfLNK0(aPCChat.ujRx4Hw0(), "engage-message", R2.W7Cnq5.MESSAGE_CLICKED, new String[]{strAXYSYCVY, R2.N1vNRFSd.osx7Pl0E(aPCChat.ujRx4Hw0(), aPCChat.eeNMl().getMChannel(), null, 2, null)}, new String[]{"compose-mlp"}, null, 16, null);
            }
            Pair pairJAM6dcNA = aPCChat.ujRx4Hw0().jAM6dcNA(aPCChat.eeNMl().getMChannel(), null);
            R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = aPCChat.ujRx4Hw0();
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.INVITE_CTA_CLICK;
            String[] strArr = new String[3];
            strArr[0] = pairJAM6dcNA.getFirst();
            p672w2.U080F mChannel = aPCChat.eeNMl().getMChannel();
            if (mChannel != null && (strFIz14cTt = mChannel.fIz14cTt()) != null) {
                str = strFIz14cTt;
            }
            strArr[1] = str;
            strArr[2] = aAnYcst.eszJ2B0a();
            R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw0, "main-chat-screen", w7Cnq5, strArr, new String[]{"compose-mlp"}, null, 16, null);
            return;
        }
        com.paytm.android.chat.ui.components.message.ECK8f.MY3jR mY3jR = (com.paytm.android.chat.ui.components.message.ECK8f.MY3jR) event;
        String strELbhX59K = mY3jR.eLbhX59K();
        if (strELbhX59K != null && !StringsKt.isBlank(strELbhX59K)) {
            R2.N1vNRFSd.uTIfLNK0(aPCChat.ujRx4Hw0(), "engage-message", R2.W7Cnq5.MESSAGE_CLICKED, new String[]{strELbhX59K, R2.N1vNRFSd.osx7Pl0E(aPCChat.ujRx4Hw0(), aPCChat.eeNMl().getMChannel(), null, 2, null)}, new String[]{"compose-mlp"}, null, 16, null);
        }
        Pair pairJAM6dcNA2 = aPCChat.ujRx4Hw0().jAM6dcNA(aPCChat.eeNMl().getMChannel(), null);
        R2.N1vNRFSd n1vNRFSdUjRx4Hw1 = aPCChat.ujRx4Hw0();
        R2.W7Cnq5 w7Cnq6 = R2.W7Cnq5.GENERIC_NOTIF_CTA_CLICKED;
        String[] strArr2 = new String[6];
        strArr2[0] = pairJAM6dcNA2.getFirst();
        strArr2[1] = String.valueOf(mY3jR.eszJ2B0a());
        strArr2[2] = mY3jR.aXYSYCVY();
        String str2 = (String) pairJAM6dcNA2.getSecond();
        strArr2[3] = str2 != null ? str2 : "";
        p672w2.U080F mChannel2 = aPCChat.eeNMl().getMChannel();
        String str3 = "NA";
        if (mChannel2 == null || (strFIz14cTt2 = mChannel2.fIz14cTt()) == null) {
            strFIz14cTt2 = "NA";
        }
        strArr2[4] = strFIz14cTt2;
        if (mY3jR.ivfTYNl() && (strIvfTYNl = aPCChat.kNsovV().ivfTYNl()) != null) {
            str3 = strIvfTYNl;
        }
        strArr2[5] = str3;
        String strZDWsfFRp = mY3jR.zDWsfFRp();
        if (strZDWsfFRp == null) {
            strZDWsfFRp = "1";
        }
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw1, "main-chat-screen", w7Cnq6, strArr2, new String[]{strZDWsfFRp}, null, 16, null);
    }

    public final void oUtADv(String fileUrl, String fileType, String messageId) {
        if (Intrinsics.areEqual(fileType, SFConstants.IMAGE)) {
            fXhhr6w(fileUrl, messageId);
        } else if (Intrinsics.areEqual(fileType, "File")) {
            hjl7J(fileUrl);
        }
    }

    public final void oc8Tbfa() {
        if (this.paytmOverflowMenu == null) {
            Boolean boolE13FQ6 = p497q7.LNd998w.e13FQ6();
            Intrinsics.checkNotNullExpressionValue(boolE13FQ6, "isUltraModeEnabled(...)");
            PaytmOverflowMenu paytmOverflowMenuEszJ2B0a = new PaytmOverflowMenu.MY3jR(new nozcevf.LNd998w(this, Uc.AAnYcst.aXYSYCVY(boolE13FQ6.booleanValue()))).ivfTYNl(1).zDWsfFRp(new HicDZW()).eszJ2B0a();
            this.paytmOverflowMenu = paytmOverflowMenuEszJ2B0a;
            if (paytmOverflowMenuEszJ2B0a != null) {
                paytmOverflowMenuEszJ2B0a.setPopupBackground(com.paytm.android.chat.Bv3FS.z3luKc(this, Kc.AAnYcst.backgroundNeutralWeak));
            }
            PaytmOverflowMenu paytmOverflowMenu = this.paytmOverflowMenu;
            if (paytmOverflowMenu != null) {
                paytmOverflowMenu.setArrowColor(com.paytm.android.chat.Bv3FS.z3luKc(this, Kc.AAnYcst.backgroundNeutralWeak));
            }
        }
        uwVTjyq();
        PaytmOverflowMenu paytmOverflowMenu2 = this.paytmOverflowMenu;
        RecyclerView overflowMenuRecyclerView = paytmOverflowMenu2 != null ? paytmOverflowMenu2.getOverflowMenuRecyclerView() : null;
        this.overflowRecyclerView = overflowMenuRecyclerView;
        if (overflowMenuRecyclerView != null) {
            overflowMenuRecyclerView.setAdapter(bbm3Ae8Q());
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3 && resultCode == -1) {
            eeNMl().i1TWm(this);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        p217h2.MY3jR mY3jR = this.launchParams;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR = null;
        }
        if (mY3jR.isFromNotification()) {
            nimiGA().yiLiUsMh(this);
        }
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        Serializable serializableExtra = intent.getSerializableExtra("chatActivityLaunchParams");
        p217h2.MY3jR mY3jR = serializableExtra instanceof p217h2.MY3jR ? (p217h2.MY3jR) serializableExtra : null;
        Boolean boolIsBackFromMT = mY3jR != null ? mY3jR.isBackFromMT() : null;
        String messageIdToScroll = mY3jR != null ? mY3jR.getMessageIdToScroll() : null;
        if (Intrinsics.areEqual(boolIsBackFromMT, Boolean.TRUE) && messageIdToScroll != null && !StringsKt.isBlank(messageIdToScroll)) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new W7Cnq5(messageIdToScroll, null), 3, null);
            return;
        }
        finish();
        if (mY3jR != null) {
            eLTtT().eszJ2B0a(mY3jR, "msgListScreen");
        }
        startActivity(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        gPR8wSDL().qLLw0g(null);
        eeNMl().rpQQ1bZ();
        super.onPause();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, android.app.Activity
    public void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        Serializable serializable = savedInstanceState.getSerializable("chatActivityLaunchParams");
        p217h2.MY3jR mY3jR = serializable instanceof p217h2.MY3jR ? (p217h2.MY3jR) serializable : null;
        if (mY3jR != null) {
            eLTtT().eszJ2B0a(mY3jR, "msgListScreen");
        }
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Boolean boolAkPTh9t = p497q7.LNd998w.akPTh9t();
        Intrinsics.checkNotNullExpressionValue(boolAkPTh9t, "isDarkModeEnabled(...)");
        odQfI1(boolAkPTh9t.booleanValue());
        eeNMl().vuQglJb();
        gPR8wSDL().qLLw0g(eeNMl().getMChannelUrl());
        b2Rm3GCi().eszJ2B0a();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        p217h2.MY3jR mY3jR = this.launchParams;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR = null;
        }
        outState.putSerializable("chatActivityLaunchParams", mY3jR);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.paytm.android.chat.services.MY3jR mY3jR = this.audioPlayerManager;
        if (mY3jR != null) {
            mY3jR.release();
        }
    }

    public final void ot8ywK(String url, String requestId, com.paytm.android.chat.services.HicDZW listener) {
        lJbmTkk();
        if (this.audioPlayerManager == null) {
            this.audioPlayerManager = new com.paytm.android.chat.services.W7Cnq5(egPsQi(), androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, 12, null);
        }
        com.paytm.android.chat.services.MY3jR mY3jR = this.audioPlayerManager;
        if (mY3jR != null) {
            mY3jR.eLbhX59K(this.mediaPlayer);
        }
        com.paytm.android.chat.services.MY3jR mY3jR2 = this.audioPlayerManager;
        if (mY3jR2 != null) {
            mY3jR2.zDWsfFRp(new GU39Hcg());
        }
        com.paytm.android.chat.services.MY3jR mY3jR3 = this.audioPlayerManager;
        if (mY3jR3 != null) {
            mY3jR3.osx7Pl0E(listener);
        }
        com.paytm.android.chat.services.MY3jR mY3jR4 = this.audioPlayerManager;
        if (mY3jR4 != null) {
            mY3jR4.ivfTYNl(url, requestId);
        }
    }

    public final void pI1P8L2(com.paytm.android.chat.data.models.messages.VI3TfJlk fileMsgDataModel) {
        dtqdTx(fileMsgDataModel);
    }

    public final void qCGxj(com.paytm.android.chat.data.models.messages.H8UuVVi cta, com.paytm.android.chat.data.models.messages.IMpOqqn data, P2.MY3jR listener, boolean isSender) {
        String strFIz14cTt;
        String string = getString(com.paytm.android.chat.LksRT6.chat_decline_bottomsheet_title, data.eszJ2B0a());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = isSender ? "Sender" : "Receiver";
        p217h2.GU39Hcg gU39HcgZYD7SXW6 = eeNMl().zYD7SXW6();
        if (gU39HcgZYD7SXW6 != null) {
            R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = ujRx4Hw0();
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.REQUEST_DECLINE_CROSS_BUTTON;
            String strName = gU39HcgZYD7SXW6.eszJ2B0a().name();
            String strValueOf = String.valueOf(eeNMl().getIsNewChannel());
            String strValueOf2 = String.valueOf(gmzPK().yxejkub());
            p672w2.U080F mChannel = eeNMl().getMChannel();
            if (mChannel == null || (strFIz14cTt = mChannel.fIz14cTt()) == null) {
                strFIz14cTt = "";
            }
            R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw0, "main-chat-screen", w7Cnq5, new String[]{strName, strValueOf, strValueOf2, strFIz14cTt, str}, new String[]{"compose-mlp"}, null, 16, null);
        }
        DeclinePaymentBottomSheet declinePaymentBottomSheet = new DeclinePaymentBottomSheet(this);
        declinePaymentBottomSheet.setTitle(string);
        declinePaymentBottomSheet.setClickListener(new N1vNRFSd(cta, data, listener));
        declinePaymentBottomSheet.rjljd6i();
    }

    public final void qi41xwp(Context context, String url) {
        String aid = njNibPNp().qLLw0g().getAid();
        if (aid != null) {
            Bundle bundle = new Bundle();
            bundle.putBundle("sParams", com.paytm.android.chat.utils.PGzD6265.aXYSYCVY(njNibPNp().fIz14cTt()));
            nimiGA().bsO5Vo(context, aid, url, bundle, false);
        }
    }

    public final void qxaeMne0() {
        com.paytm.android.chat.services.MY3jR mY3jR = this.audioPlayerManager;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a();
        }
    }

    public final void r3XKhbvb(com.paytm.android.chat.data.models.messages.W7Cnq5.MY3jR adminMessage) {
        C2.AAnYcst aAnYcstQLLw0g = adminMessage.qLLw0g();
        if (aAnYcstQLLw0g != null) {
            CtaType ctaTypeEszJ2B0a = CtaType.INSTANCE.eszJ2B0a(aAnYcstQLLw0g.aXYSYCVY());
            boolean z10 = true;
            if ((ctaTypeEszJ2B0a == null ? -1 : AAnYcst.eszJ2B0a[ctaTypeEszJ2B0a.ordinal()]) == 1) {
                String strEszJ2B0a = aAnYcstQLLw0g.eszJ2B0a();
                if (strEszJ2B0a != null && !StringsKt.isBlank(strEszJ2B0a)) {
                    z10 = false;
                }
                if (z10) {
                    return;
                }
                nimiGA().osx7Pl0E(this, strEszJ2B0a);
            }
        }
    }

    public final void rTaR0() {
        T2.MY3jR mY3jR = T2.MY3jR.eszJ2B0a;
        mY3jR.gbFHS2();
        p217h2.MY3jR mY3jR2 = this.launchParams;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR2 = null;
        }
        if (!mY3jR2.isFromFCM()) {
            p217h2.MY3jR mY3jR3 = this.launchParams;
            if (mY3jR3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                mY3jR3 = null;
            }
            if (!mY3jR3.isFromMT()) {
                p217h2.MY3jR mY3jR4 = this.launchParams;
                if (mY3jR4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                    mY3jR4 = null;
                }
                if (!mY3jR4.isFromDeeplink()) {
                    mY3jR.jNLC3lHE();
                    return;
                }
            }
        }
        p217h2.MY3jR mY3jR5 = this.launchParams;
        if (mY3jR5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR5 = null;
        }
        if (mY3jR5.isFromFCM()) {
            mY3jR.bzHsCEa();
            return;
        }
        p217h2.MY3jR mY3jR6 = this.launchParams;
        if (mY3jR6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR6 = null;
        }
        if (mY3jR6.isFromDeeplink()) {
            mY3jR.gOqrBax();
            return;
        }
        p217h2.MY3jR mY3jR7 = this.launchParams;
        if (mY3jR7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR7 = null;
        }
        if (!mY3jR7.isFromMT()) {
            mY3jR.baBvqf();
            return;
        }
        if (gmzPK().mTWLV()) {
            p217h2.MY3jR mY3jR8 = this.launchParams;
            if (mY3jR8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                mY3jR8 = null;
            }
            ChatPayeeUser receiver = mY3jR8.getReceiver();
            mY3jR.aXYSYCVY("online", receiver != null ? receiver.getType() : null);
            return;
        }
        p217h2.MY3jR mY3jR9 = this.launchParams;
        if (mY3jR9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR9 = null;
        }
        ChatPayeeUser receiver2 = mY3jR9.getReceiver();
        mY3jR.aXYSYCVY(p497q7.SFMiYa.STORE_DISCOVERABILITY_OFFLINE, receiver2 != null ? receiver2.getType() : null);
    }

    public final void s6YWl(String source, String textOnCtaForPulse) {
        MPCPulseFlow pulseFlow;
        String str;
        String label6;
        String label5;
        String label4;
        p217h2.MY3jR mY3jR = this.launchParams;
        if (mY3jR == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR = null;
        }
        MPCChatSourceTracker source2 = mY3jR.getSource();
        if (source2 != null) {
            p217h2.MY3jR mY3jR2 = this.launchParams;
            if (mY3jR2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("launchParams");
                mY3jR2 = null;
            }
            pulseFlow = source2.getPulseFlow(com.paytm.android.chat.Bv3FS.dUI84(mY3jR2, "Chat"));
        } else {
            pulseFlow = null;
        }
        String strGmzPK = eeNMl().gmzPK();
        R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = ujRx4Hw0();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.MT_PAY_CTA_CLICK;
        String[] strArr = {"compose-mlp", "", "", textOnCtaForPulse == null ? "N/A" : textOnCtaForPulse};
        if (pulseFlow == null || (label4 = pulseFlow.getLabel4()) == null) {
            p672w2.U080F mChannel = eeNMl().getMChannel();
            String strFIz14cTt = mChannel != null ? mChannel.fIz14cTt() : null;
            str = strFIz14cTt == null ? "N/A" : strFIz14cTt;
        } else {
            str = label4;
        }
        n1vNRFSdUjRx4Hw0.zPJpxWz(strGmzPK, w7Cnq5, new String[]{source, "NA", "", str, (pulseFlow == null || (label5 = pulseFlow.getLabel5()) == null) ? "N/A" : label5, (pulseFlow == null || (label6 = pulseFlow.getLabel6()) == null) ? "N/A" : label6}, strArr, "/mt_main_chat_screen");
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public void sRtu3PUY() {
        N2.MY3jR.eszJ2B0a().dUI84(this);
        Serializable serializableExtra = getIntent().getSerializableExtra("chatActivityLaunchParams");
        p217h2.MY3jR mY3jR = serializableExtra instanceof p217h2.MY3jR ? (p217h2.MY3jR) serializableExtra : null;
        if (mY3jR == null) {
            finish();
            Ac.HicDZW.zDWsfFRp(new RuntimeException("Error in Opening APCChat Referrer: " + getReferrer() + ", Intent: " + getIntent()));
            mY3jR = new p217h2.MY3jR(null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, null, false, -1, 3, null);
        }
        this.launchParams = mY3jR;
        VPCChat vPCChatEeNMl = eeNMl();
        p217h2.MY3jR mY3jR2 = this.launchParams;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
            mY3jR2 = null;
        }
        vPCChatEeNMl.mC2esWGU(mY3jR2);
        VPCChat.jjhZYMmG(eeNMl(), null, 1, null);
    }

    @Override // com.paytm.android.chat.base.APCComposeBaseActivity
    public void tEbMphw(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-515299974);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-515299974, i11, -1, "com.paytm.android.chat.activity.APCChat.Compose (APCChat.kt:267)");
            }
            VPCChat vPCChatEeNMl = eeNMl();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.activity.UjGBKKw
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.dxmdhl6(this.njNibPNp, (com.paytm.android.chat.data.models.messages.VI3TfJlk) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Function1 function1 = (Function1) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function3() { // from class: com.paytm.android.chat.activity.W7Cnq5
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return APCChat.nZA6mbkU(this.njNibPNp, (String) obj, (String) obj2, (String) obj3);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            Function3 function3 = (Function3) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function3() { // from class: com.paytm.android.chat.activity.O5Z56VT6
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return APCChat.mOqPmzTu(this.njNibPNp, (String) obj, (String) obj2, (com.paytm.android.chat.services.HicDZW) obj3);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            Function3 function4 = (Function3) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.activity.RkdvoZ
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCChat.oXeC8(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            Function0 function0 = (Function0) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.activity.IMpOqqn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.jpIDt(this.njNibPNp, (Y2.VI3TfJlk) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            Function1 function2 = (Function1) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = new Function4() { // from class: com.paytm.android.chat.activity.PGzD6265
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return APCChat.jm5yZfKh(this.njNibPNp, (p643v2.AAnYcst) obj, (String) obj2, (String) obj3, (String) obj4);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            Function4 function5 = (Function4) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                objSgXstV7 = new Function1() { // from class: com.paytm.android.chat.activity.AliKj1I
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.qg4zObi(this.njNibPNp, (p643v2.AAnYcst) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            Function1 function6 = (Function1) objSgXstV7;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                objSgXstV8 = new Function1() { // from class: com.paytm.android.chat.activity.ItX6BnZf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.rezJjFJo(this.njNibPNp, (com.paytm.android.chat.data.models.messages.HicDZW) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV8);
            }
            Function1 function7 = (Function1) objSgXstV8;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV9 = sFMiYaMK94T.sgXstV();
            if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                objSgXstV9 = new Function0() { // from class: com.paytm.android.chat.activity.GMtmhHQ
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCChat.bHQIPFRl(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV9);
            }
            Function0 function8 = (Function0) objSgXstV9;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV10 = sFMiYaMK94T.sgXstV();
            if (objSgXstV10 == mY3jR.eszJ2B0a()) {
                objSgXstV10 = new Function3() { // from class: com.paytm.android.chat.activity.ZKBAd
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return APCChat.ymaVJO(this.njNibPNp, ((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (ComposeList) obj3);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV10);
            }
            Function3 function9 = (Function3) objSgXstV10;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV11 = sFMiYaMK94T.sgXstV();
            if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                objSgXstV11 = new Function0() { // from class: com.paytm.android.chat.activity.QChIE25g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCChat.h8vFiYqL(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV11);
            }
            Function0 function10 = (Function0) objSgXstV11;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV12 = sFMiYaMK94T.sgXstV();
            if (objSgXstV12 == mY3jR.eszJ2B0a()) {
                objSgXstV12 = new Function2() { // from class: com.paytm.android.chat.activity.UvR31Td
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return APCChat.hbAvDA5(this.njNibPNp, ((Boolean) obj).booleanValue(), (MenuItem) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV12);
            }
            Function2 function11 = (Function2) objSgXstV12;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV13 = sFMiYaMK94T.sgXstV();
            if (objSgXstV13 == mY3jR.eszJ2B0a()) {
                objSgXstV13 = new Function1() { // from class: com.paytm.android.chat.activity.O0DWnU
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.qH1ZRC(this.njNibPNp, (String) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV13);
            }
            Function1 function12 = (Function1) objSgXstV13;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV14 = sFMiYaMK94T.sgXstV();
            if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                objSgXstV14 = new Function4() { // from class: com.paytm.android.chat.activity.QLaNltKD
                    @Override // kotlin.jvm.functions.Function4
                    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                        return APCChat.a3NdtE(this.njNibPNp, (com.paytm.android.chat.data.models.messages.H8UuVVi) obj, (com.paytm.android.chat.data.models.messages.IMpOqqn) obj2, (P2.MY3jR) obj3, ((Boolean) obj4).booleanValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV14);
            }
            Function4 function13 = (Function4) objSgXstV14;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV15 = sFMiYaMK94T.sgXstV();
            if (objSgXstV15 == mY3jR.eszJ2B0a()) {
                objSgXstV15 = new Function0() { // from class: com.paytm.android.chat.activity.YcaGN
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCChat.ngYtJ1cC(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV15);
            }
            Function0 function14 = (Function0) objSgXstV15;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV16 = sFMiYaMK94T.sgXstV();
            if (objSgXstV16 == mY3jR.eszJ2B0a()) {
                objSgXstV16 = new Function1() { // from class: com.paytm.android.chat.activity.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.yfybksym(this.njNibPNp, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV16);
            }
            Function1 function15 = (Function1) objSgXstV16;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV17 = sFMiYaMK94T.sgXstV();
            if (objSgXstV17 == mY3jR.eszJ2B0a()) {
                objSgXstV17 = new Function1() { // from class: com.paytm.android.chat.activity.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.loUCr(this.njNibPNp, (View) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV17);
            }
            Function1 function16 = (Function1) objSgXstV17;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV18 = sFMiYaMK94T.sgXstV();
            if (objSgXstV18 == mY3jR.eszJ2B0a()) {
                objSgXstV18 = new Function2() { // from class: com.paytm.android.chat.activity.LNd998w
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return APCChat.ut8kMkOs(this.njNibPNp, (String) obj, (com.paytm.android.chat.ui.components.message.ECK8f) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV18);
            }
            Function2 function17 = (Function2) objSgXstV18;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV19 = sFMiYaMK94T.sgXstV();
            if (objSgXstV19 == mY3jR.eszJ2B0a()) {
                objSgXstV19 = new Function1() { // from class: com.paytm.android.chat.activity.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.rnrPz2FW(this.njNibPNp, (com.paytm.android.chat.data.models.messages.W7Cnq5.MY3jR) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV19);
            }
            Function1 function18 = (Function1) objSgXstV19;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV20 = sFMiYaMK94T.sgXstV();
            if (objSgXstV20 == mY3jR.eszJ2B0a()) {
                objSgXstV20 = new Function0() { // from class: com.paytm.android.chat.activity.XbU7b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCChat.ekiPo(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV20);
            }
            Function0 function19 = (Function0) objSgXstV20;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV21 = sFMiYaMK94T.sgXstV();
            if (objSgXstV21 == mY3jR.eszJ2B0a()) {
                objSgXstV21 = new Function0() { // from class: com.paytm.android.chat.activity.GU39Hcg
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCChat.catQJwg(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV21);
            }
            Function0 function20 = (Function0) objSgXstV21;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV22 = sFMiYaMK94T.sgXstV();
            if (objSgXstV22 == mY3jR.eszJ2B0a()) {
                objSgXstV22 = new Function0() { // from class: com.paytm.android.chat.activity.HicDZW
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCChat.fNlKEW8(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV22);
            }
            Function0 function21 = (Function0) objSgXstV22;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV23 = sFMiYaMK94T.sgXstV();
            if (objSgXstV23 == mY3jR.eszJ2B0a()) {
                objSgXstV23 = new Function1() { // from class: com.paytm.android.chat.activity.JQAVH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.k1LND7E1(this.njNibPNp, (String) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV23);
            }
            Function1 function22 = (Function1) objSgXstV23;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV24 = sFMiYaMK94T.sgXstV();
            if (objSgXstV24 == mY3jR.eszJ2B0a()) {
                objSgXstV24 = new Function1() { // from class: com.paytm.android.chat.activity.Lx1jI
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.mEx3H(this.njNibPNp, (String) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV24);
            }
            Function1 function23 = (Function1) objSgXstV24;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV25 = sFMiYaMK94T.sgXstV();
            if (objSgXstV25 == mY3jR.eszJ2B0a()) {
                objSgXstV25 = new Function1() { // from class: com.paytm.android.chat.activity.VVpVRy
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.lF33E(this.njNibPNp, (C2.W7Cnq5) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV25);
            }
            Function1 function24 = (Function1) objSgXstV25;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV26 = sFMiYaMK94T.sgXstV();
            if (objSgXstV26 == mY3jR.eszJ2B0a()) {
                objSgXstV26 = new Function1() { // from class: com.paytm.android.chat.activity.SFMiYa
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.wPmIc(this.njNibPNp, (com.paytm.android.chat.data.models.messages.W7Cnq5.U080F) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV26);
            }
            Function1 function25 = (Function1) objSgXstV26;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV27 = sFMiYaMK94T.sgXstV();
            if (objSgXstV27 == mY3jR.eszJ2B0a()) {
                objSgXstV27 = new Function1() { // from class: com.paytm.android.chat.activity.U080F
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.oXxpXY(this.njNibPNp, (Y2.IMpOqqn) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV27);
            }
            Function1 function26 = (Function1) objSgXstV27;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV28 = sFMiYaMK94T.sgXstV();
            if (objSgXstV28 == mY3jR.eszJ2B0a()) {
                objSgXstV28 = new Function1() { // from class: com.paytm.android.chat.activity.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.oBgel(this.njNibPNp, (String) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV28);
            }
            Function1 function27 = (Function1) objSgXstV28;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV29 = sFMiYaMK94T.sgXstV();
            if (objSgXstV29 == mY3jR.eszJ2B0a()) {
                objSgXstV29 = new Function1() { // from class: com.paytm.android.chat.activity.Gyx10a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.zECWbFJ(this.njNibPNp, (String) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV29);
            }
            Function1 function28 = (Function1) objSgXstV29;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV30 = sFMiYaMK94T.sgXstV();
            if (objSgXstV30 == mY3jR.eszJ2B0a()) {
                objSgXstV30 = new Function1() { // from class: com.paytm.android.chat.activity.NUIvmoc
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.tGEOvI2(this.njNibPNp, (String) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV30);
            }
            Function1 function29 = (Function1) objSgXstV30;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV31 = sFMiYaMK94T.sgXstV();
            if (objSgXstV31 == mY3jR.eszJ2B0a()) {
                objSgXstV31 = new Function1() { // from class: com.paytm.android.chat.activity.AXWzg4r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return APCChat.zQo6G(this.njNibPNp, (Y2.RkdvoZ) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV31);
            }
            Function1 function30 = (Function1) objSgXstV31;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV32 = sFMiYaMK94T.sgXstV();
            if (objSgXstV32 == mY3jR.eszJ2B0a()) {
                objSgXstV32 = new Function2() { // from class: com.paytm.android.chat.activity.JmXmcSi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return APCChat.yhZm6(this.njNibPNp, (C2.LNd998w) obj, (String) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV32);
            }
            Function2 function31 = (Function2) objSgXstV32;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV33 = sFMiYaMK94T.sgXstV();
            if (objSgXstV33 == mY3jR.eszJ2B0a()) {
                objSgXstV33 = new Function0() { // from class: com.paytm.android.chat.activity.Jg4Z0Io9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCChat.ncaY0ovd(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV33);
            }
            Function0 function32 = (Function0) objSgXstV33;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV34 = sFMiYaMK94T.sgXstV();
            if (objSgXstV34 == mY3jR.eszJ2B0a()) {
                objSgXstV34 = new Function0() { // from class: com.paytm.android.chat.activity.H8UuVVi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return APCChat.kizXFy(this.njNibPNp);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV34);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            com.paytm.android.chat.ui.screen.IGmZk.e0iijGfH(vPCChatEeNMl, function1, function3, function0, function4, function22, function2, function6, function7, function8, function9, function10, function11, function12, function13, function14, function15, function16, function17, function18, function19, function20, function21, function23, function24, function25, function26, function30, function27, function28, function31, function5, function29, function32, (Function0) objSgXstV34, sFMiYa2, 920350128, 920350134, 920350134, 28086);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.activity.LksRT6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return APCChat.eKMa02P(this.njNibPNp, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void uQYm2Wum(String splitId) {
        Boolean boolAjI4U = p497q7.LNd998w.ajI4U(this);
        Intrinsics.checkNotNullExpressionValue(boolAjI4U, "isUltraModeEnabled(...)");
        ChatRenameGroupBS chatRenameGroupBS = new ChatRenameGroupBS(new nozcevf.LNd998w(this, Uc.AAnYcst.aXYSYCVY(boolAjI4U.booleanValue())));
        String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(nimiGA().zDWsfFRp("chat_split_bs_title"));
        if (strGA0EO == null) {
            strGA0EO = "Add title";
        }
        chatRenameGroupBS.setBottomSheetTitle(strGA0EO);
        String strGA0EO2 = com.paytm.android.chat.Bv3FS.gA0EO(nimiGA().zDWsfFRp("chat_split_bs_content"));
        if (strGA0EO2 == null) {
            strGA0EO2 = "Add Content";
        }
        chatRenameGroupBS.setBottomSheetContent(strGA0EO2);
        String string = getString(com.paytm.android.chat.LksRT6.chat_split_bs_hint);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        chatRenameGroupBS.setHint(string);
        int i10 = com.paytm.android.chat.LksRT6.chat_split_bs_cta_content_desc;
        String string2 = getString(i10);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        chatRenameGroupBS.setInputBoxContentDescription(string2);
        String string3 = getString(com.paytm.android.chat.LksRT6.chat_split_bs_cta_lbl);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        chatRenameGroupBS.setPrimaryBtnText(string3);
        String string4 = getString(i10);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        chatRenameGroupBS.setPrimaryBtnContentDesc(string4);
        chatRenameGroupBS.setClickListener(new Lx1jI(splitId, chatRenameGroupBS));
        chatRenameGroupBS.rjljd6i();
        ujRx4Hw0().rjljd6i("main-chat-screen", R2.W7Cnq5.CHAT_EDIT_SPLIT_DESCRIPTION, new String[0]);
    }

    public final R2.N1vNRFSd ujRx4Hw0() {
        R2.N1vNRFSd n1vNRFSd = this.analyticsManager;
        if (n1vNRFSd != null) {
            return n1vNRFSd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsManager");
        return null;
    }

    public final void uwVTjyq() {
        String strD3penA;
        String lowerCase;
        String strFIz14cTt;
        boolean isPinned = eeNMl().getIsPinned();
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(this, com.paytm.android.chat.AXWzg4r.chat_ic_user);
        String string = getString(com.paytm.android.chat.LksRT6.chat_module_view_profile);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int i10 = Kc.AAnYcst.backgroundNeutralWeak;
        Integer numValueOf = Integer.valueOf(com.paytm.android.chat.Bv3FS.z3luKc(this, i10));
        int i11 = Kc.AAnYcst.textNeutralStrong;
        Integer numValueOf2 = Integer.valueOf(com.paytm.android.chat.Bv3FS.z3luKc(this, i11));
        int i12 = Kc.AAnYcst.paytmTextAppearanceBodySemiBold;
        Pc.XbU7b xbU7b = new Pc.XbU7b(drawableOsx7Pl0E, string, false, numValueOf, numValueOf2, Integer.valueOf(i12), 4, null);
        Drawable drawableOsx7Pl0E2 = fc6oya3h.RFQ3AA8.osx7Pl0E(this, isPinned ? com.paytm.android.chat.AXWzg4r.ic_star_slash : com.paytm.android.chat.AXWzg4r.star_off);
        String string2 = getString(isPinned ? com.paytm.android.chat.LksRT6.chat_module_unfav : com.paytm.android.chat.LksRT6.chat_module_fav);
        Intrinsics.checkNotNull(string2);
        List listMutableListOf = CollectionsKt.mutableListOf(xbU7b, new Pc.XbU7b(drawableOsx7Pl0E2, string2, false, Integer.valueOf(com.paytm.android.chat.Bv3FS.z3luKc(this, i10)), Integer.valueOf(com.paytm.android.chat.Bv3FS.z3luKc(this, i11)), Integer.valueOf(i12), 4, null));
        this.lastListPopupMenu = listMutableListOf;
        Set of2 = SetsKt.setOf((Object[]) new String[]{"p2c::vertical", "p2c::mini_app", "p2c::mnotif", "p2p::group"});
        p672w2.U080F mChannel = eeNMl().getMChannel();
        if (mChannel != null && !mChannel.gGesuy64() && (strD3penA = njNibPNp().d3penA()) != null && !StringsKt.isBlank(strD3penA)) {
            Set set = of2;
            p672w2.U080F mChannel2 = eeNMl().getMChannel();
            if (mChannel2 == null || (strFIz14cTt = mChannel2.fIz14cTt()) == null) {
                lowerCase = null;
            } else {
                lowerCase = strFIz14cTt.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            if (!CollectionsKt.contains(set, lowerCase)) {
                Drawable drawableOsx7Pl0E3 = fc6oya3h.RFQ3AA8.osx7Pl0E(this, com.paytm.android.chat.AXWzg4r.visibility_off);
                String string3 = getString(com.paytm.android.chat.LksRT6.chat_module_view_hidden_payments);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                listMutableListOf.add(new Pc.XbU7b(drawableOsx7Pl0E3, string3, false, Integer.valueOf(com.paytm.android.chat.Bv3FS.z3luKc(this, i10)), Integer.valueOf(com.paytm.android.chat.Bv3FS.z3luKc(this, i11)), Integer.valueOf(i12), 4, null));
            }
        }
        bbm3Ae8Q().uTIfLNK0(listMutableListOf);
    }

    @Override // com.paytm.android.chat.base.ChatBaseActivity
    public com.paytm.android.chat.contact.GU39Hcg vo5p9AUA() {
        com.paytm.android.chat.contact.GU39Hcg gU39Hcg = this.contactsManager;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contactsManager");
        return null;
    }

    public final void vpxfL5() {
        String strD3penA = njNibPNp().d3penA();
        if (strD3penA == null || StringsKt.isBlank(strD3penA)) {
            return;
        }
        nimiGA().osx7Pl0E(this, strD3penA);
    }

    public final void vxViW(boolean isBlocked, ComposeList bottomBarMenuItems) {
        int i10 = Kc.AAnYcst.surface4;
        if (!isBlocked) {
            bottomBarMenuItems.isEmpty();
        }
        jac3rpKK(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.Bv3FS.egsKh(this, i10)), !p497q7.LNd998w.akPTh9t().booleanValue());
        unpHX(fc6oya3h.RFQ3AA8.eLbhX59K(this, com.paytm.android.chat.Bv3FS.egsKh(this, i10)), !p497q7.LNd998w.akPTh9t().booleanValue());
    }

    public final void wfoNLtWI(String title) {
        R2.N1vNRFSd.uTIfLNK0(ujRx4Hw0(), "main-chat-screen", R2.W7Cnq5.SPLIT_BILL_CTA_CLICK, new String[]{title, String.valueOf(vo5p9AUA().zPJpxWz())}, new String[]{"compose-mlp"}, null, 16, null);
    }

    public final com.paytm.android.chat.GU39Hcg xUx1Ru() {
        com.paytm.android.chat.GU39Hcg gU39Hcg = this.genericChatInteractionHelper;
        if (gU39Hcg != null) {
            return gU39Hcg;
        }
        Intrinsics.throwUninitializedPropertyAccessException("genericChatInteractionHelper");
        return null;
    }

    public final void xpUQKT(com.paytm.android.chat.data.models.messages.W7Cnq5.U080F message) {
        p672w2.U080F mChannel = eeNMl().getMChannel();
        if (mChannel != null) {
            APCShareSplit.INSTANCE.eszJ2B0a(this, message.zPJpxWz().toString(), mChannel.myMyVU(), "main-chat-screen");
        }
    }

    public final void ybuvckV() {
        T2.MY3jR mY3jR = T2.MY3jR.eszJ2B0a;
        mY3jR.bsO5Vo();
        mY3jR.gA0EO();
        mY3jR.z3luKc();
        mY3jR.q1ORKN();
        mY3jR.fk0tr();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void ydWkWRd(String source) {
        String strFIz14cTt;
        R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = ujRx4Hw0();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.EBD_CTA_CLICK;
        String[] strArr = {"compose-mlp"};
        String[] strArr2 = new String[5];
        p217h2.MY3jR mY3jR = null;
        strArr2[0] = R2.N1vNRFSd.rtsRj(ujRx4Hw0(), eeNMl().getMChannel(), null, 2, null).getFirst();
        strArr2[1] = source;
        strArr2[2] = String.valueOf(gmzPK().yxejkub());
        p217h2.MY3jR mY3jR2 = this.launchParams;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
        } else {
            mY3jR = mY3jR2;
        }
        strArr2[3] = mY3jR.isFromMT() ? "MT" : "Chat";
        p672w2.U080F mChannel = eeNMl().getMChannel();
        if (mChannel == null || (strFIz14cTt = mChannel.fIz14cTt()) == null) {
            strFIz14cTt = "N/A";
        }
        strArr2[4] = strFIz14cTt;
        n1vNRFSdUjRx4Hw0.zPJpxWz("main-chat-screen", w7Cnq5, strArr2, strArr, "main-chat-screen");
    }

    public final void yx4qN1St(androidx.compose.ui.layout.Jg4Z0Io9 coordinates) {
        if (this.isReminderButtonPositionedFirstTime) {
            this.isReminderButtonPositionedFirstTime = false;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), new RFQ3AA8(kotlinx.coroutines.QChIE25g.mK94T), null, new LNd998w(coordinates, null), 2, null);
        }
    }

    public final void zHXKq7(String source, String note1, String note2) {
        String strFIz14cTt;
        String str = "NA";
        String str2 = (note1 == null || StringsKt.isBlank(note1)) ? "NA" : note1;
        if (note2 != null && !StringsKt.isBlank(note2)) {
            str = note2;
        }
        p217h2.MY3jR mY3jR = null;
        String str3 = ((note1 == null || StringsKt.isBlank(note1)) && (note2 == null || StringsKt.isBlank(note2))) ? null : str2 + " | " + str;
        R2.N1vNRFSd n1vNRFSdUjRx4Hw0 = ujRx4Hw0();
        R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.PAYMENT_CARD_CTA_CLICK;
        String[] strArr = {"compose-mlp"};
        String strValueOf = String.valueOf(eeNMl().getIsNewChannel());
        String strValueOf2 = String.valueOf(gmzPK().yxejkub());
        p217h2.MY3jR mY3jR2 = this.launchParams;
        if (mY3jR2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("launchParams");
        } else {
            mY3jR = mY3jR2;
        }
        String str4 = mY3jR.isFromMT() ? "MT" : "Chat";
        p672w2.U080F mChannel = eeNMl().getMChannel();
        if (mChannel == null || (strFIz14cTt = mChannel.fIz14cTt()) == null) {
            strFIz14cTt = "N/A";
        }
        R2.N1vNRFSd.uTIfLNK0(n1vNRFSdUjRx4Hw0, "main-chat-screen", w7Cnq5, new String[]{str3, source, strValueOf, strValueOf2, str4, strFIz14cTt}, strArr, null, 16, null);
    }

    public final void zLvhw() {
        MPCChatChannel mPCChatChannelOsx7Pl0E;
        p672w2.U080F mChannel = eeNMl().getMChannel();
        if (mChannel == null || (mPCChatChannelOsx7Pl0E = com.paytm.android.chat.data.models.channels.converter.AAnYcst.osx7Pl0E(mChannel, false, true, eeNMl().utI2b6())) == null) {
            return;
        }
        nimiGA().ydGaB1bU(this, mPCChatChannelOsx7Pl0E, "chat_channel");
        R2.N1vNRFSd.q1ORKN(ujRx4Hw0(), "main-chat-screen", R2.W7Cnq5.CHAT_REMINDER_CTA_CLICK, "/mt_main_chat_screen", mPCChatChannelOsx7Pl0E.customType, null, null, null, null, null, null, null, null, 4080, null);
    }

    public final com.paytm.android.chat.usecase.SFMiYa zqnm7T() {
        com.paytm.android.chat.usecase.SFMiYa sFMiYa = this.reminderTooltipUseCase;
        if (sFMiYa != null) {
            return sFMiYa;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reminderTooltipUseCase");
        return null;
    }

    @Override // com.paytm.android.chat.base.APCComposeBaseActivity
    public void init() {
    }
}
