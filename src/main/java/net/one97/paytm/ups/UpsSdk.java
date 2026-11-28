package net.one97.paytm.ups;

import android.app.Application;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.ups.manager.DatabaseManager;
import net.one97.paytm.ups.network.UpsNetwork;
import net.one97.paytm.ups.provider.UpsJarvisInterface;
import net.one97.paytm.ups.sdk.UpsSdkInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lnet/one97/paytm/ups/UpsSdk;", "Lnet/one97/paytm/ups/sdk/UpsSdkInterface;", "<init>", "()V", "", "discoverAndInitProvider", "Lnet/one97/paytm/ups/provider/UpsJarvisInterface;", "upsJarvisProvider", "", "initSDK", "(Lnet/one97/paytm/ups/provider/UpsJarvisInterface;)Z", "Landroid/app/Application;", "getApplicationContext", "()Landroid/app/Application;", "", "getSSOToken", "()Ljava/lang/String;", "isLoggedIn", "()Z", "onLogout", "nukeTable$ups_sdk_release", "nukeTable", "resetForTests$ups_sdk_release", "resetForTests", "getProvider", "()Lnet/one97/paytm/ups/provider/UpsJarvisInterface;", "SDK_TAG", "Ljava/lang/String;", "applicationContext", "Landroid/app/Application;", "Lnet/one97/paytm/ups/provider/UpsJarvisInterface;", "isSdkInitDone", "Z", "", "providerCandidates", "Ljava/util/List;", "Lkotlinx/coroutines/QLaNltKD;", "nukeScope", "Lkotlinx/coroutines/QLaNltKD;", "getNukeScope$ups_sdk_release", "()Lkotlinx/coroutines/QLaNltKD;", "setNukeScope$ups_sdk_release", "(Lkotlinx/coroutines/QLaNltKD;)V", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UpsSdk implements UpsSdkInterface {
    public static final UpsSdk INSTANCE;
    private static final String SDK_TAG = "UpsSdk";
    private static Application applicationContext;
    private static boolean isSdkInitDone;
    private static QLaNltKD nukeScope;
    private static final List<String> providerCandidates;
    private static UpsJarvisInterface upsJarvisProvider;

    static {
        UpsSdk upsSdk = new UpsSdk();
        INSTANCE = upsSdk;
        providerCandidates = CollectionsKt.listOf((Object[]) new String[]{"net.one97.paytm.contactsdk.ContactSDKInterfaceImpl", "com.paytm.stub_ups.provider.UpsJarvisProviderImpl", "com.example.contactsapp.ContactSDKApplicationInterfaceImpl"});
        upsSdk.discoverAndInitProvider();
        nukeScope = YcaGN.eszJ2B0a(Q5YIo.eszJ2B0a());
    }

    private UpsSdk() {
    }

    private final void discoverAndInitProvider() {
        Iterator<String> it2 = providerCandidates.iterator();
        while (it2.hasNext()) {
            try {
                Class<?> cls = Class.forName(it2.next());
                Object obj = cls.getField("INSTANCE").get(cls);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type net.one97.paytm.ups.provider.UpsJarvisInterface");
                UpsJarvisInterface upsJarvisInterface = (UpsJarvisInterface) obj;
                upsJarvisProvider = upsJarvisInterface;
                if (upsJarvisInterface == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("upsJarvisProvider");
                    upsJarvisInterface = null;
                }
                initSDK(upsJarvisInterface);
                return;
            } catch (Throwable th2) {
                th2.getMessage();
            }
        }
    }

    public final Application getApplicationContext() {
        if (!isSdkInitDone) {
            return null;
        }
        Application application = applicationContext;
        if (application != null) {
            return application;
        }
        Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
        return null;
    }

    public final QLaNltKD getNukeScope$ups_sdk_release() {
        return nukeScope;
    }

    @Override // net.one97.paytm.ups.sdk.UpsSdkInterface
    public UpsJarvisInterface getProvider() {
        UpsJarvisInterface upsJarvisInterface = upsJarvisProvider;
        if (upsJarvisInterface != null) {
            return upsJarvisInterface;
        }
        Intrinsics.throwUninitializedPropertyAccessException("upsJarvisProvider");
        return null;
    }

    @Override // net.one97.paytm.ups.sdk.UpsSdkInterface
    public String getSSOToken() {
        UpsJarvisInterface upsJarvisInterface = upsJarvisProvider;
        if (upsJarvisInterface == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upsJarvisProvider");
            upsJarvisInterface = null;
        }
        return upsJarvisInterface.getSSOToken();
    }

    public final boolean initSDK(UpsJarvisInterface upsJarvisProvider2) {
        Intrinsics.checkNotNullParameter(upsJarvisProvider2, "upsJarvisProvider");
        boolean z10 = isSdkInitDone;
        if (z10) {
            return z10;
        }
        upsJarvisProvider = upsJarvisProvider2;
        applicationContext = upsJarvisProvider2.getApplicationContext();
        DatabaseManager databaseManager = DatabaseManager.INSTANCE;
        Application application = applicationContext;
        if (application == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
            application = null;
        }
        databaseManager.initDatabase(application);
        UpsNetwork.INSTANCE.initUpsSdkHelper(this);
        isSdkInitDone = true;
        return true;
    }

    @Override // net.one97.paytm.ups.sdk.UpsSdkInterface
    public boolean isLoggedIn() {
        UpsJarvisInterface upsJarvisInterface = upsJarvisProvider;
        if (upsJarvisInterface == null) {
            return false;
        }
        if (upsJarvisInterface == null) {
            Intrinsics.throwUninitializedPropertyAccessException("upsJarvisProvider");
            upsJarvisInterface = null;
        }
        String sSOToken = upsJarvisInterface.getSSOToken();
        return sSOToken != null && sSOToken.length() > 0;
    }

    public final void nukeTable$ups_sdk_release() {
        Lx1jI.zDWsfFRp(nukeScope, null, null, new UpsSdk$nukeTable$1(null), 3, null);
    }

    @Override // net.one97.paytm.ups.sdk.UpsSdkInterface
    public void onLogout() {
        nukeTable$ups_sdk_release();
    }

    public final void resetForTests$ups_sdk_release() {
        isSdkInitDone = false;
    }

    public final void setNukeScope$ups_sdk_release(QLaNltKD qLaNltKD) {
        Intrinsics.checkNotNullParameter(qLaNltKD, "<set-?>");
        nukeScope = qLaNltKD;
    }
}
