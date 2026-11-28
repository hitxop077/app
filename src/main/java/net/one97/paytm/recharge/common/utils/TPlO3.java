package net.one97.paytm.recharge.common.utils;

import android.content.Context;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import net.one97.paytm.recharge.model.v4.CJRCategoryData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class TPlO3 {
    public static ArrayList eszJ2B0a = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.InputStream] */
    public static String aXYSYCVY(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        ?? r10 = 0;
        try {
            try {
                try {
                    inputStreamOpen = context.getApplicationContext().getAssets().open(str);
                    if (inputStreamOpen == null) {
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                        return null;
                    }
                    try {
                        InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen);
                        Gson gson = new Gson();
                        String json = gson.toJson((CJRCategoryData) gson.fromJson((Reader) inputStreamReader, CJRCategoryData.class));
                        try {
                            inputStreamOpen.close();
                            return json;
                        } catch (IOException e10) {
                            e10.getMessage();
                            return json;
                        }
                    } catch (IOException e11) {
                        e = e11;
                        e.getMessage();
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                        return null;
                    } catch (Exception e12) {
                        e = e12;
                        e.getMessage();
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                        return null;
                    }
                } catch (IOException e13) {
                    e = e13;
                    inputStreamOpen = null;
                } catch (Exception e14) {
                    e = e14;
                    inputStreamOpen = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r10 != 0) {
                        try {
                            r10.close();
                        } catch (IOException e15) {
                            e15.getMessage();
                        }
                    }
                    throw th;
                }
            } catch (IOException e16) {
                e16.getMessage();
            }
        } catch (Throwable th3) {
            th = th3;
            r10 = context;
        }
    }

    public static void eLbhX59K(final Context context) {
        if (eszJ2B0a.isEmpty()) {
            eszJ2B0a.add("17_getcategory.json");
            eszJ2B0a.add("21_getcategory.json");
            eszJ2B0a.add("18_getcategory.json");
            eszJ2B0a.add("26_getcategory.json");
            eszJ2B0a.add("68869_getcategory.json");
            eszJ2B0a.add("78640_getcategory.json");
            eszJ2B0a.add("166690_getcategory.json");
            eszJ2B0a.add("101950_getcategory.json");
            eszJ2B0a.add("100253_getcategory.json");
            eszJ2B0a.add("104154_getcategory.json");
        }
        new Thread(new Runnable() { // from class: net.one97.paytm.recharge.common.utils.Db8eU7XV
            @Override // java.lang.Runnable
            public final void run() {
                TPlO3.eszJ2B0a(context);
            }
        }).start();
    }

    public static /* synthetic */ void eszJ2B0a(Context context) {
        if (context == null) {
            return;
        }
        for (String str : eszJ2B0a) {
            InputStream inputStreamOpen = null;
            try {
                try {
                    try {
                        try {
                            inputStreamOpen = context.getApplicationContext().getAssets().open(str);
                            if (inputStreamOpen != null) {
                                InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen);
                                Gson gson = new Gson();
                                CJRCategoryData cJRCategoryData = (CJRCategoryData) gson.fromJson((Reader) inputStreamReader, CJRCategoryData.class);
                                El.MY3jR.eszJ2B0a.aXYSYCVY(context.getApplicationContext(), str.substring(0, str.indexOf("_")), gson.toJson(cJRCategoryData));
                            }
                            if (inputStreamOpen != null) {
                                try {
                                    inputStreamOpen.close();
                                } catch (IOException e10) {
                                    e10.getMessage();
                                }
                            }
                        } catch (Exception e11) {
                            e11.getMessage();
                            if (inputStreamOpen != null) {
                                inputStreamOpen.close();
                            }
                        }
                    } catch (IOException e12) {
                        e12.getMessage();
                        if (inputStreamOpen != null) {
                            inputStreamOpen.close();
                        }
                    }
                } catch (OutOfMemoryError e13) {
                    e13.getMessage();
                    System.gc();
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                }
            } catch (Throwable th2) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e14) {
                        e14.getMessage();
                    }
                }
                throw th2;
            }
        }
    }
}
