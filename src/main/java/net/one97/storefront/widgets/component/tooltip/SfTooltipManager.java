package net.one97.storefront.widgets.component.tooltip;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnimationSet;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.data.kSd.tqdchUKWAvwgVj;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.databinding.TooltipPopupWindowBinding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.threading.Task;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.callback.ActivityListener;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.component.model.TooltipViewAddressModel;
import net.one97.storefront.widgets.providers.BaseWidgetProvider;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010y\u001a\u00020z2\b\u0010[\u001a\u0004\u0018\u00010\\J\u0015\u0010{\u001a\u00020\t2\u0006\u0010|\u001a\u00020\u0005H\u0001¢\u0006\u0002\b}J\u0011\u0010~\u001a\u00020z2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0001J\u0012\u0010\u0081\u0001\u001a\u00020z2\u0007\u0010\u007f\u001a\u00030\u0082\u0001H\u0001J\u0019\u0010\u0083\u0001\u001a\u00020\t2\b\u0010\u0084\u0001\u001a\u00030\u0085\u0001H\u0000¢\u0006\u0003\b\u0086\u0001J\u0012\u0010\u0087\u0001\u001a\u00020z2\t\b\u0002\u0010\u0088\u0001\u001a\u00020\tJ\u0014\u0010\u0089\u0001\u001a\u00020z2\t\b\u0002\u0010\u008a\u0001\u001a\u00020\tH\u0007J\u0012\u0010\u008b\u0001\u001a\u00020z2\u0007\u0010\u008a\u0001\u001a\u00020\tH\u0002J\u000f\u0010\u008c\u0001\u001a\u00020zH\u0000¢\u0006\u0003\b\u008d\u0001J\u0019\u0010\u008e\u0001\u001a\u00020z2\u000e\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020)0\u0090\u0001H\u0001J\t\u0010\u0091\u0001\u001a\u00020zH\u0002J\u000f\u0010\u0092\u0001\u001a\u00020zH\u0001¢\u0006\u0003\b\u0093\u0001J\u0018\u0010\u0094\u0001\u001a\u00020z2\u0007\u0010\u0095\u0001\u001a\u000200H\u0001¢\u0006\u0003\b\u0096\u0001J\t\u0010\u0097\u0001\u001a\u00020zH\u0016J\t\u0010\u0098\u0001\u001a\u00020zH\u0016J\t\u0010\u0099\u0001\u001a\u00020zH\u0016J\u0011\u0010\u009a\u0001\u001a\u00020z2\u0006\u0010a\u001a\u00020bH\u0016J\u0012\u0010\u009b\u0001\u001a\u00020z2\u0007\u0010\u009c\u0001\u001a\u00020\u0005H\u0016J\u000f\u0010\u009d\u0001\u001a\u00020z2\u0006\u0010g\u001a\u00020hJU\u0010\u009e\u0001\u001a\u00020z2\u0012\b\u0002\u0010\u009f\u0001\u001a\u000b\u0012\u0004\u0012\u00020\"\u0018\u00010\u0090\u00012+\u0010 \u0001\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0005\u0012\u00030¢\u0001\u0018\u00010¡\u0001j\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0005\u0012\u00030¢\u0001\u0018\u0001`£\u00012\t\u0010¤\u0001\u001a\u0004\u0018\u00010\u001bH\u0002J\t\u0010¥\u0001\u001a\u00020zH\u0001J\t\u0010¦\u0001\u001a\u00020zH\u0002J\u0007\u0010§\u0001\u001a\u00020zJ\u000f\u0010¨\u0001\u001a\u00020zH\u0000¢\u0006\u0003\b©\u0001J\t\u0010ª\u0001\u001a\u00020zH\u0001J\u000f\u0010«\u0001\u001a\u00020zH\u0000¢\u0006\u0003\b¬\u0001J\u000f\u0010\u00ad\u0001\u001a\u00020zH\u0000¢\u0006\u0003\b®\u0001J\u000f\u0010¯\u0001\u001a\u00020zH\u0000¢\u0006\u0003\b°\u0001J\u000f\u0010±\u0001\u001a\u00020zH\u0000¢\u0006\u0003\b²\u0001J\u001b\u0010³\u0001\u001a\u00020z2\u0010\u0010\u009f\u0001\u001a\u000b\u0012\u0004\u0012\u00020\"\u0018\u00010´\u0001H\u0001J\u001f\u0010µ\u0001\u001a\u00020z2\u000e\u0010\u009f\u0001\u001a\t\u0012\u0004\u0012\u00020\"0\u0090\u0001H\u0000¢\u0006\u0003\b¶\u0001J\u000f\u0010·\u0001\u001a\u00020zH\u0000¢\u0006\u0003\b¸\u0001J\u000f\u0010¹\u0001\u001a\u00020zH\u0000¢\u0006\u0003\bº\u0001J\t\u0010»\u0001\u001a\u00020zH\u0002J\t\u0010¼\u0001\u001a\u00020zH\u0002J\t\u0010½\u0001\u001a\u00020zH\u0002J\t\u0010¾\u0001\u001a\u00020zH\u0002J\t\u0010¿\u0001\u001a\u00020zH\u0002J\u0013\u0010À\u0001\u001a\u00020\t2\b\u0010[\u001a\u0004\u0018\u00010\\H\u0002J\u0012\u0010Á\u0001\u001a\u00020z2\u0007\u0010Â\u0001\u001a\u00020\tH\u0002J\u0012\u0010Ã\u0001\u001a\u00020z2\u0007\u0010Ä\u0001\u001a\u00020\tH\u0002J\u0011\u0010Å\u0001\u001a\u00020z2\u0006\u0010\u007f\u001a\u00020)H\u0007J\u0017\u0010Æ\u0001\u001a\u00020z2\u0006\u0010\u007f\u001a\u00020)H\u0001¢\u0006\u0003\bÇ\u0001J\u0012\u0010È\u0001\u001a\u00020z2\u0007\u0010É\u0001\u001a\u000200H\u0002J?\u0010Ê\u0001\u001a\u00020z2+\u0010 \u0001\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\u0005\u0012\u00030¢\u0001\u0018\u00010¡\u0001j\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0005\u0012\u00030¢\u0001\u0018\u0001`£\u00012\u0007\u0010Ë\u0001\u001a\u00020\u0005H\u0002J\u001d\u0010Ì\u0001\u001a\u00020z2\b\u0010\u0084\u0001\u001a\u00030\u0085\u00012\b\u0010Í\u0001\u001a\u00030Î\u0001H\u0001J!\u0010Ï\u0001\u001a\u00020z2\u0007\u0010Ð\u0001\u001a\u00020\u001b2\u0007\u0010Ñ\u0001\u001a\u00020\u001bH\u0000¢\u0006\u0003\bÒ\u0001J!\u0010Ó\u0001\u001a\u00020z2\u0007\u0010Ð\u0001\u001a\u00020\u001b2\u0007\u0010Ñ\u0001\u001a\u00020\u001bH\u0000¢\u0006\u0003\bÔ\u0001J\u0007\u0010Õ\u0001\u001a\u00020\u001bJ\u0007\u0010Ö\u0001\u001a\u00020zJ\t\u0010Ý\u0001\u001a\u00020\tH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0014\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u001a\u0010\u0017\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u001bX\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u001bX\u0080D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\"\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R&\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020)0(X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u0002000/X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u001c\u00103\u001a\u0004\u0018\u00010\"X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u00108\u001a\u0010\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u0005\u0018\u000109X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R!\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00050@8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bA\u0010BR7\u0010E\u001a\u001e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t0Fj\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t`G8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010D\u001a\u0004\bH\u0010IR\u001c\u0010K\u001a\u0004\u0018\u00010LX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u001c\u0010Q\u001a\u0004\u0018\u00010LX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010N\"\u0004\bS\u0010PR\u001a\u0010T\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\u000b\"\u0004\bV\u0010\rR\u001a\u0010W\u001a\u00020\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u001d\"\u0004\bY\u0010ZR\u001c\u0010[\u001a\u0004\u0018\u00010\\X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001c\u0010a\u001a\u0004\u0018\u00010bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001c\u0010g\u001a\u0004\u0018\u00010hX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\u0014\u0010m\u001a\u00020nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bo\u0010pR\u0014\u0010q\u001a\u00020rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bs\u0010tR\u0014\u0010u\u001a\u00020vX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bw\u0010xR&\u0010×\u0001\u001a\t\u0012\u0004\u0012\u00020z0Ø\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÙ\u0001\u0010Ú\u0001\"\u0006\bÛ\u0001\u0010Ü\u0001¨\u0006Þ\u0001"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/SfTooltipManager;", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipManager;", "<init>", "()V", "INVALID_VIEW_POS", "", "getINVALID_VIEW_POS$storefront_release", "()I", "isWalkthroughRunning", "", "isWalkthroughRunning$storefront_release", "()Z", "setWalkthroughRunning$storefront_release", "(Z)V", "isCallbackRequiredForAnimationFinish", "isCallbackRequiredForAnimationFinish$storefront_release", "setCallbackRequiredForAnimationFinish$storefront_release", "isWalkthroughAborted", "isWalkthroughAborted$storefront_release", "setWalkthroughAborted$storefront_release", "isTouchOutsideDisabled", "isTouchOutsideDisabled$storefront_release", "setTouchOutsideDisabled$storefront_release", "isWalkthroughStarted", "isWalkthroughStarted$storefront_release", "setWalkthroughStarted$storefront_release", "tooltipInitialisation", "", "getTooltipInitialisation$storefront_release", "()Ljava/lang/String;", RkpDetection.RKP_TAG, "getTAG$storefront_release", "walkthroughIndexQueue", "Lkotlin/collections/ArrayDeque;", "Lnet/one97/storefront/widgets/component/model/TooltipViewAddressModel;", "getWalkthroughIndexQueue$storefront_release", "()Lkotlin/collections/ArrayDeque;", "setWalkthroughIndexQueue$storefront_release", "(Lkotlin/collections/ArrayDeque;)V", "tooltipTaskList", "Ljava/util/concurrent/ConcurrentHashMap;", "Lnet/one97/storefront/widgets/component/tooltip/SFTooltipTaskModel;", "getTooltipTaskList$storefront_release", "()Ljava/util/concurrent/ConcurrentHashMap;", "setTooltipTaskList$storefront_release", "(Ljava/util/concurrent/ConcurrentHashMap;)V", "tooltipInViewPortQueue", "Ljava/util/PriorityQueue;", "Lnet/one97/storefront/widgets/component/tooltip/TooltipPopupData;", "getTooltipInViewPortQueue$storefront_release", "()Ljava/util/PriorityQueue;", "activeWalkthroughAddress", "getActiveWalkthroughAddress$storefront_release", "()Lnet/one97/storefront/widgets/component/model/TooltipViewAddressModel;", "setActiveWalkthroughAddress$storefront_release", "(Lnet/one97/storefront/widgets/component/model/TooltipViewAddressModel;)V", "viewToIndexMap", "", "", "getViewToIndexMap$storefront_release", "()Ljava/util/Map;", "setViewToIndexMap$storefront_release", "(Ljava/util/Map;)V", "tooltipStack", "Ljava/util/Stack;", "getTooltipStack$storefront_release", "()Ljava/util/Stack;", "tooltipStack$delegate", "Lkotlin/Lazy;", "toolTipShownMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getToolTipShownMap$storefront_release", "()Ljava/util/HashMap;", "toolTipShownMap$delegate", "currentPopupWindow", "Lnet/one97/storefront/widgets/component/tooltip/SFPopupWindow;", "getCurrentPopupWindow$storefront_release", "()Lnet/one97/storefront/widgets/component/tooltip/SFPopupWindow;", "setCurrentPopupWindow$storefront_release", "(Lnet/one97/storefront/widgets/component/tooltip/SFPopupWindow;)V", "previousPopupWindow", "getPreviousPopupWindow$storefront_release", "setPreviousPopupWindow$storefront_release", "hasVerticalEnabledTooltip", "getHasVerticalEnabledTooltip$storefront_release", "setHasVerticalEnabledTooltip$storefront_release", "tooltipType", "getTooltipType$storefront_release", "setTooltipType$storefront_release", "(Ljava/lang/String;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView$storefront_release", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView$storefront_release", "(Landroidx/recyclerview/widget/RecyclerView;)V", "tooltipViewProvider", "Lnet/one97/storefront/widgets/component/tooltip/TooltipViewProvider;", "getTooltipViewProvider$storefront_release", "()Lnet/one97/storefront/widgets/component/tooltip/TooltipViewProvider;", "setTooltipViewProvider$storefront_release", "(Lnet/one97/storefront/widgets/component/tooltip/TooltipViewProvider;)V", "tooltipDataProvider", "Lnet/one97/storefront/widgets/component/tooltip/ITooltipDataProvider;", "getTooltipDataProvider$storefront_release", "()Lnet/one97/storefront/widgets/component/tooltip/ITooltipDataProvider;", "setTooltipDataProvider$storefront_release", "(Lnet/one97/storefront/widgets/component/tooltip/ITooltipDataProvider;)V", "viewportHelper", "Lnet/one97/storefront/widgets/component/tooltip/TooltipViewportHelper;", "getViewportHelper$storefront_release", "()Lnet/one97/storefront/widgets/component/tooltip/TooltipViewportHelper;", "walkthroughController", "Lnet/one97/storefront/widgets/component/tooltip/TooltipWalkthroughController;", "getWalkthroughController$storefront_release", "()Lnet/one97/storefront/widgets/component/tooltip/TooltipWalkthroughController;", "taskRegistry", "Lnet/one97/storefront/widgets/component/tooltip/TooltipTaskRegistry;", "getTaskRegistry$storefront_release", "()Lnet/one97/storefront/widgets/component/tooltip/TooltipTaskRegistry;", "setRecyclerView", "", "checkViewVisibilityByIndex", "viewPosition", "checkViewVisibilityByIndex$storefront_release", "handleItemTooltipTask", "task", "Lnet/one97/storefront/widgets/component/tooltip/SFTooltipItemTaskModel;", "handleViewTooltipTask", "Lnet/one97/storefront/widgets/component/tooltip/SFTooltipViewTaskModel;", "checkIfViewCompletelyVisible", SFConstants.VIEW, "Landroid/view/View;", "checkIfViewCompletelyVisible$storefront_release", "onScrolled", "isItemScroll", "dismissCurrentTooltipPopup", "isSkip", "performDismissClickAction", "updateVisibleItemTooltipQueue", "updateVisibleItemTooltipQueue$storefront_release", "iterateTask", "taskList", "", "checkAndRemoveFromViewPortMap", "showPopup", "showPopup$storefront_release", "showCurrentTooltip", "tooltipData", "showCurrentTooltip$storefront_release", "enableTooltipFromVertical", "hideCurrentTooltip", "resetWalkthroughFromVertical", "setTooltipViewProvider", "updateTooltipOnUpdate", "position", "setTooltipDataProvider", "showTooltipFromAVertical", "walkthroughIndexList", "sfWidgets", "Ljava/util/LinkedHashMap;", "Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;", "Lkotlin/collections/LinkedHashMap;", "pageTooltipType", "showTooltip", "resetTooltip", "resetTooltipOnBGFG", "checkScrollAndShowTooltip", "checkScrollAndShowTooltip$storefront_release", "enableOutsideTouch", "abortWalkthroughAfterDelay", "abortWalkthroughAfterDelay$storefront_release", "checkAndAbortWalkthrough", "checkAndAbortWalkthrough$storefront_release", "checkScrollAndShowTooltipAtItem", "checkScrollAndShowTooltipAtItem$storefront_release", "initializeWalkthrough", "initializeWalkthrough$storefront_release", "updateWalkthroughQueue", "", "updateFinalWalkthroughList", "updateFinalWalkthroughList$storefront_release", "disableOutsideTouch", "disableOutsideTouch$storefront_release", "resetRecyclerViewToTop", "resetRecyclerViewToTop$storefront_release", "onNextClicked", "onSkipClicked", "nextButtonClickAction", "skipButtonClickAction", "setPreviousTooltip", "isRecyclerViewAtTop", "setWalkthroughValueForAdapter", "value", "updateObstructionViewVisibility", p497q7.SFMiYa.WEEX_VIEW_VISIBLE_KEY, "handleTooltip", "registerTooltipVH", "registerTooltipVH$storefront_release", "updateToolTipDataViewPosition", "tooltipPopupData", "addAutoTooltipForCustomWidget", "widgetType", "showCustomTooltipForView", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "logD", Item.KEY_TAG, "msg", "logD$storefront_release", "logE", "logE$storefront_release", "toolTipType", "setAbortWalkthroughValue", "callback", "Lkotlin/Function0;", "getCallback$storefront_release", "()Lkotlin/jvm/functions/Function0;", "setCallback$storefront_release", "(Lkotlin/jvm/functions/Function0;)V", "fetchWalkthroughRunningStatus", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SfTooltipManager implements ITooltipManager {
    public static final int $stable = 8;
    private TooltipViewAddressModel activeWalkthroughAddress;
    private SFPopupWindow currentPopupWindow;
    private boolean hasVerticalEnabledTooltip;
    private boolean isCallbackRequiredForAnimationFinish;
    private boolean isTouchOutsideDisabled;
    private boolean isWalkthroughAborted;
    private boolean isWalkthroughRunning;
    private boolean isWalkthroughStarted;
    private SFPopupWindow previousPopupWindow;
    private RecyclerView recyclerView;
    private ITooltipDataProvider tooltipDataProvider;
    private TooltipViewProvider tooltipViewProvider;
    private Map<Long, Integer> viewToIndexMap;
    private ArrayDeque<TooltipViewAddressModel> walkthroughIndexQueue;
    private final int INVALID_VIEW_POS = -100;
    private final String tooltipInitialisation = "TooltipInitialisation";
    private final String TAG = "SfTooltipPopupManager";
    private ConcurrentHashMap<String, SFTooltipTaskModel> tooltipTaskList = new ConcurrentHashMap<>();
    private final PriorityQueue<TooltipPopupData> tooltipInViewPortQueue = new PriorityQueue<>();

    /* JADX INFO: renamed from: tooltipStack$delegate, reason: from kotlin metadata */
    private final Lazy tooltipStack = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.widgets.component.tooltip.SFMiYa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SfTooltipManager.tooltipStack_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: toolTipShownMap$delegate, reason: from kotlin metadata */
    private final Lazy toolTipShownMap = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.widgets.component.tooltip.U080F
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SfTooltipManager.toolTipShownMap_delegate$lambda$1();
        }
    });
    private String tooltipType = "auto";
    private final TooltipViewportHelper viewportHelper = new TooltipViewportHelper(this);
    private final TooltipWalkthroughController walkthroughController = new TooltipWalkthroughController(this);
    private final TooltipTaskRegistry taskRegistry = new TooltipTaskRegistry(this);
    private Function0<Unit> callback = new Function0() { // from class: net.one97.storefront.widgets.component.tooltip.VI3TfJlk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SfTooltipManager.callback$lambda$15(this.njNibPNp);
        }
    };

    private final void addAutoTooltipForCustomWidget(LinkedHashMap<Integer, IWidgetProvider> sfWidgets, int widgetType) {
        this.taskRegistry.addAutoTooltipForCustomWidget$storefront_release(sfWidgets, widgetType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit callback$lambda$15(SfTooltipManager sfTooltipManager) {
        sfTooltipManager.enableOutsideTouch();
        return Unit.INSTANCE;
    }

    private final void checkAndRemoveFromViewPortMap() {
        this.viewportHelper.checkAndRemoveFromViewPortMap();
    }

    public static /* synthetic */ void dismissCurrentTooltipPopup$default(SfTooltipManager sfTooltipManager, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        sfTooltipManager.dismissCurrentTooltipPopup(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismissCurrentTooltipPopup$lambda$5$lambda$3$lambda$2(SfTooltipManager sfTooltipManager, SFPopupWindow sFPopupWindow, boolean z10) {
        sfTooltipManager.logD$storefront_release("SFPopupWindow", "dismissCurrentTooltipPopup() animation ends dismissing popup");
        sFPopupWindow.dismiss();
        sfTooltipManager.performDismissClickAction(z10);
    }

    private final boolean isRecyclerViewAtTop(RecyclerView recyclerView) {
        return this.walkthroughController.isRecyclerViewAtTop$storefront_release(recyclerView);
    }

    private final void nextButtonClickAction() {
        this.walkthroughController.nextButtonClickAction$storefront_release();
    }

    private final void onNextClicked() {
        this.walkthroughController.onNextClicked$storefront_release();
    }

    public static /* synthetic */ void onScrolled$default(SfTooltipManager sfTooltipManager, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        sfTooltipManager.onScrolled(z10);
    }

    private final void onSkipClicked() {
        this.walkthroughController.onSkipClicked$storefront_release();
    }

    private final void performDismissClickAction(boolean isSkip) {
        if (isSkip) {
            skipButtonClickAction();
        } else {
            nextButtonClickAction();
        }
    }

    private final void resetTooltip() {
        logE$storefront_release("sfTooltipManager", "resetTooltip() called");
        ArrayDeque<TooltipViewAddressModel> arrayDeque = this.walkthroughIndexQueue;
        if (arrayDeque != null) {
            arrayDeque.clear();
        }
        this.isWalkthroughAborted = true;
        Task.runOnMainThread(new Runnable() { // from class: net.one97.storefront.widgets.component.tooltip.Gyx10a
            @Override // java.lang.Runnable
            public final void run() {
                SfTooltipManager.resetTooltip$lambda$14(this.njNibPNp);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resetTooltip$lambda$14(SfTooltipManager sfTooltipManager) {
        sfTooltipManager.dismissCurrentTooltipPopup(Intrinsics.areEqual(sfTooltipManager.tooltipType, "walkthrough"));
        sfTooltipManager.enableOutsideTouch();
    }

    private final void setPreviousTooltip() {
        this.walkthroughController.setPreviousTooltip$storefront_release();
    }

    private final void setWalkthroughValueForAdapter(boolean value) {
        this.walkthroughController.setWalkthroughValueForAdapter$storefront_release(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCurrentTooltip$lambda$11(SfTooltipManager sfTooltipManager) {
        sfTooltipManager.onNextClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCurrentTooltip$lambda$12(SfTooltipManager sfTooltipManager) {
        sfTooltipManager.onSkipClicked();
        return Unit.INSTANCE;
    }

    private final void showTooltipFromAVertical(List<TooltipViewAddressModel> walkthroughIndexList, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, String pageTooltipType) {
        if (this.hasVerticalEnabledTooltip) {
            logE$storefront_release(this.tooltipInitialisation, "showTooltipFromAVertical(): Vertical tooltip already enabled so returning , and this should not happen RED ALERT");
            return;
        }
        logD$storefront_release(this.tooltipInitialisation, "showTooltipFromAVertical(): Enabling tooltip from vertical");
        logD$storefront_release(this.tooltipInitialisation, "showTooltipFromAVertical() called with tooltipType " + pageTooltipType);
        this.hasVerticalEnabledTooltip = true;
        if (Intrinsics.areEqual(pageTooltipType, "highlight")) {
            this.tooltipType = "highlight";
        }
        List<TooltipViewAddressModel> list = walkthroughIndexList;
        if (list == null || list.isEmpty()) {
            TooltipViewProvider tooltipViewProvider = this.tooltipViewProvider;
            if (tooltipViewProvider != null) {
                tooltipViewProvider.onWalkthroughSessionComplete(true);
            }
        } else {
            this.isWalkthroughRunning = true;
            setWalkthroughValueForAdapter(true);
            updateFinalWalkthroughList$storefront_release(walkthroughIndexList);
            ArrayDeque<TooltipViewAddressModel> arrayDeque = (ArrayDeque) CollectionsKt.toCollection(walkthroughIndexList, new ArrayDeque());
            this.walkthroughIndexQueue = arrayDeque;
            this.tooltipType = "walkthrough";
            String str = this.TAG;
            Integer numValueOf = arrayDeque != null ? Integer.valueOf(arrayDeque.size()) : null;
            logD$storefront_release(str, "walkthroughIndexQueue list initialised size is " + numValueOf + " , " + this.walkthroughIndexQueue);
        }
        logD$storefront_release(this.tooltipInitialisation, "showTooltipFromAVertical() final tooltipType for this session :  " + pageTooltipType);
        if (Intrinsics.areEqual(this.tooltipType, "auto")) {
            addAutoTooltipForCustomWidget(sfWidgets, 107);
            addAutoTooltipForCustomWidget(sfWidgets, 110);
        }
        showTooltip();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showTooltipFromAVertical$default(SfTooltipManager sfTooltipManager, List list, LinkedHashMap linkedHashMap, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = null;
        }
        sfTooltipManager.showTooltipFromAVertical(list, linkedHashMap, str);
    }

    private final void skipButtonClickAction() {
        this.walkthroughController.skipButtonClickAction$storefront_release();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap toolTipShownMap_delegate$lambda$1() {
        return new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Stack tooltipStack_delegate$lambda$0() {
        return new Stack();
    }

    private final void updateObstructionViewVisibility(boolean visible) {
        this.walkthroughController.updateObstructionViewVisibility$storefront_release(visible);
    }

    private final void updateToolTipDataViewPosition(TooltipPopupData tooltipPopupData) {
        this.taskRegistry.updateToolTipDataViewPosition$storefront_release(tooltipPopupData);
    }

    public final void abortWalkthroughAfterDelay$storefront_release() {
        this.walkthroughController.abortWalkthroughAfterDelay$storefront_release();
    }

    public final void checkAndAbortWalkthrough$storefront_release() {
        this.walkthroughController.checkAndAbortWalkthrough$storefront_release();
    }

    public final boolean checkIfViewCompletelyVisible$storefront_release(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return this.viewportHelper.checkIfViewCompletelyVisible(view);
    }

    public final void checkScrollAndShowTooltip$storefront_release() {
        this.walkthroughController.checkScrollAndShowTooltip$storefront_release();
    }

    public final void checkScrollAndShowTooltipAtItem$storefront_release() {
        this.walkthroughController.checkScrollAndShowTooltipAtItem$storefront_release();
    }

    @ExcludeFromJacocoGeneratedReport
    public final boolean checkViewVisibilityByIndex$storefront_release(int viewPosition) {
        return this.viewportHelper.checkViewVisibilityByIndex(viewPosition);
    }

    public final void disableOutsideTouch$storefront_release() {
        this.walkthroughController.disableOutsideTouch$storefront_release();
    }

    public final void dismissCurrentTooltipPopup() {
        dismissCurrentTooltipPopup$default(this, false, 1, null);
    }

    public final void enableOutsideTouch() {
        this.walkthroughController.enableOutsideTouch$storefront_release();
    }

    @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
    public void enableTooltipFromVertical() {
        logD$storefront_release(this.tooltipInitialisation, "enableTooltipFromVertical() called");
        ITooltipDataProvider iTooltipDataProvider = this.tooltipDataProvider;
        List<TooltipViewAddressModel> pageWalkthroughList = iTooltipDataProvider != null ? iTooltipDataProvider.getPageWalkthroughList() : null;
        ITooltipDataProvider iTooltipDataProvider2 = this.tooltipDataProvider;
        LinkedHashMap<Integer, IWidgetProvider> sfWidgets = iTooltipDataProvider2 != null ? iTooltipDataProvider2.getSfWidgets() : null;
        ITooltipDataProvider iTooltipDataProvider3 = this.tooltipDataProvider;
        showTooltipFromAVertical(pageWalkthroughList, sfWidgets, iTooltipDataProvider3 != null ? iTooltipDataProvider3.getPageTooltipType() : null);
    }

    @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
    public boolean fetchWalkthroughRunningStatus() {
        logD$storefront_release(this.tooltipInitialisation, "fetchWalkthroughRunningStatus() returning " + this.isWalkthroughRunning);
        return this.isWalkthroughRunning;
    }

    /* JADX INFO: renamed from: getActiveWalkthroughAddress$storefront_release, reason: from getter */
    public final TooltipViewAddressModel getActiveWalkthroughAddress() {
        return this.activeWalkthroughAddress;
    }

    public final Function0<Unit> getCallback$storefront_release() {
        return this.callback;
    }

    /* JADX INFO: renamed from: getCurrentPopupWindow$storefront_release, reason: from getter */
    public final SFPopupWindow getCurrentPopupWindow() {
        return this.currentPopupWindow;
    }

    /* JADX INFO: renamed from: getHasVerticalEnabledTooltip$storefront_release, reason: from getter */
    public final boolean getHasVerticalEnabledTooltip() {
        return this.hasVerticalEnabledTooltip;
    }

    /* JADX INFO: renamed from: getINVALID_VIEW_POS$storefront_release, reason: from getter */
    public final int getINVALID_VIEW_POS() {
        return this.INVALID_VIEW_POS;
    }

    /* JADX INFO: renamed from: getPreviousPopupWindow$storefront_release, reason: from getter */
    public final SFPopupWindow getPreviousPopupWindow() {
        return this.previousPopupWindow;
    }

    /* JADX INFO: renamed from: getRecyclerView$storefront_release, reason: from getter */
    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    /* JADX INFO: renamed from: getTAG$storefront_release, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    /* JADX INFO: renamed from: getTaskRegistry$storefront_release, reason: from getter */
    public final TooltipTaskRegistry getTaskRegistry() {
        return this.taskRegistry;
    }

    public final HashMap<String, Boolean> getToolTipShownMap$storefront_release() {
        return (HashMap) this.toolTipShownMap.getValue();
    }

    /* JADX INFO: renamed from: getTooltipDataProvider$storefront_release, reason: from getter */
    public final ITooltipDataProvider getTooltipDataProvider() {
        return this.tooltipDataProvider;
    }

    public final PriorityQueue<TooltipPopupData> getTooltipInViewPortQueue$storefront_release() {
        return this.tooltipInViewPortQueue;
    }

    /* JADX INFO: renamed from: getTooltipInitialisation$storefront_release, reason: from getter */
    public final String getTooltipInitialisation() {
        return this.tooltipInitialisation;
    }

    public final Stack<Integer> getTooltipStack$storefront_release() {
        return (Stack) this.tooltipStack.getValue();
    }

    public final ConcurrentHashMap<String, SFTooltipTaskModel> getTooltipTaskList$storefront_release() {
        return this.tooltipTaskList;
    }

    /* JADX INFO: renamed from: getTooltipType$storefront_release, reason: from getter */
    public final String getTooltipType() {
        return this.tooltipType;
    }

    /* JADX INFO: renamed from: getTooltipViewProvider$storefront_release, reason: from getter */
    public final TooltipViewProvider getTooltipViewProvider() {
        return this.tooltipViewProvider;
    }

    public final Map<Long, Integer> getViewToIndexMap$storefront_release() {
        return this.viewToIndexMap;
    }

    /* JADX INFO: renamed from: getViewportHelper$storefront_release, reason: from getter */
    public final TooltipViewportHelper getViewportHelper() {
        return this.viewportHelper;
    }

    /* JADX INFO: renamed from: getWalkthroughController$storefront_release, reason: from getter */
    public final TooltipWalkthroughController getWalkthroughController() {
        return this.walkthroughController;
    }

    public final ArrayDeque<TooltipViewAddressModel> getWalkthroughIndexQueue$storefront_release() {
        return this.walkthroughIndexQueue;
    }

    @ExcludeFromJacocoGeneratedReport
    public final void handleItemTooltipTask(SFTooltipItemTaskModel task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.viewportHelper.handleItemTooltipTask(task);
    }

    @ExcludeFromJacocoGeneratedReport
    public final void handleTooltip(SFTooltipTaskModel task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.taskRegistry.handleTooltip(task);
    }

    @ExcludeFromJacocoGeneratedReport
    public final void handleViewTooltipTask(SFTooltipViewTaskModel task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.viewportHelper.handleViewTooltipTask(task);
    }

    @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
    public void hideCurrentTooltip() {
        dismissCurrentTooltipPopup$default(this, false, 1, null);
    }

    public final void initializeWalkthrough$storefront_release() {
        this.walkthroughController.initializeWalkthrough$storefront_release();
    }

    /* JADX INFO: renamed from: isCallbackRequiredForAnimationFinish$storefront_release, reason: from getter */
    public final boolean getIsCallbackRequiredForAnimationFinish() {
        return this.isCallbackRequiredForAnimationFinish;
    }

    /* JADX INFO: renamed from: isTouchOutsideDisabled$storefront_release, reason: from getter */
    public final boolean getIsTouchOutsideDisabled() {
        return this.isTouchOutsideDisabled;
    }

    /* JADX INFO: renamed from: isWalkthroughAborted$storefront_release, reason: from getter */
    public final boolean getIsWalkthroughAborted() {
        return this.isWalkthroughAborted;
    }

    /* JADX INFO: renamed from: isWalkthroughRunning$storefront_release, reason: from getter */
    public final boolean getIsWalkthroughRunning() {
        return this.isWalkthroughRunning;
    }

    /* JADX INFO: renamed from: isWalkthroughStarted$storefront_release, reason: from getter */
    public final boolean getIsWalkthroughStarted() {
        return this.isWalkthroughStarted;
    }

    public final void iterateTask(List<? extends SFTooltipTaskModel> taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        for (SFTooltipTaskModel sFTooltipTaskModel : taskList) {
            if (sFTooltipTaskModel instanceof SFTooltipItemTaskModel) {
                handleItemTooltipTask((SFTooltipItemTaskModel) sFTooltipTaskModel);
            } else if (sFTooltipTaskModel instanceof SFTooltipViewTaskModel) {
                handleViewTooltipTask((SFTooltipViewTaskModel) sFTooltipTaskModel);
            }
        }
    }

    public final void logD$storefront_release(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void logE$storefront_release(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public final void onScrolled(boolean isItemScroll) {
        logD$storefront_release(this.TAG, "onScrolled with type " + this.tooltipType + " isScrolled " + isItemScroll);
        checkAndRemoveFromViewPortMap();
        updateVisibleItemTooltipQueue$storefront_release();
        TooltipViewProvider tooltipViewProvider = this.tooltipViewProvider;
        if (tooltipViewProvider != null && !tooltipViewProvider.isVerticalScreenActiveToShowTooltip()) {
            logD$storefront_release(this.TAG, "onScrolled verticalScreenIsNotActive so Returning");
            if ("walkthrough".equals(this.tooltipType)) {
                enableOutsideTouch();
                abortWalkthroughAfterDelay$storefront_release();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(this.tooltipType, "auto") || Intrinsics.areEqual(this.tooltipType, "highlight")) {
            showPopup$storefront_release();
            return;
        }
        if (!this.isWalkthroughStarted) {
            logD$storefront_release(this.TAG, "walkthrough not started yet so returning");
            enableOutsideTouch();
            abortWalkthroughAfterDelay$storefront_release();
        } else {
            if (!isItemScroll) {
                ArrayDeque<TooltipViewAddressModel> arrayDeque = this.walkthroughIndexQueue;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return;
                }
                checkScrollAndShowTooltipAtItem$storefront_release();
                return;
            }
            ArrayDeque<TooltipViewAddressModel> arrayDeque2 = this.walkthroughIndexQueue;
            if (arrayDeque2 != null && !arrayDeque2.isEmpty()) {
                showPopup$storefront_release();
            }
            this.activeWalkthroughAddress = null;
            checkAndAbortWalkthrough$storefront_release();
        }
    }

    @ExcludeFromJacocoGeneratedReport
    public final void registerTooltipVH$storefront_release(SFTooltipTaskModel task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.taskRegistry.registerTooltipVH$storefront_release(task);
    }

    public final void resetRecyclerViewToTop$storefront_release() {
        this.walkthroughController.resetRecyclerViewToTop$storefront_release();
    }

    public final void resetTooltipOnBGFG() {
        this.hasVerticalEnabledTooltip = false;
        resetTooltip();
    }

    @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
    public void resetWalkthroughFromVertical() {
        logE$storefront_release("sfTooltipManager", "resetWalkthroughFromVertical called");
        this.isWalkthroughAborted = true;
        TooltipViewProvider tooltipViewProvider = this.tooltipViewProvider;
        if (tooltipViewProvider != null) {
            tooltipViewProvider.onWalkthroughSessionComplete(false);
        }
        resetTooltip();
    }

    public final void setAbortWalkthroughValue() {
        this.isWalkthroughAborted = true;
    }

    public final void setActiveWalkthroughAddress$storefront_release(TooltipViewAddressModel tooltipViewAddressModel) {
        this.activeWalkthroughAddress = tooltipViewAddressModel;
    }

    public final void setCallback$storefront_release(Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.callback = function0;
    }

    public final void setCallbackRequiredForAnimationFinish$storefront_release(boolean z10) {
        this.isCallbackRequiredForAnimationFinish = z10;
    }

    public final void setCurrentPopupWindow$storefront_release(SFPopupWindow sFPopupWindow) {
        this.currentPopupWindow = sFPopupWindow;
    }

    public final void setHasVerticalEnabledTooltip$storefront_release(boolean z10) {
        this.hasVerticalEnabledTooltip = z10;
    }

    public final void setPreviousPopupWindow$storefront_release(SFPopupWindow sFPopupWindow) {
        this.previousPopupWindow = sFPopupWindow;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }

    public final void setRecyclerView$storefront_release(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }

    public final void setTooltipDataProvider(ITooltipDataProvider tooltipDataProvider) {
        Intrinsics.checkNotNullParameter(tooltipDataProvider, "tooltipDataProvider");
        this.tooltipDataProvider = tooltipDataProvider;
    }

    public final void setTooltipDataProvider$storefront_release(ITooltipDataProvider iTooltipDataProvider) {
        this.tooltipDataProvider = iTooltipDataProvider;
    }

    public final void setTooltipTaskList$storefront_release(ConcurrentHashMap<String, SFTooltipTaskModel> concurrentHashMap) {
        Intrinsics.checkNotNullParameter(concurrentHashMap, "<set-?>");
        this.tooltipTaskList = concurrentHashMap;
    }

    public final void setTooltipType$storefront_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tooltipType = str;
    }

    @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
    public void setTooltipViewProvider(TooltipViewProvider tooltipViewProvider) {
        Intrinsics.checkNotNullParameter(tooltipViewProvider, "tooltipViewProvider");
        this.tooltipViewProvider = tooltipViewProvider;
    }

    public final void setTooltipViewProvider$storefront_release(TooltipViewProvider tooltipViewProvider) {
        this.tooltipViewProvider = tooltipViewProvider;
    }

    public final void setTouchOutsideDisabled$storefront_release(boolean z10) {
        this.isTouchOutsideDisabled = z10;
    }

    public final void setViewToIndexMap$storefront_release(Map<Long, Integer> map) {
        this.viewToIndexMap = map;
    }

    public final void setWalkthroughAborted$storefront_release(boolean z10) {
        this.isWalkthroughAborted = z10;
    }

    public final void setWalkthroughIndexQueue$storefront_release(ArrayDeque<TooltipViewAddressModel> arrayDeque) {
        this.walkthroughIndexQueue = arrayDeque;
    }

    public final void setWalkthroughRunning$storefront_release(boolean z10) {
        this.isWalkthroughRunning = z10;
    }

    public final void setWalkthroughStarted$storefront_release(boolean z10) {
        this.isWalkthroughStarted = z10;
    }

    @ExcludeFromJacocoGeneratedReport
    public final void showCurrentTooltip$storefront_release(TooltipPopupData tooltipData) {
        ArrayList<Item> arrayList;
        ArrayList<Item> arrayList2;
        ActivityListener activityListener;
        Intrinsics.checkNotNullParameter(tooltipData, "tooltipData");
        RecyclerView recyclerView = this.recyclerView;
        Activity hostActivity = null;
        TooltipPopupWindowBinding tooltipPopupWindowBindingInflate = TooltipPopupWindowBinding.inflate(LayoutInflater.from(recyclerView != null ? recyclerView.getContext() : null), null, false);
        Intrinsics.checkNotNullExpressionValue(tooltipPopupWindowBindingInflate, "inflate(...)");
        Context context = tooltipData.getAnchor().getContext();
        RecyclerView recyclerView2 = this.recyclerView;
        logE$storefront_release("SFPopupWindow", "showCurrentTooltip() called with tooltip context " + context + " , recyclerView Context =" + (recyclerView2 != null ? recyclerView2.getContext() : null));
        String str = this.tooltipType;
        RecyclerView recyclerView3 = this.recyclerView;
        RecyclerView.GU39Hcg adapter = recyclerView3 != null ? recyclerView3.getAdapter() : null;
        SFRVHybridAdapter sFRVHybridAdapter = adapter instanceof SFRVHybridAdapter ? (SFRVHybridAdapter) adapter : null;
        CustomAction customAction = sFRVHybridAdapter != null ? sFRVHybridAdapter.getCustomAction() : null;
        if (customAction != null && (activityListener = customAction.getActivityListener()) != null) {
            hostActivity = activityListener.getHostActivity();
        }
        SFPopupWindow sFPopupWindow = new SFPopupWindow(tooltipPopupWindowBindingInflate, hostActivity, SFUtils.getStorefrontUIType(customAction));
        this.currentPopupWindow = sFPopupWindow;
        Stack<Integer> tooltipStack$storefront_release = getTooltipStack$storefront_release();
        tooltipStack$storefront_release.add(Integer.valueOf(sFPopupWindow.hashCode()));
        getToolTipShownMap$storefront_release().put(tooltipData.getId(), Boolean.TRUE);
        ArrayDeque<TooltipViewAddressModel> arrayDeque = this.walkthroughIndexQueue;
        if (arrayDeque != null && !arrayDeque.isEmpty() && arrayDeque != null) {
            arrayDeque.removeFirst();
        }
        logD$storefront_release(this.TAG, "tooltip visible and already shown stack size " + tooltipStack$storefront_release.size());
        if (Intrinsics.areEqual(str, "walkthrough") && (arrayList2 = tooltipData.getTooltipMap().get(str)) != null && !arrayList2.isEmpty()) {
            View anchor = tooltipData.getAnchor();
            ArrayList<Item> arrayList3 = tooltipData.getTooltipMap().get(str);
            Intrinsics.checkNotNull(arrayList3);
            sFPopupWindow.showAsDropDownForWalkThrough(anchor, arrayList3, tooltipStack$storefront_release.size(), (arrayDeque != null ? arrayDeque.size() : 0) + tooltipStack$storefront_release.size(), new Function0() { // from class: net.one97.storefront.widgets.component.tooltip.Bv3FS
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SfTooltipManager.showCurrentTooltip$lambda$11(this.njNibPNp);
                }
            }, new Function0() { // from class: net.one97.storefront.widgets.component.tooltip.VVpVRy
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SfTooltipManager.showCurrentTooltip$lambda$12(this.njNibPNp);
                }
            }, tooltipData.getId());
        } else if (Intrinsics.areEqual(str, "auto") || (Intrinsics.areEqual(str, "highlight") && (arrayList = tooltipData.getTooltipMap().get(str)) != null && !arrayList.isEmpty())) {
            View anchor2 = tooltipData.getAnchor();
            ArrayList<Item> arrayList4 = tooltipData.getTooltipMap().get(str);
            Intrinsics.checkNotNull(arrayList4);
            sFPopupWindow.showAsDropDownForAuto(anchor2, arrayList4, tooltipData.getId(), str);
        }
        logD$storefront_release(this.TAG, "showAsDropDown called for " + tooltipData.getId());
    }

    public final void showCustomTooltipForView(View view, Item item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        this.taskRegistry.showCustomTooltipForView$storefront_release(view, item);
    }

    @ExcludeFromJacocoGeneratedReport
    public final void showPopup$storefront_release() {
        LinkedHashMap<Integer, IWidgetProvider> sfWidgets;
        logD$storefront_release(this.TAG, "showPopup called");
        if (!this.hasVerticalEnabledTooltip) {
            logD$storefront_release(this.TAG, "showPopup() vertical has not enabled tooltip so returning");
            return;
        }
        SFPopupWindow sFPopupWindow = this.currentPopupWindow;
        if (sFPopupWindow == null || !sFPopupWindow.isShowing()) {
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null || recyclerView.getScrollState() != 0) {
                logD$storefront_release(this.TAG, "showPopup() is called but recyclerView State is not idle, so returning not showing pop up adding aborting logic if walkthrough case");
                if ("walkthrough".equals(this.tooltipType)) {
                    abortWalkthroughAfterDelay$storefront_release();
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, SFTooltipTaskModel> concurrentHashMap = this.tooltipTaskList;
            PriorityQueue<TooltipPopupData> priorityQueue = this.tooltipInViewPortQueue;
            logD$storefront_release(this.TAG, "showPopup called with tooltipInViewPortQueue size before deque " + priorityQueue.size());
            for (TooltipPopupData tooltipPopupData : priorityQueue) {
                logD$storefront_release(this.TAG, "showPopup called with tooltipInViewPortQueue viewPosition = " + tooltipPopupData.getViewPosition() + "," + tooltipPopupData.getItemPosition() + ", " + tooltipPopupData.getId());
            }
            TooltipPopupData tooltipPopupData2 = (TooltipPopupData) CollectionsKt.firstOrNull(priorityQueue);
            if (tooltipPopupData2 == null) {
                logD$storefront_release(this.TAG, "showPopup() , but TooltipData popped from tooltipInViewPortQueue is null , so returning not showing pop up for " + this.tooltipType);
                if (Intrinsics.areEqual("walkthrough", this.tooltipType)) {
                    abortWalkthroughAfterDelay$storefront_release();
                    return;
                }
                return;
            }
            updateToolTipDataViewPosition(tooltipPopupData2);
            ArrayDeque<TooltipViewAddressModel> arrayDeque = this.walkthroughIndexQueue;
            if (arrayDeque != null && !arrayDeque.isEmpty()) {
                ArrayDeque<TooltipViewAddressModel> arrayDeque2 = this.walkthroughIndexQueue;
                TooltipViewAddressModel tooltipViewAddressModelFirst = arrayDeque2 != null ? arrayDeque2.first() : null;
                logD$storefront_release(this.TAG, "currentTopWalkthroughIndex popped " + tooltipViewAddressModelFirst);
                if (!Intrinsics.areEqual(tooltipViewAddressModelFirst != null ? Integer.valueOf(tooltipViewAddressModelFirst.getViewIndex()) : null, Integer.valueOf(tooltipPopupData2.getViewPosition()))) {
                    logD$storefront_release(this.TAG, "showPopup() called but activeWalkthroughAddress is not same as tooltipData so returning not showing pop up");
                    abortWalkthroughAfterDelay$storefront_release();
                    return;
                }
            }
            priorityQueue.poll();
            if (concurrentHashMap.containsKey(tooltipPopupData2.getId())) {
                logD$storefront_release(this.TAG, "showPopup called with tooltipTaskList size " + concurrentHashMap.size());
                SFTooltipTaskModel sFTooltipTaskModel = concurrentHashMap.get(tooltipPopupData2.getId());
                if (sFTooltipTaskModel instanceof SFTooltipViewTaskModel) {
                    SFTooltipViewTaskModel sFTooltipViewTaskModel = (SFTooltipViewTaskModel) sFTooltipTaskModel;
                    sFTooltipViewTaskModel.getView().setTooltipShown(true);
                    Object obj = sFTooltipViewTaskModel.getView().getStateMap().get(SFConstants.PARENT_OBSTRUCTION_VIEW);
                    if (obj != null && (obj instanceof View)) {
                        ((View) obj).setVisibility(0);
                    }
                } else if (sFTooltipTaskModel instanceof SFTooltipItemTaskModel) {
                    SFTooltipItemTaskModel sFTooltipItemTaskModel = (SFTooltipItemTaskModel) sFTooltipTaskModel;
                    sFTooltipItemTaskModel.getItem().setTooltipShown(true);
                    Object obj2 = sFTooltipItemTaskModel.getItem().getStateMap().get(SFConstants.PARENT_OBSTRUCTION_VIEW);
                    if (obj2 != null && (obj2 instanceof View)) {
                        ((View) obj2).setVisibility(0);
                    }
                }
                TypeIntrinsics.asMutableMap(concurrentHashMap).remove(tooltipPopupData2.getId());
            } else if (tooltipPopupData2.getViewPosition() == -1 && Intrinsics.areEqual(this.tooltipType, "auto")) {
                ITooltipDataProvider iTooltipDataProvider = this.tooltipDataProvider;
                IWidgetProvider iWidgetProvider = (iTooltipDataProvider == null || (sfWidgets = iTooltipDataProvider.getSfWidgets()) == null) ? null : sfWidgets.get(110);
                BaseWidgetProvider baseWidgetProvider = iWidgetProvider instanceof BaseWidgetProvider ? (BaseWidgetProvider) iWidgetProvider : null;
                net.one97.storefront.modal.sfcommon.View view = baseWidgetProvider != null ? baseWidgetProvider.getView() : null;
                List<Item> items = view != null ? view.getItems() : null;
                logD$storefront_release(this.TAG, "showPopup called with auto is set for bottom nav , setting bottom tab visibility to true ");
                if (items != null) {
                    Iterator<T> it2 = items.iterator();
                    while (it2.hasNext()) {
                        Object obj3 = ((Item) it2.next()).getStateMap().get(SFConstants.PARENT_OBSTRUCTION_VIEW);
                        if (obj3 != null && (obj3 instanceof View)) {
                            logD$storefront_release(this.TAG, "showPopup called with auto is set for bottom nav , setting bottom tab visibility to true : fetched View Successfully ");
                            ((View) obj3).setVisibility(0);
                        }
                    }
                }
            }
            ArrayList<Item> arrayList = tooltipPopupData2.getTooltipMap().get(this.tooltipType);
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            showCurrentTooltip$storefront_release(tooltipPopupData2);
        }
    }

    public final String toolTipType() {
        return this.tooltipType;
    }

    public final void updateFinalWalkthroughList$storefront_release(List<TooltipViewAddressModel> walkthroughIndexList) {
        Intrinsics.checkNotNullParameter(walkthroughIndexList, "walkthroughIndexList");
        this.walkthroughController.updateFinalWalkthroughList$storefront_release(walkthroughIndexList);
    }

    @Override // net.one97.storefront.widgets.component.tooltip.ITooltipManager
    public void updateTooltipOnUpdate(int position) {
        List<TooltipViewAddressModel> pageWalkthroughList;
        ITooltipDataProvider iTooltipDataProvider = this.tooltipDataProvider;
        if (iTooltipDataProvider != null && (pageWalkthroughList = iTooltipDataProvider.getPageWalkthroughList()) != null) {
            ListIterator<TooltipViewAddressModel> listIterator = pageWalkthroughList.listIterator();
            while (listIterator.hasNext()) {
                TooltipViewAddressModel next = listIterator.next();
                if (next.getViewIndex() == position) {
                    listIterator.remove();
                } else if (next.getViewIndex() > position && next.getViewIndex() != 104) {
                    next.setViewIndex(next.getViewIndex() - 1);
                }
            }
        }
        ITooltipDataProvider iTooltipDataProvider2 = this.tooltipDataProvider;
        updateWalkthroughQueue(iTooltipDataProvider2 != null ? iTooltipDataProvider2.getPageWalkthroughList() : null);
    }

    public final void updateVisibleItemTooltipQueue$storefront_release() {
        this.viewportHelper.updateVisibleItemTooltipQueue();
    }

    public final void updateWalkthroughQueue(List<TooltipViewAddressModel> walkthroughIndexList) {
        this.walkthroughController.updateWalkthroughQueue$storefront_release(walkthroughIndexList);
    }

    public final void dismissCurrentTooltipPopup(final boolean isSkip) {
        Object objM429constructorimpl;
        logD$storefront_release("SFPopupWindow", "dismissCurrentTooltipPopup() called");
        final SFPopupWindow sFPopupWindow = this.currentPopupWindow;
        if (sFPopupWindow == null) {
            logD$storefront_release("SFPopupWindow", "dismissCurrentTooltipPopup() called currentPopUpWindow is null , clearing walkthroughIndexQueue");
            ArrayDeque<TooltipViewAddressModel> arrayDeque = this.walkthroughIndexQueue;
            if (arrayDeque != null) {
                arrayDeque.clear();
            }
            if (this.isWalkthroughStarted) {
                enableOutsideTouch();
                return;
            }
            return;
        }
        if (!sFPopupWindow.isShowing()) {
            logD$storefront_release("SFPopupWindow", "dismissCurrentTooltipPopup() called popupWindowIsNotShowing clearing WalkthroughQueue");
            if (Intrinsics.areEqual(this.tooltipType, "highlight")) {
                sFPopupWindow.dismissHighlightOverlay();
            }
            ArrayDeque<TooltipViewAddressModel> arrayDeque2 = this.walkthroughIndexQueue;
            if (arrayDeque2 != null) {
                arrayDeque2.clear();
            }
            if (this.isWalkthroughStarted) {
                enableOutsideTouch();
                return;
            }
            return;
        }
        if (sFPopupWindow.getDismissAnimation() == null || !Intrinsics.areEqual(this.tooltipType, "walkthrough")) {
            sFPopupWindow.dismiss();
            performDismissClickAction(isSkip);
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            View contentView = sFPopupWindow.getContentView();
            if (contentView != null) {
                contentView.startAnimation(sFPopupWindow.getDismissAnimation());
            }
            Handler handler = new Handler(Looper.getMainLooper());
            Runnable runnable = new Runnable() { // from class: net.one97.storefront.widgets.component.tooltip.NUIvmoc
                @Override // java.lang.Runnable
                public final void run() {
                    SfTooltipManager.dismissCurrentTooltipPopup$lambda$5$lambda$3$lambda$2(this.njNibPNp, sFPopupWindow, isSkip);
                }
            };
            AnimationSet dismissAnimation = sFPopupWindow.getDismissAnimation();
            objM429constructorimpl = Result.m429constructorimpl(Boolean.valueOf(handler.postDelayed(runnable, dismissAnimation != null ? dismissAnimation.getDuration() - ((long) 50) : 0L)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            logE$storefront_release("SFPopupWindow", "dismissCurrentTooltipPopup() exception " + thM432exceptionOrNullimpl.getMessage());
            sFPopupWindow.dismiss();
            performDismissClickAction(isSkip);
        }
        Result.m428boximpl(objM429constructorimpl);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:68:0x0102  */
    /* JADX WARN: Code duplicated, block: B:69:0x010b  */
    /* JADX WARN: Code duplicated, block: B:72:0x012c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0139  */
    /* JADX WARN: Code duplicated, block: B:77:0x013d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0141  */
    /* JADX WARN: Code duplicated, block: B:84:0x0154  */
    public final void showTooltip() {
        ArrayDeque<TooltipViewAddressModel> arrayDeque;
        ArrayDeque<TooltipViewAddressModel> arrayDeque2;
        Integer numValueOf;
        TooltipPopupData tooltipPopupDataPeek;
        Integer numValueOf2;
        ArrayDeque<TooltipViewAddressModel> arrayDeque3;
        int viewIndex;
        ArrayDeque<TooltipViewAddressModel> arrayDeque4;
        TooltipViewAddressModel tooltipViewAddressModelFirst;
        TooltipViewAddressModel tooltipViewAddressModelFirst2;
        TooltipViewAddressModel tooltipViewAddressModelFirst3;
        TooltipViewAddressModel tooltipViewAddressModelFirst4;
        ArrayDeque<TooltipViewAddressModel> arrayDeque5;
        logD$storefront_release(this.tooltipInitialisation, "showTooltip() called");
        TooltipViewProvider tooltipViewProvider = this.tooltipViewProvider;
        if (tooltipViewProvider != null && !tooltipViewProvider.isVerticalScreenActiveToShowTooltip()) {
            logD$storefront_release(this.tooltipInitialisation, "showTooltip called , but flyout is open so returning");
            if ("walkthrough".equals(this.tooltipType)) {
                enableOutsideTouch();
                abortWalkthroughAfterDelay$storefront_release();
                return;
            }
            return;
        }
        updateVisibleItemTooltipQueue$storefront_release();
        PriorityQueue<TooltipPopupData> priorityQueue = this.tooltipInViewPortQueue;
        if (Intrinsics.areEqual(this.tooltipType, "walkthrough") && (arrayDeque5 = this.walkthroughIndexQueue) != null && arrayDeque5.isEmpty()) {
            logE$storefront_release(this.tooltipInitialisation, "walkthrough queue is empty so returning");
            return;
        }
        if (Intrinsics.areEqual(this.tooltipType, "walkthrough") && this.isWalkthroughAborted) {
            logE$storefront_release(this.tooltipInitialisation, "walkthrough is aborted earlier so returning");
            return;
        }
        if (!Intrinsics.areEqual(this.tooltipType, "walkthrough") || this.isWalkthroughStarted) {
            logE$storefront_release(this.tooltipInitialisation, "showTooltip() called for auto type or walkthrough already started");
            if (priorityQueue.isEmpty()) {
                return;
            }
            if (Intrinsics.areEqual(this.tooltipType, "walkthrough") && !this.isTouchOutsideDisabled) {
                disableOutsideTouch$storefront_release();
            }
            showPopup$storefront_release();
            return;
        }
        if (!isRecyclerViewAtTop(this.recyclerView)) {
            logE$storefront_release(this.tooltipInitialisation, "User Has scrolled recyclerView Hence not enabling walkthrough");
            ArrayDeque<TooltipViewAddressModel> arrayDeque6 = this.walkthroughIndexQueue;
            if (arrayDeque6 != null) {
                arrayDeque6.clear();
            }
            enableOutsideTouch();
            return;
        }
        ArrayDeque<TooltipViewAddressModel> arrayDeque7 = this.walkthroughIndexQueue;
        Integer numValueOf3 = null;
        if (arrayDeque7 != null && !arrayDeque7.isEmpty()) {
            ArrayDeque<TooltipViewAddressModel> arrayDeque8 = this.walkthroughIndexQueue;
            Integer numValueOf4 = (arrayDeque8 == null || (tooltipViewAddressModelFirst4 = arrayDeque8.first()) == null) ? null : Integer.valueOf(tooltipViewAddressModelFirst4.getViewIndex());
            TooltipPopupData tooltipPopupDataPeek2 = priorityQueue.peek();
            if (!Intrinsics.areEqual(numValueOf4, tooltipPopupDataPeek2 != null ? Integer.valueOf(tooltipPopupDataPeek2.getViewPosition()) : null)) {
                if (!priorityQueue.isEmpty()) {
                    arrayDeque = this.walkthroughIndexQueue;
                    if (arrayDeque == null) {
                        String str = this.tooltipInitialisation;
                        arrayDeque2 = this.walkthroughIndexQueue;
                        if (arrayDeque2 != null) {
                            numValueOf = null;
                        } else {
                            numValueOf = null;
                        }
                        tooltipPopupDataPeek = priorityQueue.peek();
                        if (tooltipPopupDataPeek != null) {
                            numValueOf2 = Integer.valueOf(tooltipPopupDataPeek.getViewPosition());
                        } else {
                            numValueOf2 = null;
                        }
                        logE$storefront_release(str, "Item tooltip is not expected hence not showing tooltip " + numValueOf + " ,  " + numValueOf2);
                        arrayDeque3 = this.walkthroughIndexQueue;
                        if (arrayDeque3 != null) {
                            viewIndex = ModuleDescriptor.MODULE_VERSION;
                        } else {
                            viewIndex = ModuleDescriptor.MODULE_VERSION;
                        }
                        if (viewIndex < 0) {
                            arrayDeque4 = this.walkthroughIndexQueue;
                            if (arrayDeque4 != null) {
                                numValueOf3 = Integer.valueOf(tooltipViewAddressModelFirst.getViewIndex());
                            }
                            if (numValueOf3 != null) {
                                logE$storefront_release(this.tooltipInitialisation, "Item tooltip is not expected and widget is custom, hence calling sticky-text-header widget for index " + numValueOf3);
                                initializeWalkthrough$storefront_release();
                                checkScrollAndShowTooltip$storefront_release();
                            }
                        }
                    } else {
                        String str2 = this.tooltipInitialisation;
                        arrayDeque2 = this.walkthroughIndexQueue;
                        if (arrayDeque2 != null) {
                            numValueOf = null;
                        } else {
                            numValueOf = null;
                        }
                        tooltipPopupDataPeek = priorityQueue.peek();
                        if (tooltipPopupDataPeek != null) {
                            numValueOf2 = Integer.valueOf(tooltipPopupDataPeek.getViewPosition());
                        } else {
                            numValueOf2 = null;
                        }
                        logE$storefront_release(str2, "Item tooltip is not expected hence not showing tooltip " + numValueOf + " ,  " + numValueOf2);
                        arrayDeque3 = this.walkthroughIndexQueue;
                        if (arrayDeque3 != null) {
                            viewIndex = ModuleDescriptor.MODULE_VERSION;
                        } else {
                            viewIndex = ModuleDescriptor.MODULE_VERSION;
                        }
                        if (viewIndex < 0) {
                            arrayDeque4 = this.walkthroughIndexQueue;
                            if (arrayDeque4 != null) {
                                numValueOf3 = Integer.valueOf(tooltipViewAddressModelFirst.getViewIndex());
                            }
                            if (numValueOf3 != null) {
                                logE$storefront_release(this.tooltipInitialisation, "Item tooltip is not expected and widget is custom, hence calling sticky-text-header widget for index " + numValueOf3);
                                initializeWalkthrough$storefront_release();
                                checkScrollAndShowTooltip$storefront_release();
                            }
                        }
                    }
                    abortWalkthroughAfterDelay$storefront_release();
                    return;
                }
            }
        } else if (!priorityQueue.isEmpty()) {
            arrayDeque = this.walkthroughIndexQueue;
            if (arrayDeque == null && arrayDeque.isEmpty()) {
                logE$storefront_release(this.tooltipInitialisation, tqdchUKWAvwgVj.FoPxTLOkeK);
            } else {
                String str3 = this.tooltipInitialisation;
                arrayDeque2 = this.walkthroughIndexQueue;
                if (arrayDeque2 != null || (tooltipViewAddressModelFirst3 = arrayDeque2.first()) == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(tooltipViewAddressModelFirst3.getViewIndex());
                }
                tooltipPopupDataPeek = priorityQueue.peek();
                if (tooltipPopupDataPeek != null) {
                    numValueOf2 = Integer.valueOf(tooltipPopupDataPeek.getViewPosition());
                } else {
                    numValueOf2 = null;
                }
                logE$storefront_release(str3, "Item tooltip is not expected hence not showing tooltip " + numValueOf + " ,  " + numValueOf2);
                arrayDeque3 = this.walkthroughIndexQueue;
                if (arrayDeque3 != null || (tooltipViewAddressModelFirst2 = arrayDeque3.first()) == null) {
                    viewIndex = ModuleDescriptor.MODULE_VERSION;
                } else {
                    viewIndex = tooltipViewAddressModelFirst2.getViewIndex();
                }
                if (viewIndex < 0) {
                    arrayDeque4 = this.walkthroughIndexQueue;
                    if (arrayDeque4 != null && (tooltipViewAddressModelFirst = arrayDeque4.first()) != null) {
                        numValueOf3 = Integer.valueOf(tooltipViewAddressModelFirst.getViewIndex());
                    }
                    if (numValueOf3 != null && numValueOf3.intValue() == -3) {
                        logE$storefront_release(this.tooltipInitialisation, "Item tooltip is not expected and widget is custom, hence calling sticky-text-header widget for index " + numValueOf3);
                        initializeWalkthrough$storefront_release();
                        checkScrollAndShowTooltip$storefront_release();
                    }
                }
            }
            abortWalkthroughAfterDelay$storefront_release();
            return;
        }
        initializeWalkthrough$storefront_release();
        checkScrollAndShowTooltip$storefront_release();
    }
}
