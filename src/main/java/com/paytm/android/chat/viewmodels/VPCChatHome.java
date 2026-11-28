package com.paytm.android.chat.viewmodels;

import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import com.paytm.android.chat.base.BaseViewModel;
import com.paytm.android.chat.base.VPCBaseViewModel;
import com.paytm.android.chat.bean.ChannelPayFilter;
import com.paytm.android.chat.bean.ChannelsAndUnreadMessagesCount;
import com.paytm.android.chat.bean.DBPinnedChannelData;
import com.paytm.android.chat.bean.UserMetaData;
import com.paytm.android.chat.bean.UserType;
import com.paytm.android.chat.data.db.room.entry.MarkAsReadUpdateState;
import com.paytm.android.chat.data.models.messages.MPCMessagePreview;
import com.paytm.android.chat.data.models.messages.MPCPreviewDrawable;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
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
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.pd.MPDSearchConfig;
import net.one97.storefront.client.SFUIType;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.providers.BaseWidgetProvider;
import org.json.JSONObject;
import p217h2.BusinessTagConfig;
import p217h2.ChannelsMaxRefresh;
import p217h2.HomeTabFilter;
import p217h2.TaggingSendbirdConfig;
import p217h2.VerifiedTickConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Î\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 å\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004æ\u0001ç\u0001B\u0095\u0001\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0001\u0010 \u001a\u00020\u001f\u0012\b\b\u0001\u0010!\u001a\u00020\u001f\u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010,\u001a\u00020&2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020&H\u0002¢\u0006\u0004\b.\u0010(J\u001d\u0010/\u001a\u00020&2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b/\u0010-J\u001d\u00102\u001a\u0002012\f\u00100\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002¢\u0006\u0004\b2\u00103J$\u00108\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u000204062\u0006\u00105\u001a\u000204H\u0082@¢\u0006\u0004\b8\u00109J\u0019\u0010:\u001a\u0004\u0018\u00010*2\u0006\u00105\u001a\u000207H\u0002¢\u0006\u0004\b:\u0010;J\u0019\u0010?\u001a\u00020>2\b\u0010=\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020&H\u0002¢\u0006\u0004\bA\u0010(J\u0010\u0010B\u001a\u00020&H\u0082@¢\u0006\u0004\bB\u0010CJ+\u0010J\u001a\u00020&2\u0006\u0010E\u001a\u00020D2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020H0FH\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010N\u001a\u00020&2\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020&H\u0002¢\u0006\u0004\bP\u0010(J\u001f\u0010T\u001a\u00020&2\u0006\u0010Q\u001a\u00020D2\u0006\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020&2\u0006\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020&2\u0006\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bX\u0010WJ\u0017\u0010Y\u001a\u00020D2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\bY\u0010ZJ\u0019\u0010\\\u001a\u00020D2\b\u0010[\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\u00020&2\u0006\u0010_\u001a\u00020^H\u0002¢\u0006\u0004\b`\u0010aJ\r\u0010b\u001a\u00020&¢\u0006\u0004\bb\u0010(J\r\u0010c\u001a\u00020&¢\u0006\u0004\bc\u0010(J\r\u0010d\u001a\u00020&¢\u0006\u0004\bd\u0010(J\u001d\u0010h\u001a\u00020&2\u0006\u0010f\u001a\u00020e2\u0006\u0010g\u001a\u00020G¢\u0006\u0004\bh\u0010iJ\r\u0010j\u001a\u00020&¢\u0006\u0004\bj\u0010(J\r\u0010k\u001a\u00020&¢\u0006\u0004\bk\u0010(J\r\u0010l\u001a\u00020&¢\u0006\u0004\bl\u0010(J\u0015\u0010o\u001a\u00020&2\u0006\u0010n\u001a\u00020m¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020&H\u0014¢\u0006\u0004\bq\u0010(J\r\u0010r\u001a\u00020&¢\u0006\u0004\br\u0010(J\u0015\u0010s\u001a\u00020&2\u0006\u0010n\u001a\u00020m¢\u0006\u0004\bs\u0010pJ\u0015\u0010u\u001a\u00020&2\u0006\u0010t\u001a\u00020*¢\u0006\u0004\bu\u0010vR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0016\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0094\u0001R9\u0010\u009b\u0001\u001a\u001f\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020H0Fj\u000f\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020H`\u0096\u00018\u0006¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R*\u0010¡\u0001\u001a\u00020G2\u0007\u0010\u009c\u0001\u001a\u00020G8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001R*\u0010¤\u0001\u001a\u00020G2\u0007\u0010\u009c\u0001\u001a\u00020G8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¢\u0001\u0010\u009e\u0001\u001a\u0006\b£\u0001\u0010 \u0001R*\u0010§\u0001\u001a\u00020G2\u0007\u0010\u009c\u0001\u001a\u00020G8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¥\u0001\u0010\u009e\u0001\u001a\u0006\b¦\u0001\u0010 \u0001R\u001c\u0010«\u0001\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u001a\u0010¯\u0001\u001a\u00030¬\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0019\u0010²\u0001\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R/\u0010»\u0001\u001a\u0018\u0012\u0004\u0012\u00020>\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030¸\u00010)\u0018\u00010·\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010¼\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u001c\u0010Ã\u0001\u001a\u0005\u0018\u00010À\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R \u0010È\u0001\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001R,\u0010Î\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020G\u0012\u0005\u0012\u00030Ë\u00010Ê\u00010É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u001c\u0010Ð\u0001\u001a\u0005\u0018\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010µ\u0001R\u001c\u0010Ò\u0001\u001a\u0005\u0018\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010µ\u0001R \u0010Õ\u0001\u001a\u00020D8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÓ\u0001\u0010Å\u0001\u001a\u0006\bÔ\u0001\u0010Ç\u0001R'\u0010Ú\u0001\u001a\t\u0012\u0005\u0012\u00030Ö\u00010)8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b×\u0001\u0010Å\u0001\u001a\u0006\bØ\u0001\u0010Ù\u0001R&\u0010Ý\u0001\u001a\b\u0012\u0004\u0012\u00020*0)8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÛ\u0001\u0010Å\u0001\u001a\u0006\bÜ\u0001\u0010Ù\u0001R4\u0010ä\u0001\u001a\u0016\u0012\u0005\u0012\u00030ß\u00010Þ\u0001j\n\u0012\u0005\u0012\u00030ß\u0001`à\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bá\u0001\u0010Å\u0001\u001a\u0006\bâ\u0001\u0010ã\u0001¨\u0006è\u0001"}, d2 = {"Lcom/paytm/android/chat/viewmodels/VPCChatHome;", "Lcom/paytm/android/chat/base/VPCBaseViewModel;", "LY2/XbU7b;", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "repository", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "syncmanager", "Lcom/paytm/android/chat/managers/connectivity/HicDZW;", "nexusManager", "LR2/N1vNRFSd;", "pulseEventHelper", "Lcom/paytm/android/chat/data/MY3jR;", "configStore", "Lcom/paytm/android/chat/managers/file/MY3jR;", "fileCacheManager", "Lcom/paytm/android/chat/usecase/channel/UvR31Td;", "refreshChannelUseCase", "LS2/MY3jR;", "sessionManager", "Lcom/paytm/android/chat/usecase/channel/Gyx10a;", "pinUnPinUseCase", "Le3/LNd998w;", "utilityUseCase", "Lcom/paytm/android/chat/usecase/LNd998w;", "groupOperationUseCase", "Lcom/paytm/android/chat/usecase/groups/SFMiYa;", "groupChannelDetailsParsingUseCase", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "sharedPrefs", "Lcom/paytm/android/chat/usecase/messaging/MY3jR;", "daakRolloutUseCase", "Lkotlinx/coroutines/UjGBKKw;", "defaultDispatcher", "ioDispatcher", "Lcom/paytm/android/chat/AAnYcst;", "communicator", "<init>", "(Lcom/paytm/android/chat/data/repository/RFQ3AA8;Lcom/paytm/android/chat/managers/syncing/MY3jR;Lcom/paytm/android/chat/managers/connectivity/HicDZW;LR2/N1vNRFSd;Lcom/paytm/android/chat/data/MY3jR;Lcom/paytm/android/chat/managers/file/MY3jR;Lcom/paytm/android/chat/usecase/channel/UvR31Td;LS2/MY3jR;Lcom/paytm/android/chat/usecase/channel/Gyx10a;Le3/LNd998w;Lcom/paytm/android/chat/usecase/LNd998w;Lcom/paytm/android/chat/usecase/groups/SFMiYa;Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;Lcom/paytm/android/chat/usecase/messaging/MY3jR;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;Lcom/paytm/android/chat/AAnYcst;)V", "", "cSLNcU", "()V", "", "", "customTypes", "mVdmkF", "(Ljava/util/List;)V", "c8t6q", "smw6jwGK", "channelCustomTypes", "Lcom/paytm/android/chat/utils/ZKBAd;", "lfkSI", "(Ljava/util/List;)Lcom/paytm/android/chat/utils/ZKBAd;", "Lw2/U080F;", "channel", "Lkotlin/Pair;", "Lh2/VI3TfJlk;", "mam7B", "(Lw2/U080F;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rFPiQv6", "(Lh2/VI3TfJlk;)Ljava/lang/String;", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "verticalProperties", "Lcom/paytm/android/chat/viewmodels/VPCChatHome$MY3jR;", "xtQACAHT", "(Lnet/one97/storefront/modal/sfcommon/SFJsonObject;)Lcom/paytm/android/chat/viewmodels/VPCChatHome$MY3jR;", "p9kPGd", "sjlceay", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "shouldPin", "Ljava/util/HashMap;", "", "Lh2/Gyx10a;", "selectedChannels", "aJzbOa5L", "(ZLjava/util/HashMap;)V", "Lcom/paytm/android/chat/usecase/channel/Bv3FS$AAnYcst;", "result", "mtvoSHYx", "(Lcom/paytm/android/chat/usecase/channel/Bv3FS$AAnYcst;)V", "qIyFhFZs", "showAds", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "response", "nMgzJAb", "(ZLnet/one97/storefront/modal/SanitizedResponseModel;)V", "wbdsoq", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "pOWyalWZ", "vvJ24K", "(Lw2/U080F;)Z", "customType", "bxY7oY", "(Ljava/lang/String;)Z", "Landroid/net/Uri;", "uri", "ytuWpJ", "(Landroid/net/Uri;)V", "sgsBv", "ewis9", "ygu2r", "Lh2/Gyx10a$RFQ3AA8;", TooltipItemAddressModel.TYPE_ITEM, "position", "um2Aw", "(Lh2/Gyx10a$RFQ3AA8;I)V", "b1ka9", "eeLOeo0r", "cC1u7", "Landroid/content/Context;", "context", "rjEcYLh", "(Landroid/content/Context;)V", "onCleared", "mbqfW", "m9CVKvQy", "uriString", "l7N8t", "(Ljava/lang/String;)V", "fdmP9GD", "Lcom/paytm/android/chat/data/repository/RFQ3AA8;", "vskcqLTQ", "Lcom/paytm/android/chat/managers/syncing/MY3jR;", "pz7TsV", "Lcom/paytm/android/chat/managers/connectivity/HicDZW;", "dNE3s", "LR2/N1vNRFSd;", "i2VlO", "Lcom/paytm/android/chat/data/MY3jR;", "zigsCJW", "Lcom/paytm/android/chat/managers/file/MY3jR;", "ca3iT", "Lcom/paytm/android/chat/usecase/channel/UvR31Td;", "bBHqyf", "LS2/MY3jR;", "xnFvJEz", "Lcom/paytm/android/chat/usecase/channel/Gyx10a;", "cOkM2", "Le3/LNd998w;", "sRtu3PUY", "Lcom/paytm/android/chat/usecase/LNd998w;", "ytgMq", "Lcom/paytm/android/chat/usecase/groups/SFMiYa;", "lw3QOa", "Lcom/paytm/android/chat/data/repository/datastores/sharedPreference/MY3jR;", "qLTwSRg", "Lcom/paytm/android/chat/usecase/messaging/MY3jR;", "kEFka3", "Lkotlinx/coroutines/UjGBKKw;", "nhkrxQ", "Lkotlin/collections/HashMap;", "gzG2nSGx", "Ljava/util/HashMap;", "getSelectChannelsMap", "()Ljava/util/HashMap;", "selectChannelsMap", "value", "aunfN", "I", "yFlnvGrD", "()I", "totalChannelsCount", "lxTJQA", "e6rmnLZn", "totalUnReadMsgCount", "c7YX1WU9", "roOlr", "totalUnReadChannels", "Lcom/paytm/android/chat/bean/UserMetaData;", "unpHX", "Lcom/paytm/android/chat/bean/UserMetaData;", "currentUserMetadata", "LRa/AAnYcst;", "jac3rpKK", "LRa/AAnYcst;", "compositeDisposable", "egwiL", "Z", "markingChannelAsRead", "Lkotlinx/coroutines/IDClkQ0;", "hPPIn", "Lkotlinx/coroutines/IDClkQ0;", "observeChatStatusJob", "Ljava/util/concurrent/ConcurrentMap;", "Lnet/one97/storefront/modal/sfcommon/View;", "tEbMphw", "Ljava/util/concurrent/ConcurrentMap;", "adsMap", "Lh2/XbU7b;", "vzUOf", "Lh2/XbU7b;", "businessTagConfig", "Lh2/Q5YIo;", "tsE7SX", "Lh2/Q5YIo;", "verifiedTickConfig", "rNBr2J6", "Lkotlin/Lazy;", "xh7Miikf", "()Z", "shouldApplyPayFilter", "", "Landroidx/paging/ECK8f;", "Lcom/paytm/android/chat/utils/pagingsource/MY3jR;", "gWHlGdCk", "Ljava/util/List;", "pagingSources", "mmRtg", "fetchChannelsJob", "iAc5tE", "observeChannelsCountJob", "jjhZYMmG", "hLnhOuCL", "isInDaakRollout", "Lh2/H8UuVVi;", "xDFeab8G", "jG8vLKI", "()Ljava/util/List;", "tabFilters", "kTQyJgB", "j7Fl83", "allCustomTypes", "Ljava/util/HashSet;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "Lkotlin/collections/HashSet;", "qfNLGfG", "ywA25jds", "()Ljava/util/HashSet;", "customTypesForSearch", "iKLSkMU1", "MY3jR", "AAnYcst", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPCChatHome extends VPCBaseViewModel<Y2.XbU7b> {
    public static final int pl7gz = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public int totalChannelsCount;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final S2.MY3jR sessionManager;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public int totalUnReadChannels;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final p126e3.LNd998w utilityUseCase;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.channel.UvR31Td refreshChannelUseCase;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final R2.N1vNRFSd pulseEventHelper;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public boolean markingChannelAsRead;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.RFQ3AA8 repository;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public final List pagingSources;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final HashMap selectChannelsMap;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 observeChatStatusJob;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.MY3jR configStore;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 observeChannelsCountJob;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public Ra.AAnYcst compositeDisposable;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public final Lazy isInDaakRollout;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw defaultDispatcher;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public final Lazy allCustomTypes;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public int totalUnReadMsgCount;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public kotlinx.coroutines.IDClkQ0 fetchChannelsJob;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final kotlinx.coroutines.UjGBKKw ioDispatcher;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final com.paytm.android.chat.managers.connectivity.HicDZW nexusManager;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public final Lazy customTypesForSearch;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public final Lazy shouldApplyPayFilter;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.LNd998w groupOperationUseCase;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public ConcurrentMap adsMap;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public VerifiedTickConfig verifiedTickConfig;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public UserMetaData currentUserMetadata;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final com.paytm.android.chat.managers.syncing.MY3jR syncmanager;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public BusinessTagConfig businessTagConfig;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public final Lazy tabFilters;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.channel.Gyx10a pinUnPinUseCase;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final com.paytm.android.chat.usecase.groups.SFMiYa groupChannelDetailsParsingUseCase;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final com.paytm.android.chat.managers.file.MY3jR fileCacheManager;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends SuspendLambda implements Function2 {
        final /* synthetic */ String $sbId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AXWzg4r(String str, Continuation<? super AXWzg4r> continuation) {
            super(2, continuation);
            this.$sbId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChatHome.this.new AXWzg4r(this.$sbId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = VPCChatHome.this.repository;
                String str = this.$sbId;
                this.label = 1;
                obj = rfq3aa8.eLbhX59K(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            p552s2.RFQ3AA8 rfq3aa9 = (p552s2.RFQ3AA8) obj;
            if (rfq3aa9 != null) {
                return rfq3aa9.aXYSYCVY();
            }
            return null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
            return ((AXWzg4r) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ kotlinx.coroutines.flow.AliKj1I $recentSharedFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ kotlinx.coroutines.channels.JmXmcSi $$this$channelFlow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$$this$channelFlow = jmXmcSi;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$$this$channelFlow, continuation);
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
                    kotlinx.coroutines.channels.JmXmcSi jmXmcSi = this.$$this$channelFlow;
                    this.label = 1;
                    if (jmXmcSi.nyeBEo(cWlPQz9u, this) == coroutine_suspended) {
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
        public Bv3FS(kotlinx.coroutines.flow.AliKj1I aliKj1I, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$recentSharedFlow = aliKj1I;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Bv3FS bv3FS = new Bv3FS(this.$recentSharedFlow, continuation);
            bv3FS.L$0 = obj;
            return bv3FS;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.channels.JmXmcSi jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                kotlinx.coroutines.flow.AliKj1I aliKj1I = this.$recentSharedFlow;
                MY3jR mY3jR = new MY3jR(jmXmcSi, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(aliKj1I, mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        boolean Z$0;
        int label;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            GU39Hcg gU39Hcg = VPCChatHome.this.new GU39Hcg(continuation);
            gU39Hcg.L$0 = obj;
            return gU39Hcg;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(com.paytm.android.chat.utils.pagingsource.MY3jR mY3jR, Continuation<? super p217h2.Gyx10a> continuation) {
            return ((GU39Hcg) create(mY3jR, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p672w2.U080F u080fAXYSYCVY;
            boolean z10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.utils.pagingsource.MY3jR mY3jR = (com.paytm.android.chat.utils.pagingsource.MY3jR) this.L$0;
                if (mY3jR instanceof com.paytm.android.chat.utils.pagingsource.MY3jR.C1046MY3jR) {
                    com.paytm.android.chat.utils.pagingsource.MY3jR.C1046MY3jR c1046MY3jR = (com.paytm.android.chat.utils.pagingsource.MY3jR.C1046MY3jR) mY3jR;
                    Long id2 = ((View) CollectionsKt.first(c1046MY3jR.eszJ2B0a())).getId();
                    Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                    return new h2.Gyx10a.MY3jR(id2.longValue(), c1046MY3jR.eszJ2B0a());
                }
                if (!(mY3jR instanceof com.paytm.android.chat.utils.pagingsource.MY3jR.AAnYcst)) {
                    throw new NoWhenBranchMatchedException();
                }
                u080fAXYSYCVY = p672w2.U080F.pXVfQS.aXYSYCVY(((com.paytm.android.chat.utils.pagingsource.MY3jR.AAnYcst) mY3jR).eszJ2B0a());
                boolean zVvJ24K = VPCChatHome.this.vvJ24K(u080fAXYSYCVY);
                VPCChatHome vPCChatHome = VPCChatHome.this;
                this.L$0 = u080fAXYSYCVY;
                this.Z$0 = zVvJ24K;
                this.label = 1;
                Object objMam7B = vPCChatHome.mam7B(u080fAXYSYCVY, this);
                if (objMam7B == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z10 = zVvJ24K;
                obj = objMam7B;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z11 = this.Z$0;
                u080fAXYSYCVY = (p672w2.U080F) this.L$0;
                ResultKt.throwOnFailure(obj);
                z10 = z11;
            }
            Pair pair = (Pair) obj;
            p217h2.VI3TfJlk vI3TfJlk = (p217h2.VI3TfJlk) pair.component1();
            p672w2.U080F u080f = (p672w2.U080F) pair.component2();
            String strRFPiQv6 = VPCChatHome.this.rFPiQv6(vI3TfJlk);
            boolean zBxY7oY = VPCChatHome.this.bxY7oY(u080fAXYSYCVY.fIz14cTt());
            p217h2.Lx1jI lx1jIOsx7Pl0E = VPCChatHome.this.configStore.osx7Pl0E();
            String strFIz14cTt = u080fAXYSYCVY.fIz14cTt();
            if (strFIz14cTt == null) {
                strFIz14cTt = "";
            }
            return new h2.Gyx10a.RFQ3AA8(vI3TfJlk, u080f, strRFPiQv6, zBxY7oY, z10, lx1jIOsx7Pl0E.shouldSupportTwoLineTitle(strFIz14cTt));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a implements kotlinx.coroutines.flow.JQAVH {
        public Gyx10a() {
        }

        @Override // kotlinx.coroutines.flow.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final Object emit(com.paytm.android.chat.managers.connectivity.SFMiYa sFMiYa, Continuation continuation) {
            if (sFMiYa instanceof com.paytm.android.chat.managers.connectivity.SFMiYa.AAnYcst) {
                VPCChatHome.this.p9kPGd();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class H8UuVVi extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $customTypes;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPCChatHome this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCChatHome vPCChatHome, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCChatHome;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ChannelsAndUnreadMessagesCount channelsAndUnreadMessagesCount, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(channelsAndUnreadMessagesCount, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ChannelsAndUnreadMessagesCount channelsAndUnreadMessagesCount = (ChannelsAndUnreadMessagesCount) this.L$0;
                this.this$0.totalChannelsCount = channelsAndUnreadMessagesCount.getChannelsCount();
                this.this$0.totalUnReadChannels = channelsAndUnreadMessagesCount.getUnReadChannelsCount();
                this.this$0.totalUnReadMsgCount = channelsAndUnreadMessagesCount.getUnreadMessagesCount();
                this.this$0.getTotalChannelsCount();
                this.this$0.getTotalUnReadChannels();
                this.this$0.getTotalUnReadMsgCount();
                this.this$0.mdZSo(new Y2.XbU7b.C0240XbU7b(false));
                if (this.this$0.getTotalChannelsCount() > 0) {
                    this.this$0.mdZSo(new Y2.XbU7b.RFQ3AA8(false, this.this$0.hLnhOuCL()));
                    this.this$0.mdZSo(new Y2.XbU7b.W7Cnq5(this.this$0.getTotalUnReadMsgCount() > 0));
                } else {
                    this.this$0.mdZSo(new Y2.XbU7b.RFQ3AA8(true, this.this$0.hLnhOuCL()));
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public H8UuVVi(List<String> list, Continuation<? super H8UuVVi> continuation) {
            super(2, continuation);
            this.$customTypes = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChatHome.this.new H8UuVVi(this.$customTypes, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWCNOKsX = VPCChatHome.this.repository.cNOKsX(this.$customTypes);
                MY3jR mY3jR = new MY3jR(VPCChatHome.this, null);
                this.label = 1;
                if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZWCNOKsX, mY3jR, this) == coroutine_suspended) {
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
            return ((H8UuVVi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(p217h2.Gyx10a gyx10a, p217h2.Gyx10a gyx10a2, Continuation<? super p217h2.Gyx10a> continuation) {
            HicDZW hicDZW = new HicDZW(continuation);
            hicDZW.L$0 = gyx10a;
            hicDZW.L$1 = gyx10a2;
            return hicDZW.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p217h2.Gyx10a gyx10a = (p217h2.Gyx10a) this.L$0;
            p217h2.Gyx10a gyx10a2 = (p217h2.Gyx10a) this.L$1;
            if (gyx10a == null && gyx10a2 != null && (gyx10a2 instanceof h2.Gyx10a.RFQ3AA8)) {
                return new h2.Gyx10a.N1vNRFSd(0, 1, null);
            }
            if (gyx10a != null && gyx10a2 == null) {
                return new h2.Gyx10a.AAnYcst(0, 1, null);
            }
            if (gyx10a == null || gyx10a2 == null || !(gyx10a instanceof h2.Gyx10a.RFQ3AA8) || !(gyx10a2 instanceof h2.Gyx10a.RFQ3AA8)) {
                return null;
            }
            return new h2.Gyx10a.LNd998w(((h2.Gyx10a.RFQ3AA8) gyx10a).eszJ2B0a().zDWsfFRp());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class IMpOqqn extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ VPCChatHome this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCChatHome vPCChatHome, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCChatHome;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.this$0.configStore.myMyVU();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super ChannelsMaxRefresh> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public IMpOqqn(Continuation<? super IMpOqqn> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChatHome.this.new IMpOqqn(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
        
            if (r7.eszJ2B0a(r6) == r0) goto L19;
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
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5f
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L38
            L1e:
                kotlin.ResultKt.throwOnFailure(r7)
                com.paytm.android.chat.viewmodels.VPCChatHome r7 = com.paytm.android.chat.viewmodels.VPCChatHome.this
                kotlinx.coroutines.UjGBKKw r7 = com.paytm.android.chat.viewmodels.VPCChatHome.zY0gbzI(r7)
                com.paytm.android.chat.viewmodels.VPCChatHome$IMpOqqn$MY3jR r1 = new com.paytm.android.chat.viewmodels.VPCChatHome$IMpOqqn$MY3jR
                com.paytm.android.chat.viewmodels.VPCChatHome r4 = com.paytm.android.chat.viewmodels.VPCChatHome.this
                r5 = 0
                r1.<init>(r4, r5)
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.HicDZW.dUI84(r7, r1, r6)
                if (r7 != r0) goto L38
                goto L5e
            L38:
                h2.Bv3FS r7 = (p217h2.ChannelsMaxRefresh) r7
                boolean r1 = r7.isMaxRefreshRequired()
                if (r1 == 0) goto L5f
                com.paytm.android.chat.viewmodels.VPCChatHome r1 = com.paytm.android.chat.viewmodels.VPCChatHome.this
                S2.MY3jR r1 = com.paytm.android.chat.viewmodels.VPCChatHome.vtWRdB6(r1)
                int r1 = r1.eLbhX59K()
                int r7 = r7.getMaxRefreshCount()
                if (r1 < r7) goto L5f
                com.paytm.android.chat.viewmodels.VPCChatHome r7 = com.paytm.android.chat.viewmodels.VPCChatHome.this
                com.paytm.android.chat.usecase.channel.UvR31Td r7 = com.paytm.android.chat.viewmodels.VPCChatHome.lLajV96G(r7)
                r6.label = r2
                java.lang.Object r7 = r7.eszJ2B0a(r6)
                if (r7 != r0) goto L5f
            L5e:
                return r0
            L5f:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.viewmodels.VPCChatHome.IMpOqqn.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((IMpOqqn) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function3 {
        int label;

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            T2.MY3jR.eszJ2B0a.myMyVU();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Throwable th2, Continuation<? super Unit> continuation) {
            return new JQAVH(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Jg4Z0Io9 extends SuspendLambda implements Function2 {
        int label;

        public Jg4Z0Io9(Continuation<? super Jg4Z0Io9> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChatHome.this.new Jg4Z0Io9(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    List listJ7Fl83 = VPCChatHome.this.j7Fl83();
                    if (listJ7Fl83.isEmpty()) {
                        return Unit.INSTANCE;
                    }
                    List listRtsRj = VPCChatHome.this.repository.rtsRj(listJ7Fl83);
                    if (listRtsRj.isEmpty()) {
                        VPCChatHome.this.mdZSo(new Y2.XbU7b.Bv3FS(com.paytm.android.chat.LksRT6.some_went_wrong));
                        return Unit.INSTANCE;
                    }
                    if (VPCChatHome.this.syncmanager.yxejkub()) {
                        VPCChatHome.this.mdZSo(new Y2.XbU7b.Bv3FS(com.paytm.android.chat.LksRT6.chat_module_toast_unable_to_mark_read_chats));
                        return Unit.INSTANCE;
                    }
                    VPCChatHome.this.markingChannelAsRead = true;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listRtsRj) {
                        p217h2.JQAVH jqavh = (p217h2.JQAVH) obj2;
                        if (jqavh.eLbhX59K() > 0 || jqavh.aXYSYCVY() != MarkAsReadUpdateState.REMOTE) {
                            arrayList.add(obj2);
                        }
                    }
                    VPCChatHome.this.mdZSo(new Y2.XbU7b.W7Cnq5(arrayList.isEmpty()));
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((p217h2.JQAVH) it2.next()).eszJ2B0a());
                    }
                    com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = VPCChatHome.this.repository;
                    this.label = 1;
                    if (rfq3aa8.bJd1xA(arrayList2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                VPCChatHome.this.markingChannelAsRead = false;
            } catch (Exception unused) {
                VPCChatHome.this.markingChannelAsRead = false;
                VPCChatHome.this.mdZSo(new Y2.XbU7b.W7Cnq5(true));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Jg4Z0Io9) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JmXmcSi extends SuspendLambda implements Function2 {
        int label;

        public JmXmcSi(Continuation<? super JmXmcSi> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChatHome.this.new JmXmcSi(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return VPCChatHome.this.configStore.htsFy();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super TaggingSendbirdConfig> continuation) {
            return ((JmXmcSi) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ HashMap<Integer, p217h2.Gyx10a> $selectedChannels;
        final /* synthetic */ boolean $shouldPin;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(boolean z10, HashMap<Integer, p217h2.Gyx10a> map, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$shouldPin = z10;
            this.$selectedChannels = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChatHome.this.new LNd998w(this.$shouldPin, this.$selectedChannels, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LNd998w lNd998w;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.chat.usecase.channel.Gyx10a gyx10a = VPCChatHome.this.pinUnPinUseCase;
                boolean z10 = this.$shouldPin;
                HashMap<Integer, p217h2.Gyx10a> map = this.$selectedChannels;
                this.label = 1;
                lNd998w = this;
                obj = gyx10a.ivfTYNl(z10, "Chat home", map, "ChatChannelListing", lNd998w);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                lNd998w = this;
            }
            com.paytm.android.chat.usecase.channel.Bv3FS bv3FS = (com.paytm.android.chat.usecase.channel.Bv3FS) obj;
            if (bv3FS instanceof com.paytm.android.chat.usecase.channel.Bv3FS.MY3jR) {
                VPCChatHome.this.mdZSo(Y2.XbU7b.HicDZW.eszJ2B0a);
            } else {
                if (!(bv3FS instanceof com.paytm.android.chat.usecase.channel.Bv3FS.AAnYcst)) {
                    throw new NoWhenBranchMatchedException();
                }
                VPCChatHome.this.ygu2r();
                VPCChatHome.this.mtvoSHYx((com.paytm.android.chat.usecase.channel.Bv3FS.AAnYcst) bv3FS);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LksRT6 extends SuspendLambda implements Function2 {
        int label;

        public LksRT6(Continuation<? super LksRT6> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChatHome.this.new LksRT6(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VPCChatHome.this.currentUserMetadata = AppUtilKt.oyaOvpOs();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LksRT6) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ kotlinx.coroutines.flow.AliKj1I $recentSharedFlow;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(kotlinx.coroutines.flow.AliKj1I aliKj1I, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$recentSharedFlow = aliKj1I;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Lx1jI lx1jI = new Lx1jI(this.$recentSharedFlow, continuation);
            lx1jI.L$0 = obj;
            return lx1jI;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.paging.CWlPQz9u cWlPQz9u, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(cWlPQz9u, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.paging.CWlPQz9u cWlPQz9u = (androidx.paging.CWlPQz9u) this.L$0;
                kotlinx.coroutines.flow.AliKj1I aliKj1I = this.$recentSharedFlow;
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final int aXYSYCVY;
        public final int eszJ2B0a;

        public MY3jR(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }

        public final int aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && this.aXYSYCVY == mY3jR.aXYSYCVY;
        }

        public final int eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY);
        }

        public String toString() {
            return "AdPosition(tab=" + this.eszJ2B0a + ", slot=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Uri $uri;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Uri uri, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChatHome.this.new N1vNRFSd(this.$uri, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    String splitDetailsUrl = VPCChatHome.this.configStore.qLLw0g().getSplitDetailsUrl();
                    if (splitDetailsUrl == null) {
                        return Unit.INSTANCE;
                    }
                    com.paytm.android.chat.usecase.groups.SFMiYa sFMiYa = VPCChatHome.this.groupChannelDetailsParsingUseCase;
                    Uri uri = this.$uri;
                    this.L$0 = splitDetailsUrl;
                    this.label = 1;
                    Object objEszJ2B0a = sFMiYa.eszJ2B0a(uri, this);
                    if (objEszJ2B0a == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = splitDetailsUrl;
                    obj = objEszJ2B0a;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                com.paytm.android.chat.usecase.groups.W7Cnq5 w7Cnq5 = (com.paytm.android.chat.usecase.groups.W7Cnq5) obj;
                String string = Uri.parse(str).buildUpon().appendQueryParameter(p524r4.HicDZW.KEY_CHANNEL_URL, w7Cnq5.zDWsfFRp()).appendQueryParameter("groupChannelName", w7Cnq5.aXYSYCVY()).appendQueryParameter("channelProfileUrl", w7Cnq5.eLbhX59K()).appendQueryParameter("channelCreatedAt", w7Cnq5.eszJ2B0a()).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                VPCChatHome.this.mdZSo(new Y2.XbU7b.N1vNRFSd(string));
            } catch (Exception e10) {
                if (e10 instanceof com.paytm.android.chat.usecase.groups.Gyx10a) {
                    com.paytm.android.chat.usecase.groups.Gyx10a gyx10a = (com.paytm.android.chat.usecase.groups.Gyx10a) e10;
                    if (!Intrinsics.areEqual(gyx10a, com.paytm.android.chat.usecase.groups.Gyx10a.MY3jR.INSTANCE) && !Intrinsics.areEqual(gyx10a, com.paytm.android.chat.usecase.groups.Gyx10a.AAnYcst.INSTANCE) && !Intrinsics.areEqual(gyx10a, com.paytm.android.chat.usecase.groups.Gyx10a.RFQ3AA8.INSTANCE) && !Intrinsics.areEqual(gyx10a, com.paytm.android.chat.usecase.groups.Gyx10a.LNd998w.INSTANCE)) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    e10.getMessage();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends SuspendLambda implements Function2 {
        int label;

        public NUIvmoc(Continuation<? super NUIvmoc> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChatHome.this.new NUIvmoc(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VPCChatHome vPCChatHome = VPCChatHome.this;
            vPCChatHome.verifiedTickConfig = vPCChatHome.configStore.pfHToxF();
            VPCChatHome vPCChatHome2 = VPCChatHome.this;
            vPCChatHome2.businessTagConfig = vPCChatHome2.configStore.zDWsfFRp();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((NUIvmoc) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public O5Z56VT6(Continuation<? super O5Z56VT6> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPCChatHome.this.mam7B(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = VPCChatHome.this.new RFQ3AA8(continuation);
            rfq3aa8.L$0 = obj;
            return rfq3aa8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef = new Ref.IntRef();
            List listJ7Fl83 = VPCChatHome.this.j7Fl83();
            if (listJ7Fl83.isEmpty()) {
                return Unit.INSTANCE;
            }
            Iterator it2 = VPCChatHome.this.repository.rtsRj(listJ7Fl83).iterator();
            while (it2.hasNext()) {
                int iELbhX59K = intRef.element + ((p217h2.JQAVH) it2.next()).eLbhX59K();
                intRef.element = iELbhX59K;
                if (iELbhX59K > 0) {
                    break;
                }
            }
            VPCChatHome.this.mdZSo(new Y2.XbU7b.W7Cnq5(intRef.element > 0));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RkdvoZ extends SuspendLambda implements Function2 {
        int label;

        public RkdvoZ(Continuation<? super RkdvoZ> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPCChatHome.this.new RkdvoZ(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VPCChatHome vPCChatHome = VPCChatHome.this;
                this.label = 1;
                if (vPCChatHome.sjlceay(this) == coroutine_suspended) {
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
            return ((RkdvoZ) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ VPCChatHome this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCChatHome vPCChatHome, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCChatHome;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.this$0.configStore.bzHsCEa();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super String> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public SFMiYa(Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            SFMiYa sFMiYa = VPCChatHome.this.new SFMiYa(continuation);
            sFMiYa.L$0 = obj;
            return sFMiYa;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0068 A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0013, B:22:0x0058, B:24:0x0068, B:27:0x007f, B:29:0x0093, B:31:0x0099, B:32:0x00aa, B:35:0x00b5, B:37:0x00b9, B:38:0x00bd, B:39:0x00c3, B:18:0x0040), top: B:44:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x007f A[Catch: all -> 0x0017, TRY_ENTER, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0013, B:22:0x0058, B:24:0x0068, B:27:0x007f, B:29:0x0093, B:31:0x0099, B:32:0x00aa, B:35:0x00b5, B:37:0x00b9, B:38:0x00bd, B:39:0x00c3, B:18:0x0040), top: B:44:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0090  */
        /* JADX WARN: Code duplicated, block: B:31:0x0099 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0013, B:22:0x0058, B:24:0x0068, B:27:0x007f, B:29:0x0093, B:31:0x0099, B:32:0x00aa, B:35:0x00b5, B:37:0x00b9, B:38:0x00bd, B:39:0x00c3, B:18:0x0040), top: B:44:0x0009 }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:37:0x00b9 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0013, B:22:0x0058, B:24:0x0068, B:27:0x007f, B:29:0x0093, B:31:0x0099, B:32:0x00aa, B:35:0x00b5, B:37:0x00b9, B:38:0x00bd, B:39:0x00c3, B:18:0x0040), top: B:44:0x0009 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VPCChatHome vPCChatHome;
            JSONObject jSONObject;
            String strOptString;
            String strOptString2;
            Integer numBoxInt;
            String strGA0EO;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            String str = null;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.L$0 = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    this.label = 1;
                    if (kotlinx.coroutines.VX4rr.aXYSYCVY(p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    vPCChatHome = (VPCChatHome) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                jSONObject = new JSONObject((String) obj);
                if (jSONObject.optBoolean("status", false)) {
                    strOptString = jSONObject.optString("url");
                    strOptString2 = jSONObject.optString("darkmodeurl");
                    if (URLUtil.isNetworkUrl(strOptString)) {
                        numBoxInt = Boxing.boxInt(jSONObject.optInt("frame", -1));
                        strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(jSONObject.optString("deeplink"));
                    } else {
                        strOptString = null;
                        numBoxInt = null;
                        strGA0EO = null;
                    }
                    if (URLUtil.isNetworkUrl(strOptString2)) {
                        numBoxInt = Boxing.boxInt(jSONObject.optInt("frame", -1));
                        strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(jSONObject.optString("deeplink"));
                        str = strOptString2;
                    }
                    if (vPCChatHome.utilityUseCase.osx7Pl0E()) {
                        strOptString = str;
                    }
                    vPCChatHome.mdZSo(new Y2.XbU7b.LNd998w(strOptString, numBoxInt != null ? numBoxInt.intValue() : -1, strGA0EO));
                }
                Result.m429constructorimpl(Unit.INSTANCE);
                return Unit.INSTANCE;
                VPCChatHome vPCChatHome2 = VPCChatHome.this;
                Result.Companion companion = Result.INSTANCE;
                kotlinx.coroutines.UjGBKKw ujGBKKw = vPCChatHome2.ioDispatcher;
                MY3jR mY3jR = new MY3jR(vPCChatHome2, null);
                this.L$0 = vPCChatHome2;
                this.label = 2;
                Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, mY3jR, this);
                if (objDUI84 != coroutine_suspended) {
                    vPCChatHome = vPCChatHome2;
                    obj = objDUI84;
                    jSONObject = new JSONObject((String) obj);
                    if (jSONObject.optBoolean("status", false)) {
                        strOptString = jSONObject.optString("url");
                        strOptString2 = jSONObject.optString("darkmodeurl");
                        if (URLUtil.isNetworkUrl(strOptString)) {
                            numBoxInt = Boxing.boxInt(jSONObject.optInt("frame", -1));
                            strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(jSONObject.optString("deeplink"));
                        } else {
                            strOptString = null;
                            numBoxInt = null;
                            strGA0EO = null;
                        }
                        if (URLUtil.isNetworkUrl(strOptString2)) {
                            numBoxInt = Boxing.boxInt(jSONObject.optInt("frame", -1));
                            strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(jSONObject.optString("deeplink"));
                            str = strOptString2;
                        }
                        if (vPCChatHome.utilityUseCase.osx7Pl0E()) {
                            strOptString = str;
                        }
                        vPCChatHome.mdZSo(new Y2.XbU7b.LNd998w(strOptString, numBoxInt != null ? numBoxInt.intValue() : -1, strGA0EO));
                    }
                    Result.m429constructorimpl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCChatHome$U080F$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1054MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCChatHome$U080F$MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1055MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C1055MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C1054MY3jR.this.emit(null, this);
                    }
                }

                public C1054MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                    this.njNibPNp = jqavh;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1055MY3jR c1055MY3jR;
                    if (continuation instanceof C1055MY3jR) {
                        c1055MY3jR = (C1055MY3jR) continuation;
                        int i10 = c1055MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1055MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1055MY3jR = new C1055MY3jR(continuation);
                        }
                    } else {
                        c1055MY3jR = new C1055MY3jR(continuation);
                    }
                    Object obj2 = c1055MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1055MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        com.paytm.android.chat.usecase.channel.QChIE25g qChIE25g = (com.paytm.android.chat.usecase.channel.QChIE25g) obj;
                        if (qChIE25g.dUI84() || qChIE25g.oZ7qYn()) {
                            c1055MY3jR.label = 1;
                            if (jqavh.emit(obj, c1055MY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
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

            public MY3jR(kotlinx.coroutines.flow.HicDZW hicDZW) {
                this.njNibPNp = hicDZW;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new C1054MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        public U080F(Continuation<? super U080F> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            U080F u080f = VPCChatHome.this.new U080F(continuation);
            u080f.L$0 = obj;
            return u080f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List listJ7Fl83;
            List list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                listJ7Fl83 = VPCChatHome.this.j7Fl83();
                Objects.toString(listJ7Fl83);
                kotlinx.coroutines.flow.HicDZW hicDZWCNOKsX = VPCChatHome.this.repository.cNOKsX(listJ7Fl83);
                this.L$0 = qLaNltKD;
                this.L$1 = listJ7Fl83;
                this.label = 1;
                obj = kotlinx.coroutines.flow.Lx1jI.nyeBEo(hicDZWCNOKsX, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    Result.m429constructorimpl((com.paytm.android.chat.usecase.channel.QChIE25g) obj);
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th));
                }
                listJ7Fl83 = list;
                VPCChatHome.this.smw6jwGK(listJ7Fl83);
                VPCChatHome.this.mVdmkF(listJ7Fl83);
                return Unit.INSTANCE;
            }
            listJ7Fl83 = (List) this.L$1;
            ResultKt.throwOnFailure(obj);
            ChannelsAndUnreadMessagesCount channelsAndUnreadMessagesCount = (ChannelsAndUnreadMessagesCount) obj;
            Objects.toString(channelsAndUnreadMessagesCount);
            if (channelsAndUnreadMessagesCount != null) {
                VPCChatHome.this.totalChannelsCount = channelsAndUnreadMessagesCount.getChannelsCount();
                VPCChatHome.this.totalUnReadChannels = channelsAndUnreadMessagesCount.getUnReadChannelsCount();
                VPCChatHome.this.totalUnReadMsgCount = channelsAndUnreadMessagesCount.getUnreadMessagesCount();
            }
            if (VPCChatHome.this.getTotalChannelsCount() > 0) {
                VPCChatHome.this.mdZSo(new Y2.XbU7b.RFQ3AA8(false, VPCChatHome.this.hLnhOuCL()));
                VPCChatHome.this.smw6jwGK(listJ7Fl83);
            } else {
                VPCChatHome.this.mdZSo(new Y2.XbU7b.C0240XbU7b(true));
                VPCChatHome vPCChatHome = VPCChatHome.this;
                try {
                    Result.Companion companion2 = Result.INSTANCE;
                    MY3jR mY3jR = new MY3jR(vPCChatHome.refreshChannelUseCase.aXYSYCVY());
                    this.L$0 = listJ7Fl83;
                    this.L$1 = null;
                    this.label = 2;
                    obj = kotlinx.coroutines.flow.Lx1jI.mK94T(mY3jR, this);
                    if (obj != coroutine_suspended) {
                        list = listJ7Fl83;
                        Result.m429constructorimpl((com.paytm.android.chat.usecase.channel.QChIE25g) obj);
                        listJ7Fl83 = list;
                        VPCChatHome.this.smw6jwGK(listJ7Fl83);
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    th = th3;
                    list = listJ7Fl83;
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m429constructorimpl(ResultKt.createFailure(th));
                }
            }
            VPCChatHome.this.mVdmkF(listJ7Fl83);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SuspendLambda implements Function3 {
        int label;

        public VI3TfJlk(Continuation<? super VI3TfJlk> continuation) {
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
            return new VI3TfJlk(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ VPCChatHome this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPCChatHome vPCChatHome, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPCChatHome;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.this$0.configStore.yRhi0ouT();
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super p217h2.IMpOqqn> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(Context context, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            VVpVRy vVpVRy = VPCChatHome.this.new VVpVRy(this.$context, continuation);
            vVpVRy.L$0 = obj;
            return vVpVRy;
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00de  */
        /* JADX WARN: Code duplicated, block: B:42:0x00e4 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:19:0x0063, B:37:0x00d8, B:40:0x00df, B:42:0x00e4, B:44:0x00f2, B:47:0x0101, B:46:0x00fa, B:48:0x0134), top: B:78:0x0063 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x00f2 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:19:0x0063, B:37:0x00d8, B:40:0x00df, B:42:0x00e4, B:44:0x00f2, B:47:0x0101, B:46:0x00fa, B:48:0x0134), top: B:78:0x0063 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x00fa A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:19:0x0063, B:37:0x00d8, B:40:0x00df, B:42:0x00e4, B:44:0x00f2, B:47:0x0101, B:46:0x00fa, B:48:0x0134), top: B:78:0x0063 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x014e A[Catch: all -> 0x002e, TryCatch #2 {all -> 0x002e, blocks: (B:9:0x0022, B:70:0x01f2, B:72:0x01f6, B:73:0x01f9, B:16:0x0045, B:60:0x0184, B:62:0x0195, B:65:0x01a5, B:64:0x019e, B:53:0x014a, B:55:0x014e, B:56:0x0151, B:52:0x0140, B:24:0x007f, B:31:0x00b2, B:27:0x0092), top: B:82:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x0182  */
        /* JADX WARN: Code duplicated, block: B:59:0x0183  */
        /* JADX WARN: Code duplicated, block: B:62:0x0195 A[Catch: all -> 0x002e, TryCatch #2 {all -> 0x002e, blocks: (B:9:0x0022, B:70:0x01f2, B:72:0x01f6, B:73:0x01f9, B:16:0x0045, B:60:0x0184, B:62:0x0195, B:65:0x01a5, B:64:0x019e, B:53:0x014a, B:55:0x014e, B:56:0x0151, B:52:0x0140, B:24:0x007f, B:31:0x00b2, B:27:0x0092), top: B:82:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:64:0x019e A[Catch: all -> 0x002e, TryCatch #2 {all -> 0x002e, blocks: (B:9:0x0022, B:70:0x01f2, B:72:0x01f6, B:73:0x01f9, B:16:0x0045, B:60:0x0184, B:62:0x0195, B:65:0x01a5, B:64:0x019e, B:53:0x014a, B:55:0x014e, B:56:0x0151, B:52:0x0140, B:24:0x007f, B:31:0x00b2, B:27:0x0092), top: B:82:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:68:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:72:0x01f6 A[Catch: all -> 0x002e, TryCatch #2 {all -> 0x002e, blocks: (B:9:0x0022, B:70:0x01f2, B:72:0x01f6, B:73:0x01f9, B:16:0x0045, B:60:0x0184, B:62:0x0195, B:65:0x01a5, B:64:0x019e, B:53:0x014a, B:55:0x014e, B:56:0x0151, B:52:0x0140, B:24:0x007f, B:31:0x00b2, B:27:0x0092), top: B:82:0x0010 }] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objDUI84;
            VPCChatHome vPCChatHome;
            Context context;
            Ref.BooleanRef booleanRef;
            p217h2.IMpOqqn iMpOqqn;
            Ref.BooleanRef booleanRef2;
            Object objZPJpxWz;
            Ref.BooleanRef booleanRef3;
            VPCChatHome vPCChatHome2;
            p217h2.IMpOqqn iMpOqqn2;
            Object objYxejkub;
            VPCChatHome vPCChatHome3;
            HomeResponse homeResponse;
            String uiType;
            HomeResponse homeResponse2;
            String uiType2;
            com.paytm.android.chat.managers.file.MY3jR mY3jR;
            Ref.BooleanRef booleanRef4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    VPCChatHome vPCChatHome4 = VPCChatHome.this;
                    Context context2 = this.$context;
                    Result.Companion companion = Result.INSTANCE;
                    kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY = p310k3.MY3jR.aXYSYCVY();
                    MY3jR mY3jR2 = new MY3jR(vPCChatHome4, null);
                    this.L$0 = vPCChatHome4;
                    this.L$1 = context2;
                    this.L$2 = qLaNltKD;
                    this.label = 1;
                    objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, mY3jR2, this);
                    if (objDUI84 != coroutine_suspended) {
                        vPCChatHome = vPCChatHome4;
                        context = context2;
                    }
                    return coroutine_suspended;
                }
                if (i10 == 1) {
                    Context context3 = (Context) this.L$1;
                    VPCChatHome vPCChatHome5 = (VPCChatHome) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    vPCChatHome = vPCChatHome5;
                    context = context3;
                    objDUI84 = obj;
                } else {
                    if (i10 == 2) {
                        booleanRef2 = (Ref.BooleanRef) this.L$3;
                        iMpOqqn = (p217h2.IMpOqqn) this.L$2;
                        context = (Context) this.L$1;
                        vPCChatHome = (VPCChatHome) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            objZPJpxWz = ((Result) obj).getValue();
                            if (Result.m435isFailureimpl(objZPJpxWz)) {
                                objZPJpxWz = null;
                            }
                            homeResponse = (HomeResponse) objZPJpxWz;
                            if (homeResponse != null) {
                                SFUtils sFUtils = SFUtils.INSTANCE;
                                if (p497q7.LNd998w.e13FQ6().booleanValue()) {
                                    uiType = SFUIType.UI_TYPE_DARK.getUiType();
                                } else {
                                    uiType = SFUIType.UI_TYPE_V1.getUiType();
                                }
                                SanitizedResponseModel sanitizedResponse$default = SFUtils.getSanitizedResponse$default(sFUtils, homeResponse, true, null, 0, null, null, null, null, null, false, new VRequestModel(uiType, false, null, null, 6, null), 1020, null);
                                booleanRef2.element = false;
                                vPCChatHome.nMgzJAb(iMpOqqn.getStatus(), sanitizedResponse$default);
                                vPCChatHome.wbdsoq(sanitizedResponse$default);
                            }
                            Result.m429constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            th = th2;
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m429constructorimpl(ResultKt.createFailure(th));
                        }
                        booleanRef3 = booleanRef2;
                        vPCChatHome2 = vPCChatHome;
                        iMpOqqn2 = iMpOqqn;
                        if (booleanRef3.element) {
                            vPCChatHome2.qIyFhFZs();
                        }
                        HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("user_id", p497q7.LNd998w.gOqrBax(context)));
                        com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8 = vPCChatHome2.repository;
                        String url = iMpOqqn2.getUrl();
                        CJRCommonNetworkCall.UserFacing userFacing = CJRCommonNetworkCall.UserFacing.USER_FACING;
                        this.L$0 = vPCChatHome2;
                        this.L$1 = iMpOqqn2;
                        this.L$2 = booleanRef3;
                        this.L$3 = null;
                        this.label = 3;
                        objYxejkub = rfq3aa8.yxejkub(url, userFacing, "ChatChannelListing", mapHashMapOf, this);
                        if (objYxejkub == coroutine_suspended) {
                            vPCChatHome3 = vPCChatHome2;
                            homeResponse2 = (HomeResponse) objYxejkub;
                            SFUtils sFUtils2 = SFUtils.INSTANCE;
                            if (p497q7.LNd998w.e13FQ6().booleanValue()) {
                                uiType2 = SFUIType.UI_TYPE_DARK.getUiType();
                            } else {
                                uiType2 = SFUIType.UI_TYPE_V1.getUiType();
                            }
                            SanitizedResponseModel sanitizedResponse$default2 = SFUtils.getSanitizedResponse$default(sFUtils2, homeResponse2, false, null, 0, null, null, null, null, null, false, new VRequestModel(uiType2, false, null, null, 6, null), 1020, null);
                            booleanRef3.element = false;
                            vPCChatHome3.pOWyalWZ(sanitizedResponse$default2);
                            vPCChatHome3.nMgzJAb(iMpOqqn2.getStatus(), sanitizedResponse$default2);
                            vPCChatHome3.wbdsoq(sanitizedResponse$default2);
                            mY3jR = vPCChatHome3.fileCacheManager;
                            this.L$0 = vPCChatHome3;
                            this.L$1 = booleanRef3;
                            this.L$2 = null;
                            this.label = 4;
                            if (mY3jR.uTIfLNK0("c_ads_bb_sf", homeResponse2, this) != coroutine_suspended) {
                                booleanRef4 = booleanRef3;
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i10 == 3) {
                        Ref.BooleanRef booleanRef5 = (Ref.BooleanRef) this.L$2;
                        p217h2.IMpOqqn iMpOqqn3 = (p217h2.IMpOqqn) this.L$1;
                        VPCChatHome vPCChatHome6 = (VPCChatHome) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        booleanRef3 = booleanRef5;
                        iMpOqqn2 = iMpOqqn3;
                        vPCChatHome3 = vPCChatHome6;
                        objYxejkub = obj;
                        homeResponse2 = (HomeResponse) objYxejkub;
                        SFUtils sFUtils3 = SFUtils.INSTANCE;
                        if (p497q7.LNd998w.e13FQ6().booleanValue()) {
                            uiType2 = SFUIType.UI_TYPE_DARK.getUiType();
                        } else {
                            uiType2 = SFUIType.UI_TYPE_V1.getUiType();
                        }
                        SanitizedResponseModel sanitizedResponse$default3 = SFUtils.getSanitizedResponse$default(sFUtils3, homeResponse2, false, null, 0, null, null, null, null, null, false, new VRequestModel(uiType2, false, null, null, 6, null), 1020, null);
                        booleanRef3.element = false;
                        vPCChatHome3.pOWyalWZ(sanitizedResponse$default3);
                        vPCChatHome3.nMgzJAb(iMpOqqn2.getStatus(), sanitizedResponse$default3);
                        vPCChatHome3.wbdsoq(sanitizedResponse$default3);
                        mY3jR = vPCChatHome3.fileCacheManager;
                        this.L$0 = vPCChatHome3;
                        this.L$1 = booleanRef3;
                        this.L$2 = null;
                        this.label = 4;
                        if (mY3jR.uTIfLNK0("c_ads_bb_sf", homeResponse2, this) != coroutine_suspended) {
                            booleanRef4 = booleanRef3;
                        }
                        return coroutine_suspended;
                    }
                    if (i10 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    booleanRef4 = (Ref.BooleanRef) this.L$1;
                    vPCChatHome3 = (VPCChatHome) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    ((Result) obj).getValue();
                }
                booleanRef = booleanRef4;
                vPCChatHome = vPCChatHome3;
                if (booleanRef.element) {
                    vPCChatHome.qIyFhFZs();
                }
                Result.m429constructorimpl(Unit.INSTANCE);
                return Unit.INSTANCE;
                p217h2.IMpOqqn iMpOqqn4 = (p217h2.IMpOqqn) objDUI84;
                booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                if (iMpOqqn4 != null) {
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        com.paytm.android.chat.managers.file.MY3jR mY3jR3 = vPCChatHome.fileCacheManager;
                        this.L$0 = vPCChatHome;
                        this.L$1 = context;
                        this.L$2 = iMpOqqn4;
                        this.L$3 = booleanRef;
                        this.label = 2;
                        objZPJpxWz = mY3jR3.zPJpxWz("c_ads_bb_sf", this);
                        if (objZPJpxWz != coroutine_suspended) {
                            iMpOqqn = iMpOqqn4;
                            booleanRef2 = booleanRef;
                            if (Result.m435isFailureimpl(objZPJpxWz)) {
                                objZPJpxWz = null;
                            }
                            homeResponse = (HomeResponse) objZPJpxWz;
                            if (homeResponse != null) {
                                SFUtils sFUtils4 = SFUtils.INSTANCE;
                                if (p497q7.LNd998w.e13FQ6().booleanValue()) {
                                    uiType = SFUIType.UI_TYPE_DARK.getUiType();
                                } else {
                                    uiType = SFUIType.UI_TYPE_V1.getUiType();
                                }
                                SanitizedResponseModel sanitizedResponse$default4 = SFUtils.getSanitizedResponse$default(sFUtils4, homeResponse, true, null, 0, null, null, null, null, null, false, new VRequestModel(uiType, false, null, null, 6, null), 1020, null);
                                booleanRef2.element = false;
                                vPCChatHome.nMgzJAb(iMpOqqn.getStatus(), sanitizedResponse$default4);
                                vPCChatHome.wbdsoq(sanitizedResponse$default4);
                            }
                            Result.m429constructorimpl(Unit.INSTANCE);
                            booleanRef3 = booleanRef2;
                            vPCChatHome2 = vPCChatHome;
                            iMpOqqn2 = iMpOqqn;
                            if (booleanRef3.element) {
                                vPCChatHome2.qIyFhFZs();
                            }
                            HashMap mapHashMapOf2 = MapsKt.hashMapOf(TuplesKt.to("user_id", p497q7.LNd998w.gOqrBax(context)));
                            com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa9 = vPCChatHome2.repository;
                            String url2 = iMpOqqn2.getUrl();
                            CJRCommonNetworkCall.UserFacing userFacing2 = CJRCommonNetworkCall.UserFacing.USER_FACING;
                            this.L$0 = vPCChatHome2;
                            this.L$1 = iMpOqqn2;
                            this.L$2 = booleanRef3;
                            this.L$3 = null;
                            this.label = 3;
                            objYxejkub = rfq3aa9.yxejkub(url2, userFacing2, "ChatChannelListing", mapHashMapOf2, this);
                            if (objYxejkub == coroutine_suspended) {
                                vPCChatHome3 = vPCChatHome2;
                                homeResponse2 = (HomeResponse) objYxejkub;
                                SFUtils sFUtils5 = SFUtils.INSTANCE;
                                if (p497q7.LNd998w.e13FQ6().booleanValue()) {
                                    uiType2 = SFUIType.UI_TYPE_DARK.getUiType();
                                } else {
                                    uiType2 = SFUIType.UI_TYPE_V1.getUiType();
                                }
                                SanitizedResponseModel sanitizedResponse$default5 = SFUtils.getSanitizedResponse$default(sFUtils5, homeResponse2, false, null, 0, null, null, null, null, null, false, new VRequestModel(uiType2, false, null, null, 6, null), 1020, null);
                                booleanRef3.element = false;
                                vPCChatHome3.pOWyalWZ(sanitizedResponse$default5);
                                vPCChatHome3.nMgzJAb(iMpOqqn2.getStatus(), sanitizedResponse$default5);
                                vPCChatHome3.wbdsoq(sanitizedResponse$default5);
                                mY3jR = vPCChatHome3.fileCacheManager;
                                this.L$0 = vPCChatHome3;
                                this.L$1 = booleanRef3;
                                this.L$2 = null;
                                this.label = 4;
                                if (mY3jR.uTIfLNK0("c_ads_bb_sf", homeResponse2, this) != coroutine_suspended) {
                                    booleanRef4 = booleanRef3;
                                    booleanRef = booleanRef4;
                                    vPCChatHome = vPCChatHome3;
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        iMpOqqn = iMpOqqn4;
                        booleanRef2 = booleanRef;
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m429constructorimpl(ResultKt.createFailure(th));
                    }
                    return coroutine_suspended;
                }
                if (booleanRef.element) {
                    vPCChatHome.qIyFhFZs();
                }
                Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                Result.Companion companion5 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th4));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        int label;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new W7Cnq5(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            T2.MY3jR.eszJ2B0a.dUI84();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XR9Xco extends SuspendLambda implements Function2 {
        final /* synthetic */ List<String> $customTypes;
        int label;
        final /* synthetic */ VPCChatHome this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XR9Xco(List<String> list, VPCChatHome vPCChatHome, Continuation<? super XR9Xco> continuation) {
            super(2, continuation);
            this.$customTypes = list;
            this.this$0 = vPCChatHome;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new XR9Xco(this.$customTypes, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            T2.MY3jR mY3jR = T2.MY3jR.eszJ2B0a;
            mY3jR.ceTXybVl();
            Objects.toString(this.$customTypes);
            List listEmptyList = this.$customTypes.isEmpty() ? CollectionsKt.emptyList() : CollectionsKt.listOf(new com.paytm.android.chat.utils.LksRT6("all", null, this.this$0.lfkSI(this.$customTypes), Intrinsics.areEqual(this.this$0.configStore.ajI4U().getEnableOnHome(), Boxing.boxBoolean(true))));
            listEmptyList.size();
            mY3jR.rCZ0V(listEmptyList.size());
            this.this$0.mdZSo(new Y2.XbU7b.AAnYcst(listEmptyList, true, true));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XR9Xco) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
        public final /* synthetic */ VPCChatHome vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
            public final /* synthetic */ VPCChatHome vo5p9AUA;

            /* JADX INFO: renamed from: com.paytm.android.chat.viewmodels.VPCChatHome$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1056MY3jR extends ContinuationImpl {
                Object L$0;
                int label;
                /* synthetic */ Object result;

                public C1056MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, VPCChatHome vPCChatHome) {
                this.njNibPNp = jqavh;
                this.vo5p9AUA = vPCChatHome;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1056MY3jR c1056MY3jR;
                if (continuation instanceof C1056MY3jR) {
                    c1056MY3jR = (C1056MY3jR) continuation;
                    int i10 = c1056MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1056MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1056MY3jR = new C1056MY3jR(continuation);
                    }
                } else {
                    c1056MY3jR = new C1056MY3jR(continuation);
                }
                Object obj2 = c1056MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1056MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    androidx.paging.CWlPQz9u cWlPQz9uELbhX59K = androidx.paging.Kuh1mAB7.eLbhX59K(androidx.paging.Kuh1mAB7.zDWsfFRp((androidx.paging.CWlPQz9u) obj, this.vo5p9AUA.new GU39Hcg(null)), null, new HicDZW(null), 1, null);
                    c1056MY3jR.label = 1;
                    if (jqavh.emit(cWlPQz9uELbhX59K, c1056MY3jR) == coroutine_suspended) {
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

        public XbU7b(kotlinx.coroutines.flow.HicDZW hicDZW, VPCChatHome vPCChatHome) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = vPCChatHome;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPCChatHome(com.paytm.android.chat.data.repository.RFQ3AA8 repository, com.paytm.android.chat.managers.syncing.MY3jR syncmanager, com.paytm.android.chat.managers.connectivity.HicDZW nexusManager, R2.N1vNRFSd pulseEventHelper, com.paytm.android.chat.data.MY3jR configStore, com.paytm.android.chat.managers.file.MY3jR fileCacheManager, com.paytm.android.chat.usecase.channel.UvR31Td refreshChannelUseCase, S2.MY3jR sessionManager, com.paytm.android.chat.usecase.channel.Gyx10a pinUnPinUseCase, p126e3.LNd998w utilityUseCase, com.paytm.android.chat.usecase.LNd998w groupOperationUseCase, com.paytm.android.chat.usecase.groups.SFMiYa groupChannelDetailsParsingUseCase, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR sharedPrefs, com.paytm.android.chat.usecase.messaging.MY3jR daakRolloutUseCase, kotlinx.coroutines.UjGBKKw defaultDispatcher, kotlinx.coroutines.UjGBKKw ioDispatcher, com.paytm.android.chat.AAnYcst communicator) {
        super(communicator);
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(syncmanager, "syncmanager");
        Intrinsics.checkNotNullParameter(nexusManager, "nexusManager");
        Intrinsics.checkNotNullParameter(pulseEventHelper, "pulseEventHelper");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(fileCacheManager, "fileCacheManager");
        Intrinsics.checkNotNullParameter(refreshChannelUseCase, "refreshChannelUseCase");
        Intrinsics.checkNotNullParameter(sessionManager, "sessionManager");
        Intrinsics.checkNotNullParameter(pinUnPinUseCase, "pinUnPinUseCase");
        Intrinsics.checkNotNullParameter(utilityUseCase, "utilityUseCase");
        Intrinsics.checkNotNullParameter(groupOperationUseCase, "groupOperationUseCase");
        Intrinsics.checkNotNullParameter(groupChannelDetailsParsingUseCase, "groupChannelDetailsParsingUseCase");
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        Intrinsics.checkNotNullParameter(daakRolloutUseCase, "daakRolloutUseCase");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.repository = repository;
        this.syncmanager = syncmanager;
        this.nexusManager = nexusManager;
        this.pulseEventHelper = pulseEventHelper;
        this.configStore = configStore;
        this.fileCacheManager = fileCacheManager;
        this.refreshChannelUseCase = refreshChannelUseCase;
        this.sessionManager = sessionManager;
        this.pinUnPinUseCase = pinUnPinUseCase;
        this.utilityUseCase = utilityUseCase;
        this.groupOperationUseCase = groupOperationUseCase;
        this.groupChannelDetailsParsingUseCase = groupChannelDetailsParsingUseCase;
        this.sharedPrefs = sharedPrefs;
        this.daakRolloutUseCase = daakRolloutUseCase;
        this.defaultDispatcher = defaultDispatcher;
        this.ioDispatcher = ioDispatcher;
        this.selectChannelsMap = new HashMap();
        this.compositeDisposable = new Ra.AAnYcst();
        this.shouldApplyPayFilter = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.viewmodels.KpPYc30
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(VPCChatHome.mVyDwN(this.njNibPNp));
            }
        });
        this.pagingSources = new ArrayList();
        this.isInDaakRollout = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.viewmodels.FtRxP0tp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(VPCChatHome.kD6QDVn(this.njNibPNp));
            }
        });
        this.tabFilters = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.viewmodels.PNhZ1c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPCChatHome.ahGz5t(this.njNibPNp);
            }
        });
        this.allCustomTypes = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.viewmodels.VaiTyLF
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPCChatHome.mnnFu(this.njNibPNp);
            }
        });
        c8t6q();
        mdZSo(new Y2.XbU7b.C0240XbU7b(true));
        cSLNcU();
        this.customTypesForSearch = LazyKt.lazy(new Function0() { // from class: com.paytm.android.chat.viewmodels.ROakya
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPCChatHome.mpAwBV(this.njNibPNp);
            }
        });
    }

    public static final List ahGz5t(VPCChatHome vPCChatHome) {
        boolean zHLnhOuCL = vPCChatHome.hLnhOuCL();
        com.paytm.android.chat.data.MY3jR mY3jR = vPCChatHome.configStore;
        return zHLnhOuCL ? mY3jR.u4hrVG5i() : mY3jR.gOqrBax();
    }

    public static final boolean kD6QDVn(VPCChatHome vPCChatHome) {
        return vPCChatHome.daakRolloutUseCase.eLbhX59K();
    }

    public static final boolean mVyDwN(VPCChatHome vPCChatHome) {
        return CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(ChannelPayFilter.ANYWHERE.getValue()), Integer.valueOf(ChannelPayFilter.CHAT.getValue())}).contains(Integer.valueOf(vPCChatHome.configStore.r5PETn().getApplyFilter()));
    }

    public static final List mnnFu(VPCChatHome vPCChatHome) {
        List listJG8vLKI = vPCChatHome.jG8vLKI();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listJG8vLKI.iterator();
        while (it2.hasNext()) {
            CollectionsKt.addAll(arrayList, ((HomeTabFilter) it2.next()).getCustomTypeList());
        }
        return CollectionsKt.distinct(arrayList);
    }

    public static final HashSet mpAwBV(VPCChatHome vPCChatHome) {
        List listJG8vLKI = vPCChatHome.jG8vLKI();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = listJG8vLKI.iterator();
        while (it2.hasNext()) {
            List<String> customTypeList = ((HomeTabFilter) it2.next()).getCustomTypeList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(customTypeList, 10));
            Iterator<T> it3 = customTypeList.iterator();
            while (it3.hasNext()) {
                ChannelCustomType.Custom custom = ChannelCustomType.INSTANCE.custom((String) it3.next());
                Intrinsics.checkNotNull(custom, "null cannot be cast to non-null type net.one97.paytm.common.entity.chat.content.model.ChannelCustomType");
                arrayList2.add(custom);
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        return CollectionsKt.toHashSet(arrayList);
    }

    public static final androidx.paging.ECK8f nuVNgEgU(VPCChatHome vPCChatHome, List list) {
        Map mapEmptyMap;
        androidx.paging.ECK8f eCK8fEszJ2B0a = com.paytm.android.chat.data.repository.RFQ3AA8.MY3jR.eszJ2B0a(vPCChatHome.repository, list, IntCompanionObject.MAX_VALUE, 30, false, vPCChatHome.xh7Miikf(), -1L, true, false, false, 256, null);
        ConcurrentMap concurrentMap = vPCChatHome.adsMap;
        if (concurrentMap != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : concurrentMap.entrySet()) {
                if (((MY3jR) entry.getKey()).aXYSYCVY() == 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                mapEmptyMap.put(Integer.valueOf(((MY3jR) entry2.getKey()).eszJ2B0a()), entry2.getValue());
            }
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        com.paytm.android.chat.utils.pagingsource.LNd998w lNd998w = new com.paytm.android.chat.utils.pagingsource.LNd998w(eCK8fEszJ2B0a, mapEmptyMap);
        vPCChatHome.pagingSources.add(lNd998w);
        return lNd998w;
    }

    public static final String rJf1uA1G(VPCChatHome vPCChatHome, String sbId) {
        Intrinsics.checkNotNullParameter(sbId, "sbId");
        return (String) kotlinx.coroutines.JQAVH.aXYSYCVY(null, vPCChatHome.new AXWzg4r(sbId, null), 1, null);
    }

    public final void aJzbOa5L(boolean shouldPin, HashMap selectedChannels) {
        q621agW(this.ioDispatcher, new LNd998w(shouldPin, selectedChannels, null));
    }

    public final void b1ka9() {
        q621agW(this.ioDispatcher, new Jg4Z0Io9(null));
    }

    public final boolean bxY7oY(String customType) {
        BusinessTagConfig businessTagConfig;
        return (customType == null || (businessTagConfig = this.businessTagConfig) == null || !Intrinsics.areEqual(businessTagConfig.getEnabled(), Boolean.TRUE) || businessTagConfig.getCustomTypes() == null || (!businessTagConfig.getCustomTypes().contains(customType) && !Intrinsics.areEqual(customType, ChannelCustomType.Types.P2C.STORE))) ? false : true;
    }

    public final void c8t6q() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.CuakH3s9.eszJ2B0a(this), this.ioDispatcher, null, new NUIvmoc(null), 2, null);
    }

    public final void cC1u7() {
        T2.MY3jR.eszJ2B0a.iQPti();
    }

    public final void cSLNcU() {
        q621agW(this.ioDispatcher, new U080F(null));
    }

    /* JADX INFO: renamed from: e6rmnLZn, reason: from getter */
    public final int getTotalUnReadMsgCount() {
        return this.totalUnReadMsgCount;
    }

    public final void eeLOeo0r() {
        T2.MY3jR.eszJ2B0a.egsKh();
    }

    public final void ewis9() {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.observeChatStatusJob;
        if (iDClkQ0 != null) {
            kotlinx.coroutines.IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
    }

    public final boolean hLnhOuCL() {
        return ((Boolean) this.isInDaakRollout.getValue()).booleanValue();
    }

    public final List j7Fl83() {
        return (List) this.allCustomTypes.getValue();
    }

    public final List jG8vLKI() {
        return (List) this.tabFilters.getValue();
    }

    public final void l7N8t(String uriString) {
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        if (StringsKt.isBlank(uriString)) {
            return;
        }
        try {
            Uri uri = Uri.parse(uriString);
            if (uri == null) {
                return;
            }
            ytuWpJ(uri);
        } catch (Exception unused) {
        }
    }

    public final com.paytm.android.chat.utils.ZKBAd lfkSI(final List channelCustomTypes) {
        kotlinx.coroutines.flow.AliKj1I aliKj1IAXYSYCVY = kotlinx.coroutines.flow.RNKsLmd.aXYSYCVY(1, 0, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 2, null);
        kotlinx.coroutines.flow.HicDZW hicDZWRjljd6i = kotlinx.coroutines.flow.Lx1jI.rjljd6i(new Bv3FS(aliKj1IAXYSYCVY, null));
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(androidx.paging.XbU7b.eszJ2B0a(kotlinx.coroutines.flow.Lx1jI.m7KrVcu(new XbU7b(kotlinx.coroutines.flow.Lx1jI.hOK23P5(new androidx.paging.QLaNltKD(new androidx.paging.YcaGN(30, 90, true, 0, 0, 300, 24, null), null, new Function0() { // from class: com.paytm.android.chat.viewmodels.CPitRVD
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPCChatHome.nuVNgEgU(this.njNibPNp, channelCustomTypes);
            }
        }, 2, null).eszJ2B0a(), new W7Cnq5(null)), this), new JQAVH(null)), androidx.lifecycle.CuakH3s9.eszJ2B0a(this)), new Lx1jI(aliKj1IAXYSYCVY, null)), androidx.lifecycle.CuakH3s9.eszJ2B0a(this));
        return new com.paytm.android.chat.utils.ZKBAd(hicDZWRjljd6i, 0);
    }

    public final void m9CVKvQy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        getChatCommunicator().sMxPLer(context, new MPDSearchConfig("chat-home-screen", "chat-home-screen", ywA25jds(), true, this.utilityUseCase.getString(com.paytm.android.chat.LksRT6.chat_search_bar_hint), false, false, null, null, null, false, true, new MPCChatSourceTracker("chatSearchScreen", CJRCommonNetworkCall.VerticalId.CHAT, null, null, 12, null), "chatHomeScreen", "", this.utilityUseCase.getString(com.paytm.android.chat.LksRT6.chat_search_title), 1920, null));
    }

    public final void mVdmkF(List customTypes) {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.observeChannelsCountJob;
        if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
            this.observeChannelsCountJob = q621agW(this.ioDispatcher, new H8UuVVi(customTypes, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, h2.VI3TfJlk] */
    /* JADX WARN: Type inference failed for: r2v12, types: [T, h2.VI3TfJlk] */
    /* JADX WARN: Type inference failed for: r2v14, types: [T, h2.VI3TfJlk] */
    /* JADX WARN: Type inference failed for: r2v16, types: [T, h2.VI3TfJlk] */
    /* JADX WARN: Type inference failed for: r2v19, types: [T, h2.VI3TfJlk] */
    /* JADX WARN: Type inference failed for: r2v9, types: [T, h2.VI3TfJlk] */
    /* JADX WARN: Type inference failed for: r9v6, types: [T, h2.VI3TfJlk] */
    public final Object mam7B(p672w2.U080F u080f, Continuation continuation) {
        O5Z56VT6 o5z56vt6;
        Ref.ObjectRef objectRef;
        p672w2.U080F u080f2;
        MPCMessagePreview mPCMessagePreview;
        Ref.ObjectRef objectRef2;
        p672w2.U080F u080f3 = u080f;
        if (continuation instanceof O5Z56VT6) {
            o5z56vt6 = (O5Z56VT6) continuation;
            int i10 = o5z56vt6.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                o5z56vt6.label = i10 - Integer.MIN_VALUE;
            } else {
                o5z56vt6 = new O5Z56VT6(continuation);
            }
        } else {
            o5z56vt6 = new O5Z56VT6(continuation);
        }
        Object obj = o5z56vt6.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = o5z56vt6.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zJwHWK = u080f3.jwHWK();
            boolean zD3penA = AppUtilKt.d3penA(u080f3.yiLiUsMh());
            MPCMessagePreview mPCMessagePreviewYiLiUsMh = u080f3.yiLiUsMh();
            String strZDWsfFRp = null;
            com.paytm.android.chat.utils.AfGFIA afGFIAGOqrBax = AppUtilKt.gOqrBax(zJwHWK, zD3penA, mPCMessagePreviewYiLiUsMh != null ? Boxing.boxLong(mPCMessagePreviewYiLiUsMh.getMsgPreviewTimeStamp()) : null, this.configStore.eszJ2B0a(), 0L, 16, null);
            objectRef = new Ref.ObjectRef();
            objectRef.element = new p217h2.VI3TfJlk(u080f3.myMyVU(), u080f3.aB0u11(), u080f3.e13FQ6(), u080f3.oG3PNj().oyaOvpOs(null), hLnhOuCL() ? 0 : u080f3.rE2D9ww(), u080f3.jwHWK(), u080f3.ydGaB1bU(), null, u080f3.yiLiUsMh(), null, true, afGFIAGOqrBax == com.paytm.android.chat.utils.AfGFIA.IDENTIFIER ? u080f3.iQPti() : null);
            if (afGFIAGOqrBax == com.paytm.android.chat.utils.AfGFIA.PIN_SUBTITLE) {
                Long lD3penA = u080f3.d3penA();
                u080f3.ixFdeR(this.utilityUseCase.mTWLV(u080f3.fIz14cTt()));
                if (lD3penA != null && lD3penA.longValue() != 0) {
                    strZDWsfFRp = com.paytm.android.chat.utils.NUIvmoc.zDWsfFRp(lD3penA.longValue());
                }
                u080f3.rxiMtKDl(strZDWsfFRp);
                objectRef.element = p217h2.VI3TfJlk.aXYSYCVY((p217h2.VI3TfJlk) objectRef.element, null, null, null, null, 0, false, null, u080f3.f4bPf(), null, u080f3.qCP0O(), false, null, 3455, null);
            } else {
                MPCMessagePreview mPCMessagePreviewYiLiUsMh2 = u080f3.yiLiUsMh();
                if (mPCMessagePreviewYiLiUsMh2 != null) {
                    if (u080f3.gGesuy64()) {
                        if (Intrinsics.areEqual("GROUP_ADMM", mPCMessagePreviewYiLiUsMh2.getCustomType())) {
                            String previewText = mPCMessagePreviewYiLiUsMh2.getPreviewText();
                            mPCMessagePreviewYiLiUsMh2.setPreviewText(u080f3.cNOKsX(previewText != null ? previewText : ""));
                            u080f3.k85yoboL(mPCMessagePreviewYiLiUsMh2);
                            objectRef.element = p217h2.VI3TfJlk.aXYSYCVY((p217h2.VI3TfJlk) objectRef.element, null, null, null, null, 0, false, null, null, mPCMessagePreviewYiLiUsMh2, null, false, null, 3839, null);
                        } else {
                            String senderId = mPCMessagePreviewYiLiUsMh2.getSenderId();
                            if (senderId == null || senderId.length() == 0 || Intrinsics.areEqual(this.sharedPrefs.getUserId(), senderId)) {
                                MPCMessagePreview mPCMessagePreviewYiLiUsMh3 = u080f3.yiLiUsMh();
                                if (mPCMessagePreviewYiLiUsMh3 != null) {
                                    mPCMessagePreviewYiLiUsMh3.setSenderName("You : ");
                                }
                            } else {
                                com.paytm.android.chat.utils.GU39Hcg gU39Hcg = com.paytm.android.chat.utils.GU39Hcg.eszJ2B0a;
                                String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(u080f3.oG3PNj().oZ7qYn(senderId));
                                if (strGA0EO == null) {
                                    strGA0EO = "Member";
                                }
                                String strDUI84 = gU39Hcg.dUI84(strGA0EO);
                                MPCMessagePreview mPCMessagePreviewYiLiUsMh4 = u080f3.yiLiUsMh();
                                if (mPCMessagePreviewYiLiUsMh4 != null) {
                                    mPCMessagePreviewYiLiUsMh4.setSenderName(strDUI84 + " : ");
                                }
                            }
                            kotlinx.coroutines.UjGBKKw ujGBKKw = this.ioDispatcher;
                            JmXmcSi jmXmcSi = new JmXmcSi(null);
                            o5z56vt6.L$0 = u080f3;
                            o5z56vt6.L$1 = objectRef;
                            o5z56vt6.L$2 = mPCMessagePreviewYiLiUsMh2;
                            o5z56vt6.label = 1;
                            Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, jmXmcSi, o5z56vt6);
                            if (objDUI84 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            u080f2 = u080f3;
                            mPCMessagePreview = mPCMessagePreviewYiLiUsMh2;
                            obj = objDUI84;
                            objectRef2 = objectRef;
                        }
                    } else if (Intrinsics.areEqual(mPCMessagePreviewYiLiUsMh2.getCustomType(), "TRANSFER")) {
                        if (AppUtilKt.baBvqf(mPCMessagePreviewYiLiUsMh2.getMsgPreviewTimeStamp(), Boxing.boxInt(mPCMessagePreviewYiLiUsMh2.getTxnStatus()))) {
                            p126e3.LNd998w lNd998w = this.utilityUseCase;
                            int i12 = com.paytm.android.chat.LksRT6.chat_payment_failure_preview_sender;
                            String amount = mPCMessagePreviewYiLiUsMh2.getAmount();
                            MPCMessagePreview mPCMessagePreview2 = new MPCMessagePreview(0L, mPCMessagePreviewYiLiUsMh2.getMsgIdStr(), "TRANSFER_FAIL", mPCMessagePreviewYiLiUsMh2.getSenderId(), mPCMessagePreviewYiLiUsMh2.getStatus(), lNd998w.q1ORKN(i12, amount != null ? amount : ""), MPCPreviewDrawable.FAIL, mPCMessagePreviewYiLiUsMh2.getMsgPreviewTimeStamp(), mPCMessagePreviewYiLiUsMh2.getUpdatedAt(), mPCMessagePreviewYiLiUsMh2.getMessagePayStatus(), mPCMessagePreviewYiLiUsMh2.isMessageHidden(), 1, null);
                            mPCMessagePreview2.setTxnStatus(1);
                            objectRef.element = p217h2.VI3TfJlk.aXYSYCVY((p217h2.VI3TfJlk) objectRef.element, null, null, null, null, 0, false, null, null, mPCMessagePreview2, null, false, null, 3839, null);
                        }
                    } else if (hLnhOuCL() && !Intrinsics.areEqual(mPCMessagePreviewYiLiUsMh2.getCustomType(), "TRANSFER_FAIL")) {
                        objectRef.element = p217h2.VI3TfJlk.aXYSYCVY((p217h2.VI3TfJlk) objectRef.element, null, null, null, null, 0, false, null, null, new MPCMessagePreview(0L, mPCMessagePreviewYiLiUsMh2.getMsgIdStr(), mPCMessagePreviewYiLiUsMh2.getCustomType(), mPCMessagePreviewYiLiUsMh2.getSenderId(), ChatMessageState.UNKNOWN, this.utilityUseCase.mTWLV(u080f3.fIz14cTt()), MPCPreviewDrawable.NONE, mPCMessagePreviewYiLiUsMh2.getMsgPreviewTimeStamp(), null, mPCMessagePreviewYiLiUsMh2.getMessagePayStatus(), mPCMessagePreviewYiLiUsMh2.isMessageHidden(), 1, null), null, false, null, 3839, null);
                    } else if (Intrinsics.areEqual(mPCMessagePreviewYiLiUsMh2.getCustomType(), "dk_txt")) {
                        objectRef.element = p217h2.VI3TfJlk.aXYSYCVY((p217h2.VI3TfJlk) objectRef.element, null, null, null, null, 0, false, null, null, new MPCMessagePreview(0L, mPCMessagePreviewYiLiUsMh2.getMsgIdStr(), mPCMessagePreviewYiLiUsMh2.getCustomType(), mPCMessagePreviewYiLiUsMh2.getSenderId(), ChatMessageState.UNKNOWN, this.utilityUseCase.mTWLV(u080f3.fIz14cTt()), MPCPreviewDrawable.NONE, mPCMessagePreviewYiLiUsMh2.getMsgPreviewTimeStamp(), mPCMessagePreviewYiLiUsMh2.getUpdatedAt(), mPCMessagePreviewYiLiUsMh2.getMessagePayStatus(), mPCMessagePreviewYiLiUsMh2.isMessageHidden(), 1, null), null, false, null, 3839, null);
                    }
                }
            }
            return new Pair(objectRef.element, u080f3);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mPCMessagePreview = (MPCMessagePreview) o5z56vt6.L$2;
        objectRef2 = (Ref.ObjectRef) o5z56vt6.L$1;
        p672w2.U080F u080f4 = (p672w2.U080F) o5z56vt6.L$0;
        ResultKt.throwOnFailure(obj);
        u080f2 = u080f4;
        TaggingSendbirdConfig taggingSendbirdConfig = (TaggingSendbirdConfig) obj;
        MPCMessagePreview mPCMessagePreviewYiLiUsMh5 = u080f2.yiLiUsMh();
        if (mPCMessagePreviewYiLiUsMh5 != null) {
            String previewText2 = mPCMessagePreview.getPreviewText();
            mPCMessagePreviewYiLiUsMh5.setPreviewText(p672w2.U080F.zgyCN88q(u080f2, previewText2 == null ? "" : previewText2, taggingSendbirdConfig, new Function1() { // from class: com.paytm.android.chat.viewmodels.BcXKTU
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VPCChatHome.rJf1uA1G(this.njNibPNp, (String) obj2);
                }
            }, null, null, 8, null).toString());
        }
        objectRef2.element = p217h2.VI3TfJlk.aXYSYCVY((p217h2.VI3TfJlk) objectRef2.element, null, null, null, null, 0, false, null, null, u080f2.yiLiUsMh(), null, false, null, 3839, null);
        objectRef = objectRef2;
        u080f3 = u080f2;
        return new Pair(objectRef.element, u080f3);
    }

    public final void mbqfW() {
        q621agW(this.ioDispatcher, new RFQ3AA8(null));
    }

    public final void mtvoSHYx(com.paytm.android.chat.usecase.channel.Bv3FS.AAnYcst result) {
        int i10 = 0;
        for (Object obj : result.eszJ2B0a()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            p672w2.U080F u080f = (p672w2.U080F) pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            R2.N1vNRFSd n1vNRFSd = this.pulseEventHelper;
            R2.W7Cnq5 w7Cnq5 = R2.W7Cnq5.PIN_CHAT_CLICK;
            String string = u080f.ceTXybVl().eszJ2B0a().toString();
            String strValueOf = String.valueOf(iIntValue);
            boolean z10 = true;
            String str = (u080f.rE2D9ww() != 0) + "|" + (u080f.yiLiUsMh() != null);
            if (result.eszJ2B0a().size() <= 1) {
                z10 = false;
            }
            n1vNRFSd.rjljd6i("chat-home-screen", w7Cnq5, string, strValueOf, str, String.valueOf(z10), String.valueOf(((DBPinnedChannelData) result.eLbhX59K().get(i10)).isPinned()), result.aXYSYCVY());
            i10 = i11;
        }
    }

    public final void nMgzJAb(boolean showAds, SanitizedResponseModel response) {
        Properties properties;
        List<View> rvWidgets = response.getRvWidgets();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : rvWidgets) {
            View view = (View) obj;
            MY3jR mY3jRXtQACAHT = xtQACAHT((view == null || (properties = view.getProperties()) == null) ? null : properties.getVerticalProperties());
            Object arrayList = linkedHashMap.get(mY3jRXtQACAHT);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(mY3jRXtQACAHT, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(linkedHashMap);
        this.adsMap = concurrentHashMap;
        if (showAds && (!concurrentHashMap.isEmpty())) {
            Iterator it2 = this.pagingSources.iterator();
            while (it2.hasNext()) {
                ((androidx.paging.ECK8f) it2.next()).ivfTYNl();
            }
        }
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        com.paytm.android.chat.Bv3FS.zDWsfFRp(this.compositeDisposable);
        super.onCleared();
    }

    public final void p9kPGd() {
        q621agW(this.defaultDispatcher, new IMpOqqn(null));
    }

    public final void pOWyalWZ(SanitizedResponseModel response) {
        Object next;
        Object objM429constructorimpl;
        Iterator<T> it2 = response.getRvWidgets().iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((View) next).getProperties().getCustomType(), "chatReferralHome"));
        View view = (View) next;
        if (view == null) {
            this.sharedPrefs.remove("ReferralOffer");
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            List<Item> items = view.getItems();
            Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
            Item item = (Item) CollectionsKt.firstOrNull((List) items);
            String itemSubtitle = item != null ? item.getItemSubtitle() : null;
            if (itemSubtitle == null || StringsKt.isBlank(itemSubtitle)) {
                throw new Exception("Subtitle is null or blank");
            }
            this.sharedPrefs.bsO5Vo("ReferralOffer", itemSubtitle);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                this.sharedPrefs.remove("ReferralOffer");
            }
            Result.m428boximpl(objM429constructorimpl);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void qIyFhFZs() {
        Item item = new Item();
        item.setmUrl(this.configStore.m7KrVcu() + "?utm_source=scan_and_pay&utm_medium=chat_home_cta");
        item.setmName("Scan QR");
        item.setmImageUrl("https://assetscdn1.paytm.com/images/catalog/view_item/1072752/1659437433093.png");
        Item item2 = new Item();
        item2.setmUrl("paytmmp://chat?featuretype=split");
        item2.setmName("Split bill");
        item2.setmImageUrl("https://assetscdn1.paytm.com/images/catalog/view_item/1072755/1659437555968.png");
        mdZSo(new Y2.XbU7b.JQAVH(CollectionsKt.listOf((Object[]) new Item[]{item, item2})));
    }

    public final String rFPiQv6(p217h2.VI3TfJlk channel) {
        MPCMessagePreview mPCMessagePreviewOsx7Pl0E = channel.osx7Pl0E();
        Long lValueOf = mPCMessagePreviewOsx7Pl0E != null ? Long.valueOf(mPCMessagePreviewOsx7Pl0E.getMsgPreviewTimeStamp()) : null;
        if (lValueOf != null) {
            return com.paytm.android.chat.utils.NUIvmoc.zDWsfFRp(lValueOf.longValue()).toString();
        }
        return null;
    }

    public final void rjEcYLh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        q621agW(p310k3.MY3jR.eszJ2B0a(), new VVpVRy(context, null));
        q621agW(p310k3.MY3jR.eszJ2B0a(), new SFMiYa(null));
    }

    /* JADX INFO: renamed from: roOlr, reason: from getter */
    public final int getTotalUnReadChannels() {
        return this.totalUnReadChannels;
    }

    public final void sgsBv() {
        q621agW(p310k3.MY3jR.eszJ2B0a(), new LksRT6(null));
        this.observeChatStatusJob = BaseViewModel.wsnPLH(this, null, new RkdvoZ(null), 1, null);
        if (((com.paytm.android.chat.usecase.channel.QChIE25g) this.refreshChannelUseCase.aXYSYCVY().getValue()).rjljd6i() || !this.sessionManager.zDWsfFRp()) {
            return;
        }
        p9kPGd();
    }

    public final Object sjlceay(Continuation continuation) {
        Object objCollect = kotlinx.coroutines.flow.Lx1jI.sgXstV(kotlinx.coroutines.flow.Lx1jI.dUI84(this.nexusManager.ivfTYNl(), new VI3TfJlk(null)), p310k3.MY3jR.aXYSYCVY()).collect(new Gyx10a(), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final void smw6jwGK(List customTypes) {
        kotlinx.coroutines.IDClkQ0 iDClkQ0 = this.fetchChannelsJob;
        if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
            this.fetchChannelsJob = q621agW(this.ioDispatcher, new XR9Xco(customTypes, this, null));
        }
    }

    public final void um2Aw(h2.Gyx10a.RFQ3AA8 item, int position) {
        Intrinsics.checkNotNullParameter(item, "item");
        aJzbOa5L(!item.eszJ2B0a().zPJpxWz(), MapsKt.hashMapOf(TuplesKt.to(Integer.valueOf(position), item)));
    }

    public final boolean vvJ24K(p672w2.U080F channel) {
        List<String> customTypes;
        VerifiedTickConfig verifiedTickConfig = this.verifiedTickConfig;
        if (verifiedTickConfig == null || Intrinsics.areEqual(verifiedTickConfig.getEnabled(), Boolean.FALSE) || !verifiedTickConfig.isScreenWhitelisted(p217h2.CuakH3s9.CHAT_HOME)) {
            return false;
        }
        p701x2.LNd998w lNd998wOG3PNj = channel.oG3PNj();
        return !x2.RFQ3AA8.MY3jR.aXYSYCVY(lNd998wOG3PNj, null, 1, null) && x2.AAnYcst.MY3jR.ivfTYNl(lNd998wOG3PNj, null, 1, null) == null && Intrinsics.areEqual(x2.N1vNRFSd.MY3jR.osx7Pl0E(lNd998wOG3PNj, null, 1, null) != UserType.BANK ? x2.AAnYcst.MY3jR.oZ7qYn(lNd998wOG3PNj, null, 1, null) : null, AppUtilKt.gbFHS2(channel.aB0u11())) && (customTypes = verifiedTickConfig.getCustomTypes()) != null && CollectionsKt.contains(customTypes, channel.fIz14cTt());
    }

    public final void wbdsoq(SanitizedResponseModel response) {
        View view;
        IWidgetProvider iWidgetProvider = response.getSfWidgets().get(104);
        List<Item> list = null;
        BaseWidgetProvider baseWidgetProvider = iWidgetProvider instanceof BaseWidgetProvider ? (BaseWidgetProvider) iWidgetProvider : null;
        if (baseWidgetProvider != null && (view = baseWidgetProvider.getView()) != null) {
            list = view.mItems;
        }
        mdZSo(new Y2.XbU7b.JQAVH(list));
    }

    public final boolean xh7Miikf() {
        return ((Boolean) this.shouldApplyPayFilter.getValue()).booleanValue();
    }

    public final MY3jR xtQACAHT(SFJsonObject verticalProperties) {
        Integer intOrNull;
        Integer intOrNull2;
        Object obj = verticalProperties != null ? verticalProperties.get("tab") : null;
        String str = obj instanceof String ? (String) obj : null;
        int iIntValue = -1;
        int iIntValue2 = (str == null || (intOrNull2 = StringsKt.toIntOrNull(str)) == null) ? -1 : intOrNull2.intValue();
        Object obj2 = verticalProperties != null ? verticalProperties.get("slot") : null;
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        if (str2 != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
            iIntValue = intOrNull.intValue();
        }
        return new MY3jR(iIntValue2, iIntValue);
    }

    /* JADX INFO: renamed from: yFlnvGrD, reason: from getter */
    public final int getTotalChannelsCount() {
        return this.totalChannelsCount;
    }

    public final void ygu2r() {
        this.selectChannelsMap.clear();
        mdZSo(new Y2.XbU7b.MY3jR(0, -1));
    }

    public final void ytuWpJ(Uri uri) {
        BaseViewModel.wsnPLH(this, null, new N1vNRFSd(uri, null), 1, null);
    }

    public final HashSet ywA25jds() {
        return (HashSet) this.customTypesForSearch.getValue();
    }
}
