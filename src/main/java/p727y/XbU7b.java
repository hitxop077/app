package p727y;

import C.W7Cnq5;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p669w.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b {
    public static final Charset aXYSYCVY = Charset.forName("UTF-8");
    public final W7Cnq5 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends JSONObject {
        public final /* synthetic */ String eszJ2B0a;

        public MY3jR(String str) throws JSONException {
            this.eszJ2B0a = str;
            put("userId", str);
        }
    }

    public XbU7b(W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = w7Cnq5;
    }

    public static Map ivfTYNl(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, yxejkub(jSONObject, next));
        }
        return map;
    }

    public static String oZ7qYn(Map map) {
        return new JSONObject(map).toString();
    }

    public static List osx7Pl0E(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            String string = jSONArray.getString(i10);
            try {
                arrayList.add(HicDZW.eszJ2B0a(string));
            } catch (Exception e10) {
                p579t.W7Cnq5.osx7Pl0E().q1ORKN("Failed de-serializing rollouts state. " + string, e10);
            }
        }
        return arrayList;
    }

    public static String q1ORKN(List list) {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < list.size(); i10++) {
            try {
                jSONArray.put(new JSONObject(HicDZW.eszJ2B0a.aXYSYCVY(list.get(i10))));
            } catch (JSONException e10) {
                p579t.W7Cnq5.osx7Pl0E().q1ORKN("Exception parsing rollout assignment!", e10);
            }
        }
        map.put("rolloutsState", jSONArray);
        return new JSONObject(map).toString();
    }

    public static void uTIfLNK0(File file) {
        if (file.exists() && file.delete()) {
            p579t.W7Cnq5.osx7Pl0E().dUI84("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }

    public static String uYRSwDm(String str) {
        return new MY3jR(str).toString();
    }

    public static String yxejkub(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    public File aXYSYCVY(String str) {
        return this.eszJ2B0a.rJCQt16(str, CJRConstants.KEY_KEYS);
    }

    public final String dUI84(String str) {
        return yxejkub(new JSONObject(str), "userId");
    }

    public File eLbhX59K(String str) {
        return this.eszJ2B0a.rJCQt16(str, "rollouts-state");
    }

    public File eszJ2B0a(String str) {
        return this.eszJ2B0a.rJCQt16(str, "internal-keys");
    }

    public void jAM6dcNA(String str, List list) throws Throwable {
        File fileELbhX59K = eLbhX59K(str);
        if (list.isEmpty()) {
            uTIfLNK0(fileELbhX59K);
            return;
        }
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strQ1ORKN = q1ORKN(list);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileELbhX59K), aXYSYCVY));
                try {
                    bufferedWriter2.write(strQ1ORKN);
                    bufferedWriter2.flush();
                    HicDZW.osx7Pl0E(bufferedWriter2, "Failed to close rollouts state file.");
                } catch (Exception e10) {
                    e = e10;
                    bufferedWriter = bufferedWriter2;
                    p579t.W7Cnq5.osx7Pl0E().q1ORKN("Error serializing rollouts state.", e);
                    uTIfLNK0(fileELbhX59K);
                    HicDZW.osx7Pl0E(bufferedWriter, "Failed to close rollouts state file.");
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter2;
                    HicDZW.osx7Pl0E(bufferedWriter, "Failed to close rollouts state file.");
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public void mTWLV(String str, Map map) throws Throwable {
        rJCQt16(str, map, false);
    }

    public String qLLw0g(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileZDWsfFRp = zDWsfFRp(str);
        FileInputStream fileInputStream2 = null;
        if (!fileZDWsfFRp.exists() || fileZDWsfFRp.length() == 0) {
            p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("No userId set for session " + str);
            uTIfLNK0(fileZDWsfFRp);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileZDWsfFRp);
            try {
                try {
                    String strDUI84 = dUI84(HicDZW.eTQUrp(fileInputStream));
                    p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Loaded userId " + strDUI84 + " for session " + str);
                    HicDZW.osx7Pl0E(fileInputStream, "Failed to close user metadata file.");
                    return strDUI84;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    HicDZW.osx7Pl0E(fileInputStream2, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
                p579t.W7Cnq5.osx7Pl0E().q1ORKN("Error deserializing user metadata.", e);
                uTIfLNK0(fileZDWsfFRp);
                HicDZW.osx7Pl0E(fileInputStream, "Failed to close user metadata file.");
                return null;
            }
        } catch (Exception e11) {
            e = e11;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            HicDZW.osx7Pl0E(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    public void rJCQt16(String str, Map map, boolean z10) throws Throwable {
        File fileEszJ2B0a = z10 ? eszJ2B0a(str) : aXYSYCVY(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strOZ7qYn = oZ7qYn(map);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileEszJ2B0a), aXYSYCVY));
                try {
                    bufferedWriter2.write(strOZ7qYn);
                    bufferedWriter2.flush();
                    HicDZW.osx7Pl0E(bufferedWriter2, "Failed to close key/value metadata file.");
                } catch (Exception e10) {
                    e = e10;
                    bufferedWriter = bufferedWriter2;
                    p579t.W7Cnq5.osx7Pl0E().q1ORKN("Error serializing key/value metadata.", e);
                    uTIfLNK0(fileEszJ2B0a);
                    HicDZW.osx7Pl0E(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter2;
                    HicDZW.osx7Pl0E(bufferedWriter, "Failed to close key/value metadata file.");
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [long] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v6 */
    public Map rjljd6i(String str, boolean z10) throws Throwable {
        FileInputStream fileInputStream;
        Exception e10;
        File fileEszJ2B0a = z10 ? eszJ2B0a(str) : aXYSYCVY(str);
        if (fileEszJ2B0a.exists()) {
            ?? length = fileEszJ2B0a.length();
            if (length != 0) {
                ?? r10 = 0;
                try {
                    try {
                        fileInputStream = new FileInputStream(fileEszJ2B0a);
                        try {
                            Map mapIvfTYNl = ivfTYNl(HicDZW.eTQUrp(fileInputStream));
                            HicDZW.osx7Pl0E(fileInputStream, "Failed to close user metadata file.");
                            return mapIvfTYNl;
                        } catch (Exception e11) {
                            e10 = e11;
                            p579t.W7Cnq5.osx7Pl0E().q1ORKN("Error deserializing user metadata.", e10);
                            uTIfLNK0(fileEszJ2B0a);
                            HicDZW.osx7Pl0E(fileInputStream, "Failed to close user metadata file.");
                            return Collections.EMPTY_MAP;
                        }
                    } catch (Exception e12) {
                        fileInputStream = null;
                        e10 = e12;
                    } catch (Throwable th2) {
                        th = th2;
                        HicDZW.osx7Pl0E(r10, "Failed to close user metadata file.");
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r10 = length;
                    HicDZW.osx7Pl0E(r10, "Failed to close user metadata file.");
                    throw th;
                }
            }
        }
        uTIfLNK0(fileEszJ2B0a);
        return Collections.EMPTY_MAP;
    }

    public void rtsRj(String str, String str2) throws Throwable {
        File fileZDWsfFRp = zDWsfFRp(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strUYRSwDm = uYRSwDm(str2);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileZDWsfFRp), aXYSYCVY));
                try {
                    bufferedWriter2.write(strUYRSwDm);
                    bufferedWriter2.flush();
                    HicDZW.osx7Pl0E(bufferedWriter2, "Failed to close user metadata file.");
                } catch (Exception e10) {
                    e = e10;
                    bufferedWriter = bufferedWriter2;
                    p579t.W7Cnq5.osx7Pl0E().q1ORKN("Error serializing user metadata.", e);
                    HicDZW.osx7Pl0E(bufferedWriter, "Failed to close user metadata file.");
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter2;
                    HicDZW.osx7Pl0E(bufferedWriter, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public File zDWsfFRp(String str) {
        return this.eszJ2B0a.rJCQt16(str, "user-data");
    }

    public List zPJpxWz(String str) throws Throwable {
        File fileELbhX59K = eLbhX59K(str);
        if (!fileELbhX59K.exists() || fileELbhX59K.length() == 0) {
            uTIfLNK0(fileELbhX59K);
            return Collections.EMPTY_LIST;
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileELbhX59K);
                try {
                    List listOsx7Pl0E = osx7Pl0E(HicDZW.eTQUrp(fileInputStream2));
                    p579t.W7Cnq5.osx7Pl0E().aXYSYCVY("Loaded rollouts state:\n" + listOsx7Pl0E + "\nfor session " + str);
                    HicDZW.osx7Pl0E(fileInputStream2, "Failed to close rollouts state file.");
                    return listOsx7Pl0E;
                } catch (Exception e10) {
                    e = e10;
                    fileInputStream = fileInputStream2;
                    p579t.W7Cnq5.osx7Pl0E().q1ORKN("Error deserializing rollouts state.", e);
                    uTIfLNK0(fileELbhX59K);
                    HicDZW.osx7Pl0E(fileInputStream, "Failed to close rollouts state file.");
                    return Collections.EMPTY_LIST;
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    HicDZW.osx7Pl0E(fileInputStream, "Failed to close rollouts state file.");
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }
}
