package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.app.Activity;
import android.content.Context;
import android.os.AsyncTask;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CommonStorageUtil {
    private static final String CACHE_FILE_NAME = "common_storage";
    private static String TAG = "CommonStorageUtil";
    private static CommonStorageUtil mInstance;
    private Map<String, String> mCacheMap;
    private boolean mIsInitializing;

    /* JADX INFO: compiled from: Obfuscated */
    public interface ICacheInitializeListener {
        void onCacheInitialize();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SafeInputStream extends ObjectInputStream {
        public SafeInputStream(FileInputStream fileInputStream) throws IOException {
            super(fileInputStream);
        }

        @Override // java.io.ObjectInputStream
        public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
            if (objectStreamClass.getName().equalsIgnoreCase("java.util.HashMap")) {
                return super.resolveClass(objectStreamClass);
            }
            throw new ClassNotFoundException("Unsupported class name", new Throwable(objectStreamClass.getName()));
        }
    }

    private CommonStorageUtil() {
    }

    private static Map<String, String> getCacheMap(Context context) throws Throwable {
        SafeInputStream safeInputStream = null;
        try {
            try {
                try {
                    File file = new File(context.getDir("data", 0), CACHE_FILE_NAME);
                    if (!file.exists()) {
                        return new HashMap();
                    }
                    SafeInputStream safeInputStream2 = new SafeInputStream(new FileInputStream(file));
                    try {
                        Map<String, String> map = (Map) safeInputStream2.readObject();
                        safeInputStream2.close();
                        try {
                            safeInputStream2.close();
                            return map;
                        } catch (IOException e10) {
                            e10.getMessage();
                            return map;
                        }
                    } catch (IOException e11) {
                        safeInputStream = safeInputStream2;
                        e = e11;
                        e.getMessage();
                        if (safeInputStream != null) {
                            safeInputStream.close();
                        }
                        return new HashMap();
                    } catch (ClassNotFoundException e12) {
                        safeInputStream = safeInputStream2;
                        e = e12;
                        e.getMessage();
                        if (safeInputStream != null) {
                            safeInputStream.close();
                        }
                        return new HashMap();
                    } catch (Exception e13) {
                        safeInputStream = safeInputStream2;
                        e = e13;
                        e.getMessage();
                        if (safeInputStream != null) {
                            safeInputStream.close();
                        }
                        return new HashMap();
                    } catch (Throwable th2) {
                        safeInputStream = safeInputStream2;
                        th = th2;
                        if (safeInputStream != null) {
                            try {
                                safeInputStream.close();
                            } catch (IOException e14) {
                                e14.getMessage();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e15) {
                    e = e15;
                } catch (ClassNotFoundException e16) {
                    e = e16;
                } catch (Exception e17) {
                    e = e17;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e18) {
            e18.getMessage();
        }
    }

    public static CommonStorageUtil getInstance() {
        if (mInstance == null) {
            mInstance = new CommonStorageUtil();
        }
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$2(Context context, ICacheInitializeListener iCacheInitializeListener) {
        this.mCacheMap = getCacheMap(context);
        this.mIsInitializing = false;
        if (iCacheInitializeListener != null) {
            iCacheInitializeListener.onCacheInitialize();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: removeKeyFromCache, reason: merged with bridge method [inline-methods] */
    public void lambda$removeFromCache$0(Context context, String str) {
        Map<String, String> map = this.mCacheMap;
        if (map != null) {
            map.remove(str);
            saveCacheMap(context, this.mCacheMap);
        }
    }

    private synchronized void saveCacheMap(Context context, Map<String, String> map) {
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(new FileOutputStream(new File(context.getDir("data", 0), CACHE_FILE_NAME)));
                try {
                    objectOutputStream2.writeObject(map);
                    objectOutputStream2.flush();
                    objectOutputStream2.close();
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e10) {
                        e = e10;
                        e.getMessage();
                    }
                } catch (Exception e11) {
                    e = e11;
                    objectOutputStream = objectOutputStream2;
                    e.getMessage();
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e12) {
                            e = e12;
                            e.getMessage();
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    objectOutputStream = objectOutputStream2;
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e13) {
                            e13.getMessage();
                        }
                    }
                    throw th;
                }
            } catch (Exception e14) {
                e = e14;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: saveKeyAndWrite, reason: merged with bridge method [inline-methods] */
    public void lambda$saveKeyInCache$1(Context context, String str, String str2) {
        Map<String, String> map = this.mCacheMap;
        if (map != null) {
            map.put(str, str2);
            saveCacheMap(context, this.mCacheMap);
        }
    }

    public String getKeyFromCache(Activity activity, String str) {
        Map<String, String> map = this.mCacheMap;
        if (map != null || this.mIsInitializing) {
            return (map == null || !map.containsKey(str)) ? "" : this.mCacheMap.get(str);
        }
        init(activity, null);
        return "";
    }

    public void init(final Context context, final ICacheInitializeListener iCacheInitializeListener) {
        this.mIsInitializing = true;
        AsyncTask.execute(new Runnable() { // from class: net.one97.paytm.dynamic.module.mall.communicator.util.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$init$2(context, iCacheInitializeListener);
            }
        });
    }

    public void removeFromCache(final Context context, final String str) {
        if (this.mCacheMap != null || this.mIsInitializing) {
            lambda$removeFromCache$0(context, str);
        } else {
            init(context, new ICacheInitializeListener() { // from class: net.one97.paytm.dynamic.module.mall.communicator.util.AAnYcst
                @Override // net.one97.paytm.dynamic.module.mall.communicator.util.CommonStorageUtil.ICacheInitializeListener
                public final void onCacheInitialize() {
                    this.eszJ2B0a.lambda$removeFromCache$0(context, str);
                }
            });
        }
    }

    public void saveKeyInCache(final Context context, final String str, final String str2) {
        AsyncTask.execute(new Runnable() { // from class: net.one97.paytm.dynamic.module.mall.communicator.util.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$saveKeyInCache$1(context, str, str2);
            }
        });
    }

    public String getKeyFromCache(String str) {
        Map<String, String> map = this.mCacheMap;
        if (map != null && map.containsKey(str)) {
            return this.mCacheMap.get(str);
        }
        return "";
    }
}
