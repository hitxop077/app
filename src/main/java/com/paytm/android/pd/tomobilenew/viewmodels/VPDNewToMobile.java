package com.paytm.android.pd.tomobilenew.viewmodels;

import androidx.lifecycle.CuakH3s9;
import com.paytm.android.pd.base.viewmodel.VPDBaseLegacyViewModel;
import com.paytm.android.pd.base.viewmodel.VPDBaseViewModel;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.android.pd.tomobile.entity.ContactDetail;
import com.paytm.android.pd.tomobilenew.fragments.Wl27nX2;
import com.paytm.android.pd.tomobilenew.usecase.B7egvu;
import com.paytm.android.pd.tomobilenew.usecase.Db8eU7XV;
import com.paytm.android.pd.tomobilenew.usecase.DrXCNOo9;
import com.paytm.android.pd.tomobilenew.usecase.FsJiNjAN;
import com.paytm.android.pd.tomobilenew.usecase.Kuh1mAB7;
import com.paytm.android.pd.tomobilenew.usecase.O0DWnU;
import com.paytm.android.pd.tomobilenew.usecase.VX4rr;
import com.paytm.android.pd.tomobilenew.usecase.ZnYtB8l;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.sprint.sdk.debug.DataTraceBuffer;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.CWlPQz9u;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.content.ChatChannelQuery;
import net.one97.paytm.common.entity.chat.content.model.ChannelCustomType;
import net.one97.paytm.common.entity.chat.content.model.ChatQueryResult;
import net.one97.paytm.common.entity.chat.content.model.MPCChatChannel;
import net.one97.paytm.common.entity.chat.content.model.PinUnpinOperation;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONException;
import org.json.JSONObject;
import p524r4.CachedSuggestion;
import p524r4.PGzD6265;
import p524r4.SuggestionCacheConfig;
import p524r4.SuggestionExperiment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Ú\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 û\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\bü\u0001ý\u0001þ\u0001ÿ\u0001B\u0087\u0001\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0001\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"H\u0082@¢\u0006\u0004\b#\u0010$J\u0018\u0010'\u001a\u00020\"2\u0006\u0010&\u001a\u00020%H\u0082@¢\u0006\u0004\b'\u0010(J6\u00101\u001a\u00020\"2\u0006\u0010*\u001a\u00020)2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010.\u001a\u00020)2\u0006\u00100\u001a\u00020/H\u0082@¢\u0006\u0004\b1\u00102J3\u00105\u001a\u00020\"2\f\u00103\u001a\b\u0012\u0004\u0012\u00020,0+2\f\u00104\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010.\u001a\u00020)H\u0002¢\u0006\u0004\b5\u00106J/\u0010<\u001a\u00020;2\u0006\u00108\u001a\u0002072\n\b\u0002\u00109\u001a\u0004\u0018\u00010/2\n\b\u0002\u0010:\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b<\u0010=JA\u0010E\u001a\u00020\"2\u0006\u0010>\u001a\u00020/2\u0006\u0010?\u001a\u00020;2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010)2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010A2\b\b\u0002\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\"2\u0006\u0010G\u001a\u00020/H\u0002¢\u0006\u0004\bH\u0010IJ\u001d\u0010K\u001a\u00020\"2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002¢\u0006\u0004\bK\u0010LJ\u001b\u0010O\u001a\u00020N*\u00020,2\u0006\u0010M\u001a\u00020CH\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\"2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bQ\u0010RJ\u0013\u0010U\u001a\u00020T*\u00020SH\u0002¢\u0006\u0004\bU\u0010VJ#\u0010Z\u001a\u00020Y2\b\u0010W\u001a\u0004\u0018\u00010A2\b\u0010X\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\"H\u0002¢\u0006\u0004\b\\\u0010]J3\u0010b\u001a\u001e\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/\u0018\u00010`\u0012\u0006\u0012\u0004\u0018\u00010a0`2\u0006\u0010_\u001a\u00020^H\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\"H\u0002¢\u0006\u0004\bd\u0010]J\u000f\u0010e\u001a\u00020\"H\u0002¢\u0006\u0004\be\u0010]J\u001d\u0010g\u001a\u00020\"2\f\u0010f\u001a\b\u0012\u0004\u0012\u00020N0+H\u0002¢\u0006\u0004\bg\u0010LJ\r\u0010h\u001a\u00020\"¢\u0006\u0004\bh\u0010]J\u001d\u0010k\u001a\u00020\"2\u0006\u0010i\u001a\u00020A2\u0006\u0010j\u001a\u00020N¢\u0006\u0004\bk\u0010lJ\r\u0010m\u001a\u00020\"¢\u0006\u0004\bm\u0010]J\u0015\u0010o\u001a\u00020\"2\u0006\u0010n\u001a\u00020C¢\u0006\u0004\bo\u0010pJ\u0015\u0010r\u001a\u00020\"2\u0006\u0010q\u001a\u00020C¢\u0006\u0004\br\u0010pJ\u0015\u0010t\u001a\u00020\"2\u0006\u0010&\u001a\u00020s¢\u0006\u0004\bt\u0010uJ\u0015\u0010v\u001a\u00020\"2\u0006\u0010_\u001a\u00020^¢\u0006\u0004\bv\u0010wJ\u001b\u0010y\u001a\u00020\"2\f\u0010x\u001a\b\u0012\u0004\u0012\u00020N0+¢\u0006\u0004\by\u0010LJ\r\u0010z\u001a\u00020\"¢\u0006\u0004\bz\u0010]R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001b\u0010\u0019\u001a\u00020\u00178\u0006¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0090\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u0098\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0019\u0010\u009e\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0019\u0010¡\u0001\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001f\u0010¦\u0001\u001a\n\u0012\u0005\u0012\u00030£\u00010¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010ª\u0001\u001a\u00030§\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u001f\u0010\u00ad\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010¥\u0001R\u0018\u0010±\u0001\u001a\u00030®\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001f\u0010´\u0001\u001a\n\u0012\u0005\u0012\u00030²\u00010¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010¥\u0001R\u0018\u0010¸\u0001\u001a\u00030µ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0018\u0010¼\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001e\u0010¾\u0001\u001a\t\u0012\u0004\u0012\u00020%0¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0001\u0010¥\u0001R \u0010Ã\u0001\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R!\u0010Æ\u0001\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0019\u0010È\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010\u009d\u0001R\u001b\u0010Ë\u0001\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\"\u0010Ï\u0001\u001a\u000b\u0012\u0004\u0012\u00020/\u0018\u00010Ì\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u001b\u0010Ñ\u0001\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010 \u0001R\u0019\u0010Ó\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÒ\u0001\u0010\u009d\u0001R\u0019\u0010Ö\u0001\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u001f\u0010Ù\u0001\u001a\n\u0012\u0005\u0012\u00030×\u00010¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010¥\u0001R4\u0010à\u0001\u001a\u0016\u0012\u0005\u0012\u00030Û\u00010Ú\u0001j\n\u0012\u0005\u0012\u00030Û\u0001`Ü\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÝ\u0001\u0010À\u0001\u001a\u0006\bÞ\u0001\u0010ß\u0001R>\u0010æ\u0001\u001a \u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/0á\u0001j\u000f\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020/`â\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bã\u0001\u0010À\u0001\u001a\u0006\bä\u0001\u0010å\u0001R\u0019\u0010è\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010\u009d\u0001R\u0019\u0010ê\u0001\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010\u009d\u0001R\u0019\u0010ì\u0001\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010Õ\u0001R\u001c\u0010ð\u0001\u001a\u0005\u0018\u00010í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R \u0010ô\u0001\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bñ\u0001\u0010À\u0001\u001a\u0006\bò\u0001\u0010ó\u0001R(\u0010ø\u0001\u001a\u00020C8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bõ\u0001\u0010\u009d\u0001\u001a\u0006\bö\u0001\u0010Â\u0001\"\u0005\b÷\u0001\u0010pR\u0014\u0010ú\u0001\u001a\u00020C8F¢\u0006\b\u001a\u0006\bù\u0001\u0010Â\u0001¨\u0006\u0080\u0002"}, d2 = {"Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewToMobile;", "Lcom/paytm/android/pd/base/viewmodel/VPDBaseLegacyViewModel;", "Lx4/LNd998w;", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewToMobile$N1vNRFSd;", "fields", "LH3/MY3jR;", "configStore", "Lcom/paytm/android/pd/common/usecases/GU39Hcg;", "previewTextAndDateUseCase", "Lcom/paytm/android/pd/tomobilenew/usecase/W7Cnq5;", "getApplicableSuggestionExperiment", "Lcom/paytm/android/pd/tomobilenew/usecase/Db8eU7XV;", "suggestionProvider", "Lcom/paytm/android/pd/tomobilenew/repo/N1vNRFSd;", "suggestionCacheRepo", "Lcom/paytm/android/pd/tomobilenew/repo/AAnYcst;", "suggestionCacheHawkEye", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "utility", "Lcom/paytm/android/pd/tomobilenew/usecase/O0DWnU;", "reminderAnimTooltipUseCase", "LG3/MY3jR;", "analytics", "Lkotlinx/coroutines/UjGBKKw;", "defaultDispatcher", "ioDispatcher", "LO3/RFQ3AA8;", "communicator", "Lcom/paytm/android/pd/tomobilenew/usecase/LNd998w;", "downloadPinAudioUseCase", "Lcom/paytm/android/pd/tomobilenew/usecase/Kuh1mAB7;", "suggestedFavouritesSheetManager", "<init>", "(Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewToMobile$N1vNRFSd;LH3/MY3jR;Lcom/paytm/android/pd/common/usecases/GU39Hcg;Lcom/paytm/android/pd/tomobilenew/usecase/W7Cnq5;Lcom/paytm/android/pd/tomobilenew/usecase/Db8eU7XV;Lcom/paytm/android/pd/tomobilenew/repo/N1vNRFSd;Lcom/paytm/android/pd/tomobilenew/repo/AAnYcst;Lcom/paytm/android/pd/common/manager/utility/MY3jR;Lcom/paytm/android/pd/tomobilenew/usecase/O0DWnU;LG3/MY3jR;Lkotlinx/coroutines/UjGBKKw;Lkotlinx/coroutines/UjGBKKw;LO3/RFQ3AA8;Lcom/paytm/android/pd/tomobilenew/usecase/LNd998w;Lcom/paytm/android/pd/tomobilenew/usecase/Kuh1mAB7;)V", "", "b1ka9", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewToMobile$GU39Hcg;", "data", "kwniG", "(Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewToMobile$GU39Hcg;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "generation", "", "Lr4/LNd998w;", "suggestions", "buildMs", "", "via", "mam7B", "(JLjava/util/List;JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shown", "built", "ywA25jds", "(Ljava/util/List;Ljava/util/List;J)V", "Lr4/H8UuVVi;", "cacheConfig", "reason", "ageSeconds", "Lorg/json/JSONObject;", "eeGvX4e", "(Lr4/H8UuVVi;Ljava/lang/String;Ljava/lang/Long;)Lorg/json/JSONObject;", "label1", "detail", "durationMs", "", "count", "", "sampled", "rFPiQv6", "(Ljava/lang/String;Lorg/json/JSONObject;Ljava/lang/Long;Ljava/lang/Integer;Z)V", "message", "o8XBpFs", "(Ljava/lang/String;)V", "items", "sjlceay", "(Ljava/util/List;)V", "inwardTxnEnabled", "Lr4/PGzD6265$MY3jR;", "mVdmkF", "(Lr4/LNd998w;Z)Lr4/PGzD6265$MY3jR;", "nuVNgEgU", "(I)V", "Lcom/paytm/android/pd/tomobilenew/usecase/ZnYtB8l;", "LG3/XbU7b;", "smw6jwGK", "(Lcom/paytm/android/pd/tomobilenew/usecase/ZnYtB8l;)LG3/XbU7b;", "remType", "reminderType", "Lr4/PGzD6265$AAnYcst;", "mbqfW", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lr4/PGzD6265$AAnYcst;", "yFlnvGrD", "()V", "Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;", "channel", "Lkotlin/Pair;", "Lnet/one97/paytm/common/entity/chat/moneytransfer/TintedDrawable;", "jcL6PiUV", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;)Lkotlin/Pair;", "mpAwBV", "ygu2r", "list", "ytuWpJ", "e6rmnLZn", "index", TooltipItemAddressModel.TYPE_ITEM, "pOWyalWZ", "(ILr4/PGzD6265$MY3jR;)V", "cSLNcU", p497q7.SFMiYa.KEY_PARAM_BUS_SEARCH_BLOCKED, "nMgzJAb", "(Z)V", "justBlocked", "roOlr", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "kD6QDVn", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "rjEcYLh", "(Lnet/one97/paytm/common/entity/chat/content/model/MPCChatChannel;)V", "suggestionsList", "wbdsoq", "xh7Miikf", "fdmP9GD", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewToMobile$N1vNRFSd;", "vskcqLTQ", "LH3/MY3jR;", "pz7TsV", "Lcom/paytm/android/pd/common/usecases/GU39Hcg;", "dNE3s", "Lcom/paytm/android/pd/tomobilenew/usecase/W7Cnq5;", "i2VlO", "Lcom/paytm/android/pd/tomobilenew/usecase/Db8eU7XV;", "zigsCJW", "Lcom/paytm/android/pd/tomobilenew/repo/N1vNRFSd;", "ca3iT", "Lcom/paytm/android/pd/tomobilenew/repo/AAnYcst;", "bBHqyf", "Lcom/paytm/android/pd/common/manager/utility/MY3jR;", "xnFvJEz", "Lcom/paytm/android/pd/tomobilenew/usecase/O0DWnU;", "cOkM2", "LG3/MY3jR;", "sRtu3PUY", "Lkotlinx/coroutines/UjGBKKw;", "ytgMq", "getIoDispatcher", "()Lkotlinx/coroutines/UjGBKKw;", "lw3QOa", "Lcom/paytm/android/pd/tomobilenew/usecase/LNd998w;", "qLTwSRg", "Lcom/paytm/android/pd/tomobilenew/usecase/Kuh1mAB7;", "Lcom/paytm/android/pd/tomobilenew/usecase/VX4rr;", "kEFka3", "Lcom/paytm/android/pd/tomobilenew/usecase/VX4rr;", "perfContext", "nhkrxQ", "Z", "isFirstRenderLogged", "gzG2nSGx", "Ljava/lang/String;", "currentPerfTrigger", "Lkotlinx/coroutines/flow/ItX6BnZf;", "Lr4/PGzD6265$RFQ3AA8;", "aunfN", "Lkotlinx/coroutines/flow/ItX6BnZf;", "suggestionState", "Lr4/PGzD6265;", "lxTJQA", "Lr4/PGzD6265;", "suggestionSection", "Lr4/NUIvmoc$MY3jR;", "c7YX1WU9", "recentState", "Lr4/NUIvmoc;", "unpHX", "Lr4/NUIvmoc;", "recentSection", "Lr4/W7Cnq5$AAnYcst;", "jac3rpKK", "contactState", "Lr4/W7Cnq5;", "egwiL", "Lr4/W7Cnq5;", "contactSection", "LC3/LNd998w;", "hPPIn", "LC3/LNd998w;", "recentProvider", "tEbMphw", "suggestionUpdateFlow", "vzUOf", "Lkotlin/Lazy;", "xtQACAHT", "()Z", "isSuggestionCacheEnabled", "tsE7SX", "Ljava/util/List;", "shownSuggestions", "rNBr2J6", "shownFromCache", "gWHlGdCk", "Ljava/lang/Long;", "shownCacheAgeSeconds", "", "mmRtg", "Ljava/util/Set;", "latestBuiltIds", "iAc5tE", "gridShownSource", "jjhZYMmG", "isGridShownLogged", "xDFeab8G", "I", "contactLimit", "Lcom/paytm/android/pd/tomobilenew/viewmodels/VPDNewToMobile$W7Cnq5;", "kTQyJgB", "contactUpdateFlow", "Ljava/util/HashSet;", "Lnet/one97/paytm/common/entity/chat/content/model/ChannelCustomType;", "Lkotlin/collections/HashSet;", "qfNLGfG", "ahxwvx7", "()Ljava/util/HashSet;", "newToMobileCustomTypesSet", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "iKLSkMU1", "mnnFu", "()Ljava/util/HashMap;", "renderingAttributes", "pl7gz", "isGridImpressionFired", "dUMDR3", "isContactImpressionFired", "utI2b6", "suggestionSFLimit", "Lr4/LksRT6;", "qIFPdAS", "Lr4/LksRT6;", "applicableSuggestionExperiment", "rIHX3", "aJzbOa5L", "()Ljava/lang/String;", "userId", "rVVCuD", "zqwV0", "rJf1uA1G", "doNotShowSuggestedFavouritesSheet", "mtvoSHYx", "isContactPermissionBlocked", "jG3Kcwxd", "XbU7b", "GU39Hcg", "W7Cnq5", "N1vNRFSd", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VPDNewToMobile extends VPDBaseLegacyViewModel<p703x4.LNd998w> {
    public static final int pLwVUFgf = 8;

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final ItX6BnZf suggestionState;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.manager.utility.MY3jR utility;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final ItX6BnZf recentState;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final G3.MY3jR analytics;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final com.paytm.android.pd.tomobilenew.repo.AAnYcst suggestionCacheHawkEye;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final com.paytm.android.pd.tomobilenew.usecase.W7Cnq5 getApplicableSuggestionExperiment;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public boolean isContactImpressionFired;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final p524r4.W7Cnq5 contactSection;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final N1vNRFSd fields;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public Long shownCacheAgeSeconds;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public volatile String currentPerfTrigger;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final C3.LNd998w recentProvider;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Db8eU7XV suggestionProvider;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public String gridShownSource;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public final Lazy renderingAttributes;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final ItX6BnZf contactState;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public boolean isGridShownLogged;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final VX4rr perfContext;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public final ItX6BnZf contactUpdateFlow;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final com.paytm.android.pd.tomobilenew.usecase.LNd998w downloadPinAudioUseCase;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final PGzD6265 suggestionSection;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public volatile Set latestBuiltIds;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public boolean isFirstRenderLogged;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public boolean isGridImpressionFired;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final com.paytm.android.pd.common.usecases.GU39Hcg previewTextAndDateUseCase;

    /* JADX INFO: renamed from: qIFPdAS, reason: from kotlin metadata */
    public SuggestionExperiment applicableSuggestionExperiment;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Kuh1mAB7 suggestedFavouritesSheetManager;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public final Lazy newToMobileCustomTypesSet;

    /* JADX INFO: renamed from: rIHX3, reason: from kotlin metadata */
    public final Lazy userId;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public boolean shownFromCache;

    /* JADX INFO: renamed from: rVVCuD, reason: from kotlin metadata */
    public boolean doNotShowSuggestedFavouritesSheet;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final UjGBKKw defaultDispatcher;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final ItX6BnZf suggestionUpdateFlow;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public List shownSuggestions;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final p524r4.NUIvmoc recentSection;

    /* JADX INFO: renamed from: utI2b6, reason: from kotlin metadata */
    public int suggestionSFLimit;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final H3.MY3jR configStore;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final Lazy isSuggestionCacheEnabled;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public int contactLimit;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final O0DWnU reminderAnimTooltipUseCase;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final UjGBKKw ioDispatcher;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final com.paytm.android.pd.tomobilenew.repo.N1vNRFSd suggestionCacheRepo;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1153AAnYcst extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPDNewToMobile this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1153AAnYcst(VPDNewToMobile vPDNewToMobile, Continuation<? super C1153AAnYcst> continuation) {
                super(2, continuation);
                this.this$0 = vPDNewToMobile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C1153AAnYcst c1153AAnYcst = new C1153AAnYcst(this.this$0, continuation);
                c1153AAnYcst.L$0 = obj;
                return c1153AAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(GU39Hcg gU39Hcg, Continuation<? super Unit> continuation) {
                return ((C1153AAnYcst) create(gU39Hcg, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    GU39Hcg gU39Hcg = (GU39Hcg) this.L$0;
                    VPDNewToMobile vPDNewToMobile = this.this$0;
                    this.label = 1;
                    if (vPDNewToMobile.kwniG(gU39Hcg, this) == coroutine_suspended) {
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
        public static final class MY3jR extends SuspendLambda implements Function2 {
            long J$0;
            Object L$0;
            int label;
            final /* synthetic */ VPDNewToMobile this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPDNewToMobile vPDNewToMobile, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPDNewToMobile;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:25:0x00f3, code lost:
            
                if (r2.b1ka9(r20) == r1) goto L29;
             */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x0104, code lost:
            
                if (r2.aXYSYCVY(r20) == r1) goto L29;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r21) {
                /*
                    Method dump skipped, instruction units count: 294
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile.AAnYcst.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.flow.JQAVH jqavh, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(jqavh, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPDNewToMobile njNibPNp;

            public RFQ3AA8(VPDNewToMobile vPDNewToMobile) {
                this.njNibPNp = vPDNewToMobile;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(GU39Hcg gU39Hcg, Continuation continuation) throws Throwable {
                Object objKwniG = this.njNibPNp.kwniG(gU39Hcg, continuation);
                return objKwniG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objKwniG : Unit.INSTANCE;
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewToMobile.this.new AAnYcst(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
        
            if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(r7, r2, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
        
            if (r7.collect(r3, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
        
            return r0;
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
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L54
            L1b:
                kotlin.ResultKt.throwOnFailure(r7)
                com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile r7 = com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile.this
                kotlinx.coroutines.flow.ItX6BnZf r7 = com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile.m8rcW6(r7)
                com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile$AAnYcst$MY3jR r1 = new com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile$AAnYcst$MY3jR
                com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile r4 = com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile.this
                r5 = 0
                r1.<init>(r4, r5)
                kotlinx.coroutines.flow.HicDZW r7 = kotlinx.coroutines.flow.Lx1jI.hOK23P5(r7, r1)
                com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile r1 = com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile.this
                boolean r4 = com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile.rJZoEBN(r1)
                if (r4 == 0) goto L46
                com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile$AAnYcst$AAnYcst r2 = new com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile$AAnYcst$AAnYcst
                r2.<init>(r1, r5)
                r6.label = r3
                java.lang.Object r7 = kotlinx.coroutines.flow.Lx1jI.qLLw0g(r7, r2, r6)
                if (r7 != r0) goto L54
                goto L53
            L46:
                com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile$AAnYcst$RFQ3AA8 r3 = new com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile$AAnYcst$RFQ3AA8
                r3.<init>(r1)
                r6.label = r2
                java.lang.Object r7 = r7.collect(r3, r6)
                if (r7 != r0) goto L54
            L53:
                return r0
            L54:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AXWzg4r extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AXWzg4r(Continuation<? super AXWzg4r> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPDNewToMobile.this.b1ka9(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS extends SuspendLambda implements Function2 {
        int label;

        public Bv3FS(Continuation<? super Bv3FS> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewToMobile.this.new Bv3FS(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(300L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!VPDNewToMobile.this.getCommunicator().aXYSYCVY("TMAutoContactPopupV2")) {
                return Unit.INSTANCE;
            }
            if (com.paytm.android.pd.tomobilenew.usecase.MY3jR.eszJ2B0a.eszJ2B0a(com.paytm.android.pd.tomobilenew.usecase.MY3jR.EnumC1145MY3jR.TO_MOBILE, VPDNewToMobile.this.configStore.hOK23P5())) {
                VPDNewToMobile.this.pRC4y(x4.LNd998w.AAnYcst.eszJ2B0a);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Bv3FS) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Gyx10a extends SuspendLambda implements Function2 {
        final /* synthetic */ List<PGzD6265.MY3jR> $suggestionsList;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Gyx10a(List<PGzD6265.MY3jR> list, Continuation<? super Gyx10a> continuation) {
            super(2, continuation);
            this.$suggestionsList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewToMobile.this.new Gyx10a(this.$suggestionsList, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0084  */
        /* JADX WARN: Code duplicated, block: B:23:0x0094  */
        /* JADX WARN: Code duplicated, block: B:25:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:27:0x00bf  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Gyx10a gyx10a;
            List list;
            MPCChatChannel mPCChatChannel;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Kuh1mAB7 kuh1mAB7 = VPDNewToMobile.this.suggestedFavouritesSheetManager;
                List<PGzD6265.MY3jR> list2 = this.$suggestionsList;
                String source = VPDNewToMobile.this.fields.eszJ2B0a().getSource();
                this.label = 1;
                obj = kuh1mAB7.aXYSYCVY(list2, source, this);
                if (obj == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                gyx10a = this;
            }
            if (!((Boolean) obj).booleanValue()) {
                VPDNewToMobile vPDNewToMobile = VPDNewToMobile.this;
                mPCChatChannel = (MPCChatChannel) CollectionsKt.firstOrNull(list);
                if (mPCChatChannel != null || (str = mPCChatChannel.customType) == null) {
                    str = "";
                }
                vPDNewToMobile.pRC4y(new x4.LNd998w.RFQ3AA8(str, VPDNewToMobile.this.configStore.oZ7qYn()));
            } else if (Intrinsics.areEqual(VPDNewToMobile.this.configStore.yxejkub().getIsEnable(), Boxing.boxBoolean(true))) {
                VPDNewToMobile.this.utility.mTWLV();
            }
            return Unit.INSTANCE;
            List list3 = (List) obj;
            O3.RFQ3AA8 communicator = VPDNewToMobile.this.getCommunicator();
            PinUnpinOperation pinUnpinOperation = PinUnpinOperation.PIN;
            CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY;
            String pulseCategory = VPDNewToMobile.this.fields.eszJ2B0a().getPulseCategory();
            String source2 = VPDNewToMobile.this.fields.eszJ2B0a().getSource();
            this.L$0 = list3;
            this.label = 2;
            gyx10a = this;
            obj = communicator.kOOHmYh(list3, pinUnpinOperation, verticalId, pulseCategory, source2, gyx10a);
            if (obj != coroutine_suspended) {
                list = list3;
                if (!((Boolean) obj).booleanValue()) {
                    VPDNewToMobile vPDNewToMobile2 = VPDNewToMobile.this;
                    mPCChatChannel = (MPCChatChannel) CollectionsKt.firstOrNull(list);
                    if (mPCChatChannel != null) {
                        str = "";
                    } else {
                        str = "";
                    }
                    vPDNewToMobile2.pRC4y(new x4.LNd998w.RFQ3AA8(str, VPDNewToMobile.this.configStore.oZ7qYn()));
                } else if (Intrinsics.areEqual(VPDNewToMobile.this.configStore.yxejkub().getIsEnable(), Boxing.boxBoolean(true))) {
                    VPDNewToMobile.this.utility.mTWLV();
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((Gyx10a) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends ContinuationImpl {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public HicDZW(Continuation<? super HicDZW> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VPDNewToMobile.this.kwniG(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.ObjectRef<String> $buildError;
        final /* synthetic */ long $buildStartMs;
        final /* synthetic */ GU39Hcg $data;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JQAVH(GU39Hcg gU39Hcg, Ref.ObjectRef<String> objectRef, long j10, Continuation<? super JQAVH> continuation) {
            super(2, continuation);
            this.$data = gU39Hcg;
            this.$buildError = objectRef;
            this.$buildStartMs = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewToMobile.this.new JQAVH(this.$data, this.$buildError, this.$buildStartMs, continuation);
        }

        /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object objEszJ2B0a;
            List list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            ArrayList arrayList = null;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    SuggestionExperiment suggestionExperiment = VPDNewToMobile.this.applicableSuggestionExperiment;
                    String experimentID = suggestionExperiment != null ? suggestionExperiment.getExperimentID() : null;
                    VPDNewToMobile.this.perfContext.aXYSYCVY(new ZnYtB8l("pipeline_start", experimentID, null, null, null, null, null, null, false, 508, null));
                    try {
                        Db8eU7XV db8eU7XV = VPDNewToMobile.this.suggestionProvider;
                        String strAJzbOa5L = VPDNewToMobile.this.aJzbOa5L();
                        String strEszJ2B0a = this.$data.eszJ2B0a();
                        String pulseCategory = VPDNewToMobile.this.fields.eszJ2B0a().getPulseCategory();
                        SuggestionExperiment suggestionExperiment2 = VPDNewToMobile.this.applicableSuggestionExperiment;
                        VX4rr vX4rr = VPDNewToMobile.this.perfContext;
                        this.L$0 = experimentID;
                        this.label = 1;
                        objEszJ2B0a = db8eU7XV.eszJ2B0a(strAJzbOa5L, strEszJ2B0a, pulseCategory, suggestionExperiment2, vX4rr, this);
                        if (objEszJ2B0a == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str = experimentID;
                    } catch (Exception e10) {
                        e = e10;
                        str = experimentID;
                        this.$buildError.element = e.getClass().getSimpleName();
                        list = null;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objEszJ2B0a = obj;
                    } catch (Exception e11) {
                        e = e11;
                        this.$buildError.element = e.getClass().getSimpleName();
                        list = null;
                    }
                }
                list = (List) objEszJ2B0a;
                VPDNewToMobile.this.perfContext.aXYSYCVY(new ZnYtB8l("pipeline_end", str, null, null, null, null, Boxing.boxLong(VPDNewToMobile.this.perfContext.eszJ2B0a(this.$buildStartMs)), list != null ? Boxing.boxLong(list.size()) : null, false, 316, null));
                if (list != null) {
                    List list2 = list;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    int i11 = 0;
                    for (Object obj2 : list2) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        arrayList.add(com.paytm.android.pd.tomobilenew.repo.JQAVH.eLbhX59K((p524r4.HicDZW) obj2, i12));
                        i11 = i12;
                    }
                }
                return arrayList;
            } catch (CancellationException e12) {
                throw e12;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super List<CachedSuggestion>> continuation) {
            return ((JQAVH) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class JmXmcSi extends FunctionReferenceImpl implements Function0 {
        public JmXmcSi(Object obj) {
            super(0, obj, VPDNewToMobile.class, "onSuggestionsFirstRendered", "onSuggestionsFirstRendered()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() throws JSONException {
            m345invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m345invoke() throws JSONException {
            ((VPDNewToMobile) this.receiver).cSLNcU();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(W7Cnq5 w7Cnq5, com.paytm.android.pd.tomobilenew.viewmodels.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
            LNd998w lNd998w = VPDNewToMobile.this.new LNd998w(continuation);
            lNd998w.L$0 = w7Cnq5;
            lNd998w.L$1 = aAnYcst;
            return lNd998w.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            W7Cnq5 w7Cnq5 = (W7Cnq5) this.L$0;
            com.paytm.android.pd.tomobilenew.viewmodels.AAnYcst aAnYcst = (com.paytm.android.pd.tomobilenew.viewmodels.AAnYcst) this.L$1;
            if (VPDNewToMobile.this.utility.rjljd6i()) {
                HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("hasItems", String.valueOf(!aAnYcst.aXYSYCVY().isEmpty())), TuplesKt.to("screenName", "suggestion"), TuplesKt.to(p497q7.SFMiYa.INSURANCE_VARIENT, VPDNewToMobile.this.fields.eszJ2B0a().getPulseCategory()));
                com.paytm.android.pd.tomobile.GU39Hcg gU39Hcg = com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a;
                gU39Hcg.eLbhX59K(mapHashMapOf);
                HashMap mapMnnFu = VPDNewToMobile.this.mnnFu();
                mapMnnFu.put("data", p497q7.SFMiYa.CONTACT_MSG);
                mapMnnFu.put("hasItems", String.valueOf(!aAnYcst.aXYSYCVY().isEmpty()));
                gU39Hcg.yxejkub(mapMnnFu);
                List<IJRDataModel> listTake = CollectionsKt.take(aAnYcst.aXYSYCVY(), w7Cnq5.eszJ2B0a());
                ArrayList arrayList = new ArrayList();
                for (IJRDataModel iJRDataModel : listTake) {
                    r4.W7Cnq5.MY3jR mY3jR = null;
                    if (iJRDataModel instanceof ContactDetail) {
                        ContactDetail contactDetail = (ContactDetail) iJRDataModel;
                        String primaryPhoneNumber = contactDetail.getPrimaryPhoneNumber();
                        String contactName = contactDetail.getContactName();
                        if (primaryPhoneNumber != null && !StringsKt.isBlank(primaryPhoneNumber)) {
                            if (contactName == null) {
                                contactName = primaryPhoneNumber;
                            }
                            mY3jR = new r4.W7Cnq5.MY3jR(primaryPhoneNumber, contactName, primaryPhoneNumber);
                        }
                    }
                    if (mY3jR != null) {
                        arrayList.add(mY3jR);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (hashSet.add(((r4.W7Cnq5.MY3jR) obj2).eLbhX59K())) {
                        arrayList2.add(obj2);
                    }
                }
                ComposeList composeListAXYSYCVY = com.paytm.android.pd.tobank.states.AAnYcst.aXYSYCVY(arrayList2);
                ItX6BnZf itX6BnZf = VPDNewToMobile.this.contactState;
                do {
                    value = itX6BnZf.getValue();
                } while (!itX6BnZf.compareAndSet(value, r4.W7Cnq5.AAnYcst.aXYSYCVY((r4.W7Cnq5.AAnYcst) value, true, composeListAXYSYCVY, false, false, false, 28, null)));
            } else {
                VPDNewToMobile.this.pRC4y(x4.LNd998w.MY3jR.eszJ2B0a);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends SuspendLambda implements Function2 {
        final /* synthetic */ long $buildStartMs;
        final /* synthetic */ long $generation;
        int label;
        final /* synthetic */ VPDNewToMobile this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(long j10, VPDNewToMobile vPDNewToMobile, long j11, Continuation<? super Lx1jI> continuation) {
            super(2, continuation);
            this.$generation = j10;
            this.this$0 = vPDNewToMobile;
            this.$buildStartMs = j11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new Lx1jI(this.$generation, this.this$0, this.$buildStartMs, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0024 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:12:0x0025). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r9)
                goto L25
            Lf:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L17:
                kotlin.ResultKt.throwOnFailure(r9)
            L1a:
                r8.label = r2
                r3 = 2000(0x7d0, double:9.88E-321)
                java.lang.Object r9 = kotlinx.coroutines.VX4rr.aXYSYCVY(r3, r8)
                if (r9 != r0) goto L25
                return r0
            L25:
                com.paytm.android.pd.tomobilenew.repo.MY3jR r9 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a
                long r3 = r8.$generation
                com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile r1 = r8.this$0
                com.paytm.android.pd.tomobilenew.usecase.VX4rr r1 = com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile.lLajV96G(r1)
                long r5 = r8.$buildStartMs
                long r5 = r1.eszJ2B0a(r5)
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r7 = "build: gen="
                r1.append(r7)
                r1.append(r3)
                java.lang.String r3 = " still calculating "
                r1.append(r3)
                r1.append(r5)
                java.lang.String r3 = "ms"
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                r9.eszJ2B0a(r1)
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile.Lx1jI.invokeSuspend(java.lang.Object):java.lang.Object");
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
            return VPDNewToMobile.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                com.paytm.android.pd.tomobilenew.usecase.LNd998w lNd998w = VPDNewToMobile.this.downloadPinAudioUseCase;
                this.label = 1;
                if (lNd998w.eszJ2B0a(this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements R3.LNd998w {
        public final Wl27nX2.AAnYcst aXYSYCVY;
        public final kotlinx.coroutines.flow.HicDZW eszJ2B0a;

        public N1vNRFSd(kotlinx.coroutines.flow.HicDZW contactFlow, Wl27nX2.AAnYcst config) {
            Intrinsics.checkNotNullParameter(contactFlow, "contactFlow");
            Intrinsics.checkNotNullParameter(config, "config");
            this.eszJ2B0a = contactFlow;
            this.aXYSYCVY = config;
        }

        public final kotlinx.coroutines.flow.HicDZW aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof N1vNRFSd)) {
                return false;
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY);
        }

        public final Wl27nX2.AAnYcst eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "AssistedFields(contactFlow=" + this.eszJ2B0a + ", config=" + this.aXYSYCVY + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class NUIvmoc extends SuspendLambda implements Function2 {
        final /* synthetic */ MPCChatChannel $channel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NUIvmoc(MPCChatChannel mPCChatChannel, Continuation<? super NUIvmoc> continuation) {
            super(2, continuation);
            this.$channel = mPCChatChannel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewToMobile.this.new NUIvmoc(this.$channel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NUIvmoc nUIvmoc;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                O3.RFQ3AA8 communicator = VPDNewToMobile.this.getCommunicator();
                List listListOf = CollectionsKt.listOf(this.$channel);
                PinUnpinOperation pinUnpinOperation = this.$channel.isPinned ? PinUnpinOperation.UNPIN : PinUnpinOperation.PIN;
                CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY;
                String pulseCategory = VPDNewToMobile.this.fields.eszJ2B0a().getPulseCategory();
                String source = VPDNewToMobile.this.fields.eszJ2B0a().getSource();
                this.label = 1;
                nUIvmoc = this;
                obj = communicator.kOOHmYh(listListOf, pinUnpinOperation, verticalId, pulseCategory, source, nUIvmoc);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                nUIvmoc = this;
            }
            if (!((Boolean) obj).booleanValue()) {
                VPDNewToMobile.this.pRC4y(new x4.LNd998w.RFQ3AA8(nUIvmoc.$channel.customType, VPDNewToMobile.this.configStore.oZ7qYn()));
            } else if (!nUIvmoc.$channel.isPinned && Intrinsics.areEqual(VPDNewToMobile.this.configStore.yxejkub().getIsEnable(), Boxing.boxBoolean(true))) {
                VPDNewToMobile.this.utility.mTWLV();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((NUIvmoc) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class O5Z56VT6 extends ContinuationImpl {
        long J$0;
        long J$1;
        long J$2;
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
            return VPDNewToMobile.this.mam7B(0L, null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements kotlinx.coroutines.flow.HicDZW {
            public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
                public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

                /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile$RFQ3AA8$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
                public static final class C1154MY3jR extends ContinuationImpl {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public C1154MY3jR(Continuation continuation) {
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
                    C1154MY3jR c1154MY3jR;
                    if (continuation instanceof C1154MY3jR) {
                        c1154MY3jR = (C1154MY3jR) continuation;
                        int i10 = c1154MY3jR.label;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c1154MY3jR.label = i10 - Integer.MIN_VALUE;
                        } else {
                            c1154MY3jR = new C1154MY3jR(continuation);
                        }
                    } else {
                        c1154MY3jR = new C1154MY3jR(continuation);
                    }
                    Object obj2 = c1154MY3jR.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = c1154MY3jR.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                        if (obj instanceof ChatQueryResult.ChatChannels) {
                            c1154MY3jR.label = 1;
                            if (jqavh.emit(obj, c1154MY3jR) == coroutine_suspended) {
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

            public AAnYcst(kotlinx.coroutines.flow.HicDZW hicDZW) {
                this.njNibPNp = hicDZW;
            }

            @Override // kotlinx.coroutines.flow.HicDZW
            public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
                Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ List<String> $businessTagCustomType;
            final /* synthetic */ boolean $enableVNTick;
            final /* synthetic */ List<String> $filterCustomTypeForVerifiedName;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ VPDNewToMobile this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(VPDNewToMobile vPDNewToMobile, boolean z10, List<String> list, List<String> list2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = vPDNewToMobile;
                this.$enableVNTick = z10;
                this.$filterCustomTypeForVerifiedName = list;
                this.$businessTagCustomType = list2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, this.$enableVNTick, this.$filterCustomTypeForVerifiedName, this.$businessTagCustomType, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object value;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List<MPCChatChannel> list = ((ChatQueryResult.ChatChannels) this.L$0).channels;
                boolean z10 = this.$enableVNTick;
                List<String> list2 = this.$filterCustomTypeForVerifiedName;
                VPDNewToMobile vPDNewToMobile = this.this$0;
                List<String> list3 = this.$businessTagCustomType;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (MPCChatChannel mPCChatChannel : list) {
                    boolean z11 = z10 && mPCChatChannel.contactName == null && Intrinsics.areEqual(mPCChatChannel.verifiedName, mPCChatChannel.channelName) && !list2.contains(mPCChatChannel.customType);
                    Pair pairJcL6PiUV = vPDNewToMobile.jcL6PiUV(mPCChatChannel);
                    Pair pair = (Pair) pairJcL6PiUV.component1();
                    TintedDrawable tintedDrawable = (TintedDrawable) pairJcL6PiUV.component2();
                    LastMessage lastMessage = mPCChatChannel.lastMessage;
                    String str = null;
                    LastMessage.PaymentMessage paymentMessage = lastMessage instanceof LastMessage.PaymentMessage ? (LastMessage.PaymentMessage) lastMessage : null;
                    boolean z12 = (paymentMessage == null || paymentMessage.isSender()) ? false : true;
                    boolean z13 = z12 && Intrinsics.areEqual(vPDNewToMobile.configStore.sxIF4R1().getEnabled(), Boxing.boxBoolean(true));
                    String str2 = mPCChatChannel.channelUrl;
                    String str3 = mPCChatChannel.channelImageUrl;
                    String initials = mPCChatChannel.getInitials();
                    String str4 = mPCChatChannel.channelName;
                    String str5 = pair != null ? (String) pair.getFirst() : null;
                    if (pair != null) {
                        str = (String) pair.getSecond();
                    }
                    String str6 = mPCChatChannel.customType;
                    arrayList.add(new p098d4.AAnYcst(str2, str6, mPCChatChannel, null, str3, initials, str4, tintedDrawable, null, str5, str, z11, list3.contains(str6), z12, z13));
                }
                ComposeList composeListAXYSYCVY = com.paytm.android.pd.tobank.states.AAnYcst.aXYSYCVY(arrayList);
                HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("screenName", "suggestions"), TuplesKt.to("hasItems", String.valueOf(!composeListAXYSYCVY.isEmpty())));
                com.paytm.android.pd.tomobile.GU39Hcg gU39Hcg = com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a;
                gU39Hcg.eszJ2B0a(mapHashMapOf);
                HashMap mapMnnFu = this.this$0.mnnFu();
                mapMnnFu.put("data", p497q7.SFMiYa.PREF_RECENTS);
                mapMnnFu.put("hasItems", String.valueOf(!composeListAXYSYCVY.isEmpty()));
                gU39Hcg.yxejkub(mapMnnFu);
                ItX6BnZf itX6BnZf = this.this$0.recentState;
                do {
                    value = itX6BnZf.getValue();
                } while (!itX6BnZf.compareAndSet(value, ((r4.NUIvmoc.MY3jR) value).eszJ2B0a(composeListAXYSYCVY)));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ChatQueryResult.ChatChannels chatChannels, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(chatChannels, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            RFQ3AA8 rfq3aa8 = VPDNewToMobile.this.new RFQ3AA8(continuation);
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
            QLaNltKD qLaNltKD = (QLaNltKD) this.L$0;
            I3.Lx1jI lx1jIOG3PNj = VPDNewToMobile.this.configStore.oG3PNj();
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
            kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(new AAnYcst(VPDNewToMobile.this.recentProvider.aXYSYCVY()), new MY3jR(VPDNewToMobile.this, zBooleanValue, list, businessTagCustomType, null)), qLaNltKD);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class SFMiYa extends SuspendLambda implements Function2 {
        final /* synthetic */ List<PGzD6265.MY3jR> $list;
        Object L$0;
        int label;
        final /* synthetic */ VPDNewToMobile this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SFMiYa(List<PGzD6265.MY3jR> list, VPDNewToMobile vPDNewToMobile, Continuation<? super SFMiYa> continuation) {
            super(2, continuation);
            this.$list = list;
            this.this$0 = vPDNewToMobile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new SFMiYa(this.$list, this.this$0, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0099  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list;
            List list2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    list = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list2 = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (!this.this$0.getDoNotShowSuggestedFavouritesSheet()) {
                    this.this$0.pRC4y(new x4.LNd998w.N1vNRFSd(list2));
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            List<PGzD6265.MY3jR> list3 = this.$list;
            Integer numIvfTYNl = this.this$0.suggestedFavouritesSheetManager.ivfTYNl();
            List listTake = CollectionsKt.take(list3, numIvfTYNl != null ? numIvfTYNl.intValue() : this.$list.size());
            if (listTake.isEmpty()) {
                return Unit.INSTANCE;
            }
            Kuh1mAB7 kuh1mAB7 = this.this$0.suggestedFavouritesSheetManager;
            this.L$0 = listTake;
            this.label = 1;
            Object objEszJ2B0a = kuh1mAB7.eszJ2B0a(listTake, this);
            if (objEszJ2B0a != coroutine_suspended) {
                list = listTake;
                obj = objEszJ2B0a;
            }
            return coroutine_suspended;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            list.size();
            if (zBooleanValue) {
                Long lELbhX59K = this.this$0.suggestedFavouritesSheetManager.eLbhX59K();
                long jLongValue = lELbhX59K != null ? lELbhX59K.longValue() : 0L;
                this.L$0 = list;
                this.label = 2;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(jLongValue, this) != coroutine_suspended) {
                    list2 = list;
                    if (!this.this$0.getDoNotShowSuggestedFavouritesSheet()) {
                        this.this$0.pRC4y(new x4.LNd998w.N1vNRFSd(list2));
                    }
                }
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((SFMiYa) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class U080F extends SuspendLambda implements Function2 {
        int label;

        public U080F(Continuation<? super U080F> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewToMobile.this.new U080F(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Kuh1mAB7 kuh1mAB7 = VPDNewToMobile.this.suggestedFavouritesSheetManager;
                this.label = 1;
                if (kuh1mAB7.zDWsfFRp(this) == coroutine_suspended) {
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
            return ((U080F) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VI3TfJlk extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ VPDNewToMobile njNibPNp;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile$VI3TfJlk$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1155MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[p289jd.Lx1jI.values().length];
                    try {
                        iArr[p289jd.Lx1jI.MARK_AS_FAVOURITE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[p289jd.Lx1jI.MARK_AS_UNFAVOURITE.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[p289jd.Lx1jI.DELETE_CHAT.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            public MY3jR(VPDNewToMobile vPDNewToMobile) {
                this.njNibPNp = vPDNewToMobile;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(O3.MY3jR mY3jR, Continuation continuation) {
                Object value;
                Object value2;
                Object value3;
                if (mY3jR instanceof O3.MY3jR.W7Cnq5.C0140MY3jR) {
                    p289jd.Lx1jI reason = ((O3.MY3jR.W7Cnq5.C0140MY3jR) mY3jR).eszJ2B0a().getReason();
                    Objects.toString(reason);
                    if (!this.njNibPNp.xtQACAHT()) {
                        ItX6BnZf itX6BnZf = this.njNibPNp.suggestionUpdateFlow;
                        do {
                            value3 = itX6BnZf.getValue();
                        } while (!itX6BnZf.compareAndSet(value3, new GU39Hcg("refresh_suggestion_" + reason, false, false, 6, null)));
                        return Unit.INSTANCE;
                    }
                    int i10 = C1155MY3jR.eszJ2B0a[reason.ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        ItX6BnZf itX6BnZf2 = this.njNibPNp.suggestionUpdateFlow;
                        do {
                            value = itX6BnZf2.getValue();
                        } while (!itX6BnZf2.compareAndSet(value, new GU39Hcg("refresh_suggestion_" + reason, true, false, 4, null)));
                    } else if (i10 == 3) {
                        ItX6BnZf itX6BnZf3 = this.njNibPNp.suggestionUpdateFlow;
                        do {
                            value2 = itX6BnZf3.getValue();
                        } while (!itX6BnZf3.compareAndSet(value2, new GU39Hcg("refresh_suggestion_" + reason, false, true, 2, null)));
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public VI3TfJlk(Continuation<? super VI3TfJlk> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewToMobile.this.new VI3TfJlk(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWZgyCN88q = VPDNewToMobile.this.getCommunicator().zgyCN88q();
                MY3jR mY3jR = new MY3jR(VPDNewToMobile.this);
                this.label = 1;
                if (hicDZWZgyCN88q.collect(mY3jR, this) == coroutine_suspended) {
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
            return ((VI3TfJlk) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class VVpVRy extends SuspendLambda implements Function2 {
        int label;

        public VVpVRy(Continuation<? super VVpVRy> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VPDNewToMobile.this.new VVpVRy(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            boolean z10 = true;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                O0DWnU o0DWnU = VPDNewToMobile.this.reminderAnimTooltipUseCase;
                this.label = 1;
                obj = o0DWnU.eszJ2B0a(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FsJiNjAN fsJiNjAN = (FsJiNjAN) obj;
            VPDNewToMobile vPDNewToMobile = VPDNewToMobile.this;
            if (!vPDNewToMobile.getDoNotShowSuggestedFavouritesSheet() && !fsJiNjAN.ivfTYNl()) {
                z10 = false;
            }
            vPDNewToMobile.rJf1uA1G(z10);
            fsJiNjAN.ivfTYNl();
            VPDNewToMobile.this.getDoNotShowSuggestedFavouritesSheet();
            VPDNewToMobile.this.pRC4y(new p703x4.LNd998w.C2330LNd998w(fsJiNjAN.zDWsfFRp(), fsJiNjAN.eszJ2B0a(), fsJiNjAN.ivfTYNl(), fsJiNjAN.eLbhX59K(), fsJiNjAN.aXYSYCVY()));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((VVpVRy) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 {
        public final int eszJ2B0a;

        public W7Cnq5(int i10) {
            this.eszJ2B0a = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof W7Cnq5) && this.eszJ2B0a == ((W7Cnq5) obj).eszJ2B0a;
        }

        public final int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return Integer.hashCode(this.eszJ2B0a);
        }

        public String toString() {
            return "ContactUpdateData(limit=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VPDNewToMobile(N1vNRFSd fields, H3.MY3jR configStore, com.paytm.android.pd.common.usecases.GU39Hcg previewTextAndDateUseCase, com.paytm.android.pd.tomobilenew.usecase.W7Cnq5 getApplicableSuggestionExperiment, Db8eU7XV suggestionProvider, com.paytm.android.pd.tomobilenew.repo.N1vNRFSd suggestionCacheRepo, com.paytm.android.pd.tomobilenew.repo.AAnYcst suggestionCacheHawkEye, com.paytm.android.pd.common.manager.utility.MY3jR utility, O0DWnU reminderAnimTooltipUseCase, G3.MY3jR analytics, UjGBKKw defaultDispatcher, UjGBKKw ioDispatcher, final O3.RFQ3AA8 communicator, com.paytm.android.pd.tomobilenew.usecase.LNd998w downloadPinAudioUseCase, Kuh1mAB7 suggestedFavouritesSheetManager) {
        super(communicator);
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(configStore, "configStore");
        Intrinsics.checkNotNullParameter(previewTextAndDateUseCase, "previewTextAndDateUseCase");
        Intrinsics.checkNotNullParameter(getApplicableSuggestionExperiment, "getApplicableSuggestionExperiment");
        Intrinsics.checkNotNullParameter(suggestionProvider, "suggestionProvider");
        Intrinsics.checkNotNullParameter(suggestionCacheRepo, "suggestionCacheRepo");
        Intrinsics.checkNotNullParameter(suggestionCacheHawkEye, "suggestionCacheHawkEye");
        Intrinsics.checkNotNullParameter(utility, "utility");
        Intrinsics.checkNotNullParameter(reminderAnimTooltipUseCase, "reminderAnimTooltipUseCase");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        Intrinsics.checkNotNullParameter(downloadPinAudioUseCase, "downloadPinAudioUseCase");
        Intrinsics.checkNotNullParameter(suggestedFavouritesSheetManager, "suggestedFavouritesSheetManager");
        this.fields = fields;
        this.configStore = configStore;
        this.previewTextAndDateUseCase = previewTextAndDateUseCase;
        this.getApplicableSuggestionExperiment = getApplicableSuggestionExperiment;
        this.suggestionProvider = suggestionProvider;
        this.suggestionCacheRepo = suggestionCacheRepo;
        this.suggestionCacheHawkEye = suggestionCacheHawkEye;
        this.utility = utility;
        this.reminderAnimTooltipUseCase = reminderAnimTooltipUseCase;
        this.analytics = analytics;
        this.defaultDispatcher = defaultDispatcher;
        this.ioDispatcher = ioDispatcher;
        this.downloadPinAudioUseCase = downloadPinAudioUseCase;
        this.suggestedFavouritesSheetManager = suggestedFavouritesSheetManager;
        boolean zUYRSwDm = configStore.uYRSwDm();
        boolean zAXYSYCVY = DrXCNOo9.aXYSYCVY(configStore.oZuW0(), 0, 2, null);
        Long screenOpenElapsedMs = fields.eszJ2B0a().getScreenOpenElapsedMs();
        this.perfContext = new VX4rr(zUYRSwDm, zAXYSYCVY, screenOpenElapsedMs != null ? screenOpenElapsedMs.longValue() : DrXCNOo9.zDWsfFRp(), new B7egvu() { // from class: com.paytm.android.pd.tomobilenew.viewmodels.NUIvmoc
            @Override // com.paytm.android.pd.tomobilenew.usecase.B7egvu
            public final void eszJ2B0a(ZnYtB8l znYtB8l) {
                VPDNewToMobile.hLnhOuCL(this.eszJ2B0a, znYtB8l);
            }
        }, null, 16, null);
        this.currentPerfTrigger = "initial";
        ItX6BnZf itX6BnZfEszJ2B0a = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(PGzD6265.RFQ3AA8.zDWsfFRp.eszJ2B0a());
        this.suggestionState = itX6BnZfEszJ2B0a;
        CWlPQz9u cWlPQz9uAXYSYCVY = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a);
        Boolean enableLongPress = configStore.gOqrBax().getEnableLongPress();
        this.suggestionSection = new PGzD6265("Suggestions", cWlPQz9uAXYSYCVY, enableLongPress != null ? enableLongPress.booleanValue() : false, new JmXmcSi(this));
        ItX6BnZf itX6BnZfEszJ2B0a2 = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(r4.NUIvmoc.MY3jR.aXYSYCVY.eszJ2B0a());
        this.recentState = itX6BnZfEszJ2B0a2;
        CWlPQz9u cWlPQz9uAXYSYCVY2 = kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a2);
        boolean zELbhX59K = configStore.eLbhX59K();
        Boolean enableLongPress2 = configStore.bJd1xA().getEnableLongPress();
        this.recentSection = new p524r4.NUIvmoc(QrScanSessionLogger.ACTION_RECENTS, cWlPQz9uAXYSYCVY2, zELbhX59K, enableLongPress2 != null ? enableLongPress2.booleanValue() : true);
        ItX6BnZf itX6BnZfEszJ2B0a3 = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(r4.W7Cnq5.AAnYcst.osx7Pl0E.eszJ2B0a());
        this.contactState = itX6BnZfEszJ2B0a3;
        this.contactSection = new p524r4.W7Cnq5("Contacts", kotlinx.coroutines.flow.Lx1jI.aXYSYCVY(itX6BnZfEszJ2B0a3), configStore.eLbhX59K());
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.PAYTM_DISCOVERY;
        ChatChannelQuery.Builder builder = new ChatChannelQuery.Builder();
        builder.limit = 10;
        builder.shouldFetchLastMessage = true;
        builder.showPinnedChatsOnTop = false;
        Unit unit = Unit.INSTANCE;
        this.recentProvider = communicator.asrpyB(verticalId, builder.build());
        this.suggestionUpdateFlow = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(new GU39Hcg("Initial Load", false, false, 6, null));
        this.isSuggestionCacheEnabled = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.viewmodels.O5Z56VT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(VPDNewToMobile.j7Fl83(communicator));
            }
        });
        this.contactLimit = 10;
        ItX6BnZf itX6BnZfEszJ2B0a4 = kotlinx.coroutines.flow.FsJiNjAN.eszJ2B0a(new W7Cnq5(10));
        this.contactUpdateFlow = itX6BnZfEszJ2B0a4;
        this.newToMobileCustomTypesSet = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.viewmodels.AXWzg4r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPDNewToMobile.jG8vLKI(this.njNibPNp);
            }
        });
        this.renderingAttributes = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.viewmodels.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPDNewToMobile.c8t6q(this.njNibPNp);
            }
        });
        this.suggestionSFLimit = 8;
        this.userId = LazyKt.lazy(new Function0() { // from class: com.paytm.android.pd.tomobilenew.viewmodels.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VPDNewToMobile.ewis9(communicator);
            }
        });
        VPDBaseViewModel.mdZSo(this, null, new MY3jR(null), 1, null);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new AAnYcst(null), 3, null);
        wsnPLH(defaultDispatcher, new RFQ3AA8(null));
        kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.ceTXybVl(itX6BnZfEszJ2B0a4, fields.aXYSYCVY(), new LNd998w(null)), CuakH3s9.eszJ2B0a(this));
        if (fields.eszJ2B0a().getShowReminderIcon()) {
            mpAwBV();
        }
        ygu2r();
        yFlnvGrD();
    }

    public static final HashMap c8t6q(VPDNewToMobile vPDNewToMobile) {
        return MapsKt.hashMapOf(TuplesKt.to("screenName", "suggestions"), TuplesKt.to(p497q7.SFMiYa.INSURANCE_VARIENT, vPDNewToMobile.fields.eszJ2B0a().getPulseCategory()));
    }

    public static final String ewis9(O3.RFQ3AA8 rfq3aa8) {
        String strK1RnCK1W = rfq3aa8.k1RnCK1W();
        return strK1RnCK1W == null ? "-1" : strK1RnCK1W;
    }

    public static final void hLnhOuCL(VPDNewToMobile vPDNewToMobile, ZnYtB8l event) {
        Intrinsics.checkNotNullParameter(event, "event");
        vPDNewToMobile.analytics.ivfTYNl(vPDNewToMobile.smw6jwGK(event));
    }

    public static final boolean j7Fl83(O3.RFQ3AA8 rfq3aa8) {
        return rfq3aa8.aXYSYCVY("tmSuggestionCache");
    }

    public static final HashSet jG8vLKI(VPDNewToMobile vPDNewToMobile) {
        List listZlPyDfl = vPDNewToMobile.configStore.zlPyDfl();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZlPyDfl, 10));
        Iterator it2 = listZlPyDfl.iterator();
        while (it2.hasNext()) {
            arrayList.add(ChannelCustomType.INSTANCE.custom((String) it2.next()));
        }
        return CollectionsKt.toHashSet(arrayList);
    }

    public static /* synthetic */ void lfkSI(VPDNewToMobile vPDNewToMobile, String str, JSONObject jSONObject, Long l10, Integer num, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            l10 = null;
        }
        if ((i10 & 8) != 0) {
            num = null;
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        vPDNewToMobile.rFPiQv6(str, jSONObject, l10, num, z10);
    }

    public static final Unit m9CVKvQy(Set set, int i10, ChatChannelQuery.Builder updateQuery) {
        Intrinsics.checkNotNullParameter(updateQuery, "$this$updateQuery");
        updateQuery.customTypes = set;
        updateQuery.limit = i10;
        updateQuery.showPinnedChatsOnTop = false;
        return Unit.INSTANCE;
    }

    public static /* synthetic */ JSONObject uGNMI(VPDNewToMobile vPDNewToMobile, SuggestionCacheConfig suggestionCacheConfig, String str, Long l10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            l10 = null;
        }
        return vPDNewToMobile.eeGvX4e(suggestionCacheConfig, str, l10);
    }

    public final String aJzbOa5L() {
        return (String) this.userId.getValue();
    }

    public final HashSet ahxwvx7() {
        return (HashSet) this.newToMobileCustomTypesSet.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x010c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0178  */
    /* JADX WARN: Code duplicated, block: B:41:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:43:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:45:0x0227  */
    /* JADX WARN: Code duplicated, block: B:47:0x0248  */
    /* JADX WARN: Code duplicated, block: B:50:0x024e  */
    /* JADX WARN: Code duplicated, block: B:56:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x01fa, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x0227, please report this as an issue */
    public final Object b1ka9(Continuation continuation) throws JSONException {
        AXWzg4r aXWzg4r;
        SuggestionCacheConfig suggestionCacheConfig;
        long j10;
        VPDNewToMobile vPDNewToMobile;
        VPDNewToMobile vPDNewToMobile2;
        SuggestionCacheConfig suggestionCacheConfig2;
        ItX6BnZf itX6BnZf;
        Object value;
        com.paytm.android.pd.tomobilenew.repo.LNd998w lNd998w;
        long jEszJ2B0a;
        VPDNewToMobile vPDNewToMobile3;
        Long lEszJ2B0a;
        String str;
        ItX6BnZf itX6BnZf2;
        Object value2;
        if (continuation instanceof AXWzg4r) {
            aXWzg4r = (AXWzg4r) continuation;
            int i10 = aXWzg4r.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aXWzg4r.label = i10 - Integer.MIN_VALUE;
            } else {
                aXWzg4r = new AXWzg4r(continuation);
            }
        } else {
            aXWzg4r = new AXWzg4r(continuation);
        }
        AXWzg4r aXWzg4r2 = aXWzg4r;
        Object obj = aXWzg4r2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aXWzg4r2.label;
        if (i11 != 0) {
            if (i11 == 1) {
                SuggestionCacheConfig suggestionCacheConfig3 = (SuggestionCacheConfig) aXWzg4r2.L$1;
                VPDNewToMobile vPDNewToMobile4 = (VPDNewToMobile) aXWzg4r2.L$0;
                ResultKt.throwOnFailure(obj);
                suggestionCacheConfig2 = suggestionCacheConfig3;
                vPDNewToMobile2 = vPDNewToMobile4;
                lfkSI(vPDNewToMobile2, "cache_miss", uGNMI(vPDNewToMobile2, suggestionCacheConfig2, "disabled", null, 4, null), null, null, false, 28, null);
                itX6BnZf = vPDNewToMobile2.suggestionState;
                do {
                    value = itX6BnZf.getValue();
                } while (!itX6BnZf.compareAndSet(value, PGzD6265.RFQ3AA8.aXYSYCVY((PGzD6265.RFQ3AA8) value, true, 0, null, 6, null)));
                return Unit.INSTANCE;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = aXWzg4r2.J$0;
            SuggestionCacheConfig suggestionCacheConfig4 = (SuggestionCacheConfig) aXWzg4r2.L$1;
            VPDNewToMobile vPDNewToMobile5 = (VPDNewToMobile) aXWzg4r2.L$0;
            ResultKt.throwOnFailure(obj);
            suggestionCacheConfig = suggestionCacheConfig4;
            vPDNewToMobile = vPDNewToMobile5;
            lNd998w = (com.paytm.android.pd.tomobilenew.repo.LNd998w) obj;
            jEszJ2B0a = vPDNewToMobile.perfContext.eszJ2B0a(j10);
            if (lNd998w instanceof com.paytm.android.pd.tomobilenew.repo.LNd998w.MY3jR) {
                com.paytm.android.pd.tomobilenew.repo.LNd998w.MY3jR mY3jR = (com.paytm.android.pd.tomobilenew.repo.LNd998w.MY3jR) lNd998w;
                VPDNewToMobile vPDNewToMobile6 = vPDNewToMobile;
                JSONObject jSONObjectPut = uGNMI(vPDNewToMobile6, suggestionCacheConfig, null, Boxing.boxLong(mY3jR.eszJ2B0a()), 2, null).put("items", mY3jR.eLbhX59K().size());
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                lfkSI(vPDNewToMobile6, "cache_hit", jSONObjectPut, Boxing.boxLong(jEszJ2B0a), Boxing.boxInt(mY3jR.eLbhX59K().size()), false, 16, null);
                vPDNewToMobile6.shownFromCache = true;
                vPDNewToMobile6.shownCacheAgeSeconds = Boxing.boxLong(mY3jR.eszJ2B0a());
                com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst = vPDNewToMobile6.suggestionCacheHawkEye;
                String strEszJ2B0a = com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(mY3jR.eszJ2B0a());
                long jEszJ2B0a2 = mY3jR.eszJ2B0a();
                int size = mY3jR.eLbhX59K().size();
                long jAXYSYCVY = mY3jR.aXYSYCVY();
                SuggestionExperiment suggestionExperiment = vPDNewToMobile6.applicableSuggestionExperiment;
                aAnYcst.eszJ2B0a("load=cache age=" + strEszJ2B0a + " ageSec=" + jEszJ2B0a2 + " items=" + size + " gen=" + jAXYSYCVY + " exp=" + (suggestionExperiment != null ? suggestionExperiment.getExperimentID() : null));
                com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("open: showing cached grid saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(mY3jR.eszJ2B0a()) + " ago, read=" + jEszJ2B0a + "ms, items=" + mY3jR.eLbhX59K().size() + ", sfLimit=" + vPDNewToMobile6.suggestionSFLimit);
                vPDNewToMobile6.sjlceay(mY3jR.eLbhX59K());
            } else {
                vPDNewToMobile3 = vPDNewToMobile;
                if (lNd998w instanceof com.paytm.android.pd.tomobilenew.repo.LNd998w.AAnYcst) {
                    throw new NoWhenBranchMatchedException();
                }
                com.paytm.android.pd.tomobilenew.repo.LNd998w.AAnYcst aAnYcst2 = (com.paytm.android.pd.tomobilenew.repo.LNd998w.AAnYcst) lNd998w;
                com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("open: no usable cache (" + aAnYcst2.aXYSYCVY() + "), shimmer until the fresh build");
                com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst3 = vPDNewToMobile3.suggestionCacheHawkEye;
                String strAXYSYCVY = aAnYcst2.aXYSYCVY();
                lEszJ2B0a = aAnYcst2.eszJ2B0a();
                if (lEszJ2B0a != null) {
                    long jLongValue = lEszJ2B0a.longValue();
                    str = " age=" + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(jLongValue) + " ageSec=" + jLongValue;
                    if (str == null) {
                        str = "";
                    }
                } else {
                    str = "";
                }
                SuggestionExperiment suggestionExperiment2 = vPDNewToMobile3.applicableSuggestionExperiment;
                aAnYcst3.eszJ2B0a("load=fresh reason=" + strAXYSYCVY + str + " exp=" + (suggestionExperiment2 != null ? suggestionExperiment2.getExperimentID() : null));
                lfkSI(vPDNewToMobile3, "cache_miss", vPDNewToMobile3.eeGvX4e(suggestionCacheConfig, aAnYcst2.aXYSYCVY(), aAnYcst2.eszJ2B0a()), Boxing.boxLong(jEszJ2B0a), null, false, 24, null);
                itX6BnZf2 = vPDNewToMobile3.suggestionState;
                do {
                    value2 = itX6BnZf2.getValue();
                } while (!itX6BnZf2.compareAndSet(value2, PGzD6265.RFQ3AA8.aXYSYCVY((PGzD6265.RFQ3AA8) value2, true, 0, null, 6, null)));
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        SuggestionCacheConfig suggestionCacheConfigFk0tr = this.configStore.fk0tr();
        if (suggestionCacheConfigFk0tr.isCacheDisabled()) {
            com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("open: cache disabled by GTM kill switch, loading fresh");
            com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst4 = this.suggestionCacheHawkEye;
            SuggestionExperiment suggestionExperiment3 = this.applicableSuggestionExperiment;
            aAnYcst4.eszJ2B0a("load=fresh reason=disabled exp=" + (suggestionExperiment3 != null ? suggestionExperiment3.getExperimentID() : null));
            com.paytm.android.pd.tomobilenew.repo.N1vNRFSd n1vNRFSd = this.suggestionCacheRepo;
            aXWzg4r2.L$0 = this;
            aXWzg4r2.L$1 = suggestionCacheConfigFk0tr;
            aXWzg4r2.label = 1;
            if (n1vNRFSd.aXYSYCVY(aXWzg4r2) != coroutine_suspended) {
                vPDNewToMobile2 = this;
                suggestionCacheConfig2 = suggestionCacheConfigFk0tr;
                lfkSI(vPDNewToMobile2, "cache_miss", uGNMI(vPDNewToMobile2, suggestionCacheConfig2, "disabled", null, 4, null), null, null, false, 28, null);
                itX6BnZf = vPDNewToMobile2.suggestionState;
                do {
                    value = itX6BnZf.getValue();
                } while (!itX6BnZf.compareAndSet(value, PGzD6265.RFQ3AA8.aXYSYCVY((PGzD6265.RFQ3AA8) value, true, 0, null, 6, null)));
                return Unit.INSTANCE;
            }
        } else {
            long jOsx7Pl0E = this.perfContext.osx7Pl0E();
            com.paytm.android.pd.tomobilenew.repo.N1vNRFSd n1vNRFSd2 = this.suggestionCacheRepo;
            String strAJzbOa5L = aJzbOa5L();
            SuggestionExperiment suggestionExperiment4 = this.applicableSuggestionExperiment;
            boolean zRjljd6i = this.utility.rjljd6i();
            Long effectiveTtlSeconds = suggestionCacheConfigFk0tr.getEffectiveTtlSeconds();
            aXWzg4r2.L$0 = this;
            aXWzg4r2.L$1 = suggestionCacheConfigFk0tr;
            aXWzg4r2.J$0 = jOsx7Pl0E;
            aXWzg4r2.label = 2;
            Object objZDWsfFRp = n1vNRFSd2.zDWsfFRp(strAJzbOa5L, suggestionExperiment4, zRjljd6i, effectiveTtlSeconds, aXWzg4r2);
            if (objZDWsfFRp != coroutine_suspended) {
                suggestionCacheConfig = suggestionCacheConfigFk0tr;
                obj = objZDWsfFRp;
                j10 = jOsx7Pl0E;
                vPDNewToMobile = this;
                lNd998w = (com.paytm.android.pd.tomobilenew.repo.LNd998w) obj;
                jEszJ2B0a = vPDNewToMobile.perfContext.eszJ2B0a(j10);
                if (lNd998w instanceof com.paytm.android.pd.tomobilenew.repo.LNd998w.MY3jR) {
                    com.paytm.android.pd.tomobilenew.repo.LNd998w.MY3jR mY3jR2 = (com.paytm.android.pd.tomobilenew.repo.LNd998w.MY3jR) lNd998w;
                    VPDNewToMobile vPDNewToMobile7 = vPDNewToMobile;
                    JSONObject jSONObjectPut2 = uGNMI(vPDNewToMobile7, suggestionCacheConfig, null, Boxing.boxLong(mY3jR2.eszJ2B0a()), 2, null).put("items", mY3jR2.eLbhX59K().size());
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                    lfkSI(vPDNewToMobile7, "cache_hit", jSONObjectPut2, Boxing.boxLong(jEszJ2B0a), Boxing.boxInt(mY3jR2.eLbhX59K().size()), false, 16, null);
                    vPDNewToMobile7.shownFromCache = true;
                    vPDNewToMobile7.shownCacheAgeSeconds = Boxing.boxLong(mY3jR2.eszJ2B0a());
                    com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst5 = vPDNewToMobile7.suggestionCacheHawkEye;
                    String strEszJ2B0a2 = com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(mY3jR2.eszJ2B0a());
                    long jEszJ2B0a3 = mY3jR2.eszJ2B0a();
                    int size2 = mY3jR2.eLbhX59K().size();
                    long jAXYSYCVY2 = mY3jR2.aXYSYCVY();
                    SuggestionExperiment suggestionExperiment5 = vPDNewToMobile7.applicableSuggestionExperiment;
                    if (suggestionExperiment5 != null) {
                    }
                    aAnYcst5.eszJ2B0a("load=cache age=" + strEszJ2B0a2 + " ageSec=" + jEszJ2B0a3 + " items=" + size2 + " gen=" + jAXYSYCVY2 + " exp=" + (suggestionExperiment5 != null ? suggestionExperiment5.getExperimentID() : null));
                    com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("open: showing cached grid saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(mY3jR2.eszJ2B0a()) + " ago, read=" + jEszJ2B0a + "ms, items=" + mY3jR2.eLbhX59K().size() + ", sfLimit=" + vPDNewToMobile7.suggestionSFLimit);
                    vPDNewToMobile7.sjlceay(mY3jR2.eLbhX59K());
                } else {
                    vPDNewToMobile3 = vPDNewToMobile;
                    if (lNd998w instanceof com.paytm.android.pd.tomobilenew.repo.LNd998w.AAnYcst) {
                        throw new NoWhenBranchMatchedException();
                    }
                    com.paytm.android.pd.tomobilenew.repo.LNd998w.AAnYcst aAnYcst6 = (com.paytm.android.pd.tomobilenew.repo.LNd998w.AAnYcst) lNd998w;
                    com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a("open: no usable cache (" + aAnYcst6.aXYSYCVY() + "), shimmer until the fresh build");
                    com.paytm.android.pd.tomobilenew.repo.AAnYcst aAnYcst7 = vPDNewToMobile3.suggestionCacheHawkEye;
                    String strAXYSYCVY2 = aAnYcst6.aXYSYCVY();
                    lEszJ2B0a = aAnYcst6.eszJ2B0a();
                    if (lEszJ2B0a != null) {
                        long jLongValue2 = lEszJ2B0a.longValue();
                        str = " age=" + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(jLongValue2) + " ageSec=" + jLongValue2;
                        if (str == null) {
                            str = "";
                        }
                    } else {
                        str = "";
                    }
                    SuggestionExperiment suggestionExperiment6 = vPDNewToMobile3.applicableSuggestionExperiment;
                    if (suggestionExperiment6 != null) {
                    }
                    aAnYcst7.eszJ2B0a("load=fresh reason=" + strAXYSYCVY2 + str + " exp=" + (suggestionExperiment6 != null ? suggestionExperiment6.getExperimentID() : null));
                    lfkSI(vPDNewToMobile3, "cache_miss", vPDNewToMobile3.eeGvX4e(suggestionCacheConfig, aAnYcst6.aXYSYCVY(), aAnYcst6.eszJ2B0a()), Boxing.boxLong(jEszJ2B0a), null, false, 24, null);
                    itX6BnZf2 = vPDNewToMobile3.suggestionState;
                    do {
                        value2 = itX6BnZf2.getValue();
                    } while (!itX6BnZf2.compareAndSet(value2, PGzD6265.RFQ3AA8.aXYSYCVY((PGzD6265.RFQ3AA8) value2, true, 0, null, 6, null)));
                }
                return Unit.INSTANCE;
            }
        }
        return coroutine_suspended;
    }

    public final void cSLNcU() throws JSONException {
        nuVNgEgU(((PGzD6265.RFQ3AA8) this.suggestionState.getValue()).eLbhX59K().size());
        if (this.isFirstRenderLogged) {
            return;
        }
        this.isFirstRenderLogged = true;
        VX4rr vX4rr = this.perfContext;
        SuggestionExperiment suggestionExperiment = this.applicableSuggestionExperiment;
        String experimentID = suggestionExperiment != null ? suggestionExperiment.getExperimentID() : null;
        VX4rr vX4rr2 = this.perfContext;
        vX4rr.aXYSYCVY(new ZnYtB8l("first_render", experimentID, null, null, null, null, Long.valueOf(vX4rr2.eszJ2B0a(vX4rr2.ivfTYNl())), null, false, p497q7.SFMiYa.INTENT_ALTERNATE_REQUEST_SIGN_IN, null));
    }

    public final void e6rmnLZn() {
        Object value;
        ItX6BnZf itX6BnZf = this.contactState;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, r4.W7Cnq5.AAnYcst.aXYSYCVY((r4.W7Cnq5.AAnYcst) value, true, null, false, false, false, 14, null)));
    }

    public final JSONObject eeGvX4e(SuggestionCacheConfig cacheConfig, String reason, Long ageSeconds) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (reason != null) {
            jSONObject.put("reason", reason);
        }
        if (ageSeconds != null) {
            long jLongValue = ageSeconds.longValue();
            jSONObject.put("ageHrs", jLongValue / ((long) 3600));
            jSONObject.put("ageBucket", com.paytm.android.pd.tomobilenew.repo.JQAVH.aXYSYCVY(jLongValue));
        }
        jSONObject.put("expiryOn", Intrinsics.areEqual(cacheConfig.getExpiryEnabled(), Boolean.TRUE));
        Long effectiveTtlSeconds = cacheConfig.getEffectiveTtlSeconds();
        if (effectiveTtlSeconds != null) {
            jSONObject.put("ttlHrs", effectiveTtlSeconds.longValue() / ((long) 3600));
        }
        return jSONObject;
    }

    public final Pair jcL6PiUV(MPCChatChannel channel) {
        LastMessage lastMessage = channel.lastMessage;
        Pair pairEszJ2B0a = this.previewTextAndDateUseCase.eszJ2B0a(lastMessage, true);
        TintedDrawable tintedDrawableSgCXktTD = null;
        if (com.paytm.android.pd.common.usecases.Lx1jI.dUI84(!StringsKt.isBlank((CharSequence) pairEszJ2B0a.getFirst()), com.paytm.android.pd.common.usecases.Lx1jI.ivfTYNl(lastMessage), this.configStore.eszJ2B0a(), false, 0L, 24, null)) {
            String str = channel.subtitle;
            if (str == null) {
                str = "";
            }
            return new Pair(new Pair(str, str), null);
        }
        if (lastMessage instanceof LastMessage.PaymentMessage) {
            tintedDrawableSgCXktTD = com.paytm.android.pd.common.usecases.Lx1jI.oZ7qYn((LastMessage.PaymentMessage) lastMessage, getCommunicator());
        } else if (lastMessage instanceof LastMessage.OtherMessage) {
            tintedDrawableSgCXktTD = getCommunicator().sgCXktTD(((LastMessage.OtherMessage) lastMessage).getPrefixIcon());
        }
        return new Pair(pairEszJ2B0a, tintedDrawableSgCXktTD);
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01bd A[Catch: all -> 0x004b, TryCatch #0 {all -> 0x004b, blocks: (B:6:0x0025, B:8:0x0033, B:10:0x003a, B:12:0x0040, B:18:0x004e, B:20:0x0058, B:28:0x006f, B:31:0x0079, B:32:0x007d, B:34:0x0092, B:36:0x0098, B:38:0x009c, B:42:0x00bd, B:46:0x00c8, B:79:0x01c6, B:39:0x00a0, B:40:0x00a2, B:47:0x00db, B:50:0x00e5, B:51:0x00ee, B:53:0x0102, B:57:0x010d, B:58:0x011e, B:61:0x0128, B:63:0x0132, B:68:0x013e, B:69:0x0160, B:71:0x0166, B:72:0x017a, B:76:0x01ab, B:77:0x01bd, B:78:0x01c2), top: B:87:0x0025 }] */
    public final void kD6QDVn(SanitizedResponseModel data) {
        Object objM429constructorimpl;
        boolean zAdd;
        String string;
        Object value;
        Object value2;
        Object value3;
        SFJsonObject verticalProperties;
        int i10;
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        for (View view : data.getRvWidgets()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                if (Intrinsics.areEqual(view.getType(), "custom")) {
                    Properties properties = view.getProperties();
                    int i11 = 0;
                    if (properties != null && (verticalProperties = properties.getVerticalProperties()) != null && (i10 = verticalProperties.getInt("limit")) >= 0) {
                        i11 = i10;
                    }
                    final int i12 = i11;
                    String customType = view.getProperties().getCustomType();
                    if (customType != null) {
                        int iHashCode = customType.hashCode();
                        if (iHashCode != -934918565) {
                            if (iHashCode != 951526432) {
                                if (iHashCode == 1197722116 && customType.equals("suggestion")) {
                                    this.suggestionSFLimit = i12;
                                    ItX6BnZf itX6BnZf = this.suggestionState;
                                    do {
                                        value2 = itX6BnZf.getValue();
                                    } while (!itX6BnZf.compareAndSet(value2, PGzD6265.RFQ3AA8.aXYSYCVY((PGzD6265.RFQ3AA8) value2, false, i12, null, 5, null)));
                                    if (xtQACAHT()) {
                                        List list = this.shownSuggestions;
                                        if (list != null) {
                                            sjlceay(list);
                                        }
                                    } else {
                                        ItX6BnZf itX6BnZf2 = this.suggestionUpdateFlow;
                                        do {
                                            value3 = itX6BnZf2.getValue();
                                        } while (!itX6BnZf2.compareAndSet(value3, new GU39Hcg(SFConstants.SF_RESPONSE, false, false, 6, null)));
                                    }
                                    PGzD6265 pGzD6265 = this.suggestionSection;
                                    String title = view.getTitle();
                                    zAdd = arrayList.add(PGzD6265.aXYSYCVY(pGzD6265, title == null ? "" : title, null, false, null, 14, null));
                                } else {
                                    zAdd = arrayList.add(view);
                                }
                            } else if (customType.equals(p497q7.SFMiYa.CONTACT_MSG)) {
                                com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a.zDWsfFRp();
                                this.contactLimit = i12;
                                ItX6BnZf itX6BnZf3 = this.contactUpdateFlow;
                                do {
                                    value = itX6BnZf3.getValue();
                                } while (!itX6BnZf3.compareAndSet(value, new W7Cnq5(this.contactLimit)));
                                p524r4.W7Cnq5 w7Cnq5 = this.contactSection;
                                String title2 = view.getTitle();
                                zAdd = arrayList.add(p524r4.W7Cnq5.aXYSYCVY(w7Cnq5, title2 == null ? "" : title2, null, false, 6, null));
                            } else {
                                zAdd = arrayList.add(view);
                            }
                        } else if (customType.equals(Ac.RFQ3AA8.GTM_KEY_PDP_RECENTLY_VIEWED_SIMILAR_PRODUCT)) {
                            SFJsonObject verticalProperties2 = view.getProperties().getVerticalProperties();
                            List listSplit$default = StringsKt.split$default((CharSequence) ((verticalProperties2 == null || (string = verticalProperties2.getString("custom_types")) == null) ? "" : string), new String[]{","}, false, 0, 6, (Object) null);
                            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                            Iterator it2 = listSplit$default.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(ChannelCustomType.INSTANCE.custom((String) it2.next()));
                            }
                            final Set set = CollectionsKt.toSet(arrayList2);
                            C3.LNd998w.MY3jR.eszJ2B0a(this.recentProvider, 0L, new Function1() { // from class: com.paytm.android.pd.tomobilenew.viewmodels.Gyx10a
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return VPDNewToMobile.m9CVKvQy(set, i12, (ChatChannelQuery.Builder) obj);
                                }
                            }, 1, null);
                            ahxwvx7().clear();
                            ahxwvx7().addAll(set);
                            p524r4.NUIvmoc nUIvmoc = this.recentSection;
                            String title3 = view.getTitle();
                            zAdd = arrayList.add(p524r4.NUIvmoc.aXYSYCVY(nUIvmoc, title3 == null ? "" : title3, null, false, false, 14, null));
                        } else {
                            zAdd = arrayList.add(view);
                        }
                    } else {
                        zAdd = arrayList.add(view);
                    }
                } else {
                    zAdd = arrayList.add(view);
                }
                objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(zAdd));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                Objects.toString(view);
            }
            data.setRenderList(arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0252  */
    /* JADX WARN: Code duplicated, block: B:120:0x0291  */
    /* JADX WARN: Code duplicated, block: B:129:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:135:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:157:0x031d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0326 A[Catch: all -> 0x02f9, CancellationException -> 0x02fd, TRY_LEAVE, TryCatch #11 {all -> 0x02f9, blocks: (B:197:0x0387, B:199:0x0391, B:200:0x03aa, B:202:0x03b4, B:204:0x03c0, B:207:0x03e2, B:211:0x0424, B:212:0x043e, B:138:0x02f5, B:164:0x0331, B:166:0x0340, B:168:0x034d, B:159:0x0326, B:161:0x032a, B:163:0x032e), top: B:233:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:163:0x032e A[Catch: all -> 0x02f9, CancellationException -> 0x02fd, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x02f9, blocks: (B:197:0x0387, B:199:0x0391, B:200:0x03aa, B:202:0x03b4, B:204:0x03c0, B:207:0x03e2, B:211:0x0424, B:212:0x043e, B:138:0x02f5, B:164:0x0331, B:166:0x0340, B:168:0x034d, B:159:0x0326, B:161:0x032a, B:163:0x032e), top: B:233:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:172:0x0356  */
    /* JADX WARN: Code duplicated, block: B:174:0x0359  */
    /* JADX WARN: Code duplicated, block: B:199:0x0391 A[Catch: all -> 0x02f9, TryCatch #11 {all -> 0x02f9, blocks: (B:197:0x0387, B:199:0x0391, B:200:0x03aa, B:202:0x03b4, B:204:0x03c0, B:207:0x03e2, B:211:0x0424, B:212:0x043e, B:138:0x02f5, B:164:0x0331, B:166:0x0340, B:168:0x034d, B:159:0x0326, B:161:0x032a, B:163:0x032e), top: B:233:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:202:0x03b4 A[Catch: all -> 0x02f9, TryCatch #11 {all -> 0x02f9, blocks: (B:197:0x0387, B:199:0x0391, B:200:0x03aa, B:202:0x03b4, B:204:0x03c0, B:207:0x03e2, B:211:0x0424, B:212:0x043e, B:138:0x02f5, B:164:0x0331, B:166:0x0340, B:168:0x034d, B:159:0x0326, B:161:0x032a, B:163:0x032e), top: B:233:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:204:0x03c0 A[Catch: all -> 0x02f9, TryCatch #11 {all -> 0x02f9, blocks: (B:197:0x0387, B:199:0x0391, B:200:0x03aa, B:202:0x03b4, B:204:0x03c0, B:207:0x03e2, B:211:0x0424, B:212:0x043e, B:138:0x02f5, B:164:0x0331, B:166:0x0340, B:168:0x034d, B:159:0x0326, B:161:0x032a, B:163:0x032e), top: B:233:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:206:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:209:0x041f  */
    /* JADX WARN: Code duplicated, block: B:210:0x0422  */
    /* JADX WARN: Code duplicated, block: B:214:0x0441  */
    /* JADX WARN: Code duplicated, block: B:218:0x0158 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x032a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x01ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x021f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x026f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x016e  */
    /* JADX WARN: Code duplicated, block: B:66:0x019d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x019f A[Catch: all -> 0x0163, CancellationException -> 0x01a3, PHI: r0
  0x019f: PHI (r0v59 java.util.List) = (r0v16 java.util.List), (r0v56 java.util.List) binds: [B:66:0x019d, B:73:0x01af] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x0163, blocks: (B:55:0x0158, B:67:0x019f, B:74:0x01b4, B:71:0x01ab, B:73:0x01af), top: B:218:0x0158 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01af A[Catch: all -> 0x0163, CancellationException -> 0x01a3, TryCatch #1 {all -> 0x0163, blocks: (B:55:0x0158, B:67:0x019f, B:74:0x01b4, B:71:0x01ab, B:73:0x01af), top: B:218:0x0158 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:94:0x0236  */
    /* JADX WARN: Instruction removed from duplicated block: B:199:0x0391, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:204:0x03c0, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0046: MOVE (r13 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:71), block:B:19:0x0045 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v2, types: [long] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [long] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile$GU39Hcg] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.paytm.android.pd.tomobilenew.usecase.VX4rr] */
    /* JADX WARN: Type inference failed for: r1v50 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v11, types: [androidx.lifecycle.Q5YIo, com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v25, types: [com.paytm.android.pd.tomobilenew.viewmodels.VPDNewToMobile] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21, types: [long] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v5, types: [long] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [kotlinx.coroutines.IDClkQ0] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v7, types: [kotlinx.coroutines.IDClkQ0] */
    /* JADX WARN: Type inference failed for: r6v8, types: [com.paytm.android.pd.tomobilenew.usecase.VX4rr] */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.paytm.android.pd.tomobilenew.usecase.VX4rr] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.String] */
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
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    public final Object kwniG(GU39Hcg gU39Hcg, Continuation continuation) throws Throwable {
        HicDZW hicDZW;
        ?? r10;
        ?? r11;
        Object obj;
        ?? r12;
        ?? r13;
        ?? r14;
        Ref.ObjectRef objectRef;
        String str;
        GU39Hcg gU39Hcg2;
        IDClkQ0 iDClkQ0;
        long j10;
        long j11;
        VPDNewToMobile vPDNewToMobile;
        ?? r15;
        Long l10;
        String str2;
        String str3;
        long j12;
        ?? r16;
        ?? r17;
        Object obj2;
        long j13;
        ?? r18;
        ?? r19;
        long j14;
        Object obj3;
        ?? r20;
        ?? r21;
        List listEmptyList;
        Ref.ObjectRef objectRef2;
        long jEszJ2B0a;
        Object objBoxInt;
        long j15;
        IDClkQ0 iDClkQ1;
        IDClkQ0 iDClkQ2;
        long j16;
        IDClkQ0 iDClkQ3;
        IDClkQ0 iDClkQ4;
        long j17;
        long j18;
        Object obj4;
        ?? r22;
        ArrayList arrayList;
        Iterator it2;
        List list;
        ?? r110;
        Object obj5;
        ?? r23;
        ?? r24;
        ?? r25;
        VPDNewToMobile vPDNewToMobile2;
        String str4;
        String str5;
        String str6;
        VPDNewToMobile vPDNewToMobile3;
        long j19;
        IDClkQ0 iDClkQ0ZDWsfFRp;
        long j20;
        if (continuation instanceof HicDZW) {
            hicDZW = (HicDZW) continuation;
            int i10 = hicDZW.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hicDZW.label = i10 - Integer.MIN_VALUE;
            } else {
                hicDZW = new HicDZW(continuation);
            }
        } else {
            hicDZW = new HicDZW(continuation);
        }
        HicDZW hicDZW2 = hicDZW;
        Object objDUI84 = hicDZW2.result;
        ?? coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r26 = hicDZW2.label;
        ?? r111 = 1;
        try {
            if (r26 != 0) {
                try {
                    if (r26 == 1) {
                        long j21 = hicDZW2.J$1;
                        long j22 = hicDZW2.J$0;
                        IDClkQ0 iDClkQ5 = (IDClkQ0) hicDZW2.L$4;
                        objectRef = (Ref.ObjectRef) hicDZW2.L$3;
                        str = (String) hicDZW2.L$2;
                        gU39Hcg2 = (GU39Hcg) hicDZW2.L$1;
                        VPDNewToMobile vPDNewToMobile4 = (VPDNewToMobile) hicDZW2.L$0;
                        ResultKt.throwOnFailure(objDUI84);
                        iDClkQ0 = iDClkQ5;
                        j10 = j22;
                        j11 = j21;
                        vPDNewToMobile = vPDNewToMobile4;
                        try {
                            try {
                                listEmptyList = (List) objDUI84;
                                objectRef2 = objectRef;
                                jEszJ2B0a = vPDNewToMobile.perfContext.eszJ2B0a(j11);
                                if (listEmptyList != null) {
                                    try {
                                        try {
                                            objBoxInt = Boxing.boxInt(listEmptyList.size());
                                        } catch (CancellationException e10) {
                                            e = e10;
                                            r11 = j10;
                                            r12 = "put(...)";
                                            r111 = iDClkQ0;
                                            r13 = j11;
                                            r14 = vPDNewToMobile;
                                            if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                                            }
                                            if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                                long jEszJ2B0a2 = r14.perfContext.eszJ2B0a(r13);
                                                l10 = r14.shownCacheAgeSeconds;
                                                if (l10 != null) {
                                                    str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                                    if (str2 == null) {
                                                        str2 = "";
                                                    }
                                                } else {
                                                    str2 = "";
                                                }
                                                mY3jR.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a2 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                                JSONObject jSONObjectPut = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                                if (r14.shownSuggestions == null) {
                                                    str3 = "first_load";
                                                } else {
                                                    str3 = "background";
                                                }
                                                JSONObject jSONObjectPut2 = jSONObjectPut.put("phase", str3);
                                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, r12);
                                                lfkSI(r14, "refresh_cancelled", jSONObjectPut2, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                                            }
                                            throw e;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r10 = iDClkQ0;
                                    }
                                } else {
                                    objBoxInt = "failed";
                                }
                                Object obj6 = objBoxInt;
                                StringBuilder sb2 = new StringBuilder();
                                j12 = j11;
                                try {
                                    sb2.append("build: done gen=");
                                    sb2.append(j10);
                                    sb2.append(" in ");
                                    sb2.append(jEszJ2B0a);
                                    sb2.append("ms items=");
                                    sb2.append(obj6);
                                    vPDNewToMobile.o8XBpFs(sb2.toString());
                                    if (!vPDNewToMobile.xtQACAHT()) {
                                        if (listEmptyList != null) {
                                            vPDNewToMobile.sjlceay(listEmptyList);
                                        } else {
                                            try {
                                                if (vPDNewToMobile.shownSuggestions == null) {
                                                    listEmptyList = CollectionsKt.emptyList();
                                                    vPDNewToMobile.sjlceay(listEmptyList);
                                                }
                                            } catch (CancellationException e11) {
                                                e = e11;
                                                r19 = j10;
                                                r21 = "put(...)";
                                                obj3 = iDClkQ0;
                                                r20 = vPDNewToMobile;
                                                j14 = j12;
                                            }
                                        }
                                        Unit unit = Unit.INSTANCE;
                                        if (iDClkQ0 != null) {
                                            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                                        }
                                        return unit;
                                    }
                                    if (listEmptyList == null) {
                                        try {
                                            try {
                                                JSONObject jSONObjectPut3 = new JSONObject().put("result", "build_failed");
                                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
                                                j15 = j10;
                                                try {
                                                    String str7 = str;
                                                    iDClkQ4 = iDClkQ0;
                                                    try {
                                                        lfkSI(vPDNewToMobile, "cache_saved", jSONObjectPut3, Boxing.boxLong(jEszJ2B0a), null, false, 24, null);
                                                        vPDNewToMobile.suggestionCacheHawkEye.eszJ2B0a("build_failed gen=" + j15 + " via=" + str7 + " buildMs=" + jEszJ2B0a + " error=" + objectRef2.element);
                                                        if (vPDNewToMobile.shownSuggestions == null) {
                                                            try {
                                                                vPDNewToMobile.sjlceay(CollectionsKt.emptyList());
                                                            } catch (CancellationException e12) {
                                                                e = e12;
                                                                iDClkQ3 = iDClkQ4;
                                                                j17 = j15;
                                                                r21 = "put(...)";
                                                                r20 = vPDNewToMobile;
                                                                r19 = j17;
                                                                obj3 = iDClkQ3;
                                                                j14 = j12;
                                                                r13 = j14;
                                                                r12 = r21;
                                                                r14 = r20;
                                                                r11 = r19;
                                                                r111 = obj3;
                                                                if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                                    r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                                                                }
                                                                if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                                    com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR2 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                                                    long jEszJ2B0a3 = r14.perfContext.eszJ2B0a(r13);
                                                                    l10 = r14.shownCacheAgeSeconds;
                                                                    if (l10 != null) {
                                                                        str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                                                        if (str2 == null) {
                                                                            str2 = "";
                                                                        }
                                                                    } else {
                                                                        str2 = "";
                                                                    }
                                                                    mY3jR2.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a3 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                                                    JSONObject jSONObjectPut4 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                                                    if (r14.shownSuggestions == null) {
                                                                        str3 = "first_load";
                                                                    } else {
                                                                        str3 = "background";
                                                                    }
                                                                    JSONObject jSONObjectPut5 = jSONObjectPut4.put("phase", str3);
                                                                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut5, r12);
                                                                    lfkSI(r14, "refresh_cancelled", jSONObjectPut5, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                                                                }
                                                                throw e;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                r10 = iDClkQ4;
                                                            }
                                                        }
                                                        Unit unit2 = Unit.INSTANCE;
                                                        if (iDClkQ4 != null) {
                                                            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ4, null, 1, null);
                                                        }
                                                        return unit2;
                                                    } catch (CancellationException e13) {
                                                        e = e13;
                                                        iDClkQ2 = iDClkQ4;
                                                        j16 = j15;
                                                        iDClkQ3 = iDClkQ2;
                                                        j17 = j16;
                                                        r21 = "put(...)";
                                                        r20 = vPDNewToMobile;
                                                        r19 = j17;
                                                        obj3 = iDClkQ3;
                                                        j14 = j12;
                                                        r13 = j14;
                                                        r12 = r21;
                                                        r14 = r20;
                                                        r11 = r19;
                                                        r111 = obj3;
                                                        if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                            r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                                                        }
                                                        if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                            com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR3 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                                            long jEszJ2B0a4 = r14.perfContext.eszJ2B0a(r13);
                                                            l10 = r14.shownCacheAgeSeconds;
                                                            if (l10 != null) {
                                                                str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                                                if (str2 == null) {
                                                                    str2 = "";
                                                                }
                                                            } else {
                                                                str2 = "";
                                                            }
                                                            mY3jR3.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a4 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                                            JSONObject jSONObjectPut6 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                                            if (r14.shownSuggestions == null) {
                                                                str3 = "first_load";
                                                            } else {
                                                                str3 = "background";
                                                            }
                                                            JSONObject jSONObjectPut7 = jSONObjectPut6.put("phase", str3);
                                                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut7, r12);
                                                            lfkSI(r14, "refresh_cancelled", jSONObjectPut7, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                                                        }
                                                        throw e;
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        iDClkQ1 = iDClkQ4;
                                                        r10 = iDClkQ1;
                                                    }
                                                } catch (CancellationException e14) {
                                                    e = e14;
                                                    iDClkQ2 = iDClkQ0;
                                                    j16 = j15;
                                                    iDClkQ3 = iDClkQ2;
                                                    j17 = j16;
                                                    r21 = "put(...)";
                                                    r20 = vPDNewToMobile;
                                                    r19 = j17;
                                                    obj3 = iDClkQ3;
                                                    j14 = j12;
                                                    r13 = j14;
                                                    r12 = r21;
                                                    r14 = r20;
                                                    r11 = r19;
                                                    r111 = obj3;
                                                    if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                        r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                                                    }
                                                    if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                        com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR4 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                                        long jEszJ2B0a5 = r14.perfContext.eszJ2B0a(r13);
                                                        l10 = r14.shownCacheAgeSeconds;
                                                        if (l10 != null) {
                                                            str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                                            if (str2 == null) {
                                                                str2 = "";
                                                            }
                                                        } else {
                                                            str2 = "";
                                                        }
                                                        mY3jR4.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a5 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                                        JSONObject jSONObjectPut8 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                                        if (r14.shownSuggestions == null) {
                                                            str3 = "first_load";
                                                        } else {
                                                            str3 = "background";
                                                        }
                                                        JSONObject jSONObjectPut9 = jSONObjectPut8.put("phase", str3);
                                                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut9, r12);
                                                        lfkSI(r14, "refresh_cancelled", jSONObjectPut9, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                                                    }
                                                    throw e;
                                                }
                                            } catch (CancellationException e15) {
                                                e = e15;
                                                j15 = j10;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            iDClkQ1 = iDClkQ0;
                                        }
                                    } else {
                                        j18 = j10;
                                        obj4 = str;
                                        iDClkQ1 = iDClkQ0;
                                        r22 = gU39Hcg2;
                                        try {
                                            try {
                                                List list2 = listEmptyList;
                                                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                                                it2 = list2.iterator();
                                                while (it2.hasNext()) {
                                                    try {
                                                        arrayList.add(((CachedSuggestion) it2.next()).getIdentifier());
                                                    } catch (CancellationException e16) {
                                                        e = e16;
                                                        iDClkQ3 = iDClkQ1;
                                                        j17 = j18;
                                                        r21 = "put(...)";
                                                        r20 = vPDNewToMobile;
                                                        r19 = j17;
                                                        obj3 = iDClkQ3;
                                                        j14 = j12;
                                                        r13 = j14;
                                                        r12 = r21;
                                                        r14 = r20;
                                                        r11 = r19;
                                                        r111 = obj3;
                                                        if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                            r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                                                        }
                                                        if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                            com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR5 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                                            long jEszJ2B0a6 = r14.perfContext.eszJ2B0a(r13);
                                                            l10 = r14.shownCacheAgeSeconds;
                                                            if (l10 != null) {
                                                                str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                                                if (str2 == null) {
                                                                    str2 = "";
                                                                }
                                                            } else {
                                                                str2 = "";
                                                            }
                                                            mY3jR5.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a6 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                                            JSONObject jSONObjectPut10 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                                            if (r14.shownSuggestions == null) {
                                                                str3 = "first_load";
                                                            } else {
                                                                str3 = "background";
                                                            }
                                                            JSONObject jSONObjectPut11 = jSONObjectPut10.put("phase", str3);
                                                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut11, r12);
                                                            lfkSI(r14, "refresh_cancelled", jSONObjectPut11, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                                                        }
                                                        throw e;
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        r10 = iDClkQ1;
                                                        if (r10 != 0) {
                                                            IDClkQ0.MY3jR.eszJ2B0a(r10, null, 1, null);
                                                        }
                                                        throw th;
                                                    }
                                                }
                                                vPDNewToMobile.latestBuiltIds = CollectionsKt.toSet(arrayList);
                                                list = vPDNewToMobile.shownSuggestions;
                                                try {
                                                    try {
                                                        try {
                                                            if (r22.eLbhX59K()) {
                                                                try {
                                                                    vPDNewToMobile.shownFromCache = false;
                                                                    vPDNewToMobile.sjlceay(listEmptyList);
                                                                    try {
                                                                        try {
                                                                            JSONObject jSONObject = new JSONObject();
                                                                            vPDNewToMobile2 = vPDNewToMobile;
                                                                            try {
                                                                                if (StringsKt.contains$default((CharSequence) r22.eszJ2B0a(), (CharSequence) "UNFAVOURITE", false, 2, (Object) null)) {
                                                                                    str4 = "unfav";
                                                                                } else {
                                                                                    str4 = "fav";
                                                                                }
                                                                                JSONObject jSONObjectPut12 = jSONObject.put("action", str4).put("mode", "on_screen");
                                                                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut12, "put(...)");
                                                                                r22 = "put(...)";
                                                                                obj5 = obj4;
                                                                                VPDNewToMobile vPDNewToMobile5 = vPDNewToMobile2;
                                                                                obj4 = iDClkQ1;
                                                                                r110 = coroutine_suspended;
                                                                                coroutine_suspended = j18;
                                                                                lfkSI(vPDNewToMobile5, "fav_refresh", jSONObjectPut12, Boxing.boxLong(jEszJ2B0a), Boxing.boxInt(listEmptyList.size()), false, 16, null);
                                                                                vPDNewToMobile = vPDNewToMobile5;
                                                                            } catch (CancellationException e17) {
                                                                                e = e17;
                                                                                obj4 = iDClkQ1;
                                                                                r22 = "put(...)";
                                                                                vPDNewToMobile = vPDNewToMobile2;
                                                                                coroutine_suspended = j18;
                                                                                r19 = coroutine_suspended;
                                                                                r21 = r22;
                                                                                r20 = vPDNewToMobile;
                                                                                obj3 = obj4;
                                                                                j14 = j12;
                                                                                r13 = j14;
                                                                                r12 = r21;
                                                                                r14 = r20;
                                                                                r11 = r19;
                                                                                r111 = obj3;
                                                                                if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                                                    r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                                                                                }
                                                                                if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                                                    com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR6 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                                                                    long jEszJ2B0a7 = r14.perfContext.eszJ2B0a(r13);
                                                                                    l10 = r14.shownCacheAgeSeconds;
                                                                                    if (l10 != null) {
                                                                                        str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                                                                        if (str2 == null) {
                                                                                            str2 = "";
                                                                                        }
                                                                                    } else {
                                                                                        str2 = "";
                                                                                    }
                                                                                    mY3jR6.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a7 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                                                                    JSONObject jSONObjectPut13 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                                                                    if (r14.shownSuggestions == null) {
                                                                                        str3 = "first_load";
                                                                                    } else {
                                                                                        str3 = "background";
                                                                                    }
                                                                                    JSONObject jSONObjectPut14 = jSONObjectPut13.put("phase", str3);
                                                                                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut14, r12);
                                                                                    lfkSI(r14, "refresh_cancelled", jSONObjectPut14, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                                                                                }
                                                                                throw e;
                                                                            }
                                                                        } catch (Throwable th7) {
                                                                            th = th7;
                                                                            r111 = iDClkQ1;
                                                                            r10 = r111;
                                                                            if (r10 != 0) {
                                                                                IDClkQ0.MY3jR.eszJ2B0a(r10, null, 1, null);
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    } catch (CancellationException e18) {
                                                                        e = e18;
                                                                        obj4 = iDClkQ1;
                                                                        r22 = "put(...)";
                                                                        coroutine_suspended = j18;
                                                                        r19 = coroutine_suspended;
                                                                        r21 = r22;
                                                                        r20 = vPDNewToMobile;
                                                                        obj3 = obj4;
                                                                        j14 = j12;
                                                                        r13 = j14;
                                                                        r12 = r21;
                                                                        r14 = r20;
                                                                        r11 = r19;
                                                                        r111 = obj3;
                                                                        if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                                            r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                                                                        }
                                                                        if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                                            com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR7 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                                                            long jEszJ2B0a8 = r14.perfContext.eszJ2B0a(r13);
                                                                            l10 = r14.shownCacheAgeSeconds;
                                                                            if (l10 != null) {
                                                                                str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                                                                if (str2 == null) {
                                                                                    str2 = "";
                                                                                }
                                                                            } else {
                                                                                str2 = "";
                                                                            }
                                                                            mY3jR7.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a8 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                                                            JSONObject jSONObjectPut15 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                                                            if (r14.shownSuggestions == null) {
                                                                                str3 = "first_load";
                                                                            } else {
                                                                                str3 = "background";
                                                                            }
                                                                            JSONObject jSONObjectPut16 = jSONObjectPut15.put("phase", str3);
                                                                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut16, r12);
                                                                            lfkSI(r14, "refresh_cancelled", jSONObjectPut16, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                                                                        }
                                                                        throw e;
                                                                    }
                                                                } catch (CancellationException e19) {
                                                                    e = e19;
                                                                    obj4 = iDClkQ1;
                                                                }
                                                            } else {
                                                                r110 = coroutine_suspended;
                                                                r22 = "put(...)";
                                                                obj5 = obj4;
                                                                obj4 = iDClkQ1;
                                                                coroutine_suspended = j18;
                                                                if (list != null) {
                                                                    vPDNewToMobile.sjlceay(listEmptyList);
                                                                    r22 = r22;
                                                                    vPDNewToMobile = vPDNewToMobile;
                                                                    coroutine_suspended = coroutine_suspended;
                                                                    obj4 = obj4;
                                                                    r110 = r110;
                                                                    obj5 = obj5;
                                                                } else {
                                                                    try {
                                                                        if (vPDNewToMobile.shownFromCache) {
                                                                            vPDNewToMobile.ywA25jds(list, listEmptyList, jEszJ2B0a);
                                                                            r22 = r22;
                                                                            vPDNewToMobile = vPDNewToMobile;
                                                                            coroutine_suspended = coroutine_suspended;
                                                                            obj4 = obj4;
                                                                            r110 = r110;
                                                                            obj5 = obj5;
                                                                        }
                                                                        hicDZW2.L$0 = vPDNewToMobile;
                                                                        hicDZW2.L$1 = obj4;
                                                                        hicDZW2.L$2 = null;
                                                                        hicDZW2.L$3 = null;
                                                                        hicDZW2.L$4 = null;
                                                                        hicDZW2.J$0 = coroutine_suspended;
                                                                        hicDZW2.J$1 = j12;
                                                                        hicDZW2.label = 2;
                                                                        j13 = j12;
                                                                        r23 = coroutine_suspended;
                                                                        r24 = vPDNewToMobile;
                                                                        r25 = r110;
                                                                        if (r24.mam7B(r23, listEmptyList, jEszJ2B0a, obj5, hicDZW2) == r25) {
                                                                            return r25;
                                                                        }
                                                                        r15 = obj4;
                                                                    } catch (CancellationException e20) {
                                                                        e = e20;
                                                                        r16 = coroutine_suspended;
                                                                        r17 = r22;
                                                                        r18 = vPDNewToMobile;
                                                                        obj2 = obj4;
                                                                        j13 = j12;
                                                                        r19 = r16;
                                                                        r21 = r17;
                                                                        r20 = r18;
                                                                        obj3 = obj2;
                                                                        j14 = j13;
                                                                        r13 = j14;
                                                                        r12 = r21;
                                                                        r14 = r20;
                                                                        r11 = r19;
                                                                        r111 = obj3;
                                                                        if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                                            r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                                                                        }
                                                                        if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                                            com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR8 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                                                            long jEszJ2B0a9 = r14.perfContext.eszJ2B0a(r13);
                                                                            l10 = r14.shownCacheAgeSeconds;
                                                                            if (l10 != null) {
                                                                                str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                                                                if (str2 == null) {
                                                                                    str2 = "";
                                                                                }
                                                                            } else {
                                                                                str2 = "";
                                                                            }
                                                                            mY3jR8.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a9 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                                                            JSONObject jSONObjectPut17 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                                                            if (r14.shownSuggestions == null) {
                                                                                str3 = "first_load";
                                                                            } else {
                                                                                str3 = "background";
                                                                            }
                                                                            JSONObject jSONObjectPut18 = jSONObjectPut17.put("phase", str3);
                                                                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut18, r12);
                                                                            lfkSI(r14, "refresh_cancelled", jSONObjectPut18, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                                                                        }
                                                                        throw e;
                                                                    }
                                                                }
                                                            }
                                                            r25 = r110;
                                                            if (r24.mam7B(r23, listEmptyList, jEszJ2B0a, obj5, hicDZW2) == r25) {
                                                                return r25;
                                                            }
                                                            r15 = obj4;
                                                        } catch (CancellationException e21) {
                                                            e = e21;
                                                            r18 = r24;
                                                            r17 = r22;
                                                            r16 = r23;
                                                            obj2 = obj4;
                                                            r19 = r16;
                                                            r21 = r17;
                                                            r20 = r18;
                                                            obj3 = obj2;
                                                            j14 = j13;
                                                            r13 = j14;
                                                            r12 = r21;
                                                            r14 = r20;
                                                            r11 = r19;
                                                            r111 = obj3;
                                                            if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                                r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                                                            }
                                                            if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                                com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR9 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                                                long jEszJ2B0a10 = r14.perfContext.eszJ2B0a(r13);
                                                                l10 = r14.shownCacheAgeSeconds;
                                                                if (l10 != null) {
                                                                    str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                                                    if (str2 == null) {
                                                                        str2 = "";
                                                                    }
                                                                } else {
                                                                    str2 = "";
                                                                }
                                                                mY3jR9.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a10 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                                                JSONObject jSONObjectPut19 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                                                if (r14.shownSuggestions == null) {
                                                                    str3 = "first_load";
                                                                } else {
                                                                    str3 = "background";
                                                                }
                                                                JSONObject jSONObjectPut110 = jSONObjectPut19.put("phase", str3);
                                                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut110, r12);
                                                                lfkSI(r14, "refresh_cancelled", jSONObjectPut110, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                                                            }
                                                            throw e;
                                                        }
                                                        hicDZW2.J$1 = j12;
                                                        hicDZW2.label = 2;
                                                        j13 = j12;
                                                        r23 = coroutine_suspended;
                                                        r24 = vPDNewToMobile;
                                                    } catch (CancellationException e22) {
                                                        e = e22;
                                                        j12 = j12;
                                                        r16 = coroutine_suspended;
                                                        r17 = r22;
                                                        r18 = vPDNewToMobile;
                                                        obj2 = obj4;
                                                        j13 = j12;
                                                        r19 = r16;
                                                        r21 = r17;
                                                        r20 = r18;
                                                        obj3 = obj2;
                                                        j14 = j13;
                                                        r13 = j14;
                                                        r12 = r21;
                                                        r14 = r20;
                                                        r11 = r19;
                                                        r111 = obj3;
                                                        if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                            r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                                                        }
                                                        if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                                            com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR10 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                                            long jEszJ2B0a11 = r14.perfContext.eszJ2B0a(r13);
                                                            l10 = r14.shownCacheAgeSeconds;
                                                            if (l10 != null) {
                                                                str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                                                if (str2 == null) {
                                                                    str2 = "";
                                                                }
                                                            } else {
                                                                str2 = "";
                                                            }
                                                            mY3jR10.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a11 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                                            JSONObject jSONObjectPut111 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                                            if (r14.shownSuggestions == null) {
                                                                str3 = "first_load";
                                                            } else {
                                                                str3 = "background";
                                                            }
                                                            JSONObject jSONObjectPut112 = jSONObjectPut111.put("phase", str3);
                                                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut112, r12);
                                                            lfkSI(r14, "refresh_cancelled", jSONObjectPut112, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                                                        }
                                                        throw e;
                                                    }
                                                    hicDZW2.L$0 = vPDNewToMobile;
                                                    hicDZW2.L$1 = obj4;
                                                    hicDZW2.L$2 = null;
                                                    hicDZW2.L$3 = null;
                                                    hicDZW2.L$4 = null;
                                                    hicDZW2.J$0 = coroutine_suspended;
                                                } catch (CancellationException e23) {
                                                    e = e23;
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                r111 = iDClkQ1;
                                            }
                                        } catch (CancellationException e24) {
                                            e = e24;
                                            obj2 = iDClkQ1;
                                            r17 = "put(...)";
                                            r18 = vPDNewToMobile;
                                            r16 = j18;
                                            j13 = j12;
                                        }
                                    }
                                    if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                        r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                                    }
                                    if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                        com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR11 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                        long jEszJ2B0a12 = r14.perfContext.eszJ2B0a(r13);
                                        l10 = r14.shownCacheAgeSeconds;
                                        if (l10 != null) {
                                            str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                            if (str2 == null) {
                                                str2 = "";
                                            }
                                        } else {
                                            str2 = "";
                                        }
                                        mY3jR11.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a12 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                        JSONObject jSONObjectPut113 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                        if (r14.shownSuggestions == null) {
                                            str3 = "first_load";
                                        } else {
                                            str3 = "background";
                                        }
                                        JSONObject jSONObjectPut114 = jSONObjectPut113.put("phase", str3);
                                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut114, r12);
                                        lfkSI(r14, "refresh_cancelled", jSONObjectPut114, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                                    }
                                    throw e;
                                } catch (CancellationException e25) {
                                    e = e25;
                                    r16 = j10;
                                    r17 = "put(...)";
                                    obj2 = iDClkQ0;
                                    r18 = vPDNewToMobile;
                                    j13 = j12;
                                    r19 = r16;
                                    r21 = r17;
                                    r20 = r18;
                                    obj3 = obj2;
                                    j14 = j13;
                                    r13 = j14;
                                    r12 = r21;
                                    r14 = r20;
                                    r11 = r19;
                                    r111 = obj3;
                                    if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                        r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                                    }
                                    if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                        com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR12 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                        long jEszJ2B0a13 = r14.perfContext.eszJ2B0a(r13);
                                        l10 = r14.shownCacheAgeSeconds;
                                        if (l10 != null) {
                                            str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                            if (str2 == null) {
                                                str2 = "";
                                            }
                                        } else {
                                            str2 = "";
                                        }
                                        mY3jR12.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a13 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                        JSONObject jSONObjectPut115 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                        if (r14.shownSuggestions == null) {
                                            str3 = "first_load";
                                        } else {
                                            str3 = "background";
                                        }
                                        JSONObject jSONObjectPut116 = jSONObjectPut115.put("phase", str3);
                                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut116, r12);
                                        lfkSI(r14, "refresh_cancelled", jSONObjectPut116, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                                    }
                                    throw e;
                                }
                            } catch (CancellationException e26) {
                                e = e26;
                                j12 = j11;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            r111 = iDClkQ0;
                        }
                        r13 = j14;
                        r12 = r21;
                        r14 = r20;
                        r11 = r19;
                        r111 = obj3;
                        if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                            r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                        }
                        if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                            com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR13 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                            long jEszJ2B0a14 = r14.perfContext.eszJ2B0a(r13);
                            l10 = r14.shownCacheAgeSeconds;
                            if (l10 != null) {
                                str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                if (str2 == null) {
                                    str2 = "";
                                }
                            } else {
                                str2 = "";
                            }
                            mY3jR13.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a14 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                            JSONObject jSONObjectPut117 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                            if (r14.shownSuggestions == null) {
                                str3 = "first_load";
                            } else {
                                str3 = "background";
                            }
                            JSONObject jSONObjectPut118 = jSONObjectPut117.put("phase", str3);
                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut118, r12);
                            lfkSI(r14, "refresh_cancelled", jSONObjectPut118, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                        }
                        throw e;
                    }
                    if (r26 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j23 = hicDZW2.J$1;
                    long j24 = hicDZW2.J$0;
                    IDClkQ0 iDClkQ6 = (IDClkQ0) hicDZW2.L$1;
                    ResultKt.throwOnFailure(objDUI84);
                    r15 = iDClkQ6;
                    if (r15 != 0) {
                        IDClkQ0.MY3jR.eszJ2B0a(r15, null, 1, null);
                    }
                    return Unit.INSTANCE;
                } catch (CancellationException e27) {
                    e = e27;
                    r11 = -2147483648;
                    r111 = obj;
                    r12 = "put(...)";
                    r13 = r26;
                    r14 = 2;
                } catch (Throwable th10) {
                    th = th10;
                }
            } else {
                ResultKt.throwOnFailure(objDUI84);
                this.currentPerfTrigger = DrXCNOo9.ivfTYNl(gU39Hcg.eszJ2B0a());
                long jELbhX59K = this.suggestionCacheRepo.eLbhX59K();
                long jOsx7Pl0E = this.perfContext.osx7Pl0E();
                if (gU39Hcg.eLbhX59K()) {
                    str5 = "favourite refresh (shown live)";
                } else if (this.shownSuggestions == null) {
                    str5 = "first load (shown live)";
                } else {
                    str5 = gU39Hcg.aXYSYCVY() ? "background after chat sync (saved for next visit)" : "background (saved for next visit)";
                }
                o8XBpFs("build: start gen=" + jELbhX59K + " " + gU39Hcg.eszJ2B0a() + " -> " + str5);
                if (gU39Hcg.eLbhX59K()) {
                    str6 = "fav_on_screen";
                } else {
                    str6 = gU39Hcg.aXYSYCVY() ? "chat_sync" : "open";
                }
                str = str6;
                Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                if (xtQACAHT()) {
                    vPDNewToMobile3 = this;
                    j19 = jELbhX59K;
                    iDClkQ0ZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new Lx1jI(j19, vPDNewToMobile3, jOsx7Pl0E, null), 3, null);
                } else {
                    vPDNewToMobile3 = this;
                    j19 = jELbhX59K;
                    iDClkQ0ZDWsfFRp = null;
                }
                try {
                    try {
                        UjGBKKw ujGBKKw = vPDNewToMobile3.defaultDispatcher;
                        j20 = j19;
                        VPDNewToMobile vPDNewToMobile6 = vPDNewToMobile3;
                        try {
                            JQAVH jqavh = vPDNewToMobile6.new JQAVH(gU39Hcg, objectRef3, jOsx7Pl0E, null);
                            hicDZW2.L$0 = vPDNewToMobile6;
                            hicDZW2.L$1 = gU39Hcg;
                            hicDZW2.L$2 = str;
                            hicDZW2.L$3 = objectRef3;
                            hicDZW2.L$4 = iDClkQ0ZDWsfFRp;
                            hicDZW2.J$0 = j20;
                            hicDZW2.J$1 = jOsx7Pl0E;
                            hicDZW2.label = 1;
                            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKw, jqavh, hicDZW2);
                            if (objDUI84 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            IDClkQ0 iDClkQ7 = iDClkQ0ZDWsfFRp;
                            objectRef = objectRef3;
                            j11 = jOsx7Pl0E;
                            j10 = j20;
                            iDClkQ0 = iDClkQ7;
                            gU39Hcg2 = gU39Hcg;
                            vPDNewToMobile = vPDNewToMobile6;
                            listEmptyList = (List) objDUI84;
                            objectRef2 = objectRef;
                            jEszJ2B0a = vPDNewToMobile.perfContext.eszJ2B0a(j11);
                            if (listEmptyList != null) {
                                objBoxInt = Boxing.boxInt(listEmptyList.size());
                            } else {
                                objBoxInt = "failed";
                            }
                            Object obj7 = objBoxInt;
                            StringBuilder sb3 = new StringBuilder();
                            j12 = j11;
                            sb3.append("build: done gen=");
                            sb3.append(j10);
                            sb3.append(" in ");
                            sb3.append(jEszJ2B0a);
                            sb3.append("ms items=");
                            sb3.append(obj7);
                            vPDNewToMobile.o8XBpFs(sb3.toString());
                            if (!vPDNewToMobile.xtQACAHT()) {
                                if (listEmptyList != null) {
                                    vPDNewToMobile.sjlceay(listEmptyList);
                                } else if (vPDNewToMobile.shownSuggestions == null) {
                                    listEmptyList = CollectionsKt.emptyList();
                                    vPDNewToMobile.sjlceay(listEmptyList);
                                }
                                Unit unit3 = Unit.INSTANCE;
                                if (iDClkQ0 != null) {
                                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
                                }
                                return unit3;
                            }
                            if (listEmptyList == null) {
                                JSONObject jSONObjectPut20 = new JSONObject().put("result", "build_failed");
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut20, "put(...)");
                                j15 = j10;
                                String str8 = str;
                                iDClkQ4 = iDClkQ0;
                                lfkSI(vPDNewToMobile, "cache_saved", jSONObjectPut20, Boxing.boxLong(jEszJ2B0a), null, false, 24, null);
                                vPDNewToMobile.suggestionCacheHawkEye.eszJ2B0a("build_failed gen=" + j15 + " via=" + str8 + " buildMs=" + jEszJ2B0a + " error=" + objectRef2.element);
                                if (vPDNewToMobile.shownSuggestions == null) {
                                    vPDNewToMobile.sjlceay(CollectionsKt.emptyList());
                                }
                                Unit unit4 = Unit.INSTANCE;
                                if (iDClkQ4 != null) {
                                    IDClkQ0.MY3jR.eszJ2B0a(iDClkQ4, null, 1, null);
                                }
                                return unit4;
                            }
                            j18 = j10;
                            obj4 = str;
                            iDClkQ1 = iDClkQ0;
                            r22 = gU39Hcg2;
                            List list3 = listEmptyList;
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                            it2 = list3.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(((CachedSuggestion) it2.next()).getIdentifier());
                            }
                            vPDNewToMobile.latestBuiltIds = CollectionsKt.toSet(arrayList);
                            list = vPDNewToMobile.shownSuggestions;
                            if (r22.eLbhX59K()) {
                                vPDNewToMobile.shownFromCache = false;
                                vPDNewToMobile.sjlceay(listEmptyList);
                                JSONObject jSONObject2 = new JSONObject();
                                vPDNewToMobile2 = vPDNewToMobile;
                                if (StringsKt.contains$default((CharSequence) r22.eszJ2B0a(), (CharSequence) "UNFAVOURITE", false, 2, (Object) null)) {
                                    str4 = "unfav";
                                } else {
                                    str4 = "fav";
                                }
                                JSONObject jSONObjectPut119 = jSONObject2.put("action", str4).put("mode", "on_screen");
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut119, "put(...)");
                                r22 = "put(...)";
                                obj5 = obj4;
                                VPDNewToMobile vPDNewToMobile7 = vPDNewToMobile2;
                                obj4 = iDClkQ1;
                                r110 = coroutine_suspended;
                                coroutine_suspended = j18;
                                lfkSI(vPDNewToMobile7, "fav_refresh", jSONObjectPut119, Boxing.boxLong(jEszJ2B0a), Boxing.boxInt(listEmptyList.size()), false, 16, null);
                                vPDNewToMobile = vPDNewToMobile7;
                            } else {
                                r110 = coroutine_suspended;
                                r22 = "put(...)";
                                obj5 = obj4;
                                obj4 = iDClkQ1;
                                coroutine_suspended = j18;
                                if (list != null) {
                                    if (vPDNewToMobile.shownFromCache) {
                                        vPDNewToMobile.ywA25jds(list, listEmptyList, jEszJ2B0a);
                                        r22 = r22;
                                        vPDNewToMobile = vPDNewToMobile;
                                        coroutine_suspended = coroutine_suspended;
                                        obj4 = obj4;
                                        r110 = r110;
                                        obj5 = obj5;
                                    }
                                    hicDZW2.L$0 = vPDNewToMobile;
                                    hicDZW2.L$1 = obj4;
                                    hicDZW2.L$2 = null;
                                    hicDZW2.L$3 = null;
                                    hicDZW2.L$4 = null;
                                    hicDZW2.J$0 = coroutine_suspended;
                                    hicDZW2.J$1 = j12;
                                    hicDZW2.label = 2;
                                    j13 = j12;
                                    r23 = coroutine_suspended;
                                    r24 = vPDNewToMobile;
                                    r25 = r110;
                                    if (r24.mam7B(r23, listEmptyList, jEszJ2B0a, obj5, hicDZW2) == r25) {
                                        return r25;
                                    }
                                    r15 = obj4;
                                    if (r15 != 0) {
                                        IDClkQ0.MY3jR.eszJ2B0a(r15, null, 1, null);
                                    }
                                    return Unit.INSTANCE;
                                }
                                vPDNewToMobile.sjlceay(listEmptyList);
                                r22 = r22;
                                vPDNewToMobile = vPDNewToMobile;
                                coroutine_suspended = coroutine_suspended;
                                obj4 = obj4;
                                r110 = r110;
                                obj5 = obj5;
                            }
                            hicDZW2.L$0 = vPDNewToMobile;
                            hicDZW2.L$1 = obj4;
                            hicDZW2.L$2 = null;
                            hicDZW2.L$3 = null;
                            hicDZW2.L$4 = null;
                            hicDZW2.J$0 = coroutine_suspended;
                            hicDZW2.J$1 = j12;
                            hicDZW2.label = 2;
                            j13 = j12;
                            r23 = coroutine_suspended;
                            r24 = vPDNewToMobile;
                            r25 = r110;
                            if (r24.mam7B(r23, listEmptyList, jEszJ2B0a, obj5, hicDZW2) == r25) {
                                return r25;
                            }
                            r15 = obj4;
                            if (r15 != 0) {
                                IDClkQ0.MY3jR.eszJ2B0a(r15, null, 1, null);
                            }
                            return Unit.INSTANCE;
                            if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                            }
                            if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR14 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                long jEszJ2B0a15 = r14.perfContext.eszJ2B0a(r13);
                                l10 = r14.shownCacheAgeSeconds;
                                if (l10 != null) {
                                    str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                } else {
                                    str2 = "";
                                }
                                mY3jR14.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a15 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                JSONObject jSONObjectPut1110 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                if (r14.shownSuggestions == null) {
                                    str3 = "first_load";
                                } else {
                                    str3 = "background";
                                }
                                JSONObject jSONObjectPut1111 = jSONObjectPut1110.put("phase", str3);
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut1111, r12);
                                lfkSI(r14, "refresh_cancelled", jSONObjectPut1111, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                            }
                            throw e;
                            r13 = j14;
                            r12 = r21;
                            r14 = r20;
                            r11 = r19;
                            r111 = obj3;
                            if (YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                r14.o8XBpFs("build: superseded gen=" + r11 + " by a newer request (chat sync / favourite)");
                            }
                            if (!YcaGN.rjljd6i(CuakH3s9.eszJ2B0a(r14))) {
                                com.paytm.android.pd.tomobilenew.repo.MY3jR mY3jR15 = com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a;
                                long jEszJ2B0a16 = r14.perfContext.eszJ2B0a(r13);
                                l10 = r14.shownCacheAgeSeconds;
                                if (l10 != null) {
                                    str2 = " (saved " + com.paytm.android.pd.tomobilenew.repo.JQAVH.eszJ2B0a(l10.longValue()) + " ago)";
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                } else {
                                    str2 = "";
                                }
                                mY3jR15.eszJ2B0a("build: CANCELLED gen=" + r11 + " after " + jEszJ2B0a16 + "ms, screen closed; file not updated, next visit shows the older grid" + str2);
                                JSONObject jSONObjectPut1112 = new JSONObject().put("elapsedMs", r14.perfContext.eszJ2B0a(r13));
                                if (r14.shownSuggestions == null) {
                                    str3 = "first_load";
                                } else {
                                    str3 = "background";
                                }
                                JSONObject jSONObjectPut1113 = jSONObjectPut1112.put("phase", str3);
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut1113, r12);
                                lfkSI(r14, "refresh_cancelled", jSONObjectPut1113, Boxing.boxLong(r14.perfContext.eszJ2B0a(r13)), null, false, 24, null);
                            }
                            throw e;
                        } catch (CancellationException e28) {
                            e = e28;
                            r12 = "put(...)";
                            r14 = this;
                            r111 = iDClkQ0ZDWsfFRp;
                            r11 = j20;
                            r13 = jOsx7Pl0E;
                        }
                    } catch (CancellationException e29) {
                        e = e29;
                        j20 = j19;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    r10 = iDClkQ0ZDWsfFRp;
                }
            }
        } catch (Throwable th12) {
            th = th12;
        }
        if (r10 != 0) {
            IDClkQ0.MY3jR.eszJ2B0a(r10, null, 1, null);
        }
        throw th;
    }

    public final PGzD6265.MY3jR mVdmkF(CachedSuggestion cachedSuggestion, boolean z10) {
        return new PGzD6265.MY3jR(cachedSuggestion.getIdentifier(), cachedSuggestion.getRuleID(), cachedSuggestion.getExperimentID(), cachedSuggestion.getCustomType(), com.paytm.android.pd.tomobile.W7Cnq5.nyeBEo(cachedSuggestion.getDisplayName()), cachedSuggestion.getImageURL(), cachedSuggestion.isFavorite(), z10 && !cachedSuggestion.isFavorite() && cachedSuggestion.isLastMessageIncomingPayment(), cachedSuggestion.getDeeplink(), cachedSuggestion.getCombinedRuleIds(), mbqfW(cachedSuggestion.getRemType(), cachedSuggestion.getReminderType()));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object mam7B(long j10, List list, long j11, String str, Continuation continuation) throws JSONException {
        O5Z56VT6 o5z56vt6;
        long j12;
        long j13;
        List list2;
        VPDNewToMobile vPDNewToMobile;
        String str2;
        long j14;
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
        O5Z56VT6 o5z56vt7 = o5z56vt6;
        Object obj = o5z56vt7.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = o5z56vt7.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.configStore.fk0tr().isCacheDisabled()) {
                return Unit.INSTANCE;
            }
            long jOsx7Pl0E = this.perfContext.osx7Pl0E();
            com.paytm.android.pd.tomobilenew.repo.N1vNRFSd n1vNRFSd = this.suggestionCacheRepo;
            String strAJzbOa5L = aJzbOa5L();
            SuggestionExperiment suggestionExperiment = this.applicableSuggestionExperiment;
            boolean zRjljd6i = this.utility.rjljd6i();
            o5z56vt7.L$0 = this;
            o5z56vt7.L$1 = list;
            o5z56vt7.L$2 = str;
            o5z56vt7.J$0 = j10;
            j12 = j11;
            o5z56vt7.J$1 = j12;
            o5z56vt7.J$2 = jOsx7Pl0E;
            o5z56vt7.label = 1;
            Object objEszJ2B0a = n1vNRFSd.eszJ2B0a(strAJzbOa5L, suggestionExperiment, zRjljd6i, j10, list, o5z56vt7);
            if (objEszJ2B0a == coroutine_suspended) {
                return coroutine_suspended;
            }
            j13 = j10;
            list2 = list;
            vPDNewToMobile = this;
            str2 = str;
            obj = objEszJ2B0a;
            j14 = jOsx7Pl0E;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j14 = o5z56vt7.J$2;
            long j15 = o5z56vt7.J$1;
            j13 = o5z56vt7.J$0;
            str2 = (String) o5z56vt7.L$2;
            list2 = (List) o5z56vt7.L$1;
            vPDNewToMobile = (VPDNewToMobile) o5z56vt7.L$0;
            ResultKt.throwOnFailure(obj);
            j12 = j15;
        }
        String str3 = (String) obj;
        if (Intrinsics.areEqual(str3, "saved")) {
            vPDNewToMobile.suggestionCacheHawkEye.eszJ2B0a("saved gen=" + j13 + " items=" + list2.size() + " buildMs=" + j12 + " via=" + str2);
        }
        JSONObject jSONObjectPut = new JSONObject().put("result", str3);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        vPDNewToMobile.rFPiQv6("cache_saved", jSONObjectPut, Boxing.boxLong(vPDNewToMobile.perfContext.eszJ2B0a(j14)), Boxing.boxInt(list2.size()), !Intrinsics.areEqual(str3, "write_error"));
        return Unit.INSTANCE;
    }

    public final PGzD6265.AAnYcst mbqfW(Integer remType, Integer reminderType) {
        if (remType != null && remType.intValue() == 2) {
            return PGzD6265.AAnYcst.ANALYTICS;
        }
        if (remType != null && remType.intValue() == 1 && reminderType != null && reminderType.intValue() == 1) {
            return PGzD6265.AAnYcst.SUGGESTED_REMINDER;
        }
        return (remType != null && remType.intValue() == 1 && reminderType != null && reminderType.intValue() == 1) ? PGzD6265.AAnYcst.OPTED_REMINDER : PGzD6265.AAnYcst.NOT_A_REMINDER;
    }

    public final HashMap mnnFu() {
        return (HashMap) this.renderingAttributes.getValue();
    }

    public final void mpAwBV() {
        VPDBaseViewModel.mdZSo(this, null, new VVpVRy(null), 1, null);
    }

    public final boolean mtvoSHYx() {
        return ((r4.W7Cnq5.AAnYcst) this.contactState.getValue()).dUI84();
    }

    public final void nMgzJAb(boolean blocked) {
        Object value;
        ItX6BnZf itX6BnZf = this.contactState;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, r4.W7Cnq5.AAnYcst.aXYSYCVY((r4.W7Cnq5.AAnYcst) value, false, null, false, this.configStore.qCP0O(), blocked, 6, null)));
        if (this.isContactImpressionFired) {
            return;
        }
        this.isContactImpressionFired = true;
        this.analytics.ivfTYNl(new G3.XbU7b(this.fields.eszJ2B0a().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_CONTACT_ACCESS_IMPRESSION.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(this.fields.eszJ2B0a().getTabIndex()), p524r4.XbU7b.Companion.eszJ2B0a(blocked).getValue(), null, null, null, null, null, null, null, 4064, null));
    }

    public final void nuVNgEgU(int count) throws JSONException {
        String str = this.gridShownSource;
        if (str == null || this.isGridShownLogged) {
            return;
        }
        this.isGridShownLogged = true;
        JSONObject jSONObjectPut = new JSONObject().put("source", str);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        VX4rr vX4rr = this.perfContext;
        lfkSI(this, "grid_shown", jSONObjectPut, Long.valueOf(vX4rr.eszJ2B0a(vX4rr.ivfTYNl())), Integer.valueOf(count), false, 16, null);
    }

    public final void o8XBpFs(String message) {
        if (xtQACAHT()) {
            com.paytm.android.pd.tomobilenew.repo.MY3jR.eszJ2B0a.eszJ2B0a(message);
        }
    }

    public final void pOWyalWZ(int index, PGzD6265.MY3jR item) {
        Intrinsics.checkNotNullParameter(item, "item");
        JSONObject jSONObjectPut = new JSONObject().put("source", this.shownFromCache ? p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE : "fresh").put("rank", index + 1);
        Set set = this.latestBuiltIds;
        if (set != null) {
            jSONObjectPut.put("inFresh", set.contains(item.getId()));
        }
        Intrinsics.checkNotNull(jSONObjectPut);
        lfkSI(this, "tile_tap", jSONObjectPut, null, null, false, 28, null);
    }

    public final void rFPiQv6(String label1, JSONObject detail, Long durationMs, Integer count, boolean sampled) {
        if (xtQACAHT() && this.perfContext.eLbhX59K()) {
            if (!sampled || this.perfContext.zDWsfFRp()) {
                G3.MY3jR mY3jR = this.analytics;
                String pulseCategory = this.fields.eszJ2B0a().getPulseCategory();
                String screenName = G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName();
                String value = G3.LNd998w.TO_MOBILE_SUGGESTION_CACHE.getValue();
                SuggestionExperiment suggestionExperiment = this.applicableSuggestionExperiment;
                String experimentID = suggestionExperiment != null ? suggestionExperiment.getExperimentID() : null;
                String str = this.currentPerfTrigger;
                String string = detail.toString();
                String string2 = durationMs != null ? durationMs.toString() : null;
                VX4rr vX4rr = this.perfContext;
                mY3jR.ivfTYNl(new G3.XbU7b(pulseCategory, value, screenName, label1, experimentID, null, str, null, string, string2, String.valueOf(vX4rr.eszJ2B0a(vX4rr.ivfTYNl())), count != null ? count.toString() : null, Constants.ACTION_NB_PREVIOUS_BTN_CLICKED, null));
            }
        }
    }

    public final void rJf1uA1G(boolean z10) {
        this.doNotShowSuggestedFavouritesSheet = z10;
    }

    public final void rjEcYLh(MPCChatChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        VPDBaseViewModel.mdZSo(this, null, new NUIvmoc(channel, null), 1, null);
    }

    public final void roOlr(boolean justBlocked) {
        if (justBlocked) {
            nMgzJAb(true);
        }
    }

    public final void sjlceay(List items) throws JSONException {
        Object value;
        if (this.shownSuggestions == null) {
            this.gridShownSource = items.isEmpty() ? DataTraceBuffer.STATUS_EMPTY : this.shownFromCache ? p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE : "fresh";
        }
        this.shownSuggestions = items;
        boolean zAreEqual = Intrinsics.areEqual(this.configStore.sxIF4R1().getEnabled(), Boolean.TRUE);
        List listTake = CollectionsKt.take(items, RangesKt.coerceAtLeast(this.suggestionSFLimit, 0));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        Iterator it2 = listTake.iterator();
        while (it2.hasNext()) {
            arrayList.add(mVdmkF((CachedSuggestion) it2.next(), zAreEqual));
        }
        ComposeList composeListAXYSYCVY = com.paytm.android.pd.tobank.states.AAnYcst.aXYSYCVY(arrayList);
        com.paytm.android.pd.tomobile.GU39Hcg gU39Hcg = com.paytm.android.pd.tomobile.GU39Hcg.eszJ2B0a;
        HashMap mapMnnFu = mnnFu();
        mapMnnFu.put("data", "suggestions");
        mapMnnFu.put("hasItems", String.valueOf(!composeListAXYSYCVY.isEmpty()));
        gU39Hcg.yxejkub(mapMnnFu);
        ItX6BnZf itX6BnZf = this.suggestionState;
        do {
            value = itX6BnZf.getValue();
        } while (!itX6BnZf.compareAndSet(value, PGzD6265.RFQ3AA8.aXYSYCVY((PGzD6265.RFQ3AA8) value, false, 0, composeListAXYSYCVY, 2, null)));
        if (composeListAXYSYCVY.isEmpty()) {
            nuVNgEgU(0);
        }
        if (!this.isGridImpressionFired) {
            this.isGridImpressionFired = true;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<T> it3 = composeListAXYSYCVY.iterator();
            while (it3.hasNext()) {
                String ruleId = ((PGzD6265.MY3jR) it3.next()).getRuleId();
                if (linkedHashMap.containsKey(ruleId)) {
                    Integer num = (Integer) linkedHashMap.get(ruleId);
                    linkedHashMap.put(ruleId, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                } else {
                    linkedHashMap.put(ruleId, 1);
                }
            }
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                jSONObject.put((String) entry.getKey(), ((Number) entry.getValue()).intValue());
            }
            this.analytics.ivfTYNl(new G3.XbU7b(this.fields.eszJ2B0a().getPulseCategory(), G3.LNd998w.TO_MOBILE_REVAMP_GRID_IMPRESSION.getValue(), G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName(), String.valueOf(composeListAXYSYCVY.size()), jSONObject.toString(), null, null, null, null, null, null, null, 4064, null));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : composeListAXYSYCVY) {
            if (((PGzD6265.MY3jR) obj).getSuggestionType() == PGzD6265.AAnYcst.ANALYTICS) {
                arrayList2.add(obj);
            }
        }
        ytuWpJ(arrayList2);
    }

    public final G3.XbU7b smw6jwGK(ZnYtB8l znYtB8l) {
        String pulseCategory = this.fields.eszJ2B0a().getPulseCategory();
        String screenName = G3.N1vNRFSd.TO_MOBILE_REVAMP.getScreenName();
        String value = G3.LNd998w.TO_MOBILE_SUGGESTION_LOAD_PERF.getValue();
        String strZDWsfFRp = znYtB8l.zDWsfFRp();
        String strELbhX59K = znYtB8l.eLbhX59K();
        String strOsx7Pl0E = znYtB8l.osx7Pl0E();
        String strDUI84 = znYtB8l.dUI84();
        if (strDUI84 == null) {
            strDUI84 = this.currentPerfTrigger;
        }
        String str = strDUI84;
        String strOZ7qYn = znYtB8l.oZ7qYn();
        String strIvfTYNl = znYtB8l.ivfTYNl();
        Long lAXYSYCVY = znYtB8l.aXYSYCVY();
        String string = lAXYSYCVY != null ? lAXYSYCVY.toString() : null;
        VX4rr vX4rr = this.perfContext;
        String strValueOf = String.valueOf(vX4rr.eszJ2B0a(vX4rr.ivfTYNl()));
        Long lEszJ2B0a = znYtB8l.eszJ2B0a();
        return new G3.XbU7b(pulseCategory, value, screenName, strZDWsfFRp, strELbhX59K, strOsx7Pl0E, str, strOZ7qYn, strIvfTYNl, string, strValueOf, lEszJ2B0a != null ? lEszJ2B0a.toString() : null);
    }

    public final void wbdsoq(List suggestionsList) {
        Intrinsics.checkNotNullParameter(suggestionsList, "suggestionsList");
        VPDBaseViewModel.mdZSo(this, null, new Gyx10a(suggestionsList, null), 1, null);
    }

    public final void xh7Miikf() {
        VPDBaseViewModel.mdZSo(this, null, new U080F(null), 1, null);
    }

    public final boolean xtQACAHT() {
        return ((Boolean) this.isSuggestionCacheEnabled.getValue()).booleanValue();
    }

    public final void yFlnvGrD() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(this), null, null, new VI3TfJlk(null), 3, null);
    }

    public final void ygu2r() {
        if (this.utility.rjljd6i()) {
            return;
        }
        wsnPLH(this.ioDispatcher, new Bv3FS(null));
    }

    public final void ytuWpJ(List list) {
        VPDBaseViewModel.mdZSo(this, null, new SFMiYa(list, this, null), 1, null);
    }

    public final void ywA25jds(List shown, List built, long buildMs) throws JSONException {
        int i10;
        int i11 = 0;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.suggestionSFLimit, 0);
        List listTake = CollectionsKt.take(shown, iCoerceAtLeast);
        List<CachedSuggestion> listTake2 = CollectionsKt.take(built, iCoerceAtLeast);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listTake2, 10)), 16));
        for (Object obj : listTake2) {
            linkedHashMap.put(((CachedSuggestion) obj).getIdentifier(), obj);
        }
        List list = listTake;
        ArrayList<CachedSuggestion> arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (linkedHashMap.containsKey(((CachedSuggestion) obj2).getIdentifier())) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((CachedSuggestion) it2.next()).getIdentifier());
        }
        if ((listTake2 instanceof Collection) && listTake2.isEmpty()) {
            i10 = 0;
        } else {
            i10 = 0;
            for (CachedSuggestion cachedSuggestion : listTake2) {
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (Intrinsics.areEqual(((CachedSuggestion) it3.next()).getIdentifier(), cachedSuggestion.getIdentifier())) {
                            }
                        }
                    }
                }
                i10++;
                if (i10 < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        JSONObject jSONObjectPut = new JSONObject().put("same", arrayList.size()).put(CJRConstants.TAB_ADDED, i10).put(Ac.RFQ3AA8.GTM_KEY_PDP_OFFER_REMOVED, listTake.size() - arrayList.size());
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake2, 10));
        Iterator it4 = listTake2.iterator();
        while (it4.hasNext()) {
            arrayList3.add(((CachedSuggestion) it4.next()).getIdentifier());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList3) {
            if (arrayList2.contains((String) obj3)) {
                arrayList4.add(obj3);
            }
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("orderChanged", !Intrinsics.areEqual(arrayList2, arrayList4));
        if (!arrayList.isEmpty()) {
            for (CachedSuggestion cachedSuggestion2 : arrayList) {
                if (cachedSuggestion2.isFavorite() != ((CachedSuggestion) MapsKt.getValue(linkedHashMap, cachedSuggestion2.getIdentifier())).isFavorite() && (i11 = i11 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("favChanged", i11);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
        rFPiQv6("cache_diff", jSONObjectPut3, Long.valueOf(buildMs), Integer.valueOf(i10), true);
    }

    /* JADX INFO: renamed from: zqwV0, reason: from getter */
    public final boolean getDoNotShowSuggestedFavouritesSheet() {
        return this.doNotShowSuggestedFavouritesSheet;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg {
        public final boolean aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;

        public GU39Hcg(String source, boolean z10, boolean z11) {
            Intrinsics.checkNotNullParameter(source, "source");
            this.eszJ2B0a = source;
            this.aXYSYCVY = z10;
            this.eLbhX59K = z11;
        }

        public final boolean aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final boolean eLbhX59K() {
            return this.aXYSYCVY;
        }

        public final String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public /* synthetic */ GU39Hcg(String str, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11);
        }
    }
}
