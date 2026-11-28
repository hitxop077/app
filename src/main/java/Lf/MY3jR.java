package Lf;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.CWlPQz9u;
import net.one97.paytm.moneytransfer.sprint.host.SprintHostViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final ConcurrentHashMap aXYSYCVY = new ConcurrentHashMap();
    public static final int eLbhX59K = 8;

    /* JADX INFO: renamed from: Lf.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0114MY3jR {
        public final CWlPQz9u aXYSYCVY;
        public final SprintHostViewModel eszJ2B0a;

        public C0114MY3jR(SprintHostViewModel viewModel, CWlPQz9u uiState) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(uiState, "uiState");
            this.eszJ2B0a = viewModel;
            this.aXYSYCVY = uiState;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0114MY3jR)) {
                return false;
            }
            C0114MY3jR c0114MY3jR = (C0114MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, c0114MY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, c0114MY3jR.aXYSYCVY);
        }

        public final SprintHostViewModel eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Entry(viewModel=" + this.eszJ2B0a + ", uiState=" + this.aXYSYCVY + ")";
        }
    }

    public final void aXYSYCVY(String requestKey) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        aXYSYCVY.remove(requestKey);
    }

    public final SprintHostViewModel eLbhX59K(String requestKey) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        C0114MY3jR c0114MY3jR = (C0114MY3jR) aXYSYCVY.get(requestKey);
        if (c0114MY3jR != null) {
            return c0114MY3jR.eszJ2B0a();
        }
        return null;
    }

    public final void eszJ2B0a(String requestKey, SprintHostViewModel viewModel) {
        Intrinsics.checkNotNullParameter(requestKey, "requestKey");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        aXYSYCVY.put(requestKey, new C0114MY3jR(viewModel, viewModel.getUiState()));
    }
}
