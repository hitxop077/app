package androidx.navigation;

import androidx.lifecycle.KpPYc30;
import androidx.lifecycle.PNhZ1c;
import androidx.lifecycle.Q5YIo;
import androidx.navigation.internal.PGzD6265;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.UStringsKt;
import u7rjw8k1.QChIE25g;
import u7rjw8k1.Wg91SLQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Landroidx/navigation/NavControllerViewModel;", "Landroidx/lifecycle/Q5YIo;", "Lu7rjw8k1/Wg91SLQ;", "<init>", "()V", "", "backStackEntryId", "", "hdY4U1I", "(Ljava/lang/String;)V", "onCleared", "Landroidx/lifecycle/PNhZ1c;", "k1RnCK1W", "(Ljava/lang/String;)Landroidx/lifecycle/PNhZ1c;", "toString", "()Ljava/lang/String;", "", "njNibPNp", "Ljava/util/Map;", "viewModelStores", "vo5p9AUA", "MY3jR", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NavControllerViewModel extends Q5YIo implements Wg91SLQ {

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Map viewModelStores = new LinkedHashMap();

    /* JADX INFO: renamed from: androidx.navigation.NavControllerViewModel$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final NavControllerViewModel eszJ2B0a(PNhZ1c viewModelStore) {
            Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
            return (NavControllerViewModel) KpPYc30.AAnYcst.eLbhX59K(KpPYc30.aXYSYCVY, viewModelStore, QChIE25g.eszJ2B0a, null, 4, null).zDWsfFRp(Reflection.getOrCreateKotlinClass(NavControllerViewModel.class));
        }

        public Companion() {
        }
    }

    public final void hdY4U1I(String backStackEntryId) {
        Intrinsics.checkNotNullParameter(backStackEntryId, "backStackEntryId");
        PNhZ1c pNhZ1c = (PNhZ1c) this.viewModelStores.remove(backStackEntryId);
        if (pNhZ1c != null) {
            pNhZ1c.eszJ2B0a();
        }
    }

    @Override // u7rjw8k1.Wg91SLQ
    public PNhZ1c k1RnCK1W(String backStackEntryId) {
        Intrinsics.checkNotNullParameter(backStackEntryId, "backStackEntryId");
        PNhZ1c pNhZ1c = (PNhZ1c) this.viewModelStores.get(backStackEntryId);
        if (pNhZ1c != null) {
            return pNhZ1c;
        }
        PNhZ1c pNhZ1c2 = new PNhZ1c();
        this.viewModelStores.put(backStackEntryId, pNhZ1c2);
        return pNhZ1c2;
    }

    @Override // androidx.lifecycle.Q5YIo
    public void onCleared() {
        Iterator it2 = this.viewModelStores.values().iterator();
        while (it2.hasNext()) {
            ((PNhZ1c) it2.next()).eszJ2B0a();
        }
        this.viewModelStores.clear();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("NavControllerViewModel{");
        sb2.append(UStringsKt.m1797toStringV7xB4Y4(UInt.m524constructorimpl(PGzD6265.eszJ2B0a(this)), 16));
        sb2.append("} ViewModelStores (");
        Iterator it2 = this.viewModelStores.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append((String) it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
