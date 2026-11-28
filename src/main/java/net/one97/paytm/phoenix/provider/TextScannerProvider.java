package net.one97.paytm.phoenix.provider;

import android.app.Activity;
import android.content.Intent;
import com.aa.AnumatiStartActivity;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&Je\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H&¢\u0006\u0002\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0005H&J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0013\u001a\u00020\u0005H&¢\u0006\u0002\u0010\u0016J\b\u0010\u0017\u001a\u00020\u0018H&¨\u0006\u0019"}, d2 = {"Lnet/one97/paytm/phoenix/provider/TextScannerProvider;", "", "getTextScannerActivityClassName", "", "createTextScannerIntent", "Landroid/content/Intent;", "activity", "Landroid/app/Activity;", "scannerType", "title", "length", "", "regex", "helpImageUrl", "helpTitle", "helpSubtitle", "helpLink", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "extractScannedText", AnumatiStartActivity.RESULT_INTENT, "getConfidenceScore", "", "(Landroid/content/Intent;)Ljava/lang/Double;", "isTextScannerAvailable", "", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface TextScannerProvider {
    Intent createTextScannerIntent(Activity activity, String scannerType, String title, Integer length, String regex, String helpImageUrl, String helpTitle, String helpSubtitle, String helpLink);

    String extractScannedText(Intent resultIntent);

    Double getConfidenceScore(Intent resultIntent);

    String getTextScannerActivityClassName();

    boolean isTextScannerAvailable();
}
