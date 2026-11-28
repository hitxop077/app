package net.one97.storefront.view.viewmodel;

import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.CuakH3s9;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.RecoExpandHelper;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR'\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c¨\u0006!"}, d2 = {"Lnet/one97/storefront/view/viewmodel/RecoExpandVM;", "Landroidx/lifecycle/Q5YIo;", "Lnet/one97/storefront/utils/RecoExpandHelper;", "recoExpandHelper", "<init>", "(Lnet/one97/storefront/utils/RecoExpandHelper;)V", "", "str", "", "isEmpty", "(Ljava/lang/String;)Z", "value", "Landroidx/lifecycle/ZKBAd;", "Landroid/graphics/Bitmap;", "setBlurFileName", "(Ljava/lang/String;)Landroidx/lifecycle/ZKBAd;", "Lnet/one97/storefront/modal/sfcommon/View;", "recoView", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "setRecoView", "(Lnet/one97/storefront/modal/sfcommon/View;)Landroidx/lifecycle/ZKBAd;", "blurFileName", "Ljava/lang/String;", "Lnet/one97/storefront/modal/sfcommon/View;", "blurLiveData$delegate", "Lkotlin/Lazy;", "getBlurLiveData", "()Landroidx/lifecycle/ZKBAd;", "blurLiveData", "filteredItems$delegate", "getFilteredItems", "filteredItems", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RecoExpandVM extends Q5YIo {
    public static final int $stable = 8;
    private String blurFileName;

    /* JADX INFO: renamed from: blurLiveData$delegate, reason: from kotlin metadata */
    private final Lazy blurLiveData;

    /* JADX INFO: renamed from: filteredItems$delegate, reason: from kotlin metadata */
    private final Lazy filteredItems;
    private View recoView;

    /* JADX INFO: Access modifiers changed from: private */
    public static final AfGFIA blurLiveData_delegate$lambda$0(RecoExpandVM recoExpandVM, RecoExpandHelper recoExpandHelper) {
        AfGFIA afGFIA = new AfGFIA();
        if (!recoExpandVM.isEmpty(recoExpandVM.blurFileName)) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(recoExpandVM), null, null, new RecoExpandVM$blurLiveData$2$1(recoExpandHelper, recoExpandVM, afGFIA, null), 3, null);
        }
        return afGFIA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AfGFIA filteredItems_delegate$lambda$3(RecoExpandVM recoExpandVM, RecoExpandHelper recoExpandHelper) {
        AfGFIA afGFIA = new AfGFIA();
        View view = recoExpandVM.recoView;
        if (view != null) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(CuakH3s9.eszJ2B0a(recoExpandVM), null, null, new RecoExpandVM$filteredItems$2$1$1$1(afGFIA, recoExpandHelper, view, null), 3, null);
        }
        return afGFIA;
    }

    private final ZKBAd getBlurLiveData() {
        return (ZKBAd) this.blurLiveData.getValue();
    }

    private final ZKBAd getFilteredItems() {
        return (ZKBAd) this.filteredItems.getValue();
    }

    private final boolean isEmpty(String str) {
        return str.equals("");
    }

    public final ZKBAd setBlurFileName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.blurFileName = value;
        return getBlurLiveData();
    }

    public final ZKBAd setRecoView(View recoView) {
        Intrinsics.checkNotNullParameter(recoView, "recoView");
        this.recoView = recoView;
        return getFilteredItems();
    }

    public RecoExpandVM(final RecoExpandHelper recoExpandHelper) {
        Intrinsics.checkNotNullParameter(recoExpandHelper, "recoExpandHelper");
        this.blurFileName = LwAUqfUpxBRxY.ViLnZ;
        this.blurLiveData = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewmodel.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RecoExpandVM.blurLiveData_delegate$lambda$0(this.njNibPNp, recoExpandHelper);
            }
        });
        this.filteredItems = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewmodel.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RecoExpandVM.filteredItems_delegate$lambda$3(this.njNibPNp, recoExpandHelper);
            }
        });
    }
}
