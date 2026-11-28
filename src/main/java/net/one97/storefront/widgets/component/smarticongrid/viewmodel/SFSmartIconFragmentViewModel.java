package net.one97.storefront.widgets.component.smarticongrid.viewmodel;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.EY5bX;
import androidx.lifecycle.RNKsLmd;
import androidx.lifecycle.ZKBAd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.Page;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.network.Resource;
import net.one97.storefront.network.Status;
import net.one97.storefront.view.viewmodel.HomeResponse;
import net.one97.storefront.widgets.component.model.NavigatorDataModel;
import net.one97.storefront.widgets.component.smarticongrid.SmartIconGridRepository;
import net.one97.storefront.widgets.component.smarticongrid.model.GroupGridLayoutDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00130\bj\b\u0012\u0004\u0012\u00020\u0013`\n2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00170\u0016¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00170\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00170\u001b2\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010 R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\u0005R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R2\u0010-\u001a\u0012\u0012\u0004\u0012\u00020,0\bj\b\u0012\u0004\u0012\u00020,`\n8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R2\u00103\u001a\u0012\u0012\u0004\u0012\u00020,0\bj\b\u0012\u0004\u0012\u00020,`\n8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102R&\u00106\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010.R&\u00107\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010.R&\u00108\u001a\u0012\u0012\u0004\u0012\u00020\u00130\bj\b\u0012\u0004\u0012\u00020\u0013`\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010.R(\u0010;\u001a\b\u0012\u0004\u0012\u00020:098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/viewmodel/SFSmartIconFragmentViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "applicationInstance", "<init>", "(Landroid/app/Application;)V", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "homePageData", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/View;", "Lkotlin/collections/ArrayList;", "getLayoutList", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;)Ljava/util/ArrayList;", "homePageLayoutData", "conbineGroupList", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "itemsList", "", "gridItemCount", "Lnet/one97/storefront/widgets/component/smarticongrid/model/GroupGridLayoutDataModel;", "getFinalLayout", "(Ljava/util/ArrayList;I)Ljava/util/ArrayList;", "Landroidx/lifecycle/ZKBAd;", "", "loadData", "()Landroidx/lifecycle/ZKBAd;", "response", "Landroidx/lifecycle/EY5bX;", "liveData", "", "handleApiResponse", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;Landroidx/lifecycle/EY5bX;)V", "(Lnet/one97/storefront/view/viewmodel/HomeResponse;)Landroidx/lifecycle/EY5bX;", "Landroid/app/Application;", "getApplicationInstance", "()Landroid/app/Application;", "setApplicationInstance", "Lnet/one97/storefront/widgets/component/smarticongrid/SmartIconGridRepository;", "repository", "Lnet/one97/storefront/widgets/component/smarticongrid/SmartIconGridRepository;", "getRepository", "()Lnet/one97/storefront/widgets/component/smarticongrid/SmartIconGridRepository;", "setRepository", "(Lnet/one97/storefront/widgets/component/smarticongrid/SmartIconGridRepository;)V", "", "iconViewIds", "Ljava/util/ArrayList;", "getIconViewIds", "()Ljava/util/ArrayList;", "setIconViewIds", "(Ljava/util/ArrayList;)V", "tickerViewIds", "getTickerViewIds", "setTickerViewIds", "tickerViewList", "iconViewList", "finalList", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/storefront/widgets/component/model/NavigatorDataModel;", "navigatorLiveData", "Landroidx/lifecycle/AfGFIA;", "getNavigatorLiveData", "()Landroidx/lifecycle/AfGFIA;", "setNavigatorLiveData", "(Landroidx/lifecycle/AfGFIA;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFSmartIconFragmentViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private Application applicationInstance;
    private ArrayList<GroupGridLayoutDataModel> finalList;
    public ArrayList<String> iconViewIds;
    private ArrayList<View> iconViewList;
    private AfGFIA navigatorLiveData;
    private SmartIconGridRepository repository;
    public ArrayList<String> tickerViewIds;
    private ArrayList<View> tickerViewList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFSmartIconFragmentViewModel(Application applicationInstance) {
        super(applicationInstance);
        Intrinsics.checkNotNullParameter(applicationInstance, "applicationInstance");
        this.applicationInstance = applicationInstance;
        this.repository = new SmartIconGridRepository();
        this.tickerViewList = new ArrayList<>();
        this.iconViewList = new ArrayList<>();
        this.finalList = new ArrayList<>();
        this.navigatorLiveData = new AfGFIA();
    }

    private final ArrayList<View> conbineGroupList(ArrayList<View> homePageLayoutData) {
        ArrayList<View> arrayList = new ArrayList<>();
        int size = getIconViewIds().size();
        for (int i10 = 0; i10 < size; i10++) {
            Iterator<View> it2 = homePageLayoutData.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                View next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                View view = next;
                Long id2 = view.getId();
                String str = getIconViewIds().get(i10);
                Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                long j10 = Long.parseLong(str);
                if (id2 != null && id2.longValue() == j10) {
                    this.iconViewList.add(view);
                    arrayList.add(view);
                }
            }
        }
        int size2 = getTickerViewIds().size();
        for (int i11 = 0; i11 < size2; i11++) {
            Iterator<View> it3 = homePageLayoutData.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                View next2 = it3.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                View view2 = next2;
                Long id3 = view2.getId();
                String str2 = getTickerViewIds().get(i11);
                Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                long j11 = Long.parseLong(str2);
                if (id3 != null && id3.longValue() == j11) {
                    this.tickerViewList.add(view2);
                }
            }
        }
        if (this.iconViewList.size() > this.tickerViewList.size()) {
            int size3 = this.iconViewList.size();
            for (int size4 = this.tickerViewList.size(); size4 < size3; size4++) {
                this.tickerViewList.add(new View());
            }
        }
        return arrayList;
    }

    private final ArrayList<GroupGridLayoutDataModel> getFinalLayout(ArrayList<View> itemsList, int gridItemCount) {
        GroupGridLayoutDataModel groupGridLayoutDataModel;
        ArrayList<GroupGridLayoutDataModel> arrayList = new ArrayList<>();
        int size = itemsList.size();
        GroupGridLayoutDataModel groupGridLayoutDataModel2 = null;
        for (int i10 = 0; i10 < size; i10++) {
            int size2 = itemsList.get(i10).getItems().size();
            int i11 = 1;
            for (int i12 = 0; i12 < size2; i12++) {
                if (i12 % gridItemCount == 0) {
                    String title = itemsList.get(i10).getTitle();
                    Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                    List<Item> items = this.tickerViewList.get(i10).getItems();
                    Item item = (items == null || items.isEmpty()) ? new Item() : this.tickerViewList.get(i10).getItems().get(0);
                    Intrinsics.checkNotNull(item);
                    groupGridLayoutDataModel2 = new GroupGridLayoutDataModel(title, item, i11, new ArrayList());
                    arrayList.add(groupGridLayoutDataModel2);
                    i11++;
                }
                if (groupGridLayoutDataModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("groupGridLayoutModel");
                    groupGridLayoutDataModel = null;
                } else {
                    groupGridLayoutDataModel = groupGridLayoutDataModel2;
                }
                groupGridLayoutDataModel.getMGridItemlist().add(itemsList.get(i10).getItems().get(i12));
            }
        }
        return arrayList;
    }

    private final ArrayList<View> getLayoutList(HomeResponse homePageData) {
        List<Page> page = homePageData != null ? homePageData.getPage() : null;
        ArrayList<View> arrayList = new ArrayList<>();
        if (page != null) {
            for (Page page2 : page) {
                List<View> views = page2.getViews();
                Intrinsics.checkNotNullExpressionValue(views, "getViews(...)");
                if (!views.isEmpty()) {
                    arrayList.add(page2.getViews().get(0));
                }
            }
        }
        return arrayList;
    }

    public final Application getApplicationInstance() {
        return this.applicationInstance;
    }

    public final ArrayList<String> getIconViewIds() {
        ArrayList<String> arrayList = this.iconViewIds;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iconViewIds");
        return null;
    }

    public final AfGFIA getNavigatorLiveData() {
        return this.navigatorLiveData;
    }

    public final SmartIconGridRepository getRepository() {
        return this.repository;
    }

    public final ArrayList<String> getTickerViewIds() {
        ArrayList<String> arrayList = this.tickerViewIds;
        if (arrayList != null) {
            return arrayList;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tickerViewIds");
        return null;
    }

    public final void handleApiResponse(HomeResponse response, EY5bX liveData) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        ArrayList<View> arrayListConbineGroupList = conbineGroupList(getLayoutList(response));
        if (arrayListConbineGroupList != null && !arrayListConbineGroupList.isEmpty()) {
            this.finalList.clear();
            this.finalList.addAll(getFinalLayout(arrayListConbineGroupList, 9));
        }
        liveData.setValue(new ArrayList(this.finalList));
        this.navigatorLiveData.setValue(new NavigatorDataModel(101, arrayListConbineGroupList));
    }

    public final ZKBAd loadData() {
        final EY5bX eY5bX = new EY5bX();
        SmartIconGridRepository smartIconGridRepository = this.repository;
        Context applicationContext = this.applicationInstance.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        eY5bX.addSource(SmartIconGridRepository.loadData$default(smartIconGridRepository, applicationContext, false, 2, null), new RNKsLmd() { // from class: net.one97.storefront.widgets.component.smarticongrid.viewmodel.SFSmartIconFragmentViewModel.loadData.1
            @Override // androidx.lifecycle.RNKsLmd
            public void onChanged(Resource<HomeResponse> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.getStatus() == Status.SUCCESS) {
                    SFSmartIconFragmentViewModel.this.handleApiResponse(response.getData(), eY5bX);
                }
            }
        });
        return eY5bX;
    }

    public final void setApplicationInstance(Application application) {
        Intrinsics.checkNotNullParameter(application, "<set-?>");
        this.applicationInstance = application;
    }

    public final void setIconViewIds(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.iconViewIds = arrayList;
    }

    public final void setNavigatorLiveData(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.navigatorLiveData = afGFIA;
    }

    public final void setRepository(SmartIconGridRepository smartIconGridRepository) {
        Intrinsics.checkNotNullParameter(smartIconGridRepository, "<set-?>");
        this.repository = smartIconGridRepository;
    }

    public final void setTickerViewIds(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.tickerViewIds = arrayList;
    }

    public final EY5bX handleApiResponse(HomeResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        EY5bX eY5bX = new EY5bX();
        handleApiResponse(response, eY5bX);
        return eY5bX;
    }
}
