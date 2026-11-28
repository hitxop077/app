package retrofit2;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RFQ3AA8 {
        @Override // retrofit2.RFQ3AA8
        public List aXYSYCVY() {
            return Collections.singletonList(new XR9Xco());
        }

        @Override // retrofit2.RFQ3AA8
        public List eszJ2B0a(Executor executor) {
            return Arrays.asList(new W7Cnq5(), new HicDZW(executor));
        }
    }

    public List aXYSYCVY() {
        return Collections.EMPTY_LIST;
    }

    public List eszJ2B0a(Executor executor) {
        return Collections.singletonList(new HicDZW(executor));
    }
}
