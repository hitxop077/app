package net.one97.storefront.view.fragment;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.network.CJRCommonNetworkCall;
import easypay.manager.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.client.SFContainer;
import net.one97.storefront.client.SFContainerModel;
import net.one97.storefront.client.SFDataObserver;
import net.one97.storefront.client.SFInitEventModel;
import net.one97.storefront.client.SFLifeCycleDataModel;
import net.one97.storefront.client.SFManager;
import net.one97.storefront.client.SFRVAdapterV2;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.client.SFUIType;
import net.one97.storefront.client.VRequestModel;
import net.one97.storefront.client.internal.SFContainerImpl;
import net.one97.storefront.common.NetworkUtils;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.IVerticalPopUpListener;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.modal.SanitizedResponseModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.network.RequestType;
import net.one97.storefront.utils.FileUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.UrlUtils;
import net.one97.storefront.view.activity.SFSliderActivity;
import net.one97.storefront.view.util.DebugToastUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.view.viewmodel.SFSliderBaseViewModel;
import net.one97.storefront.widgets.HidingScrollListener;
import net.one97.storefront.widgets.blueprints.IStaticWidget;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.smarticongrid.view.FloatingNavigationBottomView;
import net.one97.storefront.widgets.component.smarticongrid.view.FloatingNavigationView;
import net.one97.storefront.widgets.component.smarticongrid.view.ScrollIndicatorView;
import net.one97.storefront.widgets.component.tooltip.TooltipViewProvider;
import net.one97.storefront.widgets.providers.BaseWidgetProvider;
import net.one97.storefront.widgets.providers.RatingPaytmWidgetProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\r\b'\u0018\u0000 Ç\u00012\u00020\u00012\u00020\u0002:\u0002Ç\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J.\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u001c\u001a\u00020\t2\"\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017j\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019`\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010'\u001a\u0004\u0018\u00010\u001e2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J5\u0010)\u001a\u0004\u0018\u00010\u00192\"\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017j\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019`\u001aH\u0002¢\u0006\u0004\b)\u0010*J3\u0010+\u001a\u00020\t2\"\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017j\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0019`\u001aH\u0002¢\u0006\u0004\b+\u0010\u001dJ!\u00100\u001a\u00020 2\u0006\u0010-\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101J!\u00105\u001a\u00020 2\u0006\u00102\u001a\u00020,2\b\u00104\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\t2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\b9\u0010:J'\u0010?\u001a\u00020\t2\u0006\u00108\u001a\u0002072\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\t2\u0006\u00108\u001a\u000207H\u0002¢\u0006\u0004\bA\u0010:J\u0017\u0010D\u001a\u00020\t2\u0006\u0010C\u001a\u00020BH\u0014¢\u0006\u0004\bD\u0010EJ\u0019\u0010G\u001a\u00020\t2\b\u0010F\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bG\u0010EJ!\u0010H\u001a\u00020\t2\u0006\u00108\u001a\u0002072\b\u0010F\u001a\u0004\u0018\u00010BH\u0017¢\u0006\u0004\bH\u0010IJ6\u0010J\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\nH\u0094@¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bL\u0010MJ\u0011\u0010O\u001a\u0004\u0018\u00010NH\u0014¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\tH\u0004¢\u0006\u0004\bQ\u0010\u0004J\u0012\u0010R\u001a\u0004\u0018\u00010\u001eH\u0094@¢\u0006\u0004\bR\u0010SJU\u0010[\u001a\u00020\t2\u0006\u0010T\u001a\u00020#2$\b\u0002\u0010W\u001a\u001e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0Uj\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#`V2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010YH\u0014¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020 H\u0014¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\tH$¢\u0006\u0004\b_\u0010\u0004J\u000f\u0010`\u001a\u00020\tH$¢\u0006\u0004\b`\u0010\u0004J\u000f\u0010a\u001a\u00020\tH$¢\u0006\u0004\ba\u0010\u0004J\u000f\u0010b\u001a\u00020\tH$¢\u0006\u0004\bb\u0010\u0004J\u000f\u0010c\u001a\u00020\tH$¢\u0006\u0004\bc\u0010\u0004J\u000f\u0010d\u001a\u00020 H$¢\u0006\u0004\bd\u0010^J\u000f\u0010f\u001a\u00020eH$¢\u0006\u0004\bf\u0010gJ\u0013\u0010i\u001a\u0006\u0012\u0002\b\u00030hH\u0014¢\u0006\u0004\bi\u0010jJ\u000f\u0010k\u001a\u00020\rH$¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020 H\u0014¢\u0006\u0004\bm\u0010^J\u000f\u0010n\u001a\u00020 H\u0014¢\u0006\u0004\bn\u0010^J\u000f\u0010o\u001a\u00020 H\u0014¢\u0006\u0004\bo\u0010^J\u000f\u0010p\u001a\u00020 H&¢\u0006\u0004\bp\u0010^J\u000f\u0010q\u001a\u00020 H&¢\u0006\u0004\bq\u0010^J\u000f\u0010s\u001a\u00020rH\u0014¢\u0006\u0004\bs\u0010tJ\u000f\u0010u\u001a\u00020#H\u0014¢\u0006\u0004\bu\u0010vJ\u0019\u0010x\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010Y\u0018\u00010wH\u0014¢\u0006\u0004\bx\u0010yJ\u0011\u0010z\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\bz\u0010{J\u0011\u0010|\u001a\u0004\u0018\u00010,H\u0014¢\u0006\u0004\b|\u0010{J\u0011\u0010~\u001a\u0004\u0018\u00010}H\u0014¢\u0006\u0004\b~\u0010\u007fJ\u001c\u0010\u0080\u0001\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u001c\u0010\u0082\u0001\u001a\u00020\t2\b\u0010/\u001a\u0004\u0018\u00010.H\u0014¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001e\u0010\u0085\u0001\u001a\u000f\u0012\u000b\u0012\t\u0012\u0004\u0012\u0002070\u0084\u00010wH\u0014¢\u0006\u0005\b\u0085\u0001\u0010yJ\u0015\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0015¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J&\u0010\u008b\u0001\u001a\u0004\u0018\u0001072\u0007\u0010\u0089\u0001\u001a\u00020\u00182\u0007\u0010\u008a\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\t2\u0007\u0010\u008d\u0001\u001a\u00020 H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0011\u0010\u0090\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b\u0090\u0001\u0010^J\u0011\u0010\u0091\u0001\u001a\u00020\tH\u0016¢\u0006\u0005\b\u0091\u0001\u0010\u0004J\u0015\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u0001H\u0014¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J\u0011\u0010\u0095\u0001\u001a\u00020\tH\u0016¢\u0006\u0005\b\u0095\u0001\u0010\u0004J\u000f\u0010\u0096\u0001\u001a\u00020 ¢\u0006\u0005\b\u0096\u0001\u0010^J%\u0010\u0096\u0001\u001a\u00020 2\u0013\u0010\u0097\u0001\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\n0U¢\u0006\u0006\b\u0096\u0001\u0010\u0098\u0001J\u000f\u0010\u0099\u0001\u001a\u00020 ¢\u0006\u0005\b\u0099\u0001\u0010^J\u0011\u0010\u009a\u0001\u001a\u00020 H\u0014¢\u0006\u0005\b\u009a\u0001\u0010^J\u001d\u0010\u009c\u0001\u001a\u00020 2\t\u0010\u009b\u0001\u001a\u0004\u0018\u00010BH\u0014¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001b\u0010\u009f\u0001\u001a\u00020\t2\u0007\u0010\u009e\u0001\u001a\u00020#H\u0004¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u0011\u0010¡\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b¡\u0001\u0010^J\u0011\u0010¢\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b¢\u0001\u0010^J\u0011\u0010£\u0001\u001a\u00020 H\u0016¢\u0006\u0005\b£\u0001\u0010^R(\u0010¤\u0001\u001a\u00020#8\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0005\b¦\u0001\u0010v\"\u0006\b§\u0001\u0010 \u0001R*\u0010©\u0001\u001a\u00020\u001e2\u0007\u0010¨\u0001\u001a\u00020\u001e8\u0004@BX\u0084.¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R&\u0010$\u001a\u00020#8\u0004@\u0004X\u0084.¢\u0006\u0016\n\u0005\b$\u0010¥\u0001\u001a\u0005\b\u00ad\u0001\u0010v\"\u0006\b®\u0001\u0010 \u0001R\u0019\u0010¯\u0001\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¯\u0001\u0010¥\u0001R\u0019\u0010°\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0019\u0010²\u0001\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R*\u0010µ\u0001\u001a\u00030´\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001R\"\u0010¼\u0001\u001a\u000b\u0012\u0004\u0012\u000207\u0018\u00010»\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u0019\u0010¾\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010±\u0001R\u0019\u0010¿\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010±\u0001R#\u0010Ã\u0001\u001a\u0006\u0012\u0002\b\u00030h8DX\u0084\u0084\u0002¢\u0006\u000f\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0005\bÂ\u0001\u0010jR\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u0016\u0010Æ\u0001\u001a\u00020 8DX\u0084\u0004¢\u0006\u0007\u001a\u0005\bÆ\u0001\u0010^¨\u0006È\u0001"}, d2 = {"Lnet/one97/storefront/view/fragment/SFBaseFragment;", "Lsd/HicDZW;", "Lnet/one97/storefront/widgets/component/tooltip/TooltipViewProvider;", "<init>", "()V", "Lkotlinx/coroutines/QLaNltKD;", "uiCoroutineScope", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "triggerFirstRendering", "(Lkotlinx/coroutines/QLaNltKD;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnet/one97/storefront/client/SFDataObserver;", "verticalDataObserver", "getLocalObserver", "(Lnet/one97/storefront/client/SFDataObserver;)Lnet/one97/storefront/client/SFDataObserver;", "Lnet/one97/storefront/modal/SanitizedResponseModel;", "data", "Lnet/one97/storefront/network/RequestType;", "requestType", "hideLoaderSmartly", "(Lnet/one97/storefront/modal/SanitizedResponseModel;Lnet/one97/storefront/network/RequestType;)V", "Ljava/util/LinkedHashMap;", "", "Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;", "Lkotlin/collections/LinkedHashMap;", "sfWidgets", "setHeader", "(Ljava/util/LinkedHashMap;)V", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "sfResponse", "", "isValidSFResponse", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;)Z", "", "url", "Landroid/content/Context;", "context", "getLastSuccessVolleyResponse", "(Ljava/lang/String;Landroid/content/Context;)Lnet/one97/storefront/view/viewmodel/HomeResponse;", "handlePopupWidgets", "(Ljava/util/LinkedHashMap;)Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;", "handleNonRVWidgets", "Landroid/widget/LinearLayout;", "floatinNavVG", "Lnet/one97/storefront/widgets/blueprints/IStaticWidget;", "floatingNavigationView", "addOrUpdateView", "(Landroid/widget/LinearLayout;Lnet/one97/storefront/widgets/blueprints/IStaticWidget;)Z", "scrollIndicatorContainer", "Lnet/one97/storefront/widgets/component/smarticongrid/view/ScrollIndicatorView;", "scrollIndicatorView", "addIndicatorView", "(Landroid/widget/LinearLayout;Lnet/one97/storefront/widgets/component/smarticongrid/view/ScrollIndicatorView;)Z", "Landroid/view/View;", SFConstants.VIEW, "hideView", "(Landroid/view/View;)V", "", "yTranslation", "Landroid/view/animation/Interpolator;", "interpolator", "translateView", "(Landroid/view/View;FLandroid/view/animation/Interpolator;)V", "showView", "Landroid/os/Bundle;", "arguments", "processArguments", "(Landroid/os/Bundle;)V", "savedInstanceState", "onCreate", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "triggerPrefetchedResponseRendering", "(Lkotlinx/coroutines/QLaNltKD;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enableCoachMarks", "(Lnet/one97/storefront/network/RequestType;Lnet/one97/storefront/modal/SanitizedResponseModel;)V", "Lnet/one97/storefront/listeners/IVerticalPopUpListener;", "getPopupObject", "()Lnet/one97/storefront/listeners/IVerticalPopUpListener;", "closeSlider", "getBundleData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verticalUrl", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", SFAsyncDataSourceManager.DESTINATION_HEADER, "coroutineScope", "Lnet/one97/storefront/client/SFInitEventModel;", "sfInitEventModel", "getStoreFrontReponseFromUrl", "(Ljava/lang/String;Ljava/util/HashMap;Lkotlinx/coroutines/QLaNltKD;Lnet/one97/storefront/client/SFInitEventModel;)V", "isCacheEnabled", "()Z", "showLoader", "hideLoader", "showNoNetwork", "hideNoNetwork", "showErrorLayout", "isLoaderVisible", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "getVerticalAdapter", "()Lnet/one97/storefront/client/SFRVHybridAdapter;", "getDataObserver", "()Lnet/one97/storefront/client/SFDataObserver;", "isCacheDelayEnabled", "canHandleRender", "isSmartLoaderEnabled", "isHeaderSFSupported", "onBackPressSFSupported", "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "getVerticalId", "()Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "getSFUrl", "()Ljava/lang/String;", "Lkotlin/Function0;", "getSFInitModelProvider", "()Lkotlin/jvm/functions/Function0;", "getFloatingNavContainer", "()Landroid/widget/LinearLayout;", "getScrollIndicatorContainer", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "showScrollIndicator", "(Lnet/one97/storefront/widgets/component/smarticongrid/view/ScrollIndicatorView;)V", "showFloatingTab", "(Lnet/one97/storefront/widgets/blueprints/IStaticWidget;)V", "Ljava/util/ArrayList;", "getAdObstructions", "Lnet/one97/storefront/client/SFUIType;", "forceUIType", "()Lnet/one97/storefront/client/SFUIType;", "widgetType", "position", "getTooltipView", "(II)Landroid/view/View;", "wasWalkthroughComplete", "onWalkthroughSessionComplete", "(Z)V", "isVerticalScreenActiveToShowTooltip", "prepareForWalkthroughStart", "Lnet/one97/storefront/client/VRequestModel;", "getCustomVerticalRequestModel", "()Lnet/one97/storefront/client/VRequestModel;", "onResume", "showMenuItems", "dataMap", "(Ljava/util/HashMap;)Z", "showRatingPopup", "shouldHandleViewsInitialization", "fragArguments", "isSFMenuData", "(Landroid/os/Bundle;)Z", "name", "setScreenName", "(Ljava/lang/String;)V", "isRVAnimationDisabled", "isDarkModeSupported", "isCurvyV3DesignEnabled", "deeplink", "Ljava/lang/String;", "getDeeplink", "setDeeplink", "value", "preFetchedData", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "getPreFetchedData", "()Lnet/one97/storefront/view/viewmodel/HomeResponse;", "getUrl", "setUrl", "screenName", "deeplinkCacheEnabled", "Z", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "Lnet/one97/storefront/client/SFContainer;", "sfManagerService", "Lnet/one97/storefront/client/SFContainer;", "getSfManagerService", "()Lnet/one97/storefront/client/SFContainer;", "setSfManagerService", "(Lnet/one97/storefront/client/SFContainer;)V", "", "pageObstructionList", "Ljava/util/List;", "isValidResponse", "isResponseFromCache", "adapter$delegate", "Lkotlin/Lazy;", "getAdapter", "adapter", "previousFloatingNav", "Lnet/one97/storefront/widgets/blueprints/IStaticWidget;", "isDeeplinkInitialized", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SFBaseFragment extends p562sd.HicDZW implements TooltipViewProvider {
    public static final long CACHE_INIT_DELAY = 400;
    public static final int MIN_WIDGETS_FOR_LOADER = 1;
    public static final String TAG = "SFBaseFragment";

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.fragment.Jg4Z0Io9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.njNibPNp.getVerticalAdapter();
        }
    });
    protected String deeplink;
    private boolean deeplinkCacheEnabled;
    private boolean isResponseFromCache;
    private boolean isValidResponse;
    private List<? extends View> pageObstructionList;
    private HomeResponse preFetchedData;
    private IStaticWidget previousFloatingNav;
    private String screenName;
    protected SFContainer sfManagerService;
    protected String url;
    private CJRCommonNetworkCall.VerticalId verticalId;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: net.one97.storefront.view.fragment.SFBaseFragment$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.fragment.SFBaseFragment$onViewCreated$2", f = "SFBaseFragment.kt", i = {}, l = {217}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: net.one97.storefront.view.fragment.SFBaseFragment$onViewCreated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "net.one97.storefront.view.fragment.SFBaseFragment$onViewCreated$2$1", f = "SFBaseFragment.kt", i = {}, l = {Constants.EASY_PAY_MINIMIZE_ASSIST, Constants.EASY_PAY_MINIMIZE_ASSIST, Constants.EASY_PAY_GENERIC_CALLBACK, 226, 226}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $$this$launch;
            int label;
            final /* synthetic */ SFBaseFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SFBaseFragment sFBaseFragment, kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = sFBaseFragment;
                this.$$this$launch = qLaNltKD;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$$this$launch, continuation);
            }

            /* JADX WARN: Code duplicated, block: B:33:0x007a  */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
            
                if (((kotlin.jvm.functions.Function1) r8).invoke(r7) == r0) goto L38;
             */
            /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
            
                if (((kotlin.jvm.functions.Function1) r8).invoke(r7) == r0) goto L38;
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
                    r2 = 5
                    r3 = 4
                    r4 = 3
                    r5 = 2
                    r6 = 1
                    if (r1 == 0) goto L30
                    if (r1 == r6) goto L2c
                    if (r1 == r5) goto L28
                    if (r1 == r4) goto L24
                    if (r1 == r3) goto L20
                    if (r1 != r2) goto L18
                    goto L28
                L18:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r0)
                    throw r8
                L20:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L87
                L24:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L72
                L28:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L92
                L2c:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L4c
                L30:
                    kotlin.ResultKt.throwOnFailure(r8)
                    net.one97.storefront.view.fragment.SFBaseFragment r8 = r7.this$0
                    net.one97.storefront.view.viewmodel.HomeResponse r8 = net.one97.storefront.view.fragment.SFBaseFragment.access$getPreFetchedData$p(r8)
                    if (r8 == 0) goto L57
                    net.one97.storefront.view.fragment.SFBaseFragment r8 = r7.this$0
                    kotlinx.coroutines.QLaNltKD r1 = r7.$$this$launch
                    net.one97.storefront.view.viewmodel.HomeResponse r2 = r8.getPreFetchedData()
                    r7.label = r6
                    java.lang.Object r8 = r8.triggerPrefetchedResponseRendering(r1, r2, r7)
                    if (r8 != r0) goto L4c
                    goto L91
                L4c:
                    kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
                    r7.label = r5
                    java.lang.Object r8 = r8.invoke(r7)
                    if (r8 != r0) goto L92
                    goto L91
                L57:
                    net.one97.storefront.view.fragment.SFBaseFragment r8 = r7.this$0
                    boolean r8 = r8.shouldHandleViewsInitialization()
                    if (r8 != 0) goto L92
                    net.one97.storefront.view.fragment.SFBaseFragment r8 = r7.this$0
                    boolean r8 = r8.isCacheDelayEnabled()
                    if (r8 == 0) goto L72
                    r7.label = r4
                    r4 = 400(0x190, double:1.976E-321)
                    java.lang.Object r8 = kotlinx.coroutines.VX4rr.aXYSYCVY(r4, r7)
                    if (r8 != r0) goto L72
                    goto L91
                L72:
                    net.one97.storefront.view.fragment.SFBaseFragment r8 = r7.this$0
                    boolean r8 = r8.canHandleRender()
                    if (r8 != 0) goto L92
                    net.one97.storefront.view.fragment.SFBaseFragment r8 = r7.this$0
                    kotlinx.coroutines.QLaNltKD r1 = r7.$$this$launch
                    r7.label = r3
                    java.lang.Object r8 = net.one97.storefront.view.fragment.SFBaseFragment.access$triggerFirstRendering(r8, r1, r7)
                    if (r8 != r0) goto L87
                    goto L91
                L87:
                    kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
                    r7.label = r2
                    java.lang.Object r8 = r8.invoke(r7)
                    if (r8 != r0) goto L92
                L91:
                    return r0
                L92:
                    kotlin.Unit r8 = kotlin.Unit.INSTANCE
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.view.fragment.SFBaseFragment.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = SFBaseFragment.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                kotlinx.coroutines.UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(SFBaseFragment.this, qLaNltKD, null);
                this.label = 1;
                if (kotlinx.coroutines.HicDZW.dUI84(ujGBKKwAXYSYCVY, anonymousClass1, this) == coroutine_suspended) {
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
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.fragment.SFBaseFragment$triggerFirstRendering$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.view.fragment.SFBaseFragment$triggerFirstRendering$2", f = "SFBaseFragment.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27872 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $uiCoroutineScope;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: net.one97.storefront.view.fragment.SFBaseFragment$triggerFirstRendering$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "net.one97.storefront.view.fragment.SFBaseFragment$triggerFirstRendering$2$1", f = "SFBaseFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ SFBaseFragment this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SFBaseFragment sFBaseFragment, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = sFBaseFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.hideLoader();
                this.this$0.showNoNetwork();
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27872(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super C27872> continuation) {
            super(1, continuation);
            this.$uiCoroutineScope = qLaNltKD;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SFBaseFragment.this.new C27872(this.$uiCoroutineScope, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SFContainer sFContainer;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (SFBaseFragment.this.isCacheEnabled() || SFBaseFragment.this.deeplinkCacheEnabled) {
                    SFContainer sfManagerService = SFBaseFragment.this.getSfManagerService();
                    SFBaseFragment sFBaseFragment = SFBaseFragment.this;
                    this.L$0 = sfManagerService;
                    this.label = 1;
                    Object bundleData = sFBaseFragment.getBundleData(this);
                    if (bundleData == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    sFContainer = sfManagerService;
                    obj = bundleData;
                } else if (NetworkUtils.isNetworkAvailable(SFBaseFragment.this.getContext())) {
                    SFContainer.DefaultImpls.getStoreFrontReponse$default(SFBaseFragment.this.getSfManagerService(), null, this.$uiCoroutineScope, 1, null);
                } else {
                    kotlinx.coroutines.Lx1jI.zDWsfFRp(this.$uiCoroutineScope, null, null, new AnonymousClass1(SFBaseFragment.this, null), 3, null);
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sFContainer = (SFContainer) this.L$0;
            ResultKt.throwOnFailure(obj);
            sFContainer.getSanitizedResponse((HomeResponse) obj, true, this.$uiCoroutineScope);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27872) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.fragment.SFBaseFragment$triggerPrefetchedResponseRendering$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "net.one97.storefront.view.fragment.SFBaseFragment$triggerPrefetchedResponseRendering$2", f = "SFBaseFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C27882 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Object $data;
        final /* synthetic */ kotlinx.coroutines.QLaNltKD $uiCoroutineScope;
        int label;
        final /* synthetic */ SFBaseFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C27882(Object obj, SFBaseFragment sFBaseFragment, kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super C27882> continuation) {
            super(1, continuation);
            this.$data = obj;
            this.this$0 = sFBaseFragment;
            this.$uiCoroutineScope = qLaNltKD;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C27882(this.$data, this.this$0, this.$uiCoroutineScope, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$data instanceof HomeResponse) {
                this.this$0.getSfManagerService().getSanitizedResponse((HomeResponse) this.$data, false, this.$uiCoroutineScope);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C27882) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final boolean addIndicatorView(LinearLayout scrollIndicatorContainer, ScrollIndicatorView scrollIndicatorView) {
        if (scrollIndicatorView == null) {
            scrollIndicatorContainer.setVisibility(8);
            return false;
        }
        scrollIndicatorContainer.setVisibility(0);
        scrollIndicatorContainer.addView(scrollIndicatorView.getView());
        return true;
    }

    private final boolean addOrUpdateView(LinearLayout floatinNavVG, IStaticWidget floatingNavigationView) {
        if (floatingNavigationView == null) {
            this.previousFloatingNav = null;
            floatinNavVG.setVisibility(8);
            return false;
        }
        floatinNavVG.setVisibility(0);
        IStaticWidget iStaticWidget = this.previousFloatingNav;
        if (iStaticWidget == null) {
            this.previousFloatingNav = floatingNavigationView;
            floatinNavVG.addView(floatingNavigationView.getView());
            return true;
        }
        if (iStaticWidget == null) {
            return true;
        }
        iStaticWidget.updateWidget(floatingNavigationView);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ArrayList getAdObstructions$lambda$15() {
        return new ArrayList();
    }

    public static /* synthetic */ Object getBundleData$suspendImpl(SFBaseFragment sFBaseFragment, Continuation<? super HomeResponse> continuation) {
        HomeResponse homeResponse;
        Context context = sFBaseFragment.getContext();
        HomeResponse lastSuccessVolleyResponse = context != null ? sFBaseFragment.getLastSuccessVolleyResponse(sFBaseFragment.getUrl(), context) : null;
        if (sFBaseFragment.isValidSFResponse(lastSuccessVolleyResponse)) {
            return lastSuccessVolleyResponse;
        }
        String lastPathSegment = Uri.parse(sFBaseFragment.getUrl()).getLastPathSegment();
        if (lastPathSegment != null) {
            homeResponse = (HomeResponse) FileUtils.readFromAsset(sFBaseFragment.getContext(), lastPathSegment + ".json", HomeResponse.class);
        } else {
            homeResponse = null;
        }
        if (sFBaseFragment.isValidSFResponse(homeResponse)) {
            return homeResponse;
        }
        return null;
    }

    private final HomeResponse getLastSuccessVolleyResponse(String url, Context context) {
        return getSfManagerService().getStoreFrontCacheResponse(context, url);
    }

    private final SFDataObserver getLocalObserver(final SFDataObserver verticalDataObserver) {
        return new SFDataObserver() { // from class: net.one97.storefront.view.fragment.SFBaseFragment.getLocalObserver.1
            @Override // net.one97.storefront.client.SFDataObserver
            public boolean isAutoRenderEnabled() {
                return verticalDataObserver.isAutoRenderEnabled();
            }

            @Override // net.one97.storefront.client.SFDataObserver
            public void onRenderComplete(RequestType requestType, SanitizedResponseModel data) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(data, "data");
                this.hideNoNetwork();
                verticalDataObserver.onRenderComplete(requestType, data);
                if (NetworkUtils.isNetworkAvailable(this.getContext()) && requestType == RequestType.FRESH) {
                    SFContainer.DefaultImpls.getStoreFrontReponse$default(this.getSfManagerService(), null, androidx.lifecycle.IMpOqqn.eszJ2B0a(this), 1, null);
                }
                try {
                    this.hideLoaderSmartly(data, requestType);
                } catch (Exception e10) {
                    LogUtils.e(SFBaseFragment.TAG, "Error in hideLoaderSmartly during onRenderComplete", e10);
                    this.hideLoader();
                    this.enableCoachMarks(requestType, data);
                }
                this.handleNonRVWidgets(data.getSfWidgets());
            }

            @Override // net.one97.storefront.client.SFDataObserver
            public void onSanitizationFailure(RequestType requestType, Throwable error) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                super.onSanitizationFailure(requestType, error);
                verticalDataObserver.onSanitizationFailure(requestType, error);
                if (requestType == RequestType.FRESH) {
                    if (NetworkUtils.isNetworkAvailable(this.getContext())) {
                        SFContainer.DefaultImpls.getStoreFrontReponse$default(this.getSfManagerService(), null, androidx.lifecycle.IMpOqqn.eszJ2B0a(this), 1, null);
                        return;
                    } else {
                        this.hideLoader();
                        this.showNoNetwork();
                        return;
                    }
                }
                if (requestType != RequestType.REFRESH || this.isValidResponse) {
                    return;
                }
                this.hideLoader();
                this.showErrorLayout();
            }

            @Override // net.one97.storefront.client.SFDataObserver
            public void onSanitizationSuccess(RequestType requestType, SanitizedResponseModel data) {
                IVerticalPopUpListener popupObject;
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(data, "data");
                super.onSanitizationSuccess(requestType, data);
                verticalDataObserver.onSanitizationSuccess(requestType, data);
                this.isResponseFromCache = requestType == RequestType.FRESH;
                this.setHeader(data.getSfWidgets());
                this.isValidResponse = true;
                if (this.getPopupObject() != null && (popupObject = this.getPopupObject()) != null) {
                    popupObject.onPopupDataReceived(this.handlePopupWidgets(data.getSfWidgets()));
                }
                this.getSfManagerService().getTooltipManager().setTooltipViewProvider(this);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void getStoreFrontReponseFromUrl$default(SFBaseFragment sFBaseFragment, String str, HashMap map, kotlinx.coroutines.QLaNltKD qLaNltKD, SFInitEventModel sFInitEventModel, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStoreFrontReponseFromUrl");
        }
        if ((i10 & 2) != 0) {
            map = new HashMap();
        }
        if ((i10 & 4) != 0) {
            qLaNltKD = androidx.lifecycle.IMpOqqn.eszJ2B0a(sFBaseFragment);
        }
        if ((i10 & 8) != 0) {
            sFInitEventModel = null;
        }
        sFBaseFragment.getStoreFrontReponseFromUrl(str, map, qLaNltKD, sFInitEventModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleNonRVWidgets(LinkedHashMap<Integer, IWidgetProvider> sfWidgets) {
        IWidgetProvider iWidgetProvider = sfWidgets.get(104);
        SFWidget widget = iWidgetProvider != null ? iWidgetProvider.getWidget(getActivity(), getAdapter().getGaListener(), getAdapter().getCustomAction()) : null;
        showFloatingTab(widget instanceof IStaticWidget ? (IStaticWidget) widget : null);
        IWidgetProvider iWidgetProvider2 = sfWidgets.get(113);
        SFWidget widget2 = iWidgetProvider2 != null ? iWidgetProvider2.getWidget(getActivity(), getAdapter().getGaListener()) : null;
        showScrollIndicator(widget2 instanceof ScrollIndicatorView ? (ScrollIndicatorView) widget2 : null);
        ArrayList<View> arrayListInvoke = getAdObstructions().invoke();
        if (arrayListInvoke.isEmpty()) {
            return;
        }
        LinearLayout floatingNavContainer = getFloatingNavContainer();
        if (floatingNavContainer == null) {
            floatingNavContainer = null;
        }
        if (CollectionsKt.contains(arrayListInvoke, floatingNavContainer)) {
            SFUtils sFUtils = SFUtils.INSTANCE;
            LinearLayout floatingNavContainer2 = getFloatingNavContainer();
            sFUtils.setObstructionViewForTooltips(sfWidgets, CollectionsKt.arrayListOf(new Pair(104, floatingNavContainer2 != null ? floatingNavContainer2 : null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IWidgetProvider handlePopupWidgets(LinkedHashMap<Integer, IWidgetProvider> sfWidgets) {
        Iterator<Integer> it2 = sfWidgets.keySet().iterator();
        while (it2.hasNext()) {
            IWidgetProvider iWidgetProvider = sfWidgets.get(it2.next());
            if (!(iWidgetProvider instanceof BaseWidgetProvider)) {
                break;
            }
            BaseWidgetProvider baseWidgetProvider = (BaseWidgetProvider) iWidgetProvider;
            int widgetType = baseWidgetProvider.getWidgetType();
            if (widgetType == 101 || widgetType == 111 || widgetType == 109 || widgetType == 112 || (widgetType == 106 && !RatingPaytmWidgetProvider.isOnDemand(baseWidgetProvider.getView()))) {
                return iWidgetProvider;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLoaderSmartly(final SanitizedResponseModel data, final RequestType requestType) {
        final RecyclerView recyclerView = getRecyclerView();
        if (isLoaderVisible() && (recyclerView.getLayoutManager() instanceof LinearLayoutManager) && data.getRenderList().size() > 1 && isSmartLoaderEnabled()) {
            recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.storefront.view.fragment.SFBaseFragment.hideLoaderSmartly.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    RecyclerView.VI3TfJlk layoutManager = recyclerView.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    if (((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition() >= 1) {
                        recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        this.hideLoader();
                        this.enableCoachMarks(requestType, data);
                    }
                }
            });
        } else {
            hideLoader();
            enableCoachMarks(requestType, data);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideView(View view) {
        translateView(view, view.getMeasuredHeight() * 2, new AccelerateInterpolator(2.0f));
    }

    private final boolean isValidSFResponse(HomeResponse sfResponse) {
        if (sfResponse != null) {
            List<Page> page = sfResponse.getPage();
            if (page != null ? !page.isEmpty() : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHeader(LinkedHashMap<Integer, IWidgetProvider> sfWidgets) {
        IGAHandlerListener gaListener;
        net.one97.storefront.modal.sfcommon.View view = new net.one97.storefront.modal.sfcommon.View();
        if (sfWidgets.containsKey(107)) {
            IWidgetProvider iWidgetProvider = sfWidgets.get(107);
            if (iWidgetProvider instanceof BaseWidgetProvider) {
                view = ((BaseWidgetProvider) iWidgetProvider).getView();
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((SFSliderBaseViewModel) new KpPYc30(activity).eszJ2B0a(SFSliderBaseViewModel.class)).getHeaderLiveData().setValue(view);
            if (this.isResponseFromCache) {
                return;
            }
            List<Item> items = view.getItems();
            if ((items != null ? items.size() : 0) <= 0 || (gaListener = getAdapter().getGaListener()) == null) {
                return;
            }
            Item item = view.getItems().get(0);
            item.setmIsFollowing(Boolean.TRUE);
            gaListener.fireImpression(item, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showView(View view) {
        translateView(view, 0.0f, new DecelerateInterpolator());
    }

    private final void translateView(View view, float yTranslation, Interpolator interpolator) {
        view.animate().translationY(yTranslation).setInterpolator(interpolator).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object triggerFirstRendering(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Function1<? super Continuation<? super Unit>, ? extends Object>> continuation) {
        return new C27872(qLaNltKD, null);
    }

    public static /* synthetic */ Object triggerPrefetchedResponseRendering$suspendImpl(SFBaseFragment sFBaseFragment, kotlinx.coroutines.QLaNltKD qLaNltKD, Object obj, Continuation<? super Function1<? super Continuation<? super Unit>, ? extends Object>> continuation) {
        return new C27882(obj, sFBaseFragment, qLaNltKD, null);
    }

    public boolean canHandleRender() {
        return false;
    }

    public final void closeSlider() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((SFSliderBaseViewModel) new KpPYc30(activity).eszJ2B0a(SFSliderBaseViewModel.class)).getCrossButtonLiveData().setValue(Boolean.TRUE);
        }
    }

    public void enableCoachMarks(RequestType requestType, SanitizedResponseModel data) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(data, "data");
        if (requestType == RequestType.REFRESH) {
            getSfManagerService().getTooltipManager().enableTooltipFromVertical();
        }
    }

    @Deprecated(message = "Use getCustomVerticalRequestModel() instead see getCustomVerticalRequestModel()", replaceWith = @ReplaceWith(expression = "getCustomVerticalRequestModel())}", imports = {}))
    public SFUIType forceUIType() {
        return null;
    }

    public Function0<ArrayList<View>> getAdObstructions() {
        return new Function0() { // from class: net.one97.storefront.view.fragment.JmXmcSi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SFBaseFragment.getAdObstructions$lambda$15();
            }
        };
    }

    public final SFRVHybridAdapter<?> getAdapter() {
        return (SFRVHybridAdapter) this.adapter.getValue();
    }

    public Object getBundleData(Continuation<? super HomeResponse> continuation) {
        return getBundleData$suspendImpl(this, continuation);
    }

    public CustomAction getCustomAction() {
        return null;
    }

    public VRequestModel getCustomVerticalRequestModel() {
        return null;
    }

    public abstract SFDataObserver getDataObserver();

    public final String getDeeplink() {
        String str = this.deeplink;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deeplink");
        return null;
    }

    public LinearLayout getFloatingNavContainer() {
        return null;
    }

    public IVerticalPopUpListener getPopupObject() {
        return new IVerticalPopUpListener() { // from class: net.one97.storefront.view.fragment.SFBaseFragment.getPopupObject.1
            @Override // net.one97.storefront.listeners.IVerticalPopUpListener
            public void onPopupDataReceived(IWidgetProvider data) {
                SFWidget widget;
                SFWidget widget2;
                if (data == null || 106 != data.getWidgetType()) {
                    if (data == null || (widget = data.getWidget(SFBaseFragment.this.getActivity(), SFBaseFragment.this.getAdapter().getGaListener())) == null) {
                        return;
                    }
                    widget.showWidget(new HashMap<>());
                    return;
                }
                if (data == null || (widget2 = data.getWidget(SFBaseFragment.this.getActivity(), SFBaseFragment.this.getAdapter().getGaListener(), SFBaseFragment.this.getAdapter().getCustomAction())) == null) {
                    return;
                }
                widget2.showWidget(new HashMap<>());
            }
        };
    }

    public final HomeResponse getPreFetchedData() {
        HomeResponse homeResponse = this.preFetchedData;
        if (homeResponse != null) {
            return homeResponse;
        }
        Intrinsics.throwUninitializedPropertyAccessException("preFetchedData");
        return null;
    }

    public abstract RecyclerView getRecyclerView();

    public Function0<SFInitEventModel> getSFInitModelProvider() {
        return null;
    }

    public String getSFUrl() {
        return "";
    }

    public LinearLayout getScrollIndicatorContainer() {
        return null;
    }

    public final SFContainer getSfManagerService() {
        SFContainer sFContainer = this.sfManagerService;
        if (sFContainer != null) {
            return sFContainer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sfManagerService");
        return null;
    }

    public void getStoreFrontReponseFromUrl(String verticalUrl, HashMap<String, String> header, kotlinx.coroutines.QLaNltKD coroutineScope, SFInitEventModel sfInitEventModel) {
        Intrinsics.checkNotNullParameter(verticalUrl, "verticalUrl");
        Intrinsics.checkNotNullParameter(header, "header");
        getSfManagerService().getStoreFrontReponseFromUrl(verticalUrl, header, coroutineScope, sfInitEventModel);
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public View getTooltipView(int widgetType, int position) {
        return null;
    }

    public final String getUrl() {
        String str = this.url;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("url");
        return null;
    }

    public SFRVHybridAdapter<?> getVerticalAdapter() {
        return new SFRVAdapterV2(null, 1, 0 == true ? 1 : 0);
    }

    public CJRCommonNetworkCall.VerticalId getVerticalId() {
        return CJRCommonNetworkCall.VerticalId.HOME;
    }

    public abstract void hideLoader();

    public abstract void hideNoNetwork();

    public boolean isCacheDelayEnabled() {
        return true;
    }

    public boolean isCacheEnabled() {
        return false;
    }

    public boolean isCurvyV3DesignEnabled() {
        return false;
    }

    public boolean isDarkModeSupported() {
        return false;
    }

    public final boolean isDeeplinkInitialized() {
        return this.deeplink != null;
    }

    public abstract boolean isHeaderSFSupported();

    public abstract boolean isLoaderVisible();

    public boolean isRVAnimationDisabled() {
        return false;
    }

    public boolean isSFMenuData(Bundle fragArguments) {
        return false;
    }

    public boolean isSmartLoaderEnabled() {
        return true;
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public boolean isVerticalScreenActiveToShowTooltip() {
        return getView() != null && getViewLifecycleOwner().getLifecycle().aXYSYCVY() == androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED;
    }

    public abstract boolean onBackPressSFSupported();

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        String str;
        CJRCommonNetworkCall.VerticalId verticalId;
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        String str2 = "";
        if (arguments == null || !(arguments.getString("deeplink") != null || (arguments.getSerializable(SFConstants.PRE_FETCHED_RESPONSE) instanceof HomeResponse) || isSFMenuData(arguments))) {
            setUrl(UrlUtils.getUrlWithQueryParameters(getSFUrl(), p497q7.Bv3FS.zDWsfFRp(getContext(), false)));
            this.screenName = "";
        } else {
            processArguments(arguments);
        }
        if (arguments != null) {
            processArguments(arguments);
        }
        this.verticalId = getVerticalId();
        VRequestModel customVerticalRequestModel = getCustomVerticalRequestModel();
        SFUIType sFUITypeForceUIType = forceUIType();
        if (sFUITypeForceUIType != null) {
            if (customVerticalRequestModel == null) {
                customVerticalRequestModel = new VRequestModel(sFUITypeForceUIType.getUiType(), false, null, null, new MetaDetails(getVerticalId().toString()), 14, null);
            } else {
                customVerticalRequestModel.setForcedStoreFrontUiType(sFUITypeForceUIType.getUiType());
            }
        }
        VRequestModel vRequestModel = customVerticalRequestModel == null ? new VRequestModel(null, false, null, null, new MetaDetails(getVerticalId().toString()), 15, null) : customVerticalRequestModel;
        boolean isPaytmColorPaletteSupported = vRequestModel.getIsPaytmColorPaletteSupported();
        boolean zIsCurvyV3DesignEnabled = isCurvyV3DesignEnabled();
        boolean zIsDarkModeSupported = isDarkModeSupported();
        if (!isPaytmColorPaletteSupported) {
            vRequestModel.setPaytmColorsSupported(zIsDarkModeSupported);
            if (vRequestModel.getIsPaytmColorPaletteSupported()) {
                str2 = "Dark config invalid,check isCurvyV3DesignEnabled() = true";
            }
        } else if (!zIsCurvyV3DesignEnabled || !zIsDarkModeSupported) {
            str2 = "Dark mode config invalid, update to new methods";
        }
        if (!StringUtils.isEmpty(str2)) {
            DebugToastUtils.INSTANCE.showDebugToast(str2);
        }
        String url = getUrl();
        String str3 = this.screenName;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenName");
            str = null;
        } else {
            str = str3;
        }
        CJRCommonNetworkCall.VerticalId verticalId2 = this.verticalId;
        if (verticalId2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            verticalId = null;
        } else {
            verticalId = verticalId2;
        }
        SFContainer companion = SFManager.INSTANCE.getInstance(this, new SFContainerModel(url, str, verticalId, null, 0, getSFInitModelProvider(), vRequestModel, 24, null));
        if (companion instanceof SFContainerImpl) {
            ((SFContainerImpl) companion).setSFFlavour$storefront_release(SFConstants.FLAVOUR_TYPE_BASEVC);
        }
        companion.enableCache(true);
        setSfManagerService(companion);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        int i10 = 0;
        for (Object obj : getAdapter().getModelList()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            boolean z10 = obj instanceof net.one97.storefront.modal.sfcommon.View;
            net.one97.storefront.modal.sfcommon.View view = z10 ? (net.one97.storefront.modal.sfcommon.View) obj : null;
            Object externalConfig = view != null ? view.getExternalConfig() : null;
            Map map = externalConfig instanceof Map ? (Map) externalConfig : null;
            if (z10) {
                net.one97.storefront.modal.sfcommon.View view2 = (net.one97.storefront.modal.sfcommon.View) obj;
                if (view2.getPropertiesMap().getBoolean("reset_on_resume") && map != null) {
                    view2.setRequireExternalItems(true);
                    view2.setExternalState(net.one97.storefront.modal.sfcommon.View.ExternalProcessingState.NONE);
                    getAdapter().notifyItemChanged(i10);
                }
            }
            i10 = i11;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        showLoader();
        SFDataObserver localObserver = getLocalObserver(getDataObserver());
        Objects.toString(getCustomAction());
        androidx.lifecycle.RkdvoZ viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        StoreFrontGAHandler storeFrontGAHandler = null;
        IGAEnableListener iGAEnableListener = null;
        SFContainer.DefaultImpls.attachObserver$default(getSfManagerService().setLifecycleComponents(new SFLifeCycleDataModel(viewLifecycleOwner, getAdObstructions(), getRecyclerView(), getAdapter(), storeFrontGAHandler, getCustomAction(), iGAEnableListener, getChildFragmentManager(), 80, null)), localObserver, false, 2, null);
        SFUIType sFUITypeForceUIType = forceUIType();
        if (sFUITypeForceUIType != null) {
            getSfManagerService().setForcedStorefrontUIType(sFUITypeForceUIType.getUiType());
        }
        if (isRVAnimationDisabled()) {
            getRecyclerView().setItemAnimator(null);
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(androidx.lifecycle.IMpOqqn.eszJ2B0a(this), null, null, new AnonymousClass2(null), 3, null);
    }

    public void processArguments(Bundle arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        String string = arguments.getString("deeplink");
        if (string != null) {
            setDeeplink(string);
            setUrl(Uri.parse(string).getQueryParameter("url") + p497q7.Bv3FS.eLbhX59K(getContext(), false));
            String queryParameter = Uri.parse(string).getQueryParameter("screen");
            if (queryParameter == null) {
                queryParameter = "";
            }
            this.screenName = queryParameter;
            this.deeplinkCacheEnabled = SFUtils.INSTANCE.parseObject(Uri.parse(string).getQueryParameter(SFSliderActivity.CACHE_ENABLED));
        }
        Serializable serializable = arguments.getSerializable(SFConstants.PRE_FETCHED_RESPONSE);
        if (serializable != null) {
            if (serializable instanceof HomeResponse) {
                this.preFetchedData = (HomeResponse) serializable;
            }
            setUrl("");
            this.screenName = "";
        }
    }

    public final void setDeeplink(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deeplink = str;
    }

    public final void setScreenName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.screenName = name;
    }

    public final void setSfManagerService(SFContainer sFContainer) {
        Intrinsics.checkNotNullParameter(sFContainer, "<set-?>");
        this.sfManagerService = sFContainer;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public boolean shouldHandleViewsInitialization() {
        return false;
    }

    public abstract void showErrorLayout();

    public void showFloatingTab(IStaticWidget floatingNavigationView) {
        boolean zIsScrollingEnabled;
        final LinearLayout floatingNavContainer = getFloatingNavContainer();
        if (floatingNavContainer == null || !addOrUpdateView(floatingNavContainer, floatingNavigationView)) {
            return;
        }
        if (floatingNavigationView instanceof FloatingNavigationView) {
            zIsScrollingEnabled = ((FloatingNavigationView) floatingNavigationView).isScrollingEnabled();
        } else {
            zIsScrollingEnabled = floatingNavigationView instanceof FloatingNavigationBottomView ? ((FloatingNavigationBottomView) floatingNavigationView).isScrollingEnabled() : false;
        }
        if (zIsScrollingEnabled) {
            getRecyclerView().addOnScrollListener(new HidingScrollListener() { // from class: net.one97.storefront.view.fragment.SFBaseFragment$showFloatingTab$1$1
                @Override // net.one97.storefront.widgets.HidingScrollListener
                public void onHide() {
                    this.hideView(floatingNavContainer);
                }

                @Override // net.one97.storefront.widgets.HidingScrollListener
                public void onShow() {
                    this.showView(floatingNavContainer);
                }
            });
        }
    }

    public abstract void showLoader();

    public final boolean showMenuItems() {
        return showMenuItems(new HashMap<>());
    }

    public abstract void showNoNetwork();

    public final boolean showRatingPopup() {
        if (this.sfManagerService == null) {
            return false;
        }
        return getSfManagerService().showRatingPopup(getActivity());
    }

    public void showScrollIndicator(ScrollIndicatorView scrollIndicatorView) {
        final LinearLayout scrollIndicatorContainer = getScrollIndicatorContainer();
        if (scrollIndicatorContainer == null || !addIndicatorView(scrollIndicatorContainer, scrollIndicatorView)) {
            return;
        }
        getRecyclerView().addOnScrollListener(new RecyclerView.AXWzg4r() { // from class: net.one97.storefront.view.fragment.SFBaseFragment$showScrollIndicator$1$1
            @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                if (dy > 0) {
                    scrollIndicatorContainer.setVisibility(8);
                }
            }
        });
    }

    public Object triggerPrefetchedResponseRendering(kotlinx.coroutines.QLaNltKD qLaNltKD, Object obj, Continuation<? super Function1<? super Continuation<? super Unit>, ? extends Object>> continuation) {
        return triggerPrefetchedResponseRendering$suspendImpl(this, qLaNltKD, obj, continuation);
    }

    public final boolean showMenuItems(HashMap<String, Object> dataMap) {
        LinkedHashMap<Integer, IWidgetProvider> sfWidgets;
        Intrinsics.checkNotNullParameter(dataMap, "dataMap");
        SanitizedResponseModel lastSanitizedResponse = getSfManagerService().getPreviousSanitizeModel();
        IWidgetProvider iWidgetProvider = (lastSanitizedResponse == null || (sfWidgets = lastSanitizedResponse.getSfWidgets()) == null) ? null : sfWidgets.get(100);
        Objects.toString(iWidgetProvider);
        if (iWidgetProvider == null) {
            return false;
        }
        dataMap.put(SFConstants.IS_DARK_SUPPORT, Boolean.valueOf(isDarkModeSupported()));
        SFWidget widget = iWidgetProvider.getWidget(getActivity(), null);
        if (widget == null) {
            return true;
        }
        widget.showWidget(dataMap);
        return true;
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public void prepareForWalkthroughStart() {
    }

    @Override // net.one97.storefront.widgets.component.tooltip.TooltipViewProvider
    public void onWalkthroughSessionComplete(boolean wasWalkthroughComplete) {
    }
}
