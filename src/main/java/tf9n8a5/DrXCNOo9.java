package tf9n8a5;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class DrXCNOo9 extends Lambda implements Function0 {
    public static final DrXCNOo9 ihueSqAL = new DrXCNOo9();

    public DrXCNOo9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NetworkInfo.DetailedState detailedState;
        String strName;
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) O5Z56VT6.eLbhX59K.getValue()).getActiveNetworkInfo();
        return (activeNetworkInfo == null || (detailedState = activeNetworkInfo.getDetailedState()) == null || (strName = detailedState.name()) == null) ? "none" : strName;
    }
}
