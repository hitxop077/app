package net.one97.storefront.sfpopuplanding.viewmodel;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JF\u0010\t\u001a2\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f0\nj\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f`\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/sfpopuplanding/viewmodel/SFPopupLandingViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "applicationInstance", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "getApplicationInstance", "()Landroid/app/Application;", "setApplicationInstance", "getItemsListPerView", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "gridSize", "", "getMaxItemInOneView", "getGridSize", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFPopupLandingViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private Application applicationInstance;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFPopupLandingViewModel(Application applicationInstance) {
        super(applicationInstance);
        Intrinsics.checkNotNullParameter(applicationInstance, "applicationInstance");
        this.applicationInstance = applicationInstance;
    }

    public final Application getApplicationInstance() {
        return this.applicationInstance;
    }

    public final int getGridSize(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        String type = view.getType();
        return (Intrinsics.areEqual(type, ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID) || Intrinsics.areEqual(type, ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN)) ? 3 : -1;
    }

    public final ArrayList<ArrayList<Item>> getItemsListPerView(View view, int gridSize) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList<ArrayList<Item>> arrayList = new ArrayList<>();
        int maxItemInOneView = getMaxItemInOneView(gridSize);
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, view.getItems().size()), maxItemInOneView);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                int i10 = first + maxItemInOneView;
                arrayList.add(i10 < view.getItems().size() ? new ArrayList<>(view.getItems().subList(first, i10)) : new ArrayList<>(view.getItems().subList(first, view.getItems().size())));
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        List<Item> items = view.getItems();
        if (items != null) {
            items.size();
        }
        arrayList.size();
        return arrayList;
    }

    public final int getMaxItemInOneView(int gridSize) {
        return gridSize * 3;
    }

    public final void setApplicationInstance(Application application) {
        Intrinsics.checkNotNullParameter(application, "<set-?>");
        this.applicationInstance = application;
    }
}
