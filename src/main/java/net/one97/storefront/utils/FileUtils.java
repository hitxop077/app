package net.one97.storefront.utils;

import android.content.Context;
import android.os.Handler;
import com.android.volley.VolleyError;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import net.one97.storefront.network.SFNetworkService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class FileUtils {
    private FileUtils() {
    }

    public static boolean isCacheExists(Context context, String str) {
        return new File(context.getFilesDir(), str).exists();
    }

    public static void readCacheFile(final Context context, final String str, final SFNetworkService.IResponseListener iResponseListener) {
        new Thread(new Runnable() { // from class: net.one97.storefront.utils.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                FileUtils.startReadingCacheFile(context, str, iResponseListener);
            }
        }).start();
    }

    public static void readFileFromAsset(final Context context, final String str, final SFNetworkService.IResponseListener iResponseListener) {
        new Handler().post(new Runnable() { // from class: net.one97.storefront.utils.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                FileUtils.startReadingAsset(context, str, iResponseListener);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0038 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static <T> T readFromAsset(Context context, String str, Class<T> cls) {
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                try {
                    T t10 = (T) SFGsonUtils.INSTANCE.fromJson(new InputStreamReader(inputStreamOpen), cls);
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                            return t10;
                        } catch (IOException e10) {
                            LogUtils.printStackTrace(e10);
                        }
                    }
                    return t10;
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamOpen;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e11) {
                            LogUtils.printStackTrace(e11);
                        }
                    }
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
                LogUtils.printStackTrace(e);
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e13) {
                        LogUtils.printStackTrace(e13);
                    }
                }
                return null;
            }
        } catch (Exception e14) {
            e = e14;
            inputStreamOpen = null;
        } catch (Throwable th3) {
            th = th3;
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    public static void startReadingAsset(Context context, String str, SFNetworkService.IResponseListener iResponseListener) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        iResponseListener.onSuccess(sb2.toString(), new JsonObject());
                        bufferedReader.close();
                        return;
                    }
                    sb2.append(line);
                    iResponseListener.onError(new VolleyError(e.getMessage()));
                    LogUtils.printStackTrace(e);
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Exception e10) {
            iResponseListener.onError(new VolleyError(e10.getMessage()));
            LogUtils.printStackTrace(e10);
        }
    }

    public static void startReadingCacheFile(Context context, String str, SFNetworkService.IResponseListener iResponseListener) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(context.getFilesDir(), str))));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        iResponseListener.onSuccess(sb2.toString(), new JsonObject());
                        bufferedReader.close();
                        return;
                    }
                    sb2.append(line);
                    iResponseListener.onError(new VolleyError(e.getMessage()));
                    LogUtils.printStackTrace(e);
                }
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Exception e10) {
            iResponseListener.onError(new VolleyError(e10.getMessage()));
            LogUtils.printStackTrace(e10);
        }
    }

    public static synchronized void writeCacheFile(Context context, String str, String str2) {
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(new File(context.getFilesDir(), str)));
            try {
                outputStreamWriter.write(str2);
                outputStreamWriter.close();
            } catch (Throwable th2) {
                try {
                    outputStreamWriter.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }
}
