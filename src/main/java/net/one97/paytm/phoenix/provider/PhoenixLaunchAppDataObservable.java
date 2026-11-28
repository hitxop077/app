package net.one97.paytm.phoenix.provider;

import androidx.lifecycle.AfGFIA;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\f¢\u0006\u0004\b\u000e\u0010\u000fR!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0014"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixLaunchAppDataObservable;", "", "<init>", "()V", "Landroidx/lifecycle/AfGFIA;", "Lnet/one97/paytm/phoenix/provider/AppData;", "getMiniAppDataObservable", "()Landroidx/lifecycle/AfGFIA;", "appData", "", "publishAppData", "(Lnet/one97/paytm/phoenix/provider/AppData;)V", "Lkotlin/Function1;", "observer", "attachObserver", "(Lkotlin/jvm/functions/Function1;)V", "observable$delegate", "Lkotlin/Lazy;", "getObservable", "observable", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixLaunchAppDataObservable {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: observable$delegate, reason: from kotlin metadata */
    private final Lazy observable = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.provider.VI3TfJlk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoenixLaunchAppDataObservable.observable_delegate$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attachObserver$lambda$1(Function1 function1, AppData appData) {
        Intrinsics.checkNotNull(appData);
        function1.invoke(appData);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AfGFIA observable_delegate$lambda$0() {
        return new AfGFIA();
    }

    public final void attachObserver(final Function1<? super AppData, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        getMiniAppDataObservable().observeForever(new PhoenixLaunchAppDataObservable$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: net.one97.paytm.phoenix.provider.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixLaunchAppDataObservable.attachObserver$lambda$1(observer, (AppData) obj);
            }
        }));
    }

    public final AfGFIA getMiniAppDataObservable() {
        return getObservable();
    }

    public final AfGFIA getObservable() {
        return (AfGFIA) this.observable.getValue();
    }

    public final void publishAppData(AppData appData) {
        Intrinsics.checkNotNullParameter(appData, "appData");
        Si.MY3jR.eImdmIyv(appData, getMiniAppDataObservable());
    }
}
