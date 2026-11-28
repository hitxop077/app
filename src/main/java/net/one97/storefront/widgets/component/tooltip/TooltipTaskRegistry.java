package net.one97.storefront.widgets.component.tooltip;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.providers.BaseWidgetProvider;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\rJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\b\u0011J=\u0010\u0012\u001a\u00020\t2&\u0010\u0013\u001a\"\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014j\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u00172\u0006\u0010\u0018\u001a\u00020\u0015H\u0001¢\u0006\u0002\b\u0019J\u001d\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0000¢\u0006\u0002\b\u001fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lnet/one97/storefront/widgets/component/tooltip/TooltipTaskRegistry;", "", "manager", "Lnet/one97/storefront/widgets/component/tooltip/SfTooltipManager;", "<init>", "(Lnet/one97/storefront/widgets/component/tooltip/SfTooltipManager;)V", "tooltipListUpdate", "", "handleTooltip", "", "task", "Lnet/one97/storefront/widgets/component/tooltip/SFTooltipTaskModel;", "registerTooltipVH", "registerTooltipVH$storefront_release", "updateToolTipDataViewPosition", "tooltipPopupData", "Lnet/one97/storefront/widgets/component/tooltip/TooltipPopupData;", "updateToolTipDataViewPosition$storefront_release", "addAutoTooltipForCustomWidget", "sfWidgets", "Ljava/util/LinkedHashMap;", "", "Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;", "Lkotlin/collections/LinkedHashMap;", "widgetType", "addAutoTooltipForCustomWidget$storefront_release", "showCustomTooltipForView", SFConstants.VIEW, "Landroid/view/View;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "showCustomTooltipForView$storefront_release", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TooltipTaskRegistry {
    public static final int $stable = 8;
    private final SfTooltipManager manager;
    private final String tooltipListUpdate;

    public TooltipTaskRegistry(SfTooltipManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.manager = manager;
        this.tooltipListUpdate = "TooltipListUpdate";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleTooltip$lambda$0(TooltipTaskRegistry tooltipTaskRegistry, SFTooltipTaskModel sFTooltipTaskModel) {
        tooltipTaskRegistry.registerTooltipVH$storefront_release(sFTooltipTaskModel);
        SfTooltipManager sfTooltipManager = tooltipTaskRegistry.manager;
        sfTooltipManager.logD$storefront_release(sfTooltipManager.getTAG(), "Tooltip not shown for " + sFTooltipTaskModel + "  ,  " + sFTooltipTaskModel.getId() + " saving in list for observer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleTooltip$lambda$1(TooltipTaskRegistry tooltipTaskRegistry, SFTooltipTaskModel sFTooltipTaskModel) {
        tooltipTaskRegistry.registerTooltipVH$storefront_release(sFTooltipTaskModel);
        SfTooltipManager sfTooltipManager = tooltipTaskRegistry.manager;
        sfTooltipManager.logD$storefront_release(sfTooltipManager.getTAG(), "Tooltip not shown for " + sFTooltipTaskModel + " ,  " + sFTooltipTaskModel.getId() + " saving in list for observer");
    }

    @ExcludeFromJacocoGeneratedReport
    public final void addAutoTooltipForCustomWidget$storefront_release(LinkedHashMap<Integer, IWidgetProvider> sfWidgets, int widgetType) {
        String string;
        View view;
        IWidgetProvider iWidgetProvider = sfWidgets != null ? sfWidgets.get(Integer.valueOf(widgetType)) : null;
        BaseWidgetProvider baseWidgetProvider = iWidgetProvider instanceof BaseWidgetProvider ? (BaseWidgetProvider) iWidgetProvider : null;
        List<Item> items = (baseWidgetProvider == null || (view = baseWidgetProvider.getView()) == null) ? null : view.getItems();
        if (items != null) {
            int i10 = 0;
            for (Object obj : items) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Item item = (Item) obj;
                SfTooltipManager sfTooltipManager = this.manager;
                sfTooltipManager.logD$storefront_release(sfTooltipManager.getTAG(), "addAutoTooltipForCustomWidget called for widgetType " + widgetType + " , " + item.getmName() + " , " + item.getTooltipMap());
                HashMap<String, ArrayList<Item>> tooltipMap = item.getTooltipMap();
                ArrayList<Item> arrayList = tooltipMap != null ? tooltipMap.get("auto") : null;
                if (arrayList != null && !arrayList.isEmpty()) {
                    TooltipViewProvider tooltipViewProvider = this.manager.getTooltipViewProvider();
                    android.view.View tooltipView = tooltipViewProvider != null ? tooltipViewProvider.getTooltipView(widgetType, i10) : null;
                    if (tooltipView != null) {
                        String str = item.getmId();
                        Intrinsics.checkNotNullExpressionValue(str, "getmId(...)");
                        int i12 = widgetType == 107 ? -3 : -1;
                        HashMap<String, ArrayList<Item>> tooltipMap2 = item.getTooltipMap();
                        Intrinsics.checkNotNull(tooltipMap2);
                        String parentId = item.getParentId();
                        if (parentId == null || (string = parentId.toString()) == null) {
                            string = "";
                        }
                        TooltipPopupData tooltipPopupData = new TooltipPopupData(str, tooltipView, i12, i10, false, tooltipMap2, string);
                        PriorityQueue<TooltipPopupData> tooltipInViewPortQueue$storefront_release = this.manager.getTooltipInViewPortQueue$storefront_release();
                        if (!tooltipInViewPortQueue$storefront_release.contains(tooltipPopupData)) {
                            tooltipInViewPortQueue$storefront_release.add(tooltipPopupData);
                        }
                    } else {
                        SfTooltipManager sfTooltipManager2 = this.manager;
                        sfTooltipManager2.logD$storefront_release(sfTooltipManager2.getTAG(), "addAutoTooltipForCustomWidget called for widgetType " + widgetType + " , " + item.getmName() + " , " + item.getTooltipMap() + " , customWidgetView is null");
                    }
                }
                i10 = i11;
            }
        }
    }

    public final void handleTooltip(final SFTooltipTaskModel task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!(task instanceof SFTooltipItemTaskModel)) {
            if (task instanceof SFTooltipViewTaskModel) {
                SfTooltipManager sfTooltipManager = this.manager;
                sfTooltipManager.logD$storefront_release(sfTooltipManager.getTAG(), "HandleTooltip called for view Model " + task + " ," + task.getId());
                SFTooltipViewTaskModel sFTooltipViewTaskModel = (SFTooltipViewTaskModel) task;
                if (!sFTooltipViewTaskModel.getView().isTooltipShown()) {
                    android.view.View widgetViewForTooltip = task.getVh().getWidgetViewForTooltip(sFTooltipViewTaskModel.getView(), this.manager.getTooltipType());
                    if (widgetViewForTooltip != null) {
                        widgetViewForTooltip.post(new Runnable() { // from class: net.one97.storefront.widgets.component.tooltip.AXWzg4r
                            @Override // java.lang.Runnable
                            public final void run() {
                                TooltipTaskRegistry.handleTooltip$lambda$1(this.njNibPNp, task);
                            }
                        });
                        return;
                    }
                    return;
                }
                SfTooltipManager sfTooltipManager2 = this.manager;
                sfTooltipManager2.logD$storefront_release(sfTooltipManager2.getTAG(), "HandleTooltip called for view Model " + task + " ," + task.getId() + " is already shown returning");
                return;
            }
            return;
        }
        SFTooltipItemTaskModel sFTooltipItemTaskModel = (SFTooltipItemTaskModel) task;
        HashMap<String, ArrayList<Item>> tooltipMap = sFTooltipItemTaskModel.getItem().getTooltipMap();
        ArrayList<Item> arrayList = tooltipMap != null ? tooltipMap.get("highlight") : null;
        if (arrayList != null && !arrayList.isEmpty()) {
            SfTooltipManager sfTooltipManager3 = this.manager;
            sfTooltipManager3.logD$storefront_release(sfTooltipManager3.getTAG(), "HighlightTooltip is not supported at item level so returning " + sFTooltipItemTaskModel.getItem().getTooltipMap());
            return;
        }
        if (!sFTooltipItemTaskModel.getItem().isTooltipShown()) {
            android.view.View widgetViewForTooltip2 = task.getVh().getWidgetViewForTooltip(sFTooltipItemTaskModel.getItem());
            if (widgetViewForTooltip2 != null) {
                widgetViewForTooltip2.post(new Runnable() { // from class: net.one97.storefront.widgets.component.tooltip.O5Z56VT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        TooltipTaskRegistry.handleTooltip$lambda$0(this.njNibPNp, task);
                    }
                });
                return;
            }
            return;
        }
        SfTooltipManager sfTooltipManager4 = this.manager;
        sfTooltipManager4.logD$storefront_release(sfTooltipManager4.getTAG(), "Already shown for " + task + " ,  " + task.getId() + " not saving in list for observer");
    }

    @ExcludeFromJacocoGeneratedReport
    public final void registerTooltipVH$storefront_release(SFTooltipTaskModel task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task instanceof SFTooltipItemTaskModel) {
            SFTooltipItemTaskModel sFTooltipItemTaskModel = (SFTooltipItemTaskModel) task;
            if (sFTooltipItemTaskModel.getItem().isCacheResponse()) {
                this.manager.logD$storefront_release(this.tooltipListUpdate, "Tooltip for item not valid as cache response " + sFTooltipItemTaskModel.getItem().getmName() + " , " + task.getId() + " so returning");
                return;
            }
        }
        if (task instanceof SFTooltipViewTaskModel) {
            SFTooltipViewTaskModel sFTooltipViewTaskModel = (SFTooltipViewTaskModel) task;
            if (sFTooltipViewTaskModel.getView().isCacheResponse()) {
                this.manager.logD$storefront_release(this.tooltipListUpdate, "Tooltip for view not valid as cache response " + sFTooltipViewTaskModel.getView().getTitle() + " , " + task.getId() + " so returning");
                return;
            }
        }
        this.manager.logD$storefront_release(this.tooltipListUpdate, "Adding task " + task.getVh() + " ,  " + task.getId() + ", ( " + task.getViewPos() + " , " + task.getItemPos() + ") in TaskList");
        this.manager.getTooltipTaskList$storefront_release().put(task.getId(), task);
        if (!this.manager.getHasVerticalEnabledTooltip()) {
            SfTooltipManager sfTooltipManager = this.manager;
            sfTooltipManager.logD$storefront_release(sfTooltipManager.getTooltipInitialisation(), "registerTooltipVH() vertical has not enabled tooltip so returning");
            return;
        }
        this.manager.updateVisibleItemTooltipQueue$storefront_release();
        if (this.manager.getTooltipTaskList$storefront_release().size() <= 0 || !this.manager.getTooltipStack$storefront_release().isEmpty()) {
            return;
        }
        SfTooltipManager sfTooltipManager2 = this.manager;
        sfTooltipManager2.logD$storefront_release(sfTooltipManager2.getTooltipInitialisation(), "registerTooltipVH() calling manager.showTooltip()");
        this.manager.showTooltip();
    }

    public final void showCustomTooltipForView$storefront_release(android.view.View view, Item item) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        SfTooltipManager sfTooltipManager = this.manager;
        sfTooltipManager.logD$storefront_release(sfTooltipManager.getTAG(), "showCustomTooltipForView called " + item.getmName() + " , " + item.getTooltipMap());
        if (item.getTooltipMap() == null) {
            SfTooltipManager sfTooltipManager2 = this.manager;
            sfTooltipManager2.logD$storefront_release(sfTooltipManager2.getTAG(), "showCustomTooltipForView() toolTip map is null for " + item.getmName() + " , " + item.getParentType());
            this.manager.abortWalkthroughAfterDelay$storefront_release();
            return;
        }
        String str = item.getmId();
        Intrinsics.checkNotNullExpressionValue(str, "getmId(...)");
        int position = item.getPosition();
        HashMap<String, ArrayList<Item>> tooltipMap = item.getTooltipMap();
        Intrinsics.checkNotNullExpressionValue(tooltipMap, "getTooltipMap(...)");
        TooltipPopupData tooltipPopupData = new TooltipPopupData(str, view, -3, position, false, tooltipMap, item.getParentId().toString());
        Object obj = item.getStateMap().get(SFConstants.PARENT_OBSTRUCTION_VIEW);
        if (obj != null && (obj instanceof android.view.View)) {
            ((android.view.View) obj).setVisibility(0);
        }
        this.manager.showCurrentTooltip$storefront_release(tooltipPopupData);
        SfTooltipManager sfTooltipManager3 = this.manager;
        sfTooltipManager3.logD$storefront_release(sfTooltipManager3.getTAG(), "showCustomTooltipForView called");
    }

    @ExcludeFromJacocoGeneratedReport
    public final void updateToolTipDataViewPosition$storefront_release(TooltipPopupData tooltipPopupData) {
        Intrinsics.checkNotNullParameter(tooltipPopupData, "tooltipPopupData");
        try {
            SfTooltipManager sfTooltipManager = this.manager;
            sfTooltipManager.logD$storefront_release(sfTooltipManager.getTAG(), "updateToolTipDataViewPosition() updating viewPosition for task " + tooltipPopupData.getId() + " from " + tooltipPopupData.getViewPosition());
            Map<Long, Integer> viewToIndexMap$storefront_release = this.manager.getViewToIndexMap$storefront_release();
            Integer orDefault = viewToIndexMap$storefront_release != null ? viewToIndexMap$storefront_release.getOrDefault(Long.valueOf(Long.parseLong(tooltipPopupData.getViewId())), Integer.valueOf(this.manager.getINVALID_VIEW_POS())) : null;
            SfTooltipManager sfTooltipManager2 = this.manager;
            sfTooltipManager2.logD$storefront_release(sfTooltipManager2.getTAG(), "updateToolTipDataViewPosition() viewPosition is " + orDefault);
            if (orDefault != null) {
                if (orDefault.intValue() != this.manager.getINVALID_VIEW_POS()) {
                    SfTooltipManager sfTooltipManager3 = this.manager;
                    sfTooltipManager3.logD$storefront_release(sfTooltipManager3.getTAG(), "updateToolTipDataViewPosition() updating viewPosition for task " + tooltipPopupData.getId() + " from " + tooltipPopupData.getViewPosition() + " to " + orDefault);
                    tooltipPopupData.setViewPosition(orDefault.intValue());
                }
            }
        } catch (Exception e10) {
            SfTooltipManager sfTooltipManager4 = this.manager;
            sfTooltipManager4.logE$storefront_release(sfTooltipManager4.getTAG(), "updateToolTipDataViewPosition() exception " + e10.getMessage());
        }
    }
}
