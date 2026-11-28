package net.one97.paytm.nativesdk.common.helpers;

import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.DirectPaymentBL;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0007J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0007J\u0017\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\nJ\u001f\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\rH\u0007¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/nativesdk/common/helpers/GTMLoader;", "", "<init>", "()V", "getString", "", "key", "defaultValue", "getInt", "", "(Ljava/lang/String;)Ljava/lang/Integer;", "(Ljava/lang/String;I)Ljava/lang/Integer;", "getBoolean", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GTMLoader {
    public static final int $stable = 0;
    public static final GTMLoader INSTANCE = new GTMLoader();

    private GTMLoader() {
    }

    @JvmStatic
    public static final boolean getBoolean(String key, boolean defaultValue) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, Object> gtmStringValues = DirectPaymentBL.getInstance().getGtmStringValues();
        return (gtmStringValues == null || (obj = gtmStringValues.get(key)) == null) ? defaultValue : ((Boolean) obj).booleanValue();
    }

    @JvmStatic
    public static final Integer getInt(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, Object> gtmStringValues = DirectPaymentBL.getInstance().getGtmStringValues();
        return (Integer) (gtmStringValues != null ? gtmStringValues.get(key) : null);
    }

    @JvmStatic
    public static final String getString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, Object> gtmStringValues = DirectPaymentBL.getInstance().getGtmStringValues();
        return (String) (gtmStringValues != null ? gtmStringValues.get(key) : null);
    }

    @JvmStatic
    public static final Integer getInt(String key, int defaultValue) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, Object> gtmStringValues = DirectPaymentBL.getInstance().getGtmStringValues();
        if (gtmStringValues != null && (obj = gtmStringValues.get(key)) != null) {
            defaultValue = ((Integer) obj).intValue();
        }
        return Integer.valueOf(defaultValue);
    }

    @JvmStatic
    public static final String getString(String key, String defaultValue) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        HashMap<String, Object> gtmStringValues = DirectPaymentBL.getInstance().getGtmStringValues();
        return (gtmStringValues == null || (obj = gtmStringValues.get(key)) == null) ? defaultValue : (String) obj;
    }
}
