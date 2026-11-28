package net.one97.storefront.client.internal;

import android.content.Context;
import android.net.Uri;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewmodel.HomeResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ$\u0010\n\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tJ$\u0010\n\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u001c\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J&\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0002J\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0002J+\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\u0014J#\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lnet/one97/storefront/client/internal/SFContainerCacheManager;", "", "<init>", "()V", "getStoreFrontCacheResponse", "Lnet/one97/storefront/view/viewmodel/HomeResponse;", "context", "Landroid/content/Context;", "sfUrl", "", "writeStoreFrontCacheResponse", "", "response", "getFileNameFromUrl", "url", "writeSFUrlNetworkCacheToDisk", "datamodel", "readSFUrlNetworkCacheFromDisk", "writeNetworkCacheToDisk", "filename", "writeNetworkCacheToDisk$storefront_release", "readNetworkCacheFromDisk", "readNetworkCacheFromDisk$storefront_release", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFContainerCacheManager {
    public static final int $stable = 0;

    private final HomeResponse readSFUrlNetworkCacheFromDisk(Context context, String url) {
        String fileNameFromUrl;
        if (url == null || (!(SFUtils.INSTANCE.isStoreFrontUrl(url) || SFArtifact.isDebug()) || (fileNameFromUrl = getFileNameFromUrl(url, context)) == null)) {
            return null;
        }
        HomeResponse networkCacheFromDisk$storefront_release = readNetworkCacheFromDisk$storefront_release(context, fileNameFromUrl);
        Objects.toString(networkCacheFromDisk$storefront_release);
        return networkCacheFromDisk$storefront_release;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeNetworkCacheToDisk$lambda$8$lambda$7(String str, HomeResponse homeResponse, Context context) {
        try {
            String json$default = SFGsonUtils.toJson$default(SFGsonUtils.INSTANCE, homeResponse, false, 2, null);
            if (json$default != null) {
                SFUtils.INSTANCE.writeObjectToDisk(context, json$default, str);
            }
        } catch (Exception unused) {
        }
    }

    private final void writeSFUrlNetworkCacheToDisk(Context context, HomeResponse datamodel, String url) {
        String fileNameFromUrl;
        if (url != null) {
            if ((SFUtils.INSTANCE.isStoreFrontUrl(url) || SFArtifact.isDebug()) && (fileNameFromUrl = getFileNameFromUrl(url, context)) != null) {
                writeNetworkCacheToDisk$storefront_release(context, datamodel, fileNameFromUrl);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeStoreFrontCacheResponse$lambda$0(String str, String str2, SFContainerCacheManager sFContainerCacheManager, Context context) {
        Thread.currentThread().getName();
        sFContainerCacheManager.writeSFUrlNetworkCacheToDisk(context, (HomeResponse) SFGsonUtils.getPojoFromJsonWithoutCoroutine$default(SFGsonUtils.INSTANCE, str2, HomeResponse.class, false, 4, null), str);
    }

    public final String getFileNameFromUrl(String url, Context context) {
        if (url == null) {
            return null;
        }
        try {
            String string = Uri.parse(url).buildUpon().clearQuery().build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            int length = string.length() / 2;
            String strSubstring = string.substring(0, length);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strValueOf = String.valueOf(strSubstring.hashCode());
            String strSubstring2 = string.substring(length);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String str = strValueOf + strSubstring2.hashCode();
            if (SFArtifact.getInstance().getCommunicationListener().isDarkThemeEnabled(context)) {
                return "sf_cache_dark_" + str;
            }
            return "sf_cache_light_" + str;
        } catch (Exception unused) {
            return null;
        }
    }

    public final HomeResponse getStoreFrontCacheResponse(Context context, String sfUrl) {
        HomeResponse sFUrlNetworkCacheFromDisk = readSFUrlNetworkCacheFromDisk(context, sfUrl);
        Objects.toString(sFUrlNetworkCacheFromDisk);
        return sFUrlNetworkCacheFromDisk;
    }

    public final HomeResponse readNetworkCacheFromDisk$storefront_release(Context context, String filename) {
        if (filename != null && filename.length() != 0) {
            Objects.toString(Thread.currentThread());
            Object objectFromDisk = SFUtils.INSTANCE.readObjectFromDisk(context, filename);
            if (objectFromDisk == null ? true : objectFromDisk instanceof String) {
                try {
                    return (HomeResponse) SFGsonUtils.getPojo$default(SFGsonUtils.INSTANCE, (String) objectFromDisk, HomeResponse.class, false, 4, null);
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }

    public final void writeNetworkCacheToDisk$storefront_release(final Context context, final HomeResponse datamodel, final String filename) {
        Objects.toString(Thread.currentThread());
        if (filename == null || filename.length() == 0 || datamodel == null) {
            return;
        }
        net.one97.storefront.threading.Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.client.internal.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                SFContainerCacheManager.writeNetworkCacheToDisk$lambda$8$lambda$7(filename, datamodel, context);
            }
        });
    }

    public final void writeStoreFrontCacheResponse(Context context, HomeResponse response, String sfUrl) {
        writeSFUrlNetworkCacheToDisk(context, response, sfUrl);
    }

    public final void writeStoreFrontCacheResponse(final Context context, final String response, final String sfUrl) {
        net.one97.storefront.threading.Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.client.internal.N1vNRFSd
            @Override // java.lang.Runnable
            public final void run() {
                SFContainerCacheManager.writeStoreFrontCacheResponse$lambda$0(sfUrl, response, this, context);
            }
        });
    }
}
