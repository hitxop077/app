package net.one97.paytm.phoenix.provider;

import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&J,\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&J\"\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H&J\u001a\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&¨\u0006\r"}, d2 = {"Lnet/one97/paytm/phoenix/provider/PhoenixCJRSecuredSharedPrefProvider;", "", "getData", "key", "", HawkEyeUtils.FILE_NAME, "prefName", "setData", "", "value", "removeData", "isValidFileName", "isValidPrefName", "phoenix_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PhoenixCJRSecuredSharedPrefProvider {
    Object getData(String key, String fileName, String prefName);

    boolean isValidFileName(String fileName);

    boolean isValidPrefName(String fileName, String prefName);

    boolean removeData(String key, String fileName, String prefName);

    boolean setData(String key, Object value, String fileName, String prefName);
}
