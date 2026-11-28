package com.google.android.gms.net;

import android.content.Context;
import android.os.Trace;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import f5zilcb.VVpVRy;
import java.util.Arrays;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;
import org.chromium.net.ExperimentalCronetEngine;
import org.chromium.net.ICronetEngineBuilder;
import uchv3v.GU39Hcg;
import uchv3v.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class PlayServicesCronetProvider extends CronetProvider {
    private static final String NATIVE_CRONET_ENGINE_BUILDER_IMPL = "org.chromium.net.impl.NativeCronetEngineBuilderImpl";
    private static final String TAG = "PlayServicesCronet";

    public PlayServicesCronetProvider(Context context) {
        super(context);
    }

    private static Class<? extends ICronetEngineBuilder> subclassNativeCronetEngine(ClassLoader classLoader) throws ClassNotFoundException {
        try {
            return classLoader.loadClass(NATIVE_CRONET_ENGINE_BUILDER_IMPL).asSubclass(ICronetEngineBuilder.class);
        } catch (ClassCastException e10) {
            throw new IllegalStateException(String.format("Failed to subclass native cronet engine!, NativeCronetEngineBuilderImpl Classloader: %s, ICronetEngineBuilder Classloader: %s", classLoader, ICronetEngineBuilder.class.getClassLoader()), e10);
        }
    }

    private void tryToInstallCronetProvider() {
        try {
            MY3jR.aXYSYCVY(this.mContext);
        } catch (GU39Hcg unused) {
            Log.isLoggable(TAG, 4);
        } catch (W7Cnq5 unused2) {
            Log.isLoggable(TAG, 4);
        }
    }

    @Override // org.chromium.net.CronetProvider
    public CronetEngine.Builder createBuilder() {
        CronetEngine.Builder builderCreateBuilder;
        new N1vNRFSd("GMS PlayServicesCronetProvider#createBuilder");
        try {
            try {
                try {
                    MY3jR.aXYSYCVY(this.mContext);
                    try {
                        LNd998w lNd998w = new LNd998w(this.mContext, 37402, 0.01f);
                        try {
                            HttpEngineProviderSingleton httpEngineProviderSingleton = HttpEngineProviderSingleton.getInstance(this.mContext);
                            if (httpEngineProviderSingleton.shouldUseHttpEngine()) {
                                builderCreateBuilder = httpEngineProviderSingleton.getHttpEngineProvider().createBuilder();
                                lNd998w.eszJ2B0a();
                                lNd998w.close();
                            } else {
                                ExperimentalCronetEngine.Builder builder = new ExperimentalCronetEngine.Builder(subclassNativeCronetEngine((ClassLoader) VVpVRy.uTIfLNK0(((DynamiteModule) VVpVRy.uTIfLNK0(MY3jR.eLbhX59K())).aXYSYCVY().getClassLoader())).getConstructor(Context.class).newInstance(this.mContext));
                                lNd998w.eszJ2B0a();
                                lNd998w.close();
                                VVpVRy.uYRSwDm(builder, "The value of the constructed builder should never be null");
                                builderCreateBuilder = builder;
                            }
                            Trace.endSection();
                            return builderCreateBuilder;
                        } catch (Throwable th2) {
                            try {
                                lNd998w.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                            throw th2;
                        }
                    } catch (ReflectiveOperationException e10) {
                        throw new RuntimeException("Unable to construct the implementation of the Cronet Engine Builder: org.chromium.net.impl.NativeCronetEngineBuilderImpl", e10);
                    }
                } catch (GU39Hcg e11) {
                    throw new IllegalStateException("Google Play Services Cronet provider is not enabled. Call com.google.android.gms.net.CronetProviderInstaller.installIfNeeded(Context) to enable it.", e11);
                }
            } catch (W7Cnq5 e12) {
                throw new IllegalStateException("Google Play Services Cronet provider is unavailable on this device.", e12);
            }
        } catch (Throwable th4) {
            try {
                Trace.endSection();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof PlayServicesCronetProvider) && this.mContext.equals(((PlayServicesCronetProvider) obj).mContext);
        }
        return true;
    }

    @Override // org.chromium.net.CronetProvider
    public String getName() {
        return "Google-Play-Services-Cronet-Provider";
    }

    @Override // org.chromium.net.CronetProvider
    public String getVersion() {
        HttpEngineProviderSingleton httpEngineProviderSingleton = HttpEngineProviderSingleton.getInstance(this.mContext);
        if (httpEngineProviderSingleton.shouldUseHttpEngine()) {
            return httpEngineProviderSingleton.getHttpEngineProvider().getVersion();
        }
        tryToInstallCronetProvider();
        return MY3jR.zDWsfFRp();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{PlayServicesCronetProvider.class, this.mContext});
    }

    @Override // org.chromium.net.CronetProvider
    public boolean isEnabled() {
        if (HttpEngineProviderSingleton.getInstance(this.mContext).shouldUseHttpEngine()) {
            return true;
        }
        tryToInstallCronetProvider();
        return MY3jR.eszJ2B0a();
    }
}
