package net.one97.paytm.design.element;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class IY86dI {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final PaytmVoiceSearchConfiguration eszJ2B0a;
    public RVm1H ivfTYNl;
    public WeakReference zDWsfFRp;

    public IY86dI(PaytmVoiceSearchConfiguration paytmVoiceSearchConfiguration, String screenName, String verticalName) {
        Intrinsics.checkNotNullParameter(paytmVoiceSearchConfiguration, "paytmVoiceSearchConfiguration");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        this.eszJ2B0a = paytmVoiceSearchConfiguration;
        this.aXYSYCVY = screenName;
        this.eLbhX59K = verticalName;
    }

    public static final Unit osx7Pl0E(IY86dI iY86dI, FragmentActivity fragmentActivity, boolean z10) {
        if (z10) {
            iY86dI.ivfTYNl(fragmentActivity);
        }
        return Unit.INSTANCE;
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final void dUI84(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Fragment fragmentIQPti = fragmentActivity.getSupportFragmentManager().iQPti("voice");
        C5n1dZn c5n1dZn = fragmentIQPti instanceof C5n1dZn ? (C5n1dZn) fragmentIQPti : null;
        if (c5n1dZn != null) {
            c5n1dZn.dismiss();
        }
    }

    public final String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(IY86dI.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.design.element.PaytmVoiceSearch");
        IY86dI iY86dI = (IY86dI) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, iY86dI.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, iY86dI.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, iY86dI.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, iY86dI.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, iY86dI.ivfTYNl);
    }

    public int hashCode() {
        int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31;
        WeakReference weakReference = this.zDWsfFRp;
        int iHashCode2 = (iHashCode + (weakReference != null ? weakReference.hashCode() : 0)) * 31;
        RVm1H rVm1H = this.ivfTYNl;
        return iHashCode2 + (rVm1H != null ? rVm1H.hashCode() : 0);
    }

    public final void ivfTYNl(final FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        if (fragmentActivity.checkCallingOrSelfPermission("android.permission.RECORD_AUDIO") != 0) {
            RVm1H rVm1H = this.ivfTYNl;
            if (rVm1H != null) {
                rVm1H.fgJ48(new Function1() { // from class: net.one97.paytm.design.element.SSStvurU
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return IY86dI.osx7Pl0E(this.njNibPNp, fragmentActivity, ((Boolean) obj).booleanValue());
                    }
                });
                return;
            }
            return;
        }
        C5n1dZn c5n1dZn = new C5n1dZn();
        Bundle bundle = new Bundle();
        bundle.putParcelable("voice_search_data", this.eszJ2B0a);
        bundle.putString("verticalName", this.eLbhX59K);
        bundle.putString("screenName", this.aXYSYCVY);
        c5n1dZn.setArguments(bundle);
        c5n1dZn.s6YWl(this.ivfTYNl);
        c5n1dZn.show(fragmentActivity.getSupportFragmentManager(), "voice");
        this.zDWsfFRp = new WeakReference(c5n1dZn);
    }

    public final void zDWsfFRp(RVm1H rVm1H) {
        C5n1dZn c5n1dZn;
        this.ivfTYNl = rVm1H;
        WeakReference weakReference = this.zDWsfFRp;
        if (weakReference == null || (c5n1dZn = (C5n1dZn) weakReference.get()) == null) {
            return;
        }
        c5n1dZn.s6YWl(rVm1H);
    }

    public /* synthetic */ IY86dI(PaytmVoiceSearchConfiguration paytmVoiceSearchConfiguration, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new PaytmVoiceSearchConfiguration(null, null, null, null, null, null, null, 0, 255, null) : paytmVoiceSearchConfiguration, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2);
    }
}
