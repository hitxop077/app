package com.paytm.android.pd.tomobilenew.viewmodels;

import android.text.TextUtils;
import androidx.lifecycle.CuakH3s9;
import androidx.paging.CWlPQz9u;
import androidx.paging.Kuh1mAB7;
import com.paytm.android.pd.base.viewmodel.VPDBaseLegacyViewModel;
import com.paytm.android.pd.base.viewmodel.VPDBaseViewModel;
import com.paytm.android.pd.tomobile.entity.ContactDetail;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.concurrent.internal.IXFl.pdEt;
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
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.flow.AliKj1I;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import kotlinx.coroutines.flow.RNKsLmd;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.content.model.PinUnpinOperation;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.CustomerChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import net.one97.paytm.common.entity.chat.moneytransfer.MerchantChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.ReceiverUserState;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.storefront.constant.SearchCostants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Ô\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u0000 ¼\u00022\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006½\u0002¾\u0002¿\u0002Bo\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J'\u00106\u001a\u00020\u001c2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\u0006\u00105\u001a\u00020\"H\u0002¢\u0006\u0004\b6\u00107J'\u00109\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(2\u0006\u00108\u001a\u000202H\u0002¢\u0006\u0004\b9\u0010:J/\u0010<\u001a\u00020\u001c2\u0016\u0010;\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(2\u0006\u00105\u001a\u00020\"H\u0002¢\u0006\u0004\b<\u0010=J\u001f\u0010@\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020>2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\"H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\"H\u0002¢\u0006\u0004\bD\u0010%J\u0017\u0010E\u001a\u00020\u001c2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\"2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u0002022\u0006\u0010I\u001a\u000202H\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\"2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bL\u0010HJ\u0017\u0010N\u001a\u00020\"2\u0006\u0010M\u001a\u000202H\u0002¢\u0006\u0004\bN\u0010HJ#\u0010R\u001a\u00020\u001c2\u0012\u0010Q\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020P0OH\u0002¢\u0006\u0004\bR\u0010SJ5\u0010[\u001a\u00020\u001c2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020'0T2\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020\"2\u0006\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\b[\u0010\\J\u0017\u0010_\u001a\u00020\u001c2\u0006\u0010^\u001a\u00020]H\u0002¢\u0006\u0004\b_\u0010`J\u0017\u0010b\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020aH\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u001c2\u0006\u0010d\u001a\u000202H\u0002¢\u0006\u0004\be\u0010FJ\u0017\u0010f\u001a\u00020\u001c2\u0006\u0010d\u001a\u000202H\u0002¢\u0006\u0004\bf\u0010FJ\u0019\u0010g\u001a\u00020\u001c2\b\b\u0002\u0010d\u001a\u000202H\u0002¢\u0006\u0004\bg\u0010FJ \u0010j\u001a\u00020\u001c2\u0006\u0010i\u001a\u00020h2\u0006\u0010Z\u001a\u00020YH\u0082@¢\u0006\u0004\bj\u0010kJ1\u0010r\u001a\u00020\u001c2\u0006\u0010m\u001a\u00020l2\u0006\u0010n\u001a\u00020V2\u0006\u0010p\u001a\u00020o2\b\b\u0002\u0010q\u001a\u00020\"H\u0002¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020\u001cH\u0002¢\u0006\u0004\bt\u0010\u001eJ\u000f\u0010u\u001a\u000202H\u0002¢\u0006\u0004\bu\u0010vJ\u001f\u0010y\u001a\u0002022\u0006\u0010w\u001a\u00020\"2\u0006\u0010x\u001a\u00020\"H\u0002¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020\u001cH\u0002¢\u0006\u0004\b{\u0010\u001eJ\u0015\u0010~\u001a\u00020\u001c2\u0006\u0010}\u001a\u00020|¢\u0006\u0004\b~\u0010\u007fJ\u000f\u0010\u0080\u0001\u001a\u00020\u001c¢\u0006\u0005\b\u0080\u0001\u0010\u001eJ\u000f\u0010\u0081\u0001\u001a\u00020\u001c¢\u0006\u0005\b\u0081\u0001\u0010\u001eJ\u000f\u0010\u0082\u0001\u001a\u00020\"¢\u0006\u0005\b\u0082\u0001\u0010CJ\u0019\u0010\u0084\u0001\u001a\u00020\u001c2\u0007\u0010\u0083\u0001\u001a\u00020l¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u000f\u0010\u0086\u0001\u001a\u00020\"¢\u0006\u0005\b\u0086\u0001\u0010CJ\u000f\u0010\u0087\u0001\u001a\u00020\"¢\u0006\u0005\b\u0087\u0001\u0010CJ\u000f\u0010\u0088\u0001\u001a\u00020\"¢\u0006\u0005\b\u0088\u0001\u0010CJ\u000f\u0010\u0089\u0001\u001a\u00020\"¢\u0006\u0005\b\u0089\u0001\u0010CJ\u000f\u0010\u008a\u0001\u001a\u00020\"¢\u0006\u0005\b\u008a\u0001\u0010CJ\u0019\u0010\u008c\u0001\u001a\u00020\"2\u0007\u0010\u008b\u0001\u001a\u00020\"¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u0019\u0010\u008f\u0001\u001a\u00020\"2\u0007\u0010\u008e\u0001\u001a\u00020\"¢\u0006\u0006\b\u008f\u0001\u0010\u008d\u0001J\u0017\u0010\u0090\u0001\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020.¢\u0006\u0005\b\u0090\u0001\u00101J'\u0010\u0093\u0001\u001a\t\u0012\u0004\u0012\u00020'0\u0091\u00012\u000e\u0010\u0092\u0001\u001a\t\u0012\u0004\u0012\u00020'0\u0091\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J8\u0010\u0099\u0001\u001a\u00020\u001c2\f\b\u0002\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0095\u00012\u0018\b\u0002\u0010\u0098\u0001\u001a\u0011\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0097\u0001¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u000f\u0010\u009b\u0001\u001a\u000202¢\u0006\u0005\b\u009b\u0001\u0010vJ'\u0010\u009c\u0001\u001a\u00020\u001c2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\u0006\u00105\u001a\u00020\"¢\u0006\u0005\b\u009c\u0001\u00107JM\u0010 \u0001\u001a\u00020\u001c2\u0007\u0010\u009d\u0001\u001a\u00020V2\u0007\u0010\u009e\u0001\u001a\u00020l2\u0006\u0010}\u001a\u00020|2\u0007\u0010\u009f\u0001\u001a\u0002022\u0018\b\u0002\u0010\u0098\u0001\u001a\u0011\u0012\u0004\u0012\u00020V\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0097\u0001¢\u0006\u0006\b \u0001\u0010¡\u0001J6\u0010¥\u0001\u001a\u00020\u001c2\u000e\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020'0\u0091\u00012\t\u0010£\u0001\u001a\u0004\u0018\u0001022\t\u0010¤\u0001\u001a\u0004\u0018\u000102¢\u0006\u0006\b¥\u0001\u0010¦\u0001J9\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020'0\u0091\u00012\u000e\u0010§\u0001\u001a\t\u0012\u0004\u0012\u00020'0\u0091\u00012\u0007\u0010¨\u0001\u001a\u0002022\u0007\u0010©\u0001\u001a\u00020l¢\u0006\u0006\bª\u0001\u0010«\u0001J\u0010\u0010¬\u0001\u001a\u00020l¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001J\u000f\u0010®\u0001\u001a\u00020\u001c¢\u0006\u0005\b®\u0001\u0010\u001eJ0\u0010³\u0001\u001a\u00020\"2\b\u0010°\u0001\u001a\u00030¯\u00012\u0014\u0010²\u0001\u001a\u000f\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u0002020±\u0001¢\u0006\u0006\b³\u0001\u0010´\u0001J\u000f\u0010µ\u0001\u001a\u00020\u001c¢\u0006\u0005\bµ\u0001\u0010\u001eJ\"\u0010·\u0001\u001a\u00020\u001c2\u0007\u0010\u009f\u0001\u001a\u0002022\u0007\u0010¶\u0001\u001a\u00020\"¢\u0006\u0006\b·\u0001\u0010¸\u0001J\"\u0010»\u0001\u001a\u00020\u001c2\u0007\u0010¹\u0001\u001a\u00020\"2\u0007\u0010º\u0001\u001a\u00020\"¢\u0006\u0006\b»\u0001\u0010¼\u0001J\u0018\u0010¾\u0001\u001a\u00020\u001c2\u0007\u0010½\u0001\u001a\u000202¢\u0006\u0005\b¾\u0001\u0010FJ\u0018\u0010À\u0001\u001a\u00020\u001c2\u0007\u0010¿\u0001\u001a\u000202¢\u0006\u0005\bÀ\u0001\u0010FJ?\u0010Æ\u0001\u001a\u00020\u001c2\u0007\u0010Á\u0001\u001a\u0002022\u0007\u0010Â\u0001\u001a\u0002022\u0007\u0010Ã\u0001\u001a\u0002022\u0007\u0010Ä\u0001\u001a\u0002022\t\b\u0002\u0010Å\u0001\u001a\u000202¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J=\u0010É\u0001\u001a\u00020\u001c2\u0007\u0010Á\u0001\u001a\u0002022\u0007\u0010Â\u0001\u001a\u0002022\u0007\u0010È\u0001\u001a\u0002022\u0007\u0010Ã\u0001\u001a\u0002022\u0007\u0010Ä\u0001\u001a\u000202¢\u0006\u0006\bÉ\u0001\u0010Ç\u0001J\u0018\u0010Ë\u0001\u001a\u00020\u001c2\u0007\u0010Ê\u0001\u001a\u000202¢\u0006\u0005\bË\u0001\u0010FJ\u0018\u0010Ì\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020V¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u0018\u0010Î\u0001\u001a\u0002022\u0006\u0010W\u001a\u00020V¢\u0006\u0006\bÎ\u0001\u0010Í\u0001J\u0018\u0010Ð\u0001\u001a\u00020\u001c2\u0007\u0010Ï\u0001\u001a\u000202¢\u0006\u0005\bÐ\u0001\u0010FR\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u0016\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0016\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\bå\u0001\u0010ä\u0001R-\u0010ë\u0001\u001a\u0016\u0012\u0005\u0012\u00030ç\u00010æ\u0001j\n\u0012\u0005\u0012\u00030ç\u0001`è\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R(\u0010}\u001a\u00020|2\u0006\u0010#\u001a\u00020|8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bì\u0001\u0010í\u0001\u001a\u0006\bî\u0001\u0010ï\u0001R)\u0010ò\u0001\u001a\u0012\u0012\u0004\u0012\u00020'0&j\b\u0012\u0004\u0012\u00020'`(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R#\u0010÷\u0001\u001a\f\u0012\u0005\u0012\u00030ô\u0001\u0018\u00010ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u001c\u0010û\u0001\u001a\u0005\u0018\u00010ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010ú\u0001R\u001c\u0010ý\u0001\u001a\u0005\u0018\u00010ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010ú\u0001R\u001c\u0010ÿ\u0001\u001a\u0005\u0018\u00010ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010ú\u0001R\u001c\u0010\u0081\u0002\u001a\u0005\u0018\u00010ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010ú\u0001R\u001c\u0010\u0083\u0002\u001a\u0005\u0018\u00010ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010ú\u0001R\u001e\u0010\u0087\u0002\u001a\t\u0012\u0004\u0012\u00020Y0\u0084\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0086\u0002R\u001e\u0010\u008b\u0002\u001a\t\u0012\u0004\u0012\u00020\"0\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R,\u0010\u0092\u0002\u001a\u0005\u0018\u00010¯\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008c\u0002\u0010\u008d\u0002\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002\"\u0006\b\u0090\u0002\u0010\u0091\u0002R'\u0010\u0097\u0002\u001a\u00020\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0093\u0002\u0010\u0094\u0002\u001a\u0005\b\u0095\u0002\u0010C\"\u0005\b\u0096\u0002\u0010%R\u0019\u0010\u0099\u0002\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0002\u0010\u0094\u0002R!\u0010\u009f\u0002\u001a\u00030\u009a\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u009b\u0002\u0010\u009c\u0002\u001a\u0006\b\u009d\u0002\u0010\u009e\u0002R(\u0010£\u0002\u001a\u0002022\u0006\u0010#\u001a\u0002028\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b \u0002\u0010¡\u0002\u001a\u0005\b¢\u0002\u0010vR\u0019\u0010¥\u0002\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0002\u0010¡\u0002R#\u0010©\u0002\u001a\t\u0012\u0004\u0012\u0002020\u0084\u00028\u0006¢\u0006\u0010\n\u0006\b¦\u0002\u0010\u0086\u0002\u001a\u0006\b§\u0002\u0010¨\u0002R\u001f\u0010¬\u0002\u001a\u00020\"8FX\u0086\u0084\u0002¢\u0006\u000f\n\u0006\bª\u0002\u0010\u009c\u0002\u001a\u0005\b«\u0002\u0010CR\u0019\u0010®\u0002\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0002\u0010\u0094\u0002R(\u0010±\u0002\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\b¯\u0002\u0010\u0094\u0002\u001a\u0005\b°\u0002\u0010CR\u0019\u0010³\u0002\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0002\u0010\u0094\u0002R\u0019\u0010¹\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0002\u0010\u0094\u0002R\u0019\u0010º\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0002\u0010\u0094\u0002R\u0019\u0010·\u0002\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0002\u0010\u0094\u0002R\u0015\u0010»\u0002\u001a\u00030¸\u00028F¢\u0006\b\u001a\u0006\b¹\u0002\u0010º\u0002¨\u0006À\u0002"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents;", "Lcom/paytm/android/pd/base/viewmodel/VPDBaseLegacyViewModel;", "Lx4/AAnYcst;", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents$AAnYcst;", "fields", "Lcom/paytm/android/pd/tomobile/managers/contacts/AAnYcst;", "contactsManager", "LH3/MY3jR;", "configStore", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "utility", "LG3/MY3jR;", "analytics", "Lk4/MY3jR;", "setMapperDataFromRes", "Lcom/paytm/android/pd/common/usecases/GU39Hcg;", "previewTextAndDateUseCase", "Lcom/paytm/android/pd/common/usecases/LNd998w;", "fetchReceiverVpaProfileDetailsUseCase", "Lcom/paytm/android/pd/common/usecases/MY3jR;", "fetchMapperResponseUseCase", "Lkotlinx/coroutines/UjGBKKw;", "defaultDispatcher", "ioDispatcher", "LO3/RFQ3AA8;", "communicator", "<init>", "(Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents$AAnYcst;Lcom/paytm/android/pd/tomobile/managers/contacts/AAnYcst;LH3/MY3jR;Lcom/paytm/android/pd/common/manager/utility/MY3jR;LG3/MY3jR;Lk4/MY3jR;Lcom/paytm/android/pd/common/usecases/GU39Hcg;Lcom/paytm/android/pd/common/usecases/LNd998w;Lcom/paytm/android/pd/common/usecases/MY3jR;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;LO3/RFQ3AA8;)V", "", "jU0WYe", "()V", "Lcom/paytm/android/pd/tomobilenew/viewmodels/MY3jR$AAnYcst;", "p9kPGd", "()Lcom/paytm/android/pd/tomobilenew/viewmodels/MY3jR$AAnYcst;", "", "value", "pVONR3", "(Z)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "Lkotlin/collections/ArrayList;", "sgsBv", "()Ljava/util/ArrayList;", "Lcom/paytm/android/pd/tomobile/entity/RFQ3AA8;", "jG8vLKI", "()Lcom/paytm/android/pd/tomobile/entity/RFQ3AA8;", "Landroidx/lifecycle/VI3TfJlk;", "lifecycleOwner", "e6rmnLZn", "(Landroidx/lifecycle/VI3TfJlk;)V", "", p497q7.SFMiYa.INTENT_QUERY, "title", "isContactsPermissionGranted", "rjEcYLh", "(Ljava/lang/String;Ljava/lang/String;Z)V", "headerTitle", "j7Fl83", "(Ljava/lang/String;)Ljava/util/ArrayList;", "contacts", "yFlnvGrD", "(Ljava/util/ArrayList;Z)V", "Lcom/paytm/android/pd/tomobile/managers/contacts/MY3jR$AAnYcst;", "contactResult", "dalcauvV", "(Lcom/paytm/android/pd/tomobile/managers/contacts/MY3jR$AAnYcst;Ljava/lang/String;)V", "xAtQNfA", "()Z", "x2wCHV", "ywA25jds", "(Ljava/lang/String;)V", "rFPiQv6", "(Ljava/lang/String;)Z", "inputString", "p7HVIC", "(Ljava/lang/String;)Ljava/lang/String;", "gSaZIdj", SearchCostants.SEARCH_URL_SUFFIX, "iu8f9oI", "Lkotlin/Pair;", "Lh4/MY3jR;", "data", "adXMZ", "(Lkotlin/Pair;)V", "", "updatedMapperList", "Lcom/paytm/android/pd/tomobile/entity/AAnYcst;", TooltipItemAddressModel.TYPE_ITEM, "showContactsDetailsInMapper", "Lcom/paytm/android/pd/tomobilenew/viewmodels/LNd998w;", "state", "d1Kf5", "(Ljava/util/List;Lcom/paytm/android/pd/tomobile/entity/AAnYcst;ZLcom/paytm/android/pd/tomobilenew/viewmodels/LNd998w;)V", "Lx4/AAnYcst$SFMiYa;", "receiverData", "yTRok27e", "(Lx4/AAnYcst$SFMiYa;)V", "Li4/AAnYcst;", "lyNDS", "(Li4/AAnYcst;)V", "errorResp", "sisiEl", "jHZuq", "ziEMq", "Lcom/paytm/android/pd/tomobilenew/viewmodels/MY3jR$MY3jR;", "channelData", "ioVdxLDA", "(Lcom/paytm/android/pd/tomobilenew/viewmodels/MY3jR$MY3jR;Lcom/paytm/android/pd/tomobilenew/viewmodels/LNd998w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "transferMode", "payee", "Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;", "sourceTracker", "shouldOverrideCustomerIDPriority", "i79wcYC", "(ILcom/paytm/android/pd/tomobile/entity/AAnYcst;Lnet/one97/paytm/common/entity/chat/sourcetracker/MPCChatSourceTracker;Z)V", "c8t6q", "gQqCm", "()Ljava/lang/String;", "isBusiness", "isPaytmUser", "qIyFhFZs", "(ZZ)Ljava/lang/String;", "m9CVKvQy", "Lr4/VI3TfJlk;", "searchListConfig", "quq9gmL", "(Lr4/VI3TfJlk;)V", "nuVNgEgU", "nMgzJAb", "csdTuPIG", p497q7.SFMiYa.EXTRA_INTENT_ITEM_COUNT, "f65E22u", "(I)V", "aVvcBYIN", "iAHTCl", "nDrscDv", "gW1Jxr", "xh7Miikf", p497q7.SFMiYa.KEY_PARAM_BUS_SEARCH_BLOCKED, "jeZdGEk", "(Z)Z", "justBlocked", "eexffCIX", "bJqVw", "", "currentList", "wbdsoq", "(Ljava/util/List;)Ljava/util/List;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;", "receiverUserState", "Lkotlin/Function1;", "launchedForResultCallback", "dPwO8aR", "(Lnet/one97/paytm/common/entity/chat/moneytransfer/ReceiverUserState;Lkotlin/jvm/functions/Function1;)V", "jZtQfzH", "ovlLw", "contactDetail", "position", "currentSearchQuery", "bx8pGa", "(Lcom/paytm/android/pd/tomobile/entity/AAnYcst;ILr4/VI3TfJlk;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "mapperItems", "contactName", "contactNumber", "dqdxF", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "mapperList", "type", "groupId", "vZVj6pRS", "(Ljava/util/List;Ljava/lang/String;I)Ljava/util/List;", "vX83xAS8", "()I", "roOlr", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "channel", "", "labels", "hvhb3", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;Ljava/util/Map;)Z", "hLnhOuCL", "hasContactPermission", "mVdmkF", "(Ljava/lang/String;Z)V", "showPersonalDetails", "showBusinessDetails", "mam7B", "(ZZ)V", "resultType", "rJf1uA1G", "vpaHandle", "ewis9", "itemPosition", "customType", "itemType", "recipientStatus", "itemFoundIn", "pOWyalWZ", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "imageSource", "smw6jwGK", "resultSource", "b1ka9", "vvJ24K", "(Lcom/paytm/android/pd/tomobile/entity/AAnYcst;)Ljava/lang/String;", "mVyDwN", "errorEventName", "kD6QDVn", "fdmP9GD", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewRecents$AAnYcst;", "vskcqLTQ", "Lcom/paytm/android/pd/tomobile/managers/contacts/AAnYcst;", "pz7TsV", "LH3/MY3jR;", "dNE3s", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "i2VlO", "LG3/MY3jR;", "zigsCJW", "Lk4/MY3jR;", "ca3iT", "Lcom/paytm/android/pd/common/usecases/GU39Hcg;", "bBHqyf", "Lcom/paytm/android/pd/common/usecases/LNd998w;", "xnFvJEz", "Lcom/paytm/android/pd/common/usecases/MY3jR;", "cOkM2", "Lkotlinx/coroutines/UjGBKKw;", "sRtu3PUY", "Ljava/util/HashSet;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "Lkotlin/collections/HashSet;", "ytgMq", "Ljava/util/HashSet;", "DEFAULT_CUSTOM_TYPES_FOR_RECENTS", "lw3QOa", "Lr4/VI3TfJlk;", "eeLOeo0r", "()Lr4/VI3TfJlk;", "qLTwSRg", "Ljava/util/ArrayList;", "mContactsData", "Landroidx/paging/CWlPQz9u;", "Lcom/paytm/android/pd/tomobilenew/viewmodels/MY3jR;", "kEFka3", "Landroidx/paging/CWlPQz9u;", "recentChatChannelsPagingData", "Lkotlinx/coroutines/IDClkQ0;", "nhkrxQ", "Lkotlinx/coroutines/IDClkQ0;", "recentsObserverJob", "gzG2nSGx", "contactsObserverJob", "aunfN", "recentsFilterJob", "lxTJQA", "contactsFilterJob", "c7YX1WU9", "mapperAndVpaJob", "Lkotlinx/coroutines/flow/ItX6BnZf;", "unpHX", "Lkotlinx/coroutines/flow/ItX6BnZf;", "recentsScreenState", "Lkotlinx/coroutines/flow/AliKj1I;", "jac3rpKK", "Lkotlinx/coroutines/flow/AliKj1I;", "recentsStateFlow", "egwiL", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "getLastSelectedChannel", "()Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "puVo4fuE", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;)V", "lastSelectedChannel", "hPPIn", "Z", "mHsPVeZ1", "cD2sVQK", "isLastSelectedPinned", "tEbMphw", "shouldShowIndianCountryCode", "LC3/LNd998w;", "vzUOf", "Lkotlin/Lazy;", "l7N8t", "()LC3/LNd998w;", "chatChannelProvider", "tsE7SX", "Ljava/lang/String;", "um2Aw", "currentQuery", "rNBr2J6", "previousQuery", "gWHlGdCk", "cC1u7", "()Lkotlinx/coroutines/flow/ItX6BnZf;", "searchQueryFlow", "mmRtg", "ahGz5t", "shouldSkipChat", "iAc5tE", "scrollToTop", "jjhZYMmG", "uahdTd", "isContactPermissionBlocked", "xDFeab8G", "isContactPermissionVerdictResolved", "kTQyJgB", "qfNLGfG", "iKLSkMU1", "isContactAccessImpressionPulseSent", "", "bxY7oY", "()J", "recentsContactsGateTimeoutMs", "pl7gz", "LNd998w", "RFQ3AA8", "AAnYcst", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPDNewRecents extends VPDBaseLegacyViewModel<p703x4.AAnYcst> {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public IDClkQ0 recentsFilterJob;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.usecases.LNd998w fetchReceiverVpaProfileDetailsUseCase;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public IDClkQ0 mapperAndVpaJob;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final UjGBKKw defaultDispatcher;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.usecases.GU39Hcg previewTextAndDateUseCase;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.manager.utility.MY3jR utility;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public MPCChatChannel lastSelectedChannel;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final AAnYcst fields;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public final ItX6BnZf searchQueryFlow;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public IDClkQ0 contactsObserverJob;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public boolean isLastSelectedPinned;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final G3.MY3jR analytics;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public boolean scrollToTop;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public boolean isContactAccessImpressionPulseSent;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final AliKj1I recentsStateFlow;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public boolean isContactPermissionBlocked;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public CWlPQz9u recentChatChannelsPagingData;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public boolean showPersonalDetails;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public p524r4.VI3TfJlk searchListConfig;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public IDClkQ0 contactsFilterJob;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public final Lazy shouldSkipChat;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public IDClkQ0 recentsObserverJob;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final H3.MY3jR configStore;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public ArrayList mContactsData;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public boolean showBusinessDetails;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public String previousQuery;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final UjGBKKw ioDispatcher;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public boolean shouldShowIndianCountryCode;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public String currentQuery;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final ItX6BnZf recentsScreenState;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final com.paytm.android.pd.tomobile.managers.contacts.AAnYcst contactsManager;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final Lazy chatChannelProvider;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public boolean isContactPermissionVerdictResolved;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.usecases.MY3jR fetchMapperResponseUseCase;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public HashSet DEFAULT_CUSTOM_TYPES_FOR_RECENTS;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final p311k4.MY3jR setMapperDataFromRes;
    public static final int dUMDR3 = 8;
    public static final String utI2b6 = "RecentsFragment";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements R3.LNd998w {
        public final kotlinx.coroutines.flow.HicDZW eszJ2B0a;

        public AAnYcst(kotlinx.coroutines.flow.HicDZW contactFlow) {
            Intrinsics.checkNotNullParameter(contactFlow, "contactFlow");
            this.eszJ2B0a = contactFlow;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((AAnYcst) obj).eszJ2B0a);
        }

        public final kotlinx.coroutines.flow.HicDZW eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "AssistedFields(contactFlow=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        final /* synthetic */ Pair<String, p219h4.MY3jR> $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bv3FS(Pair<String, p219h4.MY3jR> pair, Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
            this.$data = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewRecents.this.new Bv3FS(this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ContactDetail contactDetail;
            ContactDetail contactDetail2;
            Object value;
            Object next;
            Object next2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VPDNewRecents.this.pRC4y(x4.AAnYcst.GU39Hcg.eszJ2B0a);
            com.paytm.android.pd.tomobile.entity.GU39Hcg gU39HcgEszJ2B0a = VPDNewRecents.this.setMapperDataFromRes.eszJ2B0a(VPDNewRecents.this.getCurrentQuery(), this.$data);
            if (gU39HcgEszJ2B0a == null) {
                return Unit.INSTANCE;
            }
            com.paytm.android.pd.tomobilenew.viewmodels.LNd998w lNd998w = (com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) VPDNewRecents.this.recentsScreenState.getValue();
            List listOsx7Pl0E = lNd998w.osx7Pl0E();
            List listEszJ2B0a = gU39HcgEszJ2B0a.eszJ2B0a();
            if (listEszJ2B0a != null) {
                Iterator it2 = listEszJ2B0a.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!StringsKt.equals(p219h4.RFQ3AA8.TYPE_PERSON, ((ContactDetail) next2).getReceiverType(), true));
                contactDetail = (ContactDetail) next2;
            } else {
                contactDetail = null;
            }
            List listEszJ2B0a2 = gU39HcgEszJ2B0a.eszJ2B0a();
            if (listEszJ2B0a2 != null) {
                Iterator it3 = listEszJ2B0a2.iterator();
                do {
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!StringsKt.equals("MERCHANT", ((ContactDetail) next).getReceiverType(), true));
                contactDetail2 = (ContactDetail) next;
            } else {
                contactDetail2 = null;
            }
            List list = listOsx7Pl0E;
            boolean zContains = CollectionsKt.contains(list, contactDetail != null ? contactDetail.getCustomerId() : null);
            boolean zContains2 = CollectionsKt.contains(list, contactDetail2 != null ? contactDetail2.getMerchantId() : null);
            boolean z10 = !((contactDetail == null || zContains) && (contactDetail2 == null || zContains2)) && lNd998w.ivfTYNl().keySet().contains(VPDNewRecents.this.getCurrentQuery());
            ArrayList arrayList = new ArrayList();
            List<ContactDetail> listEszJ2B0a3 = gU39HcgEszJ2B0a.eszJ2B0a();
            if (listEszJ2B0a3 != null) {
                VPDNewRecents vPDNewRecents = VPDNewRecents.this;
                for (ContactDetail contactDetail3 : listEszJ2B0a3) {
                    if (StringsKt.equals(p219h4.RFQ3AA8.TYPE_PERSON, contactDetail3.getReceiverType(), true) && !zContains) {
                        com.paytm.android.pd.tomobile.entity.N1vNRFSd n1vNRFSd = new com.paytm.android.pd.tomobile.entity.N1vNRFSd();
                        if (!gU39HcgEszJ2B0a.aXYSYCVY()) {
                            n1vNRFSd.setTitle(vPDNewRecents.utility.getString(p760z3.VI3TfJlk.pd_new_txt_people));
                        } else if (vPDNewRecents.getCurrentQuery().length() == 10) {
                            n1vNRFSd.setTitle(vPDNewRecents.utility.getString(p760z3.VI3TfJlk.pd_new_search_title_new_mobile_number));
                            n1vNRFSd.setSubtitle(vPDNewRecents.utility.getString(z10 ? p760z3.VI3TfJlk.pd_new_search_title_in_your_contacts : p760z3.VI3TfJlk.pd_new_search_title_not_in_your_contacts));
                        } else {
                            n1vNRFSd.setTitle(vPDNewRecents.utility.getString(p760z3.VI3TfJlk.pd_new_mapper_title_for_8_9_digits));
                        }
                        n1vNRFSd.setGroupId(1001);
                        arrayList.add(n1vNRFSd);
                        vPDNewRecents.d1Kf5(arrayList, contactDetail3, z10, lNd998w);
                    } else if (StringsKt.equals("MERCHANT", contactDetail3.getReceiverType(), true) && !zContains2) {
                        com.paytm.android.pd.tomobile.entity.N1vNRFSd n1vNRFSd2 = new com.paytm.android.pd.tomobile.entity.N1vNRFSd();
                        if (!gU39HcgEszJ2B0a.aXYSYCVY()) {
                            n1vNRFSd2.setTitle(vPDNewRecents.utility.getString(p760z3.VI3TfJlk.pd_new_txt_business));
                        } else if (vPDNewRecents.getCurrentQuery().length() == 10) {
                            n1vNRFSd2.setTitle(vPDNewRecents.utility.getString(p760z3.VI3TfJlk.pd_new_search_title_new_mobile_number));
                            n1vNRFSd2.setSubtitle(vPDNewRecents.utility.getString(z10 ? p760z3.VI3TfJlk.pd_new_search_title_in_your_contacts : p760z3.VI3TfJlk.pd_new_search_title_not_in_your_contacts));
                        } else {
                            n1vNRFSd2.setTitle(vPDNewRecents.utility.getString(p760z3.VI3TfJlk.pd_new_mapper_title_for_8_9_digits));
                        }
                        n1vNRFSd2.setGroupId(1002);
                        arrayList.add(n1vNRFSd2);
                        vPDNewRecents.d1Kf5(arrayList, contactDetail3, z10, lNd998w);
                    }
                }
            }
            x4.AAnYcst.SFMiYa sFMiYa = new x4.AAnYcst.SFMiYa(arrayList, (zContains || contactDetail == null) ? false : true, (zContains2 || contactDetail2 == null) ? false : true);
            if (z10) {
                VPDNewRecents.this.yTRok27e(sFMiYa);
            } else {
                VPDNewRecents.this.pRC4y(sFMiYa);
            }
            ItX6BnZf itX6BnZf = VPDNewRecents.this.recentsScreenState;
            do {
                value = itX6BnZf.getValue();
            } while (!itX6BnZf.compareAndSet(value, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value, false, false, false, false, false, (zContains && zContains2) ? false : true, false, false, null, contactDetail, contactDetail2, null, 2527, null)));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ List<String> $businessTagCustomType;
            final /* synthetic */ boolean $enableVNTick;
            final /* synthetic */ List<String> $filterCustomTypeForVerifiedName;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPDNewRecents this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(VPDNewRecents vPDNewRecents, boolean z10, List<String> list, List<String> list2, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = vPDNewRecents;
                this.$enableVNTick = z10;
                this.$filterCustomTypeForVerifiedName = list;
                this.$businessTagCustomType = list2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.this$0, this.$enableVNTick, this.$filterCustomTypeForVerifiedName, this.$businessTagCustomType, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                String str;
                String str2;
                String str3;
                String str4;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR c1149MY3jR = (com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    return c1149MY3jR;
                }
                ResultKt.throwOnFailure(obj);
                MPCChatChannel mPCChatChannel = (MPCChatChannel) this.L$0;
                com.paytm.android.pd.tomobilenew.viewmodels.LNd998w lNd998w = (com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.this$0.recentsScreenState.getValue();
                boolean z10 = (!lNd998w.rjljd6i() || (str = mPCChatChannel.contactName) == null || StringsKt.isBlank(str) || (str2 = mPCChatChannel.phoneNumber) == null || StringsKt.isBlank(str2) || StringsKt.contains((CharSequence) mPCChatChannel.channelName, (CharSequence) this.this$0.getCurrentQuery(), true) || (str3 = mPCChatChannel.subtitle) == null || StringsKt.contains((CharSequence) str3, (CharSequence) this.this$0.getCurrentQuery(), true) || (str4 = mPCChatChannel.verifiedName) == null || !StringsKt.contains((CharSequence) str4, (CharSequence) this.this$0.getCurrentQuery(), true)) ? false : true;
                boolean z11 = this.$enableVNTick && ((mPCChatChannel.contactName == null && Intrinsics.areEqual(mPCChatChannel.verifiedName, mPCChatChannel.channelName) && !this.$filterCustomTypeForVerifiedName.contains(mPCChatChannel.customType)) || z10);
                LastMessage lastMessage = mPCChatChannel.lastMessage;
                LastMessage.PaymentMessage paymentMessage = lastMessage instanceof LastMessage.PaymentMessage ? (LastMessage.PaymentMessage) lastMessage : null;
                boolean z12 = (paymentMessage == null || paymentMessage.isSender()) ? false : true;
                boolean z13 = z12 && Intrinsics.areEqual(this.this$0.configStore.sxIF4R1().getEnabled(), Boxing.boxBoolean(true));
                String str5 = (String) this.this$0.previewTextAndDateUseCase.eszJ2B0a(mPCChatChannel.lastMessage, true).getFirst();
                boolean z14 = !StringsKt.isBlank(this.this$0.getCurrentQuery());
                String str6 = mPCChatChannel.subtitle;
                if (str6 == null) {
                    str6 = "";
                }
                com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR c1149MY3jR2 = new com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR(new com.paytm.android.pd.tomobile.entity.W7Cnq5(false, mPCChatChannel, str5, this.$businessTagCustomType.contains(mPCChatChannel.customType), z11, -1, z10, z14, com.paytm.android.pd.common.usecases.Lx1jI.dUI84(StringsKt.isBlank(str5) ^ true, com.paytm.android.pd.common.usecases.Lx1jI.ivfTYNl(mPCChatChannel.lastMessage), this.this$0.configStore.eszJ2B0a(), z14, 0L, 16, null) ? str6 : null, z12, null, z13, this.this$0.utility.eLbhX59K(mPCChatChannel.channelName), RedirectTrail.MAX_SERIALIZED_LEN, null));
                VPDNewRecents vPDNewRecents = this.this$0;
                this.L$0 = c1149MY3jR2;
                this.label = 1;
                return vPDNewRecents.ioVdxLDA(c1149MY3jR2, lNd998w, this) == coroutine_suspended ? coroutine_suspended : c1149MY3jR2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(MPCChatChannel mPCChatChannel, Continuation<? super com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR> continuation) {
                return ((AAnYcst) create(mPCChatChannel, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w implements kotlinx.coroutines.flow.JQAVH {
            public int njNibPNp;
            public final /* synthetic */ VPDNewRecents vo5p9AUA;

            public LNd998w(VPDNewRecents vPDNewRecents) {
                this.vo5p9AUA = vPDNewRecents;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            public Object emit(Object obj, Continuation continuation) {
                int i10 = this.njNibPNp;
                this.njNibPNp = i10 + 1;
                if (i10 < 0) {
                    throw new ArithmeticException("Index overflow has happened");
                }
                CWlPQz9u cWlPQz9u = (CWlPQz9u) obj;
                this.vo5p9AUA.recentChatChannelsPagingData = cWlPQz9u;
                this.vo5p9AUA.pRC4y(new x4.AAnYcst.VI3TfJlk(cWlPQz9u, this.vo5p9AUA.scrollToTop));
                this.vo5p9AUA.scrollToTop = false;
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ VPDNewRecents this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPDNewRecents vPDNewRecents, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPDNewRecents;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CWlPQz9u cWlPQz9u, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(cWlPQz9u, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object value;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ItX6BnZf itX6BnZf = this.this$0.recentsScreenState;
                do {
                    value = itX6BnZf.getValue();
                } while (!itX6BnZf.compareAndSet(value, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value, false, false, false, false, false, false, false, false, CollectionsKt.emptyList(), null, null, null, 3839, null)));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ boolean gmzPK;
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
            public final /* synthetic */ VPDNewRecents vo5p9AUA;
            public final /* synthetic */ List xINpNt2d;
            public final /* synthetic */ List zYD7SXW6;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ boolean gmzPK;
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
                public final /* synthetic */ VPDNewRecents vo5p9AUA;
                public final /* synthetic */ List xINpNt2d;
                public final /* synthetic */ List zYD7SXW6;

                /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.viewmodels.VPDNewRecents$GU39Hcg$N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1151MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C1151MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, VPDNewRecents vPDNewRecents, boolean z10, List list, List list2) {
                    this.njNibPNp = jqavh;
                    this.vo5p9AUA = vPDNewRecents;
                    this.gmzPK = z10;
                    this.zYD7SXW6 = list;
                    this.xINpNt2d = list2;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1151MY3jR c1151MY3jR;
                    if (continuation instanceof C1151MY3jR) {
                        c1151MY3jR = (C1151MY3jR) continuation;
                        int i10 = c1151MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1151MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1151MY3jR = new C1151MY3jR(continuation);
                        }
                    } else {
                        c1151MY3jR = new C1151MY3jR(continuation);
                    }
                    Object obj2 = c1151MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1151MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.eszJ2B0a(MapsKt.hashMapOf(TuplesKt.to("screenName", p497q7.SFMiYa.PREF_RECENTS), TuplesKt.to("hasItems", "true")));
                        CWlPQz9u cWlPQz9uZDWsfFRp = Kuh1mAB7.zDWsfFRp((CWlPQz9u) obj, new AAnYcst(this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, null));
                        c1151MY3jR.label = 1;
                        if (jqavh.emit(cWlPQz9uZDWsfFRp, c1151MY3jR) == coroutine_suspended) {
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

            public N1vNRFSd(kotlinx.coroutines.flow.HicDZW hicDZW, VPDNewRecents vPDNewRecents, boolean z10, List list, List list2) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = vPDNewRecents;
                this.gmzPK = z10;
                this.zYD7SXW6 = list;
                this.xINpNt2d = list2;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;
            final /* synthetic */ VPDNewRecents this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(VPDNewRecents vPDNewRecents, Continuation<? super RFQ3AA8> continuation) {
                super(3, continuation);
                this.this$0 = vPDNewRecents;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(com.paytm.android.pd.tomobilenew.viewmodels.MY3jR mY3jR, com.paytm.android.pd.tomobilenew.viewmodels.MY3jR mY3jR2, Continuation<? super com.paytm.android.pd.tomobilenew.viewmodels.MY3jR> continuation) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.this$0, continuation);
                rfq3aa8.L$0 = mY3jR;
                rfq3aa8.L$1 = mY3jR2;
                return rfq3aa8.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.paytm.android.pd.tomobilenew.viewmodels.MY3jR mY3jR = (com.paytm.android.pd.tomobilenew.viewmodels.MY3jR) this.L$0;
                com.paytm.android.pd.tomobilenew.viewmodels.MY3jR mY3jR2 = (com.paytm.android.pd.tomobilenew.viewmodels.MY3jR) this.L$1;
                if (mY3jR != null || mY3jR2 == null) {
                    return null;
                }
                return this.this$0.p9kPGd();
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;
            public final /* synthetic */ VPDNewRecents vo5p9AUA;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;
                public final /* synthetic */ VPDNewRecents vo5p9AUA;

                /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.viewmodels.VPDNewRecents$GU39Hcg$XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1152MY3jR extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public C1152MY3jR(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return MY3jR.this.emit(null, this);
                    }
                }

                public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh, VPDNewRecents vPDNewRecents) {
                    this.njNibPNp = jqavh;
                    this.vo5p9AUA = vPDNewRecents;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.JQAVH
                public final Object emit(Object obj, Continuation continuation) {
                    C1152MY3jR c1152MY3jR;
                    if (continuation instanceof C1152MY3jR) {
                        c1152MY3jR = (C1152MY3jR) continuation;
                        int i10 = c1152MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1152MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1152MY3jR = new C1152MY3jR(continuation);
                        }
                    } else {
                        c1152MY3jR = new C1152MY3jR(continuation);
                    }
                    Object obj2 = c1152MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1152MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        CWlPQz9u cWlPQz9uELbhX59K = Kuh1mAB7.eLbhX59K((CWlPQz9u) obj, null, new RFQ3AA8(this.vo5p9AUA, null), 1, null);
                        c1152MY3jR.label = 1;
                        if (jqavh.emit(cWlPQz9uELbhX59K, c1152MY3jR) == coroutine_suspended) {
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

            public XbU7b(kotlinx.coroutines.flow.HicDZW hicDZW, VPDNewRecents vPDNewRecents) {
                this.njNibPNp = hicDZW;
                this.vo5p9AUA = vPDNewRecents;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh, this.vo5p9AUA), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewRecents.this.new GU39Hcg(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                I3.Lx1jI lx1jIOG3PNj = VPDNewRecents.this.configStore.oG3PNj();
                Boolean enableVNTick = lx1jIOG3PNj.getEnableVNTick();
                boolean zBooleanValue = enableVNTick != null ? enableVNTick.booleanValue() : false;
                List<String> filterVNCustomType = lx1jIOG3PNj.getFilterVNCustomType();
                if (filterVNCustomType == null) {
                    filterVNCustomType = CollectionsKt.emptyList();
                }
                List<String> list = filterVNCustomType;
                List<String> businessTagCustomType = lx1jIOG3PNj.getBusinessTagCustomType();
                if (businessTagCustomType == null) {
                    businessTagCustomType = CollectionsKt.emptyList();
                }
                com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.aXYSYCVY();
                XbU7b xbU7b = new XbU7b(new N1vNRFSd(kotlinx.coroutines.flow.Lx1jI.rrOpSI(androidx.paging.XbU7b.eszJ2B0a(VPDNewRecents.this.l7N8t().eLbhX59K(), CuakH3s9.eszJ2B0a(VPDNewRecents.this)), new MY3jR(VPDNewRecents.this, null)), VPDNewRecents.this, zBooleanValue, list, businessTagCustomType), VPDNewRecents.this);
                LNd998w lNd998w = new LNd998w(VPDNewRecents.this);
                this.label = 1;
                if (xbU7b.collect(lNd998w, this) == coroutine_suspended) {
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
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isContactsPermissionGranted;
        final /* synthetic */ String $query;
        final /* synthetic */ String $title;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(String str, boolean z10, String str2, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$query = str;
            this.$isContactsPermissionGranted = z10;
            this.$title = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewRecents.this.new HicDZW(this.$query, this.$isContactsPermissionGranted, this.$title, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objEszJ2B0a;
            Object value;
            com.paytm.android.pd.tomobile.managers.contacts.MY3jR.RFQ3AA8 rfq3aa8;
            Object value2;
            ArrayList arrayListSgsBv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.pd.tomobile.managers.contacts.AAnYcst aAnYcst = VPDNewRecents.this.contactsManager;
                String str = this.$query;
                boolean z10 = this.$isContactsPermissionGranted;
                ArrayList arrayList = VPDNewRecents.this.mContactsData;
                String str2 = this.$title;
                this.label = 1;
                objEszJ2B0a = aAnYcst.eszJ2B0a(str, z10, arrayList, str2, this);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objEszJ2B0a = obj;
            }
            com.paytm.android.pd.tomobile.managers.contacts.MY3jR mY3jR = (com.paytm.android.pd.tomobile.managers.contacts.MY3jR) objEszJ2B0a;
            if (mY3jR instanceof com.paytm.android.pd.tomobile.managers.contacts.MY3jR.C1109MY3jR) {
                com.paytm.android.pd.tomobile.managers.contacts.MY3jR.C1109MY3jR c1109MY3jR = (com.paytm.android.pd.tomobile.managers.contacts.MY3jR.C1109MY3jR) mY3jR;
                if (c1109MY3jR.aXYSYCVY()) {
                    arrayListSgsBv = StringsKt.isBlank(VPDNewRecents.this.getCurrentQuery()) ? VPDNewRecents.this.mContactsData : VPDNewRecents.this.j7Fl83(c1109MY3jR.eszJ2B0a());
                } else if (VPDNewRecents.this.nDrscDv()) {
                    arrayListSgsBv = VPDNewRecents.this.isContactPermissionVerdictResolved ? VPDNewRecents.this.sgsBv() : new ArrayList();
                } else {
                    arrayListSgsBv = VPDNewRecents.this.mContactsData;
                }
                VPDNewRecents.this.yFlnvGrD(arrayListSgsBv, c1109MY3jR.aXYSYCVY());
            } else if (mY3jR instanceof com.paytm.android.pd.tomobile.managers.contacts.MY3jR.AAnYcst) {
                ItX6BnZf itX6BnZf = VPDNewRecents.this.recentsScreenState;
                do {
                    value2 = itX6BnZf.getValue();
                } while (!itX6BnZf.compareAndSet(value2, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value2, true, false, false, false, false, false, false, false, null, null, null, null, 4094, null)));
                if (this.$query.length() == 10) {
                    VPDNewRecents.this.dalcauvV((com.paytm.android.pd.tomobile.managers.contacts.MY3jR.AAnYcst) mY3jR, this.$query);
                } else {
                    VPDNewRecents.this.pRC4y(new x4.AAnYcst.VVpVRy(((com.paytm.android.pd.tomobile.managers.contacts.MY3jR.AAnYcst) mY3jR).eszJ2B0a()));
                }
            } else {
                if (!(mY3jR instanceof com.paytm.android.pd.tomobile.managers.contacts.MY3jR.RFQ3AA8)) {
                    throw new NoWhenBranchMatchedException();
                }
                ItX6BnZf itX6BnZf2 = VPDNewRecents.this.recentsScreenState;
                do {
                    value = itX6BnZf2.getValue();
                    rfq3aa8 = (com.paytm.android.pd.tomobile.managers.contacts.MY3jR.RFQ3AA8) mY3jR;
                } while (!itX6BnZf2.compareAndSet(value, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value, false, rfq3aa8.eszJ2B0a(), false, false, false, false, false, false, null, null, null, null, 4092, null)));
                if (rfq3aa8.eszJ2B0a()) {
                    VPDNewRecents.this.pRC4y(x4.AAnYcst.MY3jR.eszJ2B0a);
                }
            }
            VPDNewRecents.this.recentsStateFlow.eLbhX59K(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ VPDNewRecents this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPDNewRecents vPDNewRecents, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPDNewRecents;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.paytm.android.pd.tomobilenew.viewmodels.LNd998w lNd998w = (com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.this$0.recentsScreenState.getValue();
                if (lNd998w.eLbhX59K() || lNd998w.zDWsfFRp()) {
                    this.this$0.pRC4y(x4.AAnYcst.RFQ3AA8.eszJ2B0a);
                    this.this$0.pRC4y(p703x4.AAnYcst.C2329AAnYcst.eszJ2B0a);
                } else {
                    IDClkQ0 iDClkQ0 = this.this$0.mapperAndVpaJob;
                    if ((iDClkQ0 != null && iDClkQ0.isActive()) || lNd998w.q1ORKN() || lNd998w.uYRSwDm()) {
                        return Unit.INSTANCE;
                    }
                    if (!this.this$0.utility.rtsRj(this.this$0.getCurrentQuery()) || lNd998w.qLLw0g() || lNd998w.uTIfLNK0()) {
                        VPDNewRecents.vOPeUOp(this.this$0, null, 1, null);
                    } else {
                        VPDNewRecents vPDNewRecents = this.this$0;
                        vPDNewRecents.ywA25jds(vPDNewRecents.getCurrentQuery());
                    }
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public JQAVH(Continuation<? super JQAVH> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewRecents.this.new JQAVH(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                AliKj1I aliKj1I = VPDNewRecents.this.recentsStateFlow;
                MY3jR mY3jR = new MY3jR(VPDNewRecents.this, null);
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
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w extends R3.MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ String $query;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(String str, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$query = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2(String str, VPDNewRecents vPDNewRecents, ChatChannelQuery.Builder builder) {
            Map<String, Integer> mapEmptyMap;
            builder.searchQuery = str;
            builder.isFromChat = false;
            if (StringsKt.isBlank(str)) {
                mapEmptyMap = MapsKt.emptyMap();
            } else if (TextUtils.isDigitsOnly(str)) {
                mapEmptyMap = VPDNewRecents.lOS5q(vPDNewRecents);
            } else {
                for (int i10 = 0; i10 < str.length(); i10++) {
                    if (!Character.isLetterOrDigit(str.charAt(i10))) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                }
                mapEmptyMap = VPDNewRecents.tsmgBj0M(vPDNewRecents, str);
            }
            Objects.toString(mapEmptyMap);
            builder.customTypeWithWeights = mapEmptyMap;
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewRecents.this.new Lx1jI(this.$query, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            C3.LNd998w lNd998wL7N8t = VPDNewRecents.this.l7N8t();
            final String str = this.$query;
            final VPDNewRecents vPDNewRecents = VPDNewRecents.this;
            C3.LNd998w.MY3jR.eszJ2B0a(lNd998wL7N8t, 0L, new Function1() { // from class: com.paytm.android.pd.tomobilenew.viewmodels.Lx1jI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return VPDNewRecents.Lx1jI.invokeSuspend$lambda$2(str, vPDNewRecents, (ChatChannelQuery.Builder) obj2);
                }
            }, 1, null);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Lx1jI) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewRecents.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            VPDNewRecents.this.configStore.oG3PNj();
            VPDNewRecents vPDNewRecents = VPDNewRecents.this;
            vPDNewRecents.shouldShowIndianCountryCode = vPDNewRecents.configStore.sVizei();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ String $query;
        long J$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(String str, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$query = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewRecents.this.new N1vNRFSd(this.$query, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x02ca  */
        /* JADX WARN: Code duplicated, block: B:104:0x02de  */
        /* JADX WARN: Code duplicated, block: B:106:0x02f0  */
        /* JADX WARN: Code duplicated, block: B:108:0x02fa A[Catch: Exception -> 0x0020, TRY_ENTER, TryCatch #0 {Exception -> 0x0020, blocks: (B:6:0x0019, B:115:0x032c, B:117:0x0340, B:119:0x034a, B:121:0x0356, B:122:0x035c, B:108:0x02fa, B:110:0x0306, B:112:0x0315), top: B:134:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:110:0x0306 A[Catch: Exception -> 0x0020, TryCatch #0 {Exception -> 0x0020, blocks: (B:6:0x0019, B:115:0x032c, B:117:0x0340, B:119:0x034a, B:121:0x0356, B:122:0x035c, B:108:0x02fa, B:110:0x0306, B:112:0x0315), top: B:134:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:112:0x0315 A[Catch: Exception -> 0x0020, TryCatch #0 {Exception -> 0x0020, blocks: (B:6:0x0019, B:115:0x032c, B:117:0x0340, B:119:0x034a, B:121:0x0356, B:122:0x035c, B:108:0x02fa, B:110:0x0306, B:112:0x0315), top: B:134:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:25:0x0068  */
        /* JADX WARN: Code duplicated, block: B:27:0x0070  */
        /* JADX WARN: Code duplicated, block: B:30:0x007a  */
        /* JADX WARN: Code duplicated, block: B:32:0x0082  */
        /* JADX WARN: Code duplicated, block: B:33:0x0092  */
        /* JADX WARN: Code duplicated, block: B:35:0x009a  */
        /* JADX WARN: Code duplicated, block: B:37:0x00a9  */
        /* JADX WARN: Code duplicated, block: B:39:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:40:0x00c1 A[FALL_THROUGH, PHI: r6
  0x00c1: PHI (r6v4 long) = (r6v0 long), (r6v6 long) binds: [B:36:0x00a6, B:39:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:51:0x0103 A[PHI: r0 r6
  0x0103: PHI (r0v14 java.lang.String) = (r0v10 java.lang.String), (r0v16 java.lang.String) binds: [B:49:0x00ff, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
  0x0103: PHI (r6v7 long) = (r6v4 long), (r6v8 long) binds: [B:49:0x00ff, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:54:0x0125 A[Catch: Exception -> 0x0034, PHI: r0
  0x0125: PHI (r0v17 java.lang.String) = (r0v14 java.lang.String), (r0v22 java.lang.String) binds: [B:52:0x0121, B:16:0x0037] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {Exception -> 0x0034, blocks: (B:12:0x002d, B:61:0x014f, B:63:0x0155, B:64:0x015b, B:66:0x017f, B:67:0x0193, B:69:0x0197, B:70:0x019d, B:72:0x01c1, B:73:0x01c7, B:75:0x01eb, B:76:0x01ff, B:77:0x0204, B:54:0x0125, B:56:0x012d, B:58:0x0137), top: B:134:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:56:0x012d A[Catch: Exception -> 0x0034, TryCatch #1 {Exception -> 0x0034, blocks: (B:12:0x002d, B:61:0x014f, B:63:0x0155, B:64:0x015b, B:66:0x017f, B:67:0x0193, B:69:0x0197, B:70:0x019d, B:72:0x01c1, B:73:0x01c7, B:75:0x01eb, B:76:0x01ff, B:77:0x0204, B:54:0x0125, B:56:0x012d, B:58:0x0137), top: B:134:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:58:0x0137 A[Catch: Exception -> 0x0034, TryCatch #1 {Exception -> 0x0034, blocks: (B:12:0x002d, B:61:0x014f, B:63:0x0155, B:64:0x015b, B:66:0x017f, B:67:0x0193, B:69:0x0197, B:70:0x019d, B:72:0x01c1, B:73:0x01c7, B:75:0x01eb, B:76:0x01ff, B:77:0x0204, B:54:0x0125, B:56:0x012d, B:58:0x0137), top: B:134:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:60:0x014d  */
        /* JADX WARN: Code duplicated, block: B:63:0x0155 A[Catch: Exception -> 0x0034, TryCatch #1 {Exception -> 0x0034, blocks: (B:12:0x002d, B:61:0x014f, B:63:0x0155, B:64:0x015b, B:66:0x017f, B:67:0x0193, B:69:0x0197, B:70:0x019d, B:72:0x01c1, B:73:0x01c7, B:75:0x01eb, B:76:0x01ff, B:77:0x0204, B:54:0x0125, B:56:0x012d, B:58:0x0137), top: B:134:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:67:0x0193 A[Catch: Exception -> 0x0034, TryCatch #1 {Exception -> 0x0034, blocks: (B:12:0x002d, B:61:0x014f, B:63:0x0155, B:64:0x015b, B:66:0x017f, B:67:0x0193, B:69:0x0197, B:70:0x019d, B:72:0x01c1, B:73:0x01c7, B:75:0x01eb, B:76:0x01ff, B:77:0x0204, B:54:0x0125, B:56:0x012d, B:58:0x0137), top: B:134:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:69:0x0197 A[Catch: Exception -> 0x0034, TryCatch #1 {Exception -> 0x0034, blocks: (B:12:0x002d, B:61:0x014f, B:63:0x0155, B:64:0x015b, B:66:0x017f, B:67:0x0193, B:69:0x0197, B:70:0x019d, B:72:0x01c1, B:73:0x01c7, B:75:0x01eb, B:76:0x01ff, B:77:0x0204, B:54:0x0125, B:56:0x012d, B:58:0x0137), top: B:134:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:76:0x01ff A[Catch: Exception -> 0x0034, TryCatch #1 {Exception -> 0x0034, blocks: (B:12:0x002d, B:61:0x014f, B:63:0x0155, B:64:0x015b, B:66:0x017f, B:67:0x0193, B:69:0x0197, B:70:0x019d, B:72:0x01c1, B:73:0x01c7, B:75:0x01eb, B:76:0x01ff, B:77:0x0204, B:54:0x0125, B:56:0x012d, B:58:0x0137), top: B:134:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:86:0x0245  */
        /* JADX WARN: Code duplicated, block: B:88:0x024d  */
        /* JADX WARN: Code duplicated, block: B:92:0x0269  */
        /* JADX WARN: Code duplicated, block: B:94:0x026c  */
        /* JADX WARN: Code duplicated, block: B:97:0x0288  */
        /* JADX WARN: Code restructure failed: missing block: B:113:0x0329, code lost:
        
            if (r0 == r3) goto L114;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 974
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.viewmodels.VPDNewRecents.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ String $contactName;
        final /* synthetic */ String $contactNumber;
        final /* synthetic */ List<IJRDataModel> $mapperItems;
        int label;
        final /* synthetic */ VPDNewRecents this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public SFMiYa(List<? extends IJRDataModel> list, VPDNewRecents vPDNewRecents, String str, String str2, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$mapperItems = list;
            this.this$0 = vPDNewRecents;
            this.$contactNumber = str;
            this.$contactName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new SFMiYa(this.$mapperItems, this.this$0, this.$contactNumber, this.$contactName, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IJRPaytmDataModel iJRPaytmDataModel;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<IJRDataModel> list = this.$mapperItems;
            String str = this.$contactNumber;
            String str2 = this.$contactName;
            ArrayList arrayList = new ArrayList();
            for (IJRDataModel iJRDataModel : list) {
                if (iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd) {
                    iJRPaytmDataModel = (IJRPaytmDataModel) iJRDataModel;
                } else if (iJRDataModel instanceof ContactDetail) {
                    ContactDetail contactDetail = (ContactDetail) iJRDataModel;
                    contactDetail.setShowContactDataInMapperResult(Boxing.boxBoolean(true));
                    String displayName = contactDetail.getDisplayName();
                    if (displayName == null || !new Regex("\\+?\\d*").matches(displayName)) {
                        contactDetail.setPrimaryPhoneNumber(str);
                    } else {
                        contactDetail.setPrimaryPhoneNumber("");
                    }
                    contactDetail.setContactName(str2);
                    iJRPaytmDataModel = (IJRPaytmDataModel) iJRDataModel;
                } else {
                    iJRPaytmDataModel = null;
                }
                if (iJRPaytmDataModel != null) {
                    arrayList.add(iJRPaytmDataModel);
                }
            }
            this.this$0.pRC4y(new x4.AAnYcst.Gyx10a(arrayList));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        final /* synthetic */ com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR $channelData;
        final /* synthetic */ com.paytm.android.pd.tomobilenew.viewmodels.LNd998w $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VVpVRy(com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR c1149MY3jR, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w lNd998w, Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
            this.$channelData = c1149MY3jR;
            this.$state = lNd998w;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewRecents.this.new VVpVRy(this.$channelData, this.$state, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            com.paytm.android.pd.tomobilenew.viewmodels.LNd998w lNd998w;
            Object value2;
            Object value3;
            Object value4;
            Object value5;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = true;
            if (TextUtils.isDigitsOnly(VPDNewRecents.this.getCurrentQuery()) && VPDNewRecents.this.getCurrentQuery().length() == 10) {
                ChatPayeeUser chatPayeeUser = this.$channelData.eszJ2B0a().getMpcChatChannel().userPaymentInfo;
                String strEImdmIyv = com.paytm.android.pd.tomobile.W7Cnq5.eImdmIyv(chatPayeeUser != null ? chatPayeeUser.getIdentifier() : null);
                if (strEImdmIyv != null && !this.$channelData.eszJ2B0a().getMpcChatChannel().isGroupChannel) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.$state.osx7Pl0E());
                    arrayList.add(strEImdmIyv);
                    ItX6BnZf itX6BnZf = VPDNewRecents.this.recentsScreenState;
                    do {
                        value3 = itX6BnZf.getValue();
                    } while (!itX6BnZf.compareAndSet(value3, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value3, false, false, false, false, false, false, false, false, arrayList, null, null, null, 3839, null)));
                    ContactDetail contactDetailOZ7qYn = this.$state.oZ7qYn();
                    boolean z11 = false;
                    if (CollectionsKt.contains(arrayList, contactDetailOZ7qYn != null ? contactDetailOZ7qYn.getCustomerId() : null)) {
                        ItX6BnZf itX6BnZf2 = VPDNewRecents.this.recentsScreenState;
                        do {
                            value5 = itX6BnZf2.getValue();
                        } while (!itX6BnZf2.compareAndSet(value5, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value5, false, false, false, false, false, false, false, false, null, null, null, null, 3583, null)));
                        VPDNewRecents.this.pRC4y(x4.AAnYcst.JQAVH.eszJ2B0a);
                        z10 = false;
                    }
                    ContactDetail contactDetailDUI84 = this.$state.dUI84();
                    if (CollectionsKt.contains(arrayList, contactDetailDUI84 != null ? contactDetailDUI84.getMerchantId() : null)) {
                        ItX6BnZf itX6BnZf3 = VPDNewRecents.this.recentsScreenState;
                        do {
                            value4 = itX6BnZf3.getValue();
                        } while (!itX6BnZf3.compareAndSet(value4, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value4, false, false, false, false, false, false, false, false, null, null, null, null, 3071, null)));
                        VPDNewRecents.this.pRC4y(x4.AAnYcst.HicDZW.eszJ2B0a);
                    } else {
                        z11 = z10;
                    }
                    if (z11) {
                        VPDNewRecents vPDNewRecents = VPDNewRecents.this;
                        vPDNewRecents.rjEcYLh(vPDNewRecents.getCurrentQuery(), VPDNewRecents.this.utility.getString(p760z3.VI3TfJlk.pd_new_in_your_contacts), this.$state.rjljd6i());
                    }
                }
            } else {
                VPDNewRecents vPDNewRecents2 = VPDNewRecents.this;
                if (vPDNewRecents2.gSaZIdj(vPDNewRecents2.getCurrentQuery())) {
                    ChatPayeeUser chatPayeeUser2 = this.$channelData.eszJ2B0a().getMpcChatChannel().userPaymentInfo;
                    String strEImdmIyv2 = com.paytm.android.pd.tomobile.W7Cnq5.eImdmIyv(chatPayeeUser2 != null ? chatPayeeUser2.getIdentifier() : null);
                    if (strEImdmIyv2 != null && StringsKt.equals(strEImdmIyv2, VPDNewRecents.this.getCurrentQuery(), true) && !this.$channelData.eszJ2B0a().getMpcChatChannel().isGroupChannel) {
                        ItX6BnZf itX6BnZf4 = VPDNewRecents.this.recentsScreenState;
                        do {
                            value = itX6BnZf4.getValue();
                            lNd998w = (com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value;
                        } while (!itX6BnZf4.compareAndSet(value, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY(lNd998w, false, false, false, false, false, false, false, false, CollectionsKt.plus((Collection<? extends String>) lNd998w.osx7Pl0E(), strEImdmIyv2), null, null, null, 3839, null)));
                        if (((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) VPDNewRecents.this.recentsScreenState.getValue()).uYRSwDm()) {
                            VPDNewRecents.this.pRC4y(x4.AAnYcst.Lx1jI.eszJ2B0a);
                            ItX6BnZf itX6BnZf5 = VPDNewRecents.this.recentsScreenState;
                            do {
                                value2 = itX6BnZf5.getValue();
                            } while (!itX6BnZf5.compareAndSet(value2, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value2, false, false, false, false, false, false, false, false, null, null, null, null, 4031, null)));
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.lifecycle.VI3TfJlk $lifecycleOwner;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPDNewRecents this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPDNewRecents vPDNewRecents, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPDNewRecents;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(com.paytm.android.pd.tomobilenew.viewmodels.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                com.paytm.android.pd.tomobilenew.viewmodels.AAnYcst aAnYcst = (com.paytm.android.pd.tomobilenew.viewmodels.AAnYcst) this.L$0;
                com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.eLbhX59K(MapsKt.hashMapOf(TuplesKt.to("screenName", p497q7.SFMiYa.PREF_RECENTS), TuplesKt.to("hasItems", String.valueOf(!aAnYcst.aXYSYCVY().isEmpty()))));
                this.this$0.mContactsData = new ArrayList(aAnYcst.aXYSYCVY());
                VPDNewRecents vPDNewRecents = this.this$0;
                vPDNewRecents.rjEcYLh(vPDNewRecents.getCurrentQuery(), !StringsKt.isBlank(this.this$0.getCurrentQuery()) ? this.this$0.utility.getString(p760z3.VI3TfJlk.pd_new_in_your_contacts) : this.this$0.utility.getString(p760z3.VI3TfJlk.pd_new_contacts_section_title), true);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(androidx.lifecycle.VI3TfJlk vI3TfJlk, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$lifecycleOwner = vI3TfJlk;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            W7Cnq5 w7Cnq5 = VPDNewRecents.this.new W7Cnq5(this.$lifecycleOwner, continuation);
            w7Cnq5.L$0 = obj;
            return w7Cnq5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(androidx.lifecycle.JQAVH.eszJ2B0a(VPDNewRecents.this.fields.eszJ2B0a(), this.$lifecycleOwner, androidx.lifecycle.VI3TfJlk.AAnYcst.STARTED), new MY3jR(VPDNewRecents.this, null)), (QLaNltKD) this.L$0);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        final /* synthetic */ MPCChatChannel $chatChannel;
        final /* synthetic */ String $source;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(MPCChatChannel mPCChatChannel, String str, Continuation<? super XbU7b> continuation) {
            super(2, continuation);
            this.$chatChannel = mPCChatChannel;
            this.$source = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewRecents.this.new XbU7b(this.$chatChannel, this.$source, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            PinUnpinOperation pinUnpinOperation;
            XbU7b xbU7b;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    ResultKt.throwOnFailure(obj);
                    xbU7b = this;
                } else {
                    throw new IllegalStateException(pdEt.qtbZGfxYULwQqGQ);
                }
            } else {
                ResultKt.throwOnFailure(obj);
                VPDNewRecents.this.scrollToTop = false;
                O3.RFQ3AA8 communicator = VPDNewRecents.this.getCommunicator();
                List listListOf = CollectionsKt.listOf(this.$chatChannel);
                if (VPDNewRecents.this.getIsLastSelectedPinned()) {
                    pinUnpinOperation = PinUnpinOperation.UNPIN;
                } else {
                    pinUnpinOperation = PinUnpinOperation.PIN;
                }
                PinUnpinOperation pinUnpinOperation2 = pinUnpinOperation;
                CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY;
                String pulseCategory = VPDNewRecents.this.getSearchListConfig().getPulseCategory();
                String str = this.$source;
                this.label = 1;
                xbU7b = this;
                obj = communicator.kOOHmYh(listListOf, pinUnpinOperation2, verticalId, pulseCategory, str, xbU7b);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!VPDNewRecents.this.getIsLastSelectedPinned() && zBooleanValue && Intrinsics.areEqual(VPDNewRecents.this.configStore.yxejkub().getIsEnable(), Boxing.boxBoolean(true))) {
                VPDNewRecents.this.utility.mTWLV();
            } else if (!zBooleanValue) {
                VPDNewRecents.this.pRC4y(x4.AAnYcst.NUIvmoc.eszJ2B0a);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPDNewRecents(AAnYcst fields, com.paytm.android.pd.tomobile.managers.contacts.AAnYcst contactsManager, H3.MY3jR configStore, com.paytm.android.pd.common.manager.utility.MY3jR utility, G3.MY3jR analytics, p311k4.MY3jR setMapperDataFromRes, com.paytm.android.pd.common.usecases.GU39Hcg previewTextAndDateUseCase, com.paytm.android.pd.common.usecases.LNd998w fetchReceiverVpaProfileDetailsUseCase, com.paytm.android.pd.common.usecases.MY3jR fetchMapperResponseUseCase, UjGBKKw defaultDispatcher, UjGBKKw ioDispatcher, final O3.RFQ3AA8 communicator) {
        super(communicator);
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(contactsManager, "contactsManager");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(setMapperDataFromRes, "setMapperDataFromRes");
        Intrinsics.checkNotNullParameter(previewTextAndDateUseCase, "previewTextAndDateUseCase");
        Intrinsics.checkNotNullParameter(fetchReceiverVpaProfileDetailsUseCase, "fetchReceiverVpaProfileDetailsUseCase");
        Intrinsics.checkNotNullParameter(fetchMapperResponseUseCase, "fetchMapperResponseUseCase");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        this.fields = fields;
        this.contactsManager = contactsManager;
        this.configStore = configStore;
        this.utility = utility;
        this.analytics = analytics;
        this.setMapperDataFromRes = setMapperDataFromRes;
        this.previewTextAndDateUseCase = previewTextAndDateUseCase;
        this.fetchReceiverVpaProfileDetailsUseCase = fetchReceiverVpaProfileDetailsUseCase;
        this.fetchMapperResponseUseCase = fetchMapperResponseUseCase;
        this.defaultDispatcher = defaultDispatcher;
        this.ioDispatcher = ioDispatcher;
        HashSet hashSetHashSetOf = SetsKt.hashSetOf(ChannelCustomType.Customer.INSTANCE, ChannelCustomType.UPI.INSTANCE, ChannelCustomType.Bank.INSTANCE, ChannelCustomType.Merchant.INSTANCE);
        this.DEFAULT_CUSTOM_TYPES_FOR_RECENTS = hashSetHashSetOf;
        this.searchListConfig = new p524r4.VI3TfJlk(com.paytm.android.pd.tomobilenew.viewmodels.N1vNRFSd.RECENT_FRAG, null, 0, G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), null, null, hashSetHashSetOf, false, new MPCChatSourceTracker(null, CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY, null, null, 12, null), false, false, null, false, 7862, null);
        this.mContactsData = new ArrayList();
        this.recentsScreenState = FsJiNjAN.eszJ2B0a(new com.paytm.android.pd.tomobilenew.viewmodels.LNd998w(false, false, false, false, false, false, false, false, null, null, null, null, 4095, null));
        this.recentsStateFlow = RNKsLmd.aXYSYCVY(1, 0, kotlinx.coroutines.channels.MY3jR.DROP_OLDEST, 2, null);
        this.shouldShowIndianCountryCode = true;
        this.chatChannelProvider = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.viewmodels.HicDZW
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPDNewRecents.lfkSI(communicator, this);
            }
        });
        this.currentQuery = "";
        this.previousQuery = "";
        this.searchQueryFlow = FsJiNjAN.eszJ2B0a("");
        jU0WYe();
        wsnPLH(ioDispatcher, new MY3jR(null));
        this.shouldSkipChat = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.viewmodels.JQAVH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(VPDNewRecents.hob1ko(communicator, this));
            }
        });
    }

    public static /* synthetic */ void cSLNcU(VPDNewRecents vPDNewRecents, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str5 = "Search";
        }
        vPDNewRecents.pOWyalWZ(str, str2, str3, str4, str5);
    }

    public static final Unit fgJ48(HashSet hashSet, ChatChannelQuery.Builder updateQuery) {
        Intrinsics.checkNotNullParameter(updateQuery, "$this$updateQuery");
        updateQuery.customTypes = hashSet;
        updateQuery.isFromChat = false;
        return Unit.INSTANCE;
    }

    public static final boolean hob1ko(O3.RFQ3AA8 rfq3aa8, VPDNewRecents vPDNewRecents) {
        String strCeTXybVl = rfq3aa8.ceTXybVl();
        String strK1RnCK1W = rfq3aa8.k1RnCK1W();
        if (strCeTXybVl != null && !StringsKt.isBlank(strCeTXybVl) && strK1RnCK1W != null && !StringsKt.isBlank(strK1RnCK1W)) {
            boolean zAreEqual = Intrinsics.areEqual(vPDNewRecents.configStore.sMxPLer().getEnabled(), Boolean.TRUE);
            List<String> skipStagesList = vPDNewRecents.configStore.sMxPLer().getSkipStagesList();
            Object obj = null;
            if (skipStagesList != null) {
                for (Object obj2 : skipStagesList) {
                    if (StringsKt.equals(strCeTXybVl, (String) obj2, true)) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (String) obj;
            }
            boolean z10 = obj != null;
            boolean zEszJ2B0a = com.paytm.android.pd.tomobile.XbU7b.eszJ2B0a.eszJ2B0a(vPDNewRecents.configStore.sMxPLer().getRollout(), strK1RnCK1W);
            if (zAreEqual && z10 && zEszJ2B0a) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ void jbLylZb7(VPDNewRecents vPDNewRecents, int i10, ContactDetail contactDetail, MPCChatSourceTracker mPCChatSourceTracker, boolean z10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        vPDNewRecents.i79wcYC(i10, contactDetail, mPCChatSourceTracker, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C3.LNd998w l7N8t() {
        return (C3.LNd998w) this.chatChannelProvider.getValue();
    }

    public static final Map lOS5q(VPDNewRecents vPDNewRecents) {
        if (!Intrinsics.areEqual(vPDNewRecents.configStore.hFmLjv().getEnabled(), Boolean.TRUE)) {
            return MapsKt.emptyMap();
        }
        Map<String, Integer> allDigit = vPDNewRecents.configStore.hFmLjv().getAllDigit();
        return allDigit == null ? MapsKt.emptyMap() : allDigit;
    }

    public static final C3.LNd998w lfkSI(O3.RFQ3AA8 rfq3aa8, VPDNewRecents vPDNewRecents) {
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY;
        ChatChannelQuery.Builder builder = new ChatChannelQuery.Builder();
        builder.customTypes = SetsKt.emptySet();
        builder.pageSize = 20;
        builder.customTypes = SetsKt.emptySet();
        builder.enablePlaceholder = true;
        builder.limit = IntCompanionObject.MAX_VALUE;
        builder.shouldFetchLastMessage = true;
        builder.isFromChat = false;
        builder.shouldShowIndianCountryCode = vPDNewRecents.shouldShowIndianCountryCode;
        builder.showPinnedChatsOnTop = false;
        Unit unit = Unit.INSTANCE;
        return rfq3aa8.asrpyB(verticalId, builder.build());
    }

    public static final String sjlceay(VPDNewRecents vPDNewRecents) {
        if (vPDNewRecents.currentQuery.length() > 0) {
            return "search";
        }
        return Intrinsics.areEqual(vPDNewRecents.searchListConfig.getListPurpose(), p524r4.VI3TfJlk.LIST_PURPOSE_SEE_ALL_RECENT) ? "recents_list" : vPDNewRecents.searchListConfig.getListPurpose();
    }

    public static final Map tsmgBj0M(VPDNewRecents vPDNewRecents, String str) {
        if (Intrinsics.areEqual(vPDNewRecents.configStore.hFmLjv().getEnabled(), Boolean.TRUE)) {
            int length = str.length();
            Integer alphabetLimit = vPDNewRecents.configStore.hFmLjv().getAlphabetLimit();
            if (length >= (alphabetLimit != null ? alphabetLimit.intValue() : 3)) {
                Map<String, Integer> alphabets = vPDNewRecents.configStore.hFmLjv().getAlphabets();
                return alphabets == null ? MapsKt.emptyMap() : alphabets;
            }
        }
        return MapsKt.emptyMap();
    }

    public static /* synthetic */ void vOPeUOp(VPDNewRecents vPDNewRecents, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        vPDNewRecents.ziEMq(str);
    }

    public final boolean aVvcBYIN() {
        return this.utility.rjljd6i();
    }

    public final void adXMZ(Pair data) {
        VPDBaseViewModel.mdZSo(this, null, new Bv3FS(data, null), 1, null);
    }

    public final boolean ahGz5t() {
        return ((Boolean) this.shouldSkipChat.getValue()).booleanValue();
    }

    public final void b1ka9(String resultSource) {
        String str;
        Intrinsics.checkNotNullParameter(resultSource, "resultSource");
        if (this.configStore.aXYSYCVY()) {
            String string = StringsKt.trim((CharSequence) this.currentQuery).toString();
            if (gSaZIdj(string)) {
                str = "vpa";
            } else if (string.length() <= 0 || !TextUtils.isDigitsOnly(string)) {
                return;
            } else {
                str = "number";
            }
            String str2 = str;
            G3.MY3jR mY3jR = this.analytics;
            String value = G3.LNd998w.TO_MOBILE_REVAMP_SEARCH_RESULT_CLICKED_2.getValue();
            String pulseCategory = this.searchListConfig.getPulseCategory();
            String parentScreenName = this.searchListConfig.getParentScreenName();
            String strValueOf = String.valueOf(string.length());
            String entrySource = this.searchListConfig.getEntrySource();
            if (StringsKt.isBlank(entrySource)) {
                entrySource = this.searchListConfig.getListPurpose();
            }
            mY3jR.ivfTYNl(new G3.XbU7b(pulseCategory, value, parentScreenName, str2, resultSource, strValueOf, null, null, null, null, entrySource, null, 3008, null));
        }
    }

    public final void bJqVw(androidx.lifecycle.VI3TfJlk lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (aVvcBYIN()) {
            e6rmnLZn(lifecycleOwner);
            return;
        }
        this.mContactsData.clear();
        this.mContactsData.add(jG8vLKI());
        if (nDrscDv()) {
            pRC4y(new x4.AAnYcst.VVpVRy(sgsBv()));
        } else {
            pRC4y(new x4.AAnYcst.VVpVRy(this.mContactsData));
        }
    }

    public final void bx8pGa(ContactDetail contactDetail, int position, p524r4.VI3TfJlk searchListConfig, String currentSearchQuery, Function1 launchedForResultCallback) {
        String strQIyFhFZs;
        String strQIyFhFZs2;
        String str;
        String merchantId;
        String customerId;
        Intrinsics.checkNotNullParameter(contactDetail, "contactDetail");
        Intrinsics.checkNotNullParameter(searchListConfig, "searchListConfig");
        Intrinsics.checkNotNullParameter(currentSearchQuery, "currentSearchQuery");
        String pulseCategory = searchListConfig.getPulseCategory();
        if (StringsKt.equals(p219h4.RFQ3AA8.TYPE_PERSON, contactDetail.getReceiverType(), true) && (customerId = contactDetail.getCustomerId()) != null && !StringsKt.isBlank(customerId)) {
            String customerId2 = contactDetail.getCustomerId();
            strQIyFhFZs = qIyFhFZs(false, !(customerId2 == null || StringsKt.isBlank(customerId2)));
            b1ka9(gQqCm());
            if (launchedForResultCallback != null) {
                launchedForResultCallback.invoke(contactDetail);
            } else {
                jbLylZb7(this, com.paytm.android.pd.tomobile.entity.VVpVRy.CUSTOMER_ID.getMode(), contactDetail, MPCChatSourceTracker.copy$default(searchListConfig.getSource(), jZtQfzH(), null, MapsKt.plus(searchListConfig.getSource().getAnLabels(), MapsKt.mapOf(TuplesKt.to("event_category", pulseCategory), TuplesKt.to("event_label5", "search"), TuplesKt.to("event_label6", strQIyFhFZs))), null, 10, null), false, 8, null);
            }
        } else {
            if (!StringsKt.equals("MERCHANT", contactDetail.getReceiverType(), true) || (merchantId = contactDetail.getMerchantId()) == null || StringsKt.isBlank(merchantId)) {
                String vpa = contactDetail.getVpa();
                if (vpa == null || StringsKt.isBlank(vpa)) {
                    String primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
                    if (primaryPhoneNumber == null || StringsKt.isBlank(primaryPhoneNumber)) {
                        strQIyFhFZs = "";
                    } else {
                        b1ka9(gQqCm());
                        strQIyFhFZs2 = "new_mobile_no";
                        if (launchedForResultCallback != null) {
                            launchedForResultCallback.invoke(contactDetail);
                        } else {
                            i79wcYC(com.paytm.android.pd.tomobile.entity.VVpVRy.MOBILE_NUMBER.getMode(), contactDetail, MPCChatSourceTracker.copy$default(searchListConfig.getSource(), jZtQfzH(), null, MapsKt.plus(searchListConfig.getSource().getAnLabels(), MapsKt.mapOf(TuplesKt.to("event_category", pulseCategory), TuplesKt.to("event_label5", "search"), TuplesKt.to("event_label6", "new_mobile_no"))), null, 10, null), true);
                        }
                    }
                } else {
                    strQIyFhFZs2 = qIyFhFZs(false, false);
                    b1ka9(gSaZIdj(StringsKt.trim((CharSequence) this.currentQuery).toString()) ? "new_vpa" : gQqCm());
                    if (launchedForResultCallback != null) {
                        launchedForResultCallback.invoke(contactDetail);
                    } else {
                        i79wcYC(com.paytm.android.pd.tomobile.entity.VVpVRy.VPA.getMode(), contactDetail, MPCChatSourceTracker.copy$default(searchListConfig.getSource(), jZtQfzH(), null, MapsKt.plus(searchListConfig.getSource().getAnLabels(), MapsKt.mapOf(TuplesKt.to("event_category", pulseCategory), TuplesKt.to("event_label5", "search"), TuplesKt.to("event_label6", strQIyFhFZs2))), null, 10, null), true);
                    }
                }
                str = strQIyFhFZs2;
                cSLNcU(this, String.valueOf(position), "", str, "", null, 16, null);
                c8t6q();
            }
            String merchantId2 = contactDetail.getMerchantId();
            strQIyFhFZs = qIyFhFZs(true, !(merchantId2 == null || StringsKt.isBlank(merchantId2)));
            b1ka9(gQqCm());
            if (launchedForResultCallback != null) {
                launchedForResultCallback.invoke(contactDetail);
            } else {
                jbLylZb7(this, com.paytm.android.pd.tomobile.entity.VVpVRy.MID.getMode(), contactDetail, MPCChatSourceTracker.copy$default(searchListConfig.getSource(), jZtQfzH(), null, MapsKt.plus(searchListConfig.getSource().getAnLabels(), MapsKt.mapOf(TuplesKt.to("event_category", pulseCategory), TuplesKt.to("event_label5", "search"), TuplesKt.to("event_label6", strQIyFhFZs))), null, 10, null), false, 8, null);
            }
        }
        str = strQIyFhFZs;
        cSLNcU(this, String.valueOf(position), "", str, "", null, 16, null);
        c8t6q();
    }

    public final long bxY7oY() {
        return this.configStore.nZaGFW();
    }

    public final void c8t6q() {
        String str;
        boolean z10 = this.showPersonalDetails;
        if (z10 && this.showBusinessDetails) {
            str = "Both";
        } else if (z10) {
            str = "Personal";
        } else if (!this.showBusinessDetails) {
            return;
        } else {
            str = "Merchant";
        }
        String str2 = str;
        boolean z11 = z10 && ((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.recentsScreenState.getValue()).ivfTYNl().keySet().contains(this.currentQuery);
        G3.MY3jR mY3jR = this.analytics;
        String value = G3.LNd998w.TO_MOBILE_REVAMP_MAPPER_RESULT_CLICKED.getValue();
        String pulseCategory = this.searchListConfig.getPulseCategory();
        String parentScreenName = this.searchListConfig.getParentScreenName();
        String strValueOf = String.valueOf(this.searchListConfig.getParentTabIndex());
        String strValueOf2 = String.valueOf(z11);
        String entrySource = this.searchListConfig.getEntrySource();
        if (StringsKt.isBlank(entrySource)) {
            entrySource = this.searchListConfig.getListPurpose();
        }
        mY3jR.ivfTYNl(new G3.XbU7b(pulseCategory, value, parentScreenName, strValueOf, str2, strValueOf2, null, null, null, null, entrySource, null, 3008, null));
    }

    /* JADX INFO: renamed from: cC1u7, reason: from getter */
    public final ItX6BnZf getSearchQueryFlow() {
        return this.searchQueryFlow;
    }

    public final void cD2sVQK(boolean z10) {
        this.isLastSelectedPinned = z10;
    }

    public final boolean csdTuPIG() {
        return this.searchListConfig.getListingType() == r4.VI3TfJlk.AAnYcst.ONLY_RECENTS || this.searchListConfig.getListingType() == r4.VI3TfJlk.AAnYcst.ALL || this.currentQuery.length() > 0;
    }

    public final void d1Kf5(List updatedMapperList, ContactDetail item, boolean showContactsDetailsInMapper, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w state) {
        item.setShowContactDataInMapperResult(Boolean.valueOf(showContactsDetailsInMapper));
        Pair pair = (Pair) state.ivfTYNl().get(this.currentQuery);
        item.setContactName(pair != null ? (String) pair.getSecond() : null);
        String displayName = item.getDisplayName();
        if (displayName != null && new Regex("\\+?\\d*").matches(displayName)) {
            item.setPrimaryPhoneNumber("");
        }
        updatedMapperList.add(item);
    }

    public final void dPwO8aR(ReceiverUserState receiverUserState, Function1 launchedForResultCallback) {
        b1ka9(gQqCm());
        cSLNcU(this, "0", "", "new_mobile_no", "", null, 16, null);
        String strRJCQt16 = this.utility.rJCQt16(this.currentQuery);
        if (strRJCQt16.length() <= 0 || !com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a.uYRSwDm(strRJCQt16)) {
            pRC4y(new x4.AAnYcst.XbU7b(x4.N1vNRFSd.LNd998w.eLbhX59K));
            return;
        }
        ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, strRJCQt16, 0, null, null, null, null, 4031, null);
        contactDetail.setEnteredMobileNo(Boolean.TRUE);
        contactDetail.setReceiverUserState(receiverUserState);
        contactDetail.setInputStringCheck(this.currentQuery);
        if (launchedForResultCallback != null) {
            launchedForResultCallback.invoke(contactDetail);
        } else {
            i79wcYC(com.paytm.android.pd.tomobile.entity.VVpVRy.MOBILE_NUMBER.getMode(), contactDetail, MPCChatSourceTracker.copy$default(this.searchListConfig.getSource(), jZtQfzH(), null, MapsKt.plus(this.searchListConfig.getSource().getAnLabels(), MapsKt.mapOf(TuplesKt.to("event_category", this.searchListConfig.getPulseCategory()), TuplesKt.to("event_label5", "contacts"), TuplesKt.to("event_label6", "contacts"))), null, 10, null), true);
        }
        rJf1uA1G("Mobile Number");
    }

    public final void dalcauvV(com.paytm.android.pd.tomobile.managers.contacts.MY3jR.AAnYcst contactResult, String query) {
        LinkedHashMap linkedHashMap;
        String strRJCQt16;
        String contactName;
        List listEszJ2B0a = contactResult.eszJ2B0a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEszJ2B0a) {
            if (obj instanceof ContactDetail) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (true) {
            pair = null;
            pair = null;
            Pair pair = null;
            if (!it2.hasNext()) {
                break;
            }
            ContactDetail contactDetail = (ContactDetail) it2.next();
            String primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
            if (primaryPhoneNumber != null && (strRJCQt16 = this.utility.rJCQt16(primaryPhoneNumber)) != null && (contactName = contactDetail.getContactName()) != null) {
                pair = new Pair(strRJCQt16, contactName);
            }
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
        for (Object obj2 : arrayList2) {
            linkedHashMap2.put((String) ((Pair) obj2).getFirst(), obj2);
        }
        ItX6BnZf itX6BnZf = this.recentsScreenState;
        while (true) {
            Object value = itX6BnZf.getValue();
            linkedHashMap = linkedHashMap2;
            if (itX6BnZf.compareAndSet(value, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value, false, false, false, false, false, false, false, false, null, null, null, linkedHashMap, 2047, null))) {
                break;
            } else {
                linkedHashMap2 = linkedHashMap;
            }
        }
        if (!xAtQNfA()) {
            pRC4y(new x4.AAnYcst.VVpVRy(contactResult.eszJ2B0a()));
            return;
        }
        com.paytm.android.pd.tomobilenew.viewmodels.LNd998w lNd998w = (com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.recentsScreenState.getValue();
        List listEszJ2B0a2 = contactResult.eszJ2B0a();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listEszJ2B0a2) {
            if (obj3 instanceof ContactDetail) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj4 : arrayList3) {
            Set setKeySet = linkedHashMap.keySet();
            String primaryPhoneNumber2 = ((ContactDetail) obj4).getPrimaryPhoneNumber();
            if (!CollectionsKt.contains(setKeySet, primaryPhoneNumber2 != null ? this.utility.rJCQt16(primaryPhoneNumber2) : null)) {
                arrayList4.add(obj4);
            }
        }
        pRC4y(new x4.AAnYcst.VVpVRy(arrayList4));
        Pair pair2 = (Pair) lNd998w.ivfTYNl().get(query);
        String str = pair2 != null ? (String) pair2.getFirst() : null;
        Pair pair3 = (Pair) lNd998w.ivfTYNl().get(query);
        pRC4y(new x4.AAnYcst.Jg4Z0Io9(str, pair3 != null ? (String) pair3.getSecond() : null));
    }

    public final void dqdxF(List mapperItems, String contactName, String contactNumber) {
        Intrinsics.checkNotNullParameter(mapperItems, "mapperItems");
        wsnPLH(this.defaultDispatcher, new SFMiYa(mapperItems, this, contactNumber, contactName, null));
    }

    public final void e6rmnLZn(androidx.lifecycle.VI3TfJlk lifecycleOwner) {
        IDClkQ0 iDClkQ0 = this.contactsObserverJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.zDWsfFRp();
        this.contactsObserverJob = wsnPLH(this.defaultDispatcher, new W7Cnq5(lifecycleOwner, null));
    }

    /* JADX INFO: renamed from: eeLOeo0r, reason: from getter */
    public final p524r4.VI3TfJlk getSearchListConfig() {
        return this.searchListConfig;
    }

    public final boolean eexffCIX(boolean justBlocked) {
        return justBlocked && jeZdGEk(true);
    }

    public final void ewis9(String vpaHandle) {
        Intrinsics.checkNotNullParameter(vpaHandle, "vpaHandle");
        G3.MY3jR mY3jR = this.analytics;
        String value = G3.LNd998w.TO_MOBILE_REVAMP_UPI_RESULT_CLICKED.getValue();
        String pulseCategory = this.searchListConfig.getPulseCategory();
        String parentScreenName = this.searchListConfig.getParentScreenName();
        String strValueOf = String.valueOf(this.searchListConfig.getParentTabIndex());
        String entrySource = this.searchListConfig.getEntrySource();
        if (StringsKt.isBlank(entrySource)) {
            entrySource = this.searchListConfig.getListPurpose();
        }
        mY3jR.ivfTYNl(new G3.XbU7b(pulseCategory, value, parentScreenName, strValueOf, vpaHandle, null, null, null, null, null, entrySource, null, 3040, null));
    }

    public final void f65E22u(int itemCount) {
        if (itemCount >= 1) {
            pRC4y(x4.AAnYcst.N1vNRFSd.eszJ2B0a);
            pVONR3(true);
        } else {
            if (this.currentQuery.length() == 0) {
                pRC4y(new x4.AAnYcst.XbU7b(x4.N1vNRFSd.AAnYcst.eLbhX59K));
            }
            pVONR3(false);
        }
    }

    public final String gQqCm() {
        return ((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.recentsScreenState.getValue()).ivfTYNl().keySet().contains(this.currentQuery) ? "mapper_contacts" : "mapper";
    }

    public final boolean gSaZIdj(String query) {
        int i10 = 0;
        for (int i11 = 0; i11 < query.length(); i11++) {
            if (query.charAt(i11) == '@') {
                i10++;
            }
        }
        return i10 == 1 && StringsKt.last(query) != '@';
    }

    public final boolean gW1Jxr() {
        return !aVvcBYIN() && this.searchListConfig.getListingType() == r4.VI3TfJlk.AAnYcst.ONLY_CONTACTS;
    }

    public final void hLnhOuCL() {
        if (aVvcBYIN() || !this.isContactPermissionVerdictResolved || this.isContactAccessImpressionPulseSent) {
            return;
        }
        this.isContactAccessImpressionPulseSent = true;
        boolean z10 = this.isContactPermissionBlocked;
        G3.MY3jR mY3jR = this.analytics;
        String pulseCategory = this.searchListConfig.getPulseCategory();
        String parentScreenName = this.searchListConfig.getParentScreenName();
        String value = G3.LNd998w.TO_MOBILE_REVAMP_CONTACT_ACCESS_IMPRESSION.getValue();
        String strValueOf = String.valueOf(this.searchListConfig.getParentTabIndex());
        String value2 = p524r4.XbU7b.Companion.eszJ2B0a(z10).getValue();
        String entrySource = this.searchListConfig.getEntrySource();
        if (StringsKt.isBlank(entrySource)) {
            entrySource = this.searchListConfig.getListPurpose();
        }
        mY3jR.ivfTYNl(new G3.XbU7b(pulseCategory, value, parentScreenName, strValueOf, value2, null, null, null, null, null, entrySource, null, 3040, null));
    }

    public final boolean hvhb3(MPCChatChannel channel, Map labels) {
        int mode;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(labels, "labels");
        if (channel.isGroupChannel) {
            return false;
        }
        ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, null, 0, null, null, null, null, 4095, null);
        contactDetail.setPrimaryPhoneNumber(channel.phoneNumber);
        contactDetail.setEnteredMobileNo(Boolean.TRUE);
        contactDetail.setInputStringCheck(this.currentQuery);
        ChatPayeeUser chatPayeeUser = channel.userPaymentInfo;
        if (chatPayeeUser instanceof MerchantChatPayeeUser) {
            contactDetail.setMerchantId(((MerchantChatPayeeUser) chatPayeeUser).getIdentifier());
            mode = com.paytm.android.pd.tomobile.entity.VVpVRy.MID.getMode();
        } else {
            if (!(chatPayeeUser instanceof CustomerChatPayeeUser)) {
                return false;
            }
            contactDetail.setCustomerId(((CustomerChatPayeeUser) chatPayeeUser).getIdentifier());
            mode = com.paytm.android.pd.tomobile.entity.VVpVRy.CUSTOMER_ID.getMode();
        }
        jbLylZb7(this, mode, contactDetail, MPCChatSourceTracker.copy$default(this.searchListConfig.getSource(), jZtQfzH(), null, MapsKt.plus(this.searchListConfig.getSource().getAnLabels(), labels), null, 10, null), false, 8, null);
        return true;
    }

    public final void i79wcYC(int transferMode, ContactDetail payee, MPCChatSourceTracker sourceTracker, boolean shouldOverrideCustomerIDPriority) {
        ContactDetail contactDetailCopy = payee.copy();
        if (Intrinsics.areEqual(contactDetailCopy.getShowContactDataInMapperResult(), Boolean.TRUE)) {
            contactDetailCopy.setDisplayName("");
        }
        Map<String, String> extraInfo = sourceTracker.getExtraInfo();
        String vpa = contactDetailCopy.getVpa();
        if (vpa != null && !StringsKt.isBlank(vpa)) {
            extraInfo = MapsKt.plus(extraInfo, MapsKt.mapOf(TuplesKt.to("p2mt_mapper_vpa", vpa)));
            if (Intrinsics.areEqual(this.currentQuery, vpa)) {
                extraInfo = MapsKt.plus(extraInfo, MapsKt.mapOf(TuplesKt.to("mte_cust_id_vpa_dont_use", vpa)));
            }
        }
        pRC4y(new x4.AAnYcst.Bv3FS(transferMode, contactDetailCopy, shouldOverrideCustomerIDPriority, contactDetailCopy.getIsEnteredMobileNo(), MPCChatSourceTracker.copy$default(sourceTracker, null, null, null, extraInfo, 7, null)));
    }

    public final boolean iAHTCl() {
        if (this.currentQuery.length() > 0) {
            return true;
        }
        if (this.searchListConfig.getContactsEnabled()) {
            return this.searchListConfig.getListingType() == r4.VI3TfJlk.AAnYcst.ONLY_CONTACTS || this.searchListConfig.getListingType() == r4.VI3TfJlk.AAnYcst.ALL;
        }
        return false;
    }

    public final Object ioVdxLDA(com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.C1149MY3jR c1149MY3jR, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w lNd998w, Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(this.defaultDispatcher, new VVpVRy(c1149MY3jR, lNd998w, null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final boolean iu8f9oI(String userQuery) {
        String strSubstring = userQuery.substring(StringsKt.indexOf$default((CharSequence) userQuery, "@", 0, false, 6, (Object) null) + 1, userQuery.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return com.paytm.android.pd.tomobile.HicDZW.eszJ2B0a.qLLw0g().contains(strSubstring);
    }

    public final ArrayList j7Fl83(String headerTitle) {
        ArrayList arrayList = new ArrayList();
        if (!this.mContactsData.isEmpty()) {
            com.paytm.android.pd.tomobile.entity.N1vNRFSd n1vNRFSd = new com.paytm.android.pd.tomobile.entity.N1vNRFSd();
            n1vNRFSd.setTitle(headerTitle);
            n1vNRFSd.setGroupId(3);
            arrayList.add(n1vNRFSd);
            arrayList.addAll(this.mContactsData);
        }
        return arrayList;
    }

    public final com.paytm.android.pd.tomobile.entity.RFQ3AA8 jG8vLKI() {
        return new com.paytm.android.pd.tomobile.entity.RFQ3AA8(this.utility.getString(p760z3.VI3TfJlk.pd_new_permission_small_banner_title), this.utility.getString(p760z3.VI3TfJlk.pd_new_permission_small_banner_subtitle));
    }

    public final void jHZuq(String errorResp) {
        if (((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.recentsScreenState.getValue()).eLbhX59K() || ((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.recentsScreenState.getValue()).zDWsfFRp()) {
            pRC4y(p703x4.AAnYcst.C2329AAnYcst.eszJ2B0a);
        } else {
            ziEMq(errorResp);
        }
    }

    public final void jU0WYe() {
        wsnPLH(this.defaultDispatcher, new JQAVH(null));
    }

    public final String jZtQfzH() {
        String str = StringsKt.isBlank(this.currentQuery) ? "mt_toMobile" : "mt_toMobileSearch";
        String name = this.searchListConfig.getSource().getName();
        if (name == null || name.length() == 0) {
            return str;
        }
        return name + "_" + str;
    }

    public final boolean jeZdGEk(boolean blocked) {
        boolean z10 = this.isContactPermissionVerdictResolved;
        this.isContactPermissionVerdictResolved = true;
        if (z10 && this.isContactPermissionBlocked == blocked) {
            return false;
        }
        this.isContactPermissionBlocked = blocked;
        return true;
    }

    public final void kD6QDVn(String errorEventName) {
        Intrinsics.checkNotNullParameter(errorEventName, "errorEventName");
        this.analytics.ivfTYNl(new G3.XbU7b(this.searchListConfig.getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_ERROR_SCREENS.getValue(), this.searchListConfig.getParentScreenName(), String.valueOf(this.searchListConfig.getParentTabIndex()), com.paytm.android.pd.tomobile.W7Cnq5.oZ7qYn(this.currentQuery), errorEventName, this.searchListConfig.getListPurpose(), null, null, null, null, null, 3968, null));
    }

    public final void lyNDS(p250i4.AAnYcst data) {
        p250i4.RFQ3AA8 rfq3aa8;
        String strEszJ2B0a;
        Object value;
        List<p250i4.RFQ3AA8> receiverVpaResponse = data.getReceiverVpaResponse();
        if (receiverVpaResponse == null || (rfq3aa8 = (p250i4.RFQ3AA8) CollectionsKt.firstOrNull((List) receiverVpaResponse)) == null) {
            return;
        }
        String vpa = rfq3aa8.getVpa();
        if (vpa == null) {
            vpa = this.currentQuery;
        }
        List<String> listOsx7Pl0E = ((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.recentsScreenState.getValue()).osx7Pl0E();
        if (!(listOsx7Pl0E instanceof Collection) || !listOsx7Pl0E.isEmpty()) {
            for (String str : listOsx7Pl0E) {
                if (StringsKt.equals(str, vpa, true) || StringsKt.equals(str, this.currentQuery, true)) {
                    return;
                }
            }
        }
        ContactDetail contactDetail = new ContactDetail(null, null, null, null, null, null, null, 0, null, null, null, null, 4095, null);
        contactDetail.setVpa(rfq3aa8.getVpa());
        contactDetail.setIfsc(rfq3aa8.getIfsc());
        contactDetail.setDisplayName(rfq3aa8.getTitle());
        contactDetail.setInstrumentImageUrl(rfq3aa8.getSubTextLogoUrl());
        String title = rfq3aa8.getTitle();
        if (title == null || (strEszJ2B0a = Yc.W7Cnq5.eszJ2B0a(title)) == null) {
            strEszJ2B0a = "#56CCDE";
        }
        contactDetail.setDisplayProfileHex(strEszJ2B0a);
        contactDetail.setSubText2(rfq3aa8.getSubText());
        contactDetail.setCustomerId(rfq3aa8.getCustId());
        contactDetail.setInputStringCheck(this.currentQuery);
        contactDetail.setReceiverItem(Boolean.TRUE);
        contactDetail.setShowVerifiedTick(this.configStore.oG3PNj().getVpaVerifiedTick());
        com.paytm.android.pd.tomobile.entity.N1vNRFSd n1vNRFSd = new com.paytm.android.pd.tomobile.entity.N1vNRFSd();
        n1vNRFSd.setGroupId(1003);
        n1vNRFSd.setTitle(this.utility.getString(p760z3.VI3TfJlk.pd_new_verified_details));
        Unit unit = Unit.INSTANCE;
        pRC4y(new x4.AAnYcst.U080F(CollectionsKt.listOf((Object[]) new IJRPaytmDataModel[]{n1vNRFSd, contactDetail})));
        ItX6BnZf itX6BnZf = this.recentsScreenState;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value, false, false, false, false, false, false, true, false, null, null, null, null, 4031, null)));
    }

    public final void m9CVKvQy() {
        String str;
        G3.MY3jR mY3jR = this.analytics;
        String value = G3.LNd998w.TO_MOBILE_REVAMP_FAV_CLICK.getValue();
        String pulseCategory = this.searchListConfig.getPulseCategory();
        String parentScreenName = this.searchListConfig.getParentScreenName();
        String strValueOf = String.valueOf(this.searchListConfig.getParentTabIndex());
        String str2 = this.isLastSelectedPinned ? "removed_from_favourite" : "marked_favourite";
        String strSjlceay = sjlceay(this);
        MPCChatChannel mPCChatChannel = this.lastSelectedChannel;
        if (mPCChatChannel == null || (str = mPCChatChannel.customType) == null) {
            str = "N/A";
        }
        mY3jR.ivfTYNl(new G3.XbU7b(pulseCategory, value, parentScreenName, strValueOf, str2, strSjlceay, str, null, null, null, null, null, 3968, null));
    }

    /* JADX INFO: renamed from: mHsPVeZ1, reason: from getter */
    public final boolean getIsLastSelectedPinned() {
        return this.isLastSelectedPinned;
    }

    public final void mVdmkF(String currentSearchQuery, boolean hasContactPermission) {
        Intrinsics.checkNotNullParameter(currentSearchQuery, "currentSearchQuery");
        G3.MY3jR mY3jR = this.analytics;
        String pulseCategory = this.searchListConfig.getPulseCategory();
        String parentScreenName = this.searchListConfig.getParentScreenName();
        String value = G3.LNd998w.TO_MOBILE_REVAMP_MOBILE_TYPED_IN_SEARCH_BAR.getValue();
        String strValueOf = String.valueOf(this.searchListConfig.getParentTabIndex());
        String strOZ7qYn = com.paytm.android.pd.tomobile.W7Cnq5.oZ7qYn(currentSearchQuery);
        String strValueOf2 = String.valueOf(currentSearchQuery.length());
        String strValueOf3 = String.valueOf(hasContactPermission);
        String entrySource = this.searchListConfig.getEntrySource();
        if (StringsKt.isBlank(entrySource)) {
            entrySource = this.searchListConfig.getListPurpose();
        }
        mY3jR.ivfTYNl(new G3.XbU7b(pulseCategory, value, parentScreenName, strValueOf, strOZ7qYn, "", strValueOf2, strValueOf3, null, null, entrySource, null, 2816, null));
    }

    public final String mVyDwN(ContactDetail item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!TextUtils.isEmpty(item.getImageUrl())) {
            return "oauth";
        }
        String localImageUrl = item.getLocalImageUrl();
        return (localImageUrl == null || localImageUrl.length() == 0) ? "none" : "phonebook";
    }

    public final void mam7B(boolean showPersonalDetails, boolean showBusinessDetails) {
        String str;
        this.showPersonalDetails = showPersonalDetails;
        this.showBusinessDetails = showBusinessDetails;
        if (showPersonalDetails && showBusinessDetails) {
            str = "Both";
        } else if (showPersonalDetails) {
            str = "Personal";
        } else if (!showBusinessDetails) {
            return;
        } else {
            str = "Merchant";
        }
        String str2 = str;
        boolean z10 = showPersonalDetails && ((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.recentsScreenState.getValue()).ivfTYNl().keySet().contains(this.currentQuery);
        G3.MY3jR mY3jR = this.analytics;
        String value = G3.LNd998w.TO_MOBILE_REVAMP_MAPPER_RESULT_SHOWN.getValue();
        String pulseCategory = this.searchListConfig.getPulseCategory();
        String parentScreenName = this.searchListConfig.getParentScreenName();
        String strValueOf = String.valueOf(this.searchListConfig.getParentTabIndex());
        String strValueOf2 = String.valueOf(z10);
        String entrySource = this.searchListConfig.getEntrySource();
        if (StringsKt.isBlank(entrySource)) {
            entrySource = this.searchListConfig.getListPurpose();
        }
        mY3jR.ivfTYNl(new G3.XbU7b(pulseCategory, value, parentScreenName, strValueOf, str2, strValueOf2, null, null, null, null, entrySource, null, 3008, null));
    }

    public final boolean nDrscDv() {
        if (aVvcBYIN()) {
            return false;
        }
        return (this.searchListConfig.getListingType() == r4.VI3TfJlk.AAnYcst.ONLY_CONTACTS || this.searchListConfig.getListingType() == r4.VI3TfJlk.AAnYcst.ALL) && this.currentQuery.length() == 0;
    }

    public final void nMgzJAb() {
        IDClkQ0 iDClkQ0 = this.recentsObserverJob;
        if (iDClkQ0 == null || (iDClkQ0 != null && iDClkQ0.yxejkub())) {
            this.recentsObserverJob = wsnPLH(this.defaultDispatcher, new GU39Hcg(null));
        }
    }

    public final void nuVNgEgU() {
        pRC4y(x4.AAnYcst.LNd998w.eszJ2B0a);
    }

    public final void ovlLw(String query, String title, boolean isContactsPermissionGranted) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(title, "title");
        if (!Intrinsics.areEqual(query, this.currentQuery)) {
            this.previousQuery = this.currentQuery;
            this.scrollToTop = true;
        }
        this.currentQuery = query;
        x2wCHV(isContactsPermissionGranted);
        IDClkQ0 iDClkQ0 = this.recentsFilterJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.recentsFilterJob = wsnPLH(this.defaultDispatcher, new Lx1jI(query, null));
        rjEcYLh(query, title, isContactsPermissionGranted);
        ywA25jds(query);
    }

    public final String p7HVIC(String inputString) {
        return inputString.length() > 10 ? this.utility.rJCQt16(inputString) : inputString;
    }

    public final com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst p9kPGd() {
        boolean showRecentTitleInZeroState = this.searchListConfig.getShowRecentTitleInZeroState();
        String string = this.utility.getString(p760z3.VI3TfJlk.pd_new_recents_section_title);
        if (!StringsKt.isBlank(this.currentQuery) || showRecentTitleInZeroState) {
            return new com.paytm.android.pd.tomobilenew.viewmodels.MY3jR.AAnYcst(string, null, 2, null);
        }
        return null;
    }

    public final void pOWyalWZ(String itemPosition, String customType, String itemType, String recipientStatus, String itemFoundIn) {
        Intrinsics.checkNotNullParameter(itemPosition, "itemPosition");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(recipientStatus, "recipientStatus");
        Intrinsics.checkNotNullParameter(itemFoundIn, "itemFoundIn");
        G3.MY3jR mY3jR = this.analytics;
        String value = G3.LNd998w.TO_MOBILE_REVAMP_BENEFICIARY_ITEM_CLICK.getValue();
        String pulseCategory = this.searchListConfig.getPulseCategory();
        String parentScreenName = this.searchListConfig.getParentScreenName();
        String strValueOf = String.valueOf(this.searchListConfig.getParentTabIndex());
        String strOZ7qYn = com.paytm.android.pd.tomobile.W7Cnq5.oZ7qYn(this.currentQuery);
        String entrySource = this.searchListConfig.getEntrySource();
        if (StringsKt.isBlank(entrySource)) {
            entrySource = this.searchListConfig.getListPurpose();
        }
        mY3jR.ivfTYNl(new G3.XbU7b(pulseCategory, value, parentScreenName, strValueOf, itemPosition, strOZ7qYn, customType, itemFoundIn, itemType, recipientStatus, entrySource, null, EmiUtil.EMI_PLAN_REQUEST_CODE, null));
    }

    public final void pVONR3(boolean value) {
        Object value2;
        ItX6BnZf itX6BnZf = this.recentsScreenState;
        do {
            value2 = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value2, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value2, false, false, value, false, false, false, false, false, null, null, null, null, 4091, null)));
        this.recentsStateFlow.eLbhX59K(Boolean.TRUE);
    }

    public final void puVo4fuE(MPCChatChannel mPCChatChannel) {
        this.lastSelectedChannel = mPCChatChannel;
    }

    public final String qIyFhFZs(boolean isBusiness, boolean isPaytmUser) {
        boolean z10 = this.showPersonalDetails && this.showBusinessDetails;
        if (!isPaytmUser && !z10) {
            return "verified_npci";
        }
        if (isPaytmUser && !z10) {
            return "verified_paytm";
        }
        if (!isPaytmUser || isBusiness) {
            return isPaytmUser ? "verified_paytm_business" : "";
        }
        return "verified_paytm_personal";
    }

    public final void quq9gmL(p524r4.VI3TfJlk searchListConfig) {
        Intrinsics.checkNotNullParameter(searchListConfig, "searchListConfig");
        this.searchListConfig = searchListConfig;
        final HashSet<ChannelCustomType> customTypesForRecents = searchListConfig.getCustomTypesForRecents();
        C3.LNd998w.MY3jR.eszJ2B0a(l7N8t(), 0L, new Function1() { // from class: com.paytm.android.pd.tomobilenew.viewmodels.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VPDNewRecents.fgJ48(customTypesForRecents, (ChatChannelQuery.Builder) obj);
            }
        }, 1, null);
        if (!aVvcBYIN() && this.mContactsData.isEmpty()) {
            this.mContactsData.add(jG8vLKI());
        }
        String str = this.currentQuery;
        rjEcYLh(str, !StringsKt.isBlank(str) ? this.utility.getString(p760z3.VI3TfJlk.pd_new_in_your_contacts) : this.utility.getString(p760z3.VI3TfJlk.pd_new_contacts_section_title), aVvcBYIN());
    }

    public final boolean rFPiQv6(String query) {
        int length = query.length();
        return 8 <= length && length < 11;
    }

    public final void rJf1uA1G(String resultType) {
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        G3.MY3jR mY3jR = this.analytics;
        String value = G3.LNd998w.TO_MOBILE_REVAMP_NEW_RESULT_CLICKED.getValue();
        String pulseCategory = this.searchListConfig.getPulseCategory();
        String parentScreenName = this.searchListConfig.getParentScreenName();
        String strValueOf = String.valueOf(this.searchListConfig.getParentTabIndex());
        String entrySource = this.searchListConfig.getEntrySource();
        if (StringsKt.isBlank(entrySource)) {
            entrySource = this.searchListConfig.getListPurpose();
        }
        mY3jR.ivfTYNl(new G3.XbU7b(pulseCategory, value, parentScreenName, strValueOf, resultType, null, null, null, null, null, entrySource, null, 3040, null));
    }

    public final void rjEcYLh(String query, String title, boolean isContactsPermissionGranted) {
        IDClkQ0 iDClkQ0 = this.contactsFilterJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.contactsFilterJob = wsnPLH(this.defaultDispatcher, new HicDZW(query, isContactsPermissionGranted, title, null));
    }

    public final void roOlr() {
        String str = !StringsKt.isBlank(this.currentQuery) ? "search" : QrScanSessionLogger.ACTION_RECENTS;
        m9CVKvQy();
        MPCChatChannel mPCChatChannel = this.lastSelectedChannel;
        if (mPCChatChannel == null) {
            return;
        }
        wsnPLH(this.defaultDispatcher, new XbU7b(mPCChatChannel, str, null));
    }

    public final ArrayList sgsBv() {
        return CollectionsKt.arrayListOf(new com.paytm.android.pd.tomobile.entity.MY3jR(this.isContactPermissionBlocked));
    }

    public final void sisiEl(String errorResp) {
        if (((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.recentsScreenState.getValue()).eLbhX59K() || ((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.recentsScreenState.getValue()).zDWsfFRp()) {
            pRC4y(p703x4.AAnYcst.C2329AAnYcst.eszJ2B0a);
        } else {
            ziEMq(errorResp);
        }
    }

    public final void smw6jwGK(String itemPosition, String customType, String imageSource, String itemType, String recipientStatus) {
        Intrinsics.checkNotNullParameter(itemPosition, "itemPosition");
        Intrinsics.checkNotNullParameter(customType, "customType");
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(recipientStatus, "recipientStatus");
        G3.MY3jR mY3jR = this.analytics;
        String value = G3.LNd998w.TO_MOBILE_REVAMP_SEARCH_RESULT_CLICKED.getValue();
        String pulseCategory = this.searchListConfig.getPulseCategory();
        String parentScreenName = this.searchListConfig.getParentScreenName();
        String strValueOf = String.valueOf(this.searchListConfig.getParentTabIndex());
        String strOZ7qYn = com.paytm.android.pd.tomobile.W7Cnq5.oZ7qYn(this.currentQuery);
        String entrySource = this.searchListConfig.getEntrySource();
        if (StringsKt.isBlank(entrySource)) {
            entrySource = this.searchListConfig.getListPurpose();
        }
        mY3jR.ivfTYNl(new G3.XbU7b(pulseCategory, value, parentScreenName, strValueOf, itemPosition, strOZ7qYn, customType, imageSource, itemType, recipientStatus, entrySource, null, EmiUtil.EMI_PLAN_REQUEST_CODE, null));
    }

    /* JADX INFO: renamed from: uahdTd, reason: from getter */
    public final boolean getIsContactPermissionBlocked() {
        return this.isContactPermissionBlocked;
    }

    /* JADX INFO: renamed from: um2Aw, reason: from getter */
    public final String getCurrentQuery() {
        return this.currentQuery;
    }

    public final int vX83xAS8() {
        return this.configStore.oZ7qYn();
    }

    public final List vZVj6pRS(List mapperList, String type, int groupId) {
        Intrinsics.checkNotNullParameter(mapperList, "mapperList");
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList arrayList = new ArrayList();
        for (Object obj : mapperList) {
            IJRDataModel iJRDataModel = (IJRDataModel) obj;
            if (((iJRDataModel instanceof ContactDetail) && !StringsKt.equals(type, ((ContactDetail) iJRDataModel).getReceiverType(), true)) || ((iJRDataModel instanceof com.paytm.android.pd.tomobile.entity.N1vNRFSd) && ((com.paytm.android.pd.tomobile.entity.N1vNRFSd) iJRDataModel).getGroupId() != groupId)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final String vvJ24K(ContactDetail item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getIsNewFlagVisible() ? "New_contact_on_Paytm" : "Old_contact_on_Paytm";
    }

    public final List wbdsoq(List currentList) {
        Intrinsics.checkNotNullParameter(currentList, "currentList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : currentList) {
            if (obj instanceof ContactDetail) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            String primaryPhoneNumber = ((ContactDetail) obj2).getPrimaryPhoneNumber();
            if (!Intrinsics.areEqual(primaryPhoneNumber != null ? this.utility.rJCQt16(primaryPhoneNumber) : null, this.currentQuery)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public final void x2wCHV(boolean isContactsPermissionGranted) {
        Object value;
        ItX6BnZf itX6BnZf = this.recentsScreenState;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value, false, isContactsPermissionGranted, false, false, false, false, false, false, CollectionsKt.emptyList(), null, null, MapsKt.emptyMap(), 5, null)));
    }

    public final boolean xAtQNfA() {
        com.paytm.android.pd.tomobilenew.viewmodels.LNd998w lNd998w = (com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.recentsScreenState.getValue();
        List listOsx7Pl0E = lNd998w.osx7Pl0E();
        ContactDetail contactDetailOZ7qYn = lNd998w.oZ7qYn();
        boolean zContains = CollectionsKt.contains(listOsx7Pl0E, contactDetailOZ7qYn != null ? contactDetailOZ7qYn.getCustomerId() : null);
        ContactDetail contactDetailDUI84 = lNd998w.dUI84();
        return !((lNd998w.oZ7qYn() == null || zContains) && (lNd998w.dUI84() == null || CollectionsKt.contains(listOsx7Pl0E, contactDetailDUI84 != null ? contactDetailDUI84.getMerchantId() : null))) && lNd998w.ivfTYNl().keySet().contains(this.currentQuery);
    }

    public final boolean xh7Miikf() {
        if (gW1Jxr() && getCommunicator().aXYSYCVY("TMAutoContactPopupV2")) {
            return com.paytm.android.pd.tomobilenew.usecase.MY3jR.eszJ2B0a.eszJ2B0a(com.paytm.android.pd.tomobilenew.usecase.MY3jR.EnumC1145MY3jR.CONTACTS_PAGE, this.configStore.pXVfQS());
        }
        return false;
    }

    public final void yFlnvGrD(ArrayList contacts, boolean isContactsPermissionGranted) {
        Object value;
        com.paytm.android.pd.tomobilenew.viewmodels.LNd998w lNd998w;
        ArrayList arrayList;
        pRC4y(new x4.AAnYcst.VVpVRy(contacts));
        ItX6BnZf itX6BnZf = this.recentsScreenState;
        do {
            value = itX6BnZf.getValue();
            lNd998w = (com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) value;
            arrayList = new ArrayList();
            for (Object obj : contacts) {
                if (obj instanceof ContactDetail) {
                    arrayList.add(obj);
                }
            }
        } while (!itX6BnZf.compareAndSet(value, com.paytm.android.pd.tomobilenew.viewmodels.LNd998w.aXYSYCVY(lNd998w, !arrayList.isEmpty(), isContactsPermissionGranted, false, false, false, false, false, false, null, null, null, null, 4092, null)));
    }

    public final void yTRok27e(x4.AAnYcst.SFMiYa receiverData) {
        pRC4y(new x4.AAnYcst.W7Cnq5(receiverData));
    }

    public final void ywA25jds(String query) {
        IDClkQ0 iDClkQ0 = this.mapperAndVpaJob;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        this.mapperAndVpaJob = wsnPLH(this.ioDispatcher, new N1vNRFSd(query, null));
    }

    public final void ziEMq(String errorResp) {
        String str = this.currentQuery;
        if (com.paytm.android.pd.tomobile.W7Cnq5.uYRSwDm(str)) {
            if (this.utility.eszJ2B0a()) {
                pRC4y(new x4.AAnYcst.XbU7b(x4.N1vNRFSd.GU39Hcg.eLbhX59K));
                return;
            } else {
                pRC4y(new x4.AAnYcst.XbU7b(x4.N1vNRFSd.MY3jR.eLbhX59K));
                return;
            }
        }
        if (StringsKt.isBlank(str) || !TextUtils.isDigitsOnly(str)) {
            if (StringsKt.isBlank(str)) {
                return;
            }
            pRC4y(x4.AAnYcst.RFQ3AA8.eszJ2B0a);
            pRC4y(p703x4.AAnYcst.C2329AAnYcst.eszJ2B0a);
            if (((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.recentsScreenState.getValue()).rjljd6i()) {
                pRC4y(new x4.AAnYcst.XbU7b(x4.N1vNRFSd.RFQ3AA8.eLbhX59K));
                return;
            }
            return;
        }
        if (str.length() == 10) {
            if (((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.recentsScreenState.getValue()).q1ORKN()) {
                return;
            }
            pRC4y(new x4.AAnYcst.O5Z56VT6(p760z3.VI3TfJlk.pd_new_search_title_new_mobile_number, p760z3.VI3TfJlk.pd_new_search_title_not_in_your_contacts, str, ((com.paytm.android.pd.tomobilenew.viewmodels.LNd998w) this.recentsScreenState.getValue()).zPJpxWz()));
            return;
        }
        pRC4y(x4.AAnYcst.RFQ3AA8.eszJ2B0a);
        if (StringsKt.isBlank(str)) {
            pRC4y(p703x4.AAnYcst.C2329AAnYcst.eszJ2B0a);
        } else if (str.length() < 10) {
            pRC4y(new x4.AAnYcst.XbU7b(x4.N1vNRFSd.XbU7b.eLbhX59K));
        } else {
            pRC4y(new x4.AAnYcst.XbU7b(p703x4.N1vNRFSd.C2331N1vNRFSd.eLbhX59K));
        }
    }
}
