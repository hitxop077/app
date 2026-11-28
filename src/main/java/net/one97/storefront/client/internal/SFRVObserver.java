package net.one97.storefront.client.internal;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.storefront.ads.SfAdsManager;
import net.one97.storefront.common.ISFOnScrollListener;
import net.one97.storefront.modal.SFPulseTaskModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.widgets.component.tooltip.SfTooltipManager;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@ExcludeFromJacocoGeneratedReport
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001CB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001cJ'\u0010$\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0000¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010%¢\u0006\u0004\b'\u0010(J!\u0010-\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010*\u001a\u00020)H\u0000¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b.\u0010\u0010J\u0015\u0010/\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b/\u0010\u0010J\u0015\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u0012¢\u0006\u0004\b1\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0018\u0010&\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00103R\"\u00105\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001f048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u00100\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010:R\u001c\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00190;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0017\u0010?\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lnet/one97/storefront/client/internal/SFRVObserver;", "", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroid/app/Activity;", "hostActivity", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/app/Activity;)V", "", "Lnet/one97/storefront/modal/SFPulseTaskModel;", "taskList", "", "iterateTask", "(Ljava/util/List;)V", "task", "registerVH", "(Lnet/one97/storefront/modal/SFPulseTaskModel;)V", "unregisterVH", "", "msg", "logD", "(Ljava/lang/String;)V", Item.KEY_TAG, "logd", "(Ljava/lang/String;Ljava/lang/String;)V", "Lnet/one97/storefront/common/ISFOnScrollListener;", "vh", "attachISFOnScrollListener", "(Lnet/one97/storefront/common/ISFOnScrollListener;)V", "deattachISFOnScrollListener", "recyclerView", "", "dx", "dy", "executeOnScroll$storefront_release", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "executeOnScroll", "Lnet/one97/storefront/widgets/component/tooltip/SfTooltipManager;", "tooltipManager", "setTooltipManager", "(Lnet/one97/storefront/widgets/component/tooltip/SfTooltipManager;)V", "", "fromScroll", "handleTaskV3$storefront_release", "(Lnet/one97/storefront/modal/SFPulseTaskModel;Z)Z", "handleTaskV3", "handleImpression", "handleAdsViewability", "screenName", "setScreenName", "Landroidx/recyclerview/widget/RecyclerView;", "Lnet/one97/storefront/widgets/component/tooltip/SfTooltipManager;", "Ljava/util/concurrent/ConcurrentHashMap;", "activeTaskList", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/QLaNltKD;", "coroutineScope", "Lkotlinx/coroutines/QLaNltKD;", "Ljava/lang/String;", "", "listofISFOnScrollListener", "Ljava/util/List;", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "scrollListener", "Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "getScrollListener", "()Landroidx/recyclerview/widget/RecyclerView$AXWzg4r;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFRVObserver {
    private ConcurrentHashMap<SFPulseTaskModel, Integer> activeTaskList;
    private QLaNltKD coroutineScope;
    private List<ISFOnScrollListener> listofISFOnScrollListener;
    private final RecyclerView rv;
    private String screenName;
    private final RecyclerView.AXWzg4r scrollListener;
    private SfTooltipManager tooltipManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<String> TAG$delegate = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.client.internal.Gyx10a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SFRVObserver.TAG_delegate$lambda$4();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lnet/one97/storefront/client/internal/SFRVObserver$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "TAG$delegate", "Lkotlin/Lazy;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return (String) SFRVObserver.TAG$delegate.getValue();
        }

        private Companion() {
        }
    }

    public SFRVObserver(RecyclerView rv, Activity activity) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        this.rv = rv;
        this.listofISFOnScrollListener = new ArrayList();
        SFRVObserver$scrollListener$1 sFRVObserver$scrollListener$1 = new SFRVObserver$scrollListener$1(this);
        this.scrollListener = sFRVObserver$scrollListener$1;
        this.activeTaskList = new ConcurrentHashMap<>();
        this.coroutineScope = YcaGN.eszJ2B0a(Q5YIo.eLbhX59K());
        rv.addOnScrollListener(sFRVObserver$scrollListener$1);
        logD("RV Observer init " + this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TAG_delegate$lambda$4() {
        return SFRVObserver.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleImpression$lambda$3(SFRVObserver sFRVObserver, SFPulseTaskModel sFPulseTaskModel) {
        if (handleTaskV3$storefront_release$default(sFRVObserver, sFPulseTaskModel, false, 2, null)) {
            sFRVObserver.logD("Pulse fired for " + sFPulseTaskModel + " not saving in list for observer");
            return;
        }
        sFRVObserver.logD("Pulse not fired for " + sFPulseTaskModel + " saving in list for observer");
        sFRVObserver.registerVH(sFPulseTaskModel);
    }

    public static /* synthetic */ boolean handleTaskV3$storefront_release$default(SFRVObserver sFRVObserver, SFPulseTaskModel sFPulseTaskModel, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return sFRVObserver.handleTaskV3$storefront_release(sFPulseTaskModel, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void iterateTask(List<SFPulseTaskModel> taskList) {
        logD("Task list " + taskList);
        Iterator<T> it2 = taskList.iterator();
        while (it2.hasNext()) {
            handleTaskV3$storefront_release((SFPulseTaskModel) it2.next(), true);
        }
    }

    private final void registerVH(SFPulseTaskModel task) {
        this.activeTaskList.put(task, 1);
        logD("Item saved " + task + " " + task.hashCode() + " " + this.activeTaskList);
    }

    private final void unregisterVH(SFPulseTaskModel task) {
        this.activeTaskList.remove(task);
    }

    public final void attachISFOnScrollListener(ISFOnScrollListener vh2) {
        Intrinsics.checkNotNullParameter(vh2, "vh");
        this.listofISFOnScrollListener.add(vh2);
    }

    public final void deattachISFOnScrollListener(ISFOnScrollListener vh2) {
        Intrinsics.checkNotNullParameter(vh2, "vh");
        this.listofISFOnScrollListener.remove(vh2);
    }

    public final void executeOnScroll$storefront_release(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        logD("Task size is " + this.activeTaskList.size() + " || " + this.screenName);
        if (!this.activeTaskList.isEmpty()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(this.coroutineScope, null, null, new SFRVObserver$executeOnScroll$1(this, null), 3, null);
        }
        Iterator<T> it2 = this.listofISFOnScrollListener.iterator();
        while (it2.hasNext()) {
            ((ISFOnScrollListener) it2.next()).onScrolled(recyclerView, dx, dy);
        }
        SfAdsManager sfAdsManager = SfAdsManager.INSTANCE;
        String str = this.screenName;
        if (str == null) {
            str = "";
        }
        sfAdsManager.recheckViewabilityOnExistingAdsView(str);
    }

    public final RecyclerView.AXWzg4r getScrollListener() {
        return this.scrollListener;
    }

    public final void handleAdsViewability(SFPulseTaskModel task) {
        Intrinsics.checkNotNullParameter(task, "task");
    }

    public final void handleImpression(final SFPulseTaskModel task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Item item = task.getItem();
        if (item.getAddedtoGA().booleanValue()) {
            logD("Pulse already fired for " + task);
            return;
        }
        if (item.isCacheResponse()) {
            logD("Cache response so not cheking for rect calculation " + task);
            return;
        }
        View widgetView = task.getVh().getWidgetView(item);
        if (widgetView != null) {
            widgetView.post(new Runnable() { // from class: net.one97.storefront.client.internal.VI3TfJlk
                @Override // java.lang.Runnable
                public final void run() {
                    SFRVObserver.handleImpression$lambda$3(this.njNibPNp, task);
                }
            });
        }
    }

    public final boolean handleTaskV3$storefront_release(SFPulseTaskModel task, boolean fromScroll) {
        Intrinsics.checkNotNullParameter(task, "task");
        logD("checking for " + task.getItem().getmName());
        View widgetView = task.getVh().getWidgetView(task.getItem());
        if (widgetView == null) {
            logD("Item not attached but pulse called, ignoring it. " + task);
            return false;
        }
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        boolean localVisibleRect = widgetView.getLocalVisibleRect(rect);
        boolean globalVisibleRect = widgetView.getGlobalVisibleRect(rect2);
        logD("Checking Item in ViewPort " + rect + " " + rect2);
        logD("Checking for visibility " + localVisibleRect + " " + globalVisibleRect + " isAttached " + widgetView.isAttachedToWindow());
        if (rect2.equals(rect)) {
            logD("Item Not in ViewPort " + rect + " " + rect2 + " " + task + "  Thread = " + Thread.currentThread().getName());
            return false;
        }
        if (!localVisibleRect || !globalVisibleRect) {
            logD("some Rect is not visible for " + task);
            return false;
        }
        if (!widgetView.isAttachedToWindow()) {
            logD("view was not AttachedToWindow " + widgetView.isAttachedToWindow());
            return false;
        }
        logD("Rect unequal " + rect + " " + rect2 + " " + task + "   Thread = " + Thread.currentThread().getName() + " fromscroll = " + fromScroll);
        int iHeight = rect2.height();
        int measuredHeight = widgetView.getMeasuredHeight();
        int iWidth = rect2.width();
        int measuredWidth = widgetView.getMeasuredWidth();
        double d10 = (((double) (iHeight * iWidth)) / ((double) (measuredHeight * measuredWidth))) * ((double) 100);
        boolean z10 = d10 == 100.0d;
        if (z10) {
            logD("Item Full visible  VisibleHeight " + iHeight + " viusible width " + iWidth + " height " + measuredHeight + " width " + measuredWidth);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Item fully in ViewPort ");
            sb2.append(task);
            sb2.append("  ");
            sb2.append(d10);
            logD(sb2.toString());
            task.getCalback().invoke();
            unregisterVH(task);
            return z10;
        }
        logD("Item partiall visible  VisibleHeight " + iHeight + " viusible width " + iWidth + " height " + measuredHeight + " width " + measuredWidth);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Item partially in ViewPort ");
        sb3.append(task);
        sb3.append("   ");
        sb3.append(d10);
        logD(sb3.toString());
        task.getCalback().invoke();
        unregisterVH(task);
        return true;
    }

    public final void setScreenName(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.screenName = screenName;
    }

    public final void setTooltipManager(SfTooltipManager tooltipManager) {
        this.tooltipManager = tooltipManager;
        logd("tooltip", "tooltipManager setTooltipManager SFRVObserver" + tooltipManager);
    }

    private final void logD(String msg) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logd(String tag, String msg) {
    }
}
