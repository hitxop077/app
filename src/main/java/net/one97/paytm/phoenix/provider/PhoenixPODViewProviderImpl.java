package net.one97.paytm.phoenix.provider;

import android.content.Context;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixPODViewProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixAddCustomViewProvider;", "<init>", "()V", "getTitleView", "Lnet/one97/paytm/phoenix/provider/PhoenixViewResult;", "context", "Landroid/content/Context;", "podsTitleConfig", "Lorg/json/JSONObject;", "podsTitleViewClickEvent", "Lnet/one97/paytm/phoenix/provider/PhoenixViewEventListener;", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixPODViewProviderImpl implements PhoenixAddCustomViewProvider {
    public static final int $stable = 0;

    @Override // net.one97.paytm.phoenix.provider.PhoenixAddCustomViewProvider
    public PhoenixViewResult getTitleView(Context context, JSONObject podsTitleConfig, final PhoenixViewEventListener podsTitleViewClickEvent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(podsTitleConfig, "podsTitleConfig");
        Intrinsics.checkNotNullParameter(podsTitleViewClickEvent, "podsTitleViewClickEvent");
        Qc.AAnYcst aAnYcstEszJ2B0a = Qc.MY3jR.eszJ2B0a.eszJ2B0a(context, podsTitleConfig, new Sc.AAnYcst() { // from class: net.one97.paytm.phoenix.provider.PhoenixPODViewProviderImpl$getTitleView$eventListener$1
            public void onEventReceived(Sc.MY3jR action, String tag) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(tag, "tag");
                podsTitleViewClickEvent.onEventReceived(action.name(), tag);
            }
        });
        if (aAnYcstEszJ2B0a instanceof Qc.AAnYcst.C0168AAnYcst) {
            return new PhoenixViewResult.Success(((Qc.AAnYcst.C0168AAnYcst) aAnYcstEszJ2B0a).eszJ2B0a());
        }
        if (aAnYcstEszJ2B0a instanceof Qc.AAnYcst.MY3jR) {
            return new PhoenixViewResult.Failure(((Qc.AAnYcst.MY3jR) aAnYcstEszJ2B0a).eszJ2B0a());
        }
        throw new NoWhenBranchMatchedException();
    }
}
