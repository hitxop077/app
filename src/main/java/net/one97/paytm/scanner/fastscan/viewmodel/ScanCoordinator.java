package net.one97.paytm.scanner.fastscan.viewmodel;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import net.one97.paytm.scanner.fastscan.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000bH&¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/scanner/fastscan/viewmodel/ScanCoordinator;", "", "", "resetScanner", "()V", "resetAndCleanupOldScannerData", "Lnet/one97/paytm/scanner/fastscan/UjGBKKw;", "getQrRepository", "()Lnet/one97/paytm/scanner/fastscan/UjGBKKw;", "Landroid/content/Context;", "context", "", "getOneTimePopupdialogueCheck", "(Landroid/content/Context;)Z", "id", "setOneTimePopupdialogueCheck", "(Landroid/content/Context;Z)V", "", "deeplink", "Landroidx/fragment/app/FragmentActivity;", "activity", "onDeepLinkReceived", "(Ljava/lang/String;Landroidx/fragment/app/FragmentActivity;)V", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ScanCoordinator {
    boolean getOneTimePopupdialogueCheck(Context context);

    UjGBKKw getQrRepository();

    void onDeepLinkReceived(String deeplink, FragmentActivity activity);

    void resetAndCleanupOldScannerData();

    void resetScanner();

    void setOneTimePopupdialogueCheck(Context context, boolean id2);
}
