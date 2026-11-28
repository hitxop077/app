package net.one97.storefront.common;

import android.content.Context;
import androidx.lifecycle.O0DWnU;
import java.lang.reflect.InvocationTargetException;
import net.one97.storefront.client.internal.ISFExtension;
import net.one97.storefront.client.internal.ISFVerticalCacheDataManager;
import net.one97.storefront.client.internal.SFRecentVerticalCacheManager;
import net.one97.storefront.client.internal.SFVerticalCacheManager;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFAppLifeCycleObserver;
import net.one97.storefront.utils.SFCacheManager;
import net.one97.storefront.utils.Utils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SFArtifact {
    private static volatile SFArtifact mInstance;
    private ISFCommunicationListener mCommunicationListener;
    private Context mContext;
    private ISFExtension sfExtensionImpl;
    private boolean doBGTaskExecuted = false;
    private SFCacheManager sfCacheManager = new SFCacheManager();
    private SFRemoteDataManager sfRemoteDataManager = new SFRemoteDataManager();
    private SFVerticalCacheManager sfVerticalCacheManager = new SFVerticalCacheManager();
    private SFRecentVerticalCacheManager sfRecentVerticalCacheManager = new SFRecentVerticalCacheManager();

    private SFArtifact(Context context, ISFCommunicationListener iSFCommunicationListener) {
        this.mCommunicationListener = iSFCommunicationListener;
        this.mContext = context;
    }

    public static SFArtifact getInstance() {
        if (mInstance == null) {
            synchronized (SFArtifact.class) {
                try {
                    try {
                        if (mInstance == null) {
                            recoverInstance();
                        }
                        throw showNotInitException();
                    } catch (IllegalAccessException e10) {
                        LogUtils.printStackTrace(e10);
                        return mInstance;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mInstance;
    }

    public static SFArtifact init(Context context, ISFCommunicationListener iSFCommunicationListener) {
        if (mInstance == null) {
            synchronized (SFArtifact.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new SFArtifact(context, iSFCommunicationListener);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return mInstance;
    }

    public static boolean isDebug() {
        return (mInstance == null || mInstance.getCommunicationListener() == null || !mInstance.getCommunicationListener().isDebug()) ? false : true;
    }

    public static boolean isSFExtensionAvailable() {
        return (getInstance() == null || getInstance().sfExtensionImpl == null) ? false : true;
    }

    public static boolean isSFListenerAvailable() {
        return (getInstance() == null || getInstance().getCommunicationListener() == null) ? false : true;
    }

    private static Context recoverAppContext() {
        Context contextRecoverContext = recoverContext("net.one97.paytm.app.CJRJarvisApplication");
        if (contextRecoverContext == null) {
            contextRecoverContext = recoverContext("com.paytm.business.homepage.view.listener.StorefrontCommunicationImpl");
        }
        return contextRecoverContext == null ? recoverContext("com.paytm.storefrontsdkApp.SFApplication") : contextRecoverContext;
    }

    private static ISFCommunicationListener recoverCommListener() {
        ISFCommunicationListener iSFCommunicationListenerRecoverListener = recoverListener("net.one97.paytm.storefront.SFCommunicationListenerImpl");
        if (iSFCommunicationListenerRecoverListener == null) {
            iSFCommunicationListenerRecoverListener = recoverListener("com.paytm.business.homepage.view.listener.StorefrontCommunicationImpl");
        }
        return iSFCommunicationListenerRecoverListener == null ? recoverListener("com.paytm.storefrontsdkApp.SfCommunicationListener") : iSFCommunicationListenerRecoverListener;
    }

    private static Context recoverContext(String str) {
        try {
            return (Context) Class.forName(str).getDeclaredMethod("getAppContext", null).invoke(null, null);
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e10) {
            LogUtils.printStackTrace(e10);
            return null;
        }
    }

    private static void recoverInstance() {
        init(recoverAppContext(), recoverCommListener());
    }

    private static ISFCommunicationListener recoverListener(String str) {
        try {
            return (ISFCommunicationListener) Class.forName(str).newInstance();
        } catch (Exception unused) {
            return null;
        }
    }

    private static IllegalAccessException showNotInitException() {
        return new IllegalAccessException("SFArtifact init is not called");
    }

    public void doBGTask() {
        if (this.doBGTaskExecuted) {
            return;
        }
        this.sfVerticalCacheManager.prefetchVerticalCacheData();
        this.sfCacheManager.preFetchItems();
        Utils.runOnMainThread(new Runnable() { // from class: net.one97.storefront.common.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                O0DWnU.q1ORKN().getLifecycle().eszJ2B0a(new SFAppLifeCycleObserver());
            }
        });
        this.doBGTaskExecuted = true;
    }

    public ISFCommunicationListener getCommunicationListener() {
        if (this.mCommunicationListener == null) {
            try {
                this.mCommunicationListener = recoverCommListener();
                throw showNotInitException();
            } catch (IllegalAccessException unused) {
            }
        }
        return this.mCommunicationListener;
    }

    public Context getContext() {
        if (this.mContext == null) {
            this.mContext = recoverAppContext();
        }
        return this.mContext;
    }

    public Long getCurrentTimerBasedOnSFResponse() {
        return Long.valueOf(getCommunicationListener().getPaytmTrueTime());
    }

    public SFCacheManager getSfCacheManager() {
        return this.sfCacheManager;
    }

    public ISFExtension getSfExtensionImpl() {
        return this.sfExtensionImpl;
    }

    public SFRecentVerticalCacheManager getSfRecentVerticalCacheManager() {
        return this.sfRecentVerticalCacheManager;
    }

    public SFRemoteDataManager getSfRemoteDataManager() {
        return this.sfRemoteDataManager;
    }

    public ISFVerticalCacheDataManager getSfVerticalCacheManager() {
        return this.sfVerticalCacheManager;
    }

    public void setSfExtensionImpl(ISFExtension iSFExtension) {
        this.sfExtensionImpl = iSFExtension;
    }

    public void setSfRecentVerticalCacheManager(SFRecentVerticalCacheManager sFRecentVerticalCacheManager) {
        this.sfRecentVerticalCacheManager = sFRecentVerticalCacheManager;
    }
}
