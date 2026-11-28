package net.one97.storefront.widgets.component.tooltip;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolder;
import net.one97.storefront.view.viewholder.interfaces.IToolTipViewHolderKt;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.ISFContainerDataProvider;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\u0013\u001a\u00020\u0011J\u001b\u0010\u0014\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0000¢\u0006\u0002\b\u0018J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001dH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/TooltipViewportHelper;", "", "manager", "Lnet/one97/storefront/widgets/component/tooltip/SfTooltipManager;", "<init>", "(Lnet/one97/storefront/widgets/component/tooltip/SfTooltipManager;)V", RkpDetection.RKP_TAG, "", "tooltipListUpdate", "checkViewVisibilityByIndex", "", "viewPosition", "", "checkIfViewCompletelyVisible", SFConstants.VIEW, "Landroid/view/View;", "checkAndRemoveFromViewPortMap", "", "isCustomWidget", "updateVisibleItemTooltipQueue", "iterateTask", "taskList", "", "Lnet/one97/storefront/widgets/component/tooltip/SFTooltipTaskModel;", "iterateTask$storefront_release", "handleItemTooltipTask", "task", "Lnet/one97/storefront/widgets/component/tooltip/SFTooltipItemTaskModel;", "handleViewTooltipTask", "Lnet/one97/storefront/widgets/component/tooltip/SFTooltipViewTaskModel;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TooltipViewportHelper {
    public static final int $stable = 8;
    private final String TAG;
    private final SfTooltipManager manager;
    private final String tooltipListUpdate;

    public TooltipViewportHelper(SfTooltipManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.manager = manager;
        this.TAG = "SfTooltipPopupManager";
        this.tooltipListUpdate = "TooltipListUpdate";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean checkAndRemoveFromViewPortMap$lambda$1(TooltipViewportHelper tooltipViewportHelper, TooltipPopupData tooltipPopupData) {
        if (tooltipPopupData.getViewPosition() == -1) {
            tooltipViewportHelper.manager.logE$storefront_release(tooltipViewportHelper.TAG, "checkAndRemoveFromViewPortMap() called  checking for viewPosition = " + tooltipPopupData.getViewPosition() + " , not doing anything as this is bottom tab");
            return false;
        }
        tooltipViewportHelper.manager.logE$storefront_release(tooltipViewportHelper.TAG, "checkAndRemoveFromViewPortMap() called  checking for viewPosition = " + tooltipPopupData.getViewPosition() + " ,itemPosition =  " + tooltipPopupData.getItemPosition() + " ,id = " + tooltipPopupData.getId());
        if (tooltipViewportHelper.checkIfViewCompletelyVisible(tooltipPopupData.getAnchor())) {
            return (tooltipViewportHelper.checkViewVisibilityByIndex(tooltipPopupData.getViewPosition()) || tooltipViewportHelper.isCustomWidget(tooltipPopupData.getViewPosition())) ? false : true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean checkAndRemoveFromViewPortMap$lambda$2(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    public final void checkAndRemoveFromViewPortMap() {
        SfTooltipManager sfTooltipManager = this.manager;
        sfTooltipManager.logE$storefront_release(this.TAG, "checkAndRemoveFromViewPortMap() called before removing list : " + sfTooltipManager.getTooltipInViewPortQueue$storefront_release());
        PriorityQueue<TooltipPopupData> tooltipInViewPortQueue$storefront_release = this.manager.getTooltipInViewPortQueue$storefront_release();
        final Function1 function1 = new Function1() { // from class: net.one97.storefront.widgets.component.tooltip.JmXmcSi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TooltipViewportHelper.checkAndRemoveFromViewPortMap$lambda$1(this.njNibPNp, (TooltipPopupData) obj));
            }
        };
        tooltipInViewPortQueue$storefront_release.removeIf(new Predicate() { // from class: net.one97.storefront.widgets.component.tooltip.Jg4Z0Io9
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TooltipViewportHelper.checkAndRemoveFromViewPortMap$lambda$2(function1, obj);
            }
        });
        SfTooltipManager sfTooltipManager2 = this.manager;
        sfTooltipManager2.logE$storefront_release(this.TAG, "checkAndRemoveFromViewPortMap() called  after removing list : " + sfTooltipManager2.getTooltipInViewPortQueue$storefront_release());
    }

    public final boolean checkIfViewCompletelyVisible(View view) {
        CustomAction customAction;
        ISFContainerDataProvider isfContainerDataProvider;
        Function0<List<View>> pageObstructions;
        Intrinsics.checkNotNullParameter(view, "view");
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        boolean localVisibleRect = view.getLocalVisibleRect(rect);
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect2);
        this.manager.logD$storefront_release(this.TAG, "Checking Item in ViewPort " + rect + " " + rect2);
        this.manager.logD$storefront_release(this.TAG, "Checking for visibility " + localVisibleRect + " " + globalVisibleRect + " isAttached " + view.isAttachedToWindow());
        if (rect2.equals(rect) || !localVisibleRect || !globalVisibleRect) {
            return false;
        }
        if (!view.isAttachedToWindow()) {
            this.manager.logD$storefront_release(this.TAG, "view was not AttachedToWindow " + view.isAttachedToWindow());
            return false;
        }
        double dHeight = (((double) (rect2.height() * rect2.width())) / ((double) (view.getMeasuredHeight() * view.getMeasuredWidth()))) * ((double) 100);
        boolean z10 = dHeight == 100.0d;
        this.manager.logD$storefront_release(this.TAG, "view fullyVisible =  " + z10 + " , returning " + z10 + " , viewVisibleAreaPercentage = " + dHeight);
        if (!Intrinsics.areEqual(this.manager.getTooltipType(), "walkthrough")) {
            RecyclerView recyclerView = this.manager.getRecyclerView();
            RecyclerView.GU39Hcg adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            SFRVHybridAdapter sFRVHybridAdapter = adapter instanceof SFRVHybridAdapter ? (SFRVHybridAdapter) adapter : null;
            List<View> listInvoke = (sFRVHybridAdapter == null || (customAction = sFRVHybridAdapter.getCustomAction()) == null || (isfContainerDataProvider = customAction.getIsfContainerDataProvider()) == null || (pageObstructions = isfContainerDataProvider.getPageObstructions()) == null) ? null : pageObstructions.invoke();
            if ((listInvoke instanceof ArrayList ? (ArrayList) listInvoke : null) != null && !listInvoke.isEmpty()) {
                for (View view2 : (ArrayList) listInvoke) {
                    if (view2 != null) {
                        if (view2.getVisibility() == 0) {
                            Rect rect3 = new Rect();
                            view2.getGlobalVisibleRect(rect3);
                            this.manager.logD$storefront_release(this.TAG, "checking view is obstructed by obstruction view for " + view2 + " " + rect3);
                            if (Rect.intersects(rect2, rect3)) {
                                this.manager.logD$storefront_release(this.TAG, "view is obstructed by obstruction view");
                                return false;
                            }
                        } else {
                            this.manager.logD$storefront_release(this.TAG, "obstruction view is not visible : " + view2.getVisibility() + " , " + view2);
                        }
                    }
                }
            }
        }
        return z10;
    }

    @ExcludeFromJacocoGeneratedReport
    public final boolean checkViewVisibilityByIndex(int viewPosition) {
        RecyclerView recyclerView = this.manager.getRecyclerView();
        RecyclerView.VI3TfJlk layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        Integer numValueOf = linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition()) : null;
        Integer numValueOf2 = linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.findLastVisibleItemPosition()) : null;
        this.manager.logD$storefront_release("SfTooltipManager", "checkViewVisibilityByIndex firstVisiblePosition " + numValueOf + " lastVisiblePosition " + numValueOf2 + " viewPosition " + viewPosition);
        if (numValueOf == null || numValueOf2 == null) {
            return true;
        }
        return numValueOf.intValue() <= viewPosition && viewPosition <= numValueOf2.intValue();
    }

    @ExcludeFromJacocoGeneratedReport
    public final void handleItemTooltipTask(SFTooltipItemTaskModel task) {
        Intrinsics.checkNotNullParameter(task, "task");
        IToolTipViewHolder<?> vh2 = task.getVh();
        if (vh2 == null) {
            return;
        }
        View widgetViewForTooltip = vh2.getWidgetViewForTooltip(task.getItem());
        this.manager.logD$storefront_release(this.tooltipListUpdate, "handleItemTooltipTask() called for" + task.getItem().getmName() + " with pos " + task.getViewPos() + " itemPos: " + task.getItemPos());
        ArrayList<Item> arrayList = task.getItem().getTooltipMap().get(this.manager.getTooltipType());
        if (arrayList != null && !arrayList.isEmpty() && Intrinsics.areEqual(task.getItem().getParentType(), "floating-nav") && widgetViewForTooltip != null) {
            task.setViewPos(Intrinsics.areEqual("walkthrough", this.manager.getTooltipType()) ? 104 : -2);
            String id2 = task.getId();
            int viewPos = task.getViewPos();
            int itemPos = task.getItemPos();
            HashMap<String, ArrayList<Item>> tooltipMap = task.getItem().getTooltipMap();
            Intrinsics.checkNotNullExpressionValue(tooltipMap, "getTooltipMap(...)");
            String parentId = task.getItem().getParentId();
            Intrinsics.checkNotNullExpressionValue(parentId, "getParentId(...)");
            TooltipPopupData tooltipPopupData = new TooltipPopupData(id2, widgetViewForTooltip, viewPos, itemPos, false, tooltipMap, parentId);
            PriorityQueue<TooltipPopupData> tooltipInViewPortQueue$storefront_release = this.manager.getTooltipInViewPortQueue$storefront_release();
            if (tooltipInViewPortQueue$storefront_release.contains(tooltipPopupData) || this.manager.getToolTipShownMap$storefront_release().containsKey(task.getId())) {
                return;
            }
            tooltipInViewPortQueue$storefront_release.add(tooltipPopupData);
            this.manager.logD$storefront_release(this.tooltipListUpdate, "handleItemTooltipTask() called for floating nav" + task.getItem().getmName() + " with pos " + task.getViewPos() + " itemPos: " + task.getItemPos());
            return;
        }
        ArrayList<Item> arrayList2 = task.getItem().getTooltipMap().get(this.manager.getTooltipType());
        if (arrayList2 == null || arrayList2.isEmpty() || widgetViewForTooltip == null || !checkIfViewCompletelyVisible(widgetViewForTooltip) || !checkViewVisibilityByIndex(task.getViewPos())) {
            SfTooltipManager sfTooltipManager = this.manager;
            String str = this.tooltipListUpdate;
            String str2 = task.getItem().getmName();
            int viewPos2 = task.getViewPos();
            int itemPos2 = task.getItemPos();
            ArrayList<Item> arrayList3 = task.getItem().getTooltipMap().get(this.manager.getTooltipType());
            boolean z10 = arrayList3 == null || arrayList3.isEmpty();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("handleItemTooltipTask() item is not Visible: ");
            sb2.append(str2);
            sb2.append(" with pos");
            sb2.append(viewPos2);
            sb2.append(" ");
            sb2.append(itemPos2);
            sb2.append(" tooltipMap=");
            sb2.append(!z10);
            sb2.append(" ,  view: ");
            sb2.append(widgetViewForTooltip);
            sfTooltipManager.logE$storefront_release(str, sb2.toString());
            return;
        }
        this.manager.logD$storefront_release(this.tooltipListUpdate, "handleItemTooltipTask() item is Visible: " + task.getItem().getmName() + " with pos" + task.getViewPos() + " " + task.getItemPos());
        String id3 = task.getId();
        int viewPos3 = task.getViewPos();
        int itemPos3 = task.getItemPos();
        HashMap<String, ArrayList<Item>> tooltipMap2 = task.getItem().getTooltipMap();
        Intrinsics.checkNotNullExpressionValue(tooltipMap2, "getTooltipMap(...)");
        String parentId2 = task.getItem().getParentId();
        Intrinsics.checkNotNullExpressionValue(parentId2, "getParentId(...)");
        TooltipPopupData tooltipPopupData2 = new TooltipPopupData(id3, widgetViewForTooltip, viewPos3, itemPos3, false, tooltipMap2, parentId2);
        PriorityQueue<TooltipPopupData> tooltipInViewPortQueue$storefront_release2 = this.manager.getTooltipInViewPortQueue$storefront_release();
        if (tooltipInViewPortQueue$storefront_release2.contains(tooltipPopupData2) || this.manager.getToolTipShownMap$storefront_release().containsKey(task.getId())) {
            this.manager.logD$storefront_release(this.tooltipListUpdate, "handleItemTooltipTask() item already in Queue: " + task.getItem().getmName() + " with pos" + task.getViewPos() + " " + task.getItemPos());
        } else {
            tooltipInViewPortQueue$storefront_release2.add(tooltipPopupData2);
        }
        this.manager.logD$storefront_release(this.tooltipListUpdate, task.getId() + " " + task.getItem().getmName() + " added to Queue with pos" + task.getViewPos() + " " + task.getItemPos());
    }

    @ExcludeFromJacocoGeneratedReport
    public final void handleViewTooltipTask(SFTooltipViewTaskModel task) {
        String string;
        Map<String, ArrayList<Item>> tooltipMap;
        String string2;
        Intrinsics.checkNotNullParameter(task, "task");
        IToolTipViewHolder<?> vh2 = task.getVh();
        if (vh2 == null) {
            return;
        }
        View widgetViewForTooltip = vh2.getWidgetViewForTooltip(task.getView(), this.manager.getTooltipType());
        ArrayList<Item> arrayList = task.getView().getTooltipMap().get(this.manager.getTooltipType());
        if (arrayList != null && !arrayList.isEmpty() && Intrinsics.areEqual(task.getView().getType(), "floating-nav") && widgetViewForTooltip != null) {
            task.setViewPos(Intrinsics.areEqual("walkthrough", this.manager.getTooltipType()) ? 104 : -2);
            String id2 = task.getId();
            int viewPos = task.getViewPos();
            int itemPos = task.getItemPos();
            Map<String, ArrayList<Item>> tooltipMap2 = task.getView().getTooltipMap();
            Intrinsics.checkNotNullExpressionValue(tooltipMap2, "getTooltipMap(...)");
            Long id3 = task.getView().getId();
            TooltipPopupData tooltipPopupData = new TooltipPopupData(id2, widgetViewForTooltip, viewPos, itemPos, false, tooltipMap2, (id3 == null || (string2 = id3.toString()) == null) ? "" : string2);
            PriorityQueue<TooltipPopupData> tooltipInViewPortQueue$storefront_release = this.manager.getTooltipInViewPortQueue$storefront_release();
            if (tooltipInViewPortQueue$storefront_release.contains(tooltipPopupData) || this.manager.getToolTipShownMap$storefront_release().containsKey(task.getId())) {
                return;
            }
            tooltipInViewPortQueue$storefront_release.add(tooltipPopupData);
            this.manager.logD$storefront_release(this.tooltipListUpdate, "handleViewTooltipTask() called for floating nav" + task.getView().getTitle() + " with pos " + task.getViewPos() + " itemPos: " + task.getItemPos());
            return;
        }
        net.one97.storefront.modal.sfcommon.View view = task.getView();
        ArrayList<Item> arrayList2 = (view == null || (tooltipMap = view.getTooltipMap()) == null) ? null : tooltipMap.get(this.manager.getTooltipType());
        if (arrayList2 == null || arrayList2.isEmpty() || widgetViewForTooltip == null || !checkIfViewCompletelyVisible(widgetViewForTooltip) || !checkViewVisibilityByIndex(task.getViewPos())) {
            SfTooltipManager sfTooltipManager = this.manager;
            String str = this.tooltipListUpdate;
            String title = task.getView().getTitle();
            int vHPositionInAdapter = IToolTipViewHolderKt.getVHPositionInAdapter(task.getVh());
            int viewPos2 = task.getViewPos();
            int itemPos2 = task.getItemPos();
            Object tag = widgetViewForTooltip != null ? widgetViewForTooltip.getTag() : null;
            String id4 = task.getId();
            boolean z10 = widgetViewForTooltip != null;
            ArrayList<Item> arrayList3 = task.getView().getTooltipMap().get(this.manager.getTooltipType());
            sfTooltipManager.logE$storefront_release(str, "handleViewTooltipTask(): View not visible " + title + " " + vHPositionInAdapter + " " + viewPos2 + " " + itemPos2 + " " + tag + " " + id4 + " isViewNull: " + z10 + " , tooltipMap=" + (!(arrayList3 == null || arrayList3.isEmpty())) + " ");
            return;
        }
        this.manager.logD$storefront_release(this.tooltipListUpdate, "handleViewTooltipTask(): " + task.getView().getTitle() + " " + IToolTipViewHolderKt.getVHPositionInAdapter(task.getVh()) + " " + task.getViewPos() + " " + task.getItemPos() + " " + widgetViewForTooltip.getTag() + " " + task.getId());
        String id5 = task.getId();
        int viewPos3 = task.getViewPos();
        int itemPos3 = task.getItemPos();
        Map<String, ArrayList<Item>> tooltipMap3 = task.getView().getTooltipMap();
        Intrinsics.checkNotNullExpressionValue(tooltipMap3, "getTooltipMap(...)");
        Long id6 = task.getView().getId();
        TooltipPopupData tooltipPopupData2 = new TooltipPopupData(id5, widgetViewForTooltip, viewPos3, itemPos3, false, tooltipMap3, (id6 == null || (string = id6.toString()) == null) ? "" : string);
        PriorityQueue<TooltipPopupData> tooltipInViewPortQueue$storefront_release2 = this.manager.getTooltipInViewPortQueue$storefront_release();
        if (tooltipInViewPortQueue$storefront_release2.contains(tooltipPopupData2) || this.manager.getToolTipShownMap$storefront_release().containsKey(task.getId())) {
            return;
        }
        tooltipInViewPortQueue$storefront_release2.add(tooltipPopupData2);
    }

    public final boolean isCustomWidget(int viewPosition) {
        return viewPosition == -3 || viewPosition == -1;
    }

    public final void iterateTask$storefront_release(List<? extends SFTooltipTaskModel> taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        for (SFTooltipTaskModel sFTooltipTaskModel : taskList) {
            if (sFTooltipTaskModel instanceof SFTooltipItemTaskModel) {
                this.manager.handleItemTooltipTask((SFTooltipItemTaskModel) sFTooltipTaskModel);
            } else if (sFTooltipTaskModel instanceof SFTooltipViewTaskModel) {
                this.manager.handleViewTooltipTask((SFTooltipViewTaskModel) sFTooltipTaskModel);
            }
        }
    }

    public final void updateVisibleItemTooltipQueue() {
        ArrayList arrayList = new ArrayList(this.manager.getTooltipTaskList$storefront_release().values());
        this.manager.logD$storefront_release(this.tooltipListUpdate, "tooltipTaskList Task size is " + arrayList.size());
        if (arrayList.isEmpty()) {
            return;
        }
        iterateTask$storefront_release(arrayList);
    }
}
