package net.one97.paytm.nativesdk.instruments.debitCreditcard.viewmodel;

import android.app.Application;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.AndroidViewModel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR)\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/viewmodel/GridBottomSheetViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "text", "", "setTitleText", "(Ljava/lang/String;)V", "Landroidx/lifecycle/AfGFIA;", "Lkotlin/Pair;", "", "mTitleTextVisibility", "Landroidx/lifecycle/AfGFIA;", "getMTitleTextVisibility", "()Landroidx/lifecycle/AfGFIA;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GridBottomSheetViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final AfGFIA mTitleTextVisibility;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridBottomSheetViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.mTitleTextVisibility = new AfGFIA();
    }

    public final AfGFIA getMTitleTextVisibility() {
        return this.mTitleTextVisibility;
    }

    public final void setTitleText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.mTitleTextVisibility.postValue(new Pair(0, text));
    }
}
