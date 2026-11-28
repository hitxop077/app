package net.one97.storefront.client.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.RNKsLmd;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.lang.ref.WeakReference;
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
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFInitEventModel;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.client.internal.jankstats.JankStatsManager;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.HighOperationClassModelV2;
import net.one97.storefront.modal.SFCacheItem;
import net.one97.storefront.modal.SFRecentCacheItem;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.network.Resource;
import net.one97.storefront.network.SFDataCallbackListener;
import net.one97.storefront.network.Status;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.LevelUpUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFPerfEntrymodel;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.UrlUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.util.DebugToastUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import net.one97.storefront.widgets.callback.PerfCustomizationListener;
import net.one97.storefront.widgets.component.model.TooltipViewAddressModel;
import net.one97.storefront.widgets.component.tooltip.ITooltipDataProvider;
import net.one97.storefront.widgets.component.tooltip.ITooltipManager;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\b\b\u0001\u0018\u0000 ¿\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002¿\u0002B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJO\u0010'\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001f2\"\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0!j\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f`\"2\b\u0010$\u001a\u0004\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b-\u0010.J%\u00102\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u00172\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001200H\u0002¢\u0006\u0004\b2\u00103J9\u00108\u001a\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u0002070!j\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u000207`\"2\f\u00106\u001a\b\u0012\u0004\u0012\u00020504H\u0002¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u00020\u00122\b\u0010:\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b;\u0010<J-\u0010A\u001a\u00020\u00122\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u00172\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001200H\u0002¢\u0006\u0004\bA\u0010BJ7\u0010F\u001a\u00020\u00122\n\u0010D\u001a\u0006\u0012\u0002\b\u00030C2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020E042\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001200H\u0003¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u0012H\u0002¢\u0006\u0004\bH\u0010\u0014J+\u0010N\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010\u001f2\b\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ;\u0010S\u001a\u00020\u00122\n\u0010P\u001a\u0006\u0012\u0002\b\u00030C2\u0006\u0010K\u001a\u00020J2\f\u0010R\u001a\b\u0012\u0004\u0012\u0002050Q2\b\u0010M\u001a\u0004\u0018\u00010LH\u0002¢\u0006\u0004\bS\u0010TJ!\u0010V\u001a\u00020\r2\u0006\u0010U\u001a\u0002052\b\u0010?\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\r2\u0006\u0010X\u001a\u00020\u0017H\u0002¢\u0006\u0004\bY\u0010ZJ+\u0010]\u001a\u00020\r2\b\u0010I\u001a\u0004\u0018\u00010\u001f2\b\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010\\\u001a\u00020[H\u0002¢\u0006\u0004\b]\u0010^J3\u0010_\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b_\u0010`J+\u0010_\u001a\u00020\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b_\u0010aJO\u0010b\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001f2\"\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0!j\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f`\"2\b\u0010$\u001a\u0004\u0018\u00010\t2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\bb\u0010(J=\u0010c\u001a\u00020\u00122\"\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0!j\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f`\"2\b\u0010$\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bc\u0010dJO\u0010h\u001a\u00020\u00122\"\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f0!j\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u001f`\"2\b\u0010e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010g\u001a\u00020f2\b\u0010$\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\bh\u0010iJ\u0017\u0010k\u001a\u00020\u00122\u0006\u0010j\u001a\u00020\rH\u0016¢\u0006\u0004\bk\u0010lJ'\u0010r\u001a\u00020\u00122\u0016\u0010o\u001a\u0012\u0012\u0004\u0012\u0002050mj\b\u0012\u0004\u0012\u000205`nH\u0000¢\u0006\u0004\bp\u0010qJ\u001f\u0010u\u001a\u00020\u00012\u0006\u0010s\u001a\u00020)2\u0006\u0010t\u001a\u00020\rH\u0016¢\u0006\u0004\bu\u0010vJ\u001f\u0010x\u001a\u00020\u00122\u0006\u0010s\u001a\u00020)2\u0006\u0010w\u001a\u00020\rH\u0016¢\u0006\u0004\bx\u0010yJ\u0011\u0010z\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\bz\u0010{J\u0011\u0010|\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b|\u0010}J\u001c\u0010\u0080\u0001\u001a\u00020\r2\b\u0010\u007f\u001a\u0004\u0018\u00010~H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001d\u0010\u0083\u0001\u001a\u00020\u00122\t\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0014\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001b\u0010\u0088\u0001\u001a\u00020\u00012\u0007\u0010\u0087\u0001\u001a\u00020=H\u0017¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0011\u0010\u008a\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u008a\u0001\u0010\u0014J\u0011\u0010\u008b\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u008b\u0001\u0010\u0014J\u0011\u0010\u008c\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u008c\u0001\u0010\u0014J?\u0010\u0094\u0001\u001a\u00020\u00122\u000b\b\u0002\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00172\f\b\u0002\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00012\b\u0010\u0091\u0001\u001a\u00030\u0090\u00012\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001b\u0010\u0097\u0001\u001a\u00020\u00122\u0007\u0010\u0095\u0001\u001a\u00020\u001fH\u0000¢\u0006\u0006\b\u0096\u0001\u0010\u0084\u0001J\u001c\u0010\u0098\u0001\u001a\u00020\r2\b\u0010e\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J1\u0010\u009d\u0001\u001a\u00020\u00122\u0007\u0010\u009a\u0001\u001a\u00020\u001f2\u0014\u0010\u009c\u0001\u001a\u000f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00120\u009b\u0001H\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J&\u0010\u009f\u0001\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010\u001f2\b\u0010?\u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0016\u0010£\u0001\u001a\u00030¢\u0001*\u00030¡\u0001¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u001f\u0010¦\u0001\u001a\u00020\r2\r\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f04¢\u0006\u0006\b¦\u0001\u0010§\u0001J&\u0010¨\u0001\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010\u001f2\b\u0010?\u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0006\b¨\u0001\u0010 \u0001J\u0011\u0010©\u0001\u001a\u00020\u0012H\u0017¢\u0006\u0005\b©\u0001\u0010\u0014J\u0011\u0010ª\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\bª\u0001\u0010\u0014J(\u0010\u00ad\u0001\u001a\u00020\u00122\t\u0010«\u0001\u001a\u0004\u0018\u00010\u001f2\t\u0010¬\u0001\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0006\b\u00ad\u0001\u0010 \u0001J8\u0010³\u0001\u001a\u00020\u00122\u0007\u0010®\u0001\u001a\u00020=2\u0006\u0010U\u001a\u0002052\t\u0010¬\u0001\u001a\u0004\u0018\u00010\u001f2\b\u0010°\u0001\u001a\u00030¯\u0001H\u0000¢\u0006\u0006\b±\u0001\u0010²\u0001J\u001f\u0010µ\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030´\u00010400H\u0016¢\u0006\u0006\bµ\u0001\u0010¶\u0001J0\u0010·\u0001\u001a \u0012\u0004\u0012\u00020\u001f\u0012\u0005\u0012\u00030¯\u00010!j\u000f\u0012\u0004\u0012\u00020\u001f\u0012\u0005\u0012\u00030¯\u0001`\"H\u0016¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u0013\u0010º\u0001\u001a\u00030¹\u0001H\u0016¢\u0006\u0006\bº\u0001\u0010»\u0001J\u001b\u0010½\u0001\u001a\u00020\r2\u0007\u0010¼\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0019\u0010¿\u0001\u001a\u00020\u00122\u0006\u0010j\u001a\u00020\rH\u0016¢\u0006\u0005\b¿\u0001\u0010lJ\u001a\u0010Á\u0001\u001a\u00020\u00122\u0007\u0010À\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\bÁ\u0001\u0010lJ+\u0010Å\u0001\u001a\u0004\u0018\u00010\u00192\n\u0010Ã\u0001\u001a\u0005\u0018\u00010Â\u00012\t\u0010Ä\u0001\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0006\bÅ\u0001\u0010Æ\u0001J3\u0010Ç\u0001\u001a\u00020\u00122\n\u0010Ã\u0001\u001a\u0005\u0018\u00010Â\u00012\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\t\u0010Ä\u0001\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u001b\u0010Ê\u0001\u001a\u000b\u0012\u0005\u0012\u00030É\u0001\u0018\u00010QH\u0016¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J8\u0010Ï\u0001\u001a(\u0012\u0005\u0012\u00030¯\u0001\u0012\u0005\u0012\u00030Í\u0001\u0018\u00010Ì\u0001j\u0013\u0012\u0005\u0012\u00030¯\u0001\u0012\u0005\u0012\u00030Í\u0001\u0018\u0001`Î\u0001H\u0016¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u001b\u0010Ó\u0001\u001a\u00020\u00122\u0007\u0010Ñ\u0001\u001a\u00020\u001fH\u0000¢\u0006\u0006\bÒ\u0001\u0010\u0084\u0001J\u0012\u0010Ô\u0001\u001a\u00020\u001fH\u0016¢\u0006\u0006\bÔ\u0001\u0010\u0086\u0001J\u0015\u0010Ö\u0001\u001a\u0005\u0018\u00010Õ\u0001H\u0016¢\u0006\u0006\bÖ\u0001\u0010×\u0001J\u0015\u0010Û\u0001\u001a\u0005\u0018\u00010Ø\u0001H\u0000¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u0014\u0010Ü\u0001\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0006\bÜ\u0001\u0010\u0086\u0001J\u0018\u0010Þ\u0001\u001a\u00020\u00122\u0007\u0010Ý\u0001\u001a\u00020\r¢\u0006\u0005\bÞ\u0001\u0010lJ&\u0010â\u0001\u001a\u00020\r2\b\u0010ß\u0001\u001a\u00030¢\u00012\b\u0010K\u001a\u0004\u0018\u00010LH\u0000¢\u0006\u0006\bà\u0001\u0010á\u0001J\u0011\u0010ã\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\bã\u0001\u0010\u0016J&\u0010ä\u0001\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010\u001f2\b\u0010?\u001a\u0004\u0018\u00010\u001fH\u0017¢\u0006\u0006\bä\u0001\u0010 \u0001J\u0011\u0010å\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\bå\u0001\u0010\u0014J\u0011\u0010æ\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\bæ\u0001\u0010\u0016J\u0011\u0010ç\u0001\u001a\u00020\rH\u0016¢\u0006\u0005\bç\u0001\u0010\u0016R\u001d\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\b\u0010è\u0001\u001a\u0006\bé\u0001\u0010ê\u0001R\u001d\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\n\u0010ë\u0001\u001a\u0006\bì\u0001\u0010í\u0001R\u0019\u0010î\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0019\u0010ð\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010ï\u0001RE\u0010ñ\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u0002070!j\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u000207`\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bñ\u0001\u0010ò\u0001\u001a\u0006\bó\u0001\u0010¸\u0001\"\u0006\bô\u0001\u0010õ\u0001R\u001b\u0010ö\u0001\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R0\u0010®\u0001\u001a\t\u0012\u0004\u0012\u00020=0ø\u00018\u0000@\u0000X\u0080.¢\u0006\u0018\n\u0006\b®\u0001\u0010ù\u0001\u001a\u0006\bú\u0001\u0010û\u0001\"\u0006\bü\u0001\u0010ý\u0001R5\u0010ÿ\u0001\u001a\u0004\u0018\u00010\u00172\t\u0010þ\u0001\u001a\u0004\u0018\u00010\u00178\u0000@@X\u0080\u000e¢\u0006\u0017\n\u0006\bÿ\u0001\u0010\u0080\u0002\u001a\u0005\b\u0081\u0002\u0010}\"\u0006\b\u0082\u0002\u0010\u0083\u0002R4\u0010\u0084\u0002\u001a\u0004\u0018\u00010\u00192\t\u0010þ\u0001\u001a\u0004\u0018\u00010\u00198\u0000@@X\u0080\u000e¢\u0006\u0016\n\u0006\b\u0084\u0002\u0010\u0085\u0002\u001a\u0005\b\u0086\u0002\u0010{\"\u0005\b\u0087\u0002\u0010<R\u001a\u0010\u0089\u0002\u001a\u00030\u0088\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R3\u0010\u008d\u0002\u001a\u001c\u0012\u0017\u0012\u0015\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0012000\u008c\u00020\u008b\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0002\u0010\u008e\u0002R(\u0010*\u001a\u0004\u0018\u00010)8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b*\u0010\u008f\u0002\u001a\u0006\b\u0090\u0002\u0010\u0091\u0002\"\u0005\b\u0092\u0002\u0010,R'\u0010\u0093\u0002\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u0093\u0002\u0010ï\u0001\u001a\u0005\b\u0094\u0002\u0010\u0016\"\u0005\b\u0095\u0002\u0010lR'\u0010\u0096\u0002\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u0096\u0002\u0010ï\u0001\u001a\u0005\b\u0097\u0002\u0010\u0016\"\u0005\b\u0098\u0002\u0010lR\u0018\u0010\u009a\u0002\u001a\u00030\u0099\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009a\u0002\u0010\u009b\u0002R\u001c\u0010\u009d\u0002\u001a\u0005\u0018\u00010\u009c\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0002\u0010\u009e\u0002R!\u0010¤\u0002\u001a\u00030\u009f\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b \u0002\u0010¡\u0002\u001a\u0006\b¢\u0002\u0010£\u0002R\u001c\u0010¦\u0002\u001a\u0005\u0018\u00010¥\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0002\u0010§\u0002R\u0019\u0010¨\u0002\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0002\u0010÷\u0001R\u0019\u0010À\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010ï\u0001R\u0019\u0010Ý\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010ï\u0001R \u0010ª\u0002\u001a\u00030©\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bª\u0002\u0010«\u0002\u001a\u0006\b¬\u0002\u0010\u00ad\u0002R \u0010¯\u0002\u001a\u00030®\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¯\u0002\u0010°\u0002\u001a\u0006\b±\u0002\u0010²\u0002R \u0010´\u0002\u001a\u00030³\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b´\u0002\u0010µ\u0002\u001a\u0006\b¶\u0002\u0010·\u0002R#\u0010¹\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0¸\u00028\u0006¢\u0006\u0010\n\u0006\b¹\u0002\u0010º\u0002\u001a\u0006\b»\u0002\u0010¼\u0002R#\u0010½\u0002\u001a\t\u0012\u0004\u0012\u00020\u001f0¸\u00028\u0006¢\u0006\u0010\n\u0006\b½\u0002\u0010º\u0002\u001a\u0006\b¾\u0002\u0010¼\u0002¨\u0006À\u0002"}, d2 = {"Lnet/one97/storefront/client/internal/SFContainerImpl;", "Lnet/one97/storefront/client/SFContainer;", "Lnet/one97/storefront/client/internal/SFManagerLifeCycleListener;", "Lnet/one97/storefront/client/internal/SFFluxActions;", "Lnet/one97/storefront/client/internal/SFReminderFluxActions;", "Lnet/one97/storefront/widgets/callback/ISFContainerDataProvider;", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipDataProvider;", "Lnet/one97/storefront/client/SFContainerModel;", "sfInitiateModel", "Lkotlinx/coroutines/QLaNltKD;", "defaultCoroutineScope", "<init>", "(Lnet/one97/storefront/client/SFContainerModel;Lkotlinx/coroutines/QLaNltKD;)V", "", "isCacheResponse", "overideNetworkWithCache", "isRenderingAllowed", "(ZZ)Z", "", "logDetails", "()V", "isOverridingNetwork", "()Z", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "sanitizedModel", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "response", "Lnet/one97/storefront/network/RequestType;", "requestType", "dispatchCacheResponse", "(Lnet/one97/storefront/modal/SanitizedResponseModel;Lnet/one97/storefront/view/viewmodel/HomeResponse;Lnet/one97/storefront/network/RequestType;)V", "", "verticalUrl", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", SFAsyncDataSourceManager.DESTINATION_HEADER, "coroutineScope", "Lnet/one97/storefront/client/SFInitEventModel;", "sfInitEventModel", "getStoreFrontResponseFromQueryAddedUrl", "(Ljava/lang/String;Ljava/util/HashMap;Lkotlinx/coroutines/QLaNltKD;Lnet/one97/storefront/client/SFInitEventModel;)V", "Lnet/one97/storefront/client/SFDataObserver;", "dataObserver", "checkForAttachedObserver", "(Lnet/one97/storefront/client/SFDataObserver;)V", "scope", "(Lkotlinx/coroutines/QLaNltKD;)Lkotlinx/coroutines/QLaNltKD;", "sanitizeModel", "Lkotlin/Function0;", "function", "launchRendering", "(Lnet/one97/storefront/modal/SanitizedResponseModel;Lkotlin/jvm/functions/Function0;)V", "", "Lnet/one97/storefront/modal/sfcommon/View;", "rvWidgets", "Lnet/one97/storefront/utils/SFPerfEntrymodel;", "createSFPreInflateLayoutManagerMap", "(Ljava/util/List;)Ljava/util/HashMap;", "mainHomeResponse", "handleCTReminders", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;)V", "Lnet/one97/storefront/client/SFLifeCycleDataModel;", "lifeAwareModel", "data", "postRenderCallback", "renderUI", "(Lnet/one97/storefront/client/SFLifeCycleDataModel;Lnet/one97/storefront/modal/SanitizedResponseModel;Lkotlin/jvm/functions/Function0;)V", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "adapter", "", "renderAdapter", "(Lnet/one97/storefront/client/SFRVHybridAdapter;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "resetConfigState", SFConstants.PAGE_ID, "Lnet/one97/storefront/modal/HighOperationClassModelV2;", "dataModel", "Lnet/one97/storefront/modal/SFCacheItem;", "sfCacheItem", "handleItem", "(Ljava/lang/String;Lnet/one97/storefront/modal/HighOperationClassModelV2;Lnet/one97/storefront/modal/SFCacheItem;)V", "rv", "", "localReminderWidgets", "handleLocalRemindersForSecondaryConfig", "(Lnet/one97/storefront/client/SFRVHybridAdapter;Lnet/one97/storefront/modal/HighOperationClassModelV2;Ljava/util/List;Lnet/one97/storefront/modal/SFCacheItem;)V", SFConstants.VIEW, "isLocalRefreshNeeded", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;)Z", "sanitizeResponseModel", "isDataDirty", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)Z", "Lnet/one97/storefront/modal/SFRecentCacheItem;", "sfRecentCacheItem", "handleRecentCacheItem", "(Ljava/lang/String;Lnet/one97/storefront/modal/HighOperationClassModelV2;Lnet/one97/storefront/modal/SFRecentCacheItem;)Z", "getSanitizedResponse", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;ZZLkotlinx/coroutines/QLaNltKD;)V", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;ZLkotlinx/coroutines/QLaNltKD;)V", "getStoreFrontReponseFromUrl", "getStoreFrontReponse", "(Ljava/util/HashMap;Lkotlinx/coroutines/QLaNltKD;)V", Item.KEY_TAG, "Lnet/one97/storefront/utils/RecoUtils;", "recoUtils", "refreshStorefront", "(Ljava/util/HashMap;Ljava/lang/String;Lnet/one97/storefront/utils/RecoUtils;Lkotlinx/coroutines/QLaNltKD;)V", "enable", "enableRefreshableApi", "(Z)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "oldResponse", "copyViewsAndStateFromDifferAdapter$storefront_release", "(Ljava/util/ArrayList;)V", "copyViewsAndStateFromDifferAdapter", "verticalDataObserver", "withLifeCycle", "attachObserver", "(Lnet/one97/storefront/client/SFDataObserver;Z)Lnet/one97/storefront/client/SFContainer;", "resetSFManager", "deAttachObserver", "(Lnet/one97/storefront/client/SFDataObserver;Z)V", "getLastSFResponse", "()Lnet/one97/storefront/view/viewmodel/HomeResponse;", "getLastSanitizedResponse", "()Lnet/one97/storefront/modal/SanitizedResponseModel;", "Landroidx/fragment/app/FragmentActivity;", "hostActivity", "showRatingPopup", "(Landroidx/fragment/app/FragmentActivity;)Z", "storefrontUiType", "setForcedStorefrontUIType", "(Ljava/lang/String;)V", "getStorefrontUIType", "()Ljava/lang/String;", "sfLifeCycleDataModel", "setLifecycleComponents", "(Lnet/one97/storefront/client/SFLifeCycleDataModel;)Lnet/one97/storefront/client/SFContainer;", "clearSFManagerService", "onPause", "onResume", ScanNPayPaymentsConstants.BODY, "", AddMoneyConstants.THIRD_PARTY_ERROR, "Lnet/one97/storefront/network/Status;", "status", "constructResponse$storefront_release", "(Lnet/one97/storefront/modal/SanitizedResponseModel;Ljava/lang/Throwable;Lnet/one97/storefront/network/Status;Lnet/one97/storefront/network/RequestType;)V", "constructResponse", "msg", "logD$storefront_release", "logD", "refreshClientStorefront", "(Ljava/lang/String;)Z", "uniqueId", "Lkotlin/Function1;", "callback", "removeReminder", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "refreshSfLocalWidget", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "localRefreshPayload", "(Lnet/one97/storefront/modal/sfcommon/Item;)Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "list", "isStorefrontRefreshNeeded", "(Ljava/util/List;)Z", "refreshShortcutLocal", "resetSfWidgetState", "resetWalkthorugh", "viewTag", "itemTag", "refreshWidgetLocally", "lifecycleModel", "", "index", "updateViewStateAndReload$storefront_release", "(Lnet/one97/storefront/client/SFLifeCycleDataModel;Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;I)V", "updateViewStateAndReload", "Landroid/view/View;", "getPageObstructions", "()Lkotlin/jvm/functions/Function0;", "getBundledIconMap", "()Ljava/util/HashMap;", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "getTooltipManager", "()Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "sfContainerModel", "updateInitModel", "(Lnet/one97/storefront/client/SFContainerModel;)Z", "enableCache", "strictCacheModeEnabled", "strictCacheMode", "Landroid/content/Context;", "context", "sfUrl", "getStoreFrontCacheResponse", "(Landroid/content/Context;Ljava/lang/String;)Lnet/one97/storefront/view/viewmodel/HomeResponse;", "writeStoreFrontCacheResponse", "(Landroid/content/Context;Lnet/one97/storefront/view/viewmodel/HomeResponse;Ljava/lang/String;)V", "Lnet/one97/storefront/widgets/component/model/TooltipViewAddressModel;", "getPageWalkthroughList", "()Ljava/util/List;", "Ljava/util/LinkedHashMap;", "Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;", "Lkotlin/collections/LinkedHashMap;", "getSfWidgets", "()Ljava/util/LinkedHashMap;", "flavour", "setSFFlavour$storefront_release", "setSFFlavour", "getSFFlavour", "Lnet/one97/storefront/client/MetaDetails;", "getMetaDetails", "()Lnet/one97/storefront/client/MetaDetails;", "Lnet/one97/storefront/client/VRequestModel;", "getVerticalRequestModel$storefront_release", "()Lnet/one97/storefront/client/VRequestModel;", "getVerticalRequestModel", "getPageTooltipType", "isDirectRenderingEnabled", "setDirectRenderingEnabled", "localConfig", "handleEXTypeForConfig$storefront_release", "(Lnet/one97/storefront/modal/sfcommon/SFJsonObject;Lnet/one97/storefront/modal/SFCacheItem;)Z", "handleEXTypeForConfig", "isHomeExperimentEnabled", "refreshSfProgressWidgetLocal", "makeStorefrontApiCall", "isPaytmColorSupported", "isPaytmDarkEnabled", "Lnet/one97/storefront/client/SFContainerModel;", "getSfInitiateModel$storefront_release", "()Lnet/one97/storefront/client/SFContainerModel;", "Lkotlinx/coroutines/QLaNltKD;", "getDefaultCoroutineScope$storefront_release", "()Lkotlinx/coroutines/QLaNltKD;", "isLifecycycleModelAttached", "Z", "isSFPreInflateLayoutManagerMapCreated", "sfPreInflateLayoutManagerMap", "Ljava/util/HashMap;", "getSfPreInflateLayoutManagerMap", "setSfPreInflateLayoutManagerMap", "(Ljava/util/HashMap;)V", "storeFrontUiType", "Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "getLifecycleModel$storefront_release", "()Ljava/lang/ref/WeakReference;", "setLifecycleModel$storefront_release", "(Ljava/lang/ref/WeakReference;)V", "value", "previousSanitizeModel", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "getPreviousSanitizeModel$storefront_release", "setPreviousSanitizeModel$storefront_release", "(Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "previousHomeResponse", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "getPreviousHomeResponse$storefront_release", "setPreviousHomeResponse$storefront_release", "Lnet/one97/storefront/client/internal/SFLiveData;", "sfLiveData", "Lnet/one97/storefront/client/internal/SFLiveData;", "Landroidx/lifecycle/AfGFIA;", "Lkotlin/Pair;", "renderLiveData", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/storefront/client/SFDataObserver;", "getDataObserver$storefront_release", "()Lnet/one97/storefront/client/SFDataObserver;", "setDataObserver$storefront_release", "isAPIHitInProgress", "isAPIHitInProgress$storefront_release", "setAPIHitInProgress$storefront_release", "isRefreshableApiEnabled", "isRefreshableApiEnabled$storefront_release", "setRefreshableApiEnabled$storefront_release", "Lnet/one97/storefront/client/internal/SFFluxManager;", "fluxManager", "Lnet/one97/storefront/client/internal/SFFluxManager;", "Lnet/one97/storefront/client/internal/SFContainerCacheManager;", "sfContainerCacheMgr", "Lnet/one97/storefront/client/internal/SFContainerCacheManager;", "Lnet/one97/storefront/widgets/component/tooltip/SfTooltipManager;", "sfTooltipManager$delegate", "Lkotlin/Lazy;", "getSfTooltipManager", "()Lnet/one97/storefront/widgets/component/tooltip/SfTooltipManager;", "sfTooltipManager", "Lnet/one97/storefront/client/internal/jankstats/JankStatsManager;", "jankStatsManager", "Lnet/one97/storefront/client/internal/jankstats/JankStatsManager;", SFConstants.FLAVOUR_KEY, "Lnet/one97/storefront/client/internal/SFReminderHandler;", "reminderHandler", "Lnet/one97/storefront/client/internal/SFReminderHandler;", "getReminderHandler$storefront_release", "()Lnet/one97/storefront/client/internal/SFReminderHandler;", "Lnet/one97/storefront/client/internal/SFRecentCacheHandler;", "recentCacheHandler", "Lnet/one97/storefront/client/internal/SFRecentCacheHandler;", "getRecentCacheHandler$storefront_release", "()Lnet/one97/storefront/client/internal/SFRecentCacheHandler;", "Lnet/one97/storefront/client/internal/SFRefreshHandler;", "refreshHandler", "Lnet/one97/storefront/client/internal/SFRefreshHandler;", "getRefreshHandler$storefront_release", "()Lnet/one97/storefront/client/internal/SFRefreshHandler;", "", "REMINDER_FAMILY_WIDGET", "Ljava/util/Set;", "getREMINDER_FAMILY_WIDGET", "()Ljava/util/Set;", "REMINDER_FAMILY_SUBVIEW", "getREMINDER_FAMILY_SUBVIEW", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFContainerImpl implements SFContainer, SFManagerLifeCycleListener, SFFluxActions, SFReminderFluxActions, ISFContainerDataProvider, ITooltipDataProvider {
    public static final String MESSAGE_DATA_OBSERVER_ABSENT = "Have you attached an observer to Observe SF Response?";
    public static final String MESSAGE_EMPTY_WIDGETS = "Empty Storefront Response";
    public static final String MESSAGE_LIFECYCLE_NOT_ATTACHED = "WeakReference lifecycleModel was cleared!! cannot attach Observer";
    public static final String MESSAGE_LIFECYCLE_NOT_INIT = "AttachObserver after setting lifecycleModel or send param :withLifeCycle = false";
    public static final String MESSAGE_NULL_SF_RESPONSE_MODEL = "Null SF Response Provided";
    public static final String REFRESH_TAG = "refresh";
    private final Set<String> REMINDER_FAMILY_SUBVIEW;
    private final Set<String> REMINDER_FAMILY_WIDGET;
    private SFDataObserver dataObserver;
    private final QLaNltKD defaultCoroutineScope;
    private final SFFluxManager fluxManager;
    private boolean isAPIHitInProgress;
    private boolean isDirectRenderingEnabled;
    private boolean isLifecycycleModelAttached;
    private volatile boolean isRefreshableApiEnabled;
    private boolean isSFPreInflateLayoutManagerMapCreated;
    private JankStatsManager jankStatsManager;
    public WeakReference<SFLifeCycleDataModel> lifecycleModel;
    private HomeResponse previousHomeResponse;
    private SanitizedResponseModel previousSanitizeModel;
    private final SFRecentCacheHandler recentCacheHandler;
    private final SFRefreshHandler refreshHandler;
    private final SFReminderHandler reminderHandler;
    private AfGFIA renderLiveData;
    private SFContainerCacheManager sfContainerCacheMgr;
    private String sfFlavour;
    private final SFContainerModel sfInitiateModel;
    private SFLiveData sfLiveData;
    private HashMap<String, SFPerfEntrymodel> sfPreInflateLayoutManagerMap;

    /* JADX INFO: renamed from: sfTooltipManager$delegate, reason: from kotlin metadata */
    private final Lazy sfTooltipManager;
    private String storeFrontUiType;
    private boolean strictCacheModeEnabled;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<String> TAG$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.client.internal.Lx1jI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFContainerImpl.TAG_delegate$lambda$34();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R#\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\u00050\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lnet/one97/storefront/client/internal/SFContainerImpl$Companion;", "", "<init>", "()V", "MESSAGE_EMPTY_WIDGETS", "", "MESSAGE_LIFECYCLE_NOT_INIT", "MESSAGE_LIFECYCLE_NOT_ATTACHED", "MESSAGE_NULL_SF_RESPONSE_MODEL", "MESSAGE_DATA_OBSERVER_ABSENT", RkpDetection.RKP_TAG, "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "TAG$delegate", "Lkotlin/Lazy;", "REFRESH_TAG", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return (String) SFContainerImpl.TAG$delegate.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFContainerImpl$attachObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001a\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\f"}, d2 = {"net/one97/storefront/client/internal/SFContainerImpl$attachObserver$1", "Lnet/one97/storefront/client/SFDataObserver;", "onRenderComplete", "", "requestType", "Lnet/one97/storefront/network/RequestType;", "data", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "onSanitizationSuccess", "onSanitizationFailure", AddMoneyConstants.THIRD_PARTY_ERROR, "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass1 extends SFDataObserver {
        final /* synthetic */ SFDataObserver $verticalDataObserver;
        final /* synthetic */ SFContainerImpl this$0;

        public AnonymousClass1(SFDataObserver sFDataObserver, SFContainerImpl sFContainerImpl) {
            this.$verticalDataObserver = sFDataObserver;
            this.this$0 = sFContainerImpl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onSanitizationSuccess$lambda$0(RequestType requestType, SanitizedResponseModel sanitizedResponseModel, AnonymousClass1 anonymousClass1) {
            SFConstants.logMsg("rendering complete, going to call onRenderComplete " + requestType + " " + sanitizedResponseModel.getVerticalName());
            anonymousClass1.onRenderComplete(requestType, sanitizedResponseModel);
            return Unit.INSTANCE;
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            this.$verticalDataObserver.onRenderComplete(requestType, data);
            if (requestType == RequestType.REFRESH) {
                SFContainerImpl sFContainerImpl = this.this$0;
                sFContainerImpl.handleCTReminders(sFContainerImpl.getPreviousHomeResponse());
            }
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationFailure(RequestType requestType, Throwable error) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            this.$verticalDataObserver.onSanitizationFailure(requestType, error);
        }

        @Override // net.one97.storefront.client.SFDataObserver
        public void onSanitizationSuccess(final RequestType requestType, final SanitizedResponseModel data) {
            SFRVHybridAdapter<?> rvadapter;
            CustomAction customAction;
            PerfCustomizationListener perfCustomListener;
            SFRVHybridAdapter<?> rvadapter2;
            CustomAction customAction2;
            QLaNltKD defaultCoroutineScope;
            androidx.lifecycle.RkdvoZ lifecycleOwner;
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(data, "data");
            MetaDetails metaDetails = this.this$0.getMetaDetails();
            if (metaDetails != null) {
                metaDetails.setDarkModeEnabled(this.this$0.get$isDark());
            }
            this.$verticalDataObserver.onSanitizationSuccess(requestType, data);
            Objects.toString(Thread.currentThread());
            SFPreInflateLayoutManager preLayoutManager = null;
            if (requestType == RequestType.REFRESH && !data.getNonUIWidgets().isEmpty()) {
                SFContainerImpl sFContainerImpl = this.this$0;
                if (sFContainerImpl.lifecycleModel != null) {
                    SFLifeCycleDataModel sFLifeCycleDataModel = sFContainerImpl.getLifecycleModel$storefront_release().get();
                    defaultCoroutineScope = (sFLifeCycleDataModel == null || (lifecycleOwner = sFLifeCycleDataModel.getLifecycleOwner()) == null) ? null : androidx.lifecycle.IMpOqqn.eszJ2B0a(lifecycleOwner);
                } else {
                    defaultCoroutineScope = sFContainerImpl.getDefaultCoroutineScope();
                }
                QLaNltKD qLaNltKD = defaultCoroutineScope;
                if (qLaNltKD != null) {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, Q5YIo.aXYSYCVY(), null, new SFContainerImpl$attachObserver$1$onSanitizationSuccess$1(data, null), 2, null);
                }
            }
            if (!this.this$0.isSFPreInflateLayoutManagerMapCreated) {
                this.this$0.isSFPreInflateLayoutManagerMapCreated = true;
                SFContainerImpl sFContainerImpl2 = this.this$0;
                sFContainerImpl2.setSfPreInflateLayoutManagerMap(sFContainerImpl2.createSFPreInflateLayoutManagerMap(data.getRvWidgets()));
            }
            SFContainerImpl sFContainerImpl3 = this.this$0;
            if (sFContainerImpl3.lifecycleModel != null) {
                SFLifeCycleDataModel sFLifeCycleDataModel2 = sFContainerImpl3.getLifecycleModel$storefront_release().get();
                sFContainerImpl3.isLifecycycleModelAttached = ((sFLifeCycleDataModel2 == null || (rvadapter2 = sFLifeCycleDataModel2.getRvadapter()) == null || (customAction2 = rvadapter2.getCustomAction()) == null) ? null : customAction2.getPerfCustomListener()) != null;
            }
            if (this.this$0.isLifecycycleModelAttached) {
                SFLifeCycleDataModel sFLifeCycleDataModel3 = this.this$0.getLifecycleModel$storefront_release().get();
                if (sFLifeCycleDataModel3 != null && (rvadapter = sFLifeCycleDataModel3.getRvadapter()) != null && (customAction = rvadapter.getCustomAction()) != null && (perfCustomListener = customAction.getPerfCustomListener()) != null) {
                    preLayoutManager = perfCustomListener.getPerformanceManager();
                }
                if (preLayoutManager != null) {
                    preLayoutManager.setLayoutTypeQuantityMap(this.this$0.getSfPreInflateLayoutManagerMap());
                }
            }
            if (this.$verticalDataObserver.isAutoRenderEnabled()) {
                SFConstants.logMsg("Auto rendering enabled so rendering the UI for " + requestType + " " + data.getVerticalName());
                this.this$0.launchRendering(data, new Function0() { // from class: net.one97.storefront.client.internal.Bv3FS
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SFContainerImpl.AnonymousClass1.onSanitizationSuccess$lambda$0(requestType, data, this);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFContainerImpl$getSanitizedResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFContainerImpl$getSanitizedResponse$1", f = "SFContainerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27351 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isCacheResponse;
        final /* synthetic */ boolean $overideNetworkWithCache;
        final /* synthetic */ HomeResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27351(boolean z10, HomeResponse homeResponse, boolean z11, Continuation<? super C27351> continuation) {
            super(2, continuation);
            this.$isCacheResponse = z10;
            this.$response = homeResponse;
            this.$overideNetworkWithCache = z11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1$lambda$0(SFContainerImpl sFContainerImpl, boolean z10, boolean z11, SanitizedResponseModel sanitizedResponseModel, HomeResponse homeResponse, RequestType requestType) {
            if (sFContainerImpl.isRenderingAllowed(z10, z11)) {
                sFContainerImpl.dispatchCacheResponse(sanitizedResponseModel, homeResponse, requestType);
            } else {
                sFContainerImpl.logDetails();
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFContainerImpl.this.new C27351(this.$isCacheResponse, this.$response, this.$overideNetworkWithCache, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SFContainerModel sfInitiateModel = SFContainerImpl.this.getSfInitiateModel();
            final boolean z10 = this.$isCacheResponse;
            final HomeResponse homeResponse = this.$response;
            final SFContainerImpl sFContainerImpl = SFContainerImpl.this;
            final boolean z11 = this.$overideNetworkWithCache;
            final RequestType requestType = z10 ? RequestType.FRESH : RequestType.REFRESH;
            if (homeResponse != null) {
                SFUtils sFUtils = SFUtils.INSTANCE;
                final SanitizedResponseModel sanitizedResponse$default = SFUtils.getSanitizedResponse$default(sFUtils, homeResponse, z10, sfInitiateModel.getVerticalName(), sfInitiateModel.getClientType(), null, sfInitiateModel.getOrientation(), null, null, sFContainerImpl.getPreviousSanitizeModel$storefront_release(), false, sFContainerImpl.getVerticalRequestModel$storefront_release(), 720, null);
                if (sanitizedResponse$default.getRvWidgets().size() == 0 && sanitizedResponse$default.getSfWidgets().size() == 0) {
                    sFContainerImpl.logD$storefront_release("Sanitization Failure as Home response is empty for rv & sfWidgets");
                    if (sFContainerImpl.isRenderingAllowed(z10, z11)) {
                        SFContainerImpl.constructResponse$storefront_release$default(sFContainerImpl, null, new RuntimeException(SFContainerImpl.MESSAGE_EMPTY_WIDGETS), Status.FAIL, requestType, 1, null);
                    } else {
                        sFContainerImpl.logDetails();
                    }
                } else if (sFUtils.isCallerVerticalHome(sFContainerImpl.getSfInitiateModel().getVerticalSFUrl())) {
                    Boxing.boxBoolean(new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.storefront.client.internal.VVpVRy
                        @Override // java.lang.Runnable
                        public final void run() {
                            SFContainerImpl.C27351.invokeSuspend$lambda$1$lambda$0(sFContainerImpl, z10, z11, sanitizedResponse$default, homeResponse, requestType);
                        }
                    }));
                } else if (sFContainerImpl.isRenderingAllowed(z10, z11)) {
                    sFContainerImpl.dispatchCacheResponse(sanitizedResponse$default, homeResponse, requestType);
                } else {
                    sFContainerImpl.logDetails();
                }
            } else {
                sFContainerImpl.logD$storefront_release("Sanitization Failure as Home response is null");
                if (sFContainerImpl.isRenderingAllowed(z10, z11)) {
                    SFContainerImpl.constructResponse$storefront_release$default(sFContainerImpl, null, new RuntimeException(SFContainerImpl.MESSAGE_NULL_SF_RESPONSE_MODEL), Status.FAIL, requestType, 1, null);
                } else {
                    sFContainerImpl.logDetails();
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27351) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFContainerImpl$getStoreFrontResponseFromQueryAddedUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFContainerImpl$getStoreFrontResponseFromQueryAddedUrl$1", f = "SFContainerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27361 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ HashMap<String, String> $header;
        final /* synthetic */ SFInitEventModel $sfInitEventModel;
        final /* synthetic */ String $verticalUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27361(String str, HashMap<String, String> map, SFInitEventModel sFInitEventModel, Continuation<? super C27361> continuation) {
            super(2, continuation);
            this.$verticalUrl = str;
            this.$header = map;
            this.$sfInitEventModel = sFInitEventModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SFContainerImpl.this.new C27361(this.$verticalUrl, this.$header, this.$sfInitEventModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final SFContainerModel sfInitiateModel = SFContainerImpl.this.getSfInitiateModel();
            final SFContainerImpl sFContainerImpl = SFContainerImpl.this;
            final String str = this.$verticalUrl;
            HashMap<String, String> map = this.$header;
            SFInitEventModel sFInitEventModel = this.$sfInitEventModel;
            sFContainerImpl.setAPIHitInProgress$storefront_release(true);
            final RequestType requestType = RequestType.REFRESH;
            SFUtils.INSTANCE.getStoreFrontReponseInternal$storefront_release(str, map, sfInitiateModel.getVerticalId(), new SFDataCallbackListener() { // from class: net.one97.storefront.client.internal.SFContainerImpl$getStoreFrontResponseFromQueryAddedUrl$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, 1, null);
                }

                @Override // net.one97.storefront.network.SFDataCallbackListener
                public void onFailure(int errorCode, IJRPaytmDataModel dataModel, NetworkCustomError networkCustomError) {
                    SFContainerImpl.constructResponse$storefront_release$default(sFContainerImpl, null, networkCustomError, Status.FAIL, requestType, 1, null);
                    sFContainerImpl.logD$storefront_release("API Response fail url -> " + sfInitiateModel.getVerticalSFUrl() + " error code " + errorCode);
                }

                @Override // net.one97.storefront.network.SFDataCallbackListener
                public void onSuccess(Pair<? extends HomeResponse, SanitizedResponseModel> data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    String strValidateAndModifyUrlForHttp3$default = SFUtils.validateAndModifyUrlForHttp3$default(SFUtils.INSTANCE, str, null, null, null, 14, null);
                    if (!sFContainerImpl.isDataDirty(data.getSecond()) || !sFContainerImpl.strictCacheModeEnabled) {
                        sFContainerImpl.setPreviousSanitizeModel$storefront_release(data.getSecond());
                        sFContainerImpl.setPreviousHomeResponse$storefront_release(data.getFirst());
                        sFContainerImpl.logD$storefront_release("API REsponse success url -> " + sfInitiateModel.getVerticalSFUrl());
                        data.getSecond().setSfCacheUrl(strValidateAndModifyUrlForHttp3$default);
                        SFContainerImpl.constructResponse$storefront_release$default(sFContainerImpl, data.getSecond(), null, Status.SUCCESS, requestType, 2, null);
                        sfInitiateModel.getVerticalSFUrl();
                        Thread.currentThread().getName();
                        SFContainerCacheManager sFContainerCacheManager = sFContainerImpl.sfContainerCacheMgr;
                        if (sFContainerCacheManager != null) {
                            sFContainerCacheManager.writeStoreFrontCacheResponse(SFArtifact.getInstance().getContext(), data.getFirst().getRawResponse(), strValidateAndModifyUrlForHttp3$default);
                            return;
                        }
                        return;
                    }
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("flowName", "homeRender");
                    jsonObject.addProperty("customMessage", "home_zero_item");
                    jsonObject.addProperty("customMessage1", data.getSecond().getPageId());
                    jsonObject.addProperty("customMessage2", data.getSecond().getAdRequestId());
                    ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
                    if (communicationListener != null) {
                        communicationListener.logPayloadOnKibana(jsonObject.toString(), SDKConstants.EventType.LocalError);
                    }
                    sFContainerImpl.logD$storefront_release("API was success but no rv widgets are present and vertical has enabled strict cache mode, so marking this call as sanitization failure " + strValidateAndModifyUrlForHttp3$default);
                    sFContainerImpl.logD$storefront_release("Logging to hawkeye : " + jsonObject);
                    onFailure(5000, null, null);
                }
            }, (1792 & 16) != 0 ? null : sfInitiateModel.getVerticalName(), (1792 & 32) != 0 ? 1004 : sfInitiateModel.getClientType(), (1792 & 64) != 0 ? null : null, (1792 & 128) != 0 ? null : new Function0() { // from class: net.one97.storefront.client.internal.SFMiYa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return sFContainerImpl.getPreviousSanitizeModel$storefront_release();
                }
            }, (1792 & 256) != 0 ? false : false, (1792 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? new RecoUtils() : null, (1792 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : null, (1792 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : sFInitEventModel, (1792 & 4096) != 0 ? null : sFContainerImpl.getVerticalRequestModel$storefront_release());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C27361) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.client.internal.SFContainerImpl$removeReminder$3, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.client.internal.SFContainerImpl$removeReminder$3", f = "SFContainerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<ArrayList<Integer>> $widgetToRefresh;
        int label;
        final /* synthetic */ SFContainerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Ref.ObjectRef<ArrayList<Integer>> objectRef, SFContainerImpl sFContainerImpl, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$widgetToRefresh = objectRef;
            this.this$0 = sFContainerImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$widgetToRefresh, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SFRVHybridAdapter<?> rvadapter;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef<ArrayList<Integer>> objectRef = this.$widgetToRefresh;
            ArrayList<Integer> arrayList = objectRef.element;
            SFContainerImpl sFContainerImpl = this.this$0;
            int size = arrayList.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i10 = size - 1;
                    int iIntValue = arrayList.get(size).intValue();
                    objectRef.element.size();
                    SFLifeCycleDataModel sFLifeCycleDataModel = sFContainerImpl.getLifecycleModel$storefront_release().get();
                    if (sFLifeCycleDataModel != null && (rvadapter = sFLifeCycleDataModel.getRvadapter()) != null) {
                        rvadapter.notifyModelChanged(iIntValue);
                    }
                    if (i10 < 0) {
                        break;
                    }
                    size = i10;
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public SFContainerImpl(SFContainerModel sfInitiateModel, QLaNltKD defaultCoroutineScope) {
        Intrinsics.checkNotNullParameter(sfInitiateModel, "sfInitiateModel");
        Intrinsics.checkNotNullParameter(defaultCoroutineScope, "defaultCoroutineScope");
        this.sfInitiateModel = sfInitiateModel;
        this.defaultCoroutineScope = defaultCoroutineScope;
        this.sfPreInflateLayoutManagerMap = new HashMap<>();
        this.sfLiveData = new SFLiveData();
        this.renderLiveData = new AfGFIA();
        VRequestModel vRequestModel = sfInitiateModel.getVRequestModel();
        this.isRefreshableApiEnabled = vRequestModel != null ? vRequestModel.getIsRefreshableApiEnabled() : true;
        this.fluxManager = new SFFluxManager(this);
        this.sfTooltipManager = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.client.internal.GU39Hcg
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFContainerImpl.sfTooltipManager_delegate$lambda$0();
            }
        });
        this.sfFlavour = SFConstants.FLAVOUR_TYPE_LEGACY;
        this.reminderHandler = new SFReminderHandler(this);
        this.recentCacheHandler = new SFRecentCacheHandler(this);
        this.refreshHandler = new SFRefreshHandler(this);
        RecoUtils.Companion companion = RecoUtils.INSTANCE;
        this.REMINDER_FAMILY_WIDGET = companion.getPossibleReminderItemWidgets$storefront_release();
        this.REMINDER_FAMILY_SUBVIEW = companion.getPossibleReminderItemSubviewWidgets$storefront_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TAG_delegate$lambda$34() {
        return SFContainerImpl.class.getSimpleName();
    }

    private final void checkForAttachedObserver(SFDataObserver dataObserver) {
        if (dataObserver == null) {
            logD$storefront_release("Observer not attached for sanitization callback");
        }
    }

    public static /* synthetic */ void constructResponse$storefront_release$default(SFContainerImpl sFContainerImpl, SanitizedResponseModel sanitizedResponseModel, Throwable th2, Status status, RequestType requestType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sanitizedResponseModel = null;
        }
        if ((i10 & 2) != 0) {
            th2 = null;
        }
        sFContainerImpl.constructResponse$storefront_release(sanitizedResponseModel, th2, status, requestType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, SFPerfEntrymodel> createSFPreInflateLayoutManagerMap(List<? extends View> rvWidgets) {
        HashMap map = new HashMap();
        for (View view : rvWidgets) {
            if (ViewHolderFactory.getWidgetLayout(view.getType()) != -1) {
                if (Intrinsics.areEqual(view.getType(), ViewHolderFactory.TYPE_COMBO_CAROUSEL)) {
                    ArrayList<View> subViews = view.getSubViews();
                    Intrinsics.checkNotNullExpressionValue(subViews, "getSubViews(...)");
                    for (View view2 : subViews) {
                        if (map.get(view.getType()) != null) {
                            String type = view.getType();
                            Object obj = map.get(view.getType());
                            Intrinsics.checkNotNull(obj);
                            Integer numValueOf = Integer.valueOf(((Number) ((Pair) obj).getFirst()).intValue() + 1);
                            Object obj2 = map.get(view.getType());
                            Intrinsics.checkNotNull(obj2);
                            map.put(type, new Pair(numValueOf, Integer.valueOf(((Number) ((Pair) obj2).getSecond()).intValue() + view2.getItems().size())));
                        } else {
                            map.put(view.getType(), new Pair(1, Integer.valueOf(view2.getItems().size())));
                        }
                    }
                } else if (map.get(view.getType()) != null) {
                    String type2 = view.getType();
                    Object obj3 = map.get(view.getType());
                    Intrinsics.checkNotNull(obj3);
                    Integer numValueOf2 = Integer.valueOf(((Number) ((Pair) obj3).getFirst()).intValue() + 1);
                    Object obj4 = map.get(view.getType());
                    Intrinsics.checkNotNull(obj4);
                    map.put(type2, new Pair(numValueOf2, Integer.valueOf(((Number) ((Pair) obj4).getSecond()).intValue() + view.getItems().size())));
                } else {
                    map.put(view.getType(), new Pair(1, Integer.valueOf(view.getItems().size())));
                }
            }
        }
        HashMap<String, SFPerfEntrymodel> map2 = new HashMap<>();
        for (Map.Entry entry : map.entrySet()) {
            map2.put(entry.getKey(), new SFPerfEntrymodel(((Number) ((Pair) entry.getValue()).getFirst()).intValue(), ((Number) ((Pair) entry.getValue()).getSecond()).intValue(), 0, 4, null));
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dispatchCacheResponse(SanitizedResponseModel sanitizedModel, HomeResponse response, RequestType requestType) {
        setPreviousSanitizeModel$storefront_release(sanitizedModel);
        setPreviousHomeResponse$storefront_release(response);
        logD$storefront_release("Sanitization success constructing response");
        constructResponse$storefront_release$default(this, sanitizedModel, null, Status.SUCCESS, requestType, 2, null);
    }

    private final SfTooltipManager getSfTooltipManager() {
        return (SfTooltipManager) this.sfTooltipManager.getValue();
    }

    private final void getStoreFrontResponseFromQueryAddedUrl(String verticalUrl, HashMap<String, String> header, QLaNltKD coroutineScope, SFInitEventModel sfInitEventModel) {
        logD$storefront_release("getStoreFrontResponseFromQueryAddedUrl called " + this.isAPIHitInProgress);
        if (this.isAPIHitInProgress) {
            return;
        }
        checkForAttachedObserver(this.dataObserver);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(scope(coroutineScope), null, null, new C27361(verticalUrl, header, sfInitEventModel, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCTReminders(HomeResponse mainHomeResponse) {
        this.reminderHandler.handleCTReminders(mainHomeResponse);
    }

    private final void handleItem(String pageId, HighOperationClassModelV2 dataModel, SFCacheItem sfCacheItem) {
        this.reminderHandler.handleItem(pageId, dataModel, sfCacheItem);
    }

    private final void handleLocalRemindersForSecondaryConfig(SFRVHybridAdapter<?> rv, HighOperationClassModelV2 dataModel, List<View> localReminderWidgets, SFCacheItem sfCacheItem) {
        this.reminderHandler.handleLocalRemindersForSecondaryConfig(rv, dataModel, localReminderWidgets, sfCacheItem);
    }

    private final boolean handleRecentCacheItem(String pageId, HighOperationClassModelV2 dataModel, SFRecentCacheItem sfRecentCacheItem) {
        return this.recentCacheHandler.handleRecentCacheItem(pageId, dataModel, sfRecentCacheItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isDataDirty(SanitizedResponseModel sanitizeResponseModel) {
        List<View> rvWidgets = sanitizeResponseModel != null ? sanitizeResponseModel.getRvWidgets() : null;
        return rvWidgets == null || rvWidgets.isEmpty();
    }

    private final boolean isLocalRefreshNeeded(View view, String data) {
        Object obj;
        try {
            if (StringUtils.isEmpty(data)) {
                return true;
            }
            Object externalConfig = view.getExternalConfig();
            Map map = externalConfig instanceof Map ? (Map) externalConfig : null;
            return (map == null || (obj = map.get("method")) == null || !obj.equals(data)) ? false : true;
        } catch (Exception e10) {
            LogUtils.e(INSTANCE.getTAG(), "Error checking local refresh needed, defaulting to refresh", e10);
            return true;
        }
    }

    private final boolean isOverridingNetwork() {
        SanitizedResponseModel sanitizedResponseModel = this.previousSanitizeModel;
        return (sanitizedResponseModel == null || sanitizedResponseModel.getIsCacheResponse()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isRenderingAllowed(boolean isCacheResponse, boolean overideNetworkWithCache) {
        return (isCacheResponse && isOverridingNetwork() && !overideNetworkWithCache) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchRendering(SanitizedResponseModel sanitizeModel, Function0<Unit> function) {
        logD$storefront_release("Rendering launched on live-data");
        this.renderLiveData.setValue(new Pair(sanitizeModel, function));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logDetails() {
        SFConstants.logMsg("Cache response rendering on network rendering blocked");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.storefront.client.internal.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                SFContainerImpl.logDetails$lambda$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void logDetails$lambda$1() {
        DebugToastUtils.INSTANCE.showDebugToast("Cache response rendering on network rendering blocked");
    }

    @ExcludeFromJacocoGeneratedReport
    private final void renderAdapter(final SFRVHybridAdapter<?> adapter, List<? extends Object> data, final Function0<Unit> postRenderCallback) {
        RecyclerView.VI3TfJlk layoutManager;
        RecyclerView recyclerView = adapter.getRecyclerView();
        final Parcelable parcelableOnSaveInstanceState = (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) ? null : layoutManager.onSaveInstanceState();
        adapter.updateAdapter(data, new Runnable() { // from class: net.one97.storefront.client.internal.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                SFContainerImpl.renderAdapter$lambda$9(this.njNibPNp, adapter, parcelableOnSaveInstanceState, postRenderCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void renderAdapter$lambda$9(SFContainerImpl sFContainerImpl, SFRVHybridAdapter sFRVHybridAdapter, Parcelable parcelable, Function0 function0) {
        RecyclerView.VI3TfJlk layoutManager;
        sFContainerImpl.logD$storefront_release("Rendering complete, post rendering called");
        RecyclerView recyclerView = sFRVHybridAdapter.getRecyclerView();
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            layoutManager.onRestoreInstanceState(parcelable);
        }
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void renderUI(SFLifeCycleDataModel lifeAwareModel, SanitizedResponseModel data, Function0<Unit> postRenderCallback) {
        List<Object> renderList = data.getRenderList();
        if (renderList.isEmpty()) {
            logD$storefront_release("RV widgets are empty, nothing to render calling postRenderCallback");
            postRenderCallback.invoke();
        } else {
            logD$storefront_release("RV widgets are non-empty");
            renderAdapter(lifeAwareModel.getRvadapter(), renderList, postRenderCallback);
        }
    }

    private final void resetConfigState() {
        List<View> rvWidgets;
        Object externalConfig;
        synchronized (this) {
            try {
                SanitizedResponseModel previousSanitizeModel = getPreviousSanitizeModel();
                if (previousSanitizeModel != null && (rvWidgets = previousSanitizeModel.getRvWidgets()) != null) {
                    for (View view : rvWidgets) {
                        if (view != null && (externalConfig = view.getExternalConfig()) != null && (externalConfig instanceof Map) && "api_config".equals(((Map) externalConfig).get(SFConstants.EXTERNAL_DATA_SOURCE_TYPE))) {
                            INSTANCE.getTAG();
                            view.getType();
                            view.setExternalState(View.ExternalProcessingState.NONE);
                            view.setRequireExternalItems(true);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final QLaNltKD scope(QLaNltKD coroutineScope) {
        return coroutineScope == null ? this.defaultCoroutineScope : coroutineScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setLifecycleComponents$lambda$11$lambda$10(SFContainerImpl sFContainerImpl) {
        Resource resource = (Resource) sFContainerImpl.sfLiveData.getValue();
        if (sFContainerImpl.isDirectRenderingEnabled) {
            return true;
        }
        return (resource == null || resource.getRequestType() == RequestType.FRESH) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SfTooltipManager sfTooltipManager_delegate$lambda$0() {
        return new SfTooltipManager();
    }

    @Override // net.one97.storefront.client.SFContainer
    public SFContainer attachObserver(SFDataObserver verticalDataObserver, boolean withLifeCycle) {
        Intrinsics.checkNotNullParameter(verticalDataObserver, "verticalDataObserver");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(verticalDataObserver, this);
        this.dataObserver = anonymousClass1;
        Intrinsics.checkNotNull(anonymousClass1);
        if (!withLifeCycle) {
            this.sfLiveData.observeForever(anonymousClass1);
            return this;
        }
        if (this.lifecycleModel == null) {
            throw new RuntimeException(MESSAGE_LIFECYCLE_NOT_INIT);
        }
        if (getLifecycleModel$storefront_release().get() == null) {
            throw new RuntimeException(MESSAGE_LIFECYCLE_NOT_ATTACHED);
        }
        try {
            SFLifeCycleDataModel sFLifeCycleDataModel = getLifecycleModel$storefront_release().get();
            Intrinsics.checkNotNull(sFLifeCycleDataModel);
            sFLifeCycleDataModel.getLifecycleOwner().getLifecycle();
            SFLiveData sFLiveData = this.sfLiveData;
            SFLifeCycleDataModel sFLifeCycleDataModel2 = getLifecycleModel$storefront_release().get();
            Intrinsics.checkNotNull(sFLifeCycleDataModel2);
            sFLiveData.observe(sFLifeCycleDataModel2.getLifecycleOwner(), anonymousClass1);
            return this;
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            this.sfLiveData.observeForever(anonymousClass1);
            return this;
        }
    }

    @Override // net.one97.storefront.client.internal.SFManagerLifeCycleListener
    public void clearSFManagerService() {
        logD$storefront_release("clearSFManagerService called");
        if (this.lifecycleModel != null) {
            getLifecycleModel$storefront_release().clear();
        }
        resetConfigState();
        this.fluxManager.stopSubscribe();
    }

    public final void constructResponse$storefront_release(SanitizedResponseModel body, Throwable error, Status status, RequestType requestType) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        boolean z10 = false;
        this.isAPIHitInProgress = false;
        Resource resourceBuild = new Resource.Builder().requestType(requestType).status(status).body(body).error(error).build();
        if (Looper.getMainLooper().isCurrentThread()) {
            this.sfLiveData.setValue(resourceBuild);
            z10 = true;
        } else {
            this.sfLiveData.postValue(resourceBuild);
        }
        logD$storefront_release("Set or Post = " + z10);
    }

    public final void copyViewsAndStateFromDifferAdapter$storefront_release(ArrayList<View> oldResponse) {
        Intrinsics.checkNotNullParameter(oldResponse, "oldResponse");
        this.refreshHandler.copyViewsAndStateFromDifferAdapter(oldResponse);
    }

    @Override // net.one97.storefront.client.SFContainer
    public void deAttachObserver(SFDataObserver verticalDataObserver, boolean resetSFManager) {
        Intrinsics.checkNotNullParameter(verticalDataObserver, "verticalDataObserver");
        SFDataObserver sFDataObserver = this.dataObserver;
        if (sFDataObserver != null) {
            this.sfLiveData.removeObserver(sFDataObserver);
        }
        this.dataObserver = null;
        if (resetSFManager) {
            logD$storefront_release("Clearing service as de-Attach Called " + this);
            clearSFManagerService();
        }
    }

    @Override // net.one97.storefront.client.SFContainer
    public void enableCache(boolean enable) {
        if (enable) {
            this.sfContainerCacheMgr = new SFContainerCacheManager();
        } else {
            this.sfContainerCacheMgr = null;
        }
    }

    @Override // net.one97.storefront.client.SFContainer
    public void enableRefreshableApi(boolean enable) {
        logD$storefront_release("enableRefreshableApi = " + enable);
        this.isRefreshableApiEnabled = enable;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public HashMap<String, Integer> getBundledIconMap() {
        HashMap<String, Integer> getBundledIconMap;
        SFContainerModel sFContainerModel = this.sfInitiateModel;
        VRequestModel vRequestModel = sFContainerModel.getVRequestModel();
        VRequestModel vRequestModel2 = this.sfInitiateModel.getVRequestModel();
        LogUtils.e("bundle_image", "getBundledIconMap called : " + sFContainerModel + " || " + vRequestModel + " || " + (vRequestModel2 != null ? vRequestModel2.getGetBundledIconMap() : null));
        VRequestModel vRequestModel3 = this.sfInitiateModel.getVRequestModel();
        return (vRequestModel3 == null || (getBundledIconMap = vRequestModel3.getGetBundledIconMap()) == null) ? new HashMap<>() : getBundledIconMap;
    }

    /* JADX INFO: renamed from: getDataObserver$storefront_release, reason: from getter */
    public final SFDataObserver getDataObserver() {
        return this.dataObserver;
    }

    /* JADX INFO: renamed from: getDefaultCoroutineScope$storefront_release, reason: from getter */
    public final QLaNltKD getDefaultCoroutineScope() {
        return this.defaultCoroutineScope;
    }

    @Override // net.one97.storefront.client.SFContainer
    /* JADX INFO: renamed from: getLastSFResponse, reason: from getter */
    public HomeResponse getPreviousHomeResponse() {
        return this.previousHomeResponse;
    }

    @Override // net.one97.storefront.client.SFContainer
    /* JADX INFO: renamed from: getLastSanitizedResponse, reason: from getter */
    public SanitizedResponseModel getPreviousSanitizeModel() {
        return this.previousSanitizeModel;
    }

    public final WeakReference<SFLifeCycleDataModel> getLifecycleModel$storefront_release() {
        WeakReference<SFLifeCycleDataModel> weakReference = this.lifecycleModel;
        if (weakReference != null) {
            return weakReference;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lifecycleModel");
        return null;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public MetaDetails getMetaDetails() {
        VRequestModel vRequestModel = this.sfInitiateModel.getVRequestModel();
        Objects.toString(vRequestModel != null ? vRequestModel.getMetaDetails() : null);
        VRequestModel vRequestModel2 = this.sfInitiateModel.getVRequestModel();
        if (vRequestModel2 != null) {
            return vRequestModel2.getMetaDetails();
        }
        return null;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public Function0<List<android.view.View>> getPageObstructions() {
        Function0<ArrayList<android.view.View>> pageObstructionLambda;
        SFLifeCycleDataModel sFLifeCycleDataModel = getLifecycleModel$storefront_release().get();
        return (sFLifeCycleDataModel == null || (pageObstructionLambda = sFLifeCycleDataModel.getPageObstructionLambda()) == null) ? new Function0() { // from class: net.one97.storefront.client.internal.W7Cnq5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CollectionsKt.emptyList();
            }
        } : pageObstructionLambda;
    }

    @Override // net.one97.storefront.widgets.component.tooltip.ITooltipDataProvider
    public String getPageTooltipType() {
        SanitizedResponseModel sanitizedResponseModel = this.previousSanitizeModel;
        if (sanitizedResponseModel != null) {
            return sanitizedResponseModel.getToolTipType();
        }
        return null;
    }

    @Override // net.one97.storefront.widgets.component.tooltip.ITooltipDataProvider
    public List<TooltipViewAddressModel> getPageWalkthroughList() {
        SanitizedResponseModel sanitizedResponseModel = this.previousSanitizeModel;
        if (sanitizedResponseModel != null) {
            return sanitizedResponseModel.getPageWalkthroughIndexList();
        }
        return null;
    }

    public final HomeResponse getPreviousHomeResponse$storefront_release() {
        return this.previousHomeResponse;
    }

    public final SanitizedResponseModel getPreviousSanitizeModel$storefront_release() {
        return this.previousSanitizeModel;
    }

    public final Set<String> getREMINDER_FAMILY_SUBVIEW() {
        return this.REMINDER_FAMILY_SUBVIEW;
    }

    public final Set<String> getREMINDER_FAMILY_WIDGET() {
        return this.REMINDER_FAMILY_WIDGET;
    }

    /* JADX INFO: renamed from: getRecentCacheHandler$storefront_release, reason: from getter */
    public final SFRecentCacheHandler getRecentCacheHandler() {
        return this.recentCacheHandler;
    }

    /* JADX INFO: renamed from: getRefreshHandler$storefront_release, reason: from getter */
    public final SFRefreshHandler getRefreshHandler() {
        return this.refreshHandler;
    }

    /* JADX INFO: renamed from: getReminderHandler$storefront_release, reason: from getter */
    public final SFReminderHandler getReminderHandler() {
        return this.reminderHandler;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    /* JADX INFO: renamed from: getSFFlavour, reason: from getter */
    public String getSfFlavour() {
        return this.sfFlavour;
    }

    @Override // net.one97.storefront.client.SFContainer
    public void getSanitizedResponse(HomeResponse response, boolean isCacheResponse, boolean overideNetworkWithCache, QLaNltKD coroutineScope) {
        checkForAttachedObserver(this.dataObserver);
        kotlinx.coroutines.Lx1jI.zDWsfFRp(scope(coroutineScope), null, null, new C27351(isCacheResponse, response, overideNetworkWithCache, null), 3, null);
    }

    /* JADX INFO: renamed from: getSfInitiateModel$storefront_release, reason: from getter */
    public final SFContainerModel getSfInitiateModel() {
        return this.sfInitiateModel;
    }

    public final HashMap<String, SFPerfEntrymodel> getSfPreInflateLayoutManagerMap() {
        return this.sfPreInflateLayoutManagerMap;
    }

    @Override // net.one97.storefront.widgets.component.tooltip.ITooltipDataProvider
    public LinkedHashMap<Integer, IWidgetProvider> getSfWidgets() {
        SanitizedResponseModel sanitizedResponseModel = this.previousSanitizeModel;
        if (sanitizedResponseModel != null) {
            return sanitizedResponseModel.getSfWidgets();
        }
        return null;
    }

    @Override // net.one97.storefront.client.SFContainer
    public HomeResponse getStoreFrontCacheResponse(Context context, String sfUrl) {
        SFContainerCacheManager sFContainerCacheManager = this.sfContainerCacheMgr;
        if (sFContainerCacheManager != null) {
            return sFContainerCacheManager.getStoreFrontCacheResponse(context, sfUrl);
        }
        return null;
    }

    @Override // net.one97.storefront.client.SFContainer
    public void getStoreFrontReponse(HashMap<String, String> header, QLaNltKD coroutineScope) {
        Intrinsics.checkNotNullParameter(header, "header");
        String verticalSFUrl = this.sfInitiateModel.getVerticalSFUrl();
        String storefrontUIType = getStorefrontUIType();
        if (storefrontUIType == null) {
            storefrontUIType = "v1";
        }
        String strAppendDarkThemeInUrl = UrlUtils.appendDarkThemeInUrl(verticalSFUrl, storefrontUIType, get$isDark());
        Intrinsics.checkNotNullExpressionValue(strAppendDarkThemeInUrl, "let(...)");
        Function0<SFInitEventModel> sfInitEventModel = this.sfInitiateModel.getSfInitEventModel();
        getStoreFrontResponseFromQueryAddedUrl(strAppendDarkThemeInUrl, header, coroutineScope, sfInitEventModel != null ? sfInitEventModel.invoke() : null);
    }

    @Override // net.one97.storefront.client.SFContainer
    public void getStoreFrontReponseFromUrl(String verticalUrl, HashMap<String, String> header, QLaNltKD coroutineScope, SFInitEventModel sfInitEventModel) {
        Intrinsics.checkNotNullParameter(verticalUrl, "verticalUrl");
        Intrinsics.checkNotNullParameter(header, "header");
        Map mapEmptyMap = MapsKt.emptyMap();
        try {
            mapEmptyMap = p497q7.Bv3FS.zDWsfFRp(SFArtifact.getInstance().getContext(), false);
        } catch (NullPointerException e10) {
            logD$storefront_release("getDefaultParamsAsMap failed -> " + e10.getLocalizedMessage() + "}");
        }
        String storefrontUIType = getStorefrontUIType();
        if (storefrontUIType == null) {
            storefrontUIType = "v1";
        }
        String urlWithQueryParameters = UrlUtils.getUrlWithQueryParameters(UrlUtils.appendDarkThemeInUrl(verticalUrl, storefrontUIType, get$isDark()), mapEmptyMap);
        Intrinsics.checkNotNullExpressionValue(urlWithQueryParameters, "getUrlWithQueryParameters(...)");
        getStoreFrontResponseFromQueryAddedUrl(urlWithQueryParameters, header, coroutineScope, sfInitEventModel);
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public String getStorefrontUIType() {
        String forcedStoreFrontUiType;
        if (this.sfInitiateModel.getVRequestModel() == null) {
            this.sfInitiateModel.setVRequestModel(new VRequestModel(null, false, null, null, 15, null));
            VRequestModel vRequestModel = this.sfInitiateModel.getVRequestModel();
            if (vRequestModel != null) {
                vRequestModel.setForcedStoreFrontUiType(this.storeFrontUiType);
            }
        }
        VRequestModel vRequestModel2 = this.sfInitiateModel.getVRequestModel();
        String forcedStoreFrontUiType2 = vRequestModel2 != null ? vRequestModel2.getForcedStoreFrontUiType() : null;
        LogUtils.d("flicker", "sfInitiateModel.vRequestModel?.forcedStoreFrontUiType -> " + forcedStoreFrontUiType2 + " || storeFrontUiType -> " + this.storeFrontUiType);
        VRequestModel vRequestModel3 = this.sfInitiateModel.getVRequestModel();
        if (vRequestModel3 == null || vRequestModel3.getFlavourBypassAllowed()) {
            LogUtils.d("flicker", "getStorefrontUIType returing 2 -> " + this.storeFrontUiType);
            return this.storeFrontUiType;
        }
        VRequestModel vRequestModel4 = this.sfInitiateModel.getVRequestModel();
        if (vRequestModel4 != null) {
            VRequestModel vRequestModel5 = this.sfInitiateModel.getVRequestModel();
            if (vRequestModel5 == null || (forcedStoreFrontUiType = vRequestModel5.getForcedStoreFrontUiType()) == null) {
                forcedStoreFrontUiType = this.storeFrontUiType;
            }
            vRequestModel4.setForcedStoreFrontUiType(forcedStoreFrontUiType);
        }
        VRequestModel vRequestModel6 = this.sfInitiateModel.getVRequestModel();
        LogUtils.d("flicker", "getStorefrontUIType returing 1 -> " + (vRequestModel6 != null ? vRequestModel6.getForcedStoreFrontUiType() : null));
        VRequestModel vRequestModel7 = this.sfInitiateModel.getVRequestModel();
        if (vRequestModel7 != null) {
            return vRequestModel7.getForcedStoreFrontUiType();
        }
        return null;
    }

    @Override // net.one97.storefront.client.SFContainer, net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public ITooltipManager getTooltipManager() {
        if (this.lifecycleModel != null) {
            SfTooltipManager sfTooltipManager = getSfTooltipManager();
            SFLifeCycleDataModel sFLifeCycleDataModel = getLifecycleModel$storefront_release().get();
            sfTooltipManager.setRecyclerView(sFLifeCycleDataModel != null ? sFLifeCycleDataModel.getRecyclerView() : null);
        }
        getSfTooltipManager().setTooltipDataProvider(this);
        return getSfTooltipManager();
    }

    public final VRequestModel getVerticalRequestModel$storefront_release() {
        String forcedStoreFrontUiType;
        String forcedStoreFrontUiType2;
        if (this.sfInitiateModel.getVRequestModel() == null) {
            this.sfInitiateModel.setVRequestModel(new VRequestModel(null, false, null, null, 15, null));
            VRequestModel vRequestModel = this.sfInitiateModel.getVRequestModel();
            if (vRequestModel != null) {
                vRequestModel.setForcedStoreFrontUiType(this.storeFrontUiType);
            }
        }
        VRequestModel vRequestModel2 = this.sfInitiateModel.getVRequestModel();
        if (vRequestModel2 != null && !vRequestModel2.getFlavourBypassAllowed()) {
            VRequestModel vRequestModel3 = this.sfInitiateModel.getVRequestModel();
            if (vRequestModel3 != null) {
                VRequestModel vRequestModel4 = this.sfInitiateModel.getVRequestModel();
                if (vRequestModel4 == null || (forcedStoreFrontUiType2 = vRequestModel4.getForcedStoreFrontUiType()) == null) {
                    forcedStoreFrontUiType2 = this.storeFrontUiType;
                }
                vRequestModel3.setForcedStoreFrontUiType(forcedStoreFrontUiType2);
            }
            VRequestModel vRequestModel5 = this.sfInitiateModel.getVRequestModel();
            LogUtils.d("flicker", "getStorefrontUIType returing 1 -> " + (vRequestModel5 != null ? vRequestModel5.getForcedStoreFrontUiType() : null));
            VRequestModel vRequestModel6 = this.sfInitiateModel.getVRequestModel();
            if (vRequestModel6 != null) {
                vRequestModel6.getForcedStoreFrontUiType();
            }
        }
        VRequestModel vRequestModel7 = this.sfInitiateModel.getVRequestModel();
        if (vRequestModel7 != null) {
            VRequestModel vRequestModel8 = this.sfInitiateModel.getVRequestModel();
            if (vRequestModel8 == null || (forcedStoreFrontUiType = vRequestModel8.getForcedStoreFrontUiType()) == null) {
                forcedStoreFrontUiType = this.storeFrontUiType;
            }
            vRequestModel7.setForcedStoreFrontUiType(forcedStoreFrontUiType);
        }
        return this.sfInitiateModel.getVRequestModel();
    }

    public final boolean handleEXTypeForConfig$storefront_release(SFJsonObject localConfig, SFCacheItem dataModel) {
        Intrinsics.checkNotNullParameter(localConfig, "localConfig");
        return this.reminderHandler.handleEXTypeForConfig(localConfig, dataModel);
    }

    /* JADX INFO: renamed from: isAPIHitInProgress$storefront_release, reason: from getter */
    public final boolean getIsAPIHitInProgress() {
        return this.isAPIHitInProgress;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    public boolean isHomeExperimentEnabled() {
        return true;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    /* JADX INFO: renamed from: isPaytmColorSupported */
    public boolean get$isDarkMode() {
        VRequestModel verticalRequestModel$storefront_release = getVerticalRequestModel$storefront_release();
        if (verticalRequestModel$storefront_release != null) {
            return verticalRequestModel$storefront_release.getIsPaytmColorPaletteSupported();
        }
        return false;
    }

    @Override // net.one97.storefront.widgets.callback.ISFContainerDataProvider
    /* JADX INFO: renamed from: isPaytmDarkEnabled */
    public boolean get$isDark() {
        return get$isDarkMode() && SFArtifact.getInstance().getCommunicationListener().isDarkThemeEnabled(SFArtifact.getInstance().getContext());
    }

    /* JADX INFO: renamed from: isRefreshableApiEnabled$storefront_release, reason: from getter */
    public final boolean getIsRefreshableApiEnabled() {
        return this.isRefreshableApiEnabled;
    }

    public final boolean isStorefrontRefreshNeeded(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        SFUtils sFUtils = SFUtils.INSTANCE;
        SanitizedResponseModel sanitizedResponseModel = this.previousSanitizeModel;
        return sFUtils.isStorefrontRefreshNeeded(list, sanitizedResponseModel != null ? sanitizedResponseModel.getRvWidgets() : null);
    }

    public final SFJsonObject localRefreshPayload(Item item) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        SFJsonObject sFJsonObject = new SFJsonObject();
        String uniqueId = item.getUniqueId();
        if (uniqueId == null) {
            uniqueId = "";
        }
        sFJsonObject.put("unique_id", uniqueId);
        String str = item.getmSource();
        if (str == null) {
            str = "";
        }
        sFJsonObject.put("source", str);
        String dataType = item.getDataType();
        sFJsonObject.put("data_type", dataType != null ? dataType : "");
        return sFJsonObject;
    }

    public final void logD$storefront_release(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LogUtils.d(INSTANCE.getTAG(), this.sfInitiateModel.getVerticalName() + "\t" + msg);
    }

    @Override // net.one97.storefront.client.internal.SFFluxActions
    public void makeStorefrontApiCall() {
        SFContainer.DefaultImpls.getStoreFrontReponse$default(this, null, null, 3, null);
    }

    @Override // net.one97.storefront.client.internal.SFFluxActions
    public boolean refreshClientStorefront(String tag) {
        String str;
        List listSplit$default;
        if (tag != null) {
            str = tag;
            listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
        } else {
            str = tag;
            listSplit$default = null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(REFRESH_TAG);
        if (listSplit$default != null) {
            arrayList.addAll(listSplit$default);
        }
        boolean zIsStorefrontRefreshNeeded = isStorefrontRefreshNeeded(arrayList);
        if (zIsStorefrontRefreshNeeded) {
            SFContainer.DefaultImpls.refreshStorefront$default(this, null, str, null, null, 13, null);
        }
        return zIsStorefrontRefreshNeeded;
    }

    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void refreshReminder(String str) {
        SFReminderFluxActions.DefaultImpls.refreshReminder(this, str);
    }

    @Override // net.one97.storefront.client.internal.SFFluxActions
    @ExcludeFromJacocoGeneratedReport
    public void refreshSfLocalWidget(String pageId, String data) {
        this.refreshHandler.refreshSfLocalWidget(pageId, data);
    }

    @Override // net.one97.storefront.client.internal.SFFluxActions
    @ExcludeFromJacocoGeneratedReport
    public void refreshSfProgressWidgetLocal(String pageId, String data) {
        this.recentCacheHandler.refreshSfProgressWidgetLocal(pageId, data);
    }

    @Override // net.one97.storefront.client.internal.SFFluxActions
    @ExcludeFromJacocoGeneratedReport
    public void refreshShortcutLocal(String pageId, String data) {
        SFRVHybridAdapter<?> rvadapter;
        androidx.lifecycle.O5Z56VT6 o5z56vt6EszJ2B0a;
        LogUtils.e("SFFluxManager", "refreshShortcutLocal called");
        SFLifeCycleDataModel sFLifeCycleDataModel = getLifecycleModel$storefront_release().get();
        if (sFLifeCycleDataModel == null || (rvadapter = sFLifeCycleDataModel.getRvadapter()) == null) {
            return;
        }
        int i10 = 0;
        for (Object obj : CollectionsKt.toMutableList((Collection) rvadapter.getModelList())) {
            int i11 = i10 + 1;
            if (obj != null && (obj instanceof View)) {
                View view = (View) obj;
                if (Intrinsics.areEqual(view.getType(), ViewHolderFactory.TYPE_SHORTCUT_WIDGET) && view.getExternalConfig() != null && isLocalRefreshNeeded(view, data)) {
                    view.setRequireExternalItems(true);
                    view.setExternalState(View.ExternalProcessingState.NONE);
                    androidx.lifecycle.RkdvoZ lifecycleOwner = sFLifeCycleDataModel.getLifecycleOwner();
                    if (lifecycleOwner == null || (o5z56vt6EszJ2B0a = androidx.lifecycle.IMpOqqn.eszJ2B0a(lifecycleOwner)) == null) {
                        return;
                    }
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(o5z56vt6EszJ2B0a, null, null, new SFContainerImpl$refreshShortcutLocal$1$1$1(i10, rvadapter, null), 3, null);
                    return;
                }
            }
            i10 = i11;
        }
    }

    @Override // net.one97.storefront.client.SFContainer
    public void refreshStorefront(HashMap<String, String> header, String tag, RecoUtils recoUtils, QLaNltKD coroutineScope) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(recoUtils, "recoUtils");
        this.refreshHandler.refreshStorefront(header, tag, recoUtils, coroutineScope);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x0152  */
    @Override // net.one97.storefront.client.internal.SFFluxActions
    public void refreshWidgetLocally(String viewTag, String itemTag) {
        String str;
        SFLifeCycleDataModel sFLifeCycleDataModel;
        LevelUpUtils.INSTANCE.print("refreshWidgetLocally  called for itemTag == " + itemTag);
        WeakReference<SFLifeCycleDataModel> lifecycleModel$storefront_release = getLifecycleModel$storefront_release();
        LogUtils.d("SFContainerImpl", "refreshConfigWidget called " + ((lifecycleModel$storefront_release == null || (sFLifeCycleDataModel = lifecycleModel$storefront_release.get()) == null) ? null : sFLifeCycleDataModel.getLifecycleOwner()));
        HashSet hashSet = new HashSet();
        if (viewTag != null) {
            str = viewTag;
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
            if (listSplit$default != null) {
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    hashSet.add((String) it2.next());
                }
            }
        } else {
            str = viewTag;
        }
        LevelUpUtils.INSTANCE.print("refreshWidgetLocally  hashset == " + hashSet);
        SFLifeCycleDataModel sFLifeCycleDataModel2 = getLifecycleModel$storefront_release().get();
        if (sFLifeCycleDataModel2 != null) {
            int i10 = 0;
            for (Object obj : CollectionsKt.toMutableList((Collection) sFLifeCycleDataModel2.getRvadapter().getModelList())) {
                int i11 = i10 + 1;
                LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
                HomeResponse previousHomeResponse = getPreviousHomeResponse();
                Long pageId = previousHomeResponse != null ? previousHomeResponse.getPageId() : null;
                boolean z10 = obj instanceof View;
                View view = z10 ? (View) obj : null;
                View view2 = z10 ? (View) obj : null;
                boolean zContains = CollectionsKt.contains(hashSet, view2 != null ? view2.getmViewTag() : null);
                View view3 = z10 ? (View) obj : null;
                levelUpUtils.print("refreshWidgetLocally for " + pageId + " view == " + obj + " , itemTag == " + itemTag + " and viewTag == " + str + " and " + view + " hashset has? == " + zContains + " " + (view3 != null ? view3.getPropertiesMap() : null));
                if (z10) {
                    View view4 = (View) obj;
                    if (view4.getmViewTag() != null && (hashSet.contains(view4.getmViewTag()) || SFContainerImplKt.matchesWidgetAlias(view4, str))) {
                        String type = view4.getType();
                        Long id2 = view4.getId();
                        HomeResponse previousHomeResponse2 = getPreviousHomeResponse();
                        levelUpUtils.print("Going to reset Config for " + type + " " + id2 + " at index " + i10 + " on page " + (previousHomeResponse2 != null ? previousHomeResponse2.getPageId() : null));
                        updateViewStateAndReload$storefront_release(sFLifeCycleDataModel2, view4, itemTag, i10);
                    }
                }
                i10 = i11;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.util.ArrayList] */
    @Override // net.one97.storefront.client.internal.SFReminderFluxActions
    public void removeReminder(String uniqueId, Function1<? super Boolean, Unit> callback) {
        boolean z10;
        Item item;
        List<View> rvWidgets;
        List list;
        ArrayList<View> subViews;
        List<Item> items;
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ArrayList();
        SanitizedResponseModel sanitizedResponseModel = this.previousSanitizeModel;
        Object obj = null;
        if (sanitizedResponseModel == null || (rvWidgets = sanitizedResponseModel.getRvWidgets()) == null || (list = CollectionsKt.toList(rvWidgets)) == null) {
            z10 = false;
            item = null;
        } else {
            Iterator it2 = list.iterator();
            item = null;
            boolean z11 = false;
            int i10 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                View view = (View) next;
                view.getType();
                if (this.REMINDER_FAMILY_WIDGET.contains(view.getType())) {
                    view.getType();
                    view.getItems().size();
                    List<Item> items2 = view.getItems();
                    if (items2 != null && !items2.isEmpty()) {
                        RecoUtils recoUtils = new RecoUtils();
                        List<Item> items3 = view.getItems();
                        Intrinsics.checkNotNull(items3, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
                        for (Item item2 : RecoUtils.getFilteredItemList$default(recoUtils, (ArrayList) items3, false, 2, obj)) {
                            item2.getUniqueId();
                            String uniqueId2 = item2.getUniqueId();
                            if (uniqueId2 == null) {
                                uniqueId2 = "";
                            }
                            if (Intrinsics.areEqual(uniqueId2, uniqueId)) {
                                view.getType();
                                ((ArrayList) objectRef.element).add(Integer.valueOf(i10));
                                item = item2;
                                z11 = true;
                            }
                        }
                    }
                    ArrayList<View> subViews2 = view.getSubViews();
                    if (subViews2 != null && !subViews2.isEmpty() && (subViews = view.getSubViews()) != null) {
                        int i12 = 0;
                        for (Iterator it3 = subViews.iterator(); it3.hasNext(); it3 = it3) {
                            Object next2 = it3.next();
                            int i13 = i12 + 1;
                            if (i12 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            View view2 = (View) next2;
                            view2.getType();
                            if (!this.REMINDER_FAMILY_SUBVIEW.contains(view2.getType()) || (items = view2.getItems()) == null || items.isEmpty()) {
                                z11 = z11;
                            } else {
                                view2.getType();
                                view2.getItems().size();
                                RecoUtils recoUtils2 = new RecoUtils();
                                List<Item> items4 = view2.getItems();
                                Intrinsics.checkNotNull(items4, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
                                ArrayList<Item> reminderItemTypeList = recoUtils2.getReminderItemTypeList((ArrayList) items4);
                                view2.getType();
                                reminderItemTypeList.size();
                                for (Item item3 : reminderItemTypeList) {
                                    view2.getType();
                                    item3.getUniqueId();
                                }
                                z11 = z11;
                                for (Item item4 : RecoUtils.Companion.getFilterItemListInternal$default(RecoUtils.INSTANCE, reminderItemTypeList, false, 2, null)) {
                                    item4.getUniqueId();
                                    String uniqueId3 = item4.getUniqueId();
                                    Intrinsics.areEqual(uniqueId3 == null ? "" : uniqueId3, uniqueId);
                                    String uniqueId4 = item4.getUniqueId();
                                    if (uniqueId4 == null) {
                                        uniqueId4 = "";
                                    }
                                    if (Intrinsics.areEqual(uniqueId4, uniqueId)) {
                                        view2.getType();
                                        view.getType();
                                        ((ArrayList) objectRef.element).add(Integer.valueOf(i10));
                                        item = item4;
                                        z11 = true;
                                    }
                                }
                            }
                            i12 = i13;
                        }
                    }
                } else {
                    it2 = it2;
                }
                i10 = i11;
                it2 = it2;
                obj = null;
            }
            z10 = z11;
        }
        if (z10) {
            if (item != null) {
                item.getmTitle();
            }
            if (item != null) {
                new RecoUtils().dismissReco(item);
            }
            ((ArrayList) objectRef.element).size();
            kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.aXYSYCVY(), null, null, new AnonymousClass3(objectRef, this, null), 3, null);
        }
        callback.invoke(Boolean.valueOf(z10));
    }

    @Override // net.one97.storefront.client.internal.SFFluxActions
    @ExcludeFromJacocoGeneratedReport
    public void resetSfWidgetState() {
        SFLifeCycleDataModel sFLifeCycleDataModel;
        SFRVHybridAdapter<?> rvadapter;
        if (this.lifecycleModel == null || (sFLifeCycleDataModel = getLifecycleModel$storefront_release().get()) == null || (rvadapter = sFLifeCycleDataModel.getRvadapter()) == null) {
            return;
        }
        rvadapter.resetWidgetState();
    }

    @Override // net.one97.storefront.client.internal.SFFluxActions
    public void resetWalkthorugh() {
        SfTooltipManager sfTooltipManager = getSfTooltipManager();
        if (sfTooltipManager != null) {
            sfTooltipManager.resetTooltipOnBGFG();
        }
    }

    public final void setAPIHitInProgress$storefront_release(boolean z10) {
        this.isAPIHitInProgress = z10;
    }

    public final void setDataObserver$storefront_release(SFDataObserver sFDataObserver) {
        this.dataObserver = sFDataObserver;
    }

    public final void setDirectRenderingEnabled(boolean isDirectRenderingEnabled) {
        this.isDirectRenderingEnabled = isDirectRenderingEnabled;
    }

    @Override // net.one97.storefront.client.SFContainer
    @Deprecated(message = "Please pass this value in VRequestModel() , while creating SF Container", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public void setForcedStorefrontUIType(String storefrontUiType) {
        SFContainerModel sFContainerModel = this.sfInitiateModel;
        VRequestModel vRequestModel = sFContainerModel.getVRequestModel();
        if (vRequestModel == null) {
            vRequestModel = new VRequestModel(null, false, null, null, 15, null);
        }
        sFContainerModel.setVRequestModel(vRequestModel);
        VRequestModel vRequestModel2 = this.sfInitiateModel.getVRequestModel();
        if (vRequestModel2 != null) {
            vRequestModel2.setForcedStoreFrontUiType(storefrontUiType);
        }
    }

    @Override // net.one97.storefront.client.SFContainer
    @ExcludeFromJacocoGeneratedReport
    public SFContainer setLifecycleComponents(SFLifeCycleDataModel sfLifeCycleDataModel) {
        SFRVHybridAdapter<?> rvadapter;
        CustomAction customAction;
        PerfCustomizationListener perfCustomListener;
        SFRVHybridAdapter<?> rvadapter2;
        Intrinsics.checkNotNullParameter(sfLifeCycleDataModel, "sfLifeCycleDataModel");
        logD$storefront_release("setLifecycleComponents called");
        sfLifeCycleDataModel.registerGAListener$storefront_release(this.sfInitiateModel, new Function0() { // from class: net.one97.storefront.client.internal.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(SFContainerImpl.setLifecycleComponents$lambda$11$lambda$10(this.njNibPNp));
            }
        });
        VRequestModel verticalRequestModel$storefront_release = getVerticalRequestModel$storefront_release();
        if (verticalRequestModel$storefront_release != null && verticalRequestModel$storefront_release.getFlavourBypassAllowed() && (rvadapter2 = sfLifeCycleDataModel.getRvadapter()) != null) {
            rvadapter2.setV2Multiplier(97);
        }
        sfLifeCycleDataModel.registerStorefrontDataProvider$storefront_release(this);
        sfLifeCycleDataModel.getLifecycleOwner().getLifecycle().eszJ2B0a(new SFClientLifecycleObserver(this));
        setLifecycleModel$storefront_release(new WeakReference<>(sfLifeCycleDataModel));
        final SFLifeCycleDataModel sFLifeCycleDataModel = getLifecycleModel$storefront_release().get();
        if (sFLifeCycleDataModel != null) {
            this.renderLiveData.observe(sFLifeCycleDataModel.getLifecycleOwner(), new RNKsLmd() { // from class: net.one97.storefront.client.internal.SFContainerImpl$setLifecycleComponents$2$1
                @Override // androidx.lifecycle.RNKsLmd
                public void onChanged(Pair<SanitizedResponseModel, ? extends Function0<Unit>> dataAndCallbackPair) {
                    Intrinsics.checkNotNullParameter(dataAndCallbackPair, "dataAndCallbackPair");
                    this.this$0.logD$storefront_release("Rendering command recieved from renderLiveData");
                    this.this$0.renderUI(sFLifeCycleDataModel, dataAndCallbackPair.getFirst(), dataAndCallbackPair.getSecond());
                }
            });
        }
        this.fluxManager.subscribe();
        SFLifeCycleDataModel sFLifeCycleDataModel2 = getLifecycleModel$storefront_release().get();
        SFPreInflateLayoutManager preLayoutManager = (sFLifeCycleDataModel2 == null || (rvadapter = sFLifeCycleDataModel2.getRvadapter()) == null || (customAction = rvadapter.getCustomAction()) == null || (perfCustomListener = customAction.getPerfCustomListener()) == null) ? null : perfCustomListener.getPerformanceManager();
        if (preLayoutManager != null) {
            preLayoutManager.setLayoutTypeQuantityMap(this.sfPreInflateLayoutManagerMap);
        }
        SFRVHybridAdapter<?> rvadapter3 = sfLifeCycleDataModel.getRvadapter();
        CustomAction customAction2 = rvadapter3.getCustomAction();
        if (customAction2 != null && customAction2.getSfJankManagerEnabled()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                CustomActionHelper customActionHelper = CustomActionHelper.INSTANCE;
                RecyclerView recyclerView = rvadapter3.getRecyclerView();
                Activity hostActivity = customActionHelper.getHostActivity(recyclerView != null ? recyclerView.getContext() : null, rvadapter3.getCustomAction());
                Intrinsics.checkNotNull(hostActivity);
                RecyclerView recyclerView2 = rvadapter3.getRecyclerView();
                Intrinsics.checkNotNull(recyclerView2);
                this.jankStatsManager = new JankStatsManager(hostActivity, recyclerView2);
                Result.m429constructorimpl(Unit.INSTANCE);
                return this;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
        }
        return this;
    }

    public final void setLifecycleModel$storefront_release(WeakReference<SFLifeCycleDataModel> weakReference) {
        Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
        this.lifecycleModel = weakReference;
    }

    public final void setPreviousHomeResponse$storefront_release(HomeResponse homeResponse) {
        Long pageId;
        this.previousHomeResponse = homeResponse;
        this.fluxManager.setPageId((homeResponse == null || (pageId = homeResponse.getPageId()) == null) ? null : pageId.toString());
    }

    public final void setPreviousSanitizeModel$storefront_release(SanitizedResponseModel sanitizedResponseModel) {
        String dataParsingUIType;
        this.previousSanitizeModel = sanitizedResponseModel;
        if (sanitizedResponseModel == null || (dataParsingUIType = sanitizedResponseModel.getDataParsingUIType()) == null) {
            dataParsingUIType = "v1";
        }
        this.storeFrontUiType = dataParsingUIType;
    }

    public final void setRefreshableApiEnabled$storefront_release(boolean z10) {
        this.isRefreshableApiEnabled = z10;
    }

    public final void setSFFlavour$storefront_release(String flavour) {
        Intrinsics.checkNotNullParameter(flavour, "flavour");
        this.sfFlavour = flavour;
    }

    public final void setSfPreInflateLayoutManagerMap(HashMap<String, SFPerfEntrymodel> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.sfPreInflateLayoutManagerMap = map;
    }

    @Override // net.one97.storefront.client.SFContainer
    public boolean showRatingPopup(FragmentActivity hostActivity) {
        LinkedHashMap<Integer, IWidgetProvider> sfWidgets;
        IWidgetProvider iWidgetProvider;
        SFRVHybridAdapter<?> rvadapter;
        SFRVHybridAdapter<?> rvadapter2;
        SFRVHybridAdapter<?> rvadapter3;
        RecyclerView recyclerView;
        if (this.lifecycleModel != null) {
            SFLifeCycleDataModel sFLifeCycleDataModel = getLifecycleModel$storefront_release().get();
            SanitizedResponseModel sanitizedResponseModel = this.previousSanitizeModel;
            if (sanitizedResponseModel != null && (sfWidgets = sanitizedResponseModel.getSfWidgets()) != null && (iWidgetProvider = sfWidgets.get(106)) != null) {
                logD$storefront_release("showRatingPopup() called view = " + iWidgetProvider);
                CustomAction customAction = null;
                if (hostActivity == null) {
                    Activity hostActivity2 = CustomActionHelper.INSTANCE.getHostActivity((sFLifeCycleDataModel == null || (recyclerView = sFLifeCycleDataModel.getRecyclerView()) == null) ? null : recyclerView.getContext(), (sFLifeCycleDataModel == null || (rvadapter3 = sFLifeCycleDataModel.getRvadapter()) == null) ? null : rvadapter3.getCustomAction());
                    hostActivity = hostActivity2 instanceof FragmentActivity ? (FragmentActivity) hostActivity2 : null;
                    if (hostActivity == null) {
                        return false;
                    }
                }
                IGAHandlerListener gaListener = (sFLifeCycleDataModel == null || (rvadapter2 = sFLifeCycleDataModel.getRvadapter()) == null) ? null : rvadapter2.getGaListener();
                if (sFLifeCycleDataModel != null && (rvadapter = sFLifeCycleDataModel.getRvadapter()) != null) {
                    customAction = rvadapter.getCustomAction();
                }
                SFWidget widget = iWidgetProvider.getWidget(hostActivity, gaListener, customAction);
                if (widget == null) {
                    return false;
                }
                widget.showWidget(new HashMap<>());
                return true;
            }
        }
        return false;
    }

    @Override // net.one97.storefront.client.SFContainer
    public void strictCacheMode(boolean strictCacheModeEnabled) {
        this.strictCacheModeEnabled = strictCacheModeEnabled;
    }

    @Override // net.one97.storefront.client.SFContainer
    public boolean updateInitModel(SFContainerModel sfContainerModel) {
        Intrinsics.checkNotNullParameter(sfContainerModel, "sfContainerModel");
        if (StringUtils.isEmpty(sfContainerModel.getVerticalSFUrl())) {
            LogUtils.e(INSTANCE.getTAG(), "updateInitModel: Vertical URL is mandatory not updating");
            return false;
        }
        LogUtils.e(INSTANCE.getTAG(), "updateInitModel: Vertical URL updating from " + this.sfInitiateModel.getVerticalSFUrl() + " to " + sfContainerModel.getVerticalSFUrl());
        this.sfInitiateModel.setVerticalSFUrl(sfContainerModel.getVerticalSFUrl());
        return true;
    }

    public final void updateViewStateAndReload$storefront_release(SFLifeCycleDataModel lifecycleModel, View view, String itemTag, int index) {
        Intrinsics.checkNotNullParameter(lifecycleModel, "lifecycleModel");
        Intrinsics.checkNotNullParameter(view, "view");
        HashMap<Object, Object> stateMap = view.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
        stateMap.put(SFConstants.ITEM_TAG_UPDATE, itemTag);
        HashMap<Object, Object> stateMap2 = view.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap2, "getStateMap(...)");
        stateMap2.put(SFConstants.LEVEL_UP_EVENT_FLUX_FIRED, Boolean.TRUE);
        LevelUpUtils.INSTANCE.print("view.externalConfig  == " + view.getExternalConfig());
        if (view.getExternalConfig() != null) {
            view.setRequireExternalItems(true);
            view.setExternalState(View.ExternalProcessingState.NONE);
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(lifecycleModel.getLifecycleOwner()), null, null, new SFContainerImpl$updateViewStateAndReload$1(index, this, itemTag, lifecycleModel, null), 3, null);
    }

    @Override // net.one97.storefront.client.SFContainer
    public void writeStoreFrontCacheResponse(Context context, HomeResponse response, String sfUrl) {
        SFContainerCacheManager sFContainerCacheManager = this.sfContainerCacheMgr;
        if (sFContainerCacheManager != null) {
            sFContainerCacheManager.writeStoreFrontCacheResponse(context, response, sfUrl);
        }
    }

    @Override // net.one97.storefront.client.SFContainer
    public void getSanitizedResponse(HomeResponse response, boolean isCacheResponse, QLaNltKD coroutineScope) {
        getSanitizedResponse(response, isCacheResponse, true, coroutineScope);
    }

    @Override // net.one97.storefront.client.internal.SFManagerLifeCycleListener
    public void onPause() {
    }

    @Override // net.one97.storefront.client.internal.SFManagerLifeCycleListener
    public void onResume() {
    }
}
